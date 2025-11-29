const mongoose = require('mongoose');

const studentSchema = new mongoose.Schema(
  {
    firstName: { type: String, required: true },
    lastName: { type: String, required: true },
    email: { type: String, required: true, unique: true, lowercase: true },
    dateOfBirth: { type: Date },
    level: { type: String },
    classGroup: { type: String },
    registrationNumber: { type: String, required: true, unique: true }
  },
  {
    timestamps: true
  }
);

module.exports = mongoose.model('Student', studentSchema);