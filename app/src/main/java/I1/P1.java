package I1;

import java.math.BigInteger;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public abstract class P1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final BigInteger f۳۵۶۷a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final BigInteger f۳۵۶۸b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final BigInteger f۳۵۶۹c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final SecureRandom f۳۵۷۰d;

    static {
        BigInteger bigIntegerValueOf = BigInteger.valueOf(2L);
        p۰۴۵m2.j.e(bigIntegerValueOf, "valueOf(...)");
        f۳۵۶۷a = bigIntegerValueOf;
        BigInteger bigIntegerSubtract = bigIntegerValueOf.pow(255).subtract(BigInteger.valueOf(19L));
        p۰۴۵m2.j.e(bigIntegerSubtract, "subtract(...)");
        f۳۵۶۸b = bigIntegerSubtract;
        BigInteger bigIntegerValueOf2 = BigInteger.valueOf(121665L);
        p۰۴۵m2.j.e(bigIntegerValueOf2, "valueOf(...)");
        f۳۵۶۹c = bigIntegerValueOf2;
        f۳۵۷۰d = new SecureRandom();
    }

    public static byte[] a(String str) {
        p۰۴۵m2.j.f(str, "text");
        String strF0 = p۰۷۱u2.g.f0(p۰۷۱u2.g.d0(str).toString(), '=');
        ArrayList arrayList = new ArrayList(((strF0.length() * 3) / 4) + 3);
        int length = strF0.length();
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < length; i5++) {
            int iE = p۰۷۱u2.g.E("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/", strF0.charAt(i5), 0, false, 6);
            if (iE < 0) {
                throw new IllegalArgumentException("Invalid base64 character".toString());
            }
            i3 = (i3 << 6) | iE;
            int i6 = i4 + 6;
            if (i6 >= 8) {
                i4 -= 2;
                arrayList.add(Byte.valueOf((byte) (i3 >> i4)));
            } else {
                i4 = i6;
            }
        }
        int size = arrayList.size();
        byte[] bArr = new byte[size];
        for (int i7 = 0; i7 < size; i7++) {
            Object obj = arrayList.get(i7);
            p۰۴۵m2.j.e(obj, "get(...)");
            bArr[i7] = ((Number) obj).byteValue();
        }
        return bArr;
    }

    public static String b(byte[] bArr) {
        StringBuilder sb = new StringBuilder(((bArr.length + 2) / 3) * 4);
        for (int i3 = 0; i3 < bArr.length; i3 += 3) {
            byte b3 = bArr[i3];
            int i4 = b3 & 255;
            int i5 = i3 + 1;
            int i6 = i5 < bArr.length ? bArr[i5] & 255 : 0;
            int i7 = i3 + 2;
            int i8 = i7 < bArr.length ? bArr[i7] & 255 : 0;
            sb.append("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/".charAt(i4 >> 2));
            sb.append("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/".charAt(((b3 & 3) << 4) | (i6 >> 4)));
            char cCharAt = '=';
            sb.append(i5 < bArr.length ? "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/".charAt(((i6 & 15) << 2) | (i8 >> 6)) : '=');
            if (i7 < bArr.length) {
                cCharAt = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/".charAt(i8 & 63);
            }
            sb.append(cCharAt);
        }
        String string = sb.toString();
        p۰۴۵m2.j.e(string, "toString(...)");
        return string;
    }

    public static Y1.g c() {
        BigInteger bigInteger;
        byte[] bArr = new byte[32];
        f۳۵۷۰d.nextBytes(bArr);
        bArr[0] = (byte) (bArr[0] & 248);
        byte b3 = (byte) (bArr[31] & 127);
        bArr[31] = b3;
        bArr[31] = (byte) (b3 | 64);
        byte[] bArr2 = new byte[32];
        bArr2[0] = 9;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, 32);
        p۰۴۵m2.j.e(bArrCopyOf, "copyOf(...)");
        bArrCopyOf[0] = (byte) (bArrCopyOf[0] & 248);
        byte b4 = (byte) (bArrCopyOf[31] & 127);
        bArrCopyOf[31] = b4;
        bArrCopyOf[31] = (byte) (b4 | 64);
        byte[] bArr3 = new byte[bArrCopyOf.length];
        int length = bArrCopyOf.length;
        for (int i3 = 0; i3 < length; i3++) {
            bArr3[i3] = bArrCopyOf[(bArrCopyOf.length - 1) - i3];
        }
        BigInteger bigInteger2 = new BigInteger(1, bArr3);
        byte[] bArrCopyOf2 = Arrays.copyOf(bArr2, 32);
        p۰۴۵m2.j.e(bArrCopyOf2, "copyOf(...)");
        bArrCopyOf2[31] = (byte) (bArrCopyOf2[31] & 127);
        byte[] bArr4 = new byte[bArrCopyOf2.length];
        int length2 = bArrCopyOf2.length;
        for (int i4 = 0; i4 < length2; i4++) {
            bArr4[i4] = bArrCopyOf2[(bArrCopyOf2.length - 1) - i4];
        }
        BigInteger bigInteger3 = new BigInteger(1, bArr4);
        BigInteger bigIntegerMod = BigInteger.ONE;
        boolean z3 = false;
        BigInteger bigIntegerMod2 = bigInteger3;
        int i5 = 254;
        BigInteger bigIntegerMod3 = BigInteger.ZERO;
        BigInteger bigInteger4 = bigIntegerMod;
        while (true) {
            bigInteger = f۳۵۶۸b;
            if (-1 >= i5) {
                break;
            }
            boolean zTestBit = bigInteger2.testBit(i5);
            if (z3 ^ zTestBit) {
                BigInteger bigInteger5 = bigIntegerMod2;
                bigIntegerMod2 = bigIntegerMod;
                bigIntegerMod = bigInteger5;
            } else {
                BigInteger bigInteger6 = bigIntegerMod3;
                bigIntegerMod3 = bigInteger4;
                bigInteger4 = bigInteger6;
            }
            BigInteger bigIntegerMod4 = bigIntegerMod.add(bigInteger4).mod(bigInteger);
            BigInteger bigIntegerMod5 = bigIntegerMod4.multiply(bigIntegerMod4).mod(bigInteger);
            BigInteger bigIntegerMod6 = bigIntegerMod.subtract(bigInteger4).mod(bigInteger);
            BigInteger bigIntegerMod7 = bigIntegerMod6.multiply(bigIntegerMod6).mod(bigInteger);
            BigInteger bigIntegerMod8 = bigIntegerMod5.subtract(bigIntegerMod7).mod(bigInteger);
            BigInteger bigIntegerMod9 = bigIntegerMod2.add(bigIntegerMod3).mod(bigInteger);
            BigInteger bigIntegerMod10 = bigIntegerMod2.subtract(bigIntegerMod3).mod(bigInteger).multiply(bigIntegerMod4).mod(bigInteger);
            BigInteger bigIntegerMod11 = bigIntegerMod9.multiply(bigIntegerMod6).mod(bigInteger);
            BigInteger bigIntegerMod12 = bigIntegerMod10.add(bigIntegerMod11).mod(bigInteger);
            BigInteger bigIntegerMod13 = bigIntegerMod10.subtract(bigIntegerMod11).mod(bigInteger);
            bigIntegerMod2 = bigIntegerMod12.multiply(bigIntegerMod12).mod(bigInteger);
            BigInteger bigIntegerMod14 = bigInteger3.multiply(bigIntegerMod13.multiply(bigIntegerMod13)).mod(bigInteger);
            bigIntegerMod = bigIntegerMod5.multiply(bigIntegerMod7).mod(bigInteger);
            bigIntegerMod3 = bigIntegerMod8.multiply(bigIntegerMod5.add(f۳۵۶۹c.multiply(bigIntegerMod8))).mod(bigInteger);
            i5--;
            bigInteger4 = bigIntegerMod14;
            z3 = zTestBit;
        }
        if (z3) {
            bigIntegerMod = bigIntegerMod2;
        } else {
            bigInteger4 = bigIntegerMod3;
        }
        BigInteger bigIntegerMod15 = bigIntegerMod.multiply(bigInteger4.modPow(bigInteger.subtract(f۳۵۶۷a), bigInteger)).mod(bigInteger);
        p۰۴۵m2.j.c(bigIntegerMod15);
        byte[] bArr5 = new byte[32];
        byte[] byteArray = bigIntegerMod15.toByteArray();
        int length3 = byteArray.length;
        for (int i6 = 0; i6 < length3; i6++) {
            byte b5 = byteArray[(byteArray.length - 1) - i6];
            if (i6 < 32) {
                bArr5[i6] = b5;
            }
        }
        return new Y1.g(b(bArr), b(bArr5));
    }
}
