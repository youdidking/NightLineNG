package p۰۶۷t2;

import java.util.Iterator;
import p۰۴۱l2.c;

/* JADX INFO: loaded from: classes.dex */
public final class e implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f۱۱۵۲۲a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f f۱۱۵۲۳b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f۱۱۵۲۴c;

    public e(e eVar) {
        this.f۱۱۵۲۲a = 0;
        k kVar = k.f۱۱۵۲۸i;
        this.f۱۱۵۲۳b = eVar;
        this.f۱۱۵۲۴c = kVar;
    }

    @Override // p۰۶۷t2.f
    public final Iterator iterator() {
        switch (this.f۱۱۵۲۲a) {
            case 0:
                return new d(this);
            case 1:
                return new d(this, (byte) 0);
            default:
                return new m(this);
        }
    }

    public /* synthetic */ e(f fVar, c cVar, int i3) {
        this.f۱۱۵۲۲a = i3;
        this.f۱۱۵۲۳b = fVar;
        this.f۱۱۵۲۴c = cVar;
    }
}
