package com.airbnb.lottie.utils;

import android.graphics.Path;
import android.graphics.PointF;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final PointF f17535a = new PointF();

    public static int a(int i10, int i11) {
        int i12 = i10 / i11;
        return (((i10 ^ i11) >= 0) || i10 % i11 == 0) ? i12 : i12 - 1;
    }

    public static PointF addPoints(PointF pointF, PointF pointF2) {
        return new PointF(pointF.x + pointF2.x, pointF.y + pointF2.y);
    }

    public static int b(float f10, float f11) {
        return c((int) f10, (int) f11);
    }

    public static int c(int i10, int i11) {
        return i10 - (i11 * a(i10, i11));
    }

    public static int clamp(int i10, int i11, int i12) {
        return Math.max(i11, Math.min(i12, i10));
    }

    public static boolean contains(float f10, float f11, float f12) {
        return f10 >= f11 && f10 <= f12;
    }

    public static void getPathFromData(e7.i iVar, Path path) {
        Path path2;
        path.reset();
        PointF initialPoint = iVar.getInitialPoint();
        path.moveTo(initialPoint.x, initialPoint.y);
        f17535a.set(initialPoint.x, initialPoint.y);
        int i10 = 0;
        while (i10 < iVar.getCurves().size()) {
            c7.a aVar = iVar.getCurves().get(i10);
            PointF controlPoint1 = aVar.getControlPoint1();
            PointF controlPoint2 = aVar.getControlPoint2();
            PointF vertex = aVar.getVertex();
            PointF pointF = f17535a;
            if (controlPoint1.equals(pointF) && controlPoint2.equals(vertex)) {
                path.lineTo(vertex.x, vertex.y);
                path2 = path;
            } else {
                path2 = path;
                path2.cubicTo(controlPoint1.x, controlPoint1.y, controlPoint2.x, controlPoint2.y, vertex.x, vertex.y);
            }
            pointF.set(vertex.x, vertex.y);
            i10++;
            path = path2;
        }
        Path path3 = path;
        if (iVar.isClosed()) {
            path3.close();
        }
    }

    public static double lerp(double d10, double d11, double d12) {
        return d10 + (d12 * (d11 - d10));
    }

    public static void resolveKeyPath(c7.d dVar, int i10, List<c7.d> list, c7.d dVar2, com.airbnb.lottie.animation.content.k kVar) {
        if (dVar.fullyResolvesTo(kVar.getName(), i10)) {
            list.add(dVar2.addKey(kVar.getName()).resolve(kVar));
        }
    }

    public static float clamp(float f10, float f11, float f12) {
        return Math.max(f11, Math.min(f12, f10));
    }

    public static float lerp(float f10, float f11, float f12) {
        return f10 + (f12 * (f11 - f10));
    }

    public static double clamp(double d10, double d11, double d12) {
        return Math.max(d11, Math.min(d12, d10));
    }

    public static int lerp(int i10, int i11, float f10) {
        return (int) (i10 + (f10 * (i11 - i10)));
    }
}
