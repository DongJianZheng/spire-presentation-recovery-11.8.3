package com.spire.presentation.packages;

public class sprstf {
   public final byte[] spr_u2018_;
   public final byte[] spr_u2020_;
   public final int[] spr_u2026_;
   public final byte[] spr_u203C_;
   public final byte[] spr_u201D_;
   public final byte[] spr_u2031_;

   public sprstf(sprqag sprqag) {
      byte[] abyte4 = new byte[sprqag.spr_u2026_];
      boolean flag5 = true;
      this.spr_u2020_ = abyte4;
      byte[] abyte3 = new byte[sprqag.spr_u2026_];
      boolean flag3 = true;
      this.spr_u203C_ = abyte3;
      int[] aint = new int[sprqag.spr_u00AC_];
      boolean flag2 = true;
      this.spr_u2026_ = aint;
      byte[] abyte2 = new byte[sprqag.spr_u00AE_];
      boolean flag1 = true;
      this.spr_u201D_ = abyte2;
      byte[] abyte1 = new byte[sprqag.spr_u232D_];
      boolean flag = true;
      this.spr_u2018_ = abyte1;
      if (sprqag.spr_u00A9_ > 0) {
         byte[] abyte = new byte[sprqag.spr_u00A9_];
         boolean flag4 = true;
         this.spr_u2031_ = abyte;
      } else {
         this.spr_u2031_ = null;
      }
   }
}
