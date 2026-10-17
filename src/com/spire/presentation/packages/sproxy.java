package com.spire.presentation.packages;

public class sproxy extends sprtwr {
   private byte spr_u00A7_;
   private byte spr_u2046_;
   private long spr_u2122_;
   private byte spr_u2021_;
   private long spr_u2022_;
   private byte spr_u00AE_;
   private byte spr_u00A9_;
   public static final int spr_u2019_ = 4081;
   private byte spr_u00B6_;
   private int spr_u201C_;
   private byte spr_u2018_;
   private long spr_u2020_;
   private short spr_u2026_;
   private int spr_u201D_;
   private byte spr_u2031_;

   public void spr_u2021__u2590_/* $VF was: spr‡▐ */(long i) {
      this.spr_u2122_ = i;
   }

   public byte spr_u3028__u2588_/* $VF was: spr〨█ */() {
      return this.spr_u2046_;
   }

   @Override
   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      return 28;
   }

   public sproxy() {
      super(sprcyaa.spr_uFE34_.spr_u2540_/* $VF was: spr╀ */(), 0);
      this.spr_u2026_ = 4081;
   }

   public int spr_u2511__u2589_/* $VF was: spr┑▉ */() {
      return this.spr_u201D_;
   }

   public void spr_uFE3C__u2590_/* $VF was: spr︼▐ */(byte i) {
      this.spr_u00A9_ = (byte)i;
   }

   @Override
   public void spr_u00AC__u2544_/* $VF was: spr¬╄ */(byte[] abyte, int i, int j) {
      this.spr_u2020_ = sprtxaa.spr_u2013__u25A4_/* $VF was: spr–▤ */(abyte, i);
      this.spr_u2022_ = sprtxaa.spr_u2013__u25A4_/* $VF was: spr–▤ */(abyte, i + 4);
      this.spr_u2122_ = sprtxaa.spr_u2013__u25A4_/* $VF was: spr–▤ */(abyte, i + 8);
      this.spr_u201C_ = sprtxaa.spr_u251C__u25A5_/* $VF was: spr├▥ */(abyte, i + 12);
      this.spr_u2026_ = sprtxaa.spr_u21C6__u25A5_/* $VF was: spr⇆▥ */(abyte, i + 16);
      this.spr_u201D_ = sprtxaa.spr_u2536__u25A4_/* $VF was: spr┶▤ */(abyte, i + 18);
      this.spr_u2018_ = abyte[i + 20];
      this.spr_u00A7_ = abyte[i + 21];
      this.spr_u2021_ = abyte[i + 22];
      this.spr_u00A9_ = abyte[i + 23];
      this.spr_u00B6_ = abyte[i + 24];
      this.spr_u2031_ = abyte[i + 25];
      this.spr_u2046_ = abyte[i + 26];
      this.spr_u00AE_ = abyte[i + 27];
   }

   public byte spr_u257E__u2553_/* $VF was: spr╾╓ */() {
      return this.spr_u00A9_;
   }

   public void spr_u25A6__u2588_/* $VF was: spr▦█ */(byte i) {
      this.spr_u2046_ = (byte)i;
   }

   public void spr_u2519__u2588_/* $VF was: spr┙█ */(int i) {
      this.spr_u201C_ = i;
   }

   public void spr_u257D__u2590_/* $VF was: spr╽▐ */(short i) {
      this.spr_u2026_ = (short)i;
   }

   public void spr_u2543__u2588_/* $VF was: spr╃█ */(byte i) {
      this.spr_u2031_ = (byte)i;
   }

   public byte spr_u2536__u2588_/* $VF was: spr┶█ */() {
      return this.spr_u00AE_;
   }

   public void spr_u2539__u2588_/* $VF was: spr┹█ */(long i) {
      this.spr_u2022_ = i;
   }

   public byte spr_u2103__u258F_/* $VF was: spr℃▏ */() {
      return this.spr_u00A7_;
   }

   public void spr_u2528__u2590_/* $VF was: spr┨▐ */(byte i) {
      this.spr_u00A7_ = (byte)i;
   }

   public void spr_u253A__u2588_/* $VF was: spr┺█ */(int i) {
      this.spr_u201D_ = i & 65535;
   }

   public byte spr_u2592__u258F_/* $VF was: spr▒▏ */() {
      return this.spr_u2021_;
   }

   @Override
   public int spr_u2449__u2543_/* $VF was: spr⑉╃ */(int i, byte[] abyte) {
      sprtxaa.spr_u2540__u25A5_/* $VF was: spr╀▥ */(abyte, 0 + i, this.spr_u2020_ & 4294967295L);
      sprtxaa.spr_u2540__u25A5_/* $VF was: spr╀▥ */(abyte, 4 + i, this.spr_u2022_ & 4294967295L);
      sprtxaa.spr_u2540__u25A5_/* $VF was: spr╀▥ */(abyte, 8 + i, this.spr_u2122_ & 4294967295L);
      sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte, 12 + i, this.spr_u201C_);
      sprtxaa.spr_u233E__u25A5_/* $VF was: spr⌾▥ */(abyte, 16 + i, this.spr_u2026_);
      sprtxaa.spr_u2031__u25A4_/* $VF was: spr‱▤ */(abyte, 18 + i, this.spr_u201D_);
      abyte[20 + i] = this.spr_u2018_;
      abyte[21 + i] = this.spr_u00A7_;
      abyte[22 + i] = this.spr_u2021_;
      abyte[23 + i] = this.spr_u00A9_;
      abyte[24 + i] = this.spr_u00B6_;
      abyte[25 + i] = this.spr_u2031_;
      abyte[26 + i] = this.spr_u2046_;
      abyte[27 + i] = this.spr_u00AE_;
      return this.spr_u222B__u2518_/* $VF was: spr∫┘ */();
   }

   public byte spr_u2545__u2589_/* $VF was: spr╅▉ */() {
      return this.spr_u2018_;
   }

   public void spr_u2585__u2590_/* $VF was: spr▅▐ */(long i) {
      this.spr_u2020_ = i;
   }

   public short spr_u00AE__u2590_/* $VF was: spr®▐ */() {
      return this.spr_u2026_;
   }

   public long spr_u2518__u2590_/* $VF was: spr┘▐ */() {
      return this.spr_u2122_;
   }

   public int spr_u25A5__u2587_/* $VF was: spr▥▇ */() {
      return this.spr_u201C_;
   }

   public sproxy(Object object, int i, int j, int k, byte[] abyte) throws Exception {
      super(object, i, j, k, abyte);
   }

   public void spr_u2593__u258F_/* $VF was: spr▓▏ */(byte i) {
      this.spr_u2018_ = (byte)i;
   }

   public long spr_u2551__u2589_/* $VF was: spr║▉ */() {
      return this.spr_u2020_;
   }

   public void spr_u2583__u258F_/* $VF was: spr▃▏ */(byte i) {
      this.spr_u00B6_ = (byte)i;
   }

   public byte spr_u257E__u258F_/* $VF was: spr╾▏ */() {
      return this.spr_u00B6_;
   }

   public void spr_u2515__u2588_/* $VF was: spr┕█ */(byte i) {
      this.spr_u00AE_ = (byte)i;
   }

   public long spr_u2528__u21C7_/* $VF was: spr┨⇇ */() {
      return this.spr_u2022_;
   }

   public byte spr_u2504__u2589_/* $VF was: spr┄▉ */() {
      return this.spr_u2031_;
   }

   public void spr_u2557__u258F_/* $VF was: spr╗▏ */(byte i) {
      this.spr_u2021_ = (byte)i;
   }

   @Override
   public int spr_u2339__u2543_/* $VF was: spr⌹╃ */() {
      return 4081;
   }
}
