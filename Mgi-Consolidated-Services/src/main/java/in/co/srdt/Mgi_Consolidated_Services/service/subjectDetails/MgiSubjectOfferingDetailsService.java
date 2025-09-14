package in.co.srdt.Mgi_Consolidated_Services.service.subjectDetails;


import in.co.srdt.MGI_Commons.dto.subjectDetails.MgiSubjectDetailResponseDto;
import in.co.srdt.MGI_Commons.dto.subjectDetails.MgiSubjectOfferingDetailsDto;
import in.co.srdt.MGI_Commons.entity.subjectDetails.MgiSubjectDetails;
import in.co.srdt.MGI_Commons.entity.subjectDetails.MgiSubjectOfferingDetails;
import in.co.srdt.MGI_Commons.mapper.subjectDetails.MgiSubjectOfferingDetailsMapper;
import in.co.srdt.MGI_Commons.repository.subjectDetails.MgiSubjectObjectiveDetailsRepository;
import in.co.srdt.MGI_Commons.repository.subjectDetails.MgiSubjectOfferingDetailsRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class MgiSubjectOfferingDetailsService {

    private final MgiSubjectOfferingDetailsRepository mgiSubjectOfferingDetailsRepository;
    private final MgiSubjectOfferingDetailsMapper mgiSubjectOfferingDetailsMapper;
    private final MgiSubjectObjectiveDetailsRepository mgiSubjectObjectiveDetailsRepository;


    public MgiSubjectOfferingDetailsService(MgiSubjectOfferingDetailsRepository mgiSubjectOfferingDetailsRepository, MgiSubjectOfferingDetailsMapper mgiSubjectOfferingDetailsMapper, MgiSubjectObjectiveDetailsRepository mgiSubjectObjectiveDetailsRepository) {
        this.mgiSubjectOfferingDetailsRepository = mgiSubjectOfferingDetailsRepository;
        this.mgiSubjectOfferingDetailsMapper = mgiSubjectOfferingDetailsMapper;
        this.mgiSubjectObjectiveDetailsRepository = mgiSubjectObjectiveDetailsRepository;
    }


    public MgiSubjectOfferingDetailsDto saveSubject(MgiSubjectOfferingDetailsDto mgiSubjectOfferingDetailsDto) {
        MgiSubjectOfferingDetails details = mgiSubjectOfferingDetailsMapper.toEntity(mgiSubjectOfferingDetailsDto);
        return mgiSubjectOfferingDetailsMapper.toDto(mgiSubjectOfferingDetailsRepository.save(details));
    }

    public MgiSubjectDetailResponseDto getById(Long offeringId) {

        MgiSubjectOfferingDetails offering = mgiSubjectOfferingDetailsRepository
                .findById(offeringId)
                .orElseThrow(() -> new RuntimeException("Offering not found with id: " + offeringId));

        MgiSubjectDetailResponseDto dto = new MgiSubjectDetailResponseDto();
        dto.setOfferingId(offering.getMgiSubjectOfferingDetailsId());
        dto.setTitle(offering.getTitle());
        dto.setDescription(offering.getDescription());

        MgiSubjectDetails subjectDetails = offering.getMgiSubjectDetails();

        List<Map<String, String>> objectives = mgiSubjectObjectiveDetailsRepository
                .findByMgiSubjectDetails(subjectDetails)
                .stream()
                .map(obj -> Map.of("point", obj.getObjective()))
                .toList();

        dto.setObjectives(objectives);

        return dto;
    }


}
