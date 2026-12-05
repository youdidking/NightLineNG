package E2;

import Y1.n;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p۰۴۵m2.k;

/* JADX INFO: loaded from: classes.dex */
public final class b extends k implements p۰۴۱l2.c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۱۸۷۷i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ d f۱۸۷۸j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ c f۱۸۷۹k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(d dVar, c cVar, int i3) {
        super(1);
        this.f۱۸۷۷i = i3;
        this.f۱۸۷۸j = dVar;
        this.f۱۸۷۹k = cVar;
    }

    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        switch (this.f۱۸۷۷i) {
            case 0:
                this.f۱۸۷۸j.e(this.f۱۸۷۹k.f۱۸۸۱i);
                break;
            default:
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = d.f۱۸۸۳h;
                c cVar = this.f۱۸۷۹k;
                Object obj2 = cVar.f۱۸۸۱i;
                d dVar = this.f۱۸۷۸j;
                atomicReferenceFieldUpdater.set(dVar, obj2);
                dVar.e(cVar.f۱۸۸۱i);
                break;
        }
        return n.f۶۷۷۲a;
    }
}
