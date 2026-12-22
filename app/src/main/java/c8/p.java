package c8;

import android.graphics.Rect;
import android.util.Log;
import com.journeyapps.barcodescanner.u;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public abstract class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f16542a = "p";

    public class a implements Comparator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ u f16543a;

        public a(u uVar) {
            this.f16543a = uVar;
        }

        @Override // java.util.Comparator
        public int compare(u uVar, u uVar2) {
            return Float.compare(p.this.getScore(uVar2, this.f16543a), p.this.getScore(uVar, this.f16543a));
        }
    }

    public List<u> getBestPreviewOrder(List<u> list, u uVar) {
        if (uVar == null) {
            return list;
        }
        Collections.sort(list, new a(uVar));
        return list;
    }

    public u getBestPreviewSize(List<u> list, u uVar) {
        List<u> bestPreviewOrder = getBestPreviewOrder(list, uVar);
        String str = f16542a;
        Log.i(str, "Viewfinder size: " + uVar);
        Log.i(str, "Preview in order of preference: " + bestPreviewOrder);
        return bestPreviewOrder.get(0);
    }

    public float getScore(u uVar, u uVar2) {
        return 0.5f;
    }

    public abstract Rect scalePreview(u uVar, u uVar2);
}
