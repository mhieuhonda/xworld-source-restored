package androidx.camera.core.impl;

import android.util.Range;
import android.util.Size;
import androidx.camera.core.impl.o3;

/* JADX INFO: loaded from: classes.dex */
public final class p extends o3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Size f2817a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Size f2818b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.camera.core.p0 f2819c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f2820d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Range f2821e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Config f2822f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f2823g;

    public static final class b extends o3.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Size f2824a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Size f2825b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public androidx.camera.core.p0 f2826c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Integer f2827d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Range f2828e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public Config f2829f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public Boolean f2830g;

        @Override // androidx.camera.core.impl.o3.a
        public o3 build() {
            String str = "";
            if (this.f2824a == null) {
                str = " resolution";
            }
            if (this.f2825b == null) {
                str = str + " originalConfiguredResolution";
            }
            if (this.f2826c == null) {
                str = str + " dynamicRange";
            }
            if (this.f2827d == null) {
                str = str + " sessionType";
            }
            if (this.f2828e == null) {
                str = str + " expectedFrameRateRange";
            }
            if (this.f2830g == null) {
                str = str + " zslDisabled";
            }
            if (str.isEmpty()) {
                return new p(this.f2824a, this.f2825b, this.f2826c, this.f2827d.intValue(), this.f2828e, this.f2829f, this.f2830g.booleanValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // androidx.camera.core.impl.o3.a
        public o3.a setDynamicRange(androidx.camera.core.p0 p0Var) {
            if (p0Var == null) {
                throw new NullPointerException("Null dynamicRange");
            }
            this.f2826c = p0Var;
            return this;
        }

        @Override // androidx.camera.core.impl.o3.a
        public o3.a setExpectedFrameRateRange(Range<Integer> range) {
            if (range == null) {
                throw new NullPointerException("Null expectedFrameRateRange");
            }
            this.f2828e = range;
            return this;
        }

        @Override // androidx.camera.core.impl.o3.a
        public o3.a setImplementationOptions(Config config) {
            this.f2829f = config;
            return this;
        }

        @Override // androidx.camera.core.impl.o3.a
        public o3.a setOriginalConfiguredResolution(Size size) {
            if (size == null) {
                throw new NullPointerException("Null originalConfiguredResolution");
            }
            this.f2825b = size;
            return this;
        }

        @Override // androidx.camera.core.impl.o3.a
        public o3.a setResolution(Size size) {
            if (size == null) {
                throw new NullPointerException("Null resolution");
            }
            this.f2824a = size;
            return this;
        }

        @Override // androidx.camera.core.impl.o3.a
        public o3.a setSessionType(int i10) {
            this.f2827d = Integer.valueOf(i10);
            return this;
        }

        @Override // androidx.camera.core.impl.o3.a
        public o3.a setZslDisabled(boolean z10) {
            this.f2830g = Boolean.valueOf(z10);
            return this;
        }

        public b() {
        }

        public b(o3 o3Var) {
            this.f2824a = o3Var.getResolution();
            this.f2825b = o3Var.getOriginalConfiguredResolution();
            this.f2826c = o3Var.getDynamicRange();
            this.f2827d = Integer.valueOf(o3Var.getSessionType());
            this.f2828e = o3Var.getExpectedFrameRateRange();
            this.f2829f = o3Var.getImplementationOptions();
            this.f2830g = Boolean.valueOf(o3Var.getZslDisabled());
        }
    }

    public boolean equals(Object obj) {
        Config config;
        if (obj == this) {
            return true;
        }
        if (obj instanceof o3) {
            o3 o3Var = (o3) obj;
            if (this.f2817a.equals(o3Var.getResolution()) && this.f2818b.equals(o3Var.getOriginalConfiguredResolution()) && this.f2819c.equals(o3Var.getDynamicRange()) && this.f2820d == o3Var.getSessionType() && this.f2821e.equals(o3Var.getExpectedFrameRateRange()) && ((config = this.f2822f) != null ? config.equals(o3Var.getImplementationOptions()) : o3Var.getImplementationOptions() == null) && this.f2823g == o3Var.getZslDisabled()) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.camera.core.impl.o3
    public androidx.camera.core.p0 getDynamicRange() {
        return this.f2819c;
    }

    @Override // androidx.camera.core.impl.o3
    public Range<Integer> getExpectedFrameRateRange() {
        return this.f2821e;
    }

    @Override // androidx.camera.core.impl.o3
    public Config getImplementationOptions() {
        return this.f2822f;
    }

    @Override // androidx.camera.core.impl.o3
    public Size getOriginalConfiguredResolution() {
        return this.f2818b;
    }

    @Override // androidx.camera.core.impl.o3
    public Size getResolution() {
        return this.f2817a;
    }

    @Override // androidx.camera.core.impl.o3
    public int getSessionType() {
        return this.f2820d;
    }

    @Override // androidx.camera.core.impl.o3
    public boolean getZslDisabled() {
        return this.f2823g;
    }

    public int hashCode() {
        int iHashCode = (((((((((this.f2817a.hashCode() ^ 1000003) * 1000003) ^ this.f2818b.hashCode()) * 1000003) ^ this.f2819c.hashCode()) * 1000003) ^ this.f2820d) * 1000003) ^ this.f2821e.hashCode()) * 1000003;
        Config config = this.f2822f;
        return ((iHashCode ^ (config == null ? 0 : config.hashCode())) * 1000003) ^ (this.f2823g ? 1231 : 1237);
    }

    @Override // androidx.camera.core.impl.o3
    public o3.a toBuilder() {
        return new b(this);
    }

    public String toString() {
        return "StreamSpec{resolution=" + this.f2817a + ", originalConfiguredResolution=" + this.f2818b + ", dynamicRange=" + this.f2819c + ", sessionType=" + this.f2820d + ", expectedFrameRateRange=" + this.f2821e + ", implementationOptions=" + this.f2822f + ", zslDisabled=" + this.f2823g + "}";
    }

    public p(Size size, Size size2, androidx.camera.core.p0 p0Var, int i10, Range range, Config config, boolean z10) {
        this.f2817a = size;
        this.f2818b = size2;
        this.f2819c = p0Var;
        this.f2820d = i10;
        this.f2821e = range;
        this.f2822f = config;
        this.f2823g = z10;
    }
}
