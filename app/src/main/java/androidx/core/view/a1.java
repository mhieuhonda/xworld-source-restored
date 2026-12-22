package androidx.core.view;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.os.Build;
import android.view.PointerIcon;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public final class a1 {
    public static final int TYPE_ALIAS = 1010;
    public static final int TYPE_ALL_SCROLL = 1013;
    public static final int TYPE_ARROW = 1000;
    public static final int TYPE_CELL = 1006;
    public static final int TYPE_CONTEXT_MENU = 1001;
    public static final int TYPE_COPY = 1011;
    public static final int TYPE_CROSSHAIR = 1007;
    public static final int TYPE_DEFAULT = 1000;
    public static final int TYPE_GRAB = 1020;
    public static final int TYPE_GRABBING = 1021;
    public static final int TYPE_HAND = 1002;
    public static final int TYPE_HELP = 1003;
    public static final int TYPE_HORIZONTAL_DOUBLE_ARROW = 1014;
    public static final int TYPE_NO_DROP = 1012;
    public static final int TYPE_NULL = 0;
    public static final int TYPE_TEXT = 1008;
    public static final int TYPE_TOP_LEFT_DIAGONAL_DOUBLE_ARROW = 1017;
    public static final int TYPE_TOP_RIGHT_DIAGONAL_DOUBLE_ARROW = 1016;
    public static final int TYPE_VERTICAL_DOUBLE_ARROW = 1015;
    public static final int TYPE_VERTICAL_TEXT = 1009;
    public static final int TYPE_WAIT = 1004;
    public static final int TYPE_ZOOM_IN = 1018;
    public static final int TYPE_ZOOM_OUT = 1019;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PointerIcon f12568a;

    public static class a {
        public static PointerIcon a(Bitmap bitmap, float f10, float f11) {
            return PointerIcon.create(bitmap, f10, f11);
        }

        public static PointerIcon b(Context context, int i10) {
            return PointerIcon.getSystemIcon(context, i10);
        }

        public static PointerIcon c(Resources resources, int i10) {
            return PointerIcon.load(resources, i10);
        }
    }

    public a1(PointerIcon pointerIcon) {
        this.f12568a = pointerIcon;
    }

    @NonNull
    public static a1 create(@NonNull Bitmap bitmap, float f10, float f11) {
        return Build.VERSION.SDK_INT >= 24 ? new a1(a.a(bitmap, f10, f11)) : new a1(null);
    }

    @NonNull
    public static a1 getSystemIcon(@NonNull Context context, int i10) {
        return Build.VERSION.SDK_INT >= 24 ? new a1(a.b(context, i10)) : new a1(null);
    }

    @NonNull
    public static a1 load(@NonNull Resources resources, int i10) {
        return Build.VERSION.SDK_INT >= 24 ? new a1(a.c(resources, i10)) : new a1(null);
    }

    public Object getPointerIcon() {
        return this.f12568a;
    }
}
