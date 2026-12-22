package androidx.compose.foundation.interaction;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public interface a extends f {

    /* JADX INFO: renamed from: androidx.compose.foundation.interaction.a$a, reason: collision with other inner class name */
    public static final class C0058a implements a {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final b f5028a;

        public C0058a(@NotNull b bVar) {
            this.f5028a = bVar;
        }

        @NotNull
        public final b getStart() {
            return this.f5028a;
        }
    }

    public static final class b implements a {
        public static final int $stable = 0;
    }

    public static final class c implements a {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final b f5029a;

        public c(@NotNull b bVar) {
            this.f5029a = bVar;
        }

        @NotNull
        public final b getStart() {
            return this.f5029a;
        }
    }
}
