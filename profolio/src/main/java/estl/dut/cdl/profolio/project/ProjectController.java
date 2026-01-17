package estl.dut.cdl.profolio.project;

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
@RequestMapping("/project")
public class ProjectController {

    @Autowired
    private ProjectService projectService;

    @Autowired
    private ProfileService profileService;

    @GetMapping("/add")
    public String addForm(@RequestParam("profileIdentifier") String profileIdentifier, Model model) {
        Project p = new Project();
        model.addAttribute("project", p);
        model.addAttribute("profileIdentifier", profileIdentifier);
        return "project-form";
    }

    
    @PostMapping("/add")
    public String add(Project project, @RequestParam("profileIdentifier") String profileIdentifier) {
        Profile p = profileService.getProfileByIdentifier(profileIdentifier);
        project.setProfile(p);
        projectService.save(project);
        return "redirect:/profile/view?identifier=" + profileIdentifier;
    }

    @GetMapping("/edit")
    public String editForm(@RequestParam("id") Long id, @RequestParam(value = "profileIdentifier", required = false) String profileIdentifier, Model model) {
        Project p = projectService.findById(id).orElse(null);
        model.addAttribute("project", p);
        model.addAttribute("profileIdentifier", profileIdentifier);
        return "project-form";
    }

    @PostMapping("/edit")
    public String saveEdited(Project project, @RequestParam("profileIdentifier") String profileIdentifier) {
        Profile p = profileService.getProfileByIdentifier(profileIdentifier);
        project.setProfile(p);
        projectService.save(project);
        return "redirect:/profile/view?identifier=" + profileIdentifier;
    }

    @PostMapping("/delete")
    public String delete(@RequestParam("id") Long id, @RequestParam("profileIdentifier") String profileIdentifier) {
        projectService.deleteById(id);
        return "redirect:/profile/view?identifier=" + profileIdentifier;
    }
}
