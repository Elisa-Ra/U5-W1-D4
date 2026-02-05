package elisaraeli.U5_W1_D4.services;

import elisaraeli.U5_W1_D4.entities.Pizza;
import elisaraeli.U5_W1_D4.repositories.PizzaRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
public class PizzaService {

    private final PizzaRepository pizzaRepository;

    @Autowired
    public PizzaService(PizzaRepository pizzaRepository) {
        this.pizzaRepository = pizzaRepository;
    }

    public Pizza save(Pizza pizza) {
        Pizza saved = pizzaRepository.save(pizza);
        log.info("Pizza salvata: {}", saved.getNome());
        return saved;
    }

    public List<Pizza> findAll() {
        return pizzaRepository.findAll();
    }

    public List<Pizza> findByPrezzoLessThan(double prezzo) {
        return pizzaRepository.findByPrezzoLessThan(prezzo);
    }

}
