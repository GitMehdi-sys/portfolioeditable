package estl.dut.cdl.profolio.formation;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class FormationService {

    @Autowired
    private FormationRepository formationRepository;

    public List<Formation> findByProfileIdentifier(String profileIdentifier) {
        return formationRepository.findByProfileIdentifier(profileIdentifier);
    }

    public Optional<Formation> findById(Long id) {
        return formationRepository.findById(id);
    }

    public Formation save(Formation formation) {
        return formationRepository.save(formation);
    }

    public void deleteById(Long id) {
        formationRepository.deleteById(id);
    }
}
