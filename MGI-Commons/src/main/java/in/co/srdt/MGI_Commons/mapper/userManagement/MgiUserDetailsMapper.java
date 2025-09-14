package in.co.srdt.MGI_Commons.mapper.userManagement;

import in.co.srdt.MGI_Commons.dto.userManagement.MgiUserDetailsDto;
import in.co.srdt.MGI_Commons.entity.userManagement.MgiUserDetails;
import org.springframework.stereotype.Component;

@Component
public class MgiUserDetailsMapper {

    public MgiUserDetailsDto toDto(MgiUserDetails userDetails){
        MgiUserDetailsDto dto=new MgiUserDetailsDto();
        dto.setMgiUserDetailsId(userDetails.getMgiUserDetailsId());
        dto.setDisplayName(userDetails.getDisplayName());
        dto.setFirstName(userDetails.getFirstName());
        dto.setMiddleName( userDetails.getMiddleName());
        dto.setLastName( userDetails.getLastName());
        dto.setProfilePhoto(userDetails.getProfilePhoto());
        dto.setDateOfBirth(userDetails.getDateOfBirth());
        dto.setCreatedBy( userDetails.getCreatedBy());
        dto.setUpdatedBy(userDetails.getUpdatedBy());
        return dto;
    }
    public MgiUserDetails toEntity(MgiUserDetailsDto dto){

        MgiUserDetails userDetails=new MgiUserDetails();
        userDetails.setMgiUserDetailsId(dto.getMgiUserDetailsId());
        String displayName = dto.getFirstName();
        if (dto.getMiddleName() != null && !dto.getMiddleName().trim().isEmpty()) {
            displayName += " " + dto.getMiddleName().trim();
        }
        displayName += " " + dto.getLastName();
        userDetails.setDisplayName(displayName.trim());
        userDetails.setFirstName(dto.getFirstName());
        userDetails.setMiddleName(dto.getMiddleName());
        userDetails.setLastName(dto.getLastName());
        userDetails.setProfilePhoto(dto.getProfilePhoto());
        userDetails.setDateOfBirth(dto.getDateOfBirth());
        userDetails.setCreatedBy(dto.getCreatedBy());
        userDetails.setUpdatedBy(dto.getUpdatedBy());
        return userDetails;
    }

}
