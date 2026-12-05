package H;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: H.g0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۱۸۸g0 implements Parcelable.Creator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f۲۷۵۴a;

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f۲۷۵۴a) {
            case 0:
                return new C۰۱۹۰h0(parcel.readFloat());
            case 1:
                return new C۰۱۹۲i0(parcel.readInt());
            default:
                return new C۰۱۹۴j0(parcel.readLong());
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i3) {
        switch (this.f۲۷۵۴a) {
            case 0:
                return new C۰۱۹۰h0[i3];
            case 1:
                return new C۰۱۹۲i0[i3];
            default:
                return new C۰۱۹۴j0[i3];
        }
    }
}
