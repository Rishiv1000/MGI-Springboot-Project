package in.co.srdt.Mgi_Consolidated_Services.service.subjectDetails;

import in.co.srdt.MGI_Commons.dto.subjectDetails.MgiSubjectUnitDetailsDto;
import in.co.srdt.MGI_Commons.dto.subjectDetails.MgiSubjectUnitDetailsResponseDto;
import in.co.srdt.MGI_Commons.entity.subjectDetails.MgiSubjectUnitDetails;
import in.co.srdt.MGI_Commons.mapper.subjectDetails.MgiSubjectUnitDetailsMapper;
import in.co.srdt.MGI_Commons.repository.subjectDetails.MgiSubjectTopicDetailsRepository;
import in.co.srdt.MGI_Commons.repository.subjectDetails.MgiSubjectUnitDetailsRepository;
import in.co.srdt.MGI_Commons.repository.subjectDetails.MgiSubjectUnitOutcomeDetailsRepository;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class MgiSubjectUnitDetailsService {

    private final MgiSubjectUnitDetailsMapper mgiSubjectUnitDetailsMapper;
    private final MgiSubjectUnitDetailsRepository mgiSubjectUnitDetailsRepository;
    private final MgiSubjectTopicDetailsRepository mgiSubjectTopicDetailsRepository;
    private final MgiSubjectUnitOutcomeDetailsRepository mgiSubjectUnitOutcomeDetailsRepository;

    public MgiSubjectUnitDetailsService(MgiSubjectUnitDetailsMapper mgiSubjectUnitDetailsMapper, MgiSubjectUnitDetailsRepository mgiSubjectUnitDetailsRepository, MgiSubjectTopicDetailsRepository mgiSubjectTopicDetailsRepository, MgiSubjectUnitOutcomeDetailsRepository mgiSubjectUnitOutcomeDetailsRepository) {
        this.mgiSubjectUnitDetailsMapper = mgiSubjectUnitDetailsMapper;
        this.mgiSubjectUnitDetailsRepository = mgiSubjectUnitDetailsRepository;
        this.mgiSubjectTopicDetailsRepository = mgiSubjectTopicDetailsRepository;
        this.mgiSubjectUnitOutcomeDetailsRepository = mgiSubjectUnitOutcomeDetailsRepository;
    }

    public MgiSubjectUnitDetailsDto saveSubjectTopic(MgiSubjectUnitDetailsDto mgiSubjectUnitDetailsDto) {
        MgiSubjectUnitDetails mgiSubjectUnitDetails = mgiSubjectUnitDetailsMapper.toEntity(mgiSubjectUnitDetailsDto);
        return mgiSubjectUnitDetailsMapper.toDto(mgiSubjectUnitDetailsRepository.save(mgiSubjectUnitDetails));
    }

    public List<MgiSubjectUnitDetailsResponseDto> getAllTopicsBySubjectUnitId(Long subjectDetailsId) {

        List<MgiSubjectUnitDetails> units = mgiSubjectUnitDetailsRepository
                .findByMgiSubjectDetails_MgiSubjectDetailsId(subjectDetailsId);

        return units.stream().map(unit -> {
            MgiSubjectUnitDetailsResponseDto dto = new MgiSubjectUnitDetailsResponseDto();
            dto.setSubjectUnitId(unit.getMgiSubjectUnitDetailsId());
            dto.setName(unit.getName());
            dto.setDescription(unit.getDescription());

            List<Map<String, String>> outcomes = mgiSubjectUnitOutcomeDetailsRepository
                    .findByMgiSubjectUnitDetails(unit)
                    .stream()
                    .map(out -> Map.of("point", out.getDescription()))
                    .toList();
            dto.setOutcomes(outcomes);

            List<Map<String, Object>> topicName = mgiSubjectTopicDetailsRepository
                    .findByMgiSubjectUnitDetails(unit)
                    .stream()
                    .map(topic -> {
                        Map<String, Object> map = new HashMap<>();
                        map.put("topicId", topic.getMgiSubjectTopicDetailsId());
                        map.put("name", topic.getName());
                        map.put("topicDescription", topic.getDescription());
                        return map;
                    })
                    .toList();

            dto.setTopics(topicName);
            dto.setTopicCount(topicName.size());

            return dto;
        }).toList();
    }

}
