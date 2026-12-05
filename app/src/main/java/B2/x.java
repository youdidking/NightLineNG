package B2;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public final class x implements p۰۴۰l1.n {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۶۳۸h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f۶۳۹i;

    public /* synthetic */ x(String str, int i3) {
        this.f۶۳۸h = i3;
        this.f۶۳۹i = str;
    }

    @Override // p۰۴۰l1.n
    public boolean e(CharSequence charSequence, int i3, int i4, p۰۴۰l1.t tVar) {
        if (!TextUtils.equals(charSequence.subSequence(i3, i4), this.f۶۳۹i)) {
            return true;
        }
        tVar.f۸۹۱۸c = (tVar.f۸۹۱۸c & 3) | 4;
        return false;
    }

    public String toString() {
        switch (this.f۶۳۸h) {
            case 0:
                return "<" + this.f۶۳۹i + '>';
            default:
                return super.toString();
        }
    }

    @Override // p۰۴۰l1.n
    public Object c() {
        return this;
    }
}
