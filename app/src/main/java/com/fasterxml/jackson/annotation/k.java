package com.fasterxml.jackson.annotation;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes.dex */
@Retention(RetentionPolicy.RUNTIME)
public @interface k {
    Class generator();

    String property() default "@id";

    Class resolver() default c0.class;

    Class scope() default Object.class;
}
