package com.spire.presentation.packages;

import java.security.Key;
import java.security.PrivateKey;
import java.security.Provider;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;

public class sprtlg extends sprnng {
   private PrivateKey spr_u2020_;
   private sprvng spr_u2026_ = new sprvng(new sprrul());
   private byte[] spr_u203C_;
   private byte[] spr_u201D_;
   private Map spr_u2031_ = new HashMap();

   public sprtlg spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(Provider provider) {
      this.spr_u2026_ = new sprvng(new sprkhi(provider));
      return this;
   }

   public sprtlg(sprddm sprddm, PrivateKey privatekey, byte[] abyte, byte[] abyte1) {
      super(sprddm);
      this.spr_u2020_ = privatekey;
      this.spr_u203C_ = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(abyte);
      this.spr_u201D_ = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(abyte1);
   }

   public sprtlg spr_u253B__u2042_/* $VF was: spr┻⁂ */(String s) {
      this.spr_u2026_ = new sprvng(new sprxil(s));
      return this;
   }

   @Override
   public sprnfg spr_u2326__u2013_/* $VF was: spr⌦– */(sprddm sprddm, byte[] abyte) throws spryhg {
      sproqm sproqm = com.spire.presentation.packages.sproqm.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u250C_/* $VF was: spr┌ */().spr_u25D1_/* $VF was: spr◑ */());
      Cipher cipher = this.spr_u2026_.spr_u2122__u2327_/* $VF was: spr™⌧ */(this.spr_u250C_/* $VF was: spr┌ */().spr_u250F_/* $VF was: spr┏ */(), this.spr_u2031_);
      String s = this.spr_u2026_.spr_u25CD__u2327_/* $VF was: spr◍⌧ */(sproqm.spr_u2529__u2501_/* $VF was: spr┩━ */().spr_u250F_/* $VF was: spr┏ */());
      sprzlm sprzlm;
      int i = (sprzlm = com.spire.presentation.packages.sprzlm.spr_u2531__u201C_/* $VF was: spr┱“ */(sproqm.spr_u3027__u2500_/* $VF was: spr〧─ */().spr_u25D1_/* $VF was: spr◑ */())).spr_u2513__u21C7_/* $VF was: spr┓⇇ */().intValue()
         * 8;

      Key key;
      try {
         spramk spramk = new sprepk(sproqm.spr_u2529__u2501_/* $VF was: spr┩━ */(), this.spr_u203C_, this.spr_u201D_).spr_u2535__u2013_/* $VF was: spr┵– */();
         sprvei sprvei = new sprhdi(s, i, spramk.spr_u2018_/* $VF was: spr‘ */())
            .spr_u258A__u233E_/* $VF was: spr▊⌾ */(sprzlm.spr_u250C__u2501_/* $VF was: spr┌━ */())
            .spr_u2535__u2013_/* $VF was: spr┵– */();
         cipher.init(4, this.spr_u2020_, sprvei);
         key = cipher.unwrap(abyte, this.spr_u2026_.spr_u2581__u2327_/* $VF was: spr▁⌧ */(sprddm.spr_u250F_/* $VF was: spr┏ */()), 3);
      } catch (Exception exception) {
         throw new spryhg(
            new StringBuilder()
               .insert(
                  0,
                  spryeo.spr_u2156__u201C_/* $VF was: spr⅖“ */("s\u001aG\u0016J\u0011\u0006\u0000ITS\u001aQ\u0006G\u0004\u0006\u0017I\u001aR\u0011H\u0000UTM\u0011_N\u0006")
               )
               .append(exception.getMessage())
               .toString(),
            exception
         );
      }

      return new spreqg(sprddm, key);
   }
}
