package e9;

import com.reown.sign.engine.model.EngineDO;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ConcurrentLinkedQueue f24397a = new ConcurrentLinkedQueue();

    @NotNull
    public static final ConcurrentLinkedQueue<EngineDO.v> getSessionRequestEventsQueue() {
        return f24397a;
    }
}
