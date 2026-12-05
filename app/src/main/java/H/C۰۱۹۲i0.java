package H;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: H.i0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۱۹۲i0 extends R.x implements Parcelable, R.o, InterfaceC۰۱۸۲d0, Y0 {
    public static final Parcelable.Creator<C۰۱۹۲i0> CREATOR = new C۰۱۸۸g0(1);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public L0 f۲۷۶۵i;

    public C۰۱۹۲i0(int i3) {
        L0 l3 = new L0(i3);
        if (R.n.f۶۳۱۹a.g() != null) {
            L0 l4 = new L0(i3);
            l4.f۶۳۶۶a = 1;
            l3.f۶۳۶۷b = l4;
        }
        this.f۲۷۶۵i = l3;
    }

    @Override // R.w
    public final R.y b() {
        return this.f۲۷۶۵i;
    }

    @Override // R.w
    public final R.y c(R.y yVar, R.y yVar2, R.y yVar3) {
        if (((L0) yVar2).f۲۶۶۱c == ((L0) yVar3).f۲۶۶۱c) {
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
        p۰۴۵m2.j.d(yVar, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableIntStateImpl.IntStateStateRecord");
        this.f۲۷۶۵i = (L0) yVar;
    }

    @Override // H.Y0
    public Object getValue() {
        return Integer.valueOf(h());
    }

    public final int h() {
        return ((L0) R.n.t(this.f۲۷۶۵i, this)).f۲۶۶۱c;
    }

    public final void i(int i3) {
        R.g gVarK;
        L0 l3 = (L0) R.n.i(this.f۲۷۶۵i);
        if (l3.f۲۶۶۱c != i3) {
            L0 l4 = this.f۲۷۶۵i;
            synchronized (R.n.f۶۳۲۰b) {
                gVarK = R.n.k();
                ((L0) R.n.o(l4, this, gVarK, l3)).f۲۶۶۱c = i3;
            }
            R.n.n(gVarK, this);
        }
    }

    @Override // H.InterfaceC۰۱۸۲d0
    public void setValue(Object obj) {
        i(((Number) obj).intValue());
    }

    public final String toString() {
        return "MutableIntState(value=" + ((L0) R.n.i(this.f۲۷۶۵i)).f۲۶۶۱c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(h());
    }
}
