package androidx.appcompat.widget;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.database.DataSetObservable;
import android.os.AsyncTask;
import android.text.TextUtils;
import android.util.Log;
import android.util.Xml;
import j$.util.DesugarCollections;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public class b extends DataSetObservable {
    public static final String DEFAULT_HISTORY_FILE_NAME = "activity_choser_model_history.xml";
    public static final int DEFAULT_HISTORY_MAX_LENGTH = 50;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final String f1346m = "b";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final Object f1347n = new Object();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final Map f1348o = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Context f1352d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f1353e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Intent f1354f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f1349a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f1350b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f1351c = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public c f1355g = new d();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f1356h = 50;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f1357i = true;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f1358j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f1359k = true;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f1360l = false;

    public interface a {
        void setActivityChooserModel(b bVar);
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.b$b, reason: collision with other inner class name */
    public static final class C0013b implements Comparable {
        public final ResolveInfo resolveInfo;
        public float weight;

        public C0013b(ResolveInfo resolveInfo) {
            this.resolveInfo = resolveInfo;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return obj != null && C0013b.class == obj.getClass() && Float.floatToIntBits(this.weight) == Float.floatToIntBits(((C0013b) obj).weight);
        }

        public int hashCode() {
            return Float.floatToIntBits(this.weight) + 31;
        }

        public String toString() {
            return "[resolveInfo:" + this.resolveInfo.toString() + "; weight:" + new BigDecimal(this.weight) + "]";
        }

        @Override // java.lang.Comparable
        public int compareTo(C0013b c0013b) {
            return Float.floatToIntBits(c0013b.weight) - Float.floatToIntBits(this.weight);
        }
    }

    public interface c {
        void sort(Intent intent, List<C0013b> list, List<e> list2);
    }

    public static final class d implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Map f1361a = new HashMap();

        @Override // androidx.appcompat.widget.b.c
        public void sort(Intent intent, List<C0013b> list, List<e> list2) {
            Map map = this.f1361a;
            map.clear();
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                C0013b c0013b = list.get(i10);
                c0013b.weight = 0.0f;
                ActivityInfo activityInfo = c0013b.resolveInfo.activityInfo;
                map.put(new ComponentName(activityInfo.packageName, activityInfo.name), c0013b);
            }
            float f10 = 1.0f;
            for (int size2 = list2.size() - 1; size2 >= 0; size2--) {
                e eVar = list2.get(size2);
                C0013b c0013b2 = (C0013b) map.get(eVar.activity);
                if (c0013b2 != null) {
                    c0013b2.weight += eVar.weight * f10;
                    f10 *= 0.95f;
                }
            }
            Collections.sort(list);
        }
    }

    public static final class e {
        public final ComponentName activity;
        public final long time;
        public final float weight;

        public e(String str, long j10, float f10) {
            this(ComponentName.unflattenFromString(str), j10, f10);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || e.class != obj.getClass()) {
                return false;
            }
            e eVar = (e) obj;
            ComponentName componentName = this.activity;
            if (componentName == null) {
                if (eVar.activity != null) {
                    return false;
                }
            } else if (!componentName.equals(eVar.activity)) {
                return false;
            }
            return this.time == eVar.time && Float.floatToIntBits(this.weight) == Float.floatToIntBits(eVar.weight);
        }

        public int hashCode() {
            ComponentName componentName = this.activity;
            int iHashCode = componentName == null ? 0 : componentName.hashCode();
            long j10 = this.time;
            return ((((iHashCode + 31) * 31) + ((int) (j10 ^ (j10 >>> 32)))) * 31) + Float.floatToIntBits(this.weight);
        }

        public String toString() {
            return "[; activity:" + this.activity + "; time:" + this.time + "; weight:" + new BigDecimal(this.weight) + "]";
        }

        public e(ComponentName componentName, long j10, float f10) {
            this.activity = componentName;
            this.time = j10;
            this.weight = f10;
        }
    }

    public interface f {
    }

    public final class g extends AsyncTask {
        public g() {
        }

        /* JADX WARN: Removed duplicated region for block: B:44:0x0076 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        @Override // android.os.AsyncTask
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public java.lang.Void doInBackground(java.lang.Object... r15) {
            /*
                Method dump skipped, instruction units count: 248
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.b.g.doInBackground(java.lang.Object[]):java.lang.Void");
        }
    }

    public b(Context context, String str) {
        this.f1352d = context.getApplicationContext();
        if (TextUtils.isEmpty(str) || str.endsWith(".xml")) {
            this.f1353e = str;
            return;
        }
        this.f1353e = str + ".xml";
    }

    public static b get(Context context, String str) {
        b bVar;
        synchronized (f1347n) {
            try {
                Map map = f1348o;
                bVar = (b) map.get(str);
                if (bVar == null) {
                    bVar = new b(context, str);
                    map.put(str, bVar);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return bVar;
    }

    public final boolean a(e eVar) {
        boolean zAdd = this.f1351c.add(eVar);
        if (zAdd) {
            this.f1359k = true;
            e();
            d();
            h();
            notifyChanged();
        }
        return zAdd;
    }

    public final void b() {
        boolean zC = c() | f();
        e();
        if (zC) {
            h();
            notifyChanged();
        }
    }

    public final boolean c() {
        if (!this.f1360l || this.f1354f == null) {
            return false;
        }
        this.f1360l = false;
        this.f1350b.clear();
        List<ResolveInfo> listQueryIntentActivities = this.f1352d.getPackageManager().queryIntentActivities(this.f1354f, 0);
        int size = listQueryIntentActivities.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f1350b.add(new C0013b(listQueryIntentActivities.get(i10)));
        }
        return true;
    }

    public Intent chooseActivity(int i10) {
        synchronized (this.f1349a) {
            try {
                if (this.f1354f == null) {
                    return null;
                }
                b();
                ActivityInfo activityInfo = ((C0013b) this.f1350b.get(i10)).resolveInfo.activityInfo;
                ComponentName componentName = new ComponentName(activityInfo.packageName, activityInfo.name);
                Intent intent = new Intent(this.f1354f);
                intent.setComponent(componentName);
                a(new e(componentName, System.currentTimeMillis(), 1.0f));
                return intent;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void d() {
        if (!this.f1358j) {
            throw new IllegalStateException("No preceding call to #readHistoricalData");
        }
        if (this.f1359k) {
            this.f1359k = false;
            if (TextUtils.isEmpty(this.f1353e)) {
                return;
            }
            new g().executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new ArrayList(this.f1351c), this.f1353e);
        }
    }

    public final void e() {
        int size = this.f1351c.size() - this.f1356h;
        if (size <= 0) {
            return;
        }
        this.f1359k = true;
        for (int i10 = 0; i10 < size; i10++) {
        }
    }

    public final boolean f() throws IOException {
        if (!this.f1357i || !this.f1359k || TextUtils.isEmpty(this.f1353e)) {
            return false;
        }
        this.f1357i = false;
        this.f1358j = true;
        g();
        return true;
    }

    public final void g() throws IOException {
        try {
            FileInputStream fileInputStreamOpenFileInput = this.f1352d.openFileInput(this.f1353e);
            try {
                try {
                    XmlPullParser xmlPullParserNewPullParser = Xml.newPullParser();
                    xmlPullParserNewPullParser.setInput(fileInputStreamOpenFileInput, "UTF-8");
                    for (int next = 0; next != 1 && next != 2; next = xmlPullParserNewPullParser.next()) {
                    }
                    if (!"historical-records".equals(xmlPullParserNewPullParser.getName())) {
                        throw new XmlPullParserException("Share records file does not start with historical-records tag.");
                    }
                    List list = this.f1351c;
                    list.clear();
                    while (true) {
                        int next2 = xmlPullParserNewPullParser.next();
                        if (next2 == 1) {
                            if (fileInputStreamOpenFileInput != null) {
                                fileInputStreamOpenFileInput.close();
                                return;
                            }
                            return;
                        } else if (next2 != 3 && next2 != 4) {
                            if (!"historical-record".equals(xmlPullParserNewPullParser.getName())) {
                                throw new XmlPullParserException("Share records file not well-formed.");
                            }
                            list.add(new e(xmlPullParserNewPullParser.getAttributeValue(null, "activity"), Long.parseLong(xmlPullParserNewPullParser.getAttributeValue(null, "time")), Float.parseFloat(xmlPullParserNewPullParser.getAttributeValue(null, "weight"))));
                        }
                    }
                } catch (IOException e10) {
                    Log.e(f1346m, "Error reading historical recrod file: " + this.f1353e, e10);
                    if (fileInputStreamOpenFileInput == null) {
                        return;
                    }
                    fileInputStreamOpenFileInput.close();
                } catch (XmlPullParserException e11) {
                    Log.e(f1346m, "Error reading historical recrod file: " + this.f1353e, e11);
                    if (fileInputStreamOpenFileInput == null) {
                        return;
                    }
                    fileInputStreamOpenFileInput.close();
                }
            } catch (Throwable th2) {
                if (fileInputStreamOpenFileInput != null) {
                    try {
                        fileInputStreamOpenFileInput.close();
                    } catch (IOException unused) {
                    }
                }
                throw th2;
            }
        } catch (FileNotFoundException | IOException unused2) {
        }
    }

    public ResolveInfo getActivity(int i10) {
        ResolveInfo resolveInfo;
        synchronized (this.f1349a) {
            b();
            resolveInfo = ((C0013b) this.f1350b.get(i10)).resolveInfo;
        }
        return resolveInfo;
    }

    public int getActivityCount() {
        int size;
        synchronized (this.f1349a) {
            b();
            size = this.f1350b.size();
        }
        return size;
    }

    public int getActivityIndex(ResolveInfo resolveInfo) {
        synchronized (this.f1349a) {
            try {
                b();
                List list = this.f1350b;
                int size = list.size();
                for (int i10 = 0; i10 < size; i10++) {
                    if (((C0013b) list.get(i10)).resolveInfo == resolveInfo) {
                        return i10;
                    }
                }
                return -1;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public ResolveInfo getDefaultActivity() {
        synchronized (this.f1349a) {
            try {
                b();
                if (this.f1350b.isEmpty()) {
                    return null;
                }
                return ((C0013b) this.f1350b.get(0)).resolveInfo;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public int getHistoryMaxSize() {
        int i10;
        synchronized (this.f1349a) {
            i10 = this.f1356h;
        }
        return i10;
    }

    public int getHistorySize() {
        int size;
        synchronized (this.f1349a) {
            b();
            size = this.f1351c.size();
        }
        return size;
    }

    public Intent getIntent() {
        Intent intent;
        synchronized (this.f1349a) {
            intent = this.f1354f;
        }
        return intent;
    }

    public final boolean h() {
        if (this.f1355g == null || this.f1354f == null || this.f1350b.isEmpty() || this.f1351c.isEmpty()) {
            return false;
        }
        this.f1355g.sort(this.f1354f, this.f1350b, DesugarCollections.unmodifiableList(this.f1351c));
        return true;
    }

    public void setActivitySorter(c cVar) {
        synchronized (this.f1349a) {
            try {
                if (this.f1355g == cVar) {
                    return;
                }
                this.f1355g = cVar;
                if (h()) {
                    notifyChanged();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void setDefaultActivity(int i10) {
        synchronized (this.f1349a) {
            try {
                b();
                C0013b c0013b = (C0013b) this.f1350b.get(i10);
                C0013b c0013b2 = (C0013b) this.f1350b.get(0);
                float f10 = c0013b2 != null ? (c0013b2.weight - c0013b.weight) + 5.0f : 1.0f;
                ActivityInfo activityInfo = c0013b.resolveInfo.activityInfo;
                a(new e(new ComponentName(activityInfo.packageName, activityInfo.name), System.currentTimeMillis(), f10));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void setHistoryMaxSize(int i10) {
        synchronized (this.f1349a) {
            try {
                if (this.f1356h == i10) {
                    return;
                }
                this.f1356h = i10;
                e();
                if (h()) {
                    notifyChanged();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void setIntent(Intent intent) {
        synchronized (this.f1349a) {
            try {
                if (this.f1354f == intent) {
                    return;
                }
                this.f1354f = intent;
                this.f1360l = true;
                b();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void setOnChooseActivityListener(f fVar) {
        synchronized (this.f1349a) {
        }
    }
}
