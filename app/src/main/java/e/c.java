package e;

import E.Sudif;
import java.util.HashMap;
import tech.sud.gip.base.ThreadUtils;
import tech.sud.gip.core.ISudListenerReportStatsEvent;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public static String f24283Suddo = "";

    /* JADX INFO: renamed from: Sudif, reason: collision with root package name */
    public static ISudListenerReportStatsEvent f24284Sudif;
    public static final Sudif Sudfor = new Sudif();
    public static final HashMap Sudint = new HashMap();

    public static String Suddo(String str) {
        String str2 = !str.isEmpty() ? (String) Sudfor.get(str) : null;
        return (str2 == null || str2.isEmpty()) ? "UNSPECIFIED" : str2;
    }

    public static void Suddo(a aVar) {
        ThreadUtils.postUITask(new b(aVar.toString(), false, aVar.f24279Suddo, aVar.Sudnew));
    }
}
