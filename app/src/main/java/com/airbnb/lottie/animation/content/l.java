package com.airbnb.lottie.animation.content;

import android.graphics.Path;
import com.airbnb.lottie.model.content.MergePaths;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes3.dex */
public class l implements m, j {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f17059d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final MergePaths f17061f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Path f17056a = new Path();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Path f17057b = new Path();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Path f17058c = new Path();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f17060e = new ArrayList();

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f17062a;

        static {
            int[] iArr = new int[MergePaths.MergePathsMode.values().length];
            f17062a = iArr;
            try {
                iArr[MergePaths.MergePathsMode.MERGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f17062a[MergePaths.MergePathsMode.ADD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f17062a[MergePaths.MergePathsMode.SUBTRACT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f17062a[MergePaths.MergePathsMode.INTERSECT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f17062a[MergePaths.MergePathsMode.EXCLUDE_INTERSECTIONS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public l(MergePaths mergePaths) {
        this.f17059d = mergePaths.getName();
        this.f17061f = mergePaths;
    }

    public final void a() {
        for (int i10 = 0; i10 < this.f17060e.size(); i10++) {
            this.f17058c.addPath(((m) this.f17060e.get(i10)).getPath());
        }
    }

    @Override // com.airbnb.lottie.animation.content.j
    public void absorbContent(ListIterator<c> listIterator) {
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        while (listIterator.hasPrevious()) {
            c cVarPrevious = listIterator.previous();
            if (cVarPrevious instanceof m) {
                this.f17060e.add((m) cVarPrevious);
                listIterator.remove();
            }
        }
    }

    public final void b(Path.Op op) {
        this.f17057b.reset();
        this.f17056a.reset();
        for (int size = this.f17060e.size() - 1; size >= 1; size--) {
            m mVar = (m) this.f17060e.get(size);
            if (mVar instanceof d) {
                d dVar = (d) mVar;
                List listC = dVar.c();
                for (int size2 = listC.size() - 1; size2 >= 0; size2--) {
                    Path path = ((m) listC.get(size2)).getPath();
                    path.transform(dVar.d());
                    this.f17057b.addPath(path);
                }
            } else {
                this.f17057b.addPath(mVar.getPath());
            }
        }
        m mVar2 = (m) this.f17060e.get(0);
        if (mVar2 instanceof d) {
            d dVar2 = (d) mVar2;
            List listC2 = dVar2.c();
            for (int i10 = 0; i10 < listC2.size(); i10++) {
                Path path2 = ((m) listC2.get(i10)).getPath();
                path2.transform(dVar2.d());
                this.f17056a.addPath(path2);
            }
        } else {
            this.f17056a.set(mVar2.getPath());
        }
        this.f17058c.op(this.f17056a, this.f17057b, op);
    }

    @Override // com.airbnb.lottie.animation.content.m, com.airbnb.lottie.animation.content.c, com.airbnb.lottie.animation.content.e
    public String getName() {
        return this.f17059d;
    }

    @Override // com.airbnb.lottie.animation.content.m
    public Path getPath() {
        this.f17058c.reset();
        if (this.f17061f.isHidden()) {
            return this.f17058c;
        }
        int i10 = a.f17062a[this.f17061f.getMode().ordinal()];
        if (i10 == 1) {
            a();
        } else if (i10 == 2) {
            b(Path.Op.UNION);
        } else if (i10 == 3) {
            b(Path.Op.REVERSE_DIFFERENCE);
        } else if (i10 == 4) {
            b(Path.Op.INTERSECT);
        } else if (i10 == 5) {
            b(Path.Op.XOR);
        }
        return this.f17058c;
    }

    @Override // com.airbnb.lottie.animation.content.m, com.airbnb.lottie.animation.content.c, com.airbnb.lottie.animation.content.e
    public void setContents(List<c> list, List<c> list2) {
        for (int i10 = 0; i10 < this.f17060e.size(); i10++) {
            ((m) this.f17060e.get(i10)).setContents(list, list2);
        }
    }
}
