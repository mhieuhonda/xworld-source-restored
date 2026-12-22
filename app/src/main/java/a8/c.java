package a8;

import com.alphawallet.app.C;
import com.google.common.primitives.Longs;
import com.ionspin.kotlin.bignum.integer.BigInteger;
import com.ionspin.kotlin.bignum.integer.base32.BigInteger32Arithmetic;
import com.ionspin.kotlin.bignum.integer.g;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import kotlin.NotImplementedError;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.collections.f0;
import kotlin.collections.g0;
import kotlin.collections.p;
import kotlin.collections.p0;
import kotlin.collections.q1;
import kotlin.collections.z;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.LongCompanionObject;
import kotlin.n;
import kotlin.o;
import kotlin.q;
import kotlin.r;
import kotlin.s;
import kotlin.text.l0;
import kotlin.text.n0;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;
import mb.f;
import okhttp3.internal.connection.RealConnection;
import okhttp3.internal.ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class c implements com.ionspin.kotlin.bignum.integer.b {

    @NotNull
    public static final c INSTANCE;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long[] f163a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long[] f164b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final long[] f165c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final long[] f166d;
    public static final boolean debugOperandSize = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final long[] f167e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final long[] f168f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f169g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f170h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final long f171i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final long[] f172j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final long f173k;
    public static final int karatsubaThreshold = 120;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final long f174l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final long f175m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final a f176n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final s[] f177o;
    public static final int toomCookThreshold = 15000;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long[] f178a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f179b;

        public /* synthetic */ a(long[] jArr, boolean z10, DefaultConstructorMarker defaultConstructorMarker) {
            this(jArr, z10);
        }

        /* JADX INFO: renamed from: copy-tBf0fek$default, reason: not valid java name */
        public static /* synthetic */ a m170copytBf0fek$default(a aVar, long[] jArr, boolean z10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                jArr = aVar.f178a;
            }
            if ((i10 & 2) != 0) {
                z10 = aVar.f179b;
            }
            return aVar.m172copytBf0fek(jArr, z10);
        }

        @NotNull
        /* JADX INFO: renamed from: component1-Y2RjT0g, reason: not valid java name */
        public final long[] m171component1Y2RjT0g() {
            return this.f178a;
        }

        public final boolean component2() {
            return this.f179b;
        }

        @NotNull
        /* JADX INFO: renamed from: copy-tBf0fek, reason: not valid java name */
        public final a m172copytBf0fek(@NotNull long[] unsignedValue, boolean z10) {
            Intrinsics.checkNotNullParameter(unsignedValue, "unsignedValue");
            return new a(unsignedValue, z10, null);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return s.m5024equalsimpl0(this.f178a, aVar.f178a) && this.f179b == aVar.f179b;
        }

        public final boolean getSign() {
            return this.f179b;
        }

        @NotNull
        /* JADX INFO: renamed from: getUnsignedValue-Y2RjT0g, reason: not valid java name */
        public final long[] m173getUnsignedValueY2RjT0g() {
            return this.f178a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v1, types: [int] */
        /* JADX WARN: Type inference failed for: r1v2 */
        /* JADX WARN: Type inference failed for: r1v3 */
        public int hashCode() {
            int iM5027hashCodeimpl = s.m5027hashCodeimpl(this.f178a) * 31;
            boolean z10 = this.f179b;
            ?? r12 = z10;
            if (z10) {
                r12 = 1;
            }
            return iM5027hashCodeimpl + r12;
        }

        @NotNull
        public String toString() {
            return "SignedULongArray(unsignedValue=" + ((Object) s.m5031toStringimpl(this.f178a)) + ", sign=" + this.f179b + ')';
        }

        public a(long[] jArr, boolean z10) {
            this.f178a = jArr;
            this.f179b = z10;
        }
    }

    static {
        c cVar = new c();
        INSTANCE = cVar;
        f163a = new long[0];
        f164b = new long[]{0};
        f165c = new long[]{1};
        f166d = new long[]{2};
        f167e = new long[]{10};
        f168f = new long[]{3074457345618258603L};
        f169g = 63;
        f170h = 63;
        f171i = LongCompanionObject.MAX_VALUE;
        f172j = new long[]{LongCompanionObject.MAX_VALUE};
        f173k = 4294967295L;
        f174l = 9223372032559808512L;
        f175m = Long.MIN_VALUE;
        f176n = new a(cVar.mo122getTWOY2RjT0g(), true, null);
        f177o = new s[]{s.m5018boximpl(new long[]{1}), s.m5018boximpl(new long[]{10}), s.m5018boximpl(new long[]{100}), s.m5018boximpl(new long[]{1000}), s.m5018boximpl(new long[]{10000}), s.m5018boximpl(new long[]{100000}), s.m5018boximpl(new long[]{1000000}), s.m5018boximpl(new long[]{10000000}), s.m5018boximpl(new long[]{C.GAS_LIMIT_MAX_KLAYTN}), s.m5018boximpl(new long[]{1000000000}), s.m5018boximpl(new long[]{RealConnection.IDLE_CONNECTION_HEALTHY_NS}), s.m5018boximpl(new long[]{100000000000L}), s.m5018boximpl(new long[]{1000000000000L}), s.m5018boximpl(new long[]{10000000000000L}), s.m5018boximpl(new long[]{100000000000000L}), s.m5018boximpl(new long[]{1000000000000000L}), s.m5018boximpl(new long[]{10000000000000000L}), s.m5018boximpl(new long[]{100000000000000000L}), s.m5018boximpl(new long[]{1000000000000000000L}), s.m5018boximpl(new long[]{776627963145224192L, 1}), s.m5018boximpl(new long[]{7766279631452241920L, 10}), s.m5018boximpl(new long[]{3875820019684212736L, 108}), s.m5018boximpl(new long[]{1864712049423024128L, 1084}), s.m5018boximpl(new long[]{200376420520689664L, 10842}), s.m5018boximpl(new long[]{2003764205206896640L, 108420}), s.m5018boximpl(new long[]{1590897978359414784L, 1084202}), s.m5018boximpl(new long[]{6685607746739372032L, 10842021}), s.m5018boximpl(new long[]{2292473209410289664L, 108420217}), s.m5018boximpl(new long[]{4477988020393345024L, 1084202172}), s.m5018boximpl(new long[]{7886392056514347008L, 10842021724L}), s.m5018boximpl(new long[]{5076944270305263616L, 108420217248L}), s.m5018boximpl(new long[]{4652582518778757120L, 1084202172485L}), s.m5018boximpl(new long[]{408965003513692160L, 10842021724855L}), s.m5018boximpl(new long[]{4089650035136921600L, 108420217248550L}), s.m5018boximpl(new long[]{4003012203950112768L, 1084202172485504L}), s.m5018boximpl(new long[]{3136633892082024448L, 10842021724855044L}), s.m5018boximpl(new long[]{3696222810255917056L, 108420217248550443L}), s.m5018boximpl(new long[]{68739955140067328L, 1084202172485504434L}), s.m5018boximpl(new long[]{687399551400673280L, 1618649688000268532L, 1}), s.m5018boximpl(new long[]{6873995514006732800L, 6963124843147909512L, 11}), s.m5018boximpl(new long[]{4176350882083897344L, 5067644173495664471L, 117}), s.m5018boximpl(new long[]{4870020673419870208L, 4559581550682765674L, 1175}), s.m5018boximpl(new long[]{2583346549924823040L, 8702327359408553513L, 11754}), s.m5018boximpl(new long[]{7386721425538678784L, 4012925262392552860L, 117549}), s.m5018boximpl(new long[]{80237960548581376L, 3235764476506425376L, 1175494}), s.m5018boximpl(new long[]{802379605485813760L, 4687528654499926336L, 11754943}), s.m5018boximpl(new long[]{8023796054858137600L, 758426360725384320L, 117549435}), s.m5018boximpl(new long[]{6450984253743169536L, 7584263607253843208L, 1175494350}), s.m5018boximpl(new long[]{9169610316303040512L, 2055659777700225622L, 11754943508L}), s.m5018boximpl(new long[]{8685754831337422848L, 2109853703292704613L, 117549435082L}), s.m5018boximpl(new long[]{3847199981681246208L, 2651792959217494523L, 1175494350822L}), s.m5018boximpl(new long[]{1578511669393358848L, 8071185518465393618L, 11754943508222L}), s.m5018boximpl(new long[]{6561744657078812672L, 6924878889815729717L, 117549435082228L}), s.m5018boximpl(new long[]{1053842312804696064L, 4685184640173866521L, 1175494350822287L}), s.m5018boximpl(new long[]{1315051091192184832L, 734986217464786171L, 11754943508222875L}), s.m5018boximpl(new long[]{3927138875067072512L, 7349862174647861711L, 117549435082228750L}), s.m5018boximpl(new long[]{2377900603251621888L, 8935017488495186458L, 1175494350822287507L}), s.m5018boximpl(new long[]{5332261958806667264L, 6339826553258882310L, 2531571471368099271L, 1}), s.m5018boximpl(new long[]{7205759403792793600L, 8058033311460168257L, 6868970639971441100L, 12}), s.m5018boximpl(new long[]{7493989779944505344L, 6793356819763476113L, 4126102141730980352L, 127}), s.m5018boximpl(new long[]{1152921504606846976L, 3369963939651330482L, 4367533269890700295L, 1274}), s.m5018boximpl(new long[]{LockFreeTaskQueueCore.CLOSED_MASK, 6029523285948977397L, 6781844551487899721L, 12744}), s.m5018boximpl(new long[]{Longs.MAX_POWER_OF_TWO, 4955000638361119124L, 3254841256895566560L, 127447}), s.m5018boximpl(new long[]{0, 3433146199337312205L, 4878296458391338181L, 1274473}), s.m5018boximpl(new long[]{0, 6661345882808794626L, 2666104399639502773L, 12744735}), s.m5018boximpl(new long[]{0, 2049854570104515604L, 8214299922685476121L, 127447352}), s.m5018boximpl(new long[]{0, 2051801627335604424L, 8356022932016554748L, 1274473528}), s.m5018boximpl(new long[]{0, 2071272199646492624L, 549880988472565210L, 12744735289L}), s.m5018boximpl(new long[]{0, 2265977922755374624L, 5498809884725652102L, 127447352890L}), s.m5018boximpl(new long[]{0, 4213035153844194624L, 8871238662982641982L, 1274473528905L}), s.m5018boximpl(new long[]{0, 5236863391022843008L, 5702038298133437552L, 12744735289059L}), s.m5018boximpl(new long[]{0, 6251773725954551040L, 1680150760205720677L, 127447352890596L}), s.m5018boximpl(new long[]{0, 7177505038416855552L, 7578135565202430968L, 1274473528905961L}), s.m5018boximpl(new long[]{0, 7211446126185124864L, 1994379357186103223L, 12744735289059618L}), s.m5018boximpl(new long[]{0, 7550857003867817984L, 1497049498151480621L, 127447352890596182L}), s.m5018boximpl(new long[]{0, 1721593743839973376L, 5747122944660030410L, 1274473528905961821L}), s.m5018boximpl(new long[]{0, 7992565401544957952L, 2130997225471649253L, 3521363252204842408L, 1}), s.m5018boximpl(new long[]{0, 6138677720611373056L, 2863228181006940922L, 7543516411484096658L, 13}), s.m5018boximpl(new long[]{0, 6046544984985075712L, 962165699505081802L, 1648187820002760119L, 138}), s.m5018boximpl(new long[]{0, 5125217628722102272L, 398284958196042218L, 7258506163172825383L, 1381}), s.m5018boximpl(new long[]{0, 5135316102947143680L, 3982849581960422185L, 8021457373744823174L, 13817}), s.m5018boximpl(new long[]{0, 5236300845197557760L, 2935007672185118623L, 6427597442610025280L, 138178}), s.m5018boximpl(new long[]{0, 6246148267701698560L, 1679960611286858811L, 8935742204971597955L, 1381786}), s.m5018boximpl(new long[]{0, 7121250455888330752L, 7576234076013812308L, 6347073718022997279L, 13817869}), s.m5018boximpl(new long[]{0, 6648900300899876864L, 1975364465299916623L, 8130504959101317950L, 138178696}), s.m5018boximpl(new long[]{0, 1925398751015337984L, 1306900579289614621L, 7518073296174973038L, 1381786968}), s.m5018boximpl(new long[]{0, 807243436443828224L, 3845633756041370404L, 1393756666911523917L, 13817869688L}), s.m5018boximpl(new long[]{0, 8072434364438282240L, 1562849412994600808L, 4714194632260463366L, 138178696881L}), s.m5018boximpl(new long[]{0, 6937367349544615936L, 6405122093091232280L, 1025086138330754621L, 1381786968815L}), s.m5018boximpl(new long[]{0, 4810069237462728704L, 8710988709783667959L, 1027489346452770408L, 13817869688151L}), s.m5018boximpl(new long[]{0, 1983832190353408000L, 4099538766143697323L, 1051521427672928281L, 138178696881511L}), s.m5018boximpl(new long[]{0, 1391577829824528384L, 4101899514017870000L, 1291842239874507006L, 1381786968815111L}), s.m5018boximpl(new long[]{0, 4692406261390508032L, 4125506992759596769L, 3695050361890294256L, 13817869688151111L}), s.m5018boximpl(new long[]{0, 807202429631201280L, 4361581780176864463L, 57015471483839332L, 138178696881511114L}), s.m5018boximpl(new long[]{0, 8072024296312012800L, 6722329654349541398L, 570154714838393324L, 1381786968815111140L}), s.m5018boximpl(new long[]{0, 6933266668281921536L, 2659692285511983332L, 5701547148383933247L, 4594497651296335592L, 1}), s.m5018boximpl(new long[]{0, 4769062424835784704L, 8150178781410281711L, 1675239262710677624L, 9051488365544252694L, 14}), s.m5018boximpl(new long[]{0, 1573764064083968000L, 7714811519264610651L, 7529020590252000440L, 7504535323749544669L, 149}), s.m5018boximpl(new long[]{0, 6514268603984904192L, 3361138897807900047L, 1503229607681797944L, 1258376942657240234L, 1498}), s.m5018boximpl(new long[]{0, 579081781865611264L, 5941272867514673053L, 5808924039963203635L, 3360397389717626533L, 14981}), s.m5018boximpl(new long[]{0, 5790817818656112640L, 4072496454018075682L, 2749008178503381508L, 5933857786611937912L, 149813})};
    }

    public final long[] a(long[] jArr, long[] jArr2, int i10, int i11) {
        long[] jArrMo123getZEROY2RjT0g = mo123getZEROY2RjT0g();
        int length = jArr2.length;
        int i12 = 0;
        int i13 = 0;
        while (i12 < length) {
            long j10 = jArr2[i12];
            int i14 = i13 + 1;
            if (i13 <= i11) {
                c cVar = INSTANCE;
                jArrMo123getZEROY2RjT0g = cVar.m141plusj68ebKY$bignum(jArrMo123getZEROY2RjT0g, cVar.m153shlGERUpyg$bignum(cVar.m70baseMultiplyss9iZGw(jArr, j10), i13 * cVar.getBasePowerOfTwo()));
            }
            i12++;
            i13 = i14;
        }
        return jArrMo123getZEROY2RjT0g;
    }

    @Override // com.ionspin.kotlin.bignum.integer.b
    @NotNull
    /* JADX INFO: renamed from: add-j68ebKY, reason: not valid java name */
    public long[] mo65addj68ebKY(@NotNull long[] first, @NotNull long[] second) {
        long[] jArrM5020constructorimpl;
        Intrinsics.checkNotNullParameter(first, "first");
        Intrinsics.checkNotNullParameter(second, "second");
        if (d(first)) {
            return second;
        }
        if (d(second)) {
            return first;
        }
        int iM5026getSizeimpl = s.m5026getSizeimpl(first) - m90countLeadingZeroWordsQwZRm1k(first);
        int iM5026getSizeimpl2 = s.m5026getSizeimpl(second) - m90countLeadingZeroWordsQwZRm1k(second);
        g gVar = iM5026getSizeimpl > iM5026getSizeimpl2 ? new g(Integer.valueOf(s.m5026getSizeimpl(first)), Integer.valueOf(s.m5026getSizeimpl(second)), s.m5018boximpl(first), s.m5018boximpl(second), Integer.valueOf(iM5026getSizeimpl), Integer.valueOf(iM5026getSizeimpl2)) : new g(Integer.valueOf(s.m5026getSizeimpl(second)), Integer.valueOf(s.m5026getSizeimpl(first)), s.m5018boximpl(second), s.m5018boximpl(first), Integer.valueOf(iM5026getSizeimpl2), Integer.valueOf(iM5026getSizeimpl));
        int iIntValue = ((Number) gVar.component1()).intValue();
        ((Number) gVar.component2()).intValue();
        boolean z10 = (r.m4997constructorimpl(s.m5025getsVKNKU(((s) gVar.component3()).m5034unboximpl(), ((Number) gVar.component5()).intValue() - 1) & 6917529027641081856L) == 0 && r.m4997constructorimpl(s.m5025getsVKNKU(((s) gVar.component4()).m5034unboximpl(), ((Number) gVar.component6()).intValue() - 1) & 6917529027641081856L) == 0) ? false : true;
        if (z10) {
            int i10 = iIntValue + 1;
            long[] jArr = new long[i10];
            for (int i11 = 0; i11 < i10; i11++) {
                jArr[i11] = 0;
            }
            jArrM5020constructorimpl = s.m5020constructorimpl(jArr);
        } else {
            long[] jArr2 = new long[iIntValue];
            for (int i12 = 0; i12 < iIntValue; i12++) {
                jArr2[i12] = 0;
            }
            jArrM5020constructorimpl = s.m5020constructorimpl(jArr2);
        }
        m68baseAddIntoArrayKsfQWN0(jArrM5020constructorimpl, 0, first, second);
        return z10 ? m149removeLeadingZerosJIhQxVY(jArrM5020constructorimpl) : jArrM5020constructorimpl;
    }

    @NotNull
    /* JADX INFO: renamed from: and-SIFponk$bignum, reason: not valid java name */
    public final a m66andSIFponk$bignum(@NotNull a receiver, @NotNull long[] operand) {
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        Intrinsics.checkNotNullParameter(operand, "operand");
        return new a(mo67andj68ebKY(receiver.m173getUnsignedValueY2RjT0g(), operand), receiver.getSign(), null);
    }

    @Override // com.ionspin.kotlin.bignum.integer.b
    @NotNull
    /* JADX INFO: renamed from: and-j68ebKY, reason: not valid java name */
    public long[] mo67andj68ebKY(@NotNull long[] operand, @NotNull long[] mask) {
        Intrinsics.checkNotNullParameter(operand, "operand");
        Intrinsics.checkNotNullParameter(mask, "mask");
        Pair pair = s.m5026getSizeimpl(operand) > s.m5026getSizeimpl(mask) ? new Pair(s.m5018boximpl(operand), s.m5018boximpl(mask)) : new Pair(s.m5018boximpl(mask), s.m5018boximpl(operand));
        ((s) pair.component1()).m5034unboximpl();
        int iM5026getSizeimpl = s.m5026getSizeimpl(((s) pair.component2()).m5034unboximpl());
        long[] jArr = new long[iM5026getSizeimpl];
        for (int i10 = 0; i10 < iM5026getSizeimpl; i10++) {
            jArr[i10] = r.m4997constructorimpl(s.m5025getsVKNKU(operand, i10) & s.m5025getsVKNKU(mask, i10));
        }
        return s.m5020constructorimpl(jArr);
    }

    public final long[] b(long[] jArr, long[] jArr2) {
        while (!f.m5339contentEqualslec5QzE(jArr, jArr2)) {
            if (d(jArr)) {
                return jArr2;
            }
            if (d(jArr2)) {
                break;
            }
            if (d(mo67andj68ebKY(jArr, mo118getONEY2RjT0g()))) {
                if (d(mo67andj68ebKY(jArr2, mo118getONEY2RjT0g()))) {
                    return m153shlGERUpyg$bignum(b(m154shrGERUpyg$bignum(jArr, 1), m154shrGERUpyg$bignum(jArr2, 1)), 1);
                }
                jArr = m154shrGERUpyg$bignum(jArr, 1);
            } else if (d(mo67andj68ebKY(jArr2, mo118getONEY2RjT0g()))) {
                jArr2 = m154shrGERUpyg$bignum(jArr2, 1);
            } else if (mo82compareGR1PJdc(jArr, jArr2) == 1) {
                jArr = m154shrGERUpyg$bignum(mo157subtractj68ebKY(jArr, jArr2), 1);
            } else {
                long[] jArrM154shrGERUpyg$bignum = m154shrGERUpyg$bignum(mo157subtractj68ebKY(jArr2, jArr), 1);
                jArr2 = jArr;
                jArr = jArrM154shrGERUpyg$bignum;
            }
        }
        return jArr;
    }

    /* JADX INFO: renamed from: baseAddIntoArray-KsfQWN0, reason: not valid java name */
    public final void m68baseAddIntoArrayKsfQWN0(@NotNull long[] resultArray, int i10, @NotNull long[] first, @NotNull long[] second) {
        Intrinsics.checkNotNullParameter(resultArray, "resultArray");
        Intrinsics.checkNotNullParameter(first, "first");
        Intrinsics.checkNotNullParameter(second, "second");
        int i11 = 0;
        if (d(first)) {
            p.copyInto(first, resultArray, i10, 0, s.m5026getSizeimpl(first));
            return;
        }
        if (d(second)) {
            p.copyInto(second, resultArray, i10, 0, s.m5026getSizeimpl(second));
            return;
        }
        int iM5026getSizeimpl = s.m5026getSizeimpl(first) - m90countLeadingZeroWordsQwZRm1k(first);
        int iM5026getSizeimpl2 = s.m5026getSizeimpl(second) - m90countLeadingZeroWordsQwZRm1k(second);
        g gVar = iM5026getSizeimpl > iM5026getSizeimpl2 ? new g(Integer.valueOf(s.m5026getSizeimpl(first)), Integer.valueOf(s.m5026getSizeimpl(second)), s.m5018boximpl(first), s.m5018boximpl(second), Integer.valueOf(iM5026getSizeimpl), Integer.valueOf(iM5026getSizeimpl2)) : new g(Integer.valueOf(s.m5026getSizeimpl(second)), Integer.valueOf(s.m5026getSizeimpl(first)), s.m5018boximpl(second), s.m5018boximpl(first), Integer.valueOf(iM5026getSizeimpl2), Integer.valueOf(iM5026getSizeimpl));
        int iIntValue = ((Number) gVar.component1()).intValue();
        ((Number) gVar.component2()).intValue();
        long[] jArrM5034unboximpl = ((s) gVar.component3()).m5034unboximpl();
        long[] jArrM5034unboximpl2 = ((s) gVar.component4()).m5034unboximpl();
        int iIntValue2 = ((Number) gVar.component5()).intValue();
        int iIntValue3 = ((Number) gVar.component6()).intValue();
        long jM4997constructorimpl = 0;
        while (i11 < iIntValue3) {
            long jM4997constructorimpl2 = r.m4997constructorimpl(r.m4997constructorimpl(jM4997constructorimpl + s.m5025getsVKNKU(jArrM5034unboximpl, i11)) + s.m5025getsVKNKU(jArrM5034unboximpl2, i11));
            s.m5030setk8EXiF4(resultArray, i11 + i10, r.m4997constructorimpl(m114getBaseMasksVKNKU() & jM4997constructorimpl2));
            jM4997constructorimpl = r.m4997constructorimpl(jM4997constructorimpl2 >>> 63);
            i11++;
        }
        while (jM4997constructorimpl != 0) {
            if (i11 == iIntValue) {
                s.m5030setk8EXiF4(resultArray, iIntValue + i10, jM4997constructorimpl);
                return;
            }
            long jM4997constructorimpl3 = r.m4997constructorimpl(jM4997constructorimpl + s.m5025getsVKNKU(jArrM5034unboximpl, i11));
            s.m5030setk8EXiF4(resultArray, i11, r.m4997constructorimpl(m114getBaseMasksVKNKU() & jM4997constructorimpl3));
            jM4997constructorimpl = r.m4997constructorimpl(jM4997constructorimpl3 >>> 63);
            i11++;
        }
        while (i11 < iIntValue2) {
            s.m5030setk8EXiF4(resultArray, i11 + i10, s.m5025getsVKNKU(jArrM5034unboximpl, i11));
            i11++;
        }
    }

    @NotNull
    /* JADX INFO: renamed from: baseDivide-GR1PJdc, reason: not valid java name */
    public final Pair<s, s> m69baseDivideGR1PJdc(@NotNull long[] unnormalizedDividend, @NotNull long[] unnormalizedDivisor) {
        long j10;
        long[] jArrMo123getZEROY2RjT0g;
        Intrinsics.checkNotNullParameter(unnormalizedDividend, "unnormalizedDividend");
        Intrinsics.checkNotNullParameter(unnormalizedDivisor, "unnormalizedDivisor");
        if (m84compareToGR1PJdc$bignum(unnormalizedDivisor, unnormalizedDividend) > 0) {
            return new Pair<>(s.m5018boximpl(mo123getZEROY2RjT0g()), s.m5018boximpl(unnormalizedDividend));
        }
        if (s.m5026getSizeimpl(unnormalizedDivisor) == 1 && s.m5026getSizeimpl(unnormalizedDividend) == 1) {
            return new Pair<>(s.m5018boximpl(m149removeLeadingZerosJIhQxVY(new long[]{a8.a.a(s.m5025getsVKNKU(unnormalizedDividend, 0), s.m5025getsVKNKU(unnormalizedDivisor, 0))})), s.m5018boximpl(m149removeLeadingZerosJIhQxVY(new long[]{b.a(s.m5025getsVKNKU(unnormalizedDividend, 0), s.m5025getsVKNKU(unnormalizedDivisor, 0))})));
        }
        if (mo77bitLengthQwZRm1k(unnormalizedDividend) - mo77bitLengthQwZRm1k(unnormalizedDivisor) == 0) {
            return new Pair<>(s.m5018boximpl(mo118getONEY2RjT0g()), s.m5018boximpl(m127minusj68ebKY$bignum(unnormalizedDividend, unnormalizedDivisor)));
        }
        Triple<s, s, Integer> tripleM131normalizeGR1PJdc = m131normalizeGR1PJdc(unnormalizedDividend, unnormalizedDivisor);
        long[] jArrM5034unboximpl = tripleM131normalizeGR1PJdc.component1().m5034unboximpl();
        long[] jArrM5034unboximpl2 = tripleM131normalizeGR1PJdc.component2().m5034unboximpl();
        int iIntValue = tripleM131normalizeGR1PJdc.component3().intValue();
        int iM5026getSizeimpl = s.m5026getSizeimpl(jArrM5034unboximpl);
        int iM5026getSizeimpl2 = s.m5026getSizeimpl(jArrM5034unboximpl2);
        int iM5026getSizeimpl3 = s.m5026getSizeimpl(jArrM5034unboximpl2) - m90countLeadingZeroWordsQwZRm1k(jArrM5034unboximpl2);
        int i10 = iM5026getSizeimpl - iM5026getSizeimpl2;
        long[] jArrM5019constructorimpl = s.m5019constructorimpl(i10);
        long[] jArrM153shlGERUpyg$bignum = m153shlGERUpyg$bignum(jArrM5034unboximpl2, getBasePowerOfTwo() * i10);
        long j11 = 1;
        if (m84compareToGR1PJdc$bignum(jArrM5034unboximpl, jArrM153shlGERUpyg$bignum) >= 0) {
            jArrM5019constructorimpl = s.m5019constructorimpl(i10 + 1);
            s.m5030setk8EXiF4(jArrM5019constructorimpl, i10, 1L);
            jArrM5034unboximpl = m127minusj68ebKY$bignum(jArrM5034unboximpl, jArrM153shlGERUpyg$bignum);
        }
        int i11 = i10 - 1;
        if (i11 >= 0) {
            while (true) {
                int i12 = i11 - 1;
                int i13 = iM5026getSizeimpl2 + i11;
                if (i13 < s.m5026getSizeimpl(jArrM5034unboximpl)) {
                    j10 = j11;
                    jArrMo123getZEROY2RjT0g = m142plusss9iZGw$bignum(m153shlGERUpyg$bignum(new long[]{s.m5025getsVKNKU(jArrM5034unboximpl, i13)}, getBasePowerOfTwo()), s.m5025getsVKNKU(jArrM5034unboximpl, i13 - 1));
                } else {
                    j10 = j11;
                    jArrMo123getZEROY2RjT0g = i13 == s.m5026getSizeimpl(jArrM5034unboximpl) ? new long[]{s.m5025getsVKNKU(jArrM5034unboximpl, i13 - 1)} : mo123getZEROY2RjT0g();
                }
                long[] jArrM102from32BitehPNNiw$bignum = m102from32BitehPNNiw$bignum(BigInteger32Arithmetic.INSTANCE.mo4096divideYnv0uTE(m161to32BitkqpWZOw$bignum(jArrMo123getZEROY2RjT0g), m161to32BitkqpWZOw$bignum(new long[]{s.m5025getsVKNKU(jArrM5034unboximpl2, iM5026getSizeimpl2 - 1)})).getFirst().m4994unboximpl());
                s.m5030setk8EXiF4(jArrM5019constructorimpl, i11, m83compareTo3yFGk1Y$bignum(jArrM102from32BitehPNNiw$bignum, r.m4997constructorimpl(m114getBaseMasksVKNKU() - j10)) < 0 ? s.m5025getsVKNKU(jArrM102from32BitehPNNiw$bignum, 0) : m114getBaseMasksVKNKU());
                long[] jArrM153shlGERUpyg$bignum2 = m153shlGERUpyg$bignum(m72baseMultiplyWithCorrectedSize_EW1lsA(jArrM5034unboximpl2, s.m5025getsVKNKU(jArrM5019constructorimpl, i11), iM5026getSizeimpl3), getBasePowerOfTwo() * i11);
                while (m84compareToGR1PJdc$bignum(jArrM153shlGERUpyg$bignum2, jArrM5034unboximpl) > 0) {
                    s.m5030setk8EXiF4(jArrM5019constructorimpl, i11, r.m4997constructorimpl(s.m5025getsVKNKU(jArrM5019constructorimpl, i11) - r.m4997constructorimpl(((long) 1) & 4294967295L)));
                    jArrM153shlGERUpyg$bignum2 = m153shlGERUpyg$bignum(m72baseMultiplyWithCorrectedSize_EW1lsA(jArrM5034unboximpl2, s.m5025getsVKNKU(jArrM5019constructorimpl, i11), iM5026getSizeimpl3), getBasePowerOfTwo() * i11);
                }
                jArrM5034unboximpl = m127minusj68ebKY$bignum(jArrM5034unboximpl, jArrM153shlGERUpyg$bignum2);
                if (i12 < 0) {
                    break;
                }
                j11 = j10;
                i11 = i12;
            }
        } else {
            j10 = 1;
        }
        while (m84compareToGR1PJdc$bignum(jArrM5034unboximpl, jArrM5034unboximpl2) >= 0) {
            jArrM5019constructorimpl = m142plusss9iZGw$bignum(jArrM5019constructorimpl, j10);
            jArrM5034unboximpl = m127minusj68ebKY$bignum(jArrM5034unboximpl, jArrM5034unboximpl2);
        }
        return new Pair<>(s.m5018boximpl(m149removeLeadingZerosJIhQxVY(jArrM5019constructorimpl)), s.m5018boximpl(m93denormalizeGERUpyg(jArrM5034unboximpl, iIntValue)));
    }

    @NotNull
    /* JADX INFO: renamed from: baseMultiply-ss9iZGw, reason: not valid java name */
    public final long[] m70baseMultiplyss9iZGw(@NotNull long[] first, long j10) {
        Intrinsics.checkNotNullParameter(first, "first");
        return m72baseMultiplyWithCorrectedSize_EW1lsA(first, j10, s.m5026getSizeimpl(first) - m90countLeadingZeroWordsQwZRm1k(first));
    }

    @NotNull
    /* JADX INFO: renamed from: baseMultiplyIntoArray-cKnQUHg, reason: not valid java name */
    public final long[] m71baseMultiplyIntoArraycKnQUHg(@NotNull long[] result, int i10, int i11, @NotNull long[] first, long j10) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(first, "first");
        throw new NotImplementedError(null, 1, null);
    }

    @NotNull
    /* JADX INFO: renamed from: baseMultiplyWithCorrectedSize-_EW1lsA, reason: not valid java name */
    public final long[] m72baseMultiplyWithCorrectedSize_EW1lsA(@NotNull long[] first, long j10, int i10) {
        Intrinsics.checkNotNullParameter(first, "first");
        long jM4997constructorimpl = r.m4997constructorimpl(m117getLowMasksVKNKU() & j10);
        long jM4997constructorimpl2 = r.m4997constructorimpl(j10 >>> 32);
        int iMo77bitLengthQwZRm1k = mo77bitLengthQwZRm1k(first) + m78bitLengthVKZWuLQ(j10);
        long[] jArrM5019constructorimpl = s.m5019constructorimpl(iMo77bitLengthQwZRm1k % 63 != 0 ? (iMo77bitLengthQwZRm1k / 63) + 1 : iMo77bitLengthQwZRm1k / 63);
        int i11 = 0;
        int i12 = 0;
        long jM4997constructorimpl3 = 0;
        while (i11 < i10) {
            long jM4997constructorimpl4 = r.m4997constructorimpl(s.m5025getsVKNKU(first, i11) & m117getLowMasksVKNKU());
            long jM4997constructorimpl5 = r.m4997constructorimpl(s.m5025getsVKNKU(first, i11) >>> 32);
            i11++;
            long jM4997constructorimpl6 = r.m4997constructorimpl(jM4997constructorimpl4 * jM4997constructorimpl);
            long jM4997constructorimpl7 = r.m4997constructorimpl(jM4997constructorimpl6 >>> 63);
            long jM4997constructorimpl8 = r.m4997constructorimpl(jM4997constructorimpl3 + r.m4997constructorimpl(jM4997constructorimpl6 & m114getBaseMasksVKNKU()));
            long jM4997constructorimpl9 = r.m4997constructorimpl(jM4997constructorimpl7 + r.m4997constructorimpl(jM4997constructorimpl8 >>> 63));
            long jM4997constructorimpl10 = r.m4997constructorimpl(jM4997constructorimpl8 & m114getBaseMasksVKNKU());
            long jM4997constructorimpl11 = r.m4997constructorimpl(r.m4997constructorimpl(jM4997constructorimpl4 * jM4997constructorimpl2) + r.m4997constructorimpl(jM4997constructorimpl * jM4997constructorimpl5));
            long jM4997constructorimpl12 = r.m4997constructorimpl(jM4997constructorimpl9 + r.m4997constructorimpl(jM4997constructorimpl11 >>> 31));
            long jM4997constructorimpl13 = r.m4997constructorimpl(jM4997constructorimpl10 + r.m4997constructorimpl(r.m4997constructorimpl(jM4997constructorimpl11 << 32) & m114getBaseMasksVKNKU()));
            long jM4997constructorimpl14 = r.m4997constructorimpl(jM4997constructorimpl12 + r.m4997constructorimpl(jM4997constructorimpl13 >>> 63));
            s.m5030setk8EXiF4(jArrM5019constructorimpl, i12, r.m4997constructorimpl(jM4997constructorimpl13 & m114getBaseMasksVKNKU()));
            jM4997constructorimpl3 = r.m4997constructorimpl(jM4997constructorimpl14 + r.m4997constructorimpl(r.m4997constructorimpl(jM4997constructorimpl5 * jM4997constructorimpl2) << 1));
            i12++;
        }
        if (jM4997constructorimpl3 != 0) {
            s.m5030setk8EXiF4(jArrM5019constructorimpl, i12, jM4997constructorimpl3);
        }
        return jArrM5019constructorimpl;
    }

    @NotNull
    /* JADX INFO: renamed from: basecaseMultiply-j68ebKY, reason: not valid java name */
    public final long[] m73basecaseMultiplyj68ebKY(@NotNull long[] first, @NotNull long[] second) {
        Intrinsics.checkNotNullParameter(first, "first");
        Intrinsics.checkNotNullParameter(second, "second");
        return a(first, second, s.m5026getSizeimpl(first) - m90countLeadingZeroWordsQwZRm1k(first), s.m5026getSizeimpl(second) - m90countLeadingZeroWordsQwZRm1k(second));
    }

    @NotNull
    /* JADX INFO: renamed from: basecaseSqrt-QwZRm1k$bignum, reason: not valid java name */
    public final Pair<s, s> m74basecaseSqrtQwZRm1k$bignum(@NotNull long[] operand) {
        Intrinsics.checkNotNullParameter(operand, "operand");
        long[] jArrM156sqrtIntJIhQxVY$bignum = m156sqrtIntJIhQxVY$bignum(operand);
        return new Pair<>(s.m5018boximpl(jArrM156sqrtIntJIhQxVY$bignum), s.m5018boximpl(m127minusj68ebKY$bignum(operand, m159timesj68ebKY$bignum(jArrM156sqrtIntJIhQxVY$bignum, jArrM156sqrtIntJIhQxVY$bignum))));
    }

    @NotNull
    /* JADX INFO: renamed from: basicDivide2-GR1PJdc, reason: not valid java name */
    public final Pair<s, s> m75basicDivide2GR1PJdc(@NotNull long[] unnormalizedDividend, @NotNull long[] unnormalizedDivisor) {
        Intrinsics.checkNotNullParameter(unnormalizedDividend, "unnormalizedDividend");
        Intrinsics.checkNotNullParameter(unnormalizedDivisor, "unnormalizedDivisor");
        Triple<s, s, Integer> tripleM131normalizeGR1PJdc = m131normalizeGR1PJdc(unnormalizedDividend, unnormalizedDivisor);
        long[] jArrM5034unboximpl = tripleM131normalizeGR1PJdc.component1().m5034unboximpl();
        long[] jArrM5034unboximpl2 = tripleM131normalizeGR1PJdc.component2().m5034unboximpl();
        int iIntValue = tripleM131normalizeGR1PJdc.component3().intValue();
        int iM5026getSizeimpl = s.m5026getSizeimpl(jArrM5034unboximpl) - s.m5026getSizeimpl(jArrM5034unboximpl2);
        long[] jArrM153shlGERUpyg$bignum = m153shlGERUpyg$bignum(jArrM5034unboximpl2, f170h * iM5026getSizeimpl);
        int i10 = iM5026getSizeimpl + 1;
        long[] jArr = new long[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            jArr[i11] = 0;
        }
        long[] jArrM5020constructorimpl = s.m5020constructorimpl(jArr);
        if (m84compareToGR1PJdc$bignum(jArrM5034unboximpl, jArrM153shlGERUpyg$bignum) > 0) {
            s.m5030setk8EXiF4(jArrM5020constructorimpl, iM5026getSizeimpl, 1L);
            jArrM5034unboximpl = m127minusj68ebKY$bignum(jArrM5034unboximpl, jArrM153shlGERUpyg$bignum);
        }
        mo123getZEROY2RjT0g();
        mo123getZEROY2RjT0g();
        mo123getZEROY2RjT0g();
        mo123getZEROY2RjT0g();
        int i12 = iM5026getSizeimpl - 1;
        if (i12 >= 0) {
            while (true) {
                int i13 = i12 - 1;
                BigInteger32Arithmetic bigInteger32Arithmetic = BigInteger32Arithmetic.INSTANCE;
                s.m5030setk8EXiF4(jArrM5020constructorimpl, i12, s.m5025getsVKNKU(m126minj68ebKY(m102from32BitehPNNiw$bignum(bigInteger32Arithmetic.mo4096divideYnv0uTE(m161to32BitkqpWZOw$bignum(s.m5020constructorimpl(p.copyOfRange(jArrM5034unboximpl, s.m5026getSizeimpl(jArrM5034unboximpl2) - 1, s.m5026getSizeimpl(jArrM5034unboximpl2) + 1))), m161to32BitkqpWZOw$bignum(new long[]{s.m5025getsVKNKU(jArrM5034unboximpl2, s.m5026getSizeimpl(jArrM5034unboximpl2) - 1)})).getFirst().m4994unboximpl()), m115getBaseMaskArrayY2RjT0g()), 0));
                long[] jArrM153shlGERUpyg$bignum2 = m153shlGERUpyg$bignum(jArrM5034unboximpl2, bigInteger32Arithmetic.getWordSizeInBits() * i12);
                long[] jArrM153shlGERUpyg$bignum3 = m153shlGERUpyg$bignum(m160timesss9iZGw$bignum(jArrM5034unboximpl2, s.m5025getsVKNKU(jArrM5020constructorimpl, i12)), f170h * i12);
                if (m84compareToGR1PJdc$bignum(jArrM153shlGERUpyg$bignum3, jArrM5034unboximpl) > 0) {
                    long[] jArrM127minusj68ebKY$bignum = m127minusj68ebKY$bignum(jArrM153shlGERUpyg$bignum3, jArrM5034unboximpl);
                    while (m84compareToGR1PJdc$bignum(jArrM127minusj68ebKY$bignum, jArrM153shlGERUpyg$bignum3) > 0) {
                        s.m5030setk8EXiF4(jArrM5020constructorimpl, i12, r.m4997constructorimpl(s.m5025getsVKNKU(jArrM5020constructorimpl, i12) - r.m4997constructorimpl(((long) 1) & 4294967295L)));
                        jArrM127minusj68ebKY$bignum = m127minusj68ebKY$bignum(jArrM127minusj68ebKY$bignum, jArrM153shlGERUpyg$bignum2);
                    }
                    jArrM5034unboximpl = m153shlGERUpyg$bignum(m127minusj68ebKY$bignum(jArrM5034unboximpl, m160timesss9iZGw$bignum(jArrM5034unboximpl2, s.m5025getsVKNKU(jArrM5020constructorimpl, i12))), i12 * BigInteger32Arithmetic.INSTANCE.getWordSizeInBits());
                } else {
                    jArrM5034unboximpl = m127minusj68ebKY$bignum(jArrM5034unboximpl, jArrM153shlGERUpyg$bignum3);
                }
                if (i13 < 0) {
                    break;
                }
                i12 = i13;
            }
        }
        return new Pair<>(s.m5018boximpl(m149removeLeadingZerosJIhQxVY(jArrM5020constructorimpl)), s.m5018boximpl(m93denormalizeGERUpyg(jArrM5034unboximpl, iIntValue)));
    }

    @Override // com.ionspin.kotlin.bignum.integer.b
    /* JADX INFO: renamed from: bitAt-tBf0fek, reason: not valid java name */
    public boolean mo76bitAttBf0fek(@NotNull long[] operand, long j10) {
        Intrinsics.checkNotNullParameter(operand, "operand");
        long j11 = 63;
        long j12 = j10 / j11;
        if (j12 > 2147483647L) {
            throw new RuntimeException("Invalid bit index, too large, cannot access word (Word position > Int.MAX_VALUE");
        }
        if (j12 >= s.m5026getSizeimpl(operand)) {
            return false;
        }
        return r.m4997constructorimpl(r.m4997constructorimpl(1 << ((int) (j10 % j11))) & s.m5025getsVKNKU(operand, (int) j12)) != 0;
    }

    @Override // com.ionspin.kotlin.bignum.integer.b
    /* JADX INFO: renamed from: bitLength-QwZRm1k, reason: not valid java name */
    public int mo77bitLengthQwZRm1k(@NotNull long[] value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (d(value)) {
            return 0;
        }
        int iM5026getSizeimpl = (s.m5026getSizeimpl(value) - m90countLeadingZeroWordsQwZRm1k(value)) - 1;
        return m78bitLengthVKZWuLQ(s.m5025getsVKNKU(value, iM5026getSizeimpl)) + (iM5026getSizeimpl * 63);
    }

    /* JADX INFO: renamed from: bitLength-VKZWuLQ, reason: not valid java name */
    public final int m78bitLengthVKZWuLQ(long j10) {
        return 63 - mo136numberOfLeadingZerosInAWordVKZWuLQ(j10);
    }

    /* JADX INFO: renamed from: bitLengthFor64BitArray-QwZRm1k, reason: not valid java name */
    public final int m79bitLengthFor64BitArrayQwZRm1k(@NotNull long[] value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (d(value)) {
            return 0;
        }
        return m80bitLengthFor64BitWordVKZWuLQ(s.m5025getsVKNKU(value, s.m5026getSizeimpl(value) - 1)) + ((s.m5026getSizeimpl(value) - 1) * 64);
    }

    /* JADX INFO: renamed from: bitLengthFor64BitWord-VKZWuLQ, reason: not valid java name */
    public final int m80bitLengthFor64BitWordVKZWuLQ(long j10) {
        return 64 - m135numberOfLeadingZeroesInA64BitWordVKZWuLQ(j10);
    }

    public final long[] c(long[] jArr, long[] jArr2) {
        while (true) {
            long[] jArr3 = jArr2;
            long[] jArr4 = jArr;
            jArr = jArr3;
            if (d(jArr)) {
                return jArr4;
            }
            jArr2 = m147remj68ebKY$bignum(jArr4, jArr);
        }
    }

    /* JADX INFO: renamed from: combaMultiply-GR1PJdc, reason: not valid java name */
    public final void m81combaMultiplyGR1PJdc(@NotNull long[] first, @NotNull long[] second) {
        Intrinsics.checkNotNullParameter(first, "first");
        Intrinsics.checkNotNullParameter(second, "second");
    }

    @Override // com.ionspin.kotlin.bignum.integer.b
    /* JADX INFO: renamed from: compare-GR1PJdc, reason: not valid java name */
    public int mo82compareGR1PJdc(@NotNull long[] first, @NotNull long[] second) {
        Intrinsics.checkNotNullParameter(first, "first");
        Intrinsics.checkNotNullParameter(second, "second");
        return m85compareWithStartIndexesMccmUSY(first, second, s.m5026getSizeimpl(first) - m90countLeadingZeroWordsQwZRm1k(first), s.m5026getSizeimpl(second) - m90countLeadingZeroWordsQwZRm1k(second));
    }

    /* JADX INFO: renamed from: compareTo-3yFGk1Y$bignum, reason: not valid java name */
    public final int m83compareTo3yFGk1Y$bignum(@NotNull long[] receiver, long j10) {
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        return mo82compareGR1PJdc(receiver, new long[]{j10});
    }

    /* JADX INFO: renamed from: compareTo-GR1PJdc$bignum, reason: not valid java name */
    public final int m84compareToGR1PJdc$bignum(@NotNull long[] receiver, @NotNull long[] other) {
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        Intrinsics.checkNotNullParameter(other, "other");
        return mo82compareGR1PJdc(receiver, other);
    }

    /* JADX INFO: renamed from: compareWithStartIndexes-MccmUSY, reason: not valid java name */
    public final int m85compareWithStartIndexesMccmUSY(@NotNull long[] first, @NotNull long[] second, int i10, int i11) {
        boolean z10;
        boolean z11;
        Intrinsics.checkNotNullParameter(first, "first");
        Intrinsics.checkNotNullParameter(second, "second");
        if (i10 > i11) {
            return 1;
        }
        if (i11 > i10) {
            return -1;
        }
        int i12 = i10 - 1;
        while (true) {
            if (i12 < 0) {
                z10 = false;
                z11 = true;
                break;
            }
            if (Long.compare(s.m5025getsVKNKU(first, i12) ^ Long.MIN_VALUE, s.m5025getsVKNKU(second, i12) ^ Long.MIN_VALUE) > 0) {
                z11 = false;
                z10 = true;
                break;
            }
            if (Long.compare(s.m5025getsVKNKU(first, i12) ^ Long.MIN_VALUE, s.m5025getsVKNKU(second, i12) ^ Long.MIN_VALUE) < 0) {
                z11 = false;
                z10 = false;
                break;
            }
            i12--;
        }
        if (z11) {
            return 0;
        }
        return z10 ? 1 : -1;
    }

    @NotNull
    /* JADX INFO: renamed from: convertFrom32BitRepresentation-ehPNNiw$bignum, reason: not valid java name */
    public final long[] m86convertFrom32BitRepresentationehPNNiw$bignum(@NotNull int[] operand) {
        Intrinsics.checkNotNullParameter(operand, "operand");
        if (q.m4986getSizeimpl(operand) == 0) {
            return mo123getZEROY2RjT0g();
        }
        if (q.m4986getSizeimpl(operand) == 1) {
            return new long[]{r.m4997constructorimpl(((long) q.m4985getpVg5ArA(operand, 0)) & 4294967295L)};
        }
        int iMo4094bitLengthajY9A = BigInteger32Arithmetic.INSTANCE.mo4094bitLengthajY9A(operand);
        int i10 = iMo4094bitLengthajY9A % 63 == 0 ? iMo4094bitLengthajY9A / 63 : (iMo4094bitLengthajY9A / 63) + 1;
        long[] jArrM5019constructorimpl = s.m5019constructorimpl(i10);
        if (i10 > 0) {
            int i11 = 0;
            while (true) {
                int i12 = i11 + 1;
                int i13 = i11 % 32;
                int i14 = (i11 * 2) - (i11 / 32);
                if (i10 == 2) {
                    s.m5030setk8EXiF4(jArrM5019constructorimpl, 0, r.m4997constructorimpl(r.m4997constructorimpl(((long) q.m4985getpVg5ArA(operand, 0)) & 4294967295L) | r.m4997constructorimpl(r.m4997constructorimpl(r.m4997constructorimpl(((long) q.m4985getpVg5ArA(operand, 1)) & 4294967295L) << 32) & m116getHighMasksVKNKU())));
                    if (q.m4986getSizeimpl(operand) == 4) {
                        s.m5030setk8EXiF4(jArrM5019constructorimpl, 1, r.m4997constructorimpl(r.m4997constructorimpl(r.m4997constructorimpl(r.m4997constructorimpl(((long) q.m4985getpVg5ArA(operand, 1)) & 4294967295L) >>> 31) | r.m4997constructorimpl(r.m4997constructorimpl(((long) q.m4985getpVg5ArA(operand, 2)) & 4294967295L) << 1)) | r.m4997constructorimpl(r.m4997constructorimpl(((long) q.m4985getpVg5ArA(operand, 3)) & 4294967295L) << 33)));
                    } else {
                        s.m5030setk8EXiF4(jArrM5019constructorimpl, 1, r.m4997constructorimpl(r.m4997constructorimpl(r.m4997constructorimpl(((long) q.m4985getpVg5ArA(operand, 1)) & 4294967295L) >>> 31) | r.m4997constructorimpl(r.m4997constructorimpl(((long) q.m4985getpVg5ArA(operand, 2)) & 4294967295L) << 1)));
                    }
                } else if (i11 == 0) {
                    s.m5030setk8EXiF4(jArrM5019constructorimpl, i11, r.m4997constructorimpl(r.m4997constructorimpl(((long) q.m4985getpVg5ArA(operand, 0)) & 4294967295L) | r.m4997constructorimpl(r.m4997constructorimpl(r.m4997constructorimpl(((long) q.m4985getpVg5ArA(operand, 1)) & 4294967295L) << 32) & m116getHighMasksVKNKU())));
                } else if (1 <= i11 && i11 < i10 - 1) {
                    s.m5030setk8EXiF4(jArrM5019constructorimpl, i11, r.m4997constructorimpl(r.m4997constructorimpl(r.m4997constructorimpl(r.m4997constructorimpl(((long) q.m4985getpVg5ArA(operand, i14 + 1)) & 4294967295L) << (i13 + 32)) & m116getHighMasksVKNKU()) | r.m4997constructorimpl(r.m4997constructorimpl(r.m4997constructorimpl(((long) q.m4985getpVg5ArA(operand, i14 - 1)) & 4294967295L) >>> (32 - i13)) | r.m4997constructorimpl(r.m4997constructorimpl(((long) q.m4985getpVg5ArA(operand, i14)) & 4294967295L) << i13))));
                } else if (i11 == i10 - 1) {
                    if (i14 < q.m4986getSizeimpl(operand)) {
                        s.m5030setk8EXiF4(jArrM5019constructorimpl, i11, r.m4997constructorimpl(r.m4997constructorimpl(r.m4997constructorimpl(((long) q.m4985getpVg5ArA(operand, i14)) & 4294967295L) << i13) | r.m4997constructorimpl(r.m4997constructorimpl(((long) q.m4985getpVg5ArA(operand, i14 - 1)) & 4294967295L) >>> (32 - i13))));
                    } else {
                        s.m5030setk8EXiF4(jArrM5019constructorimpl, i11, r.m4997constructorimpl(r.m4997constructorimpl(((long) q.m4985getpVg5ArA(operand, i14 - 1)) & 4294967295L) >>> (32 - i13)));
                    }
                }
                if (i12 >= i10) {
                    break;
                }
                i11 = i12;
            }
        }
        return jArrM5019constructorimpl;
    }

    @NotNull
    /* JADX INFO: renamed from: convertFrom64BitRepresentation-JIhQxVY$bignum, reason: not valid java name */
    public final long[] m87convertFrom64BitRepresentationJIhQxVY$bignum(@NotNull long[] operand) {
        Intrinsics.checkNotNullParameter(operand, "operand");
        if (s.m5026getSizeimpl(operand) == 0) {
            return mo123getZEROY2RjT0g();
        }
        if (s.m5026getSizeimpl(operand) == 1) {
            long[] jArrM5019constructorimpl = s.m5019constructorimpl(2);
            s.m5030setk8EXiF4(jArrM5019constructorimpl, 0, r.m4997constructorimpl(s.m5025getsVKNKU(operand, 0) & m114getBaseMasksVKNKU()));
            s.m5030setk8EXiF4(jArrM5019constructorimpl, 1, r.m4997constructorimpl(s.m5025getsVKNKU(operand, 0) >>> 63));
            return jArrM5019constructorimpl;
        }
        int iM79bitLengthFor64BitArrayQwZRm1k = m79bitLengthFor64BitArrayQwZRm1k(operand);
        int i10 = iM79bitLengthFor64BitArrayQwZRm1k % 63 == 0 ? iM79bitLengthFor64BitArrayQwZRm1k / 63 : (iM79bitLengthFor64BitArrayQwZRm1k / 63) + 1;
        if (i10 == 2) {
            long[] jArrM5019constructorimpl2 = s.m5019constructorimpl(2);
            s.m5030setk8EXiF4(jArrM5019constructorimpl2, 0, r.m4997constructorimpl(s.m5025getsVKNKU(operand, 0) & m114getBaseMasksVKNKU()));
            s.m5030setk8EXiF4(jArrM5019constructorimpl2, 1, r.m4997constructorimpl(r.m4997constructorimpl(s.m5025getsVKNKU(operand, 0) >>> 63) | r.m4997constructorimpl(s.m5025getsVKNKU(operand, 1) << 1)));
            return jArrM5019constructorimpl2;
        }
        long[] jArrM5019constructorimpl3 = s.m5019constructorimpl(i10);
        if (i10 > 0) {
            int i11 = 0;
            while (true) {
                int i12 = i11 + 1;
                int i13 = i11 % 64;
                int i14 = i11 - (i11 / 64);
                if (i11 == 0) {
                    s.m5030setk8EXiF4(jArrM5019constructorimpl3, i11, r.m4997constructorimpl(s.m5025getsVKNKU(operand, 0) & m114getBaseMasksVKNKU()));
                } else if (1 <= i11 && i11 < i10 - 1) {
                    s.m5030setk8EXiF4(jArrM5019constructorimpl3, i11, i13 > 0 ? r.m4997constructorimpl(r.m4997constructorimpl(r.m4997constructorimpl(s.m5025getsVKNKU(operand, i14) << i13) | r.m4997constructorimpl(s.m5025getsVKNKU(operand, i14 - 1) >>> (64 - i13))) & m114getBaseMasksVKNKU()) : r.m4997constructorimpl(r.m4997constructorimpl(s.m5025getsVKNKU(operand, i14) << i13) & m114getBaseMasksVKNKU()));
                } else if (i11 == i10 - 1) {
                    if (i14 < s.m5026getSizeimpl(operand)) {
                        s.m5030setk8EXiF4(jArrM5019constructorimpl3, i11, i13 > 0 ? r.m4997constructorimpl(r.m4997constructorimpl(r.m4997constructorimpl(s.m5025getsVKNKU(operand, i14) << i13) | r.m4997constructorimpl(s.m5025getsVKNKU(operand, i14 - 1) >>> (64 - i13))) & m114getBaseMasksVKNKU()) : r.m4997constructorimpl(r.m4997constructorimpl(s.m5025getsVKNKU(operand, i14) << i13) & m114getBaseMasksVKNKU()));
                    } else {
                        s.m5030setk8EXiF4(jArrM5019constructorimpl3, i11, i13 > 0 ? r.m4997constructorimpl(s.m5025getsVKNKU(operand, i14 - 1) >>> (64 - i13)) : 0L);
                    }
                }
                if (i12 >= i10) {
                    break;
                }
                i11 = i12;
            }
        }
        return jArrM5019constructorimpl3;
    }

    @NotNull
    /* JADX INFO: renamed from: convertTo32BitRepresentation-kqpWZOw$bignum, reason: not valid java name */
    public final int[] m88convertTo32BitRepresentationkqpWZOw$bignum(@NotNull long[] operand) {
        Intrinsics.checkNotNullParameter(operand, "operand");
        long[] jArrM89convertTo64BitRepresentationJIhQxVY$bignum = m89convertTo64BitRepresentationJIhQxVY$bignum(operand);
        int[] iArrM4979constructorimpl = q.m4979constructorimpl(s.m5026getSizeimpl(jArrM89convertTo64BitRepresentationJIhQxVY$bignum) * 2);
        int iM5026getSizeimpl = s.m5026getSizeimpl(jArrM89convertTo64BitRepresentationJIhQxVY$bignum);
        if (iM5026getSizeimpl > 0) {
            int i10 = 0;
            while (true) {
                int i11 = i10 + 1;
                int i12 = i10 * 2;
                q.m4990setVXSXFK8(iArrM4979constructorimpl, i12, kotlin.p.m4972constructorimpl((int) r.m4997constructorimpl(s.m5025getsVKNKU(jArrM89convertTo64BitRepresentationJIhQxVY$bignum, i10) & r.m4997constructorimpl(((long) BigInteger32Arithmetic.INSTANCE.m4145getBasepVg5ArA()) & 4294967295L))));
                q.m4990setVXSXFK8(iArrM4979constructorimpl, i12 + 1, kotlin.p.m4972constructorimpl((int) r.m4997constructorimpl(s.m5025getsVKNKU(jArrM89convertTo64BitRepresentationJIhQxVY$bignum, i10) >>> 32)));
                if (i11 >= iM5026getSizeimpl) {
                    break;
                }
                i10 = i11;
            }
        }
        return BigInteger32Arithmetic.INSTANCE.m4166removeLeadingZeroshkIa6DI(iArrM4979constructorimpl);
    }

    @NotNull
    /* JADX INFO: renamed from: convertTo64BitRepresentation-JIhQxVY$bignum, reason: not valid java name */
    public final long[] m89convertTo64BitRepresentationJIhQxVY$bignum(@NotNull long[] operand) {
        Intrinsics.checkNotNullParameter(operand, "operand");
        if (d(operand)) {
            return mo123getZEROY2RjT0g();
        }
        int iMo77bitLengthQwZRm1k = mo77bitLengthQwZRm1k(operand);
        int i10 = iMo77bitLengthQwZRm1k % 64 == 0 ? iMo77bitLengthQwZRm1k / 64 : (iMo77bitLengthQwZRm1k / 64) + 1;
        long[] jArrM5019constructorimpl = s.m5019constructorimpl(i10);
        if (i10 > 0) {
            int i11 = 0;
            while (true) {
                int i12 = i11 + 1;
                int i13 = i11 % 63;
                int i14 = (i11 / 63) + i11;
                int i15 = i14 + 1;
                if (i15 < s.m5026getSizeimpl(operand)) {
                    s.m5030setk8EXiF4(jArrM5019constructorimpl, i11, r.m4997constructorimpl(r.m4997constructorimpl(s.m5025getsVKNKU(operand, i15) << (63 - i13)) | r.m4997constructorimpl(s.m5025getsVKNKU(operand, i14) >>> i13)));
                } else {
                    s.m5030setk8EXiF4(jArrM5019constructorimpl, i11, r.m4997constructorimpl(s.m5025getsVKNKU(operand, i14) >>> i13));
                }
                if (i12 >= i10) {
                    break;
                }
                i11 = i12;
            }
        }
        return m149removeLeadingZerosJIhQxVY(jArrM5019constructorimpl);
    }

    /* JADX INFO: renamed from: countLeadingZeroWords-QwZRm1k, reason: not valid java name */
    public final int m90countLeadingZeroWordsQwZRm1k(@NotNull long[] bigInteger) {
        Intrinsics.checkNotNullParameter(bigInteger, "bigInteger");
        int iM5026getSizeimpl = s.m5026getSizeimpl(bigInteger) - 1;
        if (iM5026getSizeimpl <= 0) {
            return 0;
        }
        long jM5025getsVKNKU = s.m5025getsVKNKU(bigInteger, iM5026getSizeimpl);
        while (jM5025getsVKNKU == 0 && iM5026getSizeimpl > 0) {
            iM5026getSizeimpl--;
            jM5025getsVKNKU = s.m5025getsVKNKU(bigInteger, iM5026getSizeimpl);
        }
        if (s.m5025getsVKNKU(bigInteger, iM5026getSizeimpl) == 0) {
            iM5026getSizeimpl--;
        }
        return (s.m5026getSizeimpl(bigInteger) - iM5026getSizeimpl) - 1;
    }

    public final boolean d(long[] jArr) {
        if (s.m5024equalsimpl0(jArr, mo123getZEROY2RjT0g())) {
            return true;
        }
        return (s.m5026getSizeimpl(jArr) == 1 && s.m5025getsVKNKU(jArr, 0) == 0) || s.m5026getSizeimpl(jArr) - m90countLeadingZeroWordsQwZRm1k(jArr) == 0;
    }

    @NotNull
    /* JADX INFO: renamed from: d1ReciprocalRecursive-QwZRm1k, reason: not valid java name */
    public final Pair<s, s> m91d1ReciprocalRecursiveQwZRm1k(@NotNull long[] a10) {
        long[] jArrM127minusj68ebKY$bignum;
        Intrinsics.checkNotNullParameter(a10, "a");
        int iMo77bitLengthQwZRm1k = mo77bitLengthQwZRm1k(a10);
        if (iMo77bitLengthQwZRm1k > 63) {
            iMo77bitLengthQwZRm1k -= 63;
        }
        if (iMo77bitLengthQwZRm1k <= 30) {
            long jM4997constructorimpl = r.m4997constructorimpl(1 << (iMo77bitLengthQwZRm1k * 2));
            long jM5025getsVKNKU = s.m5025getsVKNKU(a10, 0);
            long jA = a8.a.a(jM4997constructorimpl, jM5025getsVKNKU);
            return new Pair<>(s.m5018boximpl(new long[]{jA}), s.m5018boximpl(new long[]{r.m4997constructorimpl(jM4997constructorimpl - r.m4997constructorimpl(jM5025getsVKNKU * jA))}));
        }
        int iFloor = (int) Math.floor(((double) (iMo77bitLengthQwZRm1k - 1)) / ((double) 2));
        int i10 = iMo77bitLengthQwZRm1k - iFloor;
        long[] jArrM127minusj68ebKY$bignum2 = m127minusj68ebKY$bignum(m153shlGERUpyg$bignum(mo118getONEY2RjT0g(), iFloor), mo118getONEY2RjT0g());
        long[] jArrM154shrGERUpyg$bignum = m154shrGERUpyg$bignum(a10, iFloor);
        long[] jArrMo67andj68ebKY = mo67andj68ebKY(a10, jArrM127minusj68ebKY$bignum2);
        Pair<s, s> pairM91d1ReciprocalRecursiveQwZRm1k = m91d1ReciprocalRecursiveQwZRm1k(jArrM154shrGERUpyg$bignum);
        long[] jArrM5034unboximpl = pairM91d1ReciprocalRecursiveQwZRm1k.component1().m5034unboximpl();
        long[] jArrM5034unboximpl2 = pairM91d1ReciprocalRecursiveQwZRm1k.component2().m5034unboximpl();
        long[] jArrM159timesj68ebKY$bignum = m159timesj68ebKY$bignum(jArrMo67andj68ebKY, jArrM5034unboximpl);
        long[] jArrM153shlGERUpyg$bignum = m153shlGERUpyg$bignum(jArrM5034unboximpl2, iFloor);
        if (m84compareToGR1PJdc$bignum(jArrM153shlGERUpyg$bignum, jArrM159timesj68ebKY$bignum) >= 0) {
            jArrM127minusj68ebKY$bignum = m127minusj68ebKY$bignum(jArrM153shlGERUpyg$bignum, jArrM159timesj68ebKY$bignum);
        } else {
            jArrM5034unboximpl = m127minusj68ebKY$bignum(jArrM5034unboximpl, mo118getONEY2RjT0g());
            jArrM127minusj68ebKY$bignum = m127minusj68ebKY$bignum(m141plusj68ebKY$bignum(jArrM153shlGERUpyg$bignum, a10), jArrM159timesj68ebKY$bignum);
        }
        long[] jArrM154shrGERUpyg$bignum2 = m154shrGERUpyg$bignum(m159timesj68ebKY$bignum(jArrM5034unboximpl, m154shrGERUpyg$bignum(jArrM127minusj68ebKY$bignum, i10)), i10);
        long[] jArrM141plusj68ebKY$bignum = m141plusj68ebKY$bignum(m153shlGERUpyg$bignum(jArrM5034unboximpl, iFloor), jArrM154shrGERUpyg$bignum2);
        long[] jArrM127minusj68ebKY$bignum3 = m127minusj68ebKY$bignum(m153shlGERUpyg$bignum(jArrM127minusj68ebKY$bignum, iFloor), m159timesj68ebKY$bignum(a10, jArrM154shrGERUpyg$bignum2));
        if (m84compareToGR1PJdc$bignum(jArrM127minusj68ebKY$bignum3, a10) >= 0) {
            jArrM141plusj68ebKY$bignum = m141plusj68ebKY$bignum(jArrM141plusj68ebKY$bignum, mo118getONEY2RjT0g());
            jArrM127minusj68ebKY$bignum3 = m127minusj68ebKY$bignum(jArrM127minusj68ebKY$bignum3, a10);
            if (m84compareToGR1PJdc$bignum(jArrM127minusj68ebKY$bignum3, a10) >= 0) {
                jArrM141plusj68ebKY$bignum = m141plusj68ebKY$bignum(jArrM141plusj68ebKY$bignum, mo118getONEY2RjT0g());
                jArrM127minusj68ebKY$bignum3 = m127minusj68ebKY$bignum(jArrM127minusj68ebKY$bignum3, a10);
            }
        }
        return new Pair<>(s.m5018boximpl(jArrM141plusj68ebKY$bignum), s.m5018boximpl(jArrM127minusj68ebKY$bignum3));
    }

    @NotNull
    /* JADX INFO: renamed from: d1ReciprocalRecursiveWordVersion-QwZRm1k, reason: not valid java name */
    public final Pair<s, s> m92d1ReciprocalRecursiveWordVersionQwZRm1k(@NotNull long[] a10) {
        long[] jArrM127minusj68ebKY$bignum;
        Intrinsics.checkNotNullParameter(a10, "a");
        int iM5026getSizeimpl = s.m5026getSizeimpl(a10);
        int i10 = iM5026getSizeimpl - 1;
        if (i10 <= 2) {
            if (i10 == 0) {
                i10 = 1;
            }
            long[] jArrM153shlGERUpyg$bignum = m153shlGERUpyg$bignum(mo118getONEY2RjT0g(), i10 * 2 * f170h);
            long[] jArrM94divj68ebKY$bignum = m94divj68ebKY$bignum(jArrM153shlGERUpyg$bignum, a10);
            return new Pair<>(s.m5018boximpl(jArrM94divj68ebKY$bignum), s.m5018boximpl(m127minusj68ebKY$bignum(jArrM153shlGERUpyg$bignum, m159timesj68ebKY$bignum(jArrM94divj68ebKY$bignum, a10))));
        }
        int iFloor = (int) Math.floor(((double) (iM5026getSizeimpl - 2)) / ((double) 2));
        int i11 = i10 - iFloor;
        long[] jArrM5020constructorimpl = s.m5020constructorimpl(p.copyOfRange(a10, (s.m5026getSizeimpl(a10) - i11) - 1, s.m5026getSizeimpl(a10)));
        long[] jArrM5020constructorimpl2 = s.m5020constructorimpl(p.copyOfRange(a10, 0, iFloor));
        Pair<s, s> pairM92d1ReciprocalRecursiveWordVersionQwZRm1k = m92d1ReciprocalRecursiveWordVersionQwZRm1k(jArrM5020constructorimpl);
        long[] jArrM5034unboximpl = pairM92d1ReciprocalRecursiveWordVersionQwZRm1k.component1().m5034unboximpl();
        long[] jArrM5034unboximpl2 = pairM92d1ReciprocalRecursiveWordVersionQwZRm1k.component2().m5034unboximpl();
        long[] jArrM159timesj68ebKY$bignum = m159timesj68ebKY$bignum(jArrM5020constructorimpl2, jArrM5034unboximpl);
        int i12 = f170h;
        long[] jArrM153shlGERUpyg$bignum2 = m153shlGERUpyg$bignum(jArrM5034unboximpl2, iFloor * i12);
        if (m84compareToGR1PJdc$bignum(jArrM153shlGERUpyg$bignum2, jArrM159timesj68ebKY$bignum) >= 0) {
            jArrM127minusj68ebKY$bignum = m127minusj68ebKY$bignum(jArrM153shlGERUpyg$bignum2, jArrM159timesj68ebKY$bignum);
        } else {
            jArrM5034unboximpl = m127minusj68ebKY$bignum(jArrM5034unboximpl, mo118getONEY2RjT0g());
            jArrM127minusj68ebKY$bignum = m127minusj68ebKY$bignum(m141plusj68ebKY$bignum(jArrM153shlGERUpyg$bignum2, a10), jArrM159timesj68ebKY$bignum);
        }
        long[] jArrM154shrGERUpyg$bignum = m154shrGERUpyg$bignum(m159timesj68ebKY$bignum(jArrM5034unboximpl, m154shrGERUpyg$bignum(jArrM127minusj68ebKY$bignum, i11 * i12)), i11 * i12);
        long[] jArrM141plusj68ebKY$bignum = m141plusj68ebKY$bignum(m153shlGERUpyg$bignum(jArrM5034unboximpl, iFloor * i12), jArrM154shrGERUpyg$bignum);
        long[] jArrM127minusj68ebKY$bignum2 = m127minusj68ebKY$bignum(m153shlGERUpyg$bignum(jArrM127minusj68ebKY$bignum, iFloor * i12), m159timesj68ebKY$bignum(a10, jArrM154shrGERUpyg$bignum));
        if (m84compareToGR1PJdc$bignum(jArrM127minusj68ebKY$bignum2, a10) >= 0) {
            jArrM141plusj68ebKY$bignum = m141plusj68ebKY$bignum(jArrM141plusj68ebKY$bignum, mo118getONEY2RjT0g());
            jArrM127minusj68ebKY$bignum2 = m127minusj68ebKY$bignum(jArrM127minusj68ebKY$bignum2, a10);
            if (m84compareToGR1PJdc$bignum(jArrM127minusj68ebKY$bignum2, a10) >= 0) {
                jArrM141plusj68ebKY$bignum = m141plusj68ebKY$bignum(jArrM141plusj68ebKY$bignum, mo118getONEY2RjT0g());
                jArrM127minusj68ebKY$bignum2 = m127minusj68ebKY$bignum(jArrM127minusj68ebKY$bignum2, a10);
            }
        }
        return new Pair<>(s.m5018boximpl(jArrM141plusj68ebKY$bignum), s.m5018boximpl(jArrM127minusj68ebKY$bignum2));
    }

    @NotNull
    /* JADX INFO: renamed from: denormalize-GERUpyg, reason: not valid java name */
    public final long[] m93denormalizeGERUpyg(@NotNull long[] remainderNormalized, int i10) {
        Intrinsics.checkNotNullParameter(remainderNormalized, "remainderNormalized");
        return m154shrGERUpyg$bignum(remainderNormalized, i10);
    }

    @NotNull
    public final a div$bignum(@NotNull a aVar, @NotNull a other) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        return i(aVar, other);
    }

    @NotNull
    /* JADX INFO: renamed from: div-j68ebKY$bignum, reason: not valid java name */
    public final long[] m94divj68ebKY$bignum(@NotNull long[] receiver, @NotNull long[] other) {
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        Intrinsics.checkNotNullParameter(other, "other");
        return mo96divideGR1PJdc(receiver, other).getFirst().m5034unboximpl();
    }

    @NotNull
    /* JADX INFO: renamed from: div-ss9iZGw$bignum, reason: not valid java name */
    public final long[] m95divss9iZGw$bignum(@NotNull long[] receiver, long j10) {
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        return mo96divideGR1PJdc(receiver, new long[]{j10}).getFirst().m5034unboximpl();
    }

    @Override // com.ionspin.kotlin.bignum.integer.b
    @NotNull
    /* JADX INFO: renamed from: divide-GR1PJdc, reason: not valid java name */
    public Pair<s, s> mo96divideGR1PJdc(@NotNull long[] first, @NotNull long[] second) {
        Intrinsics.checkNotNullParameter(first, "first");
        Intrinsics.checkNotNullParameter(second, "second");
        return m69baseDivideGR1PJdc(first, second);
    }

    @NotNull
    /* JADX INFO: renamed from: divrem-GR1PJdc$bignum, reason: not valid java name */
    public final Pair<s, s> m97divremGR1PJdc$bignum(@NotNull long[] receiver, @NotNull long[] other) {
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        Intrinsics.checkNotNullParameter(other, "other");
        return mo96divideGR1PJdc(receiver, other);
    }

    public final long[] e(long[] jArr, long[] jArr2, int i10, int i11) {
        boolean z10 = true;
        DefaultConstructorMarker defaultConstructorMarker = null;
        a aVar = new a(jArr, z10, defaultConstructorMarker);
        a aVar2 = new a(jArr2, z10, defaultConstructorMarker);
        int iMax = (Math.max(i10, i11) + 1) / 2;
        long[] jArrMo118getONEY2RjT0g = mo118getONEY2RjT0g();
        int i12 = f170h;
        long[] jArrM128minusss9iZGw$bignum = m128minusss9iZGw$bignum(m153shlGERUpyg$bignum(jArrMo118getONEY2RjT0g, iMax * i12), 1L);
        a aVarM66andSIFponk$bignum = m66andSIFponk$bignum(aVar, jArrM128minusss9iZGw$bignum);
        a aVarShr$bignum = shr$bignum(aVar, iMax * i12);
        a aVarM66andSIFponk$bignum2 = m66andSIFponk$bignum(aVar2, jArrM128minusss9iZGw$bignum);
        a aVarShr$bignum2 = shr$bignum(aVar2, iMax * i12);
        a aVarTimes$bignum = times$bignum(aVarShr$bignum, aVarShr$bignum2);
        a aVarTimes$bignum2 = times$bignum(aVarM66andSIFponk$bignum, aVarM66andSIFponk$bignum2);
        return plus$bignum(plus$bignum(shl$bignum(aVarTimes$bignum, i12 * 2 * iMax), shl$bignum(minus$bignum(minus$bignum(times$bignum(plus$bignum(aVarShr$bignum, aVarM66andSIFponk$bignum), plus$bignum(aVarShr$bignum2, aVarM66andSIFponk$bignum2)), aVarTimes$bignum), aVarTimes$bignum2), i12 * iMax)), aVarTimes$bignum2).m173getUnsignedValueY2RjT0g();
    }

    @NotNull
    /* JADX INFO: renamed from: exactDivideBy3-JIhQxVY, reason: not valid java name */
    public final long[] m98exactDivideBy3JIhQxVY(@NotNull long[] operand) {
        Intrinsics.checkNotNullParameter(operand, "operand");
        return q1.toULongArray(f.m5457sliceZRhS8yI(mo130multiplyj68ebKY(operand, q1.toULongArray(s.m5018boximpl(((b8.a) b8.a.Companion.creatorForModulo(BigInteger.Companion.getONE().shl(s.m5026getSizeimpl(operand) * 63)).fromInt(3)).inverse().toBigInteger().m4088getMagnitudeY2RjT0g$bignum()))), z.getIndices(operand)));
    }

    @NotNull
    /* JADX INFO: renamed from: exactDivideBy3Better-JIhQxVY, reason: not valid java name */
    public final long[] m99exactDivideBy3BetterJIhQxVY(@NotNull long[] operand) {
        Intrinsics.checkNotNullParameter(operand, "operand");
        return operand;
    }

    @NotNull
    /* JADX INFO: renamed from: extendULongArray-9R_UfW4, reason: not valid java name */
    public final long[] m100extendULongArray9R_UfW4(@NotNull long[] original, int i10, long j10) {
        Intrinsics.checkNotNullParameter(original, "original");
        int iM5026getSizeimpl = s.m5026getSizeimpl(original) + i10;
        long[] jArr = new long[iM5026getSizeimpl];
        int i11 = 0;
        while (i11 < iM5026getSizeimpl) {
            jArr[i11] = i11 < s.m5026getSizeimpl(original) ? s.m5025getsVKNKU(original, i11) : j10;
            i11++;
        }
        return s.m5020constructorimpl(jArr);
    }

    public final long[] f(long[] jArr, long[] jArr2, int i10, int i11) {
        return (d(jArr) || d(jArr2)) ? mo123getZEROY2RjT0g() : ((i10 >= 120 || i11 >= 120) && (i10 <= 15000 || i11 < 15000)) ? e(jArr, jArr2, i10, i11) : (i10 < 15000 || i11 < 15000) ? a(jArr, jArr2, i10, i11) : m165toomCook3Multiplyj68ebKY(jArr, jArr2);
    }

    @NotNull
    /* JADX INFO: renamed from: fftMultiply-j68ebKY, reason: not valid java name */
    public final long[] m101fftMultiplyj68ebKY(@NotNull long[] first, @NotNull long[] second) {
        Intrinsics.checkNotNullParameter(first, "first");
        Intrinsics.checkNotNullParameter(second, "second");
        throw new NotImplementedError(null, 1, null);
    }

    @NotNull
    /* JADX INFO: renamed from: from32Bit-ehPNNiw$bignum, reason: not valid java name */
    public final long[] m102from32BitehPNNiw$bignum(@NotNull int[] receiver) {
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        return m86convertFrom32BitRepresentationehPNNiw$bignum(receiver);
    }

    @Override // com.ionspin.kotlin.bignum.integer.b
    @NotNull
    /* JADX INFO: renamed from: fromByte-DHQ6RzY, reason: not valid java name */
    public long[] mo103fromByteDHQ6RzY(byte b10) {
        return new long[]{r.m4997constructorimpl(Math.abs((int) b10))};
    }

    @Override // com.ionspin.kotlin.bignum.integer.b
    @NotNull
    /* JADX INFO: renamed from: fromByteArray-DHQ6RzY, reason: not valid java name */
    public long[] mo104fromByteArrayDHQ6RzY(@NotNull byte[] source) {
        Intrinsics.checkNotNullParameter(source, "source");
        return mo109fromUByteArrayS4JqeA(o.m4955constructorimpl(source));
    }

    @Override // com.ionspin.kotlin.bignum.integer.b
    @NotNull
    /* JADX INFO: renamed from: fromInt-DHQ6RzY, reason: not valid java name */
    public long[] mo105fromIntDHQ6RzY(int i10) {
        return new long[]{r.m4997constructorimpl(Math.abs(i10))};
    }

    @Override // com.ionspin.kotlin.bignum.integer.b
    @NotNull
    /* JADX INFO: renamed from: fromLong-DHQ6RzY, reason: not valid java name */
    public long[] mo106fromLongDHQ6RzY(long j10) {
        return j10 == Long.MIN_VALUE ? new long[]{0, 1} : new long[]{r.m4997constructorimpl(r.m4997constructorimpl(Math.abs(j10)) & m114getBaseMasksVKNKU())};
    }

    @Override // com.ionspin.kotlin.bignum.integer.b
    @NotNull
    /* JADX INFO: renamed from: fromShort-DHQ6RzY, reason: not valid java name */
    public long[] mo107fromShortDHQ6RzY(short s10) {
        return new long[]{r.m4997constructorimpl(Math.abs((int) s10))};
    }

    @Override // com.ionspin.kotlin.bignum.integer.b
    @NotNull
    /* JADX INFO: renamed from: fromUByte-ab45Ak8, reason: not valid java name */
    public long[] mo108fromUByteab45Ak8(byte b10) {
        return new long[]{r.m4997constructorimpl(((long) b10) & 255)};
    }

    @Override // com.ionspin.kotlin.bignum.integer.b
    @NotNull
    /* JADX INFO: renamed from: fromUByteArray-S4Jqe-A, reason: not valid java name */
    public long[] mo109fromUByteArrayS4JqeA(@NotNull byte[] source) {
        List<r> listEmptyList;
        Intrinsics.checkNotNullParameter(source, "source");
        byte[] uByteArray = q1.toUByteArray(g0.flatten(p0.reversed(p0.chunked(o.m4953boximpl(o.m4955constructorimpl(p.plus(o.m4954constructorimpl(8 - (o.m4961getSizeimpl(source) % 8)), source))), 8))));
        int iM4961getSizeimpl = o.m4961getSizeimpl(uByteArray) / 8;
        int iM4961getSizeimpl2 = o.m4961getSizeimpl(uByteArray) % 8;
        long[] jArrM5019constructorimpl = s.m5019constructorimpl(iM4961getSizeimpl + 1);
        int i10 = 0;
        if (iM4961getSizeimpl > 0) {
            int i11 = 0;
            while (true) {
                int i12 = i11 + 1;
                int i13 = 0;
                while (true) {
                    int i14 = i13 + 1;
                    s.m5030setk8EXiF4(jArrM5019constructorimpl, i11, r.m4997constructorimpl(s.m5025getsVKNKU(jArrM5019constructorimpl, i11) | r.m4997constructorimpl(r.m4997constructorimpl(((long) o.m4960getw2LRezQ(uByteArray, (i11 * 8) + i13)) & 255) << (56 - (i13 * 8)))));
                    if (i14 >= 8) {
                        break;
                    }
                    i13 = i14;
                }
                if (i12 >= iM4961getSizeimpl) {
                    break;
                }
                i11 = i12;
            }
        }
        if (iM4961getSizeimpl2 > 0) {
            while (true) {
                int i15 = i10 + 1;
                s.m5030setk8EXiF4(jArrM5019constructorimpl, s.m5026getSizeimpl(jArrM5019constructorimpl) - 1, r.m4997constructorimpl(s.m5025getsVKNKU(jArrM5019constructorimpl, s.m5026getSizeimpl(jArrM5019constructorimpl) - 1) | r.m4997constructorimpl(r.m4997constructorimpl(((long) o.m4960getw2LRezQ(uByteArray, (iM4961getSizeimpl * 8) + i10)) & 255) << (((iM4961getSizeimpl2 - 1) * 8) - (i10 * 8)))));
                if (i15 >= iM4961getSizeimpl2) {
                    break;
                }
                i10 = i15;
            }
        }
        int lastIndex = z.getLastIndex(jArrM5019constructorimpl);
        while (true) {
            if (lastIndex < 0) {
                listEmptyList = f0.emptyList();
                break;
            }
            if (s.m5025getsVKNKU(jArrM5019constructorimpl, lastIndex) != 0) {
                listEmptyList = f.m5507taker7IrZao(jArrM5019constructorimpl, lastIndex + 1);
                break;
            }
            lastIndex--;
        }
        return m87convertFrom64BitRepresentationJIhQxVY$bignum(q1.toULongArray(listEmptyList));
    }

    @Override // com.ionspin.kotlin.bignum.integer.b
    @NotNull
    /* JADX INFO: renamed from: fromUInt-kOc6_GI, reason: not valid java name */
    public long[] mo110fromUIntkOc6_GI(int i10) {
        return new long[]{r.m4997constructorimpl(((long) i10) & 4294967295L)};
    }

    @Override // com.ionspin.kotlin.bignum.integer.b
    @NotNull
    /* JADX INFO: renamed from: fromULong--GCcj4Q, reason: not valid java name */
    public long[] mo111fromULongGCcj4Q(long j10) {
        return r.m4997constructorimpl(m119getOverflowMasksVKNKU() & j10) != 0 ? new long[]{r.m4997constructorimpl(j10 & m114getBaseMasksVKNKU()), 1} : new long[]{j10};
    }

    @Override // com.ionspin.kotlin.bignum.integer.b
    @NotNull
    /* JADX INFO: renamed from: fromUShort-jOPi9CM, reason: not valid java name */
    public long[] mo112fromUShortjOPi9CM(short s10) {
        return new long[]{r.m4997constructorimpl(((long) s10) & WebSocketProtocol.PAYLOAD_SHORT_MAX)};
    }

    public final Pair g(long[] jArr) {
        int iM5026getSizeimpl = s.m5026getSizeimpl(jArr);
        int iFloor = (int) Math.floor(((double) (iM5026getSizeimpl - 1)) / ((double) 4));
        if (iFloor == 0) {
            return m74basecaseSqrtQwZRm1k$bignum(jArr);
        }
        int i10 = iM5026getSizeimpl / 4;
        int i11 = iM5026getSizeimpl % 4;
        int i12 = iFloor * 63;
        int i13 = iM5026getSizeimpl - ((i10 * 3) + i11);
        int i14 = iM5026getSizeimpl - ((i10 * 2) + i11);
        long[] jArrM5020constructorimpl = s.m5020constructorimpl(p.copyOfRange(jArr, i13, i14));
        long[] jArrM5020constructorimpl2 = s.m5020constructorimpl(p.copyOfRange(jArr, 0, i13));
        Pair pairG = g(s.m5020constructorimpl(p.copyOfRange(jArr, i14, iM5026getSizeimpl)));
        long[] jArrM5034unboximpl = ((s) pairG.component1()).m5034unboximpl();
        Pair<s, s> pairM97divremGR1PJdc$bignum = m97divremGR1PJdc$bignum(m141plusj68ebKY$bignum(m153shlGERUpyg$bignum(((s) pairG.component2()).m5034unboximpl(), i12), jArrM5020constructorimpl), m153shlGERUpyg$bignum(jArrM5034unboximpl, 1));
        long[] jArrM5034unboximpl2 = pairM97divremGR1PJdc$bignum.component1().m5034unboximpl();
        return new Pair(s.m5018boximpl(m141plusj68ebKY$bignum(m153shlGERUpyg$bignum(jArrM5034unboximpl, i12), jArrM5034unboximpl2)), s.m5018boximpl(m127minusj68ebKY$bignum(m141plusj68ebKY$bignum(m153shlGERUpyg$bignum(pairM97divremGR1PJdc$bignum.component2().m5034unboximpl(), i12), jArrM5020constructorimpl2), m159timesj68ebKY$bignum(jArrM5034unboximpl2, jArrM5034unboximpl2))));
    }

    @Override // com.ionspin.kotlin.bignum.integer.b
    @NotNull
    /* JADX INFO: renamed from: gcd-j68ebKY, reason: not valid java name */
    public long[] mo113gcdj68ebKY(@NotNull long[] first, @NotNull long[] second) {
        Intrinsics.checkNotNullParameter(first, "first");
        Intrinsics.checkNotNullParameter(second, "second");
        return (s.m5026getSizeimpl(first) > 150 || s.m5026getSizeimpl(second) > 150) ? c(first, second) : b(first, second);
    }

    /* JADX INFO: renamed from: getBaseMask-s-VKNKU, reason: not valid java name */
    public final long m114getBaseMasksVKNKU() {
        return f171i;
    }

    @NotNull
    /* JADX INFO: renamed from: getBaseMaskArray-Y2RjT0g, reason: not valid java name */
    public final long[] m115getBaseMaskArrayY2RjT0g() {
        return f172j;
    }

    @Override // com.ionspin.kotlin.bignum.integer.b
    public int getBasePowerOfTwo() {
        return f169g;
    }

    /* JADX INFO: renamed from: getHighMask-s-VKNKU, reason: not valid java name */
    public final long m116getHighMasksVKNKU() {
        return f174l;
    }

    /* JADX INFO: renamed from: getLowMask-s-VKNKU, reason: not valid java name */
    public final long m117getLowMasksVKNKU() {
        return f173k;
    }

    @Override // com.ionspin.kotlin.bignum.integer.b
    @NotNull
    /* JADX INFO: renamed from: getONE-Y2RjT0g, reason: not valid java name */
    public long[] mo118getONEY2RjT0g() {
        return f165c;
    }

    /* JADX INFO: renamed from: getOverflowMask-s-VKNKU, reason: not valid java name */
    public final long m119getOverflowMasksVKNKU() {
        return f175m;
    }

    @NotNull
    public final s[] getPowersOf10() {
        return f177o;
    }

    @NotNull
    /* JADX INFO: renamed from: getReciprocalOf3In2ToThePowerOf63-Y2RjT0g, reason: not valid java name */
    public final long[] m120getReciprocalOf3In2ToThePowerOf63Y2RjT0g() {
        return f168f;
    }

    @NotNull
    public final a getSIGNED_POSITIVE_TWO() {
        return f176n;
    }

    @Override // com.ionspin.kotlin.bignum.integer.b
    @NotNull
    /* JADX INFO: renamed from: getTEN-Y2RjT0g, reason: not valid java name */
    public long[] mo121getTENY2RjT0g() {
        return f167e;
    }

    @Override // com.ionspin.kotlin.bignum.integer.b
    @NotNull
    /* JADX INFO: renamed from: getTWO-Y2RjT0g, reason: not valid java name */
    public long[] mo122getTWOY2RjT0g() {
        return f166d;
    }

    public final int getWordSizeInBits() {
        return f170h;
    }

    @Override // com.ionspin.kotlin.bignum.integer.b
    @NotNull
    /* JADX INFO: renamed from: getZERO-Y2RjT0g, reason: not valid java name */
    public long[] mo123getZEROY2RjT0g() {
        return f164b;
    }

    @Override // com.ionspin.kotlin.bignum.integer.b
    @NotNull
    public long[] get_emitLongArray() {
        return f163a;
    }

    public final a h(a aVar, a aVar2) {
        DefaultConstructorMarker defaultConstructorMarker = null;
        return aVar.getSign() ^ aVar2.getSign() ? m84compareToGR1PJdc$bignum(aVar.m173getUnsignedValueY2RjT0g(), aVar2.m173getUnsignedValueY2RjT0g()) > 0 ? new a(m127minusj68ebKY$bignum(aVar.m173getUnsignedValueY2RjT0g(), aVar2.m173getUnsignedValueY2RjT0g()), aVar.getSign(), defaultConstructorMarker) : new a(m127minusj68ebKY$bignum(aVar2.m173getUnsignedValueY2RjT0g(), aVar.m173getUnsignedValueY2RjT0g()), aVar2.getSign(), defaultConstructorMarker) : new a(m141plusj68ebKY$bignum(aVar.m173getUnsignedValueY2RjT0g(), aVar2.m173getUnsignedValueY2RjT0g()), aVar.getSign(), defaultConstructorMarker);
    }

    public final a i(a aVar, a aVar2) {
        return new a(m94divj68ebKY$bignum(aVar.m173getUnsignedValueY2RjT0g(), aVar2.m173getUnsignedValueY2RjT0g()), !(aVar.getSign() ^ aVar2.getSign()), null);
    }

    public final a j(a aVar, a aVar2) {
        return new a(m159timesj68ebKY$bignum(aVar.m173getUnsignedValueY2RjT0g(), aVar2.m173getUnsignedValueY2RjT0g()), !(aVar.getSign() ^ aVar2.getSign()), null);
    }

    public final a k(a aVar, a aVar2) {
        return new a(m147remj68ebKY$bignum(aVar.m173getUnsignedValueY2RjT0g(), aVar2.m173getUnsignedValueY2RjT0g()), !(aVar.getSign() ^ aVar2.getSign()), null);
    }

    @NotNull
    /* JADX INFO: renamed from: karatsubaMultiply-j68ebKY, reason: not valid java name */
    public final long[] m124karatsubaMultiplyj68ebKY(@NotNull long[] firstUnsigned, @NotNull long[] secondUnsigned) {
        Intrinsics.checkNotNullParameter(firstUnsigned, "firstUnsigned");
        Intrinsics.checkNotNullParameter(secondUnsigned, "secondUnsigned");
        return e(firstUnsigned, secondUnsigned, s.m5026getSizeimpl(firstUnsigned) - m90countLeadingZeroWordsQwZRm1k(firstUnsigned), s.m5026getSizeimpl(secondUnsigned) - m90countLeadingZeroWordsQwZRm1k(secondUnsigned));
    }

    public final a l(a aVar, a aVar2) {
        return h(aVar, a.m170copytBf0fek$default(aVar2, null, !aVar2.getSign(), 1, null));
    }

    @NotNull
    /* JADX INFO: renamed from: max-j68ebKY, reason: not valid java name */
    public final long[] m125maxj68ebKY(@NotNull long[] first, @NotNull long[] second) {
        Intrinsics.checkNotNullParameter(first, "first");
        Intrinsics.checkNotNullParameter(second, "second");
        return m84compareToGR1PJdc$bignum(first, second) > 0 ? first : second;
    }

    @NotNull
    /* JADX INFO: renamed from: min-j68ebKY, reason: not valid java name */
    public final long[] m126minj68ebKY(@NotNull long[] first, @NotNull long[] second) {
        Intrinsics.checkNotNullParameter(first, "first");
        Intrinsics.checkNotNullParameter(second, "second");
        return m84compareToGR1PJdc$bignum(first, second) < 0 ? first : second;
    }

    @NotNull
    public final a minus$bignum(@NotNull a aVar, @NotNull a other) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        return l(aVar, other);
    }

    @NotNull
    /* JADX INFO: renamed from: minus-j68ebKY$bignum, reason: not valid java name */
    public final long[] m127minusj68ebKY$bignum(@NotNull long[] receiver, @NotNull long[] other) {
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        Intrinsics.checkNotNullParameter(other, "other");
        return mo157subtractj68ebKY(receiver, other);
    }

    @NotNull
    /* JADX INFO: renamed from: minus-ss9iZGw$bignum, reason: not valid java name */
    public final long[] m128minusss9iZGw$bignum(@NotNull long[] receiver, long j10) {
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        return mo157subtractj68ebKY(receiver, new long[]{j10});
    }

    @NotNull
    /* JADX INFO: renamed from: multiply-dakbYXk, reason: not valid java name */
    public final long[] m129multiplydakbYXk(long j10, long j11) {
        if (j10 == 0 || j11 == 0) {
            return new long[]{0};
        }
        long jM4997constructorimpl = r.m4997constructorimpl(j10 & m117getLowMasksVKNKU());
        long jM4997constructorimpl2 = r.m4997constructorimpl(j10 >>> 32);
        long jM4997constructorimpl3 = r.m4997constructorimpl(j11 & m117getLowMasksVKNKU());
        long jM4997constructorimpl4 = r.m4997constructorimpl(j11 >>> 32);
        long jM4997constructorimpl5 = r.m4997constructorimpl(jM4997constructorimpl * jM4997constructorimpl3);
        long jM4997constructorimpl6 = r.m4997constructorimpl(jM4997constructorimpl5 >>> 63);
        long jM4997constructorimpl7 = r.m4997constructorimpl(jM4997constructorimpl5 & m114getBaseMasksVKNKU());
        long jM4997constructorimpl8 = r.m4997constructorimpl(r.m4997constructorimpl(jM4997constructorimpl * jM4997constructorimpl4) + r.m4997constructorimpl(jM4997constructorimpl3 * jM4997constructorimpl2));
        long jM4997constructorimpl9 = r.m4997constructorimpl(jM4997constructorimpl6 + r.m4997constructorimpl(jM4997constructorimpl8 >>> 31));
        long jM4997constructorimpl10 = r.m4997constructorimpl(jM4997constructorimpl7 + r.m4997constructorimpl(r.m4997constructorimpl(jM4997constructorimpl8 << 32) & m114getBaseMasksVKNKU()));
        return m149removeLeadingZerosJIhQxVY(new long[]{r.m4997constructorimpl(jM4997constructorimpl10 & m114getBaseMasksVKNKU()), r.m4997constructorimpl(r.m4997constructorimpl(jM4997constructorimpl9 + r.m4997constructorimpl(jM4997constructorimpl10 >>> 63)) + r.m4997constructorimpl(r.m4997constructorimpl(jM4997constructorimpl2 * jM4997constructorimpl4) << 1))});
    }

    @Override // com.ionspin.kotlin.bignum.integer.b
    @NotNull
    /* JADX INFO: renamed from: multiply-j68ebKY, reason: not valid java name */
    public long[] mo130multiplyj68ebKY(@NotNull long[] first, @NotNull long[] second) {
        Intrinsics.checkNotNullParameter(first, "first");
        Intrinsics.checkNotNullParameter(second, "second");
        return f(first, second, s.m5026getSizeimpl(first) - m90countLeadingZeroWordsQwZRm1k(first), s.m5026getSizeimpl(second) - m90countLeadingZeroWordsQwZRm1k(second));
    }

    @NotNull
    /* JADX INFO: renamed from: normalize-GR1PJdc, reason: not valid java name */
    public final Triple<s, s, Integer> m131normalizeGR1PJdc(@NotNull long[] dividend, @NotNull long[] divisor) {
        Intrinsics.checkNotNullParameter(dividend, "dividend");
        Intrinsics.checkNotNullParameter(divisor, "divisor");
        int iMo136numberOfLeadingZerosInAWordVKZWuLQ = mo136numberOfLeadingZerosInAWordVKZWuLQ(s.m5025getsVKNKU(divisor, s.m5026getSizeimpl(divisor) - 1));
        return new Triple<>(s.m5018boximpl(m153shlGERUpyg$bignum(dividend, iMo136numberOfLeadingZerosInAWordVKZWuLQ)), s.m5018boximpl(m153shlGERUpyg$bignum(divisor, iMo136numberOfLeadingZerosInAWordVKZWuLQ)), Integer.valueOf(iMo136numberOfLeadingZerosInAWordVKZWuLQ));
    }

    @NotNull
    /* JADX INFO: renamed from: normalize-QwZRm1k, reason: not valid java name */
    public final Pair<s, Integer> m132normalizeQwZRm1k(@NotNull long[] operand) {
        Intrinsics.checkNotNullParameter(operand, "operand");
        int iMo136numberOfLeadingZerosInAWordVKZWuLQ = mo136numberOfLeadingZerosInAWordVKZWuLQ(s.m5025getsVKNKU(operand, s.m5026getSizeimpl(operand) - 1));
        return new Pair<>(s.m5018boximpl(m153shlGERUpyg$bignum(operand, iMo136numberOfLeadingZerosInAWordVKZWuLQ)), Integer.valueOf(iMo136numberOfLeadingZerosInAWordVKZWuLQ));
    }

    @Override // com.ionspin.kotlin.bignum.integer.b
    @NotNull
    /* JADX INFO: renamed from: not-JIhQxVY, reason: not valid java name */
    public long[] mo133notJIhQxVY(@NotNull long[] operand) {
        Intrinsics.checkNotNullParameter(operand, "operand");
        int iMo136numberOfLeadingZerosInAWordVKZWuLQ = mo136numberOfLeadingZerosInAWordVKZWuLQ(s.m5025getsVKNKU(operand, s.m5026getSizeimpl(operand) - 1));
        long jM4997constructorimpl = r.m4997constructorimpl(~r.m4997constructorimpl(r.m4997constructorimpl(r.m4997constructorimpl(1 << (iMo136numberOfLeadingZerosInAWordVKZWuLQ + 1)) - r.m4997constructorimpl(((long) 1) & 4294967295L)) << (getBasePowerOfTwo() - iMo136numberOfLeadingZerosInAWordVKZWuLQ)));
        int iM5026getSizeimpl = s.m5026getSizeimpl(operand);
        long[] jArr = new long[iM5026getSizeimpl];
        int i10 = 0;
        while (i10 < iM5026getSizeimpl) {
            jArr[i10] = i10 < s.m5026getSizeimpl(operand) + (-2) ? r.m4997constructorimpl(r.m4997constructorimpl(~s.m5025getsVKNKU(operand, i10)) & INSTANCE.m114getBaseMasksVKNKU()) : r.m4997constructorimpl(r.m4997constructorimpl(~s.m5025getsVKNKU(operand, i10)) & jM4997constructorimpl);
            i10++;
        }
        return s.m5020constructorimpl(jArr);
    }

    @Override // com.ionspin.kotlin.bignum.integer.b
    /* JADX INFO: renamed from: numberOfDecimalDigits-QwZRm1k, reason: not valid java name */
    public long mo134numberOfDecimalDigitsQwZRm1k(@NotNull long[] operand) {
        Intrinsics.checkNotNullParameter(operand, "operand");
        double dCeil = Math.ceil(((double) (mo77bitLengthQwZRm1k(operand) - 1)) * BigInteger.Companion.getLOG_10_OF_2());
        long[] jArrM94divj68ebKY$bignum = m94divj68ebKY$bignum(operand, mo143powGERUpyg(mo121getTENY2RjT0g(), (long) dCeil));
        long j10 = 0;
        while (mo82compareGR1PJdc(jArrM94divj68ebKY$bignum, mo123getZEROY2RjT0g()) != 0) {
            jArrM94divj68ebKY$bignum = m94divj68ebKY$bignum(jArrM94divj68ebKY$bignum, mo121getTENY2RjT0g());
            j10++;
        }
        return j10 + ((long) ((int) dCeil));
    }

    /* JADX INFO: renamed from: numberOfLeadingZeroesInA64BitWord-VKZWuLQ, reason: not valid java name */
    public final int m135numberOfLeadingZeroesInA64BitWordVKZWuLQ(long j10) {
        int i10 = 32;
        long jM4997constructorimpl = r.m4997constructorimpl(j10 >>> 32);
        if (jM4997constructorimpl != 0) {
            j10 = jM4997constructorimpl;
        } else {
            i10 = 64;
        }
        long jM4997constructorimpl2 = r.m4997constructorimpl(j10 >>> 16);
        if (jM4997constructorimpl2 != 0) {
            i10 -= 16;
            j10 = jM4997constructorimpl2;
        }
        long jM4997constructorimpl3 = r.m4997constructorimpl(j10 >>> 8);
        if (jM4997constructorimpl3 != 0) {
            i10 -= 8;
            j10 = jM4997constructorimpl3;
        }
        long jM4997constructorimpl4 = r.m4997constructorimpl(j10 >>> 4);
        if (jM4997constructorimpl4 != 0) {
            i10 -= 4;
            j10 = jM4997constructorimpl4;
        }
        long jM4997constructorimpl5 = r.m4997constructorimpl(j10 >>> 2);
        if (jM4997constructorimpl5 != 0) {
            i10 -= 2;
            j10 = jM4997constructorimpl5;
        }
        return r.m4997constructorimpl(j10 >>> 1) != 0 ? i10 - 2 : i10 - ((int) j10);
    }

    @Override // com.ionspin.kotlin.bignum.integer.b
    /* JADX INFO: renamed from: numberOfLeadingZerosInAWord-VKZWuLQ, reason: not valid java name */
    public int mo136numberOfLeadingZerosInAWordVKZWuLQ(long j10) {
        int i10;
        long jM4997constructorimpl = r.m4997constructorimpl(j10 >>> 32);
        if (jM4997constructorimpl != 0) {
            i10 = 31;
            j10 = jM4997constructorimpl;
        } else {
            i10 = 63;
        }
        long jM4997constructorimpl2 = r.m4997constructorimpl(j10 >>> 16);
        if (jM4997constructorimpl2 != 0) {
            i10 -= 16;
            j10 = jM4997constructorimpl2;
        }
        long jM4997constructorimpl3 = r.m4997constructorimpl(j10 >>> 8);
        if (jM4997constructorimpl3 != 0) {
            i10 -= 8;
            j10 = jM4997constructorimpl3;
        }
        long jM4997constructorimpl4 = r.m4997constructorimpl(j10 >>> 4);
        if (jM4997constructorimpl4 != 0) {
            i10 -= 4;
            j10 = jM4997constructorimpl4;
        }
        long jM4997constructorimpl5 = r.m4997constructorimpl(j10 >>> 2);
        if (jM4997constructorimpl5 != 0) {
            i10 -= 2;
            j10 = jM4997constructorimpl5;
        }
        return r.m4997constructorimpl(j10 >>> 1) != 0 ? i10 - 2 : i10 - ((int) j10);
    }

    /* JADX INFO: renamed from: numberOfTrailingZerosInAWord-VKZWuLQ, reason: not valid java name */
    public final int m137numberOfTrailingZerosInAWordVKZWuLQ(long j10) {
        int i10;
        long jM4997constructorimpl = r.m4997constructorimpl(r.m4997constructorimpl(j10 << 32) & m114getBaseMasksVKNKU());
        if (jM4997constructorimpl != 0) {
            i10 = 31;
            j10 = jM4997constructorimpl;
        } else {
            i10 = 63;
        }
        long jM4997constructorimpl2 = r.m4997constructorimpl(r.m4997constructorimpl(j10 << 16) & m114getBaseMasksVKNKU());
        if (jM4997constructorimpl2 != 0) {
            i10 -= 16;
            j10 = jM4997constructorimpl2;
        }
        long jM4997constructorimpl3 = r.m4997constructorimpl(r.m4997constructorimpl(j10 << 8) & m114getBaseMasksVKNKU());
        if (jM4997constructorimpl3 != 0) {
            i10 -= 8;
            j10 = jM4997constructorimpl3;
        }
        long jM4997constructorimpl4 = r.m4997constructorimpl(r.m4997constructorimpl(j10 << 4) & m114getBaseMasksVKNKU());
        if (jM4997constructorimpl4 != 0) {
            i10 -= 4;
            j10 = jM4997constructorimpl4;
        }
        long jM4997constructorimpl5 = r.m4997constructorimpl(r.m4997constructorimpl(j10 << 2) & m114getBaseMasksVKNKU());
        if (jM4997constructorimpl5 != 0) {
            i10 -= 2;
            j10 = jM4997constructorimpl5;
        }
        return r.m4997constructorimpl(r.m4997constructorimpl(j10 << 1) & m114getBaseMasksVKNKU()) != 0 ? i10 - 2 : i10 - ((int) j10);
    }

    @NotNull
    /* JADX INFO: renamed from: oldAdd-j68ebKY, reason: not valid java name */
    public final long[] m138oldAddj68ebKY(@NotNull long[] first, @NotNull long[] second) {
        Intrinsics.checkNotNullParameter(first, "first");
        Intrinsics.checkNotNullParameter(second, "second");
        if (d(first)) {
            return second;
        }
        if (d(second)) {
            return first;
        }
        int iM5026getSizeimpl = s.m5026getSizeimpl(first) - m90countLeadingZeroWordsQwZRm1k(first);
        int iM5026getSizeimpl2 = s.m5026getSizeimpl(second) - m90countLeadingZeroWordsQwZRm1k(second);
        g gVar = iM5026getSizeimpl > iM5026getSizeimpl2 ? new g(Integer.valueOf(s.m5026getSizeimpl(first)), Integer.valueOf(s.m5026getSizeimpl(second)), s.m5018boximpl(first), s.m5018boximpl(second), Integer.valueOf(iM5026getSizeimpl), Integer.valueOf(iM5026getSizeimpl2)) : new g(Integer.valueOf(s.m5026getSizeimpl(second)), Integer.valueOf(s.m5026getSizeimpl(first)), s.m5018boximpl(second), s.m5018boximpl(first), Integer.valueOf(iM5026getSizeimpl2), Integer.valueOf(iM5026getSizeimpl));
        int iIntValue = ((Number) gVar.component1()).intValue();
        ((Number) gVar.component2()).intValue();
        long[] jArrM5034unboximpl = ((s) gVar.component3()).m5034unboximpl();
        long[] jArrM5034unboximpl2 = ((s) gVar.component4()).m5034unboximpl();
        int iIntValue2 = ((Number) gVar.component5()).intValue();
        int iIntValue3 = ((Number) gVar.component6()).intValue();
        int i10 = iIntValue2 + 1;
        long[] jArr = new long[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            jArr[i11] = 0;
        }
        long[] jArrM5020constructorimpl = s.m5020constructorimpl(jArr);
        int i12 = 0;
        long jM4997constructorimpl = 0;
        while (i12 < iIntValue3) {
            long jM4997constructorimpl2 = r.m4997constructorimpl(r.m4997constructorimpl(jM4997constructorimpl + s.m5025getsVKNKU(jArrM5034unboximpl, i12)) + s.m5025getsVKNKU(jArrM5034unboximpl2, i12));
            s.m5030setk8EXiF4(jArrM5020constructorimpl, i12, r.m4997constructorimpl(m114getBaseMasksVKNKU() & jM4997constructorimpl2));
            jM4997constructorimpl = r.m4997constructorimpl(jM4997constructorimpl2 >>> 63);
            i12++;
        }
        while (jM4997constructorimpl != 0) {
            if (i12 == iIntValue) {
                s.m5030setk8EXiF4(jArrM5020constructorimpl, iIntValue, jM4997constructorimpl);
                return jArrM5020constructorimpl;
            }
            long jM4997constructorimpl3 = r.m4997constructorimpl(jM4997constructorimpl + s.m5025getsVKNKU(jArrM5034unboximpl, i12));
            s.m5030setk8EXiF4(jArrM5020constructorimpl, i12, r.m4997constructorimpl(m114getBaseMasksVKNKU() & jM4997constructorimpl3));
            jM4997constructorimpl = r.m4997constructorimpl(jM4997constructorimpl3 >>> 63);
            i12++;
        }
        while (i12 < iIntValue2) {
            s.m5030setk8EXiF4(jArrM5020constructorimpl, i12, s.m5025getsVKNKU(jArrM5034unboximpl, i12));
            i12++;
        }
        return s.m5025getsVKNKU(jArrM5020constructorimpl, s.m5026getSizeimpl(jArrM5020constructorimpl) + (-1)) == 0 ? s.m5026getSizeimpl(jArrM5020constructorimpl) + (-1) == 0 ? mo123getZEROY2RjT0g() : s.m5020constructorimpl(p.copyOfRange(jArrM5020constructorimpl, 0, s.m5026getSizeimpl(jArrM5020constructorimpl) - 1)) : jArrM5020constructorimpl;
    }

    @Override // com.ionspin.kotlin.bignum.integer.b
    @NotNull
    /* JADX INFO: renamed from: or-j68ebKY, reason: not valid java name */
    public long[] mo139orj68ebKY(@NotNull long[] operand, @NotNull long[] mask) {
        Intrinsics.checkNotNullParameter(operand, "operand");
        Intrinsics.checkNotNullParameter(mask, "mask");
        int iM5026getSizeimpl = s.m5026getSizeimpl(operand);
        long[] jArr = new long[iM5026getSizeimpl];
        int i10 = 0;
        while (i10 < iM5026getSizeimpl) {
            jArr[i10] = i10 < s.m5026getSizeimpl(mask) ? r.m4997constructorimpl(s.m5025getsVKNKU(operand, i10) | s.m5025getsVKNKU(mask, i10)) : s.m5025getsVKNKU(operand, i10);
            i10++;
        }
        return m149removeLeadingZerosJIhQxVY(s.m5020constructorimpl(jArr));
    }

    @Override // com.ionspin.kotlin.bignum.integer.b
    @NotNull
    /* JADX INFO: renamed from: parseForBase-_llDaS8, reason: not valid java name */
    public long[] mo140parseForBase_llDaS8(@NotNull String number, int i10) {
        Intrinsics.checkNotNullParameter(number, "number");
        long[] jArrMo123getZEROY2RjT0g = mo123getZEROY2RjT0g();
        String lowerCase = number.toLowerCase();
        Intrinsics.checkNotNullExpressionValue(lowerCase, "(this as java.lang.String).toLowerCase()");
        for (int i11 = 0; i11 < lowerCase.length(); i11++) {
            char cCharAt = lowerCase.charAt(i11);
            c cVar = INSTANCE;
            jArrMo123getZEROY2RjT0g = cVar.m142plusss9iZGw$bignum(cVar.m160timesss9iZGw$bignum(jArrMo123getZEROY2RjT0g, r.m4997constructorimpl(i10)), r.m4997constructorimpl(com.ionspin.kotlin.bignum.integer.util.b.toDigit(cCharAt, i10)));
        }
        return m149removeLeadingZerosJIhQxVY(jArrMo123getZEROY2RjT0g);
    }

    @NotNull
    public final a plus$bignum(@NotNull a aVar, @NotNull a other) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        return h(aVar, other);
    }

    @NotNull
    /* JADX INFO: renamed from: plus-j68ebKY$bignum, reason: not valid java name */
    public final long[] m141plusj68ebKY$bignum(@NotNull long[] receiver, @NotNull long[] other) {
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        Intrinsics.checkNotNullParameter(other, "other");
        return mo65addj68ebKY(receiver, other);
    }

    @NotNull
    /* JADX INFO: renamed from: plus-ss9iZGw$bignum, reason: not valid java name */
    public final long[] m142plusss9iZGw$bignum(@NotNull long[] receiver, long j10) {
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        return mo65addj68ebKY(receiver, new long[]{j10});
    }

    @Override // com.ionspin.kotlin.bignum.integer.b
    @NotNull
    /* JADX INFO: renamed from: pow-GERUpyg, reason: not valid java name */
    public long[] mo143powGERUpyg(@NotNull long[] base, long j10) {
        Intrinsics.checkNotNullParameter(base, "base");
        if (j10 == 0) {
            return mo118getONEY2RjT0g();
        }
        if (j10 == 1) {
            return base;
        }
        if (s.m5026getSizeimpl(base) == 1 && s.m5025getsVKNKU(base, 0) == 10) {
            s[] sVarArr = f177o;
            if (j10 < sVarArr.length) {
                return sVarArr[(int) j10].m5034unboximpl();
            }
        }
        s.m5026getSizeimpl(base);
        m90countLeadingZeroWordsQwZRm1k(base);
        long[] jArrMo118getONEY2RjT0g = mo118getONEY2RjT0g();
        while (j10 > 1) {
            long j11 = 2;
            if (j10 % j11 == 0) {
                base = m159timesj68ebKY$bignum(base, base);
                j10 /= j11;
            } else {
                jArrMo118getONEY2RjT0g = m159timesj68ebKY$bignum(base, jArrMo118getONEY2RjT0g);
                base = m159timesj68ebKY$bignum(base, base);
                j10 = (j10 - 1) / j11;
            }
        }
        return m159timesj68ebKY$bignum(jArrMo118getONEY2RjT0g, base);
    }

    @NotNull
    /* JADX INFO: renamed from: prependULongArray-9R_UfW4, reason: not valid java name */
    public final long[] m144prependULongArray9R_UfW4(@NotNull long[] original, int i10, long j10) {
        Intrinsics.checkNotNullParameter(original, "original");
        int iM5026getSizeimpl = s.m5026getSizeimpl(original) + i10;
        long[] jArr = new long[iM5026getSizeimpl];
        int i11 = 0;
        while (i11 < iM5026getSizeimpl) {
            jArr[i11] = i11 < i10 ? j10 : s.m5025getsVKNKU(original, i11 - i10);
            i11++;
        }
        return s.m5020constructorimpl(jArr);
    }

    @Override // com.ionspin.kotlin.bignum.integer.b
    @NotNull
    /* JADX INFO: renamed from: reciprocal-QwZRm1k, reason: not valid java name */
    public Pair<s, s> mo145reciprocalQwZRm1k(@NotNull long[] operand) {
        Intrinsics.checkNotNullParameter(operand, "operand");
        return m92d1ReciprocalRecursiveWordVersionQwZRm1k(operand);
    }

    @NotNull
    /* JADX INFO: renamed from: reciprocalDivision-GR1PJdc$bignum, reason: not valid java name */
    public final Pair<s, s> m146reciprocalDivisionGR1PJdc$bignum(@NotNull long[] first, @NotNull long[] second) {
        int i10;
        Intrinsics.checkNotNullParameter(first, "first");
        Intrinsics.checkNotNullParameter(second, "second");
        if (s.m5026getSizeimpl(first) < s.m5026getSizeimpl(second)) {
            throw new RuntimeException("Invalid division: " + s.m5026getSizeimpl(first) + " words / " + s.m5026getSizeimpl(second) + " words");
        }
        int iM5026getSizeimpl = s.m5026getSizeimpl(second) == 1 ? 1 : s.m5026getSizeimpl(second) - 1;
        int iM5026getSizeimpl2 = (s.m5026getSizeimpl(first) - s.m5026getSizeimpl(second)) + 1;
        int iM5026getSizeimpl3 = s.m5026getSizeimpl(second) + iM5026getSizeimpl2;
        long[] jArr = new long[iM5026getSizeimpl3];
        int i11 = 0;
        int i12 = 0;
        while (true) {
            long jM5025getsVKNKU = 0;
            if (i12 >= iM5026getSizeimpl3) {
                break;
            }
            if (i12 >= iM5026getSizeimpl2) {
                jM5025getsVKNKU = s.m5025getsVKNKU(second, i12 - iM5026getSizeimpl2);
            }
            jArr[i12] = jM5025getsVKNKU;
            i12++;
        }
        long[] jArrM159timesj68ebKY$bignum = m159timesj68ebKY$bignum(first, m92d1ReciprocalRecursiveWordVersionQwZRm1k(s.m5020constructorimpl(jArr)).getFirst().m5034unboximpl());
        if (m83compareTo3yFGk1Y$bignum(jArrM159timesj68ebKY$bignum, 0L) == 0) {
            return new Pair<>(s.m5018boximpl(mo123getZEROY2RjT0g()), s.m5018boximpl(first));
        }
        if (s.m5026getSizeimpl(jArrM159timesj68ebKY$bignum) == 1) {
            if (m83compareTo3yFGk1Y$bignum(jArrM159timesj68ebKY$bignum, r.m4997constructorimpl(m114getBaseMasksVKNKU() - 1)) >= 0) {
                jArrM159timesj68ebKY$bignum = m141plusj68ebKY$bignum(jArrM159timesj68ebKY$bignum, mo118getONEY2RjT0g());
            }
            i10 = iM5026getSizeimpl2;
        } else {
            i10 = iM5026getSizeimpl2;
            if (Long.compare(s.m5025getsVKNKU(jArrM159timesj68ebKY$bignum, s.m5026getSizeimpl(jArrM159timesj68ebKY$bignum) - s.m5026getSizeimpl(second)) ^ Long.MIN_VALUE, m114getBaseMasksVKNKU() ^ Long.MIN_VALUE) >= 0) {
                int iM5026getSizeimpl4 = s.m5026getSizeimpl(jArrM159timesj68ebKY$bignum);
                long[] jArr2 = new long[iM5026getSizeimpl4];
                while (i11 < iM5026getSizeimpl4) {
                    jArr2[i11] = i11 == s.m5026getSizeimpl(jArrM159timesj68ebKY$bignum) - 1 ? r.m4997constructorimpl(s.m5025getsVKNKU(jArrM159timesj68ebKY$bignum, s.m5026getSizeimpl(jArrM159timesj68ebKY$bignum) - 1) + 1) : 0L;
                    i11++;
                }
                jArrM159timesj68ebKY$bignum = s.m5020constructorimpl(jArr2);
            }
        }
        long[] jArrM5020constructorimpl = s.m5020constructorimpl(p.copyOfRange(jArrM159timesj68ebKY$bignum, (iM5026getSizeimpl * 2) + i10, s.m5026getSizeimpl(jArrM159timesj68ebKY$bignum)));
        return new Pair<>(s.m5018boximpl(jArrM5020constructorimpl), s.m5018boximpl(m127minusj68ebKY$bignum(first, m159timesj68ebKY$bignum(jArrM5020constructorimpl, second))));
    }

    @NotNull
    public final a rem$bignum(@NotNull a aVar, @NotNull a other) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        return k(aVar, other);
    }

    @NotNull
    /* JADX INFO: renamed from: rem-j68ebKY$bignum, reason: not valid java name */
    public final long[] m147remj68ebKY$bignum(@NotNull long[] receiver, @NotNull long[] other) {
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        Intrinsics.checkNotNullParameter(other, "other");
        return mo96divideGR1PJdc(receiver, other).getSecond().m5034unboximpl();
    }

    @NotNull
    /* JADX INFO: renamed from: rem-ss9iZGw$bignum, reason: not valid java name */
    public final long[] m148remss9iZGw$bignum(@NotNull long[] receiver, long j10) {
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        return mo96divideGR1PJdc(receiver, new long[]{j10}).getSecond().m5034unboximpl();
    }

    @NotNull
    /* JADX INFO: renamed from: removeLeadingZeros-JIhQxVY, reason: not valid java name */
    public final long[] m149removeLeadingZerosJIhQxVY(@NotNull long[] bigInteger) {
        Intrinsics.checkNotNullParameter(bigInteger, "bigInteger");
        int iM5026getSizeimpl = s.m5026getSizeimpl(bigInteger) - m90countLeadingZeroWordsQwZRm1k(bigInteger);
        if (iM5026getSizeimpl == 0) {
            return mo123getZEROY2RjT0g();
        }
        if (s.m5026getSizeimpl(bigInteger) == iM5026getSizeimpl) {
            return bigInteger;
        }
        if (s.m5026getSizeimpl(bigInteger) - iM5026getSizeimpl > 1000) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("RLZ original array : ");
            sb2.append(s.m5026getSizeimpl(bigInteger));
            sb2.append(" contains: ");
            sb2.append((s.m5026getSizeimpl(bigInteger) - iM5026getSizeimpl) - 1);
            sb2.append(" zeros");
            System.out.println((Object) sb2.toString());
        }
        return s.m5020constructorimpl(p.copyOfRange(bigInteger, 0, iM5026getSizeimpl));
    }

    @Override // com.ionspin.kotlin.bignum.integer.b
    @NotNull
    /* JADX INFO: renamed from: setBitAt-v3PXmpk, reason: not valid java name */
    public long[] mo150setBitAtv3PXmpk(@NotNull long[] operand, long j10, boolean z10) {
        Intrinsics.checkNotNullParameter(operand, "operand");
        long j11 = 63;
        long j12 = j10 / j11;
        if (j12 > 2147483647L) {
            throw new RuntimeException("Invalid bit index, too large, cannot access word (Word position > Int.MAX_VALUE");
        }
        if (j12 >= s.m5026getSizeimpl(operand)) {
            throw new IndexOutOfBoundsException("Invalid position, addressed word " + j12 + " larger than number of words " + s.m5026getSizeimpl(operand));
        }
        long jM4997constructorimpl = r.m4997constructorimpl(1 << ((int) (j10 % j11)));
        int iM5026getSizeimpl = s.m5026getSizeimpl(operand);
        long[] jArr = new long[iM5026getSizeimpl];
        int i10 = 0;
        while (i10 < iM5026getSizeimpl) {
            jArr[i10] = i10 == ((int) j12) ? z10 ? r.m4997constructorimpl(s.m5025getsVKNKU(operand, i10) | jM4997constructorimpl) : r.m4997constructorimpl(s.m5025getsVKNKU(operand, i10) ^ jM4997constructorimpl) : s.m5025getsVKNKU(operand, i10);
            i10++;
        }
        return s.m5020constructorimpl(jArr);
    }

    @Override // com.ionspin.kotlin.bignum.integer.b
    @NotNull
    /* JADX INFO: renamed from: shiftLeft-GERUpyg, reason: not valid java name */
    public long[] mo151shiftLeftGERUpyg(@NotNull long[] operand, int i10) {
        long jM4997constructorimpl;
        Intrinsics.checkNotNullParameter(operand, "operand");
        if (d(operand) || i10 == 0) {
            return operand;
        }
        if (s.m5028isEmptyimpl(operand)) {
            return mo123getZEROY2RjT0g();
        }
        int iM90countLeadingZeroWordsQwZRm1k = m90countLeadingZeroWordsQwZRm1k(operand);
        if (s.m5026getSizeimpl(operand) == iM90countLeadingZeroWordsQwZRm1k) {
            return mo123getZEROY2RjT0g();
        }
        int iM5026getSizeimpl = s.m5026getSizeimpl(operand) - iM90countLeadingZeroWordsQwZRm1k;
        int iMo136numberOfLeadingZerosInAWordVKZWuLQ = mo136numberOfLeadingZerosInAWordVKZWuLQ(s.m5025getsVKNKU(operand, iM5026getSizeimpl - 1));
        int basePowerOfTwo = i10 / getBasePowerOfTwo();
        int basePowerOfTwo2 = i10 % getBasePowerOfTwo();
        int i11 = basePowerOfTwo2 > iMo136numberOfLeadingZerosInAWordVKZWuLQ ? basePowerOfTwo + 1 : basePowerOfTwo;
        int i12 = 0;
        if (basePowerOfTwo2 == 0) {
            int i13 = iM5026getSizeimpl + i11;
            long[] jArr = new long[i13];
            while (i12 < i13) {
                jArr[i12] = (i12 < 0 || i12 >= basePowerOfTwo) ? s.m5025getsVKNKU(operand, i12 - basePowerOfTwo) : 0L;
                i12++;
            }
            return s.m5020constructorimpl(jArr);
        }
        int i14 = iM5026getSizeimpl + i11;
        long[] jArr2 = new long[i14];
        while (i12 < i14) {
            if (i12 >= 0 && i12 < basePowerOfTwo) {
                jM4997constructorimpl = 0;
            } else if (i12 == basePowerOfTwo) {
                jM4997constructorimpl = r.m4997constructorimpl(r.m4997constructorimpl(s.m5025getsVKNKU(operand, i12 - basePowerOfTwo) << basePowerOfTwo2) & INSTANCE.m114getBaseMasksVKNKU());
            } else {
                int i15 = basePowerOfTwo + 1;
                if (i12 < iM5026getSizeimpl + basePowerOfTwo && i15 <= i12) {
                    int i16 = i12 - basePowerOfTwo;
                    long jM4997constructorimpl2 = r.m4997constructorimpl(s.m5025getsVKNKU(operand, i16) << basePowerOfTwo2);
                    c cVar = INSTANCE;
                    jM4997constructorimpl = r.m4997constructorimpl(r.m4997constructorimpl(jM4997constructorimpl2 & cVar.m114getBaseMasksVKNKU()) | r.m4997constructorimpl(s.m5025getsVKNKU(operand, i16 - 1) >>> (cVar.getBasePowerOfTwo() - basePowerOfTwo2)));
                } else {
                    if (i12 != i14 - 1) {
                        throw new RuntimeException(Intrinsics.stringPlus("Invalid case ", Integer.valueOf(i12)));
                    }
                    jM4997constructorimpl = r.m4997constructorimpl(s.m5025getsVKNKU(operand, i12 - i11) >>> (INSTANCE.getBasePowerOfTwo() - basePowerOfTwo2));
                }
            }
            jArr2[i12] = jM4997constructorimpl;
            i12++;
        }
        return s.m5020constructorimpl(jArr2);
    }

    @Override // com.ionspin.kotlin.bignum.integer.b
    @NotNull
    /* JADX INFO: renamed from: shiftRight-GERUpyg, reason: not valid java name */
    public long[] mo152shiftRightGERUpyg(@NotNull long[] operand, int i10) {
        long jM4997constructorimpl;
        Intrinsics.checkNotNullParameter(operand, "operand");
        if (s.m5028isEmptyimpl(operand) || i10 == 0) {
            return operand;
        }
        int iM5026getSizeimpl = s.m5026getSizeimpl(operand) - m90countLeadingZeroWordsQwZRm1k(operand);
        int basePowerOfTwo = i10 % getBasePowerOfTwo();
        int basePowerOfTwo2 = i10 / getBasePowerOfTwo();
        if (basePowerOfTwo2 >= iM5026getSizeimpl) {
            return mo123getZEROY2RjT0g();
        }
        if (basePowerOfTwo == 0) {
            s.m5020constructorimpl(p.copyOfRange(operand, iM5026getSizeimpl - basePowerOfTwo2, iM5026getSizeimpl));
        }
        if (iM5026getSizeimpl > 1 && iM5026getSizeimpl - basePowerOfTwo2 == 1) {
            return new long[]{r.m4997constructorimpl(s.m5025getsVKNKU(operand, iM5026getSizeimpl - 1) >>> basePowerOfTwo)};
        }
        int i11 = iM5026getSizeimpl - basePowerOfTwo2;
        if (i11 == 0) {
            return mo123getZEROY2RjT0g();
        }
        long[] jArr = new long[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            if (i12 >= 0 && i12 < (iM5026getSizeimpl - 1) - basePowerOfTwo2) {
                int i13 = i12 + basePowerOfTwo2;
                long jM4997constructorimpl2 = r.m4997constructorimpl(s.m5025getsVKNKU(operand, i13) >>> basePowerOfTwo);
                long jM5025getsVKNKU = s.m5025getsVKNKU(operand, i13 + 1);
                c cVar = INSTANCE;
                jM4997constructorimpl = r.m4997constructorimpl(jM4997constructorimpl2 | r.m4997constructorimpl(r.m4997constructorimpl(jM5025getsVKNKU << (cVar.getBasePowerOfTwo() - basePowerOfTwo)) & cVar.m114getBaseMasksVKNKU()));
            } else {
                if (i12 != (iM5026getSizeimpl - 1) - basePowerOfTwo2) {
                    throw new RuntimeException(Intrinsics.stringPlus("Invalid case ", Integer.valueOf(i12)));
                }
                jM4997constructorimpl = r.m4997constructorimpl(s.m5025getsVKNKU(operand, i12 + basePowerOfTwo2) >>> basePowerOfTwo);
            }
            jArr[i12] = jM4997constructorimpl;
        }
        return s.m5020constructorimpl(jArr);
    }

    @NotNull
    public final a shl$bignum(@NotNull a aVar, int i10) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        return new a(m153shlGERUpyg$bignum(aVar.m173getUnsignedValueY2RjT0g(), i10), aVar.getSign(), null);
    }

    @NotNull
    /* JADX INFO: renamed from: shl-GERUpyg$bignum, reason: not valid java name */
    public final long[] m153shlGERUpyg$bignum(@NotNull long[] receiver, int i10) {
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        return mo151shiftLeftGERUpyg(receiver, i10);
    }

    @NotNull
    public final a shr$bignum(@NotNull a aVar, int i10) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        return new a(m154shrGERUpyg$bignum(aVar.m173getUnsignedValueY2RjT0g(), i10), aVar.getSign(), null);
    }

    @NotNull
    /* JADX INFO: renamed from: shr-GERUpyg$bignum, reason: not valid java name */
    public final long[] m154shrGERUpyg$bignum(@NotNull long[] receiver, int i10) {
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        return mo152shiftRightGERUpyg(receiver, i10);
    }

    @Override // com.ionspin.kotlin.bignum.integer.b
    @NotNull
    /* JADX INFO: renamed from: sqrt-QwZRm1k, reason: not valid java name */
    public Pair<s, s> mo155sqrtQwZRm1k(@NotNull long[] operand) {
        Intrinsics.checkNotNullParameter(operand, "operand");
        return g(operand);
    }

    @NotNull
    /* JADX INFO: renamed from: sqrtInt-JIhQxVY$bignum, reason: not valid java name */
    public final long[] m156sqrtIntJIhQxVY$bignum(@NotNull long[] operand) {
        Intrinsics.checkNotNullParameter(operand, "operand");
        mo123getZEROY2RjT0g();
        mo123getZEROY2RjT0g();
        long[] jArr = operand;
        while (true) {
            long[] jArrM154shrGERUpyg$bignum = m154shrGERUpyg$bignum(m141plusj68ebKY$bignum(jArr, m94divj68ebKY$bignum(operand, jArr)), 1);
            if (m84compareToGR1PJdc$bignum(jArrM154shrGERUpyg$bignum, jArr) >= 0) {
                return jArr;
            }
            jArr = jArrM154shrGERUpyg$bignum;
        }
    }

    @Override // com.ionspin.kotlin.bignum.integer.b
    @NotNull
    /* JADX INFO: renamed from: subtract-j68ebKY, reason: not valid java name */
    public long[] mo157subtractj68ebKY(@NotNull long[] first, @NotNull long[] second) {
        Intrinsics.checkNotNullParameter(first, "first");
        Intrinsics.checkNotNullParameter(second, "second");
        return m158subtractWithStartIndexesmwLU0fg(first, second, s.m5026getSizeimpl(first) - m90countLeadingZeroWordsQwZRm1k(first), s.m5026getSizeimpl(second) - m90countLeadingZeroWordsQwZRm1k(second));
    }

    @NotNull
    /* JADX INFO: renamed from: subtractWithStartIndexes-mwLU0fg, reason: not valid java name */
    public final long[] m158subtractWithStartIndexesmwLU0fg(@NotNull long[] first, @NotNull long[] second, int i10, int i11) {
        Intrinsics.checkNotNullParameter(first, "first");
        Intrinsics.checkNotNullParameter(second, "second");
        int iM85compareWithStartIndexesMccmUSY = m85compareWithStartIndexesMccmUSY(first, second, i10, i11);
        int i12 = i11 + 1;
        boolean z10 = iM85compareWithStartIndexesMccmUSY == 1;
        if (iM85compareWithStartIndexesMccmUSY == 0) {
            return mo123getZEROY2RjT0g();
        }
        if (i12 == 1 && s.m5025getsVKNKU(second, 0) == 0) {
            return first;
        }
        if (!z10) {
            throw new RuntimeException("subtract result less than zero");
        }
        com.ionspin.kotlin.bignum.integer.f fVar = z10 ? new com.ionspin.kotlin.bignum.integer.f(s.m5018boximpl(first), s.m5018boximpl(second), Integer.valueOf(i10), Integer.valueOf(i11)) : new com.ionspin.kotlin.bignum.integer.f(s.m5018boximpl(second), s.m5018boximpl(first), Integer.valueOf(i11), Integer.valueOf(i10));
        long[] jArrM5034unboximpl = ((s) fVar.component1()).m5034unboximpl();
        long[] jArrM5034unboximpl2 = ((s) fVar.component2()).m5034unboximpl();
        int iIntValue = ((Number) fVar.component3()).intValue();
        int iIntValue2 = ((Number) fVar.component4()).intValue();
        long[] jArr = new long[iIntValue];
        for (int i13 = 0; i13 < iIntValue; i13++) {
            jArr[i13] = 0;
        }
        long[] jArrM5020constructorimpl = s.m5020constructorimpl(jArr);
        int i14 = 0;
        long jM4997constructorimpl = 0;
        while (i14 < iIntValue2) {
            long jM4997constructorimpl2 = r.m4997constructorimpl(r.m4997constructorimpl(s.m5025getsVKNKU(jArrM5034unboximpl, i14) - s.m5025getsVKNKU(jArrM5034unboximpl2, i14)) - jM4997constructorimpl);
            s.m5030setk8EXiF4(jArrM5020constructorimpl, i14, r.m4997constructorimpl(m114getBaseMasksVKNKU() & jM4997constructorimpl2));
            jM4997constructorimpl = r.m4997constructorimpl(jM4997constructorimpl2 >>> 63);
            i14++;
        }
        while (jM4997constructorimpl != 0) {
            long jM4997constructorimpl3 = r.m4997constructorimpl(s.m5025getsVKNKU(jArrM5034unboximpl, i14) - jM4997constructorimpl);
            s.m5030setk8EXiF4(jArrM5020constructorimpl, i14, r.m4997constructorimpl(m114getBaseMasksVKNKU() & jM4997constructorimpl3));
            jM4997constructorimpl = r.m4997constructorimpl(jM4997constructorimpl3 >>> 63);
            i14++;
        }
        while (i14 < iIntValue) {
            s.m5030setk8EXiF4(jArrM5020constructorimpl, i14, s.m5025getsVKNKU(jArrM5034unboximpl, i14));
            i14++;
        }
        return (m90countLeadingZeroWordsQwZRm1k(jArrM5020constructorimpl) == s.m5026getSizeimpl(jArrM5020constructorimpl) - 1 && s.m5025getsVKNKU(jArrM5020constructorimpl, 0) == 0) ? mo123getZEROY2RjT0g() : m149removeLeadingZerosJIhQxVY(jArrM5020constructorimpl);
    }

    @NotNull
    public final a times$bignum(@NotNull a aVar, @NotNull a other) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        return j(aVar, other);
    }

    @NotNull
    /* JADX INFO: renamed from: times-j68ebKY$bignum, reason: not valid java name */
    public final long[] m159timesj68ebKY$bignum(@NotNull long[] receiver, @NotNull long[] other) {
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        Intrinsics.checkNotNullParameter(other, "other");
        return mo130multiplyj68ebKY(receiver, other);
    }

    @NotNull
    /* JADX INFO: renamed from: times-ss9iZGw$bignum, reason: not valid java name */
    public final long[] m160timesss9iZGw$bignum(@NotNull long[] receiver, long j10) {
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        return m70baseMultiplyss9iZGw(receiver, j10);
    }

    @NotNull
    /* JADX INFO: renamed from: to32Bit-kqpWZOw$bignum, reason: not valid java name */
    public final int[] m161to32BitkqpWZOw$bignum(@NotNull long[] receiver) {
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        return m88convertTo32BitRepresentationkqpWZOw$bignum(receiver);
    }

    @Override // com.ionspin.kotlin.bignum.integer.b
    @NotNull
    /* JADX INFO: renamed from: toByteArray-QwZRm1k, reason: not valid java name */
    public byte[] mo162toByteArrayQwZRm1k(@NotNull long[] operand) {
        Intrinsics.checkNotNullParameter(operand, "operand");
        return mo164toUByteArraycMszsnM(operand);
    }

    @Override // com.ionspin.kotlin.bignum.integer.b
    @NotNull
    /* JADX INFO: renamed from: toString-tBf0fek, reason: not valid java name */
    public String mo163toStringtBf0fek(@NotNull long[] operand, int i10) {
        Intrinsics.checkNotNullParameter(operand, "operand");
        long[] jArrCopyOf = Arrays.copyOf(operand, operand.length);
        Intrinsics.checkNotNullExpressionValue(jArrCopyOf, "java.util.Arrays.copyOf(this, size)");
        long[] jArrM5020constructorimpl = s.m5020constructorimpl(jArrCopyOf);
        long[] jArr = {r.m4997constructorimpl(i10)};
        StringBuilder sb2 = new StringBuilder();
        while (!s.m5024equalsimpl0(jArrM5020constructorimpl, mo123getZEROY2RjT0g())) {
            Pair<s, s> pairM97divremGR1PJdc$bignum = m97divremGR1PJdc$bignum(jArrM5020constructorimpl, jArr);
            if (s.m5028isEmptyimpl(pairM97divremGR1PJdc$bignum.getSecond().m5034unboximpl())) {
                sb2.append(0);
            } else {
                sb2.append(n0.m5048toStringJSWoG40(s.m5025getsVKNKU(pairM97divremGR1PJdc$bignum.getSecond().m5034unboximpl(), 0), i10));
            }
            jArrM5020constructorimpl = pairM97divremGR1PJdc$bignum.getFirst().m5034unboximpl();
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "stringBuilder.toString()");
        return l0.reversed(string).toString();
    }

    @Override // com.ionspin.kotlin.bignum.integer.b
    @NotNull
    /* JADX INFO: renamed from: toUByteArray-cMszsnM, reason: not valid java name */
    public byte[] mo164toUByteArraycMszsnM(@NotNull long[] operand) {
        Intrinsics.checkNotNullParameter(operand, "operand");
        long[] jArrM5020constructorimpl = s.m5020constructorimpl(z.reversedArray(m89convertTo64BitRepresentationJIhQxVY$bignum(operand)));
        byte[] bArrM4954constructorimpl = o.m4954constructorimpl(s.m5026getSizeimpl(jArrM5020constructorimpl) * 8);
        int iM5026getSizeimpl = s.m5026getSizeimpl(jArrM5020constructorimpl);
        if (iM5026getSizeimpl > 0) {
            int i10 = 0;
            while (true) {
                int i11 = i10 + 1;
                p.copyInto(com.ionspin.kotlin.bignum.integer.util.a.m4214toBigEndianUByteArrayVKZWuLQ(s.m5025getsVKNKU(jArrM5020constructorimpl, i10)), bArrM4954constructorimpl, i10 * 8, 0, 8);
                if (i11 >= iM5026getSizeimpl) {
                    break;
                }
                i10 = i11;
            }
        }
        ArrayList arrayList = new ArrayList();
        boolean z10 = false;
        for (byte b10 : bArrM4954constructorimpl) {
            if (z10) {
                arrayList.add(n.m4946boximpl(b10));
            } else if (kotlin.p.m4972constructorimpl(b10 & 255) != 0) {
                arrayList.add(n.m4946boximpl(b10));
                z10 = true;
            }
        }
        return q1.toUByteArray(arrayList);
    }

    @NotNull
    /* JADX INFO: renamed from: toomCook3Multiply-j68ebKY, reason: not valid java name */
    public final long[] m165toomCook3Multiplyj68ebKY(@NotNull long[] firstUnchecked, @NotNull long[] secondUnchecked) {
        List listM5018boximpl;
        List listM5018boximpl2;
        Intrinsics.checkNotNullParameter(firstUnchecked, "firstUnchecked");
        Intrinsics.checkNotNullParameter(secondUnchecked, "secondUnchecked");
        if (s.m5026getSizeimpl(firstUnchecked) % 3 != 0) {
            s sVarM5018boximpl = s.m5018boximpl(firstUnchecked);
            int iM5026getSizeimpl = (((s.m5026getSizeimpl(firstUnchecked) + 2) / 3) * 3) - s.m5026getSizeimpl(firstUnchecked);
            long[] jArr = new long[iM5026getSizeimpl];
            for (int i10 = 0; i10 < iM5026getSizeimpl; i10++) {
                jArr[i10] = 0;
            }
            listM5018boximpl = p0.plus((Collection) sVarM5018boximpl, (Iterable) s.m5018boximpl(s.m5020constructorimpl(jArr)));
        } else {
            listM5018boximpl = s.m5018boximpl(firstUnchecked);
        }
        long[] uLongArray = q1.toULongArray(listM5018boximpl);
        if (s.m5026getSizeimpl(secondUnchecked) % 3 != 0) {
            s sVarM5018boximpl2 = s.m5018boximpl(secondUnchecked);
            int iM5026getSizeimpl2 = (((s.m5026getSizeimpl(secondUnchecked) + 2) / 3) * 3) - s.m5026getSizeimpl(secondUnchecked);
            long[] jArr2 = new long[iM5026getSizeimpl2];
            for (int i11 = 0; i11 < iM5026getSizeimpl2; i11++) {
                jArr2[i11] = 0;
            }
            listM5018boximpl2 = p0.plus((Collection) sVarM5018boximpl2, (Iterable) s.m5018boximpl(s.m5020constructorimpl(jArr2)));
        } else {
            listM5018boximpl2 = s.m5018boximpl(secondUnchecked);
        }
        long[] uLongArray2 = q1.toULongArray(listM5018boximpl2);
        int iM5026getSizeimpl3 = s.m5026getSizeimpl(uLongArray);
        int iM5026getSizeimpl4 = s.m5026getSizeimpl(uLongArray2);
        Pair pair = iM5026getSizeimpl3 > iM5026getSizeimpl4 ? new Pair(s.m5018boximpl(uLongArray), s.m5018boximpl(m100extendULongArray9R_UfW4(uLongArray2, iM5026getSizeimpl3 - iM5026getSizeimpl4, 0L))) : iM5026getSizeimpl3 < iM5026getSizeimpl4 ? new Pair(s.m5018boximpl(m100extendULongArray9R_UfW4(uLongArray, iM5026getSizeimpl4 - iM5026getSizeimpl3, 0L)), s.m5018boximpl(uLongArray2)) : new Pair(s.m5018boximpl(uLongArray), s.m5018boximpl(uLongArray2));
        long[] jArrM5034unboximpl = ((s) pair.component1()).m5034unboximpl();
        long[] jArrM5034unboximpl2 = ((s) pair.component2()).m5034unboximpl();
        int iMax = (Math.max(s.m5026getSizeimpl(uLongArray), s.m5026getSizeimpl(uLongArray2)) + 2) / 3;
        boolean z10 = true;
        DefaultConstructorMarker defaultConstructorMarker = null;
        a aVar = new a(q1.toULongArray(f.m5457sliceZRhS8yI(jArrM5034unboximpl, kotlin.ranges.f.until(0, iMax))), z10, defaultConstructorMarker);
        int i12 = iMax * 2;
        a aVar2 = new a(q1.toULongArray(f.m5457sliceZRhS8yI(jArrM5034unboximpl, kotlin.ranges.f.until(iMax, i12))), z10, defaultConstructorMarker);
        int i13 = iMax * 3;
        a aVar3 = new a(q1.toULongArray(f.m5457sliceZRhS8yI(jArrM5034unboximpl, kotlin.ranges.f.until(i12, i13))), z10, defaultConstructorMarker);
        a aVar4 = new a(q1.toULongArray(f.m5457sliceZRhS8yI(jArrM5034unboximpl2, kotlin.ranges.f.until(0, iMax))), z10, defaultConstructorMarker);
        a aVar5 = new a(q1.toULongArray(f.m5457sliceZRhS8yI(jArrM5034unboximpl2, kotlin.ranges.f.until(iMax, i12))), z10, defaultConstructorMarker);
        a aVar6 = new a(q1.toULongArray(f.m5457sliceZRhS8yI(jArrM5034unboximpl2, kotlin.ranges.f.until(i12, i13))), z10, defaultConstructorMarker);
        a aVarPlus$bignum = plus$bignum(aVar, aVar3);
        a aVarPlus$bignum2 = plus$bignum(aVarPlus$bignum, aVar2);
        a aVarMinus$bignum = minus$bignum(aVarPlus$bignum, aVar2);
        a aVarPlus$bignum3 = plus$bignum(aVarMinus$bignum, aVar3);
        a aVar7 = f176n;
        a aVarMinus$bignum2 = minus$bignum(times$bignum(aVarPlus$bignum3, aVar7), aVar);
        a aVarPlus$bignum4 = plus$bignum(aVar4, aVar6);
        a aVarPlus$bignum5 = plus$bignum(aVarPlus$bignum4, aVar5);
        a aVarMinus$bignum3 = minus$bignum(aVarPlus$bignum4, aVar5);
        a aVarMinus$bignum4 = minus$bignum(times$bignum(plus$bignum(aVarMinus$bignum3, aVar6), aVar7), aVar4);
        a aVarTimes$bignum = times$bignum(aVar, aVar4);
        a aVarTimes$bignum2 = times$bignum(aVarPlus$bignum2, aVarPlus$bignum5);
        a aVarTimes$bignum3 = times$bignum(aVarMinus$bignum, aVarMinus$bignum3);
        a aVarTimes$bignum4 = times$bignum(aVarMinus$bignum2, aVarMinus$bignum4);
        a aVarTimes$bignum5 = times$bignum(aVar3, aVar6);
        a aVarDiv$bignum = div$bignum(minus$bignum(aVarTimes$bignum4, aVarTimes$bignum2), new a(new long[]{3}, z10, defaultConstructorMarker));
        a aVarShr$bignum = shr$bignum(minus$bignum(aVarTimes$bignum2, aVarTimes$bignum3), 1);
        a aVarMinus$bignum5 = minus$bignum(aVarTimes$bignum3, aVarTimes$bignum);
        a aVarPlus$bignum6 = plus$bignum(shr$bignum(minus$bignum(aVarMinus$bignum5, aVarDiv$bignum), 1), times$bignum(aVar7, aVarTimes$bignum5));
        return plus$bignum(plus$bignum(plus$bignum(plus$bignum(aVarTimes$bignum, shl$bignum(minus$bignum(aVarShr$bignum, aVarPlus$bignum6), iMax * 63)), shl$bignum(minus$bignum(plus$bignum(aVarMinus$bignum5, aVarShr$bignum), aVarTimes$bignum5), iMax * WebSocketProtocol.PAYLOAD_SHORT)), shl$bignum(aVarPlus$bignum6, iMax * 189)), shl$bignum(aVarTimes$bignum5, iMax * 252)).m173getUnsignedValueY2RjT0g();
    }

    @NotNull
    /* JADX INFO: renamed from: toomCook3WithCorrectedSizes-j68ebKY, reason: not valid java name */
    public final long[] m166toomCook3WithCorrectedSizesj68ebKY(@NotNull long[] firstUnchecked, @NotNull long[] secondUnchecked) {
        Intrinsics.checkNotNullParameter(firstUnchecked, "firstUnchecked");
        Intrinsics.checkNotNullParameter(secondUnchecked, "secondUnchecked");
        throw new NotImplementedError("An operation is not implemented: ");
    }

    @Override // com.ionspin.kotlin.bignum.integer.b
    /* JADX INFO: renamed from: trailingZeroBits-QwZRm1k, reason: not valid java name */
    public int mo167trailingZeroBitsQwZRm1k(@NotNull long[] value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (d(value)) {
            return 0;
        }
        ArrayList arrayList = new ArrayList();
        for (long j10 : value) {
            if (j10 != 0) {
                break;
            }
            arrayList.add(r.m4996boximpl(j10));
        }
        int size = arrayList.size();
        if (size == s.m5026getSizeimpl(value)) {
            return 0;
        }
        return m168trailingZeroBitsVKZWuLQ(s.m5025getsVKNKU(value, size)) + (size * 63);
    }

    /* JADX INFO: renamed from: trailingZeroBits-VKZWuLQ, reason: not valid java name */
    public final int m168trailingZeroBitsVKZWuLQ(long j10) {
        return m137numberOfTrailingZerosInAWordVKZWuLQ(j10);
    }

    @Override // com.ionspin.kotlin.bignum.integer.b
    @NotNull
    /* JADX INFO: renamed from: xor-j68ebKY, reason: not valid java name */
    public long[] mo169xorj68ebKY(@NotNull long[] operand, @NotNull long[] mask) {
        Intrinsics.checkNotNullParameter(operand, "operand");
        Intrinsics.checkNotNullParameter(mask, "mask");
        if (s.m5026getSizeimpl(operand) < s.m5026getSizeimpl(mask)) {
            return mo169xorj68ebKY(mask, operand);
        }
        int iM5026getSizeimpl = s.m5026getSizeimpl(operand);
        long[] jArr = new long[iM5026getSizeimpl];
        int i10 = 0;
        while (i10 < iM5026getSizeimpl) {
            jArr[i10] = i10 < s.m5026getSizeimpl(mask) ? r.m4997constructorimpl(s.m5025getsVKNKU(operand, i10) ^ s.m5025getsVKNKU(mask, i10)) : r.m4997constructorimpl(s.m5025getsVKNKU(operand, i10));
            i10++;
        }
        return m149removeLeadingZerosJIhQxVY(s.m5020constructorimpl(jArr));
    }
}
