package p۰۴۲m;

import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public final class S implements o0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final o0 f۸۹۸۸h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f۸۹۸۹i;

    public S(o0 o0Var, long j3) {
        this.f۸۹۸۸h = o0Var;
        this.f۸۹۸۹i = j3;
    }

    @Override // p۰۴۲m.o0
    public final boolean a() {
        return this.f۸۹۸۸h.a();
    }

    @Override // p۰۴۲m.o0
    public final r e(long j3, r rVar, r rVar2, r rVar3) {
        long j4 = this.f۸۹۸۹i;
        return j3 < j4 ? rVar3 : this.f۸۹۸۸h.e(j3 - j4, rVar, rVar2, rVar3);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof S)) {
            return false;
        }
        S s3 = (S) obj;
        return s3.f۸۹۸۹i == this.f۸۹۸۹i && j.a(s3.f۸۹۸۸h, this.f۸۹۸۸h);
    }

    @Override // p۰۴۲m.o0
    public final r g(long j3, r rVar, r rVar2, r rVar3) {
        long j4 = this.f۸۹۸۹i;
        return j3 < j4 ? rVar : this.f۸۹۸۸h.g(j3 - j4, rVar, rVar2, rVar3);
    }

    public final int hashCode() {
        return Long.hashCode(this.f۸۹۸۹i) + (this.f۸۹۸۸h.hashCode() * 31);
    }

    @Override // p۰۴۲m.o0
    public final long i(r rVar, r rVar2, r rVar3) {
        return this.f۸۹۸۸h.i(rVar, rVar2, rVar3) + this.f۸۹۸۹i;
    }
}
