package q8;

import com.reown.foundation.common.model.Key;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class b implements Key {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f43420a;

    public /* synthetic */ b(String str) {
        this.f43420a = str;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ b m5993boximpl(String str) {
        return new b(str);
    }

    @NotNull
    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static String m5994constructorimpl(@NotNull String keyAsHex) {
        Intrinsics.checkNotNullParameter(keyAsHex, "keyAsHex");
        return keyAsHex;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m5995equalsimpl(String str, Object obj) {
        return (obj instanceof b) && Intrinsics.areEqual(str, ((b) obj).m6000unboximpl());
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m5996equalsimpl0(String str, String str2) {
        return Intrinsics.areEqual(str, str2);
    }

    @NotNull
    /* JADX INFO: renamed from: getKeyAsBytes-impl, reason: not valid java name */
    public static byte[] m5997getKeyAsBytesimpl(String str) {
        return m5993boximpl(str).getKeyAsBytes();
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m5998hashCodeimpl(String str) {
        return str.hashCode();
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m5999toStringimpl(String str) {
        return "PrivateKey(keyAsHex=" + str + ")";
    }

    public boolean equals(Object obj) {
        return m5995equalsimpl(this.f43420a, obj);
    }

    @Override // com.reown.foundation.common.model.Key
    @NotNull
    public byte[] getKeyAsBytes() {
        return a.a(this);
    }

    @Override // com.reown.foundation.common.model.Key
    @NotNull
    public String getKeyAsHex() {
        return this.f43420a;
    }

    public int hashCode() {
        return m5998hashCodeimpl(this.f43420a);
    }

    public String toString() {
        return m5999toStringimpl(this.f43420a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ String m6000unboximpl() {
        return this.f43420a;
    }
}
