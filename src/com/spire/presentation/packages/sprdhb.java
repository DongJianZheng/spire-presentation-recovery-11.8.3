package com.spire.presentation.packages;

import java.security.AlgorithmParameters;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.security.Provider;
import java.security.ProviderException;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.cert.X509Certificate;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;

public class sprdhb extends sprnza {
   private Map spr_u2026_;
   private PublicKey spr_u203C_;
   private sprlxa spr_u201D_ = new sprlxa(new sprkvd());
   private SecureRandom spr_u2031_;

   public sprdhb spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(Provider provider) {
      this.spr_u201D_ = new sprlxa(new spritd(provider));
      return this;
   }

   public sprdhb spr_u253B__u2042_/* $VF was: spr┻⁂ */(String s) {
      this.spr_u201D_ = new sprlxa(new sprrwd(s));
      return this;
   }

   public sprdhb(PublicKey publickey) {
      super(sprdce.spr_u2531__u201C_/* $VF was: spr┱“ */(publickey.getEncoded()).spr_u250F_/* $VF was: spr┏ */());
      this.spr_u2026_ = new HashMap();
      this.spr_u203C_ = publickey;
   }

   public sprdhb spr_u2588__u2042_/* $VF was: spr█⁂ */(sprtzd sprtzd, String s) {
      this.spr_u2026_.put(sprtzd, s);
      return this;
   }

   public sprdhb spr_u2159__u2042_/* $VF was: spr⅙⁂ */(SecureRandom securerandom) {
      this.spr_u2031_ = securerandom;
      return this;
   }

   @Override
   public byte[] spr_u251B_/* $VF was: spr┛ */(spreya spreya) throws sprmfb {
      Cipher cipher = this.spr_u201D_.spr_u215B__u2042_/* $VF was: spr⅛⁂ */(this.spr_u250C_/* $VF was: spr┌ */().spr_u250F_/* $VF was: spr┏ */(), this.spr_u2026_);
      AlgorithmParameters algorithmparameters = this.spr_u201D_.spr_u2545__u2042_/* $VF was: spr╅⁂ */(this.spr_u250C_/* $VF was: spr┌ */());
      byte[] abyte = null;

      byte[] abyte1;
      label38: {
         try {
            Cipher cipher1;
            if (algorithmparameters != null) {
               cipher1 = cipher;
               cipher.init(3, this.spr_u203C_, algorithmparameters, this.spr_u2031_);
            } else {
               cipher1 = cipher;
               cipher.init(3, this.spr_u203C_, this.spr_u2031_);
            }

            abyte = cipher1.wrap(sprmdb.spr_u2503__u2042_/* $VF was: spr┃⁂ */(spreya));
         } catch (InvalidKeyException invalidkeyexception1) {
            abyte1 = abyte;
            break label38;
         } catch (GeneralSecurityException generalsecurityexception1) {
            abyte1 = abyte;
            break label38;
         } catch (IllegalStateException illegalstateexception) {
            abyte1 = abyte;
            break label38;
         } catch (UnsupportedOperationException unsupportedoperationexception) {
            abyte1 = abyte;
            break label38;
         } catch (ProviderException providerexception) {
            abyte1 = abyte;
            break label38;
         }

         abyte1 = abyte;
      }

      if (abyte1 == null) {
         try {
            cipher.init(1, this.spr_u203C_, this.spr_u2031_);
            return cipher.doFinal(sprmdb.spr_u2503__u2042_/* $VF was: spr┃⁂ */(spreya).getEncoded());
         } catch (InvalidKeyException invalidkeyexception) {
            throw new sprmfb(sprfhf.spr_u2156__u201C_/* $VF was: spr⅖“ */("k&\u007f*r-><qh{&}:g8jh}'p<{&j;>#{1"), invalidkeyexception);
         } catch (GeneralSecurityException generalsecurityexception) {
            throw new sprmfb(sprefd.spr_u2156__u201C_/* $VF was: spr⅖“ */("SdGhJo\u0006~I*CdEx_zR*EeH~CdRy\u0006aCs"), generalsecurityexception);
         }
      } else {
         return abyte;
      }
   }

   public sprdhb(sprije sprije, PublicKey publickey) {
      super(sprije);
      this.spr_u2026_ = new HashMap();
      this.spr_u203C_ = publickey;
   }

   public sprdhb(X509Certificate x509certificate) {
      this(x509certificate.getPublicKey());
   }
}
