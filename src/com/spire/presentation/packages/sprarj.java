package com.spire.presentation.packages;

import java.io.IOException;
import java.math.BigInteger;
import java.security.InvalidKeyException;
import java.util.Enumeration;

public class sprarj implements sprpr, sprof {
   private BigInteger spr_u2026_;
   private transient sprci spr_u203C_;
   private transient sprof spr_u201D_ = new sprtlj();
   public static final long spr_u2031_ = 8581661527592305464L;

   @Override
   public String getFormat() {
      return spratc.spr_u2156__u201C_/* $VF was: spr⅖“ */("1\u0017\"\u000fBd");
   }

   public sprarj() {
   }

   @Override
   public Enumeration spr_u2109_/* $VF was: spr℉ */() {
      return this.spr_u201D_.spr_u2109_/* $VF was: spr℉ */();
   }

   @Override
   public String getAlgorithm() {
      return sprlaq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000\u0004\u0014\u001ft\u007fv{");
   }

   public sprarj(sprzrk sprzrk, spryxh spryxh) {
      this.spr_u2026_ = sprzrk.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
      this.spr_u203C_ = spryxh;
      if (spryxh == null) {
         throw new IllegalArgumentException(spratc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012,\u0004?A5\u0012|\u000f)\r0"));
      }
   }

   @Override
   public String toString() {
      try {
         return sprwhj.spr_u2446__u233E_/* $VF was: spr⑆⌾ */(
            sprlaq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000\u0004\u0014\u001ft\u007fv{"),
            this.spr_u2026_,
            ((sprzrk)sprepj.spr_u222B__u2046_/* $VF was: spr∫⁆ */(this)).spr_u25D1_/* $VF was: spr◑ */()
         );
      } catch (InvalidKeyException invalidkeyexception) {
         throw new IllegalStateException(invalidkeyexception.getMessage());
      }
   }

   public sprarj(sprdph sprdph) {
      this.spr_u2026_ = sprdph.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
      this.spr_u203C_ = new spryxh(new sprmsh(sprdph.spr_u2523__u2046_/* $VF was: spr┣⁆ */(), sprdph.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */(), sprdph.spr_u2026__u00A9_/* $VF was: spr…© */()));
   }

   @Override
   public sprco spr_u25CD__u2013_/* $VF was: spr◍– */(sprlem sprlem) {
      return this.spr_u201D_.spr_u25CD__u2013_/* $VF was: spr◍– */(sprlem);
   }

   @Override
   public BigInteger spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() {
      return this.spr_u2026_;
   }

   public sprarj(sprpr sprpr) {
      this.spr_u2026_ = sprpr.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
      this.spr_u203C_ = sprpr.spr_u25D1_/* $VF was: spr◑ */();
   }

   @Override
   public void spr_u215F__uFEFF__u2014_/* $VF was: spr⅟﻿— */(sprlem sprlem, sprco sprco) {
      this.spr_u201D_.spr_u215F__uFEFF__u2014_/* $VF was: spr⅟﻿— */(sprlem, sprco);
   }

   @Override
   public sprci spr_u25D1_/* $VF was: spr◑ */() {
      return this.spr_u203C_;
   }

   @Override
   public boolean equals(Object object) {
      if (!(object instanceof sprpr)) {
         return false;
      }

      sprpr sprpr = (sprpr)object;
      return this.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */().equals(sprpr.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */())
         && this.spr_u25D1_/* $VF was: spr◑ */().spr_u2506__uFEFF__u2014_/* $VF was: spr┆﻿— */().equals(sprpr.spr_u25D1_/* $VF was: spr◑ */().spr_u2506__uFEFF__u2014_/* $VF was: spr┆﻿— */())
         && this.spr_u25D1_/* $VF was: spr◑ */().spr_u2539_/* $VF was: spr┹ */().equals(sprpr.spr_u25D1_/* $VF was: spr◑ */().spr_u2539_/* $VF was: spr┹ */())
         && this.spr_u257A__u2031_/* $VF was: spr╺‱ */(
            this.spr_u25D1_/* $VF was: spr◑ */().spr_u2543__uFEFF__u2014_/* $VF was: spr╃﻿— */(), sprpr.spr_u25D1_/* $VF was: spr◑ */().spr_u2543__uFEFF__u2014_/* $VF was: spr╃﻿— */()
         );
   }

   public sprarj(sprcom sprcom) throws IOException {
      sprxum sprxum = com.spire.presentation.packages.sprxum.spr_u2531__u201C_/* $VF was: spr┱“ */(sprcom.spr_u25D1__u21C7_/* $VF was: spr◑⇇ */().spr_u25D1_/* $VF was: spr◑ */());
      sprco sprco;
      sprarj sprarj;
      if ((sprco = sprcom.spr_u2518__u21C7_/* $VF was: spr┘⇇ */()) instanceof sprktm) {
         sprarj = this;
         this.spr_u2026_ = sprktm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprco).spr_u322C__u20DD__u21C6_/* $VF was: spr㈬⃝⇆ */();
      } else {
         byte[] abyte;
         byte[] abyte2 = new byte[(abyte = sproug.spr_u2531__u201C_/* $VF was: spr┱“ */(sprcom.spr_u2518__u21C7_/* $VF was: spr┘⇇ */()).spr_u222D__u21C6_/* $VF was: spr∭⇆ */()).length];
         byte b0 = 1;
         byte[] abyte1 = abyte2;

         int i;
         for (int j = i = 0; j != abyte.length; j = i) {
            int k = i;
            b0 = abyte[abyte.length - 1 - i];
            i++;
            abyte1[k] = b0;
         }

         sprarj = this;
         this.spr_u2026_ = new BigInteger(1, abyte1);
      }

      sprarj.spr_u203C_ = spryxh.spr_u257F__u233B_/* $VF was: spr╿⌻ */(sprxum);
   }

   @Override
   public int hashCode() {
      return this.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */().hashCode() ^ this.spr_u203C_.hashCode();
   }

   @Override
   public byte[] getEncoded() {
      java.math.BigInteger recoveredValue0 = ((com.spire.presentation.packages.sprarj)(this)).spr_u2546__uFEFF__u2014_();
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
                  com.spire.presentation.packages.sprci recoveredValue12 = ((com.spire.presentation.packages.sprarj)(this)).spr_u203C_;
                  boolean recoveredValue13 = ((java.lang.Object)(recoveredValue12) instanceof com.spire.presentation.packages.spryxh);
                  if ((recoveredValue13 ? 1 : 0) == 0) {
                     com.spire.presentation.packages.sprcom recoveredValue20 = new com.spire.presentation.packages.sprcom((com.spire.presentation.packages.sprddm)((new com.spire.presentation.packages.sprddm((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprqo.spr_uFE34_))))), (com.spire.presentation.packages.sprco)((new com.spire.presentation.packages.sprfvg((byte[])(recoveredValue6)))));
                     com.spire.presentation.packages.sprcom recoveredValue21 = recoveredValue20;
                     java.lang.String recoveredValue22 = "DER";
                     byte[] recoveredValue23 = ((com.spire.presentation.packages.sprcom)(recoveredValue20)).spr_u2339__u201C_((java.lang.String)(recoveredValue22));
                     return (byte[])(recoveredValue23);
                  } else {
                     com.spire.presentation.packages.sprcom recoveredValue39 = new com.spire.presentation.packages.sprcom((com.spire.presentation.packages.sprddm)((new com.spire.presentation.packages.sprddm((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprqo.spr_uFE34_)), (com.spire.presentation.packages.sprco)((new com.spire.presentation.packages.sprxum((com.spire.presentation.packages.sprlem)((new com.spire.presentation.packages.sprlem((java.lang.String)((((com.spire.presentation.packages.sprci)((((com.spire.presentation.packages.sprarj)(this)).spr_u203C_))).spr_u3180__uFEFF__u2014_()))))), (com.spire.presentation.packages.sprlem)((new com.spire.presentation.packages.sprlem((java.lang.String)((((com.spire.presentation.packages.sprci)((((com.spire.presentation.packages.sprarj)(this)).spr_u203C_))).spr_u2539_()))))))))))), (com.spire.presentation.packages.sprco)((new com.spire.presentation.packages.sprfvg((byte[])(recoveredValue6)))));
                     com.spire.presentation.packages.sprcom recoveredValue40 = recoveredValue39;
                     java.lang.String recoveredValue41 = "DER";
                     byte[] recoveredValue42 = ((com.spire.presentation.packages.sprcom)(recoveredValue39)).spr_u2339__u201C_((java.lang.String)(recoveredValue41));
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
                  com.spire.presentation.packages.sprci recoveredValue60 = ((com.spire.presentation.packages.sprarj)(this)).spr_u203C_;
                  boolean recoveredValue61 = ((java.lang.Object)(recoveredValue60) instanceof com.spire.presentation.packages.spryxh);
                  if ((recoveredValue61 ? 1 : 0) == 0) {
                     com.spire.presentation.packages.sprcom recoveredValue68 = new com.spire.presentation.packages.sprcom((com.spire.presentation.packages.sprddm)((new com.spire.presentation.packages.sprddm((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprqo.spr_uFE34_))))), (com.spire.presentation.packages.sprco)((new com.spire.presentation.packages.sprfvg((byte[])(recoveredValue54)))));
                     com.spire.presentation.packages.sprcom recoveredValue69 = recoveredValue68;
                     java.lang.String recoveredValue70 = "DER";
                     byte[] recoveredValue71 = ((com.spire.presentation.packages.sprcom)(recoveredValue68)).spr_u2339__u201C_((java.lang.String)(recoveredValue70));
                     return (byte[])(recoveredValue71);
                  } else {
                     com.spire.presentation.packages.sprcom recoveredValue87 = new com.spire.presentation.packages.sprcom((com.spire.presentation.packages.sprddm)((new com.spire.presentation.packages.sprddm((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprqo.spr_uFE34_)), (com.spire.presentation.packages.sprco)((new com.spire.presentation.packages.sprxum((com.spire.presentation.packages.sprlem)((new com.spire.presentation.packages.sprlem((java.lang.String)((((com.spire.presentation.packages.sprci)((((com.spire.presentation.packages.sprarj)(this)).spr_u203C_))).spr_u3180__uFEFF__u2014_()))))), (com.spire.presentation.packages.sprlem)((new com.spire.presentation.packages.sprlem((java.lang.String)((((com.spire.presentation.packages.sprci)((((com.spire.presentation.packages.sprarj)(this)).spr_u203C_))).spr_u2539_()))))))))))), (com.spire.presentation.packages.sprco)((new com.spire.presentation.packages.sprfvg((byte[])(recoveredValue54)))));
                     com.spire.presentation.packages.sprcom recoveredValue88 = recoveredValue87;
                     java.lang.String recoveredValue89 = "DER";
                     byte[] recoveredValue90 = ((com.spire.presentation.packages.sprcom)(recoveredValue87)).spr_u2339__u201C_((java.lang.String)(recoveredValue89));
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
