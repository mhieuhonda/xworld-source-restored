package d;

import Sudif.Sudtry;
import android.content.Context;
import android.text.TextUtils;
import c.g;
import c.k;
import c.l;
import c.m;
import c.p;
import com.tapjoy.TJAdUnitConstants;
import g0.e;
import g0.v;
import java.util.ArrayList;
import java.util.UUID;
import org.json.JSONArray;
import po.x;
import t.j;
import tech.sud.base.utils.Utils;
import tech.sud.gip.base.ThreadUtils;
import tech.sud.gip.core.ISudCfg;
import tech.sud.gip.core.ISudListenerInitSDK;
import tech.sud.gip.core.SudGIP;
import tech.sud.gip.core.SudInitSDKParamModel;
import tech.sud.gip.core.model.DoubaoRtssCfg;
import tech.sud.gip.logger.SudLogger;
import tech.sud.logger.LogUtils;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public static final String f23803Suddo = "SudGIP ".concat(c.class.getSimpleName());

    /* JADX INFO: renamed from: Sudif, reason: collision with root package name */
    public static final x f23804Sudif = new x();
    public static boolean Sudfor = false;
    public static String Sudint = "zh-CN";
    public static p Sudnew = new p();
    public static int Sudtry = 1;
    public static String Sudbyte = "";
    public static String Sudcase = "";

    /* JADX INFO: renamed from: Sudchar, reason: collision with root package name */
    public static String f23802Sudchar = "";
    public static final String Sudelse = j.Suddo(UUID.randomUUID().toString());

    public static ArrayList Suddo() {
        k kVar;
        l lVar;
        ArrayList arrayList;
        String[] strArrSplit;
        String str = (String) e0.b.f24287Suddo.Sudint.get(ISudCfg.ASR_LOAD_LIST);
        if (str != null && (strArrSplit = str.split(",")) != null && strArrSplit.length > 0) {
            ArrayList arrayList2 = new ArrayList();
            for (String str2 : strArrSplit) {
                try {
                    arrayList2.add(Integer.valueOf(Integer.parseInt(str2)));
                } catch (Exception e10) {
                    LogUtils.file("SdkMgr", LogUtils.getErrorInfo(e10));
                }
            }
            if (!arrayList2.isEmpty()) {
                return arrayList2;
            }
        }
        p pVar = Sudnew;
        if (pVar == null || (kVar = pVar.Sudfor) == null || (lVar = kVar.Sudnew) == null || (arrayList = lVar.f16361Sudif) == null) {
            return null;
        }
        return arrayList;
    }

    public static JSONArray Sudfor() {
        k kVar;
        m mVar;
        DoubaoRtssCfg doubaoRtssCfg;
        p pVar = Sudnew;
        if (pVar != null && (kVar = pVar.Sudfor) != null && (mVar = kVar.Sudvoid) != null && (doubaoRtssCfg = mVar.f16362Suddo) != null) {
            return doubaoRtssCfg.languages;
        }
        try {
            return new JSONArray("[\"zh-CN\"]");
        } catch (Exception e10) {
            e10.printStackTrace();
            return new JSONArray();
        }
    }

    public static String Sudif() {
        String packageName = f23802Sudchar;
        if (TextUtils.isEmpty(packageName)) {
            packageName = Utils.getApp().getPackageName();
        }
        return packageName == null ? "" : packageName;
    }

    public static g Sudint() {
        k kVar;
        p pVar = Sudnew;
        if (pVar == null || (kVar = pVar.Sudfor) == null) {
            return null;
        }
        return kVar.f16357Sudchar;
    }

    public static boolean Sudnew() {
        p pVar;
        k kVar;
        String str = SudGIP.getCfg().getAdvancedConfigMap().get(ISudCfg.RUNTIME_3D_MULTIPROCESS);
        LogUtils.file("SdkMgr", "runtime3dMultiprocess:" + str);
        if ("true".equals(str)) {
            return true;
        }
        if (TJAdUnitConstants.String.FALSE.equals(str) || (pVar = Sudnew) == null || (kVar = pVar.Sudfor) == null) {
            return false;
        }
        return kVar.Sudgoto;
    }

    public static void Suddo(SudInitSDKParamModel sudInitSDKParamModel, ISudListenerInitSDK iSudListenerInitSDK, l0.m mVar, l0.m mVar2) {
        String str = f23803Suddo;
        SudLogger.i(str, "initSDK");
        if (!ThreadUtils.checkUIThread()) {
            LogUtils.file("SdkMgr", "initSDK Please call on UI or Main thread");
            SudLogger.e(str, "initSDK Please call on UI or Main thread");
            if (iSudListenerInitSDK != null) {
                iSudListenerInitSDK.onFailure(-1, "Please call on UI or Main thread");
                return;
            }
            return;
        }
        if (sudInitSDKParamModel != null && sudInitSDKParamModel.check()) {
            Context applicationContext = sudInitSDKParamModel.context.getApplicationContext();
            sudInitSDKParamModel.context = applicationContext;
            if (v.Sudfor == null) {
                synchronized (v.class) {
                    try {
                        if (v.Sudfor == null) {
                            v.Sudfor = new v(applicationContext);
                        }
                    } finally {
                    }
                }
            }
            Context context = sudInitSDKParamModel.context;
            String str2 = e.Sudint;
            if (Sudtry.f76Suddo == null) {
                Sudtry.f76Suddo = context;
            }
            if (sudInitSDKParamModel.userId == null) {
                sudInitSDKParamModel.userId = "";
            }
            e.c.f24283Suddo = sudInitSDKParamModel.userId;
            Utils.initContext(context);
            String str3 = t.e.Sudnew;
            t.c.f45803Suddo.Suddo(Utils.getApp());
            int i10 = Sudtry;
            boolean z10 = Sudfor;
            boolean z11 = sudInitSDKParamModel.isTestEnv;
            Sudfor = z11;
            if (i10 == 1) {
                if (z11) {
                    Sudtry = 2;
                    f23804Sudif.getClass();
                    x.Sudif();
                } else {
                    Sudtry = 1;
                    f23804Sudif.getClass();
                    x.Sudif();
                }
            } else if (i10 == 2) {
                if (z11) {
                    Sudtry = 2;
                    f23804Sudif.getClass();
                    x.Sudif();
                } else {
                    Sudtry = 1;
                    f23804Sudif.getClass();
                    x.Sudif();
                }
            }
            int i11 = Sudtry;
            if (!Sudbyte.equals(sudInitSDKParamModel.appId) || !Sudcase.equals(sudInitSDKParamModel.appKey) || i10 != i11 || z10 != sudInitSDKParamModel.isTestEnv) {
                f23804Sudif.Suddo();
            }
            Sudbyte = sudInitSDKParamModel.appId;
            Sudcase = sudInitSDKParamModel.appKey;
            String packageName = sudInitSDKParamModel.context.getPackageName();
            if (packageName == null) {
                f23802Sudchar = "";
            } else {
                f23802Sudchar = packageName;
            }
            LogUtils.file("SdkMgr", "initSDK appId:" + Sudbyte + "  appKey:" + sudInitSDKParamModel.appKey + "  bundleId:" + f23802Sudchar + "  isTestEnv:" + sudInitSDKParamModel.isTestEnv);
            f23804Sudif.Suddo(iSudListenerInitSDK, sudInitSDKParamModel.context, sudInitSDKParamModel.appId, sudInitSDKParamModel.appKey, sudInitSDKParamModel.isTestEnv, mVar, mVar2);
            return;
        }
        LogUtils.file("SdkMgr", "initSDK Parameters cannot be null");
        SudLogger.e(str, "initSDK Parameters cannot be null");
        if (iSudListenerInitSDK != null) {
            iSudListenerInitSDK.onFailure(-10104, "Parameters cannot be null");
        }
    }
}
