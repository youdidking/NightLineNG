package I1;

import java.io.IOException;
import java.net.ConnectException;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.List;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: renamed from: I1.d1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC۰۲۶۳d1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final List f۳۶۸۸a = Z1.o.S("https://api.devices.cloudflare.com", "https://api.cloudflareclient.com");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ReentrantLock f۳۶۸۹b = new ReentrantLock();

    public static C۰۲۵۴a1 a() {
        D d3 = (D) E.f۳۴۴۱g.getValue();
        int i3 = E.f۳۴۴۴j;
        String str = H1.m.a().f۳۲۲۶g0;
        String str2 = H1.m.a().f۳۲۲۸h0;
        p۰۴۵m2.j.f(d3, "state");
        p۰۴۵m2.j.f(str, "socksUsername");
        p۰۴۵m2.j.f(str2, "socksPassword");
        C۰۲۵۴a1 r5 = null;
        C۰۳۲۳z r3 = d3 instanceof C۰۳۲۳z ? (C۰۳۲۳z) d3 : null;
        if (r3 != null) {
            if (1 <= i3 && i3 < 65536) {
                String string = p۰۷۱u2.g.d0(str).toString();
                boolean z3 = r3.f۳۹۷۶b != K.f۳۵۱۵j && string.length() > 0;
                if (!z3) {
                    string = "";
                }
                r5 = new C۰۲۵۴a1(i3, string, z3 ? p۰۷۱u2.g.d0(str2).toString() : "");
            }
        }
        return r5;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00b6 A[Catch: all -> 0x005c, TryCatch #3 {all -> 0x005c, blocks: (B:3:0x0006, B:10:0x001f, B:19:0x0065, B:20:0x006c, B:22:0x0072, B:41:0x00a0, B:43:0x00a6, B:47:0x00b1, B:48:0x00b2, B:50:0x00b6, B:51:0x00bd, B:52:0x00d2, B:11:0x002c, B:12:0x0039, B:13:0x0046, B:15:0x004f, B:18:0x005f, B:26:0x0081, B:28:0x008a, B:30:0x008f, B:39:0x009c, B:40:0x009f, B:27:0x0086, B:37:0x009a), top: B:60:0x0006, inners: #0 }] */
    public static Object b(p۰۴۱l2.c cVar) {
        List<EnumC۰۲۹۷p> listS;
        ReentrantLock reentrantLock = f۳۶۸۹b;
        reentrantLock.lock();
        try {
            C۰۲۵۴a1 r3 = a();
            H1.o oVarA = H1.m.a();
            Set set = C۰۳۰۰q.f۳۸۸۶a;
            boolean zA = C۰۳۰۰q.a(oVarA);
            int i3 = oVarA.f۳۲۲۹i;
            if (!zA) {
                listS = r3 != null ? Z1.o.S(EnumC۰۲۹۷p.f۳۸۷۶i, EnumC۰۲۹۷p.f۳۸۷۵h) : X.d.F(EnumC۰۲۹۷p.f۳۸۷۵h);
            } else if (r3 == null) {
                listS = X.d.F(EnumC۰۲۹۷p.f۳۸۷۵h);
            } else if (i3 != 1) {
                listS = i3 != 2 ? Z1.o.S(EnumC۰۲۹۷p.f۳۸۷۶i, EnumC۰۲۹۷p.f۳۸۷۵h) : Z1.o.S(EnumC۰۲۹۷p.f۳۸۷۶i, EnumC۰۲۹۷p.f۳۸۷۵h);
            } else {
                listS = Z1.o.S(EnumC۰۲۹۷p.f۳۸۷۵h, EnumC۰۲۹۷p.f۳۸۷۶i);
            }
            int i4 = 0;
            IOException iOException = null;
            for (EnumC۰۲۹۷p r10 : listS) {
                int i5 = i4 + 1;
                try {
                    C۰۲۶۰c1 r12 = new C۰۲۶۰c1(r10 == EnumC۰۲۹۷p.f۳۸۷۶i ? r3 : null);
                    try {
                        Object objI = cVar.i(r12);
                        X.d.q(r12, null);
                        if (zA) {
                            d(r10, i3);
                        }
                        reentrantLock.unlock();
                        return objI;
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            X.d.q(r12, th);
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    if (!c(th3)) {
                        throw th3;
                    }
                    if (i4 == Z1.o.R(listS)) {
                        iOException = th3;
                        if (iOException == null) {
                            iOException = new IOException("Registration API unreachable");
                        }
                        throw new C۰۲۶۶e1("Registration API unreachable: " + iOException.getMessage(), iOException);
                    }
                    i4 = i5;
                    iOException = th3;
                }
            }
            if (iOException == null) {
                iOException = new IOException("Registration API unreachable");
            }
            throw new C۰۲۶۶e1("Registration API unreachable: " + iOException.getMessage(), iOException);
        } catch (Throwable th4) {
            reentrantLock.unlock();
            throw th4;
        }
    }

    public static boolean c(Throwable th) {
        while (th != null) {
            if ((th instanceof ConnectException) || (th instanceof UnknownHostException) || (th instanceof SocketTimeoutException) || (th instanceof SocketException)) {
                return true;
            }
            th = th.getCause();
        }
        return false;
    }

    public static void d(EnumC۰۲۹۷p r3, int i3) {
        Set set = C۰۳۰۰q.f۳۸۸۶a;
        p۰۴۵m2.j.f(r3, "succeeded");
        int iOrdinal = r3.ordinal();
        int i4 = 1;
        if (iOrdinal != 0) {
            if (iOrdinal != 1) {
                throw new B1.c();
            }
            i4 = 2;
        }
        if (i4 == i3) {
            return;
        }
        H1.m.e(new Z0(i4, 0));
        String str = r3 == EnumC۰۲۹۷p.f۳۸۷۵h ? "direct" : "tunnel";
        H1.m.e(new C۰۲۹۴o(3, str, ""));
        L.f۳۵۲۶a.b("REG", "Registration route remembered: ".concat(str));
    }
}
