package androidx.camera.core.impl.utils;

import android.graphics.RectF;
import android.util.Rational;
import android.util.Size;
import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static final Rational ASPECT_RATIO_4_3 = new Rational(4, 3);
    public static final Rational ASPECT_RATIO_3_4 = new Rational(3, 4);
    public static final Rational ASPECT_RATIO_16_9 = new Rational(16, 9);
    public static final Rational ASPECT_RATIO_9_16 = new Rational(9, 16);

    /* JADX INFO: renamed from: androidx.camera.core.impl.utils.a$a, reason: collision with other inner class name */
    public static final class C0021a implements Comparator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Rational f2900a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final RectF f2901b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Rational f2902c;

        public C0021a(Rational rational, Rational rational2) {
            this.f2900a = rational;
            this.f2902c = rational2 == null ? new Rational(4, 3) : rational2;
            this.f2901b = c(rational);
        }

        public final float a(RectF rectF) {
            return rectF.width() * rectF.height();
        }

        public final float b(RectF rectF, RectF rectF2) {
            return (rectF.width() < rectF2.width() ? rectF.width() : rectF2.width()) * (rectF.height() < rectF2.height() ? rectF.height() : rectF2.height());
        }

        public final RectF c(Rational rational) {
            return rational.floatValue() == this.f2902c.floatValue() ? new RectF(0.0f, 0.0f, this.f2902c.getNumerator(), this.f2902c.getDenominator()) : rational.floatValue() > this.f2902c.floatValue() ? new RectF(0.0f, 0.0f, this.f2902c.getNumerator(), (rational.getDenominator() * this.f2902c.getNumerator()) / rational.getNumerator()) : new RectF(0.0f, 0.0f, (rational.getNumerator() * this.f2902c.getDenominator()) / rational.getDenominator(), this.f2902c.getDenominator());
        }

        public final boolean d(RectF rectF, RectF rectF2) {
            return rectF.width() >= rectF2.width() && rectF.height() >= rectF2.height();
        }

        @Override // java.util.Comparator
        public int compare(Rational rational, Rational rational2) {
            if (rational.equals(rational2)) {
                return 0;
            }
            RectF rectFC = c(rational);
            RectF rectFC2 = c(rational2);
            boolean zD = d(rectFC, this.f2901b);
            boolean zD2 = d(rectFC2, this.f2901b);
            if (zD && zD2) {
                return (int) Math.signum(a(rectFC) - a(rectFC2));
            }
            if (zD) {
                return -1;
            }
            if (zD2) {
                return 1;
            }
            return -((int) Math.signum(b(rectFC, this.f2901b) - b(rectFC2, this.f2901b)));
        }
    }

    public static boolean a(Size size, Rational rational) {
        int width = size.getWidth();
        int height = size.getHeight();
        Rational rational2 = new Rational(rational.getDenominator(), rational.getNumerator());
        int i10 = width % 16;
        if (i10 == 0 && height % 16 == 0) {
            return b(Math.max(0, height + (-16)), width, rational) || b(Math.max(0, width + (-16)), height, rational2);
        }
        if (i10 == 0) {
            return b(height, width, rational);
        }
        if (height % 16 == 0) {
            return b(width, height, rational2);
        }
        return false;
    }

    public static boolean b(int i10, int i11, Rational rational) {
        androidx.core.util.i.checkArgument(i11 % 16 == 0);
        double numerator = ((double) (i10 * rational.getNumerator())) / ((double) rational.getDenominator());
        return numerator > ((double) Math.max(0, i11 + (-16))) && numerator < ((double) (i11 + 16));
    }

    public static boolean hasMatchingAspectRatio(Size size, Rational rational) {
        return hasMatchingAspectRatio(size, rational, s2.c.RESOLUTION_VGA);
    }

    public static boolean hasMatchingAspectRatio(Size size, Rational rational, Size size2) {
        if (rational == null) {
            return false;
        }
        if (rational.equals(new Rational(size.getWidth(), size.getHeight()))) {
            return true;
        }
        if (s2.c.getArea(size) >= s2.c.getArea(size2)) {
            return a(size, rational);
        }
        return false;
    }
}
