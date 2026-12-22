package io.adjoe.core.net;

import io.adjoe.sdk.PlaytimeException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class q8 extends PlaytimeException {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f26489d = 0;

    public q8(Exception exc, String str) {
        super(str, exc, null, false, null, 28, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q8(String str, Exception exc, PlaytimeException.ErrorType errorType, boolean z10, String code) {
        super(str, exc, errorType, z10, code);
        Intrinsics.checkNotNullParameter(errorType, "errorType");
        Intrinsics.checkNotNullParameter(code, "code");
    }
}
