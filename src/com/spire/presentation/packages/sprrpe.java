package com.spire.presentation.packages;

import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.SimpleTimeZone;
import java.util.TimeZone;

public class sprrpe extends sprvva {
   private byte[] spr_u2031_;

   public static sprrpe spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object == null || object instanceof sprrpe) {
         return (sprrpe)object;
      }

      if (object instanceof byte[]) {
         try {
            return (sprrpe)spr_u25D1__u2019_/* $VF was: spr◑’ */((byte[])object);
         } catch (Exception exception) {
            throw new IllegalArgumentException(
               new StringBuilder()
                  .insert(0, sprjsg.spr_u2156__u201C_/* $VF was: spr⅖“ */("4J2K5M?CqA#V>VqM?\u00046A%m?W%E?G4\u001eq"))
                  .append(exception.toString())
                  .toString()
            );
         }
      } else {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprtxca.spr_u2156__u201C_/* $VF was: spr⅖“ */(".z+s w+6(t-s$bg\u007f)6 s3_)e3w)u\",g"))
               .append(object.getClass().getName())
               .toString()
         );
      }
   }

   public String spr_u2533__u222B_/* $VF was: spr┳∫ */() {
      return sprywa.spr_u25D1__u2019_/* $VF was: spr◑’ */(this.spr_u2031_);
   }

   @Override
   public boolean spr_u2502__u2021_/* $VF was: spr│‡ */(sprvva sprvva) {
      return !(sprvva instanceof sprrpe) ? false : sprzra.spr_u2520__u201D_/* $VF was: spr┠” */(this.spr_u2031_, ((sprrpe)sprvva).spr_u2031_);
   }

   public sprrpe(Date date, Locale locale) {
      SimpleDateFormat simpledateformat = new SimpleDateFormat(sprjsg.spr_u2156__u201C_/* $VF was: spr⅖“ */("(](]\u001ci5@\u0019l<I\"Wv~v"), locale);
      simpledateformat.setTimeZone(new SimpleTimeZone(0, sprtxca.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001d")));
      this.spr_u2031_ = sprywa.spr_u215D__u201D_/* $VF was: spr⅝” */(simpledateformat.format(date));
   }

   public sprrpe(String s) {
      this.spr_u2031_ = sprywa.spr_u215D__u201D_/* $VF was: spr⅝” */(s);

      try {
         this.spr_u2557__u2031_/* $VF was: spr╗‱ */();
      } catch (ParseException parseexception) {
         throw new IllegalArgumentException(
            new StringBuilder().insert(0, sprjsg.spr_u2156__u201C_/* $VF was: spr⅖“ */("8J'E=M5\u00045E%AqW%V8J6\u001eq")).append(parseexception.getMessage()).toString()
         );
      }
   }

   @Override
   public int hashCode() {
      return sprzra.spr_u06E9__u2021_/* $VF was: spr۩‡ */(this.spr_u2031_);
   }

   public Date spr_u2557__u2031_/* $VF was: spr╗‱ */() throws ParseException {
      int k;
      SimpleDateFormat simpledateformat;
      String s;
      String s1;
      sprrpe sprrpe;
      if ((s1 = s = sprywa.spr_u25D1__u2019_/* $VF was: spr◑’ */(this.spr_u2031_)).endsWith(sprtxca.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001d"))) {
         (this.spr_u2540__u222B_/* $VF was: spr╀∫ */()
               ? (simpledateformat = new SimpleDateFormat(sprjsg.spr_u2156__u201C_/* $VF was: spr⅖“ */("(](]\u001ci5@\u0019l<I\"W\u007fw\u0002wv~v")))
               : (simpledateformat = new SimpleDateFormat(sprtxca.spr_u2156__u201C_/* $VF was: spr⅖“ */(">o>o\n[#r\u000f^*{4e`L`"))))
            .setTimeZone(new SimpleTimeZone(0, sprjsg.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000b")));
         sprrpe = this;
      } else if (s.indexOf(45) <= 0 && s.indexOf(43) <= 0) {
         boolean flag1 = this.spr_u2540__u222B_/* $VF was: spr╀∫ */();
         SimpleDateFormat simpledateformat1 = new SimpleDateFormat();
         if (flag1) {
            simpledateformat1 = new SimpleDateFormat(sprjsg.spr_u2156__u201C_/* $VF was: spr⅖“ */("](](i\u001c@5l\u0019I<W\"\n\u0002w\u0002"));
            simpledateformat = simpledateformat1;
         } else {
            simpledateformat1 = new SimpleDateFormat(sprtxca.spr_u2156__u201C_/* $VF was: spr⅖“ */("o>o>[\nr#^\u000f{*e4"));
            simpledateformat = simpledateformat1;
         }

         simpledateformat1.setTimeZone(new SimpleTimeZone(0, TimeZone.getDefault().getID()));
         sprrpe = this;
      } else {
         s1 = this.spr_u215E__u21A0_/* $VF was: spr⅞↠ */();
         boolean flag = this.spr_u2540__u222B_/* $VF was: spr╀∫ */();
         SimpleDateFormat simpledateformat2 = new SimpleDateFormat();
         if (flag) {
            simpledateformat2 = new SimpleDateFormat(sprtxca.spr_u2156__u201C_/* $VF was: spr⅖“ */(">o>o\n[#r\u000f^*{4eiE\u0014E="));
            simpledateformat = simpledateformat2;
         } else {
            simpledateformat2 = new SimpleDateFormat(sprjsg.spr_u2156__u201C_/* $VF was: spr⅖“ */("(](]\u001ci5@\u0019l<I\"W+"));
            simpledateformat = simpledateformat2;
         }

         simpledateformat2.setTimeZone(new SimpleTimeZone(0, sprtxca.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001d")));
         sprrpe = this;
      }

      if (sprrpe.spr_u2540__u222B_/* $VF was: spr╀∫ */()) {
         String s2 = s1.substring(14);

         int i;
         label58: {
            for (int j = i = 1; j < s2.length(); j = ++i) {
               char c0 = s2.charAt(i);
               if ('0' > c0) {
                  break;
               }

               if (c0 > '9') {
                  k = i;
                  break label58;
               }
            }

            k = i;
         }

         if (k - 1 > 3) {
            s2 = new StringBuilder().insert(0, s2.substring(0, 4)).append(s2.substring(i)).toString();
            s1 = new StringBuilder().insert(0, s1.substring(0, 14)).append(s2).toString();
            return simpledateformat.parse(s1);
         }

         if (i - 1 == 1) {
            s2 = new StringBuilder().insert(0, s2.substring(0, i)).append(sprjsg.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014a")).append(s2.substring(i)).toString();
            s1 = new StringBuilder().insert(0, s1.substring(0, 14)).append(s2).toString();
            return simpledateformat.parse(s1);
         }

         if (i - 1 == 2) {
            s2 = new StringBuilder().insert(0, s2.substring(0, i)).append("0").append(s2.substring(i)).toString();
            s1 = new StringBuilder().insert(0, s1.substring(0, 14)).append(s2).toString();
         }
      }

      return simpledateformat.parse(s1);
   }

   @Override
   public boolean spr_u252F__u201D_/* $VF was: spr┯” */() {
      return false;
   }

   @Override
   public void spr_u2588__u201D_/* $VF was: spr█” */(sprope sprope) throws IOException {
      sprope.spr_u2506__u222B_/* $VF was: spr┆∫ */(24, this.spr_u2031_);
   }

   public java.lang.String spr_u215E__u21A0_() {
      byte[] recoveredValue0 = ((com.spire.presentation.packages.sprrpe)(this)).spr_u2031_;
      java.lang.String recoveredValue1 = com.spire.presentation.packages.sprywa.spr_u25D1__u2019_((byte[])(recoveredValue0));
      java.lang.String recoveredValue2 = recoveredValue1;
      int recoveredValue3 = ((java.lang.String)(recoveredValue1)).length();
      int recoveredValue4 = (recoveredValue3 - 1);
      char recoveredValue5 = ((java.lang.String)(recoveredValue1)).charAt((int)(recoveredValue4));
      if (!(recoveredValue5 != 90)) {
         java.lang.StringBuilder recoveredValue7 = new java.lang.StringBuilder();
         int recoveredValue8 = ((java.lang.String)(recoveredValue2)).length();
         int recoveredValue9 = (recoveredValue8 - 1);
         java.lang.String recoveredValue10 = ((java.lang.String)(recoveredValue2)).substring((int)(0), (int)(recoveredValue9));
         java.lang.StringBuilder recoveredValue11 = ((java.lang.StringBuilder)(recoveredValue7)).insert((int)(0), (java.lang.String)(recoveredValue10));
         java.lang.String recoveredValue12 = "\u0000[\u0013=w&}&w";
         java.lang.String recoveredValue13 = com.spire.presentation.packages.sprtxca.spr_u2156__u201C_((java.lang.String)(recoveredValue12));
         java.lang.StringBuilder recoveredValue14 = ((java.lang.StringBuilder)(recoveredValue11)).append((java.lang.String)(recoveredValue13));
         java.lang.String recoveredValue15 = ((java.lang.StringBuilder)(recoveredValue14)).toString();
         return (java.lang.String)(recoveredValue15);
      }
      int recoveredValue16 = ((java.lang.String)(recoveredValue2)).length();
      int recoveredValue17 = (recoveredValue16 - 5);
      int recoveredValue18 = recoveredValue17;
      char recoveredValue19 = ((java.lang.String)(recoveredValue2)).charAt((int)(recoveredValue17));
      char recoveredValue20 = recoveredValue19;
      if (recoveredValue19 == 45) {
         java.lang.StringBuilder recoveredValue22 = new java.lang.StringBuilder();
         java.lang.String recoveredValue23 = ((java.lang.String)(recoveredValue2)).substring((int)(0), (int)(recoveredValue18));
         java.lang.StringBuilder recoveredValue24 = ((java.lang.StringBuilder)(recoveredValue22)).insert((int)(0), (java.lang.String)(recoveredValue23));
         java.lang.String recoveredValue25 = "\u0016i\u0005";
         java.lang.String recoveredValue26 = com.spire.presentation.packages.sprjsg.spr_u2156__u201C_((java.lang.String)(recoveredValue25));
         java.lang.StringBuilder recoveredValue27 = ((java.lang.StringBuilder)(recoveredValue24)).append((java.lang.String)(recoveredValue26));
         int recoveredValue28 = (recoveredValue18 + 3);
         java.lang.String recoveredValue29 = ((java.lang.String)(recoveredValue2)).substring((int)(recoveredValue18), (int)(recoveredValue28));
         java.lang.StringBuilder recoveredValue30 = ((java.lang.StringBuilder)(recoveredValue27)).append((java.lang.String)(recoveredValue29));
         java.lang.String recoveredValue31 = ":";
         java.lang.StringBuilder recoveredValue32 = ((java.lang.StringBuilder)(recoveredValue30)).append((java.lang.String)(recoveredValue31));
         int recoveredValue33 = (recoveredValue18 + 3);
         java.lang.String recoveredValue34 = ((java.lang.String)(recoveredValue2)).substring((int)(recoveredValue33));
         java.lang.StringBuilder recoveredValue35 = ((java.lang.StringBuilder)(recoveredValue32)).append((java.lang.String)(recoveredValue34));
         java.lang.String recoveredValue36 = ((java.lang.StringBuilder)(recoveredValue35)).toString();
         return (java.lang.String)(recoveredValue36);
      } else {
         if (!(recoveredValue20 != 43)) {
            java.lang.StringBuilder recoveredValue38 = new java.lang.StringBuilder();
            java.lang.String recoveredValue39 = ((java.lang.String)(recoveredValue2)).substring((int)(0), (int)(recoveredValue18));
            java.lang.StringBuilder recoveredValue40 = ((java.lang.StringBuilder)(recoveredValue38)).insert((int)(0), (java.lang.String)(recoveredValue39));
            java.lang.String recoveredValue41 = "\u0016i\u0005";
            java.lang.String recoveredValue42 = com.spire.presentation.packages.sprjsg.spr_u2156__u201C_((java.lang.String)(recoveredValue41));
            java.lang.StringBuilder recoveredValue43 = ((java.lang.StringBuilder)(recoveredValue40)).append((java.lang.String)(recoveredValue42));
            int recoveredValue44 = (recoveredValue18 + 3);
            java.lang.String recoveredValue45 = ((java.lang.String)(recoveredValue2)).substring((int)(recoveredValue18), (int)(recoveredValue44));
            java.lang.StringBuilder recoveredValue46 = ((java.lang.StringBuilder)(recoveredValue43)).append((java.lang.String)(recoveredValue45));
            java.lang.String recoveredValue47 = ":";
            java.lang.StringBuilder recoveredValue48 = ((java.lang.StringBuilder)(recoveredValue46)).append((java.lang.String)(recoveredValue47));
            int recoveredValue49 = (recoveredValue18 + 3);
            java.lang.String recoveredValue50 = ((java.lang.String)(recoveredValue2)).substring((int)(recoveredValue49));
            java.lang.StringBuilder recoveredValue51 = ((java.lang.StringBuilder)(recoveredValue48)).append((java.lang.String)(recoveredValue50));
            java.lang.String recoveredValue52 = ((java.lang.StringBuilder)(recoveredValue51)).toString();
            return (java.lang.String)(recoveredValue52);
         }
         int recoveredValue53 = ((java.lang.String)(recoveredValue2)).length();
         int recoveredValue54 = (recoveredValue53 - 3);
         int recoveredValue55 = recoveredValue54;
         char recoveredValue56 = ((java.lang.String)(recoveredValue2)).charAt((int)(recoveredValue54));
         char recoveredValue57 = recoveredValue56;
         if (recoveredValue56 == 45) {
            java.lang.StringBuilder recoveredValue59 = new java.lang.StringBuilder();
            java.lang.String recoveredValue60 = ((java.lang.String)(recoveredValue2)).substring((int)(0), (int)(recoveredValue55));
            java.lang.StringBuilder recoveredValue61 = ((java.lang.StringBuilder)(recoveredValue59)).insert((int)(0), (java.lang.String)(recoveredValue60));
            java.lang.String recoveredValue62 = "\u0000[\u0013";
            java.lang.String recoveredValue63 = com.spire.presentation.packages.sprtxca.spr_u2156__u201C_((java.lang.String)(recoveredValue62));
            java.lang.StringBuilder recoveredValue64 = ((java.lang.StringBuilder)(recoveredValue61)).append((java.lang.String)(recoveredValue63));
            java.lang.String recoveredValue65 = ((java.lang.String)(recoveredValue2)).substring((int)(recoveredValue55));
            java.lang.StringBuilder recoveredValue66 = ((java.lang.StringBuilder)(recoveredValue64)).append((java.lang.String)(recoveredValue65));
            java.lang.String recoveredValue67 = "k\u0014a";
            java.lang.String recoveredValue68 = com.spire.presentation.packages.sprjsg.spr_u2156__u201C_((java.lang.String)(recoveredValue67));
            java.lang.StringBuilder recoveredValue69 = ((java.lang.StringBuilder)(recoveredValue66)).append((java.lang.String)(recoveredValue68));
            java.lang.String recoveredValue70 = ((java.lang.StringBuilder)(recoveredValue69)).toString();
            return (java.lang.String)(recoveredValue70);
         } else {
            if (!(recoveredValue57 != 43)) {
               java.lang.StringBuilder recoveredValue72 = new java.lang.StringBuilder();
               java.lang.String recoveredValue73 = ((java.lang.String)(recoveredValue2)).substring((int)(0), (int)(recoveredValue55));
               java.lang.StringBuilder recoveredValue74 = ((java.lang.StringBuilder)(recoveredValue72)).insert((int)(0), (java.lang.String)(recoveredValue73));
               java.lang.String recoveredValue75 = "\u0000[\u0013";
               java.lang.String recoveredValue76 = com.spire.presentation.packages.sprtxca.spr_u2156__u201C_((java.lang.String)(recoveredValue75));
               java.lang.StringBuilder recoveredValue77 = ((java.lang.StringBuilder)(recoveredValue74)).append((java.lang.String)(recoveredValue76));
               java.lang.String recoveredValue78 = ((java.lang.String)(recoveredValue2)).substring((int)(recoveredValue55));
               java.lang.StringBuilder recoveredValue79 = ((java.lang.StringBuilder)(recoveredValue77)).append((java.lang.String)(recoveredValue78));
               java.lang.String recoveredValue80 = "k\u0014a";
               java.lang.String recoveredValue81 = com.spire.presentation.packages.sprjsg.spr_u2156__u201C_((java.lang.String)(recoveredValue80));
               java.lang.StringBuilder recoveredValue82 = ((java.lang.StringBuilder)(recoveredValue79)).append((java.lang.String)(recoveredValue81));
               java.lang.String recoveredValue83 = ((java.lang.StringBuilder)(recoveredValue82)).toString();
               return (java.lang.String)(recoveredValue83);
            }
            java.lang.StringBuilder recoveredValue85 = new java.lang.StringBuilder();
            java.lang.StringBuilder recoveredValue86 = ((java.lang.StringBuilder)(recoveredValue85)).insert((int)(0), (java.lang.String)(recoveredValue2));
            java.lang.String recoveredValue87 = this.spr_u2590__u222B_();
            java.lang.StringBuilder recoveredValue88 = ((java.lang.StringBuilder)(recoveredValue86)).append((java.lang.String)(recoveredValue87));
            java.lang.String recoveredValue89 = ((java.lang.StringBuilder)(recoveredValue88)).toString();
            return (java.lang.String)(recoveredValue89);
         }
      }
   }

   @Override
   public int spr_u201D__u2021_/* $VF was: spr”‡ */() {
      int i = this.spr_u2031_.length;
      return 1 + sprcme.spr_u252C__u222B_/* $VF was: spr┬∫ */(i) + i;
   }

   public static sprrpe spr_u2516__u201C_/* $VF was: spr┖“ */(spryte spryte, boolean i) {
      sprvva sprvva = spryte.spr_u2514__u2022_/* $VF was: spr└• */();
      return !i && !(sprvva instanceof sprrpe) ? new sprrpe(((sprxue)sprvva).spr_u222D__u21C6_/* $VF was: spr∭⇆ */()) : spr_u2531__u201C_/* $VF was: spr┱“ */(sprvva);
   }

   public sprrpe(Date date) {
      SimpleDateFormat simpledateformat = new SimpleDateFormat(sprtxca.spr_u2156__u201C_/* $VF was: spr⅖“ */(">o>o\n[#r\u000f^*{4e`L`"));
      simpledateformat.setTimeZone(new SimpleTimeZone(0, sprjsg.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000b")));
      this.spr_u2031_ = sprywa.spr_u215D__u201D_/* $VF was: spr⅝” */(simpledateformat.format(date));
   }

   public sprrpe(byte[] abyte) {
      this.spr_u2031_ = abyte;
   }

   private boolean spr_u2540__u222B_() {
      int var1;
      for(int var10000 = var1 = 0; var10000 != this.spr_u2031_.length; var10000 = var1) {
         if (this.spr_u2031_[var1] == 46 && var1 == 14) {
            return true;
         }

         ++var1;
      }

      return false;
   }

   private java.lang.String spr_u2590__u222B_() {
      java.lang.String recoveredValue0 = "+";
      java.lang.String recoveredValue1 = recoveredValue0;
      java.util.TimeZone recoveredValue2 = java.util.TimeZone.getDefault();
      java.util.TimeZone recoveredValue3 = recoveredValue2;
      int recoveredValue4 = ((java.util.TimeZone)(recoveredValue2)).getRawOffset();
      int recoveredValue5 = recoveredValue4;
      java.lang.String recoveredValue13;
      int recoveredValue14;
      joinrecoveredValue6: {
if (recoveredValue4 >= 0) {
         recoveredValue13 = (java.lang.String)(recoveredValue1);
recoveredValue14 = (int)(recoveredValue5);
         break joinrecoveredValue6;
      } else {
         java.lang.String recoveredValue8 = "-";
         java.lang.String recoveredValue9 = recoveredValue8;
         int recoveredValue10 = -(recoveredValue5);
         int recoveredValue11 = recoveredValue10;
         recoveredValue13 = (java.lang.String)(recoveredValue9);
recoveredValue14 = (int)(recoveredValue11);
         break joinrecoveredValue6;
      }
      }
      int recoveredValue15 = (recoveredValue14 / 3600000);
      int recoveredValue16 = recoveredValue15;
      int recoveredValue17 = (recoveredValue16 * 60);
      int recoveredValue18 = (recoveredValue17 * 60);
      int recoveredValue19 = (recoveredValue18 * 1000);
      int recoveredValue20 = (recoveredValue14 - recoveredValue19);
      int recoveredValue21 = (recoveredValue20 / 60000);
      int recoveredValue22 = recoveredValue21;
      int recoveredValue23 = (int)(recoveredValue16);
      int recoveredValue43;
      int recoveredValue44;
      tryExitrecoveredValue24: {
tryExitrecoveredValue25: {
try {
         boolean recoveredValue26 = ((java.util.TimeZone)(recoveredValue3)).useDaylightTime();
         if ((recoveredValue26 ? 1 : 0) == 0) {
            recoveredValue44 = (int)(recoveredValue16);
            break tryExitrecoveredValue25;
         } else {
            java.util.Date recoveredValue28 = ((com.spire.presentation.packages.sprrpe)(this)).spr_u2557__u2031_();
            boolean recoveredValue29 = ((java.util.TimeZone)(recoveredValue3)).inDaylightTime((java.util.Date)(recoveredValue28));
            if ((recoveredValue29 ? 1 : 0) == 0) {
               recoveredValue44 = (int)(recoveredValue16);
               break tryExitrecoveredValue25;
            } else {
               java.lang.String recoveredValue31 = "+";
               boolean recoveredValue32 = ((java.lang.String)(recoveredValue13)).equals((java.lang.Object)(recoveredValue31));
               int recoveredValue36;
               joinrecoveredValue33: {
         if ((recoveredValue32 ? 1 : 0) == 0) {
                  recoveredValue36 = (int)(-1);
                  break joinrecoveredValue33;
               } else {
                  recoveredValue36 = (int)(1);
                  break joinrecoveredValue33;
               }
               }
               int recoveredValue37 = (recoveredValue16 + recoveredValue36);
               int recoveredValue38 = recoveredValue37;
               recoveredValue23 = (int)(recoveredValue38);
               recoveredValue43 = (int)(recoveredValue38);
               break tryExitrecoveredValue24;
            }
         }
      } catch (java.text.ParseException recoveredValue40) {
         int recoveredValue41 = recoveredValue23;
         recoveredValue44 = (int)(recoveredValue41);
         break tryExitrecoveredValue25;
      }
      }
      java.lang.StringBuilder recoveredValue46 = new java.lang.StringBuilder();
      java.lang.String recoveredValue47 = "\u0000[\u0013";
      java.lang.String recoveredValue48 = com.spire.presentation.packages.sprtxca.spr_u2156__u201C_((java.lang.String)(recoveredValue47));
      java.lang.StringBuilder recoveredValue49 = ((java.lang.StringBuilder)(recoveredValue46)).insert((int)(0), (java.lang.String)(recoveredValue48));
      java.lang.StringBuilder recoveredValue50 = ((java.lang.StringBuilder)(recoveredValue49)).append((java.lang.String)(recoveredValue13));
      java.lang.String recoveredValue51 = this.spr_u257D__u222B_((int)(recoveredValue44));
      java.lang.StringBuilder recoveredValue52 = ((java.lang.StringBuilder)(recoveredValue50)).append((java.lang.String)(recoveredValue51));
      java.lang.String recoveredValue53 = ":";
      java.lang.StringBuilder recoveredValue54 = ((java.lang.StringBuilder)(recoveredValue52)).append((java.lang.String)(recoveredValue53));
      java.lang.String recoveredValue55 = this.spr_u257D__u222B_((int)(recoveredValue22));
      java.lang.StringBuilder recoveredValue56 = ((java.lang.StringBuilder)(recoveredValue54)).append((java.lang.String)(recoveredValue55));
      java.lang.String recoveredValue57 = ((java.lang.StringBuilder)(recoveredValue56)).toString();
      return (java.lang.String)(recoveredValue57);

      }
      java.lang.StringBuilder recoveredValue59 = new java.lang.StringBuilder();
      java.lang.String recoveredValue60 = "\u0000[\u0013";
      java.lang.String recoveredValue61 = com.spire.presentation.packages.sprtxca.spr_u2156__u201C_((java.lang.String)(recoveredValue60));
      java.lang.StringBuilder recoveredValue62 = ((java.lang.StringBuilder)(recoveredValue59)).insert((int)(0), (java.lang.String)(recoveredValue61));
      java.lang.StringBuilder recoveredValue63 = ((java.lang.StringBuilder)(recoveredValue62)).append((java.lang.String)(recoveredValue13));
      java.lang.String recoveredValue64 = this.spr_u257D__u222B_((int)(recoveredValue43));
      java.lang.StringBuilder recoveredValue65 = ((java.lang.StringBuilder)(recoveredValue63)).append((java.lang.String)(recoveredValue64));
      java.lang.String recoveredValue66 = ":";
      java.lang.StringBuilder recoveredValue67 = ((java.lang.StringBuilder)(recoveredValue65)).append((java.lang.String)(recoveredValue66));
      java.lang.String recoveredValue68 = this.spr_u257D__u222B_((int)(recoveredValue22));
      java.lang.StringBuilder recoveredValue69 = ((java.lang.StringBuilder)(recoveredValue67)).append((java.lang.String)(recoveredValue68));
      java.lang.String recoveredValue70 = ((java.lang.StringBuilder)(recoveredValue69)).toString();
      return (java.lang.String)(recoveredValue70);

   }

   private java.lang.String spr_u257D__u222B_(int arg0) {
      if (!(arg0 >= 10)) {
         java.lang.StringBuilder recoveredValue1 = new java.lang.StringBuilder();
         java.lang.String recoveredValue2 = "0";
         java.lang.StringBuilder recoveredValue3 = ((java.lang.StringBuilder)(recoveredValue1)).insert((int)(0), (java.lang.String)(recoveredValue2));
         java.lang.StringBuilder recoveredValue4 = ((java.lang.StringBuilder)(recoveredValue3)).append((int)(arg0));
         java.lang.String recoveredValue5 = ((java.lang.StringBuilder)(recoveredValue4)).toString();
         return (java.lang.String)(recoveredValue5);
      }
      java.lang.String recoveredValue6 = java.lang.Integer.toString((int)(arg0));
      return (java.lang.String)(recoveredValue6);
   }
}
