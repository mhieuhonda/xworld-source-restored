package kotlin.time;

import com.facebook.internal.NativeProtocol;
import com.google.common.primitives.Longs;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.LongCompanionObject;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.e0;
import org.jetbrains.annotations.NotNull;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b,\b\u0087@\u0018\u0000 \u007f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0018B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tHÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u0010\u0010\u0012\u001a\u00020\u0000H\u0086\u0002¢\u0006\u0004\b\u0011\u0010\u0005J\u0018\u0010\u0015\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0000H\u0086\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0018\u0010\u001b\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0000H\u0086\u0002¢\u0006\u0004\b\u001a\u0010\u0014J\u0018\u0010\u001f\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u0006H\u0086\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0018\u0010\u001f\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020 H\u0086\u0002¢\u0006\u0004\b\u001d\u0010!J\u0018\u0010#\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u0006H\u0086\u0002¢\u0006\u0004\b\"\u0010\u001eJ\u0018\u0010#\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020 H\u0086\u0002¢\u0006\u0004\b\"\u0010!J\u0018\u0010#\u001a\u00020 2\u0006\u0010\n\u001a\u00020\u0000H\u0086\u0002¢\u0006\u0004\b$\u0010%J\u0017\u0010*\u001a\u00020\u00002\u0006\u0010'\u001a\u00020&H\u0000¢\u0006\u0004\b(\u0010)J\r\u0010,\u001a\u00020\u000b¢\u0006\u0004\b+\u0010\u000fJ\r\u0010.\u001a\u00020\u000b¢\u0006\u0004\b-\u0010\u000fJ\r\u00100\u001a\u00020\u000b¢\u0006\u0004\b/\u0010\u000fJ\r\u00102\u001a\u00020\u000b¢\u0006\u0004\b1\u0010\u000fJ\u0018\u00105\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\b3\u00104JR\u0010;\u001a\u00028\u0000\"\u0004\b\u0000\u001062*\u00108\u001a&\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00028\u000007H\u0086\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001¢\u0006\u0004\b9\u0010:JL\u0010;\u001a\u00028\u0000\"\u0004\b\u0000\u001062$\u00108\u001a \u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00028\u00000<H\u0086\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001¢\u0006\u0004\b9\u0010=JF\u0010;\u001a\u00028\u0000\"\u0004\b\u0000\u001062\u001e\u00108\u001a\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00028\u00000>H\u0086\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001¢\u0006\u0004\b9\u0010?J@\u0010;\u001a\u00028\u0000\"\u0004\b\u0000\u001062\u0018\u00108\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00028\u00000@H\u0086\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001¢\u0006\u0004\b9\u0010AJ\u0015\u0010D\u001a\u00020 2\u0006\u0010'\u001a\u00020&¢\u0006\u0004\bB\u0010CJ\u0015\u0010F\u001a\u00020\u00022\u0006\u0010'\u001a\u00020&¢\u0006\u0004\bE\u0010)J\u0015\u0010I\u001a\u00020\u00062\u0006\u0010'\u001a\u00020&¢\u0006\u0004\bG\u0010HJ\u000f\u0010M\u001a\u00020JH\u0016¢\u0006\u0004\bK\u0010LJ?\u0010U\u001a\u00020T*\u00060Nj\u0002`O2\u0006\u0010P\u001a\u00020\u00062\u0006\u0010Q\u001a\u00020\u00062\u0006\u0010R\u001a\u00020\u00062\u0006\u0010'\u001a\u00020J2\u0006\u0010S\u001a\u00020\u000bH\u0002¢\u0006\u0004\bU\u0010VJ\u001f\u0010M\u001a\u00020J2\u0006\u0010'\u001a\u00020&2\b\b\u0002\u0010W\u001a\u00020\u0006¢\u0006\u0004\bK\u0010XJ\r\u0010Z\u001a\u00020J¢\u0006\u0004\bY\u0010LR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010[R\u0014\u0010]\u001a\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\\\u0010\u0005R\u0014\u0010`\u001a\u00020&8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b^\u0010_R\u0011\u0010b\u001a\u00020\u00008F¢\u0006\u0006\u001a\u0004\ba\u0010\u0005R\u001a\u0010g\u001a\u00020\u00068@X\u0081\u0004¢\u0006\f\u0012\u0004\be\u0010f\u001a\u0004\bc\u0010dR\u001a\u0010j\u001a\u00020\u00068@X\u0081\u0004¢\u0006\f\u0012\u0004\bi\u0010f\u001a\u0004\bh\u0010dR\u001a\u0010m\u001a\u00020\u00068@X\u0081\u0004¢\u0006\f\u0012\u0004\bl\u0010f\u001a\u0004\bk\u0010dR\u001a\u0010p\u001a\u00020\u00068@X\u0081\u0004¢\u0006\f\u0012\u0004\bo\u0010f\u001a\u0004\bn\u0010dR\u0011\u0010r\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\bq\u0010\u0005R\u0011\u0010t\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\bs\u0010\u0005R\u0011\u0010v\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\bu\u0010\u0005R\u0011\u0010x\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\bw\u0010\u0005R\u0011\u0010z\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\by\u0010\u0005R\u0011\u0010|\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b{\u0010\u0005R\u0011\u0010~\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b}\u0010\u0005\u0088\u0001\u0003\u0092\u0001\u00020\u0002\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0080\u0001"}, d2 = {"Lkotlin/time/e;", "", "", "rawValue", "constructor-impl", "(J)J", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "f", "(J)Z", "e", "unaryMinus-UwyO8pc", "unaryMinus", "plus-LRDsOJo", "(JJ)J", "plus", "thisMillis", "otherNanos", "a", "(JJJ)J", "minus-LRDsOJo", "minus", "scale", "times-UwyO8pc", "(JI)J", "times", "", "(JD)J", "div-UwyO8pc", "div", "div-LRDsOJo", "(JJ)D", "Lkotlin/time/DurationUnit;", "unit", "truncateTo-UwyO8pc$kotlin_stdlib", "(JLkotlin/time/DurationUnit;)J", "truncateTo", "isNegative-impl", "isNegative", "isPositive-impl", "isPositive", "isInfinite-impl", "isInfinite", "isFinite-impl", "isFinite", "compareTo-LRDsOJo", "(JJ)I", "compareTo", o5.a.GPS_DIRECTION_TRUE, "Lkotlin/Function5;", NativeProtocol.WEB_DIALOG_ACTION, "toComponents-impl", "(JLub/p;)Ljava/lang/Object;", "toComponents", "Lkotlin/Function4;", "(JLub/o;)Ljava/lang/Object;", "Lkotlin/Function3;", "(JLub/n;)Ljava/lang/Object;", "Lkotlin/Function2;", "(JLkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "toDouble-impl", "(JLkotlin/time/DurationUnit;)D", "toDouble", "toLong-impl", "toLong", "toInt-impl", "(JLkotlin/time/DurationUnit;)I", "toInt", "", "toString-impl", "(J)Ljava/lang/String;", "toString", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "whole", "fractional", "fractionalSize", "isoZeroes", "", "b", "(JLjava/lang/StringBuilder;IIILjava/lang/String;Z)V", "decimals", "(JLkotlin/time/DurationUnit;I)Ljava/lang/String;", "toIsoString-impl", "toIsoString", "J", "d", "value", "c", "(J)Lkotlin/time/DurationUnit;", "storageUnit", "getAbsoluteValue-UwyO8pc", "absoluteValue", "getHoursComponent-impl", "(J)I", "getHoursComponent$annotations", "()V", "hoursComponent", "getMinutesComponent-impl", "getMinutesComponent$annotations", "minutesComponent", "getSecondsComponent-impl", "getSecondsComponent$annotations", "secondsComponent", "getNanosecondsComponent-impl", "getNanosecondsComponent$annotations", "nanosecondsComponent", "getInWholeDays-impl", "inWholeDays", "getInWholeHours-impl", "inWholeHours", "getInWholeMinutes-impl", "inWholeMinutes", "getInWholeSeconds-impl", "inWholeSeconds", "getInWholeMilliseconds-impl", "inWholeMilliseconds", "getInWholeMicroseconds-impl", "inWholeMicroseconds", "getInWholeNanoseconds-impl", "inWholeNanoseconds", "Companion", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDuration.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Duration.kt\nkotlin/time/Duration\n+ 2 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1062:1\n37#1:1063\n37#1:1064\n37#1:1065\n37#1:1066\n37#1:1067\n500#1:1068\n517#1:1076\n170#2,6:1069\n1#3:1075\n*S KotlinDebug\n*F\n+ 1 Duration.kt\nkotlin/time/Duration\n*L\n38#1:1063\n39#1:1064\n274#1:1065\n294#1:1066\n478#1:1067\n727#1:1068\n818#1:1076\n769#1:1069,6\n*E\n"})
public final class e implements Comparable<e> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f32583b = m5065constructorimpl(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final long f32584c = g.b(g.MAX_MILLIS);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final long f32585d = g.b(-4611686018427387903L);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public final long rawValue;

    /* JADX INFO: renamed from: kotlin.time.e$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0017\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\u000eJ\u0017\u0010\u0014\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0005\u001a\u00020\u000b¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0005\u001a\u00020\u000b¢\u0006\u0004\b\u0015\u0010\u0013R\u0017\u0010\u0017\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u001b\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u001c\u0010\u001aR\u001a\u0010\u001d\u001a\u00020\f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u0018\u001a\u0004\b\u001e\u0010\u001aR\u001f\u0010$\u001a\u00020\f*\u00020\u001f8Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b\"\u0010#\u001a\u0004\b \u0010!R\u001f\u0010$\u001a\u00020\f*\u00020%8Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b\"\u0010'\u001a\u0004\b \u0010&R\u001f\u0010$\u001a\u00020\f*\u00020\u00048Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b\"\u0010)\u001a\u0004\b \u0010(R\u001f\u0010,\u001a\u00020\f*\u00020\u001f8Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b+\u0010#\u001a\u0004\b*\u0010!R\u001f\u0010,\u001a\u00020\f*\u00020%8Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b+\u0010'\u001a\u0004\b*\u0010&R\u001f\u0010,\u001a\u00020\f*\u00020\u00048Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b+\u0010)\u001a\u0004\b*\u0010(R\u001f\u0010/\u001a\u00020\f*\u00020\u001f8Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b.\u0010#\u001a\u0004\b-\u0010!R\u001f\u0010/\u001a\u00020\f*\u00020%8Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b.\u0010'\u001a\u0004\b-\u0010&R\u001f\u0010/\u001a\u00020\f*\u00020\u00048Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b.\u0010)\u001a\u0004\b-\u0010(R\u001f\u00102\u001a\u00020\f*\u00020\u001f8Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b1\u0010#\u001a\u0004\b0\u0010!R\u001f\u00102\u001a\u00020\f*\u00020%8Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b1\u0010'\u001a\u0004\b0\u0010&R\u001f\u00102\u001a\u00020\f*\u00020\u00048Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b1\u0010)\u001a\u0004\b0\u0010(R\u001f\u00105\u001a\u00020\f*\u00020\u001f8Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b4\u0010#\u001a\u0004\b3\u0010!R\u001f\u00105\u001a\u00020\f*\u00020%8Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b4\u0010'\u001a\u0004\b3\u0010&R\u001f\u00105\u001a\u00020\f*\u00020\u00048Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b4\u0010)\u001a\u0004\b3\u0010(R\u001f\u00108\u001a\u00020\f*\u00020\u001f8Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b7\u0010#\u001a\u0004\b6\u0010!R\u001f\u00108\u001a\u00020\f*\u00020%8Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b7\u0010'\u001a\u0004\b6\u0010&R\u001f\u00108\u001a\u00020\f*\u00020\u00048Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b7\u0010)\u001a\u0004\b6\u0010(R\u001f\u0010;\u001a\u00020\f*\u00020\u001f8Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b:\u0010#\u001a\u0004\b9\u0010!R\u001f\u0010;\u001a\u00020\f*\u00020%8Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b:\u0010'\u001a\u0004\b9\u0010&R\u001f\u0010;\u001a\u00020\f*\u00020\u00048Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b:\u0010)\u001a\u0004\b9\u0010(¨\u0006<"}, d2 = {"Lkotlin/time/e$a;", "", "<init>", "()V", "", "value", "Lkotlin/time/DurationUnit;", "sourceUnit", "targetUnit", "convert", "(DLkotlin/time/DurationUnit;Lkotlin/time/DurationUnit;)D", "", "Lkotlin/time/e;", "parse-UwyO8pc", "(Ljava/lang/String;)J", "parse", "parseIsoString-UwyO8pc", "parseIsoString", "parseOrNull-FghU774", "(Ljava/lang/String;)Lkotlin/time/e;", "parseOrNull", "parseIsoStringOrNull-FghU774", "parseIsoStringOrNull", "ZERO", "J", "getZERO-UwyO8pc", "()J", "INFINITE", "getINFINITE-UwyO8pc", "NEG_INFINITE", "getNEG_INFINITE-UwyO8pc$kotlin_stdlib", "", "getNanoseconds-UwyO8pc", "(I)J", "getNanoseconds-UwyO8pc$annotations", "(I)V", "nanoseconds", "", "(J)J", "(J)V", "(D)J", "(D)V", "getMicroseconds-UwyO8pc", "getMicroseconds-UwyO8pc$annotations", "microseconds", "getMilliseconds-UwyO8pc", "getMilliseconds-UwyO8pc$annotations", "milliseconds", "getSeconds-UwyO8pc", "getSeconds-UwyO8pc$annotations", "seconds", "getMinutes-UwyO8pc", "getMinutes-UwyO8pc$annotations", "minutes", "getHours-UwyO8pc", "getHours-UwyO8pc$annotations", "hours", "getDays-UwyO8pc", "getDays-UwyO8pc$annotations", "days", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: getDays-UwyO8pc$annotations, reason: not valid java name */
        public static /* synthetic */ void m5107getDaysUwyO8pc$annotations(double d10) {
        }

        /* JADX INFO: renamed from: getHours-UwyO8pc$annotations, reason: not valid java name */
        public static /* synthetic */ void m5110getHoursUwyO8pc$annotations(double d10) {
        }

        /* JADX INFO: renamed from: getMicroseconds-UwyO8pc$annotations, reason: not valid java name */
        public static /* synthetic */ void m5113getMicrosecondsUwyO8pc$annotations(double d10) {
        }

        /* JADX INFO: renamed from: getMilliseconds-UwyO8pc$annotations, reason: not valid java name */
        public static /* synthetic */ void m5116getMillisecondsUwyO8pc$annotations(double d10) {
        }

        /* JADX INFO: renamed from: getMinutes-UwyO8pc$annotations, reason: not valid java name */
        public static /* synthetic */ void m5119getMinutesUwyO8pc$annotations(double d10) {
        }

        /* JADX INFO: renamed from: getNanoseconds-UwyO8pc$annotations, reason: not valid java name */
        public static /* synthetic */ void m5122getNanosecondsUwyO8pc$annotations(double d10) {
        }

        /* JADX INFO: renamed from: getSeconds-UwyO8pc$annotations, reason: not valid java name */
        public static /* synthetic */ void m5125getSecondsUwyO8pc$annotations(double d10) {
        }

        public final double convert(double value, @NotNull DurationUnit sourceUnit, @NotNull DurationUnit targetUnit) {
            Intrinsics.checkNotNullParameter(sourceUnit, "sourceUnit");
            Intrinsics.checkNotNullParameter(targetUnit, "targetUnit");
            return h.convertDurationUnit(value, sourceUnit, targetUnit);
        }

        /* JADX INFO: renamed from: getINFINITE-UwyO8pc, reason: not valid java name */
        public final long m5128getINFINITEUwyO8pc() {
            return e.f32584c;
        }

        /* JADX INFO: renamed from: getNEG_INFINITE-UwyO8pc$kotlin_stdlib, reason: not valid java name */
        public final long m5129getNEG_INFINITEUwyO8pc$kotlin_stdlib() {
            return e.f32585d;
        }

        /* JADX INFO: renamed from: getZERO-UwyO8pc, reason: not valid java name */
        public final long m5130getZEROUwyO8pc() {
            return e.f32583b;
        }

        /* JADX INFO: renamed from: parse-UwyO8pc, reason: not valid java name */
        public final long m5131parseUwyO8pc(@NotNull String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            try {
                return g.h(value, false);
            } catch (IllegalArgumentException e10) {
                throw new IllegalArgumentException("Invalid duration string format: '" + value + "'.", e10);
            }
        }

        /* JADX INFO: renamed from: parseIsoString-UwyO8pc, reason: not valid java name */
        public final long m5132parseIsoStringUwyO8pc(@NotNull String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            try {
                return g.h(value, true);
            } catch (IllegalArgumentException e10) {
                throw new IllegalArgumentException("Invalid ISO duration string format: '" + value + "'.", e10);
            }
        }

        /* JADX INFO: renamed from: parseIsoStringOrNull-FghU774, reason: not valid java name */
        public final e m5133parseIsoStringOrNullFghU774(@NotNull String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            try {
                return e.m5063boximpl(g.h(value, true));
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }

        /* JADX INFO: renamed from: parseOrNull-FghU774, reason: not valid java name */
        public final e m5134parseOrNullFghU774(@NotNull String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            try {
                return e.m5063boximpl(g.h(value, false));
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }

        public Companion() {
        }

        /* JADX INFO: renamed from: getDays-UwyO8pc$annotations, reason: not valid java name */
        public static /* synthetic */ void m5108getDaysUwyO8pc$annotations(int i10) {
        }

        /* JADX INFO: renamed from: getHours-UwyO8pc$annotations, reason: not valid java name */
        public static /* synthetic */ void m5111getHoursUwyO8pc$annotations(int i10) {
        }

        /* JADX INFO: renamed from: getMicroseconds-UwyO8pc$annotations, reason: not valid java name */
        public static /* synthetic */ void m5114getMicrosecondsUwyO8pc$annotations(int i10) {
        }

        /* JADX INFO: renamed from: getMilliseconds-UwyO8pc$annotations, reason: not valid java name */
        public static /* synthetic */ void m5117getMillisecondsUwyO8pc$annotations(int i10) {
        }

        /* JADX INFO: renamed from: getMinutes-UwyO8pc$annotations, reason: not valid java name */
        public static /* synthetic */ void m5120getMinutesUwyO8pc$annotations(int i10) {
        }

        /* JADX INFO: renamed from: getNanoseconds-UwyO8pc$annotations, reason: not valid java name */
        public static /* synthetic */ void m5123getNanosecondsUwyO8pc$annotations(int i10) {
        }

        /* JADX INFO: renamed from: getSeconds-UwyO8pc$annotations, reason: not valid java name */
        public static /* synthetic */ void m5126getSecondsUwyO8pc$annotations(int i10) {
        }

        /* JADX INFO: renamed from: getDays-UwyO8pc$annotations, reason: not valid java name */
        public static /* synthetic */ void m5109getDaysUwyO8pc$annotations(long j10) {
        }

        /* JADX INFO: renamed from: getHours-UwyO8pc$annotations, reason: not valid java name */
        public static /* synthetic */ void m5112getHoursUwyO8pc$annotations(long j10) {
        }

        /* JADX INFO: renamed from: getMicroseconds-UwyO8pc$annotations, reason: not valid java name */
        public static /* synthetic */ void m5115getMicrosecondsUwyO8pc$annotations(long j10) {
        }

        /* JADX INFO: renamed from: getMilliseconds-UwyO8pc$annotations, reason: not valid java name */
        public static /* synthetic */ void m5118getMillisecondsUwyO8pc$annotations(long j10) {
        }

        /* JADX INFO: renamed from: getMinutes-UwyO8pc$annotations, reason: not valid java name */
        public static /* synthetic */ void m5121getMinutesUwyO8pc$annotations(long j10) {
        }

        /* JADX INFO: renamed from: getNanoseconds-UwyO8pc$annotations, reason: not valid java name */
        public static /* synthetic */ void m5124getNanosecondsUwyO8pc$annotations(long j10) {
        }

        /* JADX INFO: renamed from: getSeconds-UwyO8pc$annotations, reason: not valid java name */
        public static /* synthetic */ void m5127getSecondsUwyO8pc$annotations(long j10) {
        }
    }

    public /* synthetic */ e(long j10) {
        this.rawValue = j10;
    }

    public static final long a(long j10, long j11, long j12) {
        long jG = g.g(j12);
        long j13 = j11 + jG;
        if (-4611686018426L > j13 || j13 >= 4611686018427L) {
            return g.b(kotlin.ranges.f.coerceIn(j13, -4611686018427387903L, g.MAX_MILLIS));
        }
        return g.d(g.f(j13) + (j12 - g.f(jG)));
    }

    public static final void b(long j10, StringBuilder sb2, int i10, int i11, int i12, String str, boolean z10) {
        sb2.append(i10);
        if (i11 != 0) {
            sb2.append(he.e.EXTENSION_SEPARATOR);
            String strPadStart = e0.padStart(String.valueOf(i11), i12, '0');
            int i13 = -1;
            int length = strPadStart.length() - 1;
            if (length >= 0) {
                while (true) {
                    int i14 = length - 1;
                    if (strPadStart.charAt(length) != '0') {
                        i13 = length;
                        break;
                    } else if (i14 < 0) {
                        break;
                    } else {
                        length = i14;
                    }
                }
            }
            int i15 = i13 + 1;
            if (z10 || i15 >= 3) {
                sb2.append((CharSequence) strPadStart, 0, ((i13 + 3) / 3) * 3);
                Intrinsics.checkNotNullExpressionValue(sb2, "append(...)");
            } else {
                sb2.append((CharSequence) strPadStart, 0, i15);
                Intrinsics.checkNotNullExpressionValue(sb2, "append(...)");
            }
        }
        sb2.append(str);
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ e m5063boximpl(long j10) {
        return new e(j10);
    }

    public static final DurationUnit c(long j10) {
        return f(j10) ? DurationUnit.NANOSECONDS : DurationUnit.MILLISECONDS;
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static long m5065constructorimpl(long j10) {
        if (!f.getDurationAssertionsEnabled()) {
            return j10;
        }
        if (f(j10)) {
            long jD = d(j10);
            if (-4611686018426999999L <= jD && jD < 4611686018427000000L) {
                return j10;
            }
            throw new AssertionError(d(j10) + " ns is out of nanoseconds range");
        }
        long jD2 = d(j10);
        if (-4611686018427387903L > jD2 || jD2 >= Longs.MAX_POWER_OF_TWO) {
            throw new AssertionError(d(j10) + " ms is out of milliseconds range");
        }
        long jD3 = d(j10);
        if (-4611686018426L > jD3 || jD3 >= 4611686018427L) {
            return j10;
        }
        throw new AssertionError(d(j10) + " ms is denormalized");
    }

    public static final long d(long j10) {
        return j10 >> 1;
    }

    /* JADX INFO: renamed from: div-LRDsOJo, reason: not valid java name */
    public static final double m5066divLRDsOJo(long j10, long j11) {
        DurationUnit durationUnit = (DurationUnit) nb.i.maxOf(c(j10), c(j11));
        return m5096toDoubleimpl(j10, durationUnit) / m5096toDoubleimpl(j11, durationUnit);
    }

    /* JADX INFO: renamed from: div-UwyO8pc, reason: not valid java name */
    public static final long m5068divUwyO8pc(long j10, int i10) {
        if (i10 == 0) {
            if (m5087isPositiveimpl(j10)) {
                return f32584c;
            }
            if (m5086isNegativeimpl(j10)) {
                return f32585d;
            }
            throw new IllegalArgumentException("Dividing zero duration by zero yields an undefined result.");
        }
        if (f(j10)) {
            return g.d(d(j10) / ((long) i10));
        }
        if (m5085isInfiniteimpl(j10)) {
            return m5091timesUwyO8pc(j10, vb.d.getSign(i10));
        }
        long j11 = i10;
        long jD = d(j10) / j11;
        if (-4611686018426L > jD || jD >= 4611686018427L) {
            return g.b(jD);
        }
        return g.d(g.f(jD) + (g.f(d(j10) - (jD * j11)) / j11));
    }

    public static final boolean e(long j10) {
        return (((int) j10) & 1) == 1;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m5069equalsimpl(long j10, Object obj) {
        return (obj instanceof e) && j10 == ((e) obj).getRawValue();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m5070equalsimpl0(long j10, long j11) {
        return j10 == j11;
    }

    public static final boolean f(long j10) {
        return (((int) j10) & 1) == 0;
    }

    /* JADX INFO: renamed from: getAbsoluteValue-UwyO8pc, reason: not valid java name */
    public static final long m5071getAbsoluteValueUwyO8pc(long j10) {
        return m5086isNegativeimpl(j10) ? m5104unaryMinusUwyO8pc(j10) : j10;
    }

    public static /* synthetic */ void getHoursComponent$annotations() {
    }

    /* JADX INFO: renamed from: getHoursComponent-impl, reason: not valid java name */
    public static final int m5072getHoursComponentimpl(long j10) {
        if (m5085isInfiniteimpl(j10)) {
            return 0;
        }
        return (int) (m5074getInWholeHoursimpl(j10) % ((long) 24));
    }

    /* JADX INFO: renamed from: getInWholeDays-impl, reason: not valid java name */
    public static final long m5073getInWholeDaysimpl(long j10) {
        return m5099toLongimpl(j10, DurationUnit.DAYS);
    }

    /* JADX INFO: renamed from: getInWholeHours-impl, reason: not valid java name */
    public static final long m5074getInWholeHoursimpl(long j10) {
        return m5099toLongimpl(j10, DurationUnit.HOURS);
    }

    /* JADX INFO: renamed from: getInWholeMicroseconds-impl, reason: not valid java name */
    public static final long m5075getInWholeMicrosecondsimpl(long j10) {
        return m5099toLongimpl(j10, DurationUnit.MICROSECONDS);
    }

    /* JADX INFO: renamed from: getInWholeMilliseconds-impl, reason: not valid java name */
    public static final long m5076getInWholeMillisecondsimpl(long j10) {
        return (e(j10) && m5084isFiniteimpl(j10)) ? d(j10) : m5099toLongimpl(j10, DurationUnit.MILLISECONDS);
    }

    /* JADX INFO: renamed from: getInWholeMinutes-impl, reason: not valid java name */
    public static final long m5077getInWholeMinutesimpl(long j10) {
        return m5099toLongimpl(j10, DurationUnit.MINUTES);
    }

    /* JADX INFO: renamed from: getInWholeNanoseconds-impl, reason: not valid java name */
    public static final long m5078getInWholeNanosecondsimpl(long j10) {
        long jD = d(j10);
        if (f(j10)) {
            return jD;
        }
        if (jD > 9223372036854L) {
            return LongCompanionObject.MAX_VALUE;
        }
        if (jD < -9223372036854L) {
            return Long.MIN_VALUE;
        }
        return g.f(jD);
    }

    /* JADX INFO: renamed from: getInWholeSeconds-impl, reason: not valid java name */
    public static final long m5079getInWholeSecondsimpl(long j10) {
        return m5099toLongimpl(j10, DurationUnit.SECONDS);
    }

    public static /* synthetic */ void getMinutesComponent$annotations() {
    }

    /* JADX INFO: renamed from: getMinutesComponent-impl, reason: not valid java name */
    public static final int m5080getMinutesComponentimpl(long j10) {
        if (m5085isInfiniteimpl(j10)) {
            return 0;
        }
        return (int) (m5077getInWholeMinutesimpl(j10) % ((long) 60));
    }

    public static /* synthetic */ void getNanosecondsComponent$annotations() {
    }

    /* JADX INFO: renamed from: getNanosecondsComponent-impl, reason: not valid java name */
    public static final int m5081getNanosecondsComponentimpl(long j10) {
        if (m5085isInfiniteimpl(j10)) {
            return 0;
        }
        return (int) (e(j10) ? g.f(d(j10) % ((long) 1000)) : d(j10) % ((long) 1000000000));
    }

    public static /* synthetic */ void getSecondsComponent$annotations() {
    }

    /* JADX INFO: renamed from: getSecondsComponent-impl, reason: not valid java name */
    public static final int m5082getSecondsComponentimpl(long j10) {
        if (m5085isInfiniteimpl(j10)) {
            return 0;
        }
        return (int) (m5079getInWholeSecondsimpl(j10) % ((long) 60));
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m5083hashCodeimpl(long j10) {
        return a2.k.a(j10);
    }

    /* JADX INFO: renamed from: isFinite-impl, reason: not valid java name */
    public static final boolean m5084isFiniteimpl(long j10) {
        return !m5085isInfiniteimpl(j10);
    }

    /* JADX INFO: renamed from: isInfinite-impl, reason: not valid java name */
    public static final boolean m5085isInfiniteimpl(long j10) {
        return j10 == f32584c || j10 == f32585d;
    }

    /* JADX INFO: renamed from: isNegative-impl, reason: not valid java name */
    public static final boolean m5086isNegativeimpl(long j10) {
        return j10 < 0;
    }

    /* JADX INFO: renamed from: isPositive-impl, reason: not valid java name */
    public static final boolean m5087isPositiveimpl(long j10) {
        return j10 > 0;
    }

    /* JADX INFO: renamed from: minus-LRDsOJo, reason: not valid java name */
    public static final long m5088minusLRDsOJo(long j10, long j11) {
        return m5089plusLRDsOJo(j10, m5104unaryMinusUwyO8pc(j11));
    }

    /* JADX INFO: renamed from: plus-LRDsOJo, reason: not valid java name */
    public static final long m5089plusLRDsOJo(long j10, long j11) {
        if (m5085isInfiniteimpl(j10)) {
            if (m5084isFiniteimpl(j11) || (j11 ^ j10) >= 0) {
                return j10;
            }
            throw new IllegalArgumentException("Summing infinite durations of different signs yields an undefined result.");
        }
        if (m5085isInfiniteimpl(j11)) {
            return j11;
        }
        if ((((int) j10) & 1) != (((int) j11) & 1)) {
            return e(j10) ? a(j10, d(j10), d(j11)) : a(j10, d(j11), d(j10));
        }
        long jD = d(j10) + d(j11);
        return f(j10) ? g.e(jD) : g.c(jD);
    }

    /* JADX INFO: renamed from: times-UwyO8pc, reason: not valid java name */
    public static final long m5091timesUwyO8pc(long j10, int i10) {
        if (m5085isInfiniteimpl(j10)) {
            if (i10 != 0) {
                return i10 > 0 ? j10 : m5104unaryMinusUwyO8pc(j10);
            }
            throw new IllegalArgumentException("Multiplying infinite duration by zero yields an undefined result.");
        }
        if (i10 == 0) {
            return f32583b;
        }
        long jD = d(j10);
        long j11 = i10;
        long j12 = jD * j11;
        if (!f(j10)) {
            return j12 / j11 == jD ? g.b(kotlin.ranges.f.coerceIn(j12, new kotlin.ranges.e(-4611686018427387903L, g.MAX_MILLIS))) : vb.d.getSign(jD) * vb.d.getSign(i10) > 0 ? f32584c : f32585d;
        }
        if (-2147483647L <= jD && jD < IjkMediaMeta.AV_CH_WIDE_LEFT) {
            return g.d(j12);
        }
        if (j12 / j11 == jD) {
            return g.e(j12);
        }
        long jG = g.g(jD);
        long j13 = jG * j11;
        long jG2 = g.g((jD - g.f(jG)) * j11) + j13;
        return (j13 / j11 != jG || (jG2 ^ j13) < 0) ? vb.d.getSign(jD) * vb.d.getSign(i10) > 0 ? f32584c : f32585d : g.b(kotlin.ranges.f.coerceIn(jG2, new kotlin.ranges.e(-4611686018427387903L, g.MAX_MILLIS)));
    }

    /* JADX INFO: renamed from: toComponents-impl, reason: not valid java name */
    public static final <T> T m5095toComponentsimpl(long j10, @NotNull ub.p action) {
        Intrinsics.checkNotNullParameter(action, "action");
        return (T) action.invoke(Long.valueOf(m5073getInWholeDaysimpl(j10)), Integer.valueOf(m5072getHoursComponentimpl(j10)), Integer.valueOf(m5080getMinutesComponentimpl(j10)), Integer.valueOf(m5082getSecondsComponentimpl(j10)), Integer.valueOf(m5081getNanosecondsComponentimpl(j10)));
    }

    /* JADX INFO: renamed from: toDouble-impl, reason: not valid java name */
    public static final double m5096toDoubleimpl(long j10, @NotNull DurationUnit unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        if (j10 == f32584c) {
            return Double.POSITIVE_INFINITY;
        }
        if (j10 == f32585d) {
            return Double.NEGATIVE_INFINITY;
        }
        return h.convertDurationUnit(d(j10), c(j10), unit);
    }

    /* JADX INFO: renamed from: toInt-impl, reason: not valid java name */
    public static final int m5097toIntimpl(long j10, @NotNull DurationUnit unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        return (int) kotlin.ranges.f.coerceIn(m5099toLongimpl(j10, unit), -2147483648L, 2147483647L);
    }

    @NotNull
    /* JADX INFO: renamed from: toIsoString-impl, reason: not valid java name */
    public static final String m5098toIsoStringimpl(long j10) {
        StringBuilder sb2 = new StringBuilder();
        if (m5086isNegativeimpl(j10)) {
            sb2.append('-');
        }
        sb2.append("PT");
        long jM5071getAbsoluteValueUwyO8pc = m5071getAbsoluteValueUwyO8pc(j10);
        long jM5074getInWholeHoursimpl = m5074getInWholeHoursimpl(jM5071getAbsoluteValueUwyO8pc);
        int iM5080getMinutesComponentimpl = m5080getMinutesComponentimpl(jM5071getAbsoluteValueUwyO8pc);
        int iM5082getSecondsComponentimpl = m5082getSecondsComponentimpl(jM5071getAbsoluteValueUwyO8pc);
        int iM5081getNanosecondsComponentimpl = m5081getNanosecondsComponentimpl(jM5071getAbsoluteValueUwyO8pc);
        long j11 = m5085isInfiniteimpl(j10) ? 9999999999999L : jM5074getInWholeHoursimpl;
        boolean z10 = false;
        boolean z11 = j11 != 0;
        boolean z12 = (iM5082getSecondsComponentimpl == 0 && iM5081getNanosecondsComponentimpl == 0) ? false : true;
        if (iM5080getMinutesComponentimpl != 0 || (z12 && z11)) {
            z10 = true;
        }
        if (z11) {
            sb2.append(j11);
            sb2.append('H');
        }
        if (z10) {
            sb2.append(iM5080getMinutesComponentimpl);
            sb2.append('M');
        }
        if (z12 || (!z11 && !z10)) {
            b(j10, sb2, iM5082getSecondsComponentimpl, iM5081getNanosecondsComponentimpl, 9, o5.a.LATITUDE_SOUTH, true);
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: toLong-impl, reason: not valid java name */
    public static final long m5099toLongimpl(long j10, @NotNull DurationUnit unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        if (j10 == f32584c) {
            return LongCompanionObject.MAX_VALUE;
        }
        if (j10 == f32585d) {
            return Long.MIN_VALUE;
        }
        return h.convertDurationUnit(d(j10), c(j10), unit);
    }

    @NotNull
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m5100toStringimpl(long j10) {
        if (j10 == 0) {
            return "0s";
        }
        if (j10 == f32584c) {
            return "Infinity";
        }
        if (j10 == f32585d) {
            return "-Infinity";
        }
        boolean zM5086isNegativeimpl = m5086isNegativeimpl(j10);
        StringBuilder sb2 = new StringBuilder();
        if (zM5086isNegativeimpl) {
            sb2.append('-');
        }
        long jM5071getAbsoluteValueUwyO8pc = m5071getAbsoluteValueUwyO8pc(j10);
        long jM5073getInWholeDaysimpl = m5073getInWholeDaysimpl(jM5071getAbsoluteValueUwyO8pc);
        int iM5072getHoursComponentimpl = m5072getHoursComponentimpl(jM5071getAbsoluteValueUwyO8pc);
        int iM5080getMinutesComponentimpl = m5080getMinutesComponentimpl(jM5071getAbsoluteValueUwyO8pc);
        int iM5082getSecondsComponentimpl = m5082getSecondsComponentimpl(jM5071getAbsoluteValueUwyO8pc);
        int iM5081getNanosecondsComponentimpl = m5081getNanosecondsComponentimpl(jM5071getAbsoluteValueUwyO8pc);
        int i10 = 0;
        boolean z10 = jM5073getInWholeDaysimpl != 0;
        boolean z11 = iM5072getHoursComponentimpl != 0;
        boolean z12 = iM5080getMinutesComponentimpl != 0;
        boolean z13 = (iM5082getSecondsComponentimpl == 0 && iM5081getNanosecondsComponentimpl == 0) ? false : true;
        if (z10) {
            sb2.append(jM5073getInWholeDaysimpl);
            sb2.append('d');
            i10 = 1;
        }
        if (z11 || (z10 && (z12 || z13))) {
            int i11 = i10 + 1;
            if (i10 > 0) {
                sb2.append(org.apache.http.message.r.SP);
            }
            sb2.append(iM5072getHoursComponentimpl);
            sb2.append('h');
            i10 = i11;
        }
        if (z12 || (z13 && (z11 || z10))) {
            int i12 = i10 + 1;
            if (i10 > 0) {
                sb2.append(org.apache.http.message.r.SP);
            }
            sb2.append(iM5080getMinutesComponentimpl);
            sb2.append('m');
            i10 = i12;
        }
        if (z13) {
            int i13 = i10 + 1;
            if (i10 > 0) {
                sb2.append(org.apache.http.message.r.SP);
            }
            if (iM5082getSecondsComponentimpl != 0 || z10 || z11 || z12) {
                b(j10, sb2, iM5082getSecondsComponentimpl, iM5081getNanosecondsComponentimpl, 9, "s", false);
            } else if (iM5081getNanosecondsComponentimpl >= 1000000) {
                b(j10, sb2, iM5081getNanosecondsComponentimpl / g.NANOS_IN_MILLIS, iM5081getNanosecondsComponentimpl % g.NANOS_IN_MILLIS, 6, "ms", false);
            } else if (iM5081getNanosecondsComponentimpl >= 1000) {
                b(j10, sb2, iM5081getNanosecondsComponentimpl / 1000, iM5081getNanosecondsComponentimpl % 1000, 3, "us", false);
            } else {
                sb2.append(iM5081getNanosecondsComponentimpl);
                sb2.append("ns");
            }
            i10 = i13;
        }
        if (zM5086isNegativeimpl && i10 > 1) {
            sb2.insert(1, '(').append(')');
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: toString-impl$default, reason: not valid java name */
    public static /* synthetic */ String m5102toStringimpl$default(long j10, DurationUnit durationUnit, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        return m5101toStringimpl(j10, durationUnit, i10);
    }

    /* JADX INFO: renamed from: truncateTo-UwyO8pc$kotlin_stdlib, reason: not valid java name */
    public static final long m5103truncateToUwyO8pc$kotlin_stdlib(long j10, @NotNull DurationUnit unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        DurationUnit durationUnitC = c(j10);
        if (unit.compareTo(durationUnitC) <= 0 || m5085isInfiniteimpl(j10)) {
            return j10;
        }
        return g.toDuration(d(j10) - (d(j10) % h.convertDurationUnit(1L, unit, durationUnitC)), durationUnitC);
    }

    /* JADX INFO: renamed from: unaryMinus-UwyO8pc, reason: not valid java name */
    public static final long m5104unaryMinusUwyO8pc(long j10) {
        return g.a(-d(j10), ((int) j10) & 1);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(e eVar) {
        return m5105compareToLRDsOJo(eVar.getRawValue());
    }

    /* JADX INFO: renamed from: compareTo-LRDsOJo, reason: not valid java name */
    public int m5105compareToLRDsOJo(long j10) {
        return m5064compareToLRDsOJo(this.rawValue, j10);
    }

    public boolean equals(Object other) {
        return m5069equalsimpl(this.rawValue, other);
    }

    public int hashCode() {
        return m5083hashCodeimpl(this.rawValue);
    }

    @NotNull
    public String toString() {
        return m5100toStringimpl(this.rawValue);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name and from getter */
    public final /* synthetic */ long getRawValue() {
        return this.rawValue;
    }

    /* JADX INFO: renamed from: compareTo-LRDsOJo, reason: not valid java name */
    public static int m5064compareToLRDsOJo(long j10, long j11) {
        long j12 = j10 ^ j11;
        if (j12 < 0 || (((int) j12) & 1) == 0) {
            return Intrinsics.compare(j10, j11);
        }
        int i10 = (((int) j10) & 1) - (((int) j11) & 1);
        return m5086isNegativeimpl(j10) ? -i10 : i10;
    }

    /* JADX INFO: renamed from: toComponents-impl, reason: not valid java name */
    public static final <T> T m5094toComponentsimpl(long j10, @NotNull ub.o action) {
        Intrinsics.checkNotNullParameter(action, "action");
        return (T) action.invoke(Long.valueOf(m5074getInWholeHoursimpl(j10)), Integer.valueOf(m5080getMinutesComponentimpl(j10)), Integer.valueOf(m5082getSecondsComponentimpl(j10)), Integer.valueOf(m5081getNanosecondsComponentimpl(j10)));
    }

    /* JADX INFO: renamed from: toComponents-impl, reason: not valid java name */
    public static final <T> T m5093toComponentsimpl(long j10, @NotNull ub.n action) {
        Intrinsics.checkNotNullParameter(action, "action");
        return (T) action.invoke(Long.valueOf(m5077getInWholeMinutesimpl(j10)), Integer.valueOf(m5082getSecondsComponentimpl(j10)), Integer.valueOf(m5081getNanosecondsComponentimpl(j10)));
    }

    /* JADX INFO: renamed from: toComponents-impl, reason: not valid java name */
    public static final <T> T m5092toComponentsimpl(long j10, @NotNull Function2<? super Long, ? super Integer, ? extends T> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        return action.invoke(Long.valueOf(m5079getInWholeSecondsimpl(j10)), Integer.valueOf(m5081getNanosecondsComponentimpl(j10)));
    }

    /* JADX INFO: renamed from: div-UwyO8pc, reason: not valid java name */
    public static final long m5067divUwyO8pc(long j10, double d10) {
        int iRoundToInt = vb.d.roundToInt(d10);
        if (iRoundToInt == d10 && iRoundToInt != 0) {
            return m5068divUwyO8pc(j10, iRoundToInt);
        }
        DurationUnit durationUnitC = c(j10);
        return g.toDuration(m5096toDoubleimpl(j10, durationUnitC) / d10, durationUnitC);
    }

    /* JADX INFO: renamed from: times-UwyO8pc, reason: not valid java name */
    public static final long m5090timesUwyO8pc(long j10, double d10) {
        int iRoundToInt = vb.d.roundToInt(d10);
        if (iRoundToInt == d10) {
            return m5091timesUwyO8pc(j10, iRoundToInt);
        }
        DurationUnit durationUnitC = c(j10);
        return g.toDuration(m5096toDoubleimpl(j10, durationUnitC) * d10, durationUnitC);
    }

    @NotNull
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static final String m5101toStringimpl(long j10, @NotNull DurationUnit unit, int i10) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        if (i10 >= 0) {
            double dM5096toDoubleimpl = m5096toDoubleimpl(j10, unit);
            if (Double.isInfinite(dM5096toDoubleimpl)) {
                return String.valueOf(dM5096toDoubleimpl);
            }
            return f.formatToExactDecimals(dM5096toDoubleimpl, kotlin.ranges.f.coerceAtMost(i10, 12)) + i.shortName(unit);
        }
        throw new IllegalArgumentException(("decimals must be not negative, but was " + i10).toString());
    }
}
