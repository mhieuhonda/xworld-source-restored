package pro.xworld.app.widget;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import pro.xworld.app.net.bean.ProductData;
import pro.xworld.app.notify.SAUtils;

/* JADX INFO: loaded from: classes8.dex */
public class ProductImpView extends ImpView {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ProductData f43159g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f43160h;

    public ProductImpView(@NonNull Context context) {
        super(context);
    }

    @Override // pro.xworld.app.widget.ImpView
    public void onViewImpEnd(float f10, long j10) {
        super.onViewImpEnd(f10, j10);
    }

    @Override // pro.xworld.app.widget.ImpView
    public void onViewImpStart() {
        super.onViewImpStart();
        ProductData productData = this.f43159g;
        if (productData == null || productData.getReportImped()) {
            return;
        }
        SAUtils.INSTANCE.reportCPLImp(this.f43160h, null, this.f43159g.getProductId(), null);
        this.f43159g.setReportImped(true);
    }

    public void setPage(String str) {
        this.f43160h = str;
    }

    public void setProduct(ProductData productData) {
        this.f43159g = productData;
    }

    public ProductImpView(@NonNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public ProductImpView(@NonNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }
}
