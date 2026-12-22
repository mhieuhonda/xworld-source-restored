package androidx.compose.ui.graphics.vector;

import androidx.compose.ui.graphics.a1;
import androidx.compose.ui.graphics.c5;
import androidx.compose.ui.graphics.vector.f;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float[] f9055a = new float[0];

    public static final void a(c5 c5Var, double d10, double d11, double d12, double d13, double d14, double d15, double d16, double d17, double d18) {
        double d19 = 4;
        int iCeil = (int) Math.ceil(Math.abs((d18 * d19) / 3.141592653589793d));
        double dCos = Math.cos(d16);
        double dSin = Math.sin(d16);
        double dCos2 = Math.cos(d17);
        double dSin2 = Math.sin(d17);
        double d20 = -d12;
        double d21 = d20 * dCos;
        double d22 = d13 * dSin;
        double d23 = (d21 * dSin2) - (d22 * dCos2);
        double d24 = d20 * dSin;
        double d25 = d13 * dCos;
        double d26 = (dSin2 * d24) + (dCos2 * d25);
        double d27 = d18 / ((double) iCeil);
        double d28 = d26;
        double d29 = d23;
        int i10 = 0;
        double d30 = d14;
        double d31 = d15;
        double d32 = d17;
        while (i10 < iCeil) {
            double d33 = d32 + d27;
            double dSin3 = Math.sin(d33);
            double dCos3 = Math.cos(d33);
            int i11 = i10;
            double d34 = (d10 + ((d12 * dCos) * dCos3)) - (d22 * dSin3);
            double d35 = d19;
            double d36 = d11 + (d12 * dSin * dCos3) + (d25 * dSin3);
            double d37 = (d21 * dSin3) - (d22 * dCos3);
            double d38 = (dSin3 * d24) + (dCos3 * d25);
            double d39 = d33 - d32;
            int i12 = iCeil;
            double dTan = Math.tan(d39 / ((double) 2));
            double dSin4 = (Math.sin(d39) * (Math.sqrt(d35 + ((3.0d * dTan) * dTan)) - ((double) 1))) / ((double) 3);
            c5Var.cubicTo((float) (d30 + (d29 * dSin4)), (float) (d31 + (d28 * dSin4)), (float) (d34 - (dSin4 * d37)), (float) (d36 - (dSin4 * d38)), (float) d34, (float) d36);
            dSin = dSin;
            d27 = d27;
            d30 = d34;
            d31 = d36;
            i10 = i11 + 1;
            d32 = d33;
            d28 = d38;
            iCeil = i12;
            d29 = d37;
            dCos = dCos;
            d19 = d35;
        }
    }

    public static final void b(c5 c5Var, double d10, double d11, double d12, double d13, double d14, double d15, double d16, boolean z10, boolean z11) {
        double d17;
        double d18;
        double d19 = (d16 / ((double) 180)) * 3.141592653589793d;
        double dCos = Math.cos(d19);
        double dSin = Math.sin(d19);
        double d20 = ((d10 * dCos) + (d11 * dSin)) / d14;
        double d21 = (((-d10) * dSin) + (d11 * dCos)) / d15;
        double d22 = ((d12 * dCos) + (d13 * dSin)) / d14;
        double d23 = (((-d12) * dSin) + (d13 * dCos)) / d15;
        double d24 = d20 - d22;
        double d25 = d21 - d23;
        double d26 = 2;
        double d27 = (d20 + d22) / d26;
        double d28 = (d21 + d23) / d26;
        double d29 = (d24 * d24) + (d25 * d25);
        if (d29 == androidx.camera.video.b.AUDIO_AMPLITUDE_NONE) {
            return;
        }
        double d30 = (1.0d / d29) - 0.25d;
        if (d30 < androidx.camera.video.b.AUDIO_AMPLITUDE_NONE) {
            double dSqrt = (float) (Math.sqrt(d29) / 1.99999d);
            b(c5Var, d10, d11, d12, d13, d14 * dSqrt, d15 * dSqrt, d16, z10, z11);
            return;
        }
        double dSqrt2 = Math.sqrt(d30);
        double d31 = d24 * dSqrt2;
        double d32 = dSqrt2 * d25;
        if (z10 == z11) {
            d17 = d27 - d32;
            d18 = d28 + d31;
        } else {
            d17 = d27 + d32;
            d18 = d28 - d31;
        }
        double dAtan2 = Math.atan2(d21 - d18, d20 - d17);
        double dAtan22 = Math.atan2(d23 - d18, d22 - d17) - dAtan2;
        if (z11 != (dAtan22 >= androidx.camera.video.b.AUDIO_AMPLITUDE_NONE)) {
            dAtan22 = dAtan22 > androidx.camera.video.b.AUDIO_AMPLITUDE_NONE ? dAtan22 - 6.283185307179586d : dAtan22 + 6.283185307179586d;
        }
        double d33 = d17 * d14;
        double d34 = d18 * d15;
        a(c5Var, (d33 * dCos) - (d34 * dSin), (d33 * dSin) + (d34 * dCos), d14, d15, d10, d11, d19, dAtan2, dAtan22);
    }

    @NotNull
    public static final float[] getEmptyArray() {
        return f9055a;
    }

    @NotNull
    public static final c5 toPath(@NotNull List<? extends f> list, @NotNull c5 c5Var) {
        int i10;
        float f10;
        int i11;
        f fVar;
        float f11;
        float f12;
        float x12;
        float x22;
        float y22;
        float dy2;
        float f13;
        float f14;
        float dx1;
        float dy1;
        float dy22;
        List<? extends f> list2 = list;
        c5 c5Var2 = c5Var;
        int iMo2369getFillTypeRgk1Os = c5Var2.mo2369getFillTypeRgk1Os();
        c5Var2.rewind();
        c5Var2.mo2371setFillTypeoQ8Xj4U(iMo2369getFillTypeRgk1Os);
        f fVar2 = list2.isEmpty() ? f.b.INSTANCE : list2.get(0);
        int size = list2.size();
        float f15 = 0.0f;
        int i12 = 0;
        float arcStartX = 0.0f;
        float arcStartY = 0.0f;
        float f16 = 0.0f;
        float f17 = 0.0f;
        float x10 = 0.0f;
        float y10 = 0.0f;
        while (i12 < size) {
            f fVar3 = list2.get(i12);
            if (fVar3 instanceof f.b) {
                c5Var2.close();
                c5Var2.moveTo(f16, f17);
                i10 = size;
                f10 = f15;
                i11 = i12;
                arcStartX = f16;
                x10 = arcStartX;
                arcStartY = f17;
                y10 = arcStartY;
            } else if (fVar3 instanceof f.n) {
                f.n nVar = (f.n) fVar3;
                x10 += nVar.getDx();
                y10 += nVar.getDy();
                c5Var2.relativeMoveTo(nVar.getDx(), nVar.getDy());
                i10 = size;
                f10 = f15;
                i11 = i12;
                f16 = x10;
                f17 = y10;
            } else {
                if (fVar3 instanceof f.C0143f) {
                    f.C0143f c0143f = (f.C0143f) fVar3;
                    float x11 = c0143f.getX();
                    float y11 = c0143f.getY();
                    c5Var2.moveTo(c0143f.getX(), c0143f.getY());
                    f16 = x11;
                    x10 = f16;
                    f17 = y11;
                    y10 = f17;
                } else {
                    if (fVar3 instanceof f.m) {
                        f.m mVar = (f.m) fVar3;
                        c5Var2.relativeLineTo(mVar.getDx(), mVar.getDy());
                        x10 += mVar.getDx();
                        dy2 = mVar.getDy();
                    } else {
                        if (fVar3 instanceof f.e) {
                            f.e eVar = (f.e) fVar3;
                            c5Var2.lineTo(eVar.getX(), eVar.getY());
                            x22 = eVar.getX();
                            y22 = eVar.getY();
                        } else if (fVar3 instanceof f.l) {
                            f.l lVar = (f.l) fVar3;
                            c5Var2.relativeLineTo(lVar.getDx(), f15);
                            x10 += lVar.getDx();
                        } else if (fVar3 instanceof f.d) {
                            f.d dVar = (f.d) fVar3;
                            c5Var2.lineTo(dVar.getX(), y10);
                            x10 = dVar.getX();
                        } else if (fVar3 instanceof f.r) {
                            f.r rVar = (f.r) fVar3;
                            c5Var2.relativeLineTo(f15, rVar.getDy());
                            dy2 = rVar.getDy();
                        } else if (fVar3 instanceof f.s) {
                            f.s sVar = (f.s) fVar3;
                            c5Var2.lineTo(x10, sVar.getY());
                            y10 = sVar.getY();
                        } else {
                            if (fVar3 instanceof f.k) {
                                f.k kVar = (f.k) fVar3;
                                c5Var2.relativeCubicTo(kVar.getDx1(), kVar.getDy1(), kVar.getDx2(), kVar.getDy2(), kVar.getDx3(), kVar.getDy3());
                                dx1 = kVar.getDx2() + x10;
                                dy1 = kVar.getDy2() + y10;
                                x10 += kVar.getDx3();
                                dy22 = kVar.getDy3();
                            } else {
                                if (fVar3 instanceof f.c) {
                                    f.c cVar = (f.c) fVar3;
                                    c5Var.cubicTo(cVar.getX1(), cVar.getY1(), cVar.getX2(), cVar.getY2(), cVar.getX3(), cVar.getY3());
                                    float x23 = cVar.getX2();
                                    float y23 = cVar.getY2();
                                    float x32 = cVar.getX3();
                                    float y32 = cVar.getY3();
                                    x10 = x32;
                                    y10 = y32;
                                    i10 = size;
                                    f10 = f15;
                                    i11 = i12;
                                    fVar = fVar3;
                                    arcStartX = x23;
                                    arcStartY = y23;
                                } else if (fVar3 instanceof f.p) {
                                    if (fVar2.isCurve()) {
                                        float f18 = x10 - arcStartX;
                                        f14 = y10 - arcStartY;
                                        f13 = f18;
                                    } else {
                                        f13 = f15;
                                        f14 = f13;
                                    }
                                    f.p pVar = (f.p) fVar3;
                                    c5Var.relativeCubicTo(f13, f14, pVar.getDx1(), pVar.getDy1(), pVar.getDx2(), pVar.getDy2());
                                    dx1 = pVar.getDx1() + x10;
                                    dy1 = pVar.getDy1() + y10;
                                    x10 += pVar.getDx2();
                                    dy22 = pVar.getDy2();
                                } else {
                                    if (fVar3 instanceof f.h) {
                                        if (fVar2.isCurve()) {
                                            float f19 = 2;
                                            x10 = (x10 * f19) - arcStartX;
                                            y10 = (f19 * y10) - arcStartY;
                                        }
                                        f.h hVar = (f.h) fVar3;
                                        c5Var.cubicTo(x10, y10, hVar.getX1(), hVar.getY1(), hVar.getX2(), hVar.getY2());
                                        x12 = hVar.getX1();
                                        float y12 = hVar.getY1();
                                        float x24 = hVar.getX2();
                                        float y24 = hVar.getY2();
                                        x10 = x24;
                                        y10 = y24;
                                        i10 = size;
                                        f10 = f15;
                                        i11 = i12;
                                        fVar = fVar3;
                                        arcStartY = y12;
                                    } else if (fVar3 instanceof f.o) {
                                        f.o oVar = (f.o) fVar3;
                                        c5Var.relativeQuadraticBezierTo(oVar.getDx1(), oVar.getDy1(), oVar.getDx2(), oVar.getDy2());
                                        arcStartX = oVar.getDx1() + x10;
                                        arcStartY = oVar.getDy1() + y10;
                                        x10 += oVar.getDx2();
                                        dy2 = oVar.getDy2();
                                    } else if (fVar3 instanceof f.g) {
                                        f.g gVar = (f.g) fVar3;
                                        c5Var.quadraticBezierTo(gVar.getX1(), gVar.getY1(), gVar.getX2(), gVar.getY2());
                                        arcStartX = gVar.getX1();
                                        arcStartY = gVar.getY1();
                                        x22 = gVar.getX2();
                                        y22 = gVar.getY2();
                                    } else if (fVar3 instanceof f.q) {
                                        if (fVar2.isQuad()) {
                                            f11 = x10 - arcStartX;
                                            f12 = y10 - arcStartY;
                                        } else {
                                            f11 = f15;
                                            f12 = f11;
                                        }
                                        f.q qVar = (f.q) fVar3;
                                        c5Var.relativeQuadraticBezierTo(f11, f12, qVar.getDx(), qVar.getDy());
                                        x12 = f11 + x10;
                                        float f20 = f12 + y10;
                                        x10 += qVar.getDx();
                                        y10 += qVar.getDy();
                                        arcStartY = f20;
                                        i10 = size;
                                        f10 = f15;
                                        i11 = i12;
                                        fVar = fVar3;
                                    } else if (fVar3 instanceof f.i) {
                                        if (fVar2.isQuad()) {
                                            float f21 = 2;
                                            x10 = (x10 * f21) - arcStartX;
                                            y10 = (f21 * y10) - arcStartY;
                                        }
                                        f.i iVar = (f.i) fVar3;
                                        c5Var.quadraticBezierTo(x10, y10, iVar.getX(), iVar.getY());
                                        float f22 = x10;
                                        x10 = iVar.getX();
                                        arcStartX = f22;
                                        i10 = size;
                                        f10 = f15;
                                        i11 = i12;
                                        arcStartY = y10;
                                        fVar = fVar3;
                                        y10 = iVar.getY();
                                    } else if (fVar3 instanceof f.j) {
                                        f.j jVar = (f.j) fVar3;
                                        float arcStartDx = jVar.getArcStartDx() + x10;
                                        float arcStartDy = jVar.getArcStartDy() + y10;
                                        f10 = f15;
                                        i11 = i12;
                                        fVar = fVar3;
                                        i10 = size;
                                        b(c5Var, x10, y10, arcStartDx, arcStartDy, jVar.getHorizontalEllipseRadius(), jVar.getVerticalEllipseRadius(), jVar.getTheta(), jVar.isMoreThanHalf(), jVar.isPositiveArc());
                                        f16 = f16;
                                        f17 = f17;
                                        arcStartY = arcStartDy;
                                        y10 = arcStartY;
                                        arcStartX = arcStartDx;
                                        x10 = arcStartX;
                                    } else {
                                        i10 = size;
                                        f10 = f15;
                                        i11 = i12;
                                        float f23 = f16;
                                        float f24 = f17;
                                        fVar = fVar3;
                                        if (fVar instanceof f.a) {
                                            f.a aVar = (f.a) fVar;
                                            b(c5Var, x10, y10, aVar.getArcStartX(), aVar.getArcStartY(), aVar.getHorizontalEllipseRadius(), aVar.getVerticalEllipseRadius(), aVar.getTheta(), aVar.isMoreThanHalf(), aVar.isPositiveArc());
                                            arcStartX = aVar.getArcStartX();
                                            x10 = arcStartX;
                                            arcStartY = aVar.getArcStartY();
                                            y10 = arcStartY;
                                        }
                                        f16 = f23;
                                        f17 = f24;
                                    }
                                    arcStartX = x12;
                                }
                                i12 = i11 + 1;
                                c5Var2 = c5Var;
                                fVar2 = fVar;
                                size = i10;
                                f15 = f10;
                                list2 = list;
                            }
                            y10 += dy22;
                            arcStartX = dx1;
                            arcStartY = dy1;
                        }
                        y10 = y22;
                        x10 = x22;
                    }
                    y10 += dy2;
                }
                i10 = size;
                f10 = f15;
                i11 = i12;
            }
            fVar = fVar3;
            i12 = i11 + 1;
            c5Var2 = c5Var;
            fVar2 = fVar;
            size = i10;
            f15 = f10;
            list2 = list;
        }
        return c5Var;
    }

    public static /* synthetic */ c5 toPath$default(List list, c5 c5Var, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            c5Var = a1.Path();
        }
        return toPath(list, c5Var);
    }
}
