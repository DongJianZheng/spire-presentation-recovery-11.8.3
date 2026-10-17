package com.spire.presentation.packages;

import java.io.IOException;
import java.math.BigInteger;
import java.util.Enumeration;

public class sprxfc implements sprnc, sprwb {
   public static final long spr_u2026_ = 8581661527592305464L;
   private transient sprmb spr_u203C_;
   private transient sprwb spr_u201D_ = new sprooc();
   private BigInteger spr_u2031_;

   public sprxfc(sprnjb sprnjb) {
      this.spr_u2031_ = sprnjb.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
      this.spr_u203C_ = new sprnnb(new sprrob(sprnjb.spr_u2523__u2046_/* $VF was: spr┣⁆ */(), sprnjb.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */(), sprnjb.spr_u2026__u00A9_/* $VF was: spr…© */()));
   }

   @Override
   public void spr_u2582__uFEFF__u2014_/* $VF was: spr▂﻿— */(sprtzd sprtzd, spra spra) {
      this.spr_u201D_.spr_u2582__uFEFF__u2014_/* $VF was: spr▂﻿— */(sprtzd, spra);
   }

   @Override
   public spra spr_u2523_/* $VF was: spr┣ */(sprtzd sprtzd) {
      return this.spr_u201D_.spr_u2523_/* $VF was: spr┣ */(sprtzd);
   }

   @Override
   public Enumeration spr_u2109_/* $VF was: spr℉ */() {
      return this.spr_u201D_.spr_u2109_/* $VF was: spr℉ */();
   }

   public sprxfc(sprmke sprmke) throws IOException {
      sprsme sprsme = new sprsme((sprbne)sprmke.spr_u203B__u21AE_/* $VF was: spr※↮ */().spr_u25D1_/* $VF was: spr◑ */());
      byte[] abyte;
      byte[] abyte2 = new byte[(abyte = sprxue.spr_u2531__u201C_/* $VF was: spr┱“ */(sprmke.spr_u2518__u21C7_/* $VF was: spr┘⇇ */()).spr_u222D__u21C6_/* $VF was: spr∭⇆ */()).length];
      byte b0 = 1;
      byte[] abyte1 = abyte2;

      int i;
      for (int j = i = 0; j != abyte.length; j = i) {
         int k = i;
         b0 = abyte[abyte.length - 1 - i];
         i++;
         abyte1[k] = b0;
      }

      this.spr_u2031_ = new BigInteger(1, abyte1);
      this.spr_u203C_ = sprnnb.spr_u254B__u2030_/* $VF was: spr╋‰ */(sprsme);
   }

   @Override
   public String getAlgorithm() {
      return sprqvn.spr_u2156__u201C_/* $VF was: spr⅖“ */("IZ]A=!?%");
   }

   public sprxfc(sprnc sprnc) {
      this.spr_u2031_ = sprnc.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
      this.spr_u203C_ = sprnc.spr_u25D1_/* $VF was: spr◑ */();
   }

   @Override
   public int hashCode() {
      return this.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */().hashCode() ^ this.spr_u203C_.hashCode();
   }

   public sprxfc(sprshd sprshd, sprnnb sprnnb) {
      this.spr_u2031_ = sprshd.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
      this.spr_u203C_ = sprnnb;
      if (sprnnb == null) {
         throw new IllegalArgumentException(sprstq.spr_u2156__u201C_/* $VF was: spr⅖“ */(">((;m1>x#-!4"));
      }
   }

   @Override
   public String getFormat() {
      return sprqvn.spr_u2156__u201C_/* $VF was: spr⅖“ */("^^MF--");
   }

