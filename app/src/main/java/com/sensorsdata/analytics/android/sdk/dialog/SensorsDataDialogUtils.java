package com.sensorsdata.analytics.android.sdk.dialog;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.net.Uri;
import android.text.TextUtils;
import com.sensorsdata.analytics.android.sdk.AbstractSensorsDataAPI;
import com.sensorsdata.analytics.android.sdk.SAConfigOptions;
import com.sensorsdata.analytics.android.sdk.SALog;
import com.sensorsdata.analytics.android.sdk.SensorsDataAPI;
import com.sensorsdata.analytics.android.sdk.core.tasks.ThreadNameConstants;
import com.sensorsdata.analytics.android.sdk.dialog.DebugModeSelectDialog;
import com.sensorsdata.analytics.android.sdk.util.NetworkUtils;
import com.sensorsdata.analytics.android.sdk.util.ReflectUtil;
import com.sensorsdata.analytics.android.sdk.util.SADisplayUtil;
import com.sensorsdata.analytics.android.sdk.util.TimeUtils;
import com.sensorsdata.analytics.android.sdk.util.ToastUtil;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.lang.reflect.Method;
import java.net.HttpURLConnection;
import java.net.URL;
import javax.net.ssl.HttpsURLConnection;
import org.apache.http.protocol.e;
import y4.a;

/* JADX INFO: loaded from: classes3.dex */
public class SensorsDataDialogUtils {
    private static final String TAG = "SA.SensorsDataDialogUtils";
    private static boolean isShowHttpErrorDialog = true;
    private static Dialog sDialog;

    public static class SendDebugIdThread extends Thread {
        private String distinctId;
        private String infoId;
        private String serverUrl;

        public SendDebugIdThread(String str, String str2, String str3, String str4) {
            super(str4);
            this.distinctId = str2;
            this.infoId = str3;
            this.serverUrl = str;
        }

        private void closeStream(ByteArrayOutputStream byteArrayOutputStream, OutputStream outputStream, BufferedOutputStream bufferedOutputStream, HttpURLConnection httpURLConnection) {
            if (byteArrayOutputStream != null) {
                try {
                    byteArrayOutputStream.close();
                } catch (Exception e10) {
                    SALog.printStackTrace(e10);
                }
            }
            if (outputStream != null) {
                try {
                    outputStream.close();
                } catch (Exception e11) {
                    SALog.printStackTrace(e11);
                }
            }
            if (bufferedOutputStream != null) {
                try {
                    bufferedOutputStream.close();
                } catch (Exception e12) {
                    SALog.printStackTrace(e12);
                }
            }
            if (httpURLConnection != null) {
                try {
                    httpURLConnection.disconnect();
                } catch (Exception e13) {
                    SALog.printStackTrace(e13);
                }
            }
        }

