package elisaraeli.U5_W1_D4.runners;

import elisaraeli.U5_W1_D4.entities.Bevanda;
import elisaraeli.U5_W1_D4.entities.Menu;
import elisaraeli.U5_W1_D4.entities.Pizza;
import elisaraeli.U5_W1_D4.entities.Topping;
import elisaraeli.U5_W1_D4.services.BevandaService;
import elisaraeli.U5_W1_D4.services.PizzaService;
import elisaraeli.U5_W1_D4.services.ToppingService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class Runner implements CommandLineRunner {

    private final ApplicationContext ctx;
    private final PizzaService pizzaService;
    private final BevandaService bevandaService;
    private final ToppingService toppingService;

    public Runner(
            ApplicationContext ctx,
            PizzaService pizzaService,
            BevandaService bevandaService,
            ToppingService toppingService
    ) {
        this.ctx = ctx;
        this.pizzaService = pizzaService;
        this.bevandaService = bevandaService;
        this.toppingService = toppingService;
    }

    @Override
    public void run(String... args) throws Exception {


        Pizza pizza = ctx.getBean("hawaiana", Pizza.class);
        Bevanda bevanda = ctx.getBean("limonata", Bevanda.class);
        Topping topping = ctx.getBean("prosciutto", Topping.class);
        Pizza pizza1 = ctx.getBean("pizzaSalame", Pizza.class);
        Bevanda bevanda1 = ctx.getBean("vino", Bevanda.class);
        Topping topping1 = ctx.getBean("formaggio", Topping.class);
        Pizza pizza2 = ctx.getBean("margherita", Pizza.class);
        Bevanda bevanda2 = ctx.getBean("acqua", Bevanda.class);
        Topping topping2 = ctx.getBean("ananas", Topping.class);

        toppingService.save(topping);
        bevandaService.save(bevanda);
        pizzaService.save(pizza);
        toppingService.save(topping1);
        bevandaService.save(bevanda1);
        pizzaService.save(pizza1);
        toppingService.save(topping2);
        bevandaService.save(bevanda2);
        pizzaService.save(pizza2);

        log.info("Dati salvati correttamente!");
        log.info("Pizze con prezzo minore di 6 euro ");
        pizzaService.findByPrezzoLessThan(6.0)
                .forEach(p -> log.info(p.toString()));

        log.info("Topping in ordine di prezzo decrescente");
        toppingService.toppingByPrezzoDesc().forEach(t -> log.info(t.toString()));

        Menu menu = ctx.getBean(Menu.class);

        log.info("MENU: ");
        menu.getProdottiMenu().forEach(p -> log.info(p.toString()));

    }

}
