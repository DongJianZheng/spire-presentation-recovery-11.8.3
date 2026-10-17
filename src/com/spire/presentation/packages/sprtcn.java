package com.spire.presentation.packages;

@sprtea
public class sprtcn implements sprup {
   private int spr_u00B6_;
   private byte[] spr_u201C_;
   private int spr_u2018_;
   private int spr_u2020_;
   private int spr_u2026_;
   private int spr_u203C_ ;
   private int spr_u201D_;
   private int spr_u2031_;

   @Override
   public int spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() {
      return this.spr_u2031_;
   }

   

   @Override
   public byte[] spr_u2556__u00A9_/* $VF was: spr╖© */() {
      return this.spr_u201C_;
   }

   

   public void spr_u2587__u2506_/* $VF was: spr▇┆ */(int i, int j, byte k, byte l, byte i1) {
      int j1 = (j * this.spr_u2018_ + i) * 3 + j * this.spr_u00B6_ + this.spr_u203C_;
      this.spr_u201C_[j1] = (byte)k;
      this.spr_u201C_[j1 + 1] = (byte)l;
      this.spr_u201C_[j1 + 2] = (byte)i1;
   }

   @Override
   public int spr_u222B__u00AC_/* $VF was: spr∫¬ */() {
      return this.spr_u2018_;
   }


   public sprtcn(int arg0, int arg1, int arg2) {
      super();
      this.spr_u203C_ = 54;
      this.spr_u2026_ = 96;
      this.spr_u2031_ = arg0;
      this.spr_u2018_ = arg1;
      int recoveredValue0 = (3 * arg1);
      int recoveredValue1 = (recoveredValue0 % 4);
      int recoveredValue2 = (4 - recoveredValue1);
      int recoveredValue3 = (recoveredValue2 % 4);
      this.spr_u00B6_ = recoveredValue3;
      int recoveredValue4 = (arg1 * arg0);
      int recoveredValue5 = (recoveredValue4 * 3);
      int recoveredValue6 = ((com.spire.presentation.packages.sprtcn)(this)).spr_u00B6_;
      int recoveredValue7 = (arg0 * recoveredValue6);
      int recoveredValue8 = (recoveredValue5 + recoveredValue7);
      this.spr_u201D_ = recoveredValue8;
      int recoveredValue9 = (arg1 * arg0);
      int recoveredValue10 = (recoveredValue9 * 3);
      int recoveredValue11 = ((com.spire.presentation.packages.sprtcn)(this)).spr_u00B6_;
      int recoveredValue12 = (arg0 * recoveredValue11);
      int recoveredValue13 = (recoveredValue10 + recoveredValue12);
      int recoveredValue14 = ((com.spire.presentation.packages.sprtcn)(this)).spr_u203C_;
      int recoveredValue15 = (recoveredValue13 + recoveredValue14);
      this.spr_u2020_ = recoveredValue15;
      this.spr_u2026_ = arg2;
      int recoveredValue16 = ((com.spire.presentation.packages.sprtcn)(this)).spr_u2020_;
      byte[] recoveredValue17 = new byte[recoveredValue16];
      this.spr_u201C_ = recoveredValue17;
      this.spr_u2120__u2506_();
      return;
   }

   public sprtcn(int arg0, int arg1) {
      this((int)(arg0), (int)(arg1), (int)(96));
      return;
   }

