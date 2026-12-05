package G2;

import F2.s;
import Y1.n;
import java.io.IOException;
import p۰۴۵m2.k;
import p۰۴۵m2.q;
import p۰۴۵m2.t;

/* JADX INFO: loaded from: classes.dex */
public final class h extends k implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ q f۲۵۴۰i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ long f۲۵۴۱j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ t f۲۵۴۲k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ F2.b f۲۵۴۳l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ t f۲۵۴۴m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ t f۲۵۴۵n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(q qVar, long j3, t tVar, s sVar, t tVar2, t tVar3) {
        super(2);
        this.f۲۵۴۰i = qVar;
        this.f۲۵۴۱j = j3;
        this.f۲۵۴۲k = tVar;
        this.f۲۵۴۳l = sVar;
        this.f۲۵۴۴m = tVar2;
        this.f۲۵۴۵n = tVar3;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) throws IOException {
        int iIntValue = ((Number) obj).intValue();
        long jLongValue = ((Number) obj2).longValue();
        if (iIntValue == 1) {
            q qVar = this.f۲۵۴۰i;
            if (qVar.f۹۳۰۸h) {
                throw new IOException("bad zip: zip64 extra repeated");
            }
            qVar.f۹۳۰۸h = true;
            if (jLongValue < this.f۲۵۴۱j) {
                throw new IOException("bad zip: zip64 extra too short");
            }
            t tVar = this.f۲۵۴۲k;
            long jL = tVar.f۹۳۱۱h;
            F2.b bVar = this.f۲۵۴۳l;
            if (jL == 4294967295L) {
                jL = bVar.l();
            }
            tVar.f۹۳۱۱h = jL;
            t tVar2 = this.f۲۵۴۴m;
            tVar2.f۹۳۱۱h = tVar2.f۹۳۱۱h == 4294967295L ? bVar.l() : 0L;
            t tVar3 = this.f۲۵۴۵n;
            tVar3.f۹۳۱۱h = tVar3.f۹۳۱۱h == 4294967295L ? bVar.l() : 0L;
        }
        return n.f۶۷۷۲a;
    }
}
