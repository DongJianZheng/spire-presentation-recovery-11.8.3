package com.spire.presentation.packages;

import java.io.IOException;

import java.security.PublicKey;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateExpiredException;
import java.security.cert.CertificateNotYetValidException;
import java.security.cert.CertificateParsingException;
import java.util.Date;
import java.util.Enumeration;
import javax.security.auth.x500.X500Principal;

@sprtea
public class sprjqj extends sprgoj implements sprof {
   private long[] spr_u2019_;
   private final Object spr_u00B6_ = new Object();
   private X500Principal spr_u201C_;
   private volatile boolean spr_u2018_;
   private volatile int spr_u2020_;
   private X500Principal spr_u2026_;
   private PublicKey spr_u203C_;
   private sprnhj spr_u201D_;
   private sprof spr_u2031_ = new sprtlj();

   @Override
   public X500Principal getSubjectX500Principal() {
      synchronized (this.spr_u00B6_) {
         if (null != this.spr_u201C_) {
            return this.spr_u201C_;
         }
      }

      X500Principal x500principal = super.getSubjectX500Principal();
      synchronized (this.spr_u00B6_) {
         if (null == this.spr_u201C_) {
            this.spr_u201C_ = x500principal;
         }

         return this.spr_u201C_;
      }
   }

