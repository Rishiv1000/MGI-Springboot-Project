package in.co.srdt.Mgi_Consolidated_Services.service.userManagement;

import in.co.srdt.MGI_Commons.dto.userManagement.MgiUserDetailsDto;
import in.co.srdt.MGI_Commons.dto.userManagement.MgiUserLoginDto;
import in.co.srdt.MGI_Commons.dto.userManagement.MgiUsersDto;
import in.co.srdt.MGI_Commons.entity.userManagement.MgiUserDetails;
import in.co.srdt.MGI_Commons.mapper.userManagement.MgiUserDetailsMapper;
import in.co.srdt.MGI_Commons.repository.userManagement.MgiUserDetailsRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.stereotype.Service;

import java.io.File;
import java.nio.file.Path;


@Service
public class MgiUserDetailsService {


    @Value("${file.access.rootPath}")
    private String uploadDir;

    @Value("${file.access.base-url}")
    private String baseUrl;


    private final MgiUserDetailsRepository repository;
    private final MgiUserDetailsMapper mapper;

    public MgiUserDetailsService(MgiUserDetailsRepository repository, MgiUserDetailsMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    public MgiUserDetailsDto saveUser(MgiUserDetailsDto dto) {
        MgiUserDetails entity = mapper.toEntity(dto);
        MgiUserDetails saved = repository.save(entity);
        return mapper.toDto(saved);
    }


    public MgiUserDetailsDto getUserById(String mgiUserDetailsId) {
        MgiUserDetails user = repository.findById(mgiUserDetailsId)
                .orElseThrow(() -> new RuntimeException("User not found with ID: " + mgiUserDetailsId));

        return mapToUserDetailsDTO(user);
    }

    private MgiUserDetailsDto mapToUserDetailsDTO(MgiUserDetails user) {
        MgiUserDetailsDto dto = new MgiUserDetailsDto();
        dto.setMgiUserDetailsId(user.getMgiUserDetailsId());
        dto.setDisplayName(user.getDisplayName());
        dto.setFirstName(user.getFirstName());
        dto.setMiddleName(user.getMiddleName());
        dto.setLastName(user.getLastName());
        dto.setDateOfBirth(user.getDateOfBirth());
        String fileName = new File(user.getProfilePhoto()).getName();
        String finalUrl = baseUrl + "/userDetails/download/";

        dto.setProfilePhoto(finalUrl + fileName);

        return dto;

    }

    public Resource downloadFile(String fileName) {
        try {
            Path filePath = Path.of(uploadDir).resolve(fileName).normalize();
            return new UrlResource(filePath.toUri());
        } catch (Exception e) {
            throw new RuntimeException("File not found", e);
        }
    }


    public MgiUserLoginDto loginUser(MgiUsersDto users) {
        System.out.println("Login attempt for 1 : " + users.getUserDetailsId() + " / " + users.getPassword());
        MgiUserLoginDto dto = repository.getUserDetails(users.getUserDetailsId(), users.getPassword());
        if (dto != null && dto.getProfilePhoto() != null) {
            String fileName = new File(dto.getProfilePhoto()).getName();
            String finalUrl = baseUrl + "/userDetails/download/";
            return new MgiUserLoginDto() {

                @Override
                public String getUserDetailsId() {
                    return dto.getUserDetailsId();
                }
                @Override
                public String getUserName() {
                    return dto.getUserName();
                }
                @Override
                public String getProgramName() {
                    return dto.getProgramName();
                }
                @Override
                public String getProfilePhoto() {
                    return finalUrl + fileName;
                }
            };
        } else {
            return dto;
        }
    }
}
