package elisaraeli.U5_W1_D4.entities;

import jakarta.persistence.Column;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@MappedSuperclass
@Getter
@Setter
@NoArgsConstructor
@ToString
public abstract class Prodotti {

    @Column(nullable = false)
    protected String nome;

    @Column(nullable = false)
    protected double prezzo;

    @Column(nullable = false)
    protected int calorie;

    public Prodotti(String nome, double prezzo, int calorie) {
        this.nome = nome;
        this.prezzo = prezzo;
        this.calorie = calorie;
    }
}


