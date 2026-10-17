package com.spire.presentation.packages;

public class sprqcm extends sprqbm {
   private static final byte[] spr_u201C_;
   private byte[] spr_u2018_;
   private int spr_u2020_;
   private int spr_u2026_;
   private int spr_u203C_;
   public static final int spr_u2031_ = 1;

   public byte[] spr_u257B__u2476_/* $VF was: spr╻⑶ */() {
      return this.spr_u2018_;
   }

   public int spr_u2513__u2018_/* $VF was: spr┓‘ */() {
      return this.spr_u2026_;
   }

   static {
      byte[] abyte = new byte[12];
      boolean flag = true;
      spr_u201C_ = abyte;
   }

   public sprqcm(boolean i, byte[] abyte) {
      super(1, (boolean)i, abyte);
      this.spr_u203C_ = (abyte[1] & 255) << 8 | abyte[0] & 255;
      this.spr_u2026_ = abyte[2] & 255;
      this.spr_u2020_ = abyte[3] & 255;
      byte[] abyte1 = new byte[abyte.length - this.spr_u203C_];
      boolean flag = true;
      this.spr_u2018_ = abyte1;
      System.arraycopy(abyte, this.spr_u203C_, this.spr_u2018_, 0, this.spr_u2018_.length);
   }

   public sprqcm(int i, byte[] abyte) {
      this(spr_u2447__u2476_/* $VF was: spr⑇⑶ */(i, abyte));
   }

   public int spr_u2122__u00AE_/* $VF was: spr™® */() {
      return this.spr_u2020_;
   }

   public sprqcm(byte[] abyte) {
      this(false, abyte);
   }

   private static byte[] spr_u2447__u2476_(int arg0, byte[] arg1) {
      java.io.ByteArrayOutputStream recoveredValue1 = new java.io.ByteArrayOutputStream();
      java.io.ByteArrayOutputStream recoveredValue2 = recoveredValue1;
      tryExitrecoveredValue3: {
try {
         ((java.io.ByteArrayOutputStream)(recoveredValue2)).write((int)(16));
         ((java.io.ByteArrayOutputStream)(recoveredValue2)).write((int)(0));
         ((java.io.ByteArrayOutputStream)(recoveredValue2)).write((int)(1));
         ((java.io.ByteArrayOutputStream)(recoveredValue2)).write((int)(arg0));
         byte[] recoveredValue4 = com.spire.presentation.packages.sprqcm.spr_u201C_;
         ((java.io.ByteArrayOutputStream)(recoveredValue2)).write((byte[])(recoveredValue4));
         ((java.io.ByteArrayOutputStream)(recoveredValue2)).write((byte[])(arg1));
         
         break tryExitrecoveredValue3;
      } catch (java.io.IOException recoveredValue6) {
         java.lang.RuntimeException recoveredValue10 = new java.lang.RuntimeException((java.lang.String)((com.spire.presentation.packages.spryez.spr_u2156__u201C_((java.lang.String)(("aSu_xX4I{\u001dqSwRpX4I{\u001dvD`X4\\fOuD5"))))));
         throw recoveredValue10;
      }
      }
      byte[] recoveredValue11 = ((java.io.ByteArrayOutputStream)(recoveredValue2)).toByteArray();
      return (byte[])(recoveredValue11);
   }
}
