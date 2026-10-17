package com.spire.presentation.packages;

import java.util.HashMap;
import java.util.Map;

public class sprgufa extends sprftfa {
   private final int[] spr_u201D_;
   private final Map<Integer, Integer> spr_u2031_ = new HashMap<>();

   public sprgufa(int[] aint) {
      super(aint);
      this.spr_u201D_ = aint;
   }

   @Override
   public int spr_u00A9__u2019_(int arg0) {
      java.util.Map recoveredValue0 = this.spr_u2031_;
      java.lang.Integer recoveredValue1 = java.lang.Integer.valueOf((int)(arg0));
      java.lang.Object recoveredValue2 = ((java.util.Map)(recoveredValue0)).get((java.lang.Object)(recoveredValue1));
      java.lang.Integer recoveredValue3 = (java.lang.Integer)(recoveredValue2);
      java.lang.Integer recoveredValue4 = recoveredValue3;
      if (recoveredValue3 != null) {
         int recoveredValue5 = ((java.lang.Integer)(recoveredValue4)).intValue();
         return (int)(recoveredValue5);
      } else {
         int recoveredValue6 = this.spr_u2158__u201D__uFEFF__u2014_((int)(arg0));
         java.lang.Integer recoveredValue7 = java.lang.Integer.valueOf((int)(recoveredValue6));
         java.lang.Integer recoveredValue8 = recoveredValue7;
         java.util.Map recoveredValue9 = this.spr_u2031_;
         java.lang.Integer recoveredValue10 = java.lang.Integer.valueOf((int)(arg0));
         java.lang.Object recoveredValue11 = ((java.util.Map)(recoveredValue9)).put((java.lang.Object)(recoveredValue10), (java.lang.Object)(recoveredValue8));
         int recoveredValue12 = ((java.lang.Integer)(recoveredValue8)).intValue();
         return (int)(recoveredValue12);
      }
   }

