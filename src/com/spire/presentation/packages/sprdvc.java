package com.spire.presentation.packages;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.math.BigInteger;
import java.util.Vector;

public class sprdvc extends sprgtc {
   public BigInteger spr_u201C_;
   public byte[] spr_u2018_;
   public sprald spr_u2020_;
   public byte[] spr_u2026_;
   public sprhgb spr_u203C_ ;
   public sprkc spr_u201D_;
   public byte[] spr_u2031_;

   @Override
   public void spr_u2591_/* $VF was: spr░ */(sprbbd sprbbd) throws IOException {
      if (this.spr_u201D_ == null) {
         throw new spryad((short)10);
      }

      if (sprbbd.spr_u250A__u2013_/* $VF was: spr┊– */()) {
         throw new spryad((short)42);
      }

      sprcge sprcge;
      sprdce sprdce = (sprcge = sprbbd.spr_u250A__uFE3B_/* $VF was: spr┊︻ */(0)).spr_u2503__u203B_/* $VF was: spr┃※ */();

      try {
         this.spr_u203C_ = sprhcd.spr_u322B__u20E1__u2023_/* $VF was: spr㈫⃡‣ */(sprdce);
      } catch (RuntimeException runtimeexception) {
         throw new spryad((short)43);
      }

      if (!this.spr_u201D_.spr_u2444__uFEFF__u2014_/* $VF was: spr⑄﻿— */(this.spr_u203C_)) {
         throw new spryad((short)46);
      }

      sprzsc.spr_u258C__u2023_/* $VF was: spr▌‣ */(sprcge, 128);
      super.spr_u2591_/* $VF was: spr░ */(sprbbd);
   }

   @Override
   public boolean spr_u2581__uFEFF__u2014_/* $VF was: spr▁﻿— */() {
      return true;
   }

   

