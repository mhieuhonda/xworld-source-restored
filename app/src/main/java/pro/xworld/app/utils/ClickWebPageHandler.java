package pro.xworld.app.utils;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.constraintlayout.core.motion.utils.x;
import com.google.android.gms.fido.fido2.api.common.DevicePublicKeyStringDef;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.tapjoy.TJAdUnitConstants;
import com.tapjoy.TapjoyConstants;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import pro.xworld.app.net.bean.NFTToken;
import pro.xworld.app.net.bean.ProductDeeplink;
import pro.xworld.app.net.bean.WebData;
import pro.xworld.app.networld.global.GlobalNetHelper;
import pro.xworld.app.ui.web.TransparentWebViewActivity;
import pro.xworld.app.ui.web.WebViewActivity;
import pro.xworld.app.utils.m0;

/* JADX INFO: loaded from: classes8.dex */
public final class ClickWebPageHandler {

    @NotNull
    public static final String ACTIVITY_SPRITE = "activity/sprite";

    @NotNull
    public static final String AGENT = "agents";

    @NotNull
    public static final String AGENT_CREATE = "agents/create";

    @NotNull
    public static final String AI_AGENT = "activity/ai_exp";

    @NotNull
    public static final String CAMPAIGN = "task/web3";

    @NotNull
    public static final String CAMPAIGN_HISTORY = "task/web3/history";

    @NotNull
    public static final String FEEDBACK = "user/feedback";

    @NotNull
    public static final String GIFT_CODE = "giftcode";

    @NotNull
    public static final String HONOR = "honor";

    @NotNull
    public static final ClickWebPageHandler INSTANCE = new ClickWebPageHandler();

    @NotNull
    public static final String INVEST = "invest?actId=USDT_INVEST&investId=1";

    @NotNull
    public static final String LOGIN_PHONE = "user/login?type=login";

    @NotNull
    public static final String LOGIN_TWITTER = "user/login-twitter?cua=1";

    @NotNull
    public static final String LUCKY_DROP = "luckydrop";

    @NotNull
    public static final String MARKET_CONTRIBUTE = "market?tab=contribute&backShow=1";

    @NotNull
    public static final String MARKET_HAPPY = "market?tab=happy&backShow=1";

    @NotNull
    public static final String MARKET_KTHER = "market?tab=kther&backShow=1";

    @NotNull
    public static final String MARKET_SHOW = "market?backShow=1";

    @NotNull
    public static final String NEWBIE_STEP = "mission/newbie";

    @NotNull
    public static final String OFFER = "offer";

    @NotNull
    public static final String PET_GAME = "petGame?from=panel";

    @NotNull
    public static final String PET_V2 = "petV2?from=appTab";

    @NotNull
    public static final String PET_V2_GUIDE = "petV2/guide";

    @NotNull
    public static final String PET_V2_INFO = "petV2/info";

    @NotNull
    public static final String PET_V2_MARKET = "petV2/market";

    @NotNull
    public static final String POOL = "pool?from=appTab";

    @NotNull
    public static final String PROFILE = "profile";

    @NotNull
    public static final String PROFILE_ACCOUNT = "profile/account";

    @NotNull
    public static final String PROFILE_CREATE = "profile/create";

    @NotNull
    public static final String PROFILE_FOLLOW = "profile/followTask";

    @NotNull
    public static final String PVP = "pvp?from=appHome";

    @NotNull
    public static final String REPORT = "user/report";

    @NotNull
    public static final String SETTING = "user/setting";

    @NotNull
    public static final String SHARE = "share?from=appHome";

    @NotNull
    public static final String SHARE_TAB = "shareTab";

    @NotNull
    public static final String TASK_RANK = "task/rank";

    @NotNull
    public static final String TASK_SHOP = "task/shop";

    @NotNull
    public static final String TRAN_BIND_CODE = "user/bindCode";

    @NotNull
    public static final String TRAN_BUILD_CHEST = "buildDialog/chest?chestIndex=0";

    @NotNull
    public static final String TRAN_DAY_PLAN = "appDialog?type=dayplan";

    @NotNull
    public static final String TRAN_MPET = "appDialog?type=mpet";

    @NotNull
    public static final String TRAN_NEW_PLAN = "appDialog?type=newplan";

    @NotNull
    public static final String TRAN_WALLET_DAPP = "wallet/dapp";

    @NotNull
    public static final String TRAN_WALLET_SIGN = "wallet/sign";

    @NotNull
    public static final String VOTE = "vote";

    @NotNull
    public static final String VOTE_V2 = "voteV2";

    @NotNull
    public static final String WALLET_CREATE = "wallet/create";

    @NotNull
    public static final String WALLET_CREATE1 = "wallet/create?backup=1";

    @NotNull
    public static final String WALLET_CREATE2 = "wallet/create?reset=1";

    @NotNull
    public static final String WALLET_CREATE_RULE = "wallet/createRule";

    @NotNull
    public static final String WALLET_EXCHANGE = "wallet/exchange";

    @NotNull
    public static final String WALLET_EXCHANGE_HISTORY = "wallet/exchangeHistory";

    @NotNull
    public static final String WALLET_EXCHANGE_RULE = "wallet/exchangeRule";

    @NotNull
    public static final String WALLET_RECOVERY = "wallet/recovery";

    @NotNull
    public static final String WITHDRAW = "user/withdraw";

    @NotNull
    public static final String WITHDRAW_RECHARGE = "user/withdraw?tab=recharge";

    @NotNull
    public static final String WITHDRAW_WITHDRAW = "user/withdraw?tab=withdraw";

    /* JADX INFO: renamed from: pro.xworld.app.utils.ClickWebPageHandler$checkRouteCollectionPage$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @pb.d(c = "pro.xworld.app.utils.ClickWebPageHandler$checkRouteCollectionPage$1", f = "ClickWebPageHandler.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, kotlin.coroutines.e<? super Unit>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ String $link;
        final /* synthetic */ boolean $needFinish;
        int label;

