package in.co.srdt.MGI_Commons.dto.subjectDetails;

import in.co.srdt.MGI_Commons.commons.CreatedAndUpdatedDto;

public class MgiSubjectUnitDetailsDto extends CreatedAndUpdatedDto {

    private Long mgiSubjectUnitDetailsId;
    private String name;
    private String description;
    private Boolean isActive;
    private Long mgiSubjectDetailsId;

    public Long getMgiSubjectUnitDetailsId() {
        return mgiSubjectUnitDetailsId;
    }

    public void setMgiSubjectUnitDetailsId(Long mgiSubjectUnitDetailsId) {
        this.mgiSubjectUnitDetailsId = mgiSubjectUnitDetailsId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Boolean getIsActive() {
        return isActive;
    }

    public void setIsActive(Boolean isActive) {
        this.isActive = isActive;
    }

    public Long getMgiSubjectDetailsId() {
        return mgiSubjectDetailsId;
    }

    public void setMgiSubjectDetailsId(Long mgiSubjectDetailsId) {
        this.mgiSubjectDetailsId = mgiSubjectDetailsId;
    }
}
