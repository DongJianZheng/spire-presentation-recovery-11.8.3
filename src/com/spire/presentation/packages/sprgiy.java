package com.spire.presentation.packages;

@sprtea
public class sprgiy extends sprccy {
   private sprhxx[] spr_u201D_;
   public static final int spr_u2031_ = 4010;

   @Override
   public void spr_u2590__u2584_/* $VF was: spr▐▄ */(sprujo sprujo) throws Exception {
      int i = this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2031__u2013_/* $VF was: spr‱– */();
      sprvrx sprvrx = new sprvrx();

      for (int j = i; j > 0; j = i) {
         sprhxx a = new sprhxx();
         a.spr_u2590__u2584_/* $VF was: spr▐▄ */(sprujo);
         i -= a.spr_u252F__u2013_/* $VF was: spr┯– */();
         sprvrx.add(a);
      }

      if (sprvrx.size() > 0) {
         this.spr_u201D_ = (sprhxx[])sprvrx.toArray();
      }
   }

   @Override
   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      int i = 0;

      int a;
      for (int k = a = 0; k < this.spr_u201D_.length; k = a) {
         sprhxx sprhxx = this.spr_u201D_[a];
         a++;
         i += sprhxx.spr_u252F__u2013_/* $VF was: spr┯– */();
      }

      return i;
   }

   public boolean spr_u250A__u2013_/* $VF was: spr┊– */() {
      if (this.spr_u201D_ == null) {
         return true;
      }

      if (this.spr_u201D_.length < 1) {
         return true;
      }

      int a;
      for (int j = a = 0; j < this.spr_u201D_.length; j = ++a) {
         if (!this.spr_u201D_[a].spr_u2328__u2586_/* $VF was: spr⌨▆ */().spr_u250A__u2013_/* $VF was: spr┊– */()) {
            return false;
         }
      }

      return true;
   }

   public sprhxx[] spr_u322E__u20DE__u2586_/* $VF was: spr㈮⃞▆ */() {
      return this.spr_u201D_;
   }

   public sprgiy(sprfgy sprfgy) {
      super(sprfgy);
      sprhxx[] asprhxx = new sprhxx[1];
      boolean flag = true;
      boolean flag1 = false;
      asprhxx[0] = new sprhxx();
      this.spr_u201D_ = asprhxx;
      this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2585__u06E9_/* $VF was: spr▅۩ */(4010);
   }

   public void spr_u2449__u2586_/* $VF was: spr⑉▆ */() {
      if (this.spr_u201D_ != null && this.spr_u201D_.length >= 2) {
         sprvrx sprvrx = new sprvrx();
         sprhxx sprhxx = this.spr_u201D_[0];
         sprvrx.add(sprhxx);
         int a = 1;

         for (int l = a; l < this.spr_u201D_.length; l = ++a) {
            if (this.spr_u201D_[a].spr_u25CF__u2586_/* $VF was: spr●▆ */(sprhxx)) {
               sprhxx.spr_u25A5__u2585_/* $VF was: spr▥▅ */((sprhxx.spr_u2593__u00AC_/* $VF was: spr▓¬ */() & 4294967295L) + (this.spr_u201D_[a].spr_u2593__u00AC_/* $VF was: spr▓¬ */() & 4294967295L));
            } else {
               sprhxx = this.spr_u201D_[a];
               sprvrx.add(sprhxx);
            }
         }

         sprhxx[] asprhxx1 = new sprhxx[sprvrx.size()];
         boolean flag = true;
         sprhxx[] asprhxx = asprhxx1;

         int ax;
         for (int k = ax = 0; k < asprhxx.length; k = ax) {
            int i1 = ax;
            sprhxx sprhxxx = (sprhxx)sprvrx.get(ax);
            ax++;
            asprhxx[i1] = sprhxxx;
         }

         this.spr_u201D_ = asprhxx;
      }
   }

   public void spr_u2447__u2585_/* $VF was: spr⑇▅ */(sprhxx[] asprhxx) {
      this.spr_u201D_ = asprhxx;
   }

   @Override
   public void spr_u232C__u2585_/* $VF was: spr⌬▅ */(sprfgja sprfgja) throws Exception {
      int a;
      for (int j = a = 0; j < this.spr_u201D_.length; j = a) {
         this.spr_u201D_[a++].spr_u232C__u2585_/* $VF was: spr⌬▅ */(sprfgja);
      }
   }
}
