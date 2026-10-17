package com.spire.presentation.packages;

public class sprosl implements sprtr {
   private boolean spr_u203C_;
   private Integer spr_u201D_;
   private boolean spr_u2031_ = true;

   public sprosl(boolean i) {
      this.spr_u201D_ = null;
      this.spr_u203C_ = true;
      this.spr_u203C_ = (boolean)i;
   }

   @Override
   public void spr_u2527__u2013_/* $VF was: spr┧– */(sprxwl sprxwl, sprtpl sprtpl) throws spreyl {
      sprxwl.spr_u21C6__u2500_/* $VF was: spr⇆─ */(sprrdm.spr_u232C_);
      if (!this.spr_u2031_) {
         throw new spreyl(sprugb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012o#g3.3a>}$|1g>z#.&g?b1z5jj.9}#{5|pg#.>a$.1.\u0013O"));
      }

      sprbcm sprbcm = com.spire.presentation.packages.sprbcm.spr_u2122__u222C_/* $VF was: spr™∬ */(sprtpl.spr_u25A1__u201D_/* $VF was: spr□” */());
      this.spr_u2031_ = sprbcm != null && sprbcm.spr_u2578__u21C7_/* $VF was: spr╸⇇ */() || sprbcm == null && !this.spr_u203C_;
      if (this.spr_u201D_ != null && !sprtpl.spr_u2019__u203B_/* $VF was: spr’※ */().equals(sprtpl.spr_u2022_/* $VF was: spr• */())) {
         if (this.spr_u201D_ < 0) {
            throw new spreyl(sprwsia.spr_u2156__u201C_/* $VF was: spr⅖“ */("P'a/qfq)|5f4s/|2afd/}*s2w\"(fb'f.2*w(u2zfw>q#w\"w\""));
         }

         this.spr_u201D_ = spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(this.spr_u201D_ - 1);
      }

      sprktm sprktm;
      if (sprbcm != null && sprbcm.spr_u2578__u21C7_/* $VF was: spr╸⇇ */() && (sprktm = sprbcm.spr_u252B__u2500_/* $VF was: spr┫─ */()) != null) {
         int i = sprktm.spr_u253B__u2500_/* $VF was: spr┻─ */();
         if (this.spr_u201D_ == null || i < this.spr_u201D_) {
            this.spr_u201D_ = spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(i);
         }
      }
   }

   public sprosl() {
      this(true);
   }

   @Override
   public sprhx spr_u2030__uFEFF__u2014_/* $VF was: spr‰﻿— */() {
      sprosl sprosl = new sprosl();
      sprosl.spr_u203C_ = this.spr_u203C_;
      sprosl.spr_u2031_ = this.spr_u2031_;
      sprosl.spr_u201D_ = this.spr_u201D_;
      return sprosl;
   }

   @Override
   public void spr_u224C__u00AC_/* $VF was: spr≌¬ */(sprhx sprhx) {
      sprosl sproslx;
      sprosl sproslx__local56_14 = sproslx = (sprosl)sprhx;
      this.spr_u203C_ = sproslx__local56_14.spr_u203C_;
      this.spr_u2031_ = sproslx__local56_14.spr_u2031_;
      this.spr_u201D_ = sproslx__local56_14.spr_u201D_;
   }
}
