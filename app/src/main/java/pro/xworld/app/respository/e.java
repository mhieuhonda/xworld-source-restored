package pro.xworld.app.respository;

import org.jetbrains.annotations.NotNull;
import pro.xworld.app.net.base.EmptyResult;
import pro.xworld.app.net.base.HttpResult;
import pro.xworld.app.net.base.RequestResult;
import pro.xworld.app.net.bean.PostDetail;
import pro.xworld.app.net.bean.ReplyPost;
import pro.xworld.app.net.bean.rich.RichContent;

/* JADX INFO: loaded from: classes7.dex */
public interface e {
    Object cancelLikePost(long j10, @NotNull kotlin.coroutines.e<? super RequestResult<? extends HttpResult<EmptyResult>>> eVar);

    Object deletePost(long j10, @NotNull kotlin.coroutines.e<? super RequestResult<? extends HttpResult<EmptyResult>>> eVar);

    Object getReplies(long j10, @NotNull String str, int i10, @NotNull kotlin.coroutines.e<? super RequestResult<? extends HttpResult<ReplyPost[]>>> eVar);

    Object likePost(long j10, @NotNull kotlin.coroutines.e<? super RequestResult<? extends HttpResult<EmptyResult>>> eVar);

    Object originPostDetail(long j10, @NotNull kotlin.coroutines.e<? super RequestResult<? extends HttpResult<PostDetail>>> eVar);

    Object postDetail(long j10, @NotNull String str, int i10, @NotNull kotlin.coroutines.e<? super RequestResult<? extends HttpResult<PostDetail>>> eVar);

    Object reply(long j10, @NotNull String str, @NotNull RichContent[] richContentArr, @NotNull kotlin.coroutines.e<? super RequestResult<? extends HttpResult<ReplyPost>>> eVar);
}
