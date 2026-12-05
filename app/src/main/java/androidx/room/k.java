package androidx.room;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class k implements l {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public IBinder f۷۵۷۹c;

    @Override // androidx.room.l
    public final void a(String[] strArr) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(l.f۷۵۸۰a);
            parcelObtain.writeStringArray(strArr);
            this.f۷۵۷۹c.transact(1, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f۷۵۷۹c;
    }
}
