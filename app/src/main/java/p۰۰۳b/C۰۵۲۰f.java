package p۰۰۳b;

import H.Y0;
import android.window.OnBackInvokedDispatcher;
import androidx.lifecycle.EnumC۰۵۰۱n;
import androidx.lifecycle.InterfaceC۰۵۰۶t;
import androidx.lifecycle.r;
import p۰۴۱l2.a;
import p۰۴۵m2.j;

/* JADX INFO: renamed from: b.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C۰۵۲۰f implements r {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۷۶۵۱h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f۷۶۵۲i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f۷۶۵۳j;

    public /* synthetic */ C۰۵۲۰f(Object obj, int i3, Object obj2) {
        this.f۷۶۵۱h = i3;
        this.f۷۶۵۲i = obj;
        this.f۷۶۵۳j = obj2;
    }

    @Override // androidx.lifecycle.r
    public final void e(InterfaceC۰۵۰۶t r3, EnumC۰۵۰۱n r4) {
        switch (this.f۷۶۵۱h) {
            case 0:
                D d3 = (D) this.f۷۶۵۲i;
                j.f(d3, "$dispatcher");
                l lVar = (l) this.f۷۶۵۳j;
                j.f(lVar, "this$0");
                if (r4 == EnumC۰۵۰۱n.ON_CREATE) {
                    OnBackInvokedDispatcher onBackInvokedDispatcherA = C۰۵۲۱g.f۷۶۵۴a.a(lVar);
                    j.f(onBackInvokedDispatcherA, "invoker");
                    d3.f۷۶۳۲e = onBackInvokedDispatcherA;
                    d3.e(d3.f۷۶۳۴g);
                }
                break;
            default:
                if (r4 == ((EnumC۰۵۰۱n) this.f۷۶۵۲i)) {
                    ((a) ((Y0) this.f۷۶۵۳j).getValue()).invoke();
                }
                break;
        }
    }
}
