package v2;

import androidx.camera.core.impl.b4;
import androidx.camera.core.p0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static p0 a(List list) {
        if (list.isEmpty()) {
            return null;
        }
        p0 p0Var = (p0) list.get(0);
        Integer numValueOf = Integer.valueOf(p0Var.getEncoding());
        Integer numValueOf2 = Integer.valueOf(p0Var.getBitDepth());
        for (int i10 = 1; i10 < list.size(); i10++) {
            p0 p0Var2 = (p0) list.get(i10);
            numValueOf = c(numValueOf, Integer.valueOf(p0Var2.getEncoding()));
            numValueOf2 = b(numValueOf2, Integer.valueOf(p0Var2.getBitDepth()));
            if (numValueOf == null || numValueOf2 == null) {
                return null;
            }
        }
        return new p0(numValueOf.intValue(), numValueOf2.intValue());
    }

    public static Integer b(Integer num, Integer num2) {
        if (num.equals(0)) {
            return num2;
        }
        if (num2.equals(0) || num.equals(num2)) {
            return num;
        }
        return null;
    }

    public static Integer c(Integer num, Integer num2) {
        if (num.equals(0)) {
            return num2;
        }
        if (!num2.equals(0)) {
            if (num.equals(2) && !num2.equals(1)) {
                return num2;
            }
            if ((!num2.equals(2) || num.equals(1)) && !num.equals(num2)) {
                return null;
            }
        }
        return num;
    }

    public static p0 resolveDynamicRange(Set<b4> set) {
        ArrayList arrayList = new ArrayList();
        Iterator<b4> it = set.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getDynamicRange());
        }
        return a(arrayList);
    }
}
