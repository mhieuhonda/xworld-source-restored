package androidx.window.core;

import java.math.BigInteger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.i;
import kotlin.j;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.e0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class Version implements Comparable {

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Version f15636f = new Version(0, 0, 0, "");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Version f15637g = new Version(0, 1, 0, "");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Version f15638h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Version f15639i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f15640a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f15641b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f15642c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f15643d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final i f15644e;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Version getCURRENT() {
            return Version.f15639i;
        }

        @NotNull
        public final Version getUNKNOWN() {
            return Version.f15636f;
        }

        @NotNull
        public final Version getVERSION_0_1() {
            return Version.f15637g;
        }

        @NotNull
        public final Version getVERSION_1_0() {
            return Version.f15638h;
        }

        public final Version parse(String str) {
            if (str == null || e0.isBlank(str)) {
                return null;
            }
            Matcher matcher = Pattern.compile("(\\d+)(?:\\.(\\d+))(?:\\.(\\d+))(?:-(.+))?").matcher(str);
            if (!matcher.matches()) {
                return null;
            }
            String strGroup = matcher.group(1);
            Integer numValueOf = strGroup == null ? null : Integer.valueOf(Integer.parseInt(strGroup));
            if (numValueOf == null) {
                return null;
            }
            int iIntValue = numValueOf.intValue();
            String strGroup2 = matcher.group(2);
            Integer numValueOf2 = strGroup2 == null ? null : Integer.valueOf(Integer.parseInt(strGroup2));
            if (numValueOf2 == null) {
                return null;
            }
            int iIntValue2 = numValueOf2.intValue();
            String strGroup3 = matcher.group(3);
            Integer numValueOf3 = strGroup3 == null ? null : Integer.valueOf(Integer.parseInt(strGroup3));
            if (numValueOf3 == null) {
                return null;
            }
            int iIntValue3 = numValueOf3.intValue();
            String description = matcher.group(4) != null ? matcher.group(4) : "";
            Intrinsics.checkNotNullExpressionValue(description, "description");
            return new Version(iIntValue, iIntValue2, iIntValue3, description, null);
        }

        public a() {
        }
    }

    static {
        Version version = new Version(1, 0, 0, "");
        f15638h = version;
        f15639i = version;
    }

    public /* synthetic */ Version(int i10, int i11, int i12, String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, i11, i12, str);
    }

    public static final Version parse(String str) {
        return Companion.parse(str);
    }

    public final BigInteger a() {
        Object value = this.f15644e.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-bigInteger>(...)");
        return (BigInteger) value;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Version)) {
            return false;
        }
        Version version = (Version) obj;
        return this.f15640a == version.f15640a && this.f15641b == version.f15641b && this.f15642c == version.f15642c;
    }

    @NotNull
    public final String getDescription() {
        return this.f15643d;
    }

    public final int getMajor() {
        return this.f15640a;
    }

    public final int getMinor() {
        return this.f15641b;
    }

    public final int getPatch() {
        return this.f15642c;
    }

    public int hashCode() {
        return ((((527 + this.f15640a) * 31) + this.f15641b) * 31) + this.f15642c;
    }

    @NotNull
    public String toString() {
        return this.f15640a + he.e.EXTENSION_SEPARATOR + this.f15641b + he.e.EXTENSION_SEPARATOR + this.f15642c + (!e0.isBlank(this.f15643d) ? Intrinsics.stringPlus("-", this.f15643d) : "");
    }

    public Version(int i10, int i11, int i12, String str) {
        this.f15640a = i10;
        this.f15641b = i11;
        this.f15642c = i12;
        this.f15643d = str;
        this.f15644e = j.lazy(new Function0<BigInteger>() { // from class: androidx.window.core.Version$bigInteger$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final BigInteger invoke() {
                return BigInteger.valueOf(this.this$0.getMajor()).shiftLeft(32).or(BigInteger.valueOf(this.this$0.getMinor())).shiftLeft(32).or(BigInteger.valueOf(this.this$0.getPatch()));
            }
        });
    }

    @Override // java.lang.Comparable
    public int compareTo(@NotNull Version other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return a().compareTo(other.a());
    }
}
