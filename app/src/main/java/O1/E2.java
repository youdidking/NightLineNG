package O1;

import H.InterfaceC۰۱۸۲d0;
import android.content.Context;
import android.content.Intent;
import java.util.List;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: loaded from: classes.dex */
public final class E2 extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۴۸۱۳h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f۴۸۱۴i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ String f۴۸۱۵j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ H.Y0 f۴۸۱۶k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Context f۴۸۱۷l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E2(String str, InterfaceC۰۱۸۲d0 r3, Context context, c2.d dVar) {
        super(2, dVar);
        this.f۴۸۱۵j = str;
        this.f۴۸۱۶k = r3;
        this.f۴۸۱۷l = context;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        E2 e3 = new E2(this.f۴۸۱۵j, (InterfaceC۰۱۸۲d0) this.f۴۸۱۶k, this.f۴۸۱۷l, dVar);
        e3.f۴۸۱۴i = obj;
        return e3;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((E2) create((InterfaceC۰۸۸۲y) obj, (c2.d) obj2)).invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i3 = this.f۴۸۱۳h;
        if (i3 == 0) {
            Y0.d.T(obj);
            InterfaceC۰۸۸۲y r4 = (InterfaceC۰۸۸۲y) this.f۴۸۱۴i;
            H1.t tVar = H1.t.f۳۲۸۵a;
            this.f۴۸۱۴i = r4;
            this.f۴۸۱۳h = 1;
            obj = tVar.a(this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Y0.d.T(obj);
        }
        String str = (String) obj;
        List list = S2.f۵۱۸۵a;
        if (((List) this.f۴۸۱۶k.getValue()).isEmpty()) {
            p۰۹۰z2.G g3 = M1.w.f۴۵۶۲a;
            M1.w.c(this.f۴۸۱۵j);
        }
        Context context = this.f۴۸۱۷l;
        try {
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setType("application/json");
            intent.putExtra("android.intent.extra.TEXT", str);
            context.startActivity(Intent.createChooser(intent, null));
        } catch (Throwable th) {
            Y0.d.s(th);
        }
        return Y1.n.f۶۷۷۲a;
    }
}
