package estl.dut.cdl.profolio.formation;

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
@RequestMapping("/formation")
public class FormationController {

    @Autowired
    private FormationService formationService;

    @Autowired
    private ProfileService profileService;

    @GetMapping("/add")
    public String addForm(@RequestParam("profileIdentifier") String profileIdentifier, Model model) {
        Formation f = new Formation();
        model.addAttribute("formation", f);
        model.addAttribute("profileIdentifier", profileIdentifier);
        return "formation-form";
    }

    @PostMapping("/add")
    public String add(Formation formation, @RequestParam("profileIdentifier") String profileIdentifier) {
        Profile p = profileService.getProfileByIdentifier(profileIdentifier);
        formation.setProfile(p);
        formationService.save(formation);
        return "redirect:/profile/view?identifier=" + profileIdentifier;
    }

    @GetMapping("/edit")
    public String editForm(@RequestParam("id") Long id, @RequestParam(value = "profileIdentifier", required = false) String profileIdentifier, Model model) {
    Formation f = formationService.findById(id).orElse(null);
        model.addAttribute("formation", f);
        model.addAttribute("profileIdentifier", profileIdentifier);
        return "formation-form";
    }

    @PostMapping("/edit")
    public String saveEdited(Formation formation, @RequestParam("profileIdentifier") String profileIdentifier) {
        Profile p = profileService.getProfileByIdentifier(profileIdentifier);
        formation.setProfile(p);
        formationService.save(formation);
        return "redirect:/profile/view?identifier=" + profileIdentifier;
    }

    @PostMapping("/delete")
    public String delete(@RequestParam("id") Long id, @RequestParam("profileIdentifier") String profileIdentifier) {
        formationService.deleteById(id);
        return "redirect:/profile/view?identifier=" + profileIdentifier;
    }
}
