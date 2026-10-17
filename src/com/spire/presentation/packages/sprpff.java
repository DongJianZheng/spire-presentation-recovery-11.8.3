package com.spire.presentation.packages;

import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class sprpff implements sprii {
   private sproaf spr_u2031_;

   @Override
   public void spr_u253A_/* $VF was: spr┺ */(sprgye sprgye) {
      this.spr_u2031_ = (sproaf)sprgye;
   }

   public sprsil spr_u2579__u2046_/* $VF was: spr╹⁆ */() {
      ArrayList arraylist = new ArrayList();
      sprngf sprngf = null;

      int i;
      for (int j = i = this.spr_u2031_.spr_u201C_; j >= 0; j = --i) {
         sprnze sprnze = this.spr_u2031__u2042_/* $VF was: spr‱⁂ */();
         arraylist.add(sprnze);
         if (i == 0) {
            sprngf = new sprngf(sprnze.spr_u2026_, this.spr_u2031_.spr_u2594__u2046_/* $VF was: spr▔⁆ */());
         }
      }

      sprdaf sprdaf = new sprdaf(arraylist, sprngf);
      return new sprsil(sprngf, sprdaf);
   }

   @Override
   public sprsil spr_u2503_/* $VF was: spr┃ */() {
      sprngf sprngf = null;
      ExecutorService executorservice = Executors.newCachedThreadPool();
      ArrayList arraylist = new ArrayList();

      int i;
      for (int l = i = this.spr_u2031_.spr_u201C_; l >= 0; l = i) {
         i--;
         arraylist.add(executorservice.submit(new sprkef(this, null)));
      }

      executorservice.shutdown();
      ArrayList arraylist1 = new ArrayList();

      int j;
      for (int k = j = this.spr_u2031_.spr_u201C_; k >= 0; k = --j) {
         Future future = (Future)arraylist.get(j);

         try {
            arraylist1.add(future.get());
            if (j == this.spr_u2031_.spr_u201C_) {
               sprngf = new sprngf(((sprnze)future.get()).spr_u2026_, this.spr_u2031_.spr_u2594__u2046_/* $VF was: spr▔⁆ */());
            }
         } catch (Exception exception) {
            throw new IllegalStateException(exception);
         }
      }

      sprdaf sprdaf = new sprdaf(arraylist1, sprngf);
      return new sprsil(sprngf, sprdaf);
   }

   public com.spire.presentation.packages.sprnze spr_u2031__u2042_() {
      looprecoveredValue0: while (true) {
         com.spire.presentation.packages.sprobf recoveredValue1 = this.spr_u00A9__u2046_();
         com.spire.presentation.packages.sprobf recoveredValue2 = recoveredValue1;
         boolean recoveredValue3 = ((com.spire.presentation.packages.sprobf)(recoveredValue1)).spr_u232D__u2046_();
         if ((recoveredValue3 ? 1 : 0) == 0) {
            continue looprecoveredValue0;
         } else {
            return (com.spire.presentation.packages.sprnze)(recoveredValue2);
         }
      }
   }

   private com.spire.presentation.packages.sprobf spr_u00A9__u2046_() {
      com.spire.presentation.packages.sproaf recoveredValue0 = ((com.spire.presentation.packages.sprpff)(this)).spr_u2031_;
      int recoveredValue1 = ((com.spire.presentation.packages.sproaf)(recoveredValue0)).spr_u00A7_;
      int recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sproaf recoveredValue3 = ((com.spire.presentation.packages.sprpff)(this)).spr_u2031_;
      int recoveredValue4 = ((com.spire.presentation.packages.sproaf)(recoveredValue3)).spr_u224C_;
      int recoveredValue5 = recoveredValue4;
      com.spire.presentation.packages.sproaf recoveredValue6 = ((com.spire.presentation.packages.sprpff)(this)).spr_u2031_;
      int recoveredValue7 = ((com.spire.presentation.packages.sproaf)(recoveredValue6)).spr_u203B_;
      int recoveredValue8 = recoveredValue7;
      com.spire.presentation.packages.sproaf recoveredValue9 = ((com.spire.presentation.packages.sprpff)(this)).spr_u2031_;
      int recoveredValue10 = ((com.spire.presentation.packages.sproaf)(recoveredValue9)).spr_uFE3C_;
      int recoveredValue11 = recoveredValue10;
      com.spire.presentation.packages.sproaf recoveredValue12 = ((com.spire.presentation.packages.sprpff)(this)).spr_u2031_;
      int recoveredValue13 = ((com.spire.presentation.packages.sproaf)(recoveredValue12)).spr_u2019_;
      int recoveredValue14 = recoveredValue13;
      com.spire.presentation.packages.sproaf recoveredValue15 = ((com.spire.presentation.packages.sprpff)(this)).spr_u2031_;
      int recoveredValue16 = ((com.spire.presentation.packages.sproaf)(recoveredValue15)).spr_u2021_;
      int recoveredValue17 = recoveredValue16;
      com.spire.presentation.packages.sproaf recoveredValue18 = ((com.spire.presentation.packages.sprpff)(this)).spr_u2031_;
      int recoveredValue19 = ((com.spire.presentation.packages.sproaf)(recoveredValue18)).spr_u2013_;
      int recoveredValue20 = recoveredValue19;
      int recoveredValue21 = (2 * recoveredValue2);
      int recoveredValue22 = (recoveredValue21 + 1);
      int recoveredValue23 = recoveredValue22;
      com.spire.presentation.packages.sproaf recoveredValue24 = ((com.spire.presentation.packages.sprpff)(this)).spr_u2031_;
      boolean recoveredValue25 = ((com.spire.presentation.packages.sproaf)(recoveredValue24)).spr_u2031_;
      boolean recoveredValue26 = recoveredValue25;
      looprecoveredValue27: while (true) {
         com.spire.presentation.packages.sproaf recoveredValue28 = ((com.spire.presentation.packages.sprpff)(this)).spr_u2031_;
         int recoveredValue29 = ((com.spire.presentation.packages.sproaf)(recoveredValue28)).spr_u2026_;
         java.lang.Object recoveredValue39;
         joinrecoveredValue30: {
   if (recoveredValue29 != 0) {
            int recoveredValue31 = (recoveredValue17 + 1);
            java.security.SecureRandom recoveredValue32 = com.spire.presentation.packages.sprybl.spr_u21C6__uFEFF__u2014_();
            com.spire.presentation.packages.spreye recoveredValue33 = com.spire.presentation.packages.spreye.spr_u2543__u2020_((int)(recoveredValue2), (int)(recoveredValue11), (int)(recoveredValue14), (int)(recoveredValue31), (int)(recoveredValue17), (java.security.SecureRandom)(recoveredValue32));
            recoveredValue39 = (java.lang.Object)(recoveredValue33);
            break joinrecoveredValue30;
         } else {
            int recoveredValue35 = (recoveredValue8 + 1);
            java.security.SecureRandom recoveredValue36 = com.spire.presentation.packages.sprybl.spr_u21C6__uFEFF__u2014_();
            com.spire.presentation.packages.sprchf recoveredValue37 = com.spire.presentation.packages.sprchf.spr_u2440__u2020_((int)(recoveredValue2), (int)(recoveredValue35), (int)(recoveredValue8), (java.security.SecureRandom)(recoveredValue36));
            recoveredValue39 = (java.lang.Object)(recoveredValue37);
            break joinrecoveredValue30;
         }
         }
         java.lang.Object recoveredValue40 = recoveredValue39;
         com.spire.presentation.packages.sprhgf recoveredValue41 = ((com.spire.presentation.packages.sprhm)(recoveredValue40)).spr_u2247_();
         com.spire.presentation.packages.sprhgf recoveredValue42 = recoveredValue41;
         if ((recoveredValue26 ? 1 : 0) == 0) {
            com.spire.presentation.packages.sprhgf recoveredValue43 = ((com.spire.presentation.packages.sprhgf)(recoveredValue42)).spr_u215A__u2021_((int)(recoveredValue5));
            com.spire.presentation.packages.sprhgf recoveredValue44 = recoveredValue43;
            if (recoveredValue43 == null) {
               continue looprecoveredValue27;
            } else {
               com.spire.presentation.packages.sprhhf recoveredValue45 = ((com.spire.presentation.packages.sprhgf)(recoveredValue42)).spr_u215C__u2021_();
               com.spire.presentation.packages.sprhhf recoveredValue46 = recoveredValue45;
               looprecoveredValue47: while (true) {
                  com.spire.presentation.packages.sproaf recoveredValue48 = ((com.spire.presentation.packages.sprpff)(this)).spr_u2031_;
                  int recoveredValue49 = ((com.spire.presentation.packages.sproaf)(recoveredValue48)).spr_u2026_;
                  java.lang.Object recoveredValue59;
                  joinrecoveredValue50: {
            if (recoveredValue49 != 0) {
                     int recoveredValue51 = (recoveredValue17 + 1);
                     java.security.SecureRandom recoveredValue52 = com.spire.presentation.packages.sprybl.spr_u21C6__uFEFF__u2014_();
                     com.spire.presentation.packages.spreye recoveredValue53 = com.spire.presentation.packages.spreye.spr_u2543__u2020_((int)(recoveredValue2), (int)(recoveredValue11), (int)(recoveredValue14), (int)(recoveredValue51), (int)(recoveredValue17), (java.security.SecureRandom)(recoveredValue52));
                     recoveredValue59 = (java.lang.Object)(recoveredValue53);
                     break joinrecoveredValue50;
                  } else {
                     int recoveredValue55 = (recoveredValue8 + 1);
                     java.security.SecureRandom recoveredValue56 = com.spire.presentation.packages.sprybl.spr_u21C6__uFEFF__u2014_();
                     com.spire.presentation.packages.sprchf recoveredValue57 = com.spire.presentation.packages.sprchf.spr_u2440__u2020_((int)(recoveredValue2), (int)(recoveredValue55), (int)(recoveredValue8), (java.security.SecureRandom)(recoveredValue56));
                     recoveredValue59 = (java.lang.Object)(recoveredValue57);
                     break joinrecoveredValue50;
                  }
                  }
                  java.lang.Object recoveredValue60 = recoveredValue59;
                  com.spire.presentation.packages.sprhgf recoveredValue61 = ((com.spire.presentation.packages.sprhm)(recoveredValue60)).spr_u2247_();
                  com.spire.presentation.packages.sprhgf recoveredValue62 = recoveredValue61;
                  if ((recoveredValue26 ? 1 : 0) == 0) {
                     com.spire.presentation.packages.sprhgf recoveredValue63 = ((com.spire.presentation.packages.sprhgf)(recoveredValue62)).spr_u215A__u2021_((int)(recoveredValue5));
                     if (recoveredValue63 == null) {
                        continue looprecoveredValue47;
                     } else {
                        com.spire.presentation.packages.sprhhf recoveredValue64 = ((com.spire.presentation.packages.sprhgf)(recoveredValue62)).spr_u215C__u2021_();
                        com.spire.presentation.packages.sprhhf recoveredValue65 = recoveredValue64;
                        java.math.BigInteger recoveredValue66 = ((com.spire.presentation.packages.sprhhf)(recoveredValue46)).spr_u2031_;
                        java.math.BigInteger recoveredValue67 = ((com.spire.presentation.packages.sprhhf)(recoveredValue65)).spr_u2031_;
                        com.spire.presentation.packages.sprxaf recoveredValue68 = com.spire.presentation.packages.sprxaf.spr_u250A__u2020_((java.math.BigInteger)(recoveredValue66), (java.math.BigInteger)(recoveredValue67));
                        com.spire.presentation.packages.sprxaf recoveredValue69 = recoveredValue68;
                        java.math.BigInteger recoveredValue70 = ((com.spire.presentation.packages.sprxaf)(recoveredValue68)).spr_u203C_;
                        java.math.BigInteger recoveredValue71 = java.math.BigInteger.ONE;
                        boolean recoveredValue72 = ((java.math.BigInteger)(recoveredValue70)).equals((java.lang.Object)(recoveredValue71));
                        if ((recoveredValue72 ? 1 : 0) == 0) {
                           continue looprecoveredValue47;
                        } else {
                           com.spire.presentation.packages.sprsgf recoveredValue73 = ((com.spire.presentation.packages.sprhhf)(recoveredValue46)).spr_u201D_;
                           java.lang.Object recoveredValue74 = ((com.spire.presentation.packages.sprsgf)(recoveredValue73)).clone();
                           com.spire.presentation.packages.sprsgf recoveredValue75 = (com.spire.presentation.packages.sprsgf)((java.lang.Object)(recoveredValue74));
                           com.spire.presentation.packages.sprsgf recoveredValue76 = recoveredValue75;
                           java.math.BigInteger recoveredValue77 = ((com.spire.presentation.packages.sprxaf)(recoveredValue69)).spr_u201D_;
                           long recoveredValue78 = (long)(recoveredValue5);
                           java.math.BigInteger recoveredValue79 = java.math.BigInteger.valueOf((long)(recoveredValue78));
                           java.math.BigInteger recoveredValue80 = ((java.math.BigInteger)(recoveredValue77)).multiply((java.math.BigInteger)(recoveredValue79));
                           ((com.spire.presentation.packages.sprsgf)(recoveredValue76)).spr_u232D__u2020_((java.math.BigInteger)(recoveredValue80));
                           com.spire.presentation.packages.sprsgf recoveredValue81 = ((com.spire.presentation.packages.sprhhf)(recoveredValue65)).spr_u201D_;
                           java.lang.Object recoveredValue82 = ((com.spire.presentation.packages.sprsgf)(recoveredValue81)).clone();
                           com.spire.presentation.packages.sprsgf recoveredValue83 = (com.spire.presentation.packages.sprsgf)((java.lang.Object)(recoveredValue82));
                           com.spire.presentation.packages.sprsgf recoveredValue84 = recoveredValue83;
                           java.math.BigInteger recoveredValue85 = ((com.spire.presentation.packages.sprxaf)(recoveredValue69)).spr_u2031_;
                           int recoveredValue86 = -(recoveredValue5);
                           long recoveredValue87 = (long)(recoveredValue86);
                           java.math.BigInteger recoveredValue88 = java.math.BigInteger.valueOf((long)(recoveredValue87));
                           java.math.BigInteger recoveredValue89 = ((java.math.BigInteger)(recoveredValue85)).multiply((java.math.BigInteger)(recoveredValue88));
                           ((com.spire.presentation.packages.sprsgf)(recoveredValue84)).spr_u232D__u2020_((java.math.BigInteger)(recoveredValue89));
                           com.spire.presentation.packages.sproaf recoveredValue90 = ((com.spire.presentation.packages.sprpff)(this)).spr_u2031_;
                           int recoveredValue91 = ((com.spire.presentation.packages.sproaf)(recoveredValue90)).spr_u2023_;
                           if (recoveredValue91 != 0) {
                              int recoveredValue92 = 0;
                              int recoveredValue93 = 1;
                              int recoveredValue94 = (int)(recoveredValue92);
                              int recoveredValue95 = (int)(recoveredValue93);
                              int recoveredValue96 = (int)(1);
                              looprecoveredValue97: while (true) {
                                 if (recoveredValue96 >= recoveredValue2) {
                                    com.spire.presentation.packages.sprsgf recoveredValue98 = ((com.spire.presentation.packages.sprhhf)(recoveredValue46)).spr_u201D_;
                                    java.math.BigDecimal recoveredValue101 = new java.math.BigDecimal((java.math.BigInteger)((((com.spire.presentation.packages.sprhhf)(recoveredValue46)).spr_u2031_)));
                                    int recoveredValue102 = ((com.spire.presentation.packages.sprsgf)(recoveredValue84)).spr_u2512__u2020_();
                                    int recoveredValue103 = (recoveredValue102 + 1);
                                    int recoveredValue104 = (recoveredValue103 + recoveredValue94);
                                    com.spire.presentation.packages.spraxe recoveredValue105 = ((com.spire.presentation.packages.sprsgf)(recoveredValue98)).spr_u2582__u2021_((java.math.BigDecimal)(recoveredValue101), (int)(recoveredValue104));
                                    com.spire.presentation.packages.spraxe recoveredValue106 = recoveredValue105;
                                    com.spire.presentation.packages.sprsgf recoveredValue107 = ((com.spire.presentation.packages.sprhhf)(recoveredValue65)).spr_u201D_;
                                    java.math.BigDecimal recoveredValue110 = new java.math.BigDecimal((java.math.BigInteger)((((com.spire.presentation.packages.sprhhf)(recoveredValue65)).spr_u2031_)));
                                    int recoveredValue111 = ((com.spire.presentation.packages.sprsgf)(recoveredValue76)).spr_u2512__u2020_();
                                    int recoveredValue112 = (recoveredValue111 + 1);
                                    int recoveredValue113 = (recoveredValue112 + recoveredValue94);
                                    com.spire.presentation.packages.spraxe recoveredValue114 = ((com.spire.presentation.packages.sprsgf)(recoveredValue107)).spr_u2582__u2021_((java.math.BigDecimal)(recoveredValue110), (int)(recoveredValue113));
                                    com.spire.presentation.packages.spraxe recoveredValue115 = recoveredValue114;
                                    com.spire.presentation.packages.spraxe recoveredValue116 = ((com.spire.presentation.packages.spraxe)(recoveredValue106)).spr_u2541_((com.spire.presentation.packages.sprsgf)(recoveredValue84));
                                    com.spire.presentation.packages.spraxe recoveredValue117 = recoveredValue116;
                                    com.spire.presentation.packages.spraxe recoveredValue118 = ((com.spire.presentation.packages.spraxe)(recoveredValue115)).spr_u2541_((com.spire.presentation.packages.sprsgf)(recoveredValue76));
                                    ((com.spire.presentation.packages.spraxe)(recoveredValue116)).spr_u2447__u222E_((com.spire.presentation.packages.spraxe)(recoveredValue118));
                                    ((com.spire.presentation.packages.spraxe)(recoveredValue116)).spr_u2505__u2020_();
                                    com.spire.presentation.packages.sprsgf recoveredValue119 = ((com.spire.presentation.packages.spraxe)(recoveredValue116)).spr_u2153__u2021_();
                                    com.spire.presentation.packages.sprsgf recoveredValue120 = recoveredValue119;
                                    java.lang.Object recoveredValue121 = ((com.spire.presentation.packages.sprsgf)(recoveredValue84)).clone();
                                    com.spire.presentation.packages.sprsgf recoveredValue122 = (com.spire.presentation.packages.sprsgf)((java.lang.Object)(recoveredValue121));
                                    com.spire.presentation.packages.sprsgf recoveredValue123 = recoveredValue122;
                                    com.spire.presentation.packages.sprsgf recoveredValue124 = ((com.spire.presentation.packages.sprhm)(recoveredValue40)).spr_u2541_((com.spire.presentation.packages.sprsgf)(recoveredValue120));
                                    ((com.spire.presentation.packages.sprsgf)(recoveredValue123)).spr_u2595__u222E_((com.spire.presentation.packages.sprsgf)(recoveredValue124));
                                    java.lang.Object recoveredValue125 = ((com.spire.presentation.packages.sprsgf)(recoveredValue76)).clone();
                                    com.spire.presentation.packages.sprsgf recoveredValue126 = (com.spire.presentation.packages.sprsgf)((java.lang.Object)(recoveredValue125));
                                    com.spire.presentation.packages.sprsgf recoveredValue127 = recoveredValue126;
                                    com.spire.presentation.packages.sprsgf recoveredValue128 = ((com.spire.presentation.packages.sprhm)(recoveredValue60)).spr_u2541_((com.spire.presentation.packages.sprsgf)(recoveredValue120));
                                    ((com.spire.presentation.packages.sprsgf)(recoveredValue126)).spr_u2595__u222E_((com.spire.presentation.packages.sprsgf)(recoveredValue128));
                                    com.spire.presentation.packages.sprhgf recoveredValue130 = new com.spire.presentation.packages.sprhgf((com.spire.presentation.packages.sprsgf)(recoveredValue123));
                                    com.spire.presentation.packages.sprhgf recoveredValue131 = recoveredValue130;
                                    com.spire.presentation.packages.sprhgf recoveredValue133 = new com.spire.presentation.packages.sprhgf((com.spire.presentation.packages.sprsgf)(recoveredValue127));
                                    com.spire.presentation.packages.sprhgf recoveredValue134 = recoveredValue133;
                                    this.spr_u2590__u222E_((com.spire.presentation.packages.sprhgf)(recoveredValue42), (com.spire.presentation.packages.sprhgf)(recoveredValue62), (com.spire.presentation.packages.sprhgf)(recoveredValue131), (com.spire.presentation.packages.sprhgf)(recoveredValue134), (int)(recoveredValue2));
                                    java.lang.Object recoveredValue144;
                                    com.spire.presentation.packages.sprhgf recoveredValue145;
                                    com.spire.presentation.packages.sprhgf recoveredValue146;
                                    joinrecoveredValue135: {
                              if (recoveredValue20 != 0) {
                                       java.lang.Object recoveredValue136 = recoveredValue60;
                                       com.spire.presentation.packages.sprhgf recoveredValue137 = ((com.spire.presentation.packages.sprhgf)(recoveredValue131)).spr_u222E__uFEFF__u2014_((com.spire.presentation.packages.sprhgf)(recoveredValue44), (int)(recoveredValue5));
                                       com.spire.presentation.packages.sprhgf recoveredValue138 = recoveredValue137;
                                       recoveredValue144 = (java.lang.Object)(recoveredValue136);
                              recoveredValue145 = (com.spire.presentation.packages.sprhgf)(recoveredValue138);
                              recoveredValue146 = (com.spire.presentation.packages.sprhgf)(recoveredValue137);
                                       break joinrecoveredValue135;
                                    } else {
                                       com.spire.presentation.packages.sprhgf recoveredValue140 = recoveredValue131;
                                       com.spire.presentation.packages.sprhgf recoveredValue141 = ((com.spire.presentation.packages.sprhm)(recoveredValue60)).spr_u222E__uFEFF__u2014_((com.spire.presentation.packages.sprhgf)(recoveredValue44), (int)(recoveredValue5));
                                       com.spire.presentation.packages.sprhgf recoveredValue142 = recoveredValue141;
                                       recoveredValue144 = (java.lang.Object)(recoveredValue140);
                              recoveredValue145 = (com.spire.presentation.packages.sprhgf)(recoveredValue142);
                              recoveredValue146 = (com.spire.presentation.packages.sprhgf)(recoveredValue141);
                                       break joinrecoveredValue135;
                                    }
                                    }
                                    ((com.spire.presentation.packages.sprhgf)(recoveredValue146)).spr_u2557__u2020_((int)(recoveredValue5));
                                    com.spire.presentation.packages.sprobf recoveredValue149 = new com.spire.presentation.packages.sprobf((com.spire.presentation.packages.sprhm)(recoveredValue40), (com.spire.presentation.packages.sprhm)(recoveredValue144), (com.spire.presentation.packages.sprhgf)(recoveredValue145), (com.spire.presentation.packages.sprhgf)(recoveredValue131), (com.spire.presentation.packages.sprhgf)(recoveredValue134), (com.spire.presentation.packages.sproaf)((((com.spire.presentation.packages.sprpff)(this)).spr_u2031_)));
                                    return (com.spire.presentation.packages.sprobf)(recoveredValue149);
                                 } else {
                                    int recoveredValue150 = (recoveredValue95 * 10);
                                    int recoveredValue151 = recoveredValue94 + (1);
                                    int recoveredValue152 = recoveredValue150;
                                    int recoveredValue153 = (int)(recoveredValue151);
                                    int recoveredValue154 = (int)(recoveredValue152);
                                    int recoveredValue155 = (int)(recoveredValue150);
                                    recoveredValue94 = recoveredValue153;
                                    recoveredValue95 = recoveredValue154;
                                    recoveredValue96 = recoveredValue155;
                                    continue looprecoveredValue97;
                                 }
                              }
                           } else {
                              int[] recoveredValue156 = new int[recoveredValue2];
                              int[] recoveredValue157 = recoveredValue156;
                              int[] recoveredValue158 = new int[recoveredValue2];
                              int[] recoveredValue159 = recoveredValue158;
                              int[] recoveredValue160 = ((com.spire.presentation.packages.sprhgf)(recoveredValue42)).spr_u201D_;
                              int recoveredValue161 = recoveredValue160[0];
                              recoveredValue157[0] = recoveredValue161;
                              int[] recoveredValue162 = ((com.spire.presentation.packages.sprhgf)(recoveredValue62)).spr_u201D_;
                              int recoveredValue163 = recoveredValue162[0];
                              recoveredValue159[0] = recoveredValue163;
                              int recoveredValue164 = 1;
                              int recoveredValue165 = (int)(recoveredValue164);
                              int recoveredValue166 = (int)(1);
                              looprecoveredValue167: while (true) {
                                 if (recoveredValue166 >= recoveredValue2) {
                                    com.spire.presentation.packages.sprhgf recoveredValue169 = new com.spire.presentation.packages.sprhgf((int[])(recoveredValue157));
                                    com.spire.presentation.packages.sprhgf recoveredValue170 = recoveredValue169;
                                    com.spire.presentation.packages.sprhgf recoveredValue172 = new com.spire.presentation.packages.sprhgf((int[])(recoveredValue159));
                                    com.spire.presentation.packages.sprhgf recoveredValue173 = recoveredValue172;
                                    com.spire.presentation.packages.sprhgf recoveredValue174 = ((com.spire.presentation.packages.sprhm)(recoveredValue40)).spr_u215C_((com.spire.presentation.packages.sprhgf)(recoveredValue170));
                                    com.spire.presentation.packages.sprhgf recoveredValue175 = recoveredValue174;
                                    com.spire.presentation.packages.sprhgf recoveredValue176 = ((com.spire.presentation.packages.sprhm)(recoveredValue60)).spr_u215C_((com.spire.presentation.packages.sprhgf)(recoveredValue173));
                                    ((com.spire.presentation.packages.sprhgf)(recoveredValue174)).spr_u322D__u20DF__u222D_((com.spire.presentation.packages.sprhgf)(recoveredValue176));
                                    com.spire.presentation.packages.sprhhf recoveredValue177 = ((com.spire.presentation.packages.sprhgf)(recoveredValue174)).spr_u215C__u2021_();
                                    com.spire.presentation.packages.sprhhf recoveredValue178 = recoveredValue177;
                                    com.spire.presentation.packages.sprsgf recoveredValue179 = ((com.spire.presentation.packages.sprhgf)(recoveredValue170)).spr_u2541_((com.spire.presentation.packages.sprsgf)(recoveredValue84));
                                    com.spire.presentation.packages.sprsgf recoveredValue180 = recoveredValue179;
                                    com.spire.presentation.packages.sprsgf recoveredValue181 = ((com.spire.presentation.packages.sprhgf)(recoveredValue173)).spr_u2541_((com.spire.presentation.packages.sprsgf)(recoveredValue76));
                                    ((com.spire.presentation.packages.sprsgf)(recoveredValue180)).spr_u2555__u222D_((com.spire.presentation.packages.sprsgf)(recoveredValue181));
                                    com.spire.presentation.packages.sprsgf recoveredValue182 = ((com.spire.presentation.packages.sprhhf)(recoveredValue178)).spr_u201D_;
                                    com.spire.presentation.packages.sprsgf recoveredValue183 = ((com.spire.presentation.packages.sprsgf)(recoveredValue180)).spr_u2541_((com.spire.presentation.packages.sprsgf)(recoveredValue182));
                                    com.spire.presentation.packages.sprsgf recoveredValue184 = recoveredValue183;
                                    java.math.BigInteger recoveredValue185 = ((com.spire.presentation.packages.sprhhf)(recoveredValue178)).spr_u2031_;
                                    ((com.spire.presentation.packages.sprsgf)(recoveredValue184)).spr_u25CF__u2021_((java.math.BigInteger)(recoveredValue185));
                                    java.lang.Object recoveredValue186 = ((com.spire.presentation.packages.sprsgf)(recoveredValue84)).clone();
                                    com.spire.presentation.packages.sprsgf recoveredValue187 = (com.spire.presentation.packages.sprsgf)((java.lang.Object)(recoveredValue186));
                                    com.spire.presentation.packages.sprsgf recoveredValue188 = recoveredValue187;
                                    com.spire.presentation.packages.sprsgf recoveredValue189 = ((com.spire.presentation.packages.sprhm)(recoveredValue40)).spr_u2541_((com.spire.presentation.packages.sprsgf)(recoveredValue184));
                                    ((com.spire.presentation.packages.sprsgf)(recoveredValue188)).spr_u2595__u222E_((com.spire.presentation.packages.sprsgf)(recoveredValue189));
                                    java.lang.Object recoveredValue190 = ((com.spire.presentation.packages.sprsgf)(recoveredValue76)).clone();
                                    com.spire.presentation.packages.sprsgf recoveredValue191 = (com.spire.presentation.packages.sprsgf)((java.lang.Object)(recoveredValue190));
                                    com.spire.presentation.packages.sprsgf recoveredValue192 = recoveredValue191;
                                    com.spire.presentation.packages.sprsgf recoveredValue193 = ((com.spire.presentation.packages.sprhm)(recoveredValue60)).spr_u2541_((com.spire.presentation.packages.sprsgf)(recoveredValue184));
                                    ((com.spire.presentation.packages.sprsgf)(recoveredValue191)).spr_u2595__u222E_((com.spire.presentation.packages.sprsgf)(recoveredValue193));
                                    com.spire.presentation.packages.sprhgf recoveredValue195 = new com.spire.presentation.packages.sprhgf((com.spire.presentation.packages.sprsgf)(recoveredValue188));
                                    com.spire.presentation.packages.sprhgf recoveredValue196 = recoveredValue195;
                                    com.spire.presentation.packages.sprhgf recoveredValue198 = new com.spire.presentation.packages.sprhgf((com.spire.presentation.packages.sprsgf)(recoveredValue192));
                                    com.spire.presentation.packages.sprhgf recoveredValue199 = recoveredValue198;
                                    this.spr_u2590__u222E_((com.spire.presentation.packages.sprhgf)(recoveredValue42), (com.spire.presentation.packages.sprhgf)(recoveredValue62), (com.spire.presentation.packages.sprhgf)(recoveredValue196), (com.spire.presentation.packages.sprhgf)(recoveredValue199), (int)(recoveredValue2));
                                    java.lang.Object recoveredValue209;
                                    com.spire.presentation.packages.sprhgf recoveredValue210;
                                    com.spire.presentation.packages.sprhgf recoveredValue211;
                                    joinrecoveredValue200: {
                              if (recoveredValue20 != 0) {
                                       java.lang.Object recoveredValue201 = recoveredValue60;
                                       com.spire.presentation.packages.sprhgf recoveredValue202 = ((com.spire.presentation.packages.sprhgf)(recoveredValue196)).spr_u222E__uFEFF__u2014_((com.spire.presentation.packages.sprhgf)(recoveredValue44), (int)(recoveredValue5));
                                       com.spire.presentation.packages.sprhgf recoveredValue203 = recoveredValue202;
                                       recoveredValue209 = (java.lang.Object)(recoveredValue201);
                              recoveredValue210 = (com.spire.presentation.packages.sprhgf)(recoveredValue203);
                              recoveredValue211 = (com.spire.presentation.packages.sprhgf)(recoveredValue202);
                                       break joinrecoveredValue200;
                                    } else {
                                       com.spire.presentation.packages.sprhgf recoveredValue205 = recoveredValue196;
                                       com.spire.presentation.packages.sprhgf recoveredValue206 = ((com.spire.presentation.packages.sprhm)(recoveredValue60)).spr_u222E__uFEFF__u2014_((com.spire.presentation.packages.sprhgf)(recoveredValue44), (int)(recoveredValue5));
                                       com.spire.presentation.packages.sprhgf recoveredValue207 = recoveredValue206;
                                       recoveredValue209 = (java.lang.Object)(recoveredValue205);
                              recoveredValue210 = (com.spire.presentation.packages.sprhgf)(recoveredValue207);
                              recoveredValue211 = (com.spire.presentation.packages.sprhgf)(recoveredValue206);
                                       break joinrecoveredValue200;
                                    }
                                    }
                                    ((com.spire.presentation.packages.sprhgf)(recoveredValue211)).spr_u2557__u2020_((int)(recoveredValue5));
                                    com.spire.presentation.packages.sprobf recoveredValue214 = new com.spire.presentation.packages.sprobf((com.spire.presentation.packages.sprhm)(recoveredValue40), (com.spire.presentation.packages.sprhm)(recoveredValue209), (com.spire.presentation.packages.sprhgf)(recoveredValue210), (com.spire.presentation.packages.sprhgf)(recoveredValue196), (com.spire.presentation.packages.sprhgf)(recoveredValue199), (com.spire.presentation.packages.sproaf)((((com.spire.presentation.packages.sprpff)(this)).spr_u2031_)));
                                    return (com.spire.presentation.packages.sprobf)(recoveredValue214);
                                 } else {
                                    int[] recoveredValue215 = ((com.spire.presentation.packages.sprhgf)(recoveredValue42)).spr_u201D_;
                                    int recoveredValue216 = (recoveredValue2 - recoveredValue165);
                                    int recoveredValue217 = recoveredValue215[recoveredValue216];
                                    recoveredValue157[recoveredValue165] = recoveredValue217;
                                    int[] recoveredValue218 = ((com.spire.presentation.packages.sprhgf)(recoveredValue62)).spr_u201D_;
                                    int recoveredValue219 = (recoveredValue2 - recoveredValue165);
                                    int recoveredValue220 = recoveredValue218[recoveredValue219];
                                    int recoveredValue221 = recoveredValue165 + (1);
                                    recoveredValue159[recoveredValue165] = recoveredValue220;
                                    int recoveredValue222 = (int)(recoveredValue221);
                                    int recoveredValue223 = (int)(recoveredValue221);
                                    recoveredValue165 = recoveredValue222;
                                    recoveredValue166 = recoveredValue223;
                                    continue looprecoveredValue167;
                                 }
                              }
                           }
                        }
                     }
                  } else {
                     com.spire.presentation.packages.sprrff recoveredValue224 = ((com.spire.presentation.packages.sprhgf)(recoveredValue62)).spr_u2326__u2020_((int)(recoveredValue23));
                     java.math.BigInteger recoveredValue225 = ((com.spire.presentation.packages.sprhhf)(recoveredValue224)).spr_u2031_;
                     java.math.BigInteger recoveredValue226 = java.math.BigInteger.ZERO;
                     boolean recoveredValue227 = ((java.math.BigInteger)(recoveredValue225)).equals((java.lang.Object)(recoveredValue226));
                     if ((recoveredValue227 ? 1 : 0) != 0) {
                        continue looprecoveredValue47;
                     } else {
                        com.spire.presentation.packages.sprhgf recoveredValue228 = ((com.spire.presentation.packages.sprhgf)(recoveredValue62)).spr_u215A__u2021_((int)(recoveredValue5));
                        if (recoveredValue228 == null) {
                           continue looprecoveredValue47;
                        } else {
                           com.spire.presentation.packages.sprhhf recoveredValue229 = ((com.spire.presentation.packages.sprhgf)(recoveredValue62)).spr_u215C__u2021_();
                           com.spire.presentation.packages.sprhhf recoveredValue230 = recoveredValue229;
                           java.math.BigInteger recoveredValue231 = ((com.spire.presentation.packages.sprhhf)(recoveredValue46)).spr_u2031_;
                           java.math.BigInteger recoveredValue232 = ((com.spire.presentation.packages.sprhhf)(recoveredValue230)).spr_u2031_;
                           com.spire.presentation.packages.sprxaf recoveredValue233 = com.spire.presentation.packages.sprxaf.spr_u250A__u2020_((java.math.BigInteger)(recoveredValue231), (java.math.BigInteger)(recoveredValue232));
                           com.spire.presentation.packages.sprxaf recoveredValue234 = recoveredValue233;
                           java.math.BigInteger recoveredValue235 = ((com.spire.presentation.packages.sprxaf)(recoveredValue233)).spr_u203C_;
                           java.math.BigInteger recoveredValue236 = java.math.BigInteger.ONE;
                           boolean recoveredValue237 = ((java.math.BigInteger)(recoveredValue235)).equals((java.lang.Object)(recoveredValue236));
                           if ((recoveredValue237 ? 1 : 0) == 0) {
                              continue looprecoveredValue47;
                           } else {
                              com.spire.presentation.packages.sprsgf recoveredValue238 = ((com.spire.presentation.packages.sprhhf)(recoveredValue46)).spr_u201D_;
                              java.lang.Object recoveredValue239 = ((com.spire.presentation.packages.sprsgf)(recoveredValue238)).clone();
                              com.spire.presentation.packages.sprsgf recoveredValue240 = (com.spire.presentation.packages.sprsgf)((java.lang.Object)(recoveredValue239));
                              com.spire.presentation.packages.sprsgf recoveredValue241 = recoveredValue240;
                              java.math.BigInteger recoveredValue242 = ((com.spire.presentation.packages.sprxaf)(recoveredValue234)).spr_u201D_;
                              long recoveredValue243 = (long)(recoveredValue5);
                              java.math.BigInteger recoveredValue244 = java.math.BigInteger.valueOf((long)(recoveredValue243));
                              java.math.BigInteger recoveredValue245 = ((java.math.BigInteger)(recoveredValue242)).multiply((java.math.BigInteger)(recoveredValue244));
                              ((com.spire.presentation.packages.sprsgf)(recoveredValue241)).spr_u232D__u2020_((java.math.BigInteger)(recoveredValue245));
                              com.spire.presentation.packages.sprsgf recoveredValue246 = ((com.spire.presentation.packages.sprhhf)(recoveredValue230)).spr_u201D_;
                              java.lang.Object recoveredValue247 = ((com.spire.presentation.packages.sprsgf)(recoveredValue246)).clone();
                              com.spire.presentation.packages.sprsgf recoveredValue248 = (com.spire.presentation.packages.sprsgf)((java.lang.Object)(recoveredValue247));
                              com.spire.presentation.packages.sprsgf recoveredValue249 = recoveredValue248;
                              java.math.BigInteger recoveredValue250 = ((com.spire.presentation.packages.sprxaf)(recoveredValue234)).spr_u2031_;
                              int recoveredValue251 = -(recoveredValue5);
                              long recoveredValue252 = (long)(recoveredValue251);
                              java.math.BigInteger recoveredValue253 = java.math.BigInteger.valueOf((long)(recoveredValue252));
                              java.math.BigInteger recoveredValue254 = ((java.math.BigInteger)(recoveredValue250)).multiply((java.math.BigInteger)(recoveredValue253));
                              ((com.spire.presentation.packages.sprsgf)(recoveredValue249)).spr_u232D__u2020_((java.math.BigInteger)(recoveredValue254));
                              com.spire.presentation.packages.sproaf recoveredValue255 = ((com.spire.presentation.packages.sprpff)(this)).spr_u2031_;
                              int recoveredValue256 = ((com.spire.presentation.packages.sproaf)(recoveredValue255)).spr_u2023_;
                              if (recoveredValue256 != 0) {
                                 int recoveredValue257 = 0;
                                 int recoveredValue258 = 1;
                                 int recoveredValue259 = (int)(recoveredValue257);
                                 int recoveredValue260 = (int)(recoveredValue258);
                                 int recoveredValue261 = (int)(1);
                                 looprecoveredValue262: while (true) {
                                    if (recoveredValue261 >= recoveredValue2) {
                                       com.spire.presentation.packages.sprsgf recoveredValue263 = ((com.spire.presentation.packages.sprhhf)(recoveredValue46)).spr_u201D_;
                                       java.math.BigDecimal recoveredValue266 = new java.math.BigDecimal((java.math.BigInteger)((((com.spire.presentation.packages.sprhhf)(recoveredValue46)).spr_u2031_)));
                                       int recoveredValue267 = ((com.spire.presentation.packages.sprsgf)(recoveredValue249)).spr_u2512__u2020_();
                                       int recoveredValue268 = (recoveredValue267 + 1);
                                       int recoveredValue269 = (recoveredValue268 + recoveredValue259);
                                       com.spire.presentation.packages.spraxe recoveredValue270 = ((com.spire.presentation.packages.sprsgf)(recoveredValue263)).spr_u2582__u2021_((java.math.BigDecimal)(recoveredValue266), (int)(recoveredValue269));
                                       com.spire.presentation.packages.spraxe recoveredValue271 = recoveredValue270;
                                       com.spire.presentation.packages.sprsgf recoveredValue272 = ((com.spire.presentation.packages.sprhhf)(recoveredValue230)).spr_u201D_;
                                       java.math.BigDecimal recoveredValue275 = new java.math.BigDecimal((java.math.BigInteger)((((com.spire.presentation.packages.sprhhf)(recoveredValue230)).spr_u2031_)));
                                       int recoveredValue276 = ((com.spire.presentation.packages.sprsgf)(recoveredValue241)).spr_u2512__u2020_();
                                       int recoveredValue277 = (recoveredValue276 + 1);
                                       int recoveredValue278 = (recoveredValue277 + recoveredValue259);
                                       com.spire.presentation.packages.spraxe recoveredValue279 = ((com.spire.presentation.packages.sprsgf)(recoveredValue272)).spr_u2582__u2021_((java.math.BigDecimal)(recoveredValue275), (int)(recoveredValue278));
                                       com.spire.presentation.packages.spraxe recoveredValue280 = recoveredValue279;
                                       com.spire.presentation.packages.spraxe recoveredValue281 = ((com.spire.presentation.packages.spraxe)(recoveredValue271)).spr_u2541_((com.spire.presentation.packages.sprsgf)(recoveredValue249));
                                       com.spire.presentation.packages.spraxe recoveredValue282 = recoveredValue281;
                                       com.spire.presentation.packages.spraxe recoveredValue283 = ((com.spire.presentation.packages.spraxe)(recoveredValue280)).spr_u2541_((com.spire.presentation.packages.sprsgf)(recoveredValue241));
                                       ((com.spire.presentation.packages.spraxe)(recoveredValue281)).spr_u2447__u222E_((com.spire.presentation.packages.spraxe)(recoveredValue283));
                                       ((com.spire.presentation.packages.spraxe)(recoveredValue281)).spr_u2505__u2020_();
                                       com.spire.presentation.packages.sprsgf recoveredValue284 = ((com.spire.presentation.packages.spraxe)(recoveredValue281)).spr_u2153__u2021_();
                                       com.spire.presentation.packages.sprsgf recoveredValue285 = recoveredValue284;
                                       java.lang.Object recoveredValue286 = ((com.spire.presentation.packages.sprsgf)(recoveredValue249)).clone();
                                       com.spire.presentation.packages.sprsgf recoveredValue287 = (com.spire.presentation.packages.sprsgf)((java.lang.Object)(recoveredValue286));
                                       com.spire.presentation.packages.sprsgf recoveredValue288 = recoveredValue287;
                                       com.spire.presentation.packages.sprsgf recoveredValue289 = ((com.spire.presentation.packages.sprhm)(recoveredValue40)).spr_u2541_((com.spire.presentation.packages.sprsgf)(recoveredValue285));
                                       ((com.spire.presentation.packages.sprsgf)(recoveredValue288)).spr_u2595__u222E_((com.spire.presentation.packages.sprsgf)(recoveredValue289));
                                       java.lang.Object recoveredValue290 = ((com.spire.presentation.packages.sprsgf)(recoveredValue241)).clone();
                                       com.spire.presentation.packages.sprsgf recoveredValue291 = (com.spire.presentation.packages.sprsgf)((java.lang.Object)(recoveredValue290));
                                       com.spire.presentation.packages.sprsgf recoveredValue292 = recoveredValue291;
                                       com.spire.presentation.packages.sprsgf recoveredValue293 = ((com.spire.presentation.packages.sprhm)(recoveredValue60)).spr_u2541_((com.spire.presentation.packages.sprsgf)(recoveredValue285));
                                       ((com.spire.presentation.packages.sprsgf)(recoveredValue291)).spr_u2595__u222E_((com.spire.presentation.packages.sprsgf)(recoveredValue293));
                                       com.spire.presentation.packages.sprhgf recoveredValue295 = new com.spire.presentation.packages.sprhgf((com.spire.presentation.packages.sprsgf)(recoveredValue288));
                                       com.spire.presentation.packages.sprhgf recoveredValue296 = recoveredValue295;
                                       com.spire.presentation.packages.sprhgf recoveredValue298 = new com.spire.presentation.packages.sprhgf((com.spire.presentation.packages.sprsgf)(recoveredValue292));
                                       com.spire.presentation.packages.sprhgf recoveredValue299 = recoveredValue298;
                                       this.spr_u2590__u222E_((com.spire.presentation.packages.sprhgf)(recoveredValue42), (com.spire.presentation.packages.sprhgf)(recoveredValue62), (com.spire.presentation.packages.sprhgf)(recoveredValue296), (com.spire.presentation.packages.sprhgf)(recoveredValue299), (int)(recoveredValue2));
                                       java.lang.Object recoveredValue309;
                                       com.spire.presentation.packages.sprhgf recoveredValue310;
                                       com.spire.presentation.packages.sprhgf recoveredValue311;
                                       joinrecoveredValue300: {
                                 if (recoveredValue20 != 0) {
                                          java.lang.Object recoveredValue301 = recoveredValue60;
                                          com.spire.presentation.packages.sprhgf recoveredValue302 = ((com.spire.presentation.packages.sprhgf)(recoveredValue296)).spr_u222E__uFEFF__u2014_((com.spire.presentation.packages.sprhgf)(recoveredValue44), (int)(recoveredValue5));
                                          com.spire.presentation.packages.sprhgf recoveredValue303 = recoveredValue302;
                                          recoveredValue309 = (java.lang.Object)(recoveredValue301);
                                 recoveredValue310 = (com.spire.presentation.packages.sprhgf)(recoveredValue303);
                                 recoveredValue311 = (com.spire.presentation.packages.sprhgf)(recoveredValue302);
                                          break joinrecoveredValue300;
                                       } else {
                                          com.spire.presentation.packages.sprhgf recoveredValue305 = recoveredValue296;
                                          com.spire.presentation.packages.sprhgf recoveredValue306 = ((com.spire.presentation.packages.sprhm)(recoveredValue60)).spr_u222E__uFEFF__u2014_((com.spire.presentation.packages.sprhgf)(recoveredValue44), (int)(recoveredValue5));
                                          com.spire.presentation.packages.sprhgf recoveredValue307 = recoveredValue306;
                                          recoveredValue309 = (java.lang.Object)(recoveredValue305);
                                 recoveredValue310 = (com.spire.presentation.packages.sprhgf)(recoveredValue307);
                                 recoveredValue311 = (com.spire.presentation.packages.sprhgf)(recoveredValue306);
                                          break joinrecoveredValue300;
                                       }
                                       }
                                       ((com.spire.presentation.packages.sprhgf)(recoveredValue311)).spr_u2557__u2020_((int)(recoveredValue5));
                                       com.spire.presentation.packages.sprobf recoveredValue314 = new com.spire.presentation.packages.sprobf((com.spire.presentation.packages.sprhm)(recoveredValue40), (com.spire.presentation.packages.sprhm)(recoveredValue309), (com.spire.presentation.packages.sprhgf)(recoveredValue310), (com.spire.presentation.packages.sprhgf)(recoveredValue296), (com.spire.presentation.packages.sprhgf)(recoveredValue299), (com.spire.presentation.packages.sproaf)((((com.spire.presentation.packages.sprpff)(this)).spr_u2031_)));
                                       return (com.spire.presentation.packages.sprobf)(recoveredValue314);
                                    } else {
                                       int recoveredValue315 = (recoveredValue260 * 10);
                                       int recoveredValue316 = recoveredValue259 + (1);
                                       int recoveredValue317 = recoveredValue315;
                                       int recoveredValue318 = (int)(recoveredValue316);
                                       int recoveredValue319 = (int)(recoveredValue317);
                                       int recoveredValue320 = (int)(recoveredValue315);
                                       recoveredValue259 = recoveredValue318;
                                       recoveredValue260 = recoveredValue319;
                                       recoveredValue261 = recoveredValue320;
                                       continue looprecoveredValue262;
                                    }
                                 }
                              } else {
                                 int[] recoveredValue321 = new int[recoveredValue2];
                                 int[] recoveredValue322 = recoveredValue321;
                                 int[] recoveredValue323 = new int[recoveredValue2];
                                 int[] recoveredValue324 = recoveredValue323;
                                 int[] recoveredValue325 = ((com.spire.presentation.packages.sprhgf)(recoveredValue42)).spr_u201D_;
                                 int recoveredValue326 = recoveredValue325[0];
                                 recoveredValue322[0] = recoveredValue326;
                                 int[] recoveredValue327 = ((com.spire.presentation.packages.sprhgf)(recoveredValue62)).spr_u201D_;
                                 int recoveredValue328 = recoveredValue327[0];
                                 recoveredValue324[0] = recoveredValue328;
                                 int recoveredValue329 = 1;
                                 int recoveredValue330 = (int)(recoveredValue329);
                                 int recoveredValue331 = (int)(1);
                                 looprecoveredValue332: while (true) {
                                    if (recoveredValue331 >= recoveredValue2) {
                                       com.spire.presentation.packages.sprhgf recoveredValue334 = new com.spire.presentation.packages.sprhgf((int[])(recoveredValue322));
                                       com.spire.presentation.packages.sprhgf recoveredValue335 = recoveredValue334;
                                       com.spire.presentation.packages.sprhgf recoveredValue337 = new com.spire.presentation.packages.sprhgf((int[])(recoveredValue324));
                                       com.spire.presentation.packages.sprhgf recoveredValue338 = recoveredValue337;
                                       com.spire.presentation.packages.sprhgf recoveredValue339 = ((com.spire.presentation.packages.sprhm)(recoveredValue40)).spr_u215C_((com.spire.presentation.packages.sprhgf)(recoveredValue335));
                                       com.spire.presentation.packages.sprhgf recoveredValue340 = recoveredValue339;
                                       com.spire.presentation.packages.sprhgf recoveredValue341 = ((com.spire.presentation.packages.sprhm)(recoveredValue60)).spr_u215C_((com.spire.presentation.packages.sprhgf)(recoveredValue338));
                                       ((com.spire.presentation.packages.sprhgf)(recoveredValue339)).spr_u322D__u20DF__u222D_((com.spire.presentation.packages.sprhgf)(recoveredValue341));
                                       com.spire.presentation.packages.sprhhf recoveredValue342 = ((com.spire.presentation.packages.sprhgf)(recoveredValue339)).spr_u215C__u2021_();
                                       com.spire.presentation.packages.sprhhf recoveredValue343 = recoveredValue342;
                                       com.spire.presentation.packages.sprsgf recoveredValue344 = ((com.spire.presentation.packages.sprhgf)(recoveredValue335)).spr_u2541_((com.spire.presentation.packages.sprsgf)(recoveredValue249));
                                       com.spire.presentation.packages.sprsgf recoveredValue345 = recoveredValue344;
                                       com.spire.presentation.packages.sprsgf recoveredValue346 = ((com.spire.presentation.packages.sprhgf)(recoveredValue338)).spr_u2541_((com.spire.presentation.packages.sprsgf)(recoveredValue241));
                                       ((com.spire.presentation.packages.sprsgf)(recoveredValue345)).spr_u2555__u222D_((com.spire.presentation.packages.sprsgf)(recoveredValue346));
                                       com.spire.presentation.packages.sprsgf recoveredValue347 = ((com.spire.presentation.packages.sprhhf)(recoveredValue343)).spr_u201D_;
                                       com.spire.presentation.packages.sprsgf recoveredValue348 = ((com.spire.presentation.packages.sprsgf)(recoveredValue345)).spr_u2541_((com.spire.presentation.packages.sprsgf)(recoveredValue347));
                                       com.spire.presentation.packages.sprsgf recoveredValue349 = recoveredValue348;
                                       java.math.BigInteger recoveredValue350 = ((com.spire.presentation.packages.sprhhf)(recoveredValue343)).spr_u2031_;
                                       ((com.spire.presentation.packages.sprsgf)(recoveredValue349)).spr_u25CF__u2021_((java.math.BigInteger)(recoveredValue350));
                                       java.lang.Object recoveredValue351 = ((com.spire.presentation.packages.sprsgf)(recoveredValue249)).clone();
                                       com.spire.presentation.packages.sprsgf recoveredValue352 = (com.spire.presentation.packages.sprsgf)((java.lang.Object)(recoveredValue351));
                                       com.spire.presentation.packages.sprsgf recoveredValue353 = recoveredValue352;
                                       com.spire.presentation.packages.sprsgf recoveredValue354 = ((com.spire.presentation.packages.sprhm)(recoveredValue40)).spr_u2541_((com.spire.presentation.packages.sprsgf)(recoveredValue349));
                                       ((com.spire.presentation.packages.sprsgf)(recoveredValue353)).spr_u2595__u222E_((com.spire.presentation.packages.sprsgf)(recoveredValue354));
                                       java.lang.Object recoveredValue355 = ((com.spire.presentation.packages.sprsgf)(recoveredValue241)).clone();
                                       com.spire.presentation.packages.sprsgf recoveredValue356 = (com.spire.presentation.packages.sprsgf)((java.lang.Object)(recoveredValue355));
                                       com.spire.presentation.packages.sprsgf recoveredValue357 = recoveredValue356;
                                       com.spire.presentation.packages.sprsgf recoveredValue358 = ((com.spire.presentation.packages.sprhm)(recoveredValue60)).spr_u2541_((com.spire.presentation.packages.sprsgf)(recoveredValue349));
                                       ((com.spire.presentation.packages.sprsgf)(recoveredValue356)).spr_u2595__u222E_((com.spire.presentation.packages.sprsgf)(recoveredValue358));
                                       com.spire.presentation.packages.sprhgf recoveredValue360 = new com.spire.presentation.packages.sprhgf((com.spire.presentation.packages.sprsgf)(recoveredValue353));
                                       com.spire.presentation.packages.sprhgf recoveredValue361 = recoveredValue360;
                                       com.spire.presentation.packages.sprhgf recoveredValue363 = new com.spire.presentation.packages.sprhgf((com.spire.presentation.packages.sprsgf)(recoveredValue357));
                                       com.spire.presentation.packages.sprhgf recoveredValue364 = recoveredValue363;
                                       this.spr_u2590__u222E_((com.spire.presentation.packages.sprhgf)(recoveredValue42), (com.spire.presentation.packages.sprhgf)(recoveredValue62), (com.spire.presentation.packages.sprhgf)(recoveredValue361), (com.spire.presentation.packages.sprhgf)(recoveredValue364), (int)(recoveredValue2));
                                       java.lang.Object recoveredValue374;
                                       com.spire.presentation.packages.sprhgf recoveredValue375;
                                       com.spire.presentation.packages.sprhgf recoveredValue376;
                                       joinrecoveredValue365: {
                                 if (recoveredValue20 != 0) {
                                          java.lang.Object recoveredValue366 = recoveredValue60;
                                          com.spire.presentation.packages.sprhgf recoveredValue367 = ((com.spire.presentation.packages.sprhgf)(recoveredValue361)).spr_u222E__uFEFF__u2014_((com.spire.presentation.packages.sprhgf)(recoveredValue44), (int)(recoveredValue5));
                                          com.spire.presentation.packages.sprhgf recoveredValue368 = recoveredValue367;
                                          recoveredValue374 = (java.lang.Object)(recoveredValue366);
                                 recoveredValue375 = (com.spire.presentation.packages.sprhgf)(recoveredValue368);
                                 recoveredValue376 = (com.spire.presentation.packages.sprhgf)(recoveredValue367);
                                          break joinrecoveredValue365;
                                       } else {
                                          com.spire.presentation.packages.sprhgf recoveredValue370 = recoveredValue361;
                                          com.spire.presentation.packages.sprhgf recoveredValue371 = ((com.spire.presentation.packages.sprhm)(recoveredValue60)).spr_u222E__uFEFF__u2014_((com.spire.presentation.packages.sprhgf)(recoveredValue44), (int)(recoveredValue5));
                                          com.spire.presentation.packages.sprhgf recoveredValue372 = recoveredValue371;
                                          recoveredValue374 = (java.lang.Object)(recoveredValue370);
                                 recoveredValue375 = (com.spire.presentation.packages.sprhgf)(recoveredValue372);
                                 recoveredValue376 = (com.spire.presentation.packages.sprhgf)(recoveredValue371);
                                          break joinrecoveredValue365;
                                       }
                                       }
                                       ((com.spire.presentation.packages.sprhgf)(recoveredValue376)).spr_u2557__u2020_((int)(recoveredValue5));
                                       com.spire.presentation.packages.sprobf recoveredValue379 = new com.spire.presentation.packages.sprobf((com.spire.presentation.packages.sprhm)(recoveredValue40), (com.spire.presentation.packages.sprhm)(recoveredValue374), (com.spire.presentation.packages.sprhgf)(recoveredValue375), (com.spire.presentation.packages.sprhgf)(recoveredValue361), (com.spire.presentation.packages.sprhgf)(recoveredValue364), (com.spire.presentation.packages.sproaf)((((com.spire.presentation.packages.sprpff)(this)).spr_u2031_)));
                                       return (com.spire.presentation.packages.sprobf)(recoveredValue379);
                                    } else {
                                       int[] recoveredValue380 = ((com.spire.presentation.packages.sprhgf)(recoveredValue42)).spr_u201D_;
                                       int recoveredValue381 = (recoveredValue2 - recoveredValue330);
                                       int recoveredValue382 = recoveredValue380[recoveredValue381];
                                       recoveredValue322[recoveredValue330] = recoveredValue382;
                                       int[] recoveredValue383 = ((com.spire.presentation.packages.sprhgf)(recoveredValue62)).spr_u201D_;
                                       int recoveredValue384 = (recoveredValue2 - recoveredValue330);
                                       int recoveredValue385 = recoveredValue383[recoveredValue384];
                                       int recoveredValue386 = recoveredValue330 + (1);
                                       recoveredValue324[recoveredValue330] = recoveredValue385;
                                       int recoveredValue387 = (int)(recoveredValue386);
                                       int recoveredValue388 = (int)(recoveredValue386);
                                       recoveredValue330 = recoveredValue387;
                                       recoveredValue331 = recoveredValue388;
                                       continue looprecoveredValue332;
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
            com.spire.presentation.packages.sprrff recoveredValue389 = ((com.spire.presentation.packages.sprhgf)(recoveredValue42)).spr_u2326__u2020_((int)(recoveredValue23));
            java.math.BigInteger recoveredValue390 = ((com.spire.presentation.packages.sprhhf)(recoveredValue389)).spr_u2031_;
            java.math.BigInteger recoveredValue391 = java.math.BigInteger.ZERO;
            boolean recoveredValue392 = ((java.math.BigInteger)(recoveredValue390)).equals((java.lang.Object)(recoveredValue391));
            if ((recoveredValue392 ? 1 : 0) != 0) {
               continue looprecoveredValue27;
            } else {
               com.spire.presentation.packages.sprhgf recoveredValue393 = ((com.spire.presentation.packages.sprhgf)(recoveredValue42)).spr_u215A__u2021_((int)(recoveredValue5));
               com.spire.presentation.packages.sprhgf recoveredValue394 = recoveredValue393;
               if (recoveredValue393 == null) {
                  continue looprecoveredValue27;
               } else {
                  com.spire.presentation.packages.sprhhf recoveredValue395 = ((com.spire.presentation.packages.sprhgf)(recoveredValue42)).spr_u215C__u2021_();
                  com.spire.presentation.packages.sprhhf recoveredValue396 = recoveredValue395;
                  looprecoveredValue397: while (true) {
                     com.spire.presentation.packages.sproaf recoveredValue398 = ((com.spire.presentation.packages.sprpff)(this)).spr_u2031_;
                     int recoveredValue399 = ((com.spire.presentation.packages.sproaf)(recoveredValue398)).spr_u2026_;
                     java.lang.Object recoveredValue409;
                     joinrecoveredValue400: {
               if (recoveredValue399 != 0) {
                        int recoveredValue401 = (recoveredValue17 + 1);
                        java.security.SecureRandom recoveredValue402 = com.spire.presentation.packages.sprybl.spr_u21C6__uFEFF__u2014_();
                        com.spire.presentation.packages.spreye recoveredValue403 = com.spire.presentation.packages.spreye.spr_u2543__u2020_((int)(recoveredValue2), (int)(recoveredValue11), (int)(recoveredValue14), (int)(recoveredValue401), (int)(recoveredValue17), (java.security.SecureRandom)(recoveredValue402));
                        recoveredValue409 = (java.lang.Object)(recoveredValue403);
                        break joinrecoveredValue400;
                     } else {
                        int recoveredValue405 = (recoveredValue8 + 1);
                        java.security.SecureRandom recoveredValue406 = com.spire.presentation.packages.sprybl.spr_u21C6__uFEFF__u2014_();
                        com.spire.presentation.packages.sprchf recoveredValue407 = com.spire.presentation.packages.sprchf.spr_u2440__u2020_((int)(recoveredValue2), (int)(recoveredValue405), (int)(recoveredValue8), (java.security.SecureRandom)(recoveredValue406));
                        recoveredValue409 = (java.lang.Object)(recoveredValue407);
                        break joinrecoveredValue400;
                     }
                     }
                     java.lang.Object recoveredValue410 = recoveredValue409;
                     com.spire.presentation.packages.sprhgf recoveredValue411 = ((com.spire.presentation.packages.sprhm)(recoveredValue410)).spr_u2247_();
                     com.spire.presentation.packages.sprhgf recoveredValue412 = recoveredValue411;
                     if ((recoveredValue26 ? 1 : 0) == 0) {
                        com.spire.presentation.packages.sprhgf recoveredValue413 = ((com.spire.presentation.packages.sprhgf)(recoveredValue412)).spr_u215A__u2021_((int)(recoveredValue5));
                        if (recoveredValue413 == null) {
                           continue looprecoveredValue397;
                        } else {
                           com.spire.presentation.packages.sprhhf recoveredValue414 = ((com.spire.presentation.packages.sprhgf)(recoveredValue412)).spr_u215C__u2021_();
                           com.spire.presentation.packages.sprhhf recoveredValue415 = recoveredValue414;
                           java.math.BigInteger recoveredValue416 = ((com.spire.presentation.packages.sprhhf)(recoveredValue396)).spr_u2031_;
                           java.math.BigInteger recoveredValue417 = ((com.spire.presentation.packages.sprhhf)(recoveredValue415)).spr_u2031_;
                           com.spire.presentation.packages.sprxaf recoveredValue418 = com.spire.presentation.packages.sprxaf.spr_u250A__u2020_((java.math.BigInteger)(recoveredValue416), (java.math.BigInteger)(recoveredValue417));
                           com.spire.presentation.packages.sprxaf recoveredValue419 = recoveredValue418;
                           java.math.BigInteger recoveredValue420 = ((com.spire.presentation.packages.sprxaf)(recoveredValue418)).spr_u203C_;
                           java.math.BigInteger recoveredValue421 = java.math.BigInteger.ONE;
                           boolean recoveredValue422 = ((java.math.BigInteger)(recoveredValue420)).equals((java.lang.Object)(recoveredValue421));
                           if ((recoveredValue422 ? 1 : 0) == 0) {
                              continue looprecoveredValue397;
                           } else {
                              com.spire.presentation.packages.sprsgf recoveredValue423 = ((com.spire.presentation.packages.sprhhf)(recoveredValue396)).spr_u201D_;
                              java.lang.Object recoveredValue424 = ((com.spire.presentation.packages.sprsgf)(recoveredValue423)).clone();
                              com.spire.presentation.packages.sprsgf recoveredValue425 = (com.spire.presentation.packages.sprsgf)((java.lang.Object)(recoveredValue424));
                              com.spire.presentation.packages.sprsgf recoveredValue426 = recoveredValue425;
                              java.math.BigInteger recoveredValue427 = ((com.spire.presentation.packages.sprxaf)(recoveredValue419)).spr_u201D_;
                              long recoveredValue428 = (long)(recoveredValue5);
                              java.math.BigInteger recoveredValue429 = java.math.BigInteger.valueOf((long)(recoveredValue428));
                              java.math.BigInteger recoveredValue430 = ((java.math.BigInteger)(recoveredValue427)).multiply((java.math.BigInteger)(recoveredValue429));
                              ((com.spire.presentation.packages.sprsgf)(recoveredValue426)).spr_u232D__u2020_((java.math.BigInteger)(recoveredValue430));
                              com.spire.presentation.packages.sprsgf recoveredValue431 = ((com.spire.presentation.packages.sprhhf)(recoveredValue415)).spr_u201D_;
                              java.lang.Object recoveredValue432 = ((com.spire.presentation.packages.sprsgf)(recoveredValue431)).clone();
                              com.spire.presentation.packages.sprsgf recoveredValue433 = (com.spire.presentation.packages.sprsgf)((java.lang.Object)(recoveredValue432));
                              com.spire.presentation.packages.sprsgf recoveredValue434 = recoveredValue433;
                              java.math.BigInteger recoveredValue435 = ((com.spire.presentation.packages.sprxaf)(recoveredValue419)).spr_u2031_;
                              int recoveredValue436 = -(recoveredValue5);
                              long recoveredValue437 = (long)(recoveredValue436);
                              java.math.BigInteger recoveredValue438 = java.math.BigInteger.valueOf((long)(recoveredValue437));
                              java.math.BigInteger recoveredValue439 = ((java.math.BigInteger)(recoveredValue435)).multiply((java.math.BigInteger)(recoveredValue438));
                              ((com.spire.presentation.packages.sprsgf)(recoveredValue434)).spr_u232D__u2020_((java.math.BigInteger)(recoveredValue439));
                              com.spire.presentation.packages.sproaf recoveredValue440 = ((com.spire.presentation.packages.sprpff)(this)).spr_u2031_;
                              int recoveredValue441 = ((com.spire.presentation.packages.sproaf)(recoveredValue440)).spr_u2023_;
                              if (recoveredValue441 != 0) {
                                 int recoveredValue442 = 0;
                                 int recoveredValue443 = 1;
                                 int recoveredValue444 = (int)(recoveredValue442);
                                 int recoveredValue445 = (int)(recoveredValue443);
                                 int recoveredValue446 = (int)(1);
                                 looprecoveredValue447: while (true) {
                                    if (recoveredValue446 >= recoveredValue2) {
                                       com.spire.presentation.packages.sprsgf recoveredValue448 = ((com.spire.presentation.packages.sprhhf)(recoveredValue396)).spr_u201D_;
                                       java.math.BigDecimal recoveredValue451 = new java.math.BigDecimal((java.math.BigInteger)((((com.spire.presentation.packages.sprhhf)(recoveredValue396)).spr_u2031_)));
                                       int recoveredValue452 = ((com.spire.presentation.packages.sprsgf)(recoveredValue434)).spr_u2512__u2020_();
                                       int recoveredValue453 = (recoveredValue452 + 1);
                                       int recoveredValue454 = (recoveredValue453 + recoveredValue444);
                                       com.spire.presentation.packages.spraxe recoveredValue455 = ((com.spire.presentation.packages.sprsgf)(recoveredValue448)).spr_u2582__u2021_((java.math.BigDecimal)(recoveredValue451), (int)(recoveredValue454));
                                       com.spire.presentation.packages.spraxe recoveredValue456 = recoveredValue455;
                                       com.spire.presentation.packages.sprsgf recoveredValue457 = ((com.spire.presentation.packages.sprhhf)(recoveredValue415)).spr_u201D_;
                                       java.math.BigDecimal recoveredValue460 = new java.math.BigDecimal((java.math.BigInteger)((((com.spire.presentation.packages.sprhhf)(recoveredValue415)).spr_u2031_)));
                                       int recoveredValue461 = ((com.spire.presentation.packages.sprsgf)(recoveredValue426)).spr_u2512__u2020_();
                                       int recoveredValue462 = (recoveredValue461 + 1);
                                       int recoveredValue463 = (recoveredValue462 + recoveredValue444);
                                       com.spire.presentation.packages.spraxe recoveredValue464 = ((com.spire.presentation.packages.sprsgf)(recoveredValue457)).spr_u2582__u2021_((java.math.BigDecimal)(recoveredValue460), (int)(recoveredValue463));
                                       com.spire.presentation.packages.spraxe recoveredValue465 = recoveredValue464;
                                       com.spire.presentation.packages.spraxe recoveredValue466 = ((com.spire.presentation.packages.spraxe)(recoveredValue456)).spr_u2541_((com.spire.presentation.packages.sprsgf)(recoveredValue434));
                                       com.spire.presentation.packages.spraxe recoveredValue467 = recoveredValue466;
                                       com.spire.presentation.packages.spraxe recoveredValue468 = ((com.spire.presentation.packages.spraxe)(recoveredValue465)).spr_u2541_((com.spire.presentation.packages.sprsgf)(recoveredValue426));
                                       ((com.spire.presentation.packages.spraxe)(recoveredValue466)).spr_u2447__u222E_((com.spire.presentation.packages.spraxe)(recoveredValue468));
                                       ((com.spire.presentation.packages.spraxe)(recoveredValue466)).spr_u2505__u2020_();
                                       com.spire.presentation.packages.sprsgf recoveredValue469 = ((com.spire.presentation.packages.spraxe)(recoveredValue466)).spr_u2153__u2021_();
                                       com.spire.presentation.packages.sprsgf recoveredValue470 = recoveredValue469;
                                       java.lang.Object recoveredValue471 = ((com.spire.presentation.packages.sprsgf)(recoveredValue434)).clone();
                                       com.spire.presentation.packages.sprsgf recoveredValue472 = (com.spire.presentation.packages.sprsgf)((java.lang.Object)(recoveredValue471));
                                       com.spire.presentation.packages.sprsgf recoveredValue473 = recoveredValue472;
                                       com.spire.presentation.packages.sprsgf recoveredValue474 = ((com.spire.presentation.packages.sprhm)(recoveredValue40)).spr_u2541_((com.spire.presentation.packages.sprsgf)(recoveredValue470));
                                       ((com.spire.presentation.packages.sprsgf)(recoveredValue473)).spr_u2595__u222E_((com.spire.presentation.packages.sprsgf)(recoveredValue474));
                                       java.lang.Object recoveredValue475 = ((com.spire.presentation.packages.sprsgf)(recoveredValue426)).clone();
                                       com.spire.presentation.packages.sprsgf recoveredValue476 = (com.spire.presentation.packages.sprsgf)((java.lang.Object)(recoveredValue475));
                                       com.spire.presentation.packages.sprsgf recoveredValue477 = recoveredValue476;
                                       com.spire.presentation.packages.sprsgf recoveredValue478 = ((com.spire.presentation.packages.sprhm)(recoveredValue410)).spr_u2541_((com.spire.presentation.packages.sprsgf)(recoveredValue470));
                                       ((com.spire.presentation.packages.sprsgf)(recoveredValue476)).spr_u2595__u222E_((com.spire.presentation.packages.sprsgf)(recoveredValue478));
                                       com.spire.presentation.packages.sprhgf recoveredValue480 = new com.spire.presentation.packages.sprhgf((com.spire.presentation.packages.sprsgf)(recoveredValue473));
                                       com.spire.presentation.packages.sprhgf recoveredValue481 = recoveredValue480;
                                       com.spire.presentation.packages.sprhgf recoveredValue483 = new com.spire.presentation.packages.sprhgf((com.spire.presentation.packages.sprsgf)(recoveredValue477));
                                       com.spire.presentation.packages.sprhgf recoveredValue484 = recoveredValue483;
                                       this.spr_u2590__u222E_((com.spire.presentation.packages.sprhgf)(recoveredValue42), (com.spire.presentation.packages.sprhgf)(recoveredValue412), (com.spire.presentation.packages.sprhgf)(recoveredValue481), (com.spire.presentation.packages.sprhgf)(recoveredValue484), (int)(recoveredValue2));
                                       java.lang.Object recoveredValue494;
                                       com.spire.presentation.packages.sprhgf recoveredValue495;
                                       com.spire.presentation.packages.sprhgf recoveredValue496;
                                       joinrecoveredValue485: {
                                 if (recoveredValue20 != 0) {
                                          java.lang.Object recoveredValue486 = recoveredValue410;
                                          com.spire.presentation.packages.sprhgf recoveredValue487 = ((com.spire.presentation.packages.sprhgf)(recoveredValue481)).spr_u222E__uFEFF__u2014_((com.spire.presentation.packages.sprhgf)(recoveredValue394), (int)(recoveredValue5));
                                          com.spire.presentation.packages.sprhgf recoveredValue488 = recoveredValue487;
                                          recoveredValue494 = (java.lang.Object)(recoveredValue486);
                                 recoveredValue495 = (com.spire.presentation.packages.sprhgf)(recoveredValue488);
                                 recoveredValue496 = (com.spire.presentation.packages.sprhgf)(recoveredValue487);
                                          break joinrecoveredValue485;
                                       } else {
                                          com.spire.presentation.packages.sprhgf recoveredValue490 = recoveredValue481;
                                          com.spire.presentation.packages.sprhgf recoveredValue491 = ((com.spire.presentation.packages.sprhm)(recoveredValue410)).spr_u222E__uFEFF__u2014_((com.spire.presentation.packages.sprhgf)(recoveredValue394), (int)(recoveredValue5));
                                          com.spire.presentation.packages.sprhgf recoveredValue492 = recoveredValue491;
                                          recoveredValue494 = (java.lang.Object)(recoveredValue490);
                                 recoveredValue495 = (com.spire.presentation.packages.sprhgf)(recoveredValue492);
                                 recoveredValue496 = (com.spire.presentation.packages.sprhgf)(recoveredValue491);
                                          break joinrecoveredValue485;
                                       }
                                       }
                                       ((com.spire.presentation.packages.sprhgf)(recoveredValue496)).spr_u2557__u2020_((int)(recoveredValue5));
                                       com.spire.presentation.packages.sprobf recoveredValue499 = new com.spire.presentation.packages.sprobf((com.spire.presentation.packages.sprhm)(recoveredValue40), (com.spire.presentation.packages.sprhm)(recoveredValue494), (com.spire.presentation.packages.sprhgf)(recoveredValue495), (com.spire.presentation.packages.sprhgf)(recoveredValue481), (com.spire.presentation.packages.sprhgf)(recoveredValue484), (com.spire.presentation.packages.sproaf)((((com.spire.presentation.packages.sprpff)(this)).spr_u2031_)));
                                       return (com.spire.presentation.packages.sprobf)(recoveredValue499);
                                    } else {
                                       int recoveredValue500 = (recoveredValue445 * 10);
                                       int recoveredValue501 = recoveredValue444 + (1);
                                       int recoveredValue502 = recoveredValue500;
                                       int recoveredValue503 = (int)(recoveredValue501);
                                       int recoveredValue504 = (int)(recoveredValue502);
                                       int recoveredValue505 = (int)(recoveredValue500);
                                       recoveredValue444 = recoveredValue503;
                                       recoveredValue445 = recoveredValue504;
                                       recoveredValue446 = recoveredValue505;
                                       continue looprecoveredValue447;
                                    }
                                 }
                              } else {
                                 int[] recoveredValue506 = new int[recoveredValue2];
                                 int[] recoveredValue507 = recoveredValue506;
                                 int[] recoveredValue508 = new int[recoveredValue2];
                                 int[] recoveredValue509 = recoveredValue508;
                                 int[] recoveredValue510 = ((com.spire.presentation.packages.sprhgf)(recoveredValue42)).spr_u201D_;
                                 int recoveredValue511 = recoveredValue510[0];
                                 recoveredValue507[0] = recoveredValue511;
                                 int[] recoveredValue512 = ((com.spire.presentation.packages.sprhgf)(recoveredValue412)).spr_u201D_;
                                 int recoveredValue513 = recoveredValue512[0];
                                 recoveredValue509[0] = recoveredValue513;
                                 int recoveredValue514 = 1;
                                 int recoveredValue515 = (int)(recoveredValue514);
                                 int recoveredValue516 = (int)(1);
                                 looprecoveredValue517: while (true) {
                                    if (recoveredValue516 >= recoveredValue2) {
                                       com.spire.presentation.packages.sprhgf recoveredValue519 = new com.spire.presentation.packages.sprhgf((int[])(recoveredValue507));
                                       com.spire.presentation.packages.sprhgf recoveredValue520 = recoveredValue519;
                                       com.spire.presentation.packages.sprhgf recoveredValue522 = new com.spire.presentation.packages.sprhgf((int[])(recoveredValue509));
                                       com.spire.presentation.packages.sprhgf recoveredValue523 = recoveredValue522;
                                       com.spire.presentation.packages.sprhgf recoveredValue524 = ((com.spire.presentation.packages.sprhm)(recoveredValue40)).spr_u215C_((com.spire.presentation.packages.sprhgf)(recoveredValue520));
                                       com.spire.presentation.packages.sprhgf recoveredValue525 = recoveredValue524;
                                       com.spire.presentation.packages.sprhgf recoveredValue526 = ((com.spire.presentation.packages.sprhm)(recoveredValue410)).spr_u215C_((com.spire.presentation.packages.sprhgf)(recoveredValue523));
                                       ((com.spire.presentation.packages.sprhgf)(recoveredValue524)).spr_u322D__u20DF__u222D_((com.spire.presentation.packages.sprhgf)(recoveredValue526));
                                       com.spire.presentation.packages.sprhhf recoveredValue527 = ((com.spire.presentation.packages.sprhgf)(recoveredValue524)).spr_u215C__u2021_();
                                       com.spire.presentation.packages.sprhhf recoveredValue528 = recoveredValue527;
                                       com.spire.presentation.packages.sprsgf recoveredValue529 = ((com.spire.presentation.packages.sprhgf)(recoveredValue520)).spr_u2541_((com.spire.presentation.packages.sprsgf)(recoveredValue434));
                                       com.spire.presentation.packages.sprsgf recoveredValue530 = recoveredValue529;
                                       com.spire.presentation.packages.sprsgf recoveredValue531 = ((com.spire.presentation.packages.sprhgf)(recoveredValue523)).spr_u2541_((com.spire.presentation.packages.sprsgf)(recoveredValue426));
                                       ((com.spire.presentation.packages.sprsgf)(recoveredValue530)).spr_u2555__u222D_((com.spire.presentation.packages.sprsgf)(recoveredValue531));
                                       com.spire.presentation.packages.sprsgf recoveredValue532 = ((com.spire.presentation.packages.sprhhf)(recoveredValue528)).spr_u201D_;
                                       com.spire.presentation.packages.sprsgf recoveredValue533 = ((com.spire.presentation.packages.sprsgf)(recoveredValue530)).spr_u2541_((com.spire.presentation.packages.sprsgf)(recoveredValue532));
                                       com.spire.presentation.packages.sprsgf recoveredValue534 = recoveredValue533;
                                       java.math.BigInteger recoveredValue535 = ((com.spire.presentation.packages.sprhhf)(recoveredValue528)).spr_u2031_;
                                       ((com.spire.presentation.packages.sprsgf)(recoveredValue534)).spr_u25CF__u2021_((java.math.BigInteger)(recoveredValue535));
                                       java.lang.Object recoveredValue536 = ((com.spire.presentation.packages.sprsgf)(recoveredValue434)).clone();
                                       com.spire.presentation.packages.sprsgf recoveredValue537 = (com.spire.presentation.packages.sprsgf)((java.lang.Object)(recoveredValue536));
                                       com.spire.presentation.packages.sprsgf recoveredValue538 = recoveredValue537;
                                       com.spire.presentation.packages.sprsgf recoveredValue539 = ((com.spire.presentation.packages.sprhm)(recoveredValue40)).spr_u2541_((com.spire.presentation.packages.sprsgf)(recoveredValue534));
                                       ((com.spire.presentation.packages.sprsgf)(recoveredValue538)).spr_u2595__u222E_((com.spire.presentation.packages.sprsgf)(recoveredValue539));
                                       java.lang.Object recoveredValue540 = ((com.spire.presentation.packages.sprsgf)(recoveredValue426)).clone();
                                       com.spire.presentation.packages.sprsgf recoveredValue541 = (com.spire.presentation.packages.sprsgf)((java.lang.Object)(recoveredValue540));
                                       com.spire.presentation.packages.sprsgf recoveredValue542 = recoveredValue541;
                                       com.spire.presentation.packages.sprsgf recoveredValue543 = ((com.spire.presentation.packages.sprhm)(recoveredValue410)).spr_u2541_((com.spire.presentation.packages.sprsgf)(recoveredValue534));
                                       ((com.spire.presentation.packages.sprsgf)(recoveredValue541)).spr_u2595__u222E_((com.spire.presentation.packages.sprsgf)(recoveredValue543));
                                       com.spire.presentation.packages.sprhgf recoveredValue545 = new com.spire.presentation.packages.sprhgf((com.spire.presentation.packages.sprsgf)(recoveredValue538));
                                       com.spire.presentation.packages.sprhgf recoveredValue546 = recoveredValue545;
                                       com.spire.presentation.packages.sprhgf recoveredValue548 = new com.spire.presentation.packages.sprhgf((com.spire.presentation.packages.sprsgf)(recoveredValue542));
                                       com.spire.presentation.packages.sprhgf recoveredValue549 = recoveredValue548;
                                       this.spr_u2590__u222E_((com.spire.presentation.packages.sprhgf)(recoveredValue42), (com.spire.presentation.packages.sprhgf)(recoveredValue412), (com.spire.presentation.packages.sprhgf)(recoveredValue546), (com.spire.presentation.packages.sprhgf)(recoveredValue549), (int)(recoveredValue2));
                                       java.lang.Object recoveredValue559;
                                       com.spire.presentation.packages.sprhgf recoveredValue560;
                                       com.spire.presentation.packages.sprhgf recoveredValue561;
                                       joinrecoveredValue550: {
                                 if (recoveredValue20 != 0) {
                                          java.lang.Object recoveredValue551 = recoveredValue410;
                                          com.spire.presentation.packages.sprhgf recoveredValue552 = ((com.spire.presentation.packages.sprhgf)(recoveredValue546)).spr_u222E__uFEFF__u2014_((com.spire.presentation.packages.sprhgf)(recoveredValue394), (int)(recoveredValue5));
                                          com.spire.presentation.packages.sprhgf recoveredValue553 = recoveredValue552;
                                          recoveredValue559 = (java.lang.Object)(recoveredValue551);
                                 recoveredValue560 = (com.spire.presentation.packages.sprhgf)(recoveredValue553);
                                 recoveredValue561 = (com.spire.presentation.packages.sprhgf)(recoveredValue552);
                                          break joinrecoveredValue550;
                                       } else {
                                          com.spire.presentation.packages.sprhgf recoveredValue555 = recoveredValue546;
                                          com.spire.presentation.packages.sprhgf recoveredValue556 = ((com.spire.presentation.packages.sprhm)(recoveredValue410)).spr_u222E__uFEFF__u2014_((com.spire.presentation.packages.sprhgf)(recoveredValue394), (int)(recoveredValue5));
                                          com.spire.presentation.packages.sprhgf recoveredValue557 = recoveredValue556;
                                          recoveredValue559 = (java.lang.Object)(recoveredValue555);
                                 recoveredValue560 = (com.spire.presentation.packages.sprhgf)(recoveredValue557);
                                 recoveredValue561 = (com.spire.presentation.packages.sprhgf)(recoveredValue556);
                                          break joinrecoveredValue550;
                                       }
                                       }
                                       ((com.spire.presentation.packages.sprhgf)(recoveredValue561)).spr_u2557__u2020_((int)(recoveredValue5));
                                       com.spire.presentation.packages.sprobf recoveredValue564 = new com.spire.presentation.packages.sprobf((com.spire.presentation.packages.sprhm)(recoveredValue40), (com.spire.presentation.packages.sprhm)(recoveredValue559), (com.spire.presentation.packages.sprhgf)(recoveredValue560), (com.spire.presentation.packages.sprhgf)(recoveredValue546), (com.spire.presentation.packages.sprhgf)(recoveredValue549), (com.spire.presentation.packages.sproaf)((((com.spire.presentation.packages.sprpff)(this)).spr_u2031_)));
                                       return (com.spire.presentation.packages.sprobf)(recoveredValue564);
                                    } else {
                                       int[] recoveredValue565 = ((com.spire.presentation.packages.sprhgf)(recoveredValue42)).spr_u201D_;
                                       int recoveredValue566 = (recoveredValue2 - recoveredValue515);
                                       int recoveredValue567 = recoveredValue565[recoveredValue566];
                                       recoveredValue507[recoveredValue515] = recoveredValue567;
                                       int[] recoveredValue568 = ((com.spire.presentation.packages.sprhgf)(recoveredValue412)).spr_u201D_;
                                       int recoveredValue569 = (recoveredValue2 - recoveredValue515);
                                       int recoveredValue570 = recoveredValue568[recoveredValue569];
                                       int recoveredValue571 = recoveredValue515 + (1);
                                       recoveredValue509[recoveredValue515] = recoveredValue570;
                                       int recoveredValue572 = (int)(recoveredValue571);
                                       int recoveredValue573 = (int)(recoveredValue571);
                                       recoveredValue515 = recoveredValue572;
                                       recoveredValue516 = recoveredValue573;
                                       continue looprecoveredValue517;
                                    }
                                 }
                              }
                           }
                        }
                     } else {
                        com.spire.presentation.packages.sprrff recoveredValue574 = ((com.spire.presentation.packages.sprhgf)(recoveredValue412)).spr_u2326__u2020_((int)(recoveredValue23));
                        java.math.BigInteger recoveredValue575 = ((com.spire.presentation.packages.sprhhf)(recoveredValue574)).spr_u2031_;
                        java.math.BigInteger recoveredValue576 = java.math.BigInteger.ZERO;
                        boolean recoveredValue577 = ((java.math.BigInteger)(recoveredValue575)).equals((java.lang.Object)(recoveredValue576));
                        if ((recoveredValue577 ? 1 : 0) != 0) {
                           continue looprecoveredValue397;
                        } else {
                           com.spire.presentation.packages.sprhgf recoveredValue578 = ((com.spire.presentation.packages.sprhgf)(recoveredValue412)).spr_u215A__u2021_((int)(recoveredValue5));
                           if (recoveredValue578 == null) {
                              continue looprecoveredValue397;
                           } else {
                              com.spire.presentation.packages.sprhhf recoveredValue579 = ((com.spire.presentation.packages.sprhgf)(recoveredValue412)).spr_u215C__u2021_();
                              com.spire.presentation.packages.sprhhf recoveredValue580 = recoveredValue579;
                              java.math.BigInteger recoveredValue581 = ((com.spire.presentation.packages.sprhhf)(recoveredValue396)).spr_u2031_;
                              java.math.BigInteger recoveredValue582 = ((com.spire.presentation.packages.sprhhf)(recoveredValue580)).spr_u2031_;
                              com.spire.presentation.packages.sprxaf recoveredValue583 = com.spire.presentation.packages.sprxaf.spr_u250A__u2020_((java.math.BigInteger)(recoveredValue581), (java.math.BigInteger)(recoveredValue582));
                              com.spire.presentation.packages.sprxaf recoveredValue584 = recoveredValue583;
                              java.math.BigInteger recoveredValue585 = ((com.spire.presentation.packages.sprxaf)(recoveredValue583)).spr_u203C_;
                              java.math.BigInteger recoveredValue586 = java.math.BigInteger.ONE;
                              boolean recoveredValue587 = ((java.math.BigInteger)(recoveredValue585)).equals((java.lang.Object)(recoveredValue586));
                              if ((recoveredValue587 ? 1 : 0) == 0) {
                                 continue looprecoveredValue397;
                              } else {
                                 com.spire.presentation.packages.sprsgf recoveredValue588 = ((com.spire.presentation.packages.sprhhf)(recoveredValue396)).spr_u201D_;
                                 java.lang.Object recoveredValue589 = ((com.spire.presentation.packages.sprsgf)(recoveredValue588)).clone();
                                 com.spire.presentation.packages.sprsgf recoveredValue590 = (com.spire.presentation.packages.sprsgf)((java.lang.Object)(recoveredValue589));
                                 com.spire.presentation.packages.sprsgf recoveredValue591 = recoveredValue590;
                                 java.math.BigInteger recoveredValue592 = ((com.spire.presentation.packages.sprxaf)(recoveredValue584)).spr_u201D_;
                                 long recoveredValue593 = (long)(recoveredValue5);
                                 java.math.BigInteger recoveredValue594 = java.math.BigInteger.valueOf((long)(recoveredValue593));
                                 java.math.BigInteger recoveredValue595 = ((java.math.BigInteger)(recoveredValue592)).multiply((java.math.BigInteger)(recoveredValue594));
                                 ((com.spire.presentation.packages.sprsgf)(recoveredValue591)).spr_u232D__u2020_((java.math.BigInteger)(recoveredValue595));
                                 com.spire.presentation.packages.sprsgf recoveredValue596 = ((com.spire.presentation.packages.sprhhf)(recoveredValue580)).spr_u201D_;
                                 java.lang.Object recoveredValue597 = ((com.spire.presentation.packages.sprsgf)(recoveredValue596)).clone();
                                 com.spire.presentation.packages.sprsgf recoveredValue598 = (com.spire.presentation.packages.sprsgf)((java.lang.Object)(recoveredValue597));
                                 com.spire.presentation.packages.sprsgf recoveredValue599 = recoveredValue598;
                                 java.math.BigInteger recoveredValue600 = ((com.spire.presentation.packages.sprxaf)(recoveredValue584)).spr_u2031_;
                                 int recoveredValue601 = -(recoveredValue5);
                                 long recoveredValue602 = (long)(recoveredValue601);
                                 java.math.BigInteger recoveredValue603 = java.math.BigInteger.valueOf((long)(recoveredValue602));
                                 java.math.BigInteger recoveredValue604 = ((java.math.BigInteger)(recoveredValue600)).multiply((java.math.BigInteger)(recoveredValue603));
                                 ((com.spire.presentation.packages.sprsgf)(recoveredValue599)).spr_u232D__u2020_((java.math.BigInteger)(recoveredValue604));
                                 com.spire.presentation.packages.sproaf recoveredValue605 = ((com.spire.presentation.packages.sprpff)(this)).spr_u2031_;
                                 int recoveredValue606 = ((com.spire.presentation.packages.sproaf)(recoveredValue605)).spr_u2023_;
                                 if (recoveredValue606 != 0) {
                                    int recoveredValue607 = 0;
                                    int recoveredValue608 = 1;
                                    int recoveredValue609 = (int)(recoveredValue607);
                                    int recoveredValue610 = (int)(recoveredValue608);
                                    int recoveredValue611 = (int)(1);
                                    looprecoveredValue612: while (true) {
                                       if (recoveredValue611 >= recoveredValue2) {
                                          com.spire.presentation.packages.sprsgf recoveredValue613 = ((com.spire.presentation.packages.sprhhf)(recoveredValue396)).spr_u201D_;
                                          java.math.BigDecimal recoveredValue616 = new java.math.BigDecimal((java.math.BigInteger)((((com.spire.presentation.packages.sprhhf)(recoveredValue396)).spr_u2031_)));
                                          int recoveredValue617 = ((com.spire.presentation.packages.sprsgf)(recoveredValue599)).spr_u2512__u2020_();
                                          int recoveredValue618 = (recoveredValue617 + 1);
                                          int recoveredValue619 = (recoveredValue618 + recoveredValue609);
                                          com.spire.presentation.packages.spraxe recoveredValue620 = ((com.spire.presentation.packages.sprsgf)(recoveredValue613)).spr_u2582__u2021_((java.math.BigDecimal)(recoveredValue616), (int)(recoveredValue619));
                                          com.spire.presentation.packages.spraxe recoveredValue621 = recoveredValue620;
                                          com.spire.presentation.packages.sprsgf recoveredValue622 = ((com.spire.presentation.packages.sprhhf)(recoveredValue580)).spr_u201D_;
                                          java.math.BigDecimal recoveredValue625 = new java.math.BigDecimal((java.math.BigInteger)((((com.spire.presentation.packages.sprhhf)(recoveredValue580)).spr_u2031_)));
                                          int recoveredValue626 = ((com.spire.presentation.packages.sprsgf)(recoveredValue591)).spr_u2512__u2020_();
                                          int recoveredValue627 = (recoveredValue626 + 1);
                                          int recoveredValue628 = (recoveredValue627 + recoveredValue609);
                                          com.spire.presentation.packages.spraxe recoveredValue629 = ((com.spire.presentation.packages.sprsgf)(recoveredValue622)).spr_u2582__u2021_((java.math.BigDecimal)(recoveredValue625), (int)(recoveredValue628));
                                          com.spire.presentation.packages.spraxe recoveredValue630 = recoveredValue629;
                                          com.spire.presentation.packages.spraxe recoveredValue631 = ((com.spire.presentation.packages.spraxe)(recoveredValue621)).spr_u2541_((com.spire.presentation.packages.sprsgf)(recoveredValue599));
                                          com.spire.presentation.packages.spraxe recoveredValue632 = recoveredValue631;
                                          com.spire.presentation.packages.spraxe recoveredValue633 = ((com.spire.presentation.packages.spraxe)(recoveredValue630)).spr_u2541_((com.spire.presentation.packages.sprsgf)(recoveredValue591));
                                          ((com.spire.presentation.packages.spraxe)(recoveredValue631)).spr_u2447__u222E_((com.spire.presentation.packages.spraxe)(recoveredValue633));
                                          ((com.spire.presentation.packages.spraxe)(recoveredValue631)).spr_u2505__u2020_();
                                          com.spire.presentation.packages.sprsgf recoveredValue634 = ((com.spire.presentation.packages.spraxe)(recoveredValue631)).spr_u2153__u2021_();
                                          com.spire.presentation.packages.sprsgf recoveredValue635 = recoveredValue634;
                                          java.lang.Object recoveredValue636 = ((com.spire.presentation.packages.sprsgf)(recoveredValue599)).clone();
                                          com.spire.presentation.packages.sprsgf recoveredValue637 = (com.spire.presentation.packages.sprsgf)((java.lang.Object)(recoveredValue636));
                                          com.spire.presentation.packages.sprsgf recoveredValue638 = recoveredValue637;
                                          com.spire.presentation.packages.sprsgf recoveredValue639 = ((com.spire.presentation.packages.sprhm)(recoveredValue40)).spr_u2541_((com.spire.presentation.packages.sprsgf)(recoveredValue635));
                                          ((com.spire.presentation.packages.sprsgf)(recoveredValue638)).spr_u2595__u222E_((com.spire.presentation.packages.sprsgf)(recoveredValue639));
                                          java.lang.Object recoveredValue640 = ((com.spire.presentation.packages.sprsgf)(recoveredValue591)).clone();
                                          com.spire.presentation.packages.sprsgf recoveredValue641 = (com.spire.presentation.packages.sprsgf)((java.lang.Object)(recoveredValue640));
                                          com.spire.presentation.packages.sprsgf recoveredValue642 = recoveredValue641;
                                          com.spire.presentation.packages.sprsgf recoveredValue643 = ((com.spire.presentation.packages.sprhm)(recoveredValue410)).spr_u2541_((com.spire.presentation.packages.sprsgf)(recoveredValue635));
                                          ((com.spire.presentation.packages.sprsgf)(recoveredValue641)).spr_u2595__u222E_((com.spire.presentation.packages.sprsgf)(recoveredValue643));
                                          com.spire.presentation.packages.sprhgf recoveredValue645 = new com.spire.presentation.packages.sprhgf((com.spire.presentation.packages.sprsgf)(recoveredValue638));
                                          com.spire.presentation.packages.sprhgf recoveredValue646 = recoveredValue645;
                                          com.spire.presentation.packages.sprhgf recoveredValue648 = new com.spire.presentation.packages.sprhgf((com.spire.presentation.packages.sprsgf)(recoveredValue642));
                                          com.spire.presentation.packages.sprhgf recoveredValue649 = recoveredValue648;
                                          this.spr_u2590__u222E_((com.spire.presentation.packages.sprhgf)(recoveredValue42), (com.spire.presentation.packages.sprhgf)(recoveredValue412), (com.spire.presentation.packages.sprhgf)(recoveredValue646), (com.spire.presentation.packages.sprhgf)(recoveredValue649), (int)(recoveredValue2));
                                          java.lang.Object recoveredValue659;
                                          com.spire.presentation.packages.sprhgf recoveredValue660;
                                          com.spire.presentation.packages.sprhgf recoveredValue661;
                                          joinrecoveredValue650: {
                                    if (recoveredValue20 != 0) {
                                             java.lang.Object recoveredValue651 = recoveredValue410;
                                             com.spire.presentation.packages.sprhgf recoveredValue652 = ((com.spire.presentation.packages.sprhgf)(recoveredValue646)).spr_u222E__uFEFF__u2014_((com.spire.presentation.packages.sprhgf)(recoveredValue394), (int)(recoveredValue5));
                                             com.spire.presentation.packages.sprhgf recoveredValue653 = recoveredValue652;
                                             recoveredValue659 = (java.lang.Object)(recoveredValue651);
                                    recoveredValue660 = (com.spire.presentation.packages.sprhgf)(recoveredValue653);
                                    recoveredValue661 = (com.spire.presentation.packages.sprhgf)(recoveredValue652);
                                             break joinrecoveredValue650;
                                          } else {
                                             com.spire.presentation.packages.sprhgf recoveredValue655 = recoveredValue646;
                                             com.spire.presentation.packages.sprhgf recoveredValue656 = ((com.spire.presentation.packages.sprhm)(recoveredValue410)).spr_u222E__uFEFF__u2014_((com.spire.presentation.packages.sprhgf)(recoveredValue394), (int)(recoveredValue5));
                                             com.spire.presentation.packages.sprhgf recoveredValue657 = recoveredValue656;
                                             recoveredValue659 = (java.lang.Object)(recoveredValue655);
                                    recoveredValue660 = (com.spire.presentation.packages.sprhgf)(recoveredValue657);
                                    recoveredValue661 = (com.spire.presentation.packages.sprhgf)(recoveredValue656);
                                             break joinrecoveredValue650;
                                          }
                                          }
                                          ((com.spire.presentation.packages.sprhgf)(recoveredValue661)).spr_u2557__u2020_((int)(recoveredValue5));
                                          com.spire.presentation.packages.sprobf recoveredValue664 = new com.spire.presentation.packages.sprobf((com.spire.presentation.packages.sprhm)(recoveredValue40), (com.spire.presentation.packages.sprhm)(recoveredValue659), (com.spire.presentation.packages.sprhgf)(recoveredValue660), (com.spire.presentation.packages.sprhgf)(recoveredValue646), (com.spire.presentation.packages.sprhgf)(recoveredValue649), (com.spire.presentation.packages.sproaf)((((com.spire.presentation.packages.sprpff)(this)).spr_u2031_)));
                                          return (com.spire.presentation.packages.sprobf)(recoveredValue664);
                                       } else {
                                          int recoveredValue665 = (recoveredValue610 * 10);
                                          int recoveredValue666 = recoveredValue609 + (1);
                                          int recoveredValue667 = recoveredValue665;
                                          int recoveredValue668 = (int)(recoveredValue666);
                                          int recoveredValue669 = (int)(recoveredValue667);
                                          int recoveredValue670 = (int)(recoveredValue665);
                                          recoveredValue609 = recoveredValue668;
                                          recoveredValue610 = recoveredValue669;
                                          recoveredValue611 = recoveredValue670;
                                          continue looprecoveredValue612;
                                       }
                                    }
                                 } else {
                                    int[] recoveredValue671 = new int[recoveredValue2];
                                    int[] recoveredValue672 = recoveredValue671;
                                    int[] recoveredValue673 = new int[recoveredValue2];
                                    int[] recoveredValue674 = recoveredValue673;
                                    int[] recoveredValue675 = ((com.spire.presentation.packages.sprhgf)(recoveredValue42)).spr_u201D_;
                                    int recoveredValue676 = recoveredValue675[0];
                                    recoveredValue672[0] = recoveredValue676;
                                    int[] recoveredValue677 = ((com.spire.presentation.packages.sprhgf)(recoveredValue412)).spr_u201D_;
                                    int recoveredValue678 = recoveredValue677[0];
                                    recoveredValue674[0] = recoveredValue678;
                                    int recoveredValue679 = 1;
                                    int recoveredValue680 = (int)(recoveredValue679);
                                    int recoveredValue681 = (int)(1);
                                    looprecoveredValue682: while (true) {
                                       if (recoveredValue681 >= recoveredValue2) {
                                          com.spire.presentation.packages.sprhgf recoveredValue684 = new com.spire.presentation.packages.sprhgf((int[])(recoveredValue672));
                                          com.spire.presentation.packages.sprhgf recoveredValue685 = recoveredValue684;
                                          com.spire.presentation.packages.sprhgf recoveredValue687 = new com.spire.presentation.packages.sprhgf((int[])(recoveredValue674));
                                          com.spire.presentation.packages.sprhgf recoveredValue688 = recoveredValue687;
                                          com.spire.presentation.packages.sprhgf recoveredValue689 = ((com.spire.presentation.packages.sprhm)(recoveredValue40)).spr_u215C_((com.spire.presentation.packages.sprhgf)(recoveredValue685));
                                          com.spire.presentation.packages.sprhgf recoveredValue690 = recoveredValue689;
                                          com.spire.presentation.packages.sprhgf recoveredValue691 = ((com.spire.presentation.packages.sprhm)(recoveredValue410)).spr_u215C_((com.spire.presentation.packages.sprhgf)(recoveredValue688));
                                          ((com.spire.presentation.packages.sprhgf)(recoveredValue689)).spr_u322D__u20DF__u222D_((com.spire.presentation.packages.sprhgf)(recoveredValue691));
                                          com.spire.presentation.packages.sprhhf recoveredValue692 = ((com.spire.presentation.packages.sprhgf)(recoveredValue689)).spr_u215C__u2021_();
                                          com.spire.presentation.packages.sprhhf recoveredValue693 = recoveredValue692;
                                          com.spire.presentation.packages.sprsgf recoveredValue694 = ((com.spire.presentation.packages.sprhgf)(recoveredValue685)).spr_u2541_((com.spire.presentation.packages.sprsgf)(recoveredValue599));
                                          com.spire.presentation.packages.sprsgf recoveredValue695 = recoveredValue694;
                                          com.spire.presentation.packages.sprsgf recoveredValue696 = ((com.spire.presentation.packages.sprhgf)(recoveredValue688)).spr_u2541_((com.spire.presentation.packages.sprsgf)(recoveredValue591));
                                          ((com.spire.presentation.packages.sprsgf)(recoveredValue695)).spr_u2555__u222D_((com.spire.presentation.packages.sprsgf)(recoveredValue696));
                                          com.spire.presentation.packages.sprsgf recoveredValue697 = ((com.spire.presentation.packages.sprhhf)(recoveredValue693)).spr_u201D_;
                                          com.spire.presentation.packages.sprsgf recoveredValue698 = ((com.spire.presentation.packages.sprsgf)(recoveredValue695)).spr_u2541_((com.spire.presentation.packages.sprsgf)(recoveredValue697));
                                          com.spire.presentation.packages.sprsgf recoveredValue699 = recoveredValue698;
                                          java.math.BigInteger recoveredValue700 = ((com.spire.presentation.packages.sprhhf)(recoveredValue693)).spr_u2031_;
                                          ((com.spire.presentation.packages.sprsgf)(recoveredValue699)).spr_u25CF__u2021_((java.math.BigInteger)(recoveredValue700));
                                          java.lang.Object recoveredValue701 = ((com.spire.presentation.packages.sprsgf)(recoveredValue599)).clone();
                                          com.spire.presentation.packages.sprsgf recoveredValue702 = (com.spire.presentation.packages.sprsgf)((java.lang.Object)(recoveredValue701));
                                          com.spire.presentation.packages.sprsgf recoveredValue703 = recoveredValue702;
                                          com.spire.presentation.packages.sprsgf recoveredValue704 = ((com.spire.presentation.packages.sprhm)(recoveredValue40)).spr_u2541_((com.spire.presentation.packages.sprsgf)(recoveredValue699));
                                          ((com.spire.presentation.packages.sprsgf)(recoveredValue703)).spr_u2595__u222E_((com.spire.presentation.packages.sprsgf)(recoveredValue704));
                                          java.lang.Object recoveredValue705 = ((com.spire.presentation.packages.sprsgf)(recoveredValue591)).clone();
                                          com.spire.presentation.packages.sprsgf recoveredValue706 = (com.spire.presentation.packages.sprsgf)((java.lang.Object)(recoveredValue705));
                                          com.spire.presentation.packages.sprsgf recoveredValue707 = recoveredValue706;
                                          com.spire.presentation.packages.sprsgf recoveredValue708 = ((com.spire.presentation.packages.sprhm)(recoveredValue410)).spr_u2541_((com.spire.presentation.packages.sprsgf)(recoveredValue699));
                                          ((com.spire.presentation.packages.sprsgf)(recoveredValue706)).spr_u2595__u222E_((com.spire.presentation.packages.sprsgf)(recoveredValue708));
                                          com.spire.presentation.packages.sprhgf recoveredValue710 = new com.spire.presentation.packages.sprhgf((com.spire.presentation.packages.sprsgf)(recoveredValue703));
                                          com.spire.presentation.packages.sprhgf recoveredValue711 = recoveredValue710;
                                          com.spire.presentation.packages.sprhgf recoveredValue713 = new com.spire.presentation.packages.sprhgf((com.spire.presentation.packages.sprsgf)(recoveredValue707));
                                          com.spire.presentation.packages.sprhgf recoveredValue714 = recoveredValue713;
                                          this.spr_u2590__u222E_((com.spire.presentation.packages.sprhgf)(recoveredValue42), (com.spire.presentation.packages.sprhgf)(recoveredValue412), (com.spire.presentation.packages.sprhgf)(recoveredValue711), (com.spire.presentation.packages.sprhgf)(recoveredValue714), (int)(recoveredValue2));
                                          java.lang.Object recoveredValue724;
                                          com.spire.presentation.packages.sprhgf recoveredValue725;
                                          com.spire.presentation.packages.sprhgf recoveredValue726;
                                          joinrecoveredValue715: {
                                    if (recoveredValue20 != 0) {
                                             java.lang.Object recoveredValue716 = recoveredValue410;
                                             com.spire.presentation.packages.sprhgf recoveredValue717 = ((com.spire.presentation.packages.sprhgf)(recoveredValue711)).spr_u222E__uFEFF__u2014_((com.spire.presentation.packages.sprhgf)(recoveredValue394), (int)(recoveredValue5));
                                             com.spire.presentation.packages.sprhgf recoveredValue718 = recoveredValue717;
                                             recoveredValue724 = (java.lang.Object)(recoveredValue716);
                                    recoveredValue725 = (com.spire.presentation.packages.sprhgf)(recoveredValue718);
                                    recoveredValue726 = (com.spire.presentation.packages.sprhgf)(recoveredValue717);
                                             break joinrecoveredValue715;
                                          } else {
                                             com.spire.presentation.packages.sprhgf recoveredValue720 = recoveredValue711;
                                             com.spire.presentation.packages.sprhgf recoveredValue721 = ((com.spire.presentation.packages.sprhm)(recoveredValue410)).spr_u222E__uFEFF__u2014_((com.spire.presentation.packages.sprhgf)(recoveredValue394), (int)(recoveredValue5));
                                             com.spire.presentation.packages.sprhgf recoveredValue722 = recoveredValue721;
                                             recoveredValue724 = (java.lang.Object)(recoveredValue720);
                                    recoveredValue725 = (com.spire.presentation.packages.sprhgf)(recoveredValue722);
                                    recoveredValue726 = (com.spire.presentation.packages.sprhgf)(recoveredValue721);
                                             break joinrecoveredValue715;
                                          }
                                          }
                                          ((com.spire.presentation.packages.sprhgf)(recoveredValue726)).spr_u2557__u2020_((int)(recoveredValue5));
                                          com.spire.presentation.packages.sprobf recoveredValue729 = new com.spire.presentation.packages.sprobf((com.spire.presentation.packages.sprhm)(recoveredValue40), (com.spire.presentation.packages.sprhm)(recoveredValue724), (com.spire.presentation.packages.sprhgf)(recoveredValue725), (com.spire.presentation.packages.sprhgf)(recoveredValue711), (com.spire.presentation.packages.sprhgf)(recoveredValue714), (com.spire.presentation.packages.sproaf)((((com.spire.presentation.packages.sprpff)(this)).spr_u2031_)));
                                          return (com.spire.presentation.packages.sprobf)(recoveredValue729);
                                       } else {
                                          int[] recoveredValue730 = ((com.spire.presentation.packages.sprhgf)(recoveredValue42)).spr_u201D_;
                                          int recoveredValue731 = (recoveredValue2 - recoveredValue680);
                                          int recoveredValue732 = recoveredValue730[recoveredValue731];
                                          recoveredValue672[recoveredValue680] = recoveredValue732;
                                          int[] recoveredValue733 = ((com.spire.presentation.packages.sprhgf)(recoveredValue412)).spr_u201D_;
                                          int recoveredValue734 = (recoveredValue2 - recoveredValue680);
                                          int recoveredValue735 = recoveredValue733[recoveredValue734];
                                          int recoveredValue736 = recoveredValue680 + (1);
                                          recoveredValue674[recoveredValue680] = recoveredValue735;
                                          int recoveredValue737 = (int)(recoveredValue736);
                                          int recoveredValue738 = (int)(recoveredValue736);
                                          recoveredValue680 = recoveredValue737;
                                          recoveredValue681 = recoveredValue738;
                                          continue looprecoveredValue682;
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

   private void spr_u2590__u222E_(com.spire.presentation.packages.sprhgf arg0, com.spire.presentation.packages.sprhgf arg1, com.spire.presentation.packages.sprhgf arg2, com.spire.presentation.packages.sprhgf arg3, int arg4) {
      int recoveredValue0 = 0;
      int recoveredValue1 = 0;
      int recoveredValue2 = (int)(recoveredValue0);
      int recoveredValue3 = (int)(recoveredValue1);
      int recoveredValue4 = (int)(0);
      looprecoveredValue5: while (true) {
         if (recoveredValue4 >= arg4) {
            int recoveredValue6 = recoveredValue2 + (-4);
            java.lang.Object recoveredValue7 = ((com.spire.presentation.packages.sprhgf)(arg0)).clone();
            com.spire.presentation.packages.sprhgf recoveredValue8 = (com.spire.presentation.packages.sprhgf)((java.lang.Object)(recoveredValue7));
            com.spire.presentation.packages.sprhgf recoveredValue9 = recoveredValue8;
            java.lang.Object recoveredValue10 = ((com.spire.presentation.packages.sprhgf)(arg1)).clone();
            com.spire.presentation.packages.sprhgf recoveredValue11 = (com.spire.presentation.packages.sprhgf)((java.lang.Object)(recoveredValue10));
            com.spire.presentation.packages.sprhgf recoveredValue12 = recoveredValue11;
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
                           int recoveredValue26 = ((com.spire.presentation.packages.sprhgf)(arg2)).spr_u257F__u2020_();
                           int recoveredValue27 = ((com.spire.presentation.packages.sprhgf)(arg3)).spr_u257F__u2020_();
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
                                 ((com.spire.presentation.packages.sprhgf)(arg2)).spr_u322D__u20DF__u222D_((com.spire.presentation.packages.sprhgf)(recoveredValue9));
                                 ((com.spire.presentation.packages.sprhgf)(arg3)).spr_u322D__u20DF__u222D_((com.spire.presentation.packages.sprhgf)(recoveredValue12));
                                 int recoveredValue37 = 0;
                                 recoveredValue42 = (int)(recoveredValue37);
                     recoveredValue43 = (int)(recoveredValue36);
                                 break joinrecoveredValue33;
                              }
                           } else {
                              int recoveredValue39 = recoveredValue17 + (1);
                              ((com.spire.presentation.packages.sprhgf)(arg2)).spr_u2591__u222E_((com.spire.presentation.packages.sprhgf)(recoveredValue9));
                              ((com.spire.presentation.packages.sprhgf)(arg3)).spr_u2591__u222E_((com.spire.presentation.packages.sprhgf)(recoveredValue12));
                              int recoveredValue40 = 0;
                              recoveredValue42 = (int)(recoveredValue40);
                     recoveredValue43 = (int)(recoveredValue39);
                              break joinrecoveredValue33;
                           }
                           }
                           int recoveredValue44 = recoveredValue42 + (1);
                           ((com.spire.presentation.packages.sprhgf)(recoveredValue9)).spr_u06E9__u2020_();
                           ((com.spire.presentation.packages.sprhgf)(recoveredValue12)).spr_u06E9__u2020_();
                           int recoveredValue45 = (int)(recoveredValue44);
                           int recoveredValue46 = (int)(recoveredValue43);
                           int recoveredValue47 = (int)(recoveredValue43);
                           recoveredValue16 = recoveredValue45;
                           recoveredValue17 = recoveredValue46;
                           recoveredValue18 = recoveredValue47;
                           continue looprecoveredValue19;
                        } else {
                           int[] recoveredValue48 = ((com.spire.presentation.packages.sprhgf)(arg2)).spr_u201D_;
                           int recoveredValue49 = recoveredValue48[recoveredValue23];
                           int[] recoveredValue50 = ((com.spire.presentation.packages.sprhgf)(arg0)).spr_u201D_;
                           int recoveredValue51 = recoveredValue50[recoveredValue23];
                           int recoveredValue52 = (recoveredValue49 * recoveredValue51);
                           int recoveredValue53 = recoveredValue52;
                           int[] recoveredValue54 = ((com.spire.presentation.packages.sprhgf)(arg3)).spr_u201D_;
                           int recoveredValue55 = recoveredValue54[recoveredValue23];
                           int[] recoveredValue56 = ((com.spire.presentation.packages.sprhgf)(arg1)).spr_u201D_;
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
            int[] recoveredValue71 = ((com.spire.presentation.packages.sprhgf)(arg0)).spr_u201D_;
            int recoveredValue72 = recoveredValue71[recoveredValue3];
            int[] recoveredValue73 = ((com.spire.presentation.packages.sprhgf)(arg0)).spr_u201D_;
            int recoveredValue74 = recoveredValue73[recoveredValue3];
            int recoveredValue75 = (recoveredValue72 * recoveredValue74);
            int[] recoveredValue76 = ((com.spire.presentation.packages.sprhgf)(arg1)).spr_u201D_;
            int recoveredValue77 = recoveredValue76[recoveredValue3];
            int[] recoveredValue78 = ((com.spire.presentation.packages.sprhgf)(arg1)).spr_u201D_;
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
