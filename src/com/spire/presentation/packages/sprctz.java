package com.spire.presentation.packages;

@sprtea
public class sprctz extends sprnvz {
   private int spr_u2020_;
   private int spr_u2026_ = 0;
   private float spr_u203C_;
   private sprswz spr_u201D_;
   private boolean spr_u2031_;

   @sprtea
   public boolean spr_u2157__u25D1_/* $VF was: spr⅗◑ */() {
      return this.spr_u2031_;
   }

   @sprtea
   public sprctz(sprswz sprswz, spridaa spridaa) {
      super(spridaa);
      this.spr_u201D_ = sprswz;
      if (spridaa.spr_u21AE__u25A9_/* $VF was: spr↮▩ */().spr_u3181__u25D0_/* $VF was: sprㆁ◐ */() == 20) {
         this.spr_u2031_ = ((sprdsz)spridaa.spr_u21AE__u25A9_/* $VF was: spr↮▩ */()).spr_u2157__u25D1_/* $VF was: spr⅗◑ */();
      }
   }

   @sprtea
   public sprswz spr_u250D__u25D1_/* $VF was: spr┍◑ */() {
      return this.spr_u201D_;
   }

   @Override
   public void spr_u257E__u25D1_/* $VF was: spr╾◑ */() {
      float f = 0.0F;
      int a;
      if (this.spr_u2157__u25D1_/* $VF was: spr⅗◑ */()) {
         for (int k = a = 0; k < this.spr_u21C7__u2018_/* $VF was: spr⇇‘ */().size(); k = a) {
            f = Math.max(f, this.spr_u201D_.spr_u251D__u25D1_/* $VF was: spr┝◑ */(a++));
         }
      }

      for (int j = a = 0; j < this.spr_u21C7__u2018_/* $VF was: spr⇇‘ */().size(); j = ++a) {
         sprnvz ax = (sprnvz)this.spr_u21C7__u2018_/* $VF was: spr⇇‘ */().get(a);
         this.spr_u322D__u20DF__u25D1_/* $VF was: spr㈭⃟◑ */().spr_u3181__u2509_/* $VF was: sprㆁ┉ */(ax.spr_u322D__u20DF__u25D1_/* $VF was: spr㈭⃟◑ */());
         float axx = this.spr_u201D_.spr_u251D__u25D1_/* $VF was: spr┝◑ */(a);
         float f2 = this.spr_u2157__u25D1_/* $VF was: spr⅗◑ */() ? (f - axx) / 2.0F : this.spr_u2512__u25D1_/* $VF was: spr┒◑ */(a, ax);
         float axxx = this.spr_u25A7__u25D1_/* $VF was: spr▧◑ */() - ax.spr_u25A7__u25D1_/* $VF was: spr▧◑ */();
         if (ax.spr_u322D__u20DF__u25D1_/* $VF was: spr㈭⃟◑ */().spr_u322B__u20E1__u00AC_/* $VF was: spr㈫⃡¬ */() == null) {
            ax.spr_u322D__u20DF__u25D1_/* $VF was: spr㈭⃟◑ */().spr_u2595__u2508_/* $VF was: spr▕┈ */(new sprqgp());
         }

         ax.spr_u322D__u20DF__u25D1_/* $VF was: spr㈭⃟◑ */().spr_u322B__u20E1__u00AC_/* $VF was: spr㈫⃡¬ */().spr_u2444__u2520_/* $VF was: spr⑄┠ */(f2, axxx, 1);
         this.spr_u203C_ += axx;
         if (a < this.spr_u21C7__u2018_/* $VF was: spr⇇‘ */().size() - 1) {
            this.spr_u203C_ = this.spr_u203C_ + this.spr_u201D_.spr_u258B__u25D1_/* $VF was: spr▋◑ */();
         }
      }

      sprgeja sprgeja = new sprgeja();
      float f4 = this.spr_u2122__u2013_/* $VF was: spr™– */().spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
      float f5 = this.spr_u2122__u2013_/* $VF was: spr™– */().spr_u3181_();
      float f6;
      sprctz sprctz;
      if (this.spr_u2157__u25D1_/* $VF was: spr⅗◑ */()) {
         f6 = f;
         sprctz = this;
      } else {
         f6 = this.spr_u203C_;
         sprctz = this;
      }

      sprgeja = new sprgeja(f4, f5, f6, sprctz.spr_u2122__u2013_/* $VF was: spr™– */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());
      this.spr_u322F__u20E0__u2513_/* $VF was: spr㈯⃠┓ */(sprgeja);
      this.spr_uFE34__u25D0_/* $VF was: spr︴◐ */();
   }

   @sprtea
   public void spr_u250F__u25D1_/* $VF was: spr┏◑ */(int i) {
      this.spr_u2026_ = i;
   }

   @sprtea
   public int spr_u224B__u25D1_/* $VF was: spr≋◑ */() {
      return this.spr_u2026_;
   }

   @sprtea
   @Override
   public void spr_u233E__u25D1_/* $VF was: spr⌾◑ */(sprnvz sprnvz) {
      if (this.spr_u2020_ >= this.spr_u201D_.spr_u246B__u25D1_/* $VF was: spr⑫◑ */()) {
         throw new IndexOutOfBoundsException(sprvao.spr_u2156__u201C_/* $VF was: spr⅖“ */("a1L:P\u007fG*\\\u007fG9\b=G*F;\u0006"));
      }

      super.spr_u233E__u25D1_/* $VF was: spr⌾◑ */(sprnvz);
      this.spr_u2020_++;
   }

