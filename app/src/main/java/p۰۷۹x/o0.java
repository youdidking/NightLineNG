package p۰۷۹x;

import B0.C۰۰۳۴f;
import H0.A;
import p۰۴۵m2.j;
import p۰۸۷z.s;

/* JADX INFO: loaded from: classes.dex */
public final class o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f۱۲۰۵۴a = 100000;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public s f۱۲۰۵۵b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public s f۱۲۰۵۶c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f۱۲۰۵۷d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Long f۱۲۰۵۸e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f۱۲۰۵۹f;

    /* JADX WARN: Code duplicated, block: B:34:0x006d  */
    public final void a(A a3) {
        s sVar;
        A a4;
        this.f۱۲۰۵۹f = false;
        s sVar2 = this.f۱۲۰۵۵b;
        if (a3.equals(sVar2 != null ? (A) sVar2.f۱۲۳۰۶j : null)) {
            return;
        }
        C۰۰۳۴f r3 = a3.f۲۹۱۹a;
        String str = r3.f۴۶۳a;
        s sVar3 = this.f۱۲۰۵۵b;
        if (j.a(str, (sVar3 == null || (a4 = (A) sVar3.f۱۲۳۰۶j) == null) ? null : a4.f۲۹۱۹a.f۴۶۳a)) {
            s sVar4 = this.f۱۲۰۵۵b;
            if (sVar4 == null) {
                return;
            }
            sVar4.f۱۲۳۰۶j = a3;
            return;
        }
        this.f۱۲۰۵۵b = new s(this.f۱۲۰۵۵b, 28, a3);
        this.f۱۲۰۵۶c = null;
        int length = r3.f۴۶۳a.length() + this.f۱۲۰۵۷d;
        this.f۱۲۰۵۷d = length;
        if (length > this.f۱۲۰۵۴a) {
            s sVar5 = this.f۱۲۰۵۵b;
            if ((sVar5 != null ? (s) sVar5.f۱۲۳۰۵i : null) == null) {
                return;
            }
            while (true) {
                if (sVar5 == null) {
                    sVar = null;
                } else {
                    s sVar6 = (s) sVar5.f۱۲۳۰۵i;
                    if (sVar6 != null) {
                        sVar = (s) sVar6.f۱۲۳۰۵i;
                    } else {
                        sVar = null;
                    }
                }
                if (sVar == null) {
                    break;
                } else {
                    sVar5 = (s) sVar5.f۱۲۳۰۵i;
                }
            }
            if (sVar5 == null) {
                return;
            }
            sVar5.f۱۲۳۰۵i = null;
        }
    }
}
