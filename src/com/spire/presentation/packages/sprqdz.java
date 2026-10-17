package com.spire.presentation.packages;

public class sprqdz extends sprtwr {
   private String spr_u201C_;
   private byte spr_u2018_;
   private byte spr_u2020_;
   private byte spr_u2026_;
   private byte spr_u203C_;
   public static final int spr_u201D_ = 4023;

   

   public void spr_u258B__u2589_/* $VF was: spr▋▉ */(byte i) {
      this.spr_u203C_ = (byte)(this.spr_u203C_ & 240);
      this.spr_u203C_ |= i;
   }

   @Override
   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      return 68;
   }

   @Override
   public int spr_u2449__u2543_/* $VF was: spr⑉╃ */(int i, byte[] abyte) {
      byte[] a;
      byte[] abyte2 = a = new sprfkha().spr_u2544__u215C_/* $VF was: spr╄⅜ */(this.spr_u201C_.toCharArray());
      sprjgga.spr_u252E__u2242_/* $VF was: spr┮≂ */(abyte, i, 68);
      System.arraycopy(abyte2, 0, abyte, i, a.length);
      abyte[i + 64] = this.spr_u2020_;
      abyte[i + 65] = this.spr_u2026_;
      abyte[i + 66] = this.spr_u2018_;
      abyte[i + 67] = this.spr_u203C_;
      return this.spr_u222B__u2518_/* $VF was: spr∫┘ */();
   }

   public byte spr_u00A9__u251F_/* $VF was: spr©┟ */() {
      return (byte)(this.spr_u203C_ & 0xFF & 15);
   }

   public String spr_u215A__u00A9_/* $VF was: spr⅚© */() {
      return this.spr_u201C_;
   }

   public void spr_u2547__u2589_/* $VF was: spr╇▉ */(byte i) {
      this.spr_u203C_ = (byte)(this.spr_u203C_ & 15);
      this.spr_u203C_ |= i;
   }

   public byte spr_u3027__u2506_/* $VF was: spr〧┆ */() {
      return this.spr_u2018_;
   }

   public void spr_u2538__u2590_/* $VF was: spr┸▐ */(byte i) {
      this.spr_u2020_ = (byte)i;
   }

   public byte spr_u258F__u2513_/* $VF was: spr▏┓ */() {
      return this.spr_u2020_;
   }

   public void spr_u2553__u250E_/* $VF was: spr╓┎ */(String s) {
      this.spr_u201C_ = s;
   }

   @Override
   public int spr_u2339__u2543_/* $VF was: spr⌹╃ */() {
      return 4023;
   }

   @Override
   public void spr_u00AC__u2544_/* $VF was: spr¬╄ */(byte[] abyte, int i, int j) {
      this.spr_u201C_ = "";
      char[] a;
      if ((a = new sprfkha().spr_u25A5__u215B_/* $VF was: spr▥⅛ */(abyte, i, 64)) != null) {
         this.spr_u201C_ = new String(a);
         int ax = this.spr_u201C_.indexOf(0);
         this.spr_u201C_ = this.spr_u201C_.substring(0, 0 + ax);
      }

      this.spr_u2020_ = abyte[i + 64];
      this.spr_u2026_ = abyte[i + 65];
      this.spr_u2018_ = abyte[i + 66];
      this.spr_u203C_ = abyte[i + 67];
   }

   public byte spr_u2515__u2519_/* $VF was: spr┕┙ */() {
      return (byte)(this.spr_u203C_ & 0xFF & 240);
   }

   public void spr_u00B6__u2589_/* $VF was: spr¶▉ */(byte i) {
      this.spr_u2018_ = (byte)i;
   }

   


   public sprqdz(java.lang.Object arg0, int arg1, int arg2, int arg3, byte[] arg4) throws java.lang.Exception {
      super((java.lang.Object)(arg0), (int)(arg1), (int)(arg2), (int)(arg3), (byte[])(arg4));
      return;
   }

   public sprqdz() {
      com.spire.presentation.packages.sprcyaa recoveredValue0 = com.spire.presentation.packages.sprcyaa.spr_uFE34_;
      int recoveredValue1 = ((com.spire.presentation.packages.sprcyaa)(recoveredValue0)).spr_u2540_();
      super((int)(recoveredValue1), (int)(0));
      ((com.spire.presentation.packages.sprtwr)(this)).spr_u2026_ = 4023;
      return;
   }
}
