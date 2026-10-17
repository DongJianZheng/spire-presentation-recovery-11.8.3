package com.spire.presentation.packages;

import java.io.IOException;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;

public class sprtdm {
   public static String spr_u2507__u2031_/* $VF was: spr┇‱ */(String s) {
      if (s.indexOf("  ") < 0) {
         return s;
      }

      StringBuffer stringbuffer;
      char c0;
      (stringbuffer = new StringBuffer()).append(c0 = s.charAt(0));
      int i = 1;

      for (int j = i; j < s.length(); j = ++i) {
         char c1 = s.charAt(i);
         if (c0 != ' ' || c1 != ' ') {
            stringbuffer.append(c1);
            c0 = c1;
         }
      }

      return stringbuffer.toString();
   }

   public static String spr_u233C__u2031_/* $VF was: spr⌼‱ */(String s) {
      sprxgf sprxgf;
      if (s.length() > 0 && s.charAt(0) == '#' && (sprxgf = spr_u2446__u2031_/* $VF was: spr⑆‱ */(s)) instanceof sprml) {
         s = ((sprml)sprxgf).spr_u2327_/* $VF was: spr⌧ */();
      }

      int l;
      if ((l = (s = sprkoe.spr_u2578__u201D_/* $VF was: spr╸” */(s)).length()) < 2) {
         return s;
      }

      byte b0 = 0;
      int i = l - 1;

      for (byte b1 = b0; b1 < i && s.charAt(b0) == '\\' && s.charAt(b0 + 1) == ' '; b1 = b0) {
         b0 += 2;
      }

      int j = i;
      int k = b0 + 1;

      for (int i1 = j; i1 > k && s.charAt(j - 1) == '\\' && s.charAt(j) == ' '; i1 = j) {
         j -= 2;
      }

      if (b0 > 0 || j < i) {
         s = s.substring(b0, j + 1);
      }

      return spr_u2507__u2031_/* $VF was: spr┇‱ */(s);
   }

