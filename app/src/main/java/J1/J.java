package J1;

import I1.C۰۳۱۷w;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.nio.charset.Charset;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.PublicKey;
import java.security.Signature;
import java.security.spec.X509EncodedKeySpec;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import java.util.TreeSet;
import java.util.zip.InflaterInputStream;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p۰۷۱u2.e f۴۱۱۳a = new p۰۷۱u2.e("psiphon can leave from: ([A-Z]{2}(?: [A-Z]{2})*)\\s*$");

    public static byte[] a(String str) {
        int i3;
        StringBuilder sb = new StringBuilder();
        for (int i4 = 0; i4 < str.length(); i4++) {
            char cCharAt = str.charAt(i4);
            if (!p۰۶۷t2.i.g(cCharAt)) {
                sb.append(cCharAt);
            }
        }
        String string = sb.toString();
        p۰۴۵m2.j.e(string, "toString(...)");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(((string.length() * 3) / 4) + 3);
        int length = string.length();
        int i5 = 0;
        int i6 = 0;
        for (int i7 = 0; i7 < length; i7++) {
            char cCharAt2 = string.charAt(i7);
            if (cCharAt2 == '=') {
                break;
            }
            if ('A' <= cCharAt2 && cCharAt2 < '[') {
                i3 = cCharAt2 - 'A';
            } else if ('a' <= cCharAt2 && cCharAt2 < '{') {
                i3 = cCharAt2 - 'G';
            } else if ('0' <= cCharAt2 && cCharAt2 < ':') {
                i3 = cCharAt2 + 4;
            } else if (cCharAt2 == '+') {
                i3 = 62;
            } else {
                if (cCharAt2 != '/') {
                    throw new IllegalArgumentException("not base64: '" + cCharAt2 + "'");
                }
                i3 = 63;
            }
            i5 = (i5 << 6) | i3;
            int i8 = i6 + 6;
            if (i8 >= 8) {
                i6 -= 2;
                byteArrayOutputStream.write((i5 >> i6) & 255);
            } else {
                i6 = i8;
            }
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        p۰۴۵m2.j.e(byteArray, "toByteArray(...)");
        return byteArray;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x009e A[Catch: IOException -> 0x00c3, TryCatch #1 {IOException -> 0x00c3, blocks: (B:19:0x0077, B:21:0x009e, B:24:0x00a8, B:25:0x00c2, B:28:0x00c7), top: B:36:0x0077 }] */
    /* JADX WARN: Code duplicated, block: B:23:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:24:0x00a8 A[Catch: IOException -> 0x00c3, TryCatch #1 {IOException -> 0x00c3, blocks: (B:19:0x0077, B:21:0x009e, B:24:0x00a8, B:25:0x00c2, B:28:0x00c7), top: B:36:0x0077 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x0077 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:24:0x00a8, please report this as an issue */
    public static File b(byte[] bArr, File file, p۰۴۱l2.c cVar) throws IllegalAccessException, InvocationTargetException {
        File file2;
        Object objS;
        if (bArr.length == 0) {
            return null;
        }
        File file3 = new File(file, "psiphon-servers.txt");
        File file4 = new File(file, "psiphon-servers.source");
        int length = bArr.length;
        byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(bArr);
        p۰۴۵m2.j.e(bArrDigest, "digest(...)");
        String str = length + ":" + Z1.m.i0(bArrDigest, "", null, null, new C۰۳۱۷w(18), 30);
        if (file3.isFile() && file4.isFile()) {
            try {
                objS = p۰۳۴j2.k.T(file4);
            } catch (Throwable th) {
                objS = Y0.d.s(th);
            }
            if (objS instanceof Y1.i) {
                objS = null;
            }
            if (!p۰۴۵m2.j.a(objS, str)) {
                String strD = d(bArr, "MIICIDANBgkqhkiG9w0BAQEFAAOCAg0AMIICCAKCAgEAt7Ls+/39r+T6zNW7GiVpJfzq/xvL9SBH5rIFnk0RXYEYavax3WS6HOD35eTAqn8AniOwiH+DOkvgSKF2caqk/y1dfq47Pdymtwzp9ikpB1C5OfAysXzBiwVJlCdajBKvBZDerV1cMvRzCKvKwRmvDmHgphQQ7WfXIGbRbmmk6opMBh3roE42KcotLFtqp0RRwLtcBRNtCdsrVsjiI1Lqz/lH+T61sGjSjQ3CHMuZYSQJZo/KrvzgQXpkaCTdbObxHqb6/+i1qaVOfEsvjoiyzTxJADvSytVtcTjijhPEV6XskJVHE1Zgl+7rATr/pDQkw6DPCNBS1+Y6fy7GstZALQXwEDN/qhQI9kWkHijT8ns+i1vGg00Mk/6J75arLhqcodWsdeG/M/moWgqQAnlZAGVtJI1OgeF5fsPpXu4kctOfuZlGjVZXQNW34aOzm8r8S0eVZitPlbhcPiR4gT/aSMz/wd8lZlzZYsje/Jr8u/YtlwjjreZrGRmG8KMOzukV3lLmMppXFMvl4bxv6YFEmIuTsOhbLTwFgh7KYNjodLj/LsqRVfwz31PgWQFTEPICV7GCvgVlPRxnofqKSjgTWI4mxDhBpVcATvaoBl1L/6WLbFvBsoAUBItWwctO2xalKxF5szhGm8lccoc5MZr8kfE0uxMgsxz4er68iCID+rsCAQM=");
                file2 = new File(file, "psiphon-servers.txt." + System.nanoTime() + ".new");
                p۰۳۴j2.k.U(file2, strD);
                if (!file2.renameTo(file3)) {
                    file3.delete();
                    if (file2.renameTo(file3)) {
                        throw new IOException("could not put " + file3.getName() + " in place");
                    }
                }
                p۰۳۴j2.k.U(file4, str);
            }
        } else {
            try {
                String strD2 = d(bArr, "MIICIDANBgkqhkiG9w0BAQEFAAOCAg0AMIICCAKCAgEAt7Ls+/39r+T6zNW7GiVpJfzq/xvL9SBH5rIFnk0RXYEYavax3WS6HOD35eTAqn8AniOwiH+DOkvgSKF2caqk/y1dfq47Pdymtwzp9ikpB1C5OfAysXzBiwVJlCdajBKvBZDerV1cMvRzCKvKwRmvDmHgphQQ7WfXIGbRbmmk6opMBh3roE42KcotLFtqp0RRwLtcBRNtCdsrVsjiI1Lqz/lH+T61sGjSjQ3CHMuZYSQJZo/KrvzgQXpkaCTdbObxHqb6/+i1qaVOfEsvjoiyzTxJADvSytVtcTjijhPEV6XskJVHE1Zgl+7rATr/pDQkw6DPCNBS1+Y6fy7GstZALQXwEDN/qhQI9kWkHijT8ns+i1vGg00Mk/6J75arLhqcodWsdeG/M/moWgqQAnlZAGVtJI1OgeF5fsPpXu4kctOfuZlGjVZXQNW34aOzm8r8S0eVZitPlbhcPiR4gT/aSMz/wd8lZlzZYsje/Jr8u/YtlwjjreZrGRmG8KMOzukV3lLmMppXFMvl4bxv6YFEmIuTsOhbLTwFgh7KYNjodLj/LsqRVfwz31PgWQFTEPICV7GCvgVlPRxnofqKSjgTWI4mxDhBpVcATvaoBl1L/6WLbFvBsoAUBItWwctO2xalKxF5szhGm8lccoc5MZr8kfE0uxMgsxz4er68iCID+rsCAQM=");
                file2 = new File(file, "psiphon-servers.txt." + System.nanoTime() + ".new");
                p۰۳۴j2.k.U(file2, strD2);
                if (!file2.renameTo(file3)) {
                    file3.delete();
                    if (file2.renameTo(file3)) {
                        throw new IOException("could not put " + file3.getName() + " in place");
                    }
                }
                p۰۳۴j2.k.U(file4, str);
            } catch (IOException e3) {
                cVar.i(e3);
                if (!file3.isFile()) {
                    return null;
                }
            }
        }
        return file3;
    }

    public static TreeSet c(String str) {
        String strOptString;
        String string;
        p۰۶۷t2.e eVarJ = p۰۷۱u2.g.J(str);
        TreeSet treeSet = new TreeSet();
        Z1.m.l0(new String[0], treeSet);
        Iterator it = eVarJ.f۱۱۵۲۳b.iterator();
        while (it.hasNext()) {
            String string2 = p۰۷۱u2.g.d0((String) eVarJ.f۱۱۵۲۴c.i(it.next())).toString();
            String str2 = null;
            if (string2.length() != 0 && string2.length() % 2 == 0) {
                int length = string2.length() / 2;
                byte[] bArr = new byte[length];
                int i3 = 0;
                while (true) {
                    if (i3 >= length) {
                        String str3 = (String) Z1.n.g0(4, p۰۷۱u2.g.S(new String(bArr, p۰۷۱u2.a.f۱۱۶۰۰a), new char[]{' '}, 5, 2));
                        if (str3 == null) {
                            break;
                        }
                        try {
                            strOptString = new JSONObject(str3).optString("region");
                        } catch (RuntimeException unused) {
                            strOptString = null;
                        }
                        if (strOptString != null && (string = p۰۷۱u2.g.d0(strOptString).toString()) != null) {
                            String upperCase = string.toUpperCase(Locale.ROOT);
                            p۰۴۵m2.j.e(upperCase, "toUpperCase(...)");
                            if (upperCase.length() != 2) {
                                break;
                            }
                            int i4 = 0;
                            while (true) {
                                if (i4 >= upperCase.length()) {
                                    str2 = upperCase;
                                    break;
                                }
                                if (!Character.isLetter(upperCase.charAt(i4))) {
                                    break;
                                }
                                i4++;
                            }
                        } else {
                            break;
                            break;
                        }
                    } else {
                        int i5 = i3 * 2;
                        int iDigit = Character.digit(string2.charAt(i5), 16);
                        int iDigit2 = Character.digit(string2.charAt(i5 + 1), 16);
                        if (iDigit < 0 || iDigit2 < 0) {
                            break;
                        }
                        bArr[i3] = (byte) (iDigit2 | (iDigit << 4));
                        i3++;
                    }
                }
            }
            if (str2 != null) {
                treeSet.add(str2);
            }
        }
        return treeSet;
    }

    public static String d(byte[] bArr, String str) throws IllegalAccessException, IOException, InvocationTargetException {
        p۰۴۵m2.j.f(str, "signingKey");
        try {
            InflaterInputStream inflaterInputStream = new InflaterInputStream(new ByteArrayInputStream(bArr));
            try {
                byte[] bArrJ = Y0.d.J(inflaterInputStream);
                X.d.q(inflaterInputStream, null);
                Charset charset = p۰۷۱u2.a.f۱۱۶۰۰a;
                try {
                    JSONObject jSONObject = new JSONObject(new String(bArrJ, charset));
                    String strOptString = jSONObject.optString("data");
                    p۰۴۵m2.j.c(strOptString);
                    if (strOptString.length() <= 0) {
                        strOptString = null;
                    }
                    if (strOptString == null) {
                        throw new IOException("the list carries no entries");
                    }
                    String strOptString2 = jSONObject.optString("signingPublicKeyDigest");
                    p۰۴۵m2.j.c(strOptString2);
                    if (strOptString2.length() <= 0) {
                        strOptString2 = null;
                    }
                    if (strOptString2 == null) {
                        throw new IOException("the list names no key");
                    }
                    String strOptString3 = jSONObject.optString("signature");
                    p۰۴۵m2.j.c(strOptString3);
                    String str2 = strOptString3.length() > 0 ? strOptString3 : null;
                    if (str2 == null) {
                        throw new IOException("the list is not signed");
                    }
                    try {
                        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                        byte[] bytes = str.getBytes(p۰۷۱u2.a.f۱۱۶۰۱b);
                        p۰۴۵m2.j.e(bytes, "getBytes(...)");
                        if (!Arrays.equals(a(strOptString2), messageDigest.digest(bytes))) {
                            throw new IOException("the list is signed with another key");
                        }
                        PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(a(str)));
                        Signature signature = Signature.getInstance("SHA256withRSA");
                        signature.initVerify(publicKeyGeneratePublic);
                        byte[] bytes2 = strOptString.getBytes(charset);
                        p۰۴۵m2.j.e(bytes2, "getBytes(...)");
                        signature.update(bytes2);
                        if (!signature.verify(a(str2))) {
                            throw new IOException("the signature of the list does not check out");
                        }
                        p۰۶۷t2.e eVarJ = p۰۷۱u2.g.J(strOptString);
                        Iterator it = eVarJ.f۱۱۵۲۳b.iterator();
                        while (it.hasNext()) {
                            if (!p۰۷۱u2.g.H((String) eVarJ.f۱۱۵۲۴c.i(it.next()))) {
                                return strOptString;
                            }
                        }
                        throw new IOException("the list is empty");
                    } catch (IllegalArgumentException e3) {
                        throw new IOException("the list is not encoded the way Psiphon writes it", e3);
                    } catch (GeneralSecurityException e4) {
                        throw new IOException("the signature of the list cannot be checked", e4);
                    }
                } catch (RuntimeException e5) {
                    throw new IOException("the list is not the package Psiphon writes", e5);
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    X.d.q(inflaterInputStream, th);
                    throw th2;
                }
            }
        } catch (IOException e6) {
            throw new IOException("the list is not compressed the way Psiphon writes it", e6);
        }
    }
}
