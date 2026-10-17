package com.spire.presentation.packages;

import java.io.IOException;

public abstract class sprian extends sprxgf implements sprml {
   public final byte[] spr_u203C_;
   public static final sprqbn spr_u201D_ = new sprgxm(sprian.class, 28);
   private static final char[] spr_u2031_;

   public final byte[] spr_u222D__u21C6_/* $VF was: spr∭⇆ */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u203C_);
   }

   public static sprian spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object != null && !(object instanceof sprian)) {
         sprxgf sprxgf;
         if (object instanceof sprco && (sprxgf = ((sprco)object).spr_u201C_/* $VF was: spr“ */()) instanceof sprian) {
            return (sprian)sprxgf;
         }

         if (object instanceof byte[]) {
            try {
               return (sprian)spr_u201D_.spr_u25D1__u2019_/* $VF was: spr◑’ */((byte[])object);
            } catch (Exception exception) {
               throw new IllegalArgumentException(
                  new StringBuilder()
                     .insert(0, sprtza.spr_u2156__u201C_/* $VF was: spr⅖“ */("u8s9t?~103b$\u007f$01u\"Y8c\"q8s3*v"))
                     .append(exception.toString())
                     .toString()
               );
            }
         } else {
            throw new IllegalArgumentException(
               new StringBuilder()
                  .insert(
                     0,
                     sprebz.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                        "\u0010]\u0015T\u001eP\u0015\u0011\u0016S\u0013T\u001aEYX\u0017\u0011\u001eT\rx\u0017B\rP\u0017R\u001c\u000bY"
                     )
                  )
                  .append(object.getClass().getName())
                  .toString()
            );
         }
      } else {
         return (sprian)object;
      }
   }

   @Override
   public final void spr_u25A2__u222D_/* $VF was: spr▢∭ */(sproen sproen, boolean i) throws IOException {
      sproen.spr_u2510__u2502_/* $VF was: spr┐│ */((boolean)i, 28, this.spr_u203C_);
   }

   static {
      char[] achar = new char[16];
      boolean flag = true;
      achar[0] = '0';
      achar[1] = '1';
      achar[2] = '2';
      achar[3] = '3';
      achar[4] = '4';
      achar[5] = '5';
      achar[6] = '6';
      achar[7] = '7';
      achar[8] = '8';
      achar[9] = '9';
      achar[10] = 'A';
      achar[11] = 'B';
      achar[12] = 'C';
      achar[13] = 'D';
      achar[14] = 'E';
      achar[15] = 'F';
      spr_u2031_ = achar;
   }

   public static sprian spr_u2557__u222D_/* $VF was: spr╗∭ */(byte[] abyte) {
      return new sprizm(abyte, false);
   }

   @Override
   public final boolean spr_u25CD__u222D_/* $VF was: spr◍∭ */() {
      return false;
   }

   @Override
   public final boolean spr_u2528__u222D_/* $VF was: spr┨∭ */(sprxgf sprxgf) {
      if (!(sprxgf instanceof sprian)) {
         return false;
      }

      sprian sprian = (sprian)sprxgf;
      return sproze.spr_u2520__u201D_/* $VF was: spr┠” */(this.spr_u203C_, sprian.spr_u203C_);
   }

   public sprian(byte[] abyte, boolean i) {
      this.spr_u203C_ = i ? sproze.spr_u2592__u201D_/* $VF was: spr▒” */(abyte) : abyte;
   }

   @Override
   public String toString() {
      return this.spr_u2327_/* $VF was: spr⌧ */();
   }

   @Override
   public final String spr_u2327_/* $VF was: spr⌧ */() {
      int i = this.spr_u203C_.length;
      StringBuffer stringbuffer;
      (stringbuffer = new StringBuffer(3 + 2 * (sproen.spr_u215F__u2501_/* $VF was: spr⅟━ */(i) + i))).append(sprtza.spr_u2156__u201C_/* $VF was: spr⅖“ */("u!\u0015"));
      spr_u2521__u2502_/* $VF was: spr┡│ */(stringbuffer, i);
      int j = 0;

      for (int k = j; k < i; k = j) {
         spr_u3020__u2502_/* $VF was: spr〠│ */(stringbuffer, this.spr_u203C_[j++]);
      }

      return stringbuffer.toString();
   }

   public static sprian spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm sprnvm, boolean i) {
      return (sprian)spr_u201D_.spr_u253E__u2502_/* $VF was: spr┾│ */(sprnvm, (boolean)i);
   }

   @Override
   public final int hashCode() {
      return sproze.spr_u06E9__u2021_/* $VF was: spr۩‡ */(this.spr_u203C_);
   }

   @Override
   public final int spr_u2578__u222E_/* $VF was: spr╸∮ */(boolean i) {
      return sproen.spr_u25A4__u2502_/* $VF was: spr▤│ */((boolean)i, this.spr_u203C_.length);
   }

   private static void spr_u3020__u2502_(java.lang.StringBuffer arg0, int arg1) {
      char[] recoveredValue0 = com.spire.presentation.packages.sprian.spr_u2031_;
      int recoveredValue1 = (arg1 >>> 4);
      int recoveredValue2 = (recoveredValue1 & 15);
      char recoveredValue3 = recoveredValue0[recoveredValue2];
      java.lang.StringBuffer recoveredValue4 = ((java.lang.StringBuffer)(arg0)).append((char)(recoveredValue3));
      char[] recoveredValue5 = com.spire.presentation.packages.sprian.spr_u2031_;
      int recoveredValue6 = (arg1 & 15);
      char recoveredValue7 = recoveredValue5[recoveredValue6];
      java.lang.StringBuffer recoveredValue8 = ((java.lang.StringBuffer)(arg0)).append((char)(recoveredValue7));
      return;
   }

   private static void spr_u2521__u2502_(java.lang.StringBuffer arg0, int arg1) {
      if (arg1 >= 128) {
         byte[] recoveredValue0 = new byte[5];
         byte[] recoveredValue1 = recoveredValue0;
         int recoveredValue2 = 5;
         int recoveredValue3 = (int)(arg1);
         int recoveredValue4 = (int)(recoveredValue2);
         looprecoveredValue5: while (true) {
            int recoveredValue6 = recoveredValue4 + (-1);
            byte recoveredValue7 = (byte)(recoveredValue3);
            recoveredValue1[recoveredValue6] = recoveredValue7;
            int recoveredValue8 = (recoveredValue3 >>> 8);
            int recoveredValue9 = recoveredValue8;
            if (recoveredValue8 != 0) {
               int recoveredValue10 = (int)(recoveredValue9);
               int recoveredValue11 = (int)(recoveredValue6);
               recoveredValue3 = recoveredValue10;
               recoveredValue4 = recoveredValue11;
               continue looprecoveredValue5;
            } else {
               int recoveredValue12 = recoveredValue1.length;
               int recoveredValue13 = recoveredValue6 + (-1);
               int recoveredValue14 = (recoveredValue12 - recoveredValue6);
               int recoveredValue15 = recoveredValue14;
               int recoveredValue16 = (128 | recoveredValue15);
               byte recoveredValue17 = (byte)(recoveredValue16);
               recoveredValue1[recoveredValue13] = recoveredValue17;
               int recoveredValue18 = (int)(recoveredValue13);
               looprecoveredValue19: while (true) {
                  byte recoveredValue20 = recoveredValue1[recoveredValue18];
                  com.spire.presentation.packages.sprian.spr_u3020__u2502_((java.lang.StringBuffer)(arg0), (int)(recoveredValue20));
                  int recoveredValue21 = recoveredValue18 + (1);
                  int recoveredValue22 = recoveredValue1.length;
                  if (recoveredValue21 < recoveredValue22) {
                     int recoveredValue23 = (int)(recoveredValue21);
                     recoveredValue18 = recoveredValue23;
                     continue looprecoveredValue19;
                  } else {
                     return;
                  }
               }
            }
         }
      } else {
         com.spire.presentation.packages.sprian.spr_u3020__u2502_((java.lang.StringBuffer)(arg0), (int)(arg1));
         return;
      }
   }
}
