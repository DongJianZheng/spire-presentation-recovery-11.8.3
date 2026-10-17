package com.spire.presentation.packages;


import com.spire.presentation.packages.sprbbs;
import com.spire.presentation.packages.sprfcs;
import com.spire.presentation.packages.sprrsr;
import com.spire.presentation.packages.sprubs;
import com.spire.presentation.packages.sprxls;
public final class sprctr {
   private sprrsr spr_u203C_;
   private sprbbs spr_u201D_;
   private sprbbs spr_u2031_;

   public sprbbs spr_u2156__u2543_/* $VF was: spr⅖╃ */() {
      return this.spr_u201D_;
   }

   public sprbbs spr_u2122__u2013_/* $VF was: spr™– */() {
      return this.spr_u2031_;
   }

   public sprrsr spr_u244A__u2545_/* $VF was: spr⑊╅ */() {
      return this.spr_u203C_;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (3 ^ 5) << 3 ^ 1;
      int k1 = 5 << 4 ^ 1 << 1;
      int l1 = 4 << 4 ^ 5;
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

   public double spr_uFE34__u00A9_/* $VF was: spr︴© */() {
      return this.spr_u201D_.spr_u2109__u2513_/* $VF was: spr℉┓ */() - this.spr_u201D_.spr_u2580__u2509_/* $VF was: spr▀┉ */();
   }

   public double spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() {
      return this.spr_u2031_.spr_u2518__u250A_/* $VF was: spr┘┊ */() - this.spr_u2031_.spr_u250E__u250A_/* $VF was: spr┎┊ */();
   }

   public sprctr(sprrsr sprrsr, sprbbs sprbbs) {
      this.spr_u203C_ = sprrsr;
      this.spr_u2031_ = sprbbs;
      this.spr_u2102__u2544_/* $VF was: sprℂ╄ */();
   }

   public void spr_u2021__u2544_/* $VF was: spr‡╄ */(sprfcs sprfcs, double d0) {
      int i = 0;

      for (sprctr sprctr = this;
         sprctr.spr_u203C_ != null && this.spr_u203C_.spr_u2159__u2544_/* $VF was: spr⅙╄ */() != null && i < this.spr_u203C_.spr_u2159__u2544_/* $VF was: spr⅙╄ */().spr_u2593__u00AC_/* $VF was: spr▓¬ */();
         sprctr = this
      ) {
         sprxls a;
         int j = (a = this.spr_u203C_.spr_u2159__u2544_/* $VF was: spr⅙╄ */().spr_u258C__u2543_/* $VF was: spr▌╃ */()[i]).spr_uFEFF__u2014__u2557_/* $VF was: spr﻿—╗ */();

         int ax;
         for (int l = ax = 0; l < j; l = ax) {
            sprubs axx = sprfcs.spr_u244A__u2543_/* $VF was: spr⑊╃ */(a.spr_u2534_/* $VF was: spr┴ */(ax), sprfcs);
            a.spr_u25A4__u2546_/* $VF was: spr▤╆ */(ax++, sprubs.spr_u2595__u2543_/* $VF was: spr▕╃ */(sprfcs, sprubs.spr_u2583__u2543_/* $VF was: spr▃╃ */(axx, d0)));
         }

         i++;
      }

      this.spr_u2031_ = this.spr_u2031_.spr_u2021__u2544_/* $VF was: spr‡╄ */(sprfcs, d0);
      this.spr_u2102__u2544_/* $VF was: sprℂ╄ */();
   }

   public double spr_u2514__u251C_/* $VF was: spr└├ */() {
      return this.spr_u201D_.spr_u2580__u2509_/* $VF was: spr▀┉ */() - this.spr_u2031_.spr_u2580__u2509_/* $VF was: spr▀┉ */();
   }

   public double spr_u2523__u251D_/* $VF was: spr┣┝ */() {
      return this.spr_u2031_.spr_u2109__u2513_/* $VF was: spr℉┓ */() - this.spr_u201D_.spr_u2109__u2513_/* $VF was: spr℉┓ */();
   }

   private void spr_u2102__u2544_() {
      int recoveredValue0 = 0;
      com.spire.presentation.packages.sprrsr recoveredValue1 = ((com.spire.presentation.packages.sprctr)(this)).spr_u203C_;
      com.spire.presentation.packages.sprrks recoveredValue2 = ((com.spire.presentation.packages.sprrsr)(recoveredValue1)).spr_u2159__u2544_();
      int recoveredValue3 = ((com.spire.presentation.packages.sprrks)(recoveredValue2)).spr_u2593__u00AC_();
      if (recoveredValue3 <= 0) {
         joinrecoveredValue4: {
   if (recoveredValue0 != 0) {
            
            break joinrecoveredValue4;
         } else {
            com.spire.presentation.packages.sprbbs recoveredValue6 = ((com.spire.presentation.packages.sprctr)(this)).spr_u2031_;
            ((com.spire.presentation.packages.sprctr)(this)).spr_u201D_ = recoveredValue6;
            
            break joinrecoveredValue4;
         }
         }
         return;
      } else {
         com.spire.presentation.packages.sprrsr recoveredValue8 = ((com.spire.presentation.packages.sprctr)(this)).spr_u203C_;
         com.spire.presentation.packages.sprrks recoveredValue9 = ((com.spire.presentation.packages.sprrsr)(recoveredValue8)).spr_u2159__u2544_();
         com.spire.presentation.packages.sprxls[] recoveredValue10 = ((com.spire.presentation.packages.sprrks)(recoveredValue9)).spr_u258C__u2543_();
         com.spire.presentation.packages.sprxls[] recoveredValue11 = recoveredValue10;
         double recoveredValue12 = 1.7976931348623157e+308D;
         double recoveredValue13 = -1.7976931348623157e+308D;
         double recoveredValue14 = 1.7976931348623157e+308D;
         double recoveredValue15 = -1.7976931348623157e+308D;
         int recoveredValue16 = recoveredValue11.length;
         if (recoveredValue16 <= 0) {
            com.spire.presentation.packages.sprbbs recoveredValue18 = new com.spire.presentation.packages.sprbbs((double)(recoveredValue12), (double)(recoveredValue14), (double)(recoveredValue13), (double)(recoveredValue15));
            ((com.spire.presentation.packages.sprctr)(this)).spr_u201D_ = recoveredValue18;
            joinrecoveredValue19: {
      if (recoveredValue0 != 0) {
               
               break joinrecoveredValue19;
            } else {
               com.spire.presentation.packages.sprbbs recoveredValue21 = ((com.spire.presentation.packages.sprctr)(this)).spr_u2031_;
               ((com.spire.presentation.packages.sprctr)(this)).spr_u201D_ = recoveredValue21;
               
               break joinrecoveredValue19;
            }
            }
            return;
         } else {
            int recoveredValue23 = 0;
            int recoveredValue24 = (int)(recoveredValue0);
            double recoveredValue25 = (double)(recoveredValue12);
            double recoveredValue26 = (double)(recoveredValue13);
            double recoveredValue27 = (double)(recoveredValue14);
            double recoveredValue28 = (double)(recoveredValue15);
            int recoveredValue29 = (int)(recoveredValue23);
            int recoveredValue30 = (int)(0);
            looprecoveredValue31: while (true) {
               int recoveredValue32 = recoveredValue11.length;
               if (recoveredValue30 >= recoveredValue32) {
                  com.spire.presentation.packages.sprbbs recoveredValue34 = new com.spire.presentation.packages.sprbbs((double)(recoveredValue25), (double)(recoveredValue27), (double)(recoveredValue26), (double)(recoveredValue28));
                  ((com.spire.presentation.packages.sprctr)(this)).spr_u201D_ = recoveredValue34;
                  joinrecoveredValue35: {
            if (recoveredValue24 != 0) {
                     
                     break joinrecoveredValue35;
                  } else {
                     com.spire.presentation.packages.sprbbs recoveredValue37 = ((com.spire.presentation.packages.sprctr)(this)).spr_u2031_;
                     ((com.spire.presentation.packages.sprctr)(this)).spr_u201D_ = recoveredValue37;
                     
                     break joinrecoveredValue35;
                  }
                  }
                  return;
               } else {
                  com.spire.presentation.packages.sprxls recoveredValue39 = recoveredValue11[recoveredValue29];
                  com.spire.presentation.packages.sprxls recoveredValue40 = recoveredValue39;
                  int recoveredValue41 = ((com.spire.presentation.packages.sprxls)(recoveredValue39)).spr_uFEFF__u2014__u2557_();
                  int recoveredValue81;
                  double recoveredValue82;
                  double recoveredValue83;
                  double recoveredValue84;
                  double recoveredValue85;
                  joinrecoveredValue42: {
            if (recoveredValue41 <= 0) {
                     recoveredValue81 = (int)(recoveredValue24);
            recoveredValue82 = (double)(recoveredValue25);
            recoveredValue83 = (double)(recoveredValue26);
            recoveredValue84 = (double)(recoveredValue27);
            recoveredValue85 = (double)(recoveredValue28);
                     break joinrecoveredValue42;
                  } else {
                     int recoveredValue48;
                     joinrecoveredValue44: {
               if (recoveredValue24 != 0) {
                        recoveredValue48 = (int)(recoveredValue24);
                        break joinrecoveredValue44;
                     } else {
                        int recoveredValue46 = 1;
                        recoveredValue48 = (int)(recoveredValue46);
                        break joinrecoveredValue44;
                     }
                     }
                     com.spire.presentation.packages.sprbbs recoveredValue49 = ((com.spire.presentation.packages.sprxls)(recoveredValue40)).spr_u2122__u2013_();
                     com.spire.presentation.packages.sprbbs recoveredValue50 = recoveredValue49;
                     double recoveredValue51 = ((com.spire.presentation.packages.sprbbs)(recoveredValue49)).spr_u2580__u2509_();
                     int recoveredValue52 = (recoveredValue51 < recoveredValue25 ? -1 : recoveredValue51 == recoveredValue25 ? 0 : 1);
                     double recoveredValue58;
                     joinrecoveredValue53: {
               if (recoveredValue52 >= 0) {
                        recoveredValue58 = (double)(recoveredValue25);
                        break joinrecoveredValue53;
                     } else {
                        double recoveredValue55 = ((com.spire.presentation.packages.sprbbs)(recoveredValue50)).spr_u2580__u2509_();
                        double recoveredValue56 = recoveredValue55;
                        recoveredValue58 = (double)(recoveredValue56);
                        break joinrecoveredValue53;
                     }
                     }
                     double recoveredValue59 = ((com.spire.presentation.packages.sprbbs)(recoveredValue50)).spr_u250E__u250A_();
                     int recoveredValue60 = (recoveredValue59 < recoveredValue27 ? -1 : recoveredValue59 == recoveredValue27 ? 0 : 1);
                     double recoveredValue66;
                     joinrecoveredValue61: {
               if (recoveredValue60 >= 0) {
                        recoveredValue66 = (double)(recoveredValue27);
                        break joinrecoveredValue61;
                     } else {
                        double recoveredValue63 = ((com.spire.presentation.packages.sprbbs)(recoveredValue50)).spr_u250E__u250A_();
                        double recoveredValue64 = recoveredValue63;
                        recoveredValue66 = (double)(recoveredValue64);
                        break joinrecoveredValue61;
                     }
                     }
                     double recoveredValue67 = ((com.spire.presentation.packages.sprbbs)(recoveredValue50)).spr_u2109__u2513_();
                     int recoveredValue68 = (recoveredValue67 > recoveredValue26 ? 1 : recoveredValue67 == recoveredValue26 ? 0 : -1);
                     double recoveredValue74;
                     joinrecoveredValue69: {
               if (recoveredValue68 <= 0) {
                        recoveredValue74 = (double)(recoveredValue26);
                        break joinrecoveredValue69;
                     } else {
                        double recoveredValue71 = ((com.spire.presentation.packages.sprbbs)(recoveredValue50)).spr_u2109__u2513_();
                        double recoveredValue72 = recoveredValue71;
                        recoveredValue74 = (double)(recoveredValue72);
                        break joinrecoveredValue69;
                     }
                     }
                     double recoveredValue75 = ((com.spire.presentation.packages.sprbbs)(recoveredValue50)).spr_u2518__u250A_();
                     int recoveredValue76 = (recoveredValue75 > recoveredValue28 ? 1 : recoveredValue75 == recoveredValue28 ? 0 : -1);
                     if (recoveredValue76 <= 0) {
                        recoveredValue81 = (int)(recoveredValue48);
            recoveredValue82 = (double)(recoveredValue58);
            recoveredValue83 = (double)(recoveredValue74);
            recoveredValue84 = (double)(recoveredValue66);
            recoveredValue85 = (double)(recoveredValue28);
                        break joinrecoveredValue42;
                     } else {
                        double recoveredValue78 = ((com.spire.presentation.packages.sprbbs)(recoveredValue50)).spr_u2518__u250A_();
                        double recoveredValue79 = recoveredValue78;
                        recoveredValue81 = (int)(recoveredValue48);
            recoveredValue82 = (double)(recoveredValue58);
            recoveredValue83 = (double)(recoveredValue74);
            recoveredValue84 = (double)(recoveredValue66);
            recoveredValue85 = (double)(recoveredValue79);
                        break joinrecoveredValue42;
                     }
                  }
                  }
                  int recoveredValue86 = recoveredValue29 + (1);
                  int recoveredValue87 = (int)(recoveredValue81);
                  double recoveredValue88 = (double)(recoveredValue82);
                  double recoveredValue89 = (double)(recoveredValue83);
                  double recoveredValue90 = (double)(recoveredValue84);
                  double recoveredValue91 = (double)(recoveredValue85);
                  int recoveredValue92 = (int)(recoveredValue86);
                  int recoveredValue93 = (int)(recoveredValue86);
                  recoveredValue24 = recoveredValue87;
                  recoveredValue25 = recoveredValue88;
                  recoveredValue26 = recoveredValue89;
                  recoveredValue27 = recoveredValue90;
                  recoveredValue28 = recoveredValue91;
                  recoveredValue29 = recoveredValue92;
                  recoveredValue30 = recoveredValue93;
                  continue looprecoveredValue31;
               }
            }
         }
      }
   }
}
