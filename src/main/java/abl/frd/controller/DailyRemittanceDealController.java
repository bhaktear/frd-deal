package abl.frd.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import java.util.*;

import abl.frd.helper.ExchangeHouse;
import abl.frd.helper.MyUserDetails;
import abl.frd.model.FxCurrency;
import abl.frd.repository.FxCurrencyRepository;
import abl.frd.service.CommonService;
import abl.frd.service.DailyRemittanceDealService;
import abl.frd.service.MyUserDetailsService;
import abl.frd.service.SecondaryQueryService;

@RestController
@RequestMapping("/api/deal")
public class DailyRemittanceDealController {
    @Autowired 
    SecondaryQueryService secondaryQueryService;
    @Autowired
    FxCurrencyRepository fxCurrencyRepository;
    @Autowired
    MyUserDetailsService myUserDetailsService;
    @Autowired 
    DailyRemittanceDealService dailyRemittanceDealService;
    @RequestMapping(value="/addUi", method= RequestMethod.GET, produces = "application/json")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> addUi(@AuthenticationPrincipal MyUserDetails userDetails){
        Map<String, Object> resp = new HashMap<>();
        if(userDetails == null){
            resp = CommonService.getResp(2,"Session Expired. Please Login Again", null);
            return ResponseEntity.ok(resp);
        }
        if(!("1").equals(userDetails.getRoleId())){
            resp = CommonService.getResp(1,"You are not allowed to view this page", null);
            return ResponseEntity.ok(resp);
        }
        List<ExchangeHouse> exchangeHouseList = myUserDetailsService.getExchangeListByUserId(userDetails);
        List<FxCurrency> fxCurrencyList = fxCurrencyRepository.findByPublished(1);
        resp = CommonService.getResp(0, "", null);
        Map<String, Object> data = new HashMap<>();
        data.put("exchangeHouse", exchangeHouseList);
        data.put("currency", fxCurrencyList);
        resp.put("data", data);

        return ResponseEntity.ok(resp);
    }

    @RequestMapping(value="/add", method= RequestMethod.POST, produces = "application/json")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> add(@AuthenticationPrincipal MyUserDetails userDetails, @RequestParam Map<String, String> formData){
        Map<String, Object> resp = new HashMap<>();
        if(userDetails == null){
            resp = CommonService.getResp(2,"Session Expired. Please Login Again", null);
            return ResponseEntity.ok(resp);
        }
        int userId = userDetails.getUserId();
        resp = dailyRemittanceDealService.add(userId, formData);
        return ResponseEntity.ok(resp);
    }

    @RequestMapping(value="/getList", method= RequestMethod.GET, produces = "application/json")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> getList(@AuthenticationPrincipal MyUserDetails userDetails, @RequestParam(required = false) Map<String, Object> request){
        Map<String, Object> resp = new HashMap<>();
        if(userDetails == null){
            resp = CommonService.getResp(2,"Session Expired. Please Login Again", null);
            return ResponseEntity.ok(resp);
        }
        String roleId = userDetails.getRoleId();
        int userId = userDetails.getUserId();
        resp = dailyRemittanceDealService.getList(userId, roleId, request);
        return ResponseEntity.ok(resp);
    }

    @RequestMapping(value="/updateStatus", method= RequestMethod.POST, produces = "application/json")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> updateStatus(@AuthenticationPrincipal MyUserDetails userDetails, @RequestBody Map<String, Object> request){
        Map<String, Object> resp = new HashMap<>();
        if(userDetails == null){
            resp = CommonService.getResp(2,"Session Expired. Please Login Again", null);
            return ResponseEntity.ok(resp);
        }
        String roleId = userDetails.getRoleId();
        resp = dailyRemittanceDealService.updateStatus(roleId, request);
        return ResponseEntity.ok(resp);
    }
}
