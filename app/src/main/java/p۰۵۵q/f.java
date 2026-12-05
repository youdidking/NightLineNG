package p۰۵۵q;

import H.InterfaceC۰۱۸۲d0;
import Y1.n;
import c2.d;
import java.util.ArrayList;
import java.util.List;
import p۰۹۰z2.InterfaceC۰۹۱۷f;

/* JADX INFO: loaded from: classes.dex */
public final class f implements InterfaceC۰۹۱۷f {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۱۰۰۰۰h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ List f۱۰۰۰۱i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۱۰۰۰۲j;

    public /* synthetic */ f(ArrayList arrayList, InterfaceC۰۱۸۲d0 r3, int i3) {
        this.f۱۰۰۰۰h = i3;
        this.f۱۰۰۰۱i = arrayList;
        this.f۱۰۰۰۲j = r3;
    }

    @Override // p۰۹۰z2.InterfaceC۰۹۱۷f
    public final Object c(Object obj, d dVar) {
        n nVar;
        j jVar = (j) obj;
        switch (this.f۱۰۰۰۰h) {
            case 0:
                boolean z3 = jVar instanceof d;
                List list = this.f۱۰۰۰۱i;
                if (z3) {
                    list.add(jVar);
                } else if (jVar instanceof e) {
                    list.remove(((e) jVar).f۹۹۹۹a);
                }
                this.f۱۰۰۰۲j.setValue(Boolean.valueOf(!list.isEmpty()));
                break;
            default:
                boolean z4 = jVar instanceof n;
                List list2 = this.f۱۰۰۰۱i;
                if (z4) {
                    list2.add(jVar);
                } else {
                    if (jVar instanceof o) {
                        nVar = ((o) jVar).f۱۰۰۱۰a;
                    } else if (jVar instanceof m) {
                        nVar = ((m) jVar).f۱۰۰۰۸a;
                    }
                    list2.remove(nVar);
                }
                this.f۱۰۰۰۲j.setValue(Boolean.valueOf(!list2.isEmpty()));
                break;
        }
        return n.f۶۷۷۲a;
    }
}
