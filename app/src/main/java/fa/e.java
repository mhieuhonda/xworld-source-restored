package fa;

import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public interface e {

    public interface a {
        @NotNull
        e create(@NotNull Type type, @NotNull Annotation[] annotationArr);
    }

    Object fromMessage(@NotNull d dVar);

    @NotNull
    d toMessage(Object obj);
}
