package com.spire.presentation;

import java.io.ByteArrayOutputStream;

import com.spire.presentation.collections.CommentAuthorCollection;
import com.spire.presentation.collections.ImageCollection;
import com.spire.presentation.collections.MasterSlideCollection;
import com.spire.presentation.collections.SlideCollection;
import com.spire.presentation.collections.TagCollection;
import com.spire.presentation.collections.VideoCollection;
import com.spire.presentation.converter.video.SaveToVideoOption;
import com.spire.presentation.packages.sprabka;
import com.spire.presentation.packages.sprafba;
import com.spire.presentation.packages.spragp;
import com.spire.presentation.packages.spraky;
import com.spire.presentation.packages.spralq;
import com.spire.presentation.packages.sprazia;
import com.spire.presentation.packages.sprcfba;
import com.spire.presentation.packages.sprcqq;
import com.spire.presentation.packages.sprcxba;
import com.spire.presentation.packages.sprdlca;
import com.spire.presentation.packages.spreen;
import com.spire.presentation.packages.spresca;
import com.spire.presentation.packages.sprgfja;
import com.spire.presentation.packages.sprgly;
import com.spire.presentation.packages.sprgpaa;
import com.spire.presentation.packages.sprgtja;
import com.spire.presentation.packages.sprabaa;
import com.spire.presentation.packages.sprfcaa;
import com.spire.presentation.packages.sprfuz;
import com.spire.presentation.packages.sprzaaa;
import com.spire.presentation.packages.sprhdn;
import com.spire.presentation.packages.sprheka;
import com.spire.presentation.packages.sprigp;
import com.spire.presentation.packages.sprjhca;
import com.spire.presentation.packages.sprjhq;
import com.spire.presentation.packages.sprkmca;
import com.spire.presentation.packages.sprkrz;
import com.spire.presentation.packages.sprkyja;
import com.spire.presentation.packages.sprljy;
import com.spire.presentation.packages.sprnty;
import com.spire.presentation.packages.sprnwba;
import com.spire.presentation.packages.sprnyja;
import com.spire.presentation.packages.sprovja;
import com.spire.presentation.packages.sprpdja;
import com.spire.presentation.packages.sprphja;
import com.spire.presentation.packages.sprpvaa;
import com.spire.presentation.packages.sprqjy;
import com.spire.presentation.packages.sprqlca;
import com.spire.presentation.packages.sprqwl;
import com.spire.presentation.packages.sprraia;
import com.spire.presentation.packages.sprrbca;
import com.spire.presentation.packages.sprrmo;
import com.spire.presentation.packages.sprrpaa;
import com.spire.presentation.packages.sprsaba;
import com.spire.presentation.packages.sprscka;
import com.spire.presentation.packages.sprscz;
import com.spire.presentation.packages.sprsfka;
import com.spire.presentation.packages.sprsmy;
import com.spire.presentation.packages.sprtca;
import com.spire.presentation.packages.sprtoy;
import com.spire.presentation.packages.sprtvja;
import com.spire.presentation.packages.sprtwr;
import com.spire.presentation.packages.sprtxaa;
import com.spire.presentation.packages.sprtxba;
import com.spire.presentation.packages.sprudka;
import com.spire.presentation.packages.sprupy;
import com.spire.presentation.packages.sprvaca;
import com.spire.presentation.packages.sprveba;
import com.spire.presentation.packages.sprvky;
import com.spire.presentation.packages.sprvnca;
import com.spire.presentation.packages.sprvzm;
import com.spire.presentation.packages.sprwmca;
import com.spire.presentation.packages.sprwvn;
import com.spire.presentation.packages.sprxt;
import com.spire.presentation.packages.spryaz;
import com.spire.presentation.packages.spryra;
import com.spire.presentation.packages.spryyz;
import com.spire.presentation.packages.sprzga;
import com.spire.presentation.packages.sprzlca;
import java.awt.Graphics;
import java.awt.geom.Dimension2D;
import java.awt.print.PageFormat;
import java.awt.print.Printable;
import java.awt.print.PrinterException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.security.PrivateKey;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Properties;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import javax.xml.parsers.ParserConfigurationException;
import org.xml.sax.SAXException;

public final class Presentation extends _Presentation implements Printable {
   private sprudka spr_u203C_ = null;
   public static Properties spr_u201D_ = new Properties();
   public String spr_u2031_;

   public void saveToFile(int i, int j, OutputStream outputstream, FileFormat fileformat) {
      if (i < 0) {
         i = 0;
      }

      if (j >= this.getSlides().getCount()) {
         j = this.getSlides().getCount() - 1;
      }

      this.getSlides().spr_u203C_ = new sprwvn();

      int a;
      for (int j1 = a = this.getSlides().spr_u2026_.size() - 1; j1 >= 0; j1 = --a) {
         ISlide ax = (ISlide)this.getSlides().spr_u2026_.get(a);
         this.getSlides().spr_u203C_.add(ax);
         if (a < i || a > j) {
            this.getSlides().spr_u2026_.removeAt(a);
         }
      }

      this.setFirstSlideNumber((a = this.getFirstSlideNumber()) + i);
      this.saveToFile(outputstream, fileformat);
      this.getSlides().spr_u2026_.clear();

      int l;
      for (int i1 = l = this.getSlides().spr_u203C_.size() - 1; i1 >= 0; i1 = l) {
         ISlide islide1 = (ISlide)this.getSlides().spr_u203C_.get(l);
         SlideCollection slidecollection = this.getSlides();
         l--;
         slidecollection.spr_u2026_.add(islide1);
      }

      this.setFirstSlideNumber(a);
   }

   public static int spr_u203B__u2155_/* $VF was: spr※⅕ */(spreen spreen) {
      int i = 0;

      try {
         Iterator iterator = sprhdn.spr_u253A__u2503_/* $VF was: spr┺┃ */(spreen).spr_u2510__u2013_/* $VF was: spr┐– */().iterator();

         while (iterator.hasNext()) {
            if (((sprvzm)iterator.next()).spr_u2509__u2021_/* $VF was: spr┉‡ */().startsWith(sprrmo.spr_u2156__u201C_/* $VF was: spr⅖“ */("z5~jy)c!o6%6f,n "))) {
               i++;
            }
         }
      } catch (Exception exception) {
         exception.printStackTrace();
      }

      return i;
   }

