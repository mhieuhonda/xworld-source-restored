package r6;

import androidx.annotation.NonNull;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public interface m {
    @NonNull
    List<String> getNamesForWorkSpecId(@NonNull String str);

    List<String> getWorkSpecIdsWithName(String str);

    void insert(l lVar);
}
