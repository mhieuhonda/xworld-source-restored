package org.bouncycastle.math.ec;

import android.R;
import android.support.v4.media.session.PlaybackStateCompat;
import androidx.fragment.app.o0;
import com.facebook.appevents.AppEventsConstants;
import com.facebook.internal.NativeProtocol;
import com.google.api.client.googleapis.media.MediaHttpDownloader;
import com.google.common.base.Ascii;
import com.google.common.primitives.Shorts;
import java.math.BigInteger;
import net.zetetic.database.sqlcipher.SQLiteDatabase;
import org.apache.commons.sudcompress.archivers.zip.UnixStat;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes7.dex */
public class o implements Cloneable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final short[] f35787b = {0, 1, 4, 5, 16, 17, 20, 21, 64, 65, 68, 69, 80, 81, 84, 85, 256, 257, 260, 261, 272, 273, 276, 277, 320, 321, 324, 325, 336, 337, 340, 341, 1024, 1025, 1028, 1029, 1040, 1041, 1044, 1045, 1088, 1089, 1092, 1093, 1104, 1105, 1108, 1109, 1280, 1281, 1284, 1285, 1296, 1297, 1300, 1301, 1344, 1345, 1348, 1349, 1360, 1361, 1364, 1365, 4096, 4097, 4100, 4101, 4112, 4113, 4116, 4117, 4160, 4161, 4164, 4165, 4176, 4177, 4180, 4181, 4352, 4353, 4356, 4357, 4368, 4369, 4372, 4373, 4416, 4417, 4420, 4421, 4432, 4433, 4436, 4437, 5120, 5121, 5124, 5125, 5136, 5137, 5140, 5141, 5184, 5185, 5188, 5189, 5200, 5201, 5204, 5205, 5376, 5377, 5380, 5381, 5392, 5393, 5396, 5397, 5440, 5441, 5444, 5445, 5456, 5457, 5460, 5461, Shorts.MAX_POWER_OF_TWO, 16385, 16388, 16389, 16400, 16401, 16404, 16405, 16448, 16449, 16452, 16453, 16464, 16465, 16468, 16469, 16640, 16641, 16644, 16645, 16656, 16657, 16660, 16661, 16704, 16705, 16708, 16709, 16720, 16721, 16724, 16725, 17408, 17409, 17412, 17413, 17424, 17425, 17428, 17429, 17472, 17473, 17476, 17477, 17488, 17489, 17492, 17493, 17664, 17665, 17668, 17669, 17680, 17681, 17684, 17685, 17728, 17729, 17732, 17733, 17744, 17745, 17748, 17749, 20480, 20481, 20484, 20485, 20496, 20497, 20500, 20501, 20544, 20545, 20548, 20549, 20560, 20561, 20564, 20565, 20736, 20737, 20740, 20741, 20752, 20753, 20756, 20757, 20800, 20801, 20804, 20805, 20816, 20817, 20820, 20821, 21504, 21505, 21508, 21509, 21520, 21521, 21524, 21525, 21568, 21569, 21572, 21573, 21584, 21585, 21588, 21589, 21760, 21761, 21764, 21765, 21776, 21777, 21780, 21781, 21824, 21825, 21828, 21829, 21840, 21841, 21844, 21845};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int[] f35788c = {0, 1, 8, 9, 64, 65, 72, 73, 512, 513, 520, 521, 576, 577, 584, 585, 4096, o0.TRANSIT_FRAGMENT_OPEN, 4104, 4105, 4160, 4161, 4168, 4169, 4608, 4609, 4616, 4617, 4672, 4673, 4680, 4681, 32768, 32769, 32776, 32777, 32832, 32833, 32840, 32841, 33280, 33281, 33288, 33289, 33344, 33345, 33352, 33353, 36864, 36865, 36872, 36873, 36928, 36929, 36936, 36937, 37376, 37377, 37384, 37385, 37440, 37441, 37448, 37449, 262144, 262145, 262152, 262153, 262208, 262209, 262216, 262217, 262656, 262657, 262664, 262665, 262720, 262721, 262728, 262729, 266240, 266241, 266248, 266249, 266304, 266305, 266312, 266313, 266752, 266753, 266760, 266761, 266816, 266817, 266824, 266825, 294912, 294913, 294920, 294921, 294976, 294977, 294984, 294985, 295424, 295425, 295432, 295433, 295488, 295489, 295496, 295497, 299008, 299009, 299016, 299017, 299072, 299073, 299080, 299081, 299520, 299521, 299528, 299529, 299584, 299585, 299592, 299593};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int[] f35789d = {0, 1, 16, 17, 256, androidx.constraintlayout.core.widgets.i.OPTIMIZATION_STANDARD, 272, 273, 4096, o0.TRANSIT_FRAGMENT_OPEN, 4112, 4113, 4352, 4353, 4368, 4369, 65536, NativeProtocol.MESSAGE_GET_ACCESS_TOKEN_REPLY, 65552, 65553, 65792, 65793, 65808, 65809, 69632, 69633, 69648, 69649, 69888, 69889, 69904, 69905, 1048576, 1048577, 1048592, 1048593, 1048832, 1048833, 1048848, 1048849, 1052672, 1052673, 1052688, 1052689, 1052928, 1052929, 1052944, 1052945, 1114112, 1114113, 1114128, 1114129, 1114368, 1114369, 1114384, 1114385, 1118208, 1118209, 1118224, 1118225, 1118464, 1118465, 1118480, 1118481, 16777216, 16777217, 16777232, 16777233, 16777472, 16777473, 16777488, 16777489, 16781312, 16781313, 16781328, 16781329, 16781568, 16781569, 16781584, 16781585, R.attr.theme, R.attr.label, R.attr.exported, R.attr.process, R.attr.transcriptMode, R.attr.cacheColorHint, R.attr.childIndicatorRight, R.attr.childDivider, 16846848, 16846849, 16846864, 16846865, 16847104, 16847105, 16847120, 16847121, R.raw.loaderror, R.raw.nodomain, 17825808, 17825809, 17826048, 17826049, 17826064, 17826065, 17829888, 17829889, 17829904, 17829905, 17830144, 17830145, 17830160, 17830161, R.bool.config_sendPackageName, R.bool.config_showDefaultAssistant, R.bool.allow_test_udfps, R.bool.auto_data_switch_ping_test_before_switch, R.bool.config_cecRoutingControl_userConfigurable, R.bool.config_cecSetMenuLanguageDisabled_allowed, R.bool.config_cecSystemAudioModeMutingDisabled_allowed, R.bool.config_cecSystemAudioModeMutingDisabled_default, 17895424, 17895425, 17895440, 17895441, 17895680, 17895681, 17895696, 17895697, SQLiteDatabase.CREATE_IF_NECESSARY, 268435457, 268435472, 268435473, 268435712, 268435713, 268435728, 268435729, 268439552, 268439553, 268439568, 268439569, 268439808, 268439809, 268439824, 268439825, 268500992, 268500993, 268501008, 268501009, 268501248, 268501249, 268501264, 268501265, 268505088, 268505089, 268505104, 268505105, 268505344, 268505345, 268505360, 268505361, 269484032, 269484033, 269484048, 269484049, 269484288, 269484289, 269484304, 269484305, 269488128, 269488129, 269488144, 269488145, 269488384, 269488385, 269488400, 269488401, 269549568, 269549569, 269549584, 269549585, 269549824, 269549825, 269549840, 269549841, 269553664, 269553665, 269553680, 269553681, 269553920, 269553921, 269553936, 269553937, 285212672, 285212673, 285212688, 285212689, 285212928, 285212929, 285212944, 285212945, 285216768, 285216769, 285216784, 285216785, 285217024, 285217025, 285217040, 285217041, 285278208, 285278209, 285278224, 285278225, 285278464, 285278465, 285278480, 285278481, 285282304, 285282305, 285282320, 285282321, 285282560, 285282561, 285282576, 285282577, 286261248, 286261249, 286261264, 286261265, 286261504, 286261505, 286261520, 286261521, 286265344, 286265345, 286265360, 286265361, 286265600, 286265601, 286265616, 286265617, 286326784, 286326785, 286326800, 286326801, 286327040, 286327041, 286327056, 286327057, 286330880, 286330881, 286330896, 286330897, 286331136, 286331137, 286331152, 286331153};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int[] f35790e = {0, 1, 32, 33, 1024, 1025, 1056, 1057, 32768, 32769, 32800, 32801, 33792, 33793, 33824, 33825, 1048576, 1048577, 1048608, 1048609, 1049600, 1049601, 1049632, 1049633, 1081344, 1081345, 1081376, 1081377, 1082368, 1082369, 1082400, 1082401, MediaHttpDownloader.MAXIMUM_CHUNK_SIZE, 33554433, 33554464, 33554465, 33555456, 33555457, 33555488, 33555489, 33587200, 33587201, 33587232, 33587233, 33588224, 33588225, 33588256, 33588257, 34603008, 34603009, 34603040, 34603041, 34604032, 34604033, 34604064, 34604065, 34635776, 34635777, 34635808, 34635809, 34636800, 34636801, 34636832, 34636833, 1073741824, 1073741825, 1073741856, 1073741857, 1073742848, 1073742849, 1073742880, 1073742881, 1073774592, 1073774593, 1073774624, 1073774625, 1073775616, 1073775617, 1073775648, 1073775649, 1074790400, 1074790401, 1074790432, 1074790433, 1074791424, 1074791425, 1074791456, 1074791457, 1074823168, 1074823169, 1074823200, 1074823201, 1074824192, 1074824193, 1074824224, 1074824225, 1107296256, 1107296257, 1107296288, 1107296289, 1107297280, 1107297281, 1107297312, 1107297313, 1107329024, 1107329025, 1107329056, 1107329057, 1107330048, 1107330049, 1107330080, 1107330081, 1108344832, 1108344833, 1108344864, 1108344865, 1108345856, 1108345857, 1108345888, 1108345889, 1108377600, 1108377601, 1108377632, 1108377633, 1108378624, 1108378625, 1108378656, 1108378657};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final long[] f35791f = {0, 1, 128, 129, 16384, 16385, 16512, 16513, PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE, 2097153, 2097280, 2097281, 2113536, 2113537, 2113664, 2113665, 268435456, 268435457, 268435584, 268435585, 268451840, 268451841, 268451968, 268451969, 270532608, 270532609, 270532736, 270532737, 270548992, 270548993, 270549120, 270549121, IjkMediaMeta.AV_CH_LOW_FREQUENCY_2, 34359738369L, 34359738496L, 34359738497L, 34359754752L, 34359754753L, 34359754880L, 34359754881L, 34361835520L, 34361835521L, 34361835648L, 34361835649L, 34361851904L, 34361851905L, 34361852032L, 34361852033L, 34628173824L, 34628173825L, 34628173952L, 34628173953L, 34628190208L, 34628190209L, 34628190336L, 34628190337L, 34630270976L, 34630270977L, 34630271104L, 34630271105L, 34630287360L, 34630287361L, 34630287488L, 34630287489L, 4398046511104L, 4398046511105L, 4398046511232L, 4398046511233L, 4398046527488L, 4398046527489L, 4398046527616L, 4398046527617L, 4398048608256L, 4398048608257L, 4398048608384L, 4398048608385L, 4398048624640L, 4398048624641L, 4398048624768L, 4398048624769L, 4398314946560L, 4398314946561L, 4398314946688L, 4398314946689L, 4398314962944L, 4398314962945L, 4398314963072L, 4398314963073L, 4398317043712L, 4398317043713L, 4398317043840L, 4398317043841L, 4398317060096L, 4398317060097L, 4398317060224L, 4398317060225L, 4432406249472L, 4432406249473L, 4432406249600L, 4432406249601L, 4432406265856L, 4432406265857L, 4432406265984L, 4432406265985L, 4432408346624L, 4432408346625L, 4432408346752L, 4432408346753L, 4432408363008L, 4432408363009L, 4432408363136L, 4432408363137L, 4432674684928L, 4432674684929L, 4432674685056L, 4432674685057L, 4432674701312L, 4432674701313L, 4432674701440L, 4432674701441L, 4432676782080L, 4432676782081L, 4432676782208L, 4432676782209L, 4432676798464L, 4432676798465L, 4432676798592L, 4432676798593L, 562949953421312L, 562949953421313L, 562949953421440L, 562949953421441L, 562949953437696L, 562949953437697L, 562949953437824L, 562949953437825L, 562949955518464L, 562949955518465L, 562949955518592L, 562949955518593L, 562949955534848L, 562949955534849L, 562949955534976L, 562949955534977L, 562950221856768L, 562950221856769L, 562950221856896L, 562950221856897L, 562950221873152L, 562950221873153L, 562950221873280L, 562950221873281L, 562950223953920L, 562950223953921L, 562950223954048L, 562950223954049L, 562950223970304L, 562950223970305L, 562950223970432L, 562950223970433L, 562984313159680L, 562984313159681L, 562984313159808L, 562984313159809L, 562984313176064L, 562984313176065L, 562984313176192L, 562984313176193L, 562984315256832L, 562984315256833L, 562984315256960L, 562984315256961L, 562984315273216L, 562984315273217L, 562984315273344L, 562984315273345L, 562984581595136L, 562984581595137L, 562984581595264L, 562984581595265L, 562984581611520L, 562984581611521L, 562984581611648L, 562984581611649L, 562984583692288L, 562984583692289L, 562984583692416L, 562984583692417L, 562984583708672L, 562984583708673L, 562984583708800L, 562984583708801L, 567347999932416L, 567347999932417L, 567347999932544L, 567347999932545L, 567347999948800L, 567347999948801L, 567347999948928L, 567347999948929L, 567348002029568L, 567348002029569L, 567348002029696L, 567348002029697L, 567348002045952L, 567348002045953L, 567348002046080L, 567348002046081L, 567348268367872L, 567348268367873L, 567348268368000L, 567348268368001L, 567348268384256L, 567348268384257L, 567348268384384L, 567348268384385L, 567348270465024L, 567348270465025L, 567348270465152L, 567348270465153L, 567348270481408L, 567348270481409L, 567348270481536L, 567348270481537L, 567382359670784L, 567382359670785L, 567382359670912L, 567382359670913L, 567382359687168L, 567382359687169L, 567382359687296L, 567382359687297L, 567382361767936L, 567382361767937L, 567382361768064L, 567382361768065L, 567382361784320L, 567382361784321L, 567382361784448L, 567382361784449L, 567382628106240L, 567382628106241L, 567382628106368L, 567382628106369L, 567382628122624L, 567382628122625L, 567382628122752L, 567382628122753L, 567382630203392L, 567382630203393L, 567382630203520L, 567382630203521L, 567382630219776L, 567382630219777L, 567382630219904L, 567382630219905L, 72057594037927936L, 72057594037927937L, 72057594037928064L, 72057594037928065L, 72057594037944320L, 72057594037944321L, 72057594037944448L, 72057594037944449L, 72057594040025088L, 72057594040025089L, 72057594040025216L, 72057594040025217L, 72057594040041472L, 72057594040041473L, 72057594040041600L, 72057594040041601L, 72057594306363392L, 72057594306363393L, 72057594306363520L, 72057594306363521L, 72057594306379776L, 72057594306379777L, 72057594306379904L, 72057594306379905L, 72057594308460544L, 72057594308460545L, 72057594308460672L, 72057594308460673L, 72057594308476928L, 72057594308476929L, 72057594308477056L, 72057594308477057L, 72057628397666304L, 72057628397666305L, 72057628397666432L, 72057628397666433L, 72057628397682688L, 72057628397682689L, 72057628397682816L, 72057628397682817L, 72057628399763456L, 72057628399763457L, 72057628399763584L, 72057628399763585L, 72057628399779840L, 72057628399779841L, 72057628399779968L, 72057628399779969L, 72057628666101760L, 72057628666101761L, 72057628666101888L, 72057628666101889L, 72057628666118144L, 72057628666118145L, 72057628666118272L, 72057628666118273L, 72057628668198912L, 72057628668198913L, 72057628668199040L, 72057628668199041L, 72057628668215296L, 72057628668215297L, 72057628668215424L, 72057628668215425L, 72061992084439040L, 72061992084439041L, 72061992084439168L, 72061992084439169L, 72061992084455424L, 72061992084455425L, 72061992084455552L, 72061992084455553L, 72061992086536192L, 72061992086536193L, 72061992086536320L, 72061992086536321L, 72061992086552576L, 72061992086552577L, 72061992086552704L, 72061992086552705L, 72061992352874496L, 72061992352874497L, 72061992352874624L, 72061992352874625L, 72061992352890880L, 72061992352890881L, 72061992352891008L, 72061992352891009L, 72061992354971648L, 72061992354971649L, 72061992354971776L, 72061992354971777L, 72061992354988032L, 72061992354988033L, 72061992354988160L, 72061992354988161L, 72062026444177408L, 72062026444177409L, 72062026444177536L, 72062026444177537L, 72062026444193792L, 72062026444193793L, 72062026444193920L, 72062026444193921L, 72062026446274560L, 72062026446274561L, 72062026446274688L, 72062026446274689L, 72062026446290944L, 72062026446290945L, 72062026446291072L, 72062026446291073L, 72062026712612864L, 72062026712612865L, 72062026712612992L, 72062026712612993L, 72062026712629248L, 72062026712629249L, 72062026712629376L, 72062026712629377L, 72062026714710016L, 72062026714710017L, 72062026714710144L, 72062026714710145L, 72062026714726400L, 72062026714726401L, 72062026714726528L, 72062026714726529L, 72620543991349248L, 72620543991349249L, 72620543991349376L, 72620543991349377L, 72620543991365632L, 72620543991365633L, 72620543991365760L, 72620543991365761L, 72620543993446400L, 72620543993446401L, 72620543993446528L, 72620543993446529L, 72620543993462784L, 72620543993462785L, 72620543993462912L, 72620543993462913L, 72620544259784704L, 72620544259784705L, 72620544259784832L, 72620544259784833L, 72620544259801088L, 72620544259801089L, 72620544259801216L, 72620544259801217L, 72620544261881856L, 72620544261881857L, 72620544261881984L, 72620544261881985L, 72620544261898240L, 72620544261898241L, 72620544261898368L, 72620544261898369L, 72620578351087616L, 72620578351087617L, 72620578351087744L, 72620578351087745L, 72620578351104000L, 72620578351104001L, 72620578351104128L, 72620578351104129L, 72620578353184768L, 72620578353184769L, 72620578353184896L, 72620578353184897L, 72620578353201152L, 72620578353201153L, 72620578353201280L, 72620578353201281L, 72620578619523072L, 72620578619523073L, 72620578619523200L, 72620578619523201L, 72620578619539456L, 72620578619539457L, 72620578619539584L, 72620578619539585L, 72620578621620224L, 72620578621620225L, 72620578621620352L, 72620578621620353L, 72620578621636608L, 72620578621636609L, 72620578621636736L, 72620578621636737L, 72624942037860352L, 72624942037860353L, 72624942037860480L, 72624942037860481L, 72624942037876736L, 72624942037876737L, 72624942037876864L, 72624942037876865L, 72624942039957504L, 72624942039957505L, 72624942039957632L, 72624942039957633L, 72624942039973888L, 72624942039973889L, 72624942039974016L, 72624942039974017L, 72624942306295808L, 72624942306295809L, 72624942306295936L, 72624942306295937L, 72624942306312192L, 72624942306312193L, 72624942306312320L, 72624942306312321L, 72624942308392960L, 72624942308392961L, 72624942308393088L, 72624942308393089L, 72624942308409344L, 72624942308409345L, 72624942308409472L, 72624942308409473L, 72624976397598720L, 72624976397598721L, 72624976397598848L, 72624976397598849L, 72624976397615104L, 72624976397615105L, 72624976397615232L, 72624976397615233L, 72624976399695872L, 72624976399695873L, 72624976399696000L, 72624976399696001L, 72624976399712256L, 72624976399712257L, 72624976399712384L, 72624976399712385L, 72624976666034176L, 72624976666034177L, 72624976666034304L, 72624976666034305L, 72624976666050560L, 72624976666050561L, 72624976666050688L, 72624976666050689L, 72624976668131328L, 72624976668131329L, 72624976668131456L, 72624976668131457L, 72624976668147712L, 72624976668147713L, 72624976668147840L, 72624976668147841L};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final byte[] f35792g = {0, 1, 2, 2, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long[] f35793a;

