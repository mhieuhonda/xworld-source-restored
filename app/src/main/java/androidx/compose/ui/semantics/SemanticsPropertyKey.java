package androidx.compose.ui.semantics;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class SemanticsPropertyKey {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f10150a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Function2 f10151b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f10152c;

    public SemanticsPropertyKey(@NotNull String str, @NotNull Function2<Object, Object, Object> function2) {
        this.f10150a = str;
        this.f10151b = function2;
    }

    @NotNull
    public final Function2<Object, Object, Object> getMergePolicy$ui_release() {
        return this.f10151b;
    }

    @NotNull
    public final String getName() {
        return this.f10150a;
    }

    public final Object getValue(@NotNull s sVar, @NotNull kotlin.reflect.m mVar) {
        return r.a();
    }

    public final boolean isImportantForAccessibility$ui_release() {
        return this.f10152c;
    }

    public final Object merge(Object obj, Object obj2) {
        return this.f10151b.invoke(obj, obj2);
    }

    public final void setValue(@NotNull s sVar, @NotNull kotlin.reflect.m mVar, Object obj) {
        sVar.set(this, obj);
    }

    @NotNull
    public String toString() {
        return "AccessibilityKey: " + this.f10150a;
    }

    public /* synthetic */ SemanticsPropertyKey(String str, Function2 function2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (Function2<Object, Object, Object>) ((i10 & 2) != 0 ? new Function2<Object, Object, Object>() { // from class: androidx.compose.ui.semantics.SemanticsPropertyKey.1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return obj == null ? obj2 : obj;
            }
        } : function2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SemanticsPropertyKey(@NotNull String str, boolean z10) {
        this(str, null, 2, 0 == true ? 1 : 0);
        this.f10152c = z10;
    }

    public SemanticsPropertyKey(@NotNull String str, boolean z10, @NotNull Function2<Object, Object, Object> function2) {
        this(str, function2);
        this.f10152c = z10;
    }
}
