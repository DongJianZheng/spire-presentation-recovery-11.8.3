package com.spire.presentation.packages;

public class sprflq extends sprxjq {
   private spryrq spr_u203C_;
   public static final String spr_u201D_ = "loca";
   public static final String spr_u2031_ = "loca";

   public sprflq(sprxsq sprxsq) {
      super(sprxsq);
   }

   @Override
   public void spr_u232E__u252E_/* $VF was: spr⌮┮ */(byte[][] abyte, long[] along, long[] along1) {
      if (!this.spr_u2447__u252E_/* $VF was: spr⑇┮ */()) {
         super.spr_u232E__u252E_/* $VF was: spr⌮┮ */(abyte, along, along1);
      }

      int i = 0;
      switch (this.spr_u251D__u252E_/* $VF was: spr┝┮ */().spr_uFE3B__u252E_/* $VF was: spr︻┮ */().spr_u2122__u252D_/* $VF was: spr™┭ */()) {
         case 0:

            int b1 = 2;
            break;
         case 1:
            int b0 = 4;
      }

      sprpdja sprpdja = new sprpdja();
      sprmnq sprmnq = new sprmnq(sprpdja, true);

      try {
         int a;
         for (int k = a = 0; k < this.spr_u2121__u251E_/* $VF was: spr℡┞ */().spr_u2593__u00AC_/* $VF was: spr▓¬ */(); k = ++a) {
            switch (this.spr_u251D__u252E_/* $VF was: spr┝┮ */().spr_uFE3B__u252E_/* $VF was: spr︻┮ */().spr_u2122__u252D_/* $VF was: spr™┭ */()) {
               case 0:

                  sprmnq.spr_u252E__u252E_/* $VF was: spr┮┮ */((short)((this.spr_u2121__u251E_/* $VF was: spr℡┞ */().spr_u2534_/* $VF was: spr┴ */(a) & 4294967295L) / 2L));
                  break;
               case 1:
                  sprmnq.spr_u2536__u2517_/* $VF was: spr┶┗ */((int)(this.spr_u2121__u251E_/* $VF was: spr℡┞ */().spr_u2534_/* $VF was: spr┴ */(a) & 4294967295L));
            }
         }

         this.spr_u215E__u252E_/* $VF was: spr⅞┮ */(sprmnq, sprpdja, abyte, along, along1);
      } finally {
         if (sprmnq != null) {
            sprmnq.dispose();
         }
      }
   }

   public spryrq spr_u2121__u251E_/* $VF was: spr℡┞ */() {
      this.spr_u251A__u252E_/* $VF was: spr┚┮ */();
      return this.spr_u203C_;
   }

   @Override
   public void spr_u2019__u252D_/* $VF was: spr’┭ */(sprinq sprinq) {
      super.spr_u2019__u252D_/* $VF was: spr’┭ */(sprinq);
      if (!this.spr_u2447__u252E_/* $VF was: spr⑇┮ */()) {
         sprflq sprflq;
         label48: {
            try {
               sprinq.spr_u233C__u252D_/* $VF was: spr⌼┭ */(this.spr_u257B__u00A7_/* $VF was: spr╻§ */() & 4294967295L);
            } catch (Exception exception2) {
               sprflq = this;
               exception2.printStackTrace();
               break label48;
            }

            sprflq = this;
         }

         int a = sprflq.spr_u251D__u252E_/* $VF was: spr┝┮ */().spr_u2593__u252E_/* $VF was: spr▓┮ */().spr_u2509__u00AE_/* $VF was: spr┉® */() & 65535;
         int ax = this.spr_u251D__u252E_/* $VF was: spr┝┮ */().spr_uFE3B__u252E_/* $VF was: spr︻┮ */().spr_u2122__u252D_/* $VF was: spr™┭ */();
         this.spr_u203C_ = new spryrq(a + 1);
         int axx;
         if (ax == 0) {
            for (int k = axx = 0; k < a + 1; k = ++axx) {
               try {
                  this.spr_u203C_.spr_u322B__u20E1__u251F_/* $VF was: spr㈫⃡┟ */((sprinq.spr_u201C__u2514_/* $VF was: spr“└ */() & 65535 & 4294967295L) * 2L);
               } catch (Exception exception1) {
                  exception1.printStackTrace();
               }
            }
         } else {
            for (int l = axx = 0; l < a + 1; l = ++axx) {
               try {
                  this.spr_u203C_.spr_u322B__u20E1__u251F_/* $VF was: spr㈫⃡┟ */(sprinq.spr_u00AC__u2518_/* $VF was: spr¬┘ */());
               } catch (Exception exception) {
                  exception.printStackTrace();
               }
            }
         }
      } else {
         this.spr_u203C_ = new spryrq(1);
      }
   }

   public sprflq(sprelq sprelq, long i, long j, long k) {
      super(sprelq, i, j, k);
   }

   @Override
   public void spr_u2547__u252E_/* $VF was: spr╇┮ */(sprinq sprinq) {
      super.spr_u2547__u252E_/* $VF was: spr╇┮ */(sprinq);
   }
}