        private void sendHttpRequest(String str, boolean z10) throws Throwable {
            HttpURLConnection httpURLConnection;
            OutputStream outputStream;
            BufferedOutputStream bufferedOutputStream;
            URL url;
            ByteArrayOutputStream byteArrayOutputStream = null;
            try {
                url = new URL(String.format(str + "&info_id=%s", this.infoId));
                SALog.info(SensorsDataDialogUtils.TAG, String.format("DebugMode URL:%s", url), null);
                httpURLConnection = (HttpURLConnection) url.openConnection();
            } catch (Exception e10) {
                e = e10;
                httpURLConnection = null;
                outputStream = null;
            } catch (Throwable th2) {
                th = th2;
                httpURLConnection = null;
                outputStream = null;
            }
            try {
                if (httpURLConnection == null) {
                    SALog.info(SensorsDataDialogUtils.TAG, String.format("can not connect %s,shouldn't happen", url.toString()), null);
                    closeStream(null, null, null, httpURLConnection);
                    return;
                }
                SAConfigOptions configOptions = AbstractSensorsDataAPI.getConfigOptions();
                if (configOptions != null && configOptions.getSSLSocketFactory() != null && (httpURLConnection instanceof HttpsURLConnection)) {
                    ((HttpsURLConnection) httpURLConnection).setSSLSocketFactory(configOptions.getSSLSocketFactory());
                }
                httpURLConnection.setInstanceFollowRedirects(false);
                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                try {
                    OutputStreamWriter outputStreamWriter = new OutputStreamWriter(byteArrayOutputStream2);
                    String str2 = "{\"distinct_id\": \"" + this.distinctId + "\"}";
                    outputStreamWriter.write(str2);
                    outputStreamWriter.flush();
                    SALog.info(SensorsDataDialogUtils.TAG, String.format("DebugMode request body : %s", str2), null);
                    httpURLConnection.setDoOutput(true);
                    httpURLConnection.setUseCaches(false);
                    httpURLConnection.setRequestMethod("POST");
                    httpURLConnection.setRequestProperty("Content-type", e.PLAIN_TEXT_TYPE);
                    outputStream = httpURLConnection.getOutputStream();
                    try {
                        bufferedOutputStream = new BufferedOutputStream(outputStream);
                    } catch (Exception e11) {
                        e = e11;
                        bufferedOutputStream = null;
                    } catch (Throwable th3) {
                        th = th3;
                        bufferedOutputStream = null;
                    }
                } catch (Exception e12) {
                    e = e12;
                    outputStream = null;
                    bufferedOutputStream = null;
                } catch (Throwable th4) {
                    th = th4;
                    outputStream = null;
                    bufferedOutputStream = null;
                }
                try {
                    bufferedOutputStream.write(byteArrayOutputStream2.toString().getBytes("UTF-8"));
                    bufferedOutputStream.flush();
                    byteArrayOutputStream2.close();
                    int responseCode = httpURLConnection.getResponseCode();
                    SALog.info(SensorsDataDialogUtils.TAG, String.format(TimeUtils.SDK_LOCALE, "DebugMode ResponseCode: %d", Integer.valueOf(responseCode)), null);
                    if (!z10 && NetworkUtils.needRedirects(responseCode)) {
                        String location = NetworkUtils.getLocation(httpURLConnection, str);
                        if (!TextUtils.isEmpty(location)) {
                            closeStream(byteArrayOutputStream2, outputStream, bufferedOutputStream, httpURLConnection);
                            sendHttpRequest(location, true);
                        }
                    }
                    closeStream(byteArrayOutputStream2, outputStream, bufferedOutputStream, httpURLConnection);
                } catch (Exception e13) {
                    e = e13;
                    byteArrayOutputStream = byteArrayOutputStream2;
                    try {
                        SALog.printStackTrace(e);
                        closeStream(byteArrayOutputStream, outputStream, bufferedOutputStream, httpURLConnection);
                    } catch (Throwable th5) {
                        th = th5;
                        closeStream(byteArrayOutputStream, outputStream, bufferedOutputStream, httpURLConnection);
                        throw th;
                    }
                } catch (Throwable th6) {
                    th = th6;
                    byteArrayOutputStream = byteArrayOutputStream2;
                    closeStream(byteArrayOutputStream, outputStream, bufferedOutputStream, httpURLConnection);
                    throw th;
                }
            } catch (Exception e14) {
                e = e14;
                outputStream = null;
                bufferedOutputStream = outputStream;
                SALog.printStackTrace(e);
                closeStream(byteArrayOutputStream, outputStream, bufferedOutputStream, httpURLConnection);
            } catch (Throwable th7) {
                th = th7;
                outputStream = null;
                bufferedOutputStream = outputStream;
                closeStream(byteArrayOutputStream, outputStream, bufferedOutputStream, httpURLConnection);
                throw th;
            }
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() throws Throwable {
            super.run();
            sendHttpRequest(this.serverUrl, false);
        }
    }

