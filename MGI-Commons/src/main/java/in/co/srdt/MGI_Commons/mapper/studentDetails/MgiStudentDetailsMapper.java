package in.co.srdt.MGI_Commons.mapper.studentDetails;

import in.co.srdt.MGI_Commons.dto.studentDetails.MgiStudentDetailsDto;
import in.co.srdt.MGI_Commons.entity.studentDetails.MgiStudentDetails;
import in.co.srdt.MGI_Commons.entity.userManagement.MgiUserDetails;

public class MgiStudentDetailsMapper {

    public static MgiStudentDetailsDto toDTO(MgiStudentDetails entity) {
        if (entity == null) return null;

        MgiStudentDetailsDto dto = new MgiStudentDetailsDto();
        dto.setMgiStudentDetailsId(entity.getMgiStudentDetailsId());
        dto.setRollNo(entity.getRollNo());
        dto.setMgiCareerDetailsId(entity.getMgiCareerDetailsId());
        dto.setMgiProgramDetailsId(entity.getMgiProgramDetailsId());
        dto.setCreatedBy(entity.getCreatedBy());
        dto.setUpdatedBy(entity.getUpdatedBy());

        if (entity.getMgiUserDetails() != null) {
            dto.setUserDetailsId(entity.getMgiUserDetails().getMgiUserDetailsId());
        }

        return dto;
    }

    public static MgiStudentDetails toEntity(MgiStudentDetailsDto dto) {
        if (dto == null) return null;

        MgiStudentDetails entity = new MgiStudentDetails();
        entity.setMgiStudentDetailsId(dto.getMgiStudentDetailsId());
        entity.setRollNo(dto.getRollNo());
        entity.setMgiCareerDetailsId(dto.getMgiCareerDetailsId());
        entity.setMgiProgramDetailsId(dto.getMgiProgramDetailsId());
        entity.setCreatedBy(dto.getCreatedBy());
        entity.setUpdatedBy(dto.getUpdatedBy());

        if (dto.getUserDetailsId() != null) {
            MgiUserDetails user = new MgiUserDetails();
            user.setMgiUserDetailsId(dto.getUserDetailsId());
            entity.setMgiUserDetails(user);
        }

        return entity;
    }
}