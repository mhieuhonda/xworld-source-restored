package androidx.constraintlayout.core.motion.utils;

import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public class a extends b {
    public static final int ARC_START_FLIP = 3;
    public static final int ARC_START_HORIZONTAL = 2;
    public static final int ARC_START_LINEAR = 0;
    public static final int ARC_START_VERTICAL = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double[] f11053a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C0161a[] f11054b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f11055c = true;

    /* JADX INFO: renamed from: androidx.constraintlayout.core.motion.utils.a$a, reason: collision with other inner class name */
    public static class C0161a {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public static double[] f11056s = new double[91];

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public double[] f11057a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public double f11058b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public double f11059c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public double f11060d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public double f11061e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public double f11062f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public double f11063g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public double f11064h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public double f11065i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public double f11066j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public double f11067k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public double f11068l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public double f11069m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public double f11070n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public double f11071o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public double f11072p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public boolean f11073q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public boolean f11074r;

        public C0161a(int i10, double d10, double d11, double d12, double d13, double d14, double d15) {
            this.f11074r = false;
            this.f11073q = i10 == 1;
            this.f11059c = d10;
            this.f11060d = d11;
            this.f11065i = 1.0d / (d11 - d10);
            if (3 == i10) {
                this.f11074r = true;
            }
            double d16 = d14 - d12;
            double d17 = d15 - d13;
            if (!this.f11074r && Math.abs(d16) >= 0.001d && Math.abs(d17) >= 0.001d) {
                this.f11057a = new double[101];
                boolean z10 = this.f11073q;
                this.f11066j = d16 * ((double) (z10 ? -1 : 1));
                this.f11067k = d17 * ((double) (z10 ? 1 : -1));
                this.f11068l = z10 ? d14 : d12;
                this.f11069m = z10 ? d13 : d15;
                a(d12, d13, d14, d15);
                this.f11070n = this.f11058b * this.f11065i;
                return;
            }
            this.f11074r = true;
            this.f11061e = d12;
            this.f11062f = d14;
            this.f11063g = d13;
            this.f11064h = d15;
            double dHypot = Math.hypot(d17, d16);
            this.f11058b = dHypot;
            this.f11070n = dHypot * this.f11065i;
            double d18 = this.f11060d;
            double d19 = this.f11059c;
            this.f11068l = d16 / (d18 - d19);
            this.f11069m = d17 / (d18 - d19);
        }

        public final void a(double d10, double d11, double d12, double d13) {
            double d14 = d12 - d10;
            double d15 = d11 - d13;
            int i10 = 0;
            double dHypot = androidx.camera.video.b.AUDIO_AMPLITUDE_NONE;
            double d16 = androidx.camera.video.b.AUDIO_AMPLITUDE_NONE;
            double d17 = androidx.camera.video.b.AUDIO_AMPLITUDE_NONE;
            while (true) {
                if (i10 >= f11056s.length) {
                    break;
                }
                int i11 = i10;
                double radians = Math.toRadians((((double) i10) * 90.0d) / ((double) (r15.length - 1)));
                double dSin = Math.sin(radians) * d14;
                double dCos = Math.cos(radians) * d15;
                if (i11 > 0) {
                    dHypot += Math.hypot(dSin - d16, dCos - d17);
                    f11056s[i11] = dHypot;
                }
                i10 = i11 + 1;
                d16 = dSin;
                d17 = dCos;
            }
            this.f11058b = dHypot;
            int i12 = 0;
            while (true) {
                double[] dArr = f11056s;
                if (i12 >= dArr.length) {
                    break;
                }
                dArr[i12] = dArr[i12] / dHypot;
                i12++;
            }
            int i13 = 0;
            while (true) {
                if (i13 >= this.f11057a.length) {
                    return;
                }
                double length = ((double) i13) / ((double) (r1.length - 1));
                int iBinarySearch = Arrays.binarySearch(f11056s, length);
                if (iBinarySearch >= 0) {
                    this.f11057a[i13] = ((double) iBinarySearch) / ((double) (f11056s.length - 1));
                } else if (iBinarySearch == -1) {
                    this.f11057a[i13] = 0.0d;
                } else {
                    int i14 = -iBinarySearch;
                    int i15 = i14 - 2;
                    double[] dArr2 = f11056s;
                    double d18 = dArr2[i15];
                    this.f11057a[i13] = (((double) i15) + ((length - d18) / (dArr2[i14 - 1] - d18))) / ((double) (dArr2.length - 1));
                }
                i13++;
            }
        }

        public double b() {
            double d10 = this.f11066j * this.f11072p;
            double dHypot = this.f11070n / Math.hypot(d10, (-this.f11067k) * this.f11071o);
            return this.f11073q ? (-d10) * dHypot : d10 * dHypot;
        }

        public double c() {
            double d10 = this.f11066j * this.f11072p;
            double d11 = (-this.f11067k) * this.f11071o;
            double dHypot = this.f11070n / Math.hypot(d10, d11);
            return this.f11073q ? (-d11) * dHypot : d11 * dHypot;
        }

        public double d() {
            return this.f11068l + (this.f11066j * this.f11071o);
        }

        public double e() {
            return this.f11069m + (this.f11067k * this.f11072p);
        }

        public double f(double d10) {
            if (d10 <= androidx.camera.video.b.AUDIO_AMPLITUDE_NONE) {
                return androidx.camera.video.b.AUDIO_AMPLITUDE_NONE;
            }
            if (d10 >= 1.0d) {
                return 1.0d;
            }
            double[] dArr = this.f11057a;
            double length = d10 * ((double) (dArr.length - 1));
            int i10 = (int) length;
            double d11 = length - ((double) i10);
            double d12 = dArr[i10];
            return d12 + (d11 * (dArr[i10 + 1] - d12));
        }

        public void g(double d10) {
            double dF = f((this.f11073q ? this.f11060d - d10 : d10 - this.f11059c) * this.f11065i) * 1.5707963267948966d;
            this.f11071o = Math.sin(dF);
            this.f11072p = Math.cos(dF);
        }

        public double getLinearDX(double d10) {
            return this.f11068l;
        }

        public double getLinearDY(double d10) {
            return this.f11069m;
        }

        public double getLinearX(double d10) {
            double d11 = (d10 - this.f11059c) * this.f11065i;
            double d12 = this.f11061e;
            return d12 + (d11 * (this.f11062f - d12));
        }

        public double getLinearY(double d10) {
            double d11 = (d10 - this.f11059c) * this.f11065i;
            double d12 = this.f11063g;
            return d12 + (d11 * (this.f11064h - d12));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public a(int[] r24, double[] r25, double[][] r26) {
        /*
            r23 = this;
            r0 = r23
            r1 = r25
            r0.<init>()
            r2 = 1
            r0.f11055c = r2
            r0.f11053a = r1
            int r3 = r1.length
            int r3 = r3 - r2
            androidx.constraintlayout.core.motion.utils.a$a[] r3 = new androidx.constraintlayout.core.motion.utils.a.C0161a[r3]
            r0.f11054b = r3
            r3 = 0
            r5 = r2
            r6 = r5
            r4 = r3
        L16:
            androidx.constraintlayout.core.motion.utils.a$a[] r7 = r0.f11054b
            int r8 = r7.length
            if (r4 >= r8) goto L55
            r8 = r24[r4]
            r9 = 3
            if (r8 == 0) goto L32
            if (r8 == r2) goto L30
            r10 = 2
            if (r8 == r10) goto L2e
            if (r8 == r9) goto L29
            r9 = r6
            goto L32
        L29:
            if (r5 != r2) goto L30
            goto L2e
        L2c:
            r9 = r5
            goto L32
        L2e:
            r5 = r10
            goto L2c
        L30:
            r5 = r2
            goto L2c
        L32:
            androidx.constraintlayout.core.motion.utils.a$a r8 = new androidx.constraintlayout.core.motion.utils.a$a
            r10 = r1[r4]
            int r6 = r4 + 1
            r12 = r1[r6]
            r14 = r26[r4]
            r15 = r14[r3]
            r17 = r14[r2]
            r14 = r26[r6]
            r19 = r14[r3]
            r21 = r14[r2]
            r14 = r15
            r16 = r17
            r18 = r19
            r20 = r21
            r8.<init>(r9, r10, r12, r14, r16, r18, r20)
            r7[r4] = r8
            r4 = r6
            r6 = r9
            goto L16
        L55:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.a.<init>(int[], double[], double[][]):void");
    }

    @Override // androidx.constraintlayout.core.motion.utils.b
    public void getPos(double d10, double[] dArr) {
        if (this.f11055c) {
            C0161a[] c0161aArr = this.f11054b;
            C0161a c0161a = c0161aArr[0];
            double d11 = c0161a.f11059c;
            if (d10 < d11) {
                double d12 = d10 - d11;
                if (c0161a.f11074r) {
                    dArr[0] = c0161a.getLinearX(d11) + (this.f11054b[0].getLinearDX(d11) * d12);
                    dArr[1] = this.f11054b[0].getLinearY(d11) + (d12 * this.f11054b[0].getLinearDY(d11));
                    return;
                } else {
                    c0161a.g(d11);
                    dArr[0] = this.f11054b[0].d() + (this.f11054b[0].b() * d12);
                    dArr[1] = this.f11054b[0].e() + (d12 * this.f11054b[0].c());
                    return;
                }
            }
            if (d10 > c0161aArr[c0161aArr.length - 1].f11060d) {
                double d13 = c0161aArr[c0161aArr.length - 1].f11060d;
                double d14 = d10 - d13;
                int length = c0161aArr.length - 1;
                C0161a c0161a2 = c0161aArr[length];
                if (c0161a2.f11074r) {
                    dArr[0] = c0161a2.getLinearX(d13) + (this.f11054b[length].getLinearDX(d13) * d14);
                    dArr[1] = this.f11054b[length].getLinearY(d13) + (d14 * this.f11054b[length].getLinearDY(d13));
                    return;
                } else {
                    c0161a2.g(d10);
                    dArr[0] = this.f11054b[length].d() + (this.f11054b[length].b() * d14);
                    dArr[1] = this.f11054b[length].e() + (d14 * this.f11054b[length].c());
                    return;
                }
            }
        } else {
            C0161a[] c0161aArr2 = this.f11054b;
            double d15 = c0161aArr2[0].f11059c;
            if (d10 < d15) {
                d10 = d15;
            }
            if (d10 > c0161aArr2[c0161aArr2.length - 1].f11060d) {
                d10 = c0161aArr2[c0161aArr2.length - 1].f11060d;
            }
        }
        int i10 = 0;
        while (true) {
            C0161a[] c0161aArr3 = this.f11054b;
            if (i10 >= c0161aArr3.length) {
                return;
            }
            C0161a c0161a3 = c0161aArr3[i10];
            if (d10 <= c0161a3.f11060d) {
                if (c0161a3.f11074r) {
                    dArr[0] = c0161a3.getLinearX(d10);
                    dArr[1] = this.f11054b[i10].getLinearY(d10);
                    return;
                } else {
                    c0161a3.g(d10);
                    dArr[0] = this.f11054b[i10].d();
                    dArr[1] = this.f11054b[i10].e();
                    return;
                }
            }
            i10++;
        }
    }

    @Override // androidx.constraintlayout.core.motion.utils.b
    public void getSlope(double d10, double[] dArr) {
        C0161a[] c0161aArr = this.f11054b;
        double d11 = c0161aArr[0].f11059c;
        if (d10 < d11) {
            d10 = d11;
        } else if (d10 > c0161aArr[c0161aArr.length - 1].f11060d) {
            d10 = c0161aArr[c0161aArr.length - 1].f11060d;
        }
        int i10 = 0;
        while (true) {
            C0161a[] c0161aArr2 = this.f11054b;
            if (i10 >= c0161aArr2.length) {
                return;
            }
            C0161a c0161a = c0161aArr2[i10];
            if (d10 <= c0161a.f11060d) {
                if (c0161a.f11074r) {
                    dArr[0] = c0161a.getLinearDX(d10);
                    dArr[1] = this.f11054b[i10].getLinearDY(d10);
                    return;
                } else {
                    c0161a.g(d10);
                    dArr[0] = this.f11054b[i10].b();
                    dArr[1] = this.f11054b[i10].c();
                    return;
                }
            }
            i10++;
        }
    }

    @Override // androidx.constraintlayout.core.motion.utils.b
    public double[] getTimePoints() {
        return this.f11053a;
    }

    @Override // androidx.constraintlayout.core.motion.utils.b
    public double getSlope(double d10, int i10) {
        C0161a[] c0161aArr = this.f11054b;
        int i11 = 0;
        double d11 = c0161aArr[0].f11059c;
        if (d10 < d11) {
            d10 = d11;
        }
        if (d10 > c0161aArr[c0161aArr.length - 1].f11060d) {
            d10 = c0161aArr[c0161aArr.length - 1].f11060d;
        }
        while (true) {
            C0161a[] c0161aArr2 = this.f11054b;
            if (i11 >= c0161aArr2.length) {
                return Double.NaN;
            }
            C0161a c0161a = c0161aArr2[i11];
            if (d10 <= c0161a.f11060d) {
                if (c0161a.f11074r) {
                    if (i10 == 0) {
                        return c0161a.getLinearDX(d10);
                    }
                    return c0161a.getLinearDY(d10);
                }
                c0161a.g(d10);
                if (i10 == 0) {
                    return this.f11054b[i11].b();
                }
                return this.f11054b[i11].c();
            }
            i11++;
        }
    }

    @Override // androidx.constraintlayout.core.motion.utils.b
    public void getPos(double d10, float[] fArr) {
        if (this.f11055c) {
            C0161a[] c0161aArr = this.f11054b;
            C0161a c0161a = c0161aArr[0];
            double d11 = c0161a.f11059c;
            if (d10 < d11) {
                double d12 = d10 - d11;
                if (c0161a.f11074r) {
                    fArr[0] = (float) (c0161a.getLinearX(d11) + (this.f11054b[0].getLinearDX(d11) * d12));
                    fArr[1] = (float) (this.f11054b[0].getLinearY(d11) + (d12 * this.f11054b[0].getLinearDY(d11)));
                    return;
                } else {
                    c0161a.g(d11);
                    fArr[0] = (float) (this.f11054b[0].d() + (this.f11054b[0].b() * d12));
                    fArr[1] = (float) (this.f11054b[0].e() + (d12 * this.f11054b[0].c()));
                    return;
                }
            }
            if (d10 > c0161aArr[c0161aArr.length - 1].f11060d) {
                double d13 = c0161aArr[c0161aArr.length - 1].f11060d;
                double d14 = d10 - d13;
                int length = c0161aArr.length - 1;
                C0161a c0161a2 = c0161aArr[length];
                if (c0161a2.f11074r) {
                    fArr[0] = (float) (c0161a2.getLinearX(d13) + (this.f11054b[length].getLinearDX(d13) * d14));
                    fArr[1] = (float) (this.f11054b[length].getLinearY(d13) + (d14 * this.f11054b[length].getLinearDY(d13)));
                    return;
                } else {
                    c0161a2.g(d10);
                    fArr[0] = (float) this.f11054b[length].d();
                    fArr[1] = (float) this.f11054b[length].e();
                    return;
                }
            }
        } else {
            C0161a[] c0161aArr2 = this.f11054b;
            double d15 = c0161aArr2[0].f11059c;
            if (d10 < d15) {
                d10 = d15;
            } else if (d10 > c0161aArr2[c0161aArr2.length - 1].f11060d) {
                d10 = c0161aArr2[c0161aArr2.length - 1].f11060d;
            }
        }
        int i10 = 0;
        while (true) {
            C0161a[] c0161aArr3 = this.f11054b;
            if (i10 >= c0161aArr3.length) {
                return;
            }
            C0161a c0161a3 = c0161aArr3[i10];
            if (d10 <= c0161a3.f11060d) {
                if (c0161a3.f11074r) {
                    fArr[0] = (float) c0161a3.getLinearX(d10);
                    fArr[1] = (float) this.f11054b[i10].getLinearY(d10);
                    return;
                } else {
                    c0161a3.g(d10);
                    fArr[0] = (float) this.f11054b[i10].d();
                    fArr[1] = (float) this.f11054b[i10].e();
                    return;
                }
            }
            i10++;
        }
    }

    @Override // androidx.constraintlayout.core.motion.utils.b
    public double getPos(double d10, int i10) {
        double linearY;
        double linearDY;
        double dE;
        double dC;
        double linearY2;
        double linearDY2;
        int i11 = 0;
        if (this.f11055c) {
            C0161a[] c0161aArr = this.f11054b;
            C0161a c0161a = c0161aArr[0];
            double d11 = c0161a.f11059c;
            if (d10 < d11) {
                double d12 = d10 - d11;
                if (c0161a.f11074r) {
                    if (i10 == 0) {
                        linearY2 = c0161a.getLinearX(d11);
                        linearDY2 = this.f11054b[0].getLinearDX(d11);
                    } else {
                        linearY2 = c0161a.getLinearY(d11);
                        linearDY2 = this.f11054b[0].getLinearDY(d11);
                    }
                    return linearY2 + (d12 * linearDY2);
                }
                c0161a.g(d11);
                if (i10 == 0) {
                    dE = this.f11054b[0].d();
                    dC = this.f11054b[0].b();
                } else {
                    dE = this.f11054b[0].e();
                    dC = this.f11054b[0].c();
                }
                return dE + (d12 * dC);
            }
            if (d10 > c0161aArr[c0161aArr.length - 1].f11060d) {
                double d13 = c0161aArr[c0161aArr.length - 1].f11060d;
                double d14 = d10 - d13;
                int length = c0161aArr.length - 1;
                if (i10 == 0) {
                    linearY = c0161aArr[length].getLinearX(d13);
                    linearDY = this.f11054b[length].getLinearDX(d13);
                } else {
                    linearY = c0161aArr[length].getLinearY(d13);
                    linearDY = this.f11054b[length].getLinearDY(d13);
                }
                return linearY + (d14 * linearDY);
            }
        } else {
            C0161a[] c0161aArr2 = this.f11054b;
            double d15 = c0161aArr2[0].f11059c;
            if (d10 < d15) {
                d10 = d15;
            } else if (d10 > c0161aArr2[c0161aArr2.length - 1].f11060d) {
                d10 = c0161aArr2[c0161aArr2.length - 1].f11060d;
            }
        }
        while (true) {
            C0161a[] c0161aArr3 = this.f11054b;
            if (i11 >= c0161aArr3.length) {
                return Double.NaN;
            }
            C0161a c0161a2 = c0161aArr3[i11];
            if (d10 <= c0161a2.f11060d) {
                if (c0161a2.f11074r) {
                    if (i10 == 0) {
                        return c0161a2.getLinearX(d10);
                    }
                    return c0161a2.getLinearY(d10);
                }
                c0161a2.g(d10);
                if (i10 == 0) {
                    return this.f11054b[i11].d();
                }
                return this.f11054b[i11].e();
            }
            i11++;
        }
    }
}