   @Override
   public byte[] getEncoded() {
      java.math.BigInteger recoveredValue0 = ((com.spire.presentation.packages.sprxfc)(this)).spr_u2546__uFEFF__u2014_();
      byte[] recoveredValue1 = ((java.math.BigInteger)(recoveredValue0)).toByteArray();
      byte[] recoveredValue2 = recoveredValue1;
      byte recoveredValue3 = recoveredValue1[0];
      if (recoveredValue3 != 0) {
         int recoveredValue4 = recoveredValue2.length;
         byte[] recoveredValue5 = new byte[recoveredValue4];
         byte[] recoveredValue6 = recoveredValue5;
         int recoveredValue7 = 0;
         int recoveredValue8 = (int)(recoveredValue7);
         int recoveredValue9 = (int)(0);
         looprecoveredValue10: while (true) {
            int recoveredValue11 = recoveredValue6.length;
            if (recoveredValue9 == recoveredValue11) {
               try {
                  com.spire.presentation.packages.sprmb recoveredValue12 = ((com.spire.presentation.packages.sprxfc)(this)).spr_u203C_;
                  boolean recoveredValue13 = ((java.lang.Object)(recoveredValue12) instanceof com.spire.presentation.packages.sprnnb);
                  if ((recoveredValue13 ? 1 : 0) == 0) {
                     com.spire.presentation.packages.sprmke recoveredValue20 = new com.spire.presentation.packages.sprmke((com.spire.presentation.packages.sprije)((new com.spire.presentation.packages.sprije((com.spire.presentation.packages.sprtzd)((com.spire.presentation.packages.sprji.spr_u2022_))))), (com.spire.presentation.packages.spra)((new com.spire.presentation.packages.sprlqe((byte[])(recoveredValue6)))));
                     com.spire.presentation.packages.sprmke recoveredValue21 = recoveredValue20;
                     java.lang.String recoveredValue22 = "DER";
                     byte[] recoveredValue23 = ((com.spire.presentation.packages.sprmke)(recoveredValue20)).spr_u2339__u201C_((java.lang.String)(recoveredValue22));
                     return (byte[])(recoveredValue23);
                  } else {
                     com.spire.presentation.packages.sprmke recoveredValue39 = new com.spire.presentation.packages.sprmke((com.spire.presentation.packages.sprije)((new com.spire.presentation.packages.sprije((com.spire.presentation.packages.sprtzd)((com.spire.presentation.packages.sprji.spr_u2022_)), (com.spire.presentation.packages.spra)((new com.spire.presentation.packages.sprsme((com.spire.presentation.packages.sprtzd)((new com.spire.presentation.packages.sprtzd((java.lang.String)((((com.spire.presentation.packages.sprmb)((((com.spire.presentation.packages.sprxfc)(this)).spr_u203C_))).spr_u3180__uFEFF__u2014_()))))), (com.spire.presentation.packages.sprtzd)((new com.spire.presentation.packages.sprtzd((java.lang.String)((((com.spire.presentation.packages.sprmb)((((com.spire.presentation.packages.sprxfc)(this)).spr_u203C_))).spr_u2539_()))))))))))), (com.spire.presentation.packages.spra)((new com.spire.presentation.packages.sprlqe((byte[])(recoveredValue6)))));
                     com.spire.presentation.packages.sprmke recoveredValue40 = recoveredValue39;
                     java.lang.String recoveredValue41 = "DER";
                     byte[] recoveredValue42 = ((com.spire.presentation.packages.sprmke)(recoveredValue39)).spr_u2339__u201C_((java.lang.String)(recoveredValue41));
                     return (byte[])(recoveredValue42);
                  }
               } catch (java.io.IOException recoveredValue43) {
                  return (byte[])(null);
               }
            } else {
               int recoveredValue44 = recoveredValue2.length;
               int recoveredValue45 = (recoveredValue44 - 1);
               int recoveredValue46 = (recoveredValue45 - recoveredValue8);
               byte recoveredValue47 = recoveredValue2[recoveredValue46];
               int recoveredValue48 = recoveredValue8 + (1);
               recoveredValue6[recoveredValue8] = recoveredValue47;
               int recoveredValue49 = (int)(recoveredValue48);
               int recoveredValue50 = (int)(recoveredValue48);
               recoveredValue8 = recoveredValue49;
               recoveredValue9 = recoveredValue50;
               continue looprecoveredValue10;
            }
         }
      } else {
         int recoveredValue51 = recoveredValue2.length;
         int recoveredValue52 = (recoveredValue51 - 1);
         byte[] recoveredValue53 = new byte[recoveredValue52];
         byte[] recoveredValue54 = recoveredValue53;
         int recoveredValue55 = 0;
         int recoveredValue56 = (int)(recoveredValue55);
         int recoveredValue57 = (int)(0);
         looprecoveredValue58: while (true) {
            int recoveredValue59 = recoveredValue54.length;
            if (recoveredValue57 == recoveredValue59) {
               try {
                  com.spire.presentation.packages.sprmb recoveredValue60 = ((com.spire.presentation.packages.sprxfc)(this)).spr_u203C_;
                  boolean recoveredValue61 = ((java.lang.Object)(recoveredValue60) instanceof com.spire.presentation.packages.sprnnb);
                  if ((recoveredValue61 ? 1 : 0) == 0) {
                     com.spire.presentation.packages.sprmke recoveredValue68 = new com.spire.presentation.packages.sprmke((com.spire.presentation.packages.sprije)((new com.spire.presentation.packages.sprije((com.spire.presentation.packages.sprtzd)((com.spire.presentation.packages.sprji.spr_u2022_))))), (com.spire.presentation.packages.spra)((new com.spire.presentation.packages.sprlqe((byte[])(recoveredValue54)))));
                     com.spire.presentation.packages.sprmke recoveredValue69 = recoveredValue68;
                     java.lang.String recoveredValue70 = "DER";
                     byte[] recoveredValue71 = ((com.spire.presentation.packages.sprmke)(recoveredValue68)).spr_u2339__u201C_((java.lang.String)(recoveredValue70));
                     return (byte[])(recoveredValue71);
                  } else {
                     com.spire.presentation.packages.sprmke recoveredValue87 = new com.spire.presentation.packages.sprmke((com.spire.presentation.packages.sprije)((new com.spire.presentation.packages.sprije((com.spire.presentation.packages.sprtzd)((com.spire.presentation.packages.sprji.spr_u2022_)), (com.spire.presentation.packages.spra)((new com.spire.presentation.packages.sprsme((com.spire.presentation.packages.sprtzd)((new com.spire.presentation.packages.sprtzd((java.lang.String)((((com.spire.presentation.packages.sprmb)((((com.spire.presentation.packages.sprxfc)(this)).spr_u203C_))).spr_u3180__uFEFF__u2014_()))))), (com.spire.presentation.packages.sprtzd)((new com.spire.presentation.packages.sprtzd((java.lang.String)((((com.spire.presentation.packages.sprmb)((((com.spire.presentation.packages.sprxfc)(this)).spr_u203C_))).spr_u2539_()))))))))))), (com.spire.presentation.packages.spra)((new com.spire.presentation.packages.sprlqe((byte[])(recoveredValue54)))));
                     com.spire.presentation.packages.sprmke recoveredValue88 = recoveredValue87;
                     java.lang.String recoveredValue89 = "DER";
                     byte[] recoveredValue90 = ((com.spire.presentation.packages.sprmke)(recoveredValue87)).spr_u2339__u201C_((java.lang.String)(recoveredValue89));
                     return (byte[])(recoveredValue90);
                  }
               } catch (java.io.IOException recoveredValue91) {
                  return (byte[])(null);
               }
            } else {
               int recoveredValue92 = recoveredValue2.length;
               int recoveredValue93 = (recoveredValue92 - 1);
               int recoveredValue94 = (recoveredValue93 - recoveredValue56);
               byte recoveredValue95 = recoveredValue2[recoveredValue94];
               int recoveredValue96 = recoveredValue56 + (1);
               recoveredValue54[recoveredValue56] = recoveredValue95;
               int recoveredValue97 = (int)(recoveredValue96);
               int recoveredValue98 = (int)(recoveredValue96);
               recoveredValue56 = recoveredValue97;
               recoveredValue57 = recoveredValue98;
               continue looprecoveredValue58;
            }
         }
      }
   }

