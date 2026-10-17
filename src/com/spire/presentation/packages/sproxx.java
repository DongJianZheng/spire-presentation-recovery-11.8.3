package com.spire.presentation.packages;

public class sproxx extends sprppx {
   private byte spr_u201D_;
   public static final int spr_u2031_ = 1060;

   public void spr_u2328__u2588_/* $VF was: spr⌨█ */(boolean i) {
      if (i) {
         this.spr_u201D_ = (byte)(this.spr_u201D_ | 4);
      } else {
         this.spr_u201D_ = (byte)(this.spr_u201D_ & 0xFF & -5);
      }
   }

   public boolean spr_u2157__u2587_/* $VF was: spr⅗▇ */() {
      return (this.spr_u201D_ & 255 & 4) == 4;
   }

   public void spr_u2509__u2587_/* $VF was: spr┉▇ */(boolean i) {
      if (i) {
         this.spr_u201D_ = (byte)(this.spr_u201D_ | 8);
      } else {
         this.spr_u201D_ = (byte)(this.spr_u201D_ & 0xFF & -9);
      }
   }

   public boolean spr_u2243__u2587_/* $VF was: spr≃▇ */() {
      return (this.spr_u201D_ & 255 & 1) == 1;
   }

   public void spr_u2556__u2587_/* $VF was: spr╖▇ */(boolean i) {
      if (i) {
         this.spr_u201D_ = (byte)(this.spr_u201D_ | 1);
      } else {
         this.spr_u201D_ = (byte)(this.spr_u201D_ & 0xFF & -2);
      }
   }

   @Override
   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      return 1;
   }

   @Override
   public void spr_u232C__u2585_/* $VF was: spr⌬▅ */(sprfgja sprfgja) throws Exception {
      sprfgja.spr_u00AE__u2503_/* $VF was: spr®┃ */(this.spr_u201D_);
   }

   public boolean spr_u2018__u2587_/* $VF was: spr‘▇ */() {
      return (this.spr_u201D_ & 255 & 2) == 2;
   }

   public void spr_u2508__u2588_/* $VF was: spr┈█ */(boolean i) {
      if (i) {
         this.spr_u201D_ = (byte)(this.spr_u201D_ | 2);
      } else {
         this.spr_u201D_ = (byte)(this.spr_u201D_ & 0xFF & -3);
      }
   }

   @Override
   public void spr_u2590__u2584_/* $VF was: spr▐▄ */(sprujo sprujo) throws Exception {
      this.spr_u201D_ = sprujo.spr_u2501__u00A9_/* $VF was: spr━© */();
   }

   public boolean spr_u21AE__u2587_/* $VF was: spr↮▇ */() {
      return (this.spr_u201D_ & 255 & 8) == 8;
   }

   public sproxx() {
      this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2585__u06E9_/* $VF was: spr▅۩ */(1060);
   }
}
