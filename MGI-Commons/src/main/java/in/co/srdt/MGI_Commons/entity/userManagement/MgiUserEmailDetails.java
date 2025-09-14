package in.co.srdt.MGI_Commons.entity.userManagement;

import in.co.srdt.MGI_Commons.commons.CreatedAndUpdated;
import jakarta.persistence.*;

@Entity
public class MgiUserEmailDetails extends CreatedAndUpdated {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long mgiUserEmailDetailsId;

    @ManyToOne
    @JoinColumn(nullable = false, name = "mgiUserDetailsId")
    private MgiUserDetails mgiUserDetails;

    @Column( length = 50)
    private String email;

    public Long getMgiUserEmailDetailsId() {
        return mgiUserEmailDetailsId;
    }

    public void setMgiUserEmailDetailsId(Long mgiUserEmailDetailsId) {
        this.mgiUserEmailDetailsId = mgiUserEmailDetailsId;
    }

    public MgiUserDetails getMgiUserDetails() {
        return mgiUserDetails;
    }

    public void setMgiUserDetails(MgiUserDetails mgiUserDetails) {
        this.mgiUserDetails = mgiUserDetails;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
