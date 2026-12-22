package r6;

import androidx.annotation.NonNull;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public interface p {
    void delete(@NonNull String str);

    void deleteAll();

    androidx.work.d getProgressForWorkSpecId(@NonNull String str);

    @NonNull
    List<androidx.work.d> getProgressForWorkSpecIds(@NonNull List<String> list);

    void insert(@NonNull o oVar);
}
