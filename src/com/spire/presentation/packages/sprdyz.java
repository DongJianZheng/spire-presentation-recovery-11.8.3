package com.spire.presentation.packages;

import java.util.Iterator;

@sprtea
public class sprdyz implements Iterable, Iterator {
   private int spr_u2020_ = -1;
   private int spr_u2026_;
   private static final int spr_u203C_ = 65535;
   private String spr_u201D_;
   private int spr_u2031_;

   public char[] spr_u233C__u25A1_/* $VF was: spr⌼□ */() {
      sprvrx sprvrx = new sprvrx();
      Iterator a;
      Iterator iterator1 = a = this.iterator();

      while (iterator1.hasNext()) {
         int ax = (Integer)a.next();
         iterator1 = a;
         sprvrx.add((char)ax);
      }

      return this.spr_u253E__u25A1_/* $VF was: spr┾□ */(sprvrx.toArray());
   }

   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u2026_ = 0;
   }

   public int spr_u222E__u252A_/* $VF was: spr∮┪ */() {
      sprdyz sprdyz;
      if (this.spr_u2026_ >= this.spr_u201D_.length()) {
         sprdyz = this;
         this.spr_u2020_ = -1;
      } else if (sprpzz.spr_u06E9__u2523_/* $VF was: spr۩┣ */(this.spr_u201D_, this.spr_u2026_)) {
         sprdyz = this;
         this.spr_u2020_ = sprpzz.spr_u2525__u252A_/* $VF was: spr┥┪ */(this.spr_u201D_, this.spr_u2026_);
         this.spr_u2026_ += 2;
      } else {
         sprdyz = this;
         this.spr_u2020_ = this.spr_u201D_.charAt(this.spr_u2026_);
         this.spr_u2026_++;
      }

      return sprdyz.spr_u2020_;
   }

   public String[] spr_u257A__uFEFF__u2014_/* $VF was: spr╺﻿— */() {
      sprvrx sprvrx = new sprvrx();

      Iterator a;
      for (Iterator iterator1 = a = this.iterator(); iterator1.hasNext(); iterator1 = a) {
         int i = (Integer)a.next();
         sprvrx.add(i <= 65535 ? this.spr_u201D_.substring(this.spr_u2026_ - 1, this.spr_u2026_ - 1 + 1) : this.spr_u201D_.substring(this.spr_u2026_ - 2, this.spr_u2026_ - 2 + 2));
      }

      return this.spr_u2521__u25A1_/* $VF was: spr┡□ */(sprvrx.toArray());
   }

   @Override
   public Object next() {
      if (this.spr_u2026_ == 0) {
         throw new IllegalStateException(sprlya.spr_u2156__u201C_/* $VF was: spr⅖“ */("CZsYcFg@iF&\\gG&Zi@&VcQh\u0014u@gFrQb\u001a"));
      } else {
         return this.spr_u2031_;
      }
   }

   public int spr_u215A__u2506_/* $VF was: spr⅚┆ */() {
      return this.spr_u222E__u252A_/* $VF was: spr∮┪ */();
   }

   public int spr_u2515__u25A0_/* $VF was: spr┕■ */() {
      if (this.spr_u2026_ <= 0) {
         return 0;
      } else {
         return this.spr_u2031_ <= 65535 ? 1 : 2;
      }
   }

   public String spr_u2553__u25A0_/* $VF was: spr╓■ */() {
      String s = "";
      if (this.spr_u2026_ > 0) {
         s = this.spr_u2031_ <= 65535 ? this.spr_u201D_.substring(this.spr_u2026_ - 1, this.spr_u2026_ - 1 + 1) : this.spr_u201D_.substring(this.spr_u2026_ - 2, this.spr_u2026_ - 2 + 2);
      }

      return s;
   }

   @Override
   public void remove() {
      throw new UnsupportedOperationException();
   }

   public static int spr_u21C6__u2523_/* $VF was: spr⇆┣ */(String s) {
      int i = 0;

      sprdyz a;
      for (sprdyz sprdyzx = a = new sprdyz(s); sprdyzx.hasNext(); i++) {
         sprdyzx = a;
      }

      return i;
   }

   public sprdyz(String s) {
      this.spr_u201D_ = s;
      this.spr_u2504_/* $VF was: spr┄ */();
   }

   @Override
   public boolean hasNext() {
      if (this.spr_u2020_ > 0) {
         this.spr_u2031_ = this.spr_u2020_;
         this.spr_u2020_ = -1;
         return true;
      } else if (this.spr_u2026_ >= this.spr_u201D_.length()) {
         return false;
      } else if (sprpzz.spr_u06E9__u2523_/* $VF was: spr۩┣ */(this.spr_u201D_, this.spr_u2026_)) {
         this.spr_u2031_ = sprpzz.spr_u2525__u252A_/* $VF was: spr┥┪ */(this.spr_u201D_, this.spr_u2026_);
         this.spr_u2026_ += 2;
         return true;
      } else {
         this.spr_u2031_ = this.spr_u201D_.charAt(this.spr_u2026_);
         this.spr_u2026_++;
         return true;
      }
   }

   @Override
   public Iterator iterator() {
      return this;
   }

   private java.lang.String[] spr_u2521__u25A1_(java.lang.Object[] arg0) {
      int recoveredValue0 = arg0.length;
      if (recoveredValue0 >= 0) {
         int recoveredValue1 = arg0.length;
         java.lang.String[] recoveredValue2 = new java.lang.String[recoveredValue1];
         java.lang.String[] recoveredValue3 = recoveredValue2;
         int recoveredValue4 = 0;
         int recoveredValue5 = (int)(recoveredValue4);
         int recoveredValue6 = (int)(0);
         looprecoveredValue7: while (true) {
            int recoveredValue8 = arg0.length;
            if (recoveredValue6 >= recoveredValue8) {
               return (java.lang.String[])(recoveredValue3);
            } else {
               java.lang.Object recoveredValue9 = arg0[recoveredValue5];
               java.lang.String recoveredValue10 = ((java.lang.Object)(recoveredValue9)).toString();
               int recoveredValue11 = recoveredValue5 + (1);
               ((java.lang.Object[])(recoveredValue3))[recoveredValue5] = recoveredValue10;
               int recoveredValue12 = (int)(recoveredValue11);
               int recoveredValue13 = (int)(recoveredValue11);
               recoveredValue5 = recoveredValue12;
               recoveredValue6 = recoveredValue13;
               continue looprecoveredValue7;
            }
         }
      } else {
         return (java.lang.String[])(null);
      }
   }

   private char[] spr_u253E__u25A1_(java.lang.Object[] arg0) {
      int recoveredValue0 = arg0.length;
      if (recoveredValue0 >= 0) {
         int recoveredValue1 = arg0.length;
         char[] recoveredValue2 = new char[recoveredValue1];
         char[] recoveredValue3 = recoveredValue2;
         int recoveredValue4 = 0;
         int recoveredValue5 = (int)(recoveredValue4);
         int recoveredValue6 = (int)(0);
         looprecoveredValue7: while (true) {
            int recoveredValue8 = arg0.length;
            if (recoveredValue6 >= recoveredValue8) {
               return (char[])(recoveredValue3);
            } else {
               java.lang.Object recoveredValue9 = arg0[recoveredValue5];
               java.lang.Character recoveredValue10 = (java.lang.Character)(recoveredValue9);
               char recoveredValue11 = ((java.lang.Character)(recoveredValue10)).charValue();
               int recoveredValue12 = recoveredValue5 + (1);
               recoveredValue3[recoveredValue5] = recoveredValue11;
               int recoveredValue13 = (int)(recoveredValue12);
               int recoveredValue14 = (int)(recoveredValue12);
               recoveredValue5 = recoveredValue13;
               recoveredValue6 = recoveredValue14;
               continue looprecoveredValue7;
            }
         }
      } else {
         return (char[])(null);
      }
   }
}
