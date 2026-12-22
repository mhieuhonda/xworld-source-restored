package androidx.compose.ui.text.style;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    @NotNull
    public static final C0159a Companion = new C0159a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f10667b = m3601constructorimpl(0.5f);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final float f10668c = m3601constructorimpl(-0.5f);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final float f10669d = m3601constructorimpl(0.0f);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f10670a;

    /* JADX INFO: renamed from: androidx.compose.ui.text.style.a$a, reason: collision with other inner class name */
    public static final class C0159a {
        public /* synthetic */ C0159a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: getNone-y9eOQZs$annotations, reason: not valid java name */
        public static /* synthetic */ void m3607getNoney9eOQZs$annotations() {
        }

        /* JADX INFO: renamed from: getSubscript-y9eOQZs$annotations, reason: not valid java name */
        public static /* synthetic */ void m3608getSubscripty9eOQZs$annotations() {
        }

        /* JADX INFO: renamed from: getSuperscript-y9eOQZs$annotations, reason: not valid java name */
        public static /* synthetic */ void m3609getSuperscripty9eOQZs$annotations() {
        }

        /* JADX INFO: renamed from: getNone-y9eOQZs, reason: not valid java name */
        public final float m3610getNoney9eOQZs() {
            return a.f10669d;
        }

        /* JADX INFO: renamed from: getSubscript-y9eOQZs, reason: not valid java name */
        public final float m3611getSubscripty9eOQZs() {
            return a.f10668c;
        }

        /* JADX INFO: renamed from: getSuperscript-y9eOQZs, reason: not valid java name */
        public final float m3612getSuperscripty9eOQZs() {
            return a.f10667b;
        }

        public C0159a() {
        }
    }

    public /* synthetic */ a(float f10) {
        this.f10670a = f10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ a m3600boximpl(float f10) {
        return new a(f10);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static float m3601constructorimpl(float f10) {
        return f10;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m3602equalsimpl(float f10, Object obj) {
        return (obj instanceof a) && Float.compare(f10, ((a) obj).m3606unboximpl()) == 0;
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m3603equalsimpl0(float f10, float f11) {
        return Float.compare(f10, f11) == 0;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m3604hashCodeimpl(float f10) {
        return Float.floatToIntBits(f10);
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m3605toStringimpl(float f10) {
        return "BaselineShift(multiplier=" + f10 + ')';
    }

    public boolean equals(Object obj) {
        return m3602equalsimpl(this.f10670a, obj);
    }

    public final float getMultiplier() {
        return this.f10670a;
    }

    public int hashCode() {
        return m3604hashCodeimpl(this.f10670a);
    }

    public String toString() {
        return m3605toStringimpl(this.f10670a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ float m3606unboximpl() {
        return this.f10670a;
    }
}
