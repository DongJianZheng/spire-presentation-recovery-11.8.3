package com.spire.presentation.packages;

public abstract class sprwcfa implements sprhba {
   public final sprhba spr_u00AE_;
   public int spr_u00A9_;
   public final sproqfa spr_u2019_;
   public boolean spr_u00B6_ = false;
   private final int spr_u201C_;
   public final sprvna spr_u2018_;
   private final int spr_u2020_;
   public int spr_u2026_;
   public final sprcrfa spr_u203C_ = new sprcrfa();
   public int spr_u201D_;
   public int spr_u2031_;

   public static sprwcfa spr_u21AE__u2018__uFEFF__u2014_/* $VF was: spr↮‘﻿— */(int i, int j, sprvna sprvna, int k, int l, sprcrfa sprcrfa, sprhba sprhba) {
      return spr_u2529__u2018__uFEFF__u2014_/* $VF was: spr┩‘﻿— */(i, j, sprvna, k, l, sprcrfa.spr_u215C__u2530_/* $VF was: spr⅜┰ */(), sprhba, false, 0, 0);
   }

   public int spr_u2507__u2019__uFEFF__u2014_/* $VF was: spr┇’﻿— */(int i) {
      int j = i;
      if (this.spr_u00B6_ && i == this.spr_u201D_) {
         j = this.spr_u2026_;
      }

      return j;
   }

   public static sprwcfa spr_u2529__u2018__uFEFF__u2014_/* $VF was: spr┩‘﻿— */(int i, int j, sprvna sprvna, int k, int l, sprcrfa sprcrfa, sprhba sprhba, boolean i1, int j1, int k1) {
      switch (i) {
         case 0:
            return new sprbafa(k, l, sprcrfa.spr_u215C__u2530_/* $VF was: spr⅜┰ */(), j, sprhba, (boolean)i1, j1, k1);
         case 1:
            return new sprccfa(k, l, sprcrfa.spr_u215C__u2530_/* $VF was: spr⅜┰ */(), j, sprvna, sprhba, (boolean)i1, j1, k1);
         default:
            throw new sprawja(sprojn.spr_u2156__u201C_/* $VF was: spr⅖“ */("?*/+>12-<\u000e>73,?"));
      }
   }

   public sprwcfa(int i, int j, int k, sprcrfa sprcrfa, sprhba sprhba, boolean l, int i1, int j1, sprvna sprvna) {
      this(i, j, k, sprcrfa.spr_u215C__u2530_/* $VF was: spr⅜┰ */(), sprhba, sprvna);
      this.spr_u00B6_ = (boolean)l;
      this.spr_u00A9_ = i1;
      this.spr_u201D_ = i1;
      this.spr_u2031_ = j1;
      this.spr_u2026_ = j1;
   }

   public sprwcfa(int i, int j, int k, sprcrfa sprcrfa, sprhba sprhba, sprvna sprvna) {
      this.spr_u00A9_ = 0;
      this.spr_u201D_ = 0;
      this.spr_u2026_ = 0;
      this.spr_u00AE_ = sprhba;
      this.spr_u201C_ = i;
      this.spr_u2020_ = j;
      sprcrfa.spr_u258E__u201C__uFEFF__u2014_/* $VF was: spr▎“﻿— */(this.spr_u203C_);
      sprwcfa sprwcfa;
      if (sprvna == null) {
         switch (k) {
            case 1:
               sprwcfa = this;


               this.spr_u2018_ = sprtkfa.spr_u00AE__u201C__uFEFF__u2014_/* $VF was: spr®“﻿— */();
               break;
            case 4:
               sprwcfa = this;
               this.spr_u2018_ = sprtkfa.spr_uFE3C__u201C__uFEFF__u2014_/* $VF was: spr︼“﻿— */(false);
               break;
            case 8:
               sprwcfa = this;
               this.spr_u2018_ = sprtkfa.spr_u3027__u2019__uFEFF__u2014_/* $VF was: spr〧’﻿— */(false);
               break;
            default:
               throw new sprawja(sprtkfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010m\u0006w"));
         }
      } else {
         sprwcfa = this;
         this.spr_u2018_ = sprvna;
      }

      this.spr_u2019_ = new sproqfa(this.spr_u2018_);
   }

   @Override
   public abstract void spr_u25A0__u2018_/* $VF was: spr■‘ */(sprcrfa sprcrfa, int[] aint, sprkrfa sprkrfa, sprkrfa sprkrfa2);

   public int spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() {
      return this.spr_u2020_;
   }

   public int spr_u222B__u00AC_/* $VF was: spr∫¬ */() {
      return this.spr_u201C_;
   }
}
