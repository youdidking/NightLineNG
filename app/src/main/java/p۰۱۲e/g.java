package p۰۱۲e;

import D1.a;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public final class g implements Parcelable {
    public static final Parcelable.Creator<g> CREATOR = new a(2);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final IntentSender f۸۰۷۱h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Intent f۸۰۷۲i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f۸۰۷۳j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f۸۰۷۴k;

    public g(Parcel parcel) {
        j.f(parcel, "parcel");
        Parcelable parcelable = parcel.readParcelable(IntentSender.class.getClassLoader());
        j.c(parcelable);
        Intent intent = (Intent) parcel.readParcelable(Intent.class.getClassLoader());
        int i3 = parcel.readInt();
        int i4 = parcel.readInt();
        this.f۸۰۷۱h = (IntentSender) parcelable;
        this.f۸۰۷۲i = intent;
        this.f۸۰۷۳j = i3;
        this.f۸۰۷۴k = i4;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        j.f(parcel, "dest");
        parcel.writeParcelable(this.f۸۰۷۱h, i3);
        parcel.writeParcelable(this.f۸۰۷۲i, i3);
        parcel.writeInt(this.f۸۰۷۳j);
        parcel.writeInt(this.f۸۰۷۴k);
    }
}
