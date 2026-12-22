package pro.xworld.app.widget;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import pro.xworld.app.net.bean.Campaign;
import pro.xworld.app.notify.SAUtils;

/* JADX INFO: loaded from: classes8.dex */
public class CampaignImpView extends ImpView {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Campaign f43121g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f43122h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f43123i;

    public CampaignImpView(@NonNull Context context) {
        super(context);
    }

    public Campaign getTask() {
        return this.f43121g;
    }

    @Override // pro.xworld.app.widget.ImpView
    public void onViewImpEnd(float f10, long j10) {
        super.onViewImpEnd(f10, j10);
    }

    @Override // pro.xworld.app.widget.ImpView
    public void onViewImpStart() {
        super.onViewImpStart();
        Campaign campaign = this.f43121g;
        if (campaign == null || campaign.getReportImped()) {
            return;
        }
        SAUtils.INSTANCE.reportCPLImp(this.f43122h, this.f43123i, this.f43121g.getCampId(), null);
        this.f43121g.setReportImped(true);
    }

    public void setPage(String str) {
        this.f43122h = str;
    }

    public void setStrategy(String str) {
        this.f43123i = str;
    }

    public void setTask(Campaign campaign) {
        this.f43121g = campaign;
    }

    public CampaignImpView(@NonNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public CampaignImpView(@NonNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }
}
