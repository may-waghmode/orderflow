package com.mayur.backend;

public class PriceRule implements MatchingRule {

    @Override
    public boolean matches(Order buy, Order sell) {
        return buy.getPrice() >= sell.getPrice();
    }
}