package com.spire.presentation.packages;

public class sprlqca<T> extends sprdyp<T> {
   private T spr_u2031_;

   public sprlqca(T object) {
      this.spr_u2031_ = (T)object;
   }

   public T spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2031_;
   }

   @Override
   public int hashCode() {
      return this.spr_u2031_ != null ? this.spr_u2031_.hashCode() : 0;
   }

   @Override
   public T spr_u215C__u2530_/* $VF was: spr⅜┰ */() {
      throw new IllegalStateException();
   }

   @Override
   public boolean equals(Object object) {
      if (this == object) {
         return true;
      }

      if (object == null) {
         return false;
      }

      if (!(object instanceof sprlqca)) {
         return false;
      }

      sprlqca sprlqca = (sprlqca)object;
      return this.spr_u2031_ == null ? sprlqca.spr_u2031_ == null : this.spr_u2031_.equals(sprlqca.spr_u2031_);
   }

   @Override
   public void spr_uFEFF__u2014__u252F_/* $VF was: spr﻿—┯ */(T object) {
      throw new IllegalStateException();
   }

   @Override
   public String toString() {
      return this.spr_u2031_.toString();
   }
}
