package com.spire.presentation.packages;


import com.spire.presentation.AppException;
import com.spire.presentation.packages.spreen;
import com.spire.presentation.packages.spridja;
import com.spire.presentation.packages.spriez;
import com.spire.presentation.packages.sprkvy;
import com.spire.presentation.packages.sprluda;
import com.spire.presentation.packages.sprwuy;
public class sprifz extends spriez {
   private int spr_u00AE_;
   private static final int spr_u00A9_ = 1024;
   private int spr_u2019_;
   private sprkvy[] spr_u00B6_;
   private spriez spr_u201C_;
   private int spr_u2018_;
   private int spr_u2020_;
   private int spr_u2026_;
   private char[] spr_u203C_;
   private char[] spr_u201D_;
   private int spr_u2031_;

   @Override
   public int spr_u00A7_/* $VF was: spr§ */() {
      if (this.spr_u2026_ >= this.spr_u2020_) {
         try {
            if (!this.spr_u2578__u2590_/* $VF was: spr╸▐ */()) {
               return -1;
            }
         } catch (Exception exception) {
            exception.printStackTrace();
         }
      }

      this.spr_u2019_++;
      return this.spr_u203C_[this.spr_u2026_++];
   }

   public sprifz(spreen spreen, sprwuy sprwuy) throws Exception {
      char[] achar = new char[1024];
      boolean flag = true;
      this.spr_u201D_ = achar;
      this.spr_u2540__u258F_/* $VF was: spr╀▏ */(new spridja(spreen, true), sprwuy.spr_u2541__u2590_/* $VF was: spr╁▐ */());
   }

   @Override
   public void spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */() {
      this.spr_u201C_.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
      super.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
   }

   public sprifz(spreen spreen) throws Exception {
      char[] achar = new char[1024];
      boolean flag = true;
      this.spr_u201D_ = achar;
      spridja spridja = new spridja(spreen, true);
      sprkvy[] asprkvy = new sprkvy[1];
      flag = true;
      asprkvy[0] = new sprkvy(0, Integer.MAX_VALUE, null);
      this.spr_u2540__u258F_/* $VF was: spr╀▏ */(spridja, asprkvy);
   }

   @Override
   public int spr_u2579__u2506_/* $VF was: spr╹┆ */() {
      if (this.spr_u2026_ >= this.spr_u2020_) {
         try {
            if (!this.spr_u2578__u2590_/* $VF was: spr╸▐ */()) {
               return -1;
            }
         } catch (Exception exception) {
            exception.printStackTrace();
         }
      }

      return this.spr_u203C_[this.spr_u2026_];
   }

   @Override
   public int spr_u2532__u2514_/* $VF was: spr┲└ */(char[] achar, int i, int j) {
      if (this.spr_u2026_ >= this.spr_u2020_) {
         try {
            if (!this.spr_u2578__u2590_/* $VF was: spr╸▐ */()) {
               return 0;
            }
         } catch (Exception exception1) {
            exception1.printStackTrace();
         }
      }

      int k = 0;
      int l = Math.min(j, this.spr_u2020_ - this.spr_u2026_);
      sprifz sprifz = this;

      for (int a = this.spr_u2026_ + l; sprifz.spr_u2026_ < a; this.spr_u2026_++) {
         int j2 = i;
         sprifz = this;
         char c1 = this.spr_u203C_[this.spr_u2026_];
         i++;
         achar[j2] = c1;
      }

      j -= l;
      this.spr_u2019_ += l;
      k += l;

      while (j > 0) {
         try {
            if (!this.spr_u2156__u258F_/* $VF was: spr⅖▏ */()) {
               return k;
            }
         } catch (Exception exception) {
            exception.printStackTrace();
         }

         sprkvy sprkvyx;
         sprkvy sprkvyx__local109_17 = sprkvyx = this.spr_u00B6_[this.spr_u2031_];
         l = Math.min(sprkvyx__local109_17.spr_u2031_ - this.spr_u2018_, j);
         if (sprkvyx__local109_17.spr_u201D_ == null) {
            int k1 = this.spr_u201C_.spr_u2532__u2514_/* $VF was: spr┲└ */(achar, i, l);
            this.spr_u00AE_ += k1;
            this.spr_u2019_ += k1;
            this.spr_u2018_ += k1;
            k += k1;
            j -= k1;
            i += k1;
            if (k1 < l) {
               return k;
            }
         } else {
            int a;
            for (int l1 = a = 0; l1 < l; l1 = a) {
               int i2 = i + a;
               char c0 = sprkvyx__local109_17.spr_u201D_[this.spr_u2018_ + a];
               a++;
               achar[i2] = c0;
            }

            this.spr_u2019_ += l;
            this.spr_u2018_ += l;
            k += l;
            j -= l;
            i += l;
         }
      }

      return k;
   }

