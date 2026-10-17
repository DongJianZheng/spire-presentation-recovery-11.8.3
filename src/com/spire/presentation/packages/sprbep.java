package com.spire.presentation.packages;

@sprtea
public class sprbep {
   @sprtea
   public static spruep spr_u215A__u2528_/* $VF was: spr⅚┨ */(spruep spruep, spruep spruep2, long i) {
      spruep spruepx = spruep;
      long[] along = spruep.spr_u2587__u2528_/* $VF was: spr▇┨ */(spruep);
      long[] along1 = spruep.spr_u2587__u2528_/* $VF was: spr▇┨ */(spruep2);

      long j;
      for (long j2 = j = 0L; (j2 & 4294967295L) < (spruep.spr_u00AE__u2521_/* $VF was: spr®┡ */(spruep2) & 4294967295L); j2 = ++j) {
         long k = (along[0] & 4294967295L) * (i & 4294967295L);
         long l = 0L;
         long i1 = 0L;
         long j1 = 0L;
         long k1 = (k & 4294967295L) * (along1[(int)(l++)] & 4294967295L) + (along[(int)(i1++)] & 4294967295L) >>> 32;

         long l1;
         for (long i2 = l1 = 1L; (i2 & 4294967295L) < (spruep.spr_u00AE__u2521_/* $VF was: spr®┡ */(spruep2) & 4294967295L); i2 = ++l1) {
            k1 += (k & 4294967295L) * (along1[(int)(l++)] & 4294967295L) + (along[(int)(i1++)] & 4294967295L);
            along[(int)(j1++)] = k1;
            k1 >>>= 32;
         }

         j2 = l1;

         while (true) {
            if ((j2 & 4294967295L) >= (spruep.spr_u00AE__u2521_/* $VF was: spr®┡ */(spruepx) & 4294967295L)) {
               j2 = l1;
               break;
            }

            k1 += along[(int)(i1++)] & 4294967295L;
            along[(int)(j1++)] = k1;
            if ((k1 = k1 >>> 32) == 0L) {
               j2 = ++l1;
               break;
            }

            j2 = ++l1;
         }

         while ((j2 & 4294967295L) < (spruep.spr_u00AE__u2521_/* $VF was: spr®┡ */(spruepx) & 4294967295L)) {
            along[(int)(j1++)] = along[(int)(i1++)];
            j2 = ++l1;
         }

         along[(int)(j1++)] = k1;
      }

      spruep spruepxx = spruepx;

      while (
         (spruep.spr_u00AE__u2521_/* $VF was: spr®┡ */(spruepxx) & 4294967295L) > 1L
            && (along[(int)(spruep.spr_u00AE__u2521_/* $VF was: spr®┡ */(spruepx) & 4294967295L) - 1] & 4294967295L) == 0L
      ) {
         spruepxx = spruepx;
         spruep.spr_u2523__u2528_/* $VF was: spr┣┨ */(spruepx);
      }

      if (spruep.spr_u322E__u20DE__u2520_/* $VF was: spr㈮⃞┠ */(spruepx, spruep2)) {
         sprfkp.spr_u2243__u2528_/* $VF was: spr≃┨ */(spruepx, spruep2);
      }

      return spruepx;
   }

   @sprtea
   public static long spr_u322C__u20DD__u2520_/* $VF was: spr㈬⃝┠ */(long i) {
      long j = i;

      long k;
      for (long l = i; (k = (l & 4294967295L) * (j & 4294967295L)) != 1L; l = i) {
         j = (j & 4294967295L) * (2L - (k & 4294967295L));
      }

      return -(j & 4294967295L);
   }

   @sprtea
   public static spruep spr_u2502__u2528_(spruep left, spruep right) {
      spruep.spr_u253F__u2528_(left);
      spruep.spr_u253F__u2528_(right);
      long value = spruep.spr_u2587__u2528_(left)[0];
      long size = spruep.spr_u00AE__u2521_(right);
      spruep shifted = spruep.spr_u244A__u2528_(value << (int)(size & 4294967295L) * 32);
      long numerator = spruep.spr_u2587__u2528_(shifted)[0];
      long divisor = spruep.spr_u2587__u2528_(right)[0];
      return spruep.spr_u244A__u2528_(numerator % divisor);
   }
}
