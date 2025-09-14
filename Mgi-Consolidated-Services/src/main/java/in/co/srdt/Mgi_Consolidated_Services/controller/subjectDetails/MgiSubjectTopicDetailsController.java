package in.co.srdt.Mgi_Consolidated_Services.controller.subjectDetails;

import in.co.srdt.MGI_Commons.dto.subjectDetails.MgiSubjectTopicDetailsDto;
import in.co.srdt.Mgi_Consolidated_Services.service.subjectDetails.MgiSubjectTopicDetailsService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/subjectTopic")
public class MgiSubjectTopicDetailsController {

    private final MgiSubjectTopicDetailsService mgiSubjectTopicDetailsService;

    public MgiSubjectTopicDetailsController(MgiSubjectTopicDetailsService mgiSubjectTopicDetailsService) {
        this.mgiSubjectTopicDetailsService = mgiSubjectTopicDetailsService;
    }

    @PostMapping("/save")
    public MgiSubjectTopicDetailsDto saveSubjectTopic(@RequestBody MgiSubjectTopicDetailsDto mgiSubjectTopicDetailsDto) {
        return mgiSubjectTopicDetailsService.saveSubjectTopic(mgiSubjectTopicDetailsDto);
    }

    @GetMapping("/getById/{subjectTopicId}")
    public MgiSubjectTopicDetailsDto getBySubjectTopicId(@PathVariable Long subjectTopicId) {
        return mgiSubjectTopicDetailsService.getBySubjectTopicId(subjectTopicId);
    }
}
