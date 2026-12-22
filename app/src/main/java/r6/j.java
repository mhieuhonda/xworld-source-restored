package r6;

import androidx.annotation.NonNull;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public interface j {
    i getSystemIdInfo(@NonNull String str);

    @NonNull
    List<String> getWorkSpecIds();

    void insertSystemIdInfo(@NonNull i iVar);

    void removeSystemIdInfo(@NonNull String str);
}
