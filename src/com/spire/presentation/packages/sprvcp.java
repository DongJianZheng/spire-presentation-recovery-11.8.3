package com.spire.presentation.packages;

@sprtea
public class sprvcp {
   @sprtea
   public static final int spr_u2020_ = 4;
   @sprtea
   public static final int spr_u2026_ = 512;
   @sprtea
   public static final int spr_u203C_ = 128;
   @sprtea
   public static final int spr_u201D_ = 64;
   @sprtea
   public static final int spr_u2031_ = 127;

   @sprtea
   public static long spr_u232B__u2527_/* $VF was: spr⌫┧ */(long i, int j) {
      return j == 512 ? ((i & 4294967295L) + 1L) * 512L : (i & 4294967295L) * 64L;
   }

   @sprtea
   public static long spr_u222B__u251F_/* $VF was: spr∫┟ */(long i, boolean j) {
      if (j) {
         return ((i & 4294967295L) + 1L) * 512L;
      } else {
         return (i & 4294967295L) * 64L > 4294967295L ? (int)((i & 4294967295L) * 64L) : (i & 4294967295L) * 64L;
      }
   }

   @sprtea
   public static long spr_u2500__u251F_/* $VF was: spr─┟ */(long i, boolean j) {
      return j ? i / 512L - 1L : i / 64L;
   }

   @sprtea
   public static void spr_u2586__u251F_/* $VF was: spr▆┟ */(sprfgja sprfgja) {
      sprfgja sprfgjax = sprfgja;

      while (sprfgjax.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25A6_/* $VF was: spr▦ */() % 512L != 0L) {
         sprfgjax = sprfgja;
         sprfgja.spr_u2121__u251A_/* $VF was: spr℡┚ */(4294967295L);
      }
   }
}
