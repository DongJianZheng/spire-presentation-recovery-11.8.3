package com.spire.presentation.packages;

import java.lang.reflect.InvocationTargetException;

import com.spire.presentation.ActiveSlide;
import com.spire.presentation.AppException;
import com.spire.presentation.IOleObject;
import com.spire.presentation.ShapeCollection;
import com.spire.presentation.Shape;
import com.spire.presentation.TextLineFormat;
import com.spire.presentation.TriState;
import com.spire.presentation.drawing.EffectDag;
import com.spire.presentation.drawing.FillFormat;
import com.spire.presentation.drawing.GraphicFrame;
import com.spire.presentation.drawing.PictureFillFormat;
import com.spire.presentation.drawing.PictureFillType;

public class sprkcca extends sprjnr implements IOleObject {
   private String spr_u233B_;
   public static final String spr_u224C_ = "http://schemas.openxmlformats.org/presentationml/2006/ole";
   private String spr_u232D_ = "";
   public PictureFillFormat spr_u222E_;
   public static final String spr_u232C_ = "http://schemas.openxmlformats.org/officeDocument/2006/relationships/package";
   public boolean spr_u224B_;
   public static spragp spr_uFE34_ = new spragp();
   public static final String spr_u2042_ = "urn:schemas-microsoft-com:vml";
   public static final String spr_u2030_ = "http://schemas.openxmlformats.org/drawingml/2006/chart";
   private boolean spr_uFE3C_;
   private String spr_u2023_;
   public static final String spr_u2013_ = "<xml xmlns:v=\"urn:schemas-microsoft-com:vml\" xmlns:o=\"urn:schemas-microsoft-com:office:office\" xmlns:p=\"urn:schemas-microsoft-com:office:powerpoint\" xmlns:oa=\"urn:schemas-microsoft-com:office:activation\"> <o:shapelayout v:ext=\"edit\"> <o:idmap v:ext=\"edit\" data=\"1\" /> </o:shapelayout><v:shapetype id=\"_x0000_t75\" coordsize=\"21600,21600\" o:spt=\"75\" o:preferrelative=\"t\" path=\"m@4@5l@4@11@9@11@9@5xe\" filled=\"f\" stroked=\"f\"><v:stroke joinstyle=\"miter\"/> <v:formulas><v:f eqn=\"if lineDrawn pixelLineWidth 0\"/><v:f eqn=\"sum @0 1 0\"/><v:f eqn=\"sum 0 0 @1\"/><v:f eqn=\"prod @2 1 2\"/><v:f eqn=\"prod @3 21600 pixelWidth\"/><v:f eqn=\"prod @3 21600 pixelHeight\"/><v:f eqn=\"sum @0 0 1\"/><v:f eqn=\"prod @6 1 2\"/><v:f eqn=\"prod @7 21600 pixelWidth\"/><v:f eqn=\"sum @8 21600 0\"/><v:f eqn=\"prod @7 21600 pixelHeight\"/><v:f eqn=\"sum @10 21600 0\"/></v:formulas><v:path o:extrusionok=\"f\" gradientshapeok=\"t\" o:connecttype=\"rect\"/><o:lock v:ext=\"edit\" aspectratio=\"t\"/></v:shapetype></xml>";
   private spryfz spr_uFEFF__u2014_;
   private final String spr_u00AC_;
   private String spr_uFE3B_ = "";
   public boolean spr_u203B_;
   private boolean spr_u00A7_;
   public sprhbz spr_u2046_;
   public static final String spr_u2122_ = "<xml xmlns:{0}=\"urn:schemas-microsoft-com:vml\"xmlns:{1}=\"urn:schemas-microsoft-com:office:office\"xmlns:{2}=\"urn:schemas-microsoft-com:office:powerpoint\"xmlns:{3}=\"urn:schemas-microsoft-com:office:activation\"><{1}:shapelayout {0}:ext=\"edit\"><{1}:idmap {0}:ext=\"edit\" data=\"1\"/></{1}:shapelayout><{0}:shapetype id=\"_x0000_t75\" coordsize=\"21600,21600\" {1}:spt=\"75\"{1}:preferrelative=\"t\" path=\"m@4@5l@4@11@9@11@9@5xe\" filled=\"f\" stroked=\"f\"><{0}:stroke joinstyle=\"miter\"/><{0}:formulas><{0}:f eqn=\"if lineDrawn pixelLineWidth 0\"/><{0}:f eqn=\"sum @0 1 0\"/><{0}:f eqn=\"sum 0 0 @1\"/><{0}:f eqn=\"prod @2 1 2\"/><{0}:f eqn=\"prod @3 21600 pixelWidth\"/><{0}:f eqn=\"prod @3 21600 pixelHeight\"/><{0}:f eqn=\"sum @0 0 1\"/><{0}:f eqn=\"prod @6 1 2\"/><{0}:f eqn=\"prod @7 21600 pixelWidth\"/><{0}:f eqn=\"sum @8 21600 0\"/><{0}:f eqn=\"prod @7 21600 pixelHeight\"/><{0}:f eqn=\"sum @10 21600 0\"/></{0}:formulas><{0}:path {1}:extrusionok=\"f\" gradientshapeok=\"t\" {1}:connecttype=\"rect\"/><{1}:lock {0}:ext=\"edit\" aspectratio=\"t\"/></{0}:shapetype></xml>";
   public static final String spr_u2021_ = "urn:schemas-microsoft-com:office:powerpoint";
   public sprdaa spr_u2022_;
   private byte[] spr_u00AE_;
   public sprehca spr_u00A9_;
   public static final String spr_u2019_ = "http://schemas.openxmlformats.org/officeDocument/2006/relationships";
   public static final String spr_u00B6_ = "http://schemas.openxmlformats.org/officeDocument/2006/relationships/oleObject";
   private final String spr_u201C_;
   public static final String spr_u2018_ = "http://schemas.openxmlformats.org/officeDocument/2006/relationships/image";
   public static final String spr_u2020_ = "urn:schemas-microsoft-com:office:office";
   private final String spr_u2026_;
   private final String spr_u203C_;
   private final String spr_u201D_;
   public static final String spr_u2031_ = "urn:schemas-microsoft-com:office:activation";

