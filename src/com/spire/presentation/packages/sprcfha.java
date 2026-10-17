package com.spire.presentation.packages;

public class sprcfha {
   public static Object spr_u203C_ = new Object();
   public static spralq spr_u201D_ = new spralq();
   public static Object spr_u2031_ = new Object();

   public static void spr_uFE3B__u21A0__uFEFF__u2014_/* $VF was: spr︻↠﻿— */(String s, sprowa sprowa, sprujha sprujha) {
      Object object = sprowa != null ? sprowa : spr_u2031_;
      spralq spralq = null;
      synchronized (spr_u203C_) {
         Object object1;
         sprahha sprahha = (object1 = spr_u201D_.spr_u2447__u00A9_/* $VF was: spr⑇© */(object)) instanceof sprahha ? (sprahha)object1 : null;
         if (sprahha != null && sprahha.spr_u21AE__u251F_/* $VF was: spr↮┟ */()) {
            spralq = (spralq)sprahha.spr_u2504__u21C7_/* $VF was: spr┄⇇ */();
         }

         if (spralq == null) {
            spralq = new spralq();
            spr_u201D_.spr_u257A__u00AC_/* $VF was: spr╺¬ */(object, new sprahha(spralq));
         }

         spralq.spr_u257A__u00AC_/* $VF was: spr╺¬ */(s, new sprahha(sprujha));
      }
   }

   public static sprujha spr_u3027__u21A1__uFEFF__u2014_/* $VF was: spr〧↡﻿— */(String s, sprowa sprowa) {
      Object object = sprowa != null ? sprowa : spr_u2031_;
      synchronized (spr_u203C_) {
         Object object1;
         sprahha sprahha = (object1 = spr_u201D_.spr_u2447__u00A9_/* $VF was: spr⑇© */(object)) instanceof sprahha ? (sprahha)object1 : null;
         if (sprahha == null) {
            return null;
         }

         Object object2;
         spralq spralq = (object2 = sprahha.spr_u2504__u21C7_/* $VF was: spr┄⇇ */()) instanceof spralq ? (spralq)object2 : null;
         if (spralq == null) {
            spr_u201D_.spr_u257A__u00AC_/* $VF was: spr╺¬ */(object, null);
            return null;
         }

         Object object3;
         sprahha = (object3 = spralq.spr_u2447__u00A9_/* $VF was: spr⑇© */(s)) instanceof sprahha ? (sprahha)object3 : null;
         if (sprahha != null) {
            Object object4;
            sprujha sprujha = (object4 = sprahha.spr_u2504__u21C7_/* $VF was: spr┄⇇ */()) instanceof sprujha ? (sprujha)object4 : null;
            if (sprujha != null) {
               return sprujha;
            }

            spralq.spr_u257A__u00AC_/* $VF was: spr╺¬ */(s, null);
         }

         return null;
      }
   }
}
