package androidx.compose.ui.text.font;

import androidx.compose.runtime.r3;
import androidx.compose.ui.text.font.u0;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class TypefaceRequestCache {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.ui.text.platform.r f10402a = androidx.compose.ui.text.platform.q.createSynchronizedObject();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final m4.b f10403b = new m4.b(16);

    public final u0 get$ui_text_release(@NotNull t0 t0Var) {
        u0 u0Var;
        synchronized (this.f10402a) {
            u0Var = (u0) this.f10403b.get(t0Var);
        }
        return u0Var;
    }

    @NotNull
    public final androidx.compose.ui.text.platform.r getLock$ui_text_release() {
        return this.f10402a;
    }

    public final int getSize$ui_text_release() {
        int size;
        synchronized (this.f10402a) {
            size = this.f10403b.size();
        }
        return size;
    }

    public final void preWarmCache(@NotNull List<t0> list, @NotNull Function1<? super t0, ? extends u0> function1) {
        u0 u0Var;
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            t0 t0Var = list.get(i10);
            synchronized (this.f10402a) {
                u0Var = (u0) this.f10403b.get(t0Var);
            }
            if (u0Var == null) {
                try {
                    u0 u0VarInvoke = function1.invoke(t0Var);
                    if (u0VarInvoke instanceof u0.a) {
                        continue;
                    }
                } catch (Exception e10) {
                    throw new IllegalStateException("Could not load font", e10);
                }
            }
        }
    }

    @NotNull
    public final r3 runCached(@NotNull final t0 t0Var, @NotNull Function1<? super Function1<? super u0, Unit>, ? extends u0> function1) {
        synchronized (this.f10402a) {
            u0 u0Var = (u0) this.f10403b.get(t0Var);
            if (u0Var != null) {
                if (u0Var.getCacheable()) {
                    return u0Var;
                }
            }
            try {
                u0 u0VarInvoke = function1.invoke(new Function1<u0, Unit>() { // from class: androidx.compose.ui.text.font.TypefaceRequestCache$runCached$currentTypefaceResult$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(u0 u0Var2) {
                        invoke2(u0Var2);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull u0 u0Var2) {
                        androidx.compose.ui.text.platform.r lock$ui_text_release = this.this$0.getLock$ui_text_release();
                        TypefaceRequestCache typefaceRequestCache = this.this$0;
                        t0 t0Var2 = t0Var;
                        synchronized (lock$ui_text_release) {
                            try {
                                if (u0Var2.getCacheable()) {
                                    typefaceRequestCache.f10403b.put(t0Var2, u0Var2);
                                } else {
                                    typefaceRequestCache.f10403b.remove(t0Var2);
                                }
                                Unit unit = Unit.INSTANCE;
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    }
                });
                synchronized (this.f10402a) {
                    try {
                        if (this.f10403b.get(t0Var) == null && u0VarInvoke.getCacheable()) {
                            this.f10403b.put(t0Var, u0VarInvoke);
                        }
                        Unit unit = Unit.INSTANCE;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return u0VarInvoke;
            } catch (Exception e10) {
                throw new IllegalStateException("Could not load font", e10);
            }
        }
    }
}
