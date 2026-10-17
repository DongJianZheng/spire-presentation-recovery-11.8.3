package com.spire.presentation.packages;

import java.io.IOException;
import java.io.InputStream;
import java.util.Vector;

public class sprhxc extends sprtyc {
   public sprzk spr_u2031_ = null;

   public sprhxc(int i, Vector vector, sprzmd sprzmd) {
      super(i, vector, sprzmd);
   }

   @Override
   public void spr_u3027_(sprsj sprsj) throws IOException {
      if (!(sprsj instanceof sprzk)) {
         throw new spryad((short)80);
      }

      this.spr_u2591_/* $VF was: spr░ */(sprsj.spr_u2023__uFEFF__u2014_/* $VF was: spr‣﻿— */());
      this.spr_u2031_ = (sprzk)sprsj;
   }

   public sprta spr_u2517__u2023_/* $VF was: spr┗‣ */(sprkc sprkc, sprzuc sprzuc, sprgbd sprgbd) {
      sprta sprta;
      (sprta = sprkc.spr_u2019__uFEFF__u2014_/* $VF was: spr’﻿— */(sprzuc, this.spr_u201C_)).spr_u2449_/* $VF was: spr⑉ */(sprgbd.spr_u00A9_, 0, sprgbd.spr_u00A9_.length);
      sprta.spr_u2449_/* $VF was: spr⑉ */(sprgbd.spr_u00AE_, 0, sprgbd.spr_u00AE_.length);
      return sprta;
   }

   @Override
   public void spr_u2534__uFEFF__u2014_(java.io.InputStream arg0) throws java.io.IOException {
      com.spire.presentation.packages.sprsc recoveredValue0 = ((com.spire.presentation.packages.sprgtc)(this)).spr_u203C_;
      com.spire.presentation.packages.sprgbd recoveredValue1 = ((com.spire.presentation.packages.sprsc)(recoveredValue0)).spr_u21C7__uFEFF__u2014_();
      com.spire.presentation.packages.sprgbd recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprowc recoveredValue4 = new com.spire.presentation.packages.sprowc();
      com.spire.presentation.packages.sprowc recoveredValue5 = recoveredValue4;
      com.spire.presentation.packages.sprkpa recoveredValue7 = new com.spire.presentation.packages.sprkpa((java.io.InputStream)(arg0), (java.io.OutputStream)(recoveredValue5));
      com.spire.presentation.packages.sprctc recoveredValue8 = com.spire.presentation.packages.sprctc.spr_u2592__uFE34_((java.io.InputStream)(recoveredValue7));
      com.spire.presentation.packages.sprctc recoveredValue9 = recoveredValue8;
      com.spire.presentation.packages.sprsc recoveredValue10 = ((com.spire.presentation.packages.sprgtc)(this)).spr_u203C_;
      com.spire.presentation.packages.sprpbd recoveredValue11 = com.spire.presentation.packages.sprpbd.spr_u232B__uFE34_((com.spire.presentation.packages.sprsc)(recoveredValue10), (java.io.InputStream)(arg0));
      com.spire.presentation.packages.sprpbd recoveredValue12 = recoveredValue11;
      com.spire.presentation.packages.sprkc recoveredValue13 = ((com.spire.presentation.packages.sprtyc)(this)).spr_u203C_;
      com.spire.presentation.packages.sprzuc recoveredValue14 = ((com.spire.presentation.packages.sprpbd)(recoveredValue12)).spr_u250F_();
      com.spire.presentation.packages.sprta recoveredValue15 = ((com.spire.presentation.packages.sprhxc)(this)).spr_u2517__u2023_((com.spire.presentation.packages.sprkc)(recoveredValue13), (com.spire.presentation.packages.sprzuc)(recoveredValue14), (com.spire.presentation.packages.sprgbd)(recoveredValue2));
      com.spire.presentation.packages.sprta recoveredValue16 = recoveredValue15;
      ((com.spire.presentation.packages.sprowc)(recoveredValue5)).spr_u246B__uFE3B_((com.spire.presentation.packages.sprta)(recoveredValue16));
      byte[] recoveredValue17 = ((com.spire.presentation.packages.sprpbd)(recoveredValue12)).spr_u2046_();
      boolean recoveredValue18 = ((com.spire.presentation.packages.sprta)(recoveredValue16)).spr_u2505_((byte[])(recoveredValue17));
      if ((recoveredValue18 ? 1 : 0) != 0) {
         com.spire.presentation.packages.sprmgd recoveredValue19 = ((com.spire.presentation.packages.sprctc)(recoveredValue9)).spr_u2157_();
         com.spire.presentation.packages.sprmgd recoveredValue20 = com.spire.presentation.packages.sprgwc.spr_u2158__u2023_((com.spire.presentation.packages.sprmgd)(recoveredValue19));
         ((com.spire.presentation.packages.sprtyc)(this)).spr_u00A9_ = recoveredValue20;
         return;
      } else {
         com.spire.presentation.packages.spryad recoveredValue22 = new com.spire.presentation.packages.spryad((short)((short)(51)));
         throw recoveredValue22;
      }
   }

