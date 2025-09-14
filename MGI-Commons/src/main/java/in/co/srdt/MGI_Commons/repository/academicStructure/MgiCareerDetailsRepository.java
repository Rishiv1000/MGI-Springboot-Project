package in.co.srdt.MGI_Commons.repository.academicStructure;

import in.co.srdt.MGI_Commons.entity.academicStructure.MgiCareerDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MgiCareerDetailsRepository extends JpaRepository<MgiCareerDetails, Long> {
}
