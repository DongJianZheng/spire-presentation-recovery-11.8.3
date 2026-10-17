package com.spire.presentation.packages;

import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.security.SecureRandom;
import java.security.cert.Certificate;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Type;
import java.net.URLConnection;
import java.net.URLEncoder;
import java.text.DateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.net.ssl.KeyManager;

public class sprqgq {
   private sprkgq spr_u2046_;
   private boolean spr_u2122_;
   private DateFormat spr_u2021_;
   private String spr_u2022_;
   private String spr_u00AE_;
   private sprrzp spr_u00A9_;
   private sprieq spr_u2019_;
   private final String spr_u00B6_;
   private KeyManager[] spr_u201C_;
   private Map<String, String> spr_u2018_;
   private String spr_u2020_;
   private String spr_u2026_;
   private InputStream spr_u203C_;
   private String spr_u201D_ = "https://api.e-iceblue.cn";
   private boolean spr_u2031_;

   public sprqgq spr_u2103__u2531_/* $VF was: spr℃┱ */(sprkgq sprkgq) {
      this.spr_u2046_ = sprkgq;
      return this;
   }

   public void spr_u250B__u2531_/* $VF was: spr┋┱ */(sprkaq sprkaq) throws sprseq {
      if (sprkaq.spr_u2591__u2534_/* $VF was: spr░┴ */() == 401 && !this.spr_u2031_) {
         this.spr_u2579__u2531_/* $VF was: spr╹┱ */();
         throw new sprseq(
            sprdcz.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "e\u0014N\u0015\u000b#N\u0000^\u0014X\u0005\u007f\u001e@\u0014EQ\rQy\u0014[\u0014J\u0005\u000b#N\u0000^\u0014X\u0005"
            )
         );
      }
   }

   public String spr_u2243__u2530_/* $VF was: spr≃┰ */(String s, List<sprzaq> list, List<sprzaq> list1) {
      StringBuilder stringbuilder = new StringBuilder();
      List list2;
      if (!this.spr_u2031_) {
         list2 = list;
         stringbuilder.append(this.spr_u201D_).append(this.spr_u2022_).append(s);
      } else {
         stringbuilder.append(this.spr_u2020_).append(s);
         list2 = list;
      }

      if (list2 != null && !list.isEmpty()) {
         String s1 = s.contains(sprbrp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015"))
            ? sprdcz.spr_u2156__u201C_/* $VF was: spr⅖“ */("W")
            : sprbrp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015");
         Iterator iterator = list.iterator();

         while (iterator.hasNext()) {
            sprzaq sprzaqx;
            if ((sprzaqx = (sprzaq)iterator.next()).spr_u2540_/* $VF was: spr╀ */() != null) {
               sprqgq sprqgqx;
               if (s1 != null) {
                  stringbuilder.append(s1);
                  s1 = null;
                  sprqgqx = this;
               } else {
                  stringbuilder.append(sprdcz.spr_u2156__u201C_/* $VF was: spr⅖“ */("W"));
                  sprqgqx = this;
               }

               String s2 = sprqgqx.spr_u2517__u2531_/* $VF was: spr┗┱ */(sprzaqx.spr_u2540_/* $VF was: spr╀ */());
               stringbuilder.append(this.spr_u215C__u2504_/* $VF was: spr⅜┄ */(sprzaqx.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */()))
                  .append("=")
                  .append(this.spr_u215C__u2504_/* $VF was: spr⅜┄ */(s2));
            }
         }
      }

      if (list1 != null && !list1.isEmpty()) {
         String s3 = stringbuilder.toString().contains(sprbrp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015"))
            ? sprdcz.spr_u2156__u201C_/* $VF was: spr⅖“ */("W")
            : sprbrp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015");
         Iterator iterator1 = list1.iterator();

         while (iterator1.hasNext()) {
            sprzaq sprzaq;
            if ((sprzaq = (sprzaq)iterator1.next()).spr_u2540_/* $VF was: spr╀ */() != null) {
               sprqgq sprqgq;
               if (s3 != null) {
                  stringbuilder.append(s3);
                  s3 = null;
                  sprqgq = this;
               } else {
                  stringbuilder.append(sprdcz.spr_u2156__u201C_/* $VF was: spr⅖“ */("W"));
                  sprqgq = this;
               }

               String s4 = sprqgq.spr_u2517__u2531_/* $VF was: spr┗┱ */(sprzaq.spr_u2540_/* $VF was: spr╀ */());
               stringbuilder.append(this.spr_u215C__u2504_/* $VF was: spr⅜┄ */(sprzaq.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */())).append("=").append(s4);
            }
         }
      }

      return stringbuilder.toString();
   }

   public sprqgq spr_u2542__u2531_/* $VF was: spr╂┱ */(int i) {
      this.spr_u2046_.spr_u25A6__u2533_/* $VF was: spr▦┳ */(i, TimeUnit.MILLISECONDS);
      return this;
   }

   public String spr_u2155__u2531_/* $VF was: spr⅕┱ */(String[] astring) {
      if (astring.length != 0 && !astring[0].equals(sprdcz.spr_u2156__u201C_/* $VF was: spr⅖“ */("[\u0004["))) {
         String[] astring1 = astring;
         int i = astring.length;

         int j;
         for (int k = j = 0; k < i; k = ++j) {
            String s = astring1[j];
            if (this.spr_u3181__u2531_/* $VF was: sprㆁ┱ */(s)) {
               return s;
            }
         }

         return astring[0];
      } else {
         return sprbrp.spr_u2156__u201C_/* $VF was: spr⅖“ */("]ZLFUI]^UER\u0005VYSD");
      }
   }

   public boolean spr_u3181__u2531_/* $VF was: sprㆁ┱ */(String s) {
      String s1 = sprdcz.spr_u2156__u201C_/* $VF was: spr⅖“ */(
         "\u0003NBXuYJ\u0001[\u001dB\u0012J\u0005B\u001eE^A\u0002D\u001fW*uJ\u0004Q\",\u0000^p/\u0010^\u000bxvZpZv\u001bX\u001eEXpQ\",\u0001Y\u0010_\u0001X\u0014U"
      );
      return s != null && (s.matches(s1) || s.equals(sprbrp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000\u0013\u0000")));
   }

   public InputStream spr_u2583__u2531_/* $VF was: spr▃┱ */() {
      return this.spr_u203C_;
   }

   public sprqgq spr_u2580__u2531_/* $VF was: spr▀┱ */(sprrzp sprrzp) {
      this.spr_u00A9_ = sprrzp;
      return this;
   }

   public sprqgq(sprieq sprieq) {
      this.spr_u2022_ = "/v1/chatgpt";
      this.spr_u2020_ = "https://api.e-iceblue.cn";
      this.spr_u00AE_ = null;
      this.spr_u2018_ = new HashMap<>();
      this.spr_u2026_ = null;
      this.spr_u2031_ = false;
      this.spr_u00B6_ = "-----------------------------28947758029299";
      this.spr_u2046_ = new sprkgq();
      this.spr_u2122_ = true;
      this.spr_u00A9_ = new sprrzp();
      this.spr_u2536__u2531_/* $VF was: spr┶┱ */(sprdcz.spr_u2156__u201C_/* $VF was: spr⅖“ */("x\u0006J\u0016L\u0014Y\\h\u001eO\u0014L\u0014E^\u001a_\u001b_\u001b^A\u0010]\u0010"));
      this.spr_u2158__u2531_/* $VF was: spr⅘┱ */(sprieq);
   }

   public KeyManager[] spr_u2555__u2530_/* $VF was: spr╕┰ */() {
      return this.spr_u201C_;
   }

   public String spr_u2102__u2531_/* $VF was: sprℂ┱ */(String[] astring) {
      if (astring.length == 0) {
         return sprbrp.spr_u2156__u201C_/* $VF was: spr⅖“ */("]ZLFUI]^UER\u0005VYSD");
      }

      String[] astring1 = astring;
      int i = astring.length;

      int j;
      for (int k = j = 0; k < i; k = ++j) {
         String s = astring1[j];
         if (this.spr_u3181__u2531_/* $VF was: sprㆁ┱ */(s)) {
            return s;
         }
      }

      return sprvhq.spr_u2018__u2530_/* $VF was: spr‘┰ */(astring, ",");
   }

   public sprbeq spr_u21A0__u2530_/* $VF was: spr↠┰ */(Object object, String s) throws sprseq {
      if (object instanceof byte[]) {
         return sprbeq.spr_u203C__u2536_/* $VF was: spr‼┶ */(sprmiq.spr_u251E__u2512_/* $VF was: spr┞┒ */(s), (byte[])object);
      }

      if (object instanceof File) {
         return sprbeq.spr_u253E__u2534_/* $VF was: spr┾┴ */(sprmiq.spr_u251E__u2512_/* $VF was: spr┞┒ */(s), (File)object);
      }

      if (this.spr_u3181__u2531_/* $VF was: sprㆁ┱ */(s)) {
         String s1;
         String s2;
         if (object != null) {
            s1 = this.spr_u00A9_.spr_uFEFF__u2014__u2122_/* $VF was: spr﻿—™ */(object);
            s2 = s;
         } else {
            s1 = "";
            s2 = s;
         }

         return sprbeq.spr_u2121__u2536_/* $VF was: spr℡┶ */(sprmiq.spr_u251E__u2512_/* $VF was: spr┞┒ */(s2), s1);
      } else {
         throw new sprseq(
            new StringBuilder()
               .insert(0, sprdcz.spr_u2156__u201C_/* $VF was: spr⅖“ */("h\u001eE\u0005N\u001f_Q_\b[\u0014\u000bS"))
               .append(s)
               .append(sprbrp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001e\nUY\u001cDS^\u001cYIZLEN^YN"))
               .toString()
         );
      }
   }

   public sprqgq spr_u244A__u2531_/* $VF was: spr⑊┱ */(String s, String s1) {
      this.spr_u2018_.put(s, s1);
      return this;
   }

   public File spr_u2446__u2530_/* $VF was: spr⑆┰ */(sprkaq sprkaq) throws IOException {
      String s = null;
      String s1;
      Matcher matcher;
      if ((s1 = sprkaq.spr_u2540__u2533_/* $VF was: spr╀┳ */(sprdcz.spr_u2156__u201C_/* $VF was: spr⅖“ */("2D\u001f_\u0014E\u0005\u00065B\u0002[\u001eX\u0018_\u0018D\u001f"))) != null
         && !"".equals(s1)
         && (matcher = Pattern.compile(sprbrp.spr_u2156__u201C_/* $VF was: spr⅖“ */("LUFYD]GY\u0017g\r\u001ew\u0003\u0002gt\u001b\b`Ya\u0001\u0015q\u001b\ba\u0015"))
               .matcher(s1))
            .find()) {
         s = this.spr_u2122__u2530_/* $VF was: spr™┰ */(matcher.group(1));
      }

      String s3 = null;
      String s2;
      sprqgq sprqgq;
      if (s == null) {
         s2 = sprdcz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015D\u0006E\u001dD\u0010O\\");
         s3 = "";
         sprqgq = this;
      } else {
         int i;
         String s4;
         if ((i = s.lastIndexOf(".")) == -1) {
            s4 = s2 = new StringBuilder().insert(0, s).append("-").toString();
         } else {
            s2 = new StringBuilder().insert(0, s.substring(0, i)).append("-").toString();
            s3 = s.substring(i);
            s4 = s2;
         }

         if (s4.length() < 3) {
            s2 = sprbrp.spr_u2156__u201C_/* $VF was: spr⅖“ */("NS]RFSKX\u0007");
         }

         sprqgq = this;
      }

      return sprqgq.spr_u2026_ == null ? File.createTempFile(s2, s3) : File.createTempFile(s2, s3, new File(this.spr_u2026_));
   }

   public int spr_u2449__u2502_/* $VF was: spr⑉│ */() {
      return this.spr_u2046_.spr_u2449__u2502_/* $VF was: spr⑉│ */();
   }

   public sprrzp spr_u2519__u2531_/* $VF was: spr┙┱ */() {
      return this.spr_u00A9_;
   }

   public String spr_u2122__u2530_/* $VF was: spr™┰ */(String s) {
      return s.replaceAll(sprdcz.spr_u2156__u201C_/* $VF was: spr⅖“ */("_\u0001*\u0004-w,"), "");
   }

   public void spr_u2550__u2531_/* $VF was: spr═┱ */(Map<String, String> map, sprcbq sprcbq) {
      Iterator iterator;
      for (Iterator iterator1 = iterator = map.entrySet().iterator(); iterator1.hasNext(); iterator1 = iterator) {
         Entry entry = (Entry)iterator.next();
         sprcbq.spr_u2500__u2534_/* $VF was: spr─┴ */((String)entry.getKey(), this.spr_u2517__u2531_/* $VF was: spr┗┱ */(entry.getValue()));
      }

      for (Entry entry1 : this.spr_u2018_.entrySet()) {
         if (!map.containsKey(entry1.getKey())) {
            sprcbq.spr_u2500__u2534_/* $VF was: spr─┴ */((String)entry1.getKey(), this.spr_u2517__u2531_/* $VF was: spr┗┱ */(entry1.getValue()));
         }
      }
   }

   public static byte[] spr_u253C__u2531_/* $VF was: spr┼┱ */(InputStream inputstream) {
      ByteArrayInputStream bytearrayinputstream;
      byte[] abyte1 = new byte[(bytearrayinputstream = (ByteArrayInputStream)inputstream).available()];
      boolean flag = true;
      byte[] abyte = abyte1;

      try {
         bytearrayinputstream.read(abyte);
         return abyte;
      } catch (IOException ioexception) {
         ioexception.printStackTrace();
         return abyte;
      }
   }

   public <T> T spr_u2556__u2530_/* $VF was: spr╖┰ */(sprkaq sprkaq, Type type) throws sprseq {
      this.spr_u250B__u2531_/* $VF was: spr┋┱ */(sprkaq);
      if (sprkaq.spr_u2545__uFEFF__u2014_/* $VF was: spr╅﻿— */()) {
         if (type != null && sprkaq.spr_u2591__u2534_/* $VF was: spr░┴ */() != 204) {
            return this.spr_u203C__u2530_/* $VF was: spr‼┰ */(sprkaq, type);
         }

         if (sprkaq.spr_u21C6__u00AE_/* $VF was: spr⇆® */() != null) {
            try {
               sprkaq.spr_u21C6__u00AE_/* $VF was: spr⇆® */().close();
            } catch (IOException ioexception) {
               throw new sprseq(
                  sprkaq.spr_u21A0__u2533_/* $VF was: spr↠┳ */(),
                  ioexception,
                  sprkaq.spr_u2591__u2534_/* $VF was: spr░┴ */(),
                  sprkaq.spr_u2546__u2533_/* $VF was: spr╆┳ */().spr_uFE3C__u2533_/* $VF was: spr︼┳ */()
               );
            }
         }

         return null;
      } else {
         String s = null;
         sprkaq sprkaqx;
         if (sprkaq.spr_u21C6__u00AE_/* $VF was: spr⇆® */() != null) {
            try {
               s = sprkaq.spr_u21C6__u00AE_/* $VF was: spr⇆® */().spr_u2529__u2536_/* $VF was: spr┩┶ */();
            } catch (IOException ioexception1) {
               throw new sprseq(
                  sprkaq.spr_u21A0__u2533_/* $VF was: spr↠┳ */(),
                  ioexception1,
                  sprkaq.spr_u2591__u2534_/* $VF was: spr░┴ */(),
                  sprkaq.spr_u2546__u2533_/* $VF was: spr╆┳ */().spr_uFE3C__u2533_/* $VF was: spr︼┳ */()
               );
            }

            sprkaqx = sprkaq;
         } else {
            sprkaqx = sprkaq;
         }

         if (sprkaqx.spr_u2591__u2534_/* $VF was: spr░┴ */() != 500) {
            throw new sprseq(
               new StringBuilder().insert(0, sprkaq.spr_u21A0__u2533_/* $VF was: spr↠┳ */()).append(":").append(s).toString(),
               sprkaq.spr_u2591__u2534_/* $VF was: spr░┴ */(),
               sprkaq.spr_u2546__u2533_/* $VF was: spr╆┳ */().spr_uFE3C__u2533_/* $VF was: spr︼┳ */(),
               s
            );
         } else {
            throw new sprseq(
               sprkaq.spr_u21A0__u2533_/* $VF was: spr↠┳ */(), sprkaq.spr_u2591__u2534_/* $VF was: spr░┴ */(), sprkaq.spr_u2546__u2533_/* $VF was: spr╆┳ */().spr_uFE3C__u2533_/* $VF was: spr︼┳ */(), s
            );
         }
      }
   }

   public int spr_u232E__u2502_/* $VF was: spr⌮│ */() {
      return this.spr_u2046_.spr_u232E__u2502_/* $VF was: spr⌮│ */();
   }

   public sprbeq spr_u252A__u2531_/* $VF was: spr┪┱ */(Map<String, Object> map) {
      sprwbq sprwbq = new sprwbq();

      Iterator iterator;
      for (Iterator iterator1 = iterator = map.entrySet().iterator(); iterator1.hasNext(); iterator1 = iterator) {
         Entry entry = (Entry)iterator.next();
         sprwbq.spr_u2533__u2444_/* $VF was: spr┳⑄ */((String)entry.getKey(), this.spr_u2517__u2531_/* $VF was: spr┗┱ */(entry.getValue()));
      }

      return sprwbq.spr_u2535__u2013_/* $VF was: spr┵– */();
   }

   public sprqgq spr_u2536__u2530_/* $VF was: spr┶┰ */(String s) {
      this.spr_u2022_ = s;
      return this;
   }

   public String spr_u232C__u00AE_/* $VF was: spr⌬® */() {
      return this.spr_u201D_;
   }

   public void spr_u2579__u2531_/* $VF was: spr╹┱ */() throws sprseq {
      try {
         if (null != this.spr_u2020_ && !"".equals(this.spr_u2020_)) {
            HashMap hashmap;
            (hashmap = new HashMap())
               .put(
                  sprbrp.spr_u2156__u201C_/* $VF was: spr⅖“ */("[X]DHuHSLO"),
                  sprdcz.spr_u2156__u201C_/* $VF was: spr⅖“ */("H\u001dB\u0014E\u0005t\u0012Y\u0014O\u0014E\u0005B\u0010G\u0002")
               );
            hashmap.put(sprbrp.spr_u2156__u201C_/* $VF was: spr⅖“ */("IPCYDHuUN"), this.spr_u21A0__u00A7_/* $VF was: spr↠§ */().spr_u253F__u00AE_/* $VF was: spr┿® */());
            hashmap.put(
               sprdcz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012G\u0018N\u001f_.X\u0014H\u0003N\u0005"), this.spr_u21A0__u00A7_/* $VF was: spr↠§ */().spr_u2589__u00A9_/* $VF was: spr▉© */()
            );
            HashMap hashmap1;
            (hashmap1 = new HashMap()).put("Content-Type", sprbrp.spr_u2156__u201C_/* $VF was: spr⅖“ */("KLZPC_KHCSD\u0013R\u0011]K]\u0011LSXQ\u0007IXPORISNYN"));
            this.spr_u2031_ = true;
            sprecq sprecq = this.spr_u2530__u2530_/* $VF was: spr┰┰ */(
               sprdcz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004\u0012D\u001fE\u0014H\u0005\u0004\u0005D\u001aN\u001f"),
               sprbrp.spr_u2156__u201C_/* $VF was: spr⅖“ */("leo~"),
               new ArrayList<>(),
               new ArrayList<>(),
               null,
               hashmap1,
               hashmap,
               null,
               null
            );
            sprmzp sprmzp = this.spr_u2046_.spr_u2046__u2533_/* $VF was: spr⁆┳ */(sprecq);
            sprrfq sprrfq = this.spr_u2526__u2530_/* $VF was: spr┦┰ */(sprmzp, new sprebq(this).spr_u2583_/* $VF was: spr▃ */());
            this.spr_u25A4__u2531_/* $VF was: spr▤┱ */(((spradq)sprrfq.spr_u2534__u00AE_/* $VF was: spr┴® */()).spr_u2531__u00AE_/* $VF was: spr┱® */());
            this.spr_u2031_ = false;
         } else {
            this.spr_u25A4__u2531_/* $VF was: spr▤┱ */("");
         }
      } catch (Exception exception) {
         throw new sprseq(exception);
      }
   }

   public sprecq spr_u2530__u2530_/* $VF was: spr┰┰ */(
      String s,
      String s1,
      List<sprzaq> list,
      List<sprzaq> list1,
      Object object,
      Map<String, String> map,
      Map<String, Object> map1,
      Map<String, sprkyp> map2,
      sprfka sprfka
   ) throws sprseq {
      if (!this.spr_u2031_) {
         this.spr_u2508__u2531_/* $VF was: spr┈┱ */(map);
      }

      String s2 = this.spr_u2243__u2530_/* $VF was: spr≃┰ */(s, list, list1);
      sprcbq sprcbq = new sprcbq().spr_u215D__u2534_/* $VF was: spr⅝┴ */(s2);
      this.spr_u2550__u2531_/* $VF was: spr═┱ */(map, sprcbq);
      String s3;
      if ((s3 = (String)map.get("Content-Type")) == null) {
         s3 = sprdcz.spr_u2156__u201C_/* $VF was: spr⅖“ */("J\u0001[\u001dB\u0012J\u0005B\u001eE^A\u0002D\u001f");
      }

      sprbeq sprbeq;
      sprfka sprfkax;
      if (!sprfwp.spr_u3181__u2536_/* $VF was: sprㆁ┶ */(s1)) {
         sprbeq = null;
         sprfkax = sprfka;
      } else if (sprbrp.spr_u2156__u201C_/* $VF was: spr⅖“ */("KLZPC_KHCSD\u0013R\u0011]K]\u0011LSXQ\u0007IXPORISNYN").equals(s3)) {
         sprbeq = this.spr_u252A__u2531_/* $VF was: spr┪┱ */(map1);
         sprfkax = sprfka;
      } else if (sprdcz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001c^\u001d_\u0018[\u0010Y\u0005\u0004\u0017D\u0003F\\O\u0010_\u0010").equals(s3)) {
         sprbeq = this.spr_u2503__u2531_/* $VF was: spr┃┱ */(map1);
         sprfkax = sprfka;
      } else if (object == null) {
         if (sprbrp.spr_u2156__u201C_/* $VF was: spr⅖“ */("xopoho").equals(s1)) {
            sprbeq = null;
            sprfkax = sprfka;
         } else {
            sprbeq = com.spire.presentation.packages.sprbeq.spr_u2121__u2536_/* $VF was: spr℡┶ */(sprmiq.spr_u251E__u2512_/* $VF was: spr┞┒ */(s3), "");
            sprfkax = sprfka;
         }
      } else {
         sprbeq = this.spr_u21A0__u2530_/* $VF was: spr↠┰ */(object, s3);
         sprfkax = sprfka;
      }

      if (sprfkax != null && sprbeq != null) {
         sprpaq sprpaq = new sprpaq(sprbeq, sprfka);
         return sprcbq.spr_u252C__u2534_/* $VF was: spr┬┴ */(s1, sprpaq).spr_u2535__u2013_/* $VF was: spr┵– */();
      } else {
         return sprcbq.spr_u252C__u2534_/* $VF was: spr┬┴ */(s1, sprbeq).spr_u2535__u2013_/* $VF was: spr┵– */();
      }
   }

   public int spr_u2539__u2533_/* $VF was: spr┹┳ */() {
      return this.spr_u2046_.spr_u2539__u2533_/* $VF was: spr┹┳ */();
   }

   public void spr_u2158__u2531_/* $VF was: spr⅘┱ */(sprieq sprieq) {
      this.spr_u2019_ = sprieq;
   }

   public String spr_u2544__u2530_/* $VF was: spr╄┰ */(File file1) {
      String s;
      return (s = URLConnection.guessContentTypeFromName(file1.getName())) == null ? "application/octet-stream" : s;
   }

   public String spr_u2531__u00AE_/* $VF was: spr┱® */() {
      return this.spr_u00AE_;
   }

   public sprieq spr_u21A0__u00A7_/* $VF was: spr↠§ */() {
      return this.spr_u2019_;
   }

   public File spr_u2545__u2531_/* $VF was: spr╅┱ */(sprkaq sprkaq) throws sprseq {
      try {
         File file1;
         sprhla sprhla;
         (sprhla = sprvwp.spr_u2595__u252B_/* $VF was: spr▕┫ */(sprvwp.spr_u2444__u00AE_/* $VF was: spr⑄® */(file1 = this.spr_u2446__u2530_/* $VF was: spr⑆┰ */(sprkaq))))
            .spr_u2579__u00AE_/* $VF was: spr╹® */(sprkaq.spr_u21C6__u00AE_/* $VF was: spr⇆® */().spr_u2508__u2536_/* $VF was: spr┈┶ */());
         sprhla.close();
         return file1;
      } catch (IOException ioexception) {
         throw new sprseq(ioexception);
      }
   }

   public boolean spr_u2502__u2531_/* $VF was: spr│┱ */() {
      return this.spr_u2122_;
   }

   public sprkgq spr_u2543__u2531_/* $VF was: spr╃┱ */() {
      return this.spr_u2046_;
   }

   public sprmzp spr_u2530__u2531_/* $VF was: spr┰┱ */(
      String s,
      sprshq sprshq,
      List<sprzaq> list,
      List<sprzaq> list1,
      Object object,
      Map<String, String> map,
      Map<String, Object> map1,
      Map<String, sprkyp> map2,
      String[] astring,
      sprfka sprfka
   ) throws sprseq {
      sprecq sprecq = this.spr_u2530__u2530_/* $VF was: spr┰┰ */(s, sprshq.name(), list, list1, object, map, map1, map2, sprfka);
      this.spr_u25A1__u2501_/* $VF was: spr□━ */(100000);
      this.spr_u2022__u2502_/* $VF was: spr•│ */(100000);
      this.spr_u2542__u2531_/* $VF was: spr╂┱ */(100000);
      return this.spr_u2046_.spr_u2046__u2533_/* $VF was: spr⁆┳ */(sprecq);
   }

   public <T> sprrfq<T> spr_u2518__u2530_/* $VF was: spr┘┰ */(sprmzp sprmzp) throws sprseq {
      return this.spr_u2526__u2530_/* $VF was: spr┦┰ */(sprmzp, null);
   }

   public sprqgq spr_u2551__u00AE_/* $VF was: spr║® */(String s) {
      this.spr_u2020_ = s;
      return this;
   }

   public String spr_uFEFF__u2014__u2122_/* $VF was: spr﻿—™ */(Object object) throws sprseq {
      try {
         return object != null ? new sprrzp().spr_uFEFF__u2014__u2122_/* $VF was: spr﻿—™ */(object) : null;
      } catch (Exception exception) {
         throw new sprseq(500, exception.getMessage());
      }
   }

   public sprqgq spr_u25A4__u2531_/* $VF was: spr▤┱ */(String s) {
      this.spr_u00AE_ = s;
      return this;
   }

   public <T> sprrfq<T> spr_u2526__u2530_/* $VF was: spr┦┰ */(sprmzp sprmzp, Type type) throws sprseq {
      try {
         sprkaq sprkaq = sprmzp.spr_u2513__u2534_/* $VF was: spr┓┴ */();
         Object object = this.spr_u2556__u2530_/* $VF was: spr╖┰ */(sprkaq, type);
         return new sprrfq<>(sprkaq.spr_u2591__u2534_/* $VF was: spr░┴ */(), sprkaq.spr_u2546__u2533_/* $VF was: spr╆┳ */().spr_uFE3C__u2533_/* $VF was: spr︼┳ */(), (T)object);
      } catch (IOException ioexception) {
         throw new sprseq(ioexception);
      }
   }

   public <T> T spr_u203C__u2530_/* $VF was: spr‼┰ */(sprkaq sprkaq, Type type) throws sprseq {
      if (sprkaq != null && type != null) {
         if (sprdcz.spr_u2156__u201C_/* $VF was: spr⅖“ */("I\b_\u0014p,").equals(type.toString())) {
            try {
               return (T)sprkaq.spr_u21C6__u00AE_/* $VF was: spr⇆® */().spr_u2580__u2536_/* $VF was: spr▀┶ */();
            } catch (IOException ioexception) {
               throw new sprseq(ioexception);
            }
         } else {
            if (type.equals(File.class)) {
               return (T)this.spr_u2545__u2531_/* $VF was: spr╅┱ */(sprkaq);
            }

            String s;
            try {
               if (sprkaq.spr_u21C6__u00AE_/* $VF was: spr⇆® */() != null) {
                  s = sprkaq.spr_u21C6__u00AE_/* $VF was: spr⇆® */().spr_u2529__u2536_/* $VF was: spr┩┶ */();
               } else {
                  s = null;
               }
            } catch (IOException ioexception1) {
               throw new sprseq(ioexception1);
            }

            if (s != null && !"".equals(s)) {
               String s1;
               if ((s1 = sprkaq.spr_u2546__u2533_/* $VF was: spr╆┳ */().spr_u251A_/* $VF was: spr┚ */("Content-Type")) == null) {
                  s1 = sprbrp.spr_u2156__u201C_/* $VF was: spr⅖“ */("]ZLFUI]^UER\u0005VYSD");
               }

               if (this.spr_u3181__u2531_/* $VF was: sprㆁ┱ */(s1)) {
                  return this.spr_u00A9_.spr_u2504__u2531_/* $VF was: spr┄┱ */(s, type);
               } else if (type.equals(String.class)) {
                  return (T)s;
               } else {
                  throw new sprseq(
                     new StringBuilder()
                        .insert(0, sprdcz.spr_u2156__u201C_/* $VF was: spr⅖“ */("h\u001eE\u0005N\u001f_Q_\b[\u0014\u000bS"))
                        .append(s1)
                        .append(sprbrp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\b\u001cCO\nREH\nO_LZSXHOX\nZEN\nHSLO\u0006\n"))
                        .append(type)
                        .toString(),
                     sprkaq.spr_u2591__u2534_/* $VF was: spr░┴ */(),
                     sprkaq.spr_u2546__u2533_/* $VF was: spr╆┳ */().spr_uFE3C__u2533_/* $VF was: spr︼┳ */(),
                     s
                  );
               }
            } else {
               return null;
            }
         }
      } else {
         return null;
      }
   }

   public sprqgq spr_u25A1__u2501_/* $VF was: spr□━ */(int i) {
      this.spr_u2046_.spr_u2517__u2533_/* $VF was: spr┗┳ */(i, TimeUnit.MILLISECONDS);
      return this;
   }

   public sprqgq spr_u2339__u2530_/* $VF was: spr⌹┰ */(KeyManager[] akeymanager) {
      this.spr_u201C_ = akeymanager;
      this.spr_u2021__u2530_/* $VF was: spr‡┰ */();
      return this;
   }

   public List<sprzaq> spr_u2156__u2531_/* $VF was: spr⅖┱ */(String s, Object object) {
      ArrayList arraylist = new ArrayList();
      if (s != null && !s.isEmpty() && object != null && !(object instanceof Collection)) {
         arraylist.add(new sprzaq(s, this.spr_u2517__u2531_/* $VF was: spr┗┱ */(object)));
         return arraylist;
      } else {
         return arraylist;
      }
   }

   public String spr_u2513__u2531_/* $VF was: spr┓┱ */() {
      return this.spr_u2022_;
   }

   public sprkyp spr_u25A0__u2531_/* $VF was: spr■┱ */(String s, InputStream inputstream, String s1) {
      return sprkyp.spr_u2247__u2530_/* $VF was: spr≇┰ */(s, spr_u253C__u2531_/* $VF was: spr┼┱ */(inputstream), s1);
   }

   public List<sprzaq> spr_u2505__u2531_/* $VF was: spr┅┱ */(String s, String s1, Collection collection) {
      ArrayList arraylist = new ArrayList();
      if (s1 != null && !s1.isEmpty() && collection != null && !collection.isEmpty()) {
         if (sprdcz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001c^\u001d_\u0018").equals(s)) {
            Iterator iterator1;
            Iterator iterator2 = iterator1 = collection.iterator();

            while (iterator2.hasNext()) {
               iterator2 = iterator1;
               Object object1 = iterator1.next();
               arraylist.add(new sprzaq(s1, this.spr_u215C__u2504_/* $VF was: spr⅜┄ */(this.spr_u2517__u2531_/* $VF was: spr┗┱ */(object1))));
            }

            return arraylist;
         } else {
            String s2 = ",";
            if (sprbrp.spr_u2156__u201C_/* $VF was: spr⅖“ */("YO\\").equals(s)) {
               s2 = this.spr_u215C__u2504_/* $VF was: spr⅜┄ */(" ");
            } else if (sprdcz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0005X\u0007").equals(s)) {
               s2 = this.spr_u215C__u2504_/* $VF was: spr⅜┄ */(sprbrp.spr_u2156__u201C_/* $VF was: spr⅖“ */("#"));
            } else if (sprdcz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0001B\u0001N\u0002").equals(s)) {
               s2 = this.spr_u215C__u2504_/* $VF was: spr⅜┄ */("|");
            }

            StringBuilder stringbuilder = new StringBuilder();
            Iterator iterator;
            Iterator iterator3 = iterator = collection.iterator();

            while (iterator3.hasNext()) {
               iterator3 = iterator;
               Object object = iterator.next();
               stringbuilder.append(s2);
               stringbuilder.append(this.spr_u215C__u2504_/* $VF was: spr⅜┄ */(this.spr_u2517__u2531_/* $VF was: spr┗┱ */(object)));
            }

            arraylist.add(new sprzaq(s1, stringbuilder.substring(s2.length())));
            return arraylist;
         }
      } else {
         return arraylist;
      }
   }

   public String spr_u2539__u00AE_/* $VF was: spr┹® */() {
      return this.spr_u2020_;
   }

   public sprqgq spr_u2536__u2531_/* $VF was: spr┶┱ */(String s) {
      this.spr_u244A__u2531_/* $VF was: spr⑊┱ */(sprbrp.spr_u2156__u201C_/* $VF was: spr⅖“ */("iYYX\u0011k[OR^"), s);
      return this;
   }

   public sprbeq spr_u2503__u2531_/* $VF was: spr┃┱ */(Map<String, Object> map) {
      sprteq sprteq = new sprteq("-----------------------------28947758029299").spr_u2502__u2533_/* $VF was: spr│┳ */(com.spire.presentation.packages.sprteq.spr_u203C_);
      Iterator iterator = map.entrySet().iterator();

      while (iterator.hasNext()) {
         Entry entry;
         if ((entry = (Entry)iterator.next()).getValue() instanceof File) {
            File file1;
            if ((file1 = (File)entry.getValue()).length() > 10485760L) {
               throw new sprawja(sprdcz.spr_u2156__u201C_/* $VF was: spr⅖“ */("X\u0005Y\u0014J\u001c\u000b\u0002B\u000bNQ\u0015Q\u001aAf3"));
            }

            String[] astring2 = new String[2];
            boolean flag2 = true;
            astring2[0] = sprbrp.spr_u2156__u201C_/* $VF was: spr⅖“ */("iSDHOR^\u0011nUYLEOCHCSD");
            boolean flag3 = true;
            astring2[1] = sprdcz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017D\u0003F\\O\u0010_\u0010\u0010QE\u0010F\u0014\u0016S")
               + (String)entry.getKey()
               + sprbrp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\b\u0007\nZCPORKQO\u0001\b")
               + file1.getName()
               + sprdcz.spr_u2156__u201C_/* $VF was: spr⅖“ */("S");
            sprycq sprycqxx = sprycq.spr_u2594__u2533_/* $VF was: spr▔┳ */(astring2);
            sprmiq sprmiqx = sprmiq.spr_u251E__u2512_/* $VF was: spr┞┒ */(this.spr_u2544__u2530_/* $VF was: spr╄┰ */(file1));
            sprteq.spr_u2528__u2533_/* $VF was: spr┨┳ */(sprycqxx, sprbeq.spr_u253E__u2534_/* $VF was: spr┾┴ */(sprmiqx, file1));
         } else if (entry.getValue() instanceof sprkyp) {
            sprkyp sprkyp;
            if ((sprkyp = (sprkyp)entry.getValue()).spr_u2534__u00AE_/* $VF was: spr┴® */().length > 10485760) {
               throw new sprawja(sprbrp.spr_u2156__u201C_/* $VF was: spr⅖“ */("O^NO]G\u001cYUPY\n\u0002\n\r\u001aqh"));
            }

            String[] astring = new String[2];
            boolean flag = true;
            astring[0] = sprdcz.spr_u2156__u201C_/* $VF was: spr⅖“ */("2D\u001f_\u0014E\u0005\u00065B\u0002[\u001eX\u0018_\u0018D\u001f");
            astring[1] = new StringBuilder()
               .insert(0, sprbrp.spr_u2156__u201C_/* $VF was: spr⅖“ */("LSXQ\u0007XKHK\u0007\nRKQO\u0001\b"))
               .append((String)entry.getKey())
               .append(sprdcz.spr_u2156__u201C_/* $VF was: spr⅖“ */("S\u0010QM\u0018G\u0014E\u0010F\u0014\u0016S"))
               .append(new File(sprkyp.spr_u2509__u2021_/* $VF was: spr┉‡ */()).getName())
               .append(sprbrp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\b"))
               .append("\n")
               .append(sprdcz.spr_u2156__u201C_/* $VF was: spr⅖“ */("h\u001eE\u0005N\u001f_\\\u007f\b[\u0014\u0011Q"))
               .append(
                  sprkyp.spr_u322C__u20DD__uFEFF__u2014_/* $VF was: spr㈬⃝﻿— */() == null
                     ? sprbrp.spr_u2156__u201C_/* $VF was: spr⅖“ */("KLZPC_KHCSD\u0013E_^Y^\u0011YHXYKQ\u0011")
                     : sprkyp.spr_u322C__u20DD__uFEFF__u2014_/* $VF was: spr㈬⃝﻿— */()
               )
               .toString();
            sprycq sprycq = com.spire.presentation.packages.sprycq.spr_u2594__u2533_/* $VF was: spr▔┳ */(astring);
            sprmiq sprmiq = com.spire.presentation.packages.sprmiq.spr_u251E__u2512_/* $VF was: spr┞┒ */(this.spr_u2544__u2530_/* $VF was: spr╄┰ */(new File(sprkyp.spr_u2509__u2021_/* $VF was: spr┉‡ */())));
            sprteq.spr_u2528__u2533_/* $VF was: spr┨┳ */(sprycq, sprbeq.spr_u203C__u2536_/* $VF was: spr‼┶ */(sprmiq, sprkyp.spr_u2534__u00AE_/* $VF was: spr┴® */()));
         } else {
            String[] astring1 = new String[2];
            boolean flag1 = true;
            astring1[0] = sprdcz.spr_u2156__u201C_/* $VF was: spr⅖“ */("2D\u001f_\u0014E\u0005\u00065B\u0002[\u001eX\u0018_\u0018D\u001f");
            astring1[1] = new StringBuilder()
               .insert(0, sprbrp.spr_u2156__u201C_/* $VF was: spr⅖“ */("LSXQ\u0007XKHK\u0007\nRKQO\u0001\b"))
               .append((String)entry.getKey())
               .append(sprdcz.spr_u2156__u201C_/* $VF was: spr⅖“ */("S"))
               .toString();
            sprycq sprycqx = sprycq.spr_u2594__u2533_/* $VF was: spr▔┳ */(astring1);
            sprteq.spr_u2528__u2533_/* $VF was: spr┨┳ */(sprycqx, sprbeq.spr_u2121__u2536_/* $VF was: spr℡┶ */(null, this.spr_u2517__u2531_/* $VF was: spr┗┱ */(entry.getValue())));
         }
      }

      return sprteq.spr_u2535__u2013_/* $VF was: spr┵– */();
   }

   public sprqgq spr_u2022__u2502_/* $VF was: spr•│ */(int i) {
      this.spr_u2046_.spr_u2542__u2534_/* $VF was: spr╂┴ */(i, TimeUnit.MILLISECONDS);
      return this;
   }

   public sprqgq spr_u2584__u2531_/* $VF was: spr▄┱ */(InputStream inputstream) {
      this.spr_u203C_ = inputstream;
      this.spr_u2021__u2530_/* $VF was: spr‡┰ */();
      return this;
   }

   public sprqgq spr_u251C__u2531_/* $VF was: spr├┱ */(String s) {
      this.spr_u201D_ = s;
      return this;
   }

   public String spr_u2517__u2531_/* $VF was: spr┗┱ */(Object object) {
      if (object == null) {
         return "";
      }

      if (object instanceof Date) {
         String s = this.spr_u00A9_.spr_uFEFF__u2014__u2122_/* $VF was: spr﻿—™ */(object);
         return s.substring(1, s.length() - 1);
      }

      if (object instanceof Collection) {
         StringBuilder stringbuilder = new StringBuilder();

         Iterator iterator;
         for (Iterator iterator1 = iterator = ((Collection)object).iterator(); iterator1.hasNext(); iterator1 = iterator) {
            Object object1 = iterator.next();
            if (stringbuilder.length() > 0) {
               stringbuilder.append(",");
            }

            stringbuilder.append(object1);
         }

         return stringbuilder.toString();
      } else {
         return String.valueOf(object);
      }
   }

   public sprqgq spr_u251A__u2530_/* $VF was: spr┚┰ */(boolean i) {
      this.spr_u2122_ = (boolean)i;
      this.spr_u2021__u2530_/* $VF was: spr‡┰ */();
      return this;
   }

   public String spr_u215C__u2504_/* $VF was: spr⅜┄ */(String s) {
      try {
         return URLEncoder.encode(s, sprbrp.spr_u2156__u201C_/* $VF was: spr⅖“ */("I^Z\u0012"))
            .replaceAll(sprdcz.spr_u2156__u201C_/* $VF was: spr⅖“ */("wZ"), sprbrp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000f\u000e\u001a"));
      } catch (UnsupportedEncodingException unsupportedencodingexception) {
         return s;
      }
   }

   private void spr_u2021__u2530_() {
      try {
         java.lang.Object recoveredValue0 = null;
         java.lang.Object recoveredValue1 = null;
         boolean recoveredValue2 = ((com.spire.presentation.packages.sprqgq)(this)).spr_u2122_;
         if ((recoveredValue2 ? 1 : 0) != 0) {
            java.io.InputStream recoveredValue3 = ((com.spire.presentation.packages.sprqgq)(this)).spr_u203C_;
            if (recoveredValue3 == null) {
               javax.net.ssl.KeyManager[] recoveredValue4 = ((com.spire.presentation.packages.sprqgq)(this)).spr_u201C_;
               if (recoveredValue4 != null) {
                  java.lang.String recoveredValue5 = "TLS";
                  javax.net.ssl.SSLContext recoveredValue6 = javax.net.ssl.SSLContext.getInstance((java.lang.String)(recoveredValue5));
                  javax.net.ssl.SSLContext recoveredValue7 = recoveredValue6;
                  javax.net.ssl.KeyManager[] recoveredValue8 = ((com.spire.presentation.packages.sprqgq)(this)).spr_u201C_;
                  java.security.SecureRandom recoveredValue10 = new java.security.SecureRandom();
                  ((javax.net.ssl.SSLContext)(recoveredValue6)).init((javax.net.ssl.KeyManager[])(recoveredValue8), (javax.net.ssl.TrustManager[])((javax.net.ssl.TrustManager[])(recoveredValue0)), (java.security.SecureRandom)(recoveredValue10));
                  com.spire.presentation.packages.sprkgq recoveredValue11 = ((com.spire.presentation.packages.sprqgq)(this)).spr_u2046_;
                  javax.net.ssl.SSLSocketFactory recoveredValue12 = ((javax.net.ssl.SSLContext)(recoveredValue7)).getSocketFactory();
                  com.spire.presentation.packages.sprkgq recoveredValue13 = ((com.spire.presentation.packages.sprkgq)(recoveredValue11)).spr_u232C__u2533_((javax.net.ssl.SSLSocketFactory)(recoveredValue12));
                  com.spire.presentation.packages.sprkgq recoveredValue14 = ((com.spire.presentation.packages.sprqgq)(this)).spr_u2046_;
                  com.spire.presentation.packages.sprkgq recoveredValue15 = ((com.spire.presentation.packages.sprkgq)(recoveredValue14)).spr_u253D__u2534_((javax.net.ssl.HostnameVerifier)((javax.net.ssl.HostnameVerifier)(recoveredValue1)));
                  return;
               } else {
                  if (recoveredValue0 == null) {
                     com.spire.presentation.packages.sprkgq recoveredValue16 = ((com.spire.presentation.packages.sprqgq)(this)).spr_u2046_;
                     com.spire.presentation.packages.sprkgq recoveredValue17 = ((com.spire.presentation.packages.sprkgq)(recoveredValue16)).spr_u232C__u2533_((javax.net.ssl.SSLSocketFactory)(null));
                     com.spire.presentation.packages.sprkgq recoveredValue18 = ((com.spire.presentation.packages.sprqgq)(this)).spr_u2046_;
                     com.spire.presentation.packages.sprkgq recoveredValue19 = ((com.spire.presentation.packages.sprkgq)(recoveredValue18)).spr_u253D__u2534_((javax.net.ssl.HostnameVerifier)((javax.net.ssl.HostnameVerifier)(recoveredValue1)));
                     return;
                  } else {
                     java.lang.String recoveredValue20 = "TLS";
                     javax.net.ssl.SSLContext recoveredValue21 = javax.net.ssl.SSLContext.getInstance((java.lang.String)(recoveredValue20));
                     javax.net.ssl.SSLContext recoveredValue22 = recoveredValue21;
                     javax.net.ssl.KeyManager[] recoveredValue23 = ((com.spire.presentation.packages.sprqgq)(this)).spr_u201C_;
                     java.security.SecureRandom recoveredValue25 = new java.security.SecureRandom();
                     ((javax.net.ssl.SSLContext)(recoveredValue21)).init((javax.net.ssl.KeyManager[])(recoveredValue23), (javax.net.ssl.TrustManager[])((javax.net.ssl.TrustManager[])(recoveredValue0)), (java.security.SecureRandom)(recoveredValue25));
                     com.spire.presentation.packages.sprkgq recoveredValue26 = ((com.spire.presentation.packages.sprqgq)(this)).spr_u2046_;
                     javax.net.ssl.SSLSocketFactory recoveredValue27 = ((javax.net.ssl.SSLContext)(recoveredValue22)).getSocketFactory();
                     com.spire.presentation.packages.sprkgq recoveredValue28 = ((com.spire.presentation.packages.sprkgq)(recoveredValue26)).spr_u232C__u2533_((javax.net.ssl.SSLSocketFactory)(recoveredValue27));
                     com.spire.presentation.packages.sprkgq recoveredValue29 = ((com.spire.presentation.packages.sprqgq)(this)).spr_u2046_;
                     com.spire.presentation.packages.sprkgq recoveredValue30 = ((com.spire.presentation.packages.sprkgq)(recoveredValue29)).spr_u253D__u2534_((javax.net.ssl.HostnameVerifier)((javax.net.ssl.HostnameVerifier)(recoveredValue1)));
                     return;
                  }
               }
            } else {
               java.lang.Object recoveredValue31 = null;
               java.lang.String recoveredValue32 = "r\u0012\u001f\f\u0013";
               java.lang.String recoveredValue33 = com.spire.presentation.packages.sprbrp.spr_u2156__u201C_((java.lang.String)(recoveredValue32));
               java.security.cert.CertificateFactory recoveredValue34 = java.security.cert.CertificateFactory.getInstance((java.lang.String)(recoveredValue33));
               java.security.cert.CertificateFactory recoveredValue35 = recoveredValue34;
               java.io.InputStream recoveredValue36 = ((com.spire.presentation.packages.sprqgq)(this)).spr_u203C_;
               java.util.Collection recoveredValue37 = ((java.security.cert.CertificateFactory)(recoveredValue34)).generateCertificates((java.io.InputStream)(recoveredValue36));
               java.util.Collection recoveredValue38 = recoveredValue37;
               boolean recoveredValue39 = ((java.util.Collection)(recoveredValue37)).isEmpty();
               if (!((recoveredValue39 ? 1 : 0) == 0)) {
                  java.lang.IllegalArgumentException recoveredValue43 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprdcz.spr_u2156__u201C_((java.lang.String)(("N\t[\u0014H\u0005N\u0015\u000b\u001fD\u001f\u0006\u0014F\u0001_\b\u000b\u0002N\u0005\u000b\u001eMQ_\u0003^\u0002_\u0014OQH\u0014Y\u0005B\u0017B\u0012J\u0005N\u0002"))))));
                  throw recoveredValue43;
               }
               java.security.KeyStore recoveredValue44 = this.spr_u2503__u2530_((char[])((char[])(recoveredValue31)));
               java.security.KeyStore recoveredValue45 = recoveredValue44;
               int recoveredValue46 = 0;
               java.util.Iterator recoveredValue47 = ((java.util.Collection)(recoveredValue38)).iterator();
               java.util.Iterator recoveredValue48 = recoveredValue47;
               int recoveredValue49 = (int)(recoveredValue46);
               java.util.Iterator recoveredValue50 = (java.util.Iterator)(recoveredValue47);
               looprecoveredValue51: while (true) {
                  boolean recoveredValue52 = ((java.util.Iterator)(recoveredValue50)).hasNext();
                  if ((recoveredValue52 ? 1 : 0) == 0) {
                     java.lang.String recoveredValue53 = javax.net.ssl.TrustManagerFactory.getDefaultAlgorithm();
                     javax.net.ssl.TrustManagerFactory recoveredValue54 = javax.net.ssl.TrustManagerFactory.getInstance((java.lang.String)(recoveredValue53));
                     javax.net.ssl.TrustManagerFactory recoveredValue55 = recoveredValue54;
                     ((javax.net.ssl.TrustManagerFactory)(recoveredValue54)).init((java.security.KeyStore)(recoveredValue45));
                     javax.net.ssl.TrustManager[] recoveredValue56 = ((javax.net.ssl.TrustManagerFactory)(recoveredValue54)).getTrustManagers();
                     javax.net.ssl.TrustManager[] recoveredValue57 = recoveredValue56;
                     javax.net.ssl.KeyManager[] recoveredValue58 = ((com.spire.presentation.packages.sprqgq)(this)).spr_u201C_;
                     if (recoveredValue58 != null) {
                        java.lang.String recoveredValue59 = "TLS";
                        javax.net.ssl.SSLContext recoveredValue60 = javax.net.ssl.SSLContext.getInstance((java.lang.String)(recoveredValue59));
                        javax.net.ssl.SSLContext recoveredValue61 = recoveredValue60;
                        javax.net.ssl.KeyManager[] recoveredValue62 = ((com.spire.presentation.packages.sprqgq)(this)).spr_u201C_;
                        java.security.SecureRandom recoveredValue64 = new java.security.SecureRandom();
                        ((javax.net.ssl.SSLContext)(recoveredValue60)).init((javax.net.ssl.KeyManager[])(recoveredValue62), (javax.net.ssl.TrustManager[])(recoveredValue57), (java.security.SecureRandom)(recoveredValue64));
                        com.spire.presentation.packages.sprkgq recoveredValue65 = ((com.spire.presentation.packages.sprqgq)(this)).spr_u2046_;
                        javax.net.ssl.SSLSocketFactory recoveredValue66 = ((javax.net.ssl.SSLContext)(recoveredValue61)).getSocketFactory();
                        com.spire.presentation.packages.sprkgq recoveredValue67 = ((com.spire.presentation.packages.sprkgq)(recoveredValue65)).spr_u232C__u2533_((javax.net.ssl.SSLSocketFactory)(recoveredValue66));
                        com.spire.presentation.packages.sprkgq recoveredValue68 = ((com.spire.presentation.packages.sprqgq)(this)).spr_u2046_;
                        com.spire.presentation.packages.sprkgq recoveredValue69 = ((com.spire.presentation.packages.sprkgq)(recoveredValue68)).spr_u253D__u2534_((javax.net.ssl.HostnameVerifier)((javax.net.ssl.HostnameVerifier)(recoveredValue1)));
                        return;
                     } else {
                        if (recoveredValue57 == null) {
                           com.spire.presentation.packages.sprkgq recoveredValue70 = ((com.spire.presentation.packages.sprqgq)(this)).spr_u2046_;
                           com.spire.presentation.packages.sprkgq recoveredValue71 = ((com.spire.presentation.packages.sprkgq)(recoveredValue70)).spr_u232C__u2533_((javax.net.ssl.SSLSocketFactory)(null));
                           com.spire.presentation.packages.sprkgq recoveredValue72 = ((com.spire.presentation.packages.sprqgq)(this)).spr_u2046_;
                           com.spire.presentation.packages.sprkgq recoveredValue73 = ((com.spire.presentation.packages.sprkgq)(recoveredValue72)).spr_u253D__u2534_((javax.net.ssl.HostnameVerifier)((javax.net.ssl.HostnameVerifier)(recoveredValue1)));
                           return;
                        } else {
                           java.lang.String recoveredValue74 = "TLS";
                           javax.net.ssl.SSLContext recoveredValue75 = javax.net.ssl.SSLContext.getInstance((java.lang.String)(recoveredValue74));
                           javax.net.ssl.SSLContext recoveredValue76 = recoveredValue75;
                           javax.net.ssl.KeyManager[] recoveredValue77 = ((com.spire.presentation.packages.sprqgq)(this)).spr_u201C_;
                           java.security.SecureRandom recoveredValue79 = new java.security.SecureRandom();
                           ((javax.net.ssl.SSLContext)(recoveredValue75)).init((javax.net.ssl.KeyManager[])(recoveredValue77), (javax.net.ssl.TrustManager[])(recoveredValue57), (java.security.SecureRandom)(recoveredValue79));
                           com.spire.presentation.packages.sprkgq recoveredValue80 = ((com.spire.presentation.packages.sprqgq)(this)).spr_u2046_;
                           javax.net.ssl.SSLSocketFactory recoveredValue81 = ((javax.net.ssl.SSLContext)(recoveredValue76)).getSocketFactory();
                           com.spire.presentation.packages.sprkgq recoveredValue82 = ((com.spire.presentation.packages.sprkgq)(recoveredValue80)).spr_u232C__u2533_((javax.net.ssl.SSLSocketFactory)(recoveredValue81));
                           com.spire.presentation.packages.sprkgq recoveredValue83 = ((com.spire.presentation.packages.sprqgq)(this)).spr_u2046_;
                           com.spire.presentation.packages.sprkgq recoveredValue84 = ((com.spire.presentation.packages.sprkgq)(recoveredValue83)).spr_u253D__u2534_((javax.net.ssl.HostnameVerifier)((javax.net.ssl.HostnameVerifier)(recoveredValue1)));
                           return;
                        }
                     }
                  } else {
                     java.lang.Object recoveredValue85 = ((java.util.Iterator)(recoveredValue48)).next();
                     java.security.cert.Certificate recoveredValue86 = (java.security.cert.Certificate)((java.lang.Object)(recoveredValue85));
                     java.security.cert.Certificate recoveredValue87 = recoveredValue86;
                     java.lang.StringBuilder recoveredValue89 = new java.lang.StringBuilder();
                     java.lang.String recoveredValue90 = "ca";
                     java.lang.StringBuilder recoveredValue91 = ((java.lang.StringBuilder)(recoveredValue89)).insert((int)(0), (java.lang.String)(recoveredValue90));
                     java.lang.StringBuilder recoveredValue92 = ((java.lang.StringBuilder)(recoveredValue91)).append((int)(recoveredValue49));
                     java.lang.String recoveredValue93 = ((java.lang.StringBuilder)(recoveredValue92)).toString();
                     java.lang.String recoveredValue94 = recoveredValue93;
                     int recoveredValue95 = recoveredValue49 + (1);
                     ((java.security.KeyStore)(recoveredValue45)).setCertificateEntry((java.lang.String)(recoveredValue94), (java.security.cert.Certificate)(recoveredValue87));
                     int recoveredValue96 = (int)(recoveredValue95);
                     java.util.Iterator recoveredValue97 = (java.util.Iterator)(recoveredValue48);
                     recoveredValue49 = recoveredValue96;
                     recoveredValue50 = recoveredValue97;
                     continue looprecoveredValue51;
                  }
               }
            }
         } else {
            com.spire.presentation.packages.sprhzp recoveredValue99 = new com.spire.presentation.packages.sprhzp((com.spire.presentation.packages.sprqgq)(this));
            com.spire.presentation.packages.sprhzp recoveredValue100 = recoveredValue99;
            java.lang.String recoveredValue101 = "TLS";
            javax.net.ssl.SSLContext recoveredValue102 = javax.net.ssl.SSLContext.getInstance((java.lang.String)(recoveredValue101));
            javax.net.ssl.SSLContext recoveredValue103 = recoveredValue102;
            javax.net.ssl.TrustManager[] recoveredValue104 = new javax.net.ssl.TrustManager[1];
            ((java.lang.Object[])(recoveredValue104))[0] = recoveredValue100;
            javax.net.ssl.TrustManager[] recoveredValue105 = recoveredValue104;
            com.spire.presentation.packages.spruhq recoveredValue107 = new com.spire.presentation.packages.spruhq((com.spire.presentation.packages.sprqgq)(this));
            com.spire.presentation.packages.spruhq recoveredValue108 = recoveredValue107;
            javax.net.ssl.KeyManager[] recoveredValue109 = ((com.spire.presentation.packages.sprqgq)(this)).spr_u201C_;
            if (recoveredValue109 != null) {
               java.lang.String recoveredValue110 = "TLS";
               javax.net.ssl.SSLContext recoveredValue111 = javax.net.ssl.SSLContext.getInstance((java.lang.String)(recoveredValue110));
               javax.net.ssl.SSLContext recoveredValue112 = recoveredValue111;
               javax.net.ssl.KeyManager[] recoveredValue113 = ((com.spire.presentation.packages.sprqgq)(this)).spr_u201C_;
               java.security.SecureRandom recoveredValue115 = new java.security.SecureRandom();
               ((javax.net.ssl.SSLContext)(recoveredValue111)).init((javax.net.ssl.KeyManager[])(recoveredValue113), (javax.net.ssl.TrustManager[])(recoveredValue105), (java.security.SecureRandom)(recoveredValue115));
               com.spire.presentation.packages.sprkgq recoveredValue116 = ((com.spire.presentation.packages.sprqgq)(this)).spr_u2046_;
               javax.net.ssl.SSLSocketFactory recoveredValue117 = ((javax.net.ssl.SSLContext)(recoveredValue112)).getSocketFactory();
               com.spire.presentation.packages.sprkgq recoveredValue118 = ((com.spire.presentation.packages.sprkgq)(recoveredValue116)).spr_u232C__u2533_((javax.net.ssl.SSLSocketFactory)(recoveredValue117));
               com.spire.presentation.packages.sprkgq recoveredValue119 = ((com.spire.presentation.packages.sprqgq)(this)).spr_u2046_;
               com.spire.presentation.packages.sprkgq recoveredValue120 = ((com.spire.presentation.packages.sprkgq)(recoveredValue119)).spr_u253D__u2534_((javax.net.ssl.HostnameVerifier)(recoveredValue108));
               return;
            } else {
               if (recoveredValue105 == null) {
                  com.spire.presentation.packages.sprkgq recoveredValue121 = ((com.spire.presentation.packages.sprqgq)(this)).spr_u2046_;
                  com.spire.presentation.packages.sprkgq recoveredValue122 = ((com.spire.presentation.packages.sprkgq)(recoveredValue121)).spr_u232C__u2533_((javax.net.ssl.SSLSocketFactory)(null));
                  com.spire.presentation.packages.sprkgq recoveredValue123 = ((com.spire.presentation.packages.sprqgq)(this)).spr_u2046_;
                  com.spire.presentation.packages.sprkgq recoveredValue124 = ((com.spire.presentation.packages.sprkgq)(recoveredValue123)).spr_u253D__u2534_((javax.net.ssl.HostnameVerifier)(recoveredValue108));
                  return;
               } else {
                  java.lang.String recoveredValue125 = "TLS";
                  javax.net.ssl.SSLContext recoveredValue126 = javax.net.ssl.SSLContext.getInstance((java.lang.String)(recoveredValue125));
                  javax.net.ssl.SSLContext recoveredValue127 = recoveredValue126;
                  javax.net.ssl.KeyManager[] recoveredValue128 = ((com.spire.presentation.packages.sprqgq)(this)).spr_u201C_;
                  java.security.SecureRandom recoveredValue130 = new java.security.SecureRandom();
                  ((javax.net.ssl.SSLContext)(recoveredValue126)).init((javax.net.ssl.KeyManager[])(recoveredValue128), (javax.net.ssl.TrustManager[])(recoveredValue105), (java.security.SecureRandom)(recoveredValue130));
                  com.spire.presentation.packages.sprkgq recoveredValue131 = ((com.spire.presentation.packages.sprqgq)(this)).spr_u2046_;
                  javax.net.ssl.SSLSocketFactory recoveredValue132 = ((javax.net.ssl.SSLContext)(recoveredValue127)).getSocketFactory();
                  com.spire.presentation.packages.sprkgq recoveredValue133 = ((com.spire.presentation.packages.sprkgq)(recoveredValue131)).spr_u232C__u2533_((javax.net.ssl.SSLSocketFactory)(recoveredValue132));
                  com.spire.presentation.packages.sprkgq recoveredValue134 = ((com.spire.presentation.packages.sprqgq)(this)).spr_u2046_;
                  com.spire.presentation.packages.sprkgq recoveredValue135 = ((com.spire.presentation.packages.sprkgq)(recoveredValue134)).spr_u253D__u2534_((javax.net.ssl.HostnameVerifier)(recoveredValue108));
                  return;
               }
            }
         }
      } catch (java.security.GeneralSecurityException recoveredValue136) {
         java.lang.RuntimeException recoveredValue138 = new java.lang.RuntimeException((java.lang.Throwable)(recoveredValue136));
         throw recoveredValue138;
      }
   }

   private void spr_u2508__u2531_(java.util.Map<java.lang.String, java.lang.String> arg0) throws com.spire.presentation.packages.sprseq {
      java.lang.String recoveredValue0 = ((com.spire.presentation.packages.sprqgq)(this)).spr_u00AE_;
      if (((java.lang.Object)(null)) == ((java.lang.Object)(recoveredValue0))) {
         ((com.spire.presentation.packages.sprqgq)(this)).spr_u2579__u2531_();
         java.lang.String recoveredValue1 = ((com.spire.presentation.packages.sprqgq)(this)).spr_u00AE_;
         if (((java.lang.Object)(null)) == ((java.lang.Object)(recoveredValue1))) {
            com.spire.presentation.packages.sprieq recoveredValue2 = ((com.spire.presentation.packages.sprqgq)(this)).spr_u21A0__u00A7_();
            java.lang.String recoveredValue3 = ((com.spire.presentation.packages.sprieq)(recoveredValue2)).spr_u253F__u00AE_();
            boolean recoveredValue4 = com.spire.presentation.packages.sprraia.spr_u2551__u2540_((java.lang.String)(recoveredValue3));
            if ((recoveredValue4 ? 1 : 0) != 0) {
               return;
            } else {
               com.spire.presentation.packages.sprieq recoveredValue5 = ((com.spire.presentation.packages.sprqgq)(this)).spr_u21A0__u00A7_();
               java.lang.String recoveredValue6 = ((com.spire.presentation.packages.sprieq)(recoveredValue5)).spr_u253F__u00AE_();
               java.lang.String recoveredValue7 = "UTF-8";
               java.nio.charset.Charset recoveredValue8 = java.nio.charset.Charset.forName((java.lang.String)(recoveredValue7));
               byte[] recoveredValue9 = ((java.lang.String)(recoveredValue6)).getBytes((java.nio.charset.Charset)(recoveredValue8));
               com.spire.presentation.packages.sprvrp recoveredValue10 = com.spire.presentation.packages.sprvrp.spr_u2022__u2536_((byte[])(recoveredValue9));
               com.spire.presentation.packages.sprvrp recoveredValue11 = recoveredValue10;
               java.lang.String recoveredValue12 = "kLZuN";
               java.lang.String recoveredValue13 = com.spire.presentation.packages.sprbrp.spr_u2156__u201C_((java.lang.String)(recoveredValue12));
               java.lang.String recoveredValue14 = ((com.spire.presentation.packages.sprvrp)(recoveredValue11)).spr_u257F__u2536_();
               java.lang.Object recoveredValue15 = ((java.util.Map)(arg0)).put((java.lang.Object)(recoveredValue13), (java.lang.Object)(recoveredValue14));
               return;
            }
         } else {
            java.lang.String recoveredValue16 = "";
            java.lang.String recoveredValue17 = ((com.spire.presentation.packages.sprqgq)(this)).spr_u00AE_;
            boolean recoveredValue18 = ((java.lang.String)(recoveredValue16)).equals((java.lang.Object)(recoveredValue17));
            if ((recoveredValue18 ? 1 : 0) != 0) {
               com.spire.presentation.packages.sprieq recoveredValue19 = ((com.spire.presentation.packages.sprqgq)(this)).spr_u21A0__u00A7_();
               java.lang.String recoveredValue20 = ((com.spire.presentation.packages.sprieq)(recoveredValue19)).spr_u253F__u00AE_();
               boolean recoveredValue21 = com.spire.presentation.packages.sprraia.spr_u2551__u2540_((java.lang.String)(recoveredValue20));
               if ((recoveredValue21 ? 1 : 0) != 0) {
                  return;
               } else {
                  com.spire.presentation.packages.sprieq recoveredValue22 = ((com.spire.presentation.packages.sprqgq)(this)).spr_u21A0__u00A7_();
                  java.lang.String recoveredValue23 = ((com.spire.presentation.packages.sprieq)(recoveredValue22)).spr_u253F__u00AE_();
                  java.lang.String recoveredValue24 = "UTF-8";
                  java.nio.charset.Charset recoveredValue25 = java.nio.charset.Charset.forName((java.lang.String)(recoveredValue24));
                  byte[] recoveredValue26 = ((java.lang.String)(recoveredValue23)).getBytes((java.nio.charset.Charset)(recoveredValue25));
                  com.spire.presentation.packages.sprvrp recoveredValue27 = com.spire.presentation.packages.sprvrp.spr_u2022__u2536_((byte[])(recoveredValue26));
                  com.spire.presentation.packages.sprvrp recoveredValue28 = recoveredValue27;
                  java.lang.String recoveredValue29 = "kLZuN";
                  java.lang.String recoveredValue30 = com.spire.presentation.packages.sprbrp.spr_u2156__u201C_((java.lang.String)(recoveredValue29));
                  java.lang.String recoveredValue31 = ((com.spire.presentation.packages.sprvrp)(recoveredValue28)).spr_u257F__u2536_();
                  java.lang.Object recoveredValue32 = ((java.util.Map)(arg0)).put((java.lang.Object)(recoveredValue30), (java.lang.Object)(recoveredValue31));
                  return;
               }
            } else {
               java.lang.String recoveredValue33 = "kI^TENCFKHCSD";
               java.lang.String recoveredValue34 = com.spire.presentation.packages.sprbrp.spr_u2156__u201C_((java.lang.String)(recoveredValue33));
               java.lang.StringBuilder recoveredValue36 = new java.lang.StringBuilder();
               java.lang.String recoveredValue37 = "3N\u0010Y\u0014YQ";
               java.lang.String recoveredValue38 = com.spire.presentation.packages.sprdcz.spr_u2156__u201C_((java.lang.String)(recoveredValue37));
               java.lang.StringBuilder recoveredValue39 = ((java.lang.StringBuilder)(recoveredValue36)).insert((int)(0), (java.lang.String)(recoveredValue38));
               java.lang.String recoveredValue40 = ((com.spire.presentation.packages.sprqgq)(this)).spr_u00AE_;
               java.lang.StringBuilder recoveredValue41 = ((java.lang.StringBuilder)(recoveredValue39)).append((java.lang.String)(recoveredValue40));
               java.lang.String recoveredValue42 = ((java.lang.StringBuilder)(recoveredValue41)).toString();
               java.lang.Object recoveredValue43 = ((java.util.Map)(arg0)).put((java.lang.Object)(recoveredValue34), (java.lang.Object)(recoveredValue42));
               com.spire.presentation.packages.sprieq recoveredValue44 = ((com.spire.presentation.packages.sprqgq)(this)).spr_u21A0__u00A7_();
               java.lang.String recoveredValue45 = ((com.spire.presentation.packages.sprieq)(recoveredValue44)).spr_u253F__u00AE_();
               boolean recoveredValue46 = com.spire.presentation.packages.sprraia.spr_u2551__u2540_((java.lang.String)(recoveredValue45));
               if ((recoveredValue46 ? 1 : 0) != 0) {
                  return;
               } else {
                  com.spire.presentation.packages.sprieq recoveredValue47 = ((com.spire.presentation.packages.sprqgq)(this)).spr_u21A0__u00A7_();
                  java.lang.String recoveredValue48 = ((com.spire.presentation.packages.sprieq)(recoveredValue47)).spr_u253F__u00AE_();
                  java.lang.String recoveredValue49 = "UTF-8";
                  java.nio.charset.Charset recoveredValue50 = java.nio.charset.Charset.forName((java.lang.String)(recoveredValue49));
                  byte[] recoveredValue51 = ((java.lang.String)(recoveredValue48)).getBytes((java.nio.charset.Charset)(recoveredValue50));
                  com.spire.presentation.packages.sprvrp recoveredValue52 = com.spire.presentation.packages.sprvrp.spr_u2022__u2536_((byte[])(recoveredValue51));
                  com.spire.presentation.packages.sprvrp recoveredValue53 = recoveredValue52;
                  java.lang.String recoveredValue54 = "kLZuN";
                  java.lang.String recoveredValue55 = com.spire.presentation.packages.sprbrp.spr_u2156__u201C_((java.lang.String)(recoveredValue54));
                  java.lang.String recoveredValue56 = ((com.spire.presentation.packages.sprvrp)(recoveredValue53)).spr_u257F__u2536_();
                  java.lang.Object recoveredValue57 = ((java.util.Map)(arg0)).put((java.lang.Object)(recoveredValue55), (java.lang.Object)(recoveredValue56));
                  return;
               }
            }
         }
      } else {
         java.lang.String recoveredValue58 = "";
         java.lang.String recoveredValue59 = ((com.spire.presentation.packages.sprqgq)(this)).spr_u00AE_;
         boolean recoveredValue60 = ((java.lang.String)(recoveredValue58)).equals((java.lang.Object)(recoveredValue59));
         if ((recoveredValue60 ? 1 : 0) == 0) {
            java.lang.String recoveredValue61 = ((com.spire.presentation.packages.sprqgq)(this)).spr_u00AE_;
            if (((java.lang.Object)(null)) == ((java.lang.Object)(recoveredValue61))) {
               com.spire.presentation.packages.sprieq recoveredValue62 = ((com.spire.presentation.packages.sprqgq)(this)).spr_u21A0__u00A7_();
               java.lang.String recoveredValue63 = ((com.spire.presentation.packages.sprieq)(recoveredValue62)).spr_u253F__u00AE_();
               boolean recoveredValue64 = com.spire.presentation.packages.sprraia.spr_u2551__u2540_((java.lang.String)(recoveredValue63));
               if ((recoveredValue64 ? 1 : 0) != 0) {
                  return;
               } else {
                  com.spire.presentation.packages.sprieq recoveredValue65 = ((com.spire.presentation.packages.sprqgq)(this)).spr_u21A0__u00A7_();
                  java.lang.String recoveredValue66 = ((com.spire.presentation.packages.sprieq)(recoveredValue65)).spr_u253F__u00AE_();
                  java.lang.String recoveredValue67 = "UTF-8";
                  java.nio.charset.Charset recoveredValue68 = java.nio.charset.Charset.forName((java.lang.String)(recoveredValue67));
                  byte[] recoveredValue69 = ((java.lang.String)(recoveredValue66)).getBytes((java.nio.charset.Charset)(recoveredValue68));
                  com.spire.presentation.packages.sprvrp recoveredValue70 = com.spire.presentation.packages.sprvrp.spr_u2022__u2536_((byte[])(recoveredValue69));
                  com.spire.presentation.packages.sprvrp recoveredValue71 = recoveredValue70;
                  java.lang.String recoveredValue72 = "kLZuN";
                  java.lang.String recoveredValue73 = com.spire.presentation.packages.sprbrp.spr_u2156__u201C_((java.lang.String)(recoveredValue72));
                  java.lang.String recoveredValue74 = ((com.spire.presentation.packages.sprvrp)(recoveredValue71)).spr_u257F__u2536_();
                  java.lang.Object recoveredValue75 = ((java.util.Map)(arg0)).put((java.lang.Object)(recoveredValue73), (java.lang.Object)(recoveredValue74));
                  return;
               }
            } else {
               java.lang.String recoveredValue76 = "";
               java.lang.String recoveredValue77 = ((com.spire.presentation.packages.sprqgq)(this)).spr_u00AE_;
               boolean recoveredValue78 = ((java.lang.String)(recoveredValue76)).equals((java.lang.Object)(recoveredValue77));
               if ((recoveredValue78 ? 1 : 0) != 0) {
                  com.spire.presentation.packages.sprieq recoveredValue79 = ((com.spire.presentation.packages.sprqgq)(this)).spr_u21A0__u00A7_();
                  java.lang.String recoveredValue80 = ((com.spire.presentation.packages.sprieq)(recoveredValue79)).spr_u253F__u00AE_();
                  boolean recoveredValue81 = com.spire.presentation.packages.sprraia.spr_u2551__u2540_((java.lang.String)(recoveredValue80));
                  if ((recoveredValue81 ? 1 : 0) != 0) {
                     return;
                  } else {
                     com.spire.presentation.packages.sprieq recoveredValue82 = ((com.spire.presentation.packages.sprqgq)(this)).spr_u21A0__u00A7_();
                     java.lang.String recoveredValue83 = ((com.spire.presentation.packages.sprieq)(recoveredValue82)).spr_u253F__u00AE_();
                     java.lang.String recoveredValue84 = "UTF-8";
                     java.nio.charset.Charset recoveredValue85 = java.nio.charset.Charset.forName((java.lang.String)(recoveredValue84));
                     byte[] recoveredValue86 = ((java.lang.String)(recoveredValue83)).getBytes((java.nio.charset.Charset)(recoveredValue85));
                     com.spire.presentation.packages.sprvrp recoveredValue87 = com.spire.presentation.packages.sprvrp.spr_u2022__u2536_((byte[])(recoveredValue86));
                     com.spire.presentation.packages.sprvrp recoveredValue88 = recoveredValue87;
                     java.lang.String recoveredValue89 = "kLZuN";
                     java.lang.String recoveredValue90 = com.spire.presentation.packages.sprbrp.spr_u2156__u201C_((java.lang.String)(recoveredValue89));
                     java.lang.String recoveredValue91 = ((com.spire.presentation.packages.sprvrp)(recoveredValue88)).spr_u257F__u2536_();
                     java.lang.Object recoveredValue92 = ((java.util.Map)(arg0)).put((java.lang.Object)(recoveredValue90), (java.lang.Object)(recoveredValue91));
                     return;
                  }
               } else {
                  java.lang.String recoveredValue93 = "kI^TENCFKHCSD";
                  java.lang.String recoveredValue94 = com.spire.presentation.packages.sprbrp.spr_u2156__u201C_((java.lang.String)(recoveredValue93));
                  java.lang.StringBuilder recoveredValue96 = new java.lang.StringBuilder();
                  java.lang.String recoveredValue97 = "3N\u0010Y\u0014YQ";
                  java.lang.String recoveredValue98 = com.spire.presentation.packages.sprdcz.spr_u2156__u201C_((java.lang.String)(recoveredValue97));
                  java.lang.StringBuilder recoveredValue99 = ((java.lang.StringBuilder)(recoveredValue96)).insert((int)(0), (java.lang.String)(recoveredValue98));
                  java.lang.String recoveredValue100 = ((com.spire.presentation.packages.sprqgq)(this)).spr_u00AE_;
                  java.lang.StringBuilder recoveredValue101 = ((java.lang.StringBuilder)(recoveredValue99)).append((java.lang.String)(recoveredValue100));
                  java.lang.String recoveredValue102 = ((java.lang.StringBuilder)(recoveredValue101)).toString();
                  java.lang.Object recoveredValue103 = ((java.util.Map)(arg0)).put((java.lang.Object)(recoveredValue94), (java.lang.Object)(recoveredValue102));
                  com.spire.presentation.packages.sprieq recoveredValue104 = ((com.spire.presentation.packages.sprqgq)(this)).spr_u21A0__u00A7_();
                  java.lang.String recoveredValue105 = ((com.spire.presentation.packages.sprieq)(recoveredValue104)).spr_u253F__u00AE_();
                  boolean recoveredValue106 = com.spire.presentation.packages.sprraia.spr_u2551__u2540_((java.lang.String)(recoveredValue105));
                  if ((recoveredValue106 ? 1 : 0) != 0) {
                     return;
                  } else {
                     com.spire.presentation.packages.sprieq recoveredValue107 = ((com.spire.presentation.packages.sprqgq)(this)).spr_u21A0__u00A7_();
                     java.lang.String recoveredValue108 = ((com.spire.presentation.packages.sprieq)(recoveredValue107)).spr_u253F__u00AE_();
                     java.lang.String recoveredValue109 = "UTF-8";
                     java.nio.charset.Charset recoveredValue110 = java.nio.charset.Charset.forName((java.lang.String)(recoveredValue109));
                     byte[] recoveredValue111 = ((java.lang.String)(recoveredValue108)).getBytes((java.nio.charset.Charset)(recoveredValue110));
                     com.spire.presentation.packages.sprvrp recoveredValue112 = com.spire.presentation.packages.sprvrp.spr_u2022__u2536_((byte[])(recoveredValue111));
                     com.spire.presentation.packages.sprvrp recoveredValue113 = recoveredValue112;
                     java.lang.String recoveredValue114 = "kLZuN";
                     java.lang.String recoveredValue115 = com.spire.presentation.packages.sprbrp.spr_u2156__u201C_((java.lang.String)(recoveredValue114));
                     java.lang.String recoveredValue116 = ((com.spire.presentation.packages.sprvrp)(recoveredValue113)).spr_u257F__u2536_();
                     java.lang.Object recoveredValue117 = ((java.util.Map)(arg0)).put((java.lang.Object)(recoveredValue115), (java.lang.Object)(recoveredValue116));
                     return;
                  }
               }
            }
         } else {
            ((com.spire.presentation.packages.sprqgq)(this)).spr_u2579__u2531_();
            java.lang.String recoveredValue118 = ((com.spire.presentation.packages.sprqgq)(this)).spr_u00AE_;
            if (((java.lang.Object)(null)) == ((java.lang.Object)(recoveredValue118))) {
               com.spire.presentation.packages.sprieq recoveredValue119 = ((com.spire.presentation.packages.sprqgq)(this)).spr_u21A0__u00A7_();
               java.lang.String recoveredValue120 = ((com.spire.presentation.packages.sprieq)(recoveredValue119)).spr_u253F__u00AE_();
               boolean recoveredValue121 = com.spire.presentation.packages.sprraia.spr_u2551__u2540_((java.lang.String)(recoveredValue120));
               if ((recoveredValue121 ? 1 : 0) != 0) {
                  return;
               } else {
                  com.spire.presentation.packages.sprieq recoveredValue122 = ((com.spire.presentation.packages.sprqgq)(this)).spr_u21A0__u00A7_();
                  java.lang.String recoveredValue123 = ((com.spire.presentation.packages.sprieq)(recoveredValue122)).spr_u253F__u00AE_();
                  java.lang.String recoveredValue124 = "UTF-8";
                  java.nio.charset.Charset recoveredValue125 = java.nio.charset.Charset.forName((java.lang.String)(recoveredValue124));
                  byte[] recoveredValue126 = ((java.lang.String)(recoveredValue123)).getBytes((java.nio.charset.Charset)(recoveredValue125));
                  com.spire.presentation.packages.sprvrp recoveredValue127 = com.spire.presentation.packages.sprvrp.spr_u2022__u2536_((byte[])(recoveredValue126));
                  com.spire.presentation.packages.sprvrp recoveredValue128 = recoveredValue127;
                  java.lang.String recoveredValue129 = "kLZuN";
                  java.lang.String recoveredValue130 = com.spire.presentation.packages.sprbrp.spr_u2156__u201C_((java.lang.String)(recoveredValue129));
                  java.lang.String recoveredValue131 = ((com.spire.presentation.packages.sprvrp)(recoveredValue128)).spr_u257F__u2536_();
                  java.lang.Object recoveredValue132 = ((java.util.Map)(arg0)).put((java.lang.Object)(recoveredValue130), (java.lang.Object)(recoveredValue131));
                  return;
               }
            } else {
               java.lang.String recoveredValue133 = "";
               java.lang.String recoveredValue134 = ((com.spire.presentation.packages.sprqgq)(this)).spr_u00AE_;
               boolean recoveredValue135 = ((java.lang.String)(recoveredValue133)).equals((java.lang.Object)(recoveredValue134));
               if ((recoveredValue135 ? 1 : 0) != 0) {
                  com.spire.presentation.packages.sprieq recoveredValue136 = ((com.spire.presentation.packages.sprqgq)(this)).spr_u21A0__u00A7_();
                  java.lang.String recoveredValue137 = ((com.spire.presentation.packages.sprieq)(recoveredValue136)).spr_u253F__u00AE_();
                  boolean recoveredValue138 = com.spire.presentation.packages.sprraia.spr_u2551__u2540_((java.lang.String)(recoveredValue137));
                  if ((recoveredValue138 ? 1 : 0) != 0) {
                     return;
                  } else {
                     com.spire.presentation.packages.sprieq recoveredValue139 = ((com.spire.presentation.packages.sprqgq)(this)).spr_u21A0__u00A7_();
                     java.lang.String recoveredValue140 = ((com.spire.presentation.packages.sprieq)(recoveredValue139)).spr_u253F__u00AE_();
                     java.lang.String recoveredValue141 = "UTF-8";
                     java.nio.charset.Charset recoveredValue142 = java.nio.charset.Charset.forName((java.lang.String)(recoveredValue141));
                     byte[] recoveredValue143 = ((java.lang.String)(recoveredValue140)).getBytes((java.nio.charset.Charset)(recoveredValue142));
                     com.spire.presentation.packages.sprvrp recoveredValue144 = com.spire.presentation.packages.sprvrp.spr_u2022__u2536_((byte[])(recoveredValue143));
                     com.spire.presentation.packages.sprvrp recoveredValue145 = recoveredValue144;
                     java.lang.String recoveredValue146 = "kLZuN";
                     java.lang.String recoveredValue147 = com.spire.presentation.packages.sprbrp.spr_u2156__u201C_((java.lang.String)(recoveredValue146));
                     java.lang.String recoveredValue148 = ((com.spire.presentation.packages.sprvrp)(recoveredValue145)).spr_u257F__u2536_();
                     java.lang.Object recoveredValue149 = ((java.util.Map)(arg0)).put((java.lang.Object)(recoveredValue147), (java.lang.Object)(recoveredValue148));
                     return;
                  }
               } else {
                  java.lang.String recoveredValue150 = "kI^TENCFKHCSD";
                  java.lang.String recoveredValue151 = com.spire.presentation.packages.sprbrp.spr_u2156__u201C_((java.lang.String)(recoveredValue150));
                  java.lang.StringBuilder recoveredValue153 = new java.lang.StringBuilder();
                  java.lang.String recoveredValue154 = "3N\u0010Y\u0014YQ";
                  java.lang.String recoveredValue155 = com.spire.presentation.packages.sprdcz.spr_u2156__u201C_((java.lang.String)(recoveredValue154));
                  java.lang.StringBuilder recoveredValue156 = ((java.lang.StringBuilder)(recoveredValue153)).insert((int)(0), (java.lang.String)(recoveredValue155));
                  java.lang.String recoveredValue157 = ((com.spire.presentation.packages.sprqgq)(this)).spr_u00AE_;
                  java.lang.StringBuilder recoveredValue158 = ((java.lang.StringBuilder)(recoveredValue156)).append((java.lang.String)(recoveredValue157));
                  java.lang.String recoveredValue159 = ((java.lang.StringBuilder)(recoveredValue158)).toString();
                  java.lang.Object recoveredValue160 = ((java.util.Map)(arg0)).put((java.lang.Object)(recoveredValue151), (java.lang.Object)(recoveredValue159));
                  com.spire.presentation.packages.sprieq recoveredValue161 = ((com.spire.presentation.packages.sprqgq)(this)).spr_u21A0__u00A7_();
                  java.lang.String recoveredValue162 = ((com.spire.presentation.packages.sprieq)(recoveredValue161)).spr_u253F__u00AE_();
                  boolean recoveredValue163 = com.spire.presentation.packages.sprraia.spr_u2551__u2540_((java.lang.String)(recoveredValue162));
                  if ((recoveredValue163 ? 1 : 0) != 0) {
                     return;
                  } else {
                     com.spire.presentation.packages.sprieq recoveredValue164 = ((com.spire.presentation.packages.sprqgq)(this)).spr_u21A0__u00A7_();
                     java.lang.String recoveredValue165 = ((com.spire.presentation.packages.sprieq)(recoveredValue164)).spr_u253F__u00AE_();
                     java.lang.String recoveredValue166 = "UTF-8";
                     java.nio.charset.Charset recoveredValue167 = java.nio.charset.Charset.forName((java.lang.String)(recoveredValue166));
                     byte[] recoveredValue168 = ((java.lang.String)(recoveredValue165)).getBytes((java.nio.charset.Charset)(recoveredValue167));
                     com.spire.presentation.packages.sprvrp recoveredValue169 = com.spire.presentation.packages.sprvrp.spr_u2022__u2536_((byte[])(recoveredValue168));
                     com.spire.presentation.packages.sprvrp recoveredValue170 = recoveredValue169;
                     java.lang.String recoveredValue171 = "kLZuN";
                     java.lang.String recoveredValue172 = com.spire.presentation.packages.sprbrp.spr_u2156__u201C_((java.lang.String)(recoveredValue171));
                     java.lang.String recoveredValue173 = ((com.spire.presentation.packages.sprvrp)(recoveredValue170)).spr_u257F__u2536_();
                     java.lang.Object recoveredValue174 = ((java.util.Map)(arg0)).put((java.lang.Object)(recoveredValue172), (java.lang.Object)(recoveredValue173));
                     return;
                  }
               }
            }
         }
      }
   }

   private java.security.KeyStore spr_u2503__u2530_(char[] arg0) throws java.security.GeneralSecurityException {
      try {
         java.lang.String recoveredValue0 = java.security.KeyStore.getDefaultType();
         java.security.KeyStore recoveredValue1 = java.security.KeyStore.getInstance((java.lang.String)(recoveredValue0));
         java.security.KeyStore recoveredValue2 = recoveredValue1;
         ((java.security.KeyStore)(recoveredValue1)).load((java.io.InputStream)(null), (char[])(arg0));
         return (java.security.KeyStore)(recoveredValue2);
      } catch (java.io.IOException recoveredValue3) {
         java.lang.AssertionError recoveredValue5 = new java.lang.AssertionError((java.lang.Object)(recoveredValue3));
         throw recoveredValue5;
      }
   }
}
