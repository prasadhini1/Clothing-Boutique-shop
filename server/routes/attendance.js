// Attendance Routes - Employee attendance tracking
const express = require('express');
const { body, validationResult } = require('express-validator');
const { verifyToken, authorize } = require('../middleware/auth');
const connection = require('../config/database');

const router = express.Router();

// Validation rules
const validateAttendance = [
  body('employee_id').isInt().withMessage('Valid employee is required'),
  body('date').isISO8601().withMessage('Valid date is required'),
  body('time_in').notEmpty().withMessage('Time in is required'),
  body('time_out').notEmpty().withMessage('Time out is required')
];

// Get all attendance records
router.get('/', verifyToken, (req, res) => {
  try {
    const { employee_id, date } = req.query;

    let query = `SELECT a.*, e.name as employee_name FROM attendance a
                 LEFT JOIN employees e ON a.employee_id = e.id`;
    let params = [];

    if (employee_id) {
      query += ' WHERE a.employee_id = ?';
      params.push(employee_id);
    }
    if (date) {
      query += employee_id ? ' AND' : ' WHERE';
      query += ' DATE(a.date) = ?';
      params.push(date);
    }

    query += ' ORDER BY a.date DESC';

    connection.query(query, params, (error, results) => {
      if (error) {
        return res.status(500).json({ success: false, message: 'Database error' });
      }
      res.json({ success: true, data: results });
    });
  } catch (error) {
    res.status(500).json({ success: false, message: 'Server error', error: error.message });
  }
});

// Get attendance for employee
router.get('/employee/:id', verifyToken, (req, res) => {
  try {
    const { id } = req.params;
    const { from_date, to_date } = req.query;

    let query = 'SELECT * FROM attendance WHERE employee_id = ?';
    let params = [id];

    if (from_date && to_date) {
      query += ' AND date BETWEEN ? AND ?';
      params.push(from_date, to_date);
    }

    query += ' ORDER BY date DESC';

    connection.query(query, params, (error, results) => {
      if (error) {
        return res.status(500).json({ success: false, message: 'Database error' });
      }
      res.json({ success: true, data: results });
    });
  } catch (error) {
    res.status(500).json({ success: false, message: 'Server error', error: error.message });
  }
});

// Mark attendance
router.post('/', verifyToken, authorize(['admin', 'hr']), validateAttendance, (req, res) => {
  try {
    const errors = validationResult(req);
    if (!errors.isEmpty()) {
      return res.status(400).json({ success: false, errors: errors.array() });
    }

    const { employee_id, date, time_in, time_out } = req.body;

    connection.query(
      'INSERT INTO attendance (employee_id, date, time_in, time_out) VALUES (?, ?, ?, ?)',
      [employee_id, date, time_in, time_out],
      (error, results) => {
        if (error) {
          if (error.code === 'ER_DUP_ENTRY') {
            return res.status(400).json({ success: false, message: 'Attendance already marked for this date' });
          }
          return res.status(500).json({ success: false, message: 'Database error' });
        }
        res.status(201).json({
          success: true,
          message: 'Attendance marked successfully',
          id: results.insertId
        });
      }
    );
  } catch (error) {
    res.status(500).json({ success: false, message: 'Server error', error: error.message });
  }
});

// Update attendance
router.put('/:id', verifyToken, authorize(['admin', 'hr']), validateAttendance, (req, res) => {
  try {
    const errors = validationResult(req);
    if (!errors.isEmpty()) {
      return res.status(400).json({ success: false, errors: errors.array() });
    }

    const { id } = req.params;
    const { time_in, time_out } = req.body;

    connection.query(
      'UPDATE attendance SET time_in = ?, time_out = ? WHERE id = ?',
      [time_in, time_out, id],
      (error, results) => {
        if (error) {
          return res.status(500).json({ success: false, message: 'Database error' });
        }
        if (results.affectedRows === 0) {
          return res.status(404).json({ success: false, message: 'Attendance record not found' });
        }
        res.json({ success: true, message: 'Attendance updated successfully' });
      }
    );
  } catch (error) {
    res.status(500).json({ success: false, message: 'Server error', error: error.message });
  }
});

// Delete attendance
router.delete('/:id', verifyToken, authorize(['admin', 'hr']), (req, res) => {
  try {
    const { id } = req.params;
    connection.query('DELETE FROM attendance WHERE id = ?', [id], (error, results) => {
      if (error) {
        return res.status(500).json({ success: false, message: 'Database error' });
      }
      if (results.affectedRows === 0) {
        return res.status(404).json({ success: false, message: 'Attendance record not found' });
      }
      res.json({ success: true, message: 'Attendance deleted successfully' });
    });
  } catch (error) {
    res.status(500).json({ success: false, message: 'Server error', error: error.message });
  }
});

module.exports = router;
