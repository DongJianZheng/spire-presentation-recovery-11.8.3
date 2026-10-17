package com.spire.presentation.packages;

public final class sprkbs {
   private spracs[] spr_u2026_;
   private int spr_u203C_;
   private sprwur[] spr_u201D_;
   private sprlds spr_u2031_;

   public sprwur[] spr_u3180__u2544_/* $VF was: sprㆀ╄ */() {
      return this.spr_u201D_;
   }

   public boolean spr_u222D__u2547_/* $VF was: spr∭╇ */(spracs spracs, double[] adouble) {
      double a = spracs.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - this.spr_u2589__u2546_/* $VF was: spr▉╆ */().spr_u2031__u2546_/* $VF was: spr‱╆ */();
      double ax = spracs.spr_u3181_() - this.spr_u2589__u2546_/* $VF was: spr▉╆ */().spr_u2523__u2546_/* $VF was: spr┣╆ */();
      adouble[0] = Math.abs(a * a + ax * ax - this.spr_u2589__u2546_/* $VF was: spr▉╆ */().spr_u2533__u2546_/* $VF was: spr┳╆ */());
      return a * a + ax * ax < this.spr_u2589__u2546_/* $VF was: spr▉╆ */().spr_u2533__u2546_/* $VF was: spr┳╆ */();
   }

   public sprwur spr_u25A6__u2546_/* $VF was: spr▦╆ */(spracs spracs) {
      int a;
      int j = a = 0;

      while (true) {
         if (j >= 3) {
            break;
         }

         if (this.spr_u252D__u2544_/* $VF was: spr┭╄ */()[a] == spracs) {
            break;
         }

         j = ++a;
      }

      return this.spr_u3180__u2544_/* $VF was: sprㆀ╄ */()[(a + 1) % 3];
   }

   public sprfcs[] spr_u2510__u2546_/* $VF was: spr┐╆ */() {
      sprfcs[] asprfcs1 = new sprfcs[3];
      boolean flag = true;
      sprfcs[] a = asprfcs1;
      a[0] = this.spr_u2026_[0].spr_u00AE__u2547_/* $VF was: spr®╇ */();
      a[1] = this.spr_u2026_[1].spr_u00AE__u2547_/* $VF was: spr®╇ */();
      a[2] = this.spr_u2026_[2].spr_u00AE__u2547_/* $VF was: spr®╇ */();
      return a;
   }

