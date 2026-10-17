package com.spire.presentation.packages;

import java.util.Iterator;

public final class sprlhia implements sprww, sproq {
   private sprwvn spr_u2031_ = new sprwvn();

   public sprecia spr_u232C__u00A9_/* $VF was: spr⌬© */(int i) {
      return (sprecia)this.spr_u2031_.spr_u232C__u00A9_/* $VF was: spr⌬© */(i);
   }

   public sprlhia(sprecia sprecia) {
      this();
      this.spr_u2031_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(sprecia);
   }

   @Override
   public Object getSyncRoot() {
      return this;
   }

   public sprncia spr_u222D__u00AC_/* $VF was: spr∭¬ */() {
      return new sprncia(this.spr_u2031_);
   }

   public void spr_u2586__u222D__uFEFF__u2014_/* $VF was: spr▆∭﻿— */(sprecia sprecia) {
      if (sprecia == null) {
         throw new sprkyja("attribute");
      }

      this.spr_u2031_.spr_u2527__u00AC_/* $VF was: spr┧¬ */(sprecia);
   }

   public void spr_u257F__u222D__uFEFF__u2014_/* $VF was: spr╿∭﻿— */(sprecia[] asprecia, int i) {
      this.spr_u2031_.copyTo(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(asprecia), i);
   }

   public int spr_u3028__u222D__uFEFF__u2014_/* $VF was: spr〨∭﻿— */(sprecia sprecia) {
      if (sprecia == null) {
         throw new sprkyja("attribute");
      }

      int i = -1;
      String s = sprecia.spr_u232B__u2013_/* $VF was: spr⌫– */().spr_u2540_/* $VF was: spr╀ */();
      int j;
      int k = j = 0;

      while (true) {
         if (k >= this.spr_u2031_.size()) {
            k = i;
            break;
         }

         if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(
            spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u2031_.spr_u232C__u00A9_/* $VF was: spr⌬© */(j), sprecia.class).spr_u232B__u2013_/* $VF was: spr⌫– */().spr_u2540_/* $VF was: spr╀ */(), s
         )) {
            k = i = j;
            break;
         }

         k = ++j;
      }

      if (k < 0) {
         return this.spr_u2031_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(sprecia);
      }

      sprecia spreciax = this.spr_u232C__u00A9_/* $VF was: spr⌬© */(i);
      Iterator iterator;
      Iterator iterator1 = iterator = sprecia.spr_u2551__u00AC_/* $VF was: spr║¬ */().iterator();

      while (iterator1.hasNext()) {
         sprxaia sprxaia = (sprxaia)iterator.next();
         iterator1 = iterator;
         spreciax.spr_u2551__u00AC_/* $VF was: spr║¬ */().spr_u233E__u222D__uFEFF__u2014_/* $VF was: spr⌾∭﻿— */(sprxaia);
      }

      return i;
   }

   @Override
   public void copyTo(sprvvja sprvvja, int i) {
      this.spr_u2031_.copyTo(sprvvja, i);
   }

   public int spr_u233E__u222D__uFEFF__u2014_/* $VF was: spr⌾∭﻿— */(sprxaia sprxaia) {
      if (sprxaia == null) {
         throw new sprkyja(sprnjj.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012\u0000\u001d6\u001d\u0010\u001c\u0017\u0016\u00177\u0012\u0007\u0012"));
      }

      sprfhia sprfhia = new sprfhia(sprxaia);
      return this.spr_u3028__u222D__uFEFF__u2014_/* $VF was: spr〨∭﻿— */(new sprecia(sprxaia.spr_u232B__u2013_/* $VF was: spr⌫– */(), sprfhia));
   }

   @Override
   public boolean isSynchronized() {
      return this.spr_u2031_.isSynchronized();
   }

   public sprlhia() {
   }

   @Override
   public int size() {
      return this.spr_u2031_.size();
   }
   @Override
   public sprtca iterator() {
      return this.spr_u222D__u00AC_();
   }
}
