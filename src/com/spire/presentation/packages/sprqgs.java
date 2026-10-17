package com.spire.presentation.packages;

public final class sprqgs extends sprcls {
   private sprfat spr_u2031_;

   public sprqgs() {
      this(spr_u257C__u2547_/* $VF was: spr╼╇ */());
   }

   public void spr_u3028__u2547_/* $VF was: spr〨╇ */(sprfat sprfat) {
      if (this.spr_u2031_ != sprfat) {
         if (null == sprfat) {
            throw new NullPointerException("value");
         }

         this.spr_u2031_ = sprfat.spr_u233E__u2544_/* $VF was: spr⌾╄ */();
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void spr_u253A__u2547_/* $VF was: spr┺╇ */(sprpis sprpis) {
      float a;
      float f1;
      float f2;
      sprqgs sprqgs;
      switch (sproes.spr_u2031_[sprpis.ordinal()]) {
         case 1:
            return;
         case 2:
            f2 = 0.6F;
            f1 = 0.6F;
            a = 0.6F;
            sprqgs = this;
            break;
         case 3:
            f2 = 0.8F;
            f1 = 0.8F;
            a = 0.8F;
            sprqgs = this;
            break;
         case 4:
            a = 1.88F;
            f1 = 1.38F;
            f2 = 1.14F;
            sprqgs = this;
            break;
         case 5:
            a = 1.44F;
            f1 = 1.2F;
            f2 = 1.06F;
            sprqgs = this;
            break;
         default:
            throw new IllegalStateException(sprwry.spr_u2156__u201C_/* $VF was: spr⅖“ */("h/X9M$^5X%\u001d7\\-H$\u0013"));
      }

      sprqgs.spr_u2031_.spr_u2122__u2547_/* $VF was: spr™╇ */(spr_u2538__u2547_/* $VF was: spr┸╇ */(this.spr_u2031_.spr_u2586__u2547_/* $VF was: spr▆╇ */() * a));
      this.spr_u2031_.spr_u25A2__u2547_/* $VF was: spr▢╇ */(spr_u2538__u2547_/* $VF was: spr┸╇ */(this.spr_u2031_.spr_u2536__u2557_/* $VF was: spr┶╗ */() * f1));
      this.spr_u2031_.spr_u250E__u2547_/* $VF was: spr┎╇ */(spr_u2538__u2547_/* $VF was: spr┸╇ */(this.spr_u2031_.spr_u2519__u2547_/* $VF was: spr┙╇ */() * f2));
   }

   @Override
   public sprcls spr_u233E__u2544_/* $VF was: spr⌾╄ */() {
      return new sprqgs(this.spr_u2031_);
   }

   public sprqgs(sprfat sprfat) {
      this.spr_u3028__u2547_/* $VF was: spr〨╇ */(sprfat);
   }

   public sprfat spr_u257F__u00AC_/* $VF was: spr╿¬ */() {
      return this.spr_u2031_;
   }

   private static float spr_u2538__u2547_(float value) {
      if (value < 0.0F) {
         return 0.0F;
      } else {
         return value > 1.0F ? 1.0F : value;
      }
   }

   private static com.spire.presentation.packages.sprfat spr_u257C__u2547_() {
      com.spire.presentation.packages.sprfat recoveredValue0 = com.spire.presentation.packages.sprfat.spr_u322F__u20E0__u2547_((int)(79), (int)(129), (int)(189));
      return recoveredValue0;
   }
}
