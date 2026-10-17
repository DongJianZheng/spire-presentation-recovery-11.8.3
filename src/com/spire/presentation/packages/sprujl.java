package com.spire.presentation.packages;

import java.security.Key;
import java.security.PrivateKey;
import java.security.Provider;
import java.security.interfaces.RSAPrivateKey;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;

public class sprujl extends sprnng {
   private sprmz spr_u2020_ = new sprjrl();
   private final sprddm spr_u2026_;
   private Map spr_u203C_ = new HashMap();
   private final int spr_u201D_;
   private PrivateKey spr_u2031_;

   @Override
   public sprnfg spr_u2326__u2013_/* $VF was: spr⌦– */(sprddm sprddm, byte[] abyte) throws spryhg {
      sprytm sprytm;
      sprddm sprddmx = (sprytm = com.spire.presentation.packages.sprytm.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u2026_.spr_u25D1_/* $VF was: spr◑ */())).spr_u224C__u2501_/* $VF was: spr≌━ */();

      try {
         byte[] abyte1 = new spraom(sprddmx, this.spr_u201D_, sprytm.spr_u2525__u2500_/* $VF was: spr┥─ */()).spr_u2018_/* $VF was: spr‘ */();
         if (this.spr_u2031_ instanceof RSAPrivateKey) {
            Cipher cipher1 = sproul.spr_u2592__u244A_/* $VF was: spr▒⑊ */(this.spr_u2020_, sprytm.spr_u3027__u2500_/* $VF was: spr〧─ */().spr_u250F_/* $VF was: spr┏ */(), new HashMap());

            try {
               String s1 = sproul.spr_u3004__u246B_/* $VF was: spr〄⑫ */(sprddmx.spr_u250F_/* $VF was: spr┏ */());
               sprvei sprvei = new sprhdi(s1, this.spr_u201D_ * 8, abyte1).spr_u258A__u233E_/* $VF was: spr▊⌾ */(sprytm.spr_u25A1__u2500_/* $VF was: spr□─ */()).spr_u2535__u2013_/* $VF was: spr┵– */();
               cipher1.init(4, this.spr_u2031_, sprvei);
               Key key1 = cipher1.unwrap(
                  sproze.spr_u2339__u2021_/* $VF was: spr⌹‡ */(
                     sprytm.spr_u2526__u2501_/* $VF was: spr┦━ */().spr_u222D__u21C6_/* $VF was: spr∭⇆ */(), sprytm.spr_u3180__u21C6_/* $VF was: sprㆀ⇆ */().spr_u222D__u21C6_/* $VF was: spr∭⇆ */()
                  ),
                  s1,
                  3
               );
               return new spreqg(sprddm, key1);
            } catch (Exception exception) {
               throw new spryhg(
                  new StringBuilder()
                     .insert(0, sprzbr.spr_u2156__u201C_/* $VF was: spr⅖“ */("u\u0013A\u001fL\u0018\u0000\tO]W\u000fA\r\u0000\u001eO\u0013T\u0018N\tS]K\u0018YG\u0000"))
                     .append(exception.getMessage())
                     .toString(),
                  exception
               );
            }
         } else {
            Cipher cipher = sproul.spr_u2592__u244A_/* $VF was: spr▒⑊ */(this.spr_u2020_, sprytm.spr_u3027__u2500_/* $VF was: spr〧─ */().spr_u250F_/* $VF was: spr┏ */(), new HashMap());
            String s = sproul.spr_u3004__u246B_/* $VF was: spr〄⑫ */(sprddmx.spr_u250F_/* $VF was: spr┏ */());
            sprvei sprveix = new sprhdi(s, this.spr_u201D_ * 8, abyte1).spr_u258A__u233E_/* $VF was: spr▊⌾ */(sprytm.spr_u25A1__u2500_/* $VF was: spr□─ */()).spr_u2535__u2013_/* $VF was: spr┵– */();
            cipher.init(4, this.spr_u2031_, sprveix);
            Key key = cipher.unwrap(
               sproze.spr_u2339__u2021_/* $VF was: spr⌹‡ */(
                  sprytm.spr_u2526__u2501_/* $VF was: spr┦━ */().spr_u222D__u21C6_/* $VF was: spr∭⇆ */(), sprytm.spr_u3180__u21C6_/* $VF was: sprㆀ⇆ */().spr_u222D__u21C6_/* $VF was: spr∭⇆ */()
               ),
               s,
               3
            );
            return new spreqg(sprddm, key);
         }
      } catch (Exception exception1) {
         throw new spryhg(
            new StringBuilder()
               .insert(
                  0,
                  sprpaia.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "\u001f\u0004\u0019\u0019\n\b\u0013\u0013\u0014\\\u001f\u0012\u0019\u000e\u0003\f\u000e\u0015\u0014\u001bZ\u0017\u001f\u0005@\\"
                  )
               )
               .append(exception1.getMessage())
               .toString(),
            exception1
         );
      }
   }

   public sprujl spr_u06E9__u2326_/* $VF was: spr۩⌦ */(sprlem sprlem, String s) {
      this.spr_u203C_.put(sprlem, s);
      return this;
   }

   public sprujl spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(Provider provider) {
      this.spr_u2020_ = new sprdhl(provider);
      return this;
   }

   public int spr_u2517__u246B_/* $VF was: spr┗⑫ */() {
      return this.spr_u201D_;
   }

   public sprujl(sprddm sprddm, PrivateKey privatekey) {
      super(sprcom.spr_u2531__u201C_/* $VF was: spr┱“ */(privatekey.getEncoded()).spr_u25D1__u21C7_/* $VF was: spr◑⇇ */());
      sprytm sprytm = com.spire.presentation.packages.sprytm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprddm.spr_u25D1_/* $VF was: spr◑ */());
      this.spr_u2031_ = privatekey;
      this.spr_u2026_ = sprddm;
      this.spr_u201D_ = sproul.spr_u322E__u20DE__u244A_/* $VF was: spr㈮⃞⑊ */(sprytm.spr_u224C__u2501_/* $VF was: spr≌━ */().spr_u250F_/* $VF was: spr┏ */());
   }

   public sprujl spr_u253B__u2042_/* $VF was: spr┻⁂ */(String s) {
      this.spr_u2020_ = new sprpfl(s);
      return this;
   }
}
