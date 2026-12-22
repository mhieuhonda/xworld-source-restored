package l0;

import tech.sud.gip.core.network.detection.NetworkDetectionStatus;
import tech.sud.gip.core.network.detection.NetworkDetectionStep;
import tech.sud.gip.core.network.detection.NetworkDetectionStepResult;
import tech.sud.logger.LogUtils;

/* JADX INFO: loaded from: classes.dex */
public final class q implements uo.a {

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public final /* synthetic */ n f32829Suddo;

    /* JADX INFO: renamed from: Sudif, reason: collision with root package name */
    public final /* synthetic */ j f32830Sudif;

    public q(j jVar, n nVar) {
        this.f32830Sudif = jVar;
        this.f32829Suddo = nVar;
    }

    @Override // uo.a
    public final void onFailure(int i10, String str) {
        LogUtils.file("NetworkDetectionTask", "networkdetection failure:" + i10 + " retMsg:" + str);
        NetworkDetectionStepResult networkDetectionStepResult = new NetworkDetectionStepResult();
        networkDetectionStepResult.code = i10;
        networkDetectionStepResult.msg = str;
        NetworkDetectionStep networkDetectionStep = this.f32829Suddo.f32823Suddo;
        networkDetectionStep.status = NetworkDetectionStatus.COMPLETED;
        networkDetectionStep.result = networkDetectionStepResult;
        this.f32830Sudif.Sudif(i10, str);
    }

    @Override // uo.a
    public final void onSuccess(String str) {
        NetworkDetectionStepResult networkDetectionStepResult = new NetworkDetectionStepResult();
        networkDetectionStepResult.code = 0;
        networkDetectionStepResult.msg = "success";
        NetworkDetectionStep networkDetectionStep = this.f32829Suddo.f32823Suddo;
        networkDetectionStep.status = NetworkDetectionStatus.COMPLETED;
        networkDetectionStep.result = networkDetectionStepResult;
        j jVar = this.f32830Sudif;
        int i10 = jVar.Sudbyte + 1;
        jVar.Sudbyte = i10;
        if (i10 == jVar.Sudtry) {
            jVar.Sudint();
        }
    }
}
