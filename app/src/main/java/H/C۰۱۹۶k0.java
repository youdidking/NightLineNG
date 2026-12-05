package H;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: H.k0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۱۹۶k0 implements Parcelable.ClassLoaderCreator {
    public static C۰۱۹۸l0 a(Parcel parcel, ClassLoader classLoader) {
        X x3;
        if (classLoader == null) {
            classLoader = C۰۱۹۶k0.class.getClassLoader();
        }
        Object value = parcel.readValue(classLoader);
        int i3 = parcel.readInt();
        if (i3 == 0) {
            x3 = X.f۲۷۲۳j;
        } else if (i3 == 1) {
            x3 = X.f۲۷۲۶m;
        } else {
            if (i3 != 2) {
                throw new IllegalStateException(A.k.e(i3, "Unsupported MutableState policy ", " was restored"));
            }
            x3 = X.f۲۷۲۴k;
        }
        return new C۰۱۹۸l0(value, x3);
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        return a(parcel, null);
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i3) {
        return new C۰۱۹۸l0[i3];
    }

    @Override // android.os.Parcelable.ClassLoaderCreator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        return a(parcel, classLoader);
    }
}
