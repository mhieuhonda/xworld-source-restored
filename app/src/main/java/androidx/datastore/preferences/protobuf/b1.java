package androidx.datastore.preferences.protobuf;

import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes3.dex */
public final class b1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f13337a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Field f13338b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Field f13339c;

    public b1(int i10, Field field, Field field2) {
        this.f13337a = i10;
        this.f13338b = field;
        this.f13339c = field2;
    }

    public Field getCaseField() {
        return this.f13338b;
    }

    public int getId() {
        return this.f13337a;
    }

    public Field getValueField() {
        return this.f13339c;
    }
}
