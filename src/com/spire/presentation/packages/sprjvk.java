package com.spire.presentation.packages;

public class sprjvk extends sprgvk {
   private static final byte[] spr_u2020_;
   private static final byte[] spr_u2026_;
   private static final byte[] spr_u203C_;
   private static final byte[] spr_u201D_;
   private byte[] spr_u2031_;

   @Override
   public sprhx spr_u2030__uFEFF__u2014_/* $VF was: spr‰﻿— */() {
      return new sprjvk(this);
   }

   public sprjvk() {
      this.spr_u2031_ = spr_u201D_;
   }

   @Override
   public int spr_u2500__u2447_/* $VF was: spr─⑇ */() {
      return 625;
   }

   static {
      byte[] abyte = new byte[16];
      boolean flag = true;
      abyte[0] = 34;
      abyte[1] = 47;
      abyte[2] = 36;
      abyte[3] = 42;
      abyte[4] = 109;
      abyte[5] = 64;
      abyte[6] = 64;
      abyte[7] = 64;
      abyte[8] = 64;
      abyte[9] = 64;
      abyte[10] = 64;
      abyte[11] = 64;
      abyte[12] = 64;
      abyte[13] = 82;
      abyte[14] = 16;
      abyte[15] = 48;
      spr_u201D_ = abyte;
      abyte = new byte[16];
      flag = true;
      abyte[0] = 34;
      abyte[1] = 47;
      abyte[2] = 37;
      abyte[3] = 42;
      abyte[4] = 109;
      abyte[5] = 64;
      abyte[6] = 64;
      abyte[7] = 64;
      abyte[8] = 64;
      abyte[9] = 64;
      abyte[10] = 64;
      abyte[11] = 64;
      abyte[12] = 64;
      abyte[13] = 82;
      abyte[14] = 16;
      abyte[15] = 48;
      spr_u203C_ = abyte;
      abyte = new byte[16];
      flag = true;
      abyte[0] = 35;
      abyte[1] = 47;
      abyte[2] = 36;
      abyte[3] = 42;
      abyte[4] = 109;
      abyte[5] = 64;
      abyte[6] = 64;
      abyte[7] = 64;
      abyte[8] = 64;
      abyte[9] = 64;
      abyte[10] = 64;
      abyte[11] = 64;
      abyte[12] = 64;
      abyte[13] = 82;
      abyte[14] = 16;
      abyte[15] = 48;
      spr_u2020_ = abyte;
      abyte = new byte[16];
      flag = true;
      abyte[0] = 35;
      abyte[1] = 47;
      abyte[2] = 37;
      abyte[3] = 42;
      abyte[4] = 109;
      abyte[5] = 64;
      abyte[6] = 64;
      abyte[7] = 64;
      abyte[8] = 64;
      abyte[9] = 64;
      abyte[10] = 64;
      abyte[11] = 64;
      abyte[12] = 64;
      abyte[13] = 82;
      abyte[14] = 16;
      abyte[15] = 48;
      spr_u2026_ = abyte;
   }

   @Override
   public void spr_u224C__u00AC_/* $VF was: spr≌¬ */(sprhx sprhx) {
      sprjvk sprjvk = (sprjvk)sprhx;
      super.spr_u224C__u00AC_/* $VF was: spr≌¬ */(sprhx);
      this.spr_u2031_ = sprjvk.spr_u2031_;
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return spryeo.spr_u2156__u201C_/* $VF was: spr⅖“ */("|\u0001EY\u0014A\u0010");
   }

