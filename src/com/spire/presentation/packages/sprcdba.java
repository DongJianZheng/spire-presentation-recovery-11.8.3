package com.spire.presentation.packages;


import com.spire.presentation.packages.sprdrja;
import com.spire.presentation.packages.sprfvja;
import com.spire.presentation.packages.spricja;
import com.spire.presentation.packages.sprloba;
import com.spire.presentation.packages.sprsuja;
import com.spire.presentation.packages.sprxaa;
public class sprcdba {
   private sprdrja spr_u2026_ ;
   private static byte[] spr_u203C_;
   private boolean spr_u201D_ ;
   public static sprcdba spr_u2031_ = new sprcdba();

   @Override
   public void finalize() {
      this.spr_u257A__u2502_/* $VF was: spr╺│ */(false);
   }

   public static boolean spr_u322E__u20DE__u322F__u20E0_/* $VF was: spr㈮⃞㈯⃠ */(sprsuja sprsuja, sprsuja[] asprsuja) {
      int i = 0;

      int a;
      for (int k = a = 1; k < asprsuja.length; k = ++a) {
         if (spr_u2539__u322F__u20E0_/* $VF was: spr┹㈯⃠ */(sprsuja, asprsuja[a], asprsuja[a - 1])) {
            i++;
         }
      }

      if (spr_u2539__u322F__u20E0_/* $VF was: spr┹㈯⃠ */(sprsuja, asprsuja[asprsuja.length - 1], asprsuja[0])) {
         i++;
      }

      return i % 2 != 0;
   }

   public void spr_u257A__u2502_/* $VF was: spr╺│ */(boolean i) {
      if (!this.spr_u201D_) {
         if (i) {
            this.spr_u2026_.dispose();
         }

         this.spr_u201D_ = true;
      }
   }

   public boolean spr_u250F__u2521_/* $VF was: spr┏┡ */(sprsuja sprsuja) {
      return this.spr_u2026_.spr_u2528__u2519_/* $VF was: spr┨┙ */() != 0 && this.spr_u2026_.spr_u258D__u2515_/* $VF was: spr▍┕ */().length != 0
         ? spr_u322E__u20DE__u322F__u20E0_/* $VF was: spr㈮⃞㈯⃠ */(sprsuja, this.spr_u2026_.spr_u258D__u2515_/* $VF was: spr▍┕ */())
         : false;
   }

      public sprcdba() {
      super();
      com.spire.presentation.packages.sprdrja recoveredValue1 = new com.spire.presentation.packages.sprdrja();
      this.spr_u2026_ = recoveredValue1;
      this.spr_u201D_ = ((0 & 1) != 0);
      return;
   }


   public void spr_u215D__u2122_/* $VF was: spr⅝™ */() {
      this.spr_u257A__u2502_/* $VF was: spr╺│ */(true);
   }

      public sprcdba(com.spire.presentation.packages.sprsuja arg0, com.spire.presentation.packages.sprsuja arg1, com.spire.presentation.packages.sprsuja arg2, com.spire.presentation.packages.sprsuja arg3, boolean arg4) {
      super();
      com.spire.presentation.packages.sprdrja recoveredValue1 = new com.spire.presentation.packages.sprdrja();
      this.spr_u2026_ = recoveredValue1;
      this.spr_u201D_ = ((0 & 1) != 0);
      byte[] recoveredValue2 = com.spire.presentation.packages.sprcdba.spr_u203C_;
      java.lang.Object recoveredValue3 = ((byte[])(recoveredValue2)).clone();
      byte[] recoveredValue4 = (byte[])((java.lang.Object)(recoveredValue3));
      byte[] recoveredValue5 = (byte[])((java.lang.Object)(recoveredValue4));
      byte[] recoveredValue6 = recoveredValue5;
      if ((arg4 ? 1 : 0) == 0) {
         com.spire.presentation.packages.sprsuja[] recoveredValue8;
         com.spire.presentation.packages.sprdrja recoveredValue9 = new com.spire.presentation.packages.sprdrja((switch (0) { default -> {
            recoveredValue8 = new com.spire.presentation.packages.sprsuja[4];
            ((java.lang.Object[])(recoveredValue8))[0] = arg0;
            ((java.lang.Object[])(recoveredValue8))[1] = arg1;
            ((java.lang.Object[])(recoveredValue8))[2] = arg2;
            ((java.lang.Object[])(recoveredValue8))[3] = arg3;
            yield (com.spire.presentation.packages.sprsuja[])(recoveredValue8);
         } }), (byte[])(recoveredValue6));
         this.spr_u2026_ = recoveredValue9;
         return;
      } else {
         byte recoveredValue10 = recoveredValue6[3];
         int recoveredValue11 = (recoveredValue10 | -128);
         byte recoveredValue12 = (byte)(recoveredValue11);
         recoveredValue6[3] = recoveredValue12;
         com.spire.presentation.packages.sprsuja[] recoveredValue14;
         com.spire.presentation.packages.sprdrja recoveredValue15 = new com.spire.presentation.packages.sprdrja((switch (0) { default -> {
            recoveredValue14 = new com.spire.presentation.packages.sprsuja[4];
            ((java.lang.Object[])(recoveredValue14))[0] = arg0;
            ((java.lang.Object[])(recoveredValue14))[1] = arg1;
            ((java.lang.Object[])(recoveredValue14))[2] = arg2;
            ((java.lang.Object[])(recoveredValue14))[3] = arg3;
            yield (com.spire.presentation.packages.sprsuja[])(recoveredValue14);
         } }), (byte[])(recoveredValue6));
         this.spr_u2026_ = recoveredValue15;
         return;
      }
   }


