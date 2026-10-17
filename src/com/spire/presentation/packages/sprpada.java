package com.spire.presentation.packages;

public class sprpada extends sprxdd {
   private final sprhfd spr_u201D_;
   private sprpdja spr_u2031_ = new sprpdja();
   private boolean spr_u2018_;

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u2031_.spr_u215C__u2501_/* $VF was: spr⅜━ */(0L);
   }

   @Override
   public void spr_u2510_/* $VF was: spr┐ */(boolean i, sprt sprt) {
      this.spr_u2018_ = (boolean)i;
      throw sprkeda.spr_u2103__u2158_/* $VF was: spr℃⅘ */(sprdhba.spr_u2156__u201C_/* $VF was: spr⅖“ */("/y5"));
   }

   public byte[] spr_u253F__u2046_/* $VF was: spr┿⁆ */() {
      byte[] abyte = this.spr_u2031_.spr_u2584__u222B_/* $VF was: spr▄∫ */();
      this.spr_u2504_/* $VF was: spr┄ */();

      try {
         return this.spr_u201D_.spr_u250A_/* $VF was: spr┊ */(abyte, 0, abyte.length);
      } catch (sprpjd sprpjd) {
         throw new sprlcia(sprpjd.getMessage());
      }
   }

   @Override
   public int spr_u257C_/* $VF was: spr╼ */() {
      return 0;
   }

   public sprpada(sprhfd sprhfd) {
      if (sprhfd == null) {
         throw new sprkyja("engine");
      }

      this.spr_u201D_ = sprhfd;
   }

   @Override
   public int spr_u2538__uFEFF__u2014_/* $VF was: spr┸﻿— */(int i) {
      return 0;
   }

   @Override
   public int spr_u2584__uFEFF__u2014_/* $VF was: spr▄﻿— */(int i) {
      if (this.spr_u201D_ == null) {
         throw new spreica(sprdkg.spr_u2156__u201C_/* $VF was: spr⅖“ */("<\u0007/\u0006:\u001c\u007f\u00000\u001a\u007f\u00071\u0007+\u0007>\u00026\u001d:\n"));
      }

      int j = i + spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_u2031_.spr_u2031__u2013_/* $VF was: spr‱– */(), 11);
      return this.spr_u2018_ ? j + 20 : j - 20;
   }

   public byte[] spr_u2520__u21A1_/* $VF was: spr┠↡ */(byte[] abyte, int i, int j) {
      if (abyte == null) {
         throw new sprkyja(sprdhba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000fR\u0016I\u0012"));
      }

      if (i < 0) {
         throw new sprquha(sprdkg.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00071!9\b"));
      }

      if (j < 0) {
         throw new sprquha("length");
      }

      if (i + j > abyte.length) {
         throw new sprquha(
            sprdhba.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u000fR\u0010]\nU\u0002\u001c\tZ\u0000O\u0003HIP\u0003R\u0001H\u000e\u001c\u0015L\u0003_\u000fZ\u000fY\u0002\u001c\u0000S\u0014\u001c\u000fR\u0016I\u0012\u001c\u0007N\u0014]\u001f"
            )
         );
      }

      this.spr_u2031_.spr_u215F__u00A9_/* $VF was: spr⅟© */(abyte, i, j);
      return null;
   }

   public byte[] spr_u2019__u21A0_/* $VF was: spr’↠ */(byte i) {
      this.spr_u2031_.spr_u00AE__u2503_/* $VF was: spr®┃ */((byte)i);
      return null;
   }

   public byte[] spr_u2543__u2013_/* $VF was: spr╃– */(byte[] abyte, int i, int j) {
      this.spr_u2520__u21A1_/* $VF was: spr┠↡ */(abyte, i, j);
      return this.spr_u253F__u2046_/* $VF was: spr┿⁆ */();
   }

   public String spr_u2589_/* $VF was: spr▉ */() {
      return sprdkg.spr_u2156__u201C_/* $VF was: spr⅖“ */("'\u001a=");
   }
}
