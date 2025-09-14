package in.co.srdt.Mgi_Consolidated_Services.controller.subjectDetails;

import in.co.srdt.MGI_Commons.dto.subjectDetails.MgiSubjectDetailsDto;
import in.co.srdt.Mgi_Consolidated_Services.service.subjectDetails.MgiSubjectDetailsService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/subjectDetails")
public class MgiSubjectDetailsController {

    private final MgiSubjectDetailsService mgiSubjectDetailsService;

    public MgiSubjectDetailsController(MgiSubjectDetailsService mgiSubjectDetailsService) {
        this.mgiSubjectDetailsService = mgiSubjectDetailsService;
    }

    @PostMapping("/save")
   public MgiSubjectDetailsDto saveSubject(@RequestBody MgiSubjectDetailsDto mgiSubjectDetailsDto){
        return mgiSubjectDetailsService.saveSubject(mgiSubjectDetailsDto);
   }
}
