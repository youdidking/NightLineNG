package p۰۳۸l;

import p۰۴۱l2.c;
import p۰۴۲m.InterfaceC۰۶۳۶z;
import p۰۴۲m.b0;
import p۰۴۵m2.k;

/* JADX INFO: loaded from: classes.dex */
public final class x extends k implements c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۸۸۴۰i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ E f۸۸۴۱j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ F f۸۸۴۲k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x(E e3, F f3, int i3) {
        super(1);
        this.f۸۸۴۰i = i3;
        this.f۸۸۴۱j = e3;
        this.f۸۸۴۲k = f3;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0069 A[PHI: r3
  0x0069: PHI (r3v18 l.G) = (r3v16 l.G), (r3v22 l.G) binds: [B:38:0x0078, B:33:0x0067] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        G g3;
        InterfaceC۰۶۳۶z r3;
        InterfaceC۰۶۳۶z r4;
        G g4;
        P p3;
        P p4;
        switch (this.f۸۸۴۰i) {
            case 0:
                b0 b0Var = (b0) obj;
                v vVar = v.f۸۸۳۰h;
                v vVar2 = v.f۸۸۳۱i;
                if (b0Var.a(vVar, vVar2)) {
                    G g5 = this.f۸۸۴۱j.f۸۷۵۲a.f۸۷۶۹a;
                    if (g5 != null && (r4 = g5.f۸۷۵۷b) != null) {
                        return r4;
                    }
                } else if (b0Var.a(vVar2, v.f۸۸۳۲j) && (g3 = this.f۸۸۴۲k.f۸۷۵۵a.f۸۷۶۹a) != null && (r3 = g3.f۸۷۵۷b) != null) {
                    return r3;
                }
                return z.f۸۸۴۵b;
            case 1:
                int iOrdinal = ((v) obj).ordinal();
                float f3 = 1.0f;
                if (iOrdinal == 0) {
                    g4 = this.f۸۸۴۱j.f۸۷۵۲a.f۸۷۶۹a;
                    if (g4 != null) {
                        f3 = g4.f۸۷۵۶a;
                    }
                } else if (iOrdinal != 1) {
                    if (iOrdinal != 2) {
                        throw new B1.c();
                    }
                    g4 = this.f۸۸۴۲k.f۸۷۵۵a.f۸۷۶۹a;
                    if (g4 != null) {
                        f3 = g4.f۸۷۵۶a;
                    }
                }
                return Float.valueOf(f3);
            case 2:
                b0 b0Var2 = (b0) obj;
                v vVar3 = v.f۸۸۳۰h;
                v vVar4 = v.f۸۸۳۱i;
                if (!b0Var2.a(vVar3, vVar4)) {
                    if (b0Var2.a(vVar4, v.f۸۸۳۲j)) {
                        p3 = this.f۸۸۴۲k.f۸۷۵۵a;
                    }
                    return z.f۸۸۴۵b;
                }
                p3 = this.f۸۸۴۱j.f۸۷۵۲a;
                p3.getClass();
                return z.f۸۸۴۵b;
            default:
                int iOrdinal2 = ((v) obj).ordinal();
                if (iOrdinal2 != 0) {
                    if (iOrdinal2 != 1) {
                        if (iOrdinal2 != 2) {
                            throw new B1.c();
                        }
                        p4 = this.f۸۸۴۲k.f۸۷۵۵a;
                    }
                    return Float.valueOf(1.0f);
                }
                p4 = this.f۸۸۴۱j.f۸۷۵۲a;
                p4.getClass();
                return Float.valueOf(1.0f);
        }
    }
}
