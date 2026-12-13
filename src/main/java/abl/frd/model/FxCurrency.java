package abl.frd.model;
import javax.persistence.*;
@Entity
@Table(name="fx_currency")
public class FxCurrency {
    @Id
    @Column(name = "id")
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private int  id;
    @Column(name="code", nullable = false, unique = true)
    private int code;
    @Column(name="name", nullable = false, length = 16)
    private String name;
    @Column(name = "published", columnDefinition = "TINYINT(1) DEFAULT 0")
    private int published;

    public int getId() {
        return this.id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getCode() {
        return this.code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

}
