package com.tapjoy;

import android.app.Activity;
import android.util.DisplayMetrics;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import androidx.core.view.a0;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes6.dex */
public class TapjoyPluginAPI {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static TJOfferwallDiscoverView f22296a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static PopupWindow f22297b;

    public static class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Activity f22298a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ TJOfferwallDiscoverListener f22299b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f22300c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ float f22301d;

        public a(Activity activity, TJOfferwallDiscoverListener tJOfferwallDiscoverListener, String str, float f10) {
            this.f22298a = activity;
            this.f22299b = tJOfferwallDiscoverListener;
            this.f22300c = str;
            this.f22301d = f10;
        }

        @Override // java.lang.Runnable
        public void run() {
            TJOfferwallDiscoverView tJOfferwallDiscoverView = TapjoyPluginAPI.f22296a;
            if (tJOfferwallDiscoverView != null) {
                tJOfferwallDiscoverView.clearContent();
            }
            TJOfferwallDiscoverView tJOfferwallDiscoverView2 = new TJOfferwallDiscoverView(this.f22298a);
            TapjoyPluginAPI.f22296a = tJOfferwallDiscoverView2;
            tJOfferwallDiscoverView2.setListener(this.f22299b);
            TapjoyPluginAPI.f22296a.requestContent(this.f22298a, this.f22300c);
            float screenDensityScale = new TapjoyDisplayMetricsUtil(this.f22298a).getScreenDensityScale();
            this.f22298a.getWindowManager().getDefaultDisplay().getMetrics(new DisplayMetrics());
            PopupWindow popupWindowCreatePopupWindow = TapjoyPluginAPI.CreatePopupWindow(this.f22298a, TapjoyPluginAPI.f22296a, -1, (int) (this.f22301d * screenDensityScale));
            TapjoyPluginAPI.f22297b = popupWindowCreatePopupWindow;
            popupWindowCreatePopupWindow.setInputMethodMode(1);
        }
    }

    public static class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Activity f22302a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f22303b;

        public b(Activity activity, int i10) {
            this.f22302a = activity;
            this.f22303b = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            PopupWindow popupWindow = TapjoyPluginAPI.f22297b;
            if (popupWindow == null || popupWindow.isShowing() || this.f22302a.isFinishing() || this.f22302a.isDestroyed()) {
                return;
            }
            TapjoyPluginAPI.f22297b.showAtLocation(this.f22302a.getWindow().getDecorView().getRootView(), a0.END, 0, this.f22303b);
        }
    }

    public static class c implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            if (TapjoyPluginAPI.f22297b == null || !TapjoyPluginAPI.f22297b.isAttachedInDecor()) {
                return;
            }
            TapjoyPluginAPI.f22297b.dismiss();
            TJOfferwallDiscoverView tJOfferwallDiscoverView = TapjoyPluginAPI.f22296a;
            if (tJOfferwallDiscoverView != null) {
                tJOfferwallDiscoverView.clearContent();
                TapjoyPluginAPI.f22296a = null;
            }
        }
    }

    public static PopupWindow CreatePopupWindow(Activity activity, ViewGroup viewGroup, int i10, int i11) {
        PopupWindow popupWindow = new PopupWindow(viewGroup, i10, i11);
        popupWindow.getContentView().setSystemUiVisibility(activity.getWindow().getAttributes().flags);
        try {
            Method declaredMethod = PopupWindow.class.getDeclaredMethod("setWindowLayoutType", Integer.TYPE);
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(popupWindow, 1002);
            return popupWindow;
        } catch (IllegalAccessException e10) {
            TapjoyLog.d("TapjoyPluginAPI", String.format("Unable to set popUpWindow window layout type: %s", e10.getLocalizedMessage()));
            return popupWindow;
        } catch (NoSuchMethodException e11) {
            TapjoyLog.d("TapjoyPluginAPI", String.format("Unable to set popUpWindow window layout type: %s", e11.getLocalizedMessage()));
            return popupWindow;
        } catch (InvocationTargetException e12) {
            TapjoyLog.d("TapjoyPluginAPI", String.format("Unable to set popUpWindow window layout type: %s", e12.getLocalizedMessage()));
            return popupWindow;
        }
    }

    public static void DestroyOWDiscover() {
        TapjoyUtil.runOnMainThread(new c());
    }

    public static void RequestOWDiscover(Activity activity, String str, float f10, TJOfferwallDiscoverListener tJOfferwallDiscoverListener) {
        TapjoyUtil.runOnMainThread(new a(activity, tJOfferwallDiscoverListener, str, f10));
    }

    public static void ShowOWDiscover(Activity activity) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        activity.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        TapjoyUtil.runOnMainThread(new b(activity, displayMetrics.heightPixels - f22297b.getHeight()));
    }
}
