package in.co.srdt.MGI_Commons.mapper.academicStructure;


import in.co.srdt.MGI_Commons.dto.academicStructure.MgiFacultyDetailsDto;
import in.co.srdt.MGI_Commons.entity.academicStructure.MgiFacultyDetails;
import in.co.srdt.MGI_Commons.repository.userManagement.MgiUserDetailsRepository;
import in.co.srdt.MGI_Commons.util.EntityFetcherService;
import org.springframework.stereotype.Component;

@Component
public class MgiFacultyDetailsMapper {

    private final EntityFetcherService entityFetcherService;
    private final MgiUserDetailsRepository mgiUserDetailsRepository;

    public MgiFacultyDetailsMapper(EntityFetcherService entityFetcherService, MgiUserDetailsRepository mgiUserDetailsRepository) {
        this.entityFetcherService = entityFetcherService;
        this.mgiUserDetailsRepository = mgiUserDetailsRepository;
    }

    public MgiFacultyDetails toEntity(MgiFacultyDetailsDto dto) {
        if (dto == null) return null;

        MgiFacultyDetails entity = new MgiFacultyDetails();
        entity.setDescription(dto.getDescription());

        entity.setMgiUserDetails(entityFetcherService.getEntityByStringId(dto.getUserDetailsId(),mgiUserDetailsRepository, "MgiUserDetails" ));
        dto.setCreatedBy(entity.getCreatedBy());
        dto.setUpdatedBy(entity.getUpdatedBy());

        return entity;
    }


    public MgiFacultyDetailsDto toDto(MgiFacultyDetails entity) {
        if (entity == null) return null;

        MgiFacultyDetailsDto dto = new MgiFacultyDetailsDto();
        dto.setMgiFacultyDetailsId(entity.getMgiFacultyDetailsId());
        dto.setDescription(entity.getDescription());

        if (entity.getMgiUserDetails() != null) {
            dto.setUserDetailsId(entity.getMgiUserDetails().getMgiUserDetailsId());
        }
        dto.setCreatedBy(entity.getCreatedBy());
        dto.setUpdatedBy(entity.getUpdatedBy());

        return dto;
    }

}
