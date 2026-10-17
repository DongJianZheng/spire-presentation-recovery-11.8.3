package com.spire.presentation.packages;


import com.spire.presentation.packages.sprcgg;
import com.spire.presentation.packages.sproe;
import com.spire.presentation.packages.sprog;
public class sprong implements sprog {
   private final char[] spr_u2031_;

   public sprong(char[] achar) {
      this.spr_u2031_ = achar;
   }

   @Override
   public sproe spr_u251A_/* $VF was: spr┚ */(String s) {
      return new sprcgg(this, s);
   }

   public static /* synthetic */ char[] spr_uFE3C__u232B_(sprong arg0) {
        return arg0.spr_u2031_;
    }
}
