/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprcul
 *  com.spire.presentation.packages.sprtsn
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprcul;
import com.spire.presentation.packages.sprtsn;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprlpaa
extends recovery.build.EnumBase<sprlpaa> {
    public static final /* enum */ sprlpaa spr_u2019_;
    public static final /* enum */ sprlpaa spr_u00B6_;
    private static final /* synthetic */ sprlpaa[] spr_u201C_;
    public static final /* enum */ sprlpaa spr_u2018_;
    public static final /* enum */ sprlpaa spr_u2020_;
    private String spr_u2026_;
    public static final /* enum */ sprlpaa spr_u203C_;
    public static final /* enum */ sprlpaa spr_u201D_;
    private int spr_u2031_;

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2026_;
    }

    private sprlpaa(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2026_ = displayName;
        this.spr_u2031_ = value;
    }

    static {
        spr_u203C_ = new sprlpaa(sprcul.spr_u2156__u201C_("6U(U,L-"), 0, sprtsn.spr_u2156__u201C_("OYqYu@t"), 0);
        spr_u201D_ = new sprlpaa(sprcul.spr_u2156__u201C_("!T,W&Z-"), 1, sprtsn.spr_u2156__u201C_("XXu[\u007fVt"), 1);
        spr_u00B6_ = new sprlpaa(sprcul.spr_u2156__u201C_("1\\!"), 2, sprtsn.spr_u2156__u201C_("HpX"), 2);
        spr_u2019_ = new sprlpaa(sprcul.spr_u2156__u201C_("H+Z3^<K\"O+"), 3, sprtsn.spr_u2156__u201C_("drVjREg{Cr"), 3);
        spr_u2020_ = new sprlpaa(sprcul.spr_u2156__u201C_("H*V3W&"), 4, "Simple", 4);
        spr_u2018_ = new sprlpaa(sprtsn.spr_u2156__u201C_("[eHvC"), 5, sprcul.spr_u2156__u201C_("\"i\u0011z\u001a"), 5);
        sprlpaa[] sprlpaaArray = new sprlpaa[6];
        sprlpaaArray[0] = spr_u203C_;
        sprlpaaArray[1] = spr_u201D_;
        sprlpaaArray[2] = spr_u00B6_;
        sprlpaaArray[3] = spr_u2019_;
        sprlpaaArray[4] = spr_u2020_;
        sprlpaaArray[5] = spr_u2018_;
        spr_u201C_ = sprlpaaArray;
    }

    public int spr_u2540_() {
        return this.spr_u2031_;
    }

    public static sprlpaa[] values() {
        return (sprlpaa[])spr_u201C_.clone();
    }

    public static sprlpaa valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprlpaa.class, name);
    }
}

