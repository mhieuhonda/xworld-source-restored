package pro.xworld.app.notify;

import android.os.Build;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.appsflyer.AppsFlyerLib;
import com.facebook.AccessToken;
import com.facebook.appevents.AppEventsConstants;
import com.facebook.internal.NativeProtocol;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.sensorsdata.analytics.android.sdk.SensorsDataAPI;
import java.nio.charset.Charset;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlin.text.Charsets;
import kotlin.text.e0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import net.zetetic.database.DatabaseUtils;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;
import pro.xworld.app.WorldApplication;
import pro.xworld.app.utils.m0;
import pro.xworld.app.utils.m2;
import pro.xworld.app.utils.v2;

/* JADX INFO: loaded from: classes7.dex */
public final class SAUtils {

    @NotNull
    public static final SAUtils INSTANCE = new SAUtils();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final CoroutineExceptionHandler f38184a = new a(CoroutineExceptionHandler.INSTANCE);

    public static final class a extends kotlin.coroutines.a implements CoroutineExceptionHandler {
        public a(CoroutineExceptionHandler.Companion key) {
            super(key);
        }

        @Override // kotlinx.coroutines.CoroutineExceptionHandler
        public void handleException(CoroutineContext coroutineContext, Throwable th2) {
        }
    }

    /* JADX INFO: renamed from: pro.xworld.app.notify.SAUtils$reportCPLClick$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @pb.d(c = "pro.xworld.app.notify.SAUtils$reportCPLClick$1", f = "SAUtils.kt", i = {}, l = {389}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, kotlin.coroutines.e<? super Unit>, Object> {
        final /* synthetic */ String $content;
        final /* synthetic */ String $page;
        final /* synthetic */ Long $productId;
        final /* synthetic */ String $strategy;
        int label;