   public int spr_u25A6_/* $VF was: spr▦ */() {
      return this.spr_u2019_;
   }

   private boolean spr_u2578__u2590_() throws java.lang.Exception {
      int recoveredValue0 = ((com.spire.presentation.packages.sprifz)(this)).spr_u2026_;
      int recoveredValue1 = ((com.spire.presentation.packages.sprifz)(this)).spr_u2020_;
      if (recoveredValue0 != recoveredValue1) {
         return ((1 & 1) != 0);
      } else {
         boolean recoveredValue2 = this.spr_u2156__u258F_();
         if ((recoveredValue2 ? 1 : 0) != 0) {
            com.spire.presentation.packages.sprkvy[] recoveredValue3 = ((com.spire.presentation.packages.sprifz)(this)).spr_u00B6_;
            int recoveredValue4 = ((com.spire.presentation.packages.sprifz)(this)).spr_u2031_;
            com.spire.presentation.packages.sprkvy recoveredValue5 = recoveredValue3[recoveredValue4];
            com.spire.presentation.packages.sprkvy recoveredValue6 = recoveredValue5;
            char[] recoveredValue7 = ((com.spire.presentation.packages.sprkvy)(recoveredValue5)).spr_u201D_;
            if (recoveredValue7 == null) {
               char[] recoveredValue8 = ((com.spire.presentation.packages.sprifz)(this)).spr_u201D_;
               ((com.spire.presentation.packages.sprifz)(this)).spr_u203C_ = recoveredValue8;
               ((com.spire.presentation.packages.sprifz)(this)).spr_u2026_ = 0;
               com.spire.presentation.packages.spriez recoveredValue9 = ((com.spire.presentation.packages.sprifz)(this)).spr_u201C_;
               char[] recoveredValue10 = ((com.spire.presentation.packages.sprifz)(this)).spr_u201D_;
               int recoveredValue11 = ((com.spire.presentation.packages.sprkvy)(recoveredValue6)).spr_u2031_;
               int recoveredValue12 = ((com.spire.presentation.packages.sprifz)(this)).spr_u2018_;
               int recoveredValue13 = (recoveredValue11 - recoveredValue12);
               int recoveredValue14 = java.lang.Math.min((int)(1024), (int)(recoveredValue13));
               int recoveredValue15 = ((com.spire.presentation.packages.spriez)(recoveredValue9)).spr_u2532__u2514_((char[])(recoveredValue10), (int)(0), (int)(recoveredValue14));
               int recoveredValue16 = recoveredValue15;
               if (recoveredValue15 != 0) {
                  int recoveredValue17 = ((com.spire.presentation.packages.sprifz)(this)).spr_u2026_;
                  int recoveredValue18 = (recoveredValue17 + recoveredValue16);
                  ((com.spire.presentation.packages.sprifz)(this)).spr_u2020_ = recoveredValue18;
                  int recoveredValue19 = ((com.spire.presentation.packages.sprifz)(this)).spr_u2018_;
                  int recoveredValue20 = (recoveredValue19 + recoveredValue16);
                  ((com.spire.presentation.packages.sprifz)(this)).spr_u2018_ = recoveredValue20;
                  int recoveredValue21 = ((com.spire.presentation.packages.sprifz)(this)).spr_u00AE_;
                  int recoveredValue22 = (recoveredValue21 + recoveredValue16);
                  ((com.spire.presentation.packages.sprifz)(this)).spr_u00AE_ = recoveredValue22;
                  return ((1 & 1) != 0);
               } else {
                  com.spire.presentation.packages.sprkvy[] recoveredValue23 = ((com.spire.presentation.packages.sprifz)(this)).spr_u00B6_;
                  int recoveredValue24 = recoveredValue23.length;
                  ((com.spire.presentation.packages.sprifz)(this)).spr_u2031_ = recoveredValue24;
                  int recoveredValue25 = ((com.spire.presentation.packages.sprifz)(this)).spr_u2026_;
                  ((com.spire.presentation.packages.sprifz)(this)).spr_u2020_ = recoveredValue25;
                  return ((0 & 1) != 0);
               }
            } else {
               char[] recoveredValue26 = ((com.spire.presentation.packages.sprkvy)(recoveredValue6)).spr_u201D_;
               ((com.spire.presentation.packages.sprifz)(this)).spr_u203C_ = recoveredValue26;
               int recoveredValue27 = ((com.spire.presentation.packages.sprkvy)(recoveredValue6)).spr_u203C_;
               int recoveredValue28 = ((com.spire.presentation.packages.sprifz)(this)).spr_u2018_;
               int recoveredValue29 = (recoveredValue27 + recoveredValue28);
               ((com.spire.presentation.packages.sprifz)(this)).spr_u2026_ = recoveredValue29;
               int recoveredValue30 = ((com.spire.presentation.packages.sprkvy)(recoveredValue6)).spr_u2031_;
               ((com.spire.presentation.packages.sprifz)(this)).spr_u2020_ = recoveredValue30;
               int recoveredValue31 = ((com.spire.presentation.packages.sprkvy)(recoveredValue6)).spr_u2031_;
               ((com.spire.presentation.packages.sprifz)(this)).spr_u2018_ = recoveredValue31;
               return ((1 & 1) != 0);
            }
         } else {
            return ((0 & 1) != 0);
         }
      }
   }


