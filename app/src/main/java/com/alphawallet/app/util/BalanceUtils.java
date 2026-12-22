package com.alphawallet.app.util;

import androidx.camera.video.b;
import com.facebook.appevents.AppEventsConstants;
import he.e;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;
import o5.a;
import org.web3j.utils.Convert;

/* JADX INFO: loaded from: classes3.dex */
public class BalanceUtils {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public static final String CURRENCY_PATTERN = "###,###,###,###,##0.00";
    public static final String MACRO_PATTERN = "###,###,###,###,##0";
    private static final double ONE_BILLION = 1.0E9d;
    private static final BigDecimal displayThresholdMillis;
    private static final BigDecimal oneGwei;
    private static final int showDecimalPlaces = 5;
    private static final int slidingDecimalPlaces = 2;
    private static final String weiInEth = "1000000000000000000";

    static {
        BigDecimal bigDecimal = BigDecimal.ONE;
        BigDecimal bigDecimalValueOf = BigDecimal.valueOf(1000000L);
        RoundingMode roundingMode = RoundingMode.DOWN;
        displayThresholdMillis = bigDecimal.divide(bigDecimalValueOf, 18, roundingMode);
        oneGwei = bigDecimal.divide(Convert.Unit.GWEI.getWeiFactor(), 18, roundingMode);
    }

    public static String EthToWei(String str) {
        return new BigDecimal(str).multiply(new BigDecimal(weiInEth)).toBigInteger().toString();
    }

    public static String UnitToEMultiplier(String str, BigDecimal bigDecimal) {
        return new BigDecimal(str).multiply(bigDecimal).toBigInteger().toString();
    }

    public static BigInteger baseToSubunit(String str, int i10) {
        BigDecimal bigDecimalMultiply = new BigDecimal(str).multiply(BigDecimal.valueOf(10L).pow(i10));
        try {
            return bigDecimalMultiply.toBigIntegerExact();
        } catch (ArithmeticException unused) {
            return bigDecimalMultiply.toBigInteger();
        }
    }

    private static String convertToLocale(String str) {
        return str;
    }

    public static String ethToUsd(String str, String str2) {
        return new BigDecimal(str2).multiply(new BigDecimal(str)).setScale(2, RoundingMode.DOWN).toString();
    }

    public static String genCurrencyString(double d10, String str) {
        String str2;
        String str3 = CURRENCY_PATTERN;
        if (d10 > ONE_BILLION) {
            str3 = CURRENCY_PATTERN + AppEventsConstants.EVENT_PARAM_VALUE_NO;
            d10 /= ONE_BILLION;
            str2 = "B";
        } else {
            str2 = "";
        }
        DecimalFormat format = getFormat(str3);
        format.setRoundingMode(RoundingMode.CEILING);
        if (d10 >= b.AUDIO_AMPLITUDE_NONE) {
            return str + format.format(d10) + str2;
        }
        return "-" + str + format.format(Math.abs(d10));
    }

    private static String getDigitalPattern(int i10) {
        return getDigitalPattern(i10, 0);
    }

    private static DecimalFormat getFormat(String str) {
        DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols(Locale.ENGLISH);
        decimalFormatSymbols.setDecimalSeparator(e.EXTENSION_SEPARATOR);
        decimalFormatSymbols.setGroupingSeparator(kotlinx.serialization.json.internal.b.COMMA);
        return new DecimalFormat(str, decimalFormatSymbols);
    }

    public static String getRawFormat(String str, long j10) {
        return new BigDecimal(str).movePointRight((int) j10).toString();
    }

    public static String getScaledValue(BigDecimal bigDecimal, long j10, int i10) {
        try {
            return scaledValue(bigDecimal, getDigitalPattern(i10), j10, i10);
        } catch (NumberFormatException unused) {
            return "~";
        }
    }

    public static String getScaledValueFixed(BigDecimal bigDecimal, long j10, int i10) {
        return scaledValue(bigDecimal, getDigitalPattern(i10, i10), j10, i10);
    }

    public static String getScaledValueMinimal(BigInteger bigInteger, long j10) {
        return getScaledValueMinimal(new BigDecimal(bigInteger), j10, 5);
    }

    public static String getScaledValueScientific(BigDecimal bigDecimal, long j10) {
        return getScaledValueScientific(bigDecimal, j10, 5);
    }

    public static String getScaledValueWithLimit(BigDecimal bigDecimal, long j10) {
        return scaledValue(bigDecimal, getDigitalPattern(9, 2), j10, 0);
    }

