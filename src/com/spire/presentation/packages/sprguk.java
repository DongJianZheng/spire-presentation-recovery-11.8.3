package com.spire.presentation.packages;

public final class sprguk implements sprut {
   private byte[] spr_u2026_;
   private byte[] spr_u203C_;
   private int spr_u201D_;
   private byte[] spr_u2031_;

   public sprguk(byte[] abyte, byte[] abyte1, byte[] abyte2, int i) {
      if (abyte == null) {
         throw new IllegalArgumentException(
            sprnjj.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "2S875S\u0001\u0016\u0002\u0006\u001a\u0001\u0016\u0000S8\u001aS[\u0012S\u0000\u0016\u0016\u0017ZS\u0012\u0000S\u001a\u001d\u0003\u0006\u0007"
            )
         );
      }

      this.spr_u2031_ = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(abyte);
      byte[] abyte4;
      if (abyte1 == null) {
         abyte4 = abyte2;
         byte[] abyte5 = new byte[0];
         boolean flag1 = true;
         this.spr_u2026_ = abyte5;
      } else {
         this.spr_u2026_ = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(abyte1);
         abyte4 = abyte2;
      }

      int j;
      if (abyte4 == null) {
         j = i;
         byte[] abyte3 = new byte[0];
         boolean flag = true;
         this.spr_u203C_ = abyte3;
      } else {
         this.spr_u203C_ = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(abyte2);
         j = i;
      }

      if (j != 8 && i != 16 && i != 24 && i != 32) {
         throw new IllegalArgumentException(sprywe.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001f<=>'1s65y06&7'<!y 1<,?=s;6ykusheuskgy<+sja"));
      }

      this.spr_u201D_ = i;
   }

   public byte[] spr_u253D__uFE34_/* $VF was: spr┽︴ */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u203C_);
   }

   public int spr_u2557__uFE3C_/* $VF was: spr╗︼ */() {
      return this.spr_u201D_;
   }

   public byte[] spr_u2580__uFE3C_/* $VF was: spr▀︼ */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u203C_);
   }

   public sprguk(byte[] abyte, byte[] abyte1, int i) {
      this(abyte, null, abyte1, i);
   }

   public byte[] spr_u2535__uFE3B_/* $VF was: spr┵︻ */() {
      return this.spr_u2031_;
   }

   public byte[] spr_u215D__uFE3C_/* $VF was: spr⅝︼ */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u2026_);
   }
}
