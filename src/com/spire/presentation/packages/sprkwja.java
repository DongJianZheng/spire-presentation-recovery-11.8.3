package com.spire.presentation.packages;

import java.io.Serializable;

public enum sprkwja implements Serializable {
   spr_u201C_(0),
   spr_u2026_(1),
   spr_u00B6_(2),
   spr_u2031_(3),
   spr_u2019_(4),
   spr_u2018_(5);

   private String spr_u2020_;
   private int spr_u203C_;

   public void spr_u2503__u00AC_/* $VF was: spr┃¬ */(String s) {
      this.spr_u2020_ = s;
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u2020_;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public boolean spr_u2120__u2502_/* $VF was: spr℠│ */() {
      switch (sprbyja.spr_u2031_[this.ordinal()]) {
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

   static {
      sprkwja[] asprkwja = new sprkwja[6];
      boolean flag = true;
      asprkwja[0] = spr_u201C_;
      asprkwja[1] = spr_u2026_;
      asprkwja[2] = spr_u00B6_;
      asprkwja[3] = spr_u2031_;
      asprkwja[4] = spr_u2019_;
      asprkwja[5] = spr_u2018_;
   }

   public int spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u203C_;
   }

   public void spr_u224C__u252C_/* $VF was: spr≌┬ */(int i) {
      this.spr_u203C_ = i;
   }

   public static sprkwja spr_u251E__u2512_/* $VF was: spr┞┒ */(String s) {
      if (spr_u2026_.toString().equalsIgnoreCase(s)) {
         return spr_u2026_;
      } else if (spr_u00B6_.toString().equalsIgnoreCase(s)) {
         return spr_u00B6_;
      } else if (spr_u2031_.toString().equalsIgnoreCase(s)) {
         return spr_u2031_;
      } else if (spr_u2019_.toString().equalsIgnoreCase(s)) {
         return spr_u2019_;
      } else if (spr_u2018_.toString().equalsIgnoreCase(s)) {
         return spr_u2018_;
      } else {
         throw new sprfcka(
            new StringBuilder()
               .insert(0, sprchm.spr_u2156__u201C_/* $VF was: spr⅖“ */("Z\u001e4\"a\u0001d\u001ef\u000544l\u0012q\u0005d\u0018{\u001f.Q"))
               .append(s)
               .toString()
         );
      }
   }

   private sprkwja(int arg2) {
      this.spr_u203C_ = arg2;
      this.spr_u2020_ = this.toString();
   }
}
