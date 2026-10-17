/*
 * Decompiled with CFR 0.152.
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprdzp;
import com.spire.presentation.packages.sprhhf;
import com.spire.presentation.packages.sprmgq;
import com.spire.presentation.packages.sprnga;
import com.spire.presentation.packages.sprofq;
import com.spire.presentation.packages.sprqaq;
import com.spire.presentation.packages.sprsdq;
import com.spire.presentation.packages.sprtiq;
import com.spire.presentation.packages.sprwkh;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public abstract class sprvzp
extends recovery.build.EnumBase<sprvzp>
implements sprnga {
    public static final /* enum */ sprvzp spr_u201C_;
    public static final /* enum */ sprvzp spr_u2018_;
    private static final /* synthetic */ sprvzp[] spr_u2020_;
    public static final /* enum */ sprvzp spr_u2026_;
    public static final /* enum */ sprvzp spr_u203C_;
    public static final /* enum */ sprvzp spr_u201D_;
    public static final /* enum */ sprvzp spr_u2031_;

    public static sprvzp valueOf(String arg0) {
        return recovery.build.EnumBase.valueOf(sprvzp.class, arg0);
    }

    public static String spr_u2019__u2530_(String arg0) {
        int n;
        String string = arg0;
        String string2 = string;
        int n2 = string.length() - 1;
        for (n = 0; !Character.isLetter(string2.charAt(n)) && n < n2; ++n) {
            string2 = arg0;
        }
        char c = arg0.charAt(n);
        if (Character.isUpperCase(c)) {
            return arg0;
        }
        char c2 = Character.toUpperCase(c);
        if (n == 0) {
            return c2 + arg0.substring(1);
        }
        return new StringBuilder().insert(0, arg0.substring(0, n)).append(c2).append(arg0.substring(n + 1)).toString();
    }

    public static sprvzp[] values() {
        return (sprvzp[])spr_u2020_.clone();
    }

    public static String spr_u25A7__u2531_(String arg0, String arg1) {
        StringBuilder stringBuilder = new StringBuilder();
        int n = 0;
        int n2 = arg0.length();
        int n3 = n;
        while (n3 < n2) {
            char c = arg0.charAt(n);
            if (Character.isUpperCase(c) && stringBuilder.length() != 0) {
                stringBuilder.append(arg1);
            }
            stringBuilder.append(c);
            n3 = ++n;
        }
        return stringBuilder.toString();
    }

    static {
        spr_u2018_ = new sprsdq(sprhhf.spr_u2156__u201C_("\b^\u0004T\u0015S\u0015C"), 0);
        spr_u2026_ = new sprdzp(sprwkh.spr_u2156__u201C_("\r~\bk\nq\u001bo\u0015k\u0014q\u001bo\u000bk"), 1);
        spr_u2031_ = new sprmgq(sprhhf.spr_u2156__u201C_("\u0014J\u0011_\u0013E\u0002[\f_\rE\u0002[\u0012_\u001eM\bN\tE\u0012J\u0000Y\u0004I"), 2);
        spr_u203C_ = new sprqaq(sprwkh.spr_u2156__u201C_("b\u0017y\u001d|\u0007m\u0019}\u001dq\u000fg\ff\u0007{\u0016j\u001d|\u000bm\u0017|\u001d}"), 3);
        spr_u201D_ = new sprofq(sprhhf.spr_u2156__u201C_("\rU\u0016_\u0013E\u0002[\u0012_\u001eM\bN\tE\u0005[\u0012R\u0004I"), 4);
        spr_u201C_ = new sprtiq(sprwkh.spr_u2156__u201C_("\u0014a\u000fk\nq\u001bo\u000bk\u0007y\u0011z\u0010q\u001ca\f}"), 5);
        sprvzp[] sprvzpArray = new sprvzp[6];
        sprvzpArray[0] = spr_u2018_;
        sprvzpArray[1] = spr_u2026_;
        sprvzpArray[2] = spr_u2031_;
        sprvzpArray[3] = spr_u203C_;
        sprvzpArray[4] = spr_u201D_;
        sprvzpArray[5] = spr_u201C_;
        spr_u2020_ = sprvzpArray;
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private sprvzp(String arg0, int arg1) {
        super(arg0, arg1);
    }

    public /* synthetic */ sprvzp(String arg0, int arg1, sprsdq arg2) {
        this(arg0, arg1);
    }
}
