package in.co.srdt.Mgi_Consolidated_Services.service.subjectDetails;

import in.co.srdt.MGI_Commons.dto.subjectDetails.MgiSubjectDetailsDto;
import in.co.srdt.MGI_Commons.entity.subjectDetails.MgiSubjectDetails;
import in.co.srdt.MGI_Commons.mapper.subjectDetails.MgiSubjectDetailsMapper;
import in.co.srdt.MGI_Commons.repository.subjectDetails.MgiSubjectDetailsRepository;
import org.springframework.stereotype.Service;

@Service
public class MgiSubjectDetailsService {

    private final MgiSubjectDetailsRepository mgiSubjectDetailsRepository;
    private final MgiSubjectDetailsMapper mgiSubjectDetailsMapper;


    public MgiSubjectDetailsService(MgiSubjectDetailsRepository mgiSubjectDetailsRepository, MgiSubjectDetailsMapper mgiSubjectDetailsMapper) {
        this.mgiSubjectDetailsRepository = mgiSubjectDetailsRepository;
        this.mgiSubjectDetailsMapper = mgiSubjectDetailsMapper;
    }

    public MgiSubjectDetailsDto saveSubject(MgiSubjectDetailsDto mgiSubjectDetailsDto) {
        MgiSubjectDetails mgiSubjectDetails = mgiSubjectDetailsMapper.toEntity(mgiSubjectDetailsDto);
        return mgiSubjectDetailsMapper.toDto(mgiSubjectDetailsRepository.save(mgiSubjectDetails));
    }

}
