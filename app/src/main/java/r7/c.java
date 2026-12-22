package r7;

import com.fasterxml.jackson.databind.d;
import com.fasterxml.jackson.databind.h;
import com.fasterxml.jackson.databind.util.i;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes4.dex */
@Retention(RetentionPolicy.RUNTIME)
public @interface c {
    Class as() default Void.class;

    Class builder() default Void.class;

    Class contentAs() default Void.class;

    Class contentConverter() default i.a.class;

    Class contentUsing() default d.a.class;

    Class converter() default i.a.class;

    Class keyAs() default Void.class;

    Class keyUsing() default h.a.class;

    Class using() default d.a.class;
}
