package com.spire.presentation.packages;

import com.spire.presentation.SaveToPdfOption;
import java.io.IOException;

public class sprxte extends sprvva implements sprx {
   private byte[] spr_u2031_;

   @Override
   public void spr_u2588__u201D_/* $VF was: spr█” */(sprope sprope) throws IOException {
      sprope.spr_u2506__u222B_/* $VF was: spr┆∫ */(12, this.spr_u2031_);
   }

   public static sprxte spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object == null || object instanceof sprxte) {
         return (sprxte)object;
      }

      if (object instanceof byte[]) {
         try {
            return (sprxte)spr_u25D1__u2019_/* $VF was: spr◑’ */((byte[])object);
         } catch (Exception exception) {
            throw new IllegalArgumentException(
               new StringBuilder()
                  .insert(0, sprkkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("&B C'E-KcI1^,^cE-\f$I7e-_7M-O&\u0016c"))
                  .append(exception.toString())
                  .toString()
            );
         }
      } else {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(
                  0,
                  SaveToPdfOption.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007)\u0002 \t$\u0002e\u0001'\u0004 \r1N,\u0000e\t \u001a\f\u00006\u001a$\u0000&\u000b\u007fN")
               )
               .append(object.getClass().getName())
               .toString()
         );
      }
   }

   @Override
   public String toString() {
      return this.spr_u2327_/* $VF was: spr⌧ */();
   }

   @Override
   public String spr_u2327_/* $VF was: spr⌧ */() {
      return sprywa.spr_u2102__u201D_/* $VF was: sprℂ” */(this.spr_u2031_);
   }

   @Override
   public int spr_u201D__u2021_/* $VF was: spr”‡ */() throws IOException {
      return 1 + sprcme.spr_u252C__u222B_/* $VF was: spr┬∫ */(this.spr_u2031_.length) + this.spr_u2031_.length;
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
   public boolean spr_u2502__u2021_/* $VF was: spr│‡ */(sprvva sprvva) {
      if (!(sprvva instanceof sprxte)) {
         return false;
      }

      sprxte sprxte = (sprxte)sprvva;
      return sprzra.spr_u2520__u201D_/* $VF was: spr┠” */(this.spr_u2031_, sprxte.spr_u2031_);
   }

   public static sprxte spr_u2516__u201C_/* $VF was: spr┖“ */(spryte spryte, boolean i) {
      sprvva sprvva = spryte.spr_u2514__u2022_/* $VF was: spr└• */();
      return !i && !(sprvva instanceof sprxte)
         ? new sprxte(sprxue.spr_u2531__u201C_/* $VF was: spr┱“ */(sprvva).spr_u222D__u21C6_/* $VF was: spr∭⇆ */())
         : spr_u2531__u201C_/* $VF was: spr┱“ */(sprvva);
   }

   public sprxte(String s) {
      this.spr_u2031_ = sprywa.spr_u2026__u2021_/* $VF was: spr…‡ */(s);
   }

   public sprxte(byte[] abyte) {
      this.spr_u2031_ = abyte;
   }
}
