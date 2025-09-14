package in.co.srdt.Mgi_Consolidated_Services.service.academicStructure;

import in.co.srdt.MGI_Commons.dto.academicStructure.MgiSubjectInstructorDetailsDto;
import in.co.srdt.MGI_Commons.entity.academicStructure.MgiFacultyDetails;
import in.co.srdt.MGI_Commons.entity.academicStructure.MgiSubjectInstructorDetails;
import in.co.srdt.MGI_Commons.entity.subjectDetails.MgiSubjectOfferingDetails;
import in.co.srdt.MGI_Commons.mapper.academicStructure.MgiSubjectInstructorDetailsMapper;
import in.co.srdt.MGI_Commons.repository.academicStructure.MgiFacultyDetailsRepository;
import in.co.srdt.MGI_Commons.repository.academicStructure.MgiSubjectInstructorDetailsRepository;
import in.co.srdt.MGI_Commons.repository.subjectDetails.MgiSubjectOfferingDetailsRepository;
import org.springframework.stereotype.Service;


@Service
public class MgiSubjectInstructorDetailsService {

    private final MgiSubjectInstructorDetailsRepository mgiSubjectInstructorDetailsRepository;
    private final MgiSubjectOfferingDetailsRepository mgiSubjectOfferingDetailsRepository;
    private final MgiFacultyDetailsRepository mgiFacultyDetailsRepository;
    private final MgiSubjectInstructorDetailsMapper mgiSubjectInstructorDetailsMapper;

    public MgiSubjectInstructorDetailsService(MgiSubjectInstructorDetailsRepository mgiSubjectInstructorDetailsRepository,
                                              MgiSubjectOfferingDetailsRepository mgiSubjectOfferingDetailsRepository,
                                              MgiFacultyDetailsRepository mgiFacultyDetailsRepository,
                                              MgiSubjectInstructorDetailsMapper mgiSubjectInstructorDetailsMapper
                                             ) {
        this.mgiSubjectInstructorDetailsRepository = mgiSubjectInstructorDetailsRepository;
        this.mgiSubjectOfferingDetailsRepository = mgiSubjectOfferingDetailsRepository;
        this.mgiFacultyDetailsRepository = mgiFacultyDetailsRepository;
        this.mgiSubjectInstructorDetailsMapper = mgiSubjectInstructorDetailsMapper;
    }

    public MgiSubjectInstructorDetailsDto createSubjectInstructor(MgiSubjectInstructorDetailsDto mgiSubjectInstructorDetailsDto) {
        boolean exists = mgiSubjectInstructorDetailsRepository
                .existsByMgiSubjectOffering_MgiSubjectOfferingDetailsId(mgiSubjectInstructorDetailsDto.getMgiSubjectOfferingId());

        if (exists) {
            throw new RuntimeException("This subject offering is already assigned to a faculty.");
        }

        MgiFacultyDetails faculty = mgiFacultyDetailsRepository.findById(mgiSubjectInstructorDetailsDto.getMgiFacultyDetailsId())
                .orElseThrow(() -> new RuntimeException("Faculty not found"));

        MgiSubjectOfferingDetails offering = mgiSubjectOfferingDetailsRepository.findById(mgiSubjectInstructorDetailsDto.getMgiSubjectOfferingId())
                .orElseThrow(() -> new RuntimeException("Subject Offering not found"));

        MgiSubjectInstructorDetails mappedEntity = mgiSubjectInstructorDetailsMapper.toEntity(mgiSubjectInstructorDetailsDto);
        MgiSubjectInstructorDetails savedEntity = mgiSubjectInstructorDetailsRepository.save(mappedEntity);
        return MgiSubjectInstructorDetailsMapper.toDto(savedEntity);
    }

}