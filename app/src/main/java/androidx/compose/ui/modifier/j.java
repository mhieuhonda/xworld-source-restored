package androidx.compose.ui.modifier;

import java.util.ArrayList;
import java.util.Arrays;
import kotlin.Pair;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class j {
    @NotNull
    public static final g modifierLocalMapOf() {
        return b.INSTANCE;
    }

    @NotNull
    public static final <T> g modifierLocalMapOf(@NotNull c cVar) {
        return new p(cVar);
    }

    @NotNull
    public static final <T> g modifierLocalMapOf(@NotNull Pair<? extends c, ? extends T> pair) {
        p pVar = new p(pair.getFirst());
        pVar.mo3047set$ui_release(pair.getFirst(), pair.getSecond());
        return pVar;
    }

    @NotNull
    public static final g modifierLocalMapOf(@NotNull Pair<? extends c, ? extends Object>... pairArr) {
        return new n((Pair[]) Arrays.copyOf(pairArr, pairArr.length));
    }

    @NotNull
    public static final g modifierLocalMapOf(@NotNull c... cVarArr) {
        ArrayList arrayList = new ArrayList(cVarArr.length);
        for (c cVar : cVarArr) {
            arrayList.add(kotlin.m.to(cVar, null));
        }
        Pair[] pairArr = (Pair[]) arrayList.toArray(new Pair[0]);
        return new n((Pair[]) Arrays.copyOf(pairArr, pairArr.length));
    }
}
