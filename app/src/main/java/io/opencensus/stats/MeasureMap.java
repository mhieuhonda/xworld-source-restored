package io.opencensus.stats;

import io.opencensus.internal.Utils;
import io.opencensus.metrics.data.AttachmentValue;
import io.opencensus.stats.Measure;
import io.opencensus.tags.TagContext;
import v8.a;

/* JADX INFO: loaded from: classes6.dex */
public abstract class MeasureMap {
    public abstract MeasureMap put(Measure.MeasureDouble measureDouble, double d10);

    public abstract MeasureMap put(Measure.MeasureLong measureLong, long j10);

    @Deprecated
    public MeasureMap putAttachment(String str, String str2) {
        return putAttachment(str, AttachmentValue.AttachmentValueString.create(str2));
    }

    public abstract void record();

    public abstract void record(TagContext tagContext);

    public MeasureMap putAttachment(String str, AttachmentValue attachmentValue) {
        Utils.checkNotNull(str, a.DID_METHOD_KEY);
        Utils.checkNotNull(attachmentValue, "value");
        return this;
    }
}
