package a3;

import androidx.camera.core.impl.w1;
import androidx.core.util.i;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class h implements w1 {
    public static h create(int i10, int i11, List<w1.a> list, List<w1.c> list2) {
        i.checkArgument(!list2.isEmpty(), "Should contain at least one VideoProfile.");
        return new a(i10, i11, DesugarCollections.unmodifiableList(new ArrayList(list)), DesugarCollections.unmodifiableList(new ArrayList(list2)), !list.isEmpty() ? list.get(0) : null, list2.get(0));
    }

    public static h from(w1 w1Var) {
        return create(w1Var.getDefaultDurationSeconds(), w1Var.getRecommendedFileFormat(), w1Var.getAudioProfiles(), w1Var.getVideoProfiles());
    }

    @Override // androidx.camera.core.impl.w1
    public abstract /* synthetic */ List getAudioProfiles();

    public abstract w1.a getDefaultAudioProfile();

    @Override // androidx.camera.core.impl.w1
    public abstract /* synthetic */ int getDefaultDurationSeconds();

    public abstract w1.c getDefaultVideoProfile();

    @Override // androidx.camera.core.impl.w1
    public abstract /* synthetic */ int getRecommendedFileFormat();

    @Override // androidx.camera.core.impl.w1
    public abstract /* synthetic */ List getVideoProfiles();
}
