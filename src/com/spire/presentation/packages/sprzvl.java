package com.spire.presentation.packages;

import java.security.PrivateKey;
import java.security.Provider;

public class sprzvl extends sprlwl {
   private final Provider spr_u2031_;

   public sprzvl(Provider provider) {
      super(null);
      this.spr_u2031_ = provider;
   }

   @Override
   public sprlj spr_u2449__u21A0_/* $VF was: spr⑉↠ */() throws sprhjg {
      return new sprzlg().spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(this.spr_u2031_).spr_u2535__u2013_/* $VF was: spr┵– */();
   }

   @Override
   public sprcf spr_u2554__u21A1_/* $VF was: spr╔↡ */(String s, PrivateKey privatekey) throws sprhjg {
      privatekey = sproul.spr_u2550__u244A_/* $VF was: spr═⑊ */(privatekey);
      return new sprhhg(s).spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(this.spr_u2031_).spr_u25A7__u2042_/* $VF was: spr▧⁂ */(privatekey);
   }
}
