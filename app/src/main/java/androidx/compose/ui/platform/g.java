package androidx.compose.ui.platform;

import java.text.BreakIterator;
import java.util.Locale;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class g extends androidx.compose.ui.platform.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static g f9992c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public BreakIterator f9993b;

    @NotNull
    public static final a Companion = new a(null);
    public static final int $stable = 8;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final g getInstance(@NotNull Locale locale) {
            if (g.f9992c == null) {
                g.f9992c = new g(locale, null);
            }
            g gVar = g.f9992c;
            Intrinsics.checkNotNull(gVar, "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.WordTextSegmentIterator");
            return gVar;
        }

        public a() {
        }
    }

    public /* synthetic */ g(Locale locale, DefaultConstructorMarker defaultConstructorMarker) {
        this(locale);
    }

    private final boolean a(int i10) {
        if (i10 <= 0 || !b(i10 - 1)) {
            return false;
        }
        return i10 == getText().length() || !b(i10);
    }

    private final boolean c(int i10) {
        if (b(i10)) {
            return i10 == 0 || !b(i10 - 1);
        }
        return false;
    }

    private final void d(Locale locale) {
        this.f9993b = BreakIterator.getWordInstance(locale);
    }

    public final boolean b(int i10) {
        if (i10 < 0 || i10 >= getText().length()) {
            return false;
        }
        return Character.isLetterOrDigit(getText().codePointAt(i10));
    }

    @Override // androidx.compose.ui.platform.a, androidx.compose.ui.platform.f
    public int[] following(int i10) {
        if (getText().length() <= 0 || i10 >= getText().length()) {
            return null;
        }
        if (i10 < 0) {
            i10 = 0;
        }
        while (!b(i10) && !c(i10)) {
            BreakIterator breakIterator = this.f9993b;
            if (breakIterator == null) {
                Intrinsics.throwUninitializedPropertyAccessException("impl");
                breakIterator = null;
            }
            i10 = breakIterator.following(i10);
            if (i10 == -1) {
                return null;
            }
        }
        BreakIterator breakIterator2 = this.f9993b;
        if (breakIterator2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("impl");
            breakIterator2 = null;
        }
        int iFollowing = breakIterator2.following(i10);
        if (iFollowing == -1 || !a(iFollowing)) {
            return null;
        }
        return getRange(i10, iFollowing);
    }

    @Override // androidx.compose.ui.platform.a
    public void initialize(@NotNull String str) {
        super.initialize(str);
        BreakIterator breakIterator = this.f9993b;
        if (breakIterator == null) {
            Intrinsics.throwUninitializedPropertyAccessException("impl");
            breakIterator = null;
        }
        breakIterator.setText(str);
    }

    @Override // androidx.compose.ui.platform.a, androidx.compose.ui.platform.f
    public int[] preceding(int i10) {
        int length = getText().length();
        if (length <= 0 || i10 <= 0) {
            return null;
        }
        if (i10 > length) {
            i10 = length;
        }
        while (i10 > 0 && !b(i10 - 1) && !a(i10)) {
            BreakIterator breakIterator = this.f9993b;
            if (breakIterator == null) {
                Intrinsics.throwUninitializedPropertyAccessException("impl");
                breakIterator = null;
            }
            i10 = breakIterator.preceding(i10);
            if (i10 == -1) {
                return null;
            }
        }
        BreakIterator breakIterator2 = this.f9993b;
        if (breakIterator2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("impl");
            breakIterator2 = null;
        }
        int iPreceding = breakIterator2.preceding(i10);
        if (iPreceding == -1 || !c(iPreceding)) {
            return null;
        }
        return getRange(iPreceding, i10);
    }

    public g(Locale locale) {
        d(locale);
    }
}
