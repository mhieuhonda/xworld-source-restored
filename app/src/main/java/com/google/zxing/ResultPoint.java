package com.google.zxing;

import com.google.zxing.common.detector.MathUtils;
import kotlinx.serialization.json.internal.b;

/* JADX INFO: loaded from: classes5.dex */
public class ResultPoint {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final float f19323x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final float f19324y;

    public ResultPoint(float f10, float f11) {
        this.f19323x = f10;
        this.f19324y = f11;
    }

    private static float crossProductZ(ResultPoint resultPoint, ResultPoint resultPoint2, ResultPoint resultPoint3) {
        float f10 = resultPoint2.f19323x;
        float f11 = resultPoint2.f19324y;
        return ((resultPoint3.f19323x - f10) * (resultPoint.f19324y - f11)) - ((resultPoint3.f19324y - f11) * (resultPoint.f19323x - f10));
    }

    public static float distance(ResultPoint resultPoint, ResultPoint resultPoint2) {
        return MathUtils.distance(resultPoint.f19323x, resultPoint.f19324y, resultPoint2.f19323x, resultPoint2.f19324y);
    }

    public static void orderBestPatterns(ResultPoint[] resultPointArr) {
        ResultPoint resultPoint;
        ResultPoint resultPoint2;
        ResultPoint resultPoint3;
        float fDistance = distance(resultPointArr[0], resultPointArr[1]);
        float fDistance2 = distance(resultPointArr[1], resultPointArr[2]);
        float fDistance3 = distance(resultPointArr[0], resultPointArr[2]);
        if (fDistance2 >= fDistance && fDistance2 >= fDistance3) {
            resultPoint = resultPointArr[0];
            resultPoint2 = resultPointArr[1];
            resultPoint3 = resultPointArr[2];
        } else if (fDistance3 < fDistance2 || fDistance3 < fDistance) {
            resultPoint = resultPointArr[2];
            resultPoint2 = resultPointArr[0];
            resultPoint3 = resultPointArr[1];
        } else {
            resultPoint = resultPointArr[1];
            resultPoint2 = resultPointArr[0];
            resultPoint3 = resultPointArr[2];
        }
        if (crossProductZ(resultPoint2, resultPoint, resultPoint3) < 0.0f) {
            ResultPoint resultPoint4 = resultPoint3;
            resultPoint3 = resultPoint2;
            resultPoint2 = resultPoint4;
        }
        resultPointArr[0] = resultPoint2;
        resultPointArr[1] = resultPoint;
        resultPointArr[2] = resultPoint3;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ResultPoint) {
            ResultPoint resultPoint = (ResultPoint) obj;
            if (this.f19323x == resultPoint.f19323x && this.f19324y == resultPoint.f19324y) {
                return true;
            }
        }
        return false;
    }

    public final float getX() {
        return this.f19323x;
    }

    public final float getY() {
        return this.f19324y;
    }

    public final int hashCode() {
        return (Float.floatToIntBits(this.f19323x) * 31) + Float.floatToIntBits(this.f19324y);
    }

    public final String toString() {
        return "(" + this.f19323x + b.COMMA + this.f19324y + ')';
    }
}
