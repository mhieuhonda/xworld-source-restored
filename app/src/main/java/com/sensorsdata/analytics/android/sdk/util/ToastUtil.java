package com.sensorsdata.analytics.android.sdk.util;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.widget.Toast;
import com.sensorsdata.analytics.android.sdk.SALog;
import java.lang.reflect.Field;
import pro.xworld.app.utils.ClickWebPageHandler;

/* JADX INFO: loaded from: classes3.dex */
public class ToastUtil {
    private static final String TAG = "ToastUtil";
    private static final Handler mToastMainHandler = new Handler(Looper.getMainLooper());

    public static class HandlerProxy extends Handler {
        private Handler mHandler;

        public HandlerProxy(Handler handler) {
            this.mHandler = handler;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            try {
                this.mHandler.handleMessage(message);
            } catch (Exception unused) {
            }
        }
    }

    private static void hookToast(Toast toast) {
        Field fieldFindFieldObj;
        int i10 = Build.VERSION.SDK_INT;
        if (26 > i10 || (isHuaWei() && 26 == i10)) {
            try {
                Object objFindFieldRecur = ReflectUtil.findFieldRecur(toast, "mTN");
                if (objFindFieldRecur == null || (fieldFindFieldObj = ReflectUtil.findFieldObj(objFindFieldRecur.getClass(), "mHandler")) == null) {
                    return;
                }
                fieldFindFieldObj.setAccessible(true);
                fieldFindFieldObj.set(objFindFieldRecur, new HandlerProxy((Handler) fieldFindFieldObj.get(objFindFieldRecur)));
            } catch (Exception e10) {
                SALog.printStackTrace(e10);
            }
        }
    }

    private static boolean isHuaWei() {
        String manufacturer = DeviceUtils.getManufacturer();
        if (manufacturer == null) {
            return false;
        }
        return manufacturer.equalsIgnoreCase(ClickWebPageHandler.HONOR) || manufacturer.equalsIgnoreCase("huawei");
    }

    public static void showLong(Context context, String str) {
        if (context == null) {
            SALog.i(TAG, "context is null");
        } else {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            showToastToMain(context.getApplicationContext(), str, 1);
        }
    }

    public static void showShort(Context context, String str) {
        if (context == null) {
            SALog.i(TAG, "context is null");
        } else {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            showToastToMain(context.getApplicationContext(), str, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void showToast(Context context, String str, int i10) {
        Toast toastMakeText = Toast.makeText(context, str, i10);
        hookToast(toastMakeText);
        toastMakeText.show();
    }

    private static void showToastToMain(final Context context, final String str, final int i10) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            showToast(context, str, i10);
        } else {
            mToastMainHandler.post(new Runnable() { // from class: com.sensorsdata.analytics.android.sdk.util.ToastUtil.1
                @Override // java.lang.Runnable
                public void run() {
                    ToastUtil.showToast(context, str, i10);
                }
            });
        }
    }
}
