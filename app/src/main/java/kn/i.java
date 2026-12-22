package kn;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static i f30230c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Application f30231a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List f30232b = new ArrayList();

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f30233a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Map f30234b = new HashMap();

        public a(String str) {
        }

        public final String b() {
            return this.f30233a;
        }

        public boolean navigation(Activity activity) {
            return i.getInstance().b(activity, this);
        }
    }

    public i(Application application) {
        this.f30231a = application;
    }

    public static i getInstance() {
        return f30230c;
    }

    public static void initialize(Application application) {
        f30230c = new i(application);
    }

    public void addProvider(kn.a aVar) {
        this.f30232b.add(aVar);
    }

    public final boolean b(Activity activity, a aVar) {
        String strB = aVar.b();
        for (kn.a aVar2 : this.f30232b) {
            if (aVar2.match(strB) && aVar2.navigation(activity, strB)) {
                return true;
            }
        }
        return false;
    }

    public a build(String str) {
        return new a(str);
    }

    public Intent createIntent(Context context, String str) {
        if (context == null) {
            return null;
        }
        Iterator it = this.f30232b.iterator();
        while (it.hasNext()) {
            Intent intentCreateIntent = ((kn.a) it.next()).createIntent(context, str);
            if (intentCreateIntent != null) {
                return intentCreateIntent;
            }
        }
        return null;
    }
}
