package O1;

import I1.AbstractC۰۲۷۲g1;
import I1.C۰۲۶۴e;
import I1.C۰۲۹۱n;
import android.content.Context;
import java.io.File;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: renamed from: O1.u0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۴۱۴u0 extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Context f۵۸۹۴h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ C۰۲۶۴e f۵۸۹۵i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۴۱۴u0(C۰۲۶۴e r3, Context context, c2.d dVar) {
        super(2, dVar);
        this.f۵۸۹۴h = context;
        this.f۵۸۹۵i = r3;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        return new C۰۴۱۴u0(this.f۵۸۹۵i, this.f۵۸۹۴h, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        C۰۴۱۴u0 r3 = (C۰۴۱۴u0) create((InterfaceC۰۸۸۲y) obj, (c2.d) obj2);
        Y1.n nVar = Y1.n.f۶۷۷۲a;
        r3.invokeSuspend(nVar);
        return nVar;
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objS;
        Y1.n nVar = Y1.n.f۶۷۷۲a;
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        Y0.d.T(obj);
        C۰۲۹۱n r8 = C۰۲۹۱n.f۳۸۳۸a;
        Context context = this.f۵۸۹۴h;
        p۰۴۵m2.j.f(context, "context");
        C۰۲۶۴e r3 = this.f۵۸۹۵i;
        p۰۴۵m2.j.f(r3, "def");
        File fileH = C۰۲۹۱n.h(context);
        String str = r3.f۳۶۹۰a;
        new File(fileH, str).delete();
        C۰۲۹۱n.f(fileH, r3).delete();
        new File(fileH, str + ".part").delete();
        try {
            int iOrdinal = r3.f۳۶۹۲c.ordinal();
            if (iOrdinal != 0) {
                if (iOrdinal == 1) {
                    File fileA = AbstractC۰۲۷۲g1.a(context);
                    new File(fileA, str).delete();
                    new File(fileA, str + ".downloaded").delete();
                    AbstractC۰۲۷۲g1.b(context);
                } else if (iOrdinal != 2) {
                    throw new B1.c();
                }
                objS = nVar;
            } else {
                objS = Boolean.valueOf(new File(C۰۲۹۱n.l(context), str).delete());
            }
        } catch (Throwable th) {
            objS = Y0.d.s(th);
        }
        Throwable thA = Y1.j.a(objS);
        if (thA != null) {
            I1.L.f۳۵۲۶a.b("ASSETS", "Resetting " + str + " failed: " + thA.getMessage());
        }
        I1.L.f۳۵۲۶a.b("ASSETS", "Reset " + str + " to the bundled copy");
        return nVar;
    }
}
