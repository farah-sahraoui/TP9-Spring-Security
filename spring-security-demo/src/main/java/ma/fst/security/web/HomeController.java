package ma.fst.security.web;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class HomeController {

    @GetMapping("/")
    public String accueil() {
        return "index";
    }


    @GetMapping("/user/dashboard")
    @ResponseBody
    public String tableauDeBordUser() {
        return "Bienvenue dans votre espace privé (USER). <br> <a href='/logout'>Se déconnecter</a>";
    }


    @GetMapping("/admin/dashboard")
    @ResponseBody
    public String tableauDeBordAdmin() {
        return "Panneau de contrôle administrateur (ADMIN). <br> <a href='/logout'>Se déconnecter</a>";
    }

    @GetMapping("/login")
    public String pageConnexion() {
        return "login";
    }
}