package c2;

import android.util.Size;
import androidx.camera.camera2.internal.compat.quirk.ExtraSupportedOutputSizeQuirk;
import androidx.camera.core.e2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f16392a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ExtraSupportedOutputSizeQuirk f16393b = (ExtraSupportedOutputSizeQuirk) b2.f.get(ExtraSupportedOutputSizeQuirk.class);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e f16394c;

    public n(String str) {
        this.f16392a = str;
        this.f16394c = new e(str);
    }

    public final void a(List list, Class cls) {
        ExtraSupportedOutputSizeQuirk extraSupportedOutputSizeQuirk = this.f16393b;
        if (extraSupportedOutputSizeQuirk == null) {
            return;
        }
        Size[] extraSupportedResolutions = extraSupportedOutputSizeQuirk.getExtraSupportedResolutions(cls);
        if (extraSupportedResolutions.length > 0) {
            list.addAll(Arrays.asList(extraSupportedResolutions));
        }
    }

    public Size[] applyQuirks(Size[] sizeArr, int i10) {
        ArrayList arrayList = new ArrayList(Arrays.asList(sizeArr));
        b(arrayList, i10);
        d(arrayList, i10);
        if (arrayList.isEmpty()) {
            e2.w("OutputSizesCorrector", "Sizes array becomes empty after excluding problematic output sizes.");
        }
        return (Size[]) arrayList.toArray(new Size[0]);
    }

    public final void b(List list, int i10) {
        ExtraSupportedOutputSizeQuirk extraSupportedOutputSizeQuirk = this.f16393b;
        if (extraSupportedOutputSizeQuirk == null) {
            return;
        }
        Size[] extraSupportedResolutions = extraSupportedOutputSizeQuirk.getExtraSupportedResolutions(i10);
        if (extraSupportedResolutions.length > 0) {
            list.addAll(Arrays.asList(extraSupportedResolutions));
        }
    }

    public final void c(List list, Class cls) {
        List<Size> list2 = this.f16394c.get((Class<?>) cls);
        if (list2.isEmpty()) {
            return;
        }
        list.removeAll(list2);
    }

    public final void d(List list, int i10) {
        List<Size> list2 = this.f16394c.get(i10);
        if (list2.isEmpty()) {
            return;
        }
        list.removeAll(list2);
    }

    public <T> Size[] applyQuirks(Size[] sizeArr, Class<T> cls) {
        List arrayList = new ArrayList(Arrays.asList(sizeArr));
        a(arrayList, cls);
        c(arrayList, cls);
        if (arrayList.isEmpty()) {
            e2.w("OutputSizesCorrector", "Sizes array becomes empty after excluding problematic output sizes.");
        }
        return (Size[]) arrayList.toArray(new Size[0]);
    }
}
