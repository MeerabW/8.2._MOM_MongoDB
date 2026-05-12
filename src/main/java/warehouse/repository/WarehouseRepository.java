package warehouse.repository;

import java.util.List;
import org.springframework.data.mongodb.repository.MongoRepository;

import warehouse.model.ProductData;

public interface WarehouseRepository extends MongoRepository<ProductData, String> {

    List<ProductData> findByWarehouseID(String warehouseID);
    List<ProductData> findByProductID(String productID);
    void deleteByWarehouseID(String warehouseID);
    void deleteByProductIDAndWarehouseID(String productID, String warehouseID); }
