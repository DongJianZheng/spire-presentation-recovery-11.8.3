package com.spire.presentation.packages;

@sprtea
public abstract class sprexp extends sprqup {
   @sprtea
   @Override
   public boolean spr_u2447__u2523_/* $VF was: spr⑇┣ */(sprxxp sprxxp, spronp spronp) {
      sprxxp.spr_u203C_ = sprxxp.spr_u2020_;
      sprxxp.spr_u2031_ = false;
      int i = 0;
      int j = 0;
      int k = 0;
      if ((i = sprxxp.spr_u201D_ = sprxxp.spr_u222F__u252A_/* $VF was: spr∯┪ */(spronp)) < 0) {
         sprxxp.spr_u2026_ = true;
         return !sprxxp.spr_u2026_;
      }

      if (i <= 141) {
         return !sprxxp.spr_u2026_;
      }

      j = sprxxp.spr_u222F__u252A_/* $VF was: spr∯┪ */(spronp);
      sprxxp.spr_u201D_ = sprxxp.spr_u201D_ << 8 | j;
      if (i >= 161 && i <= 254) {
         if (j < 161) {
            sprxxp.spr_u2031_ = true;
         }

         return !sprxxp.spr_u2026_;
      } else if (i == 142) {
         if (j < 161) {
            sprxxp.spr_u2031_ = true;
         }

         return !sprxxp.spr_u2026_;
      } else {
         if (i == 143) {
            k = sprxxp.spr_u222F__u252A_/* $VF was: spr∯┪ */(spronp);
            sprxxp.spr_u201D_ = sprxxp.spr_u201D_ << 8 | k;
            if (k < 161) {
               sprxxp.spr_u2031_ = true;
            }
         }

         return !sprxxp.spr_u2026_;
      }
   }
}