   @Override
   public byte[] spr_u25A1__uFEFF__u2014_() throws java.io.IOException {
      com.spire.presentation.packages.sprzmd recoveredValue0 = ((com.spire.presentation.packages.sprtyc)(this)).spr_u2018_;
      if (recoveredValue0 != null) {
         com.spire.presentation.packages.sprwyc recoveredValue2 = new com.spire.presentation.packages.sprwyc();
         com.spire.presentation.packages.sprwyc recoveredValue3 = recoveredValue2;
         com.spire.presentation.packages.sprsc recoveredValue4 = ((com.spire.presentation.packages.sprgtc)(this)).spr_u203C_;
         java.security.SecureRandom recoveredValue5 = ((com.spire.presentation.packages.sprsc)(recoveredValue4)).spr_u21C6__uFEFF__u2014_();
         com.spire.presentation.packages.sprzmd recoveredValue6 = ((com.spire.presentation.packages.sprtyc)(this)).spr_u2018_;
         com.spire.presentation.packages.sprrkd recoveredValue7 = com.spire.presentation.packages.sprgwc.spr_u2022__u2023_((java.security.SecureRandom)(recoveredValue5), (com.spire.presentation.packages.sprzmd)(recoveredValue6), (java.io.OutputStream)(recoveredValue3));
         ((com.spire.presentation.packages.sprtyc)(this)).spr_u2031_ = recoveredValue7;
         com.spire.presentation.packages.sprsc recoveredValue8 = ((com.spire.presentation.packages.sprgtc)(this)).spr_u203C_;
         boolean recoveredValue9 = com.spire.presentation.packages.sprzsc.spr_u2553__u2023_((com.spire.presentation.packages.sprsc)(recoveredValue8));
         if ((recoveredValue9 ? 1 : 0) == 0) {
            java.lang.Object recoveredValue10 = null;
            com.spire.presentation.packages.sprfzc recoveredValue12 = new com.spire.presentation.packages.sprfzc();
            com.spire.presentation.packages.sprfzc recoveredValue13 = recoveredValue12;
            com.spire.presentation.packages.sprsc recoveredValue14 = ((com.spire.presentation.packages.sprgtc)(this)).spr_u203C_;
            com.spire.presentation.packages.sprgbd recoveredValue15 = ((com.spire.presentation.packages.sprsc)(recoveredValue14)).spr_u21C7__uFEFF__u2014_();
            com.spire.presentation.packages.sprgbd recoveredValue16 = recoveredValue15;
            byte[] recoveredValue17 = ((com.spire.presentation.packages.sprgbd)(recoveredValue16)).spr_u00A9_;
            byte[] recoveredValue18 = ((com.spire.presentation.packages.sprgbd)(recoveredValue16)).spr_u00A9_;
            int recoveredValue19 = recoveredValue18.length;
            ((com.spire.presentation.packages.sprlc)(recoveredValue13)).spr_u2449_((byte[])(recoveredValue17), (int)(0), (int)(recoveredValue19));
            byte[] recoveredValue20 = ((com.spire.presentation.packages.sprgbd)(recoveredValue16)).spr_u00AE_;
            byte[] recoveredValue21 = ((com.spire.presentation.packages.sprgbd)(recoveredValue16)).spr_u00AE_;
            int recoveredValue22 = recoveredValue21.length;
            ((com.spire.presentation.packages.sprlc)(recoveredValue13)).spr_u2449_((byte[])(recoveredValue20), (int)(0), (int)(recoveredValue22));
            ((com.spire.presentation.packages.sprwyc)(recoveredValue3)).spr_u2593__uFE34_((com.spire.presentation.packages.sprlc)(recoveredValue13));
            int recoveredValue23 = ((com.spire.presentation.packages.sprlc)(recoveredValue13)).spr_u2522__uFEFF__u2014_();
            byte[] recoveredValue24 = new byte[recoveredValue23];
            byte[] recoveredValue25 = recoveredValue24;
            int recoveredValue26 = ((com.spire.presentation.packages.sprlc)(recoveredValue13)).spr_u257E_((byte[])(recoveredValue24), (int)(0));
            com.spire.presentation.packages.sprzk recoveredValue27 = ((com.spire.presentation.packages.sprhxc)(this)).spr_u2031_;
            byte[] recoveredValue28 = ((com.spire.presentation.packages.sprzk)(recoveredValue27)).spr_u2539__uFEFF__u2014_((byte[])(recoveredValue25));
            byte[] recoveredValue29 = recoveredValue28;
            com.spire.presentation.packages.sprpbd recoveredValue31 = new com.spire.presentation.packages.sprpbd((com.spire.presentation.packages.sprzuc)((com.spire.presentation.packages.sprzuc)(recoveredValue10)), (byte[])(recoveredValue29));
            ((com.spire.presentation.packages.sprpbd)(recoveredValue31)).spr_u251C__u2023_((java.io.OutputStream)(recoveredValue3));
            byte[] recoveredValue32 = ((com.spire.presentation.packages.sprwyc)(recoveredValue3)).toByteArray();
            return (byte[])(recoveredValue32);
         } else {
            com.spire.presentation.packages.sprzk recoveredValue33 = ((com.spire.presentation.packages.sprhxc)(this)).spr_u2031_;
            com.spire.presentation.packages.sprzuc recoveredValue34 = ((com.spire.presentation.packages.sprzk)(recoveredValue33)).spr_u250A__uFEFF__u2014_();
            com.spire.presentation.packages.sprzuc recoveredValue35 = recoveredValue34;
            if (recoveredValue34 != null) {
               short recoveredValue36 = ((com.spire.presentation.packages.sprzuc)(recoveredValue35)).spr_u322B__u20E1__uFE34_();
               com.spire.presentation.packages.sprlc recoveredValue37 = com.spire.presentation.packages.sprzsc.spr_u2506__u2023_((short)(recoveredValue36));
               com.spire.presentation.packages.sprlc recoveredValue38 = recoveredValue37;
               com.spire.presentation.packages.sprsc recoveredValue39 = ((com.spire.presentation.packages.sprgtc)(this)).spr_u203C_;
               com.spire.presentation.packages.sprgbd recoveredValue40 = ((com.spire.presentation.packages.sprsc)(recoveredValue39)).spr_u21C7__uFEFF__u2014_();
               com.spire.presentation.packages.sprgbd recoveredValue41 = recoveredValue40;
               byte[] recoveredValue42 = ((com.spire.presentation.packages.sprgbd)(recoveredValue41)).spr_u00A9_;
               byte[] recoveredValue43 = ((com.spire.presentation.packages.sprgbd)(recoveredValue41)).spr_u00A9_;
               int recoveredValue44 = recoveredValue43.length;
               ((com.spire.presentation.packages.sprlc)(recoveredValue38)).spr_u2449_((byte[])(recoveredValue42), (int)(0), (int)(recoveredValue44));
               byte[] recoveredValue45 = ((com.spire.presentation.packages.sprgbd)(recoveredValue41)).spr_u00AE_;
               byte[] recoveredValue46 = ((com.spire.presentation.packages.sprgbd)(recoveredValue41)).spr_u00AE_;
               int recoveredValue47 = recoveredValue46.length;
               ((com.spire.presentation.packages.sprlc)(recoveredValue38)).spr_u2449_((byte[])(recoveredValue45), (int)(0), (int)(recoveredValue47));
               ((com.spire.presentation.packages.sprwyc)(recoveredValue3)).spr_u2593__uFE34_((com.spire.presentation.packages.sprlc)(recoveredValue38));
               int recoveredValue48 = ((com.spire.presentation.packages.sprlc)(recoveredValue38)).spr_u2522__uFEFF__u2014_();
               byte[] recoveredValue49 = new byte[recoveredValue48];
               byte[] recoveredValue50 = recoveredValue49;
               int recoveredValue51 = ((com.spire.presentation.packages.sprlc)(recoveredValue38)).spr_u257E_((byte[])(recoveredValue49), (int)(0));
               com.spire.presentation.packages.sprzk recoveredValue52 = ((com.spire.presentation.packages.sprhxc)(this)).spr_u2031_;
               byte[] recoveredValue53 = ((com.spire.presentation.packages.sprzk)(recoveredValue52)).spr_u2539__uFEFF__u2014_((byte[])(recoveredValue50));
               byte[] recoveredValue54 = recoveredValue53;
               com.spire.presentation.packages.sprpbd recoveredValue56 = new com.spire.presentation.packages.sprpbd((com.spire.presentation.packages.sprzuc)(recoveredValue35), (byte[])(recoveredValue54));
               ((com.spire.presentation.packages.sprpbd)(recoveredValue56)).spr_u251C__u2023_((java.io.OutputStream)(recoveredValue3));
               byte[] recoveredValue57 = ((com.spire.presentation.packages.sprwyc)(recoveredValue3)).toByteArray();
               return (byte[])(recoveredValue57);
            } else {
               com.spire.presentation.packages.spryad recoveredValue59 = new com.spire.presentation.packages.spryad((short)((short)(80)));
               throw recoveredValue59;
            }
         }
      } else {
         com.spire.presentation.packages.spryad recoveredValue61 = new com.spire.presentation.packages.spryad((short)((short)(80)));
         throw recoveredValue61;
      }
   }
}
