package p۰۹۰z2;

import A2.B;
import A2.o;
import X.d;
import Z1.n;
import c2.j;
import p۰۰۲a2.b;

/* JADX INFO: loaded from: classes.dex */
public final class S implements L {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f۱۲۵۲۱a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f۱۲۵۲۲b;

    public S(long j3, long j4) {
        this.f۱۲۵۲۱a = j3;
        this.f۱۲۵۲۲b = j4;
        if (j3 < 0) {
            throw new IllegalArgumentException(("stopTimeout(" + j3 + " ms) cannot be negative").toString());
        }
        if (j4 >= 0) {
            return;
        }
        throw new IllegalArgumentException(("replayExpiration(" + j4 + " ms) cannot be negative").toString());
    }

    @Override // p۰۹۰z2.L
    public final InterfaceC۰۹۱۶e a(B b3) {
        P p3 = new P(this, null);
        int i3 = AbstractC۰۹۲۹s.f۱۲۵۹۱a;
        return H.h(new C۰۹۲۵n(new o(p3, b3, j.f۷۹۱۸h, -2, 1), new Q(2, null), 1));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof S) {
            S s3 = (S) obj;
            if (this.f۱۲۵۲۱a == s3.f۱۲۵۲۱a && this.f۱۲۵۲۲b == s3.f۱۲۵۲۲b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f۱۲۵۲۲b) + (Long.hashCode(this.f۱۲۵۲۱a) * 31);
    }

    public final String toString() {
        b bVar = new b(2);
        long j3 = this.f۱۲۵۲۱a;
        if (j3 > 0) {
            bVar.add("stopTimeout=" + j3 + "ms");
        }
        long j4 = this.f۱۲۵۲۲b;
        if (j4 < Long.MAX_VALUE) {
            bVar.add("replayExpiration=" + j4 + "ms");
        }
        return "SharingStarted.WhileSubscribed(" + n.k0(d.m(bVar), null, null, null, null, 63) + ')';
    }
}
