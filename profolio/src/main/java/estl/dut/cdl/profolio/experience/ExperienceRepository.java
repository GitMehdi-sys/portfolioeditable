package estl.dut.cdl.profolio.experience;

import estl.dut.cdl.profolio.profile.Profile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ExperienceRepository extends JpaRepository<Experience, Long> {
    List<Experience> findByProfile(Profile profile);
    List<Experience> findByProfileIdentifier(String identifier);
}
