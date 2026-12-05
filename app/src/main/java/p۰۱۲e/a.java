package p۰۱۲e;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Parcelable {
    public static final Parcelable.Creator<a> CREATOR = new D1.a(1);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f۸۰۶۰h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Intent f۸۰۶۱i;

    public a(Intent intent, int i3) {
        this.f۸۰۶۰h = i3;
        this.f۸۰۶۱i = intent;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        String strValueOf;
        StringBuilder sb = new StringBuilder("ActivityResult{resultCode=");
        int i3 = this.f۸۰۶۰h;
        if (i3 != -1) {
            strValueOf = i3 != 0 ? String.valueOf(i3) : "RESULT_CANCELED";
        } else {
            strValueOf = "RESULT_OK";
        }
        sb.append(strValueOf);
        sb.append(", data=");
        sb.append(this.f۸۰۶۱i);
        sb.append('}');
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        j.f(parcel, "dest");
        parcel.writeInt(this.f۸۰۶۰h);
        Intent intent = this.f۸۰۶۱i;
        parcel.writeInt(intent == null ? 0 : 1);
        if (intent != null) {
            intent.writeToParcel(parcel, i3);
        }
    }
}
