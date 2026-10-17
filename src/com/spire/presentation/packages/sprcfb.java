package com.spire.presentation.packages;

public class sprcfb implements sprwa {
   public final char[] spr_u201D_;
   public final sprbfb spr_u2031_;

   public sprcfb(sprbfb sprbfb, char[] achar) {
      this.spr_u2031_ = sprbfb;
      this.spr_u201D_ = achar;
   }

   @Override
   public sprsa spr_u251A_/* $VF was: spr┚ */(String s) {
      return new sprxhb(this, s);
   }
}
