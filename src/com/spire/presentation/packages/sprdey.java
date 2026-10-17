package com.spire.presentation.packages;

public abstract class sprdey extends sprppx implements spraja {
   private byte[] spr_u201D_;
   private sprdux spr_u2031_;

   @Override
   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      return this.spr_u201D_ == null ? 0 : this.spr_u201D_.length;
   }

   @Override
   public void spr_u233A__u00AE_/* $VF was: spr⌺® */(byte[] abyte) throws Exception {
      this.spr_u201D_ = abyte;
      if (this.spr_u2031_ != null) {
         this.spr_u2031_.spr_u2555__u2584_/* $VF was: spr╕▄ */();
      }
   }

   public sprdey(int i) {
      this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2585__u06E9_/* $VF was: spr▅۩ */(i);
   }

   @Override
   public void spr_u232C__u2585_/* $VF was: spr⌬▅ */(sprfgja sprfgja) throws Exception {
      if (this.spr_u201D_ != null) {
         sprfgja.spr_u2551__u2444_/* $VF was: spr║⑄ */(this.spr_u201D_);
      }
   }

   @Override
   public void spr_u2590__u2584_/* $VF was: spr▐▄ */(sprujo sprujo) throws Exception {
      this.spr_u201D_ = sprujo.spr_u2046__u2514_/* $VF was: spr⁆└ */(this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2031__u2013_/* $VF was: spr‱– */());
   }

   @Override
   public sprdux spr_u201D__u00AE_/* $VF was: spr”® */() throws Exception {
      if (this.spr_u2031_ == null && this.spr_u201D_ != null) {
         this.spr_u2031_ = new sprdux(this);
      }

      return this.spr_u2031_;
   }

   @Override
   public byte[] spr_u2534__u00AE_/* $VF was: spr┴® */() {
      return this.spr_u201D_;
   }
}
