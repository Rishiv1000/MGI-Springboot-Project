package in.co.srdt.MGI_Commons.repository.studentDetails;

import in.co.srdt.MGI_Commons.entity.studentDetails.MgiStudentDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface MgiStudentDetailsRepository extends JpaRepository<MgiStudentDetails, Long> {

    Optional<MgiStudentDetails> findByMgiUserDetails_MgiUserDetailsId(String userDetailsId);
}