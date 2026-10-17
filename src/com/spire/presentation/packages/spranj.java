package com.spire.presentation.packages;

import java.io.BufferedInputStream;
import java.io.InputStream;
import java.security.cert.CRL;
import java.security.cert.CRLException;
import java.security.cert.CertPath;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactorySpi;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

public class spranj extends CertificateFactorySpi {
   private spridn spr_u00A9_;
   private static final sprqoj spr_u2019_ = new sprqoj("CERTIFICATE");
   private static final sprqoj spr_u00B6_ = new sprqoj("PKCS7");
   private spridn spr_u201C_;
   private InputStream spr_u2018_;
   private int spr_u2020_;
   private InputStream spr_u2026_;
   private static final sprqoj spr_u203C_ = new sprqoj(sprkuh.spr_u2156__u201C_/* $VF was: spr⅖“ */("rr}"));
   private final sprrr spr_u201D_ = new sprdki();
   private int spr_u2031_;

   @Override
   public java.util.Collection engineGenerateCRLs(java.io.InputStream arg0) throws java.security.cert.CRLException {
      java.util.ArrayList recoveredValue1 = new java.util.ArrayList();
      java.util.ArrayList recoveredValue2 = recoveredValue1;
      java.io.BufferedInputStream recoveredValue4 = new java.io.BufferedInputStream((java.io.InputStream)(arg0));
      java.io.BufferedInputStream recoveredValue5 = recoveredValue4;
      com.spire.presentation.packages.spranj recoveredValue6 = (com.spire.presentation.packages.spranj)(this);
      looprecoveredValue7: while (true) {
         boolean recoveredValue8 = ((java.util.List)(recoveredValue2)).isEmpty();
         java.security.cert.CRL recoveredValue9 = recoveredValue6.spr_u2544__u233E_((java.io.InputStream)(recoveredValue5), (boolean)(recoveredValue8));
         java.security.cert.CRL recoveredValue10 = recoveredValue9;
         if (recoveredValue9 == null) {
            return (java.util.Collection)(recoveredValue2);
         } else {
            boolean recoveredValue11 = ((java.util.List)(recoveredValue2)).add((java.lang.Object)(recoveredValue10));
            com.spire.presentation.packages.spranj recoveredValue12 = (com.spire.presentation.packages.spranj)(this);
            recoveredValue6 = recoveredValue12;
            continue looprecoveredValue7;
         }
      }
   }

   public CRL spr_u215B__u233E_/* $VF was: spr⅛⌾ */(sprffm sprffm) throws CRLException {
      return new sprtmj(this.spr_u201D_, sprffm);
   }

   public spranj() {
      this.spr_u201C_ = null;
      this.spr_u2031_ = 0;
      this.spr_u2026_ = null;
      this.spr_u00A9_ = null;
      this.spr_u2020_ = 0;
      this.spr_u2018_ = null;
   }

   @Override
   public java.util.Collection engineGenerateCertificates(java.io.InputStream arg0) throws java.security.cert.CertificateException {
      java.io.BufferedInputStream recoveredValue1 = new java.io.BufferedInputStream((java.io.InputStream)(arg0));
      java.io.BufferedInputStream recoveredValue2 = recoveredValue1;
      java.util.ArrayList recoveredValue4 = new java.util.ArrayList();
      java.util.ArrayList recoveredValue5 = recoveredValue4;
      com.spire.presentation.packages.spranj recoveredValue6 = (com.spire.presentation.packages.spranj)(this);
      looprecoveredValue7: while (true) {
         boolean recoveredValue8 = ((java.util.List)(recoveredValue5)).isEmpty();
         java.security.cert.Certificate recoveredValue9 = recoveredValue6.spr_u2586__u233E_((java.io.InputStream)(recoveredValue2), (boolean)(recoveredValue8));
         java.security.cert.Certificate recoveredValue10 = recoveredValue9;
         if (recoveredValue9 == null) {
            return (java.util.Collection)(recoveredValue5);
         } else {
            boolean recoveredValue11 = ((java.util.List)(recoveredValue5)).add((java.lang.Object)(recoveredValue10));
            com.spire.presentation.packages.spranj recoveredValue12 = (com.spire.presentation.packages.spranj)(this);
            recoveredValue6 = recoveredValue12;
            continue looprecoveredValue7;
         }
      }
   }

   @Override
   public CertPath engineGenerateCertPath(InputStream inputstream) throws CertificateException {
      return this.engineGenerateCertPath(inputstream, sprxoa.spr_u2156__u201C_/* $VF was: spr⅖“ */("a\u0002X9P\u001dY"));
   }

   @Override
   public Iterator engineGetCertPathEncodings() {
      return sprbnj.spr_u201D_.iterator();
   }

   @Override
   public java.security.cert.CRL engineGenerateCRL(java.io.InputStream arg0) throws java.security.cert.CRLException {
      java.security.cert.CRL recoveredValue0 = this.spr_u2544__u233E_((java.io.InputStream)(arg0), (boolean)(((1 & 1) != 0)));
      return (java.security.cert.CRL)(recoveredValue0);
   }

