package p۰۳۸l;

import p۰۴۱l2.a;
import p۰۴۲m.g0;
import p۰۴۵m2.k;

/* JADX INFO: renamed from: l.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۶۱۰o extends k implements a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۸۸۱۲i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ g0 f۸۸۱۳j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C۰۶۱۰o(g0 g0Var, int i3) {
        super(0);
        this.f۸۸۱۲i = i3;
        this.f۸۸۱۳j = g0Var;
    }

    @Override // p۰۴۱l2.a
    public final Object invoke() {
        switch (this.f۸۸۱۲i) {
            case 0:
                g0 g0Var = this.f۸۸۱۳j;
                Object objC = g0Var.c();
                v vVar = v.f۸۸۳۲j;
                return Boolean.valueOf(objC == vVar && g0Var.f۹۱۱۵d.getValue() == vVar);
            default:
                return Long.valueOf(this.f۸۸۱۳j.b());
        }
    }
}
