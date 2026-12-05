package androidx.datastore.preferences.protobuf;

import java.util.Arrays;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۴۶۷e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f۷۳۴۲a;

    public final byte[] a(byte[] bArr, int i3, int i4) {
        switch (this.f۷۳۴۲a) {
            case 0:
                return Arrays.copyOfRange(bArr, i3, i4 + i3);
            default:
                byte[] bArr2 = new byte[i4];
                System.arraycopy(bArr, i3, bArr2, 0, i4);
                return bArr2;
        }
    }
}
