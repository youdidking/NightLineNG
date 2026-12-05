package I1;

import java.math.BigInteger;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.interfaces.ECPrivateKey;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECGenParameterSpec;
import java.security.spec.ECPoint;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class X {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f۳۶۲۹a = {6, 8, 42, -122, 72, -50, 61, 3, 1, 7};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final BigInteger f۳۶۳۰b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final BigInteger f۳۶۳۱c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final BigInteger f۳۶۳۲d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final BigInteger f۳۶۳۳e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final BigInteger f۳۶۳۴f;

    static {
        BigInteger bigInteger = new BigInteger("FFFFFFFF00000001000000000000000000000000FFFFFFFFFFFFFFFFFFFFFFFF", 16);
        f۳۶۳۰b = bigInteger;
        f۳۶۳۱c = bigInteger.subtract(BigInteger.valueOf(3L));
        f۳۶۳۲d = new BigInteger("6B17D1F2E12C4247F8BCE6E563A440F277037D812DEB33A0F4A13945D898C296", 16);
        f۳۶۳۳e = new BigInteger("4FE342E2FE1A7F9B8EE7EB4A7C0F9E162BCE33576B315ECECBB6406837BF51F5", 16);
        f۳۶۳۴f = new BigInteger("FFFFFFFF00000000FFFFFFFFFFFFFFFFBCE6FAADA7179E84F3B9CAC2FC632551", 16);
    }

    public static byte[] a(BigInteger bigInteger, ECPoint eCPoint) {
        byte[] bArrB = b(bigInteger);
        byte[] bArr = new byte[65];
        bArr[0] = 4;
        BigInteger affineX = eCPoint.getAffineX();
        p۰۴۵m2.j.e(affineX, "getAffineX(...)");
        System.arraycopy(b(affineX), 0, bArr, 1, 32);
        BigInteger affineY = eCPoint.getAffineY();
        p۰۴۵m2.j.e(affineY, "getAffineY(...)");
        System.arraycopy(b(affineY), 0, bArr, 33, 32);
        byte[][] bArr2 = {j(2, new byte[]{1}), j(4, bArrB), j(160, f۳۶۲۹a), j(161, j(3, Z1.m.j0(new byte[]{0}, bArr)))};
        int length = 0;
        for (int i3 = 0; i3 < 4; i3++) {
            length += bArr2[i3].length;
        }
        byte[] bArr3 = new byte[length];
        int length2 = 0;
        for (int i4 = 0; i4 < 4; i4++) {
            byte[] bArr4 = bArr2[i4];
            System.arraycopy(bArr4, 0, bArr3, length2, bArr4.length);
            length2 += bArr4.length;
        }
        return j(48, bArr3);
    }

    public static byte[] b(BigInteger bigInteger) {
        byte[] byteArray = bigInteger.toByteArray();
        byte[] bArrD0 = Z1.m.d0(byteArray, (byteArray.length <= 1 || byteArray[0] != 0) ? 0 : 1, byteArray.length);
        if (bArrD0.length > 32) {
            throw new IllegalArgumentException("P-256 value too large".toString());
        }
        byte[] bArr = new byte[32];
        System.arraycopy(bArrD0, 0, bArr, 32 - bArrD0.length, bArrD0.length);
        return bArr;
    }

    public static p۰۸۷z.s c() {
        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("EC");
        keyPairGenerator.initialize(new ECGenParameterSpec("secp256r1"));
        KeyPair keyPairGenerateKeyPair = keyPairGenerator.generateKeyPair();
        PrivateKey privateKey = keyPairGenerateKeyPair.getPrivate();
        p۰۴۵m2.j.d(privateKey, "null cannot be cast to non-null type java.security.interfaces.ECPrivateKey");
        ECPrivateKey eCPrivateKey = (ECPrivateKey) privateKey;
        PublicKey publicKey = keyPairGenerateKeyPair.getPublic();
        p۰۴۵m2.j.d(publicKey, "null cannot be cast to non-null type java.security.interfaces.ECPublicKey");
        ECPublicKey eCPublicKey = (ECPublicKey) publicKey;
        byte[] encoded = keyPairGenerateKeyPair.getPublic().getEncoded();
        if (encoded == null) {
            throw new IllegalStateException("EC public key has no encoding");
        }
        BigInteger s3 = eCPrivateKey.getS();
        p۰۴۵m2.j.e(s3, "getS(...)");
        ECPoint w3 = eCPublicKey.getW();
        p۰۴۵m2.j.e(w3, "getW(...)");
        return new p۰۸۷z.s(encoded, 10, a(s3, w3));
    }

    public static String d(String str) throws JSONException {
        Object objS;
        String strH;
        p۰۴۵m2.j.f(str, "rawConfigJson");
        try {
            objS = new JSONObject(str);
        } catch (Throwable th) {
            objS = Y0.d.s(th);
        }
        if (objS instanceof Y1.i) {
            objS = null;
        }
        JSONObject jSONObject = (JSONObject) objS;
        if (jSONObject == null) {
            return null;
        }
        String strOptString = jSONObject.optString("private_key");
        p۰۴۵m2.j.c(strOptString);
        if (!(!p۰۷۱u2.g.H(strOptString))) {
            strOptString = null;
        }
        if (strOptString == null || (strH = h(strOptString)) == null || strH.equals(strOptString)) {
            return null;
        }
        jSONObject.put("private_key", strH);
        return jSONObject.toString();
    }

    public static ArrayList e(byte[] bArr) {
        int length = 0;
        W wG = g(0, bArr);
        if (wG == null || wG.f۳۶۲۱a != 48 || wG.f۳۶۲۳c.length != bArr.length) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        while (true) {
            byte[] bArr2 = wG.f۳۶۲۲b;
            if (length >= bArr2.length) {
                return arrayList;
            }
            W wG2 = g(length, bArr2);
            if (wG2 == null) {
                return null;
            }
            arrayList.add(wG2);
            length += wG2.f۳۶۲۳c.length;
        }
    }

    public static V f(V v3, V v4) {
        BigInteger bigIntegerSubtract;
        BigInteger bigIntegerMod;
        if (v3 == null) {
            return v4;
        }
        BigInteger bigInteger = v3.f۳۶۰۶a;
        BigInteger bigInteger2 = v4.f۳۶۰۶a;
        boolean zA = p۰۴۵m2.j.a(bigInteger, bigInteger2);
        BigInteger bigInteger3 = f۳۶۳۰b;
        BigInteger bigInteger4 = v3.f۳۶۰۷b;
        BigInteger bigInteger5 = v4.f۳۶۰۷b;
        if (!zA) {
            bigIntegerSubtract = bigInteger5.subtract(bigInteger4);
            bigIntegerMod = bigInteger2.subtract(bigInteger).mod(bigInteger3);
        } else {
            if (!p۰۴۵m2.j.a(bigInteger4, bigInteger5) || bigInteger4.signum() == 0) {
                return null;
            }
            bigIntegerSubtract = bigInteger.multiply(bigInteger).multiply(BigInteger.valueOf(3L)).add(f۳۶۳۱c);
            bigIntegerMod = bigInteger4.shiftLeft(1);
        }
        BigInteger bigIntegerMod2 = bigIntegerSubtract.multiply(bigIntegerMod.modInverse(bigInteger3)).mod(bigInteger3);
        BigInteger bigIntegerMod3 = bigIntegerMod2.multiply(bigIntegerMod2).subtract(bigInteger).subtract(bigInteger2).mod(bigInteger3);
        BigInteger bigIntegerMod4 = bigIntegerMod2.multiply(bigInteger.subtract(bigIntegerMod3)).subtract(bigInteger4).mod(bigInteger3);
        p۰۴۵m2.j.c(bigIntegerMod3);
        p۰۴۵m2.j.c(bigIntegerMod4);
        return new V(bigIntegerMod3, bigIntegerMod4);
    }

    public static W g(int i3, byte[] bArr) {
        int i4 = i3 + 2;
        if (i4 > bArr.length) {
            return null;
        }
        int i5 = bArr[i3] & 255;
        byte b3 = bArr[i3 + 1];
        int i6 = b3 & 255;
        if ((b3 & 128) != 0) {
            int i7 = b3 & 127;
            if (1 > i7 || i7 >= 3 || i4 + i7 > bArr.length) {
                return null;
            }
            int i8 = 0;
            int i9 = 0;
            while (i8 < i7) {
                i9 = (i9 << 8) | (bArr[i4] & 255);
                i8++;
                i4++;
            }
            i6 = i9;
        }
        int i10 = i6 + i4;
        if (i10 > bArr.length) {
            return null;
        }
        return new W(i5, Z1.m.d0(bArr, i4, i10), Z1.m.d0(bArr, i3, i10));
    }

    /* JADX WARN: Code duplicated, block: B:62:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:83:0x011f  */
    public static String h(String str) {
        Object objS;
        byte[] bArr;
        ArrayList arrayListI;
        byte[] bArrD0;
        BigInteger bigInteger;
        Object next;
        int length;
        Object next2;
        boolean zEquals;
        ECPoint eCPoint;
        try {
            BigInteger bigInteger2 = P1.f۳۵۶۷a;
            objS = P1.a(p۰۷۱u2.g.d0(str).toString());
        } catch (Throwable th) {
            objS = Y0.d.s(th);
        }
        if (objS instanceof Y1.i) {
            objS = null;
        }
        byte[] bArr2 = (byte[]) objS;
        if (bArr2 == null) {
            return null;
        }
        ArrayList arrayListE = e(bArr2);
        byte[] bArr3 = f۳۶۲۹a;
        if (arrayListE != null && arrayListE.size() >= 2) {
            if (((W) arrayListE.get(0)).f۳۶۲۱a == 2 && arrayListE.size() >= 3 && ((W) arrayListE.get(1)).f۳۶۲۱a == 48 && ((W) arrayListE.get(2)).f۳۶۲۱a == 4) {
                byte[] bArr4 = ((W) arrayListE.get(1)).f۳۶۲۳c;
                if (10 <= bArr4.length && (length = bArr4.length - 10) >= 0) {
                    int i3 = 0;
                    while (true) {
                        int i4 = 0;
                        while (true) {
                            if (i4 >= 10) {
                                bArr = ((W) arrayListE.get(2)).f۳۶۲۲b;
                                arrayListI = i(bArr);
                                if (arrayListI != null) {
                                    bArrD0 = ((W) arrayListI.get(1)).f۳۶۲۲b;
                                    if (bArrD0.length == 33) {
                                        bArrD0 = Z1.m.d0(bArrD0, 1, 33);
                                    }
                                    if (bArrD0.length != 32) {
                                        bigInteger = new BigInteger(1, bArrD0);
                                        if (bigInteger.signum() <= 0) {
                                        }
                                    }
                                }
                            } else if (bArr4[i3 + i4] == bArr3[i4]) {
                                i4++;
                            } else if (i3 != length) {
                                i3++;
                            }
                        }
                    }
                }
            } else if (((W) arrayListE.get(0)).f۳۶۲۱a == 2 && ((W) arrayListE.get(1)).f۳۶۲۱a == 4) {
                bArr = bArr2;
                arrayListI = i(bArr);
                if (arrayListI != null && ((W) arrayListI.get(0)).f۳۶۲۲b.length == 1 && ((W) arrayListI.get(0)).f۳۶۲۲b[0] == 1) {
                    bArrD0 = ((W) arrayListI.get(1)).f۳۶۲۲b;
                    if (bArrD0.length == 33 && bArrD0[0] == 0) {
                        bArrD0 = Z1.m.d0(bArrD0, 1, 33);
                    }
                    if (bArrD0.length != 32) {
                        bigInteger = new BigInteger(1, bArrD0);
                        if (bigInteger.signum() <= 0 && bigInteger.compareTo(f۳۶۳۴f) < 0) {
                            Iterator it = arrayListI.iterator();
                            do {
                                if (!it.hasNext()) {
                                    next = null;
                                    break;
                                }
                                next = it.next();
                            } while (((W) next).f۳۶۲۱a != 160);
                            W w3 = (W) next;
                            if (w3 != null && !Arrays.equals(w3.f۳۶۲۲b, bArr3)) {
                            }
                        }
                    }
                }
            }
            bigInteger = null;
        } else {
            bigInteger = null;
        }
        if (bigInteger == null) {
            return null;
        }
        ArrayList arrayListI2 = i(bArr2);
        if (arrayListI2 == null) {
            zEquals = false;
        } else {
            Iterator it2 = arrayListI2.iterator();
            do {
                if (!it2.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it2.next();
            } while (((W) next2).f۳۶۲۱a != 160);
            W w4 = (W) next2;
            if (w4 == null) {
                zEquals = false;
            } else {
                zEquals = Arrays.equals(w4.f۳۶۲۲b, bArr3);
            }
        }
        if (zEquals) {
            return str;
        }
        V v3 = new V(f۳۶۳۲d, f۳۶۳۳e);
        V vF = null;
        BigInteger bigIntegerShiftRight = bigInteger;
        while (true) {
            if (bigIntegerShiftRight.signum() <= 0) {
                if (vF != null) {
                    eCPoint = new ECPoint(vF.f۳۶۰۶a, vF.f۳۶۰۷b);
                    break;
                }
                break;
            }
            if (bigIntegerShiftRight.testBit(0)) {
                vF = f(vF, v3);
            }
            v3 = f(v3, v3);
            if (v3 != null) {
                bigIntegerShiftRight = bigIntegerShiftRight.shiftRight(1);
            }
            eCPoint = null;
            break;
        }
        if (eCPoint == null) {
            return null;
        }
        BigInteger bigInteger3 = P1.f۳۵۶۷a;
        return P1.b(a(bigInteger, eCPoint));
    }

    public static ArrayList i(byte[] bArr) {
        ArrayList arrayListE = e(bArr);
        if (arrayListE != null && arrayListE.size() >= 2 && ((W) arrayListE.get(0)).f۳۶۲۱a == 2 && ((W) arrayListE.get(1)).f۳۶۲۱a == 4) {
            return arrayListE;
        }
        return null;
    }

    public static byte[] j(int i3, byte[] bArr) {
        byte[] bArr2;
        int length = bArr.length;
        if (length < 128) {
            bArr2 = new byte[]{(byte) i3, (byte) length};
        } else {
            bArr2 = length < 256 ? new byte[]{(byte) i3, -127, (byte) length} : new byte[]{(byte) i3, -126, (byte) (length >> 8), (byte) length};
        }
        return Z1.m.j0(bArr2, bArr);
    }
}
