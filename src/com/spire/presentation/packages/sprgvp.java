package com.spire.presentation.packages;

public final class sprgvp {
   public static final long spr_u203C_ = 65536L;
   public static sprdwp spr_u201D_;
   public static long spr_u2031_;

   public static sprdwp spr_u252F__u2536_/* $VF was: spr┯┶ */() {
      synchronized (sprgvp.class) {
         if (spr_u201D_ != null) {
            sprdwp sprdwp = spr_u201D_;
            spr_u201D_ = sprdwp.spr_u2018_;
            sprdwp.spr_u2018_ = null;
            spr_u2031_ -= 2048L;
            return sprdwp;
         }
      }

      return new sprdwp();
   }

   public static void spr_u258A__u252B_/* $VF was: spr▊┫ */(sprdwp sprdwp) {
      if (sprdwp.spr_u2018_ != null || sprdwp.spr_u00B6_ != null) {
         throw new IllegalArgumentException();
      }

      if (!sprdwp.spr_u201D_) {
         synchronized (sprgvp.class) {
            if (spr_u2031_ + 2048L <= 65536L) {
               spr_u2031_ += 2048L;
               sprdwp.spr_u2018_ = spr_u201D_;
               sprdwp.spr_u2020_ = sprdwp.spr_u201C_ = 0;
               spr_u201D_ = sprdwp;
            }
         }
      }
   }
}
