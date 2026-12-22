package com.reown.android.internal.common.model;

import com.reown.foundation.common.model.Key;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import q8.a;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\b\u0087@\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0088\u0001\u0002¨\u0006\u0014"}, d2 = {"Lcom/reown/android/internal/common/model/SymmetricKey;", "Lcom/reown/foundation/common/model/Key;", "keyAsHex", "", "constructor-impl", "(Ljava/lang/String;)Ljava/lang/String;", "getKeyAsHex", "()Ljava/lang/String;", "equals", "", "other", "", "equals-impl", "(Ljava/lang/String;Ljava/lang/Object;)Z", "hashCode", "", "hashCode-impl", "(Ljava/lang/String;)I", "toString", "toString-impl", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SymmetricKey implements Key {

    @NotNull
    private final String keyAsHex;

    private /* synthetic */ SymmetricKey(String str) {
        this.keyAsHex = str;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ SymmetricKey m4280boximpl(String str) {
        return new SymmetricKey(str);
    }

    @NotNull
    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static String m4281constructorimpl(@NotNull String keyAsHex) {
        Intrinsics.checkNotNullParameter(keyAsHex, "keyAsHex");
        return keyAsHex;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m4282equalsimpl(String str, Object obj) {
        return (obj instanceof SymmetricKey) && Intrinsics.areEqual(str, ((SymmetricKey) obj).m4287unboximpl());
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m4283equalsimpl0(String str, String str2) {
        return Intrinsics.areEqual(str, str2);
    }

    @NotNull
    /* JADX INFO: renamed from: getKeyAsBytes-impl, reason: not valid java name */
    public static byte[] m4284getKeyAsBytesimpl(String str) {
        return m4280boximpl(str).getKeyAsBytes();
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m4285hashCodeimpl(String str) {
        return str.hashCode();
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m4286toStringimpl(String str) {
        return "SymmetricKey(keyAsHex=" + str + ")";
    }

    public boolean equals(Object obj) {
        return m4282equalsimpl(this.keyAsHex, obj);
    }

    @Override // com.reown.foundation.common.model.Key
    @NotNull
    public byte[] getKeyAsBytes() {
        return a.a(this);
    }

    @Override // com.reown.foundation.common.model.Key
    @NotNull
    public String getKeyAsHex() {
        return this.keyAsHex;
    }

    public int hashCode() {
        return m4285hashCodeimpl(this.keyAsHex);
    }

    public String toString() {
        return m4286toStringimpl(this.keyAsHex);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ String m4287unboximpl() {
        return this.keyAsHex;
    }
}
