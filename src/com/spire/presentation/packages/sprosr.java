package com.spire.presentation.packages;

public abstract class sprosr extends sprwyr {
   public sprrsr[] spr_u2042__u2543_/* $VF was: spr⁂╃ */(sprwvn sprwvn) {
      sprzxr[] a;
      int i = (a = this.spr_u2504__u2543_/* $VF was: spr┄╃ */()).length / 2;
      sprwvn ax;
      int[] aint = spr_u2535__u2543_/* $VF was: spr┵╃ */((ax = sprnxr.spr_u2327__u2543_/* $VF was: spr⌧╃ */(sprwvn)).size(), i);
      sprnxr[] asprnxr2 = new sprnxr[i];
      boolean flag = true;
      sprnxr[] asprnxr = asprnxr2;
      double[] adouble1 = new double[i];
      flag = true;
      double[] adouble = adouble1;
      int j = 0;

      int axx;
      for (int k1 = axx = 0; k1 < i; k1 = axx) {
         int axxx;
         asprnxr2 = new sprnxr[axxx = aint[axx]];
         flag = true;
         sprnxr[] asprnxr1 = asprnxr2;

         int axxxx;
         for (int l1 = axxxx = 0; l1 < axxx; l1 = ++axxxx) {
            sprnxr sprnxr = (sprnxr)ax.get(j);
            j++;
            asprnxr1[axxxx] = sprnxr;
         }

         asprnxr[axx] = sprnxr.spr_u25D0__u2543_/* $VF was: spr◐╃ */(sprvvja.spr_u3020__u2449__uFEFF__u2014_/* $VF was: spr〠⑉﻿— */(asprnxr1));
         int j2 = axx;
         double d0 = (a[axx * 2].spr_u2031__u2013_/* $VF was: spr‱– */() + a[axx * 2 + 1].spr_u2031__u2013_/* $VF was: spr‱– */()) / 2.0;
         axx++;
         adouble[j2] = d0;
      }

      sprwcs[] asprwcs = this.spr_u2020__u2543_/* $VF was: spr†╃ */(asprnxr, adouble);
      sprwvn sprwvnxx = new sprwvn();

      int j1;
      for (int i2 = j1 = 0; i2 < i; i2 = j1) {
         sprnxr sprnxr = asprnxr[j1];
         sprctr[] asprctr = sprnxr.spr_u258C__u2543_/* $VF was: spr▌╃ */();
         sprwcs sprwcs = asprwcs[j1];
         sprzxr sprzxr = a[j1 * 2];
         int k2 = j1 * 2 + 1;
         j1++;
         sprwvnxx.spr_u2512__u2510_/* $VF was: spr┒┐ */(this.spr_u252E__u2543_/* $VF was: spr┮╃ */(asprctr, sprwcs, sprzxr, a[k2]));
      }

      return (sprrsr[])sprwvnxx.toArray();
   }

