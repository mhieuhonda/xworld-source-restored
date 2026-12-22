package androidx.compose.ui.graphics;

import android.graphics.Shader;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class r1 {

    public static final class a extends v5 {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Shader f8851d;

        public a(Shader shader) {
            this.f8851d = shader;
        }

        @Override // androidx.compose.ui.graphics.v5
        @NotNull
        /* JADX INFO: renamed from: createShader-uvyYCjk */
        public Shader mo2467createShaderuvyYCjk(long j10) {
            return this.f8851d;
        }
    }

    @NotNull
    public static final v5 ShaderBrush(@NotNull Shader shader) {
        return new a(shader);
    }
}
