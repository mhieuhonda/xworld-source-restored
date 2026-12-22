package pro.xworld.app.ui.recommend;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.resource.bitmap.CenterCrop;
import com.bumptech.glide.load.resource.bitmap.RoundedCorners;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.e0;
import kotlin.text.z;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import pro.xworld.app.R$drawable;
import pro.xworld.app.R$id;
import pro.xworld.app.R$layout;
import pro.xworld.app.R$mipmap;
import pro.xworld.app.net.bean.CPLTask;
import pro.xworld.app.net.bean.ProductTag;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0015\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0014¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\bH\u0014¢\u0006\u0004\b\f\u0010\nJA\u0010\u0015\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000e\u001a\u00020\r2\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J&\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0017\u001a\u0004\u0018\u00010\u0010H\u0082@¢\u0006\u0004\b\u0019\u0010\u001aJ1\u0010\u001c\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\b\u0010\u001b\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ1\u0010!\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010 \u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\b\u0010\u001b\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b!\u0010\u001dR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\"R\u0016\u0010%\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010$¨\u0006&"}, d2 = {"Lpro/xworld/app/ui/recommend/RecommendShowType2View;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Lpro/xworld/app/net/bean/CPLTask;", "cplTask", "<init>", "(Landroid/content/Context;Lpro/xworld/app/net/bean/CPLTask;)V", "", "init", "()V", "onAttachedToWindow", "onDetachedFromWindow", "Landroid/widget/LinearLayout;", "llImage", "", "", "imgs", "", "llWidth", "radius", "e", "(Landroid/content/Context;Landroid/widget/LinearLayout;Ljava/util/List;II)V", "img", "", "d", "(Landroid/content/Context;Ljava/lang/String;Lkotlin/coroutines/e;)Ljava/lang/Object;", "url", "b", "(Landroid/widget/LinearLayout;IILjava/lang/String;)V", "a", "(Landroid/widget/LinearLayout;)V", "margin", "c", "Lpro/xworld/app/net/bean/CPLTask;", "", "Z", "attached", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RecommendShowType2View extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public final CPLTask cplTask;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public boolean attached;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendShowType2View(@NotNull Context context, CPLTask cPLTask) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.cplTask = cPLTask;
        this.attached = true;
        init();
    }

    public final void a(LinearLayout llImage) {
        View imageView = new ImageView(getContext());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -1);
        layoutParams.weight = 1.0f;
        imageView.setLayoutParams(layoutParams);
        llImage.addView(imageView);
    }

    public final void b(LinearLayout llImage, int llWidth, int radius, String url) {
        ImageView imageView = new ImageView(getContext());
        imageView.setLayoutParams(new LinearLayout.LayoutParams(llWidth, -1));
        llImage.addView(imageView);
        Glide.with(getContext()).asBitmap().load(Uri.parse(url)).transform(new CenterCrop(), new RoundedCorners(radius)).into(imageView);
    }

    public final void c(LinearLayout llImage, int margin, int radius, String url) {
        ImageView imageView = new ImageView(getContext());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -1);
        layoutParams.weight = 1.0f;
        layoutParams.setMarginStart(margin);
        imageView.setLayoutParams(layoutParams);
        llImage.addView(imageView);
        Glide.with(getContext()).asBitmap().load(Uri.parse(url)).transform(new CenterCrop(), new RoundedCorners(radius)).into(imageView);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(android.content.Context r8, java.lang.String r9, kotlin.coroutines.e r10) {
        /*
            r7 = this;
            boolean r0 = r10 instanceof pro.xworld.app.ui.recommend.RecommendShowType2View$getBitmapRect$1
            if (r0 == 0) goto L13
            r0 = r10
            pro.xworld.app.ui.recommend.RecommendShowType2View$getBitmapRect$1 r0 = (pro.xworld.app.ui.recommend.RecommendShowType2View$getBitmapRect$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            pro.xworld.app.ui.recommend.RecommendShowType2View$getBitmapRect$1 r0 = new pro.xworld.app.ui.recommend.RecommendShowType2View$getBitmapRect$1
            r0.<init>(r7, r10)
        L18:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L42
            if (r2 != r4) goto L3a
            java.lang.Object r8 = r0.L$2
            int[] r8 = (int[]) r8
            java.lang.Object r9 = r0.L$1
            java.lang.String r9 = (java.lang.String) r9
            java.lang.Object r9 = r0.L$0
            android.content.Context r9 = (android.content.Context) r9
            kotlin.l.throwOnFailure(r10)     // Catch: java.lang.InterruptedException -> L36 java.util.concurrent.ExecutionException -> L38
            goto L6e
        L36:
            r8 = move-exception
            goto L7e
        L38:
            r8 = move-exception
            goto L82
        L3a:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L42:
            kotlin.l.throwOnFailure(r10)
            if (r8 != 0) goto L48
            return r3
        L48:
            r10 = 2
            int[] r10 = new int[r10]     // Catch: java.lang.InterruptedException -> L36 java.util.concurrent.ExecutionException -> L38
            kotlinx.coroutines.CoroutineDispatcher r2 = kotlinx.coroutines.Dispatchers.getIO()     // Catch: java.lang.InterruptedException -> L36 java.util.concurrent.ExecutionException -> L38
            pro.xworld.app.ui.recommend.RecommendShowType2View$getBitmapRect$bitmap$1 r5 = new pro.xworld.app.ui.recommend.RecommendShowType2View$getBitmapRect$bitmap$1     // Catch: java.lang.InterruptedException -> L36 java.util.concurrent.ExecutionException -> L38
            r5.<init>(r8, r9, r3)     // Catch: java.lang.InterruptedException -> L36 java.util.concurrent.ExecutionException -> L38
            java.lang.Object r8 = pb.h.nullOutSpilledVariable(r8)     // Catch: java.lang.InterruptedException -> L36 java.util.concurrent.ExecutionException -> L38
            r0.L$0 = r8     // Catch: java.lang.InterruptedException -> L36 java.util.concurrent.ExecutionException -> L38
            java.lang.Object r8 = pb.h.nullOutSpilledVariable(r9)     // Catch: java.lang.InterruptedException -> L36 java.util.concurrent.ExecutionException -> L38
            r0.L$1 = r8     // Catch: java.lang.InterruptedException -> L36 java.util.concurrent.ExecutionException -> L38
            r0.L$2 = r10     // Catch: java.lang.InterruptedException -> L36 java.util.concurrent.ExecutionException -> L38
            r0.label = r4     // Catch: java.lang.InterruptedException -> L36 java.util.concurrent.ExecutionException -> L38
            java.lang.Object r8 = kotlinx.coroutines.BuildersKt.withContext(r2, r5, r0)     // Catch: java.lang.InterruptedException -> L36 java.util.concurrent.ExecutionException -> L38
            if (r8 != r1) goto L6b
            return r1
        L6b:
            r6 = r10
            r10 = r8
            r8 = r6
        L6e:
            android.graphics.Bitmap r10 = (android.graphics.Bitmap) r10     // Catch: java.lang.InterruptedException -> L36 java.util.concurrent.ExecutionException -> L38
            int r9 = r10.getWidth()     // Catch: java.lang.InterruptedException -> L36 java.util.concurrent.ExecutionException -> L38
            r0 = 0
            r8[r0] = r9     // Catch: java.lang.InterruptedException -> L36 java.util.concurrent.ExecutionException -> L38
            int r9 = r10.getHeight()     // Catch: java.lang.InterruptedException -> L36 java.util.concurrent.ExecutionException -> L38
            r8[r4] = r9     // Catch: java.lang.InterruptedException -> L36 java.util.concurrent.ExecutionException -> L38
            return r8
        L7e:
            r8.printStackTrace()
            goto L85
        L82:
            r8.printStackTrace()
        L85:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: pro.xworld.app.ui.recommend.RecommendShowType2View.d(android.content.Context, java.lang.String, kotlin.coroutines.e):java.lang.Object");
    }

    public final void e(Context context, LinearLayout llImage, List imgs, int llWidth, int radius) {
        if (context == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getDefault()), null, null, new RecommendShowType2View$setImgs$1(context, this, imgs, llImage, llWidth, radius, null), 3, null);
    }

    public final void init() {
        ImageView imageView;
        LinearLayout linearLayout;
        List<String> list;
        int i10;
        int i11;
        Context context;
        Float score;
        String logoImageUrl;
        if (this.cplTask == null) {
            View.inflate(getContext(), R$layout.item_recommend_popular_placeholder, this);
            return;
        }
        View.inflate(getContext(), R$layout.item_recommend_popular, this);
        Context context2 = getContext();
        int iApplyDimension = (int) TypedValue.applyDimension(1, 4.0f, context2.getResources().getDisplayMetrics());
        int iApplyDimension2 = (int) TypedValue.applyDimension(1, 12.0f, context2.getResources().getDisplayMetrics());
        ImageView imageView2 = (ImageView) findViewById(R$id.logo);
        TextView textView = (TextView) findViewById(R$id.title);
        TextView textView2 = (TextView) findViewById(R$id.score);
        TextView textView3 = (TextView) findViewById(R$id.label);
        LinearLayout linearLayout2 = (LinearLayout) findViewById(R$id.tags);
        ConstraintLayout constraintLayout = (ConstraintLayout) findViewById(R$id.cl_discount);
        TextView textView4 = (TextView) findViewById(R$id.tv_per_n);
        ImageView imageView3 = (ImageView) findViewById(R$id.iv_icon);
        LinearLayout linearLayout3 = (LinearLayout) findViewById(R$id.ll_image);
        int i12 = context2.getResources().getDisplayMetrics().widthPixels / 2;
        linearLayout3.getLayoutParams().width = i12;
        Intrinsics.checkNotNull(linearLayout3);
        CPLTask cPLTask = this.cplTask;
        if (cPLTask != null) {
            List<String> imgs = cPLTask.getImgs();
            imageView = imageView3;
            linearLayout = linearLayout3;
            list = imgs;
        } else {
            imageView = imageView3;
            linearLayout = linearLayout3;
            list = null;
        }
        e(context2, linearLayout, list, i12, iApplyDimension);
        CPLTask cPLTask2 = this.cplTask;
        if (cPLTask2 == null || (logoImageUrl = cPLTask2.getLogoImageUrl()) == null) {
            i10 = 0;
        } else {
            i10 = 0;
            Glide.with(context2).asBitmap().placeholder(R$mipmap.ic_task_default).load(Uri.parse(logoImageUrl)).transform(new CenterCrop(), new RoundedCorners(iApplyDimension2)).into(imageView2);
        }
        String title = this.cplTask.getTitle();
        textView.setText(title != null ? e0.trim(title).toString() : null);
        CPLTask cPLTask3 = this.cplTask;
        if (((cPLTask3 == null || (score = cPLTask3.getScore()) == null) ? 0.0f : score.floatValue()) > 0.0f) {
            textView2.setText(this.cplTask.getScore() + "");
            i11 = i10;
            textView2.setVisibility(i11);
        } else {
            i11 = i10;
            textView2.setVisibility(8);
        }
        if (TextUtils.isEmpty(this.cplTask.getCatTitle())) {
            textView3.setVisibility(8);
        } else {
            textView3.setText(this.cplTask.getCatTitle());
            textView3.setVisibility(i11);
            if (textView2.getVisibility() == 0) {
                textView3.setCompoundDrawablesWithIntrinsicBounds(R$drawable.splite_dot, i11, i11, i11);
            } else {
                textView3.setCompoundDrawablesWithIntrinsicBounds(i11, i11, i11, i11);
            }
        }
        List<ProductTag> productTags = this.cplTask.getProductTags();
        if (productTags == null || productTags.isEmpty()) {
            context = context2;
            linearLayout2.setVisibility(8);
        } else {
            linearLayout2.setVisibility(i11);
            linearLayout2.removeAllViews();
            int iApplyDimension3 = (int) TypedValue.applyDimension(1, 16.0f, context2.getResources().getDisplayMetrics());
            int iApplyDimension4 = (int) TypedValue.applyDimension(1, 4.0f, context2.getResources().getDisplayMetrics());
            Iterator<ProductTag> it = this.cplTask.getProductTags().iterator();
            while (it.hasNext()) {
                String icon = it.next().getIcon();
                if (icon != null) {
                    ImageView imageView4 = new ImageView(context2);
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(iApplyDimension3, iApplyDimension3);
                    if (linearLayout2.getChildCount() > 0) {
                        layoutParams.leftMargin = iApplyDimension4;
                    }
                    Glide.with(context2).asBitmap().load(Uri.parse(icon)).transform(new CenterCrop(), new RoundedCorners(iApplyDimension)).into(imageView4);
                    linearLayout2.addView(imageView4, layoutParams);
                    context2 = context2;
                    iApplyDimension3 = iApplyDimension3;
                } else {
                    context2 = context2;
                }
            }
            context = context2;
        }
        if (this.cplTask.getMchPercent() == null || this.cplTask.getMchPercent().doubleValue() < 1.0d) {
            constraintLayout.setVisibility(8);
            return;
        }
        textView4.setText(String.valueOf(Math.round(this.cplTask.getMchPercent().doubleValue())));
        List<ProductTag> productTags2 = this.cplTask.getProductTags();
        if (productTags2 != null && !productTags2.isEmpty()) {
            Iterator<ProductTag> it2 = this.cplTask.getProductTags().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                ProductTag next = it2.next();
                if (z.equals("mch", next.getType(), false)) {
                    String icon2 = next.getIcon();
                    if (icon2 != null) {
                        Glide.with(context).asBitmap().load(Uri.parse(icon2)).transform(new CenterCrop()).into(imageView);
                    }
                }
            }
        }
        constraintLayout.getLayoutParams().width = i12;
        constraintLayout.setVisibility(0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.attached = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.attached = false;
    }
}
