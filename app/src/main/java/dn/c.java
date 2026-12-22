package dn;

import android.graphics.PointF;
import android.graphics.Rect;
import com.google.mlkit.vision.face.Face;
import com.google.mlkit.vision.face.FaceLandmark;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c {

    @NotNull
    public static final c INSTANCE = new c();

    public final float a(PointF pointF, PointF pointF2) {
        float f10 = pointF.x - pointF2.x;
        float f11 = pointF.y - pointF2.y;
        return (f10 * f10) + (f11 * f11);
    }

    public final boolean isFaceInDetectionRect(@NotNull Face face, int i10) {
        int i11;
        Intrinsics.checkNotNullParameter(face, "face");
        Rect boundingBox = face.getBoundingBox();
        Intrinsics.checkNotNullExpressionValue(boundingBox, "getBoundingBox(...)");
        int iCenterX = boundingBox.centerX();
        int iCenterY = boundingBox.centerY();
        int i12 = i10 / 8;
        int i13 = i12 * 2;
        if (iCenterX >= i13 && iCenterX <= (i11 = i12 * 6) && iCenterY >= i13 && iCenterY <= i11) {
            int iWidth = boundingBox.width();
            int iHeight = boundingBox.height();
            int i14 = i12 * 3;
            if (iWidth >= i14 && iWidth <= i11 && iHeight >= i14 && iHeight <= i11) {
                return true;
            }
        }
        return false;
    }

    public final boolean isFacing(@NotNull Face face) {
        Intrinsics.checkNotNullParameter(face, "face");
        return face.getHeadEulerAngleZ() < 7.78f && face.getHeadEulerAngleZ() > -7.78f && face.getHeadEulerAngleY() < 11.8f && face.getHeadEulerAngleY() > -11.8f && face.getHeadEulerAngleX() < 19.8f && face.getHeadEulerAngleX() > -19.8f;
    }

    public final boolean isMouthOpened(@NotNull Face face) {
        PointF position;
        FaceLandmark landmark;
        PointF position2;
        FaceLandmark landmark2;
        PointF position3;
        Intrinsics.checkNotNullParameter(face, "face");
        FaceLandmark landmark3 = face.getLandmark(5);
        if (landmark3 != null && (position = landmark3.getPosition()) != null && (landmark = face.getLandmark(11)) != null && (position2 = landmark.getPosition()) != null && (landmark2 = face.getLandmark(0)) != null && (position3 = landmark2.getPosition()) != null) {
            float fA = a(position2, position3);
            float fA2 = a(position, position3);
            if (((double) (((float) Math.acos(((fA + fA2) - a(position, position2)) / ((2 * ((float) Math.sqrt(fA))) * ((float) Math.sqrt(fA2))))) * 180)) / 3.141592653589793d < 115.0d) {
                return true;
            }
        }
        return false;
    }
}
