package androidx.datastore.preferences.protobuf;

/* JADX INFO: loaded from: classes3.dex */
public class v implements s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final v f13565a = new v();

    public static v getInstance() {
        return f13565a;
    }

    @Override // androidx.datastore.preferences.protobuf.s0
    public boolean isSupported(Class<?> cls) {
        return GeneratedMessageLite.class.isAssignableFrom(cls);
    }

    @Override // androidx.datastore.preferences.protobuf.s0
    public r0 messageInfoFor(Class<?> cls) {
        if (!GeneratedMessageLite.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Unsupported message type: " + cls.getName());
        }
        try {
            return (r0) GeneratedMessageLite.p(cls.asSubclass(GeneratedMessageLite.class)).h();
        } catch (Exception e10) {
            throw new RuntimeException("Unable to get message info for " + cls.getName(), e10);
        }
    }
}
