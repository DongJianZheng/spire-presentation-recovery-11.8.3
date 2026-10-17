package com.spire.presentation.packages;

public class sprjay implements sprjha, sprkq {
   private boolean spr_u203C_;
   private boolean spr_u201D_;
   private boolean spr_u2031_;

   public void spr_u2583__u2585_/* $VF was: spr▃▅ */(boolean i) {
      this.spr_u2031_ = (boolean)i;
   }

   public void spr_u2523__u2586_/* $VF was: spr┣▆ */(boolean i) {
      this.spr_u203C_ = (boolean)i;
   }

   public boolean spr_u257F__u2586_/* $VF was: spr╿▆ */(sprjay sprjay) {
      if (this.spr_u253F__u2585_/* $VF was: spr┿▅ */() != sprjay.spr_u253F__u2585_/* $VF was: spr┿▅ */()) {
         return false;
      } else {
         return this.spr_u2582__u2585_/* $VF was: spr▂▅ */() != sprjay.spr_u2582__u2585_/* $VF was: spr▂▅ */()
            ? false
            : this.spr_u201C__u2586_/* $VF was: spr“▆ */() == sprjay.spr_u201C__u2586_/* $VF was: spr“▆ */();
      }
   }

   public boolean spr_u2582__u2585_/* $VF was: spr▂▅ */() {
      return this.spr_u201D_;
   }

   public void spr_u2544__u2585_/* $VF was: spr╄▅ */(boolean i) {
      this.spr_u201D_ = (boolean)i;
   }

   public void spr_u232C__u2585_/* $VF was: spr⌬▅ */(sprfgja sprfgja) throws Exception {
      int i = 0;
      if (this.spr_u253F__u2585_/* $VF was: spr┿▅ */()) {
         i |= 1;
      }

      if (this.spr_u2582__u2585_/* $VF was: spr▂▅ */()) {
         i |= 2;
      }

      if (this.spr_u201C__u2586_/* $VF was: spr“▆ */()) {
         i |= 4;
      }

      sprfgja.spr_u251B__u2517_/* $VF was: spr┛┗ */(i);
   }

   @Override
   public Object spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      return new sprjay(this.spr_u253F__u2585_/* $VF was: spr┿▅ */(), this.spr_u2582__u2585_/* $VF was: spr▂▅ */(), this.spr_u201C__u2586_/* $VF was: spr“▆ */());
   }

   public sprjay() {
      this.spr_u2523__u2586_/* $VF was: spr┣▆ */(false);
      this.spr_u2544__u2585_/* $VF was: spr╄▅ */(false);
      this.spr_u2583__u2585_/* $VF was: spr▃▅ */(false);
   }

   public boolean spr_u253F__u2585_/* $VF was: spr┿▅ */() {
      return this.spr_u203C_;
   }

   public void spr_u2590__u2584_/* $VF was: spr▐▄ */(sprujo sprujo) throws Exception {
      short a;
      this.spr_u2523__u2586_/* $VF was: spr┣▆ */(((a = sprujo.spr_u2592__u2503_/* $VF was: spr▒┃ */()) & 1) != 0);
      this.spr_u2544__u2585_/* $VF was: spr╄▅ */((a & 2) != 0);
      this.spr_u2583__u2585_/* $VF was: spr▃▅ */((a & 4) != 0);
   }

   public sprjay(boolean i, boolean j, boolean k) {
      this.spr_u2523__u2586_/* $VF was: spr┣▆ */((boolean)i);
      this.spr_u2544__u2585_/* $VF was: spr╄▅ */((boolean)j);
      this.spr_u2583__u2585_/* $VF was: spr▃▅ */((boolean)k);
   }

   public sprjay(sprujo sprujo) throws Exception {
      this.spr_u2590__u2584_/* $VF was: spr▐▄ */(sprujo);
   }

   public int spr_u2339_/* $VF was: spr⌹ */() {
      return 2;
   }

   public boolean spr_u201C__u2586_/* $VF was: spr“▆ */() {
      return this.spr_u2031_;
   }
}
