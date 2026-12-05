package c;

import Y1.n;
import p۰۴۵m2.k;

/* JADX INFO: loaded from: classes.dex */
public final class a extends k implements p۰۴۱l2.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۷۸۶۶i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ boolean f۷۸۶۷j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f۷۸۶۸k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(c cVar, boolean z3) {
        super(0);
        this.f۷۸۶۸k = cVar;
        this.f۷۸۶۷j = z3;
    }

    @Override // p۰۴۱l2.a
    public final Object invoke() {
        switch (this.f۷۸۶۶i) {
            case 0:
                c cVar = (c) this.f۷۸۶۸k;
                cVar.f۷۶۹۷a = this.f۷۸۶۷j;
                p۰۴۱l2.a aVar = cVar.f۷۶۹۹c;
                if (aVar != null) {
                    aVar.invoke();
                }
                break;
            default:
                if (this.f۷۸۶۷j) {
                    ((p۰۴۱l2.a) this.f۷۸۶۸k).invoke();
                }
                break;
        }
        return n.f۶۷۷۲a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(p۰۴۱l2.a aVar, boolean z3) {
        super(0);
        this.f۷۸۶۷j = z3;
        this.f۷۸۶۸k = aVar;
    }
}
