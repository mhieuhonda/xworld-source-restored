package androidx.compose.ui.platform;

import androidx.compose.ui.text.style.ResolvedTextDirection;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class c extends androidx.compose.ui.platform.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static c f9953c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public androidx.compose.ui.text.b0 f9956b;

    @NotNull
    public static final a Companion = new a(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ResolvedTextDirection f9954d = ResolvedTextDirection.Rtl;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ResolvedTextDirection f9955e = ResolvedTextDirection.Ltr;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final c getInstance() {
            if (c.f9953c == null) {
                c.f9953c = new c(null);
            }
            c cVar = c.f9953c;
            Intrinsics.checkNotNull(cVar, "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.LineTextSegmentIterator");
            return cVar;
        }

        public a() {
        }
    }

    public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final int a(int i10, ResolvedTextDirection resolvedTextDirection) {
        androidx.compose.ui.text.b0 b0Var = this.f9956b;
        androidx.compose.ui.text.b0 b0Var2 = null;
        if (b0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutResult");
            b0Var = null;
        }
        int lineStart = b0Var.getLineStart(i10);
        androidx.compose.ui.text.b0 b0Var3 = this.f9956b;
        if (b0Var3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutResult");
            b0Var3 = null;
        }
        if (resolvedTextDirection != b0Var3.getParagraphDirection(lineStart)) {
            androidx.compose.ui.text.b0 b0Var4 = this.f9956b;
            if (b0Var4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layoutResult");
            } else {
                b0Var2 = b0Var4;
            }
            return b0Var2.getLineStart(i10);
        }
        androidx.compose.ui.text.b0 b0Var5 = this.f9956b;
        if (b0Var5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutResult");
            b0Var5 = null;
        }
        return androidx.compose.ui.text.b0.getLineEnd$default(b0Var5, i10, false, 2, null) - 1;
    }

    @Override // androidx.compose.ui.platform.a, androidx.compose.ui.platform.f
    public int[] following(int i10) {
        int lineForOffset;
        if (getText().length() <= 0 || i10 >= getText().length()) {
            return null;
        }
        if (i10 < 0) {
            androidx.compose.ui.text.b0 b0Var = this.f9956b;
            if (b0Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layoutResult");
                b0Var = null;
            }
            lineForOffset = b0Var.getLineForOffset(0);
        } else {
            androidx.compose.ui.text.b0 b0Var2 = this.f9956b;
            if (b0Var2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layoutResult");
                b0Var2 = null;
            }
            int lineForOffset2 = b0Var2.getLineForOffset(i10);
            lineForOffset = a(lineForOffset2, f9954d) == i10 ? lineForOffset2 : lineForOffset2 + 1;
        }
        androidx.compose.ui.text.b0 b0Var3 = this.f9956b;
        if (b0Var3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutResult");
            b0Var3 = null;
        }
        if (lineForOffset >= b0Var3.getLineCount()) {
            return null;
        }
        return getRange(a(lineForOffset, f9954d), a(lineForOffset, f9955e) + 1);
    }

    public final void initialize(@NotNull String str, @NotNull androidx.compose.ui.text.b0 b0Var) {
        setText(str);
        this.f9956b = b0Var;
    }

    @Override // androidx.compose.ui.platform.a, androidx.compose.ui.platform.f
    public int[] preceding(int i10) {
        int lineForOffset;
        if (getText().length() <= 0 || i10 <= 0) {
            return null;
        }
        if (i10 > getText().length()) {
            androidx.compose.ui.text.b0 b0Var = this.f9956b;
            if (b0Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layoutResult");
                b0Var = null;
            }
            lineForOffset = b0Var.getLineForOffset(getText().length());
        } else {
            androidx.compose.ui.text.b0 b0Var2 = this.f9956b;
            if (b0Var2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layoutResult");
                b0Var2 = null;
            }
            int lineForOffset2 = b0Var2.getLineForOffset(i10);
            lineForOffset = a(lineForOffset2, f9955e) + 1 == i10 ? lineForOffset2 : lineForOffset2 - 1;
        }
        if (lineForOffset < 0) {
            return null;
        }
        return getRange(a(lineForOffset, f9954d), a(lineForOffset, f9955e) + 1);
    }

    public c() {
    }
}
