package com.spire.presentation.packages;

@sprtea
public class sprmxn {
   private sprkzn spr_u2031_;

   @sprtea
   public void spr_u2508__u2511_(com.spire.presentation.packages.sprthn arg0) {
      com.spire.presentation.packages.sprwbp recoveredValue0 = ((com.spire.presentation.packages.sprthn)(arg0)).spr_u224C__u00B6_();
      boolean recoveredValue1 = ((com.spire.presentation.packages.sprwbp)(recoveredValue0)).spr_u250A__u2013_();
      if ((recoveredValue1 ? 1 : 0) == 0) {
         com.spire.presentation.packages.sprpon[] recoveredValue2 = ((com.spire.presentation.packages.sprthn)(arg0)).spr_u252B__u250B_();
         com.spire.presentation.packages.sprpon[] recoveredValue3 = recoveredValue2;
         if (recoveredValue2 == null) {
            this.spr_u2533__u2507_((com.spire.presentation.packages.sprthn)(arg0));
            return;
         } else {
            this.spr_u21AE__u2511_((com.spire.presentation.packages.sprthn)(arg0), (com.spire.presentation.packages.sprpon[])(recoveredValue3));
            return;
         }
      } else {
         com.spire.presentation.packages.sprwbp recoveredValue4 = ((com.spire.presentation.packages.sprthn)(arg0)).spr_u2507__u00AC_();
         boolean recoveredValue5 = ((com.spire.presentation.packages.sprwbp)(recoveredValue4)).spr_u250A__u2013_();
         if ((recoveredValue5 ? 1 : 0) == 0) {
            com.spire.presentation.packages.sprpon[] recoveredValue6 = ((com.spire.presentation.packages.sprthn)(arg0)).spr_u252B__u250B_();
            com.spire.presentation.packages.sprpon[] recoveredValue7 = recoveredValue6;
            if (recoveredValue6 == null) {
               this.spr_u2533__u2507_((com.spire.presentation.packages.sprthn)(arg0));
               return;
            } else {
               this.spr_u21AE__u2511_((com.spire.presentation.packages.sprthn)(arg0), (com.spire.presentation.packages.sprpon[])(recoveredValue7));
               return;
            }
         } else {
            return;
         }
      }
   }

   @sprtea
   public sprmxn(sprkzn sprkzn) {
      this.spr_u2031_ = sprkzn;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (2 ^ 5) << 4 ^ 2 << 2 ^ 1;
      int l1 = 1 << 3 ^ 2 ^ 5;
      int i2 = 2 << 3 ^ 2;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int i1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int l = i1;
      int i = k1;

      while (l >= 0) {
         l1 = j;
         int j1 = s.charAt(j);
         j--;
         achar[l1] = (char)(j1 ^ i);
         if (j < 0) {
            break;
         }

         j1 = j--;
         achar[j1] = (char)(s.charAt(j1) ^ k);
         l = j;
      }

      return new String(achar);
   }

   private void spr_u2533__u2507_(com.spire.presentation.packages.sprthn arg0) {
      com.spire.presentation.packages.sprayn recoveredValue0 = this.spr_u2020__u2511_((com.spire.presentation.packages.sprthn)(arg0));
      com.spire.presentation.packages.sprayn recoveredValue1 = recoveredValue0;
      java.lang.String recoveredValue2 = ((com.spire.presentation.packages.sprthn)(arg0)).spr_u2523__u00AC_();
      java.lang.String recoveredValue3 = ((com.spire.presentation.packages.sprayn)(recoveredValue0)).spr_u25D0__u250C_((java.lang.String)(recoveredValue2));
      java.lang.String recoveredValue4 = ((com.spire.presentation.packages.sprthn)(arg0)).spr_u2523__u00AC_();
      int recoveredValue5 = ((java.lang.String)(recoveredValue4)).length();
      int recoveredValue6 = recoveredValue5;
      int[] recoveredValue7 = new int[recoveredValue5];
      int[] recoveredValue8 = recoveredValue7;
      java.lang.Float[] recoveredValue9 = new java.lang.Float[recoveredValue6];
      java.lang.Float[] recoveredValue10 = recoveredValue9;
      com.spire.presentation.packages.sprmxn.spr_uFEFF__u2014__u2511_((com.spire.presentation.packages.sprthn)(arg0), (com.spire.presentation.packages.sprayn)(recoveredValue1), (int[])(recoveredValue8), (java.lang.Float[])(recoveredValue10));
      com.spire.presentation.packages.sprqgp recoveredValue11 = ((com.spire.presentation.packages.sprthn)(arg0)).spr_u322B__u20E1__u00AC_();
      if (recoveredValue11 == null) {
         int recoveredValue12 = 0;
         com.spire.presentation.packages.sprwbp recoveredValue13 = ((com.spire.presentation.packages.sprthn)(arg0)).spr_u224C__u00B6_();
         boolean recoveredValue14 = ((com.spire.presentation.packages.sprwbp)(recoveredValue13)).spr_u250A__u2013_();
         if ((recoveredValue14 ? 1 : 0) != 0) {
            return;
         } else {
            if (recoveredValue12 == 0) {
               com.spire.presentation.packages.sprsuja recoveredValue15 = ((com.spire.presentation.packages.sprthn)(arg0)).spr_u2505__u2509_();
               com.spire.presentation.packages.sprwbp recoveredValue16 = ((com.spire.presentation.packages.sprthn)(arg0)).spr_u224C__u00B6_();
               this.spr_u251D__u250D_((com.spire.presentation.packages.sprsuja)(recoveredValue15), (int[])(recoveredValue8), (java.lang.Float[])(recoveredValue10), (boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprwbp)(recoveredValue16));
               return;
            } else {
               com.spire.presentation.packages.sprwbp recoveredValue17 = ((com.spire.presentation.packages.sprthn)(arg0)).spr_u224C__u00B6_();
               this.spr_u2547__u2511_((com.spire.presentation.packages.sprthn)(arg0), (com.spire.presentation.packages.sprayn)(recoveredValue1), (int[])(recoveredValue8), (java.lang.Float[])(recoveredValue10), (boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprwbp)(recoveredValue17));
               return;
            }
         }
      } else {
         com.spire.presentation.packages.sprqgp recoveredValue18 = ((com.spire.presentation.packages.sprthn)(arg0)).spr_u322B__u20E1__u00AC_();
         boolean recoveredValue19 = ((com.spire.presentation.packages.sprqgp)(recoveredValue18)).spr_u2555__u2527_();
         if ((recoveredValue19 ? 1 : 0) != 0) {
            int recoveredValue20 = 0;
            com.spire.presentation.packages.sprwbp recoveredValue21 = ((com.spire.presentation.packages.sprthn)(arg0)).spr_u224C__u00B6_();
            boolean recoveredValue22 = ((com.spire.presentation.packages.sprwbp)(recoveredValue21)).spr_u250A__u2013_();
            if ((recoveredValue22 ? 1 : 0) != 0) {
               return;
            } else {
               if (recoveredValue20 == 0) {
                  com.spire.presentation.packages.sprsuja recoveredValue23 = ((com.spire.presentation.packages.sprthn)(arg0)).spr_u2505__u2509_();
                  com.spire.presentation.packages.sprwbp recoveredValue24 = ((com.spire.presentation.packages.sprthn)(arg0)).spr_u224C__u00B6_();
                  this.spr_u251D__u250D_((com.spire.presentation.packages.sprsuja)(recoveredValue23), (int[])(recoveredValue8), (java.lang.Float[])(recoveredValue10), (boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprwbp)(recoveredValue24));
                  return;
               } else {
                  com.spire.presentation.packages.sprwbp recoveredValue25 = ((com.spire.presentation.packages.sprthn)(arg0)).spr_u224C__u00B6_();
                  this.spr_u2547__u2511_((com.spire.presentation.packages.sprthn)(arg0), (com.spire.presentation.packages.sprayn)(recoveredValue1), (int[])(recoveredValue8), (java.lang.Float[])(recoveredValue10), (boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprwbp)(recoveredValue25));
                  return;
               }
            }
         } else {
            int recoveredValue26 = 1;
            com.spire.presentation.packages.sprwbp recoveredValue27 = ((com.spire.presentation.packages.sprthn)(arg0)).spr_u224C__u00B6_();
            boolean recoveredValue28 = ((com.spire.presentation.packages.sprwbp)(recoveredValue27)).spr_u250A__u2013_();
            if ((recoveredValue28 ? 1 : 0) != 0) {
               return;
            } else {
               if (recoveredValue26 == 0) {
                  com.spire.presentation.packages.sprsuja recoveredValue29 = ((com.spire.presentation.packages.sprthn)(arg0)).spr_u2505__u2509_();
                  com.spire.presentation.packages.sprwbp recoveredValue30 = ((com.spire.presentation.packages.sprthn)(arg0)).spr_u224C__u00B6_();
                  this.spr_u251D__u250D_((com.spire.presentation.packages.sprsuja)(recoveredValue29), (int[])(recoveredValue8), (java.lang.Float[])(recoveredValue10), (boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprwbp)(recoveredValue30));
                  return;
               } else {
                  com.spire.presentation.packages.sprwbp recoveredValue31 = ((com.spire.presentation.packages.sprthn)(arg0)).spr_u224C__u00B6_();
                  this.spr_u2547__u2511_((com.spire.presentation.packages.sprthn)(arg0), (com.spire.presentation.packages.sprayn)(recoveredValue1), (int[])(recoveredValue8), (java.lang.Float[])(recoveredValue10), (boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprwbp)(recoveredValue31));
                  return;
               }
            }
         }
      }
   }

