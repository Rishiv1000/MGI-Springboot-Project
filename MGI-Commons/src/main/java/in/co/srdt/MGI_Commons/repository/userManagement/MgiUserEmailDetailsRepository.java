package in.co.srdt.MGI_Commons.repository.userManagement;

import in.co.srdt.MGI_Commons.entity.userManagement.MgiUserEmailDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MgiUserEmailDetailsRepository extends JpaRepository<MgiUserEmailDetails,Long> {
}
