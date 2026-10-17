package com.spire.presentation.packages;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.security.AccessController;

public class sprzdh extends sprqqe {
   private final byte[] spr_u2031_;

   public static com.spire.presentation.packages.sprzdh spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprzdh);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprzdh)(null);
         } else {
            com.spire.presentation.packages.sprzdh recoveredValue3 = new com.spire.presentation.packages.sprzdh((com.spire.presentation.packages.sproug)((com.spire.presentation.packages.sproug.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprzdh)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprzdh recoveredValue4 = (com.spire.presentation.packages.sprzdh)(arg0);
         return (com.spire.presentation.packages.sprzdh)(recoveredValue4);
      }
   }

   public static <T> T spr_u2030__u232E_(java.lang.Class<T> arg0, com.spire.presentation.packages.sprvlh arg1, com.spire.presentation.packages.sprzdh arg2) {
      com.spire.presentation.packages.sprqih recoveredValue1 = new com.spire.presentation.packages.sprqih((com.spire.presentation.packages.sprzdh)(arg2), (com.spire.presentation.packages.sprvlh)(arg1), (java.lang.Class)(arg0));
      java.lang.Object recoveredValue2 = java.security.AccessController.doPrivileged((java.security.PrivilegedAction)(recoveredValue1));
      return (T)((java.lang.Object)(recoveredValue2));
   }

   public InputStream spr_u2530__uFEFF__u2014_/* $VF was: spr┰﻿— */() {
      return new ByteArrayInputStream(this.spr_u2031_);
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      return new sprfvg(this.spr_u2031_);
   }

   

   public byte[] spr_uFE34__uFEFF__u2014_/* $VF was: spr︴﻿— */() {
      return this.spr_u2031_;
   }

   public static byte[] spr_u232E__u232D_(com.spire.presentation.packages.sprzdh arg0) {
      byte[] recoveredValue0 = arg0.spr_u2031_;
      return recoveredValue0;
   }


   public sprzdh(byte[] arg0) {
      super();
      byte[] recoveredValue0 = com.spire.presentation.packages.sproze.spr_u2592__u201D_((byte[])(arg0));
      this.spr_u2031_ = recoveredValue0;
      return;
   }

   private sprzdh(com.spire.presentation.packages.sproug arg0) {
      byte[] recoveredValue0 = ((com.spire.presentation.packages.sproug)(arg0)).spr_u222D__u21C6_();
      this((byte[])(recoveredValue0));
      return;
   }
}
