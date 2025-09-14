package in.co.srdt.MGI_Commons.mapper.subjectDetails;

import in.co.srdt.MGI_Commons.dto.subjectDetails.MgiSubjectOfferingDetailsDto;
import in.co.srdt.MGI_Commons.entity.subjectDetails.MgiSubjectOfferingDetails;
import in.co.srdt.MGI_Commons.repository.subjectDetails.MgiSubjectDetailsRepository;
import in.co.srdt.MGI_Commons.util.EntityFetcherService;
import org.springframework.stereotype.Component;

@Component
public class MgiSubjectOfferingDetailsMapper {

    private final EntityFetcherService entityFetcherService;
    private final MgiSubjectDetailsRepository mgiSubjectDetailsRepository;

    public MgiSubjectOfferingDetailsMapper(EntityFetcherService entityFetcherService, MgiSubjectDetailsRepository mgiSubjectDetailsRepository) {
        this.entityFetcherService = entityFetcherService;
        this.mgiSubjectDetailsRepository = mgiSubjectDetailsRepository;
    }

    public MgiSubjectOfferingDetailsDto toDto(MgiSubjectOfferingDetails subjectOffering) {
        MgiSubjectOfferingDetailsDto dto = new MgiSubjectOfferingDetailsDto();
        dto.setMgiSubjectOfferingDetailsId(subjectOffering.getMgiSubjectOfferingDetailsId());
        dto.setDescription(subjectOffering.getDescription());
        dto.setTitle(subjectOffering.getTitle());
        dto.setEffectiveSequence(subjectOffering.getEffectiveSequence());
        dto.setEffectiveStartDate(subjectOffering.getEffectiveStartDate());
        dto.setEffectiveStartDate(subjectOffering.getEffectiveEndDate());
        dto.setIsActive(subjectOffering.getIsActive());
        dto.setCreatedBy(subjectOffering.getCreatedBy());
        dto.setUpdatedBy(subjectOffering.getUpdatedBy());
        dto.setMgiSubjectDetailsId(subjectOffering.getMgiSubjectDetails().getMgiSubjectDetailsId());
        return dto;


    }

    public MgiSubjectOfferingDetails toEntity(MgiSubjectOfferingDetailsDto dto) {
        MgiSubjectOfferingDetails subjectOffering = new MgiSubjectOfferingDetails();
        subjectOffering.setTitle(dto.getTitle());
        subjectOffering.setEffectiveSequence(dto.getEffectiveSequence());
        subjectOffering.setMgiSubjectOfferingDetailsId(dto.getMgiSubjectOfferingDetailsId());
        subjectOffering.setDescription(dto.getDescription());
        subjectOffering.setEffectiveStartDate(dto.getEffectiveStartDate());
        subjectOffering.setEffectiveEndDate(dto.getEffectiveEndDate());
        subjectOffering.setIsActive(dto.getIsActive());
        subjectOffering.setCreatedBy(dto.getCreatedBy());
        subjectOffering.setUpdatedBy(dto.getUpdatedBy());
        subjectOffering.setMgiSubjectDetails(entityFetcherService.getEntityById(dto.getMgiSubjectDetailsId(), mgiSubjectDetailsRepository, "MgiSubjectDetails"));
        return subjectOffering;
    }
}
