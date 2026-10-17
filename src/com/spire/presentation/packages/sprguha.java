package com.spire.presentation.packages;

public final class sprguha extends sprboha {
   public sprboha spr_u203C_;
   public int spr_u201D_;
   public sprboha[] spr_u2031_;

   public void spr_u2517__u21C7__uFEFF__u2014_/* $VF was: spr┗⇇﻿— */(sprboha sprboha) {
      if (this.spr_u201D_ >= this.spr_u2031_.length) {
         sprboha[] asprboha1 = new sprboha[this.spr_u2031_.length * 2];
         boolean flag = true;
         sprboha[] asprboha = asprboha1;
         System.arraycopy(this.spr_u2031_, 0, asprboha, 0, this.spr_u2031_.length);
         this.spr_u2031_ = asprboha;
      }

      this.spr_u2031_[this.spr_u201D_++] = sprboha;
   }

   @Override
   public boolean spr_u201D__u21C6__uFEFF__u2014_/* $VF was: spr”⇆﻿— */(sprmuha sprmuha, int i, CharSequence charsequence) {
      int j;
      for (int k = j = 0; k < this.spr_u201D_; k = ++j) {
         if (this.spr_u2031_[j] == null) {
            if (this.spr_u203C_.spr_u2031_.spr_u201D__u21C6__uFEFF__u2014_/* $VF was: spr”⇆﻿— */(sprmuha, i, charsequence)) {
               return true;
            }
         } else if (this.spr_u2031_[j].spr_u201D__u21C6__uFEFF__u2014_/* $VF was: spr”⇆﻿— */(sprmuha, i, charsequence)) {
            return true;
         }
      }

      return false;
   }

   @Override
   public boolean spr_uFE3B__u21C7__uFEFF__u2014_/* $VF was: spr︻⇇﻿— */(sprtlha sprtlha) {
      int i = sprtlha.spr_u2031_;
      int j = sprtlha.spr_u2026_;
      boolean flag = sprtlha.spr_u203C_;
      int k = Integer.MAX_VALUE;
      int l = -1;

      int i1;
      for (int j1 = i1 = 0; j1 < this.spr_u201D_; j1 = i1) {
         sprtlha.spr_u2504_/* $VF was: spr┄ */();
         if (this.spr_u2031_[i1] != null) {
            this.spr_u2031_[i1].spr_uFE3B__u21C7__uFEFF__u2014_/* $VF was: spr︻⇇﻿— */(sprtlha);
         }

         k = Math.min(k, sprtlha.spr_u2031_);
         l = Math.max(l, sprtlha.spr_u2026_);
         i1++;
         flag &= sprtlha.spr_u203C_;
      }

      i += k;
      j += l;
      sprtlha.spr_u2504_/* $VF was: spr┄ */();
      this.spr_u203C_.spr_u2031_.spr_uFE3B__u21C7__uFEFF__u2014_/* $VF was: spr︻⇇﻿— */(sprtlha);
      sprtlha.spr_u2031_ += i;
      sprtlha.spr_u2026_ += j;
      sprtlha.spr_u203C_ &= flag;
      sprtlha.spr_u201D_ = false;
      return false;
   }

      public sprguha(com.spire.presentation.packages.sprboha arg0, com.spire.presentation.packages.sprboha arg1, com.spire.presentation.packages.sprboha arg2) {
      super();
      com.spire.presentation.packages.sprboha[] recoveredValue0 = new com.spire.presentation.packages.sprboha[2];
      this.spr_u2031_ = recoveredValue0;
      this.spr_u201D_ = 2;
      this.spr_u203C_ = arg2;
      com.spire.presentation.packages.sprboha[] recoveredValue1 = ((com.spire.presentation.packages.sprguha)(this)).spr_u2031_;
      ((java.lang.Object[])(recoveredValue1))[0] = arg0;
      com.spire.presentation.packages.sprboha[] recoveredValue2 = ((com.spire.presentation.packages.sprguha)(this)).spr_u2031_;
      ((java.lang.Object[])(recoveredValue2))[1] = arg1;
      return;
   }

}