    public o(int i10) {
        this.f35793a = new long[i10];
    }

    public static void A(long j10, long[] jArr, int i10, long[] jArr2, int i11) {
        int i12 = i10;
        long[] jArr3 = jArr2;
        int i13 = i11;
        if ((j10 & 1) != 0) {
            a(jArr3, i13, jArr, 0, i12);
        }
        long j11 = j10;
        int i14 = 1;
        while (true) {
            j11 >>>= 1;
            if (j11 == 0) {
                return;
            }
            if ((j11 & 1) != 0) {
                long jF = f(jArr3, i13, jArr, 0, i12, i14);
                if (jF != 0) {
                    int i15 = i11 + i10;
                    jArr2[i15] = jArr2[i15] ^ jF;
                }
            }
            i14++;
            i12 = i10;
            jArr3 = jArr2;
            i13 = i11;
        }
    }

    public static void B(long[] jArr, int i10, int i11, int i12, int[] iArr) {
        k(jArr, i10, i11);
        int i13 = i11 - i12;
        int length = iArr.length;
        while (true) {
            length--;
            if (length < 0) {
                k(jArr, i10, i13);
                return;
            }
            k(jArr, i10, iArr[length] + i13);
        }
    }

    public static void C(long[] jArr, int i10, int i11, int i12, int[] iArr) {
        while (true) {
            i11--;
            if (i11 < i12) {
                return;
            }
            if (M(jArr, i10, i11)) {
                B(jArr, i10, i11, i12, iArr);
            }
        }
    }

