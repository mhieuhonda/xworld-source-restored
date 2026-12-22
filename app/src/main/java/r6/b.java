package r6;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public interface b {
    List<String> getDependentWorkIds(String str);

    List<String> getPrerequisites(String str);

    boolean hasCompletedAllPrerequisites(String str);

    boolean hasDependents(String str);

    void insertDependency(a aVar);
}
