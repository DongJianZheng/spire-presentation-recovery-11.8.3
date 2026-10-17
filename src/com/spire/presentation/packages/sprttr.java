package com.spire.presentation.packages;

import java.util.ArrayList;

public abstract class sprttr extends sprwyr {
   @Override
   public sprrsr[] spr_u222E__u2543_/* $VF was: spr∮╃ */(sprvrx<sprnxr> sprvrx) {
      sprzxr[] asprzxr = this.spr_u2504__u2543_/* $VF was: spr┄╃ */();
      int[] aint = spr_u2535__u2543_/* $VF was: spr┵╃ */(sprvrx.size(), asprzxr.length);
      double a;
      if ((a = this.spr_u25A4__u2543_/* $VF was: spr▤╃ */(sprvrx, asprzxr, aint)) < 1.0) {
         this.spr_u2247__u2544_/* $VF was: spr≇╄ */(sprvrx, a);
      }

      ArrayList arraylist = new ArrayList();
      int i = 0;

      int ax;
      for (int j2 = ax = 0; j2 < asprzxr.length; j2 = ++ax) {
         sprzxr sprzxr = asprzxr[ax];
         int k = aint[ax];
         double d1 = 0.0;
         double d2 = 0.0;

         int axx;
         for (int k1 = axx = 0; k1 < k; k1 = ++axx) {
            sprnxr sprnxr = (sprnxr)sprvrx.get(i + axx);
            d1 += sprnxr.spr_u2584__u2543_/* $VF was: spr▄╃ */();
            if (sprnxr.spr_u253D__u2509_/* $VF was: spr┽┉ */() > d2) {
               d2 = sprnxr.spr_u253D__u2509_/* $VF was: spr┽┉ */();
            }
         }

         if (ax == 2) {
            d1 *= -1.0;
         } else if (ax == 1 && k > 1) {
            d1 *= 0.75;
         }

         for (int l1 = axx = 0; l1 < k; l1 = ++axx) {
            sprnxr sprnxr = (sprnxr)sprvrx.get(i);
            d1 += ax == 2 ? sprnxr.spr_u2584__u2543_/* $VF was: spr▄╃ */() : -sprnxr.spr_u2584__u2543_/* $VF was: spr▄╃ */();
            sprrsr[] axxx;
            int i1 = (axxx = this.spr_u2533__u2543_/* $VF was: spr┳╃ */(sprnxr, sprzxr.spr_u2538__u2545_/* $VF was: spr┸╅ */(d1), d2)).length;

            int axxxx;
            for (int i2 = axxxx = 0; i2 < i1; i2 = axxxx) {
               sprrsr axxxxx = axxx[axxxx];
               axxxx++;
               arraylist.add(axxxxx);
            }

            i++;
         }
      }

      sprrsr[] asprrsr1 = new sprrsr[0];
      boolean flag = true;
      return (com.spire.presentation.packages.sprrsr[])arraylist.toArray(asprrsr1);
   }

   private double spr_u25A4__u2543_(com.spire.presentation.packages.sprdz<com.spire.presentation.packages.sprnxr> arg0, com.spire.presentation.packages.sprzxr[] arg1, int[] arg2) {
      double recoveredValue0 = 1.0D;
      int recoveredValue1 = 0;
      int recoveredValue2 = 0;
      double recoveredValue3 = (double)(recoveredValue0);
      int recoveredValue4 = (int)(recoveredValue1);
      int recoveredValue5 = (int)(recoveredValue2);
      int recoveredValue6 = (int)(0);
      looprecoveredValue7: while (true) {
         int recoveredValue8 = arg1.length;
         if (recoveredValue6 >= recoveredValue8) {
            return (double)(recoveredValue3);
         } else {
            com.spire.presentation.packages.sprzxr recoveredValue9 = arg1[recoveredValue5];
            com.spire.presentation.packages.sprzxr recoveredValue10 = recoveredValue9;
            int recoveredValue11 = arg2[recoveredValue5];
            int recoveredValue12 = recoveredValue11;
            int recoveredValue13 = 0;
            double recoveredValue14 = (double)(recoveredValue3);
            int recoveredValue15 = (int)(recoveredValue4);
            int recoveredValue16 = (int)(recoveredValue13);
            int recoveredValue17 = (int)(0);
            looprecoveredValue18: while (true) {
               if (recoveredValue17 >= recoveredValue12) {
                  int recoveredValue19 = recoveredValue5 + (1);
                  double recoveredValue20 = (double)(recoveredValue14);
                  int recoveredValue21 = (int)(recoveredValue15);
                  int recoveredValue22 = (int)(recoveredValue19);
                  int recoveredValue23 = (int)(recoveredValue19);
                  recoveredValue3 = recoveredValue20;
                  recoveredValue4 = recoveredValue21;
                  recoveredValue5 = recoveredValue22;
                  recoveredValue6 = recoveredValue23;
                  continue looprecoveredValue7;
               } else {
                  java.lang.Object recoveredValue24 = ((com.spire.presentation.packages.sprdz)(arg0)).spr_u232C__u00A9_((int)(recoveredValue15));
                  com.spire.presentation.packages.sprnxr recoveredValue25 = (com.spire.presentation.packages.sprnxr)(recoveredValue24);
                  com.spire.presentation.packages.sprnxr recoveredValue26 = recoveredValue25;
                  double recoveredValue27 = ((com.spire.presentation.packages.sprzxr)(recoveredValue10)).spr_u2031__u2013_();
                  double recoveredValue28 = ((com.spire.presentation.packages.sprnxr)(recoveredValue26)).spr_u2508__u2543_();
                  double recoveredValue29 = (recoveredValue27 / recoveredValue28);
                  double recoveredValue30 = recoveredValue29;
                  int recoveredValue31 = (recoveredValue29 < recoveredValue14 ? -1 : recoveredValue29 == recoveredValue14 ? 0 : 1);
                  if (recoveredValue31 >= 0) {
                     int recoveredValue32 = recoveredValue15 + (1);
                     int recoveredValue33 = recoveredValue16 + (1);
                     double recoveredValue34 = (double)(recoveredValue14);
                     int recoveredValue35 = (int)(recoveredValue32);
                     int recoveredValue36 = (int)(recoveredValue33);
                     int recoveredValue37 = (int)(recoveredValue33);
                     recoveredValue14 = recoveredValue34;
                     recoveredValue15 = recoveredValue35;
                     recoveredValue16 = recoveredValue36;
                     recoveredValue17 = recoveredValue37;
                     continue looprecoveredValue18;
                  } else {
                     double recoveredValue38 = recoveredValue30;
                     int recoveredValue39 = recoveredValue15 + (1);
                     int recoveredValue40 = recoveredValue16 + (1);
                     double recoveredValue41 = (double)(recoveredValue38);
                     int recoveredValue42 = (int)(recoveredValue39);
                     int recoveredValue43 = (int)(recoveredValue40);
                     int recoveredValue44 = (int)(recoveredValue40);
                     recoveredValue14 = recoveredValue41;
                     recoveredValue15 = recoveredValue42;
                     recoveredValue16 = recoveredValue43;
                     recoveredValue17 = recoveredValue44;
                     continue looprecoveredValue18;
                  }
               }
            }
         }
      }
   }

