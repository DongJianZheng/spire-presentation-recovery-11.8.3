package com.spire.presentation.packages;

import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Provider;

public class sprmwg implements sprrk {
   private final sprrr spr_u2031_;

   private sprmwg(sprrr digest) { this.spr_u2031_ = digest; }


   public sprmwg spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(Provider provider) {
      return new sprmwg(new sprkhi(provider));
   }

   public sprmwg spr_u253B__u2042_/* $VF was: spr┻⁂ */(String s) {
      return new sprmwg(new sprxil(s));
   }

   @Override
   public byte[] spr_u257E__u2013_/* $VF was: spr╾– */(sprifm sprifm) throws sprtqg {
      sprar sprar = sprifm.spr_u2447_/* $VF was: spr⑇ */();
      if (sprifm.spr_u201D_/* $VF was: spr” */() <= 3) {
         sprwcm sprwcm = (sprwcm)sprar;

         try {
            MessageDigest messagedigest2 = this.spr_u2031_.spr_u25A8__u2013_/* $VF was: spr▨– */("MD5");
            byte[] abyte1 = new sprghm(sprwcm.spr_u2542__uFE3B_/* $VF was: spr╂︻ */()).spr_u2018_/* $VF was: spr‘ */();
            messagedigest2.update(abyte1, 2, abyte1.length - 2);
            abyte1 = new sprghm(sprwcm.spr_u2157__uFE34_/* $VF was: spr⅗︴ */()).spr_u2018_/* $VF was: spr‘ */();
            messagedigest2.update(abyte1, 2, abyte1.length - 2);
            return messagedigest2.digest();
         } catch (NoSuchAlgorithmException nosuchalgorithmexception) {
            throw new sprtqg(sprnnp.spr_u2156__u201C_/* $VF was: spr⅖“ */("=)0o*h8!0,~\u0005\u001a}"), nosuchalgorithmexception);
         } catch (NoSuchProviderException nosuchproviderexception) {
            throw new sprtqg(sprwmr.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0005f\b \u0012'\u0000n\bcFJ\"2"), nosuchproviderexception);
         } catch (IOException ioexception) {
            throw new sprtqg(
               new StringBuilder().insert(0, sprnnp.spr_u2156__u201C_/* $VF was: spr⅖“ */("+?&y<~-0+1,;h5-'h='381&;&*;dh")).append(ioexception.getMessage()).toString(),
               ioexception
            );
         }
      } else if (sprifm.spr_u201D_/* $VF was: spr” */() == 4) {
         try {
            byte[] abyte2 = sprifm.spr_uFE3B__u2500_/* $VF was: spr︻─ */();
            MessageDigest messagedigest1 = this.spr_u2031_.spr_u25A8__u2013_/* $VF was: spr▨– */("SHA1");
            messagedigest1.update((byte)-103);
            messagedigest1.update((byte)(abyte2.length >> 8));
            messagedigest1.update((byte)abyte2.length);
            messagedigest1.update(abyte2);
            return messagedigest1.digest();
         } catch (NoSuchAlgorithmException nosuchalgorithmexception1) {
            throw new sprtqg(sprwmr.spr_u2156__u201C_/* $VF was: spr⅖“ */("d\u0007iAsFa\u000fi\u0002'5O'6"), nosuchalgorithmexception1);
         } catch (NoSuchProviderException nosuchproviderexception1) {
            throw new sprtqg(sprnnp.spr_u2156__u201C_/* $VF was: spr⅖“ */("+?&y<~.7&:h\r\u0000\u001fy"), nosuchproviderexception1);
         } catch (IOException ioexception1) {
            throw new sprtqg(
               new StringBuilder()
                  .insert(0, sprwmr.spr_u2156__u201C_/* $VF was: spr⅖“ */("d\u0007iAsFb\bd\tc\u0003'\rb\u001f'\u0005h\u000bw\ti\u0003i\u0012t\\'"))
                  .append(ioexception1.getMessage())
                  .toString(),
               ioexception1
            );
         }
      } else if (sprifm.spr_u201D_/* $VF was: spr” */() == 6) {
         try {
            byte[] abyte = sprifm.spr_uFE3B__u2500_/* $VF was: spr︻─ */();
            MessageDigest messagedigest = this.spr_u2031_.spr_u25A8__u2013_/* $VF was: spr▨– */("SHA256");
            messagedigest.update((byte)-101);
            messagedigest.update((byte)(abyte.length >> 24));
            messagedigest.update((byte)(abyte.length >> 16));
            messagedigest.update((byte)(abyte.length >> 8));
            messagedigest.update((byte)abyte.length);
            messagedigest.update(abyte);
            return messagedigest.digest();
         } catch (NoSuchAlgorithmException nosuchalgorithmexception2) {
            throw new sprtqg(sprnnp.spr_u2156__u201C_/* $VF was: spr⅖“ */("+?&y<~.7&:h\r\u0000\u001fzk~"), nosuchalgorithmexception2);
         } catch (NoSuchProviderException nosuchproviderexception2) {
            throw new sprtqg(sprwmr.spr_u2156__u201C_/* $VF was: spr⅖“ */("d\u0007iAsFa\u000fi\u0002'5O'5S1"), nosuchproviderexception2);
         } catch (IOException ioexception2) {
            throw new sprtqg(
               new StringBuilder().insert(0, sprnnp.spr_u2156__u201C_/* $VF was: spr⅖“ */("+?&y<~-0+1,;h5-'h='381&;&*;dh")).append(ioexception2.getMessage()).toString(),
               ioexception2
            );
         }
      } else {
         throw new sprwhm(
            new StringBuilder()
               .insert(0, sprwmr.spr_u2156__u201C_/* $VF was: spr⅖“ */("R\bt\u0013w\u0016h\u0014s\u0003cFW!WFl\u0003~Fq\u0003u\u0015n\ti\\'"))
               .append(sprifm.spr_u201D_/* $VF was: spr” */())
               .toString()
         );
      }
   }

   public sprmwg() {
      this(new sprrul());
   }
}