        /* JADX INFO: renamed from: pro.xworld.app.notify.SAUtils$reportCPLClick$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
        @pb.d(c = "pro.xworld.app.notify.SAUtils$reportCPLClick$1$1", f = "SAUtils.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        public static final class C05481 extends SuspendLambda implements Function2<CoroutineScope, kotlin.coroutines.e<? super Unit>, Object> {
            final /* synthetic */ String $content;
            final /* synthetic */ String $page;
            final /* synthetic */ Long $productId;
            final /* synthetic */ String $strategy;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C05481(String str, String str2, Long l10, String str3, kotlin.coroutines.e<? super C05481> eVar) {
                super(2, eVar);
                this.$page = str;
                this.$strategy = str2;
                this.$productId = l10;
                this.$content = str3;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.e<Unit> create(Object obj, kotlin.coroutines.e<?> eVar) {
                return new C05481(this.$page, this.$strategy, this.$productId, this.$content, eVar);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l.throwOnFailure(obj);
                try {
                    JSONObject jSONObject = new JSONObject();
                    SAUtils.INSTANCE.a(jSONObject);
                    jSONObject.put("page", this.$page);
                    jSONObject.put("module", NoticMsg.NOTIC_DIRECTION_TASK);
                    jSONObject.put("sub_module", this.$strategy);
                    Long l10 = this.$productId;
                    jSONObject.put("product_id", l10 != null ? l10.longValue() : 0L);
                    String str = this.$content;
                    if (str != null) {
                        jSONObject.put(FirebaseAnalytics.Param.CONTENT, str);
                    }
                    SensorsDataAPI.sharedInstance().track("item_click", jSONObject);
                } catch (JSONException e10) {
                    e10.printStackTrace();
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, kotlin.coroutines.e<? super Unit> eVar) {
                return ((C05481) create(coroutineScope, eVar)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, String str2, Long l10, String str3, kotlin.coroutines.e<? super AnonymousClass1> eVar) {
            super(2, eVar);
            this.$page = str;
            this.$strategy = str2;
            this.$productId = l10;
            this.$content = str3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.e<Unit> create(Object obj, kotlin.coroutines.e<?> eVar) {
            return new AnonymousClass1(this.$page, this.$strategy, this.$productId, this.$content, eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                l.throwOnFailure(obj);
                CoroutineDispatcher coroutineDispatcher = Dispatchers.getDefault();
                C05481 c05481 = new C05481(this.$page, this.$strategy, this.$productId, this.$content, null);
                this.label = 1;
                if (BuildersKt.withContext(coroutineDispatcher, c05481, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, kotlin.coroutines.e<? super Unit> eVar) {
            return ((AnonymousClass1) create(coroutineScope, eVar)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: pro.xworld.app.notify.SAUtils$reportClick$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @pb.d(c = "pro.xworld.app.notify.SAUtils$reportClick$1", f = "SAUtils.kt", i = {}, l = {ConstraintLayout.b.a.LAYOUT_CONSTRAINT_BASELINE_TO_BOTTOM_OF}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    public static final class C15381 extends SuspendLambda implements Function2<CoroutineScope, kotlin.coroutines.e<? super Unit>, Object> {
        final /* synthetic */ String $itemId;
        final /* synthetic */ String $module;
        final /* synthetic */ String $page;
        int label;

        /* JADX INFO: renamed from: pro.xworld.app.notify.SAUtils$reportClick$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
        @pb.d(c = "pro.xworld.app.notify.SAUtils$reportClick$1$1", f = "SAUtils.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        public static final class C05491 extends SuspendLambda implements Function2<CoroutineScope, kotlin.coroutines.e<? super Unit>, Object> {
            final /* synthetic */ String $itemId;
            final /* synthetic */ String $module;
            final /* synthetic */ String $page;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C05491(String str, String str2, String str3, kotlin.coroutines.e<? super C05491> eVar) {
                super(2, eVar);
                this.$page = str;
                this.$module = str2;
                this.$itemId = str3;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.e<Unit> create(Object obj, kotlin.coroutines.e<?> eVar) {
                return new C05491(this.$page, this.$module, this.$itemId, eVar);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l.throwOnFailure(obj);
                try {
                    JSONObject jSONObject = new JSONObject();
                    SAUtils.INSTANCE.a(jSONObject);
                    jSONObject.put("page", this.$page);
                    jSONObject.put("module", this.$module);
                    jSONObject.put(FirebaseAnalytics.Param.ITEM_ID, this.$itemId);
                    SensorsDataAPI.sharedInstance().track("item_click", jSONObject);
                } catch (JSONException e10) {
                    e10.printStackTrace();
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, kotlin.coroutines.e<? super Unit> eVar) {
                return ((C05491) create(coroutineScope, eVar)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C15381(String str, String str2, String str3, kotlin.coroutines.e<? super C15381> eVar) {
            super(2, eVar);
            this.$page = str;
            this.$module = str2;
            this.$itemId = str3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.e<Unit> create(Object obj, kotlin.coroutines.e<?> eVar) {
            return new C15381(this.$page, this.$module, this.$itemId, eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                l.throwOnFailure(obj);
                CoroutineDispatcher coroutineDispatcher = Dispatchers.getDefault();
                C05491 c05491 = new C05491(this.$page, this.$module, this.$itemId, null);
                this.label = 1;
                if (BuildersKt.withContext(coroutineDispatcher, c05491, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, kotlin.coroutines.e<? super Unit> eVar) {
            return ((C15381) create(coroutineScope, eVar)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: pro.xworld.app.notify.SAUtils$reportLoginClick$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @pb.d(c = "pro.xworld.app.notify.SAUtils$reportLoginClick$1", f = "SAUtils.kt", i = {}, l = {411}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    public static final class C15391 extends SuspendLambda implements Function2<CoroutineScope, kotlin.coroutines.e<? super Unit>, Object> {
        final /* synthetic */ String $itemId;
        final /* synthetic */ String $page;
        int label;

        /* JADX INFO: renamed from: pro.xworld.app.notify.SAUtils$reportLoginClick$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
        @pb.d(c = "pro.xworld.app.notify.SAUtils$reportLoginClick$1$1", f = "SAUtils.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        public static final class C05501 extends SuspendLambda implements Function2<CoroutineScope, kotlin.coroutines.e<? super Unit>, Object> {
            final /* synthetic */ String $itemId;
            final /* synthetic */ String $page;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C05501(String str, String str2, kotlin.coroutines.e<? super C05501> eVar) {
                super(2, eVar);
                this.$itemId = str;
                this.$page = str2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.e<Unit> create(Object obj, kotlin.coroutines.e<?> eVar) {
                return new C05501(this.$itemId, this.$page, eVar);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l.throwOnFailure(obj);
                try {
                    String twitterInstall = e0.contains$default((CharSequence) this.$itemId, (CharSequence) "twitter", false, 2, (Object) null) ? m2.getTwitterInstall() : e0.contains$default((CharSequence) this.$itemId, (CharSequence) "telegram", false, 2, (Object) null) ? m2.getTelegramInstall() : e0.contains$default((CharSequence) this.$itemId, (CharSequence) AccessToken.DEFAULT_GRAPH_DOMAIN, false, 2, (Object) null) ? m2.getFacebookInstall() : "";
                    JSONObject jSONObject = new JSONObject();
                    SAUtils.INSTANCE.a(jSONObject);
                    jSONObject.put("page", this.$page);
                    jSONObject.put("module", twitterInstall);
                    jSONObject.put(FirebaseAnalytics.Param.ITEM_ID, this.$itemId);
                    SensorsDataAPI.sharedInstance().track("item_click", jSONObject);
                } catch (JSONException e10) {
                    e10.printStackTrace();
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, kotlin.coroutines.e<? super Unit> eVar) {
                return ((C05501) create(coroutineScope, eVar)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C15391(String str, String str2, kotlin.coroutines.e<? super C15391> eVar) {
            super(2, eVar);
            this.$itemId = str;
            this.$page = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.e<Unit> create(Object obj, kotlin.coroutines.e<?> eVar) {
            return new C15391(this.$itemId, this.$page, eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                l.throwOnFailure(obj);
                CoroutineDispatcher coroutineDispatcher = Dispatchers.getDefault();
                C05501 c05501 = new C05501(this.$itemId, this.$page, null);
                this.label = 1;
                if (BuildersKt.withContext(coroutineDispatcher, c05501, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, kotlin.coroutines.e<? super Unit> eVar) {
            return ((C15391) create(coroutineScope, eVar)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: pro.xworld.app.notify.SAUtils$reportOfferEvent$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @pb.d(c = "pro.xworld.app.notify.SAUtils$reportOfferEvent$1", f = "SAUtils.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    public static final class C15401 extends SuspendLambda implements Function2<CoroutineScope, kotlin.coroutines.e<? super Unit>, Object> {
        final /* synthetic */ double $coin;
        final /* synthetic */ String $content;
        final /* synthetic */ String $event;
        final /* synthetic */ String $itemId;
        final /* synthetic */ String $mainTaskId;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: pro.xworld.app.notify.SAUtils$reportOfferEvent$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
        @pb.d(c = "pro.xworld.app.notify.SAUtils$reportOfferEvent$1$1", f = "SAUtils.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        public static final class C05511 extends SuspendLambda implements Function2<CoroutineScope, kotlin.coroutines.e<? super Unit>, Object> {
            final /* synthetic */ double $coin;
            final /* synthetic */ String $content;
            final /* synthetic */ String $event;
            final /* synthetic */ String $itemId;
            final /* synthetic */ String $mainTaskId;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C05511(String str, String str2, String str3, double d10, String str4, kotlin.coroutines.e<? super C05511> eVar) {
                super(2, eVar);
                this.$itemId = str;
                this.$content = str2;
                this.$mainTaskId = str3;
                this.$coin = d10;
                this.$event = str4;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.e<Unit> create(Object obj, kotlin.coroutines.e<?> eVar) {
                return new C05511(this.$itemId, this.$content, this.$mainTaskId, this.$coin, this.$event, eVar);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l.throwOnFailure(obj);
                try {
                    JSONObject jSONObject = new JSONObject();
                    SAUtils.INSTANCE.a(jSONObject);
                    jSONObject.put("page", "appHome");
                    jSONObject.put("module", "appTab");
                    jSONObject.put("sub_module", "rcmd_strategy_recommend");
                    jSONObject.put(FirebaseAnalytics.Param.ITEM_ID, this.$itemId);
                    String str = this.$content;
                    if (str == null) {
                        str = "";
                    }
                    jSONObject.put(FirebaseAnalytics.Param.CONTENT, str);
                    String str2 = this.$mainTaskId;
                    if (str2 == null) {
                        str2 = AppEventsConstants.EVENT_PARAM_VALUE_NO;
                    }
                    jSONObject.put("main_task_id", str2);
                    jSONObject.put("coin", this.$coin);
                    SensorsDataAPI.sharedInstance().track(this.$event, jSONObject);
                } catch (JSONException e10) {
                    e10.printStackTrace();
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, kotlin.coroutines.e<? super Unit> eVar) {
                return ((C05511) create(coroutineScope, eVar)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C15401(String str, String str2, String str3, double d10, String str4, kotlin.coroutines.e<? super C15401> eVar) {
            super(2, eVar);
            this.$itemId = str;
            this.$content = str2;
            this.$mainTaskId = str3;
            this.$coin = d10;
            this.$event = str4;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.e<Unit> create(Object obj, kotlin.coroutines.e<?> eVar) {
            C15401 c15401 = new C15401(this.$itemId, this.$content, this.$mainTaskId, this.$coin, this.$event, eVar);
            c15401.L$0 = obj;
            return c15401;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l.throwOnFailure(obj);
            BuildersKt__Builders_commonKt.async$default(coroutineScope, Dispatchers.getDefault(), null, new C05511(this.$itemId, this.$content, this.$mainTaskId, this.$coin, this.$event, null), 2, null).start();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, kotlin.coroutines.e<? super Unit> eVar) {
            return ((C15401) create(coroutineScope, eVar)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: pro.xworld.app.notify.SAUtils$reportOfferLink$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @pb.d(c = "pro.xworld.app.notify.SAUtils$reportOfferLink$1", f = "SAUtils.kt", i = {}, l = {DatabaseUtils.STATEMENT_OTHER}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    public static final class C15411 extends SuspendLambda implements Function2<CoroutineScope, kotlin.coroutines.e<? super Unit>, Object> {
        final /* synthetic */ String $event;
        final /* synthetic */ String $itemId;
        final /* synthetic */ String $link;
        final /* synthetic */ Long $offerId;
        int label;

        /* JADX INFO: renamed from: pro.xworld.app.notify.SAUtils$reportOfferLink$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
        @pb.d(c = "pro.xworld.app.notify.SAUtils$reportOfferLink$1$1", f = "SAUtils.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        public static final class C05521 extends SuspendLambda implements Function2<CoroutineScope, kotlin.coroutines.e<? super Unit>, Object> {
            final /* synthetic */ String $event;
            final /* synthetic */ String $itemId;
            final /* synthetic */ String $link;
            final /* synthetic */ Long $offerId;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C05521(String str, String str2, Long l10, String str3, kotlin.coroutines.e<? super C05521> eVar) {
                super(2, eVar);
                this.$link = str;
                this.$itemId = str2;
                this.$offerId = l10;
                this.$event = str3;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.e<Unit> create(Object obj, kotlin.coroutines.e<?> eVar) {
                return new C05521(this.$link, this.$itemId, this.$offerId, this.$event, eVar);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                String str;
                kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l.throwOnFailure(obj);
                try {
                    String str2 = this.$link;
                    if (str2 == null || str2.length() == 0) {
                        str = "";
                    } else {
                        String str3 = this.$link;
                        Charset charset = Charsets.UTF_8;
                        byte[] bytes = str3.getBytes(charset);
                        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                        str = bytes.length > 1024 ? new String(bytes, 0, 1023, charset) : this.$link;
                    }
                    JSONObject jSONObject = new JSONObject();
                    SAUtils.INSTANCE.a(jSONObject);
                    jSONObject.put("page", "game_detail");
                    jSONObject.put("module", "cpl_task");
                    jSONObject.put(FirebaseAnalytics.Param.ITEM_ID, this.$itemId);
                    jSONObject.put("ref", str);
                    Long l10 = this.$offerId;
                    jSONObject.put("main_task_id", l10 != null ? l10.longValue() : 0L);
                    SensorsDataAPI.sharedInstance().track(this.$event, jSONObject);
                } catch (JSONException e10) {
                    e10.printStackTrace();
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, kotlin.coroutines.e<? super Unit> eVar) {
                return ((C05521) create(coroutineScope, eVar)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C15411(String str, String str2, Long l10, String str3, kotlin.coroutines.e<? super C15411> eVar) {
            super(2, eVar);
            this.$link = str;
            this.$itemId = str2;
            this.$offerId = l10;
            this.$event = str3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.e<Unit> create(Object obj, kotlin.coroutines.e<?> eVar) {
            return new C15411(this.$link, this.$itemId, this.$offerId, this.$event, eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                l.throwOnFailure(obj);
                CoroutineDispatcher coroutineDispatcher = Dispatchers.getDefault();
                C05521 c05521 = new C05521(this.$link, this.$itemId, this.$offerId, this.$event, null);
                this.label = 1;
                if (BuildersKt.withContext(coroutineDispatcher, c05521, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, kotlin.coroutines.e<? super Unit> eVar) {
            return ((C15411) create(coroutineScope, eVar)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: pro.xworld.app.notify.SAUtils$reportPageResult$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @pb.d(c = "pro.xworld.app.notify.SAUtils$reportPageResult$1", f = "SAUtils.kt", i = {}, l = {173}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    public static final class C15421 extends SuspendLambda implements Function2<CoroutineScope, kotlin.coroutines.e<? super Unit>, Object> {
        final /* synthetic */ String $event;
        final /* synthetic */ String $itemId;
        final /* synthetic */ String $page;
        final /* synthetic */ String $ref;
        int label;

        /* JADX INFO: renamed from: pro.xworld.app.notify.SAUtils$reportPageResult$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
        @pb.d(c = "pro.xworld.app.notify.SAUtils$reportPageResult$1$1", f = "SAUtils.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        public static final class C05531 extends SuspendLambda implements Function2<CoroutineScope, kotlin.coroutines.e<? super Unit>, Object> {
            final /* synthetic */ String $event;
            final /* synthetic */ String $itemId;
            final /* synthetic */ String $page;
            final /* synthetic */ String $ref;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C05531(String str, String str2, String str3, String str4, kotlin.coroutines.e<? super C05531> eVar) {
                super(2, eVar);
                this.$ref = str;
                this.$itemId = str2;
                this.$page = str3;
                this.$event = str4;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.e<Unit> create(Object obj, kotlin.coroutines.e<?> eVar) {
                return new C05531(this.$ref, this.$itemId, this.$page, this.$event, eVar);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                String str;
                kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l.throwOnFailure(obj);
                try {
                    String str2 = this.$ref;
                    if (str2 == null || str2.length() == 0) {
                        str = "";
                    } else {
                        String str3 = this.$ref;
                        Charset charset = Charsets.UTF_8;
                        byte[] bytes = str3.getBytes(charset);
                        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                        str = bytes.length > 1024 ? new String(bytes, 0, 1023, charset) : this.$ref;
                    }
                    m0.a aVar = m0.Companion;
                    long jCurrentTimeMillis = 0;
                    if (aVar.getInstance().getStartTime() > 0) {
                        jCurrentTimeMillis = System.currentTimeMillis() - aVar.getInstance().getStartTime();
                    }
                    JSONObject jSONObject = new JSONObject();
                    SAUtils.INSTANCE.a(jSONObject);
                    if (str.length() > 0) {
                        jSONObject.put("ref", str);
                    }
                    String str4 = this.$itemId;
                    if (str4 != null && str4.length() != 0) {
                        jSONObject.put(FirebaseAnalytics.Param.ITEM_ID, this.$itemId);
                    }
                    jSONObject.put("page", this.$page);
                    jSONObject.put("used_ms", jCurrentTimeMillis);
                    SensorsDataAPI.sharedInstance().track(this.$event, jSONObject);
                    SensorsDataAPI.sharedInstance().flush();
                } catch (JSONException e10) {
                    e10.printStackTrace();
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, kotlin.coroutines.e<? super Unit> eVar) {
                return ((C05531) create(coroutineScope, eVar)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C15421(String str, String str2, String str3, String str4, kotlin.coroutines.e<? super C15421> eVar) {
            super(2, eVar);
            this.$ref = str;
            this.$itemId = str2;
            this.$page = str3;
            this.$event = str4;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.e<Unit> create(Object obj, kotlin.coroutines.e<?> eVar) {
            return new C15421(this.$ref, this.$itemId, this.$page, this.$event, eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                l.throwOnFailure(obj);
                CoroutineDispatcher coroutineDispatcher = Dispatchers.getDefault();
                C05531 c05531 = new C05531(this.$ref, this.$itemId, this.$page, this.$event, null);
                this.label = 1;
                if (BuildersKt.withContext(coroutineDispatcher, c05531, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, kotlin.coroutines.e<? super Unit> eVar) {
            return ((C15421) create(coroutineScope, eVar)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: pro.xworld.app.notify.SAUtils$reportProductLink$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @pb.d(c = "pro.xworld.app.notify.SAUtils$reportProductLink$1", f = "SAUtils.kt", i = {}, l = {131}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    public static final class C15431 extends SuspendLambda implements Function2<CoroutineScope, kotlin.coroutines.e<? super Unit>, Object> {
        final /* synthetic */ String $content;
        final /* synthetic */ String $itemId;
        final /* synthetic */ String $link;
        final /* synthetic */ String $module;
        final /* synthetic */ Long $productId;
        int label;

        /* JADX INFO: renamed from: pro.xworld.app.notify.SAUtils$reportProductLink$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
        @pb.d(c = "pro.xworld.app.notify.SAUtils$reportProductLink$1$1", f = "SAUtils.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        public static final class C05541 extends SuspendLambda implements Function2<CoroutineScope, kotlin.coroutines.e<? super Unit>, Object> {
            final /* synthetic */ String $content;
            final /* synthetic */ String $itemId;
            final /* synthetic */ String $link;
            final /* synthetic */ String $module;
            final /* synthetic */ Long $productId;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C05541(String str, String str2, String str3, String str4, Long l10, kotlin.coroutines.e<? super C05541> eVar) {
                super(2, eVar);
                this.$link = str;
                this.$content = str2;
                this.$module = str3;
                this.$itemId = str4;
                this.$productId = l10;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.e<Unit> create(Object obj, kotlin.coroutines.e<?> eVar) {
                return new C05541(this.$link, this.$content, this.$module, this.$itemId, this.$productId, eVar);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                String str;
                kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l.throwOnFailure(obj);
                try {
                    String str2 = this.$link;
                    String str3 = "";
                    if (str2 == null || str2.length() == 0) {
                        str = "";
                    } else {
                        String str4 = this.$link;
                        Charset charset = Charsets.UTF_8;
                        byte[] bytes = str4.getBytes(charset);
                        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                        str = bytes.length > 1024 ? new String(bytes, 0, 1023, charset) : this.$link;
                    }
                    String str5 = this.$content;
                    if (str5 != null && str5.length() != 0) {
                        String str6 = this.$content;
                        Charset charset2 = Charsets.UTF_8;
                        byte[] bytes2 = str6.getBytes(charset2);
                        Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
                        str3 = bytes2.length > 1024 ? new String(bytes2, 0, 1023, charset2) : this.$content;
                    }
                    JSONObject jSONObject = new JSONObject();
                    SAUtils.INSTANCE.a(jSONObject);
                    jSONObject.put("page", v2.DEEPLINK);
                    jSONObject.put("module", this.$module);
                    jSONObject.put(FirebaseAnalytics.Param.ITEM_ID, this.$itemId);
                    jSONObject.put("ref", str);
                    if (str3.length() > 0) {
                        jSONObject.put(FirebaseAnalytics.Param.CONTENT, str3);
                    }
                    Long l10 = this.$productId;
                    jSONObject.put("main_task_id", l10 != null ? l10.longValue() : 0L);
                    SensorsDataAPI.sharedInstance().track("page_view", jSONObject);
                } catch (JSONException e10) {
                    e10.printStackTrace();
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, kotlin.coroutines.e<? super Unit> eVar) {
                return ((C05541) create(coroutineScope, eVar)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C15431(String str, String str2, String str3, String str4, Long l10, kotlin.coroutines.e<? super C15431> eVar) {
            super(2, eVar);
            this.$link = str;
            this.$content = str2;
            this.$module = str3;
            this.$itemId = str4;
            this.$productId = l10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.e<Unit> create(Object obj, kotlin.coroutines.e<?> eVar) {
            return new C15431(this.$link, this.$content, this.$module, this.$itemId, this.$productId, eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                l.throwOnFailure(obj);
                CoroutineDispatcher coroutineDispatcher = Dispatchers.getDefault();
                C05541 c05541 = new C05541(this.$link, this.$content, this.$module, this.$itemId, this.$productId, null);
                this.label = 1;
                if (BuildersKt.withContext(coroutineDispatcher, c05541, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, kotlin.coroutines.e<? super Unit> eVar) {
            return ((C15431) create(coroutineScope, eVar)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: pro.xworld.app.notify.SAUtils$reportPushAction$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @pb.d(c = "pro.xworld.app.notify.SAUtils$reportPushAction$1", f = "SAUtils.kt", i = {}, l = {34}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    public static final class C15441 extends SuspendLambda implements Function2<CoroutineScope, kotlin.coroutines.e<? super Unit>, Object> {
        final /* synthetic */ int $action;
        final /* synthetic */ String $msgId;
        int label;

        /* JADX INFO: renamed from: pro.xworld.app.notify.SAUtils$reportPushAction$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
        @pb.d(c = "pro.xworld.app.notify.SAUtils$reportPushAction$1$1", f = "SAUtils.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        public static final class C05551 extends SuspendLambda implements Function2<CoroutineScope, kotlin.coroutines.e<? super Unit>, Object> {
            final /* synthetic */ int $action;
            final /* synthetic */ String $msgId;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C05551(int i10, String str, kotlin.coroutines.e<? super C05551> eVar) {
                super(2, eVar);
                this.$action = i10;
                this.$msgId = str;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.e<Unit> create(Object obj, kotlin.coroutines.e<?> eVar) {
                return new C05551(this.$action, this.$msgId, eVar);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l.throwOnFailure(obj);
                try {
                    JSONObject jSONObject = new JSONObject();
                    SAUtils.INSTANCE.a(jSONObject);
                    jSONObject.put("source", "1");
                    jSONObject.put(NativeProtocol.WEB_DIALOG_ACTION, String.valueOf(this.$action));
                    jSONObject.put(FirebaseAnalytics.Param.GROUP_ID, "nogroup");
                    jSONObject.put("msg_id", this.$msgId);
                    SensorsDataAPI.sharedInstance().track("push", jSONObject);
                } catch (JSONException e10) {
                    e10.printStackTrace();
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, kotlin.coroutines.e<? super Unit> eVar) {
                return ((C05551) create(coroutineScope, eVar)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C15441(int i10, String str, kotlin.coroutines.e<? super C15441> eVar) {
            super(2, eVar);
            this.$action = i10;
            this.$msgId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.e<Unit> create(Object obj, kotlin.coroutines.e<?> eVar) {
            return new C15441(this.$action, this.$msgId, eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                l.throwOnFailure(obj);
                CoroutineDispatcher coroutineDispatcher = Dispatchers.getDefault();
                C05551 c05551 = new C05551(this.$action, this.$msgId, null);
                this.label = 1;
                if (BuildersKt.withContext(coroutineDispatcher, c05551, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, kotlin.coroutines.e<? super Unit> eVar) {
            return ((C15441) create(coroutineScope, eVar)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: pro.xworld.app.notify.SAUtils$reportResult$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @pb.d(c = "pro.xworld.app.notify.SAUtils$reportResult$1", f = "SAUtils.kt", i = {}, l = {298}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    public static final class C15451 extends SuspendLambda implements Function2<CoroutineScope, kotlin.coroutines.e<? super Unit>, Object> {
        final /* synthetic */ String $content;
        final /* synthetic */ long $cost;
        final /* synthetic */ String $event;
        final /* synthetic */ String $itemId;
        final /* synthetic */ String $page;
        final /* synthetic */ String $ref;
        int label;

        /* JADX INFO: renamed from: pro.xworld.app.notify.SAUtils$reportResult$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
        @pb.d(c = "pro.xworld.app.notify.SAUtils$reportResult$1$1", f = "SAUtils.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        public static final class C05561 extends SuspendLambda implements Function2<CoroutineScope, kotlin.coroutines.e<? super Unit>, Object> {
            final /* synthetic */ String $content;
            final /* synthetic */ long $cost;
            final /* synthetic */ String $event;
            final /* synthetic */ String $itemId;
            final /* synthetic */ String $page;
            final /* synthetic */ String $ref;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C05561(String str, String str2, String str3, long j10, String str4, String str5, kotlin.coroutines.e<? super C05561> eVar) {
                super(2, eVar);
                this.$ref = str;
                this.$page = str2;
                this.$itemId = str3;
                this.$cost = j10;
                this.$content = str4;
                this.$event = str5;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.e<Unit> create(Object obj, kotlin.coroutines.e<?> eVar) {
                return new C05561(this.$ref, this.$page, this.$itemId, this.$cost, this.$content, this.$event, eVar);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                String str;
                kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l.throwOnFailure(obj);
                try {
                    String str2 = this.$ref;
                    if (str2 == null || str2.length() == 0) {
                        str = "";
                    } else {
                        String str3 = this.$ref;
                        Charset charset = Charsets.UTF_8;
                        byte[] bytes = str3.getBytes(charset);
                        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                        str = bytes.length > 1024 ? new String(bytes, 0, 1023, charset) : this.$ref;
                    }
                    JSONObject jSONObject = new JSONObject();
                    SAUtils.INSTANCE.a(jSONObject);
                    if (str.length() > 0) {
                        jSONObject.put("ref", str);
                    }
                    jSONObject.put("page", this.$page);
                    jSONObject.put(FirebaseAnalytics.Param.ITEM_ID, this.$itemId);
                    jSONObject.put("used_ms", this.$cost);
                    jSONObject.put(FirebaseAnalytics.Param.CONTENT, this.$content);
                    SensorsDataAPI.sharedInstance().track(this.$event, jSONObject);
                } catch (JSONException e10) {
                    e10.printStackTrace();
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, kotlin.coroutines.e<? super Unit> eVar) {
                return ((C05561) create(coroutineScope, eVar)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C15451(String str, String str2, String str3, long j10, String str4, String str5, kotlin.coroutines.e<? super C15451> eVar) {
            super(2, eVar);
            this.$ref = str;
            this.$page = str2;
            this.$itemId = str3;
            this.$cost = j10;
            this.$content = str4;
            this.$event = str5;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.e<Unit> create(Object obj, kotlin.coroutines.e<?> eVar) {
            return new C15451(this.$ref, this.$page, this.$itemId, this.$cost, this.$content, this.$event, eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                l.throwOnFailure(obj);
                CoroutineDispatcher coroutineDispatcher = Dispatchers.getDefault();
                C05561 c05561 = new C05561(this.$ref, this.$page, this.$itemId, this.$cost, this.$content, this.$event, null);
                this.label = 1;
                if (BuildersKt.withContext(coroutineDispatcher, c05561, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, kotlin.coroutines.e<? super Unit> eVar) {
            return ((C15451) create(coroutineScope, eVar)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static /* synthetic */ void reportCPLClick$default(SAUtils sAUtils, String str, String str2, Long l10, String str3, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            str3 = null;
        }
        sAUtils.reportCPLClick(str, str2, l10, str3);
    }

    public static /* synthetic */ void reportPageResult$default(SAUtils sAUtils, String str, String str2, String str3, String str4, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str3 = null;
        }
        if ((i10 & 8) != 0) {
            str4 = null;
        }
        sAUtils.reportPageResult(str, str2, str3, str4);
    }

    public static /* synthetic */ void reportPageView$default(SAUtils sAUtils, String str, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = null;
        }
        sAUtils.reportPageView(str, str2);
    }

    public static /* synthetic */ void reportProductLink$default(SAUtils sAUtils, String str, String str2, String str3, Long l10, String str4, int i10, Object obj) {
        if ((i10 & 16) != 0) {
            str4 = null;
        }
        sAUtils.reportProductLink(str, str2, str3, l10, str4);
    }

    public final void a(JSONObject jSONObject) throws JSONException {
        WorldApplication worldApplicationInstance = WorldApplication.INSTANCE.instance();
        jSONObject.put("$app_version", "app_3.2.042");
        jSONObject.put("$os_version", Build.VERSION.RELEASE);
        jSONObject.put("x_country", pro.xworld.app.c.getCountryCode());
        jSONObject.put("adid", pro.xworld.app.b.getInstance(worldApplicationInstance).getAdvertiserId());
        jSONObject.put("product", "xworld");
        jSONObject.put("login_user_id", pro.xworld.app.b.getInstance(worldApplicationInstance).getUserId());
        jSONObject.put("$tz", pro.xworld.app.c.getTimezoneOffset());
    }

    @NotNull
    public final JSONObject registerDynamicSuperProperties() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        WorldApplication worldApplicationInstance = WorldApplication.INSTANCE.instance();
        jSONObject.put("$app_version", "app_3.2.042");
        jSONObject.put("$os_version", Build.VERSION.RELEASE);
        jSONObject.put("x_country", pro.xworld.app.c.getCountryCode());
        jSONObject.put("adid", pro.xworld.app.b.getInstance(worldApplicationInstance).getAdvertiserId());
        jSONObject.put("product", "xworld");
        jSONObject.put("login_user_id", pro.xworld.app.b.getInstance(worldApplicationInstance).getUserId());
        jSONObject.put("$tz", pro.xworld.app.c.getTimezoneOffset());
        return jSONObject;
    }

    public final void reportAfEvent(@NotNull String event, @NotNull Object data) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(data, "data");
        HashMap map = new HashMap();
        map.put(event, data);
        AppsFlyerLib.getInstance().logEvent(WorldApplication.INSTANCE.instance(), event, map);
    }

    public final void reportApi(String str, Integer num, Long l10, String str2) {
        if (str2 != null) {
            try {
                if (str2.length() == 0) {
                    str2 = "";
                } else {
                    Charset charset = Charsets.UTF_8;
                    byte[] bytes = str2.getBytes(charset);
                    Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                    if (bytes.length > 1024) {
                        str2 = new String(bytes, 0, 1023, charset);
                    }
                }
            } catch (JSONException e10) {
                e10.printStackTrace();
                return;
            }
        } else {
            str2 = "";
        }
        JSONObject jSONObject = new JSONObject();
        a(jSONObject);
        jSONObject.put("item_type", "api_android");
        if (str == null) {
            str = "";
        }
        jSONObject.put("api_url", str);
        jSONObject.put("http_status", num != null ? num.intValue() : -1);
        jSONObject.put("used_ms", l10 != null ? l10.longValue() : 0L);
        jSONObject.put(FirebaseAnalytics.Param.CONTENT, str2);
        SensorsDataAPI.sharedInstance().track("api_perf", jSONObject);
    }

    public final void reportCPLClick(@NotNull String page, @NotNull String strategy, Long l10, String str) {
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new AnonymousClass1(page, strategy, l10, str, null), 3, null);
    }

    public final void reportCPLImp(@NotNull String page, String str, Long l10, String str2) {
        Intrinsics.checkNotNullParameter(page, "page");
        try {
            JSONObject jSONObject = new JSONObject();
            a(jSONObject);
            jSONObject.put("page", page);
            jSONObject.put("module", NoticMsg.NOTIC_DIRECTION_TASK);
            if (str == null) {
                str = "";
            }
            jSONObject.put("sub_module", str);
            jSONObject.put("product_id", l10 != null ? l10.longValue() : 0L);
            if (str2 != null) {
                jSONObject.put(FirebaseAnalytics.Param.CONTENT, str2);
            }
            SensorsDataAPI.sharedInstance().track("sub_module_view", jSONObject);
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
    }

    public final void reportClick(@NotNull String page, @NotNull String module, @NotNull String itemId) {
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(module, "module");
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C15381(page, module, itemId, null), 3, null);
    }

    public final void reportInitLoad(long j10, @NotNull String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        try {
            JSONObject jSONObject = new JSONObject();
            a(jSONObject);
            jSONObject.put("page", "appHome");
            jSONObject.put(FirebaseAnalytics.Param.ITEM_ID, content);
            jSONObject.put("used_ms", j10);
            SensorsDataAPI.sharedInstance().track("module_view", jSONObject);
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
    }

    public final void reportLoginClick(@NotNull String page, @NotNull String itemId) {
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C15391(itemId, page, null), 3, null);
    }

    public final void reportModuleView(@NotNull String page, @NotNull String module, @NotNull String itemId) {
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(module, "module");
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        JSONObject jSONObject = new JSONObject();
        try {
            a(jSONObject);
            jSONObject.put("page", page);
            jSONObject.put("module", module);
            jSONObject.put(FirebaseAnalytics.Param.ITEM_ID, itemId);
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
        SensorsDataAPI.sharedInstance().track("module_view", jSONObject);
    }

    public final void reportOfferEvent(@NotNull String event, @NotNull String itemId, String str, String str2, double d10) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain().plus(f38184a)), null, null, new C15401(itemId, str, str2, d10, event, null), 3, null);
    }

    public final void reportOfferLink(@NotNull String event, @NotNull String itemId, String str, Long l10) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C15411(str, itemId, l10, event, null), 3, null);
    }

    public final void reportPageResult(@NotNull String event, @NotNull String page, String str, String str2) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(page, "page");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C15421(str, str2, page, event, null), 3, null);
    }

    public final void reportPageView(@NotNull String page, String str) {
        Intrinsics.checkNotNullParameter(page, "page");
        try {
            JSONObject jSONObject = new JSONObject();
            a(jSONObject);
            jSONObject.put("page", page);
            if (str != null) {
                jSONObject.put(FirebaseAnalytics.Param.ITEM_ID, str);
            }
            SensorsDataAPI.sharedInstance().track("page_view", jSONObject);
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
    }

    public final void reportProductLink(@NotNull String module, @NotNull String itemId, String str, Long l10, String str2) {
        Intrinsics.checkNotNullParameter(module, "module");
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C15431(str, str2, module, itemId, l10, null), 3, null);
    }

    public final void reportPushAction(@NotNull String msgId, int i10) {
        Intrinsics.checkNotNullParameter(msgId, "msgId");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C15441(i10, msgId, null), 3, null);
    }

    public final void reportResult(@NotNull String event, @NotNull String page, @NotNull String itemId, String str, long j10, @NotNull String content) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        Intrinsics.checkNotNullParameter(content, "content");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C15451(str, page, itemId, j10, content, event, null), 3, null);
    }

    public final void reportWebLoad(@NotNull String url, @NotNull String itemId, long j10) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        try {
            JSONObject jSONObject = new JSONObject();
            a(jSONObject);
            jSONObject.put("api_url", url);
            jSONObject.put(FirebaseAnalytics.Param.ITEM_ID, itemId);
            jSONObject.put("used_ms", j10);
            SensorsDataAPI.sharedInstance().track("source_perf", jSONObject);
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
    }
}