   private void spr_u2540__u258F_(com.spire.presentation.packages.spriez arg0, com.spire.presentation.packages.sprkvy[] arg1) throws java.lang.Exception {
      ((com.spire.presentation.packages.sprifz)(this)).spr_u201C_ = arg0;
      ((com.spire.presentation.packages.sprifz)(this)).spr_u00B6_ = arg1;
      int recoveredValue0 = ((com.spire.presentation.packages.sprifz)(this)).spr_u2020_;
      ((com.spire.presentation.packages.sprifz)(this)).spr_u2026_ = recoveredValue0;
      ((com.spire.presentation.packages.sprifz)(this)).spr_u00AE_ = 0;
      com.spire.presentation.packages.sprkvy[] recoveredValue1 = ((com.spire.presentation.packages.sprifz)(this)).spr_u00B6_;
      com.spire.presentation.packages.sprkvy recoveredValue2 = recoveredValue1[0];
      com.spire.presentation.packages.sprkvy recoveredValue3 = recoveredValue2;
      char[] recoveredValue4 = ((com.spire.presentation.packages.sprkvy)(recoveredValue2)).spr_u201D_;
      if (recoveredValue4 != null) {
         return;
      } else {
         int recoveredValue5 = ((com.spire.presentation.packages.sprkvy)(recoveredValue3)).spr_u203C_;
         int recoveredValue6 = ((com.spire.presentation.packages.sprifz)(this)).spr_u00AE_;
         if (recoveredValue5 <= recoveredValue6) {
            return;
         } else {
            int recoveredValue7 = ((com.spire.presentation.packages.sprkvy)(recoveredValue3)).spr_u203C_;
            int recoveredValue8 = ((com.spire.presentation.packages.sprifz)(this)).spr_u00AE_;
            int recoveredValue9 = (recoveredValue7 - recoveredValue8);
            int recoveredValue10 = recoveredValue9;
            int recoveredValue11 = (int)(recoveredValue10);
            int recoveredValue12 = (int)(recoveredValue9);
            looprecoveredValue13: while (true) {
               if (recoveredValue12 <= 0) {
                  int recoveredValue14 = ((com.spire.presentation.packages.sprkvy)(recoveredValue3)).spr_u203C_;
                  ((com.spire.presentation.packages.sprifz)(this)).spr_u2018_ = recoveredValue14;
                  ((com.spire.presentation.packages.sprifz)(this)).spr_u00AE_ = recoveredValue14;
                  return;
               } else {
                  com.spire.presentation.packages.spriez recoveredValue15 = ((com.spire.presentation.packages.sprifz)(this)).spr_u201C_;
                  char[] recoveredValue16 = ((com.spire.presentation.packages.sprifz)(this)).spr_u201D_;
                  int recoveredValue17 = java.lang.Math.min((int)(1024), (int)(recoveredValue11));
                  int recoveredValue18 = ((com.spire.presentation.packages.spriez)(recoveredValue15)).spr_u2532__u2514_((char[])(recoveredValue16), (int)(0), (int)(recoveredValue17));
                  int recoveredValue19 = recoveredValue18;
                  if (recoveredValue18 != 0) {
                     int recoveredValue20 = (recoveredValue11 - recoveredValue19);
                     int recoveredValue21 = recoveredValue20;
                     int recoveredValue22 = (int)(recoveredValue21);
                     int recoveredValue23 = (int)(recoveredValue20);
                     recoveredValue11 = recoveredValue22;
                     recoveredValue12 = recoveredValue23;
                     continue looprecoveredValue13;
                  } else {
                     com.spire.presentation.packages.sprkvy[] recoveredValue24 = ((com.spire.presentation.packages.sprifz)(this)).spr_u00B6_;
                     int recoveredValue25 = recoveredValue24.length;
                     ((com.spire.presentation.packages.sprifz)(this)).spr_u2031_ = recoveredValue25;
                     int recoveredValue26 = (recoveredValue11 - recoveredValue19);
                     int recoveredValue27 = recoveredValue26;
                     int recoveredValue28 = (int)(recoveredValue27);
                     int recoveredValue29 = (int)(recoveredValue26);
                     recoveredValue11 = recoveredValue28;
                     recoveredValue12 = recoveredValue29;
                     continue looprecoveredValue13;
                  }
               }
            }
         }
      }
   }

