package com.spire.presentation.packages;

public class sprvuba extends sprisq implements sprrja {
   private sprlmba spr_u201D_;
   private sprqrba spr_u2031_;

   @Override
   public void spr_u00B6__u00B6_/* $VF was: spr¶¶ */(double... adouble) {
      int a;
      for (int j = a = 0; j < adouble.length && this.spr_u232D__u2506_/* $VF was: spr⌭┆ */().size() >= a + 1; j = a) {
         this.spr_u2534_/* $VF was: spr┴ */(a).spr_u2514__u2026_/* $VF was: spr└… */(adouble[a++]);
      }
   }

   @Override
   public void spr_u2122__u2026_/* $VF was: spr™… */(int i) {
      if (i >= 0 && i < this.size()) {
         this.removeAt(i);
      }
   }

   public sprvz spr_u3180__u3004_/* $VF was: sprㆀ〄 */() {
      return this.spr_u232D__u2506_/* $VF was: spr⌭┆ */();
   }

   public sprloba spr_u258A__u2109_/* $VF was: spr▊℉ */(int i) {
      return i >= 0 && i <= this.spr_u2593__u00AC_/* $VF was: spr▓¬ */() - 1 ? (sprloba)this.spr_u232D__u2506_/* $VF was: spr⌭┆ */().spr_u232C__u00A9_/* $VF was: spr⌬© */(i) : null;
   }

   @Override
   public void spr_u250B__u00B6_/* $VF was: spr┋¶ */(double... adouble) {
      int a;
      for (int j = a = 0; j < adouble.length && this.spr_u232D__u2506_/* $VF was: spr⌭┆ */().size() >= a + 1; j = a) {
         this.spr_u2534_/* $VF was: spr┴ */(a).spr_u2507__u2026_/* $VF was: spr┇… */(adouble[a++]);
      }
   }

   public sprlmba spr_u252C__u2103_/* $VF was: spr┬℃ */() {
      return this.spr_u201D_;
   }

   @Override
   public sprwka spr_u2534_/* $VF was: spr┴ */(int i) {
      return i >= 0 && i <= this.spr_u2593__u00AC_/* $VF was: spr▓¬ */() - 1 ? (sprwka)this.spr_u232D__u2506_/* $VF was: spr⌭┆ */().spr_u232C__u00A9_/* $VF was: spr⌬© */(i) : null;
   }

   @Override
   public void spr_u25A4__u2026_/* $VF was: spr▤… */(double... adouble) {
      int a;
      for (int j = a = 0; j < adouble.length; j = a) {
         sprloba ax = new sprloba(this.spr_u201D_, adouble[a]);
         a++;
         this.spr_uFE3C__u3004_/* $VF was: spr︼〄 */(ax);
      }
   }

   public sprwvn spr_u2591__u2109_/* $VF was: spr░℉ */() {
      sprwvn sprwvn = new sprwvn();
      sprloba sprloba = null;

      int a;
      for (int l = a = 0; l < this.spr_u232D__u2506_/* $VF was: spr⌭┆ */().size(); l = ++a) {
         sprloba sprlobax = this.spr_u258A__u2109_/* $VF was: spr▊℉ */(a);
         if (a == 0) {
            sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, sprlobax);
         } else {
            int j = 0;
            int ax;
            l = ax = 0;

            while (true) {
               if (l >= sprwvn.size()) {
                  l = j;
                  break;
               }

               if (((sprloba)sprwvn.get(ax)).spr_u222E__u2018_/* $VF was: spr∮‘ */() > sprlobax.spr_u222E__u2018_/* $VF was: spr∮‘ */()) {
                  l = 1;
                  sprwvn.add(ax, sprlobax);
                  boolean flag = true;
                  break;
               }

               l = ++ax;
            }

            if (l == 0) {
               sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, sprlobax);
            }
         }
      }

      return sprwvn;
   }

   public sprvuba(sprlmba sprlmba, sprqrba sprqrba) {
      this.spr_u201D_ = sprlmba;
      this.spr_u2031_ = sprqrba;
   }

   @Override
   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u2546__u2506_/* $VF was: spr╆┆ */().size();
   }

   @Override
   public int spr_u2030__u2026_/* $VF was: spr‰… */(double d0) {
      sprloba sprloba = new sprloba(this.spr_u201D_, d0);
      return this.spr_uFE3C__u3004_/* $VF was: spr︼〄 */(sprloba);
   }

   public sprqrba spr_u2530__u00A7_/* $VF was: spr┰§ */() {
      return this.spr_u2031_;
   }

   private int spr_uFE3C__u3004_(sprloba point) {
      int a = sprovja.spr_u2122__u2446__uFEFF__u2014_(this.spr_u2546__u2506_(), point);
      point.spr_u2535__u322B__u20E1_(this);
      point.spr_u25A6__u2103_();
      return a;
   }
}
