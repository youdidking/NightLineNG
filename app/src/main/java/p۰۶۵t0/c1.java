package p۰۶۵t0;

import H.B0;
import H.C۰۲۱۹w0;
import Y1.n;
import android.view.View;
import c2.d;
import com.youdidking.nightlineng.R;
import p۰۱۱d2.a;
import p۰۱۵e2.i;
import p۰۴۱l2.e;
import p۰۷۸w2.InterfaceC۰۸۸۲y;
import p۰۹۰z2.H;

/* JADX INFO: loaded from: classes.dex */
public final class c1 extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۱۱۲۱۵h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ B0 f۱۱۲۱۶i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ View f۱۱۲۱۷j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(B0 b3, View view, d dVar) {
        super(2, dVar);
        this.f۱۱۲۱۶i = b3;
        this.f۱۱۲۱۷j = view;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        return new c1(this.f۱۱۲۱۶i, this.f۱۱۲۱۷j, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((c1) create((InterfaceC۰۸۸۲y) obj, (d) obj2)).invokeSuspend(n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        a aVar = a.f۸۰۵۰h;
        int i3 = this.f۱۱۲۱۵h;
        n nVar = n.f۶۷۷۲a;
        B0 b3 = this.f۱۱۲۱۶i;
        View view = this.f۱۱۲۱۷j;
        try {
            if (i3 == 0) {
                Y0.d.T(obj);
                this.f۱۱۲۱۵h = 1;
                Object objK = H.k(b3.f۲۵۷۹r, new C۰۲۱۹w0(2, null), this);
                if (objK != aVar) {
                    objK = nVar;
                }
                if (objK == aVar) {
                    return aVar;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Y0.d.T(obj);
            }
            if (l1.b(view) == b3) {
                view.setTag(R.id.androidx_compose_ui_view_composition_context, null);
            }
            return nVar;
        } catch (Throwable th) {
            if (l1.b(view) == b3) {
                view.setTag(R.id.androidx_compose_ui_view_composition_context, null);
            }
            throw th;
        }
    }
}