    public static int D(long[] jArr, int i10, int i11, int i12, int[] iArr) {
        int i13 = (i12 + 63) >>> 6;
        if (i11 < i13) {
            return i11;
        }
        int i14 = i11 << 6;
        int iMin = Math.min(i14, (i12 << 1) - 1);
        int i15 = i14 - iMin;
        int i16 = i11;
        while (i15 >= 64) {
            i16--;
            i15 -= 64;
        }
        int length = iArr.length;
        int i17 = iArr[length - 1];
        int i18 = length > 1 ? iArr[length - 2] : 0;
        int iMax = Math.max(i12, i17 + 64);
        int iMin2 = (i15 + Math.min(iMin - iMax, i12 - i18)) >> 6;
        if (iMin2 > 1) {
            int i19 = i16 - iMin2;
            int i20 = i16;
            F(jArr, i10, i20, i19, i12, iArr);
            i16 = i20;
            while (i16 > i19) {
                i16--;
                jArr[i10 + i16] = 0;
            }
            iMin = i19 << 6;
        }
        int i21 = iMin;
        int i22 = i16;
        if (i21 > iMax) {
            H(jArr, i10, i22, iMax, i12, iArr);
        } else {
            iMax = i21;
        }
        if (iMax > i12) {
            C(jArr, i10, iMax, i12, iArr);
        }
        return i13;
    }

