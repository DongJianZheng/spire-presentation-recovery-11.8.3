package com.spire.presentation.packages;

@sprtea
public class sprllp extends sprbso {
   private sprzhp spr_u2026_;
   @sprtea
   public sprpfp spr_u203C_;
   @sprtea
   public sprpfp spr_u201D_;
   @sprtea
   public sprfjp[] spr_u2031_;

   @Override
   public void spr_u2103__u2525_/* $VF was: spr℃┥ */(sprur sprur, int i, int j) {
      sprzhp sprzhp = this.spr_u251C__u251E_/* $VF was: spr├┞ */();
      int k = sprur.spr_u2593__u00AC_/* $VF was: spr▓¬ */() - 1;

      int l;
      for (int i2 = l = 0; i2 < k; i2 = ++l) {
         short short1 = 0;
         short[] ashort2 = new short[1];
         boolean flag = true;
         ashort2[0] = short1;
         short[] ashort = ashort2;
         int i1 = sprur.spr_u2521__u00A9_/* $VF was: spr┡© */(l, ashort);
         short1 = ashort[0];
         int j1;
         if (sprzhp.spr_u2520__u2525_/* $VF was: spr┠┥ */(i1) > -1 && (j1 = this.spr_u201D_.spr_u2447__u2525_/* $VF was: spr⑇┥ */(i1)) > -1) {
            short short2 = 0;
            short[] ashort3 = new short[1];
            flag = true;
            ashort3[0] = short2;
            short[] ashort1 = ashort3;
            int k1 = sprur.spr_u2521__u00A9_/* $VF was: spr┡© */(l + 1, ashort1);
            short2 = ashort1[0];
            int l1;
            if ((l1 = this.spr_u203C_.spr_u2447__u2525_/* $VF was: spr⑇┥ */(k1)) > -1) {
               sprezo sprezox = this.spr_u2031_[j1].spr_u2031_[l1].spr_u2031_;
               sprezo sprezox__local39_23 = this.spr_u2031_[j1].spr_u2031_[l1].spr_u201D_;
               if (sprezox__local39_23 != null) {
                  sprur.spr_u2120__u00AC_/* $VF was: spr℠¬ */(l, sprezox__local39_23.spr_u2021_, sprezox__local39_23.spr_u201C_);
                  sprur.spr_u2517__u00AC_/* $VF was: spr┗¬ */(l, sprezox__local39_23.spr_u2022_, (short)0);
               }

               if (sprezox__local39_23 != null) {
                  sprur.spr_u2120__u00AC_/* $VF was: spr℠¬ */(l + 1, sprezox__local39_23.spr_u2021_, sprezox__local39_23.spr_u201C_);
                  sprur.spr_u2517__u00AC_/* $VF was: spr┗¬ */(l + 1, sprezox__local39_23.spr_u2022_, (short)0);
               }
            }
         }
      }
   }

   public sprzhp spr_u251C__u251E_/* $VF was: spr├┞ */() {
      return this.spr_u2026_;
   }

   @Override
   public int spr_u25CD__u251C_/* $VF was: spr◍├ */(int i, int j) {
      int k = i;
      int l;
      if (this.spr_u251C__u251E_/* $VF was: spr├┞ */().spr_u2520__u2525_/* $VF was: spr┠┥ */(k) > -1 && (l = this.spr_u201D_.spr_u2447__u2525_/* $VF was: spr⑇┥ */(k)) > -1) {
         int i1 = j;
         int j1;
         if ((j1 = this.spr_u203C_.spr_u2447__u2525_/* $VF was: spr⑇┥ */(i1)) > -1) {
            sprezo sprezox = this.spr_u2031_[l].spr_u2031_[j1].spr_u2031_;
            sprezo sprezox__local67_20 = this.spr_u2031_[l].spr_u2031_[j1].spr_u201D_;
            if (sprezox__local67_20 != null) {
               return sprezox__local67_20.spr_u2022_;
            }

            if (sprezox__local67_20 != null) {
               return sprezox__local67_20.spr_u2022_;
            }
         }
      }

      return 0;
   }

      public sprllp(com.spire.presentation.packages.sprfjp[] arg0, com.spire.presentation.packages.sprpfp arg1, com.spire.presentation.packages.sprpfp arg2) {
      super();
      this.spr_u2031_ = arg0;
      this.spr_u201D_ = arg1;
      this.spr_u203C_ = arg2;
      return;
   }


   public void spr_u2544__u2525_/* $VF was: spr╄┥ */(sprzhp sprzhp) {
      this.spr_u2026_ = sprzhp;
   }
}
