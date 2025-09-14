package in.co.srdt.MGI_Commons.mapper.subjectDetails;

import in.co.srdt.MGI_Commons.dto.subjectDetails.MgiSubjectUnitOutcomeDetailsDto;
import in.co.srdt.MGI_Commons.entity.subjectDetails.MgiSubjectUnitOutcomeDetails;
import in.co.srdt.MGI_Commons.repository.subjectDetails.MgiSubjectUnitDetailsRepository;
import in.co.srdt.MGI_Commons.util.EntityFetcherService;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class MgiSubjectUnitOutcomeDetailsMapper {

    private final EntityFetcherService entityFetcherService;
    private final MgiSubjectUnitDetailsRepository mgiSubjectUnitDetailsRepository;

    public MgiSubjectUnitOutcomeDetailsMapper(EntityFetcherService entityFetcherService, MgiSubjectUnitDetailsRepository mgiSubjectUnitDetailsRepository) {
        this.entityFetcherService = entityFetcherService;
        this.mgiSubjectUnitDetailsRepository = mgiSubjectUnitDetailsRepository;
    }

    public MgiSubjectUnitOutcomeDetails toEntity(MgiSubjectUnitOutcomeDetailsDto detailsDto){
        if (detailsDto == null) return null;

        MgiSubjectUnitOutcomeDetails details = new MgiSubjectUnitOutcomeDetails();
        details.setMgiSubjectUnitOutcomeDetailsId(detailsDto.getMgiSubjectUnitOutcomeDetailsId());
        details.setDescription(detailsDto.getDescription());
        details.setMgiUnitDetails(entityFetcherService.getEntityById(detailsDto.getMgiSubjectUnitDetailsId(), mgiSubjectUnitDetailsRepository, "MgiUnitDetails"));
        details.setCreatedBy(detailsDto.getCreatedBy());
        details.setUpdatedBy(detailsDto.getUpdatedBy());
        return details;
    }

    public MgiSubjectUnitOutcomeDetailsDto toDto(MgiSubjectUnitOutcomeDetails details){
        if (details == null) return null;

        MgiSubjectUnitOutcomeDetailsDto detailsDto = new MgiSubjectUnitOutcomeDetailsDto();
        detailsDto.setMgiSubjectUnitOutcomeDetailsId(details.getMgiSubjectUnitOutcomeDetailsId());
        detailsDto.setDescription(details.getDescription());
        detailsDto.setMgiSubjectUnitDetailsId(details.getMgiUnitDetails().getMgiSubjectUnitDetailsId());
        detailsDto.setCreatedBy(details.getCreatedBy());
        detailsDto.setUpdatedBy(details.getUpdatedBy());
        return detailsDto;
    }

//    public Map<String, String> toMap(MgiSubjectUnitOutcomeDetails outcome) {
//        if (outcome == null) return null;
//        return Map.of("point", outcome.getDescription());
//    }
}
