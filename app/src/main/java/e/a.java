package e;

import android.app.Application;
import android.text.TextUtils;
import com.facebook.bolts.AppLinks;
import com.tapjoy.TapjoyConstants;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;
import t.h;
import t.j;
import t.k;
import tech.sud.base.utils.Utils;
import vo.e;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: Sudbreak, reason: collision with root package name */
    public Long f24277Sudbreak;
    public Integer Sudcatch;
    public Long Sudclass;
    public Integer Sudconst;

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public String f24279Suddo;
    public Long Sudfinal;
    public Long Sudfloat;
    public Boolean Sudgoto;

    /* JADX INFO: renamed from: Sudif, reason: collision with root package name */
    public String f24280Sudif;
    public Boolean Sudlong;
    public Long Sudshort;
    public Integer Sudthis;
    public e Sudvoid;
    public String Sudint = "";
    public int Sudnew = 0;
    public String Sudtry = "success";
    public String Sudbyte = "";
    public final HashMap Sudelse = new HashMap();
    public final long Sudcase = System.currentTimeMillis();

    /* JADX INFO: renamed from: Sudchar, reason: collision with root package name */
    public final long f24278Sudchar = TimeUnit.NANOSECONDS.toMillis(System.nanoTime());
    public String Sudfor = j.Suddo(UUID.randomUUID().toString());

    public a(String str) {
        this.f24279Suddo = str;
        this.f24280Sudif = c.Suddo(str);
    }

    public static void Suddo(JSONObject jSONObject) throws JSONException {
        Application app2 = Utils.getApp();
        if (app2 == null) {
            jSONObject.put("proxy", "");
            return;
        }
        jSONObject.put("net_type", k.Suddo(app2));
        StringBuilder sb2 = new StringBuilder();
        boolean zSudif = k.Sudif(app2);
        boolean zSudfor = k.Sudfor(app2);
        if (zSudif) {
            sb2.append("proxy");
        }
        if (zSudfor) {
            if (sb2.length() > 0) {
                sb2.append(",");
            }
            sb2.append("vpn");
        }
        jSONObject.put("proxy", sb2.toString());
    }

    public final String toString() {
        Object obj;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("tag", "SudMGP");
            jSONObject.put("app_id", d.c.Sudbyte);
            jSONObject.put("mg_id", this.Sudbyte);
            jSONObject.put("is_test_env", d.c.Sudfor);
            jSONObject.put("env_type", d.c.Sudtry);
            jSONObject.put("sdk_version", "1.6.4.1266");
            jSONObject.put("sdk_version_alias", "v1.6.4.1266-static-beta");
            jSONObject.put("et_is_dynamic", false);
            jSONObject.put("sud_is_dynamic", false);
            jSONObject.put("event", this.f24279Suddo);
            jSONObject.put("event_id", this.f24280Sudif);
            jSONObject.put("trace_id", d.c.Sudelse);
            String str = this.Sudbyte;
            String str2 = c.f24283Suddo;
            if (TextUtils.isEmpty(str) || (obj = (String) c.Sudint.get(str)) == null) {
                obj = "";
            }
            jSONObject.put("span_id", obj);
            jSONObject.put("request_id", this.Sudfor);
            jSONObject.put("user_id", c.f24283Suddo);
            jSONObject.put("platform", 2);
            jSONObject.put("bundle_id", d.c.Sudif());
            jSONObject.put("start_timestamp", this.Sudcase);
            jSONObject.put("end_timestamp", System.currentTimeMillis());
            long millis = TimeUnit.NANOSECONDS.toMillis(System.nanoTime()) - this.f24278Sudchar;
            Long l10 = this.f24277Sudbreak;
            long jLongValue = 0;
            long jLongValue2 = millis - (l10 == null ? 0L : l10.longValue());
            Long l11 = this.Sudshort;
            if (l11 != null) {
                jLongValue = l11.longValue();
            }
            jSONObject.put("cost_time", jLongValue2 - jLongValue);
            JSONObject jSONObject2 = new JSONObject();
            for (Map.Entry entry : this.Sudelse.entrySet()) {
                jSONObject2.put((String) entry.getKey(), entry.getValue());
            }
            jSONObject2.put("ret_msg", this.Sudtry);
            jSONObject2.put("ret_code", this.Sudnew);
            jSONObject2.put("resp", this.Sudint);
            jSONObject.put(AppLinks.KEY_NAME_EXTRAS, jSONObject2);
            jSONObject.put("ret_code", this.Sudnew);
            jSONObject.put("ret_msg", this.Sudtry);
            Suddo(jSONObject);
            jSONObject.put("device_brand", h.Suddo());
            jSONObject.put(TapjoyConstants.TJC_DEVICE_OS_VERSION_NAME, h.Sudif());
            jSONObject.put("device_id", h.Sudfor());
            Object obj2 = this.Sudgoto;
            if (obj2 != null) {
                jSONObject.put("local_pkg", obj2);
            }
            Object obj3 = this.Sudlong;
            if (obj3 != null) {
                jSONObject.put("local_core", obj3);
            }
            if (this.Sudvoid != null) {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("dns", this.Sudvoid.f47228Suddo);
                jSONObject3.put("secure_connect", this.Sudvoid.Sudfor);
                jSONObject3.put("connect", this.Sudvoid.f47229Sudif);
                jSONObject3.put("request", this.Sudvoid.Sudint);
                jSONObject3.put("response", this.Sudvoid.Sudnew);
                jSONObject3.put("chain_reuse", this.Sudvoid.Sudbyte);
                jSONObject3.put("server_response", this.Sudvoid.Sudtry);
                jSONObject2.put("cost_time_detail", jSONObject3);
            }
            Object obj4 = this.Sudthis;
            if (obj4 != null) {
                jSONObject.put("timeout_code", obj4);
            }
            Object obj5 = this.f24277Sudbreak;
            if (obj5 != null) {
                jSONObject.put("pause_cost_time", obj5);
            }
            Object obj6 = this.Sudcatch;
            if (obj6 != null) {
                jSONObject.put("last_percent", obj6);
            }
            Object obj7 = this.Sudclass;
            if (obj7 != null) {
                jSONObject.put("last_wait_timestamp", obj7);
            }
            Object obj8 = this.Sudconst;
            if (obj8 != null) {
                jSONObject.put("is_background", obj8);
            }
            Object obj9 = this.Sudfinal;
            if (obj9 != null) {
                jSONObject.put("total_space", obj9);
            }
            Object obj10 = this.Sudfloat;
            if (obj10 != null) {
                jSONObject.put("free_space", obj10);
            }
            return jSONObject.toString();
        } catch (JSONException unused) {
            return "";
        }
    }
}
