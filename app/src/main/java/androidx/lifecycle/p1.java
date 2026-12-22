package androidx.lifecycle;

import androidx.lifecycle.q1;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import s5.a;

/* JADX INFO: loaded from: classes3.dex */
public final class p1 implements kotlin.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlin.reflect.d f14234a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Function0 f14235b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function0 f14236c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function0 f14237d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public m1 f14238e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public p1(@NotNull kotlin.reflect.d viewModelClass, @NotNull Function0<? extends s1> storeProducer, @NotNull Function0<? extends q1.c> factoryProducer) {
        this(viewModelClass, storeProducer, factoryProducer, null, 8, null);
        Intrinsics.checkNotNullParameter(viewModelClass, "viewModelClass");
        Intrinsics.checkNotNullParameter(storeProducer, "storeProducer");
        Intrinsics.checkNotNullParameter(factoryProducer, "factoryProducer");
    }

    public static final a.b b() {
        return a.b.INSTANCE;
    }

    @Override // kotlin.i
    public boolean isInitialized() {
        return this.f14238e != null;
    }

    public p1(@NotNull kotlin.reflect.d viewModelClass, @NotNull Function0<? extends s1> storeProducer, @NotNull Function0<? extends q1.c> factoryProducer, @NotNull Function0<? extends s5.a> extrasProducer) {
        Intrinsics.checkNotNullParameter(viewModelClass, "viewModelClass");
        Intrinsics.checkNotNullParameter(storeProducer, "storeProducer");
        Intrinsics.checkNotNullParameter(factoryProducer, "factoryProducer");
        Intrinsics.checkNotNullParameter(extrasProducer, "extrasProducer");
        this.f14234a = viewModelClass;
        this.f14235b = storeProducer;
        this.f14236c = factoryProducer;
        this.f14237d = extrasProducer;
    }

    @Override // kotlin.i
    @NotNull
    public m1 getValue() {
        m1 m1Var = this.f14238e;
        if (m1Var != null) {
            return m1Var;
        }
        m1 m1Var2 = q1.Companion.create((s1) this.f14235b.invoke(), (q1.c) this.f14236c.invoke(), (s5.a) this.f14237d.invoke()).get(this.f14234a);
        this.f14238e = m1Var2;
        return m1Var2;
    }

    public /* synthetic */ p1(kotlin.reflect.d dVar, Function0 function0, Function0 function02, Function0 function03, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(dVar, function0, function02, (i10 & 8) != 0 ? new Function0() { // from class: androidx.lifecycle.o1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return p1.b();
            }
        } : function03);
    }
}
