package com.spire.presentation.packages;


import com.spire.presentation.packages.sprctp;
import com.spire.presentation.packages.spreen;
import com.spire.presentation.packages.sprkpp;
import com.spire.presentation.packages.spronp;
import com.spire.presentation.packages.sprraia;
import com.spire.presentation.packages.sprrgga;
import com.spire.presentation.packages.sprszca;
import com.spire.presentation.packages.sprtea;
@sprtea
public class sprucp {
   private String spr_u00A7_;
   private int spr_u2046_;
   private static byte[][] spr_u2122_;
   private sprszca spr_u2021_;
   private int spr_u2022_;
   private static final int spr_u00AE_ = 5;
   private spreen spr_u00A9_;
   private static final int spr_u2019_ = 512;
   private static final int spr_u00B6_ = 0;
   private int spr_u201C_;
   private int spr_u2018_;
   private boolean spr_u2020_;
   private long spr_u2026_;
   private byte[] spr_u203C_ = sprkpp.spr_u2031_;
   private int spr_u201D_ = 0;
   private int spr_u2031_;

   static {
      byte[][] abyte = new byte[7][];
      boolean flag = true;
      abyte[0] = sprkpp.spr_u2031_;
      abyte[1] = sprctp.spr_u2042_;
      abyte[2] = sprctp.spr_u2026_;
      abyte[3] = sprctp.spr_u203C_;
      abyte[4] = sprctp.spr_u2031_;
      abyte[5] = sprctp.spr_u00A9_;
      abyte[6] = sprctp.spr_u2030_;
      spr_u2122_ = abyte;
   }

   public void spr_u253D__u2521_/* $VF was: spr┽┡ */() {
      this.spr_u00A9_.spr_u25CF__u2501_/* $VF was: spr●━ */(this.spr_u2026_);
      this.spr_u00A7_ = null;
      this.spr_u201C_ = 0;
      this.spr_u2020_ = true;
      this.spr_u2550__u2521_/* $VF was: spr═┡ */();
   }

   public char spr_u257E__u2514_/* $VF was: spr╾└ */() {
      if (!this.spr_u2505__u2529_/* $VF was: spr┅┩ */()) {
         return '\u0000';
      }

      this.spr_u2018_--;
      return this.spr_u00A7_.charAt(this.spr_u201C_++);
   }

   public void spr_u257E__u2521_/* $VF was: spr╾┡ */() {
      this.spr_u00A9_.spr_u25CF__u2501_/* $VF was: spr●━ */(this.spr_u2026_ + this.spr_u2022_);
   }

   public void spr_u250F__u2529_/* $VF was: spr┏┩ */() {
      this.spr_u201C_ = 0;
      this.spr_u2020_ = true;
      this.spr_u2550__u2521_/* $VF was: spr═┡ */();
   }

   public boolean spr_u2019__u2529_/* $VF was: spr’┩ */(String s) {
      if (this.spr_u2031_ < s.length()) {
         return false;
      }

      int i;
      for (int j = i = 0; j < s.length(); j = ++i) {
         if ((this.spr_u203C_[i] & 255) != s.charAt(i)) {
            return false;
         }
      }

      return true;
   }

   public sprszca spr_u2122__u00AE_/* $VF was: spr™® */() {
      return this.spr_u2021_;
   }

   public boolean spr_u2505__u2529_/* $VF was: spr┅┩ */() {
      if (this.spr_u2018_ <= 0) {
         return false;
      }

      if (this.spr_u201C_ < this.spr_u00A7_.length()) {
         return true;
      }

      if (!this.spr_u2533__u2521_/* $VF was: spr┳┡ */() && this.spr_u2524__u2529_/* $VF was: spr┤┩ */()) {
         this.spr_u00A7_ = this.spr_u2122__u00AE_/* $VF was: spr™® */().spr_u252C__u215B_/* $VF was: spr┬⅛ */(this.spr_u203C_, this.spr_u2046_, this.spr_u2031_ - this.spr_u2046_);
      }

      return this.spr_u201C_ < this.spr_u00A7_.length();
   }

   public sprucp(spreen spreen, sprszca sprszca) {
      this.spr_u2020_ = true;
      this.spr_u2550__u2521_/* $VF was: spr═┡ */();
      this.spr_u00A9_ = spreen;
      this.spr_u2026_ = spreen.spr_u25A6_/* $VF was: spr▦ */();
      this.spr_u2021_ = sprszca != null ? sprszca : spronp.spr_u322B__u20E1__u2522_/* $VF was: spr㈫⃡┢ */(this.spr_u00A9_);
      this.spr_u2524__u2529_/* $VF was: spr┤┩ */();
      this.spr_u251B__u2529_/* $VF was: spr┛┩ */();
      this.spr_u00A7_ = this.spr_u2122__u00AE_/* $VF was: spr™® */().spr_u252C__u215B_/* $VF was: spr┬⅛ */(this.spr_u203C_, this.spr_u2046_, this.spr_u2031_ - this.spr_u2046_);
   }

