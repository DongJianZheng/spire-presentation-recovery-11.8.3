package com.spire.presentation.packages;

public class sprmpg implements sprgh {
   public final char[] spr_u203C_;
   public final sprklg spr_u201D_;
   public final byte[] spr_u2031_;

   @Override
   public String spr_u250F_/* $VF was: spr┏ */() {
      return sprklg.spr_u2505__u232B_/* $VF was: spr┅⌫ */(this.spr_u201D_);
   }

   @Override
   public byte[] spr_u2520_/* $VF was: spr┠ */(byte[] abyte) throws spragg {
      return sprmgg.spr_u2581__u2326_/* $VF was: spr▁⌦ */(
         true, sprklg.spr_u232D__u232B_/* $VF was: spr⌭⌫ */(this.spr_u201D_), abyte, this.spr_u203C_, sprklg.spr_u2505__u232B_/* $VF was: spr┅⌫ */(this.spr_u201D_), this.spr_u2031_
      );
   }

   public sprmpg(sprklg sprklg, byte[] abyte, char[] achar) {
      this.spr_u201D_ = sprklg;
      this.spr_u2031_ = abyte;
      this.spr_u203C_ = achar;
   }

   @Override
   public byte[] spr_u252A_/* $VF was: spr┪ */() {
      return this.spr_u2031_;
   }
}