   private void spr_u2247__u2544_(com.spire.presentation.packages.sprvrx<com.spire.presentation.packages.sprnxr> arg0, double arg1) {
      com.spire.presentation.packages.sprnxr recoveredValue0 = com.spire.presentation.packages.sprnxr.spr_u25D0__u2543_((com.spire.presentation.packages.sproq)(arg0));
      com.spire.presentation.packages.sprbbs recoveredValue1 = ((com.spire.presentation.packages.sprnxr)(recoveredValue0)).spr_u2122__u2013_();
      com.spire.presentation.packages.sprfcs recoveredValue2 = ((com.spire.presentation.packages.sprbbs)(recoveredValue1)).spr_u250F__u232E_();
      com.spire.presentation.packages.sprfcs recoveredValue3 = recoveredValue2;
      java.util.Iterator recoveredValue4 = ((java.lang.Iterable)(arg0)).iterator();
      java.util.Iterator recoveredValue5 = recoveredValue4;
      java.util.Iterator recoveredValue6 = (java.util.Iterator)(recoveredValue4);
      looprecoveredValue7: while (true) {
         boolean recoveredValue8 = ((java.util.Iterator)(recoveredValue6)).hasNext();
         if ((recoveredValue8 ? 1 : 0) == 0) {
            return;
         } else {
            java.lang.Object recoveredValue9 = ((java.util.Iterator)(recoveredValue5)).next();
            com.spire.presentation.packages.sprnxr recoveredValue10 = (com.spire.presentation.packages.sprnxr)(recoveredValue9);
            ((com.spire.presentation.packages.sprnxr)(recoveredValue10)).spr_u2021__u2544_((com.spire.presentation.packages.sprfcs)(recoveredValue3), (double)(arg1));
            java.util.Iterator recoveredValue11 = (java.util.Iterator)(recoveredValue5);
            recoveredValue6 = recoveredValue11;
            continue looprecoveredValue7;
         }
      }
   }

