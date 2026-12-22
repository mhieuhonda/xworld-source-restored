package androidx.compose.foundation.lazy.layout;

import androidx.compose.foundation.lazy.layout.c;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class l {
    public static final int $stable = 0;

    public interface a {
        Function1<Integer, Object> getKey();

        @NotNull
        Function1<Integer, Object> getType();
    }

    public final Object getContentType(int i10) {
        c.a aVar = getIntervals().get(i10);
        return ((a) aVar.getValue()).getType().invoke(Integer.valueOf(i10 - aVar.getStartIndex()));
    }

    @NotNull
    public abstract c getIntervals();

    public final int getItemCount() {
        return getIntervals().getSize();
    }

    @NotNull
    public final Object getKey(int i10) {
        Object objInvoke;
        c.a aVar = getIntervals().get(i10);
        int startIndex = i10 - aVar.getStartIndex();
        Function1<Integer, Object> key = ((a) aVar.getValue()).getKey();
        return (key == null || (objInvoke = key.invoke(Integer.valueOf(startIndex))) == null) ? b0.getDefaultLazyLayoutKey(i10) : objInvoke;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <T> T withInterval(int i10, @NotNull Function2<? super Integer, a, ? extends T> function2) {
        c.a aVar = getIntervals().get(i10);
        return (T) function2.invoke(Integer.valueOf(i10 - aVar.getStartIndex()), aVar.getValue());
    }
}
