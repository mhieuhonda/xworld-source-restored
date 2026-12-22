package androidx.camera.video;

import android.util.Range;
import androidx.camera.video.a;

/* JADX INFO: loaded from: classes.dex */
public final class c extends androidx.camera.video.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Range f3552a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3553b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3554c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Range f3555d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f3556e;

    public static final class b extends a.AbstractC0025a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Range f3557a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Integer f3558b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Integer f3559c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Range f3560d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Integer f3561e;

        @Override // androidx.camera.video.a.AbstractC0025a
        public androidx.camera.video.a build() {
            String str = "";
            if (this.f3557a == null) {
                str = " bitrate";
            }
            if (this.f3558b == null) {
                str = str + " sourceFormat";
            }
            if (this.f3559c == null) {
                str = str + " source";
            }
            if (this.f3560d == null) {
                str = str + " sampleRate";
            }
            if (this.f3561e == null) {
                str = str + " channelCount";
            }
            if (str.isEmpty()) {
                return new c(this.f3557a, this.f3558b.intValue(), this.f3559c.intValue(), this.f3560d, this.f3561e.intValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // androidx.camera.video.a.AbstractC0025a
        public a.AbstractC0025a setBitrate(Range<Integer> range) {
            if (range == null) {
                throw new NullPointerException("Null bitrate");
            }
            this.f3557a = range;
            return this;
        }

        @Override // androidx.camera.video.a.AbstractC0025a
        public a.AbstractC0025a setChannelCount(int i10) {
            this.f3561e = Integer.valueOf(i10);
            return this;
        }

        @Override // androidx.camera.video.a.AbstractC0025a
        public a.AbstractC0025a setSampleRate(Range<Integer> range) {
            if (range == null) {
                throw new NullPointerException("Null sampleRate");
            }
            this.f3560d = range;
            return this;
        }

        @Override // androidx.camera.video.a.AbstractC0025a
        public a.AbstractC0025a setSource(int i10) {
            this.f3559c = Integer.valueOf(i10);
            return this;
        }

        @Override // androidx.camera.video.a.AbstractC0025a
        public a.AbstractC0025a setSourceFormat(int i10) {
            this.f3558b = Integer.valueOf(i10);
            return this;
        }

        public b() {
        }

        public b(androidx.camera.video.a aVar) {
            this.f3557a = aVar.getBitrate();
            this.f3558b = Integer.valueOf(aVar.getSourceFormat());
            this.f3559c = Integer.valueOf(aVar.getSource());
            this.f3560d = aVar.getSampleRate();
            this.f3561e = Integer.valueOf(aVar.getChannelCount());
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof androidx.camera.video.a) {
            androidx.camera.video.a aVar = (androidx.camera.video.a) obj;
            if (this.f3552a.equals(aVar.getBitrate()) && this.f3553b == aVar.getSourceFormat() && this.f3554c == aVar.getSource() && this.f3555d.equals(aVar.getSampleRate()) && this.f3556e == aVar.getChannelCount()) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.camera.video.a
    public Range<Integer> getBitrate() {
        return this.f3552a;
    }

    @Override // androidx.camera.video.a
    public int getChannelCount() {
        return this.f3556e;
    }

    @Override // androidx.camera.video.a
    public Range<Integer> getSampleRate() {
        return this.f3555d;
    }

    @Override // androidx.camera.video.a
    public int getSource() {
        return this.f3554c;
    }

    @Override // androidx.camera.video.a
    public int getSourceFormat() {
        return this.f3553b;
    }

    public int hashCode() {
        return ((((((((this.f3552a.hashCode() ^ 1000003) * 1000003) ^ this.f3553b) * 1000003) ^ this.f3554c) * 1000003) ^ this.f3555d.hashCode()) * 1000003) ^ this.f3556e;
    }

    @Override // androidx.camera.video.a
    public a.AbstractC0025a toBuilder() {
        return new b(this);
    }

    public String toString() {
        return "AudioSpec{bitrate=" + this.f3552a + ", sourceFormat=" + this.f3553b + ", source=" + this.f3554c + ", sampleRate=" + this.f3555d + ", channelCount=" + this.f3556e + "}";
    }

    public c(Range range, int i10, int i11, Range range2, int i12) {
        this.f3552a = range;
        this.f3553b = i10;
        this.f3554c = i11;
        this.f3555d = range2;
        this.f3556e = i12;
    }
}