   public static sprlem spr_u250D__u21C7_/* $VF was: spr┍⇇ */(String s, Hashtable hashtable) {
      if (sprkoe.spr_u2543__u201D_/* $VF was: spr╃” */(s).startsWith(sprrle.spr_u2156__u201C_/* $VF was: spr⅖“ */("(>#Y"))) {
         return new sprlem(s.substring(4));
      } else if (s.charAt(0) >= '0' && s.charAt(0) <= '9') {
         return new sprlem(s);
      } else {
         sprlem sprlem;
         if ((sprlem = (sprlem)hashtable.get(sprkoe.spr_u2578__u201D_/* $VF was: spr╸” */(s))) == null) {
            throw new IllegalArgumentException(
               new StringBuilder()
                  .insert(0, sprjuaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("&,\u0018,\u001c5\u001db\u001c \u0019'\u00106S+\u0017b^b"))
                  .append(s)
                  .append(
                     sprrle.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                        "WJW\u0017\u0016\u0014\u0004\u0002\u0013G\u0003\bW\u0003\u001e\u0014\u0003\u000e\u0019\u0000\u0002\u000e\u0004\u000f\u0012\u0003W\t\u0016\n\u0012"
                     )
                  )
                  .toString()
            );
         } else {
            return sprlem;
         }
      }
   }

   public static String[] spr_u2521__u2501_/* $VF was: spr┡━ */(sprlem sprlem, Hashtable hashtable) {
      int i = 0;
      Enumeration enumeration = hashtable.elements();

      label28:
      while (true) {
         for (Enumeration enumeration2 = enumeration; enumeration2.hasMoreElements(); i++) {
            if (!sprlem.equals(enumeration.nextElement())) {
               continue label28;
            }

            enumeration2 = enumeration;
         }

         String[] astring1 = new String[i];
         boolean flag = true;
         String[] astring = astring1;
         i = 0;
         Enumeration enumeration1 = hashtable.keys();

         while (enumeration1.hasMoreElements()) {
            String s = (String)enumeration1.nextElement();
            if (sprlem.equals(hashtable.get(s))) {
               astring[i++] = s;
            }
         }

         return astring;
      }
   }

   public static void spr_u250E__u2501_/* $VF was: spr┎━ */(StringBuffer stringbuffer, sprxjm sprxjm, Hashtable hashtable) {
      if (sprxjm.spr_u2504__u21C6_/* $VF was: spr┄⇆ */()) {
         sprmem[] asprmem = sprxjm.spr_u2540__u21C6_/* $VF was: spr╀⇆ */();
         boolean flag = true;

         int i;
         for (int j = i = 0; j != asprmem.length; j = i) {
            StringBuffer stringbuffer1;
            if (flag) {
               flag = false;
               stringbuffer1 = stringbuffer;
            } else {
               stringbuffer1 = stringbuffer;
               stringbuffer.append('+');
            }

            spr_u2031__u2501_/* $VF was: spr‱━ */(stringbuffer1, asprmem[i++], hashtable);
         }
      } else if (sprxjm.spr_u2530__u21C7_/* $VF was: spr┰⇇ */() != null) {
         spr_u2031__u2501_/* $VF was: spr‱━ */(stringbuffer, sprxjm.spr_u2530__u21C7_/* $VF was: spr┰⇇ */(), hashtable);
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (2 ^ 5) << 4 ^ 2 << 1;
      int k1 = (3 ^ 5) << 4 ^ (2 ^ 5) << 1;
      int l1 = (3 ^ 5) << 3 ^ 3 ^ 5;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      j1 = l;
      int i = k1;

      while (j1 >= 0) {
         k1 = j;
         int i1 = s.charAt(j);
         j--;
         achar[k1] = (char)(i1 ^ i);
         if (j < 0) {
            break;
         }

         i1 = j--;
         achar[i1] = (char)(s.charAt(i1) ^ k);
         j1 = j;
      }

      return new String(achar);
   }

   public static String spr_u2520__u2501_/* $VF was: spr┠━ */(sprco sprco) {
      return spr_u233C__u2031_/* $VF was: spr⌼‱ */(spr_u2593__u2500_/* $VF was: spr▓─ */(sprco));
   }

   public static sprxjm[] spr_u25D0__u2500_/* $VF was: spr◐─ */(String s, spruu spruu) {
      sprsjm sprsjmxxxxx = new sprsjm(s);
      sprljm sprljm = new sprljm(spruu);

      while (sprsjmxxxxx.spr_u2031__u21AE_/* $VF was: spr‱↮ */()) {
         String s1;
         if ((s1 = sprsjmxxxxx.spr_u3028__u21AE_/* $VF was: spr〨↮ */()).indexOf(43) > 0) {
            sprsjm sprsjmx = new sprsjm(s1, '+');
            sprsjm sprsjmxx;
            sprsjm sprsjmxxx = sprsjmxx = new sprsjm(sprsjmx.spr_u3028__u21AE_/* $VF was: spr〨↮ */(), '=');
            String s4 = sprsjmxxx.spr_u3028__u21AE_/* $VF was: spr〨↮ */();
            if (!sprsjmxxx.spr_u2031__u21AE_/* $VF was: spr‱↮ */()) {
               throw new IllegalArgumentException(
                  sprrle.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "\u0005\u0016\u0003\u001b\u001eW\u0001\u0018\u0015\u001a\u0006\u0003\u0013\u0012\u0003W\u0003\u001e\u0015\u0012\u0004\u0003\b\u0005\u001eW\u0014\u0003\u0015\u001e\t\u0010"
                  )
               );
            }

            String s5 = sprsjmxx.spr_u3028__u21AE_/* $VF was: spr〨↮ */();
            sprlem sprlem = spruu.spr_u215D_/* $VF was: spr⅝ */(s4.trim());
            if (sprsjmx.spr_u2031__u21AE_/* $VF was: spr‱↮ */()) {
               Vector vector = new Vector();
               Vector vector1 = new Vector();
               sprsjmxxx = sprsjmx;
               vector.addElement(sprlem);
               vector1.addElement(spr_u2328__u2030_/* $VF was: spr⌨‰ */(s5));

               while (sprsjmxxx.spr_u2031__u21AE_/* $VF was: spr‱↮ */()) {
                  sprsjmxxx = sprsjmxx = new sprsjm(sprsjmx.spr_u3028__u21AE_/* $VF was: spr〨↮ */(), '=');
                  s4 = sprsjmxxx.spr_u3028__u21AE_/* $VF was: spr〨↮ */();
                  if (!sprsjmxxx.spr_u2031__u21AE_/* $VF was: spr‱↮ */()) {
                     throw new IllegalArgumentException(
                        sprjuaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                           "\u0011#\u0017.\nb\u0015-\u0001/\u00126\u0007'\u0017b\u0017+\u0001'\u00106\u001c0\nb\u00006\u0001+\u001d%"
                        )
                     );
                  }

                  s5 = sprsjmxx.spr_u3028__u21AE_/* $VF was: spr〨↮ */();
                  sprlem = spruu.spr_u215D_/* $VF was: spr⅝ */(s4.trim());
                  sprsjmxxx = sprsjmx;
                  vector.addElement(sprlem);
                  vector1.addElement(spr_u2328__u2030_/* $VF was: spr⌨‰ */(s5));
               }

               sprljm.spr_u2527__u2501_/* $VF was: spr┧━ */(spr_u251B__u21C7_/* $VF was: spr┛⇇ */(vector), spr_u2447__u21C7_/* $VF was: spr⑇⇇ */(vector1));
            } else {
               sprljm.spr_u2587__u2500_/* $VF was: spr▇─ */(sprlem, spr_u2328__u2030_/* $VF was: spr⌨‰ */(s5));
            }
         } else {
            sprsjm sprsjmx;
            sprsjm sprsjmxx = sprsjmx = new sprsjm(s1, '=');
            String s2 = sprsjmxx.spr_u3028__u21AE_/* $VF was: spr〨↮ */();
            if (!sprsjmxx.spr_u2031__u21AE_/* $VF was: spr‱↮ */()) {
               throw new IllegalArgumentException(
                  sprrle.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "\u0005\u0016\u0003\u001b\u001eW\u0001\u0018\u0015\u001a\u0006\u0003\u0013\u0012\u0003W\u0003\u001e\u0015\u0012\u0004\u0003\b\u0005\u001eW\u0014\u0003\u0015\u001e\t\u0010"
                  )
               );
            }

            String s3 = sprsjmx.spr_u3028__u21AE_/* $VF was: spr〨↮ */();
            sprlem sprlemx = spruu.spr_u215D_/* $VF was: spr⅝ */(s2.trim());
            sprljm.spr_u2587__u2500_/* $VF was: spr▇─ */(sprlemx, spr_u2328__u2030_/* $VF was: spr⌨‰ */(s3));
         }
      }

      return sprljm.spr_u2535__u2013_/* $VF was: spr┵– */().spr_u2525__u21C6_/* $VF was: spr┥⇆ */();
   }

   public static sprco spr_u252A__u21C6_/* $VF was: spr┪⇆ */(String s, int i) throws IOException {
      byte[] abyte1 = new byte[(s.length() - i) / 2];
      byte b0 = 1;
      byte[] abyte = abyte1;

      int j;
      for (int k = j = 0; k != abyte.length; k = j) {
         char c0 = s.charAt(j * 2 + i);
         char c1 = s.charAt(j * 2 + i + 1);
         int l = j;
         b0 = (byte)(spr_u2533__u21C7_/* $VF was: spr┳⇇ */(c0) << 4 | spr_u2533__u21C7_/* $VF was: spr┳⇇ */(c1));
         j++;
         abyte[l] = b0;
      }

      return sprxgf.spr_u25D1__u2019_/* $VF was: spr◑’ */(abyte);
   }

      public static boolean spr_u3181__u2500_(com.spire.presentation.packages.sprxjm arg0, com.spire.presentation.packages.sprxjm arg1) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprxjm)(arg0)).spr_u2339_();
      int recoveredValue1 = ((com.spire.presentation.packages.sprxjm)(arg1)).spr_u2339_();
      if (!(recoveredValue0 == recoveredValue1)) {
         return ((0 & 1) != 0);
      }
      com.spire.presentation.packages.sprmem[] recoveredValue2 = ((com.spire.presentation.packages.sprxjm)(arg0)).spr_u2540__u21C6_();
      com.spire.presentation.packages.sprmem[] recoveredValue3 = recoveredValue2;
      com.spire.presentation.packages.sprmem[] recoveredValue4 = ((com.spire.presentation.packages.sprxjm)(arg1)).spr_u2540__u21C6_();
      com.spire.presentation.packages.sprmem[] recoveredValue5 = recoveredValue4;
      int recoveredValue6 = recoveredValue3.length;
      int recoveredValue7 = recoveredValue5.length;
      if (!(recoveredValue6 == recoveredValue7)) {
         return ((0 & 1) != 0);
      }
      int recoveredValue8 = 0;
      int recoveredValue9 = (int)(recoveredValue8);
      int recoveredValue10 = (int)(0);
      looprecoveredValue11: while (true) {
         int recoveredValue12 = recoveredValue3.length;
         if (recoveredValue10 == recoveredValue12) {
            return ((1 & 1) != 0);
         } else {
            com.spire.presentation.packages.sprmem recoveredValue13 = recoveredValue3[recoveredValue9];
            com.spire.presentation.packages.sprmem recoveredValue14 = recoveredValue5[recoveredValue9];
            boolean recoveredValue15 = com.spire.presentation.packages.sprtdm.spr_u2449__u2501_((com.spire.presentation.packages.sprmem)(recoveredValue13), (com.spire.presentation.packages.sprmem)(recoveredValue14));
            if (!((recoveredValue15 ? 1 : 0) != 0)) {
               return ((0 & 1) != 0);
            }
            int recoveredValue16 = recoveredValue9 + (1);
            int recoveredValue17 = (int)(recoveredValue16);
            int recoveredValue18 = (int)(recoveredValue16);
            recoveredValue9 = recoveredValue17;
            recoveredValue10 = recoveredValue18;
            continue looprecoveredValue11;
         }
      }
   }


   public static String spr_u2593__u2500_/* $VF was: spr▓─ */(sprco sprco) {
      StringBuffer stringbuffer = new StringBuffer();
      StringBuffer stringbuffer1;
      if (sprco instanceof sprml && !(sprco instanceof sprian)) {
         String s;
         if ((s = ((sprml)sprco).spr_u2327_/* $VF was: spr⌧ */()).length() > 0 && s.charAt(0) == '#') {
            stringbuffer.append('\\');
         }

         stringbuffer1 = stringbuffer;
         stringbuffer.append(s);
      } else {
         try {
            stringbuffer.append('#');
            stringbuffer.append(sprfqe.spr_u252A__u201D_/* $VF was: spr┪” */(sprco.spr_u201C_/* $VF was: spr“ */().spr_u2339__u201C_/* $VF was: spr⌹“ */("DER")));
         } catch (IOException ioexception) {
            throw new IllegalArgumentException(
               sprrle.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "8\u0013\u001f\u0002\u0005G\u0001\u0006\u001b\u0012\u0012G\u001f\u0006\u0004G\u0019\bW\u0002\u0019\u0004\u0018\u0003\u0012\u0003W\u0001\u0018\u0015\u001a"
               )
            );
         }

         stringbuffer1 = stringbuffer;
      }

      int k = stringbuffer1.length();
      int i = 0;
      if (stringbuffer.length() >= 2 && stringbuffer.charAt(0) == '\\' && stringbuffer.charAt(1) == '#') {
         i += 2;
      }

      int l = i;

      while (l != k) {
         switch (stringbuffer.charAt(i)) {
            case '"':
            case '+':
            case ',':
            case ';':
            case '<':
            case '=':
            case '>':
            case '\\':

               int j1 = i;
               i += 2;
               stringbuffer.insert(j1, "\\");
               k++;
               l = i;
               break;
            default:
               l = ++i;
         }
      }

      byte b0 = 0;
      if (stringbuffer.length() > 0) {
         stringbuffer1 = stringbuffer;

         while (stringbuffer1.length() > b0 && stringbuffer.charAt(b0) == ' ') {
            stringbuffer1 = stringbuffer;
            byte b1 = b0;
            b0 += 2;
            stringbuffer.insert(b1, "\\");
         }
      }

      int j;
      for (int i1 = j = stringbuffer.length() - 1; i1 >= b0 && stringbuffer.charAt(j) == ' '; i1 = j) {
         stringbuffer.insert(j--, '\\');
      }

      return stringbuffer.toString();
   }

   public static void spr_u2031__u2501_/* $VF was: spr‱━ */(StringBuffer stringbuffer, sprmem sprmem, Hashtable hashtable) {
      String s;
      StringBuffer stringbuffer1;
      if ((s = (String)hashtable.get(sprmem.spr_u2583_/* $VF was: spr▃ */())) != null) {
         stringbuffer1 = stringbuffer;
         stringbuffer.append(s);
      } else {
         stringbuffer1 = stringbuffer;
         stringbuffer.append(sprmem.spr_u2583_/* $VF was: spr▃ */().spr_u2539__u2018_/* $VF was: spr┹‘ */());
      }

      stringbuffer1.append('=');
      stringbuffer.append(spr_u2593__u2500_/* $VF was: spr▓─ */(sprmem.spr_u2540_/* $VF was: spr╀ */()));
   }

   private static String spr_u2328__u2030_(String arg0) {
      if (arg0.length() != 0 && (arg0.indexOf(92) >= 0 || arg0.indexOf(34) >= 0)) {
         char[] var1 = arg0.toCharArray();
         boolean var2 = false;
         boolean var3 = false;
         StringBuffer var4 = new StringBuffer(arg0.length());
         byte var5 = 0;
         if (var1[0] == '\\' && var1[1] == '#') {
            var5 = 2;
            var4.append(sprjuaa.spr_u2156__u201C_("/a"));
         }

         boolean var6 = false;
         int var7 = 0;
         char var8 = 0;

         int var9;
         for(int var10000 = var9 = var5; var10000 != var1.length; var10000 = var9) {
            char var10;
            if ((var10 = var1[var9]) != ' ') {
               var6 = true;
            }

            if (var10 == '"') {
               if (!var2) {
                  var3 = !var3;
               } else {
                  var4.append(var10);
               }

               var2 = false;
            } else if (var10 == '\\' && !var2 && !var3) {
               var2 = true;
               var7 = var4.length();
            } else if (var10 != ' ' || var2 || var6) {
               if (var2 && spr_u2512__u21C7_(var10)) {
                  if (var8 != 0) {
                     var4.append((char)(spr_u2533__u21C7_(var8) * 16 + spr_u2533__u21C7_(var10)));
                     var2 = false;
                     var8 = 0;
                  } else {
                     var8 = var10;
                  }
               } else {
                  var4.append(var10);
                  var2 = false;
               }
            }

            ++var9;
         }

         if (var4.length() > 0) {
            StringBuffer var11 = var4;

            while(var11.charAt(var4.length() - 1) == ' ' && var7 != var4.length() - 1) {
               var11 = var4;
               var4.setLength(var4.length() - 1);
            }
         }

         return var4.toString();
      } else {
         return arg0.trim();
      }
   }

   private static int spr_u2533__u21C7_(char arg0) {
      if (48 <= arg0 && arg0 <= 57) {
         return arg0 - 48;
      } else {
         return 97 <= arg0 && arg0 <= 102 ? arg0 - 97 + 10 : arg0 - 65 + 10;
      }
   }

   private static boolean spr_u2512__u21C7_(char arg0) {
      if (48 > arg0) {
         if (97 > arg0) {
            if (65 > arg0) {
               return ((0 & 1) != 0);
            } else {
               if (arg0 > 70) {
                  return ((0 & 1) != 0);
               } else {
                  return ((1 & 1) != 0);
               }
            }
         } else {
            if (arg0 <= 102) {
               return ((1 & 1) != 0);
            } else {
               if (65 > arg0) {
                  return ((0 & 1) != 0);
               } else {
                  if (arg0 > 70) {
                     return ((0 & 1) != 0);
                  } else {
                     return ((1 & 1) != 0);
                  }
               }
            }
         }
      } else {
         if (arg0 <= 57) {
            return ((1 & 1) != 0);
         } else {
            if (97 > arg0) {
               if (65 > arg0) {
                  return ((0 & 1) != 0);
               } else {
                  if (arg0 > 70) {
                     return ((0 & 1) != 0);
                  } else {
                     return ((1 & 1) != 0);
                  }
               }
            } else {
               if (arg0 <= 102) {
                  return ((1 & 1) != 0);
               } else {
                  if (65 > arg0) {
                     return ((0 & 1) != 0);
                  } else {
                     if (arg0 > 70) {
                        return ((0 & 1) != 0);
                     } else {
                        return ((1 & 1) != 0);
                     }
                  }
               }
            }
         }
      }
   }

   private static boolean spr_u2449__u2501_(com.spire.presentation.packages.sprmem arg0, com.spire.presentation.packages.sprmem arg1) {
      if (((java.lang.Object)(arg0)) != ((java.lang.Object)(arg1))) {
         if (((java.lang.Object)(null)) == ((java.lang.Object)(arg0))) {
            return ((0 & 1) != 0);
         } else {
            if (((java.lang.Object)(null)) != ((java.lang.Object)(arg1))) {
               com.spire.presentation.packages.sprlem recoveredValue0 = ((com.spire.presentation.packages.sprmem)(arg0)).spr_u2583_();
               com.spire.presentation.packages.sprlem recoveredValue1 = recoveredValue0;
               com.spire.presentation.packages.sprlem recoveredValue2 = ((com.spire.presentation.packages.sprmem)(arg1)).spr_u2583_();
               com.spire.presentation.packages.sprlem recoveredValue3 = recoveredValue2;
               boolean recoveredValue4 = ((com.spire.presentation.packages.sprlem)(recoveredValue1)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue3));
               if ((recoveredValue4 ? 1 : 0) != 0) {
                  com.spire.presentation.packages.sprco recoveredValue5 = ((com.spire.presentation.packages.sprmem)(arg0)).spr_u2540_();
                  java.lang.String recoveredValue6 = com.spire.presentation.packages.sprtdm.spr_u2520__u2501_((com.spire.presentation.packages.sprco)(recoveredValue5));
                  java.lang.String recoveredValue7 = recoveredValue6;
                  com.spire.presentation.packages.sprco recoveredValue8 = ((com.spire.presentation.packages.sprmem)(arg1)).spr_u2540_();
                  java.lang.String recoveredValue9 = com.spire.presentation.packages.sprtdm.spr_u2520__u2501_((com.spire.presentation.packages.sprco)(recoveredValue8));
                  java.lang.String recoveredValue10 = recoveredValue9;
                  boolean recoveredValue11 = ((java.lang.String)(recoveredValue7)).equals((java.lang.Object)(recoveredValue10));
                  if ((recoveredValue11 ? 1 : 0) != 0) {
                     return ((1 & 1) != 0);
                  } else {
                     return ((0 & 1) != 0);
                  }
               } else {
                  return ((0 & 1) != 0);
               }
            } else {
               return ((0 & 1) != 0);
            }
         }
      } else {
         return ((1 & 1) != 0);
      }
   }

   private static java.lang.String[] spr_u2447__u21C7_(java.util.Vector arg0) {
      int recoveredValue0 = ((java.util.Vector)(arg0)).size();
      java.lang.String[] recoveredValue1 = new java.lang.String[recoveredValue0];
      java.lang.String[] recoveredValue2 = recoveredValue1;
      int recoveredValue3 = 0;
      int recoveredValue4 = (int)(recoveredValue3);
      int recoveredValue5 = (int)(0);
      looprecoveredValue6: while (true) {
         int recoveredValue7 = recoveredValue2.length;
         if (recoveredValue5 == recoveredValue7) {
            return (java.lang.String[])(recoveredValue2);
         } else {
            java.lang.Object recoveredValue8 = ((java.util.Vector)(arg0)).elementAt((int)(recoveredValue4));
            java.lang.String recoveredValue9 = (java.lang.String)(recoveredValue8);
            int recoveredValue10 = recoveredValue4 + (1);
            ((java.lang.Object[])(recoveredValue2))[recoveredValue4] = recoveredValue9;
            int recoveredValue11 = (int)(recoveredValue10);
            int recoveredValue12 = (int)(recoveredValue10);
            recoveredValue4 = recoveredValue11;
            recoveredValue5 = recoveredValue12;
            continue looprecoveredValue6;
         }
      }
   }

   private static com.spire.presentation.packages.sprlem[] spr_u251B__u21C7_(java.util.Vector arg0) {
      int recoveredValue0 = ((java.util.Vector)(arg0)).size();
      com.spire.presentation.packages.sprlem[] recoveredValue1 = new com.spire.presentation.packages.sprlem[recoveredValue0];
      com.spire.presentation.packages.sprlem[] recoveredValue2 = recoveredValue1;
      int recoveredValue3 = 0;
      int recoveredValue4 = (int)(recoveredValue3);
      int recoveredValue5 = (int)(0);
      looprecoveredValue6: while (true) {
         int recoveredValue7 = recoveredValue2.length;
         if (recoveredValue5 == recoveredValue7) {
            return (com.spire.presentation.packages.sprlem[])(recoveredValue2);
         } else {
            java.lang.Object recoveredValue8 = ((java.util.Vector)(arg0)).elementAt((int)(recoveredValue4));
            com.spire.presentation.packages.sprlem recoveredValue9 = (com.spire.presentation.packages.sprlem)(recoveredValue8);
            int recoveredValue10 = recoveredValue4 + (1);
            ((java.lang.Object[])(recoveredValue2))[recoveredValue4] = recoveredValue9;
            int recoveredValue11 = (int)(recoveredValue10);
            int recoveredValue12 = (int)(recoveredValue10);
            recoveredValue4 = recoveredValue11;
            recoveredValue5 = recoveredValue12;
            continue looprecoveredValue6;
         }
      }
   }

   private static com.spire.presentation.packages.sprxgf spr_u2446__u2031_(java.lang.String arg0) {
      try {
         int recoveredValue0 = ((java.lang.String)(arg0)).length();
         int recoveredValue1 = (recoveredValue0 - 1);
         byte[] recoveredValue2 = com.spire.presentation.packages.sprfqe.spr_u2242__u222D_((java.lang.String)(arg0), (int)(1), (int)(recoveredValue1));
         com.spire.presentation.packages.sprxgf recoveredValue3 = com.spire.presentation.packages.sprxgf.spr_u25D1__u2019_((byte[])(recoveredValue2));
         return (com.spire.presentation.packages.sprxgf)(recoveredValue3);
      } catch (java.io.IOException recoveredValue4) {
         java.lang.IllegalStateException recoveredValue13 = new java.lang.IllegalStateException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprjuaa.spr_u2156__u201C_((java.lang.String)(("\u0006,\u0018,\u001c5\u001db\u0016,\u0010-\u0017+\u001d%S+\u001db\u001d#\u001e'Ib"))))))))).append((java.lang.Object)(recoveredValue4))))).toString())));
         throw recoveredValue13;
      }
   }
}
