package com.spire.presentation.packages;

import java.io.IOException;
import java.lang.reflect.Type;

public final class sprqzp<T> extends sprhfq<T> {
   private final sprxdq spr_u203C_;
   private final sprhfq<T> spr_u201D_;
   private final Type spr_u2031_;

   public sprqzp(sprxdq sprxdq, sprhfq<T> sprhfq, Type type) {
      this.spr_u203C_ = sprxdq;
      this.spr_u201D_ = sprhfq;
      this.spr_u2031_ = type;
   }

   @Override
   public T spr_u2242__u2531_/* $VF was: spr≂┱ */(sprndq sprndq) throws IOException {
      return this.spr_u201D_.spr_u2242__u2531_/* $VF was: spr≂┱ */(sprndq);
   }

   @Override
   public void spr_u21C6__u2532_(com.spire.presentation.packages.sprwzp arg0, T arg1) throws java.io.IOException {
      com.spire.presentation.packages.sprhfq recoveredValue0 = this.spr_u201D_;
      com.spire.presentation.packages.sprhfq recoveredValue1 = recoveredValue0;
      java.lang.reflect.Type recoveredValue2 = this.spr_u2031_;
      java.lang.reflect.Type recoveredValue3 = this.spr_u251C__u2532_((java.lang.reflect.Type)(recoveredValue2), (java.lang.Object)(arg1));
      java.lang.reflect.Type recoveredValue4 = recoveredValue3;
      java.lang.reflect.Type recoveredValue5 = this.spr_u2031_;
      if (((java.lang.Object)(recoveredValue3)) == ((java.lang.Object)(recoveredValue5))) {
         ((com.spire.presentation.packages.sprhfq)(recoveredValue1)).spr_u21C6__u2532_((com.spire.presentation.packages.sprwzp)(arg0), (java.lang.Object)(arg1));
         return;
      } else {
         com.spire.presentation.packages.sprxdq recoveredValue6 = this.spr_u203C_;
         com.spire.presentation.packages.sprwiq recoveredValue7 = com.spire.presentation.packages.sprwiq.spr_u2501__u2530_((java.lang.reflect.Type)(recoveredValue4));
         com.spire.presentation.packages.sprhfq recoveredValue8 = ((com.spire.presentation.packages.sprxdq)(recoveredValue6)).spr_u2013__u2530_((com.spire.presentation.packages.sprwiq)(recoveredValue7));
         com.spire.presentation.packages.sprhfq recoveredValue9 = recoveredValue8;
         boolean recoveredValue10 = (recoveredValue8 instanceof com.spire.presentation.packages.sprwyp);
         if ((recoveredValue10 ? 1 : 0) != 0) {
            com.spire.presentation.packages.sprhfq recoveredValue11 = this.spr_u201D_;
            boolean recoveredValue12 = (recoveredValue11 instanceof com.spire.presentation.packages.sprwyp);
            if ((recoveredValue12 ? 1 : 0) != 0) {
               com.spire.presentation.packages.sprhfq recoveredValue13 = recoveredValue9;
               ((com.spire.presentation.packages.sprhfq)(recoveredValue13)).spr_u21C6__u2532_((com.spire.presentation.packages.sprwzp)(arg0), (java.lang.Object)(arg1));
               return;
            } else {
               com.spire.presentation.packages.sprhfq recoveredValue14 = this.spr_u201D_;
               com.spire.presentation.packages.sprhfq recoveredValue15 = recoveredValue14;
               ((com.spire.presentation.packages.sprhfq)(recoveredValue14)).spr_u21C6__u2532_((com.spire.presentation.packages.sprwzp)(arg0), (java.lang.Object)(arg1));
               return;
            }
         } else {
            com.spire.presentation.packages.sprhfq recoveredValue16 = recoveredValue9;
            ((com.spire.presentation.packages.sprhfq)(recoveredValue9)).spr_u21C6__u2532_((com.spire.presentation.packages.sprwzp)(arg0), (java.lang.Object)(arg1));
            return;
         }
      }
   }

   private java.lang.reflect.Type spr_u251C__u2532_(java.lang.reflect.Type arg0, java.lang.Object arg1) {
      if (arg1 == null) {
         return (java.lang.reflect.Type)(arg0);
      } else {
         java.lang.Class recoveredValue0 = java.lang.Object.class;
         if (((java.lang.Object)(arg0)) == ((java.lang.Object)(recoveredValue0))) {
            java.lang.Class recoveredValue1 = ((java.lang.Object)(arg1)).getClass();
            java.lang.Class recoveredValue2 = recoveredValue1;
            return (java.lang.reflect.Type)(recoveredValue2);
         } else {
            boolean recoveredValue3 = ((java.lang.Object)(arg0) instanceof java.lang.reflect.TypeVariable);
            if ((recoveredValue3 ? 1 : 0) != 0) {
               java.lang.Class recoveredValue4 = ((java.lang.Object)(arg1)).getClass();
               java.lang.Class recoveredValue5 = recoveredValue4;
               return (java.lang.reflect.Type)(recoveredValue5);
            } else {
               boolean recoveredValue6 = ((java.lang.Object)(arg0) instanceof java.lang.Class);
               if ((recoveredValue6 ? 1 : 0) == 0) {
                  return (java.lang.reflect.Type)(arg0);
               } else {
                  java.lang.Class recoveredValue7 = ((java.lang.Object)(arg1)).getClass();
                  java.lang.Class recoveredValue8 = recoveredValue7;
                  return (java.lang.reflect.Type)(recoveredValue8);
               }
            }
         }
      }
   }
}
