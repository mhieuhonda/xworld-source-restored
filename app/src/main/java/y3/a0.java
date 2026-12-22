package y3;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class a0 {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f47830a = new LinkedHashMap();

    @NotNull
    public final Map<Integer, z> getChildren() {
        return this.f47830a;
    }

    public final Unit performAutofill(int i10, @NotNull String str) {
        Function1<String, Unit> onFill;
        z zVar = (z) this.f47830a.get(Integer.valueOf(i10));
        if (zVar == null || (onFill = zVar.getOnFill()) == null) {
            return null;
        }
        onFill.invoke(str);
        return Unit.INSTANCE;
    }

    public final void plusAssign(@NotNull z zVar) {
        this.f47830a.put(Integer.valueOf(zVar.getId()), zVar);
    }
}
