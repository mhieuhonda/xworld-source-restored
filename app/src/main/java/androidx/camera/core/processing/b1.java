package androidx.camera.core.processing;

import androidx.camera.core.impl.f3;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public abstract class b1 {
    public static String a(Collection collection) {
        ArrayList arrayList = new ArrayList();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(getHumanReadableName(((Integer) it.next()).intValue()));
        }
        return "[" + f3.a(", ", arrayList) + "]";
    }

    public static void checkSupportedTargets(Collection<Integer> collection, int i10) {
        androidx.core.util.i.checkArgument(collection.contains(Integer.valueOf(i10)), String.format(Locale.US, "Effects target %s is not in the supported list %s.", getHumanReadableName(i10), a(collection)));
    }

    public static String getHumanReadableName(int i10) {
        ArrayList arrayList = new ArrayList();
        if ((i10 & 4) != 0) {
            arrayList.add("IMAGE_CAPTURE");
        }
        if ((i10 & 1) != 0) {
            arrayList.add("PREVIEW");
        }
        if ((i10 & 2) != 0) {
            arrayList.add("VIDEO_CAPTURE");
        }
        return f3.a("|", arrayList);
    }

    public static int getNumberOfTargets(int i10) {
        int i11 = 0;
        while (i10 != 0) {
            i11 += i10 & 1;
            i10 >>= 1;
        }
        return i11;
    }

    public static boolean isSuperset(int i10, int i11) {
        return (i10 & i11) == i11;
    }
}
