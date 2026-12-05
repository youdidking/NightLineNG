package Z1;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class u implements p۰۶۷t2.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f۶۸۷۴a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f۶۸۷۵b;

    public /* synthetic */ u(int i3, Object obj) {
        this.f۶۸۷۴a = i3;
        this.f۶۸۷۵b = obj;
    }

    @Override // p۰۶۷t2.f
    public final Iterator iterator() {
        switch (this.f۶۸۷۴a) {
            case 0:
                return ((Iterable) this.f۶۸۷۵b).iterator();
            case 1:
                return new p۰۳۴j2.l(this);
            default:
                return (Iterator) this.f۶۸۷۵b;
        }
    }
}
