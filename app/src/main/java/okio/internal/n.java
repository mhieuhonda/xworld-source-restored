package okio.internal;

import java.io.IOException;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.logging.Level;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class n extends fe.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Socket f34313a;

    public n(@NotNull Socket socket) {
        Intrinsics.checkNotNullParameter(socket, "socket");
        this.f34313a = socket;
    }

    @Override // fe.b
    @NotNull
    public IOException newTimeoutException(IOException iOException) {
        SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
        if (iOException != null) {
            socketTimeoutException.initCause(iOException);
        }
        return socketTimeoutException;
    }

    @Override // fe.b
    public void timedOut() {
        try {
            this.f34313a.close();
        } catch (AssertionError e10) {
            if (!v.isAndroidGetsocknameError(e10)) {
                throw e10;
            }
            v.f34348a.log(Level.WARNING, "Failed to close timed out socket " + this.f34313a, (Throwable) e10);
        } catch (Exception e11) {
            v.f34348a.log(Level.WARNING, "Failed to close timed out socket " + this.f34313a, (Throwable) e11);
        }
    }
}
