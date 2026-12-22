package com.reown.android.keyserver.domain.use_case;

import com.reown.android.keyserver.model.KeyServerHttpResponse;
import com.reown.android.keyserver.model.KeyServerResponse;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import o5.a;
import okhttp3.ResponseBody;
import retrofit2.Response;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a(\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u000e\b\u0001\u0010\u0003*\b\u0012\u0004\u0012\u0002H\u00020\u0004*\b\u0012\u0004\u0012\u0002H\u00030\u0005H\u0000\u001a1\u0010\u0006\u001a\u0002H\u0002\"\b\b\u0000\u0010\u0002*\u00020\u0007\"\u000e\b\u0001\u0010\u0003*\b\u0012\u0004\u0012\u0002H\u00020\u0004*\b\u0012\u0004\u0012\u0002H\u00030\u0005H\u0000¢\u0006\u0002\u0010\b¨\u0006\t"}, d2 = {"unwrapUnit", "", "K", a.GPS_DIRECTION_TRUE, "Lcom/reown/android/keyserver/model/KeyServerHttpResponse;", "Lretrofit2/Response;", "unwrapValue", "Lcom/reown/android/keyserver/model/KeyServerResponse;", "(Lretrofit2/Response;)Lcom/reown/android/keyserver/model/KeyServerResponse;", "android_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class UtilsKt {
    public static final /* synthetic */ void unwrapUnit(Response response) throws Throwable {
        Intrinsics.checkNotNullParameter(response, "<this>");
        if (!response.isSuccessful() || response.body() == null) {
            ResponseBody responseBodyErrorBody = response.errorBody();
            throw new Throwable(responseBodyErrorBody != null ? responseBodyErrorBody.string() : null);
        }
        Object objBody = response.body();
        Intrinsics.checkNotNull(objBody);
        if (Intrinsics.areEqual(((KeyServerHttpResponse) objBody).getStatus(), "SUCCESS")) {
            return;
        }
        Object objBody2 = response.body();
        Intrinsics.checkNotNull(objBody2);
        KeyServerHttpResponse.Error error = ((KeyServerHttpResponse) objBody2).getError();
        throw new Throwable(error != null ? error.getMessage() : null);
    }

    public static final /* synthetic */ KeyServerResponse unwrapValue(Response response) throws Throwable {
        Intrinsics.checkNotNullParameter(response, "<this>");
        if (!response.isSuccessful() || response.body() == null) {
            ResponseBody responseBodyErrorBody = response.errorBody();
            throw new Throwable(responseBodyErrorBody != null ? responseBodyErrorBody.string() : null);
        }
        Object objBody = response.body();
        Intrinsics.checkNotNull(objBody);
        if (!Intrinsics.areEqual(((KeyServerHttpResponse) objBody).getStatus(), "SUCCESS")) {
            Object objBody2 = response.body();
            Intrinsics.checkNotNull(objBody2);
            KeyServerHttpResponse.Error error = ((KeyServerHttpResponse) objBody2).getError();
            throw new Throwable(error != null ? error.getMessage() : null);
        }
        Object objBody3 = response.body();
        Intrinsics.checkNotNull(objBody3);
        if (((KeyServerHttpResponse) objBody3).getValue() == null) {
            throw new Throwable("Expected value is null");
        }
        Object objBody4 = response.body();
        Intrinsics.checkNotNull(objBody4);
        Object value = ((KeyServerHttpResponse) objBody4).getValue();
        Intrinsics.checkNotNull(value);
        return (KeyServerResponse) value;
    }
}
