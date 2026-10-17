package com.spire.presentation.packages;

public abstract class sprtwr {
   public short spr_u00A9_;
   public Object spr_u2019_;
   public boolean spr_u00B6_;
   public byte[] spr_u201C_;
   public int spr_u2018_;
   private int spr_u2020_;
   public int spr_u2026_;
   public short spr_u203C_;
   public sprwsy spr_u201D_;
   public int spr_u2031_ = 0;

   public void spr_u252A__u2508_(int value) { this.spr_u2031_ = value; }

   public int spr_u2031__u2013_/* $VF was: spr‱– */() throws Exception {
      return this.spr_u222B__u2518_/* $VF was: spr∫┘ */();
   }

   public sprtwr() {
      this.spr_u201C_ = null;
      this.spr_u2018_ = 0;
      this.spr_u201D_ = new sprwsy();
   }

   public abstract int spr_u2339__u2543_/* $VF was: spr⌹╃ */();

   public void spr_u251E__u2543_/* $VF was: spr┞╃ */(int i) {
      this.spr_u2020_ = i;
   }

   public short spr_u2591__u2543_/* $VF was: spr░╃ */() {
      return this.spr_u00A9_;
   }

   public byte spr_u2583_/* $VF was: spr▃ */() {
      return (byte)this.spr_u201D_.spr_u2583_/* $VF was: spr▃ */();
   }

   public void spr_u253B__u2543_/* $VF was: spr┻╃ */() {
   }

   public void spr_u250A__u2544_/* $VF was: spr┊╄ */(boolean i) {
      this.spr_u00B6_ = (boolean)i;
   }

   public abstract int spr_u222B__u2518_/* $VF was: spr∫┘ */() throws Exception;

   public void spr_u232B__u2543_/* $VF was: spr⌫╃ */(sprsaa sprsaa) {
   }

   public void spr_u25A9__u2543_/* $VF was: spr▩╃ */(short i) {
      this.spr_u203C_ = (short)i;
   }

   public boolean spr_u250F__u2543_/* $VF was: spr┏╃ */() {
      return this.spr_u00B6_;
   }

   public int spr_u2521__u2543_/* $VF was: spr┡╃ */() {
      return this.spr_u2020_;
   }

   public short spr_u201D_/* $VF was: spr” */() {
      return this.spr_u203C_;
   }

   public abstract void spr_u00AC__u2544_/* $VF was: spr¬╄ */(byte[] abyte, int i, int j) throws Exception;

   public short spr_u232C__u2527_/* $VF was: spr⌬┧ */() {
      return this.spr_u00B6_ ? (short)(this.spr_u00A9_ << 4 | 15) : (short)(this.spr_u00A9_ << 4 | this.spr_u203C_ & 15);
   }

   public abstract int spr_u2449__u2543_/* $VF was: spr⑉╃ */(int i, byte[] abyte) throws Exception;

   public sprtwr(Object object, int i, int j, int k, byte[] abyte) throws Exception {
      this.spr_u201C_ = null;
      this.spr_u2018_ = 0;
      this.spr_u201D_ = new sprwsy();
      this.spr_u2026_ = i;
      this.spr_u2019_ = object;
      this.spr_u253B__u2543_/* $VF was: spr┻╃ */();
      this.spr_u00AC__u2544_/* $VF was: spr¬╄ */(abyte, j, k);
   }

   public void spr_u244A__u2544_/* $VF was: spr⑊╄ */(short i) {
      this.spr_u00B6_ = (i & 15) == 15;
      sprtwr sprtwr;
      if (this.spr_u00B6_) {
         sprtwr = this;
         this.spr_u203C_ = 0;
      } else {
         sprtwr = this;
         this.spr_u203C_ = (short)(i & 15);
      }

      sprtwr.spr_u00A9_ = (short)(i >> 4);
   }

   public sprxky spr_u2530__u2122_/* $VF was: spr┰™ */() {
      return this.spr_u201D_;
   }

   public void spr_u232C__u2544_/* $VF was: spr⌬╄ */(short i) {
      this.spr_u00A9_ = (short)i;
   }

   public sprtwr(int i, int j) {
      this.spr_u201C_ = null;
      this.spr_u2018_ = 0;
      this.spr_u201D_ = new sprwsy();
   }
}