   @Override
   public void spr_u2159__u2447_/* $VF was: spr⅙⑇ */(int[] aint, byte[] abyte, byte[] abyte1) {
      if (abyte == null || abyte.length != 32) {
         throw new IllegalArgumentException(sprrica.spr_u2156__u201C_/* $VF was: spr⅖“ */("c}I8[}M;\u0002n\u0010}@$V8Q}K.\u00023G8F8F"));
      }

      if (abyte1 != null && abyte1.length == 25) {
         aint[0] = spr_u222D__u2447_/* $VF was: spr∭⑇ */(abyte[0], this.spr_u2031_[0], abyte[21], abyte[16]);
         aint[1] = spr_u222D__u2447_/* $VF was: spr∭⑇ */(abyte[1], this.spr_u2031_[1], abyte[22], abyte[17]);
         aint[2] = spr_u222D__u2447_/* $VF was: spr∭⑇ */(abyte[2], this.spr_u2031_[2], abyte[23], abyte[18]);
         aint[3] = spr_u222D__u2447_/* $VF was: spr∭⑇ */(abyte[3], this.spr_u2031_[3], abyte[24], abyte[19]);
         aint[4] = spr_u222D__u2447_/* $VF was: spr∭⑇ */(abyte[4], this.spr_u2031_[4], abyte[25], abyte[20]);
         aint[5] = spr_u222D__u2447_/* $VF was: spr∭⑇ */(abyte1[0], (byte)(this.spr_u2031_[5] | abyte1[17] & 63), abyte[5], abyte[26]);
         aint[6] = spr_u222D__u2447_/* $VF was: spr∭⑇ */(abyte1[1], (byte)(this.spr_u2031_[6] | abyte1[18] & 63), abyte[6], abyte[27]);
         aint[7] = spr_u222D__u2447_/* $VF was: spr∭⑇ */(abyte1[10], (byte)(this.spr_u2031_[7] | abyte1[19] & 63), abyte[7], abyte1[2]);
         aint[8] = spr_u222D__u2447_/* $VF was: spr∭⑇ */(abyte[8], (byte)(this.spr_u2031_[8] | abyte1[20] & 63), abyte1[3], abyte1[11]);
         aint[9] = spr_u222D__u2447_/* $VF was: spr∭⑇ */(abyte[9], (byte)(this.spr_u2031_[9] | abyte1[21] & 63), abyte1[12], abyte1[4]);
         aint[10] = spr_u222D__u2447_/* $VF was: spr∭⑇ */(abyte1[5], (byte)(this.spr_u2031_[10] | abyte1[22] & 63), abyte[10], abyte[28]);
         aint[11] = spr_u222D__u2447_/* $VF was: spr∭⑇ */(abyte[11], (byte)(this.spr_u2031_[11] | abyte1[23] & 63), abyte1[6], abyte1[13]);
         aint[12] = spr_u222D__u2447_/* $VF was: spr∭⑇ */(abyte[12], (byte)(this.spr_u2031_[12] | abyte1[24] & 63), abyte1[7], abyte1[14]);
         aint[13] = spr_u222D__u2447_/* $VF was: spr∭⑇ */(abyte[13], this.spr_u2031_[13], abyte1[15], abyte1[8]);
         aint[14] = spr_u222D__u2447_/* $VF was: spr∭⑇ */(abyte[14], (byte)(this.spr_u2031_[14] | abyte[31] >>> 4 & 15), abyte1[16], abyte1[9]);
         aint[15] = spr_u222D__u2447_/* $VF was: spr∭⑇ */(abyte[15], (byte)(this.spr_u2031_[15] | abyte[31] & 15), abyte[30], abyte[29]);
      } else {
         throw new IllegalArgumentException(
            spryeo.spr_u2156__u201C_/* $VF was: spr⅖“ */("g\u001a\u0006=pTI\u0012\u0006F\u0013TD\rR\u0011UTO\u0007\u0006\u001aC\u0011B\u0011B")
         );
      }
   }

   public sprjvk(sprjvk sprjvk) {
      super(sprjvk);
   }

   public sprjvk(int i) {
      switch (i) {
         case 32:

            this.spr_u2031_ = spr_u203C_;
            return;
         case 64:
            this.spr_u2031_ = spr_u2020_;
            return;
         case 128:
            this.spr_u2031_ = spr_u2026_;
            return;
         default:
            throw new IllegalArgumentException(
               new StringBuilder().insert(0, sprrica.spr_u2156__u201C_/* $VF was: spr⅖“ */("\bL.W-R2P)G9\u00021G3E)Jg\u0002")).append(i).toString()
            );
      }
   }

   private static int spr_u222D__u2447_(byte arg0, byte arg1, byte arg2, byte arg3) {
      return (arg0 & 255) << 23 | (arg1 & 255) << 16 | (arg2 & 255) << 8 | arg3 & 255;
   }
}