   public static int getSlidesCount(String s) {
      sprgfja a;
      sprgfja sprgfjax = a = new sprgfja(s, 3, 1, 1);
      int ax = sprgfjax.spr_u2501__u00A9_/* $VF was: spr━© */();
      sprgfjax.spr_u2509__u2502_/* $VF was: spr┉│ */(0L, 0);
      int axx = 0;
      if (ax == 80) {
         sprgfjax = a;
         axx = spr_u203B__u2155_/* $VF was: spr※⅕ */(a);
      } else {
         sprgfjax = a;
         axx = spr_u2557__u2154_/* $VF was: spr╗⅔ */(a);
      }

      sprgfjax.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
      return axx;
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public byte[] getBytes(FileFormat fileformat) {
      byte[] abyte = null;
      sprpdja sprpdja = new sprpdja();
      boolean flag = false /* VF: Semaphore variable */;

      try {
         flag = true;
         this.spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u2156__u2592_/* $VF was: spr⅖▒ */(sprpdja, sprcxba.spr_u2554__u3028_/* $VF was: spr╔〨 */(fileformat));
         byte[] abyte1 = new byte[(int)sprpdja.spr_u25A6_/* $VF was: spr▦ */()];
         boolean flag1 = true;
         abyte = abyte1;
         System.arraycopy(sprpdja.spr_u2584__u222B_/* $VF was: spr▄∫ */(), 0, abyte, 0, abyte.length);
         flag = false;
      } finally {
         if (flag) {
            if (sprpdja != null) {
               sprpdja.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
            }
         }
      }

      if (sprpdja != null) {
         sprpdja.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
         return abyte;
      } else {
         return abyte;
      }
   }

   public SaveToVideoOption getSaveToVideoOption() {
      return this.spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u2023__u2155_/* $VF was: spr‣⅕ */();
   }

   public SaveToPdfOption getSaveToPdfOption() {
      return this.spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u2553__u2155_/* $VF was: spr╓⅕ */();
   }

   public List<byte[]> saveToSVGZ(int i, int j) {
      return this.spr_u2550__u2155_/* $VF was: spr═⅕ */(i, j, true);
   }

   public boolean isGrayLevelForPrint() {
      return this.spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u2519__u2153_/* $VF was: spr┙⅓ */();
   }

   public void ReplaceAndFormatText(String s, String s1, PortionFormatEx portionformatex) {
      super.spr_u2031_.spr_u2585__u2154_/* $VF was: spr▅⅔ */(s, s1, portionformatex);
   }

   public boolean getSaveSubsetFonts() {
      return this.spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u233E_;
   }

   public MasterSlideCollection getMasters() {
      return this.spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u2511__u322E__u20DE_/* $VF was: spr┑㈮⃞ */();
   }

   public void print(String s) {
      sprjhq a = new sprjhq();
      a.setPrinterName(s);
      this.print(a);
   }

   public void setFooterVisible(boolean i) throws Exception {
      this.spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u253D__u2154_/* $VF was: spr┽⅔ */().spr_u2550__u2590_/* $VF was: spr═▐ */((boolean)i);
   }

   public sprzga addDigitalSignature(String s, String s1, String s2, Date date) {
      PrivateKey[] aprivatekey1 = new PrivateKey[1];
      boolean flag = true;
      PrivateKey[] aprivatekey = aprivatekey1;
      X509Certificate x509certificate = sprdlca.spr_u2518__u2158_/* $VF was: spr┘⅘ */(s, s1, aprivatekey);
      sprzga a;
      if ((a = this.getDigitalSignatures()) == null) {
         a = new sprkmca();
      }

      a.spr_u2120__u00B6_/* $VF was: spr℠¶ */(x509certificate, aprivatekey[0], s2, date);
      this.setDigitalSignature(a);
      return a;
   }

   public byte[] saveToOneSVGZ() {
      return this.spr_u2541__u2154_/* $VF was: spr╁⅔ */(this.spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u2536__u2154_/* $VF was: spr┶⅔ */());
   }

   private byte[] spr_u2541__u2154_/* $VF was: spr╁⅔ */(byte[] bytes) {
      try {
         sprfuz encoder = new sprfuz(8388608);
         sprabaa options = new sprabaa(sprfcaa.spr_u2031_, sprzaaa.spr_u201D_, 15);
         ByteArrayOutputStream output = new ByteArrayOutputStream();
         encoder.spr_u06E9__u25A1_/* $VF was: spr۩□ */(options, bytes, output);
         byte[] result = output.toByteArray();
         output.close();
         return result;
      } catch (Exception exception) {
         exception.printStackTrace();
         return bytes;
      }
   }

   public SectionList getSectionList() {
      if (this.spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u2593__u2154_/* $VF was: spr▓⅔ */().spr_u2026_ == null) {
         this.spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u2593__u2154_/* $VF was: spr▓⅔ */().spr_u00A9__u2154_/* $VF was: spr©⅔ */(this);
      }

      return this.spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u2593__u2154_/* $VF was: spr▓⅔ */();
   }

   public boolean spr_u2540__u2154_/* $VF was: spr╀⅔ */(spreen spreen) throws Exception {
      if (super.spr_u2031_ == null) {
         super.spr_u2031_ = new sprrbca();
      }

      return super.spr_u2031_.spr_u2540__u2154_/* $VF was: spr╀⅔ */(spreen);
   }

   public void spr_u2103__u2154_/* $VF was: spr℃⅔ */(String s) {
      this.spr_u2031_ = s;
   }

   public void setServerZoom(float f) {
      this.spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u2503_ = f;
   }

   public List<byte[]> saveToSVG(int i, int j) {
      return this.spr_u2550__u2155_/* $VF was: spr═⅕ */(i, j, false);
   }

   public List<byte[]> saveToSVG() {
      sprabka a;
      int i = (a = this.spr_uFE3B__u2155_/* $VF was: spr︻⅕ */()).size();
      ArrayList arraylist = new ArrayList();

      int ax;
      for (int k = ax = 0; k < i; k = ax) {
         byte[] axx = (byte[])a.spr_u224C__u2546_/* $VF was: spr≌╆ */();
         ax++;
         arraylist.add(axx);
      }

      return arraylist;
   }

   public void setShowNarration(boolean i) {
      this.spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u2544__u2551_/* $VF was: spr╄║ */((boolean)i);
   }

   public boolean getEmbedTrueTypeFonts() {
      return this.spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u21C7_;
   }

   public float getServerZoom() {
      return this.spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u2503_;
   }

   public void setSlideCountPerPageForPrint(PageSlideCount pageslidecount) {
      this.spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u233A__u2155_/* $VF was: spr⌺⅕ */(pageslidecount);
   }

   public void setSlideFrameForPrint(boolean i) {
      this.spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u25A0__u2154_/* $VF was: spr■⅔ */((boolean)i);
   }

   public boolean hasMacros() {
      return this.spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u2109__u2154_/* $VF was: spr℉⅔ */();
   }

   public ImageCollection getImages() {
      return this.spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u251C__u2155_/* $VF was: spr├⅕ */();
   }

   public ArrayList<String> getEmbedFonts() {
      return this.spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u252E__uFEFF__u2014_;
   }

   public void removeProtect() {
      this.spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u253E__u322E__u20DE_/* $VF was: spr┾㈮⃞ */();
   }

   public void loadFromStream(InputStream inputstream, FileFormat fileformat) throws Exception {
      this.spr_u2523__u2155_/* $VF was: spr┣⅕ */(spreen.spr_u2591__u2501_/* $VF was: spr░━ */(inputstream), fileformat);
   }

   public void print(PresentationPrintDocument presentationprintdocument) {
      this.spr_u2526__u2155_/* $VF was: spr┦⅕ */();
      if (presentationprintdocument == null) {
         throw new sprkyja(sprqwl.spr_u2156__u201C_/* $VF was: spr⅖“ */("c\u0012v\u0013v\u000eg\u0001g\t|\u000eC\u0012z\u000eg$|\u0003f\rv\u000eg"));
      }

      this.spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u232C__u2155_/* $VF was: spr⌬⅕ */(presentationprintdocument);
   }

   public sprudka spr_u2582__u2154_/* $VF was: spr▂⅔ */() {
      return this.spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u2582__u2154_/* $VF was: spr▂⅔ */();
   }

   public INoteMasterSlide getHandoutMaster() {
      return this.spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u257E__u2154_/* $VF was: spr╾⅔ */();
   }

   public void loadFromStream(InputStream inputstream, FileFormat fileformat, String s) throws Exception {
      sprafba a = new sprafba();
      a.spr_u203C__u2504_/* $VF was: spr‼┄ */(s);
      a.spr_u00A7__u322C__u20DD_/* $VF was: spr§㈬⃝ */(sprcxba.spr_u224C__u3028_/* $VF was: spr≌〨 */(fileformat));
      super.spr_u2031_ = new sprrbca(spreen.spr_u2591__u2501_/* $VF was: spr░━ */(inputstream), a);
   }

   // Original private static synthetic method spr▤⅔(String,String), Code: return.
   private static void spr_u25A4__u2154_/* $VF was: spr▤⅔ */(String svgContent, String currentOutFile) {
   }

   public void protect(String s) {
      this.spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u257C__u3181_/* $VF was: spr╼ㆁ */(s);
   }

   public SlideShowType getShowType() {
      return this.spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u233B__u2588_/* $VF was: spr⌻█ */();
   }

   public static int spr_u2557__u2154_/* $VF was: spr╗⅔ */(spreen spreen) {
      int i = 0;

      try {
         return spr_u252E__u2155_/* $VF was: spr┮⅕ */(new sprcfba(spreen));
      } catch (Exception exception) {
         exception.printStackTrace();
         return i;
      }
   }

   public SaveToImageOption getSaveToImageOption() {
      return this.spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u2551__u2155_/* $VF was: spr║⅕ */();
   }

   public static boolean spr_u215D__u2154_/* $VF was: spr⅝⅔ */(long i, sprwmca sprwmca) {
      Iterator iterator = sprwmca.getShapes().iterator();

      while (iterator.hasNext()) {
         IShape a;
         if ((a = (IShape)iterator.next()).getPlaceholder() != null && i == a.getPlaceholder().getIndex()) {
            return true;
         }
      }

      return false;
   }

   static {
      InputStream inputstream = null;

      try {
         inputstream = Thread.currentThread()
            .getContextClassLoader()
            .getResourceAsStream(sprrmo.spr_u2156__u201C_/* $VF was: spr⅖“ */("i*gjy5c7ojz7o6o+~$~,e+%$y6o(h)skz7e5o7~,o6"));
         spr_u201D_.load(inputstream);
      } catch (IOException ioexception) {
         ioexception.printStackTrace();
      }
   }

   public void spr_u2526__u2155_/* $VF was: spr┦⅕ */() {
      if (this.spr_u2547__u2154_/* $VF was: spr╇⅔ */() != null) {
         this.spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u2581__u2154_/* $VF was: spr▁⅔ */();
      }

      if (sprcxba.spr_u215E__u3027_/* $VF was: spr⅞〧 */()) {
         sprcxba.spr_u2031_ = false;
      } else {
         sprscka sprscka = com.spire.presentation.packages.sprscka.spr_u201C_;
         Presentation presentation1;
         if (this.spr_u203C_ != null && sprcxba.spr_u257F__u3027_/* $VF was: spr╿〧 */(this.spr_u203C_)) {
            sprscka = sprscka.spr_u00B6_;
            presentation1 = this;
         } else {
            String s = spr_u201D_.getProperty(sprqwl.spr_u2156__u201C_/* $VF was: spr⅖“ */("e\u0001a"));
            sprheka sprheka = null;

            label64: {
               try {
                  sprheka = sprsfka.spr_u252B__u2449__uFEFF__u2014_/* $VF was: spr┫⑉﻿— */(s);
               } catch (Exception exception1) {
                  sprheka = sprheka;
                  break label64;
               }

               sprheka = sprheka;
            }

            if (sprheka == null) {
               sprcxba.spr_u2031_ = true;
               return;
            }

            sprtvja sprtvja = null;
            sprtvja sprtvjax = null;
            sprsfka sprsfka = new sprsfka();

            label57: {
               try {
                  try {
                     sprtvja = sprsfka.spr_u06E9__u2449__uFEFF__u2014_/* $VF was: spr۩⑉﻿— */(sprheka, this, false);
                  } catch (ParserConfigurationException parserconfigurationexception) {
                     parserconfigurationexception.printStackTrace();
                  } catch (SAXException saxexception) {
                     saxexception.printStackTrace();
                  } catch (IOException ioexception) {
                     ioexception.printStackTrace();
                  }
               } catch (ClassNotFoundException classnotfoundexception) {
                  sprtvjax = sprtvja;
                  classnotfoundexception.printStackTrace();
                  break label57;
               } catch (Exception exception) {
               }

               sprtvjax = sprtvja;
            }

            if (sprtvjax != null) {
               sprtvjax = sprtvja;
               sprcxba.spr_u203C_ = sprtvja.spr_u2529__u2449__uFEFF__u2014_/* $VF was: spr┩⑉﻿— */();
            } else {
               sprcxba.spr_u203C_ = false;
               sprtvjax = sprtvja;
            }

            sprscka = sprcxba.spr_u2505__u3028_/* $VF was: spr┅〨 */(sprtvjax);
            presentation1 = this;
         }

         if (presentation1.spr_u2582__u2154_/* $VF was: spr▂⅔ */() != null
            && sprrmo.spr_u2156__u201C_/* $VF was: spr⅖“ */("Y5c7okE#l,i \\,o2o7$\u0003e7g6").equals(this.spr_u2582__u2154_/* $VF was: spr▂⅔ */().spr_u2019__u2018_/* $VF was: spr’‘ */())) {
            sprcxba.spr_u2031_ = false;
         } else if (sprscka.spr_u2540_/* $VF was: spr╀ */() == sprscka.spr_u00B6_.spr_u2540_/* $VF was: spr╀ */()) {
            sprcxba.spr_u2031_ = false;
         } else {
            sprcxba.spr_u2031_ = true;
         }
      }
   }

   @Override
   public void spr_u2510__u2154_/* $VF was: spr┐⅔ */(spreen spreen, FileFormat fileformat) {
      this.spr_u2526__u2155_/* $VF was: spr┦⅕ */();
      this.spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u2156__u2592_/* $VF was: spr⅖▒ */(spreen, sprcxba.spr_u2554__u3028_/* $VF was: spr╔〨 */(fileformat));
   }

   public static int spr_u252E__u2155_/* $VF was: spr┮⅕ */(sprcfba sprcfba) throws Exception {
      int i = 0;
      sprtxba sprtxba = new sprtxba();
      sprtca sprtca = sprcfba.spr_u2510__u322F__u20E0_/* $VF was: spr┐㈯⃠ */().spr_u21C7__u2018_/* $VF was: spr⇇‘ */().iterator();
      sprtxba.spr_u2020_ = sprscz.spr_u3020__u258F_/* $VF was: spr〠▏ */(sprcfba, null);
      sprwvn sprwvn = new sprwvn();

      try {
         sprpdja a;
         sprpdja sprpdjax = a = new sprpdja(
            ((sprsaba)sprcfba.spr_u2510__u322F__u20E0_/* $VF was: spr┐㈯⃠ */()
                  .spr_u232E__u2504_/* $VF was: spr⌮┄ */(sprqwl.spr_u2156__u201C_/* $VF was: spr⅖“ */("C\u000fd\u0005a0|\t}\u00143$|\u0003f\rv\u000eg")))
               .spr_u2534__u00AE_/* $VF was: spr┴® */()
         );
         sprpdjax.spr_u25CF__u2501_/* $VF was: spr●━ */(sprtxba.spr_u2020_.spr_u2476__u2589_/* $VF was: spr⑶▉ */());
         int ax = sprtxaa.spr_u253B__u25A5_/* $VF was: spr┻▥ */(sprpdjax);
         int axx = sprtxaa.spr_u253B__u25A5_/* $VF was: spr┻▥ */(sprpdjax);
         int axxx;
         byte[] abyte2 = new byte[axxx = sprtxaa.spr_u253E__u2504_/* $VF was: spr┾┄ */(sprpdjax)];
         boolean flag2 = true;
         byte[] axxxx = abyte2;
         sprpdjax.spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte2, 0, axxx);
         sprsmy sprsmy = (sprsmy)sprupy.spr_u251D__u2590_/* $VF was: spr┝▐ */(null, (short)ax, axx, 0, axxx, axxxx);
         a.spr_u25CF__u2501_/* $VF was: spr●━ */(sprsmy.spr_u253C__u2585_/* $VF was: spr┼▅ */());
         ax = sprtxaa.spr_u253B__u25A5_/* $VF was: spr┻▥ */(a);
         axx = sprtxaa.spr_u253B__u25A5_/* $VF was: spr┻▥ */(a);
         abyte2 = new byte[axxx = sprtxaa.spr_u253E__u2504_/* $VF was: spr┾┄ */(a)];
         flag2 = true;
         axxxx = abyte2;
         a.spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte2, 0, axxx);
         sprtoy sprtoy = (sprtoy)sprupy.spr_u251D__u2590_/* $VF was: spr┝▐ */(null, (short)ax, axx, 0, axxx, axxxx);
         spragp spragp = new spragp();
         spragp axxxxx = sprtoy.spr_u2026_;
         spryra axxxxxx;
         spryra spryrax = axxxxxx = sprtoy.spr_u2026_.spr_u222D__u00AC_/* $VF was: spr∭¬ */();

         while (spryrax.hasNext()) {
            a.spr_u25CF__u2501_/* $VF was: spr●━ */(((Integer)axxxxxx.spr_u2540_/* $VF was: spr╀ */()).intValue());
            ax = sprtxaa.spr_u253B__u25A5_/* $VF was: spr┻▥ */(a);
            axx = sprtxaa.spr_u253B__u25A5_/* $VF was: spr┻▥ */(a);
            abyte2 = new byte[axxx = sprtxaa.spr_u253E__u2504_/* $VF was: spr┾┄ */(a)];
            flag2 = true;
            axxxx = abyte2;
            a.spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte2, 0, axxx);
            sprtwr axxxxxxx = sprupy.spr_u251D__u2590_/* $VF was: spr┝▐ */(null, (short)ax, axx, 0, axxx, axxxx);
            axxxxxxx.spr_u251E__u2543_/* $VF was: spr┞╃ */((Integer)axxxxxx.spr_u2447_/* $VF was: spr⑇ */());
            spryrax = axxxxxx;
            spragp.spr_u2545__u00AC_/* $VF was: spr╅¬ */(axxxxxx.spr_u2447_/* $VF was: spr⑇ */(), axxxxxxx);
         }

