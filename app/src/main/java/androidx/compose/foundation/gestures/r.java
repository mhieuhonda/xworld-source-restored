package androidx.compose.foundation.gestures;

import java.util.Iterator;
import java.util.Map;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class r implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f4992a;

    public r(@NotNull Map<Object, Float> map) {
        this.f4992a = map;
    }

    @Override // androidx.compose.foundation.gestures.m
    public Object closestAnchor(float f10) {
        Object next;
        Iterator it = this.f4992a.entrySet().iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                float fAbs = Math.abs(f10 - ((Number) ((Map.Entry) next).getValue()).floatValue());
                do {
                    Object next2 = it.next();
                    float fAbs2 = Math.abs(f10 - ((Number) ((Map.Entry) next2).getValue()).floatValue());
                    if (Float.compare(fAbs, fAbs2) > 0) {
                        next = next2;
                        fAbs = fAbs2;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        Map.Entry entry = (Map.Entry) next;
        if (entry != null) {
            return entry.getKey();
        }
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof r) {
            return Intrinsics.areEqual(this.f4992a, ((r) obj).f4992a);
        }
        return false;
    }

    @Override // androidx.compose.foundation.gestures.m
    public int getSize() {
        return this.f4992a.size();
    }

    @Override // androidx.compose.foundation.gestures.m
    public boolean hasAnchorFor(Object obj) {
        return this.f4992a.containsKey(obj);
    }

    public int hashCode() {
        return this.f4992a.hashCode() * 31;
    }

    @Override // androidx.compose.foundation.gestures.m
    public float maxAnchor() {
        Float fM4935maxOrNull = p0.m4935maxOrNull((Iterable<Float>) this.f4992a.values());
        if (fM4935maxOrNull != null) {
            return fM4935maxOrNull.floatValue();
        }
        return Float.NaN;
    }

    @Override // androidx.compose.foundation.gestures.m
    public float minAnchor() {
        Float fM4939minOrNull = p0.m4939minOrNull((Iterable<Float>) this.f4992a.values());
        if (fM4939minOrNull != null) {
            return fM4939minOrNull.floatValue();
        }
        return Float.NaN;
    }

    @Override // androidx.compose.foundation.gestures.m
    public float positionOf(Object obj) {
        Float f10 = (Float) this.f4992a.get(obj);
        if (f10 != null) {
            return f10.floatValue();
        }
        return Float.NaN;
    }

    @NotNull
    public String toString() {
        return "MapDraggableAnchors(" + this.f4992a + ')';
    }

    @Override // androidx.compose.foundation.gestures.m
    public Object closestAnchor(float f10, boolean z10) {
        Object next;
        Iterator it = this.f4992a.entrySet().iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                float fFloatValue = ((Number) ((Map.Entry) next).getValue()).floatValue();
                float f11 = z10 ? fFloatValue - f10 : f10 - fFloatValue;
                if (f11 < 0.0f) {
                    f11 = Float.POSITIVE_INFINITY;
                }
                do {
                    Object next2 = it.next();
                    float fFloatValue2 = ((Number) ((Map.Entry) next2).getValue()).floatValue();
                    float f12 = z10 ? fFloatValue2 - f10 : f10 - fFloatValue2;
                    if (f12 < 0.0f) {
                        f12 = Float.POSITIVE_INFINITY;
                    }
                    if (Float.compare(f11, f12) > 0) {
                        next = next2;
                        f11 = f12;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        Map.Entry entry = (Map.Entry) next;
        if (entry != null) {
            return entry.getKey();
        }
        return null;
    }
}
