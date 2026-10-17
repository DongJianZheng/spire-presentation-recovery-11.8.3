package com.spire.presentation.packages;

import java.io.IOException;
import java.math.BigInteger;

public class sprqfc implements sprpc {
   public static final long spr_u203C_ = -6251023343619275990L;
   private BigInteger spr_u201D_;
   private transient sprmb spr_u2031_;

   public sprqfc(sprpc sprpc) {
      this.spr_u201D_ = sprpc.spr_u3181_();
      this.spr_u2031_ = sprpc.spr_u25D1_/* $VF was: spr◑ */();
   }

   @Override
   public BigInteger spr_u3181_() {
      return this.spr_u201D_;
   }

   public sprqfc(BigInteger biginteger, sprnnb sprnnb) {
      this.spr_u201D_ = biginteger;
      this.spr_u2031_ = sprnnb;
   }

   public sprqfc(sprqnb sprqnb) {
      this.spr_u201D_ = sprqnb.spr_u3181_();
      this.spr_u2031_ = new sprnnb(new sprrob(sprqnb.spr_u2523__u2046_/* $VF was: spr┣⁆ */(), sprqnb.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */(), sprqnb.spr_u2026__u00A9_/* $VF was: spr…© */()));
   }

   @Override
   public String getAlgorithm() {
      return sprgpr.spr_u2156__u201C_/* $VF was: spr⅖“ */("K(_3?S=W");
   }

   @Override
   public sprmb spr_u25D1_/* $VF was: spr◑ */() {
      return this.spr_u2031_;
   }

   @Override
   public String toString() {
      StringBuffer stringbuffer = new StringBuffer();
      String s = System.getProperty(sprriq.spr_u2156__u201C_/* $VF was: spr⅖“ */("ZgXk\u0018}S~W|WzY|"));
      stringbuffer.append(sprgpr.spr_u2156__u201C_/* $VF was: spr⅖“ */(" C4XT8V<G\\\u0012n\u000be\u0004,,i\u001e")).append(s);
      stringbuffer.append(sprriq.spr_u2156__u201C_/* $VF was: spr⅖“ */(".\u0016.\u0016.\u0016.\u0016.\u0016.\u0016w\f.")).append(this.spr_u3181_().toString(16)).append(s);
      return stringbuffer.toString();
   }

   public sprqfc(sprpcd sprpcd, sprnnb sprnnb) {
      this.spr_u201D_ = sprpcd.spr_u3181_();
      this.spr_u2031_ = sprnnb;
   }

   @Override
   public String getFormat() {
      return sprgpr.spr_u2156__u201C_/* $VF was: spr⅖“ */("?\"R<^");
   }

   @Override
   public boolean equals(Object object) {
      if (object instanceof sprqfc) {
         sprqfc sprqfc = (sprqfc)object;
         return this.spr_u201D_.equals(sprqfc.spr_u201D_) && this.spr_u2031_.equals(sprqfc.spr_u2031_);
      } else {
         return false;
      }
   }

   public sprqfc(sprdce sprdce) {
      sprsme sprsme = new sprsme((sprbne)sprdce.spr_u203B__u21AE_/* $VF was: spr※↮ */().spr_u25D1_/* $VF was: spr◑ */());

      try {
         byte[] abyte;
         byte[] abyte2 = new byte[(abyte = ((sprlqe)sprdce.spr_u2156__u21A0_/* $VF was: spr⅖↠ */()).spr_u222D__u21C6_/* $VF was: spr∭⇆ */()).length];
         byte b0 = 1;
         byte[] abyte1 = abyte2;

         int i;
         for (int j = i = 0; j != abyte.length; j = i) {
            int k = i;
            b0 = abyte[abyte.length - 1 - i];
            i++;
            abyte1[k] = b0;
         }

         this.spr_u201D_ = new BigInteger(1, abyte1);
      } catch (IOException ioexception) {
         throw new IllegalArgumentException(sprriq.spr_u2156__u201C_/* $VF was: spr⅖“ */("gXxWb_j\u0016gXhY.EzD{UzC|S._`\u0016Iy]b=\u0002?\u0006.F{Tb_m\u0016eSw"));
      }

      this.spr_u2031_ = sprnnb.spr_u254B__u2030_/* $VF was: spr╋‰ */(sprsme);
   }

