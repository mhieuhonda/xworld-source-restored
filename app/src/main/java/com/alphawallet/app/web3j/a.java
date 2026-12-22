package com.alphawallet.app.web3j;

import j$.util.function.Function$CC;
import java.util.function.Function;
import org.web3j.crypto.e;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements Function {
    @Override // java.util.function.Function
    /* JADX INFO: renamed from: andThen */
    public /* synthetic */ Function mo4908andThen(Function function) {
        return Function$CC.$default$andThen(this, function);
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        return ((e) obj).getFirst();
    }

    public /* synthetic */ Function compose(Function function) {
        return Function$CC.$default$compose(this, function);
    }
}
