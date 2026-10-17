package com.spire.presentation.packages;

public class sprbaaa {
   public String spr_u2026_;
   public String[] spr_u203C_;
   public String spr_u201D_;
   public String spr_u2031_;

   public boolean spr_u251F__u25A1_/* $VF was: spr┟□ */(sprwwz sprwwz) {
      if ((this.spr_u2031_ == null || sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(this.spr_u2031_, sprwwz.spr_u2031_))
         && (this.spr_u2026_ == null || sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(this.spr_u2026_, (String)sprwwz.spr_u201D_.spr_u2447__u00A9_/* $VF was: spr⑇© */("id")))
         && (this.spr_u201D_ == null || sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(this.spr_u201D_, (String)sprwwz.spr_u201D_.spr_u2447__u00A9_/* $VF was: spr⑇© */("class")))) {
         byte a;
         for (byte b1 = a = 0; b1 < this.spr_u203C_.length; b1 = a) {
            if (this.spr_u203C_[a + 1] == null) {
               if (!sprwwz.spr_u201D_.spr_u2444__u00A9_/* $VF was: spr⑄© */(this.spr_u203C_[a])) {
                  return false;
               }
            } else if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprwwz.spr_u2031_, (String)sprwwz.spr_u201D_.spr_u2447__u00A9_/* $VF was: spr⑇© */(this.spr_u203C_[a]))) {
               return false;
            }

            a += 2;
         }

         return true;
      } else {
         return false;
      }
   }

   public sprbaaa(String s, String s1, String s2, String[] astring) {
      this.spr_u2031_ = s;
      this.spr_u201D_ = s1;
      this.spr_u2026_ = s2;
      this.spr_u203C_ = astring;
   }
}