    public static o E(long[] jArr, int i10, int i11, int i12, int[] iArr) {
        return new o(jArr, i10, D(jArr, i10, i11, i12, iArr));
    }

    public static void F(long[] jArr, int i10, int i11, int i12, int i13, int[] iArr) {
        int i14 = (i12 << 6) - i13;
        int length = iArr.length;
        while (true) {
            length--;
            if (length < 0) {
                l(jArr, i10, jArr, i10 + i12, i11 - i12, i14);
                return;
            }
            l(jArr, i10, jArr, i10 + i12, i11 - i12, i14 + iArr[length]);
        }
    }

    public static void G(long[] jArr, int i10, int i11, long j10, int i12, int[] iArr) {
        int i13 = i11 - i12;
        int length = iArr.length;
        while (true) {
            length--;
            if (length < 0) {
                m(jArr, i10, i13, j10);
                return;
            }
            m(jArr, i10, iArr[length] + i13, j10);
        }
    }

    public static void H(long[] jArr, int i10, int i11, int i12, int i13, int[] iArr) {
        int i14 = i12 >>> 6;
        int i15 = i11;
        while (true) {
            i15--;
            if (i15 <= i14) {
                break;
            }
            int i16 = i10 + i15;
            long j10 = jArr[i16];
            if (j10 != 0) {
                jArr[i16] = 0;
                G(jArr, i10, i15 << 6, j10, i13, iArr);
            }
        }
        int i17 = i12 & 63;
        int i18 = i10 + i14;
        long j11 = jArr[i18];
        long j12 = j11 >>> i17;
        if (j12 != 0) {
            jArr[i18] = (j12 << i17) ^ j11;
            G(jArr, i10, i12, j12, i13, iArr);
        }
    }

    public static long J(long[] jArr, int i10, int i11, int i12) {
        int i13 = 64 - i12;
        long j10 = 0;
        for (int i14 = 0; i14 < i11; i14++) {
            int i15 = i10 + i14;
            long j11 = jArr[i15];
            jArr[i15] = j10 | (j11 << i12);
            j10 = j11 >>> i13;
        }
        return j10;
    }

    public static long K(long[] jArr, int i10, long[] jArr2, int i11, int i12, int i13) {
        int i14 = 64 - i13;
        long j10 = 0;
        for (int i15 = 0; i15 < i12; i15++) {
            long j11 = jArr[i10 + i15];
            jArr2[i11 + i15] = j10 | (j11 << i13);
            j10 = j11 >>> i14;
        }
        return j10;
    }

    public static void L(long[] jArr, int i10, int i11, int[] iArr) {
        int i12 = i10 << 1;
        while (true) {
            i10--;
            if (i10 < 0) {
                return;
            }
            long j10 = jArr[i10];
            jArr[i12 - 1] = o((int) (j10 >>> 32));
            i12 -= 2;
            jArr[i12] = o((int) j10);
        }
    }

    public static boolean M(long[] jArr, int i10, int i11) {
        return (jArr[i10 + (i11 >>> 6)] & (1 << (i11 & 63))) != 0;
    }

    public static void a(long[] jArr, int i10, long[] jArr2, int i11, int i12) {
        for (int i13 = 0; i13 < i12; i13++) {
            int i14 = i10 + i13;
            jArr[i14] = jArr[i14] ^ jArr2[i11 + i13];
        }
    }

    public static void b(long[] jArr, int i10, long[] jArr2, int i11, long[] jArr3, int i12, int i13) {
        for (int i14 = 0; i14 < i13; i14++) {
            jArr3[i12 + i14] = jArr[i10 + i14] ^ jArr2[i11 + i14];
        }
    }

    public static void c(long[] jArr, int i10, long[] jArr2, int i11, long[] jArr3, int i12, int i13) {
        for (int i14 = 0; i14 < i13; i14++) {
            int i15 = i10 + i14;
            jArr[i15] = jArr[i15] ^ (jArr2[i11 + i14] ^ jArr3[i12 + i14]);
        }
    }

    public static long e(long[] jArr, int i10, long[] jArr2, int i11, int i12, int i13) {
        int i14 = 64 - i13;
        long j10 = 0;
        while (true) {
            i12--;
            if (i12 < 0) {
                return j10;
            }
            long j11 = jArr2[i11 + i12];
            int i15 = i10 + i12;
            jArr[i15] = (j10 | (j11 >>> i13)) ^ jArr[i15];
            j10 = j11 << i14;
        }
    }

    public static long f(long[] jArr, int i10, long[] jArr2, int i11, int i12, int i13) {
        int i14 = 64 - i13;
        long j10 = 0;
        for (int i15 = 0; i15 < i12; i15++) {
            long j11 = jArr2[i11 + i15];
            int i16 = i10 + i15;
            jArr[i16] = (j10 | (j11 << i13)) ^ jArr[i16];
            j10 = j11 >>> i14;
        }
        return j10;
    }

    public static int g(long j10) {
        int i10;
        int i11 = 32;
        int i12 = (int) (j10 >>> 32);
        if (i12 == 0) {
            i12 = (int) j10;
            i11 = 0;
        }
        int i13 = i12 >>> 16;
        if (i13 == 0) {
            int i14 = i12 >>> 8;
            i10 = i14 == 0 ? f35792g[i12] : f35792g[i14] + 8;
        } else {
            int i15 = i12 >>> 24;
            i10 = i15 == 0 ? f35792g[i13] + 16 : f35792g[i15] + Ascii.CAN;
        }
        return i11 + i10;
    }

    public static void j(long[] jArr, int i10, int i11, int i12, int i13) {
        for (int i14 = 0; i14 < i13; i14++) {
            long j10 = jArr[i10 + i14];
            int i15 = i11 + i14;
            jArr[i15] = jArr[i15] ^ j10;
            int i16 = i12 + i14;
            jArr[i16] = j10 ^ jArr[i16];
        }
    }

    public static void k(long[] jArr, int i10, int i11) {
        int i12 = i10 + (i11 >>> 6);
        jArr[i12] = (1 << (i11 & 63)) ^ jArr[i12];
    }

    public static void l(long[] jArr, int i10, long[] jArr2, int i11, int i12, int i13) {
        int i14 = i10 + (i13 >>> 6);
        int i15 = i13 & 63;
        if (i15 == 0) {
            a(jArr, i14, jArr2, i11, i12);
        } else {
            jArr[i14] = e(jArr, i14 + 1, jArr2, i11, i12, 64 - i15) ^ jArr[i14];
        }
    }

    public static void m(long[] jArr, int i10, int i11, long j10) {
        int i12 = i10 + (i11 >>> 6);
        int i13 = i11 & 63;
        if (i13 == 0) {
            jArr[i12] = j10 ^ jArr[i12];
            return;
        }
        jArr[i12] = jArr[i12] ^ (j10 << i13);
        long j11 = j10 >>> (64 - i13);
        if (j11 != 0) {
            int i14 = i12 + 1;
            jArr[i14] = j11 ^ jArr[i14];
        }
    }

