package com.spire.presentation.packages;

import java.text.ParseException;
import java.text.ParsePosition;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.TimeZone;

public class sprgyp {
   private static final TimeZone spr_u201D_ = TimeZone.getTimeZone("UTC");
   private static final String spr_u2031_ = "UTC";

   public static String spr_uFE3C__u2532_/* $VF was: spr︼┲ */(Date date, boolean i, TimeZone timezone) {
      GregorianCalendar gregoriancalendar = new GregorianCalendar(timezone, Locale.US);
      gregoriancalendar.setTime(date);
      int j = sprxry.spr_u2156__u201C_/* $VF was: spr⅖“ */("mxmx9LY,pe@i|;yl.rg").length()
         + (i ? sprmcm.spr_u2156__u201C_/* $VF was: spr⅖“ */("8KeK").length() : 0)
         + (timezone.getRawOffset() == 0 ? sprxry.spr_u2156__u201C_/* $VF was: spr⅖“ */("N").length() : sprmcm.spr_u2156__u201C_/* $VF was: spr⅖“ */("=P~\u0002{U").length());
      StringBuilder stringbuilder = new StringBuilder(j);
      spr_u2589__u2532_/* $VF was: spr▉┲ */(stringbuilder, gregoriancalendar.get(1), sprxry.spr_u2156__u201C_/* $VF was: spr⅖“ */("xmxm").length());
      stringbuilder.append('-');
      spr_u2589__u2532_/* $VF was: spr▉┲ */(stringbuilder, gregoriancalendar.get(2) + 1, sprmcm.spr_u2156__u201C_/* $VF was: spr⅖“ */("[u").length());
      stringbuilder.append('-');
      spr_u2589__u2532_/* $VF was: spr▉┲ */(stringbuilder, gregoriancalendar.get(5), sprxry.spr_u2156__u201C_/* $VF was: spr⅖“ */("ep").length());
      stringbuilder.append('T');
      spr_u2589__u2532_/* $VF was: spr▉┲ */(stringbuilder, gregoriancalendar.get(11), sprmcm.spr_u2156__u201C_/* $VF was: spr⅖“ */("~P").length());
      stringbuilder.append(':');
      spr_u2589__u2532_/* $VF was: spr▉┲ */(stringbuilder, gregoriancalendar.get(12), "mm".length());
      stringbuilder.append(':');
      spr_u2589__u2532_/* $VF was: spr▉┲ */(stringbuilder, gregoriancalendar.get(13), sprxry.spr_u2156__u201C_/* $VF was: spr⅖“ */("rg").length());
      if (i) {
         stringbuilder.append('.');
         spr_u2589__u2532_/* $VF was: spr▉┲ */(stringbuilder, gregoriancalendar.get(14), sprmcm.spr_u2156__u201C_/* $VF was: spr⅖“ */("KeK").length());
      }

      int k;
      StringBuilder stringbuilder1;
      if ((k = timezone.getOffset(gregoriancalendar.getTimeInMillis())) != 0) {
         int l = Math.abs(k / 60000 / 60);
         int i1 = Math.abs(k / 60000 % 60);
         stringbuilder.append((char)(k < 0 ? '-' : '+'));
         spr_u2589__u2532_/* $VF was: spr▉┲ */(stringbuilder, l, sprxry.spr_u2156__u201C_/* $VF was: spr⅖“ */("i|").length());
         stringbuilder.append(':');
         spr_u2589__u2532_/* $VF was: spr▉┲ */(stringbuilder, i1, "mm".length());
         stringbuilder1 = stringbuilder;
      } else {
         stringbuilder1 = stringbuilder;
         stringbuilder.append('Z');
      }

      return stringbuilder1.toString();
   }

