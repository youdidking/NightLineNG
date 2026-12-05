package O1;

import I1.C۰۲۹۱n;
import J1.AbstractC۰۳۳۱g;
import android.content.Context;
import java.io.File;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: renamed from: O1.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۴۱۳u extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f۵۸۹۲h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Context f۵۸۹۳i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۴۱۳u(Context context, c2.d dVar) {
        super(2, dVar);
        this.f۵۸۹۳i = context;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        C۰۴۱۳u r3 = new C۰۴۱۳u(this.f۵۸۹۳i, dVar);
        r3.f۵۸۹۲h = obj;
        return r3;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C۰۴۱۳u) create((InterfaceC۰۸۸۲y) obj, (c2.d) obj2)).invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objS;
        int size;
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        Y0.d.T(obj);
        Context context = this.f۵۸۹۳i;
        try {
            C۰۲۹۱n r3 = C۰۲۹۱n.f۳۸۳۸a;
            byte[] bArrI = C۰۲۹۱n.i(context);
            if (bArrI == null) {
                throw new IllegalStateException("no Psiphon list".toString());
            }
            p۰۷۱u2.e eVar = J1.J.f۴۱۱۳a;
            File fileB = J1.J.b(bArrI, AbstractC۰۳۳۱g.d(context), new C۰۳۵۹g(28));
            Set setC = fileB != null ? J1.J.c(p۰۳۴j2.k.T(fileB)) : Z1.y.f۶۸۷۹h;
            Set setC2 = AbstractC۰۳۳۱g.c(context);
            Integer numValueOf = setC2 instanceof Collection ? Integer.valueOf(setC2.size()) : null;
            if (numValueOf != null) {
                size = setC.size() + numValueOf.intValue();
            } else {
                size = setC.size() * 2;
            }
            LinkedHashSet linkedHashSet = new LinkedHashSet(Z1.D.R(size));
            linkedHashSet.addAll(setC);
            Z1.t.Y(linkedHashSet, setC2);
            objS = Z1.n.t0(linkedHashSet);
            return objS instanceof Y1.i ? Z1.w.f۶۸۷۷h : objS;
        } catch (Throwable th) {
            objS = Y0.d.s(th);
        }
    }
}
