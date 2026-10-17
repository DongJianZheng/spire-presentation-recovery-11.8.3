package com.spire.presentation.packages;

public enum sprvok {
   spr_u203C_(0),
   spr_u2020_(1),
   spr_u2026_(2),
   spr_u201D_(3);

   private final int spr_u2018_;

   public int spr_u2524__u2440_/* $VF was: spr┤⑀ */() {
      return this.spr_u2018_;
   }

   public static sprvok spr_u2328__u2444_/* $VF was: spr⌨⑄ */(int i) {
      sprvok[] asprvok;
      int j = (asprvok = values()).length;

      int k;
      for (int l = k = 0; l < j; l = ++k) {
         sprvok sprvok;
         if ((sprvok = asprvok[k]).spr_u2018_ == i) {
            return sprvok;
         }
      }

      throw new IllegalArgumentException(
         new StringBuilder().insert(0, sprzbp.spr_u2156__u201C_/* $VF was: spr⅖“ */("xjFjBsC$OhBf\rpTtH$")).append(Integer.toHexString(i)).toString()
      );
   }

   static {
      sprvok[] asprvok = new sprvok[4];
      boolean flag = true;
      asprvok[0] = spr_u203C_;
      asprvok[1] = spr_u2020_;
      asprvok[2] = spr_u2026_;
      asprvok[3] = spr_u201D_;
   }

   private sprvok(int arg2) {
      this.spr_u2018_ = arg2;
   }
}
