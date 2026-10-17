package com.spire.presentation.packages;

@sprrsa
public class sprrzja implements sprtca, sprkq {
   private sprteka spr_u203C_;
   private int spr_u201D_;
   private int spr_u2031_;

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      if (this.spr_u2031_ != sprteka.spr_u2579__u2446__uFEFF__u2014_/* $VF was: spr╹⑆﻿— */(this.spr_u203C_)) {
         throw new spreica();
      }

      this.spr_u201D_ = -1;
   }

   @Override
   public boolean hasNext() {
      if (this.spr_u2031_ != sprteka.spr_u2579__u2446__uFEFF__u2014_/* $VF was: spr╹⑆﻿— */(this.spr_u203C_)) {
         throw new spreica();
      } else if (this.spr_u201D_ >= sprteka.spr_u3028__u2447__uFEFF__u2014_/* $VF was: spr〨⑇﻿— */(this.spr_u203C_) - 1) {
         this.spr_u201D_ = Integer.MAX_VALUE;
         return false;
      } else {
         this.spr_u201D_++;
         return true;
      }
   }

   @Override
   public Object spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      sprrzja sprrzja = new sprrzja(this.spr_u203C_);
      sprrzja.spr_u2031_ = this.spr_u2031_;
      sprrzja.spr_u201D_ = this.spr_u201D_;
      return sprrzja;
   }

   @Override
   public Object next() {
      if (this.spr_u2031_ == sprteka.spr_u2579__u2446__uFEFF__u2014_/* $VF was: spr╹⑆﻿— */(this.spr_u203C_) && this.spr_u201D_ >= 0 && this.spr_u201D_ < sprteka.spr_u3028__u2447__uFEFF__u2014_/* $VF was: spr〨⑇﻿— */(this.spr_u203C_)) {
         return sprteka.spr_u2555__u2446__uFEFF__u2014_/* $VF was: spr╕⑆﻿— */(this.spr_u203C_)[(sprteka.spr_u233E__u2447__uFEFF__u2014_/* $VF was: spr⌾⑇﻿— */(this.spr_u203C_) + this.spr_u201D_)
            % sprteka.spr_u2555__u2446__uFEFF__u2014_/* $VF was: spr╕⑆﻿— */(this.spr_u203C_).length];
      } else {
         throw new spreica();
      }
   }

   public sprrzja(sprteka sprteka) {
      this.spr_u203C_ = sprteka;
      this.spr_u2031_ = sprteka.spr_u2579__u2446__uFEFF__u2014_/* $VF was: spr╹⑆﻿— */(sprteka);
      this.spr_u201D_ = -1;
   }

   @Override
   public void remove() {
      throw new sprrdia();
   }
}
