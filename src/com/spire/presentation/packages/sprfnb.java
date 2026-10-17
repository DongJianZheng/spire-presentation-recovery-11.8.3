package com.spire.presentation.packages;

import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import javax.crypto.BadPaddingException;
import javax.crypto.CipherSpi;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.ShortBufferException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEParameterSpec;
import javax.crypto.spec.RC2ParameterSpec;
import javax.crypto.spec.RC5ParameterSpec;
import javax.crypto.spec.SecretKeySpec;

public class sprfnb extends CipherSpi implements sprgb {
   private sprnjd spr_uFEFF__u2014_;
   private String spr_u00AC_;
   private Class[] spr_uFE3B_;
   private PBEParameterSpec spr_u203B_;
   private AlgorithmParameters spr_u00A7_;
   private sprqk spr_u2046_;
   private int spr_u2122_;

   @Override
   public int engineDoFinal(byte[] abyte, int i, int j, byte[] abyte1, int k) throws BadPaddingException {
      if (j != 0) {
         this.spr_u2046_.spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(abyte, i, j, abyte1, k);
      }

      this.spr_u2046_.spr_u2504_/* $VF was: spr┄ */();
      return j;
   }

   @Override
   public void engineInit(int arg0, java.security.Key arg1, java.security.spec.AlgorithmParameterSpec arg2, java.security.SecureRandom arg3) throws java.security.InvalidKeyException, java.security.InvalidAlgorithmParameterException {
      ((com.spire.presentation.packages.sprfnb)(this)).spr_u203B_ = null;
      ((com.spire.presentation.packages.sprfnb)(this)).spr_u00AC_ = null;
      ((com.spire.presentation.packages.sprfnb)(this)).spr_u00A7_ = null;
      boolean recoveredValue0 = ((java.lang.Object)(arg1) instanceof javax.crypto.SecretKey);
      if (!((recoveredValue0 ? 1 : 0) != 0)) {
         java.security.InvalidKeyException recoveredValue13 = new java.security.InvalidKeyException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprudda.spr_u2156__u201C_((java.lang.String)(("\u0016J$\u000f;@/\u000f<C:@/F)G0\u000f"))))))))).append((java.lang.String)((((java.security.Key)(arg1)).getAlgorithm())))))).append((java.lang.String)((com.spire.presentation.packages.sprlrc.spr_u2156__u201C_((java.lang.String)(("\u0013\"\\8\u0013?F%G-Q VlU#Al@5^!V8A%PlV\"A5C8Z#]b"))))))))).toString())));
         throw recoveredValue13;
      }
      boolean recoveredValue14 = ((java.lang.Object)(arg1) instanceof com.spire.presentation.packages.sprmpb);
      if ((recoveredValue14 ? 1 : 0) == 0) {
         if (arg2 != null) {
            boolean recoveredValue15 = ((java.lang.Object)(arg2) instanceof javax.crypto.spec.IvParameterSpec);
            if ((recoveredValue15 ? 1 : 0) == 0) {
               java.lang.IllegalArgumentException recoveredValue19 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprlrc.spr_u2156__u201C_((java.lang.String)(("9]']#D\"\u0013<R>R!V8V>\u00138J<Vb"))))));
               throw recoveredValue19;
            } else {
               com.spire.presentation.packages.sprnjd recoveredValue26 = new com.spire.presentation.packages.sprnjd((com.spire.presentation.packages.sprt)((new com.spire.presentation.packages.sprnld((byte[])((((java.security.Key)(arg1)).getEncoded()))))), (byte[])((((javax.crypto.spec.IvParameterSpec)(((javax.crypto.spec.IvParameterSpec)((java.lang.Object)(arg2))))).getIV())));
               com.spire.presentation.packages.sprnjd recoveredValue27 = recoveredValue26;
               com.spire.presentation.packages.sprnjd recoveredValue28 = (com.spire.presentation.packages.sprnjd)((java.lang.Object)(recoveredValue27));
               ((com.spire.presentation.packages.sprfnb)(this)).spr_uFEFF__u2014_ = recoveredValue28;
               int recoveredValue29 = ((com.spire.presentation.packages.sprfnb)(this)).spr_u2122_;
               if (recoveredValue29 == 0) {
                  switch ((int)(arg0)) {
                     case 1: case 3: {
                     com.spire.presentation.packages.sprfnb recoveredValue30 = (com.spire.presentation.packages.sprfnb)(this);
                     looprecoveredValue31: while (true) {
                        if (!(0 != 0)) {
                           com.spire.presentation.packages.sprqk recoveredValue32 = ((com.spire.presentation.packages.sprfnb)(recoveredValue30)).spr_u2046_;
                           ((com.spire.presentation.packages.sprqk)(recoveredValue32)).spr_u2510_((boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprt)(recoveredValue27));
                           return;
                        }
                        com.spire.presentation.packages.sprfnb recoveredValue33 = (com.spire.presentation.packages.sprfnb)(recoveredValue30);
                        recoveredValue30 = recoveredValue33;
                        continue looprecoveredValue31;
                     }
                     }
                     case 2: case 4: {
                     com.spire.presentation.packages.sprqk recoveredValue34 = ((com.spire.presentation.packages.sprfnb)(this)).spr_u2046_;
                     ((com.spire.presentation.packages.sprqk)(recoveredValue34)).spr_u2510_((boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprt)(recoveredValue27));
                     return;
                     }
                     default: {
                     java.io.PrintStream recoveredValue35 = java.lang.System.out;
                     java.lang.String recoveredValue36 = ")V)Xm";
                     java.lang.String recoveredValue37 = com.spire.presentation.packages.sprlrc.spr_u2156__u201C_((java.lang.String)(recoveredValue36));
                     ((java.io.PrintStream)(recoveredValue35)).println((java.lang.String)(recoveredValue37));
                     return;
                     }
                  }
               } else {
                  boolean recoveredValue38 = ((java.lang.Object)(recoveredValue27) instanceof com.spire.presentation.packages.sprnjd);
                  if ((recoveredValue38 ? 1 : 0) != 0) {
                     switch ((int)(arg0)) {
                        case 1: case 3: {
                        com.spire.presentation.packages.sprfnb recoveredValue39 = (com.spire.presentation.packages.sprfnb)(this);
                        looprecoveredValue40: while (true) {
                           if (!(0 != 0)) {
                              com.spire.presentation.packages.sprqk recoveredValue41 = ((com.spire.presentation.packages.sprfnb)(recoveredValue39)).spr_u2046_;
                              ((com.spire.presentation.packages.sprqk)(recoveredValue41)).spr_u2510_((boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprt)(recoveredValue27));
                              return;
                           }
                           com.spire.presentation.packages.sprfnb recoveredValue42 = (com.spire.presentation.packages.sprfnb)(recoveredValue39);
                           recoveredValue39 = recoveredValue42;
                           continue looprecoveredValue40;
                        }
                        }
                        case 2: case 4: {
                        com.spire.presentation.packages.sprqk recoveredValue43 = ((com.spire.presentation.packages.sprfnb)(this)).spr_u2046_;
                        ((com.spire.presentation.packages.sprqk)(recoveredValue43)).spr_u2510_((boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprt)(recoveredValue27));
                        return;
                        }
                        default: {
                        java.io.PrintStream recoveredValue44 = java.lang.System.out;
                        java.lang.String recoveredValue45 = ")V)Xm";
                        java.lang.String recoveredValue46 = com.spire.presentation.packages.sprlrc.spr_u2156__u201C_((java.lang.String)(recoveredValue45));
                        ((java.io.PrintStream)(recoveredValue44)).println((java.lang.String)(recoveredValue46));
                        return;
                        }
                     }
                  } else {
                     java.security.SecureRandom recoveredValue47 = arg3;
                     java.security.SecureRandom recoveredValue54;
                     joinrecoveredValue48: {
               if (arg3 != null) {
                        recoveredValue54 = (java.security.SecureRandom)(recoveredValue47);
                        break joinrecoveredValue48;
                     } else {
                        java.security.SecureRandom recoveredValue51 = new java.security.SecureRandom();
                        java.security.SecureRandom recoveredValue52 = recoveredValue51;
                        recoveredValue54 = (java.security.SecureRandom)(recoveredValue52);
                        break joinrecoveredValue48;
                     }
                     }
                     if (arg0 == 1) {
                        int recoveredValue55 = ((com.spire.presentation.packages.sprfnb)(this)).spr_u2122_;
                        byte[] recoveredValue56 = new byte[recoveredValue55];
                        byte[] recoveredValue57 = recoveredValue56;
                        ((java.security.SecureRandom)(recoveredValue54)).nextBytes((byte[])(recoveredValue57));
                        com.spire.presentation.packages.sprnjd recoveredValue59 = new com.spire.presentation.packages.sprnjd((com.spire.presentation.packages.sprt)(recoveredValue27), (byte[])(recoveredValue57));
                        com.spire.presentation.packages.sprnjd recoveredValue60 = recoveredValue59;
                        com.spire.presentation.packages.sprnjd recoveredValue61 = (com.spire.presentation.packages.sprnjd)((java.lang.Object)(recoveredValue59));
                        ((com.spire.presentation.packages.sprfnb)(this)).spr_uFEFF__u2014_ = recoveredValue61;
                        switch ((int)(arg0)) {
                           case 1: case 3: {
                           com.spire.presentation.packages.sprfnb recoveredValue62 = (com.spire.presentation.packages.sprfnb)(this);
                           looprecoveredValue63: while (true) {
                              if (!(0 != 0)) {
                                 com.spire.presentation.packages.sprqk recoveredValue64 = ((com.spire.presentation.packages.sprfnb)(recoveredValue62)).spr_u2046_;
                                 ((com.spire.presentation.packages.sprqk)(recoveredValue64)).spr_u2510_((boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprt)(recoveredValue60));
                                 return;
                              }
                              com.spire.presentation.packages.sprfnb recoveredValue65 = (com.spire.presentation.packages.sprfnb)(recoveredValue62);
                              recoveredValue62 = recoveredValue65;
                              continue looprecoveredValue63;
                           }
                           }
                           case 2: case 4: {
                           com.spire.presentation.packages.sprqk recoveredValue66 = ((com.spire.presentation.packages.sprfnb)(this)).spr_u2046_;
                           ((com.spire.presentation.packages.sprqk)(recoveredValue66)).spr_u2510_((boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprt)(recoveredValue60));
                           return;
                           }
                           default: {
                           java.io.PrintStream recoveredValue67 = java.lang.System.out;
                           java.lang.String recoveredValue68 = ")V)Xm";
                           java.lang.String recoveredValue69 = com.spire.presentation.packages.sprlrc.spr_u2156__u201C_((java.lang.String)(recoveredValue68));
                           ((java.io.PrintStream)(recoveredValue67)).println((java.lang.String)(recoveredValue69));
                           return;
                           }
                        }
                     } else {
                        if (arg0 != 3) {
                           java.security.InvalidAlgorithmParameterException recoveredValue73 = new java.security.InvalidAlgorithmParameterException((java.lang.String)((com.spire.presentation.packages.sprudda.spr_u2156__u201C_((java.lang.String)(("A2\u000f\u0014y}\\8[}X5J3\u000f2A8\u000f8W-J>[8K"))))));
                           throw recoveredValue73;
                        } else {
                           int recoveredValue74 = ((com.spire.presentation.packages.sprfnb)(this)).spr_u2122_;
                           byte[] recoveredValue75 = new byte[recoveredValue74];
                           byte[] recoveredValue76 = recoveredValue75;
                           ((java.security.SecureRandom)(recoveredValue54)).nextBytes((byte[])(recoveredValue76));
                           com.spire.presentation.packages.sprnjd recoveredValue78 = new com.spire.presentation.packages.sprnjd((com.spire.presentation.packages.sprt)(recoveredValue27), (byte[])(recoveredValue76));
                           com.spire.presentation.packages.sprnjd recoveredValue79 = recoveredValue78;
                           com.spire.presentation.packages.sprnjd recoveredValue80 = (com.spire.presentation.packages.sprnjd)((java.lang.Object)(recoveredValue78));
                           ((com.spire.presentation.packages.sprfnb)(this)).spr_uFEFF__u2014_ = recoveredValue80;
                           switch ((int)(arg0)) {
                              case 1: case 3: {
                              com.spire.presentation.packages.sprfnb recoveredValue81 = (com.spire.presentation.packages.sprfnb)(this);
                              looprecoveredValue82: while (true) {
                                 if (!(0 != 0)) {
                                    com.spire.presentation.packages.sprqk recoveredValue83 = ((com.spire.presentation.packages.sprfnb)(recoveredValue81)).spr_u2046_;
                                    ((com.spire.presentation.packages.sprqk)(recoveredValue83)).spr_u2510_((boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprt)(recoveredValue79));
                                    return;
                                 }
                                 com.spire.presentation.packages.sprfnb recoveredValue84 = (com.spire.presentation.packages.sprfnb)(recoveredValue81);
                                 recoveredValue81 = recoveredValue84;
                                 continue looprecoveredValue82;
                              }
                              }
                              case 2: case 4: {
                              com.spire.presentation.packages.sprqk recoveredValue85 = ((com.spire.presentation.packages.sprfnb)(this)).spr_u2046_;
                              ((com.spire.presentation.packages.sprqk)(recoveredValue85)).spr_u2510_((boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprt)(recoveredValue79));
                              return;
                              }
                              default: {
                              java.io.PrintStream recoveredValue86 = java.lang.System.out;
                              java.lang.String recoveredValue87 = ")V)Xm";
                              java.lang.String recoveredValue88 = com.spire.presentation.packages.sprlrc.spr_u2156__u201C_((java.lang.String)(recoveredValue87));
                              ((java.io.PrintStream)(recoveredValue86)).println((java.lang.String)(recoveredValue88));
                              return;
                              }
                           }
                        }
                     }
                  }
               }
            }
         } else {
            com.spire.presentation.packages.sprnld recoveredValue91 = new com.spire.presentation.packages.sprnld((byte[])((((java.security.Key)(arg1)).getEncoded())));
            com.spire.presentation.packages.sprnld recoveredValue92 = recoveredValue91;
            int recoveredValue93 = ((com.spire.presentation.packages.sprfnb)(this)).spr_u2122_;
            if (recoveredValue93 == 0) {
               switch ((int)(arg0)) {
                  case 1: case 3: {
                  com.spire.presentation.packages.sprfnb recoveredValue94 = (com.spire.presentation.packages.sprfnb)(this);
                  looprecoveredValue95: while (true) {
                     if (!(0 != 0)) {
                        com.spire.presentation.packages.sprqk recoveredValue96 = ((com.spire.presentation.packages.sprfnb)(recoveredValue94)).spr_u2046_;
                        ((com.spire.presentation.packages.sprqk)(recoveredValue96)).spr_u2510_((boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprt)(recoveredValue92));
                        return;
                     }
                     com.spire.presentation.packages.sprfnb recoveredValue97 = (com.spire.presentation.packages.sprfnb)(recoveredValue94);
                     recoveredValue94 = recoveredValue97;
                     continue looprecoveredValue95;
                  }
                  }
                  case 2: case 4: {
                  com.spire.presentation.packages.sprqk recoveredValue98 = ((com.spire.presentation.packages.sprfnb)(this)).spr_u2046_;
                  ((com.spire.presentation.packages.sprqk)(recoveredValue98)).spr_u2510_((boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprt)(recoveredValue92));
                  return;
                  }
                  default: {
                  java.io.PrintStream recoveredValue99 = java.lang.System.out;
                  java.lang.String recoveredValue100 = ")V)Xm";
                  java.lang.String recoveredValue101 = com.spire.presentation.packages.sprlrc.spr_u2156__u201C_((java.lang.String)(recoveredValue100));
                  ((java.io.PrintStream)(recoveredValue99)).println((java.lang.String)(recoveredValue101));
                  return;
                  }
               }
            } else {
               boolean recoveredValue102 = ((java.lang.Object)(recoveredValue92) instanceof com.spire.presentation.packages.sprnjd);
               if ((recoveredValue102 ? 1 : 0) != 0) {
                  switch ((int)(arg0)) {
                     case 1: case 3: {
                     com.spire.presentation.packages.sprfnb recoveredValue103 = (com.spire.presentation.packages.sprfnb)(this);
                     looprecoveredValue104: while (true) {
                        if (!(0 != 0)) {
                           com.spire.presentation.packages.sprqk recoveredValue105 = ((com.spire.presentation.packages.sprfnb)(recoveredValue103)).spr_u2046_;
                           ((com.spire.presentation.packages.sprqk)(recoveredValue105)).spr_u2510_((boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprt)(recoveredValue92));
                           return;
                        }
                        com.spire.presentation.packages.sprfnb recoveredValue106 = (com.spire.presentation.packages.sprfnb)(recoveredValue103);
                        recoveredValue103 = recoveredValue106;
                        continue looprecoveredValue104;
                     }
                     }
                     case 2: case 4: {
                     com.spire.presentation.packages.sprqk recoveredValue107 = ((com.spire.presentation.packages.sprfnb)(this)).spr_u2046_;
                     ((com.spire.presentation.packages.sprqk)(recoveredValue107)).spr_u2510_((boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprt)(recoveredValue92));
                     return;
                     }
                     default: {
                     java.io.PrintStream recoveredValue108 = java.lang.System.out;
                     java.lang.String recoveredValue109 = ")V)Xm";
                     java.lang.String recoveredValue110 = com.spire.presentation.packages.sprlrc.spr_u2156__u201C_((java.lang.String)(recoveredValue109));
                     ((java.io.PrintStream)(recoveredValue108)).println((java.lang.String)(recoveredValue110));
                     return;
                     }
                  }
               } else {
                  java.security.SecureRandom recoveredValue111 = arg3;
                  java.security.SecureRandom recoveredValue118;
                  joinrecoveredValue112: {
            if (arg3 != null) {
                     recoveredValue118 = (java.security.SecureRandom)(recoveredValue111);
                     break joinrecoveredValue112;
                  } else {
                     java.security.SecureRandom recoveredValue115 = new java.security.SecureRandom();
                     java.security.SecureRandom recoveredValue116 = recoveredValue115;
                     recoveredValue118 = (java.security.SecureRandom)(recoveredValue116);
                     break joinrecoveredValue112;
                  }
                  }
                  if (arg0 == 1) {
                     int recoveredValue119 = ((com.spire.presentation.packages.sprfnb)(this)).spr_u2122_;
                     byte[] recoveredValue120 = new byte[recoveredValue119];
                     byte[] recoveredValue121 = recoveredValue120;
                     ((java.security.SecureRandom)(recoveredValue118)).nextBytes((byte[])(recoveredValue121));
                     com.spire.presentation.packages.sprnjd recoveredValue123 = new com.spire.presentation.packages.sprnjd((com.spire.presentation.packages.sprt)(recoveredValue92), (byte[])(recoveredValue121));
                     com.spire.presentation.packages.sprnjd recoveredValue124 = recoveredValue123;
                     com.spire.presentation.packages.sprnjd recoveredValue125 = (com.spire.presentation.packages.sprnjd)((java.lang.Object)(recoveredValue123));
                     ((com.spire.presentation.packages.sprfnb)(this)).spr_uFEFF__u2014_ = recoveredValue125;
                     switch ((int)(arg0)) {
                        case 1: case 3: {
                        com.spire.presentation.packages.sprfnb recoveredValue126 = (com.spire.presentation.packages.sprfnb)(this);
                        looprecoveredValue127: while (true) {
                           if (!(0 != 0)) {
                              com.spire.presentation.packages.sprqk recoveredValue128 = ((com.spire.presentation.packages.sprfnb)(recoveredValue126)).spr_u2046_;
                              ((com.spire.presentation.packages.sprqk)(recoveredValue128)).spr_u2510_((boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprt)(recoveredValue124));
                              return;
                           }
                           com.spire.presentation.packages.sprfnb recoveredValue129 = (com.spire.presentation.packages.sprfnb)(recoveredValue126);
                           recoveredValue126 = recoveredValue129;
                           continue looprecoveredValue127;
                        }
                        }
                        case 2: case 4: {
                        com.spire.presentation.packages.sprqk recoveredValue130 = ((com.spire.presentation.packages.sprfnb)(this)).spr_u2046_;
                        ((com.spire.presentation.packages.sprqk)(recoveredValue130)).spr_u2510_((boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprt)(recoveredValue124));
                        return;
                        }
                        default: {
                        java.io.PrintStream recoveredValue131 = java.lang.System.out;
                        java.lang.String recoveredValue132 = ")V)Xm";
                        java.lang.String recoveredValue133 = com.spire.presentation.packages.sprlrc.spr_u2156__u201C_((java.lang.String)(recoveredValue132));
                        ((java.io.PrintStream)(recoveredValue131)).println((java.lang.String)(recoveredValue133));
                        return;
                        }
                     }
                  } else {
                     if (arg0 != 3) {
                        java.security.InvalidAlgorithmParameterException recoveredValue137 = new java.security.InvalidAlgorithmParameterException((java.lang.String)((com.spire.presentation.packages.sprudda.spr_u2156__u201C_((java.lang.String)(("A2\u000f\u0014y}\\8[}X5J3\u000f2A8\u000f8W-J>[8K"))))));
                        throw recoveredValue137;
                     } else {
                        int recoveredValue138 = ((com.spire.presentation.packages.sprfnb)(this)).spr_u2122_;
                        byte[] recoveredValue139 = new byte[recoveredValue138];
                        byte[] recoveredValue140 = recoveredValue139;
                        ((java.security.SecureRandom)(recoveredValue118)).nextBytes((byte[])(recoveredValue140));
                        com.spire.presentation.packages.sprnjd recoveredValue142 = new com.spire.presentation.packages.sprnjd((com.spire.presentation.packages.sprt)(recoveredValue92), (byte[])(recoveredValue140));
                        com.spire.presentation.packages.sprnjd recoveredValue143 = recoveredValue142;
                        com.spire.presentation.packages.sprnjd recoveredValue144 = (com.spire.presentation.packages.sprnjd)((java.lang.Object)(recoveredValue142));
                        ((com.spire.presentation.packages.sprfnb)(this)).spr_uFEFF__u2014_ = recoveredValue144;
                        switch ((int)(arg0)) {
                           case 1: case 3: {
                           com.spire.presentation.packages.sprfnb recoveredValue145 = (com.spire.presentation.packages.sprfnb)(this);
                           looprecoveredValue146: while (true) {
                              if (!(0 != 0)) {
                                 com.spire.presentation.packages.sprqk recoveredValue147 = ((com.spire.presentation.packages.sprfnb)(recoveredValue145)).spr_u2046_;
                                 ((com.spire.presentation.packages.sprqk)(recoveredValue147)).spr_u2510_((boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprt)(recoveredValue143));
                                 return;
                              }
                              com.spire.presentation.packages.sprfnb recoveredValue148 = (com.spire.presentation.packages.sprfnb)(recoveredValue145);
                              recoveredValue145 = recoveredValue148;
                              continue looprecoveredValue146;
                           }
                           }
                           case 2: case 4: {
                           com.spire.presentation.packages.sprqk recoveredValue149 = ((com.spire.presentation.packages.sprfnb)(this)).spr_u2046_;
                           ((com.spire.presentation.packages.sprqk)(recoveredValue149)).spr_u2510_((boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprt)(recoveredValue143));
                           return;
                           }
                           default: {
                           java.io.PrintStream recoveredValue150 = java.lang.System.out;
                           java.lang.String recoveredValue151 = ")V)Xm";
                           java.lang.String recoveredValue152 = com.spire.presentation.packages.sprlrc.spr_u2156__u201C_((java.lang.String)(recoveredValue151));
                           ((java.io.PrintStream)(recoveredValue150)).println((java.lang.String)(recoveredValue152));
                           return;
                           }
                        }
                     }
                  }
               }
            }
         }
      } else {
         com.spire.presentation.packages.sprmpb recoveredValue153 = (com.spire.presentation.packages.sprmpb)((java.lang.Object)(arg1));
         com.spire.presentation.packages.sprmpb recoveredValue154 = recoveredValue153;
         com.spire.presentation.packages.sprtzd recoveredValue155 = ((com.spire.presentation.packages.sprmpb)(recoveredValue153)).spr_u203C__u201C_();
         joinrecoveredValue156: {
   if (recoveredValue155 == null) {
            java.lang.String recoveredValue157 = ((com.spire.presentation.packages.sprmpb)(recoveredValue154)).getAlgorithm();
            ((com.spire.presentation.packages.sprfnb)(this)).spr_u00AC_ = recoveredValue157;
            
            break joinrecoveredValue156;
         } else {
            com.spire.presentation.packages.sprtzd recoveredValue159 = ((com.spire.presentation.packages.sprmpb)(recoveredValue154)).spr_u203C__u201C_();
            java.lang.String recoveredValue160 = ((com.spire.presentation.packages.sprtzd)(recoveredValue159)).spr_u2539__u2018_();
            ((com.spire.presentation.packages.sprfnb)(this)).spr_u00AC_ = recoveredValue160;
            
            break joinrecoveredValue156;
         }
         }
         com.spire.presentation.packages.sprt recoveredValue162 = ((com.spire.presentation.packages.sprmpb)(recoveredValue154)).spr_u2544__u2022_();
         if (recoveredValue162 == null) {
            boolean recoveredValue163 = ((java.lang.Object)(arg2) instanceof javax.crypto.spec.PBEParameterSpec);
            if ((recoveredValue163 ? 1 : 0) == 0) {
               java.security.InvalidAlgorithmParameterException recoveredValue167 = new java.security.InvalidAlgorithmParameterException((java.lang.String)((com.spire.presentation.packages.sprudda.spr_u2156__u201C_((java.lang.String)(("\rm\u0018\u000f/J,Z4]8\\}\u007f\u001fj}_<]<B8[8].\u000f)@}M8\u000f.J)\u0001"))))));
               throw recoveredValue167;
            } else {
               com.spire.presentation.packages.sprqk recoveredValue168 = ((com.spire.presentation.packages.sprfnb)(this)).spr_u2046_;
               java.lang.String recoveredValue169 = ((com.spire.presentation.packages.sprqk)(recoveredValue168)).spr_u2589_();
               com.spire.presentation.packages.sprt recoveredValue170 = com.spire.presentation.packages.sprvqb.spr_u06E9__u2022_((com.spire.presentation.packages.sprmpb)(recoveredValue154), (java.security.spec.AlgorithmParameterSpec)(arg2), (java.lang.String)(recoveredValue169));
               com.spire.presentation.packages.sprt recoveredValue171 = recoveredValue170;
               javax.crypto.spec.PBEParameterSpec recoveredValue172 = (javax.crypto.spec.PBEParameterSpec)((java.lang.Object)(arg2));
               ((com.spire.presentation.packages.sprfnb)(this)).spr_u203B_ = recoveredValue172;
               int recoveredValue173 = ((com.spire.presentation.packages.sprmpb)(recoveredValue154)).spr_u215C__u2031_();
               joinrecoveredValue174: {
         if (recoveredValue173 == 0) {
                  
                  break joinrecoveredValue174;
               } else {
                  com.spire.presentation.packages.sprnjd recoveredValue176 = (com.spire.presentation.packages.sprnjd)((java.lang.Object)(recoveredValue171));
                  ((com.spire.presentation.packages.sprfnb)(this)).spr_uFEFF__u2014_ = recoveredValue176;
                  
                  break joinrecoveredValue174;
               }
               }
               int recoveredValue178 = ((com.spire.presentation.packages.sprfnb)(this)).spr_u2122_;
               if (recoveredValue178 == 0) {
                  switch ((int)(arg0)) {
                     case 1: case 3: {
                     com.spire.presentation.packages.sprfnb recoveredValue179 = (com.spire.presentation.packages.sprfnb)(this);
                     looprecoveredValue180: while (true) {
                        if (!(0 != 0)) {
                           com.spire.presentation.packages.sprqk recoveredValue181 = ((com.spire.presentation.packages.sprfnb)(recoveredValue179)).spr_u2046_;
                           ((com.spire.presentation.packages.sprqk)(recoveredValue181)).spr_u2510_((boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprt)(recoveredValue171));
                           return;
                        }
                        com.spire.presentation.packages.sprfnb recoveredValue182 = (com.spire.presentation.packages.sprfnb)(recoveredValue179);
                        recoveredValue179 = recoveredValue182;
                        continue looprecoveredValue180;
                     }
                     }
                     case 2: case 4: {
                     com.spire.presentation.packages.sprqk recoveredValue183 = ((com.spire.presentation.packages.sprfnb)(this)).spr_u2046_;
                     ((com.spire.presentation.packages.sprqk)(recoveredValue183)).spr_u2510_((boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprt)(recoveredValue171));
                     return;
                     }
                     default: {
                     java.io.PrintStream recoveredValue184 = java.lang.System.out;
                     java.lang.String recoveredValue185 = ")V)Xm";
                     java.lang.String recoveredValue186 = com.spire.presentation.packages.sprlrc.spr_u2156__u201C_((java.lang.String)(recoveredValue185));
                     ((java.io.PrintStream)(recoveredValue184)).println((java.lang.String)(recoveredValue186));
                     return;
                     }
                  }
               } else {
                  boolean recoveredValue187 = ((java.lang.Object)(recoveredValue171) instanceof com.spire.presentation.packages.sprnjd);
                  if ((recoveredValue187 ? 1 : 0) != 0) {
                     switch ((int)(arg0)) {
                        case 1: case 3: {
                        com.spire.presentation.packages.sprfnb recoveredValue188 = (com.spire.presentation.packages.sprfnb)(this);
                        looprecoveredValue189: while (true) {
                           if (!(0 != 0)) {
                              com.spire.presentation.packages.sprqk recoveredValue190 = ((com.spire.presentation.packages.sprfnb)(recoveredValue188)).spr_u2046_;
                              ((com.spire.presentation.packages.sprqk)(recoveredValue190)).spr_u2510_((boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprt)(recoveredValue171));
                              return;
                           }
                           com.spire.presentation.packages.sprfnb recoveredValue191 = (com.spire.presentation.packages.sprfnb)(recoveredValue188);
                           recoveredValue188 = recoveredValue191;
                           continue looprecoveredValue189;
                        }
                        }
                        case 2: case 4: {
                        com.spire.presentation.packages.sprqk recoveredValue192 = ((com.spire.presentation.packages.sprfnb)(this)).spr_u2046_;
                        ((com.spire.presentation.packages.sprqk)(recoveredValue192)).spr_u2510_((boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprt)(recoveredValue171));
                        return;
                        }
                        default: {
                        java.io.PrintStream recoveredValue193 = java.lang.System.out;
                        java.lang.String recoveredValue194 = ")V)Xm";
                        java.lang.String recoveredValue195 = com.spire.presentation.packages.sprlrc.spr_u2156__u201C_((java.lang.String)(recoveredValue194));
                        ((java.io.PrintStream)(recoveredValue193)).println((java.lang.String)(recoveredValue195));
                        return;
                        }
                     }
                  } else {
                     java.security.SecureRandom recoveredValue196 = arg3;
                     java.security.SecureRandom recoveredValue203;
                     joinrecoveredValue197: {
               if (arg3 != null) {
                        recoveredValue203 = (java.security.SecureRandom)(recoveredValue196);
                        break joinrecoveredValue197;
                     } else {
                        java.security.SecureRandom recoveredValue200 = new java.security.SecureRandom();
                        java.security.SecureRandom recoveredValue201 = recoveredValue200;
                        recoveredValue203 = (java.security.SecureRandom)(recoveredValue201);
                        break joinrecoveredValue197;
                     }
                     }
                     if (arg0 == 1) {
                        int recoveredValue204 = ((com.spire.presentation.packages.sprfnb)(this)).spr_u2122_;
                        byte[] recoveredValue205 = new byte[recoveredValue204];
                        byte[] recoveredValue206 = recoveredValue205;
                        ((java.security.SecureRandom)(recoveredValue203)).nextBytes((byte[])(recoveredValue206));
                        com.spire.presentation.packages.sprnjd recoveredValue208 = new com.spire.presentation.packages.sprnjd((com.spire.presentation.packages.sprt)(recoveredValue171), (byte[])(recoveredValue206));
                        com.spire.presentation.packages.sprnjd recoveredValue209 = recoveredValue208;
                        com.spire.presentation.packages.sprnjd recoveredValue210 = (com.spire.presentation.packages.sprnjd)((java.lang.Object)(recoveredValue208));
                        ((com.spire.presentation.packages.sprfnb)(this)).spr_uFEFF__u2014_ = recoveredValue210;
                        switch ((int)(arg0)) {
                           case 1: case 3: {
                           com.spire.presentation.packages.sprfnb recoveredValue211 = (com.spire.presentation.packages.sprfnb)(this);
                           looprecoveredValue212: while (true) {
                              if (!(0 != 0)) {
                                 com.spire.presentation.packages.sprqk recoveredValue213 = ((com.spire.presentation.packages.sprfnb)(recoveredValue211)).spr_u2046_;
                                 ((com.spire.presentation.packages.sprqk)(recoveredValue213)).spr_u2510_((boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprt)(recoveredValue209));
                                 return;
                              }
                              com.spire.presentation.packages.sprfnb recoveredValue214 = (com.spire.presentation.packages.sprfnb)(recoveredValue211);
                              recoveredValue211 = recoveredValue214;
                              continue looprecoveredValue212;
                           }
                           }
                           case 2: case 4: {
                           com.spire.presentation.packages.sprqk recoveredValue215 = ((com.spire.presentation.packages.sprfnb)(this)).spr_u2046_;
                           ((com.spire.presentation.packages.sprqk)(recoveredValue215)).spr_u2510_((boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprt)(recoveredValue209));
                           return;
                           }
                           default: {
                           java.io.PrintStream recoveredValue216 = java.lang.System.out;
                           java.lang.String recoveredValue217 = ")V)Xm";
                           java.lang.String recoveredValue218 = com.spire.presentation.packages.sprlrc.spr_u2156__u201C_((java.lang.String)(recoveredValue217));
                           ((java.io.PrintStream)(recoveredValue216)).println((java.lang.String)(recoveredValue218));
                           return;
                           }
                        }
                     } else {
                        if (arg0 != 3) {
                           java.security.InvalidAlgorithmParameterException recoveredValue222 = new java.security.InvalidAlgorithmParameterException((java.lang.String)((com.spire.presentation.packages.sprudda.spr_u2156__u201C_((java.lang.String)(("A2\u000f\u0014y}\\8[}X5J3\u000f2A8\u000f8W-J>[8K"))))));
                           throw recoveredValue222;
                        } else {
                           int recoveredValue223 = ((com.spire.presentation.packages.sprfnb)(this)).spr_u2122_;
                           byte[] recoveredValue224 = new byte[recoveredValue223];
                           byte[] recoveredValue225 = recoveredValue224;
                           ((java.security.SecureRandom)(recoveredValue203)).nextBytes((byte[])(recoveredValue225));
                           com.spire.presentation.packages.sprnjd recoveredValue227 = new com.spire.presentation.packages.sprnjd((com.spire.presentation.packages.sprt)(recoveredValue171), (byte[])(recoveredValue225));
                           com.spire.presentation.packages.sprnjd recoveredValue228 = recoveredValue227;
                           com.spire.presentation.packages.sprnjd recoveredValue229 = (com.spire.presentation.packages.sprnjd)((java.lang.Object)(recoveredValue227));
                           ((com.spire.presentation.packages.sprfnb)(this)).spr_uFEFF__u2014_ = recoveredValue229;
                           switch ((int)(arg0)) {
                              case 1: case 3: {
                              com.spire.presentation.packages.sprfnb recoveredValue230 = (com.spire.presentation.packages.sprfnb)(this);
                              looprecoveredValue231: while (true) {
                                 if (!(0 != 0)) {
                                    com.spire.presentation.packages.sprqk recoveredValue232 = ((com.spire.presentation.packages.sprfnb)(recoveredValue230)).spr_u2046_;
                                    ((com.spire.presentation.packages.sprqk)(recoveredValue232)).spr_u2510_((boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprt)(recoveredValue228));
                                    return;
                                 }
                                 com.spire.presentation.packages.sprfnb recoveredValue233 = (com.spire.presentation.packages.sprfnb)(recoveredValue230);
                                 recoveredValue230 = recoveredValue233;
                                 continue looprecoveredValue231;
                              }
                              }
                              case 2: case 4: {
                              com.spire.presentation.packages.sprqk recoveredValue234 = ((com.spire.presentation.packages.sprfnb)(this)).spr_u2046_;
                              ((com.spire.presentation.packages.sprqk)(recoveredValue234)).spr_u2510_((boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprt)(recoveredValue228));
                              return;
                              }
                              default: {
                              java.io.PrintStream recoveredValue235 = java.lang.System.out;
                              java.lang.String recoveredValue236 = ")V)Xm";
                              java.lang.String recoveredValue237 = com.spire.presentation.packages.sprlrc.spr_u2156__u201C_((java.lang.String)(recoveredValue236));
                              ((java.io.PrintStream)(recoveredValue235)).println((java.lang.String)(recoveredValue237));
                              return;
                              }
                           }
                        }
                     }
                  }
               }
            }
         } else {
            com.spire.presentation.packages.sprt recoveredValue238 = ((com.spire.presentation.packages.sprmpb)(recoveredValue154)).spr_u2544__u2022_();
            com.spire.presentation.packages.sprt recoveredValue239 = recoveredValue238;
            javax.crypto.spec.PBEParameterSpec recoveredValue243 = new javax.crypto.spec.PBEParameterSpec((byte[])((((com.spire.presentation.packages.sprmpb)(recoveredValue154)).getSalt())), (int)((((com.spire.presentation.packages.sprmpb)(recoveredValue154)).getIterationCount())));
            ((com.spire.presentation.packages.sprfnb)(this)).spr_u203B_ = recoveredValue243;
            int recoveredValue244 = ((com.spire.presentation.packages.sprmpb)(recoveredValue154)).spr_u215C__u2031_();
            joinrecoveredValue245: {
      if (recoveredValue244 == 0) {
               
               break joinrecoveredValue245;
            } else {
               com.spire.presentation.packages.sprnjd recoveredValue247 = (com.spire.presentation.packages.sprnjd)((java.lang.Object)(recoveredValue239));
               ((com.spire.presentation.packages.sprfnb)(this)).spr_uFEFF__u2014_ = recoveredValue247;
               
               break joinrecoveredValue245;
            }
            }
            int recoveredValue249 = ((com.spire.presentation.packages.sprfnb)(this)).spr_u2122_;
            if (recoveredValue249 == 0) {
               switch ((int)(arg0)) {
                  case 1: case 3: {
                  com.spire.presentation.packages.sprfnb recoveredValue250 = (com.spire.presentation.packages.sprfnb)(this);
                  looprecoveredValue251: while (true) {
                     if (!(0 != 0)) {
                        com.spire.presentation.packages.sprqk recoveredValue252 = ((com.spire.presentation.packages.sprfnb)(recoveredValue250)).spr_u2046_;
                        ((com.spire.presentation.packages.sprqk)(recoveredValue252)).spr_u2510_((boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprt)(recoveredValue239));
                        return;
                     }
                     com.spire.presentation.packages.sprfnb recoveredValue253 = (com.spire.presentation.packages.sprfnb)(recoveredValue250);
                     recoveredValue250 = recoveredValue253;
                     continue looprecoveredValue251;
                  }
                  }
                  case 2: case 4: {
                  com.spire.presentation.packages.sprqk recoveredValue254 = ((com.spire.presentation.packages.sprfnb)(this)).spr_u2046_;
                  ((com.spire.presentation.packages.sprqk)(recoveredValue254)).spr_u2510_((boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprt)(recoveredValue239));
                  return;
                  }
                  default: {
                  java.io.PrintStream recoveredValue255 = java.lang.System.out;
                  java.lang.String recoveredValue256 = ")V)Xm";
                  java.lang.String recoveredValue257 = com.spire.presentation.packages.sprlrc.spr_u2156__u201C_((java.lang.String)(recoveredValue256));
                  ((java.io.PrintStream)(recoveredValue255)).println((java.lang.String)(recoveredValue257));
                  return;
                  }
               }
            } else {
               boolean recoveredValue258 = ((java.lang.Object)(recoveredValue239) instanceof com.spire.presentation.packages.sprnjd);
               if ((recoveredValue258 ? 1 : 0) != 0) {
                  switch ((int)(arg0)) {
                     case 1: case 3: {
                     com.spire.presentation.packages.sprfnb recoveredValue259 = (com.spire.presentation.packages.sprfnb)(this);
                     looprecoveredValue260: while (true) {
                        if (!(0 != 0)) {
                           com.spire.presentation.packages.sprqk recoveredValue261 = ((com.spire.presentation.packages.sprfnb)(recoveredValue259)).spr_u2046_;
                           ((com.spire.presentation.packages.sprqk)(recoveredValue261)).spr_u2510_((boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprt)(recoveredValue239));
                           return;
                        }
                        com.spire.presentation.packages.sprfnb recoveredValue262 = (com.spire.presentation.packages.sprfnb)(recoveredValue259);
                        recoveredValue259 = recoveredValue262;
                        continue looprecoveredValue260;
                     }
                     }
                     case 2: case 4: {
                     com.spire.presentation.packages.sprqk recoveredValue263 = ((com.spire.presentation.packages.sprfnb)(this)).spr_u2046_;
                     ((com.spire.presentation.packages.sprqk)(recoveredValue263)).spr_u2510_((boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprt)(recoveredValue239));
                     return;
                     }
                     default: {
                     java.io.PrintStream recoveredValue264 = java.lang.System.out;
                     java.lang.String recoveredValue265 = ")V)Xm";
                     java.lang.String recoveredValue266 = com.spire.presentation.packages.sprlrc.spr_u2156__u201C_((java.lang.String)(recoveredValue265));
                     ((java.io.PrintStream)(recoveredValue264)).println((java.lang.String)(recoveredValue266));
                     return;
                     }
                  }
               } else {
                  java.security.SecureRandom recoveredValue267 = arg3;
                  java.security.SecureRandom recoveredValue274;
                  joinrecoveredValue268: {
            if (arg3 != null) {
                     recoveredValue274 = (java.security.SecureRandom)(recoveredValue267);
                     break joinrecoveredValue268;
                  } else {
                     java.security.SecureRandom recoveredValue271 = new java.security.SecureRandom();
                     java.security.SecureRandom recoveredValue272 = recoveredValue271;
                     recoveredValue274 = (java.security.SecureRandom)(recoveredValue272);
                     break joinrecoveredValue268;
                  }
                  }
                  if (arg0 == 1) {
                     int recoveredValue275 = ((com.spire.presentation.packages.sprfnb)(this)).spr_u2122_;
                     byte[] recoveredValue276 = new byte[recoveredValue275];
                     byte[] recoveredValue277 = recoveredValue276;
                     ((java.security.SecureRandom)(recoveredValue274)).nextBytes((byte[])(recoveredValue277));
                     com.spire.presentation.packages.sprnjd recoveredValue279 = new com.spire.presentation.packages.sprnjd((com.spire.presentation.packages.sprt)(recoveredValue239), (byte[])(recoveredValue277));
                     com.spire.presentation.packages.sprnjd recoveredValue280 = recoveredValue279;
                     com.spire.presentation.packages.sprnjd recoveredValue281 = (com.spire.presentation.packages.sprnjd)((java.lang.Object)(recoveredValue279));
                     ((com.spire.presentation.packages.sprfnb)(this)).spr_uFEFF__u2014_ = recoveredValue281;
                     switch ((int)(arg0)) {
                        case 1: case 3: {
                        com.spire.presentation.packages.sprfnb recoveredValue282 = (com.spire.presentation.packages.sprfnb)(this);
                        looprecoveredValue283: while (true) {
                           if (!(0 != 0)) {
                              com.spire.presentation.packages.sprqk recoveredValue284 = ((com.spire.presentation.packages.sprfnb)(recoveredValue282)).spr_u2046_;
                              ((com.spire.presentation.packages.sprqk)(recoveredValue284)).spr_u2510_((boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprt)(recoveredValue280));
                              return;
                           }
                           com.spire.presentation.packages.sprfnb recoveredValue285 = (com.spire.presentation.packages.sprfnb)(recoveredValue282);
                           recoveredValue282 = recoveredValue285;
                           continue looprecoveredValue283;
                        }
                        }
                        case 2: case 4: {
                        com.spire.presentation.packages.sprqk recoveredValue286 = ((com.spire.presentation.packages.sprfnb)(this)).spr_u2046_;
                        ((com.spire.presentation.packages.sprqk)(recoveredValue286)).spr_u2510_((boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprt)(recoveredValue280));
                        return;
                        }
                        default: {
                        java.io.PrintStream recoveredValue287 = java.lang.System.out;
                        java.lang.String recoveredValue288 = ")V)Xm";
                        java.lang.String recoveredValue289 = com.spire.presentation.packages.sprlrc.spr_u2156__u201C_((java.lang.String)(recoveredValue288));
                        ((java.io.PrintStream)(recoveredValue287)).println((java.lang.String)(recoveredValue289));
                        return;
                        }
                     }
                  } else {
                     if (arg0 != 3) {
                        java.security.InvalidAlgorithmParameterException recoveredValue293 = new java.security.InvalidAlgorithmParameterException((java.lang.String)((com.spire.presentation.packages.sprudda.spr_u2156__u201C_((java.lang.String)(("A2\u000f\u0014y}\\8[}X5J3\u000f2A8\u000f8W-J>[8K"))))));
                        throw recoveredValue293;
                     } else {
                        int recoveredValue294 = ((com.spire.presentation.packages.sprfnb)(this)).spr_u2122_;
                        byte[] recoveredValue295 = new byte[recoveredValue294];
                        byte[] recoveredValue296 = recoveredValue295;
                        ((java.security.SecureRandom)(recoveredValue274)).nextBytes((byte[])(recoveredValue296));
                        com.spire.presentation.packages.sprnjd recoveredValue298 = new com.spire.presentation.packages.sprnjd((com.spire.presentation.packages.sprt)(recoveredValue239), (byte[])(recoveredValue296));
                        com.spire.presentation.packages.sprnjd recoveredValue299 = recoveredValue298;
                        com.spire.presentation.packages.sprnjd recoveredValue300 = (com.spire.presentation.packages.sprnjd)((java.lang.Object)(recoveredValue298));
                        ((com.spire.presentation.packages.sprfnb)(this)).spr_uFEFF__u2014_ = recoveredValue300;
                        switch ((int)(arg0)) {
                           case 1: case 3: {
                           com.spire.presentation.packages.sprfnb recoveredValue301 = (com.spire.presentation.packages.sprfnb)(this);
                           looprecoveredValue302: while (true) {
                              if (!(0 != 0)) {
                                 com.spire.presentation.packages.sprqk recoveredValue303 = ((com.spire.presentation.packages.sprfnb)(recoveredValue301)).spr_u2046_;
                                 ((com.spire.presentation.packages.sprqk)(recoveredValue303)).spr_u2510_((boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprt)(recoveredValue299));
                                 return;
                              }
                              com.spire.presentation.packages.sprfnb recoveredValue304 = (com.spire.presentation.packages.sprfnb)(recoveredValue301);
                              recoveredValue301 = recoveredValue304;
                              continue looprecoveredValue302;
                           }
                           }
                           case 2: case 4: {
                           com.spire.presentation.packages.sprqk recoveredValue305 = ((com.spire.presentation.packages.sprfnb)(this)).spr_u2046_;
                           ((com.spire.presentation.packages.sprqk)(recoveredValue305)).spr_u2510_((boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprt)(recoveredValue299));
                           return;
                           }
                           default: {
                           java.io.PrintStream recoveredValue306 = java.lang.System.out;
                           java.lang.String recoveredValue307 = ")V)Xm";
                           java.lang.String recoveredValue308 = com.spire.presentation.packages.sprlrc.spr_u2156__u201C_((java.lang.String)(recoveredValue307));
                           ((java.io.PrintStream)(recoveredValue306)).println((java.lang.String)(recoveredValue308));
                           return;
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   @Override
   public int engineGetKeySize(Key key) {
      return key.getEncoded().length * 8;
   }

   @Override
   public void engineInit(int i, Key key, AlgorithmParameters algorithmparameters, SecureRandom securerandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
      AlgorithmParameterSpec algorithmparameterspec = null;
      if (algorithmparameters != null) {
         int j;
         int k = j = 0;

         while (true) {
            if (k != this.spr_uFE3B_.length) {
               try {
                  algorithmparameterspec = algorithmparameters.getParameterSpec(this.spr_uFE3B_[j]);
               } catch (Exception exception) {
                  k = ++j;
                  continue;
               }

               break;
            }

            break;
         }

         if (algorithmparameterspec == null) {
            throw new InvalidAlgorithmParameterException(
               new StringBuilder()
                  .insert(0, sprudda.spr_u2156__u201C_/* $VF was: spr⅖“ */("L<Az[}G<A9C8\u000f-N/N0J)J/\u000f"))
                  .append(algorithmparameters.toString())
                  .toString()
            );
         }
      }

      this.engineInit(i, key, algorithmparameterspec, securerandom);
      this.spr_u00A7_ = algorithmparameters;
   }

   @Override
   public int engineUpdate(byte[] abyte, int i, int j, byte[] abyte1, int k) throws ShortBufferException {
      try {
         this.spr_u2046_.spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(abyte, i, j, abyte1, k);
         return j;
      } catch (sprjkd sprjkd) {
         throw new ShortBufferException(sprjkd.getMessage());
      }
   }

   @Override
   public int engineGetOutputSize(int i) {
      return i;
   }

   @Override
   public void engineSetPadding(String s) throws NoSuchPaddingException {
      if (!s.equalsIgnoreCase(sprlrc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002\\\u001cR(W%]+"))) {
         throw new NoSuchPaddingException(
            new StringBuilder()
               .insert(0, sprudda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\rN9K4A:\u000f"))
               .append(s)
               .append(sprlrc.spr_u2156__u201C_/* $VF was: spr⅖“ */("lF\"X\"\\;]b"))
               .toString()
         );
      }
   }

   @Override
   public AlgorithmParameters engineGetParameters() {
      if (this.spr_u00A7_ == null && this.spr_u203B_ != null) {
         try {
            AlgorithmParameters algorithmparameters;
            (algorithmparameters = AlgorithmParameters.getInstance(this.spr_u00AC_, "BC")).init(this.spr_u203B_);
            return algorithmparameters;
         } catch (Exception exception) {
            return null;
         }
      } else {
         return this.spr_u00A7_;
      }
   }

   

   @Override
   public byte[] engineWrap(Key key) throws IllegalBlockSizeException, InvalidKeyException {
      byte[] abyte;
      if ((abyte = key.getEncoded()) == null) {
         throw new InvalidKeyException(sprudda.spr_u2156__u201C_/* $VF was: spr⅖“ */("l<A3@)\u000f*]<_}D8Vq\u000f3Z1C}J3L2K4A:\u0001"));
      }

      try {
         return this.engineDoFinal(abyte, 0, abyte.length);
      } catch (BadPaddingException badpaddingexception) {
         throw new IllegalBlockSizeException(badpaddingexception.getMessage());
      }
   }

   @Override
   public void engineSetMode(String s) {
      if (!s.equalsIgnoreCase(sprlrc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\tp\u000e"))) {
         throw new IllegalArgumentException(new StringBuilder().insert(0, sprudda.spr_u2156__u201C_/* $VF was: spr⅖“ */("L<Az[}\\(_-@/[}B2K8\u000f")).append(s).toString());
      }
   }

   @Override
   public Key engineUnwrap(byte[] abyte, String s, int i) throws InvalidKeyException {
      byte[] abyte1;
      try {
         abyte1 = this.engineDoFinal(abyte, 0, abyte.length);
      } catch (BadPaddingException badpaddingexception) {
         throw new InvalidKeyException(badpaddingexception.getMessage());
      } catch (IllegalBlockSizeException illegalblocksizeexception) {
         throw new InvalidKeyException(illegalblocksizeexception.getMessage());
      }

      if (i == 3) {
         return new SecretKeySpec(abyte1, s);
      }

      if (s.equals("") && i == 2) {
         try {
            PrivateKey privatekey;
            sprmke sprmke;
            if ((privatekey = sprbrb.spr_u2018__u2046_/* $VF was: spr‘⁆ */(sprmke = com.spire.presentation.packages.sprmke.spr_u2531__u201C_/* $VF was: spr┱“ */(abyte1))) != null) {
               return privatekey;
            } else {
               throw new InvalidKeyException(
                  new StringBuilder()
                     .insert(0, sprlrc.spr_u2156__u201C_/* $VF was: spr⅖“ */("R T#A%G$^l"))
                     .append(sprmke.spr_u25D1__u21C7_/* $VF was: spr◑⇇ */().spr_u250F_/* $VF was: spr┏ */())
                     .append(sprudda.spr_u2156__u201C_/* $VF was: spr⅖“ */("}A2[}\\(_-@/[8K"))
                     .toString()
               );
            }
         } catch (Exception exception) {
            throw new InvalidKeyException(sprlrc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0005]:R Z(\u0013'V5\u0013)]/\\(Z\"Tb"));
         }
      } else {
         try {
            KeyFactory keyfactory = KeyFactory.getInstance(s, "BC");
            if (i == 1) {
               return keyfactory.generatePublic(new X509EncodedKeySpec(abyte1));
            }

            if (i == 2) {
               return keyfactory.generatePrivate(new PKCS8EncodedKeySpec(abyte1));
            }
         } catch (NoSuchProviderException nosuchproviderexception) {
            throw new InvalidKeyException(
               new StringBuilder()
                  .insert(0, sprudda.spr_u2156__u201C_/* $VF was: spr⅖“ */("z3D3@*A}D8V}[$_8\u000f"))
                  .append(nosuchproviderexception.getMessage())
                  .toString()
            );
         } catch (NoSuchAlgorithmException nosuchalgorithmexception) {
            throw new InvalidKeyException(
               new StringBuilder()
                  .insert(0, sprlrc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0019]']#D\"\u0013'V5\u00138J<Vl"))
                  .append(nosuchalgorithmexception.getMessage())
                  .toString()
            );
         } catch (InvalidKeySpecException invalidkeyspecexception) {
            throw new InvalidKeyException(
               new StringBuilder()
                  .insert(0, sprudda.spr_u2156__u201C_/* $VF was: spr⅖“ */("z3D3@*A}D8V}[$_8\u000f"))
                  .append(invalidkeyspecexception.getMessage())
                  .toString()
            );
         }

         throw new InvalidKeyException(
            new StringBuilder().insert(0, sprlrc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0019]']#D\"\u0013'V5\u00138J<Vl")).append(i).toString()
         );
      }
   }

   @Override
   public byte[] engineGetIV() {
      return this.spr_uFEFF__u2014_ != null ? this.spr_uFEFF__u2014_.spr_u252A_/* $VF was: spr┪ */() : null;
   }

   @Override
   public byte[] engineUpdate(byte[] abyte, int i, int j) {
      byte[] abyte2 = new byte[j];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      this.spr_u2046_.spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(abyte, i, j, abyte1, 0);
      return abyte2;
   }

   @Override
   public void engineInit(int i, Key key, SecureRandom securerandom) throws InvalidKeyException {
      try {
         this.engineInit(i, key, (AlgorithmParameterSpec)null, securerandom);
      } catch (InvalidAlgorithmParameterException invalidalgorithmparameterexception) {
         throw new InvalidKeyException(invalidalgorithmparameterexception.getMessage());
      }
   }

   @Override
   public byte[] engineDoFinal(byte[] abyte, int i, int j) throws BadPaddingException, IllegalBlockSizeException {
      if (j != 0) {
         byte[] abyte1 = this.engineUpdate(abyte, i, j);
         this.spr_u2046_.spr_u2504_/* $VF was: spr┄ */();
         return abyte1;
      } else {
         this.spr_u2046_.spr_u2504_/* $VF was: spr┄ */();
         byte[] abyte2 = new byte[0];
         boolean flag = true;
         return abyte2;
      }
   }

   @Override
   public int engineGetBlockSize() {
      return 0;
   }


   public sprfnb(com.spire.presentation.packages.sprqk arg0, int arg1) {
      super();
      java.lang.Class[] recoveredValue0 = new java.lang.Class[4];
      java.lang.Class recoveredValue1 = javax.crypto.spec.RC2ParameterSpec.class;
      ((java.lang.Object[])(recoveredValue0))[0] = recoveredValue1;
      java.lang.Class recoveredValue2 = javax.crypto.spec.RC5ParameterSpec.class;
      ((java.lang.Object[])(recoveredValue0))[1] = recoveredValue2;
      java.lang.Class recoveredValue3 = javax.crypto.spec.IvParameterSpec.class;
      ((java.lang.Object[])(recoveredValue0))[2] = recoveredValue3;
      java.lang.Class recoveredValue4 = javax.crypto.spec.PBEParameterSpec.class;
      ((java.lang.Object[])(recoveredValue0))[3] = recoveredValue4;
      this.spr_uFE3B_ = recoveredValue0;
      this.spr_u2122_ = 0;
      this.spr_u203B_ = null;
      this.spr_u00AC_ = null;
      this.spr_u2046_ = arg0;
      this.spr_u2122_ = arg1;
      return;
   }
}
