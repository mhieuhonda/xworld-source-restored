package androidx.compose.ui.graphics.colorspace;

import com.facebook.internal.AnalyticsEvents;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class m {

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f8702b = m2405constructorimpl(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f8703c = m2405constructorimpl(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f8704d = m2405constructorimpl(2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f8705e = m2405constructorimpl(3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8706a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: getAbsolute-uksYyKA, reason: not valid java name */
        public final int m2411getAbsoluteuksYyKA() {
            return m.f8705e;
        }

        /* JADX INFO: renamed from: getPerceptual-uksYyKA, reason: not valid java name */
        public final int m2412getPerceptualuksYyKA() {
            return m.f8702b;
        }

        /* JADX INFO: renamed from: getRelative-uksYyKA, reason: not valid java name */
        public final int m2413getRelativeuksYyKA() {
            return m.f8703c;
        }

        /* JADX INFO: renamed from: getSaturation-uksYyKA, reason: not valid java name */
        public final int m2414getSaturationuksYyKA() {
            return m.f8704d;
        }

        public a() {
        }
    }

    public /* synthetic */ m(int i10) {
        this.f8706a = i10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ m m2404boximpl(int i10) {
        return new m(i10);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static int m2405constructorimpl(int i10) {
        return i10;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m2406equalsimpl(int i10, Object obj) {
        return (obj instanceof m) && i10 == ((m) obj).m2410unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m2407equalsimpl0(int i10, int i11) {
        return i10 == i11;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m2408hashCodeimpl(int i10) {
        return i10;
    }

    @NotNull
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m2409toStringimpl(int i10) {
        return m2407equalsimpl0(i10, f8702b) ? "Perceptual" : m2407equalsimpl0(i10, f8703c) ? "Relative" : m2407equalsimpl0(i10, f8704d) ? o5.a.TAG_SATURATION : m2407equalsimpl0(i10, f8705e) ? "Absolute" : AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_UNKNOWN;
    }

    public boolean equals(Object obj) {
        return m2406equalsimpl(this.f8706a, obj);
    }

    public int hashCode() {
        return m2408hashCodeimpl(this.f8706a);
    }

    @NotNull
    public String toString() {
        return m2409toStringimpl(this.f8706a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m2410unboximpl() {
        return this.f8706a;
    }
}