   @sprtea
   @Override
   public void spr_uFE3C__u25D0_/* $VF was: spr︼◐ */() {
      int a;
      for (int j = a = 0; j < this.spr_u21C7__u2018_/* $VF was: spr⇇‘ */().size(); j = a) {
         sprnvz ax;
         sprnvz sprnvzx = ax = (sprnvz)this.spr_u21C7__u2018_/* $VF was: spr⇇‘ */().get(a);
         sprnvzx.spr_u2157__u25A1_/* $VF was: spr⅗□ */();
         this.spr_u201D_.spr_u3181__u25A1_/* $VF was: sprㆁ□ */(ax, a++);
         this.spr_u258C__u25D1_/* $VF was: spr▌◑ */(sprnvzx);
      }
   }

   private float spr_u2512__u25D1_(int arg0, com.spire.presentation.packages.sprnvz arg1) {
      com.spire.presentation.packages.sprswz recoveredValue0 = ((com.spire.presentation.packages.sprctz)(this)).spr_u201D_;
      float recoveredValue1 = ((com.spire.presentation.packages.sprswz)(recoveredValue0)).spr_u251D__u25D1_((int)(arg0));
      float recoveredValue2 = recoveredValue1;
      int recoveredValue3 = ((com.spire.presentation.packages.sprctz)(this)).spr_u2026_;
      switch (recoveredValue3) {
         case 0: default: {
         com.spire.presentation.packages.sprswz recoveredValue4 = ((com.spire.presentation.packages.sprctz)(this)).spr_u201D_;
         float recoveredValue5 = ((com.spire.presentation.packages.sprswz)(recoveredValue4)).spr_u258C__u25A1_((int)(arg0));
         float recoveredValue6 = recoveredValue5;
         float recoveredValue7 = ((com.spire.presentation.packages.sprnvz)(arg1)).spr_u2581__u25D1_();
         boolean recoveredValue8 = java.lang.Float.isNaN((float)(recoveredValue7));
         if ((recoveredValue8 ? 1 : 0) == 0) {
            float recoveredValue9 = ((com.spire.presentation.packages.sprnvz)(arg1)).spr_u2581__u25D1_();
            float recoveredValue10 = recoveredValue9;
            float recoveredValue11 = ((com.spire.presentation.packages.sprctz)(this)).spr_u203C_;
            float recoveredValue12 = (recoveredValue11 + recoveredValue6);
            float recoveredValue13 = (recoveredValue12 - recoveredValue10);
            return (float)(recoveredValue13);
         } else {
            com.spire.presentation.packages.sprgeja recoveredValue14 = ((com.spire.presentation.packages.sprnvz)(arg1)).spr_u2122__u2013_();
            float recoveredValue15 = ((com.spire.presentation.packages.sprgeja)(recoveredValue14)).spr_u222B__u00AC_();
            float recoveredValue16 = (recoveredValue15 / 2.0F);
            float recoveredValue17 = recoveredValue16;
            float recoveredValue18 = ((com.spire.presentation.packages.sprctz)(this)).spr_u203C_;
            float recoveredValue19 = (recoveredValue18 + recoveredValue6);
            float recoveredValue20 = (recoveredValue19 - recoveredValue17);
            return (float)(recoveredValue20);
         }
         }
         case 1: {
         com.spire.presentation.packages.sprctz recoveredValue21 = (com.spire.presentation.packages.sprctz)(this);
         looprecoveredValue22: while (true) {
            if (0 != 0) {
               com.spire.presentation.packages.sprctz recoveredValue23 = (com.spire.presentation.packages.sprctz)(recoveredValue21);
               recoveredValue21 = recoveredValue23;
               continue looprecoveredValue22;
            } else {
               float recoveredValue24 = ((com.spire.presentation.packages.sprctz)(recoveredValue21)).spr_u203C_;
               float recoveredValue25 = (recoveredValue2 / 2.0F);
               float recoveredValue26 = (recoveredValue24 + recoveredValue25);
               com.spire.presentation.packages.sprgeja recoveredValue27 = ((com.spire.presentation.packages.sprnvz)(arg1)).spr_u2122__u2013_();
               float recoveredValue28 = ((com.spire.presentation.packages.sprgeja)(recoveredValue27)).spr_u222B__u00AC_();
               float recoveredValue29 = (recoveredValue28 / 2.0F);
               float recoveredValue30 = (recoveredValue26 - recoveredValue29);
               return (float)(recoveredValue30);
            }
         }
         }
         case 2: {
         float recoveredValue31 = ((com.spire.presentation.packages.sprctz)(this)).spr_u203C_;
         return (float)(recoveredValue31);
         }
         case 3: {
         float recoveredValue32 = ((com.spire.presentation.packages.sprctz)(this)).spr_u203C_;
         float recoveredValue33 = (recoveredValue32 + recoveredValue2);
         com.spire.presentation.packages.sprgeja recoveredValue34 = ((com.spire.presentation.packages.sprnvz)(arg1)).spr_u2122__u2013_();
         float recoveredValue35 = ((com.spire.presentation.packages.sprgeja)(recoveredValue34)).spr_u222B__u00AC_();
         float recoveredValue36 = (recoveredValue33 - recoveredValue35);
         return (float)(recoveredValue36);
         }
      }
   }
}