   private com.spire.presentation.packages.sprayn spr_u2020__u2511_(com.spire.presentation.packages.sprthn arg0) {
      com.spire.presentation.packages.sprhhp recoveredValue0 = ((com.spire.presentation.packages.sprthn)(arg0)).spr_u250B__u00AC_();
      com.spire.presentation.packages.sprayn recoveredValue1 = this.spr_u2545__u2511_((com.spire.presentation.packages.sprhhp)(recoveredValue0));
      com.spire.presentation.packages.sprayn recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprzyn recoveredValue3 = this.spr_u258E__u2507_();
      java.lang.String recoveredValue4 = ((com.spire.presentation.packages.sprayn)(recoveredValue2)).spr_u2102__u250D_();
      ((com.spire.presentation.packages.sprzyn)(recoveredValue3)).spr_u2122__u2511_((java.lang.String)(recoveredValue4));
      com.spire.presentation.packages.sprzyn recoveredValue5 = this.spr_u258E__u2507_();
      ((com.spire.presentation.packages.sprzyn)(recoveredValue5)).spr_u25A5__u250D_((byte)((byte)(-88)));
      com.spire.presentation.packages.sprzyn recoveredValue6 = this.spr_u258E__u2507_();
      ((com.spire.presentation.packages.sprzyn)(recoveredValue6)).spr_u201C__u2511_((int)(65535));
      com.spire.presentation.packages.sprzyn recoveredValue7 = this.spr_u258E__u2507_();
      ((com.spire.presentation.packages.sprzyn)(recoveredValue7)).spr_u25A5__u250D_((byte)((byte)(-86)));
      com.spire.presentation.packages.sprzyn recoveredValue8 = this.spr_u258E__u2507_();
      com.spire.presentation.packages.sprhhp recoveredValue9 = ((com.spire.presentation.packages.sprthn)(arg0)).spr_u250B__u00AC_();
      float recoveredValue10 = ((com.spire.presentation.packages.sprhhp)(recoveredValue9)).spr_u00AC__u2519_();
      ((com.spire.presentation.packages.sprzyn)(recoveredValue8)).spr_u252B__u2511_((float)(recoveredValue10));
      com.spire.presentation.packages.sprzyn recoveredValue11 = this.spr_u258E__u2507_();
      ((com.spire.presentation.packages.sprzyn)(recoveredValue11)).spr_u25A5__u250D_((byte)((byte)(-90)));
      com.spire.presentation.packages.sprzyn recoveredValue12 = this.spr_u258E__u2507_();
      ((com.spire.presentation.packages.sprzyn)(recoveredValue12)).spr_u2588__u250D_((byte)((byte)(111)));
      return (com.spire.presentation.packages.sprayn)(recoveredValue2);
   }

   private com.spire.presentation.packages.sprayn spr_u2545__u2511_(com.spire.presentation.packages.sprhhp arg0) {
      com.spire.presentation.packages.sprkzn recoveredValue0 = ((com.spire.presentation.packages.sprmxn)(this)).spr_u2031_;
      com.spire.presentation.packages.spruzn recoveredValue1 = ((com.spire.presentation.packages.sprkzn)(recoveredValue0)).spr_u25A5__u2031_();
      com.spire.presentation.packages.sprayn recoveredValue2 = ((com.spire.presentation.packages.spruzn)(recoveredValue1)).spr_u2153__u250C_((com.spire.presentation.packages.sprhhp)(arg0));
      return (com.spire.presentation.packages.sprayn)(recoveredValue2);
   }

   private com.spire.presentation.packages.sprzyn spr_u258E__u2507_() {
      com.spire.presentation.packages.sprkzn recoveredValue0 = ((com.spire.presentation.packages.sprmxn)(this)).spr_u2031_;
      com.spire.presentation.packages.sprzyn recoveredValue1 = ((com.spire.presentation.packages.sprkzn)(recoveredValue0)).spr_u258E__u2507_();
      return (com.spire.presentation.packages.sprzyn)(recoveredValue1);
   }

