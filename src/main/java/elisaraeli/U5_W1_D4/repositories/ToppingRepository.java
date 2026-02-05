package elisaraeli.U5_W1_D4.repositories;

import elisaraeli.U5_W1_D4.entities.Topping;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ToppingRepository extends JpaRepository<Topping, Long> {
    @Query("SELECT t FROM Topping t ORDER BY t.prezzo DESC")
    List<Topping> findAllOrderByPrezzoDesc();

}
