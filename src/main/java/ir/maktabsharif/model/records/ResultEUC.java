package ir.maktabsharif.model.records;

import ir.maktabsharif.dto.CourseDTO;
import ir.maktabsharif.dto.ExamDTO;
import ir.maktabsharif.dto.UserDTO;

public record ResultEUC(ExamDTO examDTO, UserDTO creatorDTO, CourseDTO courseDTO) {
}
