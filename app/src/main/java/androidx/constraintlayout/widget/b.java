package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Color;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.h;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.motion.widget.r;
import androidx.constraintlayout.widget.ConstraintAttribute;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Constraints;
import com.google.zxing.pdf417.PDF417Common;
import com.reown.android.pulse.model.ConnectionMethod;
import com.tapjoy.TJAdUnitConstants;
import java.io.IOException;
import java.io.Writer;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;
import net.zetetic.database.DatabaseUtils;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes3.dex */
public class b {
    public static final int BASELINE = 5;
    public static final int BOTTOM = 4;
    public static final int CHAIN_PACKED = 2;
    public static final int CHAIN_SPREAD = 0;
    public static final int CHAIN_SPREAD_INSIDE = 1;
    public static final int CIRCLE_REFERENCE = 8;
    public static final int END = 7;
    public static final int GONE = 8;
    public static final int HORIZONTAL = 0;
    public static final int HORIZONTAL_GUIDELINE = 0;
    public static final int INVISIBLE = 4;
    public static final int LEFT = 1;
    public static final int MATCH_CONSTRAINT = 0;
    public static final int MATCH_CONSTRAINT_PERCENT = 2;
    public static final int MATCH_CONSTRAINT_SPREAD = 0;
    public static final int MATCH_CONSTRAINT_WRAP = 1;
    public static final int PARENT_ID = 0;
    public static final int RIGHT = 2;
    public static final int ROTATE_LEFT_OF_PORTRATE = 4;
    public static final int ROTATE_NONE = 0;
    public static final int ROTATE_PORTRATE_OF_LEFT = 2;
    public static final int ROTATE_PORTRATE_OF_RIGHT = 1;
    public static final int ROTATE_RIGHT_OF_PORTRATE = 3;
    public static final int START = 6;
    public static final int TOP = 3;
    public static final int UNSET = -1;
    public static final int VERTICAL = 1;
    public static final int VERTICAL_GUIDELINE = 1;
    public static final int VISIBILITY_MODE_IGNORE = 1;
    public static final int VISIBILITY_MODE_NORMAL = 0;
    public static final int VISIBLE = 0;
    public static final int WRAP_CONTENT = -2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int[] f12104e = {0, 4, 8};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static SparseIntArray f12105f = new SparseIntArray();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static SparseIntArray f12106g = new SparseIntArray();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f12107a;
    public String mIdString;
    public String derivedState = "";
    public int mRotate = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public HashMap f12108b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f12109c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public HashMap f12110d = new HashMap();

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f12111a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f12112b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public C0168a f12113c;
        public final d propertySet = new d();
        public final c motion = new c();
        public final C0169b layout = new C0169b();
        public final e transform = new e();
        public HashMap<String, ConstraintAttribute> mCustomConstraints = new HashMap<>();

        /* JADX INFO: renamed from: androidx.constraintlayout.widget.b$a$a, reason: collision with other inner class name */
        public static class C0168a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int[] f12114a = new int[10];

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int[] f12115b = new int[10];

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public int f12116c = 0;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public int[] f12117d = new int[10];

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public float[] f12118e = new float[10];

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public int f12119f = 0;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public int[] f12120g = new int[5];

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            public String[] f12121h = new String[5];

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            public int f12122i = 0;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            public int[] f12123j = new int[4];

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            public boolean[] f12124k = new boolean[4];

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            public int f12125l = 0;

            public void a(int i10, float f10) {
                int i11 = this.f12119f;
                int[] iArr = this.f12117d;
                if (i11 >= iArr.length) {
                    this.f12117d = Arrays.copyOf(iArr, iArr.length * 2);
                    float[] fArr = this.f12118e;
                    this.f12118e = Arrays.copyOf(fArr, fArr.length * 2);
                }
                int[] iArr2 = this.f12117d;
                int i12 = this.f12119f;
                iArr2[i12] = i10;
                float[] fArr2 = this.f12118e;
                this.f12119f = i12 + 1;
                fArr2[i12] = f10;
            }

            public void b(int i10, int i11) {
                int i12 = this.f12116c;
                int[] iArr = this.f12114a;
                if (i12 >= iArr.length) {
                    this.f12114a = Arrays.copyOf(iArr, iArr.length * 2);
                    int[] iArr2 = this.f12115b;
                    this.f12115b = Arrays.copyOf(iArr2, iArr2.length * 2);
                }
                int[] iArr3 = this.f12114a;
                int i13 = this.f12116c;
                iArr3[i13] = i10;
                int[] iArr4 = this.f12115b;
                this.f12116c = i13 + 1;
                iArr4[i13] = i11;
            }

            public void c(int i10, String str) {
                int i11 = this.f12122i;
                int[] iArr = this.f12120g;
                if (i11 >= iArr.length) {
                    this.f12120g = Arrays.copyOf(iArr, iArr.length * 2);
                    String[] strArr = this.f12121h;
                    this.f12121h = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
                }
                int[] iArr2 = this.f12120g;
                int i12 = this.f12122i;
                iArr2[i12] = i10;
                String[] strArr2 = this.f12121h;
                this.f12122i = i12 + 1;
                strArr2[i12] = str;
            }

            public void d(int i10, boolean z10) {
                int i11 = this.f12125l;
                int[] iArr = this.f12123j;
                if (i11 >= iArr.length) {
                    this.f12123j = Arrays.copyOf(iArr, iArr.length * 2);
                    boolean[] zArr = this.f12124k;
                    this.f12124k = Arrays.copyOf(zArr, zArr.length * 2);
                }
                int[] iArr2 = this.f12123j;
                int i12 = this.f12125l;
                iArr2[i12] = i10;
                boolean[] zArr2 = this.f12124k;
                this.f12125l = i12 + 1;
                zArr2[i12] = z10;
            }

            public void e(a aVar) {
                for (int i10 = 0; i10 < this.f12116c; i10++) {
                    b.u(aVar, this.f12114a[i10], this.f12115b[i10]);
                }
                for (int i11 = 0; i11 < this.f12119f; i11++) {
                    b.t(aVar, this.f12117d[i11], this.f12118e[i11]);
                }
                for (int i12 = 0; i12 < this.f12122i; i12++) {
                    b.v(aVar, this.f12120g[i12], this.f12121h[i12]);
                }
                for (int i13 = 0; i13 < this.f12125l; i13++) {
                    b.w(aVar, this.f12123j[i13], this.f12124k[i13]);
                }
            }

