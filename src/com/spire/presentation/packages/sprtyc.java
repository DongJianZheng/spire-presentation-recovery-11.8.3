package com.spire.presentation.packages;

import java.io.IOException;
import java.io.OutputStream;
import java.math.BigInteger;
import java.util.Vector;

public class sprtyc extends sprgtc {
   public sprmgd spr_u00A9_;
   public static final BigInteger spr_u2019_ = BigInteger.valueOf(2L);
   public sprmgd spr_u00B6_;
   public sprhgb spr_u201C_;
   public sprzmd spr_u2018_;
   public static final BigInteger spr_u2020_ = BigInteger.valueOf(1L);
   public sprrkd spr_u2026_;
   public sprkc spr_u203C_;
   public sprhf spr_u201D_;
   public sprrkd spr_u2031_;

   public sprtyc(int i, Vector vector, sprzmd sprzmd) {
      super(i, vector);
      sprtyc sprtyc;
      switch (i) {
         case 3:
            sprtyc = this;


            this.spr_u203C_ = new sprlxc();
            break;
         case 4:
         case 6:
         case 8:
         default:
            throw new IllegalArgumentException(sprfap.spr_u2156__u201C_/* $VF was: spr⅖“ */("FZ@ACD\\FGQW\u0014XQJ\u0014VLP\\RZTQ\u0013U_S\\FZ@[Y"));
         case 5:
            sprtyc = this;
            this.spr_u203C_ = new sprayc();
            break;
         case 7:
         case 9:
            sprtyc = this;
            this.spr_u203C_ = null;
      }

      sprtyc.spr_u2018_ = sprzmd;
   }

   @Override
   public void spr_u2519__uFEFF__u2014_/* $VF was: spr┙﻿— */(OutputStream outputstream) throws IOException {
      if (this.spr_u201D_ == null) {
         this.spr_u2026_ = sprgwc.spr_u21A0__u2023_/* $VF was: spr↠‣ */(((sprgtc)this).spr_u203C_.spr_u21C6__uFEFF__u2014_/* $VF was: spr⇆﻿— */(), this.spr_u00A9_.spr_u25D1_/* $VF was: spr◑ */(), outputstream);
      }
   }

   @Override
   public void spr_u252F_/* $VF was: spr┯ */(sprsc sprsc) {
      super.spr_u252F_/* $VF was: spr┯ */(sprsc);
      if (this.spr_u203C_ != null) {
         this.spr_u203C_.spr_u252F_/* $VF was: spr┯ */(sprsc);
      }
   }

   @Override
   public void spr_u251C__uFEFF__u2014_/* $VF was: spr├﻿— */(sprsj sprsj) throws IOException {
      if (sprsj instanceof sprhf) {
         this.spr_u201D_ = (sprhf)sprsj;
      } else if (!(sprsj instanceof sprzk)) {
         throw new spryad((short)80);
      }
   }

   @Override
   public void spr_u246B__uFEFF__u2014_/* $VF was: spr⑫﻿— */(sprfrc sprfrc) throws IOException {
      short[] ashort = sprfrc.spr_u2512__uFE3B_/* $VF was: spr┒︻ */();

      int i;
      for (int j = i = 0; j < ashort.length; j = ++i) {
         switch (ashort[i]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 64:
            default:
               throw new spryad((short)47);
         }
      }
   }

   @Override
   public boolean spr_u2581__uFEFF__u2014_() {
      int recoveredValue0 = ((com.spire.presentation.packages.sprgtc)(this)).spr_u201D_;
      switch (recoveredValue0) {
         case 3: case 5: case 11: {
         int recoveredValue1 = (int)(1);
         looprecoveredValue2: while (true) {
            if (0 != 0) {
               int recoveredValue3 = (int)(recoveredValue1);
               recoveredValue1 = recoveredValue3;
               continue looprecoveredValue2;
            } else {
               return ((recoveredValue1 & 1) != 0);
            }
         }
         }
         default: {
         return ((0 & 1) != 0);
         }
      }
   }

   @Override
   public void spr_u2521__uFEFF__u2014_/* $VF was: spr┡﻿— */() throws IOException {
      throw new spryad((short)10);
   }

