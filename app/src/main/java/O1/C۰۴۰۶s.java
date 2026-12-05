package O1;

import J1.AbstractC۰۳۳۱g;
import J1.C۰۳۲۹e;
import J1.C۰۳۳۰f;
import android.content.Context;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: renamed from: O1.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۴۰۶s extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Context f۵۸۲۹h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۴۰۶s(Context context, c2.d dVar) {
        super(2, dVar);
        this.f۵۸۲۹h = context;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        return new C۰۴۰۶s(this.f۵۸۲۹h, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C۰۴۰۶s) create((InterfaceC۰۸۸۲y) obj, (c2.d) obj2)).invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        List<String> listF;
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        Y0.d.T(obj);
        List list = AbstractC۰۳۳۱g.f۴۱۵۲a;
        Context context = this.f۵۸۲۹h;
        p۰۴۵m2.j.f(context, "context");
        p۰۱۹f2.b<J1.x> bVar = J1.x.f۴۲۳۳q;
        ArrayList arrayList = new ArrayList(Z1.p.W(bVar));
        for (J1.x xVar : bVar) {
            List list2 = AbstractC۰۳۳۱g.f۴۱۵۲a;
            p۰۴۵m2.j.f(xVar, "protocol");
            ArrayList arrayList2 = J1.B.f۴۰۶۱a;
            J1.B.c(AbstractC۰۳۳۱g.d(context), new File(context.getFilesDir(), "aether-renewal"), new File(context.getFilesDir(), "aether-previous"));
            File fileD = AbstractC۰۳۳۱g.d(context);
            int iOrdinal = xVar.ordinal();
            if (iOrdinal == 0) {
                listF = X.d.F("aether-masque.toml");
            } else if (iOrdinal == 1) {
                listF = X.d.F("aether-wg.toml");
            } else if (iOrdinal == 2) {
                listF = Z1.o.S("aether-wg.toml", "aether-wg-secondary.toml");
            } else if (iOrdinal == 3) {
                listF = Z1.o.S("aether-masque.toml", "aether-masque-secondary.toml");
            } else {
                if (iOrdinal != 4) {
                    throw new B1.c();
                }
                listF = Z1.o.S("aether-masque.toml", "aether-masque-gool.toml");
            }
            ArrayList arrayList3 = new ArrayList(Z1.p.W(listF));
            for (String str : listF) {
                File file = new File(fileD, str);
                arrayList3.add(!file.isFile() ? new C۰۳۲۹e(str, null, false) : new C۰۳۲۹e(str, AbstractC۰۳۳۱g.a(file), true));
            }
            arrayList.add(new C۰۳۳۰f(xVar, arrayList3));
        }
        return arrayList;
    }
}
