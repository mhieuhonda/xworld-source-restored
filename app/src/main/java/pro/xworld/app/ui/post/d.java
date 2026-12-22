package pro.xworld.app.ui.post;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.bumptech.glide.Glide;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import net.mikaelzero.mojito.Mojito;
import net.mikaelzero.mojito.MojitoBuilder;
import pro.xworld.app.net.bean.PostMedia;

/* JADX INFO: loaded from: classes8.dex */
public class d extends androidx.viewpager.widget.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f40157a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f40158b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f40159c;

    public d(List<PostMedia> list) {
        ArrayList arrayList = new ArrayList();
        this.f40159c = arrayList;
        this.f40158b = list;
        arrayList.clear();
        for (int i10 = 0; i10 < list.size(); i10++) {
            this.f40157a.add(null);
            this.f40159c.add(list.get(i10).getCover());
        }
    }

    public static /* synthetic */ void a(final d dVar, ViewGroup viewGroup, final int i10, View view) {
        dVar.getClass();
        Mojito.Companion.start(viewGroup.getContext(), new Function1() { // from class: pro.xworld.app.ui.post.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return d.b(this.f40153a, i10, (MojitoBuilder) obj);
            }
        });
    }

    public static /* synthetic */ Unit b(d dVar, int i10, MojitoBuilder mojitoBuilder) {
        mojitoBuilder.urls(dVar.f40159c).position(i10).setIndicator(new pro.xworld.app.views.v());
        return null;
    }

    @Override // androidx.viewpager.widget.a
    public void destroyItem(ViewGroup viewGroup, int i10, Object obj) {
        viewGroup.removeView((View) this.f40157a.get(i10));
    }

    @Override // androidx.viewpager.widget.a
    public int getCount() {
        return this.f40157a.size();
    }

    @Override // androidx.viewpager.widget.a
    public Object instantiateItem(final ViewGroup viewGroup, final int i10) {
        ImageView imageView = (ImageView) this.f40157a.get(i10);
        if (imageView == null) {
            imageView = new ImageView(viewGroup.getContext());
            this.f40157a.set(i10, imageView);
            imageView.setOnClickListener(new View.OnClickListener() { // from class: pro.xworld.app.ui.post.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    d.a(this.f40149a, viewGroup, i10, view);
                }
            });
        }
        Glide.with(viewGroup.getContext()).asBitmap().load(((PostMedia) this.f40158b.get(i10)).getCover()).into(imageView);
        viewGroup.addView(imageView);
        return imageView;
    }

    @Override // androidx.viewpager.widget.a
    public boolean isViewFromObject(View view, Object obj) {
        return view == obj;
    }
}
