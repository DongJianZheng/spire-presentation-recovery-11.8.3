package com.spire.presentation.packages;

import java.security.SecureRandom;
import java.util.Vector;

public class sprwla extends sprrma {
   private static final int spr_u2018_ = 64;
   private int spr_u2020_;
   private int spr_u203C_;
   public int[][] spr_u201D_;
   private int spr_u2031_;

   @Override
   public void spr_u25D0__u2020_(com.spire.presentation.packages.sprrma arg0) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprrma)(this)).spr_u2026_;
      int recoveredValue1 = ((com.spire.presentation.packages.sprrma)(arg0)).spr_u2026_;
      if (!(recoveredValue0 == recoveredValue1)) {
         java.lang.IllegalArgumentException recoveredValue5 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprkyca.spr_u2156__u201C_((java.lang.String)(("yK\fcxd[aZ#]bS}Ky[NqOslJ\u007fWu\u0004-|<\u001ee_~\u001el\u001eiWkXhLhPy\u001ei[jLh[-_cZ-JeK~\u001en_cPbJ-\\h\u001enQ{[\u007fJhZ-Jb\u001f"))))));
         throw recoveredValue5;
      }
      int recoveredValue6 = ((com.spire.presentation.packages.sprrma)(this)).spr_u2026_;
      com.spire.presentation.packages.sprhua[] recoveredValue7 = new com.spire.presentation.packages.sprhua[recoveredValue6];
      com.spire.presentation.packages.sprhua[] recoveredValue8 = recoveredValue7;
      int recoveredValue9 = 0;
      int recoveredValue10 = (int)(recoveredValue9);
      int recoveredValue11 = (int)(0);
      looprecoveredValue12: while (true) {
         int recoveredValue13 = ((com.spire.presentation.packages.sprrma)(this)).spr_u2026_;
         if (recoveredValue11 >= recoveredValue13) {
            looprecoveredValue14: while (true) {
               com.spire.presentation.packages.sprhua recoveredValue15 = ((com.spire.presentation.packages.sprrma)(this)).spr_u2031_;
               com.spire.presentation.packages.spryua recoveredValue16 = ((com.spire.presentation.packages.sprrma)(arg0)).spr_u257D__u2021_((com.spire.presentation.packages.sprhua)(recoveredValue15));
               com.spire.presentation.packages.spryua recoveredValue17 = recoveredValue16;
               boolean recoveredValue18 = ((com.spire.presentation.packages.spryua)(recoveredValue16)).spr_u21AE_();
               if ((recoveredValue18 ? 1 : 0) != 0) {
                  continue looprecoveredValue14;
               } else {
                  int recoveredValue19 = ((com.spire.presentation.packages.sprrma)(this)).spr_u2026_;
                  com.spire.presentation.packages.spryoa[] recoveredValue20 = new com.spire.presentation.packages.spryoa[recoveredValue19];
                  com.spire.presentation.packages.spryoa[] recoveredValue21 = recoveredValue20;
                  java.lang.Object recoveredValue22 = ((com.spire.presentation.packages.spryua)(recoveredValue17)).clone();
                  com.spire.presentation.packages.spryua recoveredValue23 = (com.spire.presentation.packages.spryua)((java.lang.Object)(recoveredValue22));
                  ((java.lang.Object[])(recoveredValue20))[0] = recoveredValue23;
                  int recoveredValue24 = 1;
                  int recoveredValue25 = (int)(recoveredValue24);
                  int recoveredValue26 = (int)(1);
                  looprecoveredValue27: while (true) {
                     int recoveredValue28 = ((com.spire.presentation.packages.sprrma)(this)).spr_u2026_;
                     if (recoveredValue26 >= recoveredValue28) {
                        int recoveredValue29 = 0;
                        int recoveredValue30 = (int)(recoveredValue29);
                        int recoveredValue31 = (int)(0);
                        looprecoveredValue32: while (true) {
                           int recoveredValue33 = ((com.spire.presentation.packages.sprrma)(this)).spr_u2026_;
                           if (recoveredValue31 >= recoveredValue33) {
                              java.util.Vector recoveredValue34 = ((com.spire.presentation.packages.sprrma)(this)).spr_u201D_;
                              ((java.util.Vector)(recoveredValue34)).addElement((java.lang.Object)(arg0));
                              java.util.Vector recoveredValue35 = ((com.spire.presentation.packages.sprrma)(this)).spr_u203C_;
                              ((java.util.Vector)(recoveredValue35)).addElement((java.lang.Object)(recoveredValue8));
                              java.util.Vector recoveredValue36 = ((com.spire.presentation.packages.sprrma)(arg0)).spr_u201D_;
                              ((java.util.Vector)(recoveredValue36)).addElement((java.lang.Object)(this));
                              java.util.Vector recoveredValue37 = ((com.spire.presentation.packages.sprrma)(arg0)).spr_u203C_;
                              com.spire.presentation.packages.sprhua[] recoveredValue38 = ((com.spire.presentation.packages.sprwla)(this)).spr_u232B__u2020_((com.spire.presentation.packages.sprhua[])(recoveredValue8));
                              ((java.util.Vector)(recoveredValue37)).addElement((java.lang.Object)(recoveredValue38));
                              return;
                           } else {
                              int recoveredValue39 = 0;
                              int recoveredValue40 = (int)(recoveredValue39);
                              int recoveredValue41 = (int)(0);
                              looprecoveredValue42: while (true) {
                                 int recoveredValue43 = ((com.spire.presentation.packages.sprrma)(this)).spr_u2026_;
                                 if (recoveredValue41 >= recoveredValue43) {
                                    int recoveredValue44 = recoveredValue30 + (1);
                                    int recoveredValue45 = (int)(recoveredValue44);
                                    int recoveredValue46 = (int)(recoveredValue44);
                                    recoveredValue30 = recoveredValue45;
                                    recoveredValue31 = recoveredValue46;
                                    continue looprecoveredValue32;
                                 } else {
                                    com.spire.presentation.packages.spryoa recoveredValue47 = recoveredValue21[recoveredValue30];
                                    boolean recoveredValue48 = ((com.spire.presentation.packages.spryua)(recoveredValue47)).spr_u2444__u2020_((int)(recoveredValue40));
                                    if ((recoveredValue48 ? 1 : 0) == 0) {
                                       int recoveredValue49 = recoveredValue40 + (1);
                                       int recoveredValue50 = (int)(recoveredValue49);
                                       int recoveredValue51 = (int)(recoveredValue49);
                                       recoveredValue40 = recoveredValue50;
                                       recoveredValue41 = recoveredValue51;
                                       continue looprecoveredValue42;
                                    } else {
                                       int recoveredValue52 = ((com.spire.presentation.packages.sprrma)(this)).spr_u2026_;
                                       int recoveredValue53 = (recoveredValue52 - recoveredValue40);
                                       int recoveredValue54 = (recoveredValue53 - 1);
                                       com.spire.presentation.packages.sprhua recoveredValue55 = recoveredValue8[recoveredValue54];
                                       int recoveredValue56 = ((com.spire.presentation.packages.sprrma)(this)).spr_u2026_;
                                       int recoveredValue57 = (recoveredValue56 - recoveredValue30);
                                       int recoveredValue58 = (recoveredValue57 - 1);
                                       ((com.spire.presentation.packages.sprhua)(recoveredValue55)).spr_u233A__u2046_((int)(recoveredValue58));
                                       int recoveredValue59 = recoveredValue40 + (1);
                                       int recoveredValue60 = (int)(recoveredValue59);
                                       int recoveredValue61 = (int)(recoveredValue59);
                                       recoveredValue40 = recoveredValue60;
                                       recoveredValue41 = recoveredValue61;
                                       continue looprecoveredValue42;
                                    }
                                 }
                              }
                           }
                        }
                     } else {
                        int recoveredValue62 = (recoveredValue25 - 1);
                        com.spire.presentation.packages.spryoa recoveredValue63 = recoveredValue21[recoveredValue62];
                        com.spire.presentation.packages.spryua recoveredValue64 = ((com.spire.presentation.packages.spryua)(recoveredValue63)).spr_u2584__u2021_();
                        int recoveredValue65 = recoveredValue25 + (1);
                        ((java.lang.Object[])(recoveredValue21))[recoveredValue25] = recoveredValue64;
                        int recoveredValue66 = (int)(recoveredValue65);
                        int recoveredValue67 = (int)(recoveredValue65);
                        recoveredValue25 = recoveredValue66;
                        recoveredValue26 = recoveredValue67;
                        continue looprecoveredValue27;
                     }
                  }
               }
            }
         } else {
            com.spire.presentation.packages.sprhua recoveredValue70 = new com.spire.presentation.packages.sprhua((int)((((com.spire.presentation.packages.sprrma)(this)).spr_u2026_)));
            int recoveredValue71 = recoveredValue10 + (1);
            ((java.lang.Object[])(recoveredValue8))[recoveredValue10] = recoveredValue70;
            int recoveredValue72 = (int)(recoveredValue71);
            int recoveredValue73 = (int)(recoveredValue71);
            recoveredValue10 = recoveredValue72;
            recoveredValue11 = recoveredValue73;
            continue looprecoveredValue12;
         }
      }
   }

   @Override
   public void spr_u2546__u2020_() {
      int recoveredValue0 = ((com.spire.presentation.packages.sprwla)(this)).spr_u2031_;
      if (!(recoveredValue0 != 1)) {
         com.spire.presentation.packages.sprhua recoveredValue6 = new com.spire.presentation.packages.sprhua((int)((((((com.spire.presentation.packages.sprrma)(this)).spr_u2026_) + 1))), (java.lang.String)((com.spire.presentation.packages.sprkyca.spr_u2156__u201C_((java.lang.String)(("\u007fAr"))))));
         ((com.spire.presentation.packages.sprrma)(this)).spr_u2031_ = recoveredValue6;
         return;
      }
      int recoveredValue7 = ((com.spire.presentation.packages.sprwla)(this)).spr_u2031_;
      if (recoveredValue7 != 2) {
         return;
      } else {
         com.spire.presentation.packages.sprhua recoveredValue13 = new com.spire.presentation.packages.sprhua((int)((((((com.spire.presentation.packages.sprrma)(this)).spr_u2026_) + 1))), (java.lang.String)((com.spire.presentation.packages.sprqte.spr_u2156__u201C_((java.lang.String)(("\u0006|\f"))))));
         com.spire.presentation.packages.sprhua recoveredValue14 = recoveredValue13;
         com.spire.presentation.packages.sprhua recoveredValue19 = new com.spire.presentation.packages.sprhua((int)((((((com.spire.presentation.packages.sprrma)(this)).spr_u2026_) + 1))), (java.lang.String)(("X")));
         com.spire.presentation.packages.sprhua recoveredValue20 = recoveredValue19;
         ((com.spire.presentation.packages.sprhua)(recoveredValue20)).spr_u2023__u2042_((com.spire.presentation.packages.sprhua)(recoveredValue14));
         int recoveredValue21 = 1;
         com.spire.presentation.packages.sprhua recoveredValue22 = (com.spire.presentation.packages.sprhua)(recoveredValue14);
         com.spire.presentation.packages.sprhua recoveredValue23 = (com.spire.presentation.packages.sprhua)(recoveredValue20);
         int recoveredValue24 = (int)(recoveredValue21);
         int recoveredValue25 = (int)(1);
         looprecoveredValue26: while (true) {
            int recoveredValue27 = ((com.spire.presentation.packages.sprrma)(this)).spr_u2026_;
            if (recoveredValue25 >= recoveredValue27) {
               ((com.spire.presentation.packages.sprrma)(this)).spr_u2031_ = recoveredValue23;
               return;
            } else {
               com.spire.presentation.packages.sprhua recoveredValue28 = recoveredValue22;
               com.spire.presentation.packages.sprhua recoveredValue29 = recoveredValue23;
               com.spire.presentation.packages.sprhua recoveredValue30 = ((com.spire.presentation.packages.sprhua)(recoveredValue23)).spr_u258A__u2046_();
               int recoveredValue31 = recoveredValue24 + (1);
               com.spire.presentation.packages.sprhua recoveredValue32 = recoveredValue30;
               ((com.spire.presentation.packages.sprhua)(recoveredValue30)).spr_u2023__u2042_((com.spire.presentation.packages.sprhua)(recoveredValue28));
               com.spire.presentation.packages.sprhua recoveredValue33 = (com.spire.presentation.packages.sprhua)(recoveredValue29);
               com.spire.presentation.packages.sprhua recoveredValue34 = (com.spire.presentation.packages.sprhua)(recoveredValue32);
               int recoveredValue35 = (int)(recoveredValue31);
               int recoveredValue36 = (int)(recoveredValue31);
               recoveredValue22 = recoveredValue33;
               recoveredValue23 = recoveredValue34;
               recoveredValue24 = recoveredValue35;
               recoveredValue25 = recoveredValue36;
               continue looprecoveredValue26;
            }
         }
      }
   }

   public int spr_u3028__u2021_/* $VF was: spr〨‡ */() {
      return this.spr_u2020_;
   }

   @Override
   public com.spire.presentation.packages.spryua spr_u257D__u2021_(com.spire.presentation.packages.sprhua arg0) {
      com.spire.presentation.packages.sprnma recoveredValue1 = new com.spire.presentation.packages.sprnma((com.spire.presentation.packages.sprhua)(arg0), (com.spire.presentation.packages.sprrma)(this));
      com.spire.presentation.packages.sprnma recoveredValue2 = recoveredValue1;
      int recoveredValue3 = ((com.spire.presentation.packages.sprnma)(recoveredValue1)).spr_u2528_();
      int recoveredValue4 = recoveredValue3;
      com.spire.presentation.packages.sprnma recoveredValue5 = (com.spire.presentation.packages.sprnma)(recoveredValue2);
      int recoveredValue6 = (int)(recoveredValue4);
      int recoveredValue7 = (int)(recoveredValue3);
      looprecoveredValue8: while (true) {
         if (recoveredValue7 <= 1) {
            com.spire.presentation.packages.spryua recoveredValue9 = ((com.spire.presentation.packages.sprnma)(recoveredValue5)).spr_u2517__u2020_((int)(0));
            return (com.spire.presentation.packages.spryua)(recoveredValue9);
         } else {
            int recoveredValue10 = (int)(recoveredValue6);
            looprecoveredValue11: while (true) {
               com.spire.presentation.packages.sprsta recoveredValue15 = new com.spire.presentation.packages.sprsta((com.spire.presentation.packages.sprwla)(this), (java.security.SecureRandom)((new java.security.SecureRandom())));
               com.spire.presentation.packages.sprsta recoveredValue16 = recoveredValue15;
               com.spire.presentation.packages.sprnma recoveredValue19 = new com.spire.presentation.packages.sprnma((int)(2), (com.spire.presentation.packages.spryua)((com.spire.presentation.packages.sprsta.spr_u2327__u2042_((com.spire.presentation.packages.sprwla)(this)))));
               com.spire.presentation.packages.sprnma recoveredValue20 = recoveredValue19;
               ((com.spire.presentation.packages.sprnma)(recoveredValue19)).spr_u2158__u2021_((int)(1), (com.spire.presentation.packages.spryua)(recoveredValue16));
               com.spire.presentation.packages.sprnma recoveredValue22 = new com.spire.presentation.packages.sprnma((com.spire.presentation.packages.sprnma)(recoveredValue20));
               com.spire.presentation.packages.sprnma recoveredValue23 = recoveredValue22;
               int recoveredValue24 = 1;
               com.spire.presentation.packages.sprnma recoveredValue25 = (com.spire.presentation.packages.sprnma)(recoveredValue23);
               int recoveredValue26 = (int)(recoveredValue24);
               int recoveredValue27 = (int)(1);
               looprecoveredValue28: while (true) {
                  int recoveredValue29 = ((com.spire.presentation.packages.sprrma)(this)).spr_u2026_;
                  int recoveredValue30 = (recoveredValue29 - 1);
                  if (recoveredValue27 > recoveredValue30) {
                     com.spire.presentation.packages.sprnma recoveredValue31 = ((com.spire.presentation.packages.sprnma)(recoveredValue25)).spr_u252F__u2020_((com.spire.presentation.packages.sprnma)(recoveredValue5));
                     com.spire.presentation.packages.sprnma recoveredValue32 = recoveredValue31;
                     int recoveredValue33 = ((com.spire.presentation.packages.sprnma)(recoveredValue32)).spr_u2528_();
                     int recoveredValue34 = recoveredValue33;
                     int recoveredValue35 = ((com.spire.presentation.packages.sprnma)(recoveredValue5)).spr_u2528_();
                     int recoveredValue36 = recoveredValue35;
                     if (recoveredValue34 == 0) {
                        int recoveredValue37 = (int)(recoveredValue36);
                        recoveredValue10 = recoveredValue37;
                        continue looprecoveredValue11;
                     } else {
                        if (recoveredValue34 == recoveredValue36) {
                           int recoveredValue38 = (int)(recoveredValue36);
                           recoveredValue10 = recoveredValue38;
                           continue looprecoveredValue11;
                        } else {
                           int recoveredValue39 = (recoveredValue34 << 1);
                           if (recoveredValue39 <= recoveredValue36) {
                              com.spire.presentation.packages.sprnma recoveredValue41 = new com.spire.presentation.packages.sprnma((com.spire.presentation.packages.sprnma)(recoveredValue32));
                              com.spire.presentation.packages.sprnma recoveredValue42 = recoveredValue41;
                              int recoveredValue43 = ((com.spire.presentation.packages.sprnma)(recoveredValue41)).spr_u2528_();
                              int recoveredValue44 = recoveredValue43;
                              com.spire.presentation.packages.sprnma recoveredValue45 = (com.spire.presentation.packages.sprnma)(recoveredValue42);
                              int recoveredValue46 = (int)(recoveredValue44);
                              int recoveredValue47 = (int)(recoveredValue43);
                              recoveredValue5 = recoveredValue45;
                              recoveredValue6 = recoveredValue46;
                              recoveredValue7 = recoveredValue47;
                              continue looprecoveredValue8;
                           } else {
                              com.spire.presentation.packages.sprnma recoveredValue48 = ((com.spire.presentation.packages.sprnma)(recoveredValue5)).spr_u232E__u2020_((com.spire.presentation.packages.sprnma)(recoveredValue32));
                              com.spire.presentation.packages.sprnma recoveredValue49 = recoveredValue48;
                              int recoveredValue50 = ((com.spire.presentation.packages.sprnma)(recoveredValue48)).spr_u2528_();
                              int recoveredValue51 = recoveredValue50;
                              com.spire.presentation.packages.sprnma recoveredValue52 = (com.spire.presentation.packages.sprnma)(recoveredValue49);
                              int recoveredValue53 = (int)(recoveredValue51);
                              int recoveredValue54 = (int)(recoveredValue50);
                              recoveredValue5 = recoveredValue52;
                              recoveredValue6 = recoveredValue53;
                              recoveredValue7 = recoveredValue54;
                              continue looprecoveredValue8;
                           }
                        }
                     }
                  } else {
                     com.spire.presentation.packages.sprnma recoveredValue55 = ((com.spire.presentation.packages.sprnma)(recoveredValue25)).spr_u258E__u2021_((com.spire.presentation.packages.sprnma)(recoveredValue25), (com.spire.presentation.packages.sprnma)(recoveredValue5));
                     com.spire.presentation.packages.sprnma recoveredValue56 = recoveredValue55;
                     int recoveredValue57 = recoveredValue26 + (1);
                     com.spire.presentation.packages.sprnma recoveredValue58 = ((com.spire.presentation.packages.sprnma)(recoveredValue55)).spr_u2449__u2020_((com.spire.presentation.packages.sprnma)(recoveredValue20));
                     com.spire.presentation.packages.sprnma recoveredValue59 = recoveredValue58;
                     com.spire.presentation.packages.sprnma recoveredValue60 = (com.spire.presentation.packages.sprnma)(recoveredValue59);
                     int recoveredValue61 = (int)(recoveredValue57);
                     int recoveredValue62 = (int)(recoveredValue57);
                     recoveredValue25 = recoveredValue60;
                     recoveredValue26 = recoveredValue61;
                     recoveredValue27 = recoveredValue62;
                     continue looprecoveredValue28;
                  }
               }
            }
         }
      }
   }

   public int spr_u21A0__u2020_/* $VF was: spr↠† */() {
      return this.spr_u203C_;
   }

   public int[][] spr_u232C__u2020_/* $VF was: spr⌬† */(int[][] aint) {
      int[][] aint1 = new int[this.spr_u2026_][this.spr_u2026_];
      aint1 = aint;
      int[][] aint2 = new int[this.spr_u2026_][this.spr_u2026_];

      int i;
      for (int j1 = i = 0; j1 < this.spr_u2026_; j1 = i) {
         aint2[i][i++] = 1;
      }

      int j;
      for (int k = i = 0; k < this.spr_u2026_; k = ++i) {
         for (int l = j = i; l < this.spr_u2026_; l = j) {
            int[] aint3 = aint1[this.spr_u2026_ - 1 - i];
            int i1 = j;
            int k1 = aint1[i][i];
            j++;
            aint3[i1] = k1;
         }
      }

      return (int[][])null;
   }

   

   private void spr_u2588__u2021_() throws java.lang.RuntimeException {
      int recoveredValue0 = ((com.spire.presentation.packages.sprrma)(this)).spr_u2026_;
      int recoveredValue1 = (recoveredValue0 & 7);
      if (!(recoveredValue1 != 0)) {
         java.lang.RuntimeException recoveredValue5 = new java.lang.RuntimeException((java.lang.String)((com.spire.presentation.packages.sprqte.spr_u2156__u201C_((java.lang.String)(("\u001dZ,\u0012,J=W'A ]'\u0012-W.@,Wi[:\u0012-[?[:[+^,\u0012+Ki\nh"))))));
         throw recoveredValue5;
      }
      int recoveredValue6 = 0;
      int recoveredValue7 = 0;
      ((com.spire.presentation.packages.sprwla)(this)).spr_u2031_ = 1;
      int recoveredValue8 = 0;
      int recoveredValue9 = (int)(recoveredValue6);
      int recoveredValue10 = (int)(recoveredValue7);
      int recoveredValue11 = (int)(recoveredValue8);
      int recoveredValue12 = (int)(0);
      looprecoveredValue13: while (true) {
         if (recoveredValue12 == 1) {
            int recoveredValue14 = ((com.spire.presentation.packages.sprwla)(this)).spr_u2031_;
            int recoveredValue15 = (recoveredValue14 - 1);
            ((com.spire.presentation.packages.sprwla)(this)).spr_u2031_ = recoveredValue15;
            int recoveredValue16 = ((com.spire.presentation.packages.sprwla)(this)).spr_u2031_;
            if (recoveredValue16 != 1) {
               return;
            } else {
               int recoveredValue17 = ((com.spire.presentation.packages.sprrma)(this)).spr_u2026_;
               int recoveredValue18 = (recoveredValue17 << 1);
               int recoveredValue19 = (recoveredValue18 + 1);
               int recoveredValue20 = recoveredValue19;
               boolean recoveredValue21 = com.spire.presentation.packages.sprzma.spr_u2593__u2020_((int)(recoveredValue19));
               if ((recoveredValue21 ? 1 : 0) == 0) {
                  return;
               } else {
                  int recoveredValue22 = com.spire.presentation.packages.sprzma.spr_uFEFF__u2014__u2020_((int)(2), (int)(recoveredValue20));
                  int recoveredValue23 = recoveredValue22;
                  int recoveredValue24 = ((com.spire.presentation.packages.sprrma)(this)).spr_u2026_;
                  int recoveredValue25 = (recoveredValue24 << 1);
                  int recoveredValue26 = (recoveredValue25 / recoveredValue23);
                  int recoveredValue27 = ((com.spire.presentation.packages.sprrma)(this)).spr_u2026_;
                  int recoveredValue28 = com.spire.presentation.packages.sprzma.spr_u2593__u2021_((int)(recoveredValue26), (int)(recoveredValue27));
                  int recoveredValue29 = recoveredValue28;
                  if (recoveredValue28 != 1) {
                     return;
                  } else {
                     int recoveredValue30 = ((com.spire.presentation.packages.sprwla)(this)).spr_u2031_;
                     int recoveredValue31 = (recoveredValue30 + 1);
                     ((com.spire.presentation.packages.sprwla)(this)).spr_u2031_ = recoveredValue31;
                     return;
                  }
               }
            }
         } else {
            int recoveredValue32 = ((com.spire.presentation.packages.sprwla)(this)).spr_u2031_;
            int recoveredValue33 = ((com.spire.presentation.packages.sprrma)(this)).spr_u2026_;
            int recoveredValue34 = (recoveredValue32 * recoveredValue33);
            int recoveredValue35 = (recoveredValue34 + 1);
            int recoveredValue36 = recoveredValue35;
            boolean recoveredValue37 = com.spire.presentation.packages.sprzma.spr_u2593__u2020_((int)(recoveredValue35));
            if ((recoveredValue37 ? 1 : 0) == 0) {
               int recoveredValue38 = ((com.spire.presentation.packages.sprwla)(this)).spr_u2031_;
               int recoveredValue39 = (recoveredValue38 + 1);
               ((com.spire.presentation.packages.sprwla)(this)).spr_u2031_ = recoveredValue39;
               int recoveredValue40 = (int)(recoveredValue36);
               int recoveredValue41 = (int)(recoveredValue10);
               int recoveredValue42 = (int)(recoveredValue11);
               int recoveredValue43 = (int)(recoveredValue11);
               recoveredValue9 = recoveredValue40;
               recoveredValue10 = recoveredValue41;
               recoveredValue11 = recoveredValue42;
               recoveredValue12 = recoveredValue43;
               continue looprecoveredValue13;
            } else {
               int recoveredValue44 = com.spire.presentation.packages.sprzma.spr_uFEFF__u2014__u2020_((int)(2), (int)(recoveredValue36));
               int recoveredValue45 = recoveredValue44;
               int recoveredValue46 = ((com.spire.presentation.packages.sprwla)(this)).spr_u2031_;
               int recoveredValue47 = ((com.spire.presentation.packages.sprrma)(this)).spr_u2026_;
               int recoveredValue48 = (recoveredValue46 * recoveredValue47);
               int recoveredValue49 = (recoveredValue48 / recoveredValue45);
               int recoveredValue50 = ((com.spire.presentation.packages.sprrma)(this)).spr_u2026_;
               int recoveredValue51 = com.spire.presentation.packages.sprzma.spr_u2593__u2021_((int)(recoveredValue49), (int)(recoveredValue50));
               int recoveredValue52 = recoveredValue51;
               int recoveredValue53 = ((com.spire.presentation.packages.sprwla)(this)).spr_u2031_;
               int recoveredValue54 = (recoveredValue53 + 1);
               ((com.spire.presentation.packages.sprwla)(this)).spr_u2031_ = recoveredValue54;
               int recoveredValue55 = (int)(recoveredValue36);
               int recoveredValue56 = (int)(recoveredValue45);
               int recoveredValue57 = (int)(recoveredValue52);
               int recoveredValue58 = (int)(recoveredValue52);
               recoveredValue9 = recoveredValue55;
               recoveredValue10 = recoveredValue56;
               recoveredValue11 = recoveredValue57;
               recoveredValue12 = recoveredValue58;
               continue looprecoveredValue13;
            }
         }
      }
   }

   private void spr_u253D__u2020_() {
      int recoveredValue0 = ((com.spire.presentation.packages.sprwla)(this)).spr_u2031_;
      int recoveredValue1 = (recoveredValue0 & 7);
      if (recoveredValue1 == 0) {
         java.lang.RuntimeException recoveredValue5 = new java.lang.RuntimeException((java.lang.String)((com.spire.presentation.packages.sprqte.spr_u2156__u201C_((java.lang.String)(("+[:Z,@i\\<@iT<W;\u0012\u000eS<A:A*Z,\u0012\u0007];_(^+S:W'\u0012 _9^,_,\\=[,@="))))));
         throw recoveredValue5;
      } else {
         int recoveredValue6 = ((com.spire.presentation.packages.sprwla)(this)).spr_u2031_;
         int recoveredValue7 = ((com.spire.presentation.packages.sprrma)(this)).spr_u2026_;
         int recoveredValue8 = (recoveredValue6 * recoveredValue7);
         int recoveredValue9 = (recoveredValue8 + 1);
         int recoveredValue10 = recoveredValue9;
         int[] recoveredValue11 = new int[recoveredValue9];
         int[] recoveredValue12 = recoveredValue11;
         int recoveredValue13 = ((com.spire.presentation.packages.sprwla)(this)).spr_u2031_;
         int recoveredValue25;
         joinrecoveredValue14: {
   if (recoveredValue13 != 1) {
            int recoveredValue15 = ((com.spire.presentation.packages.sprwla)(this)).spr_u2031_;
            if (recoveredValue15 != 2) {
               int recoveredValue16 = ((com.spire.presentation.packages.sprwla)(this)).spr_u2031_;
               int recoveredValue17 = this.spr_u2586__u2020_((int)(recoveredValue16), (int)(recoveredValue10));
               int recoveredValue18 = recoveredValue17;
               recoveredValue25 = (int)(recoveredValue18);
               break joinrecoveredValue14;
            } else {
               int recoveredValue20 = (recoveredValue10 - 1);
               int recoveredValue21 = recoveredValue20;
               recoveredValue25 = (int)(recoveredValue21);
               break joinrecoveredValue14;
            }
         } else {
            int recoveredValue23 = 1;
            recoveredValue25 = (int)(recoveredValue23);
            break joinrecoveredValue14;
         }
         }
         int recoveredValue26 = 1;
         int recoveredValue27 = 0;
         int recoveredValue28 = (int)(recoveredValue26);
         int recoveredValue29 = (int)(recoveredValue27);
         int recoveredValue30 = (int)(0);
         looprecoveredValue31: while (true) {
            int recoveredValue32 = ((com.spire.presentation.packages.sprwla)(this)).spr_u2031_;
            if (recoveredValue30 >= recoveredValue32) {
               int recoveredValue33 = ((com.spire.presentation.packages.sprwla)(this)).spr_u2031_;
               if (recoveredValue33 != 1) {
                  int recoveredValue34 = ((com.spire.presentation.packages.sprwla)(this)).spr_u2031_;
                  if (recoveredValue34 != 2) {
                     java.lang.RuntimeException recoveredValue38 = new java.lang.RuntimeException((java.lang.String)((com.spire.presentation.packages.sprkyca.spr_u2156__u201C_((java.lang.String)(("QcRt\u001eyG}[-\u000f-Q\u007f\u001eyG}[-\f-W`Na[`[cJhZ"))))));
                     throw recoveredValue38;
                  } else {
                     int recoveredValue39 = 1;
                     int recoveredValue40 = (int)(recoveredValue39);
                     int recoveredValue41 = (int)(1);
                     looprecoveredValue42: while (true) {
                        int recoveredValue43 = (recoveredValue10 - 1);
                        if (recoveredValue41 >= recoveredValue43) {
                           return;
                        } else {
                           int[][] recoveredValue44 = ((com.spire.presentation.packages.sprwla)(this)).spr_u201D_;
                           int recoveredValue45 = (recoveredValue40 + 1);
                           int recoveredValue46 = recoveredValue12[recoveredValue45];
                           int[] recoveredValue47 = recoveredValue44[recoveredValue46];
                           int recoveredValue48 = recoveredValue47[0];
                           joinrecoveredValue49: {
                     if (recoveredValue48 != -1) {
                              int[][] recoveredValue50 = ((com.spire.presentation.packages.sprwla)(this)).spr_u201D_;
                              int recoveredValue51 = (recoveredValue40 + 1);
                              int recoveredValue52 = recoveredValue12[recoveredValue51];
                              int[] recoveredValue53 = recoveredValue50[recoveredValue52];
                              int recoveredValue54 = (recoveredValue10 - recoveredValue40);
                              int recoveredValue55 = recoveredValue12[recoveredValue54];
                              recoveredValue53[1] = recoveredValue55;
                              
                              break joinrecoveredValue49;
                           } else {
                              int[][] recoveredValue57 = ((com.spire.presentation.packages.sprwla)(this)).spr_u201D_;
                              int recoveredValue58 = (recoveredValue40 + 1);
                              int recoveredValue59 = recoveredValue12[recoveredValue58];
                              int[] recoveredValue60 = recoveredValue57[recoveredValue59];
                              int recoveredValue61 = (recoveredValue10 - recoveredValue40);
                              int recoveredValue62 = recoveredValue12[recoveredValue61];
                              recoveredValue60[0] = recoveredValue62;
                              
                              break joinrecoveredValue49;
                           }
                           }
                           int recoveredValue64 = recoveredValue40 + (1);
                           int recoveredValue65 = (int)(recoveredValue64);
                           int recoveredValue66 = (int)(recoveredValue64);
                           recoveredValue40 = recoveredValue65;
                           recoveredValue41 = recoveredValue66;
                           continue looprecoveredValue42;
                        }
                     }
                  }
               } else {
                  int recoveredValue67 = 1;
                  int recoveredValue68 = (int)(recoveredValue67);
                  int recoveredValue69 = (int)(1);
                  looprecoveredValue70: while (true) {
                     int recoveredValue71 = (recoveredValue10 - 1);
                     if (recoveredValue69 >= recoveredValue71) {
                        int recoveredValue72 = ((com.spire.presentation.packages.sprrma)(this)).spr_u2026_;
                        int recoveredValue73 = (recoveredValue72 >> 1);
                        int recoveredValue74 = recoveredValue73;
                        int recoveredValue75 = 1;
                        int recoveredValue76 = (int)(recoveredValue75);
                        int recoveredValue77 = (int)(1);
                        looprecoveredValue78: while (true) {
                           if (recoveredValue77 > recoveredValue74) {
                              return;
                           } else {
                              int[][] recoveredValue79 = ((com.spire.presentation.packages.sprwla)(this)).spr_u201D_;
                              int recoveredValue80 = (recoveredValue76 - 1);
                              int[] recoveredValue81 = recoveredValue79[recoveredValue80];
                              int recoveredValue82 = recoveredValue81[0];
                              joinrecoveredValue83: {
                        if (recoveredValue82 != -1) {
                                 int[][] recoveredValue84 = ((com.spire.presentation.packages.sprwla)(this)).spr_u201D_;
                                 int recoveredValue85 = (recoveredValue76 - 1);
                                 int[] recoveredValue86 = recoveredValue84[recoveredValue85];
                                 int recoveredValue87 = (recoveredValue74 + recoveredValue76);
                                 int recoveredValue88 = (recoveredValue87 - 1);
                                 recoveredValue86[1] = recoveredValue88;
                                 
                                 break joinrecoveredValue83;
                              } else {
                                 int[][] recoveredValue90 = ((com.spire.presentation.packages.sprwla)(this)).spr_u201D_;
                                 int recoveredValue91 = (recoveredValue76 - 1);
                                 int[] recoveredValue92 = recoveredValue90[recoveredValue91];
                                 int recoveredValue93 = (recoveredValue74 + recoveredValue76);
                                 int recoveredValue94 = (recoveredValue93 - 1);
                                 recoveredValue92[0] = recoveredValue94;
                                 
                                 break joinrecoveredValue83;
                              }
                              }
                              int[][] recoveredValue96 = ((com.spire.presentation.packages.sprwla)(this)).spr_u201D_;
                              int recoveredValue97 = (recoveredValue74 + recoveredValue76);
                              int recoveredValue98 = (recoveredValue97 - 1);
                              int[] recoveredValue99 = recoveredValue96[recoveredValue98];
                              int recoveredValue100 = recoveredValue99[0];
                              joinrecoveredValue101: {
                        if (recoveredValue100 != -1) {
                                 int[][] recoveredValue102 = ((com.spire.presentation.packages.sprwla)(this)).spr_u201D_;
                                 int recoveredValue103 = (recoveredValue74 + recoveredValue76);
                                 int recoveredValue104 = (recoveredValue103 - 1);
                                 int[] recoveredValue105 = recoveredValue102[recoveredValue104];
                                 int recoveredValue106 = (recoveredValue76 - 1);
                                 recoveredValue105[1] = recoveredValue106;
                                 
                                 break joinrecoveredValue101;
                              } else {
                                 int[][] recoveredValue108 = ((com.spire.presentation.packages.sprwla)(this)).spr_u201D_;
                                 int recoveredValue109 = (recoveredValue74 + recoveredValue76);
                                 int recoveredValue110 = (recoveredValue109 - 1);
                                 int[] recoveredValue111 = recoveredValue108[recoveredValue110];
                                 int recoveredValue112 = (recoveredValue76 - 1);
                                 recoveredValue111[0] = recoveredValue112;
                                 
                                 break joinrecoveredValue101;
                              }
                              }
                              int recoveredValue114 = recoveredValue76 + (1);
                              int recoveredValue115 = (int)(recoveredValue114);
                              int recoveredValue116 = (int)(recoveredValue114);
                              recoveredValue76 = recoveredValue115;
                              recoveredValue77 = recoveredValue116;
                              continue looprecoveredValue78;
                           }
                        }
                     } else {
                        int[][] recoveredValue117 = ((com.spire.presentation.packages.sprwla)(this)).spr_u201D_;
                        int recoveredValue118 = (recoveredValue68 + 1);
                        int recoveredValue119 = recoveredValue12[recoveredValue118];
                        int[] recoveredValue120 = recoveredValue117[recoveredValue119];
                        int recoveredValue121 = recoveredValue120[0];
                        joinrecoveredValue122: {
                  if (recoveredValue121 != -1) {
                           int[][] recoveredValue123 = ((com.spire.presentation.packages.sprwla)(this)).spr_u201D_;
                           int recoveredValue124 = (recoveredValue68 + 1);
                           int recoveredValue125 = recoveredValue12[recoveredValue124];
                           int[] recoveredValue126 = recoveredValue123[recoveredValue125];
                           int recoveredValue127 = (recoveredValue10 - recoveredValue68);
                           int recoveredValue128 = recoveredValue12[recoveredValue127];
                           recoveredValue126[1] = recoveredValue128;
                           
                           break joinrecoveredValue122;
                        } else {
                           int[][] recoveredValue130 = ((com.spire.presentation.packages.sprwla)(this)).spr_u201D_;
                           int recoveredValue131 = (recoveredValue68 + 1);
                           int recoveredValue132 = recoveredValue12[recoveredValue131];
                           int[] recoveredValue133 = recoveredValue130[recoveredValue132];
                           int recoveredValue134 = (recoveredValue10 - recoveredValue68);
                           int recoveredValue135 = recoveredValue12[recoveredValue134];
                           recoveredValue133[0] = recoveredValue135;
                           
                           break joinrecoveredValue122;
                        }
                        }
                        int recoveredValue137 = recoveredValue68 + (1);
                        int recoveredValue138 = (int)(recoveredValue137);
                        int recoveredValue139 = (int)(recoveredValue137);
                        recoveredValue68 = recoveredValue138;
                        recoveredValue69 = recoveredValue139;
                        continue looprecoveredValue70;
                     }
                  }
               }
            } else {
               int recoveredValue140 = recoveredValue28;
               int recoveredValue141 = 0;
               int recoveredValue142 = (int)(recoveredValue140);
               int recoveredValue143 = (int)(recoveredValue141);
               int recoveredValue144 = (int)(0);
               looprecoveredValue145: while (true) {
                  int recoveredValue146 = ((com.spire.presentation.packages.sprrma)(this)).spr_u2026_;
                  if (recoveredValue144 >= recoveredValue146) {
                     int recoveredValue147 = (recoveredValue25 * recoveredValue28);
                     int recoveredValue148 = (recoveredValue147 % recoveredValue10);
                     int recoveredValue149 = recoveredValue148;
                     int recoveredValue155;
                     joinrecoveredValue150: {
               if (recoveredValue148 >= 0) {
                        recoveredValue155 = (int)(recoveredValue149);
                        break joinrecoveredValue150;
                     } else {
                        int recoveredValue152 = (recoveredValue149 + recoveredValue10);
                        int recoveredValue153 = recoveredValue152;
                        recoveredValue155 = (int)(recoveredValue153);
                        break joinrecoveredValue150;
                     }
                     }
                     int recoveredValue156 = recoveredValue29 + (1);
                     int recoveredValue157 = (int)(recoveredValue155);
                     int recoveredValue158 = (int)(recoveredValue156);
                     int recoveredValue159 = (int)(recoveredValue156);
                     recoveredValue28 = recoveredValue157;
                     recoveredValue29 = recoveredValue158;
                     recoveredValue30 = recoveredValue159;
                     continue looprecoveredValue31;
                  } else {
                     recoveredValue12[recoveredValue142] = recoveredValue143;
                     int recoveredValue160 = (recoveredValue142 << 1);
                     int recoveredValue161 = (recoveredValue160 % recoveredValue10);
                     int recoveredValue162 = recoveredValue161;
                     int recoveredValue168;
                     joinrecoveredValue163: {
               if (recoveredValue161 >= 0) {
                        recoveredValue168 = (int)(recoveredValue162);
                        break joinrecoveredValue163;
                     } else {
                        int recoveredValue165 = (recoveredValue162 + recoveredValue10);
                        int recoveredValue166 = recoveredValue165;
                        recoveredValue168 = (int)(recoveredValue166);
                        break joinrecoveredValue163;
                     }
                     }
                     int recoveredValue169 = recoveredValue143 + (1);
                     int recoveredValue170 = (int)(recoveredValue168);
                     int recoveredValue171 = (int)(recoveredValue169);
                     int recoveredValue172 = (int)(recoveredValue169);
                     recoveredValue142 = recoveredValue170;
                     recoveredValue143 = recoveredValue171;
                     recoveredValue144 = recoveredValue172;
                     continue looprecoveredValue145;
                  }
               }
            }
         }
      }
   }

   private int spr_u2586__u2020_(int arg0, int arg1) {
      java.security.SecureRandom recoveredValue1 = new java.security.SecureRandom();
      java.security.SecureRandom recoveredValue2 = recoveredValue1;
      int recoveredValue3 = 0;
      int recoveredValue4 = (int)(recoveredValue3);
      looprecoveredValue5: while (true) {
         int recoveredValue6 = (int)(recoveredValue4);
         int recoveredValue7 = (int)(recoveredValue4);
         looprecoveredValue8: while (true) {
            if (recoveredValue7 != 0) {
               int recoveredValue9 = com.spire.presentation.packages.sprzma.spr_uFEFF__u2014__u2020_((int)(recoveredValue6), (int)(arg1));
               int recoveredValue10 = recoveredValue9;
               int recoveredValue11 = (int)(recoveredValue6);
               int recoveredValue12 = (int)(recoveredValue10);
               int recoveredValue13 = (int)(recoveredValue9);
               looprecoveredValue14: while (true) {
                  int recoveredValue15 = (recoveredValue13 % arg0);
                  if (recoveredValue15 != 0) {
                     int recoveredValue16 = (int)(recoveredValue11);
                     looprecoveredValue17: while (true) {
                        int recoveredValue18 = (int)(recoveredValue16);
                        int recoveredValue19 = (int)(recoveredValue16);
                        looprecoveredValue20: while (true) {
                           if (recoveredValue19 != 0) {
                              int recoveredValue21 = com.spire.presentation.packages.sprzma.spr_uFEFF__u2014__u2020_((int)(recoveredValue18), (int)(arg1));
                              int recoveredValue22 = recoveredValue21;
                              int recoveredValue23 = (int)(recoveredValue18);
                              int recoveredValue24 = (int)(recoveredValue22);
                              int recoveredValue25 = (int)(recoveredValue21);
                              recoveredValue11 = recoveredValue23;
                              recoveredValue12 = recoveredValue24;
                              recoveredValue13 = recoveredValue25;
                              continue looprecoveredValue14;
                           } else {
                              int recoveredValue26 = ((java.security.SecureRandom)(recoveredValue2)).nextInt();
                              int recoveredValue27 = recoveredValue26;
                              int recoveredValue28 = (arg1 - 1);
                              int recoveredValue29 = (recoveredValue26 % recoveredValue28);
                              int recoveredValue30 = recoveredValue29;
                              if (recoveredValue29 >= 0) {
                                 int recoveredValue31 = (int)(recoveredValue30);
                                 recoveredValue16 = recoveredValue31;
                                 continue looprecoveredValue17;
                              } else {
                                 int recoveredValue32 = (arg1 - 1);
                                 int recoveredValue33 = (recoveredValue30 + recoveredValue32);
                                 int recoveredValue34 = recoveredValue33;
                                 int recoveredValue35 = (int)(recoveredValue34);
                                 int recoveredValue36 = (int)(recoveredValue33);
                                 recoveredValue18 = recoveredValue35;
                                 recoveredValue19 = recoveredValue36;
                                 continue looprecoveredValue20;
                              }
                           }
                        }
                     }
                  } else {
                     if (recoveredValue12 != 0) {
                        int recoveredValue37 = recoveredValue11;
                        int recoveredValue38 = (arg0 / recoveredValue12);
                        int recoveredValue39 = recoveredValue38;
                        int recoveredValue40 = 2;
                        int recoveredValue41 = (int)(recoveredValue37);
                        int recoveredValue42 = (int)(recoveredValue40);
                        int recoveredValue43 = (int)(2);
                        looprecoveredValue44: while (true) {
                           if (recoveredValue43 > recoveredValue39) {
                              return (int)(recoveredValue41);
                           } else {
                              int recoveredValue45 = recoveredValue42 + (1);
                              int recoveredValue46 = (recoveredValue41 * recoveredValue11);
                              int recoveredValue47 = recoveredValue46;
                              int recoveredValue48 = (int)(recoveredValue47);
                              int recoveredValue49 = (int)(recoveredValue45);
                              int recoveredValue50 = (int)(recoveredValue45);
                              recoveredValue41 = recoveredValue48;
                              recoveredValue42 = recoveredValue49;
                              recoveredValue43 = recoveredValue50;
                              continue looprecoveredValue44;
                           }
                        }
                     } else {
                        int recoveredValue51 = (int)(recoveredValue11);
                        looprecoveredValue52: while (true) {
                           int recoveredValue53 = (int)(recoveredValue51);
                           int recoveredValue54 = (int)(recoveredValue51);
                           looprecoveredValue55: while (true) {
                              if (recoveredValue54 != 0) {
                                 int recoveredValue56 = com.spire.presentation.packages.sprzma.spr_uFEFF__u2014__u2020_((int)(recoveredValue53), (int)(arg1));
                                 int recoveredValue57 = recoveredValue56;
                                 int recoveredValue58 = (int)(recoveredValue53);
                                 int recoveredValue59 = (int)(recoveredValue57);
                                 int recoveredValue60 = (int)(recoveredValue56);
                                 recoveredValue11 = recoveredValue58;
                                 recoveredValue12 = recoveredValue59;
                                 recoveredValue13 = recoveredValue60;
                                 continue looprecoveredValue14;
                              } else {
                                 int recoveredValue61 = ((java.security.SecureRandom)(recoveredValue2)).nextInt();
                                 int recoveredValue62 = recoveredValue61;
                                 int recoveredValue63 = (arg1 - 1);
                                 int recoveredValue64 = (recoveredValue61 % recoveredValue63);
                                 int recoveredValue65 = recoveredValue64;
                                 if (recoveredValue64 >= 0) {
                                    int recoveredValue66 = (int)(recoveredValue65);
                                    recoveredValue51 = recoveredValue66;
                                    continue looprecoveredValue52;
                                 } else {
                                    int recoveredValue67 = (arg1 - 1);
                                    int recoveredValue68 = (recoveredValue65 + recoveredValue67);
                                    int recoveredValue69 = recoveredValue68;
                                    int recoveredValue70 = (int)(recoveredValue69);
                                    int recoveredValue71 = (int)(recoveredValue68);
                                    recoveredValue53 = recoveredValue70;
                                    recoveredValue54 = recoveredValue71;
                                    continue looprecoveredValue55;
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            } else {
               int recoveredValue72 = ((java.security.SecureRandom)(recoveredValue2)).nextInt();
               int recoveredValue73 = recoveredValue72;
               int recoveredValue74 = (arg1 - 1);
               int recoveredValue75 = (recoveredValue72 % recoveredValue74);
               int recoveredValue76 = recoveredValue75;
               if (recoveredValue75 >= 0) {
                  int recoveredValue77 = (int)(recoveredValue76);
                  recoveredValue4 = recoveredValue77;
                  continue looprecoveredValue5;
               } else {
                  int recoveredValue78 = (arg1 - 1);
                  int recoveredValue79 = (recoveredValue76 + recoveredValue78);
                  int recoveredValue80 = recoveredValue79;
                  int recoveredValue81 = (int)(recoveredValue80);
                  int recoveredValue82 = (int)(recoveredValue79);
                  recoveredValue6 = recoveredValue81;
                  recoveredValue7 = recoveredValue82;
                  continue looprecoveredValue8;
               }
            }
         }
      }
   }


   public sprwla(int arg0) throws java.lang.RuntimeException {
      super();
      if (!(arg0 >= 3)) {
         java.lang.IllegalArgumentException recoveredValue3 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprkyca.spr_u2156__u201C_((java.lang.String)(("f\u001e`K~J-\\h\u001elJ-Rh_~J-\r"))))));
         throw recoveredValue3;
      }
      ((com.spire.presentation.packages.sprrma)(this)).spr_u2026_ = arg0;
      int recoveredValue4 = ((com.spire.presentation.packages.sprrma)(this)).spr_u2026_;
      int recoveredValue5 = (recoveredValue4 / 64);
      this.spr_u2020_ = recoveredValue5;
      int recoveredValue6 = ((com.spire.presentation.packages.sprrma)(this)).spr_u2026_;
      int recoveredValue7 = (recoveredValue6 & 63);
      this.spr_u203C_ = recoveredValue7;
      int recoveredValue8 = ((com.spire.presentation.packages.sprwla)(this)).spr_u203C_;
      joinrecoveredValue9: {
if (recoveredValue8 != 0) {
         int recoveredValue10 = ((com.spire.presentation.packages.sprwla)(this)).spr_u2020_;
         int recoveredValue11 = (recoveredValue10 + 1);
         this.spr_u2020_ = recoveredValue11;
         
         break joinrecoveredValue9;
      } else {
         this.spr_u203C_ = 64;
         
         break joinrecoveredValue9;
      }
      }
      this.spr_u2588__u2021_();
      int recoveredValue14 = ((com.spire.presentation.packages.sprwla)(this)).spr_u2031_;
      if (recoveredValue14 >= 3) {
         java.lang.RuntimeException recoveredValue24 = new java.lang.RuntimeException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprqte.spr_u2156__u201C_((java.lang.String)(("Cf!WiF0B,\u0012&TiF![:\u0012/[,^-\u0012 Ai"))))))))).append((int)((((com.spire.presentation.packages.sprwla)(this)).spr_u2031_)))))).toString())));
         throw recoveredValue24;
      } else {
         int recoveredValue25 = ((com.spire.presentation.packages.sprrma)(this)).spr_u2026_;
         int[][] recoveredValue26 = new int[recoveredValue25][2];
         this.spr_u201D_ = recoveredValue26;
         int recoveredValue27 = 0;
         int recoveredValue28 = (int)(recoveredValue27);
         int recoveredValue29 = (int)(0);
         looprecoveredValue30: while (true) {
            int recoveredValue31 = ((com.spire.presentation.packages.sprrma)(this)).spr_u2026_;
            if (recoveredValue29 >= recoveredValue31) {
               this.spr_u253D__u2020_();
               ((com.spire.presentation.packages.sprwla)(this)).spr_u2546__u2020_();
               java.util.Vector recoveredValue33 = new java.util.Vector();
               ((com.spire.presentation.packages.sprrma)(this)).spr_u201D_ = recoveredValue33;
               java.util.Vector recoveredValue35 = new java.util.Vector();
               ((com.spire.presentation.packages.sprrma)(this)).spr_u203C_ = recoveredValue35;
               return;
            } else {
               int[][] recoveredValue36 = ((com.spire.presentation.packages.sprwla)(this)).spr_u201D_;
               int[] recoveredValue37 = recoveredValue36[recoveredValue28];
               recoveredValue37[0] = -1;
               int[][] recoveredValue38 = ((com.spire.presentation.packages.sprwla)(this)).spr_u201D_;
               int[] recoveredValue39 = recoveredValue38[recoveredValue28];
               int recoveredValue40 = recoveredValue28 + (1);
               recoveredValue39[1] = -1;
               int recoveredValue41 = (int)(recoveredValue40);
               int recoveredValue42 = (int)(recoveredValue40);
               recoveredValue28 = recoveredValue41;
               recoveredValue29 = recoveredValue42;
               continue looprecoveredValue30;
            }
         }
      }
   }
}
