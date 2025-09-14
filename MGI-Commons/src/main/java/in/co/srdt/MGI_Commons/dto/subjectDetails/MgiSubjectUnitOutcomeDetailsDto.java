package in.co.srdt.MGI_Commons.dto.subjectDetails;

import in.co.srdt.MGI_Commons.commons.CreatedAndUpdatedDto;

public class MgiSubjectUnitOutcomeDetailsDto extends CreatedAndUpdatedDto {

    private Long mgiSubjectUnitOutcomeDetailsId;
    private String description;
    private Long mgiSubjectUnitDetailsId;

    public Long getMgiSubjectUnitOutcomeDetailsId() {
        return mgiSubjectUnitOutcomeDetailsId;
    }

    public void setMgiSubjectUnitOutcomeDetailsId(Long mgiSubjectUnitOutcomeDetailsId) {
        this.mgiSubjectUnitOutcomeDetailsId = mgiSubjectUnitOutcomeDetailsId;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Long getMgiSubjectUnitDetailsId() {
        return mgiSubjectUnitDetailsId;
    }

    public void setMgiSubjectUnitDetailsId(Long mgiSubjectUnitDetailsId) {
        this.mgiSubjectUnitDetailsId = mgiSubjectUnitDetailsId;
    }
}
