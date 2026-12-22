package pro.xworld.app.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import androidx.annotation.NonNull;
import java.util.Locale;
import pro.xworld.app.net.bean.FeedsPost;
import pro.xworld.app.utils.stats.PostImpCollector;
import pro.xworld.app.utils.stats.RecommendFeedImp;
import pro.xworld.app.utils.stats.RemoteConfig;
import pro.xworld.app.utils.stats.RemoteConfigHelper;

/* JADX INFO: loaded from: classes8.dex */
public class PostImpView extends ImpView {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final String f43155j = "PostImpView";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f43156g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public FeedsPost f43157h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f43158i;
    protected String mPostUuid;

    public PostImpView(@NonNull Context context) {
        super(context);
        this.mPostUuid = "";
    }

    @Override // pro.xworld.app.widget.ImpView
    public void onViewImpEnd(float f10, long j10) {
        super.onViewImpEnd(f10, j10);
        if (this.f43157h == null) {
            return;
        }
        RemoteConfig.ArticleImpConfig articleImpConfig = RemoteConfigHelper.getArticleImpConfig();
        if (j10 < articleImpConfig.getMinImpDuration()) {
            Log.e(f43155j, String.format(Locale.ENGLISH, "imp duration: %d, less then minImpDuration: %d", Long.valueOf(j10), Long.valueOf(articleImpConfig.getMinImpDuration())));
            return;
        }
        if (f10 < articleImpConfig.getMinImpRate()) {
            Log.e(f43155j, String.format(Locale.ENGLISH, "imp rate: %.2f, less then minImpRate, %.2f", Float.valueOf(f10), Float.valueOf(articleImpConfig.getMinImpRate())));
            return;
        }
        if (this.f43157h.getPostSummary() != null) {
            this.f43157h.getPostSummary().getText();
        }
        this.f43157h.setImpression(true);
        RecommendFeedImp recommendFeedImp = new RecommendFeedImp(this.f43156g, this.mPostUuid, this.f43157h);
        recommendFeedImp.setFeedStyle(this.f43158i);
        recommendFeedImp.setDuration(j10);
        PostImpCollector.getInstance().addImpEvent(recommendFeedImp);
    }

    @Override // pro.xworld.app.widget.ImpView
    public void onViewImpStart() {
        super.onViewImpStart();
    }

    public void setFeedStyle(int i10) {
        this.f43158i = i10;
    }

    public void setPost(FeedsPost feedsPost) {
        this.f43157h = feedsPost;
    }

    public void setPostUuid(String str) {
        this.mPostUuid = str;
    }

    public void setSource(int i10) {
        this.f43156g = i10;
    }

    public PostImpView(@NonNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mPostUuid = "";
    }

    public PostImpView(@NonNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.mPostUuid = "";
    }
}
