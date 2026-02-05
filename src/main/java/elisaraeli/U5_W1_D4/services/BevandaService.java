package elisaraeli.U5_W1_D4.services;

import elisaraeli.U5_W1_D4.entities.Bevanda;
import elisaraeli.U5_W1_D4.repositories.BevandaRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
public class BevandaService {

    private final BevandaRepository bevandaRepository;

    @Autowired
    public BevandaService(BevandaRepository bevandaRepository) {
        this.bevandaRepository = bevandaRepository;
    }

    public Bevanda save(Bevanda bevanda) {
        Bevanda saved = bevandaRepository.save(bevanda);
        log.info("Bevanda salvata: {}", saved.getNome());
        return saved;
    }

    public List<Bevanda> findAll() {
        return bevandaRepository.findAll();
    }
}
