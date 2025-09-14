package in.co.srdt.Mgi_Consolidated_Services.controller.subjectDetails;

import in.co.srdt.MGI_Commons.dto.subjectDetails.MgiSubjectUnitDetailsDto;
import in.co.srdt.MGI_Commons.dto.subjectDetails.MgiSubjectUnitDetailsResponseDto;
import in.co.srdt.Mgi_Consolidated_Services.service.subjectDetails.MgiSubjectUnitDetailsService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/subjectUnit")
public class MgiSubjectUnitDetailsController {

    private final MgiSubjectUnitDetailsService mgiSubjectUnitDetailsService;

    public MgiSubjectUnitDetailsController(MgiSubjectUnitDetailsService mgiSubjectUnitDetailsService) {
        this.mgiSubjectUnitDetailsService = mgiSubjectUnitDetailsService;
    }

    @PostMapping("/subjectUnit/save")
    public MgiSubjectUnitDetailsDto saveSubjectTopic(@RequestBody MgiSubjectUnitDetailsDto mgiSubjectUnitDetailsDto){
        return mgiSubjectUnitDetailsService.saveSubjectTopic(mgiSubjectUnitDetailsDto);
    }

    @GetMapping("/getSubjectUnitsBySubjectId/{subjectDetailsId}")
    public ResponseEntity<List<MgiSubjectUnitDetailsResponseDto>> getAllUnitsBySubjectId(
            @PathVariable Long subjectDetailsId) {

        List<MgiSubjectUnitDetailsResponseDto> response =
                mgiSubjectUnitDetailsService.getAllTopicsBySubjectUnitId(subjectDetailsId);

        return ResponseEntity.ok(response);
    }
}
