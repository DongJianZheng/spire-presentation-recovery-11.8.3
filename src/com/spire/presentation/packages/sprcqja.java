package com.spire.presentation.packages;

public class sprcqja implements sprtca<sprdoa> {
   private int spr_u2020_ = 0;
   private int spr_u2026_;
   private sprgsfa spr_u203C_;
   private int spr_u201D_;
   private boolean spr_u2031_;

   public sprdoa spr_u253A__u2536_/* $VF was: spr┺┶ */() {
      this.spr_u2557__uFE3C__uFEFF__u2014_/* $VF was: spr╗︼﻿— */();
      return this.spr_u203C_.spr_u2042__u2020__uFEFF__u2014_/* $VF was: spr⁂†﻿— */(this.spr_u2026_);
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u2026_ = this.spr_u2020_ - 1;
      this.spr_u2031_ = this.spr_u2020_ > this.spr_u201D_;
   }

   @Override
   public void remove() {
      throw new sprmmia("");
   }

   @Override
   public boolean hasNext() {
      if (this.spr_u2031_) {
         return false;
      }

      this.spr_u201C__u233A__uFEFF__u2014_/* $VF was: spr“⌺﻿— */();
      return !this.spr_u2031_;
   }

   public sprcqja(sprgsfa sprgsfa) {
      this.spr_u203C_ = sprgsfa;
      this.spr_u201D_ = this.spr_u2020_ + sprgsfa.spr_u258C__u2021__uFEFF__u2014_/* $VF was: spr▌‡﻿— */() - 1;
      this.spr_u2504_/* $VF was: spr┄ */();
   }


   private void spr_u2557__uFE3C__uFEFF__u2014_() {
      if (this.spr_u2026_ < this.spr_u2020_) {
         throw new spreica(sprver.spr_u2156__u201C_("a>Q=A\"E$M?JpL1WpJ?PpW$E\"P5@~"));
      } else if (this.spr_u2031_) {
         throw new spreica(sprbye.spr_u2156__u201C_("Jfzejzn|fga(gi|(nd}mnlv(jfkmk"));
      }
   }
   @Override
   public sprdoa next() {
      return this.spr_u253A__u2536_();
   }

   private void spr_u201C__u233A__uFEFF__u2014_() {
      int recoveredValue0 = this.spr_u2026_;
      int recoveredValue1 = (recoveredValue0 + 1);
      this.spr_u2026_ = recoveredValue1;
      int recoveredValue2 = this.spr_u2026_;
      int recoveredValue3 = this.spr_u201D_;
      if (recoveredValue2 <= recoveredValue3) {
         this.spr_u2031_ = ((0 & 1) != 0);
         return;
      } else {
         this.spr_u2031_ = ((1 & 1) != 0);
         return;
      }
   }
}
