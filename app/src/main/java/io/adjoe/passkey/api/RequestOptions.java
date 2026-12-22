package io.adjoe.passkey.api;

import io.adjoe.joshi.JsonClass;
import io.adjoe.utils.joshi.RawJson;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@JsonClass
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/adjoe/passkey/api/RequestOptions;", "", "foundation_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class RequestOptions {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f27378a;

    public RequestOptions(String publicKey) {
        Intrinsics.checkNotNullParameter(publicKey, "publicKey");
        this.f27378a = publicKey;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof RequestOptions) && RawJson.m4902equalsimpl0(this.f27378a, ((RequestOptions) obj).f27378a);
    }

    public final int hashCode() {
        return RawJson.m4903hashCodeimpl(this.f27378a);
    }

    public final String toString() {
        return "RequestOptions(publicKey=" + ((Object) RawJson.m4904toStringimpl(this.f27378a)) + ')';
    }
}
