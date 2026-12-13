package abl.frd.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDate;
import java.util.*;
import abl.frd.model.DailyRemittanceDeal;


@Repository
public interface DailyRemittanceDealRepository extends JpaRepository<DailyRemittanceDeal, Integer>{
    @Query("SELECT n FROM DailyRemittanceDeal n WHERE n.userId=:userId AND n.dealDate=:dealDate ORDER BY n.id DESC")
    List<DailyRemittanceDeal> findByUserIdAndDealDate(@Param("userId") int userId, @Param("dealDate") LocalDate dealDate);
    @Query("SELECT n FROM DailyRemittanceDeal n WHERE n.dealDate=:dealDate  ORDER BY n.id DESC")
    List<DailyRemittanceDeal> findByDealDate(@Param("dealDate") LocalDate dealDate);
    @Query("SELECT n FROM DailyRemittanceDeal n WHERE n.status=:status and n.dealDate=:dealDate ORDER BY n.id DESC")
    List<DailyRemittanceDeal> findByDealDateAndStatus(@Param("status") int status, @Param("dealDate") LocalDate dealDate);
    @Transactional
    @Modifying
    @Query("UPDATE DailyRemittanceDeal n set n.status=:status WHERE n.id=:id")
    int updateStatusById(@Param("id") int id, @Param("status") int status);
    @Transactional
    @Modifying
    @Query("UPDATE DailyRemittanceDeal n set n.status=:status, n.agreedRate = :agreedRate, n.fcAmount = :fcAmount, n.bdtAmount=:bdtAmount WHERE n.id=:id")
    int updateDealAgreeById(@Param("id") int id, @Param("status") int status, @Param("agreedRate") Double agreedRate, @Param("fcAmount") Double fcAmount,
        @Param("bdtAmount") Double bdtAmount);
}
