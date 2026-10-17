package com.spire.presentation.packages;

import java.lang.reflect.Constructor;
import javax.crypto.BadPaddingException;

public class sprnob implements sprjc {
   private sprpj spr_u201D_;
   private static final Constructor spr_u2031_;

   @Override
   public sprff spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */() {
      return this.spr_u201D_.spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */();
   }

   static {
      Class oclass;
      if ((oclass = sprntb.spr_u2339__u2022_/* $VF was: spr⌹• */(sprbjo.spr_u2156__u201C_/* $VF was: spr⅖“ */("UsIsG<\\`FbK}\u0011SzS{P^vksXWGqZbK{P|"))) != null) {
         spr_u2031_ = spr_u2587__u2022_/* $VF was: spr▇• */(oclass);
      } else {
         spr_u2031_ = null;
      }
   }

   @Override
   public int spr_u2538__uFEFF__u2014_/* $VF was: spr┸﻿— */(int i) {
      return this.spr_u201D_.spr_u2538__uFEFF__u2014_/* $VF was: spr┸﻿— */(i);
   }

   @Override
   public int spr_u257E_/* $VF was: spr╾ */(byte[] abyte, int i) throws IllegalStateException, BadPaddingException {
      try {
         return this.spr_u201D_.spr_u257E_/* $VF was: spr╾ */(abyte, i);
      } catch (sprpjd sprpjd) {
         sprpjd sprpjdx = sprpjd;
         if (spr_u2031_ != null) {
            BadPaddingException badpaddingexception = null;

            BadPaddingException badpaddingexception1;
            label22: {
               try {
                  Constructor constructor = spr_u2031_;
                  Object[] aobject = new Object[1];
                  boolean flag = true;
                  aobject[0] = sprpjdx.getMessage();
                  badpaddingexception = (BadPaddingException)constructor.newInstance(aobject);
               } catch (Exception exception) {
                  badpaddingexception1 = badpaddingexception;
                  break label22;
               }

               badpaddingexception1 = badpaddingexception;
            }

            if (badpaddingexception1 != null) {
               throw badpaddingexception;
            }
         }

         throw new BadPaddingException(sprpjd.getMessage());
      }
   }

   @Override
   public int spr_u00A9__uFEFF__u2014_/* $VF was: spr©﻿— */(byte i, byte[] abyte, int j) throws sprjkd {
      return this.spr_u201D_.spr_u00A9__uFEFF__u2014_/* $VF was: spr©﻿— */((byte)i, abyte, j);
   }

   @Override
   public void spr_uFE3C__uFEFF__u2014_/* $VF was: spr︼﻿— */(byte[] abyte, int i, int j) {
      this.spr_u201D_.spr_u233B__uFEFF__u2014_/* $VF was: spr⌻﻿— */(abyte, i, j);
   }

   public sprnob(sprpj sprpj) {
      this.spr_u201D_ = sprpj;
   }

   @Override
   public boolean spr_u253D__uFEFF__u2014_/* $VF was: spr┽﻿— */() {
      return false;
   }

   @Override
   public void spr_u2510_/* $VF was: spr┐ */(boolean i, sprt sprt) throws IllegalArgumentException {
      this.spr_u201D_.spr_u2510_/* $VF was: spr┐ */((boolean)i, sprt);
   }

   @Override
   public int spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(byte[] abyte, int i, int j, byte[] abyte1, int k) throws sprjkd {
      return this.spr_u201D_.spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(abyte, i, j, abyte1, k);
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return this.spr_u201D_.spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */().spr_u2589_/* $VF was: spr▉ */();
   }

   @Override
   public int spr_u2584__uFEFF__u2014_/* $VF was: spr▄﻿— */(int i) {
      return this.spr_u201D_.spr_u2584__uFEFF__u2014_/* $VF was: spr▄﻿— */(i);
   }

   private static java.lang.reflect.Constructor spr_u2587__u2022_(java.lang.Class arg0) {
      try {
         java.lang.Class[] recoveredValue0 = new java.lang.Class[1];
         java.lang.Class recoveredValue1 = java.lang.String.class;
         ((java.lang.Object[])(recoveredValue0))[0] = recoveredValue1;
         java.lang.reflect.Constructor recoveredValue2 = ((java.lang.Class)(arg0)).getConstructor((java.lang.Class[])(recoveredValue0));
         return (java.lang.reflect.Constructor)(recoveredValue2);
      } catch (java.lang.Exception recoveredValue3) {
         return (java.lang.reflect.Constructor)(null);
      }
   }
}
