package estl.dut.cdl.profolio.profile;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import org.apache.tomcat.util.codec.binary.Base64;
import org.springframework.format.annotation.DateTimeFormat;

import estl.dut.cdl.profolio.experience.Experience;
import estl.dut.cdl.profolio.formation.Formation;
import estl.dut.cdl.profolio.project.Project;

import jakarta.persistence.OneToMany;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Profile {
    @Id
    private String identifier;
    private String firstName;
    private String secondName;
    private String email;
    private String password;
    private String title;
    @Column(columnDefinition = "mediumblob")
    private byte[] picture;
    private String phone;
    private String address;
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate birthDate;
    private String nationality;
    @Column(columnDefinition = "TEXT")
    private String bio;
    private List<String> skills;
    private List<String> languages;
    @OneToMany(mappedBy = "profile")
    private List<Experience> experiences;
    @OneToMany(mappedBy = "profile")
    private List<Formation> formations;
    @OneToMany(mappedBy = "profile")
    private List<Project> projects;

    @SuppressWarnings("deprecation")
    public String generateBase64Image() {
        // the stored image bytes are in the 'picture' field
        if (this.picture == null) return null;
        return Base64.encodeBase64String(this.picture);
    }
}
