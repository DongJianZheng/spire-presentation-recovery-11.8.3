package com.spire.presentation.packages;

public class sprnkga {
   public String spr_u2021_;
   public char spr_u2022_;
   public int spr_u00AE_;
   private String spr_u00A9_;
   public String spr_u2019_;
   public String spr_u00B6_;
   public String spr_u201C_;
   public int spr_u2018_;
   public sprxjga spr_u2020_;
   public int spr_u2026_;
   public int spr_u203C_;
   public boolean spr_u201D_;
   public int spr_u2031_;

   public sprnkga(sprxjga sprxjga) {
      this.spr_u2020_ = sprxjga;
      this.spr_u222D_/* $VF was: spr∭ */();
   }

   public void spr_u25CD__u2506_/* $VF was: spr◍┆ */(String s) {
      this.spr_u00A9_ = s;
   }

   public String spr_u2540_/* $VF was: spr╀ */() {
      if (this.spr_u00A9_ != null) {
         return this.spr_u00A9_;
      }

      if (this.spr_u2018_ >= 0) {
         this.spr_u00A9_ = sprxjga.spr_u2542__u2031__uFEFF__u2014_/* $VF was: spr╂‱﻿— */(this.spr_u2020_).spr_u2579__u21C7__uFEFF__u2014_/* $VF was: spr╹⇇﻿— */(this.spr_u2018_, this.spr_u2026_ - this.spr_u2018_);
         return this.spr_u00A9_;
      }

      switch (this.spr_u2031_) {
         case 3:
         case 4:
         case 7:
         case 8:
         case 13:
         case 14:

            this.spr_u00A9_ = sprxjga.spr_u253A__u2031__uFEFF__u2014_/* $VF was: spr┺‱﻿— */(this.spr_u2020_);
            return this.spr_u00A9_;
         case 5:
         case 6:
         case 9:
         case 10:
         case 11:
         case 12:
         default:
            return null;
      }
   }

   public void spr_u222D_/* $VF was: spr∭ */() {
      this.spr_u2018_ = -1;
      this.spr_u00A9_ = null;
      this.spr_u2031_ = 0;
      this.spr_u2019_ = this.spr_u2021_ = this.spr_u201C_ = this.spr_u00B6_ = sprraia.spr_u201D_;
      this.spr_u201D_ = false;
      this.spr_u2022_ = '"';
      this.spr_u203C_ = this.spr_u00AE_ = 0;
   }
}
