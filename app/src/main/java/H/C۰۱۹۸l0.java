package H;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: H.l0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۱۹۸l0 extends R.x implements Parcelable, R.o {
    public static final Parcelable.Creator<C۰۱۹۸l0> CREATOR = new C۰۱۹۶k0();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final O0 f۲۷۶۹i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public N0 f۲۷۷۰j;

    public C۰۱۹۸l0(Object obj, O0 o3) {
        this.f۲۷۶۹i = o3;
        N0 n3 = new N0(obj);
        if (R.n.f۶۳۱۹a.g() != null) {
            N0 n4 = new N0(obj);
            n4.f۶۳۶۶a = 1;
            n3.f۶۳۶۷b = n4;
        }
        this.f۲۷۷۰j = n3;
    }

    @Override // R.w
    public final R.y b() {
        return this.f۲۷۷۰j;
    }

    @Override // R.w
    public final R.y c(R.y yVar, R.y yVar2, R.y yVar3) {
        if (this.f۲۷۶۹i.a(((N0) yVar2).f۲۶۷۱c, ((N0) yVar3).f۲۶۷۱c)) {
            return yVar2;
        }
        return null;
    }

    @Override // R.o
    public final O0 d() {
        return this.f۲۷۶۹i;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // R.w
    public final void g(R.y yVar) {
        p۰۴۵m2.j.d(yVar, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord<T of androidx.compose.runtime.SnapshotMutableStateImpl>");
        this.f۲۷۷۰j = (N0) yVar;
    }

    @Override // H.Y0
    public final Object getValue() {
        return ((N0) R.n.t(this.f۲۷۷۰j, this)).f۲۶۷۱c;
    }

    @Override // H.InterfaceC۰۱۸۲d0
    public final void setValue(Object obj) {
        R.g gVarK;
        N0 n3 = (N0) R.n.i(this.f۲۷۷۰j);
        if (this.f۲۷۶۹i.a(n3.f۲۶۷۱c, obj)) {
            return;
        }
        N0 n4 = this.f۲۷۷۰j;
        synchronized (R.n.f۶۳۲۰b) {
            gVarK = R.n.k();
            ((N0) R.n.o(n4, this, gVarK, n3)).f۲۶۷۱c = obj;
        }
        R.n.n(gVarK, this);
    }

    public final String toString() {
        return "MutableState(value=" + ((N0) R.n.i(this.f۲۷۷۰j)).f۲۶۷۱c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int i4;
        parcel.writeValue(getValue());
        X x3 = X.f۲۷۲۳j;
        O0 o3 = this.f۲۷۶۹i;
        if (p۰۴۵m2.j.a(o3, x3)) {
            i4 = 0;
        } else if (p۰۴۵m2.j.a(o3, X.f۲۷۲۶m)) {
            i4 = 1;
        } else {
            if (!p۰۴۵m2.j.a(o3, X.f۲۷۲۴k)) {
                throw new IllegalStateException("Only known types of MutableState's SnapshotMutationPolicy are supported");
            }
            i4 = 2;
        }
        parcel.writeInt(i4);
    }
}
