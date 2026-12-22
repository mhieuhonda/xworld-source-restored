package com.reown.android.utils;

import android.net.Uri;
import com.reown.android.Core;
import com.reown.android.internal.common.exception.GenericException;
import com.reown.android.internal.common.exception.InvalidProjectIdException;
import com.reown.android.internal.common.exception.ProjectIdDoesNotExistException;
import com.reown.android.internal.common.exception.UnableToConnectToWebsocketException;
import com.reown.android.internal.common.exception.WalletConnectException;
import com.reown.android.internal.common.model.AppMetaData;
import com.reown.android.internal.common.model.Redirect;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.f0;
import kotlin.collections.z;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.e0;
import org.jetbrains.annotations.NotNull;
import w9.e;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0001H\u0000\u001a\f\u0010\u0002\u001a\u00020\u0003*\u00020\u0001H\u0000\u001a\f\u0010\u0004\u001a\u00020\u0001*\u00020\u0001H\u0000\u001a\f\u0010\u000f\u001a\u00020\u0010*\u0004\u0018\u00010\u0011\"\u0018\u0010\u0005\u001a\u00020\u0006*\u00020\u00078@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t\"\u0015\u0010\n\u001a\u00020\u000b*\u00020\f8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"strippedUrl", "", "isValidRelayServerUrl", "", "projectId", "toWalletConnectException", "Lcom/reown/android/internal/common/exception/WalletConnectException;", "", "getToWalletConnectException", "(Ljava/lang/Throwable;)Lcom/reown/android/internal/common/exception/WalletConnectException;", "DefaultId", "", "Lkotlin/Int$Companion;", "getDefaultId", "(Lkotlin/jvm/internal/IntCompanionObject;)I", "toClient", "Lcom/reown/android/Core$Model$AppMetaData;", "Lcom/reown/android/internal/common/model/AppMetaData;", "android_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final /* synthetic */ class ExtensionsKt {
    public static final /* synthetic */ int getDefaultId(IntCompanionObject intCompanionObject) {
        Intrinsics.checkNotNullParameter(intCompanionObject, "<this>");
        return -1;
    }

    public static final /* synthetic */ WalletConnectException getToWalletConnectException(Throwable th2) {
        Intrinsics.checkNotNullParameter(th2, "<this>");
        String message = th2.getMessage();
        if (message != null && e0.contains$default((CharSequence) message, (CharSequence) "401", false, 2, (Object) null)) {
            return new UnableToConnectToWebsocketException(th2.getMessage() + ". It's possible that JWT has expired. Try initializing the CoreClient again.");
        }
        String message2 = th2.getMessage();
        if (message2 != null && e0.contains$default((CharSequence) message2, (CharSequence) "404", false, 2, (Object) null)) {
            return new ProjectIdDoesNotExistException("Project ID doesn't exist: " + th2.getMessage());
        }
        String message3 = th2.getMessage();
        if (message3 == null || !e0.contains$default((CharSequence) message3, (CharSequence) "403", false, 2, (Object) null)) {
            return new GenericException("Error while connecting, please check your Internet connection or contact support: " + th2.getMessage());
        }
        return new InvalidProjectIdException("Invalid project ID: " + th2.getMessage());
    }

    public static final /* synthetic */ boolean isValidRelayServerUrl(String str) {
        Uri uri;
        String queryParameter;
        Intrinsics.checkNotNullParameter(str, "<this>");
        return (e0.isBlank(str) || (uri = Uri.parse(str)) == null || !z.contains(new String[]{"wss", "ws"}, uri.getScheme()) || (queryParameter = uri.getQueryParameter("projectId")) == null || e0.isBlank(queryParameter)) ? false : true;
    }

    public static final /* synthetic */ String projectId(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Uri uri = Uri.parse(str);
        Intrinsics.checkNotNull(uri);
        String queryParameter = uri.getQueryParameter("projectId");
        Intrinsics.checkNotNull(queryParameter);
        return queryParameter;
    }

    public static final /* synthetic */ String strippedUrl(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Uri uri = Uri.parse(str);
        return uri.getScheme() + "://" + uri.getAuthority();
    }

    @NotNull
    public static final Core.Model.AppMetaData toClient(AppMetaData appMetaData) {
        String empty;
        String empty2;
        String empty3;
        List<String> listEmptyList;
        Redirect redirect;
        Redirect redirect2;
        Redirect redirect3;
        if (appMetaData == null || (empty = appMetaData.getName()) == null) {
            empty = e.getEmpty(StringCompanionObject.INSTANCE);
        }
        if (appMetaData == null || (empty2 = appMetaData.getDescription()) == null) {
            empty2 = e.getEmpty(StringCompanionObject.INSTANCE);
        }
        if (appMetaData == null || (empty3 = appMetaData.getUrl()) == null) {
            empty3 = e.getEmpty(StringCompanionObject.INSTANCE);
        }
        if (appMetaData == null || (listEmptyList = appMetaData.getIcons()) == null) {
            listEmptyList = f0.emptyList();
        }
        String universal = null;
        String str = (appMetaData == null || (redirect3 = appMetaData.getRedirect()) == null) ? null : redirect3.getNative();
        if (appMetaData != null && (redirect2 = appMetaData.getRedirect()) != null) {
            universal = redirect2.getUniversal();
        }
        return new Core.Model.AppMetaData(empty, empty2, empty3, listEmptyList, str, universal, (appMetaData == null || (redirect = appMetaData.getRedirect()) == null) ? false : redirect.getLinkMode(), null, 128, null);
    }
}
