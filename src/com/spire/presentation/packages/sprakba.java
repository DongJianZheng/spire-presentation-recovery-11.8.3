package com.spire.presentation.packages;

import java.util.Iterator;

public final class sprakba implements sprww {
   private spragp spr_u2031_ = new spragp(sprvgka.spr_u25A6__u2446__uFEFF__u2014_/* $VF was: spr▦⑆﻿— */());

   public spreaba spr_u2518__uFEFF__u2014_/* $VF was: spr┘﻿— */(String s) {
      spreaba spreaba = new spreaba(s);
      this.spr_u2031_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(s, spreaba);
      return spreaba;
   }

   public void spr_u215C__u2505_/* $VF was: spr⅜┅ */(Object[] aobject, int i) {
      this.spr_u2031_.copyTo(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(aobject), i);
   }

   @Override
   public sprtca iterator() {
      return this.spr_u2031_.spr_u222D__u00AC_/* $VF was: spr∭¬ */();
   }

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u2031_.size();
   }

   public void spr_u2326__u322D__u20DF_/* $VF was: spr⌦㈭⃟ */(sprfzy sprfzy, sprrraa sprrraa) {
      sprwvn sprwvn = new sprwvn();
      Iterator a;
      Iterator iterator1 = a = this.spr_u2031_.spr_u2551__u00AC_/* $VF was: spr║¬ */().iterator();

      while (iterator1.hasNext()) {
         spreaba ax = (spreaba)a.next();
         iterator1 = a;
         ax.spr_u2020__u322C__u20DD_/* $VF was: spr†㈬⃝ */(sprrraa);
         sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, ax.spr_u2031_);
      }

      sprfzy.spr_u2046__u2590_/* $VF was: spr⁆▐ */(sprwvn);
   }

   public sprakba(sprfzy sprfzy) {
      if (sprfzy != null) {
         Iterator a;
         Iterator iterator1 = a = sprfzy.spr_u25A7__u258F_/* $VF was: spr▧▏ */().iterator();

         while (iterator1.hasNext()) {
            sprzcz sprzcz = (sprzcz)a.next();
            spreaba ax = new spreaba(sprzcz);
            iterator1 = a;
            this.spr_u2031_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(ax.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), ax);
         }
      }
   }

   @Override
   public Object getSyncRoot() {
      return this;
   }

   @Override
   public void copyTo(sprvvja sprvvja, int i) {
   }

   @Override
   public int size() {
      return this.spr_u2031_.size();
   }

   @Override
   public boolean isSynchronized() {
      return false;
   }

   public void spr_u252A__u00A9_/* $VF was: spr┪© */(String s) {
      this.spr_u2031_.spr_u2527__u00AC_/* $VF was: spr┧¬ */(s);
   }
}
