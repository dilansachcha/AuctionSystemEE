package lk.fortyfourss.auction.model;

import jakarta.persistence.*;

import java.sql.Timestamp;

import jakarta.persistence.Transient;

@Entity
@Table(name = "products")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String category;
    private String name;

    @Column(name = "starting_price")
    private double startingPrice;

    @Column(name = "status")
    private String status;

    @Column(name = "bid_end_time")
    private Timestamp bidEndTime;

    @Column(name = "image_url")
    private String imageUrl;

    @Transient
    private boolean hasBid;

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public double getStartingPrice() { return startingPrice; }
    public void setStartingPrice(double startingPrice) { this.startingPrice = startingPrice; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public Timestamp getBidEndTime() { return bidEndTime; }
    public void setBidEndTime(Timestamp bidEndTime) { this.bidEndTime = bidEndTime; }

    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }

    public boolean isHasBid() {
        return hasBid;
    }

    public void setHasBid(boolean hasBid) {
        this.hasBid = hasBid;
    }
}