   @Override
   public CertPath engineGenerateCertPath(InputStream inputstream, String s) throws CertificateException {
      return new sprbnj(inputstream, s);
   }

   @Override
   public CertPath engineGenerateCertPath(List list) throws CertificateException {
      Iterator iterator = list.iterator();

      while (iterator.hasNext()) {
         Object object;
         if ((object = iterator.next()) != null && !(object instanceof X509Certificate)) {
            throw new CertificateException(
               new StringBuilder()
                  .insert(
                     0,
                     sprkuh.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                        "]IBT\u0011C^NEAXNB\u0000_O_\u0000i\u0015\u0001\u0019rECTXFXCPTT\u0000^B[ERT\u0011WYI]E\u0011CCEPTXNV\u0000rECTaAEH;"
                     )
                  )
                  .append(object.toString())
                  .toString()
            );
         }
      }

      return new sprbnj(list);
   }

   @Override
   public java.security.cert.Certificate engineGenerateCertificate(java.io.InputStream arg0) throws java.security.cert.CertificateException {
      java.security.cert.Certificate recoveredValue0 = this.spr_u2586__u233E_((java.io.InputStream)(arg0), (boolean)(((1 & 1) != 0)));
      return (java.security.cert.Certificate)(recoveredValue0);
   }

   private java.security.cert.Certificate spr_u2586__u233E_(java.io.InputStream arg0, boolean arg1) throws java.security.cert.CertificateException {
      java.io.InputStream recoveredValue0 = ((com.spire.presentation.packages.spranj)(this)).spr_u2026_;
      if (recoveredValue0 != null) {
         java.io.InputStream recoveredValue1 = ((com.spire.presentation.packages.spranj)(this)).spr_u2026_;
         joinrecoveredValue2: {
   if (((java.lang.Object)(recoveredValue1)) == ((java.lang.Object)(arg0))) {
            
            break joinrecoveredValue2;
         } else {
            ((com.spire.presentation.packages.spranj)(this)).spr_u2026_ = arg0;
            ((com.spire.presentation.packages.spranj)(this)).spr_u201C_ = null;
            ((com.spire.presentation.packages.spranj)(this)).spr_u2031_ = 0;
            
            break joinrecoveredValue2;
         }
         }
         try {
            com.spire.presentation.packages.spridn recoveredValue5 = ((com.spire.presentation.packages.spranj)(this)).spr_u201C_;
            if (!(recoveredValue5 == null)) {
               int recoveredValue6 = ((com.spire.presentation.packages.spranj)(this)).spr_u2031_;
               com.spire.presentation.packages.spridn recoveredValue7 = ((com.spire.presentation.packages.spranj)(this)).spr_u201C_;
               int recoveredValue8 = ((com.spire.presentation.packages.spridn)(recoveredValue7)).spr_u2339_();
               if (!(recoveredValue6 == recoveredValue8)) {
                  java.security.cert.Certificate recoveredValue9 = this.spr_u2023__uFEFF__u2014_();
                  return (java.security.cert.Certificate)(recoveredValue9);
               }
               ((com.spire.presentation.packages.spranj)(this)).spr_u201C_ = null;
               ((com.spire.presentation.packages.spranj)(this)).spr_u2031_ = 0;
               return (java.security.cert.Certificate)(null);
            }
            boolean recoveredValue10 = ((java.io.InputStream)(arg0)).markSupported();
            if ((recoveredValue10 ? 1 : 0) == 0) {
               java.io.ByteArrayInputStream recoveredValue13 = new java.io.ByteArrayInputStream((byte[])((com.spire.presentation.packages.sprkqe.spr_u203C__u201D_((java.io.InputStream)(arg0)))));
               java.io.ByteArrayInputStream recoveredValue14 = recoveredValue13;
               ((java.io.InputStream)(recoveredValue13)).mark((int)(1));
               int recoveredValue15 = ((java.io.InputStream)(recoveredValue14)).read();
               int recoveredValue16 = recoveredValue15;
               if (!(recoveredValue15 != -1)) {
                  return (java.security.cert.Certificate)(null);
               }
               ((java.io.InputStream)(recoveredValue14)).reset();
               if (!(recoveredValue16 == 48)) {
                  java.security.cert.Certificate recoveredValue17 = this.spr_u222E__u233E_((java.io.InputStream)(recoveredValue14), (boolean)(arg1));
                  return (java.security.cert.Certificate)(recoveredValue17);
               }
               com.spire.presentation.packages.sprrzm recoveredValue19 = new com.spire.presentation.packages.sprrzm((java.io.InputStream)(recoveredValue14));
               java.security.cert.Certificate recoveredValue20 = this.spr_u258E__u233C_((com.spire.presentation.packages.sprrzm)(recoveredValue19));
               return (java.security.cert.Certificate)(recoveredValue20);
            } else {
               java.io.InputStream recoveredValue21 = arg0;
               ((java.io.InputStream)(arg0)).mark((int)(1));
               int recoveredValue22 = ((java.io.InputStream)(recoveredValue21)).read();
               int recoveredValue23 = recoveredValue22;
               if (!(recoveredValue22 != -1)) {
                  return (java.security.cert.Certificate)(null);
               }
               ((java.io.InputStream)(recoveredValue21)).reset();
               if (!(recoveredValue23 == 48)) {
                  java.security.cert.Certificate recoveredValue24 = this.spr_u222E__u233E_((java.io.InputStream)(recoveredValue21), (boolean)(arg1));
                  return (java.security.cert.Certificate)(recoveredValue24);
               }
               com.spire.presentation.packages.sprrzm recoveredValue26 = new com.spire.presentation.packages.sprrzm((java.io.InputStream)(recoveredValue21));
               java.security.cert.Certificate recoveredValue27 = this.spr_u258E__u233C_((com.spire.presentation.packages.sprrzm)(recoveredValue26));
               return (java.security.cert.Certificate)(recoveredValue27);
            }
         } catch (java.lang.Exception recoveredValue28) {
            com.spire.presentation.packages.sprpkj recoveredValue38 = new com.spire.presentation.packages.sprpkj((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprxoa.spr_u2156__u201C_((java.lang.String)(("A\bC\u001aX\u0007VIX\u001aB\u001cTS\u0011"))))))))).append((java.lang.String)((((java.lang.Exception)(recoveredValue28)).getMessage())))))).toString())), (java.lang.Throwable)(recoveredValue28));
            throw recoveredValue38;
         }
      } else {
         ((com.spire.presentation.packages.spranj)(this)).spr_u2026_ = arg0;
         ((com.spire.presentation.packages.spranj)(this)).spr_u201C_ = null;
         ((com.spire.presentation.packages.spranj)(this)).spr_u2031_ = 0;
         try {
            com.spire.presentation.packages.spridn recoveredValue39 = ((com.spire.presentation.packages.spranj)(this)).spr_u201C_;
            if (!(recoveredValue39 == null)) {
               int recoveredValue40 = ((com.spire.presentation.packages.spranj)(this)).spr_u2031_;
               com.spire.presentation.packages.spridn recoveredValue41 = ((com.spire.presentation.packages.spranj)(this)).spr_u201C_;
               int recoveredValue42 = ((com.spire.presentation.packages.spridn)(recoveredValue41)).spr_u2339_();
               if (!(recoveredValue40 == recoveredValue42)) {
                  java.security.cert.Certificate recoveredValue43 = this.spr_u2023__uFEFF__u2014_();
                  return (java.security.cert.Certificate)(recoveredValue43);
               }
               ((com.spire.presentation.packages.spranj)(this)).spr_u201C_ = null;
               ((com.spire.presentation.packages.spranj)(this)).spr_u2031_ = 0;
               return (java.security.cert.Certificate)(null);
            }
            boolean recoveredValue44 = ((java.io.InputStream)(arg0)).markSupported();
            if ((recoveredValue44 ? 1 : 0) == 0) {
               java.io.ByteArrayInputStream recoveredValue47 = new java.io.ByteArrayInputStream((byte[])((com.spire.presentation.packages.sprkqe.spr_u203C__u201D_((java.io.InputStream)(arg0)))));
               java.io.ByteArrayInputStream recoveredValue48 = recoveredValue47;
               ((java.io.InputStream)(recoveredValue47)).mark((int)(1));
               int recoveredValue49 = ((java.io.InputStream)(recoveredValue48)).read();
               int recoveredValue50 = recoveredValue49;
               if (!(recoveredValue49 != -1)) {
                  return (java.security.cert.Certificate)(null);
               }
               ((java.io.InputStream)(recoveredValue48)).reset();
               if (!(recoveredValue50 == 48)) {
                  java.security.cert.Certificate recoveredValue51 = this.spr_u222E__u233E_((java.io.InputStream)(recoveredValue48), (boolean)(arg1));
                  return (java.security.cert.Certificate)(recoveredValue51);
               }
               com.spire.presentation.packages.sprrzm recoveredValue53 = new com.spire.presentation.packages.sprrzm((java.io.InputStream)(recoveredValue48));
               java.security.cert.Certificate recoveredValue54 = this.spr_u258E__u233C_((com.spire.presentation.packages.sprrzm)(recoveredValue53));
               return (java.security.cert.Certificate)(recoveredValue54);
            } else {
               java.io.InputStream recoveredValue55 = arg0;
               ((java.io.InputStream)(arg0)).mark((int)(1));
               int recoveredValue56 = ((java.io.InputStream)(recoveredValue55)).read();
               int recoveredValue57 = recoveredValue56;
               if (!(recoveredValue56 != -1)) {
                  return (java.security.cert.Certificate)(null);
               }
               ((java.io.InputStream)(recoveredValue55)).reset();
               if (!(recoveredValue57 == 48)) {
                  java.security.cert.Certificate recoveredValue58 = this.spr_u222E__u233E_((java.io.InputStream)(recoveredValue55), (boolean)(arg1));
                  return (java.security.cert.Certificate)(recoveredValue58);
               }
               com.spire.presentation.packages.sprrzm recoveredValue60 = new com.spire.presentation.packages.sprrzm((java.io.InputStream)(recoveredValue55));
               java.security.cert.Certificate recoveredValue61 = this.spr_u258E__u233C_((com.spire.presentation.packages.sprrzm)(recoveredValue60));
               return (java.security.cert.Certificate)(recoveredValue61);
            }
         } catch (java.lang.Exception recoveredValue62) {
            com.spire.presentation.packages.sprpkj recoveredValue72 = new com.spire.presentation.packages.sprpkj((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprxoa.spr_u2156__u201C_((java.lang.String)(("A\bC\u001aX\u0007VIX\u001aB\u001cTS\u0011"))))))))).append((java.lang.String)((((java.lang.Exception)(recoveredValue62)).getMessage())))))).toString())), (java.lang.Throwable)(recoveredValue62));
            throw recoveredValue72;
         }
      }
   }

   private java.security.cert.CRL spr_u2544__u233E_(java.io.InputStream arg0, boolean arg1) throws java.security.cert.CRLException {
      java.io.InputStream recoveredValue0 = ((com.spire.presentation.packages.spranj)(this)).spr_u2018_;
      if (recoveredValue0 != null) {
         java.io.InputStream recoveredValue1 = ((com.spire.presentation.packages.spranj)(this)).spr_u2018_;
         joinrecoveredValue2: {
   if (((java.lang.Object)(recoveredValue1)) == ((java.lang.Object)(arg0))) {
            
            break joinrecoveredValue2;
         } else {
            ((com.spire.presentation.packages.spranj)(this)).spr_u2018_ = arg0;
            ((com.spire.presentation.packages.spranj)(this)).spr_u00A9_ = null;
            ((com.spire.presentation.packages.spranj)(this)).spr_u2020_ = 0;
            
            break joinrecoveredValue2;
         }
         }
         try {
            com.spire.presentation.packages.spridn recoveredValue5 = ((com.spire.presentation.packages.spranj)(this)).spr_u00A9_;
            if (!(recoveredValue5 == null)) {
               int recoveredValue6 = ((com.spire.presentation.packages.spranj)(this)).spr_u2020_;
               com.spire.presentation.packages.spridn recoveredValue7 = ((com.spire.presentation.packages.spranj)(this)).spr_u00A9_;
               int recoveredValue8 = ((com.spire.presentation.packages.spridn)(recoveredValue7)).spr_u2339_();
               if (!(recoveredValue6 == recoveredValue8)) {
                  java.security.cert.CRL recoveredValue9 = this.spr_u2515__u2030_();
                  return (java.security.cert.CRL)(recoveredValue9);
               }
               ((com.spire.presentation.packages.spranj)(this)).spr_u00A9_ = null;
               ((com.spire.presentation.packages.spranj)(this)).spr_u2020_ = 0;
               return (java.security.cert.CRL)(null);
            }
            boolean recoveredValue10 = ((java.io.InputStream)(arg0)).markSupported();
            if ((recoveredValue10 ? 1 : 0) == 0) {
               java.io.ByteArrayInputStream recoveredValue13 = new java.io.ByteArrayInputStream((byte[])((com.spire.presentation.packages.sprkqe.spr_u203C__u201D_((java.io.InputStream)(arg0)))));
               java.io.ByteArrayInputStream recoveredValue14 = recoveredValue13;
               ((java.io.InputStream)(recoveredValue13)).mark((int)(1));
               int recoveredValue15 = ((java.io.InputStream)(recoveredValue14)).read();
               int recoveredValue16 = recoveredValue15;
               if (!(recoveredValue15 != -1)) {
                  return (java.security.cert.CRL)(null);
               }
               ((java.io.InputStream)(recoveredValue14)).reset();
               if (!(recoveredValue16 == 48)) {
                  java.security.cert.CRL recoveredValue17 = this.spr_u2585__u233C_((java.io.InputStream)(recoveredValue14), (boolean)(arg1));
                  return (java.security.cert.CRL)(recoveredValue17);
               }
               com.spire.presentation.packages.sprrzm recoveredValue19 = new com.spire.presentation.packages.sprrzm((java.io.InputStream)(recoveredValue14), (boolean)(((1 & 1) != 0)));
               java.security.cert.CRL recoveredValue20 = this.spr_u21C7__u233E_((com.spire.presentation.packages.sprrzm)(recoveredValue19));
               return (java.security.cert.CRL)(recoveredValue20);
            } else {
               java.io.InputStream recoveredValue21 = arg0;
               ((java.io.InputStream)(arg0)).mark((int)(1));
               int recoveredValue22 = ((java.io.InputStream)(recoveredValue21)).read();
               int recoveredValue23 = recoveredValue22;
               if (!(recoveredValue22 != -1)) {
                  return (java.security.cert.CRL)(null);
               }
               ((java.io.InputStream)(recoveredValue21)).reset();
               if (!(recoveredValue23 == 48)) {
                  java.security.cert.CRL recoveredValue24 = this.spr_u2585__u233C_((java.io.InputStream)(recoveredValue21), (boolean)(arg1));
                  return (java.security.cert.CRL)(recoveredValue24);
               }
               com.spire.presentation.packages.sprrzm recoveredValue26 = new com.spire.presentation.packages.sprrzm((java.io.InputStream)(recoveredValue21), (boolean)(((1 & 1) != 0)));
               java.security.cert.CRL recoveredValue27 = this.spr_u21C7__u233E_((com.spire.presentation.packages.sprrzm)(recoveredValue26));
               return (java.security.cert.CRL)(recoveredValue27);
            }
         } catch (java.security.cert.CRLException recoveredValue28) {
            throw recoveredValue28;
         } catch (java.lang.Exception recoveredValue29) {
            java.security.cert.CRLException recoveredValue32 = new java.security.cert.CRLException((java.lang.String)((((java.lang.Exception)(recoveredValue29)).toString())));
            throw recoveredValue32;
         }
      } else {
         ((com.spire.presentation.packages.spranj)(this)).spr_u2018_ = arg0;
         ((com.spire.presentation.packages.spranj)(this)).spr_u00A9_ = null;
         ((com.spire.presentation.packages.spranj)(this)).spr_u2020_ = 0;
         try {
            com.spire.presentation.packages.spridn recoveredValue33 = ((com.spire.presentation.packages.spranj)(this)).spr_u00A9_;
            if (!(recoveredValue33 == null)) {
               int recoveredValue34 = ((com.spire.presentation.packages.spranj)(this)).spr_u2020_;
               com.spire.presentation.packages.spridn recoveredValue35 = ((com.spire.presentation.packages.spranj)(this)).spr_u00A9_;
               int recoveredValue36 = ((com.spire.presentation.packages.spridn)(recoveredValue35)).spr_u2339_();
               if (!(recoveredValue34 == recoveredValue36)) {
                  java.security.cert.CRL recoveredValue37 = this.spr_u2515__u2030_();
                  return (java.security.cert.CRL)(recoveredValue37);
               }
               ((com.spire.presentation.packages.spranj)(this)).spr_u00A9_ = null;
               ((com.spire.presentation.packages.spranj)(this)).spr_u2020_ = 0;
               return (java.security.cert.CRL)(null);
            }
            boolean recoveredValue38 = ((java.io.InputStream)(arg0)).markSupported();
            if ((recoveredValue38 ? 1 : 0) == 0) {
               java.io.ByteArrayInputStream recoveredValue41 = new java.io.ByteArrayInputStream((byte[])((com.spire.presentation.packages.sprkqe.spr_u203C__u201D_((java.io.InputStream)(arg0)))));
               java.io.ByteArrayInputStream recoveredValue42 = recoveredValue41;
               ((java.io.InputStream)(recoveredValue41)).mark((int)(1));
               int recoveredValue43 = ((java.io.InputStream)(recoveredValue42)).read();
               int recoveredValue44 = recoveredValue43;
               if (!(recoveredValue43 != -1)) {
                  return (java.security.cert.CRL)(null);
               }
               ((java.io.InputStream)(recoveredValue42)).reset();
               if (!(recoveredValue44 == 48)) {
                  java.security.cert.CRL recoveredValue45 = this.spr_u2585__u233C_((java.io.InputStream)(recoveredValue42), (boolean)(arg1));
                  return (java.security.cert.CRL)(recoveredValue45);
               }
               com.spire.presentation.packages.sprrzm recoveredValue47 = new com.spire.presentation.packages.sprrzm((java.io.InputStream)(recoveredValue42), (boolean)(((1 & 1) != 0)));
               java.security.cert.CRL recoveredValue48 = this.spr_u21C7__u233E_((com.spire.presentation.packages.sprrzm)(recoveredValue47));
               return (java.security.cert.CRL)(recoveredValue48);
            } else {
               java.io.InputStream recoveredValue49 = arg0;
               ((java.io.InputStream)(arg0)).mark((int)(1));
               int recoveredValue50 = ((java.io.InputStream)(recoveredValue49)).read();
               int recoveredValue51 = recoveredValue50;
               if (!(recoveredValue50 != -1)) {
                  return (java.security.cert.CRL)(null);
               }
               ((java.io.InputStream)(recoveredValue49)).reset();
               if (!(recoveredValue51 == 48)) {
                  java.security.cert.CRL recoveredValue52 = this.spr_u2585__u233C_((java.io.InputStream)(recoveredValue49), (boolean)(arg1));
                  return (java.security.cert.CRL)(recoveredValue52);
               }
               com.spire.presentation.packages.sprrzm recoveredValue54 = new com.spire.presentation.packages.sprrzm((java.io.InputStream)(recoveredValue49), (boolean)(((1 & 1) != 0)));
               java.security.cert.CRL recoveredValue55 = this.spr_u21C7__u233E_((com.spire.presentation.packages.sprrzm)(recoveredValue54));
               return (java.security.cert.CRL)(recoveredValue55);
            }
         } catch (java.security.cert.CRLException recoveredValue56) {
            throw recoveredValue56;
         } catch (java.lang.Exception recoveredValue57) {
            java.security.cert.CRLException recoveredValue60 = new java.security.cert.CRLException((java.lang.String)((((java.lang.Exception)(recoveredValue57)).toString())));
            throw recoveredValue60;
         }
      }
   }

   private java.security.cert.Certificate spr_u258E__u233C_(com.spire.presentation.packages.sprrzm arg0) throws java.io.IOException, java.security.cert.CertificateParsingException {
      com.spire.presentation.packages.sprxgf recoveredValue0 = ((com.spire.presentation.packages.sprrzm)(arg0)).spr_u2500__uFEFF__u2014_();
      com.spire.presentation.packages.sprszm recoveredValue1 = com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(recoveredValue0));
      java.security.cert.Certificate recoveredValue2 = this.spr_u322C__u20DD__u233C_((com.spire.presentation.packages.sprszm)(recoveredValue1));
      return (java.security.cert.Certificate)(recoveredValue2);
   }

   private java.security.cert.CRL spr_u2585__u233C_(java.io.InputStream arg0, boolean arg1) throws java.io.IOException, java.security.cert.CRLException {
      com.spire.presentation.packages.sprqoj recoveredValue0 = com.spire.presentation.packages.spranj.spr_u203C_;
      com.spire.presentation.packages.sprszm recoveredValue1 = ((com.spire.presentation.packages.sprqoj)(recoveredValue0)).spr_u2590__u233C_((java.io.InputStream)(arg0), (boolean)(arg1));
      java.security.cert.CRL recoveredValue2 = this.spr_u233B__u233E_((com.spire.presentation.packages.sprszm)(recoveredValue1));
      return (java.security.cert.CRL)(recoveredValue2);
   }

   private java.security.cert.Certificate spr_u222E__u233E_(java.io.InputStream arg0, boolean arg1) throws java.io.IOException, java.security.cert.CertificateParsingException {
      com.spire.presentation.packages.sprqoj recoveredValue0 = com.spire.presentation.packages.spranj.spr_u2019_;
      com.spire.presentation.packages.sprszm recoveredValue1 = ((com.spire.presentation.packages.sprqoj)(recoveredValue0)).spr_u2590__u233C_((java.io.InputStream)(arg0), (boolean)(arg1));
      java.security.cert.Certificate recoveredValue2 = this.spr_u322C__u20DD__u233C_((com.spire.presentation.packages.sprszm)(recoveredValue1));
      return (java.security.cert.Certificate)(recoveredValue2);
   }

   private java.security.cert.CRL spr_u21C7__u233E_(com.spire.presentation.packages.sprrzm arg0) throws java.io.IOException, java.security.cert.CRLException {
      com.spire.presentation.packages.sprxgf recoveredValue0 = ((com.spire.presentation.packages.sprrzm)(arg0)).spr_u2500__uFEFF__u2014_();
      com.spire.presentation.packages.sprszm recoveredValue1 = com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(recoveredValue0));
      java.security.cert.CRL recoveredValue2 = this.spr_u233B__u233E_((com.spire.presentation.packages.sprszm)(recoveredValue1));
      return (java.security.cert.CRL)(recoveredValue2);
   }

   private java.security.cert.CRL spr_u2515__u2030_() throws java.security.cert.CRLException {
      com.spire.presentation.packages.spridn recoveredValue0 = ((com.spire.presentation.packages.spranj)(this)).spr_u00A9_;
      if (recoveredValue0 == null) {
         return (java.security.cert.CRL)(null);
      } else {
         int recoveredValue1 = ((com.spire.presentation.packages.spranj)(this)).spr_u2020_;
         com.spire.presentation.packages.spridn recoveredValue2 = ((com.spire.presentation.packages.spranj)(this)).spr_u00A9_;
         int recoveredValue3 = ((com.spire.presentation.packages.spridn)(recoveredValue2)).spr_u2339_();
         if (!(recoveredValue1 < recoveredValue3)) {
            return (java.security.cert.CRL)(null);
         }
         com.spire.presentation.packages.spridn recoveredValue4 = ((com.spire.presentation.packages.spranj)(this)).spr_u00A9_;
         int recoveredValue5 = ((com.spire.presentation.packages.spranj)(this)).spr_u2020_;
         int recoveredValue6 = (recoveredValue5 + 1);
         ((com.spire.presentation.packages.spranj)(this)).spr_u2020_ = recoveredValue6;
         com.spire.presentation.packages.sprco recoveredValue7 = ((com.spire.presentation.packages.spridn)(recoveredValue4)).spr_u2026__u222B_((int)(recoveredValue5));
         com.spire.presentation.packages.sprffm recoveredValue8 = com.spire.presentation.packages.sprffm.spr_u2531__u201C_((java.lang.Object)(recoveredValue7));
         java.security.cert.CRL recoveredValue9 = ((com.spire.presentation.packages.spranj)(this)).spr_u215B__u233E_((com.spire.presentation.packages.sprffm)(recoveredValue8));
         return (java.security.cert.CRL)(recoveredValue9);
      }
   }

   private java.security.cert.Certificate spr_u322C__u20DD__u233C_(com.spire.presentation.packages.sprszm arg0) throws java.security.cert.CertificateParsingException {
      if (!(arg0 != null)) {
         return (java.security.cert.Certificate)(null);
      }
      int recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
      if (recoveredValue0 <= 1) {
         com.spire.presentation.packages.sprjqj recoveredValue4 = new com.spire.presentation.packages.sprjqj((com.spire.presentation.packages.sprrr)((((com.spire.presentation.packages.spranj)(this)).spr_u201D_)), (com.spire.presentation.packages.sprndm)((com.spire.presentation.packages.sprndm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
         return (java.security.cert.Certificate)(recoveredValue4);
      } else {
         com.spire.presentation.packages.sprco recoveredValue5 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(0));
         boolean recoveredValue6 = ((java.lang.Object)(recoveredValue5) instanceof com.spire.presentation.packages.sprlem);
         if ((recoveredValue6 ? 1 : 0) == 0) {
            com.spire.presentation.packages.sprjqj recoveredValue10 = new com.spire.presentation.packages.sprjqj((com.spire.presentation.packages.sprrr)((((com.spire.presentation.packages.spranj)(this)).spr_u201D_)), (com.spire.presentation.packages.sprndm)((com.spire.presentation.packages.sprndm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (java.security.cert.Certificate)(recoveredValue10);
         } else {
            com.spire.presentation.packages.sprco recoveredValue11 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(0));
            com.spire.presentation.packages.sprlem recoveredValue12 = com.spire.presentation.packages.sprdl.spr_u2326_;
            boolean recoveredValue13 = ((java.lang.Object)(recoveredValue11)).equals((java.lang.Object)(recoveredValue12));
            if (!((recoveredValue13 ? 1 : 0) == 0)) {
               com.spire.presentation.packages.sprco recoveredValue14 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(1));
               com.spire.presentation.packages.sprnvm recoveredValue15 = (com.spire.presentation.packages.sprnvm)((java.lang.Object)(recoveredValue14));
               com.spire.presentation.packages.sprszm recoveredValue16 = com.spire.presentation.packages.sprszm.spr_u250B__u222D_((com.spire.presentation.packages.sprnvm)(recoveredValue15), (boolean)(((1 & 1) != 0)));
               com.spire.presentation.packages.sprqyl recoveredValue17 = com.spire.presentation.packages.sprqyl.spr_u2531__u201C_((java.lang.Object)(recoveredValue16));
               com.spire.presentation.packages.spridn recoveredValue18 = ((com.spire.presentation.packages.sprqyl)(recoveredValue17)).spr_u233B__u2021_();
               ((com.spire.presentation.packages.spranj)(this)).spr_u201C_ = recoveredValue18;
               java.security.cert.Certificate recoveredValue19 = this.spr_u2023__uFEFF__u2014_();
               return (java.security.cert.Certificate)(recoveredValue19);
            }
            com.spire.presentation.packages.sprjqj recoveredValue23 = new com.spire.presentation.packages.sprjqj((com.spire.presentation.packages.sprrr)((((com.spire.presentation.packages.spranj)(this)).spr_u201D_)), (com.spire.presentation.packages.sprndm)((com.spire.presentation.packages.sprndm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (java.security.cert.Certificate)(recoveredValue23);
         }
      }
   }

   private java.security.cert.CRL spr_u233B__u233E_(com.spire.presentation.packages.sprszm arg0) throws java.security.cert.CRLException {
      if (!(arg0 != null)) {
         return (java.security.cert.CRL)(null);
      }
      int recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
      if (recoveredValue0 <= 1) {
         com.spire.presentation.packages.sprffm recoveredValue1 = com.spire.presentation.packages.sprffm.spr_u2531__u201C_((java.lang.Object)(arg0));
         java.security.cert.CRL recoveredValue2 = ((com.spire.presentation.packages.spranj)(this)).spr_u215B__u233E_((com.spire.presentation.packages.sprffm)(recoveredValue1));
         return (java.security.cert.CRL)(recoveredValue2);
      } else {
         com.spire.presentation.packages.sprco recoveredValue3 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(0));
         boolean recoveredValue4 = ((java.lang.Object)(recoveredValue3) instanceof com.spire.presentation.packages.sprlem);
         if ((recoveredValue4 ? 1 : 0) == 0) {
            com.spire.presentation.packages.sprffm recoveredValue5 = com.spire.presentation.packages.sprffm.spr_u2531__u201C_((java.lang.Object)(arg0));
            java.security.cert.CRL recoveredValue6 = ((com.spire.presentation.packages.spranj)(this)).spr_u215B__u233E_((com.spire.presentation.packages.sprffm)(recoveredValue5));
            return (java.security.cert.CRL)(recoveredValue6);
         } else {
            com.spire.presentation.packages.sprco recoveredValue7 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(0));
            com.spire.presentation.packages.sprlem recoveredValue8 = com.spire.presentation.packages.sprdl.spr_u2326_;
            boolean recoveredValue9 = ((java.lang.Object)(recoveredValue7)).equals((java.lang.Object)(recoveredValue8));
            if (!((recoveredValue9 ? 1 : 0) == 0)) {
               com.spire.presentation.packages.sprco recoveredValue10 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(1));
               com.spire.presentation.packages.sprnvm recoveredValue11 = (com.spire.presentation.packages.sprnvm)((java.lang.Object)(recoveredValue10));
               com.spire.presentation.packages.sprszm recoveredValue12 = com.spire.presentation.packages.sprszm.spr_u250B__u222D_((com.spire.presentation.packages.sprnvm)(recoveredValue11), (boolean)(((1 & 1) != 0)));
               com.spire.presentation.packages.sprqyl recoveredValue13 = com.spire.presentation.packages.sprqyl.spr_u2531__u201C_((java.lang.Object)(recoveredValue12));
               com.spire.presentation.packages.spridn recoveredValue14 = ((com.spire.presentation.packages.sprqyl)(recoveredValue13)).spr_u2121__u201D_();
               ((com.spire.presentation.packages.spranj)(this)).spr_u00A9_ = recoveredValue14;
               java.security.cert.CRL recoveredValue15 = this.spr_u2515__u2030_();
               return (java.security.cert.CRL)(recoveredValue15);
            }
            com.spire.presentation.packages.sprffm recoveredValue16 = com.spire.presentation.packages.sprffm.spr_u2531__u201C_((java.lang.Object)(arg0));
            java.security.cert.CRL recoveredValue17 = ((com.spire.presentation.packages.spranj)(this)).spr_u215B__u233E_((com.spire.presentation.packages.sprffm)(recoveredValue16));
            return (java.security.cert.CRL)(recoveredValue17);
         }
      }
   }

   private java.security.cert.Certificate spr_u2023__uFEFF__u2014_() throws java.security.cert.CertificateParsingException {
      com.spire.presentation.packages.spridn recoveredValue0 = ((com.spire.presentation.packages.spranj)(this)).spr_u201C_;
      if (recoveredValue0 == null) {
         return (java.security.cert.Certificate)(null);
      } else {
         looprecoveredValue1: while (true) {
            int recoveredValue2 = ((com.spire.presentation.packages.spranj)(this)).spr_u2031_;
            com.spire.presentation.packages.spridn recoveredValue3 = ((com.spire.presentation.packages.spranj)(this)).spr_u201C_;
            int recoveredValue4 = ((com.spire.presentation.packages.spridn)(recoveredValue3)).spr_u2339_();
            if (recoveredValue2 >= recoveredValue4) {
               return (java.security.cert.Certificate)(null);
            } else {
               com.spire.presentation.packages.spridn recoveredValue5 = ((com.spire.presentation.packages.spranj)(this)).spr_u201C_;
               int recoveredValue6 = ((com.spire.presentation.packages.spranj)(this)).spr_u2031_;
               int recoveredValue7 = (recoveredValue6 + 1);
               ((com.spire.presentation.packages.spranj)(this)).spr_u2031_ = recoveredValue7;
               com.spire.presentation.packages.sprco recoveredValue8 = ((com.spire.presentation.packages.spridn)(recoveredValue5)).spr_u2026__u222B_((int)(recoveredValue6));
               com.spire.presentation.packages.sprco recoveredValue9 = recoveredValue8;
               boolean recoveredValue10 = ((java.lang.Object)(recoveredValue8) instanceof com.spire.presentation.packages.sprszm);
               if ((recoveredValue10 ? 1 : 0) == 0) {
                  continue looprecoveredValue1;
               } else {
                  com.spire.presentation.packages.sprjqj recoveredValue14 = new com.spire.presentation.packages.sprjqj((com.spire.presentation.packages.sprrr)((((com.spire.presentation.packages.spranj)(this)).spr_u201D_)), (com.spire.presentation.packages.sprndm)((com.spire.presentation.packages.sprndm.spr_u2531__u201C_((java.lang.Object)(recoveredValue9)))));
                  return (java.security.cert.Certificate)(recoveredValue14);
               }
            }
         }
      }
   }
}