   public sprrar spr_u246B__u2153_/* $VF was: spr⑫⅓ */() throws Exception {
      if (this.spr_u222E_.getPicture().getEmbedImage() == null) {
         spreen a;
         if ((
               a = sprllia.spr_u2532__u2242__uFEFF__u2014_/* $VF was: spr┲≂﻿— */()
                  .spr_u232C__u2243__uFEFF__u2014_/* $VF was: spr⌬≃﻿— */(new StringBuilder().insert(0, sprrraa.spr_u00AE_).append(spryqp.spr_u2156__u201C_/* $VF was: spr⅖“ */(".H,")).toString())
            )
            == null) {
            throw new AppException(
               sprolo.spr_u2156__u201C_/* $VF was: spr⅖“ */("#A\u0016\\\u0005M\u0003]FK\u0003J\tL\u0014Z\u0003\u0019\u0002V\u0003JFW\tMF\\\u001eP\u0015MH")
            );
         } else {
            return spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(
               this.getPresentation().spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u251C__u2155_/* $VF was: spr├⅕ */().spr_u258B__u3004_/* $VF was: spr▋〄 */(sprgmja.spr_u21C7__u201C_/* $VF was: spr⇇“ */(a)),
               sprrar.class
            );
         }
      } else {
         return spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u222E_.getPicture().getEmbedImage(), sprrar.class);
      }
   }

   @Override
   public void setObjectName(String s) {
      this.spr_u232D_ = s;
   }

   @Override
   public void setLinkFilePath(String s) throws Exception {
      if (s != null && !"".equals(s)) {
         this.spr_uFE3C_ = true;
         this.spr_u2023_ = s;

         try {
            sprazia.spr_u2579__u2326__uFEFF__u2014_/* $VF was: spr╹⌦﻿— */(this.spr_u2023_);
         } catch (Exception exception) {
            spraqaa.spr_u232C__u25A4_/* $VF was: spr⌬▤ */(exception);
            this.spr_u233B_ = null;
         }
      } else {
         this.spr_u2023_ = this.spr_u233B_ = "";
      }
   }

   static {
      spragp spragp = spr_uFE34_;
      String s = spryqp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001df\u001b{\u00140\u000bv\u001d{\f0I,");
      String[] astring = new String[3];
      boolean flag = true;
      astring[0] = sprolo.spr_u2156__u201C_/* $VF was: spr⅖“ */("HA\nJ\u001e");
      astring[1] = "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet";
      astring[2] = "1";
      spragp.spr_u2545__u00AC_/* $VF was: spr╅¬ */(s, astring);
      spragp = spr_uFE34_;
      s = spryqp.spr_u2156__u201C_/* $VF was: spr⅖“ */("{\u0000}\u001drVm\u0010{\u001djV&");
      astring = new String[3];
      flag = true;
      astring[0] = sprolo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017\u001eU\u0015");
      astring[1] = "application/vnd.ms-excel";
      astring[2] = "0";
      spragp.spr_u2545__u00AC_/* $VF was: spr╅¬ */(s, astring);
      spragp = spr_uFE34_;
      s = spryqp.spr_u2156__u201C_/* $VF was: spr⅖“ */("{\u0000}\u001drV}\u0010\u007f\njV&");
      astring = new String[3];
      flag = true;
      astring[0] = sprolo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017\u001eU\u0015");
      astring[1] = "application/vnd.ms-excel";
      astring[2] = "0";
      spragp.spr_u2545__u00AC_/* $VF was: spr╅¬ */(s, astring);
      spragp = spr_uFE34_;
      s = spryqp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000fq\nzVz\u0017}\rs\u001dp\f0I,");
      astring = new String[3];
      flag = true;
      astring[0] = sprolo.spr_u2156__u201C_/* $VF was: spr⅖“ */("H]\tZ\u001e");
      astring[1] = "application/vnd.openxmlformats-officedocument.wordprocessingml.document";
      astring[2] = "1";
      spragp.spr_u2545__u00AC_/* $VF was: spr╅¬ */(s, astring);
      spragp = spr_uFE34_;
      s = spryqp.spr_u2156__u201C_/* $VF was: spr⅖“ */("i\u0017l\u001c0\u001cq\u001bk\u0015{\u0016jV&");
      astring = new String[3];
      flag = true;
      astring[0] = sprolo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017\u0002V\u0005");
      astring[1] = "application/msword";
      astring[2] = "0";
      spragp.spr_u2545__u00AC_/* $VF was: spr╅¬ */(s, astring);
      spragp = spr_uFE34_;
      s = spryqp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\bq\u000f{\nn\u0017w\u0016jVm\u0010q\u000f0I,");
      astring = new String[3];
      flag = true;
      astring[0] = ".pptx";
      astring[1] = "application/vnd.openxmlformats-officedocument.presentationml.presentation";
      astring[2] = "1";
      spragp.spr_u2545__u00AC_/* $VF was: spr╅¬ */(s, astring);
      spragp = spr_uFE34_;
      s = sprolo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016V\u0011\\\u0014I\tP\bMHJ\u000eV\u0011\u0017^");
      astring = new String[3];
      flag = true;
      astring[0] = spryqp.spr_u2156__u201C_/* $VF was: spr⅖“ */("Vn\bj");
      astring[1] = "application/vnd.ms-powerpoint";
      astring[2] = "0";
      spragp.spr_u2545__u00AC_/* $VF was: spr╅¬ */(s, astring);
      spragp = spr_uFE34_;
      s = sprolo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016V\u0011\\\u0014I\tP\bMHJ\nP\u0002\\H\bT");
      astring = new String[3];
      flag = true;
      astring[0] = spryqp.spr_u2156__u201C_/* $VF was: spr⅖“ */("0\u000br\u001cf");
      astring[1] = "application/vnd.openxmlformats-officedocument.presentationml.slide";
      astring[2] = "1";
      spragp.spr_u2545__u00AC_/* $VF was: spr╅¬ */(s, astring);
      spragp = spr_uFE34_;
      s = sprolo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\\u001eZ\u0003UHJ\u000e\\\u0003M\u000bX\u0005K\t\\\bX\u0004U\u0003]H\bT");
      astring = new String[3];
      flag = true;
      astring[0] = spryqp.spr_u2156__u201C_/* $VF was: spr⅖“ */("0\u0000r\u000bs");
      astring[1] = "application/vnd.ms-excel.sheet.macroEnabled.12";
      astring[2] = "1";
      spragp.spr_u2545__u00AC_/* $VF was: spr╅¬ */(s, astring);
   }

   public boolean spr_u222F__u2153_/* $VF was: spr∯⅓ */() {
      return this.spr_u203B_;
   }

   public String spr_u244A__u2154_/* $VF was: spr⑊⅔ */() {
      String s = this.getProgId().toLowerCase();
      Object a;
      return (a = spr_uFE34_.spr_u2447__u00A9_/* $VF was: spr⑇© */(s)) == null ? "application/vnd.openxmlformats-officedocument.oleObject" : ((String[])a)[1];
   }

   @Override
   public boolean isIconVisible() {
      return this.spr_u00A7_;
   }

   public String spr_u2022__u2153_/* $VF was: spr•⅓ */() {
      String s = this.getProgId().toLowerCase();
      Object a;
      return (a = spr_uFE34_.spr_u2447__u00A9_/* $VF was: spr⑇© */(s)) == null ? sprolo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017\u0004P\b") : ((String[])a)[0];
   }

   @Override
   public boolean isObjectLink() {
      return this.spr_uFE3C_;
   }

   @Override
   public void isIconVisible(boolean i) {
      this.spr_u00A7_ = (boolean)i;
   }

   @Override
   public void setData(byte[] abyte) {
      sprkcca sprkcca;
      if (abyte != null) {
         this.spr_uFE3C_ = false;
         byte[] abyte1 = new byte[abyte.length];
         boolean flag = true;
         this.spr_u00AE_ = abyte1;
         System.arraycopy(abyte, 0, this.spr_u00AE_, 0, abyte.length);
         sprkcca = this;
      } else {
         sprkcca = this;
         this.spr_u00AE_ = abyte;
      }

      sprkcca.spr_u224B_ = true;
   }

   @Override
   public String getLinkShortFilePath() {
      return this.isObjectLink() ? this.spr_u233B_ : "";
   }

   @Override
   public String getProgId() {
      return this.spr_uFE3B_;
   }

   @Override
   public String getLinkFilePath() {
      return this.isObjectLink() ? this.spr_u2023_ : "";
   }

   @Override
   public PictureFillFormat getSubstituteImagePictureFillFormat() {
      return this.spr_u222E_;
   }

   @Override
   public void setTop(float f) {
   }

   public void spr_u2589__u2153_/* $VF was: spr▉⅓ */() throws Exception {
      spreen a;
      if ((
            a = sprllia.spr_u2532__u2242__uFEFF__u2014_/* $VF was: spr┲≂﻿— */()
               .spr_u232C__u2243__uFEFF__u2014_/* $VF was: spr⌬≃﻿— */(new StringBuilder().insert(0, sprrraa.spr_u00AE_).append(sprolo.spr_u2156__u201C_/* $VF was: spr⅖“ */("V\tS")).toString())
         )
         == null) {
         throw new AppException(spryqp.spr_u2156__u201C_/* $VF was: spr⅖“ */("[\u0000n\u001d}\f{\u001c>\n{\u000bq\rl\u001b{Xz\u0017{\u000b>\u0016q\f>\u001df\u0011m\f0"));
      }

      this.spr_u222E_
         .getPicture()
         .setEmbedImage(
            this.getPresentation().spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u251C__u2155_/* $VF was: spr├⅕ */().spr_u258B__u3004_/* $VF was: spr▋〄 */(sprgmja.spr_u21C7__u201C_/* $VF was: spr⇇“ */(a))
         );
   }

   public sprkcca(ActiveSlide activeslide) {
      super(activeslide);
      this.spr_u2023_ = "";
      this.spr_u233B_ = "";
      this.spr_u00A9_ = new sprehca();
      this.spr_u201D_ = "ObjectPool";
      this.spr_u00AC_ = "\u0001Ole";
      this.spr_u2026_ = "\u0003ObjInfo";
      this.spr_u203C_ = "\u0001CompObj";
      this.spr_u201C_ = "\u0001Ole10Native";
   }

   @Override
   public void setProgId(String s) {
      this.spr_uFE3B_ = s;
   }

   @Override
   public void setLeft(float f) {
   }

   public boolean spr_u3004__u3028_/* $VF was: spr〄〨 */() {
      String s = this.getProgId().toLowerCase();
      Object a;
      if ((a = spr_uFE34_.spr_u2447__u00A9_/* $VF was: spr⑇© */(s)) == null) {
         return false;
      }

      String[] astring = (String[])a;
      return "1".equals(astring[2]);
   }

   public void spr_u3180__u2153_/* $VF was: sprㆀ⅓ */(boolean i) {
      this.spr_u203B_ = (boolean)i;
   }

   private sprpdja spr_u2531__u2153_(String dataPath) {
      sprpdja stream = new sprpdja();
      new sprazq(dataPath).spr_u3180__u2538_(stream);
      stream.spr_u222D__u00AE_();
      return stream;
   }

   private sprpdja spr_u203B__u2153_() {
      sprpdja stream = new sprpdja();
      new sprqbr().spr_u3180__u2538_(stream);
      stream.spr_u222D__u00AE_();
      return stream;
   }

   private sprpdja spr_u203C__u2153_() {
      sprpdja stream = new sprpdja();
      new sprper().spr_u3180__u2538_(stream);
      stream.spr_u222D__u00AE_();
      return stream;
   }

   private sprpdja spr_u233A__u2154_(String dataPath) {
      String normalizedPath = sprazia.spr_u2579__u2326__uFEFF__u2014_(dataPath);
      byte[] normalizedPathBytes = sprszca.spr_u3181__u252E_(spryqp.spr_u2156__u201C_("Y:U")).spr_u2557__u2513_(normalizedPath);
      byte[] pathBytes = sprszca.spr_u3181__u252E_(sprolo.spr_u2156__u201C_("!{-")).spr_u2557__u2513_(dataPath);
      byte[] flags = new byte[] {2, 0};
      byte[] version = new byte[] {0, 0, 3, 0};
      int totalSize = 4;
      totalSize += flags.length;
      totalSize += normalizedPathBytes.length + 1;
      totalSize += pathBytes.length + 1;
      totalSize += version.length;
      totalSize += 4;
      totalSize += pathBytes.length + 1;
      totalSize += 4;
      totalSize += this.spr_u00AE_.length;
      totalSize += 2;
      int[] position = new int[] {0};
      byte[] buffer = new byte[totalSize];
      sprjfr.spr_u3027__u2538_(buffer, position, totalSize - 4);
      sprjfr.spr_u2543__u2538_(buffer, position, flags);
      sprjfr.spr_u2543__u2538_(buffer, position, normalizedPathBytes);
      position[0]++;
      sprjfr.spr_u2543__u2538_(buffer, position, pathBytes);
      position[0]++;
      sprjfr.spr_u2543__u2538_(buffer, position, version);
      sprjfr.spr_u3027__u2538_(buffer, position, pathBytes.length + 1);
      sprjfr.spr_u2543__u2538_(buffer, position, pathBytes);
      position[0]++;
      sprjfr.spr_u3027__u2538_(buffer, position, this.spr_u00AE_.length);
      sprjfr.spr_u2543__u2538_(buffer, position, this.spr_u00AE_);
      sprpdja stream = new sprpdja();
      stream.spr_u215F__u00A9_(buffer, 0, buffer.length);
      stream.spr_u222D__u00AE_();
      return stream;
   }

   private byte[] spr_u21A1__u2153_(String storageName) {
      String nativeName = storageName;
      if (storageName != null && !storageName.contains(".")) {
         boolean useDefaultExtension = !sprolo.spr_u2156__u201C_("\u007f\tA\u000fM6Q\u0007W\u0012V\u000bi\"\u007fH}\tZ\u0013T\u0003W\u0012").equals(this.getProgId())
            && (this.spr_u00AE_.length <= 3 || this.spr_u00AE_[0] != 37 || this.spr_u00AE_[1] != 80 || this.spr_u00AE_[2] != 68 || this.spr_u00AE_[3] != 70);
         if (useDefaultExtension) {
            if (this.spr_u00AE_.length > 3 && this.spr_u00AE_[0] == 255 && this.spr_u00AE_[1] == 216 && this.spr_u00AE_[2] == 255 && this.spr_u00AE_[3] == 224) {
               nativeName = storageName + sprolo.spr_u2156__u201C_("\u0017\fI\u0001");
            } else if (this.spr_u00AE_.length > 3 && this.spr_u00AE_[0] == 71 && this.spr_u00AE_[1] == 73 && this.spr_u00AE_[2] == 70 && this.spr_u00AE_[3] == 56) {
               nativeName = storageName + spryqp.spr_u2156__u201C_("Vy\u0011x");
            } else if (this.spr_u00AE_.length > 3 && this.spr_u00AE_[0] == 137 && this.spr_u00AE_[1] == 80 && this.spr_u00AE_[2] == 78 && this.spr_u00AE_[3] == 71) {
               nativeName = storageName + sprolo.spr_u2156__u201C_("\u0017\u0016W\u0001");
            } else if (this.spr_u00AE_.length > 3 && this.spr_u00AE_[0] == 66 && this.spr_u00AE_[1] == 77) {
               nativeName = storageName + spryqp.spr_u2156__u201C_("V|\u0015n");
            } else if (this.spr_u00AE_.length > 3 && this.spr_u00AE_[0] == 55 && this.spr_u00AE_[1] == 122 && this.spr_u00AE_[2] == 188 && this.spr_u00AE_[3] == 175) {
               nativeName = storageName + sprolo.spr_u2156__u201C_("H\u000e\u001c");
            } else if (this.spr_u00AE_.length > 3 && this.spr_u00AE_[0] == 80 && this.spr_u00AE_[1] == 75 && this.spr_u00AE_[2] == 3 && this.spr_u00AE_[3] == 4) {
               nativeName = storageName + spryqp.spr_u2156__u201C_("Vd\u0011n");
            } else if (this.spr_u00AE_.length > 3 && this.spr_u00AE_[0] == 82 && this.spr_u00AE_[1] == 97 && this.spr_u00AE_[2] == 114 && this.spr_u00AE_[3] == 33) {
               nativeName = storageName + sprolo.spr_u2156__u201C_("\u0017\u0014X\u0014");
            } else {
               nativeName = storageName + spryqp.spr_u2156__u201C_("Vn\u0016y");
            }
         } else {
            nativeName = storageName + spryqp.spr_u2156__u201C_("Vn\u001cx");
         }
      }
      sprldp compound = new sprldp(new sprlzia(sprolo.spr_u2156__u201C_("\tV\tU\tV\t\u0005\u0014V\tV\tK\tV\tV\u0014\u0005\tV\tK\tV\tV\tV\tV\tV\rP")));
      sprpdja ole = this.spr_u2531__u2153_(nativeName);
      compound.spr_u2531__u2042_().spr_u2515__u251F_("\u0001Ole", ole);
      sprpdja objectInfo = this.spr_u203C__u2153_();
      compound.spr_u2531__u2042_().spr_u2515__u251F_("\u0003ObjInfo", objectInfo);
      sprpdja component = this.spr_u203B__u2153_();
      compound.spr_u2531__u2042_().spr_u2515__u251F_("\u0001CompObj", component);
      sprpdja ole10Native = this.spr_u233A__u2154_(nativeName);
      compound.spr_u2531__u2042_().spr_u2515__u251F_("\u0001Ole10Native", ole10Native);
      sprpdja output = new sprpdja();
      compound.spr_uFE34__u00AC_(output);
      output.spr_u25CF__u2501_(0L);
      return output.spr_u2584__u222B_();
   }

   private spryfz spr_u2026__u2153_(sprqvy elemOleObj, String relId) {
      String target = ((sprnxy)elemOleObj.spr_u2326__u253B_())
         .spr_u322F__u20E0__u253B_().spr_u251A_(relId).spr_u2504__u21C7_();
      return (spryfz)this.getPresentation().spr_u2547__u2154_()
         .spr_u2595__uFEFF__u2014_.spr_u2509_.get(target);
   }

   private byte[] spr_u233A__u2153_(byte[] data) throws Exception {
      byte[] result = data;
      try {
         sprpdja packageStream = new sprpdja(data);
         sprtca entries = new sprcfba(packageStream).spr_u2510__u322F__u20E0_().spr_u21C7__u2018_().iterator();
         while (entries.hasNext()) {
            sprsaba entry = (sprsaba)spresca.spr_u2527__u2158_(entries.next(), sprsaba.class);
            if (entry != null) {
               String name = entry.spr_u2013__u322F__u20E0_();
               if (name.equals(spryqp.spr_u2156__u201C_(";Q6J=P,M"))) {
                  result = entry.spr_u252D__u322C__u20DD_();
                  break;
               }
               if (name.equals("\u0001Ole10Native")) {
                  result = this.spr_u2020__u2154_(entry.spr_u2534__u00AE_());
                  break;
               }
            }
         }
      } catch (Exception exception) {
         spraqaa.spr_u232C__u25A4_(exception);
         result = data;
      }
      return result;
   }

   private void spr_u215C__u3028_(sprpdja stream) throws Exception {
      while (stream.spr_u25A6_() < stream.spr_u2031__u2013_()) {
         if (stream.spr_u2501__u00A9_() != 0) continue;
         return;
      }
   }

   private byte[] spr_u2020__u2154_(byte[] ole10BinaryData) throws Exception {
      sprpdja reader = new sprpdja(ole10BinaryData);
      reader.spr_u2509__u2502_(6L, 0);
      this.spr_u215C__u3028_(reader);
      this.spr_u215C__u3028_(reader);
      reader.spr_u2509__u2502_(2L, 1);
      reader.spr_u2509__u2502_(2L, 1);
      reader.spr_u2509__u2502_((long)sprtxaa.spr_u253E__u2504_(reader), 1);
      byte[] result = new byte[sprtxaa.spr_u253E__u2504_(reader)];
      reader.spr_u2586__u00AC_(result, 0, sprtxaa.spr_u253E__u2504_(reader));
      return result;
   }

   @Override
   public byte[] getData() throws Exception {
      return this.spr_u233A__u2153_/* $VF was: spr⌺⅓ */(this.spr_u00AE_);
   }

   public boolean spr_u215C__u2153_/* $VF was: spr⅜⅓ */(spreen spreen) throws Exception {
      if (spreen != null && !this.isObjectLink()) {
         byte[] abyte1 = new byte[4096];
         boolean flag = true;
         byte[] abyte = abyte1;
         sprpdja sprpdja = new sprpdja((int)spreen.spr_u2031__u2013_/* $VF was: spr‱– */());

         int a;
         for (spreen spreenx = spreen; (a = spreenx.spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte, 0, abyte.length)) > 0; spreenx = spreen) {
            sprpdja.spr_u215F__u00A9_/* $VF was: spr⅟© */(abyte, 0, a);
         }

         sprpdja.spr_u222D__u00AE_/* $VF was: spr∭® */();
         sprpdja.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
         this.spr_u00AE_ = sprpdja.spr_u2584__u222B_/* $VF was: spr▄∫ */();
         return true;
      } else {
         return false;
      }
   }

   @Override
   public String getObjectName() {
      return this.spr_u232D_;
   }

   @Override
   public void spr_u258E__u253F_/* $VF was: spr▎┿ */(sprdtz sprdtz, spraeca spraeca) throws Exception {
      if (!this.isHidden()) {
         GraphicFrame a;
         GraphicFrame graphicframe1 = a = this.spr_u246B__u253F_/* $VF was: spr⑫┿ */(this.spr_u2510__u253F_/* $VF was: spr┐┿ */());
         float ax = graphicframe1.getLeft();
         float axx = graphicframe1.getTop();
         float axxx = graphicframe1.getWidth();
         float f3 = graphicframe1.getHeight();
         if (!Float.isNaN(ax) && !Float.isNaN(axx) && !Float.isNaN(axxx) && !Float.isNaN(f3)) {
            sprdtz.spr_u2523__u250B_/* $VF was: spr┣┋ */(new sprqgp());
            sprfcba sprfcba = new sprfcba(a, new sprqgp(), null, this.getParent(), spraeca);
            sprgeja axxxx;
            sprgeja sprgejax = axxxx = new sprgeja(ax, axx, axxx, f3);
            sprefa[] asprefa = new sprefa[1];
            boolean flag1 = true;
            asprefa[0] = ((Shape)this).spr_u233B_;
            sprdtz.spr_u2513__u25A0_/* $VF was: spr┓■ */(sprgejax, null, new sprybba(sprfcba, asprefa));
            asprefa = new sprefa[1];
            flag1 = true;
            asprefa[0] = this.spr_u222E_;
            sprdtz.spr_u2513__u25A0_/* $VF was: spr┓■ */(axxxx, null, new sprybba(sprfcba, asprefa));
            float f4 = Double.isNaN(this.spr_u232B_.spr_u00A7_) ? 0.0F : (float)this.spr_u232B_.spr_u00A7_;
            sprgejax = new sprgeja(ax - f4 / 2.0F, axx - f4 / 2.0F, axxx + f4, f3 + f4);
            sprvba[] asprvba = new sprvba[1];
            boolean flag = true;
            asprvba[0] = this.spr_u232B_;
            sprdtz.spr_u2513__u25A0_/* $VF was: spr┓■ */(sprgejax, new sprmgba(sprfcba, asprvba), null);
         }
      }
   }

   @Override
   public void spr_u232C__u2540_/* $VF was: spr⌬╀ */(sprdpz sprdpz) throws Exception {
      if (((Shape)this).spr_uFE3B_ == null) {
         sprnxy a = this.getParent().spr_u203B__u2591_/* $VF was: spr※░ */();
         ((Shape)this).spr_uFE3B_ = ((Shape)this).spr_u00AC_.spr_u2023_.spr_uFE3B_.spr_u25A1__u253B_/* $VF was: spr□┻ */("graphicFrame", "http://schemas.openxmlformats.org/presentationml/2006/main");
         this.spr_u2587__u253F_/* $VF was: spr▇┿ */("nvGraphicFramePr", null);
         sprunz ax = ((sprohz)((Shape)this).spr_uFE3B_).spr_u2594__u2557_/* $VF was: spr▔╗ */();
         ax.spr_u257B__u250F_/* $VF was: spr╻┏ */("http://schemas.openxmlformats.org/presentationml/2006/ole");
         ax.spr_u25A1__u253B_/* $VF was: spr□┻ */("oleObj", ((Shape)this).spr_uFE3B_.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      }

      sprunz sprunz = ((sprohz)((Shape)this).spr_uFE3B_).spr_u2594__u2557_/* $VF was: spr▔╗ */();
      sprunz.spr_u2539__u253B_/* $VF was: spr┹┻ */();
      sprhfr sprhfrx = sprunz.spr_u25A1__u253B_/* $VF was: spr□┻ */("AlternateContent", "http://schemas.openxmlformats.org/markup-compatibility/2006");
      sprhfr sprhfrx__local371_14 = sprhfrx.spr_u25A1__u253B_/* $VF was: spr□┻ */("Choice", "http://schemas.openxmlformats.org/markup-compatibility/2006");
      sprhfrx__local371_14.spr_uFE3C__u253B_/* $VF was: spr︼┻ */(spryqp.spr_u2156__u201C_/* $VF was: spr⅖“ */("f\u0015r\u0016mBh"), "urn:schemas-microsoft-com:vml");
      sprhfrx__local371_14.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("Requires", "v");
      sprhfr sprhfrxx = sprhfrx__local371_14.spr_u25A1__u253B_/* $VF was: spr□┻ */("oleObj", "http://schemas.openxmlformats.org/presentationml/2006/main");
      this.spr_u2501__u2153_/* $VF was: spr━⅓ */(sprhfrxx);
      String ax = sprfeq.spr_u00A7__u2530_/* $VF was: spr§┰ */(((Shape)this).spr_u203B_.spr_u00AE__u2153_/* $VF was: spr®⅓ */(), this, sprdpz);
      sprhfrxx.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("spid", ax);
      sprhfrxx = sprhfrx__local371_14.spr_u25A1__u253B_/* $VF was: spr□┻ */("Fallback", "http://schemas.openxmlformats.org/markup-compatibility/2006")
         .spr_u25A1__u253B_/* $VF was: spr□┻ */("oleObj", "http://schemas.openxmlformats.org/presentationml/2006/main");
      this.spr_u2501__u2153_/* $VF was: spr━⅓ */(sprhfrxx);
      sprhfr axx;
      sprkyy axxx = (sprkyy)(axx = sprhfrxx.spr_u25A1__u253B_/* $VF was: spr□┻ */("pic", "http://schemas.openxmlformats.org/presentationml/2006/main"))
         .spr_u25A1__u253B_/* $VF was: spr□┻ */("nvPicPr", "http://schemas.openxmlformats.org/presentationml/2006/main");
      axxx.spr_u2506__u2591_/* $VF was: spr┆░ */().spr_u2026_ = 0L;
      axxx.spr_u2506__u2591_/* $VF was: spr┆░ */().spr_u201C_ = "OLE substitute image";
      sprhfr axxxx;
      if ((axxxx = axxx.spr_u2120__u253A_/* $VF was: spr℠┺ */("cNvPr", "http://schemas.openxmlformats.org/presentationml/2006/main")) != null) {
         axxxx.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("name", "OLE substitute image");
      }

      if (!this.getPresentation().getSaveToPptxOption().spr_u2533__u2153_/* $VF was: spr┳⅓ */()
         && this.isIconVisible()
         && this.spr_u203B_
         && this.getProgId() != null
         && (
            this.getProgId().toLowerCase().contains(sprolo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003A\u0005\\\n"))
               || this.getProgId().toLowerCase().contains(spryqp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000fq\nz"))
               || this.getProgId().toLowerCase().contains(sprolo.spr_u2156__u201C_/* $VF was: spr⅖“ */("I\tN\u0003K\u0016V\u000fW\u0012"))
               || this.getProgId().toLowerCase().contains(spryqp.spr_u2156__u201C_/* $VF was: spr⅖“ */("n\u0019}\u0013\u007f\u001f{"))
         )
         && this.spr_u222E_ != null
         && this.spr_u222E_.getPicture() != null
         && this.spr_u222E_.getPicture().spr_u2026_ != null) {
         byte[] abyte = this.spr_u222E_.getPicture().spr_u2026_.spr_u2026_;
         new sprpdja(abyte);
         sprgmja sprgmja = com.spire.presentation.packages.sprgmja.spr_u21C7__u201C_/* $VF was: spr⇇“ */(new sprpdja(abyte));
         sprvkja sprvkja = new sprvkja(sprgmja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprgmja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());
         sprfrja.spr_u222C__u2339__uFEFF__u2014_/* $VF was: spr∬⌹﻿— */(sprvkja).spr_u2020__u00B6_/* $VF was: spr†¶ */(sprgmja, 0, 0);
         sprpdja axxxxx;
         sprvkja.spr_u2154__u233A__uFEFF__u2014_/* $VF was: spr⅔⌺﻿— */(axxxxx = new sprpdja(), sprclja.spr_u25A8__u233A__uFEFF__u2014_/* $VF was: spr▨⌺﻿— */());
         axxxxx.spr_u2509__u2502_/* $VF was: spr┉│ */(0L, 0);
         byte[] abyte3 = new byte[(int)axxxxx.spr_u2031__u2013_/* $VF was: spr‱– */()];
         boolean flag = true;
         byte[] axxxxxx = abyte3;
         axxxxx.spr_u2586__u00AC_/* $VF was: spr▆¬ */(axxxxxx, 0, axxxxxx.length);
         byte[] axxxxxxx = sprsto.spr_u2447__u251C_/* $VF was: spr⑇├ */(axxxxxx);
         sprrar sprrar = (sprrar)this.getPresentation().getImages().spr_u2154__u3020_/* $VF was: spr⅔〠 */(axxxxxxx, this.getPresentation().spr_u2547__u2154_().spr_u2595__uFEFF__u2014_);
         this.spr_u222E_.getPicture().spr_u2026_ = sprrar.spr_u2020_;
      }

      this.spr_u222E_.spr_u2021__u2539_/* $VF was: spr‡┹ */(axx.spr_u25A1__u253B_/* $VF was: spr□┻ */("blipFill", "http://schemas.openxmlformats.org/presentationml/2006/main"));
      sprhfr sprhfrxx__local422_14 = axx.spr_u25A1__u253B_/* $VF was: spr□┻ */("spPr", "http://schemas.openxmlformats.org/presentationml/2006/main");
      ((Shape)this).spr_u00B6_.spr_u2153__u253B_/* $VF was: spr⅓┻ */(sprhfrxx__local422_14, "xfrm");
      sprhfrxx__local422_14.spr_u25A1__u253B_/* $VF was: spr□┻ */("prstGeom", "http://schemas.openxmlformats.org/drawingml/2006/main").spr_u252E__u253B_/* $VF was: spr┮┻ */("prst", "", "rect");
      ((Shape)this).spr_u233B_.spr_u203B__u253A_/* $VF was: spr※┺ */(sprhfrxx__local422_14);
      this.spr_u232B_.spr_u2153__u253B_/* $VF was: spr⅓┻ */(sprhfrxx__local422_14, "ln");
      super.spr_u232C__u2540_/* $VF was: spr⌬╀ */(sprdpz);
   }

   public sprkcca(ActiveSlide activeslide, sprohz sprohz, sprtyba sprtyba) throws Exception {
      super(activeslide, sprohz, sprtyba);
      this.spr_u2023_ = "";
      this.spr_u233B_ = "";
      this.spr_u00A9_ = new sprehca();
      this.spr_u201D_ = "ObjectPool";
      this.spr_u00AC_ = "\u0001Ole";
      this.spr_u2026_ = "\u0003ObjInfo";
      this.spr_u203C_ = "\u0001CompObj";
      this.spr_u201C_ = "\u0001Ole10Native";
      this.spr_u222E_ = new PictureFillFormat(this);
      this.spr_u222E_.setFillType(PictureFillType.STRETCH);
      ((Shape)this).spr_u233B_ = new FillFormat(this);
      this.spr_u232B_ = new TextLineFormat(this);
      ((Shape)this).spr_u203C_ = new EffectDag(this);
      sprqvy a;
      sprqvy sprqvyx = a = (sprqvy)sprohz.spr_u2594__u2557_/* $VF was: spr▔╗ */().spr_u2120__u253A_/* $VF was: spr℠┺ */("oleObj", sprnxy.spr_u2018_);
      this.spr_u00A7_ = a.spr_u00AE__u253C_/* $VF was: spr®┼ */("showAsIcon", "", false);
      this.spr_uFE3C_ = sprqvyx.spr_u2120__u253A_/* $VF was: spr℠┺ */("link", sprnxy.spr_u2018_) != null;
      this.spr_u232D_ = a.spr_u251B__u253B_/* $VF was: spr┛┻ */("name");
      String ax = a.spr_u258B__u253B_/* $VF was: spr▋┻ */("id", "http://schemas.openxmlformats.org/officeDocument/2006/relationships");
      this.spr_uFE3B_ = a.spr_u251B__u253B_/* $VF was: spr┛┻ */("progId");
      if (!"*".equals(ax) && !"".equals(ax)) {
         sprkcca sprkcca;
         label53: {
            sprnxy axx;
            label52:
            if ((axx = (sprnxy)a.spr_u2326__u253B_/* $VF was: spr⌦┻ */()).spr_u322F__u20E0__u253B_/* $VF was: spr㈯⃠┻ */().spr_u251A_/* $VF was: spr┚ */(ax).spr_u2586__u258F_/* $VF was: spr▆▏ */()
               == TriState.TRUE) {
               try {
                  sprspga sprspga = new sprspga(axx.spr_u322F__u20E0__u253B_/* $VF was: spr㈯⃠┻ */().spr_u251A_/* $VF was: spr┚ */(ax).spr_u2504__u21C7_/* $VF was: spr┄⇇ */());
                  this.spr_u2023_ = sprspga.spr_u2440__uFE3B__uFEFF__u2014_/* $VF was: spr⑀︻﻿— */();
                  this.spr_u233B_ = sprazia.spr_u2579__u2326__uFEFF__u2014_/* $VF was: spr╹⌦﻿— */(this.spr_u2023_);
               } catch (Exception exception) {
                  spraqaa.spr_u232C__u25A4_/* $VF was: spr⌬▤ */(exception);
                  this.spr_u2023_ = axx.spr_u322F__u20E0__u253B_/* $VF was: spr㈯⃠┻ */().spr_u251A_/* $VF was: spr┚ */(ax).spr_u2504__u21C7_/* $VF was: spr┄⇇ */();
                  this.spr_u233B_ = sprazia.spr_u2579__u2326__uFEFF__u2014_/* $VF was: spr╹⌦﻿— */(this.spr_u2023_);
                  break label52;
               }

               sprkcca = this;
               break label53;
            }

            sprkcca = this;
         }

         sprkcca.spr_uFEFF__u2014_ = this.spr_u2026__u2153_/* $VF was: spr…⅓ */(a, ax);
         sprqvy sprqvyxx;
         if (this.spr_uFEFF__u2014_ != null) {
            this.spr_uFEFF__u2014_.spr_u2592__u2590_/* $VF was: spr▒▐ */(this.getPresentation().spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u2595__uFEFF__u2014_.spr_u246B_);
            sprqvyxx = a;
            this.spr_u00AE_ = this.spr_uFEFF__u2014_.spr_u2026_;
         } else {
            this.spr_u00AE_ = null;
            sprqvyxx = a;
         }

         sprhfr sprhfr;
         if ((sprhfr = sprqvyxx.spr_u2120__u253A_/* $VF was: spr℠┺ */("pic", "http://schemas.openxmlformats.org/presentationml/2006/main")) != null) {
            sprhfr axx;
            if ((axx = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */("blipFill", "http://schemas.openxmlformats.org/presentationml/2006/main")) != null) {
               this.spr_u222E_.spr_u2504__u2538_/* $VF was: spr┄┸ */(axx);
            }

            if ((axx = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */("spPr", "http://schemas.openxmlformats.org/presentationml/2006/main")) != null) {
               ((com.spire.presentation.Shape)this).spr_u233B_.spr_u2504__u2538_/* $VF was: spr┄┸ */(axx);
               sprhfr axxx;
               if ((axxx = axx.spr_u2120__u253A_/* $VF was: spr℠┺ */("ln", "http://schemas.openxmlformats.org/drawingml/2006/main")) != null) {
                  this.spr_u232B_.spr_u2504__u2538_/* $VF was: spr┄┸ */(axxx);
               }

               ((com.spire.presentation.Shape)this).spr_u203C_.spr_u2504__u2538_/* $VF was: spr┄┸ */(axx);
            }
         }

         String s1 = a.spr_u251B__u253B_/* $VF was: spr┛┻ */("spid");
         if (sprtyba != null && s1 != null && !"".equals(s1) && this.getParent().spr_u253A__u2153_/* $VF was: spr┺⅓ */() != null) {
            sprtyba.spr_u2542__u2154_/* $VF was: spr╂⅔ */(s1, this);
         }
      }
   }

   public sprkcca(ShapeCollection shapecollection, sprksaa sprksaa, sprgoca sprgoca) throws Exception {
      super(shapecollection, sprksaa, sprgoca);
      this.spr_u2023_ = "";
      this.spr_u233B_ = "";
      this.spr_u00A9_ = new sprehca();
      this.spr_u201D_ = "ObjectPool";
      this.spr_u00AC_ = "\u0001Ole";
      this.spr_u2026_ = "\u0003ObjInfo";
      this.spr_u203C_ = "\u0001CompObj";
      this.spr_u201C_ = "\u0001Ole10Native";
      this.spr_u222E_ = new PictureFillFormat(this);
      this.spr_u222E_.setFillType(PictureFillType.STRETCH);
      ((Shape)this).spr_u233B_ = new FillFormat(this);
      this.spr_u232B_ = new TextLineFormat(this);
      ((Shape)this).spr_u203C_ = new EffectDag(this);
      if (sprksaa != null && sprksaa.spr_u25CF__u258A_/* $VF was: spr●▊ */() != null && sprksaa.spr_u25CF__u258A_/* $VF was: spr●▊ */().spr_u21C6__u258B_/* $VF was: spr⇆▋ */() != null) {
         int i = (int)(sprksaa.spr_u25CF__u258A_/* $VF was: spr●▊ */().spr_u21C6__u258B_/* $VF was: spr⇆▋ */().spr_u2517__u21C6_/* $VF was: spr┗⇆ */() & 4294967295L);
         sprdaa sprdaa = sprgoca.spr_u00B6_.spr_u2031_.spr_u25D1__u2588_/* $VF was: spr◑█ */().spr_u257B__u258F_/* $VF was: spr╻▏ */(i);
         int a = (this.spr_u2022_ = sprdaa).spr_u2021__u00A7_/* $VF was: spr‡§ */().spr_u2588__u258F_/* $VF was: spr█▏ */();
         sprvky sprvky = sprgoca.spr_u00B6_.spr_u2019_;
         sprhbz sprhbz = null;
         int ax;
         int l = ax = 0;

         while (true) {
            if (l >= sprvky.spr_u2031_.size()) {
               sprhbz = sprhbz;
               break;
            }

            if (((sprtwr)sprvky.spr_u2031_.get(ax)).spr_u2521__u2543_/* $VF was: spr┡╃ */() == a && sprvky.spr_u2031_.get(ax) instanceof sprhbz) {
               sprhbz = sprhbz = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprvky.spr_u2031_.get(ax), sprhbz.class);
               break;
            }

            l = ++ax;
         }

         if (sprhbz == null) {
            throw new AppException(spryqp.spr_u2156__u201C_/* $VF was: spr⅖“ */("P\u0017jX|\u001dr\u0017p\u001f>\u000fw\fvXM\u0014w\u001c{7r\u001dQ\u001at\u001d}\f0"));
         }

         this.spr_u2046_ = sprhbz;
         this.spr_uFE3B_ = sprdaa.spr_u251F__u2122_/* $VF was: spr┟™ */().spr_u2327_/* $VF was: spr⌧ */();
         this.spr_u232D_ = sprdaa.spr_u2031__u2122_/* $VF was: spr‱™ */().spr_u2327_/* $VF was: spr⌧ */();
         this.spr_u00A7_ = sprdaa.spr_u2021__u00A7_/* $VF was: spr‡§ */().spr_u2553__u2588_/* $VF was: spr╓█ */() != 1;
         sprksaa sprksaax;
         if (sprdaa instanceof sprodz) {
            sprksaax = sprksaa;
            this.spr_u00AE_ = sprhbz.spr_u2523__u2589_/* $VF was: spr┣▉ */();
         } else {
            if (sprdaa instanceof sprruy) {
               String s = null;
               String[] astring2 = new String[1];
               boolean flag = true;
               astring2[0] = this.spr_u2023_;
               String[] astring = astring2;
               String[] astring3 = new String[1];
               flag = true;
               astring3[0] = s;
               String[] astring1 = astring3;
               sprhbz.spr_u2020__u2590_/* $VF was: spr†▐ */(sprgoca.spr_u00B6_.spr_u2026_, astring, astring1);
               this.spr_u2023_ = astring[0];
               String s1 = astring3[0];
               if (this.spr_u2023_ == null) {
                  this.spr_u2023_ = s1;
               }

               this.spr_uFE3C_ = true;
            }

            sprksaax = sprksaa;
         }

         if ((ax = sprksaax.spr_u2046__u258B_/* $VF was: spr⁆▋ */()) > 0) {
            this.spr_u222E_.getPicture().setEmbedImage((sprrar)sprgoca.spr_u00B6_.spr_u2122_.spr_u2447__u00A9_/* $VF was: spr⑇© */(ax));
         }
      } else {
         throw new AppException(
            sprolo.spr_u2156__u201C_/* $VF was: spr⅖“ */(" K\u0007T\u0003\u0019\u000fJFW\tMFX\b\u0019)U\u0003v\u0004S\u0003Z\u0012\u007f\u0014X\u000b\\H")
         );
      }
   }

   private void spr_u2501__u2153_(sprhfr elemOleObj) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      elemOleObj.spr_uFE3C__u253B_("name", this.spr_u232D_);
      elemOleObj.spr_uFE3C__u253B_("progId", this.spr_uFE3B_);
      elemOleObj.spr_u258B__u253A_("showAsIcon", "", this.spr_u00A7_, false);
      sprnxy a = (sprnxy)elemOleObj.spr_u2326__u253B_();
      if (this.isObjectLink()) {
         spredz a__local603_17 = a.spr_u322F__u20E0__u253B_().spr_u2109__u258F_("http://schemas.openxmlformats.org/officeDocument/2006/relationships/oleObject", spraqaa.spr_u2511__u25A5_(this.getLinkFilePath()), TriState.TRUE);
         elemOleObj.spr_u250F__u253B_("id", "http://schemas.openxmlformats.org/officeDocument/2006/relationships", a__local603_17.spr_u2539__u2018_());

         try {
            elemOleObj.spr_u25A1__u253B_("link", elemOleObj.spr_u25A0__u250E_());
         } catch (IllegalAccessException a__local608_42) {
            a__local608_42.printStackTrace();
         } catch (InvocationTargetException a__local610_45) {
            a__local610_45.printStackTrace();
         } catch (InstantiationException a__local612_42) {
            a__local612_42.printStackTrace();
         }
      } else {
         if (this.spr_uFEFF__u2014_ == null) {
            String a__local617_20 = this.spr_u2022__u2153_();
            int a__local618_17 = 1;

            while(true) {
               String a__local621_23 = (new StringBuilder()).insert(0, spryqp.spr_u2156__u201C_("1\bn\f1\u001ds\u001a{\u001cz\u0011p\u001fmWq\u0014{7|\u0012{\u001bj")).append(a__local618_17).append(a__local617_20).toString();
               if (this.getPresentation().spr_u2547__u2154_().spr_u2595__uFEFF__u2014_.spr_u2509_.get(a__local621_23) == null) {
                  this.spr_uFEFF__u2014_ = new spryfz(a__local621_23);
                  this.spr_uFEFF__u2014_.spr_u201C_ = this.spr_u244A__u2154_();
                  this.getPresentation().spr_u2547__u2154_().spr_u2595__uFEFF__u2014_.spr_u2586__u2591_(this.spr_uFEFF__u2014_);
                  break;
               }

               ++a__local618_17;
            }
         }

         sprhfr var14;
         if (this.spr_u00AE_ != null) {
            String a__local635_20 = this.spr_u3004__u3028_() ? "http://schemas.openxmlformats.org/officeDocument/2006/relationships/package" : "http://schemas.openxmlformats.org/officeDocument/2006/relationships/oleObject";
            if (this.spr_u224B_ && !this.getProgId().contains(sprolo.spr_u2156__u201C_("#A\u0005\\\n\u00175Q\u0003\\\u0012")) && !this.getProgId().contains(spryqp.spr_u2156__u201C_("I\u0017l\u001c0<q\u001bk\u0015{\u0016j")) && !this.getProgId().contains(sprolo.spr_u2156__u201C_("6V\u0011\\\u0014i\tP\bMHj\u000eV\u0011"))) {
               this.spr_uFEFF__u2014_.spr_u2026_ = this.spr_u21A1__u2153_(this.getObjectName());
            } else {
               this.spr_uFEFF__u2014_.spr_u2026_ = (byte[])this.spr_u00AE_.clone();
            }

            spredz a__local645_20 = a.spr_u322F__u20E0__u253B_().spr_u2109__u258F_(a__local635_20, this.spr_uFEFF__u2014_.spr_u2018_, TriState.FALSE);
            var14 = elemOleObj;
            elemOleObj.spr_u250F__u253B_("id", "http://schemas.openxmlformats.org/officeDocument/2006/relationships", a__local645_20.spr_u2539__u2018_());
         } else {
            String a__local649_20 = this.spr_u3004__u3028_() ? "http://schemas.openxmlformats.org/officeDocument/2006/relationships/package" : "http://schemas.openxmlformats.org/officeDocument/2006/relationships/oleObject";
            byte[] var10002 = new byte[0];
            boolean var10004 = true;
            this.spr_uFEFF__u2014_.spr_u2026_ = var10002;
            spredz a__local653_20 = a.spr_u322F__u20E0__u253B_().spr_u2109__u258F_(a__local649_20, this.spr_uFEFF__u2014_.spr_u2018_, TriState.FALSE);
            var14 = elemOleObj;
            elemOleObj.spr_u250F__u253B_("id", "http://schemas.openxmlformats.org/officeDocument/2006/relationships", a__local653_20.spr_u2539__u2018_());
         }

         var14.spr_u25A1__u253B_("embed", elemOleObj.spr_u25A0__u250E_());
      }
   }
}
