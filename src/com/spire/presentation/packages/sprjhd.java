package com.spire.presentation.packages;

public final class sprjhd implements sprel {
   private byte[] spr_u2026_;
   private byte[] spr_u203C_;
   private byte[] spr_u201D_;
   private int spr_u2031_;

   public sprjhd(byte[] abyte, byte[] abyte1, int i) {
      this(abyte, null, abyte1, i);
   }

   public sprjhd(byte[] abyte, byte[] abyte1, byte[] abyte2, int i) {
      if (abyte == null) {
         throw new IllegalArgumentException(
            sprzcf.spr_u2156__u201C_/* $VF was: spr⅖“ */(" \u0013*w'\u0013\u0013V\u0010F\bA\u0004@Ax\b\u0013IRA@\u0004V\u0005\u001aAR\u0012\u0013\b]\u0011F\u0015")
         );
      }

      this.spr_u2026_ = sprzra.spr_u2592__u201D_/* $VF was: spr▒” */(abyte);
      byte[] abyte4;
      if (abyte1 == null) {
         abyte4 = abyte2;
         byte[] abyte5 = new byte[0];
         boolean flag1 = true;
         this.spr_u201D_ = abyte5;
      } else {
         this.spr_u201D_ = sprzra.spr_u2592__u201D_/* $VF was: spr▒” */(abyte1);
         abyte4 = abyte2;
      }

      int j;
      if (abyte4 == null) {
         j = i;
         byte[] abyte3 = new byte[0];
         boolean flag = true;
         this.spr_u203C_ = abyte3;
      } else {
         this.spr_u203C_ = sprzra.spr_u2592__u201D_/* $VF was: spr▒” */(abyte2);
         j = i;
      }

      if (j != 8 && i != 16 && i != 24 && i != 32) {
         throw new IllegalArgumentException(
            sprpwp.spr_u2156__u201C_/* $VF was: spr⅖“ */("}*_(E'\u0011 WoR D!E*CoB'^:]+\u0011-To\tc\u0011~\u0007c\u0011}\u0005o^=\u0011|\u0003")
         );
      }

      this.spr_u2031_ = i;
   }

   public byte[] spr_u215D__uFE3C_/* $VF was: spr⅝︼ */() {
      return sprzra.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u201D_);
   }

   public byte[] spr_u2535__uFE3B_/* $VF was: spr┵︻ */() {
      return this.spr_u2026_;
   }

   public byte[] spr_u253D__uFE34_/* $VF was: spr┽︴ */() {
      return sprzra.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u203C_);
   }

   public byte[] spr_u2580__uFE3C_/* $VF was: spr▀︼ */() {
      return sprzra.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u203C_);
   }

   public int spr_u2557__uFE3C_/* $VF was: spr╗︼ */() {
      return this.spr_u2031_;
   }
}
