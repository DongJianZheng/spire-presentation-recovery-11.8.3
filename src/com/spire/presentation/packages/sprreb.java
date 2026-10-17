package com.spire.presentation.packages;

import java.io.IOException;
import java.security.PrivateKey;

public class sprreb implements sprt, PrivateKey {
   private sprxta[] spr_u00A9_;
   private sprjta spr_u2019_;
   private sprmpa spr_u00B6_;
   private sprfcb spr_u201C_;
   private sprkqa spr_u2018_;
   private int spr_u2020_;
   private int spr_u2026_;
   private String spr_u203C_;
   private sprxta spr_u201D_;
   private static final long spr_u2031_ = 1L;

   public sprxta[] spr_u2542__u2046_/* $VF was: spr╂⁆ */() {
      return this.spr_u00A9_;
   }

   @Override
   public String toString() {
      String s = "";
      s = new StringBuilder()
         .insert(0, s)
         .append(sprwtba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0018:@+]1K6W1\u0018;]8J:]\u007fW9\u0018+P:\u00189Q:T;\u0018\u007f\u0018\u007f\u0018\u007f\u0002\u007f"))
         .append(this.spr_u2026_)
         .append("\n")
         .toString();
      s = new StringBuilder()
         .insert(0, s)
         .append(
            sprvsl.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u000f\u000bF\u0002J\u0001\\\u0006@\u0001\u000f\u0000IO[\u0007JOL\u0000K\n\u000fO\u000fO\u000fO\u000fO\u000fO\u000fO\u000fO\u0015O"
            )
         )
         .append(this.spr_u2020_)
         .append("\n")
         .toString();
      return new StringBuilder()
         .insert(0, s)
         .append(sprwtba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00186J-];M<Q=T:\u0018\u0018W/H>\u0018/W3A1W2Q>T\u007f\u0018\u007f\u0018\u007f\u0018\u007f\u0002\u007f"))
         .append(this.spr_u201D_)
         .append("\n")
         .toString();
   }

   public int spr_u2522__u2046_/* $VF was: spr┢⁆ */() {
      return this.spr_u2020_;
   }

   public sprtzd spr_u203C__u201C_/* $VF was: spr‼“ */() {
      return new sprtzd("1.3.6.1.4.1.8301.3.1.3.4.2");
   }

   @Override
   public String getFormat() {
      return null;
   }

   public sprxta spr_u2242__u2042_/* $VF was: spr≂⁂ */() {
      return this.spr_u201D_;
   }

   public sprmpa spr_u2580__u2020_/* $VF was: spr▀† */() {
      return this.spr_u00B6_;
   }

   public int spr_u2444__u00AC_/* $VF was: spr⑄¬ */() {
      return this.spr_u2026_;
   }

   @Override
   public boolean equals(Object object) {
      if (object != null && object instanceof sprreb) {
         sprreb sprreb = (sprreb)object;
         return this.spr_u2026_ == sprreb.spr_u2026_
            && this.spr_u2020_ == sprreb.spr_u2020_
            && this.spr_u00B6_.equals(sprreb.spr_u00B6_)
            && this.spr_u201D_.equals(sprreb.spr_u201D_)
            && this.spr_u2018_.equals(sprreb.spr_u2018_)
            && this.spr_u2019_.equals(sprreb.spr_u2019_);
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return this.spr_u2020_ + this.spr_u2026_ + this.spr_u00B6_.hashCode() + this.spr_u201D_.hashCode() + this.spr_u2018_.hashCode() + this.spr_u2019_.hashCode();
   }

   public sprreb(String s, int i, int j, sprmpa sprmpa, sprxta sprxta, sprkqa sprkqa, sprjta sprjta, sprxta[] asprxta) {
      this.spr_u203C_ = s;
      this.spr_u2026_ = i;
      this.spr_u2020_ = j;
      this.spr_u00B6_ = sprmpa;
      this.spr_u201D_ = sprxta;
      this.spr_u2018_ = sprkqa;
      this.spr_u2019_ = sprjta;
      this.spr_u00A9_ = asprxta;
   }

   public sprjta spr_u2507__u2046_/* $VF was: spr┇⁆ */() {
      return this.spr_u2019_;
   }

   public sprvva spr_u2158__u2020_/* $VF was: spr⅘† */() {
      return null;
   }

   @Override
   public String getAlgorithm() {
      return sprvsl.spr_u2156__u201C_/* $VF was: spr⅖“ */("b\fj\u0003F\nL\n");
   }

   @Override
   public byte[] getEncoded() {
      sprjab sprjab = new sprjab(new sprtzd(this.spr_u203C_), this.spr_u2026_, this.spr_u2020_, this.spr_u00B6_, this.spr_u201D_, this.spr_u2018_, this.spr_u2019_, this.spr_u00A9_);

      sprmke sprmkex;
      try {
         sprije sprije = new sprije(this.spr_u203C__u201C_/* $VF was: spr‼“ */(), sprume.spr_u201D_);
         sprmkex = new sprmke(sprije, sprjab);
      } catch (IOException ioexception1) {
         ioexception1.printStackTrace();
         return null;
      }

      sprmke sprmkex__local131_14 = sprmkex;

      try {
         return sprmkex__local131_14.spr_u2018_/* $VF was: spr‘ */();
      } catch (IOException ioexception) {
         ioexception.printStackTrace();
         return null;
      }
   }

   public sprkqa spr_u2523__u2046_/* $VF was: spr┣⁆ */() {
      return this.spr_u2018_;
   }

   public sprfcb spr_u2018__u2042_/* $VF was: spr‘⁂ */() {
      return this.spr_u201C_;
   }

   public sprreb(sprlhb sprlhb) {
      this(
         sprlhb.spr_u00AE__u2042_/* $VF was: spr®⁂ */(),
         sprlhb.spr_u2444__u00AC_/* $VF was: spr⑄¬ */(),
         sprlhb.spr_u2522__u2046_/* $VF was: spr┢⁆ */(),
         sprlhb.spr_u2580__u2020_/* $VF was: spr▀† */(),
         sprlhb.spr_u2242__u2042_/* $VF was: spr≂⁂ */(),
         sprlhb.spr_u2523__u2046_/* $VF was: spr┣⁆ */(),
         sprlhb.spr_u2507__u2046_/* $VF was: spr┇⁆ */(),
         sprlhb.spr_u2542__u2046_/* $VF was: spr╂⁆ */()
      );
      this.spr_u201C_ = sprlhb.spr_u25D1_/* $VF was: spr◑ */();
   }

   public int spr_u2449__u2046_/* $VF was: spr⑉⁆ */() {
      return this.spr_u201D_.spr_u2528_/* $VF was: spr┨ */();
   }

   public sprreb(sprxoa sprxoa) {
      this(
         sprxoa.spr_u00AE__u2042_/* $VF was: spr®⁂ */(),
         sprxoa.spr_u2444__u00AC_/* $VF was: spr⑄¬ */(),
         sprxoa.spr_u2522__u2046_/* $VF was: spr┢⁆ */(),
         sprxoa.spr_u2580__u2020_/* $VF was: spr▀† */(),
         sprxoa.spr_u2242__u2042_/* $VF was: spr≂⁂ */(),
         sprxoa.spr_u2523__u2046_/* $VF was: spr┣⁆ */(),
         sprxoa.spr_u2507__u2046_/* $VF was: spr┇⁆ */(),
         sprxoa.spr_u2542__u2046_/* $VF was: spr╂⁆ */()
      );
   }

   public String spr_u00AE__u2042_/* $VF was: spr®⁂ */() {
      return this.spr_u203C_;
   }
}
