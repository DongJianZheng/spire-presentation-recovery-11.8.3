package com.spire.presentation.packages;

public final class sprnaia extends sprboha {
   public int spr_u201C_;
   public boolean spr_u2018_;
   public int spr_u2020_;
   public sprboha spr_u2026_;
   public int spr_u203C_;
   public int spr_u201D_;
   public int spr_u2031_;

   public boolean spr_u2553__u21C7__uFEFF__u2014_/* $VF was: spr╓⇇﻿— */(sprmuha sprmuha, int i, int j, CharSequence charsequence) {
      int j1;
      int[] aint = sprmuha.spr_u00AE_;
      int k = 0;
      int l = 0;
      if (this.spr_u2018_) {
         k = aint[this.spr_u203C_];
         l = aint[this.spr_u203C_ + 1];
      }

      sprnaia sprnaia;
      if (j >= this.spr_u201C_) {
         sprnaia = this;
      } else if (!this.spr_u2026_.spr_u201D__u21C6__uFEFF__u2014_/* $VF was: spr”⇆﻿— */(sprmuha, i, charsequence)) {
         sprnaia = this;
      } else {
         int i1;
         if ((i1 = sprmuha.spr_u2122_ - i) <= 0) {
            if (this.spr_u2018_) {
               aint[this.spr_u203C_] = i;
               aint[this.spr_u203C_ + 1] = i + i1;
            }

            i += i1;
            sprnaia = this;
         } else {
            while (true) {
               if (this.spr_u2018_) {
                  aint[this.spr_u203C_] = i;
                  aint[this.spr_u203C_ + 1] = i + i1;
               }

               j++;
               i += i1;
               if (j >= this.spr_u201C_) {
                  j1 = j;
                  break;
               }

               if (!this.spr_u2026_.spr_u201D__u21C6__uFEFF__u2014_/* $VF was: spr”⇆﻿— */(sprmuha, i, charsequence)) {
                  j1 = j;
                  break;
               }

               if (i + i1 != sprmuha.spr_u2122_) {
                  if (this.spr_u2553__u21C7__uFEFF__u2014_/* $VF was: spr╓⇇﻿— */(sprmuha, i, j, charsequence)) {
                     return true;
                  }

                  j1 = j;
                  break;
               }
            }

            while (j1 > this.spr_u2020_) {
               if (super.spr_u2031_.spr_u201D__u21C6__uFEFF__u2014_/* $VF was: spr”⇆﻿— */(sprmuha, i, charsequence)) {
                  if (this.spr_u2018_) {
                     aint[this.spr_u203C_ + 1] = i;
                     aint[this.spr_u203C_] = i - i1;
                  }

                  i -= i1;
                  return true;
               }

               if (this.spr_u2018_) {
                  aint[this.spr_u203C_ + 1] = i;
                  aint[this.spr_u203C_] = i - i1;
               }

               j--;
               i -= i1;
               j1 = j;
            }

            sprnaia = this;
         }
      }

      if (sprnaia.spr_u2018_) {
         aint[this.spr_u203C_] = k;
         aint[this.spr_u203C_ + 1] = l;
      }

      return super.spr_u2031_.spr_u201D__u21C6__uFEFF__u2014_/* $VF was: spr”⇆﻿— */(sprmuha, i, charsequence);
   }

   public sprnaia(sprboha sprboha, int i, int j, int k, int l, int i1, boolean j1) {
      this.spr_u2026_ = sprboha;
      this.spr_u201D_ = k;
      this.spr_u2020_ = i;
      this.spr_u201C_ = j;
      this.spr_u2031_ = l;
      this.spr_u203C_ = i1;
      this.spr_u2018_ = (boolean)j1;
   }

