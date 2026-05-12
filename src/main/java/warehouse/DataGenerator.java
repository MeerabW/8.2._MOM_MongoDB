package warehouse;

import org.springframework.stereotype.Service;
import warehouse.model.ProductData;
import warehouse.model.Warehouse;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
@Service
public class DataGenerator {

    private static final String[] CATEGORIES = {
            "Elektronik", "Haushaltsgeräte", "Bürobedarf",
            "Werkzeuge", "Garten", "Sport & Freizeit"
    };

    private static final String[] CITIES = {"Berlin", "Hamburg", "München", "Köln", "Frankfurt"};

    public List<Warehouse> generateSampleData() {
        List<Warehouse> warehouses = new ArrayList<>();
        Random random = new Random();
        int totalProducts = 300;
        int productsPerWarehouse = totalProducts / 5;

        for (int i = 1; i <= 5; i++) {
            String wId = "WH-" + i;
            Warehouse wh = new Warehouse();
            wh.setWarehouseID(wId);
            wh.setWarehouseName("Zentrallager " + CITIES[i-1]);
            wh.setWarehouseAddress("Industriestraße " + (10 * i));
            wh.setWarehousePostalCode(String.format("%05d", 10000 + (i * 123)));
            wh.setWarehouseCity(CITIES[i-1]);
            wh.setWarehouseCountry("Deutschland");
            wh.setTimestamp(LocalDateTime.now());

            List<ProductData> products = new ArrayList<>();
            for (int j = 1; j <= productsPerWarehouse; j++) {
                int globalProductId = ((i - 1) * productsPerWarehouse) + j;

                String pCat = CATEGORIES[random.nextInt(CATEGORIES.length)];
                double quantity = 10 + (random.nextDouble() * 500);

                ProductData product = new ProductData(
                        wId,
                        "P-" + globalProductId,
                        "Produkt " + pCat + " #" + globalProductId,
                        pCat,
                        Math.round(quantity * 10.0) / 10.0 // 1 Nachkommastelle
                );
                // ID für MongoDB/Datenbank setzen, falls nötig
                product.setID("UID-" + wId + "-" + globalProductId);

                products.add(product);
            }
            wh.setProducts(products);
            warehouses.add(wh);
        }
        return warehouses;
    }
}