    public static void n(long[] jArr, int i10, long[] jArr2, int i11, int i12, int i13) {
        if (i13 == 3) {
            s(jArr, i10, jArr2, i11, i12);
            return;
        }
        if (i13 == 5) {
            x(jArr, i10, jArr2, i11, i12);
        } else if (i13 != 7) {
            q(jArr, i10, jArr2, i11, i12, f35792g[i13] - 1);
        } else {
            z(jArr, i10, jArr2, i11, i12);
        }
    }

    public static long o(int i10) {
        short[] sArr = f35787b;
        int i11 = sArr[i10 & 255] | (sArr[(i10 >>> 8) & 255] << 16);
        return (((long) i11) & 4294967295L) | ((((long) ((sArr[i10 >>> 24] << 16) | sArr[(i10 >>> 16) & 255])) & 4294967295L) << 32);
    }

    public static long p(long j10, int i10) {
        while (i10 > 1) {
            i10 -= 2;
            j10 = (v(((int) (j10 >>> 48)) & 65535) << 3) | (v(((int) (j10 >>> 16)) & 65535) << 1) | v(((int) j10) & 65535) | (v(((int) (j10 >>> 32)) & 65535) << 2);
        }
        if (i10 <= 0) {
            return j10;
        }
        return (o((int) (j10 >>> 32)) << 1) | o((int) j10);
    }

    public static void q(long[] jArr, int i10, long[] jArr2, int i11, int i12, int i13) {
        for (int i14 = 0; i14 < i12; i14++) {
            jArr2[i11 + i14] = p(jArr[i10 + i14], i13);
        }
    }

    public static long r(long j10) {
        return (u(((int) (j10 >>> 42)) & 2097151) << 2) | (Long.MIN_VALUE & j10) | u(((int) j10) & 2097151) | (u(((int) (j10 >>> 21)) & 2097151) << 1);
    }

    public static void s(long[] jArr, int i10, long[] jArr2, int i11, int i12) {
        for (int i13 = 0; i13 < i12; i13++) {
            jArr2[i11 + i13] = r(jArr[i10 + i13]);
        }
    }

    public static long t(int i10) {
        int[] iArr = f35790e;
        int i11 = iArr[i10 & 127];
        return (((long) i11) & 4294967295L) | ((((long) iArr[i10 >>> 7]) & 4294967295L) << 35);
    }

    public static long u(int i10) {
        int[] iArr = f35788c;
        int i11 = iArr[i10 & 127];
        return (((long) i11) & 4294967295L) | ((((long) iArr[i10 >>> 14]) & 4294967295L) << 42) | ((((long) iArr[(i10 >>> 7) & 127]) & 4294967295L) << 21);
    }

    public static long v(int i10) {
        int[] iArr = f35789d;
        int i11 = iArr[i10 & 255];
        return (((long) i11) & 4294967295L) | ((((long) iArr[i10 >>> 8]) & 4294967295L) << 32);
    }

    public static long w(long j10) {
        return (t(((int) (j10 >>> 52)) & 8191) << 4) | t(((int) j10) & 8191) | (t(((int) (j10 >>> 13)) & 8191) << 1) | (t(((int) (j10 >>> 26)) & 8191) << 2) | (t(((int) (j10 >>> 39)) & 8191) << 3);
    }

    public static void x(long[] jArr, int i10, long[] jArr2, int i11, int i12) {
        for (int i13 = 0; i13 < i12; i13++) {
            jArr2[i11 + i13] = w(jArr[i10 + i13]);
        }
    }

    public static long y(long j10) {
        long[] jArr = f35791f;
        return (jArr[((int) (j10 >>> 54)) & UnixStat.DEFAULT_LINK_PERM] << 6) | (Long.MIN_VALUE & j10) | jArr[((int) j10) & UnixStat.DEFAULT_LINK_PERM] | (jArr[((int) (j10 >>> 9)) & UnixStat.DEFAULT_LINK_PERM] << 1) | (jArr[((int) (j10 >>> 18)) & UnixStat.DEFAULT_LINK_PERM] << 2) | (jArr[((int) (j10 >>> 27)) & UnixStat.DEFAULT_LINK_PERM] << 3) | (jArr[((int) (j10 >>> 36)) & UnixStat.DEFAULT_LINK_PERM] << 4) | (jArr[((int) (j10 >>> 45)) & UnixStat.DEFAULT_LINK_PERM] << 5);
    }

    public static void z(long[] jArr, int i10, long[] jArr2, int i11, int i12) {
        for (int i13 = 0; i13 < i12; i13++) {
            jArr2[i11 + i13] = y(jArr[i10 + i13]);
        }
    }

    public final long[] I(int i10) {
        long[] jArr = new long[i10];
        long[] jArr2 = this.f35793a;
        System.arraycopy(jArr2, 0, jArr, 0, Math.min(jArr2.length, i10));
        return jArr;
    }

    public o addOne() {
        if (this.f35793a.length == 0) {
            return new o(new long[]{1});
        }
        long[] jArrI = I(Math.max(1, getUsedLength()));
        jArrI[0] = 1 ^ jArrI[0];
        return new o(jArrI);
    }

    public void addShiftedByWords(o oVar, int i10) {
        int usedLength = oVar.getUsedLength();
        if (usedLength == 0) {
            return;
        }
        int i11 = usedLength + i10;
        if (i11 > this.f35793a.length) {
            this.f35793a = I(i11);
        }
        a(this.f35793a, i10, oVar.f35793a, 0, usedLength);
    }

    public Object clone() {
        return new o(org.bouncycastle.util.a.clone(this.f35793a));
    }

    public final void d(o oVar, int i10, int i11) {
        int i12 = (i10 + 63) >>> 6;
        int i13 = i11 >>> 6;
        int i14 = i11 & 63;
        if (i14 == 0) {
            a(this.f35793a, i13, oVar.f35793a, 0, i12);
            return;
        }
        long jF = f(this.f35793a, i13, oVar.f35793a, 0, i12, i14);
        if (jF != 0) {
            long[] jArr = this.f35793a;
            int i15 = i12 + i13;
            jArr[i15] = jF ^ jArr[i15];
        }
    }

    public int degree() {
        int length = this.f35793a.length;
        while (length != 0) {
            length--;
            long j10 = this.f35793a[length];
            if (j10 != 0) {
                return (length << 6) + g(j10);
            }
        }
        return 0;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        int usedLength = getUsedLength();
        if (oVar.getUsedLength() != usedLength) {
            return false;
        }
        for (int i10 = 0; i10 < usedLength; i10++) {
            if (this.f35793a[i10] != oVar.f35793a[i10]) {
                return false;
            }
        }
        return true;
    }

    public int getLength() {
        return this.f35793a.length;
    }

    public int getUsedLength() {
        return getUsedLengthFrom(this.f35793a.length);
    }

    public int getUsedLengthFrom(int i10) {
        long[] jArr = this.f35793a;
        int iMin = Math.min(i10, jArr.length);
        if (iMin < 1) {
            return 0;
        }
        if (jArr[0] != 0) {
            while (true) {
                int i11 = iMin - 1;
                if (jArr[i11] != 0) {
                    return iMin;
                }
                iMin = i11;
            }
        } else {
            while (true) {
                int i12 = iMin - 1;
                if (jArr[i12] != 0) {
                    return iMin;
                }
                if (i12 <= 0) {
                    return 0;
                }
                iMin = i12;
            }
        }
    }

    public void h(long[] jArr, int i10) {
        long[] jArr2 = this.f35793a;
        System.arraycopy(jArr2, 0, jArr, i10, jArr2.length);
    }