   private static void spr_uFEFF__u2014__u2511_(com.spire.presentation.packages.sprthn arg0, com.spire.presentation.packages.sprayn arg1, int[] arg2, java.lang.Float[] arg3) {
      java.lang.Object recoveredValue0 = null;
      com.spire.presentation.packages.sprakn recoveredValue1 = ((com.spire.presentation.packages.sprthn)(arg0)).spr_u2530__u2509_();
      if (((java.lang.Object)(null)) == ((java.lang.Object)(recoveredValue1))) {
         int recoveredValue2 = 0;
         com.spire.presentation.packages.sprcop recoveredValue5 = new com.spire.presentation.packages.sprcop((java.lang.String)((((com.spire.presentation.packages.sprthn)(arg0)).spr_u2523__u00AC_())));
         java.util.Iterator recoveredValue6 = ((java.lang.Iterable)(recoveredValue5)).iterator();
         java.util.Iterator recoveredValue7 = recoveredValue6;
         int recoveredValue8 = (int)(recoveredValue2);
         java.util.Iterator recoveredValue9 = (java.util.Iterator)(recoveredValue6);
         looprecoveredValue10: while (true) {
            boolean recoveredValue11 = ((java.util.Iterator)(recoveredValue9)).hasNext();
            if ((recoveredValue11 ? 1 : 0) == 0) {
               return;
            } else {
               java.lang.Object recoveredValue12 = ((java.util.Iterator)(recoveredValue7)).next();
               java.lang.Integer recoveredValue13 = (java.lang.Integer)(recoveredValue12);
               int recoveredValue14 = ((java.lang.Integer)(recoveredValue13)).intValue();
               int recoveredValue15 = recoveredValue14;
               int recoveredValue16 = recoveredValue14;
               if (recoveredValue16 <= 65535) {
                  if (recoveredValue16 >= 0) {
                     arg2[recoveredValue8] = recoveredValue16;
                     if (((java.lang.Object)(null)) == ((java.lang.Object)(recoveredValue0))) {
                        com.spire.presentation.packages.sprhhp recoveredValue17 = ((com.spire.presentation.packages.sprthn)(arg0)).spr_u250B__u00AC_();
                        float recoveredValue18 = ((com.spire.presentation.packages.sprhhp)(recoveredValue17)).spr_u25A7__u2527_((int)(recoveredValue15));
                        java.lang.Float recoveredValue19 = java.lang.Float.valueOf((float)(recoveredValue18));
                        ((java.lang.Object[])(arg3))[recoveredValue8] = recoveredValue19;
                        int recoveredValue20 = recoveredValue8 + (1);
                        int recoveredValue21 = (int)(recoveredValue20);
                        java.util.Iterator recoveredValue22 = (java.util.Iterator)(recoveredValue7);
                        recoveredValue8 = recoveredValue21;
                        recoveredValue9 = recoveredValue22;
                        continue looprecoveredValue10;
                     } else {
                        float recoveredValue23 = ((com.spire.presentation.packages.sprpmn)(recoveredValue0)).spr_u2525__u2507_((int)(recoveredValue8));
                        float recoveredValue24 = ((com.spire.presentation.packages.sprpmn)(recoveredValue0)).spr_u2444__u2508_((int)(recoveredValue8));
                        float recoveredValue25 = (recoveredValue23 + recoveredValue24);
                        java.lang.Float recoveredValue26 = java.lang.Float.valueOf((float)(recoveredValue25));
                        ((java.lang.Object[])(arg3))[recoveredValue8] = recoveredValue26;
                        int recoveredValue27 = recoveredValue8 + (1);
                        int recoveredValue28 = (int)(recoveredValue27);
                        java.util.Iterator recoveredValue29 = (java.util.Iterator)(recoveredValue7);
                        recoveredValue8 = recoveredValue28;
                        recoveredValue9 = recoveredValue29;
                        continue looprecoveredValue10;
                     }
                  } else {
                     arg2[recoveredValue8] = 0;
                     if (((java.lang.Object)(null)) == ((java.lang.Object)(recoveredValue0))) {
                        com.spire.presentation.packages.sprhhp recoveredValue30 = ((com.spire.presentation.packages.sprthn)(arg0)).spr_u250B__u00AC_();
                        float recoveredValue31 = ((com.spire.presentation.packages.sprhhp)(recoveredValue30)).spr_u25A7__u2527_((int)(recoveredValue15));
                        java.lang.Float recoveredValue32 = java.lang.Float.valueOf((float)(recoveredValue31));
                        ((java.lang.Object[])(arg3))[recoveredValue8] = recoveredValue32;
                        int recoveredValue33 = recoveredValue8 + (1);
                        int recoveredValue34 = (int)(recoveredValue33);
                        java.util.Iterator recoveredValue35 = (java.util.Iterator)(recoveredValue7);
                        recoveredValue8 = recoveredValue34;
                        recoveredValue9 = recoveredValue35;
                        continue looprecoveredValue10;
                     } else {
                        float recoveredValue36 = ((com.spire.presentation.packages.sprpmn)(recoveredValue0)).spr_u2525__u2507_((int)(recoveredValue8));
                        float recoveredValue37 = ((com.spire.presentation.packages.sprpmn)(recoveredValue0)).spr_u2444__u2508_((int)(recoveredValue8));
                        float recoveredValue38 = (recoveredValue36 + recoveredValue37);
                        java.lang.Float recoveredValue39 = java.lang.Float.valueOf((float)(recoveredValue38));
                        ((java.lang.Object[])(arg3))[recoveredValue8] = recoveredValue39;
                        int recoveredValue40 = recoveredValue8 + (1);
                        int recoveredValue41 = (int)(recoveredValue40);
                        java.util.Iterator recoveredValue42 = (java.util.Iterator)(recoveredValue7);
                        recoveredValue8 = recoveredValue41;
                        recoveredValue9 = recoveredValue42;
                        continue looprecoveredValue10;
                     }
                  }
               } else {
                  int recoveredValue43 = -1;
                  if (recoveredValue43 >= 0) {
                     arg2[recoveredValue8] = recoveredValue43;
                     if (((java.lang.Object)(null)) == ((java.lang.Object)(recoveredValue0))) {
                        com.spire.presentation.packages.sprhhp recoveredValue44 = ((com.spire.presentation.packages.sprthn)(arg0)).spr_u250B__u00AC_();
                        float recoveredValue45 = ((com.spire.presentation.packages.sprhhp)(recoveredValue44)).spr_u25A7__u2527_((int)(recoveredValue15));
                        java.lang.Float recoveredValue46 = java.lang.Float.valueOf((float)(recoveredValue45));
                        ((java.lang.Object[])(arg3))[recoveredValue8] = recoveredValue46;
                        int recoveredValue47 = recoveredValue8 + (1);
                        int recoveredValue48 = (int)(recoveredValue47);
                        java.util.Iterator recoveredValue49 = (java.util.Iterator)(recoveredValue7);
                        recoveredValue8 = recoveredValue48;
                        recoveredValue9 = recoveredValue49;
                        continue looprecoveredValue10;
                     } else {
                        float recoveredValue50 = ((com.spire.presentation.packages.sprpmn)(recoveredValue0)).spr_u2525__u2507_((int)(recoveredValue8));
                        float recoveredValue51 = ((com.spire.presentation.packages.sprpmn)(recoveredValue0)).spr_u2444__u2508_((int)(recoveredValue8));
                        float recoveredValue52 = (recoveredValue50 + recoveredValue51);
                        java.lang.Float recoveredValue53 = java.lang.Float.valueOf((float)(recoveredValue52));
                        ((java.lang.Object[])(arg3))[recoveredValue8] = recoveredValue53;
                        int recoveredValue54 = recoveredValue8 + (1);
                        int recoveredValue55 = (int)(recoveredValue54);
                        java.util.Iterator recoveredValue56 = (java.util.Iterator)(recoveredValue7);
                        recoveredValue8 = recoveredValue55;
                        recoveredValue9 = recoveredValue56;
                        continue looprecoveredValue10;
                     }
                  } else {
                     arg2[recoveredValue8] = 0;
                     if (((java.lang.Object)(null)) == ((java.lang.Object)(recoveredValue0))) {
                        com.spire.presentation.packages.sprhhp recoveredValue57 = ((com.spire.presentation.packages.sprthn)(arg0)).spr_u250B__u00AC_();
                        float recoveredValue58 = ((com.spire.presentation.packages.sprhhp)(recoveredValue57)).spr_u25A7__u2527_((int)(recoveredValue15));
                        java.lang.Float recoveredValue59 = java.lang.Float.valueOf((float)(recoveredValue58));
                        ((java.lang.Object[])(arg3))[recoveredValue8] = recoveredValue59;
                        int recoveredValue60 = recoveredValue8 + (1);
                        int recoveredValue61 = (int)(recoveredValue60);
                        java.util.Iterator recoveredValue62 = (java.util.Iterator)(recoveredValue7);
                        recoveredValue8 = recoveredValue61;
                        recoveredValue9 = recoveredValue62;
                        continue looprecoveredValue10;
                     } else {
                        float recoveredValue63 = ((com.spire.presentation.packages.sprpmn)(recoveredValue0)).spr_u2525__u2507_((int)(recoveredValue8));
                        float recoveredValue64 = ((com.spire.presentation.packages.sprpmn)(recoveredValue0)).spr_u2444__u2508_((int)(recoveredValue8));
                        float recoveredValue65 = (recoveredValue63 + recoveredValue64);
                        java.lang.Float recoveredValue66 = java.lang.Float.valueOf((float)(recoveredValue65));
                        ((java.lang.Object[])(arg3))[recoveredValue8] = recoveredValue66;
                        int recoveredValue67 = recoveredValue8 + (1);
                        int recoveredValue68 = (int)(recoveredValue67);
                        java.util.Iterator recoveredValue69 = (java.util.Iterator)(recoveredValue7);
                        recoveredValue8 = recoveredValue68;
                        recoveredValue9 = recoveredValue69;
                        continue looprecoveredValue10;
                     }
                  }
               }
            }
         }
      } else {
         com.spire.presentation.packages.sprpmn recoveredValue72 = new com.spire.presentation.packages.sprpmn((com.spire.presentation.packages.sprakn)((((com.spire.presentation.packages.sprthn)(arg0)).spr_u2530__u2509_())));
         com.spire.presentation.packages.sprpmn recoveredValue73 = recoveredValue72;
         int recoveredValue74 = 0;
         com.spire.presentation.packages.sprcop recoveredValue77 = new com.spire.presentation.packages.sprcop((java.lang.String)((((com.spire.presentation.packages.sprthn)(arg0)).spr_u2523__u00AC_())));
         java.util.Iterator recoveredValue78 = ((java.lang.Iterable)(recoveredValue77)).iterator();
         java.util.Iterator recoveredValue79 = recoveredValue78;
         int recoveredValue80 = (int)(recoveredValue74);
         java.util.Iterator recoveredValue81 = (java.util.Iterator)(recoveredValue78);
         looprecoveredValue82: while (true) {
            boolean recoveredValue83 = ((java.util.Iterator)(recoveredValue81)).hasNext();
            if ((recoveredValue83 ? 1 : 0) == 0) {
               return;
            } else {
               java.lang.Object recoveredValue84 = ((java.util.Iterator)(recoveredValue79)).next();
               java.lang.Integer recoveredValue85 = (java.lang.Integer)(recoveredValue84);
               int recoveredValue86 = ((java.lang.Integer)(recoveredValue85)).intValue();
               int recoveredValue87 = recoveredValue86;
               int recoveredValue88 = recoveredValue86;
               if (recoveredValue88 <= 65535) {
                  if (recoveredValue88 >= 0) {
                     arg2[recoveredValue80] = recoveredValue88;
                     if (((java.lang.Object)(null)) == ((java.lang.Object)(recoveredValue73))) {
                        com.spire.presentation.packages.sprhhp recoveredValue89 = ((com.spire.presentation.packages.sprthn)(arg0)).spr_u250B__u00AC_();
                        float recoveredValue90 = ((com.spire.presentation.packages.sprhhp)(recoveredValue89)).spr_u25A7__u2527_((int)(recoveredValue87));
                        java.lang.Float recoveredValue91 = java.lang.Float.valueOf((float)(recoveredValue90));
                        ((java.lang.Object[])(arg3))[recoveredValue80] = recoveredValue91;
                        int recoveredValue92 = recoveredValue80 + (1);
                        int recoveredValue93 = (int)(recoveredValue92);
                        java.util.Iterator recoveredValue94 = (java.util.Iterator)(recoveredValue79);
                        recoveredValue80 = recoveredValue93;
                        recoveredValue81 = recoveredValue94;
                        continue looprecoveredValue82;
                     } else {
                        float recoveredValue95 = ((com.spire.presentation.packages.sprpmn)(recoveredValue73)).spr_u2525__u2507_((int)(recoveredValue80));
                        float recoveredValue96 = ((com.spire.presentation.packages.sprpmn)(recoveredValue73)).spr_u2444__u2508_((int)(recoveredValue80));
                        float recoveredValue97 = (recoveredValue95 + recoveredValue96);
                        java.lang.Float recoveredValue98 = java.lang.Float.valueOf((float)(recoveredValue97));
                        ((java.lang.Object[])(arg3))[recoveredValue80] = recoveredValue98;
                        int recoveredValue99 = recoveredValue80 + (1);
                        int recoveredValue100 = (int)(recoveredValue99);
                        java.util.Iterator recoveredValue101 = (java.util.Iterator)(recoveredValue79);
                        recoveredValue80 = recoveredValue100;
                        recoveredValue81 = recoveredValue101;
                        continue looprecoveredValue82;
                     }
                  } else {
                     arg2[recoveredValue80] = 0;
                     if (((java.lang.Object)(null)) == ((java.lang.Object)(recoveredValue73))) {
                        com.spire.presentation.packages.sprhhp recoveredValue102 = ((com.spire.presentation.packages.sprthn)(arg0)).spr_u250B__u00AC_();
                        float recoveredValue103 = ((com.spire.presentation.packages.sprhhp)(recoveredValue102)).spr_u25A7__u2527_((int)(recoveredValue87));
                        java.lang.Float recoveredValue104 = java.lang.Float.valueOf((float)(recoveredValue103));
                        ((java.lang.Object[])(arg3))[recoveredValue80] = recoveredValue104;
                        int recoveredValue105 = recoveredValue80 + (1);
                        int recoveredValue106 = (int)(recoveredValue105);
                        java.util.Iterator recoveredValue107 = (java.util.Iterator)(recoveredValue79);
                        recoveredValue80 = recoveredValue106;
                        recoveredValue81 = recoveredValue107;
                        continue looprecoveredValue82;
                     } else {
                        float recoveredValue108 = ((com.spire.presentation.packages.sprpmn)(recoveredValue73)).spr_u2525__u2507_((int)(recoveredValue80));
                        float recoveredValue109 = ((com.spire.presentation.packages.sprpmn)(recoveredValue73)).spr_u2444__u2508_((int)(recoveredValue80));
                        float recoveredValue110 = (recoveredValue108 + recoveredValue109);
                        java.lang.Float recoveredValue111 = java.lang.Float.valueOf((float)(recoveredValue110));
                        ((java.lang.Object[])(arg3))[recoveredValue80] = recoveredValue111;
                        int recoveredValue112 = recoveredValue80 + (1);
                        int recoveredValue113 = (int)(recoveredValue112);
                        java.util.Iterator recoveredValue114 = (java.util.Iterator)(recoveredValue79);
                        recoveredValue80 = recoveredValue113;
                        recoveredValue81 = recoveredValue114;
                        continue looprecoveredValue82;
                     }
                  }
               } else {
                  int recoveredValue115 = -1;
                  if (recoveredValue115 >= 0) {
                     arg2[recoveredValue80] = recoveredValue115;
                     if (((java.lang.Object)(null)) == ((java.lang.Object)(recoveredValue73))) {
                        com.spire.presentation.packages.sprhhp recoveredValue116 = ((com.spire.presentation.packages.sprthn)(arg0)).spr_u250B__u00AC_();
                        float recoveredValue117 = ((com.spire.presentation.packages.sprhhp)(recoveredValue116)).spr_u25A7__u2527_((int)(recoveredValue87));
                        java.lang.Float recoveredValue118 = java.lang.Float.valueOf((float)(recoveredValue117));
                        ((java.lang.Object[])(arg3))[recoveredValue80] = recoveredValue118;
                        int recoveredValue119 = recoveredValue80 + (1);
                        int recoveredValue120 = (int)(recoveredValue119);
                        java.util.Iterator recoveredValue121 = (java.util.Iterator)(recoveredValue79);
                        recoveredValue80 = recoveredValue120;
                        recoveredValue81 = recoveredValue121;
                        continue looprecoveredValue82;
                     } else {
                        float recoveredValue122 = ((com.spire.presentation.packages.sprpmn)(recoveredValue73)).spr_u2525__u2507_((int)(recoveredValue80));
                        float recoveredValue123 = ((com.spire.presentation.packages.sprpmn)(recoveredValue73)).spr_u2444__u2508_((int)(recoveredValue80));
                        float recoveredValue124 = (recoveredValue122 + recoveredValue123);
                        java.lang.Float recoveredValue125 = java.lang.Float.valueOf((float)(recoveredValue124));
                        ((java.lang.Object[])(arg3))[recoveredValue80] = recoveredValue125;
                        int recoveredValue126 = recoveredValue80 + (1);
                        int recoveredValue127 = (int)(recoveredValue126);
                        java.util.Iterator recoveredValue128 = (java.util.Iterator)(recoveredValue79);
                        recoveredValue80 = recoveredValue127;
                        recoveredValue81 = recoveredValue128;
                        continue looprecoveredValue82;
                     }
                  } else {
                     arg2[recoveredValue80] = 0;
                     if (((java.lang.Object)(null)) == ((java.lang.Object)(recoveredValue73))) {
                        com.spire.presentation.packages.sprhhp recoveredValue129 = ((com.spire.presentation.packages.sprthn)(arg0)).spr_u250B__u00AC_();
                        float recoveredValue130 = ((com.spire.presentation.packages.sprhhp)(recoveredValue129)).spr_u25A7__u2527_((int)(recoveredValue87));
                        java.lang.Float recoveredValue131 = java.lang.Float.valueOf((float)(recoveredValue130));
                        ((java.lang.Object[])(arg3))[recoveredValue80] = recoveredValue131;
                        int recoveredValue132 = recoveredValue80 + (1);
                        int recoveredValue133 = (int)(recoveredValue132);
                        java.util.Iterator recoveredValue134 = (java.util.Iterator)(recoveredValue79);
                        recoveredValue80 = recoveredValue133;
                        recoveredValue81 = recoveredValue134;
                        continue looprecoveredValue82;
                     } else {
                        float recoveredValue135 = ((com.spire.presentation.packages.sprpmn)(recoveredValue73)).spr_u2525__u2507_((int)(recoveredValue80));
                        float recoveredValue136 = ((com.spire.presentation.packages.sprpmn)(recoveredValue73)).spr_u2444__u2508_((int)(recoveredValue80));
                        float recoveredValue137 = (recoveredValue135 + recoveredValue136);
                        java.lang.Float recoveredValue138 = java.lang.Float.valueOf((float)(recoveredValue137));
                        ((java.lang.Object[])(arg3))[recoveredValue80] = recoveredValue138;
                        int recoveredValue139 = recoveredValue80 + (1);
                        int recoveredValue140 = (int)(recoveredValue139);
                        java.util.Iterator recoveredValue141 = (java.util.Iterator)(recoveredValue79);
                        recoveredValue80 = recoveredValue140;
                        recoveredValue81 = recoveredValue141;
                        continue looprecoveredValue82;
                     }
                  }
               }
            }
         }
      }
   }