   private int spr_u2158__u201D__uFEFF__u2014_(int arg0) {
      int recoveredValue0 = (arg0 >> 24);
      int recoveredValue1 = (recoveredValue0 & 255);
      int recoveredValue2 = recoveredValue1;
      int recoveredValue3 = (arg0 >> 16);
      int recoveredValue4 = (recoveredValue3 & 255);
      int recoveredValue5 = recoveredValue4;
      int recoveredValue6 = (arg0 >> 8);
      int recoveredValue7 = (recoveredValue6 & 255);
      int recoveredValue8 = recoveredValue7;
      int recoveredValue9 = (arg0 & 255);
      int recoveredValue10 = recoveredValue9;
      int recoveredValue11 = 2147483647;
      int[] recoveredValue12 = ((com.spire.presentation.packages.sprgufa)(this)).spr_u201D_;
      int[] recoveredValue13 = recoveredValue12;
      int recoveredValue14 = 0;
      int recoveredValue15 = 0;
      int recoveredValue16 = (int)(recoveredValue11);
      int recoveredValue17 = (int)(recoveredValue14);
      int recoveredValue18 = (int)(recoveredValue15);
      int recoveredValue19 = (int)(0);
      looprecoveredValue20: while (true) {
         int recoveredValue21 = recoveredValue13.length;
         if (recoveredValue19 >= recoveredValue21) {
            return (int)(recoveredValue17);
         } else {
            int recoveredValue22 = recoveredValue13[recoveredValue18];
            int recoveredValue23 = recoveredValue22;
            if (recoveredValue22 != arg0) {
               int recoveredValue24 = (recoveredValue23 >> 16);
               int recoveredValue25 = (recoveredValue24 & 255);
               int recoveredValue26 = (recoveredValue25 - recoveredValue5);
               int recoveredValue27 = recoveredValue26;
               int recoveredValue28 = (recoveredValue26 * recoveredValue26);
               int recoveredValue29 = recoveredValue28;
               if (recoveredValue28 >= recoveredValue16) {
                  int recoveredValue30 = recoveredValue18 + (1);
                  int recoveredValue31 = (int)(recoveredValue16);
                  int recoveredValue32 = (int)(recoveredValue17);
                  int recoveredValue33 = (int)(recoveredValue30);
                  int recoveredValue34 = (int)(recoveredValue30);
                  recoveredValue16 = recoveredValue31;
                  recoveredValue17 = recoveredValue32;
                  recoveredValue18 = recoveredValue33;
                  recoveredValue19 = recoveredValue34;
                  continue looprecoveredValue20;
               } else {
                  int recoveredValue35 = (recoveredValue23 >> 8);
                  int recoveredValue36 = (recoveredValue35 & 255);
                  int recoveredValue37 = (recoveredValue36 - recoveredValue8);
                  int recoveredValue38 = recoveredValue37;
                  int recoveredValue39 = (recoveredValue38 * recoveredValue38);
                  int recoveredValue40 = (recoveredValue29 + recoveredValue39);
                  int recoveredValue41 = recoveredValue40;
                  if (recoveredValue40 >= recoveredValue16) {
                     int recoveredValue42 = recoveredValue18 + (1);
                     int recoveredValue43 = (int)(recoveredValue16);
                     int recoveredValue44 = (int)(recoveredValue17);
                     int recoveredValue45 = (int)(recoveredValue42);
                     int recoveredValue46 = (int)(recoveredValue42);
                     recoveredValue16 = recoveredValue43;
                     recoveredValue17 = recoveredValue44;
                     recoveredValue18 = recoveredValue45;
                     recoveredValue19 = recoveredValue46;
                     continue looprecoveredValue20;
                  } else {
                     int recoveredValue47 = (recoveredValue23 & 255);
                     int recoveredValue48 = (recoveredValue47 - recoveredValue10);
                     int recoveredValue49 = recoveredValue48;
                     int recoveredValue50 = (recoveredValue49 * recoveredValue49);
                     int recoveredValue51 = (recoveredValue41 + recoveredValue50);
                     int recoveredValue52 = recoveredValue51;
                     if (recoveredValue51 >= recoveredValue16) {
                        int recoveredValue53 = recoveredValue18 + (1);
                        int recoveredValue54 = (int)(recoveredValue16);
                        int recoveredValue55 = (int)(recoveredValue17);
                        int recoveredValue56 = (int)(recoveredValue53);
                        int recoveredValue57 = (int)(recoveredValue53);
                        recoveredValue16 = recoveredValue54;
                        recoveredValue17 = recoveredValue55;
                        recoveredValue18 = recoveredValue56;
                        recoveredValue19 = recoveredValue57;
                        continue looprecoveredValue20;
                     } else {
                        int recoveredValue58 = (recoveredValue23 >>> 24);
                        int recoveredValue59 = (recoveredValue58 - recoveredValue2);
                        int recoveredValue60 = recoveredValue59;
                        int recoveredValue61 = (recoveredValue60 * recoveredValue60);
                        int recoveredValue62 = (recoveredValue52 + recoveredValue61);
                        int recoveredValue63 = recoveredValue62;
                        if (recoveredValue62 >= recoveredValue16) {
                           int recoveredValue64 = recoveredValue18 + (1);
                           int recoveredValue65 = (int)(recoveredValue16);
                           int recoveredValue66 = (int)(recoveredValue17);
                           int recoveredValue67 = (int)(recoveredValue64);
                           int recoveredValue68 = (int)(recoveredValue64);
                           recoveredValue16 = recoveredValue65;
                           recoveredValue17 = recoveredValue66;
                           recoveredValue18 = recoveredValue67;
                           recoveredValue19 = recoveredValue68;
                           continue looprecoveredValue20;
                        } else {
                           int recoveredValue69 = recoveredValue18;
                           int recoveredValue70 = recoveredValue63;
                           int recoveredValue71 = recoveredValue18 + (1);
                           int recoveredValue72 = (int)(recoveredValue70);
                           int recoveredValue73 = (int)(recoveredValue69);
                           int recoveredValue74 = (int)(recoveredValue71);
                           int recoveredValue75 = (int)(recoveredValue71);
                           recoveredValue16 = recoveredValue72;
                           recoveredValue17 = recoveredValue73;
                           recoveredValue18 = recoveredValue74;
                           recoveredValue19 = recoveredValue75;
                           continue looprecoveredValue20;
                        }
                     }
                  }
               }
            } else {
               int recoveredValue76 = recoveredValue18;
               return (int)(recoveredValue18);
            }
         }
      }
   }
}
