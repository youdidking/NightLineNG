package com.youdidking.nightlineng;

import B.X;
import B2.e;
import E1.r;
import E1.s;
import E1.t;
import E1.v;
import H1.AbstractC۰۲۴۲g;
import H1.AbstractC۰۲۴۳h;
import H1.C۰۲۳۸c;
import H1.C۰۲۳۹d;
import H1.H;
import H1.m;
import H1.n;
import H1.o;
import H1.x;
import I1.AbstractC۰۲۷۲g1;
import I1.C1;
import I1.E;
import I1.I1;
import I1.J1;
import J1.AbstractC۰۳۳۱g;
import J1.p;
import X.k;
import Y0.d;
import Y1.i;
import android.content.Context;
import android.content.IntentFilter;
import com.youdidking.nightlineng.data.local.NightLineDatabase;
import java.util.List;
import java.util.Locale;
import p۰۲۲g1.InterfaceC۰۵۶۹i;
import p۰۳۶k0.c;
import p۰۳۷k1.b;
import p۰۴۵m2.j;
import p۰۷۸w2.AbstractC۰۸۸۳z;
import p۰۷۸w2.C۰۸۷۹v;
import p۰۷۸w2.F;
import p۰۹۰z2.V;

/* JADX INFO: loaded from: classes.dex */
public final class NightLineApp extends Hilt_NightLineApp {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ int f۷۹۲۴i = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final e f۷۹۲۵h = AbstractC۰۸۸۳z.a(k.I(AbstractC۰۸۸۳z.b(), F.f۱۱۶۷۷b).k(new E1.a(C۰۸۷۹v.f۱۱۷۶۱h, 1)));

    public interface a {
    }

    @Override // com.youdidking.nightlineng.Hilt_NightLineApp, android.app.Application
    public final void onCreate() {
        Object objS;
        Object objS2;
        Object objS3;
        int i3 = 0;
        int i4 = 1;
        super.onCreate();
        if (!C1.f۳۴۲۷b) {
            C1.f۳۴۲۷b = true;
            final Context applicationContext = getApplicationContext();
            C1.f۳۴۲۸c = applicationContext;
            try {
                j.c(applicationContext);
                objS3 = C1.m(applicationContext);
            } catch (Throwable th) {
                objS3 = d.s(th);
            }
            if (objS3 instanceof i) {
                objS3 = "";
            }
            C1.f۳۴۲۹d = (String) objS3;
            final Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
            Thread.setDefaultUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() { // from class: I1.G
                @Override // java.lang.Thread.UncaughtExceptionHandler
                public final void uncaughtException(Thread thread, Throwable th2) {
                    Context context = applicationContext;
                    try {
                        p۰۴۵m2.j.c(context);
                        p۰۴۵m2.j.c(thread);
                        p۰۴۵m2.j.c(th2);
                        C1.L0(context, thread, th2);
                    } catch (Throwable unused) {
                    }
                    Thread.UncaughtExceptionHandler uncaughtExceptionHandler = defaultUncaughtExceptionHandler;
                    if (uncaughtExceptionHandler != null) {
                        uncaughtExceptionHandler.uncaughtException(thread, th2);
                    }
                }
            });
        }
        if (!C1.m(this).equals(getPackageName())) {
            List list = AbstractC۰۲۷۲g1.f۳۷۲۳a;
            if (AbstractC۰۲۷۲g1.f۳۷۲۴b == null) {
                AbstractC۰۲۷۲g1.f۳۷۲۴b = AbstractC۰۲۷۲g1.a(this);
                return;
            }
            return;
        }
        e eVar = m.f۳۱۸۱a;
        InterfaceC۰۵۶۹i r3 = m.f۳۱۸۳c;
        c2.j jVar = c2.j.f۷۹۱۸h;
        if (r3 == null) {
            Context applicationContext2 = getApplicationContext();
            j.e(applicationContext2, "getApplicationContext(...)");
            X xA = n.f۳۱۸۷b.a(applicationContext2, n.f۳۱۸۶a[0]);
            m.f۳۱۸۳c = xA;
            try {
                objS2 = (b) AbstractC۰۸۸۳z.u(jVar, new H1.j(xA, null));
            } catch (Throwable th2) {
                objS2 = d.s(th2);
            }
            if (objS2 instanceof i) {
                objS2 = null;
            }
            b bVar = (b) objS2;
            V v3 = m.f۳۱۸۴d;
            o oVarD = bVar != null ? m.d(bVar) : new o(-3, j.a(Locale.getDefault().getLanguage(), "fa"));
            v3.getClass();
            v3.l(null, oVarD);
            AbstractC۰۸۸۳z.r(m.f۳۱۸۱a, null, 0, new H1.i(xA, null), 3);
        }
        AbstractC۰۲۷۲g1.b(this);
        List list2 = AbstractC۰۳۳۱g.f۴۱۵۲a;
        AbstractC۰۳۳۱g.f۴۱۵۳b = getApplicationContext().getFilesDir();
        e eVar2 = AbstractC۰۲۴۲g.f۳۱۶۵a;
        if (AbstractC۰۲۴۲g.f۳۱۶۷c == null) {
            Context applicationContext3 = getApplicationContext();
            j.e(applicationContext3, "getApplicationContext(...)");
            X xA2 = AbstractC۰۲۴۳h.f۳۱۷۰b.a(applicationContext3, AbstractC۰۲۴۳h.f۳۱۶۹a[0]);
            AbstractC۰۲۴۲g.f۳۱۶۷c = xA2;
            try {
                objS = (b) AbstractC۰۸۸۳z.u(jVar, new C۰۲۳۹d(xA2, null));
            } catch (Throwable th3) {
                objS = d.s(th3);
            }
            if (objS instanceof i) {
                objS = null;
            }
            b bVar2 = (b) objS;
            V v4 = AbstractC۰۲۴۲g.f۳۱۶۸d;
            p pVarB = bVar2 != null ? AbstractC۰۲۴۲g.b(bVar2) : new p();
            v4.getClass();
            v4.l(null, pVarB);
            AbstractC۰۸۸۳z.r(AbstractC۰۲۴۲g.f۳۱۶۵a, null, 0, new C۰۲۳۸c(xA2, null), 3);
        }
        NightLineDatabase nightLineDatabase = (NightLineDatabase) ((E1.i) ((a) c.b0(this, a.class))).f۱۸۵۱c.get();
        x xVar = new x(nightLineDatabase);
        p۰۴۱l2.c cVar = E.f۳۴۳۵a;
        E.f۳۴۳۸d = new r(this, i3, xVar);
        H h3 = H.f۳۰۵۰a;
        H.f۳۰۵۱b = nightLineDatabase.subscriptionDao();
        AbstractC۰۸۸۳z.r(this.f۷۹۲۵h, null, 0, new v(xVar, null), 3);
        boolean z3 = J1.f۳۵۱۱a;
        if (!J1.f۳۵۱۱a) {
            J1.f۳۵۱۱a = true;
            Context applicationContext4 = getApplicationContext();
            I1 i5 = new I1(i4);
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("com.youdidking.nightlineng.bridge.STATE");
            intentFilter.addAction("com.youdidking.nightlineng.bridge.LOG");
            p۰۵۳o2.a.m0(applicationContext4, i5, intentFilter);
            j.c(applicationContext4);
            J1.a(applicationContext4);
        }
        AbstractC۰۸۸۳z.r(this.f۷۹۲۵h, null, 0, new t(this, null), 3);
        AbstractC۰۸۸۳z.r(this.f۷۹۲۵h, null, 0, new s(this, null), 3);
    }
}