   @Override
   public void checkValidity(java.util.Date arg0) throws java.security.cert.CertificateExpiredException, java.security.cert.CertificateNotYetValidException {
      long recoveredValue0 = ((java.util.Date)(arg0)).getTime();
      long recoveredValue1 = recoveredValue0;
      long[] recoveredValue2 = ((com.spire.presentation.packages.sprjqj)(this)).spr_u322F__u20E0__u233C_();
      long[] recoveredValue3 = recoveredValue2;
      long recoveredValue4 = recoveredValue3[1];
      int recoveredValue5 = (recoveredValue1 > recoveredValue4 ? 1 : recoveredValue1 == recoveredValue4 ? 0 : -1);
      if (!(recoveredValue5 <= 0)) {
         java.security.cert.CertificateExpiredException recoveredValue17 = new java.security.cert.CertificateExpiredException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprzxk.spr_u2156__u201C_((java.lang.String)(("HPYABSBVJAN\u0015NM[\\YPO\u0015D[\u000b"))))))))).append((java.lang.String)((((com.spire.presentation.packages.sprrcm)((((com.spire.presentation.packages.sprndm)((((com.spire.presentation.packages.sprgoj)(this)).spr_u2031_))).spr_u3180__u21A0_()))).spr_u215E__u21A0_())))))).toString())));
         throw recoveredValue17;
      }
      long recoveredValue18 = recoveredValue3[0];
      int recoveredValue19 = (recoveredValue1 > recoveredValue18 ? 1 : recoveredValue1 == recoveredValue18 ? 0 : -1);
      if (!(recoveredValue19 >= 0)) {
         java.security.cert.CertificateNotYetValidException recoveredValue31 = new java.security.cert.CertificateNotYetValidException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprvgp.spr_u2156__u201C_((java.lang.String)(("\t\u000b\u0018\u001a\u0003\b\u0003\r\u000b\u001a\u000fN\u0004\u0001\u001eN\u001c\u000f\u0006\u0007\u000eN\u001e\u0007\u0006\u0002J"))))))))).append((java.lang.String)((((com.spire.presentation.packages.sprrcm)((((com.spire.presentation.packages.sprndm)((((com.spire.presentation.packages.sprgoj)(this)).spr_u2031_))).spr_u215C__u21A0_()))).spr_u215E__u21A0_())))))).toString())));
         throw recoveredValue31;
      }
      return;
   }

   @Override
   public void spr_u215F__uFEFF__u2014_/* $VF was: spr⅟﻿— */(sprlem sprlem, sprco sprco) {
      this.spr_u2031_.spr_u215F__uFEFF__u2014_/* $VF was: spr⅟﻿— */(sprlem, sprco);
   }

   public long[] spr_u322F__u20E0__u233C_/* $VF was: spr㈯⃠⌼ */() {
      synchronized (this.spr_u00B6_) {
         if (null != this.spr_u2019_) {
            return this.spr_u2019_;
         }
      }

      long[] along1 = new long[2];
      boolean flag = true;
      along1[0] = super.getNotBefore().getTime();
      along1[1] = super.getNotAfter().getTime();
      long[] along = along1;
      synchronized (this.spr_u00B6_) {
         if (null == this.spr_u2019_) {
            this.spr_u2019_ = along;
         }

         return this.spr_u2019_;
      }
   }

   @Override
   public int hashCode() {
      if (!this.spr_u2018_) {
         this.spr_u2020_ = this.spr_u2328__u233E_/* $VF was: spr⌨⌾ */().hashCode();
         this.spr_u2018_ = true;
      }

      return this.spr_u2020_;
   }

   @Override
   public boolean equals(java.lang.Object arg0) {
      if (((java.lang.Object)(arg0)) != ((java.lang.Object)(this))) {
         boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprjqj);
         if ((recoveredValue0 ? 1 : 0) == 0) {
            com.spire.presentation.packages.sprnhj recoveredValue1 = this.spr_u2328__u233E_();
            boolean recoveredValue2 = ((com.spire.presentation.packages.sprnhj)(recoveredValue1)).equals((java.lang.Object)(arg0));
            return recoveredValue2;
         } else {
            com.spire.presentation.packages.sprjqj recoveredValue3 = (com.spire.presentation.packages.sprjqj)(arg0);
            com.spire.presentation.packages.sprjqj recoveredValue4 = recoveredValue3;
            boolean recoveredValue5 = ((com.spire.presentation.packages.sprjqj)(this)).spr_u2018_;
            if ((recoveredValue5 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sprnhj recoveredValue6 = ((com.spire.presentation.packages.sprjqj)(this)).spr_u201D_;
               if (((java.lang.Object)(null)) == ((java.lang.Object)(recoveredValue6))) {
                  com.spire.presentation.packages.sprndm recoveredValue7 = ((com.spire.presentation.packages.sprgoj)(this)).spr_u2031_;
                  com.spire.presentation.packages.sprgbf recoveredValue8 = ((com.spire.presentation.packages.sprndm)(recoveredValue7)).spr_u2046_();
                  com.spire.presentation.packages.sprgbf recoveredValue9 = recoveredValue8;
                  if (((java.lang.Object)(null)) == ((java.lang.Object)(recoveredValue9))) {
                     com.spire.presentation.packages.sprnhj recoveredValue10 = this.spr_u2328__u233E_();
                     com.spire.presentation.packages.sprnhj recoveredValue11 = recoveredValue4.spr_u2328__u233E_();
                     boolean recoveredValue12 = ((com.spire.presentation.packages.sprnhj)(recoveredValue10)).equals((java.lang.Object)(recoveredValue11));
                     return recoveredValue12;
                  } else {
                     com.spire.presentation.packages.sprndm recoveredValue13 = ((com.spire.presentation.packages.sprgoj)(recoveredValue4)).spr_u2031_;
                     com.spire.presentation.packages.sprgbf recoveredValue14 = ((com.spire.presentation.packages.sprndm)(recoveredValue13)).spr_u2046_();
                     boolean recoveredValue15 = ((com.spire.presentation.packages.sprgbf)(recoveredValue9)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue14));
                     if ((recoveredValue15 ? 1 : 0) != 0) {
                        com.spire.presentation.packages.sprnhj recoveredValue16 = this.spr_u2328__u233E_();
                        com.spire.presentation.packages.sprnhj recoveredValue17 = recoveredValue4.spr_u2328__u233E_();
                        boolean recoveredValue18 = ((com.spire.presentation.packages.sprnhj)(recoveredValue16)).equals((java.lang.Object)(recoveredValue17));
                        return recoveredValue18;
                     } else {
                        return ((0 & 1) != 0);
                     }
                  }
               } else {
                  com.spire.presentation.packages.sprnhj recoveredValue19 = ((com.spire.presentation.packages.sprjqj)(recoveredValue4)).spr_u201D_;
                  if (((java.lang.Object)(null)) != ((java.lang.Object)(recoveredValue19))) {
                     com.spire.presentation.packages.sprnhj recoveredValue20 = this.spr_u2328__u233E_();
                     com.spire.presentation.packages.sprnhj recoveredValue21 = recoveredValue4.spr_u2328__u233E_();
                     boolean recoveredValue22 = ((com.spire.presentation.packages.sprnhj)(recoveredValue20)).equals((java.lang.Object)(recoveredValue21));
                     return recoveredValue22;
                  } else {
                     com.spire.presentation.packages.sprndm recoveredValue23 = ((com.spire.presentation.packages.sprgoj)(this)).spr_u2031_;
                     com.spire.presentation.packages.sprgbf recoveredValue24 = ((com.spire.presentation.packages.sprndm)(recoveredValue23)).spr_u2046_();
                     com.spire.presentation.packages.sprgbf recoveredValue25 = recoveredValue24;
                     if (((java.lang.Object)(null)) == ((java.lang.Object)(recoveredValue25))) {
                        com.spire.presentation.packages.sprnhj recoveredValue26 = this.spr_u2328__u233E_();
                        com.spire.presentation.packages.sprnhj recoveredValue27 = recoveredValue4.spr_u2328__u233E_();
                        boolean recoveredValue28 = ((com.spire.presentation.packages.sprnhj)(recoveredValue26)).equals((java.lang.Object)(recoveredValue27));
                        return recoveredValue28;
                     } else {
                        com.spire.presentation.packages.sprndm recoveredValue29 = ((com.spire.presentation.packages.sprgoj)(recoveredValue4)).spr_u2031_;
                        com.spire.presentation.packages.sprgbf recoveredValue30 = ((com.spire.presentation.packages.sprndm)(recoveredValue29)).spr_u2046_();
                        boolean recoveredValue31 = ((com.spire.presentation.packages.sprgbf)(recoveredValue25)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue30));
                        if ((recoveredValue31 ? 1 : 0) != 0) {
                           com.spire.presentation.packages.sprnhj recoveredValue32 = this.spr_u2328__u233E_();
                           com.spire.presentation.packages.sprnhj recoveredValue33 = recoveredValue4.spr_u2328__u233E_();
                           boolean recoveredValue34 = ((com.spire.presentation.packages.sprnhj)(recoveredValue32)).equals((java.lang.Object)(recoveredValue33));
                           return recoveredValue34;
                        } else {
                           return ((0 & 1) != 0);
                        }
                     }
                  }
               }
            } else {
               boolean recoveredValue35 = ((com.spire.presentation.packages.sprjqj)(recoveredValue4)).spr_u2018_;
               if ((recoveredValue35 ? 1 : 0) == 0) {
                  com.spire.presentation.packages.sprnhj recoveredValue36 = ((com.spire.presentation.packages.sprjqj)(this)).spr_u201D_;
                  if (((java.lang.Object)(null)) == ((java.lang.Object)(recoveredValue36))) {
                     com.spire.presentation.packages.sprndm recoveredValue37 = ((com.spire.presentation.packages.sprgoj)(this)).spr_u2031_;
                     com.spire.presentation.packages.sprgbf recoveredValue38 = ((com.spire.presentation.packages.sprndm)(recoveredValue37)).spr_u2046_();
                     com.spire.presentation.packages.sprgbf recoveredValue39 = recoveredValue38;
                     if (((java.lang.Object)(null)) == ((java.lang.Object)(recoveredValue39))) {
                        com.spire.presentation.packages.sprnhj recoveredValue40 = this.spr_u2328__u233E_();
                        com.spire.presentation.packages.sprnhj recoveredValue41 = recoveredValue4.spr_u2328__u233E_();
                        boolean recoveredValue42 = ((com.spire.presentation.packages.sprnhj)(recoveredValue40)).equals((java.lang.Object)(recoveredValue41));
                        return recoveredValue42;
                     } else {
                        com.spire.presentation.packages.sprndm recoveredValue43 = ((com.spire.presentation.packages.sprgoj)(recoveredValue4)).spr_u2031_;
                        com.spire.presentation.packages.sprgbf recoveredValue44 = ((com.spire.presentation.packages.sprndm)(recoveredValue43)).spr_u2046_();
                        boolean recoveredValue45 = ((com.spire.presentation.packages.sprgbf)(recoveredValue39)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue44));
                        if ((recoveredValue45 ? 1 : 0) != 0) {
                           com.spire.presentation.packages.sprnhj recoveredValue46 = this.spr_u2328__u233E_();
                           com.spire.presentation.packages.sprnhj recoveredValue47 = recoveredValue4.spr_u2328__u233E_();
                           boolean recoveredValue48 = ((com.spire.presentation.packages.sprnhj)(recoveredValue46)).equals((java.lang.Object)(recoveredValue47));
                           return recoveredValue48;
                        } else {
                           return ((0 & 1) != 0);
                        }
                     }
                  } else {
                     com.spire.presentation.packages.sprnhj recoveredValue49 = ((com.spire.presentation.packages.sprjqj)(recoveredValue4)).spr_u201D_;
                     if (((java.lang.Object)(null)) != ((java.lang.Object)(recoveredValue49))) {
                        com.spire.presentation.packages.sprnhj recoveredValue50 = this.spr_u2328__u233E_();
                        com.spire.presentation.packages.sprnhj recoveredValue51 = recoveredValue4.spr_u2328__u233E_();
                        boolean recoveredValue52 = ((com.spire.presentation.packages.sprnhj)(recoveredValue50)).equals((java.lang.Object)(recoveredValue51));
                        return recoveredValue52;
                     } else {
                        com.spire.presentation.packages.sprndm recoveredValue53 = ((com.spire.presentation.packages.sprgoj)(this)).spr_u2031_;
                        com.spire.presentation.packages.sprgbf recoveredValue54 = ((com.spire.presentation.packages.sprndm)(recoveredValue53)).spr_u2046_();
                        com.spire.presentation.packages.sprgbf recoveredValue55 = recoveredValue54;
                        if (((java.lang.Object)(null)) == ((java.lang.Object)(recoveredValue55))) {
                           com.spire.presentation.packages.sprnhj recoveredValue56 = this.spr_u2328__u233E_();
                           com.spire.presentation.packages.sprnhj recoveredValue57 = recoveredValue4.spr_u2328__u233E_();
                           boolean recoveredValue58 = ((com.spire.presentation.packages.sprnhj)(recoveredValue56)).equals((java.lang.Object)(recoveredValue57));
                           return recoveredValue58;
                        } else {
                           com.spire.presentation.packages.sprndm recoveredValue59 = ((com.spire.presentation.packages.sprgoj)(recoveredValue4)).spr_u2031_;
                           com.spire.presentation.packages.sprgbf recoveredValue60 = ((com.spire.presentation.packages.sprndm)(recoveredValue59)).spr_u2046_();
                           boolean recoveredValue61 = ((com.spire.presentation.packages.sprgbf)(recoveredValue55)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue60));
                           if ((recoveredValue61 ? 1 : 0) != 0) {
                              com.spire.presentation.packages.sprnhj recoveredValue62 = this.spr_u2328__u233E_();
                              com.spire.presentation.packages.sprnhj recoveredValue63 = recoveredValue4.spr_u2328__u233E_();
                              boolean recoveredValue64 = ((com.spire.presentation.packages.sprnhj)(recoveredValue62)).equals((java.lang.Object)(recoveredValue63));
                              return recoveredValue64;
                           } else {
                              return ((0 & 1) != 0);
                           }
                        }
                     }
                  }
               } else {
                  int recoveredValue65 = ((com.spire.presentation.packages.sprjqj)(this)).spr_u2020_;
                  int recoveredValue66 = ((com.spire.presentation.packages.sprjqj)(recoveredValue4)).spr_u2020_;
                  if (recoveredValue65 == recoveredValue66) {
                     com.spire.presentation.packages.sprnhj recoveredValue67 = this.spr_u2328__u233E_();
                     com.spire.presentation.packages.sprnhj recoveredValue68 = recoveredValue4.spr_u2328__u233E_();
                     boolean recoveredValue69 = ((com.spire.presentation.packages.sprnhj)(recoveredValue67)).equals((java.lang.Object)(recoveredValue68));
                     return recoveredValue69;
                  } else {
                     return ((0 & 1) != 0);
                  }
               }
            }
         }
      } else {
         return ((1 & 1) != 0);
      }
   }

   @Override
   public sprco spr_u25CD__u2013_/* $VF was: spr◍– */(sprlem sprlem) {
      return this.spr_u2031_.spr_u25CD__u2013_/* $VF was: spr◍– */(sprlem);
   }

   @Override
   public Enumeration spr_u2109_/* $VF was: spr℉ */() {
      return this.spr_u2031_.spr_u2109_/* $VF was: spr℉ */();
   }

   public sprjqj(sprrr sprrr, sprndm sprndm) throws CertificateParsingException {
      super(
         sprrr,
         sprndm,
         spr_u258D__u233C_/* $VF was: spr▍⌼ */(sprndm),
         spr_u2555__u233E_/* $VF was: spr╕⌾ */(sprndm),
         spr_u2540__u233C_/* $VF was: spr╀⌼ */(sprndm),
         spr_u2557__u233E_/* $VF was: spr╗⌾ */(sprndm)
      );
   }

   @Override
   public PublicKey getPublicKey() {
      synchronized (this.spr_u00B6_) {
         if (null != this.spr_u203C_) {
            return this.spr_u203C_;
         }
      }

      PublicKey publickey = super.getPublicKey();
      if (null == publickey) {
         return null;
      }

      synchronized (this.spr_u00B6_) {
         if (null == this.spr_u203C_) {
            this.spr_u203C_ = publickey;
         }

         return this.spr_u203C_;
      }
   }

   @Override
   public X500Principal getIssuerX500Principal() {
      synchronized (this.spr_u00B6_) {
         if (null != this.spr_u2026_) {
            return this.spr_u2026_;
         }
      }

      X500Principal x500principal = super.getIssuerX500Principal();
      synchronized (this.spr_u00B6_) {
         if (null == this.spr_u2026_) {
            this.spr_u2026_ = x500principal;
         }

         return this.spr_u2026_;
      }
   }

   @Override
   public byte[] getEncoded() throws CertificateEncodingException {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u2328__u233E_/* $VF was: spr⌨⌾ */().getEncoded());
   }

   public int spr_u2541__u233E_/* $VF was: spr╁⌾ */() {
      try {
         int i = 0;
         byte[] abyte = this.spr_u2328__u233E_/* $VF was: spr⌨⌾ */().getEncoded();

         int j;
         for (int k = j = 1; k < abyte.length; k = j) {
            i += abyte[j] * j++;
         }

         return i;
      } catch (CertificateEncodingException certificateencodingexception) {
         return 0;
      }
   }

   private com.spire.presentation.packages.sprnhj spr_u2328__u233E_() {
      java.lang.Object recoveredValue0 = ((com.spire.presentation.packages.sprjqj)(this)).spr_u00B6_;
      java.lang.Object recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.sprnhj recoveredValue8;
      monitorExitrecoveredValue2: {
monitorExitrecoveredValue3: {
synchronized ((java.lang.Object)(recoveredValue0)) {
      com.spire.presentation.packages.sprnhj recoveredValue4 = ((com.spire.presentation.packages.sprjqj)(this)).spr_u201D_;
      if (!(((java.lang.Object)(null)) == ((java.lang.Object)(recoveredValue4)))) {
         com.spire.presentation.packages.sprnhj recoveredValue5 = ((com.spire.presentation.packages.sprjqj)(this)).spr_u201D_;
         recoveredValue8 = (com.spire.presentation.packages.sprnhj)(recoveredValue5);
         break monitorExitrecoveredValue2;
      }
      
      break monitorExitrecoveredValue3;

      }
      }
      java.lang.Object recoveredValue9 = null;
      java.lang.Object recoveredValue10 = null;
      java.lang.Object recoveredValue11 = (java.lang.Object)((java.lang.Object)(recoveredValue9));
      byte[] recoveredValue24;
      com.spire.presentation.packages.sprvkj recoveredValue25;
      tryExitrecoveredValue12: {
try {
         com.spire.presentation.packages.sprndm recoveredValue13 = ((com.spire.presentation.packages.sprgoj)(this)).spr_u2031_;
         java.lang.String recoveredValue14 = "DER";
         byte[] recoveredValue15 = ((com.spire.presentation.packages.sprndm)(recoveredValue13)).spr_u2339__u201C_((java.lang.String)(recoveredValue14));
         byte[] recoveredValue16 = recoveredValue15;
         recoveredValue11 = (java.lang.Object)(recoveredValue16);
         recoveredValue24 = (byte[])(recoveredValue16);
recoveredValue25 = (com.spire.presentation.packages.sprvkj)((com.spire.presentation.packages.sprvkj)(recoveredValue10));
         break tryExitrecoveredValue12;
      } catch (java.io.IOException recoveredValue18) {
         java.lang.Object recoveredValue19 = recoveredValue11;
         com.spire.presentation.packages.sprvkj recoveredValue21 = new com.spire.presentation.packages.sprvkj((java.lang.Throwable)(recoveredValue18));
         com.spire.presentation.packages.sprvkj recoveredValue22 = recoveredValue21;
         recoveredValue24 = (byte[])((byte[])(recoveredValue19));
recoveredValue25 = (com.spire.presentation.packages.sprvkj)(recoveredValue22);
         break tryExitrecoveredValue12;
      }
      }
      com.spire.presentation.packages.sprnhj recoveredValue33 = new com.spire.presentation.packages.sprnhj((com.spire.presentation.packages.sprrr)((((com.spire.presentation.packages.sprgoj)(this)).spr_u2026_)), (com.spire.presentation.packages.sprndm)((((com.spire.presentation.packages.sprgoj)(this)).spr_u2031_)), (com.spire.presentation.packages.sprbcm)((((com.spire.presentation.packages.sprgoj)(this)).spr_u203C_)), (boolean[])((((com.spire.presentation.packages.sprgoj)(this)).spr_u2018_)), (java.lang.String)((((com.spire.presentation.packages.sprgoj)(this)).spr_u2020_)), (byte[])((((com.spire.presentation.packages.sprgoj)(this)).spr_u201D_)), (byte[])(recoveredValue24), (java.security.cert.CertificateEncodingException)(recoveredValue25));
      com.spire.presentation.packages.sprnhj recoveredValue34 = recoveredValue33;
      java.lang.Object recoveredValue35 = ((com.spire.presentation.packages.sprjqj)(this)).spr_u00B6_;
      java.lang.Object recoveredValue36 = recoveredValue35;
      com.spire.presentation.packages.sprnhj recoveredValue44;
      monitorExitrecoveredValue37: {
synchronized ((java.lang.Object)(recoveredValue35)) {
      com.spire.presentation.packages.sprnhj recoveredValue38 = ((com.spire.presentation.packages.sprjqj)(this)).spr_u201D_;
      joinrecoveredValue39: {
if (((java.lang.Object)(null)) != ((java.lang.Object)(recoveredValue38))) {
         
         break joinrecoveredValue39;
      } else {
         ((com.spire.presentation.packages.sprjqj)(this)).spr_u201D_ = recoveredValue34;
         
         break joinrecoveredValue39;
      }
      }
      com.spire.presentation.packages.sprnhj recoveredValue42 = ((com.spire.presentation.packages.sprjqj)(this)).spr_u201D_;
      recoveredValue44 = (com.spire.presentation.packages.sprnhj)(recoveredValue42);
      break monitorExitrecoveredValue37;

      }
      }
      return (com.spire.presentation.packages.sprnhj)(recoveredValue44);

      }
      return (com.spire.presentation.packages.sprnhj)(recoveredValue8);

   }

   private static java.lang.String spr_u2540__u233C_(com.spire.presentation.packages.sprndm arg0) throws java.security.cert.CertificateParsingException {
      try {
         com.spire.presentation.packages.sprddm recoveredValue0 = ((com.spire.presentation.packages.sprndm)(arg0)).spr_u2518__u203B_();
         java.lang.String recoveredValue1 = com.spire.presentation.packages.sprcrj.spr_u2528__u2327_((com.spire.presentation.packages.sprddm)(recoveredValue0));
         return (java.lang.String)(recoveredValue1);
      } catch (java.lang.Exception recoveredValue2) {
         java.security.cert.CertificateParsingException recoveredValue11 = new java.security.cert.CertificateParsingException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprzxk.spr_u2156__u201C_((java.lang.String)(("HTE[DA\u000bVD[XAY@HA\u000bfBRjYL{JXN\u000f\u000b"))))))))).append((java.lang.Object)(recoveredValue2))))).toString())));
         throw recoveredValue11;
      }
   }

   private static com.spire.presentation.packages.sprbcm spr_u258D__u233C_(com.spire.presentation.packages.sprndm arg0) throws java.security.cert.CertificateParsingException {
      try {
         java.lang.String recoveredValue0 = "2.5.29.19";
         byte[] recoveredValue1 = com.spire.presentation.packages.sprjqj.spr_u3181__u233E_((com.spire.presentation.packages.sprndm)(arg0), (java.lang.String)(recoveredValue0));
         byte[] recoveredValue2 = recoveredValue1;
         if (!(((java.lang.Object)(null)) != ((java.lang.Object)(recoveredValue2)))) {
            return (com.spire.presentation.packages.sprbcm)(null);
         }
         com.spire.presentation.packages.sprxgf recoveredValue3 = com.spire.presentation.packages.sprxgf.spr_u25D1__u2019_((byte[])(recoveredValue2));
         com.spire.presentation.packages.sprbcm recoveredValue4 = com.spire.presentation.packages.sprbcm.spr_u2531__u201C_((java.lang.Object)(recoveredValue3));
         return (com.spire.presentation.packages.sprbcm)(recoveredValue4);
      } catch (java.lang.Exception recoveredValue5) {
         java.security.cert.CertificateParsingException recoveredValue14 = new java.security.cert.CertificateParsingException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprvgp.spr_u2156__u201C_((java.lang.String)(("\t\u000f\u0004\u0000\u0005\u001aJ\r\u0005\u0000\u0019\u001a\u0018\u001b\t\u001aJ,\u000b\u001d\u0003\r)\u0001\u0004\u001d\u001e\u001c\u000b\u0007\u0004\u001a\u0019TJ"))))))))).append((java.lang.Object)(recoveredValue5))))).toString())));
         throw recoveredValue14;
      }
   }

   private static boolean[] spr_u2555__u233E_(com.spire.presentation.packages.sprndm arg0) throws java.security.cert.CertificateParsingException {
      try {
         java.lang.String recoveredValue0 = "2.5.29.15";
         byte[] recoveredValue1 = com.spire.presentation.packages.sprjqj.spr_u3181__u233E_((com.spire.presentation.packages.sprndm)(arg0), (java.lang.String)(recoveredValue0));
         byte[] recoveredValue2 = recoveredValue1;
         if (!(((java.lang.Object)(null)) != ((java.lang.Object)(recoveredValue2)))) {
            return (boolean[])(null);
         }
         com.spire.presentation.packages.sprxgf recoveredValue3 = com.spire.presentation.packages.sprxgf.spr_u25D1__u2019_((byte[])(recoveredValue2));
         com.spire.presentation.packages.sprgbf recoveredValue4 = com.spire.presentation.packages.sprgbf.spr_u2531__u201C_((java.lang.Object)(recoveredValue3));
         com.spire.presentation.packages.sprgbf recoveredValue5 = recoveredValue4;
         byte[] recoveredValue6 = ((com.spire.presentation.packages.sprgbf)(recoveredValue4)).spr_u00A7__u00AC_();
         byte[] recoveredValue7 = recoveredValue6;
         int recoveredValue8 = recoveredValue6.length;
         int recoveredValue9 = (recoveredValue8 * 8);
         int recoveredValue10 = ((com.spire.presentation.packages.sprgbf)(recoveredValue5)).spr_u258C__uFEFF__u2014_();
         int recoveredValue11 = (recoveredValue9 - recoveredValue10);
         int recoveredValue12 = recoveredValue11;
         if (recoveredValue11 >= 9) {
            boolean[] recoveredValue13 = new boolean[recoveredValue12];
            boolean[] recoveredValue14 = recoveredValue13;
            int recoveredValue15 = 0;
            int recoveredValue16 = (int)(recoveredValue15);
            int recoveredValue17 = (int)(0);
            looprecoveredValue18: while (true) {
               if (recoveredValue17 == recoveredValue12) {
                  return (boolean[])(recoveredValue14);
               } else {
                  int recoveredValue19 = (recoveredValue16 / 8);
                  byte recoveredValue20 = recoveredValue7[recoveredValue19];
                  int recoveredValue21 = (recoveredValue16 % 8);
                  int recoveredValue22 = (128 >>> recoveredValue21);
                  int recoveredValue23 = (recoveredValue20 & recoveredValue22);
                  if (recoveredValue23 == 0) {
                     recoveredValue14[recoveredValue16] = ((0 & 1) != 0);
                     int recoveredValue24 = recoveredValue16 + (1);
                     int recoveredValue25 = (int)(recoveredValue24);
                     int recoveredValue26 = (int)(recoveredValue24);
                     recoveredValue16 = recoveredValue25;
                     recoveredValue17 = recoveredValue26;
                     continue looprecoveredValue18;
                  } else {
                     recoveredValue14[recoveredValue16] = ((1 & 1) != 0);
                     int recoveredValue27 = recoveredValue16 + (1);
                     int recoveredValue28 = (int)(recoveredValue27);
                     int recoveredValue29 = (int)(recoveredValue27);
                     recoveredValue16 = recoveredValue28;
                     recoveredValue17 = recoveredValue29;
                     continue looprecoveredValue18;
                  }
               }
            }
         } else {
            boolean[] recoveredValue30 = new boolean[9];
            boolean[] recoveredValue31 = recoveredValue30;
            int recoveredValue32 = 0;
            int recoveredValue33 = (int)(recoveredValue32);
            int recoveredValue34 = (int)(0);
            looprecoveredValue35: while (true) {
               if (recoveredValue34 == recoveredValue12) {
                  return (boolean[])(recoveredValue31);
               } else {
                  int recoveredValue36 = (recoveredValue33 / 8);
                  byte recoveredValue37 = recoveredValue7[recoveredValue36];
                  int recoveredValue38 = (recoveredValue33 % 8);
                  int recoveredValue39 = (128 >>> recoveredValue38);
                  int recoveredValue40 = (recoveredValue37 & recoveredValue39);
                  if (recoveredValue40 == 0) {
                     recoveredValue31[recoveredValue33] = ((0 & 1) != 0);
                     int recoveredValue41 = recoveredValue33 + (1);
                     int recoveredValue42 = (int)(recoveredValue41);
                     int recoveredValue43 = (int)(recoveredValue41);
                     recoveredValue33 = recoveredValue42;
                     recoveredValue34 = recoveredValue43;
                     continue looprecoveredValue35;
                  } else {
                     recoveredValue31[recoveredValue33] = ((1 & 1) != 0);
                     int recoveredValue44 = recoveredValue33 + (1);
                     int recoveredValue45 = (int)(recoveredValue44);
                     int recoveredValue46 = (int)(recoveredValue44);
                     recoveredValue33 = recoveredValue45;
                     recoveredValue34 = recoveredValue46;
                     continue looprecoveredValue35;
                  }
               }
            }
         }
      } catch (java.lang.Exception recoveredValue47) {
         java.security.cert.CertificateParsingException recoveredValue56 = new java.security.cert.CertificateParsingException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprvgp.spr_u2156__u201C_((java.lang.String)(("\t\u000f\u0004\u0000\u0005\u001aJ\r\u0005\u0000\u0019\u001a\u0018\u001b\t\u001aJ%\u000f\u0017?\u001d\u000b\t\u000fTJ"))))))))).append((java.lang.Object)(recoveredValue47))))).toString())));
         throw recoveredValue56;
      }
   }

   private static byte[] spr_u2557__u233E_(com.spire.presentation.packages.sprndm arg0) throws java.security.cert.CertificateParsingException {
      try {
         com.spire.presentation.packages.sprddm recoveredValue0 = ((com.spire.presentation.packages.sprndm)(arg0)).spr_u2518__u203B_();
         com.spire.presentation.packages.sprco recoveredValue1 = ((com.spire.presentation.packages.sprddm)(recoveredValue0)).spr_u25D1_();
         com.spire.presentation.packages.sprco recoveredValue2 = recoveredValue1;
         if (!(((java.lang.Object)(null)) != ((java.lang.Object)(recoveredValue2)))) {
            return (byte[])(null);
         }
         com.spire.presentation.packages.sprxgf recoveredValue3 = ((com.spire.presentation.packages.sprco)(recoveredValue2)).spr_u201C_();
         java.lang.String recoveredValue4 = "DER";
         byte[] recoveredValue5 = ((com.spire.presentation.packages.sprxgf)(recoveredValue3)).spr_u2339__u201C_((java.lang.String)(recoveredValue4));
         return (byte[])(recoveredValue5);
      } catch (java.lang.Exception recoveredValue6) {
         java.security.cert.CertificateParsingException recoveredValue15 = new java.security.cert.CertificateParsingException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprzxk.spr_u2156__u201C_((java.lang.String)(("HTE[DA\u000bVD[XAY@HA\u000bfBRjYLeJGJXX\u000f\u000b"))))))))).append((java.lang.Object)(recoveredValue6))))).toString())));
         throw recoveredValue15;
      }
   }

   public java.util.Collection getSubjectAlternativeNames() throws java.security.cert.CertificateParsingException {
      java.util.Collection recoveredValue0 = super.getSubjectAlternativeNames();
      return (java.util.Collection)(recoveredValue0);
   }

   public java.lang.String getSigAlgName() {
      java.lang.String recoveredValue0 = super.getSigAlgName();
      return (java.lang.String)(recoveredValue0);
   }

   public boolean[] getSubjectUniqueID() {
      boolean[] recoveredValue0 = super.getSubjectUniqueID();
      return (boolean[])(recoveredValue0);
   }

   public java.util.Set getNonCriticalExtensionOIDs() {
      java.util.Set recoveredValue0 = super.getNonCriticalExtensionOIDs();
      return (java.util.Set)(recoveredValue0);
   }

   public java.lang.String getSigAlgOID() {
      java.lang.String recoveredValue0 = super.getSigAlgOID();
      return (java.lang.String)(recoveredValue0);
   }

   public int getVersion() {
      int recoveredValue0 = super.getVersion();
      return (int)(recoveredValue0);
   }

   public java.util.Date getNotAfter() {
      java.util.Date recoveredValue0 = super.getNotAfter();
      return (java.util.Date)(recoveredValue0);
   }

   public void checkValidity() throws java.security.cert.CertificateExpiredException, java.security.cert.CertificateNotYetValidException {
      super.checkValidity();
      return;
   }

   public java.security.Principal getIssuerDN() {
      java.security.Principal recoveredValue0 = super.getIssuerDN();
      return (java.security.Principal)(recoveredValue0);
   }

   public java.util.Date getNotBefore() {
      java.util.Date recoveredValue0 = super.getNotBefore();
      return (java.util.Date)(recoveredValue0);
   }

   public java.util.Collection getIssuerAlternativeNames() throws java.security.cert.CertificateParsingException {
      java.util.Collection recoveredValue0 = super.getIssuerAlternativeNames();
      return (java.util.Collection)(recoveredValue0);
   }

   public byte[] getSigAlgParams() {
      byte[] recoveredValue0 = super.getSigAlgParams();
      return (byte[])(recoveredValue0);
   }

   public java.lang.String toString() {
      java.lang.String recoveredValue0 = super.toString();
      return (java.lang.String)(recoveredValue0);
   }

   public boolean[] getKeyUsage() {
      boolean[] recoveredValue0 = super.getKeyUsage();
      return (boolean[])(recoveredValue0);
   }

   public byte[] getTBSCertificate() throws java.security.cert.CertificateEncodingException {
      byte[] recoveredValue0 = super.getTBSCertificate();
      return (byte[])(recoveredValue0);
   }

   public java.security.Principal getSubjectDN() {
      java.security.Principal recoveredValue0 = super.getSubjectDN();
      return (java.security.Principal)(recoveredValue0);
   }

   public com.spire.presentation.packages.sprdzl spr_u2156__uFEFF__u2014_() {
      com.spire.presentation.packages.sprdzl recoveredValue0 = super.spr_u2156__uFEFF__u2014_();
      return (com.spire.presentation.packages.sprdzl)(recoveredValue0);
   }

   public boolean hasUnsupportedCriticalExtension() {
      boolean recoveredValue0 = super.hasUnsupportedCriticalExtension();
      return recoveredValue0;
   }

   public byte[] getExtensionValue(java.lang.String arg0) {
      byte[] recoveredValue0 = super.getExtensionValue((java.lang.String)(arg0));
      return (byte[])(recoveredValue0);
   }

   public byte[] getSignature() {
      byte[] recoveredValue0 = super.getSignature();
      return (byte[])(recoveredValue0);
   }

   public com.spire.presentation.packages.sprnbm spr_u203B__u00AC_() {
      com.spire.presentation.packages.sprnbm recoveredValue0 = super.spr_u203B__u00AC_();
      return (com.spire.presentation.packages.sprnbm)(recoveredValue0);
   }

   public int getBasicConstraints() {
      int recoveredValue0 = super.getBasicConstraints();
      return (int)(recoveredValue0);
   }

   public com.spire.presentation.packages.sprnbm spr_u232C__u2013_() {
      com.spire.presentation.packages.sprnbm recoveredValue0 = super.spr_u232C__u2013_();
      return (com.spire.presentation.packages.sprnbm)(recoveredValue0);
   }

   public java.math.BigInteger getSerialNumber() {
      java.math.BigInteger recoveredValue0 = super.getSerialNumber();
      return (java.math.BigInteger)(recoveredValue0);
   }

   public java.util.Set getCriticalExtensionOIDs() {
      java.util.Set recoveredValue0 = super.getCriticalExtensionOIDs();
      return (java.util.Set)(recoveredValue0);
   }

   public java.util.List getExtendedKeyUsage() throws java.security.cert.CertificateParsingException {
      java.util.List recoveredValue0 = super.getExtendedKeyUsage();
      return (java.util.List)(recoveredValue0);
   }

   public boolean[] getIssuerUniqueID() {
      boolean[] recoveredValue0 = super.getIssuerUniqueID();
      return (boolean[])(recoveredValue0);
   }

}
