package com.spire.presentation.packages;

import java.io.IOException;
import java.security.PublicKey;

public class sprodb implements sprt, PublicKey {
   private sprfcb spr_u2018_;
   private int spr_u2020_;
   private String spr_u2026_;
   private static final long spr_u203C_ = 1L;
   private int spr_u201D_;
   private sprjta spr_u2031_;

   public sprfcb spr_u2018__u2042_/* $VF was: spr‘⁂ */() {
      return this.spr_u2018_;
   }

   @Override
   public int hashCode() {
      return this.spr_u201D_ + this.spr_u2020_ + this.spr_u2031_.hashCode();
   }

   @Override
   public boolean equals(Object object) {
      if (object != null && object instanceof sprodb) {
         sprodb sprodb = (sprodb)object;
         return this.spr_u201D_ == sprodb.spr_u201D_ && this.spr_u2020_ == sprodb.spr_u2020_ && this.spr_u2031_.equals(sprodb.spr_u2031_);
      } else {
         return false;
      }
   }

   public sprodb(sprzcb sprzcb) {
      this(sprzcb.spr_u00AE__u2042_/* $VF was: spr®⁂ */(), sprzcb.spr_u2444__u00AC_/* $VF was: spr⑄¬ */(), sprzcb.spr_u2449__u2046_/* $VF was: spr⑉⁆ */(), sprzcb.spr_uFE3C__u2042_/* $VF was: spr︼⁂ */());
      this.spr_u2018_ = sprzcb.spr_u25D1_/* $VF was: spr◑ */();
   }

   @Override
   public byte[] getEncoded() {
      sprnhb sprnhb = new sprnhb(new sprtzd(this.spr_u2026_), this.spr_u201D_, this.spr_u2020_, this.spr_u2031_);
      sprije sprije = new sprije(this.spr_u203C__u201C_/* $VF was: spr‼“ */(), sprume.spr_u201D_);

      try {
         return new sprdce(sprije, sprnhb).spr_u2018_/* $VF was: spr‘ */();
      } catch (IOException ioexception) {
         return null;
      }
   }

   @Override
   public String getFormat() {
      return null;
   }

   public int spr_u2522__u2046_/* $VF was: spr┢⁆ */() {
      return this.spr_u2031_.spr_u2546__u2046_/* $VF was: spr╆⁆ */();
   }

   public String spr_u00AE__u2042_/* $VF was: spr®⁂ */() {
      return this.spr_u2026_;
   }

   @Override
   public String toString() {
      String s = sprjsg.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001cG\u0014H8A2A\u0001Q3H8G\u001aA(\u001e[");
      s = new StringBuilder()
         .insert(0, s)
         .append(sprvgz.spr_u2156__u201C_/* $VF was: spr⅖“ */("uY0[2A=\u0015:SuA=PuV:Q0\u0015u\u0015u\u0015u\u0015u\u0015o\u0015"))
         .append(this.spr_u201D_)
         .append("\n")
         .toString();
      s = new StringBuilder()
         .insert(0, s)
         .append(sprjsg.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00044V#K#\u00042K#V4G%M>JqG0T0F8H8P(\u001eq"))
         .append(this.spr_u2020_)
         .append("\n")
         .toString();
      return new StringBuilder()
         .insert(0, s)
         .append(sprvgz.spr_u2156__u201C_/* $VF was: spr⅖“ */("uR0[0G4A:GuX4A'\\-\u0015u\u0015u\u0015u\u0015u\u0015u\u0015o\u0015"))
         .append(this.spr_u2031_.toString())
         .toString();
   }

   public int spr_u2444__u00AC_/* $VF was: spr⑄¬ */() {
      return this.spr_u201D_;
   }

   @Override
   public String getAlgorithm() {
      return sprjsg.spr_u2156__u201C_/* $VF was: spr⅖“ */("i2a=M4G4");
   }

   public sprtzd spr_u203C__u201C_/* $VF was: spr‼“ */() {
      return new sprtzd("1.3.6.1.4.1.8301.3.1.3.4.2");
   }

   public int spr_u2449__u2046_/* $VF was: spr⑉⁆ */() {
      return this.spr_u2020_;
   }

   public sprvva spr_u2158__u2020_/* $VF was: spr⅘† */() {
      return null;
   }

   public sprodb(String s, int i, int j, sprjta sprjta) {
      this.spr_u2026_ = s;
      this.spr_u201D_ = i;
      this.spr_u2020_ = j;
      this.spr_u2031_ = sprjta;
   }

   public sprjta spr_u2584__u2020_/* $VF was: spr▄† */() {
      return this.spr_u2031_;
   }

   public sprodb(sprzna sprzna) {
      this(sprzna.spr_u00AE__u2042_/* $VF was: spr®⁂ */(), sprzna.spr_u2444__u00AC_/* $VF was: spr⑄¬ */(), sprzna.spr_u2449__u2046_/* $VF was: spr⑉⁆ */(), sprzna.spr_uFE3C__u2042_/* $VF was: spr︼⁂ */());
   }
}
