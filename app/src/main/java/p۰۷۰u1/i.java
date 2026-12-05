package p۰۷۰u1;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f۱۱۵۹۰a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f۱۱۵۹۱b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f۱۱۵۹۲c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f۱۱۵۹۳d;

    public i(int i3, int i4, long j3, long j4) {
        this.f۱۱۵۹۰a = i3;
        this.f۱۱۵۹۱b = i4;
        this.f۱۱۵۹۲c = j3;
        this.f۱۱۵۹۳d = j4;
    }

    public static i a(File file) throws IOException {
        DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
        try {
            i iVar = new i(dataInputStream.readInt(), dataInputStream.readInt(), dataInputStream.readLong(), dataInputStream.readLong());
            dataInputStream.close();
            return iVar;
        } catch (Throwable th) {
            try {
                dataInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public final void b(File file) throws IOException {
        file.delete();
        DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(file));
        try {
            dataOutputStream.writeInt(this.f۱۱۵۹۰a);
            dataOutputStream.writeInt(this.f۱۱۵۹۱b);
            dataOutputStream.writeLong(this.f۱۱۵۹۲c);
            dataOutputStream.writeLong(this.f۱۱۵۹۳d);
            dataOutputStream.close();
        } catch (Throwable th) {
            try {
                dataOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.f۱۱۵۹۱b == iVar.f۱۱۵۹۱b && this.f۱۱۵۹۲c == iVar.f۱۱۵۹۲c && this.f۱۱۵۹۰a == iVar.f۱۱۵۹۰a && this.f۱۱۵۹۳d == iVar.f۱۱۵۹۳d;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.f۱۱۵۹۱b), Long.valueOf(this.f۱۱۵۹۲c), Integer.valueOf(this.f۱۱۵۹۰a), Long.valueOf(this.f۱۱۵۹۳d));
    }
}