   public sprxfc() {
   }

   @Override
   public BigInteger spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() {
      return this.spr_u2031_;
   }

   @Override
   public boolean equals(Object object) {
      if (!(object instanceof sprnc)) {
         return false;
      }

      sprnc sprnc = (sprnc)object;
      return this.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */().equals(sprnc.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */())
         && this.spr_u25D1_/* $VF was: spr◑ */().spr_u2506__uFEFF__u2014_/* $VF was: spr┆﻿— */().equals(sprnc.spr_u25D1_/* $VF was: spr◑ */().spr_u2506__uFEFF__u2014_/* $VF was: spr┆﻿— */())
         && this.spr_u25D1_/* $VF was: spr◑ */().spr_u2539_/* $VF was: spr┹ */().equals(sprnc.spr_u25D1_/* $VF was: spr◑ */().spr_u2539_/* $VF was: spr┹ */())
         && this.spr_u257A__u2031_/* $VF was: spr╺‱ */(
            this.spr_u25D1_/* $VF was: spr◑ */().spr_u2543__uFEFF__u2014_/* $VF was: spr╃﻿— */(), sprnc.spr_u25D1_/* $VF was: spr◑ */().spr_u2543__uFEFF__u2014_/* $VF was: spr╃﻿— */()
         );
   }

   @Override
   public sprmb spr_u25D1_/* $VF was: spr◑ */() {
      return this.spr_u203C_;
   }

   private boolean spr_u257A__u2031_(java.lang.Object arg0, java.lang.Object arg1) {
      if (((java.lang.Object)(arg0)) != ((java.lang.Object)(arg1))) {
         if (arg0 != null) {
            boolean recoveredValue0 = ((java.lang.Object)(arg0)).equals((java.lang.Object)(arg1));
            return recoveredValue0;
         } else {
            return ((0 & 1) != 0);
         }
      } else {
         return ((1 & 1) != 0);
      }
   }
}
