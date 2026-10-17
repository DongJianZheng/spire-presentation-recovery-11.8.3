package com.spire.presentation.packages;

public class sprflk implements sprvm {
   private final sprgf spr_u2020_ = sprjrh.spr_u2535__u233A_/* $VF was: spr┵⌺ */();
   private sprbyk spr_u2026_;
   private final byte[] spr_u203C_;
   private boolean spr_u201D_;
   private sprnuk spr_u2031_;

   public sprflk(byte[] abyte) {
      if (null == abyte) {
         throw new NullPointerException(sprcqm.spr_u2156__u201C_/* $VF was: spr⅖“ */(" thysr\u007fc 7dviyhc'ub7ibk{"));
      }

      this.spr_u203C_ = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(abyte);
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u2020_.spr_u2504_/* $VF was: spr┄ */();
   }

   @Override
   public void spr_u2449_/* $VF was: spr⑉ */(byte[] abyte, int i, int j) {
      this.spr_u2020_.spr_u2449_/* $VF was: spr⑉ */(abyte, i, j);
   }

   @Override
   public byte[] spr_u2511_/* $VF was: spr┑ */() {
      if (this.spr_u201D_ && null != this.spr_u2026_) {
         byte[] abyte2 = new byte[64];
         boolean flag = true;
         byte[] abyte = abyte2;
         if (64 != this.spr_u2020_.spr_u257E_/* $VF was: spr╾ */(abyte, 0)) {
            throw new IllegalStateException(sprcqm.spr_u2156__u201C_/* $VF was: spr⅖“ */("Gurovt\u007f'snpbds7avn{bs"));
         }

         abyte2 = new byte[64];
         flag = true;
         byte[] abyte1 = abyte2;
         this.spr_u2026_.spr_u257C__u2446_/* $VF was: spr╼⑆ */(2, this.spr_u203C_, abyte, 0, 64, abyte1, 0);
         return abyte2;
      } else {
         throw new IllegalStateException(sprboy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000b5|d{`w!&\u0002'6 4<q >:q'?'%'0\"8=4*q(><q=8)?/%;#+q)4 4<0:8!?`"));
      }
   }

   @Override
   public void spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(boolean i, sprbj sprbj) {
      if (this.spr_u201D_ = (boolean)i) {
         this.spr_u2026_ = (sprbyk)sprbj;
         this.spr_u2031_ = null;
      } else {
         this.spr_u2026_ = null;
         this.spr_u2031_ = (sprnuk)sprbj;
      }

      sprybl.spr_u322C__u20DD__u246B_/* $VF was: spr㈬⃝⑫ */(sprsmk.spr_u233E__u2446_/* $VF was: spr⌾⑆ */("Ed25519", 128, sprbj, (boolean)i));
      this.spr_u2504_/* $VF was: spr┄ */();
   }

   @Override
   public boolean spr_u2505_/* $VF was: spr┅ */(byte[] abyte) {
      if (this.spr_u201D_ || null == this.spr_u2031_) {
         throw new IllegalStateException(sprboy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014*c{d\u007fh>9\u001d8)?+#n?!%n8 8:8/='\"+5n7!#n'+#'7'2/%'> "));
      } else if (64 != abyte.length) {
         this.spr_u2020_.spr_u2504_/* $VF was: spr┄ */();
         return false;
      } else {
         byte[] abyte2 = new byte[64];
         boolean flag = true;
         byte[] abyte1 = abyte2;
         if (64 != this.spr_u2020_.spr_u257E_/* $VF was: spr╾ */(abyte1, 0)) {
            throw new IllegalStateException(sprcqm.spr_u2156__u201C_/* $VF was: spr⅖“ */("Gurovt\u007f'snpbds7avn{bs"));
         } else {
            return this.spr_u2031_.spr_u2516__u2446_/* $VF was: spr┖⑆ */(2, this.spr_u203C_, abyte1, 0, 64, abyte, 0);
         }
      }
   }

   @Override
   public void spr_u244A_/* $VF was: spr⑊ */(byte i) {
      this.spr_u2020_.spr_u244A_/* $VF was: spr⑊ */((byte)i);
   }
}
