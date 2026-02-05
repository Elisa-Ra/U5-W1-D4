package elisaraeli.U5_W1_D4.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "pizze")
@NoArgsConstructor
@Getter
@Setter
@ToString(callSuper = true)
public class Pizza extends Prodotti {

    public Pizza(String nome, double prezzo, int calorie) {
        super(nome, prezzo, calorie);
    }
}