    public static void dialogShowDismissOld(Dialog dialog) {
        try {
            Dialog dialog2 = sDialog;
            if (dialog2 != null && dialog2.isShowing()) {
                try {
                    sDialog.dismiss();
                    SALog.i(TAG, "Dialog dismiss");
                } catch (Exception e10) {
                    SALog.printStackTrace(e10);
                }
            }
            sDialog = dialog;
            if (dialog != null) {
                dialog.show();
                dialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.sensorsdata.analytics.android.sdk.dialog.SensorsDataDialogUtils.7
                    @Override // android.content.DialogInterface.OnDismissListener
                    public void onDismiss(DialogInterface dialogInterface) {
                        Dialog unused = SensorsDataDialogUtils.sDialog = null;
                    }
                });
            }
        } catch (Exception e11) {
            SALog.printStackTrace(e11);
        }
    }

    public static StateListDrawable getDrawable() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(Color.parseColor("#dddddd"));
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setShape(0);
        gradientDrawable2.setColor(-1);
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_focused}, gradientDrawable);
        stateListDrawable.addState(new int[0], gradientDrawable2);
        return stateListDrawable;
    }

    public static boolean isSchemeActivity(Context context) {
        if (context == null) {
            return false;
        }
        String name = context.getClass().getName();
        if (!TextUtils.isEmpty(name) && name.endsWith(SchemeActivity.class.getSimpleName())) {
            Object objFindFieldRecur = ReflectUtil.findFieldRecur(context, "SCHEME_ACTIVITY_SIGN");
            if (objFindFieldRecur instanceof String) {
                return TextUtils.equals((String) objFindFieldRecur, SchemeActivity.SCHEME_ACTIVITY_SIGN);
            }
        }
        return false;
    }

    public static void showDebugModeSelectDialog(final Activity activity, final String str, final String str2, final String str3) {
        try {
            DebugModeSelectDialog debugModeSelectDialog = new DebugModeSelectDialog(activity, SensorsDataAPI.sharedInstance().getDebugMode());
            debugModeSelectDialog.setCanceledOnTouchOutside(false);
            debugModeSelectDialog.setOnDebugModeDialogClickListener(new DebugModeSelectDialog.OnDebugModeViewClickListener() { // from class: com.sensorsdata.analytics.android.sdk.dialog.SensorsDataDialogUtils.2
                @Override // com.sensorsdata.analytics.android.sdk.dialog.DebugModeSelectDialog.OnDebugModeViewClickListener
                public void onCancel(Dialog dialog) {
                    dialog.cancel();
                }

                @Override // com.sensorsdata.analytics.android.sdk.dialog.DebugModeSelectDialog.OnDebugModeViewClickListener
                public void setDebugMode(Dialog dialog, SensorsDataAPI.DebugMode debugMode) {
                    SensorsDataAPI.sharedInstance().setDebugMode(debugMode);
                    dialog.cancel();
                }
            });
            debugModeSelectDialog.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.sensorsdata.analytics.android.sdk.dialog.SensorsDataDialogUtils.3
                @Override // android.content.DialogInterface.OnCancelListener
                public void onCancel(DialogInterface dialogInterface) {
                    String serverUrl = SensorsDataAPI.sharedInstance().getServerUrl();
                    SensorsDataAPI.DebugMode debugMode = SensorsDataAPI.sharedInstance().getDebugMode();
                    if (SensorsDataAPI.sharedInstance().isNetworkRequestEnable() && !TextUtils.isEmpty(serverUrl) && !TextUtils.isEmpty(str) && debugMode != SensorsDataAPI.DebugMode.DEBUG_OFF) {
                        if (TextUtils.isEmpty(str2)) {
                            new SendDebugIdThread(serverUrl, SensorsDataAPI.sharedInstance().getDistinctId(), str, ThreadNameConstants.THREAD_SEND_DISTINCT_ID).start();
                        } else {
                            try {
                                if (!TextUtils.isEmpty(str3)) {
                                    String str4 = str2 + "?project=" + str3;
                                    SALog.i(SensorsDataDialogUtils.TAG, "sf url:" + str4);
                                    new SendDebugIdThread(str4, SensorsDataAPI.sharedInstance().getDistinctId(), str, ThreadNameConstants.THREAD_SEND_DISTINCT_ID).start();
                                }
                            } catch (Exception e10) {
                                SALog.printStackTrace(e10);
                            }
                        }
                    }
                    ToastUtil.showLong(activity, debugMode == SensorsDataAPI.DebugMode.DEBUG_OFF ? SADisplayUtil.getStringResource(activity, com.sensorsdata.analytics.android.sdk.R.string.sensors_analytics_debug_tip_off) : debugMode == SensorsDataAPI.DebugMode.DEBUG_ONLY ? SADisplayUtil.getStringResource(activity, com.sensorsdata.analytics.android.sdk.R.string.sensors_analytics_debug_tip_only) : debugMode == SensorsDataAPI.DebugMode.DEBUG_AND_TRACK ? SADisplayUtil.getStringResource(activity, com.sensorsdata.analytics.android.sdk.R.string.sensors_analytics_debug_tip_track) : "");
                    SALog.info(SensorsDataDialogUtils.TAG, "The App current DebugMode is ：" + debugMode, null);
                    SensorsDataDialogUtils.startLaunchActivity(activity);
                }
            });
            dialogShowDismissOld(debugModeSelectDialog);
        } catch (Exception e10) {
            SALog.printStackTrace(e10);
        }
    }

    public static void showDialog(Activity activity, String str, String str2, String str3, DialogInterface.OnClickListener onClickListener, String str4, DialogInterface.OnClickListener onClickListener2) {
        AlertDialog.Builder builder = new AlertDialog.Builder(activity);
        if (!TextUtils.isEmpty(str)) {
            builder.setTitle(str);
        }
        if (!TextUtils.isEmpty(str2)) {
            builder.setMessage(str2);
        }
        builder.setCancelable(false);
        builder.setNegativeButton(str4, onClickListener2);
        builder.setPositiveButton(str3, onClickListener);
        AlertDialog alertDialogCreate = builder.create();
        dialogShowDismissOld(alertDialogCreate);
        alertDialogCreate.getButton(-2).setAllCaps(false);
        alertDialogCreate.getButton(-1).setAllCaps(false);
    }

    public static void showHttpErrorDialog(Activity activity, String str) {
        try {
            if (!TextUtils.isEmpty(str) && isShowHttpErrorDialog && activity != null) {
                AlertDialog.Builder builder = new AlertDialog.Builder(activity);
                builder.setTitle(SADisplayUtil.getStringResource(activity, com.sensorsdata.analytics.android.sdk.R.string.sensors_analytics_common_title));
                builder.setMessage(str);
                builder.setCancelable(false);
                builder.setNegativeButton(SADisplayUtil.getStringResource(activity, com.sensorsdata.analytics.android.sdk.R.string.sensors_analytics_common_ok), new DialogInterface.OnClickListener() { // from class: com.sensorsdata.analytics.android.sdk.dialog.SensorsDataDialogUtils.4
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i10) {
                    }
                });
                builder.setPositiveButton(SADisplayUtil.getStringResource(activity, com.sensorsdata.analytics.android.sdk.R.string.sensors_analytics_common_no), new DialogInterface.OnClickListener() { // from class: com.sensorsdata.analytics.android.sdk.dialog.SensorsDataDialogUtils.5
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i10) {
                        boolean unused = SensorsDataDialogUtils.isShowHttpErrorDialog = false;
                    }
                });
                AlertDialog alertDialogCreate = builder.create();
                dialogShowDismissOld(alertDialogCreate);
                try {
                    alertDialogCreate.getButton(-2).setTextColor(-16777216);
                    alertDialogCreate.getButton(-2).setBackgroundColor(-1);
                    alertDialogCreate.getButton(-2).setAllCaps(false);
                    alertDialogCreate.getButton(-1).setTextColor(a.CATEGORY_MASK);
                    alertDialogCreate.getButton(-1).setBackgroundColor(-1);
                    alertDialogCreate.getButton(-1).setAllCaps(false);
                    alertDialogCreate.getButton(-2).setBackground(getDrawable());
                    alertDialogCreate.getButton(-1).setBackground(getDrawable());
                } catch (Exception e10) {
                    SALog.printStackTrace(e10);
                }
            }
        } catch (Exception e11) {
            SALog.printStackTrace(e11);
        }
    }

    public static void showPopupWindowDialog(final Activity activity, Uri uri) {
        Runnable runnable;
        try {
            Class<?> cls = Class.forName("com.sensorsdata.sf.ui.utils.PreviewUtil");
            String queryParameter = uri.getQueryParameter("sf_popup_test");
            String queryParameter2 = uri.getQueryParameter("popup_window_id");
            boolean z10 = !TextUtils.isEmpty(queryParameter) ? Boolean.parseBoolean(queryParameter) : false;
            Method[] declaredMethods = cls.getDeclaredMethods();
            int length = declaredMethods.length;
            int i10 = 0;
            Method method = null;
            while (true) {
                if (i10 >= length) {
                    runnable = null;
                    break;
                }
                Method method2 = declaredMethods[i10];
                if (method2.getName().equals("showPreview")) {
                    if (method2.getParameterTypes().length == 4) {
                        runnable = new Runnable() { // from class: com.sensorsdata.analytics.android.sdk.dialog.SensorsDataDialogUtils.1
                            @Override // java.lang.Runnable
                            public void run() {
                                Activity activity2 = activity;
                                if (activity2 == null) {
                                    return;
                                }
                                activity2.runOnUiThread(new Runnable() { // from class: com.sensorsdata.analytics.android.sdk.dialog.SensorsDataDialogUtils.1.1
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        Activity activity3 = activity;
                                        SensorsDataDialogUtils.showDialog(activity3, SADisplayUtil.getStringResource(activity3, com.sensorsdata.analytics.android.sdk.R.string.sensors_analytics_popwindow_fail));
                                    }
                                });
                            }
                        };
                        method = method2;
                        break;
                    }
                    method = method2;
                }
                i10++;
            }
            if (method == null) {
                startLaunchActivity(activity);
                return;
            }
            if (runnable != null) {
                method.invoke(null, activity, Boolean.valueOf(z10), queryParameter2, runnable);
            } else {
                method.invoke(null, activity, Boolean.valueOf(z10), queryParameter2);
            }
            SchemeActivity.isPopWindow = true;
        } catch (Exception e10) {
            SALog.printStackTrace(e10);
            startLaunchActivity(activity);
        }
    }

    public static void startLaunchActivity(Context context) {
        try {
            if (isSchemeActivity(context)) {
                context.startActivity(context.getPackageManager().getLaunchIntentForPackage(context.getPackageName()));
                ((SchemeActivity) context).finish();
                SALog.i(TAG, "startLaunchActivity");
            }
        } catch (Exception e10) {
            SALog.printStackTrace(e10);
        }
    }

    public static void showDialog(final Context context, String str) {
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle(SADisplayUtil.getStringResource(context, com.sensorsdata.analytics.android.sdk.R.string.sensors_analytics_common_title)).setMessage(str).setCancelable(false).setPositiveButton(SADisplayUtil.getStringResource(context, com.sensorsdata.analytics.android.sdk.R.string.sensors_analytics_common_ok), new DialogInterface.OnClickListener() { // from class: com.sensorsdata.analytics.android.sdk.dialog.SensorsDataDialogUtils.6
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i10) {
                SensorsDataDialogUtils.startLaunchActivity(context);
            }
        });
        AlertDialog alertDialogCreate = builder.create();
        dialogShowDismissOld(alertDialogCreate);
        try {
            alertDialogCreate.getButton(-1).setTextColor(a.CATEGORY_MASK);
            alertDialogCreate.getButton(-1).setBackgroundColor(-1);
            alertDialogCreate.getButton(-1).setAllCaps(false);
        } catch (Exception e10) {
            SALog.printStackTrace(e10);
        }
    }
}
