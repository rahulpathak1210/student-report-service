const asyncHandler = require("express-async-handler");
const { getAllStudents, addNewStudent, getStudentDetail, setStudentStatus, updateStudent } = require("./students-service");

const handleGetAllStudents = asyncHandler(async (req, res) => {
  const payload = req.query; // filters like name, className, section, roll
  const students = await getAllStudents(payload);
  res.status(200).json(students);
});

// POST /students
const handleAddStudent = asyncHandler(async (req, res) => {
  const payload = req.body;
  const result = await addNewStudent(payload);
  res.status(201).json(result);
});

// PUT /students/:id
const handleUpdateStudent = asyncHandler(async (req, res) => {
  const payload = { ...req.body, id: req.params.id };
  const result = await updateStudent(payload);
  res.status(200).json(result);
});

// GET /students/:id
const handleGetStudentDetail = asyncHandler(async (req, res) => {
  const studentId = req.params.id;
  const student = await getStudentDetail(studentId);
  res.status(200).json(student);
});

// PATCH /students/:id/status
const handleStudentStatus = asyncHandler(async (req, res) => {
  const { status, reviewerId } = req.body;
  const userId = req.params.id;
  const result = await setStudentStatus({ userId, reviewerId, status });
  res.status(200).json(result);
});

module.exports = {
    handleGetAllStudents,
    handleGetStudentDetail,
    handleAddStudent,
    handleStudentStatus,
    handleUpdateStudent,
};
