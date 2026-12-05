package C0;

import java.text.CharacterIterator;

/* JADX INFO: loaded from: classes.dex */
public final class p implements CharacterIterator {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final CharSequence f۶۹۶h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f۶۹۸j;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f۶۹۷i = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f۶۹۹k = 0;

    public p(CharSequence charSequence, int i3) {
        this.f۶۹۶h = charSequence;
        this.f۶۹۸j = i3;
    }

    @Override // java.text.CharacterIterator
    public final Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException unused) {
            throw new InternalError();
        }
    }

    @Override // java.text.CharacterIterator
    public final char current() {
        int i3 = this.f۶۹۹k;
        if (i3 == this.f۶۹۸j) {
            return (char) 65535;
        }
        return this.f۶۹۶h.charAt(i3);
    }

    @Override // java.text.CharacterIterator
    public final char first() {
        this.f۶۹۹k = this.f۶۹۷i;
        return current();
    }

    @Override // java.text.CharacterIterator
    public final int getBeginIndex() {
        return this.f۶۹۷i;
    }

    @Override // java.text.CharacterIterator
    public final int getEndIndex() {
        return this.f۶۹۸j;
    }

    @Override // java.text.CharacterIterator
    public final int getIndex() {
        return this.f۶۹۹k;
    }

    @Override // java.text.CharacterIterator
    public final char last() {
        int i3 = this.f۶۹۷i;
        int i4 = this.f۶۹۸j;
        if (i3 == i4) {
            this.f۶۹۹k = i4;
            return (char) 65535;
        }
        int i5 = i4 - 1;
        this.f۶۹۹k = i5;
        return this.f۶۹۶h.charAt(i5);
    }

    @Override // java.text.CharacterIterator
    public final char next() {
        int i3 = this.f۶۹۹k + 1;
        this.f۶۹۹k = i3;
        int i4 = this.f۶۹۸j;
        if (i3 < i4) {
            return this.f۶۹۶h.charAt(i3);
        }
        this.f۶۹۹k = i4;
        return (char) 65535;
    }

    @Override // java.text.CharacterIterator
    public final char previous() {
        int i3 = this.f۶۹۹k;
        if (i3 <= this.f۶۹۷i) {
            return (char) 65535;
        }
        int i4 = i3 - 1;
        this.f۶۹۹k = i4;
        return this.f۶۹۶h.charAt(i4);
    }

    @Override // java.text.CharacterIterator
    public final char setIndex(int i3) {
        if (i3 > this.f۶۹۸j || this.f۶۹۷i > i3) {
            throw new IllegalArgumentException("invalid position");
        }
        this.f۶۹۹k = i3;
        return current();
    }
}