   private void spr_u251D__u250D_(com.spire.presentation.packages.sprsuja arg0, int[] arg1, java.lang.Float[] arg2, boolean arg3, com.spire.presentation.packages.sprwbp arg4) {
      com.spire.presentation.packages.sprkzn recoveredValue0 = ((com.spire.presentation.packages.sprmxn)(this)).spr_u2031_;
      com.spire.presentation.packages.sprfzn recoveredValue1 = ((com.spire.presentation.packages.sprkzn)(recoveredValue0)).spr_u2578__u250D_();
      ((com.spire.presentation.packages.sprfzn)(recoveredValue1)).spr_u2508__u2510_((com.spire.presentation.packages.sprwbp)(arg4), (boolean)(arg3));
      if ((arg3 ? 1 : 0) == 0) {
         this.spr_u2545__u2508_((com.spire.presentation.packages.sprsuja)(arg0));
         com.spire.presentation.packages.sprzyn recoveredValue2 = this.spr_u258E__u2507_();
         ((com.spire.presentation.packages.sprzyn)(recoveredValue2)).spr_u257A__u250D_((int[])(arg1));
         com.spire.presentation.packages.sprzyn recoveredValue3 = this.spr_u258E__u2507_();
         ((com.spire.presentation.packages.sprzyn)(recoveredValue3)).spr_u25A5__u250D_((byte)((byte)(-85)));
         if (arg2 == null) {
            if ((arg3 ? 1 : 0) != 0) {
               com.spire.presentation.packages.sprzyn recoveredValue4 = this.spr_u258E__u2507_();
               ((com.spire.presentation.packages.sprzyn)(recoveredValue4)).spr_u2588__u250D_((byte)((byte)(-87)));
               com.spire.presentation.packages.sprzyn recoveredValue5 = this.spr_u258E__u2507_();
               ((com.spire.presentation.packages.sprzyn)(recoveredValue5)).spr_u2588__u250D_((byte)((byte)(-124)));
               com.spire.presentation.packages.sprzyn recoveredValue6 = this.spr_u258E__u2507_();
               ((com.spire.presentation.packages.sprzyn)(recoveredValue6)).spr_u2588__u250D_((byte)((byte)(-122)));
               return;
            } else {
               com.spire.presentation.packages.sprzyn recoveredValue7 = this.spr_u258E__u2507_();
               ((com.spire.presentation.packages.sprzyn)(recoveredValue7)).spr_u2588__u250D_((byte)((byte)(-88)));
               return;
            }
         } else {
            int recoveredValue8 = arg2.length;
            if (recoveredValue8 <= 0) {
               if ((arg3 ? 1 : 0) != 0) {
                  com.spire.presentation.packages.sprzyn recoveredValue9 = this.spr_u258E__u2507_();
                  ((com.spire.presentation.packages.sprzyn)(recoveredValue9)).spr_u2588__u250D_((byte)((byte)(-87)));
                  com.spire.presentation.packages.sprzyn recoveredValue10 = this.spr_u258E__u2507_();
                  ((com.spire.presentation.packages.sprzyn)(recoveredValue10)).spr_u2588__u250D_((byte)((byte)(-124)));
                  com.spire.presentation.packages.sprzyn recoveredValue11 = this.spr_u258E__u2507_();
                  ((com.spire.presentation.packages.sprzyn)(recoveredValue11)).spr_u2588__u250D_((byte)((byte)(-122)));
                  return;
               } else {
                  com.spire.presentation.packages.sprzyn recoveredValue12 = this.spr_u258E__u2507_();
                  ((com.spire.presentation.packages.sprzyn)(recoveredValue12)).spr_u2588__u250D_((byte)((byte)(-88)));
                  return;
               }
            } else {
               int recoveredValue13 = arg2.length;
               int[] recoveredValue14 = new int[recoveredValue13];
               int[] recoveredValue15 = recoveredValue14;
               int recoveredValue16 = 0;
               int recoveredValue17 = (int)(recoveredValue16);
               int recoveredValue18 = (int)(0);
               looprecoveredValue19: while (true) {
                  int recoveredValue20 = arg2.length;
                  if (recoveredValue18 >= recoveredValue20) {
                     com.spire.presentation.packages.sprzyn recoveredValue21 = this.spr_u258E__u2507_();
                     ((com.spire.presentation.packages.sprzyn)(recoveredValue21)).spr_u257A__u250D_((int[])(recoveredValue15));
                     com.spire.presentation.packages.sprzyn recoveredValue22 = this.spr_u258E__u2507_();
                     ((com.spire.presentation.packages.sprzyn)(recoveredValue22)).spr_u25A5__u250D_((byte)((byte)(-81)));
                     if ((arg3 ? 1 : 0) != 0) {
                        com.spire.presentation.packages.sprzyn recoveredValue23 = this.spr_u258E__u2507_();
                        ((com.spire.presentation.packages.sprzyn)(recoveredValue23)).spr_u2588__u250D_((byte)((byte)(-87)));
                        com.spire.presentation.packages.sprzyn recoveredValue24 = this.spr_u258E__u2507_();
                        ((com.spire.presentation.packages.sprzyn)(recoveredValue24)).spr_u2588__u250D_((byte)((byte)(-124)));
                        com.spire.presentation.packages.sprzyn recoveredValue25 = this.spr_u258E__u2507_();
                        ((com.spire.presentation.packages.sprzyn)(recoveredValue25)).spr_u2588__u250D_((byte)((byte)(-122)));
                        return;
                     } else {
                        com.spire.presentation.packages.sprzyn recoveredValue26 = this.spr_u258E__u2507_();
                        ((com.spire.presentation.packages.sprzyn)(recoveredValue26)).spr_u2588__u250D_((byte)((byte)(-88)));
                        return;
                     }
                  } else {
                     java.lang.Float recoveredValue27 = arg2[recoveredValue17];
                     int recoveredValue28 = ((java.lang.Float)(recoveredValue27)).intValue();
                     int recoveredValue29 = recoveredValue17 + (1);
                     recoveredValue15[recoveredValue17] = recoveredValue28;
                     int recoveredValue30 = (int)(recoveredValue29);
                     int recoveredValue31 = (int)(recoveredValue29);
                     recoveredValue17 = recoveredValue30;
                     recoveredValue18 = recoveredValue31;
                     continue looprecoveredValue19;
                  }
               }
            }
         }
      } else {
         com.spire.presentation.packages.sprkzn recoveredValue32 = ((com.spire.presentation.packages.sprmxn)(this)).spr_u2031_;
         com.spire.presentation.packages.sprfzn recoveredValue33 = ((com.spire.presentation.packages.sprkzn)(recoveredValue32)).spr_u2578__u250D_();
         ((com.spire.presentation.packages.sprfzn)(recoveredValue33)).spr_u251F__u2511_((boolean)(((0 & 1) != 0)));
         this.spr_u2545__u2508_((com.spire.presentation.packages.sprsuja)(arg0));
         com.spire.presentation.packages.sprzyn recoveredValue34 = this.spr_u258E__u2507_();
         ((com.spire.presentation.packages.sprzyn)(recoveredValue34)).spr_u257A__u250D_((int[])(arg1));
         com.spire.presentation.packages.sprzyn recoveredValue35 = this.spr_u258E__u2507_();
         ((com.spire.presentation.packages.sprzyn)(recoveredValue35)).spr_u25A5__u250D_((byte)((byte)(-85)));
         if (arg2 == null) {
            if ((arg3 ? 1 : 0) != 0) {
               com.spire.presentation.packages.sprzyn recoveredValue36 = this.spr_u258E__u2507_();
               ((com.spire.presentation.packages.sprzyn)(recoveredValue36)).spr_u2588__u250D_((byte)((byte)(-87)));
               com.spire.presentation.packages.sprzyn recoveredValue37 = this.spr_u258E__u2507_();
               ((com.spire.presentation.packages.sprzyn)(recoveredValue37)).spr_u2588__u250D_((byte)((byte)(-124)));
               com.spire.presentation.packages.sprzyn recoveredValue38 = this.spr_u258E__u2507_();
               ((com.spire.presentation.packages.sprzyn)(recoveredValue38)).spr_u2588__u250D_((byte)((byte)(-122)));
               return;
            } else {
               com.spire.presentation.packages.sprzyn recoveredValue39 = this.spr_u258E__u2507_();
               ((com.spire.presentation.packages.sprzyn)(recoveredValue39)).spr_u2588__u250D_((byte)((byte)(-88)));
               return;
            }
         } else {
            int recoveredValue40 = arg2.length;
            if (recoveredValue40 <= 0) {
               if ((arg3 ? 1 : 0) != 0) {
                  com.spire.presentation.packages.sprzyn recoveredValue41 = this.spr_u258E__u2507_();
                  ((com.spire.presentation.packages.sprzyn)(recoveredValue41)).spr_u2588__u250D_((byte)((byte)(-87)));
                  com.spire.presentation.packages.sprzyn recoveredValue42 = this.spr_u258E__u2507_();
                  ((com.spire.presentation.packages.sprzyn)(recoveredValue42)).spr_u2588__u250D_((byte)((byte)(-124)));
                  com.spire.presentation.packages.sprzyn recoveredValue43 = this.spr_u258E__u2507_();
                  ((com.spire.presentation.packages.sprzyn)(recoveredValue43)).spr_u2588__u250D_((byte)((byte)(-122)));
                  return;
               } else {
                  com.spire.presentation.packages.sprzyn recoveredValue44 = this.spr_u258E__u2507_();
                  ((com.spire.presentation.packages.sprzyn)(recoveredValue44)).spr_u2588__u250D_((byte)((byte)(-88)));
                  return;
               }
            } else {
               int recoveredValue45 = arg2.length;
               int[] recoveredValue46 = new int[recoveredValue45];
               int[] recoveredValue47 = recoveredValue46;
               int recoveredValue48 = 0;
               int recoveredValue49 = (int)(recoveredValue48);
               int recoveredValue50 = (int)(0);
               looprecoveredValue51: while (true) {
                  int recoveredValue52 = arg2.length;
                  if (recoveredValue50 >= recoveredValue52) {
                     com.spire.presentation.packages.sprzyn recoveredValue53 = this.spr_u258E__u2507_();
                     ((com.spire.presentation.packages.sprzyn)(recoveredValue53)).spr_u257A__u250D_((int[])(recoveredValue47));
                     com.spire.presentation.packages.sprzyn recoveredValue54 = this.spr_u258E__u2507_();
                     ((com.spire.presentation.packages.sprzyn)(recoveredValue54)).spr_u25A5__u250D_((byte)((byte)(-81)));
                     if ((arg3 ? 1 : 0) != 0) {
                        com.spire.presentation.packages.sprzyn recoveredValue55 = this.spr_u258E__u2507_();
                        ((com.spire.presentation.packages.sprzyn)(recoveredValue55)).spr_u2588__u250D_((byte)((byte)(-87)));
                        com.spire.presentation.packages.sprzyn recoveredValue56 = this.spr_u258E__u2507_();
                        ((com.spire.presentation.packages.sprzyn)(recoveredValue56)).spr_u2588__u250D_((byte)((byte)(-124)));
                        com.spire.presentation.packages.sprzyn recoveredValue57 = this.spr_u258E__u2507_();
                        ((com.spire.presentation.packages.sprzyn)(recoveredValue57)).spr_u2588__u250D_((byte)((byte)(-122)));
                        return;
                     } else {
                        com.spire.presentation.packages.sprzyn recoveredValue58 = this.spr_u258E__u2507_();
                        ((com.spire.presentation.packages.sprzyn)(recoveredValue58)).spr_u2588__u250D_((byte)((byte)(-88)));
                        return;
                     }
                  } else {
                     java.lang.Float recoveredValue59 = arg2[recoveredValue49];
                     int recoveredValue60 = ((java.lang.Float)(recoveredValue59)).intValue();
                     int recoveredValue61 = recoveredValue49 + (1);
                     recoveredValue47[recoveredValue49] = recoveredValue60;
                     int recoveredValue62 = (int)(recoveredValue61);
                     int recoveredValue63 = (int)(recoveredValue61);
                     recoveredValue49 = recoveredValue62;
                     recoveredValue50 = recoveredValue63;
                     continue looprecoveredValue51;
                  }
               }
            }
         }
      }
   }

