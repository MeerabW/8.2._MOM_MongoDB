package warehouse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import org.springframework.context.annotation.Bean;
import org.springframework.data.mongodb.repository.config.EnableMongoRepositories;
import org.springframework.web.client.RestTemplate;
import warehouse.model.ProductData;
import warehouse.repository.WarehouseRepository;

@SpringBootApplication
@EnableMongoRepositories(basePackages = "warehouse.repository")
public class Application implements CommandLineRunner {

	@Autowired
	private WarehouseRepository repository;

    @Autowired
    private DataGenerator dataGenerator;

	public static void main(String[] args) {
		SpringApplication.run(Application.class, args);
	}
    @Bean
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }
    /**
	@Override
	public void run(String... args) throws Exception {

		// Initialize product data repository
		repository.deleteAll();

		// save a couple of product data
		repository.save(new ProductData("1","00-443175","Bio Orangensaft Sonne","Getraenk", 2500));
		repository.save(new ProductData("1","00-871895","Bio Apfelsaft Gold","Getraenk", 3420));
		repository.save(new ProductData("1","01-926885","Ariel Waschmittel Color","Waschmittel", 478));
		repository.save(new ProductData("1","02-234811","Mampfi Katzenfutter Rind","Tierfutter", 1324));
		repository.save(new ProductData("2","03-893173","Saugstauberbeutel Ingres","Reinigung", 7390));
		System.out.println();

		// fetch all products
		System.out.println("ProductData found with findAll():");
		System.out.println("-------------------------------");
		for (ProductData productdata : repository.findAll()) {
			System.out.println(productdata);
		}
		System.out.println();

		// Fetch single product
		System.out.println("Record(s) found with ProductID(\"00-871895\"):");
		System.out.println("--------------------------------");
		System.out.println(repository.findByProductID("00-871895"));
		System.out.println();

		// Fetch all products of Warehouse 1
		System.out.println("Record(s) found with findByWarehouseID(\"1\"):");
		System.out.println("--------------------------------");
		for (ProductData productdata : repository.findByWarehouseID("1")) {
			System.out.println(productdata);
		}
		System.out.println();

		// Fetch all products of Warehouse 2
		System.out.println("Record(s) found with findByWarehouseID(\"2\"):");
		System.out.println("--------------------------------");
		for (ProductData productdata : repository.findByWarehouseID("2")) {
			System.out.println(productdata);
		}

	}*/
    @Override
    public void run(String... args) throws Exception {

        // 1. Alles löschen
        repository.deleteAll();

        var testWarehouses = dataGenerator.generateSampleData();

        for (warehouse.model.Warehouse wh : testWarehouses) {
            repository.saveAll(wh.getProducts());
        }

        System.out.println("--- Testdaten-Generierung abgeschlossen! ---");
        System.out.println("Anzahl Dokumente in DB: " + repository.count());
        System.out.println();

        System.out.println("Stichprobe der generierten Produkte:");
        System.out.println("-------------------------------");
        repository.findAll().stream().limit(5).forEach(System.out::println);

        System.out.println();

        System.out.println("Record(s) found with findByWarehouseID(\"WH-1\"):");
        System.out.println("--------------------------------");
        for (ProductData productdata : repository.findByWarehouseID("WH-1")) {
            System.out.println(productdata);
        }
    }
}
