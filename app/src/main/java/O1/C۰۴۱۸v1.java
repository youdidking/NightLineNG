package O1;

import H.C۰۱۸۱d;
import H.C۰۲۰۷q;
import java.io.IOException;
import java.util.List;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: renamed from: O1.v1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C۰۴۱۸v1 implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۵۹۲۲h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۵۹۲۳i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f۵۹۲۴j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Y1.c f۵۹۲۵k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f۵۹۲۶l;

    public /* synthetic */ C۰۴۱۸v1(int i3, String str, p۰۴۱l2.a aVar, int i4, int i5) {
        this.f۵۹۲۲h = i5;
        this.f۵۹۲۳i = i3;
        this.f۵۹۲۴j = str;
        this.f۵۹۲۵k = aVar;
        this.f۵۹۲۶l = i4;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) throws XmlPullParserException, IOException {
        int i3 = this.f۵۹۲۲h;
        C۰۲۰۷q r4 = (C۰۲۰۷q) obj;
        ((Integer) obj2).intValue();
        switch (i3) {
            case 0:
                p۰۳۶k0.c.a(this.f۵۹۲۳i, (String) this.f۵۹۲۴j, (p۰۴۱l2.a) this.f۵۹۲۵k, r4, C۰۱۸۱d.Z(this.f۵۹۲۶l | 1));
                break;
            case 1:
                p۰۳۶k0.c.l(this.f۵۹۲۳i, (String) this.f۵۹۲۴j, (p۰۴۱l2.a) this.f۵۹۲۵k, r4, C۰۱۸۱d.Z(this.f۵۹۲۶l | 1));
                break;
            default:
                p۰۵۳o2.a.l((List) this.f۵۹۲۴j, this.f۵۹۲۳i, (p۰۴۱l2.c) this.f۵۹۲۵k, r4, C۰۱۸۱d.Z(this.f۵۹۲۶l | 1));
                break;
        }
        return Y1.n.f۶۷۷۲a;
    }

    public /* synthetic */ C۰۴۱۸v1(List list, int i3, p۰۴۱l2.c cVar, int i4) {
        this.f۵۹۲۲h = 2;
        this.f۵۹۲۴j = list;
        this.f۵۹۲۳i = i3;
        this.f۵۹۲۵k = cVar;
        this.f۵۹۲۶l = i4;
    }
}
