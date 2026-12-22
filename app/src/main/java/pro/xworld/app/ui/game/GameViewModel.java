package pro.xworld.app.ui.game;

import android.app.Application;
import androidx.lifecycle.g0;
import androidx.lifecycle.k0;
import androidx.lifecycle.n1;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import pro.xworld.app.networld.main.MainRepository;

/* JADX INFO: loaded from: classes8.dex */
public final class GameViewModel extends androidx.lifecycle.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlin.i f38494a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Job f38495b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k0 f38496c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final k0 f38497d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Job f38498e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final k0 f38499f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Job f38500g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final k0 f38501h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Job f38502i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final k0 f38503j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GameViewModel(@NotNull Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.f38494a = kotlin.j.lazy(new Function0() { // from class: pro.xworld.app.ui.game.v
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return GameViewModel.i();
            }
        });
        this.f38496c = new k0();
        this.f38497d = new k0(Boolean.FALSE);
        this.f38499f = new k0();
        this.f38501h = new k0();
        this.f38503j = new k0();
    }

    public static final MainRepository i() {
        return MainRepository.Companion.getInstance();
    }

    public final Object b(long j10, String str, String str2, kotlin.coroutines.e eVar) throws Throwable {
        kotlin.coroutines.i iVar = new kotlin.coroutines.i(IntrinsicsKt__IntrinsicsJvmKt.intercepted(eVar));
        BuildersKt__Builders_commonKt.launch$default(n1.getViewModelScope(this), null, null, new GameViewModel$doReportResult$2$1(this, j10, str, str2, iVar, null), 3, null);
        Object orThrow = iVar.getOrThrow();
        if (orThrow == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()) {
            pb.f.probeCoroutineSuspended(eVar);
        }
        return orThrow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4, types: [int] */
    /* JADX WARN: Type inference failed for: r5v6, types: [int] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x0109 -> B:39:0x010d). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(long r17, java.lang.String r19, java.lang.String r20, kotlin.coroutines.e r21) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 286
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: pro.xworld.app.ui.game.GameViewModel.c(long, java.lang.String, java.lang.String, kotlin.coroutines.e):java.lang.Object");
    }

    public final MainRepository d() {
        return (MainRepository) this.f38494a.getValue();
    }

    public final Job e(long j10, String str, int i10) {
        return BuildersKt__Builders_commonKt.launch$default(n1.getViewModelScope(this), null, null, new GameViewModel$launchExit$1(this, j10, str, i10, null), 3, null);
    }

    public final Job f(long j10, String str) {
        return BuildersKt__Builders_commonKt.launch$default(n1.getViewModelScope(this), null, null, new GameViewModel$launchJoin$1(this, j10, str, null), 3, null);
    }

    public final Job g() {
        return BuildersKt__Builders_commonKt.launch$default(n1.getViewModelScope(this), null, null, new GameViewModel$launchQueryAsset$1(this, null), 3, null);
    }

    @NotNull
    public final g0 getGameStatus() {
        return this.f38497d;
    }

    @NotNull
    public final g0 getQueryAssetState() {
        return this.f38496c;
    }

    @NotNull
    public final g0 getQueryExitState() {
        return this.f38501h;
    }

    @NotNull
    public final g0 getQueryJoinState() {
        return this.f38499f;
    }

    @NotNull
    public final g0 getQueryUserResultState() {
        return this.f38503j;
    }

    public final Job h(long j10, String str, String str2) {
        return BuildersKt__Builders_commonKt.launch$default(n1.getViewModelScope(this), null, null, new GameViewModel$launchUserResult$1(this, j10, str, str2, null), 3, null);
    }

    public final void queryExit(long j10, @NotNull String roomId, int i10) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Job job = this.f38500g;
        if (job == null || !job.isActive()) {
            this.f38500g = e(j10, roomId, i10);
        }
    }

    public final void queryJoin(long j10, @NotNull String roomId) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Job job = this.f38498e;
        if (job == null || !job.isActive()) {
            this.f38498e = f(j10, roomId);
        }
    }

    public final void queryUserAsset() {
        Job job = this.f38495b;
        if (job == null || !job.isActive()) {
            this.f38495b = g();
        }
    }

    public final void queryUserResult(long j10, @NotNull String roomId, @NotNull String gameRoundId) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(gameRoundId, "gameRoundId");
        Job job = this.f38502i;
        if (job == null || !job.isActive()) {
            this.f38502i = h(j10, roomId, gameRoundId);
        }
    }

    public final void updateGameStatus(boolean z10) {
        this.f38497d.setValue(Boolean.valueOf(z10));
    }
}
