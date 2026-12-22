package io.opencensus.stats;

import io.opencensus.stats.Measure;
import io.opencensus.stats.Measurement;

/* JADX INFO: loaded from: classes6.dex */
final class AutoValue_Measurement_MeasurementLong extends Measurement.MeasurementLong {
    private final Measure.MeasureLong measure;
    private final long value;

    public AutoValue_Measurement_MeasurementLong(Measure.MeasureLong measureLong, long j10) {
        if (measureLong == null) {
            throw new NullPointerException("Null measure");
        }
        this.measure = measureLong;
        this.value = j10;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof Measurement.MeasurementLong) {
            Measurement.MeasurementLong measurementLong = (Measurement.MeasurementLong) obj;
            if (this.measure.equals(measurementLong.getMeasure()) && this.value == measurementLong.getValue()) {
                return true;
            }
        }
        return false;
    }

    @Override // io.opencensus.stats.Measurement.MeasurementLong
    public long getValue() {
        return this.value;
    }

    public int hashCode() {
        long jHashCode = (this.measure.hashCode() ^ 1000003) * 1000003;
        long j10 = this.value;
        return (int) (jHashCode ^ (j10 ^ (j10 >>> 32)));
    }

    public String toString() {
        return "MeasurementLong{measure=" + this.measure + ", value=" + this.value + "}";
    }

    @Override // io.opencensus.stats.Measurement.MeasurementLong, io.opencensus.stats.Measurement
    public Measure.MeasureLong getMeasure() {
        return this.measure;
    }
}
