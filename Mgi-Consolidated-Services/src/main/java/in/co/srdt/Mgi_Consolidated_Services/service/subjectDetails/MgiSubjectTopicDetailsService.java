package in.co.srdt.Mgi_Consolidated_Services.service.subjectDetails;


import in.co.srdt.MGI_Commons.dto.subjectDetails.MgiSubjectTopicDetailsDto;
import in.co.srdt.MGI_Commons.entity.subjectDetails.MgiSubjectTopicDetails;
import in.co.srdt.MGI_Commons.mapper.subjectDetails.MgiSubjectTopicDetailsMapper;
import in.co.srdt.MGI_Commons.repository.subjectDetails.MgiSubjectTopicDetailsRepository;
import org.springframework.stereotype.Service;

@Service
public class MgiSubjectTopicDetailsService {

    private final MgiSubjectTopicDetailsMapper mgiSubjectTopicDetailsMapper;
    private final MgiSubjectTopicDetailsRepository mgiSubjectTopicDetailsRepository;

    public MgiSubjectTopicDetailsService(MgiSubjectTopicDetailsMapper mgiSubjectTopicDetailsMapper, MgiSubjectTopicDetailsRepository mgiSubjectTopicDetailsRepository) {
        this.mgiSubjectTopicDetailsMapper = mgiSubjectTopicDetailsMapper;
        this.mgiSubjectTopicDetailsRepository = mgiSubjectTopicDetailsRepository;
    }


    public MgiSubjectTopicDetailsDto saveSubjectTopic(MgiSubjectTopicDetailsDto mgiSubjectTopicDetailsDto) {
        MgiSubjectTopicDetails mgiSubjectTopicDetails = mgiSubjectTopicDetailsMapper.toEntity(mgiSubjectTopicDetailsDto);
        return mgiSubjectTopicDetailsMapper.toDto(mgiSubjectTopicDetailsRepository.save(mgiSubjectTopicDetails));
    }

    public MgiSubjectTopicDetailsDto getBySubjectTopicId(Long subjectTopicId) {
        return mgiSubjectTopicDetailsRepository.findById(subjectTopicId)
                .map(mgiSubjectTopicDetailsMapper::toDto)
                .orElseThrow(() -> new RuntimeException("Topic not found with id: " + subjectTopicId));
    }
}
