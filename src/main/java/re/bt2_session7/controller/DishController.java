package re.bt2_session7.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import re.bt2_session7.model.Dish;

import java.util.Arrays;
import java.util.List;
/*
* Phần 1 - Phân tích logic (Nguyên tắc thiết kế mã nguồn)

Việc lặp lại đoạn code ở cả 3 hàm GET vi phạm nguyên tắc nào?

Giải thích: Đoạn code của Fresher đang vi phạm nghiêm trọng nguyên tắc DRY (Don't Repeat Yourself) – một trong những nguyên tắc cốt lõi nhất của Kỹ thuật phần mềm. Việc lặp đi lặp lại cùng một đoạn code model.addAttribute("categories", ...) ở nhiều hàm khác nhau làm phình to Controller một cách vô nghĩa và làm giảm tính tái sử dụng của mã nguồn.

Rủi ro về mặt bảo trì code nếu mở rộng ra 20 trang giao diện là gì?

Khó khăn trong cập nhật: Nếu trong tương lai, nhà hàng muốn thêm một danh mục mới (Ví dụ: "Đồ chay" hoặc "Món ăn kèm"), lập trình viên sẽ phải mở Controller ra, dò tìm và sửa lại list dữ liệu này bằng tay ở đúng 20 chỗ khác nhau.

Rủi ro sai lệch dữ liệu (Inconsistency): Trong quá trình sửa thủ công 20 chỗ, nguy cơ bỏ sót là rất cao. Chỉ cần quên cập nhật ở 1 trang, hệ thống sẽ rơi vào trạng thái hiển thị không đồng nhất (trang thì có mục "Đồ chay", trang thì không), gây ra lỗi giao diện nghiệp vụ nghiêm trọng và tốn rất nhiều thời gian để debug.
*
* */
@Controller
@RequestMapping("/merchant/dish")
public class DishController {

    @ModelAttribute("categories")
    public List<String> populateCategories() {
        return Arrays.asList("Món chính", "Đồ uống", "Tráng miệng", "Topping");
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("dish", new Dish());
        return "dish-add";
    }

    @GetMapping("/edit")
    public String showEditForm(Model model) {
        model.addAttribute("dish", new Dish("Trà sữa", "Đồ uống"));
        return "dish-edit";
    }

    @GetMapping("/search")
    public String handleSearch(@RequestParam(required = false) String keyword,
                               @RequestParam(required = false) String category,
                               Model model) {

        if (keyword != null || category != null) {
            System.out.println("Đang tìm kiếm: keyword=" + keyword + ", category=" + category);
            // Sau này bạn sẽ gọi Service tìm kiếm ở đây
            model.addAttribute("keyword", keyword);
            model.addAttribute("selectedCategory", category);
        }

        return "dish-search";
    }

    @PostMapping("/add")
    public String addDish(@ModelAttribute("dish") Dish dish, Model model) {
        System.out.println("Thêm món: " + dish.getName() + " - " + dish.getCategory());
        model.addAttribute("message", "Thêm thành công: " + dish.getName());
        return "dish-add";
    }

    @PostMapping("/edit")
    public String editDish(@ModelAttribute("dish") Dish dish, Model model) {
        System.out.println("Sửa món: " + dish.getName() + " - " + dish.getCategory());
        model.addAttribute("message", "Cập nhật thành công: " + dish.getName());
        return "dish-edit";
    }
}