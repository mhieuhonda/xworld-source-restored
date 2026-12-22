package com.reown.sign.di;

import com.squareup.moshi.Moshi;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
public final /* synthetic */ class SignJsonRpcModuleKt$signJsonRpcModule$1$1 extends FunctionReferenceImpl implements Function1<Moshi, y8.a> {
    public static final SignJsonRpcModuleKt$signJsonRpcModule$1$1 INSTANCE = new SignJsonRpcModuleKt$signJsonRpcModule$1$1();

    public SignJsonRpcModuleKt$signJsonRpcModule$1$1() {
        super(1, y8.a.class, "<init>", "<init>(Lcom/squareup/moshi/Moshi;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final y8.a invoke(Moshi p02) {
        Intrinsics.checkNotNullParameter(p02, "p0");
        return new y8.a(p02);
    }
}
