package elisaraeli.U5_W1_D4.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Topping extends JpaRepository<Topping, Long> {
}
