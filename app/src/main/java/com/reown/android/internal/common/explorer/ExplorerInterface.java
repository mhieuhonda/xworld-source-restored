package com.reown.android.internal.common.explorer;

import com.reown.android.internal.common.explorer.data.model.Project;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.e;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J<\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H¦@¢\u0006\u0004\b\u000b\u0010\f¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/reown/android/internal/common/explorer/ExplorerInterface;", "", "", "page", "entries", "", "isVerified", "isFeatured", "Lkotlin/Result;", "", "Lcom/reown/android/internal/common/explorer/data/model/Project;", "getProjects-yxL6bBk", "(IIZZLkotlin/coroutines/e;)Ljava/lang/Object;", "getProjects", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface ExplorerInterface {
    /* JADX INFO: renamed from: getProjects-yxL6bBk, reason: not valid java name */
    Object mo4237getProjectsyxL6bBk(int i10, int i11, boolean z10, boolean z11, @NotNull e<? super Result<? extends List<Project>>> eVar);
}
