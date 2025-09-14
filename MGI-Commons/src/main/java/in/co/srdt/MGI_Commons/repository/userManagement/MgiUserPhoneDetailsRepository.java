package in.co.srdt.MGI_Commons.repository.userManagement;

import in.co.srdt.MGI_Commons.entity.userManagement.MgiUserPhoneDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MgiUserPhoneDetailsRepository extends JpaRepository<MgiUserPhoneDetails,Long> {
}
