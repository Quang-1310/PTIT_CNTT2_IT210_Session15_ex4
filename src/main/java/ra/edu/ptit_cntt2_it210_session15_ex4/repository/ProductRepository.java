package ra.edu.ptit_cntt2_it210_session15_ex4.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import ra.edu.ptit_cntt2_it210_session15_ex4.model.entity.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    @Modifying
    @Transactional
    @Query("UPDATE Product p SET p.price = p.price - (p.price * :discount / 100) " +
            "WHERE p.category = :category AND p.status = 'ACTIVE'")
    int updatePriceByCategory(String category, Double discount);

    boolean existsByCategoryAndStatus(String category, String status);
}
