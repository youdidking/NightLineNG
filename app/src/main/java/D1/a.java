package D1;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.versionedparcelable.ParcelImpl;
import p۰۱۲e.g;
import p۰۴۵m2.j;
import s1.i;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Parcelable.Creator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f۸۳۴a;

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f۸۳۴a) {
            case 0:
                return new ParcelImpl(parcel);
            case 1:
                j.f(parcel, "parcel");
                return new p۰۱۲e.a(parcel.readInt() == 0 ? null : (Intent) Intent.CREATOR.createFromParcel(parcel), parcel.readInt());
            case 2:
                j.f(parcel, "inParcel");
                return new g(parcel);
            default:
                j.f(parcel, "inParcel");
                return new i(parcel);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i3) {
        switch (this.f۸۳۴a) {
            case 0:
                return new ParcelImpl[i3];
            case 1:
                return new p۰۱۲e.a[i3];
            case 2:
                return new g[i3];
            default:
                return new i[i3];
        }
    }
}
