package elisaraeli.U5_W1_D4.repositories;

import elisaraeli.U5_W1_D4.entities.Bevanda;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BevandaRepository extends JpaRepository<Bevanda, Long> {
}
