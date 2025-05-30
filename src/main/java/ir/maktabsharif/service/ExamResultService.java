package ir.maktabsharif.service;

import ir.maktabsharif.base.service.BaseService;
import ir.maktabsharif.dto.ExamResultFindDTO;
import ir.maktabsharif.dto.ExamResultSaveDTO;
import ir.maktabsharif.dto.ExamResultUpdateDTO;
import ir.maktabsharif.model.Exam;
import ir.maktabsharif.model.ExamResult;
import ir.maktabsharif.model.Student;

public interface ExamResultService extends BaseService<ExamResultSaveDTO, ExamResultUpdateDTO, ExamResultFindDTO> {
    ExamResult findOrCreateResult(Student student, Exam exam);
    ExamResultUpdateDTO mapEntityToUpdateDTO(ExamResult examResult);
}
