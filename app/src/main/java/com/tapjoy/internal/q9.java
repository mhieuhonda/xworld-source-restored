package com.tapjoy.internal;

import android.app.Notification;
import android.os.Bundle;
import android.util.Log;
import android.util.SparseArray;
import com.facebook.bolts.AppLinks;
import java.lang.reflect.Field;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class q9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f23115a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Field f23116b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f23117c;

    public static SparseArray<Bundle> a(List<Bundle> list) {
        int size = list.size();
        SparseArray<Bundle> sparseArray = null;
        for (int i10 = 0; i10 < size; i10++) {
            Bundle bundle = list.get(i10);
            if (bundle != null) {
                if (sparseArray == null) {
                    sparseArray = new SparseArray<>();
                }
                sparseArray.put(i10, bundle);
            }
        }
        return sparseArray;
    }

    public static Bundle a(Notification notification) {
        synchronized (f23115a) {
            if (f23117c) {
                return null;
            }
            try {
                if (f23116b == null) {
                    Field declaredField = Notification.class.getDeclaredField(AppLinks.KEY_NAME_EXTRAS);
                    if (!Bundle.class.isAssignableFrom(declaredField.getType())) {
                        Log.e(androidx.core.app.b0.TAG, "Notification.extras field is not of type Bundle");
                        f23117c = true;
                        return null;
                    }
                    declaredField.setAccessible(true);
                    f23116b = declaredField;
                }
                Bundle bundle = (Bundle) f23116b.get(notification);
                if (bundle == null) {
                    bundle = new Bundle();
                    f23116b.set(notification, bundle);
                }
                return bundle;
            } catch (IllegalAccessException e10) {
                Log.e(androidx.core.app.b0.TAG, "Unable to access notification extras", e10);
                f23117c = true;
                return null;
            } catch (NoSuchFieldException e11) {
                Log.e(androidx.core.app.b0.TAG, "Unable to access notification extras", e11);
                f23117c = true;
                return null;
            }
        }
    }

    public static Bundle[] a(r9[] r9VarArr) {
        if (r9VarArr == null) {
            return null;
        }
        Bundle[] bundleArr = new Bundle[r9VarArr.length];
        if (r9VarArr.length <= 0) {
            return bundleArr;
        }
        r9 r9Var = r9VarArr[0];
        new Bundle();
        throw null;
    }

    public static Bundle a(Notification.Builder builder, l9 l9Var) {
        builder.addAction(l9Var.f22902e, l9Var.f22903f, l9Var.f22904g);
        Bundle bundle = new Bundle(l9Var.f22898a);
        r9[] r9VarArr = l9Var.f22899b;
        if (r9VarArr != null) {
            bundle.putParcelableArray("android.support.remoteInputs", a(r9VarArr));
        }
        r9[] r9VarArr2 = l9Var.f22900c;
        if (r9VarArr2 != null) {
            bundle.putParcelableArray("android.support.dataRemoteInputs", a(r9VarArr2));
        }
        bundle.putBoolean("android.support.allowGeneratedReplies", l9Var.f22901d);
        return bundle;
    }
}
