package isgb.lig.bibliotheque.controler;

import isgb.lig.bibliotheque.model.LivreModel;
import isgb.lig.bibliotheque.service.LivreService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/livres")
public class LivreController {
    private final LivreService l;
    public LivreController(LivreService l)
    {this.l=l;}

    @GetMapping("/afficher")
    public List<LivreModel> afficher ()
    {return l.getLivres();}

    @PostMapping("/ajouterLivre")
    public LivreModel ajouter (@RequestBody LivreModel lv)
    {
        l.ajouterLivre(lv);
        return lv;
    }
}
