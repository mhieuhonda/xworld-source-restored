package oo;

import android.content.Context;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import tech.sud.gip.core.ISudFSMMG;

/* JADX INFO: loaded from: classes8.dex */
public final class u implements h {
    public static final String Sudvoid = "SudGIP ".concat(u.class.getSimpleName());
    public WeakReference Sudfor;

    /* JADX INFO: renamed from: Sudif, reason: collision with root package name */
    public final Context f34412Sudif;
    public n0.a Sudthis;

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public final HashMap f34411Suddo = new HashMap();
    public String Sudint = "";
    public String Sudnew = "";
    public String Sudtry = "";
    public long Sudbyte = 0;
    public String Sudcase = "{}";

    /* JADX INFO: renamed from: Sudchar, reason: collision with root package name */
    public String f34410Sudchar = "{}";
    public final HashMap Sudelse = new HashMap();
    public final HashMap Sudgoto = new HashMap();
    public final HashMap Sudlong = new HashMap();

    public u(Context context) {
        this.f34412Sudif = context;
    }

    public final void Suddo(String str, String str2, String str3, String str4, d1.a aVar) {
        if (str.equals("game")) {
            this.Sudelse.put(str3, str4);
            ISudFSMMG iSudFSMMG = (ISudFSMMG) this.Sudfor.get();
            if (iSudFSMMG != null) {
                iSudFSMMG.onGameStateChange(aVar, str3, str4);
                return;
            }
            return;
        }
        Map map = (Map) this.Sudgoto.get(str2);
        if (map == null) {
            map = new HashMap();
            this.Sudgoto.put(str2, map);
        }
        map.put(str3, str4);
        ISudFSMMG iSudFSMMG2 = (ISudFSMMG) this.Sudfor.get();
        if (iSudFSMMG2 != null) {
            iSudFSMMG2.onPlayerStateChange(aVar, str2, str3, str4);
        }
    }

    public final void Suddo(g1.c cVar) {
        n0.a aVar = this.Sudthis;
        if (aVar != null) {
            v0.e eVar = aVar.f33313Sudif.f33319Sudthrow;
            if (eVar.Sudthis.contains(cVar)) {
                return;
            }
            eVar.Sudthis.add(cVar);
        }
    }
}
