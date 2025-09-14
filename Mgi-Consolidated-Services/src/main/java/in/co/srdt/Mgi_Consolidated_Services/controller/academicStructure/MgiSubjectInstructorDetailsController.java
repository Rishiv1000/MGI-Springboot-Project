package in.co.srdt.Mgi_Consolidated_Services.controller.academicStructure;

import in.co.srdt.MGI_Commons.dto.academicStructure.MgiSubjectInstructorDetailsDto;
import in.co.srdt.Mgi_Consolidated_Services.service.academicStructure.MgiSubjectInstructorDetailsService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MgiSubjectInstructorDetailsController {

    private final MgiSubjectInstructorDetailsService mgiSubjectInstructorDetailsService;

    public MgiSubjectInstructorDetailsController(MgiSubjectInstructorDetailsService mgiSubjectInstructorDetailsService) {
        this.mgiSubjectInstructorDetailsService = mgiSubjectInstructorDetailsService;
    }

    @PostMapping("/createSubjectInstructor")
    public ResponseEntity<?> createUpdateSubjectInstructor(@RequestBody MgiSubjectInstructorDetailsDto mgiSubjectInstructorDetailsDto ) {
        try {
            MgiSubjectInstructorDetailsDto result =
                    mgiSubjectInstructorDetailsService.createSubjectInstructor(mgiSubjectInstructorDetailsDto);
            return ResponseEntity.ok(result);
        } catch (RuntimeException ex) {

            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(ex.getMessage());
        }
    }

}
