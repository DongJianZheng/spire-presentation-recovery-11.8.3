package com.spire.presentation.packages;

public class spredm extends sprqqe implements sprlm {
   public final int spr_u2020_;
   public int spr_u2026_;
   public final int spr_u203C_;
   public sprco spr_u201D_;
   public final int spr_u2031_ = 3;

   public spredm(String s) {
      this.spr_u2020_ = 1;
      this.spr_u203C_ = 999;
      if (s.length() > 3) {
         throw new IllegalArgumentException(sprefg.spr_u2156__u201C_/* $VF was: spr⅖“ */("t_lCd\rpDyH#Dm\rbAsEbOfYjN#NlIf\r9\rnL{\rpDyH#Dp\r0"));
      }

      this.spr_u201D_ = new sprldn(s);
   }

   public static spredm spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object == null || object instanceof spredm) {
         return (spredm)object;
      } else if (object instanceof sprktm) {
         int i = sprktm.spr_u2531__u201C_/* $VF was: spr┱“ */(object).spr_u2122__u232E_/* $VF was: spr™⌮ */();
         return new spredm(i);
      } else if (object instanceof sprpfn) {
         sprpfn sprpfn = com.spire.presentation.packages.sprpfn.spr_u2531__u201C_/* $VF was: spr┱“ */(object);
         return new spredm(sprpfn.spr_u2327_/* $VF was: spr⌧ */());
      } else {
         throw new IllegalArgumentException(sprrun.spr_u2156__u201C_/* $VF was: spr⅖“ */("GSYS]J\\\u001d]_XXQI\u0012T\\\u001dUXFt\\NF\\\\^W"));
      }
   }

   public boolean spr_u2509__u21AE_/* $VF was: spr┉↮ */() {
      return this.spr_u201D_ instanceof sprpfn;
   }

   public String spr_u201C__u21AE_/* $VF was: spr“↮ */() {
      return ((sprpfn)this.spr_u201D_).spr_u2327_/* $VF was: spr⌧ */();
   }

   public spredm(int i) {
      this.spr_u2020_ = 1;
      this.spr_u203C_ = 999;
      if (i <= 999 && i >= 1) {
         this.spr_u201D_ = new sprktm(i);
      } else {
         throw new IllegalArgumentException(sprefg.spr_u2156__u201C_/* $VF was: spr⅖“ */("ZqBmJ#^jWf\rjC#Cv@f_jN#NlIf\r9\rmBw\rjC#\u00052\u0003-\u0014:\u0014*"));
      }
   }

   public int spr_u21A1__u21AE_/* $VF was: spr↡↮ */() {
      return ((sprktm)this.spr_u201D_).spr_u2122__u232E_/* $VF was: spr™⌮ */();
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      return this.spr_u201D_.spr_u201C_/* $VF was: spr“ */();
   }
}
