package in.co.srdt.MGI_Commons.entity.subjectDetails;

import in.co.srdt.MGI_Commons.commons.CreatedAndUpdated;
import jakarta.persistence.*;
import java.util.Date;

@Entity
public class MgiSubjectOfferingDetails extends CreatedAndUpdated {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long mgiSubjectOfferingDetailsId;

    @Column( length = 750)
    private String description;

    @Column( length = 150)
    private String title;

    private Date effectiveStartDate;

    private Date effectiveEndDate;

    private Long effectiveSequence;

    private Boolean isActive;

    @ManyToOne
    @JoinColumn(name = "mgiSubjectDetailsId")
    private MgiSubjectDetails mgiSubjectDetails;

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

    public Long getMgiSubjectOfferingDetailsId() {
        return mgiSubjectOfferingDetailsId;
    }

    public void setMgiSubjectOfferingDetailsId(Long mgiSubjectOfferingDetailsId) {
        this.mgiSubjectOfferingDetailsId = mgiSubjectOfferingDetailsId;
    }

    public MgiSubjectDetails getMgiSubjectDetails() {
        return mgiSubjectDetails;
    }

    public void setMgiSubjectDetails(MgiSubjectDetails mgiSubjectDetails) {
        this.mgiSubjectDetails = mgiSubjectDetails;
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
}
