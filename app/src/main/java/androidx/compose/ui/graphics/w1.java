package androidx.compose.ui.graphics;

import android.annotation.SuppressLint;
import android.graphics.Canvas;
import android.os.Build;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class w1 {

    @NotNull
    public static final w1 INSTANCE = new w1();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Method f9089a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Method f9090b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f9091c;

    @SuppressLint({"SoonBlockedPrivateApi"})
    public final void enableZ(@NotNull Canvas canvas, boolean z10) {
        Method method;
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 29) {
            z1.INSTANCE.enableZ(canvas, z10);
            return;
        }
        if (!f9091c) {
            try {
                if (i10 == 28) {
                    Method declaredMethod = Class.class.getDeclaredMethod("getDeclaredMethod", String.class, new Class[0].getClass());
                    f9089a = (Method) declaredMethod.invoke(Canvas.class, "insertReorderBarrier", new Class[0]);
                    f9090b = (Method) declaredMethod.invoke(Canvas.class, "insertInorderBarrier", new Class[0]);
                } else {
                    f9089a = Canvas.class.getDeclaredMethod("insertReorderBarrier", null);
                    f9090b = Canvas.class.getDeclaredMethod("insertInorderBarrier", null);
                }
                Method method2 = f9089a;
                if (method2 != null) {
                    method2.setAccessible(true);
                }
                Method method3 = f9090b;
                if (method3 != null) {
                    method3.setAccessible(true);
                }
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            }
            f9091c = true;
        }
        if (z10) {
            try {
                Method method4 = f9089a;
                if (method4 != null) {
                    Intrinsics.checkNotNull(method4);
                    method4.invoke(canvas, null);
                }
            } catch (IllegalAccessException | InvocationTargetException unused2) {
                return;
            }
        }
        if (z10 || (method = f9090b) == null) {
            return;
        }
        Intrinsics.checkNotNull(method);
        method.invoke(canvas, null);
    }
}
