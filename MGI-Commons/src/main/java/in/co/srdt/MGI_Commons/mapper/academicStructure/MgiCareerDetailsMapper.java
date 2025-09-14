package in.co.srdt.MGI_Commons.mapper.academicStructure;

import in.co.srdt.MGI_Commons.dto.academicStructure.MgiCareerDetailsDto;
import in.co.srdt.MGI_Commons.entity.academicStructure.MgiCareerDetails;
import org.springframework.stereotype.Component;

@Component
public class MgiCareerDetailsMapper {

    public MgiCareerDetailsDto toDto(MgiCareerDetails details) {
        if (details == null) return null;

        return new MgiCareerDetailsDto(
                details.getMgiCareerDetailsId(),
                details.getName(),
                details.getDescription(),
                details.getIsActive(),
                details.getCreatedBy(),
                details.getUpdatedBy()
        );
    }
}
