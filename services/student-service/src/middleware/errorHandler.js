const errorHandler = (err, req, res, next) => {
  console.error('Error:', err.message || err);
  const status = err.statusCode || 500;
  res.status(status).json({
    message: status === 500 ? 'An unexpected error occurred' : err.message,
    details: err.details || null,
  });
};

module.exports = errorHandler;
