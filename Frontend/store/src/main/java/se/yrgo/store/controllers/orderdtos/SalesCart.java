package se.yrgo.store.controllers.orderdtos;

import org.springframework.stereotype.Component;
import org.springframework.web.context.annotation.SessionScope;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@Component
@SessionScope
public class SalesCart implements Serializable {

    private final List<SalesCartLine> cartLines = new ArrayList<>();

    public void addToCart(Long articleId, String name, int quantity) {
        cartLines.add(new SalesCartLine(articleId, name, quantity));
    }

    public void remove(int index) {
        cartLines.remove(index);
    }

    public void clear() {
        cartLines.clear();
    }

    public List<SalesCartLine> getLines() {
        return cartLines;
    }

    public boolean isEmpty() {
        return cartLines.isEmpty();
    }
}
