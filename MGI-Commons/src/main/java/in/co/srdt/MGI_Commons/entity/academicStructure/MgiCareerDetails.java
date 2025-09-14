package in.co.srdt.MGI_Commons.entity.academicStructure;

import in.co.srdt.MGI_Commons.commons.CreatedAndUpdated;
import jakarta.persistence.*;


@Entity
public class MgiCareerDetails extends CreatedAndUpdated {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long mgiCareerDetailsId;

    @Column(length = 50)
    private String name;

    @Column(length = 200)
    private String description;

    private Boolean isActive;

    public Long getMgiCareerDetailsId() {
        return mgiCareerDetailsId;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public Boolean getIsActive() {
        return isActive;
    }

}
