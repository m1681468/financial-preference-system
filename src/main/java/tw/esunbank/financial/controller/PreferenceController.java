package tw.esunbank.financial.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tw.esunbank.financial.model.LikeList;
import tw.esunbank.financial.service.PreferenceService;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/preferences")
public class PreferenceController {

    @Autowired
    private PreferenceService preferenceService;

    // 1. 新增喜好金融商品
    @PostMapping("/add")
    public ResponseEntity<String> addFinancialProduct(@RequestBody LikeList likeList) {
        int result = preferenceService.addFinancialProduct(likeList);

        if (result > 0) {
            return ResponseEntity.ok("新增成功！");
        } else {
            return ResponseEntity.badRequest().body("新增失敗！");
        }
    }

    // 2. 查詢喜好金融商品清單
    @GetMapping("/list/{userID}")
    public ResponseEntity<Map<String, Object>> getFinancialProductList(@PathVariable String userID) {
        Optional<Map<String, Object>> result = preferenceService.getFinancialProductList(userID);
        
        return result.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    // 3. 刪除喜好金融商品資訊
    @DeleteMapping("/{sn}")
    public ResponseEntity<String> deleteFinancialProduct(@PathVariable Integer sn) {
        int result = preferenceService.deleteFinancialProduct(sn);

        if (result > 0) {
            return ResponseEntity.ok("刪除成功！");
        } else {
            return ResponseEntity.badRequest().body("刪除失敗，找不到該筆資料！");
        }
    }

    // 4. 更改喜好金融商品資訊
    @PutMapping("/{sn}")
    public ResponseEntity<String> updateFinancialProduct(@PathVariable Integer sn, @RequestBody LikeList likeList) {
        likeList.setSn(sn);
        int result = preferenceService.updateFinancialProduct(likeList);

        if (result > 0) {
            return ResponseEntity.ok("更新成功！");
        } else {
            return ResponseEntity.badRequest().body("更新失敗，找不到該筆資料！");
        }
    }
}