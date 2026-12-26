package com.mayur.backend;

public interface MatchingRule {
    boolean matches(Order buy, Order sell);
}