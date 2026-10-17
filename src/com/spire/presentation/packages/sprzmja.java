package com.spire.presentation.packages;

@sprrsa
public class sprzmja implements sproq {
   private spralq spr_u2031_ = new spralq();

   public void spr_u222D_/* $VF was: spr∭ */() {
      this.spr_u2031_.clear();
   }

   public void spr_u252A__u00A9_/* $VF was: spr┪© */(String s) {
      if (s == null) {
         throw new sprkyja("key");
      }

      this.spr_u2031_.spr_u2527__u00AC_/* $VF was: spr┧¬ */(sprraia.spr_u2550__u21C6__uFEFF__u2014_/* $VF was: spr═⇆﻿— */(s, sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */()));
   }

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u2031_.size();
   }

   public String spr_u2243__u253B_/* $VF was: spr≃┻ */(String s) {
      if (s == null) {
         throw new sprkyja("key");
      } else {
         return (String)this.spr_u2031_.spr_u2447__u00A9_/* $VF was: spr⑇© */(sprraia.spr_u2550__u21C6__uFEFF__u2014_/* $VF was: spr═⇆﻿— */(s, sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */()));
      }
   }

   public sprww spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      return this.spr_u2031_.spr_u2551__u00AC_/* $VF was: spr║¬ */();
   }

   public boolean spr_u252E__u233A_/* $VF was: spr┮⌺ */(String s) {
      if (s == null) {
         throw new sprkyja("key");
      } else {
         return this.spr_u2031_.containsKey(sprraia.spr_u2550__u21C6__uFEFF__u2014_/* $VF was: spr═⇆﻿— */(s, sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */()));
      }
   }

   public void spr_u2533__u2444_/* $VF was: spr┳⑄ */(String s, String s1) {
      if (s == null) {
         throw new sprkyja("key");
      }

      this.spr_u2031_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(sprraia.spr_u2550__u21C6__uFEFF__u2014_/* $VF was: spr═⇆﻿— */(s, sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */()), s1);
   }

   public boolean spr_u2556__u2521_/* $VF was: spr╖┡ */(String s) {
      return this.spr_u2031_.containsValue(s);
   }

   public void spr_u244A__u251E_/* $VF was: spr⑊┞ */(sprvvja sprvvja, int i) {
      this.spr_u2031_.copyTo(sprvvja, i);
   }

   public Object spr_u2557__u2525_/* $VF was: spr╗┥ */() {
      return this.spr_u2031_.getSyncRoot();
   }

   public void spr_u2540__u222E__uFEFF__u2014_/* $VF was: spr╀∮﻿— */(String s, String s1) {
      if (s == null) {
         throw new sprkyja("key");
      }

      this.spr_u2031_.spr_u257A__u00AC_/* $VF was: spr╺¬ */(sprraia.spr_u2550__u21C6__uFEFF__u2014_/* $VF was: spr═⇆﻿— */(s, sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */()), s1);
   }

   @Override
   public sprtca iterator() {
      return this.spr_u2031_.spr_u222D__u00AC_/* $VF was: spr∭¬ */();
   }

   public sprww spr_u257C__u00AC_/* $VF was: spr╼¬ */() {
      return this.spr_u2031_.spr_u257C__u00AC_/* $VF was: spr╼¬ */();
   }

   public boolean spr_u2555__u2525_/* $VF was: spr╕┥ */() {
      return false;
   }
}
