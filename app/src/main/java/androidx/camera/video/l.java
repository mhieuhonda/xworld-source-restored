package androidx.camera.video;

import androidx.camera.core.SurfaceRequest;
import androidx.camera.video.StreamInfo;

/* JADX INFO: loaded from: classes.dex */
public final class l extends StreamInfo {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f3948d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final StreamInfo.StreamState f3949e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final SurfaceRequest.g f3950f;

    public l(int i10, StreamInfo.StreamState streamState, SurfaceRequest.g gVar) {
        this.f3948d = i10;
        if (streamState == null) {
            throw new NullPointerException("Null streamState");
        }
        this.f3949e = streamState;
        this.f3950f = gVar;
    }

    public boolean equals(Object obj) {
        SurfaceRequest.g gVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof StreamInfo) {
            StreamInfo streamInfo = (StreamInfo) obj;
            if (this.f3948d == streamInfo.getId() && this.f3949e.equals(streamInfo.getStreamState()) && ((gVar = this.f3950f) != null ? gVar.equals(streamInfo.getInProgressTransformationInfo()) : streamInfo.getInProgressTransformationInfo() == null)) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.camera.video.StreamInfo
    public int getId() {
        return this.f3948d;
    }

    @Override // androidx.camera.video.StreamInfo
    public SurfaceRequest.g getInProgressTransformationInfo() {
        return this.f3950f;
    }

    @Override // androidx.camera.video.StreamInfo
    public StreamInfo.StreamState getStreamState() {
        return this.f3949e;
    }

    public int hashCode() {
        int iHashCode = (((this.f3948d ^ 1000003) * 1000003) ^ this.f3949e.hashCode()) * 1000003;
        SurfaceRequest.g gVar = this.f3950f;
        return iHashCode ^ (gVar == null ? 0 : gVar.hashCode());
    }

    public String toString() {
        return "StreamInfo{id=" + this.f3948d + ", streamState=" + this.f3949e + ", inProgressTransformationInfo=" + this.f3950f + "}";
    }
}