   @Override
   public byte[] spr_u25A0_/* $VF was: spr■ */() throws IOException {
      if (this.spr_u201D_ != null) {
         return this.spr_u201D_.spr_u2553_/* $VF was: spr╓ */(this.spr_u00A9_);
      } else if (this.spr_u2031_ != null) {
         return sprgwc.spr_u2508__u2023_/* $VF was: spr┈‣ */(this.spr_u00B6_, this.spr_u2031_);
      } else if (this.spr_u2026_ != null) {
         return sprgwc.spr_u2508__u2023_/* $VF was: spr┈‣ */(this.spr_u00A9_, this.spr_u2026_);
      } else {
         throw new spryad((short)80);
      }
   }

      public void spr_u2591_(com.spire.presentation.packages.sprbbd arg0) throws java.io.IOException {
      boolean recoveredValue0 = ((com.spire.presentation.packages.sprbbd)(arg0)).spr_u250A__u2013_();
      if (!((recoveredValue0 ? 1 : 0) == 0)) {
         com.spire.presentation.packages.spryad recoveredValue2 = new com.spire.presentation.packages.spryad((short)((short)(42)));
         throw recoveredValue2;
      }
      com.spire.presentation.packages.sprcge recoveredValue3 = ((com.spire.presentation.packages.sprbbd)(arg0)).spr_u250A__uFE3B_((int)(0));
      com.spire.presentation.packages.sprcge recoveredValue4 = recoveredValue3;
      com.spire.presentation.packages.sprdce recoveredValue5 = ((com.spire.presentation.packages.sprcge)(recoveredValue3)).spr_u2503__u203B_();
      com.spire.presentation.packages.sprdce recoveredValue6 = recoveredValue5;
      tryExitrecoveredValue7: {
try {
         com.spire.presentation.packages.sprhgb recoveredValue8 = com.spire.presentation.packages.sprhcd.spr_u322B__u20E1__u2023_((com.spire.presentation.packages.sprdce)(recoveredValue6));
         ((com.spire.presentation.packages.sprtyc)(this)).spr_u201C_ = recoveredValue8;
         
         break tryExitrecoveredValue7;
      } catch (java.lang.RuntimeException recoveredValue10) {
         com.spire.presentation.packages.spryad recoveredValue12 = new com.spire.presentation.packages.spryad((short)((short)(43)));
         throw recoveredValue12;
      }
      }
      com.spire.presentation.packages.sprkc recoveredValue13 = ((com.spire.presentation.packages.sprtyc)(this)).spr_u203C_;
      if (recoveredValue13 != null) {
         com.spire.presentation.packages.sprkc recoveredValue14 = ((com.spire.presentation.packages.sprtyc)(this)).spr_u203C_;
         com.spire.presentation.packages.sprhgb recoveredValue15 = ((com.spire.presentation.packages.sprtyc)(this)).spr_u201C_;
         boolean recoveredValue16 = ((com.spire.presentation.packages.sprkc)(recoveredValue14)).spr_u2444__uFEFF__u2014_((com.spire.presentation.packages.sprhgb)(recoveredValue15));
         if (!((recoveredValue16 ? 1 : 0) != 0)) {
            com.spire.presentation.packages.spryad recoveredValue18 = new com.spire.presentation.packages.spryad((short)((short)(46)));
            throw recoveredValue18;
         }
         com.spire.presentation.packages.sprzsc.spr_u258C__u2023_((com.spire.presentation.packages.sprcge)(recoveredValue4), (int)(128));
         super.spr_u2591_((com.spire.presentation.packages.sprbbd)(arg0));
         return;
      } else {
         tryExitrecoveredValue19: {
   try {
            com.spire.presentation.packages.sprhgb recoveredValue20 = ((com.spire.presentation.packages.sprtyc)(this)).spr_u201C_;
            com.spire.presentation.packages.sprmgd recoveredValue21 = (com.spire.presentation.packages.sprmgd)((java.lang.Object)(recoveredValue20));
            com.spire.presentation.packages.sprmgd recoveredValue22 = com.spire.presentation.packages.sprgwc.spr_u2158__u2023_((com.spire.presentation.packages.sprmgd)(recoveredValue21));
            ((com.spire.presentation.packages.sprtyc)(this)).spr_u00A9_ = recoveredValue22;
            
            break tryExitrecoveredValue19;
         } catch (java.lang.ClassCastException recoveredValue24) {
            com.spire.presentation.packages.spryad recoveredValue26 = new com.spire.presentation.packages.spryad((short)((short)(46)));
            throw recoveredValue26;
         }
         }
         com.spire.presentation.packages.sprzsc.spr_u258C__u2023_((com.spire.presentation.packages.sprcge)(recoveredValue4), (int)(8));
         super.spr_u2591_((com.spire.presentation.packages.sprbbd)(arg0));
         return;
      }
   }

}
