package androidx.camera.core;

import android.util.Range;
import android.util.Rational;

/* JADX INFO: loaded from: classes.dex */
public interface q0 {
    int getExposureCompensationIndex();

    Range<Integer> getExposureCompensationRange();

    Rational getExposureCompensationStep();

    boolean isExposureCompensationSupported();
}
