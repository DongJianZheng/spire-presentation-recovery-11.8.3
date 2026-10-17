/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprlxg
 *  com.spire.presentation.packages.spruoo
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprlxg;
import com.spire.presentation.packages.spruoo;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Exception performing whole class analysis ignored.
 */
public final class sprqwaa
extends recovery.build.EnumBase<sprqwaa> {
    private String spr_u2018_;
    public static final /* enum */ sprqwaa spr_u2020_ = new sprqwaa(sprlxg.spr_u2156__u201C_("\u0004\u007f\u0006{\u0015v\u0014"), 0, "Default", 0);
    public static final /* enum */ sprqwaa spr_u2026_;
    private int spr_u203C_;
    private static final /* synthetic */ sprqwaa[] spr_u201D_;
    public static final /* enum */ sprqwaa spr_u2031_;

    private sprqwaa(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2018_ = displayName;
        this.spr_u203C_ = value;
    }

    static {
        spr_u2031_ = new sprqwaa(spruoo.spr_u2156__u201C_("uGpCyGuYrC~R"), 1, sprlxg.spr_u2156__u201C_("i!L%e\u0001I\u001fn%B4"), 1);
        spr_u2026_ = new sprqwaa(spruoo.spr_u2156__u201C_("PcErItO|C"), 2, sprlxg.spr_u2156__u201C_("\u0016_#N/H)@%"), 2);
        sprqwaa[] sprqwaaArray = new sprqwaa[3];
        sprqwaaArray[0] = spr_u2020_;
        sprqwaaArray[1] = spr_u2031_;
        sprqwaaArray[2] = spr_u2026_;
        spr_u201D_ = sprqwaaArray;
    }

    public static sprqwaa[] values() {
        return (sprqwaa[])spr_u201D_.clone();
    }

    public static sprqwaa valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprqwaa.class, name);
    }
}
