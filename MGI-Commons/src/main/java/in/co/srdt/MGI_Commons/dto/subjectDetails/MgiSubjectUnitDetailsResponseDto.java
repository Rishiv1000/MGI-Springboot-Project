package in.co.srdt.MGI_Commons.dto.subjectDetails;

import java.util.List;
import java.util.Map;

public class MgiSubjectUnitDetailsResponseDto {
    private Long subjectUnitId;
    private String name;
    private String description;
    private List<Map<String, String>> outcomes;
    private Integer topicCount;
    private List<Map<String, Object>> topics;

    public Long getSubjectUnitId() {
        return subjectUnitId;
    }

    public void setSubjectUnitId(Long subjectUnitId) {
        this.subjectUnitId = subjectUnitId;
    }

    public Integer getTopicCount() {
        return topicCount;
    }

    public void setTopicCount(Integer topicCount) {
        this.topicCount = topicCount;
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

    public List<Map<String, String>> getOutcomes() {
        return outcomes;
    }

    public void setOutcomes(List<Map<String, String>> outcomes) {
        this.outcomes = outcomes;
    }

    public List<Map<String, Object>> getTopics() {
        return topics;
    }

    public void setTopics(List<Map<String, Object>> topics) {
        this.topics = topics;
    }
}
