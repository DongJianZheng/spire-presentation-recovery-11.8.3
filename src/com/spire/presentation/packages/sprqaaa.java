package com.spire.presentation.packages;

@sprtea
public class sprqaaa {
   private static sprlsja spr_u2031_ = null;

   static {
      try {
         spr_u2031_ = new sprklja(sprraia.spr_u201D_, 1.0F).spr_u25A2__u00A9_/* $VF was: spr▢© */();
      } catch (Exception exception) {
      }
   }

   public static sprklja spr_u2554__u2520_/* $VF was: spr╔┠ */(String s, float f) {
      return spr_u2518__u2520_/* $VF was: spr┘┠ */(s, f, 0);
   }

   public static sprklja spr_u2518__u2520_/* $VF was: spr┘┠ */(String s, float f, int i) {
      sprklja sprklja = null;

      try {
         sprklja = new sprklja(s, f, i);
      } catch (Exception exception1) {
         sprklja sprkljax;
         if (f <= 0.0F) {
            sprkljax = new sprklja(s, 9.0F, i);
         } else {
            sprlsja sprlsja = null;

            label26: {
               try {
                  sprlsja = new sprlsja(s);
               } catch (Exception exception) {
                  sprlsja = sprlsja;
                  break label26;
               }

               sprlsja = sprlsja;
            }

            sprklja sprkljaxx;
            if ((sprkljaxx = spr_u215F__u25A1_/* $VF was: spr⅟□ */(sprlsja, f, i)) == null) {
               sprkljaxx = spr_u215F__u25A1_/* $VF was: spr⅟□ */(spr_u2031_, f, i);
            }

            sprkljax = sprkljaxx;
         }

         return spr_u233C__u25D1_/* $VF was: spr⌼◑ */(sprkljax);
      }

      return spr_u233C__u25D1_/* $VF was: spr⌼◑ */(sprklja);
   }

   public static sprklja spr_u215F__u25A1_/* $VF was: spr⅟□ */(sprlsja sprlsja, float f, int i) {
      if (sprlsja != null && !(f <= 0.0F)) {
         int j = 1;
         int k = 3;
         int l = 1;
         int i1 = 2;
         int j1 = 0;
         int k1 = 0;
         int l1 = 0;
         int i2;
         if ((i & k) == k && sprlsja.spr_u258A__u233B__uFEFF__u2014_/* $VF was: spr▊⌻﻿— */(k)) {
            k1 |= k;
            i2 = j;
         } else if ((i & l) == l && sprlsja.spr_u258A__u233B__uFEFF__u2014_/* $VF was: spr▊⌻﻿— */(l)) {
            k1 |= l;
            i2 = j;
         } else if ((i & i1) == i1 && sprlsja.spr_u258A__u233B__uFEFF__u2014_/* $VF was: spr▊⌻﻿— */(i1)) {
            k1 |= i1;
            i2 = j;
         } else if ((j1 & i) == j1 && sprlsja.spr_u258A__u233B__uFEFF__u2014_/* $VF was: spr▊⌻﻿— */(j1)) {
            k1 |= j1;
            i2 = j;
         } else {
            byte b0;
            i2 = b0 = 0;
         }

         if (i2 == 0) {
            if (sprlsja.spr_u258A__u233B__uFEFF__u2014_/* $VF was: spr▊⌻﻿— */(j1)) {
               if ((j1 & i) == j1) {
                  k1 |= j1;
               }

               if (l1 == 0) {
                  l1 = j1;
               }
            } else if (sprlsja.spr_u258A__u233B__uFEFF__u2014_/* $VF was: spr▊⌻﻿— */(l)) {
               if ((l & i) == l) {
                  k1 |= l;
               }

               if (l1 == 0) {
                  l1 = l;
               }
            } else if (sprlsja.spr_u258A__u233B__uFEFF__u2014_/* $VF was: spr▊⌻﻿— */(i1)) {
               if ((i1 & i) == i1) {
                  k1 |= i1;
               }

               if (l1 == 0) {
                  l1 = i1;
               }
            } else if (sprlsja.spr_u258A__u233B__uFEFF__u2014_/* $VF was: spr▊⌻﻿— */(k)) {
               if ((k & i) == k) {
                  k1 |= k;
               }

               if (l1 == 0) {
                  l1 = k;
               }
            }
         }

         sprklja sprklja = null;
         if (k1 == 0) {
            if (sprlsja.spr_u258A__u233B__uFEFF__u2014_/* $VF was: spr▊⌻﻿— */(0)) {
               k1 = spr_u25CD__u25A1_/* $VF was: spr◍□ */(i, k1);
               return spr_u233C__u25D1_/* $VF was: spr⌼◑ */(new sprklja(sprlsja, f));
            } else if (l1 != 0) {
               l1 = spr_u25CD__u25A1_/* $VF was: spr◍□ */(i, l1);
               return spr_u233C__u25D1_/* $VF was: spr⌼◑ */(new sprklja(sprlsja, f, l1, 0));
            } else {
               return spr_u233C__u25D1_/* $VF was: spr⌼◑ */(sprklja);
            }
         } else {
            try {
               k1 = spr_u25CD__u25A1_/* $VF was: spr◍□ */(i, k1);
               sprklja = new sprklja(sprlsja, f, l1, 0);
            } catch (Exception exception) {
               sprklja = null;
               return spr_u233C__u25D1_/* $VF was: spr⌼◑ */(sprklja);
            }

            return spr_u233C__u25D1_/* $VF was: spr⌼◑ */(sprklja);
         }
      } else {
         return null;
      }
   }

   private static sprklja spr_u233C__u25D1_(sprklja font) {
      return font;
   }

   private static int spr_u25CD__u25A1_(int oldFontStyle, int newFontStyle) {
      if ((oldFontStyle & 4) == 4) {
         newFontStyle |= 4;
      }

      if ((oldFontStyle & 8) == 8) {
         newFontStyle |= 8;
      }

      return newFontStyle;
   }
}