   @Override
   public void spr_u2534__uFEFF__u2014_(java.io.InputStream arg0) throws java.io.IOException {
      com.spire.presentation.packages.sprsc recoveredValue0 = ((com.spire.presentation.packages.sprgtc)(this)).spr_u203C_;
      com.spire.presentation.packages.sprgbd recoveredValue1 = ((com.spire.presentation.packages.sprsc)(recoveredValue0)).spr_u21C7__uFEFF__u2014_();
      com.spire.presentation.packages.sprgbd recoveredValue2 = recoveredValue1;
      java.lang.Object recoveredValue3 = null;
      java.io.InputStream recoveredValue4 = arg0;
      com.spire.presentation.packages.sprkc recoveredValue5 = ((com.spire.presentation.packages.sprdvc)(this)).spr_u201D_;
      if (recoveredValue5 == null) {
         byte[] recoveredValue6 = com.spire.presentation.packages.sprzsc.spr_u2122__u2023_((java.io.InputStream)(recoveredValue4));
         byte[] recoveredValue7 = recoveredValue6;
         byte[] recoveredValue8 = com.spire.presentation.packages.sprzsc.spr_u2122__u2023_((java.io.InputStream)(recoveredValue4));
         byte[] recoveredValue9 = recoveredValue8;
         byte[] recoveredValue10 = com.spire.presentation.packages.sprzsc.spr_u25A5__u2022_((java.io.InputStream)(recoveredValue4));
         byte[] recoveredValue11 = recoveredValue10;
         byte[] recoveredValue12 = com.spire.presentation.packages.sprzsc.spr_u2122__u2023_((java.io.InputStream)(recoveredValue4));
         byte[] recoveredValue13 = recoveredValue12;
         if (recoveredValue3 == null) {
            java.math.BigInteger recoveredValue15 = new java.math.BigInteger((int)(1), (byte[])(recoveredValue7));
            java.math.BigInteger recoveredValue16 = recoveredValue15;
            java.math.BigInteger recoveredValue18 = new java.math.BigInteger((int)(1), (byte[])(recoveredValue9));
            java.math.BigInteger recoveredValue19 = recoveredValue18;
            ((com.spire.presentation.packages.sprdvc)(this)).spr_u2026_ = recoveredValue11;
            tryExitrecoveredValue20: {
      try {
               java.math.BigInteger recoveredValue22 = new java.math.BigInteger((int)(1), (byte[])(recoveredValue13));
               java.math.BigInteger recoveredValue23 = com.spire.presentation.packages.sprjnd.spr_u2019__u06E9_((java.math.BigInteger)(recoveredValue16), (java.math.BigInteger)(recoveredValue22));
               ((com.spire.presentation.packages.sprdvc)(this)).spr_u201C_ = recoveredValue23;
               
               break tryExitrecoveredValue20;
            } catch (com.spire.presentation.packages.sprvmd recoveredValue25) {
               com.spire.presentation.packages.spryad recoveredValue27 = new com.spire.presentation.packages.spryad((short)((short)(47)));
               throw recoveredValue27;
            }
            }
            com.spire.presentation.packages.sprald recoveredValue28 = ((com.spire.presentation.packages.sprdvc)(this)).spr_u2020_;
            com.spire.presentation.packages.sprlc recoveredValue29 = com.spire.presentation.packages.sprzsc.spr_u2506__u2023_((short)((short)(2)));
            com.spire.presentation.packages.sprsc recoveredValue30 = ((com.spire.presentation.packages.sprgtc)(this)).spr_u203C_;
            java.security.SecureRandom recoveredValue31 = ((com.spire.presentation.packages.sprsc)(recoveredValue30)).spr_u21C6__uFEFF__u2014_();
            ((com.spire.presentation.packages.sprald)(recoveredValue28)).spr_u2022__u06E9_((java.math.BigInteger)(recoveredValue16), (java.math.BigInteger)(recoveredValue19), (com.spire.presentation.packages.sprlc)(recoveredValue29), (java.security.SecureRandom)(recoveredValue31));
            return;
         } else {
            com.spire.presentation.packages.sprsc recoveredValue32 = ((com.spire.presentation.packages.sprgtc)(this)).spr_u203C_;
            com.spire.presentation.packages.sprpbd recoveredValue33 = com.spire.presentation.packages.sprpbd.spr_u232B__uFE34_((com.spire.presentation.packages.sprsc)(recoveredValue32), (java.io.InputStream)(arg0));
            com.spire.presentation.packages.sprpbd recoveredValue34 = recoveredValue33;
            com.spire.presentation.packages.sprkc recoveredValue35 = ((com.spire.presentation.packages.sprdvc)(this)).spr_u201D_;
            com.spire.presentation.packages.sprzuc recoveredValue36 = ((com.spire.presentation.packages.sprpbd)(recoveredValue34)).spr_u250F_();
            com.spire.presentation.packages.sprta recoveredValue37 = ((com.spire.presentation.packages.sprdvc)(this)).spr_u2517__u2023_((com.spire.presentation.packages.sprkc)(recoveredValue35), (com.spire.presentation.packages.sprzuc)(recoveredValue36), (com.spire.presentation.packages.sprgbd)(recoveredValue2));
            com.spire.presentation.packages.sprta recoveredValue38 = recoveredValue37;
            ((com.spire.presentation.packages.sprowc)(recoveredValue3)).spr_u246B__uFE3B_((com.spire.presentation.packages.sprta)(recoveredValue38));
            byte[] recoveredValue39 = ((com.spire.presentation.packages.sprpbd)(recoveredValue34)).spr_u2046_();
            boolean recoveredValue40 = ((com.spire.presentation.packages.sprta)(recoveredValue38)).spr_u2505_((byte[])(recoveredValue39));
            if (!((recoveredValue40 ? 1 : 0) != 0)) {
               com.spire.presentation.packages.spryad recoveredValue42 = new com.spire.presentation.packages.spryad((short)((short)(51)));
               throw recoveredValue42;
            }
            java.math.BigInteger recoveredValue44 = new java.math.BigInteger((int)(1), (byte[])(recoveredValue7));
            java.math.BigInteger recoveredValue45 = recoveredValue44;
            java.math.BigInteger recoveredValue47 = new java.math.BigInteger((int)(1), (byte[])(recoveredValue9));
            java.math.BigInteger recoveredValue48 = recoveredValue47;
            ((com.spire.presentation.packages.sprdvc)(this)).spr_u2026_ = recoveredValue11;
            tryExitrecoveredValue49: {
      try {
               java.math.BigInteger recoveredValue51 = new java.math.BigInteger((int)(1), (byte[])(recoveredValue13));
               java.math.BigInteger recoveredValue52 = com.spire.presentation.packages.sprjnd.spr_u2019__u06E9_((java.math.BigInteger)(recoveredValue45), (java.math.BigInteger)(recoveredValue51));
               ((com.spire.presentation.packages.sprdvc)(this)).spr_u201C_ = recoveredValue52;
               
               break tryExitrecoveredValue49;
            } catch (com.spire.presentation.packages.sprvmd recoveredValue54) {
               com.spire.presentation.packages.spryad recoveredValue56 = new com.spire.presentation.packages.spryad((short)((short)(47)));
               throw recoveredValue56;
            }
            }
            com.spire.presentation.packages.sprald recoveredValue57 = ((com.spire.presentation.packages.sprdvc)(this)).spr_u2020_;
            com.spire.presentation.packages.sprlc recoveredValue58 = com.spire.presentation.packages.sprzsc.spr_u2506__u2023_((short)((short)(2)));
            com.spire.presentation.packages.sprsc recoveredValue59 = ((com.spire.presentation.packages.sprgtc)(this)).spr_u203C_;
            java.security.SecureRandom recoveredValue60 = ((com.spire.presentation.packages.sprsc)(recoveredValue59)).spr_u21C6__uFEFF__u2014_();
            ((com.spire.presentation.packages.sprald)(recoveredValue57)).spr_u2022__u06E9_((java.math.BigInteger)(recoveredValue45), (java.math.BigInteger)(recoveredValue48), (com.spire.presentation.packages.sprlc)(recoveredValue58), (java.security.SecureRandom)(recoveredValue60));
            return;
         }
      } else {
         com.spire.presentation.packages.sprowc recoveredValue62 = new com.spire.presentation.packages.sprowc();
         com.spire.presentation.packages.sprowc recoveredValue63 = recoveredValue62;
         com.spire.presentation.packages.sprkpa recoveredValue65 = new com.spire.presentation.packages.sprkpa((java.io.InputStream)(arg0), (java.io.OutputStream)(recoveredValue63));
         com.spire.presentation.packages.sprkpa recoveredValue66 = recoveredValue65;
         byte[] recoveredValue67 = com.spire.presentation.packages.sprzsc.spr_u2122__u2023_((java.io.InputStream)(recoveredValue66));
         byte[] recoveredValue68 = recoveredValue67;
         byte[] recoveredValue69 = com.spire.presentation.packages.sprzsc.spr_u2122__u2023_((java.io.InputStream)(recoveredValue66));
         byte[] recoveredValue70 = recoveredValue69;
         byte[] recoveredValue71 = com.spire.presentation.packages.sprzsc.spr_u25A5__u2022_((java.io.InputStream)(recoveredValue66));
         byte[] recoveredValue72 = recoveredValue71;
         byte[] recoveredValue73 = com.spire.presentation.packages.sprzsc.spr_u2122__u2023_((java.io.InputStream)(recoveredValue66));
         byte[] recoveredValue74 = recoveredValue73;
         if (recoveredValue63 == null) {
            java.math.BigInteger recoveredValue76 = new java.math.BigInteger((int)(1), (byte[])(recoveredValue68));
            java.math.BigInteger recoveredValue77 = recoveredValue76;
            java.math.BigInteger recoveredValue79 = new java.math.BigInteger((int)(1), (byte[])(recoveredValue70));
            java.math.BigInteger recoveredValue80 = recoveredValue79;
            ((com.spire.presentation.packages.sprdvc)(this)).spr_u2026_ = recoveredValue72;
            tryExitrecoveredValue81: {
      try {
               java.math.BigInteger recoveredValue83 = new java.math.BigInteger((int)(1), (byte[])(recoveredValue74));
               java.math.BigInteger recoveredValue84 = com.spire.presentation.packages.sprjnd.spr_u2019__u06E9_((java.math.BigInteger)(recoveredValue77), (java.math.BigInteger)(recoveredValue83));
               ((com.spire.presentation.packages.sprdvc)(this)).spr_u201C_ = recoveredValue84;
               
               break tryExitrecoveredValue81;
            } catch (com.spire.presentation.packages.sprvmd recoveredValue86) {
               com.spire.presentation.packages.spryad recoveredValue88 = new com.spire.presentation.packages.spryad((short)((short)(47)));
               throw recoveredValue88;
            }
            }
            com.spire.presentation.packages.sprald recoveredValue89 = ((com.spire.presentation.packages.sprdvc)(this)).spr_u2020_;
            com.spire.presentation.packages.sprlc recoveredValue90 = com.spire.presentation.packages.sprzsc.spr_u2506__u2023_((short)((short)(2)));
            com.spire.presentation.packages.sprsc recoveredValue91 = ((com.spire.presentation.packages.sprgtc)(this)).spr_u203C_;
            java.security.SecureRandom recoveredValue92 = ((com.spire.presentation.packages.sprsc)(recoveredValue91)).spr_u21C6__uFEFF__u2014_();
            ((com.spire.presentation.packages.sprald)(recoveredValue89)).spr_u2022__u06E9_((java.math.BigInteger)(recoveredValue77), (java.math.BigInteger)(recoveredValue80), (com.spire.presentation.packages.sprlc)(recoveredValue90), (java.security.SecureRandom)(recoveredValue92));
            return;
         } else {
            com.spire.presentation.packages.sprsc recoveredValue93 = ((com.spire.presentation.packages.sprgtc)(this)).spr_u203C_;
            com.spire.presentation.packages.sprpbd recoveredValue94 = com.spire.presentation.packages.sprpbd.spr_u232B__uFE34_((com.spire.presentation.packages.sprsc)(recoveredValue93), (java.io.InputStream)(arg0));
            com.spire.presentation.packages.sprpbd recoveredValue95 = recoveredValue94;
            com.spire.presentation.packages.sprkc recoveredValue96 = ((com.spire.presentation.packages.sprdvc)(this)).spr_u201D_;
            com.spire.presentation.packages.sprzuc recoveredValue97 = ((com.spire.presentation.packages.sprpbd)(recoveredValue95)).spr_u250F_();
            com.spire.presentation.packages.sprta recoveredValue98 = ((com.spire.presentation.packages.sprdvc)(this)).spr_u2517__u2023_((com.spire.presentation.packages.sprkc)(recoveredValue96), (com.spire.presentation.packages.sprzuc)(recoveredValue97), (com.spire.presentation.packages.sprgbd)(recoveredValue2));
            com.spire.presentation.packages.sprta recoveredValue99 = recoveredValue98;
            ((com.spire.presentation.packages.sprowc)(recoveredValue63)).spr_u246B__uFE3B_((com.spire.presentation.packages.sprta)(recoveredValue99));
            byte[] recoveredValue100 = ((com.spire.presentation.packages.sprpbd)(recoveredValue95)).spr_u2046_();
            boolean recoveredValue101 = ((com.spire.presentation.packages.sprta)(recoveredValue99)).spr_u2505_((byte[])(recoveredValue100));
            if (!((recoveredValue101 ? 1 : 0) != 0)) {
               com.spire.presentation.packages.spryad recoveredValue103 = new com.spire.presentation.packages.spryad((short)((short)(51)));
               throw recoveredValue103;
            }
            java.math.BigInteger recoveredValue105 = new java.math.BigInteger((int)(1), (byte[])(recoveredValue68));
            java.math.BigInteger recoveredValue106 = recoveredValue105;
            java.math.BigInteger recoveredValue108 = new java.math.BigInteger((int)(1), (byte[])(recoveredValue70));
            java.math.BigInteger recoveredValue109 = recoveredValue108;
            ((com.spire.presentation.packages.sprdvc)(this)).spr_u2026_ = recoveredValue72;
            tryExitrecoveredValue110: {
      try {
               java.math.BigInteger recoveredValue112 = new java.math.BigInteger((int)(1), (byte[])(recoveredValue74));
               java.math.BigInteger recoveredValue113 = com.spire.presentation.packages.sprjnd.spr_u2019__u06E9_((java.math.BigInteger)(recoveredValue106), (java.math.BigInteger)(recoveredValue112));
               ((com.spire.presentation.packages.sprdvc)(this)).spr_u201C_ = recoveredValue113;
               
               break tryExitrecoveredValue110;
            } catch (com.spire.presentation.packages.sprvmd recoveredValue115) {
               com.spire.presentation.packages.spryad recoveredValue117 = new com.spire.presentation.packages.spryad((short)((short)(47)));
               throw recoveredValue117;
            }
            }
            com.spire.presentation.packages.sprald recoveredValue118 = ((com.spire.presentation.packages.sprdvc)(this)).spr_u2020_;
            com.spire.presentation.packages.sprlc recoveredValue119 = com.spire.presentation.packages.sprzsc.spr_u2506__u2023_((short)((short)(2)));
            com.spire.presentation.packages.sprsc recoveredValue120 = ((com.spire.presentation.packages.sprgtc)(this)).spr_u203C_;
            java.security.SecureRandom recoveredValue121 = ((com.spire.presentation.packages.sprsc)(recoveredValue120)).spr_u21C6__uFEFF__u2014_();
            ((com.spire.presentation.packages.sprald)(recoveredValue118)).spr_u2022__u06E9_((java.math.BigInteger)(recoveredValue106), (java.math.BigInteger)(recoveredValue109), (com.spire.presentation.packages.sprlc)(recoveredValue119), (java.security.SecureRandom)(recoveredValue121));
            return;
         }
      }
   }

