package p۰۳۳j1;

import B.X;
import B.e0;
import E.D0;
import F2.g;
import X.d;
import android.content.Context;
import java.util.List;
import p۰۲۲g1.C۰۵۶۴d;
import p۰۲۲g1.P;
import p۰۲۹i1.f;
import p۰۴۱l2.c;
import p۰۴۵m2.j;
import p۰۶۳s2.e;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f۸۶۶۹a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f۸۶۷۰b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final InterfaceC۰۸۸۲y f۸۶۷۱c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f۸۶۷۲d = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile X f۸۶۷۳e;

    public b(String str, c cVar, InterfaceC۰۸۸۲y r3) {
        this.f۸۶۶۹a = str;
        this.f۸۶۷۰b = cVar;
        this.f۸۶۷۱c = r3;
    }

    public final X a(Context context, e eVar) {
        X x3;
        j.f(eVar, "property");
        X x4 = this.f۸۶۷۳e;
        if (x4 != null) {
            return x4;
        }
        synchronized (this.f۸۶۷۲d) {
            try {
                if (this.f۸۶۷۳e == null) {
                    Context applicationContext = context.getApplicationContext();
                    c cVar = this.f۸۶۷۰b;
                    j.e(applicationContext, "applicationContext");
                    List list = (List) cVar.i(applicationContext);
                    InterfaceC۰۸۸۲y r3 = this.f۸۶۷۱c;
                    e0 e0Var = new e0(applicationContext, 6, this);
                    j.f(list, "migrations");
                    j.f(r3, "scope");
                    this.f۸۶۷۳e = new X(new X(new P(new f(g.f۲۱۱۶a, new D0(e0Var, 2)), d.F(new C۰۵۶۴d(list, null)), new V2.d(15), r3)));
                }
                x3 = this.f۸۶۷۳e;
                j.c(x3);
            } catch (Throwable th) {
                throw th;
            }
        }
        return x3;
    }
}
