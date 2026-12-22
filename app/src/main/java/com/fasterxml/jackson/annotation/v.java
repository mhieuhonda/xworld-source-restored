package com.fasterxml.jackson.annotation;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes.dex */
@Retention(RetentionPolicy.RUNTIME)
public @interface v {

    public @interface a {
        String name() default "";

        String[] names() default {};

        Class value();
    }

    a[] value();
}
