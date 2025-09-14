package in.co.srdt.Mgi_Consolidated_Services.service.studentDetails;

import in.co.srdt.MGI_Commons.dto.studentDetails.MgiStudentEnrollDetailsDto;
import in.co.srdt.MGI_Commons.dto.subjectDetails.MgiSubjectInfoDto;
import in.co.srdt.MGI_Commons.entity.studentDetails.MgiStudentDetails;
import in.co.srdt.MGI_Commons.entity.studentDetails.MgiStudentEnrollDetails;
import in.co.srdt.MGI_Commons.entity.subjectDetails.MgiSubjectOfferingDetails;
import in.co.srdt.MGI_Commons.mapper.studentDetails.MgiStudentEnrollDetailsMapper;
import in.co.srdt.MGI_Commons.repository.studentDetails.MgiStudentEnrollDetailsRepository;
import in.co.srdt.MGI_Commons.repository.studentDetails.MgiStudentDetailsRepository;
import in.co.srdt.MGI_Commons.repository.subjectDetails.MgiSubjectOfferingDetailsRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

@Service
public class MgiStudentEnrollService {

    private final MgiStudentEnrollDetailsRepository enrollRepo;
    private final MgiStudentDetailsRepository studentRepo;
    private final MgiSubjectOfferingDetailsRepository subjectRepo;
    private final MgiStudentEnrollDetailsMapper mapper;

    public MgiStudentEnrollService(MgiStudentEnrollDetailsRepository enrollRepo,
                                   MgiStudentDetailsRepository studentRepo,
                                   MgiSubjectOfferingDetailsRepository subjectRepo,
                                   MgiStudentEnrollDetailsMapper mapper) {
        this.enrollRepo = enrollRepo;
        this.studentRepo = studentRepo;
        this.subjectRepo = subjectRepo;
        this.mapper = mapper;
    }

    
    @Transactional
    public MgiStudentEnrollDetailsDto enrollStudent(MgiStudentEnrollDetailsDto request) {
        try {
            MgiStudentDetails student = studentRepo.findByMgiUserDetails_MgiUserDetailsId(request.getUserDetailsId())
                    .orElseThrow(() -> new RuntimeException("Student not found with User ID: " + request.getUserDetailsId()));

            MgiSubjectOfferingDetails subject = subjectRepo.findById(request.getSubjectId())
                    .orElseThrow(() -> new RuntimeException("Subject not found with ID: " + request.getSubjectId()));

            boolean alreadyEnrolled = enrollRepo.findByMgiStudentDetails_MgiUserDetails_MgiUserDetailsId(student.getMgiUserDetails().getMgiUserDetailsId())
                    .stream()
                    .anyMatch(e -> e.getMgiSubjectOffering().getMgiSubjectOfferingDetailsId().equals(request.getSubjectId()));

            if (alreadyEnrolled) {
                throw new RuntimeException("Student is already enrolled in this subject!");
            }

            MgiStudentEnrollDetails entity = new MgiStudentEnrollDetails();
            entity.setMgiStudentDetails(student);
            entity.setMgiSubjectOffering(subject);
            entity.setIsActive(true);

            enrollRepo.save(entity);

            return request;
        } catch (RuntimeException e) {
            throw e;
        } catch (Exception e) {
            throw new RuntimeException("Error while enrolling student: " + e.getMessage());
        }
    }


    //    Fetch enrolled + not enrolled subjects
    public Map<String, List<MgiSubjectInfoDto>> getEnrolledAndNotEnrolledByUserId(String userDetailsId) {
        Map<String, List<MgiSubjectInfoDto>> response = new LinkedHashMap<>();
        try {
            List<MgiSubjectInfoDto> enrolled = enrollRepo.findEnrolledSubjects(userDetailsId);
            List<MgiSubjectInfoDto> notEnrolled = enrollRepo.findNotEnrolledSubjects(userDetailsId);

            response.put("enrolled", enrolled);
            response.put("notEnrolled", notEnrolled);
        } catch (Exception e) {
            response.put("enrolled", Collections.emptyList());
            response.put("notEnrolled", Collections.emptyList());
        }
        return response;
    }


    @Transactional
    public MgiStudentEnrollDetailsDto enrollStudent1(MgiStudentEnrollDetailsDto request) {

        // Check if already enrolled
        boolean alreadyEnrolled = enrollRepo
                .findByMgiStudentDetails_MgiUserDetails_MgiUserDetailsId(request.getUserDetailsId())
                .stream()
                .anyMatch(e -> e.getMgiSubjectOffering().getMgiSubjectOfferingDetailsId()
                        .equals(request.getSubjectId()));

        if (alreadyEnrolled) {
            throw new RuntimeException("Student is already enrolled in this subject!");
        }

        MgiStudentEnrollDetails entity = mapper.toEntity(request);

        MgiStudentEnrollDetails savedEntity = enrollRepo.save(entity);

        return mapper.toDTO(savedEntity);
    }
}
