package com.spire.presentation.packages;

public class sprvdia<T> {
   private final sprvrx<String> spr_u2020_;
   private final Object spr_u2026_;
   private sprvrx<T> spr_u203C_;
   private final sprtyo<String, sprvrx<T>> spr_u201D_;


      private sprvdia(com.spire.presentation.packages.spromia arg0) {
      this.spr_u2031_ = arg0;
      super();
      java.lang.Object recoveredValue1 = new java.lang.Object();
      this.spr_u2026_ = recoveredValue1;
      com.spire.presentation.packages.sprtyo recoveredValue3 = new com.spire.presentation.packages.sprtyo();
      this.spr_u201D_ = (com.spire.presentation.packages.sprtyo<java.lang.String, com.spire.presentation.packages.sprvrx<T>>)(recoveredValue3);
      this.spr_u203C_ = (com.spire.presentation.packages.sprvrx<T>)(null);
      com.spire.presentation.packages.sprvrx recoveredValue5 = new com.spire.presentation.packages.sprvrx();
      this.spr_u2020_ = (com.spire.presentation.packages.sprvrx<java.lang.String>)(recoveredValue5);
      return;
   }


      public sprvdia(com.spire.presentation.packages.spromia arg0, com.spire.presentation.packages.sprvkia arg1) {
      this((com.spire.presentation.packages.spromia)(arg0));
      return;
   }


   public void spr_u3028__u222F__uFEFF__u2014_/* $VF was: spr〨∯﻿— */(String s, sprvrx<T> sprvrx) {
      if (s == null) {
         synchronized (this.spr_u2026_) {
            this.spr_u203C_ = sprvrx;
         }
      } else {
         synchronized (this.spr_u2026_) {
            if (!this.spr_u201D_.spr_u215F__u00AC_/* $VF was: spr⅟¬ */(s)) {
               this.spr_u201D_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(s, sprvrx);
               this.spr_u2020_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(s);
               if (this.spr_u2020_.size() > 10) {
                  String s1 = this.spr_u2020_.spr_u232C__u00A9_/* $VF was: spr⌬© */(0);
                  this.spr_u201D_.spr_u250F__u00A9_/* $VF was: spr┏© */(s1);
                  this.spr_u2020_.spr_u233B__u00A9_/* $VF was: spr⌻© */(0);
               }
            }
         }
      }
   }

   public sprvrx<T> spr_u251A_/* $VF was: spr┚ */(String s) {
      if (s == null) {
         synchronized (this.spr_u2026_) {
            return this.spr_u203C_;
         }
      } else {
         synchronized (this.spr_u2026_) {
            Object object = null;
            Object[] aobject1 = new Object[1];
            boolean flag = true;
            aobject1[0] = object;
            Object[] aobject = aobject1;
            this.spr_u201D_.spr_u257B__u00AC_/* $VF was: spr╻¬ */(s, aobject);
            return (sprvrx<T>)aobject1[0];
         }
      }
   }


   public final com.spire.presentation.packages.spromia spr_u2031_;
}
