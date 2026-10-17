package com.spire.presentation.packages;

public enum sproek {
   spr_u2019_(0),
   spr_u2018_(1),
   spr_u2031_(2),
   spr_u201D_(3),
   spr_u201C_(4),
   spr_u00B6_(5),
   spr_u2020_(6);

   private final int spr_u2026_;

   static {
      sproek[] asproek = new sproek[7];
      boolean flag = true;
      asproek[0] = spr_u2019_;
      asproek[1] = spr_u2018_;
      asproek[2] = spr_u2031_;
      asproek[3] = spr_u201D_;
      asproek[4] = spr_u201C_;
      asproek[5] = spr_u00B6_;
      asproek[6] = spr_u2020_;
   }

   private sproek(int arg2) {
      this.spr_u2026_ = arg2;
   }

   public static int spr_u2527__u2440_(com.spire.presentation.packages.sproek arg0) {
      int recoveredValue0 = ((com.spire.presentation.packages.sproek)(arg0)).spr_u2026_;
      return (int)(recoveredValue0);
   }
}
