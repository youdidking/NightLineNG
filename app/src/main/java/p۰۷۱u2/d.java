package p۰۷۱u2;

import X.k;
import Z1.E;
import java.util.List;
import java.util.regex.Matcher;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Matcher f۱۱۶۱۳a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CharSequence f۱۱۶۱۴b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public E f۱۱۶۱۵c;

    public d(Matcher matcher, CharSequence charSequence) {
        j.f(charSequence, "input");
        this.f۱۱۶۱۳a = matcher;
        this.f۱۱۶۱۴b = charSequence;
    }

    public final List a() {
        if (this.f۱۱۶۱۵c == null) {
            this.f۱۱۶۱۵c = new E(this);
        }
        E e3 = this.f۱۱۶۱۵c;
        j.c(e3);
        return e3;
    }

    public final p۰۶۰r2.d b() {
        Matcher matcher = this.f۱۱۶۱۳a;
        return k.P(matcher.start(), matcher.end());
    }
}
