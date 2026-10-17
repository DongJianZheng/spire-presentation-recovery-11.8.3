package com.spire.presentation.packages;

import java.security.Provider;
import java.security.SecureRandom;

public class sprrlk {
   private final String spr_u2020_;
   private final char[] spr_u2026_;
   private sprzlg spr_u203C_ = new sprzlg();
   private final String spr_u201D_;
   private SecureRandom spr_u2031_ = new SecureRandom();

   public sprrlk(String s, char[] achar) {
      this(null, s, achar);
   }

   public sprrlk spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(Provider provider) {
      this.spr_u203C_.spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(provider);
      return this;
   }

   public sprrlk spr_u2591__u2444_/* $VF was: spr░⑄ */(SecureRandom securerandom) {
      this.spr_u2031_ = securerandom;
      return this;
   }

   public sprpok spr_u2535__u2013_/* $VF was: spr┵– */() throws sprhjg {
      return new sprpok(this.spr_u2020_, this.spr_u201D_, this.spr_u2026_, this.spr_u2031_, this.spr_u203C_.spr_u2535__u2013_/* $VF was: spr┵– */());
   }

   public sprrlk(String s, String s1, char[] achar) {
      this.spr_u2020_ = s;
      this.spr_u201D_ = s1;
      this.spr_u2026_ = achar;
   }

   public sprrlk spr_u253B__u2042_/* $VF was: spr┻⁂ */(String s) {
      this.spr_u203C_.spr_u253B__u2042_/* $VF was: spr┻⁂ */(s);
      return this;
   }
}
