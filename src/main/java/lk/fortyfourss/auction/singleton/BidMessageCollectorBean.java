package lk.fortyfourss.auction.singleton;

import jakarta.ejb.Singleton;
import jakarta.ejb.Lock;
import jakarta.ejb.LockType;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Singleton
public class BidMessageCollectorBean {
    private final List<String> messages = new ArrayList<>();

    @Lock(LockType.WRITE)
    public void addMessage(String msg) {
        messages.add(0, msg);
    }

    @Lock(LockType.READ)
    public List<String> getMessages() {
        return Collections.unmodifiableList(messages);
    }
}