            public void f(String str) {
                for (int i10 = 0; i10 < this.f12116c; i10++) {
                    int i11 = this.f12114a[i10];
                    int i12 = this.f12115b[i10];
                }
                for (int i13 = 0; i13 < this.f12119f; i13++) {
                    int i14 = this.f12117d[i13];
                    float f10 = this.f12118e[i13];
                }
                for (int i15 = 0; i15 < this.f12122i; i15++) {
                    int i16 = this.f12120g[i15];
                    String str2 = this.f12121h[i15];
                }
                for (int i17 = 0; i17 < this.f12125l; i17++) {
                    int i18 = this.f12123j[i17];
                    boolean z10 = this.f12124k[i17];
                }
            }
        }

        public void applyDelta(a aVar) {
            C0168a c0168a = this.f12113c;
            if (c0168a != null) {
                c0168a.e(aVar);
            }
        }

        public void applyTo(ConstraintLayout.b bVar) {
            C0169b c0169b = this.layout;
            bVar.leftToLeft = c0169b.leftToLeft;
            bVar.leftToRight = c0169b.leftToRight;
            bVar.rightToLeft = c0169b.rightToLeft;
            bVar.rightToRight = c0169b.rightToRight;
            bVar.topToTop = c0169b.topToTop;
            bVar.topToBottom = c0169b.topToBottom;
            bVar.bottomToTop = c0169b.bottomToTop;
            bVar.bottomToBottom = c0169b.bottomToBottom;
            bVar.baselineToBaseline = c0169b.baselineToBaseline;
            bVar.baselineToTop = c0169b.baselineToTop;
            bVar.baselineToBottom = c0169b.baselineToBottom;
            bVar.startToEnd = c0169b.startToEnd;
            bVar.startToStart = c0169b.startToStart;
            bVar.endToStart = c0169b.endToStart;
            bVar.endToEnd = c0169b.endToEnd;
            ((ViewGroup.MarginLayoutParams) bVar).leftMargin = c0169b.leftMargin;
            ((ViewGroup.MarginLayoutParams) bVar).rightMargin = c0169b.rightMargin;
            ((ViewGroup.MarginLayoutParams) bVar).topMargin = c0169b.topMargin;
            ((ViewGroup.MarginLayoutParams) bVar).bottomMargin = c0169b.bottomMargin;
            bVar.goneStartMargin = c0169b.goneStartMargin;
            bVar.goneEndMargin = c0169b.goneEndMargin;
            bVar.goneTopMargin = c0169b.goneTopMargin;
            bVar.goneBottomMargin = c0169b.goneBottomMargin;
            bVar.horizontalBias = c0169b.horizontalBias;
            bVar.verticalBias = c0169b.verticalBias;
            bVar.circleConstraint = c0169b.circleConstraint;
            bVar.circleRadius = c0169b.circleRadius;
            bVar.circleAngle = c0169b.circleAngle;
            bVar.dimensionRatio = c0169b.dimensionRatio;
            bVar.editorAbsoluteX = c0169b.editorAbsoluteX;
            bVar.editorAbsoluteY = c0169b.editorAbsoluteY;
            bVar.verticalWeight = c0169b.verticalWeight;
            bVar.horizontalWeight = c0169b.horizontalWeight;
            bVar.verticalChainStyle = c0169b.verticalChainStyle;
            bVar.horizontalChainStyle = c0169b.horizontalChainStyle;
            bVar.constrainedWidth = c0169b.constrainedWidth;
            bVar.constrainedHeight = c0169b.constrainedHeight;
            bVar.matchConstraintDefaultWidth = c0169b.widthDefault;
            bVar.matchConstraintDefaultHeight = c0169b.heightDefault;
            bVar.matchConstraintMaxWidth = c0169b.widthMax;
            bVar.matchConstraintMaxHeight = c0169b.heightMax;
            bVar.matchConstraintMinWidth = c0169b.widthMin;
            bVar.matchConstraintMinHeight = c0169b.heightMin;
            bVar.matchConstraintPercentWidth = c0169b.widthPercent;
            bVar.matchConstraintPercentHeight = c0169b.heightPercent;
            bVar.orientation = c0169b.orientation;
            bVar.guidePercent = c0169b.guidePercent;
            bVar.guideBegin = c0169b.guideBegin;
            bVar.guideEnd = c0169b.guideEnd;
            ((ViewGroup.MarginLayoutParams) bVar).width = c0169b.mWidth;
            ((ViewGroup.MarginLayoutParams) bVar).height = c0169b.mHeight;
            String str = c0169b.mConstraintTag;
            if (str != null) {
                bVar.constraintTag = str;
            }
            bVar.wrapBehaviorInParent = c0169b.mWrapBehavior;
            bVar.setMarginStart(c0169b.startMargin);
            bVar.setMarginEnd(this.layout.endMargin);
            bVar.validate();
        }

        public final void h(int i10, ConstraintLayout.b bVar) {
            this.f12111a = i10;
            C0169b c0169b = this.layout;
            c0169b.leftToLeft = bVar.leftToLeft;
            c0169b.leftToRight = bVar.leftToRight;
            c0169b.rightToLeft = bVar.rightToLeft;
            c0169b.rightToRight = bVar.rightToRight;
            c0169b.topToTop = bVar.topToTop;
            c0169b.topToBottom = bVar.topToBottom;
            c0169b.bottomToTop = bVar.bottomToTop;
            c0169b.bottomToBottom = bVar.bottomToBottom;
            c0169b.baselineToBaseline = bVar.baselineToBaseline;
            c0169b.baselineToTop = bVar.baselineToTop;
            c0169b.baselineToBottom = bVar.baselineToBottom;
            c0169b.startToEnd = bVar.startToEnd;
            c0169b.startToStart = bVar.startToStart;
            c0169b.endToStart = bVar.endToStart;
            c0169b.endToEnd = bVar.endToEnd;
            c0169b.horizontalBias = bVar.horizontalBias;
            c0169b.verticalBias = bVar.verticalBias;
            c0169b.dimensionRatio = bVar.dimensionRatio;
            c0169b.circleConstraint = bVar.circleConstraint;
            c0169b.circleRadius = bVar.circleRadius;
            c0169b.circleAngle = bVar.circleAngle;
            c0169b.editorAbsoluteX = bVar.editorAbsoluteX;
            c0169b.editorAbsoluteY = bVar.editorAbsoluteY;
            c0169b.orientation = bVar.orientation;
            c0169b.guidePercent = bVar.guidePercent;
            c0169b.guideBegin = bVar.guideBegin;
            c0169b.guideEnd = bVar.guideEnd;
            c0169b.mWidth = ((ViewGroup.MarginLayoutParams) bVar).width;
            c0169b.mHeight = ((ViewGroup.MarginLayoutParams) bVar).height;
            c0169b.leftMargin = ((ViewGroup.MarginLayoutParams) bVar).leftMargin;
            c0169b.rightMargin = ((ViewGroup.MarginLayoutParams) bVar).rightMargin;
            c0169b.topMargin = ((ViewGroup.MarginLayoutParams) bVar).topMargin;
            c0169b.bottomMargin = ((ViewGroup.MarginLayoutParams) bVar).bottomMargin;
            c0169b.baselineMargin = bVar.baselineMargin;
            c0169b.verticalWeight = bVar.verticalWeight;
            c0169b.horizontalWeight = bVar.horizontalWeight;
            c0169b.verticalChainStyle = bVar.verticalChainStyle;
            c0169b.horizontalChainStyle = bVar.horizontalChainStyle;
            c0169b.constrainedWidth = bVar.constrainedWidth;
            c0169b.constrainedHeight = bVar.constrainedHeight;
            c0169b.widthDefault = bVar.matchConstraintDefaultWidth;
            c0169b.heightDefault = bVar.matchConstraintDefaultHeight;
            c0169b.widthMax = bVar.matchConstraintMaxWidth;
            c0169b.heightMax = bVar.matchConstraintMaxHeight;
            c0169b.widthMin = bVar.matchConstraintMinWidth;
            c0169b.heightMin = bVar.matchConstraintMinHeight;
            c0169b.widthPercent = bVar.matchConstraintPercentWidth;
            c0169b.heightPercent = bVar.matchConstraintPercentHeight;
            c0169b.mConstraintTag = bVar.constraintTag;
            c0169b.goneTopMargin = bVar.goneTopMargin;
            c0169b.goneBottomMargin = bVar.goneBottomMargin;
            c0169b.goneLeftMargin = bVar.goneLeftMargin;
            c0169b.goneRightMargin = bVar.goneRightMargin;
            c0169b.goneStartMargin = bVar.goneStartMargin;
            c0169b.goneEndMargin = bVar.goneEndMargin;
            c0169b.goneBaselineMargin = bVar.goneBaselineMargin;
            c0169b.mWrapBehavior = bVar.wrapBehaviorInParent;
            c0169b.endMargin = bVar.getMarginEnd();
            this.layout.startMargin = bVar.getMarginStart();
        }

        public final void i(int i10, Constraints.a aVar) {
            h(i10, aVar);
            this.propertySet.alpha = aVar.alpha;
            e eVar = this.transform;
            eVar.rotation = aVar.rotation;
            eVar.rotationX = aVar.rotationX;
            eVar.rotationY = aVar.rotationY;
            eVar.scaleX = aVar.scaleX;
            eVar.scaleY = aVar.scaleY;
            eVar.transformPivotX = aVar.transformPivotX;
            eVar.transformPivotY = aVar.transformPivotY;
            eVar.translationX = aVar.translationX;
            eVar.translationY = aVar.translationY;
            eVar.translationZ = aVar.translationZ;
            eVar.elevation = aVar.elevation;
            eVar.applyElevation = aVar.applyElevation;
        }

        public final void j(ConstraintHelper constraintHelper, int i10, Constraints.a aVar) {
            i(i10, aVar);
            if (constraintHelper instanceof Barrier) {
                C0169b c0169b = this.layout;
                c0169b.mHelperType = 1;
                Barrier barrier = (Barrier) constraintHelper;
                c0169b.mBarrierDirection = barrier.getType();
                this.layout.mReferenceIds = barrier.getReferencedIds();
                this.layout.mBarrierMargin = barrier.getMargin();
            }
        }

        public final ConstraintAttribute k(String str, ConstraintAttribute.AttributeType attributeType) {
            if (!this.mCustomConstraints.containsKey(str)) {
                ConstraintAttribute constraintAttribute = new ConstraintAttribute(str, attributeType);
                this.mCustomConstraints.put(str, constraintAttribute);
                return constraintAttribute;
            }
            ConstraintAttribute constraintAttribute2 = this.mCustomConstraints.get(str);
            if (constraintAttribute2.getType() == attributeType) {
                return constraintAttribute2;
            }
            throw new IllegalArgumentException("ConstraintAttribute is already a " + constraintAttribute2.getType().name());
        }

        public final void l(String str, int i10) {
            k(str, ConstraintAttribute.AttributeType.COLOR_TYPE).setColorValue(i10);
        }

        public final void m(String str, float f10) {
            k(str, ConstraintAttribute.AttributeType.FLOAT_TYPE).setFloatValue(f10);
        }

        public final void n(String str, int i10) {
            k(str, ConstraintAttribute.AttributeType.INT_TYPE).setIntValue(i10);
        }

        public final void o(String str, String str2) {
            k(str, ConstraintAttribute.AttributeType.STRING_TYPE).setStringValue(str2);
        }

        public void printDelta(String str) {
            C0168a c0168a = this.f12113c;
            if (c0168a != null) {
                c0168a.f(str);
            }
        }

        /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
        public a m3803clone() {
            a aVar = new a();
            aVar.layout.copyFrom(this.layout);
            aVar.motion.copyFrom(this.motion);
            aVar.propertySet.copyFrom(this.propertySet);
            aVar.transform.copyFrom(this.transform);
            aVar.f12111a = this.f12111a;
            aVar.f12113c = this.f12113c;
            return aVar;
        }
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.b$b, reason: collision with other inner class name */
    public static class C0169b {
        public static final int UNSET = -1;
        public static final int UNSET_GONE_MARGIN = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static SparseIntArray f12126a;
        public String mConstraintTag;
        public int mHeight;
        public String mReferenceIdString;
        public int[] mReferenceIds;
        public int mWidth;
        public boolean mIsGuideline = false;
        public boolean mApply = false;
        public boolean mOverride = false;
        public int guideBegin = -1;
        public int guideEnd = -1;
        public float guidePercent = -1.0f;
        public boolean guidelineUseRtl = true;
        public int leftToLeft = -1;
        public int leftToRight = -1;
        public int rightToLeft = -1;
        public int rightToRight = -1;
        public int topToTop = -1;
        public int topToBottom = -1;
        public int bottomToTop = -1;
        public int bottomToBottom = -1;
        public int baselineToBaseline = -1;
        public int baselineToTop = -1;
        public int baselineToBottom = -1;
        public int startToEnd = -1;
        public int startToStart = -1;
        public int endToStart = -1;
        public int endToEnd = -1;
        public float horizontalBias = 0.5f;
        public float verticalBias = 0.5f;
        public String dimensionRatio = null;
        public int circleConstraint = -1;
        public int circleRadius = 0;
        public float circleAngle = 0.0f;
        public int editorAbsoluteX = -1;
        public int editorAbsoluteY = -1;
        public int orientation = -1;
        public int leftMargin = 0;
        public int rightMargin = 0;
        public int topMargin = 0;
        public int bottomMargin = 0;
        public int endMargin = 0;
        public int startMargin = 0;
        public int baselineMargin = 0;
        public int goneLeftMargin = Integer.MIN_VALUE;
        public int goneTopMargin = Integer.MIN_VALUE;
        public int goneRightMargin = Integer.MIN_VALUE;
        public int goneBottomMargin = Integer.MIN_VALUE;
        public int goneEndMargin = Integer.MIN_VALUE;
        public int goneStartMargin = Integer.MIN_VALUE;
        public int goneBaselineMargin = Integer.MIN_VALUE;
        public float verticalWeight = -1.0f;
        public float horizontalWeight = -1.0f;
        public int horizontalChainStyle = 0;
        public int verticalChainStyle = 0;
        public int widthDefault = 0;
        public int heightDefault = 0;
        public int widthMax = 0;
        public int heightMax = 0;
        public int widthMin = 0;
        public int heightMin = 0;
        public float widthPercent = 1.0f;
        public float heightPercent = 1.0f;
        public int mBarrierDirection = -1;
        public int mBarrierMargin = 0;
        public int mHelperType = -1;
        public boolean constrainedWidth = false;
        public boolean constrainedHeight = false;
        public boolean mBarrierAllowsGoneWidgets = true;
        public int mWrapBehavior = 0;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f12126a = sparseIntArray;
            sparseIntArray.append(R$styleable.Layout_layout_constraintLeft_toLeftOf, 24);
            f12126a.append(R$styleable.Layout_layout_constraintLeft_toRightOf, 25);
            f12126a.append(R$styleable.Layout_layout_constraintRight_toLeftOf, 28);
            f12126a.append(R$styleable.Layout_layout_constraintRight_toRightOf, 29);
            f12126a.append(R$styleable.Layout_layout_constraintTop_toTopOf, 35);
            f12126a.append(R$styleable.Layout_layout_constraintTop_toBottomOf, 34);
            f12126a.append(R$styleable.Layout_layout_constraintBottom_toTopOf, 4);
            f12126a.append(R$styleable.Layout_layout_constraintBottom_toBottomOf, 3);
            f12126a.append(R$styleable.Layout_layout_constraintBaseline_toBaselineOf, 1);
            f12126a.append(R$styleable.Layout_layout_editor_absoluteX, 6);
            f12126a.append(R$styleable.Layout_layout_editor_absoluteY, 7);
            f12126a.append(R$styleable.Layout_layout_constraintGuide_begin, 17);
            f12126a.append(R$styleable.Layout_layout_constraintGuide_end, 18);
            f12126a.append(R$styleable.Layout_layout_constraintGuide_percent, 19);
            f12126a.append(R$styleable.Layout_guidelineUseRtl, 90);
            f12126a.append(R$styleable.Layout_android_orientation, 26);
            f12126a.append(R$styleable.Layout_layout_constraintStart_toEndOf, 31);
            f12126a.append(R$styleable.Layout_layout_constraintStart_toStartOf, 32);
            f12126a.append(R$styleable.Layout_layout_constraintEnd_toStartOf, 10);
            f12126a.append(R$styleable.Layout_layout_constraintEnd_toEndOf, 9);
            f12126a.append(R$styleable.Layout_layout_goneMarginLeft, 13);
            f12126a.append(R$styleable.Layout_layout_goneMarginTop, 16);
            f12126a.append(R$styleable.Layout_layout_goneMarginRight, 14);
            f12126a.append(R$styleable.Layout_layout_goneMarginBottom, 11);
            f12126a.append(R$styleable.Layout_layout_goneMarginStart, 15);
            f12126a.append(R$styleable.Layout_layout_goneMarginEnd, 12);
            f12126a.append(R$styleable.Layout_layout_constraintVertical_weight, 38);
            f12126a.append(R$styleable.Layout_layout_constraintHorizontal_weight, 37);
            f12126a.append(R$styleable.Layout_layout_constraintHorizontal_chainStyle, 39);
            f12126a.append(R$styleable.Layout_layout_constraintVertical_chainStyle, 40);
            f12126a.append(R$styleable.Layout_layout_constraintHorizontal_bias, 20);
            f12126a.append(R$styleable.Layout_layout_constraintVertical_bias, 36);
            f12126a.append(R$styleable.Layout_layout_constraintDimensionRatio, 5);
            f12126a.append(R$styleable.Layout_layout_constraintLeft_creator, 91);
            f12126a.append(R$styleable.Layout_layout_constraintTop_creator, 91);
            f12126a.append(R$styleable.Layout_layout_constraintRight_creator, 91);
            f12126a.append(R$styleable.Layout_layout_constraintBottom_creator, 91);
            f12126a.append(R$styleable.Layout_layout_constraintBaseline_creator, 91);
            f12126a.append(R$styleable.Layout_android_layout_marginLeft, 23);
            f12126a.append(R$styleable.Layout_android_layout_marginRight, 27);
            f12126a.append(R$styleable.Layout_android_layout_marginStart, 30);
            f12126a.append(R$styleable.Layout_android_layout_marginEnd, 8);
            f12126a.append(R$styleable.Layout_android_layout_marginTop, 33);
            f12126a.append(R$styleable.Layout_android_layout_marginBottom, 2);
            f12126a.append(R$styleable.Layout_android_layout_width, 22);
            f12126a.append(R$styleable.Layout_android_layout_height, 21);
            f12126a.append(R$styleable.Layout_layout_constraintWidth, 41);
            f12126a.append(R$styleable.Layout_layout_constraintHeight, 42);
            f12126a.append(R$styleable.Layout_layout_constrainedWidth, 41);
            f12126a.append(R$styleable.Layout_layout_constrainedHeight, 42);
            f12126a.append(R$styleable.Layout_layout_wrapBehaviorInParent, 76);
            f12126a.append(R$styleable.Layout_layout_constraintCircle, 61);
            f12126a.append(R$styleable.Layout_layout_constraintCircleRadius, 62);
            f12126a.append(R$styleable.Layout_layout_constraintCircleAngle, 63);
            f12126a.append(R$styleable.Layout_layout_constraintWidth_percent, 69);
            f12126a.append(R$styleable.Layout_layout_constraintHeight_percent, 70);
            f12126a.append(R$styleable.Layout_chainUseRtl, 71);
            f12126a.append(R$styleable.Layout_barrierDirection, 72);
            f12126a.append(R$styleable.Layout_barrierMargin, 73);
            f12126a.append(R$styleable.Layout_constraint_referenced_ids, 74);
            f12126a.append(R$styleable.Layout_barrierAllowsGoneWidgets, 75);
        }

        public void a(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.Layout);
            this.mApply = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                int i11 = f12126a.get(index);
                switch (i11) {
                    case 1:
                        this.baselineToBaseline = b.n(typedArrayObtainStyledAttributes, index, this.baselineToBaseline);
                        break;
                    case 2:
                        this.bottomMargin = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.bottomMargin);
                        break;
                    case 3:
                        this.bottomToBottom = b.n(typedArrayObtainStyledAttributes, index, this.bottomToBottom);
                        break;
                    case 4:
                        this.bottomToTop = b.n(typedArrayObtainStyledAttributes, index, this.bottomToTop);
                        break;
                    case 5:
                        this.dimensionRatio = typedArrayObtainStyledAttributes.getString(index);
                        break;
                    case 6:
                        this.editorAbsoluteX = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.editorAbsoluteX);
                        break;
                    case 7:
                        this.editorAbsoluteY = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.editorAbsoluteY);
                        break;
                    case 8:
                        this.endMargin = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.endMargin);
                        break;
                    case 9:
                        this.endToEnd = b.n(typedArrayObtainStyledAttributes, index, this.endToEnd);
                        break;
                    case 10:
                        this.endToStart = b.n(typedArrayObtainStyledAttributes, index, this.endToStart);
                        break;
                    case 11:
                        this.goneBottomMargin = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.goneBottomMargin);
                        break;
                    case 12:
                        this.goneEndMargin = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.goneEndMargin);
                        break;
                    case 13:
                        this.goneLeftMargin = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.goneLeftMargin);
                        break;
                    case 14:
                        this.goneRightMargin = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.goneRightMargin);
                        break;
                    case 15:
                        this.goneStartMargin = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.goneStartMargin);
                        break;
                    case 16:
                        this.goneTopMargin = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.goneTopMargin);
                        break;
                    case 17:
                        this.guideBegin = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.guideBegin);
                        break;
                    case 18:
                        this.guideEnd = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.guideEnd);
                        break;
                    case 19:
                        this.guidePercent = typedArrayObtainStyledAttributes.getFloat(index, this.guidePercent);
                        break;
                    case 20:
                        this.horizontalBias = typedArrayObtainStyledAttributes.getFloat(index, this.horizontalBias);
                        break;
                    case 21:
                        this.mHeight = typedArrayObtainStyledAttributes.getLayoutDimension(index, this.mHeight);
                        break;
                    case 22:
                        this.mWidth = typedArrayObtainStyledAttributes.getLayoutDimension(index, this.mWidth);
                        break;
                    case 23:
                        this.leftMargin = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.leftMargin);
                        break;
                    case 24:
                        this.leftToLeft = b.n(typedArrayObtainStyledAttributes, index, this.leftToLeft);
                        break;
                    case 25:
                        this.leftToRight = b.n(typedArrayObtainStyledAttributes, index, this.leftToRight);
                        break;
                    case 26:
                        this.orientation = typedArrayObtainStyledAttributes.getInt(index, this.orientation);
                        break;
                    case 27:
                        this.rightMargin = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.rightMargin);
                        break;
                    case 28:
                        this.rightToLeft = b.n(typedArrayObtainStyledAttributes, index, this.rightToLeft);
                        break;
                    case ConstraintLayout.b.a.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
                        this.rightToRight = b.n(typedArrayObtainStyledAttributes, index, this.rightToRight);
                        break;
                    case 30:
                        this.startMargin = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.startMargin);
                        break;
                    case 31:
                        this.startToEnd = b.n(typedArrayObtainStyledAttributes, index, this.startToEnd);
                        break;
                    case 32:
                        this.startToStart = b.n(typedArrayObtainStyledAttributes, index, this.startToStart);
                        break;
                    case 33:
                        this.topMargin = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.topMargin);
                        break;
                    case 34:
                        this.topToBottom = b.n(typedArrayObtainStyledAttributes, index, this.topToBottom);
                        break;
                    case 35:
                        this.topToTop = b.n(typedArrayObtainStyledAttributes, index, this.topToTop);
                        break;
                    case 36:
                        this.verticalBias = typedArrayObtainStyledAttributes.getFloat(index, this.verticalBias);
                        break;
                    case 37:
                        this.horizontalWeight = typedArrayObtainStyledAttributes.getFloat(index, this.horizontalWeight);
                        break;
                    case 38:
                        this.verticalWeight = typedArrayObtainStyledAttributes.getFloat(index, this.verticalWeight);
                        break;
                    case 39:
                        this.horizontalChainStyle = typedArrayObtainStyledAttributes.getInt(index, this.horizontalChainStyle);
                        break;
                    case 40:
                        this.verticalChainStyle = typedArrayObtainStyledAttributes.getInt(index, this.verticalChainStyle);
                        break;
                    case 41:
                        b.o(this, typedArrayObtainStyledAttributes, index, 0);
                        break;
                    case 42:
                        b.o(this, typedArrayObtainStyledAttributes, index, 1);
                        break;
                    default:
                        switch (i11) {
                            case LockFreeTaskQueueCore.CLOSED_SHIFT /* 61 */:
                                this.circleConstraint = b.n(typedArrayObtainStyledAttributes, index, this.circleConstraint);
                                break;
                            case 62:
                                this.circleRadius = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.circleRadius);
                                break;
                            case 63:
                                this.circleAngle = typedArrayObtainStyledAttributes.getFloat(index, this.circleAngle);
                                break;
                            default:
                                switch (i11) {
                                    case 69:
                                        this.widthPercent = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                                        break;
                                    case 70:
                                        this.heightPercent = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                                        break;
                                    case 71:
                                        Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                                        break;
                                    case 72:
                                        this.mBarrierDirection = typedArrayObtainStyledAttributes.getInt(index, this.mBarrierDirection);
                                        break;
                                    case 73:
                                        this.mBarrierMargin = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.mBarrierMargin);
                                        break;
                                    case 74:
                                        this.mReferenceIdString = typedArrayObtainStyledAttributes.getString(index);
                                        break;
                                    case 75:
                                        this.mBarrierAllowsGoneWidgets = typedArrayObtainStyledAttributes.getBoolean(index, this.mBarrierAllowsGoneWidgets);
                                        break;
                                    case 76:
                                        this.mWrapBehavior = typedArrayObtainStyledAttributes.getInt(index, this.mWrapBehavior);
                                        break;
                                    case IjkMediaMeta.FF_PROFILE_H264_MAIN /* 77 */:
                                        this.baselineToTop = b.n(typedArrayObtainStyledAttributes, index, this.baselineToTop);
                                        break;
                                    case 78:
                                        this.baselineToBottom = b.n(typedArrayObtainStyledAttributes, index, this.baselineToBottom);
                                        break;
                                    case 79:
                                        this.goneBaselineMargin = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.goneBaselineMargin);
                                        break;
                                    case 80:
                                        this.baselineMargin = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.baselineMargin);
                                        break;
                                    case 81:
                                        this.widthDefault = typedArrayObtainStyledAttributes.getInt(index, this.widthDefault);
                                        break;
                                    case 82:
                                        this.heightDefault = typedArrayObtainStyledAttributes.getInt(index, this.heightDefault);
                                        break;
                                    case 83:
                                        this.heightMax = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.heightMax);
                                        break;
                                    case 84:
                                        this.widthMax = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.widthMax);
                                        break;
                                    case 85:
                                        this.heightMin = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.heightMin);
                                        break;
                                    case 86:
                                        this.widthMin = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.widthMin);
                                        break;
                                    case 87:
                                        this.constrainedWidth = typedArrayObtainStyledAttributes.getBoolean(index, this.constrainedWidth);
                                        break;
                                    case IjkMediaMeta.FF_PROFILE_H264_EXTENDED /* 88 */:
                                        this.constrainedHeight = typedArrayObtainStyledAttributes.getBoolean(index, this.constrainedHeight);
                                        break;
                                    case 89:
                                        this.mConstraintTag = typedArrayObtainStyledAttributes.getString(index);
                                        break;
                                    case PDF417Common.MAX_ROWS_IN_BARCODE /* 90 */:
                                        this.guidelineUseRtl = typedArrayObtainStyledAttributes.getBoolean(index, this.guidelineUseRtl);
                                        break;
                                    case 91:
                                        Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index) + "   " + f12126a.get(index));
                                        break;
                                    default:
                                        Log.w("ConstraintSet", "Unknown attribute 0x" + Integer.toHexString(index) + "   " + f12126a.get(index));
                                        break;
                                }
                                break;
                        }
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        public void copyFrom(C0169b c0169b) {
            this.mIsGuideline = c0169b.mIsGuideline;
            this.mWidth = c0169b.mWidth;
            this.mApply = c0169b.mApply;
            this.mHeight = c0169b.mHeight;
            this.guideBegin = c0169b.guideBegin;
            this.guideEnd = c0169b.guideEnd;
            this.guidePercent = c0169b.guidePercent;
            this.guidelineUseRtl = c0169b.guidelineUseRtl;
            this.leftToLeft = c0169b.leftToLeft;
            this.leftToRight = c0169b.leftToRight;
            this.rightToLeft = c0169b.rightToLeft;
            this.rightToRight = c0169b.rightToRight;
            this.topToTop = c0169b.topToTop;
            this.topToBottom = c0169b.topToBottom;
            this.bottomToTop = c0169b.bottomToTop;
            this.bottomToBottom = c0169b.bottomToBottom;
            this.baselineToBaseline = c0169b.baselineToBaseline;
            this.baselineToTop = c0169b.baselineToTop;
            this.baselineToBottom = c0169b.baselineToBottom;
            this.startToEnd = c0169b.startToEnd;
            this.startToStart = c0169b.startToStart;
            this.endToStart = c0169b.endToStart;
            this.endToEnd = c0169b.endToEnd;
            this.horizontalBias = c0169b.horizontalBias;
            this.verticalBias = c0169b.verticalBias;
            this.dimensionRatio = c0169b.dimensionRatio;
            this.circleConstraint = c0169b.circleConstraint;
            this.circleRadius = c0169b.circleRadius;
            this.circleAngle = c0169b.circleAngle;
            this.editorAbsoluteX = c0169b.editorAbsoluteX;
            this.editorAbsoluteY = c0169b.editorAbsoluteY;
            this.orientation = c0169b.orientation;
            this.leftMargin = c0169b.leftMargin;
            this.rightMargin = c0169b.rightMargin;
            this.topMargin = c0169b.topMargin;
            this.bottomMargin = c0169b.bottomMargin;
            this.endMargin = c0169b.endMargin;
            this.startMargin = c0169b.startMargin;
            this.baselineMargin = c0169b.baselineMargin;
            this.goneLeftMargin = c0169b.goneLeftMargin;
            this.goneTopMargin = c0169b.goneTopMargin;
            this.goneRightMargin = c0169b.goneRightMargin;
            this.goneBottomMargin = c0169b.goneBottomMargin;
            this.goneEndMargin = c0169b.goneEndMargin;
            this.goneStartMargin = c0169b.goneStartMargin;
            this.goneBaselineMargin = c0169b.goneBaselineMargin;
            this.verticalWeight = c0169b.verticalWeight;
            this.horizontalWeight = c0169b.horizontalWeight;
            this.horizontalChainStyle = c0169b.horizontalChainStyle;
            this.verticalChainStyle = c0169b.verticalChainStyle;
            this.widthDefault = c0169b.widthDefault;
            this.heightDefault = c0169b.heightDefault;
            this.widthMax = c0169b.widthMax;
            this.heightMax = c0169b.heightMax;
            this.widthMin = c0169b.widthMin;
            this.heightMin = c0169b.heightMin;
            this.widthPercent = c0169b.widthPercent;
            this.heightPercent = c0169b.heightPercent;
            this.mBarrierDirection = c0169b.mBarrierDirection;
            this.mBarrierMargin = c0169b.mBarrierMargin;
            this.mHelperType = c0169b.mHelperType;
            this.mConstraintTag = c0169b.mConstraintTag;
            int[] iArr = c0169b.mReferenceIds;
            if (iArr == null || c0169b.mReferenceIdString != null) {
                this.mReferenceIds = null;
            } else {
                this.mReferenceIds = Arrays.copyOf(iArr, iArr.length);
            }
            this.mReferenceIdString = c0169b.mReferenceIdString;
            this.constrainedWidth = c0169b.constrainedWidth;
            this.constrainedHeight = c0169b.constrainedHeight;
            this.mBarrierAllowsGoneWidgets = c0169b.mBarrierAllowsGoneWidgets;
            this.mWrapBehavior = c0169b.mWrapBehavior;
        }

        public void dump(r rVar, StringBuilder sb2) {
            Field[] declaredFields = getClass().getDeclaredFields();
            sb2.append(he.f.LINE_SEPARATOR_UNIX);
            for (Field field : declaredFields) {
                String name = field.getName();
                if (!Modifier.isStatic(field.getModifiers())) {
                    try {
                        Object obj = field.get(this);
                        Class<?> type = field.getType();
                        if (type == Integer.TYPE) {
                            Integer num = (Integer) obj;
                            if (num.intValue() != -1) {
                                Object objLookUpConstraintName = rVar.lookUpConstraintName(num.intValue());
                                sb2.append("    ");
                                sb2.append(name);
                                sb2.append(" = \"");
                                sb2.append(objLookUpConstraintName == null ? num : objLookUpConstraintName);
                                sb2.append("\"\n");
                            }
                        } else if (type == Float.TYPE) {
                            Float f10 = (Float) obj;
                            if (f10.floatValue() != -1.0f) {
                                sb2.append("    ");
                                sb2.append(name);
                                sb2.append(" = \"");
                                sb2.append(f10);
                                sb2.append("\"\n");
                            }
                        }
                    } catch (IllegalAccessException e10) {
                        e10.printStackTrace();
                    }
                }
            }
        }
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static SparseIntArray f12127a;
        public boolean mApply = false;
        public int mAnimateRelativeTo = -1;
        public int mAnimateCircleAngleTo = 0;
        public String mTransitionEasing = null;
        public int mPathMotionArc = -1;
        public int mDrawPath = 0;
        public float mMotionStagger = Float.NaN;
        public int mPolarRelativeTo = -1;
        public float mPathRotate = Float.NaN;
        public float mQuantizeMotionPhase = Float.NaN;
        public int mQuantizeMotionSteps = -1;
        public String mQuantizeInterpolatorString = null;
        public int mQuantizeInterpolatorType = -3;
        public int mQuantizeInterpolatorID = -1;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f12127a = sparseIntArray;
            sparseIntArray.append(R$styleable.Motion_motionPathRotate, 1);
            f12127a.append(R$styleable.Motion_pathMotionArc, 2);
            f12127a.append(R$styleable.Motion_transitionEasing, 3);
            f12127a.append(R$styleable.Motion_drawPath, 4);
            f12127a.append(R$styleable.Motion_animateRelativeTo, 5);
            f12127a.append(R$styleable.Motion_animateCircleAngleTo, 6);
            f12127a.append(R$styleable.Motion_motionStagger, 7);
            f12127a.append(R$styleable.Motion_quantizeMotionSteps, 8);
            f12127a.append(R$styleable.Motion_quantizeMotionPhase, 9);
            f12127a.append(R$styleable.Motion_quantizeMotionInterpolator, 10);
        }

        public void a(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.Motion);
            this.mApply = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                switch (f12127a.get(index)) {
                    case 1:
                        this.mPathRotate = typedArrayObtainStyledAttributes.getFloat(index, this.mPathRotate);
                        break;
                    case 2:
                        this.mPathMotionArc = typedArrayObtainStyledAttributes.getInt(index, this.mPathMotionArc);
                        break;
                    case 3:
                        if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                            this.mTransitionEasing = typedArrayObtainStyledAttributes.getString(index);
                        } else {
                            this.mTransitionEasing = androidx.constraintlayout.core.motion.utils.d.NAMED_EASING[typedArrayObtainStyledAttributes.getInteger(index, 0)];
                        }
                        break;
                    case 4:
                        this.mDrawPath = typedArrayObtainStyledAttributes.getInt(index, 0);
                        break;
                    case 5:
                        this.mAnimateRelativeTo = b.n(typedArrayObtainStyledAttributes, index, this.mAnimateRelativeTo);
                        break;
                    case 6:
                        this.mAnimateCircleAngleTo = typedArrayObtainStyledAttributes.getInteger(index, this.mAnimateCircleAngleTo);
                        break;
                    case 7:
                        this.mMotionStagger = typedArrayObtainStyledAttributes.getFloat(index, this.mMotionStagger);
                        break;
                    case 8:
                        this.mQuantizeMotionSteps = typedArrayObtainStyledAttributes.getInteger(index, this.mQuantizeMotionSteps);
                        break;
                    case 9:
                        this.mQuantizeMotionPhase = typedArrayObtainStyledAttributes.getFloat(index, this.mQuantizeMotionPhase);
                        break;
                    case 10:
                        int i11 = typedArrayObtainStyledAttributes.peekValue(index).type;
                        if (i11 == 1) {
                            int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                            this.mQuantizeInterpolatorID = resourceId;
                            if (resourceId != -1) {
                                this.mQuantizeInterpolatorType = -2;
                            }
                        } else if (i11 == 3) {
                            String string = typedArrayObtainStyledAttributes.getString(index);
                            this.mQuantizeInterpolatorString = string;
                            if (string.indexOf("/") > 0) {
                                this.mQuantizeInterpolatorID = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                                this.mQuantizeInterpolatorType = -2;
                            } else {
                                this.mQuantizeInterpolatorType = -1;
                            }
                        } else {
                            this.mQuantizeInterpolatorType = typedArrayObtainStyledAttributes.getInteger(index, this.mQuantizeInterpolatorID);
                        }
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        public void copyFrom(c cVar) {
            this.mApply = cVar.mApply;
            this.mAnimateRelativeTo = cVar.mAnimateRelativeTo;
            this.mTransitionEasing = cVar.mTransitionEasing;
            this.mPathMotionArc = cVar.mPathMotionArc;
            this.mDrawPath = cVar.mDrawPath;
            this.mPathRotate = cVar.mPathRotate;
            this.mMotionStagger = cVar.mMotionStagger;
            this.mPolarRelativeTo = cVar.mPolarRelativeTo;
        }
    }

    public static class d {
        public boolean mApply = false;
        public int visibility = 0;
        public int mVisibilityMode = 0;
        public float alpha = 1.0f;
        public float mProgress = Float.NaN;

        public void a(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.PropertySet);
            this.mApply = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == R$styleable.PropertySet_android_alpha) {
                    this.alpha = typedArrayObtainStyledAttributes.getFloat(index, this.alpha);
                } else if (index == R$styleable.PropertySet_android_visibility) {
                    this.visibility = typedArrayObtainStyledAttributes.getInt(index, this.visibility);
                    this.visibility = b.f12104e[this.visibility];
                } else if (index == R$styleable.PropertySet_visibilityMode) {
                    this.mVisibilityMode = typedArrayObtainStyledAttributes.getInt(index, this.mVisibilityMode);
                } else if (index == R$styleable.PropertySet_motionProgress) {
                    this.mProgress = typedArrayObtainStyledAttributes.getFloat(index, this.mProgress);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        public void copyFrom(d dVar) {
            this.mApply = dVar.mApply;
            this.visibility = dVar.visibility;
            this.alpha = dVar.alpha;
            this.mProgress = dVar.mProgress;
            this.mVisibilityMode = dVar.mVisibilityMode;
        }
    }

    public static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static SparseIntArray f12128a;
        public boolean mApply = false;
        public float rotation = 0.0f;
        public float rotationX = 0.0f;
        public float rotationY = 0.0f;
        public float scaleX = 1.0f;
        public float scaleY = 1.0f;
        public float transformPivotX = Float.NaN;
        public float transformPivotY = Float.NaN;
        public int transformPivotTarget = -1;
        public float translationX = 0.0f;
        public float translationY = 0.0f;
        public float translationZ = 0.0f;
        public boolean applyElevation = false;
        public float elevation = 0.0f;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f12128a = sparseIntArray;
            sparseIntArray.append(R$styleable.Transform_android_rotation, 1);
            f12128a.append(R$styleable.Transform_android_rotationX, 2);
            f12128a.append(R$styleable.Transform_android_rotationY, 3);
            f12128a.append(R$styleable.Transform_android_scaleX, 4);
            f12128a.append(R$styleable.Transform_android_scaleY, 5);
            f12128a.append(R$styleable.Transform_android_transformPivotX, 6);
            f12128a.append(R$styleable.Transform_android_transformPivotY, 7);
            f12128a.append(R$styleable.Transform_android_translationX, 8);
            f12128a.append(R$styleable.Transform_android_translationY, 9);
            f12128a.append(R$styleable.Transform_android_translationZ, 10);
            f12128a.append(R$styleable.Transform_android_elevation, 11);
            f12128a.append(R$styleable.Transform_transformPivotTarget, 12);
        }

        public void a(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.Transform);
            this.mApply = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                switch (f12128a.get(index)) {
                    case 1:
                        this.rotation = typedArrayObtainStyledAttributes.getFloat(index, this.rotation);
                        break;
                    case 2:
                        this.rotationX = typedArrayObtainStyledAttributes.getFloat(index, this.rotationX);
                        break;
                    case 3:
                        this.rotationY = typedArrayObtainStyledAttributes.getFloat(index, this.rotationY);
                        break;
                    case 4:
                        this.scaleX = typedArrayObtainStyledAttributes.getFloat(index, this.scaleX);
                        break;
                    case 5:
                        this.scaleY = typedArrayObtainStyledAttributes.getFloat(index, this.scaleY);
                        break;
                    case 6:
                        this.transformPivotX = typedArrayObtainStyledAttributes.getDimension(index, this.transformPivotX);
                        break;
                    case 7:
                        this.transformPivotY = typedArrayObtainStyledAttributes.getDimension(index, this.transformPivotY);
                        break;
                    case 8:
                        this.translationX = typedArrayObtainStyledAttributes.getDimension(index, this.translationX);
                        break;
                    case 9:
                        this.translationY = typedArrayObtainStyledAttributes.getDimension(index, this.translationY);
                        break;
                    case 10:
                        this.translationZ = typedArrayObtainStyledAttributes.getDimension(index, this.translationZ);
                        break;
                    case 11:
                        this.applyElevation = true;
                        this.elevation = typedArrayObtainStyledAttributes.getDimension(index, this.elevation);
                        break;
                    case 12:
                        this.transformPivotTarget = b.n(typedArrayObtainStyledAttributes, index, this.transformPivotTarget);
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        public void copyFrom(e eVar) {
            this.mApply = eVar.mApply;
            this.rotation = eVar.rotation;
            this.rotationX = eVar.rotationX;
            this.rotationY = eVar.rotationY;
            this.scaleX = eVar.scaleX;
            this.scaleY = eVar.scaleY;
            this.transformPivotX = eVar.transformPivotX;
            this.transformPivotY = eVar.transformPivotY;
            this.transformPivotTarget = eVar.transformPivotTarget;
            this.translationX = eVar.translationX;
            this.translationY = eVar.translationY;
            this.translationZ = eVar.translationZ;
            this.applyElevation = eVar.applyElevation;
            this.elevation = eVar.elevation;
        }
    }

    public class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Writer f12129a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public ConstraintLayout f12130b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Context f12131c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f12132d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f12133e = 0;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final String f12134f = "'left'";

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final String f12135g = "'right'";

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final String f12136h = "'baseline'";

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final String f12137i = "'bottom'";

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final String f12138j = "'top'";

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final String f12139k = "'start'";

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public final String f12140l = "'end'";

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public HashMap f12141m = new HashMap();

        public f(Writer writer, ConstraintLayout constraintLayout, int i10) {
            this.f12129a = writer;
            this.f12130b = constraintLayout;
            this.f12131c = constraintLayout.getContext();
            this.f12132d = i10;
        }

        public String a(int i10) {
            if (this.f12141m.containsKey(Integer.valueOf(i10))) {
                return "'" + ((String) this.f12141m.get(Integer.valueOf(i10))) + "'";
            }
            if (i10 == 0) {
                return "'parent'";
            }
            String strB = b(i10);
            this.f12141m.put(Integer.valueOf(i10), strB);
            return "'" + strB + "'";
        }

        public String b(int i10) {
            try {
                if (i10 != -1) {
                    return this.f12131c.getResources().getResourceEntryName(i10);
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append("unknown");
                int i11 = this.f12133e + 1;
                this.f12133e = i11;
                sb2.append(i11);
                return sb2.toString();
            } catch (Exception unused) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append("unknown");
                int i12 = this.f12133e + 1;
                this.f12133e = i12;
                sb3.append(i12);
                return sb3.toString();
            }
        }

        public void c(int i10, float f10, int i11) throws IOException {
            if (i10 == -1) {
                return;
            }
            this.f12129a.write("       circle");
            this.f12129a.write(":[");
            this.f12129a.write(a(i10));
            this.f12129a.write(", " + f10);
            this.f12129a.write(i11 + "]");
        }

        public void d(String str, int i10, String str2, int i11, int i12) throws IOException {
            if (i10 == -1) {
                return;
            }
            this.f12129a.write("       " + str);
            this.f12129a.write(":[");
            this.f12129a.write(a(i10));
            this.f12129a.write(" , ");
            this.f12129a.write(str2);
            if (i11 != 0) {
                this.f12129a.write(" , " + i11);
            }
            this.f12129a.write("],\n");
        }

        public final void e(String str, int i10, int i11, float f10, int i12, int i13, boolean z10) throws IOException {
            if (i10 != 0) {
                if (i10 == -2) {
                    this.f12129a.write("       " + str + ": 'wrap'\n");
                    return;
                }
                if (i10 == -1) {
                    this.f12129a.write("       " + str + ": 'parent'\n");
                    return;
                }
                this.f12129a.write("       " + str + ": " + i10 + ",\n");
                return;
            }
            if (i13 == -1 && i12 == -1) {
                if (i11 == 1) {
                    this.f12129a.write("       " + str + ": '???????????',\n");
                    return;
                }
                if (i11 != 2) {
                    return;
                }
                this.f12129a.write("       " + str + ": '" + f10 + "%',\n");
                return;
            }
            if (i11 == 0) {
                this.f12129a.write("       " + str + ": {'spread' ," + i12 + ", " + i13 + "}\n");
                return;
            }
            if (i11 == 1) {
                this.f12129a.write("       " + str + ": {'wrap' ," + i12 + ", " + i13 + "}\n");
                return;
            }
            if (i11 != 2) {
                return;
            }
            this.f12129a.write("       " + str + ": {'" + f10 + "'% ," + i12 + ", " + i13 + "}\n");
        }

        public final void f(int i10, int i11, int i12, float f10) {
        }

        public void g() throws IOException {
            this.f12129a.write("\n'ConstraintSet':{\n");
            for (Integer num : b.this.f12110d.keySet()) {
                a aVar = (a) b.this.f12110d.get(num);
                String strA = a(num.intValue());
                this.f12129a.write(strA + ":{\n");
                C0169b c0169b = aVar.layout;
                e("height", c0169b.mHeight, c0169b.heightDefault, c0169b.heightPercent, c0169b.heightMin, c0169b.heightMax, c0169b.constrainedHeight);
                e("width", c0169b.mWidth, c0169b.widthDefault, c0169b.widthPercent, c0169b.widthMin, c0169b.widthMax, c0169b.constrainedWidth);
                d("'left'", c0169b.leftToLeft, "'left'", c0169b.leftMargin, c0169b.goneLeftMargin);
                d("'left'", c0169b.leftToRight, "'right'", c0169b.leftMargin, c0169b.goneLeftMargin);
                d("'right'", c0169b.rightToLeft, "'left'", c0169b.rightMargin, c0169b.goneRightMargin);
                d("'right'", c0169b.rightToRight, "'right'", c0169b.rightMargin, c0169b.goneRightMargin);
                d("'baseline'", c0169b.baselineToBaseline, "'baseline'", -1, c0169b.goneBaselineMargin);
                d("'baseline'", c0169b.baselineToTop, "'top'", -1, c0169b.goneBaselineMargin);
                d("'baseline'", c0169b.baselineToBottom, "'bottom'", -1, c0169b.goneBaselineMargin);
                d("'top'", c0169b.topToBottom, "'bottom'", c0169b.topMargin, c0169b.goneTopMargin);
                d("'top'", c0169b.topToTop, "'top'", c0169b.topMargin, c0169b.goneTopMargin);
                d("'bottom'", c0169b.bottomToBottom, "'bottom'", c0169b.bottomMargin, c0169b.goneBottomMargin);
                d("'bottom'", c0169b.bottomToTop, "'top'", c0169b.bottomMargin, c0169b.goneBottomMargin);
                d("'start'", c0169b.startToStart, "'start'", c0169b.startMargin, c0169b.goneStartMargin);
                d("'start'", c0169b.startToEnd, "'end'", c0169b.startMargin, c0169b.goneStartMargin);
                d("'end'", c0169b.endToStart, "'start'", c0169b.endMargin, c0169b.goneEndMargin);
                d("'end'", c0169b.endToEnd, "'end'", c0169b.endMargin, c0169b.goneEndMargin);
                i("'horizontalBias'", c0169b.horizontalBias, 0.5f);
                i("'verticalBias'", c0169b.verticalBias, 0.5f);
                c(c0169b.circleConstraint, c0169b.circleAngle, c0169b.circleRadius);
                f(c0169b.orientation, c0169b.guideBegin, c0169b.guideEnd, c0169b.guidePercent);
                k("'dimensionRatio'", c0169b.dimensionRatio);
                j("'barrierMargin'", c0169b.mBarrierMargin);
                j("'type'", c0169b.mHelperType);
                k("'ReferenceId'", c0169b.mReferenceIdString);
                l("'mBarrierAllowsGoneWidgets'", c0169b.mBarrierAllowsGoneWidgets, true);
                j("'WrapBehavior'", c0169b.mWrapBehavior);
                h("'verticalWeight'", c0169b.verticalWeight);
                h("'horizontalWeight'", c0169b.horizontalWeight);
                j("'horizontalChainStyle'", c0169b.horizontalChainStyle);
                j("'verticalChainStyle'", c0169b.verticalChainStyle);
                j("'barrierDirection'", c0169b.mBarrierDirection);
                int[] iArr = c0169b.mReferenceIds;
                if (iArr != null) {
                    m("'ReferenceIds'", iArr);
                }
                this.f12129a.write("}\n");
            }
            this.f12129a.write("}\n");
        }

        public void h(String str, float f10) throws IOException {
            if (f10 == -1.0f) {
                return;
            }
            this.f12129a.write("       " + str);
            this.f12129a.write(": " + f10);
            this.f12129a.write(",\n");
        }

        public void i(String str, float f10, float f11) throws IOException {
            if (f10 == f11) {
                return;
            }
            this.f12129a.write("       " + str);
            this.f12129a.write(": " + f10);
            this.f12129a.write(",\n");
        }

        public void j(String str, int i10) throws IOException {
            if (i10 == 0 || i10 == -1) {
                return;
            }
            this.f12129a.write("       " + str);
            this.f12129a.write(":");
            this.f12129a.write(", " + i10);
            this.f12129a.write(he.f.LINE_SEPARATOR_UNIX);
        }

        public void k(String str, String str2) throws IOException {
            if (str2 == null) {
                return;
            }
            this.f12129a.write("       " + str);
            this.f12129a.write(":");
            this.f12129a.write(", " + str2);
            this.f12129a.write(he.f.LINE_SEPARATOR_UNIX);
        }

        public void l(String str, boolean z10, boolean z11) throws IOException {
            if (z10 == z11) {
                return;
            }
            this.f12129a.write("       " + str);
            this.f12129a.write(": " + z10);
            this.f12129a.write(",\n");
        }

        public void m(String str, int[] iArr) throws IOException {
            if (iArr == null) {
                return;
            }
            this.f12129a.write("       " + str);
            this.f12129a.write(": ");
            int i10 = 0;
            while (i10 < iArr.length) {
                Writer writer = this.f12129a;
                StringBuilder sb2 = new StringBuilder();
                sb2.append(i10 == 0 ? "[" : ", ");
                sb2.append(a(iArr[i10]));
                writer.write(sb2.toString());
                i10++;
            }
            this.f12129a.write("],\n");
        }
    }

    public class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Writer f12143a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public ConstraintLayout f12144b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Context f12145c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f12146d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f12147e = 0;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final String f12148f = "'left'";

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final String f12149g = "'right'";

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final String f12150h = "'baseline'";

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final String f12151i = "'bottom'";

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final String f12152j = "'top'";

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final String f12153k = "'start'";

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public final String f12154l = "'end'";

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public HashMap f12155m = new HashMap();

        public g(Writer writer, ConstraintLayout constraintLayout, int i10) {
            this.f12143a = writer;
            this.f12144b = constraintLayout;
            this.f12145c = constraintLayout.getContext();
            this.f12146d = i10;
        }

        public String a(int i10) {
            if (this.f12155m.containsKey(Integer.valueOf(i10))) {
                return "@+id/" + ((String) this.f12155m.get(Integer.valueOf(i10))) + "";
            }
            if (i10 == 0) {
                return "parent";
            }
            String strB = b(i10);
            this.f12155m.put(Integer.valueOf(i10), strB);
            return "@+id/" + strB + "";
        }

        public String b(int i10) {
            try {
                if (i10 != -1) {
                    return this.f12145c.getResources().getResourceEntryName(i10);
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append("unknown");
                int i11 = this.f12147e + 1;
                this.f12147e = i11;
                sb2.append(i11);
                return sb2.toString();
            } catch (Exception unused) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append("unknown");
                int i12 = this.f12147e + 1;
                this.f12147e = i12;
                sb3.append(i12);
                return sb3.toString();
            }
        }

        public final void c(String str, int i10, int i11) throws IOException {
            if (i10 != i11) {
                if (i10 == -2) {
                    this.f12143a.write("\n       " + str + "=\"wrap_content\"");
                    return;
                }
                if (i10 == -1) {
                    this.f12143a.write("\n       " + str + "=\"match_parent\"");
                    return;
                }
                this.f12143a.write("\n       " + str + "=\"" + i10 + "dp\"");
            }
        }

        public final void d(String str, boolean z10, boolean z11) throws IOException {
            if (z10 != z11) {
                this.f12143a.write("\n       " + str + "=\"" + z10 + "dp\"");
            }
        }

        public final void e(String str, int i10, int i11) throws IOException {
            if (i10 != i11) {
                this.f12143a.write("\n       " + str + "=\"" + i10 + "dp\"");
            }
        }

        public final void f(String str, int i10, String[] strArr, int i11) throws IOException {
            if (i10 != i11) {
                this.f12143a.write("\n       " + str + "=\"" + strArr[i10] + "\"");
            }
        }

        public void g() throws IOException {
            this.f12143a.write("\n<ConstraintSet>\n");
            for (Integer num : b.this.f12110d.keySet()) {
                a aVar = (a) b.this.f12110d.get(num);
                String strA = a(num.intValue());
                this.f12143a.write("  <Constraint");
                this.f12143a.write("\n       android:id=\"" + strA + "\"");
                C0169b c0169b = aVar.layout;
                c("android:layout_width", c0169b.mWidth, -5);
                c("android:layout_height", c0169b.mHeight, -5);
                h("app:layout_constraintGuide_begin", (float) c0169b.guideBegin, -1.0f);
                h("app:layout_constraintGuide_end", c0169b.guideEnd, -1.0f);
                h("app:layout_constraintGuide_percent", c0169b.guidePercent, -1.0f);
                h("app:layout_constraintHorizontal_bias", c0169b.horizontalBias, 0.5f);
                h("app:layout_constraintVertical_bias", c0169b.verticalBias, 0.5f);
                j("app:layout_constraintDimensionRatio", c0169b.dimensionRatio, null);
                l("app:layout_constraintCircle", c0169b.circleConstraint);
                h("app:layout_constraintCircleRadius", c0169b.circleRadius, 0.0f);
                h("app:layout_constraintCircleAngle", c0169b.circleAngle, 0.0f);
                h("android:orientation", c0169b.orientation, -1.0f);
                h("app:layout_constraintVertical_weight", c0169b.verticalWeight, -1.0f);
                h("app:layout_constraintHorizontal_weight", c0169b.horizontalWeight, -1.0f);
                h("app:layout_constraintHorizontal_chainStyle", c0169b.horizontalChainStyle, 0.0f);
                h("app:layout_constraintVertical_chainStyle", c0169b.verticalChainStyle, 0.0f);
                h("app:barrierDirection", c0169b.mBarrierDirection, -1.0f);
                h("app:barrierMargin", c0169b.mBarrierMargin, 0.0f);
                e("app:layout_marginLeft", c0169b.leftMargin, 0);
                e("app:layout_goneMarginLeft", c0169b.goneLeftMargin, Integer.MIN_VALUE);
                e("app:layout_marginRight", c0169b.rightMargin, 0);
                e("app:layout_goneMarginRight", c0169b.goneRightMargin, Integer.MIN_VALUE);
                e("app:layout_marginStart", c0169b.startMargin, 0);
                e("app:layout_goneMarginStart", c0169b.goneStartMargin, Integer.MIN_VALUE);
                e("app:layout_marginEnd", c0169b.endMargin, 0);
                e("app:layout_goneMarginEnd", c0169b.goneEndMargin, Integer.MIN_VALUE);
                e("app:layout_marginTop", c0169b.topMargin, 0);
                e("app:layout_goneMarginTop", c0169b.goneTopMargin, Integer.MIN_VALUE);
                e("app:layout_marginBottom", c0169b.bottomMargin, 0);
                e("app:layout_goneMarginBottom", c0169b.goneBottomMargin, Integer.MIN_VALUE);
                e("app:goneBaselineMargin", c0169b.goneBaselineMargin, Integer.MIN_VALUE);
                e("app:baselineMargin", c0169b.baselineMargin, 0);
                d("app:layout_constrainedWidth", c0169b.constrainedWidth, false);
                d("app:layout_constrainedHeight", c0169b.constrainedHeight, false);
                d("app:barrierAllowsGoneWidgets", c0169b.mBarrierAllowsGoneWidgets, true);
                h("app:layout_wrapBehaviorInParent", c0169b.mWrapBehavior, 0.0f);
                l("app:baselineToBaseline", c0169b.baselineToBaseline);
                l("app:baselineToBottom", c0169b.baselineToBottom);
                l("app:baselineToTop", c0169b.baselineToTop);
                l("app:layout_constraintBottom_toBottomOf", c0169b.bottomToBottom);
                l("app:layout_constraintBottom_toTopOf", c0169b.bottomToTop);
                l("app:layout_constraintEnd_toEndOf", c0169b.endToEnd);
                l("app:layout_constraintEnd_toStartOf", c0169b.endToStart);
                l("app:layout_constraintLeft_toLeftOf", c0169b.leftToLeft);
                l("app:layout_constraintLeft_toRightOf", c0169b.leftToRight);
                l("app:layout_constraintRight_toLeftOf", c0169b.rightToLeft);
                l("app:layout_constraintRight_toRightOf", c0169b.rightToRight);
                l("app:layout_constraintStart_toEndOf", c0169b.startToEnd);
                l("app:layout_constraintStart_toStartOf", c0169b.startToStart);
                l("app:layout_constraintTop_toBottomOf", c0169b.topToBottom);
                l("app:layout_constraintTop_toTopOf", c0169b.topToTop);
                String[] strArr = {"spread", "wrap", "percent"};
                f("app:layout_constraintHeight_default", c0169b.heightDefault, strArr, 0);
                h("app:layout_constraintHeight_percent", c0169b.heightPercent, 1.0f);
                e("app:layout_constraintHeight_min", c0169b.heightMin, 0);
                e("app:layout_constraintHeight_max", c0169b.heightMax, 0);
                d("android:layout_constrainedHeight", c0169b.constrainedHeight, false);
                f("app:layout_constraintWidth_default", c0169b.widthDefault, strArr, 0);
                h("app:layout_constraintWidth_percent", c0169b.widthPercent, 1.0f);
                e("app:layout_constraintWidth_min", c0169b.widthMin, 0);
                e("app:layout_constraintWidth_max", c0169b.widthMax, 0);
                d("android:layout_constrainedWidth", c0169b.constrainedWidth, false);
                h("app:layout_constraintVertical_weight", c0169b.verticalWeight, -1.0f);
                h("app:layout_constraintHorizontal_weight", c0169b.horizontalWeight, -1.0f);
                i("app:layout_constraintHorizontal_chainStyle", c0169b.horizontalChainStyle);
                i("app:layout_constraintVertical_chainStyle", c0169b.verticalChainStyle);
                f("app:barrierDirection", c0169b.mBarrierDirection, new String[]{"left", TJAdUnitConstants.String.RIGHT, "top", TJAdUnitConstants.String.BOTTOM, TJAdUnitConstants.String.VIDEO_START, "end"}, -1);
                j("app:layout_constraintTag", c0169b.mConstraintTag, null);
                int[] iArr = c0169b.mReferenceIds;
                if (iArr != null) {
                    k("'ReferenceIds'", iArr);
                }
                this.f12143a.write(" />\n");
            }
            this.f12143a.write("</ConstraintSet>\n");
        }

        public void h(String str, float f10, float f11) throws IOException {
            if (f10 == f11) {
                return;
            }
            this.f12143a.write("\n       " + str);
            this.f12143a.write("=\"" + f10 + "\"");
        }

        public void i(String str, int i10) throws IOException {
            if (i10 == 0 || i10 == -1) {
                return;
            }
            this.f12143a.write("\n       " + str + "=\"" + i10 + "\"\n");
        }

        public void j(String str, String str2, String str3) throws IOException {
            if (str2 == null || str2.equals(str3)) {
                return;
            }
            this.f12143a.write("\n       " + str);
            this.f12143a.write("=\"" + str2 + "\"");
        }

        public void k(String str, int[] iArr) throws IOException {
            if (iArr == null) {
                return;
            }
            this.f12143a.write("\n       " + str);
            this.f12143a.write(":");
            int i10 = 0;
            while (i10 < iArr.length) {
                Writer writer = this.f12143a;
                StringBuilder sb2 = new StringBuilder();
                sb2.append(i10 == 0 ? "[" : ", ");
                sb2.append(a(iArr[i10]));
                writer.write(sb2.toString());
                i10++;
            }
            this.f12143a.write("],\n");
        }

        public void l(String str, int i10) throws IOException {
            if (i10 == -1) {
                return;
            }
            this.f12143a.write("\n       " + str);
            this.f12143a.write("=\"" + a(i10) + "\"");
        }
    }

    static {
        f12105f.append(R$styleable.Constraint_layout_constraintLeft_toLeftOf, 25);
        f12105f.append(R$styleable.Constraint_layout_constraintLeft_toRightOf, 26);
        f12105f.append(R$styleable.Constraint_layout_constraintRight_toLeftOf, 29);
        f12105f.append(R$styleable.Constraint_layout_constraintRight_toRightOf, 30);
        f12105f.append(R$styleable.Constraint_layout_constraintTop_toTopOf, 36);
        f12105f.append(R$styleable.Constraint_layout_constraintTop_toBottomOf, 35);
        f12105f.append(R$styleable.Constraint_layout_constraintBottom_toTopOf, 4);
        f12105f.append(R$styleable.Constraint_layout_constraintBottom_toBottomOf, 3);
        f12105f.append(R$styleable.Constraint_layout_constraintBaseline_toBaselineOf, 1);
        f12105f.append(R$styleable.Constraint_layout_constraintBaseline_toTopOf, 91);
        f12105f.append(R$styleable.Constraint_layout_constraintBaseline_toBottomOf, 92);
        f12105f.append(R$styleable.Constraint_layout_editor_absoluteX, 6);
        f12105f.append(R$styleable.Constraint_layout_editor_absoluteY, 7);
        f12105f.append(R$styleable.Constraint_layout_constraintGuide_begin, 17);
        f12105f.append(R$styleable.Constraint_layout_constraintGuide_end, 18);
        f12105f.append(R$styleable.Constraint_layout_constraintGuide_percent, 19);
        f12105f.append(R$styleable.Constraint_guidelineUseRtl, 99);
        f12105f.append(R$styleable.Constraint_android_orientation, 27);
        f12105f.append(R$styleable.Constraint_layout_constraintStart_toEndOf, 32);
        f12105f.append(R$styleable.Constraint_layout_constraintStart_toStartOf, 33);
        f12105f.append(R$styleable.Constraint_layout_constraintEnd_toStartOf, 10);
        f12105f.append(R$styleable.Constraint_layout_constraintEnd_toEndOf, 9);
        f12105f.append(R$styleable.Constraint_layout_goneMarginLeft, 13);
        f12105f.append(R$styleable.Constraint_layout_goneMarginTop, 16);
        f12105f.append(R$styleable.Constraint_layout_goneMarginRight, 14);
        f12105f.append(R$styleable.Constraint_layout_goneMarginBottom, 11);
        f12105f.append(R$styleable.Constraint_layout_goneMarginStart, 15);
        f12105f.append(R$styleable.Constraint_layout_goneMarginEnd, 12);
        f12105f.append(R$styleable.Constraint_layout_constraintVertical_weight, 40);
        f12105f.append(R$styleable.Constraint_layout_constraintHorizontal_weight, 39);
        f12105f.append(R$styleable.Constraint_layout_constraintHorizontal_chainStyle, 41);
        f12105f.append(R$styleable.Constraint_layout_constraintVertical_chainStyle, 42);
        f12105f.append(R$styleable.Constraint_layout_constraintHorizontal_bias, 20);
        f12105f.append(R$styleable.Constraint_layout_constraintVertical_bias, 37);
        f12105f.append(R$styleable.Constraint_layout_constraintDimensionRatio, 5);
        f12105f.append(R$styleable.Constraint_layout_constraintLeft_creator, 87);
        f12105f.append(R$styleable.Constraint_layout_constraintTop_creator, 87);
        f12105f.append(R$styleable.Constraint_layout_constraintRight_creator, 87);
        f12105f.append(R$styleable.Constraint_layout_constraintBottom_creator, 87);
        f12105f.append(R$styleable.Constraint_layout_constraintBaseline_creator, 87);
        f12105f.append(R$styleable.Constraint_android_layout_marginLeft, 24);
        f12105f.append(R$styleable.Constraint_android_layout_marginRight, 28);
        f12105f.append(R$styleable.Constraint_android_layout_marginStart, 31);
        f12105f.append(R$styleable.Constraint_android_layout_marginEnd, 8);
        f12105f.append(R$styleable.Constraint_android_layout_marginTop, 34);
        f12105f.append(R$styleable.Constraint_android_layout_marginBottom, 2);
        f12105f.append(R$styleable.Constraint_android_layout_width, 23);
        f12105f.append(R$styleable.Constraint_android_layout_height, 21);
        f12105f.append(R$styleable.Constraint_layout_constraintWidth, 95);
        f12105f.append(R$styleable.Constraint_layout_constraintHeight, 96);
        f12105f.append(R$styleable.Constraint_android_visibility, 22);
        f12105f.append(R$styleable.Constraint_android_alpha, 43);
        f12105f.append(R$styleable.Constraint_android_elevation, 44);
        f12105f.append(R$styleable.Constraint_android_rotationX, 45);
        f12105f.append(R$styleable.Constraint_android_rotationY, 46);
        f12105f.append(R$styleable.Constraint_android_rotation, 60);
        f12105f.append(R$styleable.Constraint_android_scaleX, 47);
        f12105f.append(R$styleable.Constraint_android_scaleY, 48);
        f12105f.append(R$styleable.Constraint_android_transformPivotX, 49);
        f12105f.append(R$styleable.Constraint_android_transformPivotY, 50);
        f12105f.append(R$styleable.Constraint_android_translationX, 51);
        f12105f.append(R$styleable.Constraint_android_translationY, 52);
        f12105f.append(R$styleable.Constraint_android_translationZ, 53);
        f12105f.append(R$styleable.Constraint_layout_constraintWidth_default, 54);
        f12105f.append(R$styleable.Constraint_layout_constraintHeight_default, 55);
        f12105f.append(R$styleable.Constraint_layout_constraintWidth_max, 56);
        f12105f.append(R$styleable.Constraint_layout_constraintHeight_max, 57);
        f12105f.append(R$styleable.Constraint_layout_constraintWidth_min, 58);
        f12105f.append(R$styleable.Constraint_layout_constraintHeight_min, 59);
        f12105f.append(R$styleable.Constraint_layout_constraintCircle, 61);
        f12105f.append(R$styleable.Constraint_layout_constraintCircleRadius, 62);
        f12105f.append(R$styleable.Constraint_layout_constraintCircleAngle, 63);
        f12105f.append(R$styleable.Constraint_animateRelativeTo, 64);
        f12105f.append(R$styleable.Constraint_transitionEasing, 65);
        f12105f.append(R$styleable.Constraint_drawPath, 66);
        f12105f.append(R$styleable.Constraint_transitionPathRotate, 67);
        f12105f.append(R$styleable.Constraint_motionStagger, 79);
        f12105f.append(R$styleable.Constraint_android_id, 38);
        f12105f.append(R$styleable.Constraint_motionProgress, 68);
        f12105f.append(R$styleable.Constraint_layout_constraintWidth_percent, 69);
        f12105f.append(R$styleable.Constraint_layout_constraintHeight_percent, 70);
        f12105f.append(R$styleable.Constraint_layout_wrapBehaviorInParent, 97);
        f12105f.append(R$styleable.Constraint_chainUseRtl, 71);
        f12105f.append(R$styleable.Constraint_barrierDirection, 72);
        f12105f.append(R$styleable.Constraint_barrierMargin, 73);
        f12105f.append(R$styleable.Constraint_constraint_referenced_ids, 74);
        f12105f.append(R$styleable.Constraint_barrierAllowsGoneWidgets, 75);
        f12105f.append(R$styleable.Constraint_pathMotionArc, 76);
        f12105f.append(R$styleable.Constraint_layout_constraintTag, 77);
        f12105f.append(R$styleable.Constraint_visibilityMode, 78);
        f12105f.append(R$styleable.Constraint_layout_constrainedWidth, 80);
        f12105f.append(R$styleable.Constraint_layout_constrainedHeight, 81);
        f12105f.append(R$styleable.Constraint_polarRelativeTo, 82);
        f12105f.append(R$styleable.Constraint_transformPivotTarget, 83);
        f12105f.append(R$styleable.Constraint_quantizeMotionSteps, 84);
        f12105f.append(R$styleable.Constraint_quantizeMotionPhase, 85);
        f12105f.append(R$styleable.Constraint_quantizeMotionInterpolator, 86);
        f12106g.append(R$styleable.ConstraintOverride_layout_editor_absoluteY, 6);
        f12106g.append(R$styleable.ConstraintOverride_layout_editor_absoluteY, 7);
        f12106g.append(R$styleable.ConstraintOverride_android_orientation, 27);
        f12106g.append(R$styleable.ConstraintOverride_layout_goneMarginLeft, 13);
        f12106g.append(R$styleable.ConstraintOverride_layout_goneMarginTop, 16);
        f12106g.append(R$styleable.ConstraintOverride_layout_goneMarginRight, 14);
        f12106g.append(R$styleable.ConstraintOverride_layout_goneMarginBottom, 11);
        f12106g.append(R$styleable.ConstraintOverride_layout_goneMarginStart, 15);
        f12106g.append(R$styleable.ConstraintOverride_layout_goneMarginEnd, 12);
        f12106g.append(R$styleable.ConstraintOverride_layout_constraintVertical_weight, 40);
        f12106g.append(R$styleable.ConstraintOverride_layout_constraintHorizontal_weight, 39);
        f12106g.append(R$styleable.ConstraintOverride_layout_constraintHorizontal_chainStyle, 41);
        f12106g.append(R$styleable.ConstraintOverride_layout_constraintVertical_chainStyle, 42);
        f12106g.append(R$styleable.ConstraintOverride_layout_constraintHorizontal_bias, 20);
        f12106g.append(R$styleable.ConstraintOverride_layout_constraintVertical_bias, 37);
        f12106g.append(R$styleable.ConstraintOverride_layout_constraintDimensionRatio, 5);
        f12106g.append(R$styleable.ConstraintOverride_layout_constraintLeft_creator, 87);
        f12106g.append(R$styleable.ConstraintOverride_layout_constraintTop_creator, 87);
        f12106g.append(R$styleable.ConstraintOverride_layout_constraintRight_creator, 87);
        f12106g.append(R$styleable.ConstraintOverride_layout_constraintBottom_creator, 87);
        f12106g.append(R$styleable.ConstraintOverride_layout_constraintBaseline_creator, 87);
        f12106g.append(R$styleable.ConstraintOverride_android_layout_marginLeft, 24);
        f12106g.append(R$styleable.ConstraintOverride_android_layout_marginRight, 28);
        f12106g.append(R$styleable.ConstraintOverride_android_layout_marginStart, 31);
        f12106g.append(R$styleable.ConstraintOverride_android_layout_marginEnd, 8);
        f12106g.append(R$styleable.ConstraintOverride_android_layout_marginTop, 34);
        f12106g.append(R$styleable.ConstraintOverride_android_layout_marginBottom, 2);
        f12106g.append(R$styleable.ConstraintOverride_android_layout_width, 23);
        f12106g.append(R$styleable.ConstraintOverride_android_layout_height, 21);
        f12106g.append(R$styleable.ConstraintOverride_layout_constraintWidth, 95);
        f12106g.append(R$styleable.ConstraintOverride_layout_constraintHeight, 96);
        f12106g.append(R$styleable.ConstraintOverride_android_visibility, 22);
        f12106g.append(R$styleable.ConstraintOverride_android_alpha, 43);
        f12106g.append(R$styleable.ConstraintOverride_android_elevation, 44);
        f12106g.append(R$styleable.ConstraintOverride_android_rotationX, 45);
        f12106g.append(R$styleable.ConstraintOverride_android_rotationY, 46);
        f12106g.append(R$styleable.ConstraintOverride_android_rotation, 60);
        f12106g.append(R$styleable.ConstraintOverride_android_scaleX, 47);
        f12106g.append(R$styleable.ConstraintOverride_android_scaleY, 48);
        f12106g.append(R$styleable.ConstraintOverride_android_transformPivotX, 49);
        f12106g.append(R$styleable.ConstraintOverride_android_transformPivotY, 50);
        f12106g.append(R$styleable.ConstraintOverride_android_translationX, 51);
        f12106g.append(R$styleable.ConstraintOverride_android_translationY, 52);
        f12106g.append(R$styleable.ConstraintOverride_android_translationZ, 53);
        f12106g.append(R$styleable.ConstraintOverride_layout_constraintWidth_default, 54);
        f12106g.append(R$styleable.ConstraintOverride_layout_constraintHeight_default, 55);
        f12106g.append(R$styleable.ConstraintOverride_layout_constraintWidth_max, 56);
        f12106g.append(R$styleable.ConstraintOverride_layout_constraintHeight_max, 57);
        f12106g.append(R$styleable.ConstraintOverride_layout_constraintWidth_min, 58);
        f12106g.append(R$styleable.ConstraintOverride_layout_constraintHeight_min, 59);
        f12106g.append(R$styleable.ConstraintOverride_layout_constraintCircleRadius, 62);
        f12106g.append(R$styleable.ConstraintOverride_layout_constraintCircleAngle, 63);
        f12106g.append(R$styleable.ConstraintOverride_animateRelativeTo, 64);
        f12106g.append(R$styleable.ConstraintOverride_transitionEasing, 65);
        f12106g.append(R$styleable.ConstraintOverride_drawPath, 66);
        f12106g.append(R$styleable.ConstraintOverride_transitionPathRotate, 67);
        f12106g.append(R$styleable.ConstraintOverride_motionStagger, 79);
        f12106g.append(R$styleable.ConstraintOverride_android_id, 38);
        f12106g.append(R$styleable.ConstraintOverride_motionTarget, 98);
        f12106g.append(R$styleable.ConstraintOverride_motionProgress, 68);
        f12106g.append(R$styleable.ConstraintOverride_layout_constraintWidth_percent, 69);
        f12106g.append(R$styleable.ConstraintOverride_layout_constraintHeight_percent, 70);
        f12106g.append(R$styleable.ConstraintOverride_chainUseRtl, 71);
        f12106g.append(R$styleable.ConstraintOverride_barrierDirection, 72);
        f12106g.append(R$styleable.ConstraintOverride_barrierMargin, 73);
        f12106g.append(R$styleable.ConstraintOverride_constraint_referenced_ids, 74);
        f12106g.append(R$styleable.ConstraintOverride_barrierAllowsGoneWidgets, 75);
        f12106g.append(R$styleable.ConstraintOverride_pathMotionArc, 76);
        f12106g.append(R$styleable.ConstraintOverride_layout_constraintTag, 77);
        f12106g.append(R$styleable.ConstraintOverride_visibilityMode, 78);
        f12106g.append(R$styleable.ConstraintOverride_layout_constrainedWidth, 80);
        f12106g.append(R$styleable.ConstraintOverride_layout_constrainedHeight, 81);
        f12106g.append(R$styleable.ConstraintOverride_polarRelativeTo, 82);
        f12106g.append(R$styleable.ConstraintOverride_transformPivotTarget, 83);
        f12106g.append(R$styleable.ConstraintOverride_quantizeMotionSteps, 84);
        f12106g.append(R$styleable.ConstraintOverride_quantizeMotionPhase, 85);
        f12106g.append(R$styleable.ConstraintOverride_quantizeMotionInterpolator, 86);
        f12106g.append(R$styleable.ConstraintOverride_layout_wrapBehaviorInParent, 97);
    }

    public static a buildDelta(Context context, XmlPullParser xmlPullParser) {
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xmlPullParser);
        a aVar = new a();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSetAsAttributeSet, R$styleable.ConstraintOverride);
        s(context, aVar, typedArrayObtainStyledAttributes);
        typedArrayObtainStyledAttributes.recycle();
        return aVar;
    }

    public static int n(TypedArray typedArray, int i10, int i11) {
        int resourceId = typedArray.getResourceId(i10, i11);
        return resourceId == -1 ? typedArray.getInt(i10, -1) : resourceId;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void o(java.lang.Object r4, android.content.res.TypedArray r5, int r6, int r7) {
        /*
            if (r4 != 0) goto L4
            goto L71
        L4:
            android.util.TypedValue r0 = r5.peekValue(r6)
            int r0 = r0.type
            r1 = 3
            if (r0 == r1) goto L72
            r1 = 5
            r2 = 0
            if (r0 == r1) goto L2b
            int r5 = r5.getInt(r6, r2)
            r6 = -4
            r0 = -2
            if (r5 == r6) goto L27
            r6 = -3
            if (r5 == r6) goto L21
            if (r5 == r0) goto L23
            r6 = -1
            if (r5 == r6) goto L23
        L21:
            r5 = r2
            goto L30
        L23:
            r3 = r2
            r2 = r5
            r5 = r3
            goto L30
        L27:
            r2 = 1
            r5 = r2
            r2 = r0
            goto L30
        L2b:
            int r5 = r5.getDimensionPixelSize(r6, r2)
            goto L23
        L30:
            boolean r6 = r4 instanceof androidx.constraintlayout.widget.ConstraintLayout.b
            if (r6 == 0) goto L42
            androidx.constraintlayout.widget.ConstraintLayout$b r4 = (androidx.constraintlayout.widget.ConstraintLayout.b) r4
            if (r7 != 0) goto L3d
            r4.width = r2
            r4.constrainedWidth = r5
            return
        L3d:
            r4.height = r2
            r4.constrainedHeight = r5
            return
        L42:
            boolean r6 = r4 instanceof androidx.constraintlayout.widget.b.C0169b
            if (r6 == 0) goto L54
            androidx.constraintlayout.widget.b$b r4 = (androidx.constraintlayout.widget.b.C0169b) r4
            if (r7 != 0) goto L4f
            r4.mWidth = r2
            r4.constrainedWidth = r5
            return
        L4f:
            r4.mHeight = r2
            r4.constrainedHeight = r5
            return
        L54:
            boolean r6 = r4 instanceof androidx.constraintlayout.widget.b.a.C0168a
            if (r6 == 0) goto L71
            androidx.constraintlayout.widget.b$a$a r4 = (androidx.constraintlayout.widget.b.a.C0168a) r4
            if (r7 != 0) goto L67
            r6 = 23
            r4.b(r6, r2)
            r6 = 80
            r4.d(r6, r5)
            return
        L67:
            r6 = 21
            r4.b(r6, r2)
            r6 = 81
            r4.d(r6, r5)
        L71:
            return
        L72:
            java.lang.String r5 = r5.getString(r6)
            p(r4, r5, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.b.o(java.lang.Object, android.content.res.TypedArray, int, int):void");
    }

    public static void p(Object obj, String str, int i10) {
        if (str == null) {
            return;
        }
        int iIndexOf = str.indexOf(61);
        int length = str.length();
        if (iIndexOf <= 0 || iIndexOf >= length - 1) {
            return;
        }
        String strSubstring = str.substring(0, iIndexOf);
        String strSubstring2 = str.substring(iIndexOf + 1);
        if (strSubstring2.length() > 0) {
            String strTrim = strSubstring.trim();
            String strTrim2 = strSubstring2.trim();
            if ("ratio".equalsIgnoreCase(strTrim)) {
                if (obj instanceof ConstraintLayout.b) {
                    ConstraintLayout.b bVar = (ConstraintLayout.b) obj;
                    if (i10 == 0) {
                        ((ViewGroup.MarginLayoutParams) bVar).width = 0;
                    } else {
                        ((ViewGroup.MarginLayoutParams) bVar).height = 0;
                    }
                    q(bVar, strTrim2);
                    return;
                }
                if (obj instanceof C0169b) {
                    ((C0169b) obj).dimensionRatio = strTrim2;
                    return;
                } else {
                    if (obj instanceof a.C0168a) {
                        ((a.C0168a) obj).c(5, strTrim2);
                        return;
                    }
                    return;
                }
            }
            try {
                if ("weight".equalsIgnoreCase(strTrim)) {
                    float f10 = Float.parseFloat(strTrim2);
                    if (obj instanceof ConstraintLayout.b) {
                        ConstraintLayout.b bVar2 = (ConstraintLayout.b) obj;
                        if (i10 == 0) {
                            ((ViewGroup.MarginLayoutParams) bVar2).width = 0;
                            bVar2.horizontalWeight = f10;
                            return;
                        } else {
                            ((ViewGroup.MarginLayoutParams) bVar2).height = 0;
                            bVar2.verticalWeight = f10;
                            return;
                        }
                    }
                    if (obj instanceof C0169b) {
                        C0169b c0169b = (C0169b) obj;
                        if (i10 == 0) {
                            c0169b.mWidth = 0;
                            c0169b.horizontalWeight = f10;
                            return;
                        } else {
                            c0169b.mHeight = 0;
                            c0169b.verticalWeight = f10;
                            return;
                        }
                    }
                    if (obj instanceof a.C0168a) {
                        a.C0168a c0168a = (a.C0168a) obj;
                        if (i10 == 0) {
                            c0168a.b(23, 0);
                            c0168a.a(39, f10);
                            return;
                        } else {
                            c0168a.b(21, 0);
                            c0168a.a(40, f10);
                            return;
                        }
                    }
                    return;
                }
                if ("parent".equalsIgnoreCase(strTrim)) {
                    float fMax = Math.max(0.0f, Math.min(1.0f, Float.parseFloat(strTrim2)));
                    if (obj instanceof ConstraintLayout.b) {
                        ConstraintLayout.b bVar3 = (ConstraintLayout.b) obj;
                        if (i10 == 0) {
                            ((ViewGroup.MarginLayoutParams) bVar3).width = 0;
                            bVar3.matchConstraintPercentWidth = fMax;
                            bVar3.matchConstraintDefaultWidth = 2;
                            return;
                        } else {
                            ((ViewGroup.MarginLayoutParams) bVar3).height = 0;
                            bVar3.matchConstraintPercentHeight = fMax;
                            bVar3.matchConstraintDefaultHeight = 2;
                            return;
                        }
                    }
                    if (obj instanceof C0169b) {
                        C0169b c0169b2 = (C0169b) obj;
                        if (i10 == 0) {
                            c0169b2.mWidth = 0;
                            c0169b2.widthPercent = fMax;
                            c0169b2.widthDefault = 2;
                            return;
                        } else {
                            c0169b2.mHeight = 0;
                            c0169b2.heightPercent = fMax;
                            c0169b2.heightDefault = 2;
                            return;
                        }
                    }
                    if (obj instanceof a.C0168a) {
                        a.C0168a c0168a2 = (a.C0168a) obj;
                        if (i10 == 0) {
                            c0168a2.b(23, 0);
                            c0168a2.b(54, 2);
                        } else {
                            c0168a2.b(21, 0);
                            c0168a2.b(55, 2);
                        }
                    }
                }
            } catch (NumberFormatException unused) {
            }
        }
    }

    public static void q(ConstraintLayout.b bVar, String str) {
        float fAbs = Float.NaN;
        int i10 = -1;
        if (str != null) {
            int length = str.length();
            int iIndexOf = str.indexOf(44);
            int i11 = 0;
            if (iIndexOf > 0 && iIndexOf < length - 1) {
                String strSubstring = str.substring(0, iIndexOf);
                if (strSubstring.equalsIgnoreCase(o5.a.LONGITUDE_WEST)) {
                    i10 = 0;
                } else if (strSubstring.equalsIgnoreCase("H")) {
                    i10 = 1;
                }
                i11 = iIndexOf + 1;
            }
            int iIndexOf2 = str.indexOf(58);
            try {
                if (iIndexOf2 < 0 || iIndexOf2 >= length - 1) {
                    String strSubstring2 = str.substring(i11);
                    if (strSubstring2.length() > 0) {
                        fAbs = Float.parseFloat(strSubstring2);
                    }
                } else {
                    String strSubstring3 = str.substring(i11, iIndexOf2);
                    String strSubstring4 = str.substring(iIndexOf2 + 1);
                    if (strSubstring3.length() > 0 && strSubstring4.length() > 0) {
                        float f10 = Float.parseFloat(strSubstring3);
                        float f11 = Float.parseFloat(strSubstring4);
                        if (f10 > 0.0f && f11 > 0.0f) {
                            fAbs = i10 == 1 ? Math.abs(f11 / f10) : Math.abs(f10 / f11);
                        }
                    }
                }
            } catch (NumberFormatException unused) {
            }
        }
        bVar.dimensionRatio = str;
        bVar.f12048c = fAbs;
        bVar.f12049d = i10;
    }

    public static void s(Context context, a aVar, TypedArray typedArray) {
        int indexCount = typedArray.getIndexCount();
        a.C0168a c0168a = new a.C0168a();
        aVar.f12113c = c0168a;
        aVar.motion.mApply = false;
        aVar.layout.mApply = false;
        aVar.propertySet.mApply = false;
        aVar.transform.mApply = false;
        for (int i10 = 0; i10 < indexCount; i10++) {
            int index = typedArray.getIndex(i10);
            switch (f12106g.get(index)) {
                case 2:
                    c0168a.b(2, typedArray.getDimensionPixelSize(index, aVar.layout.bottomMargin));
                    break;
                case 3:
                case 4:
                case 9:
                case 10:
                case 25:
                case 26:
                case ConstraintLayout.b.a.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
                case 30:
                case 32:
                case 33:
                case 35:
                case 36:
                case LockFreeTaskQueueCore.CLOSED_SHIFT /* 61 */:
                case IjkMediaMeta.FF_PROFILE_H264_EXTENDED /* 88 */:
                case 89:
                case PDF417Common.MAX_ROWS_IN_BARCODE /* 90 */:
                case 91:
                case 92:
                default:
                    Log.w("ConstraintSet", "Unknown attribute 0x" + Integer.toHexString(index) + "   " + f12105f.get(index));
                    break;
                case 5:
                    c0168a.c(5, typedArray.getString(index));
                    break;
                case 6:
                    c0168a.b(6, typedArray.getDimensionPixelOffset(index, aVar.layout.editorAbsoluteX));
                    break;
                case 7:
                    c0168a.b(7, typedArray.getDimensionPixelOffset(index, aVar.layout.editorAbsoluteY));
                    break;
                case 8:
                    c0168a.b(8, typedArray.getDimensionPixelSize(index, aVar.layout.endMargin));
                    break;
                case 11:
                    c0168a.b(11, typedArray.getDimensionPixelSize(index, aVar.layout.goneBottomMargin));
                    break;
                case 12:
                    c0168a.b(12, typedArray.getDimensionPixelSize(index, aVar.layout.goneEndMargin));
                    break;
                case 13:
                    c0168a.b(13, typedArray.getDimensionPixelSize(index, aVar.layout.goneLeftMargin));
                    break;
                case 14:
                    c0168a.b(14, typedArray.getDimensionPixelSize(index, aVar.layout.goneRightMargin));
                    break;
                case 15:
                    c0168a.b(15, typedArray.getDimensionPixelSize(index, aVar.layout.goneStartMargin));
                    break;
                case 16:
                    c0168a.b(16, typedArray.getDimensionPixelSize(index, aVar.layout.goneTopMargin));
                    break;
                case 17:
                    c0168a.b(17, typedArray.getDimensionPixelOffset(index, aVar.layout.guideBegin));
                    break;
                case 18:
                    c0168a.b(18, typedArray.getDimensionPixelOffset(index, aVar.layout.guideEnd));
                    break;
                case 19:
                    c0168a.a(19, typedArray.getFloat(index, aVar.layout.guidePercent));
                    break;
                case 20:
                    c0168a.a(20, typedArray.getFloat(index, aVar.layout.horizontalBias));
                    break;
                case 21:
                    c0168a.b(21, typedArray.getLayoutDimension(index, aVar.layout.mHeight));
                    break;
                case 22:
                    c0168a.b(22, f12104e[typedArray.getInt(index, aVar.propertySet.visibility)]);
                    break;
                case 23:
                    c0168a.b(23, typedArray.getLayoutDimension(index, aVar.layout.mWidth));
                    break;
                case 24:
                    c0168a.b(24, typedArray.getDimensionPixelSize(index, aVar.layout.leftMargin));
                    break;
                case 27:
                    c0168a.b(27, typedArray.getInt(index, aVar.layout.orientation));
                    break;
                case 28:
                    c0168a.b(28, typedArray.getDimensionPixelSize(index, aVar.layout.rightMargin));
                    break;
                case 31:
                    c0168a.b(31, typedArray.getDimensionPixelSize(index, aVar.layout.startMargin));
                    break;
                case 34:
                    c0168a.b(34, typedArray.getDimensionPixelSize(index, aVar.layout.topMargin));
                    break;
                case 37:
                    c0168a.a(37, typedArray.getFloat(index, aVar.layout.verticalBias));
                    break;
                case 38:
                    int resourceId = typedArray.getResourceId(index, aVar.f12111a);
                    aVar.f12111a = resourceId;
                    c0168a.b(38, resourceId);
                    break;
                case 39:
                    c0168a.a(39, typedArray.getFloat(index, aVar.layout.horizontalWeight));
                    break;
                case 40:
                    c0168a.a(40, typedArray.getFloat(index, aVar.layout.verticalWeight));
                    break;
                case 41:
                    c0168a.b(41, typedArray.getInt(index, aVar.layout.horizontalChainStyle));
                    break;
                case 42:
                    c0168a.b(42, typedArray.getInt(index, aVar.layout.verticalChainStyle));
                    break;
                case 43:
                    c0168a.a(43, typedArray.getFloat(index, aVar.propertySet.alpha));
                    break;
                case 44:
                    c0168a.d(44, true);
                    c0168a.a(44, typedArray.getDimension(index, aVar.transform.elevation));
                    break;
                case 45:
                    c0168a.a(45, typedArray.getFloat(index, aVar.transform.rotationX));
                    break;
                case 46:
                    c0168a.a(46, typedArray.getFloat(index, aVar.transform.rotationY));
                    break;
                case 47:
                    c0168a.a(47, typedArray.getFloat(index, aVar.transform.scaleX));
                    break;
                case 48:
                    c0168a.a(48, typedArray.getFloat(index, aVar.transform.scaleY));
                    break;
                case ConstraintLayout.b.a.LAYOUT_EDITOR_ABSOLUTEX /* 49 */:
                    c0168a.a(49, typedArray.getDimension(index, aVar.transform.transformPivotX));
                    break;
                case 50:
                    c0168a.a(50, typedArray.getDimension(index, aVar.transform.transformPivotY));
                    break;
                case ConstraintLayout.b.a.LAYOUT_CONSTRAINT_TAG /* 51 */:
                    c0168a.a(51, typedArray.getDimension(index, aVar.transform.translationX));
                    break;
                case ConstraintLayout.b.a.LAYOUT_CONSTRAINT_BASELINE_TO_TOP_OF /* 52 */:
                    c0168a.a(52, typedArray.getDimension(index, aVar.transform.translationY));
                    break;
                case ConstraintLayout.b.a.LAYOUT_CONSTRAINT_BASELINE_TO_BOTTOM_OF /* 53 */:
                    c0168a.a(53, typedArray.getDimension(index, aVar.transform.translationZ));
                    break;
                case ConstraintLayout.b.a.LAYOUT_MARGIN_BASELINE /* 54 */:
                    c0168a.b(54, typedArray.getInt(index, aVar.layout.widthDefault));
                    break;
                case ConstraintLayout.b.a.LAYOUT_GONE_MARGIN_BASELINE /* 55 */:
                    c0168a.b(55, typedArray.getInt(index, aVar.layout.heightDefault));
                    break;
                case 56:
                    c0168a.b(56, typedArray.getDimensionPixelSize(index, aVar.layout.widthMax));
                    break;
                case 57:
                    c0168a.b(57, typedArray.getDimensionPixelSize(index, aVar.layout.heightMax));
                    break;
                case 58:
                    c0168a.b(58, typedArray.getDimensionPixelSize(index, aVar.layout.widthMin));
                    break;
                case 59:
                    c0168a.b(59, typedArray.getDimensionPixelSize(index, aVar.layout.heightMin));
                    break;
                case 60:
                    c0168a.a(60, typedArray.getFloat(index, aVar.transform.rotation));
                    break;
                case 62:
                    c0168a.b(62, typedArray.getDimensionPixelSize(index, aVar.layout.circleRadius));
                    break;
                case 63:
                    c0168a.a(63, typedArray.getFloat(index, aVar.layout.circleAngle));
                    break;
                case 64:
                    c0168a.b(64, n(typedArray, index, aVar.motion.mAnimateRelativeTo));
                    break;
                case 65:
                    if (typedArray.peekValue(index).type == 3) {
                        c0168a.c(65, typedArray.getString(index));
                    } else {
                        c0168a.c(65, androidx.constraintlayout.core.motion.utils.d.NAMED_EASING[typedArray.getInteger(index, 0)]);
                    }
                    break;
                case 66:
                    c0168a.b(66, typedArray.getInt(index, 0));
                    break;
                case ConstraintLayout.b.a.GUIDELINE_USE_RTL /* 67 */:
                    c0168a.a(67, typedArray.getFloat(index, aVar.motion.mPathRotate));
                    break;
                case 68:
                    c0168a.a(68, typedArray.getFloat(index, aVar.propertySet.mProgress));
                    break;
                case 69:
                    c0168a.a(69, typedArray.getFloat(index, 1.0f));
                    break;
                case 70:
                    c0168a.a(70, typedArray.getFloat(index, 1.0f));
                    break;
                case 71:
                    Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                    break;
                case 72:
                    c0168a.b(72, typedArray.getInt(index, aVar.layout.mBarrierDirection));
                    break;
                case 73:
                    c0168a.b(73, typedArray.getDimensionPixelSize(index, aVar.layout.mBarrierMargin));
                    break;
                case 74:
                    c0168a.c(74, typedArray.getString(index));
                    break;
                case 75:
                    c0168a.d(75, typedArray.getBoolean(index, aVar.layout.mBarrierAllowsGoneWidgets));
                    break;
                case 76:
                    c0168a.b(76, typedArray.getInt(index, aVar.motion.mPathMotionArc));
                    break;
                case IjkMediaMeta.FF_PROFILE_H264_MAIN /* 77 */:
                    c0168a.c(77, typedArray.getString(index));
                    break;
                case 78:
                    c0168a.b(78, typedArray.getInt(index, aVar.propertySet.mVisibilityMode));
                    break;
                case 79:
                    c0168a.a(79, typedArray.getFloat(index, aVar.motion.mMotionStagger));
                    break;
                case 80:
                    c0168a.d(80, typedArray.getBoolean(index, aVar.layout.constrainedWidth));
                    break;
                case 81:
                    c0168a.d(81, typedArray.getBoolean(index, aVar.layout.constrainedHeight));
                    break;
                case 82:
                    c0168a.b(82, typedArray.getInteger(index, aVar.motion.mAnimateCircleAngleTo));
                    break;
                case 83:
                    c0168a.b(83, n(typedArray, index, aVar.transform.transformPivotTarget));
                    break;
                case 84:
                    c0168a.b(84, typedArray.getInteger(index, aVar.motion.mQuantizeMotionSteps));
                    break;
                case 85:
                    c0168a.a(85, typedArray.getFloat(index, aVar.motion.mQuantizeMotionPhase));
                    break;
                case 86:
                    int i11 = typedArray.peekValue(index).type;
                    if (i11 == 1) {
                        aVar.motion.mQuantizeInterpolatorID = typedArray.getResourceId(index, -1);
                        c0168a.b(89, aVar.motion.mQuantizeInterpolatorID);
                        c cVar = aVar.motion;
                        if (cVar.mQuantizeInterpolatorID != -1) {
                            cVar.mQuantizeInterpolatorType = -2;
                            c0168a.b(88, -2);
                        }
                    } else if (i11 == 3) {
                        aVar.motion.mQuantizeInterpolatorString = typedArray.getString(index);
                        c0168a.c(90, aVar.motion.mQuantizeInterpolatorString);
                        if (aVar.motion.mQuantizeInterpolatorString.indexOf("/") > 0) {
                            aVar.motion.mQuantizeInterpolatorID = typedArray.getResourceId(index, -1);
                            c0168a.b(89, aVar.motion.mQuantizeInterpolatorID);
                            aVar.motion.mQuantizeInterpolatorType = -2;
                            c0168a.b(88, -2);
                        } else {
                            aVar.motion.mQuantizeInterpolatorType = -1;
                            c0168a.b(88, -1);
                        }
                    } else {
                        c cVar2 = aVar.motion;
                        cVar2.mQuantizeInterpolatorType = typedArray.getInteger(index, cVar2.mQuantizeInterpolatorID);
                        c0168a.b(88, aVar.motion.mQuantizeInterpolatorType);
                    }
                    break;
                case 87:
                    Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index) + "   " + f12105f.get(index));
                    break;
                case 93:
                    c0168a.b(93, typedArray.getDimensionPixelSize(index, aVar.layout.baselineMargin));
                    break;
                case 94:
                    c0168a.b(94, typedArray.getDimensionPixelSize(index, aVar.layout.goneBaselineMargin));
                    break;
                case 95:
                    o(c0168a, typedArray, index, 0);
                    break;
                case 96:
                    o(c0168a, typedArray, index, 1);
                    break;
                case 97:
                    c0168a.b(97, typedArray.getInt(index, aVar.layout.mWrapBehavior));
                    break;
                case 98:
                    if (MotionLayout.IS_IN_EDIT_MODE) {
                        int resourceId2 = typedArray.getResourceId(index, aVar.f12111a);
                        aVar.f12111a = resourceId2;
                        if (resourceId2 == -1) {
                            aVar.f12112b = typedArray.getString(index);
                        }
                    } else if (typedArray.peekValue(index).type == 3) {
                        aVar.f12112b = typedArray.getString(index);
                    } else {
                        aVar.f12111a = typedArray.getResourceId(index, aVar.f12111a);
                    }
                    break;
                case DatabaseUtils.STATEMENT_OTHER /* 99 */:
                    c0168a.d(99, typedArray.getBoolean(index, aVar.layout.guidelineUseRtl));
                    break;
            }
        }
    }

    public static void t(a aVar, int i10, float f10) {
        if (i10 == 19) {
            aVar.layout.guidePercent = f10;
            return;
        }
        if (i10 == 20) {
            aVar.layout.horizontalBias = f10;
            return;
        }
        if (i10 == 37) {
            aVar.layout.verticalBias = f10;
            return;
        }
        if (i10 == 60) {
            aVar.transform.rotation = f10;
            return;
        }
        if (i10 == 63) {
            aVar.layout.circleAngle = f10;
            return;
        }
        if (i10 == 79) {
            aVar.motion.mMotionStagger = f10;
            return;
        }
        if (i10 == 85) {
            aVar.motion.mQuantizeMotionPhase = f10;
            return;
        }
        if (i10 != 87) {
            if (i10 == 39) {
                aVar.layout.horizontalWeight = f10;
                return;
            }
            if (i10 == 40) {
                aVar.layout.verticalWeight = f10;
                return;
            }
            switch (i10) {
                case 43:
                    aVar.propertySet.alpha = f10;
                    break;
                case 44:
                    e eVar = aVar.transform;
                    eVar.elevation = f10;
                    eVar.applyElevation = true;
                    break;
                case 45:
                    aVar.transform.rotationX = f10;
                    break;
                case 46:
                    aVar.transform.rotationY = f10;
                    break;
                case 47:
                    aVar.transform.scaleX = f10;
                    break;
                case 48:
                    aVar.transform.scaleY = f10;
                    break;
                case ConstraintLayout.b.a.LAYOUT_EDITOR_ABSOLUTEX /* 49 */:
                    aVar.transform.transformPivotX = f10;
                    break;
                case 50:
                    aVar.transform.transformPivotY = f10;
                    break;
                case ConstraintLayout.b.a.LAYOUT_CONSTRAINT_TAG /* 51 */:
                    aVar.transform.translationX = f10;
                    break;
                case ConstraintLayout.b.a.LAYOUT_CONSTRAINT_BASELINE_TO_TOP_OF /* 52 */:
                    aVar.transform.translationY = f10;
                    break;
                case ConstraintLayout.b.a.LAYOUT_CONSTRAINT_BASELINE_TO_BOTTOM_OF /* 53 */:
                    aVar.transform.translationZ = f10;
                    break;
                default:
                    switch (i10) {
                        case ConstraintLayout.b.a.GUIDELINE_USE_RTL /* 67 */:
                            aVar.motion.mPathRotate = f10;
                            break;
                        case 68:
                            aVar.propertySet.mProgress = f10;
                            break;
                        case 69:
                            aVar.layout.widthPercent = f10;
                            break;
                        case 70:
                            aVar.layout.heightPercent = f10;
                            break;
                        default:
                            Log.w("ConstraintSet", "Unknown attribute 0x");
                            break;
                    }
                    break;
            }
        }
    }

    public static void u(a aVar, int i10, int i11) {
        if (i10 == 6) {
            aVar.layout.editorAbsoluteX = i11;
            return;
        }
        if (i10 == 7) {
            aVar.layout.editorAbsoluteY = i11;
            return;
        }
        if (i10 == 8) {
            aVar.layout.endMargin = i11;
            return;
        }
        if (i10 == 27) {
            aVar.layout.orientation = i11;
            return;
        }
        if (i10 == 28) {
            aVar.layout.rightMargin = i11;
            return;
        }
        if (i10 == 41) {
            aVar.layout.horizontalChainStyle = i11;
            return;
        }
        if (i10 == 42) {
            aVar.layout.verticalChainStyle = i11;
            return;
        }
        if (i10 == 61) {
            aVar.layout.circleConstraint = i11;
            return;
        }
        if (i10 == 62) {
            aVar.layout.circleRadius = i11;
            return;
        }
        if (i10 == 72) {
            aVar.layout.mBarrierDirection = i11;
            return;
        }
        if (i10 == 73) {
            aVar.layout.mBarrierMargin = i11;
            return;
        }
        switch (i10) {
            case 2:
                aVar.layout.bottomMargin = i11;
                break;
            case 11:
                aVar.layout.goneBottomMargin = i11;
                break;
            case 12:
                aVar.layout.goneEndMargin = i11;
                break;
            case 13:
                aVar.layout.goneLeftMargin = i11;
                break;
            case 14:
                aVar.layout.goneRightMargin = i11;
                break;
            case 15:
                aVar.layout.goneStartMargin = i11;
                break;
            case 16:
                aVar.layout.goneTopMargin = i11;
                break;
            case 17:
                aVar.layout.guideBegin = i11;
                break;
            case 18:
                aVar.layout.guideEnd = i11;
                break;
            case 31:
                aVar.layout.startMargin = i11;
                break;
            case 34:
                aVar.layout.topMargin = i11;
                break;
            case 38:
                aVar.f12111a = i11;
                break;
            case 64:
                aVar.motion.mAnimateRelativeTo = i11;
                break;
            case 66:
                aVar.motion.mDrawPath = i11;
                break;
            case 76:
                aVar.motion.mPathMotionArc = i11;
                break;
            case 78:
                aVar.propertySet.mVisibilityMode = i11;
                break;
            case 93:
                aVar.layout.baselineMargin = i11;
                break;
            case 94:
                aVar.layout.goneBaselineMargin = i11;
                break;
            case 97:
                aVar.layout.mWrapBehavior = i11;
                break;
            default:
                switch (i10) {
                    case 21:
                        aVar.layout.mHeight = i11;
                        break;
                    case 22:
                        aVar.propertySet.visibility = i11;
                        break;
                    case 23:
                        aVar.layout.mWidth = i11;
                        break;
                    case 24:
                        aVar.layout.leftMargin = i11;
                        break;
                    default:
                        switch (i10) {
                            case ConstraintLayout.b.a.LAYOUT_MARGIN_BASELINE /* 54 */:
                                aVar.layout.widthDefault = i11;
                                break;
                            case ConstraintLayout.b.a.LAYOUT_GONE_MARGIN_BASELINE /* 55 */:
                                aVar.layout.heightDefault = i11;
                                break;
                            case 56:
                                aVar.layout.widthMax = i11;
                                break;
                            case 57:
                                aVar.layout.heightMax = i11;
                                break;
                            case 58:
                                aVar.layout.widthMin = i11;
                                break;
                            case 59:
                                aVar.layout.heightMin = i11;
                                break;
                            default:
                                switch (i10) {
                                    case 82:
                                        aVar.motion.mAnimateCircleAngleTo = i11;
                                        break;
                                    case 83:
                                        aVar.transform.transformPivotTarget = i11;
                                        break;
                                    case 84:
                                        aVar.motion.mQuantizeMotionSteps = i11;
                                        break;
                                    default:
                                        switch (i10) {
                                            case 87:
                                                break;
                                            case IjkMediaMeta.FF_PROFILE_H264_EXTENDED /* 88 */:
                                                aVar.motion.mQuantizeInterpolatorType = i11;
                                                break;
                                            case 89:
                                                aVar.motion.mQuantizeInterpolatorID = i11;
                                                break;
                                            default:
                                                Log.w("ConstraintSet", "Unknown attribute 0x");
                                                break;
                                        }
                                        break;
                                }
                                break;
                        }
                        break;
                }
                break;
        }
    }

    public static void v(a aVar, int i10, String str) {
        if (i10 == 5) {
            aVar.layout.dimensionRatio = str;
            return;
        }
        if (i10 == 65) {
            aVar.motion.mTransitionEasing = str;
            return;
        }
        if (i10 == 74) {
            C0169b c0169b = aVar.layout;
            c0169b.mReferenceIdString = str;
            c0169b.mReferenceIds = null;
        } else if (i10 == 77) {
            aVar.layout.mConstraintTag = str;
        } else if (i10 != 87) {
            if (i10 != 90) {
                Log.w("ConstraintSet", "Unknown attribute 0x");
            } else {
                aVar.motion.mQuantizeInterpolatorString = str;
            }
        }
    }

    public static void w(a aVar, int i10, boolean z10) {
        if (i10 == 44) {
            aVar.transform.applyElevation = z10;
            return;
        }
        if (i10 == 75) {
            aVar.layout.mBarrierAllowsGoneWidgets = z10;
            return;
        }
        if (i10 != 87) {
            if (i10 == 80) {
                aVar.layout.constrainedWidth = z10;
            } else if (i10 != 81) {
                Log.w("ConstraintSet", "Unknown attribute 0x");
            } else {
                aVar.layout.constrainedHeight = z10;
            }
        }
    }

    public static String[] y(String str) {
        char[] charArray = str.toCharArray();
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        boolean z10 = false;
        for (int i11 = 0; i11 < charArray.length; i11++) {
            char c10 = charArray[i11];
            if (c10 == ',' && !z10) {
                arrayList.add(new String(charArray, i10, i11 - i10));
                i10 = i11 + 1;
            } else if (c10 == '\"') {
                z10 = !z10;
            }
        }
        arrayList.add(new String(charArray, i10, charArray.length - i10));
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    public void addColorAttributes(String... strArr) {
        h(ConstraintAttribute.AttributeType.COLOR_TYPE, strArr);
    }

    public void addFloatAttributes(String... strArr) {
        h(ConstraintAttribute.AttributeType.FLOAT_TYPE, strArr);
    }

    public void addIntAttributes(String... strArr) {
        h(ConstraintAttribute.AttributeType.INT_TYPE, strArr);
    }

    public void addStringAttributes(String... strArr) {
        h(ConstraintAttribute.AttributeType.STRING_TYPE, strArr);
    }

    public void addToHorizontalChain(int i10, int i11, int i12) {
        connect(i10, 1, i11, i11 == 0 ? 1 : 2, 0);
        connect(i10, 2, i12, i12 == 0 ? 2 : 1, 0);
        if (i11 != 0) {
            connect(i11, 2, i10, 1, 0);
        }
        if (i12 != 0) {
            connect(i12, 1, i10, 2, 0);
        }
    }

    public void addToHorizontalChainRTL(int i10, int i11, int i12) {
        connect(i10, 6, i11, i11 == 0 ? 6 : 7, 0);
        connect(i10, 7, i12, i12 == 0 ? 7 : 6, 0);
        if (i11 != 0) {
            connect(i11, 7, i10, 6, 0);
        }
        if (i12 != 0) {
            connect(i12, 6, i10, 7, 0);
        }
    }

    public void addToVerticalChain(int i10, int i11, int i12) {
        connect(i10, 3, i11, i11 == 0 ? 3 : 4, 0);
        connect(i10, 4, i12, i12 == 0 ? 4 : 3, 0);
        if (i11 != 0) {
            connect(i11, 4, i10, 3, 0);
        }
        if (i12 != 0) {
            connect(i12, 3, i10, 4, 0);
        }
    }

    public void applyCustomAttributes(ConstraintLayout constraintLayout) {
        a aVar;
        int childCount = constraintLayout.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = constraintLayout.getChildAt(i10);
            int id2 = childAt.getId();
            if (!this.f12110d.containsKey(Integer.valueOf(id2))) {
                Log.w("ConstraintSet", "id unknown " + androidx.constraintlayout.motion.widget.b.getName(childAt));
            } else {
                if (this.f12109c && id2 == -1) {
                    throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
                }
                if (this.f12110d.containsKey(Integer.valueOf(id2)) && (aVar = (a) this.f12110d.get(Integer.valueOf(id2))) != null) {
                    ConstraintAttribute.setAttributes(childAt, aVar.mCustomConstraints);
                }
            }
        }
    }

    public void applyDeltaFrom(b bVar) {
        for (a aVar : bVar.f12110d.values()) {
            if (aVar.f12113c != null) {
                if (aVar.f12112b != null) {
                    Iterator it = this.f12110d.keySet().iterator();
                    while (it.hasNext()) {
                        a constraint = getConstraint(((Integer) it.next()).intValue());
                        String str = constraint.layout.mConstraintTag;
                        if (str != null && aVar.f12112b.matches(str)) {
                            aVar.f12113c.e(constraint);
                            constraint.mCustomConstraints.putAll((HashMap) aVar.mCustomConstraints.clone());
                        }
                    }
                } else {
                    aVar.f12113c.e(getConstraint(aVar.f12111a));
                }
            }
        }
    }

    public void applyTo(ConstraintLayout constraintLayout) {
        i(constraintLayout, true);
        constraintLayout.setConstraintSet(null);
        constraintLayout.requestLayout();
    }

    public void applyToHelper(ConstraintHelper constraintHelper, ConstraintWidget constraintWidget, ConstraintLayout.b bVar, SparseArray<ConstraintWidget> sparseArray) {
        a aVar;
        int id2 = constraintHelper.getId();
        if (this.f12110d.containsKey(Integer.valueOf(id2)) && (aVar = (a) this.f12110d.get(Integer.valueOf(id2))) != null && (constraintWidget instanceof h)) {
            constraintHelper.loadParameters(aVar, (h) constraintWidget, bVar, sparseArray);
        }
    }

    public void applyToLayoutParams(int i10, ConstraintLayout.b bVar) {
        a aVar;
        if (!this.f12110d.containsKey(Integer.valueOf(i10)) || (aVar = (a) this.f12110d.get(Integer.valueOf(i10))) == null) {
            return;
        }
        aVar.applyTo(bVar);
    }

    public void applyToWithoutCustom(ConstraintLayout constraintLayout) {
        i(constraintLayout, false);
        constraintLayout.setConstraintSet(null);
    }

    public void center(int i10, int i11, int i12, int i13, int i14, int i15, int i16, float f10) {
        if (i13 < 0) {
            throw new IllegalArgumentException("margin must be > 0");
        }
        if (i16 < 0) {
            throw new IllegalArgumentException("margin must be > 0");
        }
        if (f10 <= 0.0f || f10 > 1.0f) {
            throw new IllegalArgumentException("bias must be between 0 and 1 inclusive");
        }
        if (i12 == 1 || i12 == 2) {
            connect(i10, 1, i11, i12, i13);
            connect(i10, 2, i14, i15, i16);
            a aVar = (a) this.f12110d.get(Integer.valueOf(i10));
            if (aVar != null) {
                aVar.layout.horizontalBias = f10;
                return;
            }
            return;
        }
        if (i12 == 6 || i12 == 7) {
            connect(i10, 6, i11, i12, i13);
            connect(i10, 7, i14, i15, i16);
            a aVar2 = (a) this.f12110d.get(Integer.valueOf(i10));
            if (aVar2 != null) {
                aVar2.layout.horizontalBias = f10;
                return;
            }
            return;
        }
        connect(i10, 3, i11, i12, i13);
        connect(i10, 4, i14, i15, i16);
        a aVar3 = (a) this.f12110d.get(Integer.valueOf(i10));
        if (aVar3 != null) {
            aVar3.layout.verticalBias = f10;
        }
    }

    public void centerHorizontally(int i10, int i11, int i12, int i13, int i14, int i15, int i16, float f10) {
        connect(i10, 1, i11, i12, i13);
        connect(i10, 2, i14, i15, i16);
        a aVar = (a) this.f12110d.get(Integer.valueOf(i10));
        if (aVar != null) {
            aVar.layout.horizontalBias = f10;
        }
    }

    public void centerHorizontallyRtl(int i10, int i11, int i12, int i13, int i14, int i15, int i16, float f10) {
        connect(i10, 6, i11, i12, i13);
        connect(i10, 7, i14, i15, i16);
        a aVar = (a) this.f12110d.get(Integer.valueOf(i10));
        if (aVar != null) {
            aVar.layout.horizontalBias = f10;
        }
    }

    public void centerVertically(int i10, int i11, int i12, int i13, int i14, int i15, int i16, float f10) {
        connect(i10, 3, i11, i12, i13);
        connect(i10, 4, i14, i15, i16);
        a aVar = (a) this.f12110d.get(Integer.valueOf(i10));
        if (aVar != null) {
            aVar.layout.verticalBias = f10;
        }
    }

    public void clear(int i10) {
        this.f12110d.remove(Integer.valueOf(i10));
    }

    public void clone(Context context, int i10) {
        clone((ConstraintLayout) LayoutInflater.from(context).inflate(i10, (ViewGroup) null));
    }

    public void connect(int i10, int i11, int i12, int i13, int i14) {
        if (!this.f12110d.containsKey(Integer.valueOf(i10))) {
            this.f12110d.put(Integer.valueOf(i10), new a());
        }
        a aVar = (a) this.f12110d.get(Integer.valueOf(i10));
        if (aVar == null) {
            return;
        }
        switch (i11) {
            case 1:
                if (i13 == 1) {
                    C0169b c0169b = aVar.layout;
                    c0169b.leftToLeft = i12;
                    c0169b.leftToRight = -1;
                } else {
                    if (i13 != 2) {
                        throw new IllegalArgumentException("Left to " + x(i13) + " undefined");
                    }
                    C0169b c0169b2 = aVar.layout;
                    c0169b2.leftToRight = i12;
                    c0169b2.leftToLeft = -1;
                }
                aVar.layout.leftMargin = i14;
                return;
            case 2:
                if (i13 == 1) {
                    C0169b c0169b3 = aVar.layout;
                    c0169b3.rightToLeft = i12;
                    c0169b3.rightToRight = -1;
                } else {
                    if (i13 != 2) {
                        throw new IllegalArgumentException("right to " + x(i13) + " undefined");
                    }
                    C0169b c0169b4 = aVar.layout;
                    c0169b4.rightToRight = i12;
                    c0169b4.rightToLeft = -1;
                }
                aVar.layout.rightMargin = i14;
                return;
            case 3:
                if (i13 == 3) {
                    C0169b c0169b5 = aVar.layout;
                    c0169b5.topToTop = i12;
                    c0169b5.topToBottom = -1;
                    c0169b5.baselineToBaseline = -1;
                    c0169b5.baselineToTop = -1;
                    c0169b5.baselineToBottom = -1;
                } else {
                    if (i13 != 4) {
                        throw new IllegalArgumentException("right to " + x(i13) + " undefined");
                    }
                    C0169b c0169b6 = aVar.layout;
                    c0169b6.topToBottom = i12;
                    c0169b6.topToTop = -1;
                    c0169b6.baselineToBaseline = -1;
                    c0169b6.baselineToTop = -1;
                    c0169b6.baselineToBottom = -1;
                }
                aVar.layout.topMargin = i14;
                return;
            case 4:
                if (i13 == 4) {
                    C0169b c0169b7 = aVar.layout;
                    c0169b7.bottomToBottom = i12;
                    c0169b7.bottomToTop = -1;
                    c0169b7.baselineToBaseline = -1;
                    c0169b7.baselineToTop = -1;
                    c0169b7.baselineToBottom = -1;
                } else {
                    if (i13 != 3) {
                        throw new IllegalArgumentException("right to " + x(i13) + " undefined");
                    }
                    C0169b c0169b8 = aVar.layout;
                    c0169b8.bottomToTop = i12;
                    c0169b8.bottomToBottom = -1;
                    c0169b8.baselineToBaseline = -1;
                    c0169b8.baselineToTop = -1;
                    c0169b8.baselineToBottom = -1;
                }
                aVar.layout.bottomMargin = i14;
                return;
            case 5:
                if (i13 == 5) {
                    C0169b c0169b9 = aVar.layout;
                    c0169b9.baselineToBaseline = i12;
                    c0169b9.bottomToBottom = -1;
                    c0169b9.bottomToTop = -1;
                    c0169b9.topToTop = -1;
                    c0169b9.topToBottom = -1;
                    return;
                }
                if (i13 == 3) {
                    C0169b c0169b10 = aVar.layout;
                    c0169b10.baselineToTop = i12;
                    c0169b10.bottomToBottom = -1;
                    c0169b10.bottomToTop = -1;
                    c0169b10.topToTop = -1;
                    c0169b10.topToBottom = -1;
                    return;
                }
                if (i13 != 4) {
                    throw new IllegalArgumentException("right to " + x(i13) + " undefined");
                }
                C0169b c0169b11 = aVar.layout;
                c0169b11.baselineToBottom = i12;
                c0169b11.bottomToBottom = -1;
                c0169b11.bottomToTop = -1;
                c0169b11.topToTop = -1;
                c0169b11.topToBottom = -1;
                return;
            case 6:
                if (i13 == 6) {
                    C0169b c0169b12 = aVar.layout;
                    c0169b12.startToStart = i12;
                    c0169b12.startToEnd = -1;
                } else {
                    if (i13 != 7) {
                        throw new IllegalArgumentException("right to " + x(i13) + " undefined");
                    }
                    C0169b c0169b13 = aVar.layout;
                    c0169b13.startToEnd = i12;
                    c0169b13.startToStart = -1;
                }
                aVar.layout.startMargin = i14;
                return;
            case 7:
                if (i13 == 7) {
                    C0169b c0169b14 = aVar.layout;
                    c0169b14.endToEnd = i12;
                    c0169b14.endToStart = -1;
                } else {
                    if (i13 != 6) {
                        throw new IllegalArgumentException("right to " + x(i13) + " undefined");
                    }
                    C0169b c0169b15 = aVar.layout;
                    c0169b15.endToStart = i12;
                    c0169b15.endToEnd = -1;
                }
                aVar.layout.endMargin = i14;
                return;
            default:
                throw new IllegalArgumentException(x(i11) + " to " + x(i13) + " unknown");
        }
    }

    public void constrainCircle(int i10, int i11, int i12, float f10) {
        C0169b c0169b = m(i10).layout;
        c0169b.circleConstraint = i11;
        c0169b.circleRadius = i12;
        c0169b.circleAngle = f10;
    }

    public void constrainDefaultHeight(int i10, int i11) {
        m(i10).layout.heightDefault = i11;
    }

    public void constrainDefaultWidth(int i10, int i11) {
        m(i10).layout.widthDefault = i11;
    }

    public void constrainHeight(int i10, int i11) {
        m(i10).layout.mHeight = i11;
    }

    public void constrainMaxHeight(int i10, int i11) {
        m(i10).layout.heightMax = i11;
    }

    public void constrainMaxWidth(int i10, int i11) {
        m(i10).layout.widthMax = i11;
    }

    public void constrainMinHeight(int i10, int i11) {
        m(i10).layout.heightMin = i11;
    }

    public void constrainMinWidth(int i10, int i11) {
        m(i10).layout.widthMin = i11;
    }

    public void constrainPercentHeight(int i10, float f10) {
        m(i10).layout.heightPercent = f10;
    }

    public void constrainPercentWidth(int i10, float f10) {
        m(i10).layout.widthPercent = f10;
    }

    public void constrainWidth(int i10, int i11) {
        m(i10).layout.mWidth = i11;
    }

    public void constrainedHeight(int i10, boolean z10) {
        m(i10).layout.constrainedHeight = z10;
    }

    public void constrainedWidth(int i10, boolean z10) {
        m(i10).layout.constrainedWidth = z10;
    }

    public void create(int i10, int i11) {
        C0169b c0169b = m(i10).layout;
        c0169b.mIsGuideline = true;
        c0169b.orientation = i11;
    }

    public void createBarrier(int i10, int i11, int i12, int... iArr) {
        C0169b c0169b = m(i10).layout;
        c0169b.mHelperType = 1;
        c0169b.mBarrierDirection = i11;
        c0169b.mBarrierMargin = i12;
        c0169b.mIsGuideline = false;
        c0169b.mReferenceIds = iArr;
    }

    public void createHorizontalChain(int i10, int i11, int i12, int i13, int[] iArr, float[] fArr, int i14) {
        k(i10, i11, i12, i13, iArr, fArr, i14, 1, 2);
    }

    public void createHorizontalChainRtl(int i10, int i11, int i12, int i13, int[] iArr, float[] fArr, int i14) {
        k(i10, i11, i12, i13, iArr, fArr, i14, 6, 7);
    }

    public void createVerticalChain(int i10, int i11, int i12, int i13, int[] iArr, float[] fArr, int i14) {
        if (iArr.length < 2) {
            throw new IllegalArgumentException("must have 2 or more widgets in a chain");
        }
        if (fArr != null && fArr.length != iArr.length) {
            throw new IllegalArgumentException("must have 2 or more widgets in a chain");
        }
        if (fArr != null) {
            m(iArr[0]).layout.verticalWeight = fArr[0];
        }
        m(iArr[0]).layout.verticalChainStyle = i14;
        connect(iArr[0], 3, i10, i11, 0);
        for (int i15 = 1; i15 < iArr.length; i15++) {
            int i16 = i15 - 1;
            connect(iArr[i15], 3, iArr[i16], 4, 0);
            connect(iArr[i16], 4, iArr[i15], 3, 0);
            if (fArr != null) {
                m(iArr[i15]).layout.verticalWeight = fArr[i15];
            }
        }
        connect(iArr[iArr.length - 1], 4, i12, i13, 0);
    }

    public void dump(r rVar, int... iArr) {
        HashSet hashSet;
        Set setKeySet = this.f12110d.keySet();
        if (iArr.length != 0) {
            hashSet = new HashSet();
            for (int i10 : iArr) {
                hashSet.add(Integer.valueOf(i10));
            }
        } else {
            hashSet = new HashSet(setKeySet);
        }
        System.out.println(hashSet.size() + " constraints");
        StringBuilder sb2 = new StringBuilder();
        for (Integer num : (Integer[]) hashSet.toArray(new Integer[0])) {
            a aVar = (a) this.f12110d.get(num);
            if (aVar != null) {
                sb2.append("<Constraint id=");
                sb2.append(num);
                sb2.append(" \n");
                aVar.layout.dump(rVar, sb2);
                sb2.append("/>\n");
            }
        }
        System.out.println(sb2.toString());
    }

    public boolean getApplyElevation(int i10) {
        return m(i10).transform.applyElevation;
    }

    public a getConstraint(int i10) {
        if (this.f12110d.containsKey(Integer.valueOf(i10))) {
            return (a) this.f12110d.get(Integer.valueOf(i10));
        }
        return null;
    }

    public HashMap<String, ConstraintAttribute> getCustomAttributeSet() {
        return this.f12108b;
    }

    public int getHeight(int i10) {
        return m(i10).layout.mHeight;
    }

    public int[] getKnownIds() {
        Integer[] numArr = (Integer[]) this.f12110d.keySet().toArray(new Integer[0]);
        int length = numArr.length;
        int[] iArr = new int[length];
        for (int i10 = 0; i10 < length; i10++) {
            iArr[i10] = numArr[i10].intValue();
        }
        return iArr;
    }

    public a getParameters(int i10) {
        return m(i10);
    }

    public int[] getReferencedIds(int i10) {
        int[] iArr = m(i10).layout.mReferenceIds;
        return iArr == null ? new int[0] : Arrays.copyOf(iArr, iArr.length);
    }

    public int getVisibility(int i10) {
        return m(i10).propertySet.visibility;
    }

    public int getVisibilityMode(int i10) {
        return m(i10).propertySet.mVisibilityMode;
    }

    public int getWidth(int i10) {
        return m(i10).layout.mWidth;
    }

    public final void h(ConstraintAttribute.AttributeType attributeType, String... strArr) {
        for (int i10 = 0; i10 < strArr.length; i10++) {
            if (this.f12108b.containsKey(strArr[i10])) {
                ConstraintAttribute constraintAttribute = (ConstraintAttribute) this.f12108b.get(strArr[i10]);
                if (constraintAttribute != null && constraintAttribute.getType() != attributeType) {
                    throw new IllegalArgumentException("ConstraintAttribute is already a " + constraintAttribute.getType().name());
                }
            } else {
                this.f12108b.put(strArr[i10], new ConstraintAttribute(strArr[i10], attributeType));
            }
        }
    }

    public void i(ConstraintLayout constraintLayout, boolean z10) {
        int childCount = constraintLayout.getChildCount();
        HashSet<Integer> hashSet = new HashSet(this.f12110d.keySet());
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = constraintLayout.getChildAt(i10);
            int id2 = childAt.getId();
            if (!this.f12110d.containsKey(Integer.valueOf(id2))) {
                Log.w("ConstraintSet", "id unknown " + androidx.constraintlayout.motion.widget.b.getName(childAt));
            } else {
                if (this.f12109c && id2 == -1) {
                    throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
                }
                if (id2 != -1 && this.f12110d.containsKey(Integer.valueOf(id2))) {
                    hashSet.remove(Integer.valueOf(id2));
                    a aVar = (a) this.f12110d.get(Integer.valueOf(id2));
                    if (aVar != null) {
                        if (childAt instanceof Barrier) {
                            aVar.layout.mHelperType = 1;
                            Barrier barrier = (Barrier) childAt;
                            barrier.setId(id2);
                            barrier.setType(aVar.layout.mBarrierDirection);
                            barrier.setMargin(aVar.layout.mBarrierMargin);
                            barrier.setAllowsGoneWidget(aVar.layout.mBarrierAllowsGoneWidgets);
                            C0169b c0169b = aVar.layout;
                            int[] iArr = c0169b.mReferenceIds;
                            if (iArr != null) {
                                barrier.setReferencedIds(iArr);
                            } else {
                                String str = c0169b.mReferenceIdString;
                                if (str != null) {
                                    c0169b.mReferenceIds = j(barrier, str);
                                    barrier.setReferencedIds(aVar.layout.mReferenceIds);
                                }
                            }
                        }
                        ConstraintLayout.b bVar = (ConstraintLayout.b) childAt.getLayoutParams();
                        bVar.validate();
                        aVar.applyTo(bVar);
                        if (z10) {
                            ConstraintAttribute.setAttributes(childAt, aVar.mCustomConstraints);
                        }
                        childAt.setLayoutParams(bVar);
                        d dVar = aVar.propertySet;
                        if (dVar.mVisibilityMode == 0) {
                            childAt.setVisibility(dVar.visibility);
                        }
                        childAt.setAlpha(aVar.propertySet.alpha);
                        childAt.setRotation(aVar.transform.rotation);
                        childAt.setRotationX(aVar.transform.rotationX);
                        childAt.setRotationY(aVar.transform.rotationY);
                        childAt.setScaleX(aVar.transform.scaleX);
                        childAt.setScaleY(aVar.transform.scaleY);
                        e eVar = aVar.transform;
                        if (eVar.transformPivotTarget != -1) {
                            if (((View) childAt.getParent()).findViewById(aVar.transform.transformPivotTarget) != null) {
                                float top = (r4.getTop() + r4.getBottom()) / 2.0f;
                                float left = (r4.getLeft() + r4.getRight()) / 2.0f;
                                if (childAt.getRight() - childAt.getLeft() > 0 && childAt.getBottom() - childAt.getTop() > 0) {
                                    childAt.setPivotX(left - childAt.getLeft());
                                    childAt.setPivotY(top - childAt.getTop());
                                }
                            }
                        } else {
                            if (!Float.isNaN(eVar.transformPivotX)) {
                                childAt.setPivotX(aVar.transform.transformPivotX);
                            }
                            if (!Float.isNaN(aVar.transform.transformPivotY)) {
                                childAt.setPivotY(aVar.transform.transformPivotY);
                            }
                        }
                        childAt.setTranslationX(aVar.transform.translationX);
                        childAt.setTranslationY(aVar.transform.translationY);
                        childAt.setTranslationZ(aVar.transform.translationZ);
                        e eVar2 = aVar.transform;
                        if (eVar2.applyElevation) {
                            childAt.setElevation(eVar2.elevation);
                        }
                    }
                }
            }
        }
        for (Integer num : hashSet) {
            a aVar2 = (a) this.f12110d.get(num);
            if (aVar2 != null) {
                if (aVar2.layout.mHelperType == 1) {
                    Barrier barrier2 = new Barrier(constraintLayout.getContext());
                    barrier2.setId(num.intValue());
                    C0169b c0169b2 = aVar2.layout;
                    int[] iArr2 = c0169b2.mReferenceIds;
                    if (iArr2 != null) {
                        barrier2.setReferencedIds(iArr2);
                    } else {
                        String str2 = c0169b2.mReferenceIdString;
                        if (str2 != null) {
                            c0169b2.mReferenceIds = j(barrier2, str2);
                            barrier2.setReferencedIds(aVar2.layout.mReferenceIds);
                        }
                    }
                    barrier2.setType(aVar2.layout.mBarrierDirection);
                    barrier2.setMargin(aVar2.layout.mBarrierMargin);
                    ConstraintLayout.b bVarGenerateDefaultLayoutParams = constraintLayout.generateDefaultLayoutParams();
                    barrier2.validateParams();
                    aVar2.applyTo(bVarGenerateDefaultLayoutParams);
                    constraintLayout.addView(barrier2, bVarGenerateDefaultLayoutParams);
                }
                if (aVar2.layout.mIsGuideline) {
                    View guideline = new Guideline(constraintLayout.getContext());
                    guideline.setId(num.intValue());
                    ConstraintLayout.b bVarGenerateDefaultLayoutParams2 = constraintLayout.generateDefaultLayoutParams();
                    aVar2.applyTo(bVarGenerateDefaultLayoutParams2);
                    constraintLayout.addView(guideline, bVarGenerateDefaultLayoutParams2);
                }
            }
        }
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt2 = constraintLayout.getChildAt(i11);
            if (childAt2 instanceof ConstraintHelper) {
                ((ConstraintHelper) childAt2).applyLayoutFeaturesInConstraintSet(constraintLayout);
            }
        }
    }

    public boolean isForceId() {
        return this.f12109c;
    }

    public final int[] j(View view, String str) {
        int iIntValue;
        Object designInformation;
        String[] strArrSplit = str.split(",");
        Context context = view.getContext();
        int[] iArr = new int[strArrSplit.length];
        int i10 = 0;
        int i11 = 0;
        while (i10 < strArrSplit.length) {
            String strTrim = strArrSplit[i10].trim();
            try {
                iIntValue = R$id.class.getField(strTrim).getInt(null);
            } catch (Exception unused) {
                iIntValue = 0;
            }
            if (iIntValue == 0) {
                iIntValue = context.getResources().getIdentifier(strTrim, "id", context.getPackageName());
            }
            if (iIntValue == 0 && view.isInEditMode() && (view.getParent() instanceof ConstraintLayout) && (designInformation = ((ConstraintLayout) view.getParent()).getDesignInformation(0, strTrim)) != null && (designInformation instanceof Integer)) {
                iIntValue = ((Integer) designInformation).intValue();
            }
            iArr[i11] = iIntValue;
            i10++;
            i11++;
        }
        return i11 != strArrSplit.length ? Arrays.copyOf(iArr, i11) : iArr;
    }

    public final void k(int i10, int i11, int i12, int i13, int[] iArr, float[] fArr, int i14, int i15, int i16) {
        if (iArr.length < 2) {
            throw new IllegalArgumentException("must have 2 or more widgets in a chain");
        }
        if (fArr != null && fArr.length != iArr.length) {
            throw new IllegalArgumentException("must have 2 or more widgets in a chain");
        }
        if (fArr != null) {
            m(iArr[0]).layout.horizontalWeight = fArr[0];
        }
        m(iArr[0]).layout.horizontalChainStyle = i14;
        connect(iArr[0], i15, i10, i11, -1);
        for (int i17 = 1; i17 < iArr.length; i17++) {
            int i18 = i17 - 1;
            connect(iArr[i17], i15, iArr[i18], i16, -1);
            connect(iArr[i18], i16, iArr[i17], i15, -1);
            if (fArr != null) {
                m(iArr[i17]).layout.horizontalWeight = fArr[i17];
            }
        }
        connect(iArr[iArr.length - 1], i16, i12, i13, -1);
    }

    public final a l(Context context, AttributeSet attributeSet, boolean z10) {
        a aVar = new a();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, z10 ? R$styleable.ConstraintOverride : R$styleable.Constraint);
        r(context, aVar, typedArrayObtainStyledAttributes, z10);
        typedArrayObtainStyledAttributes.recycle();
        return aVar;
    }

    public void load(Context context, int i10) {
        XmlResourceParser xml = context.getResources().getXml(i10);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 0) {
                    xml.getName();
                } else if (eventType == 2) {
                    String name = xml.getName();
                    a aVarL = l(context, Xml.asAttributeSet(xml), false);
                    if (name.equalsIgnoreCase("Guideline")) {
                        aVarL.layout.mIsGuideline = true;
                    }
                    this.f12110d.put(Integer.valueOf(aVarL.f12111a), aVarL);
                }
            }
        } catch (IOException e10) {
            e10.printStackTrace();
        } catch (XmlPullParserException e11) {
            e11.printStackTrace();
        }
    }

    public final a m(int i10) {
        if (!this.f12110d.containsKey(Integer.valueOf(i10))) {
            this.f12110d.put(Integer.valueOf(i10), new a());
        }
        return (a) this.f12110d.get(Integer.valueOf(i10));
    }

    public void parseColorAttributes(a aVar, String str) {
        String[] strArrSplit = str.split(",");
        for (int i10 = 0; i10 < strArrSplit.length; i10++) {
            String[] strArrSplit2 = strArrSplit[i10].split("=");
            if (strArrSplit2.length != 2) {
                Log.w("ConstraintSet", " Unable to parse " + strArrSplit[i10]);
            } else {
                aVar.l(strArrSplit2[0], Color.parseColor(strArrSplit2[1]));
            }
        }
    }

    public void parseFloatAttributes(a aVar, String str) {
        String[] strArrSplit = str.split(",");
        for (int i10 = 0; i10 < strArrSplit.length; i10++) {
            String[] strArrSplit2 = strArrSplit[i10].split("=");
            if (strArrSplit2.length != 2) {
                Log.w("ConstraintSet", " Unable to parse " + strArrSplit[i10]);
            } else {
                aVar.m(strArrSplit2[0], Float.parseFloat(strArrSplit2[1]));
            }
        }
    }

    public void parseIntAttributes(a aVar, String str) {
        String[] strArrSplit = str.split(",");
        for (int i10 = 0; i10 < strArrSplit.length; i10++) {
            String[] strArrSplit2 = strArrSplit[i10].split("=");
            if (strArrSplit2.length != 2) {
                Log.w("ConstraintSet", " Unable to parse " + strArrSplit[i10]);
            } else {
                aVar.m(strArrSplit2[0], Integer.decode(strArrSplit2[1]).intValue());
            }
        }
    }

    public void parseStringAttributes(a aVar, String str) {
        String[] strArrY = y(str);
        for (int i10 = 0; i10 < strArrY.length; i10++) {
            String[] strArrSplit = strArrY[i10].split("=");
            Log.w("ConstraintSet", " Unable to parse " + strArrY[i10]);
            aVar.o(strArrSplit[0], strArrSplit[1]);
        }
    }

    public final void r(Context context, a aVar, TypedArray typedArray, boolean z10) {
        if (z10) {
            s(context, aVar, typedArray);
            return;
        }
        int indexCount = typedArray.getIndexCount();
        for (int i10 = 0; i10 < indexCount; i10++) {
            int index = typedArray.getIndex(i10);
            if (index != R$styleable.Constraint_android_id && R$styleable.Constraint_android_layout_marginStart != index && R$styleable.Constraint_android_layout_marginEnd != index) {
                aVar.motion.mApply = true;
                aVar.layout.mApply = true;
                aVar.propertySet.mApply = true;
                aVar.transform.mApply = true;
            }
            switch (f12105f.get(index)) {
                case 1:
                    C0169b c0169b = aVar.layout;
                    c0169b.baselineToBaseline = n(typedArray, index, c0169b.baselineToBaseline);
                    break;
                case 2:
                    C0169b c0169b2 = aVar.layout;
                    c0169b2.bottomMargin = typedArray.getDimensionPixelSize(index, c0169b2.bottomMargin);
                    break;
                case 3:
                    C0169b c0169b3 = aVar.layout;
                    c0169b3.bottomToBottom = n(typedArray, index, c0169b3.bottomToBottom);
                    break;
                case 4:
                    C0169b c0169b4 = aVar.layout;
                    c0169b4.bottomToTop = n(typedArray, index, c0169b4.bottomToTop);
                    break;
                case 5:
                    aVar.layout.dimensionRatio = typedArray.getString(index);
                    break;
                case 6:
                    C0169b c0169b5 = aVar.layout;
                    c0169b5.editorAbsoluteX = typedArray.getDimensionPixelOffset(index, c0169b5.editorAbsoluteX);
                    break;
                case 7:
                    C0169b c0169b6 = aVar.layout;
                    c0169b6.editorAbsoluteY = typedArray.getDimensionPixelOffset(index, c0169b6.editorAbsoluteY);
                    break;
                case 8:
                    C0169b c0169b7 = aVar.layout;
                    c0169b7.endMargin = typedArray.getDimensionPixelSize(index, c0169b7.endMargin);
                    break;
                case 9:
                    C0169b c0169b8 = aVar.layout;
                    c0169b8.endToEnd = n(typedArray, index, c0169b8.endToEnd);
                    break;
                case 10:
                    C0169b c0169b9 = aVar.layout;
                    c0169b9.endToStart = n(typedArray, index, c0169b9.endToStart);
                    break;
                case 11:
                    C0169b c0169b10 = aVar.layout;
                    c0169b10.goneBottomMargin = typedArray.getDimensionPixelSize(index, c0169b10.goneBottomMargin);
                    break;
                case 12:
                    C0169b c0169b11 = aVar.layout;
                    c0169b11.goneEndMargin = typedArray.getDimensionPixelSize(index, c0169b11.goneEndMargin);
                    break;
                case 13:
                    C0169b c0169b12 = aVar.layout;
                    c0169b12.goneLeftMargin = typedArray.getDimensionPixelSize(index, c0169b12.goneLeftMargin);
                    break;
                case 14:
                    C0169b c0169b13 = aVar.layout;
                    c0169b13.goneRightMargin = typedArray.getDimensionPixelSize(index, c0169b13.goneRightMargin);
                    break;
                case 15:
                    C0169b c0169b14 = aVar.layout;
                    c0169b14.goneStartMargin = typedArray.getDimensionPixelSize(index, c0169b14.goneStartMargin);
                    break;
                case 16:
                    C0169b c0169b15 = aVar.layout;
                    c0169b15.goneTopMargin = typedArray.getDimensionPixelSize(index, c0169b15.goneTopMargin);
                    break;
                case 17:
                    C0169b c0169b16 = aVar.layout;
                    c0169b16.guideBegin = typedArray.getDimensionPixelOffset(index, c0169b16.guideBegin);
                    break;
                case 18:
                    C0169b c0169b17 = aVar.layout;
                    c0169b17.guideEnd = typedArray.getDimensionPixelOffset(index, c0169b17.guideEnd);
                    break;
                case 19:
                    C0169b c0169b18 = aVar.layout;
                    c0169b18.guidePercent = typedArray.getFloat(index, c0169b18.guidePercent);
                    break;
                case 20:
                    C0169b c0169b19 = aVar.layout;
                    c0169b19.horizontalBias = typedArray.getFloat(index, c0169b19.horizontalBias);
                    break;
                case 21:
                    C0169b c0169b20 = aVar.layout;
                    c0169b20.mHeight = typedArray.getLayoutDimension(index, c0169b20.mHeight);
                    break;
                case 22:
                    d dVar = aVar.propertySet;
                    dVar.visibility = typedArray.getInt(index, dVar.visibility);
                    d dVar2 = aVar.propertySet;
                    dVar2.visibility = f12104e[dVar2.visibility];
                    break;
                case 23:
                    C0169b c0169b21 = aVar.layout;
                    c0169b21.mWidth = typedArray.getLayoutDimension(index, c0169b21.mWidth);
                    break;
                case 24:
                    C0169b c0169b22 = aVar.layout;
                    c0169b22.leftMargin = typedArray.getDimensionPixelSize(index, c0169b22.leftMargin);
                    break;
                case 25:
                    C0169b c0169b23 = aVar.layout;
                    c0169b23.leftToLeft = n(typedArray, index, c0169b23.leftToLeft);
                    break;
                case 26:
                    C0169b c0169b24 = aVar.layout;
                    c0169b24.leftToRight = n(typedArray, index, c0169b24.leftToRight);
                    break;
                case 27:
                    C0169b c0169b25 = aVar.layout;
                    c0169b25.orientation = typedArray.getInt(index, c0169b25.orientation);
                    break;
                case 28:
                    C0169b c0169b26 = aVar.layout;
                    c0169b26.rightMargin = typedArray.getDimensionPixelSize(index, c0169b26.rightMargin);
                    break;
                case ConstraintLayout.b.a.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
                    C0169b c0169b27 = aVar.layout;
                    c0169b27.rightToLeft = n(typedArray, index, c0169b27.rightToLeft);
                    break;
                case 30:
                    C0169b c0169b28 = aVar.layout;
                    c0169b28.rightToRight = n(typedArray, index, c0169b28.rightToRight);
                    break;
                case 31:
                    C0169b c0169b29 = aVar.layout;
                    c0169b29.startMargin = typedArray.getDimensionPixelSize(index, c0169b29.startMargin);
                    break;
                case 32:
                    C0169b c0169b30 = aVar.layout;
                    c0169b30.startToEnd = n(typedArray, index, c0169b30.startToEnd);
                    break;
                case 33:
                    C0169b c0169b31 = aVar.layout;
                    c0169b31.startToStart = n(typedArray, index, c0169b31.startToStart);
                    break;
                case 34:
                    C0169b c0169b32 = aVar.layout;
                    c0169b32.topMargin = typedArray.getDimensionPixelSize(index, c0169b32.topMargin);
                    break;
                case 35:
                    C0169b c0169b33 = aVar.layout;
                    c0169b33.topToBottom = n(typedArray, index, c0169b33.topToBottom);
                    break;
                case 36:
                    C0169b c0169b34 = aVar.layout;
                    c0169b34.topToTop = n(typedArray, index, c0169b34.topToTop);
                    break;
                case 37:
                    C0169b c0169b35 = aVar.layout;
                    c0169b35.verticalBias = typedArray.getFloat(index, c0169b35.verticalBias);
                    break;
                case 38:
                    aVar.f12111a = typedArray.getResourceId(index, aVar.f12111a);
                    break;
                case 39:
                    C0169b c0169b36 = aVar.layout;
                    c0169b36.horizontalWeight = typedArray.getFloat(index, c0169b36.horizontalWeight);
                    break;
                case 40:
                    C0169b c0169b37 = aVar.layout;
                    c0169b37.verticalWeight = typedArray.getFloat(index, c0169b37.verticalWeight);
                    break;
                case 41:
                    C0169b c0169b38 = aVar.layout;
                    c0169b38.horizontalChainStyle = typedArray.getInt(index, c0169b38.horizontalChainStyle);
                    break;
                case 42:
                    C0169b c0169b39 = aVar.layout;
                    c0169b39.verticalChainStyle = typedArray.getInt(index, c0169b39.verticalChainStyle);
                    break;
                case 43:
                    d dVar3 = aVar.propertySet;
                    dVar3.alpha = typedArray.getFloat(index, dVar3.alpha);
                    break;
                case 44:
                    e eVar = aVar.transform;
                    eVar.applyElevation = true;
                    eVar.elevation = typedArray.getDimension(index, eVar.elevation);
                    break;
                case 45:
                    e eVar2 = aVar.transform;
                    eVar2.rotationX = typedArray.getFloat(index, eVar2.rotationX);
                    break;
                case 46:
                    e eVar3 = aVar.transform;
                    eVar3.rotationY = typedArray.getFloat(index, eVar3.rotationY);
                    break;
                case 47:
                    e eVar4 = aVar.transform;
                    eVar4.scaleX = typedArray.getFloat(index, eVar4.scaleX);
                    break;
                case 48:
                    e eVar5 = aVar.transform;
                    eVar5.scaleY = typedArray.getFloat(index, eVar5.scaleY);
                    break;
                case ConstraintLayout.b.a.LAYOUT_EDITOR_ABSOLUTEX /* 49 */:
                    e eVar6 = aVar.transform;
                    eVar6.transformPivotX = typedArray.getDimension(index, eVar6.transformPivotX);
                    break;
                case 50:
                    e eVar7 = aVar.transform;
                    eVar7.transformPivotY = typedArray.getDimension(index, eVar7.transformPivotY);
                    break;
                case ConstraintLayout.b.a.LAYOUT_CONSTRAINT_TAG /* 51 */:
                    e eVar8 = aVar.transform;
                    eVar8.translationX = typedArray.getDimension(index, eVar8.translationX);
                    break;
                case ConstraintLayout.b.a.LAYOUT_CONSTRAINT_BASELINE_TO_TOP_OF /* 52 */:
                    e eVar9 = aVar.transform;
                    eVar9.translationY = typedArray.getDimension(index, eVar9.translationY);
                    break;
                case ConstraintLayout.b.a.LAYOUT_CONSTRAINT_BASELINE_TO_BOTTOM_OF /* 53 */:
                    e eVar10 = aVar.transform;
                    eVar10.translationZ = typedArray.getDimension(index, eVar10.translationZ);
                    break;
                case ConstraintLayout.b.a.LAYOUT_MARGIN_BASELINE /* 54 */:
                    C0169b c0169b40 = aVar.layout;
                    c0169b40.widthDefault = typedArray.getInt(index, c0169b40.widthDefault);
                    break;
                case ConstraintLayout.b.a.LAYOUT_GONE_MARGIN_BASELINE /* 55 */:
                    C0169b c0169b41 = aVar.layout;
                    c0169b41.heightDefault = typedArray.getInt(index, c0169b41.heightDefault);
                    break;
                case 56:
                    C0169b c0169b42 = aVar.layout;
                    c0169b42.widthMax = typedArray.getDimensionPixelSize(index, c0169b42.widthMax);
                    break;
                case 57:
                    C0169b c0169b43 = aVar.layout;
                    c0169b43.heightMax = typedArray.getDimensionPixelSize(index, c0169b43.heightMax);
                    break;
                case 58:
                    C0169b c0169b44 = aVar.layout;
                    c0169b44.widthMin = typedArray.getDimensionPixelSize(index, c0169b44.widthMin);
                    break;
                case 59:
                    C0169b c0169b45 = aVar.layout;
                    c0169b45.heightMin = typedArray.getDimensionPixelSize(index, c0169b45.heightMin);
                    break;
                case 60:
                    e eVar11 = aVar.transform;
                    eVar11.rotation = typedArray.getFloat(index, eVar11.rotation);
                    break;
                case LockFreeTaskQueueCore.CLOSED_SHIFT /* 61 */:
                    C0169b c0169b46 = aVar.layout;
                    c0169b46.circleConstraint = n(typedArray, index, c0169b46.circleConstraint);
                    break;
                case 62:
                    C0169b c0169b47 = aVar.layout;
                    c0169b47.circleRadius = typedArray.getDimensionPixelSize(index, c0169b47.circleRadius);
                    break;
                case 63:
                    C0169b c0169b48 = aVar.layout;
                    c0169b48.circleAngle = typedArray.getFloat(index, c0169b48.circleAngle);
                    break;
                case 64:
                    c cVar = aVar.motion;
                    cVar.mAnimateRelativeTo = n(typedArray, index, cVar.mAnimateRelativeTo);
                    break;
                case 65:
                    if (typedArray.peekValue(index).type == 3) {
                        aVar.motion.mTransitionEasing = typedArray.getString(index);
                    } else {
                        aVar.motion.mTransitionEasing = androidx.constraintlayout.core.motion.utils.d.NAMED_EASING[typedArray.getInteger(index, 0)];
                    }
                    break;
                case 66:
                    aVar.motion.mDrawPath = typedArray.getInt(index, 0);
                    break;
                case ConstraintLayout.b.a.GUIDELINE_USE_RTL /* 67 */:
                    c cVar2 = aVar.motion;
                    cVar2.mPathRotate = typedArray.getFloat(index, cVar2.mPathRotate);
                    break;
                case 68:
                    d dVar4 = aVar.propertySet;
                    dVar4.mProgress = typedArray.getFloat(index, dVar4.mProgress);
                    break;
                case 69:
                    aVar.layout.widthPercent = typedArray.getFloat(index, 1.0f);
                    break;
                case 70:
                    aVar.layout.heightPercent = typedArray.getFloat(index, 1.0f);
                    break;
                case 71:
                    Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                    break;
                case 72:
                    C0169b c0169b49 = aVar.layout;
                    c0169b49.mBarrierDirection = typedArray.getInt(index, c0169b49.mBarrierDirection);
                    break;
                case 73:
                    C0169b c0169b50 = aVar.layout;
                    c0169b50.mBarrierMargin = typedArray.getDimensionPixelSize(index, c0169b50.mBarrierMargin);
                    break;
                case 74:
                    aVar.layout.mReferenceIdString = typedArray.getString(index);
                    break;
                case 75:
                    C0169b c0169b51 = aVar.layout;
                    c0169b51.mBarrierAllowsGoneWidgets = typedArray.getBoolean(index, c0169b51.mBarrierAllowsGoneWidgets);
                    break;
                case 76:
                    c cVar3 = aVar.motion;
                    cVar3.mPathMotionArc = typedArray.getInt(index, cVar3.mPathMotionArc);
                    break;
                case IjkMediaMeta.FF_PROFILE_H264_MAIN /* 77 */:
                    aVar.layout.mConstraintTag = typedArray.getString(index);
                    break;
                case 78:
                    d dVar5 = aVar.propertySet;
                    dVar5.mVisibilityMode = typedArray.getInt(index, dVar5.mVisibilityMode);
                    break;
                case 79:
                    c cVar4 = aVar.motion;
                    cVar4.mMotionStagger = typedArray.getFloat(index, cVar4.mMotionStagger);
                    break;
                case 80:
                    C0169b c0169b52 = aVar.layout;
                    c0169b52.constrainedWidth = typedArray.getBoolean(index, c0169b52.constrainedWidth);
                    break;
                case 81:
                    C0169b c0169b53 = aVar.layout;
                    c0169b53.constrainedHeight = typedArray.getBoolean(index, c0169b53.constrainedHeight);
                    break;
                case 82:
                    c cVar5 = aVar.motion;
                    cVar5.mAnimateCircleAngleTo = typedArray.getInteger(index, cVar5.mAnimateCircleAngleTo);
                    break;
                case 83:
                    e eVar12 = aVar.transform;
                    eVar12.transformPivotTarget = n(typedArray, index, eVar12.transformPivotTarget);
                    break;
                case 84:
                    c cVar6 = aVar.motion;
                    cVar6.mQuantizeMotionSteps = typedArray.getInteger(index, cVar6.mQuantizeMotionSteps);
                    break;
                case 85:
                    c cVar7 = aVar.motion;
                    cVar7.mQuantizeMotionPhase = typedArray.getFloat(index, cVar7.mQuantizeMotionPhase);
                    break;
                case 86:
                    int i11 = typedArray.peekValue(index).type;
                    if (i11 == 1) {
                        aVar.motion.mQuantizeInterpolatorID = typedArray.getResourceId(index, -1);
                        c cVar8 = aVar.motion;
                        if (cVar8.mQuantizeInterpolatorID != -1) {
                            cVar8.mQuantizeInterpolatorType = -2;
                        }
                    } else if (i11 == 3) {
                        aVar.motion.mQuantizeInterpolatorString = typedArray.getString(index);
                        if (aVar.motion.mQuantizeInterpolatorString.indexOf("/") > 0) {
                            aVar.motion.mQuantizeInterpolatorID = typedArray.getResourceId(index, -1);
                            aVar.motion.mQuantizeInterpolatorType = -2;
                        } else {
                            aVar.motion.mQuantizeInterpolatorType = -1;
                        }
                    } else {
                        c cVar9 = aVar.motion;
                        cVar9.mQuantizeInterpolatorType = typedArray.getInteger(index, cVar9.mQuantizeInterpolatorID);
                    }
                    break;
                case 87:
                    Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index) + "   " + f12105f.get(index));
                    break;
                case IjkMediaMeta.FF_PROFILE_H264_EXTENDED /* 88 */:
                case 89:
                case PDF417Common.MAX_ROWS_IN_BARCODE /* 90 */:
                default:
                    Log.w("ConstraintSet", "Unknown attribute 0x" + Integer.toHexString(index) + "   " + f12105f.get(index));
                    break;
                case 91:
                    C0169b c0169b54 = aVar.layout;
                    c0169b54.baselineToTop = n(typedArray, index, c0169b54.baselineToTop);
                    break;
                case 92:
                    C0169b c0169b55 = aVar.layout;
                    c0169b55.baselineToBottom = n(typedArray, index, c0169b55.baselineToBottom);
                    break;
                case 93:
                    C0169b c0169b56 = aVar.layout;
                    c0169b56.baselineMargin = typedArray.getDimensionPixelSize(index, c0169b56.baselineMargin);
                    break;
                case 94:
                    C0169b c0169b57 = aVar.layout;
                    c0169b57.goneBaselineMargin = typedArray.getDimensionPixelSize(index, c0169b57.goneBaselineMargin);
                    break;
                case 95:
                    o(aVar.layout, typedArray, index, 0);
                    break;
                case 96:
                    o(aVar.layout, typedArray, index, 1);
                    break;
                case 97:
                    C0169b c0169b58 = aVar.layout;
                    c0169b58.mWrapBehavior = typedArray.getInt(index, c0169b58.mWrapBehavior);
                    break;
            }
        }
        C0169b c0169b59 = aVar.layout;
        if (c0169b59.mReferenceIdString != null) {
            c0169b59.mReferenceIds = null;
        }
    }

    public void readFallback(b bVar) {
        for (Integer num : bVar.f12110d.keySet()) {
            num.intValue();
            a aVar = (a) bVar.f12110d.get(num);
            if (!this.f12110d.containsKey(num)) {
                this.f12110d.put(num, new a());
            }
            a aVar2 = (a) this.f12110d.get(num);
            if (aVar2 != null) {
                C0169b c0169b = aVar2.layout;
                if (!c0169b.mApply) {
                    c0169b.copyFrom(aVar.layout);
                }
                d dVar = aVar2.propertySet;
                if (!dVar.mApply) {
                    dVar.copyFrom(aVar.propertySet);
                }
                e eVar = aVar2.transform;
                if (!eVar.mApply) {
                    eVar.copyFrom(aVar.transform);
                }
                c cVar = aVar2.motion;
                if (!cVar.mApply) {
                    cVar.copyFrom(aVar.motion);
                }
                for (String str : aVar.mCustomConstraints.keySet()) {
                    if (!aVar2.mCustomConstraints.containsKey(str)) {
                        aVar2.mCustomConstraints.put(str, aVar.mCustomConstraints.get(str));
                    }
                }
            }
        }
    }

    public void removeAttribute(String str) {
        this.f12108b.remove(str);
    }

    public void removeFromHorizontalChain(int i10) {
        a aVar;
        if (!this.f12110d.containsKey(Integer.valueOf(i10)) || (aVar = (a) this.f12110d.get(Integer.valueOf(i10))) == null) {
            return;
        }
        C0169b c0169b = aVar.layout;
        int i11 = c0169b.leftToRight;
        int i12 = c0169b.rightToLeft;
        if (i11 != -1 || i12 != -1) {
            if (i11 == -1 || i12 == -1) {
                int i13 = c0169b.rightToRight;
                if (i13 != -1) {
                    connect(i11, 2, i13, 2, 0);
                } else {
                    int i14 = c0169b.leftToLeft;
                    if (i14 != -1) {
                        connect(i12, 1, i14, 1, 0);
                    }
                }
            } else {
                connect(i11, 2, i12, 1, 0);
                connect(i12, 1, i11, 2, 0);
            }
            clear(i10, 1);
            clear(i10, 2);
            return;
        }
        int i15 = c0169b.startToEnd;
        int i16 = c0169b.endToStart;
        if (i15 != -1 || i16 != -1) {
            if (i15 != -1 && i16 != -1) {
                connect(i15, 7, i16, 6, 0);
                connect(i16, 6, i11, 7, 0);
            } else if (i16 != -1) {
                int i17 = c0169b.rightToRight;
                if (i17 != -1) {
                    connect(i11, 7, i17, 7, 0);
                } else {
                    int i18 = c0169b.leftToLeft;
                    if (i18 != -1) {
                        connect(i16, 6, i18, 6, 0);
                    }
                }
            }
        }
        clear(i10, 6);
        clear(i10, 7);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void removeFromVerticalChain(int r10) {
        /*
            r9 = this;
            java.util.HashMap r0 = r9.f12110d
            java.lang.Integer r1 = java.lang.Integer.valueOf(r10)
            boolean r0 = r0.containsKey(r1)
            if (r0 == 0) goto L27
            java.util.HashMap r0 = r9.f12110d
            java.lang.Integer r1 = java.lang.Integer.valueOf(r10)
            java.lang.Object r0 = r0.get(r1)
            androidx.constraintlayout.widget.b$a r0 = (androidx.constraintlayout.widget.b.a) r0
            if (r0 != 0) goto L1b
            return
        L1b:
            androidx.constraintlayout.widget.b$b r0 = r0.layout
            int r2 = r0.topToBottom
            int r4 = r0.bottomToTop
            r1 = -1
            if (r2 != r1) goto L29
            if (r4 == r1) goto L27
            goto L29
        L27:
            r1 = r9
            goto L58
        L29:
            if (r2 == r1) goto L3e
            if (r4 == r1) goto L3e
            r5 = 3
            r6 = 0
            r3 = 4
            r1 = r9
            r1.connect(r2, r3, r4, r5, r6)
            r5 = 4
            r3 = 3
            r1 = r4
            r4 = r2
            r2 = r1
            r1 = r9
            r1.connect(r2, r3, r4, r5, r6)
            goto L58
        L3e:
            r3 = r4
            int r4 = r0.bottomToBottom
            if (r4 == r1) goto L4b
            r5 = 4
            r6 = 0
            r3 = 4
            r1 = r9
            r1.connect(r2, r3, r4, r5, r6)
            goto L58
        L4b:
            int r6 = r0.topToTop
            if (r6 == r1) goto L27
            r7 = 3
            r8 = 0
            r5 = 3
            r4 = r3
            r3 = r9
            r3.connect(r4, r5, r6, r7, r8)
            r1 = r3
        L58:
            r0 = 3
            r9.clear(r10, r0)
            r0 = 4
            r9.clear(r10, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.b.removeFromVerticalChain(int):void");
    }

    public void setAlpha(int i10, float f10) {
        m(i10).propertySet.alpha = f10;
    }

    public void setApplyElevation(int i10, boolean z10) {
        m(i10).transform.applyElevation = z10;
    }

    public void setBarrierType(int i10, int i11) {
        m(i10).layout.mHelperType = i11;
    }

    public void setColorValue(int i10, String str, int i11) {
        m(i10).l(str, i11);
    }

    public void setDimensionRatio(int i10, String str) {
        m(i10).layout.dimensionRatio = str;
    }

    public void setEditorAbsoluteX(int i10, int i11) {
        m(i10).layout.editorAbsoluteX = i11;
    }

    public void setEditorAbsoluteY(int i10, int i11) {
        m(i10).layout.editorAbsoluteY = i11;
    }

    public void setElevation(int i10, float f10) {
        m(i10).transform.elevation = f10;
        m(i10).transform.applyElevation = true;
    }

    public void setFloatValue(int i10, String str, float f10) {
        m(i10).m(str, f10);
    }

    public void setForceId(boolean z10) {
        this.f12109c = z10;
    }

    public void setGoneMargin(int i10, int i11, int i12) {
        a aVarM = m(i10);
        switch (i11) {
            case 1:
                aVarM.layout.goneLeftMargin = i12;
                return;
            case 2:
                aVarM.layout.goneRightMargin = i12;
                return;
            case 3:
                aVarM.layout.goneTopMargin = i12;
                return;
            case 4:
                aVarM.layout.goneBottomMargin = i12;
                return;
            case 5:
                aVarM.layout.goneBaselineMargin = i12;
                return;
            case 6:
                aVarM.layout.goneStartMargin = i12;
                return;
            case 7:
                aVarM.layout.goneEndMargin = i12;
                return;
            default:
                throw new IllegalArgumentException("unknown constraint");
        }
    }

    public void setGuidelineBegin(int i10, int i11) {
        m(i10).layout.guideBegin = i11;
        m(i10).layout.guideEnd = -1;
        m(i10).layout.guidePercent = -1.0f;
    }

    public void setGuidelineEnd(int i10, int i11) {
        m(i10).layout.guideEnd = i11;
        m(i10).layout.guideBegin = -1;
        m(i10).layout.guidePercent = -1.0f;
    }

    public void setGuidelinePercent(int i10, float f10) {
        m(i10).layout.guidePercent = f10;
        m(i10).layout.guideEnd = -1;
        m(i10).layout.guideBegin = -1;
    }

    public void setHorizontalBias(int i10, float f10) {
        m(i10).layout.horizontalBias = f10;
    }

    public void setHorizontalChainStyle(int i10, int i11) {
        m(i10).layout.horizontalChainStyle = i11;
    }

    public void setHorizontalWeight(int i10, float f10) {
        m(i10).layout.horizontalWeight = f10;
    }

    public void setIntValue(int i10, String str, int i11) {
        m(i10).n(str, i11);
    }

    public void setLayoutWrapBehavior(int i10, int i11) {
        if (i11 < 0 || i11 > 3) {
            return;
        }
        m(i10).layout.mWrapBehavior = i11;
    }

    public void setMargin(int i10, int i11, int i12) {
        a aVarM = m(i10);
        switch (i11) {
            case 1:
                aVarM.layout.leftMargin = i12;
                return;
            case 2:
                aVarM.layout.rightMargin = i12;
                return;
            case 3:
                aVarM.layout.topMargin = i12;
                return;
            case 4:
                aVarM.layout.bottomMargin = i12;
                return;
            case 5:
                aVarM.layout.baselineMargin = i12;
                return;
            case 6:
                aVarM.layout.startMargin = i12;
                return;
            case 7:
                aVarM.layout.endMargin = i12;
                return;
            default:
                throw new IllegalArgumentException("unknown constraint");
        }
    }

    public void setReferencedIds(int i10, int... iArr) {
        m(i10).layout.mReferenceIds = iArr;
    }

    public void setRotation(int i10, float f10) {
        m(i10).transform.rotation = f10;
    }

    public void setRotationX(int i10, float f10) {
        m(i10).transform.rotationX = f10;
    }

    public void setRotationY(int i10, float f10) {
        m(i10).transform.rotationY = f10;
    }

    public void setScaleX(int i10, float f10) {
        m(i10).transform.scaleX = f10;
    }

    public void setScaleY(int i10, float f10) {
        m(i10).transform.scaleY = f10;
    }

    public void setStringValue(int i10, String str, String str2) {
        m(i10).o(str, str2);
    }

    public void setTransformPivot(int i10, float f10, float f11) {
        e eVar = m(i10).transform;
        eVar.transformPivotY = f11;
        eVar.transformPivotX = f10;
    }

    public void setTransformPivotX(int i10, float f10) {
        m(i10).transform.transformPivotX = f10;
    }

    public void setTransformPivotY(int i10, float f10) {
        m(i10).transform.transformPivotY = f10;
    }

    public void setTranslation(int i10, float f10, float f11) {
        e eVar = m(i10).transform;
        eVar.translationX = f10;
        eVar.translationY = f11;
    }

    public void setTranslationX(int i10, float f10) {
        m(i10).transform.translationX = f10;
    }

    public void setTranslationY(int i10, float f10) {
        m(i10).transform.translationY = f10;
    }

    public void setTranslationZ(int i10, float f10) {
        m(i10).transform.translationZ = f10;
    }

    public void setValidateOnParse(boolean z10) {
        this.f12107a = z10;
    }

    public void setVerticalBias(int i10, float f10) {
        m(i10).layout.verticalBias = f10;
    }

    public void setVerticalChainStyle(int i10, int i11) {
        m(i10).layout.verticalChainStyle = i11;
    }

    public void setVerticalWeight(int i10, float f10) {
        m(i10).layout.verticalWeight = f10;
    }

    public void setVisibility(int i10, int i11) {
        m(i10).propertySet.visibility = i11;
    }

    public void setVisibilityMode(int i10, int i11) {
        m(i10).propertySet.mVisibilityMode = i11;
    }

    public void writeState(Writer writer, ConstraintLayout constraintLayout, int i10) throws IOException {
        writer.write("\n---------------------------------------------\n");
        if ((i10 & 1) == 1) {
            new g(writer, constraintLayout, i10).g();
        } else {
            new f(writer, constraintLayout, i10).g();
        }
        writer.write("\n---------------------------------------------\n");
    }

    public final String x(int i10) {
        switch (i10) {
            case 1:
                return "left";
            case 2:
                return TJAdUnitConstants.String.RIGHT;
            case 3:
                return "top";
            case 4:
                return TJAdUnitConstants.String.BOTTOM;
            case 5:
                return "baseline";
            case 6:
                return TJAdUnitConstants.String.VIDEO_START;
            case 7:
                return "end";
            default:
                return ConnectionMethod.UNDEFINED;
        }
    }

    public void clear(int i10, int i11) {
        a aVar;
        if (!this.f12110d.containsKey(Integer.valueOf(i10)) || (aVar = (a) this.f12110d.get(Integer.valueOf(i10))) == null) {
            return;
        }
        switch (i11) {
            case 1:
                C0169b c0169b = aVar.layout;
                c0169b.leftToRight = -1;
                c0169b.leftToLeft = -1;
                c0169b.leftMargin = -1;
                c0169b.goneLeftMargin = Integer.MIN_VALUE;
                return;
            case 2:
                C0169b c0169b2 = aVar.layout;
                c0169b2.rightToRight = -1;
                c0169b2.rightToLeft = -1;
                c0169b2.rightMargin = -1;
                c0169b2.goneRightMargin = Integer.MIN_VALUE;
                return;
            case 3:
                C0169b c0169b3 = aVar.layout;
                c0169b3.topToBottom = -1;
                c0169b3.topToTop = -1;
                c0169b3.topMargin = 0;
                c0169b3.goneTopMargin = Integer.MIN_VALUE;
                return;
            case 4:
                C0169b c0169b4 = aVar.layout;
                c0169b4.bottomToTop = -1;
                c0169b4.bottomToBottom = -1;
                c0169b4.bottomMargin = 0;
                c0169b4.goneBottomMargin = Integer.MIN_VALUE;
                return;
            case 5:
                C0169b c0169b5 = aVar.layout;
                c0169b5.baselineToBaseline = -1;
                c0169b5.baselineToTop = -1;
                c0169b5.baselineToBottom = -1;
                c0169b5.baselineMargin = 0;
                c0169b5.goneBaselineMargin = Integer.MIN_VALUE;
                return;
            case 6:
                C0169b c0169b6 = aVar.layout;
                c0169b6.startToEnd = -1;
                c0169b6.startToStart = -1;
                c0169b6.startMargin = 0;
                c0169b6.goneStartMargin = Integer.MIN_VALUE;
                return;
            case 7:
                C0169b c0169b7 = aVar.layout;
                c0169b7.endToStart = -1;
                c0169b7.endToEnd = -1;
                c0169b7.endMargin = 0;
                c0169b7.goneEndMargin = Integer.MIN_VALUE;
                return;
            case 8:
                C0169b c0169b8 = aVar.layout;
                c0169b8.circleAngle = -1.0f;
                c0169b8.circleRadius = -1;
                c0169b8.circleConstraint = -1;
                return;
            default:
                throw new IllegalArgumentException("unknown constraint");
        }
    }

    public void clone(b bVar) {
        this.f12110d.clear();
        for (Integer num : bVar.f12110d.keySet()) {
            a aVar = (a) bVar.f12110d.get(num);
            if (aVar != null) {
                this.f12110d.put(num, aVar.m3803clone());
            }
        }
    }

    public void centerHorizontally(int i10, int i11) {
        if (i11 == 0) {
            center(i10, 0, 1, 0, 0, 2, 0, 0.5f);
        } else {
            center(i10, i11, 2, 0, i11, 1, 0, 0.5f);
        }
    }

    public void centerHorizontallyRtl(int i10, int i11) {
        if (i11 == 0) {
            center(i10, 0, 6, 0, 0, 7, 0, 0.5f);
        } else {
            center(i10, i11, 7, 0, i11, 6, 0, 0.5f);
        }
    }

    public void centerVertically(int i10, int i11) {
        if (i11 == 0) {
            center(i10, 0, 3, 0, 0, 4, 0, 0.5f);
        } else {
            center(i10, i11, 4, 0, i11, 3, 0, 0.5f);
        }
    }

    public void clone(ConstraintLayout constraintLayout) {
        int childCount = constraintLayout.getChildCount();
        this.f12110d.clear();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = constraintLayout.getChildAt(i10);
            ConstraintLayout.b bVar = (ConstraintLayout.b) childAt.getLayoutParams();
            int id2 = childAt.getId();
            if (this.f12109c && id2 == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!this.f12110d.containsKey(Integer.valueOf(id2))) {
                this.f12110d.put(Integer.valueOf(id2), new a());
            }
            a aVar = (a) this.f12110d.get(Integer.valueOf(id2));
            if (aVar != null) {
                aVar.mCustomConstraints = ConstraintAttribute.extractAttributes(this.f12108b, childAt);
                aVar.h(id2, bVar);
                aVar.propertySet.visibility = childAt.getVisibility();
                aVar.propertySet.alpha = childAt.getAlpha();
                aVar.transform.rotation = childAt.getRotation();
                aVar.transform.rotationX = childAt.getRotationX();
                aVar.transform.rotationY = childAt.getRotationY();
                aVar.transform.scaleX = childAt.getScaleX();
                aVar.transform.scaleY = childAt.getScaleY();
                float pivotX = childAt.getPivotX();
                float pivotY = childAt.getPivotY();
                if (pivotX != androidx.camera.video.b.AUDIO_AMPLITUDE_NONE || pivotY != androidx.camera.video.b.AUDIO_AMPLITUDE_NONE) {
                    e eVar = aVar.transform;
                    eVar.transformPivotX = pivotX;
                    eVar.transformPivotY = pivotY;
                }
                aVar.transform.translationX = childAt.getTranslationX();
                aVar.transform.translationY = childAt.getTranslationY();
                aVar.transform.translationZ = childAt.getTranslationZ();
                e eVar2 = aVar.transform;
                if (eVar2.applyElevation) {
                    eVar2.elevation = childAt.getElevation();
                }
                if (childAt instanceof Barrier) {
                    Barrier barrier = (Barrier) childAt;
                    aVar.layout.mBarrierAllowsGoneWidgets = barrier.getAllowsGoneWidget();
                    aVar.layout.mReferenceIds = barrier.getReferencedIds();
                    aVar.layout.mBarrierDirection = barrier.getType();
                    aVar.layout.mBarrierMargin = barrier.getMargin();
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:122:0x01ce, code lost:
    
        continue;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void load(android.content.Context r10, org.xmlpull.v1.XmlPullParser r11) {
        /*
            Method dump skipped, instruction units count: 560
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.b.load(android.content.Context, org.xmlpull.v1.XmlPullParser):void");
    }

    public void readFallback(ConstraintLayout constraintLayout) {
        int childCount = constraintLayout.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = constraintLayout.getChildAt(i10);
            ConstraintLayout.b bVar = (ConstraintLayout.b) childAt.getLayoutParams();
            int id2 = childAt.getId();
            if (this.f12109c && id2 == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!this.f12110d.containsKey(Integer.valueOf(id2))) {
                this.f12110d.put(Integer.valueOf(id2), new a());
            }
            a aVar = (a) this.f12110d.get(Integer.valueOf(id2));
            if (aVar != null) {
                if (!aVar.layout.mApply) {
                    aVar.h(id2, bVar);
                    if (childAt instanceof ConstraintHelper) {
                        aVar.layout.mReferenceIds = ((ConstraintHelper) childAt).getReferencedIds();
                        if (childAt instanceof Barrier) {
                            Barrier barrier = (Barrier) childAt;
                            aVar.layout.mBarrierAllowsGoneWidgets = barrier.getAllowsGoneWidget();
                            aVar.layout.mBarrierDirection = barrier.getType();
                            aVar.layout.mBarrierMargin = barrier.getMargin();
                        }
                    }
                    aVar.layout.mApply = true;
                }
                d dVar = aVar.propertySet;
                if (!dVar.mApply) {
                    dVar.visibility = childAt.getVisibility();
                    aVar.propertySet.alpha = childAt.getAlpha();
                    aVar.propertySet.mApply = true;
                }
                e eVar = aVar.transform;
                if (!eVar.mApply) {
                    eVar.mApply = true;
                    eVar.rotation = childAt.getRotation();
                    aVar.transform.rotationX = childAt.getRotationX();
                    aVar.transform.rotationY = childAt.getRotationY();
                    aVar.transform.scaleX = childAt.getScaleX();
                    aVar.transform.scaleY = childAt.getScaleY();
                    float pivotX = childAt.getPivotX();
                    float pivotY = childAt.getPivotY();
                    if (pivotX != androidx.camera.video.b.AUDIO_AMPLITUDE_NONE || pivotY != androidx.camera.video.b.AUDIO_AMPLITUDE_NONE) {
                        e eVar2 = aVar.transform;
                        eVar2.transformPivotX = pivotX;
                        eVar2.transformPivotY = pivotY;
                    }
                    aVar.transform.translationX = childAt.getTranslationX();
                    aVar.transform.translationY = childAt.getTranslationY();
                    aVar.transform.translationZ = childAt.getTranslationZ();
                    e eVar3 = aVar.transform;
                    if (eVar3.applyElevation) {
                        eVar3.elevation = childAt.getElevation();
                    }
                }
            }
        }
    }

    public void clone(Constraints constraints) {
        int childCount = constraints.getChildCount();
        this.f12110d.clear();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = constraints.getChildAt(i10);
            Constraints.a aVar = (Constraints.a) childAt.getLayoutParams();
            int id2 = childAt.getId();
            if (this.f12109c && id2 == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!this.f12110d.containsKey(Integer.valueOf(id2))) {
                this.f12110d.put(Integer.valueOf(id2), new a());
            }
            a aVar2 = (a) this.f12110d.get(Integer.valueOf(id2));
            if (aVar2 != null) {
                if (childAt instanceof ConstraintHelper) {
                    aVar2.j((ConstraintHelper) childAt, id2, aVar);
                }
                aVar2.i(id2, aVar);
            }
        }
    }

    public void connect(int i10, int i11, int i12, int i13) {
        if (!this.f12110d.containsKey(Integer.valueOf(i10))) {
            this.f12110d.put(Integer.valueOf(i10), new a());
        }
        a aVar = (a) this.f12110d.get(Integer.valueOf(i10));
        if (aVar == null) {
            return;
        }
        switch (i11) {
            case 1:
                if (i13 == 1) {
                    C0169b c0169b = aVar.layout;
                    c0169b.leftToLeft = i12;
                    c0169b.leftToRight = -1;
                    return;
                } else if (i13 == 2) {
                    C0169b c0169b2 = aVar.layout;
                    c0169b2.leftToRight = i12;
                    c0169b2.leftToLeft = -1;
                    return;
                } else {
                    throw new IllegalArgumentException("left to " + x(i13) + " undefined");
                }
            case 2:
                if (i13 == 1) {
                    C0169b c0169b3 = aVar.layout;
                    c0169b3.rightToLeft = i12;
                    c0169b3.rightToRight = -1;
                    return;
                } else {
                    if (i13 != 2) {
                        throw new IllegalArgumentException("right to " + x(i13) + " undefined");
                    }
                    C0169b c0169b4 = aVar.layout;
                    c0169b4.rightToRight = i12;
                    c0169b4.rightToLeft = -1;
                    return;
                }
            case 3:
                if (i13 == 3) {
                    C0169b c0169b5 = aVar.layout;
                    c0169b5.topToTop = i12;
                    c0169b5.topToBottom = -1;
                    c0169b5.baselineToBaseline = -1;
                    c0169b5.baselineToTop = -1;
                    c0169b5.baselineToBottom = -1;
                    return;
                }
                if (i13 != 4) {
                    throw new IllegalArgumentException("right to " + x(i13) + " undefined");
                }
                C0169b c0169b6 = aVar.layout;
                c0169b6.topToBottom = i12;
                c0169b6.topToTop = -1;
                c0169b6.baselineToBaseline = -1;
                c0169b6.baselineToTop = -1;
                c0169b6.baselineToBottom = -1;
                return;
            case 4:
                if (i13 == 4) {
                    C0169b c0169b7 = aVar.layout;
                    c0169b7.bottomToBottom = i12;
                    c0169b7.bottomToTop = -1;
                    c0169b7.baselineToBaseline = -1;
                    c0169b7.baselineToTop = -1;
                    c0169b7.baselineToBottom = -1;
                    return;
                }
                if (i13 != 3) {
                    throw new IllegalArgumentException("right to " + x(i13) + " undefined");
                }
                C0169b c0169b8 = aVar.layout;
                c0169b8.bottomToTop = i12;
                c0169b8.bottomToBottom = -1;
                c0169b8.baselineToBaseline = -1;
                c0169b8.baselineToTop = -1;
                c0169b8.baselineToBottom = -1;
                return;
            case 5:
                if (i13 == 5) {
                    C0169b c0169b9 = aVar.layout;
                    c0169b9.baselineToBaseline = i12;
                    c0169b9.bottomToBottom = -1;
                    c0169b9.bottomToTop = -1;
                    c0169b9.topToTop = -1;
                    c0169b9.topToBottom = -1;
                    return;
                }
                if (i13 == 3) {
                    C0169b c0169b10 = aVar.layout;
                    c0169b10.baselineToTop = i12;
                    c0169b10.bottomToBottom = -1;
                    c0169b10.bottomToTop = -1;
                    c0169b10.topToTop = -1;
                    c0169b10.topToBottom = -1;
                    return;
                }
                if (i13 != 4) {
                    throw new IllegalArgumentException("right to " + x(i13) + " undefined");
                }
                C0169b c0169b11 = aVar.layout;
                c0169b11.baselineToBottom = i12;
                c0169b11.bottomToBottom = -1;
                c0169b11.bottomToTop = -1;
                c0169b11.topToTop = -1;
                c0169b11.topToBottom = -1;
                return;
            case 6:
                if (i13 == 6) {
                    C0169b c0169b12 = aVar.layout;
                    c0169b12.startToStart = i12;
                    c0169b12.startToEnd = -1;
                    return;
                } else {
                    if (i13 != 7) {
                        throw new IllegalArgumentException("right to " + x(i13) + " undefined");
                    }
                    C0169b c0169b13 = aVar.layout;
                    c0169b13.startToEnd = i12;
                    c0169b13.startToStart = -1;
                    return;
                }
            case 7:
                if (i13 == 7) {
                    C0169b c0169b14 = aVar.layout;
                    c0169b14.endToEnd = i12;
                    c0169b14.endToStart = -1;
                    return;
                } else {
                    if (i13 != 6) {
                        throw new IllegalArgumentException("right to " + x(i13) + " undefined");
                    }
                    C0169b c0169b15 = aVar.layout;
                    c0169b15.endToStart = i12;
                    c0169b15.endToEnd = -1;
                    return;
                }
            default:
                throw new IllegalArgumentException(x(i11) + " to " + x(i13) + " unknown");
        }
    }
}
