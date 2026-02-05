package elisaraeli.U5_W1_D4.entities;


import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "bevande")
@NoArgsConstructor
@Getter
@Setter
// il @ToString(callSuper = true) serve per far stampare al toString anche i campi della superclasse
@ToString(callSuper = true)
public class Bevanda extends Prodotti {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Setter(AccessLevel.NONE)
    private Long id;

    public Bevanda(String nome, double prezzo, int calorie) {
        super(nome, prezzo, calorie);
    }
}
