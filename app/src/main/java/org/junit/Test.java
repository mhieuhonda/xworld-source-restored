package org.junit;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes7.dex */
@Retention(RetentionPolicy.RUNTIME)
public @interface Test {

    public static class None extends Throwable {
        private static final long serialVersionUID = 1;

        private None() {
        }
    }

    Class expected() default None.class;

    long timeout() default 0;
}
