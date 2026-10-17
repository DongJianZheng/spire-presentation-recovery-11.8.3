package com.spire.presentation.packages;

public class sprwtda {
   private sprbrda spr_u2026_;
   private byte[] spr_u203C_;
   private sprbrda spr_u201D_;
   private byte spr_u2031_ = 0;

   public byte[] spr_u00A7__u00AC_/* $VF was: spr§¬ */() {
      return this.spr_u2026__u215E_/* $VF was: spr…⅞ */().spr_u00A7__u00AC_/* $VF was: spr§¬ */();
   }

   public byte[] spr_u2586__u222B_/* $VF was: spr▆∫ */() {
      return this.spr_u203C_ == null ? null : (byte[])this.spr_u203C_.clone();
   }

   public byte spr_u201D_/* $VF was: spr” */() {
      return this.spr_u2031_;
   }

   public sprbrda spr_u2583__u21A0_/* $VF was: spr▃↠ */() {
      return this.spr_u2026_;
   }

   public sprwtda(byte[] abyte) {
      this(new sprosda(abyte));
   }

   public void spr_u2042__u258F_/* $VF was: spr⁂▏ */(byte i) {
      this.spr_u2031_ = (byte)i;
   }

   public sprwtda(sprosda sprosda) {
      this();
      if (sprosda.spr_u232E__u00AC_/* $VF was: spr⌮¬ */() != 48 || sprosda.spr_u2593__u00AC_/* $VF was: spr▓¬ */() < 2) {
         throw new sprquha(sprugg.spr_u2156__u201C_/* $VF was: spr⅖“ */("Ukjdplx%Yk\u007fweuh`xA}q}"));
      }

      if (sprosda.spr_u232C__u00A9_/* $VF was: spr⌬© */(0).spr_u232E__u00AC_/* $VF was: spr⌮¬ */() != 2) {
         throw new sprquha(sprvse.spr_u2156__u201C_/* $VF was: spr⅖“ */("RCmLwD\u007f\rmHi^rBu"));
      }

      this.spr_u2031_ = sprosda.spr_u232C__u00A9_/* $VF was: spr⌬© */(0).spr_u2540_/* $VF was: spr╀ */()[0];
      sprosda sprosdax;
      if ((sprosdax = sprosda.spr_u232C__u00A9_/* $VF was: spr⌬© */(1)).spr_u232E__u00AC_/* $VF was: spr⌮¬ */() != 48) {
         throw new sprquha(sprugg.spr_u2156__u201C_/* $VF was: spr⅖“ */("huvolrb<@rfn|lqya_jrqykhLrcs"));
      }

      sprosda sprosdaxx;
      if ((sprosdaxx = sprosdax.spr_u232C__u00A9_/* $VF was: spr⌬© */(0)).spr_u232E__u00AC_/* $VF was: spr⌮¬ */() != 6) {
         throw new sprquha(sprvse.spr_u2156__u201C_/* $VF was: spr⅖“ */("@r^hDuJ;huNiTkY~IXBuY~CoduKt\u0003XBuY~Coyb]~"));
      }

      this.spr_u2026_ = new sprbrda(sprvuda.spr_u00B6__u215F_/* $VF was: spr¶⅟ */(sprosdaxx));
      sprosda sprosdaxxx;
      if ((sprosdaxxx = sprosdax.spr_u232C__u00A9_/* $VF was: spr⌬© */(1)).spr_u232E__u00AC_/* $VF was: spr⌮¬ */() != 48) {
         throw new sprquha(sprugg.spr_u2156__u201C_/* $VF was: spr⅖“ */("qlovuk{%Yk\u007fweuh`xFskh`rqUkzj2Fskh`rqYk\u007fweuhlsk]i{jnlhmqLx`rqucu`n"));
      }

      this.spr_u201D_ = new sprbrda(sprvuda.spr_u00B6__u215F_/* $VF was: spr¶⅟ */(sprosdaxxx.spr_u232C__u00A9_/* $VF was: spr⌬© */(0)));
      this.spr_u201D_.spr_u21AE__u215E_/* $VF was: spr↮⅞ */(sprosdaxxx.spr_u232C__u00A9_/* $VF was: spr⌬© */(1));
      sprosda sprosdaxxxx;
      if (((sprosdaxxxx = sprosdax.spr_u232C__u00A9_/* $VF was: spr⌬© */(2)).spr_u232E__u00AC_/* $VF was: spr⌮¬ */() & 255) != 128) {
         throw new sprquha(sprvse.spr_u2156__u201C_/* $VF was: spr⅖“ */("vDh^rC|\r^Cx_b]oH\u007fntCoHuYRC}B5huNiTkY~IXBuY~Co"));
      }

      this.spr_u203C_ = sprosdaxxxx.spr_u2540_/* $VF was: spr╀ */();
   }

   public sprosda spr_u257A__u215D_/* $VF was: spr╺⅝ */() {
      return this.spr_u2026__u215E_/* $VF was: spr…⅞ */();
   }

   public sprbrda spr_u2594__u21C7_/* $VF was: spr▔⇇ */() {
      return this.spr_u201D_;
   }

   public sprwtda() {
   }

   public sprosda spr_u2026__u215E_/* $VF was: spr…⅞ */() {
      return null;
   }
}
