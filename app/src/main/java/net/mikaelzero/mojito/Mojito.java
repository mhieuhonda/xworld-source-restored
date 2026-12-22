package net.mikaelzero.mojito;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import java.lang.ref.WeakReference;
import jd.d;
import kd.b;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.mikaelzero.mojito.a;
import net.mikaelzero.mojito.bean.ActivityConfig;
import net.mikaelzero.mojito.interfaces.IMojitoConfig;
import net.mikaelzero.mojito.interfaces.ImageViewLoadFactory;
import net.mikaelzero.mojito.ui.ImageMojitoActivity;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class Mojito {

    @NotNull
    public static final Companion Companion = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static WeakReference f33485a;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void start$default(Companion companion, Context context, Function1 function1, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                function1 = new Function1<MojitoBuilder, Unit>() { // from class: net.mikaelzero.mojito.Mojito$Companion$start$1
                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull MojitoBuilder mojitoBuilder) {
                        Intrinsics.checkNotNullParameter(mojitoBuilder, "$this$null");
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(MojitoBuilder mojitoBuilder) {
                        invoke2(mojitoBuilder);
                        return Unit.INSTANCE;
                    }
                };
            }
            companion.start(context, function1);
        }

        public final Activity a(Context context) {
            if (context == null) {
                return null;
            }
            if (context instanceof Activity) {
                return (Activity) context;
            }
            if (context instanceof ContextWrapper) {
                return a(((ContextWrapper) context).getBaseContext());
            }
            return null;
        }

        public final void clean() {
            b.Companion.remove();
            d dVarImageLoader = imageLoader();
            if (dVarImageLoader == null) {
                return;
            }
            dVarImageLoader.cancelAll();
        }

        public final void cleanCache() {
            d mImageLoader = a.Companion.getInstance().getMImageLoader();
            if (mImageLoader == null) {
                return;
            }
            mImageLoader.cleanCache();
        }

        public final void finish() {
            ImageMojitoActivity imageMojitoActivity;
            WeakReference<ImageMojitoActivity> currentActivity = getCurrentActivity();
            if (currentActivity == null || (imageMojitoActivity = currentActivity.get()) == null) {
                return;
            }
            imageMojitoActivity.backToMin();
        }

        public final WeakReference<ImageMojitoActivity> getCurrentActivity() {
            return Mojito.f33485a;
        }

        public final d imageLoader() {
            return a.Companion.getInstance().getMImageLoader();
        }

        public final ImageViewLoadFactory imageViewFactory() {
            return a.Companion.getInstance().getImageViewLoadFactory();
        }

        public final void initialize(@NotNull d imageLoader, @NotNull ImageViewLoadFactory imageViewLoadFactory) {
            Intrinsics.checkNotNullParameter(imageLoader, "imageLoader");
            Intrinsics.checkNotNullParameter(imageViewLoadFactory, "imageViewLoadFactory");
            a.C0485a c0485a = a.Companion;
            c0485a.getInstance().setMImageLoader(imageLoader);
            c0485a.getInstance().setImageViewLoadFactory(imageViewLoadFactory);
        }

        @NotNull
        public final IMojitoConfig mojitoConfig() {
            a.C0485a c0485a = a.Companion;
            if (c0485a.getInstance().getMojitoConfig() == null) {
                c0485a.getInstance().setMojitoConfig(new id.a());
            }
            IMojitoConfig mojitoConfig = c0485a.getInstance().getMojitoConfig();
            Intrinsics.checkNotNull(mojitoConfig);
            return mojitoConfig;
        }

        public final void setCurrentActivity(WeakReference<ImageMojitoActivity> weakReference) {
            Mojito.f33485a = weakReference;
        }

        public final void start(Context context, @NotNull Function1<? super MojitoBuilder, Unit> builder) {
            Intrinsics.checkNotNullParameter(builder, "builder");
            MojitoBuilder mojitoBuilder = new MojitoBuilder();
            builder.invoke(mojitoBuilder);
            ActivityConfig activityConfigBuild = mojitoBuilder.build();
            ImageMojitoActivity.INSTANCE.getHasShowedAnimMap().put(Integer.valueOf(activityConfigBuild.getPosition()), Boolean.FALSE);
            b.Companion.put(activityConfigBuild);
            Activity activityA = a(context);
            Intent intent = new Intent(activityA, (Class<?>) ImageMojitoActivity.class);
            if (activityA != null) {
                activityA.startActivity(intent);
            }
            if (activityA == null) {
                return;
            }
            activityA.overridePendingTransition(0, 0);
        }

        public Companion() {
        }

        public final void initialize(@NotNull d imageLoader, @NotNull ImageViewLoadFactory imageViewLoadFactory, @NotNull IMojitoConfig mojitoConfig) {
            Intrinsics.checkNotNullParameter(imageLoader, "imageLoader");
            Intrinsics.checkNotNullParameter(imageViewLoadFactory, "imageViewLoadFactory");
            Intrinsics.checkNotNullParameter(mojitoConfig, "mojitoConfig");
            a.C0485a c0485a = a.Companion;
            c0485a.getInstance().setMImageLoader(imageLoader);
            c0485a.getInstance().setImageViewLoadFactory(imageViewLoadFactory);
            c0485a.getInstance().setMojitoConfig(mojitoConfig);
        }
    }

    public static final void cleanCache() {
        Companion.cleanCache();
    }

    public static final d imageLoader() {
        return Companion.imageLoader();
    }

    public static final ImageViewLoadFactory imageViewFactory() {
        return Companion.imageViewFactory();
    }

    public static final void initialize(@NotNull d dVar, @NotNull ImageViewLoadFactory imageViewLoadFactory) {
        Companion.initialize(dVar, imageViewLoadFactory);
    }

    @NotNull
    public static final IMojitoConfig mojitoConfig() {
        return Companion.mojitoConfig();
    }

    public static final void initialize(@NotNull d dVar, @NotNull ImageViewLoadFactory imageViewLoadFactory, @NotNull IMojitoConfig iMojitoConfig) {
        Companion.initialize(dVar, imageViewLoadFactory, iMojitoConfig);
    }
}
