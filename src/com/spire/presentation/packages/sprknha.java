package com.spire.presentation.packages;

public class sprknha extends sprnmga {
   private sprnmga spr_u2026_;
   private boolean spr_u203C_;
   private boolean spr_u201D_;
   private int spr_u2031_ = 0;

   public sprnmga spr_u258E__u2507_/* $VF was: spr▎┇ */() {
      return this.spr_u2026_;
   }

   public sprknha(sprnmga sprnmga) {
      this(sprnmga, true);
   }

   @Override
   public int spr_u258D__u2030__uFEFF__u2014_/* $VF was: spr▍‰﻿— */() {
      return this.spr_u201D_ ? this.spr_u2026_.spr_u258D__u2030__uFEFF__u2014_/* $VF was: spr▍‰﻿— */() : this.spr_u2031_;
   }

   public sprknha(sprnmga sprnmga, boolean i) {
      this.spr_u2026_ = sprnmga;
      this.spr_u201D_ = (boolean)i;
      this.spr_u203C_ = true;
   }

   @Override
   public String spr_u2525__u253B_/* $VF was: spr┥┻ */() {
      return this.spr_u2026_.spr_u2525__u253B_/* $VF was: spr┥┻ */();
   }

   @Override
   public void spr_u2541__u2030__uFEFF__u2014_/* $VF was: spr╁‰﻿— */(char[] achar, int i, int j) {
      this.spr_u2026_.spr_u2541__u2030__uFEFF__u2014_/* $VF was: spr╁‰﻿— */(achar, i, j);
      if (this.spr_u2031_ == 0) {
         this.spr_u2031_ = 1;
      } else {
         this.spr_u2031_ = 4;
      }
   }

   @Override
   public void spr_u25CF__u25A8_/* $VF was: spr●▨ */(String s) {
      this.spr_u2026_.spr_u25CF__u25A8_/* $VF was: spr●▨ */(s);
      if (this.spr_u2031_ == 0) {
         this.spr_u2031_ = 1;
      } else {
         this.spr_u2031_ = 4;
      }
   }

   @Override
   public void spr_u2543__u2507_/* $VF was: spr╃┇ */(String s, String s1, String s2, String s3) {
      this.spr_u2026_.spr_u2543__u2507_/* $VF was: spr╃┇ */(s, s1, s2, s3);
      this.spr_u2031_ = 1;
   }

   @Override
   public void spr_u233E__u25A7_/* $VF was: spr⌾▧ */(boolean i) {
      this.spr_u2026_.spr_u233E__u25A7_/* $VF was: spr⌾▧ */((boolean)i);
      this.spr_u2031_ = 1;
   }

   @Override
   public void spr_u233A__u2030__uFEFF__u2014_/* $VF was: spr⌺‰﻿— */(byte[] abyte, int i, int j) {
      this.spr_u2026_.spr_u233A__u2030__uFEFF__u2014_/* $VF was: spr⌺‰﻿— */(abyte, i, j);
      this.spr_u2031_ = 4;
   }

   @Override
   public void spr_u2102__u203C__uFEFF__u2014_/* $VF was: sprℂ‼﻿— */(String s) {
      this.spr_u2026_.spr_u2102__u203C__uFEFF__u2014_/* $VF was: sprℂ‼﻿— */(s);
      this.spr_u2031_ = 4;
   }

   @Override
   public void spr_u25A5__u2030__uFEFF__u2014_/* $VF was: spr▥‰﻿— */(String s) {
      this.spr_u2026_.spr_u25A5__u2030__uFEFF__u2014_/* $VF was: spr▥‰﻿— */(s);
      this.spr_u2031_ = 4;
   }

   @Override
   public void spr_u2120__u25A8_/* $VF was: spr℠▨ */() {
      this.spr_u2026_.spr_u2120__u25A8_/* $VF was: spr℠▨ */();
      this.spr_u2031_ = 0;
   }

   @Override
   public void spr_u2023__u2508_/* $VF was: spr‣┈ */(String s, String s1) {
      this.spr_u2026_.spr_u2023__u2508_/* $VF was: spr‣┈ */(s, s1);
      if (this.spr_u2031_ == 0) {
         this.spr_u2031_ = 1;
      } else {
         this.spr_u2031_ = 4;
      }
   }

   @Override
   public void spr_u2026__u2030__uFEFF__u2014_/* $VF was: spr…‰﻿— */(char[] achar, int i, int j) {
      this.spr_u2026_.spr_u2026__u2030__uFEFF__u2014_/* $VF was: spr…‰﻿— */(achar, i, j);
      this.spr_u2031_ = 4;
   }

   @Override
   public void spr_u2593__u25A8_/* $VF was: spr▓▨ */(sprlnga sprlnga, boolean i) {
      this.spr_u2026_.spr_u2593__u25A8_/* $VF was: spr▓▨ */(sprlnga, (boolean)i);
   }

   @Override
   public String spr_u3027__u2018_/* $VF was: spr〧‘ */(String s) {
      if (!this.spr_u203C_) {
         return sprraia.spr_u201D_;
      }

      try {
         return this.spr_u2026_.spr_u3027__u2018_/* $VF was: spr〧‘ */(s);
      } catch (sprmmia sprmmia) {
         this.spr_u203C_ = false;
         return sprraia.spr_u201D_;
      } catch (sprcqq sprcqq) {
         throw sprcqq;
      }
   }

