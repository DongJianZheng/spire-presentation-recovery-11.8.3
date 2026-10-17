package com.spire.presentation.packages;

import com.spire.presentation.IActivePresentation;
import java.util.ArrayList;

public class sprdrba implements sprww {
   private sprwvn spr_u201D_ = new sprwvn();
   private IActivePresentation spr_u2031_;

   @Override
   public Object getSyncRoot() {
      return this;
   }

   @Override
   public int size() {
      return this.spr_u2593__u00AC_/* $VF was: spr▓¬ */();
   }

   public int spr_u2523__u3027_/* $VF was: spr┣〧 */(sprimba sprimba) {
      return sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u201D_, sprimba);
   }

   public sprdrba(IActivePresentation iactivepresentation) {
      this.spr_u2031_ = iactivepresentation;
   }

   public void spr_u2578__u3020_/* $VF was: spr╸〠 */(int i, sprimba sprimba) {
      this.spr_u201D_.add(i, sprimba);
   }

   public void spr_u215C__u2505_/* $VF was: spr⅜┅ */(Object[] aobject, int i) {
      sprovja.spr_u232D__u2444__uFEFF__u2014_/* $VF was: spr⌭⑄﻿— */((ArrayList)sprwvn.spr_u233C__u2510_/* $VF was: spr⌼┐ */(this.spr_u201D_), aobject, i);
   }

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u201D_.size();
   }

   public sprimba spr_u2534_/* $VF was: spr┴ */(int i) {
      return (sprimba)this.spr_u201D_.get(i);
   }

   @Override
   public void copyTo(sprvvja sprvvja, int i) {
   }

   @Override
   public sprtca iterator() {
      return this.spr_u201D_.iterator();
   }

   @Override
   public boolean isSynchronized() {
      return false;
   }

   public void spr_u233B__u00A9_/* $VF was: spr⌻© */(int i) {
      this.spr_u201D_.remove(i);
   }

   public void spr_u222D_/* $VF was: spr∭ */() {
      this.spr_u201D_.clear();
   }

   public void spr_u233C__u3020_/* $VF was: spr⌼〠 */(sprimba sprimba) {
      this.spr_u201D_.remove(sprimba);
   }
}
