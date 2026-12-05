package D1;

import A.k;
import android.os.Parcel;
import android.util.SparseIntArray;
import p۰۳۱j.C۰۵۹۰e;

/* JADX INFO: loaded from: classes.dex */
public final class c extends b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SparseIntArray f۸۳۸d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Parcel f۸۳۹e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f۸۴۰f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f۸۴۱g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f۸۴۲h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f۸۴۳i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f۸۴۴j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f۸۴۵k;

    public c(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), "", new C۰۵۹۰e(), new C۰۵۹۰e(), new C۰۵۹۰e());
    }

    @Override // D1.b
    public final c a() {
        Parcel parcel = this.f۸۳۹e;
        int iDataPosition = parcel.dataPosition();
        int i3 = this.f۸۴۴j;
        if (i3 == this.f۸۴۰f) {
            i3 = this.f۸۴۱g;
        }
        return new c(parcel, iDataPosition, i3, k.k(new StringBuilder(), this.f۸۴۲h, "  "), this.f۸۳۵a, this.f۸۳۶b, this.f۸۳۷c);
    }

    @Override // D1.b
    public final boolean e(int i3) {
        while (this.f۸۴۴j < this.f۸۴۱g) {
            int i4 = this.f۸۴۵k;
            if (i4 == i3) {
                return true;
            }
            if (String.valueOf(i4).compareTo(String.valueOf(i3)) > 0) {
                return false;
            }
            int i5 = this.f۸۴۴j;
            Parcel parcel = this.f۸۳۹e;
            parcel.setDataPosition(i5);
            int i6 = parcel.readInt();
            this.f۸۴۵k = parcel.readInt();
            this.f۸۴۴j += i6;
        }
        return this.f۸۴۵k == i3;
    }

    @Override // D1.b
    public final void h(int i3) {
        int i4 = this.f۸۴۳i;
        SparseIntArray sparseIntArray = this.f۸۳۸d;
        Parcel parcel = this.f۸۳۹e;
        if (i4 >= 0) {
            int i5 = sparseIntArray.get(i4);
            int iDataPosition = parcel.dataPosition();
            parcel.setDataPosition(i5);
            parcel.writeInt(iDataPosition - i5);
            parcel.setDataPosition(iDataPosition);
        }
        this.f۸۴۳i = i3;
        sparseIntArray.put(i3, parcel.dataPosition());
        parcel.writeInt(0);
        parcel.writeInt(i3);
    }

    public c(Parcel parcel, int i3, int i4, String str, C۰۵۹۰e r5, C۰۵۹۰e r6, C۰۵۹۰e r7) {
        super(r5, r6, r7);
        this.f۸۳۸d = new SparseIntArray();
        this.f۸۴۳i = -1;
        this.f۸۴۵k = -1;
        this.f۸۳۹e = parcel;
        this.f۸۴۰f = i3;
        this.f۸۴۱g = i4;
        this.f۸۴۴j = i3;
        this.f۸۴۲h = str;
    }
}
