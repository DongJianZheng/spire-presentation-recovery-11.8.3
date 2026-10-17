package com.spire.presentation.packages;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Vector;

public class sprwad extends sprgtc {
   public sprwmd spr_u00B6_;
   public sprkc spr_u201C_;
   public sprhgb spr_u2018_;
   public spreed spr_u2020_;
   public short[] spr_u2026_;
   public sprhf spr_u203C_;
   public short[] spr_u201D_;
   public int[] spr_u2031_;

   @Override
   public void spr_u2519__uFEFF__u2014_/* $VF was: spr┙﻿— */(OutputStream outputstream) throws IOException {
      if (this.spr_u203C_ == null) {
         this.spr_u2020_ = sprrbd.spr_u258E__u2023_/* $VF was: spr▎‣ */(((sprgtc)this).spr_u203C_.spr_u21C6__uFEFF__u2014_/* $VF was: spr⇆﻿— */(), this.spr_u201D_, this.spr_u00B6_.spr_u25D1_/* $VF was: spr◑ */(), outputstream);
      }
   }

   @Override
   public void spr_u2594_/* $VF was: spr▔ */(InputStream inputstream) throws IOException {
      if (this.spr_u00B6_ == null) {
         byte[] abyte = sprzsc.spr_u25A5__u2022_/* $VF was: spr▥• */(inputstream);
         sprqid sprqid = this.spr_u2020_.spr_u25D1_/* $VF was: spr◑ */();
         this.spr_u00B6_ = sprrbd.spr_u25A8__u2023_/* $VF was: spr▨‣ */(sprrbd.spr_u2158__u2022_/* $VF was: spr⅘• */(this.spr_u201D_, sprqid, abyte));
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
            case 64:
            case 65:
            case 66:
            default:
               throw new spryad((short)47);
         }
      }
   }

   @Override
   public byte[] spr_u25A0_/* $VF was: spr■ */() throws IOException {
      if (this.spr_u203C_ != null) {
         return this.spr_u203C_.spr_u2553_/* $VF was: spr╓ */(this.spr_u00B6_);
      } else if (this.spr_u2020_ != null) {
         return sprrbd.spr_u2476__u2023_/* $VF was: spr⑶‣ */(this.spr_u00B6_, this.spr_u2020_);
      } else {
         throw new spryad((short)80);
      }
   }

   @Override
   public void spr_u2447__uFEFF__u2014_/* $VF was: spr⑇﻿— */(sprbbd sprbbd) throws IOException {
   }

   @Override
   public void spr_u252F_/* $VF was: spr┯ */(sprsc sprsc) {
      super.spr_u252F_/* $VF was: spr┯ */(sprsc);
      if (this.spr_u201C_ != null) {
         this.spr_u201C_.spr_u252F_/* $VF was: spr┯ */(sprsc);
      }
   }

   @Override
   public void spr_u2521__uFEFF__u2014_/* $VF was: spr┡﻿— */() throws IOException {
      throw new spryad((short)10);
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
         ((com.spire.presentation.packages.sprwad)(this)).spr_u2018_ = recoveredValue8;
         
         break tryExitrecoveredValue7;
      } catch (java.lang.RuntimeException recoveredValue10) {
         com.spire.presentation.packages.spryad recoveredValue12 = new com.spire.presentation.packages.spryad((short)((short)(43)));
         throw recoveredValue12;
      }
      }
      com.spire.presentation.packages.sprkc recoveredValue13 = ((com.spire.presentation.packages.sprwad)(this)).spr_u201C_;
      if (recoveredValue13 != null) {
         com.spire.presentation.packages.sprkc recoveredValue14 = ((com.spire.presentation.packages.sprwad)(this)).spr_u201C_;
         com.spire.presentation.packages.sprhgb recoveredValue15 = ((com.spire.presentation.packages.sprwad)(this)).spr_u2018_;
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
            com.spire.presentation.packages.sprhgb recoveredValue20 = ((com.spire.presentation.packages.sprwad)(this)).spr_u2018_;
            com.spire.presentation.packages.sprwmd recoveredValue21 = (com.spire.presentation.packages.sprwmd)((java.lang.Object)(recoveredValue20));
            com.spire.presentation.packages.sprwmd recoveredValue22 = com.spire.presentation.packages.sprrbd.spr_u25A8__u2023_((com.spire.presentation.packages.sprwmd)(recoveredValue21));
            ((com.spire.presentation.packages.sprwad)(this)).spr_u00B6_ = recoveredValue22;
            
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


   @Override
   public void spr_u251C__uFEFF__u2014_/* $VF was: spr├﻿— */(sprsj sprsj) throws IOException {
      if (sprsj instanceof sprhf) {
         this.spr_u203C_ = (sprhf)sprsj;
      } else if (!(sprsj instanceof sprzk)) {
         throw new spryad((short)80);
      }
   }

   @Override
   public boolean spr_u2581__uFEFF__u2014_() {
      int recoveredValue0 = ((com.spire.presentation.packages.sprgtc)(this)).spr_u201D_;
      switch (recoveredValue0) {
         case 17: case 19: case 20: {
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
         case 18: default: {
         return ((0 & 1) != 0);
         }
      }
   }

   


   public sprwad(int arg0, java.util.Vector arg1, int[] arg2, short[] arg3, short[] arg4) {
      super((int)(arg0), (java.util.Vector)(arg1));
      switch ((int)(arg0)) {
         case 16: case 18: {
         com.spire.presentation.packages.sprwad recoveredValue0 = (com.spire.presentation.packages.sprwad)(this);
         looprecoveredValue1: while (true) {
            if (0 != 0) {
               com.spire.presentation.packages.sprwad recoveredValue2 = (com.spire.presentation.packages.sprwad)(recoveredValue0);
               recoveredValue0 = recoveredValue2;
               continue looprecoveredValue1;
            } else {
               ((com.spire.presentation.packages.sprwad)(recoveredValue0)).spr_u201C_ = null;
               ((com.spire.presentation.packages.sprgtc)(recoveredValue0)).spr_u201D_ = arg0;
               this.spr_u2031_ = arg2;
               this.spr_u2026_ = arg3;
               this.spr_u201D_ = arg4;
               return;
            }
         }
         }
         case 17: {
         com.spire.presentation.packages.sprixc recoveredValue4 = new com.spire.presentation.packages.sprixc();
         this.spr_u201C_ = recoveredValue4;
         ((com.spire.presentation.packages.sprgtc)(this)).spr_u201D_ = arg0;
         this.spr_u2031_ = arg2;
         this.spr_u2026_ = arg3;
         this.spr_u201D_ = arg4;
         return;
         }
         case 19: {
         com.spire.presentation.packages.sprayc recoveredValue6 = new com.spire.presentation.packages.sprayc();
         this.spr_u201C_ = recoveredValue6;
         ((com.spire.presentation.packages.sprgtc)(this)).spr_u201D_ = arg0;
         this.spr_u2031_ = arg2;
         this.spr_u2026_ = arg3;
         this.spr_u201D_ = arg4;
         return;
         }
         default: {
         java.lang.IllegalArgumentException recoveredValue10 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprtwg.spr_u2156__u201C_((java.lang.String)(("\u0013\u000e\u0015\u0015\u0016\u0010\t\u0012\u0012\u0005\u0002@\r\u0005\u001f@\u0003\u0018\u0005\b\u0007\u000e\u0001\u0005F\u0001\n\u0007\t\u0012\u000f\u0014\u000e\r"))))));
         throw recoveredValue10;
         }
      }
   }
}