   public static Date spr_u232C__u2531_/* $VF was: spr⌬┱ */(String s, ParsePosition parseposition) throws ParseException {
      RuntimeException runtimeexception = null;

      String s6;
      try {
         int j2 = parseposition.getIndex();
         int k2 = j2 + 4;
         int i3 = spr_u2023__u2531_/* $VF was: spr‣┱ */(s, j2, k2);
         if (spr_u2536__u2532_/* $VF was: spr┶┲ */(s, k2, '-')) {
            k2++;
         }

         j2 = k2 + 2;
         int i = spr_u2023__u2531_/* $VF was: spr‣┱ */(s, k2, j2);
         if (spr_u2536__u2532_/* $VF was: spr┶┲ */(s, j2, '-')) {
            j2++;
         }

         int l2 = j2 + 2;
         int j = spr_u2023__u2531_/* $VF was: spr‣┱ */(s, j2, l2);
         int k = 0;
         int l = 0;
         int i1 = 0;
         int j1 = 0;
         boolean flag;
         if (!(flag = spr_u2536__u2532_/* $VF was: spr┶┲ */(s, l2, 'T')) && s.length() <= l2) {
            GregorianCalendar gregoriancalendar1 = new GregorianCalendar(i3, i - 1, j);
            parseposition.setIndex(l2);
            return gregoriancalendar1.getTime();
         }

         if (flag) {
            int k3 = ++l2;
            j2 = l2 + 2;
            k = spr_u2023__u2531_/* $VF was: spr‣┱ */(s, k3, j2);
            if (spr_u2536__u2532_/* $VF was: spr┶┲ */(s, j2, ':')) {
               j2++;
            }

            l2 = j2 + 2;
            l = spr_u2023__u2531_/* $VF was: spr‣┱ */(s, j2, l2);
            if (spr_u2536__u2532_/* $VF was: spr┶┲ */(s, l2, ':')) {
               l2++;
            }

            char c0;
            if (s.length() > l2 && (c0 = s.charAt(l2)) != 'Z' && c0 != '+' && c0 != '-') {
               int l3 = l2;
               l2 += 2;
               if ((i1 = spr_u2023__u2531_/* $VF was: spr‣┱ */(s, l3, l2)) > 59 && i1 < 63) {
                  i1 = 59;
               }

               if (spr_u2536__u2532_/* $VF was: spr┶┲ */(s, l2, '.')) {
                  int k1;
                  int l1 = Math.min(k1 = spr_u233A__u2531_/* $VF was: spr⌺┱ */(s, ++l2 + 1), l2 + 3);
                  int i2 = spr_u2023__u2531_/* $VF was: spr‣┱ */(s, l2, l1);
                  int j3;
                  switch (l1 - l2) {
                     case 1:

                        j1 = i2 * 100;
                        j3 = k1;
                        break;
                     case 2:
                        j1 = i2 * 10;
                        j3 = k1;
                        break;
                     default:
                        j1 = i2;
                        j3 = k1;
                  }

                  l2 = j3;
               }
            }
         }

         if (s.length() <= l2) {
            throw new IllegalArgumentException(sprmcm.spr_u2156__u201C_/* $VF was: spr⅖“ */("XW6L\u007fUs\u0018lWx]6Qx\\\u007f[wLyJ"));
         }

         TimeZone timezone = null;
         char c1;
         if ((c1 = s.charAt(l2)) == 'Z') {
            l2++;
            timezone = spr_u201D_;
         } else {
            if (c1 != '+' && c1 != '-') {
               throw new IndexOutOfBoundsException(
                  new StringBuilder()
                     .insert(0, sprxry.spr_u2156__u201C_/* $VF was: spr⅖“ */("]ob`xhp!`hyd4{{oq!}ophw``nf!3"))
                     .append(c1)
                     .append(sprmcm.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001f"))
                     .toString()
               );
            }

            String s4;
            s4 = (s4 = s.substring(l2)).length() >= 5 ? s4 : new StringBuilder().insert(0, s4).append(sprxry.spr_u2156__u201C_/* $VF was: spr⅖“ */("1$")).toString();
            l2 += s4.length();
            if (!sprmcm.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013&\b&\b").equals(s4) && !sprxry.spr_u2156__u201C_/* $VF was: spr⅖“ */("*$1.1$").equals(s4)) {
               String s3;
               String s5;
               if (!(s3 = (timezone = TimeZone.getTimeZone(
                           s5 = new StringBuilder().insert(0, sprmcm.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007f[l")).append(s4).toString()
                        ))
                        .getID())
                     .equals(s5)
                  && !s3.replace(":", "").equals(s5)) {
                  throw new IndexOutOfBoundsException(
                     new StringBuilder()
                        .insert(0, sprxry.spr_u2156__u201C_/* $VF was: spr⅖“ */("Yhgluuwi}os!`hyd4{{oq!}ophw``nf;4"))
                        .append(s5)
                        .append(sprmcm.spr_u2156__u201C_/* $VF was: spr⅖“ */("6_\u007fNsV:\u0018d]eWzNsK6Ly\u0018"))
                        .append(timezone.getID())
                        .toString()
                  );
               }
            } else {
               timezone = spr_u201D_;
            }
         }

         GregorianCalendar gregoriancalendar = new GregorianCalendar(timezone);
         gregoriancalendar.setLenient(false);
         gregoriancalendar.set(1, i3);
         gregoriancalendar.set(2, i - 1);
         gregoriancalendar.set(5, j);
         gregoriancalendar.set(11, k);
         gregoriancalendar.set(12, l);
         gregoriancalendar.set(13, i1);
         gregoriancalendar.set(14, j1);
         parseposition.setIndex(l2);
         return gregoriancalendar.getTime();
      } catch (IndexOutOfBoundsException indexoutofboundsexception) {
         runtimeexception = indexoutofboundsexception;
         s6 = s;
      } catch (NumberFormatException numberformatexception) {
         runtimeexception = numberformatexception;
         s6 = s;
      } catch (IllegalArgumentException illegalargumentexception) {
         runtimeexception = illegalargumentexception;
         s6 = s;
      }

      String s1 = s6 == null ? null : '"' + s + '"';
      String s2;
      if ((s2 = runtimeexception.getMessage()) == null || s2.isEmpty()) {
         s2 = new StringBuilder().insert(0, "(").append(runtimeexception.getClass().getName()).append(")").toString();
      }

      ParseException parseexception = new ParseException(
         new StringBuilder()
            .insert(0, sprxry.spr_u2156__u201C_/* $VF was: spr⅖“ */("Guhxdp!`n4qusgd4euuq!O"))
            .append(s1)
            .append(sprmcm.spr_u2156__u201C_/* $VF was: spr⅖“ */("e,\u0018"))
            .append(s2)
            .toString(),
         parseposition.getIndex()
      );
      parseexception.initCause(runtimeexception);
      throw parseexception;
   }

   public static String spr_u2531__u2532_/* $VF was: spr┱┲ */(Date date, boolean i) {
      return spr_uFE3C__u2532_/* $VF was: spr︼┲ */(date, (boolean)i, spr_u201D_);
   }

   public static String spr_u2583__u2536_/* $VF was: spr▃┶ */(Date date) {
      return spr_uFE3C__u2532_/* $VF was: spr︼┲ */(date, false, spr_u201D_);
   }

   private static void spr_u2589__u2532_(StringBuilder arg0, int arg1, int arg2) {
      String var3 = Integer.toString(arg1);

      int var4;
      for(int var10000 = var4 = arg2 - var3.length(); var10000 > 0; var10000 = var4) {
         --var4;
         arg0.append('0');
      }

      arg0.append(var3);
   }

   private static int spr_u2023__u2531_(String arg0, int arg1, int arg2) throws NumberFormatException {
      if (arg1 >= 0 && arg2 <= arg0.length() && arg1 <= arg2) {
         int var3 = arg1;
         int var4 = 0;
         if (arg1 < arg2) {
            int var10000 = Character.digit(arg0.charAt(arg1), 10);
            var3 = arg1 + 1;
            int var5 = var10000;
            if (var10000 < 0) {
               throw new NumberFormatException((new StringBuilder()).insert(0, sprxry.spr_u2156__u201C_("Hzwum}e4oalvdf;4")).append(arg0.substring(arg1, arg2)).toString());
            }

            var4 = -var5;
         }

         for(int var8 = var3; var8 < arg2; var8 = var3) {
            var8 = Character.digit(arg0.charAt(var3), 10);
            ++var3;
            int var7 = var8;
            if (var8 < 0) {
               throw new NumberFormatException((new StringBuilder()).insert(0, sprmcm.spr_u2156__u201C_("_V`YzQr\u0018xM{ZsJ,\u0018")).append(arg0.substring(arg1, arg2)).toString());
            }

            int var6;
            var4 = (var6 = var4 * 10) - var7;
         }

         return -var4;
      } else {
         throw new NumberFormatException(arg0);
      }
   }

   private static boolean spr_u2536__u2532_(String arg0, int arg1, char arg2) {
      return arg1 < arg0.length() && arg0.charAt(arg1) == arg2;
   }

   private static int spr_u233A__u2531_(java.lang.String arg0, int arg1) {
      int recoveredValue0 = arg1;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(arg1);
      looprecoveredValue3: while (true) {
         int recoveredValue4 = ((java.lang.String)(arg0)).length();
         if (recoveredValue2 >= recoveredValue4) {
            int recoveredValue5 = ((java.lang.String)(arg0)).length();
            return (int)(recoveredValue5);
         } else {
            char recoveredValue6 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue1));
            char recoveredValue7 = recoveredValue6;
            if (recoveredValue6 < 48) {
               return (int)(recoveredValue1);
            } else {
               if (recoveredValue7 <= 57) {
                  int recoveredValue8 = recoveredValue1 + (1);
                  int recoveredValue9 = (int)(recoveredValue8);
                  int recoveredValue10 = (int)(recoveredValue8);
                  recoveredValue1 = recoveredValue9;
                  recoveredValue2 = recoveredValue10;
                  continue looprecoveredValue3;
               } else {
                  return (int)(recoveredValue1);
               }
            }
         }
      }
   }
}
