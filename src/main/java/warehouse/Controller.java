package warehouse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import warehouse.model.ProductData;
import warehouse.repository.WarehouseRepository;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/")
public class Controller {

    @Autowired
    private WarehouseRepository repository;

    // --- WAREHOUSE ENDPOINTS ---

    // POST /warehouse: Fügt einen neuen Standort hinzu (Initiales Produkt/Dummy)
    @PostMapping("/warehouse")
    public ProductData addWarehouse(@RequestBody ProductData initialData) {
        return repository.save(initialData);
    }

    // GET /warehouse: Alle Standorte und deren Bestand abrufen
    // Gruppiert die flache Liste nach WarehouseID für eine bessere Übersicht
    @GetMapping("/warehouse")
    public Map<String, List<ProductData>> getAllWarehouses() {
        return repository.findAll().stream()
                .collect(Collectors.groupingBy(ProductData::getWarehouseID));
    }

    // GET /warehouse/{id}: Bestand eines spezifischen Standortes abrufen
    @GetMapping("/warehouse/{id}")
    public List<ProductData> getWarehouseById(@PathVariable String id) {
        return repository.findByWarehouseID(id);
    }

    // DELETE /warehouse/{id}: Löscht einen Standort (alle zugehörigen Produkte)
    @DeleteMapping("/warehouse/{id}")
    public String deleteWarehouse(@PathVariable String id) {
        repository.deleteByWarehouseID(id);
        return "Lagerstandort " + id + " und alle zugehörigen Produkte wurden gelöscht.";
    }

    // --- PRODUCT ENDPOINTS ---

    // POST /product: Neues Produkt zu einem Standort hinzufügen
    @PostMapping("/product")
    public ProductData addProduct(@RequestBody ProductData product) {
        return repository.save(product);
    }

    // GET /product: Abrufen aller Produkte und deren Standorte
    @GetMapping("/product")
    public List<ProductData> getAllProducts() {
        return repository.findAll();
    }

    // GET /product/{id}: Abrufen eines Produktes (id) und dessen Standorte
    @GetMapping("/product/{id}")
    public List<ProductData> getProductById(@PathVariable String id) {
        return repository.findByProductID(id);
    }

    // DELETE /product/{id}: Löscht ein Produkt (anhand der DB-ID oder Product-ID)
    // Hier implementiert als Löschen einer spezifischen Produkt-ID
    @DeleteMapping("/product/{id}")
    public String deleteProduct(@PathVariable String id) {
        List<ProductData> products = repository.findByProductID(id);
        repository.deleteAll(products);
        return "Produkt " + id + " wurde von allen Standorten entfernt.";
    }
}