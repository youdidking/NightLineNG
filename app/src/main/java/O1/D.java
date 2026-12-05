package O1;

import J1.AbstractC۰۳۳۱g;
import android.content.Context;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: loaded from: classes.dex */
public final class D extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Context f۴۷۸۵h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D(Context context, c2.d dVar) {
        super(2, dVar);
        this.f۴۷۸۵h = context;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        return new D(this.f۴۷۸۵h, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((D) create((InterfaceC۰۸۸۲y) obj, (c2.d) obj2)).invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        Y0.d.T(obj);
        List list = AbstractC۰۳۳۱g.f۴۱۵۲a;
        Context context = this.f۴۷۸۵h;
        p۰۴۵m2.j.f(context, "context");
        List listS = Z1.o.S(new File(context.getFilesDir(), "psiphon"), new File(context.getFilesDir(), "psiphon-probe"), new File(AbstractC۰۳۳۱g.d(context), "aether-psiphon"));
        Iterator it = listS.iterator();
        while (it.hasNext()) {
            p۰۳۴j2.k.R((File) it.next());
        }
        try {
            new File(AbstractC۰۳۳۱g.d(context), "psiphon-regions.txt").delete();
        } catch (Throwable th) {
            Y0.d.s(th);
        }
        boolean z3 = true;
        if (!listS.isEmpty()) {
            Iterator it2 = listS.iterator();
            while (it2.hasNext()) {
                if (((File) it2.next()).exists()) {
                    z3 = false;
                    break;
                }
            }
        }
        return Boolean.valueOf(z3);
    }
}
