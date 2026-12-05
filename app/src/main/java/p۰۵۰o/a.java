package p۰۵۰o;

import B.C۰۰۲۶x;
import H.C۰۱۸۱d;
import H.C۰۲۰۷q;
import T.q;
import X.d;
import Y1.n;
import p۰۴۱l2.c;
import p۰۴۱l2.e;
import p۰۴۵m2.k;

/* JADX INFO: loaded from: classes.dex */
public final class a extends k implements e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۹۵۴۹i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ n f۹۵۵۰j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ p۰۴۱l2.a f۹۵۵۱k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ q f۹۵۵۲l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ c f۹۵۵۳m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f۹۵۵۴n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(n nVar, p۰۴۱l2.a aVar, q qVar, C۰۰۲۶x r4, int i3, int i4) {
        super(2);
        this.f۹۵۴۹i = i4;
        this.f۹۵۵۰j = nVar;
        this.f۹۵۵۱k = aVar;
        this.f۹۵۵۲l = qVar;
        this.f۹۵۵۳m = r4;
        this.f۹۵۵۴n = i3;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f۹۵۴۹i) {
            case 0:
                ((Number) obj2).intValue();
                int iZ = C۰۱۸۱d.Z(this.f۹۵۵۴n | 1);
                p۰۴۱l2.a aVar = this.f۹۵۵۱k;
                C۰۰۲۶x r3 = (C۰۰۲۶x) this.f۹۵۵۳m;
                d.b(this.f۹۵۵۰j, aVar, this.f۹۵۵۲l, r3, (C۰۲۰۷q) obj, iZ);
                break;
            default:
                ((Number) obj2).intValue();
                int iZ2 = C۰۱۸۱d.Z(this.f۹۵۵۴n | 1);
                p۰۴۱l2.a aVar2 = this.f۹۵۵۱k;
                C۰۰۲۶x r4 = (C۰۰۲۶x) this.f۹۵۵۳m;
                d.b(this.f۹۵۵۰j, aVar2, this.f۹۵۵۲l, r4, (C۰۲۰۷q) obj, iZ2);
                break;
        }
        return n.f۶۷۷۲a;
    }
}
