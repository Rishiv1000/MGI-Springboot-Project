package in.co.srdt.Mgi_Consolidated_Services.controller.userManagement;

import in.co.srdt.MGI_Commons.dto.userManagement.MgiUserDetailsDto;
import in.co.srdt.MGI_Commons.dto.userManagement.MgiUserLoginDto;
import in.co.srdt.MGI_Commons.dto.userManagement.MgiUsersDto;
import in.co.srdt.Mgi_Consolidated_Services.service.userManagement.MgiUserDetailsService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;

import java.io.IOException;

@RestController
@RequestMapping("/userDetails")
public class MgiUserDetailsController {

    @Value("${file.access.rootPath}")
    private String uploadDir;

    private final MgiUserDetailsService service;

    public MgiUserDetailsController(MgiUserDetailsService service) {
        this.service = service;
    }

    @PostMapping(consumes = {"multipart/form-data"})
    public ResponseEntity<MgiUserDetailsDto> createUser(
            @RequestParam("mgiUserDetailsId") String mgiUserDetailsId,
            @RequestParam("firstName") String firstName,
            @RequestParam(value = "middleName", required = false) String middleName,
            @RequestParam("lastName") String lastName,
            @RequestParam("dateOfBirth") String dateOfBirth,   // format: yyyy-MM-dd
            @RequestParam("profilePhoto") MultipartFile file
    ) throws IOException {

        // 1. Save uploaded file into local directory


        String filePath = uploadDir + file.getOriginalFilename();
        file.transferTo(new File(filePath));

        // 2. Build DTO
        MgiUserDetailsDto dto = new MgiUserDetailsDto();
        dto.setMgiUserDetailsId(mgiUserDetailsId);
        dto.setFirstName(firstName);
        dto.setMiddleName(middleName);
        dto.setLastName(lastName);
        dto.setDateOfBirth(java.sql.Date.valueOf(dateOfBirth));
        dto.setProfilePhoto(filePath); // only filename stored in DB

        // 3. Call service to save in DB
        MgiUserDetailsDto savedUser = service.saveUser(dto);

        // 4. Return response
        return ResponseEntity.ok(savedUser);
    }


    @GetMapping("/getById/{userId}")
    public MgiUserDetailsDto getUserById(@PathVariable String userId) {
        MgiUserDetailsDto dto = service.getUserById(userId);
        return dto;
    }

    @PostMapping("/userLogin")
    public ResponseEntity<MgiUserLoginDto> login(@RequestBody MgiUsersDto users) {
        MgiUserLoginDto dto = service.loginUser(users);
        if (dto == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(dto);
    }


    @GetMapping("/download/{fileName}")
    public ResponseEntity<Resource> downloadFile(@PathVariable String fileName) {
        Resource file = service.downloadFile(fileName);
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + fileName + "\"")
                .body(file);
    }
}