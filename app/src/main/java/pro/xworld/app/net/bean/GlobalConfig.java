package pro.xworld.app.net.bean;

import androidx.core.view.accessibility.b;
import com.facebook.AccessToken;
import com.google.api.client.googleapis.media.MediaHttpDownloader;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.zetetic.database.sqlcipher.SQLiteDatabase;
import org.jetbrains.annotations.NotNull;
import pro.xworld.app.utils.v2;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\bd\b\u0086\b\u0018\u00002\u00020\u0001B\u0099\u0003\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f\u0012\b\u0010 \u001a\u0004\u0018\u00010\u0003\u0012\b\u0010!\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\"\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010#\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010$\u001a\u0004\u0018\u00010\u0006\u0012\u000e\u0010%\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010\u0012\u0012\b\u0010'\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010(\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010)\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010*\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010+\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010,\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010-\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010.\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010/\u001a\u0004\u0018\u00010\u0003\u0012\b\u00100\u001a\u0004\u0018\u00010\u0010\u0012\b\u00101\u001a\u0004\u0018\u000102\u0012\b\u00103\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b4\u00105J\u0010\u0010i\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u00107J\u0010\u0010j\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u00107J\u000b\u0010k\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010l\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010m\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010n\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0010\u0010o\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u00107J\u0010\u0010p\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010AJ\u000b\u0010q\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010r\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0010\u0010s\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0002\u0010FJ\u0011\u0010t\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012HÆ\u0003J\u000b\u0010u\u001a\u0004\u0018\u00010\u0015HÆ\u0003J\u000b\u0010v\u001a\u0004\u0018\u00010\u0017HÆ\u0003J\u0010\u0010w\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0002\u0010FJ\u000b\u0010x\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010y\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0010\u0010z\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0002\u0010FJ\u0010\u0010{\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0002\u0010FJ\u0010\u0010|\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0002\u0010FJ\u0010\u0010}\u001a\u0004\u0018\u00010\u001fHÆ\u0003¢\u0006\u0002\u0010UJ\u0010\u0010~\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u00107J\u0010\u0010\u007f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u00107J\u0011\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u00107J\u0011\u0010\u0081\u0001\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0002\u0010FJ\f\u0010\u0082\u0001\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0012\u0010\u0083\u0001\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010\u0012HÆ\u0003J\u0011\u0010\u0084\u0001\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0002\u0010FJ\u0011\u0010\u0085\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u00107J\u0011\u0010\u0086\u0001\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0002\u0010FJ\u0011\u0010\u0087\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u00107J\u0011\u0010\u0088\u0001\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0002\u0010FJ\f\u0010\u0089\u0001\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\f\u0010\u008a\u0001\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0011\u0010\u008b\u0001\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0002\u0010FJ\u0011\u0010\u008c\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u00107J\u0011\u0010\u008d\u0001\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0002\u0010FJ\f\u0010\u008e\u0001\u001a\u0004\u0018\u000102HÆ\u0003J\u0011\u0010\u008f\u0001\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0002\u0010FJð\u0003\u0010\u0090\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00122\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u00062\u0010\b\u0002\u0010%\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010\u00122\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010.\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010/\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u00100\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u00101\u001a\u0004\u0018\u0001022\n\b\u0002\u00103\u001a\u0004\u0018\u00010\u0010HÆ\u0001¢\u0006\u0003\u0010\u0091\u0001J\u0015\u0010\u0092\u0001\u001a\u00020\u00102\t\u0010\u0093\u0001\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\n\u0010\u0094\u0001\u001a\u00020\u0003HÖ\u0001J\n\u0010\u0095\u0001\u001a\u00020\u0006HÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u00108\u001a\u0004\b6\u00107R\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u00108\u001a\u0004\b9\u00107R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b:\u0010;R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b<\u0010;R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b=\u0010;R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b>\u0010;R\u001a\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u00108\u001a\u0004\b?\u00107R\u001a\u0010\u000b\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010B\u001a\u0004\b@\u0010AR\u0018\u0010\r\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bC\u0010;R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bD\u0010;R\u001a\u0010\u000f\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010G\u001a\u0004\bE\u0010FR\u001e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bH\u0010IR\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bJ\u0010KR\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00178\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bL\u0010MR\u001a\u0010\u0018\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010G\u001a\u0004\bN\u0010FR\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bO\u0010;R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bP\u0010;R\u001a\u0010\u001b\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010G\u001a\u0004\bQ\u0010FR\u001a\u0010\u001c\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010G\u001a\u0004\bR\u0010FR\u001a\u0010\u001d\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010G\u001a\u0004\bS\u0010FR\u001a\u0010\u001e\u001a\u0004\u0018\u00010\u001f8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010V\u001a\u0004\bT\u0010UR\u001a\u0010 \u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u00108\u001a\u0004\bW\u00107R\u001a\u0010!\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u00108\u001a\u0004\bX\u00107R\u001a\u0010\"\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u00108\u001a\u0004\bY\u00107R\u001a\u0010#\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010G\u001a\u0004\bZ\u0010FR\u0018\u0010$\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b[\u0010;R\u001e\u0010%\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\\\u0010IR\u001a\u0010'\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010G\u001a\u0004\b]\u0010FR\u001a\u0010(\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u00108\u001a\u0004\b^\u00107R\u001a\u0010)\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010G\u001a\u0004\b_\u0010FR\u001a\u0010*\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u00108\u001a\u0004\b`\u00107R\u001a\u0010+\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010G\u001a\u0004\ba\u0010FR\u0018\u0010,\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bb\u0010;R\u0018\u0010-\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bc\u0010;R\u001a\u0010.\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010G\u001a\u0004\bd\u0010FR\u001a\u0010/\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u00108\u001a\u0004\be\u00107R\u001a\u00100\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010G\u001a\u0004\bf\u0010FR\u0018\u00101\u001a\u0004\u0018\u0001028\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bg\u0010hR\u001a\u00103\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010G\u001a\u0004\b3\u0010F¨\u0006\u0096\u0001"}, d2 = {"Lpro/xworld/app/net/bean/GlobalConfig;", "", "awardBuildCnt", "", "usageReportDays", "productPath", "", "facebookPath", "zaloPath", "mediaImg", "usageStatsDays", "refreshUsageSecs", "", "propStoreUrl", "rcmdEntranceUrl", v2.SMARTLOOK, "", "storeBanner", "", "Lpro/xworld/app/net/bean/StoreBanner;", FirebaseAnalytics.Param.CURRENCY, "Lpro/xworld/app/net/bean/Currency;", "walletSwitcher", "Lpro/xworld/app/net/bean/WalletSwitcher;", "mpetFlowicon", "mpetPath", "mpetDescPath", "communityTabToggle", "communityRevernueRankToggle", "inviteTabToggle", "minOnlineAssetsForBackup", "", "afReportTimes", "notificationDay", "notificationDelay", "web3CampToggle", "telegramBot", "homeTopRight", "Lpro/xworld/app/net/bean/HomeTopRight;", "followEntrance", "inviteModule", "checkQm", "loginVerifyLevel", "timeoutUpdate", "createUrl", "txUrl", "aiAgentToggle", "homeVersion", "showAgent", "panelEntry", "Lpro/xworld/app/net/bean/PanelEntry;", "isFromAdviser", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/List;Lpro/xworld/app/net/bean/Currency;Lpro/xworld/app/net/bean/WalletSwitcher;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Float;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;Lpro/xworld/app/net/bean/PanelEntry;Ljava/lang/Boolean;)V", "getAwardBuildCnt", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getUsageReportDays", "getProductPath", "()Ljava/lang/String;", "getFacebookPath", "getZaloPath", "getMediaImg", "getUsageStatsDays", "getRefreshUsageSecs", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getPropStoreUrl", "getRcmdEntranceUrl", "getSmartlook", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getStoreBanner", "()Ljava/util/List;", "getCurrency", "()Lpro/xworld/app/net/bean/Currency;", "getWalletSwitcher", "()Lpro/xworld/app/net/bean/WalletSwitcher;", "getMpetFlowicon", "getMpetPath", "getMpetDescPath", "getCommunityTabToggle", "getCommunityRevernueRankToggle", "getInviteTabToggle", "getMinOnlineAssetsForBackup", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getAfReportTimes", "getNotificationDay", "getNotificationDelay", "getWeb3CampToggle", "getTelegramBot", "getHomeTopRight", "getFollowEntrance", "getInviteModule", "getCheckQm", "getLoginVerifyLevel", "getTimeoutUpdate", "getCreateUrl", "getTxUrl", "getAiAgentToggle", "getHomeVersion", "getShowAgent", "getPanelEntry", "()Lpro/xworld/app/net/bean/PanelEntry;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component30", "component31", "component32", "component33", "component34", "component35", "component36", "component37", "component38", "component39", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/List;Lpro/xworld/app/net/bean/Currency;Lpro/xworld/app/net/bean/WalletSwitcher;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Float;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;Lpro/xworld/app/net/bean/PanelEntry;Ljava/lang/Boolean;)Lpro/xworld/app/net/bean/GlobalConfig;", "equals", "other", "hashCode", "toString", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class GlobalConfig {

    @SerializedName("af_report_times")
    private final Integer afReportTimes;

    @SerializedName("aiagent_toggle")
    private final Boolean aiAgentToggle;

    @SerializedName("create_wallet_award_build_cnt")
    private final Integer awardBuildCnt;

    @SerializedName("check_qm_v2")
    private final Boolean checkQm;

    @SerializedName("community_revernue_rank_toggle")
    private final Boolean communityRevernueRankToggle;

    @SerializedName("community_tab_toggle")
    private final Boolean communityTabToggle;

    @SerializedName("create_wallet_logo")
    private final String createUrl;

    @SerializedName(FirebaseAnalytics.Param.CURRENCY)
    private final Currency currency;

    @SerializedName(AccessToken.DEFAULT_GRAPH_DOMAIN)
    private final String facebookPath;

    @SerializedName(v2.FOLLOW_ENTRANCE)
    private final Boolean followEntrance;

    @SerializedName(v2.HOME_TOP_RIGHT)
    private final List<HomeTopRight> homeTopRight;

    @SerializedName(v2.HOME_VERSION)
    private final Integer homeVersion;

    @SerializedName(v2.INVITE_MODULE)
    private final Integer inviteModule;

    @SerializedName("invite_tab_toggle")
    private final Boolean inviteTabToggle;

    @SerializedName("is_from_adviser")
    private final Boolean isFromAdviser;

    @SerializedName(v2.LOGIN_VERIFY_LEVEL)
    private final Integer loginVerifyLevel;

    @SerializedName("media_img")
    private final String mediaImg;

    @SerializedName(v2.MIN_ONLINE_ASSETS_FOR_BACKUP)
    private final Float minOnlineAssetsForBackup;

    @SerializedName("mpet_desc_url")
    private final String mpetDescPath;

    @SerializedName("mpet_flowicon")
    private final Boolean mpetFlowicon;

    @SerializedName("mpet_url")
    private final String mpetPath;

    @SerializedName("notification_day")
    private final Integer notificationDay;

    @SerializedName("notification_delay")
    private final Integer notificationDelay;

    @SerializedName("panel_entry")
    private final PanelEntry panelEntry;

    @SerializedName("product_path")
    private final String productPath;

    @SerializedName("propstore_url")
    private final String propStoreUrl;

    @SerializedName("rcmd_entrance")
    private final String rcmdEntranceUrl;

    @SerializedName("miner_refresh_app_usage_secs")
    private final Long refreshUsageSecs;

    @SerializedName("show_agent")
    private final Boolean showAgent;

    @SerializedName(v2.SMARTLOOK)
    private final Boolean smartlook;

    @SerializedName("xbgame_store_banner")
    private final List<StoreBanner> storeBanner;

    @SerializedName("tg_login_bot")
    private final String telegramBot;

    @SerializedName("timeout_update")
    private final Boolean timeoutUpdate;

    @SerializedName("withdraw_logo")
    private final String txUrl;

    @SerializedName("usage_report_days")
    private final Integer usageReportDays;

    @SerializedName(v2.USAGE_STATS_DAYS)
    private final Integer usageStatsDays;

    @SerializedName("wallet_switcher")
    private final WalletSwitcher walletSwitcher;

    @SerializedName("web3_camp_toggle")
    private final Boolean web3CampToggle;

    @SerializedName("zalo")
    private final String zaloPath;

    public GlobalConfig(Integer num, Integer num2, String str, String str2, String str3, String str4, Integer num3, Long l10, String str5, String str6, Boolean bool, List<StoreBanner> list, Currency currency, WalletSwitcher walletSwitcher, Boolean bool2, String str7, String str8, Boolean bool3, Boolean bool4, Boolean bool5, Float f10, Integer num4, Integer num5, Integer num6, Boolean bool6, String str9, List<HomeTopRight> list2, Boolean bool7, Integer num7, Boolean bool8, Integer num8, Boolean bool9, String str10, String str11, Boolean bool10, Integer num9, Boolean bool11, PanelEntry panelEntry, Boolean bool12) {
        this.awardBuildCnt = num;
        this.usageReportDays = num2;
        this.productPath = str;
        this.facebookPath = str2;
        this.zaloPath = str3;
        this.mediaImg = str4;
        this.usageStatsDays = num3;
        this.refreshUsageSecs = l10;
        this.propStoreUrl = str5;
        this.rcmdEntranceUrl = str6;
        this.smartlook = bool;
        this.storeBanner = list;
        this.currency = currency;
        this.walletSwitcher = walletSwitcher;
        this.mpetFlowicon = bool2;
        this.mpetPath = str7;
        this.mpetDescPath = str8;
        this.communityTabToggle = bool3;
        this.communityRevernueRankToggle = bool4;
        this.inviteTabToggle = bool5;
        this.minOnlineAssetsForBackup = f10;
        this.afReportTimes = num4;
        this.notificationDay = num5;
        this.notificationDelay = num6;
        this.web3CampToggle = bool6;
        this.telegramBot = str9;
        this.homeTopRight = list2;
        this.followEntrance = bool7;
        this.inviteModule = num7;
        this.checkQm = bool8;
        this.loginVerifyLevel = num8;
        this.timeoutUpdate = bool9;
        this.createUrl = str10;
        this.txUrl = str11;
        this.aiAgentToggle = bool10;
        this.homeVersion = num9;
        this.showAgent = bool11;
        this.panelEntry = panelEntry;
        this.isFromAdviser = bool12;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GlobalConfig copy$default(GlobalConfig globalConfig, Integer num, Integer num2, String str, String str2, String str3, String str4, Integer num3, Long l10, String str5, String str6, Boolean bool, List list, Currency currency, WalletSwitcher walletSwitcher, Boolean bool2, String str7, String str8, Boolean bool3, Boolean bool4, Boolean bool5, Float f10, Integer num4, Integer num5, Integer num6, Boolean bool6, String str9, List list2, Boolean bool7, Integer num7, Boolean bool8, Integer num8, Boolean bool9, String str10, String str11, Boolean bool10, Integer num9, Boolean bool11, PanelEntry panelEntry, Boolean bool12, int i10, int i11, Object obj) {
        Boolean bool13;
        PanelEntry panelEntry2;
        Integer num10;
        Integer num11;
        Boolean bool14;
        String str12;
        List list3;
        Boolean bool15;
        Integer num12;
        Boolean bool16;
        Integer num13;
        Boolean bool17;
        String str13;
        String str14;
        Boolean bool18;
        Integer num14;
        Boolean bool19;
        Boolean bool20;
        Long l11;
        String str15;
        String str16;
        Boolean bool21;
        List list4;
        Currency currency2;
        WalletSwitcher walletSwitcher2;
        String str17;
        String str18;
        Boolean bool22;
        Boolean bool23;
        Boolean bool24;
        Float f11;
        Integer num15;
        Integer num16;
        String str19;
        String str20;
        String str21;
        String str22;
        Integer num17;
        Integer num18 = (i10 & 1) != 0 ? globalConfig.awardBuildCnt : num;
        Integer num19 = (i10 & 2) != 0 ? globalConfig.usageReportDays : num2;
        String str23 = (i10 & 4) != 0 ? globalConfig.productPath : str;
        String str24 = (i10 & 8) != 0 ? globalConfig.facebookPath : str2;
        String str25 = (i10 & 16) != 0 ? globalConfig.zaloPath : str3;
        String str26 = (i10 & 32) != 0 ? globalConfig.mediaImg : str4;
        Integer num20 = (i10 & 64) != 0 ? globalConfig.usageStatsDays : num3;
        Long l12 = (i10 & 128) != 0 ? globalConfig.refreshUsageSecs : l10;
        String str27 = (i10 & 256) != 0 ? globalConfig.propStoreUrl : str5;
        String str28 = (i10 & 512) != 0 ? globalConfig.rcmdEntranceUrl : str6;
        Boolean bool25 = (i10 & 1024) != 0 ? globalConfig.smartlook : bool;
        List list5 = (i10 & 2048) != 0 ? globalConfig.storeBanner : list;
        Currency currency3 = (i10 & 4096) != 0 ? globalConfig.currency : currency;
        WalletSwitcher walletSwitcher3 = (i10 & 8192) != 0 ? globalConfig.walletSwitcher : walletSwitcher;
        Integer num21 = num18;
        Boolean bool26 = (i10 & 16384) != 0 ? globalConfig.mpetFlowicon : bool2;
        String str29 = (i10 & 32768) != 0 ? globalConfig.mpetPath : str7;
        String str30 = (i10 & 65536) != 0 ? globalConfig.mpetDescPath : str8;
        Boolean bool27 = (i10 & 131072) != 0 ? globalConfig.communityTabToggle : bool3;
        Boolean bool28 = (i10 & 262144) != 0 ? globalConfig.communityRevernueRankToggle : bool4;
        Boolean bool29 = (i10 & 524288) != 0 ? globalConfig.inviteTabToggle : bool5;
        Float f12 = (i10 & 1048576) != 0 ? globalConfig.minOnlineAssetsForBackup : f10;
        Integer num22 = (i10 & 2097152) != 0 ? globalConfig.afReportTimes : num4;
        Integer num23 = (i10 & b.TYPE_WINDOWS_CHANGED) != 0 ? globalConfig.notificationDay : num5;
        Integer num24 = (i10 & 8388608) != 0 ? globalConfig.notificationDelay : num6;
        Boolean bool30 = (i10 & 16777216) != 0 ? globalConfig.web3CampToggle : bool6;
        String str31 = (i10 & MediaHttpDownloader.MAXIMUM_CHUNK_SIZE) != 0 ? globalConfig.telegramBot : str9;
        List list6 = (i10 & b.TYPE_VIEW_TARGETED_BY_SCROLL) != 0 ? globalConfig.homeTopRight : list2;
        Boolean bool31 = (i10 & 134217728) != 0 ? globalConfig.followEntrance : bool7;
        Integer num25 = (i10 & SQLiteDatabase.CREATE_IF_NECESSARY) != 0 ? globalConfig.inviteModule : num7;
        Boolean bool32 = (i10 & SQLiteDatabase.ENABLE_WRITE_AHEAD_LOGGING) != 0 ? globalConfig.checkQm : bool8;
        Integer num26 = (i10 & 1073741824) != 0 ? globalConfig.loginVerifyLevel : num8;
        Boolean bool33 = (i10 & Integer.MIN_VALUE) != 0 ? globalConfig.timeoutUpdate : bool9;
        String str32 = (i11 & 1) != 0 ? globalConfig.createUrl : str10;
        String str33 = (i11 & 2) != 0 ? globalConfig.txUrl : str11;
        Boolean bool34 = (i11 & 4) != 0 ? globalConfig.aiAgentToggle : bool10;
        Integer num27 = (i11 & 8) != 0 ? globalConfig.homeVersion : num9;
        Boolean bool35 = (i11 & 16) != 0 ? globalConfig.showAgent : bool11;
        PanelEntry panelEntry3 = (i11 & 32) != 0 ? globalConfig.panelEntry : panelEntry;
        if ((i11 & 64) != 0) {
            panelEntry2 = panelEntry3;
            bool13 = globalConfig.isFromAdviser;
            num11 = num24;
            bool14 = bool30;
            str12 = str31;
            list3 = list6;
            bool15 = bool31;
            num12 = num25;
            bool16 = bool32;
            num13 = num26;
            bool17 = bool33;
            str13 = str32;
            str14 = str33;
            bool18 = bool34;
            num14 = num27;
            bool19 = bool35;
            bool20 = bool26;
            str15 = str27;
            str16 = str28;
            bool21 = bool25;
            list4 = list5;
            currency2 = currency3;
            walletSwitcher2 = walletSwitcher3;
            str17 = str29;
            str18 = str30;
            bool22 = bool27;
            bool23 = bool28;
            bool24 = bool29;
            f11 = f12;
            num15 = num22;
            num10 = num23;
            num16 = num19;
            str19 = str23;
            str20 = str24;
            str21 = str25;
            str22 = str26;
            num17 = num20;
            l11 = l12;
        } else {
            bool13 = bool12;
            panelEntry2 = panelEntry3;
            num10 = num23;
            num11 = num24;
            bool14 = bool30;
            str12 = str31;
            list3 = list6;
            bool15 = bool31;
            num12 = num25;
            bool16 = bool32;
            num13 = num26;
            bool17 = bool33;
            str13 = str32;
            str14 = str33;
            bool18 = bool34;
            num14 = num27;
            bool19 = bool35;
            bool20 = bool26;
            l11 = l12;
            str15 = str27;
            str16 = str28;
            bool21 = bool25;
            list4 = list5;
            currency2 = currency3;
            walletSwitcher2 = walletSwitcher3;
            str17 = str29;
            str18 = str30;
            bool22 = bool27;
            bool23 = bool28;
            bool24 = bool29;
            f11 = f12;
            num15 = num22;
            num16 = num19;
            str19 = str23;
            str20 = str24;
            str21 = str25;
            str22 = str26;
            num17 = num20;
        }
        return globalConfig.copy(num21, num16, str19, str20, str21, str22, num17, l11, str15, str16, bool21, list4, currency2, walletSwitcher2, bool20, str17, str18, bool22, bool23, bool24, f11, num15, num10, num11, bool14, str12, list3, bool15, num12, bool16, num13, bool17, str13, str14, bool18, num14, bool19, panelEntry2, bool13);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getAwardBuildCnt() {
        return this.awardBuildCnt;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getRcmdEntranceUrl() {
        return this.rcmdEntranceUrl;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Boolean getSmartlook() {
        return this.smartlook;
    }

    public final List<StoreBanner> component12() {
        return this.storeBanner;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Currency getCurrency() {
        return this.currency;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final WalletSwitcher getWalletSwitcher() {
        return this.walletSwitcher;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final Boolean getMpetFlowicon() {
        return this.mpetFlowicon;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getMpetPath() {
        return this.mpetPath;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getMpetDescPath() {
        return this.mpetDescPath;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final Boolean getCommunityTabToggle() {
        return this.communityTabToggle;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final Boolean getCommunityRevernueRankToggle() {
        return this.communityRevernueRankToggle;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getUsageReportDays() {
        return this.usageReportDays;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final Boolean getInviteTabToggle() {
        return this.inviteTabToggle;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final Float getMinOnlineAssetsForBackup() {
        return this.minOnlineAssetsForBackup;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final Integer getAfReportTimes() {
        return this.afReportTimes;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final Integer getNotificationDay() {
        return this.notificationDay;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final Integer getNotificationDelay() {
        return this.notificationDelay;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final Boolean getWeb3CampToggle() {
        return this.web3CampToggle;
    }

    /* JADX INFO: renamed from: component26, reason: from getter */
    public final String getTelegramBot() {
        return this.telegramBot;
    }

    public final List<HomeTopRight> component27() {
        return this.homeTopRight;
    }

    /* JADX INFO: renamed from: component28, reason: from getter */
    public final Boolean getFollowEntrance() {
        return this.followEntrance;
    }

    /* JADX INFO: renamed from: component29, reason: from getter */
    public final Integer getInviteModule() {
        return this.inviteModule;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getProductPath() {
        return this.productPath;
    }

    /* JADX INFO: renamed from: component30, reason: from getter */
    public final Boolean getCheckQm() {
        return this.checkQm;
    }

    /* JADX INFO: renamed from: component31, reason: from getter */
    public final Integer getLoginVerifyLevel() {
        return this.loginVerifyLevel;
    }

    /* JADX INFO: renamed from: component32, reason: from getter */
    public final Boolean getTimeoutUpdate() {
        return this.timeoutUpdate;
    }

    /* JADX INFO: renamed from: component33, reason: from getter */
    public final String getCreateUrl() {
        return this.createUrl;
    }

    /* JADX INFO: renamed from: component34, reason: from getter */
    public final String getTxUrl() {
        return this.txUrl;
    }

    /* JADX INFO: renamed from: component35, reason: from getter */
    public final Boolean getAiAgentToggle() {
        return this.aiAgentToggle;
    }

    /* JADX INFO: renamed from: component36, reason: from getter */
    public final Integer getHomeVersion() {
        return this.homeVersion;
    }

    /* JADX INFO: renamed from: component37, reason: from getter */
    public final Boolean getShowAgent() {
        return this.showAgent;
    }

    /* JADX INFO: renamed from: component38, reason: from getter */
    public final PanelEntry getPanelEntry() {
        return this.panelEntry;
    }

    /* JADX INFO: renamed from: component39, reason: from getter */
    public final Boolean getIsFromAdviser() {
        return this.isFromAdviser;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getFacebookPath() {
        return this.facebookPath;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getZaloPath() {
        return this.zaloPath;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getMediaImg() {
        return this.mediaImg;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Integer getUsageStatsDays() {
        return this.usageStatsDays;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Long getRefreshUsageSecs() {
        return this.refreshUsageSecs;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getPropStoreUrl() {
        return this.propStoreUrl;
    }

    @NotNull
    public final GlobalConfig copy(Integer awardBuildCnt, Integer usageReportDays, String productPath, String facebookPath, String zaloPath, String mediaImg, Integer usageStatsDays, Long refreshUsageSecs, String propStoreUrl, String rcmdEntranceUrl, Boolean smartlook, List<StoreBanner> storeBanner, Currency currency, WalletSwitcher walletSwitcher, Boolean mpetFlowicon, String mpetPath, String mpetDescPath, Boolean communityTabToggle, Boolean communityRevernueRankToggle, Boolean inviteTabToggle, Float minOnlineAssetsForBackup, Integer afReportTimes, Integer notificationDay, Integer notificationDelay, Boolean web3CampToggle, String telegramBot, List<HomeTopRight> homeTopRight, Boolean followEntrance, Integer inviteModule, Boolean checkQm, Integer loginVerifyLevel, Boolean timeoutUpdate, String createUrl, String txUrl, Boolean aiAgentToggle, Integer homeVersion, Boolean showAgent, PanelEntry panelEntry, Boolean isFromAdviser) {
        return new GlobalConfig(awardBuildCnt, usageReportDays, productPath, facebookPath, zaloPath, mediaImg, usageStatsDays, refreshUsageSecs, propStoreUrl, rcmdEntranceUrl, smartlook, storeBanner, currency, walletSwitcher, mpetFlowicon, mpetPath, mpetDescPath, communityTabToggle, communityRevernueRankToggle, inviteTabToggle, minOnlineAssetsForBackup, afReportTimes, notificationDay, notificationDelay, web3CampToggle, telegramBot, homeTopRight, followEntrance, inviteModule, checkQm, loginVerifyLevel, timeoutUpdate, createUrl, txUrl, aiAgentToggle, homeVersion, showAgent, panelEntry, isFromAdviser);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GlobalConfig)) {
            return false;
        }
        GlobalConfig globalConfig = (GlobalConfig) other;
        return Intrinsics.areEqual(this.awardBuildCnt, globalConfig.awardBuildCnt) && Intrinsics.areEqual(this.usageReportDays, globalConfig.usageReportDays) && Intrinsics.areEqual(this.productPath, globalConfig.productPath) && Intrinsics.areEqual(this.facebookPath, globalConfig.facebookPath) && Intrinsics.areEqual(this.zaloPath, globalConfig.zaloPath) && Intrinsics.areEqual(this.mediaImg, globalConfig.mediaImg) && Intrinsics.areEqual(this.usageStatsDays, globalConfig.usageStatsDays) && Intrinsics.areEqual(this.refreshUsageSecs, globalConfig.refreshUsageSecs) && Intrinsics.areEqual(this.propStoreUrl, globalConfig.propStoreUrl) && Intrinsics.areEqual(this.rcmdEntranceUrl, globalConfig.rcmdEntranceUrl) && Intrinsics.areEqual(this.smartlook, globalConfig.smartlook) && Intrinsics.areEqual(this.storeBanner, globalConfig.storeBanner) && Intrinsics.areEqual(this.currency, globalConfig.currency) && Intrinsics.areEqual(this.walletSwitcher, globalConfig.walletSwitcher) && Intrinsics.areEqual(this.mpetFlowicon, globalConfig.mpetFlowicon) && Intrinsics.areEqual(this.mpetPath, globalConfig.mpetPath) && Intrinsics.areEqual(this.mpetDescPath, globalConfig.mpetDescPath) && Intrinsics.areEqual(this.communityTabToggle, globalConfig.communityTabToggle) && Intrinsics.areEqual(this.communityRevernueRankToggle, globalConfig.communityRevernueRankToggle) && Intrinsics.areEqual(this.inviteTabToggle, globalConfig.inviteTabToggle) && Intrinsics.areEqual((Object) this.minOnlineAssetsForBackup, (Object) globalConfig.minOnlineAssetsForBackup) && Intrinsics.areEqual(this.afReportTimes, globalConfig.afReportTimes) && Intrinsics.areEqual(this.notificationDay, globalConfig.notificationDay) && Intrinsics.areEqual(this.notificationDelay, globalConfig.notificationDelay) && Intrinsics.areEqual(this.web3CampToggle, globalConfig.web3CampToggle) && Intrinsics.areEqual(this.telegramBot, globalConfig.telegramBot) && Intrinsics.areEqual(this.homeTopRight, globalConfig.homeTopRight) && Intrinsics.areEqual(this.followEntrance, globalConfig.followEntrance) && Intrinsics.areEqual(this.inviteModule, globalConfig.inviteModule) && Intrinsics.areEqual(this.checkQm, globalConfig.checkQm) && Intrinsics.areEqual(this.loginVerifyLevel, globalConfig.loginVerifyLevel) && Intrinsics.areEqual(this.timeoutUpdate, globalConfig.timeoutUpdate) && Intrinsics.areEqual(this.createUrl, globalConfig.createUrl) && Intrinsics.areEqual(this.txUrl, globalConfig.txUrl) && Intrinsics.areEqual(this.aiAgentToggle, globalConfig.aiAgentToggle) && Intrinsics.areEqual(this.homeVersion, globalConfig.homeVersion) && Intrinsics.areEqual(this.showAgent, globalConfig.showAgent) && Intrinsics.areEqual(this.panelEntry, globalConfig.panelEntry) && Intrinsics.areEqual(this.isFromAdviser, globalConfig.isFromAdviser);
    }

    public final Integer getAfReportTimes() {
        return this.afReportTimes;
    }

    public final Boolean getAiAgentToggle() {
        return this.aiAgentToggle;
    }

    public final Integer getAwardBuildCnt() {
        return this.awardBuildCnt;
    }

    public final Boolean getCheckQm() {
        return this.checkQm;
    }

    public final Boolean getCommunityRevernueRankToggle() {
        return this.communityRevernueRankToggle;
    }

    public final Boolean getCommunityTabToggle() {
        return this.communityTabToggle;
    }

    public final String getCreateUrl() {
        return this.createUrl;
    }

    public final Currency getCurrency() {
        return this.currency;
    }

    public final String getFacebookPath() {
        return this.facebookPath;
    }

    public final Boolean getFollowEntrance() {
        return this.followEntrance;
    }

    public final List<HomeTopRight> getHomeTopRight() {
        return this.homeTopRight;
    }

    public final Integer getHomeVersion() {
        return this.homeVersion;
    }

    public final Integer getInviteModule() {
        return this.inviteModule;
    }

    public final Boolean getInviteTabToggle() {
        return this.inviteTabToggle;
    }

    public final Integer getLoginVerifyLevel() {
        return this.loginVerifyLevel;
    }

    public final String getMediaImg() {
        return this.mediaImg;
    }

    public final Float getMinOnlineAssetsForBackup() {
        return this.minOnlineAssetsForBackup;
    }

    public final String getMpetDescPath() {
        return this.mpetDescPath;
    }

    public final Boolean getMpetFlowicon() {
        return this.mpetFlowicon;
    }

    public final String getMpetPath() {
        return this.mpetPath;
    }

    public final Integer getNotificationDay() {
        return this.notificationDay;
    }

    public final Integer getNotificationDelay() {
        return this.notificationDelay;
    }

    public final PanelEntry getPanelEntry() {
        return this.panelEntry;
    }

    public final String getProductPath() {
        return this.productPath;
    }

    public final String getPropStoreUrl() {
        return this.propStoreUrl;
    }

    public final String getRcmdEntranceUrl() {
        return this.rcmdEntranceUrl;
    }

    public final Long getRefreshUsageSecs() {
        return this.refreshUsageSecs;
    }

    public final Boolean getShowAgent() {
        return this.showAgent;
    }

    public final Boolean getSmartlook() {
        return this.smartlook;
    }

    public final List<StoreBanner> getStoreBanner() {
        return this.storeBanner;
    }

    public final String getTelegramBot() {
        return this.telegramBot;
    }

    public final Boolean getTimeoutUpdate() {
        return this.timeoutUpdate;
    }

    public final String getTxUrl() {
        return this.txUrl;
    }

    public final Integer getUsageReportDays() {
        return this.usageReportDays;
    }

    public final Integer getUsageStatsDays() {
        return this.usageStatsDays;
    }

    public final WalletSwitcher getWalletSwitcher() {
        return this.walletSwitcher;
    }

    public final Boolean getWeb3CampToggle() {
        return this.web3CampToggle;
    }

    public final String getZaloPath() {
        return this.zaloPath;
    }

    public int hashCode() {
        Integer num = this.awardBuildCnt;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.usageReportDays;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.productPath;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.facebookPath;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.zaloPath;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.mediaImg;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num3 = this.usageStatsDays;
        int iHashCode7 = (iHashCode6 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Long l10 = this.refreshUsageSecs;
        int iHashCode8 = (iHashCode7 + (l10 == null ? 0 : l10.hashCode())) * 31;
        String str5 = this.propStoreUrl;
        int iHashCode9 = (iHashCode8 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.rcmdEntranceUrl;
        int iHashCode10 = (iHashCode9 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Boolean bool = this.smartlook;
        int iHashCode11 = (iHashCode10 + (bool == null ? 0 : bool.hashCode())) * 31;
        List<StoreBanner> list = this.storeBanner;
        int iHashCode12 = (iHashCode11 + (list == null ? 0 : list.hashCode())) * 31;
        Currency currency = this.currency;
        int iHashCode13 = (iHashCode12 + (currency == null ? 0 : currency.hashCode())) * 31;
        WalletSwitcher walletSwitcher = this.walletSwitcher;
        int iHashCode14 = (iHashCode13 + (walletSwitcher == null ? 0 : walletSwitcher.hashCode())) * 31;
        Boolean bool2 = this.mpetFlowicon;
        int iHashCode15 = (iHashCode14 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str7 = this.mpetPath;
        int iHashCode16 = (iHashCode15 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.mpetDescPath;
        int iHashCode17 = (iHashCode16 + (str8 == null ? 0 : str8.hashCode())) * 31;
        Boolean bool3 = this.communityTabToggle;
        int iHashCode18 = (iHashCode17 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.communityRevernueRankToggle;
        int iHashCode19 = (iHashCode18 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        Boolean bool5 = this.inviteTabToggle;
        int iHashCode20 = (iHashCode19 + (bool5 == null ? 0 : bool5.hashCode())) * 31;
        Float f10 = this.minOnlineAssetsForBackup;
        int iHashCode21 = (iHashCode20 + (f10 == null ? 0 : f10.hashCode())) * 31;
        Integer num4 = this.afReportTimes;
        int iHashCode22 = (iHashCode21 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.notificationDay;
        int iHashCode23 = (iHashCode22 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.notificationDelay;
        int iHashCode24 = (iHashCode23 + (num6 == null ? 0 : num6.hashCode())) * 31;
        Boolean bool6 = this.web3CampToggle;
        int iHashCode25 = (iHashCode24 + (bool6 == null ? 0 : bool6.hashCode())) * 31;
        String str9 = this.telegramBot;
        int iHashCode26 = (iHashCode25 + (str9 == null ? 0 : str9.hashCode())) * 31;
        List<HomeTopRight> list2 = this.homeTopRight;
        int iHashCode27 = (iHashCode26 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Boolean bool7 = this.followEntrance;
        int iHashCode28 = (iHashCode27 + (bool7 == null ? 0 : bool7.hashCode())) * 31;
        Integer num7 = this.inviteModule;
        int iHashCode29 = (iHashCode28 + (num7 == null ? 0 : num7.hashCode())) * 31;
        Boolean bool8 = this.checkQm;
        int iHashCode30 = (iHashCode29 + (bool8 == null ? 0 : bool8.hashCode())) * 31;
        Integer num8 = this.loginVerifyLevel;
        int iHashCode31 = (iHashCode30 + (num8 == null ? 0 : num8.hashCode())) * 31;
        Boolean bool9 = this.timeoutUpdate;
        int iHashCode32 = (iHashCode31 + (bool9 == null ? 0 : bool9.hashCode())) * 31;
        String str10 = this.createUrl;
        int iHashCode33 = (iHashCode32 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.txUrl;
        int iHashCode34 = (iHashCode33 + (str11 == null ? 0 : str11.hashCode())) * 31;
        Boolean bool10 = this.aiAgentToggle;
        int iHashCode35 = (iHashCode34 + (bool10 == null ? 0 : bool10.hashCode())) * 31;
        Integer num9 = this.homeVersion;
        int iHashCode36 = (iHashCode35 + (num9 == null ? 0 : num9.hashCode())) * 31;
        Boolean bool11 = this.showAgent;
        int iHashCode37 = (iHashCode36 + (bool11 == null ? 0 : bool11.hashCode())) * 31;
        PanelEntry panelEntry = this.panelEntry;
        int iHashCode38 = (iHashCode37 + (panelEntry == null ? 0 : panelEntry.hashCode())) * 31;
        Boolean bool12 = this.isFromAdviser;
        return iHashCode38 + (bool12 != null ? bool12.hashCode() : 0);
    }

    public final Boolean isFromAdviser() {
        return this.isFromAdviser;
    }

    @NotNull
    public String toString() {
        return "GlobalConfig(awardBuildCnt=" + this.awardBuildCnt + ", usageReportDays=" + this.usageReportDays + ", productPath=" + this.productPath + ", facebookPath=" + this.facebookPath + ", zaloPath=" + this.zaloPath + ", mediaImg=" + this.mediaImg + ", usageStatsDays=" + this.usageStatsDays + ", refreshUsageSecs=" + this.refreshUsageSecs + ", propStoreUrl=" + this.propStoreUrl + ", rcmdEntranceUrl=" + this.rcmdEntranceUrl + ", smartlook=" + this.smartlook + ", storeBanner=" + this.storeBanner + ", currency=" + this.currency + ", walletSwitcher=" + this.walletSwitcher + ", mpetFlowicon=" + this.mpetFlowicon + ", mpetPath=" + this.mpetPath + ", mpetDescPath=" + this.mpetDescPath + ", communityTabToggle=" + this.communityTabToggle + ", communityRevernueRankToggle=" + this.communityRevernueRankToggle + ", inviteTabToggle=" + this.inviteTabToggle + ", minOnlineAssetsForBackup=" + this.minOnlineAssetsForBackup + ", afReportTimes=" + this.afReportTimes + ", notificationDay=" + this.notificationDay + ", notificationDelay=" + this.notificationDelay + ", web3CampToggle=" + this.web3CampToggle + ", telegramBot=" + this.telegramBot + ", homeTopRight=" + this.homeTopRight + ", followEntrance=" + this.followEntrance + ", inviteModule=" + this.inviteModule + ", checkQm=" + this.checkQm + ", loginVerifyLevel=" + this.loginVerifyLevel + ", timeoutUpdate=" + this.timeoutUpdate + ", createUrl=" + this.createUrl + ", txUrl=" + this.txUrl + ", aiAgentToggle=" + this.aiAgentToggle + ", homeVersion=" + this.homeVersion + ", showAgent=" + this.showAgent + ", panelEntry=" + this.panelEntry + ", isFromAdviser=" + this.isFromAdviser + ')';
    }
}
