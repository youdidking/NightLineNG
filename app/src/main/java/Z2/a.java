package Z2;

import A.k;
import O2.c;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CodingErrorAction;
import java.nio.charset.StandardCharsets;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final CharsetDecoder f۶۸۸۲a = StandardCharsets.UTF_8.newDecoder().onMalformedInput(CodingErrorAction.REPORT);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final O2.a f۶۸۸۳b = new O2.a();

    /* JADX WARN: Code duplicated, block: B:53:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:55:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:57:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:60:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:63:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:67:0x01db  */
    /* JADX WARN: Code duplicated, block: B:70:0x01e2  */
    public static String a(String str) {
        int i3;
        int i4;
        char[] cArr;
        char cCharAt;
        int i5;
        int i6;
        int length;
        char[] cArr2;
        O2.a aVar = f۶۸۸۳b;
        aVar.getClass();
        int length2 = str.length();
        int i7 = 0;
        while (i7 < length2) {
            char cCharAt2 = str.charAt(i7);
            boolean[] zArr = aVar.f۶۱۰۸c;
            if (cCharAt2 >= zArr.length || !zArr[cCharAt2]) {
                int length3 = str.length();
                char[] cArr3 = (char[]) c.f۶۱۱۰a.get();
                int i8 = 0;
                int length4 = 0;
                while (i7 < length3) {
                    if (i7 >= length3) {
                        throw new IndexOutOfBoundsException("Index exceeds specified range");
                    }
                    int i9 = i7 + 1;
                    char cCharAt3 = str.charAt(i7);
                    int codePoint = cCharAt3;
                    if (cCharAt3 >= 55296) {
                        codePoint = cCharAt3;
                        if (cCharAt3 <= 57343) {
                            if (cCharAt3 > 56319) {
                                throw new IllegalArgumentException("Unexpected low surrogate character '" + cCharAt3 + "' with value " + ((int) cCharAt3) + " at index " + i7);
                            }
                            if (i9 == length3) {
                                codePoint = -cCharAt3;
                            } else {
                                char cCharAt4 = str.charAt(i9);
                                if (!Character.isLowSurrogate(cCharAt4)) {
                                    throw new IllegalArgumentException("Expected low surrogate but got char '" + cCharAt4 + "' with value " + ((int) cCharAt4) + " at index " + i9);
                                }
                                codePoint = Character.toCodePoint(cCharAt3, cCharAt4);
                            }
                        }
                    }
                    if (codePoint < 0) {
                        throw new IllegalArgumentException("Trailing high surrogate at end of input");
                    }
                    if (codePoint >= zArr.length || !zArr[codePoint]) {
                        if (codePoint == 32 && aVar.f۶۱۰۷b) {
                            cArr = O2.a.f۶۱۰۵d;
                        } else {
                            char[] cArr4 = O2.a.f۶۱۰۶e;
                            if (codePoint <= 127) {
                                i3 = 1;
                                i4 = 2;
                                cArr = new char[]{'%', cArr4[codePoint >>> 4], cArr4[codePoint & 15]};
                            } else if (codePoint <= 2047) {
                                cArr = new char[]{'%', cArr4[(codePoint >>> 10) | 12], cArr4[(codePoint >>> 6) & 15], '%', cArr4[(3 & (codePoint >>> 4)) | 8], cArr4[codePoint & 15]};
                                i4 = 2;
                                i3 = 1;
                            } else if (codePoint <= 65535) {
                                cArr = new char[]{'%', 'E', cArr4[codePoint >>> 12], '%', cArr4[((codePoint >>> 10) & 3) | 8], cArr4[(codePoint >>> 6) & 15], '%', cArr4[((codePoint >>> 4) & 3) | 8], cArr4[codePoint & 15]};
                                i4 = 2;
                                i3 = 1;
                            } else {
                                if (codePoint > 1114111) {
                                    throw new IllegalArgumentException(k.d(codePoint, "Invalid unicode character value "));
                                }
                                i3 = 1;
                                char[] cArr5 = {'%', 'F', c, '%', cArr4[((codePoint >>> 16) & 3) | 8], cArr4[(codePoint >>> 12) & 15], '%', cArr4[((codePoint >>> 10) & 3) | 8], cArr4[(codePoint >>> 6) & 15], '%', cArr4[((codePoint >>> 4) & 3) | 8], cArr4[codePoint & 15]};
                                char c3 = cArr4[(codePoint >>> 18) & 7];
                                i4 = 2;
                                cArr = cArr5;
                            }
                        }
                        if (cArr != null) {
                            i5 = i7 - i8;
                            i6 = length4 + i5;
                            length = cArr.length + i6;
                            if (cArr3.length < length) {
                                cArr2 = new char[(length3 - i7) + length + 32];
                                if (length4 > 0) {
                                    System.arraycopy(cArr3, 0, cArr2, 0, length4);
                                }
                                cArr3 = cArr2;
                            }
                            if (i5 > 0) {
                                str.getChars(i8, i7, cArr3, length4);
                                length4 = i6;
                            }
                            if (cArr.length > 0) {
                                System.arraycopy(cArr, 0, cArr3, length4, cArr.length);
                                length4 += cArr.length;
                            }
                        }
                        if (!Character.isSupplementaryCodePoint(codePoint)) {
                            i4 = i3;
                        }
                        i8 = i7 + i4;
                        i7 = i8;
                        while (i7 < length3) {
                            cCharAt = str.charAt(i7);
                            if (cCharAt >= zArr.length || !zArr[cCharAt]) {
                                break;
                            }
                            i7++;
                        }
                    } else {
                        cArr = null;
                    }
                    i3 = 1;
                    i4 = 2;
                    if (cArr != null) {
                        i5 = i7 - i8;
                        i6 = length4 + i5;
                        length = cArr.length + i6;
                        if (cArr3.length < length) {
                            cArr2 = new char[(length3 - i7) + length + 32];
                            if (length4 > 0) {
                                System.arraycopy(cArr3, 0, cArr2, 0, length4);
                            }
                            cArr3 = cArr2;
                        }
                        if (i5 > 0) {
                            str.getChars(i8, i7, cArr3, length4);
                            length4 = i6;
                        }
                        if (cArr.length > 0) {
                            System.arraycopy(cArr, 0, cArr3, length4, cArr.length);
                            length4 += cArr.length;
                        }
                    }
                    if (!Character.isSupplementaryCodePoint(codePoint)) {
                        i4 = i3;
                    }
                    i8 = i7 + i4;
                    i7 = i8;
                    while (i7 < length3) {
                        cCharAt = str.charAt(i7);
                        if (cCharAt >= zArr.length) {
                            break;
                        }
                        break;
                        break;
                    }
                }
                int i10 = length3 - i8;
                if (i10 > 0) {
                    int i11 = i10 + length4;
                    if (cArr3.length < i11) {
                        char[] cArr6 = new char[i11];
                        if (length4 > 0) {
                            System.arraycopy(cArr3, 0, cArr6, 0, length4);
                        }
                        cArr3 = cArr6;
                    }
                    str.getChars(i8, length3, cArr3, length4);
                    length4 = i11;
                }
                return new String(cArr3, 0, length4);
            }
            i7++;
        }
        return str;
    }
}
