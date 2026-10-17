package com.spire.presentation.packages;

public class sprhjk implements sprvm {
   private sprhzk spr_u2020_;
   private sprpxk spr_u2026_;
   private final sprud spr_u203C_ = sprzmh.spr_u2535__u233A_/* $VF was: spr┵⌺ */();
   private final byte[] spr_u201D_;
   private boolean spr_u2031_;

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u203C_.spr_u2504_/* $VF was: spr┄ */();
   }

   @Override
   public void spr_u2449_/* $VF was: spr⑉ */(byte[] abyte, int i, int j) {
      this.spr_u203C_.spr_u2449_/* $VF was: spr⑉ */(abyte, i, j);
   }

   public sprhjk(byte[] abyte) {
      if (null == abyte) {
         throw new NullPointerException(sprcll.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001c\u000bT\u0006O\rC\u001c\u001cHX\tU\u0006T\u001c\u001b\n^HU\u001dW\u0004"));
      }

      this.spr_u201D_ = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(abyte);
   }

   @Override
   public byte[] spr_u2511_/* $VF was: spr┑ */() {
      if (this.spr_u2031_ && null != this.spr_u2020_) {
         byte[] abyte2 = new byte[64];
         boolean flag = true;
         byte[] abyte = abyte2;
         if (64 != this.spr_u203C_.spr_u2543__u2013_/* $VF was: spr╃– */(abyte, 0, 64)) {
            throw new IllegalStateException(sprcll.spr_u2156__u201C_/* $VF was: spr⅖“ */("8I\rS\tH\u0000\u001b\fR\u000f^\u001bOH]\tR\u0004^\f"));
         }

         abyte2 = new byte[114];
         flag = true;
         byte[] abyte1 = abyte2;
         this.spr_u2020_.spr_u257C__u2446_/* $VF was: spr╼⑆ */(1, this.spr_u201D_, abyte, 0, 64, abyte1, 0);
         return abyte2;
      } else {
         throw new IllegalStateException(
            sprfkba.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u0007\u0006vVz\u0012*1+\u0005,\u00070B,\r6B+\f+\u0016+\u0003.\u000b1\u0007&B$\r0B1\u000b%\f#\u00167\u0010'B%\u0007,\u00070\u00036\u000b-\fl"
            )
         );
      }
   }

   @Override
   public void spr_u244A_/* $VF was: spr⑊ */(byte i) {
      this.spr_u203C_.spr_u244A_/* $VF was: spr⑊ */((byte)i);
   }

   @Override
   public boolean spr_u2505_/* $VF was: spr┅ */(byte[] abyte) {
      if (this.spr_u2031_ || null == this.spr_u2026_) {
         throw new IllegalStateException(
            sprfkba.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "'&VvZ2\n\u0011\u000b%\f'\u0010b\f-\u0016b\u000b,\u000b6\u000b#\u000e+\u0011'\u0006b\u0004-\u0010b\u0014'\u0010+\u0004+\u0001#\u0016+\r,"
            )
         );
      } else if (114 != abyte.length) {
         this.spr_u203C_.spr_u2504_/* $VF was: spr┄ */();
         return false;
      } else {
         byte[] abyte2 = new byte[64];
         boolean flag = true;
         byte[] abyte1 = abyte2;
         if (64 != this.spr_u203C_.spr_u2543__u2013_/* $VF was: spr╃– */(abyte1, 0, 64)) {
            throw new IllegalStateException(sprcll.spr_u2156__u201C_/* $VF was: spr⅖“ */("8I\rS\tH\u0000\u001b\fR\u000f^\u001bOH]\tR\u0004^\f"));
         } else {
            return this.spr_u2026_.spr_u2516__u2446_/* $VF was: spr┖⑆ */(1, this.spr_u201D_, abyte1, 0, 64, abyte, 0);
         }
      }
   }

   @Override
   public void spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(boolean i, sprbj sprbj) {
      if (this.spr_u2031_ = (boolean)i) {
         this.spr_u2020_ = (sprhzk)sprbj;
         this.spr_u2026_ = null;
      } else {
         this.spr_u2020_ = null;
         this.spr_u2026_ = (sprpxk)sprbj;
      }

      sprybl.spr_u322C__u20DD__u246B_/* $VF was: spr㈬⃝⑫ */(sprsmk.spr_u233E__u2446_/* $VF was: spr⌾⑆ */("Ed448", 224, sprbj, (boolean)i));
      this.spr_u2504_/* $VF was: spr┄ */();
   }
}