   private com.spire.presentation.packages.sprwcs[] spr_u2020__u2543_(com.spire.presentation.packages.sprnxr[] arg0, double[] arg1) {
      int recoveredValue0 = arg0.length;
      com.spire.presentation.packages.sprbbs[] recoveredValue1 = new com.spire.presentation.packages.sprbbs[recoveredValue0];
      com.spire.presentation.packages.sprbbs[] recoveredValue2 = recoveredValue1;
      int recoveredValue3 = 0;
      int recoveredValue4 = (int)(recoveredValue3);
      int recoveredValue5 = (int)(0);
      looprecoveredValue6: while (true) {
         int recoveredValue7 = recoveredValue2.length;
         if (recoveredValue5 >= recoveredValue7) {
            int recoveredValue8 = arg0.length;
            if (recoveredValue8 <= 1) {
               int recoveredValue9 = recoveredValue2.length;
               com.spire.presentation.packages.sprwcs[] recoveredValue10 = new com.spire.presentation.packages.sprwcs[recoveredValue9];
               com.spire.presentation.packages.sprwcs[] recoveredValue11 = recoveredValue10;
               int recoveredValue12 = 0;
               int recoveredValue13 = (int)(recoveredValue12);
               int recoveredValue14 = (int)(0);
               looprecoveredValue15: while (true) {
                  int recoveredValue16 = recoveredValue2.length;
                  if (recoveredValue14 >= recoveredValue16) {
                     return (com.spire.presentation.packages.sprwcs[])(recoveredValue11);
                  } else {
                     com.spire.presentation.packages.sprwcs recoveredValue19 = new com.spire.presentation.packages.sprwcs((com.spire.presentation.packages.sprbbs)((recoveredValue2[recoveredValue13])));
                     int recoveredValue20 = recoveredValue13 + (1);
                     ((java.lang.Object[])(recoveredValue11))[recoveredValue13] = recoveredValue19;
                     int recoveredValue21 = (int)(recoveredValue20);
                     int recoveredValue22 = (int)(recoveredValue20);
                     recoveredValue13 = recoveredValue21;
                     recoveredValue14 = recoveredValue22;
                     continue looprecoveredValue15;
                  }
               }
            } else {
               com.spire.presentation.packages.sprbbs recoveredValue23 = recoveredValue2[0];
               double recoveredValue24 = ((com.spire.presentation.packages.sprbbs)(recoveredValue23)).spr_u2525__uFEFF__u2014_();
               double recoveredValue25 = recoveredValue24;
               com.spire.presentation.packages.sprbbs recoveredValue26 = recoveredValue2[0];
               double recoveredValue27 = ((com.spire.presentation.packages.sprbbs)(recoveredValue26)).spr_u222B__u00AC_();
               double recoveredValue28 = arg1[0];
               double recoveredValue29 = (recoveredValue27 / recoveredValue28);
               double recoveredValue30 = recoveredValue29;
               int recoveredValue31 = 1;
               double recoveredValue32 = (double)(recoveredValue25);
               double recoveredValue33 = (double)(recoveredValue30);
               int recoveredValue34 = (int)(recoveredValue31);
               int recoveredValue35 = (int)(1);
               looprecoveredValue36: while (true) {
                  int recoveredValue37 = recoveredValue2.length;
                  if (recoveredValue35 >= recoveredValue37) {
                     int recoveredValue38 = 0;
                     int recoveredValue39 = (int)(recoveredValue38);
                     int recoveredValue40 = (int)(0);
                     looprecoveredValue41: while (true) {
                        int recoveredValue42 = recoveredValue2.length;
                        if (recoveredValue40 >= recoveredValue42) {
                           int recoveredValue43 = recoveredValue2.length;
                           com.spire.presentation.packages.sprwcs[] recoveredValue44 = new com.spire.presentation.packages.sprwcs[recoveredValue43];
                           com.spire.presentation.packages.sprwcs[] recoveredValue45 = recoveredValue44;
                           int recoveredValue46 = 0;
                           int recoveredValue47 = (int)(recoveredValue46);
                           int recoveredValue48 = (int)(0);
                           looprecoveredValue49: while (true) {
                              int recoveredValue50 = recoveredValue2.length;
                              if (recoveredValue48 >= recoveredValue50) {
                                 return (com.spire.presentation.packages.sprwcs[])(recoveredValue45);
                              } else {
                                 com.spire.presentation.packages.sprwcs recoveredValue53 = new com.spire.presentation.packages.sprwcs((com.spire.presentation.packages.sprbbs)((recoveredValue2[recoveredValue47])));
                                 int recoveredValue54 = recoveredValue47 + (1);
                                 ((java.lang.Object[])(recoveredValue45))[recoveredValue47] = recoveredValue53;
                                 int recoveredValue55 = (int)(recoveredValue54);
                                 int recoveredValue56 = (int)(recoveredValue54);
                                 recoveredValue47 = recoveredValue55;
                                 recoveredValue48 = recoveredValue56;
                                 continue looprecoveredValue49;
                              }
                           }
                        } else {
                           com.spire.presentation.packages.sprbbs recoveredValue57 = recoveredValue2[recoveredValue39];
                           com.spire.presentation.packages.sprbbs recoveredValue58 = recoveredValue57;
                           double recoveredValue59 = ((com.spire.presentation.packages.sprbbs)(recoveredValue58)).spr_u2525__uFEFF__u2014_();
                           double recoveredValue60 = (recoveredValue32 - recoveredValue59);
                           double recoveredValue61 = recoveredValue60;
                           double recoveredValue62 = arg1[recoveredValue39];
                           double recoveredValue63 = (recoveredValue33 * recoveredValue62);
                           double recoveredValue64 = ((com.spire.presentation.packages.sprbbs)(recoveredValue58)).spr_u222B__u00AC_();
                           double recoveredValue65 = (recoveredValue63 - recoveredValue64);
                           double recoveredValue66 = recoveredValue65;
                           com.spire.presentation.packages.sprnxr recoveredValue67 = arg0[recoveredValue39];
                           com.spire.presentation.packages.sprmwr recoveredValue68 = ((com.spire.presentation.packages.sprnxr)(recoveredValue67)).spr_u2526__u00AC_();
                           com.spire.presentation.packages.sprmwr recoveredValue69 = com.spire.presentation.packages.sprmwr.spr_u201D_;
                           if (((java.lang.Object)(recoveredValue68)) != ((java.lang.Object)(recoveredValue69))) {
                              com.spire.presentation.packages.sprnxr recoveredValue70 = arg0[recoveredValue39];
                              com.spire.presentation.packages.sprmwr recoveredValue71 = ((com.spire.presentation.packages.sprnxr)(recoveredValue70)).spr_u2526__u00AC_();
                              com.spire.presentation.packages.sprmwr recoveredValue72 = com.spire.presentation.packages.sprmwr.spr_u2020_;
                              if (((java.lang.Object)(recoveredValue71)) != ((java.lang.Object)(recoveredValue72))) {
                                 com.spire.presentation.packages.sprbbs recoveredValue83 = new com.spire.presentation.packages.sprbbs((double)((((com.spire.presentation.packages.sprbbs)(recoveredValue58)).spr_u2580__u2509_())), (double)((((((com.spire.presentation.packages.sprbbs)(recoveredValue58)).spr_u250E__u250A_()) - ((recoveredValue61 / 2.0D))))), (double)((((((com.spire.presentation.packages.sprbbs)(recoveredValue58)).spr_u2109__u2513_()) + recoveredValue66))), (double)((((((com.spire.presentation.packages.sprbbs)(recoveredValue58)).spr_u2518__u250A_()) + ((recoveredValue61 / 2.0D))))));
                                 ((java.lang.Object[])(recoveredValue2))[recoveredValue39] = recoveredValue83;
                                 int recoveredValue84 = recoveredValue39 + (1);
                                 int recoveredValue85 = (int)(recoveredValue84);
                                 int recoveredValue86 = (int)(recoveredValue84);
                                 recoveredValue39 = recoveredValue85;
                                 recoveredValue40 = recoveredValue86;
                                 continue looprecoveredValue41;
                              } else {
                                 com.spire.presentation.packages.sprbbs recoveredValue97 = new com.spire.presentation.packages.sprbbs((double)((((((com.spire.presentation.packages.sprbbs)(recoveredValue58)).spr_u2580__u2509_()) - recoveredValue66))), (double)((((((com.spire.presentation.packages.sprbbs)(recoveredValue58)).spr_u250E__u250A_()) - ((recoveredValue61 / 2.0D))))), (double)((((com.spire.presentation.packages.sprbbs)(recoveredValue58)).spr_u2109__u2513_())), (double)((((((com.spire.presentation.packages.sprbbs)(recoveredValue58)).spr_u2518__u250A_()) + ((recoveredValue61 / 2.0D))))));
                                 ((java.lang.Object[])(recoveredValue2))[recoveredValue39] = recoveredValue97;
                                 int recoveredValue98 = recoveredValue39 + (1);
                                 int recoveredValue99 = (int)(recoveredValue98);
                                 int recoveredValue100 = (int)(recoveredValue98);
                                 recoveredValue39 = recoveredValue99;
                                 recoveredValue40 = recoveredValue100;
                                 continue looprecoveredValue41;
                              }
                           } else {
                              com.spire.presentation.packages.sprbbs recoveredValue114 = new com.spire.presentation.packages.sprbbs((double)((((((com.spire.presentation.packages.sprbbs)(recoveredValue58)).spr_u2580__u2509_()) - ((recoveredValue66 / 2.0D))))), (double)((((((com.spire.presentation.packages.sprbbs)(recoveredValue58)).spr_u250E__u250A_()) - ((recoveredValue61 / 2.0D))))), (double)((((((com.spire.presentation.packages.sprbbs)(recoveredValue58)).spr_u2109__u2513_()) + ((recoveredValue66 / 2.0D))))), (double)((((((com.spire.presentation.packages.sprbbs)(recoveredValue58)).spr_u2518__u250A_()) + ((recoveredValue61 / 2.0D))))));
                              ((java.lang.Object[])(recoveredValue2))[recoveredValue39] = recoveredValue114;
                              int recoveredValue115 = recoveredValue39 + (1);
                              int recoveredValue116 = (int)(recoveredValue115);
                              int recoveredValue117 = (int)(recoveredValue115);
                              recoveredValue39 = recoveredValue116;
                              recoveredValue40 = recoveredValue117;
                              continue looprecoveredValue41;
                           }
                        }
                     }
                  } else {
                     com.spire.presentation.packages.sprbbs recoveredValue118 = recoveredValue2[recoveredValue34];
                     com.spire.presentation.packages.sprbbs recoveredValue119 = recoveredValue118;
                     double recoveredValue120 = ((com.spire.presentation.packages.sprbbs)(recoveredValue118)).spr_u2525__uFEFF__u2014_();
                     int recoveredValue121 = (recoveredValue120 > recoveredValue32 ? 1 : recoveredValue120 == recoveredValue32 ? 0 : -1);
                     if (recoveredValue121 <= 0) {
                        double recoveredValue122 = ((com.spire.presentation.packages.sprbbs)(recoveredValue119)).spr_u222B__u00AC_();
                        double recoveredValue123 = arg1[recoveredValue34];
                        double recoveredValue124 = (recoveredValue122 / recoveredValue123);
                        double recoveredValue125 = recoveredValue124;
                        int recoveredValue126 = (recoveredValue124 > recoveredValue33 ? 1 : recoveredValue124 == recoveredValue33 ? 0 : -1);
                        if (recoveredValue126 <= 0) {
                           int recoveredValue127 = recoveredValue34 + (1);
                           double recoveredValue128 = (double)(recoveredValue32);
                           double recoveredValue129 = (double)(recoveredValue33);
                           int recoveredValue130 = (int)(recoveredValue127);
                           int recoveredValue131 = (int)(recoveredValue127);
                           recoveredValue32 = recoveredValue128;
                           recoveredValue33 = recoveredValue129;
                           recoveredValue34 = recoveredValue130;
                           recoveredValue35 = recoveredValue131;
                           continue looprecoveredValue36;
                        } else {
                           double recoveredValue132 = recoveredValue125;
                           int recoveredValue133 = recoveredValue34 + (1);
                           double recoveredValue134 = (double)(recoveredValue32);
                           double recoveredValue135 = (double)(recoveredValue132);
                           int recoveredValue136 = (int)(recoveredValue133);
                           int recoveredValue137 = (int)(recoveredValue133);
                           recoveredValue32 = recoveredValue134;
                           recoveredValue33 = recoveredValue135;
                           recoveredValue34 = recoveredValue136;
                           recoveredValue35 = recoveredValue137;
                           continue looprecoveredValue36;
                        }
                     } else {
                        double recoveredValue138 = ((com.spire.presentation.packages.sprbbs)(recoveredValue119)).spr_u2525__uFEFF__u2014_();
                        double recoveredValue139 = recoveredValue138;
                        double recoveredValue140 = ((com.spire.presentation.packages.sprbbs)(recoveredValue119)).spr_u222B__u00AC_();
                        double recoveredValue141 = arg1[recoveredValue34];
                        double recoveredValue142 = (recoveredValue140 / recoveredValue141);
                        double recoveredValue143 = recoveredValue142;
                        int recoveredValue144 = (recoveredValue142 > recoveredValue33 ? 1 : recoveredValue142 == recoveredValue33 ? 0 : -1);
                        if (recoveredValue144 <= 0) {
                           int recoveredValue145 = recoveredValue34 + (1);
                           double recoveredValue146 = (double)(recoveredValue139);
                           double recoveredValue147 = (double)(recoveredValue33);
                           int recoveredValue148 = (int)(recoveredValue145);
                           int recoveredValue149 = (int)(recoveredValue145);
                           recoveredValue32 = recoveredValue146;
                           recoveredValue33 = recoveredValue147;
                           recoveredValue34 = recoveredValue148;
                           recoveredValue35 = recoveredValue149;
                           continue looprecoveredValue36;
                        } else {
                           double recoveredValue150 = recoveredValue143;
                           int recoveredValue151 = recoveredValue34 + (1);
                           double recoveredValue152 = (double)(recoveredValue139);
                           double recoveredValue153 = (double)(recoveredValue150);
                           int recoveredValue154 = (int)(recoveredValue151);
                           int recoveredValue155 = (int)(recoveredValue151);
                           recoveredValue32 = recoveredValue152;
                           recoveredValue33 = recoveredValue153;
                           recoveredValue34 = recoveredValue154;
                           recoveredValue35 = recoveredValue155;
                           continue looprecoveredValue36;
                        }
                     }
                  }
               }
            }
         } else {
            com.spire.presentation.packages.sprnxr recoveredValue156 = arg0[recoveredValue4];
            com.spire.presentation.packages.sprwcs recoveredValue157 = ((com.spire.presentation.packages.sprnxr)(recoveredValue156)).spr_u2156__u2543_();
            com.spire.presentation.packages.sprbbs recoveredValue158 = ((com.spire.presentation.packages.sprwcs)(recoveredValue157)).spr_u2534__u2026_();
            int recoveredValue159 = recoveredValue4 + (1);
            ((java.lang.Object[])(recoveredValue2))[recoveredValue4] = recoveredValue158;
            int recoveredValue160 = (int)(recoveredValue159);
            int recoveredValue161 = (int)(recoveredValue159);
            recoveredValue4 = recoveredValue160;
            recoveredValue5 = recoveredValue161;
            continue looprecoveredValue6;
         }
      }
   }
}
