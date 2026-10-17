package com.spire.presentation.packages;

import java.util.Enumeration;
import java.util.Vector;

public class spracb {
   public static sprhxa[] spr_u2584__u2046_/* $VF was: spr▄⁆ */(sprhxa[] asprhxa) {
      if (asprhxa == null) {
         return null;
      }

      sprhxa[] asprhxa2 = new sprhxa[asprhxa.length];
      boolean flag = true;
      sprhxa[] asprhxa1 = asprhxa2;
      System.arraycopy(asprhxa, 0, asprhxa1, 0, asprhxa.length);
      return asprhxa1;
   }

   public static sprjcb[] spr_u322F__u20E0__u2020_/* $VF was: spr㈯⃠† */(sprjcb[] asprjcb) {
      if (asprjcb == null) {
         return null;
      }

      sprjcb[] asprjcb2 = new sprjcb[asprjcb.length];
      boolean flag = true;
      sprjcb[] asprjcb1 = asprjcb2;
      System.arraycopy(asprjcb, 0, asprjcb1, 0, asprjcb.length);
      return asprjcb1;
   }

   public static Vector[][] spr_u2521__u2046_/* $VF was: spr┡⁆ */(Vector[][] avector) {
      if (avector == null) {
         return (Vector[][])null;
      }

      Vector[][] avector3 = new Vector[avector.length][];
      boolean flag = true;
      Vector[][] avector1 = avector3;

      int i;
      for (int j = i = 0; j != avector.length; j = i) {
         int k = i;
         Vector[] avector2 = spr_u254B__u2046_/* $VF was: spr╋⁆ */(avector[i]);
         i++;
         avector1[k] = avector2;
      }

      return avector1;
   }

   public static sprtdb[] spr_u215D__u2046_/* $VF was: spr⅝⁆ */(sprtdb[] asprtdb) {
      if (asprtdb == null) {
         return null;
      }

      sprtdb[] asprtdb2 = new sprtdb[asprtdb.length];
      boolean flag = true;
      sprtdb[] asprtdb1 = asprtdb2;
      System.arraycopy(asprtdb, 0, asprtdb1, 0, asprtdb.length);
      return asprtdb1;
   }

   public static spridb[] spr_u232B__u2046_/* $VF was: spr⌫⁆ */(spridb[] aspridb) {
      if (aspridb == null) {
         return null;
      }

      spridb[] aspridb2 = new spridb[aspridb.length];
      boolean flag = true;
      spridb[] aspridb1 = aspridb2;
      System.arraycopy(aspridb, 0, aspridb1, 0, aspridb.length);
      return aspridb1;
   }

   public static byte[][][] spr_u2440__u2021_/* $VF was: spr⑀‡ */(byte[][][] abyte) {
      if (abyte == null) {
         return (byte[][][])null;
      }

      byte[][][] abyte3 = new byte[abyte.length][][];
      boolean flag = true;
      byte[][][] abyte1 = abyte3;

      int i;
      for (int j = i = 0; j != abyte.length; j = i) {
         int k = i;
         byte[][] abyte2 = spr_u2522__u201D_/* $VF was: spr┢” */(abyte[i]);
         i++;
         abyte1[k] = abyte2;
      }

      return abyte1;
   }

   public static sprhxa[][] spr_u224B__u2042_/* $VF was: spr≋⁂ */(sprhxa[][] asprhxa) {
      if (asprhxa == null) {
         return (sprhxa[][])null;
      }

      sprhxa[][] asprhxa3 = new sprhxa[asprhxa.length][];
      boolean flag = true;
      sprhxa[][] asprhxa1 = asprhxa3;

      int i;
      for (int j = i = 0; j != asprhxa.length; j = i) {
         int k = i;
         sprhxa[] asprhxa2 = spr_u2584__u2046_/* $VF was: spr▄⁆ */(asprhxa[i]);
         i++;
         asprhxa1[k] = asprhxa2;
      }

      return asprhxa1;
   }

   public static byte[][] spr_u2522__u201D_/* $VF was: spr┢” */(byte[][] abyte) {
      if (abyte == null) {
         return (byte[][])null;
      }

      byte[][] abyte3 = new byte[abyte.length][];
      boolean flag = true;
      byte[][] abyte1 = abyte3;

      int i;
      for (int j = i = 0; j != abyte.length; j = i) {
         int k = i;
         byte[] abyte2 = sprzra.spr_u2592__u201D_/* $VF was: spr▒” */(abyte[i]);
         i++;
         abyte1[k] = abyte2;
      }

      return abyte1;
   }

   public static Vector[] spr_u254B__u2046_/* $VF was: spr╋⁆ */(Vector[] avector) {
      if (avector == null) {
         return null;
      }

      Vector[] avector2 = new Vector[avector.length];
      boolean flag = true;
      Vector[] avector1 = avector2;

      int i;
      for (int j = i = 0; j != avector.length; j = ++i) {
         avector1[i] = new Vector();
         Enumeration enumeration;
         Enumeration enumeration1 = enumeration = avector[i].elements();

         while (enumeration1.hasMoreElements()) {
            Vector vector = avector1[i];
            enumeration1 = enumeration;
            vector.addElement(enumeration.nextElement());
         }
      }

      return avector1;
   }
}
