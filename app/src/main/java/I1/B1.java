package I1;

import java.net.Authenticator;
import java.net.PasswordAuthentication;

/* JADX INFO: loaded from: classes.dex */
public final class B1 extends Authenticator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f۳۴۱۰a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f۳۴۱۱b = "127.0.0.1";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f۳۴۱۲c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f۳۴۱۳d;

    public B1(int i3, String str, String str2) {
        this.f۳۴۱۰a = i3;
        this.f۳۴۱۲c = str;
        this.f۳۴۱۳d = str2;
    }

    @Override // java.net.Authenticator
    public final PasswordAuthentication getPasswordAuthentication() {
        if (getRequestorType() != Authenticator.RequestorType.PROXY || getRequestingPort() != this.f۳۴۱۰a || (!p۰۴۵m2.j.a(getRequestingHost(), this.f۳۴۱۱b) && !p۰۴۵m2.j.a(getRequestingHost(), "localhost"))) {
            return null;
        }
        char[] charArray = this.f۳۴۱۳d.toCharArray();
        p۰۴۵m2.j.e(charArray, "toCharArray(...)");
        return new PasswordAuthentication(this.f۳۴۱۲c, charArray);
    }
}
