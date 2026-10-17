package com.spire.presentation.packages;

public class sprcpk implements sprvm {
   private final byte[] spr_u2020_;
   private sprnuk spr_u2026_;
   private boolean spr_u203C_;
   private final sprmkk spr_u201D_ = new sprmkk(null);
   private sprbyk spr_u2031_;

   @Override
   public void spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(boolean i, sprbj sprbj) {
      if (this.spr_u203C_ = (boolean)i) {
         this.spr_u2031_ = (sprbyk)sprbj;
         this.spr_u2026_ = null;
      } else {
         this.spr_u2031_ = null;
         this.spr_u2026_ = (sprnuk)sprbj;
      }

      sprybl.spr_u322C__u20DD__u246B_/* $VF was: spr㈬⃝⑫ */(sprsmk.spr_u233E__u2446_/* $VF was: spr⌾⑆ */("Ed25519", 128, sprbj, (boolean)i));
      this.spr_u2504_/* $VF was: spr┄ */();
   }

   public sprcpk(byte[] abyte) {
      if (null == abyte) {
         throw new NullPointerException(sprtyba.spr_u2156__u201C_/* $VF was: spr⅖“ */("N&\u0006+\u001d \u00111Ne\n$\u0007+\u00061I'\fe\u00070\u0005)"));
      }

      this.spr_u2020_ = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(abyte);
   }

   @Override
   public void spr_u244A_/* $VF was: spr⑊ */(byte i) {
      this.spr_u201D_.write(i);
   }

   @Override
   public void spr_u2449_/* $VF was: spr⑉ */(byte[] abyte, int i, int j) {
      this.spr_u201D_.write(abyte, i, j);
   }

   @Override
   public byte[] spr_u2511_/* $VF was: spr┑ */() {
      if (this.spr_u203C_ && null != this.spr_u2031_) {
         return this.spr_u201D_.spr_u2019__u2446_/* $VF was: spr’⑆ */(this.spr_u2031_, this.spr_u2020_);
      } else {
         throw new IllegalStateException(
            sprwzj.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "+\u0010\\A[EW\u0017\u001a\f=\u001d\t\u001a\u000b\u0006N\u001a\u0001\u0000N\u001d\u0000\u001d\u001a\u001d\u000f\u0018\u0007\u0007\u000b\u0010N\u0012\u0001\u0006N\u0007\u0007\u0013\u0000\u0015\u001a\u0001\u001c\u0011N\u0013\u000b\u001a\u000b\u0006\u000f\u0000\u0007\u001b\u0000Z"
            )
         );
      }
   }

   @Override
   public boolean spr_u2505_/* $VF was: spr┅ */(byte[] abyte) {
      if (!this.spr_u203C_ && null != this.spr_u2026_) {
         return this.spr_u201D_.spr_u2555__u2444_/* $VF was: spr╕⑄ */(this.spr_u2026_, this.spr_u2020_, abyte);
      } else {
         throw new IllegalStateException(
            sprtyba.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u0000\rw\\pX|\n1\u0011\u0016\u0000\"\u0007 \u001be\u0007*\u001de\u0000+\u00001\u0000$\u0005,\u001a \re\u000f*\u001be\u001f \u001b,\u000f,\n$\u001d,\u0006+"
            )
         );
      }
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u201D_.reset();
   }
}
