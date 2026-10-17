package com.spire.presentation.packages;

public class sprecea {
   public final sprcmea spr_u00A9_;

   public int spr_u00AE_;
   public long spr_u2019_;
   public long spr_u00B6_;
   public int spr_u201C_;
   public sprecea spr_u2018_;
   public int spr_u2020_;
   public long spr_u2026_;
   public sprecea[] spr_u203C_;
   public boolean spr_u201D_;
   public int spr_u2031_;

   public int spr_u00B6__u25A1_/* $VF was: spr¶□ */() {
      int i = (int)this.spr_u2019_ / this.spr_u00AE_;
      int j = (int)this.spr_u00B6_ / this.spr_u00AE_;
      int k = (int)this.spr_u2026_ / this.spr_u00AE_;
      return 0xFF000000 | (0xFF & i) << 16 | (0xFF & j) << 8 | 0xFF & k;
   }

   public int spr_u2518__u00A9__uFEFF__u2014_/* $VF was: spr┘©﻿— */() {
      if (this.spr_u201D_) {
         return 0;
      }

      int i = 0;

      int j;
      for (int k = j = 0; k < this.spr_u203C_.length; k = ++j) {
         if (this.spr_u203C_[j] != null) {
            if (this.spr_u203C_[j].spr_u201D_) {
               i++;
            } else {
               i += this.spr_u203C_[j].spr_u2518__u00A9__uFEFF__u2014_/* $VF was: spr┘©﻿— */();
            }
         }
      }

      return i;
   }

   public sprecea(sprcmea sprcmea) {
      this.spr_u00A9_ = sprcmea;
      this.spr_u201D_ = false;
      this.spr_u201C_ = 0;
      this.spr_u2031_ = 0;
      sprecea[] asprecea = new sprecea[8];
      boolean flag = true;
      this.spr_u203C_ = asprecea;

      int i;
      for (int j = i = 0; j < 8; j = i) {
         this.spr_u203C_[i++] = null;
      }

      this.spr_u00AE_ = 0;
      this.spr_u2019_ = this.spr_u00B6_ = this.spr_u2026_ = 0L;
      this.spr_u2020_ = 0;
   }
}
