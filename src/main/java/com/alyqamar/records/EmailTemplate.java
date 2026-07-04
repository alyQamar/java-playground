package com.alyqamar.records;

import java.util.function.UnaryOperator;

public record EmailTemplate(String template) implements UnaryOperator<String> {

    @Override
    public String apply(String s) {
        return template.formatted(s);
    }
}
