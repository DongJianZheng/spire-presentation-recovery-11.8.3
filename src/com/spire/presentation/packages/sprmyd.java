package com.spire.presentation.packages;

import java.security.Key;
import java.security.PrivateKey;
import java.security.Provider;
import javax.crypto.Cipher;

public class sprmyd implements spred {
   private sprsud spr_u201D_ = new sprsud(new sprkvd());
   private PrivateKey spr_u2031_;

   public sprmyd spr_u253B__u2042_/* $VF was: spr┻⁂ */(String s) {
      this.spr_u201D_ = new sprsud(new sprrwd(s));
      return this;
   }

   public sprmyd(PrivateKey privatekey) {
      this.spr_u2031_ = privatekey;
   }

   @Override
   public com.spire.presentation.packages.sprfa spr_u222B__uFEFF__u2014_(com.spire.presentation.packages.sprije arg0, com.spire.presentation.packages.sprije arg1, byte[] arg2) throws com.spire.presentation.packages.sprzod {
      java.security.Key recoveredValue0 = this.spr_u2541__u21A0_((com.spire.presentation.packages.sprije)(arg0), (com.spire.presentation.packages.sprije)(arg1), (byte[])(arg2));
      java.security.Key recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.sprsud recoveredValue2 = this.spr_u201D_;
      javax.crypto.Cipher recoveredValue3 = ((com.spire.presentation.packages.sprsud)(recoveredValue2)).spr_u222E__u21A0_((java.security.Key)(recoveredValue1), (com.spire.presentation.packages.sprije)(arg1));
      javax.crypto.Cipher recoveredValue4 = recoveredValue3;
      com.spire.presentation.packages.sprpwd recoveredValue6 = new com.spire.presentation.packages.sprpwd((com.spire.presentation.packages.sprmyd)(this), (com.spire.presentation.packages.sprije)(arg1), (javax.crypto.Cipher)(recoveredValue4));
      return (com.spire.presentation.packages.sprfa)(recoveredValue6);
   }

   public sprmyd spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(Provider provider) {
      this.spr_u201D_ = new sprsud(new spritd(provider));
      return this;
   }

