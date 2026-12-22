package a3;

import androidx.camera.core.impl.u1;
import androidx.camera.core.impl.w1;
import androidx.camera.core.p0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class d implements u1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u1 f128a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p0 f129b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map f130c = new HashMap();

    public d(u1 u1Var, p0 p0Var) {
        this.f128a = u1Var;
        this.f129b = p0Var;
    }

    public static w1 a(w1 w1Var, p0 p0Var) {
        if (w1Var == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (w1.c cVar : w1Var.getVideoProfiles()) {
            if (e3.b.isHdrSettingsMatched(cVar, p0Var)) {
                arrayList.add(cVar);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return w1.b.create(w1Var.getDefaultDurationSeconds(), w1Var.getRecommendedFileFormat(), w1Var.getAudioProfiles(), arrayList);
    }

    private w1 b(int i10) {
        if (this.f130c.containsKey(Integer.valueOf(i10))) {
            return (w1) this.f130c.get(Integer.valueOf(i10));
        }
        if (!this.f128a.hasProfile(i10)) {
            return null;
        }
        w1 w1VarA = a(this.f128a.getAll(i10), this.f129b);
        this.f130c.put(Integer.valueOf(i10), w1VarA);
        return w1VarA;
    }

    @Override // androidx.camera.core.impl.u1
    public w1 getAll(int i10) {
        return b(i10);
    }

    @Override // androidx.camera.core.impl.u1
    public boolean hasProfile(int i10) {
        return this.f128a.hasProfile(i10) && b(i10) != null;
    }
}
