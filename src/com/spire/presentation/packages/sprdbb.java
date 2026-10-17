package com.spire.presentation.packages;

import java.io.IOException;
import java.security.PublicKey;

public class sprdbb implements sprt, PublicKey {
   private static final long spr_u2018_ = 1L;
   private int spr_u2020_;
   private sprjta spr_u2026_;
   private String spr_u203C_;
   private int spr_u201D_;
   private sprdcb spr_u2031_;

   @Override
   public String getFormat() {
      return null;
   }

   @Override
   public String getAlgorithm() {
      return sprebda.spr_u2156__u201C_/* $VF was: spr⅖“ */("W\u0013_\u001cs\u0015y\u0015");
   }

   @Override
   public String toString() {
      String s = sprtcz.spr_u2156__u201C_/* $VF was: spr⅖“ */("Z5R:~3t3G#u:~5\\3nl\u001d");
      s = new StringBuilder()
         .insert(0, s)
         .append(sprebda.spr_u2156__u201C_/* $VF was: spr⅖“ */(":\u001c\u007f\u001e}\u0004rPu\u0016:\u0004r\u0015:\u0013u\u0014\u007fP:P:P:P:P P"))
         .append(this.spr_u2020_)
         .append("\n")
         .toString();
      s = new StringBuilder()
         .insert(0, s)
         .append(sprtcz.spr_u2156__u201C_/* $VF was: spr⅖“ */("vr$e9evt9e$r5c?x875v&v4~:~\"nl7"))
         .append(this.spr_u201D_)
         .append("\n")
         .toString();
      return new StringBuilder()
         .insert(0, s)
         .append(sprebda.spr_u2156__u201C_/* $VF was: spr⅖“ */(":\u0017\u007f\u001e\u007f\u0002{\u0004u\u0002:\u001d{\u0004h\u0019bP:P:P:P:P:P P"))
         .append(this.spr_u2026_.toString())
         .toString();
   }

   public sprdcb spr_u25A9__u2046_/* $VF was: spr▩⁆ */() {
      return this.spr_u2031_;
   }

   @Override
   public byte[] getEncoded() {
      sprcdb sprcdb = new sprcdb(new sprtzd(this.spr_u203C_), this.spr_u2020_, this.spr_u201D_, this.spr_u2026_);
      sprije sprije = new sprije(this.spr_u203C__u201C_/* $VF was: spr‼“ */(), sprume.spr_u201D_);

      try {
         return new sprdce(sprije, sprcdb).spr_u2018_/* $VF was: spr‘ */();
      } catch (IOException ioexception) {
         return null;
      }
   }

   public int spr_u2522__u2046_/* $VF was: spr┢⁆ */() {
      return this.spr_u2026_.spr_u2546__u2046_/* $VF was: spr╆⁆ */();
   }

   public int spr_u2449__u2046_/* $VF was: spr⑉⁆ */() {
      return this.spr_u201D_;
   }

   public int spr_u2444__u00AC_/* $VF was: spr⑄¬ */() {
      return this.spr_u2020_;
   }

   public String spr_u00AE__u2042_/* $VF was: spr®⁂ */() {
      return this.spr_u203C_;
   }

   public sprjta spr_u2584__u2020_/* $VF was: spr▄† */() {
      return this.spr_u2026_;
   }

   public sprvva spr_u2158__u2020_/* $VF was: spr⅘† */() {
      return null;
   }

   public sprdbb(String s, int i, int j, sprjta sprjta) {
      this.spr_u203C_ = s;
      this.spr_u2020_ = i;
      this.spr_u201D_ = j;
      this.spr_u2026_ = sprjta;
   }

   public sprdbb(sprzoa sprzoa) {
      this(sprzoa.spr_u00AE__u2042_/* $VF was: spr®⁂ */(), sprzoa.spr_u2444__u00AC_/* $VF was: spr⑄¬ */(), sprzoa.spr_u2449__u2046_/* $VF was: spr⑉⁆ */(), sprzoa.spr_u2584__u2020_/* $VF was: spr▄† */());
   }

   public sprtzd spr_u203C__u201C_/* $VF was: spr‼“ */() {
      return new sprtzd("1.3.6.1.4.1.8301.3.1.3.4.1");
   }

   @Override
   public boolean equals(Object object) {
      if (!(object instanceof sprdbb)) {
         return false;
      }

      sprdbb sprdbb = (sprdbb)object;
      return this.spr_u2020_ == sprdbb.spr_u2020_ && this.spr_u201D_ == sprdbb.spr_u201D_ && this.spr_u2026_.equals(sprdbb.spr_u2026_);
   }

   @Override
   public int hashCode() {
      return this.spr_u2020_ + this.spr_u201D_ + this.spr_u2026_.hashCode();
   }

   public sprdbb(sprgeb sprgeb) {
      this(sprgeb.spr_u00AE__u2042_/* $VF was: spr®⁂ */(), sprgeb.spr_u2444__u00AC_/* $VF was: spr⑄¬ */(), sprgeb.spr_u2449__u2046_/* $VF was: spr⑉⁆ */(), sprgeb.spr_u2584__u2020_/* $VF was: spr▄† */());
      this.spr_u2031_ = sprgeb.spr_u25D1_/* $VF was: spr◑ */();
   }
}