   @Override
   public byte[] getEncoded() {
      java.math.BigInteger recoveredValue0 = ((com.spire.presentation.packages.sprqfc)(this)).spr_u3181_();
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
                  com.spire.presentation.packages.sprmb recoveredValue12 = ((com.spire.presentation.packages.sprqfc)(this)).spr_u2031_;
                  boolean recoveredValue13 = ((java.lang.Object)(recoveredValue12) instanceof com.spire.presentation.packages.sprnnb);
                  if ((recoveredValue13 ? 1 : 0) == 0) {
                     com.spire.presentation.packages.sprdce recoveredValue20 = new com.spire.presentation.packages.sprdce((com.spire.presentation.packages.sprije)((new com.spire.presentation.packages.sprije((com.spire.presentation.packages.sprtzd)((com.spire.presentation.packages.sprji.spr_u2022_))))), (com.spire.presentation.packages.spra)((new com.spire.presentation.packages.sprlqe((byte[])(recoveredValue6)))));
                     com.spire.presentation.packages.sprdce recoveredValue21 = recoveredValue20;
                     byte[] recoveredValue22 = com.spire.presentation.packages.sprdqc.spr_u2243__u2046_((com.spire.presentation.packages.sprdce)(recoveredValue20));
                     return (byte[])(recoveredValue22);
                  } else {
                     com.spire.presentation.packages.sprmb recoveredValue23 = ((com.spire.presentation.packages.sprqfc)(this)).spr_u2031_;
                     java.lang.String recoveredValue24 = ((com.spire.presentation.packages.sprmb)(recoveredValue23)).spr_u2543__uFEFF__u2014_();
                     if (recoveredValue24 == null) {
                        com.spire.presentation.packages.sprdce recoveredValue41 = new com.spire.presentation.packages.sprdce((com.spire.presentation.packages.sprije)((new com.spire.presentation.packages.sprije((com.spire.presentation.packages.sprtzd)((com.spire.presentation.packages.sprji.spr_u2022_)), (com.spire.presentation.packages.spra)((new com.spire.presentation.packages.sprsme((com.spire.presentation.packages.sprtzd)((new com.spire.presentation.packages.sprtzd((java.lang.String)((((com.spire.presentation.packages.sprmb)((((com.spire.presentation.packages.sprqfc)(this)).spr_u2031_))).spr_u3180__uFEFF__u2014_()))))), (com.spire.presentation.packages.sprtzd)((new com.spire.presentation.packages.sprtzd((java.lang.String)((((com.spire.presentation.packages.sprmb)((((com.spire.presentation.packages.sprqfc)(this)).spr_u2031_))).spr_u2539_()))))))))))), (com.spire.presentation.packages.spra)((new com.spire.presentation.packages.sprlqe((byte[])(recoveredValue6)))));
                        com.spire.presentation.packages.sprdce recoveredValue42 = recoveredValue41;
                        byte[] recoveredValue43 = com.spire.presentation.packages.sprdqc.spr_u2243__u2046_((com.spire.presentation.packages.sprdce)(recoveredValue41));
                        return (byte[])(recoveredValue43);
                     } else {
                        com.spire.presentation.packages.sprdce recoveredValue63 = new com.spire.presentation.packages.sprdce((com.spire.presentation.packages.sprije)((new com.spire.presentation.packages.sprije((com.spire.presentation.packages.sprtzd)((com.spire.presentation.packages.sprji.spr_u2022_)), (com.spire.presentation.packages.spra)((new com.spire.presentation.packages.sprsme((com.spire.presentation.packages.sprtzd)((new com.spire.presentation.packages.sprtzd((java.lang.String)((((com.spire.presentation.packages.sprmb)((((com.spire.presentation.packages.sprqfc)(this)).spr_u2031_))).spr_u3180__uFEFF__u2014_()))))), (com.spire.presentation.packages.sprtzd)((new com.spire.presentation.packages.sprtzd((java.lang.String)((((com.spire.presentation.packages.sprmb)((((com.spire.presentation.packages.sprqfc)(this)).spr_u2031_))).spr_u2539_()))))), (com.spire.presentation.packages.sprtzd)((new com.spire.presentation.packages.sprtzd((java.lang.String)((((com.spire.presentation.packages.sprmb)((((com.spire.presentation.packages.sprqfc)(this)).spr_u2031_))).spr_u2543__uFEFF__u2014_()))))))))))), (com.spire.presentation.packages.spra)((new com.spire.presentation.packages.sprlqe((byte[])(recoveredValue6)))));
                        com.spire.presentation.packages.sprdce recoveredValue64 = recoveredValue63;
                        byte[] recoveredValue65 = com.spire.presentation.packages.sprdqc.spr_u2243__u2046_((com.spire.presentation.packages.sprdce)(recoveredValue63));
                        return (byte[])(recoveredValue65);
                     }
                  }
               } catch (java.io.IOException recoveredValue66) {
                  return (byte[])(null);
               }
            } else {
               int recoveredValue67 = recoveredValue2.length;
               int recoveredValue68 = (recoveredValue67 - 1);
               int recoveredValue69 = (recoveredValue68 - recoveredValue8);
               byte recoveredValue70 = recoveredValue2[recoveredValue69];
               int recoveredValue71 = recoveredValue8 + (1);
               recoveredValue6[recoveredValue8] = recoveredValue70;
               int recoveredValue72 = (int)(recoveredValue71);
               int recoveredValue73 = (int)(recoveredValue71);
               recoveredValue8 = recoveredValue72;
               recoveredValue9 = recoveredValue73;
               continue looprecoveredValue10;
            }
         }
      } else {
         int recoveredValue74 = recoveredValue2.length;
         int recoveredValue75 = (recoveredValue74 - 1);
         byte[] recoveredValue76 = new byte[recoveredValue75];
         byte[] recoveredValue77 = recoveredValue76;
         int recoveredValue78 = 0;
         int recoveredValue79 = (int)(recoveredValue78);
         int recoveredValue80 = (int)(0);
         looprecoveredValue81: while (true) {
            int recoveredValue82 = recoveredValue77.length;
            if (recoveredValue80 == recoveredValue82) {
               try {
                  com.spire.presentation.packages.sprmb recoveredValue83 = ((com.spire.presentation.packages.sprqfc)(this)).spr_u2031_;
                  boolean recoveredValue84 = ((java.lang.Object)(recoveredValue83) instanceof com.spire.presentation.packages.sprnnb);
                  if ((recoveredValue84 ? 1 : 0) == 0) {
                     com.spire.presentation.packages.sprdce recoveredValue91 = new com.spire.presentation.packages.sprdce((com.spire.presentation.packages.sprije)((new com.spire.presentation.packages.sprije((com.spire.presentation.packages.sprtzd)((com.spire.presentation.packages.sprji.spr_u2022_))))), (com.spire.presentation.packages.spra)((new com.spire.presentation.packages.sprlqe((byte[])(recoveredValue77)))));
                     com.spire.presentation.packages.sprdce recoveredValue92 = recoveredValue91;
                     byte[] recoveredValue93 = com.spire.presentation.packages.sprdqc.spr_u2243__u2046_((com.spire.presentation.packages.sprdce)(recoveredValue91));
                     return (byte[])(recoveredValue93);
                  } else {
                     com.spire.presentation.packages.sprmb recoveredValue94 = ((com.spire.presentation.packages.sprqfc)(this)).spr_u2031_;
                     java.lang.String recoveredValue95 = ((com.spire.presentation.packages.sprmb)(recoveredValue94)).spr_u2543__uFEFF__u2014_();
                     if (recoveredValue95 == null) {
                        com.spire.presentation.packages.sprdce recoveredValue112 = new com.spire.presentation.packages.sprdce((com.spire.presentation.packages.sprije)((new com.spire.presentation.packages.sprije((com.spire.presentation.packages.sprtzd)((com.spire.presentation.packages.sprji.spr_u2022_)), (com.spire.presentation.packages.spra)((new com.spire.presentation.packages.sprsme((com.spire.presentation.packages.sprtzd)((new com.spire.presentation.packages.sprtzd((java.lang.String)((((com.spire.presentation.packages.sprmb)((((com.spire.presentation.packages.sprqfc)(this)).spr_u2031_))).spr_u3180__uFEFF__u2014_()))))), (com.spire.presentation.packages.sprtzd)((new com.spire.presentation.packages.sprtzd((java.lang.String)((((com.spire.presentation.packages.sprmb)((((com.spire.presentation.packages.sprqfc)(this)).spr_u2031_))).spr_u2539_()))))))))))), (com.spire.presentation.packages.spra)((new com.spire.presentation.packages.sprlqe((byte[])(recoveredValue77)))));
                        com.spire.presentation.packages.sprdce recoveredValue113 = recoveredValue112;
                        byte[] recoveredValue114 = com.spire.presentation.packages.sprdqc.spr_u2243__u2046_((com.spire.presentation.packages.sprdce)(recoveredValue112));
                        return (byte[])(recoveredValue114);
                     } else {
                        com.spire.presentation.packages.sprdce recoveredValue134 = new com.spire.presentation.packages.sprdce((com.spire.presentation.packages.sprije)((new com.spire.presentation.packages.sprije((com.spire.presentation.packages.sprtzd)((com.spire.presentation.packages.sprji.spr_u2022_)), (com.spire.presentation.packages.spra)((new com.spire.presentation.packages.sprsme((com.spire.presentation.packages.sprtzd)((new com.spire.presentation.packages.sprtzd((java.lang.String)((((com.spire.presentation.packages.sprmb)((((com.spire.presentation.packages.sprqfc)(this)).spr_u2031_))).spr_u3180__uFEFF__u2014_()))))), (com.spire.presentation.packages.sprtzd)((new com.spire.presentation.packages.sprtzd((java.lang.String)((((com.spire.presentation.packages.sprmb)((((com.spire.presentation.packages.sprqfc)(this)).spr_u2031_))).spr_u2539_()))))), (com.spire.presentation.packages.sprtzd)((new com.spire.presentation.packages.sprtzd((java.lang.String)((((com.spire.presentation.packages.sprmb)((((com.spire.presentation.packages.sprqfc)(this)).spr_u2031_))).spr_u2543__uFEFF__u2014_()))))))))))), (com.spire.presentation.packages.spra)((new com.spire.presentation.packages.sprlqe((byte[])(recoveredValue77)))));
                        com.spire.presentation.packages.sprdce recoveredValue135 = recoveredValue134;
                        byte[] recoveredValue136 = com.spire.presentation.packages.sprdqc.spr_u2243__u2046_((com.spire.presentation.packages.sprdce)(recoveredValue134));
                        return (byte[])(recoveredValue136);
                     }
                  }
               } catch (java.io.IOException recoveredValue137) {
                  return (byte[])(null);
               }
            } else {
               int recoveredValue138 = recoveredValue2.length;
               int recoveredValue139 = (recoveredValue138 - 1);
               int recoveredValue140 = (recoveredValue139 - recoveredValue79);
               byte recoveredValue141 = recoveredValue2[recoveredValue140];
               int recoveredValue142 = recoveredValue79 + (1);
               recoveredValue77[recoveredValue79] = recoveredValue141;
               int recoveredValue143 = (int)(recoveredValue142);
               int recoveredValue144 = (int)(recoveredValue142);
               recoveredValue79 = recoveredValue143;
               recoveredValue80 = recoveredValue144;
               continue looprecoveredValue81;
            }
         }
      }
   }

   @Override
   public int hashCode() {
      return this.spr_u201D_.hashCode() ^ this.spr_u2031_.hashCode();
   }
}