   public sprta spr_u2517__u2023_/* $VF was: spr┗‣ */(sprkc sprkc, sprzuc sprzuc, sprgbd sprgbd) {
      sprta sprta;
      (sprta = sprkc.spr_u2019__uFEFF__u2014_/* $VF was: spr’﻿— */(sprzuc, this.spr_u203C_)).spr_u2449_/* $VF was: spr⑉ */(sprgbd.spr_u00A9_, 0, sprgbd.spr_u00A9_.length);
      sprta.spr_u2449_/* $VF was: spr⑉ */(sprgbd.spr_u00AE_, 0, sprgbd.spr_u00AE_.length);
      return sprta;
   }

   @Override
   public void spr_u251C__uFEFF__u2014_/* $VF was: spr├﻿— */(sprsj sprsj) throws IOException {
      throw new spryad((short)80);
   }

   @Override
   public void spr_u252F_/* $VF was: spr┯ */(sprsc sprsc) {
      super.spr_u252F_/* $VF was: spr┯ */(sprsc);
      if (this.spr_u201D_ != null) {
         this.spr_u201D_.spr_u252F_/* $VF was: spr┯ */(sprsc);
      }
   }

   @Override
   public void spr_u2521__uFEFF__u2014_/* $VF was: spr┡﻿— */() throws IOException {
      if (this.spr_u201D_ != null) {
         throw new spryad((short)10);
      }
   }

