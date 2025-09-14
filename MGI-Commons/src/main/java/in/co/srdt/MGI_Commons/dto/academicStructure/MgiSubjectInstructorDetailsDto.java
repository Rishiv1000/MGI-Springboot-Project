package in.co.srdt.MGI_Commons.dto.academicStructure;

import in.co.srdt.MGI_Commons.commons.CreatedAndUpdatedDto;

public class MgiSubjectInstructorDetailsDto extends CreatedAndUpdatedDto {
    private Long mgiSubjectInstructorId;
    private Long mgiFacultyDetailsId;
    private Long mgiSubjectOfferingId;

    public Long getMgiSubjectInstructorId() {
        return mgiSubjectInstructorId;
    }

    public void setMgiSubjectInstructorId(Long mgiSubjectInstructorId) {
        this.mgiSubjectInstructorId = mgiSubjectInstructorId;
    }

    public Long getMgiFacultyDetailsId() {
        return mgiFacultyDetailsId;
    }

    public void setMgiFacultyDetailsId(Long mgiFacultyDetailsId) {
        this.mgiFacultyDetailsId = mgiFacultyDetailsId;
    }

    public Long getMgiSubjectOfferingId() {
        return mgiSubjectOfferingId;
    }

    public void setMgiSubjectOfferingId(Long mgiSubjectOfferingId) {
        this.mgiSubjectOfferingId = mgiSubjectOfferingId;
    }
}