   @Override
   public boolean spr_u201D__u21C6__uFEFF__u2014_/* $VF was: spr”⇆﻿— */(sprmuha sprmuha, int i, CharSequence charsequence) {
      int[] aint = sprmuha.spr_u00AE_;
      int[] aint1 = sprmuha.spr_u00B6_;
      int j = sprmuha.spr_u00B6_[this.spr_u2031_];
      int k = 0;
      int l = 0;
      if (this.spr_u2018_) {
         k = aint[this.spr_u203C_];
         l = aint[this.spr_u203C_ + 1];
      }

      aint1[this.spr_u2031_] = -1;
      boolean flag = true;
      int i1;
      int j1 = i1 = 0;

      while (true) {
         if (j1 < this.spr_u2020_) {
            if (this.spr_u2026_.spr_u201D__u21C6__uFEFF__u2014_/* $VF was: spr”⇆﻿— */(sprmuha, i, charsequence)) {
               if (this.spr_u2018_) {
                  aint[this.spr_u203C_] = i;
                  aint[this.spr_u203C_ + 1] = sprmuha.spr_u2122_;
               }

               i = sprmuha.spr_u2122_;
               j1 = ++i1;
               continue;
            }

            flag = false;
            break;
         }

         
         break;
      }

      label41: {
         if (flag) {
            if (this.spr_u201D_ == 0) {
               flag = this.spr_u2553__u21C7__uFEFF__u2014_/* $VF was: spr╓⇇﻿— */(sprmuha, i, this.spr_u2020_, charsequence);
               break label41;
            }

            if (this.spr_u201D_ == 1) {
               flag = this.spr_u2121__u21C7__uFEFF__u2014_/* $VF was: spr℡⇇﻿— */(sprmuha, i, this.spr_u2020_, charsequence);
               break label41;
            }

            flag = this.spr_u252D__u21C7__uFEFF__u2014_/* $VF was: spr┭⇇﻿— */(sprmuha, i, this.spr_u2020_, charsequence);
         }

         
      }

      if (!flag) {
         aint1[this.spr_u2031_] = j;
         if (this.spr_u2018_) {
            aint[this.spr_u203C_] = k;
            aint[this.spr_u203C_ + 1] = l;
         }
      }

      return flag;
   }

   public boolean spr_u252D__u21C7__uFEFF__u2014_/* $VF was: spr┭⇇﻿— */(sprmuha sprmuha, int i, int j, CharSequence charsequence) {
      sprnaia sprnaia;
      int k = j;

      while (true) {
         if (k >= this.spr_u201C_) {
            sprnaia = this;
            break;
         }

         if (!this.spr_u2026_.spr_u201D__u21C6__uFEFF__u2014_/* $VF was: spr”⇆﻿— */(sprmuha, i, charsequence)) {
            sprnaia = this;
            break;
         }

         if (this.spr_u2018_) {
            sprmuha.spr_u00AE_[this.spr_u203C_] = i;
            sprmuha.spr_u00AE_[this.spr_u203C_ + 1] = sprmuha.spr_u2122_;
         }

         if (i == sprmuha.spr_u2122_) {
            sprnaia = this;
            break;
         }

         j++;
         i = sprmuha.spr_u2122_;
         k = j;
      }

      return ((sprboha)sprnaia).spr_u2031_.spr_u201D__u21C6__uFEFF__u2014_/* $VF was: spr”⇆﻿— */(sprmuha, i, charsequence);
   }

   @Override
   public boolean spr_uFE3B__u21C7__uFEFF__u2014_/* $VF was: spr︻⇇﻿— */(sprtlha sprtlha) {
      int i = sprtlha.spr_u2031_;
      int j = sprtlha.spr_u2026_;
      boolean flag = sprtlha.spr_u203C_;
      boolean flag1 = sprtlha.spr_u201D_;
      sprtlha.spr_u2504_/* $VF was: spr┄ */();
      this.spr_u2026_.spr_uFE3B__u21C7__uFEFF__u2014_/* $VF was: spr︻⇇﻿— */(sprtlha);
      int k = sprtlha.spr_u2031_ * this.spr_u2020_ + i;
      if (k < i) {
         k = 268435455;
      }

      sprtlha sprtlhax;
      label29: {
         sprtlha.spr_u2031_ = k;
         if (flag & sprtlha.spr_u203C_) {
            sprtlha.spr_u2026_ = k = sprtlha.spr_u2026_ * this.spr_u201C_ + j;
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

      sprtlhax.spr_u201D_ = sprtlha.spr_u201D_ && this.spr_u2020_ == this.spr_u201C_ && flag1;
      return super.spr_u2031_.spr_uFE3B__u21C7__uFEFF__u2014_/* $VF was: spr︻⇇﻿— */(sprtlha);
   }

   public boolean spr_u2121__u21C7__uFEFF__u2014_/* $VF was: spr℡⇇﻿— */(sprmuha sprmuha, int i, int j, CharSequence charsequence) {
      for (sprnaia sprnaia = this; !((sprboha)sprnaia).spr_u2031_.spr_u201D__u21C6__uFEFF__u2014_/* $VF was: spr”⇆﻿— */(sprmuha, i, charsequence); sprnaia = this) {
         if (j >= this.spr_u201C_) {
            return false;
         }

         if (!this.spr_u2026_.spr_u201D__u21C6__uFEFF__u2014_/* $VF was: spr”⇆﻿— */(sprmuha, i, charsequence)) {
            return false;
         }

         if (i == sprmuha.spr_u2122_) {
            return false;
         }

         if (this.spr_u2018_) {
            sprmuha.spr_u00AE_[this.spr_u203C_] = i;
            sprmuha.spr_u00AE_[this.spr_u203C_ + 1] = sprmuha.spr_u2122_;
         }

         j++;
         i = sprmuha.spr_u2122_;
      }

      return true;
   }
}
