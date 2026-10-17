package com.spire.presentation.packages;

import com.spire.presentation.charts.entity.ChartLegend;
import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.InvalidParameterException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.ShortBufferException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEParameterSpec;
import javax.crypto.spec.RC2ParameterSpec;
import javax.crypto.spec.RC5ParameterSpec;

public class sprnii extends sprmki implements sprjy {
   private String spr_u232D_;
   private sprvv spr_u222E_;
   private PBEParameterSpec spr_u232C_;
   private int spr_u224B_;
   private int spr_u2042_;
   private int spr_u2030_;
   private sprkpk spr_u201D_;
   private Class[] spr_u2031_;

   @Override
   public byte[] engineUpdate(byte[] abyte, int i, int j) {
      byte[] abyte2 = new byte[j];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      this.spr_u222E_.spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(abyte, i, j, abyte1, 0);
      return abyte2;
   }

   

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   @Override
   public AlgorithmParameters engineGetParameters() {
      if (super.spr_u203C_ == null) {
         if (this.spr_u232C_ != null) {
            try {
               AlgorithmParameters algorithmparameters;
               (algorithmparameters = this.spr_u2157__u233C_/* $VF was: spr⅗⌼ */(this.spr_u232D_)).init(this.spr_u232C_);
               return algorithmparameters;
            } catch (Exception exception) {
               return null;
            }
         }

         if (this.spr_u201D_ != null) {
            String s;
            if ((s = this.spr_u222E_.spr_u2589_/* $VF was: spr▉ */()).indexOf(47) >= 0) {
               s = s.substring(0, s.indexOf(47));
            }

            sprnii sprnii;
            if (s.startsWith(spramk.spr_u2156__u201C_/* $VF was: spr⅖“ */("jEHnAL\u001e\u0018\u001a\u0014"))) {
               s = ChartLegend.spr_u2156__u201C_/* $VF was: spr⅖“ */("9Y\u001br\u0012PM\u0004I\b");
               sprnii = this;
            } else if (s.startsWith(spramk.spr_u2156__u201C_/* $VF was: spr⅖“ */("j[L@C"))) {
               s = ChartLegend.spr_u2156__u201C_/* $VF was: spr⅖“ */("v\bP\u0013_\f\u0000");
               sprnii = this;
            } else {
               if (s.startsWith(spramk.spr_u2156__u201C_/* $VF was: spr⅖“ */("an"))) {
                  int i = s.indexOf(45);
                  s = new StringBuilder().insert(0, s.substring(0, i)).append(s.substring(i + 1)).toString();
               }

               try {
                  sprnii = this;
               } catch (Exception exception2) {
                  throw new RuntimeException(exception2.toString());
               }
            }

            try {
               super.spr_u203C_ = this.spr_u2157__u233C_/* $VF was: spr⅗⌼ */(s);
               super.spr_u203C_.init(new IvParameterSpec(this.spr_u201D_.spr_u252A_/* $VF was: spr┪ */()));
            } catch (Exception exception1) {
               throw new RuntimeException(exception1.toString());
            }

            return super.spr_u203C_;
         }
      }

      return super.spr_u203C_;
   }

   @Override
   public void engineInit(int i, Key key, AlgorithmParameters algorithmparameters, SecureRandom securerandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
      AlgorithmParameterSpec algorithmparameterspec = null;
      if (algorithmparameters != null && (algorithmparameterspec = sprmfi.spr_u258B__u233C_/* $VF was: spr▋⌼ */(algorithmparameters, this.spr_u2031_)) == null) {
         throw new InvalidAlgorithmParameterException(
            new StringBuilder()
               .insert(0, ChartLegend.spr_u2156__u201C_/* $VF was: spr⅖“ */("R\u001b_]EZY\u001b_\u001e]\u001f\u0011\nP\bP\u0017T\u000eT\b\u0011"))
               .append(algorithmparameters.toString())
               .toString()
         );
      }

      this.engineInit(i, key, algorithmparameterspec, securerandom);
      super.spr_u203C_ = algorithmparameters;
   }

   @Override
   public int engineUpdate(byte[] abyte, int i, int j, byte[] abyte1, int k) throws ShortBufferException {
      if (k + j > abyte1.length) {
         throw new ShortBufferException(spramk.spr_u2156__u201C_/* $VF was: spr⅖“ */("FX]]\\Y\tO\\KOH[\r]BF\rZEF_]\rOB[\r@CYX]\u0003"));
      }

      try {
         this.spr_u222E_.spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(abyte, i, j, abyte1, k);
         return j;
      } catch (sprddl sprddl) {
         throw new IllegalStateException(sprddl.getMessage());
      }
   }

   @Override
   public byte[] engineDoFinal(byte[] abyte, int i, int j) {
      if (j != 0) {
         byte[] abyte1 = this.engineUpdate(abyte, i, j);
         this.spr_u222E_.spr_u2504_/* $VF was: spr┄ */();
         return abyte1;
      } else {
         this.spr_u222E_.spr_u2504_/* $VF was: spr┄ */();
         byte[] abyte2 = new byte[0];
         boolean flag = true;
         return abyte2;
      }
   }

   @Override
   public int engineGetKeySize(Key key) {
      return key.getEncoded().length * 8;
   }

