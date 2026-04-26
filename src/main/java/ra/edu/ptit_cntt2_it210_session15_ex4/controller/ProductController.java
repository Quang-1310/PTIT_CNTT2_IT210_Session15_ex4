package ra.edu.ptit_cntt2_it210_session15_ex4.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import ra.edu.ptit_cntt2_it210_session15_ex4.service.ProductService;

@Controller
@RequestMapping("/")
public class ProductController {
    @Autowired
    private ProductService productService;

    @GetMapping("/admin/discount")
    public String showDiscountForm() {
        return "discount";
    }

    @PostMapping("/admin/discount")
    public String handleDiscount(@RequestParam String category,
                                 @RequestParam Double discount,
                                 RedirectAttributes redirectAttributes) {
        try {
            String message = productService.applyBulkDiscount(category, discount);
            redirectAttributes.addFlashAttribute("successMessage", message);
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
        }
        return "redirect:/admin/discount";
    }
}
