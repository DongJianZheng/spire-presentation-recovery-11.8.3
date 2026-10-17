package com.spire.presentation.packages;

@sprtea
public class sprobn implements sprup {
   private int spr_u2026_;
   private int spr_u203C_;
   private byte[] spr_u201D_;
   private int spr_u2031_;

   @Override
   public int spr_u222B__u00AC_/* $VF was: spr∫¬ */() {
      return this.spr_u2031_;
   }

   

   @Override
   public int spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() {
      return this.spr_u2026_;
   }

   public void spr_u2587__u2506_/* $VF was: spr▇┆ */(int i, int j, byte k, byte l, byte i1) {
      int j1 = (j * this.spr_u2031_ + i) * 4 + 54;
      this.spr_u201D_[j1] = (byte)k;
      this.spr_u201D_[j1 + 1] = (byte)l;
      this.spr_u201D_[j1 + 2] = (byte)i1;
      this.spr_u201D_[j1 + 3] = -1;
   }

   @Override
   public byte[] spr_u2556__u00A9_/* $VF was: spr╖© */() {
      return this.spr_u201D_;
   }


   public sprobn(int arg0, int arg1) {
      super();
      this.spr_u2026_ = arg0;
      this.spr_u2031_ = arg1;
      int recoveredValue0 = ((com.spire.presentation.packages.sprobn)(this)).spr_u222B__u00AC_();
      int recoveredValue1 = ((com.spire.presentation.packages.sprobn)(this)).spr_u2525__uFEFF__u2014_();
      int recoveredValue2 = (recoveredValue0 * recoveredValue1);
      int recoveredValue3 = (recoveredValue2 * 4);
      int recoveredValue4 = (recoveredValue3 + 54);
      this.spr_u203C_ = recoveredValue4;
      int recoveredValue5 = ((com.spire.presentation.packages.sprobn)(this)).spr_u203C_;
      byte[] recoveredValue6 = new byte[recoveredValue5];
      this.spr_u201D_ = recoveredValue6;
      this.spr_u2120__u2506_();
      return;
   }

   private void spr_u2120__u2506_() {
      com.spire.presentation.packages.sprpdja recoveredValue2 = new com.spire.presentation.packages.sprpdja((byte[])((((com.spire.presentation.packages.sprobn)(this)).spr_u201D_)));
      com.spire.presentation.packages.sprpdja recoveredValue3 = recoveredValue2;
      com.spire.presentation.packages.sprfgja recoveredValue5 = new com.spire.presentation.packages.sprfgja((com.spire.presentation.packages.spreen)(recoveredValue3));
      com.spire.presentation.packages.sprfgja recoveredValue6 = recoveredValue5;
      int recoveredValue26;
      int recoveredValue27;
      tryExitrecoveredValue7: {
try {
         int recoveredValue8 = 0;
         int recoveredValue9 = 0;
         ((com.spire.presentation.packages.sprfgja)(recoveredValue6)).spr_u00AE__u2503_((byte)((byte)(66)));
         ((com.spire.presentation.packages.sprfgja)(recoveredValue6)).spr_u00AE__u2503_((byte)((byte)(77)));
         int recoveredValue10 = ((com.spire.presentation.packages.sprobn)(this)).spr_u203C_;
         int recoveredValue11 = recoveredValue10;
         ((com.spire.presentation.packages.sprfgja)(recoveredValue6)).spr_u2536__u2517_((int)(recoveredValue10));
         int recoveredValue12 = 0;
         ((com.spire.presentation.packages.sprfgja)(recoveredValue6)).spr_u2536__u2517_((int)(0));
         int recoveredValue13 = 54;
         ((com.spire.presentation.packages.sprfgja)(recoveredValue6)).spr_u2536__u2517_((int)(54));
         int recoveredValue14 = 40;
         ((com.spire.presentation.packages.sprfgja)(recoveredValue6)).spr_u2536__u2517_((int)(40));
         int recoveredValue15 = ((com.spire.presentation.packages.sprobn)(this)).spr_u222B__u00AC_();
         int recoveredValue16 = recoveredValue15;
         ((com.spire.presentation.packages.sprfgja)(recoveredValue6)).spr_u2536__u2517_((int)(recoveredValue15));
         int recoveredValue17 = ((com.spire.presentation.packages.sprobn)(this)).spr_u2525__uFEFF__u2014_();
         int recoveredValue18 = recoveredValue17;
         int recoveredValue19 = -(recoveredValue17);
         ((com.spire.presentation.packages.sprfgja)(recoveredValue6)).spr_u2536__u2517_((int)(recoveredValue19));
         int recoveredValue20 = 1;
         ((com.spire.presentation.packages.sprfgja)(recoveredValue6)).spr_u252E__u252E_((short)((short)(1)));
         int recoveredValue21 = 32;
         ((com.spire.presentation.packages.sprfgja)(recoveredValue6)).spr_u252E__u252E_((short)((short)(32)));
         int recoveredValue22 = 0;
         ((com.spire.presentation.packages.sprfgja)(recoveredValue6)).spr_u2536__u2517_((int)(0));
         int recoveredValue23 = 0;
         ((com.spire.presentation.packages.sprfgja)(recoveredValue6)).spr_u2536__u2517_((int)(0));
         ((com.spire.presentation.packages.sprfgja)(recoveredValue6)).spr_u2536__u2517_((int)(recoveredValue23));
         ((com.spire.presentation.packages.sprfgja)(recoveredValue6)).spr_u2536__u2517_((int)(recoveredValue23));
         ((com.spire.presentation.packages.sprfgja)(recoveredValue6)).spr_u2536__u2517_((int)(recoveredValue23));
         ((com.spire.presentation.packages.sprfgja)(recoveredValue6)).spr_u2536__u2517_((int)(recoveredValue23));
         recoveredValue26 = (int)(recoveredValue21);
recoveredValue27 = (int)(recoveredValue23);
         break tryExitrecoveredValue7;
      } catch (java.lang.Throwable recoveredValue25) {
         if (recoveredValue6 == null) {
            throw recoveredValue25;
         } else {
            ((com.spire.presentation.packages.sprfgja)(recoveredValue6)).spr_u222C__uFEFF__u2014_();
            throw recoveredValue25;
         }
      }
      }
      if (!(recoveredValue6 == null)) {
         ((com.spire.presentation.packages.sprfgja)(recoveredValue6)).spr_u222C__uFEFF__u2014_();
         return;
      }
      return;
   }
}
