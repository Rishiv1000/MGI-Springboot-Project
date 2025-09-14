package in.co.srdt.Mgi_Consolidated_Services.controller.academicStructure;

import in.co.srdt.MGI_Commons.dto.academicStructure.MgiFacultyResponseDto;

import in.co.srdt.Mgi_Consolidated_Services.service.academicStructure.MgiFacultyDetailsService;
import org.springframework.web.bind.annotation.*;

@RestController
public class MgiFacultyDetailsController {

    private final MgiFacultyDetailsService mgiFacultyDetailsService;

    public MgiFacultyDetailsController(MgiFacultyDetailsService mgiFacultyDetailsService) {
        this.mgiFacultyDetailsService = mgiFacultyDetailsService;
    }

    @GetMapping("/getFacultySummaryByOfferingId/{offeringId}")
    public MgiFacultyResponseDto getFacultySummaryByOfferingId(@PathVariable Long offeringId) {
        return mgiFacultyDetailsService.getFacultySummaryByOfferingId(offeringId);
    }


}