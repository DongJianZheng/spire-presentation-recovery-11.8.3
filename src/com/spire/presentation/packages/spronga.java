package com.spire.presentation.packages;

public class spronga {
   public spronga spr_u2019_;
   private sprarga spr_u00B6_;
   public sprviga spr_u201C_;
   public int spr_u2018_;
   private sprdtga spr_u2020_;
   public sprviga spr_u2026_;
   private sprdtga spr_u203C_;
   public boolean spr_u201D_ = true;
   private sprzoga spr_u2031_;

   public sprnlga spr_u251F__u2030__uFEFF__u2014_/* $VF was: spr┟‰﻿— */(sprwvn sprwvn, int i) {
      int j;
      for (int i1 = j = 0; i1 < this.spr_u215A__u203C__uFEFF__u2014_/* $VF was: spr⅚‼﻿— */().spr_u2555__u253E_/* $VF was: spr╕┾ */().length; i1 = ++j) {
         sprnlga sprnlga = this.spr_u215A__u203C__uFEFF__u2014_/* $VF was: spr⅚‼﻿— */().spr_u2555__u253E_/* $VF was: spr╕┾ */()[j];
         if (i == this.spr_u2018_) {
            if (sprnlga.spr_u201D_.length == 0) {
               return sprnlga;
            }
         } else if (i - this.spr_u2018_ >= sprnlga.spr_u201D_.length - 1) {
            int k = sprnlga.spr_u201D_.length;
            if (sprnlga.spr_u201D_[k - 1].spr_u203C_) {
               k--;
            }

            if ((!sprnlga.spr_u2031_ || i >= this.spr_u2018_ + k) && (sprnlga.spr_u2031_ || i == this.spr_u2018_ + k)) {
               k--;
               int l = 0;

               while (true) {
                  if (0 > k) {
                     i1 = k;
                     break;
                  }

                  sprtrga sprtrga;
                  if (!(sprtrga = sprnlga.spr_u201D_[k]).spr_u2031_) {
                     sprdtga sprdtga = (sprdtga)sprwvn.spr_u232C__u00A9_/* $VF was: spr⌬© */(sprwvn.size() - l - 1);
                     if ((sprtrga.spr_u201D_ == null || !sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprdtga.spr_u257B__u2513_/* $VF was: spr╻┓ */(), sprtrga.spr_u201D_))
                        && (
                           !sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprtrga.spr_u2020_, sprdtga.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */())
                              || !sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprtrga.spr_u2026_, sprdtga.spr_u257B__u2513_/* $VF was: spr╻┓ */())
                        )
                        && this.spr_u201D_) {
                        i1 = k;
                        break;
                     }
                  }

                  l++;
                  k--;
               }

               if (i1 < 0) {
                  return sprnlga;
               }
            }
         }
      }

      return null;
   }

   public sprdtga spr_u2584__u2030__uFEFF__u2014_/* $VF was: spr▄‰﻿— */() {
      return this.spr_u2020_;
   }

   public sprdtga spr_u2476__u250E_/* $VF was: spr⑶┎ */() {
      return this.spr_u203C_;
   }

   public sprzoga spr_u06E9__u2030__uFEFF__u2014_/* $VF was: spr۩‰﻿— */() {
      return this.spr_u2031_;
   }

   public void spr_u215C__u2030__uFEFF__u2014_/* $VF was: spr⅜‰﻿— */(sprzoga sprzoga) {
      this.spr_u2031_ = sprzoga;
      this.spr_u00B6_ = sprzoga.spr_u253F__uFE34__uFEFF__u2014_/* $VF was: spr┿︴﻿— */();
      this.spr_u203C_ = sprzoga.spr_u2476__u250E_/* $VF was: spr⑶┎ */();
      sprltga sprltga = sprzoga instanceof sprltga ? (sprltga)sprzoga : null;
      if (sprltga != null) {
         this.spr_u2020_ = sprltga.spr_u2517__uFE34__uFEFF__u2014_/* $VF was: spr┗︴﻿— */();
      }

      this.spr_u2018_ = 0;
   }

   public spronga(sprzoga sprzoga) {
      this.spr_u2026_ = new sprviga();
      this.spr_u201C_ = new sprviga();
      this.spr_u215C__u2030__uFEFF__u2014_/* $VF was: spr⅜‰﻿— */(sprzoga);
   }

   public sprarga spr_u215A__u203C__uFEFF__u2014_/* $VF was: spr⅚‼﻿— */() {
      return this.spr_u00B6_;
   }
}
