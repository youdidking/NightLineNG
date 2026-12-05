package p۰۳۴j2;

import N.c;
import java.io.File;
import java.util.Iterator;
import p۰۴۱l2.a;
import p۰۴۵m2.j;
import p۰۶۷t2.f;

/* JADX INFO: loaded from: classes.dex */
public final class i implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f۸۶۸۸a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f۸۶۸۹b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f۸۶۹۰c;

    public i(File file) {
        j jVar = j.f۸۶۹۱h;
        j.f(file, "start");
        this.f۸۶۸۹b = file;
        this.f۸۶۹۰c = jVar;
    }

    @Override // p۰۶۷t2.f
    public final Iterator iterator() {
        switch (this.f۸۶۸۸a) {
            case 0:
                return new g(this);
            default:
                return new c(this);
        }
    }

    public i(a aVar, p۰۴۱l2.c cVar) {
        j.f(cVar, "getNextValue");
        this.f۸۶۸۹b = aVar;
        this.f۸۶۹۰c = cVar;
    }
}
