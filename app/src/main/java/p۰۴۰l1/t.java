package p۰۴۰l1;

import H2.e;
import java.nio.ByteBuffer;
import p۰۴۴m1.a;
import p۰۴۴m1.b;

/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ThreadLocal f۸۹۱۵d = new ThreadLocal();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f۸۹۱۶a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f۸۹۱۷b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile int f۸۹۱۸c = 0;

    public t(e eVar, int i3) {
        this.f۸۹۱۷b = eVar;
        this.f۸۹۱۶a = i3;
    }

    public final int a(int i3) {
        a aVarC = c();
        int iA = aVarC.a(16);
        if (iA == 0) {
            return 0;
        }
        ByteBuffer byteBuffer = (ByteBuffer) aVarC.f۷۰۰۴k;
        int i4 = iA + aVarC.f۷۰۰۱h;
        return byteBuffer.getInt((i3 * 4) + byteBuffer.getInt(i4) + i4 + 4);
    }

    public final int b() {
        a aVarC = c();
        int iA = aVarC.a(16);
        if (iA == 0) {
            return 0;
        }
        int i3 = iA + aVarC.f۷۰۰۱h;
        return ((ByteBuffer) aVarC.f۷۰۰۴k).getInt(((ByteBuffer) aVarC.f۷۰۰۴k).getInt(i3) + i3);
    }

    public final a c() {
        short s3;
        ThreadLocal threadLocal = f۸۹۱۵d;
        a aVar = (a) threadLocal.get();
        if (aVar == null) {
            aVar = new a(2);
            threadLocal.set(aVar);
        }
        b bVar = (b) this.f۸۹۱۷b.f۳۳۳۵j;
        int iA = bVar.a(6);
        if (iA != 0) {
            int i3 = iA + bVar.f۷۰۰۱h;
            int i4 = (this.f۸۹۱۶a * 4) + ((ByteBuffer) bVar.f۷۰۰۴k).getInt(i3) + i3 + 4;
            int i5 = ((ByteBuffer) bVar.f۷۰۰۴k).getInt(i4) + i4;
            ByteBuffer byteBuffer = (ByteBuffer) bVar.f۷۰۰۴k;
            aVar.f۷۰۰۴k = byteBuffer;
            if (byteBuffer != null) {
                aVar.f۷۰۰۱h = i5;
                int i6 = i5 - byteBuffer.getInt(i5);
                aVar.f۷۰۰۲i = i6;
                s3 = ((ByteBuffer) aVar.f۷۰۰۴k).getShort(i6);
            } else {
                s3 = 0;
                aVar.f۷۰۰۱h = 0;
                aVar.f۷۰۰۲i = 0;
            }
            aVar.f۷۰۰۳j = s3;
        }
        return aVar;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        a aVarC = c();
        int iA = aVarC.a(4);
        sb.append(Integer.toHexString(iA != 0 ? ((ByteBuffer) aVarC.f۷۰۰۴k).getInt(iA + aVarC.f۷۰۰۱h) : 0));
        sb.append(", codepoints:");
        int iB = b();
        for (int i3 = 0; i3 < iB; i3++) {
            sb.append(Integer.toHexString(a(i3)));
            sb.append(" ");
        }
        return sb.toString();
    }
}
