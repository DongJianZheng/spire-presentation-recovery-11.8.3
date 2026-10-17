package com.spire.presentation.packages;

public class sprtnr extends sprbnr {
   private sprtyo<String, sprphja> spr_u00A7_;
   private sprphja spr_u2046_;
   private float spr_u2122_;
   private float spr_u2021_;
   private sprgeja spr_u2022_;
   private float spr_u00AE_;
   private sprhhp spr_u00A9_;
   private String spr_u2019_;
   private sprtyo<Integer, Float> spr_u00B6_;
   private sprmqja spr_u201C_;
   private float[] spr_u2018_;
   private float spr_u2020_;
   private float spr_u2026_ = 0.0F;
   private int spr_u203C_;
   private float spr_u201D_;
   private String spr_u2031_;

   public void spr_u232B__u2509_/* $VF was: spr⌫┉ */(sprphja sprphja) {
      this.spr_u2046_ = sprphja;
   }

   public void spr_u250D__u00A9_/* $VF was: spr┍© */(float f) {
      this.spr_u2026_ = f;
   }

   public float spr_u2535__u00AC_/* $VF was: spr┵¬ */() {
      return this.spr_u2026_;
   }

   public float spr_u2518__u2541_/* $VF was: spr┘╁ */(boolean i) {
      if (i) {
         int k = 0;
         this.spr_u00AE_ = 0.0F;

         for (int a = 0; k < this.spr_u2031_.length(); k = a) {
            float f = this.spr_u00AE_;
            Float f1 = this.spr_u00B6_.spr_u2447__u00A9_/* $VF was: spr⑇© */(a);
            a++;
            this.spr_u00AE_ = f + f1;
         }

         if (this.spr_u2018_ != null) {
            this.spr_u00AE_ = this.spr_u00AE_ + this.spr_u2018_[0];
         }
      }

      return this.spr_u00AE_;
   }

   public void spr_u2583__u00B6_/* $VF was: spr▃¶ */(sprgeja sprgeja) {
      this.spr_u2022_ = sprgeja;
   }

   public float spr_u250C__u00B6_/* $VF was: spr┌¶ */() {
      return this.spr_u201D_;
   }

   public void spr_u252F__u2541_/* $VF was: spr┯╁ */(sprtyo<String, sprphja> sprtyo) {
      this.spr_u00A7_ = sprtyo;
   }

   public void spr_u215E__u00A7_/* $VF was: spr⅞§ */(sprhhp sprhhp) {
      this.spr_u00A9_ = sprhhp;
   }

   public sprphja spr_u252F__u2013_/* $VF was: spr┯– */() {
      return this.spr_u2046_;
   }

   public sprmqja spr_u224C__u00B6_/* $VF was: spr≌¶ */() {
      return this.spr_u201C_;
   }

   public sprgeja spr_u2500__u00A9_/* $VF was: spr─© */() {
      return this.spr_u2022_;
   }

   public float spr_u2247__u2541_/* $VF was: spr≇╁ */() {
      return this.spr_u2122_;
   }

   public sprtyo<Integer, Float> spr_u232C__u2509_/* $VF was: spr⌬┉ */() {
      return this.spr_u00B6_;
   }

   public void spr_u2511__u00A7_/* $VF was: spr┑§ */(String s) {
      this.spr_u2031_ = s;
   }

   public void spr_u251A__u2541_/* $VF was: spr┚╁ */(float[] afloat) {
      this.spr_u2018_ = afloat;
   }

   public void spr_u2243__u2513_/* $VF was: spr≃┓ */(int i) {
      this.spr_u203C_ = i;
   }

   public String spr_u2523__u00AC_/* $VF was: spr┣¬ */() {
      return this.spr_u2031_;
   }

   public float spr_u252E__u2540_/* $VF was: spr┮╀ */() {
      return this.spr_u2021_;
   }

   public void spr_u257B__u2540_/* $VF was: spr╻╀ */(float f) {
      this.spr_u201D_ = f;
   }

   public float spr_u3004__u2013_/* $VF was: spr〄– */() {
      return this.spr_u2020_;
   }

   public void spr_u2553__u250E_/* $VF was: spr╓┎ */(String s) {
      this.spr_u2019_ = s;
   }

   public float[] spr_u2517__u252E_/* $VF was: spr┗┮ */() {
      return this.spr_u2018_;
   }

   public void spr_u2586__u2540_/* $VF was: spr▆╀ */(float f) {
      this.spr_u2020_ = f;
   }

   public String spr_u215A__u00A9_/* $VF was: spr⅚© */() {
      return this.spr_u2019_;
   }

   public sprtnr() {
      this.spr_u2046_ = sprphja.spr_u2031_;
      this.spr_u2031_ = "";
      this.spr_u203C_ = 0;
      this.spr_u2020_ = 0.0F;
      this.spr_u2019_ = "";
      this.spr_u201C_ = sprmqja.spr_u2031_;
      this.spr_u2022_ = new sprgeja();
      this.spr_u2018_ = null;
      this.spr_u00A7_ = new sprtyo<>();
      this.spr_u00A9_ = null;
      this.spr_u00AE_ = 0.0F;
      this.spr_u00B6_ = new sprtyo<>();
      this.spr_u201D_ = 0.0F;
   }

   public sprtyo<String, sprphja> spr_u257A__u2540_/* $VF was: spr╺╀ */() {
      return this.spr_u00A7_;
   }

   public void spr_u2533__u2540_/* $VF was: spr┳╀ */(sprtyo<Integer, Float> sprtyo) {
      this.spr_u00B6_ = sprtyo;
   }

   public sprhhp spr_u250B__u00AC_/* $VF was: spr┋¬ */() {
      return this.spr_u00A9_;
   }

   public void spr_u25A9__u00A7_/* $VF was: spr▩§ */(sprmqja sprmqja) {
      this.spr_u201C_ = sprmqja;
   }

   public void spr_u246B__u2541_/* $VF was: spr⑫╁ */(float f) {
      this.spr_u2021_ = f;
   }

   public void spr_u2545__u2541_/* $VF was: spr╅╁ */(float f) {
      this.spr_u2122_ = f;
   }

   public int spr_u2156__u00AE_/* $VF was: spr⅖® */() {
      return this.spr_u203C_;
   }
}
