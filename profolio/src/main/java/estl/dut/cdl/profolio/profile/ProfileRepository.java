package estl.dut.cdl.profolio.profile;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;


@Repository
public interface ProfileRepository extends JpaRepository<Profile, String> {

    Optional<Profile> findByEmailAndPassword(String email, String password);
    Optional<Profile> findByEmail(String email);
    @Query("SELECT CONCAT(s.firstName, ' ', s.secondName) FROM Profile s WHERE s.identifier = :identifier")
    String findFullNameByIdentifier(@Param("identifier") String identifier);
}
