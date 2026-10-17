package com.spire.presentation.packages;

public class sprvhk {
   private final int spr_u2026_;
   private final int spr_u203C_;
   private int spr_u201D_ = 16;
   private final int spr_u2031_;

   public sprvhk(int i, int j, int k) {
      if (i > 1 && spr_u2440__u2446_/* $VF was: spr⑀⑆ */(i)) {
         this.spr_u2026_ = i;
         this.spr_u203C_ = j;
         this.spr_u2031_ = k;
      } else {
         throw new IllegalArgumentException(
            sprdal.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u001c\u0016,\r\u007f\t>\u000b>\u0014:\r:\u000b\u007f7\u007f\u0014*\n+Y=\u001c\u007fG\u007fH\u007f\u00181\u001d\u007f\u0018\u007f\t0\u000e:\u000b\u007f\u00169Ym"
            )
         );
      }
   }

   public sprvhk spr_u222E__u2446_/* $VF was: spr∮⑆ */(int i) {
      this.spr_u201D_ = i;
      return this;
   }

   public sprmfk spr_u2535__u2013_/* $VF was: spr┵– */() {
      return new sprmfk(this, null);
   }

   public static int spr_u2578__u2444_(com.spire.presentation.packages.sprvhk arg0) {
      int recoveredValue0 = arg0.spr_u201D_;
      return recoveredValue0;
   }

   public static int spr_u3028__u2444_(com.spire.presentation.packages.sprvhk arg0) {
      int recoveredValue0 = arg0.spr_u2026_;
      return recoveredValue0;
   }

   public static int spr_u3027__u2444_(com.spire.presentation.packages.sprvhk arg0) {
      int recoveredValue0 = arg0.spr_u203C_;
      return recoveredValue0;
   }

   public static int spr_u2518__u2446_(com.spire.presentation.packages.sprvhk arg0) {
      int recoveredValue0 = arg0.spr_u2031_;
      return recoveredValue0;
   }

   private static boolean spr_u2440__u2446_(int arg0) {
      int recoveredValue0 = (arg0 - 1);
      int recoveredValue1 = (arg0 & recoveredValue0);
      if (recoveredValue1 != 0) {
         return ((0 & 1) != 0);
      } else {
         return ((1 & 1) != 0);
      }
   }
}
