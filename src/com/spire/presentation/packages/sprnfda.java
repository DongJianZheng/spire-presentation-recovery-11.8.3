package com.spire.presentation.packages;

public class sprnfda extends sprfjda {
   private String[] spr_u201D_;
   private int[] spr_u2031_;

   @Override
   public void spr_u2532__u215D_/* $VF was: spr┲⅝ */() {
      this.spr_u2542__u215D_/* $VF was: spr╂⅝ */();
   }

   public sprnfda(sprmqda sprmqda, byte[] abyte) {
      super(sprmqda, (byte)13, abyte);
   }

   @Override
   public void spr_u2542__u215D_/* $VF was: spr╂⅝ */() {
      int i;
      int[] aint1 = new int[i = spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_u3028__u215C_/* $VF was: spr〨⅜ */(), 6)];
      boolean flag = true;
      this.spr_u2031_ = aint1;

      int j;
      for (int k1 = j = 0; k1 < i; k1 = j) {
         int[] aint = this.spr_u2031_;
         int i1 = j;
         int l1 = spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_u3028__u215C_/* $VF was: spr〨⅜ */(), 6);
         j++;
         aint[i1] = l1;
      }

      if (this.spr_u2592__u2503_/* $VF was: spr▒┃ */() != 0) {
         sprosda sprosda = new sprosda(this.spr_u2046__u2514_/* $VF was: spr⁆└ */(this.spr_u2592__u2503_/* $VF was: spr▒┃ */()));
         String[] astring1 = new String[sprosda.spr_u2593__u00AC_/* $VF was: spr▓¬ */()];
         flag = true;
         this.spr_u201D_ = astring1;

         int k;
         for (int l = k = 0; l < sprosda.spr_u2593__u00AC_/* $VF was: spr▓¬ */(); l = k) {
            sprosda sprosdax = new sprosda(sprosda.spr_u232C__u00A9_/* $VF was: spr⌬© */(k).spr_u2540_/* $VF was: spr╀ */());
            String[] astring = this.spr_u201D_;
            int j1 = k;
            String s = sprszca.spr_u2517__u2536_/* $VF was: spr┗┶ */().spr_u2532__u2518_/* $VF was: spr┲┘ */(sprosdax.spr_u232C__u00A9_/* $VF was: spr⌬© */(1).spr_u2540_/* $VF was: spr╀ */());
            k++;
            astring[j1] = s;
         }
      }
   }

   @Override
   public void spr_u2511__u253A_/* $VF was: spr┑┺ */() {
      super.spr_u2511__u253A_/* $VF was: spr┑┺ */();
      this.spr_u2531__u00AC_/* $VF was: spr┱¬ */().spr_u00A7__u215E_/* $VF was: spr§⅞ */().spr_u00AC__u215C_/* $VF was: spr¬⅜ */(this.spr_u2031_);
      this.spr_u2531__u00AC_/* $VF was: spr┱¬ */().spr_u00A7__u215E_/* $VF was: spr§⅞ */().spr_u2534__u215B_/* $VF was: spr┴⅛ */(this.spr_u201D_);
      this.spr_u2531__u00AC_/* $VF was: spr┱¬ */().spr_u00A7__u215E_/* $VF was: spr§⅞ */().spr_u2595__u215B_/* $VF was: spr▕⅛ */(true);
   }
}
