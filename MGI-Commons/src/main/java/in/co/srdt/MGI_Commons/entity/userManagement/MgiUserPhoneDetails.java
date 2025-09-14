package in.co.srdt.MGI_Commons.entity.userManagement;

import in.co.srdt.MGI_Commons.commons.CreatedAndUpdated;
import jakarta.persistence.*;


@Entity

public class MgiUserPhoneDetails extends CreatedAndUpdated {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long MgiUserPhoneDetailsId;

    @ManyToOne
    @JoinColumn(nullable = false, name = "mgiUserDetailsId")
    private MgiUserDetails mgiUserDetails;
    private Long phone;

    public Long getMgiUserPhoneDetailsId() {
        return MgiUserPhoneDetailsId;
    }

    public void setMgiUserPhoneDetailsId(Long mgiUserPhoneDetailsId) {
        MgiUserPhoneDetailsId = mgiUserPhoneDetailsId;
    }

    public MgiUserDetails getMgiUserDetails() {
        return mgiUserDetails;
    }

    public void setMgiUserDetails(MgiUserDetails mgiUserDetails) {
        this.mgiUserDetails = mgiUserDetails;
    }

    public Long getPhone() {
        return phone;
    }

    public void setPhone(Long phone) {
        this.phone = phone;
    }
}
