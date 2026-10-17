/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprxkr
 *  com.spire.presentation.packages.spryqp
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprxkr;
import com.spire.presentation.packages.spryqp;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprwlq
extends recovery.build.EnumBase<sprwlq> {
    public static final /* enum */ sprwlq spr_u00AE_;
    public static final /* enum */ sprwlq spr_u00A9_;
    private String spr_u2019_;
    public static final /* enum */ sprwlq spr_u00B6_;
    public static final /* enum */ sprwlq spr_u201C_;
    public static final /* enum */ sprwlq spr_u2018_;
    private int spr_u2020_;
    public static final /* enum */ sprwlq spr_u2026_;
    public static final /* enum */ sprwlq spr_u203C_;
    public static final /* enum */ sprwlq spr_u201D_;
    private static final /* synthetic */ sprwlq[] spr_u2031_;

    public int spr_u2540_() {
        return this.spr_u2020_;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2019_;
    }

    static {
        spr_u201D_ = new sprwlq(sprxkr.spr_u2156__u201C_("J\u000eS\u001aE\u0012I\u0006S\u0007C\u000eI\u0015B\u0005B\u000f"), 0, spryqp.spr_u2156__u201C_(">Z'N1F=R'S7Z=A6Q6["), 0);
        spr_u00AE_ = new sprwlq(sprxkr.spr_u2156__u201C_("J\u000eS\u001aE\u0012I\u0006S\u0007C\u000eI\u0015A\u0005B\u0005"), 1, spryqp.spr_u2156__u201C_(">Z'N1F=R'S7Z=A5Q6Q"), 1);
        spr_u201C_ = new sprwlq(sprxkr.spr_u2156__u201C_("J\u000eS\u001aE\u0012I\u0006S\u0007C\u000eI\u0015K\u0018M\u0013"), 2, spryqp.spr_u2156__u201C_(">Z'N1F=R'S7Z=A?L9G"), 2);
        spr_u00B6_ = new sprwlq(sprxkr.spr_u2156__u201C_("J\u000eS\u001aE\u0012I\u0006S\u0007C\u000eI\u0015K\u0018M\u0013Sx"), 3, spryqp.spr_u2156__u201C_(">Z'N1F=R'S7Z=A?L9G',"), 3);
        spr_u2026_ = new sprwlq(sprxkr.spr_u2156__u201C_("J\u000eS\u001aE\u0012I\u0006S\u0007C\u000eI\u0015K\u0018M\u0013S~"), 4, spryqp.spr_u2156__u201C_(">Z'N1F=R'S7Z=A?L9G'*"), 4);
        spr_u203C_ = new sprwlq(sprxkr.spr_u2156__u201C_("\fH\u0015\\\u0003T\u000f@\u0015A\u0005H\u000fS\u0006O\u000e"), 5, spryqp.spr_u2156__u201C_("X<A(W [4A5Q<['R;Z"), 5);
        spr_u2018_ = new sprwlq(sprxkr.spr_u2156__u201C_("\fH\u0015\\\u0003T\u000f@\u0015A\u0005H\u000fS\u0006O\u000eS\u001c"), 6, spryqp.spr_u2156__u201C_("X<A(W [4A5Q<['R;Z'H"), 6);
        spr_u00A9_ = new sprwlq(sprxkr.spr_u2156__u201C_("\fH\u0015\\\u0003T\u000f@\u0015A\u0005H\u000fS\u0007M\u0012"), 7, spryqp.spr_u2156__u201C_("X<A(W [4A5Q<['S9F"), 7);
        sprwlq[] sprwlqArray = new sprwlq[8];
        sprwlqArray[0] = spr_u201D_;
        sprwlqArray[1] = spr_u00AE_;
        sprwlqArray[2] = spr_u201C_;
        sprwlqArray[3] = spr_u00B6_;
        sprwlqArray[4] = spr_u2026_;
        sprwlqArray[5] = spr_u203C_;
        sprwlqArray[6] = spr_u2018_;
        sprwlqArray[7] = spr_u00A9_;
        spr_u2031_ = sprwlqArray;
    }

    public static sprwlq[] values() {
        return (sprwlq[])spr_u2031_.clone();
    }

    public static sprwlq valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprwlq.class, name);
    }

    private sprwlq(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2019_ = displayName;
        this.spr_u2020_ = value;
    }
}

