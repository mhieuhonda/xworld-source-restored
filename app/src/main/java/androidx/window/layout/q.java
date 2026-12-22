package androidx.window.layout;

import android.app.Activity;
import android.graphics.Rect;
import androidx.window.extensions.layout.FoldingFeature;
import androidx.window.extensions.layout.WindowLayoutInfo;
import androidx.window.layout.r;
import androidx.window.layout.s;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class q {

    @NotNull
    public static final q INSTANCE = new q();

    public final boolean a(Activity activity, androidx.window.core.b bVar) {
        Rect bounds = f0.INSTANCE.computeCurrentWindowMetrics(activity).getBounds();
        if (bVar.isZero()) {
            return false;
        }
        if (bVar.getWidth() != bounds.width() && bVar.getHeight() != bounds.height()) {
            return false;
        }
        if (bVar.getWidth() >= bounds.width() || bVar.getHeight() >= bounds.height()) {
            return (bVar.getWidth() == bounds.width() && bVar.getHeight() == bounds.height()) ? false : true;
        }
        return false;
    }

    public final r translate$window_release(@NotNull Activity activity, @NotNull FoldingFeature oemFeature) {
        s.b fold;
        r.c cVar;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(oemFeature, "oemFeature");
        int type = oemFeature.getType();
        if (type == 1) {
            fold = s.b.Companion.getFOLD();
        } else {
            if (type != 2) {
                return null;
            }
            fold = s.b.Companion.getHINGE();
        }
        int state = oemFeature.getState();
        if (state == 1) {
            cVar = r.c.FLAT;
        } else {
            if (state != 2) {
                return null;
            }
            cVar = r.c.HALF_OPENED;
        }
        Rect bounds = oemFeature.getBounds();
        Intrinsics.checkNotNullExpressionValue(bounds, "oemFeature.bounds");
        if (!a(activity, new androidx.window.core.b(bounds))) {
            return null;
        }
        Rect bounds2 = oemFeature.getBounds();
        Intrinsics.checkNotNullExpressionValue(bounds2, "oemFeature.bounds");
        return new s(new androidx.window.core.b(bounds2), fold, cVar);
    }

    @NotNull
    public final a0 translate$window_release(@NotNull Activity activity, @NotNull WindowLayoutInfo info) {
        r rVarTranslate$window_release;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(info, "info");
        List<FoldingFeature> displayFeatures = info.getDisplayFeatures();
        Intrinsics.checkNotNullExpressionValue(displayFeatures, "info.displayFeatures");
        ArrayList arrayList = new ArrayList();
        for (FoldingFeature feature : displayFeatures) {
            if (feature instanceof FoldingFeature) {
                q qVar = INSTANCE;
                Intrinsics.checkNotNullExpressionValue(feature, "feature");
                rVarTranslate$window_release = qVar.translate$window_release(activity, feature);
            } else {
                rVarTranslate$window_release = null;
            }
            if (rVarTranslate$window_release != null) {
                arrayList.add(rVarTranslate$window_release);
            }
        }
        return new a0(arrayList);
    }
}