   private void spr_u2545__u2508_(com.spire.presentation.packages.sprsuja arg0) {
      com.spire.presentation.packages.sprzyn recoveredValue0 = this.spr_u258E__u2507_();
      ((com.spire.presentation.packages.sprzyn)(recoveredValue0)).spr_u2154__u250B_((com.spire.presentation.packages.sprsuja)(arg0));
      com.spire.presentation.packages.sprzyn recoveredValue1 = this.spr_u258E__u2507_();
      ((com.spire.presentation.packages.sprzyn)(recoveredValue1)).spr_u25A5__u250D_((byte)((byte)(76)));
      com.spire.presentation.packages.sprzyn recoveredValue2 = this.spr_u258E__u2507_();
      ((com.spire.presentation.packages.sprzyn)(recoveredValue2)).spr_u2588__u250D_((byte)((byte)(107)));
      return;
   }

   private void spr_u21AE__u2511_(com.spire.presentation.packages.sprthn arg0, com.spire.presentation.packages.sprpon[] arg1) {
      com.spire.presentation.packages.sprayn recoveredValue0 = this.spr_u2020__u2511_((com.spire.presentation.packages.sprthn)(arg0));
      com.spire.presentation.packages.sprayn recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.sprvrx recoveredValue3 = new com.spire.presentation.packages.sprvrx();
      com.spire.presentation.packages.sprvrx recoveredValue4 = recoveredValue3;
      com.spire.presentation.packages.sprvrx recoveredValue6 = new com.spire.presentation.packages.sprvrx();
      com.spire.presentation.packages.sprvrx recoveredValue7 = recoveredValue6;
      this.spr_u2557__u2511_((com.spire.presentation.packages.sprthn)(arg0), (com.spire.presentation.packages.sprpon[])(arg1), (com.spire.presentation.packages.sprayn)(recoveredValue1), (com.spire.presentation.packages.sprvrx)(recoveredValue7), (com.spire.presentation.packages.sprvrx)(recoveredValue4));
      java.lang.Object[] recoveredValue8 = ((com.spire.presentation.packages.sprvrx)(recoveredValue4)).toArray();
      java.lang.Float[] recoveredValue9 = com.spire.presentation.packages.sprhbga.spr_u251B__u203B__uFEFF__u2014_((java.lang.Object[])(recoveredValue8), (java.lang.Float[])(null));
      java.lang.Float[] recoveredValue10 = recoveredValue9;
      java.lang.Object[] recoveredValue11 = ((com.spire.presentation.packages.sprvrx)(recoveredValue7)).toArray();
      int[] recoveredValue12 = com.spire.presentation.packages.sprhbga.spr_u322C__u20DD__u2042__uFEFF__u2014_((java.lang.Object[])(recoveredValue11), (int[])(null));
      int[] recoveredValue13 = recoveredValue12;
      com.spire.presentation.packages.sprqgp recoveredValue14 = ((com.spire.presentation.packages.sprthn)(arg0)).spr_u322B__u20E1__u00AC_();
      int recoveredValue21;
      joinrecoveredValue15: {
if (recoveredValue14 == null) {
         recoveredValue21 = (int)(0);
         break joinrecoveredValue15;
      } else {
         com.spire.presentation.packages.sprqgp recoveredValue17 = ((com.spire.presentation.packages.sprthn)(arg0)).spr_u322B__u20E1__u00AC_();
         boolean recoveredValue18 = ((com.spire.presentation.packages.sprqgp)(recoveredValue17)).spr_u2555__u2527_();
         if ((recoveredValue18 ? 1 : 0) != 0) {
            recoveredValue21 = (int)(0);
            break joinrecoveredValue15;
         } else {
            recoveredValue21 = (int)(1);
            break joinrecoveredValue15;
         }
      }
      }
      int recoveredValue22 = recoveredValue21;
      com.spire.presentation.packages.sprwbp recoveredValue23 = ((com.spire.presentation.packages.sprthn)(arg0)).spr_u224C__u00B6_();
      boolean recoveredValue24 = ((com.spire.presentation.packages.sprwbp)(recoveredValue23)).spr_u250A__u2013_();
      if ((recoveredValue24 ? 1 : 0) != 0) {
         return;
      } else {
         if (recoveredValue22 == 0) {
            com.spire.presentation.packages.sprsuja recoveredValue25 = ((com.spire.presentation.packages.sprthn)(arg0)).spr_u2505__u2509_();
            com.spire.presentation.packages.sprwbp recoveredValue26 = ((com.spire.presentation.packages.sprthn)(arg0)).spr_u224C__u00B6_();
            this.spr_u251D__u250D_((com.spire.presentation.packages.sprsuja)(recoveredValue25), (int[])(recoveredValue13), (java.lang.Float[])(recoveredValue10), (boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprwbp)(recoveredValue26));
            return;
         } else {
            float recoveredValue27 = 0.0F;
            int recoveredValue28 = 0;
            int recoveredValue29 = recoveredValue13.length;
            int recoveredValue30 = recoveredValue29;
            float recoveredValue31 = (float)(recoveredValue27);
            int recoveredValue32 = (int)(recoveredValue28);
            int recoveredValue33 = (int)(recoveredValue28);
            looprecoveredValue34: while (true) {
               if (recoveredValue33 >= recoveredValue30) {
                  return;
               } else {
                  float recoveredValue41;
                  joinrecoveredValue35: {
            if (recoveredValue32 != 0) {
                     int recoveredValue36 = (recoveredValue32 - 1);
                     java.lang.Float recoveredValue37 = recoveredValue10[recoveredValue36];
                     float recoveredValue38 = ((java.lang.Float)(recoveredValue37)).floatValue();
                     recoveredValue41 = (float)(recoveredValue38);
                     break joinrecoveredValue35;
                  } else {
                     recoveredValue41 = (float)(0.0F);
                     break joinrecoveredValue35;
                  }
                  }
                  float recoveredValue42 = (recoveredValue31 + recoveredValue41);
                  float recoveredValue43 = recoveredValue42;
                  com.spire.presentation.packages.sprqgp recoveredValue44 = ((com.spire.presentation.packages.sprthn)(arg0)).spr_u322B__u20E1__u00AC_();
                  com.spire.presentation.packages.sprsuja recoveredValue46;
                  float recoveredValue47;
                  float recoveredValue48;
                  com.spire.presentation.packages.sprkzn recoveredValue49;
                  com.spire.presentation.packages.spruvn recoveredValue50;
                  boolean recoveredValue51;
                  float recoveredValue60;
                  com.spire.presentation.packages.sprsuja recoveredValue61 = new com.spire.presentation.packages.sprsuja((switch (0) { default -> {
                     recoveredValue46 = ((com.spire.presentation.packages.sprthn)(arg0)).spr_u2505__u2509_();
                     recoveredValue47 = ((com.spire.presentation.packages.sprsuja)(recoveredValue46)).spr_u2546__uFEFF__u2014_();
                     recoveredValue48 = (recoveredValue47 + recoveredValue43);
                     recoveredValue49 = ((com.spire.presentation.packages.sprmxn)(this)).spr_u2031_;
                     recoveredValue50 = ((com.spire.presentation.packages.sprkzn)(recoveredValue49)).spr_u251A__u2511_();
                     recoveredValue51 = ((com.spire.presentation.packages.spruvn)(recoveredValue50)).spr_u2535__u2508_();
                     joinrecoveredValue52: {
            if ((recoveredValue51 ? 1 : 0) == 0) {
                     com.spire.presentation.packages.sprsuja recoveredValue53 = ((com.spire.presentation.packages.sprthn)(arg0)).spr_u2505__u2509_();
                     float recoveredValue54 = ((com.spire.presentation.packages.sprsuja)(recoveredValue53)).spr_u3181_();
                     recoveredValue60 = (float)(recoveredValue54);
                     break joinrecoveredValue52;
                  } else {
                     com.spire.presentation.packages.sprsuja recoveredValue56 = ((com.spire.presentation.packages.sprthn)(arg0)).spr_u2505__u2509_();
                     float recoveredValue57 = ((com.spire.presentation.packages.sprsuja)(recoveredValue56)).spr_u3181_();
                     float recoveredValue58 = -(recoveredValue57);
                     recoveredValue60 = (float)(recoveredValue58);
                     break joinrecoveredValue52;
                  }
                  }
                     yield (float)(recoveredValue48);
                  } }), (float)(recoveredValue60));
                  com.spire.presentation.packages.sprsuja recoveredValue62 = ((com.spire.presentation.packages.sprqgp)(recoveredValue44)).spr_u2513__u2518_((com.spire.presentation.packages.sprsuja)(recoveredValue61));
                  com.spire.presentation.packages.sprsuja recoveredValue63 = recoveredValue62;
                  int[] recoveredValue64 = new int[1];
                  int recoveredValue65 = recoveredValue13[recoveredValue32];
                  recoveredValue64[0] = recoveredValue65;
                  int recoveredValue66 = recoveredValue32 + (1);
                  com.spire.presentation.packages.sprwbp recoveredValue67 = ((com.spire.presentation.packages.sprthn)(arg0)).spr_u224C__u00B6_();
                  this.spr_u251D__u250D_((com.spire.presentation.packages.sprsuja)(recoveredValue63), (int[])(recoveredValue64), (java.lang.Float[])(null), (boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprwbp)(recoveredValue67));
                  float recoveredValue68 = (float)(recoveredValue43);
                  int recoveredValue69 = (int)(recoveredValue66);
                  int recoveredValue70 = (int)(recoveredValue66);
                  recoveredValue31 = recoveredValue68;
                  recoveredValue32 = recoveredValue69;
                  recoveredValue33 = recoveredValue70;
                  continue looprecoveredValue34;
               }
            }
         }
      }
   }

