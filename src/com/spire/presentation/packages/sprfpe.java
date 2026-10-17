package com.spire.presentation.packages;

import java.io.IOException;

public class sprfpe extends sprvva implements sprx {
   private byte[] spr_u2031_;

   @Override
   public boolean spr_u252F__u201D_/* $VF was: spr┯” */() {
      return false;
   }

   public byte[] spr_u222D__u21C6_/* $VF was: spr∭⇆ */() {
      return sprzra.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u2031_);
   }

   @Override
   public String spr_u2327_/* $VF was: spr⌧ */() {
      return sprywa.spr_u2102__u201D_/* $VF was: sprℂ” */(this.spr_u2031_);
   }

   @Override
   public int spr_u201D__u2021_/* $VF was: spr”‡ */() {
      return 1 + sprcme.spr_u252C__u222B_/* $VF was: spr┬∫ */(this.spr_u2031_.length) + this.spr_u2031_.length;
   }

   public static sprfpe spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object instanceof sprgme) {
         return new sprfpe(((sprgme)object).spr_u222D__u21C6_/* $VF was: spr∭⇆ */());
      }

      if (object == null || object instanceof sprfpe) {
         return (sprfpe)object;
      }

      if (object instanceof byte[]) {
         try {
            return new sprfpe(((sprgme)spr_u25D1__u2019_/* $VF was: spr◑’ */((byte[])object)).spr_u222D__u21C6_/* $VF was: spr∭⇆ */());
         } catch (Exception exception) {
            throw new IllegalArgumentException(
               new StringBuilder().insert(0, sprstq.spr_u2156__u201C_/* $VF was: spr⅖“ */("=#;\"<$6*x(*?7?x$6m?(,\u00046>,,6.=wx")).append(exception.toString()).toString()
            );
         }
      } else {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprnoq.spr_u2156__u201C_/* $VF was: spr⅖“ */(")I,@'D,\u0005/G*@#Q`L.\u0005'@4l.V4D.F%\u001f`"))
               .append(object.getClass().getName())
               .toString()
         );
      }
   }

   @Override
   public String toString() {
      return this.spr_u2327_/* $VF was: spr⌧ */();
   }

   public sprfpe(byte[] abyte) {
      this.spr_u2031_ = abyte;
   }

   @Override
   public int hashCode() {
      return sprzra.spr_u06E9__u2021_/* $VF was: spr۩‡ */(this.spr_u2031_);
   }

   public sprfpe(String s) {
      this(sprywa.spr_u2026__u2021_/* $VF was: spr…‡ */(s));
   }

   @Override
   public boolean spr_u2502__u2021_/* $VF was: spr│‡ */(sprvva sprvva) {
      return !(sprvva instanceof sprfpe) ? false : sprzra.spr_u2520__u201D_/* $VF was: spr┠” */(this.spr_u2031_, ((sprfpe)sprvva).spr_u2031_);
   }

   public static sprfpe spr_u2516__u201C_/* $VF was: spr┖“ */(spryte spryte, boolean i) {
      sprvva sprvva = spryte.spr_u2514__u2022_/* $VF was: spr└• */();
      return !i && !(sprvva instanceof sprgme) && !(sprvva instanceof sprfpe)
         ? new sprfpe(sprxue.spr_u2531__u201C_/* $VF was: spr┱“ */(sprvva).spr_u222D__u21C6_/* $VF was: spr∭⇆ */())
         : spr_u2531__u201C_/* $VF was: spr┱“ */(sprvva);
   }

   @Override
   public void spr_u2588__u201D_/* $VF was: spr█” */(sprope sprope) throws IOException {
      sprope.spr_u2506__u222B_/* $VF was: spr┆∫ */(20, this.spr_u2031_);
   }
}
