package abl.frd.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import abl.frd.model.FxCurrency;
import java.util.*;

@Repository
public interface FxCurrencyRepository extends JpaRepository<FxCurrency, Integer>{
    List<FxCurrency> findByPublished(int published);
}
