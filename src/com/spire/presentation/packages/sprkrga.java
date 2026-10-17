package com.spire.presentation.packages;

public class sprkrga {
   private sprwvn spr_u203C_ = new sprwvn();
   private String spr_u201D_;
   private String spr_u2031_;

   public String spr_u2516__u203C__uFEFF__u2014_/* $VF was: spr┖‼﻿— */(int[] aint) {
      sprghha sprghha = new sprghha();
      if (this.spr_u201D_ != null) {
         sprghha.spr_u253F__u2523_/* $VF was: spr┿┣ */(this.spr_u201D_);
      }

      int i = 0;
      int j = this.spr_u203C_.size() - 1;
      if (aint.length > 0) {
         if (this.spr_u203C_.size() > 0) {
            ((sprzsga)this.spr_u203C_.spr_u232C__u00A9_/* $VF was: spr⌬© */(i)).spr_u253A__u203B__uFEFF__u2014_/* $VF was: spr┺※﻿— */(sprghha, aint[0]);
         }

         if (i < j) {
            i++;
         }
      }

      int k;
      for (int i1 = k = 1; i1 < aint.length; i1 = ++k) {
         sprzsga sprzsga = (sprzsga)this.spr_u203C_.spr_u232C__u00A9_/* $VF was: spr⌬© */(i);
         sprghha.spr_u253F__u2523_/* $VF was: spr┿┣ */(sprzsga.spr_u2031_);
         int l = aint[k];
         sprzsga.spr_u253A__u203B__uFEFF__u2014_/* $VF was: spr┺※﻿— */(sprghha, l);
         if (i < j) {
            i++;
         }
      }

      if (this.spr_u2031_ != null) {
         sprghha.spr_u253F__u2523_/* $VF was: spr┿┣ */(this.spr_u2031_);
      }

      return sprghha.toString();
   }

   public sprkrga(String s, String s1, String s2, char i, int j) {
      if (s != null && !"".equals(s)) {
         sprssga sprssga = new sprssga(s);
         String s4 = ".";
         this.spr_u201D_ = sprssga.spr_u2584__u203B__uFEFF__u2014_/* $VF was: spr▄※﻿— */(false);
         String s3;
         if ((s3 = sprssga.spr_u2584__u203B__uFEFF__u2014_/* $VF was: spr▄※﻿— */(true)) == null) {
            s4 = this.spr_u201D_;
            this.spr_u201D_ = null;
            this.spr_u203C_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(sprzsga.spr_u2513__u203C__uFEFF__u2014_/* $VF was: spr┓‼﻿— */(s4, "1", (char)i, j));
         } else {
            this.spr_u203C_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(sprzsga.spr_u2513__u203C__uFEFF__u2014_/* $VF was: spr┓‼﻿— */(".", s3, (char)i, j));

            do {
               s4 = sprssga.spr_u2584__u203B__uFEFF__u2014_/* $VF was: spr▄※﻿— */(false);
               if ((s3 = sprssga.spr_u2584__u203B__uFEFF__u2014_/* $VF was: spr▄※﻿— */(true)) == null) {
                  this.spr_u2031_ = s4;
                  return;
               }

               this.spr_u203C_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(sprzsga.spr_u2513__u203C__uFEFF__u2014_/* $VF was: spr┓‼﻿— */(s4, s3, (char)i, j));
            } while (s3 != null);
         }
      } else {
         this.spr_u203C_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(sprzsga.spr_u2513__u203C__uFEFF__u2014_/* $VF was: spr┓‼﻿— */(null, "1", (char)i, j));
      }
   }

   public String spr_u2154__u203B__uFEFF__u2014_/* $VF was: spr⅔※﻿— */(double d0, boolean i) {
      sprghha sprghha = new sprghha();
      if (this.spr_u201D_ != null) {
         sprghha.spr_u253F__u2523_/* $VF was: spr┿┣ */(this.spr_u201D_);
      }

      if (i) {
         ((sprzsga)this.spr_u203C_.spr_u232C__u00A9_/* $VF was: spr⌬© */(0)).spr_u253A__u203B__uFEFF__u2014_/* $VF was: spr┺※﻿— */(sprghha, d0);
      }

      if (this.spr_u2031_ != null) {
         sprghha.spr_u253F__u2523_/* $VF was: spr┿┣ */(this.spr_u2031_);
      }

      return sprghha.toString();
   }

   public String spr_u2555__u203B__uFEFF__u2014_/* $VF was: spr╕※﻿— */(double d0) {
      return this.spr_u2154__u203B__uFEFF__u2014_/* $VF was: spr⅔※﻿— */(d0, true);
   }
}
