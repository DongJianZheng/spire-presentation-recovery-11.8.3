package com.spire.presentation.packages;

import java.util.AbstractList;

public class sprxxja extends AbstractList {
   private Object[] spr_u2031_;

   @Override
   public Object[] toArray() {
      return this.spr_u2031_;
   }

   @Override
   public int size() {
      return this.spr_u2031_.length;
   }

   @Override
   public Object get(int i) {
      return this.spr_u2031_[i];
   }


   private sprxxja(java.lang.Object[] arg0) {
      super();
      if (arg0 != null) {
         this.spr_u2031_ = arg0;
         return;
      } else {
         java.lang.NullPointerException recoveredValue1 = new java.lang.NullPointerException();
         throw recoveredValue1;
      }
   }

   public sprxxja(java.lang.Object[] arg0, com.spire.presentation.packages.sprygka arg1) {
      this((java.lang.Object[])(arg0));
      return;
   }
}
