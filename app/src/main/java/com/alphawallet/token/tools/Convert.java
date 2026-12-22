package com.alphawallet.token.tools;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.text.DecimalFormat;

/* JADX INFO: loaded from: classes3.dex */
public final class Convert {

    public enum Unit {
        WEI("wei", 0),
        KWEI("kwei", 3),
        MWEI("mwei", 6),
        GWEI("gwei", 9),
        SZABO("szabo", 12),
        FINNEY("finney", 15),
        ETHER("ether", 18),
        KETHER("kether", 21),
        METHER("mether", 24),
        GETHER("gether", 27);

        private final int factor;
        private final String name;
        private final BigDecimal weiFactor;

        Unit(String str, int i10) {
            this.name = str;
            this.weiFactor = BigDecimal.TEN.pow(i10);
            this.factor = i10;
        }

        public static Unit fromString(String str) {
            if (str != null) {
                for (Unit unit : values()) {
                    if (str.equalsIgnoreCase(unit.name)) {
                        return unit;
                    }
                }
            }
            return valueOf(str);
        }

        public int getFactor() {
            return this.factor;
        }

        public BigDecimal getWeiFactor() {
            return this.weiFactor;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.name;
        }
    }

    private Convert() {
    }

    public static BigDecimal fromWei(String str, Unit unit) {
        return fromWei(new BigDecimal(str), unit);
    }

    public static String getConvertedValue(BigDecimal bigDecimal, int i10) {
        BigDecimal bigDecimalDivide = bigDecimal.divide(new BigDecimal(Math.pow(10.0d, i10)));
        DecimalFormat decimalFormat = new DecimalFormat("0.#####");
        decimalFormat.setRoundingMode(RoundingMode.HALF_DOWN);
        return decimalFormat.format(bigDecimalDivide);
    }

    public static String getEthString(double d10) {
        DecimalFormat decimalFormat = new DecimalFormat("0.#####");
        decimalFormat.setRoundingMode(RoundingMode.CEILING);
        return decimalFormat.format(d10);
    }

    public static String getEthStringSzabo(BigInteger bigInteger) {
        BigDecimal bigDecimalFromWei = fromWei(toWei(new BigDecimal(bigInteger), Unit.SZABO), Unit.ETHER);
        DecimalFormat decimalFormat = new DecimalFormat("0.#####");
        decimalFormat.setRoundingMode(RoundingMode.CEILING);
        return decimalFormat.format(bigDecimalFromWei);
    }

    public static BigDecimal toWei(String str, Unit unit) {
        return toWei(new BigDecimal(str), unit);
    }

    public static BigDecimal fromWei(BigDecimal bigDecimal, Unit unit) {
        return bigDecimal.divide(unit.getWeiFactor());
    }

    public static BigDecimal toWei(BigDecimal bigDecimal, Unit unit) {
        return bigDecimal.multiply(unit.getWeiFactor());
    }

    public static String getEthString(double d10, int i10) {
        DecimalFormat decimalFormat = new DecimalFormat("0.#####");
        decimalFormat.setRoundingMode(RoundingMode.CEILING);
        decimalFormat.setMaximumFractionDigits(i10);
        return decimalFormat.format(d10);
    }
}
