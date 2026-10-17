package com.spire.presentation.packages;

public class sprzmy extends sprtwr {
   private int spr_u2019_;
   private long spr_u00B6_;
   private short spr_u201C_;
   private byte[] spr_u2018_;
   private int spr_u2020_;
   private long spr_u203C_;
   public static final int spr_u201D_ = 1007;

   public boolean spr_u2547__u258F_/* $VF was: spr╇▏ */() {
      return (this.spr_u2020_ & 1) == 1;
   }

   public void spr_u2581__u258F_/* $VF was: spr▁▏ */(boolean i) {
      if (i) {
         this.spr_u2020_ |= 1;
      } else {
         this.spr_u2020_ &= -2;
      }
   }

   public sprzmy(Object object, int i, int j, int k, byte[] abyte) throws Exception {
      super(object, i, j, k, abyte);
   }

   public void spr_u253F__u2590_/* $VF was: spr┿▐ */(boolean i) {
      if (i) {
         this.spr_u2020_ |= 2;
      } else {
         this.spr_u2020_ &= -3;
      }
   }

   public void spr_u21A1__u2590_/* $VF was: spr↡▐ */(int i, int j) {
      this.spr_u2018_[i] = (byte)j;
   }

   public sprfsaa spr_u2122__u258F_/* $VF was: spr™▏ */() {
      return sprfsaa.spr_u2534__u3180_/* $VF was: spr┴ㆀ */(this.spr_u2019_);
   }

   public boolean spr_u2554__u258F_/* $VF was: spr╔▏ */() {
      return (this.spr_u2020_ & 2) == 2;
   }

   public sprzmy() {
      super(sprcyaa.spr_uFE34_.spr_u2540_/* $VF was: spr╀ */(), 0);
      this.spr_u2026_ = 1007;
   }

   public long spr_uFE34__u2590_/* $VF was: spr︴▐ */() {
      return this.spr_u00B6_;
   }

   public int spr_u2556__u258F_/* $VF was: spr╖▏ */(int i) {
      return this.spr_u2018_[i] & 0xFF;
   }

   public void spr_u00A7__u2590_/* $VF was: spr§▐ */(long i) {
      this.spr_u203C_ = i;
   }

   public long spr_u2543__u258F_/* $VF was: spr╃▏ */() {
      return this.spr_u203C_ & 4294967295L;
   }

   public boolean spr_u2521__u2590_/* $VF was: spr┡▐ */() {
      return (this.spr_u2020_ & 4) == 4;
   }

   @Override
   public int spr_u2339__u2543_/* $VF was: spr⌹╃ */() {
      return 1007;
   }

   @Override
   public void spr_u00AC__u2544_/* $VF was: spr¬╄ */(byte[] abyte, int i, int j) {
      this.spr_u2019_ = sprtxaa.spr_u251C__u25A5_/* $VF was: spr├▥ */(abyte, i);
      if (this.spr_u2018_ == null) {
         byte[] abyte1 = new byte[8];
         boolean flag = true;
         this.spr_u2018_ = abyte1;
      }

      this.spr_u2018_[0] = abyte[i + 4];
      this.spr_u2018_[1] = abyte[i + 5];
      this.spr_u2018_[2] = abyte[i + 6];
      this.spr_u2018_[3] = abyte[i + 7];
      this.spr_u2018_[4] = abyte[i + 8];
      this.spr_u2018_[5] = abyte[i + 9];
      this.spr_u2018_[6] = abyte[i + 10];
      this.spr_u2018_[7] = abyte[i + 11];
      this.spr_u203C_ = sprtxaa.spr_u251C__u25A5_/* $VF was: spr├▥ */(abyte, i + 12);
      this.spr_u00B6_ = sprtxaa.spr_u251C__u25A5_/* $VF was: spr├▥ */(abyte, i + 16);
      this.spr_u2020_ = sprtxaa.spr_u2536__u25A4_/* $VF was: spr┶▤ */(abyte, i + 20) & 65535;
      this.spr_u201C_ = sprtxaa.spr_u21C6__u25A5_/* $VF was: spr⇆▥ */(abyte, i + 22);
   }

   @Override
   public int spr_u2449__u2543_/* $VF was: spr⑉╃ */(int i, byte[] abyte) {
      sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte, 0 + i, this.spr_u2019_);
      abyte[4 + i] = this.spr_u2018_[0];
      abyte[5 + i] = this.spr_u2018_[1];
      abyte[6 + i] = this.spr_u2018_[2];
      abyte[7 + i] = this.spr_u2018_[3];
      abyte[8 + i] = this.spr_u2018_[4];
      abyte[9 + i] = this.spr_u2018_[5];
      abyte[10 + i] = this.spr_u2018_[6];
      abyte[11 + i] = this.spr_u2018_[7];
      sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte, 12 + i, (int)(this.spr_u203C_ & 4294967295L));
      sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte, 16 + i, (int)(this.spr_u00B6_ & 4294967295L));
      sprtxaa.spr_u2031__u25A4_/* $VF was: spr‱▤ */(abyte, 20 + i, this.spr_u2020_);
      sprtxaa.spr_u233E__u25A5_/* $VF was: spr⌾▥ */(abyte, 22 + i, this.spr_u201C_);
      return this.spr_u222B__u2518_/* $VF was: spr∫┘ */();
   }

   public void spr_u201D__u2590_/* $VF was: spr”▐ */(boolean i) {
      if (i) {
         this.spr_u2020_ |= 4;
      } else {
         this.spr_u2020_ &= -5;
      }
   }

   public void spr_u2582__u258F_/* $VF was: spr▂▏ */(long i) {
      this.spr_u00B6_ = i;
   }

   @Override
   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      return 24;
   }

   public void spr_u253E__u2590_/* $VF was: spr┾▐ */(int i) {
      this.spr_u2019_ = i;
   }
}
