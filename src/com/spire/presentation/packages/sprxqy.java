package com.spire.presentation.packages;

@sprtea
public class sprxqy {
   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (2 ^ 5) << 4 ^ 2 << 1;
      int k1 = 5 << 4 ^ 5 << 1;
      int l1 = 4 << 3 ^ 1;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      j1 = l;
      int i = k1;

      while (j1 >= 0) {
         k1 = j;
         int i1 = s.charAt(j);
         j--;
         achar[k1] = (char)(i1 ^ i);
         if (j < 0) {
            break;
         }

         i1 = j--;
         achar[i1] = (char)(s.charAt(i1) ^ k);
         j1 = j;
      }

      return new String(achar);
   }

   public static void spr_u232E__u258F_(com.spire.presentation.packages.sprqmt arg0, com.spire.presentation.packages.sprphy arg1, com.spire.presentation.packages.spryvx arg2) {
      if (arg0 != null) {
         if (arg1 != null) {
            com.spire.presentation.packages.sprzgy recoveredValue1 = new com.spire.presentation.packages.sprzgy();
            com.spire.presentation.packages.sprzgy recoveredValue2 = recoveredValue1;
            com.spire.presentation.packages.sprvrx recoveredValue3 = ((com.spire.presentation.packages.sprphy)(arg1)).spr_u251F__u2556_();
            boolean recoveredValue4 = ((com.spire.presentation.packages.sprvrx)(recoveredValue3)).add((java.lang.Object)(recoveredValue2));
            com.spire.presentation.packages.sprxqy.spr_u2504__u258E_((com.spire.presentation.packages.sprqmt)(arg0), (com.spire.presentation.packages.sprzgy)(recoveredValue2), (com.spire.presentation.packages.spryvx)(arg2));
            com.spire.presentation.packages.sprxqy.spr_u2540__u258E_((com.spire.presentation.packages.sprqmt)(arg0), (com.spire.presentation.packages.sprzgy)(recoveredValue2), (com.spire.presentation.packages.spryvx)(arg2));
            return;
         } else {
            java.lang.IllegalStateException recoveredValue6 = new java.lang.IllegalStateException();
            throw recoveredValue6;
         }
      } else {
         return;
      }
   }

   private static void spr_u2504__u258E_(com.spire.presentation.packages.sprqmt arg0, com.spire.presentation.packages.sprzgy arg1, com.spire.presentation.packages.spryvx arg2) {
      if (!(arg0 != null)) {
         java.lang.NullPointerException recoveredValue1 = new java.lang.NullPointerException();
         throw recoveredValue1;
      }
      if (!(arg1 != null)) {
         java.lang.NullPointerException recoveredValue3 = new java.lang.NullPointerException();
         throw recoveredValue3;
      }
      com.spire.presentation.packages.sprqyx recoveredValue5 = new com.spire.presentation.packages.sprqyx();
      com.spire.presentation.packages.sprqyx recoveredValue6 = recoveredValue5;
      com.spire.presentation.packages.sprvrx recoveredValue7 = ((com.spire.presentation.packages.sprzgy)(arg1)).spr_u251F__u2556_();
      boolean recoveredValue8 = ((com.spire.presentation.packages.sprvrx)(recoveredValue7)).add((java.lang.Object)(recoveredValue6));
      com.spire.presentation.packages.sprxgt recoveredValue9 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u215E__u2557_();
      if (recoveredValue9 == null) {
         ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u2525__u2556_((boolean)(((0 & 1) != 0)));
         com.spire.presentation.packages.sprhpw recoveredValue10 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u2535__u2556_();
         if (recoveredValue10 == null) {
            ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u201D__u2556_((boolean)(((0 & 1) != 0)));
            com.spire.presentation.packages.sprhpw recoveredValue11 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u3004__u2556_();
            if (recoveredValue11 == null) {
               ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u06E9__u2556_((boolean)(((0 & 1) != 0)));
               com.spire.presentation.packages.sprhyq recoveredValue12 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u2594__u2553_();
               com.spire.presentation.packages.sprhyq recoveredValue13 = com.spire.presentation.packages.sprhyq.spr_u2020_;
               if (((java.lang.Object)(recoveredValue12)) == ((java.lang.Object)(recoveredValue13))) {
                  ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u222D__u2556_((boolean)(((0 & 1) != 0)));
                  com.spire.presentation.packages.spraus recoveredValue14 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u2449__u2553_();
                  com.spire.presentation.packages.spraus recoveredValue15 = com.spire.presentation.packages.spraus.spr_u2026_;
                  if (!(((java.lang.Object)(recoveredValue14)) == ((java.lang.Object)(recoveredValue15)))) {
                     ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u2247__u2556_((boolean)(((1 & 1) != 0)));
                     return;
                  }
                  ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u2247__u2556_((boolean)(((0 & 1) != 0)));
                  return;
               } else {
                  ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u222D__u2556_((boolean)(((1 & 1) != 0)));
                  com.spire.presentation.packages.spraus recoveredValue16 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u2449__u2553_();
                  com.spire.presentation.packages.spraus recoveredValue17 = com.spire.presentation.packages.spraus.spr_u2026_;
                  if (!(((java.lang.Object)(recoveredValue16)) == ((java.lang.Object)(recoveredValue17)))) {
                     ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u2247__u2556_((boolean)(((1 & 1) != 0)));
                     return;
                  }
                  ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u2247__u2556_((boolean)(((0 & 1) != 0)));
                  return;
               }
            } else {
               ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u06E9__u2556_((boolean)(((1 & 1) != 0)));
               com.spire.presentation.packages.sprhpw recoveredValue18 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u3004__u2556_();
               com.spire.presentation.packages.sprgvx recoveredValue19 = ((com.spire.presentation.packages.sprhpw)(recoveredValue18)).spr_u224C__u00B6_();
               if (!(recoveredValue19 != null)) {
                  java.lang.IllegalStateException recoveredValue21 = new java.lang.IllegalStateException();
                  throw recoveredValue21;
               }
               java.lang.String recoveredValue22 = "srgbClr";
               com.spire.presentation.packages.sprhpw recoveredValue23 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u3004__u2556_();
               com.spire.presentation.packages.sprgvx recoveredValue24 = ((com.spire.presentation.packages.sprhpw)(recoveredValue23)).spr_u224C__u00B6_();
               java.lang.String recoveredValue25 = ((com.spire.presentation.packages.sprgvx)(recoveredValue24)).spr_u232D__uFEFF__u2014_();
               boolean recoveredValue26 = ((java.lang.String)(recoveredValue22)).equals((java.lang.Object)(recoveredValue25));
               if ((recoveredValue26 ? 1 : 0) == 0) {
                  com.spire.presentation.packages.sprhyq recoveredValue27 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u2594__u2553_();
                  com.spire.presentation.packages.sprhyq recoveredValue28 = com.spire.presentation.packages.sprhyq.spr_u2020_;
                  if (((java.lang.Object)(recoveredValue27)) == ((java.lang.Object)(recoveredValue28))) {
                     ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u222D__u2556_((boolean)(((0 & 1) != 0)));
                     com.spire.presentation.packages.spraus recoveredValue29 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u2449__u2553_();
                     com.spire.presentation.packages.spraus recoveredValue30 = com.spire.presentation.packages.spraus.spr_u2026_;
                     if (!(((java.lang.Object)(recoveredValue29)) == ((java.lang.Object)(recoveredValue30)))) {
                        ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u2247__u2556_((boolean)(((1 & 1) != 0)));
                        return;
                     }
                     ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u2247__u2556_((boolean)(((0 & 1) != 0)));
                     return;
                  } else {
                     ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u222D__u2556_((boolean)(((1 & 1) != 0)));
                     com.spire.presentation.packages.spraus recoveredValue31 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u2449__u2553_();
                     com.spire.presentation.packages.spraus recoveredValue32 = com.spire.presentation.packages.spraus.spr_u2026_;
                     if (!(((java.lang.Object)(recoveredValue31)) == ((java.lang.Object)(recoveredValue32)))) {
                        ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u2247__u2556_((boolean)(((1 & 1) != 0)));
                        return;
                     }
                     ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u2247__u2556_((boolean)(((0 & 1) != 0)));
                     return;
                  }
               } else {
                  com.spire.presentation.packages.sprhpw recoveredValue33 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u3004__u2556_();
                  com.spire.presentation.packages.sprgvx recoveredValue34 = ((com.spire.presentation.packages.sprhpw)(recoveredValue33)).spr_u224C__u00B6_();
                  com.spire.presentation.packages.sprvzs recoveredValue35 = ((com.spire.presentation.packages.sprgvx)(recoveredValue34)).spr_u2514__u2022_();
                  com.spire.presentation.packages.sprbjv recoveredValue36 = (com.spire.presentation.packages.sprbjv)((java.lang.Object)(recoveredValue35));
                  com.spire.presentation.packages.sprbjv recoveredValue37 = recoveredValue36;
                  long recoveredValue38 = ((com.spire.presentation.packages.sprbjv)(recoveredValue36)).spr_u2157__u2555_();
                  long recoveredValue39 = (recoveredValue38 & 16777215L);
                  int recoveredValue40 = (int)(recoveredValue39);
                  int recoveredValue41 = recoveredValue40;
                  java.awt.Color recoveredValue43 = new java.awt.Color((int)(recoveredValue41), (boolean)(((1 & 1) != 0)));
                  java.awt.Color recoveredValue44 = recoveredValue43;
                  com.spire.presentation.packages.sprtzx recoveredValue52 = new com.spire.presentation.packages.sprtzx((long)(0L), (int)((((((java.awt.Color)(recoveredValue44)).getRed()) & 255))), (int)((((((java.awt.Color)(recoveredValue44)).getGreen()) & 255))), (int)((((((java.awt.Color)(recoveredValue44)).getBlue()) & 255))));
                  com.spire.presentation.packages.sprtzx recoveredValue53 = recoveredValue52;
                  ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u224C__u2584_((com.spire.presentation.packages.sprtzx)(recoveredValue53));
                  com.spire.presentation.packages.sprhyq recoveredValue54 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u2594__u2553_();
                  com.spire.presentation.packages.sprhyq recoveredValue55 = com.spire.presentation.packages.sprhyq.spr_u2020_;
                  if (((java.lang.Object)(recoveredValue54)) == ((java.lang.Object)(recoveredValue55))) {
                     ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u222D__u2556_((boolean)(((0 & 1) != 0)));
                     com.spire.presentation.packages.spraus recoveredValue56 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u2449__u2553_();
                     com.spire.presentation.packages.spraus recoveredValue57 = com.spire.presentation.packages.spraus.spr_u2026_;
                     if (!(((java.lang.Object)(recoveredValue56)) == ((java.lang.Object)(recoveredValue57)))) {
                        ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u2247__u2556_((boolean)(((1 & 1) != 0)));
                        return;
                     }
                     ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u2247__u2556_((boolean)(((0 & 1) != 0)));
                     return;
                  } else {
                     ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u222D__u2556_((boolean)(((1 & 1) != 0)));
                     com.spire.presentation.packages.spraus recoveredValue58 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u2449__u2553_();
                     com.spire.presentation.packages.spraus recoveredValue59 = com.spire.presentation.packages.spraus.spr_u2026_;
                     if (!(((java.lang.Object)(recoveredValue58)) == ((java.lang.Object)(recoveredValue59)))) {
                        ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u2247__u2556_((boolean)(((1 & 1) != 0)));
                        return;
                     }
                     ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u2247__u2556_((boolean)(((0 & 1) != 0)));
                     return;
                  }
               }
            }
         } else {
            ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u201D__u2556_((boolean)(((1 & 1) != 0)));
            com.spire.presentation.packages.sprhpw recoveredValue60 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u2535__u2556_();
            com.spire.presentation.packages.sprgvx recoveredValue61 = ((com.spire.presentation.packages.sprhpw)(recoveredValue60)).spr_u224C__u00B6_();
            if (!(recoveredValue61 != null)) {
               java.lang.IllegalStateException recoveredValue63 = new java.lang.IllegalStateException();
               throw recoveredValue63;
            }
            java.lang.String recoveredValue64 = "rgbColor";
            com.spire.presentation.packages.sprhpw recoveredValue65 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u2535__u2556_();
            com.spire.presentation.packages.sprgvx recoveredValue66 = ((com.spire.presentation.packages.sprhpw)(recoveredValue65)).spr_u224C__u00B6_();
            java.lang.String recoveredValue67 = ((com.spire.presentation.packages.sprgvx)(recoveredValue66)).spr_u232D__uFEFF__u2014_();
            boolean recoveredValue68 = ((java.lang.String)(recoveredValue64)).equals((java.lang.Object)(recoveredValue67));
            if ((recoveredValue68 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sprhpw recoveredValue69 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u3004__u2556_();
               if (recoveredValue69 == null) {
                  ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u06E9__u2556_((boolean)(((0 & 1) != 0)));
                  com.spire.presentation.packages.sprhyq recoveredValue70 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u2594__u2553_();
                  com.spire.presentation.packages.sprhyq recoveredValue71 = com.spire.presentation.packages.sprhyq.spr_u2020_;
                  if (((java.lang.Object)(recoveredValue70)) == ((java.lang.Object)(recoveredValue71))) {
                     ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u222D__u2556_((boolean)(((0 & 1) != 0)));
                     com.spire.presentation.packages.spraus recoveredValue72 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u2449__u2553_();
                     com.spire.presentation.packages.spraus recoveredValue73 = com.spire.presentation.packages.spraus.spr_u2026_;
                     if (!(((java.lang.Object)(recoveredValue72)) == ((java.lang.Object)(recoveredValue73)))) {
                        ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u2247__u2556_((boolean)(((1 & 1) != 0)));
                        return;
                     }
                     ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u2247__u2556_((boolean)(((0 & 1) != 0)));
                     return;
                  } else {
                     ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u222D__u2556_((boolean)(((1 & 1) != 0)));
                     com.spire.presentation.packages.spraus recoveredValue74 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u2449__u2553_();
                     com.spire.presentation.packages.spraus recoveredValue75 = com.spire.presentation.packages.spraus.spr_u2026_;
                     if (!(((java.lang.Object)(recoveredValue74)) == ((java.lang.Object)(recoveredValue75)))) {
                        ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u2247__u2556_((boolean)(((1 & 1) != 0)));
                        return;
                     }
                     ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u2247__u2556_((boolean)(((0 & 1) != 0)));
                     return;
                  }
               } else {
                  ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u06E9__u2556_((boolean)(((1 & 1) != 0)));
                  com.spire.presentation.packages.sprhpw recoveredValue76 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u3004__u2556_();
                  com.spire.presentation.packages.sprgvx recoveredValue77 = ((com.spire.presentation.packages.sprhpw)(recoveredValue76)).spr_u224C__u00B6_();
                  if (!(recoveredValue77 != null)) {
                     java.lang.IllegalStateException recoveredValue79 = new java.lang.IllegalStateException();
                     throw recoveredValue79;
                  }
                  java.lang.String recoveredValue80 = "srgbClr";
                  com.spire.presentation.packages.sprhpw recoveredValue81 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u3004__u2556_();
                  com.spire.presentation.packages.sprgvx recoveredValue82 = ((com.spire.presentation.packages.sprhpw)(recoveredValue81)).spr_u224C__u00B6_();
                  java.lang.String recoveredValue83 = ((com.spire.presentation.packages.sprgvx)(recoveredValue82)).spr_u232D__uFEFF__u2014_();
                  boolean recoveredValue84 = ((java.lang.String)(recoveredValue80)).equals((java.lang.Object)(recoveredValue83));
                  if ((recoveredValue84 ? 1 : 0) == 0) {
                     com.spire.presentation.packages.sprhyq recoveredValue85 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u2594__u2553_();
                     com.spire.presentation.packages.sprhyq recoveredValue86 = com.spire.presentation.packages.sprhyq.spr_u2020_;
                     if (((java.lang.Object)(recoveredValue85)) == ((java.lang.Object)(recoveredValue86))) {
                        ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u222D__u2556_((boolean)(((0 & 1) != 0)));
                        com.spire.presentation.packages.spraus recoveredValue87 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u2449__u2553_();
                        com.spire.presentation.packages.spraus recoveredValue88 = com.spire.presentation.packages.spraus.spr_u2026_;
                        if (!(((java.lang.Object)(recoveredValue87)) == ((java.lang.Object)(recoveredValue88)))) {
                           ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u2247__u2556_((boolean)(((1 & 1) != 0)));
                           return;
                        }
                        ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u2247__u2556_((boolean)(((0 & 1) != 0)));
                        return;
                     } else {
                        ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u222D__u2556_((boolean)(((1 & 1) != 0)));
                        com.spire.presentation.packages.spraus recoveredValue89 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u2449__u2553_();
                        com.spire.presentation.packages.spraus recoveredValue90 = com.spire.presentation.packages.spraus.spr_u2026_;
                        if (!(((java.lang.Object)(recoveredValue89)) == ((java.lang.Object)(recoveredValue90)))) {
                           ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u2247__u2556_((boolean)(((1 & 1) != 0)));
                           return;
                        }
                        ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u2247__u2556_((boolean)(((0 & 1) != 0)));
                        return;
                     }
                  } else {
                     com.spire.presentation.packages.sprhpw recoveredValue91 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u3004__u2556_();
                     com.spire.presentation.packages.sprgvx recoveredValue92 = ((com.spire.presentation.packages.sprhpw)(recoveredValue91)).spr_u224C__u00B6_();
                     com.spire.presentation.packages.sprvzs recoveredValue93 = ((com.spire.presentation.packages.sprgvx)(recoveredValue92)).spr_u2514__u2022_();
                     com.spire.presentation.packages.sprbjv recoveredValue94 = (com.spire.presentation.packages.sprbjv)((java.lang.Object)(recoveredValue93));
                     com.spire.presentation.packages.sprbjv recoveredValue95 = recoveredValue94;
                     long recoveredValue96 = ((com.spire.presentation.packages.sprbjv)(recoveredValue94)).spr_u2157__u2555_();
                     long recoveredValue97 = (recoveredValue96 & 16777215L);
                     int recoveredValue98 = (int)(recoveredValue97);
                     int recoveredValue99 = recoveredValue98;
                     java.awt.Color recoveredValue101 = new java.awt.Color((int)(recoveredValue99), (boolean)(((1 & 1) != 0)));
                     java.awt.Color recoveredValue102 = recoveredValue101;
                     com.spire.presentation.packages.sprtzx recoveredValue110 = new com.spire.presentation.packages.sprtzx((long)(0L), (int)((((((java.awt.Color)(recoveredValue102)).getRed()) & 255))), (int)((((((java.awt.Color)(recoveredValue102)).getGreen()) & 255))), (int)((((((java.awt.Color)(recoveredValue102)).getBlue()) & 255))));
                     com.spire.presentation.packages.sprtzx recoveredValue111 = recoveredValue110;
                     ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u224C__u2584_((com.spire.presentation.packages.sprtzx)(recoveredValue111));
                     com.spire.presentation.packages.sprhyq recoveredValue112 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u2594__u2553_();
                     com.spire.presentation.packages.sprhyq recoveredValue113 = com.spire.presentation.packages.sprhyq.spr_u2020_;
                     if (((java.lang.Object)(recoveredValue112)) == ((java.lang.Object)(recoveredValue113))) {
                        ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u222D__u2556_((boolean)(((0 & 1) != 0)));
                        com.spire.presentation.packages.spraus recoveredValue114 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u2449__u2553_();
                        com.spire.presentation.packages.spraus recoveredValue115 = com.spire.presentation.packages.spraus.spr_u2026_;
                        if (!(((java.lang.Object)(recoveredValue114)) == ((java.lang.Object)(recoveredValue115)))) {
                           ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u2247__u2556_((boolean)(((1 & 1) != 0)));
                           return;
                        }
                        ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u2247__u2556_((boolean)(((0 & 1) != 0)));
                        return;
                     } else {
                        ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u222D__u2556_((boolean)(((1 & 1) != 0)));
                        com.spire.presentation.packages.spraus recoveredValue116 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u2449__u2553_();
                        com.spire.presentation.packages.spraus recoveredValue117 = com.spire.presentation.packages.spraus.spr_u2026_;
                        if (!(((java.lang.Object)(recoveredValue116)) == ((java.lang.Object)(recoveredValue117)))) {
                           ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u2247__u2556_((boolean)(((1 & 1) != 0)));
                           return;
                        }
                        ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u2247__u2556_((boolean)(((0 & 1) != 0)));
                        return;
                     }
                  }
               }
            } else {
               com.spire.presentation.packages.sprhpw recoveredValue118 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u2535__u2556_();
               com.spire.presentation.packages.sprgvx recoveredValue119 = ((com.spire.presentation.packages.sprhpw)(recoveredValue118)).spr_u224C__u00B6_();
               com.spire.presentation.packages.sprvzs recoveredValue120 = ((com.spire.presentation.packages.sprgvx)(recoveredValue119)).spr_u2514__u2022_();
               com.spire.presentation.packages.sprbjv recoveredValue121 = (com.spire.presentation.packages.sprbjv)((java.lang.Object)(recoveredValue120));
               com.spire.presentation.packages.sprbjv recoveredValue122 = recoveredValue121;
               long recoveredValue123 = ((com.spire.presentation.packages.sprbjv)(recoveredValue121)).spr_u2157__u2555_();
               long recoveredValue124 = (recoveredValue123 & 16777215L);
               int recoveredValue125 = (int)(recoveredValue124);
               int recoveredValue126 = recoveredValue125;
               java.awt.Color recoveredValue128 = new java.awt.Color((int)(recoveredValue126), (boolean)(((1 & 1) != 0)));
               java.awt.Color recoveredValue129 = recoveredValue128;
               com.spire.presentation.packages.sprtzx recoveredValue137 = new com.spire.presentation.packages.sprtzx((long)(0L), (int)((((((java.awt.Color)(recoveredValue129)).getRed()) & 255))), (int)((((((java.awt.Color)(recoveredValue129)).getGreen()) & 255))), (int)((((((java.awt.Color)(recoveredValue129)).getBlue()) & 255))));
               com.spire.presentation.packages.sprtzx recoveredValue138 = recoveredValue137;
               ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u252F__u2585_((com.spire.presentation.packages.sprtzx)(recoveredValue138));
               com.spire.presentation.packages.sprhpw recoveredValue139 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u3004__u2556_();
               if (recoveredValue139 == null) {
                  ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u06E9__u2556_((boolean)(((0 & 1) != 0)));
                  com.spire.presentation.packages.sprhyq recoveredValue140 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u2594__u2553_();
                  com.spire.presentation.packages.sprhyq recoveredValue141 = com.spire.presentation.packages.sprhyq.spr_u2020_;
                  if (((java.lang.Object)(recoveredValue140)) == ((java.lang.Object)(recoveredValue141))) {
                     ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u222D__u2556_((boolean)(((0 & 1) != 0)));
                     com.spire.presentation.packages.spraus recoveredValue142 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u2449__u2553_();
                     com.spire.presentation.packages.spraus recoveredValue143 = com.spire.presentation.packages.spraus.spr_u2026_;
                     if (!(((java.lang.Object)(recoveredValue142)) == ((java.lang.Object)(recoveredValue143)))) {
                        ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u2247__u2556_((boolean)(((1 & 1) != 0)));
                        return;
                     }
                     ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u2247__u2556_((boolean)(((0 & 1) != 0)));
                     return;
                  } else {
                     ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u222D__u2556_((boolean)(((1 & 1) != 0)));
                     com.spire.presentation.packages.spraus recoveredValue144 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u2449__u2553_();
                     com.spire.presentation.packages.spraus recoveredValue145 = com.spire.presentation.packages.spraus.spr_u2026_;
                     if (!(((java.lang.Object)(recoveredValue144)) == ((java.lang.Object)(recoveredValue145)))) {
                        ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u2247__u2556_((boolean)(((1 & 1) != 0)));
                        return;
                     }
                     ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u2247__u2556_((boolean)(((0 & 1) != 0)));
                     return;
                  }
               } else {
                  ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u06E9__u2556_((boolean)(((1 & 1) != 0)));
                  com.spire.presentation.packages.sprhpw recoveredValue146 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u3004__u2556_();
                  com.spire.presentation.packages.sprgvx recoveredValue147 = ((com.spire.presentation.packages.sprhpw)(recoveredValue146)).spr_u224C__u00B6_();
                  if (!(recoveredValue147 != null)) {
                     java.lang.IllegalStateException recoveredValue149 = new java.lang.IllegalStateException();
                     throw recoveredValue149;
                  }
                  java.lang.String recoveredValue150 = "srgbClr";
                  com.spire.presentation.packages.sprhpw recoveredValue151 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u3004__u2556_();
                  com.spire.presentation.packages.sprgvx recoveredValue152 = ((com.spire.presentation.packages.sprhpw)(recoveredValue151)).spr_u224C__u00B6_();
                  java.lang.String recoveredValue153 = ((com.spire.presentation.packages.sprgvx)(recoveredValue152)).spr_u232D__uFEFF__u2014_();
                  boolean recoveredValue154 = ((java.lang.String)(recoveredValue150)).equals((java.lang.Object)(recoveredValue153));
                  if ((recoveredValue154 ? 1 : 0) == 0) {
                     com.spire.presentation.packages.sprhyq recoveredValue155 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u2594__u2553_();
                     com.spire.presentation.packages.sprhyq recoveredValue156 = com.spire.presentation.packages.sprhyq.spr_u2020_;
                     if (((java.lang.Object)(recoveredValue155)) == ((java.lang.Object)(recoveredValue156))) {
                        ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u222D__u2556_((boolean)(((0 & 1) != 0)));
                        com.spire.presentation.packages.spraus recoveredValue157 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u2449__u2553_();
                        com.spire.presentation.packages.spraus recoveredValue158 = com.spire.presentation.packages.spraus.spr_u2026_;
                        if (!(((java.lang.Object)(recoveredValue157)) == ((java.lang.Object)(recoveredValue158)))) {
                           ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u2247__u2556_((boolean)(((1 & 1) != 0)));
                           return;
                        }
                        ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u2247__u2556_((boolean)(((0 & 1) != 0)));
                        return;
                     } else {
                        ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u222D__u2556_((boolean)(((1 & 1) != 0)));
                        com.spire.presentation.packages.spraus recoveredValue159 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u2449__u2553_();
                        com.spire.presentation.packages.spraus recoveredValue160 = com.spire.presentation.packages.spraus.spr_u2026_;
                        if (!(((java.lang.Object)(recoveredValue159)) == ((java.lang.Object)(recoveredValue160)))) {
                           ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u2247__u2556_((boolean)(((1 & 1) != 0)));
                           return;
                        }
                        ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u2247__u2556_((boolean)(((0 & 1) != 0)));
                        return;
                     }
                  } else {
                     com.spire.presentation.packages.sprhpw recoveredValue161 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u3004__u2556_();
                     com.spire.presentation.packages.sprgvx recoveredValue162 = ((com.spire.presentation.packages.sprhpw)(recoveredValue161)).spr_u224C__u00B6_();
                     com.spire.presentation.packages.sprvzs recoveredValue163 = ((com.spire.presentation.packages.sprgvx)(recoveredValue162)).spr_u2514__u2022_();
                     com.spire.presentation.packages.sprbjv recoveredValue164 = (com.spire.presentation.packages.sprbjv)((java.lang.Object)(recoveredValue163));
                     com.spire.presentation.packages.sprbjv recoveredValue165 = recoveredValue164;
                     long recoveredValue166 = ((com.spire.presentation.packages.sprbjv)(recoveredValue164)).spr_u2157__u2555_();
                     long recoveredValue167 = (recoveredValue166 & 16777215L);
                     int recoveredValue168 = (int)(recoveredValue167);
                     int recoveredValue169 = recoveredValue168;
                     java.awt.Color recoveredValue171 = new java.awt.Color((int)(recoveredValue169), (boolean)(((1 & 1) != 0)));
                     java.awt.Color recoveredValue172 = recoveredValue171;
                     com.spire.presentation.packages.sprtzx recoveredValue180 = new com.spire.presentation.packages.sprtzx((long)(0L), (int)((((((java.awt.Color)(recoveredValue172)).getRed()) & 255))), (int)((((((java.awt.Color)(recoveredValue172)).getGreen()) & 255))), (int)((((((java.awt.Color)(recoveredValue172)).getBlue()) & 255))));
                     com.spire.presentation.packages.sprtzx recoveredValue181 = recoveredValue180;
                     ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u224C__u2584_((com.spire.presentation.packages.sprtzx)(recoveredValue181));
                     com.spire.presentation.packages.sprhyq recoveredValue182 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u2594__u2553_();
                     com.spire.presentation.packages.sprhyq recoveredValue183 = com.spire.presentation.packages.sprhyq.spr_u2020_;
                     if (((java.lang.Object)(recoveredValue182)) == ((java.lang.Object)(recoveredValue183))) {
                        ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u222D__u2556_((boolean)(((0 & 1) != 0)));
                        com.spire.presentation.packages.spraus recoveredValue184 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u2449__u2553_();
                        com.spire.presentation.packages.spraus recoveredValue185 = com.spire.presentation.packages.spraus.spr_u2026_;
                        if (!(((java.lang.Object)(recoveredValue184)) == ((java.lang.Object)(recoveredValue185)))) {
                           ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u2247__u2556_((boolean)(((1 & 1) != 0)));
                           return;
                        }
                        ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u2247__u2556_((boolean)(((0 & 1) != 0)));
                        return;
                     } else {
                        ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u222D__u2556_((boolean)(((1 & 1) != 0)));
                        com.spire.presentation.packages.spraus recoveredValue186 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u2449__u2553_();
                        com.spire.presentation.packages.spraus recoveredValue187 = com.spire.presentation.packages.spraus.spr_u2026_;
                        if (!(((java.lang.Object)(recoveredValue186)) == ((java.lang.Object)(recoveredValue187)))) {
                           ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u2247__u2556_((boolean)(((1 & 1) != 0)));
                           return;
                        }
                        ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u2247__u2556_((boolean)(((0 & 1) != 0)));
                        return;
                     }
                  }
               }
            }
         }
      } else {
         ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u2525__u2556_((boolean)(((1 & 1) != 0)));
         com.spire.presentation.packages.sprxgt recoveredValue188 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u215E__u2557_();
         com.spire.presentation.packages.sprgvx recoveredValue189 = ((com.spire.presentation.packages.sprxgt)(recoveredValue188)).spr_u2581__u2553_();
         if (!(recoveredValue189 != null)) {
            java.lang.IllegalStateException recoveredValue191 = new java.lang.IllegalStateException();
            throw recoveredValue191;
         }
         java.lang.String recoveredValue192 = "rgb";
         com.spire.presentation.packages.sprxgt recoveredValue193 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u215E__u2557_();
         com.spire.presentation.packages.sprgvx recoveredValue194 = ((com.spire.presentation.packages.sprxgt)(recoveredValue193)).spr_u2581__u2553_();
         java.lang.String recoveredValue195 = ((com.spire.presentation.packages.sprgvx)(recoveredValue194)).spr_u232D__uFEFF__u2014_();
         boolean recoveredValue196 = ((java.lang.String)(recoveredValue192)).equals((java.lang.Object)(recoveredValue195));
         if ((recoveredValue196 ? 1 : 0) == 0) {
            com.spire.presentation.packages.sprhpw recoveredValue197 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u2535__u2556_();
            if (recoveredValue197 == null) {
               ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u201D__u2556_((boolean)(((0 & 1) != 0)));
               com.spire.presentation.packages.sprhpw recoveredValue198 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u3004__u2556_();
               if (recoveredValue198 == null) {
                  ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u06E9__u2556_((boolean)(((0 & 1) != 0)));
                  com.spire.presentation.packages.sprhyq recoveredValue199 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u2594__u2553_();
                  com.spire.presentation.packages.sprhyq recoveredValue200 = com.spire.presentation.packages.sprhyq.spr_u2020_;
                  if (((java.lang.Object)(recoveredValue199)) == ((java.lang.Object)(recoveredValue200))) {
                     ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u222D__u2556_((boolean)(((0 & 1) != 0)));
                     com.spire.presentation.packages.spraus recoveredValue201 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u2449__u2553_();
                     com.spire.presentation.packages.spraus recoveredValue202 = com.spire.presentation.packages.spraus.spr_u2026_;
                     if (!(((java.lang.Object)(recoveredValue201)) == ((java.lang.Object)(recoveredValue202)))) {
                        ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u2247__u2556_((boolean)(((1 & 1) != 0)));
                        return;
                     }
                     ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u2247__u2556_((boolean)(((0 & 1) != 0)));
                     return;
                  } else {
                     ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u222D__u2556_((boolean)(((1 & 1) != 0)));
                     com.spire.presentation.packages.spraus recoveredValue203 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u2449__u2553_();
                     com.spire.presentation.packages.spraus recoveredValue204 = com.spire.presentation.packages.spraus.spr_u2026_;
                     if (!(((java.lang.Object)(recoveredValue203)) == ((java.lang.Object)(recoveredValue204)))) {
                        ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u2247__u2556_((boolean)(((1 & 1) != 0)));
                        return;
                     }
                     ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u2247__u2556_((boolean)(((0 & 1) != 0)));
                     return;
                  }
               } else {
                  ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u06E9__u2556_((boolean)(((1 & 1) != 0)));
                  com.spire.presentation.packages.sprhpw recoveredValue205 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u3004__u2556_();
                  com.spire.presentation.packages.sprgvx recoveredValue206 = ((com.spire.presentation.packages.sprhpw)(recoveredValue205)).spr_u224C__u00B6_();
                  if (!(recoveredValue206 != null)) {
                     java.lang.IllegalStateException recoveredValue208 = new java.lang.IllegalStateException();
                     throw recoveredValue208;
                  }
                  java.lang.String recoveredValue209 = "srgbClr";
                  com.spire.presentation.packages.sprhpw recoveredValue210 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u3004__u2556_();
                  com.spire.presentation.packages.sprgvx recoveredValue211 = ((com.spire.presentation.packages.sprhpw)(recoveredValue210)).spr_u224C__u00B6_();
                  java.lang.String recoveredValue212 = ((com.spire.presentation.packages.sprgvx)(recoveredValue211)).spr_u232D__uFEFF__u2014_();
                  boolean recoveredValue213 = ((java.lang.String)(recoveredValue209)).equals((java.lang.Object)(recoveredValue212));
                  if ((recoveredValue213 ? 1 : 0) == 0) {
                     com.spire.presentation.packages.sprhyq recoveredValue214 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u2594__u2553_();
                     com.spire.presentation.packages.sprhyq recoveredValue215 = com.spire.presentation.packages.sprhyq.spr_u2020_;
                     if (((java.lang.Object)(recoveredValue214)) == ((java.lang.Object)(recoveredValue215))) {
                        ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u222D__u2556_((boolean)(((0 & 1) != 0)));
                        com.spire.presentation.packages.spraus recoveredValue216 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u2449__u2553_();
                        com.spire.presentation.packages.spraus recoveredValue217 = com.spire.presentation.packages.spraus.spr_u2026_;
                        if (!(((java.lang.Object)(recoveredValue216)) == ((java.lang.Object)(recoveredValue217)))) {
                           ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u2247__u2556_((boolean)(((1 & 1) != 0)));
                           return;
                        }
                        ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u2247__u2556_((boolean)(((0 & 1) != 0)));
                        return;
                     } else {
                        ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u222D__u2556_((boolean)(((1 & 1) != 0)));
                        com.spire.presentation.packages.spraus recoveredValue218 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u2449__u2553_();
                        com.spire.presentation.packages.spraus recoveredValue219 = com.spire.presentation.packages.spraus.spr_u2026_;
                        if (!(((java.lang.Object)(recoveredValue218)) == ((java.lang.Object)(recoveredValue219)))) {
                           ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u2247__u2556_((boolean)(((1 & 1) != 0)));
                           return;
                        }
                        ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u2247__u2556_((boolean)(((0 & 1) != 0)));
                        return;
                     }
                  } else {
                     com.spire.presentation.packages.sprhpw recoveredValue220 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u3004__u2556_();
                     com.spire.presentation.packages.sprgvx recoveredValue221 = ((com.spire.presentation.packages.sprhpw)(recoveredValue220)).spr_u224C__u00B6_();
                     com.spire.presentation.packages.sprvzs recoveredValue222 = ((com.spire.presentation.packages.sprgvx)(recoveredValue221)).spr_u2514__u2022_();
                     com.spire.presentation.packages.sprbjv recoveredValue223 = (com.spire.presentation.packages.sprbjv)((java.lang.Object)(recoveredValue222));
                     com.spire.presentation.packages.sprbjv recoveredValue224 = recoveredValue223;
                     long recoveredValue225 = ((com.spire.presentation.packages.sprbjv)(recoveredValue223)).spr_u2157__u2555_();
                     long recoveredValue226 = (recoveredValue225 & 16777215L);
                     int recoveredValue227 = (int)(recoveredValue226);
                     int recoveredValue228 = recoveredValue227;
                     java.awt.Color recoveredValue230 = new java.awt.Color((int)(recoveredValue228), (boolean)(((1 & 1) != 0)));
                     java.awt.Color recoveredValue231 = recoveredValue230;
                     com.spire.presentation.packages.sprtzx recoveredValue239 = new com.spire.presentation.packages.sprtzx((long)(0L), (int)((((((java.awt.Color)(recoveredValue231)).getRed()) & 255))), (int)((((((java.awt.Color)(recoveredValue231)).getGreen()) & 255))), (int)((((((java.awt.Color)(recoveredValue231)).getBlue()) & 255))));
                     com.spire.presentation.packages.sprtzx recoveredValue240 = recoveredValue239;
                     ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u224C__u2584_((com.spire.presentation.packages.sprtzx)(recoveredValue240));
                     com.spire.presentation.packages.sprhyq recoveredValue241 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u2594__u2553_();
                     com.spire.presentation.packages.sprhyq recoveredValue242 = com.spire.presentation.packages.sprhyq.spr_u2020_;
                     if (((java.lang.Object)(recoveredValue241)) == ((java.lang.Object)(recoveredValue242))) {
                        ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u222D__u2556_((boolean)(((0 & 1) != 0)));
                        com.spire.presentation.packages.spraus recoveredValue243 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u2449__u2553_();
                        com.spire.presentation.packages.spraus recoveredValue244 = com.spire.presentation.packages.spraus.spr_u2026_;
                        if (!(((java.lang.Object)(recoveredValue243)) == ((java.lang.Object)(recoveredValue244)))) {
                           ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u2247__u2556_((boolean)(((1 & 1) != 0)));
                           return;
                        }
                        ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u2247__u2556_((boolean)(((0 & 1) != 0)));
                        return;
                     } else {
                        ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u222D__u2556_((boolean)(((1 & 1) != 0)));
                        com.spire.presentation.packages.spraus recoveredValue245 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u2449__u2553_();
                        com.spire.presentation.packages.spraus recoveredValue246 = com.spire.presentation.packages.spraus.spr_u2026_;
                        if (!(((java.lang.Object)(recoveredValue245)) == ((java.lang.Object)(recoveredValue246)))) {
                           ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u2247__u2556_((boolean)(((1 & 1) != 0)));
                           return;
                        }
                        ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u2247__u2556_((boolean)(((0 & 1) != 0)));
                        return;
                     }
                  }
               }
            } else {
               ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u201D__u2556_((boolean)(((1 & 1) != 0)));
               com.spire.presentation.packages.sprhpw recoveredValue247 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u2535__u2556_();
               com.spire.presentation.packages.sprgvx recoveredValue248 = ((com.spire.presentation.packages.sprhpw)(recoveredValue247)).spr_u224C__u00B6_();
               if (!(recoveredValue248 != null)) {
                  java.lang.IllegalStateException recoveredValue250 = new java.lang.IllegalStateException();
                  throw recoveredValue250;
               }
               java.lang.String recoveredValue251 = "rgbColor";
               com.spire.presentation.packages.sprhpw recoveredValue252 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u2535__u2556_();
               com.spire.presentation.packages.sprgvx recoveredValue253 = ((com.spire.presentation.packages.sprhpw)(recoveredValue252)).spr_u224C__u00B6_();
               java.lang.String recoveredValue254 = ((com.spire.presentation.packages.sprgvx)(recoveredValue253)).spr_u232D__uFEFF__u2014_();
               boolean recoveredValue255 = ((java.lang.String)(recoveredValue251)).equals((java.lang.Object)(recoveredValue254));
               if ((recoveredValue255 ? 1 : 0) == 0) {
                  com.spire.presentation.packages.sprhpw recoveredValue256 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u3004__u2556_();
                  if (recoveredValue256 == null) {
                     ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u06E9__u2556_((boolean)(((0 & 1) != 0)));
                     com.spire.presentation.packages.sprhyq recoveredValue257 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u2594__u2553_();
                     com.spire.presentation.packages.sprhyq recoveredValue258 = com.spire.presentation.packages.sprhyq.spr_u2020_;
                     if (((java.lang.Object)(recoveredValue257)) == ((java.lang.Object)(recoveredValue258))) {
                        ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u222D__u2556_((boolean)(((0 & 1) != 0)));
                        com.spire.presentation.packages.spraus recoveredValue259 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u2449__u2553_();
                        com.spire.presentation.packages.spraus recoveredValue260 = com.spire.presentation.packages.spraus.spr_u2026_;
                        if (!(((java.lang.Object)(recoveredValue259)) == ((java.lang.Object)(recoveredValue260)))) {
                           ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u2247__u2556_((boolean)(((1 & 1) != 0)));
                           return;
                        }
                        ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u2247__u2556_((boolean)(((0 & 1) != 0)));
                        return;
                     } else {
                        ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u222D__u2556_((boolean)(((1 & 1) != 0)));
                        com.spire.presentation.packages.spraus recoveredValue261 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u2449__u2553_();
                        com.spire.presentation.packages.spraus recoveredValue262 = com.spire.presentation.packages.spraus.spr_u2026_;
                        if (!(((java.lang.Object)(recoveredValue261)) == ((java.lang.Object)(recoveredValue262)))) {
                           ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u2247__u2556_((boolean)(((1 & 1) != 0)));
                           return;
                        }
                        ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u2247__u2556_((boolean)(((0 & 1) != 0)));
                        return;
                     }
                  } else {
                     ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u06E9__u2556_((boolean)(((1 & 1) != 0)));
                     com.spire.presentation.packages.sprhpw recoveredValue263 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u3004__u2556_();
                     com.spire.presentation.packages.sprgvx recoveredValue264 = ((com.spire.presentation.packages.sprhpw)(recoveredValue263)).spr_u224C__u00B6_();
                     if (!(recoveredValue264 != null)) {
                        java.lang.IllegalStateException recoveredValue266 = new java.lang.IllegalStateException();
                        throw recoveredValue266;
                     }
                     java.lang.String recoveredValue267 = "srgbClr";
                     com.spire.presentation.packages.sprhpw recoveredValue268 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u3004__u2556_();
                     com.spire.presentation.packages.sprgvx recoveredValue269 = ((com.spire.presentation.packages.sprhpw)(recoveredValue268)).spr_u224C__u00B6_();
                     java.lang.String recoveredValue270 = ((com.spire.presentation.packages.sprgvx)(recoveredValue269)).spr_u232D__uFEFF__u2014_();
                     boolean recoveredValue271 = ((java.lang.String)(recoveredValue267)).equals((java.lang.Object)(recoveredValue270));
                     if ((recoveredValue271 ? 1 : 0) == 0) {
                        com.spire.presentation.packages.sprhyq recoveredValue272 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u2594__u2553_();
                        com.spire.presentation.packages.sprhyq recoveredValue273 = com.spire.presentation.packages.sprhyq.spr_u2020_;
                        if (((java.lang.Object)(recoveredValue272)) == ((java.lang.Object)(recoveredValue273))) {
                           ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u222D__u2556_((boolean)(((0 & 1) != 0)));
                           com.spire.presentation.packages.spraus recoveredValue274 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u2449__u2553_();
                           com.spire.presentation.packages.spraus recoveredValue275 = com.spire.presentation.packages.spraus.spr_u2026_;
                           if (!(((java.lang.Object)(recoveredValue274)) == ((java.lang.Object)(recoveredValue275)))) {
                              ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u2247__u2556_((boolean)(((1 & 1) != 0)));
                              return;
                           }
                           ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u2247__u2556_((boolean)(((0 & 1) != 0)));
                           return;
                        } else {
                           ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u222D__u2556_((boolean)(((1 & 1) != 0)));
                           com.spire.presentation.packages.spraus recoveredValue276 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u2449__u2553_();
                           com.spire.presentation.packages.spraus recoveredValue277 = com.spire.presentation.packages.spraus.spr_u2026_;
                           if (!(((java.lang.Object)(recoveredValue276)) == ((java.lang.Object)(recoveredValue277)))) {
                              ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u2247__u2556_((boolean)(((1 & 1) != 0)));
                              return;
                           }
                           ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u2247__u2556_((boolean)(((0 & 1) != 0)));
                           return;
                        }
                     } else {
                        com.spire.presentation.packages.sprhpw recoveredValue278 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u3004__u2556_();
                        com.spire.presentation.packages.sprgvx recoveredValue279 = ((com.spire.presentation.packages.sprhpw)(recoveredValue278)).spr_u224C__u00B6_();
                        com.spire.presentation.packages.sprvzs recoveredValue280 = ((com.spire.presentation.packages.sprgvx)(recoveredValue279)).spr_u2514__u2022_();
                        com.spire.presentation.packages.sprbjv recoveredValue281 = (com.spire.presentation.packages.sprbjv)((java.lang.Object)(recoveredValue280));
                        com.spire.presentation.packages.sprbjv recoveredValue282 = recoveredValue281;
                        long recoveredValue283 = ((com.spire.presentation.packages.sprbjv)(recoveredValue281)).spr_u2157__u2555_();
                        long recoveredValue284 = (recoveredValue283 & 16777215L);
                        int recoveredValue285 = (int)(recoveredValue284);
                        int recoveredValue286 = recoveredValue285;
                        java.awt.Color recoveredValue288 = new java.awt.Color((int)(recoveredValue286), (boolean)(((1 & 1) != 0)));
                        java.awt.Color recoveredValue289 = recoveredValue288;
                        com.spire.presentation.packages.sprtzx recoveredValue297 = new com.spire.presentation.packages.sprtzx((long)(0L), (int)((((((java.awt.Color)(recoveredValue289)).getRed()) & 255))), (int)((((((java.awt.Color)(recoveredValue289)).getGreen()) & 255))), (int)((((((java.awt.Color)(recoveredValue289)).getBlue()) & 255))));
                        com.spire.presentation.packages.sprtzx recoveredValue298 = recoveredValue297;
                        ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u224C__u2584_((com.spire.presentation.packages.sprtzx)(recoveredValue298));
                        com.spire.presentation.packages.sprhyq recoveredValue299 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u2594__u2553_();
                        com.spire.presentation.packages.sprhyq recoveredValue300 = com.spire.presentation.packages.sprhyq.spr_u2020_;
                        if (((java.lang.Object)(recoveredValue299)) == ((java.lang.Object)(recoveredValue300))) {
                           ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u222D__u2556_((boolean)(((0 & 1) != 0)));
                           com.spire.presentation.packages.spraus recoveredValue301 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u2449__u2553_();
                           com.spire.presentation.packages.spraus recoveredValue302 = com.spire.presentation.packages.spraus.spr_u2026_;
                           if (!(((java.lang.Object)(recoveredValue301)) == ((java.lang.Object)(recoveredValue302)))) {
                              ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u2247__u2556_((boolean)(((1 & 1) != 0)));
                              return;
                           }
                           ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u2247__u2556_((boolean)(((0 & 1) != 0)));
                           return;
                        } else {
                           ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u222D__u2556_((boolean)(((1 & 1) != 0)));
                           com.spire.presentation.packages.spraus recoveredValue303 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u2449__u2553_();
                           com.spire.presentation.packages.spraus recoveredValue304 = com.spire.presentation.packages.spraus.spr_u2026_;
                           if (!(((java.lang.Object)(recoveredValue303)) == ((java.lang.Object)(recoveredValue304)))) {
                              ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u2247__u2556_((boolean)(((1 & 1) != 0)));
                              return;
                           }
                           ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u2247__u2556_((boolean)(((0 & 1) != 0)));
                           return;
                        }
                     }
                  }
               } else {
                  com.spire.presentation.packages.sprhpw recoveredValue305 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u2535__u2556_();
                  com.spire.presentation.packages.sprgvx recoveredValue306 = ((com.spire.presentation.packages.sprhpw)(recoveredValue305)).spr_u224C__u00B6_();
                  com.spire.presentation.packages.sprvzs recoveredValue307 = ((com.spire.presentation.packages.sprgvx)(recoveredValue306)).spr_u2514__u2022_();
                  com.spire.presentation.packages.sprbjv recoveredValue308 = (com.spire.presentation.packages.sprbjv)((java.lang.Object)(recoveredValue307));
                  com.spire.presentation.packages.sprbjv recoveredValue309 = recoveredValue308;
                  long recoveredValue310 = ((com.spire.presentation.packages.sprbjv)(recoveredValue308)).spr_u2157__u2555_();
                  long recoveredValue311 = (recoveredValue310 & 16777215L);
                  int recoveredValue312 = (int)(recoveredValue311);
                  int recoveredValue313 = recoveredValue312;
                  java.awt.Color recoveredValue315 = new java.awt.Color((int)(recoveredValue313), (boolean)(((1 & 1) != 0)));
                  java.awt.Color recoveredValue316 = recoveredValue315;
                  com.spire.presentation.packages.sprtzx recoveredValue324 = new com.spire.presentation.packages.sprtzx((long)(0L), (int)((((((java.awt.Color)(recoveredValue316)).getRed()) & 255))), (int)((((((java.awt.Color)(recoveredValue316)).getGreen()) & 255))), (int)((((((java.awt.Color)(recoveredValue316)).getBlue()) & 255))));
                  com.spire.presentation.packages.sprtzx recoveredValue325 = recoveredValue324;
                  ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u252F__u2585_((com.spire.presentation.packages.sprtzx)(recoveredValue325));
                  com.spire.presentation.packages.sprhpw recoveredValue326 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u3004__u2556_();
                  if (recoveredValue326 == null) {
                     ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u06E9__u2556_((boolean)(((0 & 1) != 0)));
                     com.spire.presentation.packages.sprhyq recoveredValue327 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u2594__u2553_();
                     com.spire.presentation.packages.sprhyq recoveredValue328 = com.spire.presentation.packages.sprhyq.spr_u2020_;
                     if (((java.lang.Object)(recoveredValue327)) == ((java.lang.Object)(recoveredValue328))) {
                        ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u222D__u2556_((boolean)(((0 & 1) != 0)));
                        com.spire.presentation.packages.spraus recoveredValue329 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u2449__u2553_();
                        com.spire.presentation.packages.spraus recoveredValue330 = com.spire.presentation.packages.spraus.spr_u2026_;
                        if (!(((java.lang.Object)(recoveredValue329)) == ((java.lang.Object)(recoveredValue330)))) {
                           ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u2247__u2556_((boolean)(((1 & 1) != 0)));
                           return;
                        }
                        ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u2247__u2556_((boolean)(((0 & 1) != 0)));
                        return;
                     } else {
                        ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u222D__u2556_((boolean)(((1 & 1) != 0)));
                        com.spire.presentation.packages.spraus recoveredValue331 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u2449__u2553_();
                        com.spire.presentation.packages.spraus recoveredValue332 = com.spire.presentation.packages.spraus.spr_u2026_;
                        if (!(((java.lang.Object)(recoveredValue331)) == ((java.lang.Object)(recoveredValue332)))) {
                           ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u2247__u2556_((boolean)(((1 & 1) != 0)));
                           return;
                        }
                        ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u2247__u2556_((boolean)(((0 & 1) != 0)));
                        return;
                     }
                  } else {
                     ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u06E9__u2556_((boolean)(((1 & 1) != 0)));
                     com.spire.presentation.packages.sprhpw recoveredValue333 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u3004__u2556_();
                     com.spire.presentation.packages.sprgvx recoveredValue334 = ((com.spire.presentation.packages.sprhpw)(recoveredValue333)).spr_u224C__u00B6_();
                     if (!(recoveredValue334 != null)) {
                        java.lang.IllegalStateException recoveredValue336 = new java.lang.IllegalStateException();
                        throw recoveredValue336;
                     }
                     java.lang.String recoveredValue337 = "srgbClr";
                     com.spire.presentation.packages.sprhpw recoveredValue338 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u3004__u2556_();
                     com.spire.presentation.packages.sprgvx recoveredValue339 = ((com.spire.presentation.packages.sprhpw)(recoveredValue338)).spr_u224C__u00B6_();
                     java.lang.String recoveredValue340 = ((com.spire.presentation.packages.sprgvx)(recoveredValue339)).spr_u232D__uFEFF__u2014_();
                     boolean recoveredValue341 = ((java.lang.String)(recoveredValue337)).equals((java.lang.Object)(recoveredValue340));
                     if ((recoveredValue341 ? 1 : 0) == 0) {
                        com.spire.presentation.packages.sprhyq recoveredValue342 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u2594__u2553_();
                        com.spire.presentation.packages.sprhyq recoveredValue343 = com.spire.presentation.packages.sprhyq.spr_u2020_;
                        if (((java.lang.Object)(recoveredValue342)) == ((java.lang.Object)(recoveredValue343))) {
                           ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u222D__u2556_((boolean)(((0 & 1) != 0)));
                           com.spire.presentation.packages.spraus recoveredValue344 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u2449__u2553_();
                           com.spire.presentation.packages.spraus recoveredValue345 = com.spire.presentation.packages.spraus.spr_u2026_;
                           if (!(((java.lang.Object)(recoveredValue344)) == ((java.lang.Object)(recoveredValue345)))) {
                              ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u2247__u2556_((boolean)(((1 & 1) != 0)));
                              return;
                           }
                           ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u2247__u2556_((boolean)(((0 & 1) != 0)));
                           return;
                        } else {
                           ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u222D__u2556_((boolean)(((1 & 1) != 0)));
                           com.spire.presentation.packages.spraus recoveredValue346 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u2449__u2553_();
                           com.spire.presentation.packages.spraus recoveredValue347 = com.spire.presentation.packages.spraus.spr_u2026_;
                           if (!(((java.lang.Object)(recoveredValue346)) == ((java.lang.Object)(recoveredValue347)))) {
                              ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u2247__u2556_((boolean)(((1 & 1) != 0)));
                              return;
                           }
                           ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u2247__u2556_((boolean)(((0 & 1) != 0)));
                           return;
                        }
                     } else {
                        com.spire.presentation.packages.sprhpw recoveredValue348 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u3004__u2556_();
                        com.spire.presentation.packages.sprgvx recoveredValue349 = ((com.spire.presentation.packages.sprhpw)(recoveredValue348)).spr_u224C__u00B6_();
                        com.spire.presentation.packages.sprvzs recoveredValue350 = ((com.spire.presentation.packages.sprgvx)(recoveredValue349)).spr_u2514__u2022_();
                        com.spire.presentation.packages.sprbjv recoveredValue351 = (com.spire.presentation.packages.sprbjv)((java.lang.Object)(recoveredValue350));
                        com.spire.presentation.packages.sprbjv recoveredValue352 = recoveredValue351;
                        long recoveredValue353 = ((com.spire.presentation.packages.sprbjv)(recoveredValue351)).spr_u2157__u2555_();
                        long recoveredValue354 = (recoveredValue353 & 16777215L);
                        int recoveredValue355 = (int)(recoveredValue354);
                        int recoveredValue356 = recoveredValue355;
                        java.awt.Color recoveredValue358 = new java.awt.Color((int)(recoveredValue356), (boolean)(((1 & 1) != 0)));
                        java.awt.Color recoveredValue359 = recoveredValue358;
                        com.spire.presentation.packages.sprtzx recoveredValue367 = new com.spire.presentation.packages.sprtzx((long)(0L), (int)((((((java.awt.Color)(recoveredValue359)).getRed()) & 255))), (int)((((((java.awt.Color)(recoveredValue359)).getGreen()) & 255))), (int)((((((java.awt.Color)(recoveredValue359)).getBlue()) & 255))));
                        com.spire.presentation.packages.sprtzx recoveredValue368 = recoveredValue367;
                        ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u224C__u2584_((com.spire.presentation.packages.sprtzx)(recoveredValue368));
                        com.spire.presentation.packages.sprhyq recoveredValue369 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u2594__u2553_();
                        com.spire.presentation.packages.sprhyq recoveredValue370 = com.spire.presentation.packages.sprhyq.spr_u2020_;
                        if (((java.lang.Object)(recoveredValue369)) == ((java.lang.Object)(recoveredValue370))) {
                           ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u222D__u2556_((boolean)(((0 & 1) != 0)));
                           com.spire.presentation.packages.spraus recoveredValue371 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u2449__u2553_();
                           com.spire.presentation.packages.spraus recoveredValue372 = com.spire.presentation.packages.spraus.spr_u2026_;
                           if (!(((java.lang.Object)(recoveredValue371)) == ((java.lang.Object)(recoveredValue372)))) {
                              ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u2247__u2556_((boolean)(((1 & 1) != 0)));
                              return;
                           }
                           ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u2247__u2556_((boolean)(((0 & 1) != 0)));
                           return;
                        } else {
                           ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u222D__u2556_((boolean)(((1 & 1) != 0)));
                           com.spire.presentation.packages.spraus recoveredValue373 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u2449__u2553_();
                           com.spire.presentation.packages.spraus recoveredValue374 = com.spire.presentation.packages.spraus.spr_u2026_;
                           if (!(((java.lang.Object)(recoveredValue373)) == ((java.lang.Object)(recoveredValue374)))) {
                              ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u2247__u2556_((boolean)(((1 & 1) != 0)));
                              return;
                           }
                           ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u2247__u2556_((boolean)(((0 & 1) != 0)));
                           return;
                        }
                     }
                  }
               }
            }
         } else {
            com.spire.presentation.packages.sprxgt recoveredValue375 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u215E__u2557_();
            com.spire.presentation.packages.sprgvx recoveredValue376 = ((com.spire.presentation.packages.sprxgt)(recoveredValue375)).spr_u2581__u2553_();
            com.spire.presentation.packages.sprvzs recoveredValue377 = ((com.spire.presentation.packages.sprgvx)(recoveredValue376)).spr_u2514__u2022_();
            com.spire.presentation.packages.sproit recoveredValue378 = (com.spire.presentation.packages.sproit)((java.lang.Object)(recoveredValue377));
            com.spire.presentation.packages.sproit recoveredValue379 = recoveredValue378;
            com.spire.presentation.packages.sprtzx recoveredValue387 = new com.spire.presentation.packages.sprtzx((long)(0L), (int)((com.spire.presentation.packages.spryoy.spr_u250D__u2544_((float)((((com.spire.presentation.packages.sproit)(recoveredValue379)).spr_u2557__uFE3C_()))))), (int)((com.spire.presentation.packages.spryoy.spr_u250D__u2544_((float)((((com.spire.presentation.packages.sproit)(recoveredValue379)).spr_u2584__u2020_()))))), (int)((com.spire.presentation.packages.spryoy.spr_u250D__u2544_((float)((((com.spire.presentation.packages.sproit)(recoveredValue379)).spr_u2512__u00AC_()))))));
            com.spire.presentation.packages.sprtzx recoveredValue388 = recoveredValue387;
            ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u2527__u2584_((com.spire.presentation.packages.sprtzx)(recoveredValue388));
            com.spire.presentation.packages.sprhpw recoveredValue389 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u2535__u2556_();
            if (recoveredValue389 == null) {
               ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u201D__u2556_((boolean)(((0 & 1) != 0)));
               com.spire.presentation.packages.sprhpw recoveredValue390 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u3004__u2556_();
               if (recoveredValue390 == null) {
                  ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u06E9__u2556_((boolean)(((0 & 1) != 0)));
                  com.spire.presentation.packages.sprhyq recoveredValue391 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u2594__u2553_();
                  com.spire.presentation.packages.sprhyq recoveredValue392 = com.spire.presentation.packages.sprhyq.spr_u2020_;
                  if (((java.lang.Object)(recoveredValue391)) == ((java.lang.Object)(recoveredValue392))) {
                     ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u222D__u2556_((boolean)(((0 & 1) != 0)));
                     com.spire.presentation.packages.spraus recoveredValue393 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u2449__u2553_();
                     com.spire.presentation.packages.spraus recoveredValue394 = com.spire.presentation.packages.spraus.spr_u2026_;
                     if (!(((java.lang.Object)(recoveredValue393)) == ((java.lang.Object)(recoveredValue394)))) {
                        ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u2247__u2556_((boolean)(((1 & 1) != 0)));
                        return;
                     }
                     ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u2247__u2556_((boolean)(((0 & 1) != 0)));
                     return;
                  } else {
                     ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u222D__u2556_((boolean)(((1 & 1) != 0)));
                     com.spire.presentation.packages.spraus recoveredValue395 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u2449__u2553_();
                     com.spire.presentation.packages.spraus recoveredValue396 = com.spire.presentation.packages.spraus.spr_u2026_;
                     if (!(((java.lang.Object)(recoveredValue395)) == ((java.lang.Object)(recoveredValue396)))) {
                        ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u2247__u2556_((boolean)(((1 & 1) != 0)));
                        return;
                     }
                     ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u2247__u2556_((boolean)(((0 & 1) != 0)));
                     return;
                  }
               } else {
                  ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u06E9__u2556_((boolean)(((1 & 1) != 0)));
                  com.spire.presentation.packages.sprhpw recoveredValue397 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u3004__u2556_();
                  com.spire.presentation.packages.sprgvx recoveredValue398 = ((com.spire.presentation.packages.sprhpw)(recoveredValue397)).spr_u224C__u00B6_();
                  if (!(recoveredValue398 != null)) {
                     java.lang.IllegalStateException recoveredValue400 = new java.lang.IllegalStateException();
                     throw recoveredValue400;
                  }
                  java.lang.String recoveredValue401 = "srgbClr";
                  com.spire.presentation.packages.sprhpw recoveredValue402 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u3004__u2556_();
                  com.spire.presentation.packages.sprgvx recoveredValue403 = ((com.spire.presentation.packages.sprhpw)(recoveredValue402)).spr_u224C__u00B6_();
                  java.lang.String recoveredValue404 = ((com.spire.presentation.packages.sprgvx)(recoveredValue403)).spr_u232D__uFEFF__u2014_();
                  boolean recoveredValue405 = ((java.lang.String)(recoveredValue401)).equals((java.lang.Object)(recoveredValue404));
                  if ((recoveredValue405 ? 1 : 0) == 0) {
                     com.spire.presentation.packages.sprhyq recoveredValue406 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u2594__u2553_();
                     com.spire.presentation.packages.sprhyq recoveredValue407 = com.spire.presentation.packages.sprhyq.spr_u2020_;
                     if (((java.lang.Object)(recoveredValue406)) == ((java.lang.Object)(recoveredValue407))) {
                        ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u222D__u2556_((boolean)(((0 & 1) != 0)));
                        com.spire.presentation.packages.spraus recoveredValue408 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u2449__u2553_();
                        com.spire.presentation.packages.spraus recoveredValue409 = com.spire.presentation.packages.spraus.spr_u2026_;
                        if (!(((java.lang.Object)(recoveredValue408)) == ((java.lang.Object)(recoveredValue409)))) {
                           ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u2247__u2556_((boolean)(((1 & 1) != 0)));
                           return;
                        }
                        ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u2247__u2556_((boolean)(((0 & 1) != 0)));
                        return;
                     } else {
                        ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u222D__u2556_((boolean)(((1 & 1) != 0)));
                        com.spire.presentation.packages.spraus recoveredValue410 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u2449__u2553_();
                        com.spire.presentation.packages.spraus recoveredValue411 = com.spire.presentation.packages.spraus.spr_u2026_;
                        if (!(((java.lang.Object)(recoveredValue410)) == ((java.lang.Object)(recoveredValue411)))) {
                           ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u2247__u2556_((boolean)(((1 & 1) != 0)));
                           return;
                        }
                        ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u2247__u2556_((boolean)(((0 & 1) != 0)));
                        return;
                     }
                  } else {
                     com.spire.presentation.packages.sprhpw recoveredValue412 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u3004__u2556_();
                     com.spire.presentation.packages.sprgvx recoveredValue413 = ((com.spire.presentation.packages.sprhpw)(recoveredValue412)).spr_u224C__u00B6_();
                     com.spire.presentation.packages.sprvzs recoveredValue414 = ((com.spire.presentation.packages.sprgvx)(recoveredValue413)).spr_u2514__u2022_();
                     com.spire.presentation.packages.sprbjv recoveredValue415 = (com.spire.presentation.packages.sprbjv)((java.lang.Object)(recoveredValue414));
                     com.spire.presentation.packages.sprbjv recoveredValue416 = recoveredValue415;
                     long recoveredValue417 = ((com.spire.presentation.packages.sprbjv)(recoveredValue415)).spr_u2157__u2555_();
                     long recoveredValue418 = (recoveredValue417 & 16777215L);
                     int recoveredValue419 = (int)(recoveredValue418);
                     int recoveredValue420 = recoveredValue419;
                     java.awt.Color recoveredValue422 = new java.awt.Color((int)(recoveredValue420), (boolean)(((1 & 1) != 0)));
                     java.awt.Color recoveredValue423 = recoveredValue422;
                     com.spire.presentation.packages.sprtzx recoveredValue431 = new com.spire.presentation.packages.sprtzx((long)(0L), (int)((((((java.awt.Color)(recoveredValue423)).getRed()) & 255))), (int)((((((java.awt.Color)(recoveredValue423)).getGreen()) & 255))), (int)((((((java.awt.Color)(recoveredValue423)).getBlue()) & 255))));
                     com.spire.presentation.packages.sprtzx recoveredValue432 = recoveredValue431;
                     ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u224C__u2584_((com.spire.presentation.packages.sprtzx)(recoveredValue432));
                     com.spire.presentation.packages.sprhyq recoveredValue433 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u2594__u2553_();
                     com.spire.presentation.packages.sprhyq recoveredValue434 = com.spire.presentation.packages.sprhyq.spr_u2020_;
                     if (((java.lang.Object)(recoveredValue433)) == ((java.lang.Object)(recoveredValue434))) {
                        ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u222D__u2556_((boolean)(((0 & 1) != 0)));
                        com.spire.presentation.packages.spraus recoveredValue435 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u2449__u2553_();
                        com.spire.presentation.packages.spraus recoveredValue436 = com.spire.presentation.packages.spraus.spr_u2026_;
                        if (!(((java.lang.Object)(recoveredValue435)) == ((java.lang.Object)(recoveredValue436)))) {
                           ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u2247__u2556_((boolean)(((1 & 1) != 0)));
                           return;
                        }
                        ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u2247__u2556_((boolean)(((0 & 1) != 0)));
                        return;
                     } else {
                        ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u222D__u2556_((boolean)(((1 & 1) != 0)));
                        com.spire.presentation.packages.spraus recoveredValue437 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u2449__u2553_();
                        com.spire.presentation.packages.spraus recoveredValue438 = com.spire.presentation.packages.spraus.spr_u2026_;
                        if (!(((java.lang.Object)(recoveredValue437)) == ((java.lang.Object)(recoveredValue438)))) {
                           ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u2247__u2556_((boolean)(((1 & 1) != 0)));
                           return;
                        }
                        ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u2247__u2556_((boolean)(((0 & 1) != 0)));
                        return;
                     }
                  }
               }
            } else {
               ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u201D__u2556_((boolean)(((1 & 1) != 0)));
               com.spire.presentation.packages.sprhpw recoveredValue439 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u2535__u2556_();
               com.spire.presentation.packages.sprgvx recoveredValue440 = ((com.spire.presentation.packages.sprhpw)(recoveredValue439)).spr_u224C__u00B6_();
               if (!(recoveredValue440 != null)) {
                  java.lang.IllegalStateException recoveredValue442 = new java.lang.IllegalStateException();
                  throw recoveredValue442;
               }
               java.lang.String recoveredValue443 = "rgbColor";
               com.spire.presentation.packages.sprhpw recoveredValue444 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u2535__u2556_();
               com.spire.presentation.packages.sprgvx recoveredValue445 = ((com.spire.presentation.packages.sprhpw)(recoveredValue444)).spr_u224C__u00B6_();
               java.lang.String recoveredValue446 = ((com.spire.presentation.packages.sprgvx)(recoveredValue445)).spr_u232D__uFEFF__u2014_();
               boolean recoveredValue447 = ((java.lang.String)(recoveredValue443)).equals((java.lang.Object)(recoveredValue446));
               if ((recoveredValue447 ? 1 : 0) == 0) {
                  com.spire.presentation.packages.sprhpw recoveredValue448 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u3004__u2556_();
                  if (recoveredValue448 == null) {
                     ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u06E9__u2556_((boolean)(((0 & 1) != 0)));
                     com.spire.presentation.packages.sprhyq recoveredValue449 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u2594__u2553_();
                     com.spire.presentation.packages.sprhyq recoveredValue450 = com.spire.presentation.packages.sprhyq.spr_u2020_;
                     if (((java.lang.Object)(recoveredValue449)) == ((java.lang.Object)(recoveredValue450))) {
                        ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u222D__u2556_((boolean)(((0 & 1) != 0)));
                        com.spire.presentation.packages.spraus recoveredValue451 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u2449__u2553_();
                        com.spire.presentation.packages.spraus recoveredValue452 = com.spire.presentation.packages.spraus.spr_u2026_;
                        if (!(((java.lang.Object)(recoveredValue451)) == ((java.lang.Object)(recoveredValue452)))) {
                           ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u2247__u2556_((boolean)(((1 & 1) != 0)));
                           return;
                        }
                        ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u2247__u2556_((boolean)(((0 & 1) != 0)));
                        return;
                     } else {
                        ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u222D__u2556_((boolean)(((1 & 1) != 0)));
                        com.spire.presentation.packages.spraus recoveredValue453 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u2449__u2553_();
                        com.spire.presentation.packages.spraus recoveredValue454 = com.spire.presentation.packages.spraus.spr_u2026_;
                        if (!(((java.lang.Object)(recoveredValue453)) == ((java.lang.Object)(recoveredValue454)))) {
                           ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u2247__u2556_((boolean)(((1 & 1) != 0)));
                           return;
                        }
                        ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u2247__u2556_((boolean)(((0 & 1) != 0)));
                        return;
                     }
                  } else {
                     ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u06E9__u2556_((boolean)(((1 & 1) != 0)));
                     com.spire.presentation.packages.sprhpw recoveredValue455 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u3004__u2556_();
                     com.spire.presentation.packages.sprgvx recoveredValue456 = ((com.spire.presentation.packages.sprhpw)(recoveredValue455)).spr_u224C__u00B6_();
                     if (!(recoveredValue456 != null)) {
                        java.lang.IllegalStateException recoveredValue458 = new java.lang.IllegalStateException();
                        throw recoveredValue458;
                     }
                     java.lang.String recoveredValue459 = "srgbClr";
                     com.spire.presentation.packages.sprhpw recoveredValue460 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u3004__u2556_();
                     com.spire.presentation.packages.sprgvx recoveredValue461 = ((com.spire.presentation.packages.sprhpw)(recoveredValue460)).spr_u224C__u00B6_();
                     java.lang.String recoveredValue462 = ((com.spire.presentation.packages.sprgvx)(recoveredValue461)).spr_u232D__uFEFF__u2014_();
                     boolean recoveredValue463 = ((java.lang.String)(recoveredValue459)).equals((java.lang.Object)(recoveredValue462));
                     if ((recoveredValue463 ? 1 : 0) == 0) {
                        com.spire.presentation.packages.sprhyq recoveredValue464 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u2594__u2553_();
                        com.spire.presentation.packages.sprhyq recoveredValue465 = com.spire.presentation.packages.sprhyq.spr_u2020_;
                        if (((java.lang.Object)(recoveredValue464)) == ((java.lang.Object)(recoveredValue465))) {
                           ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u222D__u2556_((boolean)(((0 & 1) != 0)));
                           com.spire.presentation.packages.spraus recoveredValue466 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u2449__u2553_();
                           com.spire.presentation.packages.spraus recoveredValue467 = com.spire.presentation.packages.spraus.spr_u2026_;
                           if (!(((java.lang.Object)(recoveredValue466)) == ((java.lang.Object)(recoveredValue467)))) {
                              ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u2247__u2556_((boolean)(((1 & 1) != 0)));
                              return;
                           }
                           ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u2247__u2556_((boolean)(((0 & 1) != 0)));
                           return;
                        } else {
                           ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u222D__u2556_((boolean)(((1 & 1) != 0)));
                           com.spire.presentation.packages.spraus recoveredValue468 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u2449__u2553_();
                           com.spire.presentation.packages.spraus recoveredValue469 = com.spire.presentation.packages.spraus.spr_u2026_;
                           if (!(((java.lang.Object)(recoveredValue468)) == ((java.lang.Object)(recoveredValue469)))) {
                              ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u2247__u2556_((boolean)(((1 & 1) != 0)));
                              return;
                           }
                           ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u2247__u2556_((boolean)(((0 & 1) != 0)));
                           return;
                        }
                     } else {
                        com.spire.presentation.packages.sprhpw recoveredValue470 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u3004__u2556_();
                        com.spire.presentation.packages.sprgvx recoveredValue471 = ((com.spire.presentation.packages.sprhpw)(recoveredValue470)).spr_u224C__u00B6_();
                        com.spire.presentation.packages.sprvzs recoveredValue472 = ((com.spire.presentation.packages.sprgvx)(recoveredValue471)).spr_u2514__u2022_();
                        com.spire.presentation.packages.sprbjv recoveredValue473 = (com.spire.presentation.packages.sprbjv)((java.lang.Object)(recoveredValue472));
                        com.spire.presentation.packages.sprbjv recoveredValue474 = recoveredValue473;
                        long recoveredValue475 = ((com.spire.presentation.packages.sprbjv)(recoveredValue473)).spr_u2157__u2555_();
                        long recoveredValue476 = (recoveredValue475 & 16777215L);
                        int recoveredValue477 = (int)(recoveredValue476);
                        int recoveredValue478 = recoveredValue477;
                        java.awt.Color recoveredValue480 = new java.awt.Color((int)(recoveredValue478), (boolean)(((1 & 1) != 0)));
                        java.awt.Color recoveredValue481 = recoveredValue480;
                        com.spire.presentation.packages.sprtzx recoveredValue489 = new com.spire.presentation.packages.sprtzx((long)(0L), (int)((((((java.awt.Color)(recoveredValue481)).getRed()) & 255))), (int)((((((java.awt.Color)(recoveredValue481)).getGreen()) & 255))), (int)((((((java.awt.Color)(recoveredValue481)).getBlue()) & 255))));
                        com.spire.presentation.packages.sprtzx recoveredValue490 = recoveredValue489;
                        ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u224C__u2584_((com.spire.presentation.packages.sprtzx)(recoveredValue490));
                        com.spire.presentation.packages.sprhyq recoveredValue491 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u2594__u2553_();
                        com.spire.presentation.packages.sprhyq recoveredValue492 = com.spire.presentation.packages.sprhyq.spr_u2020_;
                        if (((java.lang.Object)(recoveredValue491)) == ((java.lang.Object)(recoveredValue492))) {
                           ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u222D__u2556_((boolean)(((0 & 1) != 0)));
                           com.spire.presentation.packages.spraus recoveredValue493 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u2449__u2553_();
                           com.spire.presentation.packages.spraus recoveredValue494 = com.spire.presentation.packages.spraus.spr_u2026_;
                           if (!(((java.lang.Object)(recoveredValue493)) == ((java.lang.Object)(recoveredValue494)))) {
                              ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u2247__u2556_((boolean)(((1 & 1) != 0)));
                              return;
                           }
                           ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u2247__u2556_((boolean)(((0 & 1) != 0)));
                           return;
                        } else {
                           ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u222D__u2556_((boolean)(((1 & 1) != 0)));
                           com.spire.presentation.packages.spraus recoveredValue495 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u2449__u2553_();
                           com.spire.presentation.packages.spraus recoveredValue496 = com.spire.presentation.packages.spraus.spr_u2026_;
                           if (!(((java.lang.Object)(recoveredValue495)) == ((java.lang.Object)(recoveredValue496)))) {
                              ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u2247__u2556_((boolean)(((1 & 1) != 0)));
                              return;
                           }
                           ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u2247__u2556_((boolean)(((0 & 1) != 0)));
                           return;
                        }
                     }
                  }
               } else {
                  com.spire.presentation.packages.sprhpw recoveredValue497 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u2535__u2556_();
                  com.spire.presentation.packages.sprgvx recoveredValue498 = ((com.spire.presentation.packages.sprhpw)(recoveredValue497)).spr_u224C__u00B6_();
                  com.spire.presentation.packages.sprvzs recoveredValue499 = ((com.spire.presentation.packages.sprgvx)(recoveredValue498)).spr_u2514__u2022_();
                  com.spire.presentation.packages.sprbjv recoveredValue500 = (com.spire.presentation.packages.sprbjv)((java.lang.Object)(recoveredValue499));
                  com.spire.presentation.packages.sprbjv recoveredValue501 = recoveredValue500;
                  long recoveredValue502 = ((com.spire.presentation.packages.sprbjv)(recoveredValue500)).spr_u2157__u2555_();
                  long recoveredValue503 = (recoveredValue502 & 16777215L);
                  int recoveredValue504 = (int)(recoveredValue503);
                  int recoveredValue505 = recoveredValue504;
                  java.awt.Color recoveredValue507 = new java.awt.Color((int)(recoveredValue505), (boolean)(((1 & 1) != 0)));
                  java.awt.Color recoveredValue508 = recoveredValue507;
                  com.spire.presentation.packages.sprtzx recoveredValue516 = new com.spire.presentation.packages.sprtzx((long)(0L), (int)((((((java.awt.Color)(recoveredValue508)).getRed()) & 255))), (int)((((((java.awt.Color)(recoveredValue508)).getGreen()) & 255))), (int)((((((java.awt.Color)(recoveredValue508)).getBlue()) & 255))));
                  com.spire.presentation.packages.sprtzx recoveredValue517 = recoveredValue516;
                  ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u252F__u2585_((com.spire.presentation.packages.sprtzx)(recoveredValue517));
                  com.spire.presentation.packages.sprhpw recoveredValue518 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u3004__u2556_();
                  if (recoveredValue518 == null) {
                     ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u06E9__u2556_((boolean)(((0 & 1) != 0)));
                     com.spire.presentation.packages.sprhyq recoveredValue519 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u2594__u2553_();
                     com.spire.presentation.packages.sprhyq recoveredValue520 = com.spire.presentation.packages.sprhyq.spr_u2020_;
                     if (((java.lang.Object)(recoveredValue519)) == ((java.lang.Object)(recoveredValue520))) {
                        ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u222D__u2556_((boolean)(((0 & 1) != 0)));
                        com.spire.presentation.packages.spraus recoveredValue521 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u2449__u2553_();
                        com.spire.presentation.packages.spraus recoveredValue522 = com.spire.presentation.packages.spraus.spr_u2026_;
                        if (!(((java.lang.Object)(recoveredValue521)) == ((java.lang.Object)(recoveredValue522)))) {
                           ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u2247__u2556_((boolean)(((1 & 1) != 0)));
                           return;
                        }
                        ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u2247__u2556_((boolean)(((0 & 1) != 0)));
                        return;
                     } else {
                        ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u222D__u2556_((boolean)(((1 & 1) != 0)));
                        com.spire.presentation.packages.spraus recoveredValue523 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u2449__u2553_();
                        com.spire.presentation.packages.spraus recoveredValue524 = com.spire.presentation.packages.spraus.spr_u2026_;
                        if (!(((java.lang.Object)(recoveredValue523)) == ((java.lang.Object)(recoveredValue524)))) {
                           ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u2247__u2556_((boolean)(((1 & 1) != 0)));
                           return;
                        }
                        ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u2247__u2556_((boolean)(((0 & 1) != 0)));
                        return;
                     }
                  } else {
                     ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u06E9__u2556_((boolean)(((1 & 1) != 0)));
                     com.spire.presentation.packages.sprhpw recoveredValue525 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u3004__u2556_();
                     com.spire.presentation.packages.sprgvx recoveredValue526 = ((com.spire.presentation.packages.sprhpw)(recoveredValue525)).spr_u224C__u00B6_();
                     if (!(recoveredValue526 != null)) {
                        java.lang.IllegalStateException recoveredValue528 = new java.lang.IllegalStateException();
                        throw recoveredValue528;
                     }
                     java.lang.String recoveredValue529 = "srgbClr";
                     com.spire.presentation.packages.sprhpw recoveredValue530 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u3004__u2556_();
                     com.spire.presentation.packages.sprgvx recoveredValue531 = ((com.spire.presentation.packages.sprhpw)(recoveredValue530)).spr_u224C__u00B6_();
                     java.lang.String recoveredValue532 = ((com.spire.presentation.packages.sprgvx)(recoveredValue531)).spr_u232D__uFEFF__u2014_();
                     boolean recoveredValue533 = ((java.lang.String)(recoveredValue529)).equals((java.lang.Object)(recoveredValue532));
                     if ((recoveredValue533 ? 1 : 0) == 0) {
                        com.spire.presentation.packages.sprhyq recoveredValue534 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u2594__u2553_();
                        com.spire.presentation.packages.sprhyq recoveredValue535 = com.spire.presentation.packages.sprhyq.spr_u2020_;
                        if (((java.lang.Object)(recoveredValue534)) == ((java.lang.Object)(recoveredValue535))) {
                           ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u222D__u2556_((boolean)(((0 & 1) != 0)));
                           com.spire.presentation.packages.spraus recoveredValue536 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u2449__u2553_();
                           com.spire.presentation.packages.spraus recoveredValue537 = com.spire.presentation.packages.spraus.spr_u2026_;
                           if (!(((java.lang.Object)(recoveredValue536)) == ((java.lang.Object)(recoveredValue537)))) {
                              ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u2247__u2556_((boolean)(((1 & 1) != 0)));
                              return;
                           }
                           ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u2247__u2556_((boolean)(((0 & 1) != 0)));
                           return;
                        } else {
                           ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u222D__u2556_((boolean)(((1 & 1) != 0)));
                           com.spire.presentation.packages.spraus recoveredValue538 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u2449__u2553_();
                           com.spire.presentation.packages.spraus recoveredValue539 = com.spire.presentation.packages.spraus.spr_u2026_;
                           if (!(((java.lang.Object)(recoveredValue538)) == ((java.lang.Object)(recoveredValue539)))) {
                              ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u2247__u2556_((boolean)(((1 & 1) != 0)));
                              return;
                           }
                           ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u2247__u2556_((boolean)(((0 & 1) != 0)));
                           return;
                        }
                     } else {
                        com.spire.presentation.packages.sprhpw recoveredValue540 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u3004__u2556_();
                        com.spire.presentation.packages.sprgvx recoveredValue541 = ((com.spire.presentation.packages.sprhpw)(recoveredValue540)).spr_u224C__u00B6_();
                        com.spire.presentation.packages.sprvzs recoveredValue542 = ((com.spire.presentation.packages.sprgvx)(recoveredValue541)).spr_u2514__u2022_();
                        com.spire.presentation.packages.sprbjv recoveredValue543 = (com.spire.presentation.packages.sprbjv)((java.lang.Object)(recoveredValue542));
                        com.spire.presentation.packages.sprbjv recoveredValue544 = recoveredValue543;
                        long recoveredValue545 = ((com.spire.presentation.packages.sprbjv)(recoveredValue543)).spr_u2157__u2555_();
                        long recoveredValue546 = (recoveredValue545 & 16777215L);
                        int recoveredValue547 = (int)(recoveredValue546);
                        int recoveredValue548 = recoveredValue547;
                        java.awt.Color recoveredValue550 = new java.awt.Color((int)(recoveredValue548), (boolean)(((1 & 1) != 0)));
                        java.awt.Color recoveredValue551 = recoveredValue550;
                        com.spire.presentation.packages.sprtzx recoveredValue559 = new com.spire.presentation.packages.sprtzx((long)(0L), (int)((((((java.awt.Color)(recoveredValue551)).getRed()) & 255))), (int)((((((java.awt.Color)(recoveredValue551)).getGreen()) & 255))), (int)((((((java.awt.Color)(recoveredValue551)).getBlue()) & 255))));
                        com.spire.presentation.packages.sprtzx recoveredValue560 = recoveredValue559;
                        ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u224C__u2584_((com.spire.presentation.packages.sprtzx)(recoveredValue560));
                        com.spire.presentation.packages.sprhyq recoveredValue561 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u2594__u2553_();
                        com.spire.presentation.packages.sprhyq recoveredValue562 = com.spire.presentation.packages.sprhyq.spr_u2020_;
                        if (((java.lang.Object)(recoveredValue561)) == ((java.lang.Object)(recoveredValue562))) {
                           ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u222D__u2556_((boolean)(((0 & 1) != 0)));
                           com.spire.presentation.packages.spraus recoveredValue563 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u2449__u2553_();
                           com.spire.presentation.packages.spraus recoveredValue564 = com.spire.presentation.packages.spraus.spr_u2026_;
                           if (!(((java.lang.Object)(recoveredValue563)) == ((java.lang.Object)(recoveredValue564)))) {
                              ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u2247__u2556_((boolean)(((1 & 1) != 0)));
                              return;
                           }
                           ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u2247__u2556_((boolean)(((0 & 1) != 0)));
                           return;
                        } else {
                           ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u222D__u2556_((boolean)(((1 & 1) != 0)));
                           com.spire.presentation.packages.spraus recoveredValue565 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u2449__u2553_();
                           com.spire.presentation.packages.spraus recoveredValue566 = com.spire.presentation.packages.spraus.spr_u2026_;
                           if (!(((java.lang.Object)(recoveredValue565)) == ((java.lang.Object)(recoveredValue566)))) {
                              ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u2247__u2556_((boolean)(((1 & 1) != 0)));
                              return;
                           }
                           ((com.spire.presentation.packages.sprqyx)(recoveredValue6)).spr_u2247__u2556_((boolean)(((0 & 1) != 0)));
                           return;
                        }
                     }
                  }
               }
            }
         }
      }
   }


   public sprxqy() {
      super();
      return;
   }

   private static void spr_u2540__u258E_(com.spire.presentation.packages.sprqmt arg0, com.spire.presentation.packages.sprzgy arg1, com.spire.presentation.packages.spryvx arg2) {
      if (!(arg0 != null)) {
         java.lang.NullPointerException recoveredValue1 = new java.lang.NullPointerException();
         throw recoveredValue1;
      }
      if (!(arg1 != null)) {
         java.lang.NullPointerException recoveredValue3 = new java.lang.NullPointerException();
         throw recoveredValue3;
      }
      com.spire.presentation.packages.sprybt recoveredValue4 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u322D__u20DF__u2555_();
      com.spire.presentation.packages.sprybt recoveredValue5 = recoveredValue4;
      com.spire.presentation.packages.sprtxx recoveredValue7 = new com.spire.presentation.packages.sprtxx();
      com.spire.presentation.packages.sprtxx recoveredValue8 = recoveredValue7;
      com.spire.presentation.packages.sprvrx recoveredValue9 = ((com.spire.presentation.packages.sprzgy)(arg1)).spr_u251F__u2556_();
      boolean recoveredValue10 = ((com.spire.presentation.packages.sprvrx)(recoveredValue9)).add((java.lang.Object)(recoveredValue8));
      com.spire.presentation.packages.sprejy.spr_u00A9__u258F_((com.spire.presentation.packages.sprybt)(recoveredValue5), (com.spire.presentation.packages.sprtxx)(recoveredValue8));
      com.spire.presentation.packages.sprejy.spr_u2581__u258E_((com.spire.presentation.packages.sprybt)(recoveredValue5), (com.spire.presentation.packages.sprtxx)(recoveredValue8));
      com.spire.presentation.packages.sprycy recoveredValue12 = new com.spire.presentation.packages.sprycy();
      com.spire.presentation.packages.sprycy recoveredValue13 = recoveredValue12;
      com.spire.presentation.packages.sprhyq recoveredValue14 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u2594__u2553_();
      com.spire.presentation.packages.sprhyq recoveredValue15 = com.spire.presentation.packages.sprhyq.spr_u2020_;
      if (((java.lang.Object)(recoveredValue14)) == ((java.lang.Object)(recoveredValue15))) {
         com.spire.presentation.packages.spraus recoveredValue16 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u2449__u2553_();
         com.spire.presentation.packages.spraus recoveredValue17 = com.spire.presentation.packages.spraus.spr_u2026_;
         if (((java.lang.Object)(recoveredValue16)) == ((java.lang.Object)(recoveredValue17))) {
            com.spire.presentation.packages.sprvrx recoveredValue18 = ((com.spire.presentation.packages.sprycy)(recoveredValue13)).spr_u251F__u2556_();
            int recoveredValue19 = ((com.spire.presentation.packages.sprvrx)(recoveredValue18)).size();
            joinrecoveredValue20: {
      if (recoveredValue19 <= 0) {
               
               break joinrecoveredValue20;
            } else {
               com.spire.presentation.packages.sprvrx recoveredValue22 = ((com.spire.presentation.packages.sprtxx)(recoveredValue8)).spr_u251F__u2556_();
               boolean recoveredValue23 = ((com.spire.presentation.packages.sprvrx)(recoveredValue22)).add((java.lang.Object)(recoveredValue13));
               
               break joinrecoveredValue20;
            }
            }
            com.spire.presentation.packages.sprvet recoveredValue25 = ((com.spire.presentation.packages.sprybt)(recoveredValue5)).spr_u2579__u2554_();
            com.spire.presentation.packages.sprony.spr_u2557__u258C_((com.spire.presentation.packages.sprvet)(recoveredValue25), (com.spire.presentation.packages.sprtxx)(recoveredValue8), (com.spire.presentation.packages.spryvx)(arg2));
            return;
         } else {
            com.spire.presentation.packages.sprqyx recoveredValue26 = ((com.spire.presentation.packages.sprzgy)(arg1)).spr_u2530__u2584_();
            boolean recoveredValue27 = ((com.spire.presentation.packages.sprqyx)(recoveredValue26)).spr_u2504__u2556_();
            if (!((recoveredValue27 ? 1 : 0) != 0)) {
               java.lang.IllegalStateException recoveredValue29 = new java.lang.IllegalStateException();
               throw recoveredValue29;
            }
            com.spire.presentation.packages.spraus recoveredValue31;
            com.spire.presentation.packages.spraus recoveredValue32;
            int recoveredValue36;
            com.spire.presentation.packages.sprdiy recoveredValue37 = new com.spire.presentation.packages.sprdiy((switch (0) { default -> {
               recoveredValue31 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u2449__u2553_();
               recoveredValue32 = com.spire.presentation.packages.spraus.spr_u2018_;
               joinrecoveredValue33: {
      if (((java.lang.Object)(recoveredValue31)) != ((java.lang.Object)(recoveredValue32))) {
               recoveredValue36 = (int)(1);
               break joinrecoveredValue33;
            } else {
               recoveredValue36 = (int)(0);
               break joinrecoveredValue33;
            }
            }
               yield (int)(recoveredValue36);
            } }));
            com.spire.presentation.packages.sprdiy recoveredValue38 = recoveredValue37;
            com.spire.presentation.packages.sprvrx recoveredValue39 = ((com.spire.presentation.packages.sprycy)(recoveredValue13)).spr_u251F__u2556_();
            boolean recoveredValue40 = ((com.spire.presentation.packages.sprvrx)(recoveredValue39)).add((java.lang.Object)(recoveredValue38));
            com.spire.presentation.packages.sprvrx recoveredValue41 = ((com.spire.presentation.packages.sprycy)(recoveredValue13)).spr_u251F__u2556_();
            int recoveredValue42 = ((com.spire.presentation.packages.sprvrx)(recoveredValue41)).size();
            joinrecoveredValue43: {
      if (recoveredValue42 <= 0) {
               
               break joinrecoveredValue43;
            } else {
               com.spire.presentation.packages.sprvrx recoveredValue45 = ((com.spire.presentation.packages.sprtxx)(recoveredValue8)).spr_u251F__u2556_();
               boolean recoveredValue46 = ((com.spire.presentation.packages.sprvrx)(recoveredValue45)).add((java.lang.Object)(recoveredValue13));
               
               break joinrecoveredValue43;
            }
            }
            com.spire.presentation.packages.sprvet recoveredValue48 = ((com.spire.presentation.packages.sprybt)(recoveredValue5)).spr_u2579__u2554_();
            com.spire.presentation.packages.sprony.spr_u2557__u258C_((com.spire.presentation.packages.sprvet)(recoveredValue48), (com.spire.presentation.packages.sprtxx)(recoveredValue8), (com.spire.presentation.packages.spryvx)(arg2));
            return;
         }
      } else {
         com.spire.presentation.packages.sprqyx recoveredValue49 = ((com.spire.presentation.packages.sprzgy)(arg1)).spr_u2530__u2584_();
         boolean recoveredValue50 = ((com.spire.presentation.packages.sprqyx)(recoveredValue49)).spr_uFEFF__u2014__u2555_();
         if (!((recoveredValue50 ? 1 : 0) != 0)) {
            java.lang.IllegalStateException recoveredValue52 = new java.lang.IllegalStateException();
            throw recoveredValue52;
         }
         com.spire.presentation.packages.sprhyq recoveredValue54;
         com.spire.presentation.packages.sprhyq recoveredValue55;
         int recoveredValue59;
         com.spire.presentation.packages.sprdiy recoveredValue60 = new com.spire.presentation.packages.sprdiy((switch (0) { default -> {
            recoveredValue54 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u2594__u2553_();
            recoveredValue55 = com.spire.presentation.packages.sprhyq.spr_u2018_;
            joinrecoveredValue56: {
   if (((java.lang.Object)(recoveredValue54)) != ((java.lang.Object)(recoveredValue55))) {
            recoveredValue59 = (int)(1);
            break joinrecoveredValue56;
         } else {
            recoveredValue59 = (int)(0);
            break joinrecoveredValue56;
         }
         }
            yield (int)(recoveredValue59);
         } }));
         com.spire.presentation.packages.sprdiy recoveredValue61 = recoveredValue60;
         com.spire.presentation.packages.sprvrx recoveredValue62 = ((com.spire.presentation.packages.sprycy)(recoveredValue13)).spr_u251F__u2556_();
         boolean recoveredValue63 = ((com.spire.presentation.packages.sprvrx)(recoveredValue62)).add((java.lang.Object)(recoveredValue61));
         com.spire.presentation.packages.spraus recoveredValue64 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u2449__u2553_();
         com.spire.presentation.packages.spraus recoveredValue65 = com.spire.presentation.packages.spraus.spr_u2026_;
         if (((java.lang.Object)(recoveredValue64)) == ((java.lang.Object)(recoveredValue65))) {
            com.spire.presentation.packages.sprvrx recoveredValue66 = ((com.spire.presentation.packages.sprycy)(recoveredValue13)).spr_u251F__u2556_();
            int recoveredValue67 = ((com.spire.presentation.packages.sprvrx)(recoveredValue66)).size();
            joinrecoveredValue68: {
      if (recoveredValue67 <= 0) {
               
               break joinrecoveredValue68;
            } else {
               com.spire.presentation.packages.sprvrx recoveredValue70 = ((com.spire.presentation.packages.sprtxx)(recoveredValue8)).spr_u251F__u2556_();
               boolean recoveredValue71 = ((com.spire.presentation.packages.sprvrx)(recoveredValue70)).add((java.lang.Object)(recoveredValue13));
               
               break joinrecoveredValue68;
            }
            }
            com.spire.presentation.packages.sprvet recoveredValue73 = ((com.spire.presentation.packages.sprybt)(recoveredValue5)).spr_u2579__u2554_();
            com.spire.presentation.packages.sprony.spr_u2557__u258C_((com.spire.presentation.packages.sprvet)(recoveredValue73), (com.spire.presentation.packages.sprtxx)(recoveredValue8), (com.spire.presentation.packages.spryvx)(arg2));
            return;
         } else {
            com.spire.presentation.packages.sprqyx recoveredValue74 = ((com.spire.presentation.packages.sprzgy)(arg1)).spr_u2530__u2584_();
            boolean recoveredValue75 = ((com.spire.presentation.packages.sprqyx)(recoveredValue74)).spr_u2504__u2556_();
            if (!((recoveredValue75 ? 1 : 0) != 0)) {
               java.lang.IllegalStateException recoveredValue77 = new java.lang.IllegalStateException();
               throw recoveredValue77;
            }
            com.spire.presentation.packages.spraus recoveredValue79;
            com.spire.presentation.packages.spraus recoveredValue80;
            int recoveredValue84;
            com.spire.presentation.packages.sprdiy recoveredValue85 = new com.spire.presentation.packages.sprdiy((switch (0) { default -> {
               recoveredValue79 = ((com.spire.presentation.packages.sprqmt)(arg0)).spr_u2449__u2553_();
               recoveredValue80 = com.spire.presentation.packages.spraus.spr_u2018_;
               joinrecoveredValue81: {
      if (((java.lang.Object)(recoveredValue79)) != ((java.lang.Object)(recoveredValue80))) {
               recoveredValue84 = (int)(1);
               break joinrecoveredValue81;
            } else {
               recoveredValue84 = (int)(0);
               break joinrecoveredValue81;
            }
            }
               yield (int)(recoveredValue84);
            } }));
            com.spire.presentation.packages.sprdiy recoveredValue86 = recoveredValue85;
            com.spire.presentation.packages.sprvrx recoveredValue87 = ((com.spire.presentation.packages.sprycy)(recoveredValue13)).spr_u251F__u2556_();
            boolean recoveredValue88 = ((com.spire.presentation.packages.sprvrx)(recoveredValue87)).add((java.lang.Object)(recoveredValue86));
            com.spire.presentation.packages.sprvrx recoveredValue89 = ((com.spire.presentation.packages.sprycy)(recoveredValue13)).spr_u251F__u2556_();
            int recoveredValue90 = ((com.spire.presentation.packages.sprvrx)(recoveredValue89)).size();
            joinrecoveredValue91: {
      if (recoveredValue90 <= 0) {
               
               break joinrecoveredValue91;
            } else {
               com.spire.presentation.packages.sprvrx recoveredValue93 = ((com.spire.presentation.packages.sprtxx)(recoveredValue8)).spr_u251F__u2556_();
               boolean recoveredValue94 = ((com.spire.presentation.packages.sprvrx)(recoveredValue93)).add((java.lang.Object)(recoveredValue13));
               
               break joinrecoveredValue91;
            }
            }
            com.spire.presentation.packages.sprvet recoveredValue96 = ((com.spire.presentation.packages.sprybt)(recoveredValue5)).spr_u2579__u2554_();
            com.spire.presentation.packages.sprony.spr_u2557__u258C_((com.spire.presentation.packages.sprvet)(recoveredValue96), (com.spire.presentation.packages.sprtxx)(recoveredValue8), (com.spire.presentation.packages.spryvx)(arg2));
            return;
         }
      }
   }
}
