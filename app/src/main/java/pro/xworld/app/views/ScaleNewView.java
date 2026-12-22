package pro.xworld.app.views;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.AttributeSet;
import android.view.animation.AnimationUtils;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pro.xworld.app.R$anim;
import pro.xworld.app.utils.v2;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u00020\u0001:\u0001#B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0017¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\fH\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\f¢\u0006\u0004\b\u0016\u0010\u0015J\u0017\u0010\u0019\u001a\u00020\f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\fH\u0002¢\u0006\u0004\b \u0010\u0015J\u000f\u0010!\u001a\u00020\fH\u0002¢\u0006\u0004\b!\u0010\u0015R\u0016\u0010%\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010(\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010*\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010'R\u0016\u0010-\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u00103\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R*\u00109\u001a\u00020\u00062\u0006\u00104\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010'\u001a\u0004\b5\u00106\"\u0004\b7\u00108R*\u0010>\u001a\u00020\u00112\u0006\u00104\u001a\u00020\u00118\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010,\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=¨\u0006?"}, d2 = {"Lpro/xworld/app/views/ScaleNewView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "widthMeasureSpec", "heightMeasureSpec", "", "onMeasure", "(II)V", "Landroid/view/MotionEvent;", "event", "", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "onDetachedFromWindow", "()V", "cancelAnimation", "Lpro/xworld/app/views/k0;", "onClick", "setClick", "(Lpro/xworld/app/views/k0;)V", "", "x", "y", "g", "(FF)Z", "h", "i", "", "a", "J", "startTime", "b", "I", "width", "c", "height", "d", "Z", "isScale", "e", "Lpro/xworld/app/views/k0;", "Lpro/xworld/app/views/ScaleNewView$a;", "f", "Lpro/xworld/app/views/ScaleNewView$a;", "updateHandler", "value", "getSpriteLevel", "()I", "setSpriteLevel", "(I)V", "spriteLevel", "getEquipPet", "()Z", "setEquipPet", "(Z)V", "equipPet", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ScaleNewView extends ConstraintLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public long startTime;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public int width;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public int height;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public boolean isScale;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public k0 onClick;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public final a updateHandler;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public int spriteLevel;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    public boolean equipPet;

    public static final class a extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WeakReference f42023a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull ScaleNewView view) {
            super(Looper.getMainLooper());
            Intrinsics.checkNotNullParameter(view, "view");
            this.f42023a = new WeakReference(view);
        }

        @Override // android.os.Handler
        public void handleMessage(@NotNull Message msg) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            super.handleMessage(msg);
            if (msg.what == 0) {
                removeMessages(0);
                ScaleNewView scaleNewView = (ScaleNewView) this.f42023a.get();
                if (scaleNewView != null) {
                    scaleNewView.i();
                }
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ScaleNewView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void cancelAnimation() {
        this.updateHandler.removeMessages(0);
        clearAnimation();
    }

    public final boolean g(float x10, float y10) {
        return x10 > 0.0f && x10 < ((float) this.width) && y10 > 0.0f && y10 < ((float) this.height);
    }

    public final boolean getEquipPet() {
        return this.equipPet;
    }

    public final int getSpriteLevel() {
        if (this.spriteLevel < 0) {
            this.spriteLevel = v2.INSTANCE.getH5Instance().getInt(v2.SPRITE_LEVEL, 0);
        }
        return this.spriteLevel;
    }

    public final void h() {
        this.updateHandler.removeMessages(0);
        clearAnimation();
        startAnimation(AnimationUtils.loadAnimation(getContext(), R$anim.anim_scale_new_m));
    }

    public final void i() {
        clearAnimation();
        startAnimation(AnimationUtils.loadAnimation(getContext(), R$anim.anim_scale_new_n));
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        clearAnimation();
        this.updateHandler.removeMessages(0);
        this.updateHandler.removeCallbacksAndMessages(null);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        this.width = getMeasuredWidth();
        this.height = getMeasuredHeight();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x005d  */
    @Override // android.view.View
    @android.annotation.SuppressLint({"ClickableViewAccessibility"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouchEvent(@org.jetbrains.annotations.NotNull android.view.MotionEvent r9) {
        /*
            r8 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            int r0 = r8.getSpriteLevel()
            r1 = 1
            r2 = 2
            if (r0 >= r2) goto L2d
            int r0 = r9.getAction()
            if (r0 != r1) goto L2c
            float r0 = r9.getX()
            float r9 = r9.getY()
            boolean r2 = r8.g(r0, r9)
            if (r2 == 0) goto L2c
            pro.xworld.app.views.k0 r2 = r8.onClick
            if (r2 == 0) goto L2c
            int r3 = r8.width
            int r4 = r8.height
            r2.onClick(r0, r9, r3, r4)
        L2c:
            return r1
        L2d:
            int r0 = r9.getAction()
            r3 = 0
            if (r0 == 0) goto La7
            if (r0 == r1) goto L5d
            if (r0 == r2) goto L3d
            r2 = 3
            if (r0 == r2) goto L5d
            goto Lb9
        L3d:
            float r0 = r9.getX()
            float r9 = r9.getY()
            boolean r9 = r8.g(r0, r9)
            if (r9 != 0) goto Lb9
            boolean r9 = r8.isScale
            if (r9 != 0) goto Lb9
            r8.isScale = r1
            r8.i()
            pro.xworld.app.views.k0 r9 = r8.onClick
            if (r9 == 0) goto Lb9
            r0 = 0
            r9.onAnimEnd(r0)
            goto Lb9
        L5d:
            boolean r0 = r8.isScale
            if (r0 != 0) goto Lb9
            r8.isScale = r1
            long r4 = java.lang.System.currentTimeMillis()
            long r6 = r8.startTime
            long r4 = r4 - r6
            r6 = 200(0xc8, double:9.9E-322)
            int r0 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r0 >= 0) goto L7f
            pro.xworld.app.views.ScaleNewView$a r0 = r8.updateHandler
            r0.removeMessages(r3)
            pro.xworld.app.views.ScaleNewView$a r0 = r8.updateHandler
            r2 = 200(0xc8, float:2.8E-43)
            long r6 = (long) r2
            long r6 = r6 - r4
            r0.sendEmptyMessageDelayed(r3, r6)
            goto L82
        L7f:
            r8.i()
        L82:
            pro.xworld.app.views.k0 r0 = r8.onClick
            if (r0 == 0) goto L8d
            java.lang.Long r2 = java.lang.Long.valueOf(r4)
            r0.onAnimEnd(r2)
        L8d:
            float r0 = r9.getX()
            float r9 = r9.getY()
            boolean r2 = r8.g(r0, r9)
            if (r2 == 0) goto Lb9
            pro.xworld.app.views.k0 r2 = r8.onClick
            if (r2 == 0) goto Lb9
            int r3 = r8.width
            int r4 = r8.height
            r2.onClick(r0, r9, r3, r4)
            goto Lb9
        La7:
            r8.h()
            long r4 = java.lang.System.currentTimeMillis()
            r8.startTime = r4
            r8.isScale = r3
            pro.xworld.app.views.k0 r9 = r8.onClick
            if (r9 == 0) goto Lb9
            r9.onAnimStart(r4)
        Lb9:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: pro.xworld.app.views.ScaleNewView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void setClick(k0 onClick) {
        this.onClick = onClick;
    }

    public final void setEquipPet(boolean z10) {
        if (this.equipPet != z10) {
            this.equipPet = z10;
        }
    }

    public final void setSpriteLevel(int i10) {
        if (this.spriteLevel != i10) {
            this.spriteLevel = i10;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ScaleNewView(@NotNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScaleNewView(@NotNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        this.updateHandler = new a(this);
        this.spriteLevel = -1;
    }

    public /* synthetic */ ScaleNewView(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }
}
