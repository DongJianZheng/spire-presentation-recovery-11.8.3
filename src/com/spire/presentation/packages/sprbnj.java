package com.spire.presentation.packages;


import com.spire.presentation.packages.sprcen;
import com.spire.presentation.packages.sprcle;
import com.spire.presentation.packages.sprco;
import com.spire.presentation.packages.sprdki;
import com.spire.presentation.packages.sprdl;
import com.spire.presentation.packages.spridn;
import com.spire.presentation.packages.sprktm;
import com.spire.presentation.packages.sprlfg;
import com.spire.presentation.packages.sprng;
import com.spire.presentation.packages.sprocn;
import com.spire.presentation.packages.sprpcba;
import com.spire.presentation.packages.sprqyl;
import com.spire.presentation.packages.sprrr;
import com.spire.presentation.packages.sprrvm;
import com.spire.presentation.packages.sprrzm;
import com.spire.presentation.packages.sprszm;
import com.spire.presentation.packages.sprtbq;
import com.spire.presentation.packages.spruom;
import com.spire.presentation.packages.sprxgf;
import java.io.Serializable;
import java.io.Writer;
import javax.security.auth.x500.X500Principal;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.security.NoSuchProviderException;
import java.security.cert.CertPath;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

public class sprbnj extends CertPath {
   private final sprrr spr_u203C_ = new sprdki();
   public static final List spr_u201D_;
   private List spr_u2031_;

   static {
      ArrayList arraylist;
      (arraylist = new ArrayList()).add(sprpcba.spr_u2156__u201C_/* $VF was: spr⅖“ */("Z)c\u0012k6b"));
      arraylist.add(sprtbq.spr_u2156__u201C_/* $VF was: spr⅖“ */("O\u0002R"));
      arraylist.add("PKCS7");
      spr_u201D_ = Collections.unmodifiableList(arraylist);
   }

   @Override
   public List getCertificates() {
      return Collections.unmodifiableList(new ArrayList(this.spr_u2031_));
   }

   @Override
   public byte[] getEncoded() throws CertificateEncodingException {
      Iterator iterator;
      Object object;
      return (iterator = this.getEncodings()).hasNext() && (object = iterator.next()) instanceof String ? this.getEncoded((String)object) : null;
   }

   public sprbnj(List list) {
      super(sprpcba.spr_u2156__u201C_/* $VF was: spr⅖“ */("Rl?r3"));
      this.spr_u2031_ = this.spr_uFEFF__u2014__u2022_/* $VF was: spr﻿—• */(new ArrayList(list));
   }

   @Override
   public Iterator getEncodings() {
      return spr_u201D_.iterator();
   }

   @Override
   public byte[] getEncoded(String s) throws CertificateEncodingException {
      if (s.equalsIgnoreCase(sprtbq.spr_u2156__u201C_/* $VF was: spr⅖“ */("O,v\u0017~3w"))) {
         sprrvm sprrvmx = new sprrvm();

         ListIterator listiterator;
         for (ListIterator listiterator1 = listiterator = this.spr_u2031_.listIterator(this.spr_u2031_.size()); listiterator1.hasPrevious(); listiterator1 = listiterator) {
            sprrvmx.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u253D__u2022_/* $VF was: spr┽• */((X509Certificate)listiterator.previous()));
         }

         return this.spr_u253E__u233E_/* $VF was: spr┾⌾ */(new sprcen(sprrvmx));
      } else if (s.equalsIgnoreCase("PKCS7")) {
         spruom spruom = new spruom(sprdl.spr_u224C_, null);
         sprrvm sprrvm = new sprrvm();

         int j;
         for (int k = j = 0; k != this.spr_u2031_.size(); k = j) {
            Object object = this.spr_u2031_.get(j);
            j++;
            sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u253D__u2022_/* $VF was: spr┽• */((X509Certificate)object));
         }

