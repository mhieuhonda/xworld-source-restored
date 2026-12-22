package fa;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public interface k extends gk.b {

    public interface a {
        void dispose();

        boolean isDisposed();
    }

    public interface b {
    }

    @NotNull
    a start(@NotNull b bVar);

    @Override // gk.b
    /* synthetic */ void subscribe(gk.c cVar);
}
