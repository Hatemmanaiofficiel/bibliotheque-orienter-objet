package isgb.lig.bibliotheque.service;

import isgb.lig.bibliotheque.model.LivreModel;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class LivreService {
    private List<LivreModel> Livres =new ArrayList<>();
    {
        Livres.add(new LivreModel("le petit prince","antoine"));
        Livres.add(new LivreModel("les miserables","hugo"));
        Livres.add(new LivreModel("la bete humaine","gustave"));

    }
    public List<LivreModel> getLivres()
    {return Livres;}
    public LivreModel ajouterLivre(LivreModel lv)
    {
        Livres.add(lv);
        return lv;
    }

}
