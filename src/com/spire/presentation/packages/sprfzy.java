package com.spire.presentation.packages;

import java.util.Iterator;

public class sprfzy extends sprrys {
   public static final int spr_u201D_ = 1040;

   @Override
   public int spr_u2339__u2543_/* $VF was: spr⌹╃ */() {
      return 1040;
   }

   public void spr_u2046__u2590_/* $VF was: spr⁆▐ */(sprwvn sprwvn) {
      int a;
      int j = a = 0;

      while (j < this.spr_u2031_.size()) {
         if (((sprtwr)this.spr_u2031_.get(a)).spr_u2339__u2543_/* $VF was: spr⌹╃ */() == 1041) {
            j = a;
            this.spr_u2031_.remove(a);
         } else {
            j = ++a;
         }
      }

      this.spr_u2031_.spr_u233A__u2510_/* $VF was: spr⌺┐ */(sprwvn);
   }

   public sprfzy() {
      this.spr_u2026_ = 1040;
      this.spr_u250A__u2544_/* $VF was: spr┊╄ */(true);
   }

   public sprfzy(Object object, int i, int j, int k, byte[] abyte) throws Exception {
      super(object, i, j, k, abyte);
   }

   public sprwvn spr_u25A7__u258F_/* $VF was: spr▧▏ */() {
      sprwvn sprwvn = new sprwvn();
      Iterator iterator = this.spr_u2031_.iterator();

      while (iterator.hasNext()) {
         sprtwr a;
         if ((a = (sprtwr)iterator.next()).spr_u2339__u2543_/* $VF was: spr⌹╃ */() == 1041) {
            sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, a);
         }
      }

      return sprwvn;
   }
}
