package pro.xworld.app.net.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.animation.f;
import androidx.core.view.accessibility.b;
import com.google.api.client.googleapis.media.MediaHttpDownloader;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.annotations.SerializedName;
import com.reown.android.push.notifications.PushMessagingService;
import com.tapjoy.TJAdUnitConstants;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.e0;
import kotlin.text.x;
import net.zetetic.database.sqlcipher.SQLiteDatabase;
import org.jetbrains.annotations.NotNull;
import pro.xworld.app.ui.tokendetail.TokenDetailActivity;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b9\n\u0002\u0010\u0002\n\u0002\b(\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0086\b\u0018\u0000 \u009a\u00012\u00020\u0001:\u0002\u009a\u0001B\u008d\u0003\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0017\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u001b\u0012\u0010\b\u0002\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u0012\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u001b\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010 \u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010!\u001a\u00020\u0017\u0012\b\b\u0002\u0010\"\u001a\u00020\u0017\u0012\b\b\u0002\u0010#\u001a\u00020\u0017\u0012\b\u0010$\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010%\u001a\u0004\u0018\u00010&\u0012\b\u0010'\u001a\u0004\u0018\u00010&\u0012\b\b\u0002\u0010(\u001a\u00020\u0017\u0012\b\b\u0002\u0010)\u001a\u00020\u001b\u0012\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010+\u001a\u00020\u001b\u0012\b\b\u0002\u0010,\u001a\u00020\u0017\u0012\b\u0010-\u001a\u0004\u0018\u00010.¢\u0006\u0004\b/\u00100B\u0013\b\u0016\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b/\u00101B'\b\u0016\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010,\u001a\u00020\u0017¢\u0006\u0004\b/\u00102B\u0011\b\u0016\u0012\u0006\u00103\u001a\u000204¢\u0006\u0004\b/\u00105J\u0006\u0010i\u001a\u00020\u000bJ\u0006\u0010j\u001a\u00020\u000bJ\u0006\u0010k\u001a\u00020\u000bJ\u0006\u0010l\u001a\u00020\u001bJ\u0018\u0010m\u001a\u00020n2\u0006\u00103\u001a\u0002042\u0006\u0010o\u001a\u00020\u0017H\u0016J\b\u0010p\u001a\u00020\u0017H\u0016J\u0010\u0010q\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u00107J\u000b\u0010r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010s\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010t\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010u\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010v\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010w\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010@J\u000b\u0010x\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010y\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u0010DJ\u000b\u0010z\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010{\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u0010|\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0012HÆ\u0003J\u000b\u0010}\u001a\u0004\u0018\u00010\u0014HÆ\u0003J\u0010\u0010~\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u0010DJ\u0010\u0010\u007f\u001a\u0004\u0018\u00010\u0017HÆ\u0003¢\u0006\u0002\u0010NJ\u0011\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u0017HÆ\u0003¢\u0006\u0002\u0010NJ\f\u0010\u0081\u0001\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\n\u0010\u0082\u0001\u001a\u00020\u001bHÆ\u0003J\u0012\u0010\u0083\u0001\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u0012HÆ\u0003J\n\u0010\u0084\u0001\u001a\u00020\u001bHÆ\u0003J\f\u0010\u0085\u0001\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\f\u0010\u0086\u0001\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\n\u0010\u0087\u0001\u001a\u00020\u0017HÆ\u0003J\n\u0010\u0088\u0001\u001a\u00020\u0017HÆ\u0003J\n\u0010\u0089\u0001\u001a\u00020\u0017HÆ\u0003J\f\u0010\u008a\u0001\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\f\u0010\u008b\u0001\u001a\u0004\u0018\u00010&HÆ\u0003J\f\u0010\u008c\u0001\u001a\u0004\u0018\u00010&HÆ\u0003J\n\u0010\u008d\u0001\u001a\u00020\u0017HÆ\u0003J\n\u0010\u008e\u0001\u001a\u00020\u001bHÆ\u0003J\f\u0010\u008f\u0001\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\n\u0010\u0090\u0001\u001a\u00020\u001bHÆ\u0003J\n\u0010\u0091\u0001\u001a\u00020\u0017HÆ\u0003J\f\u0010\u0092\u0001\u001a\u0004\u0018\u00010.HÆ\u0003J¢\u0003\u0010\u0093\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\u0010\b\u0002\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u00122\b\b\u0002\u0010\u001e\u001a\u00020\u001b2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010!\u001a\u00020\u00172\b\b\u0002\u0010\"\u001a\u00020\u00172\b\b\u0002\u0010#\u001a\u00020\u00172\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010%\u001a\u0004\u0018\u00010&2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010&2\b\b\u0002\u0010(\u001a\u00020\u00172\b\b\u0002\u0010)\u001a\u00020\u001b2\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010+\u001a\u00020\u001b2\b\b\u0002\u0010,\u001a\u00020\u00172\n\b\u0002\u0010-\u001a\u0004\u0018\u00010.HÆ\u0001¢\u0006\u0003\u0010\u0094\u0001J\u0016\u0010\u0095\u0001\u001a\u00020\u001b2\n\u0010\u0096\u0001\u001a\u0005\u0018\u00010\u0097\u0001HÖ\u0003J\n\u0010\u0098\u0001\u001a\u00020\u0017HÖ\u0001J\n\u0010\u0099\u0001\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u00108\u001a\u0004\b6\u00107R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b9\u0010:R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b;\u0010:R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b<\u0010:R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b=\u0010:R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b>\u0010:R\u001a\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010A\u001a\u0004\b?\u0010@R\u0018\u0010\f\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bB\u0010:R\u001a\u0010\r\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010E\u001a\u0004\bC\u0010DR\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bF\u0010:R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bG\u0010:R\u001e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bH\u0010IR\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00148\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bJ\u0010KR\u001a\u0010\u0015\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010E\u001a\u0004\bL\u0010DR\u001a\u0010\u0016\u001a\u0004\u0018\u00010\u00178\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010O\u001a\u0004\bM\u0010NR\u001a\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010O\u001a\u0004\bP\u0010NR\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bQ\u0010:R\u001e\u0010\u001a\u001a\u00020\u001b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010R\"\u0004\bS\u0010TR\u001e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bU\u0010IR\u001a\u0010\u001e\u001a\u00020\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bV\u0010R\"\u0004\bW\u0010TR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bX\u0010:R\u0018\u0010 \u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bY\u0010:R\u0016\u0010!\u001a\u00020\u00178\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bZ\u0010[R\u0016\u0010\"\u001a\u00020\u00178\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\\\u0010[R\u0016\u0010#\u001a\u00020\u00178\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b]\u0010[R\u0018\u0010$\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b^\u0010:R\u0018\u0010%\u001a\u0004\u0018\u00010&8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b_\u0010`R\u0018\u0010'\u001a\u0004\u0018\u00010&8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\ba\u0010`R\u0016\u0010(\u001a\u00020\u00178\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bb\u0010[R\u0016\u0010)\u001a\u00020\u001b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bc\u0010RR\u0018\u0010*\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bd\u0010:R\u0016\u0010+\u001a\u00020\u001b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\be\u0010RR\u0016\u0010,\u001a\u00020\u00178\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bf\u0010[R\u0018\u0010-\u001a\u0004\u0018\u00010.8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bg\u0010h¨\u0006\u009b\u0001"}, d2 = {"Lpro/xworld/app/net/bean/CPLTask;", "Landroid/os/Parcelable;", "productId", "", "xbOfferId", "", "packageName", "logoImageUrl", "title", "baseContribute", "mchPercent", "", "nftExtraContribute", FirebaseAnalytics.Param.SCORE, "", "catTitle", TokenDetailActivity.TOKEN_LOGO, "imgs", "", "tokenLogo", "Lpro/xworld/app/net/bean/TokenLogo;", "progress", "repeatTask", "", "status", "clickId", "isInstalled", "", "productTags", "Lpro/xworld/app/net/bean/ProductTag;", "reportImped", "videoUrl", "videoSnapshotUrl", TJAdUnitConstants.String.VIDEO_DURATION, "videoH", "videoW", "url", "flashSale", "Lpro/xworld/app/net/bean/FlashSale;", "tomorrowFlashSale", "hot", "needInstall", "link", "h5duration", "totalCnt", "subtaskInfo", "Lpro/xworld/app/net/bean/CplRemainInfo;", "<init>", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lpro/xworld/app/net/bean/TokenLogo;Ljava/lang/Float;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;ZLjava/util/List;ZLjava/lang/String;Ljava/lang/String;IIILjava/lang/String;Lpro/xworld/app/net/bean/FlashSale;Lpro/xworld/app/net/bean/FlashSale;IZLjava/lang/String;ZILpro/xworld/app/net/bean/CplRemainInfo;)V", "(Ljava/lang/String;)V", "(Ljava/lang/String;Ljava/lang/String;I)V", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "getProductId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getXbOfferId", "()Ljava/lang/String;", "getPackageName", "getLogoImageUrl", "getTitle", "getBaseContribute", "getMchPercent", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getNftExtraContribute", "getScore", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getCatTitle", "getLogo", "getImgs", "()Ljava/util/List;", "getTokenLogo", "()Lpro/xworld/app/net/bean/TokenLogo;", "getProgress", "getRepeatTask", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getStatus", "getClickId", "()Z", "setInstalled", "(Z)V", "getProductTags", "getReportImped", "setReportImped", "getVideoUrl", "getVideoSnapshotUrl", "getVideoDuration", "()I", "getVideoH", "getVideoW", "getUrl", "getFlashSale", "()Lpro/xworld/app/net/bean/FlashSale;", "getTomorrowFlashSale", "getHot", "getNeedInstall", "getLink", "getH5duration", "getTotalCnt", "getSubtaskInfo", "()Lpro/xworld/app/net/bean/CplRemainInfo;", "getBaseContributeValue", "getNftExtraContributeValue", "getContributeValue", "isVideo", "writeToParcel", "", PushMessagingService.KEY_FLAGS, "describeContents", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component30", "component31", "component32", "component33", "component34", "copy", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lpro/xworld/app/net/bean/TokenLogo;Ljava/lang/Float;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;ZLjava/util/List;ZLjava/lang/String;Ljava/lang/String;IIILjava/lang/String;Lpro/xworld/app/net/bean/FlashSale;Lpro/xworld/app/net/bean/FlashSale;IZLjava/lang/String;ZILpro/xworld/app/net/bean/CplRemainInfo;)Lpro/xworld/app/net/bean/CPLTask;", "equals", "other", "", "hashCode", "toString", "CREATOR", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CPLTask implements Parcelable {

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("xb_base_contribute")
    private final String baseContribute;

    @SerializedName("cat_title")
    private final String catTitle;

    @SerializedName("clickId")
    private final String clickId;

    @SerializedName("flash_sale")
    private final FlashSale flashSale;

    @SerializedName("h5duration")
    private final boolean h5duration;

    @SerializedName("hot")
    private final int hot;

    @SerializedName("imglist")
    private final List<String> imgs;

    @SerializedName("isInstalled")
    private boolean isInstalled;

    @SerializedName("link")
    private final String link;

    @SerializedName("image_url")
    private final String logo;

    @SerializedName("logoImageUrl")
    private final String logoImageUrl;

    @SerializedName("mch_percent")
    private final Double mchPercent;

    @SerializedName("need_install")
    private final boolean needInstall;

    @SerializedName("xb_nft_extra_contribute")
    private final String nftExtraContribute;

    @SerializedName("packageName")
    private final String packageName;

    @SerializedName("product_id")
    private final Long productId;

    @SerializedName("product_tags")
    private final List<ProductTag> productTags;

    @SerializedName("progress")
    private final Float progress;

    @SerializedName("repeat_task")
    private final Integer repeatTask;
    private transient boolean reportImped;

    @SerializedName(FirebaseAnalytics.Param.SCORE)
    private final Float score;

    @SerializedName("status")
    private final Integer status;

    @SerializedName("subtask_info")
    private final CplRemainInfo subtaskInfo;

    @SerializedName("title")
    private final String title;

    @SerializedName("token_logo")
    private final TokenLogo tokenLogo;

    @SerializedName("tomorrow_flash_sale")
    private final FlashSale tomorrowFlashSale;

    @SerializedName("total_cnt")
    private final int totalCnt;

    @SerializedName("url")
    private final String url;

    @SerializedName("video_duration")
    private final int videoDuration;

    @SerializedName("video_h")
    private final int videoH;

    @SerializedName("video_snapshot_url")
    private final String videoSnapshotUrl;

    @SerializedName("video_url")
    private final String videoUrl;

    @SerializedName("video_w")
    private final int videoW;

    @SerializedName("xbOfferId")
    private final String xbOfferId;

    /* JADX INFO: renamed from: pro.xworld.app.net.bean.CPLTask$CREATOR, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u001d\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"Lpro/xworld/app/net/bean/CPLTask$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lpro/xworld/app/net/bean/CPLTask;", "<init>", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", "size", "", "(I)[Lpro/xworld/app/net/bean/CPLTask;", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion implements Parcelable.Creator<CPLTask> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @Override // android.os.Parcelable.Creator
        @NotNull
        public CPLTask createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new CPLTask(parcel);
        }

        @Override // android.os.Parcelable.Creator
        @NotNull
        public CPLTask[] newArray(int size) {
            return new CPLTask[size];
        }
    }

    public CPLTask(Long l10, String str, String str2, String str3, String str4, String str5, Double d10, String str6, Float f10, String str7, String str8, List<String> list, TokenLogo tokenLogo, Float f11, Integer num, Integer num2, String str9, boolean z10, List<ProductTag> list2, boolean z11, String str10, String str11, int i10, int i11, int i12, String str12, FlashSale flashSale, FlashSale flashSale2, int i13, boolean z12, String str13, boolean z13, int i14, CplRemainInfo cplRemainInfo) {
        this.productId = l10;
        this.xbOfferId = str;
        this.packageName = str2;
        this.logoImageUrl = str3;
        this.title = str4;
        this.baseContribute = str5;
        this.mchPercent = d10;
        this.nftExtraContribute = str6;
        this.score = f10;
        this.catTitle = str7;
        this.logo = str8;
        this.imgs = list;
        this.tokenLogo = tokenLogo;
        this.progress = f11;
        this.repeatTask = num;
        this.status = num2;
        this.clickId = str9;
        this.isInstalled = z10;
        this.productTags = list2;
        this.reportImped = z11;
        this.videoUrl = str10;
        this.videoSnapshotUrl = str11;
        this.videoDuration = i10;
        this.videoH = i11;
        this.videoW = i12;
        this.url = str12;
        this.flashSale = flashSale;
        this.tomorrowFlashSale = flashSale2;
        this.hot = i13;
        this.needInstall = z12;
        this.link = str13;
        this.h5duration = z13;
        this.totalCnt = i14;
        this.subtaskInfo = cplRemainInfo;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CPLTask copy$default(CPLTask cPLTask, Long l10, String str, String str2, String str3, String str4, String str5, Double d10, String str6, Float f10, String str7, String str8, List list, TokenLogo tokenLogo, Float f11, Integer num, Integer num2, String str9, boolean z10, List list2, boolean z11, String str10, String str11, int i10, int i11, int i12, String str12, FlashSale flashSale, FlashSale flashSale2, int i13, boolean z12, String str13, boolean z13, int i14, CplRemainInfo cplRemainInfo, int i15, int i16, Object obj) {
        CplRemainInfo cplRemainInfo2;
        int i17;
        boolean z14;
        List list3;
        boolean z15;
        String str14;
        String str15;
        int i18;
        int i19;
        int i20;
        String str16;
        FlashSale flashSale3;
        FlashSale flashSale4;
        int i21;
        boolean z16;
        String str17;
        boolean z17;
        Integer num3;
        String str18;
        String str19;
        String str20;
        String str21;
        Double d11;
        String str22;
        Float f12;
        String str23;
        String str24;
        List list4;
        TokenLogo tokenLogo2;
        Float f13;
        Integer num4;
        String str25;
        String str26;
        Long l11 = (i15 & 1) != 0 ? cPLTask.productId : l10;
        String str27 = (i15 & 2) != 0 ? cPLTask.xbOfferId : str;
        String str28 = (i15 & 4) != 0 ? cPLTask.packageName : str2;
        String str29 = (i15 & 8) != 0 ? cPLTask.logoImageUrl : str3;
        String str30 = (i15 & 16) != 0 ? cPLTask.title : str4;
        String str31 = (i15 & 32) != 0 ? cPLTask.baseContribute : str5;
        Double d12 = (i15 & 64) != 0 ? cPLTask.mchPercent : d10;
        String str32 = (i15 & 128) != 0 ? cPLTask.nftExtraContribute : str6;
        Float f14 = (i15 & 256) != 0 ? cPLTask.score : f10;
        String str33 = (i15 & 512) != 0 ? cPLTask.catTitle : str7;
        String str34 = (i15 & 1024) != 0 ? cPLTask.logo : str8;
        List list5 = (i15 & 2048) != 0 ? cPLTask.imgs : list;
        TokenLogo tokenLogo3 = (i15 & 4096) != 0 ? cPLTask.tokenLogo : tokenLogo;
        Float f15 = (i15 & 8192) != 0 ? cPLTask.progress : f11;
        Long l12 = l11;
        Integer num5 = (i15 & 16384) != 0 ? cPLTask.repeatTask : num;
        Integer num6 = (i15 & 32768) != 0 ? cPLTask.status : num2;
        String str35 = (i15 & 65536) != 0 ? cPLTask.clickId : str9;
        boolean z18 = (i15 & 131072) != 0 ? cPLTask.isInstalled : z10;
        List list6 = (i15 & 262144) != 0 ? cPLTask.productTags : list2;
        boolean z19 = (i15 & 524288) != 0 ? cPLTask.reportImped : z11;
        String str36 = (i15 & 1048576) != 0 ? cPLTask.videoUrl : str10;
        String str37 = (i15 & 2097152) != 0 ? cPLTask.videoSnapshotUrl : str11;
        int i22 = (i15 & b.TYPE_WINDOWS_CHANGED) != 0 ? cPLTask.videoDuration : i10;
        int i23 = (i15 & 8388608) != 0 ? cPLTask.videoH : i11;
        int i24 = (i15 & 16777216) != 0 ? cPLTask.videoW : i12;
        String str38 = (i15 & MediaHttpDownloader.MAXIMUM_CHUNK_SIZE) != 0 ? cPLTask.url : str12;
        FlashSale flashSale5 = (i15 & b.TYPE_VIEW_TARGETED_BY_SCROLL) != 0 ? cPLTask.flashSale : flashSale;
        FlashSale flashSale6 = (i15 & 134217728) != 0 ? cPLTask.tomorrowFlashSale : flashSale2;
        int i25 = (i15 & SQLiteDatabase.CREATE_IF_NECESSARY) != 0 ? cPLTask.hot : i13;
        boolean z20 = (i15 & SQLiteDatabase.ENABLE_WRITE_AHEAD_LOGGING) != 0 ? cPLTask.needInstall : z12;
        String str39 = (i15 & 1073741824) != 0 ? cPLTask.link : str13;
        boolean z21 = (i15 & Integer.MIN_VALUE) != 0 ? cPLTask.h5duration : z13;
        int i26 = (i16 & 1) != 0 ? cPLTask.totalCnt : i14;
        if ((i16 & 2) != 0) {
            i17 = i26;
            cplRemainInfo2 = cPLTask.subtaskInfo;
            list3 = list6;
            z15 = z19;
            str14 = str36;
            str15 = str37;
            i18 = i22;
            i19 = i23;
            i20 = i24;
            str16 = str38;
            flashSale3 = flashSale5;
            flashSale4 = flashSale6;
            i21 = i25;
            z16 = z20;
            str17 = str39;
            z17 = z21;
            num3 = num5;
            str19 = str29;
            str20 = str30;
            str21 = str31;
            d11 = d12;
            str22 = str32;
            f12 = f14;
            str23 = str33;
            str24 = str34;
            list4 = list5;
            tokenLogo2 = tokenLogo3;
            f13 = f15;
            num4 = num6;
            str25 = str35;
            z14 = z18;
            str26 = str27;
            str18 = str28;
        } else {
            cplRemainInfo2 = cplRemainInfo;
            i17 = i26;
            z14 = z18;
            list3 = list6;
            z15 = z19;
            str14 = str36;
            str15 = str37;
            i18 = i22;
            i19 = i23;
            i20 = i24;
            str16 = str38;
            flashSale3 = flashSale5;
            flashSale4 = flashSale6;
            i21 = i25;
            z16 = z20;
            str17 = str39;
            z17 = z21;
            num3 = num5;
            str18 = str28;
            str19 = str29;
            str20 = str30;
            str21 = str31;
            d11 = d12;
            str22 = str32;
            f12 = f14;
            str23 = str33;
            str24 = str34;
            list4 = list5;
            tokenLogo2 = tokenLogo3;
            f13 = f15;
            num4 = num6;
            str25 = str35;
            str26 = str27;
        }
        return cPLTask.copy(l12, str26, str18, str19, str20, str21, d11, str22, f12, str23, str24, list4, tokenLogo2, f13, num3, num4, str25, z14, list3, z15, str14, str15, i18, i19, i20, str16, flashSale3, flashSale4, i21, z16, str17, z17, i17, cplRemainInfo2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Long getProductId() {
        return this.productId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getCatTitle() {
        return this.catTitle;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getLogo() {
        return this.logo;
    }

    public final List<String> component12() {
        return this.imgs;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final TokenLogo getTokenLogo() {
        return this.tokenLogo;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final Float getProgress() {
        return this.progress;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final Integer getRepeatTask() {
        return this.repeatTask;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final Integer getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getClickId() {
        return this.clickId;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final boolean getIsInstalled() {
        return this.isInstalled;
    }

    public final List<ProductTag> component19() {
        return this.productTags;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getXbOfferId() {
        return this.xbOfferId;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final boolean getReportImped() {
        return this.reportImped;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final String getVideoUrl() {
        return this.videoUrl;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final String getVideoSnapshotUrl() {
        return this.videoSnapshotUrl;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final int getVideoDuration() {
        return this.videoDuration;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final int getVideoH() {
        return this.videoH;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final int getVideoW() {
        return this.videoW;
    }

    /* JADX INFO: renamed from: component26, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component27, reason: from getter */
    public final FlashSale getFlashSale() {
        return this.flashSale;
    }

    /* JADX INFO: renamed from: component28, reason: from getter */
    public final FlashSale getTomorrowFlashSale() {
        return this.tomorrowFlashSale;
    }

    /* JADX INFO: renamed from: component29, reason: from getter */
    public final int getHot() {
        return this.hot;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPackageName() {
        return this.packageName;
    }

    /* JADX INFO: renamed from: component30, reason: from getter */
    public final boolean getNeedInstall() {
        return this.needInstall;
    }

    /* JADX INFO: renamed from: component31, reason: from getter */
    public final String getLink() {
        return this.link;
    }

    /* JADX INFO: renamed from: component32, reason: from getter */
    public final boolean getH5duration() {
        return this.h5duration;
    }

    /* JADX INFO: renamed from: component33, reason: from getter */
    public final int getTotalCnt() {
        return this.totalCnt;
    }

    /* JADX INFO: renamed from: component34, reason: from getter */
    public final CplRemainInfo getSubtaskInfo() {
        return this.subtaskInfo;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getLogoImageUrl() {
        return this.logoImageUrl;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getBaseContribute() {
        return this.baseContribute;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Double getMchPercent() {
        return this.mchPercent;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getNftExtraContribute() {
        return this.nftExtraContribute;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Float getScore() {
        return this.score;
    }

    @NotNull
    public final CPLTask copy(Long productId, String xbOfferId, String packageName, String logoImageUrl, String title, String baseContribute, Double mchPercent, String nftExtraContribute, Float score, String catTitle, String logo, List<String> imgs, TokenLogo tokenLogo, Float progress, Integer repeatTask, Integer status, String clickId, boolean isInstalled, List<ProductTag> productTags, boolean reportImped, String videoUrl, String videoSnapshotUrl, int videoDuration, int videoH, int videoW, String url, FlashSale flashSale, FlashSale tomorrowFlashSale, int hot, boolean needInstall, String link, boolean h5duration, int totalCnt, CplRemainInfo subtaskInfo) {
        return new CPLTask(productId, xbOfferId, packageName, logoImageUrl, title, baseContribute, mchPercent, nftExtraContribute, score, catTitle, logo, imgs, tokenLogo, progress, repeatTask, status, clickId, isInstalled, productTags, reportImped, videoUrl, videoSnapshotUrl, videoDuration, videoH, videoW, url, flashSale, tomorrowFlashSale, hot, needInstall, link, h5duration, totalCnt, subtaskInfo);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CPLTask)) {
            return false;
        }
        CPLTask cPLTask = (CPLTask) other;
        return Intrinsics.areEqual(this.productId, cPLTask.productId) && Intrinsics.areEqual(this.xbOfferId, cPLTask.xbOfferId) && Intrinsics.areEqual(this.packageName, cPLTask.packageName) && Intrinsics.areEqual(this.logoImageUrl, cPLTask.logoImageUrl) && Intrinsics.areEqual(this.title, cPLTask.title) && Intrinsics.areEqual(this.baseContribute, cPLTask.baseContribute) && Intrinsics.areEqual((Object) this.mchPercent, (Object) cPLTask.mchPercent) && Intrinsics.areEqual(this.nftExtraContribute, cPLTask.nftExtraContribute) && Intrinsics.areEqual((Object) this.score, (Object) cPLTask.score) && Intrinsics.areEqual(this.catTitle, cPLTask.catTitle) && Intrinsics.areEqual(this.logo, cPLTask.logo) && Intrinsics.areEqual(this.imgs, cPLTask.imgs) && Intrinsics.areEqual(this.tokenLogo, cPLTask.tokenLogo) && Intrinsics.areEqual((Object) this.progress, (Object) cPLTask.progress) && Intrinsics.areEqual(this.repeatTask, cPLTask.repeatTask) && Intrinsics.areEqual(this.status, cPLTask.status) && Intrinsics.areEqual(this.clickId, cPLTask.clickId) && this.isInstalled == cPLTask.isInstalled && Intrinsics.areEqual(this.productTags, cPLTask.productTags) && this.reportImped == cPLTask.reportImped && Intrinsics.areEqual(this.videoUrl, cPLTask.videoUrl) && Intrinsics.areEqual(this.videoSnapshotUrl, cPLTask.videoSnapshotUrl) && this.videoDuration == cPLTask.videoDuration && this.videoH == cPLTask.videoH && this.videoW == cPLTask.videoW && Intrinsics.areEqual(this.url, cPLTask.url) && Intrinsics.areEqual(this.flashSale, cPLTask.flashSale) && Intrinsics.areEqual(this.tomorrowFlashSale, cPLTask.tomorrowFlashSale) && this.hot == cPLTask.hot && this.needInstall == cPLTask.needInstall && Intrinsics.areEqual(this.link, cPLTask.link) && this.h5duration == cPLTask.h5duration && this.totalCnt == cPLTask.totalCnt && Intrinsics.areEqual(this.subtaskInfo, cPLTask.subtaskInfo);
    }

    public final String getBaseContribute() {
        return this.baseContribute;
    }

    public final double getBaseContributeValue() {
        Double doubleOrNull;
        String str = this.baseContribute;
        return (str == null || (doubleOrNull = x.toDoubleOrNull(str)) == null) ? androidx.camera.video.b.AUDIO_AMPLITUDE_NONE : doubleOrNull.doubleValue();
    }

    public final String getCatTitle() {
        return this.catTitle;
    }

    public final String getClickId() {
        return this.clickId;
    }

    public final double getContributeValue() {
        return getBaseContributeValue() + getNftExtraContributeValue();
    }

    public final FlashSale getFlashSale() {
        return this.flashSale;
    }

    public final boolean getH5duration() {
        return this.h5duration;
    }

    public final int getHot() {
        return this.hot;
    }

    public final List<String> getImgs() {
        return this.imgs;
    }

    public final String getLink() {
        return this.link;
    }

    public final String getLogo() {
        return this.logo;
    }

    public final String getLogoImageUrl() {
        return this.logoImageUrl;
    }

    public final Double getMchPercent() {
        return this.mchPercent;
    }

    public final boolean getNeedInstall() {
        return this.needInstall;
    }

    public final String getNftExtraContribute() {
        return this.nftExtraContribute;
    }

    public final double getNftExtraContributeValue() {
        Double doubleOrNull;
        String str = this.nftExtraContribute;
        return (str == null || (doubleOrNull = x.toDoubleOrNull(str)) == null) ? androidx.camera.video.b.AUDIO_AMPLITUDE_NONE : doubleOrNull.doubleValue();
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final Long getProductId() {
        return this.productId;
    }

    public final List<ProductTag> getProductTags() {
        return this.productTags;
    }

    public final Float getProgress() {
        return this.progress;
    }

    public final Integer getRepeatTask() {
        return this.repeatTask;
    }

    public final boolean getReportImped() {
        return this.reportImped;
    }

    public final Float getScore() {
        return this.score;
    }

    public final Integer getStatus() {
        return this.status;
    }

    public final CplRemainInfo getSubtaskInfo() {
        return this.subtaskInfo;
    }

    public final String getTitle() {
        return this.title;
    }

    public final TokenLogo getTokenLogo() {
        return this.tokenLogo;
    }

    public final FlashSale getTomorrowFlashSale() {
        return this.tomorrowFlashSale;
    }

    public final int getTotalCnt() {
        return this.totalCnt;
    }

    public final String getUrl() {
        return this.url;
    }

    public final int getVideoDuration() {
        return this.videoDuration;
    }

    public final int getVideoH() {
        return this.videoH;
    }

    public final String getVideoSnapshotUrl() {
        return this.videoSnapshotUrl;
    }

    public final String getVideoUrl() {
        return this.videoUrl;
    }

    public final int getVideoW() {
        return this.videoW;
    }

    public final String getXbOfferId() {
        return this.xbOfferId;
    }

    public int hashCode() {
        Long l10 = this.productId;
        int iHashCode = (l10 == null ? 0 : l10.hashCode()) * 31;
        String str = this.xbOfferId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.packageName;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.logoImageUrl;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.title;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.baseContribute;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Double d10 = this.mchPercent;
        int iHashCode7 = (iHashCode6 + (d10 == null ? 0 : d10.hashCode())) * 31;
        String str6 = this.nftExtraContribute;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Float f10 = this.score;
        int iHashCode9 = (iHashCode8 + (f10 == null ? 0 : f10.hashCode())) * 31;
        String str7 = this.catTitle;
        int iHashCode10 = (iHashCode9 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.logo;
        int iHashCode11 = (iHashCode10 + (str8 == null ? 0 : str8.hashCode())) * 31;
        List<String> list = this.imgs;
        int iHashCode12 = (iHashCode11 + (list == null ? 0 : list.hashCode())) * 31;
        TokenLogo tokenLogo = this.tokenLogo;
        int iHashCode13 = (iHashCode12 + (tokenLogo == null ? 0 : tokenLogo.hashCode())) * 31;
        Float f11 = this.progress;
        int iHashCode14 = (iHashCode13 + (f11 == null ? 0 : f11.hashCode())) * 31;
        Integer num = this.repeatTask;
        int iHashCode15 = (iHashCode14 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.status;
        int iHashCode16 = (iHashCode15 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str9 = this.clickId;
        int iHashCode17 = (((iHashCode16 + (str9 == null ? 0 : str9.hashCode())) * 31) + f.a(this.isInstalled)) * 31;
        List<ProductTag> list2 = this.productTags;
        int iHashCode18 = (((iHashCode17 + (list2 == null ? 0 : list2.hashCode())) * 31) + f.a(this.reportImped)) * 31;
        String str10 = this.videoUrl;
        int iHashCode19 = (iHashCode18 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.videoSnapshotUrl;
        int iHashCode20 = (((((((iHashCode19 + (str11 == null ? 0 : str11.hashCode())) * 31) + this.videoDuration) * 31) + this.videoH) * 31) + this.videoW) * 31;
        String str12 = this.url;
        int iHashCode21 = (iHashCode20 + (str12 == null ? 0 : str12.hashCode())) * 31;
        FlashSale flashSale = this.flashSale;
        int iHashCode22 = (iHashCode21 + (flashSale == null ? 0 : flashSale.hashCode())) * 31;
        FlashSale flashSale2 = this.tomorrowFlashSale;
        int iHashCode23 = (((((iHashCode22 + (flashSale2 == null ? 0 : flashSale2.hashCode())) * 31) + this.hot) * 31) + f.a(this.needInstall)) * 31;
        String str13 = this.link;
        int iHashCode24 = (((((iHashCode23 + (str13 == null ? 0 : str13.hashCode())) * 31) + f.a(this.h5duration)) * 31) + this.totalCnt) * 31;
        CplRemainInfo cplRemainInfo = this.subtaskInfo;
        return iHashCode24 + (cplRemainInfo != null ? cplRemainInfo.hashCode() : 0);
    }

    public final boolean isInstalled() {
        return this.isInstalled;
    }

    public final boolean isVideo() {
        String str = this.videoUrl;
        return !(str == null || e0.isBlank(str));
    }

    public final void setInstalled(boolean z10) {
        this.isInstalled = z10;
    }

    public final void setReportImped(boolean z10) {
        this.reportImped = z10;
    }

    @NotNull
    public String toString() {
        return "CPLTask(productId=" + this.productId + ", xbOfferId=" + this.xbOfferId + ", packageName=" + this.packageName + ", logoImageUrl=" + this.logoImageUrl + ", title=" + this.title + ", baseContribute=" + this.baseContribute + ", mchPercent=" + this.mchPercent + ", nftExtraContribute=" + this.nftExtraContribute + ", score=" + this.score + ", catTitle=" + this.catTitle + ", logo=" + this.logo + ", imgs=" + this.imgs + ", tokenLogo=" + this.tokenLogo + ", progress=" + this.progress + ", repeatTask=" + this.repeatTask + ", status=" + this.status + ", clickId=" + this.clickId + ", isInstalled=" + this.isInstalled + ", productTags=" + this.productTags + ", reportImped=" + this.reportImped + ", videoUrl=" + this.videoUrl + ", videoSnapshotUrl=" + this.videoSnapshotUrl + ", videoDuration=" + this.videoDuration + ", videoH=" + this.videoH + ", videoW=" + this.videoW + ", url=" + this.url + ", flashSale=" + this.flashSale + ", tomorrowFlashSale=" + this.tomorrowFlashSale + ", hot=" + this.hot + ", needInstall=" + this.needInstall + ", link=" + this.link + ", h5duration=" + this.h5duration + ", totalCnt=" + this.totalCnt + ", subtaskInfo=" + this.subtaskInfo + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeValue(this.productId);
        parcel.writeString(this.xbOfferId);
        parcel.writeString(this.packageName);
        parcel.writeString(this.logoImageUrl);
        parcel.writeString(this.title);
        parcel.writeString(this.baseContribute);
        parcel.writeValue(this.mchPercent);
        parcel.writeString(this.nftExtraContribute);
        parcel.writeValue(this.score);
        parcel.writeString(this.catTitle);
        parcel.writeString(this.logo);
        parcel.writeStringList(this.imgs);
        parcel.writeValue(this.progress);
        parcel.writeValue(this.repeatTask);
        parcel.writeValue(this.status);
        parcel.writeString(this.clickId);
        parcel.writeByte(this.isInstalled ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.reportImped ? (byte) 1 : (byte) 0);
        parcel.writeString(this.videoUrl);
        parcel.writeString(this.videoSnapshotUrl);
        parcel.writeInt(this.videoDuration);
        parcel.writeInt(this.videoW);
        parcel.writeInt(this.videoH);
        parcel.writeString(this.url);
        parcel.writeInt(this.hot);
        parcel.writeByte(this.needInstall ? (byte) 1 : (byte) 0);
        parcel.writeString(this.link);
        parcel.writeByte(this.h5duration ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.totalCnt);
    }

    public /* synthetic */ CPLTask(Long l10, String str, String str2, String str3, String str4, String str5, Double d10, String str6, Float f10, String str7, String str8, List list, TokenLogo tokenLogo, Float f11, Integer num, Integer num2, String str9, boolean z10, List list2, boolean z11, String str10, String str11, int i10, int i11, int i12, String str12, FlashSale flashSale, FlashSale flashSale2, int i13, boolean z12, String str13, boolean z13, int i14, CplRemainInfo cplRemainInfo, int i15, int i16, DefaultConstructorMarker defaultConstructorMarker) {
        this((i15 & 1) != 0 ? null : l10, (i15 & 2) != 0 ? null : str, (i15 & 4) != 0 ? null : str2, (i15 & 8) != 0 ? null : str3, (i15 & 16) != 0 ? null : str4, (i15 & 32) != 0 ? null : str5, (i15 & 64) != 0 ? null : d10, (i15 & 128) != 0 ? null : str6, (i15 & 256) != 0 ? null : f10, (i15 & 512) != 0 ? null : str7, (i15 & 1024) != 0 ? null : str8, (i15 & 2048) != 0 ? null : list, (i15 & 4096) != 0 ? null : tokenLogo, (i15 & 8192) != 0 ? null : f11, (i15 & 16384) != 0 ? null : num, (32768 & i15) != 0 ? null : num2, (65536 & i15) != 0 ? null : str9, (131072 & i15) != 0 ? true : z10, (262144 & i15) != 0 ? null : list2, (524288 & i15) != 0 ? false : z11, str10, str11, (i15 & b.TYPE_WINDOWS_CHANGED) != 0 ? 0 : i10, (i15 & 8388608) != 0 ? 0 : i11, (i15 & 16777216) != 0 ? 0 : i12, str12, flashSale, flashSale2, (i15 & SQLiteDatabase.CREATE_IF_NECESSARY) != 0 ? 0 : i13, (i15 & SQLiteDatabase.ENABLE_WRITE_AHEAD_LOGGING) != 0 ? true : z12, (i15 & 1073741824) != 0 ? null : str13, (i15 & Integer.MIN_VALUE) != 0 ? false : z13, (i16 & 1) != 0 ? 0 : i14, cplRemainInfo);
    }

    public CPLTask(String str) {
        this(null, str, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, false, null, null, 0, 0, 0, null, null, null, 0, false, null, false, 0, null);
    }

    public CPLTask(String str, String str2, int i10) {
        this(null, str, null, null, str2, null, null, null, null, null, null, null, null, null, null, null, null, false, null, false, null, null, 0, 0, 0, null, null, null, 0, false, null, false, i10, null);
    }

    public /* synthetic */ CPLTask(String str, String str2, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public CPLTask(@NotNull Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        Object value = parcel.readValue(Long.TYPE.getClassLoader());
        Long l10 = value instanceof Long ? (Long) value : null;
        String string = parcel.readString();
        String string2 = parcel.readString();
        String string3 = parcel.readString();
        String string4 = parcel.readString();
        String string5 = parcel.readString();
        Object value2 = parcel.readValue(Double.TYPE.getClassLoader());
        Double d10 = value2 instanceof Double ? (Double) value2 : null;
        String string6 = parcel.readString();
        Class cls = Float.TYPE;
        Object value3 = parcel.readValue(cls.getClassLoader());
        Float f10 = value3 instanceof Float ? (Float) value3 : null;
        String string7 = parcel.readString();
        String string8 = parcel.readString();
        ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
        Object value4 = parcel.readValue(cls.getClassLoader());
        Float f11 = value4 instanceof Float ? (Float) value4 : null;
        Class cls2 = Integer.TYPE;
        Object value5 = parcel.readValue(cls2.getClassLoader());
        Integer num = value5 instanceof Integer ? (Integer) value5 : null;
        Object value6 = parcel.readValue(cls2.getClassLoader());
        this(l10, string, string2, string3, string4, string5, d10, string6, f10, string7, string8, arrayListCreateStringArrayList, null, f11, num, value6 instanceof Integer ? (Integer) value6 : null, parcel.readString(), parcel.readByte() != 0, null, parcel.readByte() != 0, parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readString(), null, null, parcel.readInt(), parcel.readByte() != 0, parcel.readString(), parcel.readByte() != 0, parcel.readInt(), null);
    }
}
