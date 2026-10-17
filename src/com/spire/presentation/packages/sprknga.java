package com.spire.presentation.packages;

public class sprknga implements Comparable {
   public double spr_u2026_;
   public sprbtga spr_u203C_;
   public int spr_u201D_;
   public sprelga spr_u2031_;

   @Override
   public int compareTo(Object object) {
      sprknga sprkngax = this;
      sprknga sprkngax__local12_15 = (sprknga)object;
      int i;
      return (i = Double.compare(sprkngax__local12_15.spr_u2026_, sprkngax__local12_15.spr_u2026_)) != 0 ? i : sprmija.spr_u215D__u21C7__uFEFF__u2014_/* $VF was: spr⅝⇇﻿— */(sprkngax__local12_15.spr_u201D_, sprkngax__local12_15.spr_u201D_);
   }

   public sprknga(sprelga sprelga, sprbtga sprbtga) {
      this.spr_u2031_ = sprelga;
      this.spr_u203C_ = sprbtga;
      this.spr_u2026_ = sprbtga.spr_uFE3C__u21A0__uFEFF__u2014_/* $VF was: spr︼↠﻿— */();
      this.spr_u201D_ = sprelga.spr_u2031_;
   }

   public sprknga(sprelga sprelga, double d0) {
      this.spr_u2031_ = sprelga;
      this.spr_u203C_ = sprelga.spr_u2512__u203C__uFEFF__u2014_/* $VF was: spr┒‼﻿— */();
      this.spr_u2026_ = d0;
      this.spr_u201D_ = sprelga.spr_u2031_;
   }

   public boolean spr_u258A__u203B__uFEFF__u2014_/* $VF was: spr▊※﻿— */(sprzzga sprzzga, sprhnga sprhnga) {
      return sprhnga.spr_u253B__u203C__uFEFF__u2014_/* $VF was: spr┻‼﻿— */(this.spr_u203C_, sprzzga);
   }
}
