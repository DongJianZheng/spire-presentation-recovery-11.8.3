package com.spire.presentation.packages;

public class sprvmm extends sprktm {
   public static final sprvmm spr_u201D_ = new sprvmm(1);
   public static final sprvmm spr_u2031_ = new sprvmm(0);

   public static sprvmm spr_u2449__u201D_/* $VF was: spr⑉” */(int i) {
      if (i == 0) {
         return spr_u2031_;
      } else if (i == 1) {
         return spr_u201D_;
      } else {
         throw new IllegalArgumentException(
            new StringBuilder().insert(0, spryky.spr_u2156__u201C_/* $VF was: spr⅖“ */("'\u00139\u0013=\n<]$\u001c>\b7Gr")).append(i).toString()
         );
      }
   }


   private sprvmm(int arg0) {
      long recoveredValue0 = (long)(arg0);
      super((long)(recoveredValue0));
      return;
   }
}
