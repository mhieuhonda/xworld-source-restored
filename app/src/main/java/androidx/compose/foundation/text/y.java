package androidx.compose.foundation.text;

/* JADX INFO: loaded from: classes.dex */
public abstract class y {
    public static final long a(long j10, z3.h hVar) {
        return z3.g.Offset(z3.f.m6847getXimpl(j10) < hVar.getLeft() ? hVar.getLeft() : z3.f.m6847getXimpl(j10) > hVar.getRight() ? hVar.getRight() : z3.f.m6847getXimpl(j10), z3.f.m6848getYimpl(j10) < hVar.getTop() ? hVar.getTop() : z3.f.m6848getYimpl(j10) > hVar.getBottom() ? hVar.getBottom() : z3.f.m6848getYimpl(j10));
    }
}