      public sprkbs(com.spire.presentation.packages.spracs arg0, com.spire.presentation.packages.spracs arg1, com.spire.presentation.packages.spracs arg2, com.spire.presentation.packages.sprwur arg3, com.spire.presentation.packages.sprwur arg4, com.spire.presentation.packages.sprwur arg5) {
      super();
      com.spire.presentation.packages.spracs[] recoveredValue0 = new com.spire.presentation.packages.spracs[3];
      this.spr_u2026_ = recoveredValue0;
      double recoveredValue1 = ((com.spire.presentation.packages.spracs)(arg0)).spr_u2546__uFEFF__u2014_();
      double recoveredValue2 = ((com.spire.presentation.packages.spracs)(arg2)).spr_u2546__uFEFF__u2014_();
      double recoveredValue3 = (recoveredValue1 - recoveredValue2);
      double recoveredValue4 = ((com.spire.presentation.packages.spracs)(arg1)).spr_u3181_();
      double recoveredValue5 = ((com.spire.presentation.packages.spracs)(arg2)).spr_u3181_();
      double recoveredValue6 = (recoveredValue4 - recoveredValue5);
      double recoveredValue7 = (recoveredValue3 * recoveredValue6);
      double recoveredValue8 = ((com.spire.presentation.packages.spracs)(arg1)).spr_u2546__uFEFF__u2014_();
      double recoveredValue9 = ((com.spire.presentation.packages.spracs)(arg2)).spr_u2546__uFEFF__u2014_();
      double recoveredValue10 = (recoveredValue8 - recoveredValue9);
      double recoveredValue11 = ((com.spire.presentation.packages.spracs)(arg0)).spr_u3181_();
      double recoveredValue12 = ((com.spire.presentation.packages.spracs)(arg2)).spr_u3181_();
      double recoveredValue13 = (recoveredValue11 - recoveredValue12);
      double recoveredValue14 = (recoveredValue10 * recoveredValue13);
      double recoveredValue15 = (recoveredValue7 - recoveredValue14);
      int recoveredValue16 = (recoveredValue15 < 0.0D ? -1 : recoveredValue15 == 0.0D ? 0 : 1);
      joinrecoveredValue17: {
if (recoveredValue16 >= 0) {
         com.spire.presentation.packages.spracs[] recoveredValue18 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u252D__u2544_();
         ((java.lang.Object[])(recoveredValue18))[0] = arg0;
         com.spire.presentation.packages.spracs[] recoveredValue19 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u252D__u2544_();
         ((java.lang.Object[])(recoveredValue19))[1] = arg2;
         com.spire.presentation.packages.spracs[] recoveredValue20 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u252D__u2544_();
         ((java.lang.Object[])(recoveredValue20))[2] = arg1;
         
         break joinrecoveredValue17;
      } else {
         com.spire.presentation.packages.spracs[] recoveredValue22 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u252D__u2544_();
         ((java.lang.Object[])(recoveredValue22))[0] = arg0;
         com.spire.presentation.packages.spracs[] recoveredValue23 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u252D__u2544_();
         ((java.lang.Object[])(recoveredValue23))[1] = arg1;
         com.spire.presentation.packages.spracs[] recoveredValue24 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u252D__u2544_();
         ((java.lang.Object[])(recoveredValue24))[2] = arg2;
         
         break joinrecoveredValue17;
      }
      }
      int recoveredValue26 = 0;
      int recoveredValue27 = (int)(recoveredValue26);
      int recoveredValue28 = (int)(0);
      looprecoveredValue29: while (true) {
         if (recoveredValue28 >= 3) {
            com.spire.presentation.packages.sprwur[] recoveredValue30 = new com.spire.presentation.packages.sprwur[3];
            this.spr_u201D_ = recoveredValue30;
            com.spire.presentation.packages.sprwur[] recoveredValue31 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
            ((java.lang.Object[])(recoveredValue31))[0] = arg3;
            com.spire.presentation.packages.sprwur[] recoveredValue32 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
            ((java.lang.Object[])(recoveredValue32))[1] = arg4;
            com.spire.presentation.packages.sprwur[] recoveredValue33 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
            ((java.lang.Object[])(recoveredValue33))[2] = arg5;
            int recoveredValue34 = 0;
            int recoveredValue35 = (int)(recoveredValue34);
            int recoveredValue36 = (int)(0);
            looprecoveredValue37: while (true) {
               if (recoveredValue36 >= 3) {
                  int recoveredValue38 = 1;
                  int recoveredValue39 = (int)(recoveredValue38);
                  int recoveredValue40 = (int)(1);
                  looprecoveredValue41: while (true) {
                     if (recoveredValue40 >= 3) {
                        com.spire.presentation.packages.spracs[] recoveredValue42 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u252D__u2544_();
                        com.spire.presentation.packages.spracs recoveredValue43 = recoveredValue42[1];
                        com.spire.presentation.packages.sprwur[] recoveredValue44 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                        com.spire.presentation.packages.sprwur recoveredValue45 = recoveredValue44[1];
                        com.spire.presentation.packages.spracs[] recoveredValue46 = ((com.spire.presentation.packages.sprwur)(recoveredValue45)).spr_u252D__u2544_();
                        com.spire.presentation.packages.spracs recoveredValue47 = recoveredValue46[0];
                        joinrecoveredValue48: {
                  if (((java.lang.Object)(recoveredValue43)) != ((java.lang.Object)(recoveredValue47))) {
                           com.spire.presentation.packages.spracs[] recoveredValue49 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u252D__u2544_();
                           com.spire.presentation.packages.spracs recoveredValue50 = recoveredValue49[1];
                           com.spire.presentation.packages.sprwur[] recoveredValue51 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                           com.spire.presentation.packages.sprwur recoveredValue52 = recoveredValue51[1];
                           com.spire.presentation.packages.spracs[] recoveredValue53 = ((com.spire.presentation.packages.sprwur)(recoveredValue52)).spr_u252D__u2544_();
                           com.spire.presentation.packages.spracs recoveredValue54 = recoveredValue53[1];
                           if (((java.lang.Object)(recoveredValue50)) != ((java.lang.Object)(recoveredValue54))) {
                              com.spire.presentation.packages.sprwur[] recoveredValue55 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                              com.spire.presentation.packages.sprwur recoveredValue56 = recoveredValue55[1];
                              com.spire.presentation.packages.sprwur recoveredValue57 = recoveredValue56;
                              com.spire.presentation.packages.sprwur[] recoveredValue58 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                              com.spire.presentation.packages.sprwur[] recoveredValue59 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                              com.spire.presentation.packages.sprwur recoveredValue60 = recoveredValue59[2];
                              ((java.lang.Object[])(recoveredValue58))[1] = recoveredValue60;
                              com.spire.presentation.packages.sprwur[] recoveredValue61 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                              ((java.lang.Object[])(recoveredValue61))[2] = recoveredValue57;
                              
                              break joinrecoveredValue48;
                           } else {
                              com.spire.presentation.packages.spracs[] recoveredValue63 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u252D__u2544_();
                              com.spire.presentation.packages.spracs recoveredValue64 = recoveredValue63[2];
                              com.spire.presentation.packages.sprwur[] recoveredValue65 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                              com.spire.presentation.packages.sprwur recoveredValue66 = recoveredValue65[1];
                              com.spire.presentation.packages.spracs[] recoveredValue67 = ((com.spire.presentation.packages.sprwur)(recoveredValue66)).spr_u252D__u2544_();
                              com.spire.presentation.packages.spracs recoveredValue68 = recoveredValue67[0];
                              if (((java.lang.Object)(recoveredValue64)) == ((java.lang.Object)(recoveredValue68))) {
                                 
                                 break joinrecoveredValue48;
                              } else {
                                 com.spire.presentation.packages.sprwur[] recoveredValue70 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                                 com.spire.presentation.packages.sprwur recoveredValue71 = recoveredValue70[1];
                                 com.spire.presentation.packages.sprwur recoveredValue72 = recoveredValue71;
                                 com.spire.presentation.packages.sprwur[] recoveredValue73 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                                 com.spire.presentation.packages.sprwur[] recoveredValue74 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                                 com.spire.presentation.packages.sprwur recoveredValue75 = recoveredValue74[2];
                                 ((java.lang.Object[])(recoveredValue73))[1] = recoveredValue75;
                                 com.spire.presentation.packages.sprwur[] recoveredValue76 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                                 ((java.lang.Object[])(recoveredValue76))[2] = recoveredValue72;
                                 
                                 break joinrecoveredValue48;
                              }
                           }
                        } else {
                           com.spire.presentation.packages.spracs[] recoveredValue78 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u252D__u2544_();
                           com.spire.presentation.packages.spracs recoveredValue79 = recoveredValue78[2];
                           com.spire.presentation.packages.sprwur[] recoveredValue80 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                           com.spire.presentation.packages.sprwur recoveredValue81 = recoveredValue80[1];
                           com.spire.presentation.packages.spracs[] recoveredValue82 = ((com.spire.presentation.packages.sprwur)(recoveredValue81)).spr_u252D__u2544_();
                           com.spire.presentation.packages.spracs recoveredValue83 = recoveredValue82[1];
                           if (((java.lang.Object)(recoveredValue79)) == ((java.lang.Object)(recoveredValue83))) {
                              
                              break joinrecoveredValue48;
                           } else {
                              com.spire.presentation.packages.spracs[] recoveredValue85 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u252D__u2544_();
                              com.spire.presentation.packages.spracs recoveredValue86 = recoveredValue85[1];
                              com.spire.presentation.packages.sprwur[] recoveredValue87 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                              com.spire.presentation.packages.sprwur recoveredValue88 = recoveredValue87[1];
                              com.spire.presentation.packages.spracs[] recoveredValue89 = ((com.spire.presentation.packages.sprwur)(recoveredValue88)).spr_u252D__u2544_();
                              com.spire.presentation.packages.spracs recoveredValue90 = recoveredValue89[1];
                              if (((java.lang.Object)(recoveredValue86)) != ((java.lang.Object)(recoveredValue90))) {
                                 com.spire.presentation.packages.sprwur[] recoveredValue91 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                                 com.spire.presentation.packages.sprwur recoveredValue92 = recoveredValue91[1];
                                 com.spire.presentation.packages.sprwur recoveredValue93 = recoveredValue92;
                                 com.spire.presentation.packages.sprwur[] recoveredValue94 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                                 com.spire.presentation.packages.sprwur[] recoveredValue95 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                                 com.spire.presentation.packages.sprwur recoveredValue96 = recoveredValue95[2];
                                 ((java.lang.Object[])(recoveredValue94))[1] = recoveredValue96;
                                 com.spire.presentation.packages.sprwur[] recoveredValue97 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                                 ((java.lang.Object[])(recoveredValue97))[2] = recoveredValue93;
                                 
                                 break joinrecoveredValue48;
                              } else {
                                 com.spire.presentation.packages.spracs[] recoveredValue99 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u252D__u2544_();
                                 com.spire.presentation.packages.spracs recoveredValue100 = recoveredValue99[2];
                                 com.spire.presentation.packages.sprwur[] recoveredValue101 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                                 com.spire.presentation.packages.sprwur recoveredValue102 = recoveredValue101[1];
                                 com.spire.presentation.packages.spracs[] recoveredValue103 = ((com.spire.presentation.packages.sprwur)(recoveredValue102)).spr_u252D__u2544_();
                                 com.spire.presentation.packages.spracs recoveredValue104 = recoveredValue103[0];
                                 if (((java.lang.Object)(recoveredValue100)) == ((java.lang.Object)(recoveredValue104))) {
                                    
                                    break joinrecoveredValue48;
                                 } else {
                                    com.spire.presentation.packages.sprwur[] recoveredValue106 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                                    com.spire.presentation.packages.sprwur recoveredValue107 = recoveredValue106[1];
                                    com.spire.presentation.packages.sprwur recoveredValue108 = recoveredValue107;
                                    com.spire.presentation.packages.sprwur[] recoveredValue109 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                                    com.spire.presentation.packages.sprwur[] recoveredValue110 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                                    com.spire.presentation.packages.sprwur recoveredValue111 = recoveredValue110[2];
                                    ((java.lang.Object[])(recoveredValue109))[1] = recoveredValue111;
                                    com.spire.presentation.packages.sprwur[] recoveredValue112 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                                    ((java.lang.Object[])(recoveredValue112))[2] = recoveredValue108;
                                    
                                    break joinrecoveredValue48;
                                 }
                              }
                           }
                        }
                        }
                        this.spr_u2031_ = null;
                        ((com.spire.presentation.packages.sprkbs)(this)).spr_u2156__u2546_((int)(-1));
                        return;
                     } else {
                        com.spire.presentation.packages.spracs[] recoveredValue114 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u252D__u2544_();
                        com.spire.presentation.packages.spracs recoveredValue115 = recoveredValue114[0];
                        com.spire.presentation.packages.sprwur[] recoveredValue116 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                        com.spire.presentation.packages.sprwur recoveredValue117 = recoveredValue116[0];
                        com.spire.presentation.packages.spracs[] recoveredValue118 = ((com.spire.presentation.packages.sprwur)(recoveredValue117)).spr_u252D__u2544_();
                        com.spire.presentation.packages.spracs recoveredValue119 = recoveredValue118[0];
                        if (((java.lang.Object)(recoveredValue115)) != ((java.lang.Object)(recoveredValue119))) {
                           com.spire.presentation.packages.spracs[] recoveredValue120 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u252D__u2544_();
                           com.spire.presentation.packages.spracs recoveredValue121 = recoveredValue120[0];
                           com.spire.presentation.packages.sprwur[] recoveredValue122 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                           com.spire.presentation.packages.sprwur recoveredValue123 = recoveredValue122[0];
                           com.spire.presentation.packages.spracs[] recoveredValue124 = ((com.spire.presentation.packages.sprwur)(recoveredValue123)).spr_u252D__u2544_();
                           com.spire.presentation.packages.spracs recoveredValue125 = recoveredValue124[1];
                           if (((java.lang.Object)(recoveredValue121)) != ((java.lang.Object)(recoveredValue125))) {
                              com.spire.presentation.packages.sprwur[] recoveredValue126 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                              com.spire.presentation.packages.sprwur recoveredValue127 = recoveredValue126[0];
                              com.spire.presentation.packages.sprwur recoveredValue128 = recoveredValue127;
                              com.spire.presentation.packages.sprwur[] recoveredValue129 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                              com.spire.presentation.packages.sprwur[] recoveredValue130 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                              com.spire.presentation.packages.sprwur recoveredValue131 = recoveredValue130[recoveredValue39];
                              ((java.lang.Object[])(recoveredValue129))[0] = recoveredValue131;
                              com.spire.presentation.packages.sprwur[] recoveredValue132 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                              int recoveredValue133 = recoveredValue39 + (1);
                              ((java.lang.Object[])(recoveredValue132))[recoveredValue39] = recoveredValue128;
                              int recoveredValue134 = (int)(recoveredValue133);
                              int recoveredValue135 = (int)(recoveredValue133);
                              recoveredValue39 = recoveredValue134;
                              recoveredValue40 = recoveredValue135;
                              continue looprecoveredValue41;
                           } else {
                              com.spire.presentation.packages.spracs[] recoveredValue136 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u252D__u2544_();
                              com.spire.presentation.packages.spracs recoveredValue137 = recoveredValue136[1];
                              com.spire.presentation.packages.sprwur[] recoveredValue138 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                              com.spire.presentation.packages.sprwur recoveredValue139 = recoveredValue138[0];
                              com.spire.presentation.packages.spracs[] recoveredValue140 = ((com.spire.presentation.packages.sprwur)(recoveredValue139)).spr_u252D__u2544_();
                              com.spire.presentation.packages.spracs recoveredValue141 = recoveredValue140[0];
                              if (((java.lang.Object)(recoveredValue137)) == ((java.lang.Object)(recoveredValue141))) {
                                 com.spire.presentation.packages.spracs[] recoveredValue142 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u252D__u2544_();
                                 com.spire.presentation.packages.spracs recoveredValue143 = recoveredValue142[1];
                                 com.spire.presentation.packages.sprwur[] recoveredValue144 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                                 com.spire.presentation.packages.sprwur recoveredValue145 = recoveredValue144[1];
                                 com.spire.presentation.packages.spracs[] recoveredValue146 = ((com.spire.presentation.packages.sprwur)(recoveredValue145)).spr_u252D__u2544_();
                                 com.spire.presentation.packages.spracs recoveredValue147 = recoveredValue146[0];
                                 joinrecoveredValue148: {
                           if (((java.lang.Object)(recoveredValue143)) != ((java.lang.Object)(recoveredValue147))) {
                                    com.spire.presentation.packages.spracs[] recoveredValue149 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u252D__u2544_();
                                    com.spire.presentation.packages.spracs recoveredValue150 = recoveredValue149[1];
                                    com.spire.presentation.packages.sprwur[] recoveredValue151 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                                    com.spire.presentation.packages.sprwur recoveredValue152 = recoveredValue151[1];
                                    com.spire.presentation.packages.spracs[] recoveredValue153 = ((com.spire.presentation.packages.sprwur)(recoveredValue152)).spr_u252D__u2544_();
                                    com.spire.presentation.packages.spracs recoveredValue154 = recoveredValue153[1];
                                    if (((java.lang.Object)(recoveredValue150)) != ((java.lang.Object)(recoveredValue154))) {
                                       com.spire.presentation.packages.sprwur[] recoveredValue155 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                                       com.spire.presentation.packages.sprwur recoveredValue156 = recoveredValue155[1];
                                       com.spire.presentation.packages.sprwur recoveredValue157 = recoveredValue156;
                                       com.spire.presentation.packages.sprwur[] recoveredValue158 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                                       com.spire.presentation.packages.sprwur[] recoveredValue159 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                                       com.spire.presentation.packages.sprwur recoveredValue160 = recoveredValue159[2];
                                       ((java.lang.Object[])(recoveredValue158))[1] = recoveredValue160;
                                       com.spire.presentation.packages.sprwur[] recoveredValue161 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                                       ((java.lang.Object[])(recoveredValue161))[2] = recoveredValue157;
                                       
                                       break joinrecoveredValue148;
                                    } else {
                                       com.spire.presentation.packages.spracs[] recoveredValue163 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u252D__u2544_();
                                       com.spire.presentation.packages.spracs recoveredValue164 = recoveredValue163[2];
                                       com.spire.presentation.packages.sprwur[] recoveredValue165 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                                       com.spire.presentation.packages.sprwur recoveredValue166 = recoveredValue165[1];
                                       com.spire.presentation.packages.spracs[] recoveredValue167 = ((com.spire.presentation.packages.sprwur)(recoveredValue166)).spr_u252D__u2544_();
                                       com.spire.presentation.packages.spracs recoveredValue168 = recoveredValue167[0];
                                       if (((java.lang.Object)(recoveredValue164)) == ((java.lang.Object)(recoveredValue168))) {
                                          
                                          break joinrecoveredValue148;
                                       } else {
                                          com.spire.presentation.packages.sprwur[] recoveredValue170 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                                          com.spire.presentation.packages.sprwur recoveredValue171 = recoveredValue170[1];
                                          com.spire.presentation.packages.sprwur recoveredValue172 = recoveredValue171;
                                          com.spire.presentation.packages.sprwur[] recoveredValue173 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                                          com.spire.presentation.packages.sprwur[] recoveredValue174 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                                          com.spire.presentation.packages.sprwur recoveredValue175 = recoveredValue174[2];
                                          ((java.lang.Object[])(recoveredValue173))[1] = recoveredValue175;
                                          com.spire.presentation.packages.sprwur[] recoveredValue176 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                                          ((java.lang.Object[])(recoveredValue176))[2] = recoveredValue172;
                                          
                                          break joinrecoveredValue148;
                                       }
                                    }
                                 } else {
                                    com.spire.presentation.packages.spracs[] recoveredValue178 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u252D__u2544_();
                                    com.spire.presentation.packages.spracs recoveredValue179 = recoveredValue178[2];
                                    com.spire.presentation.packages.sprwur[] recoveredValue180 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                                    com.spire.presentation.packages.sprwur recoveredValue181 = recoveredValue180[1];
                                    com.spire.presentation.packages.spracs[] recoveredValue182 = ((com.spire.presentation.packages.sprwur)(recoveredValue181)).spr_u252D__u2544_();
                                    com.spire.presentation.packages.spracs recoveredValue183 = recoveredValue182[1];
                                    if (((java.lang.Object)(recoveredValue179)) == ((java.lang.Object)(recoveredValue183))) {
                                       
                                       break joinrecoveredValue148;
                                    } else {
                                       com.spire.presentation.packages.spracs[] recoveredValue185 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u252D__u2544_();
                                       com.spire.presentation.packages.spracs recoveredValue186 = recoveredValue185[1];
                                       com.spire.presentation.packages.sprwur[] recoveredValue187 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                                       com.spire.presentation.packages.sprwur recoveredValue188 = recoveredValue187[1];
                                       com.spire.presentation.packages.spracs[] recoveredValue189 = ((com.spire.presentation.packages.sprwur)(recoveredValue188)).spr_u252D__u2544_();
                                       com.spire.presentation.packages.spracs recoveredValue190 = recoveredValue189[1];
                                       if (((java.lang.Object)(recoveredValue186)) != ((java.lang.Object)(recoveredValue190))) {
                                          com.spire.presentation.packages.sprwur[] recoveredValue191 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                                          com.spire.presentation.packages.sprwur recoveredValue192 = recoveredValue191[1];
                                          com.spire.presentation.packages.sprwur recoveredValue193 = recoveredValue192;
                                          com.spire.presentation.packages.sprwur[] recoveredValue194 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                                          com.spire.presentation.packages.sprwur[] recoveredValue195 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                                          com.spire.presentation.packages.sprwur recoveredValue196 = recoveredValue195[2];
                                          ((java.lang.Object[])(recoveredValue194))[1] = recoveredValue196;
                                          com.spire.presentation.packages.sprwur[] recoveredValue197 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                                          ((java.lang.Object[])(recoveredValue197))[2] = recoveredValue193;
                                          
                                          break joinrecoveredValue148;
                                       } else {
                                          com.spire.presentation.packages.spracs[] recoveredValue199 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u252D__u2544_();
                                          com.spire.presentation.packages.spracs recoveredValue200 = recoveredValue199[2];
                                          com.spire.presentation.packages.sprwur[] recoveredValue201 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                                          com.spire.presentation.packages.sprwur recoveredValue202 = recoveredValue201[1];
                                          com.spire.presentation.packages.spracs[] recoveredValue203 = ((com.spire.presentation.packages.sprwur)(recoveredValue202)).spr_u252D__u2544_();
                                          com.spire.presentation.packages.spracs recoveredValue204 = recoveredValue203[0];
                                          if (((java.lang.Object)(recoveredValue200)) == ((java.lang.Object)(recoveredValue204))) {
                                             
                                             break joinrecoveredValue148;
                                          } else {
                                             com.spire.presentation.packages.sprwur[] recoveredValue206 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                                             com.spire.presentation.packages.sprwur recoveredValue207 = recoveredValue206[1];
                                             com.spire.presentation.packages.sprwur recoveredValue208 = recoveredValue207;
                                             com.spire.presentation.packages.sprwur[] recoveredValue209 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                                             com.spire.presentation.packages.sprwur[] recoveredValue210 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                                             com.spire.presentation.packages.sprwur recoveredValue211 = recoveredValue210[2];
                                             ((java.lang.Object[])(recoveredValue209))[1] = recoveredValue211;
                                             com.spire.presentation.packages.sprwur[] recoveredValue212 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                                             ((java.lang.Object[])(recoveredValue212))[2] = recoveredValue208;
                                             
                                             break joinrecoveredValue148;
                                          }
                                       }
                                    }
                                 }
                                 }
                                 this.spr_u2031_ = null;
                                 ((com.spire.presentation.packages.sprkbs)(this)).spr_u2156__u2546_((int)(-1));
                                 return;
                              } else {
                                 com.spire.presentation.packages.sprwur[] recoveredValue214 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                                 com.spire.presentation.packages.sprwur recoveredValue215 = recoveredValue214[0];
                                 com.spire.presentation.packages.sprwur recoveredValue216 = recoveredValue215;
                                 com.spire.presentation.packages.sprwur[] recoveredValue217 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                                 com.spire.presentation.packages.sprwur[] recoveredValue218 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                                 com.spire.presentation.packages.sprwur recoveredValue219 = recoveredValue218[recoveredValue39];
                                 ((java.lang.Object[])(recoveredValue217))[0] = recoveredValue219;
                                 com.spire.presentation.packages.sprwur[] recoveredValue220 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                                 int recoveredValue221 = recoveredValue39 + (1);
                                 ((java.lang.Object[])(recoveredValue220))[recoveredValue39] = recoveredValue216;
                                 int recoveredValue222 = (int)(recoveredValue221);
                                 int recoveredValue223 = (int)(recoveredValue221);
                                 recoveredValue39 = recoveredValue222;
                                 recoveredValue40 = recoveredValue223;
                                 continue looprecoveredValue41;
                              }
                           }
                        } else {
                           com.spire.presentation.packages.spracs[] recoveredValue224 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u252D__u2544_();
                           com.spire.presentation.packages.spracs recoveredValue225 = recoveredValue224[1];
                           com.spire.presentation.packages.sprwur[] recoveredValue226 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                           com.spire.presentation.packages.sprwur recoveredValue227 = recoveredValue226[0];
                           com.spire.presentation.packages.spracs[] recoveredValue228 = ((com.spire.presentation.packages.sprwur)(recoveredValue227)).spr_u252D__u2544_();
                           com.spire.presentation.packages.spracs recoveredValue229 = recoveredValue228[1];
                           if (((java.lang.Object)(recoveredValue225)) == ((java.lang.Object)(recoveredValue229))) {
                              com.spire.presentation.packages.spracs[] recoveredValue230 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u252D__u2544_();
                              com.spire.presentation.packages.spracs recoveredValue231 = recoveredValue230[1];
                              com.spire.presentation.packages.sprwur[] recoveredValue232 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                              com.spire.presentation.packages.sprwur recoveredValue233 = recoveredValue232[1];
                              com.spire.presentation.packages.spracs[] recoveredValue234 = ((com.spire.presentation.packages.sprwur)(recoveredValue233)).spr_u252D__u2544_();
                              com.spire.presentation.packages.spracs recoveredValue235 = recoveredValue234[0];
                              joinrecoveredValue236: {
                        if (((java.lang.Object)(recoveredValue231)) != ((java.lang.Object)(recoveredValue235))) {
                                 com.spire.presentation.packages.spracs[] recoveredValue237 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u252D__u2544_();
                                 com.spire.presentation.packages.spracs recoveredValue238 = recoveredValue237[1];
                                 com.spire.presentation.packages.sprwur[] recoveredValue239 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                                 com.spire.presentation.packages.sprwur recoveredValue240 = recoveredValue239[1];
                                 com.spire.presentation.packages.spracs[] recoveredValue241 = ((com.spire.presentation.packages.sprwur)(recoveredValue240)).spr_u252D__u2544_();
                                 com.spire.presentation.packages.spracs recoveredValue242 = recoveredValue241[1];
                                 if (((java.lang.Object)(recoveredValue238)) != ((java.lang.Object)(recoveredValue242))) {
                                    com.spire.presentation.packages.sprwur[] recoveredValue243 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                                    com.spire.presentation.packages.sprwur recoveredValue244 = recoveredValue243[1];
                                    com.spire.presentation.packages.sprwur recoveredValue245 = recoveredValue244;
                                    com.spire.presentation.packages.sprwur[] recoveredValue246 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                                    com.spire.presentation.packages.sprwur[] recoveredValue247 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                                    com.spire.presentation.packages.sprwur recoveredValue248 = recoveredValue247[2];
                                    ((java.lang.Object[])(recoveredValue246))[1] = recoveredValue248;
                                    com.spire.presentation.packages.sprwur[] recoveredValue249 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                                    ((java.lang.Object[])(recoveredValue249))[2] = recoveredValue245;
                                    
                                    break joinrecoveredValue236;
                                 } else {
                                    com.spire.presentation.packages.spracs[] recoveredValue251 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u252D__u2544_();
                                    com.spire.presentation.packages.spracs recoveredValue252 = recoveredValue251[2];
                                    com.spire.presentation.packages.sprwur[] recoveredValue253 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                                    com.spire.presentation.packages.sprwur recoveredValue254 = recoveredValue253[1];
                                    com.spire.presentation.packages.spracs[] recoveredValue255 = ((com.spire.presentation.packages.sprwur)(recoveredValue254)).spr_u252D__u2544_();
                                    com.spire.presentation.packages.spracs recoveredValue256 = recoveredValue255[0];
                                    if (((java.lang.Object)(recoveredValue252)) == ((java.lang.Object)(recoveredValue256))) {
                                       
                                       break joinrecoveredValue236;
                                    } else {
                                       com.spire.presentation.packages.sprwur[] recoveredValue258 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                                       com.spire.presentation.packages.sprwur recoveredValue259 = recoveredValue258[1];
                                       com.spire.presentation.packages.sprwur recoveredValue260 = recoveredValue259;
                                       com.spire.presentation.packages.sprwur[] recoveredValue261 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                                       com.spire.presentation.packages.sprwur[] recoveredValue262 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                                       com.spire.presentation.packages.sprwur recoveredValue263 = recoveredValue262[2];
                                       ((java.lang.Object[])(recoveredValue261))[1] = recoveredValue263;
                                       com.spire.presentation.packages.sprwur[] recoveredValue264 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                                       ((java.lang.Object[])(recoveredValue264))[2] = recoveredValue260;
                                       
                                       break joinrecoveredValue236;
                                    }
                                 }
                              } else {
                                 com.spire.presentation.packages.spracs[] recoveredValue266 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u252D__u2544_();
                                 com.spire.presentation.packages.spracs recoveredValue267 = recoveredValue266[2];
                                 com.spire.presentation.packages.sprwur[] recoveredValue268 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                                 com.spire.presentation.packages.sprwur recoveredValue269 = recoveredValue268[1];
                                 com.spire.presentation.packages.spracs[] recoveredValue270 = ((com.spire.presentation.packages.sprwur)(recoveredValue269)).spr_u252D__u2544_();
                                 com.spire.presentation.packages.spracs recoveredValue271 = recoveredValue270[1];
                                 if (((java.lang.Object)(recoveredValue267)) == ((java.lang.Object)(recoveredValue271))) {
                                    
                                    break joinrecoveredValue236;
                                 } else {
                                    com.spire.presentation.packages.spracs[] recoveredValue273 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u252D__u2544_();
                                    com.spire.presentation.packages.spracs recoveredValue274 = recoveredValue273[1];
                                    com.spire.presentation.packages.sprwur[] recoveredValue275 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                                    com.spire.presentation.packages.sprwur recoveredValue276 = recoveredValue275[1];
                                    com.spire.presentation.packages.spracs[] recoveredValue277 = ((com.spire.presentation.packages.sprwur)(recoveredValue276)).spr_u252D__u2544_();
                                    com.spire.presentation.packages.spracs recoveredValue278 = recoveredValue277[1];
                                    if (((java.lang.Object)(recoveredValue274)) != ((java.lang.Object)(recoveredValue278))) {
                                       com.spire.presentation.packages.sprwur[] recoveredValue279 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                                       com.spire.presentation.packages.sprwur recoveredValue280 = recoveredValue279[1];
                                       com.spire.presentation.packages.sprwur recoveredValue281 = recoveredValue280;
                                       com.spire.presentation.packages.sprwur[] recoveredValue282 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                                       com.spire.presentation.packages.sprwur[] recoveredValue283 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                                       com.spire.presentation.packages.sprwur recoveredValue284 = recoveredValue283[2];
                                       ((java.lang.Object[])(recoveredValue282))[1] = recoveredValue284;
                                       com.spire.presentation.packages.sprwur[] recoveredValue285 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                                       ((java.lang.Object[])(recoveredValue285))[2] = recoveredValue281;
                                       
                                       break joinrecoveredValue236;
                                    } else {
                                       com.spire.presentation.packages.spracs[] recoveredValue287 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u252D__u2544_();
                                       com.spire.presentation.packages.spracs recoveredValue288 = recoveredValue287[2];
                                       com.spire.presentation.packages.sprwur[] recoveredValue289 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                                       com.spire.presentation.packages.sprwur recoveredValue290 = recoveredValue289[1];
                                       com.spire.presentation.packages.spracs[] recoveredValue291 = ((com.spire.presentation.packages.sprwur)(recoveredValue290)).spr_u252D__u2544_();
                                       com.spire.presentation.packages.spracs recoveredValue292 = recoveredValue291[0];
                                       if (((java.lang.Object)(recoveredValue288)) == ((java.lang.Object)(recoveredValue292))) {
                                          
                                          break joinrecoveredValue236;
                                       } else {
                                          com.spire.presentation.packages.sprwur[] recoveredValue294 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                                          com.spire.presentation.packages.sprwur recoveredValue295 = recoveredValue294[1];
                                          com.spire.presentation.packages.sprwur recoveredValue296 = recoveredValue295;
                                          com.spire.presentation.packages.sprwur[] recoveredValue297 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                                          com.spire.presentation.packages.sprwur[] recoveredValue298 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                                          com.spire.presentation.packages.sprwur recoveredValue299 = recoveredValue298[2];
                                          ((java.lang.Object[])(recoveredValue297))[1] = recoveredValue299;
                                          com.spire.presentation.packages.sprwur[] recoveredValue300 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                                          ((java.lang.Object[])(recoveredValue300))[2] = recoveredValue296;
                                          
                                          break joinrecoveredValue236;
                                       }
                                    }
                                 }
                              }
                              }
                              this.spr_u2031_ = null;
                              ((com.spire.presentation.packages.sprkbs)(this)).spr_u2156__u2546_((int)(-1));
                              return;
                           } else {
                              com.spire.presentation.packages.spracs[] recoveredValue302 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u252D__u2544_();
                              com.spire.presentation.packages.spracs recoveredValue303 = recoveredValue302[0];
                              com.spire.presentation.packages.sprwur[] recoveredValue304 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                              com.spire.presentation.packages.sprwur recoveredValue305 = recoveredValue304[0];
                              com.spire.presentation.packages.spracs[] recoveredValue306 = ((com.spire.presentation.packages.sprwur)(recoveredValue305)).spr_u252D__u2544_();
                              com.spire.presentation.packages.spracs recoveredValue307 = recoveredValue306[1];
                              if (((java.lang.Object)(recoveredValue303)) != ((java.lang.Object)(recoveredValue307))) {
                                 com.spire.presentation.packages.sprwur[] recoveredValue308 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                                 com.spire.presentation.packages.sprwur recoveredValue309 = recoveredValue308[0];
                                 com.spire.presentation.packages.sprwur recoveredValue310 = recoveredValue309;
                                 com.spire.presentation.packages.sprwur[] recoveredValue311 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                                 com.spire.presentation.packages.sprwur[] recoveredValue312 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                                 com.spire.presentation.packages.sprwur recoveredValue313 = recoveredValue312[recoveredValue39];
                                 ((java.lang.Object[])(recoveredValue311))[0] = recoveredValue313;
                                 com.spire.presentation.packages.sprwur[] recoveredValue314 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                                 int recoveredValue315 = recoveredValue39 + (1);
                                 ((java.lang.Object[])(recoveredValue314))[recoveredValue39] = recoveredValue310;
                                 int recoveredValue316 = (int)(recoveredValue315);
                                 int recoveredValue317 = (int)(recoveredValue315);
                                 recoveredValue39 = recoveredValue316;
                                 recoveredValue40 = recoveredValue317;
                                 continue looprecoveredValue41;
                              } else {
                                 com.spire.presentation.packages.spracs[] recoveredValue318 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u252D__u2544_();
                                 com.spire.presentation.packages.spracs recoveredValue319 = recoveredValue318[1];
                                 com.spire.presentation.packages.sprwur[] recoveredValue320 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                                 com.spire.presentation.packages.sprwur recoveredValue321 = recoveredValue320[0];
                                 com.spire.presentation.packages.spracs[] recoveredValue322 = ((com.spire.presentation.packages.sprwur)(recoveredValue321)).spr_u252D__u2544_();
                                 com.spire.presentation.packages.spracs recoveredValue323 = recoveredValue322[0];
                                 if (((java.lang.Object)(recoveredValue319)) == ((java.lang.Object)(recoveredValue323))) {
                                    com.spire.presentation.packages.spracs[] recoveredValue324 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u252D__u2544_();
                                    com.spire.presentation.packages.spracs recoveredValue325 = recoveredValue324[1];
                                    com.spire.presentation.packages.sprwur[] recoveredValue326 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                                    com.spire.presentation.packages.sprwur recoveredValue327 = recoveredValue326[1];
                                    com.spire.presentation.packages.spracs[] recoveredValue328 = ((com.spire.presentation.packages.sprwur)(recoveredValue327)).spr_u252D__u2544_();
                                    com.spire.presentation.packages.spracs recoveredValue329 = recoveredValue328[0];
                                    joinrecoveredValue330: {
                              if (((java.lang.Object)(recoveredValue325)) != ((java.lang.Object)(recoveredValue329))) {
                                       com.spire.presentation.packages.spracs[] recoveredValue331 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u252D__u2544_();
                                       com.spire.presentation.packages.spracs recoveredValue332 = recoveredValue331[1];
                                       com.spire.presentation.packages.sprwur[] recoveredValue333 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                                       com.spire.presentation.packages.sprwur recoveredValue334 = recoveredValue333[1];
                                       com.spire.presentation.packages.spracs[] recoveredValue335 = ((com.spire.presentation.packages.sprwur)(recoveredValue334)).spr_u252D__u2544_();
                                       com.spire.presentation.packages.spracs recoveredValue336 = recoveredValue335[1];
                                       if (((java.lang.Object)(recoveredValue332)) != ((java.lang.Object)(recoveredValue336))) {
                                          com.spire.presentation.packages.sprwur[] recoveredValue337 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                                          com.spire.presentation.packages.sprwur recoveredValue338 = recoveredValue337[1];
                                          com.spire.presentation.packages.sprwur recoveredValue339 = recoveredValue338;
                                          com.spire.presentation.packages.sprwur[] recoveredValue340 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                                          com.spire.presentation.packages.sprwur[] recoveredValue341 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                                          com.spire.presentation.packages.sprwur recoveredValue342 = recoveredValue341[2];
                                          ((java.lang.Object[])(recoveredValue340))[1] = recoveredValue342;
                                          com.spire.presentation.packages.sprwur[] recoveredValue343 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                                          ((java.lang.Object[])(recoveredValue343))[2] = recoveredValue339;
                                          
                                          break joinrecoveredValue330;
                                       } else {
                                          com.spire.presentation.packages.spracs[] recoveredValue345 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u252D__u2544_();
                                          com.spire.presentation.packages.spracs recoveredValue346 = recoveredValue345[2];
                                          com.spire.presentation.packages.sprwur[] recoveredValue347 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                                          com.spire.presentation.packages.sprwur recoveredValue348 = recoveredValue347[1];
                                          com.spire.presentation.packages.spracs[] recoveredValue349 = ((com.spire.presentation.packages.sprwur)(recoveredValue348)).spr_u252D__u2544_();
                                          com.spire.presentation.packages.spracs recoveredValue350 = recoveredValue349[0];
                                          if (((java.lang.Object)(recoveredValue346)) == ((java.lang.Object)(recoveredValue350))) {
                                             
                                             break joinrecoveredValue330;
                                          } else {
                                             com.spire.presentation.packages.sprwur[] recoveredValue352 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                                             com.spire.presentation.packages.sprwur recoveredValue353 = recoveredValue352[1];
                                             com.spire.presentation.packages.sprwur recoveredValue354 = recoveredValue353;
                                             com.spire.presentation.packages.sprwur[] recoveredValue355 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                                             com.spire.presentation.packages.sprwur[] recoveredValue356 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                                             com.spire.presentation.packages.sprwur recoveredValue357 = recoveredValue356[2];
                                             ((java.lang.Object[])(recoveredValue355))[1] = recoveredValue357;
                                             com.spire.presentation.packages.sprwur[] recoveredValue358 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                                             ((java.lang.Object[])(recoveredValue358))[2] = recoveredValue354;
                                             
                                             break joinrecoveredValue330;
                                          }
                                       }
                                    } else {
                                       com.spire.presentation.packages.spracs[] recoveredValue360 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u252D__u2544_();
                                       com.spire.presentation.packages.spracs recoveredValue361 = recoveredValue360[2];
                                       com.spire.presentation.packages.sprwur[] recoveredValue362 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                                       com.spire.presentation.packages.sprwur recoveredValue363 = recoveredValue362[1];
                                       com.spire.presentation.packages.spracs[] recoveredValue364 = ((com.spire.presentation.packages.sprwur)(recoveredValue363)).spr_u252D__u2544_();
                                       com.spire.presentation.packages.spracs recoveredValue365 = recoveredValue364[1];
                                       if (((java.lang.Object)(recoveredValue361)) == ((java.lang.Object)(recoveredValue365))) {
                                          
                                          break joinrecoveredValue330;
                                       } else {
                                          com.spire.presentation.packages.spracs[] recoveredValue367 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u252D__u2544_();
                                          com.spire.presentation.packages.spracs recoveredValue368 = recoveredValue367[1];
                                          com.spire.presentation.packages.sprwur[] recoveredValue369 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                                          com.spire.presentation.packages.sprwur recoveredValue370 = recoveredValue369[1];
                                          com.spire.presentation.packages.spracs[] recoveredValue371 = ((com.spire.presentation.packages.sprwur)(recoveredValue370)).spr_u252D__u2544_();
                                          com.spire.presentation.packages.spracs recoveredValue372 = recoveredValue371[1];
                                          if (((java.lang.Object)(recoveredValue368)) != ((java.lang.Object)(recoveredValue372))) {
                                             com.spire.presentation.packages.sprwur[] recoveredValue373 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                                             com.spire.presentation.packages.sprwur recoveredValue374 = recoveredValue373[1];
                                             com.spire.presentation.packages.sprwur recoveredValue375 = recoveredValue374;
                                             com.spire.presentation.packages.sprwur[] recoveredValue376 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                                             com.spire.presentation.packages.sprwur[] recoveredValue377 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                                             com.spire.presentation.packages.sprwur recoveredValue378 = recoveredValue377[2];
                                             ((java.lang.Object[])(recoveredValue376))[1] = recoveredValue378;
                                             com.spire.presentation.packages.sprwur[] recoveredValue379 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                                             ((java.lang.Object[])(recoveredValue379))[2] = recoveredValue375;
                                             
                                             break joinrecoveredValue330;
                                          } else {
                                             com.spire.presentation.packages.spracs[] recoveredValue381 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u252D__u2544_();
                                             com.spire.presentation.packages.spracs recoveredValue382 = recoveredValue381[2];
                                             com.spire.presentation.packages.sprwur[] recoveredValue383 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                                             com.spire.presentation.packages.sprwur recoveredValue384 = recoveredValue383[1];
                                             com.spire.presentation.packages.spracs[] recoveredValue385 = ((com.spire.presentation.packages.sprwur)(recoveredValue384)).spr_u252D__u2544_();
                                             com.spire.presentation.packages.spracs recoveredValue386 = recoveredValue385[0];
                                             if (((java.lang.Object)(recoveredValue382)) == ((java.lang.Object)(recoveredValue386))) {
                                                
                                                break joinrecoveredValue330;
                                             } else {
                                                com.spire.presentation.packages.sprwur[] recoveredValue388 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                                                com.spire.presentation.packages.sprwur recoveredValue389 = recoveredValue388[1];
                                                com.spire.presentation.packages.sprwur recoveredValue390 = recoveredValue389;
                                                com.spire.presentation.packages.sprwur[] recoveredValue391 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                                                com.spire.presentation.packages.sprwur[] recoveredValue392 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                                                com.spire.presentation.packages.sprwur recoveredValue393 = recoveredValue392[2];
                                                ((java.lang.Object[])(recoveredValue391))[1] = recoveredValue393;
                                                com.spire.presentation.packages.sprwur[] recoveredValue394 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                                                ((java.lang.Object[])(recoveredValue394))[2] = recoveredValue390;
                                                
                                                break joinrecoveredValue330;
                                             }
                                          }
                                       }
                                    }
                                    }
                                    this.spr_u2031_ = null;
                                    ((com.spire.presentation.packages.sprkbs)(this)).spr_u2156__u2546_((int)(-1));
                                    return;
                                 } else {
                                    com.spire.presentation.packages.sprwur[] recoveredValue396 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                                    com.spire.presentation.packages.sprwur recoveredValue397 = recoveredValue396[0];
                                    com.spire.presentation.packages.sprwur recoveredValue398 = recoveredValue397;
                                    com.spire.presentation.packages.sprwur[] recoveredValue399 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                                    com.spire.presentation.packages.sprwur[] recoveredValue400 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                                    com.spire.presentation.packages.sprwur recoveredValue401 = recoveredValue400[recoveredValue39];
                                    ((java.lang.Object[])(recoveredValue399))[0] = recoveredValue401;
                                    com.spire.presentation.packages.sprwur[] recoveredValue402 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                                    int recoveredValue403 = recoveredValue39 + (1);
                                    ((java.lang.Object[])(recoveredValue402))[recoveredValue39] = recoveredValue398;
                                    int recoveredValue404 = (int)(recoveredValue403);
                                    int recoveredValue405 = (int)(recoveredValue403);
                                    recoveredValue39 = recoveredValue404;
                                    recoveredValue40 = recoveredValue405;
                                    continue looprecoveredValue41;
                                 }
                              }
                           }
                        }
                     }
                  }
               } else {
                  com.spire.presentation.packages.sprwur[] recoveredValue406 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                  com.spire.presentation.packages.sprwur recoveredValue407 = recoveredValue406[recoveredValue35];
                  com.spire.presentation.packages.sprkbs[] recoveredValue408 = ((com.spire.presentation.packages.sprwur)(recoveredValue407)).spr_u2526__u2544_();
                  com.spire.presentation.packages.sprkbs recoveredValue409 = recoveredValue408[0];
                  joinrecoveredValue410: {
            if (recoveredValue409 != null) {
                     com.spire.presentation.packages.sprwur[] recoveredValue411 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                     com.spire.presentation.packages.sprwur recoveredValue412 = recoveredValue411[recoveredValue35];
                     com.spire.presentation.packages.sprkbs[] recoveredValue413 = ((com.spire.presentation.packages.sprwur)(recoveredValue412)).spr_u2526__u2544_();
                     com.spire.presentation.packages.sprkbs recoveredValue414 = recoveredValue413[1];
                     if (recoveredValue414 != null) {
                        
                        break joinrecoveredValue410;
                     } else {
                        com.spire.presentation.packages.sprwur[] recoveredValue416 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                        com.spire.presentation.packages.sprwur recoveredValue417 = recoveredValue416[recoveredValue35];
                        com.spire.presentation.packages.sprkbs[] recoveredValue418 = ((com.spire.presentation.packages.sprwur)(recoveredValue417)).spr_u2526__u2544_();
                        ((java.lang.Object[])(recoveredValue418))[1] = this;
                        
                        break joinrecoveredValue410;
                     }
                  } else {
                     com.spire.presentation.packages.sprwur[] recoveredValue420 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                     com.spire.presentation.packages.sprwur recoveredValue421 = recoveredValue420[recoveredValue35];
                     com.spire.presentation.packages.sprkbs[] recoveredValue422 = ((com.spire.presentation.packages.sprwur)(recoveredValue421)).spr_u2526__u2544_();
                     ((java.lang.Object[])(recoveredValue422))[0] = this;
                     
                     break joinrecoveredValue410;
                  }
                  }
                  int recoveredValue424 = recoveredValue35 + (1);
                  int recoveredValue425 = (int)(recoveredValue424);
                  int recoveredValue426 = (int)(recoveredValue424);
                  recoveredValue35 = recoveredValue425;
                  recoveredValue36 = recoveredValue426;
                  continue looprecoveredValue37;
               }
            }
         } else {
            com.spire.presentation.packages.spracs[] recoveredValue427 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u252D__u2544_();
            com.spire.presentation.packages.spracs recoveredValue428 = recoveredValue427[recoveredValue27];
            int recoveredValue429 = recoveredValue27 + (1);
            com.spire.presentation.packages.sprqcs recoveredValue430 = ((com.spire.presentation.packages.spracs)(recoveredValue428)).spr_u2526__u2544_();
            ((com.spire.presentation.packages.sprqcs)(recoveredValue430)).spr_u2531__u2546_((com.spire.presentation.packages.sprkbs)(this));
            int recoveredValue431 = (int)(recoveredValue429);
            int recoveredValue432 = (int)(recoveredValue429);
            recoveredValue27 = recoveredValue431;
            recoveredValue28 = recoveredValue432;
            continue looprecoveredValue29;
         }
      }
   }


