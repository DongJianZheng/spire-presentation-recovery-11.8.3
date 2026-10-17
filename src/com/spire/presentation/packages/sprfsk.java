package com.spire.presentation.packages;

public class sprfsk implements spraq {
   private final sprhw spr_u201D_;
   private final int spr_u2031_;

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u201D_.spr_u2504_/* $VF was: spr┄ */();
   }

   @Override
   public void spr_u2449_/* $VF was: spr⑉ */(byte[] abyte, int i, int j) throws sprddl, IllegalStateException {
      this.spr_u201D_.spr_u233B__uFEFF__u2014_/* $VF was: spr⌻﻿— */(abyte, i, j);
   }

   public sprfsk(sprhw sprhw, int i) {
      this.spr_u201D_ = sprhw;
      this.spr_u2031_ = i;
   }

   @Override
   public int spr_u2542__uFEFF__u2014_/* $VF was: spr╂﻿— */() {
      return this.spr_u2031_ / 8;
   }

   @Override
   public int spr_u257E_/* $VF was: spr╾ */(byte[] abyte, int i) throws sprddl, IllegalStateException {
      try {
         return this.spr_u201D_.spr_u257E_/* $VF was: spr╾ */(abyte, i);
      } catch (sprull sprull) {
         throw new IllegalStateException(sprull.toString());
      }
   }

   @Override
   public void spr_u2547__u2013_/* $VF was: spr╇– */(sprbj sprbj) throws IllegalArgumentException {
      if (sprbj instanceof sprkpk) {
         byte[] abyte = ((sprkpk)sprbj).spr_u252A_/* $VF was: spr┪ */();
         sprtpk sprtpk = (sprtpk)((sprkpk)sprbj).spr_u25D1_/* $VF was: spr◑ */();
         boolean flag = true;
         this.spr_u201D_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(true, new sprtxk(sprtpk, this.spr_u2031_, abyte));
      } else {
         throw new IllegalArgumentException(spralo.spr_u2156__u201C_/* $VF was: spr⅖“ */("t$r*\u0013\u001bV\u0018F\u0000A\f@Ic\bA\b^\fG\fA\u001ad\u0000G\u0001z?"));
      }
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return new StringBuilder()
         .insert(0, this.spr_u201D_.spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */().spr_u2589_/* $VF was: spr▉ */())
         .append(sprpjo.spr_u2156__u201C_/* $VF was: spr⅖“ */("e{\u0005}\u000b"))
         .toString();
   }

   @Override
   public void spr_u244A_/* $VF was: spr⑊ */(byte i) throws IllegalStateException {
      this.spr_u201D_.spr_u2555_/* $VF was: spr╕ */((byte)i);
   }

   public sprfsk(sprhw sprhw) {
      this.spr_u201D_ = sprhw;
      this.spr_u2031_ = 128;
   }
}
