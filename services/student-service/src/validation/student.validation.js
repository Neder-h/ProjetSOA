const Joi = require('joi');

const createStudentSchema = Joi.object({
  firstName: Joi.string().required(),
  lastName: Joi.string().required(),
  email: Joi.string().email().required(),
  dateOfBirth: Joi.date().optional(),
  level: Joi.string().optional(),
  classGroup: Joi.string().optional(),
  registrationNumber: Joi.string().required()
});

const updateStudentSchema = Joi.object({
  firstName: Joi.string().optional(),
  lastName: Joi.string().optional(),
  email: Joi.string().email().optional(),
  dateOfBirth: Joi.date().optional(),
  level: Joi.string().optional(),
  classGroup: Joi.string().optional(),
  registrationNumber: Joi.string().optional()
});

module.exports = {
  createStudentSchema,
  updateStudentSchema
};