   private void spr_u2120__u2506_() {
      com.spire.presentation.packages.sprpdja recoveredValue2 = new com.spire.presentation.packages.sprpdja((byte[])((((com.spire.presentation.packages.sprtcn)(this)).spr_u201C_)));
      com.spire.presentation.packages.sprpdja recoveredValue3 = recoveredValue2;
      com.spire.presentation.packages.sprfgja recoveredValue5 = new com.spire.presentation.packages.sprfgja((com.spire.presentation.packages.spreen)(recoveredValue3));
      com.spire.presentation.packages.sprfgja recoveredValue6 = recoveredValue5;
      int recoveredValue41;
      int recoveredValue42;
      int recoveredValue43;
      tryExitrecoveredValue7: {
try {
         int recoveredValue8 = 0;
         int recoveredValue9 = 0;
         ((com.spire.presentation.packages.sprfgja)(recoveredValue6)).spr_u00AE__u2503_((byte)((byte)(66)));
         ((com.spire.presentation.packages.sprfgja)(recoveredValue6)).spr_u00AE__u2503_((byte)((byte)(77)));
         int recoveredValue10 = ((com.spire.presentation.packages.sprtcn)(this)).spr_u2020_;
         int recoveredValue11 = recoveredValue10;
         ((com.spire.presentation.packages.sprfgja)(recoveredValue6)).spr_u2536__u2517_((int)(recoveredValue10));
         int recoveredValue12 = 0;
         ((com.spire.presentation.packages.sprfgja)(recoveredValue6)).spr_u2536__u2517_((int)(0));
         int recoveredValue13 = 54;
         ((com.spire.presentation.packages.sprfgja)(recoveredValue6)).spr_u2536__u2517_((int)(54));
         int recoveredValue14 = 40;
         ((com.spire.presentation.packages.sprfgja)(recoveredValue6)).spr_u2536__u2517_((int)(40));
         int recoveredValue15 = ((com.spire.presentation.packages.sprtcn)(this)).spr_u222B__u00AC_();
         int recoveredValue16 = recoveredValue15;
         ((com.spire.presentation.packages.sprfgja)(recoveredValue6)).spr_u2536__u2517_((int)(recoveredValue15));
         int recoveredValue17 = ((com.spire.presentation.packages.sprtcn)(this)).spr_u2525__uFEFF__u2014_();
         int recoveredValue18 = recoveredValue17;
         int recoveredValue19 = -(recoveredValue17);
         ((com.spire.presentation.packages.sprfgja)(recoveredValue6)).spr_u2536__u2517_((int)(recoveredValue19));
         int recoveredValue20 = 1;
         ((com.spire.presentation.packages.sprfgja)(recoveredValue6)).spr_u252E__u252E_((short)((short)(1)));
         int recoveredValue21 = 24;
         ((com.spire.presentation.packages.sprfgja)(recoveredValue6)).spr_u252E__u252E_((short)((short)(24)));
         int recoveredValue22 = 0;
         ((com.spire.presentation.packages.sprfgja)(recoveredValue6)).spr_u2536__u2517_((int)(0));
         int recoveredValue23 = ((com.spire.presentation.packages.sprtcn)(this)).spr_u201D_;
         int recoveredValue24 = recoveredValue23;
         ((com.spire.presentation.packages.sprfgja)(recoveredValue6)).spr_u2536__u2517_((int)(recoveredValue23));
         int recoveredValue25 = ((com.spire.presentation.packages.sprtcn)(this)).spr_u2026_;
         int recoveredValue26 = recoveredValue25;
         int recoveredValue27 = (100 * recoveredValue26);
         double recoveredValue28 = (double)(recoveredValue27);
         double recoveredValue29 = (recoveredValue28 / 2.54D);
         int recoveredValue30 = (int)(recoveredValue29);
         int recoveredValue31 = recoveredValue30;
         ((com.spire.presentation.packages.sprfgja)(recoveredValue6)).spr_u2536__u2517_((int)(recoveredValue30));
         int recoveredValue32 = (100 * recoveredValue26);
         double recoveredValue33 = (double)(recoveredValue32);
         double recoveredValue34 = (recoveredValue33 / 2.54D);
         int recoveredValue35 = (int)(recoveredValue34);
         int recoveredValue36 = recoveredValue35;
         ((com.spire.presentation.packages.sprfgja)(recoveredValue6)).spr_u2536__u2517_((int)(recoveredValue35));
         int recoveredValue37 = 0;
         ((com.spire.presentation.packages.sprfgja)(recoveredValue6)).spr_u2536__u2517_((int)(0));
         int recoveredValue38 = 0;
         ((com.spire.presentation.packages.sprfgja)(recoveredValue6)).spr_u2536__u2517_((int)(0));
         recoveredValue41 = (int)(recoveredValue21);
recoveredValue42 = (int)(recoveredValue38);
recoveredValue43 = (int)(recoveredValue26);
         break tryExitrecoveredValue7;
      } catch (java.lang.Throwable recoveredValue40) {
         if (recoveredValue6 == null) {
            throw recoveredValue40;
         } else {
            ((com.spire.presentation.packages.sprfgja)(recoveredValue6)).spr_u222C__uFEFF__u2014_();
            throw recoveredValue40;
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
