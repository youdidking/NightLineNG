package D0;

import A.k;
import B.C۰۰۱۸o;
import C0.p;
import Z1.m;
import c2.i;
import java.text.BreakIterator;
import java.util.Locale;
import p۰۳۸l.H;
import p۰۴۵m2.j;
import p۰۹۰z2.InterfaceC۰۹۱۶e;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f۸۲۹a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f۸۳۰b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f۸۳۱c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f۸۳۲d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f۸۳۳e;

    public /* synthetic */ f() {
    }

    public void a(int i3) {
        int i4 = this.f۸۳۰b;
        int i5 = this.f۸۳۱c;
        if (i3 > i5 || i4 > i3) {
            StringBuilder sb = new StringBuilder("Invalid offset: ");
            sb.append(i3);
            sb.append(". Valid range is [");
            sb.append(i4);
            sb.append(" , ");
            throw new IllegalArgumentException(k.j(sb, i5, ']').toString());
        }
    }

    public int b() {
        C۰۰۱۸o r3 = (C۰۰۱۸o) this.f۸۳۳e;
        if (r3 == null) {
            return ((String) this.f۸۳۲d).length();
        }
        return (r3.f۳۲۷b - r3.b()) + (((String) this.f۸۳۲d).length() - (this.f۸۳۱c - this.f۸۳۰b));
    }

    public boolean c(int i3) {
        return i3 <= this.f۸۳۱c && this.f۸۳۰b + 1 <= i3 && Character.isLetterOrDigit(Character.codePointBefore((CharSequence) this.f۸۳۲d, i3));
    }

    public boolean d(int i3) {
        int i4 = this.f۸۳۰b + 1;
        if (i3 > this.f۸۳۱c || i4 > i3) {
            return false;
        }
        return p۰۵۳o2.a.e0(Character.codePointBefore((CharSequence) this.f۸۳۲d, i3));
    }

    public boolean e(int i3) {
        return i3 < this.f۸۳۱c && this.f۸۳۰b <= i3 && Character.isLetterOrDigit(Character.codePointAt((CharSequence) this.f۸۳۲d, i3));
    }

    public boolean f(int i3) {
        if (i3 >= this.f۸۳۱c || this.f۸۳۰b > i3) {
            return false;
        }
        return p۰۵۳o2.a.e0(Character.codePointAt((CharSequence) this.f۸۳۲d, i3));
    }

    public void g(int i3, int i4, String str) {
        if (i3 > i4) {
            throw new IllegalArgumentException(H.d(i3, "start index must be less than or equal to end index: ", " > ", i4).toString());
        }
        if (i3 < 0) {
            throw new IllegalArgumentException(k.d(i3, "start must be non-negative, but was ").toString());
        }
        C۰۰۱۸o r3 = (C۰۰۱۸o) this.f۸۳۳e;
        if (r3 == null) {
            int iMax = Math.max(255, str.length() + 128);
            char[] cArr = new char[iMax];
            int iMin = Math.min(i3, 64);
            int iMin2 = Math.min(((String) this.f۸۳۲d).length() - i4, 64);
            String str2 = (String) this.f۸۳۲d;
            int i5 = i3 - iMin;
            j.d(str2, "null cannot be cast to non-null type java.lang.String");
            str2.getChars(i5, i3, cArr, 0);
            String str3 = (String) this.f۸۳۲d;
            int i6 = iMax - iMin2;
            int i7 = iMin2 + i4;
            j.d(str3, "null cannot be cast to non-null type java.lang.String");
            str3.getChars(i4, i7, cArr, i6);
            str.getChars(0, str.length(), cArr, iMin);
            int length = str.length() + iMin;
            C۰۰۱۸o r9 = new C۰۰۱۸o();
            r9.f۳۲۷b = iMax;
            r9.f۳۳۰e = cArr;
            r9.f۳۲۸c = length;
            r9.f۳۲۹d = i6;
            this.f۸۳۳e = r9;
            this.f۸۳۰b = i5;
            this.f۸۳۱c = i7;
            return;
        }
        int i8 = this.f۸۳۰b;
        int i9 = i3 - i8;
        int i10 = i4 - i8;
        if (i9 < 0 || i10 > r3.f۳۲۷b - r3.b()) {
            this.f۸۳۲d = toString();
            this.f۸۳۳e = null;
            this.f۸۳۰b = -1;
            this.f۸۳۱c = -1;
            g(i3, i4, str);
            return;
        }
        int length2 = str.length() - (i10 - i9);
        if (length2 > r3.b()) {
            int iB = length2 - r3.b();
            int i11 = r3.f۳۲۷b;
            do {
                i11 *= 2;
            } while (i11 - r3.f۳۲۷b < iB);
            char[] cArr2 = new char[i11];
            m.Y((char[]) r3.f۳۳۰e, cArr2, 0, 0, r3.f۳۲۸c);
            int i12 = r3.f۳۲۷b;
            int i13 = r3.f۳۲۹d;
            int i14 = i12 - i13;
            int i15 = i11 - i14;
            m.Y((char[]) r3.f۳۳۰e, cArr2, i15, i13, i14 + i13);
            r3.f۳۳۰e = cArr2;
            r3.f۳۲۷b = i11;
            r3.f۳۲۹d = i15;
        }
        int i16 = r3.f۳۲۸c;
        if (i9 < i16 && i10 <= i16) {
            int i17 = i16 - i10;
            char[] cArr3 = (char[]) r3.f۳۳۰e;
            m.Y(cArr3, cArr3, r3.f۳۲۹d - i17, i10, i16);
            r3.f۳۲۸c = i9;
            r3.f۳۲۹d -= i17;
        } else if (i9 >= i16 || i10 < i16) {
            int iB2 = r3.b() + i9;
            int iB3 = r3.b() + i10;
            int i18 = r3.f۳۲۹d;
            char[] cArr4 = (char[]) r3.f۳۳۰e;
            m.Y(cArr4, cArr4, r3.f۳۲۸c, i18, iB2);
            r3.f۳۲۸c += iB2 - i18;
            r3.f۳۲۹d = iB3;
        } else {
            r3.f۳۲۹d = r3.b() + i10;
            r3.f۳۲۸c = i9;
        }
        str.getChars(0, str.length(), (char[]) r3.f۳۳۰e, r3.f۳۲۸c);
        r3.f۳۲۸c = str.length() + r3.f۳۲۸c;
    }

    public String toString() {
        switch (this.f۸۲۹a) {
            case 1:
                C۰۰۱۸o r3 = (C۰۰۱۸o) this.f۸۳۳e;
                if (r3 == null) {
                    return (String) this.f۸۳۲d;
                }
                StringBuilder sb = new StringBuilder();
                sb.append((CharSequence) this.f۸۳۲d, 0, this.f۸۳۰b);
                sb.append((char[]) r3.f۳۳۰e, 0, r3.f۳۲۸c);
                char[] cArr = (char[]) r3.f۳۳۰e;
                int i3 = r3.f۳۲۹d;
                sb.append(cArr, i3, r3.f۳۲۷b - i3);
                String str = (String) this.f۸۳۲d;
                sb.append((CharSequence) str, this.f۸۳۱c, str.length());
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public f(int i3, int i4, i iVar, InterfaceC۰۹۱۶e r5) {
        this.f۸۳۲d = r5;
        this.f۸۳۰b = i3;
        this.f۸۳۱c = i4;
        this.f۸۳۳e = iVar;
    }

    public f(CharSequence charSequence, int i3, Locale locale) {
        this.f۸۳۲d = charSequence;
        if (charSequence.length() < 0) {
            throw new IllegalArgumentException("input start index is outside the CharSequence".toString());
        }
        if (i3 < 0 || i3 > charSequence.length()) {
            throw new IllegalArgumentException("input end index is outside the CharSequence".toString());
        }
        BreakIterator wordInstance = BreakIterator.getWordInstance(locale);
        this.f۸۳۳e = wordInstance;
        this.f۸۳۰b = Math.max(0, -50);
        this.f۸۳۱c = Math.min(charSequence.length(), i3 + 50);
        wordInstance.setText(new p(charSequence, i3));
    }
}
