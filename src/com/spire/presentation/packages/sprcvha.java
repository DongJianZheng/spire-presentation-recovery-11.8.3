package com.spire.presentation.packages;

public final class sprcvha extends sprboha {
   public int spr_u2020_;
   public int spr_u2026_;
   public int spr_u203C_;
   public sprboha spr_u201D_;

   @Override
   public boolean spr_u201D__u21C6__uFEFF__u2014_/* $VF was: spr”⇆﻿— */(sprmuha sprmuha, int i, CharSequence charsequence) {
      int j;
      for (int k = j = 0; k < this.spr_u2026_; k = ++j) {
         if (!this.spr_u201D_.spr_u201D__u21C6__uFEFF__u2014_/* $VF was: spr”⇆﻿— */(sprmuha, i, charsequence)) {
            return false;
         }

         i = sprmuha.spr_u2122_;
      }

      if (this.spr_u203C_ == 0) {
         return this.spr_u2553__u21C7__uFEFF__u2014_/* $VF was: spr╓⇇﻿— */(sprmuha, i, j, charsequence);
      } else {
         return this.spr_u203C_ == 1
            ? this.spr_u2121__u21C7__uFEFF__u2014_/* $VF was: spr℡⇇﻿— */(sprmuha, i, j, charsequence)
            : this.spr_u252D__u21C7__uFEFF__u2014_/* $VF was: spr┭⇇﻿— */(sprmuha, i, j, charsequence);
      }
   }

   @Override
   public boolean spr_uFE3B__u21C7__uFEFF__u2014_/* $VF was: spr︻⇇﻿— */(sprtlha sprtlha) {
      int i = sprtlha.spr_u2031_;
      int j = sprtlha.spr_u2026_;
      boolean flag = sprtlha.spr_u203C_;
      boolean flag1 = sprtlha.spr_u201D_;
      sprtlha.spr_u2504_/* $VF was: spr┄ */();
      this.spr_u201D_.spr_uFE3B__u21C7__uFEFF__u2014_/* $VF was: spr︻⇇﻿— */(sprtlha);
      int k = sprtlha.spr_u2031_ * this.spr_u2026_ + i;
      if (k < i) {
         k = 268435455;
      }

      sprtlha sprtlhax;
      label29: {
         sprtlha.spr_u2031_ = k;
         if (flag & sprtlha.spr_u203C_) {
            sprtlha.spr_u2026_ = k = sprtlha.spr_u2026_ * this.spr_u2020_ + j;
            if (k < j) {
               sprtlhax = sprtlha;
               sprtlha.spr_u203C_ = false;
               break label29;
            }
         } else {
            sprtlha.spr_u203C_ = false;
         }

         sprtlhax = sprtlha;
      }

      sprtlhax.spr_u201D_ = sprtlha.spr_u201D_ && this.spr_u2026_ == this.spr_u2020_ && flag1;
      return this.spr_u2031_.spr_uFE3B__u21C7__uFEFF__u2014_/* $VF was: spr︻⇇﻿— */(sprtlha);
   }

   public boolean spr_u2553__u21C7__uFEFF__u2014_/* $VF was: spr╓⇇﻿— */(sprmuha sprmuha, int i, int j, CharSequence charsequence) {
      int j1;
      if (j >= this.spr_u2020_) {
         return this.spr_u2031_.spr_u201D__u21C6__uFEFF__u2014_/* $VF was: spr”⇆﻿— */(sprmuha, i, charsequence);
      }

      int k = j;
      sprcvha sprcvha;
      if (this.spr_u201D_.spr_u201D__u21C6__uFEFF__u2014_/* $VF was: spr”⇆﻿— */(sprmuha, i, charsequence)) {
         int l;
         if ((l = sprmuha.spr_u2122_ - i) != 0) {
            j++;
            i = sprmuha.spr_u2122_;
            int i1 = j;

            while (true) {
               if (i1 < this.spr_u2020_) {
                  if (!this.spr_u201D_.spr_u201D__u21C6__uFEFF__u2014_/* $VF was: spr”⇆﻿— */(sprmuha, i, charsequence)) {
                     j1 = j;
                     break;
                  }

                  if (i + l == sprmuha.spr_u2122_) {
                     j++;
                     i += l;
                     i1 = j;
                     continue;
                  }

                  if (this.spr_u2553__u21C7__uFEFF__u2014_/* $VF was: spr╓⇇﻿— */(sprmuha, sprmuha.spr_u2122_, j + 1, charsequence)) {
                     return true;
                  }
               }

               j1 = j;
               break;
            }

            while (j1 >= k) {
               if (this.spr_u2031_.spr_u201D__u21C6__uFEFF__u2014_/* $VF was: spr”⇆﻿— */(sprmuha, i, charsequence)) {
                  return true;
               }

               j--;
               i -= l;
               j1 = j;
            }

            return false;
         }

         sprcvha = this;
      } else {
         sprcvha = this;
      }

      return sprcvha.spr_u2031_.spr_u201D__u21C6__uFEFF__u2014_/* $VF was: spr”⇆﻿— */(sprmuha, i, charsequence);
   }

   public boolean spr_u2121__u21C7__uFEFF__u2014_/* $VF was: spr℡⇇﻿— */(sprmuha sprmuha, int i, int j, CharSequence charsequence) {
      for (sprcvha sprcvha = this; !sprcvha.spr_u2031_.spr_u201D__u21C6__uFEFF__u2014_/* $VF was: spr”⇆﻿— */(sprmuha, i, charsequence); sprcvha = this) {
         if (j >= this.spr_u2020_) {
            return false;
         }

         if (!this.spr_u201D_.spr_u201D__u21C6__uFEFF__u2014_/* $VF was: spr”⇆﻿— */(sprmuha, i, charsequence)) {
            return false;
         }

         if (i == sprmuha.spr_u2122_) {
            return false;
         }

         j++;
         i = sprmuha.spr_u2122_;
      }

      return true;
   }

   public sprcvha(sprboha sprboha, int i, int j, int k) {
      this.spr_u201D_ = sprboha;
      this.spr_u203C_ = k;
      this.spr_u2026_ = i;
      this.spr_u2020_ = j;
   }

   public boolean spr_u252D__u21C7__uFEFF__u2014_/* $VF was: spr┭⇇﻿— */(sprmuha sprmuha, int i, int j, CharSequence charsequence) {
      int k = j;

      while (true) {
         if (k >= this.spr_u2020_) {
            break;
         }

         if (!this.spr_u201D_.spr_u201D__u21C6__uFEFF__u2014_/* $VF was: spr”⇆﻿— */(sprmuha, i, charsequence)) {
            break;
         }

         if (i == sprmuha.spr_u2122_) {
            break;
         }

         j++;
         i = sprmuha.spr_u2122_;
         k = j;
      }

      return this.spr_u2031_.spr_u201D__u21C6__uFEFF__u2014_/* $VF was: spr”⇆﻿— */(sprmuha, i, charsequence);
   }
}
