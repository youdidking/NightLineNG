package O1;

import I1.AbstractC۰۲۷۲g1;
import I1.C۰۲۶۴e;
import I1.C۰۲۶۷f;
import I1.C۰۲۹۱n;
import I1.EnumC۰۲۷۰g;
import I1.EnumC۰۲۷۳h;
import android.content.Context;
import java.io.File;
import java.io.InputStream;
import java.util.LinkedHashMap;
import java.util.List;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: renamed from: O1.j0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۳۷۲j0 extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Context f۵۵۴۷h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۳۷۲j0(Context context, c2.d dVar) {
        super(2, dVar);
        this.f۵۵۴۷h = context;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        return new C۰۳۷۲j0(this.f۵۵۴۷h, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C۰۳۷۲j0) create((InterfaceC۰۸۸۲y) obj, (c2.d) obj2)).invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00a0  */
    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        Y1.g gVar;
        Object objS;
        C۰۲۶۷f r5;
        Object objS2;
        long jLongValue;
        Object objS3;
        String string;
        Long lX;
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        Y0.d.T(obj);
        List<C۰۲۶۴e> list = C۰۲۹۱n.f۳۸۴۰c;
        int iR = Z1.D.R(Z1.p.W(list));
        if (iR < 16) {
            iR = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iR);
        for (C۰۲۶۴e r3 : list) {
            String str = r3.f۳۶۹۰a;
            C۰۲۹۱n r4 = C۰۲۹۱n.f۳۸۳۸a;
            Context context = this.f۵۵۴۷h;
            p۰۴۵m2.j.f(context, "context");
            EnumC۰۲۷۰g r6 = r3.f۳۶۹۲c;
            int iOrdinal = r6.ordinal();
            String str2 = r3.f۳۶۹۰a;
            if (iOrdinal == 0) {
                File file = new File(C۰۲۹۱n.l(context), str2);
                gVar = (!file.isFile() || file.length() <= 0) ? new Y1.g(null, null) : new Y1.g(Long.valueOf(file.lastModified()), Long.valueOf(file.length()));
            } else if (iOrdinal == 1) {
                File file2 = new File(AbstractC۰۲۷۲g1.a(context), str2);
                gVar = (!file2.isFile() || file2.length() <= 0) ? new Y1.g(null, null) : new Y1.g(Long.valueOf(file2.lastModified()), Long.valueOf(file2.length()));
            } else {
                if (iOrdinal != 2) {
                    throw new B1.c();
                }
                try {
                    InputStream inputStreamOpen = context.getAssets().open("psiphon_servers.stamp");
                    try {
                        p۰۴۵m2.j.c(inputStreamOpen);
                        objS2 = new String(Y0.d.J(inputStreamOpen), p۰۷۱u2.a.f۱۱۶۰۰a);
                        X.d.q(inputStreamOpen, null);
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            X.d.q(inputStreamOpen, th);
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    objS2 = Y0.d.s(th3);
                }
                if (objS2 instanceof Y1.i) {
                    objS2 = null;
                }
                String str3 = (String) objS2;
                p۰۷۱u2.e eVar = J1.J.f۴۱۱۳a;
                if (str3 == null || (string = p۰۷۱u2.g.d0(str3).toString()) == null || (lX = p۰۷۱u2.n.x(string)) == null) {
                    jLongValue = 0;
                } else {
                    if (lX.longValue() <= 0) {
                        lX = null;
                    }
                    if (lX != null) {
                        jLongValue = lX.longValue() * ((long) 1000);
                    } else {
                        jLongValue = 0;
                    }
                }
                Long lValueOf = Long.valueOf(jLongValue);
                if (jLongValue <= 0) {
                    lValueOf = null;
                }
                try {
                    InputStream inputStreamOpen2 = context.getAssets().open("psiphon_servers.dat");
                    try {
                        long jAvailable = inputStreamOpen2.available();
                        X.d.q(inputStreamOpen2, null);
                        objS3 = Long.valueOf(jAvailable);
                    } catch (Throwable th4) {
                        try {
                            throw th4;
                        } catch (Throwable th5) {
                            X.d.q(inputStreamOpen2, th4);
                            throw th5;
                        }
                    }
                } catch (Throwable th6) {
                    objS3 = Y0.d.s(th6);
                }
                gVar = new Y1.g(lValueOf, (Long) (objS3 instanceof Y1.i ? null : objS3));
            }
            Long l3 = (Long) gVar.f۶۷۶۱h;
            Long l4 = (Long) gVar.f۶۷۶۲i;
            File fileH = C۰۲۹۱n.h(context);
            File fileG = C۰۲۹۱n.g(fileH, r3);
            if (fileG != null) {
                try {
                    objS = EnumC۰۲۷۳h.valueOf(p۰۷۱u2.g.d0(p۰۳۴j2.k.T(C۰۲۹۱n.f(fileH, r3))).toString());
                } catch (Throwable th7) {
                    objS = Y0.d.s(th7);
                }
                Object obj2 = EnumC۰۲۷۳h.f۳۷۲۷j;
                if (objS instanceof Y1.i) {
                    objS = obj2;
                }
                r5 = new C۰۲۶۷f((EnumC۰۲۷۳h) objS, Long.valueOf(fileG.lastModified()), Long.valueOf(fileG.length()));
            } else {
                r5 = new C۰۲۶۷f(EnumC۰۲۷۳h.f۳۷۲۵h, l3, l4);
            }
            if (r5.f۳۷۰۵a == EnumC۰۲۷۳h.f۳۷۲۵h && r6 == EnumC۰۲۷۰g.f۳۷۱۶i) {
                File fileA = AbstractC۰۲۷۲g1.a(context);
                File file3 = new File(fileA, str2);
                if (new File(fileA, str2 + ".downloaded").isFile() && file3.isFile() && file3.length() > 0) {
                    r5 = new C۰۲۶۷f(EnumC۰۲۷۳h.f۳۷۲۶i, Long.valueOf(file3.lastModified()), Long.valueOf(file3.length()));
                }
            }
            linkedHashMap.put(str, r5);
        }
        return linkedHashMap;
    }
}
