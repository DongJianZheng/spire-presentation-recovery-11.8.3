package com.spire.presentation.packages;

public class sprzvha implements sprww<sprxyha> {
   private sprvrx<sprxyha> spr_u2031_;

   @Override
   public boolean isSynchronized() {
      return false;
   }

   public sprzvha(int i) {
      super();
      int k = 0;
      this.spr_u2031_ = new sprvrx<>();

      for (int j = 0; k < i; k = j) {
         j++;
         this.spr_u2031_.add(new sprxyha(""));
      }
   }

   public void spr_u233B__u222B__uFEFF__u2014_/* $VF was: spr⌻∫﻿— */(sprxyha sprxyha, int i) {
      this.spr_u2031_.spr_u2500__u00AC_/* $VF was: spr─¬ */(i, sprxyha);
   }

   @Override
   public sprtca iterator() {
      return this.spr_u2031_.spr_u222D__u00AC_/* $VF was: spr∭¬ */();
   }

   public boolean spr_u232B__u00A9_/* $VF was: spr⌫© */() {
      return true;
   }

   @Override
   public Object getSyncRoot() {
      return this.spr_u2031_;
   }

   public sprxyha spr_u257E__u222B__uFEFF__u2014_/* $VF was: spr╾∫﻿— */(int i) {
      if (i >= 0 && i < this.size()) {
         return this.spr_u2031_.get(i);
      } else {
         throw new sprawja(sprsdn.spr_u2156__u201C_/* $VF was: spr⅖“ */("f\u0019K\u0012WWF\u0004\u000f\u0018Z\u0003\u000f\u0018IW]\u0016A\u0010J"));
      }
   }

   @Override
   public void copyTo(sprvvja sprvvja, int i) {
      this.spr_u2031_.spr_u244A__u251E_/* $VF was: spr⑊┞ */(sprvvja, i);
   }

   @Override
   public int size() {
      return this.spr_u2031_.size();
   }

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u2031_.size();
   }
}
