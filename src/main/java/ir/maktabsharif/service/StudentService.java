package ir.maktabsharif.service;

import ir.maktabsharif.base.service.BaseService;
import ir.maktabsharif.dto.StudentFindDTO;
import ir.maktabsharif.dto.StudentSaveDTO;
import ir.maktabsharif.dto.StudentUpdateDTO;
import ir.maktabsharif.model.Student;

import java.util.Map;

public interface StudentService extends BaseService<StudentSaveDTO, StudentUpdateDTO, StudentFindDTO> {
    StudentFindDTO register(StudentSaveDTO student);
    Student mapFindDTOToEntity(StudentFindDTO studentFindDTO);
    StudentUpdateDTO mapEntityToUpdateDTO(Student student);
    void gradeExam(Integer examID, Integer studentId, Map<Integer,Integer> manualScores);
}
