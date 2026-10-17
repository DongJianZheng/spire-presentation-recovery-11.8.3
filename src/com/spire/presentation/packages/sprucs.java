package com.spire.presentation.packages;

import java.util.ArrayList;

public class sprucs extends sprztr {
   private ArrayList spr_u2020_;
   private spriyr spr_u2026_;
   private sprksr spr_u203C_;
   private sprgms spr_u201D_;
   private ArrayList spr_u2031_;

   public sprctr[] spr_u2530__u2545_/* $VF was: spr┰╅ */() {
      ArrayList arraylist = this.spr_u2031_;
      sprctr[] asprctr = new sprctr[0];
      boolean flag = true;
      return (com.spire.presentation.packages.sprctr[])arraylist.toArray(asprctr);
   }

   public sprucs(sprksr sprksr, sprgms sprgms, spriyr spriyr) {
      if (sprksr.spr_u257A__u2544_/* $VF was: spr╺╄ */() != null && sprksr.spr_u224C__u2545_/* $VF was: spr≌╅ */() != null) {
         this.spr_u203C_ = sprksr;
         this.spr_u201D_ = sprgms;
         this.spr_u2026_ = spriyr;
         this.spr_u2020_ = new ArrayList();
         this.spr_u2031_ = new ArrayList();
         this.spr_u2535__u2013_/* $VF was: spr┵– */();
      } else {
         throw new IllegalArgumentException(
            sprbql.spr_u2156__u201C_/* $VF was: spr⅖“ */("bBNStHR^\u0016JCTB\u0007UHXSWNX\u0007FUSCSA_ISC\u0016WWS^T\u0016FXC\u0016DYHDC_IWSST")
         );
      }
   }

   public sprrsr[] spr_u258C__u2543_/* $VF was: spr▌╃ */() {
      ArrayList arraylist = this.spr_u2020_;
      sprrsr[] asprrsr = new sprrsr[0];
      boolean flag = true;
      return (com.spire.presentation.packages.sprrsr[])arraylist.toArray(asprrsr);
   }

   @Override
   public sprdxr spr_u215A__u2543_/* $VF was: spr⅚╃ */() {
      return this.spr_u201D_.spr_u215A__u2543_/* $VF was: spr⅚╃ */();
   }

