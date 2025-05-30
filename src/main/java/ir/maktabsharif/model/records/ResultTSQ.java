package ir.maktabsharif.model.records;

import ir.maktabsharif.dto.QuestionDTO;
import ir.maktabsharif.dto.StudentCourseEnrollmentDTO;
import ir.maktabsharif.dto.TeacherDTO;

import java.util.List;

public record ResultTSQ(TeacherDTO teacherDTO, List<StudentCourseEnrollmentDTO> enrollmentDTOs, List<QuestionDTO> questionDTOs) {
}
