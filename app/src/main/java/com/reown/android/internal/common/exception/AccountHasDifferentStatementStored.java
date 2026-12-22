package com.reown.android.internal.common.exception;

import com.reown.android.internal.common.model.AccountId;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/reown/android/internal/common/exception/AccountHasDifferentStatementStored;", "Lcom/reown/android/internal/common/exception/WalletConnectException;", "accountId", "Lcom/reown/android/internal/common/model/AccountId;", "<init>", "(Ljava/lang/String;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AccountHasDifferentStatementStored extends WalletConnectException {
    public /* synthetic */ AccountHasDifferentStatementStored(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private AccountHasDifferentStatementStored(String accountId) {
        super("AccountId: " + AccountId.m4258toStringimpl(accountId) + " has old statement stored");
        Intrinsics.checkNotNullParameter(accountId, "accountId");
    }
}
