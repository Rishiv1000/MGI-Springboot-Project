package in.co.srdt.MGI_Commons.dto.subjectDetails;

import java.util.List;
import java.util.Map;

public class MgiSubjectDetailResponseDto{

    private Long offeringId;
    private String title;
    private String description;
    private List<Map<String, String>> objectives;

    public Long getOfferingId() {
        return offeringId;
    }

    public void setOfferingId(Long offeringId) {
        this.offeringId = offeringId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public List<Map<String, String>> getObjectives() {
        return objectives;
    }

    public void setObjectives(List<Map<String, String>> objectives) {
        this.objectives = objectives;
    }
}