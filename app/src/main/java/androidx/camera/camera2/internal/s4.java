package androidx.camera.camera2.internal;

import android.util.Size;
import androidx.camera.core.impl.StreamUseCase;
import androidx.camera.core.impl.SurfaceConfig;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class s4 {
    public static List a(SurfaceConfig.ConfigSize configSize, SurfaceConfig.ConfigSize configSize2) {
        ArrayList arrayList = new ArrayList();
        SurfaceConfig.ConfigType configType = SurfaceConfig.ConfigType.PRIV;
        arrayList.add(new androidx.camera.core.impl.p3(SurfaceConfig.create(configType, configSize), SurfaceConfig.create(SurfaceConfig.ConfigType.JPEG, configSize2)));
        arrayList.add(new androidx.camera.core.impl.p3(SurfaceConfig.create(configType, configSize), SurfaceConfig.create(SurfaceConfig.ConfigType.JPEG_R, configSize2)));
        return arrayList;
    }

    public static List<androidx.camera.core.impl.p3> generateHighSpeedSupportedCombinationList(Size size, androidx.camera.core.impl.q3 q3Var) {
        ArrayList arrayList = new ArrayList();
        SurfaceConfig surfaceConfigTransformSurfaceConfig = SurfaceConfig.transformSurfaceConfig(34, size, q3Var);
        androidx.camera.core.impl.p3 p3Var = new androidx.camera.core.impl.p3();
        p3Var.addSurfaceConfig(surfaceConfigTransformSurfaceConfig);
        arrayList.add(p3Var);
        androidx.camera.core.impl.p3 p3Var2 = new androidx.camera.core.impl.p3();
        p3Var2.addSurfaceConfig(surfaceConfigTransformSurfaceConfig);
        p3Var2.addSurfaceConfig(surfaceConfigTransformSurfaceConfig);
        arrayList.add(p3Var2);
        return arrayList;
    }

    public static List<androidx.camera.core.impl.p3> generateQueryableFcqCombinations() {
        ArrayList arrayList = new ArrayList();
        SurfaceConfig.ConfigType configType = SurfaceConfig.ConfigType.PRIV;
        SurfaceConfig.ConfigSize configSize = SurfaceConfig.ConfigSize.S1080P_16_9;
        arrayList.add(new androidx.camera.core.impl.p3(SurfaceConfig.create(configType, configSize)));
        SurfaceConfig.ConfigSize configSize2 = SurfaceConfig.ConfigSize.S720P_16_9;
        arrayList.add(new androidx.camera.core.impl.p3(SurfaceConfig.create(configType, configSize2)));
        SurfaceConfig.ConfigSize configSize3 = SurfaceConfig.ConfigSize.MAXIMUM_16_9;
        arrayList.addAll(a(configSize, configSize3));
        SurfaceConfig.ConfigSize configSize4 = SurfaceConfig.ConfigSize.UHD;
        arrayList.addAll(a(configSize, configSize4));
        arrayList.addAll(a(configSize, SurfaceConfig.ConfigSize.S1440P_16_9));
        arrayList.addAll(a(configSize, configSize));
        arrayList.addAll(a(configSize2, configSize3));
        arrayList.addAll(a(configSize2, configSize4));
        arrayList.addAll(a(configSize2, configSize));
        SurfaceConfig.ConfigSize configSize5 = SurfaceConfig.ConfigSize.X_VGA;
        SurfaceConfig.ConfigSize configSize6 = SurfaceConfig.ConfigSize.MAXIMUM_4_3;
        arrayList.addAll(a(configSize5, configSize6));
        arrayList.addAll(a(SurfaceConfig.ConfigSize.S1080P_4_3, configSize6));
        return arrayList;
    }

    public static List<androidx.camera.core.impl.p3> generateSupportedCombinationList(int i10, boolean z10, boolean z11) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(getLegacySupportedCombinationList());
        if (i10 == 0 || i10 == 4 || i10 == 1 || i10 == 3) {
            arrayList.addAll(getLimitedSupportedCombinationList());
        }
        if (i10 == 1 || i10 == 3) {
            arrayList.addAll(getFullSupportedCombinationList());
        }
        if (z10) {
            arrayList.addAll(getRAWSupportedCombinationList());
        }
        if (z11 && i10 == 0) {
            arrayList.addAll(getBurstSupportedCombinationList());
        }
        if (i10 == 3) {
            arrayList.addAll(getLevel3SupportedCombinationList());
        }
        return arrayList;
    }

    public static List<androidx.camera.core.impl.p3> get10BitSupportedCombinationList() {
        ArrayList arrayList = new ArrayList();
        androidx.camera.core.impl.p3 p3Var = new androidx.camera.core.impl.p3();
        SurfaceConfig.ConfigType configType = SurfaceConfig.ConfigType.PRIV;
        SurfaceConfig.ConfigSize configSize = SurfaceConfig.ConfigSize.MAXIMUM;
        p3Var.addSurfaceConfig(SurfaceConfig.create(configType, configSize));
        arrayList.add(p3Var);
        androidx.camera.core.impl.p3 p3Var2 = new androidx.camera.core.impl.p3();
        SurfaceConfig.ConfigType configType2 = SurfaceConfig.ConfigType.YUV;
        p3Var2.addSurfaceConfig(SurfaceConfig.create(configType2, configSize));
        arrayList.add(p3Var2);
        androidx.camera.core.impl.p3 p3Var3 = new androidx.camera.core.impl.p3();
        SurfaceConfig.ConfigSize configSize2 = SurfaceConfig.ConfigSize.PREVIEW;
        p3Var3.addSurfaceConfig(SurfaceConfig.create(configType, configSize2));
        SurfaceConfig.ConfigType configType3 = SurfaceConfig.ConfigType.JPEG;
        p3Var3.addSurfaceConfig(SurfaceConfig.create(configType3, configSize));
        arrayList.add(p3Var3);
        androidx.camera.core.impl.p3 p3Var4 = new androidx.camera.core.impl.p3();
        p3Var4.addSurfaceConfig(SurfaceConfig.create(configType, configSize2));
        p3Var4.addSurfaceConfig(SurfaceConfig.create(configType2, configSize));
        arrayList.add(p3Var4);
        androidx.camera.core.impl.p3 p3Var5 = new androidx.camera.core.impl.p3();
        p3Var5.addSurfaceConfig(SurfaceConfig.create(configType2, configSize2));
        p3Var5.addSurfaceConfig(SurfaceConfig.create(configType2, configSize));
        arrayList.add(p3Var5);
        androidx.camera.core.impl.p3 p3Var6 = new androidx.camera.core.impl.p3();
        p3Var6.addSurfaceConfig(SurfaceConfig.create(configType, configSize2));
        SurfaceConfig.ConfigSize configSize3 = SurfaceConfig.ConfigSize.RECORD;
        p3Var6.addSurfaceConfig(SurfaceConfig.create(configType, configSize3));
        arrayList.add(p3Var6);
        androidx.camera.core.impl.p3 p3Var7 = new androidx.camera.core.impl.p3();
        p3Var7.addSurfaceConfig(SurfaceConfig.create(configType, configSize2));
        p3Var7.addSurfaceConfig(SurfaceConfig.create(configType, configSize3));
        p3Var7.addSurfaceConfig(SurfaceConfig.create(configType2, configSize3));
        arrayList.add(p3Var7);
        androidx.camera.core.impl.p3 p3Var8 = new androidx.camera.core.impl.p3();
        p3Var8.addSurfaceConfig(SurfaceConfig.create(configType, configSize2));
        p3Var8.addSurfaceConfig(SurfaceConfig.create(configType, configSize3));
        p3Var8.addSurfaceConfig(SurfaceConfig.create(configType3, configSize3));
        arrayList.add(p3Var8);
        return arrayList;
    }

    public static List<androidx.camera.core.impl.p3> getBurstSupportedCombinationList() {
        ArrayList arrayList = new ArrayList();
        androidx.camera.core.impl.p3 p3Var = new androidx.camera.core.impl.p3();
        SurfaceConfig.ConfigType configType = SurfaceConfig.ConfigType.PRIV;
        SurfaceConfig.ConfigSize configSize = SurfaceConfig.ConfigSize.PREVIEW;
        p3Var.addSurfaceConfig(SurfaceConfig.create(configType, configSize));
        SurfaceConfig.ConfigSize configSize2 = SurfaceConfig.ConfigSize.MAXIMUM;
        p3Var.addSurfaceConfig(SurfaceConfig.create(configType, configSize2));
        arrayList.add(p3Var);
        androidx.camera.core.impl.p3 p3Var2 = new androidx.camera.core.impl.p3();
        p3Var2.addSurfaceConfig(SurfaceConfig.create(configType, configSize));
        SurfaceConfig.ConfigType configType2 = SurfaceConfig.ConfigType.YUV;
        p3Var2.addSurfaceConfig(SurfaceConfig.create(configType2, configSize2));
        arrayList.add(p3Var2);
        androidx.camera.core.impl.p3 p3Var3 = new androidx.camera.core.impl.p3();
        p3Var3.addSurfaceConfig(SurfaceConfig.create(configType2, configSize));
        p3Var3.addSurfaceConfig(SurfaceConfig.create(configType2, configSize2));
        arrayList.add(p3Var3);
        return arrayList;
    }

    public static List<androidx.camera.core.impl.p3> getConcurrentSupportedCombinationList() {
        ArrayList arrayList = new ArrayList();
        androidx.camera.core.impl.p3 p3Var = new androidx.camera.core.impl.p3();
        SurfaceConfig.ConfigType configType = SurfaceConfig.ConfigType.YUV;
        SurfaceConfig.ConfigSize configSize = SurfaceConfig.ConfigSize.S1440P_4_3;
        p3Var.addSurfaceConfig(SurfaceConfig.create(configType, configSize));
        arrayList.add(p3Var);
        androidx.camera.core.impl.p3 p3Var2 = new androidx.camera.core.impl.p3();
        SurfaceConfig.ConfigType configType2 = SurfaceConfig.ConfigType.PRIV;
        p3Var2.addSurfaceConfig(SurfaceConfig.create(configType2, configSize));
        arrayList.add(p3Var2);
        androidx.camera.core.impl.p3 p3Var3 = new androidx.camera.core.impl.p3();
        SurfaceConfig.ConfigType configType3 = SurfaceConfig.ConfigType.JPEG;
        p3Var3.addSurfaceConfig(SurfaceConfig.create(configType3, configSize));
        arrayList.add(p3Var3);
        androidx.camera.core.impl.p3 p3Var4 = new androidx.camera.core.impl.p3();
        SurfaceConfig.ConfigSize configSize2 = SurfaceConfig.ConfigSize.S720P_16_9;
        p3Var4.addSurfaceConfig(SurfaceConfig.create(configType, configSize2));
        p3Var4.addSurfaceConfig(SurfaceConfig.create(configType3, configSize));
        arrayList.add(p3Var4);
        androidx.camera.core.impl.p3 p3Var5 = new androidx.camera.core.impl.p3();
        p3Var5.addSurfaceConfig(SurfaceConfig.create(configType2, configSize2));
        p3Var5.addSurfaceConfig(SurfaceConfig.create(configType3, configSize));
        arrayList.add(p3Var5);
        androidx.camera.core.impl.p3 p3Var6 = new androidx.camera.core.impl.p3();
        p3Var6.addSurfaceConfig(SurfaceConfig.create(configType, configSize2));
        p3Var6.addSurfaceConfig(SurfaceConfig.create(configType, configSize));
        arrayList.add(p3Var6);
        androidx.camera.core.impl.p3 p3Var7 = new androidx.camera.core.impl.p3();
        p3Var7.addSurfaceConfig(SurfaceConfig.create(configType, configSize2));
        p3Var7.addSurfaceConfig(SurfaceConfig.create(configType2, configSize));
        arrayList.add(p3Var7);
        androidx.camera.core.impl.p3 p3Var8 = new androidx.camera.core.impl.p3();
        p3Var8.addSurfaceConfig(SurfaceConfig.create(configType2, configSize2));
        p3Var8.addSurfaceConfig(SurfaceConfig.create(configType, configSize));
        arrayList.add(p3Var8);
        androidx.camera.core.impl.p3 p3Var9 = new androidx.camera.core.impl.p3();
        p3Var9.addSurfaceConfig(SurfaceConfig.create(configType2, configSize2));
        p3Var9.addSurfaceConfig(SurfaceConfig.create(configType2, configSize));
        arrayList.add(p3Var9);
        return arrayList;
    }

    public static List<androidx.camera.core.impl.p3> getFullSupportedCombinationList() {
        ArrayList arrayList = new ArrayList();
        androidx.camera.core.impl.p3 p3Var = new androidx.camera.core.impl.p3();
        SurfaceConfig.ConfigType configType = SurfaceConfig.ConfigType.PRIV;
        SurfaceConfig.ConfigSize configSize = SurfaceConfig.ConfigSize.PREVIEW;
        p3Var.addSurfaceConfig(SurfaceConfig.create(configType, configSize));
        SurfaceConfig.ConfigSize configSize2 = SurfaceConfig.ConfigSize.MAXIMUM;
        p3Var.addSurfaceConfig(SurfaceConfig.create(configType, configSize2));
        arrayList.add(p3Var);
        androidx.camera.core.impl.p3 p3Var2 = new androidx.camera.core.impl.p3();
        p3Var2.addSurfaceConfig(SurfaceConfig.create(configType, configSize));
        SurfaceConfig.ConfigType configType2 = SurfaceConfig.ConfigType.YUV;
        p3Var2.addSurfaceConfig(SurfaceConfig.create(configType2, configSize2));
        arrayList.add(p3Var2);
        androidx.camera.core.impl.p3 p3Var3 = new androidx.camera.core.impl.p3();
        p3Var3.addSurfaceConfig(SurfaceConfig.create(configType2, configSize));
        p3Var3.addSurfaceConfig(SurfaceConfig.create(configType2, configSize2));
        arrayList.add(p3Var3);
        androidx.camera.core.impl.p3 p3Var4 = new androidx.camera.core.impl.p3();
        p3Var4.addSurfaceConfig(SurfaceConfig.create(configType, configSize));
        p3Var4.addSurfaceConfig(SurfaceConfig.create(configType, configSize));
        p3Var4.addSurfaceConfig(SurfaceConfig.create(SurfaceConfig.ConfigType.JPEG, configSize2));
        arrayList.add(p3Var4);
        androidx.camera.core.impl.p3 p3Var5 = new androidx.camera.core.impl.p3();
        SurfaceConfig.ConfigSize configSize3 = SurfaceConfig.ConfigSize.VGA;
        p3Var5.addSurfaceConfig(SurfaceConfig.create(configType2, configSize3));
        p3Var5.addSurfaceConfig(SurfaceConfig.create(configType, configSize));
        p3Var5.addSurfaceConfig(SurfaceConfig.create(configType2, configSize2));
        arrayList.add(p3Var5);
        androidx.camera.core.impl.p3 p3Var6 = new androidx.camera.core.impl.p3();
        p3Var6.addSurfaceConfig(SurfaceConfig.create(configType2, configSize3));
        p3Var6.addSurfaceConfig(SurfaceConfig.create(configType2, configSize));
        p3Var6.addSurfaceConfig(SurfaceConfig.create(configType2, configSize2));
        arrayList.add(p3Var6);
        return arrayList;
    }

    public static List<androidx.camera.core.impl.p3> getLegacySupportedCombinationList() {
        ArrayList arrayList = new ArrayList();
        androidx.camera.core.impl.p3 p3Var = new androidx.camera.core.impl.p3();
        SurfaceConfig.ConfigType configType = SurfaceConfig.ConfigType.PRIV;
        SurfaceConfig.ConfigSize configSize = SurfaceConfig.ConfigSize.MAXIMUM;
        p3Var.addSurfaceConfig(SurfaceConfig.create(configType, configSize));
        arrayList.add(p3Var);
        androidx.camera.core.impl.p3 p3Var2 = new androidx.camera.core.impl.p3();
        SurfaceConfig.ConfigType configType2 = SurfaceConfig.ConfigType.JPEG;
        p3Var2.addSurfaceConfig(SurfaceConfig.create(configType2, configSize));
        arrayList.add(p3Var2);
        androidx.camera.core.impl.p3 p3Var3 = new androidx.camera.core.impl.p3();
        SurfaceConfig.ConfigType configType3 = SurfaceConfig.ConfigType.YUV;
        p3Var3.addSurfaceConfig(SurfaceConfig.create(configType3, configSize));
        arrayList.add(p3Var3);
        androidx.camera.core.impl.p3 p3Var4 = new androidx.camera.core.impl.p3();
        SurfaceConfig.ConfigSize configSize2 = SurfaceConfig.ConfigSize.PREVIEW;
        p3Var4.addSurfaceConfig(SurfaceConfig.create(configType, configSize2));
        p3Var4.addSurfaceConfig(SurfaceConfig.create(configType2, configSize));
        arrayList.add(p3Var4);
        androidx.camera.core.impl.p3 p3Var5 = new androidx.camera.core.impl.p3();
        p3Var5.addSurfaceConfig(SurfaceConfig.create(configType3, configSize2));
        p3Var5.addSurfaceConfig(SurfaceConfig.create(configType2, configSize));
        arrayList.add(p3Var5);
        androidx.camera.core.impl.p3 p3Var6 = new androidx.camera.core.impl.p3();
        p3Var6.addSurfaceConfig(SurfaceConfig.create(configType, configSize2));
        p3Var6.addSurfaceConfig(SurfaceConfig.create(configType, configSize2));
        arrayList.add(p3Var6);
        androidx.camera.core.impl.p3 p3Var7 = new androidx.camera.core.impl.p3();
        p3Var7.addSurfaceConfig(SurfaceConfig.create(configType, configSize2));
        p3Var7.addSurfaceConfig(SurfaceConfig.create(configType3, configSize2));
        arrayList.add(p3Var7);
        androidx.camera.core.impl.p3 p3Var8 = new androidx.camera.core.impl.p3();
        p3Var8.addSurfaceConfig(SurfaceConfig.create(configType, configSize2));
        p3Var8.addSurfaceConfig(SurfaceConfig.create(configType3, configSize2));
        p3Var8.addSurfaceConfig(SurfaceConfig.create(configType2, configSize));
        arrayList.add(p3Var8);
        return arrayList;
    }

    public static List<androidx.camera.core.impl.p3> getLevel3SupportedCombinationList() {
        ArrayList arrayList = new ArrayList();
        androidx.camera.core.impl.p3 p3Var = new androidx.camera.core.impl.p3();
        SurfaceConfig.ConfigType configType = SurfaceConfig.ConfigType.PRIV;
        SurfaceConfig.ConfigSize configSize = SurfaceConfig.ConfigSize.PREVIEW;
        p3Var.addSurfaceConfig(SurfaceConfig.create(configType, configSize));
        SurfaceConfig.ConfigSize configSize2 = SurfaceConfig.ConfigSize.VGA;
        p3Var.addSurfaceConfig(SurfaceConfig.create(configType, configSize2));
        SurfaceConfig.ConfigType configType2 = SurfaceConfig.ConfigType.YUV;
        SurfaceConfig.ConfigSize configSize3 = SurfaceConfig.ConfigSize.MAXIMUM;
        p3Var.addSurfaceConfig(SurfaceConfig.create(configType2, configSize3));
        SurfaceConfig.ConfigType configType3 = SurfaceConfig.ConfigType.RAW;
        p3Var.addSurfaceConfig(SurfaceConfig.create(configType3, configSize3));
        arrayList.add(p3Var);
        androidx.camera.core.impl.p3 p3Var2 = new androidx.camera.core.impl.p3();
        p3Var2.addSurfaceConfig(SurfaceConfig.create(configType, configSize));
        p3Var2.addSurfaceConfig(SurfaceConfig.create(configType, configSize2));
        p3Var2.addSurfaceConfig(SurfaceConfig.create(SurfaceConfig.ConfigType.JPEG, configSize3));
        p3Var2.addSurfaceConfig(SurfaceConfig.create(configType3, configSize3));
        arrayList.add(p3Var2);
        return arrayList;
    }

    public static List<androidx.camera.core.impl.p3> getLimitedSupportedCombinationList() {
        ArrayList arrayList = new ArrayList();
        androidx.camera.core.impl.p3 p3Var = new androidx.camera.core.impl.p3();
        SurfaceConfig.ConfigType configType = SurfaceConfig.ConfigType.PRIV;
        SurfaceConfig.ConfigSize configSize = SurfaceConfig.ConfigSize.PREVIEW;
        p3Var.addSurfaceConfig(SurfaceConfig.create(configType, configSize));
        SurfaceConfig.ConfigSize configSize2 = SurfaceConfig.ConfigSize.RECORD;
        p3Var.addSurfaceConfig(SurfaceConfig.create(configType, configSize2));
        arrayList.add(p3Var);
        androidx.camera.core.impl.p3 p3Var2 = new androidx.camera.core.impl.p3();
        p3Var2.addSurfaceConfig(SurfaceConfig.create(configType, configSize));
        SurfaceConfig.ConfigType configType2 = SurfaceConfig.ConfigType.YUV;
        p3Var2.addSurfaceConfig(SurfaceConfig.create(configType2, configSize2));
        arrayList.add(p3Var2);
        androidx.camera.core.impl.p3 p3Var3 = new androidx.camera.core.impl.p3();
        p3Var3.addSurfaceConfig(SurfaceConfig.create(configType2, configSize));
        p3Var3.addSurfaceConfig(SurfaceConfig.create(configType2, configSize2));
        arrayList.add(p3Var3);
        androidx.camera.core.impl.p3 p3Var4 = new androidx.camera.core.impl.p3();
        p3Var4.addSurfaceConfig(SurfaceConfig.create(configType, configSize));
        p3Var4.addSurfaceConfig(SurfaceConfig.create(configType, configSize2));
        SurfaceConfig.ConfigType configType3 = SurfaceConfig.ConfigType.JPEG;
        p3Var4.addSurfaceConfig(SurfaceConfig.create(configType3, configSize2));
        arrayList.add(p3Var4);
        androidx.camera.core.impl.p3 p3Var5 = new androidx.camera.core.impl.p3();
        p3Var5.addSurfaceConfig(SurfaceConfig.create(configType, configSize));
        p3Var5.addSurfaceConfig(SurfaceConfig.create(configType2, configSize2));
        p3Var5.addSurfaceConfig(SurfaceConfig.create(configType3, configSize2));
        arrayList.add(p3Var5);
        androidx.camera.core.impl.p3 p3Var6 = new androidx.camera.core.impl.p3();
        p3Var6.addSurfaceConfig(SurfaceConfig.create(configType2, configSize));
        p3Var6.addSurfaceConfig(SurfaceConfig.create(configType2, configSize));
        p3Var6.addSurfaceConfig(SurfaceConfig.create(configType3, SurfaceConfig.ConfigSize.MAXIMUM));
        arrayList.add(p3Var6);
        return arrayList;
    }

    public static List<androidx.camera.core.impl.p3> getPreviewStabilizationSupportedCombinationList() {
        ArrayList arrayList = new ArrayList();
        androidx.camera.core.impl.p3 p3Var = new androidx.camera.core.impl.p3();
        SurfaceConfig.ConfigType configType = SurfaceConfig.ConfigType.PRIV;
        SurfaceConfig.ConfigSize configSize = SurfaceConfig.ConfigSize.S1440P_4_3;
        p3Var.addSurfaceConfig(SurfaceConfig.create(configType, configSize));
        arrayList.add(p3Var);
        androidx.camera.core.impl.p3 p3Var2 = new androidx.camera.core.impl.p3();
        SurfaceConfig.ConfigType configType2 = SurfaceConfig.ConfigType.YUV;
        p3Var2.addSurfaceConfig(SurfaceConfig.create(configType2, configSize));
        arrayList.add(p3Var2);
        androidx.camera.core.impl.p3 p3Var3 = new androidx.camera.core.impl.p3();
        p3Var3.addSurfaceConfig(SurfaceConfig.create(configType, configSize));
        SurfaceConfig.ConfigType configType3 = SurfaceConfig.ConfigType.JPEG;
        SurfaceConfig.ConfigSize configSize2 = SurfaceConfig.ConfigSize.MAXIMUM;
        p3Var3.addSurfaceConfig(SurfaceConfig.create(configType3, configSize2));
        arrayList.add(p3Var3);
        androidx.camera.core.impl.p3 p3Var4 = new androidx.camera.core.impl.p3();
        p3Var4.addSurfaceConfig(SurfaceConfig.create(configType2, configSize));
        p3Var4.addSurfaceConfig(SurfaceConfig.create(configType3, configSize2));
        arrayList.add(p3Var4);
        androidx.camera.core.impl.p3 p3Var5 = new androidx.camera.core.impl.p3();
        p3Var5.addSurfaceConfig(SurfaceConfig.create(configType, configSize));
        p3Var5.addSurfaceConfig(SurfaceConfig.create(configType2, configSize2));
        arrayList.add(p3Var5);
        androidx.camera.core.impl.p3 p3Var6 = new androidx.camera.core.impl.p3();
        p3Var6.addSurfaceConfig(SurfaceConfig.create(configType2, configSize));
        p3Var6.addSurfaceConfig(SurfaceConfig.create(configType2, configSize2));
        arrayList.add(p3Var6);
        androidx.camera.core.impl.p3 p3Var7 = new androidx.camera.core.impl.p3();
        SurfaceConfig.ConfigSize configSize3 = SurfaceConfig.ConfigSize.PREVIEW;
        p3Var7.addSurfaceConfig(SurfaceConfig.create(configType, configSize3));
        p3Var7.addSurfaceConfig(SurfaceConfig.create(configType, configSize));
        arrayList.add(p3Var7);
        androidx.camera.core.impl.p3 p3Var8 = new androidx.camera.core.impl.p3();
        p3Var8.addSurfaceConfig(SurfaceConfig.create(configType2, configSize3));
        p3Var8.addSurfaceConfig(SurfaceConfig.create(configType, configSize));
        arrayList.add(p3Var8);
        androidx.camera.core.impl.p3 p3Var9 = new androidx.camera.core.impl.p3();
        p3Var9.addSurfaceConfig(SurfaceConfig.create(configType, configSize3));
        p3Var9.addSurfaceConfig(SurfaceConfig.create(configType2, configSize));
        arrayList.add(p3Var9);
        androidx.camera.core.impl.p3 p3Var10 = new androidx.camera.core.impl.p3();
        p3Var10.addSurfaceConfig(SurfaceConfig.create(configType2, configSize3));
        p3Var10.addSurfaceConfig(SurfaceConfig.create(configType2, configSize));
        arrayList.add(p3Var10);
        return arrayList;
    }

    public static List<androidx.camera.core.impl.p3> getRAWSupportedCombinationList() {
        ArrayList arrayList = new ArrayList();
        androidx.camera.core.impl.p3 p3Var = new androidx.camera.core.impl.p3();
        SurfaceConfig.ConfigType configType = SurfaceConfig.ConfigType.RAW;
        SurfaceConfig.ConfigSize configSize = SurfaceConfig.ConfigSize.MAXIMUM;
        p3Var.addSurfaceConfig(SurfaceConfig.create(configType, configSize));
        arrayList.add(p3Var);
        androidx.camera.core.impl.p3 p3Var2 = new androidx.camera.core.impl.p3();
        SurfaceConfig.ConfigType configType2 = SurfaceConfig.ConfigType.PRIV;
        SurfaceConfig.ConfigSize configSize2 = SurfaceConfig.ConfigSize.PREVIEW;
        p3Var2.addSurfaceConfig(SurfaceConfig.create(configType2, configSize2));
        p3Var2.addSurfaceConfig(SurfaceConfig.create(configType, configSize));
        arrayList.add(p3Var2);
        androidx.camera.core.impl.p3 p3Var3 = new androidx.camera.core.impl.p3();
        SurfaceConfig.ConfigType configType3 = SurfaceConfig.ConfigType.YUV;
        p3Var3.addSurfaceConfig(SurfaceConfig.create(configType3, configSize2));
        p3Var3.addSurfaceConfig(SurfaceConfig.create(configType, configSize));
        arrayList.add(p3Var3);
        androidx.camera.core.impl.p3 p3Var4 = new androidx.camera.core.impl.p3();
        p3Var4.addSurfaceConfig(SurfaceConfig.create(configType2, configSize2));
        p3Var4.addSurfaceConfig(SurfaceConfig.create(configType2, configSize2));
        p3Var4.addSurfaceConfig(SurfaceConfig.create(configType, configSize));
        arrayList.add(p3Var4);
        androidx.camera.core.impl.p3 p3Var5 = new androidx.camera.core.impl.p3();
        p3Var5.addSurfaceConfig(SurfaceConfig.create(configType2, configSize2));
        p3Var5.addSurfaceConfig(SurfaceConfig.create(configType3, configSize2));
        p3Var5.addSurfaceConfig(SurfaceConfig.create(configType, configSize));
        arrayList.add(p3Var5);
        androidx.camera.core.impl.p3 p3Var6 = new androidx.camera.core.impl.p3();
        p3Var6.addSurfaceConfig(SurfaceConfig.create(configType3, configSize2));
        p3Var6.addSurfaceConfig(SurfaceConfig.create(configType3, configSize2));
        p3Var6.addSurfaceConfig(SurfaceConfig.create(configType, configSize));
        arrayList.add(p3Var6);
        androidx.camera.core.impl.p3 p3Var7 = new androidx.camera.core.impl.p3();
        p3Var7.addSurfaceConfig(SurfaceConfig.create(configType2, configSize2));
        SurfaceConfig.ConfigType configType4 = SurfaceConfig.ConfigType.JPEG;
        p3Var7.addSurfaceConfig(SurfaceConfig.create(configType4, configSize));
        p3Var7.addSurfaceConfig(SurfaceConfig.create(configType, configSize));
        arrayList.add(p3Var7);
        androidx.camera.core.impl.p3 p3Var8 = new androidx.camera.core.impl.p3();
        p3Var8.addSurfaceConfig(SurfaceConfig.create(configType3, configSize2));
        p3Var8.addSurfaceConfig(SurfaceConfig.create(configType4, configSize));
        p3Var8.addSurfaceConfig(SurfaceConfig.create(configType, configSize));
        arrayList.add(p3Var8);
        return arrayList;
    }

    public static List<androidx.camera.core.impl.p3> getStreamUseCaseSupportedCombinationList() {
        ArrayList arrayList = new ArrayList();
        androidx.camera.core.impl.p3 p3Var = new androidx.camera.core.impl.p3();
        SurfaceConfig.ConfigType configType = SurfaceConfig.ConfigType.PRIV;
        SurfaceConfig.ConfigSize configSize = SurfaceConfig.ConfigSize.S1440P_4_3;
        StreamUseCase streamUseCase = StreamUseCase.PREVIEW_VIDEO_STILL;
        p3Var.addSurfaceConfig(SurfaceConfig.create(configType, configSize, streamUseCase));
        arrayList.add(p3Var);
        androidx.camera.core.impl.p3 p3Var2 = new androidx.camera.core.impl.p3();
        SurfaceConfig.ConfigType configType2 = SurfaceConfig.ConfigType.YUV;
        p3Var2.addSurfaceConfig(SurfaceConfig.create(configType2, configSize, streamUseCase));
        arrayList.add(p3Var2);
        androidx.camera.core.impl.p3 p3Var3 = new androidx.camera.core.impl.p3();
        SurfaceConfig.ConfigSize configSize2 = SurfaceConfig.ConfigSize.RECORD;
        StreamUseCase streamUseCase2 = StreamUseCase.VIDEO_RECORD;
        p3Var3.addSurfaceConfig(SurfaceConfig.create(configType, configSize2, streamUseCase2));
        arrayList.add(p3Var3);
        androidx.camera.core.impl.p3 p3Var4 = new androidx.camera.core.impl.p3();
        p3Var4.addSurfaceConfig(SurfaceConfig.create(configType2, configSize2, streamUseCase2));
        arrayList.add(p3Var4);
        androidx.camera.core.impl.p3 p3Var5 = new androidx.camera.core.impl.p3();
        SurfaceConfig.ConfigType configType3 = SurfaceConfig.ConfigType.JPEG;
        SurfaceConfig.ConfigSize configSize3 = SurfaceConfig.ConfigSize.MAXIMUM;
        StreamUseCase streamUseCase3 = StreamUseCase.STILL_CAPTURE;
        p3Var5.addSurfaceConfig(SurfaceConfig.create(configType3, configSize3, streamUseCase3));
        arrayList.add(p3Var5);
        androidx.camera.core.impl.p3 p3Var6 = new androidx.camera.core.impl.p3();
        p3Var6.addSurfaceConfig(SurfaceConfig.create(configType2, configSize3, streamUseCase3));
        arrayList.add(p3Var6);
        androidx.camera.core.impl.p3 p3Var7 = new androidx.camera.core.impl.p3();
        SurfaceConfig.ConfigSize configSize4 = SurfaceConfig.ConfigSize.PREVIEW;
        StreamUseCase streamUseCase4 = StreamUseCase.PREVIEW;
        p3Var7.addSurfaceConfig(SurfaceConfig.create(configType, configSize4, streamUseCase4));
        p3Var7.addSurfaceConfig(SurfaceConfig.create(configType3, configSize3, streamUseCase3));
        arrayList.add(p3Var7);
        androidx.camera.core.impl.p3 p3Var8 = new androidx.camera.core.impl.p3();
        p3Var8.addSurfaceConfig(SurfaceConfig.create(configType, configSize4, streamUseCase4));
        p3Var8.addSurfaceConfig(SurfaceConfig.create(configType2, configSize3, streamUseCase3));
        arrayList.add(p3Var8);
        androidx.camera.core.impl.p3 p3Var9 = new androidx.camera.core.impl.p3();
        p3Var9.addSurfaceConfig(SurfaceConfig.create(configType, configSize4, streamUseCase4));
        p3Var9.addSurfaceConfig(SurfaceConfig.create(configType, configSize2, streamUseCase2));
        arrayList.add(p3Var9);
        androidx.camera.core.impl.p3 p3Var10 = new androidx.camera.core.impl.p3();
        p3Var10.addSurfaceConfig(SurfaceConfig.create(configType, configSize4, streamUseCase4));
        p3Var10.addSurfaceConfig(SurfaceConfig.create(configType2, configSize2, streamUseCase2));
        arrayList.add(p3Var10);
        androidx.camera.core.impl.p3 p3Var11 = new androidx.camera.core.impl.p3();
        p3Var11.addSurfaceConfig(SurfaceConfig.create(configType, configSize4, streamUseCase4));
        p3Var11.addSurfaceConfig(SurfaceConfig.create(configType2, configSize4, streamUseCase4));
        arrayList.add(p3Var11);
        androidx.camera.core.impl.p3 p3Var12 = new androidx.camera.core.impl.p3();
        p3Var12.addSurfaceConfig(SurfaceConfig.create(configType, configSize4, streamUseCase4));
        p3Var12.addSurfaceConfig(SurfaceConfig.create(configType, configSize2, streamUseCase2));
        p3Var12.addSurfaceConfig(SurfaceConfig.create(configType3, configSize2, streamUseCase3));
        arrayList.add(p3Var12);
        androidx.camera.core.impl.p3 p3Var13 = new androidx.camera.core.impl.p3();
        p3Var13.addSurfaceConfig(SurfaceConfig.create(configType, configSize4, streamUseCase4));
        p3Var13.addSurfaceConfig(SurfaceConfig.create(configType2, configSize2, streamUseCase2));
        p3Var13.addSurfaceConfig(SurfaceConfig.create(configType3, configSize2, streamUseCase3));
        arrayList.add(p3Var13);
        androidx.camera.core.impl.p3 p3Var14 = new androidx.camera.core.impl.p3();
        p3Var14.addSurfaceConfig(SurfaceConfig.create(configType, configSize4, streamUseCase4));
        p3Var14.addSurfaceConfig(SurfaceConfig.create(configType2, configSize4, streamUseCase4));
        p3Var14.addSurfaceConfig(SurfaceConfig.create(configType3, configSize3, streamUseCase3));
        arrayList.add(p3Var14);
        return arrayList;
    }

    public static List<androidx.camera.core.impl.p3> getUltraHdrSupportedCombinationList() {
        ArrayList arrayList = new ArrayList();
        androidx.camera.core.impl.p3 p3Var = new androidx.camera.core.impl.p3();
        SurfaceConfig.ConfigType configType = SurfaceConfig.ConfigType.JPEG_R;
        SurfaceConfig.ConfigSize configSize = SurfaceConfig.ConfigSize.MAXIMUM;
        p3Var.addSurfaceConfig(SurfaceConfig.create(configType, configSize));
        arrayList.add(p3Var);
        androidx.camera.core.impl.p3 p3Var2 = new androidx.camera.core.impl.p3();
        p3Var2.addSurfaceConfig(SurfaceConfig.create(SurfaceConfig.ConfigType.PRIV, SurfaceConfig.ConfigSize.PREVIEW));
        p3Var2.addSurfaceConfig(SurfaceConfig.create(configType, configSize));
        arrayList.add(p3Var2);
        return arrayList;
    }

    public static List<androidx.camera.core.impl.p3> getUltraHighResolutionSupportedCombinationList() {
        ArrayList arrayList = new ArrayList();
        androidx.camera.core.impl.p3 p3Var = new androidx.camera.core.impl.p3();
        SurfaceConfig.ConfigType configType = SurfaceConfig.ConfigType.YUV;
        SurfaceConfig.ConfigSize configSize = SurfaceConfig.ConfigSize.ULTRA_MAXIMUM;
        p3Var.addSurfaceConfig(SurfaceConfig.create(configType, configSize));
        SurfaceConfig.ConfigType configType2 = SurfaceConfig.ConfigType.PRIV;
        SurfaceConfig.ConfigSize configSize2 = SurfaceConfig.ConfigSize.PREVIEW;
        p3Var.addSurfaceConfig(SurfaceConfig.create(configType2, configSize2));
        SurfaceConfig.ConfigSize configSize3 = SurfaceConfig.ConfigSize.RECORD;
        p3Var.addSurfaceConfig(SurfaceConfig.create(configType2, configSize3));
        arrayList.add(p3Var);
        androidx.camera.core.impl.p3 p3Var2 = new androidx.camera.core.impl.p3();
        SurfaceConfig.ConfigType configType3 = SurfaceConfig.ConfigType.JPEG;
        p3Var2.addSurfaceConfig(SurfaceConfig.create(configType3, configSize));
        p3Var2.addSurfaceConfig(SurfaceConfig.create(configType2, configSize2));
        p3Var2.addSurfaceConfig(SurfaceConfig.create(configType2, configSize3));
        arrayList.add(p3Var2);
        androidx.camera.core.impl.p3 p3Var3 = new androidx.camera.core.impl.p3();
        SurfaceConfig.ConfigType configType4 = SurfaceConfig.ConfigType.RAW;
        p3Var3.addSurfaceConfig(SurfaceConfig.create(configType4, configSize));
        p3Var3.addSurfaceConfig(SurfaceConfig.create(configType2, configSize2));
        p3Var3.addSurfaceConfig(SurfaceConfig.create(configType2, configSize3));
        arrayList.add(p3Var3);
        androidx.camera.core.impl.p3 p3Var4 = new androidx.camera.core.impl.p3();
        p3Var4.addSurfaceConfig(SurfaceConfig.create(configType, configSize));
        p3Var4.addSurfaceConfig(SurfaceConfig.create(configType2, configSize2));
        SurfaceConfig.ConfigSize configSize4 = SurfaceConfig.ConfigSize.MAXIMUM;
        p3Var4.addSurfaceConfig(SurfaceConfig.create(configType3, configSize4));
        arrayList.add(p3Var4);
        androidx.camera.core.impl.p3 p3Var5 = new androidx.camera.core.impl.p3();
        p3Var5.addSurfaceConfig(SurfaceConfig.create(configType3, configSize));
        p3Var5.addSurfaceConfig(SurfaceConfig.create(configType2, configSize2));
        p3Var5.addSurfaceConfig(SurfaceConfig.create(configType3, configSize4));
        arrayList.add(p3Var5);
        androidx.camera.core.impl.p3 p3Var6 = new androidx.camera.core.impl.p3();
        p3Var6.addSurfaceConfig(SurfaceConfig.create(configType4, configSize));
        p3Var6.addSurfaceConfig(SurfaceConfig.create(configType2, configSize2));
        p3Var6.addSurfaceConfig(SurfaceConfig.create(configType3, configSize4));
        arrayList.add(p3Var6);
        androidx.camera.core.impl.p3 p3Var7 = new androidx.camera.core.impl.p3();
        p3Var7.addSurfaceConfig(SurfaceConfig.create(configType, configSize));
        p3Var7.addSurfaceConfig(SurfaceConfig.create(configType2, configSize2));
        p3Var7.addSurfaceConfig(SurfaceConfig.create(configType, configSize4));
        arrayList.add(p3Var7);
        androidx.camera.core.impl.p3 p3Var8 = new androidx.camera.core.impl.p3();
        p3Var8.addSurfaceConfig(SurfaceConfig.create(configType3, configSize));
        p3Var8.addSurfaceConfig(SurfaceConfig.create(configType2, configSize2));
        p3Var8.addSurfaceConfig(SurfaceConfig.create(configType, configSize4));
        arrayList.add(p3Var8);
        androidx.camera.core.impl.p3 p3Var9 = new androidx.camera.core.impl.p3();
        p3Var9.addSurfaceConfig(SurfaceConfig.create(configType4, configSize));
        p3Var9.addSurfaceConfig(SurfaceConfig.create(configType2, configSize2));
        p3Var9.addSurfaceConfig(SurfaceConfig.create(configType, configSize4));
        arrayList.add(p3Var9);
        androidx.camera.core.impl.p3 p3Var10 = new androidx.camera.core.impl.p3();
        p3Var10.addSurfaceConfig(SurfaceConfig.create(configType, configSize));
        p3Var10.addSurfaceConfig(SurfaceConfig.create(configType2, configSize2));
        p3Var10.addSurfaceConfig(SurfaceConfig.create(configType4, configSize4));
        arrayList.add(p3Var10);
        androidx.camera.core.impl.p3 p3Var11 = new androidx.camera.core.impl.p3();
        p3Var11.addSurfaceConfig(SurfaceConfig.create(configType3, configSize));
        p3Var11.addSurfaceConfig(SurfaceConfig.create(configType2, configSize2));
        p3Var11.addSurfaceConfig(SurfaceConfig.create(configType4, configSize4));
        arrayList.add(p3Var11);
        androidx.camera.core.impl.p3 p3Var12 = new androidx.camera.core.impl.p3();
        p3Var12.addSurfaceConfig(SurfaceConfig.create(configType4, configSize));
        p3Var12.addSurfaceConfig(SurfaceConfig.create(configType2, configSize2));
        p3Var12.addSurfaceConfig(SurfaceConfig.create(configType4, configSize4));
        arrayList.add(p3Var12);
        return arrayList;
    }
}