   @Override
   public void spr_u2533__u2030__uFEFF__u2014_/* $VF was: spr┳‰﻿— */(String s, String s1) {
      this.spr_u2026_.spr_u2533__u2030__uFEFF__u2014_/* $VF was: spr┳‰﻿— */(s, s1);
      this.spr_u2031_ = 4;
   }

   @Override
   public void spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */() {
      if (this.spr_u2031_ != 5) {
         this.spr_u2026_.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
      }

      this.spr_u2031_ = 5;
   }

   @Override
   public void spr_u2541__u2508_/* $VF was: spr╁┈ */(String s) {
      this.spr_u2026_.spr_u2541__u2508_/* $VF was: spr╁┈ */(s);
      if (this.spr_u2031_ == 0) {
         this.spr_u2031_ = 1;
      } else {
         this.spr_u2031_ = 4;
      }
   }

   @Override
   public void spr_u251C__u00AC_/* $VF was: spr├¬ */(byte[] abyte, int i, int j) {
      this.spr_u2026_.spr_u251C__u00AC_/* $VF was: spr├¬ */(abyte, i, j);
      this.spr_u2031_ = 4;
   }

   @Override
   public void spr_u2018__u2031__uFEFF__u2014_/* $VF was: spr‘‱﻿— */(char i, char j) {
      this.spr_u2026_.spr_u2018__u2031__uFEFF__u2014_/* $VF was: spr‘‱﻿— */((char)i, (char)j);
      this.spr_u2031_ = 4;
   }

   @Override
   public void spr_u2526__u2030__uFEFF__u2014_/* $VF was: spr┦‰﻿— */() {
      this.spr_u2026_.spr_u2526__u2030__uFEFF__u2014_/* $VF was: spr┦‰﻿— */();
      this.spr_u2031_ = 2;
   }

   @Override
   public void spr_u2155__u25A8_/* $VF was: spr⅕▨ */() {
      this.spr_u2026_.spr_u2155__u25A8_/* $VF was: spr⅕▨ */();
      this.spr_u2031_ = 1;
   }

   @Override
   public void spr_u2159__u2030__uFEFF__u2014_/* $VF was: spr⅙‰﻿— */(String s, String s1, String s2) {
      this.spr_u2026_.spr_u2159__u2030__uFEFF__u2014_/* $VF was: spr⅙‰﻿— */(s, s1, s2);
      this.spr_u2031_ = 3;
   }

   @Override
   public void spr_u2529__u25A7_/* $VF was: spr┩▧ */(String s, String s1, String s2) {
      this.spr_u2026_.spr_u2529__u25A7_/* $VF was: spr┩▧ */(s, s1, s2);
      this.spr_u2031_ = 2;
   }

   @Override
   public void spr_u2551__u25A8_/* $VF was: spr║▨ */() {
      this.spr_u2026_.spr_u2551__u25A8_/* $VF was: spr║▨ */();
      this.spr_u2031_ = 4;
   }

   @Override
   public int spr_u2516__u253B_/* $VF was: spr┖┻ */() {
      return this.spr_u2026_.spr_u2516__u253B_/* $VF was: spr┖┻ */();
   }

   @Override
   public void spr_u2546__u25A8_/* $VF was: spr╆▨ */() {
      this.spr_u2026_.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
      this.spr_u2031_ = 4;
   }

   @Override
   public void spr_u21C6__u00A9_/* $VF was: spr⇆© */(String s) {
      this.spr_u2026_.spr_u21C6__u00A9_/* $VF was: spr⇆© */(s);
      if (this.spr_u2031_ == 0) {
         this.spr_u2031_ = 1;
      } else {
         this.spr_u2031_ = 4;
      }
   }

   @Override
   public void spr_u2578__u2507_/* $VF was: spr╸┇ */(String s) {
      this.spr_u2026_.spr_u2578__u2507_/* $VF was: spr╸┇ */(s);
      this.spr_u2031_ = 4;
   }

   @Override
   public void spr_u215E__u2030__uFEFF__u2014_/* $VF was: spr⅞‰﻿— */(String s) {
      this.spr_u2026_.spr_u215E__u2030__uFEFF__u2014_/* $VF was: spr⅞‰﻿— */(s);
      this.spr_u2031_ = 4;
   }

   @Override
   public void spr_u246B__u2030__uFEFF__u2014_/* $VF was: spr⑫‰﻿— */(char i) {
      this.spr_u2026_.spr_u246B__u2030__uFEFF__u2014_/* $VF was: spr⑫‰﻿— */((char)i);
      this.spr_u2031_ = 4;
   }

   @Override
   public void spr_u222D__u00AE_/* $VF was: spr∭® */() {
      this.spr_u2026_.spr_u222D__u00AE_/* $VF was: spr∭® */();
   }

   @Override
   public void spr_u2525__u00AC_/* $VF was: spr┥¬ */(String s) {
      this.spr_u2026_.spr_u2525__u00AC_/* $VF was: spr┥¬ */(s);
      this.spr_u2031_ = 4;
   }
}
