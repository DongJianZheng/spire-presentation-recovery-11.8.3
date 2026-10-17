package com.spire.presentation.packages;

public enum sprmrp {
   spr_u203C_(0, -1, 0),
   spr_u2026_(1, 1, 1),
   spr_u2122_(1, 2, -1),
   spr_u2046_(1, 4, -1),
   spr_u2019_(1, 8, -1),
   spr_u201D_(1, 9, -1),
   spr_u2023_(2, 6, 2),
   spr_u2021_(3, 7, -1),
   spr_u201C_(5, -1, -1),
   spr_u2018_(6, 11, -1),
   spr_u2020_(7, 3, -1),
   spr_uFEFF__u2014_(8, 5, -1),
   spr_u00B6_(9, -1, -1),
   spr_u00A7_(10, -1, -1),
   spr_u2013_(11, -1, -1),
   spr_uFE3B_(12, -1, -1),
   spr_u00AE_(13, -1, -1),
   spr_u203B_(-1, 10, -1);

   public final int spr_u00AC_;
   public final int spr_u2022_;
   public final int spr_u2031_;

   public static sprmrp spr_u222B__u2535_/* $VF was: spr∫┵ */(int i) {
      sprmrp[] asprmrp;
      int j = (asprmrp = values()).length;

      int k;
      for (int l = k = 0; l < j; l = ++k) {
         sprmrp sprmrp;
         if ((sprmrp = asprmrp[k]).spr_u2031_ == i) {
            return sprmrp;
         }
      }

      return null;
   }

   static {
      sprmrp[] asprmrp = new sprmrp[18];
      boolean flag = true;
      asprmrp[0] = spr_u203C_;
      asprmrp[1] = spr_u2026_;
      asprmrp[2] = spr_u2122_;
      asprmrp[3] = spr_u2046_;
      asprmrp[4] = spr_u2019_;
      asprmrp[5] = spr_u201D_;
      asprmrp[6] = spr_u2023_;
      asprmrp[7] = spr_u2021_;
      asprmrp[8] = spr_u201C_;
      asprmrp[9] = spr_u2018_;
      asprmrp[10] = spr_u2020_;
      asprmrp[11] = spr_uFEFF__u2014_;
      asprmrp[12] = spr_u00B6_;
      asprmrp[13] = spr_u00A7_;
      asprmrp[14] = spr_u2013_;
      asprmrp[15] = spr_uFE3B_;
      asprmrp[16] = spr_u00AE_;
      asprmrp[17] = spr_u203B_;
   }

   public static sprmrp spr_u2022__u2535_/* $VF was: spr•┵ */(int i) {
      sprmrp[] asprmrp;
      int j = (asprmrp = values()).length;

      int k;
      for (int l = k = 0; l < j; l = ++k) {
         sprmrp sprmrp;
         if ((sprmrp = asprmrp[k]).spr_u2022_ == i) {
            return sprmrp;
         }
      }

      return null;
   }

   public static sprmrp spr_u21C7__u2535_/* $VF was: spr⇇┵ */(int i) {
      sprmrp[] asprmrp;
      int j = (asprmrp = values()).length;

      int k;
      for (int l = k = 0; l < j; l = ++k) {
         sprmrp sprmrp;
         if ((sprmrp = asprmrp[k]).spr_u00AC_ == i) {
            return sprmrp;
         }
      }

      return null;
   }

   private sprmrp(int arg2, int arg3, int arg4) {
      this.spr_u2022_ = arg2;
      this.spr_u2031_ = arg3;
      this.spr_u00AC_ = arg4;
   }
}
