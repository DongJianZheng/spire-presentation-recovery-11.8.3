package com.spire.presentation.packages;

public class sprimq implements sprxia, spruha {
   private sprjlq spr_u2020_;
   private Object spr_u2026_ = new Object();
   private sprbtq spr_u203C_;
   private sprggr spr_u201D_;
   private spralq spr_u2031_;

   @Override
   public sprver spr_u2103__u00A9_/* $VF was: spr℃© */(char i) {
      String s = this.spr_u215F__u252E_/* $VF was: spr⅟┮ */().spr_u2534_/* $VF was: spr┴ */(i);
      return new sprzzq(s);
   }

   @Override
   public sprver spr_u3020__u00A9_/* $VF was: spr〠© */(sprika sprika, char i) {
      throw new UnsupportedOperationException();
   }

   @Override
   public char spr_u2122__u2122_/* $VF was: spr™™ */(sprver sprver) {
      return sprver instanceof sprzzq ? (char)this.spr_u222D__u252E_/* $VF was: spr∭┮ */().spr_u250F__u252C_/* $VF was: spr┏┬ */(((sprzzq)sprver).spr_u2540_/* $VF was: spr╀ */()) : '\u0000';
   }

   @Override
   public spralq spr_u222B__u00AE_/* $VF was: spr∫® */() {
      if (this.spr_u2031_ == null) {
         int j = 0;
         this.spr_u2031_ = new spralq();

         for (int a = 0; j < 256; j = ++a) {
            if (this.spr_u215F__u252E_/* $VF was: spr⅟┮ */().spr_u2534_/* $VF was: spr┴ */(a) != null
               && !this.spr_u2031_.containsKey(this.spr_u215F__u252E_/* $VF was: spr⅟┮ */().spr_u2534_/* $VF was: spr┴ */(a))) {
               this.spr_u2031_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(this.spr_u215F__u252E_/* $VF was: spr⅟┮ */().spr_u2534_/* $VF was: spr┴ */(a), a);
            }
         }
      }

      return this.spr_u2031_;
   }

   public sprimq(sprbtq sprbtq) {
      this.spr_u2020_ = new sprjlq();
      this.spr_u203C_ = sprbtq;
   }

   @Override
   public sprver spr_u2243__u00AE_/* $VF was: spr≃® */(char i) {
      String[] a;
      int j = (a = this.spr_u222D__u252E_/* $VF was: spr∭┮ */().spr_u2476__u252C_/* $VF was: spr⑶┬ */(i)).length;

      int ax;
      for (int l = ax = 0; l < j; l = ++ax) {
         String s = a[ax];
         if (this.spr_u222B__u00AE_/* $VF was: spr∫® */().containsKey(s) && (Integer)this.spr_u222B__u00AE_/* $VF was: spr∫® */().get(s) != 0) {
            return new sprzzq(s);
         }
      }

      return sprzzq.spr_u2031_;
   }

   public sprjlq spr_u215F__u252E_/* $VF was: spr⅟┮ */() {
      return this.spr_u2020_;
   }

   public void spr_u2545__u252E_/* $VF was: spr╅┮ */(sprggr sprggr) {
      this.spr_u201D_ = sprggr;
   }

   public sprggr spr_u222D__u252E_/* $VF was: spr∭┮ */() {
      sprimq sprimq;
      if (this.spr_u201D_ == null) {
         synchronized (this.spr_u2026_) {
            if (this.spr_u201D_ == null) {
               this.spr_u201D_ = sprizq.spr_u232C__u2527_/* $VF was: spr⌬┧ */();
            }
         }

         sprimq = this;
      } else {
         sprimq = this;
      }

      return sprimq.spr_u201D_;
   }

   @Override
   public void spr_u233C__u00AE_/* $VF was: spr⌼® */(int i, char j) {
      throw new UnsupportedOperationException();
   }
}
