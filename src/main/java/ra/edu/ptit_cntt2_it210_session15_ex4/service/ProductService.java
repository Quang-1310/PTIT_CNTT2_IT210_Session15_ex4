package ra.edu.ptit_cntt2_it210_session15_ex4.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ra.edu.ptit_cntt2_it210_session15_ex4.repository.ProductRepository;

@Service
public class ProductService {
    @Autowired
    private ProductRepository productRepository;

    public String applyBulkDiscount(String category, Double discount) {
        if (discount < 0 || discount > 100) {
            throw new IllegalArgumentException("Phần trăm giảm giá phải từ 0 đến 100!");
        }

        boolean hasProduct = productRepository.existsByCategoryAndStatus(category, "ACTIVE");
        if (!hasProduct) {
            return "Không tìm thấy sản phẩm nào thuộc danh mục '" + category + "' để cập nhật.";
        }

        int updatedCount = productRepository.updatePriceByCategory(category, discount);
        return "Cập nhật thành công cho " + updatedCount + " sản phẩm.";
    }
}
