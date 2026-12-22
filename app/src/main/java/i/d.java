package i;

import android.app.Activity;
import android.graphics.Point;
import android.util.SparseArray;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class d {
    public static d1.f Sudreturn;
    public static a Sudstatic;

    /* JADX INFO: renamed from: Sudbreak, reason: collision with root package name */
    public boolean f25554Sudbreak;
    public j.a Sudbyte;
    public d1.b Sudcase;

    /* JADX INFO: renamed from: Sudchar, reason: collision with root package name */
    public final float f25555Sudchar;
    public String Sudclass;

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public v f25556Suddo;
    public String Suddouble;
    public final FrameLayout Sudelse;
    public boolean Sudfloat;
    public final FrameLayout Sudgoto;

    /* JADX INFO: renamed from: Sudif, reason: collision with root package name */
    public final Activity f25557Sudif;
    public boolean Sudlong;
    public boolean Sudnative;
    public Integer Sudpublic;
    public FrameLayout Sudthis;
    public String Sudvoid;
    public final HashMap Sudfor = new HashMap();
    public final SparseArray Sudint = new SparseArray(100);
    public int Sudnew = 0;
    public final SparseArray Sudtry = new SparseArray(100);
    public final int Sudcatch = 1;
    public final String Sudconst = ".zip";
    public String Sudfinal = "";
    public boolean Sudshort = true;
    public boolean Sudsuper = true;

    /* JADX INFO: renamed from: Sudthrow, reason: collision with root package name */
    public boolean f25558Sudthrow = true;
    public final String Sudwhile = "zh";
    public final int Sudimport = -1;

    public d(Activity activity) {
        this.f25557Sudif = activity;
        v vVar = new v(activity);
        this.f25556Suddo = vVar;
        d1.f fVar = Sudreturn;
        if (fVar != null && Sudstatic == null) {
            a aVar = new a(fVar);
            Sudstatic = aVar;
            vVar.Sudtry = aVar;
            tech.sud.runtime.a.c cVar = vVar.Sudfor;
            if (cVar != null) {
                cVar.a(aVar);
            }
        }
        v vVar2 = this.f25556Suddo;
        u uVar = vVar2.f25576Sudif;
        uVar.f25573Suddo = this.f25554Sudbreak;
        uVar.f25574Sudif = true;
        uVar.Sudnew = true;
        uVar.Sudtry = true;
        vVar2.Suddo("RTObjCreate", new s(this));
        this.f25556Suddo.Suddo("RTObjMsg", new c(this));
        this.f25556Suddo.Suddo("RTObjDestroy", new e(this));
        this.f25556Suddo.Suddo("RTGlobalCallback", new i(this));
        this.f25556Suddo.Suddo("exitRuntime", new m(this));
        this.f25556Suddo.Suddo("@enableConsole", new q(this));
        this.f25556Suddo.Suddo("@onState", new w(this));
        this.f25556Suddo.Suddo("GameViewOnAttachedToWindowReload", new l(this));
        this.f25556Suddo.Suddo("GameViewOnSurfaceCreated", new p(this));
        this.f25556Suddo.Suddo("GameViewOnSurfaceDestroyed", new y(this));
        this.f25556Suddo.Suddo("onGameANRDetected", new b(this));
        Suddo("Button", new h());
        Suddo("BannerAd", new k.b());
        Suddo("RewardedVideoAd", new k.g());
        Suddo("InterstitialAd", new k.e());
        Suddo("UpdateManager", new l.a());
        Suddo("GetLocation@", new j(m.a.class));
        Suddo("Authorize@", new j(o.j.class));
        Suddo("Login@", new j(o.g.class));
        Suddo("CheckSession@", new j(o.k.class));
        Suddo("GetSetting@", new j(o.c.class));
        Suddo("GetUserInfo@", new j(o.e.class));
        Suddo("UserInfoButtonTap@", new j(o.d.class));
        Suddo("NavigateToMiniProgram@", new j(o.i.class));
        Suddo("CheckIsUserAdvisedToRest@", new j(o.h.class));
        Suddo("GetRunData@", new j(o.b.class));
        Suddo("AddCard@", new j(o.f.class));
        Suddo("OpenCard@", new j(o.l.class));
        Suddo("FeedbackButtonTap@", new j(o.m.class));
        Suddo("GameClubButtonTap@", new j(o.o.class));
        Suddo("OpenCustomerServiceConversation@", new j(o.n.class));
        Suddo("OpenSettingButtonTap@", new j(o.p.class));
        Suddo("OpenSetting@", new j(o.a.class));
        Suddo("RequestPayment@", new j(p.a.class));
        Suddo("GetShareInfo@", new j(q.a.class));
        Suddo("HideShareMenu@", new j(q.c.class));
        Suddo("ShareAppMessage@", new j(q.b.class));
        Suddo("ShowShareMenu@", new j(q.d.class));
        Suddo("UpdateShareMenu@", new j(q.e.class));
        Suddo("ShowLoading@", new j(r.f.class));
        Suddo("HideLoading@", new j(r.b.class));
        Suddo("ShowToast@", new j(r.a.class));
        Suddo("HideToast@", new j(r.d.class));
        Suddo("ShowModal@", new j(r.g.class));
        Suddo("ShowActionSheet@", new j(r.e.class));
        Suddo("SetMenuStyle@", new j(r.c.class));
        activity.getWindowManager().getDefaultDisplay().getRealSize(new Point());
        this.f25555Sudchar = activity.getResources().getDisplayMetrics().density;
        this.Sudelse = new FrameLayout(activity);
        this.Sudgoto = new FrameLayout(activity);
        this.Sudlong = false;
    }

    public final void Suddo() {
        v vVar = this.f25556Suddo;
        if (vVar != null) {
            tech.sud.runtime.a.c cVar = vVar.Sudfor;
            if (cVar != null) {
                cVar.a(true);
            }
            this.f25556Suddo = null;
            ViewParent parent = this.Sudelse.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.Sudelse);
            } else {
                this.Sudelse.removeAllViews();
            }
        }
    }

    public final void Suddo(String str, r rVar) {
        if (this.Sudfor.get(str) != null) {
            n.b.Suddo("WXGame", "registerFactory: \"" + str + "\" dup factory");
            return;
        }
        this.Sudfor.put(str, rVar);
    }

    public static void Suddo(d dVar, String str, int i10, JSONObject jSONObject) {
        Object obj = dVar.Sudint.get(i10);
        String string = kotlinx.serialization.json.internal.b.NULL;
        if (obj != null) {
            Integer numValueOf = Integer.valueOf(i10);
            if (jSONObject != null) {
                string = jSONObject.toString();
            }
            n.b.Suddo("WXGame", String.format("objectCreate: \"%s\" dup obj %d data %s", str, numValueOf, string));
            return;
        }
        r rVar = (r) dVar.Sudfor.get(str);
        if (rVar == null) {
            Integer numValueOf2 = Integer.valueOf(i10);
            if (jSONObject != null) {
                string = jSONObject.toString();
            }
            n.b.Suddo("WXGame", String.format("objectCreate: \"%s\" not found for obj %d data %s", str, numValueOf2, string));
            return;
        }
        t tVarSuddo = rVar.Suddo(jSONObject);
        if (tVarSuddo == null) {
            Integer numValueOf3 = Integer.valueOf(i10);
            if (jSONObject != null) {
                string = jSONObject.toString();
            }
            n.b.Suddo("WXGame", String.format("objectCreate: \"%s\" failed for obj %d data %s", str, numValueOf3, string));
            return;
        }
        tVarSuddo.f25572Sudif = dVar;
        tVarSuddo.f25571Suddo = i10;
        dVar.Sudint.put(i10, tVarSuddo);
        try {
            tVarSuddo.Suddo(jSONObject);
            tVarSuddo.Suddo();
        } catch (Exception e10) {
            n.b.Suddo("WXGame", "Dispatch:" + e10.getMessage());
            tVarSuddo.Sudif();
        }
    }

    public static void Suddo(d dVar, int i10, String str, JSONObject jSONObject) {
        t tVar = (t) dVar.Sudint.get(i10);
        String string = kotlinx.serialization.json.internal.b.NULL;
        if (tVar == null) {
            Integer numValueOf = Integer.valueOf(i10);
            if (jSONObject != null) {
                string = jSONObject.toString();
            }
            n.b.Suddo("WXGame", String.format("objectMsg: obj %d not found, cmd %s, data %s", numValueOf, str, string));
            return;
        }
        if (tVar.Suddo(str, jSONObject)) {
            return;
        }
        Integer numValueOf2 = Integer.valueOf(i10);
        if (jSONObject != null) {
            string = jSONObject.toString();
        }
        n.b.Suddo("WXGame", String.format("objectMsg: cmd not processed obj %d cmd %s, data %s", numValueOf2, str, string));
    }
}
