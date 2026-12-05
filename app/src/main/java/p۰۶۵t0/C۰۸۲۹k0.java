package p۰۶۵t0;

import N0.m;
import N0.n;
import android.os.Parcel;
import p۰۳۶k0.c;

/* JADX INFO: renamed from: t0.k0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۸۲۹k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Parcel f۱۱۲۸۳a;

    public long a() {
        long j3;
        Parcel parcel = this.f۱۱۲۸۳a;
        byte b3 = parcel.readByte();
        if (b3 == 1) {
            j3 = 4294967296L;
        } else {
            j3 = b3 == 2 ? 8589934592L : 0L;
        }
        if (!n.a(j3, 0L)) {
            return c.q0(parcel.readFloat(), j3);
        }
        n[] nVarArr = m.f۴۶۱۱b;
        return m.f۴۶۱۲c;
    }

    public void b(byte b3) {
        this.f۱۱۲۸۳a.writeByte(b3);
    }

    public void c(float f3) {
        this.f۱۱۲۸۳a.writeFloat(f3);
    }

    public void d(long j3) {
        long jB = m.b(j3);
        byte b3 = 0;
        if (!n.a(jB, 0L)) {
            if (n.a(jB, 4294967296L)) {
                b3 = 1;
            } else if (n.a(jB, 8589934592L)) {
                b3 = 2;
            }
        }
        b(b3);
        if (n.a(m.b(j3), 0L)) {
            return;
        }
        c(m.c(j3));
    }
}
