package abl.frd.helper;

public class ExchangeHouse {
    private int id;
    private String exchangeName;
    private String exchangeCode;
    private String exchangeShortName;
    private String nrtaCode;
    private String countryCode;
    private String countryName;
    private String bbExCode;
    private String bbExName;
    private boolean activeStatus;

    public ExchangeHouse() {
    }


    public String getExchangeName() {
        return this.exchangeName;
    }

    public void setExchangeName(String exchangeName) {
        this.exchangeName = exchangeName;
    }

    public String getExchangeCode() {
        return this.exchangeCode;
    }

    public void setExchangeCode(String exchangeCode) {
        this.exchangeCode = exchangeCode;
    }

    public String getExchangeShortName() {
        return this.exchangeShortName;
    }

    public void setExchangeShortName(String exchangeShortName) {
        this.exchangeShortName = exchangeShortName;
    }

    public String getNrtaCode() {
        return this.nrtaCode;
    }

    public void setNrtaCode(String nrtaCode) {
        this.nrtaCode = nrtaCode;
    }

    public String getCountryCode() {
        return this.countryCode;
    }

    public void setCountryCode(String countryCode) {
        this.countryCode = countryCode;
    }

    public String getCountryName() {
        return this.countryName;
    }

    public void setCountryName(String countryName) {
        this.countryName = countryName;
    }

    public String getBbExCode() {
        return this.bbExCode;
    }

    public void setBbExCode(String bbExCode) {
        this.bbExCode = bbExCode;
    }

    public String getBbExName() {
        return this.bbExName;
    }

    public void setBbExName(String bbExName) {
        this.bbExName = bbExName;
    }

    public int getId() {
        return this.id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public boolean isActiveStatus() {
        return this.activeStatus;
    }

    public boolean getActiveStatus() {
        return this.activeStatus;
    }

    public void setActiveStatus(boolean activeStatus) {
        this.activeStatus = activeStatus;
    }
  

    @Override
    public String toString() {
        return "{" +
            " exchangeName='" + getExchangeName() + "'" +
            ", exchangeCode='" + getExchangeCode() + "'" +
            ", exchangeShortName='" + getExchangeShortName() + "'" +
            ", nrtaCode='" + getNrtaCode() + "'" +
            ", countryCode='" + getCountryCode() + "'" +
            ", countryName='" + getCountryName() + "'" +
            ", bbExCode='" + getBbExCode() + "'" +
            ", bbExName='" + getBbExName() + "'" +
            ", activeStatus='" + getActiveStatus() + "'" +
            "}";
    }

}
