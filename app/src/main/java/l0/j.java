package l0;

import android.os.Handler;
import android.os.Looper;
import com.tapjoy.TapjoyConstants;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;
import tech.sud.gip.base.ThreadUtils;
import tech.sud.gip.core.SudInitSDKParamModel;
import tech.sud.gip.core.network.detection.INetworkDetectionListener;
import tech.sud.gip.core.network.detection.NetworkDetectionDetail;
import tech.sud.gip.core.network.detection.NetworkDetectionResult;
import tech.sud.gip.core.network.detection.NetworkDetectionStep;
import tech.sud.gip.core.network.detection.NetworkDetectionStepResult;
import tech.sud.gip.core.network.detection.SudNetworkDetectionParamModel;
import tech.sud.logger.LogUtils;

/* JADX INFO: loaded from: classes.dex */
public final class j implements Runnable {
    public int Sudbyte;
    public final ArrayList Sudcase;

    /* JADX INFO: renamed from: Sudchar, reason: collision with root package name */
    public int f32816Sudchar;

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public SudNetworkDetectionParamModel f32817Suddo;
    public e.a Sudelse;
    public final e Sudfor;

    /* JADX INFO: renamed from: Sudif, reason: collision with root package name */
    public INetworkDetectionListener f32818Sudif;
    public boolean Sudint;
    public final ArrayList Sudnew;
    public int Sudtry;

    public j(SudNetworkDetectionParamModel sudNetworkDetectionParamModel, INetworkDetectionListener iNetworkDetectionListener) {
        new Handler(Looper.getMainLooper());
        this.Sudfor = new e(this);
        this.Sudnew = new ArrayList();
        this.Sudcase = new ArrayList();
        this.f32817Suddo = sudNetworkDetectionParamModel;
        this.f32818Sudif = iNetworkDetectionListener;
        this.Sudelse = new e.a("networkDetection");
    }

    public final void Suddo() {
        final n nVar = new n();
        nVar.f32824Sudif = "getFqs";
        NetworkDetectionStep networkDetectionStep = nVar.f32823Suddo;
        int i10 = this.f32816Sudchar + 1;
        this.f32816Sudchar = i10;
        networkDetectionStep.identifier = i10;
        networkDetectionStep.protocol = "https";
        networkDetectionStep.method = "GET";
        this.Sudnew.add(nVar);
        final m mVar = new m(nVar.f32823Suddo);
        final n nVar2 = new n();
        nVar2.f32824Sudif = "getSdkToken";
        NetworkDetectionStep networkDetectionStep2 = nVar2.f32823Suddo;
        int i11 = this.f32816Sudchar + 1;
        this.f32816Sudchar = i11;
        networkDetectionStep2.identifier = i11;
        networkDetectionStep2.protocol = "https";
        networkDetectionStep2.method = "GET";
        this.Sudnew.add(nVar2);
        final m mVar2 = new m(nVar2.f32823Suddo);
        ThreadUtils.postUITask(new Runnable() { // from class: l0.g
            @Override // java.lang.Runnable
            public final void run() {
                this.f32809a.Suddo(nVar, mVar, nVar2, mVar2);
            }
        });
    }

    public final /* synthetic */ void Sudfor() {
        INetworkDetectionListener iNetworkDetectionListener = this.f32818Sudif;
        if (iNetworkDetectionListener != null) {
            iNetworkDetectionListener.onStarted();
        }
    }

    public final void Sudif() {
        NetworkDetectionResult networkDetectionResult = new NetworkDetectionResult();
        int i10 = 0;
        networkDetectionResult.code = 0;
        networkDetectionResult.msg = "success";
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.Sudnew;
        int size = arrayList2.size();
        while (i10 < size) {
            Object obj = arrayList2.get(i10);
            i10++;
            arrayList.add(((n) obj).f32823Suddo.deepCopy());
        }
        networkDetectionResult.stepList = arrayList;
        INetworkDetectionListener iNetworkDetectionListener = this.f32818Sudif;
        if (iNetworkDetectionListener != null) {
            iNetworkDetectionListener.onCompleted(networkDetectionResult);
        }
        Suddo(networkDetectionResult);
        this.f32817Suddo = null;
        this.f32818Sudif = null;
    }

    public final void Sudint() {
        ThreadUtils.postUITask(new Runnable() { // from class: l0.i
            @Override // java.lang.Runnable
            public final void run() {
                this.f32815a.Sudif();
            }
        });
    }