   private void spr_u2535__u2013_() {
      com.spire.presentation.packages.sprksr recoveredValue0 = ((com.spire.presentation.packages.sprucs)(this)).spr_u203C_;
      com.spire.presentation.packages.sprgeja[] recoveredValue1 = ((com.spire.presentation.packages.sprksr)(recoveredValue0)).spr_u257A__u2544_();
      com.spire.presentation.packages.sprgeja[] recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprksr recoveredValue3 = ((com.spire.presentation.packages.sprucs)(this)).spr_u203C_;
      com.spire.presentation.packages.sprgos[] recoveredValue4 = ((com.spire.presentation.packages.sprksr)(recoveredValue3)).spr_u224C__u2545_();
      com.spire.presentation.packages.sprgos[] recoveredValue5 = recoveredValue4;
      int recoveredValue6 = 0;
      double recoveredValue7 = 4.0D;
      com.spire.presentation.packages.sprksr recoveredValue8 = ((com.spire.presentation.packages.sprucs)(this)).spr_u203C_;
      com.spire.presentation.packages.sprfsr recoveredValue9 = ((com.spire.presentation.packages.sprksr)(recoveredValue8)).spr_u25A5__u251F_();
      com.spire.presentation.packages.sprwyr recoveredValue10 = ((com.spire.presentation.packages.sprfsr)(recoveredValue9)).spr_u254B__u2543_();
      boolean recoveredValue11 = ((java.lang.Object)(recoveredValue10) instanceof com.spire.presentation.packages.sprhyr);
      if ((recoveredValue11 ? 1 : 0) != 0) {
         com.spire.presentation.packages.sprbbs recoveredValue12 = this.spr_u2020__u2545_((com.spire.presentation.packages.sprgeja[])(recoveredValue2));
         com.spire.presentation.packages.sprbbs recoveredValue13 = recoveredValue12;
         com.spire.presentation.packages.sprgms recoveredValue14 = ((com.spire.presentation.packages.sprucs)(this)).spr_u201D_;
         com.spire.presentation.packages.sprdxr recoveredValue15 = ((com.spire.presentation.packages.sprgms)(recoveredValue14)).spr_u215A__u2543_();
         double recoveredValue16 = ((com.spire.presentation.packages.sprdxr)(recoveredValue15)).spr_u2018__u2544_();
         double recoveredValue17 = ((com.spire.presentation.packages.sprbbs)(recoveredValue13)).spr_u222B__u00AC_();
         double recoveredValue18 = (recoveredValue16 / recoveredValue17);
         double recoveredValue19 = recoveredValue18;
         com.spire.presentation.packages.sprgms recoveredValue20 = ((com.spire.presentation.packages.sprucs)(this)).spr_u201D_;
         com.spire.presentation.packages.sprdxr recoveredValue21 = ((com.spire.presentation.packages.sprgms)(recoveredValue20)).spr_u215A__u2543_();
         double recoveredValue22 = ((com.spire.presentation.packages.sprdxr)(recoveredValue21)).spr_u2242__u2543_();
         double recoveredValue23 = ((com.spire.presentation.packages.sprbbs)(recoveredValue13)).spr_u2525__uFEFF__u2014_();
         double recoveredValue24 = (recoveredValue22 / recoveredValue23);
         double recoveredValue25 = recoveredValue24;
         double recoveredValue26 = java.lang.Math.max((double)(recoveredValue19), (double)(recoveredValue25));
         double recoveredValue27 = (2.0D * recoveredValue26);
         double recoveredValue28 = java.lang.Math.min((double)(recoveredValue7), (double)(recoveredValue27));
         double recoveredValue29 = recoveredValue28;
         com.spire.presentation.packages.sprksr recoveredValue30 = ((com.spire.presentation.packages.sprucs)(this)).spr_u203C_;
         com.spire.presentation.packages.sprisr[] recoveredValue31 = ((com.spire.presentation.packages.sprksr)(recoveredValue30)).spr_u00A7__u00A9_();
         com.spire.presentation.packages.sprisr[] recoveredValue32 = recoveredValue31;
         int recoveredValue33 = recoveredValue31.length;
         int recoveredValue34 = recoveredValue33;
         int recoveredValue35 = 0;
         int recoveredValue36 = (int)(recoveredValue6);
         int recoveredValue37 = (int)(recoveredValue35);
         int recoveredValue38 = (int)(0);
         looprecoveredValue39: while (true) {
            if (recoveredValue38 >= recoveredValue34) {
               return;
            } else {
               com.spire.presentation.packages.sprisr recoveredValue40 = recoveredValue32[recoveredValue37];
               com.spire.presentation.packages.sprisr recoveredValue41 = recoveredValue40;
               com.spire.presentation.packages.sprmur[] recoveredValue42 = ((com.spire.presentation.packages.sprisr)(recoveredValue40)).spr_u21A1__u2544_();
               com.spire.presentation.packages.sprmur[] recoveredValue43 = recoveredValue42;
               int recoveredValue44 = recoveredValue42.length;
               int recoveredValue45 = recoveredValue44;
               int recoveredValue46 = 0;
               int recoveredValue47 = (int)(recoveredValue36);
               int recoveredValue48 = (int)(recoveredValue46);
               int recoveredValue49 = (int)(0);
               looprecoveredValue50: while (true) {
                  if (recoveredValue49 >= recoveredValue45) {
                     int recoveredValue51 = recoveredValue37 + (1);
                     int recoveredValue52 = (int)(recoveredValue47);
                     int recoveredValue53 = (int)(recoveredValue51);
                     int recoveredValue54 = (int)(recoveredValue51);
                     recoveredValue36 = recoveredValue52;
                     recoveredValue37 = recoveredValue53;
                     recoveredValue38 = recoveredValue54;
                     continue looprecoveredValue39;
                  } else {
                     com.spire.presentation.packages.sprmur recoveredValue55 = recoveredValue43[recoveredValue48];
                     com.spire.presentation.packages.sprmur recoveredValue56 = recoveredValue55;
                     java.lang.Class recoveredValue57 = com.spire.presentation.packages.sprzas.class;
                     java.lang.Object recoveredValue58 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue55), (java.lang.Class)(recoveredValue57));
                     com.spire.presentation.packages.sprzas recoveredValue59 = (com.spire.presentation.packages.sprzas)((java.lang.Object)(recoveredValue58));
                     com.spire.presentation.packages.sprzas recoveredValue60 = recoveredValue59;
                     if (recoveredValue59 == null) {
                        int recoveredValue61 = recoveredValue48 + (1);
                        int recoveredValue62 = (int)(recoveredValue47);
                        int recoveredValue63 = (int)(recoveredValue61);
                        int recoveredValue64 = (int)(recoveredValue61);
                        recoveredValue47 = recoveredValue62;
                        recoveredValue48 = recoveredValue63;
                        recoveredValue49 = recoveredValue64;
                        continue looprecoveredValue50;
                     } else {
                        int recoveredValue65 = 0;
                        int recoveredValue66 = (int)(recoveredValue47);
                        int recoveredValue67 = (int)(recoveredValue65);
                        int recoveredValue68 = (int)(0);
                        looprecoveredValue69: while (true) {
                           java.lang.String recoveredValue70 = ((com.spire.presentation.packages.sprzas)(recoveredValue60)).spr_u2247__u2543_();
                           int recoveredValue71 = ((java.lang.String)(recoveredValue70)).length();
                           if (recoveredValue68 >= recoveredValue71) {
                              int recoveredValue72 = recoveredValue48 + (1);
                              int recoveredValue73 = (int)(recoveredValue66);
                              int recoveredValue74 = (int)(recoveredValue72);
                              int recoveredValue75 = (int)(recoveredValue72);
                              recoveredValue47 = recoveredValue73;
                              recoveredValue48 = recoveredValue74;
                              recoveredValue49 = recoveredValue75;
                              continue looprecoveredValue50;
                           } else {
                              com.spire.presentation.packages.sprgos recoveredValue76 = recoveredValue5[recoveredValue66];
                              com.spire.presentation.packages.sprgos recoveredValue77 = recoveredValue76;
                              com.spire.presentation.packages.sprgeja recoveredValue78 = recoveredValue2[recoveredValue66];
                              com.spire.presentation.packages.sprgeja recoveredValue79 = recoveredValue78;
                              ((com.spire.presentation.packages.sprgos)(recoveredValue77)).spr_u2514__u2546_((double)(recoveredValue29), (double)(recoveredValue29), (boolean)(((0 & 1) != 0)));
                              ((com.spire.presentation.packages.sprgos)(recoveredValue77)).spr_u201D__u2546_();
                              ((com.spire.presentation.packages.sprgos)(recoveredValue77)).spr_u2326__u2546_();
                              double recoveredValue80 = (1.0D / recoveredValue29);
                              double recoveredValue81 = (1.0D / recoveredValue29);
                              ((com.spire.presentation.packages.sprgos)(recoveredValue77)).spr_u2514__u2546_((double)(recoveredValue80), (double)(recoveredValue81), (boolean)(((0 & 1) != 0)));
                              ((com.spire.presentation.packages.sprgos)(recoveredValue77)).spr_u201D__u2546_();
                              com.spire.presentation.packages.sprrsr recoveredValue85 = new com.spire.presentation.packages.sprrsr((com.spire.presentation.packages.sprrks)((com.spire.presentation.packages.sprqwr.spr_u25CD__u2544_((com.spire.presentation.packages.sprgos)(recoveredValue77)))), (com.spire.presentation.packages.spriyr)((((com.spire.presentation.packages.sprmur)(recoveredValue56)).spr_u222E__u2519_())));
                              com.spire.presentation.packages.sprrsr recoveredValue86 = recoveredValue85;
                              java.util.ArrayList recoveredValue87 = ((com.spire.presentation.packages.sprucs)(this)).spr_u2020_;
                              boolean recoveredValue88 = ((java.util.ArrayList)(recoveredValue87)).add((java.lang.Object)(recoveredValue86));
                              java.util.ArrayList recoveredValue89 = ((com.spire.presentation.packages.sprucs)(this)).spr_u2031_;
                              float recoveredValue92;
                              double recoveredValue93;
                              float recoveredValue94;
                              double recoveredValue95;
                              float recoveredValue96;
                              double recoveredValue97;
                              float recoveredValue98;
                              double recoveredValue99;
                              int recoveredValue100;
                              com.spire.presentation.packages.sprbbs recoveredValue101;
                              com.spire.presentation.packages.sprctr recoveredValue102 = new com.spire.presentation.packages.sprctr((switch (0) { default -> {
                                 recoveredValue101 = new com.spire.presentation.packages.sprbbs((switch (0) { default -> {
                                 recoveredValue92 = ((com.spire.presentation.packages.sprgeja)(recoveredValue79)).spr_u2580__u2509_();
                                 recoveredValue93 = (double)(recoveredValue92);
                                 recoveredValue94 = ((com.spire.presentation.packages.sprgeja)(recoveredValue79)).spr_u250E__u250A_();
                                 recoveredValue95 = (double)(recoveredValue94);
                                 recoveredValue96 = ((com.spire.presentation.packages.sprgeja)(recoveredValue79)).spr_u2109__u2513_();
                                 recoveredValue97 = (double)(recoveredValue96);
                                 recoveredValue98 = ((com.spire.presentation.packages.sprgeja)(recoveredValue79)).spr_u2518__u250A_();
                                 recoveredValue99 = (double)(recoveredValue98);
                                 recoveredValue100 = recoveredValue66 + (1);
                                 yield (double)(recoveredValue93);
                              } }), (double)(recoveredValue95), (double)(recoveredValue97), (double)(recoveredValue99));
                                 yield (com.spire.presentation.packages.sprrsr)(recoveredValue86);
                              } }), (com.spire.presentation.packages.sprbbs)(recoveredValue101));
                              boolean recoveredValue103 = ((java.util.ArrayList)(recoveredValue89)).add((java.lang.Object)(recoveredValue102));
                              int recoveredValue104 = recoveredValue67 + (1);
                              int recoveredValue105 = (int)(recoveredValue100);
                              int recoveredValue106 = (int)(recoveredValue104);
                              int recoveredValue107 = (int)(recoveredValue104);
                              recoveredValue66 = recoveredValue105;
                              recoveredValue67 = recoveredValue106;
                              recoveredValue68 = recoveredValue107;
                              continue looprecoveredValue69;
                           }
                        }
                     }
                  }
               }
            }
         }
      } else {
         com.spire.presentation.packages.sprksr recoveredValue108 = ((com.spire.presentation.packages.sprucs)(this)).spr_u203C_;
         com.spire.presentation.packages.sprfsr recoveredValue109 = ((com.spire.presentation.packages.sprksr)(recoveredValue108)).spr_u25A5__u251F_();
         com.spire.presentation.packages.sprwyr recoveredValue110 = ((com.spire.presentation.packages.sprfsr)(recoveredValue109)).spr_u254B__u2543_();
         boolean recoveredValue111 = ((java.lang.Object)(recoveredValue110) instanceof com.spire.presentation.packages.sprosr);
         if ((recoveredValue111 ? 1 : 0) == 0) {
            com.spire.presentation.packages.sprksr recoveredValue112 = ((com.spire.presentation.packages.sprucs)(this)).spr_u203C_;
            com.spire.presentation.packages.sprisr[] recoveredValue113 = ((com.spire.presentation.packages.sprksr)(recoveredValue112)).spr_u00A7__u00A9_();
            com.spire.presentation.packages.sprisr[] recoveredValue114 = recoveredValue113;
            int recoveredValue115 = recoveredValue113.length;
            int recoveredValue116 = recoveredValue115;
            int recoveredValue117 = 0;
            int recoveredValue118 = (int)(recoveredValue6);
            int recoveredValue119 = (int)(recoveredValue117);
            int recoveredValue120 = (int)(0);
            looprecoveredValue121: while (true) {
               if (recoveredValue120 >= recoveredValue116) {
                  return;
               } else {
                  com.spire.presentation.packages.sprisr recoveredValue122 = recoveredValue114[recoveredValue119];
                  com.spire.presentation.packages.sprisr recoveredValue123 = recoveredValue122;
                  com.spire.presentation.packages.sprmur[] recoveredValue124 = ((com.spire.presentation.packages.sprisr)(recoveredValue122)).spr_u21A1__u2544_();
                  com.spire.presentation.packages.sprmur[] recoveredValue125 = recoveredValue124;
                  int recoveredValue126 = recoveredValue124.length;
                  int recoveredValue127 = recoveredValue126;
                  int recoveredValue128 = 0;
                  int recoveredValue129 = (int)(recoveredValue118);
                  int recoveredValue130 = (int)(recoveredValue128);
                  int recoveredValue131 = (int)(0);
                  looprecoveredValue132: while (true) {
                     if (recoveredValue131 >= recoveredValue127) {
                        int recoveredValue133 = recoveredValue119 + (1);
                        int recoveredValue134 = (int)(recoveredValue129);
                        int recoveredValue135 = (int)(recoveredValue133);
                        int recoveredValue136 = (int)(recoveredValue133);
                        recoveredValue118 = recoveredValue134;
                        recoveredValue119 = recoveredValue135;
                        recoveredValue120 = recoveredValue136;
                        continue looprecoveredValue121;
                     } else {
                        com.spire.presentation.packages.sprmur recoveredValue137 = recoveredValue125[recoveredValue130];
                        com.spire.presentation.packages.sprmur recoveredValue138 = recoveredValue137;
                        java.lang.Class recoveredValue139 = com.spire.presentation.packages.sprzas.class;
                        java.lang.Object recoveredValue140 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue137), (java.lang.Class)(recoveredValue139));
                        com.spire.presentation.packages.sprzas recoveredValue141 = (com.spire.presentation.packages.sprzas)((java.lang.Object)(recoveredValue140));
                        com.spire.presentation.packages.sprzas recoveredValue142 = recoveredValue141;
                        if (recoveredValue141 == null) {
                           int recoveredValue143 = recoveredValue130 + (1);
                           int recoveredValue144 = (int)(recoveredValue129);
                           int recoveredValue145 = (int)(recoveredValue143);
                           int recoveredValue146 = (int)(recoveredValue143);
                           recoveredValue129 = recoveredValue144;
                           recoveredValue130 = recoveredValue145;
                           recoveredValue131 = recoveredValue146;
                           continue looprecoveredValue132;
                        } else {
                           int recoveredValue147 = 0;
                           int recoveredValue148 = (int)(recoveredValue129);
                           int recoveredValue149 = (int)(recoveredValue147);
                           int recoveredValue150 = (int)(0);
                           looprecoveredValue151: while (true) {
                              java.lang.String recoveredValue152 = ((com.spire.presentation.packages.sprzas)(recoveredValue142)).spr_u2247__u2543_();
                              int recoveredValue153 = ((java.lang.String)(recoveredValue152)).length();
                              if (recoveredValue150 >= recoveredValue153) {
                                 int recoveredValue154 = recoveredValue130 + (1);
                                 int recoveredValue155 = (int)(recoveredValue148);
                                 int recoveredValue156 = (int)(recoveredValue154);
                                 int recoveredValue157 = (int)(recoveredValue154);
                                 recoveredValue129 = recoveredValue155;
                                 recoveredValue130 = recoveredValue156;
                                 recoveredValue131 = recoveredValue157;
                                 continue looprecoveredValue132;
                              } else {
                                 com.spire.presentation.packages.sprgos recoveredValue158 = recoveredValue5[recoveredValue148];
                                 com.spire.presentation.packages.sprgos recoveredValue159 = recoveredValue158;
                                 com.spire.presentation.packages.sprgeja recoveredValue160 = recoveredValue2[recoveredValue148];
                                 com.spire.presentation.packages.sprgeja recoveredValue161 = recoveredValue160;
                                 ((com.spire.presentation.packages.sprgos)(recoveredValue159)).spr_u2514__u2546_((double)(recoveredValue7), (double)(recoveredValue7), (boolean)(((0 & 1) != 0)));
                                 ((com.spire.presentation.packages.sprgos)(recoveredValue159)).spr_u201D__u2546_();
                                 ((com.spire.presentation.packages.sprgos)(recoveredValue159)).spr_u2326__u2546_();
                                 double recoveredValue162 = (1.0D / recoveredValue7);
                                 double recoveredValue163 = (1.0D / recoveredValue7);
                                 ((com.spire.presentation.packages.sprgos)(recoveredValue159)).spr_u2514__u2546_((double)(recoveredValue162), (double)(recoveredValue163), (boolean)(((0 & 1) != 0)));
                                 ((com.spire.presentation.packages.sprgos)(recoveredValue159)).spr_u201D__u2546_();
                                 com.spire.presentation.packages.sprrsr recoveredValue167 = new com.spire.presentation.packages.sprrsr((com.spire.presentation.packages.sprrks)((com.spire.presentation.packages.sprqwr.spr_u25CD__u2544_((com.spire.presentation.packages.sprgos)(recoveredValue159)))), (com.spire.presentation.packages.spriyr)((((com.spire.presentation.packages.sprmur)(recoveredValue138)).spr_u222E__u2519_())));
                                 com.spire.presentation.packages.sprrsr recoveredValue168 = recoveredValue167;
                                 java.util.ArrayList recoveredValue169 = ((com.spire.presentation.packages.sprucs)(this)).spr_u2020_;
                                 boolean recoveredValue170 = ((java.util.ArrayList)(recoveredValue169)).add((java.lang.Object)(recoveredValue168));
                                 java.util.ArrayList recoveredValue171 = ((com.spire.presentation.packages.sprucs)(this)).spr_u2031_;
                                 float recoveredValue174;
                                 double recoveredValue175;
                                 float recoveredValue176;
                                 double recoveredValue177;
                                 float recoveredValue178;
                                 double recoveredValue179;
                                 float recoveredValue180;
                                 double recoveredValue181;
                                 int recoveredValue182;
                                 com.spire.presentation.packages.sprbbs recoveredValue183;
                                 com.spire.presentation.packages.sprctr recoveredValue184 = new com.spire.presentation.packages.sprctr((switch (0) { default -> {
                                    recoveredValue183 = new com.spire.presentation.packages.sprbbs((switch (0) { default -> {
                                    recoveredValue174 = ((com.spire.presentation.packages.sprgeja)(recoveredValue161)).spr_u2580__u2509_();
                                    recoveredValue175 = (double)(recoveredValue174);
                                    recoveredValue176 = ((com.spire.presentation.packages.sprgeja)(recoveredValue161)).spr_u250E__u250A_();
                                    recoveredValue177 = (double)(recoveredValue176);
                                    recoveredValue178 = ((com.spire.presentation.packages.sprgeja)(recoveredValue161)).spr_u2109__u2513_();
                                    recoveredValue179 = (double)(recoveredValue178);
                                    recoveredValue180 = ((com.spire.presentation.packages.sprgeja)(recoveredValue161)).spr_u2518__u250A_();
                                    recoveredValue181 = (double)(recoveredValue180);
                                    recoveredValue182 = recoveredValue148 + (1);
                                    yield (double)(recoveredValue175);
                                 } }), (double)(recoveredValue177), (double)(recoveredValue179), (double)(recoveredValue181));
                                    yield (com.spire.presentation.packages.sprrsr)(recoveredValue168);
                                 } }), (com.spire.presentation.packages.sprbbs)(recoveredValue183));
                                 boolean recoveredValue185 = ((java.util.ArrayList)(recoveredValue171)).add((java.lang.Object)(recoveredValue184));
                                 int recoveredValue186 = recoveredValue149 + (1);
                                 int recoveredValue187 = (int)(recoveredValue182);
                                 int recoveredValue188 = (int)(recoveredValue186);
                                 int recoveredValue189 = (int)(recoveredValue186);
                                 recoveredValue148 = recoveredValue187;
                                 recoveredValue149 = recoveredValue188;
                                 recoveredValue150 = recoveredValue189;
                                 continue looprecoveredValue151;
                              }
                           }
                        }
                     }
                  }
               }
            }
         } else {
            com.spire.presentation.packages.sprbbs recoveredValue190 = this.spr_u2020__u2545_((com.spire.presentation.packages.sprgeja[])(recoveredValue2));
            com.spire.presentation.packages.sprbbs recoveredValue191 = recoveredValue190;
            com.spire.presentation.packages.sprgms recoveredValue192 = ((com.spire.presentation.packages.sprucs)(this)).spr_u201D_;
            com.spire.presentation.packages.sprdxr recoveredValue193 = ((com.spire.presentation.packages.sprgms)(recoveredValue192)).spr_u215A__u2543_();
            double recoveredValue194 = ((com.spire.presentation.packages.sprdxr)(recoveredValue193)).spr_u2018__u2544_();
            double recoveredValue195 = ((com.spire.presentation.packages.sprbbs)(recoveredValue191)).spr_u222B__u00AC_();
            double recoveredValue196 = (recoveredValue194 / recoveredValue195);
            double recoveredValue197 = recoveredValue196;
            com.spire.presentation.packages.sprgms recoveredValue198 = ((com.spire.presentation.packages.sprucs)(this)).spr_u201D_;
            com.spire.presentation.packages.sprdxr recoveredValue199 = ((com.spire.presentation.packages.sprgms)(recoveredValue198)).spr_u215A__u2543_();
            double recoveredValue200 = ((com.spire.presentation.packages.sprdxr)(recoveredValue199)).spr_u2242__u2543_();
            double recoveredValue201 = ((com.spire.presentation.packages.sprbbs)(recoveredValue191)).spr_u2525__uFEFF__u2014_();
            double recoveredValue202 = (recoveredValue200 / recoveredValue201);
            double recoveredValue203 = recoveredValue202;
            double recoveredValue204 = java.lang.Math.max((double)(recoveredValue197), (double)(recoveredValue203));
            double recoveredValue205 = (2.0D * recoveredValue204);
            double recoveredValue206 = java.lang.Math.min((double)(recoveredValue7), (double)(recoveredValue205));
            double recoveredValue207 = recoveredValue206;
            com.spire.presentation.packages.sprksr recoveredValue208 = ((com.spire.presentation.packages.sprucs)(this)).spr_u203C_;
            com.spire.presentation.packages.sprisr[] recoveredValue209 = ((com.spire.presentation.packages.sprksr)(recoveredValue208)).spr_u00A7__u00A9_();
            com.spire.presentation.packages.sprisr[] recoveredValue210 = recoveredValue209;
            int recoveredValue211 = recoveredValue209.length;
            int recoveredValue212 = recoveredValue211;
            int recoveredValue213 = 0;
            int recoveredValue214 = (int)(recoveredValue6);
            int recoveredValue215 = (int)(recoveredValue213);
            int recoveredValue216 = (int)(0);
            looprecoveredValue217: while (true) {
               if (recoveredValue216 >= recoveredValue212) {
                  return;
               } else {
                  com.spire.presentation.packages.sprisr recoveredValue218 = recoveredValue210[recoveredValue215];
                  com.spire.presentation.packages.sprisr recoveredValue219 = recoveredValue218;
                  com.spire.presentation.packages.sprmur[] recoveredValue220 = ((com.spire.presentation.packages.sprisr)(recoveredValue218)).spr_u21A1__u2544_();
                  com.spire.presentation.packages.sprmur[] recoveredValue221 = recoveredValue220;
                  int recoveredValue222 = recoveredValue220.length;
                  int recoveredValue223 = recoveredValue222;
                  int recoveredValue224 = 0;
                  int recoveredValue225 = (int)(recoveredValue214);
                  int recoveredValue226 = (int)(recoveredValue224);
                  int recoveredValue227 = (int)(0);
                  looprecoveredValue228: while (true) {
                     if (recoveredValue227 >= recoveredValue223) {
                        int recoveredValue229 = recoveredValue215 + (1);
                        int recoveredValue230 = (int)(recoveredValue225);
                        int recoveredValue231 = (int)(recoveredValue229);
                        int recoveredValue232 = (int)(recoveredValue229);
                        recoveredValue214 = recoveredValue230;
                        recoveredValue215 = recoveredValue231;
                        recoveredValue216 = recoveredValue232;
                        continue looprecoveredValue217;
                     } else {
                        com.spire.presentation.packages.sprmur recoveredValue233 = recoveredValue221[recoveredValue226];
                        com.spire.presentation.packages.sprmur recoveredValue234 = recoveredValue233;
                        java.lang.Class recoveredValue235 = com.spire.presentation.packages.sprzas.class;
                        java.lang.Object recoveredValue236 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue233), (java.lang.Class)(recoveredValue235));
                        com.spire.presentation.packages.sprzas recoveredValue237 = (com.spire.presentation.packages.sprzas)((java.lang.Object)(recoveredValue236));
                        com.spire.presentation.packages.sprzas recoveredValue238 = recoveredValue237;
                        if (recoveredValue237 == null) {
                           int recoveredValue239 = recoveredValue226 + (1);
                           int recoveredValue240 = (int)(recoveredValue225);
                           int recoveredValue241 = (int)(recoveredValue239);
                           int recoveredValue242 = (int)(recoveredValue239);
                           recoveredValue225 = recoveredValue240;
                           recoveredValue226 = recoveredValue241;
                           recoveredValue227 = recoveredValue242;
                           continue looprecoveredValue228;
                        } else {
                           int recoveredValue243 = 0;
                           int recoveredValue244 = (int)(recoveredValue225);
                           int recoveredValue245 = (int)(recoveredValue243);
                           int recoveredValue246 = (int)(0);
                           looprecoveredValue247: while (true) {
                              java.lang.String recoveredValue248 = ((com.spire.presentation.packages.sprzas)(recoveredValue238)).spr_u2247__u2543_();
                              int recoveredValue249 = ((java.lang.String)(recoveredValue248)).length();
                              if (recoveredValue246 >= recoveredValue249) {
                                 int recoveredValue250 = recoveredValue226 + (1);
                                 int recoveredValue251 = (int)(recoveredValue244);
                                 int recoveredValue252 = (int)(recoveredValue250);
                                 int recoveredValue253 = (int)(recoveredValue250);
                                 recoveredValue225 = recoveredValue251;
                                 recoveredValue226 = recoveredValue252;
                                 recoveredValue227 = recoveredValue253;
                                 continue looprecoveredValue228;
                              } else {
                                 com.spire.presentation.packages.sprgos recoveredValue254 = recoveredValue5[recoveredValue244];
                                 com.spire.presentation.packages.sprgos recoveredValue255 = recoveredValue254;
                                 com.spire.presentation.packages.sprgeja recoveredValue256 = recoveredValue2[recoveredValue244];
                                 com.spire.presentation.packages.sprgeja recoveredValue257 = recoveredValue256;
                                 ((com.spire.presentation.packages.sprgos)(recoveredValue255)).spr_u2514__u2546_((double)(recoveredValue207), (double)(recoveredValue207), (boolean)(((0 & 1) != 0)));
                                 ((com.spire.presentation.packages.sprgos)(recoveredValue255)).spr_u201D__u2546_();
                                 ((com.spire.presentation.packages.sprgos)(recoveredValue255)).spr_u2326__u2546_();
                                 double recoveredValue258 = (1.0D / recoveredValue207);
                                 double recoveredValue259 = (1.0D / recoveredValue207);
                                 ((com.spire.presentation.packages.sprgos)(recoveredValue255)).spr_u2514__u2546_((double)(recoveredValue258), (double)(recoveredValue259), (boolean)(((0 & 1) != 0)));
                                 ((com.spire.presentation.packages.sprgos)(recoveredValue255)).spr_u201D__u2546_();
                                 com.spire.presentation.packages.sprrsr recoveredValue263 = new com.spire.presentation.packages.sprrsr((com.spire.presentation.packages.sprrks)((com.spire.presentation.packages.sprqwr.spr_u25CD__u2544_((com.spire.presentation.packages.sprgos)(recoveredValue255)))), (com.spire.presentation.packages.spriyr)((((com.spire.presentation.packages.sprmur)(recoveredValue234)).spr_u222E__u2519_())));
                                 com.spire.presentation.packages.sprrsr recoveredValue264 = recoveredValue263;
                                 java.util.ArrayList recoveredValue265 = ((com.spire.presentation.packages.sprucs)(this)).spr_u2020_;
                                 boolean recoveredValue266 = ((java.util.ArrayList)(recoveredValue265)).add((java.lang.Object)(recoveredValue264));
                                 java.util.ArrayList recoveredValue267 = ((com.spire.presentation.packages.sprucs)(this)).spr_u2031_;
                                 float recoveredValue270;
                                 double recoveredValue271;
                                 float recoveredValue272;
                                 double recoveredValue273;
                                 float recoveredValue274;
                                 double recoveredValue275;
                                 float recoveredValue276;
                                 double recoveredValue277;
                                 int recoveredValue278;
                                 com.spire.presentation.packages.sprbbs recoveredValue279;
                                 com.spire.presentation.packages.sprctr recoveredValue280 = new com.spire.presentation.packages.sprctr((switch (0) { default -> {
                                    recoveredValue279 = new com.spire.presentation.packages.sprbbs((switch (0) { default -> {
                                    recoveredValue270 = ((com.spire.presentation.packages.sprgeja)(recoveredValue257)).spr_u2580__u2509_();
                                    recoveredValue271 = (double)(recoveredValue270);
                                    recoveredValue272 = ((com.spire.presentation.packages.sprgeja)(recoveredValue257)).spr_u250E__u250A_();
                                    recoveredValue273 = (double)(recoveredValue272);
                                    recoveredValue274 = ((com.spire.presentation.packages.sprgeja)(recoveredValue257)).spr_u2109__u2513_();
                                    recoveredValue275 = (double)(recoveredValue274);
                                    recoveredValue276 = ((com.spire.presentation.packages.sprgeja)(recoveredValue257)).spr_u2518__u250A_();
                                    recoveredValue277 = (double)(recoveredValue276);
                                    recoveredValue278 = recoveredValue244 + (1);
                                    yield (double)(recoveredValue271);
                                 } }), (double)(recoveredValue273), (double)(recoveredValue275), (double)(recoveredValue277));
                                    yield (com.spire.presentation.packages.sprrsr)(recoveredValue264);
                                 } }), (com.spire.presentation.packages.sprbbs)(recoveredValue279));
                                 boolean recoveredValue281 = ((java.util.ArrayList)(recoveredValue267)).add((java.lang.Object)(recoveredValue280));
                                 int recoveredValue282 = recoveredValue245 + (1);
                                 int recoveredValue283 = (int)(recoveredValue278);
                                 int recoveredValue284 = (int)(recoveredValue282);
                                 int recoveredValue285 = (int)(recoveredValue282);
                                 recoveredValue244 = recoveredValue283;
                                 recoveredValue245 = recoveredValue284;
                                 recoveredValue246 = recoveredValue285;
                                 continue looprecoveredValue247;
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private com.spire.presentation.packages.sprbbs spr_u2020__u2545_(com.spire.presentation.packages.sprgeja[] arg0) {
      int recoveredValue0 = arg0.length;
      if (!(recoveredValue0 != 0)) {
         com.spire.presentation.packages.sprbbs recoveredValue2 = new com.spire.presentation.packages.sprbbs();
         return (com.spire.presentation.packages.sprbbs)(recoveredValue2);
      }
      double recoveredValue3 = 1.7976931348623157e+308D;
      double recoveredValue4 = -1.7976931348623157e+308D;
      double recoveredValue5 = 1.7976931348623157e+308D;
      double recoveredValue6 = -1.7976931348623157e+308D;
      com.spire.presentation.packages.sprgeja[] recoveredValue7 = arg0;
      int recoveredValue8 = arg0.length;
      int recoveredValue9 = recoveredValue8;
      int recoveredValue10 = 0;
      double recoveredValue11 = (double)(recoveredValue3);
      double recoveredValue12 = (double)(recoveredValue4);
      double recoveredValue13 = (double)(recoveredValue5);
      double recoveredValue14 = (double)(recoveredValue6);
      int recoveredValue15 = (int)(recoveredValue10);
      int recoveredValue16 = (int)(0);
      looprecoveredValue17: while (true) {
         if (recoveredValue16 >= recoveredValue9) {
            com.spire.presentation.packages.sprbbs recoveredValue19 = new com.spire.presentation.packages.sprbbs((double)(recoveredValue11), (double)(recoveredValue13), (double)(recoveredValue12), (double)(recoveredValue14));
            return (com.spire.presentation.packages.sprbbs)(recoveredValue19);
         } else {
            com.spire.presentation.packages.sprgeja recoveredValue20 = recoveredValue7[recoveredValue15];
            com.spire.presentation.packages.sprgeja recoveredValue21 = recoveredValue20;
            float recoveredValue22 = ((com.spire.presentation.packages.sprgeja)(recoveredValue21)).spr_u2580__u2509_();
            double recoveredValue23 = (double)(recoveredValue22);
            double recoveredValue24 = java.lang.Math.min((double)(recoveredValue11), (double)(recoveredValue23));
            double recoveredValue25 = recoveredValue24;
            float recoveredValue26 = ((com.spire.presentation.packages.sprgeja)(recoveredValue21)).spr_u2109__u2513_();
            double recoveredValue27 = (double)(recoveredValue26);
            double recoveredValue28 = java.lang.Math.max((double)(recoveredValue12), (double)(recoveredValue27));
            double recoveredValue29 = recoveredValue28;
            float recoveredValue30 = ((com.spire.presentation.packages.sprgeja)(recoveredValue21)).spr_u250E__u250A_();
            double recoveredValue31 = (double)(recoveredValue30);
            double recoveredValue32 = java.lang.Math.min((double)(recoveredValue13), (double)(recoveredValue31));
            double recoveredValue33 = recoveredValue32;
            float recoveredValue34 = ((com.spire.presentation.packages.sprgeja)(recoveredValue21)).spr_u2518__u250A_();
            int recoveredValue35 = recoveredValue15 + (1);
            double recoveredValue36 = (double)(recoveredValue34);
            double recoveredValue37 = java.lang.Math.max((double)(recoveredValue14), (double)(recoveredValue36));
            double recoveredValue38 = recoveredValue37;
            double recoveredValue39 = (double)(recoveredValue25);
            double recoveredValue40 = (double)(recoveredValue29);
            double recoveredValue41 = (double)(recoveredValue33);
            double recoveredValue42 = (double)(recoveredValue38);
            int recoveredValue43 = (int)(recoveredValue35);
            int recoveredValue44 = (int)(recoveredValue35);
            recoveredValue11 = recoveredValue39;
            recoveredValue12 = recoveredValue40;
            recoveredValue13 = recoveredValue41;
            recoveredValue14 = recoveredValue42;
            recoveredValue15 = recoveredValue43;
            recoveredValue16 = recoveredValue44;
            continue looprecoveredValue17;
         }
      }
   }
}
