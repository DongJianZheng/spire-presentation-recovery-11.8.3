package com.spire.presentation.packages;

import com.spire.presentation.SaveToPdfOption;

public class sprcmk implements sprvm {
   private final byte[] spr_u2020_;
   private sprpxk spr_u2026_;
   private sprhzk spr_u203C_;
   private final spremk spr_u201D_ = new spremk(null);
   private boolean spr_u2031_;

   public sprcmk(byte[] abyte) {
      if (null == abyte) {
         throw new NullPointerException(sprehaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("sE;H C,Rs\u00067G:H;RtD1\u0006:S8J"));
      }

      this.spr_u2020_ = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(abyte);
   }

   @Override
   public boolean spr_u2505_/* $VF was: spr┅ */(byte[] abyte) {
      if (!this.spr_u2031_ && null != this.spr_u2026_) {
         return this.spr_u201D_.spr_u2339__u2446_/* $VF was: spr⌹⑆ */(this.spr_u2026_, this.spr_u2020_, abyte);
      } else {
         throw new IllegalStateException(
            SaveToPdfOption.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u0000\nqZ}=,\t+\u000b7N+\u00011N,\u0000,\u001a,\u000f)\u00076\u000b!N#\u00017N3\u000b7\u0007#\u0007&\u000f1\u0007*\u0000"
            )
         );
      }
   }

   @Override
   public byte[] spr_u2511_/* $VF was: spr┑ */() {
      if (this.spr_u2031_ && null != this.spr_u203C_) {
         return this.spr_u201D_.spr_u2542__u2444_/* $VF was: spr╂⑄ */(this.spr_u203C_, this.spr_u2020_);
      } else {
         throw new IllegalStateException(sprehaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("c0\u0012`\u001e\u0007O3H1TtH;RtO:O O5J=U1Bt@;TtU=A:G S&CtA1H1T5R=I:\b"));
      }
   }

   @Override
   public void spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(boolean i, sprbj sprbj) {
      if (this.spr_u2031_ = (boolean)i) {
         this.spr_u203C_ = (sprhzk)sprbj;
         this.spr_u2026_ = null;
      } else {
         this.spr_u203C_ = null;
         this.spr_u2026_ = (sprpxk)sprbj;
      }

      sprybl.spr_u322C__u20DD__u246B_/* $VF was: spr㈬⃝⑫ */(sprsmk.spr_u233E__u2446_/* $VF was: spr⌾⑆ */("Ed448", 224, sprbj, (boolean)i));
      this.spr_u2504_/* $VF was: spr┄ */();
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
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u201D_.reset();
   }
}
