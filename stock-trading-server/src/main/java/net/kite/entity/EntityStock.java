package net.kite.entity;


import jakarta.persistence.*;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;


@Entity
@Table(name = "stock_tbl")
public class EntityStock {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator = "sequence_stock_name")
    @SequenceGenerator(name = "sequence_stock_name",allocationSize = 51,sequenceName = "sequence_stock_name")
    private Long id;

    @Column(name = "stock_symbol", nullable = false, unique = true)
    private String stockSymbol;

    @Column(nullable = false)
    private BigDecimal price;

    @UpdateTimestamp
    private LocalDateTime lasUpdate;

    public EntityStock() {
    }

    public EntityStock(Long id, String stockSymbol, BigDecimal price, LocalDateTime lasUpdate) {
        this.id = id;
        this.stockSymbol = stockSymbol;
        this.price = price;
        this.lasUpdate = lasUpdate;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDateTime getLasUpdate() {
        return lasUpdate;
    }

    public void setLasUpdate(LocalDateTime lasUpdate) {
        this.lasUpdate = lasUpdate;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public String getStockSymbol() {
        return stockSymbol;
    }

    public void setStockSymbol(String stockSymbol) {
        this.stockSymbol = stockSymbol;
    }
}
