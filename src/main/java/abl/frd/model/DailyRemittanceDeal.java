package abl.frd.model;
import java.time.*;
import javax.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

@Entity
@Table(name="daily_remittance_deals", uniqueConstraints = { },
    indexes = { }
)
public class DailyRemittanceDeal {
    @Id
    @Column(name = "id")
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private int  id;
    @Column(name = "nostro_ac", length = 30)
    private String nostroAc;
    @Column(name = "deal_date")
    private LocalDate dealDate;
    @Column(name = "exchange_code", nullable = false, length = 20)
    private String exchangeCode;
    @Column(name = "currency_code", nullable = false, length = 10)
    private String currencyCode;
    @Column(name="offer_rate")
    private Double offerRate;
    @Column(name="asked_rate")
    private Double askedRate;
    @Column(name="agreed_rate")
    private Double agreedRate;
    @Column(name = "status", columnDefinition = "TINYINT(1) DEFAULT 0")
    private int status = 0;
    @Column(name = "fc_amount")
    private Double fcAmount;
    @Column(name = "bdt_amount")
    private Double bdtAmount;
    private int userId;
    @CreationTimestamp
    @Column(name = "created_on", nullable = false, updatable = false, columnDefinition = "DATETIME(6)")
    private LocalDateTime createdOn;
    @UpdateTimestamp 
    @Column(name = "updated_on", nullable = false, columnDefinition = "DATETIME(6)")
    private LocalDateTime updatedOn;


    public int getId() {
        return this.id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public LocalDate getDealDate() {
        return this.dealDate;
    }

    public void setDealDate(LocalDate dealDate) {
        this.dealDate = dealDate;
    }

    public String getExchangeCode() {
        return this.exchangeCode;
    }

    public void setExchangeCode(String exchangeCode) {
        this.exchangeCode = exchangeCode;
    }

    public String getCurrencyCode() {
        return this.currencyCode;
    }

    public void setCurrencyCode(String currencyCode) {
        this.currencyCode = currencyCode;
    }


    public String getNostroAc() {
        return this.nostroAc;
    }

    public void setNostroAc(String nostroAc) {
        this.nostroAc = nostroAc;
    }

    public Double getOfferRate() {
        return this.offerRate;
    }

    public void setOfferRate(Double offerRate) {
        this.offerRate = offerRate;
    }

    public Double getAskedRate() {
        return this.askedRate;
    }

    public void setAskedRate(Double askedRate) {
        this.askedRate = askedRate;
    }

    public Double getAgreedRate() {
        return this.agreedRate;
    }

    public void setAgreedRate(Double agreedRate) {
        this.agreedRate = agreedRate;
    }

    public int getStatus() {
        return this.status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public Double getFcAmount() {
        return this.fcAmount;
    }

    public void setFcAmount(Double fcAmount) {
        this.fcAmount = fcAmount;
    }

    public Double getBdtAmount() {
        return this.bdtAmount;
    }

    public void setBdtAmount(Double bdtAmount) {
        this.bdtAmount = bdtAmount;
    }


    public int getUserId() {
        return this.userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public LocalDateTime getCreatedOn() {
        return this.createdOn;
    }

    public void setCreatedOn(LocalDateTime createdOn) {
        this.createdOn = createdOn;
    }

    public LocalDateTime getUpdatedOn() {
        return this.updatedOn;
    }

    public void setUpdatedOn(LocalDateTime updatedOn) {
        this.updatedOn = updatedOn;
    }




}