   public void spr_u2446__u2529_/* $VF was: spr⑆┩ */() {
      if (this.spr_u201C_ == 0) {
         this.spr_u2018_++;
      }

      this.spr_u201C_--;
   }

   public void spr_u21A1__u2529_/* $VF was: spr↡┩ */() {
      this.spr_u253D__u2521_/* $VF was: spr┽┡ */();
      this.spr_u244A__u2521_/* $VF was: spr⑊┡ */();
      this.spr_u00A7_ = this.spr_u2122__u00AE_/* $VF was: spr™® */().spr_u252C__u215B_/* $VF was: spr┬⅛ */(this.spr_u203C_, this.spr_u2046_, this.spr_u2031_ - this.spr_u2046_);
   }

   public void spr_u244A__u2529_/* $VF was: spr⑊┩ */() {
      this.spr_u253D__u2521_/* $VF was: spr┽┡ */();
      this.spr_u00A7_ = this.spr_u2122__u00AE_/* $VF was: spr™® */().spr_u252C__u215B_/* $VF was: spr┬⅛ */(this.spr_u203C_, this.spr_u2046_, this.spr_u2031_ - this.spr_u2046_);
   }

   public void spr_u253C__u2521_/* $VF was: spr┼┡ */() {
      this.spr_u253D__u2521_/* $VF was: spr┽┡ */();
      this.spr_u00A7_ = this.spr_u2122__u00AE_/* $VF was: spr™® */().spr_u252C__u215B_/* $VF was: spr┬⅛ */(this.spr_u203C_, this.spr_u2046_, this.spr_u2031_ - this.spr_u2046_);
   }

   public boolean spr_u2533__u2521_/* $VF was: spr┳┡ */() {
      return this.spr_u2031_ != this.spr_u203C_.length;
   }

   public sprucp(spreen spreen) {
      this(spreen, null);
   }

   public void spr_u2585__u2521_/* $VF was: spr▅┡ */() {
      this.spr_u2020_ = false;
   }

   public spreen spr_u25D1__u250D_/* $VF was: spr◑┍ */() {
      return this.spr_u00A9_;
   }

   public boolean spr_u2440__u2516_/* $VF was: spr⑀┖ */(String s) {
      return sprraia.spr_u2579__u21C6__uFEFF__u2014_/* $VF was: spr╹⇆﻿— */(this.spr_u00A7_, s, 0, sprrgga.spr_u2023__u2042__uFEFF__u2014_/* $VF was: spr‣⁂﻿— */(this.spr_u00A7_.length(), 1024)) != -1;
   }

   public void spr_u2550__u2521_/* $VF was: spr═┡ */() {
      if (this.spr_u2020_) {
         this.spr_u2018_ = 512;
      }
   }

   public boolean spr_u2527__u2529_/* $VF was: spr┧┩ */(byte[] abyte) {
      if (this.spr_u2031_ < abyte.length) {
         return false;
      }

      int i;
      for (int j = i = 0; j < abyte.length; j = ++i) {
         if (this.spr_u203C_[i] != abyte[i]) {
            return false;
         }
      }

      return true;
   }

   private boolean spr_u2524__u2529_() {
      boolean recoveredValue0 = ((com.spire.presentation.packages.sprucp)(this)).spr_u2533__u2521_();
      if ((recoveredValue0 ? 1 : 0) == 0) {
         int recoveredValue1 = this.spr_u2031_;
         int recoveredValue2 = recoveredValue1;
         byte[] recoveredValue3 = this.spr_u203C_;
         int recoveredValue4 = recoveredValue3.length;
         if (recoveredValue4 != 0) {
            byte[] recoveredValue5 = this.spr_u203C_;
            int recoveredValue6 = recoveredValue5.length;
            int recoveredValue7 = (recoveredValue6 * 4);
            byte[] recoveredValue8 = new byte[recoveredValue7];
            this.spr_u203C_ = recoveredValue8;
            this.spr_u215D__u2521_();
            int recoveredValue9 = this.spr_u2031_;
            if (recoveredValue9 <= recoveredValue2) {
               return ((0 & 1) != 0);
            } else {
               return ((1 & 1) != 0);
            }
         } else {
            byte[] recoveredValue10 = new byte[512];
            this.spr_u203C_ = recoveredValue10;
            this.spr_u215D__u2521_();
            int recoveredValue11 = this.spr_u2031_;
            if (recoveredValue11 <= recoveredValue2) {
               return ((0 & 1) != 0);
            } else {
               return ((1 & 1) != 0);
            }
         }
      } else {
         return ((0 & 1) != 0);
      }
   }

