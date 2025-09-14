package in.co.srdt.Mgi_Consolidated_Services.controller.subjectDetails;

import in.co.srdt.MGI_Commons.dto.subjectDetails.MgiSubjectDetailResponseDto;
import in.co.srdt.MGI_Commons.dto.subjectDetails.MgiSubjectOfferingDetailsDto;
import in.co.srdt.Mgi_Consolidated_Services.service.subjectDetails.MgiSubjectOfferingDetailsService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/subjectOffering")
public class MgiSubjectOfferingDetailsController {

    private final MgiSubjectOfferingDetailsService mgiSubjectOfferingDetailsService;

    public MgiSubjectOfferingDetailsController(MgiSubjectOfferingDetailsService mgiSubjectOfferingDetailsService) {
        this.mgiSubjectOfferingDetailsService = mgiSubjectOfferingDetailsService;
    }

    @PostMapping("/save")
    public MgiSubjectOfferingDetailsDto saveSubject(@RequestBody MgiSubjectOfferingDetailsDto mgiSubjectOfferingDetailsDto){
        return mgiSubjectOfferingDetailsService.saveSubject(mgiSubjectOfferingDetailsDto);
    }

    @GetMapping("/offerings/{offeringId}")
    public ResponseEntity<MgiSubjectDetailResponseDto> getOfferingsById(@PathVariable Long offeringId) {
        MgiSubjectDetailResponseDto response = mgiSubjectOfferingDetailsService.getById(offeringId);
        return ResponseEntity.ok(response);
    }
}
