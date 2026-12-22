package c8;

import android.graphics.Rect;
import android.util.Log;
import com.journeyapps.barcodescanner.u;

/* JADX INFO: loaded from: classes5.dex */
public class k extends p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f16536b = "k";

    @Override // c8.p
    public float getScore(u uVar, u uVar2) {
        if (uVar.width <= 0 || uVar.height <= 0) {
            return 0.0f;
        }
        u uVarScaleCrop = uVar.scaleCrop(uVar2);
        float fPow = (uVarScaleCrop.width * 1.0f) / uVar.width;
        if (fPow > 1.0f) {
            fPow = (float) Math.pow(1.0f / fPow, 1.1d);
        }
        float f10 = ((uVarScaleCrop.width * 1.0f) / uVar2.width) + ((uVarScaleCrop.height * 1.0f) / uVar2.height);
        return fPow * ((1.0f / f10) / f10);
    }

    @Override // c8.p
    public Rect scalePreview(u uVar, u uVar2) {
        u uVarScaleCrop = uVar.scaleCrop(uVar2);
        Log.i(f16536b, "Preview: " + uVar + "; Scaled: " + uVarScaleCrop + "; Want: " + uVar2);
        int i10 = (uVarScaleCrop.width - uVar2.width) / 2;
        int i11 = (uVarScaleCrop.height - uVar2.height) / 2;
        return new Rect(-i10, -i11, uVarScaleCrop.width - i10, uVarScaleCrop.height - i11);
    }
}
