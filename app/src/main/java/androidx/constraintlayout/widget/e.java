package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.SparseArray;
import android.util.Xml;
import java.util.ArrayList;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: loaded from: classes3.dex */
public class e {
    public static final String TAG = "ConstraintLayoutStates";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f12159a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f12160b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f12161c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public SparseArray f12162d = new SparseArray();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public SparseArray f12163e = new SparseArray();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public c f12164f = null;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f12165a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public ArrayList f12166b = new ArrayList();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f12167c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f12168d;

        public a(Context context, XmlPullParser xmlPullParser) {
            this.f12167c = -1;
            this.f12168d = false;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), R$styleable.State);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == R$styleable.State_android_id) {
                    this.f12165a = typedArrayObtainStyledAttributes.getResourceId(index, this.f12165a);
                } else if (index == R$styleable.State_constraints) {
                    this.f12167c = typedArrayObtainStyledAttributes.getResourceId(index, this.f12167c);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f12167c);
                    context.getResources().getResourceName(this.f12167c);
                    if ("layout".equals(resourceTypeName)) {
                        this.f12168d = true;
                    }
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        public void a(b bVar) {
            this.f12166b.add(bVar);
        }

        public int findMatch(float f10, float f11) {
            for (int i10 = 0; i10 < this.f12166b.size(); i10++) {
                if (((b) this.f12166b.get(i10)).a(f10, f11)) {
                    return i10;
                }
            }
            return -1;
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f12169a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f12170b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f12171c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f12172d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f12173e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f12174f;

        public b(Context context, XmlPullParser xmlPullParser) {
            this.f12169a = Float.NaN;
            this.f12170b = Float.NaN;
            this.f12171c = Float.NaN;
            this.f12172d = Float.NaN;
            this.f12173e = -1;
            this.f12174f = false;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), R$styleable.Variant);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == R$styleable.Variant_constraints) {
                    this.f12173e = typedArrayObtainStyledAttributes.getResourceId(index, this.f12173e);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f12173e);
                    context.getResources().getResourceName(this.f12173e);
                    if ("layout".equals(resourceTypeName)) {
                        this.f12174f = true;
                    }
                } else if (index == R$styleable.Variant_region_heightLessThan) {
                    this.f12172d = typedArrayObtainStyledAttributes.getDimension(index, this.f12172d);
                } else if (index == R$styleable.Variant_region_heightMoreThan) {
                    this.f12170b = typedArrayObtainStyledAttributes.getDimension(index, this.f12170b);
                } else if (index == R$styleable.Variant_region_widthLessThan) {
                    this.f12171c = typedArrayObtainStyledAttributes.getDimension(index, this.f12171c);
                } else if (index == R$styleable.Variant_region_widthMoreThan) {
                    this.f12169a = typedArrayObtainStyledAttributes.getDimension(index, this.f12169a);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        public boolean a(float f10, float f11) {
            if (!Float.isNaN(this.f12169a) && f10 < this.f12169a) {
                return false;
            }
            if (!Float.isNaN(this.f12170b) && f11 < this.f12170b) {
                return false;
            }
            if (Float.isNaN(this.f12171c) || f10 <= this.f12171c) {
                return Float.isNaN(this.f12172d) || f11 <= this.f12172d;
            }
            return false;
        }
    }

    public e(Context context, XmlPullParser xmlPullParser) {
        a(context, xmlPullParser);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:40:0x007d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(android.content.Context r9, org.xmlpull.v1.XmlPullParser r10) {
        /*
            r8 = this;
            android.util.AttributeSet r0 = android.util.Xml.asAttributeSet(r10)
            int[] r1 = androidx.constraintlayout.widget.R$styleable.StateSet
            android.content.res.TypedArray r0 = r9.obtainStyledAttributes(r0, r1)
            int r1 = r0.getIndexCount()
            r2 = 0
            r3 = r2
        L10:
            if (r3 >= r1) goto L25
            int r4 = r0.getIndex(r3)
            int r5 = androidx.constraintlayout.widget.R$styleable.StateSet_defaultState
            if (r4 != r5) goto L22
            int r5 = r8.f12159a
            int r4 = r0.getResourceId(r4, r5)
            r8.f12159a = r4
        L22:
            int r3 = r3 + 1
            goto L10
        L25:
            r0.recycle()
            int r0 = r10.getEventType()     // Catch: java.io.IOException -> L48 org.xmlpull.v1.XmlPullParserException -> L4a
            r1 = 0
        L2d:
            r3 = 1
            if (r0 == r3) goto Laa
            if (r0 == 0) goto L9b
            java.lang.String r4 = "StateSet"
            r5 = 3
            r6 = 2
            if (r0 == r6) goto L4c
            if (r0 == r5) goto L3c
            goto L9e
        L3c:
            java.lang.String r0 = r10.getName()     // Catch: java.io.IOException -> L48 org.xmlpull.v1.XmlPullParserException -> L4a
            boolean r0 = r4.equals(r0)     // Catch: java.io.IOException -> L48 org.xmlpull.v1.XmlPullParserException -> L4a
            if (r0 == 0) goto L9e
            goto Laa
        L48:
            r9 = move-exception
            goto La3
        L4a:
            r9 = move-exception
            goto La7
        L4c:
            java.lang.String r0 = r10.getName()     // Catch: java.io.IOException -> L48 org.xmlpull.v1.XmlPullParserException -> L4a
            int r7 = r0.hashCode()     // Catch: java.io.IOException -> L48 org.xmlpull.v1.XmlPullParserException -> L4a
            switch(r7) {
                case 80204913: goto L73;
                case 1301459538: goto L69;
                case 1382829617: goto L62;
                case 1901439077: goto L58;
                default: goto L57;
            }     // Catch: java.io.IOException -> L48 org.xmlpull.v1.XmlPullParserException -> L4a
        L57:
            goto L7d
        L58:
            java.lang.String r3 = "Variant"
            boolean r0 = r0.equals(r3)     // Catch: java.io.IOException -> L48 org.xmlpull.v1.XmlPullParserException -> L4a
            if (r0 == 0) goto L7d
            r3 = r5
            goto L7e
        L62:
            boolean r0 = r0.equals(r4)     // Catch: java.io.IOException -> L48 org.xmlpull.v1.XmlPullParserException -> L4a
            if (r0 == 0) goto L7d
            goto L7e
        L69:
            java.lang.String r3 = "LayoutDescription"
            boolean r0 = r0.equals(r3)     // Catch: java.io.IOException -> L48 org.xmlpull.v1.XmlPullParserException -> L4a
            if (r0 == 0) goto L7d
            r3 = r2
            goto L7e
        L73:
            java.lang.String r3 = "State"
            boolean r0 = r0.equals(r3)     // Catch: java.io.IOException -> L48 org.xmlpull.v1.XmlPullParserException -> L4a
            if (r0 == 0) goto L7d
            r3 = r6
            goto L7e
        L7d:
            r3 = -1
        L7e:
            if (r3 == r6) goto L8e
            if (r3 == r5) goto L83
            goto L9e
        L83:
            androidx.constraintlayout.widget.e$b r0 = new androidx.constraintlayout.widget.e$b     // Catch: java.io.IOException -> L48 org.xmlpull.v1.XmlPullParserException -> L4a
            r0.<init>(r9, r10)     // Catch: java.io.IOException -> L48 org.xmlpull.v1.XmlPullParserException -> L4a
            if (r1 == 0) goto L9e
            r1.a(r0)     // Catch: java.io.IOException -> L48 org.xmlpull.v1.XmlPullParserException -> L4a
            goto L9e
        L8e:
            androidx.constraintlayout.widget.e$a r1 = new androidx.constraintlayout.widget.e$a     // Catch: java.io.IOException -> L48 org.xmlpull.v1.XmlPullParserException -> L4a
            r1.<init>(r9, r10)     // Catch: java.io.IOException -> L48 org.xmlpull.v1.XmlPullParserException -> L4a
            android.util.SparseArray r0 = r8.f12162d     // Catch: java.io.IOException -> L48 org.xmlpull.v1.XmlPullParserException -> L4a
            int r3 = r1.f12165a     // Catch: java.io.IOException -> L48 org.xmlpull.v1.XmlPullParserException -> L4a
            r0.put(r3, r1)     // Catch: java.io.IOException -> L48 org.xmlpull.v1.XmlPullParserException -> L4a
            goto L9e
        L9b:
            r10.getName()     // Catch: java.io.IOException -> L48 org.xmlpull.v1.XmlPullParserException -> L4a
        L9e:
            int r0 = r10.next()     // Catch: java.io.IOException -> L48 org.xmlpull.v1.XmlPullParserException -> L4a
            goto L2d
        La3:
            r9.printStackTrace()
            goto Laa
        La7:
            r9.printStackTrace()
        Laa:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.e.a(android.content.Context, org.xmlpull.v1.XmlPullParser):void");
    }

    public int convertToConstraintSet(int i10, int i11, float f10, float f11) {
        a aVar = (a) this.f12162d.get(i11);
        if (aVar == null) {
            return i11;
        }
        if (f10 != -1.0f && f11 != -1.0f) {
            b bVar = null;
            for (b bVar2 : aVar.f12166b) {
                if (bVar2.a(f10, f11)) {
                    if (i10 != bVar2.f12173e) {
                        bVar = bVar2;
                    }
                }
            }
            return bVar != null ? bVar.f12173e : aVar.f12167c;
        }
        if (aVar.f12167c != i10) {
            Iterator it = aVar.f12166b.iterator();
            while (it.hasNext()) {
                if (i10 == ((b) it.next()).f12173e) {
                }
            }
            return aVar.f12167c;
        }
        return i10;
    }

    public boolean needsToChange(int i10, float f10, float f11) {
        int i11 = this.f12160b;
        if (i11 != i10) {
            return true;
        }
        a aVar = (a) (i10 == -1 ? this.f12162d.valueAt(0) : this.f12162d.get(i11));
        int i12 = this.f12161c;
        return (i12 == -1 || !((b) aVar.f12166b.get(i12)).a(f10, f11)) && this.f12161c != aVar.findMatch(f10, f11);
    }

    public void setOnConstraintsChanged(c cVar) {
        this.f12164f = cVar;
    }

    public int stateGetConstraintID(int i10, int i11, int i12) {
        return updateConstraints(-1, i10, i11, i12);
    }

    public int updateConstraints(int i10, int i11, float f10, float f11) {
        int iFindMatch;
        if (i10 == i11) {
            a aVar = i11 == -1 ? (a) this.f12162d.valueAt(0) : (a) this.f12162d.get(this.f12160b);
            if (aVar == null) {
                return -1;
            }
            return ((this.f12161c == -1 || !((b) aVar.f12166b.get(i10)).a(f10, f11)) && i10 != (iFindMatch = aVar.findMatch(f10, f11))) ? iFindMatch == -1 ? aVar.f12167c : ((b) aVar.f12166b.get(iFindMatch)).f12173e : i10;
        }
        a aVar2 = (a) this.f12162d.get(i11);
        if (aVar2 == null) {
            return -1;
        }
        int iFindMatch2 = aVar2.findMatch(f10, f11);
        return iFindMatch2 == -1 ? aVar2.f12167c : ((b) aVar2.f12166b.get(iFindMatch2)).f12173e;
    }
}
