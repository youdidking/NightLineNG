package I0;

import java.util.Locale;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Locale f۳۳۹۶a;

    public a(Locale locale) {
        this.f۳۳۹۶a = locale;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof a)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return j.a(this.f۳۳۹۶a.toLanguageTag(), ((a) obj).f۳۳۹۶a.toLanguageTag());
    }

    public final int hashCode() {
        return this.f۳۳۹۶a.toLanguageTag().hashCode();
    }

    public final String toString() {
        return this.f۳۳۹۶a.toLanguageTag();
    }
}