         sprtxba.spr_u2031_ = (spryaz)spragp.spr_u2447__u00A9_/* $VF was: spr⑇© */(sprsmy.spr_u2500__u258F_/* $VF was: spr─▏ */());
         spralq spralq;
         (spralq = new spralq()).put(sprsmy.spr_u2500__u258F_/* $VF was: spr─▏ */(), null);
         Iterator axxxxxxx = sprtxba.spr_u2031_.spr_u2031_.iterator();

         while (axxxxxxx.hasNext()) {
            sprnty axxxxxxxx;
            if ((axxxxxxxx = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */((sprtwr)axxxxxxx.next(), sprnty.class)) != null && axxxxxxxx.spr_u203C_ != null) {
               Iterator iterator1 = axxxxxxxx.spr_u203C_.iterator();

               while (iterator1.hasNext()) {
                  spraky axxxxxxxxx;
                  if ((axxxxxxxxx = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(((sprqjy)iterator1.next()).spr_u2519__u2590_/* $VF was: spr┙▐ */(spraky.class), spraky.class))
                     != null) {
                     spralq.put(axxxxxxxxx.spr_u2505__u2590_/* $VF was: spr┅▐ */(), null);
                  }
               }
            }
         }

         sprsmy sprsmyx;
         sprsmy sprsmyxx = sprsmyx = sprsmy;

