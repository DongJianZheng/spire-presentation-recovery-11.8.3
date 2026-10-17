package com.spire.presentation.packages;

import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.InvalidParameterException;
import java.security.Key;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.ShortBufferException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEParameterSpec;
import javax.crypto.spec.RC2ParameterSpec;
import javax.crypto.spec.RC5ParameterSpec;

public class sprulb extends sprhrb implements sprgb {
   private sprqk spr_u00A7_;
   private int spr_u2046_;
   private PBEParameterSpec spr_u2026_;
   private Class[] spr_u203C_;
   private String spr_u201D_;
   private sprnjd spr_u2031_;

   @Override
   public byte[] engineDoFinal(byte[] abyte, int i, int j) {
      if (j != 0) {
         byte[] abyte1 = this.engineUpdate(abyte, i, j);
         this.spr_u00A7_.spr_u2504_/* $VF was: spr┄ */();
         return abyte1;
      } else {
         this.spr_u00A7_.spr_u2504_/* $VF was: spr┄ */();
         byte[] abyte2 = new byte[0];
         boolean flag = true;
         return abyte2;
      }
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   @Override
   public void engineInit(int arg0, java.security.Key arg1, java.security.spec.AlgorithmParameterSpec arg2, java.security.SecureRandom arg3) throws java.security.InvalidKeyException, java.security.InvalidAlgorithmParameterException {
      ((com.spire.presentation.packages.sprulb)(this)).spr_u2026_ = null;
      ((com.spire.presentation.packages.sprulb)(this)).spr_u201D_ = null;
      ((com.spire.presentation.packages.sprhrb)(this)).spr_uFEFF__u2014_ = null;
      boolean recoveredValue0 = ((java.lang.Object)(arg1) instanceof javax.crypto.SecretKey);
      if (!((recoveredValue0 ? 1 : 0) != 0)) {
         java.security.InvalidKeyException recoveredValue13 = new java.security.InvalidKeyException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprkkaa.spr_u2156__u201C_((java.lang.String)(("g&UcJ,^cM/K,^*X+Ac"))))))))).append((java.lang.String)((((java.security.Key)(arg1)).getAlgorithm())))))).append((java.lang.String)((com.spire.presentation.packages.sprklg.spr_u2156__u201C_((java.lang.String)(("\u001c|Sf\u001caI{Hs^~Y2Z}N2OkQ\u007fYfN{_2Y|NkLfU}R<"))))))))).toString())));
         throw recoveredValue13;
      }
      boolean recoveredValue14 = ((java.lang.Object)(arg1) instanceof com.spire.presentation.packages.sprmpb);
      if ((recoveredValue14 ? 1 : 0) == 0) {
         if (arg2 != null) {
            boolean recoveredValue15 = ((java.lang.Object)(arg2) instanceof javax.crypto.spec.IvParameterSpec);
            if ((recoveredValue15 ? 1 : 0) == 0) {
               java.security.InvalidAlgorithmParameterException recoveredValue19 = new java.security.InvalidAlgorithmParameterException((java.lang.String)((com.spire.presentation.packages.sprklg.spr_u2156__u201C_((java.lang.String)(("gRyR}K|\u001cb]`]\u007fYfY`\u001cfEbY<"))))));
               throw recoveredValue19;
            } else {
               com.spire.presentation.packages.sprnjd recoveredValue26 = new com.spire.presentation.packages.sprnjd((com.spire.presentation.packages.sprt)((new com.spire.presentation.packages.sprnld((byte[])((((java.security.Key)(arg1)).getEncoded()))))), (byte[])((((javax.crypto.spec.IvParameterSpec)(((javax.crypto.spec.IvParameterSpec)((java.lang.Object)(arg2))))).getIV())));
               com.spire.presentation.packages.sprnjd recoveredValue27 = recoveredValue26;
               com.spire.presentation.packages.sprnjd recoveredValue28 = (com.spire.presentation.packages.sprnjd)((java.lang.Object)(recoveredValue27));
               ((com.spire.presentation.packages.sprulb)(this)).spr_u2031_ = recoveredValue28;
               int recoveredValue29 = ((com.spire.presentation.packages.sprulb)(this)).spr_u2046_;
               if (recoveredValue29 == 0) {
                  try {
                     switch ((int)(arg0)) {
                        case 1: case 3: {
                        com.spire.presentation.packages.sprulb recoveredValue30 = (com.spire.presentation.packages.sprulb)(this);
                        looprecoveredValue31: while (true) {
                           if (!(0 != 0)) {
                              com.spire.presentation.packages.sprqk recoveredValue32 = ((com.spire.presentation.packages.sprulb)(recoveredValue30)).spr_u00A7_;
                              ((com.spire.presentation.packages.sprqk)(recoveredValue32)).spr_u2510_((boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprt)(recoveredValue27));
                              return;
                           }
                           com.spire.presentation.packages.sprulb recoveredValue33 = (com.spire.presentation.packages.sprulb)(recoveredValue30);
                           recoveredValue30 = recoveredValue33;
                           continue looprecoveredValue31;
                        }
                        }
                        case 2: case 4: {
                        com.spire.presentation.packages.sprqk recoveredValue34 = ((com.spire.presentation.packages.sprulb)(this)).spr_u00A7_;
                        ((com.spire.presentation.packages.sprqk)(recoveredValue34)).spr_u2510_((boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprt)(recoveredValue27));
                        return;
                        }
                        default: {
                        java.security.InvalidParameterException recoveredValue46 = new java.security.InvalidParameterException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprklg.spr_u2156__u201C_((java.lang.String)(("gRyR}K|\u001c}L\u007fSvY2"))))))))).append((int)(arg0))))).append((java.lang.String)((com.spire.presentation.packages.sprkkaa.spr_u2156__u201C_((java.lang.String)(("c\\\"_0I'"))))))))).toString())));
                        throw recoveredValue46;
                        }
                     }
                  } catch (java.lang.Exception recoveredValue47) {
                     java.security.InvalidKeyException recoveredValue50 = new java.security.InvalidKeyException((java.lang.String)((((java.lang.Exception)(recoveredValue47)).getMessage())));
                     throw recoveredValue50;
                  }
               } else {
                  boolean recoveredValue51 = ((java.lang.Object)(recoveredValue27) instanceof com.spire.presentation.packages.sprnjd);
                  if ((recoveredValue51 ? 1 : 0) != 0) {
                     try {
                        switch ((int)(arg0)) {
                           case 1: case 3: {
                           com.spire.presentation.packages.sprulb recoveredValue52 = (com.spire.presentation.packages.sprulb)(this);
                           looprecoveredValue53: while (true) {
                              if (!(0 != 0)) {
                                 com.spire.presentation.packages.sprqk recoveredValue54 = ((com.spire.presentation.packages.sprulb)(recoveredValue52)).spr_u00A7_;
                                 ((com.spire.presentation.packages.sprqk)(recoveredValue54)).spr_u2510_((boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprt)(recoveredValue27));
                                 return;
                              }
                              com.spire.presentation.packages.sprulb recoveredValue55 = (com.spire.presentation.packages.sprulb)(recoveredValue52);
                              recoveredValue52 = recoveredValue55;
                              continue looprecoveredValue53;
                           }
                           }
                           case 2: case 4: {
                           com.spire.presentation.packages.sprqk recoveredValue56 = ((com.spire.presentation.packages.sprulb)(this)).spr_u00A7_;
                           ((com.spire.presentation.packages.sprqk)(recoveredValue56)).spr_u2510_((boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprt)(recoveredValue27));
                           return;
                           }
                           default: {
                           java.security.InvalidParameterException recoveredValue68 = new java.security.InvalidParameterException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprklg.spr_u2156__u201C_((java.lang.String)(("gRyR}K|\u001c}L\u007fSvY2"))))))))).append((int)(arg0))))).append((java.lang.String)((com.spire.presentation.packages.sprkkaa.spr_u2156__u201C_((java.lang.String)(("c\\\"_0I'"))))))))).toString())));
                           throw recoveredValue68;
                           }
                        }
                     } catch (java.lang.Exception recoveredValue69) {
                        java.security.InvalidKeyException recoveredValue72 = new java.security.InvalidKeyException((java.lang.String)((((java.lang.Exception)(recoveredValue69)).getMessage())));
                        throw recoveredValue72;
                     }
                  } else {
                     java.security.SecureRandom recoveredValue73 = arg3;
                     java.security.SecureRandom recoveredValue80;
                     joinrecoveredValue74: {
               if (arg3 != null) {
                        recoveredValue80 = (java.security.SecureRandom)(recoveredValue73);
                        break joinrecoveredValue74;
                     } else {
                        java.security.SecureRandom recoveredValue77 = new java.security.SecureRandom();
                        java.security.SecureRandom recoveredValue78 = recoveredValue77;
                        recoveredValue80 = (java.security.SecureRandom)(recoveredValue78);
                        break joinrecoveredValue74;
                     }
                     }
                     if (arg0 == 1) {
                        int recoveredValue81 = ((com.spire.presentation.packages.sprulb)(this)).spr_u2046_;
                        byte[] recoveredValue82 = new byte[recoveredValue81];
                        byte[] recoveredValue83 = recoveredValue82;
                        ((java.security.SecureRandom)(recoveredValue80)).nextBytes((byte[])(recoveredValue83));
                        com.spire.presentation.packages.sprnjd recoveredValue85 = new com.spire.presentation.packages.sprnjd((com.spire.presentation.packages.sprt)(recoveredValue27), (byte[])(recoveredValue83));
                        com.spire.presentation.packages.sprnjd recoveredValue86 = recoveredValue85;
                        com.spire.presentation.packages.sprnjd recoveredValue87 = (com.spire.presentation.packages.sprnjd)((java.lang.Object)(recoveredValue85));
                        ((com.spire.presentation.packages.sprulb)(this)).spr_u2031_ = recoveredValue87;
                        try {
                           switch ((int)(arg0)) {
                              case 1: case 3: {
                              com.spire.presentation.packages.sprulb recoveredValue88 = (com.spire.presentation.packages.sprulb)(this);
                              looprecoveredValue89: while (true) {
                                 if (!(0 != 0)) {
                                    com.spire.presentation.packages.sprqk recoveredValue90 = ((com.spire.presentation.packages.sprulb)(recoveredValue88)).spr_u00A7_;
                                    ((com.spire.presentation.packages.sprqk)(recoveredValue90)).spr_u2510_((boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprt)(recoveredValue86));
                                    return;
                                 }
                                 com.spire.presentation.packages.sprulb recoveredValue91 = (com.spire.presentation.packages.sprulb)(recoveredValue88);
                                 recoveredValue88 = recoveredValue91;
                                 continue looprecoveredValue89;
                              }
                              }
                              case 2: case 4: {
                              com.spire.presentation.packages.sprqk recoveredValue92 = ((com.spire.presentation.packages.sprulb)(this)).spr_u00A7_;
                              ((com.spire.presentation.packages.sprqk)(recoveredValue92)).spr_u2510_((boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprt)(recoveredValue86));
                              return;
                              }
                              default: {
                              java.security.InvalidParameterException recoveredValue104 = new java.security.InvalidParameterException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprklg.spr_u2156__u201C_((java.lang.String)(("gRyR}K|\u001c}L\u007fSvY2"))))))))).append((int)(arg0))))).append((java.lang.String)((com.spire.presentation.packages.sprkkaa.spr_u2156__u201C_((java.lang.String)(("c\\\"_0I'"))))))))).toString())));
                              throw recoveredValue104;
                              }
                           }
                        } catch (java.lang.Exception recoveredValue105) {
                           java.security.InvalidKeyException recoveredValue108 = new java.security.InvalidKeyException((java.lang.String)((((java.lang.Exception)(recoveredValue105)).getMessage())));
                           throw recoveredValue108;
                        }
                     } else {
                        if (arg0 != 3) {
                           java.security.InvalidAlgorithmParameterException recoveredValue112 = new java.security.InvalidAlgorithmParameterException((java.lang.String)((com.spire.presentation.packages.sprkkaa.spr_u2156__u201C_((java.lang.String)(("-Cce\u0015\f0I7\f4D&BcC-IcI;\\&O7I'"))))));
                           throw recoveredValue112;
                        } else {
                           int recoveredValue113 = ((com.spire.presentation.packages.sprulb)(this)).spr_u2046_;
                           byte[] recoveredValue114 = new byte[recoveredValue113];
                           byte[] recoveredValue115 = recoveredValue114;
                           ((java.security.SecureRandom)(recoveredValue80)).nextBytes((byte[])(recoveredValue115));
                           com.spire.presentation.packages.sprnjd recoveredValue117 = new com.spire.presentation.packages.sprnjd((com.spire.presentation.packages.sprt)(recoveredValue27), (byte[])(recoveredValue115));
                           com.spire.presentation.packages.sprnjd recoveredValue118 = recoveredValue117;
                           com.spire.presentation.packages.sprnjd recoveredValue119 = (com.spire.presentation.packages.sprnjd)((java.lang.Object)(recoveredValue117));
                           ((com.spire.presentation.packages.sprulb)(this)).spr_u2031_ = recoveredValue119;
                           try {
                              switch ((int)(arg0)) {
                                 case 1: case 3: {
                                 com.spire.presentation.packages.sprulb recoveredValue120 = (com.spire.presentation.packages.sprulb)(this);
                                 looprecoveredValue121: while (true) {
                                    if (!(0 != 0)) {
                                       com.spire.presentation.packages.sprqk recoveredValue122 = ((com.spire.presentation.packages.sprulb)(recoveredValue120)).spr_u00A7_;
                                       ((com.spire.presentation.packages.sprqk)(recoveredValue122)).spr_u2510_((boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprt)(recoveredValue118));
                                       return;
                                    }
                                    com.spire.presentation.packages.sprulb recoveredValue123 = (com.spire.presentation.packages.sprulb)(recoveredValue120);
                                    recoveredValue120 = recoveredValue123;
                                    continue looprecoveredValue121;
                                 }
                                 }
                                 case 2: case 4: {
                                 com.spire.presentation.packages.sprqk recoveredValue124 = ((com.spire.presentation.packages.sprulb)(this)).spr_u00A7_;
                                 ((com.spire.presentation.packages.sprqk)(recoveredValue124)).spr_u2510_((boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprt)(recoveredValue118));
                                 return;
                                 }
                                 default: {
                                 java.security.InvalidParameterException recoveredValue136 = new java.security.InvalidParameterException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprklg.spr_u2156__u201C_((java.lang.String)(("gRyR}K|\u001c}L\u007fSvY2"))))))))).append((int)(arg0))))).append((java.lang.String)((com.spire.presentation.packages.sprkkaa.spr_u2156__u201C_((java.lang.String)(("c\\\"_0I'"))))))))).toString())));
                                 throw recoveredValue136;
                                 }
                              }
                           } catch (java.lang.Exception recoveredValue137) {
                              java.security.InvalidKeyException recoveredValue140 = new java.security.InvalidKeyException((java.lang.String)((((java.lang.Exception)(recoveredValue137)).getMessage())));
                              throw recoveredValue140;
                           }
                        }
                     }
                  }
               }
            }
         } else {
            com.spire.presentation.packages.sprnld recoveredValue143 = new com.spire.presentation.packages.sprnld((byte[])((((java.security.Key)(arg1)).getEncoded())));
            com.spire.presentation.packages.sprnld recoveredValue144 = recoveredValue143;
            int recoveredValue145 = ((com.spire.presentation.packages.sprulb)(this)).spr_u2046_;
            if (recoveredValue145 == 0) {
               try {
                  switch ((int)(arg0)) {
                     case 1: case 3: {
                     com.spire.presentation.packages.sprulb recoveredValue146 = (com.spire.presentation.packages.sprulb)(this);
                     looprecoveredValue147: while (true) {
                        if (!(0 != 0)) {
                           com.spire.presentation.packages.sprqk recoveredValue148 = ((com.spire.presentation.packages.sprulb)(recoveredValue146)).spr_u00A7_;
                           ((com.spire.presentation.packages.sprqk)(recoveredValue148)).spr_u2510_((boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprt)(recoveredValue144));
                           return;
                        }
                        com.spire.presentation.packages.sprulb recoveredValue149 = (com.spire.presentation.packages.sprulb)(recoveredValue146);
                        recoveredValue146 = recoveredValue149;
                        continue looprecoveredValue147;
                     }
                     }
                     case 2: case 4: {
                     com.spire.presentation.packages.sprqk recoveredValue150 = ((com.spire.presentation.packages.sprulb)(this)).spr_u00A7_;
                     ((com.spire.presentation.packages.sprqk)(recoveredValue150)).spr_u2510_((boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprt)(recoveredValue144));
                     return;
                     }
                     default: {
                     java.security.InvalidParameterException recoveredValue162 = new java.security.InvalidParameterException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprklg.spr_u2156__u201C_((java.lang.String)(("gRyR}K|\u001c}L\u007fSvY2"))))))))).append((int)(arg0))))).append((java.lang.String)((com.spire.presentation.packages.sprkkaa.spr_u2156__u201C_((java.lang.String)(("c\\\"_0I'"))))))))).toString())));
                     throw recoveredValue162;
                     }
                  }
               } catch (java.lang.Exception recoveredValue163) {
                  java.security.InvalidKeyException recoveredValue166 = new java.security.InvalidKeyException((java.lang.String)((((java.lang.Exception)(recoveredValue163)).getMessage())));
                  throw recoveredValue166;
               }
            } else {
               boolean recoveredValue167 = ((java.lang.Object)(recoveredValue144) instanceof com.spire.presentation.packages.sprnjd);
               if ((recoveredValue167 ? 1 : 0) != 0) {
                  try {
                     switch ((int)(arg0)) {
                        case 1: case 3: {
                        com.spire.presentation.packages.sprulb recoveredValue168 = (com.spire.presentation.packages.sprulb)(this);
                        looprecoveredValue169: while (true) {
                           if (!(0 != 0)) {
                              com.spire.presentation.packages.sprqk recoveredValue170 = ((com.spire.presentation.packages.sprulb)(recoveredValue168)).spr_u00A7_;
                              ((com.spire.presentation.packages.sprqk)(recoveredValue170)).spr_u2510_((boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprt)(recoveredValue144));
                              return;
                           }
                           com.spire.presentation.packages.sprulb recoveredValue171 = (com.spire.presentation.packages.sprulb)(recoveredValue168);
                           recoveredValue168 = recoveredValue171;
                           continue looprecoveredValue169;
                        }
                        }
                        case 2: case 4: {
                        com.spire.presentation.packages.sprqk recoveredValue172 = ((com.spire.presentation.packages.sprulb)(this)).spr_u00A7_;
                        ((com.spire.presentation.packages.sprqk)(recoveredValue172)).spr_u2510_((boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprt)(recoveredValue144));
                        return;
                        }
                        default: {
                        java.security.InvalidParameterException recoveredValue184 = new java.security.InvalidParameterException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprklg.spr_u2156__u201C_((java.lang.String)(("gRyR}K|\u001c}L\u007fSvY2"))))))))).append((int)(arg0))))).append((java.lang.String)((com.spire.presentation.packages.sprkkaa.spr_u2156__u201C_((java.lang.String)(("c\\\"_0I'"))))))))).toString())));
                        throw recoveredValue184;
                        }
                     }
                  } catch (java.lang.Exception recoveredValue185) {
                     java.security.InvalidKeyException recoveredValue188 = new java.security.InvalidKeyException((java.lang.String)((((java.lang.Exception)(recoveredValue185)).getMessage())));
                     throw recoveredValue188;
                  }
               } else {
                  java.security.SecureRandom recoveredValue189 = arg3;
                  java.security.SecureRandom recoveredValue196;
                  joinrecoveredValue190: {
            if (arg3 != null) {
                     recoveredValue196 = (java.security.SecureRandom)(recoveredValue189);
                     break joinrecoveredValue190;
                  } else {
                     java.security.SecureRandom recoveredValue193 = new java.security.SecureRandom();
                     java.security.SecureRandom recoveredValue194 = recoveredValue193;
                     recoveredValue196 = (java.security.SecureRandom)(recoveredValue194);
                     break joinrecoveredValue190;
                  }
                  }
                  if (arg0 == 1) {
                     int recoveredValue197 = ((com.spire.presentation.packages.sprulb)(this)).spr_u2046_;
                     byte[] recoveredValue198 = new byte[recoveredValue197];
                     byte[] recoveredValue199 = recoveredValue198;
                     ((java.security.SecureRandom)(recoveredValue196)).nextBytes((byte[])(recoveredValue199));
                     com.spire.presentation.packages.sprnjd recoveredValue201 = new com.spire.presentation.packages.sprnjd((com.spire.presentation.packages.sprt)(recoveredValue144), (byte[])(recoveredValue199));
                     com.spire.presentation.packages.sprnjd recoveredValue202 = recoveredValue201;
                     com.spire.presentation.packages.sprnjd recoveredValue203 = (com.spire.presentation.packages.sprnjd)((java.lang.Object)(recoveredValue201));
                     ((com.spire.presentation.packages.sprulb)(this)).spr_u2031_ = recoveredValue203;
                     try {
                        switch ((int)(arg0)) {
                           case 1: case 3: {
                           com.spire.presentation.packages.sprulb recoveredValue204 = (com.spire.presentation.packages.sprulb)(this);
                           looprecoveredValue205: while (true) {
                              if (!(0 != 0)) {
                                 com.spire.presentation.packages.sprqk recoveredValue206 = ((com.spire.presentation.packages.sprulb)(recoveredValue204)).spr_u00A7_;
                                 ((com.spire.presentation.packages.sprqk)(recoveredValue206)).spr_u2510_((boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprt)(recoveredValue202));
                                 return;
                              }
                              com.spire.presentation.packages.sprulb recoveredValue207 = (com.spire.presentation.packages.sprulb)(recoveredValue204);
                              recoveredValue204 = recoveredValue207;
                              continue looprecoveredValue205;
                           }
                           }
                           case 2: case 4: {
                           com.spire.presentation.packages.sprqk recoveredValue208 = ((com.spire.presentation.packages.sprulb)(this)).spr_u00A7_;
                           ((com.spire.presentation.packages.sprqk)(recoveredValue208)).spr_u2510_((boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprt)(recoveredValue202));
                           return;
                           }
                           default: {
                           java.security.InvalidParameterException recoveredValue220 = new java.security.InvalidParameterException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprklg.spr_u2156__u201C_((java.lang.String)(("gRyR}K|\u001c}L\u007fSvY2"))))))))).append((int)(arg0))))).append((java.lang.String)((com.spire.presentation.packages.sprkkaa.spr_u2156__u201C_((java.lang.String)(("c\\\"_0I'"))))))))).toString())));
                           throw recoveredValue220;
                           }
                        }
                     } catch (java.lang.Exception recoveredValue221) {
                        java.security.InvalidKeyException recoveredValue224 = new java.security.InvalidKeyException((java.lang.String)((((java.lang.Exception)(recoveredValue221)).getMessage())));
                        throw recoveredValue224;
                     }
                  } else {
                     if (arg0 != 3) {
                        java.security.InvalidAlgorithmParameterException recoveredValue228 = new java.security.InvalidAlgorithmParameterException((java.lang.String)((com.spire.presentation.packages.sprkkaa.spr_u2156__u201C_((java.lang.String)(("-Cce\u0015\f0I7\f4D&BcC-IcI;\\&O7I'"))))));
                        throw recoveredValue228;
                     } else {
                        int recoveredValue229 = ((com.spire.presentation.packages.sprulb)(this)).spr_u2046_;
                        byte[] recoveredValue230 = new byte[recoveredValue229];
                        byte[] recoveredValue231 = recoveredValue230;
                        ((java.security.SecureRandom)(recoveredValue196)).nextBytes((byte[])(recoveredValue231));
                        com.spire.presentation.packages.sprnjd recoveredValue233 = new com.spire.presentation.packages.sprnjd((com.spire.presentation.packages.sprt)(recoveredValue144), (byte[])(recoveredValue231));
                        com.spire.presentation.packages.sprnjd recoveredValue234 = recoveredValue233;
                        com.spire.presentation.packages.sprnjd recoveredValue235 = (com.spire.presentation.packages.sprnjd)((java.lang.Object)(recoveredValue233));
                        ((com.spire.presentation.packages.sprulb)(this)).spr_u2031_ = recoveredValue235;
                        try {
                           switch ((int)(arg0)) {
                              case 1: case 3: {
                              com.spire.presentation.packages.sprulb recoveredValue236 = (com.spire.presentation.packages.sprulb)(this);
                              looprecoveredValue237: while (true) {
                                 if (!(0 != 0)) {
                                    com.spire.presentation.packages.sprqk recoveredValue238 = ((com.spire.presentation.packages.sprulb)(recoveredValue236)).spr_u00A7_;
                                    ((com.spire.presentation.packages.sprqk)(recoveredValue238)).spr_u2510_((boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprt)(recoveredValue234));
                                    return;
                                 }
                                 com.spire.presentation.packages.sprulb recoveredValue239 = (com.spire.presentation.packages.sprulb)(recoveredValue236);
                                 recoveredValue236 = recoveredValue239;
                                 continue looprecoveredValue237;
                              }
                              }
                              case 2: case 4: {
                              com.spire.presentation.packages.sprqk recoveredValue240 = ((com.spire.presentation.packages.sprulb)(this)).spr_u00A7_;
                              ((com.spire.presentation.packages.sprqk)(recoveredValue240)).spr_u2510_((boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprt)(recoveredValue234));
                              return;
                              }
                              default: {
                              java.security.InvalidParameterException recoveredValue252 = new java.security.InvalidParameterException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprklg.spr_u2156__u201C_((java.lang.String)(("gRyR}K|\u001c}L\u007fSvY2"))))))))).append((int)(arg0))))).append((java.lang.String)((com.spire.presentation.packages.sprkkaa.spr_u2156__u201C_((java.lang.String)(("c\\\"_0I'"))))))))).toString())));
                              throw recoveredValue252;
                              }
                           }
                        } catch (java.lang.Exception recoveredValue253) {
                           java.security.InvalidKeyException recoveredValue256 = new java.security.InvalidKeyException((java.lang.String)((((java.lang.Exception)(recoveredValue253)).getMessage())));
                           throw recoveredValue256;
                        }
                     }
                  }
               }
            }
         }
      } else {
         com.spire.presentation.packages.sprmpb recoveredValue257 = (com.spire.presentation.packages.sprmpb)((java.lang.Object)(arg1));
         com.spire.presentation.packages.sprmpb recoveredValue258 = recoveredValue257;
         com.spire.presentation.packages.sprtzd recoveredValue259 = ((com.spire.presentation.packages.sprmpb)(recoveredValue257)).spr_u203C__u201C_();
         joinrecoveredValue260: {
   if (recoveredValue259 == null) {
            java.lang.String recoveredValue261 = ((com.spire.presentation.packages.sprmpb)(recoveredValue258)).getAlgorithm();
            ((com.spire.presentation.packages.sprulb)(this)).spr_u201D_ = recoveredValue261;
            
            break joinrecoveredValue260;
         } else {
            com.spire.presentation.packages.sprtzd recoveredValue263 = ((com.spire.presentation.packages.sprmpb)(recoveredValue258)).spr_u203C__u201C_();
            java.lang.String recoveredValue264 = ((com.spire.presentation.packages.sprtzd)(recoveredValue263)).spr_u2539__u2018_();
            ((com.spire.presentation.packages.sprulb)(this)).spr_u201D_ = recoveredValue264;
            
            break joinrecoveredValue260;
         }
         }
         com.spire.presentation.packages.sprt recoveredValue266 = ((com.spire.presentation.packages.sprmpb)(recoveredValue258)).spr_u2544__u2022_();
         if (recoveredValue266 == null) {
            boolean recoveredValue267 = ((java.lang.Object)(arg2) instanceof javax.crypto.spec.PBEParameterSpec);
            if ((recoveredValue267 ? 1 : 0) == 0) {
               java.security.InvalidAlgorithmParameterException recoveredValue271 = new java.security.InvalidAlgorithmParameterException((java.lang.String)((com.spire.presentation.packages.sprkkaa.spr_u2156__u201C_((java.lang.String)(("|\u0001ic^&]6E1I0\f\u0013n\u0006\f3M1M.I7I1_cX,\f!Ic_&Xm"))))));
               throw recoveredValue271;
            } else {
               com.spire.presentation.packages.sprqk recoveredValue272 = ((com.spire.presentation.packages.sprulb)(this)).spr_u00A7_;
               java.lang.String recoveredValue273 = ((com.spire.presentation.packages.sprqk)(recoveredValue272)).spr_u2589_();
               com.spire.presentation.packages.sprt recoveredValue274 = com.spire.presentation.packages.sprvqb.spr_u06E9__u2022_((com.spire.presentation.packages.sprmpb)(recoveredValue258), (java.security.spec.AlgorithmParameterSpec)(arg2), (java.lang.String)(recoveredValue273));
               com.spire.presentation.packages.sprt recoveredValue275 = recoveredValue274;
               javax.crypto.spec.PBEParameterSpec recoveredValue276 = (javax.crypto.spec.PBEParameterSpec)((java.lang.Object)(arg2));
               ((com.spire.presentation.packages.sprulb)(this)).spr_u2026_ = recoveredValue276;
               int recoveredValue277 = ((com.spire.presentation.packages.sprmpb)(recoveredValue258)).spr_u215C__u2031_();
               joinrecoveredValue278: {
         if (recoveredValue277 == 0) {
                  
                  break joinrecoveredValue278;
               } else {
                  com.spire.presentation.packages.sprnjd recoveredValue280 = (com.spire.presentation.packages.sprnjd)((java.lang.Object)(recoveredValue275));
                  ((com.spire.presentation.packages.sprulb)(this)).spr_u2031_ = recoveredValue280;
                  
                  break joinrecoveredValue278;
               }
               }
               int recoveredValue282 = ((com.spire.presentation.packages.sprulb)(this)).spr_u2046_;
               if (recoveredValue282 == 0) {
                  try {
                     switch ((int)(arg0)) {
                        case 1: case 3: {
                        com.spire.presentation.packages.sprulb recoveredValue283 = (com.spire.presentation.packages.sprulb)(this);
                        looprecoveredValue284: while (true) {
                           if (!(0 != 0)) {
                              com.spire.presentation.packages.sprqk recoveredValue285 = ((com.spire.presentation.packages.sprulb)(recoveredValue283)).spr_u00A7_;
                              ((com.spire.presentation.packages.sprqk)(recoveredValue285)).spr_u2510_((boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprt)(recoveredValue275));
                              return;
                           }
                           com.spire.presentation.packages.sprulb recoveredValue286 = (com.spire.presentation.packages.sprulb)(recoveredValue283);
                           recoveredValue283 = recoveredValue286;
                           continue looprecoveredValue284;
                        }
                        }
                        case 2: case 4: {
                        com.spire.presentation.packages.sprqk recoveredValue287 = ((com.spire.presentation.packages.sprulb)(this)).spr_u00A7_;
                        ((com.spire.presentation.packages.sprqk)(recoveredValue287)).spr_u2510_((boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprt)(recoveredValue275));
                        return;
                        }
                        default: {
                        java.security.InvalidParameterException recoveredValue299 = new java.security.InvalidParameterException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprklg.spr_u2156__u201C_((java.lang.String)(("gRyR}K|\u001c}L\u007fSvY2"))))))))).append((int)(arg0))))).append((java.lang.String)((com.spire.presentation.packages.sprkkaa.spr_u2156__u201C_((java.lang.String)(("c\\\"_0I'"))))))))).toString())));
                        throw recoveredValue299;
                        }
                     }
                  } catch (java.lang.Exception recoveredValue300) {
                     java.security.InvalidKeyException recoveredValue303 = new java.security.InvalidKeyException((java.lang.String)((((java.lang.Exception)(recoveredValue300)).getMessage())));
                     throw recoveredValue303;
                  }
               } else {
                  boolean recoveredValue304 = ((java.lang.Object)(recoveredValue275) instanceof com.spire.presentation.packages.sprnjd);
                  if ((recoveredValue304 ? 1 : 0) != 0) {
                     try {
                        switch ((int)(arg0)) {
                           case 1: case 3: {
                           com.spire.presentation.packages.sprulb recoveredValue305 = (com.spire.presentation.packages.sprulb)(this);
                           looprecoveredValue306: while (true) {
                              if (!(0 != 0)) {
                                 com.spire.presentation.packages.sprqk recoveredValue307 = ((com.spire.presentation.packages.sprulb)(recoveredValue305)).spr_u00A7_;
                                 ((com.spire.presentation.packages.sprqk)(recoveredValue307)).spr_u2510_((boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprt)(recoveredValue275));
                                 return;
                              }
                              com.spire.presentation.packages.sprulb recoveredValue308 = (com.spire.presentation.packages.sprulb)(recoveredValue305);
                              recoveredValue305 = recoveredValue308;
                              continue looprecoveredValue306;
                           }
                           }
                           case 2: case 4: {
                           com.spire.presentation.packages.sprqk recoveredValue309 = ((com.spire.presentation.packages.sprulb)(this)).spr_u00A7_;
                           ((com.spire.presentation.packages.sprqk)(recoveredValue309)).spr_u2510_((boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprt)(recoveredValue275));
                           return;
                           }
                           default: {
                           java.security.InvalidParameterException recoveredValue321 = new java.security.InvalidParameterException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprklg.spr_u2156__u201C_((java.lang.String)(("gRyR}K|\u001c}L\u007fSvY2"))))))))).append((int)(arg0))))).append((java.lang.String)((com.spire.presentation.packages.sprkkaa.spr_u2156__u201C_((java.lang.String)(("c\\\"_0I'"))))))))).toString())));
                           throw recoveredValue321;
                           }
                        }
                     } catch (java.lang.Exception recoveredValue322) {
                        java.security.InvalidKeyException recoveredValue325 = new java.security.InvalidKeyException((java.lang.String)((((java.lang.Exception)(recoveredValue322)).getMessage())));
                        throw recoveredValue325;
                     }
                  } else {
                     java.security.SecureRandom recoveredValue326 = arg3;
                     java.security.SecureRandom recoveredValue333;
                     joinrecoveredValue327: {
               if (arg3 != null) {
                        recoveredValue333 = (java.security.SecureRandom)(recoveredValue326);
                        break joinrecoveredValue327;
                     } else {
                        java.security.SecureRandom recoveredValue330 = new java.security.SecureRandom();
                        java.security.SecureRandom recoveredValue331 = recoveredValue330;
                        recoveredValue333 = (java.security.SecureRandom)(recoveredValue331);
                        break joinrecoveredValue327;
                     }
                     }
                     if (arg0 == 1) {
                        int recoveredValue334 = ((com.spire.presentation.packages.sprulb)(this)).spr_u2046_;
                        byte[] recoveredValue335 = new byte[recoveredValue334];
                        byte[] recoveredValue336 = recoveredValue335;
                        ((java.security.SecureRandom)(recoveredValue333)).nextBytes((byte[])(recoveredValue336));
                        com.spire.presentation.packages.sprnjd recoveredValue338 = new com.spire.presentation.packages.sprnjd((com.spire.presentation.packages.sprt)(recoveredValue275), (byte[])(recoveredValue336));
                        com.spire.presentation.packages.sprnjd recoveredValue339 = recoveredValue338;
                        com.spire.presentation.packages.sprnjd recoveredValue340 = (com.spire.presentation.packages.sprnjd)((java.lang.Object)(recoveredValue338));
                        ((com.spire.presentation.packages.sprulb)(this)).spr_u2031_ = recoveredValue340;
                        try {
                           switch ((int)(arg0)) {
                              case 1: case 3: {
                              com.spire.presentation.packages.sprulb recoveredValue341 = (com.spire.presentation.packages.sprulb)(this);
                              looprecoveredValue342: while (true) {
                                 if (!(0 != 0)) {
                                    com.spire.presentation.packages.sprqk recoveredValue343 = ((com.spire.presentation.packages.sprulb)(recoveredValue341)).spr_u00A7_;
                                    ((com.spire.presentation.packages.sprqk)(recoveredValue343)).spr_u2510_((boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprt)(recoveredValue339));
                                    return;
                                 }
                                 com.spire.presentation.packages.sprulb recoveredValue344 = (com.spire.presentation.packages.sprulb)(recoveredValue341);
                                 recoveredValue341 = recoveredValue344;
                                 continue looprecoveredValue342;
                              }
                              }
                              case 2: case 4: {
                              com.spire.presentation.packages.sprqk recoveredValue345 = ((com.spire.presentation.packages.sprulb)(this)).spr_u00A7_;
                              ((com.spire.presentation.packages.sprqk)(recoveredValue345)).spr_u2510_((boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprt)(recoveredValue339));
                              return;
                              }
                              default: {
                              java.security.InvalidParameterException recoveredValue357 = new java.security.InvalidParameterException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprklg.spr_u2156__u201C_((java.lang.String)(("gRyR}K|\u001c}L\u007fSvY2"))))))))).append((int)(arg0))))).append((java.lang.String)((com.spire.presentation.packages.sprkkaa.spr_u2156__u201C_((java.lang.String)(("c\\\"_0I'"))))))))).toString())));
                              throw recoveredValue357;
                              }
                           }
                        } catch (java.lang.Exception recoveredValue358) {
                           java.security.InvalidKeyException recoveredValue361 = new java.security.InvalidKeyException((java.lang.String)((((java.lang.Exception)(recoveredValue358)).getMessage())));
                           throw recoveredValue361;
                        }
                     } else {
                        if (arg0 != 3) {
                           java.security.InvalidAlgorithmParameterException recoveredValue365 = new java.security.InvalidAlgorithmParameterException((java.lang.String)((com.spire.presentation.packages.sprkkaa.spr_u2156__u201C_((java.lang.String)(("-Cce\u0015\f0I7\f4D&BcC-IcI;\\&O7I'"))))));
                           throw recoveredValue365;
                        } else {
                           int recoveredValue366 = ((com.spire.presentation.packages.sprulb)(this)).spr_u2046_;
                           byte[] recoveredValue367 = new byte[recoveredValue366];
                           byte[] recoveredValue368 = recoveredValue367;
                           ((java.security.SecureRandom)(recoveredValue333)).nextBytes((byte[])(recoveredValue368));
                           com.spire.presentation.packages.sprnjd recoveredValue370 = new com.spire.presentation.packages.sprnjd((com.spire.presentation.packages.sprt)(recoveredValue275), (byte[])(recoveredValue368));
                           com.spire.presentation.packages.sprnjd recoveredValue371 = recoveredValue370;
                           com.spire.presentation.packages.sprnjd recoveredValue372 = (com.spire.presentation.packages.sprnjd)((java.lang.Object)(recoveredValue370));
                           ((com.spire.presentation.packages.sprulb)(this)).spr_u2031_ = recoveredValue372;
                           try {
                              switch ((int)(arg0)) {
                                 case 1: case 3: {
                                 com.spire.presentation.packages.sprulb recoveredValue373 = (com.spire.presentation.packages.sprulb)(this);
                                 looprecoveredValue374: while (true) {
                                    if (!(0 != 0)) {
                                       com.spire.presentation.packages.sprqk recoveredValue375 = ((com.spire.presentation.packages.sprulb)(recoveredValue373)).spr_u00A7_;
                                       ((com.spire.presentation.packages.sprqk)(recoveredValue375)).spr_u2510_((boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprt)(recoveredValue371));
                                       return;
                                    }
                                    com.spire.presentation.packages.sprulb recoveredValue376 = (com.spire.presentation.packages.sprulb)(recoveredValue373);
                                    recoveredValue373 = recoveredValue376;
                                    continue looprecoveredValue374;
                                 }
                                 }
                                 case 2: case 4: {
                                 com.spire.presentation.packages.sprqk recoveredValue377 = ((com.spire.presentation.packages.sprulb)(this)).spr_u00A7_;
                                 ((com.spire.presentation.packages.sprqk)(recoveredValue377)).spr_u2510_((boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprt)(recoveredValue371));
                                 return;
                                 }
                                 default: {
                                 java.security.InvalidParameterException recoveredValue389 = new java.security.InvalidParameterException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprklg.spr_u2156__u201C_((java.lang.String)(("gRyR}K|\u001c}L\u007fSvY2"))))))))).append((int)(arg0))))).append((java.lang.String)((com.spire.presentation.packages.sprkkaa.spr_u2156__u201C_((java.lang.String)(("c\\\"_0I'"))))))))).toString())));
                                 throw recoveredValue389;
                                 }
                              }
                           } catch (java.lang.Exception recoveredValue390) {
                              java.security.InvalidKeyException recoveredValue393 = new java.security.InvalidKeyException((java.lang.String)((((java.lang.Exception)(recoveredValue390)).getMessage())));
                              throw recoveredValue393;
                           }
                        }
                     }
                  }
               }
            }
         } else {
            com.spire.presentation.packages.sprt recoveredValue394 = ((com.spire.presentation.packages.sprmpb)(recoveredValue258)).spr_u2544__u2022_();
            com.spire.presentation.packages.sprt recoveredValue395 = recoveredValue394;
            javax.crypto.spec.PBEParameterSpec recoveredValue399 = new javax.crypto.spec.PBEParameterSpec((byte[])((((com.spire.presentation.packages.sprmpb)(recoveredValue258)).getSalt())), (int)((((com.spire.presentation.packages.sprmpb)(recoveredValue258)).getIterationCount())));
            ((com.spire.presentation.packages.sprulb)(this)).spr_u2026_ = recoveredValue399;
            int recoveredValue400 = ((com.spire.presentation.packages.sprmpb)(recoveredValue258)).spr_u215C__u2031_();
            joinrecoveredValue401: {
      if (recoveredValue400 == 0) {
               
               break joinrecoveredValue401;
            } else {
               com.spire.presentation.packages.sprnjd recoveredValue403 = (com.spire.presentation.packages.sprnjd)((java.lang.Object)(recoveredValue395));
               ((com.spire.presentation.packages.sprulb)(this)).spr_u2031_ = recoveredValue403;
               
               break joinrecoveredValue401;
            }
            }
            int recoveredValue405 = ((com.spire.presentation.packages.sprulb)(this)).spr_u2046_;
            if (recoveredValue405 == 0) {
               try {
                  switch ((int)(arg0)) {
                     case 1: case 3: {
                     com.spire.presentation.packages.sprulb recoveredValue406 = (com.spire.presentation.packages.sprulb)(this);
                     looprecoveredValue407: while (true) {
                        if (!(0 != 0)) {
                           com.spire.presentation.packages.sprqk recoveredValue408 = ((com.spire.presentation.packages.sprulb)(recoveredValue406)).spr_u00A7_;
                           ((com.spire.presentation.packages.sprqk)(recoveredValue408)).spr_u2510_((boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprt)(recoveredValue395));
                           return;
                        }
                        com.spire.presentation.packages.sprulb recoveredValue409 = (com.spire.presentation.packages.sprulb)(recoveredValue406);
                        recoveredValue406 = recoveredValue409;
                        continue looprecoveredValue407;
                     }
                     }
                     case 2: case 4: {
                     com.spire.presentation.packages.sprqk recoveredValue410 = ((com.spire.presentation.packages.sprulb)(this)).spr_u00A7_;
                     ((com.spire.presentation.packages.sprqk)(recoveredValue410)).spr_u2510_((boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprt)(recoveredValue395));
                     return;
                     }
                     default: {
                     java.security.InvalidParameterException recoveredValue422 = new java.security.InvalidParameterException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprklg.spr_u2156__u201C_((java.lang.String)(("gRyR}K|\u001c}L\u007fSvY2"))))))))).append((int)(arg0))))).append((java.lang.String)((com.spire.presentation.packages.sprkkaa.spr_u2156__u201C_((java.lang.String)(("c\\\"_0I'"))))))))).toString())));
                     throw recoveredValue422;
                     }
                  }
               } catch (java.lang.Exception recoveredValue423) {
                  java.security.InvalidKeyException recoveredValue426 = new java.security.InvalidKeyException((java.lang.String)((((java.lang.Exception)(recoveredValue423)).getMessage())));
                  throw recoveredValue426;
               }
            } else {
               boolean recoveredValue427 = ((java.lang.Object)(recoveredValue395) instanceof com.spire.presentation.packages.sprnjd);
               if ((recoveredValue427 ? 1 : 0) != 0) {
                  try {
                     switch ((int)(arg0)) {
                        case 1: case 3: {
                        com.spire.presentation.packages.sprulb recoveredValue428 = (com.spire.presentation.packages.sprulb)(this);
                        looprecoveredValue429: while (true) {
                           if (!(0 != 0)) {
                              com.spire.presentation.packages.sprqk recoveredValue430 = ((com.spire.presentation.packages.sprulb)(recoveredValue428)).spr_u00A7_;
                              ((com.spire.presentation.packages.sprqk)(recoveredValue430)).spr_u2510_((boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprt)(recoveredValue395));
                              return;
                           }
                           com.spire.presentation.packages.sprulb recoveredValue431 = (com.spire.presentation.packages.sprulb)(recoveredValue428);
                           recoveredValue428 = recoveredValue431;
                           continue looprecoveredValue429;
                        }
                        }
                        case 2: case 4: {
                        com.spire.presentation.packages.sprqk recoveredValue432 = ((com.spire.presentation.packages.sprulb)(this)).spr_u00A7_;
                        ((com.spire.presentation.packages.sprqk)(recoveredValue432)).spr_u2510_((boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprt)(recoveredValue395));
                        return;
                        }
                        default: {
                        java.security.InvalidParameterException recoveredValue444 = new java.security.InvalidParameterException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprklg.spr_u2156__u201C_((java.lang.String)(("gRyR}K|\u001c}L\u007fSvY2"))))))))).append((int)(arg0))))).append((java.lang.String)((com.spire.presentation.packages.sprkkaa.spr_u2156__u201C_((java.lang.String)(("c\\\"_0I'"))))))))).toString())));
                        throw recoveredValue444;
                        }
                     }
                  } catch (java.lang.Exception recoveredValue445) {
                     java.security.InvalidKeyException recoveredValue448 = new java.security.InvalidKeyException((java.lang.String)((((java.lang.Exception)(recoveredValue445)).getMessage())));
                     throw recoveredValue448;
                  }
               } else {
                  java.security.SecureRandom recoveredValue449 = arg3;
                  java.security.SecureRandom recoveredValue456;
                  joinrecoveredValue450: {
            if (arg3 != null) {
                     recoveredValue456 = (java.security.SecureRandom)(recoveredValue449);
                     break joinrecoveredValue450;
                  } else {
                     java.security.SecureRandom recoveredValue453 = new java.security.SecureRandom();
                     java.security.SecureRandom recoveredValue454 = recoveredValue453;
                     recoveredValue456 = (java.security.SecureRandom)(recoveredValue454);
                     break joinrecoveredValue450;
                  }
                  }
                  if (arg0 == 1) {
                     int recoveredValue457 = ((com.spire.presentation.packages.sprulb)(this)).spr_u2046_;
                     byte[] recoveredValue458 = new byte[recoveredValue457];
                     byte[] recoveredValue459 = recoveredValue458;
                     ((java.security.SecureRandom)(recoveredValue456)).nextBytes((byte[])(recoveredValue459));
                     com.spire.presentation.packages.sprnjd recoveredValue461 = new com.spire.presentation.packages.sprnjd((com.spire.presentation.packages.sprt)(recoveredValue395), (byte[])(recoveredValue459));
                     com.spire.presentation.packages.sprnjd recoveredValue462 = recoveredValue461;
                     com.spire.presentation.packages.sprnjd recoveredValue463 = (com.spire.presentation.packages.sprnjd)((java.lang.Object)(recoveredValue461));
                     ((com.spire.presentation.packages.sprulb)(this)).spr_u2031_ = recoveredValue463;
                     try {
                        switch ((int)(arg0)) {
                           case 1: case 3: {
                           com.spire.presentation.packages.sprulb recoveredValue464 = (com.spire.presentation.packages.sprulb)(this);
                           looprecoveredValue465: while (true) {
                              if (!(0 != 0)) {
                                 com.spire.presentation.packages.sprqk recoveredValue466 = ((com.spire.presentation.packages.sprulb)(recoveredValue464)).spr_u00A7_;
                                 ((com.spire.presentation.packages.sprqk)(recoveredValue466)).spr_u2510_((boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprt)(recoveredValue462));
                                 return;
                              }
                              com.spire.presentation.packages.sprulb recoveredValue467 = (com.spire.presentation.packages.sprulb)(recoveredValue464);
                              recoveredValue464 = recoveredValue467;
                              continue looprecoveredValue465;
                           }
                           }
                           case 2: case 4: {
                           com.spire.presentation.packages.sprqk recoveredValue468 = ((com.spire.presentation.packages.sprulb)(this)).spr_u00A7_;
                           ((com.spire.presentation.packages.sprqk)(recoveredValue468)).spr_u2510_((boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprt)(recoveredValue462));
                           return;
                           }
                           default: {
                           java.security.InvalidParameterException recoveredValue480 = new java.security.InvalidParameterException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprklg.spr_u2156__u201C_((java.lang.String)(("gRyR}K|\u001c}L\u007fSvY2"))))))))).append((int)(arg0))))).append((java.lang.String)((com.spire.presentation.packages.sprkkaa.spr_u2156__u201C_((java.lang.String)(("c\\\"_0I'"))))))))).toString())));
                           throw recoveredValue480;
                           }
                        }
                     } catch (java.lang.Exception recoveredValue481) {
                        java.security.InvalidKeyException recoveredValue484 = new java.security.InvalidKeyException((java.lang.String)((((java.lang.Exception)(recoveredValue481)).getMessage())));
                        throw recoveredValue484;
                     }
                  } else {
                     if (arg0 != 3) {
                        java.security.InvalidAlgorithmParameterException recoveredValue488 = new java.security.InvalidAlgorithmParameterException((java.lang.String)((com.spire.presentation.packages.sprkkaa.spr_u2156__u201C_((java.lang.String)(("-Cce\u0015\f0I7\f4D&BcC-IcI;\\&O7I'"))))));
                        throw recoveredValue488;
                     } else {
                        int recoveredValue489 = ((com.spire.presentation.packages.sprulb)(this)).spr_u2046_;
                        byte[] recoveredValue490 = new byte[recoveredValue489];
                        byte[] recoveredValue491 = recoveredValue490;
                        ((java.security.SecureRandom)(recoveredValue456)).nextBytes((byte[])(recoveredValue491));
                        com.spire.presentation.packages.sprnjd recoveredValue493 = new com.spire.presentation.packages.sprnjd((com.spire.presentation.packages.sprt)(recoveredValue395), (byte[])(recoveredValue491));
                        com.spire.presentation.packages.sprnjd recoveredValue494 = recoveredValue493;
                        com.spire.presentation.packages.sprnjd recoveredValue495 = (com.spire.presentation.packages.sprnjd)((java.lang.Object)(recoveredValue493));
                        ((com.spire.presentation.packages.sprulb)(this)).spr_u2031_ = recoveredValue495;
                        try {
                           switch ((int)(arg0)) {
                              case 1: case 3: {
                              com.spire.presentation.packages.sprulb recoveredValue496 = (com.spire.presentation.packages.sprulb)(this);
                              looprecoveredValue497: while (true) {
                                 if (!(0 != 0)) {
                                    com.spire.presentation.packages.sprqk recoveredValue498 = ((com.spire.presentation.packages.sprulb)(recoveredValue496)).spr_u00A7_;
                                    ((com.spire.presentation.packages.sprqk)(recoveredValue498)).spr_u2510_((boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprt)(recoveredValue494));
                                    return;
                                 }
                                 com.spire.presentation.packages.sprulb recoveredValue499 = (com.spire.presentation.packages.sprulb)(recoveredValue496);
                                 recoveredValue496 = recoveredValue499;
                                 continue looprecoveredValue497;
                              }
                              }
                              case 2: case 4: {
                              com.spire.presentation.packages.sprqk recoveredValue500 = ((com.spire.presentation.packages.sprulb)(this)).spr_u00A7_;
                              ((com.spire.presentation.packages.sprqk)(recoveredValue500)).spr_u2510_((boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprt)(recoveredValue494));
                              return;
                              }
                              default: {
                              java.security.InvalidParameterException recoveredValue512 = new java.security.InvalidParameterException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprklg.spr_u2156__u201C_((java.lang.String)(("gRyR}K|\u001c}L\u007fSvY2"))))))))).append((int)(arg0))))).append((java.lang.String)((com.spire.presentation.packages.sprkkaa.spr_u2156__u201C_((java.lang.String)(("c\\\"_0I'"))))))))).toString())));
                              throw recoveredValue512;
                              }
                           }
                        } catch (java.lang.Exception recoveredValue513) {
                           java.security.InvalidKeyException recoveredValue516 = new java.security.InvalidKeyException((java.lang.String)((((java.lang.Exception)(recoveredValue513)).getMessage())));
                           throw recoveredValue516;
                        }
                     }
                  }
               }
            }
         }
      }
   }

   @Override
   public int engineGetOutputSize(int i) {
      return i;
   }

   @Override
   public void engineSetPadding(String s) throws NoSuchPaddingException {
      if (!s.equalsIgnoreCase(sprklg.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\SB]vX{Ru"))) {
         throw new NoSuchPaddingException(
            new StringBuilder()
               .insert(0, sprkkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("|\"H'E-Kc"))
               .append(s)
               .append(sprklg.spr_u2156__u201C_/* $VF was: spr⅖“ */("2I|W|SeR<"))
               .toString()
         );
      }
   }

   @Override
   public int engineGetKeySize(Key key) {
      return key.getEncoded().length * 8;
   }

   

   @Override
   public byte[] engineUpdate(byte[] abyte, int i, int j) {
      byte[] abyte2 = new byte[j];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      this.spr_u00A7_.spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(abyte, i, j, abyte1, 0);
      return abyte2;
   }

   @Override
   public int engineDoFinal(byte[] abyte, int i, int j, byte[] abyte1, int k) {
      if (j != 0) {
         this.spr_u00A7_.spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(abyte, i, j, abyte1, k);
      }

      this.spr_u00A7_.spr_u2504_/* $VF was: spr┄ */();
      return j;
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
   public byte[] engineGetIV() {
      return this.spr_u2031_ != null ? this.spr_u2031_.spr_u252A_/* $VF was: spr┪ */() : null;
   }

   @Override
   public void engineSetMode(String s) {
      if (!s.equalsIgnoreCase(sprkkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006o\u0001"))) {
         throw new IllegalArgumentException(
            new StringBuilder().insert(0, sprklg.spr_u2156__u201C_/* $VF was: spr⅖“ */("q]|\u001bf\u001caIbL}Nf\u001c\u007fSvY2")).append(s).toString()
         );
      }
   }

   @Override
   public AlgorithmParameters engineGetParameters() {
      if (this.spr_uFEFF__u2014_ == null && this.spr_u2026_ != null) {
         try {
            AlgorithmParameters algorithmparameters;
            (algorithmparameters = AlgorithmParameters.getInstance(this.spr_u201D_, "BC")).init(this.spr_u2026_);
            return algorithmparameters;
         } catch (Exception exception) {
            return null;
         }
      } else {
         return this.spr_uFEFF__u2014_;
      }
   }

   @Override
   public void engineInit(int i, Key key, AlgorithmParameters algorithmparameters, SecureRandom securerandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
      AlgorithmParameterSpec algorithmparameterspec = null;
      if (algorithmparameters != null) {
         int j;
         int k = j = 0;

         while (true) {
            if (k != this.spr_u203C_.length) {
               try {
                  algorithmparameterspec = algorithmparameters.getParameterSpec(this.spr_u203C_[j]);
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
                  .insert(0, sprkkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(" M-\u000b7\f+M-H/Ic\\\"^\"A&X&^c"))
                  .append(algorithmparameters.toString())
                  .toString()
            );
         }
      }

      this.engineInit(i, key, algorithmparameterspec, securerandom);
      this.spr_uFEFF__u2014_ = algorithmparameters;
   }

   @Override
   public int engineUpdate(byte[] abyte, int i, int j, byte[] abyte1, int k) throws ShortBufferException {
      try {
         this.spr_u00A7_.spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(abyte, i, j, abyte1, k);
         return j;
      } catch (sprjkd sprjkd) {
         throw new ShortBufferException(sprjkd.getMessage());
      }
   }

   @Override
   public int engineGetBlockSize() {
      return 0;
   }


   public sprulb(com.spire.presentation.packages.sprqk arg0, int arg1) {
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
      this.spr_u203C_ = recoveredValue0;
      this.spr_u2046_ = 0;
      this.spr_u2026_ = null;
      this.spr_u201D_ = null;
      this.spr_u00A7_ = arg0;
      this.spr_u2046_ = arg1;
      return;
   }
}
