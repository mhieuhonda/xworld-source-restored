package io.adjoe.foundation;

import io.adjoe.logging.SDKLoggingService;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class c1 extends FunctionReferenceImpl implements Function0 {
    public c1(Object obj) {
        super(0, obj, SDKLoggingService.class, "resolveLogEncryptor", "resolveLogEncryptor()Lio/adjoe/logging/crypto/LogEncryptor;", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return SDKLoggingService.access$resolveLogEncryptor((SDKLoggingService) this.receiver);
    }
}
