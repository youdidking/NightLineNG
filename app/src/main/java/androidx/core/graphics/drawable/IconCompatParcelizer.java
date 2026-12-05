package androidx.core.graphics.drawable;

import D1.b;
import D1.c;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Parcel;
import android.os.Parcelable;
import java.nio.charset.Charset;
import p۰۳۳j1.i;

/* JADX INFO: loaded from: classes.dex */
public class IconCompatParcelizer {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static IconCompat read(b bVar) {
        Parcelable parcelable;
        IconCompat iconCompat = new IconCompat();
        int i3 = iconCompat.f۷۲۶۴a;
        if (bVar.e(1)) {
            i3 = ((c) bVar).f۸۳۹e.readInt();
        }
        iconCompat.f۷۲۶۴a = i3;
        byte[] bArr = iconCompat.f۷۲۶۶c;
        if (bVar.e(2)) {
            Parcel parcel = ((c) bVar).f۸۳۹e;
            int i4 = parcel.readInt();
            if (i4 < 0) {
                bArr = null;
            } else {
                byte[] bArr2 = new byte[i4];
                parcel.readByteArray(bArr2);
                bArr = bArr2;
            }
        }
        iconCompat.f۷۲۶۶c = bArr;
        iconCompat.f۷۲۶۷d = bVar.f(iconCompat.f۷۲۶۷d, 3);
        int i5 = iconCompat.f۷۲۶۸e;
        if (bVar.e(4)) {
            i5 = ((c) bVar).f۸۳۹e.readInt();
        }
        iconCompat.f۷۲۶۸e = i5;
        int i6 = iconCompat.f۷۲۶۹f;
        if (bVar.e(5)) {
            i6 = ((c) bVar).f۸۳۹e.readInt();
        }
        iconCompat.f۷۲۶۹f = i6;
        iconCompat.f۷۲۷۰g = (ColorStateList) bVar.f(iconCompat.f۷۲۷۰g, 6);
        String string = iconCompat.f۷۲۷۲i;
        if (bVar.e(7)) {
            string = ((c) bVar).f۸۳۹e.readString();
        }
        iconCompat.f۷۲۷۲i = string;
        String string2 = iconCompat.f۷۲۷۳j;
        if (bVar.e(8)) {
            string2 = ((c) bVar).f۸۳۹e.readString();
        }
        iconCompat.f۷۲۷۳j = string2;
        iconCompat.f۷۲۷۱h = PorterDuff.Mode.valueOf(iconCompat.f۷۲۷۲i);
        switch (iconCompat.f۷۲۶۴a) {
            case -1:
                parcelable = iconCompat.f۷۲۶۷d;
                if (parcelable == null) {
                    throw new IllegalArgumentException("Invalid icon");
                }
                break;
            case 0:
            default:
                return iconCompat;
            case 1:
            case 5:
                parcelable = iconCompat.f۷۲۶۷d;
                if (parcelable == null) {
                    byte[] bArr3 = iconCompat.f۷۲۶۶c;
                    iconCompat.f۷۲۶۵b = bArr3;
                    iconCompat.f۷۲۶۴a = 3;
                    iconCompat.f۷۲۶۸e = 0;
                    iconCompat.f۷۲۶۹f = bArr3.length;
                }
                return iconCompat;
            case 2:
            case 4:
            case i.STRING_SET_FIELD_NUMBER /* 6 */:
                String str = new String(iconCompat.f۷۲۶۶c, Charset.forName("UTF-16"));
                iconCompat.f۷۲۶۵b = str;
                if (iconCompat.f۷۲۶۴a == 2 && iconCompat.f۷۲۷۳j == null) {
                    iconCompat.f۷۲۷۳j = str.split(":", -1)[0];
                }
                return iconCompat;
            case 3:
                iconCompat.f۷۲۶۵b = iconCompat.f۷۲۶۶c;
                return iconCompat;
        }
        iconCompat.f۷۲۶۵b = parcelable;
        return iconCompat;
    }

    public static void write(IconCompat iconCompat, b bVar) {
        bVar.getClass();
        iconCompat.f۷۲۷۲i = iconCompat.f۷۲۷۱h.name();
        switch (iconCompat.f۷۲۶۴a) {
            case -1:
            case 1:
            case 5:
                iconCompat.f۷۲۶۷d = (Parcelable) iconCompat.f۷۲۶۵b;
                break;
            case 2:
                iconCompat.f۷۲۶۶c = ((String) iconCompat.f۷۲۶۵b).getBytes(Charset.forName("UTF-16"));
                break;
            case 3:
                iconCompat.f۷۲۶۶c = (byte[]) iconCompat.f۷۲۶۵b;
                break;
            case 4:
            case i.STRING_SET_FIELD_NUMBER /* 6 */:
                iconCompat.f۷۲۶۶c = iconCompat.f۷۲۶۵b.toString().getBytes(Charset.forName("UTF-16"));
                break;
        }
        int i3 = iconCompat.f۷۲۶۴a;
        if (-1 != i3) {
            bVar.h(1);
            ((c) bVar).f۸۳۹e.writeInt(i3);
        }
        byte[] bArr = iconCompat.f۷۲۶۶c;
        if (bArr != null) {
            bVar.h(2);
            int length = bArr.length;
            Parcel parcel = ((c) bVar).f۸۳۹e;
            parcel.writeInt(length);
            parcel.writeByteArray(bArr);
        }
        Parcelable parcelable = iconCompat.f۷۲۶۷d;
        if (parcelable != null) {
            bVar.h(3);
            ((c) bVar).f۸۳۹e.writeParcelable(parcelable, 0);
        }
        int i4 = iconCompat.f۷۲۶۸e;
        if (i4 != 0) {
            bVar.h(4);
            ((c) bVar).f۸۳۹e.writeInt(i4);
        }
        int i5 = iconCompat.f۷۲۶۹f;
        if (i5 != 0) {
            bVar.h(5);
            ((c) bVar).f۸۳۹e.writeInt(i5);
        }
        ColorStateList colorStateList = iconCompat.f۷۲۷۰g;
        if (colorStateList != null) {
            bVar.h(6);
            ((c) bVar).f۸۳۹e.writeParcelable(colorStateList, 0);
        }
        String str = iconCompat.f۷۲۷۲i;
        if (str != null) {
            bVar.h(7);
            ((c) bVar).f۸۳۹e.writeString(str);
        }
        String str2 = iconCompat.f۷۲۷۳j;
        if (str2 != null) {
            bVar.h(8);
            ((c) bVar).f۸۳۹e.writeString(str2);
        }
    }
}
