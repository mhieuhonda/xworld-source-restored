package s7;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX WARN: Method from annotation default annotation not found: schemaItemDefinition */
/* JADX WARN: Method from annotation default annotation not found: schemaObjectPropertiesDefinition */
/* JADX WARN: Method from annotation default annotation not found: schemaType */
/* JADX INFO: loaded from: classes4.dex */
@Retention(RetentionPolicy.RUNTIME)
public @interface b {
    public static final String NO_VALUE = "##irrelevant";

    String id() default "";
}
