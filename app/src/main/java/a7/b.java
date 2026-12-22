package a7;

import android.content.Context;
import com.airbnb.lottie.configurations.reducemotion.ReducedMotionMode;
import com.airbnb.lottie.utils.o;

/* JADX INFO: loaded from: classes3.dex */
public class b implements a {
    @Override // a7.a
    public ReducedMotionMode getCurrentReducedMotionMode(Context context) {
        return (context == null || o.getAnimationScale(context) != 0.0f) ? ReducedMotionMode.STANDARD_MOTION : ReducedMotionMode.REDUCED_MOTION;
    }
}
