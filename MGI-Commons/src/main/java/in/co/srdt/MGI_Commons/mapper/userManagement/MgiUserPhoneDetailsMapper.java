package in.co.srdt.MGI_Commons.mapper.userManagement;

import in.co.srdt.MGI_Commons.dto.userManagement.MgiUserPhoneDetailsDto;
import in.co.srdt.MGI_Commons.entity.userManagement.MgiUserPhoneDetails;
import in.co.srdt.MGI_Commons.repository.userManagement.MgiUserDetailsRepository;
import in.co.srdt.MGI_Commons.util.EntityFetcherService;
import org.springframework.stereotype.Component;

@Component
public class MgiUserPhoneDetailsMapper {

    private final EntityFetcherService entityFetcherService;
    private final MgiUserDetailsRepository mgiUserDetailsRepository;

    public MgiUserPhoneDetailsMapper(EntityFetcherService entityFetcherService, MgiUserDetailsRepository mgiUserDetailsRepository) {
        this.entityFetcherService = entityFetcherService;
        this.mgiUserDetailsRepository = mgiUserDetailsRepository;
    }

    public MgiUserPhoneDetailsDto toDto(MgiUserPhoneDetails mgiUserPhoneDetails){
        MgiUserPhoneDetailsDto dto = new MgiUserPhoneDetailsDto();
        dto.setMgiUserPhoneDetailsId(mgiUserPhoneDetails.getMgiUserPhoneDetailsId());
        dto.setPhone(mgiUserPhoneDetails.getPhone());
        dto.setMgiUserDetailsId(mgiUserPhoneDetails.getMgiUserDetails().getMgiUserDetailsId());
        dto.setCreatedBy(mgiUserPhoneDetails.getCreatedBy());
        dto.setUpdatedBy(mgiUserPhoneDetails.getUpdatedBy());
        return dto;
     }

    public MgiUserPhoneDetails toEntity(MgiUserPhoneDetailsDto dto){
        MgiUserPhoneDetails userPhoneDetails=new MgiUserPhoneDetails();
        userPhoneDetails.setMgiUserPhoneDetailsId(dto.getMgiUserPhoneDetailsId());
        userPhoneDetails.setPhone(dto.getPhone());
        userPhoneDetails.setMgiUserDetails(entityFetcherService.getEntityByStringId(dto.getMgiUserDetailsId(), mgiUserDetailsRepository, "MgiUserDetails"));
        userPhoneDetails.setCreatedBy(dto.getCreatedBy());
        userPhoneDetails.setUpdatedBy(dto.getUpdatedBy());
        return userPhoneDetails;
    }

}
