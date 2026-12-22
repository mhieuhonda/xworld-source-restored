package pro.xworld.app.widget;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import pro.xworld.app.net.bean.CPLTask;
import pro.xworld.app.notify.SAUtils;

/* JADX INFO: loaded from: classes8.dex */
public class RcmdImpView extends ImpView {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public CPLTask f43161g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f43162h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f43163i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f43164j;

    public RcmdImpView(@NonNull Context context) {
        super(context);
    }

    public CPLTask getCplTask() {
        return this.f43161g;
    }

    @Override // pro.xworld.app.widget.ImpView
    public void onViewImpEnd(float f10, long j10) {
        super.onViewImpEnd(f10, j10);
    }

    @Override // pro.xworld.app.widget.ImpView
    public void onViewImpStart() {
        super.onViewImpStart();
        CPLTask cPLTask = this.f43161g;
        if (cPLTask == null || cPLTask.getReportImped()) {
            return;
        }
        SAUtils.INSTANCE.reportCPLImp(this.f43162h, this.f43163i, this.f43161g.getProductId(), this.f43164j);
        this.f43161g.setReportImped(true);
    }

    public void setContent(String str) {
        this.f43164j = str;
    }

    public void setCplTask(CPLTask cPLTask) {
        this.f43161g = cPLTask;
    }

    public void setPage(String str) {
        this.f43162h = str;
    }

    public void setStrategy(String str) {
        this.f43163i = str;
    }

    public RcmdImpView(@NonNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public RcmdImpView(@NonNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }
}
