package O1;

import android.content.Context;
import java.io.File;
import java.util.Iterator;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: loaded from: classes.dex */
public final class H2 extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Context f۴۹۰۲h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H2(Context context, c2.d dVar) {
        super(2, dVar);
        this.f۴۹۰۲h = context;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        return new H2(this.f۴۹۰۲h, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((H2) create((InterfaceC۰۸۸۲y) obj, (c2.d) obj2)).invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objS;
        Object objI;
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        Y0.d.T(obj);
        Context context = this.f۴۹۰۲h;
        p۰۴۵m2.j.f(context, "context");
        try {
            File file = new File(new File(context.getFilesDir(), "crash"), "last_crash.txt");
            if (!file.isFile()) {
                return null;
            }
            String strT = p۰۳۴j2.k.T(file);
            if (p۰۷۱u2.g.H(strT)) {
                return null;
            }
            p۰۶۷t2.e eVarJ = p۰۷۱u2.g.J(strT);
            Iterator it = eVarJ.f۱۱۵۲۳b.iterator();
            do {
                if (!it.hasNext()) {
                    objI = null;
                    break;
                }
                objI = eVarJ.f۱۱۵۲۴c.i(it.next());
            } while (!p۰۷۱u2.n.u((String) objI, "Time: ", false));
            String str = (String) objI;
            String string = str != null ? p۰۷۱u2.g.d0(p۰۷۱u2.g.N(str, "Time: ")).toString() : null;
            if (string == null) {
                string = "";
            }
            objS = new I1.H(string, strT);
        } catch (Throwable th) {
            objS = Y0.d.s(th);
        }
        return (I1.H) (objS instanceof Y1.i ? null : objS);
    }
}
