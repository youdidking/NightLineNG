package p۰۴۶n;

import p۰۴۱l2.a;
import p۰۴۵m2.k;

/* JADX INFO: loaded from: classes.dex */
public final class r0 extends k implements a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۹۴۹۱i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ s0 f۹۴۹۲j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r0(s0 s0Var, int i3) {
        super(0);
        this.f۹۴۹۱i = i3;
        this.f۹۴۹۲j = s0Var;
    }

    @Override // p۰۴۱l2.a
    public final Object invoke() {
        switch (this.f۹۴۹۱i) {
            case 0:
                return Boolean.valueOf(this.f۹۴۹۲j.f() > 0);
            default:
                s0 s0Var = this.f۹۴۹۲j;
                return Boolean.valueOf(s0Var.f۹۴۹۹a.h() < s0Var.f۹۵۰۲d.h());
        }
    }
}
