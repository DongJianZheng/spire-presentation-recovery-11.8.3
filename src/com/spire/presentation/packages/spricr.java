package com.spire.presentation.packages;

import java.util.ArrayList;
import java.util.Iterator;

public final class spricr extends sprvyq implements sprww, sprkq {
   @Override
   public int size() {
      return this.spr_u2031_.size();
   }

   @Override
   public sprtca iterator() {
      return this.spr_u2031_.iterator();
   }

   @Override
   public boolean isSynchronized() {
      return false;
   }

   @Override
   public void copyTo(sprvvja sprvvja, int i) {
   }

   public void spr_u215C__u2505_/* $VF was: spr⅜┅ */(Object[] aobject, int i) {
      sprovja.spr_u232D__u2444__uFEFF__u2014_/* $VF was: spr⌭⑄﻿— */((ArrayList)sprwvn.spr_u233C__u2510_/* $VF was: spr⌼┐ */(this.spr_u2031_), aobject, i);
   }

   @Override
   public Object getSyncRoot() {
      return this;
   }

   @Override
   public Object spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      spricr spricr = new spricr();
      Iterator a;
      Iterator iterator1 = a = this.spr_u2031_.iterator();

      while (iterator1.hasNext()) {
         spradr ax = (spradr)a.next();
         iterator1 = a;
         spricr.spr_u2551__u2539_/* $VF was: spr║┹ */(ax.spr_u00AC__u253C_/* $VF was: spr¬┼ */(), ax.spr_u322D__u20DF__u224B_/* $VF was: spr㈭⃟≋ */());
      }

      return spricr;
   }
}
