package p۰۵۴p;

import Y1.n;
import p۰۴۱l2.a;
import p۰۴۵m2.k;
import p۰۸۶y2.f;

/* JADX INFO: loaded from: classes.dex */
public final class G extends k implements a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۹۶۷۷i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ N f۹۶۷۸j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ G(N n3, int i3) {
        super(0);
        this.f۹۶۷۷i = i3;
        this.f۹۶۷۸j = n3;
    }

    @Override // p۰۴۱l2.a
    public final Object invoke() {
        switch (this.f۹۶۷۷i) {
            case 0:
                f fVar = this.f۹۶۷۸j.f۹۷۲۸A;
                if (fVar != null) {
                    fVar.j(r.f۹۹۳۶a);
                }
                return n.f۶۷۷۲a;
            default:
                return Boolean.valueOf(!this.f۹۶۷۸j.S0());
        }
    }
}
