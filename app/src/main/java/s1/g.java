package s1;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.appcompat.R$styleable;
import androidx.appcompat.view.menu.MenuItemWrapperICS;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.widget.m0;
import androidx.appcompat.widget.z;
import androidx.core.view.k0;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public class g extends MenuInflater {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Class[] f45412e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Class[] f45413f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object[] f45414a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object[] f45415b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Context f45416c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f45417d;

    public static class a implements MenuItem.OnMenuItemClickListener {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Class[] f45418c = {MenuItem.class};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f45419a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Method f45420b;

        public a(Object obj, String str) {
            this.f45419a = obj;
            Class<?> cls = obj.getClass();
            try {
                this.f45420b = cls.getMethod(str, f45418c);
            } catch (Exception e10) {
                InflateException inflateException = new InflateException("Couldn't resolve menu item onClick handler " + str + " in class " + cls.getName());
                inflateException.initCause(e10);
                throw inflateException;
            }
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            try {
                if (this.f45420b.getReturnType() == Boolean.TYPE) {
                    return ((Boolean) this.f45420b.invoke(this.f45419a, menuItem)).booleanValue();
                }
                this.f45420b.invoke(this.f45419a, menuItem);
                return true;
            } catch (Exception e10) {
                throw new RuntimeException(e10);
            }
        }
    }

    public class b {
        public androidx.core.view.b A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        public CharSequence f45421B;
        public CharSequence C;

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        public ColorStateList f45422D = null;

        /* JADX INFO: renamed from: E, reason: collision with root package name */
        public PorterDuff.Mode f45423E = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Menu f45424a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f45425b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f45426c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f45427d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f45428e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f45429f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f45430g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f45431h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f45432i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f45433j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public CharSequence f45434k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public CharSequence f45435l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f45436m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public char f45437n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public int f45438o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public char f45439p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f45440q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public int f45441r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public boolean f45442s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public boolean f45443t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public boolean f45444u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public int f45445v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public int f45446w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public String f45447x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public String f45448y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public String f45449z;

        public b(Menu menu) {
            this.f45424a = menu;
            resetGroup();
        }

        public final char a(String str) {
            if (str == null) {
                return (char) 0;
            }
            return str.charAt(0);
        }

        public void addItem() {
            this.f45431h = true;
            c(this.f45424a.add(this.f45425b, this.f45432i, this.f45433j, this.f45434k));
        }

        public SubMenu addSubMenuItem() {
            this.f45431h = true;
            SubMenu subMenuAddSubMenu = this.f45424a.addSubMenu(this.f45425b, this.f45432i, this.f45433j, this.f45434k);
            c(subMenuAddSubMenu.getItem());
            return subMenuAddSubMenu;
        }

        public final Object b(String str, Class[] clsArr, Object[] objArr) {
            try {
                Constructor<?> constructor = Class.forName(str, false, g.this.f45416c.getClassLoader()).getConstructor(clsArr);
                constructor.setAccessible(true);
                return constructor.newInstance(objArr);
            } catch (Exception e10) {
                Log.w("SupportMenuInflater", "Cannot instantiate class: " + str, e10);
                return null;
            }
        }

        public final void c(MenuItem menuItem) {
            boolean z10 = false;
            menuItem.setChecked(this.f45442s).setVisible(this.f45443t).setEnabled(this.f45444u).setCheckable(this.f45441r >= 1).setTitleCondensed(this.f45435l).setIcon(this.f45436m);
            int i10 = this.f45445v;
            if (i10 >= 0) {
                menuItem.setShowAsAction(i10);
            }
            if (this.f45449z != null) {
                if (g.this.f45416c.isRestricted()) {
                    throw new IllegalStateException("The android:onClick attribute cannot be used within a restricted context");
                }
                menuItem.setOnMenuItemClickListener(new a(g.this.b(), this.f45449z));
            }
            if (this.f45441r >= 2) {
                if (menuItem instanceof j) {
                    ((j) menuItem).setExclusiveCheckable(true);
                } else if (menuItem instanceof MenuItemWrapperICS) {
                    ((MenuItemWrapperICS) menuItem).setExclusiveCheckable(true);
                }
            }
            String str = this.f45447x;
            if (str != null) {
                menuItem.setActionView((View) b(str, g.f45412e, g.this.f45414a));
                z10 = true;
            }
            int i11 = this.f45446w;
            if (i11 > 0) {
                if (z10) {
                    Log.w("SupportMenuInflater", "Ignoring attribute 'itemActionViewLayout'. Action view already specified.");
                } else {
                    menuItem.setActionView(i11);
                }
            }
            androidx.core.view.b bVar = this.A;
            if (bVar != null) {
                k0.setActionProvider(menuItem, bVar);
            }
            k0.setContentDescription(menuItem, this.f45421B);
            k0.setTooltipText(menuItem, this.C);
            k0.setAlphabeticShortcut(menuItem, this.f45437n, this.f45438o);
            k0.setNumericShortcut(menuItem, this.f45439p, this.f45440q);
            PorterDuff.Mode mode = this.f45423E;
            if (mode != null) {
                k0.setIconTintMode(menuItem, mode);
            }
            ColorStateList colorStateList = this.f45422D;
            if (colorStateList != null) {
                k0.setIconTintList(menuItem, colorStateList);
            }
        }

        public boolean hasAddedItem() {
            return this.f45431h;
        }

        public void readGroup(AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = g.this.f45416c.obtainStyledAttributes(attributeSet, R$styleable.MenuGroup);
            this.f45425b = typedArrayObtainStyledAttributes.getResourceId(R$styleable.MenuGroup_android_id, 0);
            this.f45426c = typedArrayObtainStyledAttributes.getInt(R$styleable.MenuGroup_android_menuCategory, 0);
            this.f45427d = typedArrayObtainStyledAttributes.getInt(R$styleable.MenuGroup_android_orderInCategory, 0);
            this.f45428e = typedArrayObtainStyledAttributes.getInt(R$styleable.MenuGroup_android_checkableBehavior, 0);
            this.f45429f = typedArrayObtainStyledAttributes.getBoolean(R$styleable.MenuGroup_android_visible, true);
            this.f45430g = typedArrayObtainStyledAttributes.getBoolean(R$styleable.MenuGroup_android_enabled, true);
            typedArrayObtainStyledAttributes.recycle();
        }

        public void readItem(AttributeSet attributeSet) {
            m0 m0VarObtainStyledAttributes = m0.obtainStyledAttributes(g.this.f45416c, attributeSet, R$styleable.MenuItem);
            this.f45432i = m0VarObtainStyledAttributes.getResourceId(R$styleable.MenuItem_android_id, 0);
            this.f45433j = (m0VarObtainStyledAttributes.getInt(R$styleable.MenuItem_android_menuCategory, this.f45426c) & y4.a.CATEGORY_MASK) | (m0VarObtainStyledAttributes.getInt(R$styleable.MenuItem_android_orderInCategory, this.f45427d) & 65535);
            this.f45434k = m0VarObtainStyledAttributes.getText(R$styleable.MenuItem_android_title);
            this.f45435l = m0VarObtainStyledAttributes.getText(R$styleable.MenuItem_android_titleCondensed);
            this.f45436m = m0VarObtainStyledAttributes.getResourceId(R$styleable.MenuItem_android_icon, 0);
            this.f45437n = a(m0VarObtainStyledAttributes.getString(R$styleable.MenuItem_android_alphabeticShortcut));
            this.f45438o = m0VarObtainStyledAttributes.getInt(R$styleable.MenuItem_alphabeticModifiers, 4096);
            this.f45439p = a(m0VarObtainStyledAttributes.getString(R$styleable.MenuItem_android_numericShortcut));
            this.f45440q = m0VarObtainStyledAttributes.getInt(R$styleable.MenuItem_numericModifiers, 4096);
            if (m0VarObtainStyledAttributes.hasValue(R$styleable.MenuItem_android_checkable)) {
                this.f45441r = m0VarObtainStyledAttributes.getBoolean(R$styleable.MenuItem_android_checkable, false) ? 1 : 0;
            } else {
                this.f45441r = this.f45428e;
            }
            this.f45442s = m0VarObtainStyledAttributes.getBoolean(R$styleable.MenuItem_android_checked, false);
            this.f45443t = m0VarObtainStyledAttributes.getBoolean(R$styleable.MenuItem_android_visible, this.f45429f);
            this.f45444u = m0VarObtainStyledAttributes.getBoolean(R$styleable.MenuItem_android_enabled, this.f45430g);
            this.f45445v = m0VarObtainStyledAttributes.getInt(R$styleable.MenuItem_showAsAction, -1);
            this.f45449z = m0VarObtainStyledAttributes.getString(R$styleable.MenuItem_android_onClick);
            this.f45446w = m0VarObtainStyledAttributes.getResourceId(R$styleable.MenuItem_actionLayout, 0);
            this.f45447x = m0VarObtainStyledAttributes.getString(R$styleable.MenuItem_actionViewClass);
            String string = m0VarObtainStyledAttributes.getString(R$styleable.MenuItem_actionProviderClass);
            this.f45448y = string;
            boolean z10 = string != null;
            if (z10 && this.f45446w == 0 && this.f45447x == null) {
                this.A = (androidx.core.view.b) b(string, g.f45413f, g.this.f45415b);
            } else {
                if (z10) {
                    Log.w("SupportMenuInflater", "Ignoring attribute 'actionProviderClass'. Action view already specified.");
                }
                this.A = null;
            }
            this.f45421B = m0VarObtainStyledAttributes.getText(R$styleable.MenuItem_contentDescription);
            this.C = m0VarObtainStyledAttributes.getText(R$styleable.MenuItem_tooltipText);
            if (m0VarObtainStyledAttributes.hasValue(R$styleable.MenuItem_iconTintMode)) {
                this.f45423E = z.parseTintMode(m0VarObtainStyledAttributes.getInt(R$styleable.MenuItem_iconTintMode, -1), this.f45423E);
            } else {
                this.f45423E = null;
            }
            if (m0VarObtainStyledAttributes.hasValue(R$styleable.MenuItem_iconTint)) {
                this.f45422D = m0VarObtainStyledAttributes.getColorStateList(R$styleable.MenuItem_iconTint);
            } else {
                this.f45422D = null;
            }
            m0VarObtainStyledAttributes.recycle();
            this.f45431h = false;
        }

        public void resetGroup() {
            this.f45425b = 0;
            this.f45426c = 0;
            this.f45427d = 0;
            this.f45428e = 0;
            this.f45429f = true;
            this.f45430g = true;
        }
    }

    static {
        Class[] clsArr = {Context.class};
        f45412e = clsArr;
        f45413f = clsArr;
    }

    public g(Context context) {
        super(context);
        this.f45416c = context;
        Object[] objArr = {context};
        this.f45414a = objArr;
        this.f45415b = objArr;
    }

    public final Object a(Object obj) {
        return (!(obj instanceof Activity) && (obj instanceof ContextWrapper)) ? a(((ContextWrapper) obj).getBaseContext()) : obj;
    }

    public Object b() {
        if (this.f45417d == null) {
            this.f45417d = a(this.f45416c);
        }
        return this.f45417d;
    }

    public final void c(XmlPullParser xmlPullParser, AttributeSet attributeSet, Menu menu) throws XmlPullParserException, IOException {
        b bVar = new b(menu);
        int eventType = xmlPullParser.getEventType();
        while (true) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if (!name.equals("menu")) {
                    throw new RuntimeException("Expecting menu, got " + name);
                }
                eventType = xmlPullParser.next();
            } else {
                eventType = xmlPullParser.next();
                if (eventType == 1) {
                    break;
                }
            }
        }
        boolean z10 = false;
        boolean z11 = false;
        String str = null;
        while (!z10) {
            if (eventType == 1) {
                throw new RuntimeException("Unexpected end of document");
            }
            if (eventType != 2) {
                if (eventType == 3) {
                    String name2 = xmlPullParser.getName();
                    if (z11 && name2.equals(str)) {
                        z11 = false;
                        str = null;
                    } else if (name2.equals("group")) {
                        bVar.resetGroup();
                    } else if (name2.equals("item")) {
                        if (!bVar.hasAddedItem()) {
                            androidx.core.view.b bVar2 = bVar.A;
                            if (bVar2 == null || !bVar2.hasSubMenu()) {
                                bVar.addItem();
                            } else {
                                bVar.addSubMenuItem();
                            }
                        }
                    } else if (name2.equals("menu")) {
                        z10 = true;
                    }
                }
            } else if (!z11) {
                String name3 = xmlPullParser.getName();
                if (name3.equals("group")) {
                    bVar.readGroup(attributeSet);
                } else if (name3.equals("item")) {
                    bVar.readItem(attributeSet);
                } else if (name3.equals("menu")) {
                    c(xmlPullParser, attributeSet, bVar.addSubMenuItem());
                } else {
                    str = name3;
                    z11 = true;
                }
            }
            eventType = xmlPullParser.next();
        }
    }

    @Override // android.view.MenuInflater
    public void inflate(int i10, Menu menu) {
        if (!(menu instanceof y4.a)) {
            super.inflate(i10, menu);
            return;
        }
        XmlResourceParser layout = null;
        boolean z10 = false;
        try {
            try {
                layout = this.f45416c.getResources().getLayout(i10);
                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(layout);
                if (menu instanceof androidx.appcompat.view.menu.g) {
                    androidx.appcompat.view.menu.g gVar = (androidx.appcompat.view.menu.g) menu;
                    if (gVar.isDispatchingItemsChanged()) {
                        gVar.stopDispatchingItemsChanged();
                        z10 = true;
                    }
                }
                c(layout, attributeSetAsAttributeSet, menu);
                if (z10) {
                    ((androidx.appcompat.view.menu.g) menu).startDispatchingItemsChanged();
                }
                if (layout != null) {
                    layout.close();
                }
            } catch (IOException e10) {
                throw new InflateException("Error inflating menu XML", e10);
            } catch (XmlPullParserException e11) {
                throw new InflateException("Error inflating menu XML", e11);
            }
        } catch (Throwable th2) {
            if (z10) {
                ((androidx.appcompat.view.menu.g) menu).startDispatchingItemsChanged();
            }
            if (layout != null) {
                layout.close();
            }
            throw th2;
        }
    }
}