   private boolean spr_u244A__u2521_() {
      boolean recoveredValue0 = ((com.spire.presentation.packages.sprucp)(this)).spr_u2533__u2521_();
      if ((recoveredValue0 ? 1 : 0) == 0) {
         int recoveredValue1 = this.spr_u2031_;
         int recoveredValue2 = recoveredValue1;
         byte[] recoveredValue3 = this.spr_u203C_;
         int recoveredValue4 = recoveredValue3.length;
         if (recoveredValue4 != 0) {
            byte[] recoveredValue5 = this.spr_u203C_;
            int recoveredValue6 = recoveredValue5.length;
            int recoveredValue7 = (recoveredValue6 * 2);
            byte[] recoveredValue8 = new byte[recoveredValue7];
            this.spr_u203C_ = recoveredValue8;
            this.spr_u215D__u2521_();
            int recoveredValue9 = this.spr_u2031_;
            if (recoveredValue9 <= recoveredValue2) {
               return ((0 & 1) != 0);
            } else {
               return ((1 & 1) != 0);
            }
         } else {
            byte[] recoveredValue10 = new byte[512];
            this.spr_u203C_ = recoveredValue10;
            this.spr_u215D__u2521_();
            int recoveredValue11 = this.spr_u2031_;
            if (recoveredValue11 <= recoveredValue2) {
               return ((0 & 1) != 0);
            } else {
               return ((1 & 1) != 0);
            }
         }
      } else {
         return ((0 & 1) != 0);
      }
   }

   private void spr_u215D__u2521_() {
      com.spire.presentation.packages.spreen recoveredValue0 = ((com.spire.presentation.packages.sprucp)(this)).spr_u00A9_;
      long recoveredValue1 = ((com.spire.presentation.packages.sprucp)(this)).spr_u2026_;
      ((com.spire.presentation.packages.spreen)(recoveredValue0)).spr_u25CF__u2501_((long)(recoveredValue1));
      ((com.spire.presentation.packages.sprucp)(this)).spr_u2031_ = 0;
      com.spire.presentation.packages.sprucp recoveredValue2 = (com.spire.presentation.packages.sprucp)(this);
      looprecoveredValue3: while (true) {
         com.spire.presentation.packages.spreen recoveredValue4 = ((com.spire.presentation.packages.sprucp)(recoveredValue2)).spr_u00A9_;
         byte[] recoveredValue5 = ((com.spire.presentation.packages.sprucp)(this)).spr_u203C_;
         int recoveredValue6 = ((com.spire.presentation.packages.sprucp)(this)).spr_u2031_;
         byte[] recoveredValue7 = ((com.spire.presentation.packages.sprucp)(this)).spr_u203C_;
         int recoveredValue8 = recoveredValue7.length;
         int recoveredValue9 = ((com.spire.presentation.packages.sprucp)(this)).spr_u2031_;
         int recoveredValue10 = (recoveredValue8 - recoveredValue9);
         int recoveredValue11 = ((com.spire.presentation.packages.spreen)(recoveredValue4)).spr_u2586__u00AC_((byte[])(recoveredValue5), (int)(recoveredValue6), (int)(recoveredValue10));
         int recoveredValue12 = recoveredValue11;
         if (recoveredValue11 <= 0) {
            return;
         } else {
            int recoveredValue13 = ((com.spire.presentation.packages.sprucp)(this)).spr_u2031_;
            int recoveredValue14 = (recoveredValue13 + recoveredValue12);
            ((com.spire.presentation.packages.sprucp)(this)).spr_u2031_ = recoveredValue14;
            com.spire.presentation.packages.sprucp recoveredValue15 = (com.spire.presentation.packages.sprucp)(this);
            recoveredValue2 = recoveredValue15;
            continue looprecoveredValue3;
         }
      }
   }

