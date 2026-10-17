package com.spire.presentation.packages;

public class sprxid implements spruc {
   private final int spr_u201D_;
   private final sprhld spr_u2031_;

   public sprxid(sprhld sprhld) {
      this.spr_u2031_ = sprhld;
      this.spr_u201D_ = 128;
   }

   @Override
   public void spr_u2449_/* $VF was: spr⑉ */(byte[] abyte, int i, int j) throws sprjkd, IllegalStateException {
      this.spr_u2031_.spr_u233B__uFEFF__u2014_/* $VF was: spr⌻﻿— */(abyte, i, j);
   }

   public sprxid(sprhld sprhld, int i) {
      this.spr_u2031_ = sprhld;
      this.spr_u201D_ = i;
   }

   @Override
   public int spr_u257E_/* $VF was: spr╾ */(byte[] abyte, int i) throws sprjkd, IllegalStateException {
      try {
         return this.spr_u2031_.spr_u257E_/* $VF was: spr╾ */(abyte, i);
      } catch (sprpjd sprpjd) {
         throw new IllegalStateException(sprpjd.toString());
      }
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
         .append(sprxxd.spr_u2156__u201C_/* $VF was: spr⅖“ */("G '&)"))
         .toString();
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u2031_.spr_u2504_/* $VF was: spr┄ */();
   }

   @Override
   public void spr_u25A2__uFEFF__u2014_/* $VF was: spr▢﻿— */(sprt sprt) throws IllegalArgumentException {
      if (sprt instanceof sprnjd) {
         byte[] abyte = ((sprnjd)sprt).spr_u252A_/* $VF was: spr┪ */();
         sprnld sprnld = (sprnld)((sprnjd)sprt).spr_u25D1_/* $VF was: spr◑ */();
         boolean flag = true;
         this.spr_u2031_.spr_u2510_/* $VF was: spr┐ */(true, new sprxfd(sprnld, this.spr_u201D_, abyte));
      } else {
         throw new IllegalArgumentException(
            sprsez.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "++-%L\u0014\t\u0017\u0019\u000f\u001e\u0003\u001fF<\u0007\u001e\u0007\u0001\u0003\u0018\u0003\u001e\u0015;\u000f\u0018\u000e%0"
            )
         );
      }
   }
}
