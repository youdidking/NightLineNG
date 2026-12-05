package K1;

import I1.C۰۲۷۷i0;
import I1.C۰۳۱۷w;
import I1.M;
import I1.N;
import com.alan.ripdpi.core.AlanNativeSocket;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.BindException;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final ConcurrentHashMap f۴۳۰۶p = new ConcurrentHashMap();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final ConcurrentLinkedQueue f۴۳۰۷q = new ConcurrentLinkedQueue();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f۴۳۰۸a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f۴۳۰۹b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f۴۳۱۰c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p۰۴۱l2.c f۴۳۱۱d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p۰۴۱l2.c f۴۳۱۲e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AtomicReference f۴۳۱۳f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AtomicReference f۴۳۱۴g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AtomicBoolean f۴۳۱۵h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final AtomicInteger f۴۳۱۶i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ServerSocket f۴۳۱۷j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ConcurrentHashMap f۴۳۱۸k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final AtomicLong f۴۳۱۹l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final AtomicLong f۴۳۲۰m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final ThreadPoolExecutor f۴۳۲۱n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public volatile int f۴۳۲۲o;

    public k(String str, int i3, f fVar, int i4, C۰۲۷۷i0 r14, C۰۳۱۷w r15) {
        p۰۴۵m2.j.f(str, "initialRemoteHost");
        p۰۴۵m2.j.f(fVar, "initialVector");
        this.f۴۳۰۸a = 20809;
        this.f۴۳۰۹b = false;
        this.f۴۳۱۰c = false;
        this.f۴۳۱۱d = r14;
        this.f۴۳۱۲e = r15;
        this.f۴۳۱۳f = new AtomicReference(new j(p۰۷۱u2.g.O(p۰۷۱u2.g.N(p۰۷۱u2.g.d0(str).toString(), "["), "]"), i3, fVar, i4, 20, p۰۴۵m2.j.a(fVar.f۴۲۷۲c, "DIRECT")));
        this.f۴۳۱۴g = new AtomicReference(null);
        this.f۴۳۱۵h = new AtomicBoolean(false);
        this.f۴۳۱۶i = new AtomicInteger(0);
        this.f۴۳۱۸k = new ConcurrentHashMap();
        this.f۴۳۱۹l = new AtomicLong(0L);
        this.f۴۳۲۰m = new AtomicLong(0L);
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(2, 128, 15L, TimeUnit.SECONDS, new SynchronousQueue(), new M(1));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        threadPoolExecutor.setRejectedExecutionHandler(new RejectedExecutionHandler() { // from class: K1.g
            @Override // java.util.concurrent.RejectedExecutionHandler
            public final void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor2) {
                if (this.f۴۲۹۱a.f۴۳۱۵h.get()) {
                    Thread thread = new Thread(runnable, "AlanBridgeOverflow");
                    thread.setDaemon(true);
                    thread.start();
                }
            }
        });
        this.f۴۳۲۱n = threadPoolExecutor;
        this.f۴۳۲۲o = 20809;
    }

    public static Y1.g a(Socket socket) {
        int i3;
        String hostAddress;
        try {
            socket.setSoTimeout(6500);
            InputStream inputStream = socket.getInputStream();
            OutputStream outputStream = socket.getOutputStream();
            if (inputStream.read() != 5 || (i3 = inputStream.read()) <= 0) {
                return null;
            }
            byte[] bArr = new byte[i3];
            int i4 = 0;
            int i5 = 0;
            while (i5 < i3) {
                int i6 = inputStream.read(bArr, i5, i3 - i5);
                if (i6 <= 0) {
                    return null;
                }
                i5 += i6;
            }
            outputStream.write(new byte[]{5, 0});
            outputStream.flush();
            byte[] bArr2 = new byte[4];
            int i7 = 0;
            while (i7 < 4) {
                int i8 = inputStream.read(bArr2, i7, 4 - i7);
                if (i8 <= 0) {
                    return null;
                }
                i7 += i8;
            }
            if ((bArr2[0] & 255) != 5) {
                return null;
            }
            int i9 = bArr2[3] & 255;
            if (i9 == 1) {
                byte[] bArr3 = new byte[4];
                while (i4 < 4) {
                    int i10 = inputStream.read(bArr3, i4, 4 - i4);
                    if (i10 <= 0) {
                        return null;
                    }
                    i4 += i10;
                }
                hostAddress = InetAddress.getByAddress(bArr3).getHostAddress();
                if (hostAddress == null) {
                    return null;
                }
            } else if (i9 == 3) {
                int i11 = inputStream.read();
                if (i11 <= 0) {
                    return null;
                }
                byte[] bArr4 = new byte[i11];
                while (i4 < i11) {
                    int i12 = inputStream.read(bArr4, i4, i11 - i4);
                    if (i12 <= 0) {
                        return null;
                    }
                    i4 += i12;
                }
                hostAddress = p۰۷۱u2.g.d0(new String(bArr4, p۰۷۱u2.a.f۱۱۶۰۰a)).toString();
            } else {
                if (i9 != 4) {
                    return null;
                }
                byte[] bArr5 = new byte[16];
                while (i4 < 16) {
                    int i13 = inputStream.read(bArr5, i4, 16 - i4);
                    if (i13 <= 0) {
                        return null;
                    }
                    i4 += i13;
                }
                hostAddress = InetAddress.getByAddress(bArr5).getHostAddress();
                if (hostAddress == null) {
                    return null;
                }
            }
            int i14 = inputStream.read();
            int i15 = inputStream.read();
            if (i14 >= 0 && i15 >= 0) {
                return new Y1.g(hostAddress, Integer.valueOf(((i14 & 255) << 8) | (i15 & 255)));
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static byte[] b(Socket socket) throws IOException {
        socket.setSoTimeout(6500);
        InputStream inputStream = socket.getInputStream();
        byte[] bArr = new byte[5];
        int i3 = 0;
        int i4 = 0;
        while (i4 < 5) {
            int i5 = inputStream.read(bArr, i4, 5 - i4);
            if (i5 <= 0) {
                if (i4 <= 0) {
                    return new byte[0];
                }
                byte[] bArrCopyOf = Arrays.copyOf(bArr, i4);
                p۰۴۵m2.j.e(bArrCopyOf, "copyOf(...)");
                return bArrCopyOf;
            }
            i4 += i5;
        }
        int i6 = ((bArr[3] & 255) << 8) | (bArr[4] & 255);
        if ((bArr[0] & 255) != 22 || i6 <= 0 || i6 > 16384) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(1024);
            byteArrayOutputStream.write(bArr);
            socket.setSoTimeout(45);
            byte[] bArr2 = new byte[16384];
            try {
                int i7 = inputStream.read(bArr2);
                if (i7 > 0) {
                    byteArrayOutputStream.write(bArr2, 0, i7);
                }
            } catch (Throwable unused) {
            }
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            p۰۴۵m2.j.e(byteArray, "toByteArray(...)");
            return byteArray;
        }
        byte[] bArr3 = new byte[i6 + 5];
        System.arraycopy(bArr, 0, bArr3, 0, 5);
        while (i3 < i6) {
            int i8 = inputStream.read(bArr3, i3 + 5, Math.min(16384, i6 - i3));
            if (i8 <= 0) {
                break;
            }
            i3 += i8;
        }
        if (i3 == i6) {
            return bArr3;
        }
        byte[] bArrCopyOf2 = Arrays.copyOf(bArr3, i3 + 5);
        p۰۴۵m2.j.e(bArrCopyOf2, "copyOf(...)");
        return bArrCopyOf2;
    }

    public static boolean e(byte[] bArr, String str) {
        if (bArr.length < str.length()) {
            return false;
        }
        int length = str.length();
        for (int i3 = 0; i3 < length; i3++) {
            if (bArr[i3] != ((byte) str.charAt(i3))) {
                return false;
            }
        }
        return true;
    }

    public final InetAddress c(String str) throws UnknownHostException {
        Object next;
        p۰۴۵m2.j.f(str, "host");
        String strO = p۰۷۱u2.g.O(p۰۷۱u2.g.N(p۰۷۱u2.g.d0(str).toString(), "["), "]");
        AtomicReference atomicReference = this.f۴۳۱۴g;
        Y1.g gVar = (Y1.g) atomicReference.get();
        if (gVar != null) {
            String str2 = (String) gVar.f۶۷۶۱h;
            InetAddress inetAddress = (InetAddress) gVar.f۶۷۶۲i;
            if (p۰۴۵m2.j.a(str2, strO)) {
                return inetAddress;
            }
        }
        ConcurrentHashMap concurrentHashMap = f۴۳۰۶p;
        InetAddress inetAddress2 = (InetAddress) concurrentHashMap.get(strO);
        if (inetAddress2 != null) {
            atomicReference.set(new Y1.g(strO, inetAddress2));
            return inetAddress2;
        }
        for (int i3 = 0; i3 < strO.length(); i3++) {
            char cCharAt = strO.charAt(i3);
            if (!Character.isDigit(cCharAt) && cCharAt != '.') {
                if (p۰۷۱u2.g.y(strO, ":", false)) {
                    break;
                }
                try {
                    InetAddress[] allByName = InetAddress.getAllByName(strO);
                    p۰۴۵m2.j.c(allByName);
                    ArrayList arrayList = new ArrayList();
                    for (InetAddress inetAddress3 : allByName) {
                        String hostAddress = inetAddress3.getHostAddress();
                        if (hostAddress == null) {
                            hostAddress = "";
                        }
                        if (!m.d(hostAddress)) {
                            arrayList.add(inetAddress3);
                        }
                    }
                    Iterator it = arrayList.iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!(((InetAddress) next) instanceof Inet4Address));
                    InetAddress inetAddress4 = (InetAddress) next;
                    if (inetAddress4 == null) {
                        inetAddress4 = (InetAddress) Z1.n.f0(arrayList);
                    }
                    if (inetAddress4 != null) {
                        concurrentHashMap.put(strO, inetAddress4);
                        atomicReference.set(new Y1.g(strO, inetAddress4));
                        return inetAddress4;
                    }
                } catch (Throwable unused) {
                }
                Iterator it2 = Z1.o.S(A.k.g("https://1.1.1.1/dns-query?name=", strO, "&type=A"), A.k.g("https://8.8.8.8/resolve?name=", strO, "&type=A"), A.k.g("https://9.9.9.9:5053/dns-query?name=", strO, "&type=A")).iterator();
                while (it2.hasNext()) {
                    try {
                        JSONObject jSONObjectA = m.a((String) it2.next());
                        JSONArray jSONArrayOptJSONArray = jSONObjectA != null ? jSONObjectA.optJSONArray("Answer") : null;
                        if (jSONArrayOptJSONArray != null) {
                            int length = jSONArrayOptJSONArray.length();
                            for (int i4 = 0; i4 < length; i4++) {
                                JSONObject jSONObject = jSONArrayOptJSONArray.getJSONObject(i4);
                                if (jSONObject.optInt("type") == 1) {
                                    String strOptString = jSONObject.optString("data", "");
                                    p۰۴۵m2.j.e(strOptString, "optString(...)");
                                    String string = p۰۷۱u2.g.d0(strOptString).toString();
                                    if (!m.d(string)) {
                                        InetAddress byName = InetAddress.getByName(string);
                                        concurrentHashMap.put(strO, byName);
                                        atomicReference.set(new Y1.g(strO, byName));
                                        p۰۴۵m2.j.c(byName);
                                        return byName;
                                    }
                                }
                            }
                        } else {
                            continue;
                        }
                    } catch (Throwable unused2) {
                    }
                }
                InetAddress byName2 = InetAddress.getByName(strO);
                p۰۴۵m2.j.e(byName2, "getByName(...)");
                return byName2;
            }
        }
        InetAddress byName3 = InetAddress.getByName(strO);
        atomicReference.set(new Y1.g(strO, byName3));
        p۰۴۵m2.j.c(byName3);
        return byName3;
    }

    public final void d() throws IOException {
        if (this.f۴۳۱۵h.compareAndSet(false, true)) {
            AlanNativeSocket.ensureLoaded();
            ServerSocket serverSocket = new ServerSocket();
            serverSocket.setReuseAddress(true);
            try {
                serverSocket.bind(new InetSocketAddress("127.0.0.1", this.f۴۳۰۸a), 128);
            } catch (BindException unused) {
                p۰۴۱l2.c cVar = this.f۴۳۱۲e;
                if (cVar != null) {
                    cVar.i("[Bridge] Port " + this.f۴۳۰۸a + " busy (EADDRINUSE) -> auto-allocating ephemeral port");
                }
                serverSocket.bind(new InetSocketAddress("127.0.0.1", 0), 128);
            }
            this.f۴۳۲۲o = serverSocket.getLocalPort();
            this.f۴۳۱۷j = serverSocket;
            p۰۴۱l2.c cVar2 = this.f۴۳۱۲e;
            if (cVar2 != null) {
                cVar2.i("[Bridge] Active 127.0.0.1:" + this.f۴۳۲۲o + " (RX=512KB, TX=96KB, MSS=1220)");
            }
            this.f۴۳۲۱n.execute(new N(this, 1, serverSocket));
        }
    }

    public final void f() {
        this.f۴۳۱۵h.set(false);
        try {
            ServerSocket serverSocket = this.f۴۳۱۷j;
            if (serverSocket != null) {
                serverSocket.close();
            }
        } catch (Throwable unused) {
        }
        this.f۴۳۱۷j = null;
        ConcurrentHashMap concurrentHashMap = this.f۴۳۱۸k;
        Set setKeySet = concurrentHashMap.keySet();
        p۰۴۵m2.j.e(setKeySet, "<get-keys>(...)");
        List listZ0 = Z1.n.z0(setKeySet);
        concurrentHashMap.clear();
        for (Object obj : listZ0) {
            p۰۴۵m2.j.e(obj, "next(...)");
            Socket socket = (Socket) obj;
            try {
                socket.shutdownInput();
            } catch (Throwable unused2) {
            }
            try {
                socket.shutdownOutput();
            } catch (Throwable unused3) {
            }
            try {
                socket.close();
            } catch (Throwable unused4) {
            }
        }
        try {
            this.f۴۳۲۱n.shutdownNow();
        } catch (Throwable unused5) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x016e  */
    public final boolean g(Socket socket, OutputStream outputStream, byte[] bArr, int i3, f fVar, int i4, long j3, int i5, int i6, boolean z3) throws IOException {
        int iC;
        boolean z4;
        if (i3 <= 0) {
            return z3;
        }
        String str = fVar.f۴۲۹۰u;
        boolean zA = p۰۴۵m2.j.a(str, "regional_pmtu_1180");
        AtomicLong atomicLong = this.f۴۳۱۹l;
        int i7 = 0;
        if ((zA || p۰۴۵m2.j.a(str, "anti_16kb_flow_stall")) && j3 <= 65536) {
            int i8 = p۰۴۵m2.j.a(str, "regional_pmtu_1180") ? 1140 : 880;
            if (i3 > i8) {
                int i9 = 0;
                while (i7 < i3) {
                    p2.d.f۹۹۹۵h.getClass();
                    int iS = X.k.s(p2.d.f۹۹۹۶i.c(-40, 21) + i8, 360, i8);
                    int i10 = i3 - i7;
                    if (iS > i10) {
                        iS = i10;
                    }
                    outputStream.write(bArr, i7, iS);
                    i7 += iS;
                    i9++;
                    if (i7 < i3 && i9 % 4 == 0) {
                        try {
                            Thread.sleep(0L, 400000);
                        } catch (Throwable unused) {
                        }
                    }
                }
            } else {
                outputStream.write(bArr, 0, i3);
            }
        } else {
            if (p۰۴۵m2.j.a(str, "fastpath_nic_offload_bypass")) {
                if (z3 || (j3 < 16384 && i4 < 4)) {
                    z4 = z3;
                } else {
                    try {
                        socket.setSendBufferSize(393216);
                    } catch (Throwable unused2) {
                    }
                    z4 = true;
                }
                if (z4) {
                    outputStream.write(bArr, 0, i3);
                    atomicLong.addAndGet(i3);
                    return true;
                }
            }
            if (!p۰۴۵m2.j.a(str, "cwnd_token_bucket") || j3 > 49152 || i3 <= 900) {
                boolean z5 = 2 <= i4 && i4 < 6;
                int i11 = fVar.f۴۲۸۸s;
                if (z5 && i3 > 360 && j3 <= 32768 && i11 > 0) {
                    int iMin = Math.min(i11, Math.max(280, i5 * 2));
                    int i12 = 0;
                    int i13 = 0;
                    while (i12 < i3) {
                        int iMin2 = Math.min(40, i6);
                        if (iMin2 > 0) {
                            p2.d.f۹۹۹۵h.getClass();
                            iC = p2.d.f۹۹۹۶i.c(-iMin2, iMin2 + 1);
                        } else {
                            iC = 0;
                        }
                        int iS2 = X.k.s(iC + iMin, 200, 1280);
                        int i14 = i3 - i12;
                        if (iS2 > i14) {
                            iS2 = i14;
                        }
                        outputStream.write(bArr, i12, iS2);
                        i12 += iS2;
                        i13++;
                        if (i12 < i3 && i13 % 3 == 0) {
                            try {
                                Thread.sleep(0L, 600000);
                            } catch (Throwable unused3) {
                            }
                        }
                    }
                } else if (i3 <= 1420 || i11 <= 0 || j3 > 65536) {
                    outputStream.write(bArr, 0, i3);
                } else {
                    int iS3 = X.k.s(i11, 512, 1380);
                    while (i7 < i3) {
                        p2.d.f۹۹۹۵h.getClass();
                        int iS4 = X.k.s(p2.d.f۹۹۹۶i.c(-28, 29) + iS3, 420, 1380);
                        int i15 = i3 - i7;
                        if (iS4 > i15) {
                            iS4 = i15;
                        }
                        outputStream.write(bArr, i7, iS4);
                        i7 += iS4;
                    }
                }
            } else {
                int i16 = 0;
                while (i7 < i3) {
                    p2.d.f۹۹۹۵h.getClass();
                    int iC2 = p2.d.f۹۹۹۶i.c(880, 1121);
                    int i17 = i3 - i7;
                    if (iC2 > i17) {
                        iC2 = i17;
                    }
                    outputStream.write(bArr, i7, iC2);
                    i7 += iC2;
                    i16++;
                    if (i7 < i3 && i16 % 3 == 0) {
                        try {
                            Thread.sleep(0L, 500000);
                        } catch (Throwable unused4) {
                        }
                    }
                }
            }
        }
        atomicLong.addAndGet(i3);
        return z3;
    }
}
