package com.spire.presentation.packages;

public class sprohca {
   private sprhfr[] spr_u2031_;

   public void spr_u2502__u3028_/* $VF was: spr│〨 */(sprohca sprohca) {
      this.spr_u2031_ = sprohca.spr_u2031_;
   }

   public void spr_u257D__u3027_/* $VF was: spr╽〧 */(sprhfr sprhfr, String[] astring, String s) {
      this.spr_u2031_ = sprhfr.spr_u2504__u253B_/* $VF was: spr┄┻ */(astring, s);
   }

   public void spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr sprhfr) {
      if (this.spr_u2031_ != null) {
         sprhfr[] a = this.spr_u2031_;
         int i = this.spr_u2031_.length;

         int ax;
         for (int k = ax = 0; k < i; k = ax) {
            sprhfr sprhfrx = a[ax];
            ax++;
            sprhfr.spr_u2554__u253B_/* $VF was: spr╔┻ */(sprhfrx.spr_u2242__u253B_/* $VF was: spr≂┻ */(true));
         }
      }
   }

   public sprohca(sprhfr sprhfr, String[] astring, String s) {
      this.spr_u257D__u3027_/* $VF was: spr╽〧 */(sprhfr, astring, s);
   }

   public sprohca() {
   }

   public sprohca(sprhfr sprhfr, String s, String s1) {
      this.spr_u2587__u2539_/* $VF was: spr▇┹ */(sprhfr, s, s1);
   }

   public void spr_u2587__u2539_/* $VF was: spr▇┹ */(sprhfr sprhfr, String s, String s1) {
      this.spr_u2031_ = sprhfr.spr_u2122__u253C_/* $VF was: spr™┼ */(s, s1);
   }

   public boolean spr_u250A__u2013_/* $VF was: spr┊– */() {
      return this.spr_u2031_ == null || this.spr_u2031_.length == 0;
   }

   public void spr_u222D_/* $VF was: spr∭ */() {
      this.spr_u2031_ = null;
   }
}