    public int hashCode() {
        int usedLength = getUsedLength();
        int i10 = 1;
        for (int i11 = 0; i11 < usedLength; i11++) {
            long j10 = this.f35793a[i11];
            i10 = (((i10 * 31) ^ ((int) j10)) * 31) ^ ((int) (j10 >>> 32));
        }
        return i10;
    }

    public final int i(int i10) {
        int i11 = (i10 + 62) >>> 6;
        while (i11 != 0) {
            i11--;
            long j10 = this.f35793a[i11];
            if (j10 != 0) {
                return (i11 << 6) + g(j10);
            }
        }
        return 0;
    }

    public boolean isOne() {
        long[] jArr = this.f35793a;
        if (jArr[0] != 1) {
            return false;
        }
        for (int i10 = 1; i10 < jArr.length; i10++) {
            if (jArr[i10] != 0) {
                return false;
            }
        }
        return true;
    }

    public boolean isZero() {
        for (long j10 : this.f35793a) {
            if (j10 != 0) {
                return false;
            }
        }
        return true;
    }

    public o modInverse(int i10, int[] iArr) {
        int iDegree = degree();
        if (iDegree == 0) {
            throw new IllegalStateException();
        }
        int i11 = 1;
        if (iDegree == 1) {
            return this;
        }
        o oVar = (o) clone();
        int i12 = (i10 + 63) >>> 6;
        o oVar2 = new o(i12);
        int i13 = 0;
        B(oVar2.f35793a, 0, i10, i10, iArr);
        o oVar3 = new o(i12);
        oVar3.f35793a[0] = 1;
        o oVar4 = new o(i12);
        int[] iArr2 = new int[2];
        iArr2[0] = iDegree;
        iArr2[1] = i10 + 1;
        o[] oVarArr = {oVar, oVar2};
        int[] iArr3 = new int[2];
        iArr3[0] = 1;
        iArr3[1] = 0;
        o[] oVarArr2 = {oVar3, oVar4};
        int i14 = iArr2[1];
        int i15 = i14 - iArr2[0];
        while (true) {
            if (i15 < 0) {
                i15 = -i15;
                iArr2[i11] = i14;
                iArr3[i11] = i13;
                int i16 = 1 - i11;
                int i17 = iArr2[i16];
                i13 = iArr3[i16];
                i11 = i16;
                i14 = i17;
            }
            int i18 = 1 - i11;
            oVarArr[i11].d(oVarArr[i18], iArr2[i18], i15);
            int i19 = oVarArr[i11].i(i14);
            if (i19 == 0) {
                return oVarArr2[i18];
            }
            int i20 = iArr3[i18];
            oVarArr2[i11].d(oVarArr2[i18], i20, i15);
            int i21 = i20 + i15;
            if (i21 > i13) {
                i13 = i21;
            } else if (i21 == i13) {
                i13 = oVarArr2[i11].i(i13);
            }
            i15 += i19 - i14;
            i14 = i19;
        }
    }

    public o modMultiply(o oVar, int i10, int[] iArr) {
        int i11;
        int i12;
        o oVar2;
        o oVar3;
        long[] jArr;
        long[] jArr2;
        int iDegree = degree();
        if (iDegree == 0) {
            return this;
        }
        int iDegree2 = oVar.degree();
        if (iDegree2 == 0) {
            return oVar;
        }
        if (iDegree > iDegree2) {
            i12 = iDegree;
            i11 = iDegree2;
            oVar3 = this;
            oVar2 = oVar;
        } else {
            i11 = iDegree;
            i12 = iDegree2;
            oVar2 = this;
            oVar3 = oVar;
        }
        int i13 = (i11 + 63) >>> 6;
        int i14 = (i12 + 63) >>> 6;
        int i15 = ((i11 + i12) + 62) >>> 6;
        if (i13 == 1) {
            long j10 = oVar2.f35793a[0];
            if (j10 == 1) {
                return oVar3;
            }
            long[] jArr3 = new long[i15];
            A(j10, oVar3.f35793a, i14, jArr3, 0);
            return E(jArr3, 0, i15, i10, iArr);
        }
        int i16 = (i12 + 70) >>> 6;
        int[] iArr2 = new int[16];
        int i17 = i16 << 4;
        long[] jArr4 = new long[i17];
        iArr2[1] = i16;
        System.arraycopy(oVar3.f35793a, 0, jArr4, i16, i14);
        int i18 = 2;
        int i19 = i16;
        while (i18 < 16) {
            int i20 = i19 + i16;
            iArr2[i18] = i20;
            if ((i18 & 1) == 0) {
                int i21 = i16;
                K(jArr4, i20 >>> 1, jArr4, i20, i21, 1);
                i16 = i21;
            } else {
                b(jArr4, i16, jArr4, i20 - i16, jArr4, i20, i16);
                i20 = i20;
            }
            i18++;
            i19 = i20;
        }
        long[] jArr5 = new long[i17];
        long[] jArr6 = jArr4;
        K(jArr6, 0, jArr5, 0, i17, 4);
        long[] jArr7 = oVar2.f35793a;
        int i22 = i15 << 3;
        long[] jArr8 = new long[i22];
        int i23 = 0;
        while (i23 < i13) {
            long j11 = jArr7[i23];
            int i24 = i16;
            int i25 = i23;
            while (true) {
                c(jArr8, i25, jArr6, iArr2[((int) j11) & 15], jArr5, iArr2[((int) (j11 >>> 4)) & 15], i24);
                jArr = jArr8;
                int i26 = i25;
                jArr2 = jArr6;
                i16 = i24;
                j11 >>>= 8;
                if (j11 == 0) {
                    break;
                }
                jArr6 = jArr2;
                i24 = i16;
                jArr8 = jArr;
                i25 = i26 + i15;
            }
            i23++;
            jArr6 = jArr2;
            jArr8 = jArr;
        }
        long[] jArr9 = jArr8;
        while (true) {
            int i27 = i22 - i15;
            if (i27 == 0) {
                return E(jArr9, 0, i15, i10, iArr);
            }
            f(jArr9, i27 - i15, jArr9, i27, i15, 8);
            i22 = i27;
        }
    }

