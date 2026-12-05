package C0;

import H.Q;
import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class u implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f۷۱۴a;

    public /* synthetic */ u(int i3) {
        this.f۷۱۴a = i3;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f۷۱۴a) {
            case 0:
                Y1.g gVar = (Y1.g) obj;
                Y1.g gVar2 = (Y1.g) obj2;
                return (((Number) gVar.f۶۷۶۲i).intValue() - ((Number) gVar.f۶۷۶۱h).intValue()) - (((Number) gVar2.f۶۷۶۲i).intValue() - ((Number) gVar2.f۶۷۶۱h).intValue());
            case 1:
                return p۰۴۵m2.j.g(((Q) obj).f۲۶۷۸b, ((Q) obj2).f۲۶۷۸b);
            case 2:
                byte[] bArr = (byte[]) obj;
                byte[] bArr2 = (byte[]) obj2;
                if (bArr.length != bArr2.length) {
                    return bArr.length - bArr2.length;
                }
                for (int i3 = 0; i3 < bArr.length; i3++) {
                    byte b3 = bArr[i3];
                    byte b4 = bArr2[i3];
                    if (b3 != b4) {
                        return b3 - b4;
                    }
                }
                return 0;
            case 3:
                p۰۶۲s0.E e3 = (p۰۶۲s0.E) obj;
                p۰۶۲s0.E e4 = (p۰۶۲s0.E) obj2;
                float f3 = e3.f۱۰۴۷۰D.f۱۰۵۸۳r.f۱۰۵۳۹G;
                float f4 = e4.f۱۰۴۷۰D.f۱۰۵۸۳r.f۱۰۵۳۹G;
                return f3 == f4 ? p۰۴۵m2.j.g(e3.t(), e4.t()) : Float.compare(f3, f4);
            default:
                p۰۸۸z0.n nVar = (p۰۸۸z0.n) obj2;
                p۰۸۸z0.j jVar = ((p۰۸۸z0.n) obj).f۱۲۳۹۷d;
                p۰۸۸z0.t tVar = p۰۸۸z0.q.f۱۲۴۳۵n;
                Object objValueOf = jVar.f۱۲۳۸۹h.get(tVar);
                if (objValueOf == null) {
                    objValueOf = Float.valueOf(0.0f);
                }
                float fFloatValue = ((Number) objValueOf).floatValue();
                Object objValueOf2 = nVar.f۱۲۳۹۷d.f۱۲۳۸۹h.get(tVar);
                if (objValueOf2 == null) {
                    objValueOf2 = Float.valueOf(0.0f);
                }
                return Integer.valueOf(Float.compare(fFloatValue, ((Number) objValueOf2).floatValue())).intValue();
        }
    }
}