   @Override
   public byte[] spr_u25A0_/* $VF was: spr■ */() throws IOException {
      try {
         return sprvpa.spr_u2508__u201D_/* $VF was: spr┈” */(this.spr_u2020_.spr_u2446__u21A1_/* $VF was: spr⑆↡ */(this.spr_u201C_));
      } catch (sprvmd sprvmd) {
         throw new spryad((short)47);
      }
   }

   @Override
   public void spr_u2519__uFEFF__u2014_/* $VF was: spr┙﻿— */(OutputStream outputstream) throws IOException {
      sprzsc.spr_u2440__u2023_/* $VF was: spr⑀‣ */(sprvpa.spr_u2508__u201D_/* $VF was: spr┈” */(this.spr_u2020_.spr_u25CD__u06E9_/* $VF was: spr◍۩ */(this.spr_u2026_, this.spr_u2018_, this.spr_u2031_)), outputstream);
   }

   @Override
   public void spr_u246B__uFEFF__u2014_/* $VF was: spr⑫﻿— */(sprfrc sprfrc) throws IOException {
      throw new spryad((short)10);
   }


   public sprdvc(int arg0, java.util.Vector arg1, byte[] arg2, byte[] arg3) {
      super((int)(arg0), (java.util.Vector)(arg1));
      this.spr_u203C_ = null;
      this.spr_u2026_ = null;
      this.spr_u201C_ = null;
      com.spire.presentation.packages.sprald recoveredValue1 = new com.spire.presentation.packages.sprald();
      this.spr_u2020_ = recoveredValue1;
      switch ((int)(arg0)) {
         case 21: {
         com.spire.presentation.packages.sprdvc recoveredValue2 = (com.spire.presentation.packages.sprdvc)(this);
         looprecoveredValue3: while (true) {
            if (0 != 0) {
               com.spire.presentation.packages.sprdvc recoveredValue4 = (com.spire.presentation.packages.sprdvc)(recoveredValue2);
               recoveredValue2 = recoveredValue4;
               continue looprecoveredValue3;
            } else {
               ((com.spire.presentation.packages.sprdvc)(recoveredValue2)).spr_u201D_ = null;
               ((com.spire.presentation.packages.sprgtc)(recoveredValue2)).spr_u201D_ = arg0;
               this.spr_u2018_ = arg2;
               this.spr_u2031_ = arg3;
               return;
            }
         }
         }
         case 22: {
         com.spire.presentation.packages.sprlxc recoveredValue6 = new com.spire.presentation.packages.sprlxc();
         this.spr_u201D_ = recoveredValue6;
         ((com.spire.presentation.packages.sprgtc)(this)).spr_u201D_ = arg0;
         this.spr_u2018_ = arg2;
         this.spr_u2031_ = arg3;
         return;
         }
         case 23: {
         com.spire.presentation.packages.sprayc recoveredValue8 = new com.spire.presentation.packages.sprayc();
         this.spr_u201D_ = recoveredValue8;
         ((com.spire.presentation.packages.sprgtc)(this)).spr_u201D_ = arg0;
         this.spr_u2018_ = arg2;
         this.spr_u2031_ = arg3;
         return;
         }
         default: {
         java.lang.IllegalArgumentException recoveredValue12 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprgjd.spr_u2156__u201C_((java.lang.String)(("Y\u001d_\u0006\\\u0003C\u0001X\u0016HSG\u0016USI\u000bO\u001bM\u001dK\u0016\f\u0012@\u0014C\u0001E\u0007D\u001e"))))));
         throw recoveredValue12;
         }
      }
   }
}
