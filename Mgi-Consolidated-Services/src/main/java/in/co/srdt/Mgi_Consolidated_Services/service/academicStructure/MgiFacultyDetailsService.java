package in.co.srdt.Mgi_Consolidated_Services.service.academicStructure;

import in.co.srdt.MGI_Commons.dto.academicStructure.MgiFacultyResponseDto;
import in.co.srdt.MGI_Commons.repository.academicStructure.MgiFacultyDetailsRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.nio.file.Paths;

@Service
public class MgiFacultyDetailsService {

    @Value("${file.access.base-url}")
    private String baseUrl;

    private final MgiFacultyDetailsRepository mgiFacultyDetailsRepository;

    public MgiFacultyDetailsService(MgiFacultyDetailsRepository mgiFacultyDetailsRepository) {
        this.mgiFacultyDetailsRepository = mgiFacultyDetailsRepository;
    }

    public MgiFacultyResponseDto getFacultySummaryByOfferingId(Long offeringId) {
        MgiFacultyResponseDto result = mgiFacultyDetailsRepository.getFacultySummaryByOfferingId(offeringId);

        String filePath = "/userDetails/download/";

        String finalPath = baseUrl + filePath;

        if (result != null && result.profilePhoto() != null) {
            String fileName = Paths.get(result.profilePhoto()).getFileName().toString();
            result = new MgiFacultyResponseDto(
                    result.facultyName(),
                    finalPath + fileName,
                    result.userDetailsId(),
                    result.countOfStudents(),
                    result.countOfCourses()
            );
        }

        return result;
    }


}