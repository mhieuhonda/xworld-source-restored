package com.reown.sign.engine.model.tvf;

import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007¨\u0006\u0017"}, d2 = {"Lcom/reown/sign/engine/model/tvf/WalletCapabilities;", "", "Lcom/reown/sign/engine/model/tvf/CAIP345;", "caip345", "<init>", "(Lcom/reown/sign/engine/model/tvf/CAIP345;)V", "component1", "()Lcom/reown/sign/engine/model/tvf/CAIP345;", "copy", "(Lcom/reown/sign/engine/model/tvf/CAIP345;)Lcom/reown/sign/engine/model/tvf/WalletCapabilities;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/reown/sign/engine/model/tvf/CAIP345;", "getCaip345", "sign_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class WalletCapabilities {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    public final CAIP345 caip345;

    public WalletCapabilities(CAIP345 caip345) {
        this.caip345 = caip345;
    }

    public static /* synthetic */ WalletCapabilities copy$default(WalletCapabilities walletCapabilities, CAIP345 caip345, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            caip345 = walletCapabilities.caip345;
        }
        return walletCapabilities.copy(caip345);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CAIP345 getCaip345() {
        return this.caip345;
    }

    @NotNull
    public final WalletCapabilities copy(CAIP345 caip345) {
        return new WalletCapabilities(caip345);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof WalletCapabilities) && Intrinsics.areEqual(this.caip345, ((WalletCapabilities) other).caip345);
    }

    public final CAIP345 getCaip345() {
        return this.caip345;
    }

    public int hashCode() {
        CAIP345 caip345 = this.caip345;
        if (caip345 == null) {
            return 0;
        }
        return caip345.hashCode();
    }

    @NotNull
    public String toString() {
        return "WalletCapabilities(caip345=" + this.caip345 + ")";
    }
}