   public spracs[] spr_u252D__u2544_/* $VF was: spr┭╄ */() {
      return this.spr_u2026_;
   }

   public sprwur spr_u2515__u2546_/* $VF was: spr┕╆ */(sprwur sprwur) {
      int a;
      int j = a = 0;

      while (true) {
         if (j >= 3) {
            break;
         }

         if (this.spr_u3180__u2544_/* $VF was: sprㆀ╄ */()[a] == sprwur) {
            break;
         }

         j = ++a;
      }

      return this.spr_u3180__u2544_/* $VF was: sprㆀ╄ */()[(a + 1) % 3];
   }

   public sprkbs spr_u3028__u2546_/* $VF was: spr〨╆ */(sprwur sprwur) {
      return sprwur.spr_u25A9__u2546_/* $VF was: spr▩╆ */(this);
   }

   public int spr_u215C__u2546_/* $VF was: spr⅜╆ */(sprwur sprwur) {
      int a;
      int j = a = 0;

      while (true) {
         if (j >= 3) {
            j = a;
            break;
         }

         if (this.spr_u3180__u2544_/* $VF was: sprㆀ╄ */()[a] == sprwur) {
            j = a;
            break;
         }

         j = ++a;
      }

      return (j + 2) % 3;
   }

   public spracs spr_u2584__u2546_/* $VF was: spr▄╆ */(sprwur sprwur) {
      int a;
      int j = a = 0;

      while (true) {
         if (j >= 3) {
            break;
         }

         if (this.spr_u3180__u2544_/* $VF was: sprㆀ╄ */()[a] == sprwur) {
            break;
         }

         j = ++a;
      }

      return this.spr_u252D__u2544_/* $VF was: spr┭╄ */()[(a + 2) % 3];
   }

