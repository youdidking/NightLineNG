package p۰۷۰u1;

import A.k;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import android.os.Build;
import android.util.Log;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.Executor;
import java.util.zip.DataFormatException;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.Inflater;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final V2.d f۱۱۵۷۸a = new V2.d(25);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f۱۱۵۷۹b = {112, 114, 111, 0};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final byte[] f۱۱۵۸۰c = {112, 114, 109, 0};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final byte[] f۱۱۵۸۱d = {48, 49, 53, 0};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final byte[] f۱۱۵۸۲e = {48, 49, 48, 0};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final byte[] f۱۱۵۸۳f = {48, 48, 57, 0};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final byte[] f۱۱۵۸۴g = {48, 48, 53, 0};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final byte[] f۱۱۵۸۵h = {48, 48, 49, 0};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final byte[] f۱۱۵۸۶i = {48, 48, 49, 0};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final byte[] f۱۱۵۸۷j = {48, 48, 50, 0};

    public static byte[] a(byte[] bArr) {
        Deflater deflater = new Deflater(1);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            DeflaterOutputStream deflaterOutputStream = new DeflaterOutputStream(byteArrayOutputStream, deflater);
            try {
                deflaterOutputStream.write(bArr);
                deflaterOutputStream.close();
                deflater.end();
                return byteArrayOutputStream.toByteArray();
            } catch (Throwable th) {
                try {
                    deflaterOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Throwable th3) {
            deflater.end();
            throw th3;
        }
    }

    public static byte[] b(b[] bVarArr, byte[] bArr) throws IOException {
        int length = 0;
        for (b bVar : bVarArr) {
            length += ((((bVar.f۱۱۵۷۵g * 2) + 7) & (-8)) / 8) + (bVar.f۱۱۵۷۳e * 2) + d(bVar.f۱۱۵۶۹a, bVar.f۱۱۵۷۰b, bArr).getBytes(StandardCharsets.UTF_8).length + 16 + bVar.f۱۱۵۷۴f;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(length);
        if (Arrays.equals(bArr, f۱۱۵۸۳f)) {
            for (b bVar2 : bVarArr) {
                p(byteArrayOutputStream, bVar2, d(bVar2.f۱۱۵۶۹a, bVar2.f۱۱۵۷۰b, bArr));
                r(byteArrayOutputStream, bVar2);
                int[] iArr = bVar2.f۱۱۵۷۶h;
                int length2 = iArr.length;
                int i3 = 0;
                int i4 = 0;
                while (i3 < length2) {
                    int i5 = iArr[i3];
                    u(byteArrayOutputStream, i5 - i4);
                    i3++;
                    i4 = i5;
                }
                q(byteArrayOutputStream, bVar2);
            }
        } else {
            for (b bVar3 : bVarArr) {
                p(byteArrayOutputStream, bVar3, d(bVar3.f۱۱۵۶۹a, bVar3.f۱۱۵۷۰b, bArr));
            }
            for (b bVar4 : bVarArr) {
                r(byteArrayOutputStream, bVar4);
                int[] iArr2 = bVar4.f۱۱۵۷۶h;
                int length3 = iArr2.length;
                int i6 = 0;
                int i7 = 0;
                while (i6 < length3) {
                    int i8 = iArr2[i6];
                    u(byteArrayOutputStream, i8 - i7);
                    i6++;
                    i7 = i8;
                }
                q(byteArrayOutputStream, bVar4);
            }
        }
        if (byteArrayOutputStream.size() == length) {
            return byteArrayOutputStream.toByteArray();
        }
        throw new IllegalStateException("The bytes saved do not match expectation. actual=" + byteArrayOutputStream.size() + " expected=" + length);
    }

    public static boolean c(File file) {
        if (!file.isDirectory()) {
            file.delete();
            return true;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return false;
        }
        boolean z3 = true;
        for (File file2 : fileArrListFiles) {
            z3 = c(file2) && z3;
        }
        return z3;
    }

    public static String d(String str, String str2, byte[] bArr) {
        byte[] bArr2 = f۱۱۵۸۵h;
        boolean zEquals = Arrays.equals(bArr, bArr2);
        byte[] bArr3 = f۱۱۵۸۴g;
        Object obj = (zEquals || Arrays.equals(bArr, bArr3)) ? ":" : "!";
        if (str.length() <= 0) {
            if ("!".equals(obj)) {
                return str2.replace(":", "!");
            }
            return ":".equals(obj) ? str2.replace("!", ":") : str2;
        }
        if (str2.equals("classes.dex")) {
            return str;
        }
        if (str2.contains("!") || str2.contains(":")) {
            if ("!".equals(obj)) {
                return str2.replace(":", "!");
            }
            return ":".equals(obj) ? str2.replace("!", ":") : str2;
        }
        if (str2.endsWith(".apk")) {
            return str2;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        return k.k(sb, (Arrays.equals(bArr, bArr2) || Arrays.equals(bArr, bArr3)) ? ":" : "!", str2);
    }

    public static void e(PackageInfo packageInfo, File file) {
        try {
            DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(new File(file, "profileinstaller_profileWrittenFor_lastUpdateTime.dat")));
            try {
                dataOutputStream.writeLong(packageInfo.lastUpdateTime);
                dataOutputStream.close();
            } catch (Throwable th) {
                try {
                    dataOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException unused) {
        }
    }

    public static byte[] f(InputStream inputStream, int i3) throws IOException {
        byte[] bArr = new byte[i3];
        int i4 = 0;
        while (i4 < i3) {
            int i5 = inputStream.read(bArr, i4, i3 - i4);
            if (i5 < 0) {
                throw new IllegalStateException(k.d(i3, "Not enough bytes to read: "));
            }
            i4 += i5;
        }
        return bArr;
    }

    public static int[] g(ByteArrayInputStream byteArrayInputStream, int i3) {
        int[] iArr = new int[i3];
        int iM = 0;
        for (int i4 = 0; i4 < i3; i4++) {
            iM += (int) m(byteArrayInputStream, 2);
            iArr[i4] = iM;
        }
        return iArr;
    }

    public static byte[] h(FileInputStream fileInputStream, int i3, int i4) {
        Inflater inflater = new Inflater();
        try {
            byte[] bArr = new byte[i4];
            byte[] bArr2 = new byte[2048];
            int i5 = 0;
            int iInflate = 0;
            while (!inflater.finished() && !inflater.needsDictionary() && i5 < i3) {
                int i6 = fileInputStream.read(bArr2);
                if (i6 < 0) {
                    throw new IllegalStateException("Invalid zip data. Stream ended after $totalBytesRead bytes. Expected " + i3 + " bytes");
                }
                inflater.setInput(bArr2, 0, i6);
                try {
                    iInflate += inflater.inflate(bArr, iInflate, i4 - iInflate);
                    i5 += i6;
                } catch (DataFormatException e3) {
                    throw new IllegalStateException(e3.getMessage());
                }
            }
            if (i5 == i3) {
                if (!inflater.finished()) {
                    throw new IllegalStateException("Inflater did not finish");
                }
                inflater.end();
                return bArr;
            }
            throw new IllegalStateException("Didn't read enough bytes during decompression. expected=" + i3 + " actual=" + i5);
        } catch (Throwable th) {
            inflater.end();
            throw th;
        }
    }

    public static b[] i(FileInputStream fileInputStream, byte[] bArr, byte[] bArr2, b[] bVarArr) throws IOException {
        byte[] bArr3 = f۱۱۵۸۶i;
        if (!Arrays.equals(bArr, bArr3)) {
            if (!Arrays.equals(bArr, f۱۱۵۸۷j)) {
                throw new IllegalStateException("Unsupported meta version");
            }
            int iM = (int) m(fileInputStream, 2);
            byte[] bArrH = h(fileInputStream, (int) m(fileInputStream, 4), (int) m(fileInputStream, 4));
            if (fileInputStream.read() > 0) {
                throw new IllegalStateException("Content found after the end of file");
            }
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrH);
            try {
                b[] bVarArrK = k(byteArrayInputStream, bArr2, iM, bVarArr);
                byteArrayInputStream.close();
                return bVarArrK;
            } catch (Throwable th) {
                try {
                    byteArrayInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        if (Arrays.equals(f۱۱۵۸۱d, bArr2)) {
            throw new IllegalStateException("Requires new Baseline Profile Metadata. Please rebuild the APK with Android Gradle Plugin 7.2 Canary 7 or higher");
        }
        if (!Arrays.equals(bArr, bArr3)) {
            throw new IllegalStateException("Unsupported meta version");
        }
        int iM2 = (int) m(fileInputStream, 1);
        byte[] bArrH2 = h(fileInputStream, (int) m(fileInputStream, 4), (int) m(fileInputStream, 4));
        if (fileInputStream.read() > 0) {
            throw new IllegalStateException("Content found after the end of file");
        }
        ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(bArrH2);
        try {
            b[] bVarArrJ = j(byteArrayInputStream2, iM2, bVarArr);
            byteArrayInputStream2.close();
            return bVarArrJ;
        } catch (Throwable th3) {
            try {
                byteArrayInputStream2.close();
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
            }
            throw th3;
        }
    }

    public static b[] j(ByteArrayInputStream byteArrayInputStream, int i3, b[] bVarArr) {
        if (byteArrayInputStream.available() == 0) {
            return new b[0];
        }
        if (i3 != bVarArr.length) {
            throw new IllegalStateException("Mismatched number of dex files found in metadata");
        }
        String[] strArr = new String[i3];
        int[] iArr = new int[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            int iM = (int) m(byteArrayInputStream, 2);
            iArr[i4] = (int) m(byteArrayInputStream, 2);
            strArr[i4] = new String(f(byteArrayInputStream, iM), StandardCharsets.UTF_8);
        }
        for (int i5 = 0; i5 < i3; i5++) {
            b bVar = bVarArr[i5];
            if (!bVar.f۱۱۵۷۰b.equals(strArr[i5])) {
                throw new IllegalStateException("Order of dexfiles in metadata did not match baseline");
            }
            int i6 = iArr[i5];
            bVar.f۱۱۵۷۳e = i6;
            bVar.f۱۱۵۷۶h = g(byteArrayInputStream, i6);
        }
        return bVarArr;
    }

    public static b[] k(ByteArrayInputStream byteArrayInputStream, byte[] bArr, int i3, b[] bVarArr) throws IOException {
        if (byteArrayInputStream.available() == 0) {
            return new b[0];
        }
        if (i3 != bVarArr.length) {
            throw new IllegalStateException("Mismatched number of dex files found in metadata");
        }
        for (int i4 = 0; i4 < i3; i4++) {
            m(byteArrayInputStream, 2);
            String str = new String(f(byteArrayInputStream, (int) m(byteArrayInputStream, 2)), StandardCharsets.UTF_8);
            long jM = m(byteArrayInputStream, 4);
            int iM = (int) m(byteArrayInputStream, 2);
            b bVar = null;
            if (bVarArr.length > 0) {
                int iIndexOf = str.indexOf("!");
                if (iIndexOf < 0) {
                    iIndexOf = str.indexOf(":");
                }
                String strSubstring = iIndexOf > 0 ? str.substring(iIndexOf + 1) : str;
                for (int i5 = 0; i5 < bVarArr.length; i5++) {
                    if (bVarArr[i5].f۱۱۵۷۰b.equals(strSubstring)) {
                        bVar = bVarArr[i5];
                        break;
                    }
                }
            }
            if (bVar == null) {
                throw new IllegalStateException("Missing profile key: ".concat(str));
            }
            bVar.f۱۱۵۷۲d = jM;
            int[] iArrG = g(byteArrayInputStream, iM);
            if (Arrays.equals(bArr, f۱۱۵۸۵h)) {
                bVar.f۱۱۵۷۳e = iM;
                bVar.f۱۱۵۷۶h = iArrG;
            }
        }
        return bVarArr;
    }

    public static b[] l(FileInputStream fileInputStream, byte[] bArr, String str) throws IOException {
        if (!Arrays.equals(bArr, f۱۱۵۸۲e)) {
            throw new IllegalStateException("Unsupported version");
        }
        int iM = (int) m(fileInputStream, 1);
        byte[] bArrH = h(fileInputStream, (int) m(fileInputStream, 4), (int) m(fileInputStream, 4));
        if (fileInputStream.read() > 0) {
            throw new IllegalStateException("Content found after the end of file");
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrH);
        try {
            b[] bVarArrN = n(byteArrayInputStream, str, iM);
            byteArrayInputStream.close();
            return bVarArrN;
        } catch (Throwable th) {
            try {
                byteArrayInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static long m(InputStream inputStream, int i3) throws IOException {
        byte[] bArrF = f(inputStream, i3);
        long j3 = 0;
        for (int i4 = 0; i4 < i3; i4++) {
            j3 += ((long) (bArrF[i4] & 255)) << (i4 * 8);
        }
        return j3;
    }

    public static b[] n(ByteArrayInputStream byteArrayInputStream, String str, int i3) throws IOException {
        TreeMap treeMap;
        if (byteArrayInputStream.available() == 0) {
            return new b[0];
        }
        b[] bVarArr = new b[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            int iM = (int) m(byteArrayInputStream, 2);
            int iM2 = (int) m(byteArrayInputStream, 2);
            bVarArr[i4] = new b(str, new String(f(byteArrayInputStream, iM), StandardCharsets.UTF_8), m(byteArrayInputStream, 4), iM2, (int) m(byteArrayInputStream, 4), (int) m(byteArrayInputStream, 4), new int[iM2], new TreeMap());
        }
        for (int i5 = 0; i5 < i3; i5++) {
            b bVar = bVarArr[i5];
            int iAvailable = byteArrayInputStream.available() - bVar.f۱۱۵۷۴f;
            int iM3 = 0;
            while (true) {
                int iAvailable2 = byteArrayInputStream.available();
                treeMap = bVar.f۱۱۵۷۷i;
                if (iAvailable2 <= iAvailable) {
                    break;
                }
                iM3 += (int) m(byteArrayInputStream, 2);
                treeMap.put(Integer.valueOf(iM3), 1);
                for (int iM4 = (int) m(byteArrayInputStream, 2); iM4 > 0; iM4--) {
                    m(byteArrayInputStream, 2);
                    int iM5 = (int) m(byteArrayInputStream, 1);
                    if (iM5 != 6 && iM5 != 7) {
                        while (iM5 > 0) {
                            m(byteArrayInputStream, 1);
                            for (int iM6 = (int) m(byteArrayInputStream, 1); iM6 > 0; iM6--) {
                                m(byteArrayInputStream, 2);
                            }
                            iM5--;
                        }
                    }
                }
            }
            if (byteArrayInputStream.available() != iAvailable) {
                throw new IllegalStateException("Read too much data during profile line parse");
            }
            bVar.f۱۱۵۷۶h = g(byteArrayInputStream, bVar.f۱۱۵۷۳e);
            int i6 = bVar.f۱۱۵۷۵g;
            BitSet bitSetValueOf = BitSet.valueOf(f(byteArrayInputStream, (((i6 * 2) + 7) & (-8)) / 8));
            for (int i7 = 0; i7 < i6; i7++) {
                int i8 = bitSetValueOf.get(i7) ? 2 : 0;
                if (bitSetValueOf.get(i7 + i6)) {
                    i8 |= 4;
                }
                if (i8 != 0) {
                    Integer num = (Integer) treeMap.get(Integer.valueOf(i7));
                    if (num == null) {
                        num = 0;
                    }
                    treeMap.put(Integer.valueOf(i7), Integer.valueOf(i8 | num.intValue()));
                }
            }
        }
        return bVarArr;
    }

    public static boolean o(ByteArrayOutputStream byteArrayOutputStream, byte[] bArr, b[] bVarArr) throws IOException {
        long j3;
        ArrayList arrayList;
        int length;
        byte[] bArr2 = f۱۱۵۸۱d;
        int i3 = 0;
        if (!Arrays.equals(bArr, bArr2)) {
            byte[] bArr3 = f۱۱۵۸۲e;
            if (Arrays.equals(bArr, bArr3)) {
                byte[] bArrB = b(bVarArr, bArr3);
                t(byteArrayOutputStream, bVarArr.length, 1);
                t(byteArrayOutputStream, bArrB.length, 4);
                byte[] bArrA = a(bArrB);
                t(byteArrayOutputStream, bArrA.length, 4);
                byteArrayOutputStream.write(bArrA);
                return true;
            }
            byte[] bArr4 = f۱۱۵۸۴g;
            if (Arrays.equals(bArr, bArr4)) {
                t(byteArrayOutputStream, bVarArr.length, 1);
                for (b bVar : bVarArr) {
                    int size = bVar.f۱۱۵۷۷i.size() * 4;
                    String strD = d(bVar.f۱۱۵۶۹a, bVar.f۱۱۵۷۰b, bArr4);
                    Charset charset = StandardCharsets.UTF_8;
                    u(byteArrayOutputStream, strD.getBytes(charset).length);
                    u(byteArrayOutputStream, bVar.f۱۱۵۷۶h.length);
                    t(byteArrayOutputStream, size, 4);
                    t(byteArrayOutputStream, bVar.f۱۱۵۷۱c, 4);
                    byteArrayOutputStream.write(strD.getBytes(charset));
                    Iterator it = bVar.f۱۱۵۷۷i.keySet().iterator();
                    while (it.hasNext()) {
                        u(byteArrayOutputStream, ((Integer) it.next()).intValue());
                        u(byteArrayOutputStream, 0);
                    }
                    for (int i4 : bVar.f۱۱۵۷۶h) {
                        u(byteArrayOutputStream, i4);
                    }
                }
                return true;
            }
            byte[] bArr5 = f۱۱۵۸۳f;
            if (Arrays.equals(bArr, bArr5)) {
                byte[] bArrB2 = b(bVarArr, bArr5);
                t(byteArrayOutputStream, bVarArr.length, 1);
                t(byteArrayOutputStream, bArrB2.length, 4);
                byte[] bArrA2 = a(bArrB2);
                t(byteArrayOutputStream, bArrA2.length, 4);
                byteArrayOutputStream.write(bArrA2);
                return true;
            }
            byte[] bArr6 = f۱۱۵۸۵h;
            if (!Arrays.equals(bArr, bArr6)) {
                return false;
            }
            u(byteArrayOutputStream, bVarArr.length);
            for (b bVar2 : bVarArr) {
                String strD2 = d(bVar2.f۱۱۵۶۹a, bVar2.f۱۱۵۷۰b, bArr6);
                Charset charset2 = StandardCharsets.UTF_8;
                u(byteArrayOutputStream, strD2.getBytes(charset2).length);
                TreeMap treeMap = bVar2.f۱۱۵۷۷i;
                u(byteArrayOutputStream, treeMap.size());
                u(byteArrayOutputStream, bVar2.f۱۱۵۷۶h.length);
                t(byteArrayOutputStream, bVar2.f۱۱۵۷۱c, 4);
                byteArrayOutputStream.write(strD2.getBytes(charset2));
                Iterator it2 = treeMap.keySet().iterator();
                while (it2.hasNext()) {
                    u(byteArrayOutputStream, ((Integer) it2.next()).intValue());
                }
                for (int i5 : bVar2.f۱۱۵۷۶h) {
                    u(byteArrayOutputStream, i5);
                }
            }
            return true;
        }
        ArrayList arrayList2 = new ArrayList(3);
        ArrayList arrayList3 = new ArrayList(3);
        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
        try {
            u(byteArrayOutputStream2, bVarArr.length);
            int i6 = 2;
            int i7 = 2;
            for (b bVar3 : bVarArr) {
                t(byteArrayOutputStream2, bVar3.f۱۱۵۷۱c, 4);
                t(byteArrayOutputStream2, bVar3.f۱۱۵۷۲d, 4);
                t(byteArrayOutputStream2, bVar3.f۱۱۵۷۵g, 4);
                String strD3 = d(bVar3.f۱۱۵۶۹a, bVar3.f۱۱۵۷۰b, bArr2);
                Charset charset3 = StandardCharsets.UTF_8;
                int length2 = strD3.getBytes(charset3).length;
                u(byteArrayOutputStream2, length2);
                i7 = i7 + 14 + length2;
                byteArrayOutputStream2.write(strD3.getBytes(charset3));
            }
            byte[] byteArray = byteArrayOutputStream2.toByteArray();
            if (i7 != byteArray.length) {
                throw new IllegalStateException("Expected size " + i7 + ", does not match actual size " + byteArray.length);
            }
            k kVar = new k(1, byteArray, false);
            byteArrayOutputStream2.close();
            arrayList2.add(kVar);
            ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
            int i8 = 0;
            int i9 = 0;
            while (i8 < bVarArr.length) {
                try {
                    b bVar4 = bVarArr[i8];
                    u(byteArrayOutputStream3, i8);
                    u(byteArrayOutputStream3, bVar4.f۱۱۵۷۳e);
                    i9 = i9 + 4 + (bVar4.f۱۱۵۷۳e * 2);
                    int[] iArr = bVar4.f۱۱۵۷۶h;
                    int length3 = iArr.length;
                    int i10 = i3;
                    while (i3 < length3) {
                        int i11 = iArr[i3];
                        u(byteArrayOutputStream3, i11 - i10);
                        i3++;
                        i10 = i11;
                    }
                    i8++;
                    i3 = 0;
                } catch (Throwable th) {
                    try {
                        byteArrayOutputStream3.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                        throw th;
                    }
                }
            }
            byte[] byteArray2 = byteArrayOutputStream3.toByteArray();
            if (i9 != byteArray2.length) {
                throw new IllegalStateException("Expected size " + i9 + ", does not match actual size " + byteArray2.length);
            }
            k kVar2 = new k(3, byteArray2, true);
            byteArrayOutputStream3.close();
            arrayList2.add(kVar2);
            ByteArrayOutputStream byteArrayOutputStream4 = new ByteArrayOutputStream();
            int i12 = 0;
            int i13 = 0;
            while (i12 < bVarArr.length) {
                try {
                    b bVar5 = bVarArr[i12];
                    Iterator it3 = bVar5.f۱۱۵۷۷i.entrySet().iterator();
                    int iIntValue = 0;
                    while (it3.hasNext()) {
                        iIntValue |= ((Integer) ((Map.Entry) it3.next()).getValue()).intValue();
                    }
                    ByteArrayOutputStream byteArrayOutputStream5 = new ByteArrayOutputStream();
                    try {
                        q(byteArrayOutputStream5, bVar5);
                        byte[] byteArray3 = byteArrayOutputStream5.toByteArray();
                        byteArrayOutputStream5.close();
                        ByteArrayOutputStream byteArrayOutputStream6 = new ByteArrayOutputStream();
                        try {
                            r(byteArrayOutputStream6, bVar5);
                            byte[] byteArray4 = byteArrayOutputStream6.toByteArray();
                            byteArrayOutputStream6.close();
                            u(byteArrayOutputStream4, i12);
                            int length4 = byteArray3.length + i6 + byteArray4.length;
                            int i14 = i13 + 6;
                            ArrayList arrayList4 = arrayList3;
                            t(byteArrayOutputStream4, length4, 4);
                            u(byteArrayOutputStream4, iIntValue);
                            byteArrayOutputStream4.write(byteArray3);
                            byteArrayOutputStream4.write(byteArray4);
                            i13 = i14 + length4;
                            i12++;
                            arrayList3 = arrayList4;
                            i6 = 2;
                        } catch (Throwable th3) {
                            try {
                                byteArrayOutputStream6.close();
                                throw th3;
                            } catch (Throwable th4) {
                                th3.addSuppressed(th4);
                                throw th3;
                            }
                        }
                    } catch (Throwable th5) {
                        try {
                            byteArrayOutputStream5.close();
                            throw th5;
                        } catch (Throwable th6) {
                            th5.addSuppressed(th6);
                            throw th5;
                        }
                    }
                } catch (Throwable th7) {
                    try {
                        byteArrayOutputStream4.close();
                        throw th7;
                    } catch (Throwable th8) {
                        th7.addSuppressed(th8);
                        throw th7;
                    }
                }
            }
            ArrayList arrayList5 = arrayList3;
            byte[] byteArray5 = byteArrayOutputStream4.toByteArray();
            if (i13 != byteArray5.length) {
                throw new IllegalStateException("Expected size " + i13 + ", does not match actual size " + byteArray5.length);
            }
            k kVar3 = new k(4, byteArray5, true);
            byteArrayOutputStream4.close();
            arrayList2.add(kVar3);
            long j4 = 4;
            long size2 = j4 + j4 + 4 + ((long) (arrayList2.size() * 16));
            t(byteArrayOutputStream, arrayList2.size(), 4);
            int i15 = 0;
            while (i15 < arrayList2.size()) {
                k kVar4 = (k) arrayList2.get(i15);
                int i16 = kVar4.f۱۱۵۹۷a;
                if (i16 == 1) {
                    j3 = 0;
                } else if (i16 == 2) {
                    j3 = 1;
                } else if (i16 == 3) {
                    j3 = 2;
                } else if (i16 == 4) {
                    j3 = 3;
                } else {
                    if (i16 != 5) {
                        throw null;
                    }
                    j3 = 4;
                }
                t(byteArrayOutputStream, j3, 4);
                t(byteArrayOutputStream, size2, 4);
                boolean z3 = kVar4.f۱۱۵۹۹c;
                byte[] bArr7 = kVar4.f۱۱۵۹۸b;
                if (z3) {
                    long length5 = bArr7.length;
                    byte[] bArrA3 = a(bArr7);
                    arrayList = arrayList5;
                    arrayList.add(bArrA3);
                    t(byteArrayOutputStream, bArrA3.length, 4);
                    t(byteArrayOutputStream, length5, 4);
                    length = bArrA3.length;
                } else {
                    arrayList = arrayList5;
                    arrayList.add(bArr7);
                    t(byteArrayOutputStream, bArr7.length, 4);
                    t(byteArrayOutputStream, 0L, 4);
                    length = bArr7.length;
                }
                size2 += (long) length;
                i15++;
                arrayList5 = arrayList;
            }
            ArrayList arrayList6 = arrayList5;
            for (int i17 = 0; i17 < arrayList6.size(); i17++) {
                byteArrayOutputStream.write((byte[]) arrayList6.get(i17));
            }
            return true;
        } catch (Throwable th9) {
            try {
                byteArrayOutputStream2.close();
                throw th9;
            } catch (Throwable th10) {
                th9.addSuppressed(th10);
                throw th9;
            }
        }
    }

    public static void p(ByteArrayOutputStream byteArrayOutputStream, b bVar, String str) throws IOException {
        Charset charset = StandardCharsets.UTF_8;
        u(byteArrayOutputStream, str.getBytes(charset).length);
        u(byteArrayOutputStream, bVar.f۱۱۵۷۳e);
        t(byteArrayOutputStream, bVar.f۱۱۵۷۴f, 4);
        t(byteArrayOutputStream, bVar.f۱۱۵۷۱c, 4);
        t(byteArrayOutputStream, bVar.f۱۱۵۷۵g, 4);
        byteArrayOutputStream.write(str.getBytes(charset));
    }

    public static void q(ByteArrayOutputStream byteArrayOutputStream, b bVar) throws IOException {
        byte[] bArr = new byte[(((bVar.f۱۱۵۷۵g * 2) + 7) & (-8)) / 8];
        for (Map.Entry entry : bVar.f۱۱۵۷۷i.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            int iIntValue2 = ((Integer) entry.getValue()).intValue();
            if ((iIntValue2 & 2) != 0) {
                int i3 = iIntValue / 8;
                bArr[i3] = (byte) (bArr[i3] | (1 << (iIntValue % 8)));
            }
            if ((iIntValue2 & 4) != 0) {
                int i4 = iIntValue + bVar.f۱۱۵۷۵g;
                int i5 = i4 / 8;
                bArr[i5] = (byte) ((1 << (i4 % 8)) | bArr[i5]);
            }
        }
        byteArrayOutputStream.write(bArr);
    }

    public static void r(ByteArrayOutputStream byteArrayOutputStream, b bVar) throws IOException {
        int i3 = 0;
        for (Map.Entry entry : bVar.f۱۱۵۷۷i.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            if ((((Integer) entry.getValue()).intValue() & 1) != 0) {
                u(byteArrayOutputStream, iIntValue - i3);
                u(byteArrayOutputStream, 0);
                i3 = iIntValue;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0187 A[Catch: all -> 0x019d, TRY_LEAVE, TryCatch #33 {all -> 0x019d, blocks: (B:100:0x017b, B:102:0x0187, B:113:0x01a0, B:114:0x01a5), top: B:267:0x017b }] */
    /* JADX WARN: Code duplicated, block: B:113:0x01a0 A[Catch: all -> 0x019d, TRY_ENTER, TryCatch #33 {all -> 0x019d, blocks: (B:100:0x017b, B:102:0x0187, B:113:0x01a0, B:114:0x01a5), top: B:267:0x017b }] */
    /* JADX WARN: Code duplicated, block: B:121:0x01b0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:122:0x01b2 A[Catch: IllegalStateException -> 0x0196, IOException -> 0x0198, FileNotFoundException -> 0x019b, TRY_LEAVE, TryCatch #30 {FileNotFoundException -> 0x019b, IOException -> 0x0198, IllegalStateException -> 0x0196, blocks: (B:98:0x0173, B:103:0x0191, B:122:0x01b2, B:120:0x01af, B:119:0x01ac), top: B:274:0x0173 }] */
    /* JADX WARN: Code duplicated, block: B:130:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:133:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:136:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:141:0x01ea A[Catch: all -> 0x01f9, TRY_LEAVE, TryCatch #17 {all -> 0x01f9, blocks: (B:139:0x01de, B:141:0x01ea, B:150:0x01fc), top: B:254:0x01de }] */
    /* JADX WARN: Code duplicated, block: B:150:0x01fc A[Catch: all -> 0x01f9, TRY_ENTER, TRY_LEAVE, TryCatch #17 {all -> 0x01f9, blocks: (B:139:0x01de, B:141:0x01ea, B:150:0x01fc), top: B:254:0x01de }] */
    /* JADX WARN: Code duplicated, block: B:162:0x021a  */
    /* JADX WARN: Code duplicated, block: B:166:0x0224  */
    /* JADX WARN: Code duplicated, block: B:167:0x0228  */
    /* JADX WARN: Code duplicated, block: B:175:0x0242 A[Catch: all -> 0x0265, TRY_LEAVE, TryCatch #3 {all -> 0x0265, blocks: (B:172:0x023a, B:173:0x023c, B:175:0x0242), top: B:237:0x023a }] */
    /* JADX WARN: Code duplicated, block: B:215:0x028f  */
    /* JADX WARN: Code duplicated, block: B:218:0x0298  */
    /* JADX WARN: Code duplicated, block: B:223:0x02a5 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:225:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:265:0x00e1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:267:0x017b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:269:0x01d9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:272:0x022c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:274:0x0173 A[EXC_TOP_SPLITTER, PHI: r6
  0x0173: PHI (r6v26 char) = (r6v25 char), (r6v33 char), (r6v30 char) binds: [B:93:0x0169, B:95:0x016d, B:96:0x016f] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:275:0x0102 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:276:0x0247 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:278:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:279:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:280:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x008b  */
    /* JADX WARN: Code duplicated, block: B:32:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:34:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:36:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:38:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:52:0x010c A[Catch: all -> 0x0125, IllegalStateException -> 0x0127, IOException -> 0x0129, TRY_LEAVE, TryCatch #29 {IOException -> 0x0129, IllegalStateException -> 0x0127, blocks: (B:50:0x0102, B:52:0x010c, B:65:0x012b, B:66:0x0130), top: B:275:0x0102, outer: #5 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x012b A[Catch: all -> 0x0125, IllegalStateException -> 0x0127, IOException -> 0x0129, TRY_ENTER, TryCatch #29 {IOException -> 0x0129, IllegalStateException -> 0x0127, blocks: (B:50:0x0102, B:52:0x010c, B:65:0x012b, B:66:0x0130), top: B:275:0x0102, outer: #5 }] */
    /* JADX WARN: Code duplicated, block: B:89:0x015f  */
    /* JADX WARN: Code duplicated, block: B:92:0x0167  */
    /* JADX WARN: Code duplicated, block: B:94:0x016b  */
    /* JADX WARN: Code duplicated, block: B:96:0x016f  */
    /* JADX WARN: Instruction removed from duplicated block: B:30:0x008b, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5, types: [boolean] */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v24 */
    /* JADX WARN: Type inference failed for: r6v27 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v31 */
    /* JADX WARN: Type inference failed for: r6v32 */
    /* JADX WARN: Type inference failed for: r6v34 */
    /* JADX WARN: Type inference failed for: r6v35 */
    /* JADX WARN: Type inference failed for: r6v36 */
    /* JADX WARN: Type inference failed for: r6v37 */
    /* JADX WARN: Type inference failed for: r6v38 */
    /* JADX WARN: Type inference failed for: r6v39 */
    /* JADX WARN: Type inference failed for: r6v40 */
    /* JADX WARN: Type inference failed for: r6v41 */
    /* JADX WARN: Type inference failed for: r6v42 */
    /* JADX WARN: Type inference failed for: r6v43 */
    /* JADX WARN: Type inference failed for: r6v44 */
    /* JADX WARN: Type inference failed for: r6v45 */
    /* JADX WARN: Type inference failed for: r6v46 */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.io.FileInputStream, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    public static void s(Context context, Executor executor, c cVar, boolean z3) throws Throwable {
        int i3;
        File file;
        a aVar;
        byte[] bArr;
        byte[] bArr2;
        ?? A3;
        IOException iOException;
        int i4;
        b[] bVarArrL;
        b[] bVarArr;
        a aVar2;
        c cVar2;
        b[] bVarArr2;
        ?? r6;
        byte[] bArr3;
        int i5;
        ?? r7;
        boolean z4;
        ByteArrayInputStream byteArrayInputStream;
        FileOutputStream fileOutputStream;
        Throwable th;
        byte[] bArr4;
        int i6;
        byte[] bArr5;
        ByteArrayOutputStream byteArrayOutputStream;
        int i7;
        char c3;
        int i8;
        FileInputStream fileInputStreamA;
        boolean zEquals;
        boolean z5;
        Context applicationContext = context.getApplicationContext();
        String packageName = applicationContext.getPackageName();
        ApplicationInfo applicationInfo = applicationContext.getApplicationInfo();
        AssetManager assets = applicationContext.getAssets();
        String name = new File(applicationInfo.sourceDir).getName();
        ?? r11 = 0;
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
            File filesDir = context.getFilesDir();
            ?? r15 = 1;
            if (z3) {
                Log.d("ProfileInstaller", "Installing profile for " + context.getPackageName());
                i3 = Build.VERSION.SDK_INT;
                file = new File(new File("/data/misc/profiles/cur/0", packageName), "primary.prof");
                aVar = new a(assets, executor, cVar, name, file);
                bArr = aVar.f۱۱۵۶۳c;
                if (bArr == null) {
                    aVar.b(3, Integer.valueOf(i3));
                } else {
                    if (file.exists()) {
                        if (!file.canWrite()) {
                            aVar.b(4, null);
                        }
                        if (z4) {
                            r11 = 0;
                        } else {
                            r11 = 0;
                        }
                    } else {
                        file.createNewFile();
                    }
                    aVar.f۱۱۵۶۶f = true;
                    bArr2 = f۱۱۵۷۹b;
                    A3 = aVar.a(assets, "dexopt/baseline.prof");
                    if (A3 != 0) {
                        if (Arrays.equals(bArr2, f(A3, 4))) {
                            throw new IllegalStateException("Invalid magic");
                        }
                        bVarArrL = l(A3, f(A3, 4), aVar.f۱۱۵۶۵e);
                        A3.close();
                        A3 = A3;
                        aVar.f۱۱۵۶۷g = bVarArrL;
                    }
                    bVarArr = aVar.f۱۱۵۶۷g;
                    if (bVarArr != null) {
                        i7 = Build.VERSION.SDK_INT;
                        A3 = 34;
                        if (i7 > 34) {
                            aVar2 = aVar;
                        } else {
                            c3 = 24;
                            if (i7 != 24) {
                                c3 = 25;
                                A3 = 25;
                                c3 = 25;
                                if (i7 != 25) {
                                    switch (i7) {
                                        case 31:
                                        case 32:
                                        case 33:
                                        case 34:
                                            fileInputStreamA = aVar.a(assets, "dexopt/baseline.profm");
                                            if (fileInputStreamA != null) {
                                                zEquals = Arrays.equals(f۱۱۵۸۰c, f(fileInputStreamA, 4));
                                                if (zEquals) {
                                                    throw new IllegalStateException("Invalid magic");
                                                }
                                                aVar.f۱۱۵۶۷g = i(fileInputStreamA, f(fileInputStreamA, 4), bArr, bVarArr);
                                                fileInputStreamA.close();
                                                aVar2 = aVar;
                                                A3 = zEquals;
                                            } else {
                                                if (fileInputStreamA != null) {
                                                    fileInputStreamA.close();
                                                }
                                                aVar2 = null;
                                                A3 = c3;
                                            }
                                            if (aVar2 == null) {
                                                aVar2 = aVar;
                                            }
                                            break;
                                        default:
                                            aVar2 = aVar;
                                            break;
                                    }
                                } else {
                                    fileInputStreamA = aVar.a(assets, "dexopt/baseline.profm");
                                    if (fileInputStreamA != null) {
                                        zEquals = Arrays.equals(f۱۱۵۸۰c, f(fileInputStreamA, 4));
                                        if (zEquals) {
                                            throw new IllegalStateException("Invalid magic");
                                        }
                                        aVar.f۱۱۵۶۷g = i(fileInputStreamA, f(fileInputStreamA, 4), bArr, bVarArr);
                                        fileInputStreamA.close();
                                        aVar2 = aVar;
                                        A3 = zEquals;
                                    } else {
                                        if (fileInputStreamA != null) {
                                            fileInputStreamA.close();
                                        }
                                        aVar2 = null;
                                        A3 = c3;
                                    }
                                    if (aVar2 == null) {
                                        aVar2 = aVar;
                                    }
                                }
                            } else {
                                fileInputStreamA = aVar.a(assets, "dexopt/baseline.profm");
                                if (fileInputStreamA != null) {
                                    zEquals = Arrays.equals(f۱۱۵۸۰c, f(fileInputStreamA, 4));
                                    if (zEquals) {
                                        throw new IllegalStateException("Invalid magic");
                                    }
                                    aVar.f۱۱۵۶۷g = i(fileInputStreamA, f(fileInputStreamA, 4), bArr, bVarArr);
                                    fileInputStreamA.close();
                                    aVar2 = aVar;
                                    A3 = zEquals;
                                } else {
                                    if (fileInputStreamA != null) {
                                        fileInputStreamA.close();
                                    }
                                    aVar2 = null;
                                    A3 = c3;
                                }
                                if (aVar2 == null) {
                                    aVar2 = aVar;
                                }
                            }
                        }
                    } else {
                        aVar2 = aVar;
                    }
                    cVar2 = aVar2.f۱۱۵۶۲b;
                    bVarArr2 = aVar2.f۱۱۵۶۷g;
                    r6 = A3;
                    if (bVarArr2 != null) {
                        bArr5 = aVar2.f۱۱۵۶۳c;
                        r6 = bArr5;
                        if (bArr5 != null) {
                            if (aVar2.f۱۱۵۶۶f) {
                                throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                            }
                            byteArrayOutputStream = new ByteArrayOutputStream();
                            byteArrayOutputStream.write(bArr2);
                            byteArrayOutputStream.write(bArr5);
                            if (o(byteArrayOutputStream, bArr5, bVarArr2)) {
                                aVar2.f۱۱۵۶۸h = byteArrayOutputStream.toByteArray();
                                byteArrayOutputStream.close();
                                aVar2.f۱۱۵۶۷g = null;
                                r6 = bArr5;
                            } else {
                                cVar2.c(5, null);
                                aVar2.f۱۱۵۶۷g = null;
                                byteArrayOutputStream.close();
                                r6 = bArr5;
                            }
                        }
                    }
                    bArr3 = aVar2.f۱۱۵۶۸h;
                    if (bArr3 != null) {
                        if (aVar2.f۱۱۵۶۶f) {
                            throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                        }
                        byteArrayInputStream = new ByteArrayInputStream(bArr3);
                        fileOutputStream = new FileOutputStream(aVar2.f۱۱۵۶۴d);
                        bArr4 = new byte[512];
                        while (true) {
                            i6 = byteArrayInputStream.read(bArr4);
                            if (i6 > 0) {
                                fileOutputStream.write(bArr4, 0, i6);
                            } else {
                                r15 = 1;
                                aVar2.b(1, null);
                                fileOutputStream.close();
                                byteArrayInputStream.close();
                                aVar2.f۱۱۵۶۸h = null;
                                aVar2.f۱۱۵۶۷g = null;
                                z4 = true;
                            }
                            th = th;
                            fileOutputStream.close();
                            throw th;
                        }
                    }
                    z4 = false;
                    r15 = 1;
                    if (z4) {
                        e(packageInfo, filesDir);
                    }
                    if (z4) {
                        r11 = 0;
                    } else {
                        r11 = 0;
                    }
                }
                z4 = false;
                if (z4) {
                    r11 = 0;
                } else {
                    r11 = 0;
                }
            } else {
                File file2 = new File(filesDir, "profileinstaller_profileWrittenFor_lastUpdateTime.dat");
                if (file2.exists()) {
                    try {
                        DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file2));
                        try {
                            long j3 = dataInputStream.readLong();
                            dataInputStream.close();
                            z5 = j3 == packageInfo.lastUpdateTime;
                            if (z5) {
                                cVar.c(2, null);
                            }
                        } catch (Throwable th2) {
                            try {
                                dataInputStream.close();
                                throw th2;
                            } catch (Throwable th3) {
                                th2.addSuppressed(th3);
                                throw th2;
                            }
                        }
                    } catch (IOException unused) {
                        z5 = false;
                    }
                } else {
                    z5 = false;
                }
                if (z5) {
                    Log.d("ProfileInstaller", "Skipping profile installation for " + context.getPackageName());
                } else {
                    Log.d("ProfileInstaller", "Installing profile for " + context.getPackageName());
                    i3 = Build.VERSION.SDK_INT;
                    file = new File(new File("/data/misc/profiles/cur/0", packageName), "primary.prof");
                    aVar = new a(assets, executor, cVar, name, file);
                    bArr = aVar.f۱۱۵۶۳c;
                    if (bArr == null) {
                        aVar.b(3, Integer.valueOf(i3));
                    } else {
                        try {
                            try {
                                if (file.exists()) {
                                    if (!file.canWrite()) {
                                        aVar.b(4, null);
                                    }
                                    if (z4 || !z3) {
                                        r11 = 0;
                                    } else {
                                        r11 = r15;
                                    }
                                } else {
                                    try {
                                        file.createNewFile();
                                    } catch (IOException unused2) {
                                        aVar.b(4, null);
                                        z4 = false;
                                    }
                                }
                                if (A3 != 0) {
                                    try {
                                        if (Arrays.equals(bArr2, f(A3, 4))) {
                                            throw new IllegalStateException("Invalid magic");
                                        }
                                        bVarArrL = l(A3, f(A3, 4), aVar.f۱۱۵۶۵e);
                                        try {
                                            A3.close();
                                            A3 = A3;
                                        } catch (IOException e3) {
                                            IOException iOException2 = e3;
                                            cVar.c(7, iOException2);
                                            A3 = iOException2;
                                        }
                                        aVar.f۱۱۵۶۷g = bVarArrL;
                                    } catch (IOException e4) {
                                        i4 = 7;
                                        cVar.c(7, e4);
                                        try {
                                            A3.close();
                                        } catch (IOException e5) {
                                            iOException = e5;
                                            cVar.c(i4, iOException);
                                            bVarArrL = null;
                                            A3 = A3;
                                            aVar.f۱۱۵۶۷g = bVarArrL;
                                            bVarArr = aVar.f۱۱۵۶۷g;
                                            if (bVarArr != null) {
                                                i7 = Build.VERSION.SDK_INT;
                                                A3 = 34;
                                                if (i7 > 34) {
                                                    aVar2 = aVar;
                                                } else {
                                                    c3 = 24;
                                                    if (i7 != 24) {
                                                        c3 = 25;
                                                        A3 = 25;
                                                        c3 = 25;
                                                        if (i7 != 25) {
                                                            switch (i7) {
                                                                case 31:
                                                                case 32:
                                                                case 33:
                                                                case 34:
                                                                    try {
                                                                        fileInputStreamA = aVar.a(assets, "dexopt/baseline.profm");
                                                                        if (fileInputStreamA != null) {
                                                                            try {
                                                                                zEquals = Arrays.equals(f۱۱۵۸۰c, f(fileInputStreamA, 4));
                                                                                if (zEquals) {
                                                                                    throw new IllegalStateException("Invalid magic");
                                                                                }
                                                                                aVar.f۱۱۵۶۷g = i(fileInputStreamA, f(fileInputStreamA, 4), bArr, bVarArr);
                                                                                fileInputStreamA.close();
                                                                                aVar2 = aVar;
                                                                                A3 = zEquals;
                                                                            } catch (Throwable th4) {
                                                                                try {
                                                                                    fileInputStreamA.close();
                                                                                    throw th4;
                                                                                } catch (Throwable th5) {
                                                                                    th4.addSuppressed(th5);
                                                                                    throw th4;
                                                                                }
                                                                            }
                                                                        } else {
                                                                            if (fileInputStreamA != null) {
                                                                                fileInputStreamA.close();
                                                                            }
                                                                            aVar2 = null;
                                                                            A3 = c3;
                                                                        }
                                                                    } catch (FileNotFoundException e6) {
                                                                        e = e6;
                                                                        i8 = 9;
                                                                        cVar.c(i8, e);
                                                                    } catch (IOException e7) {
                                                                        e = e7;
                                                                        i8 = 7;
                                                                        cVar.c(i8, e);
                                                                    } catch (IllegalStateException e8) {
                                                                        aVar.f۱۱۵۶۷g = null;
                                                                        cVar.c(8, e8);
                                                                    }
                                                                    if (aVar2 == null) {
                                                                        aVar2 = aVar;
                                                                    }
                                                                    break;
                                                                default:
                                                                    aVar2 = aVar;
                                                                    break;
                                                            }
                                                        } else {
                                                            fileInputStreamA = aVar.a(assets, "dexopt/baseline.profm");
                                                            if (fileInputStreamA != null) {
                                                                zEquals = Arrays.equals(f۱۱۵۸۰c, f(fileInputStreamA, 4));
                                                                if (zEquals) {
                                                                    throw new IllegalStateException("Invalid magic");
                                                                }
                                                                aVar.f۱۱۵۶۷g = i(fileInputStreamA, f(fileInputStreamA, 4), bArr, bVarArr);
                                                                fileInputStreamA.close();
                                                                aVar2 = aVar;
                                                                A3 = zEquals;
                                                            } else {
                                                                if (fileInputStreamA != null) {
                                                                    fileInputStreamA.close();
                                                                }
                                                                aVar2 = null;
                                                                A3 = c3;
                                                            }
                                                            if (aVar2 == null) {
                                                                aVar2 = aVar;
                                                            }
                                                        }
                                                    } else {
                                                        fileInputStreamA = aVar.a(assets, "dexopt/baseline.profm");
                                                        if (fileInputStreamA != null) {
                                                            zEquals = Arrays.equals(f۱۱۵۸۰c, f(fileInputStreamA, 4));
                                                            if (zEquals) {
                                                                throw new IllegalStateException("Invalid magic");
                                                            }
                                                            aVar.f۱۱۵۶۷g = i(fileInputStreamA, f(fileInputStreamA, 4), bArr, bVarArr);
                                                            fileInputStreamA.close();
                                                            aVar2 = aVar;
                                                            A3 = zEquals;
                                                        } else {
                                                            if (fileInputStreamA != null) {
                                                                fileInputStreamA.close();
                                                            }
                                                            aVar2 = null;
                                                            A3 = c3;
                                                        }
                                                        if (aVar2 == null) {
                                                            aVar2 = aVar;
                                                        }
                                                    }
                                                }
                                            } else {
                                                aVar2 = aVar;
                                            }
                                            cVar2 = aVar2.f۱۱۵۶۲b;
                                            bVarArr2 = aVar2.f۱۱۵۶۷g;
                                            r6 = A3;
                                            if (bVarArr2 != null) {
                                                bArr5 = aVar2.f۱۱۵۶۳c;
                                                r6 = bArr5;
                                                if (bArr5 != null) {
                                                    if (aVar2.f۱۱۵۶۶f) {
                                                        throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                                                    }
                                                    try {
                                                        byteArrayOutputStream = new ByteArrayOutputStream();
                                                        try {
                                                            byteArrayOutputStream.write(bArr2);
                                                            byteArrayOutputStream.write(bArr5);
                                                            if (o(byteArrayOutputStream, bArr5, bVarArr2)) {
                                                                cVar2.c(5, null);
                                                                aVar2.f۱۱۵۶۷g = null;
                                                                byteArrayOutputStream.close();
                                                                r6 = bArr5;
                                                            } else {
                                                                aVar2.f۱۱۵۶۸h = byteArrayOutputStream.toByteArray();
                                                                byteArrayOutputStream.close();
                                                                aVar2.f۱۱۵۶۷g = null;
                                                                r6 = bArr5;
                                                            }
                                                        } catch (Throwable th6) {
                                                            try {
                                                                byteArrayOutputStream.close();
                                                                throw th6;
                                                            } catch (Throwable th7) {
                                                                th6.addSuppressed(th7);
                                                                throw th6;
                                                            }
                                                        }
                                                    } catch (IOException e9) {
                                                        cVar2.c(7, e9);
                                                    } catch (IllegalStateException e10) {
                                                        cVar2.c(8, e10);
                                                    }
                                                }
                                            }
                                            bArr3 = aVar2.f۱۱۵۶۸h;
                                            if (bArr3 != null) {
                                                z4 = false;
                                                r15 = 1;
                                            } else {
                                                try {
                                                    if (aVar2.f۱۱۵۶۶f) {
                                                        throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                                                    }
                                                    try {
                                                        try {
                                                            byteArrayInputStream = new ByteArrayInputStream(bArr3);
                                                            try {
                                                                fileOutputStream = new FileOutputStream(aVar2.f۱۱۵۶۴d);
                                                                try {
                                                                    try {
                                                                        bArr4 = new byte[512];
                                                                        while (true) {
                                                                            i6 = byteArrayInputStream.read(bArr4);
                                                                            if (i6 > 0) {
                                                                                fileOutputStream.write(bArr4, 0, i6);
                                                                            } else {
                                                                                r15 = 1;
                                                                                try {
                                                                                    aVar2.b(1, null);
                                                                                    fileOutputStream.close();
                                                                                    byteArrayInputStream.close();
                                                                                    aVar2.f۱۱۵۶۸h = null;
                                                                                    aVar2.f۱۱۵۶۷g = null;
                                                                                    z4 = true;
                                                                                } catch (Throwable th8) {
                                                                                    th = th8;
                                                                                }
                                                                            }
                                                                            th = th;
                                                                            try {
                                                                                fileOutputStream.close();
                                                                                throw th;
                                                                            } catch (Throwable th9) {
                                                                                th.addSuppressed(th9);
                                                                                throw th;
                                                                            }
                                                                        }
                                                                    } catch (Throwable th10) {
                                                                        th = th10;
                                                                    }
                                                                } catch (Throwable th11) {
                                                                    th = th11;
                                                                    Throwable th12 = th;
                                                                    try {
                                                                        byteArrayInputStream.close();
                                                                        throw th12;
                                                                    } catch (Throwable th13) {
                                                                        th12.addSuppressed(th13);
                                                                        throw th12;
                                                                    }
                                                                }
                                                            } catch (Throwable th14) {
                                                                th = th14;
                                                            }
                                                        } catch (FileNotFoundException e11) {
                                                            e = e11;
                                                            r6 = 1;
                                                            i5 = 6;
                                                            r7 = r6;
                                                            aVar2.b(i5, e);
                                                            aVar2.f۱۱۵۶۸h = null;
                                                            aVar2.f۱۱۵۶۷g = null;
                                                            z4 = false;
                                                            r15 = r7;
                                                        } catch (IOException e12) {
                                                            e = e12;
                                                            r6 = 1;
                                                            i5 = 7;
                                                            r7 = r6;
                                                            aVar2.b(i5, e);
                                                            aVar2.f۱۱۵۶۸h = null;
                                                            aVar2.f۱۱۵۶۷g = null;
                                                            z4 = false;
                                                            r15 = r7;
                                                        }
                                                    } catch (FileNotFoundException e13) {
                                                        e = e13;
                                                        i5 = 6;
                                                        r7 = r6;
                                                        aVar2.b(i5, e);
                                                        aVar2.f۱۱۵۶۸h = null;
                                                        aVar2.f۱۱۵۶۷g = null;
                                                        z4 = false;
                                                        r15 = r7;
                                                    } catch (IOException e14) {
                                                        e = e14;
                                                        i5 = 7;
                                                        r7 = r6;
                                                        aVar2.b(i5, e);
                                                        aVar2.f۱۱۵۶۸h = null;
                                                        aVar2.f۱۱۵۶۷g = null;
                                                        z4 = false;
                                                        r15 = r7;
                                                    }
                                                } catch (Throwable th15) {
                                                    aVar2.f۱۱۵۶۸h = null;
                                                    aVar2.f۱۱۵۶۷g = null;
                                                    throw th15;
                                                }
                                            }
                                            if (z4) {
                                                e(packageInfo, filesDir);
                                            }
                                            if (z4) {
                                                r11 = 0;
                                            } else {
                                                r11 = 0;
                                            }
                                            j.c(context, r11);
                                        }
                                        bVarArrL = null;
                                        A3 = A3;
                                    } catch (IllegalStateException e15) {
                                        try {
                                            cVar.c(8, e15);
                                            try {
                                                A3.close();
                                            } catch (IOException e16) {
                                                iOException = e16;
                                                i4 = 7;
                                                cVar.c(i4, iOException);
                                                bVarArrL = null;
                                                A3 = A3;
                                                aVar.f۱۱۵۶۷g = bVarArrL;
                                                bVarArr = aVar.f۱۱۵۶۷g;
                                                if (bVarArr != null) {
                                                    i7 = Build.VERSION.SDK_INT;
                                                    A3 = 34;
                                                    if (i7 > 34) {
                                                        aVar2 = aVar;
                                                    } else {
                                                        c3 = 24;
                                                        if (i7 != 24) {
                                                            c3 = 25;
                                                            A3 = 25;
                                                            c3 = 25;
                                                            if (i7 != 25) {
                                                                switch (i7) {
                                                                    case 31:
                                                                    case 32:
                                                                    case 33:
                                                                    case 34:
                                                                        fileInputStreamA = aVar.a(assets, "dexopt/baseline.profm");
                                                                        if (fileInputStreamA != null) {
                                                                            zEquals = Arrays.equals(f۱۱۵۸۰c, f(fileInputStreamA, 4));
                                                                            if (zEquals) {
                                                                                throw new IllegalStateException("Invalid magic");
                                                                            }
                                                                            aVar.f۱۱۵۶۷g = i(fileInputStreamA, f(fileInputStreamA, 4), bArr, bVarArr);
                                                                            fileInputStreamA.close();
                                                                            aVar2 = aVar;
                                                                            A3 = zEquals;
                                                                        } else {
                                                                            if (fileInputStreamA != null) {
                                                                                fileInputStreamA.close();
                                                                            }
                                                                            aVar2 = null;
                                                                            A3 = c3;
                                                                        }
                                                                        if (aVar2 == null) {
                                                                            aVar2 = aVar;
                                                                        }
                                                                        break;
                                                                    default:
                                                                        aVar2 = aVar;
                                                                        break;
                                                                }
                                                            } else {
                                                                fileInputStreamA = aVar.a(assets, "dexopt/baseline.profm");
                                                                if (fileInputStreamA != null) {
                                                                    zEquals = Arrays.equals(f۱۱۵۸۰c, f(fileInputStreamA, 4));
                                                                    if (zEquals) {
                                                                        throw new IllegalStateException("Invalid magic");
                                                                    }
                                                                    aVar.f۱۱۵۶۷g = i(fileInputStreamA, f(fileInputStreamA, 4), bArr, bVarArr);
                                                                    fileInputStreamA.close();
                                                                    aVar2 = aVar;
                                                                    A3 = zEquals;
                                                                } else {
                                                                    if (fileInputStreamA != null) {
                                                                        fileInputStreamA.close();
                                                                    }
                                                                    aVar2 = null;
                                                                    A3 = c3;
                                                                }
                                                                if (aVar2 == null) {
                                                                    aVar2 = aVar;
                                                                }
                                                            }
                                                        } else {
                                                            fileInputStreamA = aVar.a(assets, "dexopt/baseline.profm");
                                                            if (fileInputStreamA != null) {
                                                                zEquals = Arrays.equals(f۱۱۵۸۰c, f(fileInputStreamA, 4));
                                                                if (zEquals) {
                                                                    throw new IllegalStateException("Invalid magic");
                                                                }
                                                                aVar.f۱۱۵۶۷g = i(fileInputStreamA, f(fileInputStreamA, 4), bArr, bVarArr);
                                                                fileInputStreamA.close();
                                                                aVar2 = aVar;
                                                                A3 = zEquals;
                                                            } else {
                                                                if (fileInputStreamA != null) {
                                                                    fileInputStreamA.close();
                                                                }
                                                                aVar2 = null;
                                                                A3 = c3;
                                                            }
                                                            if (aVar2 == null) {
                                                                aVar2 = aVar;
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    aVar2 = aVar;
                                                }
                                                cVar2 = aVar2.f۱۱۵۶۲b;
                                                bVarArr2 = aVar2.f۱۱۵۶۷g;
                                                r6 = A3;
                                                if (bVarArr2 != null) {
                                                    bArr5 = aVar2.f۱۱۵۶۳c;
                                                    r6 = bArr5;
                                                    if (bArr5 != null) {
                                                        if (aVar2.f۱۱۵۶۶f) {
                                                            throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                                                        }
                                                        byteArrayOutputStream = new ByteArrayOutputStream();
                                                        byteArrayOutputStream.write(bArr2);
                                                        byteArrayOutputStream.write(bArr5);
                                                        if (o(byteArrayOutputStream, bArr5, bVarArr2)) {
                                                            cVar2.c(5, null);
                                                            aVar2.f۱۱۵۶۷g = null;
                                                            byteArrayOutputStream.close();
                                                            r6 = bArr5;
                                                        } else {
                                                            aVar2.f۱۱۵۶۸h = byteArrayOutputStream.toByteArray();
                                                            byteArrayOutputStream.close();
                                                            aVar2.f۱۱۵۶۷g = null;
                                                            r6 = bArr5;
                                                        }
                                                    }
                                                }
                                                bArr3 = aVar2.f۱۱۵۶۸h;
                                                if (bArr3 != null) {
                                                    if (aVar2.f۱۱۵۶۶f) {
                                                        throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                                                    }
                                                    byteArrayInputStream = new ByteArrayInputStream(bArr3);
                                                    fileOutputStream = new FileOutputStream(aVar2.f۱۱۵۶۴d);
                                                    bArr4 = new byte[512];
                                                    while (true) {
                                                        i6 = byteArrayInputStream.read(bArr4);
                                                        if (i6 > 0) {
                                                            fileOutputStream.write(bArr4, 0, i6);
                                                        } else {
                                                            r15 = 1;
                                                            aVar2.b(1, null);
                                                            fileOutputStream.close();
                                                            byteArrayInputStream.close();
                                                            aVar2.f۱۱۵۶۸h = null;
                                                            aVar2.f۱۱۵۶۷g = null;
                                                            z4 = true;
                                                        }
                                                        th = th;
                                                        fileOutputStream.close();
                                                        throw th;
                                                    }
                                                }
                                                z4 = false;
                                                r15 = 1;
                                                if (z4) {
                                                    e(packageInfo, filesDir);
                                                }
                                                if (z4) {
                                                    r11 = 0;
                                                } else {
                                                    r11 = 0;
                                                }
                                                j.c(context, r11);
                                            }
                                            bVarArrL = null;
                                            A3 = A3;
                                        } catch (Throwable th16) {
                                            th = th16;
                                            Throwable th17 = th;
                                            try {
                                                A3.close();
                                                throw th17;
                                            } catch (IOException e17) {
                                                cVar.c(7, e17);
                                                throw th17;
                                            }
                                        }
                                    }
                                }
                                bVarArr = aVar.f۱۱۵۶۷g;
                                if (bVarArr != null) {
                                    i7 = Build.VERSION.SDK_INT;
                                    A3 = 34;
                                    if (i7 > 34) {
                                        aVar2 = aVar;
                                    } else {
                                        c3 = 24;
                                        if (i7 != 24) {
                                            c3 = 25;
                                            A3 = 25;
                                            c3 = 25;
                                            if (i7 != 25) {
                                                switch (i7) {
                                                    case 31:
                                                    case 32:
                                                    case 33:
                                                    case 34:
                                                        fileInputStreamA = aVar.a(assets, "dexopt/baseline.profm");
                                                        if (fileInputStreamA != null) {
                                                            zEquals = Arrays.equals(f۱۱۵۸۰c, f(fileInputStreamA, 4));
                                                            if (zEquals) {
                                                                throw new IllegalStateException("Invalid magic");
                                                            }
                                                            aVar.f۱۱۵۶۷g = i(fileInputStreamA, f(fileInputStreamA, 4), bArr, bVarArr);
                                                            fileInputStreamA.close();
                                                            aVar2 = aVar;
                                                            A3 = zEquals;
                                                        } else {
                                                            if (fileInputStreamA != null) {
                                                                fileInputStreamA.close();
                                                            }
                                                            aVar2 = null;
                                                            A3 = c3;
                                                        }
                                                        if (aVar2 == null) {
                                                            aVar2 = aVar;
                                                        }
                                                        break;
                                                    default:
                                                        aVar2 = aVar;
                                                        break;
                                                }
                                            } else {
                                                fileInputStreamA = aVar.a(assets, "dexopt/baseline.profm");
                                                if (fileInputStreamA != null) {
                                                    zEquals = Arrays.equals(f۱۱۵۸۰c, f(fileInputStreamA, 4));
                                                    if (zEquals) {
                                                        throw new IllegalStateException("Invalid magic");
                                                    }
                                                    aVar.f۱۱۵۶۷g = i(fileInputStreamA, f(fileInputStreamA, 4), bArr, bVarArr);
                                                    fileInputStreamA.close();
                                                    aVar2 = aVar;
                                                    A3 = zEquals;
                                                } else {
                                                    if (fileInputStreamA != null) {
                                                        fileInputStreamA.close();
                                                    }
                                                    aVar2 = null;
                                                    A3 = c3;
                                                }
                                                if (aVar2 == null) {
                                                    aVar2 = aVar;
                                                }
                                            }
                                        } else {
                                            fileInputStreamA = aVar.a(assets, "dexopt/baseline.profm");
                                            if (fileInputStreamA != null) {
                                                zEquals = Arrays.equals(f۱۱۵۸۰c, f(fileInputStreamA, 4));
                                                if (zEquals) {
                                                    throw new IllegalStateException("Invalid magic");
                                                }
                                                aVar.f۱۱۵۶۷g = i(fileInputStreamA, f(fileInputStreamA, 4), bArr, bVarArr);
                                                fileInputStreamA.close();
                                                aVar2 = aVar;
                                                A3 = zEquals;
                                            } else {
                                                if (fileInputStreamA != null) {
                                                    fileInputStreamA.close();
                                                }
                                                aVar2 = null;
                                                A3 = c3;
                                            }
                                            if (aVar2 == null) {
                                                aVar2 = aVar;
                                            }
                                        }
                                    }
                                } else {
                                    aVar2 = aVar;
                                }
                                cVar2 = aVar2.f۱۱۵۶۲b;
                                bVarArr2 = aVar2.f۱۱۵۶۷g;
                                r6 = A3;
                                if (bVarArr2 != null) {
                                    bArr5 = aVar2.f۱۱۵۶۳c;
                                    r6 = bArr5;
                                    if (bArr5 != null) {
                                        if (aVar2.f۱۱۵۶۶f) {
                                            throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                                        }
                                        byteArrayOutputStream = new ByteArrayOutputStream();
                                        byteArrayOutputStream.write(bArr2);
                                        byteArrayOutputStream.write(bArr5);
                                        if (o(byteArrayOutputStream, bArr5, bVarArr2)) {
                                            cVar2.c(5, null);
                                            aVar2.f۱۱۵۶۷g = null;
                                            byteArrayOutputStream.close();
                                            r6 = bArr5;
                                        } else {
                                            aVar2.f۱۱۵۶۸h = byteArrayOutputStream.toByteArray();
                                            byteArrayOutputStream.close();
                                            aVar2.f۱۱۵۶۷g = null;
                                            r6 = bArr5;
                                        }
                                    }
                                }
                                bArr3 = aVar2.f۱۱۵۶۸h;
                                if (bArr3 != null) {
                                    if (aVar2.f۱۱۵۶۶f) {
                                        throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                                    }
                                    byteArrayInputStream = new ByteArrayInputStream(bArr3);
                                    fileOutputStream = new FileOutputStream(aVar2.f۱۱۵۶۴d);
                                    bArr4 = new byte[512];
                                    while (true) {
                                        i6 = byteArrayInputStream.read(bArr4);
                                        if (i6 > 0) {
                                            fileOutputStream.write(bArr4, 0, i6);
                                        } else {
                                            r15 = 1;
                                            aVar2.b(1, null);
                                            fileOutputStream.close();
                                            byteArrayInputStream.close();
                                            aVar2.f۱۱۵۶۸h = null;
                                            aVar2.f۱۱۵۶۷g = null;
                                            z4 = true;
                                        }
                                        th = th;
                                        fileOutputStream.close();
                                        throw th;
                                    }
                                }
                                z4 = false;
                                r15 = 1;
                                if (z4) {
                                    e(packageInfo, filesDir);
                                }
                                if (z4) {
                                    r11 = 0;
                                } else {
                                    r11 = 0;
                                }
                            } catch (Throwable th18) {
                                th = th18;
                            }
                            A3 = aVar.a(assets, "dexopt/baseline.prof");
                        } catch (FileNotFoundException e18) {
                            cVar.c(6, e18);
                            A3 = 0;
                        } catch (IOException e19) {
                            cVar.c(7, e19);
                            A3 = 0;
                        }
                        aVar.f۱۱۵۶۶f = true;
                        bArr2 = f۱۱۵۷۹b;
                    }
                    z4 = false;
                    if (z4) {
                        r11 = 0;
                    } else {
                        r11 = 0;
                    }
                }
            }
            j.c(context, r11);
        } catch (PackageManager.NameNotFoundException e20) {
            cVar.c(7, e20);
            j.c(context, false);
        }
    }

    public static void t(ByteArrayOutputStream byteArrayOutputStream, long j3, int i3) throws IOException {
        byte[] bArr = new byte[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            bArr[i4] = (byte) ((j3 >> (i4 * 8)) & 255);
        }
        byteArrayOutputStream.write(bArr);
    }

    public static void u(ByteArrayOutputStream byteArrayOutputStream, int i3) throws IOException {
        t(byteArrayOutputStream, i3, 2);
    }
}
