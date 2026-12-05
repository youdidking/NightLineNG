package androidx.core.app;

import D1.b;
import D1.c;
import D1.d;
import android.app.PendingIntent;
import android.os.Parcel;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;

/* JADX INFO: loaded from: classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(b bVar) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        d dVarG = remoteActionCompat.f۷۲۵۷a;
        if (bVar.e(1)) {
            dVarG = bVar.g();
        }
        remoteActionCompat.f۷۲۵۷a = (IconCompat) dVarG;
        CharSequence charSequence = remoteActionCompat.f۷۲۵۸b;
        if (bVar.e(2)) {
            charSequence = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((c) bVar).f۸۳۹e);
        }
        remoteActionCompat.f۷۲۵۸b = charSequence;
        CharSequence charSequence2 = remoteActionCompat.f۷۲۵۹c;
        if (bVar.e(3)) {
            charSequence2 = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((c) bVar).f۸۳۹e);
        }
        remoteActionCompat.f۷۲۵۹c = charSequence2;
        remoteActionCompat.f۷۲۶۰d = (PendingIntent) bVar.f(remoteActionCompat.f۷۲۶۰d, 4);
        boolean z3 = remoteActionCompat.f۷۲۶۱e;
        if (bVar.e(5)) {
            z3 = ((c) bVar).f۸۳۹e.readInt() != 0;
        }
        remoteActionCompat.f۷۲۶۱e = z3;
        boolean z4 = remoteActionCompat.f۷۲۶۲f;
        if (bVar.e(6)) {
            z4 = ((c) bVar).f۸۳۹e.readInt() != 0;
        }
        remoteActionCompat.f۷۲۶۲f = z4;
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, b bVar) {
        bVar.getClass();
        IconCompat iconCompat = remoteActionCompat.f۷۲۵۷a;
        bVar.h(1);
        bVar.i(iconCompat);
        CharSequence charSequence = remoteActionCompat.f۷۲۵۸b;
        bVar.h(2);
        Parcel parcel = ((c) bVar).f۸۳۹e;
        TextUtils.writeToParcel(charSequence, parcel, 0);
        CharSequence charSequence2 = remoteActionCompat.f۷۲۵۹c;
        bVar.h(3);
        TextUtils.writeToParcel(charSequence2, parcel, 0);
        PendingIntent pendingIntent = remoteActionCompat.f۷۲۶۰d;
        bVar.h(4);
        parcel.writeParcelable(pendingIntent, 0);
        boolean z3 = remoteActionCompat.f۷۲۶۱e;
        bVar.h(5);
        parcel.writeInt(z3 ? 1 : 0);
        boolean z4 = remoteActionCompat.f۷۲۶۲f;
        bVar.h(6);
        parcel.writeInt(z4 ? 1 : 0);
    }
}
