package io.opencensus.metrics.export;

import androidx.camera.video.b;
import io.opencensus.internal.Utils;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public abstract class Summary {

    public static abstract class Snapshot {

        public static abstract class ValueAtPercentile {
            public static ValueAtPercentile create(double d10, double d11) {
                Utils.checkArgument(b.AUDIO_AMPLITUDE_NONE < d10 && d10 <= 100.0d, "percentile must be in the interval (0.0, 100.0]");
                Utils.checkArgument(d11 >= b.AUDIO_AMPLITUDE_NONE, "value must be non-negative");
                return new AutoValue_Summary_Snapshot_ValueAtPercentile(d10, d11);
            }

            public abstract double getPercentile();

            public abstract double getValue();
        }

        public static Snapshot create(Long l10, Double d10, List<ValueAtPercentile> list) {
            Summary.checkCountAndSum(l10, d10);
            Utils.checkListElementNotNull((List) Utils.checkNotNull(list, "valueAtPercentiles"), "valueAtPercentile");
            return new AutoValue_Summary_Snapshot(l10, d10, DesugarCollections.unmodifiableList(new ArrayList(list)));
        }

        public abstract Long getCount();

        public abstract Double getSum();

        public abstract List<ValueAtPercentile> getValueAtPercentiles();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void checkCountAndSum(Long l10, Double d10) {
        boolean z10 = true;
        Utils.checkArgument(l10 == null || l10.longValue() >= 0, "count must be non-negative.");
        Utils.checkArgument(d10 == null || d10.doubleValue() >= b.AUDIO_AMPLITUDE_NONE, "sum must be non-negative.");
        if (l10 == null || l10.longValue() != 0) {
            return;
        }
        if (d10 != null && d10.doubleValue() != b.AUDIO_AMPLITUDE_NONE) {
            z10 = false;
        }
        Utils.checkArgument(z10, "sum must be 0 if count is 0.");
    }

    public static Summary create(Long l10, Double d10, Snapshot snapshot) {
        checkCountAndSum(l10, d10);
        Utils.checkNotNull(snapshot, "snapshot");
        return new AutoValue_Summary(l10, d10, snapshot);
    }

    public abstract Long getCount();

    public abstract Snapshot getSnapshot();

    public abstract Double getSum();
}
