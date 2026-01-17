package estl.dut.cdl.profolio.experience;

import estl.dut.cdl.profolio.profile.Profile;
import estl.dut.cdl.profolio.profile.ProfileService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/experience")
public class ExperienceController {

    @Autowired
    private ExperienceService experienceService;

    @Autowired
    private ProfileService profileService;

    @GetMapping("/add")
    public String addForm(@RequestParam("profileIdentifier") String profileIdentifier, Model model) {
        Experience e = new Experience();
        model.addAttribute("experience", e);
        model.addAttribute("profileIdentifier", profileIdentifier);
        return "experience-form";
    }

    @PostMapping("/add")
    public String add(Experience experience, @RequestParam("profileIdentifier") String profileIdentifier) {
        Profile p = profileService.getProfileByIdentifier(profileIdentifier);
        experience.setProfile(p);
        experienceService.save(experience);
        return "redirect:/profile/view?identifier=" + profileIdentifier;
    }

    @GetMapping("/edit")
    public String editForm(@RequestParam("id") Long id, @RequestParam(value = "profileIdentifier", required = false) String profileIdentifier, Model model) {
        Experience e = experienceService.findById(id).orElse(null);
        model.addAttribute("experience", e);
        model.addAttribute("profileIdentifier", profileIdentifier);
        return "experience-form";
    }

    @PostMapping("/edit")
    public String saveEdited(Experience experience, @RequestParam("profileIdentifier") String profileIdentifier) {
        Profile p = profileService.getProfileByIdentifier(profileIdentifier);
        experience.setProfile(p);
        experienceService.save(experience);
        return "redirect:/profile/view?identifier=" + profileIdentifier;
    }

    @PostMapping("/delete")
    public String delete(@RequestParam("id") Long id, @RequestParam("profileIdentifier") String profileIdentifier) {
        experienceService.deleteById(id);
        return "redirect:/profile/view?identifier=" + profileIdentifier;
    }
}
