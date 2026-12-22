package kotlin.uuid;

import java.security.SecureRandom;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    @NotNull
    public static final a INSTANCE = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SecureRandom f32611a = new SecureRandom();

    @NotNull
    public final SecureRandom getInstance() {
        return f32611a;
    }
}
