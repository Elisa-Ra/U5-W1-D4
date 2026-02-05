package elisaraeli.U5_W1_D4.entities;


import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "bevande")
@NoArgsConstructor
@Getter
@Setter
// il @ToString(callSuper = true) serve per far stampare al toString anche i campi della superclasse
@ToString(callSuper = true)
public class Bevanda extends Prodotti {


    public Bevanda(String nome, double prezzo, int calorie) {
        super(nome, prezzo, calorie);
    }
}
