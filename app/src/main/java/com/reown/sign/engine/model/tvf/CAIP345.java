package com.reown.sign.engine.model.tvf;

import com.squareup.moshi.JsonClass;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ.\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\tR\u001f\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/reown/sign/engine/model/tvf/CAIP345;", "", "", "caip2", "", "transactionHashes", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/util/List;)Lcom/reown/sign/engine/model/tvf/CAIP345;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getCaip2", "b", "Ljava/util/List;", "getTransactionHashes", "sign_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CAIP345 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    public final String caip2;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    public final List transactionHashes;

    public CAIP345(String str, List<String> list) {
        this.caip2 = str;
        this.transactionHashes = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CAIP345 copy$default(CAIP345 caip345, String str, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = caip345.caip2;
        }
        if ((i10 & 2) != 0) {
            list = caip345.transactionHashes;
        }
        return caip345.copy(str, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCaip2() {
        return this.caip2;
    }

    public final List<String> component2() {
        return this.transactionHashes;
    }

    @NotNull
    public final CAIP345 copy(String caip2, List<String> transactionHashes) {
        return new CAIP345(caip2, transactionHashes);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CAIP345)) {
            return false;
        }
        CAIP345 caip345 = (CAIP345) other;
        return Intrinsics.areEqual(this.caip2, caip345.caip2) && Intrinsics.areEqual(this.transactionHashes, caip345.transactionHashes);
    }

    public final String getCaip2() {
        return this.caip2;
    }

    public final List<String> getTransactionHashes() {
        return this.transactionHashes;
    }

    public int hashCode() {
        String str = this.caip2;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List list = this.transactionHashes;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CAIP345(caip2=" + this.caip2 + ", transactionHashes=" + this.transactionHashes + ")";
    }
}
