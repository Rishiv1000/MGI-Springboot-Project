package in.co.srdt.MGI_Commons.mapper.academicStructure;

import in.co.srdt.MGI_Commons.dto.academicStructure.MgiProgramDetailsDto;
import in.co.srdt.MGI_Commons.entity.academicStructure.MgiProgramDetails;
import in.co.srdt.MGI_Commons.repository.academicStructure.MgiCareerDetailsRepository;
import in.co.srdt.MGI_Commons.util.EntityFetcherService;
import org.springframework.stereotype.Component;

@Component
public class MgiProgramDetailsMapper {

    private final EntityFetcherService entityFetcherService;
    private final MgiCareerDetailsRepository mgiCareerDetailsRepository;

    public MgiProgramDetailsMapper(EntityFetcherService entityFetcherService, MgiCareerDetailsRepository mgiCareerDetailsRepository) {
        this.entityFetcherService = entityFetcherService;
        this.mgiCareerDetailsRepository = mgiCareerDetailsRepository;
    }

    public MgiProgramDetails toEntity(MgiProgramDetailsDto dto) {
        if (dto == null) return null;

        MgiProgramDetails details = new MgiProgramDetails();
        details.setMgiProgramDetailsId(dto.mgiProgramDetailsId());
        details.setName(dto.name());
        details.setAcadYear(dto.acadYear());
        details.setIsActive(dto.isActive());
        details.setCreatedBy(dto.createdBy());
        details.setUpdatedBy(dto.updatedBy());
        details.setMgiCareerDetails(entityFetcherService.getEntityById(dto.mgiCareerDetailsId(), mgiCareerDetailsRepository ,"MgiCareerDetails"));
        return details;
    }

    public MgiProgramDetailsDto toDto(MgiProgramDetails details) {
        if (details == null) return null;

        return new MgiProgramDetailsDto(
                details.getMgiProgramDetailsId(),
                details.getName(),
                details.getAcadYear(),
                details.getIsActive(),
                details.getCreatedBy(),
                details.getUpdatedBy(),
                details.getMgiCareerDetails().getMgiCareerDetailsId()
        );

    }
}
