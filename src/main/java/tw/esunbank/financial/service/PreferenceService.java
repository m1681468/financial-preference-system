package tw.esunbank.financial.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tw.esunbank.financial.model.*;
import tw.esunbank.financial.repository.PreferenceMapper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class PreferenceService {

    @Autowired
    private PreferenceMapper preferenceMapper;

    // 實作新增方法
    public int addFinancialProduct(LikeList likeList) {
        Product product = preferenceMapper.findProductByNo(likeList.getProductNo());
        if (product == null) {
            return 0;
        }

        Double totalAmount = product.getPrice() * likeList.getOrderQuantity();
        Double totalFee = totalAmount * product.getFeeRate();
        
        likeList.setTotalAmount(totalAmount);
        likeList.setTotalFee(totalFee);

        return preferenceMapper.insertLikeList(likeList);
    }

    // 實作查詢方法
    public Optional<Map<String, Object>> getFinancialProductList(String userID) {
        User user = preferenceMapper.findUserByUserID(userID);
        if (user == null) {
            return Optional.empty();
        }

        List<Account> userAccounts = preferenceMapper.findAccountsByUserID(userID);
        
        List<Map<String, Object>> productList = new ArrayList<>();
        Double totalAmount = 0.0;
        Double totalFee = 0.0;
        
        for (Account account : userAccounts) {
            List<LikeList> likeLists = preferenceMapper.findLikeListByAccountUse(account.getAccountId());
            
            for (LikeList likeList : likeLists) {
                Product product = preferenceMapper.findProductByNo(likeList.getProductNo());
                if (product != null) {
                    Map<String, Object> productInfo = new HashMap<>();
                    productInfo.put("sn", likeList.getSn());
                    productInfo.put("productName", product.getProductName());
                    productInfo.put("accountNumber", account.getAccountNumber());
                    productInfo.put("totalAmount", likeList.getTotalAmount());
                    productInfo.put("totalFee", likeList.getTotalFee());
                    productList.add(productInfo);
                }
            }

            totalAmount += likeLists.stream().mapToDouble(LikeList::getTotalAmount).sum();
            totalFee += likeLists.stream().mapToDouble(LikeList::getTotalFee).sum();
        }
        totalAmount = totalFee + totalAmount;
        Map<String, Object> result = new HashMap<>();
        result.put("userName", user.getUserName());
        result.put("email", user.getEmail());
        result.put("totalAmount", totalAmount);
        result.put("totalFee", totalFee);
        result.put("productList", productList);
        
        return Optional.of(result);
    }

    // 實作刪除方法
    public int deleteFinancialProduct(Integer sn) {
        return preferenceMapper.deleteLikeListBySN(sn);
    }

    // 實作更改方法
    public int updateFinancialProduct(LikeList likeList) {
        Optional<LikeList> existingLikeList = Optional.ofNullable(preferenceMapper.findLikeListBySN(likeList.getSn()));
        if (existingLikeList.isEmpty()) {
            return 0; // 或者拋出例外
        }
        
        Product product = preferenceMapper.findProductByNo(likeList.getProductNo());
        if (product != null) {
            Double totalAmount = product.getPrice() * likeList.getOrderQuantity();
            Double totalFee = totalAmount * product.getFeeRate();
            likeList.setTotalAmount(totalAmount);
            likeList.setTotalFee(totalFee);
        }
        
        return preferenceMapper.updateLikeList(likeList);
    }
}