   public void spr_u2156__u2546_/* $VF was: spr⅖╆ */(int i) {
      this.spr_u203C_ = i;
   }

      public com.spire.presentation.packages.sprwur spr_u00A7__u2546_(com.spire.presentation.packages.spracs arg0, com.spire.presentation.packages.spracs arg1) {
      com.spire.presentation.packages.spracs[] recoveredValue0 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u252D__u2544_();
      com.spire.presentation.packages.spracs recoveredValue1 = recoveredValue0[0];
      if (((java.lang.Object)(recoveredValue1)) == ((java.lang.Object)(arg0))) {
         com.spire.presentation.packages.spracs[] recoveredValue2 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u252D__u2544_();
         com.spire.presentation.packages.spracs recoveredValue3 = recoveredValue2[1];
         if (((java.lang.Object)(recoveredValue3)) == ((java.lang.Object)(arg0))) {
            com.spire.presentation.packages.spracs[] recoveredValue4 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u252D__u2544_();
            com.spire.presentation.packages.spracs recoveredValue5 = recoveredValue4[2];
            if (((java.lang.Object)(recoveredValue5)) == ((java.lang.Object)(arg0))) {
               return (com.spire.presentation.packages.sprwur)(null);
            } else {
               com.spire.presentation.packages.spracs[] recoveredValue6 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u252D__u2544_();
               com.spire.presentation.packages.spracs recoveredValue7 = recoveredValue6[2];
               if (((java.lang.Object)(recoveredValue7)) == ((java.lang.Object)(arg1))) {
                  return (com.spire.presentation.packages.sprwur)(null);
               } else {
                  com.spire.presentation.packages.spracs[] recoveredValue8 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u252D__u2544_();
                  com.spire.presentation.packages.spracs recoveredValue9 = recoveredValue8[1];
                  if (((java.lang.Object)(recoveredValue9)) != ((java.lang.Object)(arg0))) {
                     com.spire.presentation.packages.spracs[] recoveredValue10 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u252D__u2544_();
                     com.spire.presentation.packages.spracs recoveredValue11 = recoveredValue10[0];
                     if (((java.lang.Object)(recoveredValue11)) != ((java.lang.Object)(arg0))) {
                        return (com.spire.presentation.packages.sprwur)(null);
                     } else {
                        com.spire.presentation.packages.spracs[] recoveredValue12 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u252D__u2544_();
                        com.spire.presentation.packages.spracs recoveredValue13 = recoveredValue12[1];
                        if (!(((java.lang.Object)(recoveredValue13)) != ((java.lang.Object)(arg1)))) {
                           com.spire.presentation.packages.sprwur[] recoveredValue14 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                           com.spire.presentation.packages.sprwur recoveredValue15 = recoveredValue14[0];
                           return (com.spire.presentation.packages.sprwur)(recoveredValue15);
                        }
                        return (com.spire.presentation.packages.sprwur)(null);
                     }
                  } else {
                     com.spire.presentation.packages.spracs[] recoveredValue16 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u252D__u2544_();
                     com.spire.presentation.packages.spracs recoveredValue17 = recoveredValue16[0];
                     if (((java.lang.Object)(recoveredValue17)) == ((java.lang.Object)(arg1))) {
                        com.spire.presentation.packages.sprwur[] recoveredValue18 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                        com.spire.presentation.packages.sprwur recoveredValue19 = recoveredValue18[0];
                        return (com.spire.presentation.packages.sprwur)(recoveredValue19);
                     } else {
                        com.spire.presentation.packages.spracs[] recoveredValue20 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u252D__u2544_();
                        com.spire.presentation.packages.spracs recoveredValue21 = recoveredValue20[0];
                        if (((java.lang.Object)(recoveredValue21)) != ((java.lang.Object)(arg0))) {
                           return (com.spire.presentation.packages.sprwur)(null);
                        } else {
                           com.spire.presentation.packages.spracs[] recoveredValue22 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u252D__u2544_();
                           com.spire.presentation.packages.spracs recoveredValue23 = recoveredValue22[1];
                           if (!(((java.lang.Object)(recoveredValue23)) != ((java.lang.Object)(arg1)))) {
                              com.spire.presentation.packages.sprwur[] recoveredValue24 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                              com.spire.presentation.packages.sprwur recoveredValue25 = recoveredValue24[0];
                              return (com.spire.presentation.packages.sprwur)(recoveredValue25);
                           }
                           return (com.spire.presentation.packages.sprwur)(null);
                        }
                     }
                  }
               }
            }
         } else {
            com.spire.presentation.packages.spracs[] recoveredValue26 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u252D__u2544_();
            com.spire.presentation.packages.spracs recoveredValue27 = recoveredValue26[1];
            if (((java.lang.Object)(recoveredValue27)) == ((java.lang.Object)(arg1))) {
               com.spire.presentation.packages.spracs[] recoveredValue28 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u252D__u2544_();
               com.spire.presentation.packages.spracs recoveredValue29 = recoveredValue28[2];
               if (((java.lang.Object)(recoveredValue29)) == ((java.lang.Object)(arg0))) {
                  return (com.spire.presentation.packages.sprwur)(null);
               } else {
                  com.spire.presentation.packages.spracs[] recoveredValue30 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u252D__u2544_();
                  com.spire.presentation.packages.spracs recoveredValue31 = recoveredValue30[2];
                  if (((java.lang.Object)(recoveredValue31)) == ((java.lang.Object)(arg1))) {
                     return (com.spire.presentation.packages.sprwur)(null);
                  } else {
                     com.spire.presentation.packages.spracs[] recoveredValue32 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u252D__u2544_();
                     com.spire.presentation.packages.spracs recoveredValue33 = recoveredValue32[1];
                     if (((java.lang.Object)(recoveredValue33)) != ((java.lang.Object)(arg0))) {
                        com.spire.presentation.packages.spracs[] recoveredValue34 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u252D__u2544_();
                        com.spire.presentation.packages.spracs recoveredValue35 = recoveredValue34[0];
                        if (((java.lang.Object)(recoveredValue35)) != ((java.lang.Object)(arg0))) {
                           return (com.spire.presentation.packages.sprwur)(null);
                        } else {
                           com.spire.presentation.packages.spracs[] recoveredValue36 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u252D__u2544_();
                           com.spire.presentation.packages.spracs recoveredValue37 = recoveredValue36[1];
                           if (!(((java.lang.Object)(recoveredValue37)) != ((java.lang.Object)(arg1)))) {
                              com.spire.presentation.packages.sprwur[] recoveredValue38 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                              com.spire.presentation.packages.sprwur recoveredValue39 = recoveredValue38[0];
                              return (com.spire.presentation.packages.sprwur)(recoveredValue39);
                           }
                           return (com.spire.presentation.packages.sprwur)(null);
                        }
                     } else {
                        com.spire.presentation.packages.spracs[] recoveredValue40 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u252D__u2544_();
                        com.spire.presentation.packages.spracs recoveredValue41 = recoveredValue40[0];
                        if (((java.lang.Object)(recoveredValue41)) == ((java.lang.Object)(arg1))) {
                           com.spire.presentation.packages.sprwur[] recoveredValue42 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                           com.spire.presentation.packages.sprwur recoveredValue43 = recoveredValue42[0];
                           return (com.spire.presentation.packages.sprwur)(recoveredValue43);
                        } else {
                           com.spire.presentation.packages.spracs[] recoveredValue44 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u252D__u2544_();
                           com.spire.presentation.packages.spracs recoveredValue45 = recoveredValue44[0];
                           if (((java.lang.Object)(recoveredValue45)) != ((java.lang.Object)(arg0))) {
                              return (com.spire.presentation.packages.sprwur)(null);
                           } else {
                              com.spire.presentation.packages.spracs[] recoveredValue46 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u252D__u2544_();
                              com.spire.presentation.packages.spracs recoveredValue47 = recoveredValue46[1];
                              if (!(((java.lang.Object)(recoveredValue47)) != ((java.lang.Object)(arg1)))) {
                                 com.spire.presentation.packages.sprwur[] recoveredValue48 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                                 com.spire.presentation.packages.sprwur recoveredValue49 = recoveredValue48[0];
                                 return (com.spire.presentation.packages.sprwur)(recoveredValue49);
                              }
                              return (com.spire.presentation.packages.sprwur)(null);
                           }
                        }
                     }
                  }
               }
            } else {
               com.spire.presentation.packages.spracs[] recoveredValue50 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u252D__u2544_();
               com.spire.presentation.packages.spracs recoveredValue51 = recoveredValue50[0];
               if (((java.lang.Object)(recoveredValue51)) != ((java.lang.Object)(arg0))) {
                  com.spire.presentation.packages.spracs[] recoveredValue52 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u252D__u2544_();
                  com.spire.presentation.packages.spracs recoveredValue53 = recoveredValue52[2];
                  if (((java.lang.Object)(recoveredValue53)) != ((java.lang.Object)(arg0))) {
                     return (com.spire.presentation.packages.sprwur)(null);
                  } else {
                     com.spire.presentation.packages.spracs[] recoveredValue54 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u252D__u2544_();
                     com.spire.presentation.packages.spracs recoveredValue55 = recoveredValue54[0];
                     if (!(((java.lang.Object)(recoveredValue55)) != ((java.lang.Object)(arg1)))) {
                        com.spire.presentation.packages.sprwur[] recoveredValue56 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                        com.spire.presentation.packages.sprwur recoveredValue57 = recoveredValue56[2];
                        return (com.spire.presentation.packages.sprwur)(recoveredValue57);
                     }
                     return (com.spire.presentation.packages.sprwur)(null);
                  }
               } else {
                  com.spire.presentation.packages.spracs[] recoveredValue58 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u252D__u2544_();
                  com.spire.presentation.packages.spracs recoveredValue59 = recoveredValue58[2];
                  if (((java.lang.Object)(recoveredValue59)) == ((java.lang.Object)(arg1))) {
                     com.spire.presentation.packages.sprwur[] recoveredValue60 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                     com.spire.presentation.packages.sprwur recoveredValue61 = recoveredValue60[2];
                     return (com.spire.presentation.packages.sprwur)(recoveredValue61);
                  } else {
                     com.spire.presentation.packages.spracs[] recoveredValue62 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u252D__u2544_();
                     com.spire.presentation.packages.spracs recoveredValue63 = recoveredValue62[2];
                     if (((java.lang.Object)(recoveredValue63)) != ((java.lang.Object)(arg0))) {
                        return (com.spire.presentation.packages.sprwur)(null);
                     } else {
                        com.spire.presentation.packages.spracs[] recoveredValue64 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u252D__u2544_();
                        com.spire.presentation.packages.spracs recoveredValue65 = recoveredValue64[0];
                        if (!(((java.lang.Object)(recoveredValue65)) != ((java.lang.Object)(arg1)))) {
                           com.spire.presentation.packages.sprwur[] recoveredValue66 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                           com.spire.presentation.packages.sprwur recoveredValue67 = recoveredValue66[2];
                           return (com.spire.presentation.packages.sprwur)(recoveredValue67);
                        }
                        return (com.spire.presentation.packages.sprwur)(null);
                     }
                  }
               }
            }
         }
      } else {
         com.spire.presentation.packages.spracs[] recoveredValue68 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u252D__u2544_();
         com.spire.presentation.packages.spracs recoveredValue69 = recoveredValue68[0];
         if (((java.lang.Object)(recoveredValue69)) == ((java.lang.Object)(arg1))) {
            com.spire.presentation.packages.spracs[] recoveredValue70 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u252D__u2544_();
            com.spire.presentation.packages.spracs recoveredValue71 = recoveredValue70[1];
            if (((java.lang.Object)(recoveredValue71)) == ((java.lang.Object)(arg0))) {
               com.spire.presentation.packages.spracs[] recoveredValue72 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u252D__u2544_();
               com.spire.presentation.packages.spracs recoveredValue73 = recoveredValue72[2];
               if (((java.lang.Object)(recoveredValue73)) == ((java.lang.Object)(arg0))) {
                  return (com.spire.presentation.packages.sprwur)(null);
               } else {
                  com.spire.presentation.packages.spracs[] recoveredValue74 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u252D__u2544_();
                  com.spire.presentation.packages.spracs recoveredValue75 = recoveredValue74[2];
                  if (((java.lang.Object)(recoveredValue75)) == ((java.lang.Object)(arg1))) {
                     return (com.spire.presentation.packages.sprwur)(null);
                  } else {
                     com.spire.presentation.packages.spracs[] recoveredValue76 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u252D__u2544_();
                     com.spire.presentation.packages.spracs recoveredValue77 = recoveredValue76[1];
                     if (((java.lang.Object)(recoveredValue77)) != ((java.lang.Object)(arg0))) {
                        com.spire.presentation.packages.spracs[] recoveredValue78 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u252D__u2544_();
                        com.spire.presentation.packages.spracs recoveredValue79 = recoveredValue78[0];
                        if (((java.lang.Object)(recoveredValue79)) != ((java.lang.Object)(arg0))) {
                           return (com.spire.presentation.packages.sprwur)(null);
                        } else {
                           com.spire.presentation.packages.spracs[] recoveredValue80 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u252D__u2544_();
                           com.spire.presentation.packages.spracs recoveredValue81 = recoveredValue80[1];
                           if (!(((java.lang.Object)(recoveredValue81)) != ((java.lang.Object)(arg1)))) {
                              com.spire.presentation.packages.sprwur[] recoveredValue82 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                              com.spire.presentation.packages.sprwur recoveredValue83 = recoveredValue82[0];
                              return (com.spire.presentation.packages.sprwur)(recoveredValue83);
                           }
                           return (com.spire.presentation.packages.sprwur)(null);
                        }
                     } else {
                        com.spire.presentation.packages.spracs[] recoveredValue84 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u252D__u2544_();
                        com.spire.presentation.packages.spracs recoveredValue85 = recoveredValue84[0];
                        if (((java.lang.Object)(recoveredValue85)) == ((java.lang.Object)(arg1))) {
                           com.spire.presentation.packages.sprwur[] recoveredValue86 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                           com.spire.presentation.packages.sprwur recoveredValue87 = recoveredValue86[0];
                           return (com.spire.presentation.packages.sprwur)(recoveredValue87);
                        } else {
                           com.spire.presentation.packages.spracs[] recoveredValue88 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u252D__u2544_();
                           com.spire.presentation.packages.spracs recoveredValue89 = recoveredValue88[0];
                           if (((java.lang.Object)(recoveredValue89)) != ((java.lang.Object)(arg0))) {
                              return (com.spire.presentation.packages.sprwur)(null);
                           } else {
                              com.spire.presentation.packages.spracs[] recoveredValue90 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u252D__u2544_();
                              com.spire.presentation.packages.spracs recoveredValue91 = recoveredValue90[1];
                              if (!(((java.lang.Object)(recoveredValue91)) != ((java.lang.Object)(arg1)))) {
                                 com.spire.presentation.packages.sprwur[] recoveredValue92 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                                 com.spire.presentation.packages.sprwur recoveredValue93 = recoveredValue92[0];
                                 return (com.spire.presentation.packages.sprwur)(recoveredValue93);
                              }
                              return (com.spire.presentation.packages.sprwur)(null);
                           }
                        }
                     }
                  }
               }
            } else {
               com.spire.presentation.packages.spracs[] recoveredValue94 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u252D__u2544_();
               com.spire.presentation.packages.spracs recoveredValue95 = recoveredValue94[1];
               if (((java.lang.Object)(recoveredValue95)) == ((java.lang.Object)(arg1))) {
                  com.spire.presentation.packages.spracs[] recoveredValue96 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u252D__u2544_();
                  com.spire.presentation.packages.spracs recoveredValue97 = recoveredValue96[2];
                  if (((java.lang.Object)(recoveredValue97)) == ((java.lang.Object)(arg0))) {
                     return (com.spire.presentation.packages.sprwur)(null);
                  } else {
                     com.spire.presentation.packages.spracs[] recoveredValue98 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u252D__u2544_();
                     com.spire.presentation.packages.spracs recoveredValue99 = recoveredValue98[2];
                     if (((java.lang.Object)(recoveredValue99)) == ((java.lang.Object)(arg1))) {
                        return (com.spire.presentation.packages.sprwur)(null);
                     } else {
                        com.spire.presentation.packages.spracs[] recoveredValue100 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u252D__u2544_();
                        com.spire.presentation.packages.spracs recoveredValue101 = recoveredValue100[1];
                        if (((java.lang.Object)(recoveredValue101)) != ((java.lang.Object)(arg0))) {
                           com.spire.presentation.packages.spracs[] recoveredValue102 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u252D__u2544_();
                           com.spire.presentation.packages.spracs recoveredValue103 = recoveredValue102[0];
                           if (((java.lang.Object)(recoveredValue103)) != ((java.lang.Object)(arg0))) {
                              return (com.spire.presentation.packages.sprwur)(null);
                           } else {
                              com.spire.presentation.packages.spracs[] recoveredValue104 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u252D__u2544_();
                              com.spire.presentation.packages.spracs recoveredValue105 = recoveredValue104[1];
                              if (!(((java.lang.Object)(recoveredValue105)) != ((java.lang.Object)(arg1)))) {
                                 com.spire.presentation.packages.sprwur[] recoveredValue106 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                                 com.spire.presentation.packages.sprwur recoveredValue107 = recoveredValue106[0];
                                 return (com.spire.presentation.packages.sprwur)(recoveredValue107);
                              }
                              return (com.spire.presentation.packages.sprwur)(null);
                           }
                        } else {
                           com.spire.presentation.packages.spracs[] recoveredValue108 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u252D__u2544_();
                           com.spire.presentation.packages.spracs recoveredValue109 = recoveredValue108[0];
                           if (((java.lang.Object)(recoveredValue109)) == ((java.lang.Object)(arg1))) {
                              com.spire.presentation.packages.sprwur[] recoveredValue110 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                              com.spire.presentation.packages.sprwur recoveredValue111 = recoveredValue110[0];
                              return (com.spire.presentation.packages.sprwur)(recoveredValue111);
                           } else {
                              com.spire.presentation.packages.spracs[] recoveredValue112 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u252D__u2544_();
                              com.spire.presentation.packages.spracs recoveredValue113 = recoveredValue112[0];
                              if (((java.lang.Object)(recoveredValue113)) != ((java.lang.Object)(arg0))) {
                                 return (com.spire.presentation.packages.sprwur)(null);
                              } else {
                                 com.spire.presentation.packages.spracs[] recoveredValue114 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u252D__u2544_();
                                 com.spire.presentation.packages.spracs recoveredValue115 = recoveredValue114[1];
                                 if (!(((java.lang.Object)(recoveredValue115)) != ((java.lang.Object)(arg1)))) {
                                    com.spire.presentation.packages.sprwur[] recoveredValue116 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                                    com.spire.presentation.packages.sprwur recoveredValue117 = recoveredValue116[0];
                                    return (com.spire.presentation.packages.sprwur)(recoveredValue117);
                                 }
                                 return (com.spire.presentation.packages.sprwur)(null);
                              }
                           }
                        }
                     }
                  }
               } else {
                  com.spire.presentation.packages.spracs[] recoveredValue118 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u252D__u2544_();
                  com.spire.presentation.packages.spracs recoveredValue119 = recoveredValue118[0];
                  if (((java.lang.Object)(recoveredValue119)) != ((java.lang.Object)(arg0))) {
                     com.spire.presentation.packages.spracs[] recoveredValue120 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u252D__u2544_();
                     com.spire.presentation.packages.spracs recoveredValue121 = recoveredValue120[2];
                     if (((java.lang.Object)(recoveredValue121)) != ((java.lang.Object)(arg0))) {
                        return (com.spire.presentation.packages.sprwur)(null);
                     } else {
                        com.spire.presentation.packages.spracs[] recoveredValue122 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u252D__u2544_();
                        com.spire.presentation.packages.spracs recoveredValue123 = recoveredValue122[0];
                        if (!(((java.lang.Object)(recoveredValue123)) != ((java.lang.Object)(arg1)))) {
                           com.spire.presentation.packages.sprwur[] recoveredValue124 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                           com.spire.presentation.packages.sprwur recoveredValue125 = recoveredValue124[2];
                           return (com.spire.presentation.packages.sprwur)(recoveredValue125);
                        }
                        return (com.spire.presentation.packages.sprwur)(null);
                     }
                  } else {
                     com.spire.presentation.packages.spracs[] recoveredValue126 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u252D__u2544_();
                     com.spire.presentation.packages.spracs recoveredValue127 = recoveredValue126[2];
                     if (((java.lang.Object)(recoveredValue127)) == ((java.lang.Object)(arg1))) {
                        com.spire.presentation.packages.sprwur[] recoveredValue128 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                        com.spire.presentation.packages.sprwur recoveredValue129 = recoveredValue128[2];
                        return (com.spire.presentation.packages.sprwur)(recoveredValue129);
                     } else {
                        com.spire.presentation.packages.spracs[] recoveredValue130 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u252D__u2544_();
                        com.spire.presentation.packages.spracs recoveredValue131 = recoveredValue130[2];
                        if (((java.lang.Object)(recoveredValue131)) != ((java.lang.Object)(arg0))) {
                           return (com.spire.presentation.packages.sprwur)(null);
                        } else {
                           com.spire.presentation.packages.spracs[] recoveredValue132 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u252D__u2544_();
                           com.spire.presentation.packages.spracs recoveredValue133 = recoveredValue132[0];
                           if (!(((java.lang.Object)(recoveredValue133)) != ((java.lang.Object)(arg1)))) {
                              com.spire.presentation.packages.sprwur[] recoveredValue134 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                              com.spire.presentation.packages.sprwur recoveredValue135 = recoveredValue134[2];
                              return (com.spire.presentation.packages.sprwur)(recoveredValue135);
                           }
                           return (com.spire.presentation.packages.sprwur)(null);
                        }
                     }
                  }
               }
            }
         } else {
            com.spire.presentation.packages.spracs[] recoveredValue136 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u252D__u2544_();
            com.spire.presentation.packages.spracs recoveredValue137 = recoveredValue136[1];
            if (((java.lang.Object)(recoveredValue137)) != ((java.lang.Object)(arg0))) {
               com.spire.presentation.packages.spracs[] recoveredValue138 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u252D__u2544_();
               com.spire.presentation.packages.spracs recoveredValue139 = recoveredValue138[2];
               if (((java.lang.Object)(recoveredValue139)) != ((java.lang.Object)(arg0))) {
                  return (com.spire.presentation.packages.sprwur)(null);
               } else {
                  com.spire.presentation.packages.spracs[] recoveredValue140 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u252D__u2544_();
                  com.spire.presentation.packages.spracs recoveredValue141 = recoveredValue140[1];
                  if (!(((java.lang.Object)(recoveredValue141)) != ((java.lang.Object)(arg1)))) {
                     com.spire.presentation.packages.sprwur[] recoveredValue142 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                     com.spire.presentation.packages.sprwur recoveredValue143 = recoveredValue142[1];
                     return (com.spire.presentation.packages.sprwur)(recoveredValue143);
                  }
                  return (com.spire.presentation.packages.sprwur)(null);
               }
            } else {
               com.spire.presentation.packages.spracs[] recoveredValue144 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u252D__u2544_();
               com.spire.presentation.packages.spracs recoveredValue145 = recoveredValue144[2];
               if (((java.lang.Object)(recoveredValue145)) == ((java.lang.Object)(arg1))) {
                  com.spire.presentation.packages.sprwur[] recoveredValue146 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                  com.spire.presentation.packages.sprwur recoveredValue147 = recoveredValue146[1];
                  return (com.spire.presentation.packages.sprwur)(recoveredValue147);
               } else {
                  com.spire.presentation.packages.spracs[] recoveredValue148 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u252D__u2544_();
                  com.spire.presentation.packages.spracs recoveredValue149 = recoveredValue148[2];
                  if (((java.lang.Object)(recoveredValue149)) != ((java.lang.Object)(arg0))) {
                     return (com.spire.presentation.packages.sprwur)(null);
                  } else {
                     com.spire.presentation.packages.spracs[] recoveredValue150 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u252D__u2544_();
                     com.spire.presentation.packages.spracs recoveredValue151 = recoveredValue150[1];
                     if (!(((java.lang.Object)(recoveredValue151)) != ((java.lang.Object)(arg1)))) {
                        com.spire.presentation.packages.sprwur[] recoveredValue152 = ((com.spire.presentation.packages.sprkbs)(this)).spr_u3180__u2544_();
                        com.spire.presentation.packages.sprwur recoveredValue153 = recoveredValue152[1];
                        return (com.spire.presentation.packages.sprwur)(recoveredValue153);
                     }
                     return (com.spire.presentation.packages.sprwur)(null);
                  }
               }
            }
         }
      }
   }


   public spracs spr_u233C__u2546_/* $VF was: spr⌼╆ */(int i) {
      return this.spr_u252D__u2544_/* $VF was: spr┭╄ */()[(i + 2) % 3];
   }

   public int spr_uFEFF__u2014__u2546_/* $VF was: spr﻿—╆ */() {
      return this.spr_u203C_;
   }

   public sprlds spr_u2589__u2546_/* $VF was: spr▉╆ */() {
      if (this.spr_u2031_ == null) {
         this.spr_u2031_ = new sprlds(this);
      }

      return this.spr_u2031_;
   }
}
