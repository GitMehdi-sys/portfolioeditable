package estl.dut.cdl.profolio.profile;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import estl.dut.cdl.profolio.experience.ExperienceService;
import estl.dut.cdl.profolio.formation.FormationService;
import estl.dut.cdl.profolio.project.ProjectService;

@Service
public class ProfileService {
    @Autowired
    ProfileRepository profileRepository;

    @Autowired
    private ExperienceService experienceService;

    @Autowired
    private FormationService formationService;

    @Autowired
    private ProjectService projectService;

    public List<Profile> getAllProfiles() {
        return profileRepository.findAll();
    }

    public Profile getProfileByIdentifier(String identifier) {
        return profileRepository.findById(identifier).get();
    }

    public Profile getProfileByEmail(String email) {
        return profileRepository.findByEmail(email).orElse(null);
    }

    public String createProfile(Profile profile) {
        profileRepository.save(profile);
        return "Profile added successfully";
    }

    public void removeProfile(String identifier) {
        profileRepository.deleteById(identifier);
    }

    public String updateProfile(Profile profile) {
        Optional<Profile> profileOptional = profileRepository.findById(profile.getIdentifier());
        if (profileOptional.isPresent()) {
            profileRepository.save(profile);
            return "Profile updated successfully";
        }
        return "Profile not found";
    }

    public Optional<Profile> getProfileByEmailAndPassword(String email, String password) {
        return profileRepository.findByEmailAndPassword(email, password);
    }

    // Delegation helpers
    public List<estl.dut.cdl.profolio.experience.Experience> getExperiences(String profileIdentifier) {
        return experienceService.findByProfileIdentifier(profileIdentifier);
    }
    public List<estl.dut.cdl.profolio.formation.Formation> getFormations(String profileIdentifier) {
        return formationService.findByProfileIdentifier(profileIdentifier);
    }
    public List<estl.dut.cdl.profolio.project.Project> getProjects(String profileIdentifier) {
        return projectService.findByProfileIdentifier(profileIdentifier);
    }

    /*

    @Transactional
    public void participateinSections(String profileCNE, List<Long> sectionCodes) {
        Profile profile = profileRepository.findById(profileCNE).orElse(null);
        if (profile != null) {
            List<Section> sections = new ArrayList<>();
            if(sectionCodes != null){
                sectionCodes.retainAll(sectionRepository.getCodesofAvailableSections(profileCNE));
                sections = sectionRepository.findAllById(sectionCodes);
            }
            profile.setSections(sections);
            profileRepository.save(profile);
        }
    }
    */
}
