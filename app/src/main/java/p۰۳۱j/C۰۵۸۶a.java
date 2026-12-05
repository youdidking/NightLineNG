package p۰۳۱j;

import java.util.Iterator;
import java.util.NoSuchElementException;
import p۰۴۹n2.a;

/* JADX INFO: renamed from: j.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۵۸۶a implements Iterator, a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۸۵۶۴h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f۸۵۶۵i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f۸۵۶۶j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f۸۵۶۷k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f۸۵۶۸l;

    public C۰۵۸۶a(int i3) {
        this.f۸۵۶۴h = i3;
    }

    public final Object a(int i3) {
        switch (this.f۸۵۶۷k) {
            case 0:
                return ((C۰۵۹۰e) this.f۸۵۶۸l).e(i3);
            case 1:
                return ((C۰۵۹۰e) this.f۸۵۶۸l).h(i3);
            default:
                return ((C۰۵۹۱f) this.f۸۵۶۸l).f۸۵۷۹i[i3];
        }
    }

    public final void b(int i3) {
        switch (this.f۸۵۶۷k) {
            case 0:
                ((C۰۵۹۰e) this.f۸۵۶۸l).f(i3);
                break;
            case 1:
                ((C۰۵۹۰e) this.f۸۵۶۸l).f(i3);
                break;
            default:
                ((C۰۵۹۱f) this.f۸۵۶۸l).b(i3);
                break;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f۸۵۶۵i < this.f۸۵۶۴h;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        Object objA = a(this.f۸۵۶۵i);
        this.f۸۵۶۵i++;
        this.f۸۵۶۶j = true;
        return objA;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f۸۵۶۶j) {
            throw new IllegalStateException("Call next() before removing an element.".toString());
        }
        int i3 = this.f۸۵۶۵i - 1;
        this.f۸۵۶۵i = i3;
        b(i3);
        this.f۸۵۶۴h--;
        this.f۸۵۶۶j = false;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C۰۵۸۶a(C۰۵۹۰e r3, int i3) {
        this(r3.f۸۵۵۷j);
        this.f۸۵۶۷k = i3;
        this.f۸۵۶۸l = r3;
        switch (i3) {
            case 1:
                this(r3.f۸۵۵۷j);
                break;
            default:
                break;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C۰۵۸۶a(C۰۵۹۱f r3) {
        this(r3.f۸۵۸۰j);
        this.f۸۵۶۷k = 2;
        this.f۸۵۶۸l = r3;
    }
}
