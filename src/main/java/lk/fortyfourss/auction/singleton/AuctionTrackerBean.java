package lk.fortyfourss.auction.singleton;

import jakarta.ejb.Singleton;
import jakarta.ejb.Lock;
import jakarta.ejb.LockType;
import lk.fortyfourss.auction.model.Bid;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Singleton
public class AuctionTrackerBean {

    private final List<Bid> bids = new ArrayList<>();

    @Lock(LockType.WRITE)
    public void recordBid(Bid bid) {
        bids.add(bid);
        System.out.println("Bid recorded: " + bid.getAmount() + " by " + bid.getUserId());
    }

    @Lock(LockType.READ)
    public List<Bid> getAllBids() {
        return Collections.unmodifiableList(bids);
    }

    @Lock(LockType.READ)
    public Bid getHighestBid(Long productId) {
        return bids.stream()
                .filter(b -> b.getProductId().equals(productId))
                .max((b1, b2) -> Double.compare(b1.getAmount(), b2.getAmount()))
                .orElse(null);
    }

}