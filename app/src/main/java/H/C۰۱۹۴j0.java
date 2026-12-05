package H;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: H.j0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۱۹۴j0 extends R.x implements Parcelable, R.o, InterfaceC۰۱۸۲d0, Y0 {
    public static final Parcelable.Creator<C۰۱۹۴j0> CREATOR = new C۰۱۸۸g0(2);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public M0 f۲۷۶۷i;

    public C۰۱۹۴j0(long j3) {
        M0 m3 = new M0(j3);
        if (R.n.f۶۳۱۹a.g() != null) {
            M0 m4 = new M0(j3);
            m4.f۶۳۶۶a = 1;
            m3.f۶۳۶۷b = m4;
        }
        this.f۲۷۶۷i = m3;
    }

    @Override // R.w
    public final R.y b() {
        return this.f۲۷۶۷i;
    }

    @Override // R.w
    public final R.y c(R.y yVar, R.y yVar2, R.y yVar3) {
        if (((M0) yVar2).f۲۶۶۵c == ((M0) yVar3).f۲۶۶۵c) {
            return yVar2;
        }
        return null;
    }

    @Override // R.o
    public final O0 d() {
        return X.f۲۷۲۶m;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // R.w
    public final void g(R.y yVar) {
        p۰۴۵m2.j.d(yVar, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableLongStateImpl.LongStateStateRecord");
        this.f۲۷۶۷i = (M0) yVar;
    }

    @Override // H.Y0
    public Object getValue() {
        return Long.valueOf(((M0) R.n.t(this.f۲۷۶۷i, this)).f۲۶۶۵c);
    }

    public final void h(long j3) {
        R.g gVarK;
        M0 m3 = (M0) R.n.i(this.f۲۷۶۷i);
        if (m3.f۲۶۶۵c != j3) {
            M0 m4 = this.f۲۷۶۷i;
            synchronized (R.n.f۶۳۲۰b) {
                gVarK = R.n.k();
                ((M0) R.n.o(m4, this, gVarK, m3)).f۲۶۶۵c = j3;
            }
            R.n.n(gVarK, this);
        }
    }

    @Override // H.InterfaceC۰۱۸۲d0
    public void setValue(Object obj) {
        h(((Number) obj).longValue());
    }

    public final String toString() {
        return "MutableLongState(value=" + ((M0) R.n.i(this.f۲۷۶۷i)).f۲۶۶۵c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeLong(((M0) R.n.t(this.f۲۷۶۷i, this)).f۲۶۶۵c);
    }
}
