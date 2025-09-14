package in.co.srdt.MGI_Commons.mapper.subjectDetails;

import in.co.srdt.MGI_Commons.dto.subjectDetails.MgiSubjectDetailsDto;
import in.co.srdt.MGI_Commons.entity.academicStructure.MgiCareerDetails;
import in.co.srdt.MGI_Commons.entity.subjectDetails.MgiSubjectDetails;
import org.springframework.stereotype.Component;

@Component
public class MgiSubjectDetailsMapper {

    public MgiSubjectDetails toEntity(MgiSubjectDetailsDto dto){
        if (dto == null) return null;

        MgiSubjectDetails details = new MgiSubjectDetails();
        details.setMgiSubjectDetailsId(dto.getMgiSubjectDetailsId());
        details.setCode(dto.getCode());
        details.setIsActive(dto.getIsActive());
        details.setCreatedBy(dto.getCreatedBy());
        details.setUpdatedBy(dto.getUpdatedBy());
        return details;
    }

    public MgiSubjectDetailsDto toDto(MgiSubjectDetails details){
        if (details == null) return null;

        MgiSubjectDetailsDto dto = new MgiSubjectDetailsDto();
        dto.setMgiSubjectDetailsId(details.getMgiSubjectDetailsId());
        dto.setCode(details.getCode());
        dto.setIsActive(details.getIsActive());
        dto.setCreatedBy(details.getCreatedBy());
        dto.setUpdatedBy(details.getUpdatedBy());
        return dto;
    }
}
