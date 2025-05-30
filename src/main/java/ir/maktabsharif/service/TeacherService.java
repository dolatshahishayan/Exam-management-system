package ir.maktabsharif.service;

import ir.maktabsharif.base.service.BaseService;
import ir.maktabsharif.dto.TeacherFindDTO;
import ir.maktabsharif.dto.TeacherSaveDTO;
import ir.maktabsharif.dto.TeacherUpdateDTO;
import ir.maktabsharif.model.Teacher;

public interface TeacherService extends BaseService<TeacherSaveDTO, TeacherUpdateDTO, TeacherFindDTO> {
    TeacherFindDTO register(TeacherSaveDTO teacherSaveDTO);
    Teacher mapFindDTOToEntity(TeacherFindDTO teacherFindDTO);
}
