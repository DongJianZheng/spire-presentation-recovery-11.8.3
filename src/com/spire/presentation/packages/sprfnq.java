package com.spire.presentation.packages;

public class sprfnq extends sprxjq {
   private short[] spr_u2026_;
   private sprnrq spr_u203C_;
   public static final String spr_u201D_ = "hmtx";
   public static final String spr_u2031_ = "hmtx";

   @Override
   public boolean spr_u233E__u252E_/* $VF was: spr⌾┮ */() {
      int i = 1;
      int a = this.spr_u251D__u252E_/* $VF was: spr┝┮ */().spr_u2031__u252D_/* $VF was: spr‱┭ */().spr_u2535__u252C_/* $VF was: spr┵┬ */() & 65535;
      if (this.spr_u203C_.spr_u2593__u00AC_/* $VF was: spr▓¬ */() != a) {
         i = 0;
      }

      int ax = (this.spr_u251D__u252E_/* $VF was: spr┝┮ */().spr_u2593__u252E_/* $VF was: spr▓┮ */().spr_u2509__u00AE_/* $VF was: spr┉® */() & 65535)
         - (this.spr_u251D__u252E_/* $VF was: spr┝┮ */().spr_u2031__u252D_/* $VF was: spr‱┭ */().spr_u2535__u252C_/* $VF was: spr┵┬ */() & 65535);
      if (this.spr_u2026_.length != ax) {
         i = 0;
      }

      return i != 0;
   }

   public int spr_u322F__u20E0__u252E_/* $VF was: spr㈯⃠┮ */() {
      int i = 0;
      if (this.spr_u203C_.spr_u2593__u00AC_/* $VF was: spr▓¬ */() > 0) {
         i = this.spr_u203C_.spr_u2534_/* $VF was: spr┴ */(0).spr_u201D_;
      }

      return i;
   }

   public sprnrq spr_u2509__u252E_/* $VF was: spr┉┮ */() {
      this.spr_u251A__u252E_/* $VF was: spr┚┮ */();
      return this.spr_u203C_;
   }

   public sprfnq(sprxsq sprxsq) {
      super(sprxsq);
   }

   public sprfnq(sprelq sprelq, long i, long j, long k) {
      super(sprelq, i, j, k);
   }

   @Override
   public void spr_u2019__u252D_/* $VF was: spr’┭ */(sprinq sprinq) {
      super.spr_u2019__u252D_/* $VF was: spr’┭ */(sprinq);
      if (!this.spr_u2447__u252E_/* $VF was: spr⑇┮ */()) {
         sprfnq sprfnq;
         label56: {
            try {
               sprinq.spr_u233C__u252D_/* $VF was: spr⌼┭ */(this.spr_u257B__u00A7_/* $VF was: spr╻§ */() & 4294967295L);
            } catch (Exception exception3) {
               sprfnq = this;
               exception3.printStackTrace();
               break label56;
            }

            sprfnq = this;
         }

         int a = sprfnq.spr_u251D__u252E_/* $VF was: spr┝┮ */().spr_u2031__u252D_/* $VF was: spr‱┭ */().spr_u2535__u252C_/* $VF was: spr┵┬ */() & 65535;
         int i1 = 0;
         this.spr_u203C_ = new sprnrq(a);

         for (int ax = 0; i1 < a; i1 = ++ax) {
            try {
               this.spr_u203C_.spr_u2023__u252E_/* $VF was: spr‣┮ */(new sprwpq(sprinq.spr_u201C__u2514_/* $VF was: spr“└ */(), sprinq.spr_u2592__u2503_/* $VF was: spr▒┃ */()));
            } catch (Exception exception2) {
               exception2.printStackTrace();
            }
         }

         int l;
         if ((
               l = (this.spr_u251D__u252E_/* $VF was: spr┝┮ */().spr_u2593__u252E_/* $VF was: spr▓┮ */().spr_u2509__u00AE_/* $VF was: spr┉® */() & 65535)
                  - (this.spr_u251D__u252E_/* $VF was: spr┝┮ */().spr_u2031__u252D_/* $VF was: spr‱┭ */().spr_u2535__u252C_/* $VF was: spr┵┬ */() & 65535)
            )
            >= 0) {
            int j1 = 0;
            short[] ashort1 = new short[l];
            boolean flag1 = true;
            this.spr_u2026_ = ashort1;

            for (int ax = 0; j1 < l; j1 = ++ax) {
               try {
                  if (sprinq.spr_u2502__u252D_/* $VF was: spr│┭ */()) {
                     return;
                  }
               } catch (Exception exception1) {
                  exception1.printStackTrace();
               }

               try {
                  this.spr_u2026_[ax] = sprinq.spr_u2022__u252E_/* $VF was: spr•┮ */();
               } catch (Exception exception) {
                  exception.printStackTrace();
               }
            }
         }
      } else {
         this.spr_u203C_ = new sprnrq();
         short[] ashort = new short[0];
         boolean flag = true;
         this.spr_u2026_ = ashort;
      }
   }

   public short[] spr_u250E__u252D_/* $VF was: spr┎┭ */() {
      this.spr_u251A__u252E_/* $VF was: spr┚┮ */();
      return this.spr_u2026_;
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void spr_u232E__u252E_/* $VF was: spr⌮┮ */(byte[][] abyte, long[] along, long[] along1) {
      if (this.spr_u2447__u252E_/* $VF was: spr⑇┮ */()) {
         sprpdja sprpdja = new sprpdja();
         boolean flag = false /* VF: Semaphore variable */;

         sprpdja sprpdjax;
         label144: {
            try {
               flag = true;
               sprmnq a = new sprmnq(sprpdja, true);
               boolean flag1 = false /* VF: Semaphore variable */;

               try {
                  flag1 = true;

                  int ax;
                  for (int i1 = ax = 0; i1 < this.spr_u203C_.spr_u2593__u00AC_/* $VF was: spr▓¬ */(); i1 = ax) {
                     sprwpq sprwpq = this.spr_u203C_.spr_u2534_/* $VF was: spr┴ */(ax);
                     a.spr_u251B__u2517_/* $VF was: spr┛┗ */(sprwpq.spr_u201D_);
                     ax++;
                     a.spr_u252E__u252E_/* $VF was: spr┮┮ */(sprwpq.spr_u2031_);
                  }

                  short[] ashort = this.spr_u2026_;
                  int k = this.spr_u2026_.length;

                  int axx;
                  for (int l = axx = 0; l < k; l = axx) {
                     a.spr_u2551__u252E_/* $VF was: spr║┮ */(ashort[axx++]);
                  }

                  this.spr_u215E__u252E_/* $VF was: spr⅞┮ */(a, sprpdja, abyte, along, along1);
                  flag1 = false;
               } finally {
                  if (flag1) {
                     if (a != null) {
                        a.dispose();
                     }
                  }
               }

               if (a != null) {
                  sprpdjax = sprpdja;
                  a.dispose();
                  flag = false;
                  break label144;
               }

               flag = false;
            } finally {
               if (flag) {
                  if (sprpdja != null) {
                     sprpdja.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
                  }
               }
            }

            sprpdjax = sprpdja;
         }

         if (sprpdjax != null) {
            sprpdja.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
            return;
         }
      } else {
         super.spr_u232E__u252E_/* $VF was: spr⌮┮ */(abyte, along, along1);
      }
   }

   @Override
   public void spr_u2547__u252E_/* $VF was: spr╇┮ */(sprinq sprinq) {
      super.spr_u2547__u252E_/* $VF was: spr╇┮ */(sprinq);
   }
}
