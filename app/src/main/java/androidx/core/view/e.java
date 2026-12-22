package androidx.core.view;

import android.content.ClipData;
import android.content.ClipDescription;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.util.Pair;
import android.view.ContentInfo;
import androidx.annotation.NonNull;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

/* JADX INFO: loaded from: classes3.dex */
public final class e {
    public static final int FLAG_CONVERT_TO_PLAIN_TEXT = 1;
    public static final int SOURCE_APP = 0;
    public static final int SOURCE_AUTOFILL = 4;
    public static final int SOURCE_CLIPBOARD = 1;
    public static final int SOURCE_DRAG_AND_DROP = 3;
    public static final int SOURCE_INPUT_METHOD = 2;
    public static final int SOURCE_PROCESS_TEXT = 5;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f12642a;

    public static final class a {
        @NonNull
        public static Pair<ContentInfo, ContentInfo> partition(@NonNull ContentInfo contentInfo, @NonNull final Predicate<ClipData.Item> predicate) {
            ClipData clip = contentInfo.getClip();
            if (clip.getItemCount() != 1) {
                Objects.requireNonNull(predicate);
                Pair pairC = e.c(clip, new androidx.core.util.p() { // from class: androidx.core.view.d
                    @Override // androidx.core.util.p
                    public /* synthetic */ androidx.core.util.p and(androidx.core.util.p pVar) {
                        return androidx.core.util.o.a(this, pVar);
                    }

                    @Override // androidx.core.util.p
                    public /* synthetic */ androidx.core.util.p negate() {
                        return androidx.core.util.o.b(this);
                    }

                    @Override // androidx.core.util.p
                    public /* synthetic */ androidx.core.util.p or(androidx.core.util.p pVar) {
                        return androidx.core.util.o.c(this, pVar);
                    }

                    @Override // androidx.core.util.p
                    public final boolean test(Object obj) {
                        return predicate.test((ClipData.Item) obj);
                    }
                });
                return pairC.first == null ? Pair.create(null, contentInfo) : pairC.second == null ? Pair.create(contentInfo, null) : Pair.create(new ContentInfo.Builder(contentInfo).setClip((ClipData) pairC.first).build(), new ContentInfo.Builder(contentInfo).setClip((ClipData) pairC.second).build());
            }
            boolean zTest = predicate.test(clip.getItemAt(0));
            ContentInfo contentInfo2 = zTest ? contentInfo : null;
            if (zTest) {
                contentInfo = null;
            }
            return Pair.create(contentInfo2, contentInfo);
        }
    }

    public interface d {
        @NonNull
        e build();

        void setClip(@NonNull ClipData clipData);

        void setExtras(Bundle bundle);

        void setFlags(int i10);

        void setLinkUri(Uri uri);

        void setSource(int i10);
    }

    public static final class f implements g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ContentInfo f12650a;

        public f(ContentInfo contentInfo) {
            this.f12650a = androidx.core.view.c.a(androidx.core.util.i.checkNotNull(contentInfo));
        }

        @Override // androidx.core.view.e.g
        @NonNull
        public ClipData getClip() {
            return this.f12650a.getClip();
        }

        @Override // androidx.core.view.e.g
        public Bundle getExtras() {
            return this.f12650a.getExtras();
        }

        @Override // androidx.core.view.e.g
        public int getFlags() {
            return this.f12650a.getFlags();
        }

        @Override // androidx.core.view.e.g
        public Uri getLinkUri() {
            return this.f12650a.getLinkUri();
        }

        @Override // androidx.core.view.e.g
        public int getSource() {
            return this.f12650a.getSource();
        }

        @Override // androidx.core.view.e.g
        @NonNull
        public ContentInfo getWrapped() {
            return this.f12650a;
        }