    public static String getShortFormat(String str, long j10) {
        return str.equals(AppEventsConstants.EVENT_PARAM_VALUE_NO) ? AppEventsConstants.EVENT_PARAM_VALUE_NO : new BigDecimal(str).movePointLeft((int) j10).toString();
    }

    public static String getSlidingBaseValue(BigDecimal bigDecimal, int i10, int i11) {
        BigDecimal bigDecimalValueOf = BigDecimal.valueOf(Math.pow(10.0d, i10));
        RoundingMode roundingMode = RoundingMode.DOWN;
        BigDecimal bigDecimalDivide = bigDecimal.divide(bigDecimalValueOf, 18, roundingMode);
        if (bigDecimal.equals(BigDecimal.ZERO)) {
            return AppEventsConstants.EVENT_PARAM_VALUE_NO;
        }
        if (requiresSmallValueSuffix(bigDecimalDivide)) {
            return smallSuffixValue(bigDecimalDivide);
        }
        BigDecimal bigDecimal2 = displayThresholdMillis;
        if (bigDecimalDivide.compareTo(bigDecimal2) < 0) {
            return bigDecimalDivide.divide(bigDecimal2, 2, roundingMode) + " m";
        }
        if (requiresSuffix(bigDecimalDivide, i11)) {
            return getSuffixedValue(bigDecimalDivide, i11);
        }
        DecimalFormat format = getFormat(getDigitalPattern(i11));
        format.setRoundingMode(roundingMode);
        return convertToLocale(format.format(bigDecimalDivide));
    }

    private static String getSuffixedValue(BigDecimal bigDecimal, int i10) {
        String str;
        int i11 = 0;
        DecimalFormat format = getFormat(getDigitalPattern(0));
        format.setRoundingMode(RoundingMode.DOWN);
        if (bigDecimal.compareTo(BigDecimal.valueOf(Math.pow(10.0d, i10 + 12))) > 0) {
            i11 = 12;
            str = a.GPS_DIRECTION_TRUE;
        } else if (bigDecimal.compareTo(BigDecimal.valueOf(Math.pow(10.0d, i10 + 9))) > 0) {
            i11 = 9;
            str = "G";
        } else if (bigDecimal.compareTo(BigDecimal.valueOf(Math.pow(10.0d, i10 + 6))) > 0) {
            str = "M";
            i11 = 6;
        } else {
            str = "";
        }
        return convertToLocale(format.format(bigDecimal.divideToIntegralValue(BigDecimal.valueOf(Math.pow(10.0d, i11))))) + str;
    }

    public static BigInteger gweiToWei(BigDecimal bigDecimal) {
        return Convert.toWei(bigDecimal, Convert.Unit.GWEI).toBigInteger();
    }

    public static boolean isDecimalValue(String str) {
        for (char c10 : str.toCharArray()) {
            if (!Character.isDigit(c10) && c10 != '.') {
                return false;
            }
        }
        return true;
    }

    public static boolean requiresSmallGweiValueSuffix(BigDecimal bigDecimal) {
        return bigDecimal.compareTo(oneGwei) < 0;
    }

    public static boolean requiresSmallValueSuffix(BigDecimal bigDecimal) {
        return bigDecimal.compareTo(displayThresholdMillis) < 0;
    }

    private static boolean requiresSuffix(BigDecimal bigDecimal, int i10) {
        return bigDecimal.compareTo(BigDecimal.ONE.divide(BigDecimal.valueOf(Math.pow(10.0d, (double) i10)), 18, RoundingMode.DOWN)) < 0 || bigDecimal.compareTo(BigDecimal.valueOf(Math.pow(10.0d, (double) (i10 + 6)))) > 0;
    }

    private static String scaledValue(BigDecimal bigDecimal, String str, long j10, int i10) {
        DecimalFormat format = getFormat(str);
        BigDecimal bigDecimalValueOf = BigDecimal.valueOf(Math.pow(10.0d, j10));
        RoundingMode roundingMode = RoundingMode.DOWN;
        BigDecimal bigDecimalDivide = bigDecimal.divide(bigDecimalValueOf, 18, roundingMode);
        if (i10 > 0 && bigDecimalDivide.compareTo(BigDecimal.ONE.multiply(BigDecimal.valueOf(Math.pow(10.0d, i10)))) > 0) {
            format = getFormat(MACRO_PATTERN);
        }
        format.setRoundingMode(roundingMode);
        return convertToLocale(format.format(bigDecimalDivide));
    }

