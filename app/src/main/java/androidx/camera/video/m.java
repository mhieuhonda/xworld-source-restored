package androidx.camera.video;

import android.util.Range;
import androidx.camera.video.b2;

/* JADX INFO: loaded from: classes.dex */
public final class m extends b2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z f3953a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3954b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Range f3955c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f3956d;

    public static final class b extends b2.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public z f3957a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Integer f3958b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Range f3959c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Integer f3960d;

        @Override // androidx.camera.video.b2.a
        public b2.a a(int i10) {
            this.f3960d = Integer.valueOf(i10);
            return this;
        }

        @Override // androidx.camera.video.b2.a
        public b2 build() {
            String str = "";
            if (this.f3957a == null) {
                str = " qualitySelector";
            }
            if (this.f3958b == null) {
                str = str + " encodeFrameRate";
            }
            if (this.f3959c == null) {
                str = str + " bitrate";
            }
            if (this.f3960d == null) {
                str = str + " aspectRatio";
            }
            if (str.isEmpty()) {
                return new m(this.f3957a, this.f3958b.intValue(), this.f3959c, this.f3960d.intValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // androidx.camera.video.b2.a
        public b2.a setBitrate(Range<Integer> range) {
            if (range == null) {
                throw new NullPointerException("Null bitrate");
            }
            this.f3959c = range;
            return this;
        }

        @Override // androidx.camera.video.b2.a
        public b2.a setEncodeFrameRate(int i10) {
            this.f3958b = Integer.valueOf(i10);
            return this;
        }

        @Override // androidx.camera.video.b2.a
        public b2.a setQualitySelector(z zVar) {
            if (zVar == null) {
                throw new NullPointerException("Null qualitySelector");
            }
            this.f3957a = zVar;
            return this;
        }

        public b() {
        }

        public b(b2 b2Var) {
            this.f3957a = b2Var.getQualitySelector();
            this.f3958b = Integer.valueOf(b2Var.getEncodeFrameRate());
            this.f3959c = b2Var.getBitrate();
            this.f3960d = Integer.valueOf(b2Var.a());
        }
    }

    @Override // androidx.camera.video.b2
    public int a() {
        return this.f3956d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof b2) {
            b2 b2Var = (b2) obj;
            if (this.f3953a.equals(b2Var.getQualitySelector()) && this.f3954b == b2Var.getEncodeFrameRate() && this.f3955c.equals(b2Var.getBitrate()) && this.f3956d == b2Var.a()) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.camera.video.b2
    public Range<Integer> getBitrate() {
        return this.f3955c;
    }

    @Override // androidx.camera.video.b2
    public int getEncodeFrameRate() {
        return this.f3954b;
    }

    @Override // androidx.camera.video.b2
    public z getQualitySelector() {
        return this.f3953a;
    }

    public int hashCode() {
        return ((((((this.f3953a.hashCode() ^ 1000003) * 1000003) ^ this.f3954b) * 1000003) ^ this.f3955c.hashCode()) * 1000003) ^ this.f3956d;
    }

    @Override // androidx.camera.video.b2
    public b2.a toBuilder() {
        return new b(this);
    }

    public String toString() {
        return "VideoSpec{qualitySelector=" + this.f3953a + ", encodeFrameRate=" + this.f3954b + ", bitrate=" + this.f3955c + ", aspectRatio=" + this.f3956d + "}";
    }

    public m(z zVar, int i10, Range range, int i11) {
        this.f3953a = zVar;
        this.f3954b = i10;
        this.f3955c = range;
        this.f3956d = i11;
    }
}
