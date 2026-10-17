package com.spire.presentation.packages;

public class sprtbha extends sprklga {
   private boolean spr_u201D_;
   private sprjvga[] spr_u2031_;

   @sprrra
   public String spr_u2528__u232E_/* $VF was: spr┨⌮ */() {
      return null;
   }

   public boolean spr_u251E__uFE3C__uFEFF__u2014_/* $VF was: spr┞︼﻿— */() {
      return this.spr_u201D_;
   }

   public sprtbha(String s, String s1, boolean i, boolean j, sprjvga[] asprjvga) {
      super(s, s1);
      this.spr_u201D_ = (boolean)i;
      this.spr_u2031_ = asprjvga;
      sprspha sprspha = new sprspha();
      int l = 0;
      sprspha.spr_u2584__u21AE__uFEFF__u2014_/* $VF was: spr▄↮﻿— */((boolean)j);

      for (int k = 0; l < asprjvga.length; l = k) {
         sprjvga sprjvga = asprjvga[k];
         k++;
         sprspha.spr_u233E__u21AE__uFEFF__u2014_/* $VF was: spr⌾↮﻿— */(sprjvga.spr_u2042__uFE3C__uFEFF__u2014_/* $VF was: spr⁂︼﻿— */());
      }

      this.spr_u21C7__u2023__uFEFF__u2014_/* $VF was: spr⇇‣﻿— */(sprspha);
   }

   public sprtbha() {
   }

   @sprrra
   public String spr_u2109__uFE3B__uFEFF__u2014_/* $VF was: spr℉︻﻿— */() {
      return null;
   }

   public sprtbha(sprjvga[] asprjvga) {
      this("", null, false, false, asprjvga);
   }

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u2031_.length;
   }

   public sprtbha(String s, String s1, sprjvga[] asprjvga) {
      this(s, s1, true, false, asprjvga);
   }

   public sprjvga spr_u232C__u00A9_/* $VF was: spr⌬© */(int i) {
      return this.spr_u2031_[i];
   }
}
