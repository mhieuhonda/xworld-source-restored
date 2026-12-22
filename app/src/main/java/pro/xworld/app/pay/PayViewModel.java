package pro.xworld.app.pay;

import android.app.Application;
import androidx.lifecycle.m1;
import androidx.lifecycle.n1;
import androidx.lifecycle.q1;
import androidx.lifecycle.r1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class PayViewModel extends androidx.lifecycle.a {

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final pro.xworld.app.respository.d f38248a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Job f38249b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.lifecycle.k0 f38250c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Job f38251d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.lifecycle.k0 f38252e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Job f38253f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final androidx.lifecycle.k0 f38254g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Job f38255h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final androidx.lifecycle.k0 f38256i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Job f38257j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final androidx.lifecycle.k0 f38258k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Job f38259l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final androidx.lifecycle.k0 f38260m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Job f38261n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final androidx.lifecycle.k0 f38262o;

    public static final class a {

        /* JADX INFO: renamed from: pro.xworld.app.pay.PayViewModel$a$a, reason: collision with other inner class name */
        public static final class C0560a implements q1.c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Application f38263a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ pro.xworld.app.respository.d f38264b;

            public C0560a(Application application, pro.xworld.app.respository.d dVar) {
                this.f38263a = application;
                this.f38264b = dVar;
            }

            @Override // androidx.lifecycle.q1.c
            public /* bridge */ <T extends m1> T create(Class<T> cls, s5.a aVar) {
                return (T) r1.b(this, cls, aVar);
            }

            @Override // androidx.lifecycle.q1.c
            public /* bridge */ <T extends m1> T create(kotlin.reflect.d dVar, s5.a aVar) {
                return (T) r1.c(this, dVar, aVar);
            }

            @Override // androidx.lifecycle.q1.c
            public <T extends m1> T create(Class<T> modelClass) {
                Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                return new PayViewModel(this.f38263a, this.f38264b);
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final q1.c provideFactory(@NotNull Application application, @NotNull pro.xworld.app.respository.d payRepository) {
            Intrinsics.checkNotNullParameter(application, "application");
            Intrinsics.checkNotNullParameter(payRepository, "payRepository");
            return new C0560a(application, payRepository);
        }

        public a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PayViewModel(@NotNull Application application, @NotNull pro.xworld.app.respository.d payRepository) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(payRepository, "payRepository");
        this.f38248a = payRepository;
        this.f38250c = new androidx.lifecycle.k0();
        this.f38252e = new androidx.lifecycle.k0();
        this.f38254g = new androidx.lifecycle.k0();
        this.f38256i = new androidx.lifecycle.k0();
        this.f38258k = new androidx.lifecycle.k0();
        this.f38260m = new androidx.lifecycle.k0();
        this.f38262o = new androidx.lifecycle.k0();
    }

    public final Object a(kotlin.coroutines.e eVar) {
        return BuildersKt.withContext(Dispatchers.getIO(), new PayViewModel$getUserInfoInRepository$2(this, null), eVar);
    }

    public final Job b(String str, String str2) {
        return BuildersKt__Builders_commonKt.launch$default(n1.getViewModelScope(this), null, null, new PayViewModel$launchBindStoreUser$1(this, str, str2, null), 3, null);
    }

    public final void bindStoreUser(@NotNull String mchId, @NotNull String thirdUserId) {
        Intrinsics.checkNotNullParameter(mchId, "mchId");
        Intrinsics.checkNotNullParameter(thirdUserId, "thirdUserId");
        Job job = this.f38259l;
        if (job == null || !job.isActive()) {
            this.f38259l = b(mchId, thirdUserId);
        }
    }

    public final Job c() {
        return BuildersKt__Builders_commonKt.launch$default(n1.getViewModelScope(this), null, null, new PayViewModel$launchCheckPassword$1(this, null), 3, null);
    }

    public final void checkPassword() {
        Job job = this.f38251d;
        if (job == null || !job.isActive()) {
            this.f38251d = c();
        }
    }

    public final Job d() {
        return BuildersKt__Builders_commonKt.launch$default(n1.getViewModelScope(this), null, null, new PayViewModel$launchGetUserInfo$1(this, null), 3, null);
    }

    public final Job e(String str, String str2) {
        return BuildersKt__Builders_commonKt.launch$default(n1.getViewModelScope(this), null, null, new PayViewModel$launchQueryOrder$1(this, str, str2, null), 3, null);
    }

    public final Job f(String str) {
        return BuildersKt__Builders_commonKt.launch$default(n1.getViewModelScope(this), null, null, new PayViewModel$launchSetPassword$1(this, str, null), 3, null);
    }

    public final Job g(String str, String str2) {
        return BuildersKt__Builders_commonKt.launch$default(n1.getViewModelScope(this), null, null, new PayViewModel$launchSubmitOrder$1(this, str, str2, null), 3, null);
    }

    @NotNull
    public final androidx.lifecycle.g0 getBindStoreUserState() {
        return this.f38260m;
    }

    @NotNull
    public final androidx.lifecycle.g0 getCheckPasswordState() {
        return this.f38252e;
    }

    @NotNull
    public final androidx.lifecycle.g0 getQueryOrderState() {
        return this.f38250c;
    }

    @NotNull
    public final androidx.lifecycle.g0 getSetPasswordState() {
        return this.f38254g;
    }

    @NotNull
    public final androidx.lifecycle.g0 getSubmitOrderState() {
        return this.f38258k;
    }

    @NotNull
    public final androidx.lifecycle.g0 getSubmitPasswordState() {
        return this.f38256i;
    }

    public final void getUserInfo() {
        Job job = this.f38261n;
        if (job == null || !job.isActive()) {
            this.f38261n = d();
        }
    }

    @NotNull
    public final androidx.lifecycle.g0 getUserInfoJobUserState() {
        return this.f38262o;
    }

    public final Job h(String str, String str2, String str3, String str4) {
        return BuildersKt__Builders_commonKt.launch$default(n1.getViewModelScope(this), null, null, new PayViewModel$launchSubmitOrder1$1(this, str, str2, str3, str4, null), 3, null);
    }

    public final Job i(String str) {
        return BuildersKt__Builders_commonKt.launch$default(n1.getViewModelScope(this), null, null, new PayViewModel$launchSubmitPassword$1(this, str, null), 3, null);
    }

    public final Object j(String str, kotlin.coroutines.e eVar) {
        return BuildersKt.withContext(Dispatchers.getIO(), new PayViewModel$setPasswordInRepository$2(str, this, null), eVar);
    }

    public final Object k(String str, kotlin.coroutines.e eVar) {
        return BuildersKt.withContext(Dispatchers.getIO(), new PayViewModel$submitPasswordInRepository$2(str, this, null), eVar);
    }

    public final void queryOrder(@NotNull String mchId, @NotNull String orderId) {
        Intrinsics.checkNotNullParameter(mchId, "mchId");
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        Job job = this.f38249b;
        if (job == null || !job.isActive()) {
            this.f38249b = e(mchId, orderId);
        }
    }

    public final void setPassword(@NotNull String password) {
        Intrinsics.checkNotNullParameter(password, "password");
        Job job = this.f38253f;
        if (job == null || !job.isActive()) {
            this.f38253f = f(password);
        }
    }

    public final void submitOrder(@NotNull String password, @NotNull String orderId) {
        Intrinsics.checkNotNullParameter(password, "password");
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        Job job = this.f38257j;
        if (job == null || !job.isActive()) {
            this.f38257j = g(password, orderId);
        }
    }

    public final void submitOrder1(@NotNull String orderId, @NotNull String address, @NotNull String encrypted, @NotNull String sign) {
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        Intrinsics.checkNotNullParameter(address, "address");
        Intrinsics.checkNotNullParameter(encrypted, "encrypted");
        Intrinsics.checkNotNullParameter(sign, "sign");
        Job job = this.f38257j;
        if (job == null || !job.isActive()) {
            this.f38257j = h(orderId, address, encrypted, sign);
        }
    }

    public final void submitPassword(@NotNull String password) {
        Intrinsics.checkNotNullParameter(password, "password");
        Job job = this.f38255h;
        if (job == null || !job.isActive()) {
            this.f38255h = i(password);
        }
    }
}
