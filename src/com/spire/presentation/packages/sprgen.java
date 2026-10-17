package com.spire.presentation.packages;


import com.spire.presentation.packages.sprco;
import com.spire.presentation.packages.sprkoe;
import com.spire.presentation.packages.sprnvm;
import com.spire.presentation.packages.sproen;
import com.spire.presentation.packages.sproze;
import com.spire.presentation.packages.sprqbn;
import com.spire.presentation.packages.sprwgn;
import com.spire.presentation.packages.sprxgf;
import com.spire.presentation.packages.sprxro;
import com.spire.presentation.packages.sprzwm;
import com.spire.presentation.SaveToPdfOption;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.SimpleTimeZone;

public class sprgen extends sprxgf {
   public static final sprqbn spr_u201D_ = new sprzwm(sprgen.class, 23);
   public final byte[] spr_u2031_;

   public static sprgen spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm sprnvm, boolean i) {
      return (sprgen)spr_u201D_.spr_u253E__u2502_/* $VF was: spr┾│ */(sprnvm, (boolean)i);
   }

   public static sprgen spr_u2557__u222D_/* $VF was: spr╗∭ */(byte[] abyte) {
      return new sprgen(abyte);
   }

   public sprgen(Date date) {
      SimpleDateFormat simpledateformat = new SimpleDateFormat(sprxro.spr_u2156__u201C_/* $VF was: spr⅖“ */("`\fT8}\u0011Q=t\u0018j\u0006>/>"), sprwgn.spr_u2031_);
      simpledateformat.setTimeZone(new SimpleTimeZone(0, SaveToPdfOption.spr_u2156__u201C_/* $VF was: spr⅖“ */("4")));
      this.spr_u2031_ = sprkoe.spr_u215D__u201D_/* $VF was: spr⅝” */(simpledateformat.format(date));
   }

   public Date spr_u2557__u2031_/* $VF was: spr╗‱ */() throws ParseException {
      return new SimpleDateFormat(sprxro.spr_u2156__u201C_/* $VF was: spr⅖“ */("`\fT8}\u0011Q=t\u0018j\u0006c"), sprwgn.spr_u2031_).parse(this.spr_u215E__u21A0_/* $VF was: spr⅞↠ */());
   }

   @Override
   public String toString() {
      return sprkoe.spr_u25D1__u2019_/* $VF was: spr◑’ */(this.spr_u2031_);
   }

   public String spr_u3181__u21C6_/* $VF was: sprㆁ⇆ */() {
      String s;
      return (s = this.spr_u215E__u21A0_/* $VF was: spr⅞↠ */()).charAt(0) < '5'
         ? new StringBuilder().insert(0, SaveToPdfOption.spr_u2156__u201C_/* $VF was: spr⅖“ */("w^")).append(s).toString()
         : new StringBuilder().insert(0, sprxro.spr_u2156__u201C_/* $VF was: spr⅖“ */("D ")).append(s).toString();
   }

   public sprgen(String s) {
      this.spr_u2031_ = sprkoe.spr_u215D__u201D_/* $VF was: spr⅝” */(s);

      try {
         this.spr_u2557__u2031_/* $VF was: spr╗‱ */();
      } catch (ParseException parseexception) {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, SaveToPdfOption.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007+\u0018$\u0002,\ne\n$\u001a N6\u001a7\u0007+\t\u007fN"))
               .append(parseexception.getMessage())
               .toString()
         );
      }
   }

   @Override
   public void spr_u25A2__u222D_/* $VF was: spr▢∭ */(sproen sproen, boolean i) throws IOException {
      sproen.spr_u2510__u2502_/* $VF was: spr┐│ */((boolean)i, 23, this.spr_u2031_);
   }

   public String spr_u215E__u21A0_/* $VF was: spr⅞↠ */() {
      String s;
      if ((s = sprkoe.spr_u25D1__u2019_/* $VF was: spr◑’ */(this.spr_u2031_)).indexOf(45) < 0 && s.indexOf(43) < 0) {
         return s.length() == 11
            ? new StringBuilder().insert(0, s.substring(0, 10)).append(sprxro.spr_u2156__u201C_/* $VF was: spr⅖“ */(")E^8M^)E#E)")).toString()
            : new StringBuilder().insert(0, s.substring(0, 12)).append(SaveToPdfOption.spr_u2156__u201C_/* $VF was: spr⅖“ */(")\b:n^uTu^")).toString();
      }

      int i;
      if ((i = s.indexOf(45)) < 0) {
         i = s.indexOf(43);
      }

      String s1 = s;
      if (i == s.length() - 3) {
         s1 = new StringBuilder().insert(0, s1).append(sprxro.spr_u2156__u201C_/* $VF was: spr⅖“ */("E)")).toString();
      }

      return i == 10
         ? new StringBuilder()
            .insert(0, s1.substring(0, 10))
            .append(SaveToPdfOption.spr_u2156__u201C_/* $VF was: spr⅖“ */("^u)\b:"))
            .append(s1.substring(10, 13))
            .append(":")
            .append(s1.substring(13, 15))
            .toString()
         : new StringBuilder()
            .insert(0, s1.substring(0, 12))
            .append(sprxro.spr_u2156__u201C_/* $VF was: spr⅖“ */("^8M"))
            .append(s1.substring(12, 15))
            .append(":")
            .append(s1.substring(15, 17))
            .toString();
   }

   @Override
   public final boolean spr_u25CD__u222D_/* $VF was: spr◍∭ */() {
      return false;
   }

   @Override
   public boolean spr_u2528__u222D_/* $VF was: spr┨∭ */(sprxgf sprxgf) {
      return !(sprxgf instanceof sprgen) ? false : sproze.spr_u2520__u201D_/* $VF was: spr┠” */(this.spr_u2031_, ((sprgen)sprxgf).spr_u2031_);
   }

   @Override
   public int hashCode() {
      return sproze.spr_u06E9__u2021_/* $VF was: spr۩‡ */(this.spr_u2031_);
   }

   public static sprgen spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object != null && !(object instanceof sprgen)) {
         sprxgf sprxgf;
         if (object instanceof sprco && (sprxgf = ((sprco)object).spr_u201C_/* $VF was: spr“ */()) instanceof sprgen) {
            return (sprgen)sprxgf;
         }

         if (object instanceof byte[]) {
            try {
               return (sprgen)spr_u201D_.spr_u25D1__u2019_/* $VF was: spr◑’ */((byte[])object);
            } catch (Exception exception) {
               throw new IllegalArgumentException(
                  new StringBuilder()
                     .insert(
                        0,
                        SaveToPdfOption.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000b+\r*\n,\u0000\"N \u001c7\u00017N,\u0000e\t \u001a\f\u00006\u001a$\u0000&\u000b\u007fN")
                     )
                     .append(exception.toString())
                     .toString()
               );
            }
         } else {
            throw new IllegalArgumentException(
               new StringBuilder()
                  .insert(0, sprxro.spr_u2156__u201C_/* $VF was: spr⅖“ */("p\u0019u\u0010~\u0014uUv\u0017s\u0010z\u00019\u001cwU~\u0010m<w\u0006m\u0014w\u0016|O9"))
                  .append(object.getClass().getName())
                  .toString()
            );
         }
      } else {
         return (sprgen)object;
      }
   }

   public sprgen(Date date, Locale locale) {
      SimpleDateFormat simpledateformat = new SimpleDateFormat(SaveToPdfOption.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017<#\b\n!&\r\u0003(\u001d6I\u001fI"), locale);
      simpledateformat.setTimeZone(new SimpleTimeZone(0, sprxro.spr_u2156__u201C_/* $VF was: spr⅖“ */("C")));
      this.spr_u2031_ = sprkoe.spr_u215D__u201D_/* $VF was: spr⅝” */(simpledateformat.format(date));
   }

   public Date spr_u25CD__u222B_/* $VF was: spr◍∫ */() throws ParseException {
      SimpleDateFormat simpledateformat = new SimpleDateFormat(
         SaveToPdfOption.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017<\u0017<#\b\n!&\r\u0003(\u001d6\u0014"), sprwgn.spr_u2031_
      );
      simpledateformat.setTimeZone(new SimpleTimeZone(0, sprxro.spr_u2156__u201C_/* $VF was: spr⅖“ */("C")));
      return simpledateformat.parse(this.spr_u3181__u21C6_/* $VF was: sprㆁ⇆ */());
   }

   public sprgen(byte[] abyte) {
      if (abyte.length < 2) {
         throw new IllegalArgumentException(
            SaveToPdfOption.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010:\u0006:,\u0003 N6\u001a7\u0007+\te\u001a*\u0001e\u001d-\u00017\u001a")
         );
      } else {
         this.spr_u2031_ = abyte;
         if (!this.spr_u25CF__u2502_/* $VF was: spr●│ */(0) || !this.spr_u25CF__u2502_/* $VF was: spr●│ */(1)) {
            throw new IllegalArgumentException(
               sprxro.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "\u001cu\u0019|\u0012x\u00199\u0016q\u0014k\u0014z\u0001|\u0007jUp\u001b9 M6M\u001ct\u00109\u0006m\u0007p\u001b~"
               )
            );
         }
      }
   }

   @Override
   public int spr_u2578__u222E_/* $VF was: spr╸∮ */(boolean i) {
      return sproen.spr_u25A4__u2502_/* $VF was: spr▤│ */((boolean)i, this.spr_u2031_.length);
   }

   private /* synthetic */ boolean spr_u25CF__u2502_(int arg0) {
        return this.spr_u2031_.length > arg0 && this.spr_u2031_[arg0] >= 48 && this.spr_u2031_[arg0] <= 57;
    }
}
