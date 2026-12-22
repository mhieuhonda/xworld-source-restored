package pro.xworld.app.respository;

import org.jetbrains.annotations.NotNull;
import pro.xworld.app.net.base.EmptyResult;
import pro.xworld.app.net.base.HttpResult;
import pro.xworld.app.net.base.RequestResult;
import pro.xworld.app.net.bean.OrderInfo;
import pro.xworld.app.net.bean.PaySuccessInfo;
import pro.xworld.app.net.bean.UserInfo;

/* JADX INFO: loaded from: classes7.dex */
public interface d {
    Object bindStoreUser(@NotNull String str, @NotNull String str2, @NotNull kotlin.coroutines.e<? super RequestResult<? extends HttpResult<EmptyResult>>> eVar);

    Object checkPassword(@NotNull kotlin.coroutines.e<? super RequestResult<? extends HttpResult<Boolean>>> eVar);

    Object queryOrder(@NotNull String str, @NotNull String str2, @NotNull kotlin.coroutines.e<? super RequestResult<? extends HttpResult<OrderInfo>>> eVar);

    Object setPassword(@NotNull String str, @NotNull kotlin.coroutines.e<? super RequestResult<? extends HttpResult<EmptyResult>>> eVar);

    Object submitOrder(@NotNull String str, @NotNull String str2, @NotNull kotlin.coroutines.e<? super RequestResult<? extends HttpResult<PaySuccessInfo[]>>> eVar);

    Object submitOrder1(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull kotlin.coroutines.e<? super RequestResult<? extends HttpResult<PaySuccessInfo[]>>> eVar);

    Object submitPassword(@NotNull String str, @NotNull kotlin.coroutines.e<? super RequestResult<? extends HttpResult<String>>> eVar);

    Object userInfo(@NotNull kotlin.coroutines.e<? super RequestResult<? extends HttpResult<UserInfo>>> eVar);
}
