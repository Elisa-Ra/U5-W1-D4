package elisaraeli.U5_W1_D4.entities;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
public class Menu {

    private List<Prodotti> prodottiMenu = new ArrayList<>();

    public void addProdotto(Prodotti prodotto) {
        prodottiMenu.add(prodotto);
    }
}