package eo;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.AsyncTask;
import android.util.Log;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Currency;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import ru.ok.android.sdk.OkRequestMode;

/* JADX INFO: loaded from: classes8.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Queue f24585a = new ConcurrentLinkedQueue();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SharedPreferences f24586b;

    /* JADX INFO: renamed from: eo.b$b, reason: collision with other inner class name */
    public class C0357b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f24587a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f24588b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f24589c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f24590d;

        public C0357b() {
        }

        public static /* synthetic */ int i(C0357b c0357b) {
            int i10 = c0357b.f24590d;
            c0357b.f24590d = i10 + 1;
            return i10;
        }

        public C0357b(String str, String str2, String str3) {
            this.f24587a = str;
            this.f24588b = str2;
            this.f24589c = str3;
        }
    }

    public class c extends AsyncTask {
        public c() {
        }

        @Override // android.os.AsyncTask
        public Void doInBackground(Void... voidArr) {
            HashMap map = new HashMap();
            while (true) {
                C0357b c0357b = (C0357b) b.this.f24585a.peek();
                if (c0357b == null) {
                    return null;
                }
                map.clear();
                map.put("trx_id", c0357b.f24587a);
                map.put("amount", c0357b.f24588b);
                map.put(FirebaseAnalytics.Param.CURRENCY, c0357b.f24589c);
                try {
                } catch (IOException | JSONException e10) {
                    map.toString();
                    e10.getMessage();
                }
                if (new JSONObject(ru.ok.android.sdk.a.getInstance().request("sdk.reportPayment", map, EnumSet.of(OkRequestMode.SIGNED))).optBoolean("result")) {
                    b.this.f24585a.remove();
                    b.this.d();
                } else {
                    C0357b.i(c0357b);
                    if (c0357b.f24590d <= 20) {
                        b.this.d();
                        return null;
                    }
                    Log.w(ru.ok.android.sdk.d.LOG_TAG, "Reporting TRX " + map + " failed " + c0357b.f24590d + " times, cancelling");
                    b.this.f24585a.remove();
                    b.this.d();
                }
            }
        }
    }

    public b(Context context) {
        this.f24586b = context.getSharedPreferences("ok.payment", 0);
    }

    public final List c(String str) {
        ArrayList arrayList = new ArrayList();
        if (str != null && !str.isEmpty()) {
            try {
                JSONArray jSONArray = new JSONArray(str);
                for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i10);
                    C0357b c0357b = new C0357b();
                    c0357b.f24587a = jSONObject.getString("id");
                    c0357b.f24588b = jSONObject.getString("amount");
                    c0357b.f24589c = jSONObject.getString(FirebaseAnalytics.Param.CURRENCY);
                    c0357b.f24590d = jSONObject.optInt("tries");
                    arrayList.add(c0357b);
                }
            } catch (JSONException e10) {
                Log.e(ru.ok.android.sdk.d.LOG_TAG, "Reading TRX queue from " + str + ": " + e10.getMessage(), e10);
            }
        }
        return arrayList;
    }

    public final void d() {
        SharedPreferences.Editor editorEdit = this.f24586b.edit();
        editorEdit.putString("queue", e());
        editorEdit.apply();
    }

    public final String e() {
        JSONArray jSONArray = new JSONArray();
        try {
            for (C0357b c0357b : this.f24585a) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("id", c0357b.f24587a);
                jSONObject.put("amount", c0357b.f24588b);
                jSONObject.put(FirebaseAnalytics.Param.CURRENCY, c0357b.f24589c);
                if (c0357b.f24590d > 0) {
                    jSONObject.put("tries", c0357b.f24590d);
                }
                jSONArray.put(jSONObject);
            }
        } catch (JSONException e10) {
            Log.e(ru.ok.android.sdk.d.LOG_TAG, "Writing transactions queue: " + e10.getMessage(), e10);
        }
        return jSONArray.toString();
    }

    public final void f() {
        if (this.f24585a.isEmpty()) {
            return;
        }
        new c().execute(new Void[0]);
    }

    public void init() {
        this.f24585a.clear();
        this.f24585a.addAll(c(this.f24586b.getString("queue", null)));
        f();
    }

    public void report(String str, String str2, Currency currency) {
        this.f24585a.offer(new C0357b(str, str2, currency.getCurrencyCode()));
        d();
        f();
    }
}
