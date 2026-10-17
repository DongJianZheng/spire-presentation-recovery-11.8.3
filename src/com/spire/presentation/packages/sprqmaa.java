package com.spire.presentation.packages;

@sprtea
public abstract class sprqmaa<H> implements sprmga {
   @sprtea
   public int spr_u201C_;
   @sprtea
   public boolean spr_u2018_;
   @sprtea
   public H spr_u2020_;
   @sprtea
   public sprtyo<Integer, sprska> spr_u2026_;
   @sprtea
   public int spr_u203C_;
   @sprtea
   public int spr_u201D_;
   @sprtea
   public String spr_u2031_;

   public int spr_u2542__u25D0_/* $VF was: spr╂◐ */() {
      return this.spr_u201C_;
   }

   @sprtea
   public sprqmaa(String s, boolean i, int j, int k, sprtyo<Integer, sprska> sprtyo, int l, H object) {
      sprwrz.spr_u201D__u25CD_/* $VF was: spr”◍ */(s, sprbmia.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001eB\u0012i\u000bJ\u000f"));
      sprwrz.spr_u201D__u25CD_/* $VF was: spr”◍ */(k, sprquba.spr_u2156__u201C_/* $VF was: spr⅖“ */("Y\u0006T\u0005O\u000f\\'W\u000e]\u0019"));
      this.spr_u2031_ = s;
      this.spr_u2018_ = (boolean)i;
      this.spr_u203C_ = j;
      this.spr_u201D_ = k;
      this.spr_u2026_ = sprtyo;
      this.spr_u201C_ = l;
      this.spr_u2020_ = (H)object;
   }

   public boolean spr_u258F__u25CF_/* $VF was: spr▏● */(int i) {
      return this.spr_u2026_ != null && this.spr_u2026_.spr_u215F__u00AC_/* $VF was: spr⅟¬ */(i);
   }

   @Override
   public abstract int spr_u2247__u00A7_/* $VF was: spr≇§ */(int i);

   @Override
   public final String toString() {
      return new StringBuilder()
         .insert(0, this.getClass().getName())
         .append("(")
         .append(
            this.spr_u2031_ != null
               ? this.spr_u2031_
               : new StringBuilder().insert(0, sprbmia.spr_u2156__u201C_/* $VF was: spr⅖“ */("*")).append(Integer.toHexString(this.hashCode())).toString()
         )
         .append(")")
         .toString();
   }

   @Override
   public boolean spr_u2447__u00A7_/* $VF was: spr⑇§ */() {
      return this.spr_u2018_;
   }

   public sprtyo<Integer, sprska> spr_u2504__u25D0_/* $VF was: spr┄◐ */() {
      return this.spr_u2026_;
   }

   public int spr_u2524__u25CD_/* $VF was: spr┤◍ */() {
      return this.spr_u201D_;
   }

   @Override
   public int spr_u222F__u2122_/* $VF was: spr∯™ */() {
      return this.spr_u203C_;
   }

   public sprska spr_u2530__u25D0_/* $VF was: spr┰◐ */(int i) {
      return this.spr_u2026_ != null ? this.spr_u2026_.spr_u2447__u00A9_/* $VF was: spr⑇© */(i) : null;
   }

   public H spr_u2550__u25CD_/* $VF was: spr═◍ */() {
      return this.spr_u2020_;
   }

   @Override
   public String spr_u2440__u00A7_/* $VF was: spr⑀§ */() {
      return this.spr_u2031_;
   }
}
