
package in.co.srdt.MGI_Commons.mapper.studentDetails;

import in.co.srdt.MGI_Commons.dto.studentDetails.MgiStudentEnrollDetailsDto;
import in.co.srdt.MGI_Commons.entity.studentDetails.MgiStudentEnrollDetails;
import in.co.srdt.MGI_Commons.repository.studentDetails.MgiStudentDetailsRepository;
import in.co.srdt.MGI_Commons.repository.subjectDetails.MgiSubjectOfferingDetailsRepository;
import in.co.srdt.MGI_Commons.util.EntityFetcherService;
import org.springframework.stereotype.Component;

@Component
public class MgiStudentEnrollDetailsMapper {

    private final EntityFetcherService entityFetcherService;
    private final MgiStudentDetailsRepository studentRepo;
    private final MgiSubjectOfferingDetailsRepository subjectRepo;

    public MgiStudentEnrollDetailsMapper(EntityFetcherService entityFetcherService,
                                         MgiStudentDetailsRepository studentRepo,
                                         MgiSubjectOfferingDetailsRepository subjectRepo) {
        this.entityFetcherService = entityFetcherService;
        this.studentRepo = studentRepo;
        this.subjectRepo = subjectRepo;
    }


    public MgiStudentEnrollDetailsDto toDTO(MgiStudentEnrollDetails entity) {
        if (entity == null) return null;

        MgiStudentEnrollDetailsDto dto = new MgiStudentEnrollDetailsDto();
        dto.setMgiStudentEnrollDetailsId(entity.getMgiStudentEnrollDetailsId());
        dto.setSubjectId(entity.getMgiSubjectOffering() != null
                ? entity.getMgiSubjectOffering().getMgiSubjectOfferingDetailsId()
                : null);
        dto.setUserDetailsId(entity.getMgiStudentDetails() != null &&
                entity.getMgiStudentDetails().getMgiUserDetails() != null
                ? entity.getMgiStudentDetails().getMgiUserDetails().getMgiUserDetailsId()
                : null);
        dto.setCreatedBy(entity.getCreatedBy());
        dto.setUpdatedBy(entity.getUpdatedBy());

        return dto;
    }


    public MgiStudentEnrollDetails toEntity(MgiStudentEnrollDetailsDto dto) {
        if (dto == null) return null;

        MgiStudentEnrollDetails entity = new MgiStudentEnrollDetails();
        entity.setMgiStudentEnrollDetailsId(dto.getMgiStudentEnrollDetailsId());

        // Fetch student entity by userDetailsId
        if (dto.getUserDetailsId() != null) {
            entity.setMgiStudentDetails(studentRepo.findByMgiUserDetails_MgiUserDetailsId(dto.getUserDetailsId()).orElseThrow(() -> new RuntimeException("Not Found!!")));
        }

        // Fetch subject entity by subjectId
        if (dto.getSubjectId() != null) {
            entity.setMgiSubjectOffering(entityFetcherService.getEntityById(
                    dto.getSubjectId(), subjectRepo, "MgiSubjectOfferingDetails"));
        }


        entity.setIsActive(true);
        entity.setCreatedBy(dto.getCreatedBy());
        entity.setUpdatedBy(dto.getUpdatedBy());

        return entity;
    }
}
