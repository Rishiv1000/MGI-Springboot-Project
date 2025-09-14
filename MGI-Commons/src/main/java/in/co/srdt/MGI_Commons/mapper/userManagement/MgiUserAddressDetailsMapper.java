package in.co.srdt.MGI_Commons.mapper.userManagement;

import in.co.srdt.MGI_Commons.dto.userManagement.MgiUserAddressDetailsDto;
import in.co.srdt.MGI_Commons.entity.userManagement.MgiUserAddressDetails;
import in.co.srdt.MGI_Commons.entity.userManagement.MgiUserDetails;
import in.co.srdt.MGI_Commons.repository.userManagement.MgiUserDetailsRepository;
import in.co.srdt.MGI_Commons.util.EntityFetcherService;
import org.springframework.stereotype.Component;

@Component
public class MgiUserAddressDetailsMapper {

    private final EntityFetcherService entityFetcherService;
    private final MgiUserDetailsRepository mgiUserDetailsRepository;

    public MgiUserAddressDetailsMapper(EntityFetcherService entityFetcherService, MgiUserDetailsRepository mgiUserDetailsRepository) {
        this.entityFetcherService = entityFetcherService;
        this.mgiUserDetailsRepository = mgiUserDetailsRepository;
    }

    public MgiUserAddressDetailsDto toDto(MgiUserAddressDetails userAdd){
        MgiUserAddressDetailsDto dto=new MgiUserAddressDetailsDto();
        dto.setMgiUserAddressDetailsId(userAdd.getMgiUserAddressDetailsId());
        dto.setMgiUserDetailsId(userAdd.getMgiUserDetails().getMgiUserDetailsId());
        dto.setAddressType(userAdd.getAddressType());
        dto.setAddressLine1(userAdd.getAddressLine1());
        dto.setAddressLine2(userAdd.getAddressLine2());
        dto.setAddressLine3(userAdd.getAddressLine3());
        dto.setCity(userAdd.getCity());
        dto.setState(userAdd.getState());
        dto.setCountry(userAdd.getCountry());
        dto.setCreatedBy(userAdd.getCreatedBy());
        dto.setUpdatedBy(userAdd.getUpdatedBy());
        return dto;

    }
    public MgiUserAddressDetails toEntity(MgiUserAddressDetailsDto dto){
        MgiUserAddressDetails userAdd=new MgiUserAddressDetails();
        userAdd.setMgiUserAddressDetailsId(dto.getMgiUserAddressDetailsId());
        userAdd.setAddressType(dto.getAddressType());
        userAdd.setAddressLine1(dto.getAddressLine1());
        userAdd.setAddressLine2(dto.getAddressLine2());
        userAdd.setAddressLine3(dto.getAddressLine3());
        userAdd.setCity(dto.getCity());
        userAdd.setState(dto.getState());
        userAdd.setCountry(dto.getCountry());
        userAdd.setMgiUserDetails(entityFetcherService.getEntityByStringId(dto.getMgiUserDetailsId(), mgiUserDetailsRepository, "MgiUserDetails"));
        userAdd.setCreatedBy(dto.getCreatedBy());
        userAdd.setUpdatedBy(dto.getUpdatedBy());

        return userAdd;
    }
}
