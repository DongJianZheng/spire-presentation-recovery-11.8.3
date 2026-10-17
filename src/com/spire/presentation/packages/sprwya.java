package com.spire.presentation.packages;

import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class sprwya implements spry {
   private sprcya spr_u2031_;

   @Override
   public sprwnd spr_u2503_/* $VF was: spr┃ */() {
      sprzya sprzya = null;
      ExecutorService executorservice = Executors.newCachedThreadPool();
      ArrayList arraylist = new ArrayList();

      int i;
      for (int l = i = this.spr_u2031_.spr_u2021_; l >= 0; l = i) {
         i--;
         arraylist.add(executorservice.submit(new sprthb(this, null)));
      }

      executorservice.shutdown();
      ArrayList arraylist1 = new ArrayList();

      int j;
      for (int k = j = this.spr_u2031_.spr_u2021_; k >= 0; k = --j) {
         Future future = (Future)arraylist.get(j);

         try {
            arraylist1.add(future.get());
            if (j == this.spr_u2031_.spr_u2021_) {
               sprzya = new sprzya(((sprsza)future.get()).spr_u2026_, this.spr_u2031_.spr_u2594__u2046_/* $VF was: spr▔⁆ */());
            }
         } catch (Exception exception) {
            throw new IllegalStateException(exception);
         }
      }

      sprhbb sprhbb = new sprhbb(arraylist1, sprzya);
      return new sprwnd(sprzya, sprhbb);
   }

   @Override
   public void spr_u250D_/* $VF was: spr┍ */(sprccb sprccb) {
      this.spr_u2031_ = (sprcya)sprccb;
   }

   public com.spire.presentation.packages.sprsza spr_u2031__u2042_() {
      looprecoveredValue0: while (true) {
         com.spire.presentation.packages.spryya recoveredValue1 = this.spr_u00A9__u2046_();
         com.spire.presentation.packages.spryya recoveredValue2 = recoveredValue1;
         boolean recoveredValue3 = ((com.spire.presentation.packages.spryya)(recoveredValue1)).spr_u232D__u2046_();
         if ((recoveredValue3 ? 1 : 0) == 0) {
            continue looprecoveredValue0;
         } else {
            return (com.spire.presentation.packages.sprsza)(recoveredValue2);
         }
      }
   }

   public sprwnd spr_u2579__u2046_/* $VF was: spr╹⁆ */() {
      ArrayList arraylist = new ArrayList();
      sprzya sprzya = null;

      int i;
      for (int j = i = this.spr_u2031_.spr_u2021_; j >= 0; j = --i) {
         sprsza sprsza = this.spr_u2031__u2042_/* $VF was: spr‱⁂ */();
         arraylist.add(sprsza);
         if (i == 0) {
            sprzya = new sprzya(sprsza.spr_u2026_, this.spr_u2031_.spr_u2594__u2046_/* $VF was: spr▔⁆ */());
         }
      }

      sprhbb sprhbb = new sprhbb(arraylist, sprzya);
      return new sprwnd(sprzya, sprhbb);
   }

   private com.spire.presentation.packages.spryya spr_u00A9__u2046_() {
      com.spire.presentation.packages.sprcya recoveredValue0 = ((com.spire.presentation.packages.sprwya)(this)).spr_u2031_;
      int recoveredValue1 = ((com.spire.presentation.packages.sprcya)(recoveredValue0)).spr_uFE3C_;
      int recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprcya recoveredValue3 = ((com.spire.presentation.packages.sprwya)(this)).spr_u2031_;
      int recoveredValue4 = ((com.spire.presentation.packages.sprcya)(recoveredValue3)).spr_u222E_;
      int recoveredValue5 = recoveredValue4;
      com.spire.presentation.packages.sprcya recoveredValue6 = ((com.spire.presentation.packages.sprwya)(this)).spr_u2031_;
      int recoveredValue7 = ((com.spire.presentation.packages.sprcya)(recoveredValue6)).spr_u2023_;
      int recoveredValue8 = recoveredValue7;
      com.spire.presentation.packages.sprcya recoveredValue9 = ((com.spire.presentation.packages.sprwya)(this)).spr_u2031_;
      int recoveredValue10 = ((com.spire.presentation.packages.sprcya)(recoveredValue9)).spr_u2019_;
      int recoveredValue11 = recoveredValue10;
      com.spire.presentation.packages.sprcya recoveredValue12 = ((com.spire.presentation.packages.sprwya)(this)).spr_u2031_;
      int recoveredValue13 = ((com.spire.presentation.packages.sprcya)(recoveredValue12)).spr_u2030_;
      int recoveredValue14 = recoveredValue13;
      com.spire.presentation.packages.sprcya recoveredValue15 = ((com.spire.presentation.packages.sprwya)(this)).spr_u2031_;
      int recoveredValue16 = ((com.spire.presentation.packages.sprcya)(recoveredValue15)).spr_u2020_;
      int recoveredValue17 = recoveredValue16;
      com.spire.presentation.packages.sprcya recoveredValue18 = ((com.spire.presentation.packages.sprwya)(this)).spr_u2031_;
      int recoveredValue19 = ((com.spire.presentation.packages.sprcya)(recoveredValue18)).spr_u2031_;
      int recoveredValue20 = recoveredValue19;
      int recoveredValue21 = (2 * recoveredValue2);
      int recoveredValue22 = (recoveredValue21 + 1);
      int recoveredValue23 = recoveredValue22;
      com.spire.presentation.packages.sprcya recoveredValue24 = ((com.spire.presentation.packages.sprwya)(this)).spr_u2031_;
      boolean recoveredValue25 = ((com.spire.presentation.packages.sprcya)(recoveredValue24)).spr_uFE34_;
      boolean recoveredValue26 = recoveredValue25;
      looprecoveredValue27: while (true) {
         com.spire.presentation.packages.sprcya recoveredValue28 = ((com.spire.presentation.packages.sprwya)(this)).spr_u2031_;
         int recoveredValue29 = ((com.spire.presentation.packages.sprcya)(recoveredValue28)).spr_u00A7_;
         java.lang.Object recoveredValue41;
         joinrecoveredValue30: {
   if (recoveredValue29 != 0) {
            int recoveredValue31 = (recoveredValue17 + 1);
            java.security.SecureRandom recoveredValue33 = new java.security.SecureRandom();
            com.spire.presentation.packages.sprpqa recoveredValue34 = com.spire.presentation.packages.sprpqa.spr_u2543__u2020_((int)(recoveredValue2), (int)(recoveredValue11), (int)(recoveredValue14), (int)(recoveredValue31), (int)(recoveredValue17), (java.security.SecureRandom)(recoveredValue33));
            recoveredValue41 = (java.lang.Object)(recoveredValue34);
            break joinrecoveredValue30;
         } else {
            int recoveredValue36 = (recoveredValue8 + 1);
            java.security.SecureRandom recoveredValue38 = new java.security.SecureRandom();
            com.spire.presentation.packages.sprwua recoveredValue39 = com.spire.presentation.packages.sprwua.spr_u2440__u2020_((int)(recoveredValue2), (int)(recoveredValue36), (int)(recoveredValue8), (java.security.SecureRandom)(recoveredValue38));
            recoveredValue41 = (java.lang.Object)(recoveredValue39);
            break joinrecoveredValue30;
         }
         }
         java.lang.Object recoveredValue42 = recoveredValue41;
         com.spire.presentation.packages.sprama recoveredValue43 = ((com.spire.presentation.packages.sprk)(recoveredValue42)).spr_u2247_();
         com.spire.presentation.packages.sprama recoveredValue44 = recoveredValue43;
         if ((recoveredValue26 ? 1 : 0) == 0) {
            com.spire.presentation.packages.sprama recoveredValue45 = ((com.spire.presentation.packages.sprama)(recoveredValue44)).spr_u215A__u2021_((int)(recoveredValue5));
            com.spire.presentation.packages.sprama recoveredValue46 = recoveredValue45;
            if (recoveredValue45 == null) {
               continue looprecoveredValue27;
            } else {
               com.spire.presentation.packages.sprvqa recoveredValue47 = ((com.spire.presentation.packages.sprama)(recoveredValue44)).spr_u215C__u2021_();
               com.spire.presentation.packages.sprvqa recoveredValue48 = recoveredValue47;
               looprecoveredValue49: while (true) {
                  com.spire.presentation.packages.sprcya recoveredValue50 = ((com.spire.presentation.packages.sprwya)(this)).spr_u2031_;
                  int recoveredValue51 = ((com.spire.presentation.packages.sprcya)(recoveredValue50)).spr_u00A7_;
                  java.lang.Object recoveredValue63;
                  joinrecoveredValue52: {
            if (recoveredValue51 != 0) {
                     int recoveredValue53 = (recoveredValue17 + 1);
                     java.security.SecureRandom recoveredValue55 = new java.security.SecureRandom();
                     com.spire.presentation.packages.sprpqa recoveredValue56 = com.spire.presentation.packages.sprpqa.spr_u2543__u2020_((int)(recoveredValue2), (int)(recoveredValue11), (int)(recoveredValue14), (int)(recoveredValue53), (int)(recoveredValue17), (java.security.SecureRandom)(recoveredValue55));
                     recoveredValue63 = (java.lang.Object)(recoveredValue56);
                     break joinrecoveredValue52;
                  } else {
                     int recoveredValue58 = (recoveredValue8 + 1);
                     java.security.SecureRandom recoveredValue60 = new java.security.SecureRandom();
                     com.spire.presentation.packages.sprwua recoveredValue61 = com.spire.presentation.packages.sprwua.spr_u2440__u2020_((int)(recoveredValue2), (int)(recoveredValue58), (int)(recoveredValue8), (java.security.SecureRandom)(recoveredValue60));
                     recoveredValue63 = (java.lang.Object)(recoveredValue61);
                     break joinrecoveredValue52;
                  }
                  }
                  java.lang.Object recoveredValue64 = recoveredValue63;
                  com.spire.presentation.packages.sprama recoveredValue65 = ((com.spire.presentation.packages.sprk)(recoveredValue64)).spr_u2247_();
                  com.spire.presentation.packages.sprama recoveredValue66 = recoveredValue65;
                  if ((recoveredValue26 ? 1 : 0) == 0) {
                     com.spire.presentation.packages.sprama recoveredValue67 = ((com.spire.presentation.packages.sprama)(recoveredValue66)).spr_u215A__u2021_((int)(recoveredValue5));
                     if (recoveredValue67 == null) {
                        continue looprecoveredValue49;
                     } else {
                        com.spire.presentation.packages.sprvqa recoveredValue68 = ((com.spire.presentation.packages.sprama)(recoveredValue66)).spr_u215C__u2021_();
                        com.spire.presentation.packages.sprvqa recoveredValue69 = recoveredValue68;
                        java.math.BigInteger recoveredValue70 = ((com.spire.presentation.packages.sprvqa)(recoveredValue48)).spr_u201D_;
                        java.math.BigInteger recoveredValue71 = ((com.spire.presentation.packages.sprvqa)(recoveredValue69)).spr_u201D_;
                        com.spire.presentation.packages.sprfma recoveredValue72 = com.spire.presentation.packages.sprfma.spr_u250A__u2020_((java.math.BigInteger)(recoveredValue70), (java.math.BigInteger)(recoveredValue71));
                        com.spire.presentation.packages.sprfma recoveredValue73 = recoveredValue72;
                        java.math.BigInteger recoveredValue74 = ((com.spire.presentation.packages.sprfma)(recoveredValue72)).spr_u2031_;
                        java.math.BigInteger recoveredValue75 = java.math.BigInteger.ONE;
                        boolean recoveredValue76 = ((java.math.BigInteger)(recoveredValue74)).equals((java.lang.Object)(recoveredValue75));
                        if ((recoveredValue76 ? 1 : 0) == 0) {
                           continue looprecoveredValue49;
                        } else {
                           com.spire.presentation.packages.sprwna recoveredValue77 = ((com.spire.presentation.packages.sprvqa)(recoveredValue48)).spr_u2031_;
                           java.lang.Object recoveredValue78 = ((com.spire.presentation.packages.sprwna)(recoveredValue77)).clone();
                           com.spire.presentation.packages.sprwna recoveredValue79 = (com.spire.presentation.packages.sprwna)((java.lang.Object)(recoveredValue78));
                           com.spire.presentation.packages.sprwna recoveredValue80 = recoveredValue79;
                           java.math.BigInteger recoveredValue81 = ((com.spire.presentation.packages.sprfma)(recoveredValue73)).spr_u203C_;
                           long recoveredValue82 = (long)(recoveredValue5);
                           java.math.BigInteger recoveredValue83 = java.math.BigInteger.valueOf((long)(recoveredValue82));
                           java.math.BigInteger recoveredValue84 = ((java.math.BigInteger)(recoveredValue81)).multiply((java.math.BigInteger)(recoveredValue83));
                           ((com.spire.presentation.packages.sprwna)(recoveredValue80)).spr_u232D__u2020_((java.math.BigInteger)(recoveredValue84));
                           com.spire.presentation.packages.sprwna recoveredValue85 = ((com.spire.presentation.packages.sprvqa)(recoveredValue69)).spr_u2031_;
                           java.lang.Object recoveredValue86 = ((com.spire.presentation.packages.sprwna)(recoveredValue85)).clone();
                           com.spire.presentation.packages.sprwna recoveredValue87 = (com.spire.presentation.packages.sprwna)((java.lang.Object)(recoveredValue86));
                           com.spire.presentation.packages.sprwna recoveredValue88 = recoveredValue87;
                           java.math.BigInteger recoveredValue89 = ((com.spire.presentation.packages.sprfma)(recoveredValue73)).spr_u201D_;
                           int recoveredValue90 = -(recoveredValue5);
                           long recoveredValue91 = (long)(recoveredValue90);
                           java.math.BigInteger recoveredValue92 = java.math.BigInteger.valueOf((long)(recoveredValue91));
                           java.math.BigInteger recoveredValue93 = ((java.math.BigInteger)(recoveredValue89)).multiply((java.math.BigInteger)(recoveredValue92));
                           ((com.spire.presentation.packages.sprwna)(recoveredValue88)).spr_u232D__u2020_((java.math.BigInteger)(recoveredValue93));
                           com.spire.presentation.packages.sprcya recoveredValue94 = ((com.spire.presentation.packages.sprwya)(this)).spr_u2031_;
                           int recoveredValue95 = ((com.spire.presentation.packages.sprcya)(recoveredValue94)).spr_u203C_;
                           if (recoveredValue95 != 0) {
                              int recoveredValue96 = 0;
                              int recoveredValue97 = 1;
                              int recoveredValue98 = (int)(recoveredValue96);
                              int recoveredValue99 = (int)(recoveredValue97);
                              int recoveredValue100 = (int)(1);
                              looprecoveredValue101: while (true) {
                                 if (recoveredValue100 >= recoveredValue2) {
                                    com.spire.presentation.packages.sprwna recoveredValue102 = ((com.spire.presentation.packages.sprvqa)(recoveredValue48)).spr_u2031_;
                                    java.math.BigDecimal recoveredValue105 = new java.math.BigDecimal((java.math.BigInteger)((((com.spire.presentation.packages.sprvqa)(recoveredValue48)).spr_u201D_)));
                                    int recoveredValue106 = ((com.spire.presentation.packages.sprwna)(recoveredValue88)).spr_u2512__u2020_();
                                    int recoveredValue107 = (recoveredValue106 + 1);
                                    int recoveredValue108 = (recoveredValue107 + recoveredValue98);
                                    com.spire.presentation.packages.sprbta recoveredValue109 = ((com.spire.presentation.packages.sprwna)(recoveredValue102)).spr_u2582__u2021_((java.math.BigDecimal)(recoveredValue105), (int)(recoveredValue108));
                                    com.spire.presentation.packages.sprbta recoveredValue110 = recoveredValue109;
                                    com.spire.presentation.packages.sprwna recoveredValue111 = ((com.spire.presentation.packages.sprvqa)(recoveredValue69)).spr_u2031_;
                                    java.math.BigDecimal recoveredValue114 = new java.math.BigDecimal((java.math.BigInteger)((((com.spire.presentation.packages.sprvqa)(recoveredValue69)).spr_u201D_)));
                                    int recoveredValue115 = ((com.spire.presentation.packages.sprwna)(recoveredValue80)).spr_u2512__u2020_();
                                    int recoveredValue116 = (recoveredValue115 + 1);
                                    int recoveredValue117 = (recoveredValue116 + recoveredValue98);
                                    com.spire.presentation.packages.sprbta recoveredValue118 = ((com.spire.presentation.packages.sprwna)(recoveredValue111)).spr_u2582__u2021_((java.math.BigDecimal)(recoveredValue114), (int)(recoveredValue117));
                                    com.spire.presentation.packages.sprbta recoveredValue119 = recoveredValue118;
                                    com.spire.presentation.packages.sprbta recoveredValue120 = ((com.spire.presentation.packages.sprbta)(recoveredValue110)).spr_u222F_((com.spire.presentation.packages.sprwna)(recoveredValue88));
                                    com.spire.presentation.packages.sprbta recoveredValue121 = recoveredValue120;
                                    com.spire.presentation.packages.sprbta recoveredValue122 = ((com.spire.presentation.packages.sprbta)(recoveredValue119)).spr_u222F_((com.spire.presentation.packages.sprwna)(recoveredValue80));
                                    ((com.spire.presentation.packages.sprbta)(recoveredValue120)).spr_u253A__u2021_((com.spire.presentation.packages.sprbta)(recoveredValue122));
                                    ((com.spire.presentation.packages.sprbta)(recoveredValue120)).spr_u2505__u2020_();
                                    com.spire.presentation.packages.sprwna recoveredValue123 = ((com.spire.presentation.packages.sprbta)(recoveredValue120)).spr_u2153__u2021_();
                                    com.spire.presentation.packages.sprwna recoveredValue124 = recoveredValue123;
                                    java.lang.Object recoveredValue125 = ((com.spire.presentation.packages.sprwna)(recoveredValue88)).clone();
                                    com.spire.presentation.packages.sprwna recoveredValue126 = (com.spire.presentation.packages.sprwna)((java.lang.Object)(recoveredValue125));
                                    com.spire.presentation.packages.sprwna recoveredValue127 = recoveredValue126;
                                    com.spire.presentation.packages.sprwna recoveredValue128 = ((com.spire.presentation.packages.sprk)(recoveredValue42)).spr_u222F_((com.spire.presentation.packages.sprwna)(recoveredValue124));
                                    ((com.spire.presentation.packages.sprwna)(recoveredValue127)).spr_u2518__u2020_((com.spire.presentation.packages.sprwna)(recoveredValue128));
                                    java.lang.Object recoveredValue129 = ((com.spire.presentation.packages.sprwna)(recoveredValue80)).clone();
                                    com.spire.presentation.packages.sprwna recoveredValue130 = (com.spire.presentation.packages.sprwna)((java.lang.Object)(recoveredValue129));
                                    com.spire.presentation.packages.sprwna recoveredValue131 = recoveredValue130;
                                    com.spire.presentation.packages.sprwna recoveredValue132 = ((com.spire.presentation.packages.sprk)(recoveredValue64)).spr_u222F_((com.spire.presentation.packages.sprwna)(recoveredValue124));
                                    ((com.spire.presentation.packages.sprwna)(recoveredValue130)).spr_u2518__u2020_((com.spire.presentation.packages.sprwna)(recoveredValue132));
                                    com.spire.presentation.packages.sprama recoveredValue134 = new com.spire.presentation.packages.sprama((com.spire.presentation.packages.sprwna)(recoveredValue127));
                                    com.spire.presentation.packages.sprama recoveredValue135 = recoveredValue134;
                                    com.spire.presentation.packages.sprama recoveredValue137 = new com.spire.presentation.packages.sprama((com.spire.presentation.packages.sprwna)(recoveredValue131));
                                    com.spire.presentation.packages.sprama recoveredValue138 = recoveredValue137;
                                    this.spr_u2022__u2042_((com.spire.presentation.packages.sprama)(recoveredValue44), (com.spire.presentation.packages.sprama)(recoveredValue66), (com.spire.presentation.packages.sprama)(recoveredValue135), (com.spire.presentation.packages.sprama)(recoveredValue138), (int)(recoveredValue2));
                                    java.lang.Object recoveredValue148;
                                    com.spire.presentation.packages.sprama recoveredValue149;
                                    com.spire.presentation.packages.sprama recoveredValue150;
                                    joinrecoveredValue139: {
                              if (recoveredValue20 != 0) {
                                       java.lang.Object recoveredValue140 = recoveredValue64;
                                       com.spire.presentation.packages.sprama recoveredValue141 = ((com.spire.presentation.packages.sprama)(recoveredValue135)).spr_u222C_((com.spire.presentation.packages.sprama)(recoveredValue46), (int)(recoveredValue5));
                                       com.spire.presentation.packages.sprama recoveredValue142 = recoveredValue141;
                                       recoveredValue148 = (java.lang.Object)(recoveredValue140);
                              recoveredValue149 = (com.spire.presentation.packages.sprama)(recoveredValue142);
                              recoveredValue150 = (com.spire.presentation.packages.sprama)(recoveredValue141);
                                       break joinrecoveredValue139;
                                    } else {
                                       com.spire.presentation.packages.sprama recoveredValue144 = recoveredValue135;
                                       com.spire.presentation.packages.sprama recoveredValue145 = ((com.spire.presentation.packages.sprk)(recoveredValue64)).spr_u222C_((com.spire.presentation.packages.sprama)(recoveredValue46), (int)(recoveredValue5));
                                       com.spire.presentation.packages.sprama recoveredValue146 = recoveredValue145;
                                       recoveredValue148 = (java.lang.Object)(recoveredValue144);
                              recoveredValue149 = (com.spire.presentation.packages.sprama)(recoveredValue146);
                              recoveredValue150 = (com.spire.presentation.packages.sprama)(recoveredValue145);
                                       break joinrecoveredValue139;
                                    }
                                    }
                                    ((com.spire.presentation.packages.sprama)(recoveredValue150)).spr_u2557__u2020_((int)(recoveredValue5));
                                    com.spire.presentation.packages.spryya recoveredValue153 = new com.spire.presentation.packages.spryya((com.spire.presentation.packages.sprwya)(this), (com.spire.presentation.packages.sprk)(recoveredValue42), (com.spire.presentation.packages.sprk)(recoveredValue148), (com.spire.presentation.packages.sprama)(recoveredValue149), (com.spire.presentation.packages.sprama)(recoveredValue135), (com.spire.presentation.packages.sprama)(recoveredValue138), (com.spire.presentation.packages.sprcya)((((com.spire.presentation.packages.sprwya)(this)).spr_u2031_)));
                                    return (com.spire.presentation.packages.spryya)(recoveredValue153);
                                 } else {
                                    int recoveredValue154 = (recoveredValue99 * 10);
                                    int recoveredValue155 = recoveredValue98 + (1);
                                    int recoveredValue156 = recoveredValue154;
                                    int recoveredValue157 = (int)(recoveredValue155);
                                    int recoveredValue158 = (int)(recoveredValue156);
                                    int recoveredValue159 = (int)(recoveredValue154);
                                    recoveredValue98 = recoveredValue157;
                                    recoveredValue99 = recoveredValue158;
                                    recoveredValue100 = recoveredValue159;
                                    continue looprecoveredValue101;
                                 }
                              }
                           } else {
                              int[] recoveredValue160 = new int[recoveredValue2];
                              int[] recoveredValue161 = recoveredValue160;
                              int[] recoveredValue162 = new int[recoveredValue2];
                              int[] recoveredValue163 = recoveredValue162;
                              int[] recoveredValue164 = ((com.spire.presentation.packages.sprama)(recoveredValue44)).spr_u2026_;
                              int recoveredValue165 = recoveredValue164[0];
                              recoveredValue161[0] = recoveredValue165;
                              int[] recoveredValue166 = ((com.spire.presentation.packages.sprama)(recoveredValue66)).spr_u2026_;
                              int recoveredValue167 = recoveredValue166[0];
                              recoveredValue163[0] = recoveredValue167;
                              int recoveredValue168 = 1;
                              int recoveredValue169 = (int)(recoveredValue168);
                              int recoveredValue170 = (int)(1);
                              looprecoveredValue171: while (true) {
                                 if (recoveredValue170 >= recoveredValue2) {
                                    com.spire.presentation.packages.sprama recoveredValue173 = new com.spire.presentation.packages.sprama((int[])(recoveredValue161));
                                    com.spire.presentation.packages.sprama recoveredValue174 = recoveredValue173;
                                    com.spire.presentation.packages.sprama recoveredValue176 = new com.spire.presentation.packages.sprama((int[])(recoveredValue163));
                                    com.spire.presentation.packages.sprama recoveredValue177 = recoveredValue176;
                                    com.spire.presentation.packages.sprama recoveredValue178 = ((com.spire.presentation.packages.sprk)(recoveredValue42)).spr_u21A0_((com.spire.presentation.packages.sprama)(recoveredValue174));
                                    com.spire.presentation.packages.sprama recoveredValue179 = recoveredValue178;
                                    com.spire.presentation.packages.sprama recoveredValue180 = ((com.spire.presentation.packages.sprk)(recoveredValue64)).spr_u21A0_((com.spire.presentation.packages.sprama)(recoveredValue177));
                                    ((com.spire.presentation.packages.sprama)(recoveredValue178)).spr_u2528__u2020_((com.spire.presentation.packages.sprama)(recoveredValue180));
                                    com.spire.presentation.packages.sprvqa recoveredValue181 = ((com.spire.presentation.packages.sprama)(recoveredValue178)).spr_u215C__u2021_();
                                    com.spire.presentation.packages.sprvqa recoveredValue182 = recoveredValue181;
                                    com.spire.presentation.packages.sprwna recoveredValue183 = ((com.spire.presentation.packages.sprama)(recoveredValue174)).spr_u222F_((com.spire.presentation.packages.sprwna)(recoveredValue88));
                                    com.spire.presentation.packages.sprwna recoveredValue184 = recoveredValue183;
                                    com.spire.presentation.packages.sprwna recoveredValue185 = ((com.spire.presentation.packages.sprama)(recoveredValue177)).spr_u222F_((com.spire.presentation.packages.sprwna)(recoveredValue80));
                                    ((com.spire.presentation.packages.sprwna)(recoveredValue184)).spr_u2546__u2021_((com.spire.presentation.packages.sprwna)(recoveredValue185));
                                    com.spire.presentation.packages.sprwna recoveredValue186 = ((com.spire.presentation.packages.sprvqa)(recoveredValue182)).spr_u2031_;
                                    com.spire.presentation.packages.sprwna recoveredValue187 = ((com.spire.presentation.packages.sprwna)(recoveredValue184)).spr_u222F_((com.spire.presentation.packages.sprwna)(recoveredValue186));
                                    com.spire.presentation.packages.sprwna recoveredValue188 = recoveredValue187;
                                    java.math.BigInteger recoveredValue189 = ((com.spire.presentation.packages.sprvqa)(recoveredValue182)).spr_u201D_;
                                    ((com.spire.presentation.packages.sprwna)(recoveredValue188)).spr_u25CF__u2021_((java.math.BigInteger)(recoveredValue189));
                                    java.lang.Object recoveredValue190 = ((com.spire.presentation.packages.sprwna)(recoveredValue88)).clone();
                                    com.spire.presentation.packages.sprwna recoveredValue191 = (com.spire.presentation.packages.sprwna)((java.lang.Object)(recoveredValue190));
                                    com.spire.presentation.packages.sprwna recoveredValue192 = recoveredValue191;
                                    com.spire.presentation.packages.sprwna recoveredValue193 = ((com.spire.presentation.packages.sprk)(recoveredValue42)).spr_u222F_((com.spire.presentation.packages.sprwna)(recoveredValue188));
                                    ((com.spire.presentation.packages.sprwna)(recoveredValue192)).spr_u2518__u2020_((com.spire.presentation.packages.sprwna)(recoveredValue193));
                                    java.lang.Object recoveredValue194 = ((com.spire.presentation.packages.sprwna)(recoveredValue80)).clone();
                                    com.spire.presentation.packages.sprwna recoveredValue195 = (com.spire.presentation.packages.sprwna)((java.lang.Object)(recoveredValue194));
                                    com.spire.presentation.packages.sprwna recoveredValue196 = recoveredValue195;
                                    com.spire.presentation.packages.sprwna recoveredValue197 = ((com.spire.presentation.packages.sprk)(recoveredValue64)).spr_u222F_((com.spire.presentation.packages.sprwna)(recoveredValue188));
                                    ((com.spire.presentation.packages.sprwna)(recoveredValue195)).spr_u2518__u2020_((com.spire.presentation.packages.sprwna)(recoveredValue197));
                                    com.spire.presentation.packages.sprama recoveredValue199 = new com.spire.presentation.packages.sprama((com.spire.presentation.packages.sprwna)(recoveredValue192));
                                    com.spire.presentation.packages.sprama recoveredValue200 = recoveredValue199;
                                    com.spire.presentation.packages.sprama recoveredValue202 = new com.spire.presentation.packages.sprama((com.spire.presentation.packages.sprwna)(recoveredValue196));
                                    com.spire.presentation.packages.sprama recoveredValue203 = recoveredValue202;
                                    this.spr_u2022__u2042_((com.spire.presentation.packages.sprama)(recoveredValue44), (com.spire.presentation.packages.sprama)(recoveredValue66), (com.spire.presentation.packages.sprama)(recoveredValue200), (com.spire.presentation.packages.sprama)(recoveredValue203), (int)(recoveredValue2));
                                    java.lang.Object recoveredValue213;
                                    com.spire.presentation.packages.sprama recoveredValue214;
                                    com.spire.presentation.packages.sprama recoveredValue215;
                                    joinrecoveredValue204: {
                              if (recoveredValue20 != 0) {
                                       java.lang.Object recoveredValue205 = recoveredValue64;
                                       com.spire.presentation.packages.sprama recoveredValue206 = ((com.spire.presentation.packages.sprama)(recoveredValue200)).spr_u222C_((com.spire.presentation.packages.sprama)(recoveredValue46), (int)(recoveredValue5));
                                       com.spire.presentation.packages.sprama recoveredValue207 = recoveredValue206;
                                       recoveredValue213 = (java.lang.Object)(recoveredValue205);
                              recoveredValue214 = (com.spire.presentation.packages.sprama)(recoveredValue207);
                              recoveredValue215 = (com.spire.presentation.packages.sprama)(recoveredValue206);
                                       break joinrecoveredValue204;
                                    } else {
                                       com.spire.presentation.packages.sprama recoveredValue209 = recoveredValue200;
                                       com.spire.presentation.packages.sprama recoveredValue210 = ((com.spire.presentation.packages.sprk)(recoveredValue64)).spr_u222C_((com.spire.presentation.packages.sprama)(recoveredValue46), (int)(recoveredValue5));
                                       com.spire.presentation.packages.sprama recoveredValue211 = recoveredValue210;
                                       recoveredValue213 = (java.lang.Object)(recoveredValue209);
                              recoveredValue214 = (com.spire.presentation.packages.sprama)(recoveredValue211);
                              recoveredValue215 = (com.spire.presentation.packages.sprama)(recoveredValue210);
                                       break joinrecoveredValue204;
                                    }
                                    }
                                    ((com.spire.presentation.packages.sprama)(recoveredValue215)).spr_u2557__u2020_((int)(recoveredValue5));
                                    com.spire.presentation.packages.spryya recoveredValue218 = new com.spire.presentation.packages.spryya((com.spire.presentation.packages.sprwya)(this), (com.spire.presentation.packages.sprk)(recoveredValue42), (com.spire.presentation.packages.sprk)(recoveredValue213), (com.spire.presentation.packages.sprama)(recoveredValue214), (com.spire.presentation.packages.sprama)(recoveredValue200), (com.spire.presentation.packages.sprama)(recoveredValue203), (com.spire.presentation.packages.sprcya)((((com.spire.presentation.packages.sprwya)(this)).spr_u2031_)));
                                    return (com.spire.presentation.packages.spryya)(recoveredValue218);
                                 } else {
                                    int[] recoveredValue219 = ((com.spire.presentation.packages.sprama)(recoveredValue44)).spr_u2026_;
                                    int recoveredValue220 = (recoveredValue2 - recoveredValue169);
                                    int recoveredValue221 = recoveredValue219[recoveredValue220];
                                    recoveredValue161[recoveredValue169] = recoveredValue221;
                                    int[] recoveredValue222 = ((com.spire.presentation.packages.sprama)(recoveredValue66)).spr_u2026_;
                                    int recoveredValue223 = (recoveredValue2 - recoveredValue169);
                                    int recoveredValue224 = recoveredValue222[recoveredValue223];
                                    int recoveredValue225 = recoveredValue169 + (1);
                                    recoveredValue163[recoveredValue169] = recoveredValue224;
                                    int recoveredValue226 = (int)(recoveredValue225);
                                    int recoveredValue227 = (int)(recoveredValue225);
                                    recoveredValue169 = recoveredValue226;
                                    recoveredValue170 = recoveredValue227;
                                    continue looprecoveredValue171;
                                 }
                              }
                           }
                        }
                     }
                  } else {
                     com.spire.presentation.packages.sprgna recoveredValue228 = ((com.spire.presentation.packages.sprama)(recoveredValue66)).spr_u2326__u2020_((int)(recoveredValue23));
                     java.math.BigInteger recoveredValue229 = ((com.spire.presentation.packages.sprvqa)(recoveredValue228)).spr_u201D_;
                     java.math.BigInteger recoveredValue230 = java.math.BigInteger.ZERO;
                     boolean recoveredValue231 = ((java.math.BigInteger)(recoveredValue229)).equals((java.lang.Object)(recoveredValue230));
                     if ((recoveredValue231 ? 1 : 0) != 0) {
                        continue looprecoveredValue49;
                     } else {
                        com.spire.presentation.packages.sprama recoveredValue232 = ((com.spire.presentation.packages.sprama)(recoveredValue66)).spr_u215A__u2021_((int)(recoveredValue5));
                        if (recoveredValue232 == null) {
                           continue looprecoveredValue49;
                        } else {
                           com.spire.presentation.packages.sprvqa recoveredValue233 = ((com.spire.presentation.packages.sprama)(recoveredValue66)).spr_u215C__u2021_();
                           com.spire.presentation.packages.sprvqa recoveredValue234 = recoveredValue233;
                           java.math.BigInteger recoveredValue235 = ((com.spire.presentation.packages.sprvqa)(recoveredValue48)).spr_u201D_;
                           java.math.BigInteger recoveredValue236 = ((com.spire.presentation.packages.sprvqa)(recoveredValue234)).spr_u201D_;
                           com.spire.presentation.packages.sprfma recoveredValue237 = com.spire.presentation.packages.sprfma.spr_u250A__u2020_((java.math.BigInteger)(recoveredValue235), (java.math.BigInteger)(recoveredValue236));
                           com.spire.presentation.packages.sprfma recoveredValue238 = recoveredValue237;
                           java.math.BigInteger recoveredValue239 = ((com.spire.presentation.packages.sprfma)(recoveredValue237)).spr_u2031_;
                           java.math.BigInteger recoveredValue240 = java.math.BigInteger.ONE;
                           boolean recoveredValue241 = ((java.math.BigInteger)(recoveredValue239)).equals((java.lang.Object)(recoveredValue240));
                           if ((recoveredValue241 ? 1 : 0) == 0) {
                              continue looprecoveredValue49;
                           } else {
                              com.spire.presentation.packages.sprwna recoveredValue242 = ((com.spire.presentation.packages.sprvqa)(recoveredValue48)).spr_u2031_;
                              java.lang.Object recoveredValue243 = ((com.spire.presentation.packages.sprwna)(recoveredValue242)).clone();
                              com.spire.presentation.packages.sprwna recoveredValue244 = (com.spire.presentation.packages.sprwna)((java.lang.Object)(recoveredValue243));
                              com.spire.presentation.packages.sprwna recoveredValue245 = recoveredValue244;
                              java.math.BigInteger recoveredValue246 = ((com.spire.presentation.packages.sprfma)(recoveredValue238)).spr_u203C_;
                              long recoveredValue247 = (long)(recoveredValue5);
                              java.math.BigInteger recoveredValue248 = java.math.BigInteger.valueOf((long)(recoveredValue247));
                              java.math.BigInteger recoveredValue249 = ((java.math.BigInteger)(recoveredValue246)).multiply((java.math.BigInteger)(recoveredValue248));
                              ((com.spire.presentation.packages.sprwna)(recoveredValue245)).spr_u232D__u2020_((java.math.BigInteger)(recoveredValue249));
                              com.spire.presentation.packages.sprwna recoveredValue250 = ((com.spire.presentation.packages.sprvqa)(recoveredValue234)).spr_u2031_;
                              java.lang.Object recoveredValue251 = ((com.spire.presentation.packages.sprwna)(recoveredValue250)).clone();
                              com.spire.presentation.packages.sprwna recoveredValue252 = (com.spire.presentation.packages.sprwna)((java.lang.Object)(recoveredValue251));
                              com.spire.presentation.packages.sprwna recoveredValue253 = recoveredValue252;
                              java.math.BigInteger recoveredValue254 = ((com.spire.presentation.packages.sprfma)(recoveredValue238)).spr_u201D_;
                              int recoveredValue255 = -(recoveredValue5);
                              long recoveredValue256 = (long)(recoveredValue255);
                              java.math.BigInteger recoveredValue257 = java.math.BigInteger.valueOf((long)(recoveredValue256));
                              java.math.BigInteger recoveredValue258 = ((java.math.BigInteger)(recoveredValue254)).multiply((java.math.BigInteger)(recoveredValue257));
                              ((com.spire.presentation.packages.sprwna)(recoveredValue253)).spr_u232D__u2020_((java.math.BigInteger)(recoveredValue258));
                              com.spire.presentation.packages.sprcya recoveredValue259 = ((com.spire.presentation.packages.sprwya)(this)).spr_u2031_;
                              int recoveredValue260 = ((com.spire.presentation.packages.sprcya)(recoveredValue259)).spr_u203C_;
                              if (recoveredValue260 != 0) {
                                 int recoveredValue261 = 0;
                                 int recoveredValue262 = 1;
                                 int recoveredValue263 = (int)(recoveredValue261);
                                 int recoveredValue264 = (int)(recoveredValue262);
                                 int recoveredValue265 = (int)(1);
                                 looprecoveredValue266: while (true) {
                                    if (recoveredValue265 >= recoveredValue2) {
                                       com.spire.presentation.packages.sprwna recoveredValue267 = ((com.spire.presentation.packages.sprvqa)(recoveredValue48)).spr_u2031_;
                                       java.math.BigDecimal recoveredValue270 = new java.math.BigDecimal((java.math.BigInteger)((((com.spire.presentation.packages.sprvqa)(recoveredValue48)).spr_u201D_)));
                                       int recoveredValue271 = ((com.spire.presentation.packages.sprwna)(recoveredValue253)).spr_u2512__u2020_();
                                       int recoveredValue272 = (recoveredValue271 + 1);
                                       int recoveredValue273 = (recoveredValue272 + recoveredValue263);
                                       com.spire.presentation.packages.sprbta recoveredValue274 = ((com.spire.presentation.packages.sprwna)(recoveredValue267)).spr_u2582__u2021_((java.math.BigDecimal)(recoveredValue270), (int)(recoveredValue273));
                                       com.spire.presentation.packages.sprbta recoveredValue275 = recoveredValue274;
                                       com.spire.presentation.packages.sprwna recoveredValue276 = ((com.spire.presentation.packages.sprvqa)(recoveredValue234)).spr_u2031_;
                                       java.math.BigDecimal recoveredValue279 = new java.math.BigDecimal((java.math.BigInteger)((((com.spire.presentation.packages.sprvqa)(recoveredValue234)).spr_u201D_)));
                                       int recoveredValue280 = ((com.spire.presentation.packages.sprwna)(recoveredValue245)).spr_u2512__u2020_();
                                       int recoveredValue281 = (recoveredValue280 + 1);
                                       int recoveredValue282 = (recoveredValue281 + recoveredValue263);
                                       com.spire.presentation.packages.sprbta recoveredValue283 = ((com.spire.presentation.packages.sprwna)(recoveredValue276)).spr_u2582__u2021_((java.math.BigDecimal)(recoveredValue279), (int)(recoveredValue282));
                                       com.spire.presentation.packages.sprbta recoveredValue284 = recoveredValue283;
                                       com.spire.presentation.packages.sprbta recoveredValue285 = ((com.spire.presentation.packages.sprbta)(recoveredValue275)).spr_u222F_((com.spire.presentation.packages.sprwna)(recoveredValue253));
                                       com.spire.presentation.packages.sprbta recoveredValue286 = recoveredValue285;
                                       com.spire.presentation.packages.sprbta recoveredValue287 = ((com.spire.presentation.packages.sprbta)(recoveredValue284)).spr_u222F_((com.spire.presentation.packages.sprwna)(recoveredValue245));
                                       ((com.spire.presentation.packages.sprbta)(recoveredValue285)).spr_u253A__u2021_((com.spire.presentation.packages.sprbta)(recoveredValue287));
                                       ((com.spire.presentation.packages.sprbta)(recoveredValue285)).spr_u2505__u2020_();
                                       com.spire.presentation.packages.sprwna recoveredValue288 = ((com.spire.presentation.packages.sprbta)(recoveredValue285)).spr_u2153__u2021_();
                                       com.spire.presentation.packages.sprwna recoveredValue289 = recoveredValue288;
                                       java.lang.Object recoveredValue290 = ((com.spire.presentation.packages.sprwna)(recoveredValue253)).clone();
                                       com.spire.presentation.packages.sprwna recoveredValue291 = (com.spire.presentation.packages.sprwna)((java.lang.Object)(recoveredValue290));
                                       com.spire.presentation.packages.sprwna recoveredValue292 = recoveredValue291;
                                       com.spire.presentation.packages.sprwna recoveredValue293 = ((com.spire.presentation.packages.sprk)(recoveredValue42)).spr_u222F_((com.spire.presentation.packages.sprwna)(recoveredValue289));
                                       ((com.spire.presentation.packages.sprwna)(recoveredValue292)).spr_u2518__u2020_((com.spire.presentation.packages.sprwna)(recoveredValue293));
                                       java.lang.Object recoveredValue294 = ((com.spire.presentation.packages.sprwna)(recoveredValue245)).clone();
                                       com.spire.presentation.packages.sprwna recoveredValue295 = (com.spire.presentation.packages.sprwna)((java.lang.Object)(recoveredValue294));
                                       com.spire.presentation.packages.sprwna recoveredValue296 = recoveredValue295;
                                       com.spire.presentation.packages.sprwna recoveredValue297 = ((com.spire.presentation.packages.sprk)(recoveredValue64)).spr_u222F_((com.spire.presentation.packages.sprwna)(recoveredValue289));
                                       ((com.spire.presentation.packages.sprwna)(recoveredValue295)).spr_u2518__u2020_((com.spire.presentation.packages.sprwna)(recoveredValue297));
                                       com.spire.presentation.packages.sprama recoveredValue299 = new com.spire.presentation.packages.sprama((com.spire.presentation.packages.sprwna)(recoveredValue292));
                                       com.spire.presentation.packages.sprama recoveredValue300 = recoveredValue299;
                                       com.spire.presentation.packages.sprama recoveredValue302 = new com.spire.presentation.packages.sprama((com.spire.presentation.packages.sprwna)(recoveredValue296));
                                       com.spire.presentation.packages.sprama recoveredValue303 = recoveredValue302;
                                       this.spr_u2022__u2042_((com.spire.presentation.packages.sprama)(recoveredValue44), (com.spire.presentation.packages.sprama)(recoveredValue66), (com.spire.presentation.packages.sprama)(recoveredValue300), (com.spire.presentation.packages.sprama)(recoveredValue303), (int)(recoveredValue2));
                                       java.lang.Object recoveredValue313;
                                       com.spire.presentation.packages.sprama recoveredValue314;
                                       com.spire.presentation.packages.sprama recoveredValue315;
                                       joinrecoveredValue304: {
                                 if (recoveredValue20 != 0) {
                                          java.lang.Object recoveredValue305 = recoveredValue64;
                                          com.spire.presentation.packages.sprama recoveredValue306 = ((com.spire.presentation.packages.sprama)(recoveredValue300)).spr_u222C_((com.spire.presentation.packages.sprama)(recoveredValue46), (int)(recoveredValue5));
                                          com.spire.presentation.packages.sprama recoveredValue307 = recoveredValue306;
                                          recoveredValue313 = (java.lang.Object)(recoveredValue305);
                                 recoveredValue314 = (com.spire.presentation.packages.sprama)(recoveredValue307);
                                 recoveredValue315 = (com.spire.presentation.packages.sprama)(recoveredValue306);
                                          break joinrecoveredValue304;
                                       } else {
                                          com.spire.presentation.packages.sprama recoveredValue309 = recoveredValue300;
                                          com.spire.presentation.packages.sprama recoveredValue310 = ((com.spire.presentation.packages.sprk)(recoveredValue64)).spr_u222C_((com.spire.presentation.packages.sprama)(recoveredValue46), (int)(recoveredValue5));
                                          com.spire.presentation.packages.sprama recoveredValue311 = recoveredValue310;
                                          recoveredValue313 = (java.lang.Object)(recoveredValue309);
                                 recoveredValue314 = (com.spire.presentation.packages.sprama)(recoveredValue311);
                                 recoveredValue315 = (com.spire.presentation.packages.sprama)(recoveredValue310);
                                          break joinrecoveredValue304;
                                       }
                                       }
                                       ((com.spire.presentation.packages.sprama)(recoveredValue315)).spr_u2557__u2020_((int)(recoveredValue5));
                                       com.spire.presentation.packages.spryya recoveredValue318 = new com.spire.presentation.packages.spryya((com.spire.presentation.packages.sprwya)(this), (com.spire.presentation.packages.sprk)(recoveredValue42), (com.spire.presentation.packages.sprk)(recoveredValue313), (com.spire.presentation.packages.sprama)(recoveredValue314), (com.spire.presentation.packages.sprama)(recoveredValue300), (com.spire.presentation.packages.sprama)(recoveredValue303), (com.spire.presentation.packages.sprcya)((((com.spire.presentation.packages.sprwya)(this)).spr_u2031_)));
                                       return (com.spire.presentation.packages.spryya)(recoveredValue318);
                                    } else {
                                       int recoveredValue319 = (recoveredValue264 * 10);
                                       int recoveredValue320 = recoveredValue263 + (1);
                                       int recoveredValue321 = recoveredValue319;
                                       int recoveredValue322 = (int)(recoveredValue320);
                                       int recoveredValue323 = (int)(recoveredValue321);
                                       int recoveredValue324 = (int)(recoveredValue319);
                                       recoveredValue263 = recoveredValue322;
                                       recoveredValue264 = recoveredValue323;
                                       recoveredValue265 = recoveredValue324;
                                       continue looprecoveredValue266;
                                    }
                                 }
                              } else {
                                 int[] recoveredValue325 = new int[recoveredValue2];
                                 int[] recoveredValue326 = recoveredValue325;
                                 int[] recoveredValue327 = new int[recoveredValue2];
                                 int[] recoveredValue328 = recoveredValue327;
                                 int[] recoveredValue329 = ((com.spire.presentation.packages.sprama)(recoveredValue44)).spr_u2026_;
                                 int recoveredValue330 = recoveredValue329[0];
                                 recoveredValue326[0] = recoveredValue330;
                                 int[] recoveredValue331 = ((com.spire.presentation.packages.sprama)(recoveredValue66)).spr_u2026_;
                                 int recoveredValue332 = recoveredValue331[0];
                                 recoveredValue328[0] = recoveredValue332;
                                 int recoveredValue333 = 1;
                                 int recoveredValue334 = (int)(recoveredValue333);
                                 int recoveredValue335 = (int)(1);
                                 looprecoveredValue336: while (true) {
                                    if (recoveredValue335 >= recoveredValue2) {
                                       com.spire.presentation.packages.sprama recoveredValue338 = new com.spire.presentation.packages.sprama((int[])(recoveredValue326));
                                       com.spire.presentation.packages.sprama recoveredValue339 = recoveredValue338;
                                       com.spire.presentation.packages.sprama recoveredValue341 = new com.spire.presentation.packages.sprama((int[])(recoveredValue328));
                                       com.spire.presentation.packages.sprama recoveredValue342 = recoveredValue341;
                                       com.spire.presentation.packages.sprama recoveredValue343 = ((com.spire.presentation.packages.sprk)(recoveredValue42)).spr_u21A0_((com.spire.presentation.packages.sprama)(recoveredValue339));
                                       com.spire.presentation.packages.sprama recoveredValue344 = recoveredValue343;
                                       com.spire.presentation.packages.sprama recoveredValue345 = ((com.spire.presentation.packages.sprk)(recoveredValue64)).spr_u21A0_((com.spire.presentation.packages.sprama)(recoveredValue342));
                                       ((com.spire.presentation.packages.sprama)(recoveredValue343)).spr_u2528__u2020_((com.spire.presentation.packages.sprama)(recoveredValue345));
                                       com.spire.presentation.packages.sprvqa recoveredValue346 = ((com.spire.presentation.packages.sprama)(recoveredValue343)).spr_u215C__u2021_();
                                       com.spire.presentation.packages.sprvqa recoveredValue347 = recoveredValue346;
                                       com.spire.presentation.packages.sprwna recoveredValue348 = ((com.spire.presentation.packages.sprama)(recoveredValue339)).spr_u222F_((com.spire.presentation.packages.sprwna)(recoveredValue253));
                                       com.spire.presentation.packages.sprwna recoveredValue349 = recoveredValue348;
                                       com.spire.presentation.packages.sprwna recoveredValue350 = ((com.spire.presentation.packages.sprama)(recoveredValue342)).spr_u222F_((com.spire.presentation.packages.sprwna)(recoveredValue245));
                                       ((com.spire.presentation.packages.sprwna)(recoveredValue349)).spr_u2546__u2021_((com.spire.presentation.packages.sprwna)(recoveredValue350));
                                       com.spire.presentation.packages.sprwna recoveredValue351 = ((com.spire.presentation.packages.sprvqa)(recoveredValue347)).spr_u2031_;
                                       com.spire.presentation.packages.sprwna recoveredValue352 = ((com.spire.presentation.packages.sprwna)(recoveredValue349)).spr_u222F_((com.spire.presentation.packages.sprwna)(recoveredValue351));
                                       com.spire.presentation.packages.sprwna recoveredValue353 = recoveredValue352;
                                       java.math.BigInteger recoveredValue354 = ((com.spire.presentation.packages.sprvqa)(recoveredValue347)).spr_u201D_;
                                       ((com.spire.presentation.packages.sprwna)(recoveredValue353)).spr_u25CF__u2021_((java.math.BigInteger)(recoveredValue354));
                                       java.lang.Object recoveredValue355 = ((com.spire.presentation.packages.sprwna)(recoveredValue253)).clone();
                                       com.spire.presentation.packages.sprwna recoveredValue356 = (com.spire.presentation.packages.sprwna)((java.lang.Object)(recoveredValue355));
                                       com.spire.presentation.packages.sprwna recoveredValue357 = recoveredValue356;
                                       com.spire.presentation.packages.sprwna recoveredValue358 = ((com.spire.presentation.packages.sprk)(recoveredValue42)).spr_u222F_((com.spire.presentation.packages.sprwna)(recoveredValue353));
                                       ((com.spire.presentation.packages.sprwna)(recoveredValue357)).spr_u2518__u2020_((com.spire.presentation.packages.sprwna)(recoveredValue358));
                                       java.lang.Object recoveredValue359 = ((com.spire.presentation.packages.sprwna)(recoveredValue245)).clone();
                                       com.spire.presentation.packages.sprwna recoveredValue360 = (com.spire.presentation.packages.sprwna)((java.lang.Object)(recoveredValue359));
                                       com.spire.presentation.packages.sprwna recoveredValue361 = recoveredValue360;
                                       com.spire.presentation.packages.sprwna recoveredValue362 = ((com.spire.presentation.packages.sprk)(recoveredValue64)).spr_u222F_((com.spire.presentation.packages.sprwna)(recoveredValue353));
                                       ((com.spire.presentation.packages.sprwna)(recoveredValue360)).spr_u2518__u2020_((com.spire.presentation.packages.sprwna)(recoveredValue362));
                                       com.spire.presentation.packages.sprama recoveredValue364 = new com.spire.presentation.packages.sprama((com.spire.presentation.packages.sprwna)(recoveredValue357));
                                       com.spire.presentation.packages.sprama recoveredValue365 = recoveredValue364;
                                       com.spire.presentation.packages.sprama recoveredValue367 = new com.spire.presentation.packages.sprama((com.spire.presentation.packages.sprwna)(recoveredValue361));
                                       com.spire.presentation.packages.sprama recoveredValue368 = recoveredValue367;
                                       this.spr_u2022__u2042_((com.spire.presentation.packages.sprama)(recoveredValue44), (com.spire.presentation.packages.sprama)(recoveredValue66), (com.spire.presentation.packages.sprama)(recoveredValue365), (com.spire.presentation.packages.sprama)(recoveredValue368), (int)(recoveredValue2));
                                       java.lang.Object recoveredValue378;
                                       com.spire.presentation.packages.sprama recoveredValue379;
                                       com.spire.presentation.packages.sprama recoveredValue380;
                                       joinrecoveredValue369: {
                                 if (recoveredValue20 != 0) {
                                          java.lang.Object recoveredValue370 = recoveredValue64;
                                          com.spire.presentation.packages.sprama recoveredValue371 = ((com.spire.presentation.packages.sprama)(recoveredValue365)).spr_u222C_((com.spire.presentation.packages.sprama)(recoveredValue46), (int)(recoveredValue5));
                                          com.spire.presentation.packages.sprama recoveredValue372 = recoveredValue371;
                                          recoveredValue378 = (java.lang.Object)(recoveredValue370);
                                 recoveredValue379 = (com.spire.presentation.packages.sprama)(recoveredValue372);
                                 recoveredValue380 = (com.spire.presentation.packages.sprama)(recoveredValue371);
                                          break joinrecoveredValue369;
                                       } else {
                                          com.spire.presentation.packages.sprama recoveredValue374 = recoveredValue365;
                                          com.spire.presentation.packages.sprama recoveredValue375 = ((com.spire.presentation.packages.sprk)(recoveredValue64)).spr_u222C_((com.spire.presentation.packages.sprama)(recoveredValue46), (int)(recoveredValue5));
                                          com.spire.presentation.packages.sprama recoveredValue376 = recoveredValue375;
                                          recoveredValue378 = (java.lang.Object)(recoveredValue374);
                                 recoveredValue379 = (com.spire.presentation.packages.sprama)(recoveredValue376);
                                 recoveredValue380 = (com.spire.presentation.packages.sprama)(recoveredValue375);
                                          break joinrecoveredValue369;
                                       }
                                       }
                                       ((com.spire.presentation.packages.sprama)(recoveredValue380)).spr_u2557__u2020_((int)(recoveredValue5));
                                       com.spire.presentation.packages.spryya recoveredValue383 = new com.spire.presentation.packages.spryya((com.spire.presentation.packages.sprwya)(this), (com.spire.presentation.packages.sprk)(recoveredValue42), (com.spire.presentation.packages.sprk)(recoveredValue378), (com.spire.presentation.packages.sprama)(recoveredValue379), (com.spire.presentation.packages.sprama)(recoveredValue365), (com.spire.presentation.packages.sprama)(recoveredValue368), (com.spire.presentation.packages.sprcya)((((com.spire.presentation.packages.sprwya)(this)).spr_u2031_)));
                                       return (com.spire.presentation.packages.spryya)(recoveredValue383);
                                    } else {
                                       int[] recoveredValue384 = ((com.spire.presentation.packages.sprama)(recoveredValue44)).spr_u2026_;
                                       int recoveredValue385 = (recoveredValue2 - recoveredValue334);
                                       int recoveredValue386 = recoveredValue384[recoveredValue385];
                                       recoveredValue326[recoveredValue334] = recoveredValue386;
                                       int[] recoveredValue387 = ((com.spire.presentation.packages.sprama)(recoveredValue66)).spr_u2026_;
                                       int recoveredValue388 = (recoveredValue2 - recoveredValue334);
                                       int recoveredValue389 = recoveredValue387[recoveredValue388];
                                       int recoveredValue390 = recoveredValue334 + (1);
                                       recoveredValue328[recoveredValue334] = recoveredValue389;
                                       int recoveredValue391 = (int)(recoveredValue390);
                                       int recoveredValue392 = (int)(recoveredValue390);
                                       recoveredValue334 = recoveredValue391;
                                       recoveredValue335 = recoveredValue392;
                                       continue looprecoveredValue336;
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         } else {
            com.spire.presentation.packages.sprgna recoveredValue393 = ((com.spire.presentation.packages.sprama)(recoveredValue44)).spr_u2326__u2020_((int)(recoveredValue23));
            java.math.BigInteger recoveredValue394 = ((com.spire.presentation.packages.sprvqa)(recoveredValue393)).spr_u201D_;
            java.math.BigInteger recoveredValue395 = java.math.BigInteger.ZERO;
            boolean recoveredValue396 = ((java.math.BigInteger)(recoveredValue394)).equals((java.lang.Object)(recoveredValue395));
            if ((recoveredValue396 ? 1 : 0) != 0) {
               continue looprecoveredValue27;
            } else {
               com.spire.presentation.packages.sprama recoveredValue397 = ((com.spire.presentation.packages.sprama)(recoveredValue44)).spr_u215A__u2021_((int)(recoveredValue5));
               com.spire.presentation.packages.sprama recoveredValue398 = recoveredValue397;
               if (recoveredValue397 == null) {
                  continue looprecoveredValue27;
               } else {
                  com.spire.presentation.packages.sprvqa recoveredValue399 = ((com.spire.presentation.packages.sprama)(recoveredValue44)).spr_u215C__u2021_();
                  com.spire.presentation.packages.sprvqa recoveredValue400 = recoveredValue399;
                  looprecoveredValue401: while (true) {
                     com.spire.presentation.packages.sprcya recoveredValue402 = ((com.spire.presentation.packages.sprwya)(this)).spr_u2031_;
                     int recoveredValue403 = ((com.spire.presentation.packages.sprcya)(recoveredValue402)).spr_u00A7_;
                     java.lang.Object recoveredValue415;
                     joinrecoveredValue404: {
               if (recoveredValue403 != 0) {
                        int recoveredValue405 = (recoveredValue17 + 1);
                        java.security.SecureRandom recoveredValue407 = new java.security.SecureRandom();
                        com.spire.presentation.packages.sprpqa recoveredValue408 = com.spire.presentation.packages.sprpqa.spr_u2543__u2020_((int)(recoveredValue2), (int)(recoveredValue11), (int)(recoveredValue14), (int)(recoveredValue405), (int)(recoveredValue17), (java.security.SecureRandom)(recoveredValue407));
                        recoveredValue415 = (java.lang.Object)(recoveredValue408);
                        break joinrecoveredValue404;
                     } else {
                        int recoveredValue410 = (recoveredValue8 + 1);
                        java.security.SecureRandom recoveredValue412 = new java.security.SecureRandom();
                        com.spire.presentation.packages.sprwua recoveredValue413 = com.spire.presentation.packages.sprwua.spr_u2440__u2020_((int)(recoveredValue2), (int)(recoveredValue410), (int)(recoveredValue8), (java.security.SecureRandom)(recoveredValue412));
                        recoveredValue415 = (java.lang.Object)(recoveredValue413);
                        break joinrecoveredValue404;
                     }
                     }
                     java.lang.Object recoveredValue416 = recoveredValue415;
                     com.spire.presentation.packages.sprama recoveredValue417 = ((com.spire.presentation.packages.sprk)(recoveredValue416)).spr_u2247_();
                     com.spire.presentation.packages.sprama recoveredValue418 = recoveredValue417;
                     if ((recoveredValue26 ? 1 : 0) == 0) {
                        com.spire.presentation.packages.sprama recoveredValue419 = ((com.spire.presentation.packages.sprama)(recoveredValue418)).spr_u215A__u2021_((int)(recoveredValue5));
                        if (recoveredValue419 == null) {
                           continue looprecoveredValue401;
                        } else {
                           com.spire.presentation.packages.sprvqa recoveredValue420 = ((com.spire.presentation.packages.sprama)(recoveredValue418)).spr_u215C__u2021_();
                           com.spire.presentation.packages.sprvqa recoveredValue421 = recoveredValue420;
                           java.math.BigInteger recoveredValue422 = ((com.spire.presentation.packages.sprvqa)(recoveredValue400)).spr_u201D_;
                           java.math.BigInteger recoveredValue423 = ((com.spire.presentation.packages.sprvqa)(recoveredValue421)).spr_u201D_;
                           com.spire.presentation.packages.sprfma recoveredValue424 = com.spire.presentation.packages.sprfma.spr_u250A__u2020_((java.math.BigInteger)(recoveredValue422), (java.math.BigInteger)(recoveredValue423));
                           com.spire.presentation.packages.sprfma recoveredValue425 = recoveredValue424;
                           java.math.BigInteger recoveredValue426 = ((com.spire.presentation.packages.sprfma)(recoveredValue424)).spr_u2031_;
                           java.math.BigInteger recoveredValue427 = java.math.BigInteger.ONE;
                           boolean recoveredValue428 = ((java.math.BigInteger)(recoveredValue426)).equals((java.lang.Object)(recoveredValue427));
                           if ((recoveredValue428 ? 1 : 0) == 0) {
                              continue looprecoveredValue401;
                           } else {
                              com.spire.presentation.packages.sprwna recoveredValue429 = ((com.spire.presentation.packages.sprvqa)(recoveredValue400)).spr_u2031_;
                              java.lang.Object recoveredValue430 = ((com.spire.presentation.packages.sprwna)(recoveredValue429)).clone();
                              com.spire.presentation.packages.sprwna recoveredValue431 = (com.spire.presentation.packages.sprwna)((java.lang.Object)(recoveredValue430));
                              com.spire.presentation.packages.sprwna recoveredValue432 = recoveredValue431;
                              java.math.BigInteger recoveredValue433 = ((com.spire.presentation.packages.sprfma)(recoveredValue425)).spr_u203C_;
                              long recoveredValue434 = (long)(recoveredValue5);
                              java.math.BigInteger recoveredValue435 = java.math.BigInteger.valueOf((long)(recoveredValue434));
                              java.math.BigInteger recoveredValue436 = ((java.math.BigInteger)(recoveredValue433)).multiply((java.math.BigInteger)(recoveredValue435));
                              ((com.spire.presentation.packages.sprwna)(recoveredValue432)).spr_u232D__u2020_((java.math.BigInteger)(recoveredValue436));
                              com.spire.presentation.packages.sprwna recoveredValue437 = ((com.spire.presentation.packages.sprvqa)(recoveredValue421)).spr_u2031_;
                              java.lang.Object recoveredValue438 = ((com.spire.presentation.packages.sprwna)(recoveredValue437)).clone();
                              com.spire.presentation.packages.sprwna recoveredValue439 = (com.spire.presentation.packages.sprwna)((java.lang.Object)(recoveredValue438));
                              com.spire.presentation.packages.sprwna recoveredValue440 = recoveredValue439;
                              java.math.BigInteger recoveredValue441 = ((com.spire.presentation.packages.sprfma)(recoveredValue425)).spr_u201D_;
                              int recoveredValue442 = -(recoveredValue5);
                              long recoveredValue443 = (long)(recoveredValue442);
                              java.math.BigInteger recoveredValue444 = java.math.BigInteger.valueOf((long)(recoveredValue443));
                              java.math.BigInteger recoveredValue445 = ((java.math.BigInteger)(recoveredValue441)).multiply((java.math.BigInteger)(recoveredValue444));
                              ((com.spire.presentation.packages.sprwna)(recoveredValue440)).spr_u232D__u2020_((java.math.BigInteger)(recoveredValue445));
                              com.spire.presentation.packages.sprcya recoveredValue446 = ((com.spire.presentation.packages.sprwya)(this)).spr_u2031_;
                              int recoveredValue447 = ((com.spire.presentation.packages.sprcya)(recoveredValue446)).spr_u203C_;
                              if (recoveredValue447 != 0) {
                                 int recoveredValue448 = 0;
                                 int recoveredValue449 = 1;
                                 int recoveredValue450 = (int)(recoveredValue448);
                                 int recoveredValue451 = (int)(recoveredValue449);
                                 int recoveredValue452 = (int)(1);
                                 looprecoveredValue453: while (true) {
                                    if (recoveredValue452 >= recoveredValue2) {
                                       com.spire.presentation.packages.sprwna recoveredValue454 = ((com.spire.presentation.packages.sprvqa)(recoveredValue400)).spr_u2031_;
                                       java.math.BigDecimal recoveredValue457 = new java.math.BigDecimal((java.math.BigInteger)((((com.spire.presentation.packages.sprvqa)(recoveredValue400)).spr_u201D_)));
                                       int recoveredValue458 = ((com.spire.presentation.packages.sprwna)(recoveredValue440)).spr_u2512__u2020_();
                                       int recoveredValue459 = (recoveredValue458 + 1);
                                       int recoveredValue460 = (recoveredValue459 + recoveredValue450);
                                       com.spire.presentation.packages.sprbta recoveredValue461 = ((com.spire.presentation.packages.sprwna)(recoveredValue454)).spr_u2582__u2021_((java.math.BigDecimal)(recoveredValue457), (int)(recoveredValue460));
                                       com.spire.presentation.packages.sprbta recoveredValue462 = recoveredValue461;
                                       com.spire.presentation.packages.sprwna recoveredValue463 = ((com.spire.presentation.packages.sprvqa)(recoveredValue421)).spr_u2031_;
                                       java.math.BigDecimal recoveredValue466 = new java.math.BigDecimal((java.math.BigInteger)((((com.spire.presentation.packages.sprvqa)(recoveredValue421)).spr_u201D_)));
                                       int recoveredValue467 = ((com.spire.presentation.packages.sprwna)(recoveredValue432)).spr_u2512__u2020_();
                                       int recoveredValue468 = (recoveredValue467 + 1);
                                       int recoveredValue469 = (recoveredValue468 + recoveredValue450);
                                       com.spire.presentation.packages.sprbta recoveredValue470 = ((com.spire.presentation.packages.sprwna)(recoveredValue463)).spr_u2582__u2021_((java.math.BigDecimal)(recoveredValue466), (int)(recoveredValue469));
                                       com.spire.presentation.packages.sprbta recoveredValue471 = recoveredValue470;
                                       com.spire.presentation.packages.sprbta recoveredValue472 = ((com.spire.presentation.packages.sprbta)(recoveredValue462)).spr_u222F_((com.spire.presentation.packages.sprwna)(recoveredValue440));
                                       com.spire.presentation.packages.sprbta recoveredValue473 = recoveredValue472;
                                       com.spire.presentation.packages.sprbta recoveredValue474 = ((com.spire.presentation.packages.sprbta)(recoveredValue471)).spr_u222F_((com.spire.presentation.packages.sprwna)(recoveredValue432));
                                       ((com.spire.presentation.packages.sprbta)(recoveredValue472)).spr_u253A__u2021_((com.spire.presentation.packages.sprbta)(recoveredValue474));
                                       ((com.spire.presentation.packages.sprbta)(recoveredValue472)).spr_u2505__u2020_();
                                       com.spire.presentation.packages.sprwna recoveredValue475 = ((com.spire.presentation.packages.sprbta)(recoveredValue472)).spr_u2153__u2021_();
                                       com.spire.presentation.packages.sprwna recoveredValue476 = recoveredValue475;
                                       java.lang.Object recoveredValue477 = ((com.spire.presentation.packages.sprwna)(recoveredValue440)).clone();
                                       com.spire.presentation.packages.sprwna recoveredValue478 = (com.spire.presentation.packages.sprwna)((java.lang.Object)(recoveredValue477));
                                       com.spire.presentation.packages.sprwna recoveredValue479 = recoveredValue478;
                                       com.spire.presentation.packages.sprwna recoveredValue480 = ((com.spire.presentation.packages.sprk)(recoveredValue42)).spr_u222F_((com.spire.presentation.packages.sprwna)(recoveredValue476));
                                       ((com.spire.presentation.packages.sprwna)(recoveredValue479)).spr_u2518__u2020_((com.spire.presentation.packages.sprwna)(recoveredValue480));
                                       java.lang.Object recoveredValue481 = ((com.spire.presentation.packages.sprwna)(recoveredValue432)).clone();
                                       com.spire.presentation.packages.sprwna recoveredValue482 = (com.spire.presentation.packages.sprwna)((java.lang.Object)(recoveredValue481));
                                       com.spire.presentation.packages.sprwna recoveredValue483 = recoveredValue482;
                                       com.spire.presentation.packages.sprwna recoveredValue484 = ((com.spire.presentation.packages.sprk)(recoveredValue416)).spr_u222F_((com.spire.presentation.packages.sprwna)(recoveredValue476));
                                       ((com.spire.presentation.packages.sprwna)(recoveredValue482)).spr_u2518__u2020_((com.spire.presentation.packages.sprwna)(recoveredValue484));
                                       com.spire.presentation.packages.sprama recoveredValue486 = new com.spire.presentation.packages.sprama((com.spire.presentation.packages.sprwna)(recoveredValue479));
                                       com.spire.presentation.packages.sprama recoveredValue487 = recoveredValue486;
                                       com.spire.presentation.packages.sprama recoveredValue489 = new com.spire.presentation.packages.sprama((com.spire.presentation.packages.sprwna)(recoveredValue483));
                                       com.spire.presentation.packages.sprama recoveredValue490 = recoveredValue489;
                                       this.spr_u2022__u2042_((com.spire.presentation.packages.sprama)(recoveredValue44), (com.spire.presentation.packages.sprama)(recoveredValue418), (com.spire.presentation.packages.sprama)(recoveredValue487), (com.spire.presentation.packages.sprama)(recoveredValue490), (int)(recoveredValue2));
                                       java.lang.Object recoveredValue500;
                                       com.spire.presentation.packages.sprama recoveredValue501;
                                       com.spire.presentation.packages.sprama recoveredValue502;
                                       joinrecoveredValue491: {
                                 if (recoveredValue20 != 0) {
                                          java.lang.Object recoveredValue492 = recoveredValue416;
                                          com.spire.presentation.packages.sprama recoveredValue493 = ((com.spire.presentation.packages.sprama)(recoveredValue487)).spr_u222C_((com.spire.presentation.packages.sprama)(recoveredValue398), (int)(recoveredValue5));
                                          com.spire.presentation.packages.sprama recoveredValue494 = recoveredValue493;
                                          recoveredValue500 = (java.lang.Object)(recoveredValue492);
                                 recoveredValue501 = (com.spire.presentation.packages.sprama)(recoveredValue494);
                                 recoveredValue502 = (com.spire.presentation.packages.sprama)(recoveredValue493);
                                          break joinrecoveredValue491;
                                       } else {
                                          com.spire.presentation.packages.sprama recoveredValue496 = recoveredValue487;
                                          com.spire.presentation.packages.sprama recoveredValue497 = ((com.spire.presentation.packages.sprk)(recoveredValue416)).spr_u222C_((com.spire.presentation.packages.sprama)(recoveredValue398), (int)(recoveredValue5));
                                          com.spire.presentation.packages.sprama recoveredValue498 = recoveredValue497;
                                          recoveredValue500 = (java.lang.Object)(recoveredValue496);
                                 recoveredValue501 = (com.spire.presentation.packages.sprama)(recoveredValue498);
                                 recoveredValue502 = (com.spire.presentation.packages.sprama)(recoveredValue497);
                                          break joinrecoveredValue491;
                                       }
                                       }
                                       ((com.spire.presentation.packages.sprama)(recoveredValue502)).spr_u2557__u2020_((int)(recoveredValue5));
                                       com.spire.presentation.packages.spryya recoveredValue505 = new com.spire.presentation.packages.spryya((com.spire.presentation.packages.sprwya)(this), (com.spire.presentation.packages.sprk)(recoveredValue42), (com.spire.presentation.packages.sprk)(recoveredValue500), (com.spire.presentation.packages.sprama)(recoveredValue501), (com.spire.presentation.packages.sprama)(recoveredValue487), (com.spire.presentation.packages.sprama)(recoveredValue490), (com.spire.presentation.packages.sprcya)((((com.spire.presentation.packages.sprwya)(this)).spr_u2031_)));
                                       return (com.spire.presentation.packages.spryya)(recoveredValue505);
                                    } else {
                                       int recoveredValue506 = (recoveredValue451 * 10);
                                       int recoveredValue507 = recoveredValue450 + (1);
                                       int recoveredValue508 = recoveredValue506;
                                       int recoveredValue509 = (int)(recoveredValue507);
                                       int recoveredValue510 = (int)(recoveredValue508);
                                       int recoveredValue511 = (int)(recoveredValue506);
                                       recoveredValue450 = recoveredValue509;
                                       recoveredValue451 = recoveredValue510;
                                       recoveredValue452 = recoveredValue511;
                                       continue looprecoveredValue453;
                                    }
                                 }
                              } else {
                                 int[] recoveredValue512 = new int[recoveredValue2];
                                 int[] recoveredValue513 = recoveredValue512;
                                 int[] recoveredValue514 = new int[recoveredValue2];
                                 int[] recoveredValue515 = recoveredValue514;
                                 int[] recoveredValue516 = ((com.spire.presentation.packages.sprama)(recoveredValue44)).spr_u2026_;
                                 int recoveredValue517 = recoveredValue516[0];
                                 recoveredValue513[0] = recoveredValue517;
                                 int[] recoveredValue518 = ((com.spire.presentation.packages.sprama)(recoveredValue418)).spr_u2026_;
                                 int recoveredValue519 = recoveredValue518[0];
                                 recoveredValue515[0] = recoveredValue519;
                                 int recoveredValue520 = 1;
                                 int recoveredValue521 = (int)(recoveredValue520);
                                 int recoveredValue522 = (int)(1);
                                 looprecoveredValue523: while (true) {
                                    if (recoveredValue522 >= recoveredValue2) {
                                       com.spire.presentation.packages.sprama recoveredValue525 = new com.spire.presentation.packages.sprama((int[])(recoveredValue513));
                                       com.spire.presentation.packages.sprama recoveredValue526 = recoveredValue525;
                                       com.spire.presentation.packages.sprama recoveredValue528 = new com.spire.presentation.packages.sprama((int[])(recoveredValue515));
                                       com.spire.presentation.packages.sprama recoveredValue529 = recoveredValue528;
                                       com.spire.presentation.packages.sprama recoveredValue530 = ((com.spire.presentation.packages.sprk)(recoveredValue42)).spr_u21A0_((com.spire.presentation.packages.sprama)(recoveredValue526));
                                       com.spire.presentation.packages.sprama recoveredValue531 = recoveredValue530;
                                       com.spire.presentation.packages.sprama recoveredValue532 = ((com.spire.presentation.packages.sprk)(recoveredValue416)).spr_u21A0_((com.spire.presentation.packages.sprama)(recoveredValue529));
                                       ((com.spire.presentation.packages.sprama)(recoveredValue530)).spr_u2528__u2020_((com.spire.presentation.packages.sprama)(recoveredValue532));
                                       com.spire.presentation.packages.sprvqa recoveredValue533 = ((com.spire.presentation.packages.sprama)(recoveredValue530)).spr_u215C__u2021_();
                                       com.spire.presentation.packages.sprvqa recoveredValue534 = recoveredValue533;
                                       com.spire.presentation.packages.sprwna recoveredValue535 = ((com.spire.presentation.packages.sprama)(recoveredValue526)).spr_u222F_((com.spire.presentation.packages.sprwna)(recoveredValue440));
                                       com.spire.presentation.packages.sprwna recoveredValue536 = recoveredValue535;
                                       com.spire.presentation.packages.sprwna recoveredValue537 = ((com.spire.presentation.packages.sprama)(recoveredValue529)).spr_u222F_((com.spire.presentation.packages.sprwna)(recoveredValue432));
                                       ((com.spire.presentation.packages.sprwna)(recoveredValue536)).spr_u2546__u2021_((com.spire.presentation.packages.sprwna)(recoveredValue537));
                                       com.spire.presentation.packages.sprwna recoveredValue538 = ((com.spire.presentation.packages.sprvqa)(recoveredValue534)).spr_u2031_;
                                       com.spire.presentation.packages.sprwna recoveredValue539 = ((com.spire.presentation.packages.sprwna)(recoveredValue536)).spr_u222F_((com.spire.presentation.packages.sprwna)(recoveredValue538));
                                       com.spire.presentation.packages.sprwna recoveredValue540 = recoveredValue539;
                                       java.math.BigInteger recoveredValue541 = ((com.spire.presentation.packages.sprvqa)(recoveredValue534)).spr_u201D_;
                                       ((com.spire.presentation.packages.sprwna)(recoveredValue540)).spr_u25CF__u2021_((java.math.BigInteger)(recoveredValue541));
                                       java.lang.Object recoveredValue542 = ((com.spire.presentation.packages.sprwna)(recoveredValue440)).clone();
                                       com.spire.presentation.packages.sprwna recoveredValue543 = (com.spire.presentation.packages.sprwna)((java.lang.Object)(recoveredValue542));
                                       com.spire.presentation.packages.sprwna recoveredValue544 = recoveredValue543;
                                       com.spire.presentation.packages.sprwna recoveredValue545 = ((com.spire.presentation.packages.sprk)(recoveredValue42)).spr_u222F_((com.spire.presentation.packages.sprwna)(recoveredValue540));
                                       ((com.spire.presentation.packages.sprwna)(recoveredValue544)).spr_u2518__u2020_((com.spire.presentation.packages.sprwna)(recoveredValue545));
                                       java.lang.Object recoveredValue546 = ((com.spire.presentation.packages.sprwna)(recoveredValue432)).clone();
                                       com.spire.presentation.packages.sprwna recoveredValue547 = (com.spire.presentation.packages.sprwna)((java.lang.Object)(recoveredValue546));
                                       com.spire.presentation.packages.sprwna recoveredValue548 = recoveredValue547;
                                       com.spire.presentation.packages.sprwna recoveredValue549 = ((com.spire.presentation.packages.sprk)(recoveredValue416)).spr_u222F_((com.spire.presentation.packages.sprwna)(recoveredValue540));
                                       ((com.spire.presentation.packages.sprwna)(recoveredValue547)).spr_u2518__u2020_((com.spire.presentation.packages.sprwna)(recoveredValue549));
                                       com.spire.presentation.packages.sprama recoveredValue551 = new com.spire.presentation.packages.sprama((com.spire.presentation.packages.sprwna)(recoveredValue544));
                                       com.spire.presentation.packages.sprama recoveredValue552 = recoveredValue551;
                                       com.spire.presentation.packages.sprama recoveredValue554 = new com.spire.presentation.packages.sprama((com.spire.presentation.packages.sprwna)(recoveredValue548));
                                       com.spire.presentation.packages.sprama recoveredValue555 = recoveredValue554;
                                       this.spr_u2022__u2042_((com.spire.presentation.packages.sprama)(recoveredValue44), (com.spire.presentation.packages.sprama)(recoveredValue418), (com.spire.presentation.packages.sprama)(recoveredValue552), (com.spire.presentation.packages.sprama)(recoveredValue555), (int)(recoveredValue2));
                                       java.lang.Object recoveredValue565;
                                       com.spire.presentation.packages.sprama recoveredValue566;
                                       com.spire.presentation.packages.sprama recoveredValue567;
                                       joinrecoveredValue556: {
                                 if (recoveredValue20 != 0) {
                                          java.lang.Object recoveredValue557 = recoveredValue416;
                                          com.spire.presentation.packages.sprama recoveredValue558 = ((com.spire.presentation.packages.sprama)(recoveredValue552)).spr_u222C_((com.spire.presentation.packages.sprama)(recoveredValue398), (int)(recoveredValue5));
                                          com.spire.presentation.packages.sprama recoveredValue559 = recoveredValue558;
                                          recoveredValue565 = (java.lang.Object)(recoveredValue557);
                                 recoveredValue566 = (com.spire.presentation.packages.sprama)(recoveredValue559);
                                 recoveredValue567 = (com.spire.presentation.packages.sprama)(recoveredValue558);
                                          break joinrecoveredValue556;
                                       } else {
                                          com.spire.presentation.packages.sprama recoveredValue561 = recoveredValue552;
                                          com.spire.presentation.packages.sprama recoveredValue562 = ((com.spire.presentation.packages.sprk)(recoveredValue416)).spr_u222C_((com.spire.presentation.packages.sprama)(recoveredValue398), (int)(recoveredValue5));
                                          com.spire.presentation.packages.sprama recoveredValue563 = recoveredValue562;
                                          recoveredValue565 = (java.lang.Object)(recoveredValue561);
                                 recoveredValue566 = (com.spire.presentation.packages.sprama)(recoveredValue563);
                                 recoveredValue567 = (com.spire.presentation.packages.sprama)(recoveredValue562);
                                          break joinrecoveredValue556;
                                       }
                                       }
                                       ((com.spire.presentation.packages.sprama)(recoveredValue567)).spr_u2557__u2020_((int)(recoveredValue5));
                                       com.spire.presentation.packages.spryya recoveredValue570 = new com.spire.presentation.packages.spryya((com.spire.presentation.packages.sprwya)(this), (com.spire.presentation.packages.sprk)(recoveredValue42), (com.spire.presentation.packages.sprk)(recoveredValue565), (com.spire.presentation.packages.sprama)(recoveredValue566), (com.spire.presentation.packages.sprama)(recoveredValue552), (com.spire.presentation.packages.sprama)(recoveredValue555), (com.spire.presentation.packages.sprcya)((((com.spire.presentation.packages.sprwya)(this)).spr_u2031_)));
                                       return (com.spire.presentation.packages.spryya)(recoveredValue570);
                                    } else {
                                       int[] recoveredValue571 = ((com.spire.presentation.packages.sprama)(recoveredValue44)).spr_u2026_;
                                       int recoveredValue572 = (recoveredValue2 - recoveredValue521);
                                       int recoveredValue573 = recoveredValue571[recoveredValue572];
                                       recoveredValue513[recoveredValue521] = recoveredValue573;
                                       int[] recoveredValue574 = ((com.spire.presentation.packages.sprama)(recoveredValue418)).spr_u2026_;
                                       int recoveredValue575 = (recoveredValue2 - recoveredValue521);
                                       int recoveredValue576 = recoveredValue574[recoveredValue575];
                                       int recoveredValue577 = recoveredValue521 + (1);
                                       recoveredValue515[recoveredValue521] = recoveredValue576;
                                       int recoveredValue578 = (int)(recoveredValue577);
                                       int recoveredValue579 = (int)(recoveredValue577);
                                       recoveredValue521 = recoveredValue578;
                                       recoveredValue522 = recoveredValue579;
                                       continue looprecoveredValue523;
                                    }
                                 }
                              }
                           }
                        }
                     } else {
                        com.spire.presentation.packages.sprgna recoveredValue580 = ((com.spire.presentation.packages.sprama)(recoveredValue418)).spr_u2326__u2020_((int)(recoveredValue23));
                        java.math.BigInteger recoveredValue581 = ((com.spire.presentation.packages.sprvqa)(recoveredValue580)).spr_u201D_;
                        java.math.BigInteger recoveredValue582 = java.math.BigInteger.ZERO;
                        boolean recoveredValue583 = ((java.math.BigInteger)(recoveredValue581)).equals((java.lang.Object)(recoveredValue582));
                        if ((recoveredValue583 ? 1 : 0) != 0) {
                           continue looprecoveredValue401;
                        } else {
                           com.spire.presentation.packages.sprama recoveredValue584 = ((com.spire.presentation.packages.sprama)(recoveredValue418)).spr_u215A__u2021_((int)(recoveredValue5));
                           if (recoveredValue584 == null) {
                              continue looprecoveredValue401;
                           } else {
                              com.spire.presentation.packages.sprvqa recoveredValue585 = ((com.spire.presentation.packages.sprama)(recoveredValue418)).spr_u215C__u2021_();
                              com.spire.presentation.packages.sprvqa recoveredValue586 = recoveredValue585;
                              java.math.BigInteger recoveredValue587 = ((com.spire.presentation.packages.sprvqa)(recoveredValue400)).spr_u201D_;
                              java.math.BigInteger recoveredValue588 = ((com.spire.presentation.packages.sprvqa)(recoveredValue586)).spr_u201D_;
                              com.spire.presentation.packages.sprfma recoveredValue589 = com.spire.presentation.packages.sprfma.spr_u250A__u2020_((java.math.BigInteger)(recoveredValue587), (java.math.BigInteger)(recoveredValue588));
                              com.spire.presentation.packages.sprfma recoveredValue590 = recoveredValue589;
                              java.math.BigInteger recoveredValue591 = ((com.spire.presentation.packages.sprfma)(recoveredValue589)).spr_u2031_;
                              java.math.BigInteger recoveredValue592 = java.math.BigInteger.ONE;
                              boolean recoveredValue593 = ((java.math.BigInteger)(recoveredValue591)).equals((java.lang.Object)(recoveredValue592));
                              if ((recoveredValue593 ? 1 : 0) == 0) {
                                 continue looprecoveredValue401;
                              } else {
                                 com.spire.presentation.packages.sprwna recoveredValue594 = ((com.spire.presentation.packages.sprvqa)(recoveredValue400)).spr_u2031_;
                                 java.lang.Object recoveredValue595 = ((com.spire.presentation.packages.sprwna)(recoveredValue594)).clone();
                                 com.spire.presentation.packages.sprwna recoveredValue596 = (com.spire.presentation.packages.sprwna)((java.lang.Object)(recoveredValue595));
                                 com.spire.presentation.packages.sprwna recoveredValue597 = recoveredValue596;
                                 java.math.BigInteger recoveredValue598 = ((com.spire.presentation.packages.sprfma)(recoveredValue590)).spr_u203C_;
                                 long recoveredValue599 = (long)(recoveredValue5);
                                 java.math.BigInteger recoveredValue600 = java.math.BigInteger.valueOf((long)(recoveredValue599));
                                 java.math.BigInteger recoveredValue601 = ((java.math.BigInteger)(recoveredValue598)).multiply((java.math.BigInteger)(recoveredValue600));
                                 ((com.spire.presentation.packages.sprwna)(recoveredValue597)).spr_u232D__u2020_((java.math.BigInteger)(recoveredValue601));
                                 com.spire.presentation.packages.sprwna recoveredValue602 = ((com.spire.presentation.packages.sprvqa)(recoveredValue586)).spr_u2031_;
                                 java.lang.Object recoveredValue603 = ((com.spire.presentation.packages.sprwna)(recoveredValue602)).clone();
                                 com.spire.presentation.packages.sprwna recoveredValue604 = (com.spire.presentation.packages.sprwna)((java.lang.Object)(recoveredValue603));
                                 com.spire.presentation.packages.sprwna recoveredValue605 = recoveredValue604;
                                 java.math.BigInteger recoveredValue606 = ((com.spire.presentation.packages.sprfma)(recoveredValue590)).spr_u201D_;
                                 int recoveredValue607 = -(recoveredValue5);
                                 long recoveredValue608 = (long)(recoveredValue607);
                                 java.math.BigInteger recoveredValue609 = java.math.BigInteger.valueOf((long)(recoveredValue608));
                                 java.math.BigInteger recoveredValue610 = ((java.math.BigInteger)(recoveredValue606)).multiply((java.math.BigInteger)(recoveredValue609));
                                 ((com.spire.presentation.packages.sprwna)(recoveredValue605)).spr_u232D__u2020_((java.math.BigInteger)(recoveredValue610));
                                 com.spire.presentation.packages.sprcya recoveredValue611 = ((com.spire.presentation.packages.sprwya)(this)).spr_u2031_;
                                 int recoveredValue612 = ((com.spire.presentation.packages.sprcya)(recoveredValue611)).spr_u203C_;
                                 if (recoveredValue612 != 0) {
                                    int recoveredValue613 = 0;
                                    int recoveredValue614 = 1;
                                    int recoveredValue615 = (int)(recoveredValue613);
                                    int recoveredValue616 = (int)(recoveredValue614);
                                    int recoveredValue617 = (int)(1);
                                    looprecoveredValue618: while (true) {
                                       if (recoveredValue617 >= recoveredValue2) {
                                          com.spire.presentation.packages.sprwna recoveredValue619 = ((com.spire.presentation.packages.sprvqa)(recoveredValue400)).spr_u2031_;
                                          java.math.BigDecimal recoveredValue622 = new java.math.BigDecimal((java.math.BigInteger)((((com.spire.presentation.packages.sprvqa)(recoveredValue400)).spr_u201D_)));
                                          int recoveredValue623 = ((com.spire.presentation.packages.sprwna)(recoveredValue605)).spr_u2512__u2020_();
                                          int recoveredValue624 = (recoveredValue623 + 1);
                                          int recoveredValue625 = (recoveredValue624 + recoveredValue615);
                                          com.spire.presentation.packages.sprbta recoveredValue626 = ((com.spire.presentation.packages.sprwna)(recoveredValue619)).spr_u2582__u2021_((java.math.BigDecimal)(recoveredValue622), (int)(recoveredValue625));
                                          com.spire.presentation.packages.sprbta recoveredValue627 = recoveredValue626;
                                          com.spire.presentation.packages.sprwna recoveredValue628 = ((com.spire.presentation.packages.sprvqa)(recoveredValue586)).spr_u2031_;
                                          java.math.BigDecimal recoveredValue631 = new java.math.BigDecimal((java.math.BigInteger)((((com.spire.presentation.packages.sprvqa)(recoveredValue586)).spr_u201D_)));
                                          int recoveredValue632 = ((com.spire.presentation.packages.sprwna)(recoveredValue597)).spr_u2512__u2020_();
                                          int recoveredValue633 = (recoveredValue632 + 1);
                                          int recoveredValue634 = (recoveredValue633 + recoveredValue615);
                                          com.spire.presentation.packages.sprbta recoveredValue635 = ((com.spire.presentation.packages.sprwna)(recoveredValue628)).spr_u2582__u2021_((java.math.BigDecimal)(recoveredValue631), (int)(recoveredValue634));
                                          com.spire.presentation.packages.sprbta recoveredValue636 = recoveredValue635;
                                          com.spire.presentation.packages.sprbta recoveredValue637 = ((com.spire.presentation.packages.sprbta)(recoveredValue627)).spr_u222F_((com.spire.presentation.packages.sprwna)(recoveredValue605));
                                          com.spire.presentation.packages.sprbta recoveredValue638 = recoveredValue637;
                                          com.spire.presentation.packages.sprbta recoveredValue639 = ((com.spire.presentation.packages.sprbta)(recoveredValue636)).spr_u222F_((com.spire.presentation.packages.sprwna)(recoveredValue597));
                                          ((com.spire.presentation.packages.sprbta)(recoveredValue637)).spr_u253A__u2021_((com.spire.presentation.packages.sprbta)(recoveredValue639));
                                          ((com.spire.presentation.packages.sprbta)(recoveredValue637)).spr_u2505__u2020_();
                                          com.spire.presentation.packages.sprwna recoveredValue640 = ((com.spire.presentation.packages.sprbta)(recoveredValue637)).spr_u2153__u2021_();
                                          com.spire.presentation.packages.sprwna recoveredValue641 = recoveredValue640;
                                          java.lang.Object recoveredValue642 = ((com.spire.presentation.packages.sprwna)(recoveredValue605)).clone();
                                          com.spire.presentation.packages.sprwna recoveredValue643 = (com.spire.presentation.packages.sprwna)((java.lang.Object)(recoveredValue642));
                                          com.spire.presentation.packages.sprwna recoveredValue644 = recoveredValue643;
                                          com.spire.presentation.packages.sprwna recoveredValue645 = ((com.spire.presentation.packages.sprk)(recoveredValue42)).spr_u222F_((com.spire.presentation.packages.sprwna)(recoveredValue641));
                                          ((com.spire.presentation.packages.sprwna)(recoveredValue644)).spr_u2518__u2020_((com.spire.presentation.packages.sprwna)(recoveredValue645));
                                          java.lang.Object recoveredValue646 = ((com.spire.presentation.packages.sprwna)(recoveredValue597)).clone();
                                          com.spire.presentation.packages.sprwna recoveredValue647 = (com.spire.presentation.packages.sprwna)((java.lang.Object)(recoveredValue646));
                                          com.spire.presentation.packages.sprwna recoveredValue648 = recoveredValue647;
                                          com.spire.presentation.packages.sprwna recoveredValue649 = ((com.spire.presentation.packages.sprk)(recoveredValue416)).spr_u222F_((com.spire.presentation.packages.sprwna)(recoveredValue641));
                                          ((com.spire.presentation.packages.sprwna)(recoveredValue647)).spr_u2518__u2020_((com.spire.presentation.packages.sprwna)(recoveredValue649));
                                          com.spire.presentation.packages.sprama recoveredValue651 = new com.spire.presentation.packages.sprama((com.spire.presentation.packages.sprwna)(recoveredValue644));
                                          com.spire.presentation.packages.sprama recoveredValue652 = recoveredValue651;
                                          com.spire.presentation.packages.sprama recoveredValue654 = new com.spire.presentation.packages.sprama((com.spire.presentation.packages.sprwna)(recoveredValue648));
                                          com.spire.presentation.packages.sprama recoveredValue655 = recoveredValue654;
                                          this.spr_u2022__u2042_((com.spire.presentation.packages.sprama)(recoveredValue44), (com.spire.presentation.packages.sprama)(recoveredValue418), (com.spire.presentation.packages.sprama)(recoveredValue652), (com.spire.presentation.packages.sprama)(recoveredValue655), (int)(recoveredValue2));
                                          java.lang.Object recoveredValue665;
                                          com.spire.presentation.packages.sprama recoveredValue666;
                                          com.spire.presentation.packages.sprama recoveredValue667;
                                          joinrecoveredValue656: {
                                    if (recoveredValue20 != 0) {
                                             java.lang.Object recoveredValue657 = recoveredValue416;
                                             com.spire.presentation.packages.sprama recoveredValue658 = ((com.spire.presentation.packages.sprama)(recoveredValue652)).spr_u222C_((com.spire.presentation.packages.sprama)(recoveredValue398), (int)(recoveredValue5));
                                             com.spire.presentation.packages.sprama recoveredValue659 = recoveredValue658;
                                             recoveredValue665 = (java.lang.Object)(recoveredValue657);
                                    recoveredValue666 = (com.spire.presentation.packages.sprama)(recoveredValue659);
                                    recoveredValue667 = (com.spire.presentation.packages.sprama)(recoveredValue658);
                                             break joinrecoveredValue656;
                                          } else {
                                             com.spire.presentation.packages.sprama recoveredValue661 = recoveredValue652;
                                             com.spire.presentation.packages.sprama recoveredValue662 = ((com.spire.presentation.packages.sprk)(recoveredValue416)).spr_u222C_((com.spire.presentation.packages.sprama)(recoveredValue398), (int)(recoveredValue5));
                                             com.spire.presentation.packages.sprama recoveredValue663 = recoveredValue662;
                                             recoveredValue665 = (java.lang.Object)(recoveredValue661);
                                    recoveredValue666 = (com.spire.presentation.packages.sprama)(recoveredValue663);
                                    recoveredValue667 = (com.spire.presentation.packages.sprama)(recoveredValue662);
                                             break joinrecoveredValue656;
                                          }
                                          }
                                          ((com.spire.presentation.packages.sprama)(recoveredValue667)).spr_u2557__u2020_((int)(recoveredValue5));
                                          com.spire.presentation.packages.spryya recoveredValue670 = new com.spire.presentation.packages.spryya((com.spire.presentation.packages.sprwya)(this), (com.spire.presentation.packages.sprk)(recoveredValue42), (com.spire.presentation.packages.sprk)(recoveredValue665), (com.spire.presentation.packages.sprama)(recoveredValue666), (com.spire.presentation.packages.sprama)(recoveredValue652), (com.spire.presentation.packages.sprama)(recoveredValue655), (com.spire.presentation.packages.sprcya)((((com.spire.presentation.packages.sprwya)(this)).spr_u2031_)));
                                          return (com.spire.presentation.packages.spryya)(recoveredValue670);
                                       } else {
                                          int recoveredValue671 = (recoveredValue616 * 10);
                                          int recoveredValue672 = recoveredValue615 + (1);
                                          int recoveredValue673 = recoveredValue671;
                                          int recoveredValue674 = (int)(recoveredValue672);
                                          int recoveredValue675 = (int)(recoveredValue673);
                                          int recoveredValue676 = (int)(recoveredValue671);
                                          recoveredValue615 = recoveredValue674;
                                          recoveredValue616 = recoveredValue675;
                                          recoveredValue617 = recoveredValue676;
                                          continue looprecoveredValue618;
                                       }
                                    }
                                 } else {
                                    int[] recoveredValue677 = new int[recoveredValue2];
                                    int[] recoveredValue678 = recoveredValue677;
                                    int[] recoveredValue679 = new int[recoveredValue2];
                                    int[] recoveredValue680 = recoveredValue679;
                                    int[] recoveredValue681 = ((com.spire.presentation.packages.sprama)(recoveredValue44)).spr_u2026_;
                                    int recoveredValue682 = recoveredValue681[0];
                                    recoveredValue678[0] = recoveredValue682;
                                    int[] recoveredValue683 = ((com.spire.presentation.packages.sprama)(recoveredValue418)).spr_u2026_;
                                    int recoveredValue684 = recoveredValue683[0];
                                    recoveredValue680[0] = recoveredValue684;
                                    int recoveredValue685 = 1;
                                    int recoveredValue686 = (int)(recoveredValue685);
                                    int recoveredValue687 = (int)(1);
                                    looprecoveredValue688: while (true) {
                                       if (recoveredValue687 >= recoveredValue2) {
                                          com.spire.presentation.packages.sprama recoveredValue690 = new com.spire.presentation.packages.sprama((int[])(recoveredValue678));
                                          com.spire.presentation.packages.sprama recoveredValue691 = recoveredValue690;
                                          com.spire.presentation.packages.sprama recoveredValue693 = new com.spire.presentation.packages.sprama((int[])(recoveredValue680));
                                          com.spire.presentation.packages.sprama recoveredValue694 = recoveredValue693;
                                          com.spire.presentation.packages.sprama recoveredValue695 = ((com.spire.presentation.packages.sprk)(recoveredValue42)).spr_u21A0_((com.spire.presentation.packages.sprama)(recoveredValue691));
                                          com.spire.presentation.packages.sprama recoveredValue696 = recoveredValue695;
                                          com.spire.presentation.packages.sprama recoveredValue697 = ((com.spire.presentation.packages.sprk)(recoveredValue416)).spr_u21A0_((com.spire.presentation.packages.sprama)(recoveredValue694));
                                          ((com.spire.presentation.packages.sprama)(recoveredValue695)).spr_u2528__u2020_((com.spire.presentation.packages.sprama)(recoveredValue697));
                                          com.spire.presentation.packages.sprvqa recoveredValue698 = ((com.spire.presentation.packages.sprama)(recoveredValue695)).spr_u215C__u2021_();
                                          com.spire.presentation.packages.sprvqa recoveredValue699 = recoveredValue698;
                                          com.spire.presentation.packages.sprwna recoveredValue700 = ((com.spire.presentation.packages.sprama)(recoveredValue691)).spr_u222F_((com.spire.presentation.packages.sprwna)(recoveredValue605));
                                          com.spire.presentation.packages.sprwna recoveredValue701 = recoveredValue700;
                                          com.spire.presentation.packages.sprwna recoveredValue702 = ((com.spire.presentation.packages.sprama)(recoveredValue694)).spr_u222F_((com.spire.presentation.packages.sprwna)(recoveredValue597));
                                          ((com.spire.presentation.packages.sprwna)(recoveredValue701)).spr_u2546__u2021_((com.spire.presentation.packages.sprwna)(recoveredValue702));
                                          com.spire.presentation.packages.sprwna recoveredValue703 = ((com.spire.presentation.packages.sprvqa)(recoveredValue699)).spr_u2031_;
                                          com.spire.presentation.packages.sprwna recoveredValue704 = ((com.spire.presentation.packages.sprwna)(recoveredValue701)).spr_u222F_((com.spire.presentation.packages.sprwna)(recoveredValue703));
                                          com.spire.presentation.packages.sprwna recoveredValue705 = recoveredValue704;
                                          java.math.BigInteger recoveredValue706 = ((com.spire.presentation.packages.sprvqa)(recoveredValue699)).spr_u201D_;
                                          ((com.spire.presentation.packages.sprwna)(recoveredValue705)).spr_u25CF__u2021_((java.math.BigInteger)(recoveredValue706));
                                          java.lang.Object recoveredValue707 = ((com.spire.presentation.packages.sprwna)(recoveredValue605)).clone();
                                          com.spire.presentation.packages.sprwna recoveredValue708 = (com.spire.presentation.packages.sprwna)((java.lang.Object)(recoveredValue707));
                                          com.spire.presentation.packages.sprwna recoveredValue709 = recoveredValue708;
                                          com.spire.presentation.packages.sprwna recoveredValue710 = ((com.spire.presentation.packages.sprk)(recoveredValue42)).spr_u222F_((com.spire.presentation.packages.sprwna)(recoveredValue705));
                                          ((com.spire.presentation.packages.sprwna)(recoveredValue709)).spr_u2518__u2020_((com.spire.presentation.packages.sprwna)(recoveredValue710));
                                          java.lang.Object recoveredValue711 = ((com.spire.presentation.packages.sprwna)(recoveredValue597)).clone();
                                          com.spire.presentation.packages.sprwna recoveredValue712 = (com.spire.presentation.packages.sprwna)((java.lang.Object)(recoveredValue711));
                                          com.spire.presentation.packages.sprwna recoveredValue713 = recoveredValue712;
                                          com.spire.presentation.packages.sprwna recoveredValue714 = ((com.spire.presentation.packages.sprk)(recoveredValue416)).spr_u222F_((com.spire.presentation.packages.sprwna)(recoveredValue705));
                                          ((com.spire.presentation.packages.sprwna)(recoveredValue712)).spr_u2518__u2020_((com.spire.presentation.packages.sprwna)(recoveredValue714));
                                          com.spire.presentation.packages.sprama recoveredValue716 = new com.spire.presentation.packages.sprama((com.spire.presentation.packages.sprwna)(recoveredValue709));
                                          com.spire.presentation.packages.sprama recoveredValue717 = recoveredValue716;
                                          com.spire.presentation.packages.sprama recoveredValue719 = new com.spire.presentation.packages.sprama((com.spire.presentation.packages.sprwna)(recoveredValue713));
                                          com.spire.presentation.packages.sprama recoveredValue720 = recoveredValue719;
                                          this.spr_u2022__u2042_((com.spire.presentation.packages.sprama)(recoveredValue44), (com.spire.presentation.packages.sprama)(recoveredValue418), (com.spire.presentation.packages.sprama)(recoveredValue717), (com.spire.presentation.packages.sprama)(recoveredValue720), (int)(recoveredValue2));
                                          java.lang.Object recoveredValue730;
                                          com.spire.presentation.packages.sprama recoveredValue731;
                                          com.spire.presentation.packages.sprama recoveredValue732;
                                          joinrecoveredValue721: {
                                    if (recoveredValue20 != 0) {
                                             java.lang.Object recoveredValue722 = recoveredValue416;
                                             com.spire.presentation.packages.sprama recoveredValue723 = ((com.spire.presentation.packages.sprama)(recoveredValue717)).spr_u222C_((com.spire.presentation.packages.sprama)(recoveredValue398), (int)(recoveredValue5));
                                             com.spire.presentation.packages.sprama recoveredValue724 = recoveredValue723;
                                             recoveredValue730 = (java.lang.Object)(recoveredValue722);
                                    recoveredValue731 = (com.spire.presentation.packages.sprama)(recoveredValue724);
                                    recoveredValue732 = (com.spire.presentation.packages.sprama)(recoveredValue723);
                                             break joinrecoveredValue721;
                                          } else {
                                             com.spire.presentation.packages.sprama recoveredValue726 = recoveredValue717;
                                             com.spire.presentation.packages.sprama recoveredValue727 = ((com.spire.presentation.packages.sprk)(recoveredValue416)).spr_u222C_((com.spire.presentation.packages.sprama)(recoveredValue398), (int)(recoveredValue5));
                                             com.spire.presentation.packages.sprama recoveredValue728 = recoveredValue727;
                                             recoveredValue730 = (java.lang.Object)(recoveredValue726);
                                    recoveredValue731 = (com.spire.presentation.packages.sprama)(recoveredValue728);
                                    recoveredValue732 = (com.spire.presentation.packages.sprama)(recoveredValue727);
                                             break joinrecoveredValue721;
                                          }
                                          }
                                          ((com.spire.presentation.packages.sprama)(recoveredValue732)).spr_u2557__u2020_((int)(recoveredValue5));
                                          com.spire.presentation.packages.spryya recoveredValue735 = new com.spire.presentation.packages.spryya((com.spire.presentation.packages.sprwya)(this), (com.spire.presentation.packages.sprk)(recoveredValue42), (com.spire.presentation.packages.sprk)(recoveredValue730), (com.spire.presentation.packages.sprama)(recoveredValue731), (com.spire.presentation.packages.sprama)(recoveredValue717), (com.spire.presentation.packages.sprama)(recoveredValue720), (com.spire.presentation.packages.sprcya)((((com.spire.presentation.packages.sprwya)(this)).spr_u2031_)));
                                          return (com.spire.presentation.packages.spryya)(recoveredValue735);
                                       } else {
                                          int[] recoveredValue736 = ((com.spire.presentation.packages.sprama)(recoveredValue44)).spr_u2026_;
                                          int recoveredValue737 = (recoveredValue2 - recoveredValue686);
                                          int recoveredValue738 = recoveredValue736[recoveredValue737];
                                          recoveredValue678[recoveredValue686] = recoveredValue738;
                                          int[] recoveredValue739 = ((com.spire.presentation.packages.sprama)(recoveredValue418)).spr_u2026_;
                                          int recoveredValue740 = (recoveredValue2 - recoveredValue686);
                                          int recoveredValue741 = recoveredValue739[recoveredValue740];
                                          int recoveredValue742 = recoveredValue686 + (1);
                                          recoveredValue680[recoveredValue686] = recoveredValue741;
                                          int recoveredValue743 = (int)(recoveredValue742);
                                          int recoveredValue744 = (int)(recoveredValue742);
                                          recoveredValue686 = recoveredValue743;
                                          recoveredValue687 = recoveredValue744;
                                          continue looprecoveredValue688;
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
         }
      }
   }

   private void spr_u2022__u2042_(com.spire.presentation.packages.sprama arg0, com.spire.presentation.packages.sprama arg1, com.spire.presentation.packages.sprama arg2, com.spire.presentation.packages.sprama arg3, int arg4) {
      int recoveredValue0 = 0;
      int recoveredValue1 = 0;
      int recoveredValue2 = (int)(recoveredValue0);
      int recoveredValue3 = (int)(recoveredValue1);
      int recoveredValue4 = (int)(0);
      looprecoveredValue5: while (true) {
         if (recoveredValue4 >= arg4) {
            int recoveredValue6 = recoveredValue2 + (-4);
            java.lang.Object recoveredValue7 = ((com.spire.presentation.packages.sprama)(arg0)).clone();
            com.spire.presentation.packages.sprama recoveredValue8 = (com.spire.presentation.packages.sprama)((java.lang.Object)(recoveredValue7));
            com.spire.presentation.packages.sprama recoveredValue9 = recoveredValue8;
            java.lang.Object recoveredValue10 = ((com.spire.presentation.packages.sprama)(arg1)).clone();
            com.spire.presentation.packages.sprama recoveredValue11 = (com.spire.presentation.packages.sprama)((java.lang.Object)(recoveredValue10));
            com.spire.presentation.packages.sprama recoveredValue12 = recoveredValue11;
            int recoveredValue13 = 0;
            int recoveredValue14 = 0;
            int recoveredValue15 = arg4;
            int recoveredValue16 = (int)(recoveredValue13);
            int recoveredValue17 = (int)(recoveredValue14);
            int recoveredValue18 = (int)(recoveredValue14);
            looprecoveredValue19: while (true) {
               if (recoveredValue18 >= recoveredValue15) {
                  return;
               } else {
                  if (recoveredValue16 >= arg4) {
                     return;
                  } else {
                     int recoveredValue20 = 0;
                     int recoveredValue21 = 0;
                     int recoveredValue22 = (int)(recoveredValue20);
                     int recoveredValue23 = (int)(recoveredValue21);
                     int recoveredValue24 = (int)(0);
                     looprecoveredValue25: while (true) {
                        if (recoveredValue24 >= arg4) {
                           int recoveredValue26 = ((com.spire.presentation.packages.sprama)(arg2)).spr_u257F__u2020_();
                           int recoveredValue27 = ((com.spire.presentation.packages.sprama)(arg3)).spr_u257F__u2020_();
                           int recoveredValue28 = (recoveredValue26 + recoveredValue27);
                           int recoveredValue29 = (4 * recoveredValue28);
                           int recoveredValue30 = recoveredValue29;
                           int recoveredValue31 = (recoveredValue22 - recoveredValue30);
                           int recoveredValue32 = recoveredValue31;
                           int recoveredValue42;
                           int recoveredValue43;
                           joinrecoveredValue33: {
                     if (recoveredValue31 <= recoveredValue6) {
                              int recoveredValue34 = -(recoveredValue6);
                              if (recoveredValue32 >= recoveredValue34) {
                                 recoveredValue42 = (int)(recoveredValue16);
                     recoveredValue43 = (int)(recoveredValue17);
                                 break joinrecoveredValue33;
                              } else {
                                 int recoveredValue36 = recoveredValue17 + (1);
                                 ((com.spire.presentation.packages.sprama)(arg2)).spr_u2528__u2020_((com.spire.presentation.packages.sprama)(recoveredValue9));
                                 ((com.spire.presentation.packages.sprama)(arg3)).spr_u2528__u2020_((com.spire.presentation.packages.sprama)(recoveredValue12));
                                 int recoveredValue37 = 0;
                                 recoveredValue42 = (int)(recoveredValue37);
                     recoveredValue43 = (int)(recoveredValue36);
                                 break joinrecoveredValue33;
                              }
                           } else {
                              int recoveredValue39 = recoveredValue17 + (1);
                              ((com.spire.presentation.packages.sprama)(arg2)).spr_u251A__u2020_((com.spire.presentation.packages.sprama)(recoveredValue9));
                              ((com.spire.presentation.packages.sprama)(arg3)).spr_u251A__u2020_((com.spire.presentation.packages.sprama)(recoveredValue12));
                              int recoveredValue40 = 0;
                              recoveredValue42 = (int)(recoveredValue40);
                     recoveredValue43 = (int)(recoveredValue39);
                              break joinrecoveredValue33;
                           }
                           }
                           int recoveredValue44 = recoveredValue42 + (1);
                           ((com.spire.presentation.packages.sprama)(recoveredValue9)).spr_u06E9__u2020_();
                           ((com.spire.presentation.packages.sprama)(recoveredValue12)).spr_u06E9__u2020_();
                           int recoveredValue45 = (int)(recoveredValue44);
                           int recoveredValue46 = (int)(recoveredValue43);
                           int recoveredValue47 = (int)(recoveredValue43);
                           recoveredValue16 = recoveredValue45;
                           recoveredValue17 = recoveredValue46;
                           recoveredValue18 = recoveredValue47;
                           continue looprecoveredValue19;
                        } else {
                           int[] recoveredValue48 = ((com.spire.presentation.packages.sprama)(arg2)).spr_u2026_;
                           int recoveredValue49 = recoveredValue48[recoveredValue23];
                           int[] recoveredValue50 = ((com.spire.presentation.packages.sprama)(arg0)).spr_u2026_;
                           int recoveredValue51 = recoveredValue50[recoveredValue23];
                           int recoveredValue52 = (recoveredValue49 * recoveredValue51);
                           int recoveredValue53 = recoveredValue52;
                           int[] recoveredValue54 = ((com.spire.presentation.packages.sprama)(arg3)).spr_u2026_;
                           int recoveredValue55 = recoveredValue54[recoveredValue23];
                           int[] recoveredValue56 = ((com.spire.presentation.packages.sprama)(arg1)).spr_u2026_;
                           int recoveredValue57 = recoveredValue56[recoveredValue23];
                           int recoveredValue58 = (recoveredValue55 * recoveredValue57);
                           int recoveredValue59 = recoveredValue58;
                           int recoveredValue60 = (4 * arg4);
                           int recoveredValue61 = (recoveredValue53 + recoveredValue59);
                           int recoveredValue62 = (recoveredValue60 * recoveredValue61);
                           int recoveredValue63 = recoveredValue62;
                           int recoveredValue64 = recoveredValue23 + (1);
                           int recoveredValue65 = (recoveredValue22 + recoveredValue63);
                           int recoveredValue66 = recoveredValue65;
                           int recoveredValue67 = (int)(recoveredValue66);
                           int recoveredValue68 = (int)(recoveredValue64);
                           int recoveredValue69 = (int)(recoveredValue64);
                           recoveredValue22 = recoveredValue67;
                           recoveredValue23 = recoveredValue68;
                           recoveredValue24 = recoveredValue69;
                           continue looprecoveredValue25;
                        }
                     }
                  }
               }
            }
         } else {
            int recoveredValue70 = (2 * arg4);
            int[] recoveredValue71 = ((com.spire.presentation.packages.sprama)(arg0)).spr_u2026_;
            int recoveredValue72 = recoveredValue71[recoveredValue3];
            int[] recoveredValue73 = ((com.spire.presentation.packages.sprama)(arg0)).spr_u2026_;
            int recoveredValue74 = recoveredValue73[recoveredValue3];
            int recoveredValue75 = (recoveredValue72 * recoveredValue74);
            int[] recoveredValue76 = ((com.spire.presentation.packages.sprama)(arg1)).spr_u2026_;
            int recoveredValue77 = recoveredValue76[recoveredValue3];
            int[] recoveredValue78 = ((com.spire.presentation.packages.sprama)(arg1)).spr_u2026_;
            int recoveredValue79 = recoveredValue78[recoveredValue3];
            int recoveredValue80 = (recoveredValue77 * recoveredValue79);
            int recoveredValue81 = (recoveredValue75 + recoveredValue80);
            int recoveredValue82 = recoveredValue3 + (1);
            int recoveredValue83 = (recoveredValue70 * recoveredValue81);
            int recoveredValue84 = (recoveredValue2 + recoveredValue83);
            int recoveredValue85 = recoveredValue84;
            int recoveredValue86 = (int)(recoveredValue85);
            int recoveredValue87 = (int)(recoveredValue82);
            int recoveredValue88 = (int)(recoveredValue82);
            recoveredValue2 = recoveredValue86;
            recoveredValue3 = recoveredValue87;
            recoveredValue4 = recoveredValue88;
            continue looprecoveredValue5;
         }
      }
   }
}