    private static String smallSuffixValue(BigDecimal bigDecimal) {
        BigDecimal bigDecimal2 = BigDecimal.ONE;
        BigDecimal bigDecimalValueOf = BigDecimal.valueOf(1000000000L);
        RoundingMode roundingMode = RoundingMode.DOWN;
        BigDecimal bigDecimalDivide = bigDecimal2.divide(bigDecimalValueOf, 18, roundingMode);
        BigDecimal bigDecimalDivide2 = bigDecimal2.divide(BigDecimal.valueOf(1000000000000L), 18, roundingMode);
        BigDecimal wei = Convert.toWei(bigDecimal, Convert.Unit.ETHER);
        DecimalFormat format = getFormat("###,###.##");
        format.setRoundingMode(roundingMode);
        if (bigDecimal.compareTo(bigDecimalDivide2) < 0) {
            return wei.longValue() + " wei";
        }
        if (bigDecimal.compareTo(bigDecimalDivide) < 0) {
            return format.format(wei.divide(BigDecimal.valueOf(1000L), 2, roundingMode)) + "K wei";
        }
        return format.format(wei.divide(BigDecimal.valueOf(1000000L), 2, roundingMode)) + "M wei";
    }

    public static BigDecimal subunitToBase(BigInteger bigInteger, int i10) {
        return new BigDecimal(bigInteger).divide(BigDecimal.valueOf(10L).pow(i10));
    }

    public static BigDecimal weiToEth(BigDecimal bigDecimal) {
        return Convert.fromWei(bigDecimal, Convert.Unit.ETHER);
    }

    public static String weiToGwei(BigInteger bigInteger) {
        return Convert.fromWei(new BigDecimal(bigInteger), Convert.Unit.GWEI).toPlainString();
    }

    public static BigDecimal weiToGweiBI(BigInteger bigInteger) {
        return Convert.fromWei(new BigDecimal(bigInteger), Convert.Unit.GWEI);
    }

    public static String weiToGweiInt(BigDecimal bigDecimal) {
        return getScaledValue(Convert.fromWei(bigDecimal, Convert.Unit.GWEI), 0L, 0);
    }

    private static String getDigitalPattern(int i10, int i11) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(MACRO_PATTERN);
        if (i10 > 0) {
            sb2.append(v8.a.JWT_DELIMITER);
            for (int i12 = 0; i12 < i11; i12++) {
                sb2.append(AppEventsConstants.EVENT_PARAM_VALUE_NO);
            }
            for (int i13 = 0; i13 < i10 - i11; i13++) {
                sb2.append("#");
            }
        }
        return sb2.toString();
    }

    public static String getScaledValueMinimal(BigDecimal bigDecimal, long j10, int i10) {
        return scaledValue(bigDecimal, getDigitalPattern(i10, 0), j10, 0);
    }

    public static String getScaledValueScientific(BigDecimal bigDecimal, long j10, int i10) {
        BigDecimal bigDecimalValueOf = BigDecimal.valueOf(Math.pow(10.0d, j10));
        RoundingMode roundingMode = RoundingMode.DOWN;
        BigDecimal bigDecimalDivide = bigDecimal.divide(bigDecimalValueOf, 18, roundingMode);
        BigDecimal bigDecimalDivide2 = BigDecimal.ONE.divide(BigDecimal.valueOf(Math.pow(10.0d, i10)), 18, roundingMode);
        if (bigDecimal.equals(BigDecimal.ZERO)) {
            return AppEventsConstants.EVENT_PARAM_VALUE_NO;
        }
        if (bigDecimalDivide.compareTo(bigDecimalDivide2) < 0) {
            return "0.000~";
        }
        if (requiresSuffix(bigDecimalDivide, i10)) {
            return getSuffixedValue(bigDecimalDivide, i10);
        }
        DecimalFormat format = getFormat(getDigitalPattern(i10));
        format.setRoundingMode(roundingMode);
        return convertToLocale(format.format(bigDecimalDivide));
    }

    public static String weiToGwei(BigDecimal bigDecimal, int i10) {
        return scaledValue(Convert.fromWei(bigDecimal, Convert.Unit.GWEI), getDigitalPattern(i10), 0L, 0);
    }

    public static String getScaledValue(String str, long j10) {
        return getScaledValue(str, j10, 4);
    }

    public static String getScaledValue(String str, long j10, int i10) {
        if (j10 <= 1 || str == null || str.length() <= 0 || !Character.isDigit(str.charAt(0))) {
            return str != null ? str : AppEventsConstants.EVENT_PARAM_VALUE_NO;
        }
        return getScaledValue(new BigDecimal(str), j10, i10);
    }
}
