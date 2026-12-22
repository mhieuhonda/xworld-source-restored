package pro.xworld.app.ui.web;

import android.app.Application;
import androidx.lifecycle.g0;
import androidx.lifecycle.k0;
import androidx.lifecycle.n1;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import pro.xworld.app.networld.web.WebRepository;

/* JADX INFO: loaded from: classes8.dex */
public final class WebViewModel extends androidx.lifecycle.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlin.i f41333a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Job f41334b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k0 f41335c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WebViewModel(@NotNull Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.f41333a = kotlin.j.lazy(new Function0() { // from class: pro.xworld.app.ui.web.j
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return WebViewModel.e();
            }
        });
        this.f41335c = new k0();
    }

    public static final WebRepository e() {
        return WebRepository.Companion.getInstance();
    }

    public final WebRepository b() {
        return (WebRepository) this.f41333a.getValue();
    }

    public final Job c(long j10, boolean z10) {
        return BuildersKt__Builders_commonKt.launch$default(n1.getViewModelScope(this), null, null, new WebViewModel$launchReportMiniGame$1(this, j10, z10, null), 3, null);
    }

    public final Object d(long j10, boolean z10, kotlin.coroutines.e eVar) {
        return BuildersKt.withContext(Dispatchers.getIO(), new WebViewModel$reportGame$2(j10, z10, this, null), eVar);
    }

    @NotNull
    public final g0 getReportMiniGameState() {
        return this.f41335c;
    }

    public final void reportMiniGame(long j10, boolean z10) {
        Job job = this.f41334b;
        if (job == null || !job.isActive()) {
            this.f41334b = c(j10, z10);
        }
    }
}