        @NonNull
        public String toString() {
            return "ContentInfoCompat{" + this.f12650a + "}";
        }
    }

    public interface g {
        @NonNull
        ClipData getClip();

        Bundle getExtras();

        int getFlags();

        Uri getLinkUri();

        int getSource();

        ContentInfo getWrapped();
    }

    public static final class h implements g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ClipData f12651a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f12652b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f12653c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Uri f12654d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Bundle f12655e;

        public h(C0184e c0184e) {
            this.f12651a = (ClipData) androidx.core.util.i.checkNotNull(c0184e.f12645a);
            this.f12652b = androidx.core.util.i.checkArgumentInRange(c0184e.f12646b, 0, 5, "source");
            this.f12653c = androidx.core.util.i.checkFlagsArgument(c0184e.f12647c, 1);
            this.f12654d = c0184e.f12648d;
            this.f12655e = c0184e.f12649e;
        }

        @Override // androidx.core.view.e.g
        @NonNull
        public ClipData getClip() {
            return this.f12651a;
        }

        @Override // androidx.core.view.e.g
        public Bundle getExtras() {
            return this.f12655e;
        }

        @Override // androidx.core.view.e.g
        public int getFlags() {
            return this.f12653c;
        }

        @Override // androidx.core.view.e.g
        public Uri getLinkUri() {
            return this.f12654d;
        }

        @Override // androidx.core.view.e.g
        public int getSource() {
            return this.f12652b;
        }

        @Override // androidx.core.view.e.g
        public ContentInfo getWrapped() {
            return null;
        }

        @NonNull
        public String toString() {
            String str;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("ContentInfoCompat{clip=");
            sb2.append(this.f12651a.getDescription());
            sb2.append(", source=");
            sb2.append(e.d(this.f12652b));
            sb2.append(", flags=");
            sb2.append(e.b(this.f12653c));
            if (this.f12654d == null) {
                str = "";
            } else {
                str = ", hasLinkUri(" + this.f12654d.toString().length() + ")";
            }
            sb2.append(str);
            sb2.append(this.f12655e != null ? ", hasExtras" : "");
            sb2.append("}");
            return sb2.toString();
        }
    }

    public e(g gVar) {
        this.f12642a = gVar;
    }

    public static ClipData a(ClipDescription clipDescription, List list) {
        ClipData clipData = new ClipData(new ClipDescription(clipDescription), (ClipData.Item) list.get(0));
        for (int i10 = 1; i10 < list.size(); i10++) {
            clipData.addItem((ClipData.Item) list.get(i10));
        }
        return clipData;
    }

    public static String b(int i10) {
        return (i10 & 1) != 0 ? "FLAG_CONVERT_TO_PLAIN_TEXT" : String.valueOf(i10);
    }

    public static Pair c(ClipData clipData, androidx.core.util.p pVar) {
        ArrayList arrayList = null;
        ArrayList arrayList2 = null;
        for (int i10 = 0; i10 < clipData.getItemCount(); i10++) {
            ClipData.Item itemAt = clipData.getItemAt(i10);
            if (pVar.test(itemAt)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(itemAt);
            } else {
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                }
                arrayList2.add(itemAt);
            }
        }
        return arrayList == null ? Pair.create(null, clipData) : arrayList2 == null ? Pair.create(clipData, null) : Pair.create(a(clipData.getDescription(), arrayList), a(clipData.getDescription(), arrayList2));
    }

    public static String d(int i10) {
        return i10 != 0 ? i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 != 4 ? i10 != 5 ? String.valueOf(i10) : "SOURCE_PROCESS_TEXT" : "SOURCE_AUTOFILL" : "SOURCE_DRAG_AND_DROP" : "SOURCE_INPUT_METHOD" : "SOURCE_CLIPBOARD" : "SOURCE_APP";
    }

    @NonNull
    public static e toContentInfoCompat(@NonNull ContentInfo contentInfo) {
        return new e(new f(contentInfo));
    }

    @NonNull
    public ClipData getClip() {
        return this.f12642a.getClip();
    }

    public Bundle getExtras() {
        return this.f12642a.getExtras();
    }

    public int getFlags() {
        return this.f12642a.getFlags();
    }

    public Uri getLinkUri() {
        return this.f12642a.getLinkUri();
    }

    public int getSource() {
        return this.f12642a.getSource();
    }

    @NonNull
    public Pair<e, e> partition(@NonNull androidx.core.util.p pVar) {
        ClipData clip = this.f12642a.getClip();
        if (clip.getItemCount() == 1) {
            boolean zTest = pVar.test(clip.getItemAt(0));
            return Pair.create(zTest ? this : null, zTest ? null : this);
        }
        Pair pairC = c(clip, pVar);
        return pairC.first == null ? Pair.create(null, this) : pairC.second == null ? Pair.create(this, null) : Pair.create(new b(this).setClip((ClipData) pairC.first).build(), new b(this).setClip((ClipData) pairC.second).build());
    }

    @NonNull
    public ContentInfo toContentInfo() {
        ContentInfo wrapped = this.f12642a.getWrapped();
        Objects.requireNonNull(wrapped);
        return androidx.core.view.c.a(wrapped);
    }

    @NonNull
    public String toString() {
        return this.f12642a.toString();
    }

    public static final class c implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ContentInfo.Builder f12644a;

        public c(ClipData clipData, int i10) {
            this.f12644a = l.a(clipData, i10);
        }

        @Override // androidx.core.view.e.d
        @NonNull
        public e build() {
            return new e(new f(this.f12644a.build()));
        }

        @Override // androidx.core.view.e.d
        public void setClip(@NonNull ClipData clipData) {
            this.f12644a.setClip(clipData);
        }

        @Override // androidx.core.view.e.d
        public void setExtras(Bundle bundle) {
            this.f12644a.setExtras(bundle);
        }

        @Override // androidx.core.view.e.d
        public void setFlags(int i10) {
            this.f12644a.setFlags(i10);
        }

        @Override // androidx.core.view.e.d
        public void setLinkUri(Uri uri) {
            this.f12644a.setLinkUri(uri);
        }

        @Override // androidx.core.view.e.d
        public void setSource(int i10) {
            this.f12644a.setSource(i10);
        }

        public c(e eVar) {
            n.a();
            this.f12644a = m.a(eVar.toContentInfo());
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.e$e, reason: collision with other inner class name */
    public static final class C0184e implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public ClipData f12645a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f12646b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f12647c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Uri f12648d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Bundle f12649e;

        public C0184e(ClipData clipData, int i10) {
            this.f12645a = clipData;
            this.f12646b = i10;
        }

        @Override // androidx.core.view.e.d
        @NonNull
        public e build() {
            return new e(new h(this));
        }

        @Override // androidx.core.view.e.d
        public void setClip(@NonNull ClipData clipData) {
            this.f12645a = clipData;
        }

        @Override // androidx.core.view.e.d
        public void setExtras(Bundle bundle) {
            this.f12649e = bundle;
        }

        @Override // androidx.core.view.e.d
        public void setFlags(int i10) {
            this.f12647c = i10;
        }

        @Override // androidx.core.view.e.d
        public void setLinkUri(Uri uri) {
            this.f12648d = uri;
        }

        @Override // androidx.core.view.e.d
        public void setSource(int i10) {
            this.f12646b = i10;
        }

        public C0184e(e eVar) {
            this.f12645a = eVar.getClip();
            this.f12646b = eVar.getSource();
            this.f12647c = eVar.getFlags();
            this.f12648d = eVar.getLinkUri();
            this.f12649e = eVar.getExtras();
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final d f12643a;

        public b(@NonNull e eVar) {
            if (Build.VERSION.SDK_INT >= 31) {
                this.f12643a = new c(eVar);
            } else {
                this.f12643a = new C0184e(eVar);
            }
        }

        @NonNull
        public e build() {
            return this.f12643a.build();
        }

        @NonNull
        public b setClip(@NonNull ClipData clipData) {
            this.f12643a.setClip(clipData);
            return this;
        }

        @NonNull
        public b setExtras(Bundle bundle) {
            this.f12643a.setExtras(bundle);
            return this;
        }

        @NonNull
        public b setFlags(int i10) {
            this.f12643a.setFlags(i10);
            return this;
        }

        @NonNull
        public b setLinkUri(Uri uri) {
            this.f12643a.setLinkUri(uri);
            return this;
        }

        @NonNull
        public b setSource(int i10) {
            this.f12643a.setSource(i10);
            return this;
        }

        public b(@NonNull ClipData clipData, int i10) {
            if (Build.VERSION.SDK_INT >= 31) {
                this.f12643a = new c(clipData, i10);
            } else {
                this.f12643a = new C0184e(clipData, i10);
            }
        }
    }

    @NonNull
    public static Pair<ContentInfo, ContentInfo> partition(@NonNull ContentInfo contentInfo, @NonNull Predicate<ClipData.Item> predicate) {
        return a.partition(contentInfo, predicate);
    }
}
