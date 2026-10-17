package com.spire.presentation.packages;

import java.io.IOException;

public class spruum extends sprxpm {
   public spruum(sprndm sprndm) {
      super(sprndm);
   }

   public spruum(int i, sprqqe sprqqe) {
      super(i, sprqqe);
   }

   public static spruum spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm sprnvm, boolean i) {
      if (sprnvm != null) {
         if (i) {
            return spr_u2531__u201C_/* $VF was: spr┱“ */(sprnvm.spr_u2525__u2502_/* $VF was: spr┥│ */());
         } else {
            throw new IllegalArgumentException(sprxky.spr_u2156__u201C_/* $VF was: spr⅖“ */("{ph1bd|e/sj1ji\u007f}frfe"));
         }
      } else {
         return null;
      }
   }

   public static spruum spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object == null || object instanceof spruum) {
         return (spruum)object;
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
               throw new IllegalArgumentException(
                  sprdtaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("o\u001fP\u0010J\u0018BQC\u001fE\u001eB\u0018H\u0016\u0006\u0018HQi>d2C\u0003R")
               );
            }

            object1 = object;
         } else {
            object1 = object;
         }

         if (object1 instanceof sprszm) {
            return new spruum(sprndm.spr_u2531__u201C_/* $VF was: spr┱“ */(object));
         } else if (object instanceof sprnvm) {
            sprnvm sprnvm = com.spire.presentation.packages.sprnvm.spr_u233E__u224B_/* $VF was: spr⌾≋ */(object, 128);
            return new spruum(sprnvm.spr_u2502__uFEFF__u2014_/* $VF was: spr│﻿— */(), sprnvm.spr_u2525__u2502_/* $VF was: spr┥│ */());
         } else {
            throw new IllegalArgumentException(
               new StringBuilder().insert(0, sprxky.spr_u2156__u201C_/* $VF was: spr⅖“ */("F\u007fypcxk1`setle51")).append(object.getClass().getName()).toString()
            );
         }
      }
   }

   public spruum(sprkim sprkim) {
      super(1, sprkim);
   }
}
