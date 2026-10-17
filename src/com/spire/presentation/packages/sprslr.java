/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprsjfa
 *  com.spire.presentation.packages.sprsjg
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprsjfa;
import com.spire.presentation.packages.sprsjg;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprslr
extends recovery.build.EnumBase<sprslr> {
    public static final /* enum */ sprslr spr_u2018_ = new sprslr(sprsjfa.spr_u2156__u201C_("\u000e\u001d\u0013\u0006\u001e\u0005\u0002\u0007\u0004\u001b\u0003\n\t\u001b\u000e\u001d\u0013\u000b\u0002\u0001"), 0, sprsjg.spr_u2156__u201C_("!k<P\u0011s\rq\u000bM,|\u0006M!k<]\rw"), 0);
    private static final /* synthetic */ sprslr[] spr_u2020_;
    public static final /* enum */ sprslr spr_u2026_;
    private String spr_u203C_;
    private int spr_u201D_;
    public static final /* enum */ sprslr spr_u2031_;

    static {
        spr_u2031_ = new sprslr(sprsjfa.spr_u2156__u201C_("\b\r\u001f\u0005\u000e\b\t\u001b\u0003\n\t\u001b\u000e\u001d\u0013\u000b\u0002\u0001"), 1, sprsjg.spr_u2156__u201C_("'{\u0010s\u0001~\u0006M,|\u0006M!k<]\rw"), 1);
        spr_u2026_ = new sprslr(sprsjfa.spr_u2156__u201C_("\u0003\n\t\u001b\u000e\u001d\u0013\u000b\u0002\u0001"), 2, sprsjg.spr_u2156__u201C_(",|\u0006M!k<]\rw"), 2);
        sprslr[] sprslrArray = new sprslr[3];
        sprslrArray[0] = spr_u2018_;
        sprslrArray[1] = spr_u2031_;
        sprslrArray[2] = spr_u2026_;
        spr_u2020_ = sprslrArray;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u203C_;
    }

    public static sprslr spr_u232E__u2540_(long value) {
        int a;
        sprslr[] a2 = sprslr.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].spr_u2540_()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprsjfa.spr_u2156__u201C_("\u0002+l,-2)d8,%7l75).+ ++=\u0018=<!"));
    }

    public int spr_u2540_() {
        return this.spr_u201D_;
    }

    public static sprslr[] values() {
        return (sprslr[])spr_u2020_.clone();
    }

    public static sprslr valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprslr.class, name);
    }

    private sprslr(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u203C_ = displayName;
        this.spr_u201D_ = value;
    }
}

