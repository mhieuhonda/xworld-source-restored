package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import androidx.annotation.NonNull;
import androidx.appcompat.R$attr;
import androidx.appcompat.R$styleable;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public class ListPopupWindow implements androidx.appcompat.view.menu.p {
    public static Method G = null;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public static Method f1213H = null;
    public static Method I = null;
    public static final int INPUT_METHOD_FROM_FOCUSABLE = 0;
    public static final int INPUT_METHOD_NEEDED = 1;
    public static final int INPUT_METHOD_NOT_NEEDED = 2;
    public static final int MATCH_PARENT = -1;
    public static final int POSITION_PROMPT_ABOVE = 0;
    public static final int POSITION_PROMPT_BELOW = 1;
    public static final int WRAP_CONTENT = -2;
    public Runnable A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final Handler f1214B;
    public final Rect C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public Rect f1215D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public boolean f1216E;
    public PopupWindow F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f1217a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ListAdapter f1218b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public DropDownListView f1219c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1220d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1221e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f1222f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1223g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f1224h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f1225i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f1226j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f1227k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f1228l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f1229m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f1230n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f1231o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public View f1232p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f1233q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public DataSetObserver f1234r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public View f1235s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Drawable f1236t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public AdapterView.OnItemClickListener f1237u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public AdapterView.OnItemSelectedListener f1238v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final j f1239w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final i f1240x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final h f1241y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final f f1242z;

    public class a extends c0 {
        public a(View view) {
            super(view);
        }

        @Override // androidx.appcompat.widget.c0
        public ListPopupWindow getPopup() {
            return ListPopupWindow.this;
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            View anchorView = ListPopupWindow.this.getAnchorView();
            if (anchorView == null || anchorView.getWindowToken() == null) {
                return;
            }
            ListPopupWindow.this.show();
        }
    }

    public class c implements AdapterView.OnItemSelectedListener {
        public c() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView<?> adapterView, View view, int i10, long j10) {
            DropDownListView dropDownListView;
            if (i10 == -1 || (dropDownListView = ListPopupWindow.this.f1219c) == null) {
                return;
            }
            dropDownListView.setListSelectionHidden(false);
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView<?> adapterView) {
        }
    }

    public static class d {
        public static int a(PopupWindow popupWindow, View view, int i10, boolean z10) {
            return popupWindow.getMaxAvailableHeight(view, i10, z10);
        }
    }

    public static class e {
        public static void a(PopupWindow popupWindow, Rect rect) {
            popupWindow.setEpicenterBounds(rect);
        }

        public static void b(PopupWindow popupWindow, boolean z10) {
            popupWindow.setIsClippedToScreen(z10);
        }
    }

    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ListPopupWindow.this.clearListSelection();
        }
    }

    public class g extends DataSetObserver {
        public g() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            if (ListPopupWindow.this.isShowing()) {
                ListPopupWindow.this.show();
            }
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            ListPopupWindow.this.dismiss();
        }
    }

    public class h implements AbsListView.OnScrollListener {
        public h() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView absListView, int i10, int i11, int i12) {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView absListView, int i10) {
            if (i10 != 1 || ListPopupWindow.this.isInputMethodNotNeeded() || ListPopupWindow.this.F.getContentView() == null) {
                return;
            }
            ListPopupWindow listPopupWindow = ListPopupWindow.this;
            listPopupWindow.f1214B.removeCallbacks(listPopupWindow.f1239w);
            ListPopupWindow.this.f1239w.run();
        }
    }

    public class i implements View.OnTouchListener {
        public i() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            PopupWindow popupWindow;
            int action = motionEvent.getAction();
            int x10 = (int) motionEvent.getX();
            int y10 = (int) motionEvent.getY();
            if (action == 0 && (popupWindow = ListPopupWindow.this.F) != null && popupWindow.isShowing() && x10 >= 0 && x10 < ListPopupWindow.this.F.getWidth() && y10 >= 0 && y10 < ListPopupWindow.this.F.getHeight()) {
                ListPopupWindow listPopupWindow = ListPopupWindow.this;
                listPopupWindow.f1214B.postDelayed(listPopupWindow.f1239w, 250L);
                return false;
            }
            if (action != 1) {
                return false;
            }
            ListPopupWindow listPopupWindow2 = ListPopupWindow.this;
            listPopupWindow2.f1214B.removeCallbacks(listPopupWindow2.f1239w);
            return false;
        }
    }

    public class j implements Runnable {
        public j() {
        }

        @Override // java.lang.Runnable
        public void run() {
            DropDownListView dropDownListView = ListPopupWindow.this.f1219c;
            if (dropDownListView == null || !dropDownListView.isAttachedToWindow() || ListPopupWindow.this.f1219c.getCount() <= ListPopupWindow.this.f1219c.getChildCount()) {
                return;
            }
            int childCount = ListPopupWindow.this.f1219c.getChildCount();
            ListPopupWindow listPopupWindow = ListPopupWindow.this;
            if (childCount <= listPopupWindow.f1231o) {
                listPopupWindow.F.setInputMethodMode(2);
                ListPopupWindow.this.show();
            }
        }
    }

    static {
        int i10 = Build.VERSION.SDK_INT;
        Class cls = Boolean.TYPE;
        if (i10 <= 28) {
            try {
                G = PopupWindow.class.getDeclaredMethod("setClipToScreenEnabled", cls);
            } catch (NoSuchMethodException unused) {
                Log.i("ListPopupWindow", "Could not find method setClipToScreenEnabled() on PopupWindow. Oh well.");
            }
            try {
                I = PopupWindow.class.getDeclaredMethod("setEpicenterBounds", Rect.class);
            } catch (NoSuchMethodException unused2) {
                Log.i("ListPopupWindow", "Could not find method setEpicenterBounds(Rect) on PopupWindow. Oh well.");
            }
        }
        if (Build.VERSION.SDK_INT <= 23) {
            try {
                f1213H = PopupWindow.class.getDeclaredMethod("getMaxAvailableHeight", View.class, Integer.TYPE, cls);
            } catch (NoSuchMethodException unused3) {
                Log.i("ListPopupWindow", "Could not find method getMaxAvailableHeight(View, int, boolean) on PopupWindow. Oh well.");
            }
        }
    }

    public ListPopupWindow(@NonNull Context context) {
        this(context, null, R$attr.listPopupWindowStyle);
    }

    public static boolean d(int i10) {
        return i10 == 66 || i10 == 23;
    }

    public final int a() {
        int measuredHeight;
        int i10;
        int iMakeMeasureSpec;
        View view;
        int i11;
        if (this.f1219c == null) {
            Context context = this.f1217a;
            this.A = new b();
            DropDownListView dropDownListViewB = b(context, !this.f1216E);
            this.f1219c = dropDownListViewB;
            Drawable drawable = this.f1236t;
            if (drawable != null) {
                dropDownListViewB.setSelector(drawable);
            }
            this.f1219c.setAdapter(this.f1218b);
            this.f1219c.setOnItemClickListener(this.f1237u);
            this.f1219c.setFocusable(true);
            this.f1219c.setFocusableInTouchMode(true);
            this.f1219c.setOnItemSelectedListener(new c());
            this.f1219c.setOnScrollListener(this.f1241y);
            AdapterView.OnItemSelectedListener onItemSelectedListener = this.f1238v;
            if (onItemSelectedListener != null) {
                this.f1219c.setOnItemSelectedListener(onItemSelectedListener);
            }
            DropDownListView dropDownListView = this.f1219c;
            View view2 = this.f1232p;
            if (view2 != null) {
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0, 1.0f);
                int i12 = this.f1233q;
                if (i12 == 0) {
                    linearLayout.addView(view2);
                    linearLayout.addView(dropDownListView, layoutParams);
                } else if (i12 != 1) {
                    Log.e("ListPopupWindow", "Invalid hint position " + this.f1233q);
                } else {
                    linearLayout.addView(dropDownListView, layoutParams);
                    linearLayout.addView(view2);
                }
                int i13 = this.f1221e;
                if (i13 >= 0) {
                    i11 = Integer.MIN_VALUE;
                } else {
                    i13 = 0;
                    i11 = 0;
                }
                view2.measure(View.MeasureSpec.makeMeasureSpec(i13, i11), 0);
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) view2.getLayoutParams();
                measuredHeight = view2.getMeasuredHeight() + layoutParams2.topMargin + layoutParams2.bottomMargin;
                view = linearLayout;
            } else {
                measuredHeight = 0;
                view = dropDownListView;
            }
            this.F.setContentView(view);
        } else {
            View view3 = this.f1232p;
            if (view3 != null) {
                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) view3.getLayoutParams();
                measuredHeight = view3.getMeasuredHeight() + layoutParams3.topMargin + layoutParams3.bottomMargin;
            } else {
                measuredHeight = 0;
            }
        }
        Drawable background = this.F.getBackground();
        if (background != null) {
            background.getPadding(this.C);
            Rect rect = this.C;
            int i14 = rect.top;
            i10 = rect.bottom + i14;
            if (!this.f1225i) {
                this.f1223g = -i14;
            }
        } else {
            this.C.setEmpty();
            i10 = 0;
        }
        int iC = c(getAnchorView(), this.f1223g, this.F.getInputMethodMode() == 2);
        if (this.f1229m || this.f1220d == -1) {
            return iC + i10;
        }
        int i15 = this.f1221e;
        if (i15 == -2) {
            int i16 = this.f1217a.getResources().getDisplayMetrics().widthPixels;
            Rect rect2 = this.C;
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i16 - (rect2.left + rect2.right), Integer.MIN_VALUE);
        } else if (i15 != -1) {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i15, 1073741824);
        } else {
            int i17 = this.f1217a.getResources().getDisplayMetrics().widthPixels;
            Rect rect3 = this.C;
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i17 - (rect3.left + rect3.right), 1073741824);
        }
        int iMeasureHeightOfChildrenCompat = this.f1219c.measureHeightOfChildrenCompat(iMakeMeasureSpec, 0, -1, iC - measuredHeight, -1);
        if (iMeasureHeightOfChildrenCompat > 0) {
            measuredHeight += i10 + this.f1219c.getPaddingTop() + this.f1219c.getPaddingBottom();
        }
        return iMeasureHeightOfChildrenCompat + measuredHeight;
    }

    public DropDownListView b(Context context, boolean z10) {
        return new DropDownListView(context, z10);
    }

    public final int c(View view, int i10, boolean z10) {
        if (Build.VERSION.SDK_INT > 23) {
            return d.a(this.F, view, i10, z10);
        }
        Method method = f1213H;
        if (method != null) {
            try {
                return ((Integer) method.invoke(this.F, view, Integer.valueOf(i10), Boolean.valueOf(z10))).intValue();
            } catch (Exception unused) {
                Log.i("ListPopupWindow", "Could not call getMaxAvailableHeightMethod(View, int, boolean) on PopupWindow. Using the public version.");
            }
        }
        return this.F.getMaxAvailableHeight(view, i10);
    }

    public void clearListSelection() {
        DropDownListView dropDownListView = this.f1219c;
        if (dropDownListView != null) {
            dropDownListView.setListSelectionHidden(true);
            dropDownListView.requestLayout();
        }
    }

    public View.OnTouchListener createDragToOpenListener(View view) {
        return new a(view);
    }

    @Override // androidx.appcompat.view.menu.p
    public void dismiss() {
        this.F.dismiss();
        e();
        this.F.setContentView(null);
        this.f1219c = null;
        this.f1214B.removeCallbacks(this.f1239w);
    }

    public final void e() {
        View view = this.f1232p;
        if (view != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.f1232p);
            }
        }
    }

    public final void f(boolean z10) {
        if (Build.VERSION.SDK_INT > 28) {
            e.b(this.F, z10);
            return;
        }
        Method method = G;
        if (method != null) {
            try {
                method.invoke(this.F, Boolean.valueOf(z10));
            } catch (Exception unused) {
                Log.i("ListPopupWindow", "Could not call setClipToScreenEnabled() on PopupWindow. Oh well.");
            }
        }
    }

    public View getAnchorView() {
        return this.f1235s;
    }

    public int getAnimationStyle() {
        return this.F.getAnimationStyle();
    }

    public Drawable getBackground() {
        return this.F.getBackground();
    }

    public Rect getEpicenterBounds() {
        if (this.f1215D != null) {
            return new Rect(this.f1215D);
        }
        return null;
    }

    public int getHeight() {
        return this.f1220d;
    }

    public int getHorizontalOffset() {
        return this.f1222f;
    }

    public int getInputMethodMode() {
        return this.F.getInputMethodMode();
    }

    @Override // androidx.appcompat.view.menu.p
    public ListView getListView() {
        return this.f1219c;
    }

    public int getPromptPosition() {
        return this.f1233q;
    }

    public Object getSelectedItem() {
        if (isShowing()) {
            return this.f1219c.getSelectedItem();
        }
        return null;
    }

    public long getSelectedItemId() {
        if (isShowing()) {
            return this.f1219c.getSelectedItemId();
        }
        return Long.MIN_VALUE;
    }

    public int getSelectedItemPosition() {
        if (isShowing()) {
            return this.f1219c.getSelectedItemPosition();
        }
        return -1;
    }

    public View getSelectedView() {
        if (isShowing()) {
            return this.f1219c.getSelectedView();
        }
        return null;
    }

    public int getSoftInputMode() {
        return this.F.getSoftInputMode();
    }

    public int getVerticalOffset() {
        if (this.f1225i) {
            return this.f1223g;
        }
        return 0;
    }

    public int getWidth() {
        return this.f1221e;
    }

    public boolean isDropDownAlwaysVisible() {
        return this.f1229m;
    }

    public boolean isInputMethodNotNeeded() {
        return this.F.getInputMethodMode() == 2;
    }

    public boolean isModal() {
        return this.f1216E;
    }

    @Override // androidx.appcompat.view.menu.p
    public boolean isShowing() {
        return this.F.isShowing();
    }

    public boolean onKeyDown(int i10, @NonNull KeyEvent keyEvent) {
        int iLookForSelectablePosition;
        int count;
        if (isShowing() && i10 != 62 && (this.f1219c.getSelectedItemPosition() >= 0 || !d(i10))) {
            int selectedItemPosition = this.f1219c.getSelectedItemPosition();
            boolean zIsAboveAnchor = this.F.isAboveAnchor();
            ListAdapter listAdapter = this.f1218b;
            if (listAdapter != null) {
                boolean zAreAllItemsEnabled = listAdapter.areAllItemsEnabled();
                iLookForSelectablePosition = zAreAllItemsEnabled ? 0 : this.f1219c.lookForSelectablePosition(0, true);
                count = zAreAllItemsEnabled ? listAdapter.getCount() - 1 : this.f1219c.lookForSelectablePosition(listAdapter.getCount() - 1, false);
            } else {
                iLookForSelectablePosition = Integer.MAX_VALUE;
                count = Integer.MIN_VALUE;
            }
            if ((!zIsAboveAnchor && i10 == 19 && selectedItemPosition <= iLookForSelectablePosition) || (zIsAboveAnchor && i10 == 20 && selectedItemPosition >= count)) {
                clearListSelection();
                this.F.setInputMethodMode(1);
                show();
                return true;
            }
            this.f1219c.setListSelectionHidden(false);
            if (this.f1219c.onKeyDown(i10, keyEvent)) {
                this.F.setInputMethodMode(2);
                this.f1219c.requestFocusFromTouch();
                show();
                if (i10 == 19 || i10 == 20 || i10 == 23 || i10 == 66) {
                    return true;
                }
            } else if (zIsAboveAnchor || i10 != 20) {
                if (zIsAboveAnchor && i10 == 19 && selectedItemPosition == iLookForSelectablePosition) {
                    return true;
                }
            } else if (selectedItemPosition == count) {
                return true;
            }
        }
        return false;
    }

    public boolean onKeyPreIme(int i10, @NonNull KeyEvent keyEvent) {
        if (i10 != 4 || !isShowing()) {
            return false;
        }
        View view = this.f1235s;
        if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
            KeyEvent.DispatcherState keyDispatcherState = view.getKeyDispatcherState();
            if (keyDispatcherState != null) {
                keyDispatcherState.startTracking(keyEvent, this);
            }
            return true;
        }
        if (keyEvent.getAction() != 1) {
            return false;
        }
        KeyEvent.DispatcherState keyDispatcherState2 = view.getKeyDispatcherState();
        if (keyDispatcherState2 != null) {
            keyDispatcherState2.handleUpEvent(keyEvent);
        }
        if (!keyEvent.isTracking() || keyEvent.isCanceled()) {
            return false;
        }
        dismiss();
        return true;
    }

    public boolean onKeyUp(int i10, @NonNull KeyEvent keyEvent) {
        if (!isShowing() || this.f1219c.getSelectedItemPosition() < 0) {
            return false;
        }
        boolean zOnKeyUp = this.f1219c.onKeyUp(i10, keyEvent);
        if (zOnKeyUp && d(i10)) {
            dismiss();
        }
        return zOnKeyUp;
    }

    public boolean performItemClick(int i10) {
        if (!isShowing()) {
            return false;
        }
        if (this.f1237u == null) {
            return true;
        }
        DropDownListView dropDownListView = this.f1219c;
        this.f1237u.onItemClick(dropDownListView, dropDownListView.getChildAt(i10 - dropDownListView.getFirstVisiblePosition()), i10, dropDownListView.getAdapter().getItemId(i10));
        return true;
    }

    public void postShow() {
        this.f1214B.post(this.A);
    }

    public void setAdapter(ListAdapter listAdapter) {
        DataSetObserver dataSetObserver = this.f1234r;
        if (dataSetObserver == null) {
            this.f1234r = new g();
        } else {
            ListAdapter listAdapter2 = this.f1218b;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(dataSetObserver);
            }
        }
        this.f1218b = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.f1234r);
        }
        DropDownListView dropDownListView = this.f1219c;
        if (dropDownListView != null) {
            dropDownListView.setAdapter(this.f1218b);
        }
    }

    public void setAnchorView(View view) {
        this.f1235s = view;
    }

    public void setAnimationStyle(int i10) {
        this.F.setAnimationStyle(i10);
    }

    public void setBackgroundDrawable(Drawable drawable) {
        this.F.setBackgroundDrawable(drawable);
    }

    public void setContentWidth(int i10) {
        Drawable background = this.F.getBackground();
        if (background == null) {
            setWidth(i10);
            return;
        }
        background.getPadding(this.C);
        Rect rect = this.C;
        this.f1221e = rect.left + rect.right + i10;
    }

    public void setDropDownAlwaysVisible(boolean z10) {
        this.f1229m = z10;
    }

    public void setDropDownGravity(int i10) {
        this.f1228l = i10;
    }

    public void setEpicenterBounds(Rect rect) {
        this.f1215D = rect != null ? new Rect(rect) : null;
    }

    public void setForceIgnoreOutsideTouch(boolean z10) {
        this.f1230n = z10;
    }

    public void setHeight(int i10) {
        if (i10 < 0 && -2 != i10 && -1 != i10) {
            throw new IllegalArgumentException("Invalid height. Must be a positive value, MATCH_PARENT, or WRAP_CONTENT.");
        }
        this.f1220d = i10;
    }

    public void setHorizontalOffset(int i10) {
        this.f1222f = i10;
    }

    public void setInputMethodMode(int i10) {
        this.F.setInputMethodMode(i10);
    }

    public void setListSelector(Drawable drawable) {
        this.f1236t = drawable;
    }

    public void setModal(boolean z10) {
        this.f1216E = z10;
        this.F.setFocusable(z10);
    }

    public void setOnDismissListener(PopupWindow.OnDismissListener onDismissListener) {
        this.F.setOnDismissListener(onDismissListener);
    }

    public void setOnItemClickListener(AdapterView.OnItemClickListener onItemClickListener) {
        this.f1237u = onItemClickListener;
    }

    public void setOnItemSelectedListener(AdapterView.OnItemSelectedListener onItemSelectedListener) {
        this.f1238v = onItemSelectedListener;
    }

    public void setOverlapAnchor(boolean z10) {
        this.f1227k = true;
        this.f1226j = z10;
    }

    public void setPromptPosition(int i10) {
        this.f1233q = i10;
    }

    public void setPromptView(View view) {
        boolean zIsShowing = isShowing();
        if (zIsShowing) {
            e();
        }
        this.f1232p = view;
        if (zIsShowing) {
            show();
        }
    }

    public void setSelection(int i10) {
        DropDownListView dropDownListView = this.f1219c;
        if (!isShowing() || dropDownListView == null) {
            return;
        }
        dropDownListView.setListSelectionHidden(false);
        dropDownListView.setSelection(i10);
        if (dropDownListView.getChoiceMode() != 0) {
            dropDownListView.setItemChecked(i10, true);
        }
    }

    public void setSoftInputMode(int i10) {
        this.F.setSoftInputMode(i10);
    }

    public void setVerticalOffset(int i10) {
        this.f1223g = i10;
        this.f1225i = true;
    }

    public void setWidth(int i10) {
        this.f1221e = i10;
    }

    public void setWindowLayoutType(int i10) {
        this.f1224h = i10;
    }

    @Override // androidx.appcompat.view.menu.p
    public void show() {
        int iA = a();
        boolean zIsInputMethodNotNeeded = isInputMethodNotNeeded();
        androidx.core.widget.m.setWindowLayoutType(this.F, this.f1224h);
        if (this.F.isShowing()) {
            if (getAnchorView().isAttachedToWindow()) {
                int width = this.f1221e;
                if (width == -1) {
                    width = -1;
                } else if (width == -2) {
                    width = getAnchorView().getWidth();
                }
                int i10 = this.f1220d;
                if (i10 == -1) {
                    if (!zIsInputMethodNotNeeded) {
                        iA = -1;
                    }
                    if (zIsInputMethodNotNeeded) {
                        this.F.setWidth(this.f1221e == -1 ? -1 : 0);
                        this.F.setHeight(0);
                    } else {
                        this.F.setWidth(this.f1221e == -1 ? -1 : 0);
                        this.F.setHeight(-1);
                    }
                } else if (i10 != -2) {
                    iA = i10;
                }
                this.F.setOutsideTouchable((this.f1230n || this.f1229m) ? false : true);
                this.F.update(getAnchorView(), this.f1222f, this.f1223g, width < 0 ? -1 : width, iA < 0 ? -1 : iA);
                return;
            }
            return;
        }
        int width2 = this.f1221e;
        if (width2 == -1) {
            width2 = -1;
        } else if (width2 == -2) {
            width2 = getAnchorView().getWidth();
        }
        int i11 = this.f1220d;
        if (i11 == -1) {
            iA = -1;
        } else if (i11 != -2) {
            iA = i11;
        }
        this.F.setWidth(width2);
        this.F.setHeight(iA);
        f(true);
        this.F.setOutsideTouchable((this.f1230n || this.f1229m) ? false : true);
        this.F.setTouchInterceptor(this.f1240x);
        if (this.f1227k) {
            androidx.core.widget.m.setOverlapAnchor(this.F, this.f1226j);
        }
        if (Build.VERSION.SDK_INT <= 28) {
            Method method = I;
            if (method != null) {
                try {
                    method.invoke(this.F, this.f1215D);
                } catch (Exception e10) {
                    Log.e("ListPopupWindow", "Could not invoke setEpicenterBounds on PopupWindow", e10);
                }
            }
        } else {
            e.a(this.F, this.f1215D);
        }
        androidx.core.widget.m.showAsDropDown(this.F, getAnchorView(), this.f1222f, this.f1223g, this.f1228l);
        this.f1219c.setSelection(-1);
        if (!this.f1216E || this.f1219c.isInTouchMode()) {
            clearListSelection();
        }
        if (this.f1216E) {
            return;
        }
        this.f1214B.post(this.f1242z);
    }

    public ListPopupWindow(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.listPopupWindowStyle);
    }

    public ListPopupWindow(@NonNull Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0);
    }

    public ListPopupWindow(@NonNull Context context, AttributeSet attributeSet, int i10, int i11) {
        this.f1220d = -2;
        this.f1221e = -2;
        this.f1224h = 1002;
        this.f1228l = 0;
        this.f1229m = false;
        this.f1230n = false;
        this.f1231o = Integer.MAX_VALUE;
        this.f1233q = 0;
        this.f1239w = new j();
        this.f1240x = new i();
        this.f1241y = new h();
        this.f1242z = new f();
        this.C = new Rect();
        this.f1217a = context;
        this.f1214B = new Handler(context.getMainLooper());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.ListPopupWindow, i10, i11);
        this.f1222f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.ListPopupWindow_android_dropDownHorizontalOffset, 0);
        int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.ListPopupWindow_android_dropDownVerticalOffset, 0);
        this.f1223g = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.f1225i = true;
        }
        typedArrayObtainStyledAttributes.recycle();
        k kVar = new k(context, attributeSet, i10, i11);
        this.F = kVar;
        kVar.setInputMethodMode(1);
    }
}
