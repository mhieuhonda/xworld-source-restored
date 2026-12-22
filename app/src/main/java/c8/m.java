package c8;

import android.graphics.Rect;
import android.util.Log;
import com.journeyapps.barcodescanner.u;

/* JADX INFO: loaded from: classes5.dex */
public class m extends p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f16541b = "m";

    @Override // c8.p
    public float getScore(u uVar, u uVar2) {
        if (uVar.width <= 0 || uVar.height <= 0) {
            return 0.0f;
        }
        u uVarScaleFit = uVar.scaleFit(uVar2);
        float fPow = (uVarScaleFit.width * 1.0f) / uVar.width;
        if (fPow > 1.0f) {
            fPow = (float) Math.pow(1.0f / fPow, 1.1d);
        }
        float f10 = ((uVar2.width * 1.0f) / uVarScaleFit.width) * ((uVar2.height * 1.0f) / uVarScaleFit.height);
        return fPow * (((1.0f / f10) / f10) / f10);
    }

    @Override // c8.p
    public Rect scalePreview(u uVar, u uVar2) {
        u uVarScaleFit = uVar.scaleFit(uVar2);
        Log.i(f16541b, "Preview: " + uVar + "; Scaled: " + uVarScaleFit + "; Want: " + uVar2);
        int i10 = (uVarScaleFit.width - uVar2.width) / 2;
        int i11 = (uVarScaleFit.height - uVar2.height) / 2;
        return new Rect(-i10, -i11, uVarScaleFit.width - i10, uVarScaleFit.height - i11);
    }
}
