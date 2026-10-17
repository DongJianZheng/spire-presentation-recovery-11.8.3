package com.spire.presentation.packages;

import java.io.IOException;

public abstract class sprfhm extends sprklk implements sprar {
   private final byte[] spr_u2031_;

   @Override
   public void spr_u2504__u2013_/* $VF was: spr┄– */(sprjah sprjah) throws IOException {
      sprjah.write(this.spr_u2031_);
   }

   public sprfhm(int i, byte[] abyte) {
      if (abyte.length != i) {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, spraqy.spr_u2156__u201C_/* $VF was: spr⅖“ */("&W6A#\\0M6]sR6@s\\=Z<]:W4\u0019?\\=^'Qi\u00196A#\\0M6]s"))
               .append(i)
               .append(sprjre.spr_u2156__u201C_/* $VF was: spr⅖“ */("k}2k.lg?,p??"))
               .append(abyte.length)
               .toString()
         );
      }

      byte[] abyte1 = new byte[i];
      boolean flag = true;
      this.spr_u2031_ = abyte1;
      System.arraycopy(abyte, 0, this.spr_u2031_, 0, i);
   }

   @Override
   public byte[] spr_u2018_/* $VF was: spr‘ */() {
      try {
         return super.spr_u2018_/* $VF was: spr‘ */();
      } catch (IOException ioexception) {
         return null;
      }
   }

   @Override
   public String spr_u2440__u00AC_/* $VF was: spr⑀¬ */() {
      return spraqy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003~\u0003");
   }

   public sprfhm(int i, sprmam sprmam) throws IOException {
      byte[] abyte = new byte[i];
      boolean flag = true;
      this.spr_u2031_ = abyte;
      sprmam.spr_u21A0__u00A9_/* $VF was: spr↠© */(this.spr_u2031_);
   }

   public byte[] spr_u2447_/* $VF was: spr⑇ */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u2031_);
   }
}
