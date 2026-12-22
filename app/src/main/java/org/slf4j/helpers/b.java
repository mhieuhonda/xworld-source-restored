package org.slf4j.helpers;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import org.slf4j.Marker;

/* JADX INFO: loaded from: classes7.dex */
public class b implements hk.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConcurrentMap f36553a = new ConcurrentHashMap();

    @Override // hk.b
    public boolean detachMarker(String str) {
        return (str == null || this.f36553a.remove(str) == null) ? false : true;
    }

    @Override // hk.b
    public boolean exists(String str) {
        if (str == null) {
            return false;
        }
        return this.f36553a.containsKey(str);
    }

    @Override // hk.b
    public Marker getDetachedMarker(String str) {
        return new BasicMarker(str);
    }

    @Override // hk.b
    public Marker getMarker(String str) {
        if (str == null) {
            throw new IllegalArgumentException("Marker name cannot be null");
        }
        Marker basicMarker = (Marker) this.f36553a.get(str);
        if (basicMarker == null) {
            basicMarker = new BasicMarker(str);
            Marker marker = (Marker) this.f36553a.putIfAbsent(str, basicMarker);
            if (marker != null) {
                return marker;
            }
        }
        return basicMarker;
    }
}
