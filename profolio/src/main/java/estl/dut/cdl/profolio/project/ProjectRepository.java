package estl.dut.cdl.profolio.project;

import estl.dut.cdl.profolio.profile.Profile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProjectRepository extends JpaRepository<Project, Long> {
    List<Project> findByProfile(Profile profile);
    List<Project> findByProfileIdentifier(String identifier);
}
