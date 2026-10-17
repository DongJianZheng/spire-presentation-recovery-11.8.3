package com.spire.presentation.packages;

import java.io.Serializable;

public enum sprscka implements Serializable {
   spr_u201C_(0),
   spr_u2020_(1),
   spr_u00B6_(2),
   spr_u2031_(4),
   spr_u201D_(5);

   private String spr_u2026_;
   private int spr_u203C_;

   public void spr_u2503__u00AC_/* $VF was: spr┃¬ */(String s) {
      this.spr_u2026_ = s;
   }

   public static sprscka spr_u251E__u2512_/* $VF was: spr┞┒ */(String s) {
      if (spr_u201C_.toString().equalsIgnoreCase(s)) {
         return spr_u201C_;
      } else if (spr_u2020_.toString().equalsIgnoreCase(s)) {
         return spr_u2020_;
      } else if (spr_u00B6_.toString().equalsIgnoreCase(s)) {
         return spr_u00B6_;
      } else if (spr_u2031_.toString().equalsIgnoreCase(s)) {
         return spr_u2031_;
      } else if (spr_u201D_.toString().equalsIgnoreCase(s)) {
         return spr_u201D_;
      } else {
         throw new sprfcka(new StringBuilder().insert(0, sprnkha.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016cx_-|(c*xxI o=x(e7bb,")).append(s).toString());
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public boolean spr_u2120__u2502_/* $VF was: spr℠│ */() {
      switch (sprdgka.spr_u2031_[this.ordinal()]) {
         case 1:
         case 2:
         case 3:
         case 4:
         case 5:

            return true;
         default:
            return false;
      }
   }

   public int spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u203C_;
   }

   static {
      sprscka[] asprscka = new sprscka[5];
      boolean flag = true;
      asprscka[0] = spr_u201C_;
      asprscka[1] = spr_u2020_;
      asprscka[2] = spr_u00B6_;
      asprscka[3] = spr_u2031_;
      asprscka[4] = spr_u201D_;
   }

   public void spr_u224C__u252C_/* $VF was: spr≌┬ */(int i) {
      this.spr_u203C_ = i;
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u2026_;
   }

   private sprscka(int arg2) {
      this.spr_u203C_ = arg2;
      this.spr_u2026_ = this.toString();
   }
}
