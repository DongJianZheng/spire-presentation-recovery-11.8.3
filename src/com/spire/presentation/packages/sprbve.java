package com.spire.presentation.packages;

import java.io.IOException;
import java.security.Principal;
import java.security.cert.CertSelector;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import javax.security.auth.x500.X500Principal;

/** @deprecated */
public class sprbve implements CertSelector, sprhd {
   public final sprco spr_u2031_;

   @Override
   public boolean equals(Object object) {
      if (object == this) {
         return true;
      }

      if (!(object instanceof sprbve)) {
         return false;
      }

      sprbve sprbve = (sprbve)object;
      return this.spr_u2031_.equals(sprbve.spr_u2031_);
   }

   public sprbve(X500Principal x500principal) throws IOException {
      this(new sprdzh(x500principal.getEncoded()));
   }

   @Override
   public int hashCode() {
      return this.spr_u2031_.hashCode();
   }

   public sprbve(sprtgm sprtgm) {
      this.spr_u2031_ = sprtgm.spr_u2022_/* $VF was: spr• */();
   }

   @Override
   public boolean spr_u2021_/* $VF was: spr‡ */(Object object) {
      return !(object instanceof X509Certificate) ? false : this.match((Certificate)object);
   }

   public java.security.Principal[] spr_u2021__u201D_() {
      java.lang.Object[] recoveredValue0 = this.spr_u2542__u2019_();
      java.lang.Object[] recoveredValue1 = recoveredValue0;
      java.util.ArrayList recoveredValue3 = new java.util.ArrayList();
      java.util.ArrayList recoveredValue4 = recoveredValue3;
      int recoveredValue5 = 0;
      int recoveredValue6 = (int)(recoveredValue5);
      int recoveredValue7 = (int)(0);
      looprecoveredValue8: while (true) {
         int recoveredValue9 = recoveredValue1.length;
         if (recoveredValue7 == recoveredValue9) {
            int recoveredValue10 = ((java.util.List)(recoveredValue4)).size();
            java.security.Principal[] recoveredValue11 = new java.security.Principal[recoveredValue10];
            java.lang.Object[] recoveredValue12 = ((java.util.List)(recoveredValue4)).toArray((java.lang.Object[])(recoveredValue11));
            java.security.Principal[] recoveredValue13 = (java.security.Principal[])((java.lang.Object)(recoveredValue12));
            java.security.Principal[] recoveredValue14 = (java.security.Principal[])((java.lang.Object)(recoveredValue13));
            return (java.security.Principal[])(recoveredValue14);
         } else {
            java.lang.Object recoveredValue15 = recoveredValue1[recoveredValue6];
            boolean recoveredValue16 = ((java.lang.Object)(recoveredValue15) instanceof java.security.Principal);
            if ((recoveredValue16 ? 1 : 0) == 0) {
               int recoveredValue17 = recoveredValue6 + (1);
               int recoveredValue18 = (int)(recoveredValue17);
               int recoveredValue19 = (int)(recoveredValue17);
               recoveredValue6 = recoveredValue18;
               recoveredValue7 = recoveredValue19;
               continue looprecoveredValue8;
            } else {
               java.lang.Object recoveredValue20 = recoveredValue1[recoveredValue6];
               boolean recoveredValue21 = ((java.util.List)(recoveredValue4)).add((java.lang.Object)(recoveredValue20));
               int recoveredValue22 = recoveredValue6 + (1);
               int recoveredValue23 = (int)(recoveredValue22);
               int recoveredValue24 = (int)(recoveredValue22);
               recoveredValue6 = recoveredValue23;
               recoveredValue7 = recoveredValue24;
               continue looprecoveredValue8;
            }
         }
      }
   }

