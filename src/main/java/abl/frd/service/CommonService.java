package abl.frd.service;
import java.time.DateTimeException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;
import java.util.stream.Collectors;

public class CommonService {
    public static Map<String, Object> getResp(int err, String msg, List<Map<String, Object>> data) {
		Map<String, Object> resp = new HashMap<>();
		resp.put("err",err);
		resp.put("msg", msg);
		resp.put("data", data);
		return resp;
	}
    
    public static boolean checkEmptyString(String str){
        if(str == null || str.trim().isEmpty()) return true;
        try{
            //check number
            double number = Double.parseDouble(str);
            return number == 0.0;
        }catch(NumberFormatException e){
            return false;
        }
    }

    public static String convertObjToString(Object obj){
        if(obj == null) return null;
        return String.valueOf(obj);
    }

    public static Integer convertObjToInteger(Object val){
        if (val == null) {
            return null;
        }
        if (val instanceof Number) {
            return ((Number) val).intValue();
        }
        try {
            return Integer.parseInt(String.valueOf(val).trim());
        } catch (NumberFormatException ex) {
            return null;
        }
    }


    public static Double convertStringToDouble(String str){
        Double number;
        try{
            number = Double.parseDouble(str);
        }catch(NumberFormatException e){
            number = 0.0;
        }
        return number;
    }

    public static Integer convertStringToInt(String str){
        if(str == null)    return 0;
        try{
            return Integer.parseInt(str);
        }catch(NumberFormatException e){
            return 0;
        }
    }

    public static String convertDoubleToString(Double number){
        return String.valueOf(number);
    }

    public static List<String> parseExchangeCodes(String exchangeCodes){
        if(exchangeCodes == null || exchangeCodes.trim().isEmpty()){
            return Collections.emptyList();
        }
        return Arrays.stream(exchangeCodes.split(",")).map(String::trim).distinct().collect(Collectors.toList());
    }

    public static Map<String, Object> getStatus(){
        Map<String, Object> resp = new HashMap<>();
        resp.put("0", "Pending");
        resp.put("1", "Approved");
        resp.put("2", "Not Approved");
        return resp;
    }

    public static LocalDateTime getCurrentDateTime(){
        return LocalDateTime.now(ZoneId.of("UTC+6"));
    }

    public static String getCurrentDate(){
        return getCurrentDate("ddMMyyyy");
    }
    public static String getCurrentDate(String format){
        LocalDate currentDate = LocalDate.now(ZoneId.of("UTC+6"));
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(format);
        String formattedDate = currentDate.format(formatter);
        return formattedDate;
    }

    public static String generateClassForText(String text, String cls){
        return "<div class='" + cls +"'>" + text + "</div>";
    }

    public static String convertLocalDateToString(LocalDate date, String format){
        if(date == null)    return "";
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(format);
        String formattedDateTime = date.format(formatter);
        return formattedDateTime;
    }

    public static LocalDateTime convertStringToDate(String date){
        return convertStringToDate(date,"yyyy-MM-dd HH:mm:ss");
    }

    public static LocalDateTime convertStringToDate(String date, String format){
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(format);
        DateTimeFormatter isoFormatter = DateTimeFormatter.ISO_LOCAL_DATE_TIME; // Handles milliseconds too
        try{
            return LocalDateTime.parse(date, formatter);
        }catch(DateTimeParseException e){
            try{
                return LocalDateTime.parse(date, isoFormatter);
            }catch(DateTimeParseException e2){
                e2.printStackTrace();
                return null;
            }
            
        }
        
    }

    public static LocalDate convertStringToLocalDate(String date, String format){
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(format);
        try{
            return LocalDate.parse(date, formatter);
        }catch(DateTimeException e){
            e.printStackTrace();
            return null;
        }
    }

}
