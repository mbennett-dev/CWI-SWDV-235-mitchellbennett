package cwi.edu.Data;

import java.math.BigDecimal;
import java.util.List;

import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

public interface AccountsMapper {
    @Select("""
        SELECT account_id, user_id, account_type, balance
        FROM accounts
        WHERE user_id = #{userId}
        ORDER BY account_id
        LIMIT 1
        """)
    Accounts findByUserId(@Param("userId") int userId);

    @Select("""
        SELECT account_id, user_id, account_type, balance
        FROM accounts
        WHERE user_id = #{userId}
        ORDER BY account_id
        """)
    List<Accounts> findAllByUserId(@Param("userId") int userId);

    @Select("""
        SELECT account_id, user_id, account_type, balance
        FROM accounts
        WHERE account_id = #{accountId} AND user_id = #{userId}
        """)
    Accounts findOwnedAccount(@Param("accountId") int accountId,
                              @Param("userId") int userId);

    @Insert("""
        INSERT INTO accounts (user_id, account_type, balance)
        VALUES (#{userId}, #{accountType}, #{balance})
        """)
    @Options(useGeneratedKeys = true, keyProperty = "accountId", keyColumn = "account_id")
    int insert(Accounts account);

    @Update("""
        UPDATE accounts
        SET balance = balance + #{balanceChange}
        WHERE account_id = #{accountId}
          AND user_id = #{userId}
          AND balance + #{balanceChange} >= 0
        """)
    int applyBalanceChange(@Param("accountId") int accountId,
                           @Param("userId") int userId,
                           @Param("balanceChange") BigDecimal balanceChange);
}