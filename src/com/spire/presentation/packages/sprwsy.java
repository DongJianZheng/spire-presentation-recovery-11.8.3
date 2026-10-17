package com.spire.presentation.packages;

public class sprwsy extends sprxky {
   private byte spr_u201C_;
   private short spr_u2018_;
   public int spr_u2020_;
   private int spr_u2026_;
   public int spr_u203C_;
   private int spr_u201D_;
   public long spr_u2031_;

   public long spr_u2550__u258F_/* $VF was: spr═▏ */() {
      return this.spr_u2020_ & 65535 & 15;
   }

   public void spr_u2042__u258F_/* $VF was: spr⁂▏ */(byte i) {
      this.spr_u201C_ = (byte)i;
   }

   @Override
   public int spr_u2583_/* $VF was: spr▃ */() {
      return this.spr_u2026_;
   }

   @Override
   public int spr_u2031__u2013_/* $VF was: spr‱– */() {
      return this.spr_u201D_;
   }

   @Override
   public int spr_u232C__u2527_/* $VF was: spr⌬┧ */() {
      return this.spr_u2018_;
   }

   @Override
   public int spr_u201D_/* $VF was: spr” */() {
      return this.spr_u201C_;
   }

   public long spr_u258C__u258F_/* $VF was: spr▌▏ */() {
      return (this.spr_u2020_ & 65535) >> 4;
   }

   public static sprwsy spr_u2523__u2588_/* $VF was: spr┣█ */(spreen spreen) throws Exception {
      sprwsy a = new sprwsy();
      a.spr_u2020_ = sprtxaa.spr_u253B__u25A5_/* $VF was: spr┻▥ */(spreen);
      a.spr_u203C_ = sprtxaa.spr_u253B__u25A5_/* $VF was: spr┻▥ */(spreen);
      a.spr_u2031_ = sprtxaa.spr_u253E__u2504_/* $VF was: spr┾┄ */(spreen);
      return a;
   }

   @Override
   public void spr_u2585__u06E9_/* $VF was: spr▅۩ */(int i) {
      this.spr_u2026_ = i;
   }

   @Override
   public void spr_u215B__u2505_/* $VF was: spr⅛┅ */(int i) {
      this.spr_u201D_ = i;
   }

   public void spr_u244A__u2544_/* $VF was: spr⑊╄ */(short i) {
      this.spr_u2018_ = (short)i;
   }
}
