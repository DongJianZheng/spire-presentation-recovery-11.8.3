package com.spire.presentation.packages;


import com.spire.presentation.packages.sprhrp;
import com.spire.presentation.packages.sprpzp;
import com.spire.presentation.packages.sprtci;
import com.spire.presentation.packages.sprxvh;
import com.spire.presentation.packages.spryyp;
import com.spire.presentation.packages.sprzbq;
import java.util.Iterator;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public final class sprehq {
   private final String spr_uFEFF__u2014_;
   private final String spr_u00AC_;
   public static final String spr_uFE3B_ = " \"#<>\\^`{|}";
   public static final String spr_u203B_ = " \"'<>#&=";
   private final List<String> spr_u00A7_;
   private final String spr_u2046_;
   private final int spr_u2122_;
   public static final String spr_u2021_ = "[]";
   private static final char[] spr_u2022_;
   public static final String spr_u00AE_ = " \"':;<=>@[]^`{}|/\\?#";
   public static final String spr_u00A9_ = "";
   private final String spr_u2019_;
   public static final String spr_u00B6_ = "\\^`{|}";
   public static final String spr_u201C_ = " \"':;<=>@[]^`{}|/\\?#&!$(),~";
   private final List<String> spr_u2018_;
   public static final String spr_u2020_ = " \"<>^`{}|/\\?#";
   public static final String spr_u2026_ = " \"':;<=>@[]^`{}|/\\?#";
   public static final String spr_u203C_ = " \"'<>#";
   private final String spr_u201D_;
   private final String spr_u2031_;

   public sprzbq spr_u2444__u2533_/* $VF was: spr⑄┳ */() {
      sprzbq sprzbq = new sprzbq();
      sprzbq.spr_u2031_ = this.spr_u2019_;
      sprzbq.spr_u00B6_ = this.spr_u253D__u2533_/* $VF was: spr┽┳ */();
      sprzbq.spr_u2018_ = this.spr_u2515__u2533_/* $VF was: spr┕┳ */();
      sprzbq.spr_u203C_ = this.spr_uFEFF__u2014_;
      sprzbq.spr_u2026_ = this.spr_u2122_ != spr_u25A1__u2534_/* $VF was: spr□┴ */(this.spr_u2019_) ? this.spr_u2122_ : -1;
      sprzbq.spr_u201D_.clear();
      sprzbq.spr_u201D_.addAll(this.spr_u257F__u2534_/* $VF was: spr╿┴ */());
      sprzbq.spr_u2535__u2533_/* $VF was: spr┵┳ */(this.spr_u258C__u2534_/* $VF was: spr▌┴ */());
      sprzbq.spr_u201C_ = this.spr_u3004__u2534_/* $VF was: spr〄┴ */();
      return sprzbq;
   }

   public static String spr_u258B__u2534_/* $VF was: spr▋┴ */(String s, int i, int j, boolean k) {
      int l;
      for (int i1 = l = i; i1 < j; i1 = ++l) {
         char c0;
         if ((c0 = s.charAt(l)) == '%' || c0 == '+' && k) {
            sprhrp sprhrp;
            (sprhrp = new sprhrp()).spr_u2546__u00AE_/* $VF was: spr╆® */(s, i, l);
            spr_u222B__u2533_/* $VF was: spr∫┳ */(sprhrp, s, l, j, (boolean)k);
            return sprhrp.spr_u252D__u00A9_/* $VF was: spr┭© */();
         }
      }

      return s.substring(i, j);
   }

   public String spr_u254B__u2534_/* $VF was: spr╋┴ */() {
      return this.spr_u2046_;
   }

   public static sprehq spr_u232D__u2533_/* $VF was: spr⌭┳ */(URI uri) {
      return spr_u251E__u2512_/* $VF was: spr┞┒ */(uri.toString());
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static sprehq spr_u2587__u2534_/* $VF was: spr▇┴ */(String s) throws MalformedURLException, UnknownHostException {
      sprzbq sprzbq;
      spryyp spryyp = (sprzbq = new sprzbq()).spr_u252A__u2534_/* $VF was: spr┪┴ */(null, s);
      switch (sprpzp.spr_u2031_[spryyp.ordinal()]) {
         case 1:

            return sprzbq.spr_u2535__u2013_/* $VF was: spr┵– */();
         case 2:
            throw new UnknownHostException(
               new StringBuilder().insert(0, sprtci.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017T([2S:\u001a6U-Nd\u001a")).append(s).toString()
            );
         case 3:
         case 4:
         case 5:
         default:
            throw new MalformedURLException(
               new StringBuilder()
                  .insert(0, sprxvh.spr_u2156__u201C_/* $VF was: spr⅖“ */("Z~eq\u007fyw0FB_*3"))
                  .append(spryyp)
                  .append(sprtci.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001a8U,\u001a"))
                  .append(s)
                  .toString()
            );
      }
   }

   public boolean spr_u203B__u2533_/* $VF was: spr※┳ */() {
      return this.spr_u2019_.equals("https");
   }

   public String spr_u2328__u2533_/* $VF was: spr⌨┳ */() {
      if (this.spr_u00A7_ == null) {
         return null;
      }

      StringBuilder stringbuilder = new StringBuilder();
      spr_u2554__u2533_/* $VF was: spr╔┳ */(stringbuilder, this.spr_u00A7_);
      return stringbuilder.toString();
   }

   public String spr_u2587__u2533_/* $VF was: spr▇┳ */(String s) {
      if (this.spr_u00A7_ == null) {
         return null;
      }

      byte b0 = 0;
      int i = this.spr_u00A7_.size();

      for (byte b1 = b0; b1 < i; b1 = b0) {
         if (s.equals(this.spr_u00A7_.get(b0))) {
            return this.spr_u00A7_.get(b0 + 1);
         }

         b0 += 2;
      }

      return null;
   }

   public static List<String> spr_u2524__u2533_/* $VF was: spr┤┳ */(String s) {
      ArrayList arraylist = new ArrayList();
      int i;
      int l = i = 0;

      while (l <= s.length()) {
         int j;
         if ((j = s.indexOf(38, i)) == -1) {
            j = s.length();
         }

         int k;
         if ((k = s.indexOf(61, i)) != -1 && k <= j) {
            arraylist.add(s.substring(i, k));
            arraylist.add(s.substring(k + 1, j));
            l = j;
         } else {
            arraylist.add(s.substring(i, j));
            arraylist.add(null);
            l = j;
         }

         l = i = l + 1;
      }

      return arraylist;
   }

   public String spr_u258C__u2534_/* $VF was: spr▌┴ */() {
      if (this.spr_u00A7_ == null) {
         return null;
      }

      int i = this.spr_u2031_.indexOf(63) + 1;
      int j = spr_u246B__u2533_/* $VF was: spr⑫┳ */(this.spr_u2031_, i + 1, this.spr_u2031_.length(), "#");
      return this.spr_u2031_.substring(i, j);
   }

   public String spr_u253D__u2533_/* $VF was: spr┽┳ */() {
      if (this.spr_u00AC_.isEmpty()) {
         return "";
      }

      int i = this.spr_u2019_.length() + 3;
      int j = spr_u246B__u2533_/* $VF was: spr⑫┳ */(this.spr_u2031_, i, this.spr_u2031_.length(), sprxvh.spr_u2156__u201C_/* $VF was: spr⅖“ */("*S"));
      return this.spr_u2031_.substring(i, j);
   }

   public List<String> spr_u257F__u2534_/* $VF was: spr╿┴ */() {
      int i = this.spr_u2031_.indexOf(47, this.spr_u2019_.length() + 3);
      int j = spr_u246B__u2533_/* $VF was: spr⑫┳ */(this.spr_u2031_, i, this.spr_u2031_.length(), sprtci.spr_u2156__u201C_/* $VF was: spr⅖“ */("a\u0019"));
      ArrayList arraylist = new ArrayList();

      int k;
      for (int i1 = k = i; i1 < j; i1 = k) {
         int l = spr_u246B__u2533_/* $VF was: spr⑫┳ */(this.spr_u2031_, ++k, j, "/");
         arraylist.add(this.spr_u2031_.substring(k, l));
         k = l;
      }

      return arraylist;
   }

   static {
      char[] achar = new char[16];
      boolean flag = true;
      achar[0] = '0';
      achar[1] = '1';
      achar[2] = '2';
      achar[3] = '3';
      achar[4] = '4';
      achar[5] = '5';
      achar[6] = '6';
      achar[7] = '7';
      achar[8] = '8';
      achar[9] = '9';
      achar[10] = 'A';
      achar[11] = 'B';
      achar[12] = 'C';
      achar[13] = 'D';
      achar[14] = 'E';
      achar[15] = 'F';
      spr_u2022_ = achar;
   }

   public List<String> spr_u2535__u2534_/* $VF was: spr┵┴ */(String s) {
      if (this.spr_u00A7_ == null) {
         return Collections.emptyList();
      }

      ArrayList arraylist = new ArrayList();
      byte b0 = 0;
      int i = this.spr_u00A7_.size();

      for (byte b1 = b0; b1 < i; b1 = b0) {
         if (s.equals(this.spr_u00A7_.get(b0))) {
            arraylist.add(this.spr_u00A7_.get(b0 + 1));
         }

         b0 += 2;
      }

      return Collections.unmodifiableList(arraylist);
   }

   public String spr_u25D1__u2534_/* $VF was: spr◑┴ */(int i) {
      return this.spr_u00A7_.get(i * 2 + 1);
   }

   @Override
   public int hashCode() {
      return this.spr_u2031_.hashCode();
   }

   public String spr_u250B__u2533_/* $VF was: spr┋┳ */() {
      int i = this.spr_u2031_.indexOf(47, this.spr_u2019_.length() + 3);
      int j = spr_u246B__u2533_/* $VF was: spr⑫┳ */(this.spr_u2031_, i, this.spr_u2031_.length(), sprxvh.spr_u2156__u201C_/* $VF was: spr⅖“ */("/0"));
      return this.spr_u2031_.substring(i, j);
   }

   public sprehq spr_u25A7__u2533_/* $VF was: spr▧┳ */(String s) {
      sprzbq sprzbq;
      return (sprzbq = new sprzbq()).spr_u252A__u2534_/* $VF was: spr┪┴ */(this, s) == spryyp.spr_u201D_ ? sprzbq.spr_u2535__u2013_/* $VF was: spr┵– */() : null;
   }

   @Override
   public boolean equals(Object object) {
      return object instanceof sprehq && ((sprehq)object).spr_u2031_.equals(this.spr_u2031_);
   }

   public String spr_u00A7__u2533_/* $VF was: spr§┳ */() {
      return this.spr_uFEFF__u2014_;
   }

   public String spr_u2519__u2533_/* $VF was: spr┙┳ */(int i) {
      return this.spr_u00A7_.get(i * 2);
   }

   @Override
   public String toString() {
      return this.spr_u2031_;
   }

   public static sprehq spr_u258E__u2533_/* $VF was: spr▎┳ */(URL url) {
      return spr_u251E__u2512_/* $VF was: spr┞┒ */(url.toString());
   }

   public static int spr_u25A1__u2534_/* $VF was: spr□┴ */(String s) {
      if (s.equals("http")) {
         return 80;
      } else {
         return s.equals("https") ? 443 : -1;
      }
   }

   public static void spr_u222B__u2533_/* $VF was: spr∫┳ */(sprhrp sprhrp, String s, int i, int j, boolean k) {
      int i1;
      int l1 = i1 = i;

      while (l1 < j) {
         int l;
         label36: {
            if ((l = s.codePointAt(i1)) == 37 && i1 + 2 < j) {
               int j1 = spr_u215E__u252B_/* $VF was: spr⅞┫ */(s.charAt(i1 + 1));
               int k1 = spr_u215E__u252B_/* $VF was: spr⅞┫ */(s.charAt(i1 + 2));
               if (j1 != -1 && k1 != -1) {
                  int i2 = j1 << 4;
                  i1 += 2;
                  sprhrp.spr_u2592__u00A9_/* $VF was: spr▒© */(i2 + k1);
                  l1 = i1;
                  break label36;
               }
            } else if (l == 43 && k) {
               l1 = i1;
               sprhrp.spr_u2592__u00A9_/* $VF was: spr▒© */(32);
               break label36;
            }

            sprhrp.spr_u251A__u00AE_/* $VF was: spr┚® */(l);
            l1 = i1;
         }

         l1 = i1 = l1 + Character.charCount(l);
      }
   }

   public String spr_u2515__u2533_/* $VF was: spr┕┳ */() {
      if (this.spr_u2046_.isEmpty()) {
         return "";
      }

      int i = this.spr_u2031_.indexOf(58, this.spr_u2019_.length() + 3) + 1;
      int j = this.spr_u2031_.indexOf(64);
      return this.spr_u2031_.substring(i, j);
   }

   public int spr_u2536__u2534_/* $VF was: spr┶┴ */() {
      return this.spr_u00A7_ != null ? this.spr_u00A7_.size() / 2 : 0;
   }

   public static String spr_u2544__u2534_/* $VF was: spr╄┴ */(String s, String s1, boolean i, boolean j, boolean k) {
      return spr_u2593__u2533_/* $VF was: spr▓┳ */(s, 0, s.length(), s1, (boolean)i, (boolean)j, (boolean)k);
   }

   public String spr_u2555__u2533_/* $VF was: spr╕┳ */() {
      return this.spr_u201D_;
   }

   public static int spr_u215E__u252B_/* $VF was: spr⅞┫ */(char i) {
      if (i >= 48 && i <= 57) {
         return i - 48;
      } else if (i >= 97 && i <= 102) {
         return i - 97 + 10;
      } else {
         return i >= 65 && i <= 70 ? i - 65 + 10 : -1;
      }
   }

   public int spr_u2541__u2534_/* $VF was: spr╁┴ */() {
      return this.spr_u2122_;
   }

   public URI spr_u201C__u2533_/* $VF was: spr“┳ */() {
      try {
         String s = this.spr_u2444__u2533_/* $VF was: spr⑄┳ */().spr_u2595__u2533_/* $VF was: spr▕┳ */().toString();
         return new URI(s);
      } catch (URISyntaxException urisyntaxexception) {
         throw new IllegalStateException(
            new StringBuilder().insert(0, sprtci.spr_u2156__u201C_/* $VF was: spr⅖“ */("T1N~L?V7^~[-\u001a?\u001a4[([pT;Npo\fsd\u001a")).append(this.spr_u2031_).toString()
         );
      }
   }

   public static void spr_u250D__u2533_/* $VF was: spr┍┳ */(StringBuilder stringbuilder, List<String> list) {
      int i = 0;
      int j = list.size();

      for (int k = i; k < j; k = i) {
         int l = i;
         stringbuilder.append('/');
         i++;
         stringbuilder.append((String)list.get(l));
      }
   }

   public static String spr_u2551__u2533_/* $VF was: spr║┳ */(String s, boolean i) {
      return spr_u258B__u2534_/* $VF was: spr▋┴ */(s, 0, s.length(), (boolean)i);
   }

   public URL spr_u2589__u2533_/* $VF was: spr▉┳ */() {
      try {
         return new URL(this.spr_u2031_);
      } catch (MalformedURLException malformedurlexception) {
         throw new RuntimeException(malformedurlexception);
      }
   }

   public Set<String> spr_u233A__u2533_/* $VF was: spr⌺┳ */() {
      if (this.spr_u00A7_ == null) {
         return Collections.emptySet();
      }

      LinkedHashSet linkedhashset = new LinkedHashSet();
      byte b0 = 0;
      int i = this.spr_u00A7_.size();

      for (byte b1 = b0; b1 < i; b1 = b0) {
         byte b2 = b0;
         b0 += 2;
         linkedhashset.add(this.spr_u00A7_.get(b2));
      }

      return Collections.unmodifiableSet(linkedhashset);
   }

   public String spr_u25A9__u2534_/* $VF was: spr▩┴ */() {
      return this.spr_u2019_;
   }

   public String spr_u253A__u2533_/* $VF was: spr┺┳ */() {
      return this.spr_u00AC_;
   }

   public String spr_u3004__u2534_/* $VF was: spr〄┴ */() {
      if (this.spr_u201D_ == null) {
         return null;
      }

      int i = this.spr_u2031_.indexOf(35) + 1;
      return this.spr_u2031_.substring(i);
   }

   public List<String> spr_u252E__u2534_/* $VF was: spr┮┴ */() {
      return this.spr_u2018_;
   }

   public static void spr_u2554__u2533_/* $VF was: spr╔┳ */(StringBuilder stringbuilder, List<String> list) {
      byte b0 = 0;
      int i = list.size();

      for (byte b1 = b0; b1 < i; b1 = b0) {
         String s = (String)list.get(b0);
         String s1 = (String)list.get(b0 + 1);
         if (b0 > 0) {
            stringbuilder.append('&');
         }

         stringbuilder.append(s);
         if (s1 != null) {
            stringbuilder.append('=');
            stringbuilder.append(s1);
         }

         b0 += 2;
      }
   }

   public static sprehq spr_u251E__u2512_/* $VF was: spr┞┒ */(String s) {
      sprzbq sprzbq;
      return (sprzbq = new sprzbq()).spr_u252A__u2534_/* $VF was: spr┪┴ */(null, s) == spryyp.spr_u201D_ ? sprzbq.spr_u2535__u2013_/* $VF was: spr┵– */() : null;
   }

   public static void spr_u2543__u2533_/* $VF was: spr╃┳ */(sprhrp sprhrp, String s, int i, int j, String s1, boolean k, boolean l, boolean i1) {
      sprhrp sprhrpx = null;
      int k1;
      int i2 = k1 = i;

      while (i2 < j) {
         int j1;
         label76: {
            label91: {
               j1 = s.codePointAt(k1);
               if (k) {
                  if (j1 == 9 || j1 == 10 || j1 == 12) {
                     break label91;
                  }

                  if (j1 == 13) {
                     i2 = k1;
                     break label76;
                  }
               }

               if (j1 == 43 && l) {
                  sprhrp.spr_u250D__u00AE_/* $VF was: spr┍® */(k ? "+" : sprxvh.spr_u2156__u201C_/* $VF was: spr⅖“ */("6\"Q"));
                  i2 = k1;
                  break label76;
               }

               if (j1 < 32 || j1 == 127 || j1 >= 128 && i1 || s1.indexOf(j1) != -1 || j1 == 37 && !k) {
                  if (sprhrpx == null) {
                     sprhrpx = new sprhrp();
                  }

                  sprhrp sprhrpxx = sprhrpx;
                  sprhrpx.spr_u251A__u00AE_/* $VF was: spr┚® */(j1);

                  while (!sprhrpxx.spr_u2550__u00A9_/* $VF was: spr═© */()) {
                     sprhrpxx = sprhrpx;
                     int l1 = sprhrpx.spr_u2501__u00A9_/* $VF was: spr━© */() & 255;
                     sprhrp.spr_u2592__u00A9_/* $VF was: spr▒© */(37);
                     sprhrp.spr_u2592__u00A9_/* $VF was: spr▒© */(spr_u2022_[l1 >> 4 & 15]);
                     sprhrp.spr_u2592__u00A9_/* $VF was: spr▒© */(spr_u2022_[l1 & 15]);
                  }
               } else {
                  sprhrp.spr_u251A__u00AE_/* $VF was: spr┚® */(j1);
               }
            }

            i2 = k1;
         }

         i2 = k1 = i2 + Character.charCount(j1);
      }
   }

   public int spr_u2542__u2533_/* $VF was: spr╂┳ */() {
      return this.spr_u2018_.size();
   }

   public static String spr_u2593__u2533_/* $VF was: spr▓┳ */(String s, int i, int j, String s1, boolean k, boolean l, boolean i1) {
      int k1;
      int l1 = k1 = i;

      while (l1 < j) {
         int j1;
         if ((j1 = s.codePointAt(k1)) < 32 || j1 == 127 || j1 >= 128 && i1 || s1.indexOf(j1) != -1 || j1 == 37 && !k || j1 == 43 && l) {
            sprhrp sprhrp;
            (sprhrp = new sprhrp()).spr_u2546__u00AE_/* $VF was: spr╆® */(s, i, k1);
            spr_u2543__u2533_/* $VF was: spr╃┳ */(sprhrp, s, k1, j, s1, (boolean)k, (boolean)l, (boolean)i1);
            return sprhrp.spr_u252D__u00A9_/* $VF was: spr┭© */();
         }

         l1 = k1 += Character.charCount(j1);
      }

      return s.substring(i, j);
   }

   private static int spr_u246B__u2533_(String arg0, int arg1, int arg2, String arg3) {
      int var4;
      for(int var10000 = var4 = arg1; var10000 < arg2; var10000 = var4) {
         if (arg3.indexOf(arg0.charAt(var4)) != -1) {
            return var4;
         }

         ++var4;
      }

      return arg2;
   }

   public static /* synthetic */ int spr_u2546__u2534_(String arg0, int arg1, int arg2, String arg3) {
        return sprehq.spr_u246B__u2533_(arg0, arg1, arg2, arg3);
    }

   public static /* synthetic */ String spr_u2529__u2533_(sprehq arg0) {
        return arg0.spr_u2019_;
    }

   public static java.lang.String spr_u25A0__u2533_(com.spire.presentation.packages.sprehq arg0) {
      java.lang.String recoveredValue0 = arg0.spr_uFEFF__u2014_;
      return recoveredValue0;
   }

   public static int spr_u2521__u2534_(com.spire.presentation.packages.sprehq arg0) {
      int recoveredValue0 = arg0.spr_u2122_;
      return recoveredValue0;
   }


   public sprehq(com.spire.presentation.packages.sprzbq arg0, com.spire.presentation.packages.sprpzp arg1) {
      this((com.spire.presentation.packages.sprzbq)(arg0));
      return;
   }

   private sprehq(com.spire.presentation.packages.sprzbq arg0) {
      super();
      java.lang.String recoveredValue0 = ((com.spire.presentation.packages.sprzbq)(arg0)).spr_u2031_;
      this.spr_u2019_ = recoveredValue0;
      java.lang.String recoveredValue1 = ((com.spire.presentation.packages.sprzbq)(arg0)).spr_u00B6_;
      java.lang.String recoveredValue2 = com.spire.presentation.packages.sprehq.spr_u2551__u2533_((java.lang.String)(recoveredValue1), (boolean)(((0 & 1) != 0)));
      this.spr_u00AC_ = recoveredValue2;
      java.lang.String recoveredValue3 = ((com.spire.presentation.packages.sprzbq)(arg0)).spr_u2018_;
      java.lang.String recoveredValue4 = com.spire.presentation.packages.sprehq.spr_u2551__u2533_((java.lang.String)(recoveredValue3), (boolean)(((0 & 1) != 0)));
      this.spr_u2046_ = recoveredValue4;
      java.lang.String recoveredValue5 = ((com.spire.presentation.packages.sprzbq)(arg0)).spr_u203C_;
      this.spr_uFEFF__u2014_ = recoveredValue5;
      int recoveredValue6 = ((com.spire.presentation.packages.sprzbq)(arg0)).spr_u2589__u2534_();
      this.spr_u2122_ = recoveredValue6;
      java.util.List recoveredValue7 = ((com.spire.presentation.packages.sprzbq)(arg0)).spr_u201D_;
      java.util.List recoveredValue8 = this.spr_u2514__u2533_((java.util.List<java.lang.String>)(recoveredValue7), (boolean)(((0 & 1) != 0)));
      this.spr_u2018_ = (java.util.List<java.lang.String>)(recoveredValue8);
      java.util.List recoveredValue9 = ((com.spire.presentation.packages.sprzbq)(arg0)).spr_u2020_;
      if (recoveredValue9 == null) {
         this.spr_u00A7_ = (java.util.List<java.lang.String>)(null);
         java.lang.String recoveredValue10 = ((com.spire.presentation.packages.sprzbq)(arg0)).spr_u201C_;
         if (recoveredValue10 == null) {
            this.spr_u201D_ = null;
            java.lang.String recoveredValue11 = ((com.spire.presentation.packages.sprzbq)(arg0)).toString();
            this.spr_u2031_ = recoveredValue11;
            return;
         } else {
            java.lang.String recoveredValue12 = ((com.spire.presentation.packages.sprzbq)(arg0)).spr_u201C_;
            java.lang.String recoveredValue13 = com.spire.presentation.packages.sprehq.spr_u2551__u2533_((java.lang.String)(recoveredValue12), (boolean)(((0 & 1) != 0)));
            this.spr_u201D_ = recoveredValue13;
            java.lang.String recoveredValue14 = ((com.spire.presentation.packages.sprzbq)(arg0)).toString();
            this.spr_u2031_ = recoveredValue14;
            return;
         }
      } else {
         java.util.List recoveredValue15 = ((com.spire.presentation.packages.sprzbq)(arg0)).spr_u2020_;
         java.util.List recoveredValue16 = this.spr_u2514__u2533_((java.util.List<java.lang.String>)(recoveredValue15), (boolean)(((1 & 1) != 0)));
         this.spr_u00A7_ = (java.util.List<java.lang.String>)(recoveredValue16);
         java.lang.String recoveredValue17 = ((com.spire.presentation.packages.sprzbq)(arg0)).spr_u201C_;
         if (recoveredValue17 == null) {
            this.spr_u201D_ = null;
            java.lang.String recoveredValue18 = ((com.spire.presentation.packages.sprzbq)(arg0)).toString();
            this.spr_u2031_ = recoveredValue18;
            return;
         } else {
            java.lang.String recoveredValue19 = ((com.spire.presentation.packages.sprzbq)(arg0)).spr_u201C_;
            java.lang.String recoveredValue20 = com.spire.presentation.packages.sprehq.spr_u2551__u2533_((java.lang.String)(recoveredValue19), (boolean)(((0 & 1) != 0)));
            this.spr_u201D_ = recoveredValue20;
            java.lang.String recoveredValue21 = ((com.spire.presentation.packages.sprzbq)(arg0)).toString();
            this.spr_u2031_ = recoveredValue21;
            return;
         }
      }
   }

   private java.util.List<java.lang.String> spr_u2514__u2533_(java.util.List<java.lang.String> arg0, boolean arg1) {
      java.util.ArrayList recoveredValue2 = new java.util.ArrayList((int)((((java.util.List)(arg0)).size())));
      java.util.ArrayList recoveredValue3 = recoveredValue2;
      java.util.Iterator recoveredValue4 = ((java.util.List)(arg0)).iterator();
      java.util.Iterator recoveredValue5 = recoveredValue4;
      java.util.Iterator recoveredValue6 = (java.util.Iterator)(recoveredValue4);
      looprecoveredValue7: while (true) {
         boolean recoveredValue8 = ((java.util.Iterator)(recoveredValue6)).hasNext();
         if ((recoveredValue8 ? 1 : 0) == 0) {
            java.util.List recoveredValue9 = java.util.Collections.unmodifiableList((java.util.List)(recoveredValue3));
            return (java.util.List<java.lang.String>)((java.util.List)(recoveredValue9));
         } else {
            java.lang.Object recoveredValue10 = ((java.util.Iterator)(recoveredValue5)).next();
            java.lang.String recoveredValue11 = (java.lang.String)(recoveredValue10);
            java.lang.String recoveredValue12 = recoveredValue11;
            if (recoveredValue12 == null) {
               boolean recoveredValue13 = ((java.util.List)(recoveredValue3)).add((java.lang.Object)(null));
               java.util.Iterator recoveredValue14 = (java.util.Iterator)(recoveredValue5);
               recoveredValue6 = recoveredValue14;
               continue looprecoveredValue7;
            } else {
               java.lang.String recoveredValue15 = com.spire.presentation.packages.sprehq.spr_u2551__u2533_((java.lang.String)(recoveredValue12), (boolean)(arg1));
               boolean recoveredValue16 = ((java.util.List)(recoveredValue3)).add((java.lang.Object)(recoveredValue15));
               java.util.Iterator recoveredValue17 = (java.util.Iterator)(recoveredValue5);
               recoveredValue6 = recoveredValue17;
               continue looprecoveredValue7;
            }
         }
      }
   }
}
