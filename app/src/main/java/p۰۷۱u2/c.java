package p۰۷۱u2;

import java.util.Iterator;
import p۰۴۱l2.e;
import p۰۴۵m2.j;
import p۰۶۷t2.f;

/* JADX INFO: loaded from: classes.dex */
public final class c implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CharSequence f۱۱۶۰۹a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f۱۱۶۱۰b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f۱۱۶۱۱c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e f۱۱۶۱۲d;

    public c(CharSequence charSequence, int i3, int i4, e eVar) {
        j.f(charSequence, "input");
        this.f۱۱۶۰۹a = charSequence;
        this.f۱۱۶۱۰b = i3;
        this.f۱۱۶۱۱c = i4;
        this.f۱۱۶۱۲d = eVar;
    }

    @Override // p۰۶۷t2.f
    public final Iterator iterator() {
        return new b(this);
    }
}
