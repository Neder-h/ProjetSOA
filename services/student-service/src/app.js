const express = require('express');
const cors = require('cors');
const morgan = require('morgan');

const connectDB = require('./config/db');
const studentsRouter = require('./routes/student.routes');
const errorHandler = require('./middleware/errorHandler');

const app = express();

connectDB();

app.use(morgan('dev'));
app.use(cors());
app.use(express.json());

app.use('/students', studentsRouter);

app.get('/health', (req, res) => {
	res.json({ service: 'student-service', status: 'UP' });
});

app.use(errorHandler);

module.exports = app;