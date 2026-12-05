package p۰۷۱u2;

import java.nio.charset.Charset;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Charset f۱۱۶۰۰a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Charset f۱۱۶۰۱b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Charset f۱۱۶۰۲c;

    static {
        Charset charsetForName = Charset.forName("UTF-8");
        j.e(charsetForName, "forName(...)");
        f۱۱۶۰۰a = charsetForName;
        j.e(Charset.forName("UTF-16"), "forName(...)");
        j.e(Charset.forName("UTF-16BE"), "forName(...)");
        j.e(Charset.forName("UTF-16LE"), "forName(...)");
        Charset charsetForName2 = Charset.forName("US-ASCII");
        j.e(charsetForName2, "forName(...)");
        f۱۱۶۰۱b = charsetForName2;
        Charset charsetForName3 = Charset.forName("ISO-8859-1");
        j.e(charsetForName3, "forName(...)");
        f۱۱۶۰۲c = charsetForName3;
    }
}
