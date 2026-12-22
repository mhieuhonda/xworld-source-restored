package androidx.compose.animation.core;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class m0 {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4449a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4450b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.collection.a0 f4451c;

    public /* synthetic */ m0(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @NotNull
    public final k0 at(Object obj, int i10) {
        k0 k0VarCreateEntityFor$animation_core_release = createEntityFor$animation_core_release(obj);
        this.f4451c.set(i10, k0VarCreateEntityFor$animation_core_release);
        return k0VarCreateEntityFor$animation_core_release;
    }

    @NotNull
    public final k0 atFraction(Object obj, float f10) {
        return at(obj, vb.d.roundToInt(this.f4449a * f10));
    }

    @NotNull
    public abstract k0 createEntityFor$animation_core_release(Object obj);

    public final int getDelayMillis() {
        return this.f4450b;
    }

    public final int getDurationMillis() {
        return this.f4449a;
    }

    @NotNull
    public final androidx.collection.a0 getKeyframes$animation_core_release() {
        return this.f4451c;
    }

    public final void setDelayMillis(int i10) {
        this.f4450b = i10;
    }

    public final void setDurationMillis(int i10) {
        this.f4449a = i10;
    }

    @NotNull
    public final k0 using(@NotNull k0 k0Var, @NotNull z zVar) {
        k0Var.setEasing$animation_core_release(zVar);
        return k0Var;
    }

    public m0() {
        this.f4449a = 300;
        this.f4451c = androidx.collection.m.mutableIntObjectMapOf();
    }
}