   private void spr_u2547__u2511_(com.spire.presentation.packages.sprthn arg0, com.spire.presentation.packages.sprayn arg1, int[] arg2, java.lang.Float[] arg3, boolean arg4, com.spire.presentation.packages.sprwbp arg5) {
      int recoveredValue0 = 0;
      float recoveredValue1 = 0.0F;
      com.spire.presentation.packages.sprcop recoveredValue4 = new com.spire.presentation.packages.sprcop((java.lang.String)((((com.spire.presentation.packages.sprthn)(arg0)).spr_u2523__u00AC_())));
      java.util.Iterator recoveredValue5 = ((java.lang.Iterable)(recoveredValue4)).iterator();
      java.util.Iterator recoveredValue6 = recoveredValue5;
      int recoveredValue7 = (int)(recoveredValue0);
      float recoveredValue8 = (float)(recoveredValue1);
      java.util.Iterator recoveredValue9 = (java.util.Iterator)(recoveredValue5);
      looprecoveredValue10: while (true) {
         boolean recoveredValue11 = ((java.util.Iterator)(recoveredValue9)).hasNext();
         if ((recoveredValue11 ? 1 : 0) == 0) {
            return;
         } else {
            java.lang.Object recoveredValue12 = ((java.util.Iterator)(recoveredValue6)).next();
            java.lang.Integer recoveredValue13 = (java.lang.Integer)((java.lang.Object)(recoveredValue12));
            int recoveredValue14 = ((java.lang.Integer)(recoveredValue13)).intValue();
            int recoveredValue15 = recoveredValue14;
            float recoveredValue22;
            joinrecoveredValue16: {
      if (recoveredValue7 != 0) {
               int recoveredValue17 = (recoveredValue7 - 1);
               java.lang.Float recoveredValue18 = arg3[recoveredValue17];
               float recoveredValue19 = ((java.lang.Float)(recoveredValue18)).floatValue();
               recoveredValue22 = (float)(recoveredValue19);
               break joinrecoveredValue16;
            } else {
               recoveredValue22 = (float)(0.0F);
               break joinrecoveredValue16;
            }
            }
            float recoveredValue23 = (recoveredValue8 + recoveredValue22);
            float recoveredValue24 = recoveredValue23;
            com.spire.presentation.packages.sprqgp recoveredValue25 = ((com.spire.presentation.packages.sprthn)(arg0)).spr_u322B__u20E1__u00AC_();
            com.spire.presentation.packages.sprsuja recoveredValue27;
            float recoveredValue28;
            float recoveredValue29;
            com.spire.presentation.packages.sprkzn recoveredValue30;
            com.spire.presentation.packages.spruvn recoveredValue31;
            boolean recoveredValue32;
            float recoveredValue41;
            com.spire.presentation.packages.sprsuja recoveredValue42 = new com.spire.presentation.packages.sprsuja((switch (0) { default -> {
               recoveredValue27 = ((com.spire.presentation.packages.sprthn)(arg0)).spr_u2505__u2509_();
               recoveredValue28 = ((com.spire.presentation.packages.sprsuja)(recoveredValue27)).spr_u2546__uFEFF__u2014_();
               recoveredValue29 = (recoveredValue28 + recoveredValue24);
               recoveredValue30 = ((com.spire.presentation.packages.sprmxn)(this)).spr_u2031_;
               recoveredValue31 = ((com.spire.presentation.packages.sprkzn)(recoveredValue30)).spr_u251A__u2511_();
               recoveredValue32 = ((com.spire.presentation.packages.spruvn)(recoveredValue31)).spr_u2535__u2508_();
               joinrecoveredValue33: {
      if ((recoveredValue32 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sprsuja recoveredValue34 = ((com.spire.presentation.packages.sprthn)(arg0)).spr_u2505__u2509_();
               float recoveredValue35 = ((com.spire.presentation.packages.sprsuja)(recoveredValue34)).spr_u3181_();
               recoveredValue41 = (float)(recoveredValue35);
               break joinrecoveredValue33;
            } else {
               com.spire.presentation.packages.sprsuja recoveredValue37 = ((com.spire.presentation.packages.sprthn)(arg0)).spr_u2505__u2509_();
               float recoveredValue38 = ((com.spire.presentation.packages.sprsuja)(recoveredValue37)).spr_u3181_();
               float recoveredValue39 = -(recoveredValue38);
               recoveredValue41 = (float)(recoveredValue39);
               break joinrecoveredValue33;
            }
            }
               yield (float)(recoveredValue29);
            } }), (float)(recoveredValue41));
            com.spire.presentation.packages.sprsuja recoveredValue43 = ((com.spire.presentation.packages.sprqgp)(recoveredValue25)).spr_u2513__u2518_((com.spire.presentation.packages.sprsuja)(recoveredValue42));
            com.spire.presentation.packages.sprsuja recoveredValue44 = recoveredValue43;
            int[] recoveredValue45 = new int[1];
            int recoveredValue46 = arg2[recoveredValue7];
            recoveredValue45[0] = recoveredValue46;
            int recoveredValue47 = recoveredValue7 + (1);
            this.spr_u251D__u250D_((com.spire.presentation.packages.sprsuja)(recoveredValue44), (int[])(recoveredValue45), (java.lang.Float[])(null), (boolean)(arg4), (com.spire.presentation.packages.sprwbp)(arg5));
            int recoveredValue48 = (int)(recoveredValue47);
            float recoveredValue49 = (float)(recoveredValue24);
            java.util.Iterator recoveredValue50 = (java.util.Iterator)(recoveredValue6);
            recoveredValue7 = recoveredValue48;
            recoveredValue8 = recoveredValue49;
            recoveredValue9 = recoveredValue50;
            continue looprecoveredValue10;
         }
      }
   }

   private void spr_u2557__u2511_(com.spire.presentation.packages.sprthn arg0, com.spire.presentation.packages.sprpon[] arg1, com.spire.presentation.packages.sprayn arg2, com.spire.presentation.packages.sprvrx arg3, com.spire.presentation.packages.sprvrx arg4) {
      com.spire.presentation.packages.sprpon[] recoveredValue0 = arg1;
      int recoveredValue1 = arg1.length;
      int recoveredValue2 = recoveredValue1;
      int recoveredValue3 = 0;
      int recoveredValue4 = (int)(recoveredValue3);
      int recoveredValue5 = (int)(0);
      looprecoveredValue6: while (true) {
         if (recoveredValue5 >= recoveredValue2) {
            return;
         } else {
            com.spire.presentation.packages.sprpon recoveredValue7 = recoveredValue0[recoveredValue4];
            com.spire.presentation.packages.sprpon recoveredValue8 = recoveredValue7;
            int recoveredValue9 = ((com.spire.presentation.packages.sprpon)(recoveredValue7)).spr_u2584__u2508_();
            if (recoveredValue9 != 0) {
               java.lang.Integer[] recoveredValue10 = ((com.spire.presentation.packages.sprpon)(recoveredValue8)).spr_u2158__u2507_();
               int recoveredValue11 = recoveredValue10.length;
               int recoveredValue18;
               joinrecoveredValue12: {
         if (recoveredValue11 != 1) {
                  recoveredValue18 = (int)(1);
                  break joinrecoveredValue12;
               } else {
                  com.spire.presentation.packages.sprqjn[] recoveredValue14 = ((com.spire.presentation.packages.sprpon)(recoveredValue8)).spr_u2440__u2506_();
                  int recoveredValue15 = recoveredValue14.length;
                  if (recoveredValue15 == 1) {
                     recoveredValue18 = (int)(0);
                     break joinrecoveredValue12;
                  } else {
                     recoveredValue18 = (int)(1);
                     break joinrecoveredValue12;
                  }
               }
               }
               int recoveredValue19 = recoveredValue18;
               if (recoveredValue19 == 0) {
                  int recoveredValue20 = 0;
                  com.spire.presentation.packages.sprqjn[] recoveredValue21 = ((com.spire.presentation.packages.sprpon)(recoveredValue8)).spr_u2440__u2506_();
                  com.spire.presentation.packages.sprqjn[] recoveredValue22 = recoveredValue21;
                  int recoveredValue23 = recoveredValue21.length;
                  int recoveredValue24 = recoveredValue23;
                  int recoveredValue25 = 0;
                  int recoveredValue26 = (int)(recoveredValue20);
                  int recoveredValue27 = (int)(recoveredValue25);
                  int recoveredValue28 = (int)(0);
                  looprecoveredValue29: while (true) {
                     if (recoveredValue28 >= recoveredValue24) {
                        int recoveredValue30 = recoveredValue4 + (1);
                        int recoveredValue31 = (int)(recoveredValue30);
                        int recoveredValue32 = (int)(recoveredValue30);
                        recoveredValue4 = recoveredValue31;
                        recoveredValue5 = recoveredValue32;
                        continue looprecoveredValue6;
                     } else {
                        com.spire.presentation.packages.sprqjn recoveredValue33 = recoveredValue22[recoveredValue27];
                        com.spire.presentation.packages.sprqjn recoveredValue34 = recoveredValue33;
                        com.spire.presentation.packages.sprvqo recoveredValue35 = ((com.spire.presentation.packages.sprayn)(arg2)).spr_u06E9__u2508_();
                        int recoveredValue36 = ((com.spire.presentation.packages.sprqjn)(recoveredValue34)).spr_u257C__u2507_();
                        int recoveredValue37 = ((com.spire.presentation.packages.sprvqo)(recoveredValue35)).spr_u2018__u2525_((int)(recoveredValue36));
                        int recoveredValue38 = recoveredValue37;
                        java.lang.Integer[] recoveredValue39 = ((com.spire.presentation.packages.sprpon)(recoveredValue8)).spr_u2158__u2507_();
                        java.lang.Integer recoveredValue40 = recoveredValue39[recoveredValue26];
                        int recoveredValue41 = ((java.lang.Integer)(recoveredValue40)).intValue();
                        int recoveredValue42 = recoveredValue41;
                        com.spire.presentation.packages.sprvqo recoveredValue43 = ((com.spire.presentation.packages.sprayn)(arg2)).spr_u06E9__u2508_();
                        ((com.spire.presentation.packages.sprvqo)(recoveredValue43)).spr_u2327__u251D_((int)(recoveredValue42), (int)(recoveredValue38));
                        com.spire.presentation.packages.sprhhp recoveredValue44 = ((com.spire.presentation.packages.sprthn)(arg0)).spr_u250B__u00AC_();
                        com.spire.presentation.packages.sprfzo recoveredValue45 = ((com.spire.presentation.packages.sprhhp)(recoveredValue44)).spr_u251E__u2510_();
                        int recoveredValue46 = ((com.spire.presentation.packages.sprfzo)(recoveredValue45)).spr_u224C__u2524_();
                        com.spire.presentation.packages.sprhhp recoveredValue47 = ((com.spire.presentation.packages.sprthn)(arg0)).spr_u250B__u00AC_();
                        float recoveredValue48 = ((com.spire.presentation.packages.sprhhp)(recoveredValue47)).spr_u00AC__u2519_();
                        float recoveredValue49 = ((com.spire.presentation.packages.sprqjn)(recoveredValue34)).spr_u2526__u2508_((int)(recoveredValue46), (float)(recoveredValue48));
                        java.lang.Float recoveredValue50 = java.lang.Float.valueOf((float)(recoveredValue49));
                        boolean recoveredValue51 = ((com.spire.presentation.packages.sprvrx)(arg4)).add((java.lang.Object)(recoveredValue50));
                        int recoveredValue52 = recoveredValue26 + (1);
                        java.lang.Integer recoveredValue53 = java.lang.Integer.valueOf((int)(recoveredValue42));
                        boolean recoveredValue54 = ((com.spire.presentation.packages.sprvrx)(arg3)).add((java.lang.Object)(recoveredValue53));
                        int recoveredValue55 = recoveredValue27 + (1);
                        int recoveredValue56 = (int)(recoveredValue52);
                        int recoveredValue57 = (int)(recoveredValue55);
                        int recoveredValue58 = (int)(recoveredValue55);
                        recoveredValue26 = recoveredValue56;
                        recoveredValue27 = recoveredValue57;
                        recoveredValue28 = recoveredValue58;
                        continue looprecoveredValue29;
                     }
                  }
               } else {
                  int recoveredValue59 = 0;
                  int recoveredValue60 = (int)(recoveredValue59);
                  int recoveredValue61 = (int)(0);
                  looprecoveredValue62: while (true) {
                     com.spire.presentation.packages.sprqjn[] recoveredValue63 = ((com.spire.presentation.packages.sprpon)(recoveredValue8)).spr_u2440__u2506_();
                     int recoveredValue64 = recoveredValue63.length;
                     if (recoveredValue61 >= recoveredValue64) {
                        int recoveredValue65 = recoveredValue4 + (1);
                        int recoveredValue66 = (int)(recoveredValue65);
                        int recoveredValue67 = (int)(recoveredValue65);
                        recoveredValue4 = recoveredValue66;
                        recoveredValue5 = recoveredValue67;
                        continue looprecoveredValue6;
                     } else {
                        com.spire.presentation.packages.sprqjn[] recoveredValue68 = ((com.spire.presentation.packages.sprpon)(recoveredValue8)).spr_u2440__u2506_();
                        com.spire.presentation.packages.sprqjn recoveredValue69 = recoveredValue68[recoveredValue60];
                        com.spire.presentation.packages.sprqjn recoveredValue70 = recoveredValue69;
                        int recoveredValue71 = ((com.spire.presentation.packages.sprqjn)(recoveredValue69)).spr_u257C__u2507_();
                        int recoveredValue72 = recoveredValue71;
                        java.lang.Integer[] recoveredValue73 = ((com.spire.presentation.packages.sprpon)(recoveredValue8)).spr_u2158__u2507_();
                        int recoveredValue74 = recoveredValue73.length;
                        if (recoveredValue60 < recoveredValue74) {
                           com.spire.presentation.packages.sprqjn[] recoveredValue75 = ((com.spire.presentation.packages.sprpon)(recoveredValue8)).spr_u2440__u2506_();
                           int recoveredValue76 = recoveredValue75.length;
                           int recoveredValue77 = (recoveredValue76 - 1);
                           if (recoveredValue60 != recoveredValue77) {
                              int[] recoveredValue78 = new int[1];
                              java.lang.Integer[] recoveredValue79 = ((com.spire.presentation.packages.sprpon)(recoveredValue8)).spr_u2158__u2507_();
                              java.lang.Integer recoveredValue80 = recoveredValue79[recoveredValue60];
                              int recoveredValue81 = ((java.lang.Integer)(recoveredValue80)).intValue();
                              recoveredValue78[0] = recoveredValue81;
                              int[] recoveredValue82 = recoveredValue78;
                              com.spire.presentation.packages.sprvqo recoveredValue83 = ((com.spire.presentation.packages.sprayn)(arg2)).spr_u06E9__u2508_();
                              int recoveredValue84 = ((com.spire.presentation.packages.sprqjn)(recoveredValue70)).spr_u257C__u2507_();
                              int recoveredValue85 = ((com.spire.presentation.packages.sprvqo)(recoveredValue83)).spr_u2018__u2525_((int)(recoveredValue84));
                              int recoveredValue86 = recoveredValue85;
                              com.spire.presentation.packages.sprvqo recoveredValue87 = ((com.spire.presentation.packages.sprayn)(arg2)).spr_u06E9__u2508_();
                              int recoveredValue88 = ((com.spire.presentation.packages.sprvqo)(recoveredValue87)).spr_u215B__u2524_((int[])(recoveredValue82));
                              int recoveredValue89 = recoveredValue88;
                              com.spire.presentation.packages.sprvqo recoveredValue90 = ((com.spire.presentation.packages.sprayn)(arg2)).spr_u06E9__u2508_();
                              ((com.spire.presentation.packages.sprvqo)(recoveredValue90)).spr_u2327__u251D_((int)(recoveredValue89), (int)(recoveredValue86));
                              com.spire.presentation.packages.sprhhp recoveredValue91 = ((com.spire.presentation.packages.sprthn)(arg0)).spr_u250B__u00AC_();
                              com.spire.presentation.packages.sprfzo recoveredValue92 = ((com.spire.presentation.packages.sprhhp)(recoveredValue91)).spr_u251E__u2510_();
                              int recoveredValue93 = ((com.spire.presentation.packages.sprfzo)(recoveredValue92)).spr_u224C__u2524_();
                              com.spire.presentation.packages.sprhhp recoveredValue94 = ((com.spire.presentation.packages.sprthn)(arg0)).spr_u250B__u00AC_();
                              float recoveredValue95 = ((com.spire.presentation.packages.sprhhp)(recoveredValue94)).spr_u00AC__u2519_();
                              float recoveredValue96 = ((com.spire.presentation.packages.sprqjn)(recoveredValue70)).spr_u2526__u2508_((int)(recoveredValue93), (float)(recoveredValue95));
                              float recoveredValue97 = recoveredValue96;
                              java.lang.Float recoveredValue98 = java.lang.Float.valueOf((float)(recoveredValue96));
                              boolean recoveredValue99 = ((com.spire.presentation.packages.sprvrx)(arg4)).add((java.lang.Object)(recoveredValue98));
                              int recoveredValue100 = recoveredValue60 + (1);
                              java.lang.Integer recoveredValue101 = java.lang.Integer.valueOf((int)(recoveredValue89));
                              boolean recoveredValue102 = ((com.spire.presentation.packages.sprvrx)(arg3)).add((java.lang.Object)(recoveredValue101));
                              int recoveredValue103 = (int)(recoveredValue100);
                              int recoveredValue104 = (int)(recoveredValue100);
                              recoveredValue60 = recoveredValue103;
                              recoveredValue61 = recoveredValue104;
                              continue looprecoveredValue62;
                           } else {
                              java.lang.Integer[] recoveredValue105 = ((com.spire.presentation.packages.sprpon)(recoveredValue8)).spr_u2158__u2507_();
                              int recoveredValue106 = recoveredValue105.length;
                              int recoveredValue107 = (recoveredValue106 - recoveredValue60);
                              int[] recoveredValue108 = new int[recoveredValue107];
                              int[] recoveredValue109 = recoveredValue108;
                              int recoveredValue110 = 0;
                              int recoveredValue111 = (int)(recoveredValue110);
                              int recoveredValue112 = (int)(0);
                              looprecoveredValue113: while (true) {
                                 int recoveredValue114 = recoveredValue109.length;
                                 if (recoveredValue112 >= recoveredValue114) {
                                    com.spire.presentation.packages.sprvqo recoveredValue115 = ((com.spire.presentation.packages.sprayn)(arg2)).spr_u06E9__u2508_();
                                    int recoveredValue116 = ((com.spire.presentation.packages.sprqjn)(recoveredValue70)).spr_u257C__u2507_();
                                    int recoveredValue117 = ((com.spire.presentation.packages.sprvqo)(recoveredValue115)).spr_u2018__u2525_((int)(recoveredValue116));
                                    int recoveredValue118 = recoveredValue117;
                                    com.spire.presentation.packages.sprvqo recoveredValue119 = ((com.spire.presentation.packages.sprayn)(arg2)).spr_u06E9__u2508_();
                                    int recoveredValue120 = ((com.spire.presentation.packages.sprvqo)(recoveredValue119)).spr_u215B__u2524_((int[])(recoveredValue109));
                                    int recoveredValue121 = recoveredValue120;
                                    com.spire.presentation.packages.sprvqo recoveredValue122 = ((com.spire.presentation.packages.sprayn)(arg2)).spr_u06E9__u2508_();
                                    ((com.spire.presentation.packages.sprvqo)(recoveredValue122)).spr_u2327__u251D_((int)(recoveredValue121), (int)(recoveredValue118));
                                    com.spire.presentation.packages.sprhhp recoveredValue123 = ((com.spire.presentation.packages.sprthn)(arg0)).spr_u250B__u00AC_();
                                    com.spire.presentation.packages.sprfzo recoveredValue124 = ((com.spire.presentation.packages.sprhhp)(recoveredValue123)).spr_u251E__u2510_();
                                    int recoveredValue125 = ((com.spire.presentation.packages.sprfzo)(recoveredValue124)).spr_u224C__u2524_();
                                    com.spire.presentation.packages.sprhhp recoveredValue126 = ((com.spire.presentation.packages.sprthn)(arg0)).spr_u250B__u00AC_();
                                    float recoveredValue127 = ((com.spire.presentation.packages.sprhhp)(recoveredValue126)).spr_u00AC__u2519_();
                                    float recoveredValue128 = ((com.spire.presentation.packages.sprqjn)(recoveredValue70)).spr_u2526__u2508_((int)(recoveredValue125), (float)(recoveredValue127));
                                    float recoveredValue129 = recoveredValue128;
                                    java.lang.Float recoveredValue130 = java.lang.Float.valueOf((float)(recoveredValue128));
                                    boolean recoveredValue131 = ((com.spire.presentation.packages.sprvrx)(arg4)).add((java.lang.Object)(recoveredValue130));
                                    int recoveredValue132 = recoveredValue60 + (1);
                                    java.lang.Integer recoveredValue133 = java.lang.Integer.valueOf((int)(recoveredValue121));
                                    boolean recoveredValue134 = ((com.spire.presentation.packages.sprvrx)(arg3)).add((java.lang.Object)(recoveredValue133));
                                    int recoveredValue135 = (int)(recoveredValue132);
                                    int recoveredValue136 = (int)(recoveredValue132);
                                    recoveredValue60 = recoveredValue135;
                                    recoveredValue61 = recoveredValue136;
                                    continue looprecoveredValue62;
                                 } else {
                                    java.lang.Integer[] recoveredValue137 = ((com.spire.presentation.packages.sprpon)(recoveredValue8)).spr_u2158__u2507_();
                                    int recoveredValue138 = (recoveredValue60 + recoveredValue111);
                                    java.lang.Integer recoveredValue139 = recoveredValue137[recoveredValue138];
                                    int recoveredValue140 = ((java.lang.Integer)(recoveredValue139)).intValue();
                                    int recoveredValue141 = recoveredValue111 + (1);
                                    recoveredValue109[recoveredValue111] = recoveredValue140;
                                    int recoveredValue142 = (int)(recoveredValue141);
                                    int recoveredValue143 = (int)(recoveredValue141);
                                    recoveredValue111 = recoveredValue142;
                                    recoveredValue112 = recoveredValue143;
                                    continue looprecoveredValue113;
                                 }
                              }
                           }
                        } else {
                           int[] recoveredValue144 = new int[1];
                           java.lang.Integer[] recoveredValue145 = ((com.spire.presentation.packages.sprpon)(recoveredValue8)).spr_u2158__u2507_();
                           java.lang.Integer[] recoveredValue146 = ((com.spire.presentation.packages.sprpon)(recoveredValue8)).spr_u2158__u2507_();
                           int recoveredValue147 = recoveredValue146.length;
                           int recoveredValue148 = (recoveredValue147 - 1);
                           java.lang.Integer recoveredValue149 = recoveredValue145[recoveredValue148];
                           int recoveredValue150 = ((java.lang.Integer)(recoveredValue149)).intValue();
                           recoveredValue144[0] = recoveredValue150;
                           int[] recoveredValue151 = recoveredValue144;
                           com.spire.presentation.packages.sprvqo recoveredValue152 = ((com.spire.presentation.packages.sprayn)(arg2)).spr_u06E9__u2508_();
                           int recoveredValue153 = ((com.spire.presentation.packages.sprqjn)(recoveredValue70)).spr_u257C__u2507_();
                           int recoveredValue154 = ((com.spire.presentation.packages.sprvqo)(recoveredValue152)).spr_u2018__u2525_((int)(recoveredValue153));
                           int recoveredValue155 = recoveredValue154;
                           com.spire.presentation.packages.sprvqo recoveredValue156 = ((com.spire.presentation.packages.sprayn)(arg2)).spr_u06E9__u2508_();
                           int recoveredValue157 = ((com.spire.presentation.packages.sprvqo)(recoveredValue156)).spr_u215B__u2524_((int[])(recoveredValue151));
                           int recoveredValue158 = recoveredValue157;
                           com.spire.presentation.packages.sprvqo recoveredValue159 = ((com.spire.presentation.packages.sprayn)(arg2)).spr_u06E9__u2508_();
                           ((com.spire.presentation.packages.sprvqo)(recoveredValue159)).spr_u2327__u251D_((int)(recoveredValue158), (int)(recoveredValue155));
                           com.spire.presentation.packages.sprhhp recoveredValue160 = ((com.spire.presentation.packages.sprthn)(arg0)).spr_u250B__u00AC_();
                           com.spire.presentation.packages.sprfzo recoveredValue161 = ((com.spire.presentation.packages.sprhhp)(recoveredValue160)).spr_u251E__u2510_();
                           int recoveredValue162 = ((com.spire.presentation.packages.sprfzo)(recoveredValue161)).spr_u224C__u2524_();
                           com.spire.presentation.packages.sprhhp recoveredValue163 = ((com.spire.presentation.packages.sprthn)(arg0)).spr_u250B__u00AC_();
                           float recoveredValue164 = ((com.spire.presentation.packages.sprhhp)(recoveredValue163)).spr_u00AC__u2519_();
                           float recoveredValue165 = ((com.spire.presentation.packages.sprqjn)(recoveredValue70)).spr_u2526__u2508_((int)(recoveredValue162), (float)(recoveredValue164));
                           float recoveredValue166 = recoveredValue165;
                           java.lang.Float recoveredValue167 = java.lang.Float.valueOf((float)(recoveredValue165));
                           boolean recoveredValue168 = ((com.spire.presentation.packages.sprvrx)(arg4)).add((java.lang.Object)(recoveredValue167));
                           int recoveredValue169 = recoveredValue60 + (1);
                           java.lang.Integer recoveredValue170 = java.lang.Integer.valueOf((int)(recoveredValue158));
                           boolean recoveredValue171 = ((com.spire.presentation.packages.sprvrx)(arg3)).add((java.lang.Object)(recoveredValue170));
                           int recoveredValue172 = (int)(recoveredValue169);
                           int recoveredValue173 = (int)(recoveredValue169);
                           recoveredValue60 = recoveredValue172;
                           recoveredValue61 = recoveredValue173;
                           continue looprecoveredValue62;
                        }
                     }
                  }
               }
            } else {
               int recoveredValue174 = recoveredValue4 + (1);
               int recoveredValue175 = (int)(recoveredValue174);
               int recoveredValue176 = (int)(recoveredValue174);
               recoveredValue4 = recoveredValue175;
               recoveredValue5 = recoveredValue176;
               continue looprecoveredValue6;
            }
         }
      }
   }
}
