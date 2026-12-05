package O1;

import android.content.Context;
import com.youdidking.nightlineng.R;
import p۰۷۸w2.AbstractC۰۸۸۳z;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: loaded from: classes.dex */
public final class E extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۴۷۹۶h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Context f۴۷۹۷i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E(Context context, c2.d dVar) {
        super(2, dVar);
        this.f۴۷۹۷i = context;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        return new E(this.f۴۷۹۷i, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((E) create((InterfaceC۰۸۸۲y) obj, (c2.d) obj2)).invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i3 = this.f۴۷۹۶h;
        Context context = this.f۴۷۹۷i;
        if (i3 == 0) {
            Y0.d.T(obj);
            D2.c cVar = p۰۷۸w2.F.f۱۱۶۷۷b;
            D d3 = new D(context, null);
            this.f۴۷۹۶h = 1;
            obj = AbstractC۰۸۸۳z.z(cVar, d3, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Y0.d.T(obj);
        }
        if (((Boolean) obj).booleanValue()) {
            p۰۹۰z2.G g3 = M1.w.f۴۵۶۲a;
            String string = context.getString(R.string.aether_clear_psiphon_done);
            p۰۴۵m2.j.e(string, "getString(...)");
            M1.w.d(string);
        }
        return Y1.n.f۶۷۷۲a;
    }
}
