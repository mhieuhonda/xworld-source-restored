package ek;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f24533a;

    public /* synthetic */ a(String str) {
        this.f24533a = str;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ a m4833boximpl(String str) {
        return new a(str);
    }

    @NotNull
    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static String m4834constructorimpl(@NotNull String string) {
        Intrinsics.checkNotNullParameter(string, "string");
        return string;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m4835equalsimpl(String str, Object obj) {
        return (obj instanceof a) && Intrinsics.areEqual(str, ((a) obj).m4839unboximpl());
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m4836equalsimpl0(String str, String str2) {
        return Intrinsics.areEqual(str, str2);
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m4837hashCodeimpl(String str) {
        return str.hashCode();
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m4838toStringimpl(String str) {
        return "HexString(string=" + str + ')';
    }

    public boolean equals(Object obj) {
        return m4835equalsimpl(m4839unboximpl(), obj);
    }

    @NotNull
    public final String getString() {
        return m4839unboximpl();
    }

    public int hashCode() {
        return m4837hashCodeimpl(m4839unboximpl());
    }

    public String toString() {
        return m4838toStringimpl(m4839unboximpl());
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ String m4839unboximpl() {
        return this.f24533a;
    }
}
