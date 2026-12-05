package H;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: H.h0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۱۹۰h0 extends R.x implements Parcelable, R.o, InterfaceC۰۱۸۲d0, Y0 {
    public static final Parcelable.Creator<C۰۱۹۰h0> CREATOR = new C۰۱۸۸g0(0);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public K0 f۲۷۶۱i;

    public C۰۱۹۰h0(float f3) {
        K0 k2 = new K0(f3);
        if (R.n.f۶۳۱۹a.g() != null) {
            K0 k3 = new K0(f3);
            k3.f۶۳۶۶a = 1;
            k2.f۶۳۶۷b = k3;
        }
        this.f۲۷۶۱i = k2;
    }

    @Override // R.w
    public final R.y b() {
        return this.f۲۷۶۱i;
    }

    @Override // R.w
    public final R.y c(R.y yVar, R.y yVar2, R.y yVar3) {
        if (((K0) yVar2).f۲۶۵۹c == ((K0) yVar3).f۲۶۵۹c) {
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
        p۰۴۵m2.j.d(yVar, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableFloatStateImpl.FloatStateStateRecord");
        this.f۲۷۶۱i = (K0) yVar;
    }

    @Override // H.Y0
    public Object getValue() {
        return Float.valueOf(h());
    }

    public final float h() {
        return ((K0) R.n.t(this.f۲۷۶۱i, this)).f۲۶۵۹c;
    }

    public final void i(float f3) {
        R.g gVarK;
        K0 k2 = (K0) R.n.i(this.f۲۷۶۱i);
        if (k2.f۲۶۵۹c == f3) {
            return;
        }
        K0 k3 = this.f۲۷۶۱i;
        synchronized (R.n.f۶۳۲۰b) {
            gVarK = R.n.k();
            ((K0) R.n.o(k3, this, gVarK, k2)).f۲۶۵۹c = f3;
        }
        R.n.n(gVarK, this);
    }

    @Override // H.InterfaceC۰۱۸۲d0
    public void setValue(Object obj) {
        i(((Number) obj).floatValue());
    }

    public final String toString() {
        return "MutableFloatState(value=" + ((K0) R.n.i(this.f۲۷۶۱i)).f۲۶۵۹c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeFloat(h());
    }
}
