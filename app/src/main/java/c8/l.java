package c8;

import android.graphics.Rect;
import com.journeyapps.barcodescanner.u;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public u f16537a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f16538b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f16539c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p f16540d = new m();

    public l(int i10) {
        this.f16538b = i10;
    }

    public u getBestPreviewSize(List<u> list, boolean z10) {
        return this.f16540d.getBestPreviewSize(list, getDesiredPreviewSize(z10));
    }

    public u getDesiredPreviewSize(boolean z10) {
        u uVar = this.f16537a;
        if (uVar == null) {
            return null;
        }
        return z10 ? uVar.rotate() : uVar;
    }

    public p getPreviewScalingStrategy() {
        return this.f16540d;
    }

    public int getRotation() {
        return this.f16538b;
    }

    public u getViewfinderSize() {
        return this.f16537a;
    }

    public Rect scalePreview(u uVar) {
        return this.f16540d.scalePreview(uVar, this.f16537a);
    }

    public void setPreviewScalingStrategy(p pVar) {
        this.f16540d = pVar;
    }

    public l(int i10, u uVar) {
        this.f16538b = i10;
        this.f16537a = uVar;
    }
}
