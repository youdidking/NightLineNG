package s1;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.lifecycle.EnumC۰۵۰۲o;

/* JADX INFO: loaded from: classes.dex */
public final class i implements Parcelable {
    public static final Parcelable.Creator<i> CREATOR = new D1.a(3);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f۱۰۷۹۷h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f۱۰۷۹۸i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Bundle f۱۰۷۹۹j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Bundle f۱۰۸۰۰k;

    public i(Parcel parcel) {
        p۰۴۵m2.j.f(parcel, "inParcel");
        String string = parcel.readString();
        p۰۴۵m2.j.c(string);
        this.f۱۰۷۹۷h = string;
        this.f۱۰۷۹۸i = parcel.readInt();
        this.f۱۰۷۹۹j = parcel.readBundle(i.class.getClassLoader());
        Bundle bundle = parcel.readBundle(i.class.getClassLoader());
        p۰۴۵m2.j.c(bundle);
        this.f۱۰۸۰۰k = bundle;
    }

    public final h a(Context context, u uVar, EnumC۰۵۰۲o r12, o oVar) {
        p۰۴۵m2.j.f(context, "context");
        p۰۴۵m2.j.f(r12, "hostLifecycleState");
        Bundle bundle = this.f۱۰۷۹۹j;
        if (bundle != null) {
            bundle.setClassLoader(context.getClassLoader());
        } else {
            bundle = null;
        }
        Bundle bundle2 = bundle;
        String str = this.f۱۰۷۹۷h;
        p۰۴۵m2.j.f(str, "id");
        return new h(context, uVar, bundle2, r12, oVar, str, this.f۱۰۸۰۰k);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        p۰۴۵m2.j.f(parcel, "parcel");
        parcel.writeString(this.f۱۰۷۹۷h);
        parcel.writeInt(this.f۱۰۷۹۸i);
        parcel.writeBundle(this.f۱۰۷۹۹j);
        parcel.writeBundle(this.f۱۰۸۰۰k);
    }

    public i(h hVar) {
        p۰۴۵m2.j.f(hVar, "entry");
        this.f۱۰۷۹۷h = hVar.f۱۰۷۹۰m;
        this.f۱۰۷۹۸i = hVar.f۱۰۷۸۶i.f۱۰۸۴۹n;
        this.f۱۰۷۹۹j = hVar.g();
        Bundle bundle = new Bundle();
        this.f۱۰۸۰۰k = bundle;
        hVar.f۱۰۷۹۳p.h(bundle);
    }
}
