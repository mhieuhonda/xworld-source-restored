package fe;

import okio.Source;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public interface c1 {
    void cancel();

    @NotNull
    b1 getSink();

    @NotNull
    Source getSource();
}
