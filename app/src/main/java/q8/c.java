package q8;

import com.reown.foundation.common.model.Key;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class c implements Key {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f43421a;

    public /* synthetic */ c(String str) {
        this.f43421a = str;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ c m6001boximpl(String str) {
        return new c(str);
    }

    @NotNull
    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static String m6002constructorimpl(@NotNull String keyAsHex) {
        Intrinsics.checkNotNullParameter(keyAsHex, "keyAsHex");
        return keyAsHex;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m6003equalsimpl(String str, Object obj) {
        return (obj instanceof c) && Intrinsics.areEqual(str, ((c) obj).m6008unboximpl());
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m6004equalsimpl0(String str, String str2) {
        return Intrinsics.areEqual(str, str2);
    }

    @NotNull
    /* JADX INFO: renamed from: getKeyAsBytes-impl, reason: not valid java name */
    public static byte[] m6005getKeyAsBytesimpl(String str) {
        return m6001boximpl(str).getKeyAsBytes();
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m6006hashCodeimpl(String str) {
        return str.hashCode();
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m6007toStringimpl(String str) {
        return "PublicKey(keyAsHex=" + str + ")";
    }

    public boolean equals(Object obj) {
        return m6003equalsimpl(this.f43421a, obj);
    }

    @Override // com.reown.foundation.common.model.Key
    @NotNull
    public byte[] getKeyAsBytes() {
        return a.a(this);
    }

    @Override // com.reown.foundation.common.model.Key
    @NotNull
    public String getKeyAsHex() {
        return this.f43421a;
    }

    public int hashCode() {
        return m6006hashCodeimpl(this.f43421a);
    }

    public String toString() {
        return m6007toStringimpl(this.f43421a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ String m6008unboximpl() {
        return this.f43421a;
    }
}
