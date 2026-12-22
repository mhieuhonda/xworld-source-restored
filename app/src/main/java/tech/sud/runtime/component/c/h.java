package tech.sud.runtime.component.c;

import android.app.Activity;
import android.content.Context;
import android.util.DisplayMetrics;

/* JADX INFO: loaded from: classes8.dex */
public class h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static h f46224c = new h();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f46227d = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f46225a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f46226b = 0;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static int f46228a = -1;

        public static int a(Context context, int i10) {
            if (f46228a < 0) {
                DisplayMetrics displayMetrics = new DisplayMetrics();
                ((Activity) context).getWindowManager().getDefaultDisplay().getRealMetrics(displayMetrics);
                int i11 = displayMetrics.widthPixels;
                int i12 = displayMetrics.heightPixels;
                if (((i10 == 0 || i10 == 2) && i12 > i11) || ((i10 == 1 || i10 == 3) && i11 > i12)) {
                    f46228a = 0;
                } else {
                    f46228a = 1;
                }
            }
            if (f46228a == 0) {
                if (i10 == 0) {
                    return 0;
                }
                if (i10 == 1) {
                    return 1;
                }
                if (i10 != 2) {
                    return i10 != 3 ? 4 : 3;
                }
                return 2;
            }
            if (i10 == 0) {
                return 3;
            }
            if (i10 == 1) {
                return 0;
            }
            if (i10 != 2) {
                return i10 != 3 ? 4 : 2;
            }
            return 1;
        }
    }

    public static int a(Context context) {
        return a.a(context, ((Activity) context).getWindowManager().getDefaultDisplay().getRotation());
    }

    public static boolean b(Context context) {
        int iA = a(context);
        return iA == 0 || iA == 2;
    }

    public void a(Context context, tech.sud.runtime.core.g gVar) {
        if (this.f46225a == 0 || !this.f46227d) {
            this.f46227d = true;
            DisplayMetrics displayMetrics = new DisplayMetrics();
            ((Activity) context).getWindowManager().getDefaultDisplay().getRealMetrics(displayMetrics);
            int i10 = displayMetrics.widthPixels;
            int i11 = displayMetrics.heightPixels;
            if (i10 > i11) {
                if (b.b()) {
                    this.f46227d = false;
                }
                i11 = i10;
                i10 = i11;
            }
            this.f46225a = i10;
            this.f46226b = i11;
            gVar.a(i10, i11);
        }
    }
}
