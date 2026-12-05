package F;

import java.util.LinkedHashMap;
import p۰۹۰z2.InterfaceC۰۹۱۶e;

/* JADX INFO: loaded from: classes.dex */
public final class D implements p۰۵۵q.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f۱۹۰۷a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f۱۹۰۸b = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p۰۸۷z.s f۱۹۰۹c;

    public D(p۰۵۵q.l lVar, long j3) {
        this.f۱۹۰۷a = j3;
        this.f۱۹۰۹c = new p۰۸۷z.s(lVar.f۱۰۰۰۷a, 4, this);
    }

    @Override // p۰۵۵q.k
    public final InterfaceC۰۹۱۶e a() {
        return this.f۱۹۰۹c;
    }
}
