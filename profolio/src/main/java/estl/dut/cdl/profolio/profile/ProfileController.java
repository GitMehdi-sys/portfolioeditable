package estl.dut.cdl.profolio.profile;

import java.util.Optional;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.InitBinder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

@Controller
@RequestMapping("/profile")
public class ProfileController {

    @Autowired
    private ProfileService profileService;

    @GetMapping
    public String index() {
        return "index";
    }

    @PostMapping("/login")
    public String login(Profile profile, Model model) {
        Optional<Profile> optionnelProfile = profileService.getProfileByEmailAndPassword(profile.getEmail(), profile.getPassword());
        if(optionnelProfile.isPresent())
            return "redirect:/profile/view?identifier=" + optionnelProfile.get().getIdentifier();
        else{
            model.addAttribute("msg", "Échec de l'authentification. Veuillez vérifier votre email/mot de passe.");
            return "index";
        }
    }

    @GetMapping("/sign-up")
    public String signupProfile() {
        return "account";
    }

    @PostMapping("/create")
    public String createProfile(Profile profile) {
        profileService.createProfile(profile);
        return "redirect:/profile/view?identifier=" + profile.getIdentifier();
    }

    @GetMapping("/view")
    public String viewProfile(@RequestParam("identifier") String identifier, Model model) {
        Profile profile = profileService.getProfileByIdentifier(identifier);
        model.addAttribute("profile", profile);
        // keep the view populating lists via ProfileService helpers
        model.addAttribute("experiences", profileService.getExperiences(identifier));
        model.addAttribute("formations", profileService.getFormations(identifier));
        model.addAttribute("projects", profileService.getProjects(identifier));
        return "profile";
    }
    /*
    @PostMapping("/posts/update")
    public String putPost(Post post, @RequestParam("id") String bloggerId, @RequestPart("imagefile") MultipartFile imageFile) throws Exception {
        post.setBlogger(bloggerService.getBlogger(bloggerId));
        post.setPublishDatetime(postService.getPost(post.getCode()).getPublishDatetime());
        if (!imageFile.isEmpty())
            post.setPhoto(imageFile.getBytes());
        else
            post.setPhoto(postService.getPost(post.getCode()).getPhoto());
        String str = postService.updatePost(post);
        return "redirect:/posts/blogger-posts?id=" + bloggerId;
    }
    */
    // update basic profile info (exclude email and password)
    @PostMapping("/update")
    public String updateProfile(Profile profile, @RequestParam(value = "imagefile", required = false) MultipartFile imagefile) {
        // preserve existing email/password if the incoming form doesn't include them
        try {
            Profile existing = profileService.getProfileByIdentifier(profile.getIdentifier());
            if (existing != null) {
                // preserve email/password if form left them empty
                if (profile.getEmail() == null || profile.getEmail().isBlank()) profile.setEmail(existing.getEmail());
                if (profile.getPassword() == null || profile.getPassword().isBlank()) profile.setPassword(existing.getPassword());
                // if no new picture uploaded, keep existing picture
                if ((imagefile == null || imagefile.isEmpty()) && existing.getPicture() != null) {
                    profile.setPicture(existing.getPicture());
                }
            }
            // if new picture provided, overwrite
            if (imagefile != null && !imagefile.isEmpty()) {
                try {
                    profile.setPicture(imagefile.getBytes());
                } catch (java.io.IOException ioe) {
                    // ignore picture update on error
                }
            }
        } catch (Exception ex) {
            // if anything goes wrong retrieving existing profile, proceed with update as-is
        }
        profileService.updateProfile(profile);
        return "redirect:/profile/view?identifier=" + profile.getIdentifier();
    }

    @GetMapping("/{identifier}")
    public String home(@PathVariable("identifier") String identifier, Model model) {

        Profile profile = profileService.getProfileByIdentifier(identifier);
        model.addAttribute("profile", profile);
        // keep the view populating lists via ProfileService helpers
        model.addAttribute("experiences", profileService.getExperiences(identifier));
        model.addAttribute("formations", profileService.getFormations(identifier));
        model.addAttribute("projects", profileService.getProjects(identifier));

        return "home";
    }

    @GetMapping("/photo/{identifier}")
    public ResponseEntity<byte[]> getImage(@PathVariable("identifier") String identifier) {
        Profile profile = profileService.getProfileByIdentifier(identifier);
        byte[] imageBytes = profile != null ? profile.getPicture() : null;
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.IMAGE_PNG); // Adjust based on image type
        return new ResponseEntity<>(imageBytes, headers, HttpStatus.OK);
    }
     
    @InitBinder
    public void initBinder(WebDataBinder binder) {
        // disallow automatic binding of the multipart file into the byte[] property
        binder.setDisallowedFields("picture");
    }
    

}

