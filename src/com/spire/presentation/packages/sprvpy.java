package com.spire.presentation.packages;

public class sprvpy extends sprppx {
   private int[] spr_u203C_;
   private sprfly spr_u201D_ = new sprfly();
   public static final int spr_u2031_ = 61730;

   @Override
   public void spr_u232C__u2585_/* $VF was: spr⌬▅ */(sprfgja sprfgja) throws Exception {
      if (this.spr_u203C_ != null && this.spr_u203C_.length > 0) {
         this.spr_u322F__u20E0__u258A_/* $VF was: spr㈯⃠▊ */();
      }

      this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u244A__u2544_/* $VF was: spr⑊╄ */((short)this.spr_u201D_.spr_u2593__u00AC_/* $VF was: spr▓¬ */());
      this.spr_u201D_.spr_u00A9__u251B_/* $VF was: spr©┛ */(sprfgja);
   }

   public sprvpy() {
      this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2585__u06E9_/* $VF was: spr▅۩ */(61730);
      this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2042__u258F_/* $VF was: spr⁂▏ */((byte)3);
      this.spr_u2557__u258A_/* $VF was: spr╗▊ */(null);
   }

   public sprfly spr_u25A5__u251F_/* $VF was: spr▥┟ */() {
      return this.spr_u201D_;
   }

   public void spr_u2557__u258A_/* $VF was: spr╗▊ */(int[] aint) {
      if (aint != null) {
         this.spr_u203C_ = aint;
      } else {
         int[] aint1 = new int[0];
         boolean flag = true;
         this.spr_u203C_ = aint1;
      }
   }

   public boolean spr_u2507__u258A_/* $VF was: spr┇▊ */() {
      sprjpy a;
      return (a = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u25A5__u251F_/* $VF was: spr▥┟ */().spr_u258C__u258B_/* $VF was: spr▌▋ */(927), sprjpy.class)) != null
         ? a.spr_u2529__u258C_/* $VF was: spr┩▌ */()
         : false;
   }

   @Override
   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      if (this.spr_u203C_ != null && this.spr_u203C_.length > 0) {
         this.spr_u322F__u20E0__u258A_/* $VF was: spr㈯⃠▊ */();
      }

      return this.spr_u201D_.spr_u222B__u2518_/* $VF was: spr∫┘ */();
   }

   @Override
   public void spr_u2590__u2584_/* $VF was: spr▐▄ */(sprujo sprujo) throws Exception {
      this.spr_u201D_.spr_u222D_/* $VF was: spr∭ */();
      this.spr_u201D_
         .spr_u2122__u258C_/* $VF was: spr™▌ */(
            sprujo, this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2031__u2013_/* $VF was: spr‱– */(), this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u232C__u2527_/* $VF was: spr⌬┧ */()
         );
      sprhly a;
      if ((a = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u25A5__u251F_/* $VF was: spr▥┟ */().spr_u258C__u258B_/* $VF was: spr▌▋ */(928), sprhly.class)) != null) {
         int ax;
         int[] aint1 = new int[ax = a.spr_u2523__u258A_/* $VF was: spr┣▊ */() & 65535];
         boolean flag = true;
         this.spr_u203C_ = aint1;

         int axx;
         for (int l = axx = 0; l < ax; l = axx) {
            int[] aint = this.spr_u203C_;
            int k = axx;
            int i1 = (int)a.spr_u2534_/* $VF was: spr┴ */(axx);
            axx++;
            aint[k] = i1;
         }
      }
   }

   public int[] spr_u233C__u258A_/* $VF was: spr⌼▊ */() {
      return this.spr_u203C_;
   }

   private void spr_u322F__u20E0__u258A_() {
      int[] recoveredValue0 = ((com.spire.presentation.packages.sprvpy)(this)).spr_u203C_;
      int recoveredValue1 = recoveredValue0.length;
      int recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprhly recoveredValue4 = new com.spire.presentation.packages.sprhly((int)(928), (int)(recoveredValue2), (int)(4));
      com.spire.presentation.packages.sprhly recoveredValue5 = recoveredValue4;
      int recoveredValue6 = 0;
      int recoveredValue7 = (int)(recoveredValue6);
      int recoveredValue8 = (int)(0);
      looprecoveredValue9: while (true) {
         if (recoveredValue8 >= recoveredValue2) {
            com.spire.presentation.packages.sprfly recoveredValue10 = ((com.spire.presentation.packages.sprvpy)(this)).spr_u25A5__u251F_();
            ((com.spire.presentation.packages.sprfly)(recoveredValue10)).spr_u252D__u258B_((int)(928), (com.spire.presentation.packages.sprany)(recoveredValue5));
            return;
         } else {
            int[] recoveredValue11 = ((com.spire.presentation.packages.sprvpy)(this)).spr_u203C_;
            int recoveredValue12 = recoveredValue7 + (1);
            int recoveredValue13 = recoveredValue11[recoveredValue7];
            long recoveredValue14 = (long)(recoveredValue13);
            ((com.spire.presentation.packages.sprhly)(recoveredValue5)).spr_u00AC__u224C_((int)(recoveredValue7), (long)(recoveredValue14));
            int recoveredValue15 = (int)(recoveredValue12);
            int recoveredValue16 = (int)(recoveredValue12);
            recoveredValue7 = recoveredValue15;
            recoveredValue8 = recoveredValue16;
            continue looprecoveredValue9;
         }
      }
   }
}
