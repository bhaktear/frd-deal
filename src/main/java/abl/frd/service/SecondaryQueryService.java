package abl.frd.service;
import org.springframework.stereotype.Service;
import java.util.*;
import abl.frd.helper.ExchangeHouse;
import abl.frd.repository.SecondaryQueryRepository;

@Service 
@SuppressWarnings("unchecked")
public class SecondaryQueryService {
    private final SecondaryQueryRepository secondaryQueryRepository;
    public SecondaryQueryService(SecondaryQueryRepository secondaryQueryRepository){
        this.secondaryQueryRepository = secondaryQueryRepository;
    }

    public Map<String, Object> getUser(String userId){
        return secondaryQueryRepository.getUser(userId);
    }

    public List<ExchangeHouse> getExchangeHouse(String exchangeCode){
        return processExchangeHouse(secondaryQueryRepository.getExchangeHouse(exchangeCode));
    }

    public List<ExchangeHouse> getExchangeHouseWhereIn(List<String> exchangeCodes){
        return processExchangeHouse(secondaryQueryRepository.getExchangeHouseWhereIn(exchangeCodes));
    }

    public List<ExchangeHouse> processExchangeHouse(Map<String, Object> resp ){
        List<ExchangeHouse> exchangeHouseList = new ArrayList<>();
        if((int) resp.get("err") == 1)  return exchangeHouseList;
        List<Map<String,Object>> exList = (List<Map<String, Object>>) resp.get("data");
        for(Map<String, Object> ex : exList){
            ExchangeHouse exchangeHouse = new ExchangeHouse();
            exchangeHouse.setExchangeCode(ex.get("exchange_code").toString());
            exchangeHouse.setExchangeName(ex.get("exchange_name").toString());
            exchangeHouse.setExchangeShortName(ex.get("exchange_short_name").toString());
            exchangeHouse.setNrtaCode(ex.get("nrta_code").toString());
            exchangeHouse.setCountryCode(ex.get("country_code").toString());
            exchangeHouse.setCountryName(ex.get("country_name").toString());
            exchangeHouse.setBbExCode(ex.get("bb_ex_code").toString());
            exchangeHouse.setBbExName(ex.get("bb_ex_name").toString());
            exchangeHouse.setActiveStatus( (Boolean) ex.get("active_status"));
            exchangeHouseList.add(exchangeHouse);
        }
        return exchangeHouseList;
    }
}
