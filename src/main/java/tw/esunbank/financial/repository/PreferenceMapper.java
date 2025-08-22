package tw.esunbank.financial.repository;


import org.apache.ibatis.annotations.Mapper;
import tw.esunbank.financial.model.*; // 匯入所有模型
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface PreferenceMapper {
	// 新增
    int insertLikeList(LikeList likeList);

    // 查詢
    List<LikeList> findLikeListByAccountUse(@Param("accountUse") Integer accountUse);
    Product findProductByNo(@Param("productNo") int productNo);
    User findUserByUserID(@Param("userID") String userID);
    List<Account> findAccountsByUserID(@Param("userID") String userID);
    LikeList findLikeListBySN(@Param("sn") Integer sn);
    
    // 刪除
    int deleteLikeListBySN(@Param("sn") int sn);

    // 更改
    int updateLikeList(LikeList likeList);
	
}