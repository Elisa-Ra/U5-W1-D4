package elisaraeli.U5_W1_D4.repositories;

import elisaraeli.U5_W1_D4.entities.Pizza;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PizzaRepository extends JpaRepository<Pizza, Long> {

    List<Pizza> findByPrezzoLessThan(double prezzo);

}
