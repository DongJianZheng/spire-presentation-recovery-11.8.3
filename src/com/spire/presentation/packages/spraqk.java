package com.spire.presentation.packages;

public class spraqk implements spraq {
   private final int spr_u201D_;
   private final sprgbl spr_u2031_;

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u2031_.spr_u2504_/* $VF was: spr┄ */();
   }

   @Override
   public void spr_u2547__u2013_/* $VF was: spr╇– */(sprbj sprbj) throws IllegalArgumentException {
      if (sprbj instanceof sprkpk) {
         byte[] abyte = ((sprkpk)sprbj).spr_u252A_/* $VF was: spr┪ */();
         sprtpk sprtpk = (sprtpk)((sprkpk)sprbj).spr_u25D1_/* $VF was: spr◑ */();
         boolean flag = true;
         this.spr_u2031_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(true, new sprtxk(sprtpk, this.spr_u201D_, abyte));
      } else {
         throw new IllegalArgumentException(sprexo.spr_u2156__u201C_/* $VF was: spr⅖“ */("m\"k$eET\u0000W\u0010O\u0017C\u0016\u00065G\u0017G\bC\u0011C\u0017U2O\u0011N,p"));
      }
   }

   @Override
   public int spr_u257E_/* $VF was: spr╾ */(byte[] abyte, int i) throws sprddl, IllegalStateException {
      try {
         return this.spr_u2031_.spr_u257E_/* $VF was: spr╾ */(abyte, i);
      } catch (sprull sprull) {
         throw new IllegalStateException(sprull.toString());
      }
   }

   @Override
   public void spr_u2449_/* $VF was: spr⑉ */(byte[] abyte, int i, int j) throws sprddl, IllegalStateException {
      this.spr_u2031_.spr_u233B__uFEFF__u2014_/* $VF was: spr⌻﻿— */(abyte, i, j);
   }

   public spraqk(sprgbl sprgbl) {
      this.spr_u2031_ = sprgbl;
      this.spr_u201D_ = sprgbl.spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */().spr_u257C_/* $VF was: spr╼ */() * 8;
   }

   public spraqk(sprgbl sprgbl, int i) {
      this.spr_u2031_ = sprgbl;
      this.spr_u201D_ = i;
   }

   @Override
   public void spr_u244A_/* $VF was: spr⑊ */(byte i) throws IllegalStateException {
      this.spr_u2031_.spr_u2555_/* $VF was: spr╕ */((byte)i);
   }

   @Override
   public int spr_u2542__uFEFF__u2014_/* $VF was: spr╂﻿— */() {
      return this.spr_u201D_ / 8;
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return new StringBuilder()
         .insert(0, this.spr_u2031_.spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */().spr_u2589_/* $VF was: spr▉ */())
         .append(sprzbs.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\\u000f6\t0\u0007"))
         .toString();
   }
}
