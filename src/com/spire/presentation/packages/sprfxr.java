package com.spire.presentation.packages;

public enum sprfxr {
   spr_u2018_(sprquo.spr_u2156__u201C_/* $VF was: spr⅖“ */("w[VFJH"), 0),
   spr_u203C_(sprquo.spr_u2156__u201C_/* $VF was: spr⅖“ */("jZIMA]"), 1),
   spr_u2031_("Color", 2);

   private String spr_u2020_;
   private int spr_u201D_;

   private sprfxr(String value, int code) {
      this.spr_u2020_ = value;
      this.spr_u201D_ = code;
   }

   public static sprfxr spr_u2446__u2544_/* $VF was: spr⑆╄ */(long i) {
      sprfxr[] asprfxr = values();

      int a;
      for (int k = a = 0; k < asprfxr.length; k = ++a) {
         if (i == asprfxr[a].spr_u2540_/* $VF was: spr╀ */()) {
            return asprfxr[a];
         }
      }

      throw new sprdmia(sprquo.spr_u2156__u201C_/* $VF was: spr⅖“ */("j@\u0004GEYA\u000fPGM\\\u0004\\]BF@H@CVpVTJ"));
   }

   static {
      sprfxr[] asprfxr = new sprfxr[3];
      boolean flag = true;
      asprfxr[0] = spr_u2018_;
      asprfxr[1] = spr_u203C_;
      asprfxr[2] = spr_u2031_;
   }

   public int spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u201D_;
   }
}
