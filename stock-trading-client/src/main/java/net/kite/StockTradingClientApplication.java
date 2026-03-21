package net.kite;

import net.kite.service.StockClientService;
import net.kite.service.StockClientStreamingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class StockTradingClientApplication implements CommandLineRunner {

    @Autowired
    private StockClientService stockClientService;


    @Autowired
    private StockClientStreamingService stockClientStreamingService;

	public static void main(String[] args) {
		SpringApplication.run(StockTradingClientApplication.class, args);
        System.out.println("Last Life Is Here");
	}

    @Override
    public void run(String... args) throws Exception {

        //System.out.println("Last Life Is Here Not Find Main "+stockClientService.getStockPrice("abc"));
        //stockClientStreamingService.subscribeToStockPrice("abc");
        stockClientStreamingService.placeBulkOrder();
    }
}
