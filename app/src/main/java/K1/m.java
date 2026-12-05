package K1;

import I1.AbstractC۰۳۲۴z0;
import I1.C1;
import Z1.H;
import com.alan.ripdpi.core.AlanNativeSocket;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import javax.net.SocketFactory;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m f۴۳۳۸a = new m();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f۴۳۳۹b = {33, 35, 36, 37, 38, 42, 43, 45, 46, 51, 59, 61, 63, 64, 66, 71, 75, 78, 81, 87, 90, 94, 97, 109, 113, 120, 122, 126};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final byte[] f۴۳۴۰c = {22, 3, 1, 0, 0, 22, 3, 4, 0, 0};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final byte[] f۴۳۴۱d = {22, 3, 1, 0, 0, 22, 3, 2, 0, 0, 22, 3, 3, 0, 0, 22, 3, 4, 0, 0};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int[] f۴۳۴۲e = {769, 771, 771, 769, 771, 771, 769, 771};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int[] f۴۳۴۳f = {769, 771, 769, 771, 771};

    public static final JSONObject a(String str) {
        SSLSocket sSLSocket;
        Socket socket;
        String path;
        ConcurrentHashMap concurrentHashMap = k.f۴۳۰۶p;
        try {
            URL url = new URL(str);
            String host = url.getHost();
            int port = url.getPort() > 0 ? url.getPort() : 443;
            String query = url.getQuery();
            if (query == null || query.length() == 0) {
                path = url.getPath();
            } else {
                path = url.getPath() + "?" + url.getQuery();
            }
            socket = new Socket();
            try {
                socket.bind(new InetSocketAddress(0));
            } catch (Throwable unused) {
            }
            try {
                AbstractC۰۳۲۴z0 r5 = AbstractC۰۳۲۴z0.f۳۹۷۷F;
                C1.j0(socket);
                socket.connect(new InetSocketAddress(host, port), 2000);
                socket.setSoTimeout(2000);
                SocketFactory socketFactory = SSLSocketFactory.getDefault();
                p۰۴۵m2.j.d(socketFactory, "null cannot be cast to non-null type javax.net.ssl.SSLSocketFactory");
                Socket socketCreateSocket = ((SSLSocketFactory) socketFactory).createSocket(socket, host, port, true);
                p۰۴۵m2.j.d(socketCreateSocket, "null cannot be cast to non-null type javax.net.ssl.SSLSocket");
                sSLSocket = (SSLSocket) socketCreateSocket;
                try {
                    sSLSocket.setSoTimeout(2000);
                    sSLSocket.startHandshake();
                    OutputStream outputStream = sSLSocket.getOutputStream();
                    byte[] bytes = ("GET " + path + " HTTP/1.1\r\nHost: " + host + "\r\nAccept: application/dns-json\r\nConnection: close\r\n\r\n").getBytes(p۰۷۱u2.a.f۱۱۶۰۱b);
                    p۰۴۵m2.j.e(bytes, "getBytes(...)");
                    outputStream.write(bytes);
                    outputStream.flush();
                    InputStream inputStream = sSLSocket.getInputStream();
                    p۰۴۵m2.j.e(inputStream, "getInputStream(...)");
                    String strH = h(inputStream);
                    if (strH != null) {
                        JSONObject jSONObject = new JSONObject(strH);
                        try {
                            sSLSocket.close();
                        } catch (Throwable unused2) {
                        }
                        try {
                            socket.close();
                        } catch (Throwable unused3) {
                        }
                        return jSONObject;
                    }
                    try {
                        sSLSocket.close();
                    } catch (Throwable unused4) {
                    }
                } catch (Throwable unused5) {
                    if (sSLSocket != null) {
                        try {
                            sSLSocket.close();
                        } catch (Throwable unused6) {
                        }
                    }
                    if (socket == null) {
                        return null;
                    }
                }
            } catch (Throwable unused7) {
                sSLSocket = null;
            }
        } catch (Throwable unused8) {
            sSLSocket = null;
            socket = null;
        }
        try {
            socket.close();
            return null;
        } catch (Throwable unused9) {
            return null;
        }
    }

    public static final void b(byte[] bArr) {
        ConcurrentHashMap concurrentHashMap = k.f۴۳۰۶p;
        if (bArr.length == 32768) {
            ConcurrentLinkedQueue concurrentLinkedQueue = k.f۴۳۰۷q;
            if (concurrentLinkedQueue.size() < 24) {
                concurrentLinkedQueue.offer(bArr);
            }
        }
    }

    public static byte[] c(String str) {
        byte b3;
        int iHashCode = str.hashCode();
        if (iHashCode != 685769199) {
            if (iHashCode != 1546015278) {
                if (iHashCode == 1603273580 && str.equals("4xzero")) {
                    byte[] bArrCopyOf = Arrays.copyOf(f۴۳۴۱d, 20);
                    p۰۴۵m2.j.e(bArrCopyOf, "copyOf(...)");
                    return bArrCopyOf;
                }
            } else if (str.equals("2xzero")) {
                byte[] bArrCopyOf2 = Arrays.copyOf(f۴۳۴۰c, 10);
                p۰۴۵m2.j.e(bArrCopyOf2, "copyOf(...)");
                return bArrCopyOf2;
            }
        } else if (str.equals("zero0304")) {
            p2.d.f۹۹۹۵h.getClass();
            int iNextInt = p2.d.f۹۹۹۶i.d().nextInt(3);
            if (iNextInt != 0) {
                b3 = iNextInt != 1 ? (byte) 4 : (byte) 3;
            } else {
                b3 = 1;
            }
            return new byte[]{22, 3, b3, 0, 0};
        }
        return new byte[0];
    }

    public static boolean d(String str) {
        p۰۴۵m2.j.f(str, "ip");
        String string = p۰۷۱u2.g.d0(str).toString();
        return string.length() == 0 || p۰۷۱u2.n.u(string, "10.10.34.", false) || p۰۷۱u2.n.u(string, "10.10.", false) || string.equals("0.0.0.0") || p۰۷۱u2.n.u(string, "127.", false) || p۰۷۱u2.n.u(string, "198.18.", false) || string.equals("::") || string.equals("::1");
    }

    public static byte[] e(List list) throws IOException {
        Iterator it = list.iterator();
        int length = 0;
        while (it.hasNext()) {
            length += ((byte[]) it.next()).length;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(length);
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            byteArrayOutputStream.write((byte[]) it2.next());
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        p۰۴۵m2.j.e(byteArray, "toByteArray(...)");
        return byteArray;
    }

    public static byte[] f(int i3, byte[] bArr, int i4, int i5) {
        byte[] bArr2 = new byte[i5 + 5];
        bArr2[0] = (byte) 22;
        bArr2[1] = (byte) ((i3 >>> 8) & 255);
        bArr2[2] = (byte) (i3 & 255);
        bArr2[3] = (byte) ((i5 >>> 8) & 255);
        bArr2[4] = (byte) (i5 & 255);
        if (i5 > 0) {
            System.arraycopy(bArr, i4, bArr2, 5, i5);
        }
        return bArr2;
    }

    public static String g(InputStream inputStream) throws IOException {
        StringBuilder sb = new StringBuilder();
        do {
            int i3 = inputStream.read();
            if (i3 < 0) {
                if (sb.length() == 0) {
                    return null;
                }
                return sb.toString();
            }
            if (i3 == 10) {
                return sb.toString();
            }
            if (i3 != 13) {
                sb.append((char) i3);
            }
        } while (sb.length() <= 8192);
        return null;
    }

    public static String h(InputStream inputStream) throws IOException {
        String str;
        Integer numW;
        int iIntValue;
        int iIntValue2;
        Integer numV;
        String strG;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i3 = 0;
        do {
            int i4 = inputStream.read();
            if (i4 < 0) {
                return null;
            }
            byteArrayOutputStream.write(i4);
            if ((i4 == 13 && (i3 == 0 || i3 == 2)) || (i4 == 10 && (i3 == 1 || i3 == 3))) {
                i3++;
            } else {
                i3 = i4 == 13 ? 1 : 0;
            }
            if (i3 == 4) {
                String string = byteArrayOutputStream.toString(p۰۷۱u2.a.f۱۱۶۰۲c.name());
                p۰۴۵m2.j.e(string, "toString(...)");
                List listT = p۰۷۱u2.g.T(string, new String[]{"\r\n"});
                String str2 = (String) Z1.n.f0(listT);
                if (str2 == null || (str = (String) Z1.n.g0(1, p۰۷۱u2.g.T(str2, new String[]{" "}))) == null || (numW = p۰۷۱u2.n.w(str)) == null || 200 > (iIntValue = numW.intValue()) || iIntValue >= 300) {
                    return null;
                }
                Iterator it = Z1.n.c0(1, listT).iterator();
                boolean z3 = false;
                loop1: while (true) {
                    iIntValue2 = -1;
                    while (true) {
                        if (!it.hasNext()) {
                            break loop1;
                        }
                        String str3 = (String) it.next();
                        int iE = p۰۷۱u2.g.E(str3, ':', 0, false, 6);
                        if (iE > 0) {
                            String strSubstring = str3.substring(0, iE);
                            p۰۴۵m2.j.e(strSubstring, "substring(...)");
                            String string2 = p۰۷۱u2.g.d0(strSubstring).toString();
                            Locale locale = Locale.ROOT;
                            String lowerCase = string2.toLowerCase(locale);
                            p۰۴۵m2.j.e(lowerCase, "toLowerCase(...)");
                            String strSubstring2 = str3.substring(iE + 1);
                            p۰۴۵m2.j.e(strSubstring2, "substring(...)");
                            String string3 = p۰۷۱u2.g.d0(strSubstring2).toString();
                            if (lowerCase.equals("content-length")) {
                                Integer numW2 = p۰۷۱u2.n.w(string3);
                                if (numW2 != null) {
                                    iIntValue2 = numW2.intValue();
                                }
                            } else if (lowerCase.equals("transfer-encoding")) {
                                String lowerCase2 = string3.toLowerCase(locale);
                                p۰۴۵m2.j.e(lowerCase2, "toLowerCase(...)");
                                if (p۰۷۱u2.g.y(lowerCase2, "chunked", false)) {
                                    z3 = true;
                                }
                            }
                        }
                    }
                }
                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                byte[] bArr = new byte[8192];
                if (!z3) {
                    if (iIntValue2 < 0) {
                        while (true) {
                            int i5 = inputStream.read(bArr);
                            if (i5 < 0) {
                                break;
                            }
                            byteArrayOutputStream2.write(bArr, 0, i5);
                        }
                    } else {
                        while (iIntValue2 > 0) {
                            int i6 = inputStream.read(bArr, 0, Math.min(8192, iIntValue2));
                            if (i6 < 0) {
                                break;
                            }
                            byteArrayOutputStream2.write(bArr, 0, i6);
                            iIntValue2 -= i6;
                        }
                    }
                } else {
                    while (true) {
                        String strG2 = g(inputStream);
                        if (strG2 == null || (numV = p۰۷۱u2.n.v(16, (String) p۰۷۱u2.g.T(p۰۷۱u2.g.d0(strG2).toString(), new String[]{";"}).get(0))) == null) {
                            return null;
                        }
                        int iIntValue3 = numV.intValue();
                        if (iIntValue3 == 0) {
                            do {
                                strG = g(inputStream);
                                if (strG == null) {
                                    break;
                                }
                            } while (strG.length() != 0);
                        } else {
                            while (iIntValue3 > 0) {
                                int i7 = inputStream.read(bArr, 0, Math.min(8192, iIntValue3));
                                if (i7 < 0) {
                                    return null;
                                }
                                byteArrayOutputStream2.write(bArr, 0, i7);
                                iIntValue3 -= i7;
                            }
                            inputStream.read();
                            inputStream.read();
                        }
                    }
                }
                return byteArrayOutputStream2.toString(p۰۷۱u2.a.f۱۱۶۰۰a.name());
            }
        } while (byteArrayOutputStream.size() <= 16384);
        return null;
    }

    public static ArrayList i(byte[] bArr, List list, int i3, int[] iArr) {
        p۰۴۵m2.j.f(iArr, "alternatingVersions");
        ArrayList arrayList = new ArrayList(list.size() + 1);
        int length = bArr.length;
        Iterator it = list.iterator();
        int i4 = 0;
        int i5 = 0;
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            if (i4 >= length) {
                break;
            }
            int iMin = Math.min(Math.max(1, iIntValue), length - i4);
            arrayList.add(f((iArr.length == 0) ^ true ? iArr[i5 % iArr.length] : i3, bArr, i4, iMin));
            i4 += iMin;
            i5++;
        }
        if (i4 < length) {
            if (!(iArr.length == 0)) {
                i3 = iArr[i5 % iArr.length];
            }
            arrayList.add(f(i3, bArr, i4, length - i4));
        }
        return arrayList;
    }

    public static byte[] j(int i3, byte[] bArr) {
        if (bArr.length < 5 || (bArr[0] & 255) != 22) {
            return bArr;
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        p۰۴۵m2.j.e(bArrCopyOf, "copyOf(...)");
        bArrCopyOf[1] = (byte) ((i3 >>> 8) & 255);
        bArrCopyOf[2] = (byte) (i3 & 255);
        return bArrCopyOf;
    }

    public static int k(m mVar, Socket socket, OutputStream outputStream, int i3, byte[] bArr, int i4, int i5) throws IOException {
        int iSendOob;
        mVar.getClass();
        p۰۴۵m2.j.f(bArr, "chunk");
        if (i5 <= 0) {
            return 0;
        }
        byte[] bArr2 = f۴۳۳۹b;
        p2.d.f۹۹۹۵h.getClass();
        int i6 = bArr2[p2.d.f۹۹۹۶i.d().nextInt(28)] & 255;
        if (i3 >= 0 && (iSendOob = AlanNativeSocket.sendOob(i3, bArr, i4, i5, (byte) i6)) > 0) {
            return iSendOob;
        }
        outputStream.write(bArr, i4, i5);
        outputStream.flush();
        try {
            socket.sendUrgentData(i6);
            i5++;
        } catch (Throwable unused) {
        }
        return i5;
    }

    public static void l(OutputStream outputStream, byte[] bArr, int i3, int i4, int i5, int i6) throws IOException {
        int iC;
        int iC2;
        if (i3 <= 32) {
            outputStream.write(bArr, 0, i3);
            outputStream.flush();
            return;
        }
        int i7 = 0;
        int i8 = 0;
        for (int i9 : i4 != 2 ? i4 != 3 ? new int[]{37, 97} : new int[]{29, 71, 163} : new int[]{19, 53, 127}) {
            if (i7 >= i3) {
                break;
            }
            if (i6 > 0) {
                p2.d.f۹۹۹۵h.getClass();
                iC2 = p2.d.f۹۹۹۶i.c(-4, 7);
            } else {
                iC2 = 0;
            }
            int iS = X.k.s(i9 + iC2, 8, i3 - i7);
            outputStream.write(bArr, i7, iS);
            outputStream.flush();
            i7 += iS;
            if (i8 < 2 && i7 < i3) {
                try {
                    Thread.sleep(0L, 500000);
                } catch (Throwable unused) {
                }
            }
            i8++;
        }
        int iS2 = X.k.s(i5 * 2, 220, 920);
        while (i7 < i3) {
            int iMin = Math.min(32, i6);
            if (iMin > 0) {
                p2.d.f۹۹۹۵h.getClass();
                iC = p2.d.f۹۹۹۶i.c(-iMin, iMin + 1);
            } else {
                iC = 0;
            }
            int iS3 = X.k.s(iC + iS2, 140, i3 - i7);
            outputStream.write(bArr, i7, iS3);
            outputStream.flush();
            i7 += iS3;
        }
    }

    public static int n(OutputStream outputStream, byte[] bArr, int i3, int i4, int i5, int i6, int i7) throws IOException {
        int iC;
        long jC;
        if (i3 <= 0) {
            return 0;
        }
        int iMax = Math.max(1, i4);
        int iMax2 = Math.max(iMax, i5);
        int i8 = 0;
        while (i8 < i3) {
            if (iMax2 > iMax) {
                p2.d.f۹۹۹۵h.getClass();
                iC = p2.d.f۹۹۹۶i.c(iMax, iMax2 + 1);
            } else {
                iC = iMax;
            }
            int iMin = Math.min(iC, i3 - i8);
            outputStream.write(bArr, i8, iMin);
            outputStream.flush();
            i8 += iMin;
            if (i8 < i3 && i7 > 0) {
                if (i7 > i6) {
                    p2.d.f۹۹۹۵h.getClass();
                    jC = p2.d.f۹۹۹۶i.c(Math.max(0, i6), i7 + 1);
                } else {
                    jC = i6;
                }
                if (jC > 0) {
                    try {
                        Thread.sleep(jC);
                    } catch (InterruptedException unused) {
                    }
                } else {
                    continue;
                }
            }
        }
        return i3;
    }

    public static int s(int i3, byte[] bArr) {
        return (bArr[i3 + 1] & 255) | ((bArr[i3] & 255) << 8);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0037  */
    /* JADX WARN: Code duplicated, block: B:14:0x003a  */
    /* JADX WARN: Code duplicated, block: B:165:0x042d A[LOOP:2: B:163:0x0427->B:165:0x042d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:182:0x0469  */
    /* JADX WARN: Code duplicated, block: B:183:0x046a A[Catch: all -> 0x04af, TryCatch #11 {all -> 0x04af, blocks: (B:180:0x045e, B:183:0x046a, B:186:0x0476, B:189:0x0482, B:190:0x048b, B:192:0x048f), top: B:378:0x045e }] */
    /* JADX WARN: Code duplicated, block: B:192:0x048f A[Catch: all -> 0x04af, TRY_LEAVE, TryCatch #11 {all -> 0x04af, blocks: (B:180:0x045e, B:183:0x046a, B:186:0x0476, B:189:0x0482, B:190:0x048b, B:192:0x048f), top: B:378:0x045e }] */
    /* JADX WARN: Code duplicated, block: B:211:0x04c6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:212:0x04c8  */
    /* JADX WARN: Multi-variable type inference failed */
    public Y1.g m(Socket socket, OutputStream outputStream, int i3, byte[] bArr, f fVar, int i4, int i5) throws IOException {
        l lVar;
        int iMin;
        int iMin2;
        int iMin3;
        int iMin4;
        byte[] bArrJ;
        Integer numValueOf;
        int iC;
        int length;
        int iMax;
        Iterator it;
        int iIntValue;
        int i6;
        int length2;
        int i7;
        int i8;
        int iS;
        int i9;
        int i10;
        int iMin5;
        int iS2;
        int i11;
        Integer numValueOf2;
        List listS;
        int length3;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        boolean z3;
        l lVar2;
        int i26;
        l lVar3;
        String str = fVar.f۴۲۷۲c;
        if (p۰۴۵m2.j.a(str, "DIRECT") || bArr.length < 16) {
            outputStream.write(bArr);
            outputStream.flush();
            return new Y1.g(Integer.valueOf(bArr.length), A.k.e(bArr.length, "TLS-Direct | ", "B"));
        }
        int i27 = fVar.f۴۲۷۵f;
        int i28 = 772;
        if (i27 == 772) {
            p2.d.f۹۹۹۵h.getClass();
            int iNextInt = p2.d.f۹۹۹۶i.d().nextInt(3);
            if (iNextInt == 0) {
                i28 = 769;
            } else if (iNextInt == 1) {
                i28 = 771;
            }
        } else {
            p2.d.f۹۹۹۵h.getClass();
            if (p2.d.f۹۹۹۶i.d().nextBoolean()) {
                i28 = 769;
            } else {
                i28 = 771;
            }
        }
        int length4 = bArr.length;
        int iS3 = X.k.s(length4 / 3, 14, 180);
        int iS4 = X.k.s(iS3 - 12, 48, 120);
        int i29 = iS3 + 4;
        int i30 = iS3 + 7;
        int i31 = iS3 + 9;
        int i32 = iS3 + 15;
        int i33 = iS3 + 21;
        boolean z4 = false;
        int i34 = 43;
        int iS5 = 32;
        int iMax2 = 20;
        int i35 = -1;
        int i36 = -1;
        int i37 = -1;
        if (length4 >= 48 && (bArr[0] & 255) == 22 && (bArr[5] & 255) == 1) {
            try {
                if (43 >= length4) {
                    try {
                        i26 = length4;
                        lVar2 = new l(false, length4, 43, 32, iS4, iS3, i29, i30, i31, 20, i32, i33, -1, -1, -1);
                        lVar = lVar2;
                    } catch (Throwable unused) {
                        i12 = length4;
                        i22 = iS3;
                        i23 = iS4;
                        i21 = i29;
                        i20 = i30;
                        i19 = i31;
                        i17 = i32;
                        i16 = i33;
                        z3 = z4;
                        i25 = i34;
                        i24 = iS5;
                        i18 = iMax2;
                        i15 = i35;
                        i14 = i36;
                        i13 = i37;
                        lVar = new l(z3, i12, i25, i24, i23, i22, i21, i20, i19, i18, i17, i16, i15, i14, i13);
                    }
                } else {
                    int i38 = bArr[43] & 255;
                    int i39 = i38 + 44;
                    if (i38 + 46 > length4) {
                        try {
                            i26 = length4;
                            lVar2 = new l(false, i26, 43, 32, iS4, iS3, i29, i30, i31, 20, i32, i33, -1, -1, -1);
                            lVar = lVar2;
                        } catch (Throwable unused2) {
                            i12 = length4;
                            i22 = iS3;
                            i23 = iS4;
                            i21 = i29;
                            i20 = i30;
                            i19 = i31;
                            i17 = i32;
                            i16 = i33;
                            z3 = z4;
                            i25 = i34;
                            i24 = iS5;
                            i18 = iMax2;
                            i15 = i35;
                            i14 = i36;
                            i13 = i37;
                            lVar = new l(z3, i12, i25, i24, i23, i22, i21, i20, i19, i18, i17, i16, i15, i14, i13);
                        }
                    } else {
                        int i40 = length4;
                        try {
                            iS5 = s(i39, bArr);
                            int i41 = iS5 + 2 + i39;
                            i12 = i40;
                            try {
                                if (i41 + 1 > i12) {
                                    try {
                                        i40 = i39;
                                        lVar3 = new l(false, i12, i40, iS5, iS4, iS3, i29, i30, i31, 20, i32, i33, -1, -1, -1);
                                    } catch (Throwable unused3) {
                                        i40 = i39;
                                        i34 = i40;
                                        i22 = iS3;
                                        i23 = iS4;
                                        i21 = i29;
                                        i20 = i30;
                                        i19 = i31;
                                        i17 = i32;
                                        i16 = i33;
                                        z3 = z4;
                                        i25 = i34;
                                        i24 = iS5;
                                        i18 = iMax2;
                                        i15 = i35;
                                        i14 = i36;
                                        i13 = i37;
                                        lVar = new l(z3, i12, i25, i24, i23, i22, i21, i20, i19, i18, i17, i16, i15, i14, i13);
                                    }
                                } else {
                                    i40 = i39;
                                    iS4 = (bArr[i41] & 255) + 1 + i41;
                                    int i42 = iS4 + 2;
                                    if (i42 > i12) {
                                        lVar3 = new l(false, i12, i40, iS5, iS4, iS3, i29, i30, i31, 20, i32, i33, -1, -1, -1);
                                    } else {
                                        try {
                                            int iMin6 = Math.min(i12, s(iS4, bArr) + i42);
                                            int i43 = iS3;
                                            int i44 = i42;
                                            while (true) {
                                                int i45 = i44 + 4;
                                                if (i45 > iMin6) {
                                                    break;
                                                }
                                                try {
                                                    int iS6 = s(i44, bArr);
                                                    int iS7 = s(i44 + 2, bArr) + i45;
                                                    if (iS7 > iMin6) {
                                                        break;
                                                    }
                                                    int i46 = iMin6;
                                                    if (iS6 == 0) {
                                                        int i47 = i44 + 9;
                                                        if (i47 <= iS7) {
                                                            int i48 = i44 + 7;
                                                            int i49 = i44;
                                                            int iMin7 = Math.min(iS7, i47 + s(i48, bArr));
                                                            try {
                                                                iMax2 = Math.max(1, iMin7 - i47);
                                                                int i50 = i47;
                                                                int i51 = -1;
                                                                int i52 = -1;
                                                                while (i50 < iMin7) {
                                                                    int i53 = iMin7;
                                                                    if (bArr[i50] == 46) {
                                                                        if (i51 == -1) {
                                                                            i51 = i50 - i47;
                                                                        }
                                                                        i52 = i50 - i47;
                                                                    }
                                                                    i50++;
                                                                    iMin7 = i53;
                                                                }
                                                                int iMax3 = i51 > 0 ? i51 + i47 : i47 + Math.max(1, iMax2 / 2);
                                                                i31 = i47;
                                                                i32 = iMax3;
                                                                i29 = i45;
                                                                i30 = i48;
                                                                i43 = i49;
                                                                i33 = i52 > 0 ? i47 + i52 : iMax3;
                                                            } catch (Throwable unused4) {
                                                                i31 = i47;
                                                                i29 = i45;
                                                                i30 = i48;
                                                                iS3 = i49;
                                                            }
                                                        }
                                                        iMin6 = i46;
                                                        i44 = iS7;
                                                    } else if (iS6 == 16) {
                                                        i35 = i44;
                                                    } else if (iS6 == 43) {
                                                        i36 = i44;
                                                    } else if (iS6 == 51) {
                                                        i37 = i44;
                                                    }
                                                    iMin6 = i46;
                                                    i44 = iS7;
                                                } catch (Throwable unused5) {
                                                    iS3 = i43;
                                                }
                                                i34 = i40;
                                                z4 = true;
                                            }
                                            i22 = i43;
                                            i23 = iS4;
                                            i21 = i29;
                                            i20 = i30;
                                            i19 = i31;
                                            i17 = i32;
                                            i16 = i33;
                                            i24 = iS5;
                                            i18 = iMax2;
                                            i15 = i35;
                                            i14 = i36;
                                            i13 = i37;
                                            i25 = i40;
                                            z3 = true;
                                        } catch (Throwable unused6) {
                                            iS4 = iS4;
                                            i34 = i40;
                                        }
                                        lVar = new l(z3, i12, i25, i24, i23, i22, i21, i20, i19, i18, i17, i16, i15, i14, i13);
                                    }
                                }
                                lVar = lVar3;
                            } catch (Throwable unused7) {
                            }
                        } catch (Throwable unused8) {
                            i12 = i40;
                        }
                    }
                    i22 = iS3;
                    i23 = iS4;
                    i21 = i29;
                    i20 = i30;
                    i19 = i31;
                    i17 = i32;
                    i16 = i33;
                    z3 = z4;
                    i25 = i34;
                    i24 = iS5;
                    i18 = iMax2;
                    i15 = i35;
                    i14 = i36;
                    i13 = i37;
                    lVar = new l(z3, i12, i25, i24, i23, i22, i21, i20, i19, i18, i17, i16, i15, i14, i13);
                }
            } catch (Throwable unused9) {
                i12 = i26;
            }
        } else {
            lVar = new l(false, length4, 43, 32, iS4, iS3, i29, i30, i31, 20, i32, i33, -1, -1, -1);
        }
        byte[] bArrD0 = Z1.m.d0(bArr, 5, bArr.length);
        String str2 = fVar.f۴۲۹۰u;
        boolean zA = p۰۴۵m2.j.a(str2, "fastpath_nic_offload_bypass");
        boolean z5 = lVar.f۴۳۲۳a;
        int i54 = lVar.f۴۳۳۲j;
        int i55 = lVar.f۴۳۳۱i;
        if (zA && bArrD0.length >= 48) {
            if (!z5 || i55 <= 9 || i54 <= 1) {
                listS = Z1.o.S(37, 19, 29);
            } else {
                int i56 = i55 - 5;
                if (i56 < 4) {
                    i56 = 4;
                }
                int iS8 = X.k.s((i55 + i54) - 5, i56 + 2, bArrD0.length);
                int i57 = (i56 + iS8) / 2;
                listS = Z1.o.S(Integer.valueOf(i56), Integer.valueOf(Math.max(1, i57 - i56)), Integer.valueOf(Math.max(1, iS8 - i57)));
            }
            ArrayList arrayListI = i(bArrD0, listS, i27, new int[]{769, 771});
            try {
                socket.setSendBufferSize(4096);
            } catch (Throwable unused10) {
            }
            if (!arrayListI.isEmpty()) {
                int iK = k(this, socket, outputStream, i3, (byte[]) arrayListI.get(0), 0, ((byte[]) arrayListI.get(0)).length);
                if (iK == ((byte[]) arrayListI.get(0)).length) {
                    try {
                        Thread.sleep(1L);
                    } catch (Throwable unused11) {
                    }
                }
                int size = arrayListI.size();
                length3 = iK;
                for (int i58 = 1; i58 < size; i58++) {
                    outputStream.write((byte[]) arrayListI.get(i58));
                    outputStream.flush();
                    length3 += ((byte[]) arrayListI.get(i58)).length;
                }
            } else {
                length3 = 0;
            }
            return new Y1.g(Integer.valueOf(length3), "FastPath-Offload(" + arrayListI.size() + "F, SNDBUF=4K, " + length3 + "B)");
        }
        String str3 = fVar.f۴۲۸۶q;
        boolean zA2 = p۰۴۵m2.j.a(str3, "rfc_dot_keyshare_4rec");
        int i59 = i28;
        String str4 = fVar.f۴۲۷۴e;
        if (zA2) {
            ArrayList arrayList = new ArrayList(4);
            if (!z5 || i54 <= 1 || i55 <= 5) {
                arrayList.addAll(Z1.o.S(42, 28, 64));
            } else {
                int i60 = i55 - 5;
                if (i60 < 1) {
                    i60 = 1;
                }
                int i61 = i55 + i54;
                int iS9 = X.k.s(i61 - 5, i60 + 1, bArrD0.length);
                ArrayList arrayList2 = new ArrayList();
                for (int i62 = i60; i62 < iS9; i62++) {
                    if (bArrD0[i62] == 46) {
                        arrayList2.add(Integer.valueOf(i62 - i60));
                    }
                }
                if (arrayList2.size() >= 2) {
                    int iIntValue2 = ((Number) Z1.n.e0(arrayList2)).intValue() + i60 + 1;
                    int iIntValue3 = ((Number) Z1.n.l0(arrayList2)).intValue() + i60;
                    if (iIntValue2 > 0) {
                        arrayList.add(Integer.valueOf(iIntValue2));
                    }
                    if (iIntValue3 > iIntValue2) {
                        iMax = iIntValue3 - iIntValue2;
                    } else {
                        it = arrayList.iterator();
                        iIntValue = 0;
                        while (it.hasNext()) {
                            iIntValue += ((Number) it.next()).intValue();
                        }
                        i6 = lVar.f۴۳۳۷o;
                        if (i6 <= i61 && (i6 = lVar.f۴۳۳۶n) <= i61) {
                            length2 = bArr.length;
                            if (length2 >= 56 && (bArr[0] & 255) == 22 && (bArr[5] & 255) == 1) {
                                try {
                                    i7 = bArr[43] & 255;
                                    i8 = i7 + 44;
                                    if (i7 + 46 > length2) {
                                        iS = s(i8, bArr) + 2 + i8;
                                        if (iS + 1 <= length2 && (i10 = (i9 = (bArr[iS] & 255) + 1 + iS) + 2) <= length2) {
                                            iMin5 = Math.min(length2, s(i9, bArr) + i10);
                                            while (i10 + 4 <= iMin5) {
                                                iS2 = s(i10, bArr);
                                                int iS10 = s(i10 + 2, bArr);
                                                if ((iS2 == 51 || iS2 == 43 || iS2 == 13) && i10 > i61) {
                                                    i61 = i10;
                                                    break;
                                                }
                                                i10 += iS10 + 4;
                                            }
                                        }
                                    }
                                } catch (Throwable unused12) {
                                }
                            }
                            i6 = i61;
                        }
                        i11 = i6 - 5;
                        if (i11 <= iIntValue + 8 && i11 < bArrD0.length - 8) {
                            numValueOf2 = Integer.valueOf(i11 - iIntValue);
                        } else if (iS9 > iIntValue) {
                            numValueOf2 = Integer.valueOf(iS9 - iIntValue);
                        }
                        arrayList.add(numValueOf2);
                    }
                } else {
                    iMax = Math.max(1, (iS9 - i60) / 2) + i60;
                }
                arrayList.add(Integer.valueOf(iMax));
                it = arrayList.iterator();
                iIntValue = 0;
                while (it.hasNext()) {
                    iIntValue += ((Number) it.next()).intValue();
                }
                i6 = lVar.f۴۳۳۷o;
                if (i6 <= i61) {
                    length2 = bArr.length;
                    if (length2 >= 56) {
                        i7 = bArr[43] & 255;
                        i8 = i7 + 44;
                        if (i7 + 46 > length2) {
                            iS = s(i8, bArr) + 2 + i8;
                            if (iS + 1 <= length2) {
                                iMin5 = Math.min(length2, s(i9, bArr) + i10);
                                while (i10 + 4 <= iMin5) {
                                    iS2 = s(i10, bArr);
                                    int iS11 = s(i10 + 2, bArr);
                                    if (iS2 == 51) {
                                        i61 = i10;
                                        break;
                                    }
                                    i61 = i10;
                                    break;
                                    i10 += iS11 + 4;
                                }
                            }
                        }
                    }
                    i6 = i61;
                }
                i11 = i6 - 5;
                if (i11 <= iIntValue + 8) {
                    if (iS9 > iIntValue) {
                        numValueOf2 = Integer.valueOf(iS9 - iIntValue);
                        arrayList.add(numValueOf2);
                    }
                } else if (iS9 > iIntValue) {
                    numValueOf2 = Integer.valueOf(iS9 - iIntValue);
                    arrayList.add(numValueOf2);
                }
            }
            ArrayList arrayListI2 = i(bArrD0, arrayList, i27, new int[0]);
            byte[] bArrC = c(str4);
            if (arrayListI2.size() >= 2) {
                byte[] bArrE = e(Z1.o.S(bArrC, arrayListI2.get(0), arrayListI2.get(1)));
                outputStream.write(bArrE);
                outputStream.flush();
                length = bArrE.length;
                if (arrayListI2.size() > 2) {
                    byte[] bArrE2 = e(arrayListI2.subList(2, arrayListI2.size()));
                    outputStream.write(bArrE2);
                    outputStream.flush();
                    length += bArrE2.length;
                }
            } else {
                byte[] bArrE3 = e(Z1.n.q0(X.d.F(bArrC), arrayListI2));
                outputStream.write(bArrE3);
                outputStream.flush();
                length = bArrE3.length;
            }
            return new Y1.g(Integer.valueOf(length), "RFC-4Rec(" + arrayListI2.size() + "F, " + length + "B)");
        }
        if (H.X("phantom_seam_oob", "sni_microcell_pincer", "chameleon_interleave").contains(str2) && bArrD0.length >= 48) {
            return o(socket, outputStream, i3, bArrD0, lVar, fVar, i4, i5);
        }
        boolean zA3 = p۰۴۵m2.j.a(str3, "fibonacci_7rec");
        int i63 = lVar.f۴۳۳۳k;
        if (zA3) {
            int iMax4 = Math.max(6, i55 - 5);
            int iMax5 = Math.max(4, Math.max(iMax4 + 1, i63 - 5) - 3);
            ArrayList arrayList3 = new ArrayList(8);
            int i64 = iMax4 + 2;
            if (iMax5 > i64) {
                arrayList3.add(Integer.valueOf(i64));
                numValueOf = Integer.valueOf(iMax5 - i64);
            } else {
                numValueOf = Integer.valueOf(iMax5);
            }
            arrayList3.add(numValueOf);
            arrayList3.addAll(Z1.o.S(1, 2, 3, 5, 8));
            ArrayList arrayListI3 = i(bArrD0, arrayList3, 771, f۴۳۴۲e);
            int i65 = iMax5 > i64 ? 4 : 3;
            int size2 = arrayListI3.size() - 1;
            if (size2 < 1) {
                size2 = 1;
            }
            int iMin8 = Math.min(size2, i65);
            byte[] bArrE4 = e(arrayListI3.subList(0, iMin8));
            byte[] bArrE5 = e(arrayListI3.subList(iMin8, arrayListI3.size()));
            outputStream.write(bArrE4);
            outputStream.flush();
            if (i5 > 0) {
                p2.d.f۹۹۹۵h.getClass();
                iC = p2.d.f۹۹۹۶i.c(-i5, i5 + 1);
            } else {
                iC = 0;
            }
            int iMax6 = Math.max(64, iC + 340);
            if (bArrE5.length <= iMax6 + 24) {
                if (!(bArrE5.length == 0)) {
                    outputStream.write(bArrE5);
                }
                int length5 = bArrE4.length + bArrE5.length;
                return new Y1.g(Integer.valueOf(length5), "Coalesced-Sync(" + arrayListI3.size() + "F) | " + length5 + "B");
            }
            outputStream.write(bArrE5, 0, iMax6);
            outputStream.flush();
            outputStream.write(bArrE5, iMax6, bArrE5.length - iMax6);
            outputStream.flush();
            int length6 = bArrE4.length + bArrE5.length;
            return new Y1.g(Integer.valueOf(length6), "Coalesced-Sync(" + arrayListI3.size() + "F) | " + length6 + "B");
        }
        if (p۰۴۵m2.j.a(str3, "sni_dot_3rec")) {
            int iS12 = X.k.s(Math.max(Math.max(2, i55 - 5) + 2, i63 - 5), 4, Math.max(4, bArrD0.length - 8));
            byte[] bArrE6 = e(i(bArrD0, Z1.o.S(Integer.valueOf(iS12), 3, Integer.valueOf(Math.max(1, (bArrD0.length - iS12) - 3))), 771, new int[]{769, 771, 771}));
            outputStream.write(bArrE6);
            outputStream.flush();
            return new Y1.g(Integer.valueOf(bArrE6.length), A.k.e(bArrE6.length, "Aligned-Relay | ", "B"));
        }
        if (p۰۴۵m2.j.a(str3, "sni_mid_2rec")) {
            byte[] bArrE7 = e(i(bArrD0, X.d.F(Integer.valueOf(X.k.s((Math.max(4, i54) / 2) + Math.max(2, i55 - 5), 4, Math.max(4, bArrD0.length - 4)))), 771, new int[]{769, 771}));
            outputStream.write(bArrE7);
            outputStream.flush();
            return new Y1.g(Integer.valueOf(bArrE7.length), A.k.e(bArrE7.length, "Stream-Balance | ", "B"));
        }
        byte[] bArrJ2 = j(i59, bArr);
        byte[] bArrC2 = c(str4);
        String str5 = fVar.f۴۲۷۶g;
        if (p۰۴۵m2.j.a(str5, "cipher_pivot") && bArrJ2.length > 96) {
            byte[] bArrJ0 = Z1.m.j0(bArrC2, bArrJ2);
            int iMin9 = Math.min(bArrJ0.length - 48, Math.max(44, lVar.f۴۳۲۵c + 1) + bArrC2.length);
            int i66 = fVar.f۴۲۸۹t;
            if (i66 <= 0) {
                i66 = 36;
            }
            p2.d.f۹۹۹۵h.getClass();
            int iMax7 = Math.max(iMin9 + 8, bArrJ0.length - Math.max(24, p2.d.f۹۹۹۶i.c(-8, 9) + i66));
            int iK2 = k(this, socket, outputStream, i3, bArrJ0, 0, iMin9);
            outputStream.write(bArrJ0, iMin9, iMax7 - iMin9);
            outputStream.flush();
            outputStream.write(bArrJ0, iMax7, bArrJ0.length - iMax7);
            outputStream.flush();
            int length7 = (bArrJ0.length - iMin9) + iK2;
            return new Y1.g(Integer.valueOf(length7), A.k.e(length7, "Core-Delta | ", "B"));
        }
        if (p۰۴۵m2.j.a(str, "FRAGMENT") && fVar.f۴۲۸۲m > 0) {
            byte[] bArrJ1 = Z1.m.j0(bArrC2, bArrJ2);
            int iN = n(outputStream, bArrJ1, bArrJ1.length, fVar.f۴۲۸۱l, fVar.f۴۲۸۲m, fVar.f۴۲۸۳n, fVar.f۴۲۸۴o);
            return new Y1.g(Integer.valueOf(iN), "Frag(" + fVar.f۴۲۸۱l + "-" + fVar.f۴۲۸۲m + "B) | " + iN + "B");
        }
        List listF = fVar.f۴۲۷۷h;
        if (i4 > 0 && listF.size() == 1 && ((Number) listF.get(0)).intValue() == 400) {
            listF = X.d.F(Integer.valueOf(i4));
        }
        List list = listF;
        int i67 = (i4 <= 0 || fVar.f۴۲۷۸i <= 0) ? fVar.f۴۲۷۸i : i4;
        if (p۰۴۵m2.j.a(fVar.f۴۲۷۹j, "1pkt_midsni")) {
            int iS13 = X.k.s(i54 / 2, 3, 5) + i55;
            if (bArr.length < 10 || iS13 <= 5 || iS13 >= bArr.length) {
                bArrJ = j(i59, bArr);
            } else {
                int i68 = iS13 - 5;
                bArrJ = Z1.m.j0(f(769, bArr, 5, i68), f(i59, bArr, iS13, (bArr.length - 5) - i68));
            }
            byte[] bArrJ3 = Z1.m.j0(bArrC2, bArrJ);
            int iQ = q(socket, outputStream, i3, bArrJ3, 0, bArrJ3.length, list, i5, i67);
            return new Y1.g(Integer.valueOf(iQ), A.k.e(iQ, "AtomicSplit | ", "B"));
        }
        byte[] bArrJ4 = Z1.m.j0(bArrC2, bArrJ2);
        int length8 = bArrC2.length;
        boolean zA4 = p۰۴۵m2.j.a(str5, "sni_tag");
        int i69 = lVar.f۴۳۲۸f;
        if (zA4 && (iMin4 = Math.min(bArrJ4.length - 2, length8 + i69 + 1)) > 0) {
            int iK3 = k(this, socket, outputStream, i3, bArrJ4, 0, iMin4) + q(socket, outputStream, i3, bArrJ4, iMin4, bArrJ4.length - iMin4, list, i5, i67);
            return new Y1.g(Integer.valueOf(iK3), A.k.e(iK3, "Core-Alpha | ", "B"));
        }
        if (p۰۴۵m2.j.a(str5, "mid_host") && (iMin3 = Math.min(bArrJ4.length - 2, X.k.s(i54 / 2, 3, 5) + length8 + i55)) > 0) {
            int iK4 = k(this, socket, outputStream, i3, bArrJ4, 0, iMin3) + q(socket, outputStream, i3, bArrJ4, iMin3, bArrJ4.length - iMin3, list, i5, i67);
            return new Y1.g(Integer.valueOf(iK4), A.k.e(iK4, "Core-Sigma | ", "B"));
        }
        if (p۰۴۵m2.j.a(str5, "sni_len") && (iMin2 = Math.min(bArrJ4.length - 2, lVar.f۴۳۲۹g + length8 + 1)) > 0) {
            int iK5 = k(this, socket, outputStream, i3, bArrJ4, 0, iMin2) + q(socket, outputStream, i3, bArrJ4, iMin2, bArrJ4.length - iMin2, list, i5, i67);
            return new Y1.g(Integer.valueOf(iK5), A.k.e(iK5, "Core-Len | ", "B"));
        }
        if (p۰۴۵m2.j.a(str5, "name_len") && (iMin = Math.min(bArrJ4.length - 2, lVar.f۴۳۳۰h + length8 + 1)) > 0) {
            int iK6 = k(this, socket, outputStream, i3, bArrJ4, 0, iMin) + q(socket, outputStream, i3, bArrJ4, iMin, bArrJ4.length - iMin, list, i5, i67);
            return new Y1.g(Integer.valueOf(iK6), A.k.e(iK6, "Core-NameLen | ", "B"));
        }
        if (p۰۴۵m2.j.a(str5, "dual")) {
            int i70 = length8 + i69 + 1;
            int iMin10 = Math.min(bArrJ4.length - 2, length8 + i55 + 4);
            if (i70 > 0 && i70 < iMin10) {
                int iK7 = k(this, socket, outputStream, i3, bArrJ4, 0, i70) + k(this, socket, outputStream, i3, bArrJ4, i70, iMin10 - i70) + q(socket, outputStream, i3, bArrJ4, iMin10, bArrJ4.length - iMin10, list, i5, i67);
                return new Y1.g(Integer.valueOf(iK7), A.k.e(iK7, "Core-Dual | ", "B"));
            }
        }
        if (p۰۴۵m2.j.a(str5, "triple")) {
            int i71 = lVar.f۴۳۲۷e + length8 + 1;
            int i72 = i69 + length8 + 1;
            int iMin11 = Math.min(bArrJ4.length - 2, length8 + i55 + 4);
            if (i71 > 0 && i71 < i72 && i72 < iMin11) {
                int iK8 = k(this, socket, outputStream, i3, bArrJ4, 0, i71) + k(this, socket, outputStream, i3, bArrJ4, i71, i72 - i71) + k(this, socket, outputStream, i3, bArrJ4, i72, iMin11 - i72) + q(socket, outputStream, i3, bArrJ4, iMin11, bArrJ4.length - iMin11, list, i5, i67);
                return new Y1.g(Integer.valueOf(iK8), A.k.e(iK8, "Core-Tri | ", "B"));
            }
        }
        int iQ2 = q(socket, outputStream, i3, bArrJ4, 0, bArrJ4.length, list, i5, i67);
        return new Y1.g(Integer.valueOf(iQ2), A.k.e(iQ2, "Coalesced | ", "B"));
    }

    public Y1.g o(Socket socket, OutputStream outputStream, int i3, byte[] bArr, l lVar, f fVar, int i4, int i5) throws IOException {
        int iC;
        int length;
        int length2 = bArr.length;
        int i6 = lVar.f۴۳۲۸f;
        int iMax = Math.max(6, i6 - 5);
        int iMax2 = Math.max(10, lVar.f۴۳۳۱i - 5);
        int iMax3 = Math.max(4, lVar.f۴۳۳۲j);
        String str = fVar.f۴۲۹۰u;
        int iC2 = 0;
        if (p۰۴۵m2.j.a(str, "phantom_seam_oob")) {
            int iMax4 = iMax > 44 ? Math.max(38, iMax - 4) : Math.max(8, iMax - 2);
            int i7 = length2 - 16;
            int iMin = Math.min(i7 >= 8 ? i7 : 8, iMax4);
            byte[] bArrJ0 = Z1.m.j0(f(769, bArr, 0, iMin), f(772, bArr, iMin, length2 - iMin));
            int iMin2 = Math.min(bArrJ0.length - 4, Math.min(3, Math.max(1, iMax3 / 3)) + iMax2 + 10);
            int i8 = iMin2 >= 4 ? iMin2 : 4;
            int iK = k(this, socket, outputStream, i3, bArrJ0, 0, i8) + q(socket, outputStream, i3, bArrJ0, i8, bArrJ0.length - i8, X.d.F(Integer.valueOf(i4 > 0 ? i4 : 400)), i5, 0);
            return new Y1.g(Integer.valueOf(iK), A.k.e(iK, "Core-Omega | ", "B"));
        }
        if (p۰۴۵m2.j.a(str, "sni_microcell_pincer")) {
            int iMax5 = Math.max(8, Math.min(length2 - 16, Math.min(3, Math.max(1, iMax3 / 4)) + iMax2));
            int i9 = iMax3 / 2;
            int i10 = (length2 - iMax5) - 6;
            if (i10 < 2) {
                i10 = 2;
            }
            int iMin3 = Math.min(length2 - 4, Math.min(5, Math.max(2, Math.min(i9, i10))) + iMax5);
            byte[] bArrF = f(772, bArr, 0, iMax5);
            byte[] bArrF2 = f(769, bArr, iMax5, iMin3 - iMax5);
            byte[] bArrF3 = f(772, bArr, iMin3, length2 - iMin3);
            int iMin4 = Math.min(bArrF.length - 2, Math.max(10, i6 + 1));
            int i11 = iMin4 >= 2 ? iMin4 : 2;
            int iK2 = k(this, socket, outputStream, i3, bArrF, 0, i11);
            byte[] bArrJ1 = Z1.m.j0(Z1.m.j0(Z1.m.d0(bArrF, i11, bArrF.length), bArrF2), bArrF3);
            if (i5 > 0) {
                p2.d.f۹۹۹۵h.getClass();
                iC2 = p2.d.f۹۹۹۶i.c(-i5, i5 + 1);
            }
            int iMax6 = Math.max(48, iC2 + 360);
            if (bArrJ1.length > iMax6 + 24) {
                int iK3 = k(this, socket, outputStream, i3, bArrJ1, 0, iMax6);
                try {
                    Thread.sleep(2L);
                } catch (InterruptedException unused) {
                }
                outputStream.write(bArrJ1, iMax6, bArrJ1.length - iMax6);
                outputStream.flush();
                length = (bArrJ1.length - iMax6) + iK2 + iK3;
            } else {
                outputStream.write(bArrJ1);
                outputStream.flush();
                length = iK2 + bArrJ1.length;
            }
            return new Y1.g(Integer.valueOf(length), A.k.e(length, "Core-Window | ", "B"));
        }
        int iMin5 = iMax > 45 ? Math.min(iMax - 2, 41) : Math.max(8, iMax / 2);
        int iMin6 = Math.min(length2 - 20, Math.max(iMin5 + 4, iMax2 + 2));
        int i12 = iMax3 / 3;
        int iMin7 = Math.min(length2 - 14, Math.max(3, Math.min(6, i12)) + iMin6);
        ArrayList arrayListI = i(bArr, Z1.o.S(Integer.valueOf(Math.max(1, iMin5)), Integer.valueOf(Math.max(1, iMin6 - iMin5)), Integer.valueOf(Math.max(1, iMin7 - iMin6)), Integer.valueOf(Math.max(1, Math.min(length2 - 8, Math.max(3, Math.min(6, i12)) + iMin7) - iMin7))), 771, f۴۳۴۳f);
        int iMin8 = Math.min(3, arrayListI.size());
        byte[] bArrE = e(arrayListI.subList(0, iMin8));
        byte[] bArrE2 = iMin8 < arrayListI.size() ? e(arrayListI.subList(iMin8, arrayListI.size())) : new byte[0];
        outputStream.write(bArrE);
        outputStream.flush();
        if (i5 > 0) {
            p2.d.f۹۹۹۵h.getClass();
            iC = p2.d.f۹۹۹۶i.c(-i5, i5 + 1);
        } else {
            iC = 0;
        }
        int iMax7 = Math.max(40, iC + 380);
        if (bArrE2.length <= iMax7 + 20) {
            if (((bArrE2.length == 0 ? 1 : 0) ^ 1) != 0) {
                outputStream.write(bArrE2);
            }
            int length3 = bArrE.length + bArrE2.length;
            return new Y1.g(Integer.valueOf(length3), A.k.e(length3, "Record-Sync | ", "B"));
        }
        outputStream.write(bArrE2, 0, iMax7);
        outputStream.flush();
        try {
            Thread.sleep(2L);
        } catch (InterruptedException unused2) {
        }
        outputStream.write(bArrE2, iMax7, bArrE2.length - iMax7);
        outputStream.flush();
        int length4 = bArrE.length + bArrE2.length;
        return new Y1.g(Integer.valueOf(length4), A.k.e(length4, "Record-Sync | ", "B"));
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00c0  */
    public Y1.g p(Socket socket, OutputStream outputStream, int i3, byte[] bArr, f fVar, int i4, int i5) throws IOException {
        boolean z3;
        byte b3;
        int i6;
        String str = fVar.f۴۲۷۲c;
        if (p۰۴۵m2.j.a(str, "DIRECT") || bArr.length < 16) {
            outputStream.write(bArr);
            outputStream.flush();
            return new Y1.g(Integer.valueOf(bArr.length), A.k.e(bArr.length, "HTTP-Direct | ", "B"));
        }
        if (p۰۴۵m2.j.a(str, "FRAGMENT") && (i6 = fVar.f۴۲۸۲m) > 0) {
            return new Y1.g(Integer.valueOf(n(outputStream, bArr, bArr.length, fVar.f۴۲۸۱l, i6, fVar.f۴۲۸۳n, fVar.f۴۲۸۴o)), "HTTP-Frag(" + fVar.f۴۲۸۱l + "-" + fVar.f۴۲۸۲m + "B)");
        }
        String str2 = new String(bArr, p۰۷۱u2.a.f۱۱۶۰۲c);
        Locale locale = Locale.US;
        p۰۴۵m2.j.e(locale, "US");
        String lowerCase = str2.toLowerCase(locale);
        p۰۴۵m2.j.e(lowerCase, "toLowerCase(...)");
        int iF = p۰۷۱u2.g.F(lowerCase, "\r\nhost:", 0, false, 6);
        if (iF != -1 && iF + 10 < bArr.length) {
            int i7 = iF + 7;
            while (i7 < bArr.length && ((b3 = bArr[i7]) == 32 || b3 == 9)) {
                i7++;
            }
            int iMin = Math.min(bArr.length - 2, i7 + 3);
            if (p۰۴۵m2.j.a(fVar.f۴۲۷۶g, "none")) {
                String str3 = fVar.f۴۲۹۰u;
                if (p۰۴۵m2.j.a(str3, "phantom_seam_oob") || p۰۴۵m2.j.a(str3, "sni_microcell_pincer")) {
                    z3 = true;
                } else {
                    z3 = false;
                }
            } else {
                z3 = true;
            }
            if (iMin > 0 && z3) {
                int iK = k(this, socket, outputStream, i3, bArr, 0, iMin) + q(socket, outputStream, i3, bArr, iMin, bArr.length - iMin, X.d.F(Integer.valueOf(i4 > 0 ? i4 : 400)), i5, 0);
                return new Y1.g(Integer.valueOf(iK), A.k.e(iK, "HTTP-HostDesync | ", "B"));
            }
            if (iMin > 0) {
                outputStream.write(bArr, 0, iMin);
                outputStream.flush();
                try {
                    Thread.sleep(2L);
                } catch (InterruptedException unused) {
                }
                outputStream.write(bArr, iMin, bArr.length - iMin);
                outputStream.flush();
                return new Y1.g(Integer.valueOf(bArr.length), A.k.e(bArr.length, "HTTP-HostSplit | ", "B"));
            }
        }
        outputStream.write(bArr);
        outputStream.flush();
        return new Y1.g(Integer.valueOf(bArr.length), A.k.e(bArr.length, "HTTP-Direct | ", "B"));
    }

    public int q(Socket socket, OutputStream outputStream, int i3, byte[] bArr, int i4, int i5, List list, int i6, int i7) throws IOException {
        int iC;
        Integer numValueOf;
        int iC2;
        int i8 = 0;
        if (i5 <= 0) {
            return 0;
        }
        if (i7 > 0) {
            if (i6 > 0) {
                p2.d.f۹۹۹۵h.getClass();
                iC2 = p2.d.f۹۹۹۶i.c(-i6, i6 + 1);
            } else {
                iC2 = 0;
            }
            int iMax = Math.max(24, i7 + iC2);
            if (iMax >= i5) {
                iMax = Math.max(1, (i5 * 2) / 3);
            }
            int i9 = iMax;
            if (1 <= i9 && i9 < i5) {
                int iK = k(this, socket, outputStream, i3, bArr, i4, i9);
                try {
                    Thread.sleep(1L);
                } catch (InterruptedException unused) {
                }
                int i10 = i5 - i9;
                outputStream.write(bArr, i4 + i9, i10);
                outputStream.flush();
                return i10 + iK;
            }
        }
        if (list.isEmpty()) {
            outputStream.write(bArr, i4, i5);
            outputStream.flush();
            return i5;
        }
        Integer[] numArr = {0, Integer.valueOf(i5)};
        TreeSet treeSet = new TreeSet();
        Z1.m.l0(numArr, treeSet);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            if (iIntValue <= 60 || i6 <= 0) {
                iC = 0;
            } else {
                p2.d.f۹۹۹۵h.getClass();
                iC = p2.d.f۹۹۹۶i.c(-i6, i6 + 1);
            }
            int iMax2 = Math.max(20, iC + iIntValue);
            if (1 > iMax2 || iMax2 >= i5) {
                if (1 > iIntValue || iIntValue >= i5) {
                    if (i5 > 48) {
                        iIntValue = (i5 * 7) / 10;
                    }
                }
                numValueOf = Integer.valueOf(iIntValue);
            } else {
                numValueOf = Integer.valueOf(iMax2);
            }
            treeSet.add(numValueOf);
        }
        List listZ0 = Z1.n.z0(treeSet);
        int size = listZ0.size() - 1;
        int i11 = 0;
        while (i8 < size) {
            int i12 = i8 + 1;
            int iIntValue2 = ((Number) listZ0.get(i12)).intValue() - ((Number) listZ0.get(i8)).intValue();
            if (iIntValue2 > 0) {
                outputStream.write(bArr, ((Number) listZ0.get(i8)).intValue() + i4, iIntValue2);
                outputStream.flush();
                i11 += iIntValue2;
                if (listZ0.size() > 2 && i8 < listZ0.size() - 2) {
                    try {
                        Thread.sleep(2L);
                    } catch (InterruptedException unused2) {
                    }
                }
            }
            i8 = i12;
        }
        return i11;
    }

    public int r(Socket socket, OutputStream outputStream, int i3, byte[] bArr, int i4, boolean z3, int i5) throws IOException {
        int iK;
        int i6 = 0;
        if (i4 <= 0) {
            return 0;
        }
        if (z3 && i4 > 20 && (bArr[0] & 255) == 23 && (bArr[1] & 255) == 3) {
            iK = k(this, socket, outputStream, i3, bArr, 0, 3);
            i6 = 3;
        } else {
            iK = 0;
        }
        int i7 = i4 - i6;
        if (i7 <= 0) {
            return iK;
        }
        if (i5 <= 0 || i7 <= i5) {
            outputStream.write(bArr, i6, i7);
            outputStream.flush();
            return iK + i7;
        }
        p2.d.f۹۹۹۵h.getClass();
        int iMax = Math.max(512, p2.d.f۹۹۹۶i.c(-24, 25) + i5);
        while (i6 < i4) {
            int iMin = Math.min(iMax, i4 - i6);
            outputStream.write(bArr, i6, iMin);
            outputStream.flush();
            iK += iMin;
            i6 += iMin;
        }
        return iK;
    }
}
