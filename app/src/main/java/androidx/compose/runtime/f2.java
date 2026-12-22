package androidx.compose.runtime;

import kotlin.KotlinNothingValueException;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class f2 {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s f8045a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f8046b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f3 f8047c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final s1 f8048d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function1 f8049e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f8050f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f8051g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f8052h = true;

    public f2(@NotNull s sVar, Object obj, boolean z10, f3 f3Var, s1 s1Var, Function1<? super t, Object> function1, boolean z11) {
        this.f8045a = sVar;
        this.f8046b = z10;
        this.f8047c = f3Var;
        this.f8048d = s1Var;
        this.f8049e = function1;
        this.f8050f = z11;
        this.f8051g = obj;
    }

    public static /* synthetic */ void getEffectiveValue$runtime_release$annotations() {
    }

    public static /* synthetic */ void getValue$annotations() {
    }

    public final boolean getCanOverride() {
        return this.f8052h;
    }

    @NotNull
    public final s getCompositionLocal() {
        return this.f8045a;
    }

    public final Function1<t, Object> getCompute$runtime_release() {
        return this.f8049e;
    }

    public final Object getEffectiveValue$runtime_release() {
        if (this.f8046b) {
            return null;
        }
        s1 s1Var = this.f8048d;
        if (s1Var != null) {
            return s1Var.getValue();
        }
        Object obj = this.f8051g;
        if (obj != null) {
            return obj;
        }
        m.composeRuntimeError("Unexpected form of a provided value");
        throw new KotlinNothingValueException();
    }

    public final f3 getMutationPolicy$runtime_release() {
        return this.f8047c;
    }

    public final s1 getState$runtime_release() {
        return this.f8048d;
    }

    public final Object getValue() {
        return this.f8051g;
    }

    @NotNull
    public final f2 ifNotAlreadyProvided$runtime_release() {
        this.f8052h = false;
        return this;
    }

    public final boolean isDynamic$runtime_release() {
        return this.f8050f;
    }

    public final boolean isStatic$runtime_release() {
        return (this.f8046b || getValue() != null) && !this.f8050f;
    }
}
