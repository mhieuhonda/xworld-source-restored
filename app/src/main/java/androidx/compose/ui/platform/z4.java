package androidx.compose.ui.platform;

import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class z4 implements androidx.compose.ui.node.g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f10103a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f10104b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Float f10105c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Float f10106d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public androidx.compose.ui.semantics.j f10107e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public androidx.compose.ui.semantics.j f10108f;

    public z4(int i10, @NotNull List<z4> list, Float f10, Float f11, androidx.compose.ui.semantics.j jVar, androidx.compose.ui.semantics.j jVar2) {
        this.f10103a = i10;
        this.f10104b = list;
        this.f10105c = f10;
        this.f10106d = f11;
        this.f10107e = jVar;
        this.f10108f = jVar2;
    }

    @NotNull
    public final List<z4> getAllScopes() {
        return this.f10104b;
    }

    public final androidx.compose.ui.semantics.j getHorizontalScrollAxisRange() {
        return this.f10107e;
    }

    public final Float getOldXValue() {
        return this.f10105c;
    }

    public final Float getOldYValue() {
        return this.f10106d;
    }

    public final int getSemanticsNodeId() {
        return this.f10103a;
    }

    public final androidx.compose.ui.semantics.j getVerticalScrollAxisRange() {
        return this.f10108f;
    }

    @Override // androidx.compose.ui.node.g1
    public boolean isValidOwnerScope() {
        return this.f10104b.contains(this);
    }

    public final void setHorizontalScrollAxisRange(androidx.compose.ui.semantics.j jVar) {
        this.f10107e = jVar;
    }

    public final void setOldXValue(Float f10) {
        this.f10105c = f10;
    }

    public final void setOldYValue(Float f10) {
        this.f10106d = f10;
    }

    public final void setVerticalScrollAxisRange(androidx.compose.ui.semantics.j jVar) {
        this.f10108f = jVar;
    }
}
