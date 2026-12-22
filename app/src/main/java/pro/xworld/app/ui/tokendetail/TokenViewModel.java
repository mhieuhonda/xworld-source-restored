package pro.xworld.app.ui.tokendetail;

import android.app.Application;
import androidx.lifecycle.n1;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import pro.xworld.app.networld.token.TokenRepository;
import pro.xworld.app.ui.splash.SplashViewModel;

/* JADX INFO: loaded from: classes8.dex */
public final class TokenViewModel extends SplashViewModel {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final kotlin.i f40898e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Job f40899f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final androidx.lifecycle.k0 f40900g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f40901h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Job f40902i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Job f40903j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final androidx.lifecycle.k0 f40904k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final androidx.lifecycle.k0 f40905l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Job f40906m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final androidx.lifecycle.k0 f40907n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TokenViewModel(@NotNull Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.f40898e = kotlin.j.lazy(new Function0() { // from class: pro.xworld.app.ui.tokendetail.m0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TokenViewModel.x();
            }
        });
        this.f40900g = new androidx.lifecycle.k0();
        this.f40901h = 1;
        this.f40904k = new androidx.lifecycle.k0();
        this.f40905l = new androidx.lifecycle.k0();
        this.f40907n = new androidx.lifecycle.k0();
    }

    private final Job t() {
        return BuildersKt__Builders_commonKt.launch$default(n1.getViewModelScope(this), null, null, new TokenViewModel$launchQueryAsset$1(this, null), 3, null);
    }

    public static final TokenRepository x() {
        return TokenRepository.Companion.getInstance();
    }

    @NotNull
    public final androidx.lifecycle.g0 getLoadFinish() {
        return this.f40905l;
    }

    @NotNull
    public final androidx.lifecycle.g0 getQueryAssetState() {
        return this.f40907n;
    }

    @NotNull
    public final androidx.lifecycle.g0 getQueryAssetsState() {
        return this.f40900g;
    }

    @NotNull
    public final androidx.lifecycle.g0 getQueryHistoryState() {
        return this.f40904k;
    }

    public final void queryAsset() {
        Job job = this.f40906m;
        if (job == null || !job.isActive()) {
            this.f40906m = t();
        }
    }

    public final void queryHistory(@NotNull String symbol) {
        Intrinsics.checkNotNullParameter(symbol, "symbol");
        Job job = this.f40902i;
        if (job == null || !job.isActive()) {
            Job job2 = this.f40903j;
            if (job2 != null) {
                Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
            }
            this.f40902i = v(symbol);
        }
    }

    public final void queryHistoryMore(@NotNull String symbol) {
        Intrinsics.checkNotNullParameter(symbol, "symbol");
        Job job = this.f40903j;
        if (job == null || !job.isActive()) {
            Job job2 = this.f40902i;
            if (job2 != null) {
                Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
            }
            this.f40903j = w(symbol);
        }
    }

    public final void queryTotalAssets(@NotNull String symbol, boolean z10) {
        Intrinsics.checkNotNullParameter(symbol, "symbol");
        Job job = this.f40899f;
        if (job == null || !job.isActive()) {
            this.f40899f = u(symbol, z10);
        }
    }

    public final Object r(String str, int i10, kotlin.coroutines.e eVar) {
        return BuildersKt.withContext(Dispatchers.getIO(), new TokenViewModel$fetchHistory$2(str, i10, this, null), eVar);
    }

    public final TokenRepository s() {
        return (TokenRepository) this.f40898e.getValue();
    }

    public final Job u(String str, boolean z10) {
        return BuildersKt__Builders_commonKt.launch$default(n1.getViewModelScope(this), null, null, new TokenViewModel$launchQueryAssets$1(str, z10, this, null), 3, null);
    }

    public final Job v(String str) {
        return BuildersKt__Builders_commonKt.launch$default(n1.getViewModelScope(this), null, null, new TokenViewModel$launchQueryHistory$1(this, str, null), 3, null);
    }

    public final Job w(String str) {
        return BuildersKt__Builders_commonKt.launch$default(n1.getViewModelScope(this), null, null, new TokenViewModel$launchQueryHistoryMore$1(this, str, null), 3, null);
    }
}
