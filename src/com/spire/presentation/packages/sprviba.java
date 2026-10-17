package com.spire.presentation.packages;

import java.util.Iterator;

public final class sprviba {
   private int spr_u203C_;
   private int spr_u201D_;
   private sprwpaa spr_u2031_ = new sprwpaa();

   public sprqvaa spr_u222D__u322D__u20DF_/* $VF was: spr∭㈭⃟ */(int i) {
      return i < this.spr_u00AC__u322D__u20DF_/* $VF was: spr¬㈭⃟ */()
         ? this.spr_u2031_.spr_u2534_/* $VF was: spr┴ */(i)
         : new sprqvaa(this.spr_u203C_ + this.spr_u201D_ * (i - this.spr_u00AC__u322D__u20DF_/* $VF was: spr¬㈭⃟ */()), sprssaa.spr_u2020_);
   }

   public sprviba(sprwpaa sprwpaa, sprjkba sprjkba) throws sprdwaa {
      int a = sprjkba.spr_u322E__u20DE__u258F_/* $VF was: spr㈮⃞▏ */();
      if (!sprjkba.spr_u252F__u2586_/* $VF was: spr┯▆ */() && sprjkba.spr_u2511__u258F_/* $VF was: spr┑▏ */() < sprjkba.spr_u322E__u20DE__u258F_/* $VF was: spr㈮⃞▏ */()) {
         this.spr_u2031_.spr_u232B__u3181_/* $VF was: spr⌫ㆁ */(new sprqvaa(sprjkba.spr_u322E__u20DE__u258F_/* $VF was: spr㈮⃞▏ */(), sprssaa.spr_u2020_));
         a = sprjkba.spr_u2511__u258F_/* $VF was: spr┑▏ */();
      }

      if (sprwpaa != null) {
         Iterator iterator = sprwpaa.iterator();

         while (iterator.hasNext()) {
            sprqvaa ax;
            if ((ax = (sprqvaa)iterator.next()).spr_u25A6_/* $VF was: spr▦ */() > a) {
               sprqvaa sprqvaax = new sprqvaa(ax.spr_u25A6_/* $VF was: spr▦ */(), ax.spr_u2525__u2592_/* $VF was: spr┥▒ */());
               this.spr_u2031_.spr_u232B__u3181_/* $VF was: spr⌫ㆁ */(sprqvaax);
            }
         }
      }

      this.spr_u201D_ = sprjkba.spr_u3180__u25A2_/* $VF was: sprㆀ▢ */();
      this.spr_u203C_ = this.spr_u201D_;
      if (this.spr_u2031_.spr_u2593__u00AC_/* $VF was: spr▓¬ */() > 0) {
         this.spr_u203C_ = (this.spr_u2031_.spr_u2534_/* $VF was: spr┴ */(this.spr_u2031_.spr_u2593__u00AC_/* $VF was: spr▓¬ */() - 1).spr_u25A6_/* $VF was: spr▦ */() / this.spr_u201D_ + 1) * this.spr_u201D_;
      }

      int i;
      int j = i = 1;

      while (j < this.spr_u2031_.spr_u2593__u00AC_/* $VF was: spr▓¬ */()) {
         if (this.spr_u2031_.spr_u2534_/* $VF was: spr┴ */(i - 1).spr_u25A6_/* $VF was: spr▦ */() == this.spr_u2031_.spr_u2534_/* $VF was: spr┴ */(i).spr_u25A6_/* $VF was: spr▦ */()) {
            if (this.spr_u2031_.spr_u2534_/* $VF was: spr┴ */(i).spr_u2525__u2592_/* $VF was: spr┥▒ */() != sprssaa.spr_u2020_) {
               j = i;
               this.spr_u2031_.spr_u233B__u00A9_/* $VF was: spr⌻© */(i - 1);
            } else {
               this.spr_u2031_.spr_u233B__u00A9_/* $VF was: spr⌻© */(i);
               j = i;
            }
         } else {
            j = ++i;
         }
      }
   }

   public sprqvaa spr_u3020__u322E__u20DE_/* $VF was: spr〠㈮⃞ */(int i, int[] aint) {
      int a;
      if (this.spr_u2031_.spr_u2593__u00AC_/* $VF was: spr▓¬ */() > 0
         && this.spr_u2031_.spr_u2534_/* $VF was: spr┴ */(this.spr_u2031_.spr_u2593__u00AC_/* $VF was: spr▓¬ */() - 1).spr_u25A6_/* $VF was: spr▦ */() > i) {
         for (int k = a = 0; k < this.spr_u2031_.spr_u2593__u00AC_/* $VF was: spr▓¬ */(); k = ++a) {
            if (i < this.spr_u2031_.spr_u2534_/* $VF was: spr┴ */(a).spr_u25A6_/* $VF was: spr▦ */()) {
               aint[0] = a;
               return this.spr_u2031_.spr_u2534_/* $VF was: spr┴ */(a);
            }
         }
      }

      aint[0] = (i + this.spr_u201D_ - this.spr_u203C_) / this.spr_u201D_ + this.spr_u2031_.spr_u2593__u00AC_/* $VF was: spr▓¬ */();
      return this.spr_u222D__u322D__u20DF_/* $VF was: spr∭㈭⃟ */(aint[0]);
   }

   public int spr_u3004__u2544_/* $VF was: spr〄╄ */() {
      return this.spr_u201D_;
   }

   public sprqvaa spr_uFEFF__u2014__u322D__u20DF_/* $VF was: spr﻿—㈭⃟ */(int i) {
      int j = 0;
      int[] aint1 = new int[1];
      boolean flag = true;
      aint1[0] = j;
      int[] a = aint1;
      j = a[0];
      return this.spr_u3020__u322E__u20DE_/* $VF was: spr〠㈮⃞ */(i, a);
   }

   public int spr_u00AC__u322D__u20DF_/* $VF was: spr¬㈭⃟ */() {
      return this.spr_u2031_.spr_u2593__u00AC_/* $VF was: spr▓¬ */();
   }
}
