package io.opencensus.trace.samplers;

/* JADX INFO: loaded from: classes6.dex */
final class AutoValue_ProbabilitySampler extends ProbabilitySampler {
    private final long idUpperBound;
    private final double probability;

    public AutoValue_ProbabilitySampler(double d10, long j10) {
        this.probability = d10;
        this.idUpperBound = j10;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ProbabilitySampler) {
            ProbabilitySampler probabilitySampler = (ProbabilitySampler) obj;
            if (Double.doubleToLongBits(this.probability) == Double.doubleToLongBits(probabilitySampler.getProbability()) && this.idUpperBound == probabilitySampler.getIdUpperBound()) {
                return true;
            }
        }
        return false;
    }

    @Override // io.opencensus.trace.samplers.ProbabilitySampler
    public long getIdUpperBound() {
        return this.idUpperBound;
    }

    @Override // io.opencensus.trace.samplers.ProbabilitySampler
    public double getProbability() {
        return this.probability;
    }

    public int hashCode() {
        long jDoubleToLongBits = ((int) (((long) 1000003) ^ ((Double.doubleToLongBits(this.probability) >>> 32) ^ Double.doubleToLongBits(this.probability)))) * 1000003;
        long j10 = this.idUpperBound;
        return (int) (jDoubleToLongBits ^ (j10 ^ (j10 >>> 32)));
    }

    public String toString() {
        return "ProbabilitySampler{probability=" + this.probability + ", idUpperBound=" + this.idUpperBound + "}";
    }
}
