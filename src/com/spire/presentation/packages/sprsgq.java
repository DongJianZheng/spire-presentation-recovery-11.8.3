package com.spire.presentation.packages;

public class sprsgq {
   private static sprsgq spr_u2031_ = new sprsgq();

   public Object[] spr_u201C__u2530_/* $VF was: spr“┰ */(int[] aint) {
      Object[] aobject = null;
      if (aint.length > 0) {
         Object[] aobject1 = new Object[aint.length];
         boolean flag = true;
         aobject = aobject1;

         int a;
         for (int j = a = 0; j <= aint.length - 1; j = a) {
            int k = a;
            Integer integer = aint[a];
            a++;
            aobject[k] = integer;
         }
      }

      return aobject;
   }

   public int[] spr_u2542__u2530_/* $VF was: spr╂┰ */(Object[] aobject) {
      int[] aint = null;
      if (aobject.length > 0) {
         int[] aint1 = new int[aobject.length];
         boolean flag = true;
         aint = aint1;

         int a;
         for (int j = a = 0; j <= aobject.length - 1; j = ++a) {
            if (aobject[a] instanceof sprxos) {
               aint[a] = ((sprxos)aobject[a]).spr_u2540_/* $VF was: spr╀ */();
            } else {
               aint[a] = (Integer)aobject[a];
            }
         }
      }

      return aint;
   }

   public static sprsgq spr_u232C__u2527_/* $VF was: spr⌬┧ */() {
      return spr_u2031_;
   }

   public float[] spr_u252E__u2531_/* $VF was: spr┮┱ */(Object[] aobject) {
      float[] afloat = null;
      if (aobject.length > 0) {
         float[] afloat1 = new float[aobject.length];
         boolean flag = true;
         afloat = afloat1;

         int a;
         for (int j = a = 0; j <= aobject.length - 1; j = a) {
            int k = a;
            float f = (Float)aobject[a];
            a++;
            afloat[k] = f;
         }
      }

      return afloat;
   }

   public double[] spr_u2538__u2531_/* $VF was: spr┸┱ */(Object[] aobject) {
      double[] adouble = null;
      if (aobject.length > 0) {
         double[] adouble1 = new double[aobject.length];
         boolean flag = true;
         adouble = adouble1;

         int a;
         for (int j = a = 0; j <= aobject.length - 1; j = a) {
            int k = a;
            double d0 = (Double)aobject[a];
            a++;
            adouble[k] = d0;
         }
      }

      return adouble;
   }

   public com.spire.presentation.packages.sprvvja[] spr_u2540__u2531_(com.spire.presentation.packages.sprsuja[] arg0) {
      java.lang.Object recoveredValue0 = null;
      com.spire.presentation.packages.sprsuja recoveredValue2 = new com.spire.presentation.packages.sprsuja();
      int recoveredValue3 = arg0.length;
      if (recoveredValue3 <= 0) {
         return (com.spire.presentation.packages.sprvvja[])((com.spire.presentation.packages.sprvvja[])(recoveredValue0));
      } else {
         int recoveredValue4 = arg0.length;
         com.spire.presentation.packages.sprvvja[] recoveredValue5 = new com.spire.presentation.packages.sprvvja[recoveredValue4];
         com.spire.presentation.packages.sprvvja[] recoveredValue6 = recoveredValue5;
         int recoveredValue7 = 0;
         int recoveredValue8 = (int)(recoveredValue7);
         int recoveredValue9 = (int)(0);
         looprecoveredValue10: while (true) {
            int recoveredValue11 = arg0.length;
            int recoveredValue12 = (recoveredValue11 - 1);
            if (recoveredValue9 > recoveredValue12) {
               return (com.spire.presentation.packages.sprvvja[])(recoveredValue6);
            } else {
               com.spire.presentation.packages.sprsuja recoveredValue13 = arg0[recoveredValue8];
               com.spire.presentation.packages.sprvvja recoveredValue14 = (com.spire.presentation.packages.sprvvja)((java.lang.Object)(recoveredValue13));
               int recoveredValue15 = recoveredValue8 + (1);
               ((java.lang.Object[])(recoveredValue6))[recoveredValue8] = recoveredValue14;
               int recoveredValue16 = (int)(recoveredValue15);
               int recoveredValue17 = (int)(recoveredValue15);
               recoveredValue8 = recoveredValue16;
               recoveredValue9 = recoveredValue17;
               continue looprecoveredValue10;
            }
         }
      }
   }

   public byte[] spr_u2582__u2531_/* $VF was: spr▂┱ */(Object[] aobject) {
      byte[] abyte = null;
      if (aobject.length > 0) {
         byte[] abyte1 = new byte[aobject.length];
         byte b0 = 1;
         abyte = abyte1;

         int a;
         for (int j = a = 0; j <= aobject.length - 1; j = a) {
            int k = a;
            b0 = (Byte)aobject[a];
            a++;
            abyte[k] = b0;
         }
      }

      return abyte;
   }
}
