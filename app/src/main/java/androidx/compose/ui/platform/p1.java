package androidx.compose.ui.platform;

import androidx.compose.runtime.saveable.b;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class p1 implements androidx.compose.runtime.saveable.b {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function0 f10068a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.runtime.saveable.b f10069b;

    public p1(@NotNull androidx.compose.runtime.saveable.b bVar, @NotNull Function0<Unit> function0) {
        this.f10068a = function0;
        this.f10069b = bVar;
    }

    @Override // androidx.compose.runtime.saveable.b
    public boolean canBeSaved(@NotNull Object obj) {
        return this.f10069b.canBeSaved(obj);
    }

    @Override // androidx.compose.runtime.saveable.b
    public Object consumeRestored(@NotNull String str) {
        return this.f10069b.consumeRestored(str);
    }

    public final void dispose() {
        this.f10068a.invoke();
    }

    @Override // androidx.compose.runtime.saveable.b
    @NotNull
    public Map<String, List<Object>> performSave() {
        return this.f10069b.performSave();
    }

    @Override // androidx.compose.runtime.saveable.b
    @NotNull
    public b.a registerProvider(@NotNull String str, @NotNull Function0<? extends Object> function0) {
        return this.f10069b.registerProvider(str, function0);
    }
}
