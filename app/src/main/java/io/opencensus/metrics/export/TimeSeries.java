package io.opencensus.metrics.export;

import io.opencensus.common.Timestamp;
import io.opencensus.internal.Utils;
import io.opencensus.metrics.LabelValue;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public abstract class TimeSeries {
    public static TimeSeries create(List<LabelValue> list, List<Point> list2, Timestamp timestamp) {
        Utils.checkListElementNotNull((List) Utils.checkNotNull(list2, "points"), "point");
        return createInternal(list, DesugarCollections.unmodifiableList(new ArrayList(list2)), timestamp);
    }

    private static TimeSeries createInternal(List<LabelValue> list, List<Point> list2, Timestamp timestamp) {
        Utils.checkListElementNotNull((List) Utils.checkNotNull(list, "labelValues"), "labelValue");
        return new AutoValue_TimeSeries(DesugarCollections.unmodifiableList(new ArrayList(list)), list2, timestamp);
    }

    public static TimeSeries createWithOnePoint(List<LabelValue> list, Point point, Timestamp timestamp) {
        Utils.checkNotNull(point, "point");
        return createInternal(list, Collections.singletonList(point), timestamp);
    }

    public abstract List<LabelValue> getLabelValues();

    public abstract List<Point> getPoints();

    public abstract Timestamp getStartTimestamp();

    public TimeSeries setPoint(Point point) {
        Utils.checkNotNull(point, "point");
        return new AutoValue_TimeSeries(getLabelValues(), Collections.singletonList(point), null);
    }

    public static TimeSeries create(List<LabelValue> list) {
        return createInternal(list, Collections.EMPTY_LIST, null);
    }
}
