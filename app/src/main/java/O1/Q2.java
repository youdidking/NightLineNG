package O1;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import java.util.Iterator;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: loaded from: classes.dex */
public final class Q2 extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۵۱۲۵h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f۵۱۲۶i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Context f۵۱۲۷j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Q2(Context context, c2.d dVar) {
        super(2, dVar);
        this.f۵۱۲۷j = context;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        Q2 q3 = new Q2(this.f۵۱۲۷j, dVar);
        q3.f۵۱۲۶i = obj;
        return q3;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((Q2) create((InterfaceC۰۸۸۲y) obj, (c2.d) obj2)).invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0058  */
    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        String str;
        Object next;
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i3 = this.f۵۱۲۵h;
        if (i3 == 0) {
            Y0.d.T(obj);
            InterfaceC۰۸۸۲y r7 = (InterfaceC۰۸۸۲y) this.f۵۱۲۶i;
            Iterator it = ((Iterable) H1.H.f۳۰۵۳d.getValue()).iterator();
            do {
                str = null;
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!((H1.z) next).f۳۳۰۵c);
            H1.z zVar = (H1.z) next;
            if (zVar != null) {
                H1.H h3 = H1.H.f۳۰۵۰a;
                this.f۵۱۲۶i = r7;
                this.f۵۱۲۵h = 1;
                obj = h3.b(zVar.f۳۳۰۳a, this);
                if (obj == aVar) {
                    return aVar;
                }
            }
            if (str != null) {
                Context context = this.f۵۱۲۷j;
                try {
                    I1.X0 x3 = I1.X0.f۳۶۳۵a;
                    context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(I1.X0.s(str))));
                } catch (Throwable th) {
                    Y0.d.s(th);
                }
            }
            return Y1.n.f۶۷۷۲a;
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Y0.d.T(obj);
        str = (String) obj;
        if (str != null) {
            Context context2 = this.f۵۱۲۷j;
            I1.X0 x4 = I1.X0.f۳۶۳۵a;
            context2.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(I1.X0.s(str))));
        }
        return Y1.n.f۶۷۷۲a;
    }
}
