package p۰۷۹x;

import p۰۴۱l2.a;
import p۰۴۵m2.k;

/* JADX INFO: loaded from: classes.dex */
public final class h0 extends k implements a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۱۱۹۸۸i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ l0 f۱۱۹۸۹j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h0(l0 l0Var, int i3) {
        super(0);
        this.f۱۱۹۸۸i = i3;
        this.f۱۱۹۸۹j = l0Var;
    }

    @Override // p۰۴۱l2.a
    public final Object invoke() {
        switch (this.f۱۱۹۸۸i) {
            case 0:
                return Boolean.valueOf(this.f۱۱۹۸۹j.a() > 0.0f);
            default:
                l0 l0Var = this.f۱۱۹۸۹j;
                return Boolean.valueOf(l0Var.f۱۲۰۰۷a.h() < l0Var.f۱۲۰۰۸b.h());
        }
    }
}
