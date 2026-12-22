package androidx.camera.video;

import androidx.camera.core.SurfaceRequest;
import androidx.camera.core.impl.y2;
import j$.util.DesugarCollections;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class StreamInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final StreamInfo f3526a = a(0, StreamState.INACTIVE);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Set f3527b = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList(0, -1)));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final y2 f3528c = androidx.camera.core.impl.l1.withValue(a(0, StreamState.ACTIVE));

    public enum StreamState {
        ACTIVE,
        INACTIVE
    }

    public static StreamInfo a(int i10, StreamState streamState) {
        return new l(i10, streamState, null);
    }

    public static StreamInfo b(int i10, StreamState streamState, SurfaceRequest.g gVar) {
        return new l(i10, streamState, gVar);
    }

    public abstract int getId();

    public abstract SurfaceRequest.g getInProgressTransformationInfo();

    public abstract StreamState getStreamState();
}
