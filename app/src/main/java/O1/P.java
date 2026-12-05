package O1;

import J1.AbstractC۰۳۳۱g;
import J1.EnumC۰۳۳۳i;
import android.content.Context;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: loaded from: classes.dex */
public final class P extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Context f۵۰۵۲h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ EnumC۰۳۳۳i f۵۰۵۳i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ List f۵۰۵۴j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۸۸۲y f۵۰۵۵k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ R.r f۵۰۵۶l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public P(Context context, EnumC۰۳۳۳i r3, List list, InterfaceC۰۸۸۲y r4, R.r rVar, c2.d dVar) {
        super(2, dVar);
        this.f۵۰۵۲h = context;
        this.f۵۰۵۳i = r3;
        this.f۵۰۵۴j = list;
        this.f۵۰۵۵k = r4;
        this.f۵۰۵۶l = rVar;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        return new P(this.f۵۰۵۲h, this.f۵۰۵۳i, this.f۵۰۵۴j, this.f۵۰۵۵k, this.f۵۰۵۶l, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((P) create((InterfaceC۰۸۸۲y) obj, (c2.d) obj2)).invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objS;
        boolean z3 = true;
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        Y0.d.T(obj);
        ArrayList arrayList = J1.B.f۴۰۶۱a;
        Context context = this.f۵۰۵۲h;
        EnumC۰۳۳۳i r7 = this.f۵۰۵۳i;
        I1.K1 k2 = new I1.K1(context, this.f۵۰۵۴j, this.f۵۰۵۵k, this.f۵۰۵۶l, 1);
        p۰۴۵m2.j.f(context, "context");
        p۰۴۵m2.j.f(r7, "kind");
        File fileD = AbstractC۰۳۳۱g.d(context);
        File file = new File(context.getFilesDir(), "aether-renewal");
        File file2 = new File(context.getFilesDir(), "aether-previous");
        J1.B.c(fileD, file, file2);
        synchronized (J1.B.f۴۰۶۲b) {
            J1.B.f۴۰۶۳c = true;
            try {
                p۰۳۴j2.k.R(file);
            } catch (Throwable th) {
                try {
                    Y0.d.s(th);
                } catch (Throwable th2) {
                    J1.B.f۴۰۶۳c = false;
                    throw th2;
                }
            }
            if (file.mkdirs() || file.isDirectory()) {
                try {
                    objS = (Boolean) k2.i(file);
                } catch (Throwable th3) {
                    objS = Y0.d.s(th3);
                }
                Object obj2 = Boolean.FALSE;
                if (objS instanceof Y1.i) {
                    objS = obj2;
                }
                if (((Boolean) objS).booleanValue()) {
                    ArrayList arrayListR0 = Z1.n.r0(J1.B.a(r7), "aether.toml");
                    File[] fileArrListFiles = file.listFiles();
                    if (fileArrListFiles != null) {
                        for (File file3 : fileArrListFiles) {
                            if (file3.isFile() && !arrayListR0.contains(file3.getName())) {
                                file3.delete();
                            }
                        }
                    }
                    List listA = J1.B.a(r7);
                    if (!(listA instanceof Collection) || !listA.isEmpty()) {
                        Iterator it = listA.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                String str = (String) it.next();
                                List list = AbstractC۰۳۳۱g.f۴۱۵۲a;
                                if (AbstractC۰۳۳۱g.a(new File(file, str)) == null) {
                                    try {
                                        p۰۳۴j2.k.R(file);
                                    } catch (Throwable th4) {
                                        Y0.d.s(th4);
                                    }
                                    I1.L.f۳۵۲۶a.b("AETHER", "Renewal incomplete (a " + r7.name() + " key file is missing or unregistered); live Aether keys untouched");
                                    J1.B.f۴۰۶۳c = false;
                                }
                            }
                        }
                    }
                    p۰۳۴j2.k.U(new File(file, "ready"), "ready\n");
                    J1.B.f۴۰۶۳c = false;
                    J1.B.c(fileD, file, file2);
                    J1.B.f۴۰۶۳c = false;
                } else {
                    try {
                        p۰۳۴j2.k.R(file);
                    } catch (Throwable th5) {
                        Y0.d.s(th5);
                    }
                    I1.L.f۳۵۲۶a.b("AETHER", "Renewal run failed; live Aether keys untouched");
                    J1.B.f۴۰۶۳c = false;
                }
            } else {
                I1.L.f۳۵۲۶a.b("AETHER", "Renewal staging dir could not be created");
                J1.B.f۴۰۶۳c = false;
            }
            z3 = false;
        }
        return Boolean.valueOf(z3);
    }
}
