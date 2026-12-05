package p۰۶۴t;

import A.k;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: t.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۸۰۳f implements Parcelable {
    public static final Parcelable.Creator<C۰۸۰۳f> CREATOR = new C۰۸۰۲e();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f۱۰۹۴۸h;

    public C۰۸۰۳f(int i3) {
        this.f۱۰۹۴۸h = i3;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C۰۸۰۳f) && this.f۱۰۹۴۸h == ((C۰۸۰۳f) obj).f۱۰۹۴۸h;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f۱۰۹۴۸h);
    }

    public final String toString() {
        return k.j(new StringBuilder("DefaultLazyKey(index="), this.f۱۰۹۴۸h, ')');
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.f۱۰۹۴۸h);
    }
}
