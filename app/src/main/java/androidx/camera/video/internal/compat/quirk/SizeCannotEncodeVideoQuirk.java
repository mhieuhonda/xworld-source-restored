package androidx.camera.video.internal.compat.quirk;

import android.graphics.Rect;
import android.os.Build;
import android.util.Size;
import androidx.camera.core.impl.c3;
import androidx.camera.core.impl.utils.a0;
import androidx.camera.video.internal.encoder.r1;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class SizeCannotEncodeVideoQuirk implements c3 {
    public static Set a() {
        return b() ? new HashSet(Collections.singletonList(new Size(720, 1280))) : Collections.EMPTY_SET;
    }

    private static boolean b() {
        return "motorola".equalsIgnoreCase(Build.BRAND) && "moto c".equalsIgnoreCase(Build.MODEL);
    }

    public static boolean c() {
        return b();
    }

    public Rect adjustCropRectForProblematicEncodeSize(Rect rect, int i10, r1 r1Var) {
        Size sizeRotateSize = a0.rotateSize(a0.rectToSize(rect), i10);
        if (!isProblematicEncodeSize(sizeRotateSize)) {
            return rect;
        }
        int heightAlignment = r1Var != null ? r1Var.getHeightAlignment() / 2 : 8;
        Rect rect2 = new Rect(rect);
        if (rect.width() == sizeRotateSize.getHeight()) {
            rect2.left += heightAlignment;
            rect2.right -= heightAlignment;
            return rect2;
        }
        rect2.top += heightAlignment;
        rect2.bottom -= heightAlignment;
        return rect2;
    }

    public boolean isProblematicEncodeSize(Size size) {
        return a().contains(size);
    }
}