    public o modMultiplyAlt(o oVar, int i10, int[] iArr) {
        int i11;
        int i12;
        o oVar2;
        o oVar3;
        int i13;
        int i14;
        int i15;
        long[] jArr;
        int i16;
        int i17;
        long[] jArr2;
        int iDegree = degree();
        if (iDegree == 0) {
            return this;
        }
        int iDegree2 = oVar.degree();
        if (iDegree2 == 0) {
            return oVar;
        }
        if (iDegree > iDegree2) {
            i12 = iDegree;
            i11 = iDegree2;
            oVar3 = this;
            oVar2 = oVar;
        } else {
            i11 = iDegree;
            i12 = iDegree2;
            oVar2 = this;
            oVar3 = oVar;
        }
        int i18 = (i11 + 63) >>> 6;
        int i19 = (i12 + 63) >>> 6;
        int i20 = ((i11 + i12) + 62) >>> 6;
        int i21 = 0;
        int i22 = 1;
        if (i18 == 1) {
            long j10 = oVar2.f35793a[0];
            if (j10 == 1) {
                return oVar3;
            }
            long[] jArr3 = new long[i20];
            A(j10, oVar3.f35793a, i19, jArr3, 0);
            return E(jArr3, 0, i20, i10, iArr);
        }
        int i23 = (i12 + 78) >>> 6;
        int i24 = i23 * 8;
        int[] iArr2 = new int[16];
        iArr2[0] = i18;
        int i25 = i18 + i24;
        iArr2[1] = i25;
        int i26 = 2;
        while (true) {
            i25 += i20;
            if (i26 >= 16) {
                break;
            }
            iArr2[i26] = i25;
            i26++;
        }
        int i27 = i18;
        long[] jArr4 = new long[i25 + 1];
        n(oVar2.f35793a, 0, jArr4, 0, i27, 4);
        System.arraycopy(oVar3.f35793a, 0, jArr4, i27, i19);
        int i28 = i27;
        int i29 = 1;
        while (i29 < 8) {
            int i30 = i28 + i23;
            int i31 = i27;
            K(jArr4, i31, jArr4, i30, i23, i29);
            i27 = i31;
            i29++;
            i28 = i30;
        }
        int i32 = 15;
        int i33 = 0;
        while (true) {
            int i34 = i21;
            while (true) {
                i13 = i32;
                int i35 = i27;
                int i36 = i21;
                long j11 = jArr4[i34] >>> i33;
                while (true) {
                    int i37 = ((int) j11) & i13;
                    if (i37 != 0) {
                        a(jArr4, iArr2[i37] + i34, jArr4, i35, i23);
                    }
                    int i38 = i36 + 1;
                    if (i38 == 8) {
                        break;
                    }
                    i35 += i23;
                    j11 >>>= 4;
                    i22 = i22;
                    i20 = i20;
                    jArr4 = jArr4;
                    i36 = i38;
                }
                i34++;
                if (i34 >= i27) {
                    break;
                }
                i22 = i22;
                i20 = i20;
                jArr4 = jArr4;
                i32 = i13;
                i21 = 0;
            }
            i33 += 32;
            if (i33 < 64) {
                long[] jArr5 = jArr4;
                i14 = i20;
                i15 = i22;
                jArr = jArr5;
                i32 = i13;
            } else {
                if (i33 >= 64) {
                    break;
                }
                long[] jArr6 = jArr4;
                i14 = i20;
                i15 = i22;
                jArr = jArr6;
                i33 = 60;
                i32 = 0;
            }
            J(jArr, i27, i24, 8);
            long[] jArr7 = jArr;
            i22 = i15;
            i20 = i14;
            jArr4 = jArr7;
            i21 = 0;
        }
        int i39 = 16;
        while (true) {
            int i40 = i39 - 1;
            if (i40 <= i22) {
                return E(jArr4, iArr2[i22], i20, i10, iArr);
            }
            if ((((long) i40) & 1) == 0) {
                int i41 = i20;
                i17 = i22;
                jArr2 = jArr4;
                f(jArr2, iArr2[i40 >>> 1], jArr4, iArr2[i40], i41, 16);
                i16 = i41;
            } else {
                long[] jArr8 = jArr4;
                i16 = i20;
                i17 = i22;
                jArr2 = jArr8;
                j(jArr2, iArr2[i40], iArr2[i39 - 2], iArr2[i17], i16);
            }
            long[] jArr9 = jArr2;
            i22 = i17;
            i20 = i16;
            jArr4 = jArr9;
            i39 = i40;
        }
    }

    public o modMultiplyLD(o oVar, int i10, int[] iArr) {
        int i11;
        int i12;
        o oVar2;
        o oVar3;
        long[] jArr;
        int iDegree = degree();
        if (iDegree == 0) {
            return this;
        }
        int iDegree2 = oVar.degree();
        if (iDegree2 == 0) {
            return oVar;
        }
        if (iDegree > iDegree2) {
            i12 = iDegree;
            i11 = iDegree2;
            oVar3 = this;
            oVar2 = oVar;
        } else {
            i11 = iDegree;
            i12 = iDegree2;
            oVar2 = this;
            oVar3 = oVar;
        }
        int i13 = (i11 + 63) >>> 6;
        int i14 = (i12 + 63) >>> 6;
        int i15 = ((i11 + i12) + 62) >>> 6;
        int i16 = 1;
        if (i13 == 1) {
            long j10 = oVar2.f35793a[0];
            if (j10 == 1) {
                return oVar3;
            }
            long[] jArr2 = new long[i15];
            A(j10, oVar3.f35793a, i14, jArr2, 0);
            return E(jArr2, 0, i15, i10, iArr);
        }
        int i17 = (i12 + 70) >>> 6;
        int[] iArr2 = new int[16];
        int i18 = i17 << 4;
        long[] jArr3 = new long[i18];
        iArr2[1] = i17;
        System.arraycopy(oVar3.f35793a, 0, jArr3, i17, i14);
        int i19 = 2;
        int i20 = i17;
        while (i19 < 16) {
            int i21 = i20 + i17;
            iArr2[i19] = i21;
            if ((i19 & 1) == 0) {
                int i22 = i17;
                jArr = jArr3;
                K(jArr, i21 >>> 1, jArr3, i21, i22, 1);
                i17 = i22;
            } else {
                int i23 = i17;
                jArr = jArr3;
                b(jArr, i17, jArr3, i21 - i23, jArr, i21, i23);
                i21 = i21;
            }
            i19++;
            jArr3 = jArr;
            i20 = i21;
        }
        long[] jArr4 = new long[i18];
        K(jArr3, 0, jArr4, 0, i18, 4);
        long[] jArr5 = oVar2.f35793a;
        long[] jArr6 = new long[i15];
        int i24 = 56;
        while (i24 >= 0) {
            int i25 = i16;
            while (i25 < i13) {
                int[] iArr3 = iArr2;
                int i26 = (int) (jArr5[i25] >>> i24);
                int i27 = i17;
                c(jArr6, i25 - 1, jArr3, iArr3[i26 & 15], jArr4, iArr3[(i26 >>> 4) & 15], i27);
                i25 += 2;
                i17 = i27;
                iArr2 = iArr3;
                jArr6 = jArr6;
            }
            long[] jArr7 = jArr6;
            J(jArr7, 0, i15, 8);
            i24 -= 8;
            jArr6 = jArr7;
            i16 = 1;
        }
        int[] iArr4 = iArr2;
        long[] jArr8 = jArr6;
        int i28 = i17;
        long[] jArr9 = jArr3;
        for (int i29 = 56; i29 >= 0; i29 -= 8) {
            for (int i30 = 0; i30 < i13; i30 += 2) {
                int i31 = (int) (jArr5[i30] >>> i29);
                long[] jArr10 = jArr9;
                c(jArr8, i30, jArr10, iArr4[i31 & 15], jArr4, iArr4[(i31 >>> 4) & 15], i28);
                jArr9 = jArr10;
            }
            if (i29 > 0) {
                J(jArr8, 0, i15, 8);
            }
        }
        return E(jArr8, 0, i15, i10, iArr);
    }

    public o modReduce(int i10, int[] iArr) {
        long[] jArrClone = org.bouncycastle.util.a.clone(this.f35793a);
        return new o(jArrClone, 0, D(jArrClone, 0, jArrClone.length, i10, iArr));
    }

    public o modSquare(int i10, int[] iArr) {
        int usedLength = getUsedLength();
        if (usedLength == 0) {
            return this;
        }
        int i11 = usedLength << 1;
        long[] jArr = new long[i11];
        int i12 = 0;
        while (i12 < i11) {
            long j10 = this.f35793a[i12 >>> 1];
            int i13 = i12 + 1;
            jArr[i12] = o((int) j10);
            i12 += 2;
            jArr[i13] = o((int) (j10 >>> 32));
        }
        return new o(jArr, 0, D(jArr, 0, i11, i10, iArr));
    }

    public o modSquareN(int i10, int i11, int[] iArr) {
        int usedLength = getUsedLength();
        if (usedLength == 0) {
            return this;
        }
        int i12 = ((i11 + 63) >>> 6) << 1;
        long[] jArr = new long[i12];
        System.arraycopy(this.f35793a, 0, jArr, 0, usedLength);
        while (true) {
            i10--;
            if (i10 < 0) {
                return new o(jArr, 0, usedLength);
            }
            L(jArr, usedLength, i11, iArr);
            usedLength = D(jArr, 0, i12, i11, iArr);
        }
    }

