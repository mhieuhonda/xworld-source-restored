package androidx.compose.ui.semantics;

import com.facebook.internal.AnalyticsEvents;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class i {

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f10173b = a(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f10174c = a(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f10175d = a(2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f10176e = a(3);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f10177f = a(4);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f10178g = a(5);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f10179h = a(6);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f10180a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: getButton-o7Vup1c, reason: not valid java name */
        public final int m3251getButtono7Vup1c() {
            return i.f10173b;
        }

        /* JADX INFO: renamed from: getCheckbox-o7Vup1c, reason: not valid java name */
        public final int m3252getCheckboxo7Vup1c() {
            return i.f10174c;
        }

        /* JADX INFO: renamed from: getDropdownList-o7Vup1c, reason: not valid java name */
        public final int m3253getDropdownListo7Vup1c() {
            return i.f10179h;
        }

        /* JADX INFO: renamed from: getImage-o7Vup1c, reason: not valid java name */
        public final int m3254getImageo7Vup1c() {
            return i.f10178g;
        }

        /* JADX INFO: renamed from: getRadioButton-o7Vup1c, reason: not valid java name */
        public final int m3255getRadioButtono7Vup1c() {
            return i.f10176e;
        }

        /* JADX INFO: renamed from: getSwitch-o7Vup1c, reason: not valid java name */
        public final int m3256getSwitcho7Vup1c() {
            return i.f10175d;
        }

        /* JADX INFO: renamed from: getTab-o7Vup1c, reason: not valid java name */
        public final int m3257getTabo7Vup1c() {
            return i.f10177f;
        }

        public a() {
        }
    }

    public /* synthetic */ i(int i10) {
        this.f10180a = i10;
    }

    public static int a(int i10) {
        return i10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ i m3245boximpl(int i10) {
        return new i(i10);
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m3246equalsimpl(int i10, Object obj) {
        return (obj instanceof i) && i10 == ((i) obj).m3250unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m3247equalsimpl0(int i10, int i11) {
        return i10 == i11;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m3248hashCodeimpl(int i10) {
        return i10;
    }

    @NotNull
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m3249toStringimpl(int i10) {
        return m3247equalsimpl0(i10, f10173b) ? "Button" : m3247equalsimpl0(i10, f10174c) ? "Checkbox" : m3247equalsimpl0(i10, f10175d) ? "Switch" : m3247equalsimpl0(i10, f10176e) ? "RadioButton" : m3247equalsimpl0(i10, f10177f) ? "Tab" : m3247equalsimpl0(i10, f10178g) ? "Image" : m3247equalsimpl0(i10, f10179h) ? "DropdownList" : AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_UNKNOWN;
    }

    public boolean equals(Object obj) {
        return m3246equalsimpl(this.f10180a, obj);
    }

    public int hashCode() {
        return m3248hashCodeimpl(this.f10180a);
    }

    @NotNull
    public String toString() {
        return m3249toStringimpl(this.f10180a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m3250unboximpl() {
        return this.f10180a;
    }
}
