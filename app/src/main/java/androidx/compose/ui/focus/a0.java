package androidx.compose.ui.focus;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.InlineMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class a0 {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f8523a = new LinkedHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.compose.runtime.collection.b f8524b = new androidx.compose.runtime.collection.b(new Function0[16], 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f8525c;

    public static /* synthetic */ Object withExistingTransaction$default(a0 a0Var, Function0 function0, Function0 function02, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            function0 = null;
        }
        if (function0 != null) {
            a0Var.f8524b.add(function0);
        }
        if (a0Var.f8525c) {
            return function02.invoke();
        }
        try {
            a0Var.a();
            return function02.invoke();
        } finally {
            InlineMarker.finallyStart(1);
            a0Var.c();
            InlineMarker.finallyEnd(1);
        }
    }

    public static /* synthetic */ Object withNewTransaction$default(a0 a0Var, Function0 function0, Function0 function02, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            function0 = null;
        }
        try {
            if (a0Var.f8525c) {
                a0Var.b();
            }
            a0Var.a();
            if (function0 != null) {
                a0Var.f8524b.add(function0);
            }
            Object objInvoke = function02.invoke();
            InlineMarker.finallyStart(1);
            a0Var.c();
            InlineMarker.finallyEnd(1);
            return objInvoke;
        } catch (Throwable th2) {
            InlineMarker.finallyStart(1);
            a0Var.c();
            InlineMarker.finallyEnd(1);
            throw th2;
        }
    }

    public final void a() {
        this.f8525c = true;
    }

    public final void b() {
        androidx.compose.runtime.collection.b bVar = this.f8524b;
        int size = bVar.getSize();
        if (size > 0) {
            Object[] content = bVar.getContent();
            int i10 = 0;
            do {
                ((Function0) content[i10]).invoke();
                i10++;
            } while (i10 < size);
        }
        this.f8524b.clear();
        this.f8523a.clear();
        this.f8525c = false;
    }

    public final void c() {
        Iterator it = this.f8523a.keySet().iterator();
        while (it.hasNext()) {
            ((FocusTargetNode) it.next()).commitFocusState$ui_release();
        }
        this.f8523a.clear();
        this.f8525c = false;
    }

    public final FocusStateImpl getUncommittedFocusState(@NotNull FocusTargetNode focusTargetNode) {
        return (FocusStateImpl) this.f8523a.get(focusTargetNode);
    }

    public final void setUncommittedFocusState(@NotNull FocusTargetNode focusTargetNode, FocusStateImpl focusStateImpl) {
        Map map = this.f8523a;
        if (focusStateImpl == null) {
            throw new IllegalStateException("requires a non-null focus state");
        }
        map.put(focusTargetNode, focusStateImpl);
    }

    public final <T> T withExistingTransaction(Function0<Unit> function0, @NotNull Function0<? extends T> function02) {
        if (function0 != null) {
            this.f8524b.add(function0);
        }
        if (this.f8525c) {
            return function02.invoke();
        }
        try {
            a();
            return function02.invoke();
        } finally {
            InlineMarker.finallyStart(1);
            c();
            InlineMarker.finallyEnd(1);
        }
    }

    public final <T> T withNewTransaction(Function0<Unit> function0, @NotNull Function0<? extends T> function02) {
        try {
            if (this.f8525c) {
                b();
            }
            a();
            if (function0 != null) {
                this.f8524b.add(function0);
            }
            T tInvoke = function02.invoke();
            InlineMarker.finallyStart(1);
            c();
            InlineMarker.finallyEnd(1);
            return tInvoke;
        } catch (Throwable th2) {
            InlineMarker.finallyStart(1);
            c();
            InlineMarker.finallyEnd(1);
            throw th2;
        }
    }
}
