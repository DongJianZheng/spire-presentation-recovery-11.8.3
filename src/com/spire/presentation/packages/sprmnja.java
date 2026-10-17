package com.spire.presentation.packages;

import java.util.Iterator;

public class sprmnja implements Iterable<sprwmja> {
   private final sprwvn spr_u201D_ = new sprwvn();
   private int spr_u2031_ = 0;

   public int spr_u254B__u233A__uFEFF__u2014_/* $VF was: spr╋⌺﻿— */() {
      return this.spr_u2545__u2339__uFEFF__u2014_/* $VF was: spr╅⌹﻿— */();
   }

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u201D_.size();
   }

   public int spr_u2594__u233A__uFEFF__u2014_/* $VF was: spr▔⌺﻿— */(sprwmja sprwmja) {
      return this.spr_u201D_.indexOf(sprwmja);
   }

   @Override
   public Iterator<sprwmja> iterator() {
      return this.spr_u201D_.iterator();
   }

   public void spr_u2541__u233A__uFEFF__u2014_/* $VF was: spr╁⌺﻿— */(int i) {
      this.spr_u2031_ = this.spr_u215E__u2339__uFEFF__u2014_/* $VF was: spr⅞⌹﻿— */(i);
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 5 << 4 ^ 4 << 1;
      int l1 = 4 << 4 ^ 1 << 1;
      int i2 = (3 ^ 5) << 4 ^ 3 << 1;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int i1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int l = i1;
      int i = k1;

      while (l >= 0) {
         l1 = j;
         int j1 = s.charAt(j);
         j--;
         achar[l1] = (char)(j1 ^ i);
         if (j < 0) {
            break;
         }

         j1 = j--;
         achar[j1] = (char)(s.charAt(j1) ^ k);
         l = j;
      }

      return new String(achar);
   }

   public boolean spr_u2555__u233A__uFEFF__u2014_/* $VF was: spr╕⌺﻿— */(sprwmja sprwmja) {
      return this.spr_u201D_.contains(sprwmja);
   }

   public sprwmja spr_u25A0__u2339__uFEFF__u2014_/* $VF was: spr■⌹﻿— */() {
      return (sprwmja)this.spr_u201D_.spr_u232C__u00A9_/* $VF was: spr⌬© */(this.spr_u2545__u2339__uFEFF__u2014_/* $VF was: spr╅⌹﻿— */());
   }

   public sprwmja spr_u232C__u00A9_/* $VF was: spr⌬© */(int i) {
      return (sprwmja)this.spr_u201D_.spr_u232C__u00A9_/* $VF was: spr⌬© */(i);
   }

   public void spr_u222D_/* $VF was: spr∭ */() {
      this.spr_u201D_.clear();
   }

   public void spr_u252D__u233A__uFEFF__u2014_/* $VF was: spr┭⌺﻿— */(sprwmja sprwmja) {
      this.spr_u201D_.spr_u2500__u00AC_/* $VF was: spr─¬ */(this.spr_u2545__u2339__uFEFF__u2014_/* $VF was: spr╅⌹﻿— */(), sprwmja);
   }

   public void spr_u2500__u233A__uFEFF__u2014_/* $VF was: spr─⌺﻿— */(sprwmja sprwmja) {
      this.spr_u201D_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(sprwmja);
   }

   public void spr_u244A__u251E_/* $VF was: spr⑊┞ */(sprvvja sprvvja, int i) {
      this.spr_u201D_.copyTo(sprvvja, i);
   }

   private int spr_u2545__u2339__uFEFF__u2014_() {
      return this.spr_u215E__u2339__uFEFF__u2014_(this.spr_u2031_);
   }

   private int spr_u215E__u2339__uFEFF__u2014_(int arg0) {
      if (arg0 >= this.spr_u2593__u00AC_()) {
         throw new sprquha(sprtcea.spr_u2156__u201C_("\u0007{$}#}8zw}$48a#48rwf6z0qv"));
      } else {
         return arg0;
      }
   }
}
