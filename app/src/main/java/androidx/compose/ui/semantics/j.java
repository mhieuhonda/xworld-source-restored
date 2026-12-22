package androidx.compose.ui.semantics;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class j {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function0 f10181a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Function0 f10182b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f10183c;

    public j(@NotNull Function0<Float> function0, @NotNull Function0<Float> function02, boolean z10) {
        this.f10181a = function0;
        this.f10182b = function02;
        this.f10183c = z10;
    }

    @NotNull
    public final Function0<Float> getMaxValue() {
        return this.f10182b;
    }

    public final boolean getReverseScrolling() {
        return this.f10183c;
    }

    @NotNull
    public final Function0<Float> getValue() {
        return this.f10181a;
    }

    @NotNull
    public String toString() {
        return "ScrollAxisRange(value=" + ((Number) this.f10181a.invoke()).floatValue() + ", maxValue=" + ((Number) this.f10182b.invoke()).floatValue() + ", reverseScrolling=" + this.f10183c + ')';
    }

    public /* synthetic */ j(Function0 function0, Function0 function02, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(function0, function02, (i10 & 4) != 0 ? false : z10);
    }
}
