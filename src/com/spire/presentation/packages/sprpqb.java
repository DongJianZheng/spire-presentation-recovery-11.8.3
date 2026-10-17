package com.spire.presentation.packages;

import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.Principal;
import java.security.cert.CertPathBuilderException;
import java.security.cert.CertPathBuilderResult;
import java.security.cert.CertPathBuilderSpi;
import java.security.cert.CertPathParameters;
import java.security.cert.PKIXBuilderParameters;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import javax.security.auth.x500.X500Principal;

public class sprpqb extends CertPathBuilderSpi {
   private Exception spr_u2031_;

   @Override
   public java.security.cert.CertPathBuilderResult engineBuild(java.security.cert.CertPathParameters arg0) throws java.security.cert.CertPathBuilderException, java.security.InvalidAlgorithmParameterException {
      boolean recoveredValue0 = ((java.lang.Object)(arg0) instanceof java.security.cert.PKIXBuilderParameters);
      if ((recoveredValue0 ? 1 : 0) != 0) {
         boolean recoveredValue1 = ((java.lang.Object)(arg0) instanceof com.spire.presentation.packages.sprfua);
         if ((recoveredValue1 ? 1 : 0) == 0) {
            java.security.cert.PKIXBuilderParameters recoveredValue2 = (java.security.cert.PKIXBuilderParameters)((java.lang.Object)(arg0));
            com.spire.presentation.packages.sprlsa recoveredValue3 = com.spire.presentation.packages.sprfua.spr_u21C7__u201D_((java.security.cert.PKIXParameters)(recoveredValue2));
            com.spire.presentation.packages.sprfua recoveredValue4 = (com.spire.presentation.packages.sprfua)((java.lang.Object)(recoveredValue3));
            com.spire.presentation.packages.sprfua recoveredValue5 = recoveredValue4;
            java.util.ArrayList recoveredValue7 = new java.util.ArrayList();
            java.util.ArrayList recoveredValue8 = recoveredValue7;
            com.spire.presentation.packages.sprb recoveredValue9 = ((com.spire.presentation.packages.sprfua)(recoveredValue5)).spr_u2515__u201D_();
            com.spire.presentation.packages.sprb recoveredValue10 = recoveredValue9;
            boolean recoveredValue11 = ((java.lang.Object)(recoveredValue9) instanceof com.spire.presentation.packages.sprkna);
            if (!((recoveredValue11 ? 1 : 0) != 0)) {
               java.security.cert.CertPathBuilderException recoveredValue31 = new java.security.cert.CertPathBuilderException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprsnl.spr_u2156__u201C_((java.lang.String)(("p8V>A-g6J*P+E0J-WyI,W-\u0004;AyE7\u00040J*P8J:AyK?\u0004"))))))))).append((java.lang.String)((((java.lang.Class)((com.spire.presentation.packages.sprkna.class))).getName())))))).append((java.lang.String)((com.spire.presentation.packages.sprdfq.spr_u2156__u201C_((java.lang.String)(("1\b~\u001c1"))))))))).append((java.lang.String)((((java.lang.Class)((((java.lang.Object)(this)).getClass()))).getName())))))).append((java.lang.String)((com.spire.presentation.packages.sprsnl.spr_u2156__u201C_((java.lang.String)(("\u0004:H8W*\n"))))))))).toString())));
               throw recoveredValue31;
            }
            java.util.Collection recoveredValue43;
            tryExitrecoveredValue32: {
      try {
               com.spire.presentation.packages.sprkna recoveredValue33 = (com.spire.presentation.packages.sprkna)((java.lang.Object)(recoveredValue10));
               java.util.List recoveredValue34 = ((com.spire.presentation.packages.sprfua)(recoveredValue5)).spr_u25A5__u201D_();
               java.util.Collection recoveredValue35 = com.spire.presentation.packages.sprmqa.spr_u2510__u201C_((com.spire.presentation.packages.sprkna)(recoveredValue33), (java.util.List)(recoveredValue34));
               java.util.Collection recoveredValue36 = recoveredValue35;
               recoveredValue43 = (java.util.Collection)(recoveredValue36);
               break tryExitrecoveredValue32;
            } catch (com.spire.presentation.packages.sprakb recoveredValue38) {
               com.spire.presentation.packages.sprmsb recoveredValue42 = new com.spire.presentation.packages.sprmsb((java.lang.String)((com.spire.presentation.packages.sprdfq.spr_u2156__u201C_((java.lang.String)(("T\u001cc\u0001cNw\u0007\u007f\nx\u0000vNe\u000fc\tt\u001a1\u000fe\u001ac\u0007s\u001be\u000b1\rt\u001ce\u0007w\u0007r\u000fe\u000b?"))))), (java.lang.Throwable)(recoveredValue38));
               throw recoveredValue42;
            }
            }
            boolean recoveredValue44 = ((java.util.Collection)(recoveredValue43)).isEmpty();
            if (!((recoveredValue44 ? 1 : 0) == 0)) {
               java.security.cert.CertPathBuilderException recoveredValue48 = new java.security.cert.CertPathBuilderException((java.lang.String)((com.spire.presentation.packages.sprsnl.spr_u2156__u201C_((java.lang.String)(("j6\u00048P-V0F,P<\u0004:A+P0B0G8P<\u0004?K,J=\u00044E-G1M7CyP8V>A-g6J-V8M7P*\n"))))));
               throw recoveredValue48;
            }
            java.lang.Object recoveredValue49 = null;
            java.util.Iterator recoveredValue50 = ((java.util.Collection)(recoveredValue43)).iterator();
            java.util.Iterator recoveredValue51 = recoveredValue50;
            java.security.cert.CertPathBuilderResult recoveredValue52 = (java.security.cert.CertPathBuilderResult)((java.security.cert.CertPathBuilderResult)(recoveredValue49));
            looprecoveredValue53: while (true) {
               boolean recoveredValue54 = ((java.util.Iterator)(recoveredValue51)).hasNext();
               if ((recoveredValue54 ? 1 : 0) == 0) {
                  if (recoveredValue52 != null) {
                     if (recoveredValue52 != null) {
                        return (java.security.cert.CertPathBuilderResult)(recoveredValue52);
                     } else {
                        java.lang.Exception recoveredValue55 = ((com.spire.presentation.packages.sprpqb)(this)).spr_u2031_;
                        if (!(recoveredValue55 != null)) {
                           java.security.cert.CertPathBuilderException recoveredValue59 = new java.security.cert.CertPathBuilderException((java.lang.String)((com.spire.presentation.packages.sprdfq.spr_u2156__u201C_((java.lang.String)(("D\u0000p\f}\u000b1\u001a~Nw\u0007\u007f\n1\rt\u001ce\u0007w\u0007r\u000fe\u000b1\ry\u000fx\u0000?"))))));
                           throw recoveredValue59;
                        }
                        return (java.security.cert.CertPathBuilderResult)(recoveredValue52);
                     }
                  } else {
                     java.lang.Exception recoveredValue60 = ((com.spire.presentation.packages.sprpqb)(this)).spr_u2031_;
                     if (!(recoveredValue60 == null)) {
                        com.spire.presentation.packages.sprmsb recoveredValue65 = new com.spire.presentation.packages.sprmsb((java.lang.String)((com.spire.presentation.packages.sprsnl.spr_u2156__u201C_((java.lang.String)(("\tK*W0F5AyG<V-M?M:E-AyG1E0JyG6Q5@yJ6PyF<\u0004/E5M=E-A=\n"))))), (java.lang.Throwable)((((com.spire.presentation.packages.sprpqb)(this)).spr_u2031_)));
                        throw recoveredValue65;
                     }
                     if (recoveredValue52 != null) {
                        return (java.security.cert.CertPathBuilderResult)(recoveredValue52);
                     } else {
                        java.lang.Exception recoveredValue66 = ((com.spire.presentation.packages.sprpqb)(this)).spr_u2031_;
                        if (!(recoveredValue66 != null)) {
                           java.security.cert.CertPathBuilderException recoveredValue70 = new java.security.cert.CertPathBuilderException((java.lang.String)((com.spire.presentation.packages.sprdfq.spr_u2156__u201C_((java.lang.String)(("D\u0000p\f}\u000b1\u001a~Nw\u0007\u007f\n1\rt\u001ce\u0007w\u0007r\u000fe\u000b1\ry\u000fx\u0000?"))))));
                           throw recoveredValue70;
                        }
                        return (java.security.cert.CertPathBuilderResult)(recoveredValue52);
                     }
                  }
               } else {
                  if (recoveredValue52 != null) {
                     if (recoveredValue52 != null) {
                        if (recoveredValue52 != null) {
                           return (java.security.cert.CertPathBuilderResult)(recoveredValue52);
                        } else {
                           java.lang.Exception recoveredValue71 = ((com.spire.presentation.packages.sprpqb)(this)).spr_u2031_;
                           if (!(recoveredValue71 != null)) {
                              java.security.cert.CertPathBuilderException recoveredValue75 = new java.security.cert.CertPathBuilderException((java.lang.String)((com.spire.presentation.packages.sprdfq.spr_u2156__u201C_((java.lang.String)(("D\u0000p\f}\u000b1\u001a~Nw\u0007\u007f\n1\rt\u001ce\u0007w\u0007r\u000fe\u000b1\ry\u000fx\u0000?"))))));
                              throw recoveredValue75;
                           }
                           return (java.security.cert.CertPathBuilderResult)(recoveredValue52);
                        }
                     } else {
                        java.lang.Exception recoveredValue76 = ((com.spire.presentation.packages.sprpqb)(this)).spr_u2031_;
                        if (!(recoveredValue76 == null)) {
                           com.spire.presentation.packages.sprmsb recoveredValue81 = new com.spire.presentation.packages.sprmsb((java.lang.String)((com.spire.presentation.packages.sprsnl.spr_u2156__u201C_((java.lang.String)(("\tK*W0F5AyG<V-M?M:E-AyG1E0JyG6Q5@yJ6PyF<\u0004/E5M=E-A=\n"))))), (java.lang.Throwable)((((com.spire.presentation.packages.sprpqb)(this)).spr_u2031_)));
                           throw recoveredValue81;
                        }
                        if (recoveredValue52 != null) {
                           return (java.security.cert.CertPathBuilderResult)(recoveredValue52);
                        } else {
                           java.lang.Exception recoveredValue82 = ((com.spire.presentation.packages.sprpqb)(this)).spr_u2031_;
                           if (!(recoveredValue82 != null)) {
                              java.security.cert.CertPathBuilderException recoveredValue86 = new java.security.cert.CertPathBuilderException((java.lang.String)((com.spire.presentation.packages.sprdfq.spr_u2156__u201C_((java.lang.String)(("D\u0000p\f}\u000b1\u001a~Nw\u0007\u007f\n1\rt\u001ce\u0007w\u0007r\u000fe\u000b1\ry\u000fx\u0000?"))))));
                              throw recoveredValue86;
                           }
                           return (java.security.cert.CertPathBuilderResult)(recoveredValue52);
                        }
                     }
                  } else {
                     java.lang.Object recoveredValue87 = ((java.util.Iterator)(recoveredValue51)).next();
                     com.spire.presentation.packages.sprz recoveredValue88 = (com.spire.presentation.packages.sprz)((java.lang.Object)(recoveredValue87));
                     com.spire.presentation.packages.sprz recoveredValue89 = recoveredValue88;
                     com.spire.presentation.packages.sprgma recoveredValue91 = new com.spire.presentation.packages.sprgma();
                     com.spire.presentation.packages.sprgma recoveredValue92 = recoveredValue91;
                     com.spire.presentation.packages.spraua recoveredValue93 = ((com.spire.presentation.packages.sprz)(recoveredValue89)).spr_u2022_();
                     java.security.Principal[] recoveredValue94 = ((com.spire.presentation.packages.spraua)(recoveredValue93)).spr_u2021__u201D_();
                     java.security.Principal[] recoveredValue95 = recoveredValue94;
                     java.util.HashSet recoveredValue97 = new java.util.HashSet();
                     java.util.HashSet recoveredValue98 = recoveredValue97;
                     int recoveredValue99 = 0;
                     int recoveredValue100 = (int)(recoveredValue99);
                     int recoveredValue101 = (int)(0);
                     looprecoveredValue102: while (true) {
                        int recoveredValue103 = recoveredValue95.length;
                        if (recoveredValue101 >= recoveredValue103) {
                           boolean recoveredValue104 = ((java.util.Set)(recoveredValue98)).isEmpty();
                           if (!((recoveredValue104 ? 1 : 0) == 0)) {
                              java.security.cert.CertPathBuilderException recoveredValue108 = new java.security.cert.CertPathBuilderException((java.lang.String)((com.spire.presentation.packages.sprdfq.spr_u2156__u201C_((java.lang.String)(("A\u001bs\u0002x\r1\u0005t\u00171\rt\u001ce\u0007w\u0007r\u000fe\u000b1\b~\u001c1\u000fe\u001ac\u0007s\u001be\u000b1\rt\u001ce\u0007w\u0007r\u000fe\u000b1\rp\u0000\u007f\u0001eNs\u000b1\b~\u001b\u007f\n?"))))));
                              throw recoveredValue108;
                           }
                           java.util.Iterator recoveredValue109 = ((java.util.Set)(recoveredValue98)).iterator();
                           java.util.Iterator recoveredValue110 = recoveredValue109;
                           java.security.cert.CertPathBuilderResult recoveredValue111 = (java.security.cert.CertPathBuilderResult)(recoveredValue52);
                           java.util.Iterator recoveredValue112 = (java.util.Iterator)(recoveredValue109);
                           looprecoveredValue113: while (true) {
                              boolean recoveredValue114 = ((java.util.Iterator)(recoveredValue112)).hasNext();
                              if ((recoveredValue114 ? 1 : 0) == 0) {
                                 java.security.cert.CertPathBuilderResult recoveredValue115 = (java.security.cert.CertPathBuilderResult)(recoveredValue111);
                                 recoveredValue52 = recoveredValue115;
                                 continue looprecoveredValue53;
                              } else {
                                 if (recoveredValue111 != null) {
                                    java.security.cert.CertPathBuilderResult recoveredValue116 = (java.security.cert.CertPathBuilderResult)(recoveredValue111);
                                    recoveredValue52 = recoveredValue116;
                                    continue looprecoveredValue53;
                                 } else {
                                    java.lang.Object recoveredValue117 = ((java.util.Iterator)(recoveredValue110)).next();
                                    java.security.cert.X509Certificate recoveredValue118 = (java.security.cert.X509Certificate)((java.lang.Object)(recoveredValue117));
                                    java.security.cert.CertPathBuilderResult recoveredValue119 = this.spr_u250E__u2030_((com.spire.presentation.packages.sprz)(recoveredValue89), (java.security.cert.X509Certificate)(recoveredValue118), (com.spire.presentation.packages.sprfua)(recoveredValue5), (java.util.List)(recoveredValue8));
                                    java.security.cert.CertPathBuilderResult recoveredValue120 = recoveredValue119;
                                    java.security.cert.CertPathBuilderResult recoveredValue121 = (java.security.cert.CertPathBuilderResult)(recoveredValue120);
                                    java.util.Iterator recoveredValue122 = (java.util.Iterator)(recoveredValue110);
                                    recoveredValue111 = recoveredValue121;
                                    recoveredValue112 = recoveredValue122;
                                    continue looprecoveredValue113;
                                 }
                              }
                           }
                        } else {
                           tryExitrecoveredValue123: {
                     try {
                              java.security.Principal recoveredValue124 = recoveredValue95[recoveredValue100];
                              boolean recoveredValue125 = ((java.lang.Object)(recoveredValue124) instanceof javax.security.auth.x500.X500Principal);
                              if ((recoveredValue125 ? 1 : 0) == 0) {
                                 java.util.List recoveredValue126 = ((com.spire.presentation.packages.sprfua)(recoveredValue5)).spr_u25A5__u201D_();
                                 java.util.Collection recoveredValue127 = com.spire.presentation.packages.sprmqa.spr_u2579__u2019_((com.spire.presentation.packages.sprgma)(recoveredValue92), (java.util.List)(recoveredValue126));
                                 boolean recoveredValue128 = ((java.util.Set)(recoveredValue98)).addAll((java.util.Collection)(recoveredValue127));
                                 java.util.List recoveredValue129 = ((com.spire.presentation.packages.sprfua)(recoveredValue5)).getCertStores();
                                 java.util.Collection recoveredValue130 = com.spire.presentation.packages.sprmqa.spr_u2579__u2019_((com.spire.presentation.packages.sprgma)(recoveredValue92), (java.util.List)(recoveredValue129));
                                 boolean recoveredValue131 = ((java.util.Set)(recoveredValue98)).addAll((java.util.Collection)(recoveredValue130));
                                 
                                 break tryExitrecoveredValue123;
                              } else {
                                 java.security.Principal recoveredValue133 = recoveredValue95[recoveredValue100];
                                 javax.security.auth.x500.X500Principal recoveredValue134 = (javax.security.auth.x500.X500Principal)((java.lang.Object)(recoveredValue133));
                                 byte[] recoveredValue135 = ((javax.security.auth.x500.X500Principal)(recoveredValue134)).getEncoded();
                                 ((com.spire.presentation.packages.sprgma)(recoveredValue92)).setSubject((byte[])(recoveredValue135));
                                 java.util.List recoveredValue136 = ((com.spire.presentation.packages.sprfua)(recoveredValue5)).spr_u25A5__u201D_();
                                 java.util.Collection recoveredValue137 = com.spire.presentation.packages.sprmqa.spr_u2579__u2019_((com.spire.presentation.packages.sprgma)(recoveredValue92), (java.util.List)(recoveredValue136));
                                 boolean recoveredValue138 = ((java.util.Set)(recoveredValue98)).addAll((java.util.Collection)(recoveredValue137));
                                 java.util.List recoveredValue139 = ((com.spire.presentation.packages.sprfua)(recoveredValue5)).getCertStores();
                                 java.util.Collection recoveredValue140 = com.spire.presentation.packages.sprmqa.spr_u2579__u2019_((com.spire.presentation.packages.sprgma)(recoveredValue92), (java.util.List)(recoveredValue139));
                                 boolean recoveredValue141 = ((java.util.Set)(recoveredValue98)).addAll((java.util.Collection)(recoveredValue140));
                                 
                                 break tryExitrecoveredValue123;
                              }
                           } catch (com.spire.presentation.packages.sprakb recoveredValue143) {
                              com.spire.presentation.packages.sprmsb recoveredValue147 = new com.spire.presentation.packages.sprmsb((java.lang.String)((com.spire.presentation.packages.sprdfq.spr_u2156__u201C_((java.lang.String)((">d\f}\u0007rNz\u000bhNr\u000bc\u001ax\bx\rp\u001atNw\u0001cNp\u001ae\u001cx\fd\u001atNr\u000bc\u001ax\bx\rp\u001atNr\u000f\u007f\u0000~\u001a1\ftNb\u000bp\u001cr\u0006t\n?"))))), (java.lang.Throwable)(recoveredValue143));
                              throw recoveredValue147;
                           } catch (java.io.IOException recoveredValue148) {
                              com.spire.presentation.packages.sprmsb recoveredValue152 = new com.spire.presentation.packages.sprmsb((java.lang.String)((com.spire.presentation.packages.sprsnl.spr_u2156__u201C_((java.lang.String)((":E7J6PyA7G6@<\u0004\u0001\u0011i\u0014\tV0J:M)E5\n"))))), (java.lang.Throwable)(recoveredValue148));
                              throw recoveredValue152;
                           }
                           }
                           int recoveredValue153 = recoveredValue100 + (1);
                           int recoveredValue154 = (int)(recoveredValue153);
                           int recoveredValue155 = (int)(recoveredValue153);
                           recoveredValue100 = recoveredValue154;
                           recoveredValue101 = recoveredValue155;
                           continue looprecoveredValue102;
                        }
                     }
                  }
               }
            }
         } else {
            com.spire.presentation.packages.sprfua recoveredValue156 = (com.spire.presentation.packages.sprfua)((java.lang.Object)(arg0));
            com.spire.presentation.packages.sprfua recoveredValue157 = recoveredValue156;
            java.util.ArrayList recoveredValue159 = new java.util.ArrayList();
            java.util.ArrayList recoveredValue160 = recoveredValue159;
            com.spire.presentation.packages.sprb recoveredValue161 = ((com.spire.presentation.packages.sprfua)(recoveredValue157)).spr_u2515__u201D_();
            com.spire.presentation.packages.sprb recoveredValue162 = recoveredValue161;
            boolean recoveredValue163 = ((java.lang.Object)(recoveredValue161) instanceof com.spire.presentation.packages.sprkna);
            if (!((recoveredValue163 ? 1 : 0) != 0)) {
               java.security.cert.CertPathBuilderException recoveredValue183 = new java.security.cert.CertPathBuilderException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprsnl.spr_u2156__u201C_((java.lang.String)(("p8V>A-g6J*P+E0J-WyI,W-\u0004;AyE7\u00040J*P8J:AyK?\u0004"))))))))).append((java.lang.String)((((java.lang.Class)((com.spire.presentation.packages.sprkna.class))).getName())))))).append((java.lang.String)((com.spire.presentation.packages.sprdfq.spr_u2156__u201C_((java.lang.String)(("1\b~\u001c1"))))))))).append((java.lang.String)((((java.lang.Class)((((java.lang.Object)(this)).getClass()))).getName())))))).append((java.lang.String)((com.spire.presentation.packages.sprsnl.spr_u2156__u201C_((java.lang.String)(("\u0004:H8W*\n"))))))))).toString())));
               throw recoveredValue183;
            }
            java.util.Collection recoveredValue195;
            tryExitrecoveredValue184: {
      try {
               com.spire.presentation.packages.sprkna recoveredValue185 = (com.spire.presentation.packages.sprkna)((java.lang.Object)(recoveredValue162));
               java.util.List recoveredValue186 = ((com.spire.presentation.packages.sprfua)(recoveredValue157)).spr_u25A5__u201D_();
               java.util.Collection recoveredValue187 = com.spire.presentation.packages.sprmqa.spr_u2510__u201C_((com.spire.presentation.packages.sprkna)(recoveredValue185), (java.util.List)(recoveredValue186));
               java.util.Collection recoveredValue188 = recoveredValue187;
               recoveredValue195 = (java.util.Collection)(recoveredValue188);
               break tryExitrecoveredValue184;
            } catch (com.spire.presentation.packages.sprakb recoveredValue190) {
               com.spire.presentation.packages.sprmsb recoveredValue194 = new com.spire.presentation.packages.sprmsb((java.lang.String)((com.spire.presentation.packages.sprdfq.spr_u2156__u201C_((java.lang.String)(("T\u001cc\u0001cNw\u0007\u007f\nx\u0000vNe\u000fc\tt\u001a1\u000fe\u001ac\u0007s\u001be\u000b1\rt\u001ce\u0007w\u0007r\u000fe\u000b?"))))), (java.lang.Throwable)(recoveredValue190));
               throw recoveredValue194;
            }
            }
            boolean recoveredValue196 = ((java.util.Collection)(recoveredValue195)).isEmpty();
            if (!((recoveredValue196 ? 1 : 0) == 0)) {
               java.security.cert.CertPathBuilderException recoveredValue200 = new java.security.cert.CertPathBuilderException((java.lang.String)((com.spire.presentation.packages.sprsnl.spr_u2156__u201C_((java.lang.String)(("j6\u00048P-V0F,P<\u0004:A+P0B0G8P<\u0004?K,J=\u00044E-G1M7CyP8V>A-g6J-V8M7P*\n"))))));
               throw recoveredValue200;
            }
            java.lang.Object recoveredValue201 = null;
            java.util.Iterator recoveredValue202 = ((java.util.Collection)(recoveredValue195)).iterator();
            java.util.Iterator recoveredValue203 = recoveredValue202;
            java.security.cert.CertPathBuilderResult recoveredValue204 = (java.security.cert.CertPathBuilderResult)((java.security.cert.CertPathBuilderResult)(recoveredValue201));
            looprecoveredValue205: while (true) {
               boolean recoveredValue206 = ((java.util.Iterator)(recoveredValue203)).hasNext();
               if ((recoveredValue206 ? 1 : 0) == 0) {
                  if (recoveredValue204 != null) {
                     if (recoveredValue204 != null) {
                        return (java.security.cert.CertPathBuilderResult)(recoveredValue204);
                     } else {
                        java.lang.Exception recoveredValue207 = ((com.spire.presentation.packages.sprpqb)(this)).spr_u2031_;
                        if (!(recoveredValue207 != null)) {
                           java.security.cert.CertPathBuilderException recoveredValue211 = new java.security.cert.CertPathBuilderException((java.lang.String)((com.spire.presentation.packages.sprdfq.spr_u2156__u201C_((java.lang.String)(("D\u0000p\f}\u000b1\u001a~Nw\u0007\u007f\n1\rt\u001ce\u0007w\u0007r\u000fe\u000b1\ry\u000fx\u0000?"))))));
                           throw recoveredValue211;
                        }
                        return (java.security.cert.CertPathBuilderResult)(recoveredValue204);
                     }
                  } else {
                     java.lang.Exception recoveredValue212 = ((com.spire.presentation.packages.sprpqb)(this)).spr_u2031_;
                     if (!(recoveredValue212 == null)) {
                        com.spire.presentation.packages.sprmsb recoveredValue217 = new com.spire.presentation.packages.sprmsb((java.lang.String)((com.spire.presentation.packages.sprsnl.spr_u2156__u201C_((java.lang.String)(("\tK*W0F5AyG<V-M?M:E-AyG1E0JyG6Q5@yJ6PyF<\u0004/E5M=E-A=\n"))))), (java.lang.Throwable)((((com.spire.presentation.packages.sprpqb)(this)).spr_u2031_)));
                        throw recoveredValue217;
                     }
                     if (recoveredValue204 != null) {
                        return (java.security.cert.CertPathBuilderResult)(recoveredValue204);
                     } else {
                        java.lang.Exception recoveredValue218 = ((com.spire.presentation.packages.sprpqb)(this)).spr_u2031_;
                        if (!(recoveredValue218 != null)) {
                           java.security.cert.CertPathBuilderException recoveredValue222 = new java.security.cert.CertPathBuilderException((java.lang.String)((com.spire.presentation.packages.sprdfq.spr_u2156__u201C_((java.lang.String)(("D\u0000p\f}\u000b1\u001a~Nw\u0007\u007f\n1\rt\u001ce\u0007w\u0007r\u000fe\u000b1\ry\u000fx\u0000?"))))));
                           throw recoveredValue222;
                        }
                        return (java.security.cert.CertPathBuilderResult)(recoveredValue204);
                     }
                  }
               } else {
                  if (recoveredValue204 != null) {
                     if (recoveredValue204 != null) {
                        if (recoveredValue204 != null) {
                           return (java.security.cert.CertPathBuilderResult)(recoveredValue204);
                        } else {
                           java.lang.Exception recoveredValue223 = ((com.spire.presentation.packages.sprpqb)(this)).spr_u2031_;
                           if (!(recoveredValue223 != null)) {
                              java.security.cert.CertPathBuilderException recoveredValue227 = new java.security.cert.CertPathBuilderException((java.lang.String)((com.spire.presentation.packages.sprdfq.spr_u2156__u201C_((java.lang.String)(("D\u0000p\f}\u000b1\u001a~Nw\u0007\u007f\n1\rt\u001ce\u0007w\u0007r\u000fe\u000b1\ry\u000fx\u0000?"))))));
                              throw recoveredValue227;
                           }
                           return (java.security.cert.CertPathBuilderResult)(recoveredValue204);
                        }
                     } else {
                        java.lang.Exception recoveredValue228 = ((com.spire.presentation.packages.sprpqb)(this)).spr_u2031_;
                        if (!(recoveredValue228 == null)) {
                           com.spire.presentation.packages.sprmsb recoveredValue233 = new com.spire.presentation.packages.sprmsb((java.lang.String)((com.spire.presentation.packages.sprsnl.spr_u2156__u201C_((java.lang.String)(("\tK*W0F5AyG<V-M?M:E-AyG1E0JyG6Q5@yJ6PyF<\u0004/E5M=E-A=\n"))))), (java.lang.Throwable)((((com.spire.presentation.packages.sprpqb)(this)).spr_u2031_)));
                           throw recoveredValue233;
                        }
                        if (recoveredValue204 != null) {
                           return (java.security.cert.CertPathBuilderResult)(recoveredValue204);
                        } else {
                           java.lang.Exception recoveredValue234 = ((com.spire.presentation.packages.sprpqb)(this)).spr_u2031_;
                           if (!(recoveredValue234 != null)) {
                              java.security.cert.CertPathBuilderException recoveredValue238 = new java.security.cert.CertPathBuilderException((java.lang.String)((com.spire.presentation.packages.sprdfq.spr_u2156__u201C_((java.lang.String)(("D\u0000p\f}\u000b1\u001a~Nw\u0007\u007f\n1\rt\u001ce\u0007w\u0007r\u000fe\u000b1\ry\u000fx\u0000?"))))));
                              throw recoveredValue238;
                           }
                           return (java.security.cert.CertPathBuilderResult)(recoveredValue204);
                        }
                     }
                  } else {
                     java.lang.Object recoveredValue239 = ((java.util.Iterator)(recoveredValue203)).next();
                     com.spire.presentation.packages.sprz recoveredValue240 = (com.spire.presentation.packages.sprz)((java.lang.Object)(recoveredValue239));
                     com.spire.presentation.packages.sprz recoveredValue241 = recoveredValue240;
                     com.spire.presentation.packages.sprgma recoveredValue243 = new com.spire.presentation.packages.sprgma();
                     com.spire.presentation.packages.sprgma recoveredValue244 = recoveredValue243;
                     com.spire.presentation.packages.spraua recoveredValue245 = ((com.spire.presentation.packages.sprz)(recoveredValue241)).spr_u2022_();
                     java.security.Principal[] recoveredValue246 = ((com.spire.presentation.packages.spraua)(recoveredValue245)).spr_u2021__u201D_();
                     java.security.Principal[] recoveredValue247 = recoveredValue246;
                     java.util.HashSet recoveredValue249 = new java.util.HashSet();
                     java.util.HashSet recoveredValue250 = recoveredValue249;
                     int recoveredValue251 = 0;
                     int recoveredValue252 = (int)(recoveredValue251);
                     int recoveredValue253 = (int)(0);
                     looprecoveredValue254: while (true) {
                        int recoveredValue255 = recoveredValue247.length;
                        if (recoveredValue253 >= recoveredValue255) {
                           boolean recoveredValue256 = ((java.util.Set)(recoveredValue250)).isEmpty();
                           if (!((recoveredValue256 ? 1 : 0) == 0)) {
                              java.security.cert.CertPathBuilderException recoveredValue260 = new java.security.cert.CertPathBuilderException((java.lang.String)((com.spire.presentation.packages.sprdfq.spr_u2156__u201C_((java.lang.String)(("A\u001bs\u0002x\r1\u0005t\u00171\rt\u001ce\u0007w\u0007r\u000fe\u000b1\b~\u001c1\u000fe\u001ac\u0007s\u001be\u000b1\rt\u001ce\u0007w\u0007r\u000fe\u000b1\rp\u0000\u007f\u0001eNs\u000b1\b~\u001b\u007f\n?"))))));
                              throw recoveredValue260;
                           }
                           java.util.Iterator recoveredValue261 = ((java.util.Set)(recoveredValue250)).iterator();
                           java.util.Iterator recoveredValue262 = recoveredValue261;
                           java.security.cert.CertPathBuilderResult recoveredValue263 = (java.security.cert.CertPathBuilderResult)(recoveredValue204);
                           java.util.Iterator recoveredValue264 = (java.util.Iterator)(recoveredValue261);
                           looprecoveredValue265: while (true) {
                              boolean recoveredValue266 = ((java.util.Iterator)(recoveredValue264)).hasNext();
                              if ((recoveredValue266 ? 1 : 0) == 0) {
                                 java.security.cert.CertPathBuilderResult recoveredValue267 = (java.security.cert.CertPathBuilderResult)(recoveredValue263);
                                 recoveredValue204 = recoveredValue267;
                                 continue looprecoveredValue205;
                              } else {
                                 if (recoveredValue263 != null) {
                                    java.security.cert.CertPathBuilderResult recoveredValue268 = (java.security.cert.CertPathBuilderResult)(recoveredValue263);
                                    recoveredValue204 = recoveredValue268;
                                    continue looprecoveredValue205;
                                 } else {
                                    java.lang.Object recoveredValue269 = ((java.util.Iterator)(recoveredValue262)).next();
                                    java.security.cert.X509Certificate recoveredValue270 = (java.security.cert.X509Certificate)((java.lang.Object)(recoveredValue269));
                                    java.security.cert.CertPathBuilderResult recoveredValue271 = this.spr_u250E__u2030_((com.spire.presentation.packages.sprz)(recoveredValue241), (java.security.cert.X509Certificate)(recoveredValue270), (com.spire.presentation.packages.sprfua)(recoveredValue157), (java.util.List)(recoveredValue160));
                                    java.security.cert.CertPathBuilderResult recoveredValue272 = recoveredValue271;
                                    java.security.cert.CertPathBuilderResult recoveredValue273 = (java.security.cert.CertPathBuilderResult)(recoveredValue272);
                                    java.util.Iterator recoveredValue274 = (java.util.Iterator)(recoveredValue262);
                                    recoveredValue263 = recoveredValue273;
                                    recoveredValue264 = recoveredValue274;
                                    continue looprecoveredValue265;
                                 }
                              }
                           }
                        } else {
                           tryExitrecoveredValue275: {
                     try {
                              java.security.Principal recoveredValue276 = recoveredValue247[recoveredValue252];
                              boolean recoveredValue277 = ((java.lang.Object)(recoveredValue276) instanceof javax.security.auth.x500.X500Principal);
                              if ((recoveredValue277 ? 1 : 0) == 0) {
                                 java.util.List recoveredValue278 = ((com.spire.presentation.packages.sprfua)(recoveredValue157)).spr_u25A5__u201D_();
                                 java.util.Collection recoveredValue279 = com.spire.presentation.packages.sprmqa.spr_u2579__u2019_((com.spire.presentation.packages.sprgma)(recoveredValue244), (java.util.List)(recoveredValue278));
                                 boolean recoveredValue280 = ((java.util.Set)(recoveredValue250)).addAll((java.util.Collection)(recoveredValue279));
                                 java.util.List recoveredValue281 = ((com.spire.presentation.packages.sprfua)(recoveredValue157)).getCertStores();
                                 java.util.Collection recoveredValue282 = com.spire.presentation.packages.sprmqa.spr_u2579__u2019_((com.spire.presentation.packages.sprgma)(recoveredValue244), (java.util.List)(recoveredValue281));
                                 boolean recoveredValue283 = ((java.util.Set)(recoveredValue250)).addAll((java.util.Collection)(recoveredValue282));
                                 
                                 break tryExitrecoveredValue275;
                              } else {
                                 java.security.Principal recoveredValue285 = recoveredValue247[recoveredValue252];
                                 javax.security.auth.x500.X500Principal recoveredValue286 = (javax.security.auth.x500.X500Principal)((java.lang.Object)(recoveredValue285));
                                 byte[] recoveredValue287 = ((javax.security.auth.x500.X500Principal)(recoveredValue286)).getEncoded();
                                 ((com.spire.presentation.packages.sprgma)(recoveredValue244)).setSubject((byte[])(recoveredValue287));
                                 java.util.List recoveredValue288 = ((com.spire.presentation.packages.sprfua)(recoveredValue157)).spr_u25A5__u201D_();
                                 java.util.Collection recoveredValue289 = com.spire.presentation.packages.sprmqa.spr_u2579__u2019_((com.spire.presentation.packages.sprgma)(recoveredValue244), (java.util.List)(recoveredValue288));
                                 boolean recoveredValue290 = ((java.util.Set)(recoveredValue250)).addAll((java.util.Collection)(recoveredValue289));
                                 java.util.List recoveredValue291 = ((com.spire.presentation.packages.sprfua)(recoveredValue157)).getCertStores();
                                 java.util.Collection recoveredValue292 = com.spire.presentation.packages.sprmqa.spr_u2579__u2019_((com.spire.presentation.packages.sprgma)(recoveredValue244), (java.util.List)(recoveredValue291));
                                 boolean recoveredValue293 = ((java.util.Set)(recoveredValue250)).addAll((java.util.Collection)(recoveredValue292));
                                 
                                 break tryExitrecoveredValue275;
                              }
                           } catch (com.spire.presentation.packages.sprakb recoveredValue295) {
                              com.spire.presentation.packages.sprmsb recoveredValue299 = new com.spire.presentation.packages.sprmsb((java.lang.String)((com.spire.presentation.packages.sprdfq.spr_u2156__u201C_((java.lang.String)((">d\f}\u0007rNz\u000bhNr\u000bc\u001ax\bx\rp\u001atNw\u0001cNp\u001ae\u001cx\fd\u001atNr\u000bc\u001ax\bx\rp\u001atNr\u000f\u007f\u0000~\u001a1\ftNb\u000bp\u001cr\u0006t\n?"))))), (java.lang.Throwable)(recoveredValue295));
                              throw recoveredValue299;
                           } catch (java.io.IOException recoveredValue300) {
                              com.spire.presentation.packages.sprmsb recoveredValue304 = new com.spire.presentation.packages.sprmsb((java.lang.String)((com.spire.presentation.packages.sprsnl.spr_u2156__u201C_((java.lang.String)((":E7J6PyA7G6@<\u0004\u0001\u0011i\u0014\tV0J:M)E5\n"))))), (java.lang.Throwable)(recoveredValue300));
                              throw recoveredValue304;
                           }
                           }
                           int recoveredValue305 = recoveredValue252 + (1);
                           int recoveredValue306 = (int)(recoveredValue305);
                           int recoveredValue307 = (int)(recoveredValue305);
                           recoveredValue252 = recoveredValue306;
                           recoveredValue253 = recoveredValue307;
                           continue looprecoveredValue254;
                        }
                     }
                  }
               }
            }
         }
      } else {
         boolean recoveredValue308 = ((java.lang.Object)(arg0) instanceof com.spire.presentation.packages.sprfua);
         if (!((recoveredValue308 ? 1 : 0) != 0)) {
            java.security.InvalidAlgorithmParameterException recoveredValue327 = new java.security.InvalidAlgorithmParameterException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprsnl.spr_u2156__u201C_((java.lang.String)(("\tE+E4A-A+WyI,W-\u0004;AyE7\u00040J*P8J:AyK?\u0004"))))))))).append((java.lang.String)((((java.lang.Class)((java.security.cert.PKIXBuilderParameters.class))).getName())))))).append((java.lang.String)((com.spire.presentation.packages.sprdfq.spr_u2156__u201C_((java.lang.String)(("N~\u001c1"))))))))).append((java.lang.String)((((java.lang.Class)((com.spire.presentation.packages.sprfua.class))).getName())))))).append((java.lang.String)((".")))))).toString())));
            throw recoveredValue327;
         }
         boolean recoveredValue328 = ((java.lang.Object)(arg0) instanceof com.spire.presentation.packages.sprfua);
         if ((recoveredValue328 ? 1 : 0) == 0) {
            java.security.cert.PKIXBuilderParameters recoveredValue329 = (java.security.cert.PKIXBuilderParameters)((java.lang.Object)(arg0));
            com.spire.presentation.packages.sprlsa recoveredValue330 = com.spire.presentation.packages.sprfua.spr_u21C7__u201D_((java.security.cert.PKIXParameters)(recoveredValue329));
            com.spire.presentation.packages.sprfua recoveredValue331 = (com.spire.presentation.packages.sprfua)((java.lang.Object)(recoveredValue330));
            com.spire.presentation.packages.sprfua recoveredValue332 = recoveredValue331;
            java.util.ArrayList recoveredValue334 = new java.util.ArrayList();
            java.util.ArrayList recoveredValue335 = recoveredValue334;
            com.spire.presentation.packages.sprb recoveredValue336 = ((com.spire.presentation.packages.sprfua)(recoveredValue332)).spr_u2515__u201D_();
            com.spire.presentation.packages.sprb recoveredValue337 = recoveredValue336;
            boolean recoveredValue338 = ((java.lang.Object)(recoveredValue336) instanceof com.spire.presentation.packages.sprkna);
            if (!((recoveredValue338 ? 1 : 0) != 0)) {
               java.security.cert.CertPathBuilderException recoveredValue358 = new java.security.cert.CertPathBuilderException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprsnl.spr_u2156__u201C_((java.lang.String)(("p8V>A-g6J*P+E0J-WyI,W-\u0004;AyE7\u00040J*P8J:AyK?\u0004"))))))))).append((java.lang.String)((((java.lang.Class)((com.spire.presentation.packages.sprkna.class))).getName())))))).append((java.lang.String)((com.spire.presentation.packages.sprdfq.spr_u2156__u201C_((java.lang.String)(("1\b~\u001c1"))))))))).append((java.lang.String)((((java.lang.Class)((((java.lang.Object)(this)).getClass()))).getName())))))).append((java.lang.String)((com.spire.presentation.packages.sprsnl.spr_u2156__u201C_((java.lang.String)(("\u0004:H8W*\n"))))))))).toString())));
               throw recoveredValue358;
            }
            java.util.Collection recoveredValue370;
            tryExitrecoveredValue359: {
      try {
               com.spire.presentation.packages.sprkna recoveredValue360 = (com.spire.presentation.packages.sprkna)((java.lang.Object)(recoveredValue337));
               java.util.List recoveredValue361 = ((com.spire.presentation.packages.sprfua)(recoveredValue332)).spr_u25A5__u201D_();
               java.util.Collection recoveredValue362 = com.spire.presentation.packages.sprmqa.spr_u2510__u201C_((com.spire.presentation.packages.sprkna)(recoveredValue360), (java.util.List)(recoveredValue361));
               java.util.Collection recoveredValue363 = recoveredValue362;
               recoveredValue370 = (java.util.Collection)(recoveredValue363);
               break tryExitrecoveredValue359;
            } catch (com.spire.presentation.packages.sprakb recoveredValue365) {
               com.spire.presentation.packages.sprmsb recoveredValue369 = new com.spire.presentation.packages.sprmsb((java.lang.String)((com.spire.presentation.packages.sprdfq.spr_u2156__u201C_((java.lang.String)(("T\u001cc\u0001cNw\u0007\u007f\nx\u0000vNe\u000fc\tt\u001a1\u000fe\u001ac\u0007s\u001be\u000b1\rt\u001ce\u0007w\u0007r\u000fe\u000b?"))))), (java.lang.Throwable)(recoveredValue365));
               throw recoveredValue369;
            }
            }
            boolean recoveredValue371 = ((java.util.Collection)(recoveredValue370)).isEmpty();
            if (!((recoveredValue371 ? 1 : 0) == 0)) {
               java.security.cert.CertPathBuilderException recoveredValue375 = new java.security.cert.CertPathBuilderException((java.lang.String)((com.spire.presentation.packages.sprsnl.spr_u2156__u201C_((java.lang.String)(("j6\u00048P-V0F,P<\u0004:A+P0B0G8P<\u0004?K,J=\u00044E-G1M7CyP8V>A-g6J-V8M7P*\n"))))));
               throw recoveredValue375;
            }
            java.lang.Object recoveredValue376 = null;
            java.util.Iterator recoveredValue377 = ((java.util.Collection)(recoveredValue370)).iterator();
            java.util.Iterator recoveredValue378 = recoveredValue377;
            java.security.cert.CertPathBuilderResult recoveredValue379 = (java.security.cert.CertPathBuilderResult)((java.security.cert.CertPathBuilderResult)(recoveredValue376));
            looprecoveredValue380: while (true) {
               boolean recoveredValue381 = ((java.util.Iterator)(recoveredValue378)).hasNext();
               if ((recoveredValue381 ? 1 : 0) == 0) {
                  if (recoveredValue379 != null) {
                     if (recoveredValue379 != null) {
                        return (java.security.cert.CertPathBuilderResult)(recoveredValue379);
                     } else {
                        java.lang.Exception recoveredValue382 = ((com.spire.presentation.packages.sprpqb)(this)).spr_u2031_;
                        if (!(recoveredValue382 != null)) {
                           java.security.cert.CertPathBuilderException recoveredValue386 = new java.security.cert.CertPathBuilderException((java.lang.String)((com.spire.presentation.packages.sprdfq.spr_u2156__u201C_((java.lang.String)(("D\u0000p\f}\u000b1\u001a~Nw\u0007\u007f\n1\rt\u001ce\u0007w\u0007r\u000fe\u000b1\ry\u000fx\u0000?"))))));
                           throw recoveredValue386;
                        }
                        return (java.security.cert.CertPathBuilderResult)(recoveredValue379);
                     }
                  } else {
                     java.lang.Exception recoveredValue387 = ((com.spire.presentation.packages.sprpqb)(this)).spr_u2031_;
                     if (!(recoveredValue387 == null)) {
                        com.spire.presentation.packages.sprmsb recoveredValue392 = new com.spire.presentation.packages.sprmsb((java.lang.String)((com.spire.presentation.packages.sprsnl.spr_u2156__u201C_((java.lang.String)(("\tK*W0F5AyG<V-M?M:E-AyG1E0JyG6Q5@yJ6PyF<\u0004/E5M=E-A=\n"))))), (java.lang.Throwable)((((com.spire.presentation.packages.sprpqb)(this)).spr_u2031_)));
                        throw recoveredValue392;
                     }
                     if (recoveredValue379 != null) {
                        return (java.security.cert.CertPathBuilderResult)(recoveredValue379);
                     } else {
                        java.lang.Exception recoveredValue393 = ((com.spire.presentation.packages.sprpqb)(this)).spr_u2031_;
                        if (!(recoveredValue393 != null)) {
                           java.security.cert.CertPathBuilderException recoveredValue397 = new java.security.cert.CertPathBuilderException((java.lang.String)((com.spire.presentation.packages.sprdfq.spr_u2156__u201C_((java.lang.String)(("D\u0000p\f}\u000b1\u001a~Nw\u0007\u007f\n1\rt\u001ce\u0007w\u0007r\u000fe\u000b1\ry\u000fx\u0000?"))))));
                           throw recoveredValue397;
                        }
                        return (java.security.cert.CertPathBuilderResult)(recoveredValue379);
                     }
                  }
               } else {
                  if (recoveredValue379 != null) {
                     if (recoveredValue379 != null) {
                        if (recoveredValue379 != null) {
                           return (java.security.cert.CertPathBuilderResult)(recoveredValue379);
                        } else {
                           java.lang.Exception recoveredValue398 = ((com.spire.presentation.packages.sprpqb)(this)).spr_u2031_;
                           if (!(recoveredValue398 != null)) {
                              java.security.cert.CertPathBuilderException recoveredValue402 = new java.security.cert.CertPathBuilderException((java.lang.String)((com.spire.presentation.packages.sprdfq.spr_u2156__u201C_((java.lang.String)(("D\u0000p\f}\u000b1\u001a~Nw\u0007\u007f\n1\rt\u001ce\u0007w\u0007r\u000fe\u000b1\ry\u000fx\u0000?"))))));
                              throw recoveredValue402;
                           }
                           return (java.security.cert.CertPathBuilderResult)(recoveredValue379);
                        }
                     } else {
                        java.lang.Exception recoveredValue403 = ((com.spire.presentation.packages.sprpqb)(this)).spr_u2031_;
                        if (!(recoveredValue403 == null)) {
                           com.spire.presentation.packages.sprmsb recoveredValue408 = new com.spire.presentation.packages.sprmsb((java.lang.String)((com.spire.presentation.packages.sprsnl.spr_u2156__u201C_((java.lang.String)(("\tK*W0F5AyG<V-M?M:E-AyG1E0JyG6Q5@yJ6PyF<\u0004/E5M=E-A=\n"))))), (java.lang.Throwable)((((com.spire.presentation.packages.sprpqb)(this)).spr_u2031_)));
                           throw recoveredValue408;
                        }
                        if (recoveredValue379 != null) {
                           return (java.security.cert.CertPathBuilderResult)(recoveredValue379);
                        } else {
                           java.lang.Exception recoveredValue409 = ((com.spire.presentation.packages.sprpqb)(this)).spr_u2031_;
                           if (!(recoveredValue409 != null)) {
                              java.security.cert.CertPathBuilderException recoveredValue413 = new java.security.cert.CertPathBuilderException((java.lang.String)((com.spire.presentation.packages.sprdfq.spr_u2156__u201C_((java.lang.String)(("D\u0000p\f}\u000b1\u001a~Nw\u0007\u007f\n1\rt\u001ce\u0007w\u0007r\u000fe\u000b1\ry\u000fx\u0000?"))))));
                              throw recoveredValue413;
                           }
                           return (java.security.cert.CertPathBuilderResult)(recoveredValue379);
                        }
                     }
                  } else {
                     java.lang.Object recoveredValue414 = ((java.util.Iterator)(recoveredValue378)).next();
                     com.spire.presentation.packages.sprz recoveredValue415 = (com.spire.presentation.packages.sprz)((java.lang.Object)(recoveredValue414));
                     com.spire.presentation.packages.sprz recoveredValue416 = recoveredValue415;
                     com.spire.presentation.packages.sprgma recoveredValue418 = new com.spire.presentation.packages.sprgma();
                     com.spire.presentation.packages.sprgma recoveredValue419 = recoveredValue418;
                     com.spire.presentation.packages.spraua recoveredValue420 = ((com.spire.presentation.packages.sprz)(recoveredValue416)).spr_u2022_();
                     java.security.Principal[] recoveredValue421 = ((com.spire.presentation.packages.spraua)(recoveredValue420)).spr_u2021__u201D_();
                     java.security.Principal[] recoveredValue422 = recoveredValue421;
                     java.util.HashSet recoveredValue424 = new java.util.HashSet();
                     java.util.HashSet recoveredValue425 = recoveredValue424;
                     int recoveredValue426 = 0;
                     int recoveredValue427 = (int)(recoveredValue426);
                     int recoveredValue428 = (int)(0);
                     looprecoveredValue429: while (true) {
                        int recoveredValue430 = recoveredValue422.length;
                        if (recoveredValue428 >= recoveredValue430) {
                           boolean recoveredValue431 = ((java.util.Set)(recoveredValue425)).isEmpty();
                           if (!((recoveredValue431 ? 1 : 0) == 0)) {
                              java.security.cert.CertPathBuilderException recoveredValue435 = new java.security.cert.CertPathBuilderException((java.lang.String)((com.spire.presentation.packages.sprdfq.spr_u2156__u201C_((java.lang.String)(("A\u001bs\u0002x\r1\u0005t\u00171\rt\u001ce\u0007w\u0007r\u000fe\u000b1\b~\u001c1\u000fe\u001ac\u0007s\u001be\u000b1\rt\u001ce\u0007w\u0007r\u000fe\u000b1\rp\u0000\u007f\u0001eNs\u000b1\b~\u001b\u007f\n?"))))));
                              throw recoveredValue435;
                           }
                           java.util.Iterator recoveredValue436 = ((java.util.Set)(recoveredValue425)).iterator();
                           java.util.Iterator recoveredValue437 = recoveredValue436;
                           java.security.cert.CertPathBuilderResult recoveredValue438 = (java.security.cert.CertPathBuilderResult)(recoveredValue379);
                           java.util.Iterator recoveredValue439 = (java.util.Iterator)(recoveredValue436);
                           looprecoveredValue440: while (true) {
                              boolean recoveredValue441 = ((java.util.Iterator)(recoveredValue439)).hasNext();
                              if ((recoveredValue441 ? 1 : 0) == 0) {
                                 java.security.cert.CertPathBuilderResult recoveredValue442 = (java.security.cert.CertPathBuilderResult)(recoveredValue438);
                                 recoveredValue379 = recoveredValue442;
                                 continue looprecoveredValue380;
                              } else {
                                 if (recoveredValue438 != null) {
                                    java.security.cert.CertPathBuilderResult recoveredValue443 = (java.security.cert.CertPathBuilderResult)(recoveredValue438);
                                    recoveredValue379 = recoveredValue443;
                                    continue looprecoveredValue380;
                                 } else {
                                    java.lang.Object recoveredValue444 = ((java.util.Iterator)(recoveredValue437)).next();
                                    java.security.cert.X509Certificate recoveredValue445 = (java.security.cert.X509Certificate)((java.lang.Object)(recoveredValue444));
                                    java.security.cert.CertPathBuilderResult recoveredValue446 = this.spr_u250E__u2030_((com.spire.presentation.packages.sprz)(recoveredValue416), (java.security.cert.X509Certificate)(recoveredValue445), (com.spire.presentation.packages.sprfua)(recoveredValue332), (java.util.List)(recoveredValue335));
                                    java.security.cert.CertPathBuilderResult recoveredValue447 = recoveredValue446;
                                    java.security.cert.CertPathBuilderResult recoveredValue448 = (java.security.cert.CertPathBuilderResult)(recoveredValue447);
                                    java.util.Iterator recoveredValue449 = (java.util.Iterator)(recoveredValue437);
                                    recoveredValue438 = recoveredValue448;
                                    recoveredValue439 = recoveredValue449;
                                    continue looprecoveredValue440;
                                 }
                              }
                           }
                        } else {
                           tryExitrecoveredValue450: {
                     try {
                              java.security.Principal recoveredValue451 = recoveredValue422[recoveredValue427];
                              boolean recoveredValue452 = ((java.lang.Object)(recoveredValue451) instanceof javax.security.auth.x500.X500Principal);
                              if ((recoveredValue452 ? 1 : 0) == 0) {
                                 java.util.List recoveredValue453 = ((com.spire.presentation.packages.sprfua)(recoveredValue332)).spr_u25A5__u201D_();
                                 java.util.Collection recoveredValue454 = com.spire.presentation.packages.sprmqa.spr_u2579__u2019_((com.spire.presentation.packages.sprgma)(recoveredValue419), (java.util.List)(recoveredValue453));
                                 boolean recoveredValue455 = ((java.util.Set)(recoveredValue425)).addAll((java.util.Collection)(recoveredValue454));
                                 java.util.List recoveredValue456 = ((com.spire.presentation.packages.sprfua)(recoveredValue332)).getCertStores();
                                 java.util.Collection recoveredValue457 = com.spire.presentation.packages.sprmqa.spr_u2579__u2019_((com.spire.presentation.packages.sprgma)(recoveredValue419), (java.util.List)(recoveredValue456));
                                 boolean recoveredValue458 = ((java.util.Set)(recoveredValue425)).addAll((java.util.Collection)(recoveredValue457));
                                 
                                 break tryExitrecoveredValue450;
                              } else {
                                 java.security.Principal recoveredValue460 = recoveredValue422[recoveredValue427];
                                 javax.security.auth.x500.X500Principal recoveredValue461 = (javax.security.auth.x500.X500Principal)((java.lang.Object)(recoveredValue460));
                                 byte[] recoveredValue462 = ((javax.security.auth.x500.X500Principal)(recoveredValue461)).getEncoded();
                                 ((com.spire.presentation.packages.sprgma)(recoveredValue419)).setSubject((byte[])(recoveredValue462));
                                 java.util.List recoveredValue463 = ((com.spire.presentation.packages.sprfua)(recoveredValue332)).spr_u25A5__u201D_();
                                 java.util.Collection recoveredValue464 = com.spire.presentation.packages.sprmqa.spr_u2579__u2019_((com.spire.presentation.packages.sprgma)(recoveredValue419), (java.util.List)(recoveredValue463));
                                 boolean recoveredValue465 = ((java.util.Set)(recoveredValue425)).addAll((java.util.Collection)(recoveredValue464));
                                 java.util.List recoveredValue466 = ((com.spire.presentation.packages.sprfua)(recoveredValue332)).getCertStores();
                                 java.util.Collection recoveredValue467 = com.spire.presentation.packages.sprmqa.spr_u2579__u2019_((com.spire.presentation.packages.sprgma)(recoveredValue419), (java.util.List)(recoveredValue466));
                                 boolean recoveredValue468 = ((java.util.Set)(recoveredValue425)).addAll((java.util.Collection)(recoveredValue467));
                                 
                                 break tryExitrecoveredValue450;
                              }
                           } catch (com.spire.presentation.packages.sprakb recoveredValue470) {
                              com.spire.presentation.packages.sprmsb recoveredValue474 = new com.spire.presentation.packages.sprmsb((java.lang.String)((com.spire.presentation.packages.sprdfq.spr_u2156__u201C_((java.lang.String)((">d\f}\u0007rNz\u000bhNr\u000bc\u001ax\bx\rp\u001atNw\u0001cNp\u001ae\u001cx\fd\u001atNr\u000bc\u001ax\bx\rp\u001atNr\u000f\u007f\u0000~\u001a1\ftNb\u000bp\u001cr\u0006t\n?"))))), (java.lang.Throwable)(recoveredValue470));
                              throw recoveredValue474;
                           } catch (java.io.IOException recoveredValue475) {
                              com.spire.presentation.packages.sprmsb recoveredValue479 = new com.spire.presentation.packages.sprmsb((java.lang.String)((com.spire.presentation.packages.sprsnl.spr_u2156__u201C_((java.lang.String)((":E7J6PyA7G6@<\u0004\u0001\u0011i\u0014\tV0J:M)E5\n"))))), (java.lang.Throwable)(recoveredValue475));
                              throw recoveredValue479;
                           }
                           }
                           int recoveredValue480 = recoveredValue427 + (1);
                           int recoveredValue481 = (int)(recoveredValue480);
                           int recoveredValue482 = (int)(recoveredValue480);
                           recoveredValue427 = recoveredValue481;
                           recoveredValue428 = recoveredValue482;
                           continue looprecoveredValue429;
                        }
                     }
                  }
               }
            }
         } else {
            com.spire.presentation.packages.sprfua recoveredValue483 = (com.spire.presentation.packages.sprfua)((java.lang.Object)(arg0));
            com.spire.presentation.packages.sprfua recoveredValue484 = recoveredValue483;
            java.util.ArrayList recoveredValue486 = new java.util.ArrayList();
            java.util.ArrayList recoveredValue487 = recoveredValue486;
            com.spire.presentation.packages.sprb recoveredValue488 = ((com.spire.presentation.packages.sprfua)(recoveredValue484)).spr_u2515__u201D_();
            com.spire.presentation.packages.sprb recoveredValue489 = recoveredValue488;
            boolean recoveredValue490 = ((java.lang.Object)(recoveredValue488) instanceof com.spire.presentation.packages.sprkna);
            if (!((recoveredValue490 ? 1 : 0) != 0)) {
               java.security.cert.CertPathBuilderException recoveredValue510 = new java.security.cert.CertPathBuilderException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprsnl.spr_u2156__u201C_((java.lang.String)(("p8V>A-g6J*P+E0J-WyI,W-\u0004;AyE7\u00040J*P8J:AyK?\u0004"))))))))).append((java.lang.String)((((java.lang.Class)((com.spire.presentation.packages.sprkna.class))).getName())))))).append((java.lang.String)((com.spire.presentation.packages.sprdfq.spr_u2156__u201C_((java.lang.String)(("1\b~\u001c1"))))))))).append((java.lang.String)((((java.lang.Class)((((java.lang.Object)(this)).getClass()))).getName())))))).append((java.lang.String)((com.spire.presentation.packages.sprsnl.spr_u2156__u201C_((java.lang.String)(("\u0004:H8W*\n"))))))))).toString())));
               throw recoveredValue510;
            }
            java.util.Collection recoveredValue522;
            tryExitrecoveredValue511: {
      try {
               com.spire.presentation.packages.sprkna recoveredValue512 = (com.spire.presentation.packages.sprkna)((java.lang.Object)(recoveredValue489));
               java.util.List recoveredValue513 = ((com.spire.presentation.packages.sprfua)(recoveredValue484)).spr_u25A5__u201D_();
               java.util.Collection recoveredValue514 = com.spire.presentation.packages.sprmqa.spr_u2510__u201C_((com.spire.presentation.packages.sprkna)(recoveredValue512), (java.util.List)(recoveredValue513));
               java.util.Collection recoveredValue515 = recoveredValue514;
               recoveredValue522 = (java.util.Collection)(recoveredValue515);
               break tryExitrecoveredValue511;
            } catch (com.spire.presentation.packages.sprakb recoveredValue517) {
               com.spire.presentation.packages.sprmsb recoveredValue521 = new com.spire.presentation.packages.sprmsb((java.lang.String)((com.spire.presentation.packages.sprdfq.spr_u2156__u201C_((java.lang.String)(("T\u001cc\u0001cNw\u0007\u007f\nx\u0000vNe\u000fc\tt\u001a1\u000fe\u001ac\u0007s\u001be\u000b1\rt\u001ce\u0007w\u0007r\u000fe\u000b?"))))), (java.lang.Throwable)(recoveredValue517));
               throw recoveredValue521;
            }
            }
            boolean recoveredValue523 = ((java.util.Collection)(recoveredValue522)).isEmpty();
            if (!((recoveredValue523 ? 1 : 0) == 0)) {
               java.security.cert.CertPathBuilderException recoveredValue527 = new java.security.cert.CertPathBuilderException((java.lang.String)((com.spire.presentation.packages.sprsnl.spr_u2156__u201C_((java.lang.String)(("j6\u00048P-V0F,P<\u0004:A+P0B0G8P<\u0004?K,J=\u00044E-G1M7CyP8V>A-g6J-V8M7P*\n"))))));
               throw recoveredValue527;
            }
            java.lang.Object recoveredValue528 = null;
            java.util.Iterator recoveredValue529 = ((java.util.Collection)(recoveredValue522)).iterator();
            java.util.Iterator recoveredValue530 = recoveredValue529;
            java.security.cert.CertPathBuilderResult recoveredValue531 = (java.security.cert.CertPathBuilderResult)((java.security.cert.CertPathBuilderResult)(recoveredValue528));
            looprecoveredValue532: while (true) {
               boolean recoveredValue533 = ((java.util.Iterator)(recoveredValue530)).hasNext();
               if ((recoveredValue533 ? 1 : 0) == 0) {
                  if (recoveredValue531 != null) {
                     if (recoveredValue531 != null) {
                        return (java.security.cert.CertPathBuilderResult)(recoveredValue531);
                     } else {
                        java.lang.Exception recoveredValue534 = ((com.spire.presentation.packages.sprpqb)(this)).spr_u2031_;
                        if (!(recoveredValue534 != null)) {
                           java.security.cert.CertPathBuilderException recoveredValue538 = new java.security.cert.CertPathBuilderException((java.lang.String)((com.spire.presentation.packages.sprdfq.spr_u2156__u201C_((java.lang.String)(("D\u0000p\f}\u000b1\u001a~Nw\u0007\u007f\n1\rt\u001ce\u0007w\u0007r\u000fe\u000b1\ry\u000fx\u0000?"))))));
                           throw recoveredValue538;
                        }
                        return (java.security.cert.CertPathBuilderResult)(recoveredValue531);
                     }
                  } else {
                     java.lang.Exception recoveredValue539 = ((com.spire.presentation.packages.sprpqb)(this)).spr_u2031_;
                     if (!(recoveredValue539 == null)) {
                        com.spire.presentation.packages.sprmsb recoveredValue544 = new com.spire.presentation.packages.sprmsb((java.lang.String)((com.spire.presentation.packages.sprsnl.spr_u2156__u201C_((java.lang.String)(("\tK*W0F5AyG<V-M?M:E-AyG1E0JyG6Q5@yJ6PyF<\u0004/E5M=E-A=\n"))))), (java.lang.Throwable)((((com.spire.presentation.packages.sprpqb)(this)).spr_u2031_)));
                        throw recoveredValue544;
                     }
                     if (recoveredValue531 != null) {
                        return (java.security.cert.CertPathBuilderResult)(recoveredValue531);
                     } else {
                        java.lang.Exception recoveredValue545 = ((com.spire.presentation.packages.sprpqb)(this)).spr_u2031_;
                        if (!(recoveredValue545 != null)) {
                           java.security.cert.CertPathBuilderException recoveredValue549 = new java.security.cert.CertPathBuilderException((java.lang.String)((com.spire.presentation.packages.sprdfq.spr_u2156__u201C_((java.lang.String)(("D\u0000p\f}\u000b1\u001a~Nw\u0007\u007f\n1\rt\u001ce\u0007w\u0007r\u000fe\u000b1\ry\u000fx\u0000?"))))));
                           throw recoveredValue549;
                        }
                        return (java.security.cert.CertPathBuilderResult)(recoveredValue531);
                     }
                  }
               } else {
                  if (recoveredValue531 != null) {
                     if (recoveredValue531 != null) {
                        if (recoveredValue531 != null) {
                           return (java.security.cert.CertPathBuilderResult)(recoveredValue531);
                        } else {
                           java.lang.Exception recoveredValue550 = ((com.spire.presentation.packages.sprpqb)(this)).spr_u2031_;
                           if (!(recoveredValue550 != null)) {
                              java.security.cert.CertPathBuilderException recoveredValue554 = new java.security.cert.CertPathBuilderException((java.lang.String)((com.spire.presentation.packages.sprdfq.spr_u2156__u201C_((java.lang.String)(("D\u0000p\f}\u000b1\u001a~Nw\u0007\u007f\n1\rt\u001ce\u0007w\u0007r\u000fe\u000b1\ry\u000fx\u0000?"))))));
                              throw recoveredValue554;
                           }
                           return (java.security.cert.CertPathBuilderResult)(recoveredValue531);
                        }
                     } else {
                        java.lang.Exception recoveredValue555 = ((com.spire.presentation.packages.sprpqb)(this)).spr_u2031_;
                        if (!(recoveredValue555 == null)) {
                           com.spire.presentation.packages.sprmsb recoveredValue560 = new com.spire.presentation.packages.sprmsb((java.lang.String)((com.spire.presentation.packages.sprsnl.spr_u2156__u201C_((java.lang.String)(("\tK*W0F5AyG<V-M?M:E-AyG1E0JyG6Q5@yJ6PyF<\u0004/E5M=E-A=\n"))))), (java.lang.Throwable)((((com.spire.presentation.packages.sprpqb)(this)).spr_u2031_)));
                           throw recoveredValue560;
                        }
                        if (recoveredValue531 != null) {
                           return (java.security.cert.CertPathBuilderResult)(recoveredValue531);
                        } else {
                           java.lang.Exception recoveredValue561 = ((com.spire.presentation.packages.sprpqb)(this)).spr_u2031_;
                           if (!(recoveredValue561 != null)) {
                              java.security.cert.CertPathBuilderException recoveredValue565 = new java.security.cert.CertPathBuilderException((java.lang.String)((com.spire.presentation.packages.sprdfq.spr_u2156__u201C_((java.lang.String)(("D\u0000p\f}\u000b1\u001a~Nw\u0007\u007f\n1\rt\u001ce\u0007w\u0007r\u000fe\u000b1\ry\u000fx\u0000?"))))));
                              throw recoveredValue565;
                           }
                           return (java.security.cert.CertPathBuilderResult)(recoveredValue531);
                        }
                     }
                  } else {
                     java.lang.Object recoveredValue566 = ((java.util.Iterator)(recoveredValue530)).next();
                     com.spire.presentation.packages.sprz recoveredValue567 = (com.spire.presentation.packages.sprz)((java.lang.Object)(recoveredValue566));
                     com.spire.presentation.packages.sprz recoveredValue568 = recoveredValue567;
                     com.spire.presentation.packages.sprgma recoveredValue570 = new com.spire.presentation.packages.sprgma();
                     com.spire.presentation.packages.sprgma recoveredValue571 = recoveredValue570;
                     com.spire.presentation.packages.spraua recoveredValue572 = ((com.spire.presentation.packages.sprz)(recoveredValue568)).spr_u2022_();
                     java.security.Principal[] recoveredValue573 = ((com.spire.presentation.packages.spraua)(recoveredValue572)).spr_u2021__u201D_();
                     java.security.Principal[] recoveredValue574 = recoveredValue573;
                     java.util.HashSet recoveredValue576 = new java.util.HashSet();
                     java.util.HashSet recoveredValue577 = recoveredValue576;
                     int recoveredValue578 = 0;
                     int recoveredValue579 = (int)(recoveredValue578);
                     int recoveredValue580 = (int)(0);
                     looprecoveredValue581: while (true) {
                        int recoveredValue582 = recoveredValue574.length;
                        if (recoveredValue580 >= recoveredValue582) {
                           boolean recoveredValue583 = ((java.util.Set)(recoveredValue577)).isEmpty();
                           if (!((recoveredValue583 ? 1 : 0) == 0)) {
                              java.security.cert.CertPathBuilderException recoveredValue587 = new java.security.cert.CertPathBuilderException((java.lang.String)((com.spire.presentation.packages.sprdfq.spr_u2156__u201C_((java.lang.String)(("A\u001bs\u0002x\r1\u0005t\u00171\rt\u001ce\u0007w\u0007r\u000fe\u000b1\b~\u001c1\u000fe\u001ac\u0007s\u001be\u000b1\rt\u001ce\u0007w\u0007r\u000fe\u000b1\rp\u0000\u007f\u0001eNs\u000b1\b~\u001b\u007f\n?"))))));
                              throw recoveredValue587;
                           }
                           java.util.Iterator recoveredValue588 = ((java.util.Set)(recoveredValue577)).iterator();
                           java.util.Iterator recoveredValue589 = recoveredValue588;
                           java.security.cert.CertPathBuilderResult recoveredValue590 = (java.security.cert.CertPathBuilderResult)(recoveredValue531);
                           java.util.Iterator recoveredValue591 = (java.util.Iterator)(recoveredValue588);
                           looprecoveredValue592: while (true) {
                              boolean recoveredValue593 = ((java.util.Iterator)(recoveredValue591)).hasNext();
                              if ((recoveredValue593 ? 1 : 0) == 0) {
                                 java.security.cert.CertPathBuilderResult recoveredValue594 = (java.security.cert.CertPathBuilderResult)(recoveredValue590);
                                 recoveredValue531 = recoveredValue594;
                                 continue looprecoveredValue532;
                              } else {
                                 if (recoveredValue590 != null) {
                                    java.security.cert.CertPathBuilderResult recoveredValue595 = (java.security.cert.CertPathBuilderResult)(recoveredValue590);
                                    recoveredValue531 = recoveredValue595;
                                    continue looprecoveredValue532;
                                 } else {
                                    java.lang.Object recoveredValue596 = ((java.util.Iterator)(recoveredValue589)).next();
                                    java.security.cert.X509Certificate recoveredValue597 = (java.security.cert.X509Certificate)((java.lang.Object)(recoveredValue596));
                                    java.security.cert.CertPathBuilderResult recoveredValue598 = this.spr_u250E__u2030_((com.spire.presentation.packages.sprz)(recoveredValue568), (java.security.cert.X509Certificate)(recoveredValue597), (com.spire.presentation.packages.sprfua)(recoveredValue484), (java.util.List)(recoveredValue487));
                                    java.security.cert.CertPathBuilderResult recoveredValue599 = recoveredValue598;
                                    java.security.cert.CertPathBuilderResult recoveredValue600 = (java.security.cert.CertPathBuilderResult)(recoveredValue599);
                                    java.util.Iterator recoveredValue601 = (java.util.Iterator)(recoveredValue589);
                                    recoveredValue590 = recoveredValue600;
                                    recoveredValue591 = recoveredValue601;
                                    continue looprecoveredValue592;
                                 }
                              }
                           }
                        } else {
                           tryExitrecoveredValue602: {
                     try {
                              java.security.Principal recoveredValue603 = recoveredValue574[recoveredValue579];
                              boolean recoveredValue604 = ((java.lang.Object)(recoveredValue603) instanceof javax.security.auth.x500.X500Principal);
                              if ((recoveredValue604 ? 1 : 0) == 0) {
                                 java.util.List recoveredValue605 = ((com.spire.presentation.packages.sprfua)(recoveredValue484)).spr_u25A5__u201D_();
                                 java.util.Collection recoveredValue606 = com.spire.presentation.packages.sprmqa.spr_u2579__u2019_((com.spire.presentation.packages.sprgma)(recoveredValue571), (java.util.List)(recoveredValue605));
                                 boolean recoveredValue607 = ((java.util.Set)(recoveredValue577)).addAll((java.util.Collection)(recoveredValue606));
                                 java.util.List recoveredValue608 = ((com.spire.presentation.packages.sprfua)(recoveredValue484)).getCertStores();
                                 java.util.Collection recoveredValue609 = com.spire.presentation.packages.sprmqa.spr_u2579__u2019_((com.spire.presentation.packages.sprgma)(recoveredValue571), (java.util.List)(recoveredValue608));
                                 boolean recoveredValue610 = ((java.util.Set)(recoveredValue577)).addAll((java.util.Collection)(recoveredValue609));
                                 
                                 break tryExitrecoveredValue602;
                              } else {
                                 java.security.Principal recoveredValue612 = recoveredValue574[recoveredValue579];
                                 javax.security.auth.x500.X500Principal recoveredValue613 = (javax.security.auth.x500.X500Principal)((java.lang.Object)(recoveredValue612));
                                 byte[] recoveredValue614 = ((javax.security.auth.x500.X500Principal)(recoveredValue613)).getEncoded();
                                 ((com.spire.presentation.packages.sprgma)(recoveredValue571)).setSubject((byte[])(recoveredValue614));
                                 java.util.List recoveredValue615 = ((com.spire.presentation.packages.sprfua)(recoveredValue484)).spr_u25A5__u201D_();
                                 java.util.Collection recoveredValue616 = com.spire.presentation.packages.sprmqa.spr_u2579__u2019_((com.spire.presentation.packages.sprgma)(recoveredValue571), (java.util.List)(recoveredValue615));
                                 boolean recoveredValue617 = ((java.util.Set)(recoveredValue577)).addAll((java.util.Collection)(recoveredValue616));
                                 java.util.List recoveredValue618 = ((com.spire.presentation.packages.sprfua)(recoveredValue484)).getCertStores();
                                 java.util.Collection recoveredValue619 = com.spire.presentation.packages.sprmqa.spr_u2579__u2019_((com.spire.presentation.packages.sprgma)(recoveredValue571), (java.util.List)(recoveredValue618));
                                 boolean recoveredValue620 = ((java.util.Set)(recoveredValue577)).addAll((java.util.Collection)(recoveredValue619));
                                 
                                 break tryExitrecoveredValue602;
                              }
                           } catch (com.spire.presentation.packages.sprakb recoveredValue622) {
                              com.spire.presentation.packages.sprmsb recoveredValue626 = new com.spire.presentation.packages.sprmsb((java.lang.String)((com.spire.presentation.packages.sprdfq.spr_u2156__u201C_((java.lang.String)((">d\f}\u0007rNz\u000bhNr\u000bc\u001ax\bx\rp\u001atNw\u0001cNp\u001ae\u001cx\fd\u001atNr\u000bc\u001ax\bx\rp\u001atNr\u000f\u007f\u0000~\u001a1\ftNb\u000bp\u001cr\u0006t\n?"))))), (java.lang.Throwable)(recoveredValue622));
                              throw recoveredValue626;
                           } catch (java.io.IOException recoveredValue627) {
                              com.spire.presentation.packages.sprmsb recoveredValue631 = new com.spire.presentation.packages.sprmsb((java.lang.String)((com.spire.presentation.packages.sprsnl.spr_u2156__u201C_((java.lang.String)((":E7J6PyA7G6@<\u0004\u0001\u0011i\u0014\tV0J:M)E5\n"))))), (java.lang.Throwable)(recoveredValue627));
                              throw recoveredValue631;
                           }
                           }
                           int recoveredValue632 = recoveredValue579 + (1);
                           int recoveredValue633 = (int)(recoveredValue632);
                           int recoveredValue634 = (int)(recoveredValue632);
                           recoveredValue579 = recoveredValue633;
                           recoveredValue580 = recoveredValue634;
                           continue looprecoveredValue581;
                        }
                     }
                  }
               }
            }
         }
      }
   }


   public sprpqb() {
      super();
      return;
   }

   private java.security.cert.CertPathBuilderResult spr_u250E__u2030_(com.spire.presentation.packages.sprz arg0, java.security.cert.X509Certificate arg1, com.spire.presentation.packages.sprfua arg2, java.util.List arg3) {
      boolean recoveredValue0 = ((java.util.List)(arg3)).contains((java.lang.Object)(arg1));
      if (!((recoveredValue0 ? 1 : 0) == 0)) {
         return (java.security.cert.CertPathBuilderResult)(null);
      }
      java.util.Set recoveredValue1 = ((com.spire.presentation.packages.sprfua)(arg2)).spr_u21A1__u201D_();
      boolean recoveredValue2 = ((java.util.Set)(recoveredValue1)).contains((java.lang.Object)(arg1));
      if (!((recoveredValue2 ? 1 : 0) == 0)) {
         return (java.security.cert.CertPathBuilderResult)(null);
      }
      int recoveredValue3 = ((com.spire.presentation.packages.sprfua)(arg2)).spr_u2582__u201D_();
      if (recoveredValue3 == -1) {
         boolean recoveredValue4 = ((java.util.List)(arg3)).add((java.lang.Object)(arg1));
         java.lang.Object recoveredValue5 = null;
         java.security.cert.CertificateFactory recoveredValue23;
         java.security.cert.CertPathValidator recoveredValue24;
         tryExitrecoveredValue6: {
   try {
            java.lang.String recoveredValue7 = "I@$^(";
            java.lang.String recoveredValue8 = com.spire.presentation.packages.sprdfq.spr_u2156__u201C_((java.lang.String)(recoveredValue7));
            java.lang.String recoveredValue9 = "BC";
            java.security.cert.CertificateFactory recoveredValue10 = java.security.cert.CertificateFactory.getInstance((java.lang.String)(recoveredValue8), (java.lang.String)(recoveredValue9));
            java.security.cert.CertificateFactory recoveredValue11 = recoveredValue10;
            java.lang.String recoveredValue12 = "v\u001fgj\u0016a\u0015";
            java.lang.String recoveredValue13 = com.spire.presentation.packages.sprsnl.spr_u2156__u201C_((java.lang.String)(recoveredValue12));
            java.lang.String recoveredValue14 = "BC";
            java.security.cert.CertPathValidator recoveredValue15 = java.security.cert.CertPathValidator.getInstance((java.lang.String)(recoveredValue13), (java.lang.String)(recoveredValue14));
            java.security.cert.CertPathValidator recoveredValue16 = recoveredValue15;
            recoveredValue23 = (java.security.cert.CertificateFactory)(recoveredValue11);
   recoveredValue24 = (java.security.cert.CertPathValidator)(recoveredValue16);
            break tryExitrecoveredValue6;
         } catch (java.lang.Exception recoveredValue18) {
            java.lang.RuntimeException recoveredValue22 = new java.lang.RuntimeException((java.lang.String)((com.spire.presentation.packages.sprdfq.spr_u2156__u201C_((java.lang.String)(("T\u0016r\u000ba\u001ax\u0001\u007fNr\u001ct\u000fe\u0007\u007f\t1\u001dd\u001ea\u0001c\u001a1\r}\u000fb\u001dt\u001d?"))))));
            throw recoveredValue22;
         }
         }
         java.security.cert.CertPath recoveredValue64;
         java.security.cert.PKIXCertPathValidatorResult recoveredValue65;
         java.security.cert.PKIXCertPathBuilderResult recoveredValue66;
         tryExitrecoveredValue25: {
   tryExitrecoveredValue26: {
   try {
            java.util.Set recoveredValue27 = ((com.spire.presentation.packages.sprfua)(arg2)).getTrustAnchors();
            java.lang.String recoveredValue28 = ((com.spire.presentation.packages.sprfua)(arg2)).getSigProvider();
            java.security.cert.TrustAnchor recoveredValue29 = com.spire.presentation.packages.sprmqa.spr_u2546__u201C_((java.security.cert.X509Certificate)(arg1), (java.util.Set)(recoveredValue27), (java.lang.String)(recoveredValue28));
            if (!(recoveredValue29 == null)) {
               java.security.cert.CertPath recoveredValue39;
               tryExitrecoveredValue30: {
         try {
                  java.security.cert.CertPath recoveredValue31 = ((java.security.cert.CertificateFactory)(recoveredValue23)).generateCertPath((java.util.List)(arg3));
                  java.security.cert.CertPath recoveredValue32 = recoveredValue31;
                  recoveredValue39 = (java.security.cert.CertPath)(recoveredValue32);
                  break tryExitrecoveredValue30;
               } catch (java.lang.Exception recoveredValue34) {
                  com.spire.presentation.packages.sprakb recoveredValue38 = new com.spire.presentation.packages.sprakb((java.lang.String)((com.spire.presentation.packages.sprsnl.spr_u2156__u201C_((java.lang.String)(("\u001aA+P0B0G8P0K7\u0004)E-LyG6Q5@yJ6PyF<\u0004:K7W-V,G-A=\u0004?V6IyG<V-M?M:E-AyH0W-\n"))))), (java.lang.Throwable)(recoveredValue34));
                  throw recoveredValue38;
               }
               }
               java.security.cert.PKIXCertPathValidatorResult recoveredValue50;
               tryExitrecoveredValue40: {
         try {
                  java.security.cert.CertPathValidatorResult recoveredValue41 = ((java.security.cert.CertPathValidator)(recoveredValue24)).validate((java.security.cert.CertPath)(recoveredValue39), (java.security.cert.CertPathParameters)(arg2));
                  java.security.cert.PKIXCertPathValidatorResult recoveredValue42 = (java.security.cert.PKIXCertPathValidatorResult)((java.lang.Object)(recoveredValue41));
                  java.security.cert.PKIXCertPathValidatorResult recoveredValue43 = recoveredValue42;
                  recoveredValue50 = (java.security.cert.PKIXCertPathValidatorResult)(recoveredValue43);
                  break tryExitrecoveredValue40;
               } catch (java.lang.Exception recoveredValue45) {
                  com.spire.presentation.packages.sprakb recoveredValue49 = new com.spire.presentation.packages.sprakb((java.lang.String)((com.spire.presentation.packages.sprdfq.spr_u2156__u201C_((java.lang.String)(("-t\u001ce\u0007w\u0007r\u000fe\u0007~\u00001\u001ep\u001ayNr\u0001d\u0002uN\u007f\u0001eNs\u000b1\u0018p\u0002x\np\u001at\n?"))))), (java.lang.Throwable)(recoveredValue45));
                  throw recoveredValue49;
               }
               }
               java.security.cert.PKIXCertPathBuilderResult recoveredValue55 = new java.security.cert.PKIXCertPathBuilderResult((java.security.cert.CertPath)(recoveredValue39), (java.security.cert.TrustAnchor)((((java.security.cert.PKIXCertPathValidatorResult)(recoveredValue50)).getTrustAnchor())), (java.security.cert.PolicyNode)((((java.security.cert.PKIXCertPathValidatorResult)(recoveredValue50)).getPolicyTree())), (java.security.PublicKey)((((java.security.cert.PKIXCertPathValidatorResult)(recoveredValue50)).getPublicKey())));
               recoveredValue64 = (java.security.cert.CertPath)(recoveredValue39);
   recoveredValue65 = (java.security.cert.PKIXCertPathValidatorResult)(recoveredValue50);
   recoveredValue66 = (java.security.cert.PKIXCertPathBuilderResult)(recoveredValue55);
               break tryExitrecoveredValue25;
            }
            
            break tryExitrecoveredValue26;
         } catch (com.spire.presentation.packages.sprakb recoveredValue58) {
            com.spire.presentation.packages.sprakb recoveredValue62 = new com.spire.presentation.packages.sprakb((java.lang.String)((com.spire.presentation.packages.sprdfq.spr_u2156__u201C_((java.lang.String)(("_\u00011\u0018p\u0002x\n1\rt\u001ce\u0007w\u0007r\u000fe\u0007~\u00001\u001ep\u001ayNr\u0001d\u0002uNs\u000b1\fd\u0007}\n?"))))), (java.lang.Throwable)(recoveredValue58));
            ((com.spire.presentation.packages.sprpqb)(this)).spr_u2031_ = recoveredValue62;
            if (recoveredValue5 != null) {
               return (java.security.cert.CertPathBuilderResult)((java.security.cert.CertPathBuilderResult)(recoveredValue5));
            } else {
               boolean recoveredValue63 = ((java.util.List)(arg3)).remove((java.lang.Object)(arg1));
               return (java.security.cert.CertPathBuilderResult)((java.security.cert.CertPathBuilderResult)(recoveredValue5));
            }
         }
         }
         java.security.cert.CertPathBuilderResult recoveredValue67 = (java.security.cert.CertPathBuilderResult)((java.security.cert.CertPathBuilderResult)(recoveredValue5));
         java.security.cert.CertPathBuilderResult recoveredValue119;
         java.lang.Object recoveredValue120;
         tryExitrecoveredValue68: {
   try {
            tryExitrecoveredValue69: {
      try {
               com.spire.presentation.packages.sprmqa.spr_u2507__u201C_((java.security.cert.X509Certificate)(arg1), (com.spire.presentation.packages.sprlsa)(arg2));
               
               break tryExitrecoveredValue69;
            } catch (java.security.cert.CertificateParsingException recoveredValue71) {
               com.spire.presentation.packages.sprakb recoveredValue75 = new com.spire.presentation.packages.sprakb((java.lang.String)((com.spire.presentation.packages.sprsnl.spr_u2156__u201C_((java.lang.String)(("j6\u00048@=M-M6J8Hy|w\u0011i\u001dyW-K+A*\u0004:E7\u0004;AyE=@<@yB+K4\u0004:A+P0B0G8P<\u00045K:E-M6J*\n"))))), (java.lang.Throwable)(recoveredValue71));
               throw recoveredValue75;
            }
            }
            java.util.HashSet recoveredValue77 = new java.util.HashSet();
            java.util.HashSet recoveredValue78 = recoveredValue77;
            tryExitrecoveredValue79: {
      try {
               java.util.Collection recoveredValue80 = com.spire.presentation.packages.sprmqa.spr_u2019__u201D_((java.security.cert.X509Certificate)(arg1), (com.spire.presentation.packages.sprfua)(arg2));
               boolean recoveredValue81 = ((java.util.Collection)(recoveredValue78)).addAll((java.util.Collection)(recoveredValue80));
               
               break tryExitrecoveredValue79;
            } catch (com.spire.presentation.packages.sprakb recoveredValue83) {
               com.spire.presentation.packages.sprakb recoveredValue87 = new com.spire.presentation.packages.sprakb((java.lang.String)((com.spire.presentation.packages.sprdfq.spr_u2156__u201C_((java.lang.String)(("R\u000f\u007f\u0000~\u001a1\bx\u0000uNx\u001db\u001bt\u001c1\rt\u001ce\u0007w\u0007r\u000fe\u000b1\b~\u001c1\rt\u001ce\u0007w\u0007r\u000fe\u000b1\u0007\u007fNr\u000bc\u001ax\bx\rp\u001ax\u0001\u007fNa\u000fe\u0006?"))))), (java.lang.Throwable)(recoveredValue83));
               throw recoveredValue87;
            }
            }
            boolean recoveredValue88 = ((java.util.Collection)(recoveredValue78)).isEmpty();
            if (!((recoveredValue88 ? 1 : 0) == 0)) {
               com.spire.presentation.packages.sprakb recoveredValue92 = new com.spire.presentation.packages.sprakb((java.lang.String)((com.spire.presentation.packages.sprsnl.spr_u2156__u201C_((java.lang.String)(("\u0017KyM*W,A+\u0004:A+P0B0G8P<\u0004?K+\u0004:A+P0B0G8P<\u00040JyG<V-M?M:E-M6JyT8P1\u0004?K,J=\n"))))));
               throw recoveredValue92;
            }
            java.util.Iterator recoveredValue93 = ((java.util.Collection)(recoveredValue78)).iterator();
            java.util.Iterator recoveredValue94 = recoveredValue93;
            java.security.cert.CertPathBuilderResult recoveredValue95 = (java.security.cert.CertPathBuilderResult)((java.security.cert.CertPathBuilderResult)(recoveredValue5));
            looprecoveredValue96: while (true) {
               java.util.Iterator recoveredValue97 = (java.util.Iterator)(recoveredValue94);
               looprecoveredValue98: while (true) {
                  boolean recoveredValue99 = ((java.util.Iterator)(recoveredValue97)).hasNext();
                  if ((recoveredValue99 ? 1 : 0) == 0) {
                     recoveredValue119 = (java.security.cert.CertPathBuilderResult)(recoveredValue95);
   recoveredValue120 = (java.lang.Object)(recoveredValue78);
                     break tryExitrecoveredValue68;
                  } else {
                     if (recoveredValue95 != null) {
                        recoveredValue119 = (java.security.cert.CertPathBuilderResult)(recoveredValue95);
   recoveredValue120 = (java.lang.Object)(recoveredValue78);
                        break tryExitrecoveredValue68;
                     } else {
                        java.lang.Object recoveredValue102 = ((java.util.Iterator)(recoveredValue94)).next();
                        java.security.cert.X509Certificate recoveredValue103 = (java.security.cert.X509Certificate)((java.lang.Object)(recoveredValue102));
                        java.security.cert.X509Certificate recoveredValue104 = recoveredValue103;
                        javax.security.auth.x500.X500Principal recoveredValue105 = ((java.security.cert.X509Certificate)(recoveredValue103)).getIssuerX500Principal();
                        javax.security.auth.x500.X500Principal recoveredValue106 = ((java.security.cert.X509Certificate)(recoveredValue104)).getSubjectX500Principal();
                        boolean recoveredValue107 = ((javax.security.auth.x500.X500Principal)(recoveredValue105)).equals((java.lang.Object)(recoveredValue106));
                        if ((recoveredValue107 ? 1 : 0) == 0) {
                           java.security.cert.CertPathBuilderResult recoveredValue108 = this.spr_u250E__u2030_((com.spire.presentation.packages.sprz)(arg0), (java.security.cert.X509Certificate)(recoveredValue104), (com.spire.presentation.packages.sprfua)(arg2), (java.util.List)(arg3));
                           java.security.cert.CertPathBuilderResult recoveredValue109 = recoveredValue108;
                           recoveredValue67 = (java.security.cert.CertPathBuilderResult)(recoveredValue109);
                           java.security.cert.CertPathBuilderResult recoveredValue110 = (java.security.cert.CertPathBuilderResult)(recoveredValue109);
                           recoveredValue95 = recoveredValue110;
                           continue looprecoveredValue96;
                        } else {
                           java.util.Iterator recoveredValue111 = (java.util.Iterator)(recoveredValue94);
                           recoveredValue97 = recoveredValue111;
                           continue looprecoveredValue98;
                        }
                     }
                  }
               }
            }
         } catch (com.spire.presentation.packages.sprakb recoveredValue112) {
            java.security.cert.CertPathBuilderResult recoveredValue113 = recoveredValue67;
            com.spire.presentation.packages.sprakb recoveredValue117 = new com.spire.presentation.packages.sprakb((java.lang.String)((com.spire.presentation.packages.sprdfq.spr_u2156__u201C_((java.lang.String)(("_\u00011\u0018p\u0002x\n1\rt\u001ce\u0007w\u0007r\u000fe\u0007~\u00001\u001ep\u001ayNr\u0001d\u0002uNs\u000b1\fd\u0007}\n?"))))), (java.lang.Throwable)(recoveredValue112));
            ((com.spire.presentation.packages.sprpqb)(this)).spr_u2031_ = recoveredValue117;
            recoveredValue119 = (java.security.cert.CertPathBuilderResult)(recoveredValue113);
   recoveredValue120 = (java.lang.Object)(recoveredValue112);
            break tryExitrecoveredValue68;
         }
         }
         joinrecoveredValue121: {
   if (recoveredValue119 != null) {
            
            break joinrecoveredValue121;
         } else {
            boolean recoveredValue123 = ((java.util.List)(arg3)).remove((java.lang.Object)(arg1));
            
            break joinrecoveredValue121;
         }
         }
         return (java.security.cert.CertPathBuilderResult)(recoveredValue119);
   
         }
         return (java.security.cert.CertPathBuilderResult)(recoveredValue66);
      } else {
         int recoveredValue125 = ((java.util.List)(arg3)).size();
         int recoveredValue126 = (recoveredValue125 - 1);
         int recoveredValue127 = ((com.spire.presentation.packages.sprfua)(arg2)).spr_u2582__u201D_();
         if (!(recoveredValue126 <= recoveredValue127)) {
            return (java.security.cert.CertPathBuilderResult)(null);
         }
         boolean recoveredValue128 = ((java.util.List)(arg3)).add((java.lang.Object)(arg1));
         java.lang.Object recoveredValue129 = null;
         java.security.cert.CertificateFactory recoveredValue147;
         java.security.cert.CertPathValidator recoveredValue148;
         tryExitrecoveredValue130: {
   try {
            java.lang.String recoveredValue131 = "I@$^(";
            java.lang.String recoveredValue132 = com.spire.presentation.packages.sprdfq.spr_u2156__u201C_((java.lang.String)(recoveredValue131));
            java.lang.String recoveredValue133 = "BC";
            java.security.cert.CertificateFactory recoveredValue134 = java.security.cert.CertificateFactory.getInstance((java.lang.String)(recoveredValue132), (java.lang.String)(recoveredValue133));
            java.security.cert.CertificateFactory recoveredValue135 = recoveredValue134;
            java.lang.String recoveredValue136 = "v\u001fgj\u0016a\u0015";
            java.lang.String recoveredValue137 = com.spire.presentation.packages.sprsnl.spr_u2156__u201C_((java.lang.String)(recoveredValue136));
            java.lang.String recoveredValue138 = "BC";
            java.security.cert.CertPathValidator recoveredValue139 = java.security.cert.CertPathValidator.getInstance((java.lang.String)(recoveredValue137), (java.lang.String)(recoveredValue138));
            java.security.cert.CertPathValidator recoveredValue140 = recoveredValue139;
            recoveredValue147 = (java.security.cert.CertificateFactory)(recoveredValue135);
   recoveredValue148 = (java.security.cert.CertPathValidator)(recoveredValue140);
            break tryExitrecoveredValue130;
         } catch (java.lang.Exception recoveredValue142) {
            java.lang.RuntimeException recoveredValue146 = new java.lang.RuntimeException((java.lang.String)((com.spire.presentation.packages.sprdfq.spr_u2156__u201C_((java.lang.String)(("T\u0016r\u000ba\u001ax\u0001\u007fNr\u001ct\u000fe\u0007\u007f\t1\u001dd\u001ea\u0001c\u001a1\r}\u000fb\u001dt\u001d?"))))));
            throw recoveredValue146;
         }
         }
         java.security.cert.CertPath recoveredValue188;
         java.security.cert.PKIXCertPathValidatorResult recoveredValue189;
         java.security.cert.PKIXCertPathBuilderResult recoveredValue190;
         tryExitrecoveredValue149: {
   tryExitrecoveredValue150: {
   try {
            java.util.Set recoveredValue151 = ((com.spire.presentation.packages.sprfua)(arg2)).getTrustAnchors();
            java.lang.String recoveredValue152 = ((com.spire.presentation.packages.sprfua)(arg2)).getSigProvider();
            java.security.cert.TrustAnchor recoveredValue153 = com.spire.presentation.packages.sprmqa.spr_u2546__u201C_((java.security.cert.X509Certificate)(arg1), (java.util.Set)(recoveredValue151), (java.lang.String)(recoveredValue152));
            if (!(recoveredValue153 == null)) {
               java.security.cert.CertPath recoveredValue163;
               tryExitrecoveredValue154: {
         try {
                  java.security.cert.CertPath recoveredValue155 = ((java.security.cert.CertificateFactory)(recoveredValue147)).generateCertPath((java.util.List)(arg3));
                  java.security.cert.CertPath recoveredValue156 = recoveredValue155;
                  recoveredValue163 = (java.security.cert.CertPath)(recoveredValue156);
                  break tryExitrecoveredValue154;
               } catch (java.lang.Exception recoveredValue158) {
                  com.spire.presentation.packages.sprakb recoveredValue162 = new com.spire.presentation.packages.sprakb((java.lang.String)((com.spire.presentation.packages.sprsnl.spr_u2156__u201C_((java.lang.String)(("\u001aA+P0B0G8P0K7\u0004)E-LyG6Q5@yJ6PyF<\u0004:K7W-V,G-A=\u0004?V6IyG<V-M?M:E-AyH0W-\n"))))), (java.lang.Throwable)(recoveredValue158));
                  throw recoveredValue162;
               }
               }
               java.security.cert.PKIXCertPathValidatorResult recoveredValue174;
               tryExitrecoveredValue164: {
         try {
                  java.security.cert.CertPathValidatorResult recoveredValue165 = ((java.security.cert.CertPathValidator)(recoveredValue148)).validate((java.security.cert.CertPath)(recoveredValue163), (java.security.cert.CertPathParameters)(arg2));
                  java.security.cert.PKIXCertPathValidatorResult recoveredValue166 = (java.security.cert.PKIXCertPathValidatorResult)((java.lang.Object)(recoveredValue165));
                  java.security.cert.PKIXCertPathValidatorResult recoveredValue167 = recoveredValue166;
                  recoveredValue174 = (java.security.cert.PKIXCertPathValidatorResult)(recoveredValue167);
                  break tryExitrecoveredValue164;
               } catch (java.lang.Exception recoveredValue169) {
                  com.spire.presentation.packages.sprakb recoveredValue173 = new com.spire.presentation.packages.sprakb((java.lang.String)((com.spire.presentation.packages.sprdfq.spr_u2156__u201C_((java.lang.String)(("-t\u001ce\u0007w\u0007r\u000fe\u0007~\u00001\u001ep\u001ayNr\u0001d\u0002uN\u007f\u0001eNs\u000b1\u0018p\u0002x\np\u001at\n?"))))), (java.lang.Throwable)(recoveredValue169));
                  throw recoveredValue173;
               }
               }
               java.security.cert.PKIXCertPathBuilderResult recoveredValue179 = new java.security.cert.PKIXCertPathBuilderResult((java.security.cert.CertPath)(recoveredValue163), (java.security.cert.TrustAnchor)((((java.security.cert.PKIXCertPathValidatorResult)(recoveredValue174)).getTrustAnchor())), (java.security.cert.PolicyNode)((((java.security.cert.PKIXCertPathValidatorResult)(recoveredValue174)).getPolicyTree())), (java.security.PublicKey)((((java.security.cert.PKIXCertPathValidatorResult)(recoveredValue174)).getPublicKey())));
               recoveredValue188 = (java.security.cert.CertPath)(recoveredValue163);
   recoveredValue189 = (java.security.cert.PKIXCertPathValidatorResult)(recoveredValue174);
   recoveredValue190 = (java.security.cert.PKIXCertPathBuilderResult)(recoveredValue179);
               break tryExitrecoveredValue149;
            }
            
            break tryExitrecoveredValue150;
         } catch (com.spire.presentation.packages.sprakb recoveredValue182) {
            com.spire.presentation.packages.sprakb recoveredValue186 = new com.spire.presentation.packages.sprakb((java.lang.String)((com.spire.presentation.packages.sprdfq.spr_u2156__u201C_((java.lang.String)(("_\u00011\u0018p\u0002x\n1\rt\u001ce\u0007w\u0007r\u000fe\u0007~\u00001\u001ep\u001ayNr\u0001d\u0002uNs\u000b1\fd\u0007}\n?"))))), (java.lang.Throwable)(recoveredValue182));
            ((com.spire.presentation.packages.sprpqb)(this)).spr_u2031_ = recoveredValue186;
            if (recoveredValue129 != null) {
               return (java.security.cert.CertPathBuilderResult)((java.security.cert.CertPathBuilderResult)(recoveredValue129));
            } else {
               boolean recoveredValue187 = ((java.util.List)(arg3)).remove((java.lang.Object)(arg1));
               return (java.security.cert.CertPathBuilderResult)((java.security.cert.CertPathBuilderResult)(recoveredValue129));
            }
         }
         }
         java.security.cert.CertPathBuilderResult recoveredValue191 = (java.security.cert.CertPathBuilderResult)((java.security.cert.CertPathBuilderResult)(recoveredValue129));
         java.security.cert.CertPathBuilderResult recoveredValue243;
         java.lang.Object recoveredValue244;
         tryExitrecoveredValue192: {
   try {
            tryExitrecoveredValue193: {
      try {
               com.spire.presentation.packages.sprmqa.spr_u2507__u201C_((java.security.cert.X509Certificate)(arg1), (com.spire.presentation.packages.sprlsa)(arg2));
               
               break tryExitrecoveredValue193;
            } catch (java.security.cert.CertificateParsingException recoveredValue195) {
               com.spire.presentation.packages.sprakb recoveredValue199 = new com.spire.presentation.packages.sprakb((java.lang.String)((com.spire.presentation.packages.sprsnl.spr_u2156__u201C_((java.lang.String)(("j6\u00048@=M-M6J8Hy|w\u0011i\u001dyW-K+A*\u0004:E7\u0004;AyE=@<@yB+K4\u0004:A+P0B0G8P<\u00045K:E-M6J*\n"))))), (java.lang.Throwable)(recoveredValue195));
               throw recoveredValue199;
            }
            }
            java.util.HashSet recoveredValue201 = new java.util.HashSet();
            java.util.HashSet recoveredValue202 = recoveredValue201;
            tryExitrecoveredValue203: {
      try {
               java.util.Collection recoveredValue204 = com.spire.presentation.packages.sprmqa.spr_u2019__u201D_((java.security.cert.X509Certificate)(arg1), (com.spire.presentation.packages.sprfua)(arg2));
               boolean recoveredValue205 = ((java.util.Collection)(recoveredValue202)).addAll((java.util.Collection)(recoveredValue204));
               
               break tryExitrecoveredValue203;
            } catch (com.spire.presentation.packages.sprakb recoveredValue207) {
               com.spire.presentation.packages.sprakb recoveredValue211 = new com.spire.presentation.packages.sprakb((java.lang.String)((com.spire.presentation.packages.sprdfq.spr_u2156__u201C_((java.lang.String)(("R\u000f\u007f\u0000~\u001a1\bx\u0000uNx\u001db\u001bt\u001c1\rt\u001ce\u0007w\u0007r\u000fe\u000b1\b~\u001c1\rt\u001ce\u0007w\u0007r\u000fe\u000b1\u0007\u007fNr\u000bc\u001ax\bx\rp\u001ax\u0001\u007fNa\u000fe\u0006?"))))), (java.lang.Throwable)(recoveredValue207));
               throw recoveredValue211;
            }
            }
            boolean recoveredValue212 = ((java.util.Collection)(recoveredValue202)).isEmpty();
            if (!((recoveredValue212 ? 1 : 0) == 0)) {
               com.spire.presentation.packages.sprakb recoveredValue216 = new com.spire.presentation.packages.sprakb((java.lang.String)((com.spire.presentation.packages.sprsnl.spr_u2156__u201C_((java.lang.String)(("\u0017KyM*W,A+\u0004:A+P0B0G8P<\u0004?K+\u0004:A+P0B0G8P<\u00040JyG<V-M?M:E-M6JyT8P1\u0004?K,J=\n"))))));
               throw recoveredValue216;
            }
            java.util.Iterator recoveredValue217 = ((java.util.Collection)(recoveredValue202)).iterator();
            java.util.Iterator recoveredValue218 = recoveredValue217;
            java.security.cert.CertPathBuilderResult recoveredValue219 = (java.security.cert.CertPathBuilderResult)((java.security.cert.CertPathBuilderResult)(recoveredValue129));
            looprecoveredValue220: while (true) {
               java.util.Iterator recoveredValue221 = (java.util.Iterator)(recoveredValue218);
               looprecoveredValue222: while (true) {
                  boolean recoveredValue223 = ((java.util.Iterator)(recoveredValue221)).hasNext();
                  if ((recoveredValue223 ? 1 : 0) == 0) {
                     recoveredValue243 = (java.security.cert.CertPathBuilderResult)(recoveredValue219);
   recoveredValue244 = (java.lang.Object)(recoveredValue202);
                     break tryExitrecoveredValue192;
                  } else {
                     if (recoveredValue219 != null) {
                        recoveredValue243 = (java.security.cert.CertPathBuilderResult)(recoveredValue219);
   recoveredValue244 = (java.lang.Object)(recoveredValue202);
                        break tryExitrecoveredValue192;
                     } else {
                        java.lang.Object recoveredValue226 = ((java.util.Iterator)(recoveredValue218)).next();
                        java.security.cert.X509Certificate recoveredValue227 = (java.security.cert.X509Certificate)((java.lang.Object)(recoveredValue226));
                        java.security.cert.X509Certificate recoveredValue228 = recoveredValue227;
                        javax.security.auth.x500.X500Principal recoveredValue229 = ((java.security.cert.X509Certificate)(recoveredValue227)).getIssuerX500Principal();
                        javax.security.auth.x500.X500Principal recoveredValue230 = ((java.security.cert.X509Certificate)(recoveredValue228)).getSubjectX500Principal();
                        boolean recoveredValue231 = ((javax.security.auth.x500.X500Principal)(recoveredValue229)).equals((java.lang.Object)(recoveredValue230));
                        if ((recoveredValue231 ? 1 : 0) == 0) {
                           java.security.cert.CertPathBuilderResult recoveredValue232 = this.spr_u250E__u2030_((com.spire.presentation.packages.sprz)(arg0), (java.security.cert.X509Certificate)(recoveredValue228), (com.spire.presentation.packages.sprfua)(arg2), (java.util.List)(arg3));
                           java.security.cert.CertPathBuilderResult recoveredValue233 = recoveredValue232;
                           recoveredValue191 = (java.security.cert.CertPathBuilderResult)(recoveredValue233);
                           java.security.cert.CertPathBuilderResult recoveredValue234 = (java.security.cert.CertPathBuilderResult)(recoveredValue233);
                           recoveredValue219 = recoveredValue234;
                           continue looprecoveredValue220;
                        } else {
                           java.util.Iterator recoveredValue235 = (java.util.Iterator)(recoveredValue218);
                           recoveredValue221 = recoveredValue235;
                           continue looprecoveredValue222;
                        }
                     }
                  }
               }
            }
         } catch (com.spire.presentation.packages.sprakb recoveredValue236) {
            java.security.cert.CertPathBuilderResult recoveredValue237 = recoveredValue191;
            com.spire.presentation.packages.sprakb recoveredValue241 = new com.spire.presentation.packages.sprakb((java.lang.String)((com.spire.presentation.packages.sprdfq.spr_u2156__u201C_((java.lang.String)(("_\u00011\u0018p\u0002x\n1\rt\u001ce\u0007w\u0007r\u000fe\u0007~\u00001\u001ep\u001ayNr\u0001d\u0002uNs\u000b1\fd\u0007}\n?"))))), (java.lang.Throwable)(recoveredValue236));
            ((com.spire.presentation.packages.sprpqb)(this)).spr_u2031_ = recoveredValue241;
            recoveredValue243 = (java.security.cert.CertPathBuilderResult)(recoveredValue237);
   recoveredValue244 = (java.lang.Object)(recoveredValue236);
            break tryExitrecoveredValue192;
         }
         }
         joinrecoveredValue245: {
   if (recoveredValue243 != null) {
            
            break joinrecoveredValue245;
         } else {
            boolean recoveredValue247 = ((java.util.List)(arg3)).remove((java.lang.Object)(arg1));
            
            break joinrecoveredValue245;
         }
         }
         return (java.security.cert.CertPathBuilderResult)(recoveredValue243);
   
         }
         return (java.security.cert.CertPathBuilderResult)(recoveredValue190);
      }
   }
}
