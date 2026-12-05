package G0;

import android.content.Context;
import android.graphics.Typeface;
import android.net.ConnectivityManager;
import android.os.Build;
import android.system.OsConstants;
import android.util.TypedValue;
import java.net.InetSocketAddress;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import libv2ray.ProcessFinder;
import p۰۷۸w2.C۰۸۶۵g;

/* JADX INFO: renamed from: G0.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۱۶۲b implements ProcessFinder, p۰۴۰l1.h {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Context f۲۴۰۵h;

    @Override // p۰۴۰l1.h
    public void a(X.d dVar) {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new p۰۴۰l1.a("EmojiCompatInitializer"));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        threadPoolExecutor.execute(new J1.r(this, dVar, threadPoolExecutor, 1));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object b(F f3, c2.d dVar) throws Throwable {
        C۰۱۶۱a r3;
        C۰۱۶۲b r4;
        if (dVar instanceof C۰۱۶۱a) {
            r3 = (C۰۱۶۱a) dVar;
            int i3 = r3.f۲۴۰۴l;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                r3.f۲۴۰۴l = i3 - Integer.MIN_VALUE;
            } else {
                r3 = new C۰۱۶۱a(this, dVar);
            }
        } else {
            r3 = new C۰۱۶۱a(this, dVar);
        }
        Object objS = r3.f۲۴۰۲j;
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i4 = r3.f۲۴۰۴l;
        if (i4 == 0) {
            Y0.d.T(objS);
            if (!(f3 instanceof F)) {
                throw new IllegalArgumentException("Unknown font type: " + f3);
            }
            r3.f۲۴۰۰h = this;
            r3.f۲۴۰۱i = f3;
            r3.f۲۴۰۴l = 2;
            C۰۸۶۵g r7 = new C۰۸۶۵g(1, X.k.C(r3));
            r7.t();
            int i5 = f3.f۲۳۸۵a;
            p۰۸۷z.s sVar = new p۰۸۷z.s(r7, 5, f3);
            int i6 = V0.k.f۶۵۹۸a;
            Context context = this.f۲۴۰۵h;
            if (context.isRestricted()) {
                sVar.s(-4);
            } else {
                V0.k.a(context, i5, new TypedValue(), sVar);
            }
            objS = r7.s();
            if (objS == aVar) {
                return aVar;
            }
            r4 = this;
        } else {
            if (i4 == 1) {
                Y0.d.T(objS);
                return objS;
            }
            if (i4 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f3 = r3.f۲۴۰۱i;
            r4 = r3.f۲۴۰۰h;
            Y0.d.T(objS);
        }
        return p۰۳۶k0.c.y0((Typeface) objS, f3.f۲۳۸۸d, r4.f۲۴۰۵h);
    }

    public Typeface c(F f3) {
        Object objS;
        Typeface typefaceA;
        if (!(f3 instanceof F)) {
            return null;
        }
        int i3 = f3.f۲۳۸۹e;
        boolean zO = p۰۵۳o2.a.O(i3, 0);
        Context context = this.f۲۴۰۵h;
        if (zO) {
            typefaceA = p۰۳۶k0.c.A(f3, context);
        } else {
            if (!p۰۵۳o2.a.O(i3, 1)) {
                if (p۰۵۳o2.a.O(i3, 2)) {
                    throw new UnsupportedOperationException("Unsupported Async font load path");
                }
                throw new IllegalArgumentException("Unknown loading type " + ((Object) p۰۵۳o2.a.v0(f3.f۲۳۸۹e)));
            }
            try {
                objS = p۰۳۶k0.c.A(f3, context);
            } catch (Throwable th) {
                objS = Y0.d.s(th);
            }
            typefaceA = (Typeface) (objS instanceof Y1.i ? null : objS);
        }
        return p۰۳۶k0.c.y0(typefaceA, f3.f۲۳۸۸d, context);
    }

    @Override // libv2ray.ProcessFinder
    public long findProcessByConnection(String str, String str2, long j3, String str3, long j4) {
        Context context;
        ConnectivityManager connectivityManager;
        int i3;
        p۰۴۵m2.j.f(str, "network");
        p۰۴۵m2.j.f(str2, "srcIP");
        p۰۴۵m2.j.f(str3, "destIP");
        if (Build.VERSION.SDK_INT < 29 || (context = this.f۲۴۰۵h) == null || (connectivityManager = (ConnectivityManager) context.getSystemService(ConnectivityManager.class)) == null) {
            return -1L;
        }
        if (str.equals("tcp")) {
            i3 = OsConstants.IPPROTO_TCP;
        } else {
            if (!str.equals("udp")) {
                return -1L;
            }
            i3 = OsConstants.IPPROTO_UDP;
        }
        if (p۰۷۱u2.g.H(str3) || j4 == 0) {
            return -1L;
        }
        try {
            return connectivityManager.getConnectionOwnerUid(i3, new InetSocketAddress(str2, (int) j3), new InetSocketAddress(str3, (int) j4));
        } catch (Exception unused) {
            return -1L;
        }
    }

    public C۰۱۶۲b(Context context, int i3) {
        switch (i3) {
            case 3:
                this.f۲۴۰۵h = context.getApplicationContext();
                break;
            default:
                this.f۲۴۰۵h = context.getApplicationContext();
                break;
        }
    }
}
