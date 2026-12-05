package p۰۵۹r0;

import Y0.d;

/* JADX INFO: loaded from: classes.dex */
public final class a extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public f f۱۰۲۸۴a;

    @Override // Y0.d
    public final Object A(h hVar) {
        if (hVar == this.f۱۰۲۸۴a.getKey()) {
            return this.f۱۰۲۸۴a.getValue();
        }
        d.R("Check failed.");
        throw null;
    }

    @Override // Y0.d
    public final boolean n(h hVar) {
        return hVar == this.f۱۰۲۸۴a.getKey();
    }
}
