package com.airbnb.lottie;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatImageView;
import j$.util.Objects;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.zip.ZipInputStream;

/* JADX INFO: loaded from: classes3.dex */
public class LottieAnimationView extends AppCompatImageView {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final x0 f16925n = new x0() { // from class: com.airbnb.lottie.f
        @Override // com.airbnb.lottie.x0
        public final void onResult(Object obj) {
            LottieAnimationView.b((Throwable) obj);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x0 f16926a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final x0 f16927b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public x0 f16928c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f16929d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LottieDrawable f16930e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f16931f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f16932g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f16933h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f16934i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f16935j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Set f16936k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Set f16937l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public d1 f16938m;

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        String animationName;
        int animationResId;
        String imageAssetsFolder;
        boolean isAnimating;
        float progress;
        int repeatCount;
        int repeatMode;

        public class a implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            public SavedState[] newArray(int i10) {
                return new SavedState[i10];
            }
        }

        public /* synthetic */ SavedState(Parcel parcel, a aVar) {
            this(parcel);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeString(this.animationName);
            parcel.writeFloat(this.progress);
            parcel.writeInt(this.isAnimating ? 1 : 0);
            parcel.writeString(this.imageAssetsFolder);
            parcel.writeInt(this.repeatMode);
            parcel.writeInt(this.repeatCount);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        private SavedState(Parcel parcel) {
            super(parcel);
            this.animationName = parcel.readString();
            this.progress = parcel.readFloat();
            this.isAnimating = parcel.readInt() == 1;
            this.imageAssetsFolder = parcel.readString();
            this.repeatMode = parcel.readInt();
            this.repeatCount = parcel.readInt();
        }
    }

    public enum UserActionTaken {
        SET_ANIMATION,
        SET_PROGRESS,
        SET_REPEAT_MODE,
        SET_REPEAT_COUNT,
        SET_IMAGE_ASSETS,
        PLAY_OPTION
    }

    public class a extends com.airbnb.lottie.value.c {
        public a(com.airbnb.lottie.value.e eVar) {
        }

        @Override // com.airbnb.lottie.value.c
        public T getValue(com.airbnb.lottie.value.b bVar) {
            throw null;
        }
    }

    public static class b implements x0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WeakReference f16940a;

        public b(LottieAnimationView lottieAnimationView) {
            this.f16940a = new WeakReference(lottieAnimationView);
        }

        @Override // com.airbnb.lottie.x0
        public void onResult(Throwable th2) {
            LottieAnimationView lottieAnimationView = (LottieAnimationView) this.f16940a.get();
            if (lottieAnimationView == null) {
                return;
            }
            if (lottieAnimationView.f16929d != 0) {
                lottieAnimationView.setImageResource(lottieAnimationView.f16929d);
            }
            (lottieAnimationView.f16928c == null ? LottieAnimationView.f16925n : lottieAnimationView.f16928c).onResult(th2);
        }
    }

    public static class c implements x0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WeakReference f16941a;

        public c(LottieAnimationView lottieAnimationView) {
            this.f16941a = new WeakReference(lottieAnimationView);
        }

