package com.spire.presentation.packages;

public class sprmpq extends sprcsq {
   private sprbpq spr_u2031_;

   public void spr_u2588__u252F_/* $VF was: spr█┯ */(sprbpq sprbpq) {
      this.spr_u2031_ = sprbpq;
   }

   @Override
   public void spr_u2122__u2530_/* $VF was: spr™┰ */() {
      this.spr_u2031_ = new sprbpq();
      super.spr_u2122__u2530_/* $VF was: spr™┰ */();
   }

   public sprmpq(sprwoq sprwoq, sprcsq sprcsq) {
      this(sprwoq, sprcsq, false);
   }

   public sprbpq spr_u2526__u252F_/* $VF was: spr┦┯ */() {
      return this.spr_u2031_;
   }

   @Override
   public void spr_u258A__u00A9_/* $VF was: spr▊© */(Object object) {
      sprknq sprknq;
      if ((sprknq = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(object, sprknq.class)) != null) {
         this.spr_u2031_.spr_u2585__u2530_/* $VF was: spr▅┰ */().spr_u258C__u2530_/* $VF was: spr▌┰ */(sprknq.spr_u253E__u252F_/* $VF was: spr┾┯ */());
      }

      super.spr_u258A__u00A9_/* $VF was: spr▊© */(object);
   }

   public sprmpq(sprwoq sprwoq, sprcsq sprcsq, boolean i) {
      super(sprwoq, sprcsq);
      this.spr_u2594__u2530_/* $VF was: spr▔┰ */(true);
      byte[][] abyte = new byte[2][];
      boolean flag = true;
      abyte[0] = sprszca.spr_u2536__u215B_/* $VF was: spr┶⅛ */().spr_u2557__u2513_/* $VF was: spr╗┓ */(spravz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00117\u0016*U<\u00109\u001c0"));
      abyte[1] = sprszca.spr_u2536__u215B_/* $VF was: spr┶⅛ */().spr_u2557__u2513_/* $VF was: spr╗┓ */(sprvub.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000f8\b%K5\u001e!K3\u000e6\u0002?"));
      super.spr_u2018_ = abyte;
      abyte = new byte[1][];
      flag = true;
      abyte[0] = sprszca.spr_u2536__u215B_/* $VF was: spr┶⅛ */().spr_u2557__u2513_/* $VF was: spr╗┓ */("end");
      super.spr_u2026_ = abyte;
      sprmuq[] asprmuq = new sprmuq[1];
      flag = true;
      boolean flag1 = false;
      asprmuq[0] = new sprknq(sprwoq, this, (boolean)i, false);
      super.spr_u2584__u252F_/* $VF was: spr▄┯ */(asprmuq);
   }

   @Override
   public void spr_u25A6__u252F_/* $VF was: spr▦┯ */(int i) {
      super.spr_u25A6__u252F_/* $VF was: spr▦┯ */(i);
   }
}