    public o multiply(o oVar, int i10, int[] iArr) {
        int i11;
        int i12;
        o oVar2;
        o oVar3;
        int i13;
        int i14;
        int iDegree = degree();
        if (iDegree == 0) {
            return this;
        }
        int iDegree2 = oVar.degree();
        if (iDegree2 == 0) {
            return oVar;
        }
        if (iDegree > iDegree2) {
            i12 = iDegree;
            i11 = iDegree2;
            oVar3 = this;
            oVar2 = oVar;
        } else {
            i11 = iDegree;
            i12 = iDegree2;
            oVar2 = this;
            oVar3 = oVar;
        }
        int i15 = (i11 + 63) >>> 6;
        int i16 = (i12 + 63) >>> 6;
        int i17 = ((i11 + i12) + 62) >>> 6;
        if (i15 == 1) {
            long j10 = oVar2.f35793a[0];
            if (j10 == 1) {
                return oVar3;
            }
            long[] jArr = new long[i17];
            A(j10, oVar3.f35793a, i16, jArr, 0);
            return new o(jArr, 0, i17);
        }
        int i18 = (i12 + 70) >>> 6;
        int[] iArr2 = new int[16];
        int i19 = i18 << 4;
        long[] jArr2 = new long[i19];
        iArr2[1] = i18;
        System.arraycopy(oVar3.f35793a, 0, jArr2, i18, i16);
        int i20 = 2;
        int i21 = i18;
        while (i20 < 16) {
            int i22 = i21 + i18;
            iArr2[i20] = i22;
            if ((i20 & 1) == 0) {
                int i23 = i18;
                K(jArr2, i22 >>> 1, jArr2, i22, i23, 1);
                i14 = i23;
            } else {
                int i24 = i18;
                i14 = i24;
                b(jArr2, i24, jArr2, i22 - i24, jArr2, i22, i14);
                i22 = i22;
            }
            i20++;
            i21 = i22;
            i18 = i14;
        }
        int i25 = i18;
        long[] jArr3 = new long[i19];
        K(jArr2, 0, jArr3, 0, i19, 4);
        long[] jArr4 = oVar2.f35793a;
        int i26 = i17 << 3;
        long[] jArr5 = new long[i26];
        int i27 = 0;
        while (i27 < i15) {
            long j11 = jArr4[i27];
            int i28 = i27;
            while (true) {
                long[] jArr6 = jArr3;
                long[] jArr7 = jArr2;
                c(jArr5, i28, jArr7, iArr2[((int) j11) & 15], jArr6, iArr2[((int) (j11 >>> 4)) & 15], i25);
                int i29 = i28;
                jArr2 = jArr7;
                jArr3 = jArr6;
                i13 = i25;
                j11 >>>= 8;
                if (j11 == 0) {
                    break;
                }
                i25 = i13;
                i28 = i29 + i17;
            }
            i27++;
            i25 = i13;
        }
        while (true) {
            int i30 = i26 - i17;
            if (i30 == 0) {
                return new o(jArr5, 0, i17);
            }
            f(jArr5, i30 - i17, jArr5, i30, i17, 8);
            i26 = i30;
        }
    }

    public void reduce(int i10, int[] iArr) {
        long[] jArr = this.f35793a;
        int iD = D(jArr, 0, jArr.length, i10, iArr);
        if (iD < jArr.length) {
            long[] jArr2 = new long[iD];
            this.f35793a = jArr2;
            System.arraycopy(jArr, 0, jArr2, 0, iD);
        }
    }

    public o square(int i10, int[] iArr) {
        int usedLength = getUsedLength();
        if (usedLength == 0) {
            return this;
        }
        int i11 = usedLength << 1;
        long[] jArr = new long[i11];
        int i12 = 0;
        while (i12 < i11) {
            long j10 = this.f35793a[i12 >>> 1];
            int i13 = i12 + 1;
            jArr[i12] = o((int) j10);
            i12 += 2;
            jArr[i13] = o((int) (j10 >>> 32));
        }
        return new o(jArr, 0, i11);
    }

    public boolean testBitZero() {
        long[] jArr = this.f35793a;
        return jArr.length > 0 && (1 & jArr[0]) != 0;
    }

    public BigInteger toBigInteger() {
        int usedLength = getUsedLength();
        if (usedLength == 0) {
            return d.ZERO;
        }
        int i10 = usedLength - 1;
        long j10 = this.f35793a[i10];
        byte[] bArr = new byte[8];
        int i11 = 0;
        boolean z10 = false;
        for (int i12 = 7; i12 >= 0; i12--) {
            byte b10 = (byte) (j10 >>> (i12 * 8));
            if (z10 || b10 != 0) {
                bArr[i11] = b10;
                i11++;
                z10 = true;
            }
        }
        byte[] bArr2 = new byte[(i10 * 8) + i11];
        for (int i13 = 0; i13 < i11; i13++) {
            bArr2[i13] = bArr[i13];
        }
        for (int i14 = usedLength - 2; i14 >= 0; i14--) {
            long j11 = this.f35793a[i14];
            int i15 = 7;
            while (i15 >= 0) {
                bArr2[i11] = (byte) (j11 >>> (i15 * 8));
                i15--;
                i11++;
            }
        }
        return new BigInteger(1, bArr2);
    }

    public String toString() {
        int usedLength = getUsedLength();
        if (usedLength == 0) {
            return AppEventsConstants.EVENT_PARAM_VALUE_NO;
        }
        int i10 = usedLength - 1;
        StringBuffer stringBuffer = new StringBuffer(Long.toBinaryString(this.f35793a[i10]));
        while (true) {
            i10--;
            if (i10 < 0) {
                return stringBuffer.toString();
            }
            String binaryString = Long.toBinaryString(this.f35793a[i10]);
            int length = binaryString.length();
            if (length < 64) {
                stringBuffer.append("0000000000000000000000000000000000000000000000000000000000000000".substring(length));
            }
            stringBuffer.append(binaryString);
        }
    }

    public o(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0) {
            throw new IllegalArgumentException("invalid F2m field value");
        }
        int i10 = 1;
        if (bigInteger.signum() == 0) {
            this.f35793a = new long[]{0};
            return;
        }
        byte[] byteArray = bigInteger.toByteArray();
        int length = byteArray.length;
        if (byteArray[0] == 0) {
            length--;
        } else {
            i10 = 0;
        }
        int i11 = (length + 7) / 8;
        this.f35793a = new long[i11];
        int i12 = i11 - 1;
        int i13 = (length % 8) + i10;
        if (i10 < i13) {
            long j10 = 0;
            while (i10 < i13) {
                j10 = (j10 << 8) | ((long) (byteArray[i10] & 255));
                i10++;
            }
            this.f35793a[i12] = j10;
            i12 = i11 - 2;
        }
        while (i12 >= 0) {
            int i14 = 0;
            long j11 = 0;
            while (i14 < 8) {
                j11 = (j11 << 8) | ((long) (byteArray[i10] & 255));
                i14++;
                i10++;
            }
            this.f35793a[i12] = j11;
            i12--;
        }
    }

    public o(long[] jArr) {
        this.f35793a = jArr;
    }

    public o(long[] jArr, int i10, int i11) {
        if (i10 == 0 && i11 == jArr.length) {
            this.f35793a = jArr;
            return;
        }
        long[] jArr2 = new long[i11];
        this.f35793a = jArr2;
        System.arraycopy(jArr, i10, jArr2, 0, i11);
    }
}
