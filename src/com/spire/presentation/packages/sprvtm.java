package com.spire.presentation.packages;

import java.io.IOException;

public class sprvtm extends sprxpm {
   public static sprvtm spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm sprnvm, boolean i) {
      if (sprnvm != null) {
         if (i) {
            return spr_u2531__u201C_/* $VF was: spr┱“ */(sprnvm.spr_u2525__u2502_/* $VF was: spr┥│ */());
         } else {
            throw new IllegalArgumentException(spraqe.spr_u2156__u201C_/* $VF was: spr⅖“ */("}In\bd]z\\)Jl\blPyD`K`\\"));
         }
      } else {
         return null;
      }
   }

   /** @deprecated */
   public sprvtm(sprkim sprkim) {
      super(sprkim);
   }

   public static sprvtm spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object == null || object instanceof sprvtm) {
         return (sprvtm)object;
      }

      if (object instanceof sprxpm) {
         try {
            return spr_u2531__u201C_/* $VF was: spr┱“ */(((sprxpm)object).spr_u2018_/* $VF was: spr‘ */());
         } catch (IOException ioexception) {
            throw new IllegalArgumentException(ioexception.getMessage(), ioexception);
         }
      } else {
         Object object1;
         if (object instanceof byte[]) {
            try {
               object = sprxgf.spr_u25D1__u2019_/* $VF was: spr◑’ */((byte[])object);
            } catch (IOException ioexception1) {
               throw new IllegalArgumentException(sprkyz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002.=!')/`..(//)%'k)%`\b%94\n.%\u0003$.?%%4"));
            }

            object1 = object;
         } else {
            object1 = object;
         }

         if (object1 instanceof sprszm) {
            return new sprvtm(sprndm.spr_u2531__u201C_/* $VF was: spr┱“ */(object));
         } else if (object instanceof sprnvm) {
            sprnvm sprnvm = com.spire.presentation.packages.sprnvm.spr_u233E__u224B_/* $VF was: spr⌾≋ */(object, 128);
            return new sprvtm(sprnvm.spr_u2502__uFEFF__u2014_/* $VF was: spr│﻿— */(), sprnvm.spr_u2525__u2502_/* $VF was: spr┥│ */());
         } else {
            throw new IllegalArgumentException(
               new StringBuilder().insert(0, spraqe.spr_u2156__u201C_/* $VF was: spr⅖“ */("@F\u007fIeAm\bfJcMj\\3\b")).append(object.getClass().getName()).toString()
            );
         }
      }
   }

   public sprvtm(int i, sprqqe sprqqe) {
      super(i, sprqqe);
   }

   public sprvtm(sprndm sprndm) {
      super(sprndm);
   }
}
