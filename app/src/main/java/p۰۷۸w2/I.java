package p۰۷۸w2;

import Y0.d;
import Y1.n;
import p۰۴۱l2.c;

/* JADX INFO: loaded from: classes.dex */
public final class I extends b0 {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f۱۱۶۷۹l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Object f۱۱۶۸۰m;

    public /* synthetic */ I(int i3, Object obj) {
        this.f۱۱۶۷۹l = i3;
        this.f۱۱۶۸۰m = obj;
    }

    @Override // p۰۴۱l2.c
    public final /* bridge */ /* synthetic */ Object i(Object obj) {
        switch (this.f۱۱۶۷۹l) {
            case 0:
                o((Throwable) obj);
                break;
            case 1:
                o((Throwable) obj);
                break;
            case 2:
                o((Throwable) obj);
                break;
            default:
                o((Throwable) obj);
                break;
        }
        return n.f۶۷۷۲a;
    }

    @Override // p۰۷۸w2.b0
    public final void o(Throwable th) {
        switch (this.f۱۱۶۷۹l) {
            case 0:
                ((H) this.f۱۱۶۸۰m).b();
                break;
            case 1:
                ((c) this.f۱۱۶۸۰m).i(th);
                break;
            case 2:
                Object objM = n().M();
                ((C۰۸۶۵g) this.f۱۱۶۸۰m).resumeWith(objM instanceof C۰۸۷۴p ? d.s(((C۰۸۷۴p) objM).f۱۱۷۴۳a) : AbstractC۰۸۸۳z.x(objM));
                break;
            default:
                ((c2.d) this.f۱۱۶۸۰m).resumeWith(n.f۶۷۷۲a);
                break;
        }
    }
}
