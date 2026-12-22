package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.Log;
import android.util.SparseArray;
import android.util.Xml;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: loaded from: classes3.dex */
public class a {
    public static final String TAG = "ConstraintLayoutStates";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f12087a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public androidx.constraintlayout.widget.b f12088b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f12089c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f12090d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public SparseArray f12091e = new SparseArray();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public SparseArray f12092f = new SparseArray();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public c f12093g = null;

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.a$a, reason: collision with other inner class name */
    public static class C0167a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f12094a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public ArrayList f12095b = new ArrayList();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f12096c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public androidx.constraintlayout.widget.b f12097d;

        public C0167a(Context context, XmlPullParser xmlPullParser) {
            this.f12096c = -1;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), R$styleable.State);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == R$styleable.State_android_id) {
                    this.f12094a = typedArrayObtainStyledAttributes.getResourceId(index, this.f12094a);
                } else if (index == R$styleable.State_constraints) {
                    this.f12096c = typedArrayObtainStyledAttributes.getResourceId(index, this.f12096c);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f12096c);
                    context.getResources().getResourceName(this.f12096c);
                    if ("layout".equals(resourceTypeName)) {
                        androidx.constraintlayout.widget.b bVar = new androidx.constraintlayout.widget.b();
                        this.f12097d = bVar;
                        bVar.clone(context, this.f12096c);
                    }
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        public void a(b bVar) {
            this.f12095b.add(bVar);
        }

        public int findMatch(float f10, float f11) {
            for (int i10 = 0; i10 < this.f12095b.size(); i10++) {
                if (((b) this.f12095b.get(i10)).a(f10, f11)) {
                    return i10;
                }
            }
            return -1;
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f12098a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f12099b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f12100c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f12101d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f12102e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public androidx.constraintlayout.widget.b f12103f;

        public b(Context context, XmlPullParser xmlPullParser) {
            this.f12098a = Float.NaN;
            this.f12099b = Float.NaN;
            this.f12100c = Float.NaN;
            this.f12101d = Float.NaN;
            this.f12102e = -1;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), R$styleable.Variant);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == R$styleable.Variant_constraints) {
                    this.f12102e = typedArrayObtainStyledAttributes.getResourceId(index, this.f12102e);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f12102e);
                    context.getResources().getResourceName(this.f12102e);
                    if ("layout".equals(resourceTypeName)) {
                        androidx.constraintlayout.widget.b bVar = new androidx.constraintlayout.widget.b();
                        this.f12103f = bVar;
                        bVar.clone(context, this.f12102e);
                    }
                } else if (index == R$styleable.Variant_region_heightLessThan) {
                    this.f12101d = typedArrayObtainStyledAttributes.getDimension(index, this.f12101d);
                } else if (index == R$styleable.Variant_region_heightMoreThan) {
                    this.f12099b = typedArrayObtainStyledAttributes.getDimension(index, this.f12099b);
                } else if (index == R$styleable.Variant_region_widthLessThan) {
                    this.f12100c = typedArrayObtainStyledAttributes.getDimension(index, this.f12100c);
                } else if (index == R$styleable.Variant_region_widthMoreThan) {
                    this.f12098a = typedArrayObtainStyledAttributes.getDimension(index, this.f12098a);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        public boolean a(float f10, float f11) {
            if (!Float.isNaN(this.f12098a) && f10 < this.f12098a) {
                return false;
            }
            if (!Float.isNaN(this.f12099b) && f11 < this.f12099b) {
                return false;
            }
            if (Float.isNaN(this.f12100c) || f10 <= this.f12100c) {
                return Float.isNaN(this.f12101d) || f11 <= this.f12101d;
            }
            return false;
        }
    }

    public a(Context context, ConstraintLayout constraintLayout, int i10) {
        this.f12087a = constraintLayout;
        a(context, i10);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(android.content.Context r8, int r9) {
        /*
            r7 = this;
            android.content.res.Resources r0 = r8.getResources()
            android.content.res.XmlResourceParser r9 = r0.getXml(r9)
            int r0 = r9.getEventType()     // Catch: java.io.IOException -> L2f org.xmlpull.v1.XmlPullParserException -> L31
            r1 = 0
        Ld:
            r2 = 1
            if (r0 == r2) goto L8d
            if (r0 == 0) goto L7e
            r3 = 2
            if (r0 == r3) goto L17
            goto L81
        L17:
            java.lang.String r0 = r9.getName()     // Catch: java.io.IOException -> L2f org.xmlpull.v1.XmlPullParserException -> L31
            int r4 = r0.hashCode()     // Catch: java.io.IOException -> L2f org.xmlpull.v1.XmlPullParserException -> L31
            r5 = 4
            r6 = 3
            switch(r4) {
                case -1349929691: goto L50;
                case 80204913: goto L46;
                case 1382829617: goto L3d;
                case 1657696882: goto L33;
                case 1901439077: goto L25;
                default: goto L24;
            }     // Catch: java.io.IOException -> L2f org.xmlpull.v1.XmlPullParserException -> L31
        L24:
            goto L5a
        L25:
            java.lang.String r2 = "Variant"
            boolean r0 = r0.equals(r2)     // Catch: java.io.IOException -> L2f org.xmlpull.v1.XmlPullParserException -> L31
            if (r0 == 0) goto L5a
            r2 = r6
            goto L5b
        L2f:
            r8 = move-exception
            goto L86
        L31:
            r8 = move-exception
            goto L8a
        L33:
            java.lang.String r2 = "layoutDescription"
            boolean r0 = r0.equals(r2)     // Catch: java.io.IOException -> L2f org.xmlpull.v1.XmlPullParserException -> L31
            if (r0 == 0) goto L5a
            r2 = 0
            goto L5b
        L3d:
            java.lang.String r4 = "StateSet"
            boolean r0 = r0.equals(r4)     // Catch: java.io.IOException -> L2f org.xmlpull.v1.XmlPullParserException -> L31
            if (r0 == 0) goto L5a
            goto L5b
        L46:
            java.lang.String r2 = "State"
            boolean r0 = r0.equals(r2)     // Catch: java.io.IOException -> L2f org.xmlpull.v1.XmlPullParserException -> L31
            if (r0 == 0) goto L5a
            r2 = r3
            goto L5b
        L50:
            java.lang.String r2 = "ConstraintSet"
            boolean r0 = r0.equals(r2)     // Catch: java.io.IOException -> L2f org.xmlpull.v1.XmlPullParserException -> L31
            if (r0 == 0) goto L5a
            r2 = r5
            goto L5b
        L5a:
            r2 = -1
        L5b:
            if (r2 == r3) goto L71
            if (r2 == r6) goto L66
            if (r2 == r5) goto L62
            goto L81
        L62:
            r7.b(r8, r9)     // Catch: java.io.IOException -> L2f org.xmlpull.v1.XmlPullParserException -> L31
            goto L81
        L66:
            androidx.constraintlayout.widget.a$b r0 = new androidx.constraintlayout.widget.a$b     // Catch: java.io.IOException -> L2f org.xmlpull.v1.XmlPullParserException -> L31
            r0.<init>(r8, r9)     // Catch: java.io.IOException -> L2f org.xmlpull.v1.XmlPullParserException -> L31
            if (r1 == 0) goto L81
            r1.a(r0)     // Catch: java.io.IOException -> L2f org.xmlpull.v1.XmlPullParserException -> L31
            goto L81
        L71:
            androidx.constraintlayout.widget.a$a r1 = new androidx.constraintlayout.widget.a$a     // Catch: java.io.IOException -> L2f org.xmlpull.v1.XmlPullParserException -> L31
            r1.<init>(r8, r9)     // Catch: java.io.IOException -> L2f org.xmlpull.v1.XmlPullParserException -> L31
            android.util.SparseArray r0 = r7.f12091e     // Catch: java.io.IOException -> L2f org.xmlpull.v1.XmlPullParserException -> L31
            int r2 = r1.f12094a     // Catch: java.io.IOException -> L2f org.xmlpull.v1.XmlPullParserException -> L31
            r0.put(r2, r1)     // Catch: java.io.IOException -> L2f org.xmlpull.v1.XmlPullParserException -> L31
            goto L81
        L7e:
            r9.getName()     // Catch: java.io.IOException -> L2f org.xmlpull.v1.XmlPullParserException -> L31
        L81:
            int r0 = r9.next()     // Catch: java.io.IOException -> L2f org.xmlpull.v1.XmlPullParserException -> L31
            goto Ld
        L86:
            r8.printStackTrace()
            goto L8d
        L8a:
            r8.printStackTrace()
        L8d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.a.a(android.content.Context, int):void");
    }

    public final void b(Context context, XmlPullParser xmlPullParser) {
        androidx.constraintlayout.widget.b bVar = new androidx.constraintlayout.widget.b();
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i10 = 0; i10 < attributeCount; i10++) {
            String attributeName = xmlPullParser.getAttributeName(i10);
            String attributeValue = xmlPullParser.getAttributeValue(i10);
            if (attributeName != null && attributeValue != null && "id".equals(attributeName)) {
                int identifier = attributeValue.contains("/") ? context.getResources().getIdentifier(attributeValue.substring(attributeValue.indexOf(47) + 1), "id", context.getPackageName()) : -1;
                if (identifier == -1) {
                    if (attributeValue.length() > 1) {
                        identifier = Integer.parseInt(attributeValue.substring(1));
                    } else {
                        Log.e("ConstraintLayoutStates", "error in parsing id");
                    }
                }
                bVar.load(context, xmlPullParser);
                this.f12092f.put(identifier, bVar);
                return;
            }
        }
    }

    public boolean needsToChange(int i10, float f10, float f11) {
        int i11 = this.f12089c;
        if (i11 != i10) {
            return true;
        }
        C0167a c0167a = (C0167a) (i10 == -1 ? this.f12091e.valueAt(0) : this.f12091e.get(i11));
        int i12 = this.f12090d;
        return (i12 == -1 || !((b) c0167a.f12095b.get(i12)).a(f10, f11)) && this.f12090d != c0167a.findMatch(f10, f11);
    }

    public void setOnConstraintsChanged(c cVar) {
        this.f12093g = cVar;
    }

    public void updateConstraints(int i10, float f10, float f11) {
        int iFindMatch;
        int i11 = this.f12089c;
        if (i11 != i10) {
            this.f12089c = i10;
            C0167a c0167a = (C0167a) this.f12091e.get(i10);
            int iFindMatch2 = c0167a.findMatch(f10, f11);
            androidx.constraintlayout.widget.b bVar = iFindMatch2 == -1 ? c0167a.f12097d : ((b) c0167a.f12095b.get(iFindMatch2)).f12103f;
            int i12 = iFindMatch2 == -1 ? c0167a.f12096c : ((b) c0167a.f12095b.get(iFindMatch2)).f12102e;
            if (bVar == null) {
                return;
            }
            this.f12090d = iFindMatch2;
            c cVar = this.f12093g;
            if (cVar != null) {
                cVar.preLayoutChange(i10, i12);
            }
            bVar.applyTo(this.f12087a);
            c cVar2 = this.f12093g;
            if (cVar2 != null) {
                cVar2.postLayoutChange(i10, i12);
                return;
            }
            return;
        }
        C0167a c0167a2 = i10 == -1 ? (C0167a) this.f12091e.valueAt(0) : (C0167a) this.f12091e.get(i11);
        int i13 = this.f12090d;
        if ((i13 == -1 || !((b) c0167a2.f12095b.get(i13)).a(f10, f11)) && this.f12090d != (iFindMatch = c0167a2.findMatch(f10, f11))) {
            androidx.constraintlayout.widget.b bVar2 = iFindMatch == -1 ? this.f12088b : ((b) c0167a2.f12095b.get(iFindMatch)).f12103f;
            int i14 = iFindMatch == -1 ? c0167a2.f12096c : ((b) c0167a2.f12095b.get(iFindMatch)).f12102e;
            if (bVar2 == null) {
                return;
            }
            this.f12090d = iFindMatch;
            c cVar3 = this.f12093g;
            if (cVar3 != null) {
                cVar3.preLayoutChange(-1, i14);
            }
            bVar2.applyTo(this.f12087a);
            c cVar4 = this.f12093g;
            if (cVar4 != null) {
                cVar4.postLayoutChange(-1, i14);
            }
        }
    }
}
