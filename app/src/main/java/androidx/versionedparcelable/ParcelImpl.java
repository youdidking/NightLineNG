package androidx.versionedparcelable;

import D1.a;
import D1.c;
import D1.d;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class ParcelImpl implements Parcelable {
    public static final Parcelable.Creator<ParcelImpl> CREATOR = new a(0);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final d f۷۶۲۰h;

    public ParcelImpl(Parcel parcel) {
        this.f۷۶۲۰h = new c(parcel).g();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        new c(parcel).i(this.f۷۶۲۰h);
    }
}
