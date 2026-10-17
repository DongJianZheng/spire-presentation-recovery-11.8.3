package com.spire.presentation.packages;

public class sprxzx extends sprppx {
   private short spr_u203C_;
   public static final int spr_u201D_ = 4058;
   private int spr_u2031_;

   public void spr_u250F__u2588_/* $VF was: spr┏█ */(boolean i) {
      if (i) {
         this.spr_u2031_ |= 32;
      } else {
         this.spr_u2031_ &= -33;
      }
   }

   public boolean spr_u2525__u2589_/* $VF was: spr┥▉ */() {
      return (this.spr_u2031_ & 4) != 0;
   }

   @Override
   public void spr_u2590__u2584_/* $VF was: spr▐▄ */(sprujo sprujo) throws Exception {
      this.spr_u2578__u2588_/* $VF was: spr╸█ */(sprujo.spr_u2592__u2503_/* $VF was: spr▒┃ */());
      this.spr_u2031_ = sprujo.spr_u201C__u2514_/* $VF was: spr“└ */() & 65535;
   }

   public short spr_u2544__u2589_/* $VF was: spr╄▉ */() {
      return this.spr_u203C_;
   }

   public boolean spr_u251C__u2588_/* $VF was: spr├█ */() {
      return (this.spr_u2031_ & 1) != 0;
   }

   public void spr_u2578__u2588_/* $VF was: spr╸█ */(short i) {
      this.spr_u203C_ = (short)i;
   }

   public void spr_u250B__u2589_/* $VF was: spr┋▉ */(boolean i) {
      if (i) {
         this.spr_u2031_ &= -3;
         this.spr_u2031_ |= 4;
      } else {
         this.spr_u2031_ &= -5;
         this.spr_u2031_ |= 2;
      }
   }

   public void spr_u2103__u2588_/* $VF was: spr℃█ */(boolean i) {
      if (i) {
         this.spr_u2031_ |= 8;
      } else {
         this.spr_u2031_ &= -9;
      }
   }

   public void spr_u2526__u2589_/* $VF was: spr┦▉ */(boolean i) {
      if (i) {
         this.spr_u2031_ |= 1;
      } else {
         this.spr_u2031_ &= -2;
      }
   }

   public boolean spr_u215B__u2588_/* $VF was: spr⅛█ */() {
      return (this.spr_u2031_ & 8) != 0;
   }

   @Override
   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      return 4;
   }

   public boolean spr_u2021__u2589_/* $VF was: spr‡▉ */() {
      return (this.spr_u2031_ & 16) != 0;
   }

   public sprxzx() {
      this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2585__u06E9_/* $VF was: spr▅۩ */(4058);
      this.spr_u2031_ = 2;
   }

   @Override
   public void spr_u232C__u2585_/* $VF was: spr⌬▅ */(sprfgja sprfgja) throws Exception {
      sprfgja.spr_u252E__u252E_/* $VF was: spr┮┮ */(this.spr_u2544__u2589_/* $VF was: spr╄▉ */());
      sprfgja.spr_u252E__u252E_/* $VF was: spr┮┮ */((short)this.spr_u2031_);
   }

   public boolean spr_u2524__u2588_/* $VF was: spr┤█ */() {
      return (this.spr_u2031_ & 32) != 0;
   }

   public void spr_u203B__u2588_/* $VF was: spr※█ */(boolean i) {
      if (i) {
         this.spr_u2031_ |= 16;
      } else {
         this.spr_u2031_ &= -17;
      }
   }
}
