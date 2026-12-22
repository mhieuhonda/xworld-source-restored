package io.opencensus.trace.samplers;

import androidx.camera.video.b;
import io.opencensus.internal.Utils;
import io.opencensus.trace.Sampler;
import io.opencensus.trace.Span;
import io.opencensus.trace.SpanContext;
import io.opencensus.trace.SpanId;
import io.opencensus.trace.TraceId;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: loaded from: classes6.dex */
abstract class ProbabilitySampler extends Sampler {
    public static ProbabilitySampler create(double d10) {
        Utils.checkArgument(d10 >= b.AUDIO_AMPLITUDE_NONE && d10 <= 1.0d, "probability must be in range [0.0, 1.0]");
        return new AutoValue_ProbabilitySampler(d10, d10 == b.AUDIO_AMPLITUDE_NONE ? Long.MIN_VALUE : d10 == 1.0d ? LongCompanionObject.MAX_VALUE : (long) (9.223372036854776E18d * d10));
    }

    @Override // io.opencensus.trace.Sampler
    public final String getDescription() {
        return String.format("ProbabilitySampler{%.6f}", Double.valueOf(getProbability()));
    }

    public abstract long getIdUpperBound();

    public abstract double getProbability();

    @Override // io.opencensus.trace.Sampler
    public final boolean shouldSample(SpanContext spanContext, Boolean bool, TraceId traceId, SpanId spanId, String str, List<Span> list) {
        if (spanContext != null && spanContext.getTraceOptions().isSampled()) {
            return true;
        }
        if (list != null) {
            Iterator<Span> it = list.iterator();
            while (it.hasNext()) {
                if (it.next().getContext().getTraceOptions().isSampled()) {
                    return true;
                }
            }
        }
        return Math.abs(traceId.getLowerLong()) < getIdUpperBound();
    }
}
