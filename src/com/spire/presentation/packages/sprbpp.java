package com.spire.presentation.packages;

public enum sprbpp {
   spr_u2031_,
   spr_u2026_,
   spr_u2020_,
   spr_u201D_;

   public boolean spr_u2519__u2535_/* $VF was: spr┙┵ */() {
      return this == spr_u2026_;
   }

   public boolean spr_u2447__u2534_/* $VF was: spr⑇┴ */() {
      return this == spr_u2031_;
   }

   public boolean spr_u251D__u2534_/* $VF was: spr┝┴ */() {
      return this == spr_u2020_;
   }

   public boolean spr_u2527__u2535_/* $VF was: spr┧┵ */() {
      return this == spr_u2026_ || this == spr_u2020_;
   }

   static {
      sprbpp[] asprbpp = new sprbpp[4];
      boolean flag = true;
      asprbpp[0] = spr_u2031_;
      asprbpp[1] = spr_u2026_;
      asprbpp[2] = spr_u2020_;
      asprbpp[3] = spr_u201D_;
   }
}
