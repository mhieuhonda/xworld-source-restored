package com.reown.sign.engine.model.tvf;

import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"com/reown/sign/engine/model/tvf/XRPLSignTransactionFor$TransactionWrapper", "", "Lcom/reown/sign/engine/model/tvf/XRPLSignTransactionFor$TransactionJson;", "tx_json", "<init>", "(Lcom/reown/sign/engine/model/tvf/XRPLSignTransactionFor$TransactionJson;)V", "a", "Lcom/reown/sign/engine/model/tvf/XRPLSignTransactionFor$TransactionJson;", "getTx_json", "()Lcom/reown/sign/engine/model/tvf/XRPLSignTransactionFor$TransactionJson;", "sign_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class XRPLSignTransactionFor$TransactionWrapper {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public final TransactionJson tx_json;

    public XRPLSignTransactionFor$TransactionWrapper(@NotNull TransactionJson tx_json) {
        Intrinsics.checkNotNullParameter(tx_json, "tx_json");
        this.tx_json = tx_json;
    }

    @NotNull
    public final TransactionJson getTx_json() {
        return this.tx_json;
    }
}
