package com.spire.presentation.packages;


import com.spire.presentation.packages.sprcjj;
import com.spire.presentation.packages.sprgye;
import com.spire.presentation.packages.sprii;
import com.spire.presentation.packages.sprllk;
import com.spire.presentation.packages.sprlzk;
import com.spire.presentation.packages.sproai;
import com.spire.presentation.packages.sproxk;
import com.spire.presentation.packages.sprqpj;
import com.spire.presentation.packages.sprral;
import com.spire.presentation.packages.sprrbia;
import com.spire.presentation.packages.sprrgi;
import com.spire.presentation.packages.sprrnj;
import com.spire.presentation.packages.sprsil;
import com.spire.presentation.packages.sprtu;
import com.spire.presentation.packages.sprtwk;
import com.spire.presentation.packages.sprvmk;
import com.spire.presentation.packages.sprwpj;
import com.spire.presentation.packages.sprwvh;
import com.spire.presentation.packages.sprxkj;
import com.spire.presentation.packages.sprxsk;
import com.spire.presentation.packages.sprybl;
import com.spire.presentation.packages.sprywe;
import com.spire.presentation.packages.spryyk;
import java.security.InvalidParameterException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.ECGenParameterSpec;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyPair;
import java.security.KeyPairGeneratorSpi;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;

public class sprupj extends KeyPairGeneratorSpi {
   private static final int spr_u00A9_ = 4;
   private int spr_u2019_;
   private static final int spr_u00B6_ = -1;
   private SecureRandom spr_u201C_;
   private static final int spr_u2018_ = 1;
   private static final int spr_u2020_ = -2;
   private final int spr_u2026_;
   private static final int spr_u203C_ = 3;
   private static final int spr_u201D_ = 2;
   private sprii spr_u2031_;

   @Override
   public void initialize(int i, SecureRandom securerandom) {
      this.spr_u2019_ = this.spr_u00A9__u2440_/* $VF was: spr©⑀ */(i);
      this.spr_u201C_ = securerandom;
      this.spr_u2031_ = null;
   }

   @Override
   public KeyPair generateKeyPair() {
      if (this.spr_u2019_ == 0) {
         throw new IllegalStateException(
            sprrbia.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u000b\u0001\u0002\u0001\u001e\u0005\u0018\u000b\u001eD\u0002\u000b\u0018D\u000f\u000b\u001e\u0016\t\u0007\u0018\b\u0015D\u0005\n\u0005\u0010\u0005\u0005\u0000\r\u0016\u0001\b"
            )
         );
      }

      if (null == this.spr_u2031_) {
         this.spr_u2031_ = this.spr_u2545__u2440_/* $VF was: spr╅⑀ */();
      }