   private void spr_u251B__u2529_() {
      int recoveredValue0 = ((com.spire.presentation.packages.sprucp)(this)).spr_u2031_;
      byte[] recoveredValue1 = com.spire.presentation.packages.sprctp.spr_u00A9_;
      int recoveredValue2 = recoveredValue1.length;
      if (recoveredValue0 >= recoveredValue2) {
         byte[][] recoveredValue3 = com.spire.presentation.packages.sprucp.spr_u2122_;
         int recoveredValue4 = recoveredValue3.length;
         int recoveredValue5 = (recoveredValue4 - 1);
         ((com.spire.presentation.packages.sprucp)(this)).spr_u201D_ = recoveredValue5;
         com.spire.presentation.packages.sprucp recoveredValue6 = (com.spire.presentation.packages.sprucp)(this);
         looprecoveredValue7: while (true) {
            int recoveredValue8 = ((com.spire.presentation.packages.sprucp)(recoveredValue6)).spr_u201D_;
            if (recoveredValue8 < 0) {
               int recoveredValue9 = ((com.spire.presentation.packages.sprucp)(this)).spr_u201D_;
               if (recoveredValue9 != 5) {
                  ((com.spire.presentation.packages.sprucp)(this)).spr_u2022_ = 0;
                  return;
               } else {
                  int recoveredValue10 = ((com.spire.presentation.packages.sprucp)(this)).spr_u2046_;
                  ((com.spire.presentation.packages.sprucp)(this)).spr_u2022_ = recoveredValue10;
                  return;
               }
            } else {
               byte[][] recoveredValue11 = com.spire.presentation.packages.sprucp.spr_u2122_;
               int recoveredValue12 = ((com.spire.presentation.packages.sprucp)(this)).spr_u201D_;
               byte[] recoveredValue13 = recoveredValue11[recoveredValue12];
               byte[] recoveredValue14 = recoveredValue13;
               int recoveredValue15 = recoveredValue14.length;
               ((com.spire.presentation.packages.sprucp)(this)).spr_u2046_ = recoveredValue15;
               int recoveredValue16 = 0;
               int recoveredValue17 = (int)(recoveredValue16);
               int recoveredValue18 = (int)(0);
               looprecoveredValue19: while (true) {
                  int recoveredValue20 = ((com.spire.presentation.packages.sprucp)(this)).spr_u2046_;
                  if (recoveredValue18 >= recoveredValue20) {
                     int recoveredValue21 = ((com.spire.presentation.packages.sprucp)(this)).spr_u2046_;
                     if (recoveredValue17 != recoveredValue21) {
                        int recoveredValue22 = ((com.spire.presentation.packages.sprucp)(this)).spr_u201D_;
                        int recoveredValue23 = (recoveredValue22 - 1);
                        ((com.spire.presentation.packages.sprucp)(this)).spr_u201D_ = recoveredValue23;
                        com.spire.presentation.packages.sprucp recoveredValue24 = (com.spire.presentation.packages.sprucp)(this);
                        recoveredValue6 = recoveredValue24;
                        continue looprecoveredValue7;
                     } else {
                        int recoveredValue25 = ((com.spire.presentation.packages.sprucp)(this)).spr_u201D_;
                        if (recoveredValue25 != 5) {
                           ((com.spire.presentation.packages.sprucp)(this)).spr_u2022_ = 0;
                           return;
                        } else {
                           int recoveredValue26 = ((com.spire.presentation.packages.sprucp)(this)).spr_u2046_;
                           ((com.spire.presentation.packages.sprucp)(this)).spr_u2022_ = recoveredValue26;
                           return;
                        }
                     }
                  } else {
                     byte recoveredValue27 = recoveredValue14[recoveredValue17];
                     byte[] recoveredValue28 = ((com.spire.presentation.packages.sprucp)(this)).spr_u203C_;
                     byte recoveredValue29 = recoveredValue28[recoveredValue17];
                     if (recoveredValue27 != recoveredValue29) {
                        int recoveredValue30 = ((com.spire.presentation.packages.sprucp)(this)).spr_u2046_;
                        if (recoveredValue17 != recoveredValue30) {
                           int recoveredValue31 = ((com.spire.presentation.packages.sprucp)(this)).spr_u201D_;
                           int recoveredValue32 = (recoveredValue31 - 1);
                           ((com.spire.presentation.packages.sprucp)(this)).spr_u201D_ = recoveredValue32;
                           com.spire.presentation.packages.sprucp recoveredValue33 = (com.spire.presentation.packages.sprucp)(this);
                           recoveredValue6 = recoveredValue33;
                           continue looprecoveredValue7;
                        } else {
                           int recoveredValue34 = ((com.spire.presentation.packages.sprucp)(this)).spr_u201D_;
                           if (recoveredValue34 != 5) {
                              ((com.spire.presentation.packages.sprucp)(this)).spr_u2022_ = 0;
                              return;
                           } else {
                              int recoveredValue35 = ((com.spire.presentation.packages.sprucp)(this)).spr_u2046_;
                              ((com.spire.presentation.packages.sprucp)(this)).spr_u2022_ = recoveredValue35;
                              return;
                           }
                        }
                     } else {
                        int recoveredValue36 = recoveredValue17 + (1);
                        int recoveredValue37 = (int)(recoveredValue36);
                        int recoveredValue38 = (int)(recoveredValue36);
                        recoveredValue17 = recoveredValue37;
                        recoveredValue18 = recoveredValue38;
                        continue looprecoveredValue19;
                     }
                  }
               }
            }
         }
      } else {
         return;
      }
   }
}
