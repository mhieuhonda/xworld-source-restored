package c8;

import android.graphics.Rect;
import com.journeyapps.barcodescanner.u;

/* JADX INFO: loaded from: classes5.dex */
public class n extends p {
    public static float a(float f10) {
        return f10 < 1.0f ? 1.0f / f10 : f10;
    }

    @Override // c8.p
    public float getScore(u uVar, u uVar2) {
        int i10 = uVar.width;
        if (i10 <= 0 || uVar.height <= 0) {
            return 0.0f;
        }
        float fA = (1.0f / a((i10 * 1.0f) / uVar2.width)) / a((uVar.height * 1.0f) / uVar2.height);
        float fA2 = a(((uVar.width * 1.0f) / uVar.height) / ((uVar2.width * 1.0f) / uVar2.height));
        return fA * (((1.0f / fA2) / fA2) / fA2);
    }

    @Override // c8.p
    public Rect scalePreview(u uVar, u uVar2) {
        return new Rect(0, 0, uVar2.width, uVar2.height);
    }
}