      sprsil sprsil = this.spr_u2031_.spr_u2503_/* $VF was: spr┃ */();
      switch (this.spr_u2019_) {
         case 1:
         case 2:
            return new KeyPair(new sprxkj(sprsil.spr_u2155_/* $VF was: spr⅕ */()), new sprcjj(sprsil.spr_u252B_/* $VF was: spr┫ */()));
         case 3:
         case 4:
            return new KeyPair(new sprwpj(sprsil.spr_u2155_/* $VF was: spr⅕ */()), new sprrnj(sprsil.spr_u252B_/* $VF was: spr┫ */()));
         default:
            throw new IllegalStateException(sprywe.spr_u2156__u201C_/* $VF was: spr⅖“ */("4<=<!8'6!y=6'y06!+6:'5*y:7:-:8?0)<7"));
      }
   }

   @Override
   public void initialize(AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidAlgorithmParameterException {
      String s = spr_u2580__u222F_/* $VF was: spr▀∯ */(algorithmparameterspec);
      if (null == s) {
         throw new InvalidAlgorithmParameterException(
            new StringBuilder().insert(0, sprywe.spr_u2156__u201C_/* $VF was: spr⅖“ */(":7%8?07y#8!8><'<!\n#<0cs")).append(algorithmparameterspec).toString()
         );
      }

      int i = spr_u21A1__u2440_/* $VF was: spr↡⑀ */(s);
      if (this.spr_u2026_ != i && this.spr_u2026_ != spr_u257E__u2440_/* $VF was: spr╾⑀ */(i)) {
         throw new InvalidAlgorithmParameterException(
            sprrbia.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u0014\r\u0016\r\t\t\u0010\t\u0016?\u0014\t\u0007L\u0002\u0003\u0016L\u0013\u001e\u000b\u0002\u0003L\u0007\u0019\u0016\u001a\u0001L\u0010\u0015\u0014\t"
            )
         );
      }

      this.spr_u2019_ = i;
      this.spr_u201C_ = securerandom;
      this.spr_u2031_ = null;
   }

   public sprupj(int i) {
      this.spr_u2026_ = i;
      if (spr_u257E__u2440_/* $VF was: spr╾⑀ */(i) != i) {
         this.spr_u2019_ = i;
      }
   }

   private static /* synthetic */ int spr_u257E__u2440_(int arg0) {
        switch (arg0) {
            case 1: 
            case 2: {
                return -1;
            }
            case 3: 
            case 4: {
                return -2;
            }
        }
        return arg0;
    }


   private static /* synthetic */ String spr_u2580__u222F_(AlgorithmParameterSpec arg0) throws InvalidAlgorithmParameterException {
           if (arg0 instanceof ECGenParameterSpec) {
               return ((ECGenParameterSpec)arg0).getName();
           }
           if (arg0 instanceof sprwvh) {
               return ((sprwvh)arg0).spr_u232D__uFEFF__u2014_();
           }
           if (arg0 instanceof sproai) {
               return ((sproai)arg0).spr_u00AE__u233E_();
           }
           if (arg0 instanceof sprrgi) {
               return ((sprrgi)arg0).spr_u00AE__u233E_();
           }
           return sprqpj.spr_u2502__u222F_(arg0);
       }

   private static int spr_u21A1__u2440_(java.lang.String arg0) throws java.security.InvalidAlgorithmParameterException {
      java.lang.String recoveredValue0 = "X25519";
      boolean recoveredValue1 = ((java.lang.String)(arg0)).equalsIgnoreCase((java.lang.String)(recoveredValue0));
      if ((recoveredValue1 ? 1 : 0) != 0) {
         return (int)(3);
      } else {
         com.spire.presentation.packages.sprlem recoveredValue2 = com.spire.presentation.packages.sprtu.spr_u201D_;
         java.lang.String recoveredValue3 = ((com.spire.presentation.packages.sprlem)(recoveredValue2)).spr_u2539__u2018_();
         boolean recoveredValue4 = ((java.lang.String)(arg0)).equals((java.lang.Object)(recoveredValue3));
         if (!((recoveredValue4 ? 1 : 0) == 0)) {
            return (int)(3);
         }
         java.lang.String recoveredValue5 = "Ed25519";
         boolean recoveredValue6 = ((java.lang.String)(arg0)).equalsIgnoreCase((java.lang.String)(recoveredValue5));
         if ((recoveredValue6 ? 1 : 0) != 0) {
            return (int)(1);
         } else {
            com.spire.presentation.packages.sprlem recoveredValue7 = com.spire.presentation.packages.sprtu.spr_u2020_;
            java.lang.String recoveredValue8 = ((com.spire.presentation.packages.sprlem)(recoveredValue7)).spr_u2539__u2018_();
            boolean recoveredValue9 = ((java.lang.String)(arg0)).equals((java.lang.Object)(recoveredValue8));
            if (!((recoveredValue9 ? 1 : 0) == 0)) {
               return (int)(1);
            }
            java.lang.String recoveredValue10 = "X448";
            boolean recoveredValue11 = ((java.lang.String)(arg0)).equalsIgnoreCase((java.lang.String)(recoveredValue10));
            if ((recoveredValue11 ? 1 : 0) != 0) {
               return (int)(4);
            } else {
               com.spire.presentation.packages.sprlem recoveredValue12 = com.spire.presentation.packages.sprtu.spr_u2031_;
               java.lang.String recoveredValue13 = ((com.spire.presentation.packages.sprlem)(recoveredValue12)).spr_u2539__u2018_();
               boolean recoveredValue14 = ((java.lang.String)(arg0)).equals((java.lang.Object)(recoveredValue13));
               if (!((recoveredValue14 ? 1 : 0) == 0)) {
                  return (int)(4);
               }
               java.lang.String recoveredValue15 = "Ed448";
               boolean recoveredValue16 = ((java.lang.String)(arg0)).equalsIgnoreCase((java.lang.String)(recoveredValue15));
               if ((recoveredValue16 ? 1 : 0) != 0) {
                  return (int)(2);
               } else {
                  com.spire.presentation.packages.sprlem recoveredValue17 = com.spire.presentation.packages.sprtu.spr_u203C_;
                  java.lang.String recoveredValue18 = ((com.spire.presentation.packages.sprlem)(recoveredValue17)).spr_u2539__u2018_();
                  boolean recoveredValue19 = ((java.lang.String)(arg0)).equals((java.lang.Object)(recoveredValue18));
                  if (!((recoveredValue19 ? 1 : 0) == 0)) {
                     return (int)(2);
                  }
                  java.security.InvalidAlgorithmParameterException recoveredValue28 = new java.security.InvalidAlgorithmParameterException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprrbia.spr_u2156__u201C_((java.lang.String)(("\r\u0002\u0012\r\b\u0005\u0000L\u0014\r\u0016\r\t\t\u0010\t\u0016?\u0014\t\u0007L\n\r\t\t^L"))))))))).append((java.lang.String)(arg0))))).toString())));
                  throw recoveredValue28;
               }
            }
         }
      }
   }

   private com.spire.presentation.packages.sprii spr_u2545__u2440_() {
      java.security.SecureRandom recoveredValue0 = ((com.spire.presentation.packages.sprupj)(this)).spr_u201C_;
      if (((java.lang.Object)(null)) != ((java.lang.Object)(recoveredValue0))) {
         int recoveredValue1 = ((com.spire.presentation.packages.sprupj)(this)).spr_u2019_;
         switch (recoveredValue1) {
            case 1: {
            com.spire.presentation.packages.sprral recoveredValue3 = new com.spire.presentation.packages.sprral();
            com.spire.presentation.packages.sprral recoveredValue4 = recoveredValue3;
            com.spire.presentation.packages.sproxk recoveredValue7 = new com.spire.presentation.packages.sproxk((java.security.SecureRandom)((((com.spire.presentation.packages.sprupj)(this)).spr_u201C_)));
            ((com.spire.presentation.packages.sprral)(recoveredValue4)).spr_u253A_((com.spire.presentation.packages.sprgye)(recoveredValue7));
            return (com.spire.presentation.packages.sprii)(recoveredValue4);
            }
            case 2: {
            com.spire.presentation.packages.sprxsk recoveredValue9 = new com.spire.presentation.packages.sprxsk();
            com.spire.presentation.packages.sprxsk recoveredValue10 = recoveredValue9;
            com.spire.presentation.packages.sprtwk recoveredValue13 = new com.spire.presentation.packages.sprtwk((java.security.SecureRandom)((((com.spire.presentation.packages.sprupj)(this)).spr_u201C_)));
            ((com.spire.presentation.packages.sprxsk)(recoveredValue9)).spr_u253A_((com.spire.presentation.packages.sprgye)(recoveredValue13));
            return (com.spire.presentation.packages.sprii)(recoveredValue9);
            }
            case 3: {
            com.spire.presentation.packages.sprlzk recoveredValue15 = new com.spire.presentation.packages.sprlzk();
            com.spire.presentation.packages.sprlzk recoveredValue16 = recoveredValue15;
            com.spire.presentation.packages.sprvmk recoveredValue19 = new com.spire.presentation.packages.sprvmk((java.security.SecureRandom)((((com.spire.presentation.packages.sprupj)(this)).spr_u201C_)));
            ((com.spire.presentation.packages.sprlzk)(recoveredValue15)).spr_u253A_((com.spire.presentation.packages.sprgye)(recoveredValue19));
            return (com.spire.presentation.packages.sprii)(recoveredValue15);
            }
            case 4: {
            com.spire.presentation.packages.spryyk recoveredValue21 = new com.spire.presentation.packages.spryyk();
            com.spire.presentation.packages.spryyk recoveredValue22 = recoveredValue21;
            com.spire.presentation.packages.sprllk recoveredValue25 = new com.spire.presentation.packages.sprllk((java.security.SecureRandom)((((com.spire.presentation.packages.sprupj)(this)).spr_u201C_)));
            ((com.spire.presentation.packages.spryyk)(recoveredValue21)).spr_u253A_((com.spire.presentation.packages.sprgye)(recoveredValue25));
            return (com.spire.presentation.packages.sprii)(recoveredValue21);
            }
            default: {
            java.lang.IllegalStateException recoveredValue29 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprywe.spr_u2156__u201C_((java.lang.String)(("4<=<!8'6!y=6'y06!+6:'5*y:7:-:8?0)<7"))))));
            throw recoveredValue29;
            }
         }
      } else {
         java.security.SecureRandom recoveredValue30 = com.spire.presentation.packages.sprybl.spr_u21C6__uFEFF__u2014_();
         ((com.spire.presentation.packages.sprupj)(this)).spr_u201C_ = recoveredValue30;
         int recoveredValue31 = ((com.spire.presentation.packages.sprupj)(this)).spr_u2019_;
         switch (recoveredValue31) {
            case 1: {
            com.spire.presentation.packages.sprral recoveredValue33 = new com.spire.presentation.packages.sprral();
            com.spire.presentation.packages.sprral recoveredValue34 = recoveredValue33;
            com.spire.presentation.packages.sproxk recoveredValue37 = new com.spire.presentation.packages.sproxk((java.security.SecureRandom)((((com.spire.presentation.packages.sprupj)(this)).spr_u201C_)));
            ((com.spire.presentation.packages.sprral)(recoveredValue34)).spr_u253A_((com.spire.presentation.packages.sprgye)(recoveredValue37));
            return (com.spire.presentation.packages.sprii)(recoveredValue34);
            }
            case 2: {
            com.spire.presentation.packages.sprxsk recoveredValue39 = new com.spire.presentation.packages.sprxsk();
            com.spire.presentation.packages.sprxsk recoveredValue40 = recoveredValue39;
            com.spire.presentation.packages.sprtwk recoveredValue43 = new com.spire.presentation.packages.sprtwk((java.security.SecureRandom)((((com.spire.presentation.packages.sprupj)(this)).spr_u201C_)));
            ((com.spire.presentation.packages.sprxsk)(recoveredValue39)).spr_u253A_((com.spire.presentation.packages.sprgye)(recoveredValue43));
            return (com.spire.presentation.packages.sprii)(recoveredValue39);
            }
            case 3: {
            com.spire.presentation.packages.sprlzk recoveredValue45 = new com.spire.presentation.packages.sprlzk();
            com.spire.presentation.packages.sprlzk recoveredValue46 = recoveredValue45;
            com.spire.presentation.packages.sprvmk recoveredValue49 = new com.spire.presentation.packages.sprvmk((java.security.SecureRandom)((((com.spire.presentation.packages.sprupj)(this)).spr_u201C_)));
            ((com.spire.presentation.packages.sprlzk)(recoveredValue45)).spr_u253A_((com.spire.presentation.packages.sprgye)(recoveredValue49));
            return (com.spire.presentation.packages.sprii)(recoveredValue45);
            }
            case 4: {
            com.spire.presentation.packages.spryyk recoveredValue51 = new com.spire.presentation.packages.spryyk();
            com.spire.presentation.packages.spryyk recoveredValue52 = recoveredValue51;
            com.spire.presentation.packages.sprllk recoveredValue55 = new com.spire.presentation.packages.sprllk((java.security.SecureRandom)((((com.spire.presentation.packages.sprupj)(this)).spr_u201C_)));
            ((com.spire.presentation.packages.spryyk)(recoveredValue51)).spr_u253A_((com.spire.presentation.packages.sprgye)(recoveredValue55));
            return (com.spire.presentation.packages.sprii)(recoveredValue51);
            }
            default: {
            java.lang.IllegalStateException recoveredValue59 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprywe.spr_u2156__u201C_((java.lang.String)(("4<=<!8'6!y=6'y06!+6:'5*y:7:-:8?0)<7"))))));
            throw recoveredValue59;
            }
         }
      }
   }

   private int spr_u00A9__u2440_(int arg0) {
      switch (arg0) {
         case 255: case 256: {
         com.spire.presentation.packages.sprupj recoveredValue0 = (com.spire.presentation.packages.sprupj)(this);
         looprecoveredValue1: while (true) {
            if (0 != 0) {
               com.spire.presentation.packages.sprupj recoveredValue2 = (com.spire.presentation.packages.sprupj)(recoveredValue0);
               recoveredValue0 = recoveredValue2;
               continue looprecoveredValue1;
            } else {
               int recoveredValue3 = ((com.spire.presentation.packages.sprupj)(recoveredValue0)).spr_u2026_;
               switch (recoveredValue3) {
                  case -2: case 3: {
                  int recoveredValue4 = (int)(3);
                  looprecoveredValue5: while (true) {
                     if (0 != 0) {
                        int recoveredValue6 = (int)(recoveredValue4);
                        recoveredValue4 = recoveredValue6;
                        continue looprecoveredValue5;
                     } else {
                        return (int)(recoveredValue4);
                     }
                  }
                  }
                  case -1: case 1: {
                  return (int)(1);
                  }
                  case 0: case 2: default: {
                  java.security.InvalidParameterException recoveredValue10 = new java.security.InvalidParameterException((java.lang.String)((com.spire.presentation.packages.sprrbia.spr_u2156__u201C_((java.lang.String)(("\u0007\u0001\u0015D\u001f\r\u0016\u0001L\n\u0003\u0010L\u0007\u0003\n\n\r\u000b\u0011\u001e\u0005\u000e\b\t"))))));
                  throw recoveredValue10;
                  }
               }
            }
         }
         }
         case 448: {
         int recoveredValue11 = ((com.spire.presentation.packages.sprupj)(this)).spr_u2026_;
         switch (recoveredValue11) {
            case -2: case 4: {
            if (0 != 0) {
               int recoveredValue12 = (int)(4);
               looprecoveredValue13: while (true) {
                  if (0 != 0) {
                     int recoveredValue14 = (int)(recoveredValue12);
                     recoveredValue12 = recoveredValue14;
                     continue looprecoveredValue13;
                  } else {
                     return (int)(recoveredValue12);
                  }
               }
            } else {
               return (int)(4);
            }
            }
            case -1: case 2: {
            return (int)(2);
            }
            case 0: case 1: case 3: default: {
            java.security.InvalidParameterException recoveredValue18 = new java.security.InvalidParameterException((java.lang.String)((com.spire.presentation.packages.sprywe.spr_u2156__u201C_((java.lang.String)(("8<*y 0)<s7<-s:<7504,!8156"))))));
            throw recoveredValue18;
            }
         }
         }
         default: {
         java.security.InvalidParameterException recoveredValue22 = new java.security.InvalidParameterException((java.lang.String)((com.spire.presentation.packages.sprrbia.spr_u2156__u201C_((java.lang.String)(("\u0011\u0002\u000f\u0002\u000b\u001b\nL\u000f\t\u001dL\u0017\u0005\u001e\t"))))));
         throw recoveredValue22;
         }
      }
   }
}