         sprqyl sprqyl = new sprqyl(new sprktm(1L), new sprocn(), spruom, new sprocn(sprrvm), null, new sprocn());
         return this.spr_u253E__u233E_/* $VF was: spr┾⌾ */(new spruom(sprdl.spr_u2326_, sprqyl));
      } else if (s.equalsIgnoreCase(sprpcba.spr_u2156__u201C_/* $VF was: spr⅖“ */("Z\u0007G"))) {
         ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
         sprlfg sprlfg = new sprlfg(new OutputStreamWriter(bytearrayoutputstream));

         try {
            int i;
            for (int l = i = 0; l != this.spr_u2031_.size(); l = i) {
               X509Certificate x509certificate = (X509Certificate)this.spr_u2031_.get(i);
               i++;
               sprlfg.spr_u250B__u2326_/* $VF was: spr┋⌦ */(new sprcle("CERTIFICATE", x509certificate.getEncoded()));
            }

            sprlfg.close();
         } catch (Exception exception) {
            throw new CertificateEncodingException(sprtbq.spr_u2156__u201C_/* $VF was: spr⅖“ */("|&q`kgz)|({\"?$z5k.y.|&k\"?!p5?\u0017Z\n?\"q$p#z#?7~3w"));
         }

         return bytearrayoutputstream.toByteArray();
      } else {
         throw new CertificateEncodingException(
            new StringBuilder().insert(0, sprpcba.spr_u2156__u201C_/* $VF was: spr⅖“ */("7d1\u007f2z-x6o&*'d!e&c,mx*")).append(s).toString()
         );
      }
   }

   public sprbnj(InputStream inputstream, String s) throws CertificateException {
      super(sprtbq.spr_u2156__u201C_/* $VF was: spr⅖“ */("Gi*w&"));

      try {
         if (s.equalsIgnoreCase(sprpcba.spr_u2156__u201C_/* $VF was: spr⅖“ */("Z)c\u0012k6b"))) {
            sprxgf sprxgf;
            if (!((sprxgf = new sprrzm(inputstream).spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */()) instanceof sprszm)) {
               throw new CertificateException(
                  sprtbq.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "v)o2kgl3m\"~*?#p\"lgq(kg|(q3~.qg~g^\u0014Qv?\u0014Z\u0016J\u0002Q\u0004Zgh/v+zgm\"~#v)xgO,v\u0017~3wgz)|({\"{g{&k&?3pgs(~#?\u0004z5k\u0017~3w"
                  )
               );
            }

            Enumeration enumeration = ((sprszm)sprxgf).spr_u2532__u222B_/* $VF was: spr┲∫ */();
            this.spr_u2031_ = new ArrayList();
            CertificateFactory certificatefactory1 = this.spr_u203C_.spr_u2587_/* $VF was: spr▇ */(sprpcba.spr_u2156__u201C_/* $VF was: spr⅖“ */("Rl?r3"));
            Enumeration enumeration1 = enumeration;

            while (enumeration1.hasMoreElements()) {
               byte[] abyte = ((sprco)enumeration.nextElement()).spr_u201C_/* $VF was: spr“ */().spr_u2339__u201C_/* $VF was: spr⌹“ */("DER");
               enumeration1 = enumeration;
               this.spr_u2031_.add(0, certificatefactory1.generateCertificate(new ByteArrayInputStream(abyte)));
            }
         } else {
            if (!s.equalsIgnoreCase("PKCS7") && !s.equalsIgnoreCase(sprtbq.spr_u2156__u201C_/* $VF was: spr⅖“ */("O\u0002R"))) {
               throw new CertificateException(new StringBuilder().insert(0, sprtbq.spr_u2156__u201C_/* $VF was: spr⅖“ */("2q4j7o(m3z#?\"q$p#v)x}?")).append(s).toString());
            }

            inputstream = new BufferedInputStream(inputstream);
            this.spr_u2031_ = new ArrayList();
            CertificateFactory certificatefactory;
            CertificateFactory certificatefactory2 = certificatefactory = this.spr_u203C_.spr_u2587_/* $VF was: spr▇ */(sprpcba.spr_u2156__u201C_/* $VF was: spr⅖“ */("Rl?r3"));

            Certificate certificate;
            while ((certificate = certificatefactory2.generateCertificate(inputstream)) != null) {
               certificatefactory2 = certificatefactory;
               this.spr_u2031_.add(certificate);
            }
         }
      } catch (IOException ioexception) {
         throw new CertificateException(
            new StringBuilder()
               .insert(0, sprpcba.spr_u2156__u201C_/* $VF was: spr⅖“ */("C\rO:i'z6c-db~*x-}b}*c.obn'i-n+d%*\u0001o0~\u0012k6bx\u0000"))
               .append(ioexception.toString())
               .toString()
         );
      } catch (NoSuchProviderException nosuchproviderexception) {
         throw new CertificateException(
            new StringBuilder()
               .insert(0, sprtbq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0005p2q$f\u0004~4k+zgo5p1v#z5?)p3?!p2q#?0w.s\"?3m>v)xgk(? z3?&?\u0004z5k.y.|&k\"Y&|3p5f}\u0015"))
               .append(nosuchproviderexception.toString())
               .toString()
         );
      }

      this.spr_u2031_ = this.spr_uFEFF__u2014__u2022_/* $VF was: spr﻿—• */(this.spr_u2031_);
   }

   private java.util.List spr_uFEFF__u2014__u2022_(java.util.List arg0) {
      int recoveredValue0 = ((java.util.List)(arg0)).size();
      if (!(recoveredValue0 >= 2)) {
         return (java.util.List)(arg0);
      }
      java.lang.Object recoveredValue1 = ((java.util.List)(arg0)).get((int)(0));
      java.security.cert.X509Certificate recoveredValue2 = (java.security.cert.X509Certificate)((java.lang.Object)(recoveredValue1));
      javax.security.auth.x500.X500Principal recoveredValue3 = ((java.security.cert.X509Certificate)(recoveredValue2)).getIssuerX500Principal();
      javax.security.auth.x500.X500Principal recoveredValue4 = recoveredValue3;
      int recoveredValue5 = 1;
      int recoveredValue6 = 1;
      javax.security.auth.x500.X500Principal recoveredValue7 = (javax.security.auth.x500.X500Principal)(recoveredValue4);
      int recoveredValue8 = (int)(recoveredValue5);
      int recoveredValue9 = (int)(recoveredValue6);
      int recoveredValue10 = (int)(1);
      looprecoveredValue11: while (true) {
         int recoveredValue12 = ((java.util.List)(arg0)).size();
         if (recoveredValue10 == recoveredValue12) {
            if (!(recoveredValue8 == 0)) {
               return (java.util.List)(arg0);
            }
            java.util.ArrayList recoveredValue15 = new java.util.ArrayList((int)((((java.util.List)(arg0)).size())));
            java.util.ArrayList recoveredValue16 = recoveredValue15;
            java.util.ArrayList recoveredValue18 = new java.util.ArrayList((java.util.Collection)(arg0));
            java.util.ArrayList recoveredValue19 = recoveredValue18;
            int recoveredValue20 = 0;
            int recoveredValue21 = (int)(recoveredValue20);
            int recoveredValue22 = (int)(0);
            looprecoveredValue23: while (true) {
               int recoveredValue24 = ((java.util.List)(arg0)).size();
               if (recoveredValue22 >= recoveredValue24) {
                  int recoveredValue25 = ((java.util.List)(recoveredValue16)).size();
                  if (!(recoveredValue25 <= 1)) {
                     return (java.util.List)(recoveredValue19);
                  }
                  int recoveredValue26 = 0;
                  javax.security.auth.x500.X500Principal recoveredValue27 = (javax.security.auth.x500.X500Principal)(recoveredValue7);
                  int recoveredValue28 = (int)(recoveredValue26);
                  int recoveredValue29 = (int)(0);
                  looprecoveredValue30: while (true) {
                     int recoveredValue31 = ((java.util.List)(recoveredValue16)).size();
                     if (recoveredValue29 == recoveredValue31) {
                        int recoveredValue32 = ((java.util.List)(arg0)).size();
                        if (!(recoveredValue32 <= 0)) {
                           return (java.util.List)(recoveredValue19);
                        }
                        return (java.util.List)(recoveredValue16);
                     } else {
                        java.lang.Object recoveredValue33 = ((java.util.List)(recoveredValue16)).get((int)(recoveredValue28));
                        java.security.cert.X509Certificate recoveredValue34 = (java.security.cert.X509Certificate)((java.lang.Object)(recoveredValue33));
                        javax.security.auth.x500.X500Principal recoveredValue35 = ((java.security.cert.X509Certificate)(recoveredValue34)).getIssuerX500Principal();
                        javax.security.auth.x500.X500Principal recoveredValue36 = recoveredValue35;
                        int recoveredValue37 = 0;
                        int recoveredValue38 = (int)(recoveredValue37);
                        int recoveredValue39 = (int)(0);
                        looprecoveredValue40: while (true) {
                           int recoveredValue41 = ((java.util.List)(arg0)).size();
                           if (recoveredValue39 >= recoveredValue41) {
                              int recoveredValue42 = recoveredValue28 + (1);
                              javax.security.auth.x500.X500Principal recoveredValue43 = (javax.security.auth.x500.X500Principal)(recoveredValue36);
                              int recoveredValue44 = (int)(recoveredValue42);
                              int recoveredValue45 = (int)(recoveredValue42);
                              recoveredValue27 = recoveredValue43;
                              recoveredValue28 = recoveredValue44;
                              recoveredValue29 = recoveredValue45;
                              continue looprecoveredValue30;
                           } else {
                              java.lang.Object recoveredValue46 = ((java.util.List)(arg0)).get((int)(recoveredValue38));
                              java.security.cert.X509Certificate recoveredValue47 = (java.security.cert.X509Certificate)((java.lang.Object)(recoveredValue46));
                              java.security.cert.X509Certificate recoveredValue48 = recoveredValue47;
                              javax.security.auth.x500.X500Principal recoveredValue49 = ((java.security.cert.X509Certificate)(recoveredValue48)).getSubjectX500Principal();
                              boolean recoveredValue50 = ((javax.security.auth.x500.X500Principal)(recoveredValue36)).equals((java.lang.Object)(recoveredValue49));
                              if ((recoveredValue50 ? 1 : 0) == 0) {
                                 int recoveredValue51 = recoveredValue38 + (1);
                                 int recoveredValue52 = (int)(recoveredValue51);
                                 int recoveredValue53 = (int)(recoveredValue51);
                                 recoveredValue38 = recoveredValue52;
                                 recoveredValue39 = recoveredValue53;
                                 continue looprecoveredValue40;
                              } else {
                                 boolean recoveredValue54 = ((java.util.List)(recoveredValue16)).add((java.lang.Object)(recoveredValue48));
                                 java.lang.Object recoveredValue55 = ((java.util.List)(arg0)).remove((int)(recoveredValue38));
                                 int recoveredValue56 = recoveredValue28 + (1);
                                 javax.security.auth.x500.X500Principal recoveredValue57 = (javax.security.auth.x500.X500Principal)(recoveredValue36);
                                 int recoveredValue58 = (int)(recoveredValue56);
                                 int recoveredValue59 = (int)(recoveredValue56);
                                 recoveredValue27 = recoveredValue57;
                                 recoveredValue28 = recoveredValue58;
                                 recoveredValue29 = recoveredValue59;
                                 continue looprecoveredValue30;
                              }
                           }
                        }
                     }
                  }
               } else {
                  java.lang.Object recoveredValue60 = ((java.util.List)(arg0)).get((int)(recoveredValue21));
                  java.security.cert.X509Certificate recoveredValue61 = (java.security.cert.X509Certificate)((java.lang.Object)(recoveredValue60));
                  java.security.cert.X509Certificate recoveredValue62 = recoveredValue61;
                  int recoveredValue63 = 0;
                  javax.security.auth.x500.X500Principal recoveredValue64 = ((java.security.cert.X509Certificate)(recoveredValue62)).getSubjectX500Principal();
                  javax.security.auth.x500.X500Principal recoveredValue65 = recoveredValue64;
                  int recoveredValue66 = 0;
                  int recoveredValue67 = (int)(recoveredValue63);
                  int recoveredValue68 = (int)(recoveredValue66);
                  int recoveredValue69 = (int)(0);
                  looprecoveredValue70: while (true) {
                     int recoveredValue71 = ((java.util.List)(arg0)).size();
                     if (recoveredValue69 == recoveredValue71) {
                        if (recoveredValue67 != 0) {
                           int recoveredValue72 = recoveredValue21 + (1);
                           int recoveredValue73 = (int)(recoveredValue72);
                           int recoveredValue74 = (int)(recoveredValue72);
                           recoveredValue21 = recoveredValue73;
                           recoveredValue22 = recoveredValue74;
                           continue looprecoveredValue23;
                        } else {
                           boolean recoveredValue75 = ((java.util.List)(recoveredValue16)).add((java.lang.Object)(recoveredValue62));
                           java.lang.Object recoveredValue76 = ((java.util.List)(arg0)).remove((int)(recoveredValue21));
                           int recoveredValue77 = recoveredValue21 + (1);
                           int recoveredValue78 = (int)(recoveredValue77);
                           int recoveredValue79 = (int)(recoveredValue77);
                           recoveredValue21 = recoveredValue78;
                           recoveredValue22 = recoveredValue79;
                           continue looprecoveredValue23;
                        }
                     } else {
                        java.lang.Object recoveredValue80 = ((java.util.List)(arg0)).get((int)(recoveredValue68));
                        java.security.cert.X509Certificate recoveredValue81 = (java.security.cert.X509Certificate)((java.lang.Object)(recoveredValue80));
                        javax.security.auth.x500.X500Principal recoveredValue82 = ((java.security.cert.X509Certificate)(recoveredValue81)).getIssuerX500Principal();
                        boolean recoveredValue83 = ((javax.security.auth.x500.X500Principal)(recoveredValue82)).equals((java.lang.Object)(recoveredValue65));
                        if ((recoveredValue83 ? 1 : 0) == 0) {
                           int recoveredValue84 = recoveredValue68 + (1);
                           int recoveredValue85 = (int)(recoveredValue67);
                           int recoveredValue86 = (int)(recoveredValue84);
                           int recoveredValue87 = (int)(recoveredValue84);
                           recoveredValue67 = recoveredValue85;
                           recoveredValue68 = recoveredValue86;
                           recoveredValue69 = recoveredValue87;
                           continue looprecoveredValue70;
                        } else {
                           int recoveredValue88 = 1;
                           if (1 != 0) {
                              int recoveredValue89 = recoveredValue21 + (1);
                              int recoveredValue90 = (int)(recoveredValue89);
                              int recoveredValue91 = (int)(recoveredValue89);
                              recoveredValue21 = recoveredValue90;
                              recoveredValue22 = recoveredValue91;
                              continue looprecoveredValue23;
                           } else {
                              boolean recoveredValue92 = ((java.util.List)(recoveredValue16)).add((java.lang.Object)(recoveredValue62));
                              java.lang.Object recoveredValue93 = ((java.util.List)(arg0)).remove((int)(recoveredValue21));
                              int recoveredValue94 = recoveredValue21 + (1);
                              int recoveredValue95 = (int)(recoveredValue94);
                              int recoveredValue96 = (int)(recoveredValue94);
                              recoveredValue21 = recoveredValue95;
                              recoveredValue22 = recoveredValue96;
                              continue looprecoveredValue23;
                           }
                        }
                     }
                  }
               }
            }
         } else {
            java.lang.Object recoveredValue97 = ((java.util.List)(arg0)).get((int)(recoveredValue9));
            java.security.cert.X509Certificate recoveredValue98 = (java.security.cert.X509Certificate)((java.lang.Object)(recoveredValue97));
            java.security.cert.X509Certificate recoveredValue99 = recoveredValue98;
            javax.security.auth.x500.X500Principal recoveredValue100 = ((java.security.cert.X509Certificate)(recoveredValue99)).getSubjectX500Principal();
            boolean recoveredValue101 = ((javax.security.auth.x500.X500Principal)(recoveredValue7)).equals((java.lang.Object)(recoveredValue100));
            if ((recoveredValue101 ? 1 : 0) == 0) {
               int recoveredValue102 = 0;
               if (!(0 == 0)) {
                  return (java.util.List)(arg0);
               }
               java.util.ArrayList recoveredValue105 = new java.util.ArrayList((int)((((java.util.List)(arg0)).size())));
               java.util.ArrayList recoveredValue106 = recoveredValue105;
               java.util.ArrayList recoveredValue108 = new java.util.ArrayList((java.util.Collection)(arg0));
               java.util.ArrayList recoveredValue109 = recoveredValue108;
               int recoveredValue110 = 0;
               int recoveredValue111 = (int)(recoveredValue110);
               int recoveredValue112 = (int)(0);
               looprecoveredValue113: while (true) {
                  int recoveredValue114 = ((java.util.List)(arg0)).size();
                  if (recoveredValue112 >= recoveredValue114) {
                     int recoveredValue115 = ((java.util.List)(recoveredValue106)).size();
                     if (!(recoveredValue115 <= 1)) {
                        return (java.util.List)(recoveredValue109);
                     }
                     int recoveredValue116 = 0;
                     javax.security.auth.x500.X500Principal recoveredValue117 = (javax.security.auth.x500.X500Principal)(recoveredValue7);
                     int recoveredValue118 = (int)(recoveredValue116);
                     int recoveredValue119 = (int)(0);
                     looprecoveredValue120: while (true) {
                        int recoveredValue121 = ((java.util.List)(recoveredValue106)).size();
                        if (recoveredValue119 == recoveredValue121) {
                           int recoveredValue122 = ((java.util.List)(arg0)).size();
                           if (!(recoveredValue122 <= 0)) {
                              return (java.util.List)(recoveredValue109);
                           }
                           return (java.util.List)(recoveredValue106);
                        } else {
                           java.lang.Object recoveredValue123 = ((java.util.List)(recoveredValue106)).get((int)(recoveredValue118));
                           java.security.cert.X509Certificate recoveredValue124 = (java.security.cert.X509Certificate)((java.lang.Object)(recoveredValue123));
                           javax.security.auth.x500.X500Principal recoveredValue125 = ((java.security.cert.X509Certificate)(recoveredValue124)).getIssuerX500Principal();
                           javax.security.auth.x500.X500Principal recoveredValue126 = recoveredValue125;
                           int recoveredValue127 = 0;
                           int recoveredValue128 = (int)(recoveredValue127);
                           int recoveredValue129 = (int)(0);
                           looprecoveredValue130: while (true) {
                              int recoveredValue131 = ((java.util.List)(arg0)).size();
                              if (recoveredValue129 >= recoveredValue131) {
                                 int recoveredValue132 = recoveredValue118 + (1);
                                 javax.security.auth.x500.X500Principal recoveredValue133 = (javax.security.auth.x500.X500Principal)(recoveredValue126);
                                 int recoveredValue134 = (int)(recoveredValue132);
                                 int recoveredValue135 = (int)(recoveredValue132);
                                 recoveredValue117 = recoveredValue133;
                                 recoveredValue118 = recoveredValue134;
                                 recoveredValue119 = recoveredValue135;
                                 continue looprecoveredValue120;
                              } else {
                                 java.lang.Object recoveredValue136 = ((java.util.List)(arg0)).get((int)(recoveredValue128));
                                 java.security.cert.X509Certificate recoveredValue137 = (java.security.cert.X509Certificate)((java.lang.Object)(recoveredValue136));
                                 java.security.cert.X509Certificate recoveredValue138 = recoveredValue137;
                                 javax.security.auth.x500.X500Principal recoveredValue139 = ((java.security.cert.X509Certificate)(recoveredValue138)).getSubjectX500Principal();
                                 boolean recoveredValue140 = ((javax.security.auth.x500.X500Principal)(recoveredValue126)).equals((java.lang.Object)(recoveredValue139));
                                 if ((recoveredValue140 ? 1 : 0) == 0) {
                                    int recoveredValue141 = recoveredValue128 + (1);
                                    int recoveredValue142 = (int)(recoveredValue141);
                                    int recoveredValue143 = (int)(recoveredValue141);
                                    recoveredValue128 = recoveredValue142;
                                    recoveredValue129 = recoveredValue143;
                                    continue looprecoveredValue130;
                                 } else {
                                    boolean recoveredValue144 = ((java.util.List)(recoveredValue106)).add((java.lang.Object)(recoveredValue138));
                                    java.lang.Object recoveredValue145 = ((java.util.List)(arg0)).remove((int)(recoveredValue128));
                                    int recoveredValue146 = recoveredValue118 + (1);
                                    javax.security.auth.x500.X500Principal recoveredValue147 = (javax.security.auth.x500.X500Principal)(recoveredValue126);
                                    int recoveredValue148 = (int)(recoveredValue146);
                                    int recoveredValue149 = (int)(recoveredValue146);
                                    recoveredValue117 = recoveredValue147;
                                    recoveredValue118 = recoveredValue148;
                                    recoveredValue119 = recoveredValue149;
                                    continue looprecoveredValue120;
                                 }
                              }
                           }
                        }
                     }
                  } else {
                     java.lang.Object recoveredValue150 = ((java.util.List)(arg0)).get((int)(recoveredValue111));
                     java.security.cert.X509Certificate recoveredValue151 = (java.security.cert.X509Certificate)((java.lang.Object)(recoveredValue150));
                     java.security.cert.X509Certificate recoveredValue152 = recoveredValue151;
                     int recoveredValue153 = 0;
                     javax.security.auth.x500.X500Principal recoveredValue154 = ((java.security.cert.X509Certificate)(recoveredValue152)).getSubjectX500Principal();
                     javax.security.auth.x500.X500Principal recoveredValue155 = recoveredValue154;
                     int recoveredValue156 = 0;
                     int recoveredValue157 = (int)(recoveredValue153);
                     int recoveredValue158 = (int)(recoveredValue156);
                     int recoveredValue159 = (int)(0);
                     looprecoveredValue160: while (true) {
                        int recoveredValue161 = ((java.util.List)(arg0)).size();
                        if (recoveredValue159 == recoveredValue161) {
                           if (recoveredValue157 != 0) {
                              int recoveredValue162 = recoveredValue111 + (1);
                              int recoveredValue163 = (int)(recoveredValue162);
                              int recoveredValue164 = (int)(recoveredValue162);
                              recoveredValue111 = recoveredValue163;
                              recoveredValue112 = recoveredValue164;
                              continue looprecoveredValue113;
                           } else {
                              boolean recoveredValue165 = ((java.util.List)(recoveredValue106)).add((java.lang.Object)(recoveredValue152));
                              java.lang.Object recoveredValue166 = ((java.util.List)(arg0)).remove((int)(recoveredValue111));
                              int recoveredValue167 = recoveredValue111 + (1);
                              int recoveredValue168 = (int)(recoveredValue167);
                              int recoveredValue169 = (int)(recoveredValue167);
                              recoveredValue111 = recoveredValue168;
                              recoveredValue112 = recoveredValue169;
                              continue looprecoveredValue113;
                           }
                        } else {
                           java.lang.Object recoveredValue170 = ((java.util.List)(arg0)).get((int)(recoveredValue158));
                           java.security.cert.X509Certificate recoveredValue171 = (java.security.cert.X509Certificate)((java.lang.Object)(recoveredValue170));
                           javax.security.auth.x500.X500Principal recoveredValue172 = ((java.security.cert.X509Certificate)(recoveredValue171)).getIssuerX500Principal();
                           boolean recoveredValue173 = ((javax.security.auth.x500.X500Principal)(recoveredValue172)).equals((java.lang.Object)(recoveredValue155));
                           if ((recoveredValue173 ? 1 : 0) == 0) {
                              int recoveredValue174 = recoveredValue158 + (1);
                              int recoveredValue175 = (int)(recoveredValue157);
                              int recoveredValue176 = (int)(recoveredValue174);
                              int recoveredValue177 = (int)(recoveredValue174);
                              recoveredValue157 = recoveredValue175;
                              recoveredValue158 = recoveredValue176;
                              recoveredValue159 = recoveredValue177;
                              continue looprecoveredValue160;
                           } else {
                              int recoveredValue178 = 1;
                              if (1 != 0) {
                                 int recoveredValue179 = recoveredValue111 + (1);
                                 int recoveredValue180 = (int)(recoveredValue179);
                                 int recoveredValue181 = (int)(recoveredValue179);
                                 recoveredValue111 = recoveredValue180;
                                 recoveredValue112 = recoveredValue181;
                                 continue looprecoveredValue113;
                              } else {
                                 boolean recoveredValue182 = ((java.util.List)(recoveredValue106)).add((java.lang.Object)(recoveredValue152));
                                 java.lang.Object recoveredValue183 = ((java.util.List)(arg0)).remove((int)(recoveredValue111));
                                 int recoveredValue184 = recoveredValue111 + (1);
                                 int recoveredValue185 = (int)(recoveredValue184);
                                 int recoveredValue186 = (int)(recoveredValue184);
                                 recoveredValue111 = recoveredValue185;
                                 recoveredValue112 = recoveredValue186;
                                 continue looprecoveredValue113;
                              }
                           }
                        }
                     }
                  }
               }
            } else {
               java.lang.Object recoveredValue187 = ((java.util.List)(arg0)).get((int)(recoveredValue9));
               java.security.cert.X509Certificate recoveredValue188 = (java.security.cert.X509Certificate)((java.lang.Object)(recoveredValue187));
               javax.security.auth.x500.X500Principal recoveredValue189 = ((java.security.cert.X509Certificate)(recoveredValue188)).getIssuerX500Principal();
               javax.security.auth.x500.X500Principal recoveredValue190 = recoveredValue189;
               int recoveredValue191 = recoveredValue9 + (1);
               javax.security.auth.x500.X500Principal recoveredValue192 = (javax.security.auth.x500.X500Principal)(recoveredValue190);
               int recoveredValue193 = (int)(recoveredValue8);
               int recoveredValue194 = (int)(recoveredValue191);
               int recoveredValue195 = (int)(recoveredValue191);
               recoveredValue7 = recoveredValue192;
               recoveredValue8 = recoveredValue193;
               recoveredValue9 = recoveredValue194;
               recoveredValue10 = recoveredValue195;
               continue looprecoveredValue11;
            }
         }
      }
   }

   private /* synthetic */ sprxgf spr_u253D__u2022_(X509Certificate arg0) throws CertificateEncodingException {
        try {
            return new sprrzm(arg0.getEncoded()).spr_u2500__uFEFF__u2014_();
        }
        catch (Exception exception) {
            throw new CertificateEncodingException(new StringBuilder().insert(0, sprtbq.spr_u2156__u201C_((String)"\u0002g$z7k.p)?0w.s\"?\"q$p#v)xg|\"m3v!v$~3z}?")).append(exception.toString()).toString());
        }
    }

   private /* synthetic */ byte[] spr_u253E__u233E_(sprco arg0) throws CertificateEncodingException {
        try {
            return arg0.spr_u201C_().spr_u2339__u201C_("DER");
        }
        catch (IOException iOException) {
            throw new CertificateEncodingException(new StringBuilder().insert(0, sprpcba.spr_u2156__u201C_((String)"\u0007r!o2~+e,*6b0e5dx*")).append(iOException).toString());
        }
    }
}
