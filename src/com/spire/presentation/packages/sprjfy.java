package com.spire.presentation.packages;

public class sprjfy extends sprppx {
   public static final int spr_u2018_ = 4023;
   private byte spr_u2020_;
   private byte spr_u2026_;
   private byte spr_u203C_;
   private byte spr_u201D_;
   private String spr_u2031_;

   @Override
   public void spr_u2590__u2584_/* $VF was: spr▐▄ */(sprujo sprujo) throws Exception {
      this.spr_u224C__u2589_/* $VF was: spr≌▉ */("");
      char[] a = new sprfkha().spr_u2449__u215C_/* $VF was: spr⑉⅜ */(sprujo.spr_u2046__u2514_/* $VF was: spr⁆└ */(64));
      this.spr_u224C__u2589_/* $VF was: spr≌▉ */(new String(a));
      int ax = this.spr_u25A2__u2588_/* $VF was: spr▢█ */().indexOf(0);
      this.spr_u224C__u2589_/* $VF was: spr≌▉ */(this.spr_u25A2__u2588_/* $VF was: spr▢█ */().substring(0, 0 + ax));
      this.spr_u203B__u2589_/* $VF was: spr※▉ */(sprujo.spr_u2501__u00A9_/* $VF was: spr━© */());
      this.spr_u2527__u2589_/* $VF was: spr┧▉ */(sprujo.spr_u2501__u00A9_/* $VF was: spr━© */());
      this.spr_u00B6__u2589_/* $VF was: spr¶▉ */(sprujo.spr_u2501__u00A9_/* $VF was: spr━© */());
      this.spr_u201D__u2589_/* $VF was: spr”▉ */(sprujo.spr_u2501__u00A9_/* $VF was: spr━© */());
   }

   public void spr_u2527__u2589_/* $VF was: spr┧▉ */(byte i) {
      this.spr_u2026_ = (byte)i;
   }

   public byte spr_u3027__u2506_/* $VF was: spr〧┆ */() {
      return this.spr_u203C_;
   }

   public byte spr_u232D__u2589_/* $VF was: spr⌭▉ */() {
      return this.spr_u2026_;
   }

   public void spr_u00B6__u2589_/* $VF was: spr¶▉ */(byte i) {
      this.spr_u203C_ = (byte)i;
   }

   @Override
   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      return 68;
   }

   public String spr_u25A2__u2588_/* $VF was: spr▢█ */() {
      return this.spr_u2031_;
   }

   public void spr_u224C__u2589_/* $VF was: spr≌▉ */(String s) {
      this.spr_u2031_ = s;
   }

   public void spr_u2515__u2584_/* $VF was: spr┕▄ */() {
      this.spr_u224C__u2589_/* $VF was: spr≌▉ */("Arial");
      this.spr_u203B__u2589_/* $VF was: spr※▉ */((byte)0);
      this.spr_u2527__u2589_/* $VF was: spr┧▉ */((byte)0);
      this.spr_u00B6__u2589_/* $VF was: spr¶▉ */((byte)4);
      this.spr_u201D__u2589_/* $VF was: spr”▉ */((byte)0);
   }

   public void spr_u203B__u2589_/* $VF was: spr※▉ */(byte i) {
      this.spr_u2020_ = (byte)i;
   }

   public void spr_u2547__u2589_/* $VF was: spr╇▉ */(byte i) {
      this.spr_u201D__u2589_/* $VF was: spr”▉ */((byte)(this.spr_u2554__u2589_/* $VF was: spr╔▉ */() & 15));
      this.spr_u201D__u2589_/* $VF was: spr”▉ */((byte)(this.spr_u2554__u2589_/* $VF was: spr╔▉ */() | i));
   }

   public sprjfy() {
      this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2585__u06E9_/* $VF was: spr▅۩ */(4023);
   }

   @Override
   public void spr_u232C__u2585_/* $VF was: spr⌬▅ */(sprfgja sprfgja) throws Exception {
      byte[] abyte = new sprfkha().spr_u2544__u215C_/* $VF was: spr╄⅜ */(this.spr_u25A2__u2588_/* $VF was: spr▢█ */().toCharArray());
      byte[] abyte2 = new byte[64];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      System.arraycopy(abyte, 0, abyte1, 0, abyte.length);
      sprfgja.spr_u2551__u2444_/* $VF was: spr║⑄ */(abyte1);
      sprfgja.spr_u00AE__u2503_/* $VF was: spr®┃ */(this.spr_u322F__u20E0__u2588_/* $VF was: spr㈯⃠█ */());
      sprfgja.spr_u00AE__u2503_/* $VF was: spr®┃ */(this.spr_u232D__u2589_/* $VF was: spr⌭▉ */());
      sprfgja.spr_u00AE__u2503_/* $VF was: spr®┃ */(this.spr_u3027__u2506_/* $VF was: spr〧┆ */());
      sprfgja.spr_u00AE__u2503_/* $VF was: spr®┃ */(this.spr_u2554__u2589_/* $VF was: spr╔▉ */());
   }

   public void spr_u201D__u2589_/* $VF was: spr”▉ */(byte i) {
      this.spr_u201D_ = (byte)i;
   }

   public byte spr_u2515__u2519_/* $VF was: spr┕┙ */() {
      return (byte)(this.spr_u2554__u2589_/* $VF was: spr╔▉ */() & 0xFF & 240);
   }

   public void spr_u258B__u2589_/* $VF was: spr▋▉ */(byte i) {
      this.spr_u201D__u2589_/* $VF was: spr”▉ */((byte)(this.spr_u2554__u2589_/* $VF was: spr╔▉ */() & 240));
      this.spr_u201D__u2589_/* $VF was: spr”▉ */((byte)(this.spr_u2554__u2589_/* $VF was: spr╔▉ */() | i));
   }

   public byte spr_u2554__u2589_/* $VF was: spr╔▉ */() {
      return this.spr_u201D_;
   }

   public byte spr_u00A9__u251F_/* $VF was: spr©┟ */() {
      return (byte)(this.spr_u2554__u2589_/* $VF was: spr╔▉ */() & 0xFF & 15);
   }

   public byte spr_u322F__u20E0__u2588_/* $VF was: spr㈯⃠█ */() {
      return this.spr_u2020_;
   }
}