   private boolean spr_u2156__u258F_() throws java.lang.Exception {
      int recoveredValue0 = ((com.spire.presentation.packages.sprifz)(this)).spr_u2031_;
      com.spire.presentation.packages.sprkvy[] recoveredValue1 = ((com.spire.presentation.packages.sprifz)(this)).spr_u00B6_;
      int recoveredValue2 = recoveredValue1.length;
      if (!(recoveredValue0 < recoveredValue2)) {
         return ((0 & 1) != 0);
      }
      com.spire.presentation.packages.sprkvy[] recoveredValue3 = ((com.spire.presentation.packages.sprifz)(this)).spr_u00B6_;
      int recoveredValue4 = ((com.spire.presentation.packages.sprifz)(this)).spr_u2031_;
      com.spire.presentation.packages.sprkvy recoveredValue5 = recoveredValue3[recoveredValue4];
      com.spire.presentation.packages.sprkvy recoveredValue6 = recoveredValue5;
      int recoveredValue7 = ((com.spire.presentation.packages.sprifz)(this)).spr_u2018_;
      int recoveredValue8 = ((com.spire.presentation.packages.sprkvy)(recoveredValue6)).spr_u2031_;
      if (!(recoveredValue7 >= recoveredValue8)) {
         return ((1 & 1) != 0);
      }
      int recoveredValue9 = ((com.spire.presentation.packages.sprifz)(this)).spr_u2031_;
      int recoveredValue10 = (recoveredValue9 + 1);
      ((com.spire.presentation.packages.sprifz)(this)).spr_u2031_ = recoveredValue10;
      int recoveredValue11 = ((com.spire.presentation.packages.sprifz)(this)).spr_u2031_;
      com.spire.presentation.packages.sprkvy[] recoveredValue12 = ((com.spire.presentation.packages.sprifz)(this)).spr_u00B6_;
      int recoveredValue13 = recoveredValue12.length;
      if (recoveredValue11 >= recoveredValue13) {
         return ((0 & 1) != 0);
      } else {
         com.spire.presentation.packages.sprkvy[] recoveredValue14 = ((com.spire.presentation.packages.sprifz)(this)).spr_u00B6_;
         int recoveredValue15 = ((com.spire.presentation.packages.sprifz)(this)).spr_u2031_;
         com.spire.presentation.packages.sprkvy recoveredValue16 = recoveredValue14[recoveredValue15];
         com.spire.presentation.packages.sprkvy recoveredValue17 = recoveredValue16;
         int recoveredValue18 = ((com.spire.presentation.packages.sprkvy)(recoveredValue16)).spr_u203C_;
         ((com.spire.presentation.packages.sprifz)(this)).spr_u2018_ = recoveredValue18;
         char[] recoveredValue19 = ((com.spire.presentation.packages.sprkvy)(recoveredValue17)).spr_u201D_;
         if (recoveredValue19 != null) {
            int recoveredValue20 = ((com.spire.presentation.packages.sprkvy)(recoveredValue17)).spr_u203C_;
            ((com.spire.presentation.packages.sprifz)(this)).spr_u2018_ = recoveredValue20;
            ((com.spire.presentation.packages.sprifz)(this)).spr_u2020_ = 0;
            ((com.spire.presentation.packages.sprifz)(this)).spr_u2026_ = 0;
            return ((1 & 1) != 0);
         } else {
            int recoveredValue21 = ((com.spire.presentation.packages.sprkvy)(recoveredValue17)).spr_u203C_;
            int recoveredValue22 = ((com.spire.presentation.packages.sprifz)(this)).spr_u00AE_;
            if (recoveredValue21 <= recoveredValue22) {
               int recoveredValue23 = ((com.spire.presentation.packages.sprkvy)(recoveredValue17)).spr_u203C_;
               int recoveredValue24 = ((com.spire.presentation.packages.sprifz)(this)).spr_u00AE_;
               if (!(recoveredValue23 >= recoveredValue24)) {
                  com.spire.presentation.AppException recoveredValue28 = new com.spire.presentation.AppException((java.lang.String)((com.spire.presentation.packages.sprluda.spr_u2156__u201C_((java.lang.String)(("\u0018e?n#+4y#d#1q|#d?lqx4l<n?\u007f\u007f"))))));
                  throw recoveredValue28;
               }
               int recoveredValue29 = ((com.spire.presentation.packages.sprkvy)(recoveredValue17)).spr_u203C_;
               ((com.spire.presentation.packages.sprifz)(this)).spr_u2018_ = recoveredValue29;
               ((com.spire.presentation.packages.sprifz)(this)).spr_u2020_ = 0;
               ((com.spire.presentation.packages.sprifz)(this)).spr_u2026_ = 0;
               return ((1 & 1) != 0);
            } else {
               int recoveredValue30 = ((com.spire.presentation.packages.sprkvy)(recoveredValue17)).spr_u203C_;
               int recoveredValue31 = ((com.spire.presentation.packages.sprifz)(this)).spr_u00AE_;
               int recoveredValue32 = (recoveredValue30 - recoveredValue31);
               int recoveredValue33 = recoveredValue32;
               int recoveredValue34 = (int)(recoveredValue33);
               int recoveredValue35 = (int)(recoveredValue32);
               looprecoveredValue36: while (true) {
                  if (recoveredValue35 <= 0) {
                     int recoveredValue37 = ((com.spire.presentation.packages.sprkvy)(recoveredValue17)).spr_u203C_;
                     ((com.spire.presentation.packages.sprifz)(this)).spr_u00AE_ = recoveredValue37;
                     ((com.spire.presentation.packages.sprifz)(this)).spr_u2020_ = 0;
                     ((com.spire.presentation.packages.sprifz)(this)).spr_u2026_ = 0;
                     int recoveredValue38 = ((com.spire.presentation.packages.sprkvy)(recoveredValue17)).spr_u203C_;
                     ((com.spire.presentation.packages.sprifz)(this)).spr_u2018_ = recoveredValue38;
                     ((com.spire.presentation.packages.sprifz)(this)).spr_u2020_ = 0;
                     ((com.spire.presentation.packages.sprifz)(this)).spr_u2026_ = 0;
                     return ((1 & 1) != 0);
                  } else {
                     com.spire.presentation.packages.spriez recoveredValue39 = ((com.spire.presentation.packages.sprifz)(this)).spr_u201C_;
                     char[] recoveredValue40 = ((com.spire.presentation.packages.sprifz)(this)).spr_u201D_;
                     int recoveredValue41 = java.lang.Math.min((int)(1024), (int)(recoveredValue34));
                     int recoveredValue42 = ((com.spire.presentation.packages.spriez)(recoveredValue39)).spr_u2532__u2514_((char[])(recoveredValue40), (int)(0), (int)(recoveredValue41));
                     int recoveredValue43 = recoveredValue42;
                     if (!(recoveredValue42 != 0)) {
                        com.spire.presentation.packages.sprkvy[] recoveredValue44 = ((com.spire.presentation.packages.sprifz)(this)).spr_u00B6_;
                        int recoveredValue45 = recoveredValue44.length;
                        ((com.spire.presentation.packages.sprifz)(this)).spr_u2031_ = recoveredValue45;
                        return ((0 & 1) != 0);
                     }
                     int recoveredValue46 = (recoveredValue34 - recoveredValue43);
                     int recoveredValue47 = recoveredValue46;
                     int recoveredValue48 = (int)(recoveredValue47);
                     int recoveredValue49 = (int)(recoveredValue46);
                     recoveredValue34 = recoveredValue48;
                     recoveredValue35 = recoveredValue49;
                     continue looprecoveredValue36;
                  }
               }
            }
         }
      }
   }
}
