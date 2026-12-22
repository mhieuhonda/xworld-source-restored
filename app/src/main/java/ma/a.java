package ma;

import com.tinder.scarlet.utils.e;
import fa.k;
import fa.l;
import java.lang.reflect.Type;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class a implements l.a {
    @Override // fa.l.a
    @NotNull
    public l create(@NotNull Type type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (Intrinsics.areEqual(e.getRawType(type), k.class)) {
            return new b();
        }
        throw new IllegalArgumentException(type + " is not supported.");
    }
}