    public final void Sudnew() {
        ThreadUtils.postUITask(new Runnable() { // from class: l0.h
            @Override // java.lang.Runnable
            public final void run() {
                this.f32814a.Sudfor();
            }
        });
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.Sudint) {
            return;
        }
        Sudnew();
        Suddo();
    }

    public final void Sudif(final int i10, final String str) {
        ThreadUtils.postUITask(new Runnable() { // from class: l0.f
            @Override // java.lang.Runnable
            public final void run() {
                this.f32806a.Suddo(i10, str);
            }
        });
    }

    public final /* synthetic */ void Suddo(n nVar, m mVar, n nVar2, m mVar2) {
        SudInitSDKParamModel sudInitSDKParamModel = new SudInitSDKParamModel();
        SudNetworkDetectionParamModel sudNetworkDetectionParamModel = this.f32817Suddo;
        if (sudNetworkDetectionParamModel != null) {
            sudInitSDKParamModel.context = sudNetworkDetectionParamModel.context;
            sudInitSDKParamModel.appId = sudNetworkDetectionParamModel.appId;
            sudInitSDKParamModel.appKey = sudNetworkDetectionParamModel.appKey;
            sudInitSDKParamModel.isTestEnv = sudNetworkDetectionParamModel.isTestEnv;
            sudInitSDKParamModel.userId = sudNetworkDetectionParamModel.userId;
        }
        d.c.Suddo(sudInitSDKParamModel, new o(this, nVar, mVar, nVar2, mVar2), mVar, mVar2);
    }

    public final void Suddo(int i10, String str) {
        NetworkDetectionResult networkDetectionResult = new NetworkDetectionResult();
        networkDetectionResult.code = i10;
        networkDetectionResult.msg = str;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.Sudnew;
        int size = arrayList2.size();
        int i11 = 0;
        while (i11 < size) {
            Object obj = arrayList2.get(i11);
            i11++;
            arrayList.add(((n) obj).f32823Suddo.deepCopy());
        }
        networkDetectionResult.stepList = arrayList;
        INetworkDetectionListener iNetworkDetectionListener = this.f32818Sudif;
        if (iNetworkDetectionListener != null) {
            iNetworkDetectionListener.onCompleted(networkDetectionResult);
        }
        Suddo(networkDetectionResult);
        this.f32817Suddo = null;
        this.f32818Sudif = null;
    }

    public final void Suddo(NetworkDetectionResult networkDetectionResult) {
        if (this.Sudelse == null) {
            return;
        }
        JSONArray jSONArray = new JSONArray();
        ArrayList arrayList = this.Sudnew;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            n nVar = (n) obj;
            nVar.getClass();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("name", nVar.f32824Sudif);
                jSONObject.put("url", nVar.Sudfor);
                jSONObject.put("identifier", nVar.f32823Suddo.identifier);
                jSONObject.put("protocol", nVar.f32823Suddo.protocol);
                jSONObject.put("method", nVar.f32823Suddo.method);
                jSONObject.put("status", nVar.f32823Suddo.status);
                JSONArray jSONArray2 = new JSONArray();
                for (int i11 = 0; i11 < nVar.f32823Suddo.detailList.size(); i11++) {
                    NetworkDetectionDetail networkDetectionDetail = nVar.f32823Suddo.detailList.get(i11);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("type", networkDetectionDetail.type);
                    jSONObject2.put(TapjoyConstants.TJC_TIMESTAMP, networkDetectionDetail.timestamp);
                    jSONArray2.put(jSONObject2);
                }
                jSONObject.put("detailList", jSONArray2);
                NetworkDetectionStepResult networkDetectionStepResult = nVar.f32823Suddo.result;
                if (networkDetectionStepResult != null) {
                    jSONObject.put("result", networkDetectionStepResult.toJsonObject());
                }
            } catch (Exception e10) {
                LogUtils.file("InnelNetworkDetectionStep", "jsonError:" + LogUtils.getErrorInfo(e10));
            }
            jSONArray.put(jSONObject);
        }
        this.Sudelse.Sudelse.put("stepList", jSONArray);
        e.a aVar = this.Sudelse;
        aVar.Sudnew = networkDetectionResult.code;
        String str = networkDetectionResult.msg;
        if (str != null) {
            aVar.Sudtry = str;
        }
        e.c.Suddo(aVar);
        this.Sudelse = null;
    }
}
