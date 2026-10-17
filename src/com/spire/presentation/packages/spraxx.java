package com.spire.presentation.packages;

public class spraxx extends sprppx {
   public long[] spr_u201D_;
   public static final int spr_u2031_ = 1042;

   @Override
   public void spr_u2590__u2584_/* $VF was: spr▐▄ */(sprujo sprujo) throws Exception {
      int k = 0;
      long[] along1 = new long[this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2031__u2013_/* $VF was: spr‱– */() / 4];
      boolean flag = true;
      this.spr_u201D_ = along1;

      for (int a = 0; k < this.spr_u201D_.length; k = a) {
         long[] along = this.spr_u201D_;
         int l = a;
         long j = sprujo.spr_u00AC__u2518_/* $VF was: spr¬┘ */();
         a++;
         along[l] = j;
      }
   }

   public spraxx() {
      this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2585__u06E9_/* $VF was: spr▅۩ */(1042);
      this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u244A__u2544_/* $VF was: spr⑊╄ */((short)0);
   }

   @Override
   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      return this.spr_u201D_.length * 4;
   }

   public void spr_u2122__u2586_/* $VF was: spr™▆ */(long[] along) {
      this.spr_u201D_ = along;
   }

   public long[] spr_u2023__u2588_/* $VF was: spr‣█ */() {
      return this.spr_u201D_;
   }

   @Override
   public void spr_u232C__u2585_/* $VF was: spr⌬▅ */(sprfgja sprfgja) throws Exception {
      int a;
      for (int j = a = 0; j < this.spr_u201D_.length; j = a) {
         sprfgja.spr_u2121__u251A_/* $VF was: spr℡┚ */(this.spr_u201D_[a++]);
      }
   }
}
