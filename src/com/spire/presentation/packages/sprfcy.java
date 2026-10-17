package com.spire.presentation.packages;

public class sprfcy extends sprppx {
   public static final int spr_u201D_ = 4012;
   public sprvrx spr_u2031_ = new sprvrx();

   public int spr_u21A0__u2586_/* $VF was: spr↠▆ */(sprhgy sprhgy) {
      if (sprhgy == null) {
         return -1;
      }

      if (this.spr_u2031_.size() == 0) {
         this.spr_u2031_.add(new sprhgy());
      }

      int a = this.spr_u2031_.size();
      if (((sprhgy)this.spr_u2031_.spr_u232C__u00A9_/* $VF was: spr⌬© */(--a)).spr_u253D__u2586_/* $VF was: spr┽▆ */(sprhgy)) {
         return a;
      }

      a = this.spr_u2031_.size();
      this.spr_u2031_.add(sprhgy);
      return a;
   }

   @Override
   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      int i = 0;

      int a;
      for (int k = a = 0; k < this.spr_u2031_.size(); k = a) {
         sprhgy sprhgy = (sprhgy)this.spr_u2031_.spr_u232C__u00A9_/* $VF was: spr⌬© */(a);
         a++;
         i += sprhgy.spr_u2339_/* $VF was: spr⌹ */();
      }

      return i;
   }

   public sprfcy() {
      this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2585__u06E9_/* $VF was: spr▅۩ */(4012);
   }

   @Override
   public void spr_u2590__u2584_/* $VF was: spr▐▄ */(sprujo sprujo) throws Exception {
      int a = this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2031__u2013_/* $VF was: spr‱– */();
      this.spr_u2031_.clear();

      for (int j = a; j > 0; j = a) {
         sprhgy ax = new sprhgy();
         ax.spr_u2590__u2584_/* $VF was: spr▐▄ */(sprujo);
         this.spr_u2031_.add(ax);
         a -= ax.spr_u2339_/* $VF was: spr⌹ */();
      }
   }

   public sprvrx spr_u322C__u20DD__u2586_/* $VF was: spr㈬⃝▆ */() {
      return this.spr_u2031_;
   }

   @Override
   public void spr_u232C__u2585_/* $VF was: spr⌬▅ */(sprfgja sprfgja) throws Exception {
      int a;
      for (int j = a = 0; j < this.spr_u2031_.size(); j = a) {
         sprhgy sprhgy = (sprhgy)this.spr_u2031_.spr_u232C__u00A9_/* $VF was: spr⌬© */(a);
         a++;
         sprhgy.spr_u232C__u2585_/* $VF was: spr⌬▅ */(sprfgja);
      }
   }
}
