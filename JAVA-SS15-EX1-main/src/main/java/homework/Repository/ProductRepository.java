package homework.Repository;

import homework.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    // Tìm kiếm sản phẩm theo danh mục và giá
    List<Product> findByCategoryAndPriceLessThanEqualAndStockQuantityGreaterThan(
            String category,
            Double maxPrice,
            Integer stockQuantity
    );
}
// Method cũ sai 2 điểm:
// 1) Dùng LessThan nên bỏ sót sản phẩm có giá đúng bằng maxPrice.
// 2) Không lọc stockQuantity > 0 nên vẫn trả về sản phẩm hết hàng.
