package app.cash.sqldelight.logs;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.p0;
import org.jetbrains.annotations.NotNull;
import v6.e;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f16015a = new ArrayList();

    @Override // v6.e
    public void bindBoolean(int i10, Boolean bool) {
        this.f16015a.add(bool);
    }

    @Override // v6.e
    public void bindBytes(int i10, byte[] bArr) {
        this.f16015a.add(bArr);
    }

    @Override // v6.e
    public void bindDouble(int i10, Double d10) {
        this.f16015a.add(d10);
    }

    @Override // v6.e
    public void bindLong(int i10, Long l10) {
        this.f16015a.add(l10);
    }

    @Override // v6.e
    public void bindString(int i10, String str) {
        this.f16015a.add(str);
    }

    @NotNull
    public final List<Object> getAndClearParameters() {
        List<Object> list = p0.toList(this.f16015a);
        this.f16015a.clear();
        return list;
    }
}
