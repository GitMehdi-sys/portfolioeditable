package estl.dut.cdl.profolio.formation;

import estl.dut.cdl.profolio.profile.Profile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FormationRepository extends JpaRepository<Formation, Long> {
    List<Formation> findByProfile(Profile profile);
    List<Formation> findByProfileIdentifier(String identifier);
}