   @Override
   public Object clone() {
      return new sprbve(sprtgm.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u2031_));
   }

   @Override
   public boolean match(Certificate certificate) {
      if (!(certificate instanceof X509Certificate)) {
         return false;
      }

      X509Certificate x509certificate = (X509Certificate)certificate;
      if (this.spr_u2031_ instanceof sprhem) {
         sprhem sprhem;
         if ((sprhem = (sprhem)this.spr_u2031_).spr_u2545__u21AE_/* $VF was: spr╅↮ */() != null) {
            if (sprhem.spr_u2545__u21AE_/* $VF was: spr╅↮ */().spr_u21A0__u21AE_/* $VF was: spr↠↮ */().spr_u2021__u232E_/* $VF was: spr‡⌮ */(x509certificate.getSerialNumber())
               && this.spr_u258E__u222C_/* $VF was: spr▎∬ */(x509certificate.getIssuerX500Principal(), sprhem.spr_u2545__u21AE_/* $VF was: spr╅↮ */().spr_u2022_/* $VF was: spr• */())) {
               return true;
            }

            return false;
         }

         spraem spraemx = sprhem.spr_u2121__u21AE_/* $VF was: spr℡↮ */();
         if (this.spr_u258E__u222C_/* $VF was: spr▎∬ */(x509certificate.getSubjectX500Principal(), spraemx)) {
            return true;
         }
      } else {
         spraem spraem = (spraem)this.spr_u2031_;
         if (this.spr_u258E__u222C_/* $VF was: spr▎∬ */(x509certificate.getSubjectX500Principal(), spraem)) {
            return true;
         }
      }

      return false;
   }

   public sprbve(sprdzh sprdzh) {
      this.spr_u2031_ = new sprhem(spraem.spr_u2531__u201C_/* $VF was: spr┱“ */(new sprcen(new sprigm(sprdzh))));
   }

   private boolean spr_u258E__u222C_(X500Principal arg0, spraem arg1) {
      sprigm[] var3 = arg1.spr_u2542__u2019_();

      int var4;
      for(int var10000 = var4 = 0; var10000 != var3.length; var10000 = var4) {
         sprigm var5;
         if ((var5 = var3[var4]).spr_u2502__uFEFF__u2014_() == 4) {
            try {
               if ((new X500Principal(var5.spr_u232D__uFEFF__u2014_().spr_u201C_().spr_u2018_())).equals(arg0)) {
                  return true;
               }
            } catch (IOException var7) {
            }
         }

         ++var4;
      }

      return false;
   }

   private java.lang.Object[] spr_u2542__u2019_() {
      com.spire.presentation.packages.sprco recoveredValue0 = ((com.spire.presentation.packages.sprbve)(this)).spr_u2031_;
      boolean recoveredValue1 = ((java.lang.Object)(recoveredValue0) instanceof com.spire.presentation.packages.sprhem);
      if ((recoveredValue1 ? 1 : 0) == 0) {
         com.spire.presentation.packages.sprco recoveredValue2 = ((com.spire.presentation.packages.sprbve)(this)).spr_u2031_;
         com.spire.presentation.packages.spraem recoveredValue3 = (com.spire.presentation.packages.spraem)((java.lang.Object)(recoveredValue2));
         com.spire.presentation.packages.spraem recoveredValue4 = recoveredValue3;
         com.spire.presentation.packages.sprigm[] recoveredValue5 = ((com.spire.presentation.packages.spraem)(recoveredValue3)).spr_u2542__u2019_();
         com.spire.presentation.packages.sprigm[] recoveredValue6 = recoveredValue5;
         java.util.ArrayList recoveredValue9 = new java.util.ArrayList((int)((recoveredValue6.length)));
         java.util.ArrayList recoveredValue10 = recoveredValue9;
         int recoveredValue11 = 0;
         int recoveredValue12 = (int)(recoveredValue11);
         int recoveredValue13 = (int)(0);
         looprecoveredValue14: while (true) {
            int recoveredValue15 = recoveredValue6.length;
            if (recoveredValue13 == recoveredValue15) {
               int recoveredValue16 = ((java.util.List)(recoveredValue10)).size();
               java.lang.Object[] recoveredValue17 = new java.lang.Object[recoveredValue16];
               java.lang.Object[] recoveredValue18 = ((java.util.List)(recoveredValue10)).toArray((java.lang.Object[])(recoveredValue17));
               return (java.lang.Object[])(recoveredValue18);
            } else {
               com.spire.presentation.packages.sprigm recoveredValue19 = recoveredValue6[recoveredValue12];
               int recoveredValue20 = ((com.spire.presentation.packages.sprigm)(recoveredValue19)).spr_u2502__uFEFF__u2014_();
               if (recoveredValue20 != 4) {
                  int recoveredValue21 = recoveredValue12 + (1);
                  int recoveredValue22 = (int)(recoveredValue21);
                  int recoveredValue23 = (int)(recoveredValue21);
                  recoveredValue12 = recoveredValue22;
                  recoveredValue13 = recoveredValue23;
                  continue looprecoveredValue14;
               } else {
                  tryExitrecoveredValue24: {
            try {
                     javax.security.auth.x500.X500Principal recoveredValue30 = new javax.security.auth.x500.X500Principal((byte[])((((com.spire.presentation.packages.sprxgf)((((com.spire.presentation.packages.sprco)((((com.spire.presentation.packages.sprigm)((recoveredValue6[recoveredValue12]))).spr_u232D__uFEFF__u2014_()))).spr_u201C_()))).spr_u2018_())));
                     boolean recoveredValue31 = ((java.util.List)(recoveredValue10)).add((java.lang.Object)(recoveredValue30));
                     
                     break tryExitrecoveredValue24;
                  } catch (java.io.IOException recoveredValue33) {
                     java.lang.RuntimeException recoveredValue37 = new java.lang.RuntimeException((java.lang.String)((com.spire.presentation.packages.sprklga.spr_u2156__u201C_((java.lang.String)((" H&E;\t$F0D'Mbg#D'\t-K(L!]"))))));
                     throw recoveredValue37;
                  }
                  }
                  int recoveredValue38 = recoveredValue12 + (1);
                  int recoveredValue39 = (int)(recoveredValue38);
                  int recoveredValue40 = (int)(recoveredValue38);
                  recoveredValue12 = recoveredValue39;
                  recoveredValue13 = recoveredValue40;
                  continue looprecoveredValue14;
               }
            }
         }
      } else {
         com.spire.presentation.packages.sprco recoveredValue41 = ((com.spire.presentation.packages.sprbve)(this)).spr_u2031_;
         com.spire.presentation.packages.sprhem recoveredValue42 = (com.spire.presentation.packages.sprhem)((java.lang.Object)(recoveredValue41));
         com.spire.presentation.packages.spraem recoveredValue43 = ((com.spire.presentation.packages.sprhem)(recoveredValue42)).spr_u2121__u21AE_();
         com.spire.presentation.packages.spraem recoveredValue44 = recoveredValue43;
         com.spire.presentation.packages.sprigm[] recoveredValue45 = ((com.spire.presentation.packages.spraem)(recoveredValue43)).spr_u2542__u2019_();
         com.spire.presentation.packages.sprigm[] recoveredValue46 = recoveredValue45;
         java.util.ArrayList recoveredValue49 = new java.util.ArrayList((int)((recoveredValue46.length)));
         java.util.ArrayList recoveredValue50 = recoveredValue49;
         int recoveredValue51 = 0;
         int recoveredValue52 = (int)(recoveredValue51);
         int recoveredValue53 = (int)(0);
         looprecoveredValue54: while (true) {
            int recoveredValue55 = recoveredValue46.length;
            if (recoveredValue53 == recoveredValue55) {
               int recoveredValue56 = ((java.util.List)(recoveredValue50)).size();
               java.lang.Object[] recoveredValue57 = new java.lang.Object[recoveredValue56];
               java.lang.Object[] recoveredValue58 = ((java.util.List)(recoveredValue50)).toArray((java.lang.Object[])(recoveredValue57));
               return (java.lang.Object[])(recoveredValue58);
            } else {
               com.spire.presentation.packages.sprigm recoveredValue59 = recoveredValue46[recoveredValue52];
               int recoveredValue60 = ((com.spire.presentation.packages.sprigm)(recoveredValue59)).spr_u2502__uFEFF__u2014_();
               if (recoveredValue60 != 4) {
                  int recoveredValue61 = recoveredValue52 + (1);
                  int recoveredValue62 = (int)(recoveredValue61);
                  int recoveredValue63 = (int)(recoveredValue61);
                  recoveredValue52 = recoveredValue62;
                  recoveredValue53 = recoveredValue63;
                  continue looprecoveredValue54;
               } else {
                  tryExitrecoveredValue64: {
            try {
                     javax.security.auth.x500.X500Principal recoveredValue70 = new javax.security.auth.x500.X500Principal((byte[])((((com.spire.presentation.packages.sprxgf)((((com.spire.presentation.packages.sprco)((((com.spire.presentation.packages.sprigm)((recoveredValue46[recoveredValue52]))).spr_u232D__uFEFF__u2014_()))).spr_u201C_()))).spr_u2018_())));
                     boolean recoveredValue71 = ((java.util.List)(recoveredValue50)).add((java.lang.Object)(recoveredValue70));
                     
                     break tryExitrecoveredValue64;
                  } catch (java.io.IOException recoveredValue73) {
                     java.lang.RuntimeException recoveredValue77 = new java.lang.RuntimeException((java.lang.String)((com.spire.presentation.packages.sprklga.spr_u2156__u201C_((java.lang.String)((" H&E;\t$F0D'Mbg#D'\t-K(L!]"))))));
                     throw recoveredValue77;
                  }
                  }
                  int recoveredValue78 = recoveredValue52 + (1);
                  int recoveredValue79 = (int)(recoveredValue78);
                  int recoveredValue80 = (int)(recoveredValue78);
                  recoveredValue52 = recoveredValue79;
                  recoveredValue53 = recoveredValue80;
                  continue looprecoveredValue54;
               }
            }
         }
      }
   }
}