        @Override // com.airbnb.lottie.x0
        public void onResult(h hVar) {
            LottieAnimationView lottieAnimationView = (LottieAnimationView) this.f16941a.get();
            if (lottieAnimationView == null) {
                return;
            }
            lottieAnimationView.setComposition(hVar);
        }
    }

    public LottieAnimationView(Context context) {
        super(context);
        this.f16926a = new c(this);
        this.f16927b = new b(this);
        this.f16929d = 0;
        this.f16930e = new LottieDrawable();
        this.f16933h = false;
        this.f16934i = false;
        this.f16935j = true;
        this.f16936k = new HashSet();
        this.f16937l = new HashSet();
        k(null, R$attr.lottieAnimationViewStyle);
    }

    public static /* synthetic */ b1 a(LottieAnimationView lottieAnimationView, String str) {
        return lottieAnimationView.f16935j ? c0.fromAssetSync(lottieAnimationView.getContext(), str) : c0.fromAssetSync(lottieAnimationView.getContext(), str, null);
    }

    public static /* synthetic */ void b(Throwable th2) {
        if (!com.airbnb.lottie.utils.o.isNetworkException(th2)) {
            throw new IllegalStateException("Unable to parse composition", th2);
        }
        com.airbnb.lottie.utils.g.warning("Unable to load composition.", th2);
    }

    public static /* synthetic */ b1 c(LottieAnimationView lottieAnimationView, int i10) {
        return lottieAnimationView.f16935j ? c0.fromRawResSync(lottieAnimationView.getContext(), i10) : c0.fromRawResSync(lottieAnimationView.getContext(), i10, null);
    }

    private void setCompositionTask(d1 d1Var) {
        b1 result = d1Var.getResult();
        LottieDrawable lottieDrawable = this.f16930e;
        if (result != null && lottieDrawable == getDrawable() && lottieDrawable.getComposition() == result.getValue()) {
            return;
        }
        this.f16936k.add(UserActionTaken.SET_ANIMATION);
        h();
        g();
        this.f16938m = d1Var.addListener(this.f16926a).addFailureListener(this.f16927b);
    }

    public void addAnimatorListener(Animator.AnimatorListener animatorListener) {
        this.f16930e.addAnimatorListener(animatorListener);
    }

    public void addAnimatorPauseListener(Animator.AnimatorPauseListener animatorPauseListener) {
        this.f16930e.addAnimatorPauseListener(animatorPauseListener);
    }

    public void addAnimatorUpdateListener(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.f16930e.addAnimatorUpdateListener(animatorUpdateListener);
    }

    public boolean addLottieOnCompositionLoadedListener(@NonNull z0 z0Var) {
        h composition = getComposition();
        if (composition != null) {
            z0Var.a(composition);
        }
        return this.f16937l.add(z0Var);
    }

    public <T> void addValueCallback(c7.d dVar, T t10, com.airbnb.lottie.value.c cVar) {
        this.f16930e.addValueCallback(dVar, t10, cVar);
    }

    public void cancelAnimation() {
        this.f16934i = false;
        this.f16936k.add(UserActionTaken.PLAY_OPTION);
        this.f16930e.cancelAnimation();
    }

    public <T> void clearValueCallback(c7.d dVar, T t10) {
        this.f16930e.addValueCallback(dVar, t10, (com.airbnb.lottie.value.c) null);
    }

    @Deprecated
    public void disableExtraScaleModeInFitXY() {
        this.f16930e.disableExtraScaleModeInFitXY();
    }

    public void enableFeatureFlag(LottieFeatureFlag lottieFeatureFlag, boolean z10) {
        this.f16930e.enableFeatureFlag(lottieFeatureFlag, z10);
    }

    public void enableMergePathsForKitKatAndAbove(boolean z10) {
        this.f16930e.enableFeatureFlag(LottieFeatureFlag.MergePathsApi19, z10);
    }

    public final void g() {
        d1 d1Var = this.f16938m;
        if (d1Var != null) {
            d1Var.removeListener(this.f16926a);
            this.f16938m.removeFailureListener(this.f16927b);
        }
    }

    public AsyncUpdates getAsyncUpdates() {
        return this.f16930e.getAsyncUpdates();
    }

    public boolean getAsyncUpdatesEnabled() {
        return this.f16930e.getAsyncUpdatesEnabled();
    }

    public boolean getClipTextToBoundingBox() {
        return this.f16930e.getClipTextToBoundingBox();
    }

    public boolean getClipToCompositionBounds() {
        return this.f16930e.getClipToCompositionBounds();
    }

    public h getComposition() {
        Drawable drawable = getDrawable();
        LottieDrawable lottieDrawable = this.f16930e;
        if (drawable == lottieDrawable) {
            return lottieDrawable.getComposition();
        }
        return null;
    }

    public long getDuration() {
        h composition = getComposition();
        if (composition != null) {
            return (long) composition.getDuration();
        }
        return 0L;
    }

    public int getFrame() {
        return this.f16930e.getFrame();
    }

    public String getImageAssetsFolder() {
        return this.f16930e.getImageAssetsFolder();
    }

    public boolean getMaintainOriginalImageBounds() {
        return this.f16930e.getMaintainOriginalImageBounds();
    }

    public float getMaxFrame() {
        return this.f16930e.getMaxFrame();
    }

    public float getMinFrame() {
        return this.f16930e.getMinFrame();
    }

    public f1 getPerformanceTracker() {
        return this.f16930e.getPerformanceTracker();
    }

    public float getProgress() {
        return this.f16930e.getProgress();
    }

    public RenderMode getRenderMode() {
        return this.f16930e.getRenderMode();
    }

    public int getRepeatCount() {
        return this.f16930e.getRepeatCount();
    }

    public int getRepeatMode() {
        return this.f16930e.getRepeatMode();
    }

    public float getSpeed() {
        return this.f16930e.getSpeed();
    }

    public final void h() {
        this.f16930e.clearComposition();
    }

    public boolean hasMasks() {
        return this.f16930e.hasMasks();
    }

    public boolean hasMatte() {
        return this.f16930e.hasMatte();
    }

    public final d1 i(final String str) {
        return isInEditMode() ? new d1(new Callable() { // from class: com.airbnb.lottie.e
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return LottieAnimationView.a(this.f17218a, str);
            }
        }, true) : this.f16935j ? c0.fromAsset(getContext(), str) : c0.fromAsset(getContext(), str, null);
    }

    @Override // android.view.View
    public void invalidate() {
        super.invalidate();
        Drawable drawable = getDrawable();
        if ((drawable instanceof LottieDrawable) && ((LottieDrawable) drawable).getRenderMode() == RenderMode.SOFTWARE) {
            this.f16930e.invalidateSelf();
        }
    }

    @Override // android.widget.ImageView, android.view.View, android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(@NonNull Drawable drawable) {
        Drawable drawable2 = getDrawable();
        LottieDrawable lottieDrawable = this.f16930e;
        if (drawable2 == lottieDrawable) {
            super.invalidateDrawable(lottieDrawable);
        } else {
            super.invalidateDrawable(drawable);
        }
    }

    public boolean isAnimating() {
        return this.f16930e.isAnimating();
    }

    public boolean isFeatureFlagEnabled(LottieFeatureFlag lottieFeatureFlag) {
        return this.f16930e.isFeatureFlagEnabled(lottieFeatureFlag);
    }

    public boolean isMergePathsEnabledForKitKatAndAbove() {
        return this.f16930e.isFeatureFlagEnabled(LottieFeatureFlag.MergePathsApi19);
    }

    public final d1 j(final int i10) {
        return isInEditMode() ? new d1(new Callable() { // from class: com.airbnb.lottie.g
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return LottieAnimationView.c(this.f17230a, i10);
            }
        }, true) : this.f16935j ? c0.fromRawRes(getContext(), i10) : c0.fromRawRes(getContext(), i10, null);
    }

    public final void k(AttributeSet attributeSet, int i10) {
        String string;
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.LottieAnimationView, i10, 0);
        this.f16935j = typedArrayObtainStyledAttributes.getBoolean(R$styleable.LottieAnimationView_lottie_cacheComposition, true);
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(R$styleable.LottieAnimationView_lottie_rawRes);
        boolean zHasValue2 = typedArrayObtainStyledAttributes.hasValue(R$styleable.LottieAnimationView_lottie_fileName);
        boolean zHasValue3 = typedArrayObtainStyledAttributes.hasValue(R$styleable.LottieAnimationView_lottie_url);
        if (zHasValue && zHasValue2) {
            throw new IllegalArgumentException("lottie_rawRes and lottie_fileName cannot be used at the same time. Please use only one at once.");
        }
        if (zHasValue) {
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(R$styleable.LottieAnimationView_lottie_rawRes, 0);
            if (resourceId != 0) {
                setAnimation(resourceId);
            }
        } else if (zHasValue2) {
            String string2 = typedArrayObtainStyledAttributes.getString(R$styleable.LottieAnimationView_lottie_fileName);
            if (string2 != null) {
                setAnimation(string2);
            }
        } else if (zHasValue3 && (string = typedArrayObtainStyledAttributes.getString(R$styleable.LottieAnimationView_lottie_url)) != null) {
            setAnimationFromUrl(string);
        }
        setFallbackResource(typedArrayObtainStyledAttributes.getResourceId(R$styleable.LottieAnimationView_lottie_fallbackRes, 0));
        if (typedArrayObtainStyledAttributes.getBoolean(R$styleable.LottieAnimationView_lottie_autoPlay, false)) {
            this.f16934i = true;
        }
        if (typedArrayObtainStyledAttributes.getBoolean(R$styleable.LottieAnimationView_lottie_loop, false)) {
            this.f16930e.setRepeatCount(-1);
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.LottieAnimationView_lottie_repeatMode)) {
            setRepeatMode(typedArrayObtainStyledAttributes.getInt(R$styleable.LottieAnimationView_lottie_repeatMode, 1));
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.LottieAnimationView_lottie_repeatCount)) {
            setRepeatCount(typedArrayObtainStyledAttributes.getInt(R$styleable.LottieAnimationView_lottie_repeatCount, -1));
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.LottieAnimationView_lottie_speed)) {
            setSpeed(typedArrayObtainStyledAttributes.getFloat(R$styleable.LottieAnimationView_lottie_speed, 1.0f));
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.LottieAnimationView_lottie_clipToCompositionBounds)) {
            setClipToCompositionBounds(typedArrayObtainStyledAttributes.getBoolean(R$styleable.LottieAnimationView_lottie_clipToCompositionBounds, true));
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.LottieAnimationView_lottie_clipTextToBoundingBox)) {
            setClipTextToBoundingBox(typedArrayObtainStyledAttributes.getBoolean(R$styleable.LottieAnimationView_lottie_clipTextToBoundingBox, false));
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.LottieAnimationView_lottie_defaultFontFileExtension)) {
            setDefaultFontFileExtension(typedArrayObtainStyledAttributes.getString(R$styleable.LottieAnimationView_lottie_defaultFontFileExtension));
        }
        setImageAssetsFolder(typedArrayObtainStyledAttributes.getString(R$styleable.LottieAnimationView_lottie_imageAssetsFolder));
        m(typedArrayObtainStyledAttributes.getFloat(R$styleable.LottieAnimationView_lottie_progress, 0.0f), typedArrayObtainStyledAttributes.hasValue(R$styleable.LottieAnimationView_lottie_progress));
        enableMergePathsForKitKatAndAbove(typedArrayObtainStyledAttributes.getBoolean(R$styleable.LottieAnimationView_lottie_enableMergePathsForKitKatAndAbove, false));
        setApplyingOpacityToLayersEnabled(typedArrayObtainStyledAttributes.getBoolean(R$styleable.LottieAnimationView_lottie_applyOpacityToLayers, false));
        setApplyingShadowToLayersEnabled(typedArrayObtainStyledAttributes.getBoolean(R$styleable.LottieAnimationView_lottie_applyShadowToLayers, true));
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.LottieAnimationView_lottie_colorFilter)) {
            addValueCallback(new c7.d("**"), a1.COLOR_FILTER, new com.airbnb.lottie.value.c(new g1(o1.a.getColorStateList(getContext(), typedArrayObtainStyledAttributes.getResourceId(R$styleable.LottieAnimationView_lottie_colorFilter, -1)).getDefaultColor())));
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.LottieAnimationView_lottie_renderMode)) {
            int i11 = R$styleable.LottieAnimationView_lottie_renderMode;
            RenderMode renderMode = RenderMode.AUTOMATIC;
            int iOrdinal = typedArrayObtainStyledAttributes.getInt(i11, renderMode.ordinal());
            if (iOrdinal >= RenderMode.values().length) {
                iOrdinal = renderMode.ordinal();
            }
            setRenderMode(RenderMode.values()[iOrdinal]);
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.LottieAnimationView_lottie_asyncUpdates)) {
            int i12 = R$styleable.LottieAnimationView_lottie_asyncUpdates;
            AsyncUpdates asyncUpdates = AsyncUpdates.AUTOMATIC;
            int iOrdinal2 = typedArrayObtainStyledAttributes.getInt(i12, asyncUpdates.ordinal());
            if (iOrdinal2 >= RenderMode.values().length) {
                iOrdinal2 = asyncUpdates.ordinal();
            }
            setAsyncUpdates(AsyncUpdates.values()[iOrdinal2]);
        }
        setIgnoreDisabledSystemAnimations(typedArrayObtainStyledAttributes.getBoolean(R$styleable.LottieAnimationView_lottie_ignoreDisabledSystemAnimations, false));
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.LottieAnimationView_lottie_useCompositionFrameRate)) {
            setUseCompositionFrameRate(typedArrayObtainStyledAttributes.getBoolean(R$styleable.LottieAnimationView_lottie_useCompositionFrameRate, false));
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void l() {
        boolean zIsAnimating = isAnimating();
        setImageDrawable(null);
        setImageDrawable(this.f16930e);
        if (zIsAnimating) {
            this.f16930e.resumeAnimation();
        }
    }

    @Deprecated
    public void loop(boolean z10) {
        this.f16930e.setRepeatCount(z10 ? -1 : 0);
    }

    public final void m(float f10, boolean z10) {
        if (z10) {
            this.f16936k.add(UserActionTaken.SET_PROGRESS);
        }
        this.f16930e.setProgress(f10);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (isInEditMode() || !this.f16934i) {
            return;
        }
        this.f16930e.playAnimation();
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        int i10;
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.f16931f = savedState.animationName;
        Set set = this.f16936k;
        UserActionTaken userActionTaken = UserActionTaken.SET_ANIMATION;
        if (!set.contains(userActionTaken) && !TextUtils.isEmpty(this.f16931f)) {
            setAnimation(this.f16931f);
        }
        this.f16932g = savedState.animationResId;
        if (!this.f16936k.contains(userActionTaken) && (i10 = this.f16932g) != 0) {
            setAnimation(i10);
        }
        if (!this.f16936k.contains(UserActionTaken.SET_PROGRESS)) {
            m(savedState.progress, false);
        }
        if (!this.f16936k.contains(UserActionTaken.PLAY_OPTION) && savedState.isAnimating) {
            playAnimation();
        }
        if (!this.f16936k.contains(UserActionTaken.SET_IMAGE_ASSETS)) {
            setImageAssetsFolder(savedState.imageAssetsFolder);
        }
        if (!this.f16936k.contains(UserActionTaken.SET_REPEAT_MODE)) {
            setRepeatMode(savedState.repeatMode);
        }
        if (this.f16936k.contains(UserActionTaken.SET_REPEAT_COUNT)) {
            return;
        }
        setRepeatCount(savedState.repeatCount);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.animationName = this.f16931f;
        savedState.animationResId = this.f16932g;
        savedState.progress = this.f16930e.getProgress();
        savedState.isAnimating = this.f16930e.E();
        savedState.imageAssetsFolder = this.f16930e.getImageAssetsFolder();
        savedState.repeatMode = this.f16930e.getRepeatMode();
        savedState.repeatCount = this.f16930e.getRepeatCount();
        return savedState;
    }

    public void pauseAnimation() {
        this.f16934i = false;
        this.f16930e.pauseAnimation();
    }

    public void playAnimation() {
        this.f16936k.add(UserActionTaken.PLAY_OPTION);
        this.f16930e.playAnimation();
    }

    public void removeAllAnimatorListeners() {
        this.f16930e.removeAllAnimatorListeners();
    }

    public void removeAllLottieOnCompositionLoadedListener() {
        this.f16937l.clear();
    }

    public void removeAllUpdateListeners() {
        this.f16930e.removeAllUpdateListeners();
    }

    public void removeAnimatorListener(Animator.AnimatorListener animatorListener) {
        this.f16930e.removeAnimatorListener(animatorListener);
    }

    public void removeAnimatorPauseListener(Animator.AnimatorPauseListener animatorPauseListener) {
        this.f16930e.removeAnimatorPauseListener(animatorPauseListener);
    }

    public boolean removeLottieOnCompositionLoadedListener(@NonNull z0 z0Var) {
        return this.f16937l.remove(z0Var);
    }

    public void removeUpdateListener(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.f16930e.removeAnimatorUpdateListener(animatorUpdateListener);
    }

    public List<c7.d> resolveKeyPath(c7.d dVar) {
        return this.f16930e.resolveKeyPath(dVar);
    }

    public void resumeAnimation() {
        this.f16936k.add(UserActionTaken.PLAY_OPTION);
        this.f16930e.resumeAnimation();
    }

    public void reverseAnimationSpeed() {
        this.f16930e.reverseAnimationSpeed();
    }

    public void setAnimation(int i10) {
        this.f16932g = i10;
        this.f16931f = null;
        setCompositionTask(j(i10));
    }

    @Deprecated
    public void setAnimationFromJson(String str) {
        setAnimationFromJson(str, null);
    }

    public void setAnimationFromUrl(String str) {
        setCompositionTask(this.f16935j ? c0.fromUrl(getContext(), str) : c0.fromUrl(getContext(), str, null));
    }

    public void setApplyingOpacityToLayersEnabled(boolean z10) {
        this.f16930e.setApplyingOpacityToLayersEnabled(z10);
    }

    public void setApplyingShadowToLayersEnabled(boolean z10) {
        this.f16930e.setApplyingShadowToLayersEnabled(z10);
    }

    public void setAsyncUpdates(AsyncUpdates asyncUpdates) {
        this.f16930e.setAsyncUpdates(asyncUpdates);
    }

    public void setCacheComposition(boolean z10) {
        this.f16935j = z10;
    }

    public void setClipTextToBoundingBox(boolean z10) {
        this.f16930e.setClipTextToBoundingBox(z10);
    }

    public void setClipToCompositionBounds(boolean z10) {
        this.f16930e.setClipToCompositionBounds(z10);
    }

    public void setComposition(@NonNull h hVar) {
        if (d.DBG) {
            Objects.toString(hVar);
        }
        this.f16930e.setCallback(this);
        this.f16933h = true;
        boolean composition = this.f16930e.setComposition(hVar);
        if (this.f16934i) {
            this.f16930e.playAnimation();
        }
        this.f16933h = false;
        if (getDrawable() != this.f16930e || composition) {
            if (!composition) {
                l();
            }
            onVisibilityChanged(this, getVisibility());
            requestLayout();
            Iterator it = this.f16937l.iterator();
            if (it.hasNext()) {
                androidx.appcompat.app.d0.a(it.next());
                throw null;
            }
        }
    }

    public void setDefaultFontFileExtension(String str) {
        this.f16930e.setDefaultFontFileExtension(str);
    }

    public void setFailureListener(x0 x0Var) {
        this.f16928c = x0Var;
    }

    public void setFallbackResource(int i10) {
        this.f16929d = i10;
    }

    public void setFontAssetDelegate(com.airbnb.lottie.a aVar) {
        this.f16930e.setFontAssetDelegate(aVar);
    }

    public void setFontMap(Map<String, Typeface> map) {
        this.f16930e.setFontMap(map);
    }

    public void setFrame(int i10) {
        this.f16930e.setFrame(i10);
    }

    @Deprecated
    public void setIgnoreDisabledSystemAnimations(boolean z10) {
        this.f16930e.setIgnoreDisabledSystemAnimations(z10);
    }

    public void setImageAssetDelegate(com.airbnb.lottie.b bVar) {
        this.f16930e.setImageAssetDelegate(bVar);
    }

    public void setImageAssetsFolder(String str) {
        this.f16930e.setImagesAssetsFolder(str);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        this.f16932g = 0;
        this.f16931f = null;
        g();
        super.setImageBitmap(bitmap);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        this.f16932g = 0;
        this.f16931f = null;
        g();
        super.setImageDrawable(drawable);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i10) {
        this.f16932g = 0;
        this.f16931f = null;
        g();
        super.setImageResource(i10);
    }

    public void setMaintainOriginalImageBounds(boolean z10) {
        this.f16930e.setMaintainOriginalImageBounds(z10);
    }

    public void setMaxFrame(int i10) {
        this.f16930e.setMaxFrame(i10);
    }

    public void setMaxProgress(float f10) {
        this.f16930e.setMaxProgress(f10);
    }

    public void setMinAndMaxFrame(String str) {
        this.f16930e.setMinAndMaxFrame(str);
    }

    public void setMinAndMaxProgress(float f10, float f11) {
        this.f16930e.setMinAndMaxProgress(f10, f11);
    }

    public void setMinFrame(int i10) {
        this.f16930e.setMinFrame(i10);
    }

    public void setMinProgress(float f10) {
        this.f16930e.setMinProgress(f10);
    }

    public void setOutlineMasksAndMattes(boolean z10) {
        this.f16930e.setOutlineMasksAndMattes(z10);
    }

    public void setPerformanceTrackingEnabled(boolean z10) {
        this.f16930e.setPerformanceTrackingEnabled(z10);
    }

    public void setProgress(float f10) {
        m(f10, true);
    }

    public void setRenderMode(RenderMode renderMode) {
        this.f16930e.setRenderMode(renderMode);
    }

    public void setRepeatCount(int i10) {
        this.f16936k.add(UserActionTaken.SET_REPEAT_COUNT);
        this.f16930e.setRepeatCount(i10);
    }

    public void setRepeatMode(int i10) {
        this.f16936k.add(UserActionTaken.SET_REPEAT_MODE);
        this.f16930e.setRepeatMode(i10);
    }

    public void setSafeMode(boolean z10) {
        this.f16930e.setSafeMode(z10);
    }

    public void setSpeed(float f10) {
        this.f16930e.setSpeed(f10);
    }

    public void setTextDelegate(h1 h1Var) {
        this.f16930e.setTextDelegate(h1Var);
    }

    public void setUseCompositionFrameRate(boolean z10) {
        this.f16930e.setUseCompositionFrameRate(z10);
    }

    @Override // android.view.View
    public void unscheduleDrawable(Drawable drawable) {
        LottieDrawable lottieDrawable;
        if (!this.f16933h && drawable == (lottieDrawable = this.f16930e) && lottieDrawable.isAnimating()) {
            pauseAnimation();
        } else if (!this.f16933h && (drawable instanceof LottieDrawable)) {
            LottieDrawable lottieDrawable2 = (LottieDrawable) drawable;
            if (lottieDrawable2.isAnimating()) {
                lottieDrawable2.pauseAnimation();
            }
        }
        super.unscheduleDrawable(drawable);
    }

    public Bitmap updateBitmap(String str, Bitmap bitmap) {
        return this.f16930e.updateBitmap(str, bitmap);
    }

    public <T> void addValueCallback(c7.d dVar, T t10, com.airbnb.lottie.value.e eVar) {
        this.f16930e.addValueCallback(dVar, t10, new a(eVar));
    }

    public void setAnimationFromJson(String str, String str2) {
        setAnimation(new ByteArrayInputStream(str.getBytes()), str2);
    }

    public void setMaxFrame(String str) {
        this.f16930e.setMaxFrame(str);
    }

    public void setMinAndMaxFrame(String str, String str2, boolean z10) {
        this.f16930e.setMinAndMaxFrame(str, str2, z10);
    }

    public void setMinFrame(String str) {
        this.f16930e.setMinFrame(str);
    }

    public void setMinAndMaxFrame(int i10, int i11) {
        this.f16930e.setMinAndMaxFrame(i10, i11);
    }

    public void setAnimation(String str) {
        this.f16931f = str;
        this.f16932g = 0;
        setCompositionTask(i(str));
    }

    public void setAnimationFromUrl(String str, String str2) {
        setCompositionTask(c0.fromUrl(getContext(), str, str2));
    }

    public void setAnimation(InputStream inputStream, String str) {
        setCompositionTask(c0.fromJsonInputStream(inputStream, str));
    }

    public void setAnimation(ZipInputStream zipInputStream, String str) {
        setCompositionTask(c0.fromZipStream(zipInputStream, str));
    }

    public LottieAnimationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f16926a = new c(this);
        this.f16927b = new b(this);
        this.f16929d = 0;
        this.f16930e = new LottieDrawable();
        this.f16933h = false;
        this.f16934i = false;
        this.f16935j = true;
        this.f16936k = new HashSet();
        this.f16937l = new HashSet();
        k(attributeSet, R$attr.lottieAnimationViewStyle);
    }

    public LottieAnimationView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f16926a = new c(this);
        this.f16927b = new b(this);
        this.f16929d = 0;
        this.f16930e = new LottieDrawable();
        this.f16933h = false;
        this.f16934i = false;
        this.f16935j = true;
        this.f16936k = new HashSet();
        this.f16937l = new HashSet();
        k(attributeSet, i10);
    }
}