   private com.spire.presentation.packages.sprrsr[] spr_u2533__u2543_(com.spire.presentation.packages.sprnxr arg0, com.spire.presentation.packages.sprzxr arg1, double arg2) {
      java.util.ArrayList recoveredValue1 = new java.util.ArrayList();
      java.util.ArrayList recoveredValue2 = recoveredValue1;
      double recoveredValue3 = 0.0D;
      com.spire.presentation.packages.sprmwr recoveredValue4 = ((com.spire.presentation.packages.sprnxr)(arg0)).spr_u2526__u00AC_();
      com.spire.presentation.packages.sprmwr recoveredValue5 = com.spire.presentation.packages.sprmwr.spr_u201D_;
      if (((java.lang.Object)(recoveredValue4)) != ((java.lang.Object)(recoveredValue5))) {
         com.spire.presentation.packages.sprmwr recoveredValue6 = ((com.spire.presentation.packages.sprnxr)(arg0)).spr_u2526__u00AC_();
         com.spire.presentation.packages.sprmwr recoveredValue7 = com.spire.presentation.packages.sprmwr.spr_u2020_;
         if (((java.lang.Object)(recoveredValue6)) != ((java.lang.Object)(recoveredValue7))) {
            com.spire.presentation.packages.sprubs recoveredValue15 = new com.spire.presentation.packages.sprubs((double)((((com.spire.presentation.packages.spryxr)((((com.spire.presentation.packages.sprgms)((((com.spire.presentation.packages.sprttr)(this)).spr_u2514__u2544_()))).spr_u257B__u00A7_()))).spr_u2546__uFEFF__u2014_())), (double)((((com.spire.presentation.packages.spryxr)((((com.spire.presentation.packages.sprgms)((((com.spire.presentation.packages.sprttr)(this)).spr_u2514__u2544_()))).spr_u257B__u00A7_()))).spr_u3181_())));
            com.spire.presentation.packages.sprubs recoveredValue16 = recoveredValue15;
            com.spire.presentation.packages.sprctr[] recoveredValue17 = ((com.spire.presentation.packages.sprnxr)(arg0)).spr_u258C__u2543_();
            com.spire.presentation.packages.sprctr[] recoveredValue18 = recoveredValue17;
            int recoveredValue19 = recoveredValue17.length;
            int recoveredValue20 = recoveredValue19;
            int recoveredValue21 = 0;
            double recoveredValue22 = (double)(recoveredValue3);
            int recoveredValue23 = (int)(recoveredValue21);
            int recoveredValue24 = (int)(0);
            looprecoveredValue25: while (true) {
               if (recoveredValue24 >= recoveredValue20) {
                  com.spire.presentation.packages.sprrsr[] recoveredValue26 = new com.spire.presentation.packages.sprrsr[0];
                  java.lang.Object[] recoveredValue27 = ((java.util.ArrayList)(recoveredValue2)).toArray((java.lang.Object[])(recoveredValue26));
                  com.spire.presentation.packages.sprrsr[] recoveredValue28 = (com.spire.presentation.packages.sprrsr[])(recoveredValue27);
                  com.spire.presentation.packages.sprrsr[] recoveredValue29 = (com.spire.presentation.packages.sprrsr[])(recoveredValue28);
                  return (com.spire.presentation.packages.sprrsr[])(recoveredValue29);
               } else {
                  com.spire.presentation.packages.sprctr recoveredValue30 = recoveredValue18[recoveredValue23];
                  com.spire.presentation.packages.sprctr recoveredValue31 = recoveredValue30;
                  double recoveredValue32 = ((com.spire.presentation.packages.sprzxr)(arg1)).spr_u2031__u2013_();
                  double recoveredValue33 = (recoveredValue22 / recoveredValue32);
                  double recoveredValue34 = recoveredValue33;
                  com.spire.presentation.packages.sprbbs recoveredValue35 = ((com.spire.presentation.packages.sprctr)(recoveredValue31)).spr_u2122__u2013_();
                  double recoveredValue36 = ((com.spire.presentation.packages.sprbbs)(recoveredValue35)).spr_u222B__u00AC_();
                  double recoveredValue37 = (recoveredValue36 / 2.0D);
                  double recoveredValue38 = (recoveredValue22 + recoveredValue37);
                  double recoveredValue39 = ((com.spire.presentation.packages.sprzxr)(arg1)).spr_u2031__u2013_();
                  double recoveredValue40 = (recoveredValue38 / recoveredValue39);
                  double recoveredValue41 = recoveredValue40;
                  com.spire.presentation.packages.sprfcs recoveredValue42 = ((com.spire.presentation.packages.sprzxr)(arg1)).spr_u258E__u2544_((double)(recoveredValue41));
                  com.spire.presentation.packages.sprfcs recoveredValue43 = recoveredValue42;
                  com.spire.presentation.packages.sprubs recoveredValue44 = ((com.spire.presentation.packages.sprzxr)(arg1)).spr_u2523__u2545_((double)(recoveredValue41), (double)(1.0D), (boolean)(((1 & 1) != 0)));
                  com.spire.presentation.packages.sprubs recoveredValue45 = recoveredValue44;
                  com.spire.presentation.packages.sprubs recoveredValue46 = ((com.spire.presentation.packages.sprubs)(recoveredValue44)).spr_u2502__u2544_();
                  com.spire.presentation.packages.sprubs recoveredValue47 = com.spire.presentation.packages.sprubs.spr_u251B__u2544_((com.spire.presentation.packages.sprubs)(recoveredValue46));
                  com.spire.presentation.packages.sprubs recoveredValue48 = recoveredValue47;
                  com.spire.presentation.packages.sprfcs recoveredValue49 = com.spire.presentation.packages.sprubs.spr_u2595__u2543_((com.spire.presentation.packages.sprfcs)(recoveredValue43), (com.spire.presentation.packages.sprubs)(recoveredValue16));
                  com.spire.presentation.packages.sprfcs recoveredValue50 = recoveredValue49;
                  com.spire.presentation.packages.sprrsr recoveredValue51 = ((com.spire.presentation.packages.sprctr)(recoveredValue31)).spr_u244A__u2545_();
                  com.spire.presentation.packages.sprrks recoveredValue52 = ((com.spire.presentation.packages.sprrsr)(recoveredValue51)).spr_u2159__u2544_();
                  com.spire.presentation.packages.sprxls[] recoveredValue53 = ((com.spire.presentation.packages.sprrks)(recoveredValue52)).spr_u258C__u2543_();
                  com.spire.presentation.packages.sprxls[] recoveredValue54 = recoveredValue53;
                  int recoveredValue55 = 0;
                  int recoveredValue56 = (int)(recoveredValue55);
                  int recoveredValue57 = (int)(0);
                  looprecoveredValue58: while (true) {
                     int recoveredValue59 = recoveredValue54.length;
                     if (recoveredValue57 >= recoveredValue59) {
                        com.spire.presentation.packages.sprrsr recoveredValue60 = ((com.spire.presentation.packages.sprctr)(recoveredValue31)).spr_u244A__u2545_();
                        boolean recoveredValue61 = ((java.util.ArrayList)(recoveredValue2)).add((java.lang.Object)(recoveredValue60));
                        com.spire.presentation.packages.sprbbs recoveredValue62 = ((com.spire.presentation.packages.sprctr)(recoveredValue31)).spr_u2122__u2013_();
                        int recoveredValue63 = recoveredValue23 + (1);
                        double recoveredValue64 = ((com.spire.presentation.packages.sprbbs)(recoveredValue62)).spr_u222B__u00AC_();
                        double recoveredValue65 = (recoveredValue22 + recoveredValue64);
                        double recoveredValue66 = recoveredValue65;
                        double recoveredValue67 = (double)(recoveredValue66);
                        int recoveredValue68 = (int)(recoveredValue63);
                        int recoveredValue69 = (int)(recoveredValue63);
                        recoveredValue22 = recoveredValue67;
                        recoveredValue23 = recoveredValue68;
                        recoveredValue24 = recoveredValue69;
                        continue looprecoveredValue25;
                     } else {
                        com.spire.presentation.packages.sprxls recoveredValue70 = recoveredValue54[recoveredValue56];
                        com.spire.presentation.packages.sprxls recoveredValue71 = recoveredValue70;
                        com.spire.presentation.packages.sprfcs recoveredValue84 = new com.spire.presentation.packages.sprfcs((double)((((((com.spire.presentation.packages.sprbbs)((((com.spire.presentation.packages.sprctr)(recoveredValue31)).spr_u2122__u2013_()))).spr_u2580__u2509_()) + (((((com.spire.presentation.packages.sprbbs)((((com.spire.presentation.packages.sprctr)(recoveredValue31)).spr_u2122__u2013_()))).spr_u222B__u00AC_()) / 2.0D))))), (double)((((((com.spire.presentation.packages.sprbbs)((((com.spire.presentation.packages.sprctr)(recoveredValue31)).spr_u2122__u2013_()))).spr_u2518__u250A_()) - ((((arg2 * 127.0D)) * 0.5D))))));
                        com.spire.presentation.packages.sprfcs recoveredValue85 = recoveredValue84;
                        int recoveredValue86 = 0;
                        int recoveredValue87 = (int)(recoveredValue86);
                        int recoveredValue88 = (int)(0);
                        looprecoveredValue89: while (true) {
                           int recoveredValue90 = ((com.spire.presentation.packages.sprxls)(recoveredValue71)).spr_uFEFF__u2014__u2557_();
                           if (recoveredValue88 >= recoveredValue90) {
                              int recoveredValue91 = recoveredValue56 + (1);
                              int recoveredValue92 = (int)(recoveredValue91);
                              int recoveredValue93 = (int)(recoveredValue91);
                              recoveredValue56 = recoveredValue92;
                              recoveredValue57 = recoveredValue93;
                              continue looprecoveredValue58;
                           } else {
                              com.spire.presentation.packages.sprfcs recoveredValue94 = ((com.spire.presentation.packages.sprxls)(recoveredValue71)).spr_u2534_((int)(recoveredValue87));
                              com.spire.presentation.packages.sprubs recoveredValue95 = com.spire.presentation.packages.sprfcs.spr_u244A__u2543_((com.spire.presentation.packages.sprfcs)(recoveredValue85), (com.spire.presentation.packages.sprfcs)(recoveredValue94));
                              com.spire.presentation.packages.sprubs recoveredValue96 = recoveredValue95;
                              double recoveredValue97 = ((com.spire.presentation.packages.sprubs)(recoveredValue96)).spr_u2595__u253E_();
                              com.spire.presentation.packages.sprubs recoveredValue98 = com.spire.presentation.packages.sprubs.spr_u2583__u2543_((com.spire.presentation.packages.sprubs)(recoveredValue48), (double)(recoveredValue97));
                              double recoveredValue99 = ((com.spire.presentation.packages.sprubs)(recoveredValue96)).spr_u3180__u253D_();
                              com.spire.presentation.packages.sprubs recoveredValue100 = com.spire.presentation.packages.sprubs.spr_u2583__u2543_((com.spire.presentation.packages.sprubs)(recoveredValue45), (double)(recoveredValue99));
                              com.spire.presentation.packages.sprubs recoveredValue101 = com.spire.presentation.packages.sprubs.spr_u06E9__u2543_((com.spire.presentation.packages.sprubs)(recoveredValue98), (com.spire.presentation.packages.sprubs)(recoveredValue100));
                              com.spire.presentation.packages.sprubs recoveredValue102 = recoveredValue101;
                              int recoveredValue103 = recoveredValue87 + (1);
                              com.spire.presentation.packages.sprfcs recoveredValue104 = com.spire.presentation.packages.sprubs.spr_u2595__u2543_((com.spire.presentation.packages.sprfcs)(recoveredValue50), (com.spire.presentation.packages.sprubs)(recoveredValue102));
                              ((com.spire.presentation.packages.sprxls)(recoveredValue71)).spr_u25A4__u2546_((int)(recoveredValue87), (com.spire.presentation.packages.sprfcs)(recoveredValue104));
                              int recoveredValue105 = (int)(recoveredValue103);
                              int recoveredValue106 = (int)(recoveredValue103);
                              recoveredValue87 = recoveredValue105;
                              recoveredValue88 = recoveredValue106;
                              continue looprecoveredValue89;
                           }
                        }
                     }
                  }
               }
            }
         } else {
            double recoveredValue107 = ((com.spire.presentation.packages.sprzxr)(arg1)).spr_u2031__u2013_();
            double recoveredValue108 = ((com.spire.presentation.packages.sprnxr)(arg0)).spr_u2508__u2543_();
            double recoveredValue109 = (recoveredValue107 - recoveredValue108);
            double recoveredValue110 = recoveredValue109;
            com.spire.presentation.packages.sprubs recoveredValue118 = new com.spire.presentation.packages.sprubs((double)((((com.spire.presentation.packages.spryxr)((((com.spire.presentation.packages.sprgms)((((com.spire.presentation.packages.sprttr)(this)).spr_u2514__u2544_()))).spr_u257B__u00A7_()))).spr_u2546__uFEFF__u2014_())), (double)((((com.spire.presentation.packages.spryxr)((((com.spire.presentation.packages.sprgms)((((com.spire.presentation.packages.sprttr)(this)).spr_u2514__u2544_()))).spr_u257B__u00A7_()))).spr_u3181_())));
            com.spire.presentation.packages.sprubs recoveredValue119 = recoveredValue118;
            com.spire.presentation.packages.sprctr[] recoveredValue120 = ((com.spire.presentation.packages.sprnxr)(arg0)).spr_u258C__u2543_();
            com.spire.presentation.packages.sprctr[] recoveredValue121 = recoveredValue120;
            int recoveredValue122 = recoveredValue120.length;
            int recoveredValue123 = recoveredValue122;
            int recoveredValue124 = 0;
            double recoveredValue125 = (double)(recoveredValue110);
            int recoveredValue126 = (int)(recoveredValue124);
            int recoveredValue127 = (int)(0);
            looprecoveredValue128: while (true) {
               if (recoveredValue127 >= recoveredValue123) {
                  com.spire.presentation.packages.sprrsr[] recoveredValue129 = new com.spire.presentation.packages.sprrsr[0];
                  java.lang.Object[] recoveredValue130 = ((java.util.ArrayList)(recoveredValue2)).toArray((java.lang.Object[])(recoveredValue129));
                  com.spire.presentation.packages.sprrsr[] recoveredValue131 = (com.spire.presentation.packages.sprrsr[])(recoveredValue130);
                  com.spire.presentation.packages.sprrsr[] recoveredValue132 = (com.spire.presentation.packages.sprrsr[])(recoveredValue131);
                  return (com.spire.presentation.packages.sprrsr[])(recoveredValue132);
               } else {
                  com.spire.presentation.packages.sprctr recoveredValue133 = recoveredValue121[recoveredValue126];
                  com.spire.presentation.packages.sprctr recoveredValue134 = recoveredValue133;
                  double recoveredValue135 = ((com.spire.presentation.packages.sprzxr)(arg1)).spr_u2031__u2013_();
                  double recoveredValue136 = (recoveredValue125 / recoveredValue135);
                  double recoveredValue137 = recoveredValue136;
                  com.spire.presentation.packages.sprbbs recoveredValue138 = ((com.spire.presentation.packages.sprctr)(recoveredValue134)).spr_u2122__u2013_();
                  double recoveredValue139 = ((com.spire.presentation.packages.sprbbs)(recoveredValue138)).spr_u222B__u00AC_();
                  double recoveredValue140 = (recoveredValue139 / 2.0D);
                  double recoveredValue141 = (recoveredValue125 + recoveredValue140);
                  double recoveredValue142 = ((com.spire.presentation.packages.sprzxr)(arg1)).spr_u2031__u2013_();
                  double recoveredValue143 = (recoveredValue141 / recoveredValue142);
                  double recoveredValue144 = recoveredValue143;
                  com.spire.presentation.packages.sprfcs recoveredValue145 = ((com.spire.presentation.packages.sprzxr)(arg1)).spr_u258E__u2544_((double)(recoveredValue144));
                  com.spire.presentation.packages.sprfcs recoveredValue146 = recoveredValue145;
                  com.spire.presentation.packages.sprubs recoveredValue147 = ((com.spire.presentation.packages.sprzxr)(arg1)).spr_u2523__u2545_((double)(recoveredValue144), (double)(1.0D), (boolean)(((1 & 1) != 0)));
                  com.spire.presentation.packages.sprubs recoveredValue148 = recoveredValue147;
                  com.spire.presentation.packages.sprubs recoveredValue149 = ((com.spire.presentation.packages.sprubs)(recoveredValue147)).spr_u2502__u2544_();
                  com.spire.presentation.packages.sprubs recoveredValue150 = com.spire.presentation.packages.sprubs.spr_u251B__u2544_((com.spire.presentation.packages.sprubs)(recoveredValue149));
                  com.spire.presentation.packages.sprubs recoveredValue151 = recoveredValue150;
                  com.spire.presentation.packages.sprfcs recoveredValue152 = com.spire.presentation.packages.sprubs.spr_u2595__u2543_((com.spire.presentation.packages.sprfcs)(recoveredValue146), (com.spire.presentation.packages.sprubs)(recoveredValue119));
                  com.spire.presentation.packages.sprfcs recoveredValue153 = recoveredValue152;
                  com.spire.presentation.packages.sprrsr recoveredValue154 = ((com.spire.presentation.packages.sprctr)(recoveredValue134)).spr_u244A__u2545_();
                  com.spire.presentation.packages.sprrks recoveredValue155 = ((com.spire.presentation.packages.sprrsr)(recoveredValue154)).spr_u2159__u2544_();
                  com.spire.presentation.packages.sprxls[] recoveredValue156 = ((com.spire.presentation.packages.sprrks)(recoveredValue155)).spr_u258C__u2543_();
                  com.spire.presentation.packages.sprxls[] recoveredValue157 = recoveredValue156;
                  int recoveredValue158 = 0;
                  int recoveredValue159 = (int)(recoveredValue158);
                  int recoveredValue160 = (int)(0);
                  looprecoveredValue161: while (true) {
                     int recoveredValue162 = recoveredValue157.length;
                     if (recoveredValue160 >= recoveredValue162) {
                        com.spire.presentation.packages.sprrsr recoveredValue163 = ((com.spire.presentation.packages.sprctr)(recoveredValue134)).spr_u244A__u2545_();
                        boolean recoveredValue164 = ((java.util.ArrayList)(recoveredValue2)).add((java.lang.Object)(recoveredValue163));
                        com.spire.presentation.packages.sprbbs recoveredValue165 = ((com.spire.presentation.packages.sprctr)(recoveredValue134)).spr_u2122__u2013_();
                        int recoveredValue166 = recoveredValue126 + (1);
                        double recoveredValue167 = ((com.spire.presentation.packages.sprbbs)(recoveredValue165)).spr_u222B__u00AC_();
                        double recoveredValue168 = (recoveredValue125 + recoveredValue167);
                        double recoveredValue169 = recoveredValue168;
                        double recoveredValue170 = (double)(recoveredValue169);
                        int recoveredValue171 = (int)(recoveredValue166);
                        int recoveredValue172 = (int)(recoveredValue166);
                        recoveredValue125 = recoveredValue170;
                        recoveredValue126 = recoveredValue171;
                        recoveredValue127 = recoveredValue172;
                        continue looprecoveredValue128;
                     } else {
                        com.spire.presentation.packages.sprxls recoveredValue173 = recoveredValue157[recoveredValue159];
                        com.spire.presentation.packages.sprxls recoveredValue174 = recoveredValue173;
                        com.spire.presentation.packages.sprfcs recoveredValue187 = new com.spire.presentation.packages.sprfcs((double)((((((com.spire.presentation.packages.sprbbs)((((com.spire.presentation.packages.sprctr)(recoveredValue134)).spr_u2122__u2013_()))).spr_u2580__u2509_()) + (((((com.spire.presentation.packages.sprbbs)((((com.spire.presentation.packages.sprctr)(recoveredValue134)).spr_u2122__u2013_()))).spr_u222B__u00AC_()) / 2.0D))))), (double)((((((com.spire.presentation.packages.sprbbs)((((com.spire.presentation.packages.sprctr)(recoveredValue134)).spr_u2122__u2013_()))).spr_u2518__u250A_()) - ((((arg2 * 127.0D)) * 0.5D))))));
                        com.spire.presentation.packages.sprfcs recoveredValue188 = recoveredValue187;
                        int recoveredValue189 = 0;
                        int recoveredValue190 = (int)(recoveredValue189);
                        int recoveredValue191 = (int)(0);
                        looprecoveredValue192: while (true) {
                           int recoveredValue193 = ((com.spire.presentation.packages.sprxls)(recoveredValue174)).spr_uFEFF__u2014__u2557_();
                           if (recoveredValue191 >= recoveredValue193) {
                              int recoveredValue194 = recoveredValue159 + (1);
                              int recoveredValue195 = (int)(recoveredValue194);
                              int recoveredValue196 = (int)(recoveredValue194);
                              recoveredValue159 = recoveredValue195;
                              recoveredValue160 = recoveredValue196;
                              continue looprecoveredValue161;
                           } else {
                              com.spire.presentation.packages.sprfcs recoveredValue197 = ((com.spire.presentation.packages.sprxls)(recoveredValue174)).spr_u2534_((int)(recoveredValue190));
                              com.spire.presentation.packages.sprubs recoveredValue198 = com.spire.presentation.packages.sprfcs.spr_u244A__u2543_((com.spire.presentation.packages.sprfcs)(recoveredValue188), (com.spire.presentation.packages.sprfcs)(recoveredValue197));
                              com.spire.presentation.packages.sprubs recoveredValue199 = recoveredValue198;
                              double recoveredValue200 = ((com.spire.presentation.packages.sprubs)(recoveredValue199)).spr_u2595__u253E_();
                              com.spire.presentation.packages.sprubs recoveredValue201 = com.spire.presentation.packages.sprubs.spr_u2583__u2543_((com.spire.presentation.packages.sprubs)(recoveredValue151), (double)(recoveredValue200));
                              double recoveredValue202 = ((com.spire.presentation.packages.sprubs)(recoveredValue199)).spr_u3180__u253D_();
                              com.spire.presentation.packages.sprubs recoveredValue203 = com.spire.presentation.packages.sprubs.spr_u2583__u2543_((com.spire.presentation.packages.sprubs)(recoveredValue148), (double)(recoveredValue202));
                              com.spire.presentation.packages.sprubs recoveredValue204 = com.spire.presentation.packages.sprubs.spr_u06E9__u2543_((com.spire.presentation.packages.sprubs)(recoveredValue201), (com.spire.presentation.packages.sprubs)(recoveredValue203));
                              com.spire.presentation.packages.sprubs recoveredValue205 = recoveredValue204;
                              int recoveredValue206 = recoveredValue190 + (1);
                              com.spire.presentation.packages.sprfcs recoveredValue207 = com.spire.presentation.packages.sprubs.spr_u2595__u2543_((com.spire.presentation.packages.sprfcs)(recoveredValue153), (com.spire.presentation.packages.sprubs)(recoveredValue205));
                              ((com.spire.presentation.packages.sprxls)(recoveredValue174)).spr_u25A4__u2546_((int)(recoveredValue190), (com.spire.presentation.packages.sprfcs)(recoveredValue207));
                              int recoveredValue208 = (int)(recoveredValue206);
                              int recoveredValue209 = (int)(recoveredValue206);
                              recoveredValue190 = recoveredValue208;
                              recoveredValue191 = recoveredValue209;
                              continue looprecoveredValue192;
                           }
                        }
                     }
                  }
               }
            }
         }
      } else {
         double recoveredValue210 = ((com.spire.presentation.packages.sprzxr)(arg1)).spr_u2031__u2013_();
         double recoveredValue211 = ((com.spire.presentation.packages.sprnxr)(arg0)).spr_u2508__u2543_();
         double recoveredValue212 = (recoveredValue210 - recoveredValue211);
         double recoveredValue213 = (recoveredValue212 / 2.0D);
         double recoveredValue214 = recoveredValue213;
         com.spire.presentation.packages.sprubs recoveredValue222 = new com.spire.presentation.packages.sprubs((double)((((com.spire.presentation.packages.spryxr)((((com.spire.presentation.packages.sprgms)((((com.spire.presentation.packages.sprttr)(this)).spr_u2514__u2544_()))).spr_u257B__u00A7_()))).spr_u2546__uFEFF__u2014_())), (double)((((com.spire.presentation.packages.spryxr)((((com.spire.presentation.packages.sprgms)((((com.spire.presentation.packages.sprttr)(this)).spr_u2514__u2544_()))).spr_u257B__u00A7_()))).spr_u3181_())));
         com.spire.presentation.packages.sprubs recoveredValue223 = recoveredValue222;
         com.spire.presentation.packages.sprctr[] recoveredValue224 = ((com.spire.presentation.packages.sprnxr)(arg0)).spr_u258C__u2543_();
         com.spire.presentation.packages.sprctr[] recoveredValue225 = recoveredValue224;
         int recoveredValue226 = recoveredValue224.length;
         int recoveredValue227 = recoveredValue226;
         int recoveredValue228 = 0;
         double recoveredValue229 = (double)(recoveredValue214);
         int recoveredValue230 = (int)(recoveredValue228);
         int recoveredValue231 = (int)(0);
         looprecoveredValue232: while (true) {
            if (recoveredValue231 >= recoveredValue227) {
               com.spire.presentation.packages.sprrsr[] recoveredValue233 = new com.spire.presentation.packages.sprrsr[0];
               java.lang.Object[] recoveredValue234 = ((java.util.ArrayList)(recoveredValue2)).toArray((java.lang.Object[])(recoveredValue233));
               com.spire.presentation.packages.sprrsr[] recoveredValue235 = (com.spire.presentation.packages.sprrsr[])(recoveredValue234);
               com.spire.presentation.packages.sprrsr[] recoveredValue236 = (com.spire.presentation.packages.sprrsr[])(recoveredValue235);
               return (com.spire.presentation.packages.sprrsr[])(recoveredValue236);
            } else {
               com.spire.presentation.packages.sprctr recoveredValue237 = recoveredValue225[recoveredValue230];
               com.spire.presentation.packages.sprctr recoveredValue238 = recoveredValue237;
               double recoveredValue239 = ((com.spire.presentation.packages.sprzxr)(arg1)).spr_u2031__u2013_();
               double recoveredValue240 = (recoveredValue229 / recoveredValue239);
               double recoveredValue241 = recoveredValue240;
               com.spire.presentation.packages.sprbbs recoveredValue242 = ((com.spire.presentation.packages.sprctr)(recoveredValue238)).spr_u2122__u2013_();
               double recoveredValue243 = ((com.spire.presentation.packages.sprbbs)(recoveredValue242)).spr_u222B__u00AC_();
               double recoveredValue244 = (recoveredValue243 / 2.0D);
               double recoveredValue245 = (recoveredValue229 + recoveredValue244);
               double recoveredValue246 = ((com.spire.presentation.packages.sprzxr)(arg1)).spr_u2031__u2013_();
               double recoveredValue247 = (recoveredValue245 / recoveredValue246);
               double recoveredValue248 = recoveredValue247;
               com.spire.presentation.packages.sprfcs recoveredValue249 = ((com.spire.presentation.packages.sprzxr)(arg1)).spr_u258E__u2544_((double)(recoveredValue248));
               com.spire.presentation.packages.sprfcs recoveredValue250 = recoveredValue249;
               com.spire.presentation.packages.sprubs recoveredValue251 = ((com.spire.presentation.packages.sprzxr)(arg1)).spr_u2523__u2545_((double)(recoveredValue248), (double)(1.0D), (boolean)(((1 & 1) != 0)));
               com.spire.presentation.packages.sprubs recoveredValue252 = recoveredValue251;
               com.spire.presentation.packages.sprubs recoveredValue253 = ((com.spire.presentation.packages.sprubs)(recoveredValue251)).spr_u2502__u2544_();
               com.spire.presentation.packages.sprubs recoveredValue254 = com.spire.presentation.packages.sprubs.spr_u251B__u2544_((com.spire.presentation.packages.sprubs)(recoveredValue253));
               com.spire.presentation.packages.sprubs recoveredValue255 = recoveredValue254;
               com.spire.presentation.packages.sprfcs recoveredValue256 = com.spire.presentation.packages.sprubs.spr_u2595__u2543_((com.spire.presentation.packages.sprfcs)(recoveredValue250), (com.spire.presentation.packages.sprubs)(recoveredValue223));
               com.spire.presentation.packages.sprfcs recoveredValue257 = recoveredValue256;
               com.spire.presentation.packages.sprrsr recoveredValue258 = ((com.spire.presentation.packages.sprctr)(recoveredValue238)).spr_u244A__u2545_();
               com.spire.presentation.packages.sprrks recoveredValue259 = ((com.spire.presentation.packages.sprrsr)(recoveredValue258)).spr_u2159__u2544_();
               com.spire.presentation.packages.sprxls[] recoveredValue260 = ((com.spire.presentation.packages.sprrks)(recoveredValue259)).spr_u258C__u2543_();
               com.spire.presentation.packages.sprxls[] recoveredValue261 = recoveredValue260;
               int recoveredValue262 = 0;
               int recoveredValue263 = (int)(recoveredValue262);
               int recoveredValue264 = (int)(0);
               looprecoveredValue265: while (true) {
                  int recoveredValue266 = recoveredValue261.length;
                  if (recoveredValue264 >= recoveredValue266) {
                     com.spire.presentation.packages.sprrsr recoveredValue267 = ((com.spire.presentation.packages.sprctr)(recoveredValue238)).spr_u244A__u2545_();
                     boolean recoveredValue268 = ((java.util.ArrayList)(recoveredValue2)).add((java.lang.Object)(recoveredValue267));
                     com.spire.presentation.packages.sprbbs recoveredValue269 = ((com.spire.presentation.packages.sprctr)(recoveredValue238)).spr_u2122__u2013_();
                     int recoveredValue270 = recoveredValue230 + (1);
                     double recoveredValue271 = ((com.spire.presentation.packages.sprbbs)(recoveredValue269)).spr_u222B__u00AC_();
                     double recoveredValue272 = (recoveredValue229 + recoveredValue271);
                     double recoveredValue273 = recoveredValue272;
                     double recoveredValue274 = (double)(recoveredValue273);
                     int recoveredValue275 = (int)(recoveredValue270);
                     int recoveredValue276 = (int)(recoveredValue270);
                     recoveredValue229 = recoveredValue274;
                     recoveredValue230 = recoveredValue275;
                     recoveredValue231 = recoveredValue276;
                     continue looprecoveredValue232;
                  } else {
                     com.spire.presentation.packages.sprxls recoveredValue277 = recoveredValue261[recoveredValue263];
                     com.spire.presentation.packages.sprxls recoveredValue278 = recoveredValue277;
                     com.spire.presentation.packages.sprfcs recoveredValue291 = new com.spire.presentation.packages.sprfcs((double)((((((com.spire.presentation.packages.sprbbs)((((com.spire.presentation.packages.sprctr)(recoveredValue238)).spr_u2122__u2013_()))).spr_u2580__u2509_()) + (((((com.spire.presentation.packages.sprbbs)((((com.spire.presentation.packages.sprctr)(recoveredValue238)).spr_u2122__u2013_()))).spr_u222B__u00AC_()) / 2.0D))))), (double)((((((com.spire.presentation.packages.sprbbs)((((com.spire.presentation.packages.sprctr)(recoveredValue238)).spr_u2122__u2013_()))).spr_u2518__u250A_()) - ((((arg2 * 127.0D)) * 0.5D))))));
                     com.spire.presentation.packages.sprfcs recoveredValue292 = recoveredValue291;
                     int recoveredValue293 = 0;
                     int recoveredValue294 = (int)(recoveredValue293);
                     int recoveredValue295 = (int)(0);
                     looprecoveredValue296: while (true) {
                        int recoveredValue297 = ((com.spire.presentation.packages.sprxls)(recoveredValue278)).spr_uFEFF__u2014__u2557_();
                        if (recoveredValue295 >= recoveredValue297) {
                           int recoveredValue298 = recoveredValue263 + (1);
                           int recoveredValue299 = (int)(recoveredValue298);
                           int recoveredValue300 = (int)(recoveredValue298);
                           recoveredValue263 = recoveredValue299;
                           recoveredValue264 = recoveredValue300;
                           continue looprecoveredValue265;
                        } else {
                           com.spire.presentation.packages.sprfcs recoveredValue301 = ((com.spire.presentation.packages.sprxls)(recoveredValue278)).spr_u2534_((int)(recoveredValue294));
                           com.spire.presentation.packages.sprubs recoveredValue302 = com.spire.presentation.packages.sprfcs.spr_u244A__u2543_((com.spire.presentation.packages.sprfcs)(recoveredValue292), (com.spire.presentation.packages.sprfcs)(recoveredValue301));
                           com.spire.presentation.packages.sprubs recoveredValue303 = recoveredValue302;
                           double recoveredValue304 = ((com.spire.presentation.packages.sprubs)(recoveredValue303)).spr_u2595__u253E_();
                           com.spire.presentation.packages.sprubs recoveredValue305 = com.spire.presentation.packages.sprubs.spr_u2583__u2543_((com.spire.presentation.packages.sprubs)(recoveredValue255), (double)(recoveredValue304));
                           double recoveredValue306 = ((com.spire.presentation.packages.sprubs)(recoveredValue303)).spr_u3180__u253D_();
                           com.spire.presentation.packages.sprubs recoveredValue307 = com.spire.presentation.packages.sprubs.spr_u2583__u2543_((com.spire.presentation.packages.sprubs)(recoveredValue252), (double)(recoveredValue306));
                           com.spire.presentation.packages.sprubs recoveredValue308 = com.spire.presentation.packages.sprubs.spr_u06E9__u2543_((com.spire.presentation.packages.sprubs)(recoveredValue305), (com.spire.presentation.packages.sprubs)(recoveredValue307));
                           com.spire.presentation.packages.sprubs recoveredValue309 = recoveredValue308;
                           int recoveredValue310 = recoveredValue294 + (1);
                           com.spire.presentation.packages.sprfcs recoveredValue311 = com.spire.presentation.packages.sprubs.spr_u2595__u2543_((com.spire.presentation.packages.sprfcs)(recoveredValue257), (com.spire.presentation.packages.sprubs)(recoveredValue309));
                           ((com.spire.presentation.packages.sprxls)(recoveredValue278)).spr_u25A4__u2546_((int)(recoveredValue294), (com.spire.presentation.packages.sprfcs)(recoveredValue311));
                           int recoveredValue312 = (int)(recoveredValue310);
                           int recoveredValue313 = (int)(recoveredValue310);
                           recoveredValue294 = recoveredValue312;
                           recoveredValue295 = recoveredValue313;
                           continue looprecoveredValue296;
                        }
                     }
                  }
               }
            }
         }
      }
   }
}