   @Override
   public void engineSetPadding(String s) throws NoSuchPaddingException {
      if (!s.equalsIgnoreCase(ChartLegend.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007f\u0015a\u001bU\u001eX\u0014V"))) {
         throw new NoSuchPaddingException(
            new StringBuilder()
               .insert(0, spramk.spr_u2156__u201C_/* $VF was: spr⅖“ */("yLMI@CN\r"))
               .append(s)
               .append(ChartLegend.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011\u000f_\u0011_\u0015F\u0014\u001f"))
               .toString()
         );
      }
   }

   @Override
   public byte[] engineGetIV() {
      return this.spr_u201D_ != null ? this.spr_u201D_.spr_u252A_/* $VF was: spr┪ */() : null;
   }

   

   @Override
   public int engineGetBlockSize() {
      return 0;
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
   public void engineSetMode(String s) throws NoSuchAlgorithmException {
      if (!s.equalsIgnoreCase(spramk.spr_u2156__u201C_/* $VF was: spr⅖“ */("hjo")) && !s.equals(ChartLegend.spr_u2156__u201C_/* $VF was: spr⅖“ */("4~4t"))) {
         throw new NoSuchAlgorithmException(
            new StringBuilder().insert(0, spramk.spr_u2156__u201C_/* $VF was: spr⅖“ */("NHC\u000eY\t^\\]YB[Y\t@FIL\r")).append(s).toString()
         );
      }
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   @Override
   public void engineInit(int arg0, java.security.Key arg1, java.security.spec.AlgorithmParameterSpec arg2, java.security.SecureRandom arg3) throws java.security.InvalidKeyException, java.security.InvalidAlgorithmParameterException {
      ((com.spire.presentation.packages.sprnii)(this)).spr_u232C_ = null;
      ((com.spire.presentation.packages.sprnii)(this)).spr_u232D_ = null;
      ((com.spire.presentation.packages.sprmki)(this)).spr_u203C_ = null;
      boolean recoveredValue0 = ((java.lang.Object)(arg1) instanceof javax.crypto.SecretKey);
      if (!((recoveredValue0 ? 1 : 0) != 0)) {
         java.security.InvalidKeyException recoveredValue13 = new java.security.InvalidKeyException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.charts.entity.ChartLegend.spr_u2156__u201C_((java.lang.String)(("1T\u0003\u0011\u001c^\b\u0011\u001b]\u001d^\bX\u000eY\u0017\u0011"))))))))).append((java.lang.String)((((java.security.Key)(arg1)).getAlgorithm())))))).append((java.lang.String)((com.spire.presentation.packages.spramk.spr_u2156__u201C_((java.lang.String)(("\tCFY\t^\\D]LKAL\rOB[\rZTD@LY[DJ\rLC[TYY@BG\u0003"))))))))).toString())));
         throw recoveredValue13;
      }
      boolean recoveredValue14 = ((java.lang.Object)(arg1) instanceof com.spire.presentation.packages.spruck);
      if ((recoveredValue14 ? 1 : 0) == 0) {
         boolean recoveredValue15 = ((java.lang.Object)(arg1) instanceof com.spire.presentation.packages.sprgbi);
         if ((recoveredValue15 ? 1 : 0) == 0) {
            if (arg2 != null) {
               boolean recoveredValue16 = ((java.lang.Object)(arg2) instanceof javax.crypto.spec.IvParameterSpec);
               if ((recoveredValue16 ? 1 : 0) == 0) {
                  java.security.InvalidAlgorithmParameterException recoveredValue20 = new java.security.InvalidAlgorithmParameterException((java.lang.String)((com.spire.presentation.charts.entity.ChartLegend.spr_u2156__u201C_((java.lang.String)(("D\u0014Z\u0014^\r_ZA\u001bC\u001b\\\u001fE\u001fCZE\u0003A\u001f\u001f"))))));
                  throw recoveredValue20;
               } else {
                  com.spire.presentation.packages.sprkpk recoveredValue27 = new com.spire.presentation.packages.sprkpk((com.spire.presentation.packages.sprbj)((new com.spire.presentation.packages.sprtpk((byte[])((((java.security.Key)(arg1)).getEncoded()))))), (byte[])((((javax.crypto.spec.IvParameterSpec)(((javax.crypto.spec.IvParameterSpec)((java.lang.Object)(arg2))))).getIV())));
                  com.spire.presentation.packages.sprkpk recoveredValue28 = recoveredValue27;
                  com.spire.presentation.packages.sprkpk recoveredValue29 = (com.spire.presentation.packages.sprkpk)((java.lang.Object)(recoveredValue28));
                  ((com.spire.presentation.packages.sprnii)(this)).spr_u201D_ = recoveredValue29;
                  int recoveredValue30 = ((com.spire.presentation.packages.sprnii)(this)).spr_u224B_;
                  if (recoveredValue30 == 0) {
                     try {
                        switch ((int)(arg0)) {
                           case 1: case 3: {
                           com.spire.presentation.packages.sprnii recoveredValue31 = (com.spire.presentation.packages.sprnii)(this);
                           looprecoveredValue32: while (true) {
                              if (!(0 != 0)) {
                                 com.spire.presentation.packages.sprvv recoveredValue33 = ((com.spire.presentation.packages.sprnii)(recoveredValue31)).spr_u222E_;
                                 ((com.spire.presentation.packages.sprvv)(recoveredValue33)).spr_u25A8__uFEFF__u2014_((boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprbj)(recoveredValue28));
                                 return;
                              }
                              com.spire.presentation.packages.sprnii recoveredValue34 = (com.spire.presentation.packages.sprnii)(recoveredValue31);
                              recoveredValue31 = recoveredValue34;
                              continue looprecoveredValue32;
                           }
                           }
                           case 2: case 4: {
                           com.spire.presentation.packages.sprvv recoveredValue35 = ((com.spire.presentation.packages.sprnii)(this)).spr_u222E_;
                           ((com.spire.presentation.packages.sprvv)(recoveredValue35)).spr_u25A8__uFEFF__u2014_((boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprbj)(recoveredValue28));
                           return;
                           }
                           default: {
                           java.security.InvalidParameterException recoveredValue47 = new java.security.InvalidParameterException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.charts.entity.ChartLegend.spr_u2156__u201C_((java.lang.String)(("D\u0014Z\u0014^\r_Z^\n\\\u0015U\u001f\u0011"))))))))).append((int)(arg0))))).append((java.lang.String)((com.spire.presentation.packages.spramk.spr_u2156__u201C_((java.lang.String)(("\rYLZ^LI"))))))))).toString())));
                           throw recoveredValue47;
                           }
                        }
                     } catch (java.lang.Exception recoveredValue48) {
                        java.security.InvalidKeyException recoveredValue51 = new java.security.InvalidKeyException((java.lang.String)((((java.lang.Exception)(recoveredValue48)).getMessage())));
                        throw recoveredValue51;
                     }
                  } else {
                     boolean recoveredValue52 = ((java.lang.Object)(recoveredValue28) instanceof com.spire.presentation.packages.sprkpk);
                     if ((recoveredValue52 ? 1 : 0) != 0) {
                        try {
                           switch ((int)(arg0)) {
                              case 1: case 3: {
                              com.spire.presentation.packages.sprnii recoveredValue53 = (com.spire.presentation.packages.sprnii)(this);
                              looprecoveredValue54: while (true) {
                                 if (!(0 != 0)) {
                                    com.spire.presentation.packages.sprvv recoveredValue55 = ((com.spire.presentation.packages.sprnii)(recoveredValue53)).spr_u222E_;
                                    ((com.spire.presentation.packages.sprvv)(recoveredValue55)).spr_u25A8__uFEFF__u2014_((boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprbj)(recoveredValue28));
                                    return;
                                 }
                                 com.spire.presentation.packages.sprnii recoveredValue56 = (com.spire.presentation.packages.sprnii)(recoveredValue53);
                                 recoveredValue53 = recoveredValue56;
                                 continue looprecoveredValue54;
                              }
                              }
                              case 2: case 4: {
                              com.spire.presentation.packages.sprvv recoveredValue57 = ((com.spire.presentation.packages.sprnii)(this)).spr_u222E_;
                              ((com.spire.presentation.packages.sprvv)(recoveredValue57)).spr_u25A8__uFEFF__u2014_((boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprbj)(recoveredValue28));
                              return;
                              }
                              default: {
                              java.security.InvalidParameterException recoveredValue69 = new java.security.InvalidParameterException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.charts.entity.ChartLegend.spr_u2156__u201C_((java.lang.String)(("D\u0014Z\u0014^\r_Z^\n\\\u0015U\u001f\u0011"))))))))).append((int)(arg0))))).append((java.lang.String)((com.spire.presentation.packages.spramk.spr_u2156__u201C_((java.lang.String)(("\rYLZ^LI"))))))))).toString())));
                              throw recoveredValue69;
                              }
                           }
                        } catch (java.lang.Exception recoveredValue70) {
                           java.security.InvalidKeyException recoveredValue73 = new java.security.InvalidKeyException((java.lang.String)((((java.lang.Exception)(recoveredValue70)).getMessage())));
                           throw recoveredValue73;
                        }
                     } else {
                        java.security.SecureRandom recoveredValue74 = arg3;
                        java.security.SecureRandom recoveredValue80;
                        joinrecoveredValue75: {
                  if (arg3 != null) {
                           recoveredValue80 = (java.security.SecureRandom)(recoveredValue74);
                           break joinrecoveredValue75;
                        } else {
                           java.security.SecureRandom recoveredValue77 = com.spire.presentation.packages.sprybl.spr_u21C6__uFEFF__u2014_();
                           java.security.SecureRandom recoveredValue78 = recoveredValue77;
                           recoveredValue80 = (java.security.SecureRandom)(recoveredValue78);
                           break joinrecoveredValue75;
                        }
                        }
                        if (arg0 == 1) {
                           int recoveredValue81 = ((com.spire.presentation.packages.sprnii)(this)).spr_u224B_;
                           byte[] recoveredValue82 = new byte[recoveredValue81];
                           byte[] recoveredValue83 = recoveredValue82;
                           ((java.security.SecureRandom)(recoveredValue80)).nextBytes((byte[])(recoveredValue83));
                           com.spire.presentation.packages.sprkpk recoveredValue85 = new com.spire.presentation.packages.sprkpk((com.spire.presentation.packages.sprbj)(recoveredValue28), (byte[])(recoveredValue83));
                           com.spire.presentation.packages.sprkpk recoveredValue86 = recoveredValue85;
                           com.spire.presentation.packages.sprkpk recoveredValue87 = (com.spire.presentation.packages.sprkpk)((java.lang.Object)(recoveredValue85));
                           ((com.spire.presentation.packages.sprnii)(this)).spr_u201D_ = recoveredValue87;
                           try {
                              switch ((int)(arg0)) {
                                 case 1: case 3: {
                                 com.spire.presentation.packages.sprnii recoveredValue88 = (com.spire.presentation.packages.sprnii)(this);
                                 looprecoveredValue89: while (true) {
                                    if (!(0 != 0)) {
                                       com.spire.presentation.packages.sprvv recoveredValue90 = ((com.spire.presentation.packages.sprnii)(recoveredValue88)).spr_u222E_;
                                       ((com.spire.presentation.packages.sprvv)(recoveredValue90)).spr_u25A8__uFEFF__u2014_((boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprbj)(recoveredValue86));
                                       return;
                                    }
                                    com.spire.presentation.packages.sprnii recoveredValue91 = (com.spire.presentation.packages.sprnii)(recoveredValue88);
                                    recoveredValue88 = recoveredValue91;
                                    continue looprecoveredValue89;
                                 }
                                 }
                                 case 2: case 4: {
                                 com.spire.presentation.packages.sprvv recoveredValue92 = ((com.spire.presentation.packages.sprnii)(this)).spr_u222E_;
                                 ((com.spire.presentation.packages.sprvv)(recoveredValue92)).spr_u25A8__uFEFF__u2014_((boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprbj)(recoveredValue86));
                                 return;
                                 }
                                 default: {
                                 java.security.InvalidParameterException recoveredValue104 = new java.security.InvalidParameterException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.charts.entity.ChartLegend.spr_u2156__u201C_((java.lang.String)(("D\u0014Z\u0014^\r_Z^\n\\\u0015U\u001f\u0011"))))))))).append((int)(arg0))))).append((java.lang.String)((com.spire.presentation.packages.spramk.spr_u2156__u201C_((java.lang.String)(("\rYLZ^LI"))))))))).toString())));
                                 throw recoveredValue104;
                                 }
                              }
                           } catch (java.lang.Exception recoveredValue105) {
                              java.security.InvalidKeyException recoveredValue108 = new java.security.InvalidKeyException((java.lang.String)((((java.lang.Exception)(recoveredValue105)).getMessage())));
                              throw recoveredValue108;
                           }
                        } else {
                           if (arg0 != 3) {
                              java.security.InvalidAlgorithmParameterException recoveredValue112 = new java.security.InvalidAlgorithmParameterException((java.lang.String)((com.spire.presentation.packages.spramk.spr_u2156__u201C_((java.lang.String)(("CF\r`{\t^LY\tZAHG\rFCL\rLUYHJYLI"))))));
                              throw recoveredValue112;
                           } else {
                              int recoveredValue113 = ((com.spire.presentation.packages.sprnii)(this)).spr_u224B_;
                              byte[] recoveredValue114 = new byte[recoveredValue113];
                              byte[] recoveredValue115 = recoveredValue114;
                              ((java.security.SecureRandom)(recoveredValue80)).nextBytes((byte[])(recoveredValue115));
                              com.spire.presentation.packages.sprkpk recoveredValue117 = new com.spire.presentation.packages.sprkpk((com.spire.presentation.packages.sprbj)(recoveredValue28), (byte[])(recoveredValue115));
                              com.spire.presentation.packages.sprkpk recoveredValue118 = recoveredValue117;
                              com.spire.presentation.packages.sprkpk recoveredValue119 = (com.spire.presentation.packages.sprkpk)((java.lang.Object)(recoveredValue117));
                              ((com.spire.presentation.packages.sprnii)(this)).spr_u201D_ = recoveredValue119;
                              try {
                                 switch ((int)(arg0)) {
                                    case 1: case 3: {
                                    com.spire.presentation.packages.sprnii recoveredValue120 = (com.spire.presentation.packages.sprnii)(this);
                                    looprecoveredValue121: while (true) {
                                       if (!(0 != 0)) {
                                          com.spire.presentation.packages.sprvv recoveredValue122 = ((com.spire.presentation.packages.sprnii)(recoveredValue120)).spr_u222E_;
                                          ((com.spire.presentation.packages.sprvv)(recoveredValue122)).spr_u25A8__uFEFF__u2014_((boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprbj)(recoveredValue118));
                                          return;
                                       }
                                       com.spire.presentation.packages.sprnii recoveredValue123 = (com.spire.presentation.packages.sprnii)(recoveredValue120);
                                       recoveredValue120 = recoveredValue123;
                                       continue looprecoveredValue121;
                                    }
                                    }
                                    case 2: case 4: {
                                    com.spire.presentation.packages.sprvv recoveredValue124 = ((com.spire.presentation.packages.sprnii)(this)).spr_u222E_;
                                    ((com.spire.presentation.packages.sprvv)(recoveredValue124)).spr_u25A8__uFEFF__u2014_((boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprbj)(recoveredValue118));
                                    return;
                                    }
                                    default: {
                                    java.security.InvalidParameterException recoveredValue136 = new java.security.InvalidParameterException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.charts.entity.ChartLegend.spr_u2156__u201C_((java.lang.String)(("D\u0014Z\u0014^\r_Z^\n\\\u0015U\u001f\u0011"))))))))).append((int)(arg0))))).append((java.lang.String)((com.spire.presentation.packages.spramk.spr_u2156__u201C_((java.lang.String)(("\rYLZ^LI"))))))))).toString())));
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
               int recoveredValue141 = ((com.spire.presentation.packages.sprnii)(this)).spr_u2030_;
               if (!(recoveredValue141 <= 0)) {
                  java.security.InvalidKeyException recoveredValue145 = new java.security.InvalidKeyException((java.lang.String)((com.spire.presentation.packages.spramk.spr_u2156__u201C_((java.lang.String)(("hANB[D]ED\r[HXX@_L^\tL\t}kh\tFLT"))))));
                  throw recoveredValue145;
               }
               com.spire.presentation.packages.sprtpk recoveredValue148 = new com.spire.presentation.packages.sprtpk((byte[])((((java.security.Key)(arg1)).getEncoded())));
               com.spire.presentation.packages.sprtpk recoveredValue149 = recoveredValue148;
               int recoveredValue150 = ((com.spire.presentation.packages.sprnii)(this)).spr_u224B_;
               if (recoveredValue150 == 0) {
                  try {
                     switch ((int)(arg0)) {
                        case 1: case 3: {
                        com.spire.presentation.packages.sprnii recoveredValue151 = (com.spire.presentation.packages.sprnii)(this);
                        looprecoveredValue152: while (true) {
                           if (!(0 != 0)) {
                              com.spire.presentation.packages.sprvv recoveredValue153 = ((com.spire.presentation.packages.sprnii)(recoveredValue151)).spr_u222E_;
                              ((com.spire.presentation.packages.sprvv)(recoveredValue153)).spr_u25A8__uFEFF__u2014_((boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprbj)(recoveredValue149));
                              return;
                           }
                           com.spire.presentation.packages.sprnii recoveredValue154 = (com.spire.presentation.packages.sprnii)(recoveredValue151);
                           recoveredValue151 = recoveredValue154;
                           continue looprecoveredValue152;
                        }
                        }
                        case 2: case 4: {
                        com.spire.presentation.packages.sprvv recoveredValue155 = ((com.spire.presentation.packages.sprnii)(this)).spr_u222E_;
                        ((com.spire.presentation.packages.sprvv)(recoveredValue155)).spr_u25A8__uFEFF__u2014_((boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprbj)(recoveredValue149));
                        return;
                        }
                        default: {
                        java.security.InvalidParameterException recoveredValue167 = new java.security.InvalidParameterException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.charts.entity.ChartLegend.spr_u2156__u201C_((java.lang.String)(("D\u0014Z\u0014^\r_Z^\n\\\u0015U\u001f\u0011"))))))))).append((int)(arg0))))).append((java.lang.String)((com.spire.presentation.packages.spramk.spr_u2156__u201C_((java.lang.String)(("\rYLZ^LI"))))))))).toString())));
                        throw recoveredValue167;
                        }
                     }
                  } catch (java.lang.Exception recoveredValue168) {
                     java.security.InvalidKeyException recoveredValue171 = new java.security.InvalidKeyException((java.lang.String)((((java.lang.Exception)(recoveredValue168)).getMessage())));
                     throw recoveredValue171;
                  }
               } else {
                  boolean recoveredValue172 = ((java.lang.Object)(recoveredValue149) instanceof com.spire.presentation.packages.sprkpk);
                  if ((recoveredValue172 ? 1 : 0) != 0) {
                     try {
                        switch ((int)(arg0)) {
                           case 1: case 3: {
                           com.spire.presentation.packages.sprnii recoveredValue173 = (com.spire.presentation.packages.sprnii)(this);
                           looprecoveredValue174: while (true) {
                              if (!(0 != 0)) {
                                 com.spire.presentation.packages.sprvv recoveredValue175 = ((com.spire.presentation.packages.sprnii)(recoveredValue173)).spr_u222E_;
                                 ((com.spire.presentation.packages.sprvv)(recoveredValue175)).spr_u25A8__uFEFF__u2014_((boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprbj)(recoveredValue149));
                                 return;
                              }
                              com.spire.presentation.packages.sprnii recoveredValue176 = (com.spire.presentation.packages.sprnii)(recoveredValue173);
                              recoveredValue173 = recoveredValue176;
                              continue looprecoveredValue174;
                           }
                           }
                           case 2: case 4: {
                           com.spire.presentation.packages.sprvv recoveredValue177 = ((com.spire.presentation.packages.sprnii)(this)).spr_u222E_;
                           ((com.spire.presentation.packages.sprvv)(recoveredValue177)).spr_u25A8__uFEFF__u2014_((boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprbj)(recoveredValue149));
                           return;
                           }
                           default: {
                           java.security.InvalidParameterException recoveredValue189 = new java.security.InvalidParameterException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.charts.entity.ChartLegend.spr_u2156__u201C_((java.lang.String)(("D\u0014Z\u0014^\r_Z^\n\\\u0015U\u001f\u0011"))))))))).append((int)(arg0))))).append((java.lang.String)((com.spire.presentation.packages.spramk.spr_u2156__u201C_((java.lang.String)(("\rYLZ^LI"))))))))).toString())));
                           throw recoveredValue189;
                           }
                        }
                     } catch (java.lang.Exception recoveredValue190) {
                        java.security.InvalidKeyException recoveredValue193 = new java.security.InvalidKeyException((java.lang.String)((((java.lang.Exception)(recoveredValue190)).getMessage())));
                        throw recoveredValue193;
                     }
                  } else {
                     java.security.SecureRandom recoveredValue194 = arg3;
                     java.security.SecureRandom recoveredValue200;
                     joinrecoveredValue195: {
               if (arg3 != null) {
                        recoveredValue200 = (java.security.SecureRandom)(recoveredValue194);
                        break joinrecoveredValue195;
                     } else {
                        java.security.SecureRandom recoveredValue197 = com.spire.presentation.packages.sprybl.spr_u21C6__uFEFF__u2014_();
                        java.security.SecureRandom recoveredValue198 = recoveredValue197;
                        recoveredValue200 = (java.security.SecureRandom)(recoveredValue198);
                        break joinrecoveredValue195;
                     }
                     }
                     if (arg0 == 1) {
                        int recoveredValue201 = ((com.spire.presentation.packages.sprnii)(this)).spr_u224B_;
                        byte[] recoveredValue202 = new byte[recoveredValue201];
                        byte[] recoveredValue203 = recoveredValue202;
                        ((java.security.SecureRandom)(recoveredValue200)).nextBytes((byte[])(recoveredValue203));
                        com.spire.presentation.packages.sprkpk recoveredValue205 = new com.spire.presentation.packages.sprkpk((com.spire.presentation.packages.sprbj)(recoveredValue149), (byte[])(recoveredValue203));
                        com.spire.presentation.packages.sprkpk recoveredValue206 = recoveredValue205;
                        com.spire.presentation.packages.sprkpk recoveredValue207 = (com.spire.presentation.packages.sprkpk)((java.lang.Object)(recoveredValue205));
                        ((com.spire.presentation.packages.sprnii)(this)).spr_u201D_ = recoveredValue207;
                        try {
                           switch ((int)(arg0)) {
                              case 1: case 3: {
                              com.spire.presentation.packages.sprnii recoveredValue208 = (com.spire.presentation.packages.sprnii)(this);
                              looprecoveredValue209: while (true) {
                                 if (!(0 != 0)) {
                                    com.spire.presentation.packages.sprvv recoveredValue210 = ((com.spire.presentation.packages.sprnii)(recoveredValue208)).spr_u222E_;
                                    ((com.spire.presentation.packages.sprvv)(recoveredValue210)).spr_u25A8__uFEFF__u2014_((boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprbj)(recoveredValue206));
                                    return;
                                 }
                                 com.spire.presentation.packages.sprnii recoveredValue211 = (com.spire.presentation.packages.sprnii)(recoveredValue208);
                                 recoveredValue208 = recoveredValue211;
                                 continue looprecoveredValue209;
                              }
                              }
                              case 2: case 4: {
                              com.spire.presentation.packages.sprvv recoveredValue212 = ((com.spire.presentation.packages.sprnii)(this)).spr_u222E_;
                              ((com.spire.presentation.packages.sprvv)(recoveredValue212)).spr_u25A8__uFEFF__u2014_((boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprbj)(recoveredValue206));
                              return;
                              }
                              default: {
                              java.security.InvalidParameterException recoveredValue224 = new java.security.InvalidParameterException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.charts.entity.ChartLegend.spr_u2156__u201C_((java.lang.String)(("D\u0014Z\u0014^\r_Z^\n\\\u0015U\u001f\u0011"))))))))).append((int)(arg0))))).append((java.lang.String)((com.spire.presentation.packages.spramk.spr_u2156__u201C_((java.lang.String)(("\rYLZ^LI"))))))))).toString())));
                              throw recoveredValue224;
                              }
                           }
                        } catch (java.lang.Exception recoveredValue225) {
                           java.security.InvalidKeyException recoveredValue228 = new java.security.InvalidKeyException((java.lang.String)((((java.lang.Exception)(recoveredValue225)).getMessage())));
                           throw recoveredValue228;
                        }
                     } else {
                        if (arg0 != 3) {
                           java.security.InvalidAlgorithmParameterException recoveredValue232 = new java.security.InvalidAlgorithmParameterException((java.lang.String)((com.spire.presentation.packages.spramk.spr_u2156__u201C_((java.lang.String)(("CF\r`{\t^LY\tZAHG\rFCL\rLUYHJYLI"))))));
                           throw recoveredValue232;
                        } else {
                           int recoveredValue233 = ((com.spire.presentation.packages.sprnii)(this)).spr_u224B_;
                           byte[] recoveredValue234 = new byte[recoveredValue233];
                           byte[] recoveredValue235 = recoveredValue234;
                           ((java.security.SecureRandom)(recoveredValue200)).nextBytes((byte[])(recoveredValue235));
                           com.spire.presentation.packages.sprkpk recoveredValue237 = new com.spire.presentation.packages.sprkpk((com.spire.presentation.packages.sprbj)(recoveredValue149), (byte[])(recoveredValue235));
                           com.spire.presentation.packages.sprkpk recoveredValue238 = recoveredValue237;
                           com.spire.presentation.packages.sprkpk recoveredValue239 = (com.spire.presentation.packages.sprkpk)((java.lang.Object)(recoveredValue237));
                           ((com.spire.presentation.packages.sprnii)(this)).spr_u201D_ = recoveredValue239;
                           try {
                              switch ((int)(arg0)) {
                                 case 1: case 3: {
                                 com.spire.presentation.packages.sprnii recoveredValue240 = (com.spire.presentation.packages.sprnii)(this);
                                 looprecoveredValue241: while (true) {
                                    if (!(0 != 0)) {
                                       com.spire.presentation.packages.sprvv recoveredValue242 = ((com.spire.presentation.packages.sprnii)(recoveredValue240)).spr_u222E_;
                                       ((com.spire.presentation.packages.sprvv)(recoveredValue242)).spr_u25A8__uFEFF__u2014_((boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprbj)(recoveredValue238));
                                       return;
                                    }
                                    com.spire.presentation.packages.sprnii recoveredValue243 = (com.spire.presentation.packages.sprnii)(recoveredValue240);
                                    recoveredValue240 = recoveredValue243;
                                    continue looprecoveredValue241;
                                 }
                                 }
                                 case 2: case 4: {
                                 com.spire.presentation.packages.sprvv recoveredValue244 = ((com.spire.presentation.packages.sprnii)(this)).spr_u222E_;
                                 ((com.spire.presentation.packages.sprvv)(recoveredValue244)).spr_u25A8__uFEFF__u2014_((boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprbj)(recoveredValue238));
                                 return;
                                 }
                                 default: {
                                 java.security.InvalidParameterException recoveredValue256 = new java.security.InvalidParameterException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.charts.entity.ChartLegend.spr_u2156__u201C_((java.lang.String)(("D\u0014Z\u0014^\r_Z^\n\\\u0015U\u001f\u0011"))))))))).append((int)(arg0))))).append((java.lang.String)((com.spire.presentation.packages.spramk.spr_u2156__u201C_((java.lang.String)(("\rYLZ^LI"))))))))).toString())));
                                 throw recoveredValue256;
                                 }
                              }
                           } catch (java.lang.Exception recoveredValue257) {
                              java.security.InvalidKeyException recoveredValue260 = new java.security.InvalidKeyException((java.lang.String)((((java.lang.Exception)(recoveredValue257)).getMessage())));
                              throw recoveredValue260;
                           }
                        }
                     }
                  }
               }
            }
         } else {
            com.spire.presentation.packages.sprgbi recoveredValue261 = (com.spire.presentation.packages.sprgbi)((java.lang.Object)(arg1));
            com.spire.presentation.packages.sprgbi recoveredValue262 = recoveredValue261;
            com.spire.presentation.packages.sprlem recoveredValue263 = ((com.spire.presentation.packages.sprgbi)(recoveredValue261)).spr_u203C__u201C_();
            joinrecoveredValue264: {
      if (recoveredValue263 == null) {
               java.lang.String recoveredValue265 = ((com.spire.presentation.packages.sprgbi)(recoveredValue262)).getAlgorithm();
               ((com.spire.presentation.packages.sprnii)(this)).spr_u232D_ = recoveredValue265;
               
               break joinrecoveredValue264;
            } else {
               com.spire.presentation.packages.sprlem recoveredValue267 = ((com.spire.presentation.packages.sprgbi)(recoveredValue262)).spr_u203C__u201C_();
               java.lang.String recoveredValue268 = ((com.spire.presentation.packages.sprlem)(recoveredValue267)).spr_u2539__u2018_();
               ((com.spire.presentation.packages.sprnii)(this)).spr_u232D_ = recoveredValue268;
               
               break joinrecoveredValue264;
            }
            }
            com.spire.presentation.packages.sprbj recoveredValue270 = ((com.spire.presentation.packages.sprgbi)(recoveredValue262)).spr_u2544__u2022_();
            if (recoveredValue270 == null) {
               boolean recoveredValue271 = ((java.lang.Object)(arg2) instanceof javax.crypto.spec.PBEParameterSpec);
               if ((recoveredValue271 ? 1 : 0) == 0) {
                  java.security.InvalidAlgorithmParameterException recoveredValue275 = new java.security.InvalidAlgorithmParameterException((java.lang.String)((com.spire.presentation.charts.entity.ChartLegend.spr_u2156__u201C_((java.lang.String)(("*s?\u0011\bT\u000bD\u0013C\u001fBZa8tZA\u001bC\u001b\\\u001fE\u001fC\t\u0011\u000e^ZS\u001f\u0011\tT\u000e\u001f"))))));
                  throw recoveredValue275;
               } else {
                  com.spire.presentation.packages.sprvv recoveredValue276 = ((com.spire.presentation.packages.sprnii)(this)).spr_u222E_;
                  java.lang.String recoveredValue277 = ((com.spire.presentation.packages.sprvv)(recoveredValue276)).spr_u2589_();
                  com.spire.presentation.packages.sprbj recoveredValue278 = com.spire.presentation.packages.sprjdi.spr_u21A1__u233E_((com.spire.presentation.packages.sprgbi)(recoveredValue262), (java.security.spec.AlgorithmParameterSpec)(arg2), (java.lang.String)(recoveredValue277));
                  com.spire.presentation.packages.sprbj recoveredValue279 = recoveredValue278;
                  javax.crypto.spec.PBEParameterSpec recoveredValue280 = (javax.crypto.spec.PBEParameterSpec)((java.lang.Object)(arg2));
                  ((com.spire.presentation.packages.sprnii)(this)).spr_u232C_ = recoveredValue280;
                  int recoveredValue281 = ((com.spire.presentation.packages.sprgbi)(recoveredValue262)).spr_u215C__u2031_();
                  joinrecoveredValue282: {
            if (recoveredValue281 == 0) {
                     
                     break joinrecoveredValue282;
                  } else {
                     com.spire.presentation.packages.sprkpk recoveredValue284 = (com.spire.presentation.packages.sprkpk)((java.lang.Object)(recoveredValue279));
                     ((com.spire.presentation.packages.sprnii)(this)).spr_u201D_ = recoveredValue284;
                     
                     break joinrecoveredValue282;
                  }
                  }
                  int recoveredValue286 = ((com.spire.presentation.packages.sprnii)(this)).spr_u224B_;
                  if (recoveredValue286 == 0) {
                     try {
                        switch ((int)(arg0)) {
                           case 1: case 3: {
                           com.spire.presentation.packages.sprnii recoveredValue287 = (com.spire.presentation.packages.sprnii)(this);
                           looprecoveredValue288: while (true) {
                              if (!(0 != 0)) {
                                 com.spire.presentation.packages.sprvv recoveredValue289 = ((com.spire.presentation.packages.sprnii)(recoveredValue287)).spr_u222E_;
                                 ((com.spire.presentation.packages.sprvv)(recoveredValue289)).spr_u25A8__uFEFF__u2014_((boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprbj)(recoveredValue279));
                                 return;
                              }
                              com.spire.presentation.packages.sprnii recoveredValue290 = (com.spire.presentation.packages.sprnii)(recoveredValue287);
                              recoveredValue287 = recoveredValue290;
                              continue looprecoveredValue288;
                           }
                           }
                           case 2: case 4: {
                           com.spire.presentation.packages.sprvv recoveredValue291 = ((com.spire.presentation.packages.sprnii)(this)).spr_u222E_;
                           ((com.spire.presentation.packages.sprvv)(recoveredValue291)).spr_u25A8__uFEFF__u2014_((boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprbj)(recoveredValue279));
                           return;
                           }
                           default: {
                           java.security.InvalidParameterException recoveredValue303 = new java.security.InvalidParameterException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.charts.entity.ChartLegend.spr_u2156__u201C_((java.lang.String)(("D\u0014Z\u0014^\r_Z^\n\\\u0015U\u001f\u0011"))))))))).append((int)(arg0))))).append((java.lang.String)((com.spire.presentation.packages.spramk.spr_u2156__u201C_((java.lang.String)(("\rYLZ^LI"))))))))).toString())));
                           throw recoveredValue303;
                           }
                        }
                     } catch (java.lang.Exception recoveredValue304) {
                        java.security.InvalidKeyException recoveredValue307 = new java.security.InvalidKeyException((java.lang.String)((((java.lang.Exception)(recoveredValue304)).getMessage())));
                        throw recoveredValue307;
                     }
                  } else {
                     boolean recoveredValue308 = ((java.lang.Object)(recoveredValue279) instanceof com.spire.presentation.packages.sprkpk);
                     if ((recoveredValue308 ? 1 : 0) != 0) {
                        try {
                           switch ((int)(arg0)) {
                              case 1: case 3: {
                              com.spire.presentation.packages.sprnii recoveredValue309 = (com.spire.presentation.packages.sprnii)(this);
                              looprecoveredValue310: while (true) {
                                 if (!(0 != 0)) {
                                    com.spire.presentation.packages.sprvv recoveredValue311 = ((com.spire.presentation.packages.sprnii)(recoveredValue309)).spr_u222E_;
                                    ((com.spire.presentation.packages.sprvv)(recoveredValue311)).spr_u25A8__uFEFF__u2014_((boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprbj)(recoveredValue279));
                                    return;
                                 }
                                 com.spire.presentation.packages.sprnii recoveredValue312 = (com.spire.presentation.packages.sprnii)(recoveredValue309);
                                 recoveredValue309 = recoveredValue312;
                                 continue looprecoveredValue310;
                              }
                              }
                              case 2: case 4: {
                              com.spire.presentation.packages.sprvv recoveredValue313 = ((com.spire.presentation.packages.sprnii)(this)).spr_u222E_;
                              ((com.spire.presentation.packages.sprvv)(recoveredValue313)).spr_u25A8__uFEFF__u2014_((boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprbj)(recoveredValue279));
                              return;
                              }
                              default: {
                              java.security.InvalidParameterException recoveredValue325 = new java.security.InvalidParameterException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.charts.entity.ChartLegend.spr_u2156__u201C_((java.lang.String)(("D\u0014Z\u0014^\r_Z^\n\\\u0015U\u001f\u0011"))))))))).append((int)(arg0))))).append((java.lang.String)((com.spire.presentation.packages.spramk.spr_u2156__u201C_((java.lang.String)(("\rYLZ^LI"))))))))).toString())));
                              throw recoveredValue325;
                              }
                           }
                        } catch (java.lang.Exception recoveredValue326) {
                           java.security.InvalidKeyException recoveredValue329 = new java.security.InvalidKeyException((java.lang.String)((((java.lang.Exception)(recoveredValue326)).getMessage())));
                           throw recoveredValue329;
                        }
                     } else {
                        java.security.SecureRandom recoveredValue330 = arg3;
                        java.security.SecureRandom recoveredValue336;
                        joinrecoveredValue331: {
                  if (arg3 != null) {
                           recoveredValue336 = (java.security.SecureRandom)(recoveredValue330);
                           break joinrecoveredValue331;
                        } else {
                           java.security.SecureRandom recoveredValue333 = com.spire.presentation.packages.sprybl.spr_u21C6__uFEFF__u2014_();
                           java.security.SecureRandom recoveredValue334 = recoveredValue333;
                           recoveredValue336 = (java.security.SecureRandom)(recoveredValue334);
                           break joinrecoveredValue331;
                        }
                        }
                        if (arg0 == 1) {
                           int recoveredValue337 = ((com.spire.presentation.packages.sprnii)(this)).spr_u224B_;
                           byte[] recoveredValue338 = new byte[recoveredValue337];
                           byte[] recoveredValue339 = recoveredValue338;
                           ((java.security.SecureRandom)(recoveredValue336)).nextBytes((byte[])(recoveredValue339));
                           com.spire.presentation.packages.sprkpk recoveredValue341 = new com.spire.presentation.packages.sprkpk((com.spire.presentation.packages.sprbj)(recoveredValue279), (byte[])(recoveredValue339));
                           com.spire.presentation.packages.sprkpk recoveredValue342 = recoveredValue341;
                           com.spire.presentation.packages.sprkpk recoveredValue343 = (com.spire.presentation.packages.sprkpk)((java.lang.Object)(recoveredValue341));
                           ((com.spire.presentation.packages.sprnii)(this)).spr_u201D_ = recoveredValue343;
                           try {
                              switch ((int)(arg0)) {
                                 case 1: case 3: {
                                 com.spire.presentation.packages.sprnii recoveredValue344 = (com.spire.presentation.packages.sprnii)(this);
                                 looprecoveredValue345: while (true) {
                                    if (!(0 != 0)) {
                                       com.spire.presentation.packages.sprvv recoveredValue346 = ((com.spire.presentation.packages.sprnii)(recoveredValue344)).spr_u222E_;
                                       ((com.spire.presentation.packages.sprvv)(recoveredValue346)).spr_u25A8__uFEFF__u2014_((boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprbj)(recoveredValue342));
                                       return;
                                    }
                                    com.spire.presentation.packages.sprnii recoveredValue347 = (com.spire.presentation.packages.sprnii)(recoveredValue344);
                                    recoveredValue344 = recoveredValue347;
                                    continue looprecoveredValue345;
                                 }
                                 }
                                 case 2: case 4: {
                                 com.spire.presentation.packages.sprvv recoveredValue348 = ((com.spire.presentation.packages.sprnii)(this)).spr_u222E_;
                                 ((com.spire.presentation.packages.sprvv)(recoveredValue348)).spr_u25A8__uFEFF__u2014_((boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprbj)(recoveredValue342));
                                 return;
                                 }
                                 default: {
                                 java.security.InvalidParameterException recoveredValue360 = new java.security.InvalidParameterException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.charts.entity.ChartLegend.spr_u2156__u201C_((java.lang.String)(("D\u0014Z\u0014^\r_Z^\n\\\u0015U\u001f\u0011"))))))))).append((int)(arg0))))).append((java.lang.String)((com.spire.presentation.packages.spramk.spr_u2156__u201C_((java.lang.String)(("\rYLZ^LI"))))))))).toString())));
                                 throw recoveredValue360;
                                 }
                              }
                           } catch (java.lang.Exception recoveredValue361) {
                              java.security.InvalidKeyException recoveredValue364 = new java.security.InvalidKeyException((java.lang.String)((((java.lang.Exception)(recoveredValue361)).getMessage())));
                              throw recoveredValue364;
                           }
                        } else {
                           if (arg0 != 3) {
                              java.security.InvalidAlgorithmParameterException recoveredValue368 = new java.security.InvalidAlgorithmParameterException((java.lang.String)((com.spire.presentation.packages.spramk.spr_u2156__u201C_((java.lang.String)(("CF\r`{\t^LY\tZAHG\rFCL\rLUYHJYLI"))))));
                              throw recoveredValue368;
                           } else {
                              int recoveredValue369 = ((com.spire.presentation.packages.sprnii)(this)).spr_u224B_;
                              byte[] recoveredValue370 = new byte[recoveredValue369];
                              byte[] recoveredValue371 = recoveredValue370;
                              ((java.security.SecureRandom)(recoveredValue336)).nextBytes((byte[])(recoveredValue371));
                              com.spire.presentation.packages.sprkpk recoveredValue373 = new com.spire.presentation.packages.sprkpk((com.spire.presentation.packages.sprbj)(recoveredValue279), (byte[])(recoveredValue371));
                              com.spire.presentation.packages.sprkpk recoveredValue374 = recoveredValue373;
                              com.spire.presentation.packages.sprkpk recoveredValue375 = (com.spire.presentation.packages.sprkpk)((java.lang.Object)(recoveredValue373));
                              ((com.spire.presentation.packages.sprnii)(this)).spr_u201D_ = recoveredValue375;
                              try {
                                 switch ((int)(arg0)) {
                                    case 1: case 3: {
                                    com.spire.presentation.packages.sprnii recoveredValue376 = (com.spire.presentation.packages.sprnii)(this);
                                    looprecoveredValue377: while (true) {
                                       if (!(0 != 0)) {
                                          com.spire.presentation.packages.sprvv recoveredValue378 = ((com.spire.presentation.packages.sprnii)(recoveredValue376)).spr_u222E_;
                                          ((com.spire.presentation.packages.sprvv)(recoveredValue378)).spr_u25A8__uFEFF__u2014_((boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprbj)(recoveredValue374));
                                          return;
                                       }
                                       com.spire.presentation.packages.sprnii recoveredValue379 = (com.spire.presentation.packages.sprnii)(recoveredValue376);
                                       recoveredValue376 = recoveredValue379;
                                       continue looprecoveredValue377;
                                    }
                                    }
                                    case 2: case 4: {
                                    com.spire.presentation.packages.sprvv recoveredValue380 = ((com.spire.presentation.packages.sprnii)(this)).spr_u222E_;
                                    ((com.spire.presentation.packages.sprvv)(recoveredValue380)).spr_u25A8__uFEFF__u2014_((boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprbj)(recoveredValue374));
                                    return;
                                    }
                                    default: {
                                    java.security.InvalidParameterException recoveredValue392 = new java.security.InvalidParameterException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.charts.entity.ChartLegend.spr_u2156__u201C_((java.lang.String)(("D\u0014Z\u0014^\r_Z^\n\\\u0015U\u001f\u0011"))))))))).append((int)(arg0))))).append((java.lang.String)((com.spire.presentation.packages.spramk.spr_u2156__u201C_((java.lang.String)(("\rYLZ^LI"))))))))).toString())));
                                    throw recoveredValue392;
                                    }
                                 }
                              } catch (java.lang.Exception recoveredValue393) {
                                 java.security.InvalidKeyException recoveredValue396 = new java.security.InvalidKeyException((java.lang.String)((((java.lang.Exception)(recoveredValue393)).getMessage())));
                                 throw recoveredValue396;
                              }
                           }
                        }
                     }
                  }
               }
            } else {
               com.spire.presentation.packages.sprbj recoveredValue397 = ((com.spire.presentation.packages.sprgbi)(recoveredValue262)).spr_u2544__u2022_();
               com.spire.presentation.packages.sprbj recoveredValue398 = recoveredValue397;
               javax.crypto.spec.PBEParameterSpec recoveredValue402 = new javax.crypto.spec.PBEParameterSpec((byte[])((((com.spire.presentation.packages.sprgbi)(recoveredValue262)).getSalt())), (int)((((com.spire.presentation.packages.sprgbi)(recoveredValue262)).getIterationCount())));
               ((com.spire.presentation.packages.sprnii)(this)).spr_u232C_ = recoveredValue402;
               int recoveredValue403 = ((com.spire.presentation.packages.sprgbi)(recoveredValue262)).spr_u215C__u2031_();
               joinrecoveredValue404: {
         if (recoveredValue403 == 0) {
                  
                  break joinrecoveredValue404;
               } else {
                  com.spire.presentation.packages.sprkpk recoveredValue406 = (com.spire.presentation.packages.sprkpk)((java.lang.Object)(recoveredValue398));
                  ((com.spire.presentation.packages.sprnii)(this)).spr_u201D_ = recoveredValue406;
                  
                  break joinrecoveredValue404;
               }
               }
               int recoveredValue408 = ((com.spire.presentation.packages.sprnii)(this)).spr_u224B_;
               if (recoveredValue408 == 0) {
                  try {
                     switch ((int)(arg0)) {
                        case 1: case 3: {
                        com.spire.presentation.packages.sprnii recoveredValue409 = (com.spire.presentation.packages.sprnii)(this);
                        looprecoveredValue410: while (true) {
                           if (!(0 != 0)) {
                              com.spire.presentation.packages.sprvv recoveredValue411 = ((com.spire.presentation.packages.sprnii)(recoveredValue409)).spr_u222E_;
                              ((com.spire.presentation.packages.sprvv)(recoveredValue411)).spr_u25A8__uFEFF__u2014_((boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprbj)(recoveredValue398));
                              return;
                           }
                           com.spire.presentation.packages.sprnii recoveredValue412 = (com.spire.presentation.packages.sprnii)(recoveredValue409);
                           recoveredValue409 = recoveredValue412;
                           continue looprecoveredValue410;
                        }
                        }
                        case 2: case 4: {
                        com.spire.presentation.packages.sprvv recoveredValue413 = ((com.spire.presentation.packages.sprnii)(this)).spr_u222E_;
                        ((com.spire.presentation.packages.sprvv)(recoveredValue413)).spr_u25A8__uFEFF__u2014_((boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprbj)(recoveredValue398));
                        return;
                        }
                        default: {
                        java.security.InvalidParameterException recoveredValue425 = new java.security.InvalidParameterException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.charts.entity.ChartLegend.spr_u2156__u201C_((java.lang.String)(("D\u0014Z\u0014^\r_Z^\n\\\u0015U\u001f\u0011"))))))))).append((int)(arg0))))).append((java.lang.String)((com.spire.presentation.packages.spramk.spr_u2156__u201C_((java.lang.String)(("\rYLZ^LI"))))))))).toString())));
                        throw recoveredValue425;
                        }
                     }
                  } catch (java.lang.Exception recoveredValue426) {
                     java.security.InvalidKeyException recoveredValue429 = new java.security.InvalidKeyException((java.lang.String)((((java.lang.Exception)(recoveredValue426)).getMessage())));
                     throw recoveredValue429;
                  }
               } else {
                  boolean recoveredValue430 = ((java.lang.Object)(recoveredValue398) instanceof com.spire.presentation.packages.sprkpk);
                  if ((recoveredValue430 ? 1 : 0) != 0) {
                     try {
                        switch ((int)(arg0)) {
                           case 1: case 3: {
                           com.spire.presentation.packages.sprnii recoveredValue431 = (com.spire.presentation.packages.sprnii)(this);
                           looprecoveredValue432: while (true) {
                              if (!(0 != 0)) {
                                 com.spire.presentation.packages.sprvv recoveredValue433 = ((com.spire.presentation.packages.sprnii)(recoveredValue431)).spr_u222E_;
                                 ((com.spire.presentation.packages.sprvv)(recoveredValue433)).spr_u25A8__uFEFF__u2014_((boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprbj)(recoveredValue398));
                                 return;
                              }
                              com.spire.presentation.packages.sprnii recoveredValue434 = (com.spire.presentation.packages.sprnii)(recoveredValue431);
                              recoveredValue431 = recoveredValue434;
                              continue looprecoveredValue432;
                           }
                           }
                           case 2: case 4: {
                           com.spire.presentation.packages.sprvv recoveredValue435 = ((com.spire.presentation.packages.sprnii)(this)).spr_u222E_;
                           ((com.spire.presentation.packages.sprvv)(recoveredValue435)).spr_u25A8__uFEFF__u2014_((boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprbj)(recoveredValue398));
                           return;
                           }
                           default: {
                           java.security.InvalidParameterException recoveredValue447 = new java.security.InvalidParameterException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.charts.entity.ChartLegend.spr_u2156__u201C_((java.lang.String)(("D\u0014Z\u0014^\r_Z^\n\\\u0015U\u001f\u0011"))))))))).append((int)(arg0))))).append((java.lang.String)((com.spire.presentation.packages.spramk.spr_u2156__u201C_((java.lang.String)(("\rYLZ^LI"))))))))).toString())));
                           throw recoveredValue447;
                           }
                        }
                     } catch (java.lang.Exception recoveredValue448) {
                        java.security.InvalidKeyException recoveredValue451 = new java.security.InvalidKeyException((java.lang.String)((((java.lang.Exception)(recoveredValue448)).getMessage())));
                        throw recoveredValue451;
                     }
                  } else {
                     java.security.SecureRandom recoveredValue452 = arg3;
                     java.security.SecureRandom recoveredValue458;
                     joinrecoveredValue453: {
               if (arg3 != null) {
                        recoveredValue458 = (java.security.SecureRandom)(recoveredValue452);
                        break joinrecoveredValue453;
                     } else {
                        java.security.SecureRandom recoveredValue455 = com.spire.presentation.packages.sprybl.spr_u21C6__uFEFF__u2014_();
                        java.security.SecureRandom recoveredValue456 = recoveredValue455;
                        recoveredValue458 = (java.security.SecureRandom)(recoveredValue456);
                        break joinrecoveredValue453;
                     }
                     }
                     if (arg0 == 1) {
                        int recoveredValue459 = ((com.spire.presentation.packages.sprnii)(this)).spr_u224B_;
                        byte[] recoveredValue460 = new byte[recoveredValue459];
                        byte[] recoveredValue461 = recoveredValue460;
                        ((java.security.SecureRandom)(recoveredValue458)).nextBytes((byte[])(recoveredValue461));
                        com.spire.presentation.packages.sprkpk recoveredValue463 = new com.spire.presentation.packages.sprkpk((com.spire.presentation.packages.sprbj)(recoveredValue398), (byte[])(recoveredValue461));
                        com.spire.presentation.packages.sprkpk recoveredValue464 = recoveredValue463;
                        com.spire.presentation.packages.sprkpk recoveredValue465 = (com.spire.presentation.packages.sprkpk)((java.lang.Object)(recoveredValue463));
                        ((com.spire.presentation.packages.sprnii)(this)).spr_u201D_ = recoveredValue465;
                        try {
                           switch ((int)(arg0)) {
                              case 1: case 3: {
                              com.spire.presentation.packages.sprnii recoveredValue466 = (com.spire.presentation.packages.sprnii)(this);
                              looprecoveredValue467: while (true) {
                                 if (!(0 != 0)) {
                                    com.spire.presentation.packages.sprvv recoveredValue468 = ((com.spire.presentation.packages.sprnii)(recoveredValue466)).spr_u222E_;
                                    ((com.spire.presentation.packages.sprvv)(recoveredValue468)).spr_u25A8__uFEFF__u2014_((boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprbj)(recoveredValue464));
                                    return;
                                 }
                                 com.spire.presentation.packages.sprnii recoveredValue469 = (com.spire.presentation.packages.sprnii)(recoveredValue466);
                                 recoveredValue466 = recoveredValue469;
                                 continue looprecoveredValue467;
                              }
                              }
                              case 2: case 4: {
                              com.spire.presentation.packages.sprvv recoveredValue470 = ((com.spire.presentation.packages.sprnii)(this)).spr_u222E_;
                              ((com.spire.presentation.packages.sprvv)(recoveredValue470)).spr_u25A8__uFEFF__u2014_((boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprbj)(recoveredValue464));
                              return;
                              }
                              default: {
                              java.security.InvalidParameterException recoveredValue482 = new java.security.InvalidParameterException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.charts.entity.ChartLegend.spr_u2156__u201C_((java.lang.String)(("D\u0014Z\u0014^\r_Z^\n\\\u0015U\u001f\u0011"))))))))).append((int)(arg0))))).append((java.lang.String)((com.spire.presentation.packages.spramk.spr_u2156__u201C_((java.lang.String)(("\rYLZ^LI"))))))))).toString())));
                              throw recoveredValue482;
                              }
                           }
                        } catch (java.lang.Exception recoveredValue483) {
                           java.security.InvalidKeyException recoveredValue486 = new java.security.InvalidKeyException((java.lang.String)((((java.lang.Exception)(recoveredValue483)).getMessage())));
                           throw recoveredValue486;
                        }
                     } else {
                        if (arg0 != 3) {
                           java.security.InvalidAlgorithmParameterException recoveredValue490 = new java.security.InvalidAlgorithmParameterException((java.lang.String)((com.spire.presentation.packages.spramk.spr_u2156__u201C_((java.lang.String)(("CF\r`{\t^LY\tZAHG\rFCL\rLUYHJYLI"))))));
                           throw recoveredValue490;
                        } else {
                           int recoveredValue491 = ((com.spire.presentation.packages.sprnii)(this)).spr_u224B_;
                           byte[] recoveredValue492 = new byte[recoveredValue491];
                           byte[] recoveredValue493 = recoveredValue492;
                           ((java.security.SecureRandom)(recoveredValue458)).nextBytes((byte[])(recoveredValue493));
                           com.spire.presentation.packages.sprkpk recoveredValue495 = new com.spire.presentation.packages.sprkpk((com.spire.presentation.packages.sprbj)(recoveredValue398), (byte[])(recoveredValue493));
                           com.spire.presentation.packages.sprkpk recoveredValue496 = recoveredValue495;
                           com.spire.presentation.packages.sprkpk recoveredValue497 = (com.spire.presentation.packages.sprkpk)((java.lang.Object)(recoveredValue495));
                           ((com.spire.presentation.packages.sprnii)(this)).spr_u201D_ = recoveredValue497;
                           try {
                              switch ((int)(arg0)) {
                                 case 1: case 3: {
                                 com.spire.presentation.packages.sprnii recoveredValue498 = (com.spire.presentation.packages.sprnii)(this);
                                 looprecoveredValue499: while (true) {
                                    if (!(0 != 0)) {
                                       com.spire.presentation.packages.sprvv recoveredValue500 = ((com.spire.presentation.packages.sprnii)(recoveredValue498)).spr_u222E_;
                                       ((com.spire.presentation.packages.sprvv)(recoveredValue500)).spr_u25A8__uFEFF__u2014_((boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprbj)(recoveredValue496));
                                       return;
                                    }
                                    com.spire.presentation.packages.sprnii recoveredValue501 = (com.spire.presentation.packages.sprnii)(recoveredValue498);
                                    recoveredValue498 = recoveredValue501;
                                    continue looprecoveredValue499;
                                 }
                                 }
                                 case 2: case 4: {
                                 com.spire.presentation.packages.sprvv recoveredValue502 = ((com.spire.presentation.packages.sprnii)(this)).spr_u222E_;
                                 ((com.spire.presentation.packages.sprvv)(recoveredValue502)).spr_u25A8__uFEFF__u2014_((boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprbj)(recoveredValue496));
                                 return;
                                 }
                                 default: {
                                 java.security.InvalidParameterException recoveredValue514 = new java.security.InvalidParameterException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.charts.entity.ChartLegend.spr_u2156__u201C_((java.lang.String)(("D\u0014Z\u0014^\r_Z^\n\\\u0015U\u001f\u0011"))))))))).append((int)(arg0))))).append((java.lang.String)((com.spire.presentation.packages.spramk.spr_u2156__u201C_((java.lang.String)(("\rYLZ^LI"))))))))).toString())));
                                 throw recoveredValue514;
                                 }
                              }
                           } catch (java.lang.Exception recoveredValue515) {
                              java.security.InvalidKeyException recoveredValue518 = new java.security.InvalidKeyException((java.lang.String)((((java.lang.Exception)(recoveredValue515)).getMessage())));
                              throw recoveredValue518;
                           }
                        }
                     }
                  }
               }
            }
         }
      } else {
         com.spire.presentation.packages.spruck recoveredValue519 = (com.spire.presentation.packages.spruck)((java.lang.Object)(arg1));
         com.spire.presentation.packages.spruck recoveredValue520 = recoveredValue519;
         javax.crypto.spec.PBEParameterSpec recoveredValue521 = (javax.crypto.spec.PBEParameterSpec)((java.lang.Object)(arg2));
         ((com.spire.presentation.packages.sprnii)(this)).spr_u232C_ = recoveredValue521;
         boolean recoveredValue522 = ((java.lang.Object)(recoveredValue520) instanceof com.spire.presentation.packages.sprcwj);
         joinrecoveredValue523: {
   if ((recoveredValue522 ? 1 : 0) == 0) {
            
            break joinrecoveredValue523;
         } else {
            javax.crypto.spec.PBEParameterSpec recoveredValue525 = ((com.spire.presentation.packages.sprnii)(this)).spr_u232C_;
            if (recoveredValue525 != null) {
               
               break joinrecoveredValue523;
            } else {
               javax.crypto.spec.PBEParameterSpec recoveredValue532 = new javax.crypto.spec.PBEParameterSpec((byte[])((((com.spire.presentation.packages.sprcwj)(((com.spire.presentation.packages.sprcwj)((java.lang.Object)(recoveredValue520))))).getSalt())), (int)((((com.spire.presentation.packages.sprcwj)(((com.spire.presentation.packages.sprcwj)((java.lang.Object)(recoveredValue520))))).getIterationCount())));
               ((com.spire.presentation.packages.sprnii)(this)).spr_u232C_ = recoveredValue532;
               
               break joinrecoveredValue523;
            }
         }
         }
         byte[] recoveredValue534 = ((com.spire.presentation.packages.spruck)(recoveredValue520)).getEncoded();
         int recoveredValue535 = ((com.spire.presentation.packages.sprnii)(this)).spr_u2030_;
         int recoveredValue536 = ((com.spire.presentation.packages.sprnii)(this)).spr_u2042_;
         int recoveredValue537 = ((com.spire.presentation.packages.sprnii)(this)).spr_u224B_;
         int recoveredValue538 = (recoveredValue537 * 8);
         javax.crypto.spec.PBEParameterSpec recoveredValue539 = ((com.spire.presentation.packages.sprnii)(this)).spr_u232C_;
         com.spire.presentation.packages.sprvv recoveredValue540 = ((com.spire.presentation.packages.sprnii)(this)).spr_u222E_;
         java.lang.String recoveredValue541 = ((com.spire.presentation.packages.sprvv)(recoveredValue540)).spr_u2589_();
         com.spire.presentation.packages.sprbj recoveredValue542 = com.spire.presentation.packages.sprjdi.spr_u233C__u233E_((byte[])(recoveredValue534), (int)(2), (int)(recoveredValue535), (int)(recoveredValue536), (int)(recoveredValue538), (java.security.spec.AlgorithmParameterSpec)(recoveredValue539), (java.lang.String)(recoveredValue541));
         com.spire.presentation.packages.sprbj recoveredValue543 = recoveredValue542;
         int recoveredValue544 = ((com.spire.presentation.packages.sprnii)(this)).spr_u224B_;
         if (recoveredValue544 == 0) {
            try {
               switch ((int)(arg0)) {
                  case 1: case 3: {
                  com.spire.presentation.packages.sprnii recoveredValue545 = (com.spire.presentation.packages.sprnii)(this);
                  looprecoveredValue546: while (true) {
                     if (!(0 != 0)) {
                        com.spire.presentation.packages.sprvv recoveredValue547 = ((com.spire.presentation.packages.sprnii)(recoveredValue545)).spr_u222E_;
                        ((com.spire.presentation.packages.sprvv)(recoveredValue547)).spr_u25A8__uFEFF__u2014_((boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprbj)(recoveredValue543));
                        return;
                     }
                     com.spire.presentation.packages.sprnii recoveredValue548 = (com.spire.presentation.packages.sprnii)(recoveredValue545);
                     recoveredValue545 = recoveredValue548;
                     continue looprecoveredValue546;
                  }
                  }
                  case 2: case 4: {
                  com.spire.presentation.packages.sprvv recoveredValue549 = ((com.spire.presentation.packages.sprnii)(this)).spr_u222E_;
                  ((com.spire.presentation.packages.sprvv)(recoveredValue549)).spr_u25A8__uFEFF__u2014_((boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprbj)(recoveredValue543));
                  return;
                  }
                  default: {
                  java.security.InvalidParameterException recoveredValue561 = new java.security.InvalidParameterException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.charts.entity.ChartLegend.spr_u2156__u201C_((java.lang.String)(("D\u0014Z\u0014^\r_Z^\n\\\u0015U\u001f\u0011"))))))))).append((int)(arg0))))).append((java.lang.String)((com.spire.presentation.packages.spramk.spr_u2156__u201C_((java.lang.String)(("\rYLZ^LI"))))))))).toString())));
                  throw recoveredValue561;
                  }
               }
            } catch (java.lang.Exception recoveredValue562) {
               java.security.InvalidKeyException recoveredValue565 = new java.security.InvalidKeyException((java.lang.String)((((java.lang.Exception)(recoveredValue562)).getMessage())));
               throw recoveredValue565;
            }
         } else {
            boolean recoveredValue566 = ((java.lang.Object)(recoveredValue543) instanceof com.spire.presentation.packages.sprkpk);
            if ((recoveredValue566 ? 1 : 0) != 0) {
               try {
                  switch ((int)(arg0)) {
                     case 1: case 3: {
                     com.spire.presentation.packages.sprnii recoveredValue567 = (com.spire.presentation.packages.sprnii)(this);
                     looprecoveredValue568: while (true) {
                        if (!(0 != 0)) {
                           com.spire.presentation.packages.sprvv recoveredValue569 = ((com.spire.presentation.packages.sprnii)(recoveredValue567)).spr_u222E_;
                           ((com.spire.presentation.packages.sprvv)(recoveredValue569)).spr_u25A8__uFEFF__u2014_((boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprbj)(recoveredValue543));
                           return;
                        }
                        com.spire.presentation.packages.sprnii recoveredValue570 = (com.spire.presentation.packages.sprnii)(recoveredValue567);
                        recoveredValue567 = recoveredValue570;
                        continue looprecoveredValue568;
                     }
                     }
                     case 2: case 4: {
                     com.spire.presentation.packages.sprvv recoveredValue571 = ((com.spire.presentation.packages.sprnii)(this)).spr_u222E_;
                     ((com.spire.presentation.packages.sprvv)(recoveredValue571)).spr_u25A8__uFEFF__u2014_((boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprbj)(recoveredValue543));
                     return;
                     }
                     default: {
                     java.security.InvalidParameterException recoveredValue583 = new java.security.InvalidParameterException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.charts.entity.ChartLegend.spr_u2156__u201C_((java.lang.String)(("D\u0014Z\u0014^\r_Z^\n\\\u0015U\u001f\u0011"))))))))).append((int)(arg0))))).append((java.lang.String)((com.spire.presentation.packages.spramk.spr_u2156__u201C_((java.lang.String)(("\rYLZ^LI"))))))))).toString())));
                     throw recoveredValue583;
                     }
                  }
               } catch (java.lang.Exception recoveredValue584) {
                  java.security.InvalidKeyException recoveredValue587 = new java.security.InvalidKeyException((java.lang.String)((((java.lang.Exception)(recoveredValue584)).getMessage())));
                  throw recoveredValue587;
               }
            } else {
               java.security.SecureRandom recoveredValue588 = arg3;
               java.security.SecureRandom recoveredValue594;
               joinrecoveredValue589: {
         if (arg3 != null) {
                  recoveredValue594 = (java.security.SecureRandom)(recoveredValue588);
                  break joinrecoveredValue589;
               } else {
                  java.security.SecureRandom recoveredValue591 = com.spire.presentation.packages.sprybl.spr_u21C6__uFEFF__u2014_();
                  java.security.SecureRandom recoveredValue592 = recoveredValue591;
                  recoveredValue594 = (java.security.SecureRandom)(recoveredValue592);
                  break joinrecoveredValue589;
               }
               }
               if (arg0 == 1) {
                  int recoveredValue595 = ((com.spire.presentation.packages.sprnii)(this)).spr_u224B_;
                  byte[] recoveredValue596 = new byte[recoveredValue595];
                  byte[] recoveredValue597 = recoveredValue596;
                  ((java.security.SecureRandom)(recoveredValue594)).nextBytes((byte[])(recoveredValue597));
                  com.spire.presentation.packages.sprkpk recoveredValue599 = new com.spire.presentation.packages.sprkpk((com.spire.presentation.packages.sprbj)(recoveredValue543), (byte[])(recoveredValue597));
                  com.spire.presentation.packages.sprkpk recoveredValue600 = recoveredValue599;
                  com.spire.presentation.packages.sprkpk recoveredValue601 = (com.spire.presentation.packages.sprkpk)((java.lang.Object)(recoveredValue599));
                  ((com.spire.presentation.packages.sprnii)(this)).spr_u201D_ = recoveredValue601;
                  try {
                     switch ((int)(arg0)) {
                        case 1: case 3: {
                        com.spire.presentation.packages.sprnii recoveredValue602 = (com.spire.presentation.packages.sprnii)(this);
                        looprecoveredValue603: while (true) {
                           if (!(0 != 0)) {
                              com.spire.presentation.packages.sprvv recoveredValue604 = ((com.spire.presentation.packages.sprnii)(recoveredValue602)).spr_u222E_;
                              ((com.spire.presentation.packages.sprvv)(recoveredValue604)).spr_u25A8__uFEFF__u2014_((boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprbj)(recoveredValue600));
                              return;
                           }
                           com.spire.presentation.packages.sprnii recoveredValue605 = (com.spire.presentation.packages.sprnii)(recoveredValue602);
                           recoveredValue602 = recoveredValue605;
                           continue looprecoveredValue603;
                        }
                        }
                        case 2: case 4: {
                        com.spire.presentation.packages.sprvv recoveredValue606 = ((com.spire.presentation.packages.sprnii)(this)).spr_u222E_;
                        ((com.spire.presentation.packages.sprvv)(recoveredValue606)).spr_u25A8__uFEFF__u2014_((boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprbj)(recoveredValue600));
                        return;
                        }
                        default: {
                        java.security.InvalidParameterException recoveredValue618 = new java.security.InvalidParameterException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.charts.entity.ChartLegend.spr_u2156__u201C_((java.lang.String)(("D\u0014Z\u0014^\r_Z^\n\\\u0015U\u001f\u0011"))))))))).append((int)(arg0))))).append((java.lang.String)((com.spire.presentation.packages.spramk.spr_u2156__u201C_((java.lang.String)(("\rYLZ^LI"))))))))).toString())));
                        throw recoveredValue618;
                        }
                     }
                  } catch (java.lang.Exception recoveredValue619) {
                     java.security.InvalidKeyException recoveredValue622 = new java.security.InvalidKeyException((java.lang.String)((((java.lang.Exception)(recoveredValue619)).getMessage())));
                     throw recoveredValue622;
                  }
               } else {
                  if (arg0 != 3) {
                     java.security.InvalidAlgorithmParameterException recoveredValue626 = new java.security.InvalidAlgorithmParameterException((java.lang.String)((com.spire.presentation.packages.spramk.spr_u2156__u201C_((java.lang.String)(("CF\r`{\t^LY\tZAHG\rFCL\rLUYHJYLI"))))));
                     throw recoveredValue626;
                  } else {
                     int recoveredValue627 = ((com.spire.presentation.packages.sprnii)(this)).spr_u224B_;
                     byte[] recoveredValue628 = new byte[recoveredValue627];
                     byte[] recoveredValue629 = recoveredValue628;
                     ((java.security.SecureRandom)(recoveredValue594)).nextBytes((byte[])(recoveredValue629));
                     com.spire.presentation.packages.sprkpk recoveredValue631 = new com.spire.presentation.packages.sprkpk((com.spire.presentation.packages.sprbj)(recoveredValue543), (byte[])(recoveredValue629));
                     com.spire.presentation.packages.sprkpk recoveredValue632 = recoveredValue631;
                     com.spire.presentation.packages.sprkpk recoveredValue633 = (com.spire.presentation.packages.sprkpk)((java.lang.Object)(recoveredValue631));
                     ((com.spire.presentation.packages.sprnii)(this)).spr_u201D_ = recoveredValue633;
                     try {
                        switch ((int)(arg0)) {
                           case 1: case 3: {
                           com.spire.presentation.packages.sprnii recoveredValue634 = (com.spire.presentation.packages.sprnii)(this);
                           looprecoveredValue635: while (true) {
                              if (!(0 != 0)) {
                                 com.spire.presentation.packages.sprvv recoveredValue636 = ((com.spire.presentation.packages.sprnii)(recoveredValue634)).spr_u222E_;
                                 ((com.spire.presentation.packages.sprvv)(recoveredValue636)).spr_u25A8__uFEFF__u2014_((boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprbj)(recoveredValue632));
                                 return;
                              }
                              com.spire.presentation.packages.sprnii recoveredValue637 = (com.spire.presentation.packages.sprnii)(recoveredValue634);
                              recoveredValue634 = recoveredValue637;
                              continue looprecoveredValue635;
                           }
                           }
                           case 2: case 4: {
                           com.spire.presentation.packages.sprvv recoveredValue638 = ((com.spire.presentation.packages.sprnii)(this)).spr_u222E_;
                           ((com.spire.presentation.packages.sprvv)(recoveredValue638)).spr_u25A8__uFEFF__u2014_((boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprbj)(recoveredValue632));
                           return;
                           }
                           default: {
                           java.security.InvalidParameterException recoveredValue650 = new java.security.InvalidParameterException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.charts.entity.ChartLegend.spr_u2156__u201C_((java.lang.String)(("D\u0014Z\u0014^\r_Z^\n\\\u0015U\u001f\u0011"))))))))).append((int)(arg0))))).append((java.lang.String)((com.spire.presentation.packages.spramk.spr_u2156__u201C_((java.lang.String)(("\rYLZ^LI"))))))))).toString())));
                           throw recoveredValue650;
                           }
                        }
                     } catch (java.lang.Exception recoveredValue651) {
                        java.security.InvalidKeyException recoveredValue654 = new java.security.InvalidKeyException((java.lang.String)((((java.lang.Exception)(recoveredValue651)).getMessage())));
                        throw recoveredValue654;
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
   public int engineDoFinal(byte[] abyte, int i, int j, byte[] abyte1, int k) throws ShortBufferException {
      if (k + j > abyte1.length) {
         throw new ShortBufferException(
            ChartLegend.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u0015D\u000eA\u000fEZS\u000fW\u001cT\b\u0011\u000e^\u0015\u0011\tY\u0015C\u000e\u0011\u001c^\b\u0011\u0013_\nD\u000e\u001f"
            )
         );
      }

      if (j != 0) {
         this.spr_u222E_.spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(abyte, i, j, abyte1, k);
      }

      this.spr_u222E_.spr_u2504_/* $VF was: spr┄ */();
      return j;
   }


   public sprnii(com.spire.presentation.packages.sprvv arg0, int arg1, int arg2, int arg3) {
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
      this.spr_u2031_ = recoveredValue0;
      this.spr_u224B_ = 0;
      this.spr_u232C_ = null;
      this.spr_u232D_ = null;
      this.spr_u222E_ = arg0;
      this.spr_u224B_ = arg1;
      this.spr_u2042_ = arg2;
      this.spr_u2030_ = arg3;
      return;
   }

   public sprnii(com.spire.presentation.packages.sprvv arg0, int arg1) {
      this((com.spire.presentation.packages.sprvv)(arg0), (int)(arg1), (int)(-1), (int)(-1));
      return;
   }

   public sprnii(com.spire.presentation.packages.sprvv arg0, int arg1, int arg2) {
      this((com.spire.presentation.packages.sprvv)(arg0), (int)(arg1), (int)(arg2), (int)(-1));
      return;
   }
}
