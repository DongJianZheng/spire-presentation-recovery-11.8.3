package com.spire.presentation.packages;

import java.lang.reflect.Constructor;
import javax.crypto.BadPaddingException;

public class sprafi implements sprto {
   private spriw spr_u201D_;
   private static final Constructor spr_u2031_;

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return this.spr_u201D_ instanceof sprzu ? ((sprzu)this.spr_u201D_).spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */().spr_u2589_/* $VF was: spr▉ */() : this.spr_u201D_.spr_u2589_/* $VF was: spr▉ */();
   }

   @Override
   public int spr_u00A9__uFEFF__u2014_/* $VF was: spr©﻿— */(byte i, byte[] abyte, int j) throws sprddl {
      return this.spr_u201D_.spr_u00A9__uFEFF__u2014_/* $VF was: spr©﻿— */((byte)i, abyte, j);
   }

   @Override
   public int spr_u257E_/* $VF was: spr╾ */(byte[] abyte, int i) throws IllegalStateException, BadPaddingException {
      try {
         return this.spr_u201D_.spr_u257E_/* $VF was: spr╾ */(abyte, i);
      } catch (sprull sprull) {
         sprull sprullx = sprull;
         if (spr_u2031_ != null) {
            BadPaddingException badpaddingexception = null;

            BadPaddingException badpaddingexception1;
            label22: {
               try {
                  Constructor constructor = spr_u2031_;
                  Object[] aobject = new Object[1];
                  boolean flag = true;
                  aobject[0] = sprullx.getMessage();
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

         throw new BadPaddingException(sprull.getMessage());
      }
   }

   @Override
   public sprmr spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */() {
      return this.spr_u201D_ instanceof sprzu ? ((sprzu)this.spr_u201D_).spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */() : null;
   }

   @Override
   public void spr_uFE3C__uFEFF__u2014_/* $VF was: spr︼﻿— */(byte[] abyte, int i, int j) {
      this.spr_u201D_.spr_u233B__uFEFF__u2014_/* $VF was: spr⌻﻿— */(abyte, i, j);
   }

   @Override
   public int spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(byte[] abyte, int i, int j, byte[] abyte1, int k) throws sprddl {
      return this.spr_u201D_.spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(abyte, i, j, abyte1, k);
   }

   @Override
   public int spr_u2538__uFEFF__u2014_/* $VF was: spr┸﻿— */(int i) {
      return this.spr_u201D_.spr_u2538__uFEFF__u2014_/* $VF was: spr┸﻿— */(i);
   }

   public sprafi(spriw spriw) {
      this.spr_u201D_ = spriw;
   }

   static {
      Class oclass;
      if ((
            oclass = spruci.spr_u2023__u222F_/* $VF was: spr‣∯ */(
               spruhi.class, sprmvr.spr_u2156__u201C_/* $VF was: spr⅖“ */("|\u0002`\u0002nMu\u0011o\u0013b\f8\"S\"R!w\u0007B\u0002q&n\u0000s\u0013b\ny\r")
            )
         )
         != null) {
         spr_u2031_ = spr_u2587__u2022_/* $VF was: spr▇• */(oclass);
      } else {
         spr_u2031_ = null;
      }
   }

   @Override
   public int spr_u2584__uFEFF__u2014_/* $VF was: spr▄﻿— */(int i) {
      return this.spr_u201D_.spr_u2584__uFEFF__u2014_/* $VF was: spr▄﻿— */(i);
   }

   @Override
   public void spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(boolean i, sprbj sprbj) throws IllegalArgumentException {
      this.spr_u201D_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */((boolean)i, sprbj);
   }

   @Override
   public boolean spr_u253D__uFEFF__u2014_/* $VF was: spr┽﻿— */() {
      return false;
   }

   public static com.spire.presentation.packages.spriw spr_u2543__u233C_(com.spire.presentation.packages.sprafi arg0) {
      com.spire.presentation.packages.spriw recoveredValue0 = arg0.spr_u201D_;
      return recoveredValue0;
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
