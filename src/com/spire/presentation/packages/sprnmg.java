package com.spire.presentation.packages;

import java.security.Provider;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.cert.X509Certificate;
import java.util.HashMap;
import javax.crypto.Cipher;

public class sprnmg extends sprymg {
   private final byte[] spr_u201C_;
   private final String spr_u2018_;
   private final int spr_u2020_;
   private SecureRandom spr_u2026_;
   private final byte[] spr_u203C_;
   private PublicKey spr_u201D_;
   private sprvng spr_u2031_ = new sprvng(new sprrul());

   public sprnmg spr_u2159__u2042_/* $VF was: spr⅙⁂ */(SecureRandom securerandom) {
      this.spr_u2026_ = securerandom;
      return this;
   }

   public sprnmg spr_u253B__u2042_/* $VF was: spr┻⁂ */(String s) {
      this.spr_u2031_ = new sprvng(new sprxil(s));
      return this;
   }

   @Override
   public byte[] spr_u258E__u2013_/* $VF was: spr▎– */(sprnfg sprnfg) throws spryhg {
      Cipher cipher = this.spr_u2031_.spr_u2122__u2327_/* $VF was: spr™⌧ */(this.spr_u250C_/* $VF was: spr┌ */().spr_u250F_/* $VF was: spr┏ */(), new HashMap());

      try {
         spramk spramk = new sprepk(sprihg.spr_u2513__u2327_/* $VF was: spr┓⌧ */(this.spr_u2018_, this.spr_u2020_), this.spr_u203C_, this.spr_u201C_).spr_u2535__u2013_/* $VF was: spr┵– */();
         sprvei sprvei = new sprhdi(this.spr_u2018_, this.spr_u2020_, spramk.spr_u2018_/* $VF was: spr‘ */()).spr_u2535__u2013_/* $VF was: spr┵– */();
         cipher.init(3, this.spr_u201D_, sprvei, this.spr_u2026_);
         return cipher.wrap(spruig.spr_u3027__u2328_/* $VF was: spr〧⌨ */(sprnfg));
      } catch (Exception exception) {
         throw new spryhg(
            new StringBuilder()
               .insert(0, sprboc.spr_u2156__u201C_/* $VF was: spr⅖“ */("iT]XP_\u001cNS\u001aKH]J\u001cYSTH_RNO\u001aW_E\u0000\u001c"))
               .append(exception.getMessage())
               .toString(),
            exception
         );
      }
   }

   public sprnmg(PublicKey publickey, String s, int i, byte[] abyte, byte[] abyte1) {
      super(
         new sprddm(
            sprdl.spr_u222D_,
            new sproqm(new sprddm(sprip.spr_u00B6_, new sprzlm(new sprddm(sprbr.spr_u250A_, new sprddm(sprwr.spr_u233B_)), (i + 7) / 8)), sprihg.spr_u2513__u2327_/* $VF was: spr┓⌧ */(s, i))
         )
      );
      this.spr_u201D_ = publickey;
      this.spr_u2018_ = s;
      this.spr_u2020_ = i;
      this.spr_u203C_ = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(abyte);
      this.spr_u201C_ = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(abyte1);
   }

   public sprnmg spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(Provider provider) {
      this.spr_u2031_ = new sprvng(new sprkhi(provider));
      return this;
   }

   public sprnmg(X509Certificate x509certificate, String s, int i, byte[] abyte, byte[] abyte1) {
      this(x509certificate.getPublicKey(), s, i, abyte, abyte1);
   }
}
