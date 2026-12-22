package pro.xworld.app.widget;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import pro.xworld.app.net.bean.ContentData;
import pro.xworld.app.notify.SAUtils;

/* JADX INFO: loaded from: classes8.dex */
public class VcImpView extends ImpView {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ContentData f43165g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f43166h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f43167i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f43168j;

    public VcImpView(@NonNull Context context) {
        super(context);
    }

    @Override // pro.xworld.app.widget.ImpView
    public void onViewImpEnd(float f10, long j10) {
        super.onViewImpEnd(f10, j10);
    }

    @Override // pro.xworld.app.widget.ImpView
    public void onViewImpStart() {
        super.onViewImpStart();
        ContentData contentData = this.f43165g;
        if (contentData == null || contentData.getReportImped()) {
            return;
        }
        SAUtils.INSTANCE.reportCPLImp(this.f43166h, this.f43167i, null, this.f43168j);
        this.f43165g.setReportImped(true);
    }

    public void setContent(String str) {
        this.f43168j = str;
    }

    public void setPage(String str) {
        this.f43166h = str;
    }

    public void setProduct(ContentData contentData) {
        this.f43165g = contentData;
    }

    public void setStrategy(String str) {
        this.f43167i = str;
    }

    public VcImpView(@NonNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public VcImpView(@NonNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }
}
