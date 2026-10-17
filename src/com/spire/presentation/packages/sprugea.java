package com.spire.presentation.packages;

public enum sprugea {
   spr_u00AC_(3),
   spr_u2020_(3),
   spr_u201D_(3),
   spr_uFEFF__u2014_(3),
   spr_uFE3B_(3),
   spr_u00AE_(4),
   spr_u2122_(3),
   spr_u2019_(3),
   spr_u2026_(1),
   spr_u2022_(3),
   spr_u203C_(3),
   spr_u00B6_(3),
   spr_u2021_(3),
   spr_u203B_(2, sprgida.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016\u0010h\u0001")),
   spr_uFE34_(3, sprgida.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017\u0010h\u0001")),
   spr_u2042_(4, sprgida.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010\u0010h\u0001")),
   spr_u2018_(5, sprgida.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011\u0010h\u0001")),
   spr_u201C_(6, sprgida.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012\u0010h\u0001")),
   spr_u00A7_(7, sprgida.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013\u0010h\u0001")),
   spr_u232C_(8, sprgida.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001c\u0010h\u0001")),
   spr_u2023_(9, sprgida.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001d\u0010h\u0001")),
   spr_u2046_(10, sprgida.spr_u2156__u201C_/* $VF was: spr⅖“ */("e\u0010h\u0001")),
   spr_u232D_(11, sprgida.spr_u2156__u201C_/* $VF was: spr⅖“ */("f\u0010h\u0001")),
   spr_u222E_(12, sprgida.spr_u2156__u201C_/* $VF was: spr⅖“ */("g\u0010h\u0001")),
   spr_uFE3C_(13, sprgida.spr_u2156__u201C_/* $VF was: spr⅖“ */("`\u0010h\u0001")),
   spr_u224B_(14, sprgida.spr_u2156__u201C_/* $VF was: spr⅖“ */("a\u0010h\u0001")),
   spr_u2031_(15, sprgida.spr_u2156__u201C_/* $VF was: spr⅖“ */("b\u0010h\u0001"));

   private final String spr_u2030_;
   public final int spr_u2013_;

   static {
      sprugea[] asprugea = new sprugea[27];
      boolean flag = true;
      asprugea[0] = spr_u00AC_;
      asprugea[1] = spr_u2020_;
      asprugea[2] = spr_u201D_;
      asprugea[3] = spr_uFEFF__u2014_;
      asprugea[4] = spr_uFE3B_;
      asprugea[5] = spr_u00AE_;
      asprugea[6] = spr_u2122_;
      asprugea[7] = spr_u2019_;
      asprugea[8] = spr_u2026_;
      asprugea[9] = spr_u2022_;
      asprugea[10] = spr_u203C_;
      asprugea[11] = spr_u00B6_;
      asprugea[12] = spr_u2021_;
      asprugea[13] = spr_u203B_;
      asprugea[14] = spr_uFE34_;
      asprugea[15] = spr_u2042_;
      asprugea[16] = spr_u2018_;
      asprugea[17] = spr_u201C_;
      asprugea[18] = spr_u00A7_;
      asprugea[19] = spr_u232C_;
      asprugea[20] = spr_u2023_;
      asprugea[21] = spr_u2046_;
      asprugea[22] = spr_u232D_;
      asprugea[23] = spr_u222E_;
      asprugea[24] = spr_uFE3C_;
      asprugea[25] = spr_u224B_;
      asprugea[26] = spr_u2031_;
   }

   @Override
   public String toString() {
      return this.spr_u2030_ != null ? this.spr_u2030_ : super.toString();
   }

   private sprugea(int arg2, String arg3) {
      this.spr_u2013_ = arg2;
      this.spr_u2030_ = arg3;
   }

   private sprugea(int arg2) {
      this(arg2, (String)null);
   }
}
