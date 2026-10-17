package com.spire.presentation.packages;

@sprtea
public class sprpip extends sprajn {
   private byte[] spr_u2020_;
   private sprwbp[] spr_u2026_;
   private sprgeja spr_u203C_;
   private float spr_u201D_ = -Float.MAX_VALUE;
   private boolean spr_u2031_;

   public void spr_uFE3B__u2509_/* $VF was: spr︻┉ */(byte[] abyte) {
      this.spr_u2020_ = abyte;
   }

   public boolean spr_u215A__u2527_/* $VF was: spr⅚┧ */() {
      return this.spr_u2031_;
   }

   @Override
   public void spr_u2328__u250A_/* $VF was: spr⌨┊ */(sprtt sprtt) {
      this.spr_u2020_ = sprtt.spr_u2512__u00A9_/* $VF was: spr┒© */(this.spr_u2020_);
   }

   public sprpip(byte[] abyte, boolean i) {
      this(abyte);
      this.spr_u2031_ = (boolean)i;
   }

   public float spr_u2542__u2527_/* $VF was: spr╂┧ */() {
      return this.spr_u201D_;
   }

   public sprwbp[] spr_u2500__u2527_/* $VF was: spr─┧ */() {
      return this.spr_u2026_;
   }

   public sprgeja spr_u2122__u2520_/* $VF was: spr™┠ */() {
      return this.spr_u203C_;
   }

   public void spr_u222B__u2520_/* $VF was: spr∫┠ */(sprwbp[] asprwbp) {
      this.spr_u2026_ = asprwbp;
   }

   public void spr_u2514__u2520_/* $VF was: spr└┠ */(sprgeja sprgeja) {
      this.spr_u203C_ = sprgeja;
   }

   public void spr_u2046__u2520_/* $VF was: spr⁆┠ */(float f) {
      this.spr_u201D_ = f;
   }

   public byte[] spr_u2013__u2508_/* $VF was: spr–┈ */() {
      return this.spr_u2020_;
   }

   public sprpip(byte[] abyte) {
      this(abyte, 0);
   }

   public sprpip(byte[] abyte, int i) {
      super(2);
      this.spr_u203C_ = sprgeja.spr_u2031_;
      this.spr_uFE3B__u2509_/* $VF was: spr︻┉ */(abyte);
      this.spr_u2523__u250B_/* $VF was: spr┣┋ */(new sprqgp());
      this.spr_u252A__u250A_/* $VF was: spr┪┊ */(i);
   }
}
