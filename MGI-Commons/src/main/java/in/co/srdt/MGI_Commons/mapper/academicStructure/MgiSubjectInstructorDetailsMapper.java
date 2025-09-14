package in.co.srdt.MGI_Commons.mapper.academicStructure;


import in.co.srdt.MGI_Commons.dto.academicStructure.MgiSubjectInstructorDetailsDto;
import in.co.srdt.MGI_Commons.entity.academicStructure.MgiSubjectInstructorDetails;


import in.co.srdt.MGI_Commons.repository.academicStructure.MgiFacultyDetailsRepository;
import in.co.srdt.MGI_Commons.repository.subjectDetails.MgiSubjectOfferingDetailsRepository;
import in.co.srdt.MGI_Commons.util.EntityFetcherService;
import org.springframework.stereotype.Component;

@Component
public class  MgiSubjectInstructorDetailsMapper {

    private final EntityFetcherService entityFetcherService;
    private final MgiSubjectOfferingDetailsRepository mgiSubjectOfferingDetailsRepository;
    private final MgiFacultyDetailsRepository mgiFacultyDetailsRepository;

    public MgiSubjectInstructorDetailsMapper(EntityFetcherService entityFetcherService, MgiSubjectOfferingDetailsRepository mgiSubjectOfferingDetailsRepository, MgiFacultyDetailsRepository mgiFacultyDetailsRepository) {
        this.entityFetcherService = entityFetcherService;
        this.mgiSubjectOfferingDetailsRepository = mgiSubjectOfferingDetailsRepository;
        this.mgiFacultyDetailsRepository = mgiFacultyDetailsRepository;
    }


    public MgiSubjectInstructorDetails toEntity(MgiSubjectInstructorDetailsDto mgiSubjectInstructorDetailsDto) {
        if (mgiSubjectInstructorDetailsDto == null) return null;

        MgiSubjectInstructorDetails entity = new MgiSubjectInstructorDetails();

        entity.setMgiFacultyDetails(
                entityFetcherService.getEntityById(mgiSubjectInstructorDetailsDto.getMgiFacultyDetailsId(), mgiFacultyDetailsRepository, "MgiFacultyDetails")
        );
        entity.setMgiSubjectOffering(
                entityFetcherService.getEntityById(mgiSubjectInstructorDetailsDto.getMgiSubjectOfferingId(), mgiSubjectOfferingDetailsRepository, "MgiSubjectOfferingDetails")
        );
        entity.setCreatedBy(mgiSubjectInstructorDetailsDto.getCreatedBy());
        entity.setUpdatedBy(mgiSubjectInstructorDetailsDto.getUpdatedBy());
        return entity;
    }

    public MgiSubjectInstructorDetailsDto toDto(MgiSubjectInstructorDetails mgiSubjectInstructorDetails) {
        if (mgiSubjectInstructorDetails == null) return null;

        MgiSubjectInstructorDetailsDto mgiSubjectInstructorDetailsDto = new MgiSubjectInstructorDetailsDto();

        mgiSubjectInstructorDetailsDto.setMgiSubjectInstructorId(mgiSubjectInstructorDetails.getMgiSubjectInstructorId());
        if(mgiSubjectInstructorDetails.getMgiFacultyDetails() != null) {
            mgiSubjectInstructorDetailsDto.setMgiFacultyDetailsId(mgiSubjectInstructorDetails.getMgiFacultyDetails().getMgiFacultyDetailsId());
        }

        if(mgiSubjectInstructorDetails.getMgiSubjectOffering() != null) {
            mgiSubjectInstructorDetailsDto.setMgiSubjectOfferingId(mgiSubjectInstructorDetails.getMgiSubjectOffering().getMgiSubjectOfferingDetailsId());
        }

        mgiSubjectInstructorDetailsDto.setCreatedBy(mgiSubjectInstructorDetails.getCreatedBy());
        mgiSubjectInstructorDetailsDto.setUpdatedBy(mgiSubjectInstructorDetails.getUpdatedBy());
        return mgiSubjectInstructorDetailsDto;
    }


}