        /* JADX INFO: renamed from: pro.xworld.app.utils.ClickWebPageHandler$checkRouteCollectionPage$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
        @pb.d(c = "pro.xworld.app.utils.ClickWebPageHandler$checkRouteCollectionPage$1$1", f = "ClickWebPageHandler.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        public static final class C05991 extends SuspendLambda implements Function2<CoroutineScope, kotlin.coroutines.e<? super Unit>, Object> {
            final /* synthetic */ Context $context;
            final /* synthetic */ boolean $needFinish;
            final /* synthetic */ String $path;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C05991(Context context, String str, boolean z10, kotlin.coroutines.e<? super C05991> eVar) {
                super(2, eVar);
                this.$context = context;
                this.$path = str;
                this.$needFinish = z10;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.e<Unit> create(Object obj, kotlin.coroutines.e<?> eVar) {
                return new C05991(this.$context, this.$path, this.$needFinish, eVar);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.l.throwOnFailure(obj);
                ClickWebPageHandler.showWebView$default(ClickWebPageHandler.INSTANCE, this.$context, this.$path, false, 4, null);
                if (this.$needFinish) {
                    Context context = this.$context;
                    if (context instanceof Activity) {
                        ((Activity) context).finish();
                    }
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, kotlin.coroutines.e<? super Unit> eVar) {
                return ((C05991) create(coroutineScope, eVar)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: renamed from: pro.xworld.app.utils.ClickWebPageHandler$checkRouteCollectionPage$1$2, reason: invalid class name */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
        @pb.d(c = "pro.xworld.app.utils.ClickWebPageHandler$checkRouteCollectionPage$1$2", f = "ClickWebPageHandler.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, kotlin.coroutines.e<? super Unit>, Object> {
            final /* synthetic */ Context $context;
            final /* synthetic */ boolean $needFinish;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(boolean z10, Context context, kotlin.coroutines.e<? super AnonymousClass2> eVar) {
                super(2, eVar);
                this.$needFinish = z10;
                this.$context = context;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.e<Unit> create(Object obj, kotlin.coroutines.e<?> eVar) {
                return new AnonymousClass2(this.$needFinish, this.$context, eVar);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.l.throwOnFailure(obj);
                if (this.$needFinish) {
                    Context context = this.$context;
                    if (context instanceof Activity) {
                        ((Activity) context).finish();
                    }
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, kotlin.coroutines.e<? super Unit> eVar) {
                return ((AnonymousClass2) create(coroutineScope, eVar)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Context context, String str, boolean z10, kotlin.coroutines.e<? super AnonymousClass1> eVar) {
            super(2, eVar);
            this.$context = context;
            this.$link = str;
            this.$needFinish = z10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.e<Unit> create(Object obj, kotlin.coroutines.e<?> eVar) {
            return new AnonymousClass1(this.$context, this.$link, this.$needFinish, eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String str;
            kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.l.throwOnFailure(obj);
            try {
            } catch (Exception e10) {
                e10.printStackTrace();
                BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new AnonymousClass2(this.$needFinish, this.$context, null), 3, null);
            }
            if (this.$context != null && (str = this.$link) != null && str.length() != 0) {
                long queryParameter = j2.getQueryParameter(Uri.parse(this.$link), "id", 0L);
                if (queryParameter <= 0) {
                    return Unit.INSTANCE;
                }
                ClickWebPageHandler clickWebPageHandler = ClickWebPageHandler.INSTANCE;
                BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C05991(this.$context, clickWebPageHandler.a(this.$link, clickWebPageHandler.getProductRankPath(pb.a.boxLong(queryParameter)), "id"), this.$needFinish, null), 3, null);
                return Unit.INSTANCE;
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, kotlin.coroutines.e<? super Unit> eVar) {
            return ((AnonymousClass1) create(coroutineScope, eVar)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: pro.xworld.app.utils.ClickWebPageHandler$checkRouteProductPage$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @pb.d(c = "pro.xworld.app.utils.ClickWebPageHandler$checkRouteProductPage$1", f = "ClickWebPageHandler.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    public static final class C16531 extends SuspendLambda implements Function2<CoroutineScope, kotlin.coroutines.e<? super Unit>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ String $link;
        final /* synthetic */ boolean $needFinish;
        final /* synthetic */ String $source;
        int label;

        /* JADX INFO: renamed from: pro.xworld.app.utils.ClickWebPageHandler$checkRouteProductPage$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
        @pb.d(c = "pro.xworld.app.utils.ClickWebPageHandler$checkRouteProductPage$1$1", f = "ClickWebPageHandler.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        public static final class C06001 extends SuspendLambda implements Function2<CoroutineScope, kotlin.coroutines.e<? super Unit>, Object> {
            final /* synthetic */ Context $context;
            final /* synthetic */ boolean $needFinish;
            final /* synthetic */ String $path;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C06001(Context context, String str, boolean z10, kotlin.coroutines.e<? super C06001> eVar) {
                super(2, eVar);
                this.$context = context;
                this.$path = str;
                this.$needFinish = z10;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.e<Unit> create(Object obj, kotlin.coroutines.e<?> eVar) {
                return new C06001(this.$context, this.$path, this.$needFinish, eVar);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.l.throwOnFailure(obj);
                ClickWebPageHandler.showWebView$default(ClickWebPageHandler.INSTANCE, this.$context, this.$path, false, 4, null);
                if (this.$needFinish) {
                    Context context = this.$context;
                    if (context instanceof Activity) {
                        ((Activity) context).finish();
                    }
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, kotlin.coroutines.e<? super Unit> eVar) {
                return ((C06001) create(coroutineScope, eVar)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: renamed from: pro.xworld.app.utils.ClickWebPageHandler$checkRouteProductPage$1$2, reason: invalid class name */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
        @pb.d(c = "pro.xworld.app.utils.ClickWebPageHandler$checkRouteProductPage$1$2", f = "ClickWebPageHandler.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, kotlin.coroutines.e<? super Unit>, Object> {
            final /* synthetic */ Context $context;
            final /* synthetic */ ProductDeeplink $data;
            final /* synthetic */ boolean $needFinish;
            final /* synthetic */ String $productId;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(Context context, ProductDeeplink productDeeplink, String str, boolean z10, kotlin.coroutines.e<? super AnonymousClass2> eVar) {
                super(2, eVar);
                this.$context = context;
                this.$data = productDeeplink;
                this.$productId = str;
                this.$needFinish = z10;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.e<Unit> create(Object obj, kotlin.coroutines.e<?> eVar) {
                return new AnonymousClass2(this.$context, this.$data, this.$productId, this.$needFinish, eVar);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.l.throwOnFailure(obj);
                ClickWebPageHandler.INSTANCE.b(this.$context, this.$data, this.$productId);
                if (this.$needFinish) {
                    Context context = this.$context;
                    if (context instanceof Activity) {
                        ((Activity) context).finish();
                    }
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, kotlin.coroutines.e<? super Unit> eVar) {
                return ((AnonymousClass2) create(coroutineScope, eVar)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: renamed from: pro.xworld.app.utils.ClickWebPageHandler$checkRouteProductPage$1$3, reason: invalid class name */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nClickWebPageHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ClickWebPageHandler.kt\npro/xworld/app/utils/ClickWebPageHandler$checkRouteProductPage$1$3\n+ 2 GlobalNetHelper.kt\npro/xworld/app/networld/global/GlobalNetHelper\n*L\n1#1,603:1\n302#2:604\n315#2:605\n*S KotlinDebug\n*F\n+ 1 ClickWebPageHandler.kt\npro/xworld/app/utils/ClickWebPageHandler$checkRouteProductPage$1$3\n*L\n300#1:604\n300#1:605\n*E\n"})
        @pb.d(c = "pro.xworld.app.utils.ClickWebPageHandler$checkRouteProductPage$1$3", f = "ClickWebPageHandler.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, kotlin.coroutines.e<? super Unit>, Object> {
            final /* synthetic */ Context $context;
            final /* synthetic */ String $link;
            final /* synthetic */ boolean $needFinish;
            final /* synthetic */ String $productId;
            final /* synthetic */ String $source;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(boolean z10, Context context, String str, String str2, String str3, kotlin.coroutines.e<? super AnonymousClass3> eVar) {
                super(2, eVar);
                this.$needFinish = z10;
                this.$context = context;
                this.$link = str;
                this.$productId = str2;
                this.$source = str3;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.e<Unit> create(Object obj, kotlin.coroutines.e<?> eVar) {
                return new AnonymousClass3(this.$needFinish, this.$context, this.$link, this.$productId, this.$source, eVar);
            }

            /* JADX WARN: Type inference failed for: r1v6, types: [T, pro.xworld.app.ui.g] */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.l.throwOnFailure(obj);
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                if (!this.$needFinish) {
                    ?? gVar = new pro.xworld.app.ui.g(this.$context, false, 2, null);
                    objectRef.element = gVar;
                    pro.xworld.app.ui.g.show$default(gVar, null, 1, null);
                }
                GlobalNetHelper globalNetHelper = GlobalNetHelper.INSTANCE;
                String str = this.$link;
                BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getDefault()), null, null, new ClickWebPageHandler$checkRouteProductPage$1$3$invokeSuspend$$inlined$getDeeplinkProduct$1(str, null, this.$needFinish, this.$context, str, this.$productId, this.$source, objectRef), 3, null);
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, kotlin.coroutines.e<? super Unit> eVar) {
                return ((AnonymousClass3) create(coroutineScope, eVar)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: renamed from: pro.xworld.app.utils.ClickWebPageHandler$checkRouteProductPage$1$4, reason: invalid class name */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
        @pb.d(c = "pro.xworld.app.utils.ClickWebPageHandler$checkRouteProductPage$1$4", f = "ClickWebPageHandler.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        public static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, kotlin.coroutines.e<? super Unit>, Object> {
            final /* synthetic */ Context $context;
            final /* synthetic */ boolean $needFinish;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass4(boolean z10, Context context, kotlin.coroutines.e<? super AnonymousClass4> eVar) {
                super(2, eVar);
                this.$needFinish = z10;
                this.$context = context;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.e<Unit> create(Object obj, kotlin.coroutines.e<?> eVar) {
                return new AnonymousClass4(this.$needFinish, this.$context, eVar);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.l.throwOnFailure(obj);
                if (this.$needFinish) {
                    Context context = this.$context;
                    if (context instanceof Activity) {
                        ((Activity) context).finish();
                    }
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, kotlin.coroutines.e<? super Unit> eVar) {
                return ((AnonymousClass4) create(coroutineScope, eVar)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C16531(Context context, String str, String str2, boolean z10, kotlin.coroutines.e<? super C16531> eVar) {
            super(2, eVar);
            this.$context = context;
            this.$link = str;
            this.$source = str2;
            this.$needFinish = z10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.e<Unit> create(Object obj, kotlin.coroutines.e<?> eVar) {
            return new C16531(this.$context, this.$link, this.$source, this.$needFinish, eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String str;
            kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.l.throwOnFailure(obj);
            try {
            } catch (Exception e10) {
                e10.printStackTrace();
                BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new AnonymousClass4(this.$needFinish, this.$context, null), 3, null);
            }
            if (this.$context != null && (str = this.$link) != null && str.length() != 0) {
                Uri uri = Uri.parse(this.$link);
                String queryParameter = j2.getQueryParameter(uri, "id", "");
                Intrinsics.checkNotNull(queryParameter);
                if (queryParameter.length() == 0) {
                    return Unit.INSTANCE;
                }
                String queryParameter2 = j2.getQueryParameter(uri, x.a.S_TARGET, DevicePublicKeyStringDef.DIRECT);
                if (kotlin.text.z.equals("detail", queryParameter2, true)) {
                    ClickWebPageHandler clickWebPageHandler = ClickWebPageHandler.INSTANCE;
                    BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C06001(this.$context, clickWebPageHandler.a(this.$link, ClickWebPageHandler.getProductPath3$default(clickWebPageHandler, kotlin.text.y.toLongOrNull(queryParameter), v2.DEEPLINK, null, 4, null), "id", x.a.S_TARGET), this.$needFinish, null), 3, null);
                }
                if (kotlin.text.z.equals(DevicePublicKeyStringDef.DIRECT, queryParameter2, true)) {
                    String queryParameter3 = j2.getQueryParameter(uri, "url", "");
                    if (queryParameter3 != null && queryParameter3.length() != 0) {
                        String queryParameter4 = j2.getQueryParameter(uri, "title", (String) null);
                        String queryParameter5 = j2.getQueryParameter(uri, "sub_method", (String) null);
                        WebData webData = new WebData();
                        webData.setUrl(queryParameter3);
                        webData.setMultipleTasks(1);
                        webData.setFullscreen(true);
                        webData.setTitle(queryParameter4);
                        webData.setGameName(queryParameter4);
                        webData.setGamePid(queryParameter);
                        if (kotlin.text.z.equals("minigame", queryParameter5, true)) {
                            webData.setInnerMiniGame(true);
                            Long longOrNull = kotlin.text.y.toLongOrNull(queryParameter);
                            webData.setProductId(longOrNull != null ? longOrNull.longValue() : 0L);
                        }
                        f.openWebPage(this.$context, "webview", webData);
                        return Unit.INSTANCE;
                    }
                    String queryParameter6 = j2.getQueryParameter(uri, "target_data", "");
                    Intrinsics.checkNotNull(queryParameter6);
                    if (queryParameter6.length() == 0) {
                        m0.a aVar = m0.Companion;
                        if (aVar.getInstance().getDeeplinkProducts().containsKey(queryParameter)) {
                            queryParameter6 = aVar.getInstance().getDeeplinkProducts().get(queryParameter);
                        }
                    }
                    Intrinsics.checkNotNull(queryParameter6);
                    if (queryParameter6.length() > 0) {
                        ProductDeeplink productDeeplink = (ProductDeeplink) new Gson().fromJson(m2.decode(queryParameter6), new TypeToken<ProductDeeplink>() { // from class: pro.xworld.app.utils.ClickWebPageHandler$checkRouteProductPage$1$type$1
                        }.getType());
                        productDeeplink.setLink(ClickWebPageHandler.INSTANCE.a(this.$link, productDeeplink.getLink(), "id", x.a.S_TARGET, "target_data"));
                        if (queryParameter.length() != 0) {
                            GlobalNetHelper.INSTANCE.reportUserOpenProduct(queryParameter, this.$source);
                        }
                        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new AnonymousClass2(this.$context, productDeeplink, queryParameter, this.$needFinish, null), 3, null);
                        return Unit.INSTANCE;
                    }
                    BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new AnonymousClass3(this.$needFinish, this.$context, this.$link, queryParameter, this.$source, null), 3, null);
                }
                return Unit.INSTANCE;
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, kotlin.coroutines.e<? super Unit> eVar) {
            return ((C16531) create(coroutineScope, eVar)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: pro.xworld.app.utils.ClickWebPageHandler$checkRouteWebPage$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @pb.d(c = "pro.xworld.app.utils.ClickWebPageHandler$checkRouteWebPage$1", f = "ClickWebPageHandler.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    public static final class C16541 extends SuspendLambda implements Function2<CoroutineScope, kotlin.coroutines.e<? super Unit>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ String $link;
        final /* synthetic */ boolean $needFinish;
        int label;

        /* JADX INFO: renamed from: pro.xworld.app.utils.ClickWebPageHandler$checkRouteWebPage$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
        @pb.d(c = "pro.xworld.app.utils.ClickWebPageHandler$checkRouteWebPage$1$1", f = "ClickWebPageHandler.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        public static final class C06041 extends SuspendLambda implements Function2<CoroutineScope, kotlin.coroutines.e<? super Unit>, Object> {
            final /* synthetic */ Context $context;
            final /* synthetic */ String $method;
            final /* synthetic */ boolean $needFinish;
            final /* synthetic */ WebData $webData;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C06041(Context context, String str, WebData webData, boolean z10, kotlin.coroutines.e<? super C06041> eVar) {
                super(2, eVar);
                this.$context = context;
                this.$method = str;
                this.$webData = webData;
                this.$needFinish = z10;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.e<Unit> create(Object obj, kotlin.coroutines.e<?> eVar) {
                return new C06041(this.$context, this.$method, this.$webData, this.$needFinish, eVar);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.l.throwOnFailure(obj);
                f.openWebPage(this.$context, this.$method, this.$webData);
                if (this.$needFinish) {
                    Context context = this.$context;
                    if (context instanceof Activity) {
                        ((Activity) context).finish();
                    }
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, kotlin.coroutines.e<? super Unit> eVar) {
                return ((C06041) create(coroutineScope, eVar)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C16541(Context context, String str, boolean z10, kotlin.coroutines.e<? super C16541> eVar) {
            super(2, eVar);
            this.$context = context;
            this.$link = str;
            this.$needFinish = z10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.e<Unit> create(Object obj, kotlin.coroutines.e<?> eVar) {
            return new C16541(this.$context, this.$link, this.$needFinish, eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String str;
            Long longOrNull;
            kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.l.throwOnFailure(obj);
            try {
            } catch (Exception e10) {
                e10.printStackTrace();
                if (this.$needFinish) {
                    Context context = this.$context;
                    if (context instanceof Activity) {
                        ((Activity) context).finish();
                    }
                }
            }
            if (this.$context != null && (str = this.$link) != null && str.length() != 0) {
                Uri uri = Uri.parse(this.$link);
                String queryParameter = j2.getQueryParameter(uri, "url", "");
                String queryParameter2 = j2.getQueryParameter(uri, "type", "webview");
                String queryParameter3 = j2.getQueryParameter(uri, "sub_method", "");
                int queryParameter4 = j2.getQueryParameter(uri, "flag_multiple_tasks", 0);
                int queryParameter5 = j2.getQueryParameter(uri, TJAdUnitConstants.String.ORIENTATION, -1);
                if (queryParameter5 == -1) {
                    queryParameter5 = j2.getQueryParameter(uri, "screen_orientation", 1);
                }
                int queryParameter6 = j2.getQueryParameter(uri, "fullscreen", -1);
                if (queryParameter6 == -1) {
                    queryParameter6 = j2.getQueryParameter(uri, "page_fullscreen", 1);
                }
                String queryParameter7 = j2.getQueryParameter(uri, "game_name", (String) null);
                if (queryParameter7 == null || queryParameter7.length() == 0) {
                    queryParameter7 = j2.getQueryParameter(uri, "title", (String) null);
                }
                String queryParameter8 = j2.getQueryParameter(uri, "id", (String) null);
                WebData webData = new WebData();
                Intrinsics.checkNotNull(queryParameter);
                webData.setUrl(queryParameter);
                webData.setMultipleTasks(queryParameter4);
                webData.setGameName(queryParameter7);
                webData.setGamePid(queryParameter8);
                webData.setFullscreen(queryParameter6 == 1);
                webData.setTitle(queryParameter7);
                if (kotlin.text.z.equals("minigame", queryParameter3, true)) {
                    webData.setInnerMiniGame(true);
                    webData.setProductId((queryParameter8 == null || (longOrNull = kotlin.text.y.toLongOrNull(queryParameter8)) == null) ? 0L : longOrNull.longValue());
                } else {
                    webData.setOrientation(queryParameter5);
                }
                BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C06041(this.$context, queryParameter2, webData, this.$needFinish, null), 3, null);
                return Unit.INSTANCE;
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, kotlin.coroutines.e<? super Unit> eVar) {
            return ((C16541) create(coroutineScope, eVar)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: pro.xworld.app.utils.ClickWebPageHandler$showMultipleTaskWebView$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @pb.d(c = "pro.xworld.app.utils.ClickWebPageHandler$showMultipleTaskWebView$1", f = "ClickWebPageHandler.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    public static final class C16551 extends SuspendLambda implements Function2<CoroutineScope, kotlin.coroutines.e<? super Unit>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ String $source;
        final /* synthetic */ String $url;
        int label;

        /* JADX INFO: renamed from: pro.xworld.app.utils.ClickWebPageHandler$showMultipleTaskWebView$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
        @pb.d(c = "pro.xworld.app.utils.ClickWebPageHandler$showMultipleTaskWebView$1$1", f = "ClickWebPageHandler.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        public static final class C06051 extends SuspendLambda implements Function2<CoroutineScope, kotlin.coroutines.e<? super Unit>, Object> {
            final /* synthetic */ Context $context;
            final /* synthetic */ WebData $webData;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C06051(Context context, WebData webData, kotlin.coroutines.e<? super C06051> eVar) {
                super(2, eVar);
                this.$context = context;
                this.$webData = webData;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.e<Unit> create(Object obj, kotlin.coroutines.e<?> eVar) {
                return new C06051(this.$context, this.$webData, eVar);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.l.throwOnFailure(obj);
                ClickWebPageHandler.INSTANCE.showWebView(this.$context, this.$webData);
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, kotlin.coroutines.e<? super Unit> eVar) {
                return ((C06051) create(coroutineScope, eVar)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C16551(String str, String str2, Context context, kotlin.coroutines.e<? super C16551> eVar) {
            super(2, eVar);
            this.$url = str;
            this.$source = str2;
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.e<Unit> create(Object obj, kotlin.coroutines.e<?> eVar) {
            return new C16551(this.$url, this.$source, this.$context, eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String str;
            Long longOrNull;
            kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.l.throwOnFailure(obj);
            try {
                str = this.$url;
            } catch (Exception e10) {
                e10.printStackTrace();
            }
            if (str != null && str.length() != 0) {
                Uri uri = Uri.parse(this.$url);
                String queryParameter = j2.getQueryParameter(uri, "sub_method", (String) null);
                String queryParameter2 = j2.getQueryParameter(uri, "game_name", (String) null);
                if (queryParameter2 == null || queryParameter2.length() == 0) {
                    queryParameter2 = j2.getQueryParameter(uri, "title", (String) null);
                }
                String queryParameter3 = j2.getQueryParameter(uri, "id", (String) null);
                if (queryParameter3 == null || queryParameter3.length() == 0) {
                    queryParameter3 = j2.getQueryParameter(uri, "product_id", (String) null);
                }
                WebData webData = new WebData();
                webData.setUrl(this.$url);
                webData.setMultipleTasks(j2.getQueryParameter(uri, "flag_multiple_tasks", 0));
                webData.setOrientation(j2.getQueryParameter(uri, "screen_orientation", 1));
                int queryParameter4 = j2.getQueryParameter(uri, "fullscreen", -1);
                if (queryParameter4 == -1) {
                    queryParameter4 = j2.getQueryParameter(uri, "page_fullscreen", 1);
                }
                webData.setFullscreen(queryParameter4 == 1);
                webData.setGameName(queryParameter2);
                webData.setGamePid(queryParameter3);
                webData.setTitle(queryParameter2);
                if (kotlin.text.z.equals("minigame", queryParameter, true)) {
                    webData.setInnerMiniGame(true);
                    webData.setProductId((queryParameter3 == null || (longOrNull = kotlin.text.y.toLongOrNull(queryParameter3)) == null) ? 0L : longOrNull.longValue());
                }
                if (webData.getMultipleTasks() == 1) {
                    if (!(queryParameter3 == null || queryParameter3.length() == 0)) {
                        GlobalNetHelper.INSTANCE.reportUserOpenProduct(queryParameter3, this.$source);
                    }
                }
                BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C06051(this.$context, webData, null), 3, null);
                return Unit.INSTANCE;
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, kotlin.coroutines.e<? super Unit> eVar) {
            return ((C16551) create(coroutineScope, eVar)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static /* synthetic */ String getAgentPath$default(ClickWebPageHandler clickWebPageHandler, String str, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = null;
        }
        return clickWebPageHandler.getAgentPath(str, str2);
    }

    public static /* synthetic */ String getCampaignPath$default(ClickWebPageHandler clickWebPageHandler, Long l10, Long l11, String str, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str = "tab_xworld";
        }
        return clickWebPageHandler.getCampaignPath(l10, l11, str);
    }

    public static /* synthetic */ String getCampaignPath11$default(ClickWebPageHandler clickWebPageHandler, Long l10, Long l11, String str, String str2, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str = "tab_xworld";
        }
        return clickWebPageHandler.getCampaignPath11(l10, l11, str, str2);
    }

    public static /* synthetic */ String getPetPath$default(ClickWebPageHandler clickWebPageHandler, Long l10, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return clickWebPageHandler.getPetPath(l10, z10);
    }

    public static /* synthetic */ String getProductPath2$default(ClickWebPageHandler clickWebPageHandler, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        if ((i10 & 2) != 0) {
            str2 = "rcmd_strategy_recently_v2";
        }
        if ((i10 & 4) != 0) {
            str3 = null;
        }
        return clickWebPageHandler.getProductPath2(str, str2, str3);
    }

    public static /* synthetic */ String getProductPath3$default(ClickWebPageHandler clickWebPageHandler, Long l10, String str, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = "recentPlay";
        }
        if ((i10 & 4) != 0) {
            str2 = null;
        }
        return clickWebPageHandler.getProductPath3(l10, str, str2);
    }

    public static /* synthetic */ String getProductPath31$default(ClickWebPageHandler clickWebPageHandler, Long l10, String str, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = "recentPlay";
        }
        return clickWebPageHandler.getProductPath31(l10, str, str2);
    }

    public static /* synthetic */ String getRangePath$default(ClickWebPageHandler clickWebPageHandler, String str, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = null;
        }
        return clickWebPageHandler.getRangePath(str, str2);
    }

    public static /* synthetic */ Intent getTransparentWebIntent$default(ClickWebPageHandler clickWebPageHandler, Context context, String str, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = true;
        }
        return clickWebPageHandler.getTransparentWebIntent(context, str, z10);
    }

    public static /* synthetic */ String getWalletExchangePath$default(ClickWebPageHandler clickWebPageHandler, String str, String str2, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = true;
        }
        return clickWebPageHandler.getWalletExchangePath(str, str2, z10);
    }

    public static /* synthetic */ String getWalletOperatePath$default(ClickWebPageHandler clickWebPageHandler, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str3 = null;
        }
        return clickWebPageHandler.getWalletOperatePath(str, str2, str3);
    }

    public static /* synthetic */ Intent getWebIntent$default(ClickWebPageHandler clickWebPageHandler, Context context, String str, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = true;
        }
        return clickWebPageHandler.getWebIntent(context, str, z10);
    }

    @NotNull
    public static final String getWebUrl(String str) {
        if (str == null || str.length() == 0) {
            return "";
        }
        if (kotlin.text.z.startsWith$default(str, xd.n.SCHEME, false, 2, null) || kotlin.text.z.startsWith$default(str, "https://", false, 2, null)) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(m0.Companion.getInstance().getH5Url());
        if (!kotlin.text.z.startsWith$default(str, "/", false, 2, null)) {
            str = '/' + str;
        }
        sb2.append(str);
        return sb2.toString();
    }

    public static /* synthetic */ void showTransparentWebView$default(ClickWebPageHandler clickWebPageHandler, Context context, String str, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = true;
        }
        clickWebPageHandler.showTransparentWebView(context, str, z10);
    }

    public static /* synthetic */ void showWebView$default(ClickWebPageHandler clickWebPageHandler, Context context, String str, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = true;
        }
        clickWebPageHandler.showWebView(context, str, z10);
    }

    public final String a(String str, String str2, String... strArr) {
        if (str == null || str.length() == 0 || str2 == null) {
            return "";
        }
        if (kotlin.text.e0.indexOf$default((CharSequence) str, '?', 0, false, 6, (Object) null) != -1) {
            HashMap<String, Object> urlParameter = f.getUrlParameter(str, false);
            if (!(strArr.length == 0)) {
                for (String str3 : strArr) {
                    urlParameter.remove(str3);
                }
            }
            Intrinsics.checkNotNull(urlParameter);
            if (!urlParameter.isEmpty()) {
                String strAddUrlParam = f.addUrlParam(str2, urlParameter);
                Intrinsics.checkNotNullExpressionValue(strAddUrlParam, "addUrlParam(...)");
                return strAddUrlParam;
            }
        }
        return str2;
    }

    public final boolean b(Context context, ProductDeeplink productDeeplink, String str) {
        Long longOrNull;
        if (context == null || productDeeplink == null) {
            return false;
        }
        String link = productDeeplink.getLink();
        if (link != null && kotlin.text.z.startsWith$default(link, "/", false, 2, null)) {
            showWebView(context, link, true);
            return true;
        }
        if (kotlin.text.z.equals(v2.DEEPLINK, productDeeplink.getType(), true)) {
            return f.openRoutePage(context, link);
        }
        if (!kotlin.text.z.equals("web", productDeeplink.getType(), true)) {
            if (!kotlin.text.z.equals(TapjoyConstants.TJC_APP_PLACEMENT, productDeeplink.getType(), true)) {
                return false;
            }
            String packageName = productDeeplink.getPackageName();
            if (pro.xworld.usagewindow.b0.isPackageInstalled(context, packageName)) {
                pro.xworld.usagewindow.b0.launchPackage(context, packageName);
                return true;
            }
            showWebView(context, link, false);
            return true;
        }
        WebData webData = new WebData();
        if (link == null) {
            link = "";
        }
        webData.setUrl(link);
        webData.setFullscreen(true);
        webData.setMultipleTasks(1);
        webData.setGameName(productDeeplink.getGameName());
        webData.setGamePid(str);
        webData.setTitle(productDeeplink.getGameName());
        if (kotlin.text.z.equals("minigame", productDeeplink.getSubMethod(), true)) {
            webData.setInnerMiniGame(true);
            webData.setProductId((str == null || (longOrNull = kotlin.text.y.toLongOrNull(str)) == null) ? 0L : longOrNull.longValue());
        } else {
            webData.setOrientation(4);
        }
        return f.openWebPage(context, productDeeplink.getMethod(), webData);
    }

    @NotNull
    public final Job checkRouteCollectionPage(Context context, String str, boolean z10) {
        return BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getDefault()), null, null, new AnonymousClass1(context, str, z10, null), 3, null);
    }

    @NotNull
    public final Job checkRouteProductPage(Context context, String str, @NotNull String source, boolean z10) {
        Intrinsics.checkNotNullParameter(source, "source");
        return BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getDefault()), null, null, new C16531(context, str, source, z10, null), 3, null);
    }

    @NotNull
    public final Job checkRouteWebPage(Context context, String str, boolean z10) {
        return BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getDefault()), null, null, new C16541(context, str, z10, null), 3, null);
    }

    @NotNull
    public final String getActivitySpritePath(@NotNull String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        return "activity/sprite?from=" + from;
    }

    @NotNull
    public final String getAgentDetailPath(@NotNull String from, int i10) {
        Intrinsics.checkNotNullParameter(from, "from");
        return "agents/" + i10 + "?from=" + from;
    }

    @NotNull
    public final String getAgentPath(@NotNull String from, String str) {
        Intrinsics.checkNotNullParameter(from, "from");
        if (str == null || str.length() == 0) {
            return "agents?from=" + from;
        }
        return "agents?from=" + from + "&tab=" + str;
    }

    @NotNull
    public final String getCampaignPath(Long l10, Long l11, @NotNull String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        return "task/welfare?productId=" + l10 + "&campId=" + l11 + "&dailyTask=0&from=" + from;
    }

    @NotNull
    public final String getCampaignPath11(Long l10, Long l11, @NotNull String from, @NotNull String extra) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(extra, "extra");
        return "task/welfare?productId=" + l10 + "&campId=" + l11 + "&dailyTask=0&from=" + from + extra;
    }

    @NotNull
    public final String getNftOutPath(@NotNull NFTToken nftToken) {
        Intrinsics.checkNotNullParameter(nftToken, "nftToken");
        return "wallet/operatorDialog?operate=nft&nftInfo=" + m2.encodeByBase64(new Gson().toJson(nftToken));
    }

    @NotNull
    public final String getPetGuidePath(@NotNull String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        return "petV2/guide?from=" + from;
    }

    @NotNull
    public final String getPetPath(Long l10, boolean z10) {
        if (z10) {
            return "appDialog?type=pet&upgrade=true&petId=" + l10;
        }
        return "appDialog?type=pet&petId=" + l10;
    }

    @NotNull
    public final String getPolicyPath() {
        return g0.giveFlavorUrl() + "/policy.html";
    }

    @NotNull
    public final String getProductDeeplinkPath(String str) {
        return "task/detailsV2?from=deeplink&taskId=" + str;
    }

    @NotNull
    public final String getProductPath(Long l10) {
        return "/task/recharge?gameId=" + l10 + "&mchId=VG" + l10;
    }

    @NotNull
    public final String getProductPath2() {
        return getProductPath2$default(this, null, null, null, 7, null);
    }

    @NotNull
    public final String getProductPath3(Long l10, @NotNull String from, String str) {
        Intrinsics.checkNotNullParameter(from, "from");
        if (str == null || str.length() == 0) {
            return n0.INSTANCE.getProductPath() + "?from=" + from + "&productId=" + l10;
        }
        return n0.INSTANCE.getProductPath() + "?from=" + from + "&productId=" + l10 + "&gameName=" + str;
    }

    @NotNull
    public final String getProductPath31(Long l10, @NotNull String from, @NotNull String extra) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(extra, "extra");
        return n0.INSTANCE.getProductPath() + "?from=" + from + "&productId=" + l10 + extra;
    }

    @NotNull
    public final String getProductRankPath(Long l10) {
        return "/task/rank/detail?id=" + l10;
    }

    @NotNull
    public final String getRangePath(String str, String str2) {
        if (str2 == null) {
            return "profile?tab=earn&range=" + str;
        }
        return "profile/" + str2 + "?tab=earn&range=" + str;
    }

    @NotNull
    public final String getRewardPath(String str) {
        return "appDialog?type=reward&rewardData=" + str;
    }

    public final Intent getTransparentWebIntent(Context context, String str) {
        return getTransparentWebIntent$default(this, context, str, false, 4, null);
    }

    @NotNull
    public final String getWalletExchangePath(String str, @NotNull String title, boolean z10) {
        Intrinsics.checkNotNullParameter(title, "title");
        return "wallet/exchange?walletInfo=" + m2.encodeByBase64(str) + "&title=" + title + "&fullscreen=" + z10;
    }

    @NotNull
    public final String getWalletOperatePath(String str, String str2, String str3) {
        if (str3 == null || str3.length() == 0) {
            return "wallet/operatorDialog?operate=" + str + "&walletInfo=" + m2.encodeByBase64(str2);
        }
        return "wallet/operatorDialog?operate=" + str + "&tokenType=" + str3 + "&walletInfo=" + m2.encodeByBase64(str2);
    }

    public final Intent getWebIntent(Context context, String str) {
        return getWebIntent$default(this, context, str, false, 4, null);
    }

    @NotNull
    public final String getWithdrawPath(Double d10) {
        return "user/withdraw?amount=" + d10;
    }

    @NotNull
    public final Job showMultipleTaskWebView(Context context, String str, @NotNull String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        return BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getDefault()), null, null, new C16551(str, source, context, null), 3, null);
    }

    public final void showTransparentWebView(Context context, String str) {
        showTransparentWebView$default(this, context, str, false, 4, null);
    }

    public final void showWebView(Context context, String str) {
        showWebView$default(this, context, str, false, 4, null);
    }

    public static /* synthetic */ void showWebView$default(ClickWebPageHandler clickWebPageHandler, Context context, String str, int i10, int i11, boolean z10, String str2, String str3, int i12, Object obj) {
        String str4;
        ClickWebPageHandler clickWebPageHandler2;
        Context context2;
        String str5;
        int i13;
        int i14;
        if ((i12 & 16) != 0) {
            z10 = true;
        }
        boolean z11 = z10;
        String str6 = (i12 & 32) != 0 ? null : str2;
        if ((i12 & 64) != 0) {
            str4 = null;
            context2 = context;
            str5 = str;
            i13 = i10;
            i14 = i11;
            clickWebPageHandler2 = clickWebPageHandler;
        } else {
            str4 = str3;
            clickWebPageHandler2 = clickWebPageHandler;
            context2 = context;
            str5 = str;
            i13 = i10;
            i14 = i11;
        }
        clickWebPageHandler2.showWebView(context2, str5, i13, i14, z11, str6, str4);
    }

    @NotNull
    public final String getProductPath2(String str) {
        return getProductPath2$default(this, str, null, null, 6, null);
    }

    public final Intent getTransparentWebIntent(Context context, String str, boolean z10) {
        Intent intentCreateIntent = TransparentWebViewActivity.createIntent(context, str, true, true);
        if (intentCreateIntent == null) {
            return null;
        }
        intentCreateIntent.putExtra("show_progressbar", false);
        intentCreateIntent.putExtra("pin_close", false);
        intentCreateIntent.putExtra("statusbar_light", true);
        intentCreateIntent.putExtra("transparent", true);
        if (z10) {
            intentCreateIntent.putExtra(TransparentWebViewActivity.EXTRA_NOT_BACK, true);
        }
        return intentCreateIntent;
    }

    public final Intent getWebIntent(Context context, String str, boolean z10) {
        Intent intentCreateIntent = WebViewActivity.INSTANCE.createIntent(context, str, true, z10);
        if (intentCreateIntent == null) {
            return null;
        }
        if (!z10) {
            intentCreateIntent.putExtra("fullscreen", false);
            intentCreateIntent.putExtra("show_titlebar", true);
            intentCreateIntent.putExtra("title", "");
        }
        intentCreateIntent.putExtra("show_progressbar", true);
        intentCreateIntent.putExtra("pin_close", false);
        intentCreateIntent.putExtra("statusbar_light", true);
        return intentCreateIntent;
    }

    public final void showTransparentWebView(Context context, String str, boolean z10) {
        if (z10) {
            str = getWebUrl(str);
        }
        Intent transparentWebIntent$default = getTransparentWebIntent$default(this, context, str, false, 4, null);
        if (transparentWebIntent$default == null || context == null) {
            return;
        }
        context.startActivity(transparentWebIntent$default);
    }

    public final void showWebView(Context context, String str, boolean z10) {
        if (z10) {
            str = getWebUrl(str);
        }
        Intent webIntent$default = getWebIntent$default(this, context, str, false, 4, null);
        if (webIntent$default == null || context == null) {
            return;
        }
        context.startActivity(webIntent$default);
    }

    @NotNull
    public final String getProductPath2(String str, String str2) {
        return getProductPath2$default(this, str, str2, null, 4, null);
    }

    @NotNull
    public final String getProductPath2(String str, String str2, String str3) {
        String str4;
        if (str != null && str.length() != 0) {
            str4 = "/task/strategyV2?strategy=" + str2 + "&title=" + str;
        } else {
            str4 = "/task/strategyV2?strategy=" + str2;
        }
        if (str3 == null || str3.length() == 0) {
            return str4;
        }
        return str4 + "&tab=" + str3;
    }

    public final void showWebView(Context context, @NotNull WebData webData) {
        Intrinsics.checkNotNullParameter(webData, "webData");
        webData.setTrusted(true);
        webData.setStatusbarLight(true);
        Intent intentCreateIntent = WebViewActivity.INSTANCE.createIntent(context, webData);
        if (intentCreateIntent == null || context == null) {
            return;
        }
        context.startActivity(intentCreateIntent);
    }

    public final void showWebView(Context context, String str, int i10, int i11, boolean z10, String str2, String str3) {
        Intent intentCreateIntent = WebViewActivity.INSTANCE.createIntent(context, str, true, z10, i10, i11, str2, str3);
        if (intentCreateIntent == null) {
            return;
        }
        intentCreateIntent.putExtra("show_progressbar", true);
        intentCreateIntent.putExtra("pin_close", false);
        intentCreateIntent.putExtra("statusbar_light", true);
        if (context != null) {
            context.startActivity(intentCreateIntent);
        }
    }
}
