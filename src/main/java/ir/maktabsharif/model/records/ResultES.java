package ir.maktabsharif.model.records;

import ir.maktabsharif.dto.ExamResultDTO;
import ir.maktabsharif.dto.StudentCourseEnrollmentDTO;

import java.util.List;

public record ResultES(List<ExamResultDTO> examResults, List<StudentCourseEnrollmentDTO> enrollments) {
}
