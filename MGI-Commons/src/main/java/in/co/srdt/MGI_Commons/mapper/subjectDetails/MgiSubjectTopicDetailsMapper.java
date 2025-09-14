package in.co.srdt.MGI_Commons.mapper.subjectDetails;

import in.co.srdt.MGI_Commons.dto.subjectDetails.MgiSubjectTopicDetailsDto;
import in.co.srdt.MGI_Commons.entity.subjectDetails.MgiSubjectTopicDetails;
import in.co.srdt.MGI_Commons.repository.subjectDetails.MgiSubjectUnitDetailsRepository;
import in.co.srdt.MGI_Commons.util.EntityFetcherService;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@Component
public class MgiSubjectTopicDetailsMapper {

    private final EntityFetcherService entityFetcherService;
    private final MgiSubjectUnitDetailsRepository mgiSubjectUnitDetailsRepository;

    public MgiSubjectTopicDetailsMapper(EntityFetcherService entityFetcherService, MgiSubjectUnitDetailsRepository mgiSubjectUnitDetailsRepository) {
        this.entityFetcherService = entityFetcherService;
        this.mgiSubjectUnitDetailsRepository = mgiSubjectUnitDetailsRepository;
    }

    public MgiSubjectTopicDetails toEntity(MgiSubjectTopicDetailsDto dto){
        if (dto == null) return null;

        MgiSubjectTopicDetails details = new MgiSubjectTopicDetails();
        details.setMgiSubjectTopicDetailsId(dto.getMgiSubjectTopicDetailsId());
        details.setName(dto.getName());
        details.setDescription(dto.getDescription());
        details.setIsActive(dto.getIsActive());
        details.setMgiUnitDetails(entityFetcherService.getEntityById(dto.getMgiSubjectUnitDetailsId(), mgiSubjectUnitDetailsRepository, "MgiUnitDetails" ));
        details.setCreatedBy(dto.getCreatedBy());
        details.setUpdatedBy(dto.getUpdatedBy());

        return details;
    }

    public MgiSubjectTopicDetailsDto toDto(MgiSubjectTopicDetails details){
        if (details == null) return null;
        MgiSubjectTopicDetailsDto detailsDto = new MgiSubjectTopicDetailsDto();
        detailsDto.setMgiSubjectTopicDetailsId(details.getMgiSubjectTopicDetailsId());
        detailsDto.setName(details.getName());
        detailsDto.setDescription(details.getDescription());
        detailsDto.setIsActive(details.getIsActive());
        detailsDto.setMgiSubjectUnitDetailsId(details.getMgiUnitDetails().getMgiSubjectUnitDetailsId());
        detailsDto.setCreatedBy(details.getCreatedBy());
        detailsDto.setUpdatedBy(details.getUpdatedBy());
        return detailsDto;
    }

//    public Map<String, Object> toMap(MgiSubjectTopicDetails topic) {
//        if (topic == null) return null;
//
//        Map<String, Object> map = new HashMap<>();
//        map.put("topicId", topic.getMgiSubjectTopicDetailsId());
//        map.put("topicName", topic.getName());
//        map.put("description", topic.getDescription());
//        return map;
//    }
}
