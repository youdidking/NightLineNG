package I1;

import java.net.Authenticator;
import java.net.PasswordAuthentication;

/* JADX INFO: renamed from: I1.b1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۲۵۷b1 extends Authenticator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C۰۲۵۴a1 f۳۶۷۴a;

    public C۰۲۵۷b1(C۰۲۵۴a1 r3) {
        this.f۳۶۷۴a = r3;
    }

    @Override // java.net.Authenticator
    public final PasswordAuthentication getPasswordAuthentication() {
        if (getRequestorType() == Authenticator.RequestorType.PROXY) {
            int requestingPort = getRequestingPort();
            C۰۲۵۴a1 r3 = this.f۳۶۷۴a;
            if (requestingPort == r3.f۳۶۶۶a && (p۰۴۵m2.j.a(getRequestingHost(), "127.0.0.1") || p۰۴۵m2.j.a(getRequestingHost(), "localhost"))) {
                char[] charArray = r3.f۳۶۶۸c.toCharArray();
                p۰۴۵m2.j.e(charArray, "toCharArray(...)");
                return new PasswordAuthentication(r3.f۳۶۶۷b, charArray);
            }
        }
        return null;
    }
}
