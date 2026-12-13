package abl.frd.service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import abl.frd.helper.ExchangeHouse;
import abl.frd.model.DailyRemittanceDeal;
import abl.frd.model.FxCurrency;
import abl.frd.repository.DailyRemittanceDealRepository;
import abl.frd.repository.FxCurrencyRepository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;

@Service
public class DailyRemittanceDealService {
    @Autowired 
    DailyRemittanceDealRepository dailyRemittanceDealRepository;
    @Autowired 
    SecondaryQueryService secondaryQueryService;
    @Autowired 
    FxCurrencyRepository fxCurrencyRepository;

    public Map<String, Object> add(int userId, Map<String, String> formData){
        Map<String, Object> resp = new HashMap<>();
        String exchangeCode = formData.get("exchange_code").trim();
        String currency = formData.get("currency").trim();
        Double askedRate = CommonService.convertStringToDouble(formData.get("asked_rate").trim());
        Double offerRate = CommonService.convertStringToDouble(formData.get("offer_rate").trim());
        LocalDateTime currentDateTime = CommonService.getCurrentDateTime();
        LocalDate dealDate = currentDateTime.toLocalDate();

        DailyRemittanceDeal dailyRemittanceDeal = new DailyRemittanceDeal();
        dailyRemittanceDeal.setExchangeCode(exchangeCode);
        dailyRemittanceDeal.setCurrencyCode(currency);
        dailyRemittanceDeal.setOfferRate(offerRate);
        dailyRemittanceDeal.setAskedRate(askedRate);
        dailyRemittanceDeal.setStatus(0);
        dailyRemittanceDeal.setDealDate(dealDate);
        dailyRemittanceDeal.setUserId(userId);
        
        try{
            dailyRemittanceDealRepository.save(dailyRemittanceDeal);
            resp = CommonService.getResp(0, "Information Saved Succesfully", null);
        }catch(Exception e){
            e.printStackTrace();
            resp = CommonService.getResp(1, e.getMessage(), null);
        }
        return resp;
    }

    public Map<String, Object> getList(int userId, String roleId, Map<String, Object> request){
        String statusStr = request.get("status").toString();
        String date = request.get("date").toString();
        if(date.isEmpty())  date = CommonService.getCurrentDate("yyyy-MM-dd");
        LocalDate dealDate = CommonService.convertStringToLocalDate(date, "yyyy-MM-dd");
  
        List<DailyRemittanceDeal> dailyRemittanceDealList = new ArrayList<>();
        if(("1").equals(roleId)){
            dailyRemittanceDealList = dailyRemittanceDealRepository.findByUserIdAndDealDate(userId, dealDate);
        }else if(("2").equals(roleId)){
            if(statusStr.isEmpty()){
                dailyRemittanceDealList = dailyRemittanceDealRepository.findByDealDate(dealDate);
            }else{
                dailyRemittanceDealList = dailyRemittanceDealRepository.findByDealDateAndStatus(CommonService.convertStringToInt(statusStr), dealDate);
            }
        }
        List<Map<String, Object>> dataList = new ArrayList<>();
        int i = 1;
        List<ExchangeHouse> exchangeHouseList = secondaryQueryService.getExchangeHouse(null);
        Map<String,Object> exchangeDetails = new HashMap<>();
        for(ExchangeHouse exchangeHouse: exchangeHouseList){
            exchangeDetails.put(exchangeHouse.getExchangeCode(), exchangeHouse.getExchangeName());
        }
        Map<String,Object> statusMap = CommonService.getStatus();
        Map<String,Object> currencyDetails = new HashMap<>();
        List<FxCurrency> fxCurrencyList = fxCurrencyRepository.findByPublished(1);
        for(FxCurrency fxCurrency: fxCurrencyList){
            currencyDetails.put(String.valueOf(fxCurrency.getCode()), fxCurrency.getName());
        }

        for(DailyRemittanceDeal dailyRemittanceDeal: dailyRemittanceDealList){
            Map<String, Object> data = new HashMap<>();
            String exchangeCode = dailyRemittanceDeal.getExchangeCode();
            int status = dailyRemittanceDeal.getStatus();
            int isApprove = (status == 0 && ("1").equals(roleId)) ? 1:0;
            int isDeny = (status == 0 && ("1").equals(roleId)) ? 1:0;
            String statusCls = "";
            if(status == 1) statusCls = "text-success fw-bold";
            if(status == 2) statusCls = "text-danger fw-bold";
            if(status == 0) statusCls = "text-primary fw-bold";
            
            data.put("sl", i++);
            data.put("exchangeName", exchangeDetails.get(exchangeCode).toString());
            data.put("currency", currencyDetails.get(dailyRemittanceDeal.getCurrencyCode()));
            data.put("askedRate", dailyRemittanceDeal.getAskedRate());
            data.put("offerRate", dailyRemittanceDeal.getOfferRate());
            data.put("agreedRate", dailyRemittanceDeal.getAgreedRate());
            data.put("fcAmount", dailyRemittanceDeal.getFcAmount());
            data.put("bdtAmount", dailyRemittanceDeal.getBdtAmount());
            data.put("dealDate", dailyRemittanceDeal.getDealDate());
            data.put("status", CommonService.generateClassForText(statusMap.get(String.valueOf(status)).toString(), statusCls));
            data.put("action", "");
            data.put("isApprove", isApprove);
            data.put("isDeny", isDeny);
            data.put("id", dailyRemittanceDeal.getId());
            dataList.add(data);
        }
        Map<String, Object> resp = CommonService.getResp(0, "", dataList);
        return resp;

    }
    @Transactional 
    public Map<String, Object> updateStatus(String roleId, Map<String, Object> request){
        Map<String, Object> resp = new HashMap<>();
        try{
            int id = CommonService.convertStringToInt(request.get("id").toString());
            int status = CommonService.convertStringToInt(request.get("status").toString());
            if(status == 0 || id == 0)  return CommonService.getResp(1, "Invalid status or ID", null);
            int update = 0;
            if(status == 1){
                String agreedRateStr = request.get("agreedRate").toString();
                String fcAmountStr = request.get("fcAmount").toString();
                Double agreedRate = CommonService.convertStringToDouble(agreedRateStr);
                Double fcAmount = CommonService.convertStringToDouble(fcAmountStr);
                Double bdtAmount = fcAmount * agreedRate;
                if(agreedRate == 0 || fcAmount == 0){
                    return CommonService.getResp(1, "Invalid Agree Rate or Fc Amount", null);
                }
                update = dailyRemittanceDealRepository.updateDealAgreeById(id, status, agreedRate, fcAmount, bdtAmount);
            }else if(status == 2){
                update = dailyRemittanceDealRepository.updateStatusById(id, status);
            }
            if(update == 1) resp = CommonService.getResp(0, "Data Updated", null);
            else resp = CommonService.getResp(1, "Data Not Updated", null);
        }catch(Exception e){
            resp = CommonService.getResp(1, e.getMessage(), null);
        }
        
        return resp;
    }
}
