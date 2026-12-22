package com.appsflyer.internal;

import android.text.AndroidCharacter;
import android.view.View;
import android.view.ViewConfiguration;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00058\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007"}, d2 = {"Lcom/appsflyer/internal/AFb1sSDK;", "", "", "afInfoLog", "()V", "Lcom/appsflyer/internal/AFa1oSDK;", "AFKeystoreWrapper", "Lcom/appsflyer/internal/AFa1oSDK;", "AFInAppEventParameterName", "p0", "<init>", "(Lcom/appsflyer/internal/AFa1oSDK;)V"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class AFb1sSDK {

    /* JADX INFO: renamed from: AFKeystoreWrapper, reason: from kotlin metadata */
    @NotNull
    private final AFa1oSDK AFInAppEventParameterName;

    public AFb1sSDK(@NotNull AFa1oSDK aFa1oSDK) {
        Intrinsics.checkNotNullParameter(aFa1oSDK, "");
        this.AFInAppEventParameterName = aFa1oSDK;
    }

    public final void afInfoLog() throws Throwable {
        try {
            Map<Integer, Object> map = AFc1jSDK.onInstallConversionDataLoadedNative;
            Object declaredConstructor = map.get(-1322072159);
            if (declaredConstructor == null) {
                declaredConstructor = ((Class) AFc1jSDK.AFInAppEventType(37 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), (char) (ViewConfiguration.getWindowTouchSlop() >> 8), AndroidCharacter.getMirror('0') + '\'')).getDeclaredConstructor(null);
                map.put(-1322072159, declaredConstructor);
            }
            Object objNewInstance = ((Constructor) declaredConstructor).newInstance(null);
            try {
                Object[] objArr = {this.AFInAppEventParameterName};
                Object method = map.get(620807929);
                if (method == null) {
                    method = ((Class) AFc1jSDK.AFInAppEventType('U' - AndroidCharacter.getMirror('0'), (char) View.MeasureSpec.makeMeasureSpec(0, 0), View.resolveSize(0, 0) + 87)).getMethod("valueOf", AFa1oSDK.class);
                    map.put(620807929, method);
                }
                ((Method) method).invoke(objNewInstance, objArr);
            } catch (Throwable th2) {
                Throwable cause = th2.getCause();
                if (cause == null) {
                    throw th2;
                }
                throw cause;
            }
        } catch (Throwable th3) {
            Throwable cause2 = th3.getCause();
            if (cause2 == null) {
                throw th3;
            }
            throw cause2;
        }
    }
}
