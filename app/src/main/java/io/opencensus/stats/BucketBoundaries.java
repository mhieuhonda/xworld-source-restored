package io.opencensus.stats;

import androidx.camera.video.b;
import io.opencensus.internal.Utils;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes6.dex */
public abstract class BucketBoundaries {
    private static final Logger logger = Logger.getLogger(BucketBoundaries.class.getName());

    public static final BucketBoundaries create(List<Double> list) {
        Utils.checkNotNull(list, "bucketBoundaries");
        ArrayList arrayList = new ArrayList(list);
        if (arrayList.size() > 1) {
            double dDoubleValue = ((Double) arrayList.get(0)).doubleValue();
            int i10 = 1;
            while (i10 < arrayList.size()) {
                double dDoubleValue2 = ((Double) arrayList.get(i10)).doubleValue();
                Utils.checkArgument(dDoubleValue < dDoubleValue2, "Bucket boundaries not sorted.");
                i10++;
                dDoubleValue = dDoubleValue2;
            }
        }
        return new AutoValue_BucketBoundaries(DesugarCollections.unmodifiableList(dropNegativeBucketBounds(arrayList)));
    }

    private static List<Double> dropNegativeBucketBounds(List<Double> list) {
        int i10 = 0;
        int i11 = 0;
        for (Double d10 : list) {
            if (d10.doubleValue() > b.AUDIO_AMPLITUDE_NONE) {
                break;
            }
            if (d10.doubleValue() == b.AUDIO_AMPLITUDE_NONE) {
                i11++;
            } else {
                i10++;
            }
        }
        if (i10 > 0) {
            logger.log(Level.WARNING, "Dropping " + i10 + " negative bucket boundaries, the values must be strictly > 0.");
        }
        return list.subList(i10 + i11, list.size());
    }

    public abstract List<Double> getBoundaries();
}
