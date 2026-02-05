package elisaraeli.U5_W1_D4.services;

import elisaraeli.U5_W1_D4.entities.Topping;
import elisaraeli.U5_W1_D4.repositories.ToppingRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
public class ToppingService {

    private final ToppingRepository toppingRepository;

    @Autowired
    public ToppingService(ToppingRepository toppingRepository) {
        this.toppingRepository = toppingRepository;
    }

    public Topping save(Topping topping) {
        Topping saved = toppingRepository.save(topping);
        log.info("Topping salvato: {}", saved.getNome());
        return saved;
    }

    public List<Topping> findAll() {
        return toppingRepository.findAll();
    }

    public List<Topping> toppingByPrezzoDesc() {
        return toppingRepository.findAllOrderByPrezzoDesc();
    }


}
