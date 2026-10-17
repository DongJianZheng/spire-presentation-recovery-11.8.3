package com.spire.presentation.packages;

import java.io.IOException;

public class sprgme extends sprvva implements sprx {
   private byte[] spr_u2031_;

   @Override
   public boolean spr_u2502__u2021_/* $VF was: spr│‡ */(sprvva sprvva) {
      return !(sprvva instanceof sprgme) ? false : sprzra.spr_u2520__u201D_/* $VF was: spr┠” */(this.spr_u2031_, ((sprgme)sprvva).spr_u2031_);
   }

   public static sprgme spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object == null || object instanceof sprgme) {
         return (sprgme)object;
      }

      if (object instanceof byte[]) {
         try {
            return (sprgme)spr_u25D1__u2019_/* $VF was: spr◑’ */((byte[])object);
         } catch (Exception exception) {
            throw new IllegalArgumentException(
               new StringBuilder()
                  .insert(0, sprraja.spr_u2156__u201C_/* $VF was: spr⅖“ */("K?M>J8@6\u000e4\\#A#\u000e8@qI4Z\u0018@\"Z0@2Kk\u000e"))
                  .append(exception.toString())
                  .toString()
            );
         }
      } else {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprnwj.spr_u2156__u201C_/* $VF was: spr⅖“ */("z!\u007f(t,\u007fm|/y(p93$}mt(g\u0004}>g,}.vw3"))
               .append(object.getClass().getName())
               .toString()
         );
      }
   }

   @Override
   public int hashCode() {
      return sprzra.spr_u06E9__u2021_/* $VF was: spr۩‡ */(this.spr_u2031_);
   }

   @Override
   public boolean spr_u252F__u201D_/* $VF was: spr┯” */() {
      return false;
   }

   @Override
   public int spr_u201D__u2021_/* $VF was: spr”‡ */() {
      return 1 + sprcme.spr_u252C__u222B_/* $VF was: spr┬∫ */(this.spr_u2031_.length) + this.spr_u2031_.length;
   }

   public static sprgme spr_u2516__u201C_/* $VF was: spr┖“ */(spryte spryte, boolean i) {
      sprvva sprvva = spryte.spr_u2514__u2022_/* $VF was: spr└• */();
      return !i && !(sprvva instanceof sprgme)
         ? new sprgme(sprxue.spr_u2531__u201C_/* $VF was: spr┱“ */(sprvva).spr_u222D__u21C6_/* $VF was: spr∭⇆ */())
         : spr_u2531__u201C_/* $VF was: spr┱“ */(sprvva);
   }

   public byte[] spr_u222D__u21C6_/* $VF was: spr∭⇆ */() {
      return sprzra.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u2031_);
   }

   public sprgme(String s) {
      this(sprywa.spr_u215D__u201D_/* $VF was: spr⅝” */(s));
   }

   @Override
   public String spr_u2327_/* $VF was: spr⌧ */() {
      return sprywa.spr_u25D1__u2019_/* $VF was: spr◑’ */(this.spr_u2031_);
   }

   @Override
   public void spr_u2588__u201D_/* $VF was: spr█” */(sprope sprope) throws IOException {
      sprope.spr_u2506__u222B_/* $VF was: spr┆∫ */(20, this.spr_u2031_);
   }

   public sprgme(byte[] abyte) {
      this.spr_u2031_ = abyte;
   }

   @Override
   public String toString() {
      return this.spr_u2327_/* $VF was: spr⌧ */();
   }
}
