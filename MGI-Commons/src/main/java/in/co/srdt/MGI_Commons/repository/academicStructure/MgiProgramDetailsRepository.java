package in.co.srdt.MGI_Commons.repository.academicStructure;

import in.co.srdt.MGI_Commons.entity.academicStructure.MgiProgramDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MgiProgramDetailsRepository extends JpaRepository<MgiProgramDetails, Long> {
}
