const Student = require('../models/student.model');
const { createStudentSchema, updateStudentSchema } = require('../validation/student.validation');

const buildValidationError = (validationError) => {
  const error = new Error('Validation failed');
  error.statusCode = 400;
  error.details = validationError.details.map((detail) => detail.message);
  return error;
};

const getAllStudents = async (req, res, next) => {
  try {
    const students = await Student.find().exec();
    res.json(students);
  } catch (err) {
    next(err);
  }
};

const getStudentById = async (req, res, next) => {
  try {
    const { id } = req.params;
    const student = await Student.findById(id).exec();
    if (!student) {
      return res.status(404).json({ error: 'Student not found' });
    }
    res.json(student);
  } catch (err) {
    next(err);
  }
};

const createStudent = async (req, res, next) => {
  try {
    const { error } = createStudentSchema.validate(req.body, { abortEarly: false });
    if (error) {
      throw buildValidationError(error);
    }

    const student = await Student.create(req.body);
    res.status(201).json(student);
  } catch (err) {
    next(err);
  }
};

const updateStudent = async (req, res, next) => {
  try {
    const { id } = req.params;
    const { error } = updateStudentSchema.validate(req.body, { abortEarly: false });
    if (error) {
      throw buildValidationError(error);
    }

    const student = await Student.findByIdAndUpdate(id, req.body, { new: true, runValidators: true }).exec();
    if (!student) {
      return res.status(404).json({ error: 'Student not found' });
    }
    res.json(student);
  } catch (err) {
    next(err);
  }
};

const deleteStudent = async (req, res, next) => {
  try {
    const { id } = req.params;
    const student = await Student.findByIdAndDelete(id).exec();
    if (!student) {
      return res.status(404).json({ error: 'Student not found' });
    }
    res.status(204).end();
  } catch (err) {
    next(err);
  }
};

module.exports = {
  getAllStudents,
  getStudentById,
  createStudent,
  updateStudent,
  deleteStudent,
};