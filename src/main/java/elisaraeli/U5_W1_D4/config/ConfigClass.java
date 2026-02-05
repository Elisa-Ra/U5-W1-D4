package elisaraeli.U5_W1_D4.config;

import elisaraeli.U5_W1_D4.entities.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class ConfigClass {

    /// /////// TOPPINGS //////////
    @Bean
    public Topping formaggio() {
        return new Topping("Formaggio", 0.69, 92);
    }

    @Bean
    public Topping prosciutto() {
        return new Topping("Prosciutto", 0.99, 35);
    }

    @Bean
    public Topping cipolla() {
        return new Topping("Cipolla", 0.69, 22);
    }

    @Bean
    public Topping ananas() {
        return new Topping("Ananas", 0.79, 24);
    }

    @Bean
    public Topping salame() {
        return new Topping("Salame", 0.99, 86);
    }


    /// /////// PIZZE //////////
    @Bean
    public Pizza margherita() {
        return new Pizza("Margherita", 4.99, 1104);
    }

    @Bean
    public Pizza hawaiana(Topping prosciutto, Topping ananas) {
        return new Pizza("Hawaiana", 6.99, 1200);
    }

    @Bean
    public Pizza pizzaSalame(Topping salame) {
        return new Pizza("Pizza al Salame", 6.49, 1300);
    }


    /// /////// BEVANDE //////////
    @Bean
    public Bevanda limonata() {
        return new Bevanda("Limonata (0.33l)", 1.29, 128);
    }

    @Bean
    public Bevanda acqua() {
        return new Bevanda("Acqua (0.5l)", 1.29, 0);
    }

    @Bean
    public Bevanda vino() {
        return new Bevanda("Vino (0.75l, 13%)", 7.49, 607);
    }

    /// ///// MENU ////////
    @Bean
    public Menu menu(List<Prodotti> prodotti) {
        Menu menu = new Menu();
        prodotti.forEach(menu::addProdotto);
        return menu;
    }
}
