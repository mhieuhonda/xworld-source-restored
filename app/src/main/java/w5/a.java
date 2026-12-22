package w5;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.NonNull;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Object f47356f = new Object();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static a f47357g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f47358a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f47359b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f47360c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f47361d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Handler f47362e;

    /* JADX INFO: renamed from: w5.a$a, reason: collision with other inner class name */
    public class HandlerC0701a extends Handler {
        public HandlerC0701a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what != 1) {
                super.handleMessage(message);
            } else {
                a.this.a();
            }
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Intent f47364a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ArrayList f47365b;

        public b(Intent intent, ArrayList arrayList) {
            this.f47364a = intent;
            this.f47365b = arrayList;
        }
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final IntentFilter f47366a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final BroadcastReceiver f47367b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f47368c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f47369d;

        public c(IntentFilter intentFilter, BroadcastReceiver broadcastReceiver) {
            this.f47366a = intentFilter;
            this.f47367b = broadcastReceiver;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder(128);
            sb2.append("Receiver{");
            sb2.append(this.f47367b);
            sb2.append(" filter=");
            sb2.append(this.f47366a);
            if (this.f47369d) {
                sb2.append(" DEAD");
            }
            sb2.append("}");
            return sb2.toString();
        }
    }

    public a(Context context) {
        this.f47358a = context;
        this.f47362e = new HandlerC0701a(context.getMainLooper());
    }

    @NonNull
    public static a getInstance(@NonNull Context context) {
        a aVar;
        synchronized (f47356f) {
            try {
                if (f47357g == null) {
                    f47357g = new a(context.getApplicationContext());
                }
                aVar = f47357g;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return aVar;
    }

    public void a() {
        int size;
        b[] bVarArr;
        while (true) {
            synchronized (this.f47359b) {
                try {
                    size = this.f47361d.size();
                    if (size <= 0) {
                        return;
                    }
                    bVarArr = new b[size];
                    this.f47361d.toArray(bVarArr);
                    this.f47361d.clear();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            for (int i10 = 0; i10 < size; i10++) {
                b bVar = bVarArr[i10];
                int size2 = bVar.f47365b.size();
                for (int i11 = 0; i11 < size2; i11++) {
                    c cVar = (c) bVar.f47365b.get(i11);
                    if (!cVar.f47369d) {
                        cVar.f47367b.onReceive(this.f47358a, bVar.f47364a);
                    }
                }
            }
        }
    }

    public void registerReceiver(@NonNull BroadcastReceiver broadcastReceiver, @NonNull IntentFilter intentFilter) {
        synchronized (this.f47359b) {
            try {
                c cVar = new c(intentFilter, broadcastReceiver);
                ArrayList arrayList = (ArrayList) this.f47359b.get(broadcastReceiver);
                if (arrayList == null) {
                    arrayList = new ArrayList(1);
                    this.f47359b.put(broadcastReceiver, arrayList);
                }
                arrayList.add(cVar);
                for (int i10 = 0; i10 < intentFilter.countActions(); i10++) {
                    String action = intentFilter.getAction(i10);
                    ArrayList arrayList2 = (ArrayList) this.f47360c.get(action);
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList(1);
                        this.f47360c.put(action, arrayList2);
                    }
                    arrayList2.add(cVar);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public boolean sendBroadcast(@NonNull Intent intent) {
        int iMatch;
        synchronized (this.f47359b) {
            try {
                String action = intent.getAction();
                String strResolveTypeIfNeeded = intent.resolveTypeIfNeeded(this.f47358a.getContentResolver());
                Uri data = intent.getData();
                String scheme = intent.getScheme();
                Set<String> categories = intent.getCategories();
                boolean z10 = (intent.getFlags() & 8) != 0;
                if (z10) {
                    intent.toString();
                }
                ArrayList arrayList = (ArrayList) this.f47360c.get(intent.getAction());
                if (arrayList != null) {
                    if (z10) {
                        arrayList.toString();
                    }
                    ArrayList arrayList2 = null;
                    for (int i10 = 0; i10 < arrayList.size(); i10++) {
                        c cVar = (c) arrayList.get(i10);
                        if (z10) {
                            Objects.toString(cVar.f47366a);
                        }
                        if (!cVar.f47368c && (iMatch = cVar.f47366a.match(action, strResolveTypeIfNeeded, scheme, data, categories, "LocalBroadcastManager")) >= 0) {
                            if (z10) {
                                Integer.toHexString(iMatch);
                            }
                            if (arrayList2 == null) {
                                arrayList2 = new ArrayList();
                            }
                            arrayList2.add(cVar);
                            cVar.f47368c = true;
                        }
                    }
                    if (arrayList2 != null) {
                        for (int i11 = 0; i11 < arrayList2.size(); i11++) {
                            ((c) arrayList2.get(i11)).f47368c = false;
                        }
                        this.f47361d.add(new b(intent, arrayList2));
                        if (!this.f47362e.hasMessages(1)) {
                            this.f47362e.sendEmptyMessage(1);
                        }
                        return true;
                    }
                }
                return false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void sendBroadcastSync(@NonNull Intent intent) {
        if (sendBroadcast(intent)) {
            a();
        }
    }

    public void unregisterReceiver(@NonNull BroadcastReceiver broadcastReceiver) {
        synchronized (this.f47359b) {
            try {
                ArrayList arrayList = (ArrayList) this.f47359b.remove(broadcastReceiver);
                if (arrayList == null) {
                    return;
                }
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    c cVar = (c) arrayList.get(size);
                    cVar.f47369d = true;
                    for (int i10 = 0; i10 < cVar.f47366a.countActions(); i10++) {
                        String action = cVar.f47366a.getAction(i10);
                        ArrayList arrayList2 = (ArrayList) this.f47360c.get(action);
                        if (arrayList2 != null) {
                            for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
                                c cVar2 = (c) arrayList2.get(size2);
                                if (cVar2.f47367b == broadcastReceiver) {
                                    cVar2.f47369d = true;
                                    arrayList2.remove(size2);
                                }
                            }
                            if (arrayList2.size() <= 0) {
                                this.f47360c.remove(action);
                            }
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
