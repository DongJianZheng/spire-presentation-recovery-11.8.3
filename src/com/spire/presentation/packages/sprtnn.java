package com.spire.presentation.packages;

@sprtea
public abstract class sprtnn extends sprajn {
   private float[] spr_u203C_;
   private float[] spr_u201D_;
   private sprfmp[] spr_u2031_;

   public float[] spr_u2500__u250B_/* $VF was: spr─┋ */() {
      return this.spr_u201D_;
   }

   public sprtnn(int i) {
      super(i);
   }

   public void spr_u2103__u250A_/* $VF was: spr℃┊ */(float[] afloat) {
      this.spr_u201D_ = afloat;
   }

   public void spr_u233A__u250A_/* $VF was: spr⌺┊ */(sprfmp[] asprfmp) {
      this.spr_u2031_ = asprfmp;
   }

   public void spr_u2509__u250A_/* $VF was: spr┉┊ */(float[] afloat) {
      this.spr_u203C_ = afloat;
   }

   @Override
   public void spr_u2328__u250A_/* $VF was: spr⌨┊ */(sprtt sprtt) {
      int i;
      for (int j = i = 0; j < this.spr_u2031_.length; j = i) {
         sprfmp sprfmpx = this.spr_u2031_[i];
         sprfmp sprfmpx__local34_17 = this.spr_u2031_[i];
         i++;
         sprfmpx__local34_17.spr_u2532__u2509_/* $VF was: spr┲┉ */(sprtt.spr_u2502__u00AC_/* $VF was: spr│¬ */(sprfmpx__local34_17.spr_u224C__u00B6_/* $VF was: spr≌¶ */()));
      }
   }

   public sprfmp[] spr_u2026__u250B_/* $VF was: spr…┋ */() {
      return this.spr_u2031_;
   }

   public float[] spr_u2440__u250B_/* $VF was: spr⑀┋ */() {
      return this.spr_u203C_;
   }
}
