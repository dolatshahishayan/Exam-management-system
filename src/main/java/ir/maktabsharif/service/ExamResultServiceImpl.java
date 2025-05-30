package ir.maktabsharif.service;

import ir.maktabsharif.base.service.BaseServiceImpl;
import ir.maktabsharif.dto.ExamResultFindDTO;
import ir.maktabsharif.dto.ExamResultSaveDTO;
import ir.maktabsharif.dto.ExamResultUpdateDTO;
import ir.maktabsharif.model.Exam;
import ir.maktabsharif.model.ExamResult;
import ir.maktabsharif.model.Student;
import ir.maktabsharif.repository.ExamResultRepository;

public class ExamResultServiceImpl extends BaseServiceImpl<ExamResultSaveDTO, ExamResultUpdateDTO, ExamResultFindDTO, ExamResult, ExamResultRepository> implements ExamResultService {
    public ExamResultServiceImpl(ExamResultRepository repository) {
        super(repository);
    }

    @Override
    public ExamResult mapSaveDTOToEntity(ExamResultSaveDTO examResultSaveDTO) {
        return new ExamResult(
                new Student(
                        examResultSaveDTO.getStudent().getId(),
                        examResultSaveDTO.getStudent().getFirstName(),
                        examResultSaveDTO.getStudent().getLastName(),
                        examResultSaveDTO.getStudent().getUsername()
                ),
                new Exam(
                        examResultSaveDTO.getExam().getId(),
                        examResultSaveDTO.getExam().getTitle(),
                        examResultSaveDTO.getExam().getExamDate()
                ),
                examResultSaveDTO.getScore(),
                examResultSaveDTO.isFinalized(),
                examResultSaveDTO.getStudentAnswers()
        );
    }
    @Override
    public ExamResult mapUpdateDTOToEntity(ExamResultUpdateDTO examResultUpdateDTO) {
        return new ExamResult(
                new Student(
                        examResultUpdateDTO.getStudent().getId(),
                        examResultUpdateDTO.getStudent().getFirstName(),
                        examResultUpdateDTO.getStudent().getLastName(),
                        examResultUpdateDTO.getStudent().getUsername()
                ),
                new Exam(
                        examResultUpdateDTO.getExam().getId(),
                        examResultUpdateDTO.getExam().getTitle(),
                        examResultUpdateDTO.getExam().getExamDate()
                ),
                examResultUpdateDTO.getScore(),
                examResultUpdateDTO.isFinalized(),
                examResultUpdateDTO.getStudentAnswers()
        );
    }
    @Override
    public ExamResultFindDTO mapEntityToFindDTO(ExamResult examResult) {
        return new ExamResultFindDTO(
                examResult.getId(),
                new Student(
                        examResult.getStudent().getId(),
                        examResult.getStudent().getFirstName(),
                        examResult.getStudent().getLastName(),
                        examResult.getStudent().getUsername()
                ),
                new Exam(
                        examResult.getExam().getId(),
                        examResult.getExam().getTitle(),
                        examResult.getExam().getDescription(),
                        examResult.getExam().getExamDate(),
                        examResult.getExam().getDurationHours(),
                        examResult.getExam().getDurationMinutes()
                ),
                examResult.getScore(),
                examResult.isFinalized(),
                examResult.getStudentAnswers()
        );
    }
    @Override
    public ExamResult mapFindDTOToEntity(ExamResultFindDTO examResultFindDTO) {
        return new ExamResult(
                examResultFindDTO.getId(),
                new Student(
                        examResultFindDTO.getStudent().getId(),
                        examResultFindDTO.getStudent().getFirstName(),
                        examResultFindDTO.getStudent().getLastName(),
                        examResultFindDTO.getStudent().getUsername()
                ),
                new Exam(
                        examResultFindDTO.getExam().getId(),
                        examResultFindDTO.getExam().getTitle(),
                        examResultFindDTO.getExam().getExamDate()
                ),
                examResultFindDTO.getScore(),
                examResultFindDTO.isFinalized()
        );
    }
    @Override
    public ExamResultSaveDTO mapEntityToSaveDTO(ExamResult examResult) {
        return new ExamResultSaveDTO(
                new Student(
                        examResult.getStudent().getId(),
                        examResult.getStudent().getFirstName(),
                        examResult.getStudent().getLastName(),
                        examResult.getStudent().getUsername()
                ),
                new Exam(
                        examResult.getExam().getId(),
                        examResult.getExam().getTitle(),
                        examResult.getExam().getDescription(),
                        examResult.getExam().getExamDate(),
                        examResult.getExam().getDurationHours(),
                        examResult.getExam().getDurationMinutes()
                ),
                examResult.getScore(),
                examResult.isFinalized(),
                examResult.getStudentAnswers()
        );
    }
    @Override
    public ExamResultUpdateDTO mapEntityToUpdateDTO(ExamResult examResult) {
        return new ExamResultUpdateDTO(
                examResult.getId(),
                new Student(
                        examResult.getStudent().getId(),
                        examResult.getStudent().getFirstName(),
                        examResult.getStudent().getLastName(),
                        examResult.getStudent().getUsername()
                ),
                new Exam(
                        examResult.getExam().getId(),
                        examResult.getExam().getTitle(),
                        examResult.getExam().getDescription(),
                        examResult.getExam().getExamDate(),
                        examResult.getExam().getDurationHours(),
                        examResult.getExam().getDurationMinutes()
                ),
                examResult.getScore(),
                examResult.isFinalized(),
                examResult.getStudentAnswers()
        );
    }

    @Override
    public ExamResult findOrCreateResult(Student student, Exam exam) {
        repository.beginTransaction();
        ExamResult orCreateResult = repository.findOrCreateResult(student, exam);
        repository.commitTransaction();
        return orCreateResult;
    }
}
