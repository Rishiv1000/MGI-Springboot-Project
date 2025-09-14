package in.co.srdt.MGI_Commons.mapper.subjectDetails;

import in.co.srdt.MGI_Commons.dto.subjectDetails.MgiProgramSubjectDetailsDto;
import in.co.srdt.MGI_Commons.entity.subjectDetails.MgiProgramSubjectDetails;
import org.springframework.stereotype.Component;

@Component
public class MgiProgramSubjectDetailsMapper {

    public MgiProgramSubjectDetails toEntity(MgiProgramSubjectDetailsDto dto){
        if (dto == null) return null;

        MgiProgramSubjectDetails details = new MgiProgramSubjectDetails();
        details.setMgiProgramSubjectDetailsId(dto.getMgiProgramSubjectDetailsId());
        details.setMgiProgramDetailsId(dto.getMgiProgramDetailsId());
        details.setMgiSubjectDetailsId(dto.getMgiSubjectDetailsId());
        details.setCreatedBy(dto.getCreatedBy());
        details.setUpdatedBy(dto.getUpdatedBy());
        return details;
    }

    public MgiProgramSubjectDetailsDto toDto(MgiProgramSubjectDetails details){
        if (details == null) return null;

        MgiProgramSubjectDetailsDto detailsDto = new MgiProgramSubjectDetailsDto();
        detailsDto.setMgiProgramSubjectDetailsId(details.getMgiProgramSubjectDetailsId());
        detailsDto.setMgiSubjectDetailsId(details.getMgiSubjectDetailsId());
        detailsDto.setMgiProgramDetailsId(details.getMgiProgramDetailsId());
        detailsDto.setCreatedBy(details.getCreatedBy());
        detailsDto.setUpdatedBy(details.getUpdatedBy());
        return detailsDto;
    }
}
