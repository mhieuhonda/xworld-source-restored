package com.reown.android.internal.common.explorer;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.e;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.jetbrains.annotations.NotNull;
import pb.d;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@d(c = "com.reown.android.internal.common.explorer.ExplorerProtocol", f = "ExplorerProtocol.kt", i = {0, 0, 0, 0}, l = {19}, m = "getProjects-yxL6bBk", n = {"page", "entries", "isVerified", "isFeatured"}, s = {"I$0", "I$1", "Z$0", "Z$1"})
public final class ExplorerProtocol$getProjects$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    boolean Z$0;
    boolean Z$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ExplorerProtocol this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExplorerProtocol$getProjects$1(ExplorerProtocol explorerProtocol, e<? super ExplorerProtocol$getProjects$1> eVar) {
        super(eVar);
        this.this$0 = explorerProtocol;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objMo4237getProjectsyxL6bBk = this.this$0.mo4237getProjectsyxL6bBk(0, 0, false, false, this);
        return objMo4237getProjectsyxL6bBk == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objMo4237getProjectsyxL6bBk : Result.m4918boximpl(objMo4237getProjectsyxL6bBk);
    }
}