         while (sprsmyxx.spr_u2508__u2585_/* $VF was: spr┈▅ */() > 0) {
            a.spr_u25CF__u2501_/* $VF was: spr●━ */(sprsmyx.spr_u2508__u2585_/* $VF was: spr┈▅ */());
            ax = sprtxaa.spr_u253B__u25A5_/* $VF was: spr┻▥ */(a);
            axx = sprtxaa.spr_u253B__u25A5_/* $VF was: spr┻▥ */(a);
            abyte2 = new byte[axxx = sprtxaa.spr_u253E__u2504_/* $VF was: spr┾┄ */(a)];
            flag2 = true;
            axxxx = abyte2;
            a.spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte2, 0, axxx);
            sprsmy sprsmyxx2 = (sprsmy)sprupy.spr_u251D__u2590_/* $VF was: spr┝▐ */(null, (short)ax, axx, 0, axxx, axxxx);
            a.spr_u25CF__u2501_/* $VF was: spr●━ */(sprsmyxx2.spr_u253C__u2585_/* $VF was: spr┼▅ */());
            ax = sprtxaa.spr_u253B__u25A5_/* $VF was: spr┻▥ */(a);
            axx = sprtxaa.spr_u253B__u25A5_/* $VF was: spr┻▥ */(a);
            abyte2 = new byte[axxx = sprtxaa.spr_u253E__u2504_/* $VF was: spr┾┄ */(a)];
            flag2 = true;
            axxxx = abyte2;
            a.spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte2, 0, axxx);
            spryra spryrax2 = ((sprtoy)sprupy.spr_u251D__u2590_/* $VF was: spr┝▐ */(null, (short)ax, axx, 0, axxx, axxxx)).spr_u2026_.spr_u222D__u00AC_/* $VF was: spr∭¬ */();

            while (spryrax2.hasNext()) {
               if (!axxxxx.spr_u215F__u00AC_/* $VF was: spr⅟¬ */(spryrax2.spr_u2447_/* $VF was: spr⑇ */())) {
                  a.spr_u25CF__u2501_/* $VF was: spr●━ */(((Integer)spryrax2.spr_u2540_/* $VF was: spr╀ */()).intValue());
                  ax = sprtxaa.spr_u253B__u25A5_/* $VF was: spr┻▥ */(a);
                  axx = sprtxaa.spr_u253B__u25A5_/* $VF was: spr┻▥ */(a);
                  axxx = sprtxaa.spr_u253E__u2504_/* $VF was: spr┾┄ */(a);
                  int l = axx != 1000 && axx != 1006 && axx != 1016 ? 0 : 1;
                  if (l == 0 || l != 0 && spralq.containsKey(spryrax.spr_u2447_/* $VF was: spr⑇ */())) {
                     axxxxx.spr_u2545__u00AC_/* $VF was: spr╅¬ */(spryrax.spr_u2447_/* $VF was: spr⑇ */(), spryrax.spr_u2540_/* $VF was: spr╀ */());
                     byte[] abyte1 = new byte[axxx];
                     boolean flag1 = true;
                     axxxx = abyte1;
                     a.spr_u2586__u00AC_/* $VF was: spr▆¬ */(axxxx, 0, axxx);
                     sprtwr axxxxxxxx = sprupy.spr_u251D__u2590_/* $VF was: spr┝▐ */(null, (short)ax, axx, 0, axxx, axxxx);
                     axxxxxxxx.spr_u251E__u2543_/* $VF was: spr┞╃ */((Integer)spryrax.spr_u2447_/* $VF was: spr⑇ */());
                     spragp.spr_u2545__u00AC_/* $VF was: spr╅¬ */(spryrax.spr_u2447_/* $VF was: spr⑇ */(), axxxxxxxx);
                  }
               }
            }

            sprsmyx = sprsmyxx2;
         }

         axxxxxx = spragp.spr_u222D__u00AC_/* $VF was: spr∭¬ */();

         while (axxxxxx.hasNext()) {
            Object object;
            if (!((object = axxxxxx.spr_u2540_/* $VF was: spr╀ */()) instanceof spryaz) && !(object instanceof sprgly) && !(object instanceof sprljy)) {
               spralq.put(axxxxxx.spr_u2447_/* $VF was: spr⑇ */(), null);
            }
         }

         for (Object entry : spragp) {
            sprnyja sprnyja = (sprnyja)entry;
            if (spralq.containsKey(sprnyja.getKey())) {
               sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, sprnyja.getValue());
            }
         }

         sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, sprtoy);
         sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, sprsmy);
      } catch (sprcqq sprcqq) {
         throw new sprpvaa(sprrmo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006e0f!db~ex k!*gZ*} x\u0015e,d1*\u0001e&\u007f(o+~g*7o&e7nk"), sprcqq);
      }

      sprtxba.spr_u2019_ = sprvky.spr_u224C__u2590_/* $VF was: spr≌▐ */(null, sprwvn);
      sprwvn sprwvnx;
      long[] along1 = new long[(sprwvnx = sprtxba.spr_u2019_.spr_u257D__u258F_/* $VF was: spr╽▏ */()).size()];
      boolean flag = true;
      long[] along = along1;

      int k;
      for (int i1 = k = 0; i1 < sprwvnx.size(); i1 = k) {
         sprgly sprgly = (sprgly)sprwvnx.get(k);
         spraky spraky = (spraky)((sprqjy)sprtxba.spr_u2031_.spr_u2594__u2588_/* $VF was: spr▔█ */(sprgly.spr_u2521__u2543_/* $VF was: spr┡╃ */()).get(0))
            .spr_u2519__u2590_/* $VF was: spr┙▐ */(spraky.class);
         int k1 = k;
         long l1 = spraky.spr_u25A1__u2541_/* $VF was: spr□╁ */();
         k++;
         along[k1] = l1;
      }

      for (int j1 = k = 0; j1 < sprwvnx.size(); j1 = ++k) {
         sprgly sprgly = (sprgly)sprwvnx.get(k);
         if ((along[k] & 4294967295L & 2147483648L) == 0L) {
            i++;
         }
      }

      return i;
   }

   public static void resetDefaultFontName() {
      sprrbca.spr_u2339_ = "";
      sprigp.spr_u232C__u2527_/* $VF was: spr⌬┧ */();
      sprigp.spr_u224B_ = true;
   }

   @Override
   public void dispose() {
      super.dispose();
      sprgpaa.spr_u2020_.clear();
      this.spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u2595__uFEFF__u2014_ = null;
      this.spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u2020_ = null;
      this.spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u2509_ = null;
      this.spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u233B_ = null;
      super.spr_u2031_ = null;
   }

   public void isSlideSizeAutoFit(boolean i) {
      this.spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u322F__u20E0__u2154_/* $VF was: spr㈯⃠⅔ */((boolean)i);
   }

   public boolean isHighQualityImage() {
      return super.spr_u2031_.getHighQualityImage();
   }

   public void spr_u3004__u2154_/* $VF was: spr〄⅔ */(sprgtja sprgtja, String s) throws DocumentEditException {
      this.spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u253D__u2154_/* $VF was: spr┽⅔ */().spr_u00A9__u2590_/* $VF was: spr©▐ */(sprgtja.spr_u21C6__u2030_/* $VF was: spr⇆‰ */(s));
   }

   @Override
   public void loadFromFile(String s, String s1) throws Exception {
      sprafba a;
      (a = new sprafba()).spr_u203C__u2504_/* $VF was: spr‼┄ */(s1);
      this.spr_u2103__u2154_/* $VF was: spr℃⅔ */(sprazia.spr_u2026__u2326__uFEFF__u2014_/* $VF was: spr…⌦﻿— */(s));
      super.spr_u2031_ = new sprrbca(s, a);
      super.spr_u2031_.spr_u2581__u2154_/* $VF was: spr▁⅔ */();
   }

   public void setEmbedTrueTypeFonts(boolean i) {
      this.spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u21C7_ = (boolean)i;
   }

   public static void clearCustomFonts() {
      sprigp.spr_u232C__u2527_/* $VF was: spr⌬┧ */().spr_u233B__u251F_/* $VF was: spr⌻┟ */();
      sprgpaa.spr_u2020_.clear();
   }

   public static int getSlidesCount(InputStream inputstream) {
      int i = 0;
      sprpdja a;
      sprpdja sprpdjax = a = sprqlca.spr_u2153__u2157_/* $VF was: spr⅓⅗ */(inputstream);
      i = sprpdjax.spr_u2501__u00A9_/* $VF was: spr━© */();
      sprpdjax.spr_u2509__u2502_/* $VF was: spr┉│ */(0L, 0);
      int ax = 0;
      if (i == 80) {
         sprpdjax = a;
         ax = spr_u203B__u2155_/* $VF was: spr※⅕ */(a);
      } else {
         sprpdjax = a;
         ax = spr_u2557__u2154_/* $VF was: spr╗⅔ */(a);
      }

      sprpdjax.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
      return ax;
   }

   public void setShowLoop(boolean i) {
      this.spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u2515__u2154_/* $VF was: spr┕⅔ */((boolean)i);
   }

   @Override
   public void loadFromFile(String s, FileFormat fileformat, String s1) throws Exception {
      sprafba a = new sprafba();
      a.spr_u203C__u2504_/* $VF was: spr‼┄ */(s1);
      a.spr_u00A7__u322C__u20DD_/* $VF was: spr§㈬⃝ */(sprcxba.spr_u224C__u3028_/* $VF was: spr≌〨 */(fileformat));
      this.spr_u2103__u2154_/* $VF was: spr℃⅔ */(sprazia.spr_u2026__u2326__uFEFF__u2014_/* $VF was: spr…⌦﻿— */(s));
      super.spr_u2031_ = new sprrbca(s, a);
      super.spr_u2031_.spr_u2581__u2154_/* $VF was: spr▁⅔ */();
   }

   public void spr_u253D__u2155_/* $VF was: spr┽⅕ */(SaveToHtmlOption savetohtmloption) {
      this.spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u253D__u2155_/* $VF was: spr┽⅕ */(savetohtmloption);
   }

   public INoteMasterSlide getNotesMaster() {
      return this.spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u253C__u2154_/* $VF was: spr┼⅔ */();
   }

   @Override
   public int print(Graphics graphics, PageFormat pageformat, int i) throws PrinterException {
      return this.spr_u2547__u2154_/* $VF was: spr╇⅔ */().print(graphics, pageformat, i);
   }

   public void setUseTimings(boolean i) {
      this.spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u2545__u2551_/* $VF was: spr╅║ */((boolean)i);
   }

   public boolean isPasswordProtected(InputStream inputstream) throws Exception {
      if (super.spr_u2031_ == null) {
         super.spr_u2031_ = new sprrbca();
      }

      return super.spr_u2031_.spr_u2540__u2154_/* $VF was: spr╀⅔ */(spreen.spr_u2591__u2501_/* $VF was: spr░━ */(inputstream));
   }

   public SlideSize getSlideSize() {
      return this.spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u2539__u2589_/* $VF was: spr┹▉ */();
   }

   public Presentation(String s, FileFormat fileformat) throws Exception {
      this.loadFromFile(s, fileformat);
   }

   @Override
   public void loadFromFile(String s, FileFormat fileformat) throws Exception {
      sprafba a = new sprafba();
      a.spr_u00A7__u322C__u20DD_/* $VF was: spr§㈬⃝ */(sprcxba.spr_u224C__u3028_/* $VF was: spr≌〨 */(fileformat));
      this.spr_u2103__u2154_/* $VF was: spr℃⅔ */(sprazia.spr_u2026__u2326__uFEFF__u2014_/* $VF was: spr…⌦﻿— */(s));
      Presentation presentation1;
      if (a.spr_u2122__u322C__u20DD_/* $VF was: spr™㈬⃝ */() == sprveba.spr_u2019_) {
         presentation1 = this;
         super.spr_u2031_ = new sprrbca();
         super.spr_u2031_.spr_u215C__u2154_/* $VF was: spr⅜⅔ */(s);
      } else {
         presentation1 = this;
         super.spr_u2031_ = new sprrbca(s, a);
      }

      ((_Presentation)presentation1).spr_u2031_.spr_u2581__u2154_/* $VF was: spr▁⅔ */();
   }

   public byte[] saveToOneSVG() {
      return this.spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u2536__u2154_/* $VF was: spr┶⅔ */();
   }

   public boolean getShowAnimation() {
      return this.spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u252F__u2555_/* $VF was: spr┯╕ */();
   }

   public void setGrayLevelForPrint(boolean i) {
      this.spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u2518__u2154_/* $VF was: spr┘⅔ */((boolean)i);
   }

   public static void setCustomFontsFolder(String s) {
      sprrbca.spr_u00B6__u251F_/* $VF was: spr¶┟ */(s);
   }

   public void spr_u2536__u2155_/* $VF was: spr┶⅕ */(SaveToPdfOption savetopdfoption) {
      this.spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u2536__u2155_/* $VF was: spr┶⅕ */(savetopdfoption);
   }

   public byte[] saveToOneSVGZ(int i, int j) {
      return this.spr_u2541__u2154_/* $VF was: spr╁⅔ */(this.spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u2501__u2155_/* $VF was: spr━⅕ */(i, j));
   }

   public void print(sprjhq sprjhq) {
      this.spr_u2526__u2155_/* $VF was: spr┦⅕ */();
      if (sprjhq == null) {
         throw new NullPointerException(sprqwl.spr_u2156__u201C_/* $VF was: spr⅖“ */("c\u0012z\u000eg\u0005a3v\u0014g\t}\u0007`"));
      }

      this.spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u2524__u2154_/* $VF was: spr┤⅔ */(sprjhq, null);
   }

   public List<byte[]> saveToSVGZ() {
      sprabka a;
      int i = (a = this.spr_uFE3B__u2155_/* $VF was: spr︻⅕ */()).size();
      ArrayList arraylist = new ArrayList();

      int ax;
      for (int k = ax = 0; k < i; k = ax) {
         byte[] abyte = (byte[])a.spr_u224C__u2546_/* $VF was: spr≌╆ */();
         ax++;
         arraylist.add(this.spr_u2541__u2154_/* $VF was: spr╁⅔ */(abyte));
      }

      return arraylist;
   }

   public Presentation(InputStream inputstream, FileFormat fileformat) throws Exception {
      this.spr_u2523__u2155_/* $VF was: spr┣⅕ */(spreen.spr_u2591__u2501_/* $VF was: spr░━ */(inputstream), fileformat);
   }

   public void saveToFile(int i, int j, String s, FileFormat fileformat) throws Exception {
      if (i < 0) {
         i = 0;
      }

      if (j >= this.getSlides().getCount()) {
         j = this.getSlides().getCount() - 1;
      }

      this.getSlides().spr_u203C_ = new sprwvn();

      int a;
      for (int j1 = a = this.getSlides().spr_u2026_.size() - 1; j1 >= 0; j1 = --a) {
         ISlide ax = (ISlide)this.getSlides().spr_u2026_.get(a);
         this.getSlides().spr_u203C_.add(ax);
         if (a < i || a > j) {
            this.getSlides().spr_u2026_.removeAt(a);
         }
      }

      this.setFirstSlideNumber((a = this.getFirstSlideNumber()) + i);
      this.saveToFile(s, fileformat);
      this.getSlides().spr_u2026_.clear();

      int l;
      for (int i1 = l = this.getSlides().spr_u203C_.size() - 1; i1 >= 0; i1 = l) {
         ISlide islide1 = (ISlide)this.getSlides().spr_u203C_.get(l);
         SlideCollection slidecollection = this.getSlides();
         l--;
         slidecollection.spr_u2026_.add(islide1);
      }

      this.setFirstSlideNumber(a);
   }

   public WavAudioCollection getWavAudios() {
      return this.spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u322B__u20E1__u2154_/* $VF was: spr㈫⃡⅔ */();
   }

   public Presentation(sprrbca sprrbca) {
      super.spr_u2031_ = sprrbca;
   }

   public void setShowAnimation(boolean i) {
      this.spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u2516__u2555_/* $VF was: spr┖╕ */((boolean)i);
   }

   public boolean getStrictFirstAndLastCharacters() {
      return this.spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u2508_;
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public byte[] getBytes() throws Exception {
      byte[] abyte = null;
      sprpdja sprpdja = new sprpdja();
      boolean flag = false /* VF: Semaphore variable */;

      try {
         flag = true;
         this.spr_u2547__u2154_/* $VF was: spr╇⅔ */()
            .spr_u2156__u2592_/* $VF was: spr⅖▒ */(
               sprpdja, sprcxba.spr_u21AE__u3028_/* $VF was: spr↮〨 */(this.spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u252B__u25A0_/* $VF was: spr┫■ */().spr_u2122__u322C__u20DD_/* $VF was: spr™㈬⃝ */())
            );
         byte[] abyte1 = new byte[(int)sprpdja.spr_u25A6_/* $VF was: spr▦ */()];
         boolean flag1 = true;
         abyte = abyte1;
         System.arraycopy(sprpdja.spr_u2584__u222B_/* $VF was: spr▄∫ */(), 0, abyte, 0, abyte.length);
         flag = false;
      } finally {
         if (flag) {
            if (sprpdja != null) {
               sprpdja.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
            }
         }
      }

      if (sprpdja != null) {
         sprpdja.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
         return abyte;
      } else {
         return abyte;
      }
   }

   public Presentation() {
   }

   public void setPageSize(float f, float f1, boolean i) throws Exception {
      this.spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u222F__u2155_/* $VF was: spr∯⅕ */(f, f1, (boolean)i);
      this.spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u2539__u2589_/* $VF was: spr┹▉ */().spr_u3028__u2153_/* $VF was: spr〨⅓ */(f, f1, (boolean)i);
   }

   public PageSlideCount getSlideCountPerPageForPrint() {
      return this.spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u25A5__u2154_/* $VF was: spr▥⅔ */();
   }

   public boolean isSlideFrameForPrint() {
      return this.spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u2521__u2155_/* $VF was: spr┡⅕ */();
   }

   public void setDateTime(Date date, String s) throws DocumentEditException {
      this.spr_u3004__u2154_/* $VF was: spr〄⅔ */(sprgtja.spr_u2021__u2444__uFEFF__u2014_/* $VF was: spr‡⑄﻿— */(date), s);
   }

   public SaveToHtmlOption getSaveToHtmlOption() {
      return this.spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u250C__u2154_/* $VF was: spr┌⅔ */();
   }

   public void setFooterText(String s) throws DocumentEditException {
      this.spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u253D__u2154_/* $VF was: spr┽⅔ */().spr_u2511__u2587_/* $VF was: spr┑▇ */(s);
   }

   public List<byte[]> spr_u2550__u2155_/* $VF was: spr═⅕ */(int i, int j, boolean k) {
      this.spr_u2526__u2155_/* $VF was: spr┦⅕ */();
      ArrayList arraylist = new ArrayList();
      if (i < 0) {
         i = 0;
      }

      if (j >= this.getSlides().getCount()) {
         j = this.getSlides().getCount() - 1;
      }

      if (i > j) {
         i = j;
      }

      spralq spralq = new spralq();
      sprjhca a;
      (a = new sprjhca()).spr_u2018_ = true;
      sprkrz sprkrz = new sprrpaa();

      try {
         ExecutorService executorservice = Executors.newFixedThreadPool(10);
         ArrayList arraylist1 = new ArrayList();

         int ax;
         for (int j1 = ax = i; j1 <= j && (!sprcxba.spr_u2031_ || ax <= 9) && (!sprcxba.spr_u215E__u3027_/* $VF was: spr⅞〧 */() || ax <= 10); j1 = ++ax) {
            sprnwba axx;
            if ((axx = (sprnwba)this.getSlides().get(ax)) != null) {
               sprvaca sprvaca = new sprvaca(axx, true, sprkrz, spralq, a, FileFormat.spr_u201D_);
               Future future = executorservice.submit(sprvaca);
               arraylist1.add(future);
            }
         }

         for (int i1 = ax = 0; i1 < arraylist1.size(); i1 = ++ax) {
            if (k) {
               byte[] abyte = this.spr_u2541__u2154_/* $VF was: spr╁⅔ */((byte[])((Future)arraylist1.get(ax)).get());
               arraylist.add(abyte);
            } else {
               arraylist.add(((Future)arraylist1.get(ax)).get());
            }
         }

         executorservice.shutdown();
      } catch (Exception exception) {
      } finally {
         sprxt sprxt = null;
         Iterator iterator = spralq.spr_u2551__u00AC_/* $VF was: spr║¬ */().iterator();

         while (iterator.hasNext()) {
            Object ax;
            if ((ax = iterator.next()) instanceof sprxt) {
               (sprxt = (sprxt)ax).dispose();
            }
         }
      }

      return arraylist;
   }

   public boolean getUseTimings() {
      return this.spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u2327__u2550_/* $VF was: spr⌧═ */();
   }

   public void setDateTime(Date date) throws DocumentEditException {
      this.spr_u2525__u2588_/* $VF was: spr┥█ */(sprgtja.spr_u2021__u2444__uFEFF__u2014_/* $VF was: spr‡⑄﻿— */(date));
   }

   public void setShowType(SlideShowType slideshowtype) {
      this.spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u2523__u2154_/* $VF was: spr┣⅔ */(slideshowtype);
   }

   @Override
   public void loadFromStream(spreen spreen, FileFormat fileformat, String s) throws Exception {
      sprafba a = new sprafba();
      a.spr_u203C__u2504_/* $VF was: spr‼┄ */(s);
      a.spr_u00A7__u322C__u20DD_/* $VF was: spr§㈬⃝ */(sprcxba.spr_u224C__u3028_/* $VF was: spr≌〨 */(fileformat));
      super.spr_u2031_ = new sprrbca(spreen, a);
   }

   public FormatAndVersion getFormatAndVersion() {
      int i = 1;
      float f = 0.0F;

      Presentation presentation1;
      label57: {
         try {
            f = Float.parseFloat(((sprvnca)this.getDocumentProperty()).spr_u2541__u2157_/* $VF was: spr╁⅗ */());
         } catch (NumberFormatException numberformatexception) {
            i = 0;
            presentation1 = this;
            break label57;
         }

         presentation1 = this;
      }

      String s1;
      String s3;
      label53: {
         String s = presentation1.spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u25CD__u2515_/* $VF was: spr◍┕ */();
         s1 = "";
         if (i != 0) {
            if (f >= 12.0F && f < 14.0F) {
               s1 = sprrmo.spr_u2156__u201C_/* $VF was: spr⅖“ */("8u:r");
               s3 = s;
               break label53;
            }

            if (f >= 14.0F && f < 15.0F) {
               s1 = sprqwl.spr_u2156__u201C_/* $VF was: spr⅖“ */("R#Q#");
               s3 = s;
               break label53;
            }

            if (f >= 15.0F && f < 16.0F) {
               s1 = sprrmo.spr_u2156__u201C_/* $VF was: spr⅖“ */("8u;v");
               s3 = s;
               break label53;
            }

            if (f >= 16.0F) {
               s1 = sprqwl.spr_u2156__u201C_/* $VF was: spr⅖“ */("R#Q%");
            }
         }

         s3 = s;
      }

      String[] a;
      if ((a = s3.split(sprrmo.spr_u2156__u201C_/* $VF was: spr⅖“ */("Vk"))).length == 2) {
         String s2 = new StringBuilder().insert(0, a[1]).append(s1).toString();
         FormatAndVersion[] ax;
         int j = (ax = FormatAndVersion.values()).length;

         int axx;
         for (int l = axx = 0; l < j; l = ++axx) {
            FormatAndVersion formatandversion = ax[axx];
            if (s2.equalsIgnoreCase(formatandversion.getName())) {
               return formatandversion;
            }
         }
      }

      return FormatAndVersion.spr_u2031_;
   }

   @Override
   public void saveToFile(OutputStream outputstream, FileFormat fileformat) {
      sprpdja a = new sprpdja();
      this.spr_u2510__u2154_/* $VF was: spr┐⅔ */(a, fileformat);
      a.spr_u222D__u00AE_/* $VF was: spr∭® */();
      sprqlca.spr_u251C__u2158_/* $VF was: spr├⅘ */(a, outputstream);
   }

   public sprrbca spr_u2547__u2154_/* $VF was: spr╇⅔ */() {
      if (super.spr_u2031_ == null) {
         super.spr_u2031_ = new sprrbca();
      }

      return super.spr_u2031_;
   }

   @Override
   public void saveToFile(String s, FileFormat fileformat) throws Exception {
      this.spr_u2526__u2155_/* $VF was: spr┦⅕ */();
      FileFormat fileformat1;
      if (fileformat.getName().contains(sprqwl.spr_u2156__u201C_/* $VF was: spr⅖“ */("R#P$"))) {
         ((sprvnca)this.getDocumentProperty()).spr_uFE3C_ = "12.0000";
         fileformat1 = fileformat;
      } else if (fileformat.getName().contains(sprrmo.spr_u2156__u201C_/* $VF was: spr⅖“ */("8u;u"))) {
         ((sprvnca)this.getDocumentProperty()).spr_uFE3C_ = "14.0000";
         fileformat1 = fileformat;
      } else if (fileformat.getName().contains(sprqwl.spr_u2156__u201C_/* $VF was: spr⅖“ */("R#Q "))) {
         ((sprvnca)this.getDocumentProperty()).spr_uFE3C_ = "15.0000";
         fileformat1 = fileformat;
      } else {
         if (fileformat.getName().contains(sprrmo.spr_u2156__u201C_/* $VF was: spr⅖“ */("8u;s")) || fileformat.getName().contains(sprqwl.spr_u2156__u201C_/* $VF was: spr⅖“ */("R#Q*"))
            )
          {
            ((sprvnca)this.getDocumentProperty()).spr_uFE3C_ = "16.0000";
         }

         fileformat1 = fileformat;
      }

      Presentation presentation1 = this;
      label81: {
         if (fileformat1 == FileFormat.AUTO) {
            String s1 = sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(sprazia.spr_u2541__u2326__uFEFF__u2014_/* $VF was: spr╁⌦﻿— */(s)).toLowerCase();
            if (sprrmo.spr_u2156__u201C_/* $VF was: spr⅖“ */("$5z1").equals(s1)) {
               fileformat = FileFormat.PPT;
               presentation1 = this;
               break label81;
            }

            if (".pptx".equals(s1)) {
               fileformat = FileFormat.PPTX_2007;
               presentation1 = this;
               break label81;
            }

            if (sprqwl.spr_u2156__u201C_/* $VF was: spr⅖“ */("Nc\u0004u").equals(s1)) {
               fileformat = FileFormat.PDF;
               presentation1 = this;
               break label81;
            }

            if (sprrmo.spr_u2156__u201C_/* $VF was: spr⅖“ */("$=z6").equals(s1)) {
               fileformat = FileFormat.XPS;
               presentation1 = this;
               break label81;
            }

            if (sprqwl.spr_u2156__u201C_/* $VF was: spr⅖“ */("N|\u0006w").equals(s1)) {
               fileformat = FileFormat.OFD;
               presentation1 = this;
               break label81;
            }

            if (sprrmo.spr_u2156__u201C_/* $VF was: spr⅖“ */("kz5y=").equals(s1)) {
               fileformat = FileFormat.PPSX_2007;
               presentation1 = this;
               break label81;
            }

            if (sprqwl.spr_u2156__u201C_/* $VF was: spr⅖“ */("=\u0010c\u0014~").equals(s1)) {
               this.spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u2159__u2592_/* $VF was: spr⅙▒ */(s, spryyz.spr_u2046_);
               return;
            }

            if (sprrmo.spr_u2156__u201C_/* $VF was: spr⅖“ */("kz*~(").equals(s1)) {
               this.spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u2159__u2592_/* $VF was: spr⅙▒ */(s, spryyz.spr_u2023_);
               return;
            }

            if (sprqwl.spr_u2156__u201C_/* $VF was: spr⅖“ */("=\bg\r\u007f").equals(s1) || sprrmo.spr_u2156__u201C_/* $VF was: spr⅖“ */("$-~(").equals(s1)) {
               fileformat = FileFormat.HTML;
               presentation1 = this;
               break label81;
            }

            if (sprqwl.spr_u2156__u201C_/* $VF was: spr⅖“ */("Nw\u0010`").equals(s1)) {
               fileformat = FileFormat.DPS;
               presentation1 = this;
               break label81;
            }

            if (sprrmo.spr_u2156__u201C_/* $VF was: spr⅖“ */("$!z1").equals(s1)) {
               fileformat = FileFormat.DPT;
               presentation1 = this;
               break label81;
            }

            if (sprqwl.spr_u2156__u201C_/* $VF was: spr⅖“ */("N~\u0010'").equals(s1)) {
               fileformat = FileFormat.MP4;
               presentation1 = this;
               break label81;
            }

            if (sprrmo.spr_u2156__u201C_/* $VF was: spr⅖“ */("$2g3").equals(s1)) {
               fileformat = FileFormat.WMV;
            }
         }

         presentation1 = this;
      }

      presentation1.spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u2159__u2592_/* $VF was: spr⅙▒ */(s, sprcxba.spr_u2554__u3028_/* $VF was: spr╔〨 */(fileformat));
   }

   /**
    * Saves the requested export and an exact copy of its editable PPTX source beside it.
    * For example, {@code deck.pdf} produces {@code deck.pdf.editable.pptx}.
    *
    * @param path output path for the requested format
    * @param fileformat requested output format
    * @param sourcePptxPath path to the current editable PPTX source to copy
    * @return path of the editable PPTX companion
    * @throws Exception if either output cannot be written
    */
   public String saveToFileWithEditableSource(String path, FileFormat fileformat, String sourcePptxPath) throws Exception {
      Path sourcePptx = Path.of(sourcePptxPath);
      Path output = Path.of(path);
      if (!Files.isRegularFile(sourcePptx)
            || !sourcePptx.getFileName().toString().toLowerCase(java.util.Locale.ROOT).endsWith(".pptx")) {
         throw new IllegalArgumentException("sourcePptxPath must name an existing PPTX file");
      }
      Path editableOutput = Path.of(path + ".editable.pptx");
      Path normalizedSource = sourcePptx.toAbsolutePath().normalize();
      if (normalizedSource.equals(output.toAbsolutePath().normalize())
            || normalizedSource.equals(editableOutput.toAbsolutePath().normalize())) {
         throw new IllegalArgumentException("output paths must differ from sourcePptxPath");
      }

      this.saveToFile(path, fileformat);
      String editablePath = editableOutput.toString();
      Files.copy(sourcePptx, editableOutput, StandardCopyOption.REPLACE_EXISTING);
      return editablePath;
   }

   public void SelectSlidesForPrint(String... astring) {
      this.spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u2243__u2155_/* $VF was: spr≃⅕ */(astring);
   }

   public void removeAllDigitalSignatures() {
      this.spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u2512__u2154_/* $VF was: spr┒⅔ */();
   }

   public void removeEncryption() {
      this.spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u2520__u2155_/* $VF was: spr┠⅕ */();
   }

   public void setDateTimeVisible(boolean i) throws Exception {
      this.spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u253D__u2154_/* $VF was: spr┽⅔ */().spr_u2516__u2590_/* $VF was: spr┖▐ */((boolean)i);
   }

   public boolean isPasswordProtected(String s) throws Exception {
      spreen spreen = new sprgfja(s, 3, 1, 1);
      return this.spr_u2540__u2154_/* $VF was: spr╀⅔ */(spreen);
   }

   public void setNoteRetained(boolean i) {
      this.spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u25D1__u2154_/* $VF was: spr◑⅔ */((boolean)i);
   }

   public boolean getShowNarration() {
      return this.spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u232E__u2551_/* $VF was: spr⌮║ */();
   }

   public boolean getSlideNumberVisible() {
      return this.spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u253D__u2154_/* $VF was: spr┽⅔ */().spr_u258A__u2156_/* $VF was: spr▊⅖ */();
   }

   @Override
   public void loadFromFile(String s) throws Exception {
      this.spr_u2103__u2154_/* $VF was: spr℃⅔ */(sprazia.spr_u2026__u2326__uFEFF__u2014_/* $VF was: spr…⌦﻿— */(s));
      super.spr_u2031_ = new sprrbca(s);
      super.spr_u2031_.spr_u2581__u2154_/* $VF was: spr▁⅔ */();
   }

   public CommentAuthorCollection getCommentAuthors() {
      return this.spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u2530__u2155_/* $VF was: spr┰⅕ */();
   }

   public void setOrderForPrint(Order order) {
      this.spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u2531__u2154_/* $VF was: spr┱⅔ */(order);
   }

   public ISlide findSlide(int i) {
      return this.spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u2243__u322E__u20DE_/* $VF was: spr≃㈮⃞ */(i);
   }

   public boolean getFooterVisible() {
      return this.spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u253D__u2154_/* $VF was: spr┽⅔ */().spr_u2122__u2590_/* $VF was: spr™▐ */();
   }

   public static void setDefaultFontName(String s) {
      sprrbca.spr_u2339_ = s;
      sprigp.spr_u232C__u2527_/* $VF was: spr⌬┧ */();
      sprigp.spr_u224B_ = false;
   }

   public Presentation(spreen spreen, FileFormat fileformat) throws Exception {
      this.spr_u2523__u2155_/* $VF was: spr┣⅕ */(spreen, fileformat);
   }

   public void encrypt(String s) {
      this.spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u251B__u2155_/* $VF was: spr┛⅕ */(s);
   }

   public boolean getDateTimeVisible() {
      return this.spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u253D__u2154_/* $VF was: spr┽⅔ */().spr_u2013__u2590_/* $VF was: spr–▐ */();
   }

   public void setSlideNumberVisible(boolean i) throws Exception {
      this.spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u253D__u2154_/* $VF was: spr┽⅔ */().spr_u2156__u2156_/* $VF was: spr⅖⅖ */((boolean)i);
   }

   public void setStrictFirstAndLastCharacters(boolean i) {
      this.spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u2508_ = (boolean)i;
   }

   public Order getOrderForPrint() {
      return this.spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u253B__u2154_/* $VF was: spr┻⅔ */();
   }

   public SaveToSvgOption getSaveToSvgOption() {
      return this.spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u233E__u2155_/* $VF was: spr⌾⅕ */();
   }

   public void spr_u2476__u2154_/* $VF was: spr⑶⅔ */(SaveToPptxOption savetopptxoption) {
      this.spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u2476__u2154_/* $VF was: spr⑶⅔ */(savetopptxoption);
   }

   public void setSaveToVideoOption(SaveToVideoOption savetovideooption) {
      this.spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u2031__u2155_/* $VF was: spr‱⅕ */(savetovideooption);
   }

   public void setSlideNoVisible(boolean i) throws Exception {
      this.spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u253D__u2154_/* $VF was: spr┽⅔ */().spr_u2156__u2156_/* $VF was: spr⅖⅖ */((boolean)i);
   }

   @Override
   public void spr_u2523__u2155_/* $VF was: spr┣⅕ */(spreen spreen, FileFormat fileformat) throws Exception {
      super.spr_u2031_ = new sprrbca(spreen);
      super.spr_u2031_.spr_u2581__u2154_/* $VF was: spr▁⅔ */();
   }

   public boolean getShowLoop() {
      return this.spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u258A__u2154_/* $VF was: spr▊⅔ */();
   }

   public byte[] saveToOneSVG(int i, int j) {
      return this.spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u2501__u2155_/* $VF was: spr━⅕ */(i, j);
   }

   public void setSaveSubsetFonts(boolean i) {
      this.spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u233E_ = (boolean)i;
   }

   public void setBookmarkIdSeed(int i) {
      this.spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u2476_ = i;
   }

   public sprzga getDigitalSignatures() {
      return this.spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u250A__u2155_/* $VF was: spr┊⅕ */();
   }

   public TextStyle getDefaultTextStyle() {
      return this.spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u2159__u2583_/* $VF was: spr⅙▃ */();
   }

   public VideoCollection getVideos() {
      return this.spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u250D__u2155_/* $VF was: spr┍⅕ */();
   }

   public boolean isDigitallySigned() {
      return this.spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u2545__u2155_/* $VF was: spr╅⅕ */();
   }

   public void setAutoCompressPictures(boolean i) {
      this.spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u233A_ = (boolean)i;
   }

   public void setFirstSlideNumber(int i) {
      this.spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u2526_ = i;
   }

   public int getFirstSlideNumber() {
      return this.spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u2526_;
   }

   public String spr_u2532__u2155_/* $VF was: spr┲⅕ */() {
      return this.spr_u2031_;
   }

   public void spr_u222D__u2155_/* $VF was: spr∭⅕ */(sprudka sprudka) {
      this.spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u222D__u2155_/* $VF was: spr∭⅕ */(sprudka);
   }

   public int getBookmarkIdSeed() {
      return this.spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u2476_;
   }

   public IDocumentProperty getDocumentProperty() {
      return this.spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u2327__u2155_/* $VF was: spr⌧⅕ */();
   }

   public sprabka<byte[]> spr_uFE3B__u2155_/* $VF was: spr︻⅕ */() {
      this.spr_u2526__u2155_/* $VF was: spr┦⅕ */();
      return this.spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u2019__u2155_/* $VF was: spr’⅕ */();
   }

   public sprphja spr_u3181__u2154_/* $VF was: sprㆁ⅔ */() {
      return this.spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u2517__u2588_/* $VF was: spr┗█ */();
   }

   public void spr_u2525__u2588_/* $VF was: spr┥█ */(sprgtja sprgtja) throws DocumentEditException {
      this.spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u253D__u2154_/* $VF was: spr┽⅔ */().spr_u00A9__u2590_/* $VF was: spr©▐ */(sprgtja.toString());
   }

   public SlideCollection getSlides() {
      return this.spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u250A__u3181_/* $VF was: spr┊ㆁ */();
   }

   public void setDigitalSignature(sprzga sprzga) {
      this.spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u2595__u2154_/* $VF was: spr▕⅔ */((sprkmca)sprzga);
   }

   public boolean getAutoCompressPictures() {
      return this.spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u233A_;
   }

   @Override
   public spreen spr_u25D1__u250D_/* $VF was: spr◑┍ */() throws Exception {
      sprpdja sprpdja = new sprpdja();
      this.spr_u2547__u2154_/* $VF was: spr╇⅔ */()
         .spr_u2156__u2592_/* $VF was: spr⅖▒ */(
            sprpdja, sprcxba.spr_u21AE__u3028_/* $VF was: spr↮〨 */(this.spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u252B__u25A0_/* $VF was: spr┫■ */().spr_u2122__u322C__u20DD_/* $VF was: spr™㈬⃝ */())
         );
      return sprpdja;
   }

   public void isHighQualityImage(boolean i) {
      super.spr_u2031_.setHighQualityImage((boolean)i);
   }

   public void deleteMacros() {
      if (this.spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u224B_ != null
         && this.spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u224B_.spr_u2031_ != null
         && this.spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u224B_.spr_u2031_.spr_u2532__u2590_/* $VF was: spr┲▐ */() != null
         && this.spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u224B_.spr_u2031_.spr_u2532__u2590_/* $VF was: spr┲▐ */().spr_u00AE__u2589_/* $VF was: spr®▉ */() != null) {
         this.spr_u2547__u2154_/* $VF was: spr╇⅔ */()
            .spr_u224B_
            .spr_u2031_
            .spr_u2532__u2590_/* $VF was: spr┲▐ */()
            .spr_u00AE__u2589_/* $VF was: spr®▉ */()
            .spr_u2102__u258E_/* $VF was: sprℂ▎ */()
            .spr_u253F__u258E_/* $VF was: spr┿▎ */(false);
      }

      this.spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u2512__u2155_/* $VF was: spr┒⅕ */();
   }

   public static boolean spr_u2540__u2155_/* $VF was: spr╀⅕ */(long i, sprzlca sprzlca) {
      Iterator iterator = sprzlca.getShapes().iterator();

      while (iterator.hasNext()) {
         IShape a;
         if ((a = (IShape)iterator.next()).getPlaceholder() != null && i == a.getPlaceholder().getIndex()) {
            return true;
         }
      }

      return false;
   }

   public SaveToPptxOption getSaveToPptxOption() {
      return this.spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u253E__u2155_/* $VF was: spr┾⅕ */();
   }

   public Dimension2D getNotesSlideSize() {
      return sprphja.spr_u252F__u232D__uFEFF__u2014_/* $VF was: spr┯⌭﻿— */(this.spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u2517__u2588_/* $VF was: spr┗█ */());
   }

   public TagCollection getTagsList() {
      return this.spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u2505__u2154_/* $VF was: spr┅⅔ */();
   }
}
