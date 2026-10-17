package com.spire.presentation.packages;

public class sprmwja implements sprtca, sprasa, sprkq, Cloneable {
   private int spr_u2018_;
   private boolean spr_u2020_;
   private int spr_u2026_;
   private final sprvvja spr_u203C_;
   private int spr_u201D_;
   private int[] spr_u2031_;

   public Object spr_u201C__u2503_/* $VF was: spr“┃ */() {
      try {
         return this.clone();
      } catch (CloneNotSupportedException clonenotsupportedexception) {
         throw new IllegalStateException(clonenotsupportedexception);
      }
   }

   @Override
   public void spr_u322E__u20DE__u2019_/* $VF was: spr㈮⃞’ */(Object object) {
      this.spr_u2557__uFE3C__uFEFF__u2014_/* $VF was: spr╗︼﻿— */();
      this.spr_u203C_.spr_u2247__u2447__uFEFF__u2014_/* $VF was: spr≇⑇﻿— */(object, this.spr_u2031_);
   }

   @Override
   public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
      com.spire.presentation.packages.sprmwja recoveredValue1 = new com.spire.presentation.packages.sprmwja((com.spire.presentation.packages.sprmwja)(this));
      return (java.lang.Object)(recoveredValue1);
   }

   @Override
   public Object next() {
      this.spr_u2557__uFE3C__uFEFF__u2014_/* $VF was: spr╗︼﻿— */();
      return this.spr_u203C_.spr_u250C__u2449__uFEFF__u2014_/* $VF was: spr┌⑉﻿— */(this.spr_u2031_);
   }

   @Override
   public void remove() {
      throw new sprmmia(sprsvda.spr_u2156__u201C_/* $VF was: spr⅖“ */("iOFLOC^IEN\nWKS\nOL\u0000K\u0000LIREN\u0000YIPE\u0004"));
   }

   @Override
   public boolean hasNext() {
      boolean recoveredValue0 = this.spr_u2020_;
      if ((recoveredValue0 ? 1 : 0) == 0) {
         this.spr_u201C__u233A__uFEFF__u2014_();
         boolean recoveredValue1 = this.spr_u2020_;
         if ((recoveredValue1 ? 1 : 0) != 0) {
            return ((0 & 1) != 0);
         } else {
            return ((1 & 1) != 0);
         }
      } else {
         return ((0 & 1) != 0);
      }
   }

   @Override
   public Object spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      return this.spr_u201C__u2503_/* $VF was: spr“┃ */();
   }

   

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u201D_ = this.spr_u2026_ - 1;
      int[] aint1 = new int[1];
      boolean flag = true;
      aint1[0] = this.spr_u2026_;
      int[] aint = aint1;
      int i = 1;

      int j;
      for (int l = j = 0; l < this.spr_u203C_.spr_u2030__u244A__uFEFF__u2014_/* $VF was: spr‰⑊﻿— */(); l = j) {
         int k = this.spr_u203C_.spr_u2018__u250A_/* $VF was: spr‘┊ */(j);
         this.spr_u2031_[j] = sprrgga.spr_u21C6__u203B__uFEFF__u2014_/* $VF was: spr⇆※﻿— */(aint[0], k, aint);
         j++;
         i *= k;
      }

      j = this.spr_u203C_.spr_u2018__u250A_/* $VF was: spr‘┊ */(this.spr_u2031_.length - 1);
      this.spr_u2031_[this.spr_u2031_.length - 1] = aint[0] - 1;
      i *= j;
      this.spr_u2020_ = i == 0 || this.spr_u2026_ > this.spr_u2018_;
   }


   private void spr_u2557__uFE3C__uFEFF__u2014_() {
      if (this.spr_u201D_ < this.spr_u2026_) {
         throw new spreica(sprsvda.spr_u2156__u201C_("oN_MORKTCOD\u0000BAY\u0000DO^\u0000YTKR^EN"));
      } else if (this.spr_u2020_) {
         throw new spreica(sprreaa.spr_u2156__u201C_("#\u0001\u0013\u0002\u0003\u001d\u0007\u001b\u000f\u0000\bO\u000e\u000e\u0015O\u0007\u0003\u0014\n\u0007\u000b\u001fO\u0003\u0001\u0002\n\u0002"));
      }
   }

   private void spr_u201C__u233A__uFEFF__u2014_() {
      int recoveredValue0 = ((com.spire.presentation.packages.sprmwja)(this)).spr_u201D_;
      int recoveredValue1 = (recoveredValue0 + 1);
      ((com.spire.presentation.packages.sprmwja)(this)).spr_u201D_ = recoveredValue1;
      int recoveredValue2 = ((com.spire.presentation.packages.sprmwja)(this)).spr_u201D_;
      int recoveredValue3 = ((com.spire.presentation.packages.sprmwja)(this)).spr_u2018_;
      if (recoveredValue2 <= recoveredValue3) {
         com.spire.presentation.packages.sprvvja recoveredValue4 = ((com.spire.presentation.packages.sprmwja)(this)).spr_u203C_;
         int recoveredValue5 = ((com.spire.presentation.packages.sprvvja)(recoveredValue4)).spr_u2030__u244A__uFEFF__u2014_();
         int recoveredValue6 = recoveredValue5;
         int[] recoveredValue7 = ((com.spire.presentation.packages.sprmwja)(this)).spr_u2031_;
         int recoveredValue8 = (recoveredValue6 - 1);
         int recoveredValue9 = recoveredValue7[recoveredValue8];
         int recoveredValue10 = (recoveredValue9 + 1);
         recoveredValue7[recoveredValue8] = recoveredValue10;
         int recoveredValue11 = (recoveredValue6 - 1);
         int recoveredValue12 = recoveredValue11;
         int recoveredValue13 = (int)(recoveredValue12);
         int recoveredValue14 = (int)(recoveredValue11);
         looprecoveredValue15: while (true) {
            if (recoveredValue14 < 0) {
               return;
            } else {
               int[] recoveredValue16 = ((com.spire.presentation.packages.sprmwja)(this)).spr_u2031_;
               int recoveredValue17 = recoveredValue16[recoveredValue13];
               com.spire.presentation.packages.sprvvja recoveredValue18 = ((com.spire.presentation.packages.sprmwja)(this)).spr_u203C_;
               int recoveredValue19 = ((com.spire.presentation.packages.sprvvja)(recoveredValue18)).spr_u232E__u2447__uFEFF__u2014_((int)(recoveredValue13));
               if (recoveredValue17 <= recoveredValue19) {
                  int recoveredValue20 = recoveredValue13 + (-1);
                  int recoveredValue21 = (int)(recoveredValue20);
                  int recoveredValue22 = (int)(recoveredValue20);
                  recoveredValue13 = recoveredValue21;
                  recoveredValue14 = recoveredValue22;
                  continue looprecoveredValue15;
               } else {
                  if (recoveredValue13 != 0) {
                     int recoveredValue23 = recoveredValue13;
                     int recoveredValue24 = (int)(recoveredValue23);
                     int recoveredValue25 = (int)(recoveredValue13);
                     looprecoveredValue26: while (true) {
                        if (recoveredValue25 >= recoveredValue6) {
                           int[] recoveredValue27 = ((com.spire.presentation.packages.sprmwja)(this)).spr_u2031_;
                           int recoveredValue28 = (recoveredValue13 - 1);
                           int recoveredValue29 = recoveredValue27[recoveredValue28];
                           int recoveredValue30 = (recoveredValue29 + 1);
                           recoveredValue27[recoveredValue28] = recoveredValue30;
                           int recoveredValue31 = recoveredValue13 + (-1);
                           int recoveredValue32 = (int)(recoveredValue31);
                           int recoveredValue33 = (int)(recoveredValue31);
                           recoveredValue13 = recoveredValue32;
                           recoveredValue14 = recoveredValue33;
                           continue looprecoveredValue15;
                        } else {
                           int[] recoveredValue34 = ((com.spire.presentation.packages.sprmwja)(this)).spr_u2031_;
                           com.spire.presentation.packages.sprvvja recoveredValue35 = ((com.spire.presentation.packages.sprmwja)(this)).spr_u203C_;
                           int recoveredValue36 = ((com.spire.presentation.packages.sprvvja)(recoveredValue35)).spr_u2440__u244A__uFEFF__u2014_((int)(recoveredValue24));
                           int recoveredValue37 = recoveredValue24 + (1);
                           recoveredValue34[recoveredValue24] = recoveredValue36;
                           int recoveredValue38 = (int)(recoveredValue37);
                           int recoveredValue39 = (int)(recoveredValue37);
                           recoveredValue24 = recoveredValue38;
                           recoveredValue25 = recoveredValue39;
                           continue looprecoveredValue26;
                        }
                     }
                  } else {
                     ((com.spire.presentation.packages.sprmwja)(this)).spr_u2020_ = ((1 & 1) != 0);
                     int[] recoveredValue40 = ((com.spire.presentation.packages.sprmwja)(this)).spr_u2031_;
                     com.spire.presentation.packages.sprvvja recoveredValue41 = ((com.spire.presentation.packages.sprmwja)(this)).spr_u203C_;
                     int recoveredValue42 = ((com.spire.presentation.packages.sprvvja)(recoveredValue41)).spr_u2440__u244A__uFEFF__u2014_((int)(0));
                     recoveredValue40[0] = recoveredValue42;
                     return;
                  }
               }
            }
         }
      } else {
         ((com.spire.presentation.packages.sprmwja)(this)).spr_u2020_ = ((1 & 1) != 0);
         return;
      }
   }


   private sprmwja(com.spire.presentation.packages.sprmwja arg0) {
      super();
      com.spire.presentation.packages.sprvvja recoveredValue0 = ((com.spire.presentation.packages.sprmwja)(arg0)).spr_u203C_;
      this.spr_u203C_ = recoveredValue0;
      int recoveredValue1 = ((com.spire.presentation.packages.sprmwja)(arg0)).spr_u2018_;
      this.spr_u2018_ = recoveredValue1;
      int recoveredValue2 = ((com.spire.presentation.packages.sprmwja)(arg0)).spr_u201D_;
      this.spr_u201D_ = recoveredValue2;
      int recoveredValue3 = ((com.spire.presentation.packages.sprmwja)(arg0)).spr_u2026_;
      this.spr_u2026_ = recoveredValue3;
      boolean recoveredValue4 = ((com.spire.presentation.packages.sprmwja)(arg0)).spr_u2020_;
      this.spr_u2020_ = recoveredValue4;
      int[] recoveredValue5 = ((com.spire.presentation.packages.sprmwja)(arg0)).spr_u2031_;
      java.lang.Object recoveredValue6 = ((int[])(recoveredValue5)).clone();
      int[] recoveredValue7 = (int[])((java.lang.Object)(recoveredValue6));
      this.spr_u2031_ = recoveredValue7;
      return;
   }

   public sprmwja(com.spire.presentation.packages.sprvvja arg0, int arg1, int arg2) {
      super();
      this.spr_u203C_ = arg0;
      this.spr_u2026_ = arg1;
      int recoveredValue0 = (arg1 + arg2);
      int recoveredValue1 = (recoveredValue0 - 1);
      this.spr_u2018_ = recoveredValue1;
      int recoveredValue2 = ((com.spire.presentation.packages.sprvvja)(arg0)).spr_u2030__u244A__uFEFF__u2014_();
      int[] recoveredValue3 = new int[recoveredValue2];
      this.spr_u2031_ = recoveredValue3;
      ((com.spire.presentation.packages.sprmwja)(this)).spr_u2504_();
      return;
   }
}
