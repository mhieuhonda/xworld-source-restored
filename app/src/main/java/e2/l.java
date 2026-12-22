package e2;

import androidx.appcompat.app.d0;
import androidx.camera.core.impl.Config;
import androidx.camera.core.l0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Config.a f24311a;

    static {
        Config.a aVarCreate = Config.a.create("camerax.core.appConfig.captureRequestConfigurator", k.class);
        Intrinsics.checkNotNullExpressionValue(aVarCreate, "create(...)");
        f24311a = aVarCreate;
    }

    public static final k getCamera2CaptureRequestConfigurator(@NotNull l0 l0Var) {
        Intrinsics.checkNotNullParameter(l0Var, "<this>");
        d0.a(l0Var.getConfig().retrieveOption(f24311a, null));
        return null;
    }

    @NotNull
    public static final Config.a getOPTION_CAPTURE_REQUEST_CONFIGURATOR() {
        return f24311a;
    }

    @NotNull
    public static final l0.a setCamera2CaptureRequestConfigurator(@NotNull l0.a aVar, @NotNull k captureRequestConfigurator) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        Intrinsics.checkNotNullParameter(captureRequestConfigurator, "captureRequestConfigurator");
        aVar.getMutableConfig().insertOption(f24311a, captureRequestConfigurator);
        return aVar;
    }
}
