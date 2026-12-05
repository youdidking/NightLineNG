package p۰۴۲m;

import p۰۴۱l2.c;
import p۰۴۵m2.k;

/* JADX INFO: loaded from: classes.dex */
public final class j0 extends k implements c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۹۱۲۸i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ g0 f۹۱۲۹j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j0(g0 g0Var, int i3) {
        super(1);
        this.f۹۱۲۸i = i3;
        this.f۹۱۲۹j = g0Var;
    }

    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        switch (this.f۹۱۲۸i) {
            case 0:
                return new i0(this.f۹۱۲۹j, 0);
            default:
                return new i0(this.f۹۱۲۹j, 1);
        }
    }
}
