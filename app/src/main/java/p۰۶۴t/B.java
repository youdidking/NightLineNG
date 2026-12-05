package p۰۶۴t;

import p۰۴۱l2.c;
import p۰۴۵m2.k;
import p۰۶۱s.i;
import p۰۷۸w2.AbstractC۰۸۸۳z;

/* JADX INFO: loaded from: classes.dex */
public final class B extends k implements c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۱۰۹۰۰i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ D f۱۰۹۰۱j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ B(D d3, int i3) {
        super(1);
        this.f۱۰۹۰۰i = i3;
        this.f۱۰۹۰۱j = d3;
    }

    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        switch (this.f۱۰۹۰۰i) {
            case 0:
                i iVar = (i) this.f۱۰۹۰۱j.f۱۰۹۰۷u.invoke();
                int iC = iVar.c();
                int i3 = 0;
                while (i3 < iC) {
                    if (iVar.d(i3).equals(obj)) {
                        return Integer.valueOf(i3);
                    }
                    i3++;
                }
                i3 = -1;
                return Integer.valueOf(i3);
            default:
                int iIntValue = ((Number) obj).intValue();
                D d3 = this.f۱۰۹۰۱j;
                i iVar2 = (i) d3.f۱۰۹۰۷u.invoke();
                if (iIntValue >= 0 && iIntValue < iVar2.c()) {
                    AbstractC۰۸۸۳z.r(d3.w0(), null, 0, new C(d3, iIntValue, null), 3);
                    return Boolean.TRUE;
                }
                StringBuilder sbL = A.k.l(iIntValue, "Can't scroll to index ", ", it is out of bounds [0, ");
                sbL.append(iVar2.c());
                sbL.append(')');
                throw new IllegalArgumentException(sbL.toString().toString());
        }
    }
}
