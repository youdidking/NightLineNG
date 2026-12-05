package androidx.room;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class q extends Binder implements m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ MultiInstanceInvalidationService f۷۶۰۲c;

    public q(MultiInstanceInvalidationService multiInstanceInvalidationService) {
        this.f۷۶۰۲c = multiInstanceInvalidationService;
        attachInterface(this, m.f۷۵۸۱b);
    }

    public final void b(int i3, String[] strArr) {
        p۰۴۵m2.j.f(strArr, "tables");
        MultiInstanceInvalidationService multiInstanceInvalidationService = this.f۷۶۰۲c;
        synchronized (multiInstanceInvalidationService.f۷۵۴۴j) {
            String str = (String) multiInstanceInvalidationService.f۷۵۴۳i.get(Integer.valueOf(i3));
            if (str == null) {
                Log.w("ROOM", "Remote invalidation client ID not registered");
                return;
            }
            int iBeginBroadcast = multiInstanceInvalidationService.f۷۵۴۴j.beginBroadcast();
            for (int i4 = 0; i4 < iBeginBroadcast; i4++) {
                try {
                    Object broadcastCookie = multiInstanceInvalidationService.f۷۵۴۴j.getBroadcastCookie(i4);
                    p۰۴۵m2.j.d(broadcastCookie, "null cannot be cast to non-null type kotlin.Int");
                    Integer num = (Integer) broadcastCookie;
                    int iIntValue = num.intValue();
                    String str2 = (String) multiInstanceInvalidationService.f۷۵۴۳i.get(num);
                    if (i3 != iIntValue && str.equals(str2)) {
                        try {
                            ((l) multiInstanceInvalidationService.f۷۵۴۴j.getBroadcastItem(i4)).a(strArr);
                        } catch (RemoteException e3) {
                            Log.w("ROOM", "Error invoking a remote callback", e3);
                        }
                    }
                } catch (Throwable th) {
                    multiInstanceInvalidationService.f۷۵۴۴j.finishBroadcast();
                    throw th;
                }
            }
            multiInstanceInvalidationService.f۷۵۴۴j.finishBroadcast();
        }
    }

    public final int c(l lVar, String str) {
        p۰۴۵m2.j.f(lVar, "callback");
        int i3 = 0;
        if (str == null) {
            return 0;
        }
        MultiInstanceInvalidationService multiInstanceInvalidationService = this.f۷۶۰۲c;
        synchronized (multiInstanceInvalidationService.f۷۵۴۴j) {
            try {
                int i4 = multiInstanceInvalidationService.f۷۵۴۲h + 1;
                multiInstanceInvalidationService.f۷۵۴۲h = i4;
                if (multiInstanceInvalidationService.f۷۵۴۴j.register(lVar, Integer.valueOf(i4))) {
                    multiInstanceInvalidationService.f۷۵۴۳i.put(Integer.valueOf(i4), str);
                    i3 = i4;
                } else {
                    multiInstanceInvalidationService.f۷۵۴۲h--;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return i3;
    }

    public final void d(l lVar, int i3) {
        p۰۴۵m2.j.f(lVar, "callback");
        MultiInstanceInvalidationService multiInstanceInvalidationService = this.f۷۶۰۲c;
        synchronized (multiInstanceInvalidationService.f۷۵۴۴j) {
            multiInstanceInvalidationService.f۷۵۴۴j.unregister(lVar);
        }
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i3, Parcel parcel, Parcel parcel2, int i4) {
        String str = m.f۷۵۸۱b;
        if (i3 >= 1 && i3 <= 16777215) {
            parcel.enforceInterface(str);
        }
        if (i3 == 1598968902) {
            parcel2.writeString(str);
            return true;
        }
        l lVar = null;
        l lVar2 = null;
        if (i3 == 1) {
            IBinder strongBinder = parcel.readStrongBinder();
            if (strongBinder != null) {
                IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface(l.f۷۵۸۰a);
                if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof l)) {
                    k kVar = new k();
                    kVar.f۷۵۷۹c = strongBinder;
                    lVar = kVar;
                } else {
                    lVar = (l) iInterfaceQueryLocalInterface;
                }
            }
            int iC = c(lVar, parcel.readString());
            parcel2.writeNoException();
            parcel2.writeInt(iC);
        } else if (i3 == 2) {
            IBinder strongBinder2 = parcel.readStrongBinder();
            if (strongBinder2 != null) {
                IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface(l.f۷۵۸۰a);
                if (iInterfaceQueryLocalInterface2 == null || !(iInterfaceQueryLocalInterface2 instanceof l)) {
                    k kVar2 = new k();
                    kVar2.f۷۵۷۹c = strongBinder2;
                    lVar2 = kVar2;
                } else {
                    lVar2 = (l) iInterfaceQueryLocalInterface2;
                }
            }
            d(lVar2, parcel.readInt());
            parcel2.writeNoException();
        } else {
            if (i3 != 3) {
                return super.onTransact(i3, parcel, parcel2, i4);
            }
            b(parcel.readInt(), parcel.createStringArray());
        }
        return true;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}
