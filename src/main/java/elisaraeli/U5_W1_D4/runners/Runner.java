package elisaraeli.U5_W1_D4.runners;

import elisaraeli.U5_W1_D4.entities.Bevanda;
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

        // toppingService.save(topping);
        //  bevandaService.save(bevanda);
        // pizzaService.save(pizza);

        log.info("Dati salvati correttamente!");
        log.info("Pizze con prezzo minore di 6 euro ");
        pizzaService.findByPrezzoLessThan(6.0)
                .forEach(p -> log.info(p.toString()));

        log.info("Topping in ordine di prezzo decrescente");
        toppingService.toppingByPrezzoDesc().forEach(t -> log.info(t.toString()));

    }

}
