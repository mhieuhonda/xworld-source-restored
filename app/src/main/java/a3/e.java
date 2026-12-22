package a3;

import androidx.camera.video.t;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public interface e {

    public interface a {
        @NotNull
        e create(@NotNull t tVar);
    }

    long getAvailableBytes();

    @NotNull
    t getOutputOptions();
}
