const express = require('express');
const cors = require('cors');
const db = require('./config/db');

const app = express();
const port = process.env.PORT || 3000;

// Middleware
app.use(cors());
app.use(express.json());

// Routes
app.get('/api/meals', async (req, res) => {
    try {
        const [rows] = await db.query('SELECT * FROM meals ORDER BY date DESC');
        res.json(rows);
    } catch (error) {
        console.error('Error fetching meals:', error);
        res.status(500).json({ error: 'Internal server error' });
    }
});

app.get('/api/meals/:id', async (req, res) => {
    try {
        const [rows] = await db.query('SELECT * FROM meals WHERE id = ?', [req.params.id]);
        if (rows.length === 0) {
            return res.status(404).json({ error: 'Meal not found' });
        }
        res.json(rows[0]);
    } catch (error) {
        console.error('Error fetching meal:', error);
        res.status(500).json({ error: 'Internal server error' });
    }
});

app.post('/api/meals', async (req, res) => {
    try {
        const { name, type, calories, protein, carbs, fat, fiber, sugar, notes } = req.body;
        const [result] = await db.query(
            'INSERT INTO meals (name, type, calories, protein, carbs, fat, fiber, sugar, notes) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)',
            [name, type, calories, protein, carbs, fat, fiber, sugar, notes]
        );
        const [newMeal] = await db.query('SELECT * FROM meals WHERE id = ?', [result.insertId]);
        res.status(201).json(newMeal[0]);
    } catch (error) {
        console.error('Error creating meal:', error);
        res.status(500).json({ error: 'Internal server error' });
    }
});

app.put('/api/meals/:id', async (req, res) => {
    try {
        const { name, type, calories, protein, carbs, fat, fiber, sugar, notes } = req.body;
        await db.query(
            'UPDATE meals SET name = ?, type = ?, calories = ?, protein = ?, carbs = ?, fat = ?, fiber = ?, sugar = ?, notes = ? WHERE id = ?',
            [name, type, calories, protein, carbs, fat, fiber, sugar, notes, req.params.id]
        );
        const [updatedMeal] = await db.query('SELECT * FROM meals WHERE id = ?', [req.params.id]);
        res.json(updatedMeal[0]);
    } catch (error) {
        console.error('Error updating meal:', error);
        res.status(500).json({ error: 'Internal server error' });
    }
});

app.delete('/api/meals/:id', async (req, res) => {
    try {
        await db.query('DELETE FROM meals WHERE id = ?', [req.params.id]);
        res.status(204).send();
    } catch (error) {
        console.error('Error deleting meal:', error);
        res.status(500).json({ error: 'Internal server error' });
    }
});

// Start server
app.listen(port, () => {
    console.log(`Server running on port ${port}`);
}); 