   private java.security.Key spr_u2541__u21A0_(com.spire.presentation.packages.sprije arg0, com.spire.presentation.packages.sprije arg1, byte[] arg2) throws com.spire.presentation.packages.sprzod {
      try {
         java.lang.Object recoveredValue0 = null;
         com.spire.presentation.packages.sprsud recoveredValue1 = ((com.spire.presentation.packages.sprmyd)(this)).spr_u201D_;
         com.spire.presentation.packages.sprtzd recoveredValue2 = ((com.spire.presentation.packages.sprije)(arg0)).spr_u250F_();
         javax.crypto.Cipher recoveredValue3 = ((com.spire.presentation.packages.sprsud)(recoveredValue1)).spr_u25CF__u21A1_((com.spire.presentation.packages.sprtzd)(recoveredValue2));
         javax.crypto.Cipher recoveredValue4 = recoveredValue3;
         java.lang.Object recoveredValue5 = (java.lang.Object)((java.lang.Object)(recoveredValue0));
         java.security.Key recoveredValue49;
         tryExitrecoveredValue6: {
   try {
            java.security.PrivateKey recoveredValue7 = ((com.spire.presentation.packages.sprmyd)(this)).spr_u2031_;
            ((javax.crypto.Cipher)(recoveredValue4)).init((int)(4), (java.security.Key)(recoveredValue7));
            com.spire.presentation.packages.sprtzd recoveredValue8 = ((com.spire.presentation.packages.sprije)(arg1)).spr_u250F_();
            java.lang.String recoveredValue9 = ((com.spire.presentation.packages.sprtzd)(recoveredValue8)).spr_u2539__u2018_();
            java.security.Key recoveredValue10 = ((javax.crypto.Cipher)(recoveredValue4)).unwrap((byte[])(arg2), (java.lang.String)(recoveredValue9), (int)(3));
            java.security.Key recoveredValue11 = recoveredValue10;
            recoveredValue5 = (java.lang.Object)(recoveredValue11);
            recoveredValue49 = (java.security.Key)(recoveredValue11);
            break tryExitrecoveredValue6;
         } catch (java.security.GeneralSecurityException recoveredValue13) {
            java.lang.Object recoveredValue14 = recoveredValue5;
            if (recoveredValue14 != null) {
               return (java.security.Key)((java.security.Key)(recoveredValue14));
            } else {
               java.security.PrivateKey recoveredValue15 = ((com.spire.presentation.packages.sprmyd)(this)).spr_u2031_;
               ((javax.crypto.Cipher)(recoveredValue4)).init((int)(2), (java.security.Key)(recoveredValue15));
               javax.crypto.spec.SecretKeySpec recoveredValue20 = new javax.crypto.spec.SecretKeySpec((byte[])((((javax.crypto.Cipher)(recoveredValue4)).doFinal((byte[])(arg2)))), (java.lang.String)((((com.spire.presentation.packages.sprtzd)((((com.spire.presentation.packages.sprije)(arg1)).spr_u250F_()))).spr_u2539__u2018_())));
               javax.crypto.spec.SecretKeySpec recoveredValue21 = recoveredValue20;
               return (java.security.Key)(recoveredValue21);
            }
         } catch (java.lang.IllegalStateException recoveredValue22) {
            java.lang.Object recoveredValue23 = recoveredValue5;
            if (recoveredValue23 != null) {
               return (java.security.Key)((java.security.Key)(recoveredValue23));
            } else {
               java.security.PrivateKey recoveredValue24 = ((com.spire.presentation.packages.sprmyd)(this)).spr_u2031_;
               ((javax.crypto.Cipher)(recoveredValue4)).init((int)(2), (java.security.Key)(recoveredValue24));
               javax.crypto.spec.SecretKeySpec recoveredValue29 = new javax.crypto.spec.SecretKeySpec((byte[])((((javax.crypto.Cipher)(recoveredValue4)).doFinal((byte[])(arg2)))), (java.lang.String)((((com.spire.presentation.packages.sprtzd)((((com.spire.presentation.packages.sprije)(arg1)).spr_u250F_()))).spr_u2539__u2018_())));
               javax.crypto.spec.SecretKeySpec recoveredValue30 = recoveredValue29;
               return (java.security.Key)(recoveredValue30);
            }
         } catch (java.lang.UnsupportedOperationException recoveredValue31) {
            java.lang.Object recoveredValue32 = recoveredValue5;
            if (recoveredValue32 != null) {
               return (java.security.Key)((java.security.Key)(recoveredValue32));
            } else {
               java.security.PrivateKey recoveredValue33 = ((com.spire.presentation.packages.sprmyd)(this)).spr_u2031_;
               ((javax.crypto.Cipher)(recoveredValue4)).init((int)(2), (java.security.Key)(recoveredValue33));
               javax.crypto.spec.SecretKeySpec recoveredValue38 = new javax.crypto.spec.SecretKeySpec((byte[])((((javax.crypto.Cipher)(recoveredValue4)).doFinal((byte[])(arg2)))), (java.lang.String)((((com.spire.presentation.packages.sprtzd)((((com.spire.presentation.packages.sprije)(arg1)).spr_u250F_()))).spr_u2539__u2018_())));
               javax.crypto.spec.SecretKeySpec recoveredValue39 = recoveredValue38;
               return (java.security.Key)(recoveredValue39);
            }
         } catch (java.security.ProviderException recoveredValue40) {
            java.lang.Object recoveredValue41 = recoveredValue5;
            if (recoveredValue41 != null) {
               return (java.security.Key)((java.security.Key)(recoveredValue41));
            } else {
               java.security.PrivateKey recoveredValue42 = ((com.spire.presentation.packages.sprmyd)(this)).spr_u2031_;
               ((javax.crypto.Cipher)(recoveredValue4)).init((int)(2), (java.security.Key)(recoveredValue42));
               javax.crypto.spec.SecretKeySpec recoveredValue47 = new javax.crypto.spec.SecretKeySpec((byte[])((((javax.crypto.Cipher)(recoveredValue4)).doFinal((byte[])(arg2)))), (java.lang.String)((((com.spire.presentation.packages.sprtzd)((((com.spire.presentation.packages.sprije)(arg1)).spr_u250F_()))).spr_u2539__u2018_())));
               javax.crypto.spec.SecretKeySpec recoveredValue48 = recoveredValue47;
               return (java.security.Key)(recoveredValue48);
            }
         }
         }
         if (recoveredValue49 != null) {
            return (java.security.Key)(recoveredValue49);
         } else {
            java.security.PrivateKey recoveredValue50 = ((com.spire.presentation.packages.sprmyd)(this)).spr_u2031_;
            ((javax.crypto.Cipher)(recoveredValue4)).init((int)(2), (java.security.Key)(recoveredValue50));
            javax.crypto.spec.SecretKeySpec recoveredValue55 = new javax.crypto.spec.SecretKeySpec((byte[])((((javax.crypto.Cipher)(recoveredValue4)).doFinal((byte[])(arg2)))), (java.lang.String)((((com.spire.presentation.packages.sprtzd)((((com.spire.presentation.packages.sprije)(arg1)).spr_u250F_()))).spr_u2539__u2018_())));
            javax.crypto.spec.SecretKeySpec recoveredValue56 = recoveredValue55;
            return (java.security.Key)(recoveredValue56);
         }
      } catch (java.security.InvalidKeyException recoveredValue57) {
         com.spire.presentation.packages.sprzod recoveredValue61 = new com.spire.presentation.packages.sprzod((java.lang.String)((com.spire.presentation.packages.sprwmq.spr_u2156__u201C_((java.lang.String)(("nW|\u0012l\\sSi[a\u0012l\\%_`AvSbW+"))))), (java.lang.Throwable)(recoveredValue57));
         throw recoveredValue61;
      } catch (javax.crypto.IllegalBlockSizeException recoveredValue62) {
         com.spire.presentation.packages.sprzod recoveredValue66 = new com.spire.presentation.packages.sprzod((java.lang.String)((com.spire.presentation.packages.sprucq.spr_u2156__u201C_((java.lang.String)(("P0U9^=U|[0V?R/P&\\|P2\u00191\\/J=^9\u0017"))))), (java.lang.Throwable)(recoveredValue62));
         throw recoveredValue66;
      } catch (javax.crypto.BadPaddingException recoveredValue67) {
         com.spire.presentation.packages.sprzod recoveredValue71 = new com.spire.presentation.packages.sprzod((java.lang.String)((com.spire.presentation.packages.sprwmq.spr_u2156__u201C_((java.lang.String)(("gSa\u0012uSaVl\\b\u0012l\\%_`AvSbW+"))))), (java.lang.Throwable)(recoveredValue67));
         throw recoveredValue71;
      }
   }
}
