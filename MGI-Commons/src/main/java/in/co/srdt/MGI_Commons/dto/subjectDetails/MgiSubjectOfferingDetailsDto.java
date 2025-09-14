package in.co.srdt.MGI_Commons.dto.subjectDetails;

import in.co.srdt.MGI_Commons.commons.CreatedAndUpdatedDto;

import java.util.Date;

public class MgiSubjectOfferingDetailsDto extends CreatedAndUpdatedDto {
      private Long mgiSubjectOfferingDetailsId;
      private String description;
      private Date effectiveStartDate;
      private Date effectiveEndDate;
      private Boolean isActive;
      private String  title;
      private Long effectiveSequence;
      private Long mgiSubjectDetailsId;

    public Long getMgiSubjectOfferingDetailsId() {
        return mgiSubjectOfferingDetailsId;
    }

    public void setMgiSubjectOfferingDetailsId(Long mgiSubjectOfferingDetailsId) {
        this.mgiSubjectOfferingDetailsId = mgiSubjectOfferingDetailsId;
    }

    public Long getMgiSubjectDetailsId() {
        return mgiSubjectDetailsId;
    }

    public void setMgiSubjectDetailsId(Long mgiSubjectDetailsId) {
        this.mgiSubjectDetailsId = mgiSubjectDetailsId;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Date getEffectiveStartDate() {
        return effectiveStartDate;
    }

    public void setEffectiveStartDate(Date effectiveStartDate) {
        this.effectiveStartDate = effectiveStartDate;
    }

    public Date getEffectiveEndDate() {
        return effectiveEndDate;
    }

    public void setEffectiveEndDate(Date effectiveEndDate) {
        this.effectiveEndDate = effectiveEndDate;
    }

    public Boolean getIsActive() {
        return isActive;
    }

    public void setIsActive(Boolean isActive) {
        this.isActive = isActive;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Long getEffectiveSequence() {
        return effectiveSequence;
    }

    public void setEffectiveSequence(Long effectiveSequence) {
        this.effectiveSequence = effectiveSequence;
    }
}