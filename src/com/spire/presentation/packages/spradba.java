/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprcxe
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprjgz
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprcxe;
import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprjgz;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class spradba
extends recovery.build.EnumBase<spradba> {
    private int spr_u2018_;
    public static final /* enum */ spradba spr_u2020_ = new spradba(sprcxe.spr_u2156__u201C_("}2}8"), 0, sprjgz.spr_u2156__u201C_("\u001d\u000b=\u0001"), 0);
    private String spr_u2026_;
    public static final /* enum */ spradba spr_u203C_ = new spradba(sprcxe.spr_u2156__u201C_("`>{8~8"), 1, sprjgz.spr_u2156__u201C_("\u0000\u0007;\u0001>\u0001"), 1);
    private static final /* synthetic */ spradba[] spr_u201D_;
    public static final /* enum */ spradba spr_u2031_ = new spradba(sprcxe.spr_u2156__u201C_(")v%g\"r3w\"q<p6t/|(}9"), 2, sprjgz.spr_u2156__u201C_("06\u001c';\u0012\n7;\u0011\u00050\u000f4\u0016<\u0011=\u0000"), 2);

    public static spradba[] values() {
        return (spradba[])spr_u201D_.clone();
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2026_;
    }

    public int spr_u2540_() {
        return this.spr_u2018_;
    }

    private spradba(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2026_ = displayName;
        this.spr_u2018_ = value;
    }

    public static spradba spr_u257E__u322E__u20DE_(long value) {
        int a;
        spradba[] a2 = spradba.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].spr_u2540_()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprjgz.spr_u2156__u201C_("\u001d\u000bs\f2\u00126D'\f:\u0017s\u0017'\u0016:\n4%?\r4\n>\u0001=\u0010"));
    }

    static {
        spradba[] spradbaArray = new spradba[3];
        spradbaArray[0] = spr_u2020_;
        spradbaArray[1] = spr_u203C_;
        spradbaArray[2] = spr_u2031_;
        spr_u201D_ = spradbaArray;
    }

    public static spradba valueOf(String name) {
        return recovery.build.EnumBase.valueOf(spradba.class, name);
    }
}