   public void spr_u3028__u322F__u20E0_/* $VF was: spr〨㈯⃠ */(sprxaa sprxaa, sprfvja sprfvja, spricja spricja, sprloba sprloba) {
      if (sprloba != null && this.spr_u2026_.spr_u2528__u2519_/* $VF was: spr┨┙ */() > 0) {
         sprloba.spr_u251C__u2103_/* $VF was: spr├℃ */().spr_u25A9__u2109_/* $VF was: spr▩℉ */(this.spr_u2026_, 0.5F);
      }

      if (sprloba != null && this.spr_u2026_.spr_u2528__u2519_/* $VF was: spr┨┙ */() > 0) {
         sprloba.spr_u251C__u2109_/* $VF was: spr├℉ */().spr_u2023__u3004_/* $VF was: spr‣〄 */(this.spr_u2026_);
      }
   }

   static {
      byte[] abyte = new byte[4];
      boolean flag = true;
      abyte[0] = 0;
      abyte[1] = 1;
      abyte[2] = 1;
      abyte[3] = -127;
      spr_u203C_ = abyte;
   }


   private static boolean spr_u2539__u322F__u20E0_(com.spire.presentation.packages.sprsuja arg0, com.spire.presentation.packages.sprsuja arg1, com.spire.presentation.packages.sprsuja arg2) {
      float recoveredValue0 = ((com.spire.presentation.packages.sprsuja)(arg2)).spr_u2546__uFEFF__u2014_();
      float recoveredValue1 = recoveredValue0;
      float recoveredValue2 = ((com.spire.presentation.packages.sprsuja)(arg2)).spr_u3181_();
      float recoveredValue3 = recoveredValue2;
      float recoveredValue4 = ((com.spire.presentation.packages.sprsuja)(arg1)).spr_u2546__uFEFF__u2014_();
      float recoveredValue5 = recoveredValue4;
      float recoveredValue6 = ((com.spire.presentation.packages.sprsuja)(arg1)).spr_u3181_();
      float recoveredValue7 = recoveredValue6;
      float recoveredValue8 = ((com.spire.presentation.packages.sprsuja)(arg0)).spr_u2546__uFEFF__u2014_();
      int recoveredValue9 = (recoveredValue1 < recoveredValue8 ? -1 : recoveredValue1 == recoveredValue8 ? 0 : 1);
      if (recoveredValue9 >= 0) {
         float recoveredValue10 = ((com.spire.presentation.packages.sprsuja)(arg0)).spr_u2546__uFEFF__u2014_();
         int recoveredValue11 = (recoveredValue1 > recoveredValue10 ? 1 : recoveredValue1 == recoveredValue10 ? 0 : -1);
         if (recoveredValue11 < 0) {
            return ((0 & 1) != 0);
         } else {
            float recoveredValue12 = ((com.spire.presentation.packages.sprsuja)(arg0)).spr_u2546__uFEFF__u2014_();
            int recoveredValue13 = (recoveredValue5 < recoveredValue12 ? -1 : recoveredValue5 == recoveredValue12 ? 0 : 1);
            if (recoveredValue13 >= 0) {
               return ((0 & 1) != 0);
            } else {
               float recoveredValue14 = (recoveredValue3 - recoveredValue7);
               float recoveredValue15 = (recoveredValue1 - recoveredValue5);
               float recoveredValue16 = (recoveredValue14 / recoveredValue15);
               float recoveredValue17 = ((com.spire.presentation.packages.sprsuja)(arg0)).spr_u2546__uFEFF__u2014_();
               float recoveredValue18 = (recoveredValue17 - recoveredValue5);
               float recoveredValue19 = (recoveredValue16 * recoveredValue18);
               float recoveredValue20 = (recoveredValue19 + recoveredValue7);
               float recoveredValue21 = ((com.spire.presentation.packages.sprsuja)(arg0)).spr_u3181_();
               int recoveredValue22 = (recoveredValue20 > recoveredValue21 ? 1 : recoveredValue20 == recoveredValue21 ? 0 : -1);
               if (recoveredValue22 <= 0) {
                  return ((0 & 1) != 0);
               } else {
                  return ((1 & 1) != 0);
               }
            }
         }
      } else {
         float recoveredValue23 = ((com.spire.presentation.packages.sprsuja)(arg0)).spr_u2546__uFEFF__u2014_();
         int recoveredValue24 = (recoveredValue5 > recoveredValue23 ? 1 : recoveredValue5 == recoveredValue23 ? 0 : -1);
         if (recoveredValue24 >= 0) {
            float recoveredValue25 = (recoveredValue3 - recoveredValue7);
            float recoveredValue26 = (recoveredValue1 - recoveredValue5);
            float recoveredValue27 = (recoveredValue25 / recoveredValue26);
            float recoveredValue28 = ((com.spire.presentation.packages.sprsuja)(arg0)).spr_u2546__uFEFF__u2014_();
            float recoveredValue29 = (recoveredValue28 - recoveredValue5);
            float recoveredValue30 = (recoveredValue27 * recoveredValue29);
            float recoveredValue31 = (recoveredValue30 + recoveredValue7);
            float recoveredValue32 = ((com.spire.presentation.packages.sprsuja)(arg0)).spr_u3181_();
            int recoveredValue33 = (recoveredValue31 > recoveredValue32 ? 1 : recoveredValue31 == recoveredValue32 ? 0 : -1);
            if (recoveredValue33 <= 0) {
               return ((0 & 1) != 0);
            } else {
               return ((1 & 1) != 0);
            }
         } else {
            float recoveredValue34 = ((com.spire.presentation.packages.sprsuja)(arg0)).spr_u2546__uFEFF__u2014_();
            int recoveredValue35 = (recoveredValue1 > recoveredValue34 ? 1 : recoveredValue1 == recoveredValue34 ? 0 : -1);
            if (recoveredValue35 < 0) {
               return ((0 & 1) != 0);
            } else {
               float recoveredValue36 = ((com.spire.presentation.packages.sprsuja)(arg0)).spr_u2546__uFEFF__u2014_();
               int recoveredValue37 = (recoveredValue5 < recoveredValue36 ? -1 : recoveredValue5 == recoveredValue36 ? 0 : 1);
               if (recoveredValue37 >= 0) {
                  return ((0 & 1) != 0);
               } else {
                  float recoveredValue38 = (recoveredValue3 - recoveredValue7);
                  float recoveredValue39 = (recoveredValue1 - recoveredValue5);
                  float recoveredValue40 = (recoveredValue38 / recoveredValue39);
                  float recoveredValue41 = ((com.spire.presentation.packages.sprsuja)(arg0)).spr_u2546__uFEFF__u2014_();
                  float recoveredValue42 = (recoveredValue41 - recoveredValue5);
                  float recoveredValue43 = (recoveredValue40 * recoveredValue42);
                  float recoveredValue44 = (recoveredValue43 + recoveredValue7);
                  float recoveredValue45 = ((com.spire.presentation.packages.sprsuja)(arg0)).spr_u3181_();
                  int recoveredValue46 = (recoveredValue44 > recoveredValue45 ? 1 : recoveredValue44 == recoveredValue45 ? 0 : -1);
                  if (recoveredValue46 <= 0) {
                     return ((0 & 1) != 0);
                  } else {
                     return ((1 & 1) != 0);
                  }
               }
            }
         }
      }
   }
}
