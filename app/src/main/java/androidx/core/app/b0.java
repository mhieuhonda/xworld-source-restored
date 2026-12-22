package androidx.core.app;

import android.app.Notification;
import android.app.PendingIntent;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import androidx.core.app.v;
import androidx.core.graphics.drawable.IconCompat;
import com.facebook.bolts.AppLinks;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public abstract class b0 {
    public static final String TAG = "NotificationCompat";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Field f12238b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f12239c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Field f12241e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static Field f12242f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static Field f12243g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static Field f12244h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static boolean f12245i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f12237a = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Object f12240d = new Object();

    public static boolean a() {
        if (f12245i) {
            return false;
        }
        try {
            if (f12241e == null) {
                Class<?> cls = Class.forName("android.app.Notification$Action");
                f12242f = cls.getDeclaredField("icon");
                f12243g = cls.getDeclaredField("title");
                f12244h = cls.getDeclaredField("actionIntent");
                Field declaredField = Notification.class.getDeclaredField("actions");
                f12241e = declaredField;
                declaredField.setAccessible(true);
            }
        } catch (ClassNotFoundException e10) {
            Log.e(TAG, "Unable to access notification actions", e10);
            f12245i = true;
        } catch (NoSuchFieldException e11) {
            Log.e(TAG, "Unable to access notification actions", e11);
            f12245i = true;
        }
        return !f12245i;
    }

    public static m0 b(Bundle bundle) {
        ArrayList<String> stringArrayList = bundle.getStringArrayList("allowedDataTypes");
        HashSet hashSet = new HashSet();
        if (stringArrayList != null) {
            Iterator<String> it = stringArrayList.iterator();
            while (it.hasNext()) {
                hashSet.add(it.next());
            }
        }
        return new m0(bundle.getString("resultKey"), bundle.getCharSequence("label"), bundle.getCharSequenceArray("choices"), bundle.getBoolean("allowFreeFormInput"), 0, bundle.getBundle(AppLinks.KEY_NAME_EXTRAS), hashSet);
    }

    public static SparseArray<Bundle> buildActionExtrasMap(List<Bundle> list) {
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

    public static m0[] c(Bundle[] bundleArr) {
        if (bundleArr == null) {
            return null;
        }
        m0[] m0VarArr = new m0[bundleArr.length];
        for (int i10 = 0; i10 < bundleArr.length; i10++) {
            m0VarArr[i10] = b(bundleArr[i10]);
        }
        return m0VarArr;
    }

    public static v.b d(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle(AppLinks.KEY_NAME_EXTRAS);
        return new v.b(bundle.getInt("icon"), bundle.getCharSequence("title"), (PendingIntent) bundle.getParcelable("actionIntent"), bundle.getBundle(AppLinks.KEY_NAME_EXTRAS), c(f(bundle, "remoteInputs")), c(f(bundle, "dataOnlyRemoteInputs")), bundle2 != null ? bundle2.getBoolean("android.support.allowGeneratedReplies", false) : false, bundle.getInt("semanticAction"), bundle.getBoolean("showsUserInterface"), false, false);
    }

    public static Object[] e(Notification notification) {
        synchronized (f12240d) {
            if (!a()) {
                return null;
            }
            try {
                return (Object[]) f12241e.get(notification);
            } catch (IllegalAccessException e10) {
                Log.e(TAG, "Unable to access notification actions", e10);
                f12245i = true;
                return null;
            }
        }
    }

    public static Bundle[] f(Bundle bundle, String str) {
        Parcelable[] parcelableArray = bundle.getParcelableArray(str);
        if ((parcelableArray instanceof Bundle[]) || parcelableArray == null) {
            return (Bundle[]) parcelableArray;
        }
        Bundle[] bundleArr = (Bundle[]) Arrays.copyOf(parcelableArray, parcelableArray.length, Bundle[].class);
        bundle.putParcelableArray(str, bundleArr);
        return bundleArr;
    }

    public static Bundle g(v.b bVar) {
        Bundle bundle = new Bundle();
        IconCompat iconCompat = bVar.getIconCompat();
        bundle.putInt("icon", iconCompat != null ? iconCompat.getResId() : 0);
        bundle.putCharSequence("title", bVar.getTitle());
        bundle.putParcelable("actionIntent", bVar.getActionIntent());
        Bundle bundle2 = bVar.getExtras() != null ? new Bundle(bVar.getExtras()) : new Bundle();
        bundle2.putBoolean("android.support.allowGeneratedReplies", bVar.getAllowGeneratedReplies());
        bundle.putBundle(AppLinks.KEY_NAME_EXTRAS, bundle2);
        bundle.putParcelableArray("remoteInputs", i(bVar.getRemoteInputs()));
        bundle.putBoolean("showsUserInterface", bVar.getShowsUserInterface());
        bundle.putInt("semanticAction", bVar.getSemanticAction());
        return bundle;
    }

    public static v.b getAction(Notification notification, int i10) {
        SparseArray sparseParcelableArray;
        synchronized (f12240d) {
            try {
                try {
                    Object[] objArrE = e(notification);
                    if (objArrE != null) {
                        Object obj = objArrE[i10];
                        Bundle extras = getExtras(notification);
                        return readAction(f12242f.getInt(obj), (CharSequence) f12243g.get(obj), (PendingIntent) f12244h.get(obj), (extras == null || (sparseParcelableArray = extras.getSparseParcelableArray("android.support.actionExtras")) == null) ? null : (Bundle) sparseParcelableArray.get(i10));
                    }
                } catch (IllegalAccessException e10) {
                    Log.e(TAG, "Unable to access notification actions", e10);
                    f12245i = true;
                }
                return null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static int getActionCount(Notification notification) {
        int length;
        synchronized (f12240d) {
            try {
                Object[] objArrE = e(notification);
                length = objArrE != null ? objArrE.length : 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return length;
    }

    public static Bundle getExtras(Notification notification) {
        synchronized (f12237a) {
            if (f12239c) {
                return null;
            }
            try {
                if (f12238b == null) {
                    Field declaredField = Notification.class.getDeclaredField(AppLinks.KEY_NAME_EXTRAS);
                    if (!Bundle.class.isAssignableFrom(declaredField.getType())) {
                        Log.e(TAG, "Notification.extras field is not of type Bundle");
                        f12239c = true;
                        return null;
                    }
                    declaredField.setAccessible(true);
                    f12238b = declaredField;
                }
                Bundle bundle = (Bundle) f12238b.get(notification);
                if (bundle == null) {
                    bundle = new Bundle();
                    f12238b.set(notification, bundle);
                }
                return bundle;
            } catch (IllegalAccessException e10) {
                Log.e(TAG, "Unable to access notification extras", e10);
                f12239c = true;
                return null;
            } catch (NoSuchFieldException e11) {
                Log.e(TAG, "Unable to access notification extras", e11);
                f12239c = true;
                return null;
            }
        }
    }

    public static Bundle h(m0 m0Var) {
        Bundle bundle = new Bundle();
        bundle.putString("resultKey", m0Var.getResultKey());
        bundle.putCharSequence("label", m0Var.getLabel());
        bundle.putCharSequenceArray("choices", m0Var.getChoices());
        bundle.putBoolean("allowFreeFormInput", m0Var.getAllowFreeFormInput());
        bundle.putBundle(AppLinks.KEY_NAME_EXTRAS, m0Var.getExtras());
        Set<String> allowedDataTypes = m0Var.getAllowedDataTypes();
        if (allowedDataTypes != null && !allowedDataTypes.isEmpty()) {
            ArrayList<String> arrayList = new ArrayList<>(allowedDataTypes.size());
            Iterator<String> it = allowedDataTypes.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
            bundle.putStringArrayList("allowedDataTypes", arrayList);
        }
        return bundle;
    }

    public static Bundle[] i(m0[] m0VarArr) {
        if (m0VarArr == null) {
            return null;
        }
        Bundle[] bundleArr = new Bundle[m0VarArr.length];
        for (int i10 = 0; i10 < m0VarArr.length; i10++) {
            bundleArr[i10] = h(m0VarArr[i10]);
        }
        return bundleArr;
    }

    public static v.b readAction(int i10, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle) {
        boolean z10;
        m0[] m0VarArr;
        m0[] m0VarArr2;
        if (bundle != null) {
            m0[] m0VarArrC = c(f(bundle, "android.support.remoteInputs"));
            m0[] m0VarArrC2 = c(f(bundle, "android.support.dataRemoteInputs"));
            z10 = bundle.getBoolean("android.support.allowGeneratedReplies");
            m0VarArr = m0VarArrC;
            m0VarArr2 = m0VarArrC2;
        } else {
            z10 = false;
            m0VarArr = null;
            m0VarArr2 = null;
        }
        return new v.b(i10, charSequence, pendingIntent, bundle, m0VarArr, m0VarArr2, z10, 0, true, false, false);
    }

    public static Bundle writeActionAndGetExtras(Notification.Builder builder, v.b bVar) {
        IconCompat iconCompat = bVar.getIconCompat();
        builder.addAction(iconCompat != null ? iconCompat.getResId() : 0, bVar.getTitle(), bVar.getActionIntent());
        Bundle bundle = new Bundle(bVar.getExtras());
        if (bVar.getRemoteInputs() != null) {
            bundle.putParcelableArray("android.support.remoteInputs", i(bVar.getRemoteInputs()));
        }
        if (bVar.getDataOnlyRemoteInputs() != null) {
            bundle.putParcelableArray("android.support.dataRemoteInputs", i(bVar.getDataOnlyRemoteInputs()));
        }
        bundle.putBoolean("android.support.allowGeneratedReplies", bVar.getAllowGeneratedReplies());
        return bundle;
    }
}
