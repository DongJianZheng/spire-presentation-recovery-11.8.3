package com.spire.presentation.packages;

public class sprscz extends sprtwr {
   private String spr_u2018_ = "";
   public static final int spr_u2020_ = 4086;
   private long spr_u203C_;
   private int spr_u201D_;

   @Override
   public void spr_u00AC__u2544_/* $VF was: spr¬╄ */(byte[] abyte, int i, int j) {
      this.spr_u203C_ = sprtxaa.spr_u251C__u25A5_/* $VF was: spr├▥ */(abyte, i + 4);
      this.spr_u201D_ = sprtxaa.spr_u251C__u25A5_/* $VF was: spr├▥ */(abyte, i + 8);
      int k = sprtxaa.spr_u21C6__u25A5_/* $VF was: spr⇆▥ */(abyte, i + 12);
      char[] a;
      if ((a = new sprkfha().spr_u25A5__u215B_/* $VF was: spr▥⅛ */(abyte, i + 20, k)) != null) {
         this.spr_u2018_ = new String(a);
      }
   }

   public void spr_u257B__u2590_/* $VF was: spr╻▐ */(String s) {
      this.spr_u2018_ = s == null ? "" : s;
   }

   public sprscz(Object object, int i, int j, int k, byte[] abyte) throws Exception {
      super(object, i, j, k, abyte);
   }

   public long spr_u2122__u2589_/* $VF was: spr™▉ */() {
      return this.spr_u203C_;
   }

   public sprscz() {
      super(sprcyaa.spr_uFE34_.spr_u2540_/* $VF was: spr╀ */(), 0);
      this.spr_u2026_ = 4086;
   }

   @Override
   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      return 24 + this.spr_u2018_.length();
   }

   public int spr_u2476__u2589_/* $VF was: spr⑶▉ */() {
      return this.spr_u201D_;
   }

   public static sprscz spr_u3020__u258F_/* $VF was: spr〠▏ */(sprcfba sprcfba, Object object) throws Exception {
      try {
         sprpdja a;
         sprpdja sprpdjax = a = new sprpdja(
            ((sprsaba)sprcfba.spr_u2510__u322F__u20E0_/* $VF was: spr┐㈯⃠ */()
                  .spr_u232E__u2504_/* $VF was: spr⌮┄ */(sprxhj.spr_u2156__u201C_/* $VF was: spr⅖“ */("\f\u0007=\u0000*\u001c;R\u001a\u0001*\u0000")))
               .spr_u2534__u00AE_/* $VF was: spr┴® */()
         );
         int ax = sprtxaa.spr_u253B__u25A5_/* $VF was: spr┻▥ */(sprpdjax);
         int axx = sprtxaa.spr_u253B__u25A5_/* $VF was: spr┻▥ */(sprpdjax);
         int axxx;
         byte[] abyte1 = new byte[axxx = sprtxaa.spr_u253E__u2504_/* $VF was: spr┾┄ */(sprpdjax)];
         boolean flag = true;
         byte[] axxxx = abyte1;
         sprpdjax.spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte1, 0, axxx);
         sprscz sprscz = (sprscz)sprupy.spr_u251D__u2590_/* $VF was: spr┝▐ */(object, (short)ax, axx, 0, axxx, axxxx);
         a.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
         return sprscz;
      } catch (Exception exception) {
         throw new sprmqaa(sprjgka.spr_u2156__u201C_/* $VF was: spr⅖“ */("7-\t-\r4\fc\u0004*\u000e&B%\r1\u000f\"\u0016m"), exception);
      }
   }

   @Override
   public int spr_u2449__u2543_/* $VF was: spr⑉╃ */(int i, byte[] abyte) {
      int k = 0;
      sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte, i, 20);
      sprtxaa.spr_u2540__u25A5_/* $VF was: spr╀▥ */(abyte, i + 4, this.spr_u203C_ & 4294967295L);
      sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte, i + 8, this.spr_u201D_);
      sprtxaa.spr_u233E__u25A5_/* $VF was: spr⌾▥ */(abyte, i + 12, (short)this.spr_u2018_.length());
      sprtxaa.spr_u233E__u25A5_/* $VF was: spr⌾▥ */(abyte, i + 14, (short)1012);
      abyte[i + 16] = 3;
      abyte[i + 17] = 0;
      abyte[i + 18] = 0;
      abyte[i + 19] = 0;

      for (int a = 0; k < this.spr_u2018_.length(); k = a) {
         int l = i + a + 20;
         byte b0 = (byte)this.spr_u2018_.charAt(a);
         a++;
         abyte[l] = b0;
      }

      sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte, 20 + this.spr_u2018_.length() + i, 8);
      return this.spr_u222B__u2518_/* $VF was: spr∫┘ */();
   }

   @Override
   public int spr_u2339__u2543_/* $VF was: spr⌹╃ */() {
      return 4086;
   }

   public String spr_u257D__u250C_/* $VF was: spr╽┌ */() {
      return this.spr_u2018_;
   }

   public void spr_u233E__u2590_/* $VF was: spr⌾▐ */(int i) {
      this.spr_u201D_ = i;
   }
}
