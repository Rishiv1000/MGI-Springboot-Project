package in.co.srdt.MGI_Commons.mapper.subjectDetails;

import in.co.srdt.MGI_Commons.dto.subjectDetails.MgiSubjectUnitDetailsDto;
import in.co.srdt.MGI_Commons.entity.subjectDetails.MgiSubjectUnitDetails;
import in.co.srdt.MGI_Commons.repository.subjectDetails.MgiSubjectDetailsRepository;
import in.co.srdt.MGI_Commons.util.EntityFetcherService;
import org.springframework.stereotype.Component;

@Component
public class MgiSubjectUnitDetailsMapper {

    private final EntityFetcherService entityFetcherService;
    private final MgiSubjectDetailsRepository mgiSubjectDetailsRepository;

    public MgiSubjectUnitDetailsMapper(EntityFetcherService entityFetcherService, MgiSubjectDetailsRepository mgiSubjectDetailsRepository) {
        this.entityFetcherService = entityFetcherService;
        this.mgiSubjectDetailsRepository = mgiSubjectDetailsRepository;
    }

    public MgiSubjectUnitDetails toEntity(MgiSubjectUnitDetailsDto dto){
        if (dto == null) return null;

        MgiSubjectUnitDetails details = new MgiSubjectUnitDetails();
        details.setMgiSubjectUnitDetailsId(dto.getMgiSubjectUnitDetailsId());
        details.setName(dto.getName());
        details.setDescription(dto.getDescription());
        details.setIsActive(dto.getIsActive());
        details.setMgiSubjectDetails(entityFetcherService.getEntityById(dto.getMgiSubjectDetailsId(), mgiSubjectDetailsRepository, "MgiSubjectDetails"));
        details.setCreatedBy(dto.getCreatedBy());
        details.setUpdatedBy(dto.getUpdatedBy());
        return details;
    }

    public MgiSubjectUnitDetailsDto toDto(MgiSubjectUnitDetails details){
        if (details == null) return null;

        MgiSubjectUnitDetailsDto detailsDto = new MgiSubjectUnitDetailsDto();
        detailsDto.setMgiSubjectUnitDetailsId(details.getMgiSubjectUnitDetailsId());
        detailsDto.setName(details.getName());
        detailsDto.setDescription(details.getDescription());
        detailsDto.setIsActive(details.getIsActive());
        detailsDto.setMgiSubjectDetailsId(details.getMgiSubjectDetails().getMgiSubjectDetailsId());
        detailsDto.setCreatedBy(details.getCreatedBy());
        detailsDto.setUpdatedBy(details.getUpdatedBy());
        return detailsDto;
    }


}
