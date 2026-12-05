package U2;

import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f۶۵۳۹a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Reader f۶۵۴۰b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int[] f۶۵۴۱c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f۶۵۴۲d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f۶۵۴۳e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f۶۵۴۴f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f۶۵۴۵g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۶۵۴۶h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f۶۵۴۷i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f۶۵۴۸j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final char[] f۶۵۴۹k;

    public b(String str) {
        StringReader stringReader = new StringReader(str);
        this.f۶۵۴۳e = 0;
        this.f۶۵۴۵g = 0;
        this.f۶۵۴۶h = 0;
        this.f۶۵۴۷i = 0;
        this.f۶۵۴۸j = 0;
        this.f۶۵۴۱c = new int[0];
        this.f۶۵۴۲d = 0;
        this.f۶۵۴۰b = stringReader;
        this.f۶۵۴۴f = false;
        this.f۶۵۴۹k = new char[1025];
        this.f۶۵۳۹a = "'string'";
    }

    public final boolean a(int i3) {
        if (!this.f۶۵۴۴f && this.f۶۵۴۳e + i3 >= this.f۶۵۴۲d) {
            Reader reader = this.f۶۵۴۰b;
            char[] cArr = this.f۶۵۴۹k;
            try {
                int i4 = reader.read(cArr, 0, 1024);
                if (i4 > 0) {
                    int i5 = this.f۶۵۴۲d;
                    int i6 = this.f۶۵۴۳e;
                    int i7 = i5 - i6;
                    this.f۶۵۴۱c = Arrays.copyOfRange(this.f۶۵۴۱c, i6, i5 + i4);
                    if (Character.isHighSurrogate(cArr[i4 - 1])) {
                        if (reader.read(cArr, i4, 1) == -1) {
                            this.f۶۵۴۴f = true;
                        } else {
                            i4++;
                        }
                    }
                    int i8 = 32;
                    int iCharCount = 0;
                    while (iCharCount < i4) {
                        int iCodePointAt = Character.codePointAt(cArr, iCharCount);
                        this.f۶۵۴۱c[i7] = iCodePointAt;
                        if ((iCodePointAt >= 32 && iCodePointAt <= 126) || iCodePointAt == 9 || iCodePointAt == 10 || iCodePointAt == 13 || iCodePointAt == 133 || ((iCodePointAt >= 160 && iCodePointAt <= 55295) || ((iCodePointAt >= 57344 && iCodePointAt <= 65533) || (iCodePointAt >= 65536 && iCodePointAt <= 1114111)))) {
                            iCharCount += Character.charCount(iCodePointAt);
                        } else {
                            iCharCount = i4;
                            i8 = iCodePointAt;
                        }
                        i7++;
                    }
                    this.f۶۵۴۲d = i7;
                    this.f۶۵۴۳e = 0;
                    if (i8 != 32) {
                        throw new a(i7 - 1, i8, this.f۶۵۳۹a);
                    }
                } else {
                    this.f۶۵۴۴f = true;
                }
            } catch (IOException e3) {
                throw new L2.b(e3);
            }
        }
        return this.f۶۵۴۳e + i3 < this.f۶۵۴۲d;
    }

    public final void b(int i3) {
        for (int i4 = 0; i4 < i3 && a(0); i4++) {
            int[] iArr = this.f۶۵۴۱c;
            int i5 = this.f۶۵۴۳e;
            this.f۶۵۴۳e = i5 + 1;
            int i6 = iArr[i5];
            this.f۶۵۴۵g++;
            this.f۶۵۴۶h++;
            if (X2.a.f۶۶۸۰d.a(i6) || (i6 == 13 && a(0) && this.f۶۵۴۱c[this.f۶۵۴۳e] != 10)) {
                this.f۶۵۴۷i++;
                this.f۶۵۴۸j = 0;
            } else if (i6 != 65279) {
                this.f۶۵۴۸j++;
            }
        }
    }

    public final L2.a c() {
        return new L2.a(this.f۶۵۳۹a, this.f۶۵۴۷i, this.f۶۵۴۸j, this.f۶۵۴۱c, this.f۶۵۴۳e);
    }

    public final int d() {
        if (a(0)) {
            return this.f۶۵۴۱c[this.f۶۵۴۳e];
        }
        return 0;
    }

    public final int e(int i3) {
        if (a(i3)) {
            return this.f۶۵۴۱c[this.f۶۵۴۳e + i3];
        }
        return 0;
    }

    public final String f(int i3) {
        if (i3 == 0) {
            return "";
        }
        if (a(i3)) {
            return new String(this.f۶۵۴۱c, this.f۶۵۴۳e, i3);
        }
        int[] iArr = this.f۶۵۴۱c;
        int i4 = this.f۶۵۴۳e;
        return new String(iArr, i4, Math.min(i3, this.f۶۵۴۲d - i4));
    }

    public final String g(int i3) {
        String strF = f(i3);
        this.f۶۵۴۳e += i3;
        this.f۶۵۴۵g += i3;
        this.f۶۵۴۶h += i3;
        this.f۶۵۴۸j += i3;
        return strF;
    }
}
