package r7;

import com.fasterxml.jackson.databind.PropertyNamingStrategy;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes4.dex */
@Retention(RetentionPolicy.RUNTIME)
public @interface d {
    Class value() default PropertyNamingStrategy.class;
}
