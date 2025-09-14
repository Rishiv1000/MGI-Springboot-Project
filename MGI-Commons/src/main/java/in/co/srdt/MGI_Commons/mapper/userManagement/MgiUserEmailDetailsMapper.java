package in.co.srdt.MGI_Commons.mapper.userManagement;

import in.co.srdt.MGI_Commons.dto.userManagement.MgiUserEmailDetailsDto;
import in.co.srdt.MGI_Commons.entity.userManagement.MgiUserEmailDetails;
import in.co.srdt.MGI_Commons.repository.userManagement.MgiUserDetailsRepository;
import in.co.srdt.MGI_Commons.util.EntityFetcherService;
import org.springframework.stereotype.Component;

@Component
public class MgiUserEmailDetailsMapper {
    private final EntityFetcherService entityFetcherService;
    private final MgiUserDetailsRepository mgiUserDetailsRepository;

    public MgiUserEmailDetailsMapper(EntityFetcherService entityFetcherService, MgiUserDetailsRepository mgiUserDetailsRepository) {
        this.entityFetcherService = entityFetcherService;
        this.mgiUserDetailsRepository = mgiUserDetailsRepository;
    }

   public MgiUserEmailDetailsDto toDto(MgiUserEmailDetails mgiUserEmailDetails){
       MgiUserEmailDetailsDto dto = new MgiUserEmailDetailsDto();
       dto.setMgiUserEmailDetailsId(mgiUserEmailDetails.getMgiUserEmailDetailsId());
       dto.setEmail(mgiUserEmailDetails.getEmail());
       dto.setMgiUserDetailsId(mgiUserEmailDetails.getMgiUserDetails().getMgiUserDetailsId());
       dto.setCreatedBy(mgiUserEmailDetails.getCreatedBy());
       dto.setUpdatedBy(mgiUserEmailDetails.getUpdatedBy());
       return dto;
   }

    public MgiUserEmailDetails toEntity(MgiUserEmailDetailsDto dto){
        MgiUserEmailDetails userEmailDetails=new MgiUserEmailDetails();
        userEmailDetails.setMgiUserEmailDetailsId(dto.getMgiUserEmailDetailsId());
        userEmailDetails.setEmail(dto.getEmail());
        userEmailDetails.setMgiUserDetails(entityFetcherService.getEntityByStringId(dto.getMgiUserDetailsId(), mgiUserDetailsRepository, "MgiUserDetails"));
        userEmailDetails.setCreatedBy(dto.getCreatedBy());
        userEmailDetails.setUpdatedBy(dto.getUpdatedBy());
        return userEmailDetails;

    }
}
