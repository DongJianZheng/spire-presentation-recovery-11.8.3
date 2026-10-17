package com.spire.presentation.packages;

import com.spire.presentation.ActiveSlide;
import com.spire.presentation.AppException;
import com.spire.presentation.Cell;
import com.spire.presentation.DocumentEditException;
import com.spire.presentation.DocumentReadException;
import com.spire.presentation.FontAlignmentType;
import com.spire.presentation.GroupShape;
import com.spire.presentation.IAutoShape;
import com.spire.presentation.IShape;
import com.spire.presentation.ISlide;
import com.spire.presentation.ITable;
import com.spire.presentation.ITextFrameProperties;
import com.spire.presentation.ImportDataFormat;
import com.spire.presentation.MasterTheme;
import com.spire.presentation.NotesSlide;
import com.spire.presentation.Order;
import com.spire.presentation.PageSlideCount;
import com.spire.presentation.ParagraphEx;
import com.spire.presentation.PortionEx;
import com.spire.presentation.PortionFormatEx;
import com.spire.presentation.PresentationPrintDocument;
import com.spire.presentation.SaveToHtmlOption;
import com.spire.presentation.SaveToImageOption;
import com.spire.presentation.SaveToPdfOption;
import com.spire.presentation.SaveToPptxOption;
import com.spire.presentation.SaveToSvgOption;
import com.spire.presentation.SectionList;
import com.spire.presentation.Shape;
import com.spire.presentation.ShapeType;
import com.spire.presentation.SlideLayoutType;
import com.spire.presentation.SlideOrienation;
import com.spire.presentation.SlideShowType;
import com.spire.presentation.SlideSize;
import com.spire.presentation.TableColumn;
import com.spire.presentation.TextAlignmentType;
import com.spire.presentation.TextBulletType;
import com.spire.presentation.TextCapType;
import com.spire.presentation.TextFont;
import com.spire.presentation.TextParagraphProperties;
import com.spire.presentation.TextStrikethroughType;
import com.spire.presentation.TextStyle;
import com.spire.presentation.TextUnderlineType;
import com.spire.presentation.Theme;
import com.spire.presentation.TriState;
import com.spire.presentation.VideoData;
import com.spire.presentation.WavAudioCollection;
import com.spire.presentation.collections.CommentAuthorCollection;
import com.spire.presentation.collections.ImageCollection;
import com.spire.presentation.collections.MasterSlideCollection;
import com.spire.presentation.collections.OleObjectProperties;
import com.spire.presentation.collections.SlideCollection;
import com.spire.presentation.collections.TagCollection;
import com.spire.presentation.collections.VideoCollection;
import com.spire.presentation.converter.video.SaveToVideoOption;
import com.spire.presentation.drawing.ExtensionList;
import com.spire.presentation.drawing.FillFormatType;
import com.spire.presentation.drawing.SchemeColor;
import com.spire.presentation.drawing.GraphicFrame;
import com.spire.presentation.collections.ParagraphCollection;
import com.spire.presentation.collections.TabStopCollection;
import com.spire.presentation.collections.TextRangeCollection;
import com.spire.presentation.TabStop;
import java.lang.reflect.InvocationTargetException;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Color;
import java.awt.image.BufferedImage;
import java.awt.print.PageFormat;
import java.awt.print.Printable;
import java.awt.print.PrinterException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

public final class sprrbca implements Printable {
   private static final String spr_u2595_ = "PP97_DUALSTORAGE";
   public static final String spr_u2579_ = "http://schemas.microsoft.com/office/2018/10/relationships/authors";
   public static final String spr_u322C__u20DD_ = "http://schemas.openxmlformats.org/package/2006/relationships/digital-signature/origin";
   public sprqkz spr_u2595__uFEFF__u2014_;
   private static final String spr_u2591_ = "/docProps/thumbnail.jpeg";
   private ImportDataFormat spr_u2536_;
   private static spralq spr_u253B_;
   private String[] spr_u2584_;
   private boolean spr_u258F__uFEFF__u2014_;
   private static final String spr_u2538_ = ".odp";
   public spralq spr_u222B__uFEFF__u2014_;
   private static final String spr_u2544__uFEFF__u2014_ = "http://schemas.openxmlformats.org/officeDocument/2006/relationships/officeDocument";
   private float spr_u2506__uFEFF__u2014_;
   private sprudka spr_u215F_;
   public sprxmca spr_u00B6__uFEFF__u2014_;
   private static final String spr_u2525__uFEFF__u2014_ = "http://schemas.openxmlformats.org/officeDocument/2006/relationships/custom-properties";
   public ArrayList<String> spr_u252E__uFEFF__u2014_;
   public CommentAuthorCollection spr_u244A__uFEFF__u2014_;
   private sprtnx spr_u2523_;
   private static final String spr_u2527__uFEFF__u2014_ = "/ppt/presProps.xml";
   public spreen spr_u257D_;
   public sprphja spr_u222F__uFEFF__u2014_;
   private String spr_u3020_;
   private static final String spr_u252B__uFEFF__u2014_ = "/docProps/app.xml";
   private sprgpx spr_u2504__uFEFF__u2014_;
   private static final String spr_u253D__uFEFF__u2014_ = "http://schemas.openxmlformats.org/officeDocument/2006/relationships/presProps";
   private boolean spr_u258D__uFEFF__u2014_;
   public ImageCollection spr_u258A__uFEFF__u2014_;
   private static final String spr_u25D0__uFEFF__u2014_ = "http://schemas.openxmlformats.org/officeDocument/2006/relationships/extended-properties";
   private sprenz spr_u2449__uFEFF__u2014_;
   private static final String spr_u251D__uFEFF__u2014_ = ".pptx";
   private SaveToVideoOption spr_u250B__uFEFF__u2014_;
   public boolean spr_u2545_;
   public sprwvn spr_u2578_;
   public ExtensionList spr_u2242__uFEFF__u2014_;
   private boolean spr_u251E_;
   private static final String spr_u2520_ = "/docProps/core.xml";
   private sprfaca spr_u2527_;
   public static String spr_u250F_ = "com/spire/presentation/";
   private boolean spr_u2528_;
   private boolean spr_u2517_;
   public long spr_u2519_;
   private SaveToSvgOption spr_u2525_;
   private VideoCollection spr_u251A_;
   private static final String spr_u250E_ = "PersistentStorage Directory";
   private static final String spr_u2513_ = "application/vnd.openxmlformats-officedocument.presentationml.template.main+xml";
   public MasterTheme spr_u251F_;
   public static final String spr_u251C_ = "http://schemas.openxmlformats.org/officeDocument/2006/relationships/commentAuthors";
   public long spr_u2515_;
   private sprmlba spr_u2522_;
   public CommentAuthorCollection spr_u251B_;
   public spralq spr_u252A_;
   public boolean spr_u2514_;
   public sprtica spr_u2512_;
   private static spralq spr_u2518_ = new spralq();
   private boolean spr_u251D_;
   private static final String spr_u2524_ = "application/vnd.ms-powerpoint.slideshow.macroEnabled.main+xml";
   private sprvnca spr_u2521_;
   private boolean spr_u2516_;
   public int spr_u2526_;
   private sprtuy spr_u2529_;
   private SaveToPptxOption spr_u2502_;
   private String spr_u2446_;
   public int spr_u2476_;
   public TextStyle spr_u2509_;
   public boolean spr_u233E_;
   public sprmica spr_u2447_;
   public static final String spr_u246B_ = "http://schemas.openxmlformats.org/officeDocument/2006/relationships/themeOverride";
   private sprwoca spr_u233C_;
   public boolean spr_u2508_;
   private PageSlideCount spr_u2501_;
   private static final String spr_u2449_ = "/ppt/viewProps.xml";
   private sprafba spr_u2500_;
   public float spr_u2503_;
   private SectionList spr_u2507_;
   private static final String spr_u2444_ = "/ppt/tableStyles.xml";
   private static final String spr_u2440_ = "/ppt/presentation.xml";
   private SlideSize spr_u2505_;
   public sprohca spr_u2504_;
   private boolean spr_u250A_;
   public sprcjz spr_u250B_;
   private boolean spr_u250C_;
   public sprvrca spr_u2506_;
   private boolean spr_u250D_;
   private static final String spr_u2511_ = "http://schemas.openxmlformats.org/officeDocument/2006/relationships/tableStyles";
   private boolean spr_u2510_;
   private boolean spr_u244A_;
   private static final String spr_u222F_ = "application/vnd.openxmlformats-officedocument.presentationml.slideshow.main+xml";
   public sprwsx spr_u2242_;
   public boolean spr_u21C7_;
   public static char[] spr_u21AE_;
   private static final String spr_u2247_ = "application/vnd.ms-powerpoint.presentation.macroEnabled.main+xml";
   private static final String spr_u222D_ = "application/vnd.ms-powerpoint.template.macroEnabled.main+xml";
   public boolean spr_u21A1_;
   private long spr_u2328_;
   private static final String spr_u232E_ = "http://schemas.openxmlformats.org/package/2006/relationships/metadata/core-properties";
   private static long[] spr_u222B_;
   private sprrpy spr_u21C6_;
   public sprwvn spr_u06E9_;
   public boolean spr_u233A_;
   private static sprvqz spr_u222C_;
   public static final TextParagraphProperties spr_u2326_ = new TextParagraphProperties();
   private MasterSlideCollection spr_u2243_;
   public sprohca spr_u2327_;
   private boolean spr_u232B_;
   public static String spr_u2339_;
   private static final String spr_u21A0_ = "EncryptedSummary";
   public sprmzba spr_u233B_;
   public sprohca spr_u224C_;
   private WavAudioCollection spr_u232D_;
   public static final String spr_u222E_ = "empty";
   private boolean spr_u232C_ ;
   public sprtxba spr_u224B_;
   private static final String spr_uFE34_ = "http://schemas.openxmlformats.org/officeDocument/2006/relationships/viewProps";
   public spryyz spr_u2042_;
   private long spr_u2030_;
   private static final String spr_uFE3C_ = "application/vnd.openxmlformats-officedocument.presentationml.presentation.main+xml";
   public sprohca spr_u2023_;
   public static String[] spr_u2013_;
   private static sprmy spr_uFEFF__u2014_;
   public static final String spr_u00AC_ = "http://schemas.openxmlformats.org/officeDocument/2006/relationships/theme";
   private static final sprusca spr_uFE3B_;
   private Order spr_u203B_;
   private long spr_u00A7_;
   private SaveToPdfOption spr_u2046_;
   public static sprvfia[] spr_u2122_;
   private sprfkca spr_u2021_;
   private sprgtja spr_u2022_;
   private boolean spr_u00AE_;
   public TextStyle spr_u00A9_;
   private static sprvqz spr_u2019_;
   private SlideCollection spr_u00B6_;
   private SaveToHtmlOption spr_u201C_;
   private SaveToImageOption spr_u2018_;
   public spralq spr_u2020_;
   public sprkmca spr_u2026_;
   public sprohca spr_u203C_;
   private static final String spr_u201D_ = "http://schemas.openxmlformats.org/package/2006/relationships/metadata/thumbnail";
   private static spralq spr_u2031_;

   private void spr_u2546__u253F_/* $VF was: spr╆┿ */() {
      ++this.spr_u2328_;
   }

   private void spr_u25CD__u2154_/* $VF was: spr◍⅔ */(sprfaca type) {
      if (sprfaca.spr_u2018_ == type) {
         return;
      }
      spryfz entry = this.spr_u2595__uFEFF__u2014_.spr_u2026_.spr_u00AE_;
      String name = spr_u222C_.spr_u2534_(type.spr_u2540_());
      if (name == null) {
         name = spr_uFE3C_;
      }
      entry.spr_u201C_ = name;
   }

   public void spr_u250E__u2154_/* $VF was: spr┎⅔ */(boolean i) {
      if (this.spr_u2517_ != i) {
         this.spr_u2546__u253F_/* $VF was: spr╆┿ */();
      }

      this.spr_u2517_ = (boolean)i;
   }

   public sprmica spr_u253C__u2154_/* $VF was: spr┼⅔ */() {
      return this.spr_u2447_;
   }

   public void spr_u2507__u2154_/* $VF was: spr┇⅔ */(sprhfr sprhfr) {
      String s = this.spr_u2529_.spr_u25A0__u250E_/* $VF was: spr■┎ */();
      sprhfr[] a;
      int i = (a = sprhfr.spr_u2122__u253C_/* $VF was: spr™┼ */("embeddedFont", s)).length;

      int ax;
      for (int k = ax = 0; k < i; k = ++ax) {
         sprhfr sprhfrx = a[ax];
         String s1 = sprraia.spr_u201D_;
         String s2 = sprraia.spr_u201D_;
         sprhfr[] axx;
         if ((axx = sprhfrx.spr_u2122__u253C_/* $VF was: spr™┼ */("font", s)).length > 0) {
            s1 = axx[0].spr_u251B__u253B_/* $VF was: spr┛┻ */("typeface");
         }

         if (!sprraia.spr_u2551__u2540_/* $VF was: spr║╀ */(s1)) {
            this.spr_u252E__uFEFF__u2014_.add(s1);
            axx = sprhfrx.spr_u2122__u253C_/* $VF was: spr™┼ */("regular", s);
            if (axx.length > 0) {
               this.spr_u2502__u2154_/* $VF was: spr│⅔ */(s1, "regular", axx[0]);
            }

            if ((axx = sprhfrx.spr_u2122__u253C_/* $VF was: spr™┼ */("bold", s)).length > 0) {
               this.spr_u2502__u2154_/* $VF was: spr│⅔ */(s1, "bold", axx[0]);
            }

            if ((axx = sprhfrx.spr_u2122__u253C_/* $VF was: spr™┼ */("italic", s)).length > 0) {
               this.spr_u2502__u2154_/* $VF was: spr│⅔ */(s1, "italic", axx[0]);
            }

            if ((axx = sprhfrx.spr_u2122__u253C_/* $VF was: spr™┼ */("boldItalic", s)).length > 0) {
               this.spr_u2502__u2154_/* $VF was: spr│⅔ */(s1, "boldItalic", axx[0]);
            }
         }
      }
   }

   public ImportDataFormat spr_u2153__u2154_/* $VF was: spr⅓⅔ */() {
      return this.spr_u2536_;
   }

   public String spr_u25CD__u2515_/* $VF was: spr◍┕ */() {
      return this.spr_u2446_;
   }

      public sprrbca(com.spire.presentation.packages.spreen arg0) throws java.lang.Exception {
      com.spire.presentation.packages.sprafba recoveredValue1 = new com.spire.presentation.packages.sprafba();
      this((com.spire.presentation.packages.spreen)(arg0), (com.spire.presentation.packages.sprafba)(recoveredValue1));
      return;
   }


   public boolean spr_u215C__u250D_/* $VF was: spr⅜┍ */() {
      return this.spr_u250A_;
   }

   public void spr_u2502__u2155_/* $VF was: spr│⅕ */(boolean i) {
      this.spr_u2514_ = (boolean)i;
   }

   public sprafba spr_u252B__u25A0_/* $VF was: spr┫■ */() {
      return this.spr_u2500_;
   }

   public void spr_u258D__u2154_/* $VF was: spr▍⅔ */(sprnwba sprnwba) {
      if (sprnwba != null && sprnwba.spr_u222F__u2026_/* $VF was: spr∯… */() == this) {
         try {
            if (sprnwba.spr_u203B__u2591_/* $VF was: spr※░ */() != null && sprnwba.spr_u203B__u2591_/* $VF was: spr※░ */().spr_u00AE_ != null) {
               String s = sprnwba.spr_u203B__u2591_/* $VF was: spr※░ */().spr_u00AE_.spr_u2018_;
               this.spr_u2595__uFEFF__u2014_.spr_u2447__u2591_/* $VF was: spr⑇░ */(s);
               this.spr_u2595__uFEFF__u2014_.spr_u2447__u2591_/* $VF was: spr⑇░ */(sprqkz.spr_u2547__u2591_/* $VF was: spr╇░ */(s));
               return;
            }
         } catch (Exception exception) {
            exception.printStackTrace();
         }
      }
   }

      public sprrbca(java.lang.String arg0) throws java.lang.Exception {
      com.spire.presentation.packages.sprafba recoveredValue1 = new com.spire.presentation.packages.sprafba();
      this((java.lang.String)(arg0), (com.spire.presentation.packages.sprafba)(recoveredValue1));
      return;
   }


   static {
      char[] achar = new char[2];
      int l = 1;
      achar[0] = '/';
      achar[1] = '.';
      spr_u21AE_ = achar;
      long[] along = new long[1];
      l = 1;
      along[0] = 0L;
      spr_u222B_ = along;
      String[] astring1 = new String[1];
      l = 1;
      astring1[0] = sprtkk.spr_u2156__u201C_/* $VF was: spr⅖“ */(
         "-P\u0004P\u0018T\u001eP\u000e\u0015\bLJf\u001a\\\u0018PDe\u0018P\u0019P\u0004A\u000bA\u0003Z\u0004\u0015\fZ\u0018\u0015D{/aJ"
      );
      spr_u2013_ = astring1;
      String[] astring2 = new String[6];
      l = 1;
      astring2[0] = "notesMaster";
      astring2[1] = "handoutMaster";
      astring2[2] = sprfke.spr_u2156__u201C_/* $VF was: spr⅖“ */("8V\"^.");
      astring2[3] = sprtkk.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0019Y\u0003Q\u000fy\u000bL\u0005@\u001e");
      astring2[4] = sprfke.spr_u2156__u201C_/* $VF was: spr⅖“ */("8V\"^.w*I?_9");
      astring2[5] = "tags";
      spr_u2031_ = sprpcz.spr_u2326__u2590_/* $VF was: spr⌦▐ */(astring2);
      String[] astring3 = new String[6];
      l = 1;
      astring3[0] = "notesMaster";
      astring3[1] = sprtkk.spr_u2156__u201C_/* $VF was: spr⅖“ */("[\u0005A\u000fF9Y\u0003Q\u000f");
      astring3[2] = sprfke.spr_u2156__u201C_/* $VF was: spr⅖“ */("8V\"^.");
      astring3[3] = sprtkk.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0019Y\u0003Q\u000fy\u000bL\u0005@\u001e");
      astring3[4] = sprfke.spr_u2156__u201C_/* $VF was: spr⅖“ */("8V\"^.w*I?_9");
      astring3[5] = sprtkk.spr_u2156__u201C_/* $VF was: spr⅖“ */("V\u0005X\u0007P\u0004A\u0019");
      spr_u253B_ = sprpcz.spr_u2326__u2590_/* $VF was: spr⌦▐ */(astring3);
      String[] astring4 = new String[18];
      l = 1;
      astring4[0] = "application/vnd.openxmlformats-officedocument.drawingml.chart+xml";
      astring4[1] = "application/vnd.openxmlformats-officedocument.drawingml.diagramColors+xml";
      astring4[2] = "application/vnd.openxmlformats-officedocument.drawingml.diagramData+xml";
      astring4[3] = "application/vnd.openxmlformats-officedocument.drawingml.diagramLayout+xml";
      astring4[4] = "application/vnd.openxmlformats-officedocument.drawingml.diagramStyle+xml";
      astring4[5] = "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet";
      astring4[6] = "application/vnd.openxmlformats-officedocument.presentationml.presentation";
      astring4[7] = "application/vnd.openxmlformats-officedocument.wordprocessingml.document";
      astring4[8] = "application/vnd.openxmlformats-officedocument.oleObject";
      astring4[9] = "application/vnd.openxmlformats-officedocument.vmlDrawing";
      astring4[10] = "application/vnd.openxmlformats-officedocument.presentationml.tags+xml";
      astring4[11] = "application/vnd.openxmlformats-officedocument.customXmlProperties+xml";
      astring4[12] = "application/vnd.openxmlformats-officedocument.theme+xml";
      astring4[13] = "application/vnd.openxmlformats-officedocument.themeOverride+xml";
      astring4[14] = "application/vnd.openxmlformats-officedocument.drawingml.chartshapes+xml";
      astring4[15] = "application/vnd.ms-excel";
      astring4[16] = "application/vnd.ms-office.chartcolorstyle+xml";
      astring4[17] = "application/vnd.ms-office.chartstyle+xml";
      spr_uFEFF__u2014_ = sprhfr.spr_u2531__u253A_/* $VF was: spr┱┺ */(astring4);
      sprvfia[] asprvfia = new sprvfia[1];
      l = 1;
      boolean flag2 = false;
      asprvfia[0] = sprriia.spr_u233E__u2022_/* $VF was: spr⌾• */(new sprqkz());
      spr_u2122_ = asprvfia;
      l = sprfaca.spr_u201C_.spr_u2540_/* $VF was: spr╀ */();
      String[] astring7 = new String[6];
      flag2 = true;
      astring7[0] = ".pptx";
      astring7[1] = sprfke.spr_u2156__u201C_/* $VF was: spr⅖“ */("eJ;N&");
      astring7[2] = sprtkk.spr_u2156__u201C_/* $VF was: spr⅖“ */("DE\u001aF\u0012");
      astring7[3] = sprfke.spr_u2156__u201C_/* $VF was: spr⅖“ */("eJ;I&");
      astring7[4] = sprtkk.spr_u2156__u201C_/* $VF was: spr⅖“ */("DE\u0005A\u0012");
      astring7[5] = sprfke.spr_u2156__u201C_/* $VF was: spr⅖“ */("eJ$N&");
      spr_u2019_ = new sprvqz(l, astring7);
      l = sprfaca.spr_u201C_.spr_u2540_/* $VF was: spr╀ */();
      astring7 = new String[6];
      flag2 = true;
      astring7[0] = "application/vnd.openxmlformats-officedocument.presentationml.presentation.main+xml";
      astring7[1] = "application/vnd.ms-powerpoint.presentation.macroEnabled.main+xml";
      astring7[2] = "application/vnd.openxmlformats-officedocument.presentationml.slideshow.main+xml";
      astring7[3] = "application/vnd.ms-powerpoint.slideshow.macroEnabled.main+xml";
      astring7[4] = "application/vnd.openxmlformats-officedocument.presentationml.template.main+xml";
      astring7[5] = "application/vnd.ms-powerpoint.template.macroEnabled.main+xml";
      spr_u222C_ = new sprvqz(l, astring7);
      spr_u2326_.setIndent(0.0F);
      spr_u2326_.setRightMargin(0.0F);
      spr_u2326_.setLeftMargin(0.0F);
      spr_u2326_.setBulletSize(100.0F);
      spr_u2326_.setNumberedBulletStartWith((short)1);
      spr_u2326_.setAlignment(TextAlignmentType.LEFT);
      spr_u2326_.setTextTextBulletType(TextBulletType.NONE);
      spr_u2326_.setDefaultTabSize(72.0F);
      spr_u2326_.setEastAsianLineBreak(TriState.FALSE);
      spr_u2326_.setFontAlignment(FontAlignmentType.AUTO);
      spr_u2326_.setHangingPunctuation(TriState.TRUE);
      spr_u2326_.spr_u215D__u3027_/* $VF was: spr⅝〧 */(TriState.FALSE);
      spr_u2326_.isBulletInheritFont(TriState.FALSE);
      spr_u2326_.setLatinLineBreak(TriState.FALSE);
      spr_u2326_.setRightToLeft(TriState.FALSE);
      spr_u2326_.setSpaceAfter(0.0F);
      spr_u2326_.setSpaceBefore(0.0F);
      spr_u2326_.setLineSpacing(100.0F);
      spr_u2326_.getDefaultTextRangeProperties().setFontHeight(18.0F);
      spr_u2326_.getDefaultTextRangeProperties().getFill().setFillType(FillFormatType.SOLID);

      try {
         spr_u2326_.getDefaultTextRangeProperties().getFill().getSolidColor().setSchemeColor(SchemeColor.STYLE_COLOR);
      } catch (Exception exception) {
         exception.printStackTrace();
      }

      spr_u2326_.getDefaultTextRangeProperties().setScriptDistance(0.0F);
      spr_u2326_.getDefaultTextRangeProperties().setFontMinSize(12.0F);
      spr_u2326_.getDefaultTextRangeProperties().setLatinFont(new TextFont("Arial"));
      spr_u2326_.getDefaultTextRangeProperties().setEastAsianFont(new TextFont("Arial"));
      spr_u2326_.getDefaultTextRangeProperties().setComplexScriptFont(new TextFont("Arial"));
      spr_u2326_.getDefaultTextRangeProperties().setSymbolFont(new TextFont("Wingdings"));
      spr_u2326_.getDefaultTextRangeProperties().isBold(TriState.FALSE);
      spr_u2326_.getDefaultTextRangeProperties().isItalic(TriState.FALSE);
      spr_u2326_.getDefaultTextRangeProperties().setTextUnderlineType(TextUnderlineType.NONE);
      spr_u2326_.getDefaultTextRangeProperties().spr_u2121__u2156_/* $VF was: spr℡⅖ */(TriState.FALSE);
      spr_u2326_.getDefaultTextRangeProperties().spr_u2501__u2156_/* $VF was: spr━⅖ */(TriState.FALSE);
      spr_u2326_.getDefaultTextRangeProperties().setKumimoji(TriState.FALSE);
      spr_u2326_.getDefaultTextRangeProperties().setNoProofing(TriState.FALSE);
      spr_u2326_.getDefaultTextRangeProperties().setNormaliseHeight(TriState.FALSE);
      spr_u2326_.getDefaultTextRangeProperties().setTextStrikethroughType(TextStrikethroughType.NONE);
      spr_u2326_.getDefaultTextRangeProperties().setTextCapType(TextCapType.NONE);
      spr_u2326_.getDefaultTextRangeProperties().setLineSpacing(0.0F);
      String[] astring5 = new String[12];
      boolean flag = true;
      astring5[0] = "application/vnd.ms-office.activeX";
      astring5[1] = "application/vnd.ms-office.vbaProject";
      astring5[2] = "image/jpeg";
      astring5[3] = "image/png";
      astring5[4] = "image/gif";
      astring5[5] = "image/tiff";
      astring5[6] = sprtkk.spr_u2156__u201C_/* $VF was: spr⅖“ */("C\u0003Q\u000fZEX\u001aP\r");
      astring5[7] = sprfke.spr_u2156__u201C_/* $VF was: spr⅖“ */("=S/_$\u0015*L\"");
      astring5[8] = sprtkk.spr_u2156__u201C_/* $VF was: spr⅖“ */("C\u0003Q\u000fZEMGX\u0019\u0018\u001dX\u001c");
      astring5[9] = sprfke.spr_u2156__u201C_/* $VF was: spr⅖“ */("=S/_$\u0015>T T$M%");
      astring5[10] = sprtkk.spr_u2156__u201C_/* $VF was: spr⅖“ */("T\u001fQ\u0003ZEMGX\u0019\u0018\u001dX\u000b");
      astring5[11] = sprfke.spr_u2156__u201C_/* $VF was: spr⅖“ */("*O/S$\u0015>T T$M%");
      String[] a = astring5;
      int i = astring5.length;

      int ax;
      for (int k = ax = 0; k < i; k = ax) {
         String s = a[ax];
         ax++;
         spr_u2518_.put(s, s);
      }

      String[] astring6 = new String[3];
      boolean flag1 = true;
      astring6[0] = "application/vnd.openxmlformats-officedocument.presentationml.tags+xml";
      astring6[1] = "application/vnd.openxmlformats-officedocument.theme+xml";
      astring6[2] = "application/vnd.openxmlformats-officedocument.vmlDrawing";
      spr_uFE3B_ = new sprusca(astring6);
   }

   public sprudka spr_u2582__u2154_/* $VF was: spr▂⅔ */() {
      return this.spr_u215F_;
   }

   public boolean spr_u258A__u2154_/* $VF was: spr▊⅔ */() {
      return this.spr_u2545__u2154_/* $VF was: spr╅⅔ */().spr_u00AC__u2583_/* $VF was: spr¬▃ */().spr_u322B__u20E1__u2555_/* $VF was: spr㈫⃡╕ */();
   }

   @Override
   public int print(Graphics graphics, PageFormat pageformat, int i) throws PrinterException {
      if (i < this.spr_u250A__u3181_/* $VF was: spr┊ㆁ */().getCount() && i >= 0) {
         BufferedImage bufferedimage;
         BufferedImage bufferedimage1 = bufferedimage = this.spr_u250A__u3181_/* $VF was: spr┊ㆁ */().get(i).saveAsImage();
         double a = pageformat.getImageableX();
         double ax = pageformat.getImageableY();
         double axx = pageformat.getImageableWidth();
         double axxx = pageformat.getImageableHeight();
         if (bufferedimage1.getWidth() > bufferedimage.getHeight()) {
            graphics.translate(0, 0);
            sprfqja axxxx;
            (axxxx = new sprfqja()).spr_uFE34__u2520_/* $VF was: spr︴┠ */(90.0F);
            ((Graphics2D)graphics).transform(axxxx.spr_u21A0__u00AC_/* $VF was: spr↠¬ */());
            ((Graphics2D)graphics).translate(0.0, -pageformat.getWidth());
            a = pageformat.getImageableY();
            ax = pageformat.getImageableX();
            axx = pageformat.getImageableHeight();
            axxx = pageformat.getImageableWidth();
         }

         graphics.drawImage(bufferedimage, (int)a, (int)ax, (int)axx, (int)axxx, null);
         return 0;
      } else {
         return 1;
      }
   }

   public void spr_u251B__u2155_/* $VF was: spr┛⅕ */(String s) {
      this.spr_u250A_ = true;
      this.spr_u3020_ = s;
   }

   public void spr_u257C__u3181_/* $VF was: spr╼ㆁ */(String s) {
      this.spr_u2506_.spr_u257C__u3181_/* $VF was: spr╼ㆁ */(s);
   }

   public SaveToSvgOption spr_u233E__u2155_/* $VF was: spr⌾⅕ */() {
      return this.spr_u2525_;
   }

   public void spr_u2156__u2592_/* $VF was: spr⅖▒ */(spreen spreen, spryyz spryyz) {
      this.spr_u251F__u2592_/* $VF was: spr┟▒ */(spreen, spryyz, null);
   }

   public CommentAuthorCollection spr_u2530__u2155_/* $VF was: spr┰⅕ */() {
      return this.spr_u244A__uFEFF__u2014_;
   }

   public SlideSize spr_u2539__u2589_/* $VF was: spr┹▉ */() {
      return this.spr_u2505_;
   }

   public SaveToImageOption spr_u2551__u2155_/* $VF was: spr║⅕ */() {
      return this.spr_u2018_;
   }

   public ActiveSlide spr_uFE34__u2155_/* $VF was: spr︴⅕ */(ActiveSlide activeslide, spryfz spryfz) throws Exception {
      spryfz spryfzx = new spryfz(sprqkz.spr_u2547__u2591_/* $VF was: spr╇░ */(spryfz.spr_u2018_));
      spryfzx.spr_u2020_ = spryfz.spr_u00B6_.spr_u322F__u20E0__u253B_/* $VF was: spr㈯⃠┻ */();
      spryfzx.spr_u201C_ = "application/vnd.openxmlformats-package.relationships+xml";
      this.spr_u2595__uFEFF__u2014_.spr_u2509_.put(spryfzx.spr_u2018_, spryfzx);
      sprtyba ax = new sprtyba();
      ActiveSlide activeslide1;
      ActiveSlide activeslide2;
      if (activeslide instanceof sprnwba) {
         spryfz.spr_u201C_ = "application/vnd.openxmlformats-officedocument.presentationml.slide+xml";
         (activeslide1 = new sprnwba(this, (sprzxy)spryfz.spr_u00B6_.spr_u252F__u253B_/* $VF was: spr┯┻ */(), ax)).spr_uFE34__u2154_/* $VF was: spr︴⅔ */(this.spr_u2515_++);
         activeslide2 = activeslide1;
      } else if (activeslide instanceof sprzlca) {
         spryfz.spr_u201C_ = "application/vnd.openxmlformats-officedocument.presentationml.slideLayout+xml";
         (activeslide1 = new sprzlca(this, (sprczy)spryfz.spr_u00B6_.spr_u252F__u253B_/* $VF was: spr┯┻ */(), ax)).spr_uFE34__u2154_/* $VF was: spr︴⅔ */(this.spr_u2519_++);
         activeslide2 = activeslide1;
      } else if (activeslide instanceof sprwmca) {
         spryfz.spr_u201C_ = "application/vnd.openxmlformats-officedocument.presentationml.slideMaster+xml";
         spredz[] aspredz = spryfz.spr_u00B6_
            .spr_u322F__u20E0__u253B_/* $VF was: spr㈯⃠┻ */()
            .spr_u253B__u2590_/* $VF was: spr┻▐ */(sprtkk.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0019Y\u0003Q\u000fy\u000bL\u0005@\u001e"));

         int axx;
         for (int j = axx = 0; j < aspredz.length; j = axx) {
            aspredz[axx++].spr_u2326__u2542_/* $VF was: spr⌦╂ */("*");
         }

         (activeslide1 = new sprwmca(this, (sprbez)spryfz.spr_u00B6_.spr_u252F__u253B_/* $VF was: spr┯┻ */(), ax)).spr_uFE34__u2154_/* $VF was: spr︴⅔ */(this.spr_u2519_++);
         activeslide2 = activeslide1;
      } else if (activeslide instanceof NotesSlide) {
         spryfz.spr_u201C_ = "application/vnd.openxmlformats-officedocument.presentationml.notesSlide+xml";
         activeslide2 = activeslide1 = new NotesSlide(this, (sprycz)spryfz.spr_u00B6_.spr_u252F__u253B_/* $VF was: spr┯┻ */(), ax);
      } else {
         if (!(activeslide instanceof sprmica)) {
            throw new AppException(sprfke.spr_u2156__u201C_/* $VF was: spr⅖“ */("s%N.H%['\u001a\u000eH9U9"));
         }

         spryfz.spr_u201C_ = "application/vnd.openxmlformats-officedocument.presentationml.notesMaster+xml";
         activeslide2 = activeslide1 = new sprmica(this, (sprbez)spryfz.spr_u00B6_.spr_u252F__u253B_/* $VF was: spr┯┻ */(), ax);
      }

      activeslide2.spr_u2502__u2153_/* $VF was: spr│⅓ */(ax);
      return activeslide1;
   }

   public void spr_u258D__u25A0_/* $VF was: spr▍■ */(sprafba sprafba) {
      this.spr_u2500_ = sprafba;
   }

   public boolean spr_u2513__u2155_/* $VF was: spr┓⅕ */() {
      return this.spr_u2516_;
   }

   public boolean spr_u2545__u2155_/* $VF was: spr╅⅕ */() {
      return this.spr_u2514_;
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void spr_u2122__u2154_/* $VF was: spr™⅔ */(sprdpz sprdpz, sprfaca sprfaca) throws Exception {
      if (this.spr_u2449__uFEFF__u2014_ == null) {
         spryfz a;
         (a = new spryfz(sprqkz.spr_u2547__u2591_/* $VF was: spr╇░ */("/"))).spr_u2020_ = this.spr_u2595__uFEFF__u2014_.spr_u00AC_ = new sprpcz();
         a.spr_u201C_ = "application/vnd.openxmlformats-package.relationships+xml";
         this.spr_u2595__uFEFF__u2014_.spr_u2586__u2591_/* $VF was: spr▆░ */(a);
         this.spr_u2595__uFEFF__u2014_.spr_u2026_ = this.spr_u2449__uFEFF__u2014_ = new sprenz(this.spr_u2595__uFEFF__u2014_);
         this.spr_u2595__uFEFF__u2014_.spr_u2155__u2590_/* $VF was: spr⅕▐ */(this.spr_u2449__uFEFF__u2014_, null, "empty", "/ppt/presentation.xml", null);
         this.spr_u2529_ = this.spr_u2449__uFEFF__u2014_.spr_u2328__u2591_/* $VF was: spr⌨░ */();
         this.spr_u2595__uFEFF__u2014_
            .spr_u00AC_
            .spr_u2533__u2590_/* $VF was: spr┳▐ */("http://schemas.openxmlformats.org/officeDocument/2006/relationships/officeDocument", "/ppt/presentation.xml");
         this.spr_u2595__uFEFF__u2014_.spr_u251D_ = new sprlcz(this.spr_u2595__uFEFF__u2014_);
         this.spr_u2595__uFEFF__u2014_.spr_u2155__u2590_/* $VF was: spr⅕▐ */(this.spr_u2595__uFEFF__u2014_.spr_u251D_, null, "empty", "/docProps/core.xml", null);
         this.spr_u2595__uFEFF__u2014_
            .spr_u00AC_
            .spr_u2533__u2590_/* $VF was: spr┳▐ */("http://schemas.openxmlformats.org/package/2006/relationships/metadata/core-properties", "/docProps/core.xml");
         this.spr_u2595__uFEFF__u2014_.spr_u2247_ = new sprugz(this.spr_u2595__uFEFF__u2014_);
         this.spr_u2595__uFEFF__u2014_.spr_u2155__u2590_/* $VF was: spr⅕▐ */(this.spr_u2595__uFEFF__u2014_.spr_u2247_, null, "empty", "/docProps/app.xml", null);
         this.spr_u2595__uFEFF__u2014_
            .spr_u00AC_
            .spr_u2533__u2590_/* $VF was: spr┳▐ */("http://schemas.openxmlformats.org/officeDocument/2006/relationships/extended-properties", "/docProps/app.xml");
         this.spr_u233B_.spr_u2018_ = new sprkez(this.spr_u2595__uFEFF__u2014_);
         this.spr_u2595__uFEFF__u2014_.spr_u2155__u2590_/* $VF was: spr⅕▐ */(this.spr_u233B_.spr_u2018_, null, "empty", "/ppt/tableStyles.xml", null);
         this.spr_u2449__uFEFF__u2014_.spr_u2022_.spr_u2533__u2590_/* $VF was: spr┳▐ */("http://schemas.openxmlformats.org/officeDocument/2006/relationships/tableStyles", "/ppt/tableStyles.xml");
         this.spr_u2595__uFEFF__u2014_.spr_u252A__u2591_/* $VF was: spr┪░ */("empty", "/ppt/presProps.xml", null);
         this.spr_u2449__uFEFF__u2014_.spr_u2022_.spr_u2533__u2590_/* $VF was: spr┳▐ */("http://schemas.openxmlformats.org/officeDocument/2006/relationships/presProps", "/ppt/presProps.xml");
         this.spr_u2595__uFEFF__u2014_.spr_u252A__u2591_/* $VF was: spr┪░ */("empty", "/ppt/viewProps.xml", null);
         this.spr_u2449__uFEFF__u2014_.spr_u2022_.spr_u2533__u2590_/* $VF was: spr┳▐ */("http://schemas.openxmlformats.org/officeDocument/2006/relationships/viewProps", "/ppt/viewProps.xml");
      }

      if (this.spr_u253E__u2155_/* $VF was: spr┾⅕ */().isUpdatingThumbnail()) {
         try {
            this.spr_u2022__u2155_/* $VF was: spr•⅕ */();
         } catch (sprcqq sprcqq) {
         }
      }

      if (sprcxba.spr_u215E__u3027_/* $VF was: spr⅞〧 */() && this.spr_u00B6_.getCount() > 10) {
         this.spr_u233B__u2154_/* $VF was: spr⌻⅔ */(this.spr_u00B6_);
      }

      Iterator iterator4;
      Iterator iterator18 = iterator4 = this.spr_u00B6_.iterator();

      while (iterator18.hasNext()) {
         sprnwba a = (sprnwba)iterator4.next();
         iterator18 = iterator4;
         a.spr_u232C__u2153_/* $VF was: spr⌬⅓ */(sprdpz);
      }

      iterator18 = iterator4 = this.spr_u06E9_.iterator();

      while (iterator18.hasNext()) {
         ActiveSlide activeslide2 = (ActiveSlide)iterator4.next();
         iterator18 = iterator4;
         activeslide2.spr_u232C__u2153_/* $VF was: spr⌬⅓ */(sprdpz);
      }

      for (Object sprwmcaObject : this.spr_u2243_) {
         sprwmca sprwmcax = (sprwmca)sprwmcaObject;
         sprwmcax.spr_u232C__u2153_/* $VF was: spr⌬⅓ */(sprdpz);
         Iterator a;
         iterator18 = a = sprwmcax.spr_u2018_.iterator();

         while (iterator18.hasNext()) {
            ActiveSlide ax = (ActiveSlide)a.next();
            iterator18 = a;
            ax.spr_u232C__u2153_/* $VF was: spr⌬⅓ */(sprdpz);
         }
      }

      if (this.spr_u2447_ != null) {
         this.spr_u2447_.spr_u232C__u2153_/* $VF was: spr⌬⅓ */(sprdpz);
      }

      if (this.spr_u2021_ != null) {
         this.spr_u2021_.spr_u232C__u2153_/* $VF was: spr⌬⅓ */(sprdpz);
      }

      String s6 = this.spr_u2529_.spr_u25A0__u250E_/* $VF was: spr■┎ */();
      String s7 = "http://schemas.openxmlformats.org/officeDocument/2006/relationships";
      if (this.spr_u2327__u2155_/* $VF was: spr⌧⅕ */().spr_u2020__u2158_/* $VF was: spr†⅘ */().spr_u2580__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr▀﻿—﻿— */() == 1) {
         this.spr_u2327__u2155_/* $VF was: spr⌧⅕ */().spr_u2594__u2157_/* $VF was: spr▔⅗ */(sprgtja.spr_u258A__u2440__uFEFF__u2014_/* $VF was: spr▊⑀﻿— */());
      }

      this.spr_u2595__uFEFF__u2014_.spr_u2247_.spr_u246B__u2591_/* $VF was: spr⑫░ */();
      sprkgr sprkgr = this.spr_u2595__uFEFF__u2014_.spr_u2247_.spr_u215D__u253A_/* $VF was: spr⅝┺ */() != null ? this.spr_u2595__uFEFF__u2014_.spr_u2247_.spr_u215D__u253A_/* $VF was: spr⅝┺ */().spr_u215D__u253A_/* $VF was: spr⅝┺ */() : null;
      if (!this.spr_u215C__u250D_/* $VF was: spr⅜┍ */()
         && !this.spr_u222E__u322E__u20DE_/* $VF was: spr∮㈮⃞ */()
         && sprkgr != null
         && sprkgr.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */().equals("AppVersion")
         && this.spr_u2327__u2155_/* $VF was: spr⌧⅕ */().spr_uFE3C_ != "") {
         sprkgr.spr_u2517__u253B_/* $VF was: spr┗┻ */(this.spr_u2327__u2155_/* $VF was: spr⌧⅕ */().spr_uFE3C_);
      }

      this.spr_u2595__uFEFF__u2014_.spr_u2247_.spr_u203C__u2592_/* $VF was: spr‼▒ */(sprnfz.spr_u00AE_, this.spr_u2327__u2155_/* $VF was: spr⌧⅕ */().getApplication());
      this.spr_u2595__uFEFF__u2014_.spr_u2247_.spr_u203C__u2592_/* $VF was: spr‼▒ */(sprnfz.spr_u00B6_, this.spr_u2327__u2155_/* $VF was: spr⌧⅕ */().getCompany());
      this.spr_u2595__uFEFF__u2014_.spr_u2247_.spr_u203C__u2592_/* $VF was: spr‼▒ */(sprnfz.spr_u2026_, this.spr_u2327__u2155_/* $VF was: spr⌧⅕ */().getManager());
      this.spr_u2595__uFEFF__u2014_.spr_u2247_.spr_u203C__u2592_/* $VF was: spr‼▒ */(sprnfz.spr_u201C_, this.spr_u2327__u2155_/* $VF was: spr⌧⅕ */().getFormat());
      this.spr_u2595__uFEFF__u2014_.spr_u2247_.spr_u203C__u2592_/* $VF was: spr‼▒ */(sprnfz.spr_u2018_, this.spr_u2327__u2155_/* $VF was: spr⌧⅕ */().getSharedDoc());
      this.spr_u2595__uFEFF__u2014_.spr_u2247_.spr_u203C__u2592_/* $VF was: spr‼▒ */(sprnfz.spr_u2019_, this.spr_u2327__u2155_/* $VF was: spr⌧⅕ */().getTemplate());
      this.spr_u2595__uFEFF__u2014_.spr_u2247_.spr_u203C__u2592_/* $VF was: spr‼▒ */(sprnfz.spr_u2031_, this.spr_u2327__u2155_/* $VF was: spr⌧⅕ */().spr_u2155__u00B6_/* $VF was: spr⅕¶ */());
      this.spr_u2595__uFEFF__u2014_.spr_u2247_.spr_u203C__u2592_/* $VF was: spr‼▒ */(sprnfz.spr_u201D_, this.spr_u2327__u2155_/* $VF was: spr⌧⅕ */().getHyperlinkBase());
      this.spr_u2595__uFEFF__u2014_.spr_u251D_.spr_u2526__u2591_/* $VF was: spr┦░ */(sprkdz.spr_u2022_, this.spr_u2327__u2155_/* $VF was: spr⌧⅕ */().getTitle());
      this.spr_u2595__uFEFF__u2014_.spr_u251D_.spr_u2526__u2591_/* $VF was: spr┦░ */(sprkdz.spr_u2026_, this.spr_u2327__u2155_/* $VF was: spr⌧⅕ */().getSubject());
      this.spr_u2595__uFEFF__u2014_.spr_u251D_.spr_u2526__u2591_/* $VF was: spr┦░ */(sprkdz.spr_u2019_, this.spr_u2327__u2155_/* $VF was: spr⌧⅕ */().getAuthor());
      this.spr_u2595__uFEFF__u2014_.spr_u251D_.spr_u2526__u2591_/* $VF was: spr┦░ */(sprkdz.spr_u00A7_, this.spr_u2327__u2155_/* $VF was: spr⌧⅕ */().getKeywords());
      this.spr_u2595__uFEFF__u2014_.spr_u251D_.spr_u2526__u2591_/* $VF was: spr┦░ */(sprkdz.spr_u201D_, this.spr_u2327__u2155_/* $VF was: spr⌧⅕ */().getComments());
      this.spr_u2595__uFEFF__u2014_.spr_u251D_.spr_u2526__u2591_/* $VF was: spr┦░ */(sprkdz.spr_u2018_, this.spr_u2327__u2155_/* $VF was: spr⌧⅕ */().getCategory());
      this.spr_u2595__uFEFF__u2014_.spr_u251D_.spr_u2526__u2591_/* $VF was: spr┦░ */(sprkdz.spr_u201C_, this.spr_u2327__u2155_/* $VF was: spr⌧⅕ */().getContentStatus());
      this.spr_u2595__uFEFF__u2014_.spr_u251D_.spr_u2526__u2591_/* $VF was: spr┦░ */(sprkdz.spr_u2122_, this.spr_u2327__u2155_/* $VF was: spr⌧⅕ */().getContentType());
      this.spr_u2595__uFEFF__u2014_
         .spr_u251D_
         .spr_u2526__u2591_/* $VF was: spr┦░ */(
            sprkdz.spr_u00A9_,
            this.spr_u2327__u2155_/* $VF was: spr⌧⅕ */().spr_u215A__u2157_/* $VF was: spr⅚⅗ */().spr_u2580__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr▀﻿—﻿— */() == 1
               ? this.spr_u2327__u2155_/* $VF was: spr⌧⅕ */().spr_u322B__u20E1__u2026_/* $VF was: spr㈫⃡… */()
               : this.spr_u2327__u2155_/* $VF was: spr⌧⅕ */().spr_u215A__u2157_/* $VF was: spr⅚⅗ */()
         );
      this.spr_u2595__uFEFF__u2014_.spr_u251D_.spr_u2526__u2591_/* $VF was: spr┦░ */(sprkdz.spr_u2020_, this.spr_u2327__u2155_/* $VF was: spr⌧⅕ */().spr_u2020__u2158_/* $VF was: spr†⅘ */());
      this.spr_u2595__uFEFF__u2014_.spr_u251D_.spr_u2526__u2591_/* $VF was: spr┦░ */(sprkdz.spr_u203C_, this.spr_u2327__u2155_/* $VF was: spr⌧⅕ */().getLastSavedBy());
      this.spr_u2595__uFEFF__u2014_.spr_u251D_.spr_u2526__u2591_/* $VF was: spr┦░ */(sprkdz.spr_u2046_, this.spr_u2327__u2155_/* $VF was: spr⌧⅕ */().spr_u215D__u2026_/* $VF was: spr⅝… */());
      this.spr_u2595__uFEFF__u2014_.spr_u251D_.spr_u2526__u2591_/* $VF was: spr┦░ */(sprkdz.spr_u00B6_, this.spr_u2327__u2155_/* $VF was: spr⌧⅕ */().getRevisionNumber());
      if (this.spr_u2327__u2155_/* $VF was: spr⌧⅕ */().spr_u00A9_.size() != 0) {
         if (this.spr_u2595__uFEFF__u2014_.spr_u06E9_ == null) {
            this.spr_u2595__uFEFF__u2014_.spr_u06E9_ = new spryoz(this.spr_u2595__uFEFF__u2014_);
            this.spr_u2595__uFEFF__u2014_.spr_u06E9_.spr_u06E9__u2590_/* $VF was: spr۩▐ */();
            spryfz spryfz = new spryfz(sprtkk.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001a\u000eZ\te\u0018Z\u001aFEV\u001fF\u001eZ\u0007\u001b\u0012X\u0006"));
            sprdpz.spr_u251B__u2591_/* $VF was: spr┛░ */(spryfz.spr_u2018_, sprfke.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015/U(j9U;IdY>I?U&\u00143W'"));
            spryfz.spr_u00B6_ = this.spr_u2595__uFEFF__u2014_.spr_u06E9_;
            spryfz.spr_u201C_ = "application/vnd.openxmlformats-officedocument.custom-properties+xml";
            this.spr_u2595__uFEFF__u2014_.spr_u00AC_.spr_u2533__u2590_/* $VF was: spr┳▐ */("http://schemas.openxmlformats.org/officeDocument/2006/relationships/custom-properties", spryfz.spr_u2018_);
            this.spr_u2595__uFEFF__u2014_.spr_u2586__u2591_/* $VF was: spr▆░ */(spryfz);
            this.spr_u2595__uFEFF__u2014_.spr_u06E9_.spr_u25D0__u2591_/* $VF was: spr◐░ */();
            int a = 2;
            Iterator ax = this.spr_u2327__u2155_/* $VF was: spr⌧⅕ */().spr_u00A9_.iterator();

            for (Iterator iterator14 = ax; iterator14.hasNext(); iterator14 = ax) {
               sprnyja sprnyja = (sprnyja)ax.next();
               spryoz spryozx = this.spr_u2595__uFEFF__u2014_.spr_u06E9_;
               int i5 = a;
               String s28 = (String)sprnyja.getKey();
               a++;
               spryozx.spr_u25A9__u2590_/* $VF was: spr▩▐ */(i5, s28, sprnyja.getValue());
            }
         } else {
            this.spr_u2595__uFEFF__u2014_.spr_u06E9_.spr_u25D0__u2591_/* $VF was: spr◐░ */();
            int k1 = 2;

            Iterator iterator5;
            for (Iterator iterator15 = iterator5 = this.spr_u2327__u2155_/* $VF was: spr⌧⅕ */().spr_u00A9_.iterator(); iterator15.hasNext(); iterator15 = iterator5) {
               sprnyja sprnyja = (sprnyja)iterator5.next();
               spryoz spryoz = this.spr_u2595__uFEFF__u2014_.spr_u06E9_;
               int l4 = k1;
               String s22 = (String)sprnyja.getKey();
               k1++;
               spryoz.spr_u25A9__u2590_/* $VF was: spr▩▐ */(l4, s22, sprnyja.getValue());
            }
         }
      } else if (this.spr_u2595__uFEFF__u2014_.spr_u06E9_ != null) {
         this.spr_u2595__uFEFF__u2014_.spr_u00AC_.spr_u2444__u2590_/* $VF was: spr⑄▐ */("http://schemas.openxmlformats.org/officeDocument/2006/relationships/custom-properties");
      }

      sprwvn sprwvn = new sprwvn();
      Iterator iterator6 = this.spr_u2449__uFEFF__u2014_.spr_u25CF__u253A_/* $VF was: spr●┺ */().iterator();

      label2243:
      while (true) {
         for (Iterator iterator16 = iterator6; iterator16.hasNext(); iterator16 = iterator6) {
            spribha spribha;
            if ((spribha = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */((sprkgr)iterator6.next(), spribha.class)) != null) {
               String[] a = spr_u2013_;
               int j = spr_u2013_.length;

               int ax;
               for (int j4 = ax = 0; j4 < j; j4 = ++ax) {
                  String s = a[ax];
                  if (spribha.spr_u201D__u253B_/* $VF was: spr”┻ */().indexOf(s) >= 0) {
                     sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, spribha);
                  }
               }
               continue label2243;
            }
         }

         iterator18 = iterator6 = sprwvn.iterator();

         while (iterator18.hasNext()) {
            sprkgr sprkgrx = (sprkgr)iterator6.next();
            iterator18 = iterator6;
            this.spr_u2449__uFEFF__u2014_.spr_u2538__u253B_/* $VF was: spr┸┻ */(sprkgrx);
         }

         this.spr_u2449__uFEFF__u2014_
            .spr_u2580__u253B_/* $VF was: spr▀┻ */(this.spr_u2449__uFEFF__u2014_.spr_uFEFF__u2014__u253B_/* $VF was: spr﻿—┻ */(new StringBuilder().insert(0, spr_u2013_[0]).append("").toString()), this.spr_u2529_);
         this.spr_u2529_.spr_u2539__u253B_/* $VF was: spr┹┻ */();
         if (this.spr_u2243_.getCount() > 0) {
            sprhfr sprhfrx = this.spr_u2529_.spr_u25A1__u253B_/* $VF was: spr□┻ */("sldMasterIdLst", s6);
            Iterator iterator7;
            iterator18 = iterator7 = this.spr_u2243_.iterator();

            while (iterator18.hasNext()) {
               ActiveSlide activeslide3 = (ActiveSlide)iterator7.next();
               sprhfr sprhfrx2 = sprhfrx.spr_u25A1__u253B_/* $VF was: spr□┻ */("sldMasterId", s6);
               activeslide3.spr_u2159__u2153_/* $VF was: spr⅙⅓ */().spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfrx2);
               spredz spredzxxx = this.spr_u2449__uFEFF__u2014_
                  .spr_u322F__u20E0__u253B_/* $VF was: spr㈯⃠┻ */()
                  .spr_u2533__u2590_/* $VF was: spr┳▐ */(
                     "http://schemas.openxmlformats.org/officeDocument/2006/relationships/slideMaster", activeslide3.spr_u203B__u2591_/* $VF was: spr※░ */().spr_u00AE_.spr_u2018_
                  );
               iterator18 = iterator7;
               sprhfrx2.spr_u252E__u253B_/* $VF was: spr┮┻ */("id", s7, spredzxxx.spr_u2539__u2018_/* $VF was: spr┹‘ */());
               sprhfrx2.spr_u2512__u253B_/* $VF was: spr┒┻ */("id", "", activeslide3.getSlideID() & 4294967295L, 0L);
            }
         }

         if (this.spr_u2447_ != null) {
            sprhfr sprhfrxxxxxx = this.spr_u2529_.spr_u25A1__u253B_/* $VF was: spr□┻ */("notesMasterIdLst", s6).spr_u25A1__u253B_/* $VF was: spr□┻ */("notesMasterId", s6);
            this.spr_u2447_.spr_u2159__u2153_/* $VF was: spr⅙⅓ */().spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfrxxxxxx);
            spredz spredz = this.spr_u2449__uFEFF__u2014_
               .spr_u322F__u20E0__u253B_/* $VF was: spr㈯⃠┻ */()
               .spr_u2533__u2590_/* $VF was: spr┳▐ */(
                  "http://schemas.openxmlformats.org/officeDocument/2006/relationships/notesMaster", this.spr_u2447_.spr_u203B__u2591_/* $VF was: spr※░ */().spr_u00AE_.spr_u2018_
               );
            sprhfrxxxxxx.spr_u252E__u253B_/* $VF was: spr┮┻ */("id", s7, spredz.spr_u2539__u2018_/* $VF was: spr┹‘ */());
         }

         if (this.spr_u00B6_.getCount() > 0) {
            sprhfr sprhfrxx = this.spr_u2529_.spr_u25A1__u253B_/* $VF was: spr□┻ */("sldIdLst", s6);
            Iterator iterator8;
            iterator18 = iterator8 = this.spr_u00B6_.iterator();

            while (iterator18.hasNext()) {
               ActiveSlide activeslide4 = (ActiveSlide)iterator8.next();
               sprhfr sprhfrx = sprhfrxx.spr_u25A1__u253B_/* $VF was: spr□┻ */("sldId", s6);
               activeslide4.spr_u2159__u2153_/* $VF was: spr⅙⅓ */().spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfrx);
               spredz spredzxxxx = this.spr_u2449__uFEFF__u2014_
                  .spr_u322F__u20E0__u253B_/* $VF was: spr㈯⃠┻ */()
                  .spr_u2533__u2590_/* $VF was: spr┳▐ */(
                     "http://schemas.openxmlformats.org/officeDocument/2006/relationships/slide", activeslide4.spr_u203B__u2591_/* $VF was: spr※░ */().spr_u00AE_.spr_u2018_
                  );
               iterator18 = iterator8;
               sprhfrx.spr_u252E__u253B_/* $VF was: spr┮┻ */("id", s7, spredzxxxx.spr_u2539__u2018_/* $VF was: spr┹‘ */());
               sprhfrx.spr_u2512__u253B_/* $VF was: spr┒┻ */("id", "", activeslide4.getSlideID() & 4294967295L, 0L);
            }
         }

         if (this.spr_u2021_ != null) {
            sprhfr sprhfr = this.spr_u2529_.spr_u25A1__u253B_/* $VF was: spr□┻ */("handoutMasterIdLst", s6).spr_u25A1__u253B_/* $VF was: spr□┻ */("handoutMasterId", s6);
            this.spr_u2021_.spr_u2159__u2153_/* $VF was: spr⅙⅓ */().spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
            spredz spredz = this.spr_u2449__uFEFF__u2014_
               .spr_u322F__u20E0__u253B_/* $VF was: spr㈯⃠┻ */()
               .spr_u2533__u2590_/* $VF was: spr┳▐ */(
                  "http://schemas.openxmlformats.org/officeDocument/2006/relationships/handoutMaster", this.spr_u2021_.spr_u203B__u2591_/* $VF was: spr※░ */().spr_u00AE_.spr_u2018_
               );
            sprhfr.spr_u252E__u253B_/* $VF was: spr┮┻ */("id", s7, spredz.spr_u2539__u2018_/* $VF was: spr┹‘ */());
            sprhfr.spr_u2512__u253B_/* $VF was: spr┒┻ */("id", "", this.spr_u2021_.getSlideID() & 4294967295L, 0L);
         }

         this.spr_u244A__uFEFF__u2014_.spr_u2580__u3020_/* $VF was: spr▀〠 */(this.spr_u2595__uFEFF__u2014_, sprdpz);
         if (this.spr_u251B_.size() > 0) {
            this.spr_u251B_.spr_u3180__u3020_/* $VF was: sprㆀ〠 */(this.spr_u2595__uFEFF__u2014_, sprdpz);
         }

         this.spr_u2505_.spr_u2021__u2539_/* $VF was: spr‡┹ */(this.spr_u2529_);
         if (!Float.isNaN(this.spr_u222F__uFEFF__u2014_.spr_u222B__u00AC_/* $VF was: spr∫¬ */())) {
            sprhfr sprhfrxxxx = this.spr_u2529_.spr_u25A1__u253B_/* $VF was: spr□┻ */("notesSz", s6);
            sprhfrxxxx.spr_u2550__u253B_/* $VF was: spr═┻ */("cx", "", this.spr_u222F__uFEFF__u2014_.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), Double.NaN);
            sprhfrxxxx.spr_u2550__u253B_/* $VF was: spr═┻ */("cy", "", this.spr_u222F__uFEFF__u2014_.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(), Double.NaN);
         }

         this.spr_u2504_.spr_u2021__u2539_/* $VF was: spr‡┹ */(this.spr_u2529_);
         this.spr_u224C_.spr_u2021__u2539_/* $VF was: spr‡┹ */(this.spr_u2529_);
         this.spr_u203C_.spr_u2021__u2539_/* $VF was: spr‡┹ */(this.spr_u2529_);
         this.spr_u2327_.spr_u2021__u2539_/* $VF was: spr‡┹ */(this.spr_u2529_);
         this.spr_u00B6__uFEFF__u2014_.spr_u203B__u253A_/* $VF was: spr※┺ */(this.spr_u2529_);
         this.spr_u2023_.spr_u2021__u2539_/* $VF was: spr‡┹ */(this.spr_u2529_);
         this.spr_u2509_.spr_u21C6__u3028_/* $VF was: spr⇆〨 */(this.spr_u2529_, "defaultTextStyle", s6);
         this.spr_u2506_.spr_u21C6__u3028_/* $VF was: spr⇆〨 */(this.spr_u2529_, "modifyVerifier", s6);
         this.spr_u2507_.spr_u2523__u2153_/* $VF was: spr┣⅓ */(this.spr_u2242__uFEFF__u2014_);
         this.spr_u2242__uFEFF__u2014_.spr_u2021__u2539_/* $VF was: spr‡┹ */(this.spr_u2529_);
         this.spr_u2529_.spr_u2013__u253C_/* $VF was: spr–┼ */("serverZoom", "", this.spr_u2503_ * 100.0F, 50.0F);
         this.spr_u2529_.spr_u2593__u253A_/* $VF was: spr▓┺ */("firstSlideNum", "", this.spr_u2526_, 1);
         this.spr_u2529_.spr_u258B__u253A_/* $VF was: spr▋┺ */("showSpecialPlsOnTitleSld", "", this.spr_u00AE_, true);
         this.spr_u2529_.spr_u258B__u253A_/* $VF was: spr▋┺ */("rtl", "", this.spr_u250D_, false);
         this.spr_u2529_.spr_u258B__u253A_/* $VF was: spr▋┺ */("removePersonalInfoOnSave", "", this.spr_u250C_, false);
         this.spr_u2529_.spr_u258B__u253A_/* $VF was: spr▋┺ */("compatMode", "", this.spr_u2528_, false);
         this.spr_u2529_.spr_u258B__u253A_/* $VF was: spr▋┺ */("strictFirstAndLastChars", "", this.spr_u2508_, true);
         this.spr_u2529_.spr_u258B__u253A_/* $VF was: spr▋┺ */("embedTrueTypeFonts", "", this.spr_u21C7_, false);
         this.spr_u2529_.spr_u258B__u253A_/* $VF was: spr▋┺ */("saveSubsetFonts", "", this.spr_u233E_, false);
         this.spr_u2529_.spr_u258B__u253A_/* $VF was: spr▋┺ */("autoCompressPictures", "", this.spr_u233A_, true);
         this.spr_u2529_.spr_u2593__u253A_/* $VF was: spr▓┺ */("bookmarkIdSeed", "", this.spr_u2476_, 1);
         int l1 = 1;
         int j2 = 1;
         int k2 = 1;
         Iterator iterator9 = this.spr_u00B6_.iterator();

         while (iterator9.hasNext()) {
            sprnwba sprnwbax;
            if ((sprnwbax = (sprnwba)iterator9.next()).spr_u2154__u2153_/* $VF was: spr⅔⅓ */() > 0) {
               String s17 = sprnwbax.spr_u2030_.spr_u2018_;
               StringBuilder stringbuilder = new StringBuilder()
                  .insert(0, sprtkk.spr_u2156__u201C_/* $VF was: spr⅖“ */("EE\u001aAEV\u0005X\u0007P\u0004A\u0019\u001a\tZ\u0007X\u000f[\u001e"))
                  .append(j2);
               String s29 = sprfke.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00143W'");
               j2++;
               sprdpz.spr_u251B__u2591_/* $VF was: spr┛░ */(s17, stringbuilder.append(s29).toString());
            }

            String s18 = sprnwbax.spr_u203B__u2591_/* $VF was: spr※░ */().spr_u00AE_.spr_u2018_;
            StringBuilder stringbuilder1 = new StringBuilder()
               .insert(0, sprtkk.spr_u2156__u201C_/* $VF was: spr⅖“ */("EE\u001aAEF\u0006\\\u000eP\u0019\u001a\u0019Y\u0003Q\u000f"))
               .append(l1);
            String s25 = sprfke.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00143W'");
            l1++;
            sprdpz.spr_u251B__u2591_/* $VF was: spr┛░ */(s18, stringbuilder1.append(s25).toString());
            if (sprnwbax.getNotesSlide() != null) {
               s18 = sprnwbax.getNotesSlide().spr_u203B__u2591_/* $VF was: spr※░ */().spr_u00AE_.spr_u2018_;
               stringbuilder1 = new StringBuilder()
                  .insert(0, sprtkk.spr_u2156__u201C_/* $VF was: spr⅖“ */("EE\u001aAE[\u0005A\u000fF9Y\u0003Q\u000fFE[\u0005A\u000fF9Y\u0003Q\u000f"))
                  .append(k2);
               s25 = sprfke.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00143W'");
               k2++;
               sprdpz.spr_u251B__u2591_/* $VF was: spr┛░ */(s18, stringbuilder1.append(s25).toString());
            }
         }

         int i2 = 1;
         int l2 = 1;

         for (Object sprwmcaObject : this.spr_u2243_) {
            sprwmca sprwmca = (sprwmca)sprwmcaObject;
            String s23 = sprwmca.spr_u203B__u2591_/* $VF was: spr※░ */().spr_u00AE_.spr_u2018_;
            StringBuilder stringbuilder4 = new StringBuilder()
               .insert(0, sprtkk.spr_u2156__u201C_/* $VF was: spr⅖“ */("EE\u001aAEF\u0006\\\u000eP'T\u0019A\u000fG\u0019\u001a\u0019Y\u0003Q\u000fx\u000bF\u001eP\u0018"))
               .append(i2);
            String s30 = sprfke.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00143W'");
            i2++;
            sprdpz.spr_u251B__u2591_/* $VF was: spr┛░ */(s23, stringbuilder4.append(s30).toString());
            Iterator iterator10;
            iterator18 = iterator10 = sprwmca.spr_u2018_.iterator();

            while (iterator18.hasNext()) {
               ActiveSlide a = (ActiveSlide)iterator10.next();
               iterator18 = iterator10;
               s23 = a.spr_u203B__u2591_/* $VF was: spr※░ */().spr_u00AE_.spr_u2018_;
               stringbuilder4 = new StringBuilder()
                  .insert(
                     0, sprtkk.spr_u2156__u201C_/* $VF was: spr⅖“ */("EE\u001aAEF\u0006\\\u000eP&T\u0013Z\u001fA\u0019\u001a\u0019Y\u0003Q\u000fy\u000bL\u0005@\u001e")
                  )
                  .append(l2);
               s30 = sprfke.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00143W'");
               l2++;
               sprdpz.spr_u251B__u2591_/* $VF was: spr┛░ */(s23, stringbuilder4.append(s30).toString());
            }
         }

         if (this.spr_u2447_ != null) {
            sprdpz.spr_u251B__u2591_/* $VF was: spr┛░ */(
               this.spr_u2447_.spr_u203B__u2591_/* $VF was: spr※░ */().spr_u00AE_.spr_u2018_,
               sprtkk.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "\u001a\u001aE\u001e\u001a\u0004Z\u001eP\u0019x\u000bF\u001eP\u0018FE[\u0005A\u000fF'T\u0019A\u000fG[\u001b\u0012X\u0006"
               )
            );
         }

         if (this.spr_u2021_ != null) {
            sprdpz.spr_u251B__u2591_/* $VF was: spr┛░ */(
               this.spr_u2021_.spr_u203B__u2591_/* $VF was: spr※░ */().spr_u00AE_.spr_u2018_, sprfke.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015;J?\u0015#[%^$O?w*I?_9IdR*T/U>N\u0006[8N.Hz\u00143W'")
            );
         }

         spralq spralq = new spralq(this.spr_u2595__uFEFF__u2014_.spr_u2509_.size());
         spryfz spryfz = this.spr_u2595__uFEFF__u2014_.spr_u257B__u2591_/* $VF was: spr╻░ */(sprqkz.spr_u2547__u2591_/* $VF was: spr╇░ */("/"));
         spralq.put(spryfz, spryfz);
         String s8 = sprtkk.spr_u2156__u201C_/* $VF was: spr⅖“ */("j\u0012X\u0006F\u0003R\u0004T\u001e@\u0018P\u0019");
         Set set;
         Iterator iterator11 = (set = this.spr_u2595__uFEFF__u2014_.spr_u2509_.keySet()).iterator();

         while (iterator11.hasNext()) {
            String a;
            if ((a = (String)iterator11.next()) != null && set.contains(s8)) {
               this.spr_u2595__uFEFF__u2014_.spr_u2447__u2591_/* $VF was: spr⑇░ */(a);
            }
         }

         spryfz spryfzx;
         if ((spryfzx = this.spr_u2595__uFEFF__u2014_.spr_u257B__u2591_/* $VF was: spr╻░ */(sprqkz.spr_u2547__u2591_/* $VF was: spr╇░ */("/"))) != null) {
            spryfzx.spr_u2020_.spr_u2444__u2590_/* $VF was: spr⑄▐ */("http://schemas.openxmlformats.org/package/2006/relationships/digital-signature/origin");
         }

         spr_u258B__u2154_/* $VF was: spr▋⅔ */(this.spr_u2595__uFEFF__u2014_, this.spr_u2595__uFEFF__u2014_.spr_u00AC_, spralq);
         int i3 = sprfaca != sprfaca.spr_u00A9_ && sprfaca != sprfaca.spr_u2020_ && sprfaca != sprfaca.spr_u201D_ ? 0 : 1;
         spredz[] aspredz = this.spr_u2449__uFEFF__u2014_.spr_u322F__u20E0__u253B_/* $VF was: spr㈯⃠┻ */().spr_u253B__u2590_/* $VF was: spr┻▐ */(sprfke.spr_u2156__u201C_/* $VF was: spr⅖“ */("L)[\u001bH$P.Y?"));

         int l;
         for (int k4 = l = 0; k4 < aspredz.length; k4 = l) {
            aspredz[l].spr_u2588__u2590_/* $VF was: spr█▐ */(i3 != 0);
            spredz spredzx = aspredz[l];
            l++;
            sprdpz.spr_u203B__u2592_/* $VF was: spr※▒ */(spredzx.spr_u2504__u21C7_/* $VF was: spr┄⇇ */(), i3 != 0);
         }

         l = 1;
         Iterator iterator2 = this.spr_u258A__uFEFF__u2014_.iterator();

         while (iterator2.hasNext()) {
            sprrar a;
            if ((a = (sprrar)iterator2.next()).spr_u2020_ != null && spralq.containsKey(a.spr_u2020_)) {
               String s19 = a.spr_u2020_.spr_u2018_;
               String s24 = sprtkk.spr_u2156__u201C_/* $VF was: spr⅖“ */("EE\u001aAEX\u000fQ\u0003TE\\\u0007T\rP\u0011\u0005\u0017\u001b\u0011\u0004\u0017");
               Object[] aobject = new Object[2];
               boolean flag6 = true;
               Integer integer = l;
               l++;
               aobject[0] = integer;
               aobject[1] = ImageCollection.spr_u21A0__u3020_/* $VF was: spr↠〠 */(a.spr_u2020_.spr_u201C_);
               sprdpz.spr_u251B__u2591_/* $VF was: spr┛░ */(s19, sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s24, aobject));
            }
         }

         if (this.spr_u233B_.spr_u2018_ != null) {
            this.spr_u233B_.spr_uFEFF__u2014__u3028_/* $VF was: spr﻿—〨 */(sprdpz);
         }

         sprrbca sprrbca;
         if (this.spr_u251F_ != null) {
            this.spr_u251F_.spr_u232C__u2156_/* $VF was: spr⌬⅖ */();
            sprpcz sprpcz = this.spr_u2449__uFEFF__u2014_.spr_u322F__u20E0__u253B_/* $VF was: spr㈯⃠┻ */();
            sprrbca = this;
            sprpcz.spr_u250A__u2590_/* $VF was: spr┊▐ */(
               "http://schemas.openxmlformats.org/officeDocument/2006/relationships/theme", this.spr_u251F_.spr_u252C__u2516_/* $VF was: spr┬┖ */(), TriState.NULL
            );
         } else {
            this.spr_u2449__uFEFF__u2014_.spr_u322F__u20E0__u253B_/* $VF was: spr㈯⃠┻ */().spr_u2444__u2590_/* $VF was: spr⑄▐ */("http://schemas.openxmlformats.org/officeDocument/2006/relationships/theme");
            sprrbca = this;
         }

         if (sprrbca.spr_u2242_ != null
            && (
                  aspredz = this.spr_u2449__uFEFF__u2014_
                     .spr_u322F__u20E0__u253B_/* $VF was: spr㈯⃠┻ */()
                     .spr_u253B__u2590_/* $VF was: spr┻▐ */("http://schemas.openxmlformats.org/officeDocument/2006/relationships/presProps")
               ).length
               > 0) {
            spryfz spryfzx2 = this.spr_u2595__uFEFF__u2014_.spr_u257B__u2591_/* $VF was: spr╻░ */(aspredz[0].spr_u2504__u21C7_/* $VF was: spr┄⇇ */());
            sprpdja sprpdja = new sprpdja();
            sprpdja sprpdjaxx = null;
            boolean flag3 = false /* VF: Semaphore variable */;

            label2160: {
               try {
                  flag3 = true;
                  sprvmga a = new sprvmga();
                  a.spr_u2585__u2515_/* $VF was: spr▅┕ */(new sprkfha(false));
                  a.spr_u2583__u2030__uFEFF__u2014_/* $VF was: spr▃‰﻿— */(true);
                  sprnmga ax = sprnmga.spr_u2557__u2030__uFEFF__u2014_/* $VF was: spr╗‰﻿— */(sprpdja, a);
                  boolean flag4 = false /* VF: Semaphore variable */;

                  try {
                     flag4 = true;
                     ax.spr_u2155__u25A8_/* $VF was: spr⅕▨ */();
                     this.spr_u2242_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("", ax, sprfke.spr_u2156__u201C_/* $VF was: spr⅖“ */("J9_8_%N*N\"U%j9"));
                     ax.spr_u2120__u25A8_/* $VF was: spr℠▨ */();
                     ax.spr_u222D__u00AE_/* $VF was: spr∭® */();
                     spryfzx2.spr_u2026_ = sprpdja.spr_u2584__u222B_/* $VF was: spr▄∫ */();
                     if (spryfzx2.spr_u00B6_ != null) {
                        spryfzx2.spr_u00B6_
                           .spr_u252A__u253B_/* $VF was: spr┪┻ */(sprszca.spr_u2517__u2536_/* $VF was: spr┗┶ */().spr_u2532__u2518_/* $VF was: spr┲┘ */(sprpdja.spr_u2584__u222B_/* $VF was: spr▄∫ */()));
                        flag4 = false;
                     } else {
                        flag4 = false;
                     }
                  } finally {
                     if (flag4) {
                        if (ax != null) {
                           ax.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
                        }
                     }
                  }

                  if (ax != null) {
                     sprpdjaxx = sprpdja;
                     ax.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
                     flag3 = false;
                     break label2160;
                  }

                  flag3 = false;
               } finally {
                  if (flag3) {
                     if (sprpdja != null) {
                        sprpdja.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
                     }
                  }
               }

               sprpdjaxx = sprpdja;
            }

            if (sprpdjaxx != null) {
               sprpdja.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
            }
         }

         byte[] abyte2 = new byte[65536];
         boolean flag5 = true;
         byte[] abyte = abyte2;
         sprwvn sprwvnx = new sprwvn(this.spr_u2595__uFEFF__u2014_.spr_u2509_.size());
         int j3 = 1;
         int k3 = 1;

         for (Object spryfzObject : spralq.values()) {
            spryfz entry1 = (spryfz)spryfzObject;
            switch (spr_uFE3B_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(entry1.spr_u201C_)) {
               case 0:

                  String s21 = entry1.spr_u2018_;
                  StringBuilder stringbuilder3 = new StringBuilder()
                     .insert(0, sprtkk.spr_u2156__u201C_/* $VF was: spr⅖“ */("EE\u001aAEA\u000bR\u0019\u001a\u001eT\r"))
                     .append(j3);
                  String s27 = sprfke.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00143W'");
                  j3++;
                  sprdpz.spr_u251B__u2591_/* $VF was: spr┛░ */(s21, stringbuilder3.append(s27).toString());
                  break;
               case 1:
                  String s20 = entry1.spr_u2018_;
                  StringBuilder stringbuilder2 = new StringBuilder()
                     .insert(0, sprtkk.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001a\u001aE\u001e\u001a\u001e]\u000fX\u000f\u001a\u001e]\u000fX\u000f"))
                     .append(k3);
                  String s26 = sprfke.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00143W'");
                  k3++;
                  sprdpz.spr_u251B__u2591_/* $VF was: spr┛░ */(s20, stringbuilder2.append(s26).toString());
            }
         }

         this.spr_u25CD__u2154_/* $VF was: spr◍⅔ */(sprfaca);
         Iterator iterator12;
         iterator18 = iterator12 = spralq.values().iterator();

         while (iterator18.hasNext()) {
            spryfz entry2 = (spryfz)iterator12.next();
            String a;
            if ((a = sprdpz.spr_u06E9__u2592_/* $VF was: spr۩▒ */(entry2.spr_u2018_)) == null) {
               iterator18 = iterator12;
            } else {
               sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvnx, new sprnyja(a, entry2));
               iterator18 = iterator12;
            }
         }

         sprwvnx.sort(sprbxaa.spr_u2031_);
         sprpdja sprpdja = new sprpdja();
         boolean flag2 = false /* VF: Semaphore variable */;

         try {
            flag2 = true;
            String s9 = "/[Content_Types].xml".substring(1, 1 + ("/[Content_Types].xml".length() - 1));
            sprgmga sprgmga;
            (sprgmga = new sprgmga(sprpdja, sprszca.spr_u2517__u2536_/* $VF was: spr┗┶ */())).spr_u2242__u2022__uFEFF__u2014_/* $VF was: spr≂•﻿— */(sprdpz.spr_u203C_ ? 1 : 0);
            sprgmga.spr_u2155__u25A8_/* $VF was: spr⅕▨ */();
            sprgmga.spr_u251D__u25A7_/* $VF was: spr┝▧ */("Types");
            sprgmga.spr_u253B__u00A9_/* $VF was: spr┻© */("xmlns", "http://schemas.openxmlformats.org/package/2006/content-types");
            spralq spralqx = new spralq();
            Iterator iterator3 = sprwvnx.iterator();

            label2127:
            while (true) {
               iterator18 = iterator3;

               while (iterator18.hasNext()) {
                  sprnyja a;
                  spryfz entry3 = (spryfz)(a = (sprnyja)iterator3.next()).getValue();
                  String ax;
                  int axx;
                  if ((axx = (ax = (String)a.getKey()).lastIndexOf(46)) < 0) {
                     iterator18 = iterator3;
                  } else {
                     String s4 = ax.substring(axx).toLowerCase();
                     String axxx;
                     if ((axxx = (String)spralqx.get(s4)) == null) {
                        spralqx.put(s4, entry3.spr_u201C_);
                        continue label2127;
                     }

                     if ("".equals(axxx)) {
                        continue label2127;
                     }

                     if (!sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(axxx, entry3.spr_u201C_)) {
                        spralqx.put(s4, "");
                        continue label2127;
                     }

                     iterator18 = iterator3;
                  }
               }

               for (Object s12Object : spralqx.keySet()) {
                  String s12 = (String)s12Object;
                  String s13 = (String)spralqx.get(s12);
                  if (!"".equals(s13)) {
                     sprgmga.spr_u251D__u25A7_/* $VF was: spr┝▧ */("Default");
                     sprgmga.spr_u253B__u00A9_/* $VF was: spr┻© */("Extension", s12.substring(1));
                     sprgmga.spr_u253B__u00A9_/* $VF was: spr┻© */("ContentType", s13);
                     sprgmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
                  }
               }

               iterator3 = sprwvnx.iterator();

               label2106:
               while (true) {
                  for (Iterator iterator17 = iterator3; iterator17.hasNext(); iterator17 = iterator3) {
                     sprnyja sprnyja;
                     spryfz entry4 = (spryfz)(sprnyja = (sprnyja)iterator3.next()).getValue();
                     String s14;
                     int l3;
                     if ((l3 = (s14 = (String)sprnyja.getKey()).lastIndexOf(46)) >= 0) {
                        String s15 = s14.substring(l3).toLowerCase();
                        if (!sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */((String)spralqx.get(s15), entry4.spr_u201C_)) {
                           sprgmga.spr_u251D__u25A7_/* $VF was: spr┝▧ */("Override");
                           sprgmga.spr_u253B__u00A9_/* $VF was: spr┻© */("PartName", s14);
                           sprgmga.spr_u253B__u00A9_/* $VF was: spr┻© */("ContentType", entry4.spr_u201C_);
                           sprgmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
                        }
                        continue label2106;
                     }
                  }

                  sprgmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
                  sprgmga.spr_u2120__u25A8_/* $VF was: spr℠▨ */();
                  sprgmga.spr_u222D__u00AE_/* $VF was: spr∭® */();
                  sprdpz.spr_u2019__u2591_/* $VF was: spr’░ */().spr_u2327__u2504_/* $VF was: spr⌧┄ */(false);
                  sprdpz.spr_u2019__u2591_/* $VF was: spr’░ */().spr_u253B__u2503_/* $VF was: spr┻┃ */(s9, null, sprpdja.spr_u2584__u222B_/* $VF was: spr▄∫ */());
                  flag2 = false;
                  break label2127;
               }
            }
         } finally {
            if (flag2) {
               if (sprpdja != null) {
                  sprpdja.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
               }
            }
         }

         sprwvn sprwvnxx;
         if (sprpdja != null) {
            sprwvnxx = sprwvnx;
            sprpdja.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
         } else {
            sprwvnxx = sprwvnx;
         }

         Iterator iterator13 = sprwvnxx.iterator();

         label2097:
         while (true) {
            iterator18 = iterator13;

            while (iterator18.hasNext()) {
               sprnyja sprnyjax;
               String s10;
               String s11 = s10 = (String)(sprnyjax = (sprnyja)iterator13.next()).getKey();
               s10 = s10.substring(1, 1 + (s10.length() - 1));
               spryfz entry5 = (spryfz)sprnyjax.getValue();
               sprpdja sprpdjax = new sprpdja();
               boolean flag = false /* VF: Semaphore variable */;

               label2306: {
                  try {
                     label2339: {
                        flag = true;
                        sprdpz sprdpzx;
                        if (entry5.spr_u00B6_ != null) {
                           if (entry5.spr_u00B6_ instanceof sprkyq && entry5.spr_u00B6_.spr_u232C_) {
                              byte[] abyte1 = entry5.spr_u00B6_.spr_u2157__u253A_/* $VF was: spr⅗┺ */().getBytes();
                              sprpdjax.spr_u215F__u00A9_/* $VF was: spr⅟© */(abyte1, 0, abyte1.length);
                              sprdpzx = sprdpz;
                           } else {
                              sprdpzx = sprdpz;
                              spr_u2030__u2155_/* $VF was: spr‰⅕ */(sprdpz, sprpdjax, entry5.spr_u00B6_);
                           }
                        } else if (entry5.spr_u2020_ != null) {
                           entry5.spr_u2020_.spr_u2580__u258F_/* $VF was: spr▀▏ */(sprdpz, sprpdjax, s11.substring(0, 0 + s11.lastIndexOf(47) + 1));
                           sprdpzx = sprdpz;
                        } else {
                           if (entry5.spr_u2026_ != null) {
                              sprdpz.spr_u2019__u2591_/* $VF was: spr’░ */().spr_u2327__u2504_/* $VF was: spr⌧┄ */(spr_u2518_.spr_u2444__u00A9_/* $VF was: spr⑄© */(entry5.spr_u201C_));
                              if (sprdpz.spr_u2019__u2591_/* $VF was: spr’░ */().spr_u251A_/* $VF was: spr┚ */(s10) == null) {
                                 sprdpz.spr_u2019__u2591_/* $VF was: spr’░ */().spr_u253B__u2503_/* $VF was: spr┻┃ */(s10, null, entry5.spr_u2026_);
                                 flag = false;
                              } else {
                                 flag = false;
                              }
                              break label2339;
                           }

                           if (entry5.spr_u2031_ == null) {
                              throw new AppException(sprfke.spr_u2156__u201C_/* $VF was: spr⅖“ */("s%N.H%['\u001a8[=S%]k_9H$He"));
                           }

                           spreen spreen = entry5.spr_u2031_.spr_u2527__u2505_/* $VF was: spr┧┅ */();
                           spreen spreenx = null;
                           boolean flag1 = false /* VF: Semaphore variable */;

                           label2080: {
                              try {
                                 flag1 = true;
                                 if (!entry5.spr_u2031_
                                    .spr_u2509__u2021_/* $VF was: spr┉‡ */()
                                    .equals(sprtkk.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001aE\u001e\u001a\u001c\\\u000fB:G\u0005E\u0019\u001b\u0012X\u0006"))) {
                                    int i4;
                                    while ((i4 = spreen.spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte, 0, abyte.length)) != 0) {
                                       sprpdjax.spr_u215F__u00A9_/* $VF was: spr⅟© */(abyte, 0, i4);
                                    }

                                    spreenx = spreen;
                                    flag1 = false;
                                    break label2080;
                                 }

                                 String s16 = new spridja(spreen)
                                    .spr_u232C__u2590_/* $VF was: spr⌬▐ */()
                                    .replace(sprqkz.spr_u2023_, sprqkz.spr_u250B_)
                                    .replace(sprqkz.spr_u250C_, sprqkz.spr_u2508_)
                                    .replace(sprqkz.spr_u2524_, sprqkz.spr_u00A9_);
                                 spreenx = new sprpdja();
                                 sprmcja a = new sprmcja(spreenx);
                                 spreen spreenxx = spreenx;
                                 a.spr_u251D__u250B_/* $VF was: spr┝┋ */(s16);
                                 a.spr_u222D__u00AE_/* $VF was: spr∭® */();
                                 spreenx.spr_u2509__u2502_/* $VF was: spr┉│ */(0L, 0);

                                 int ax;
                                 while ((ax = spreenxx.spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte, 0, abyte.length)) != 0) {
                                    sprpdjax.spr_u215F__u00A9_/* $VF was: spr⅟© */(abyte, 0, ax);
                                    spreenxx = spreenx;
                                 }

                                 flag1 = false;
                              } finally {
                                 if (flag1) {
                                    if (spreen != null) {
                                       spreen.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
                                    }
                                 }
                              }

                              spreenx = spreen;
                           }

                           if (spreenx != null) {
                              spreen.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
                           }

                           sprdpzx = sprdpz;
                        }

                        sprdpzx.spr_u2019__u2591_/* $VF was: spr’░ */().spr_u2327__u2504_/* $VF was: spr⌧┄ */(spr_u2518_.containsKey(entry5.spr_u201C_));
                        sprdpz.spr_u2019__u2591_/* $VF was: spr’░ */().spr_u253B__u2503_/* $VF was: spr┻┃ */(s10, null, sprpdjax.spr_u2584__u222B_/* $VF was: spr▄∫ */());
                        flag = false;
                        break label2306;
                     }
                  } finally {
                     if (flag) {
                        if (sprpdjax != null) {
                           sprpdjax.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
                        }
                     }
                  }

                  if (sprpdjax == null) {
                     continue label2097;
                  }

                  iterator18 = iterator13;
                  sprpdjax.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
                  continue;
               }

               if (sprpdjax != null) {
                  sprpdjax.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
               }
               continue label2097;
            }

            iterator13 = this.spr_u2595__uFEFF__u2014_.spr_u2509_.values().iterator();

            while (iterator13.hasNext()) {
               sprkyq sprkyq;
               if ((sprkyq = ((spryfz)iterator13.next()).spr_u00B6_) != null) {
                  sprkyq.spr_u222B__u253B_/* $VF was: spr∫┻ */();
               }
            }

            return;
         }
      }
   }

   public void setHighQualityImage(boolean i) {
      this.spr_u232C_ = (boolean)i;
   }

   public sprwsx spr_u2545__u2154_/* $VF was: spr╅⅔ */() {
      if (this.spr_u2242_ == null) {
         this.spr_u2242_ = new sprwsx();
      }

      return this.spr_u2242_;
   }

   public void spr_u2545__u2551_/* $VF was: spr╅║ */(boolean i) {
      if (i != this.spr_u2545__u2154_/* $VF was: spr╅⅔ */().spr_u00AC__u2583_/* $VF was: spr¬▃ */().spr_u2327__u2550_/* $VF was: spr⌧═ */()) {
         this.spr_u2545__u2154_/* $VF was: spr╅⅔ */().spr_u00AC__u2583_/* $VF was: spr¬▃ */().spr_u2545__u2551_/* $VF was: spr╅║ */((boolean)i);
      }
   }

   public boolean spr_u232E__u2551_/* $VF was: spr⌮║ */() {
      return this.spr_u2545__u2154_/* $VF was: spr╅⅔ */().spr_u00AC__u2583_/* $VF was: spr¬▃ */().spr_u232E__u2551_/* $VF was: spr⌮║ */();
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void spr_u2523__u2154_/* $VF was: spr┣⅔ */(SlideShowType slideshowtype) {
      if (slideshowtype != this.spr_u233B__u2588_/* $VF was: spr⌻█ */()) {
         switch (sprnzba.spr_u2031_[slideshowtype.ordinal()]) {
            case 1:

               this.spr_u2545__u2154_/* $VF was: spr╅⅔ */().spr_u00AC__u2583_/* $VF was: spr¬▃ */().spr_u2531__u2551_/* $VF was: spr┱║ */(sprgvx.spr_u2501__u2585_/* $VF was: spr━▅ */("browse", new sprlst()));
               return;
            case 2:
               this.spr_u2545__u2154_/* $VF was: spr╅⅔ */().spr_u00AC__u2583_/* $VF was: spr¬▃ */().spr_u2531__u2551_/* $VF was: spr┱║ */(sprgvx.spr_u2501__u2585_/* $VF was: spr━▅ */("kiosk", new spriot()));
               return;
            default:
               this.spr_u2545__u2154_/* $VF was: spr╅⅔ */()
                  .spr_u00AC__u2583_/* $VF was: spr¬▃ */()
                  .spr_u2531__u2551_/* $VF was: spr┱║ */(sprgvx.spr_u2501__u2585_/* $VF was: spr━▅ */("present", new sprzau()));
         }
      }
   }

   public boolean spr_u251F__u2154_/* $VF was: spr┟⅔ */() {
      return this.spr_u251D_;
   }

   public void spr_u2026__u2155_/* $VF was: spr…⅕ */(sprldp sprldp) {
      this.spr_u251D__u2155_/* $VF was: spr┝⅕ */();
      if (this.spr_u2026_ != null && this.spr_u2026_.spr_u2031_.size() > 0) {
         new sprenca(this.spr_u2026_).spr_u215D__u2157_/* $VF was: spr⅝⅗ */(sprldp);
      }
   }

      public sprrbca() {
      com.spire.presentation.packages.sprafba recoveredValue1 = new com.spire.presentation.packages.sprafba();
      this((com.spire.presentation.packages.sprafba)(recoveredValue1));
      com.spire.presentation.TextParagraphProperties recoveredValue2 = com.spire.presentation.packages.sprrbca.spr_u2326_;
      ((com.spire.presentation.TextParagraphProperties)(recoveredValue2)).setIndent((float)(0.0F));
      com.spire.presentation.TextParagraphProperties recoveredValue3 = com.spire.presentation.packages.sprrbca.spr_u2326_;
      ((com.spire.presentation.TextParagraphProperties)(recoveredValue3)).setRightMargin((float)(0.0F));
      com.spire.presentation.TextParagraphProperties recoveredValue4 = com.spire.presentation.packages.sprrbca.spr_u2326_;
      ((com.spire.presentation.TextParagraphProperties)(recoveredValue4)).setLeftMargin((float)(0.0F));
      com.spire.presentation.TextParagraphProperties recoveredValue5 = com.spire.presentation.packages.sprrbca.spr_u2326_;
      ((com.spire.presentation.TextParagraphProperties)(recoveredValue5)).setBulletSize((float)(100.0F));
      com.spire.presentation.TextParagraphProperties recoveredValue6 = com.spire.presentation.packages.sprrbca.spr_u2326_;
      ((com.spire.presentation.TextParagraphProperties)(recoveredValue6)).setNumberedBulletStartWith((short)((short)(1)));
      com.spire.presentation.TextParagraphProperties recoveredValue7 = com.spire.presentation.packages.sprrbca.spr_u2326_;
      com.spire.presentation.TextAlignmentType recoveredValue8 = com.spire.presentation.TextAlignmentType.LEFT;
      ((com.spire.presentation.TextParagraphProperties)(recoveredValue7)).setAlignment((com.spire.presentation.TextAlignmentType)(recoveredValue8));
      com.spire.presentation.TextParagraphProperties recoveredValue9 = com.spire.presentation.packages.sprrbca.spr_u2326_;
      com.spire.presentation.TextBulletType recoveredValue10 = com.spire.presentation.TextBulletType.NONE;
      ((com.spire.presentation.TextParagraphProperties)(recoveredValue9)).setTextTextBulletType((com.spire.presentation.TextBulletType)(recoveredValue10));
      com.spire.presentation.TextParagraphProperties recoveredValue11 = com.spire.presentation.packages.sprrbca.spr_u2326_;
      ((com.spire.presentation.TextParagraphProperties)(recoveredValue11)).setDefaultTabSize((float)(72.0F));
      com.spire.presentation.TextParagraphProperties recoveredValue12 = com.spire.presentation.packages.sprrbca.spr_u2326_;
      com.spire.presentation.TriState recoveredValue13 = com.spire.presentation.TriState.FALSE;
      ((com.spire.presentation.TextParagraphProperties)(recoveredValue12)).setEastAsianLineBreak((com.spire.presentation.TriState)(recoveredValue13));
      com.spire.presentation.TextParagraphProperties recoveredValue14 = com.spire.presentation.packages.sprrbca.spr_u2326_;
      com.spire.presentation.FontAlignmentType recoveredValue15 = com.spire.presentation.FontAlignmentType.AUTO;
      ((com.spire.presentation.TextParagraphProperties)(recoveredValue14)).setFontAlignment((com.spire.presentation.FontAlignmentType)(recoveredValue15));
      com.spire.presentation.TextParagraphProperties recoveredValue16 = com.spire.presentation.packages.sprrbca.spr_u2326_;
      com.spire.presentation.TriState recoveredValue17 = com.spire.presentation.TriState.TRUE;
      ((com.spire.presentation.TextParagraphProperties)(recoveredValue16)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue17));
      com.spire.presentation.TextParagraphProperties recoveredValue18 = com.spire.presentation.packages.sprrbca.spr_u2326_;
      com.spire.presentation.TriState recoveredValue19 = com.spire.presentation.TriState.FALSE;
      ((com.spire.presentation.TextParagraphProperties)(recoveredValue18)).spr_u215D__u3027_((com.spire.presentation.TriState)(recoveredValue19));
      com.spire.presentation.TextParagraphProperties recoveredValue20 = com.spire.presentation.packages.sprrbca.spr_u2326_;
      com.spire.presentation.TriState recoveredValue21 = com.spire.presentation.TriState.FALSE;
      ((com.spire.presentation.TextParagraphProperties)(recoveredValue20)).isBulletInheritFont((com.spire.presentation.TriState)(recoveredValue21));
      com.spire.presentation.TextParagraphProperties recoveredValue22 = com.spire.presentation.packages.sprrbca.spr_u2326_;
      com.spire.presentation.TriState recoveredValue23 = com.spire.presentation.TriState.FALSE;
      ((com.spire.presentation.TextParagraphProperties)(recoveredValue22)).setLatinLineBreak((com.spire.presentation.TriState)(recoveredValue23));
      com.spire.presentation.TextParagraphProperties recoveredValue24 = com.spire.presentation.packages.sprrbca.spr_u2326_;
      com.spire.presentation.TriState recoveredValue25 = com.spire.presentation.TriState.FALSE;
      ((com.spire.presentation.TextParagraphProperties)(recoveredValue24)).setRightToLeft((com.spire.presentation.TriState)(recoveredValue25));
      com.spire.presentation.TextParagraphProperties recoveredValue26 = com.spire.presentation.packages.sprrbca.spr_u2326_;
      ((com.spire.presentation.TextParagraphProperties)(recoveredValue26)).setSpaceAfter((float)(0.0F));
      com.spire.presentation.TextParagraphProperties recoveredValue27 = com.spire.presentation.packages.sprrbca.spr_u2326_;
      ((com.spire.presentation.TextParagraphProperties)(recoveredValue27)).setSpaceBefore((float)(0.0F));
      com.spire.presentation.TextParagraphProperties recoveredValue28 = com.spire.presentation.packages.sprrbca.spr_u2326_;
      ((com.spire.presentation.TextParagraphProperties)(recoveredValue28)).setLineSpacing((float)(100.0F));
      com.spire.presentation.TextParagraphProperties recoveredValue29 = com.spire.presentation.packages.sprrbca.spr_u2326_;
      com.spire.presentation.PortionFormatEx recoveredValue30 = ((com.spire.presentation.TextParagraphProperties)(recoveredValue29)).getDefaultTextRangeProperties();
      ((com.spire.presentation.PortionFormatEx)(recoveredValue30)).setFontHeight((float)(18.0F));
      com.spire.presentation.TextParagraphProperties recoveredValue31 = com.spire.presentation.packages.sprrbca.spr_u2326_;
      com.spire.presentation.PortionFormatEx recoveredValue32 = ((com.spire.presentation.TextParagraphProperties)(recoveredValue31)).getDefaultTextRangeProperties();
      com.spire.presentation.drawing.FillFormat recoveredValue33 = ((com.spire.presentation.PortionFormatEx)(recoveredValue32)).getFill();
      com.spire.presentation.drawing.FillFormatType recoveredValue34 = com.spire.presentation.drawing.FillFormatType.SOLID;
      ((com.spire.presentation.drawing.FillFormat)(recoveredValue33)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue34));
      tryExitrecoveredValue35: {
try {
         com.spire.presentation.TextParagraphProperties recoveredValue36 = com.spire.presentation.packages.sprrbca.spr_u2326_;
         com.spire.presentation.PortionFormatEx recoveredValue37 = ((com.spire.presentation.TextParagraphProperties)(recoveredValue36)).getDefaultTextRangeProperties();
         com.spire.presentation.drawing.FillFormat recoveredValue38 = ((com.spire.presentation.PortionFormatEx)(recoveredValue37)).getFill();
         com.spire.presentation.drawing.ColorFormat recoveredValue39 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue38)).getSolidColor();
         com.spire.presentation.drawing.SchemeColor recoveredValue40 = com.spire.presentation.drawing.SchemeColor.STYLE_COLOR;
         ((com.spire.presentation.drawing.ColorFormat)(recoveredValue39)).setSchemeColor((com.spire.presentation.drawing.SchemeColor)(recoveredValue40));
         
         break tryExitrecoveredValue35;
      } catch (java.lang.Exception recoveredValue42) {
         ((java.lang.Exception)(recoveredValue42)).printStackTrace();
         
         break tryExitrecoveredValue35;
      }
      }
      com.spire.presentation.TextParagraphProperties recoveredValue44 = com.spire.presentation.packages.sprrbca.spr_u2326_;
      com.spire.presentation.PortionFormatEx recoveredValue45 = ((com.spire.presentation.TextParagraphProperties)(recoveredValue44)).getDefaultTextRangeProperties();
      ((com.spire.presentation.PortionFormatEx)(recoveredValue45)).setScriptDistance((float)(0.0F));
      com.spire.presentation.TextParagraphProperties recoveredValue46 = com.spire.presentation.packages.sprrbca.spr_u2326_;
      com.spire.presentation.PortionFormatEx recoveredValue47 = ((com.spire.presentation.TextParagraphProperties)(recoveredValue46)).getDefaultTextRangeProperties();
      ((com.spire.presentation.PortionFormatEx)(recoveredValue47)).setFontMinSize((float)(12.0F));
      com.spire.presentation.TextParagraphProperties recoveredValue48 = com.spire.presentation.packages.sprrbca.spr_u2326_;
      com.spire.presentation.PortionFormatEx recoveredValue49 = ((com.spire.presentation.TextParagraphProperties)(recoveredValue48)).getDefaultTextRangeProperties();
      com.spire.presentation.TextFont recoveredValue52 = new com.spire.presentation.TextFont((java.lang.String)(("Arial")));
      ((com.spire.presentation.PortionFormatEx)(recoveredValue49)).setLatinFont((com.spire.presentation.TextFont)(recoveredValue52));
      com.spire.presentation.TextParagraphProperties recoveredValue53 = com.spire.presentation.packages.sprrbca.spr_u2326_;
      com.spire.presentation.PortionFormatEx recoveredValue54 = ((com.spire.presentation.TextParagraphProperties)(recoveredValue53)).getDefaultTextRangeProperties();
      com.spire.presentation.TextFont recoveredValue57 = new com.spire.presentation.TextFont((java.lang.String)(("Arial")));
      ((com.spire.presentation.PortionFormatEx)(recoveredValue54)).setEastAsianFont((com.spire.presentation.TextFont)(recoveredValue57));
      com.spire.presentation.TextParagraphProperties recoveredValue58 = com.spire.presentation.packages.sprrbca.spr_u2326_;
      com.spire.presentation.PortionFormatEx recoveredValue59 = ((com.spire.presentation.TextParagraphProperties)(recoveredValue58)).getDefaultTextRangeProperties();
      com.spire.presentation.TextFont recoveredValue62 = new com.spire.presentation.TextFont((java.lang.String)(("Arial")));
      ((com.spire.presentation.PortionFormatEx)(recoveredValue59)).setComplexScriptFont((com.spire.presentation.TextFont)(recoveredValue62));
      com.spire.presentation.TextParagraphProperties recoveredValue63 = com.spire.presentation.packages.sprrbca.spr_u2326_;
      com.spire.presentation.PortionFormatEx recoveredValue64 = ((com.spire.presentation.TextParagraphProperties)(recoveredValue63)).getDefaultTextRangeProperties();
      com.spire.presentation.TextFont recoveredValue67 = new com.spire.presentation.TextFont((java.lang.String)(("Wingdings")));
      ((com.spire.presentation.PortionFormatEx)(recoveredValue64)).setSymbolFont((com.spire.presentation.TextFont)(recoveredValue67));
      com.spire.presentation.TextParagraphProperties recoveredValue68 = com.spire.presentation.packages.sprrbca.spr_u2326_;
      com.spire.presentation.PortionFormatEx recoveredValue69 = ((com.spire.presentation.TextParagraphProperties)(recoveredValue68)).getDefaultTextRangeProperties();
      com.spire.presentation.TriState recoveredValue70 = com.spire.presentation.TriState.FALSE;
      ((com.spire.presentation.PortionFormatEx)(recoveredValue69)).isBold((com.spire.presentation.TriState)(recoveredValue70));
      com.spire.presentation.TextParagraphProperties recoveredValue71 = com.spire.presentation.packages.sprrbca.spr_u2326_;
      com.spire.presentation.PortionFormatEx recoveredValue72 = ((com.spire.presentation.TextParagraphProperties)(recoveredValue71)).getDefaultTextRangeProperties();
      com.spire.presentation.TriState recoveredValue73 = com.spire.presentation.TriState.FALSE;
      ((com.spire.presentation.PortionFormatEx)(recoveredValue72)).isItalic((com.spire.presentation.TriState)(recoveredValue73));
      com.spire.presentation.TextParagraphProperties recoveredValue74 = com.spire.presentation.packages.sprrbca.spr_u2326_;
      com.spire.presentation.PortionFormatEx recoveredValue75 = ((com.spire.presentation.TextParagraphProperties)(recoveredValue74)).getDefaultTextRangeProperties();
      com.spire.presentation.TextUnderlineType recoveredValue76 = com.spire.presentation.TextUnderlineType.NONE;
      ((com.spire.presentation.PortionFormatEx)(recoveredValue75)).setTextUnderlineType((com.spire.presentation.TextUnderlineType)(recoveredValue76));
      com.spire.presentation.TextParagraphProperties recoveredValue77 = com.spire.presentation.packages.sprrbca.spr_u2326_;
      com.spire.presentation.PortionFormatEx recoveredValue78 = ((com.spire.presentation.TextParagraphProperties)(recoveredValue77)).getDefaultTextRangeProperties();
      com.spire.presentation.TriState recoveredValue79 = com.spire.presentation.TriState.FALSE;
      ((com.spire.presentation.PortionFormatEx)(recoveredValue78)).spr_u2121__u2156_((com.spire.presentation.TriState)(recoveredValue79));
      com.spire.presentation.TextParagraphProperties recoveredValue80 = com.spire.presentation.packages.sprrbca.spr_u2326_;
      com.spire.presentation.PortionFormatEx recoveredValue81 = ((com.spire.presentation.TextParagraphProperties)(recoveredValue80)).getDefaultTextRangeProperties();
      com.spire.presentation.TriState recoveredValue82 = com.spire.presentation.TriState.FALSE;
      ((com.spire.presentation.PortionFormatEx)(recoveredValue81)).spr_u2501__u2156_((com.spire.presentation.TriState)(recoveredValue82));
      com.spire.presentation.TextParagraphProperties recoveredValue83 = com.spire.presentation.packages.sprrbca.spr_u2326_;
      com.spire.presentation.PortionFormatEx recoveredValue84 = ((com.spire.presentation.TextParagraphProperties)(recoveredValue83)).getDefaultTextRangeProperties();
      com.spire.presentation.TriState recoveredValue85 = com.spire.presentation.TriState.FALSE;
      ((com.spire.presentation.PortionFormatEx)(recoveredValue84)).setKumimoji((com.spire.presentation.TriState)(recoveredValue85));
      com.spire.presentation.TextParagraphProperties recoveredValue86 = com.spire.presentation.packages.sprrbca.spr_u2326_;
      com.spire.presentation.PortionFormatEx recoveredValue87 = ((com.spire.presentation.TextParagraphProperties)(recoveredValue86)).getDefaultTextRangeProperties();
      com.spire.presentation.TriState recoveredValue88 = com.spire.presentation.TriState.FALSE;
      ((com.spire.presentation.PortionFormatEx)(recoveredValue87)).setNoProofing((com.spire.presentation.TriState)(recoveredValue88));
      com.spire.presentation.TextParagraphProperties recoveredValue89 = com.spire.presentation.packages.sprrbca.spr_u2326_;
      com.spire.presentation.PortionFormatEx recoveredValue90 = ((com.spire.presentation.TextParagraphProperties)(recoveredValue89)).getDefaultTextRangeProperties();
      com.spire.presentation.TriState recoveredValue91 = com.spire.presentation.TriState.FALSE;
      ((com.spire.presentation.PortionFormatEx)(recoveredValue90)).setNormaliseHeight((com.spire.presentation.TriState)(recoveredValue91));
      com.spire.presentation.TextParagraphProperties recoveredValue92 = com.spire.presentation.packages.sprrbca.spr_u2326_;
      com.spire.presentation.PortionFormatEx recoveredValue93 = ((com.spire.presentation.TextParagraphProperties)(recoveredValue92)).getDefaultTextRangeProperties();
      com.spire.presentation.TextStrikethroughType recoveredValue94 = com.spire.presentation.TextStrikethroughType.NONE;
      ((com.spire.presentation.PortionFormatEx)(recoveredValue93)).setTextStrikethroughType((com.spire.presentation.TextStrikethroughType)(recoveredValue94));
      com.spire.presentation.TextParagraphProperties recoveredValue95 = com.spire.presentation.packages.sprrbca.spr_u2326_;
      com.spire.presentation.PortionFormatEx recoveredValue96 = ((com.spire.presentation.TextParagraphProperties)(recoveredValue95)).getDefaultTextRangeProperties();
      com.spire.presentation.TextCapType recoveredValue97 = com.spire.presentation.TextCapType.NONE;
      ((com.spire.presentation.PortionFormatEx)(recoveredValue96)).setTextCapType((com.spire.presentation.TextCapType)(recoveredValue97));
      com.spire.presentation.TextParagraphProperties recoveredValue98 = com.spire.presentation.packages.sprrbca.spr_u2326_;
      com.spire.presentation.PortionFormatEx recoveredValue99 = ((com.spire.presentation.TextParagraphProperties)(recoveredValue98)).getDefaultTextRangeProperties();
      ((com.spire.presentation.PortionFormatEx)(recoveredValue99)).setLineSpacing((float)(0.0F));
      java.lang.String[] recoveredValue100 = new java.lang.String[12];
      java.lang.String recoveredValue101 = "application/vnd.ms-office.activeX";
      ((java.lang.Object[])(recoveredValue100))[0] = recoveredValue101;
      java.lang.String recoveredValue102 = "application/vnd.ms-office.vbaProject";
      ((java.lang.Object[])(recoveredValue100))[1] = recoveredValue102;
      java.lang.String recoveredValue103 = "image/jpeg";
      ((java.lang.Object[])(recoveredValue100))[2] = recoveredValue103;
      java.lang.String recoveredValue104 = "image/png";
      ((java.lang.Object[])(recoveredValue100))[3] = recoveredValue104;
      java.lang.String recoveredValue105 = "image/gif";
      ((java.lang.Object[])(recoveredValue100))[4] = recoveredValue105;
      java.lang.String recoveredValue106 = "image/tiff";
      ((java.lang.Object[])(recoveredValue100))[5] = recoveredValue106;
      java.lang.String recoveredValue107 = "C\u0003Q\u000fZEX\u001aP\r";
      java.lang.String recoveredValue108 = com.spire.presentation.packages.sprtkk.spr_u2156__u201C_((java.lang.String)(recoveredValue107));
      ((java.lang.Object[])(recoveredValue100))[6] = recoveredValue108;
      java.lang.String recoveredValue109 = "=S/_$\u0015*L\"";
      java.lang.String recoveredValue110 = com.spire.presentation.packages.sprfke.spr_u2156__u201C_((java.lang.String)(recoveredValue109));
      ((java.lang.Object[])(recoveredValue100))[7] = recoveredValue110;
      java.lang.String recoveredValue111 = "C\u0003Q\u000fZEMGX\u0019\u0018\u001dX\u001c";
      java.lang.String recoveredValue112 = com.spire.presentation.packages.sprtkk.spr_u2156__u201C_((java.lang.String)(recoveredValue111));
      ((java.lang.Object[])(recoveredValue100))[8] = recoveredValue112;
      java.lang.String recoveredValue113 = "=S/_$\u0015>T T$M%";
      java.lang.String recoveredValue114 = com.spire.presentation.packages.sprfke.spr_u2156__u201C_((java.lang.String)(recoveredValue113));
      ((java.lang.Object[])(recoveredValue100))[9] = recoveredValue114;
      java.lang.String recoveredValue115 = "T\u001fQ\u0003ZEMGX\u0019\u0018\u001dX\u000b";
      java.lang.String recoveredValue116 = com.spire.presentation.packages.sprtkk.spr_u2156__u201C_((java.lang.String)(recoveredValue115));
      ((java.lang.Object[])(recoveredValue100))[10] = recoveredValue116;
      java.lang.String recoveredValue117 = "*O/S$\u0015>T T$M%";
      java.lang.String recoveredValue118 = com.spire.presentation.packages.sprfke.spr_u2156__u201C_((java.lang.String)(recoveredValue117));
      ((java.lang.Object[])(recoveredValue100))[11] = recoveredValue118;
      java.lang.String[] recoveredValue119 = recoveredValue100;
      int recoveredValue120 = recoveredValue100.length;
      int recoveredValue121 = recoveredValue120;
      int recoveredValue122 = 0;
      int recoveredValue123 = (int)(recoveredValue122);
      int recoveredValue124 = (int)(0);
      looprecoveredValue125: while (true) {
         if (recoveredValue124 >= recoveredValue121) {
            com.spire.presentation.packages.spralq recoveredValue126 = com.spire.presentation.packages.sprrbca.spr_u253B_;
            java.lang.String recoveredValue127 = "http://schemas.microsoft.com/office/2018/10/relationships/comments";
            java.lang.String recoveredValue128 = "V\u0005X\u0007P\u0004A\u0019";
            java.lang.String recoveredValue129 = com.spire.presentation.packages.sprtkk.spr_u2156__u201C_((java.lang.String)(recoveredValue128));
            java.lang.Object recoveredValue130 = ((com.spire.presentation.packages.spralq)(recoveredValue126)).put((java.lang.Object)(recoveredValue127), (java.lang.Object)(recoveredValue129));
            return;
         } else {
            java.lang.String recoveredValue131 = recoveredValue119[recoveredValue123];
            java.lang.String recoveredValue132 = recoveredValue131;
            com.spire.presentation.packages.spralq recoveredValue133 = com.spire.presentation.packages.sprrbca.spr_u2518_;
            int recoveredValue134 = recoveredValue123 + (1);
            java.lang.Object recoveredValue135 = ((com.spire.presentation.packages.spralq)(recoveredValue133)).put((java.lang.Object)(recoveredValue132), (java.lang.Object)(recoveredValue132));
            int recoveredValue136 = (int)(recoveredValue134);
            int recoveredValue137 = (int)(recoveredValue134);
            recoveredValue123 = recoveredValue136;
            recoveredValue124 = recoveredValue137;
            continue looprecoveredValue125;
         }
      }
   }


   public void spr_u2046__u2155_/* $VF was: spr⁆⅕ */(sprcjz sprcjz) throws Exception {
      this.spr_u2536_ = ImportDataFormat.ODP;
      this.spr_u250B_ = sprcjz;
      this.spr_u2527_ = sprfaca.spr_u201C_;
      if (sprcjz.spr_u224B_.spr_u203C_ != null) {
         this.spr_u2327__u2155_/* $VF was: spr⌧⅕ */().setApplication(sprcjz.spr_u224B_.spr_u203C_.spr_u201D__u253B_/* $VF was: spr”┻ */());
      }

      if (sprcjz.spr_u224B_.spr_u2022_ != null) {
         this.spr_u2327__u2155_/* $VF was: spr⌧⅕ */().spr_u2540__u2026_/* $VF was: spr╀… */(sprcjz.spr_u224B_.spr_u2544__u2590_/* $VF was: spr╄▐ */());
      }

      if (sprcjz.spr_u224B_.spr_uFE3C_ != null) {
         this.spr_u2327__u2155_/* $VF was: spr⌧⅕ */().setAuthor(sprcjz.spr_u224B_.spr_uFE3C_.spr_u201D__u253B_/* $VF was: spr”┻ */());
      }

      if (sprcjz.spr_u224B_.spr_uFEFF__u2014_ != null) {
         this.spr_u2327__u2155_/* $VF was: spr⌧⅕ */().setComments(sprcjz.spr_u224B_.spr_uFEFF__u2014_.spr_u201D__u253B_/* $VF was: spr”┻ */());
      }

      if (sprcjz.spr_u224B_.spr_u2026_ != null) {
         this.spr_u2327__u2155_/* $VF was: spr⌧⅕ */().setKeywords(sprcjz.spr_u224B_.spr_u2026_.spr_u201D__u253B_/* $VF was: spr”┻ */());
      }

      if (sprcjz.spr_u224B_.spr_u2122_ != null) {
         this.spr_u2327__u2155_/* $VF was: spr⌧⅕ */().setLastSavedBy(sprcjz.spr_u224B_.spr_u2122_.spr_u201D__u253B_/* $VF was: spr”┻ */());
      }

      if (sprcjz.spr_u224B_.spr_u2018_ != null) {
         this.spr_u2327__u2155_/* $VF was: spr⌧⅕ */().spr_u3028__u2026_/* $VF was: spr〨… */(sprcjz.spr_u224B_.spr_u2546__u2586_/* $VF was: spr╆▆ */());
      }

      if (sprcjz.spr_u224B_.spr_u2020_ != null) {
         this.spr_u2327__u2155_/* $VF was: spr⌧⅕ */().spr_u258E__u2026_/* $VF was: spr▎… */(sprcjz.spr_u224B_.spr_u2550__u2593_/* $VF was: spr═▓ */());
      }

      sprcjz sprcjzx;
      label105: {
         label104:
         if (sprcjz.spr_u224B_.spr_u2046_ != null) {
            try {
               this.spr_u2327__u2155_/* $VF was: spr⌧⅕ */().setRevisionNumber(Integer.parseInt(sprcjz.spr_u224B_.spr_u2046_.spr_u201D__u253B_/* $VF was: spr”┻ */()));
            } catch (sprcqq sprcqq) {
               spraqaa.spr_u232C__u25A4_/* $VF was: spr⌬▤ */(sprcqq);
               break label104;
            }

            sprcjzx = sprcjz;
            break label105;
         }

         sprcjzx = sprcjz;
      }

      if (sprcjzx.spr_u224B_.spr_u2013_ != null) {
         this.spr_u2327__u2155_/* $VF was: spr⌧⅕ */().setSubject(sprcjz.spr_u224B_.spr_u2013_.spr_u201D__u253B_/* $VF was: spr”┻ */());
      }

      if (sprcjz.spr_u224B_.spr_uFE3B_ != null) {
         this.spr_u2327__u2155_/* $VF was: spr⌧⅕ */().setTitle(sprcjz.spr_u224B_.spr_uFE3B_.spr_u201D__u253B_/* $VF was: spr”┻ */());
      }

      if (sprcjz.spr_u224B_.spr_u00A9_ != null) {
         this.spr_u2327__u2155_/* $VF was: spr⌧⅕ */().spr_u2031__u2026_/* $VF was: spr‱… */(sprcjz.spr_u224B_.spr_u203B__u2594_/* $VF was: spr※▔ */());
      }

      this.spr_u2505_.spr_u232B__u2509_/* $VF was: spr⌫┉ */(new sprphja(sprcjz.spr_u203C_.spr_u2539__u2589_/* $VF was: spr┹▉ */()[0], sprcjz.spr_u203C_.spr_u2539__u2589_/* $VF was: spr┹▉ */()[1]));
      this.spr_u2505_.setOrientation(sprcjz.spr_u203C_.spr_u2539__u2589_/* $VF was: spr┹▉ */()[2] == 0.0F ? SlideOrienation.LANDSCAPE : SlideOrienation.PORTRAIT);
      Iterator a;
      Iterator iterator1 = a = sprcjz.spr_u201D_.iterator();

      while (iterator1.hasNext()) {
         sprvmz ax = (sprvmz)a.next();
         iterator1 = a;
         this.spr_u258A__uFEFF__u2014_.spr_u2102__u3020_/* $VF was: sprℂ〠 */(new sprvmz(ax.spr_u2020_, sprcjz));
      }

      int i;
      if (sprcjz.spr_u203C_.spr_u2327__u2593_/* $VF was: spr⌧▓ */().length > 1) {
         for (int i1 = i = 1; i1 < sprcjz.spr_u203C_.spr_u2327__u2593_/* $VF was: spr⌧▓ */().length; i1 = i) {
            i++;
            this.spr_u2243_.appendSlide(this.spr_u2243_.get(0));
         }
      }

      int j = 0;
      for (int j1 = 0; j1 < sprcjz.spr_u203C_.spr_u2327__u2593_/* $VF was: spr⌧▓ */().length; j1 = j) {
         spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u2243_.get(j), sprwmca.class).spr_uFE3C__u2156_/* $VF was: spr︼⅖ */(sprcjz.spr_u203C_.spr_u2327__u2593_/* $VF was: spr⌧▓ */()[j++], sprcjz);
      }

      int k;
      if (sprcjz.spr_u2020_.spr_u258D__u250D_/* $VF was: spr▍┍ */().length > 1) {
         for (int k1 = k = 1; k1 < sprcjz.spr_u2020_.spr_u258D__u250D_/* $VF was: spr▍┍ */().length; k1 = k) {
            k++;
            this.spr_u00B6_.append(this.spr_u00B6_.get(0));
         }
      }

      int l = 0;
      for (int l1 = 0; l1 < sprcjz.spr_u2020_.spr_u258D__u250D_/* $VF was: spr▍┍ */().length; l1 = l) {
         spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u00B6_.get(l), sprnwba.class).spr_u2122__u2153_/* $VF was: spr™⅓ */(sprcjz.spr_u2020_.spr_u258D__u250D_/* $VF was: spr▍┍ */()[l++], sprcjz);
      }
   }

   public sprkmca spr_u250A__u2155_/* $VF was: spr┊⅕ */() {
      return this.spr_u2512_ == null ? null : this.spr_u2512_.spr_u2524__u2157_/* $VF was: spr┤⅗ */();
   }

   public sprnwba spr_u2243__u322E__u20DE_/* $VF was: spr≃㈮⃞ */(long i) {
      int a;
      for (int k = a = 0; k < this.spr_u250A__u3181_/* $VF was: spr┊ㆁ */().getCount(); k = ++a) {
         if (this.spr_u250A__u3181_/* $VF was: spr┊ㆁ */().get(a).getSlideID() == i) {
            return spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u250A__u3181_/* $VF was: spr┊ㆁ */().get(a), sprnwba.class);
         }
      }

      return null;
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      public sprrbca(java.lang.String arg0, com.spire.presentation.packages.sprafba arg1) throws java.lang.Exception {
      this((com.spire.presentation.packages.sprafba)(arg1), (int)(1));
      com.spire.presentation.packages.sprgfja recoveredValue1 = new com.spire.presentation.packages.sprgfja((java.lang.String)(arg0), (int)(3), (int)(1), (int)(1));
      com.spire.presentation.packages.sprgfja recoveredValue2 = recoveredValue1;
      this.spr_u257D_ = recoveredValue1;
      java.lang.String recoveredValue3 = "fe";
      java.lang.String recoveredValue4 = com.spire.presentation.packages.sprfke.spr_u2156__u201C_((java.lang.String)(recoveredValue3));
      java.lang.String[] recoveredValue5 = ((java.lang.String)(arg0)).split((java.lang.String)(recoveredValue4));
      java.lang.String[] recoveredValue6 = recoveredValue5;
      int recoveredValue7 = recoveredValue5.length;
      joinrecoveredValue8: {
if (recoveredValue7 <= 1) {
         
         break joinrecoveredValue8;
      } else {
         int recoveredValue10 = recoveredValue6.length;
         int recoveredValue11 = (recoveredValue10 - 1);
         java.lang.String recoveredValue12 = recoveredValue6[recoveredValue11];
         ((com.spire.presentation.packages.sprrbca)(this)).spr_u00AE__u2593_((java.lang.String)(recoveredValue12));
         
         break joinrecoveredValue8;
      }
      }
      tryExitrecoveredValue14: {
try {
         tryExitrecoveredValue15: {
   try {
            this.spr_u00A7__u2155_((com.spire.presentation.packages.spreen)(recoveredValue2));
            
            break tryExitrecoveredValue15;
         } catch (com.spire.presentation.packages.sprpjba recoveredValue17) {
            com.spire.presentation.DocumentReadException recoveredValue21 = new com.spire.presentation.DocumentReadException((java.lang.String)((com.spire.presentation.packages.sprtkk.spr_u2156__u201C_((java.lang.String)((".T\u001eTJG\u000fT\u000e\\\u0004RJT\bZ\u0018A\u000fQD"))))), (java.lang.Exception)(recoveredValue17));
            throw recoveredValue21;
         } catch (java.lang.Exception recoveredValue22) {
            throw recoveredValue22;
         }
         }
         
         break tryExitrecoveredValue14;
      } catch (java.lang.Throwable recoveredValue24) {
         if (recoveredValue2 == null) {
            throw recoveredValue24;
         } else {
            ((com.spire.presentation.packages.spreen)(recoveredValue2)).spr_u222C__uFEFF__u2014_();
            throw recoveredValue24;
         }
      }
      }
      if (!(recoveredValue2 == null)) {
         ((com.spire.presentation.packages.spreen)(recoveredValue2)).spr_u222C__uFEFF__u2014_();
         return;
      }
      return;
   }


   public void spr_u2592__u2154_/* $VF was: spr▒⅔ */(boolean i) {
      if (this.spr_u2516_ != i) {
         this.spr_u2546__u253F_/* $VF was: spr╆┿ */();
      }

      this.spr_u2516_ = (boolean)i;
   }

   public static void spr_u224B__u2155_/* $VF was: spr≋⅕ */(sprqwq sprqwq, sprpcz sprpcz, String s) {
      Iterator iterator = sprqwq.iterator();

      while (iterator.hasNext()) {
         sprkgr a;
         if ((a = (sprkgr)iterator.next()) instanceof sprqwq) {
            spr_u224B__u2155_/* $VF was: spr≋⅕ */((sprqwq)a, sprpcz, s);
         }
      }

      iterator = sprqwq.spr_u2042_/* $VF was: spr⁂ */().iterator();

      while (iterator.hasNext()) {
         spredz a;
         sprsuga sprsuga;
         if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */((sprsuga = (sprsuga)iterator.next()).spr_u25A0__u250E_/* $VF was: spr■┎ */(), s)
            && sprsuga.spr_u2540_/* $VF was: spr╀ */().length() > 0
            && (a = sprpcz.spr_u251A_/* $VF was: spr┚ */(sprsuga.spr_u2540_/* $VF was: spr╀ */())) != null) {
            a.spr_u2588__u2590_/* $VF was: spr█▐ */(true);
         }
      }
   }

   public sprgpx spr_u246B__u2155_/* $VF was: spr⑫⅕ */() {
      return this.spr_u2504__uFEFF__u2014_;
   }

   public sprvnca spr_u2327__u2155_/* $VF was: spr⌧⅕ */() {
      return this.spr_u2521_;
   }

      public void spr_u2158__u2154_(com.spire.presentation.packages.sprcfba arg0) throws java.lang.Exception {
      com.spire.presentation.packages.sprqkz recoveredValue1 = new com.spire.presentation.packages.sprqkz();
      ((com.spire.presentation.packages.sprrbca)(this)).spr_u2595__uFEFF__u2014_ = recoveredValue1;
      com.spire.presentation.ImportDataFormat recoveredValue2 = com.spire.presentation.ImportDataFormat.PPT;
      ((com.spire.presentation.packages.sprrbca)(this)).spr_u2536_ = recoveredValue2;
      com.spire.presentation.packages.sprtxba recoveredValue4 = new com.spire.presentation.packages.sprtxba();
      ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_ = recoveredValue4;
      com.spire.presentation.TextStyle recoveredValue6 = new com.spire.presentation.TextStyle((com.spire.presentation.ISlideComponent)(null));
      ((com.spire.presentation.packages.sprrbca)(this)).spr_u2509_ = recoveredValue6;
      com.spire.presentation.packages.sprvfba recoveredValue7 = ((com.spire.presentation.packages.sprcfba)(arg0)).spr_u2510__u322F__u20E0_();
      com.spire.presentation.packages.sprwvn recoveredValue8 = ((com.spire.presentation.packages.sprvfba)(recoveredValue7)).spr_u21C7__u2018_();
      com.spire.presentation.packages.sprtca recoveredValue9 = ((com.spire.presentation.packages.sprwvn)(recoveredValue8)).iterator();
      com.spire.presentation.packages.sprtca recoveredValue10 = recoveredValue9;
      int recoveredValue11 = 0;
      int recoveredValue12 = 0;
      int recoveredValue13 = 0;
      int recoveredValue14 = (int)(recoveredValue11);
      int recoveredValue15 = (int)(recoveredValue13);
      looprecoveredValue16: while (true) {
         int recoveredValue17 = (int)(recoveredValue14);
         int recoveredValue18 = (int)(recoveredValue12);
         int recoveredValue19 = (int)(recoveredValue15);
         com.spire.presentation.packages.sprtca recoveredValue20 = (com.spire.presentation.packages.sprtca)(recoveredValue10);
         looprecoveredValue21: while (true) {
            boolean recoveredValue22 = ((com.spire.presentation.packages.sprtca)(recoveredValue20)).hasNext();
            if ((recoveredValue22 ? 1 : 0) == 0) {
               if (!(recoveredValue17 == 0)) {
                  if (!(recoveredValue18 == 0)) {
                     com.spire.presentation.packages.sprmqaa recoveredValue26 = new com.spire.presentation.packages.sprmqaa((java.lang.String)((com.spire.presentation.packages.sprfke.spr_u2156__u201C_((java.lang.String)(("~>['\u001a\u0006S(H$I$\\?\u001a\u001bU<_9j$S%Nk\u0003|\u0017y\n{\bk[%^k\u0003~\u001a;H.I.T?[?S$Tk\\$H&[?\u001a\"IkT$NkI>J;U9N.^e"))))));
                     throw recoveredValue26;
                  }
                  com.spire.presentation.packages.sprmqaa recoveredValue30 = new com.spire.presentation.packages.sprmqaa((java.lang.String)((com.spire.presentation.packages.sprtkk.spr_u2156__u201C_((java.lang.String)(("'\\\tG\u0005F\u0005S\u001e\u0015:Z\u001dP\u0018e\u0005\\\u0004AJ\f_\u0015\u001aG\u000fF\u000f[\u001eT\u001e\\\u0005[JS\u0005G\u0007T\u001e\u0015\u0003FJ[\u0005AJF\u001fE\u001aZ\u0018A\u000fQD"))))));
                  throw recoveredValue30;
               }
               if (!(recoveredValue19 == 0)) {
                  com.spire.presentation.packages.sprmqaa recoveredValue34 = new com.spire.presentation.packages.sprmqaa((java.lang.String)((com.spire.presentation.packages.sprfke.spr_u2156__u201C_((java.lang.String)(("\u007f%Y9C;N.^kJ9_8_%N*N\"U%Ik[9_kT$NkI>J;U9N.^e"))))));
                  throw recoveredValue34;
               }
               tryExitrecoveredValue35: {
         try {
                  com.spire.presentation.packages.sprpdja recoveredValue42 = new com.spire.presentation.packages.sprpdja((byte[])((((com.spire.presentation.packages.sprsaba)(((com.spire.presentation.packages.sprsaba)((java.lang.Object)((((com.spire.presentation.packages.sprvfba)((((com.spire.presentation.packages.sprcfba)(arg0)).spr_u2510__u322F__u20E0_()))).spr_u232E__u2504_((java.lang.String)(("\u0005SummaryInformation"))))))))).spr_u2534__u00AE_())));
                  com.spire.presentation.packages.sprpdja recoveredValue43 = recoveredValue42;
                  com.spire.presentation.packages.sprtxba recoveredValue44 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
                  com.spire.presentation.packages.sprtpaa recoveredValue46 = new com.spire.presentation.packages.sprtpaa((com.spire.presentation.packages.spreen)(recoveredValue43));
                  ((com.spire.presentation.packages.sprtxba)(recoveredValue44)).spr_u00A9_ = recoveredValue46;
                  ((com.spire.presentation.packages.spreen)(recoveredValue42)).spr_u222C__uFEFF__u2014_();
                  
                  break tryExitrecoveredValue35;
               } catch (com.spire.presentation.packages.sprcqq recoveredValue48) {
                  com.spire.presentation.packages.spraqaa.spr_u232C__u25A4_((java.lang.Exception)(recoveredValue48));
                  com.spire.presentation.packages.sprtxba recoveredValue49 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
                  com.spire.presentation.packages.sprtpaa recoveredValue55 = new com.spire.presentation.packages.sprtpaa((com.spire.presentation.packages.spreen)((new com.spire.presentation.packages.sprpdja((byte[])((com.spire.presentation.packages.sprtpaa.spr_u2545__u25A5_((com.spire.presentation.packages.sprlzia)((com.spire.presentation.packages.sprtpaa.spr_u201D_)))))))));
                  ((com.spire.presentation.packages.sprtxba)(recoveredValue49)).spr_u00A9_ = recoveredValue55;
                  com.spire.presentation.packages.sprtxba recoveredValue56 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
                  com.spire.presentation.packages.sprtpaa recoveredValue57 = ((com.spire.presentation.packages.sprtxba)(recoveredValue56)).spr_u00A9_;
                  byte[] recoveredValue58 = ((com.spire.presentation.packages.sprtpaa)(recoveredValue57)).spr_u244A__u2122_();
                  byte[] recoveredValue59 = recoveredValue58;
                  com.spire.presentation.packages.sprsaba recoveredValue62 = new com.spire.presentation.packages.sprsaba((java.lang.String)(("\u0005SummaryInformation")));
                  com.spire.presentation.packages.sprsaba recoveredValue63 = recoveredValue62;
                  boolean recoveredValue64 = ((com.spire.presentation.packages.sprsaba)(recoveredValue62)).spr_u2476__u322C__u20DD_((byte[])(recoveredValue59));
                  com.spire.presentation.packages.sprvfba recoveredValue65 = ((com.spire.presentation.packages.sprcfba)(arg0)).spr_u2510__u322F__u20E0_();
                  boolean recoveredValue66 = ((com.spire.presentation.packages.sprvfba)(recoveredValue65)).spr_u2515__u322C__u20DD_((com.spire.presentation.packages.sprrzaa)(recoveredValue63));
                  
                  break tryExitrecoveredValue35;
               } catch (java.lang.Exception recoveredValue68) {
                  ((java.lang.Exception)(recoveredValue68)).printStackTrace();
                  
                  break tryExitrecoveredValue35;
               }
               }
               tryExitrecoveredValue70: {
         try {
                  com.spire.presentation.packages.sprpdja recoveredValue77 = new com.spire.presentation.packages.sprpdja((byte[])((((com.spire.presentation.packages.sprsaba)(((com.spire.presentation.packages.sprsaba)((java.lang.Object)((((com.spire.presentation.packages.sprvfba)((((com.spire.presentation.packages.sprcfba)(arg0)).spr_u2510__u322F__u20E0_()))).spr_u232E__u2504_((java.lang.String)(("\u0005DocumentSummaryInformation"))))))))).spr_u2534__u00AE_())));
                  com.spire.presentation.packages.sprpdja recoveredValue78 = recoveredValue77;
                  com.spire.presentation.packages.sprtxba recoveredValue79 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
                  com.spire.presentation.packages.sprtpaa recoveredValue81 = new com.spire.presentation.packages.sprtpaa((com.spire.presentation.packages.spreen)(recoveredValue78));
                  ((com.spire.presentation.packages.sprtxba)(recoveredValue79)).spr_u2018_ = recoveredValue81;
                  ((com.spire.presentation.packages.spreen)(recoveredValue77)).spr_u222C__uFEFF__u2014_();
                  
                  break tryExitrecoveredValue70;
               } catch (com.spire.presentation.packages.sprcqq recoveredValue83) {
                  com.spire.presentation.packages.spraqaa.spr_u232C__u25A4_((java.lang.Exception)(recoveredValue83));
                  com.spire.presentation.packages.sprtxba recoveredValue84 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
                  com.spire.presentation.packages.sprtpaa recoveredValue90 = new com.spire.presentation.packages.sprtpaa((com.spire.presentation.packages.spreen)((new com.spire.presentation.packages.sprpdja((byte[])((com.spire.presentation.packages.sprtpaa.spr_u2545__u25A5_((com.spire.presentation.packages.sprlzia)((com.spire.presentation.packages.sprtpaa.spr_u00B6_)))))))));
                  ((com.spire.presentation.packages.sprtxba)(recoveredValue84)).spr_u2018_ = recoveredValue90;
                  com.spire.presentation.packages.sprtxba recoveredValue91 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
                  com.spire.presentation.packages.sprtpaa recoveredValue92 = ((com.spire.presentation.packages.sprtxba)(recoveredValue91)).spr_u2018_;
                  byte[] recoveredValue93 = ((com.spire.presentation.packages.sprtpaa)(recoveredValue92)).spr_u244A__u2122_();
                  byte[] recoveredValue94 = recoveredValue93;
                  com.spire.presentation.packages.sprsaba recoveredValue97 = new com.spire.presentation.packages.sprsaba((java.lang.String)(("\u0005DocumentSummaryInformation")));
                  com.spire.presentation.packages.sprsaba recoveredValue98 = recoveredValue97;
                  boolean recoveredValue99 = ((com.spire.presentation.packages.sprsaba)(recoveredValue97)).spr_u2476__u322C__u20DD_((byte[])(recoveredValue94));
                  com.spire.presentation.packages.sprvfba recoveredValue100 = ((com.spire.presentation.packages.sprcfba)(arg0)).spr_u2510__u322F__u20E0_();
                  boolean recoveredValue101 = ((com.spire.presentation.packages.sprvfba)(recoveredValue100)).spr_u2515__u322C__u20DD_((com.spire.presentation.packages.sprrzaa)(recoveredValue98));
                  
                  break tryExitrecoveredValue70;
               } catch (java.lang.Exception recoveredValue103) {
                  ((java.lang.Exception)(recoveredValue103)).printStackTrace();
                  
                  break tryExitrecoveredValue70;
               }
               }
               com.spire.presentation.packages.sprvfba recoveredValue105 = ((com.spire.presentation.packages.sprcfba)(arg0)).spr_u2510__u322F__u20E0_();
               java.lang.String recoveredValue106 = "j\u0012X\u0006F\u0003R\u0004T\u001e@\u0018P\u0019";
               java.lang.String recoveredValue107 = com.spire.presentation.packages.sprtkk.spr_u2156__u201C_((java.lang.String)(recoveredValue106));
               com.spire.presentation.packages.sprrzaa recoveredValue108 = ((com.spire.presentation.packages.sprvfba)(recoveredValue105)).spr_u232E__u2504_((java.lang.String)(recoveredValue107));
               joinrecoveredValue109: {
         if (recoveredValue108 != null) {
                  com.spire.presentation.packages.sprafba recoveredValue110 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u252B__u25A0_();
                  com.spire.presentation.packages.sprmia recoveredValue111 = ((com.spire.presentation.packages.sprafba)(recoveredValue110)).spr_u2519__u25A1_();
                  joinrecoveredValue112: {
            if (recoveredValue111 == null) {
                     
                     break joinrecoveredValue112;
                  } else {
                     com.spire.presentation.packages.sprafba recoveredValue114 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u252B__u25A0_();
                     com.spire.presentation.packages.sprmia recoveredValue115 = ((com.spire.presentation.packages.sprafba)(recoveredValue114)).spr_u2519__u25A1_();
                     com.spire.presentation.packages.sprmsaa recoveredValue117 = new com.spire.presentation.packages.sprmsaa();
                     com.spire.presentation.packages.sprrbca.spr_u2156__u2153_((com.spire.presentation.packages.sprmia)(recoveredValue115), (com.spire.presentation.packages.sprypaa)(recoveredValue117));
                     
                     break joinrecoveredValue112;
                  }
                  }
                  com.spire.presentation.packages.sprvfba recoveredValue119 = ((com.spire.presentation.packages.sprcfba)(arg0)).spr_u2510__u322F__u20E0_();
                  java.lang.String recoveredValue120 = "j\u0012X\u0006F\u0003R\u0004T\u001e@\u0018P\u0019";
                  java.lang.String recoveredValue121 = com.spire.presentation.packages.sprtkk.spr_u2156__u201C_((java.lang.String)(recoveredValue120));
                  com.spire.presentation.packages.sprrzaa recoveredValue122 = ((com.spire.presentation.packages.sprvfba)(recoveredValue119)).spr_u232E__u2504_((java.lang.String)(recoveredValue121));
                  com.spire.presentation.packages.sprrzaa recoveredValue123 = recoveredValue122;
                  joinrecoveredValue124: {
            if (recoveredValue122 == null) {
                     
                     break joinrecoveredValue124;
                  } else {
                     com.spire.presentation.packages.sprtxba recoveredValue126 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
                     ((com.spire.presentation.packages.sprtxba)(recoveredValue126)).spr_u203B_ = recoveredValue123;
                     com.spire.presentation.packages.sprvfba recoveredValue127 = ((com.spire.presentation.packages.sprcfba)(arg0)).spr_u2510__u322F__u20E0_();
                     boolean recoveredValue128 = ((com.spire.presentation.packages.sprvfba)(recoveredValue127)).spr_u21A1__u322C__u20DD_((com.spire.presentation.packages.sprrzaa)(recoveredValue123));
                     
                     break joinrecoveredValue124;
                  }
                  }
                  com.spire.presentation.packages.sprvfba recoveredValue130 = ((com.spire.presentation.packages.sprcfba)(arg0)).spr_u2510__u322F__u20E0_();
                  java.lang.String recoveredValue131 = "\u0014I\"]%[?O9_8";
                  java.lang.String recoveredValue132 = com.spire.presentation.packages.sprfke.spr_u2156__u201C_((java.lang.String)(recoveredValue131));
                  com.spire.presentation.packages.sprrzaa recoveredValue133 = ((com.spire.presentation.packages.sprvfba)(recoveredValue130)).spr_u232E__u2504_((java.lang.String)(recoveredValue132));
                  com.spire.presentation.packages.sprrzaa recoveredValue134 = recoveredValue133;
                  if (recoveredValue133 == null) {
                     
                     break joinrecoveredValue109;
                  } else {
                     com.spire.presentation.packages.sprtxba recoveredValue136 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
                     ((com.spire.presentation.packages.sprtxba)(recoveredValue136)).spr_u2046_ = recoveredValue134;
                     com.spire.presentation.packages.sprvfba recoveredValue137 = ((com.spire.presentation.packages.sprcfba)(arg0)).spr_u2510__u322F__u20E0_();
                     boolean recoveredValue138 = ((com.spire.presentation.packages.sprvfba)(recoveredValue137)).spr_u21A1__u322C__u20DD_((com.spire.presentation.packages.sprrzaa)(recoveredValue134));
                     
                     break joinrecoveredValue109;
                  }
               } else {
                  com.spire.presentation.packages.sprvfba recoveredValue140 = ((com.spire.presentation.packages.sprcfba)(arg0)).spr_u2510__u322F__u20E0_();
                  java.lang.String recoveredValue141 = "\u0014I\"]%[?O9_8";
                  java.lang.String recoveredValue142 = com.spire.presentation.packages.sprfke.spr_u2156__u201C_((java.lang.String)(recoveredValue141));
                  com.spire.presentation.packages.sprrzaa recoveredValue143 = ((com.spire.presentation.packages.sprvfba)(recoveredValue140)).spr_u232E__u2504_((java.lang.String)(recoveredValue142));
                  if (recoveredValue143 == null) {
                     
                     break joinrecoveredValue109;
                  } else {
                     com.spire.presentation.packages.sprafba recoveredValue145 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u252B__u25A0_();
                     com.spire.presentation.packages.sprmia recoveredValue146 = ((com.spire.presentation.packages.sprafba)(recoveredValue145)).spr_u2519__u25A1_();
                     joinrecoveredValue147: {
               if (recoveredValue146 == null) {
                        
                        break joinrecoveredValue147;
                     } else {
                        com.spire.presentation.packages.sprafba recoveredValue149 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u252B__u25A0_();
                        com.spire.presentation.packages.sprmia recoveredValue150 = ((com.spire.presentation.packages.sprafba)(recoveredValue149)).spr_u2519__u25A1_();
                        com.spire.presentation.packages.sprmsaa recoveredValue152 = new com.spire.presentation.packages.sprmsaa();
                        com.spire.presentation.packages.sprrbca.spr_u2156__u2153_((com.spire.presentation.packages.sprmia)(recoveredValue150), (com.spire.presentation.packages.sprypaa)(recoveredValue152));
                        
                        break joinrecoveredValue147;
                     }
                     }
                     com.spire.presentation.packages.sprvfba recoveredValue154 = ((com.spire.presentation.packages.sprcfba)(arg0)).spr_u2510__u322F__u20E0_();
                     java.lang.String recoveredValue155 = "j\u0012X\u0006F\u0003R\u0004T\u001e@\u0018P\u0019";
                     java.lang.String recoveredValue156 = com.spire.presentation.packages.sprtkk.spr_u2156__u201C_((java.lang.String)(recoveredValue155));
                     com.spire.presentation.packages.sprrzaa recoveredValue157 = ((com.spire.presentation.packages.sprvfba)(recoveredValue154)).spr_u232E__u2504_((java.lang.String)(recoveredValue156));
                     com.spire.presentation.packages.sprrzaa recoveredValue158 = recoveredValue157;
                     joinrecoveredValue159: {
               if (recoveredValue157 == null) {
                        
                        break joinrecoveredValue159;
                     } else {
                        com.spire.presentation.packages.sprtxba recoveredValue161 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
                        ((com.spire.presentation.packages.sprtxba)(recoveredValue161)).spr_u203B_ = recoveredValue158;
                        com.spire.presentation.packages.sprvfba recoveredValue162 = ((com.spire.presentation.packages.sprcfba)(arg0)).spr_u2510__u322F__u20E0_();
                        boolean recoveredValue163 = ((com.spire.presentation.packages.sprvfba)(recoveredValue162)).spr_u21A1__u322C__u20DD_((com.spire.presentation.packages.sprrzaa)(recoveredValue158));
                        
                        break joinrecoveredValue159;
                     }
                     }
                     com.spire.presentation.packages.sprvfba recoveredValue165 = ((com.spire.presentation.packages.sprcfba)(arg0)).spr_u2510__u322F__u20E0_();
                     java.lang.String recoveredValue166 = "\u0014I\"]%[?O9_8";
                     java.lang.String recoveredValue167 = com.spire.presentation.packages.sprfke.spr_u2156__u201C_((java.lang.String)(recoveredValue166));
                     com.spire.presentation.packages.sprrzaa recoveredValue168 = ((com.spire.presentation.packages.sprvfba)(recoveredValue165)).spr_u232E__u2504_((java.lang.String)(recoveredValue167));
                     com.spire.presentation.packages.sprrzaa recoveredValue169 = recoveredValue168;
                     if (recoveredValue168 == null) {
                        
                        break joinrecoveredValue109;
                     } else {
                        com.spire.presentation.packages.sprtxba recoveredValue171 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
                        ((com.spire.presentation.packages.sprtxba)(recoveredValue171)).spr_u2046_ = recoveredValue169;
                        com.spire.presentation.packages.sprvfba recoveredValue172 = ((com.spire.presentation.packages.sprcfba)(arg0)).spr_u2510__u322F__u20E0_();
                        boolean recoveredValue173 = ((com.spire.presentation.packages.sprvfba)(recoveredValue172)).spr_u21A1__u322C__u20DD_((com.spire.presentation.packages.sprrzaa)(recoveredValue169));
                        
                        break joinrecoveredValue109;
                     }
                  }
               }
               }
               com.spire.presentation.packages.sprtxba recoveredValue175 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
               com.spire.presentation.packages.sprajba recoveredValue181 = new com.spire.presentation.packages.sprajba((com.spire.presentation.packages.sprtpaa)((((com.spire.presentation.packages.sprtxba)((((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_))).spr_u2018_)), (com.spire.presentation.packages.sprtpaa)((((com.spire.presentation.packages.sprtxba)((((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_))).spr_u00A9_)));
               ((com.spire.presentation.packages.sprtxba)(recoveredValue175)).spr_u00B6_ = recoveredValue181;
               com.spire.presentation.packages.sprtxba recoveredValue182 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
               com.spire.presentation.packages.sprajba recoveredValue183 = ((com.spire.presentation.packages.sprtxba)(recoveredValue182)).spr_u00B6_;
               com.spire.presentation.packages.sprajba recoveredValue184 = recoveredValue183;
               com.spire.presentation.packages.sprvnca recoveredValue186 = new com.spire.presentation.packages.sprvnca();
               ((com.spire.presentation.packages.sprrbca)(this)).spr_u2521_ = recoveredValue186;
               com.spire.presentation.packages.sprvnca recoveredValue187 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u2521_;
               java.lang.String recoveredValue188 = ((com.spire.presentation.packages.sprajba)(recoveredValue184)).spr_u2555__u2509_();
               ((com.spire.presentation.packages.sprvnca)(recoveredValue187)).setAuthor((java.lang.String)(recoveredValue188));
               com.spire.presentation.packages.sprvnca recoveredValue189 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u2521_;
               java.lang.String recoveredValue190 = ((com.spire.presentation.packages.sprajba)(recoveredValue184)).spr_u2539__u2508_();
               ((com.spire.presentation.packages.sprvnca)(recoveredValue189)).setCategory((java.lang.String)(recoveredValue190));
               com.spire.presentation.packages.sprvnca recoveredValue191 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u2521_;
               java.lang.String recoveredValue192 = ((com.spire.presentation.packages.sprajba)(recoveredValue184)).spr_u2122__u2018_();
               ((com.spire.presentation.packages.sprvnca)(recoveredValue191)).setComments((java.lang.String)(recoveredValue192));
               com.spire.presentation.packages.sprvnca recoveredValue193 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u2521_;
               java.lang.String recoveredValue194 = ((com.spire.presentation.packages.sprajba)(recoveredValue184)).spr_u2046__u250E_();
               ((com.spire.presentation.packages.sprvnca)(recoveredValue193)).setCompany((java.lang.String)(recoveredValue194));
               com.spire.presentation.packages.sprvnca recoveredValue195 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u2521_;
               com.spire.presentation.packages.sprgtja recoveredValue196 = ((com.spire.presentation.packages.sprajba)(recoveredValue184)).spr_u252A__u322F__u20E0_();
               ((com.spire.presentation.packages.sprvnca)(recoveredValue195)).spr_u2540__u2026_((com.spire.presentation.packages.sprgtja)(recoveredValue196));
               com.spire.presentation.packages.sprvnca recoveredValue197 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u2521_;
               java.lang.String recoveredValue198 = ((com.spire.presentation.packages.sprajba)(recoveredValue184)).spr_u21AE__u2508_();
               ((com.spire.presentation.packages.sprvnca)(recoveredValue197)).setKeywords((java.lang.String)(recoveredValue198));
               com.spire.presentation.packages.sprvnca recoveredValue199 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u2521_;
               com.spire.presentation.packages.sprgtja recoveredValue200 = ((com.spire.presentation.packages.sprajba)(recoveredValue184)).spr_u2514__u2507_();
               ((com.spire.presentation.packages.sprvnca)(recoveredValue199)).spr_u258E__u2026_((com.spire.presentation.packages.sprgtja)(recoveredValue200));
               com.spire.presentation.packages.sprvnca recoveredValue201 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u2521_;
               java.lang.String recoveredValue202 = ((com.spire.presentation.packages.sprajba)(recoveredValue184)).spr_u257B__u322D__u20DF_();
               ((com.spire.presentation.packages.sprvnca)(recoveredValue201)).setLastSavedBy((java.lang.String)(recoveredValue202));
               com.spire.presentation.packages.sprvnca recoveredValue203 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u2521_;
               com.spire.presentation.packages.sprgtja recoveredValue204 = ((com.spire.presentation.packages.sprajba)(recoveredValue184)).spr_u2543__u322D__u20DF_();
               ((com.spire.presentation.packages.sprvnca)(recoveredValue203)).spr_u3028__u2026_((com.spire.presentation.packages.sprgtja)(recoveredValue204));
               com.spire.presentation.packages.sprvnca recoveredValue205 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u2521_;
               java.lang.String recoveredValue206 = ((com.spire.presentation.packages.sprajba)(recoveredValue184)).spr_u222B__u2583_();
               ((com.spire.presentation.packages.sprvnca)(recoveredValue205)).setManager((java.lang.String)(recoveredValue206));
               com.spire.presentation.packages.sprvnca recoveredValue207 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u2521_;
               java.lang.String recoveredValue208 = ((com.spire.presentation.packages.sprajba)(recoveredValue184)).spr_u2046__u322F__u20E0_();
               ((com.spire.presentation.packages.sprvnca)(recoveredValue207)).setApplication((java.lang.String)(recoveredValue208));
               com.spire.presentation.packages.sprvnca recoveredValue209 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u2521_;
               int recoveredValue210 = ((com.spire.presentation.packages.sprajba)(recoveredValue184)).spr_u258B__u322E__u20DE_();
               ((com.spire.presentation.packages.sprvnca)(recoveredValue209)).setRevisionNumber((int)(recoveredValue210));
               com.spire.presentation.packages.sprvnca recoveredValue211 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u2521_;
               java.lang.String recoveredValue212 = ((com.spire.presentation.packages.sprajba)(recoveredValue184)).spr_u2019__u203B_();
               ((com.spire.presentation.packages.sprvnca)(recoveredValue211)).setSubject((java.lang.String)(recoveredValue212));
               com.spire.presentation.packages.sprvnca recoveredValue213 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u2521_;
               java.lang.String recoveredValue214 = ((com.spire.presentation.packages.sprajba)(recoveredValue184)).spr_u253C__u2512_();
               ((com.spire.presentation.packages.sprvnca)(recoveredValue213)).setTemplate((java.lang.String)(recoveredValue214));
               com.spire.presentation.packages.sprvnca recoveredValue215 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u2521_;
               java.lang.String recoveredValue216 = ((com.spire.presentation.packages.sprajba)(recoveredValue184)).spr_u2156__u00B6_();
               ((com.spire.presentation.packages.sprvnca)(recoveredValue215)).setTitle((java.lang.String)(recoveredValue216));
               com.spire.presentation.packages.sprvnca recoveredValue217 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u2521_;
               com.spire.presentation.packages.sprfoha recoveredValue218 = ((com.spire.presentation.packages.sprajba)(recoveredValue184)).spr_u25A1__u322D__u20DF_();
               ((com.spire.presentation.packages.sprvnca)(recoveredValue217)).spr_u2031__u2026_((com.spire.presentation.packages.sprfoha)(recoveredValue218));
               com.spire.presentation.packages.sprvnca recoveredValue219 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u2521_;
               java.lang.String recoveredValue220 = ((com.spire.presentation.packages.sprajba)(recoveredValue184)).spr_u2020__u2583_();
               ((com.spire.presentation.packages.sprvnca)(recoveredValue219)).setHyperlinkBase((java.lang.String)(recoveredValue220));
               com.spire.presentation.packages.sprtpaa recoveredValue221 = ((com.spire.presentation.packages.sprajba)(recoveredValue184)).spr_u2031_;
               joinrecoveredValue222: {
         if (recoveredValue221 == null) {
                  
                  break joinrecoveredValue222;
               } else {
                  com.spire.presentation.packages.sprtpaa recoveredValue224 = ((com.spire.presentation.packages.sprajba)(recoveredValue184)).spr_u2031_;
                  com.spire.presentation.packages.sprrsaa recoveredValue225 = ((com.spire.presentation.packages.sprtpaa)(recoveredValue224)).spr_u250E__u25A4_();
                  if (recoveredValue225 == null) {
                     
                     break joinrecoveredValue222;
                  } else {
                     com.spire.presentation.packages.sprtpaa recoveredValue227 = ((com.spire.presentation.packages.sprajba)(recoveredValue184)).spr_u2031_;
                     com.spire.presentation.packages.sprrsaa recoveredValue228 = ((com.spire.presentation.packages.sprtpaa)(recoveredValue227)).spr_u250E__u25A4_();
                     com.spire.presentation.packages.sprkoaa recoveredValue229 = ((com.spire.presentation.packages.sprrsaa)(recoveredValue228)).spr_u2526__u252F_();
                     if (recoveredValue229 == null) {
                        
                        break joinrecoveredValue222;
                     } else {
                        com.spire.presentation.packages.sprtpaa recoveredValue231 = ((com.spire.presentation.packages.sprajba)(recoveredValue184)).spr_u2031_;
                        com.spire.presentation.packages.sprrsaa recoveredValue232 = ((com.spire.presentation.packages.sprtpaa)(recoveredValue231)).spr_u250E__u25A4_();
                        com.spire.presentation.packages.sprkoaa recoveredValue233 = ((com.spire.presentation.packages.sprrsaa)(recoveredValue232)).spr_u2526__u252F_();
                        com.spire.presentation.packages.spragp recoveredValue234 = ((com.spire.presentation.packages.sprkoaa)(recoveredValue233)).spr_u2510__u2013_();
                        com.spire.presentation.packages.spryra recoveredValue235 = ((com.spire.presentation.packages.spragp)(recoveredValue234)).spr_u222D__u00AC_();
                        com.spire.presentation.packages.spryra recoveredValue236 = recoveredValue235;
                        com.spire.presentation.packages.sprtpaa recoveredValue237 = ((com.spire.presentation.packages.sprajba)(recoveredValue184)).spr_u2031_;
                        com.spire.presentation.packages.sprrsaa recoveredValue238 = ((com.spire.presentation.packages.sprtpaa)(recoveredValue237)).spr_u250E__u25A4_();
                        com.spire.presentation.packages.spragp recoveredValue239 = ((com.spire.presentation.packages.sprrsaa)(recoveredValue238)).spr_u25A5__u251F_();
                        com.spire.presentation.packages.spragp recoveredValue240 = recoveredValue239;
                        looprecoveredValue241: while (true) {
                           tryExitrecoveredValue242: {
                     try {
                              boolean recoveredValue243 = ((com.spire.presentation.packages.spryra)(recoveredValue236)).hasNext();
                              if ((recoveredValue243 ? 1 : 0) == 0) {
                                 
                                 break tryExitrecoveredValue242;
                              } else {
                                 java.lang.Object recoveredValue245 = ((com.spire.presentation.packages.spryra)(recoveredValue236)).spr_u2447_();
                                 java.lang.String recoveredValue246 = ((java.lang.Object)(recoveredValue245)).toString();
                                 java.lang.String recoveredValue247 = recoveredValue246;
                                 java.lang.Object recoveredValue248 = ((com.spire.presentation.packages.spryra)(recoveredValue236)).spr_u2540_();
                                 java.lang.String recoveredValue249 = ((java.lang.Object)(recoveredValue248)).toString();
                                 java.lang.String recoveredValue250 = recoveredValue249;
                                 com.spire.presentation.packages.sprvz recoveredValue251 = ((com.spire.presentation.packages.spragp)(recoveredValue240)).spr_u2517__u251F_();
                                 int recoveredValue252 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue250));
                                 java.lang.Object recoveredValue253 = ((com.spire.presentation.packages.sprvz)(recoveredValue251)).spr_u232C__u00A9_((int)(recoveredValue252));
                                 com.spire.presentation.packages.sprkla recoveredValue254 = (com.spire.presentation.packages.sprkla)((java.lang.Object)(recoveredValue253));
                                 com.spire.presentation.packages.sprkla recoveredValue255 = recoveredValue254;
                                 boolean recoveredValue256 = ((java.lang.Object)(recoveredValue254) instanceof com.spire.presentation.packages.sprbzaa);
                                 if ((recoveredValue256 ? 1 : 0) == 0) {
                                    continue looprecoveredValue241;
                                 } else {
                                    com.spire.presentation.packages.sprbzaa recoveredValue257 = (com.spire.presentation.packages.sprbzaa)((java.lang.Object)(recoveredValue255));
                                    com.spire.presentation.packages.sprbzaa recoveredValue258 = recoveredValue257;
                                    java.lang.String recoveredValue263 = new java.lang.String((byte[])((((com.spire.presentation.packages.sprbzaa)(recoveredValue258)).spr_u2534__u00AE_())), (java.lang.String)((com.spire.presentation.packages.sprtkk.spr_u2156__u201C_((java.lang.String)(("r(\u0007Y\u0004X"))))));
                                    java.lang.String recoveredValue264 = "f>\n{\n{";
                                    java.lang.String recoveredValue265 = com.spire.presentation.packages.sprfke.spr_u2156__u201C_((java.lang.String)(recoveredValue264));
                                    java.lang.String recoveredValue266 = "";
                                    java.lang.String recoveredValue267 = ((java.lang.String)(recoveredValue263)).replaceAll((java.lang.String)(recoveredValue265), (java.lang.String)(recoveredValue266));
                                    java.lang.String recoveredValue268 = ((java.lang.String)(recoveredValue267)).trim();
                                    java.lang.String recoveredValue269 = recoveredValue268;
                                    com.spire.presentation.packages.sprvnca recoveredValue270 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u2521_;
                                    ((com.spire.presentation.packages.sprvnca)(recoveredValue270)).set((java.lang.String)(recoveredValue247), (java.lang.Object)(recoveredValue269));
                                    continue looprecoveredValue241;
                                 }
                              }
                           } catch (java.lang.Exception recoveredValue271) {
                              
                              break tryExitrecoveredValue242;
                           }
                           }
                           
                           break joinrecoveredValue222;
                        }
                     }
                  }
               }
               }
               com.spire.presentation.packages.sprtxba recoveredValue274 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
               com.spire.presentation.packages.sprscz recoveredValue275 = com.spire.presentation.packages.sprscz.spr_u3020__u258F_((com.spire.presentation.packages.sprcfba)(arg0), (java.lang.Object)(this));
               ((com.spire.presentation.packages.sprtxba)(recoveredValue274)).spr_u2020_ = recoveredValue275;
               com.spire.presentation.packages.sprwvn recoveredValue277 = new com.spire.presentation.packages.sprwvn();
               com.spire.presentation.packages.sprwvn recoveredValue278 = recoveredValue277;
               com.spire.presentation.packages.sprpdja recoveredValue547;
               int recoveredValue548;
               int recoveredValue549;
               int recoveredValue550;
               byte[] recoveredValue551;
               com.spire.presentation.packages.sprsmy recoveredValue552;
               com.spire.presentation.packages.sprtoy recoveredValue553;
               com.spire.presentation.packages.spragp recoveredValue554;
               com.spire.presentation.packages.spragp recoveredValue555;
               com.spire.presentation.packages.spryra recoveredValue556;
               com.spire.presentation.packages.spralq recoveredValue557;
               com.spire.presentation.packages.sprsmy recoveredValue558;
               java.util.Iterator recoveredValue559;
               tryExitrecoveredValue279: {
         try {
                  com.spire.presentation.packages.sprpdja recoveredValue287 = new com.spire.presentation.packages.sprpdja((byte[])((((com.spire.presentation.packages.sprsaba)(((com.spire.presentation.packages.sprsaba)((java.lang.Object)((((com.spire.presentation.packages.sprvfba)((((com.spire.presentation.packages.sprcfba)(arg0)).spr_u2510__u322F__u20E0_()))).spr_u232E__u2504_((java.lang.String)((com.spire.presentation.packages.sprtkk.spr_u2156__u201C_((java.lang.String)((":Z\u001dP\u0018e\u0005\\\u0004AJq\u0005V\u001fX\u000f[\u001e")))))))))))).spr_u2534__u00AE_())));
                  com.spire.presentation.packages.sprpdja recoveredValue288 = recoveredValue287;
                  com.spire.presentation.packages.sprtxba recoveredValue289 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
                  com.spire.presentation.packages.sprscz recoveredValue290 = ((com.spire.presentation.packages.sprtxba)(recoveredValue289)).spr_u2020_;
                  int recoveredValue291 = ((com.spire.presentation.packages.sprscz)(recoveredValue290)).spr_u2476__u2589_();
                  long recoveredValue292 = (long)(recoveredValue291);
                  ((com.spire.presentation.packages.spreen)(recoveredValue287)).spr_u25CF__u2501_((long)(recoveredValue292));
                  short recoveredValue293 = com.spire.presentation.packages.sprtxaa.spr_u253B__u25A5_((com.spire.presentation.packages.spreen)(recoveredValue287));
                  short recoveredValue294 = recoveredValue293;
                  short recoveredValue295 = com.spire.presentation.packages.sprtxaa.spr_u253B__u25A5_((com.spire.presentation.packages.spreen)(recoveredValue287));
                  short recoveredValue296 = recoveredValue295;
                  int recoveredValue297 = com.spire.presentation.packages.sprtxaa.spr_u253E__u2504_((com.spire.presentation.packages.spreen)(recoveredValue287));
                  int recoveredValue298 = recoveredValue297;
                  byte[] recoveredValue299 = new byte[recoveredValue297];
                  byte[] recoveredValue300 = recoveredValue299;
                  int recoveredValue301 = ((com.spire.presentation.packages.spreen)(recoveredValue287)).spr_u2586__u00AC_((byte[])(recoveredValue299), (int)(0), (int)(recoveredValue298));
                  com.spire.presentation.packages.sprtwr recoveredValue302 = com.spire.presentation.packages.sprupy.spr_u251D__u2590_((java.lang.Object)(this), (short)(recoveredValue294), (int)(recoveredValue296), (int)(0), (int)(recoveredValue298), (byte[])(recoveredValue300));
                  com.spire.presentation.packages.sprsmy recoveredValue303 = (com.spire.presentation.packages.sprsmy)((java.lang.Object)(recoveredValue302));
                  com.spire.presentation.packages.sprsmy recoveredValue304 = recoveredValue303;
                  int recoveredValue305 = ((com.spire.presentation.packages.sprsmy)(recoveredValue304)).spr_u253C__u2585_();
                  long recoveredValue306 = (long)(recoveredValue305);
                  ((com.spire.presentation.packages.spreen)(recoveredValue288)).spr_u25CF__u2501_((long)(recoveredValue306));
                  short recoveredValue307 = com.spire.presentation.packages.sprtxaa.spr_u253B__u25A5_((com.spire.presentation.packages.spreen)(recoveredValue288));
                  short recoveredValue308 = recoveredValue307;
                  short recoveredValue309 = com.spire.presentation.packages.sprtxaa.spr_u253B__u25A5_((com.spire.presentation.packages.spreen)(recoveredValue288));
                  short recoveredValue310 = recoveredValue309;
                  int recoveredValue311 = com.spire.presentation.packages.sprtxaa.spr_u253E__u2504_((com.spire.presentation.packages.spreen)(recoveredValue288));
                  int recoveredValue312 = recoveredValue311;
                  byte[] recoveredValue313 = new byte[recoveredValue311];
                  byte[] recoveredValue314 = recoveredValue313;
                  int recoveredValue315 = ((com.spire.presentation.packages.spreen)(recoveredValue288)).spr_u2586__u00AC_((byte[])(recoveredValue313), (int)(0), (int)(recoveredValue312));
                  com.spire.presentation.packages.sprtwr recoveredValue316 = com.spire.presentation.packages.sprupy.spr_u251D__u2590_((java.lang.Object)(this), (short)(recoveredValue308), (int)(recoveredValue310), (int)(0), (int)(recoveredValue312), (byte[])(recoveredValue314));
                  com.spire.presentation.packages.sprtoy recoveredValue317 = (com.spire.presentation.packages.sprtoy)((java.lang.Object)(recoveredValue316));
                  com.spire.presentation.packages.sprtoy recoveredValue318 = recoveredValue317;
                  com.spire.presentation.packages.spragp recoveredValue320 = new com.spire.presentation.packages.spragp();
                  com.spire.presentation.packages.spragp recoveredValue321 = recoveredValue320;
                  com.spire.presentation.packages.spragp recoveredValue322 = ((com.spire.presentation.packages.sprtoy)(recoveredValue318)).spr_u2026_;
                  com.spire.presentation.packages.spragp recoveredValue323 = recoveredValue322;
                  com.spire.presentation.packages.spryra recoveredValue324 = ((com.spire.presentation.packages.spragp)(recoveredValue322)).spr_u222D__u00AC_();
                  com.spire.presentation.packages.spryra recoveredValue325 = recoveredValue324;
                  int recoveredValue326 = (int)(recoveredValue308);
                  int recoveredValue327 = (int)(recoveredValue310);
                  int recoveredValue328 = (int)(recoveredValue312);
                  byte[] recoveredValue329 = (byte[])(recoveredValue314);
                  com.spire.presentation.packages.spryra recoveredValue330 = (com.spire.presentation.packages.spryra)(recoveredValue324);
                  looprecoveredValue331: while (true) {
                     boolean recoveredValue332 = ((com.spire.presentation.packages.spryra)(recoveredValue330)).hasNext();
                     if ((recoveredValue332 ? 1 : 0) == 0) {
                        com.spire.presentation.packages.sprtxba recoveredValue333 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
                        int recoveredValue334 = ((com.spire.presentation.packages.sprsmy)(recoveredValue304)).spr_u2500__u258F_();
                        java.lang.Integer recoveredValue335 = java.lang.Integer.valueOf((int)(recoveredValue334));
                        java.lang.Object recoveredValue336 = ((com.spire.presentation.packages.spragp)(recoveredValue321)).spr_u2447__u00A9_((java.lang.Object)(recoveredValue335));
                        com.spire.presentation.packages.spryaz recoveredValue337 = (com.spire.presentation.packages.spryaz)((java.lang.Object)(recoveredValue336));
                        ((com.spire.presentation.packages.sprtxba)(recoveredValue333)).spr_u2031_ = recoveredValue337;
                        com.spire.presentation.packages.spralq recoveredValue339 = new com.spire.presentation.packages.spralq();
                        com.spire.presentation.packages.spralq recoveredValue340 = recoveredValue339;
                        int recoveredValue341 = ((com.spire.presentation.packages.sprsmy)(recoveredValue304)).spr_u2500__u258F_();
                        java.lang.Integer recoveredValue342 = java.lang.Integer.valueOf((int)(recoveredValue341));
                        java.lang.Object recoveredValue343 = ((com.spire.presentation.packages.spralq)(recoveredValue339)).put((java.lang.Object)(recoveredValue342), (java.lang.Object)(null));
                        com.spire.presentation.packages.sprtxba recoveredValue344 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
                        com.spire.presentation.packages.spryaz recoveredValue345 = ((com.spire.presentation.packages.sprtxba)(recoveredValue344)).spr_u2031_;
                        com.spire.presentation.packages.sprwvn recoveredValue346 = ((com.spire.presentation.packages.sprrys)(recoveredValue345)).spr_u2031_;
                        java.util.Iterator recoveredValue347 = ((java.lang.Iterable)(recoveredValue346)).iterator();
                        java.util.Iterator recoveredValue348 = recoveredValue347;
                        looprecoveredValue349: while (true) {
                           boolean recoveredValue350 = ((java.util.Iterator)(recoveredValue348)).hasNext();
                           if ((recoveredValue350 ? 1 : 0) == 0) {
                              com.spire.presentation.packages.sprsmy recoveredValue351 = recoveredValue304;
                              int recoveredValue352 = (int)(recoveredValue326);
                              int recoveredValue353 = (int)(recoveredValue327);
                              int recoveredValue354 = (int)(recoveredValue328);
                              byte[] recoveredValue355 = (byte[])(recoveredValue329);
                              com.spire.presentation.packages.sprsmy recoveredValue356 = (com.spire.presentation.packages.sprsmy)(recoveredValue351);
                              com.spire.presentation.packages.sprsmy recoveredValue357 = (com.spire.presentation.packages.sprsmy)(recoveredValue304);
                              looprecoveredValue358: while (true) {
                                 int recoveredValue359 = ((com.spire.presentation.packages.sprsmy)(recoveredValue357)).spr_u2508__u2585_();
                                 if (recoveredValue359 <= 0) {
                                    com.spire.presentation.packages.spryra recoveredValue360 = ((com.spire.presentation.packages.spragp)(recoveredValue321)).spr_u222D__u00AC_();
                                    com.spire.presentation.packages.spryra recoveredValue361 = recoveredValue360;
                                    looprecoveredValue362: while (true) {
                                       boolean recoveredValue363 = ((com.spire.presentation.packages.spryra)(recoveredValue361)).hasNext();
                                       if ((recoveredValue363 ? 1 : 0) == 0) {
                                          java.util.Iterator recoveredValue364 = ((java.lang.Iterable)(recoveredValue321)).iterator();
                                          java.util.Iterator recoveredValue365 = recoveredValue364;
                                          looprecoveredValue366: while (true) {
                                             boolean recoveredValue367 = ((java.util.Iterator)(recoveredValue365)).hasNext();
                                             if ((recoveredValue367 ? 1 : 0) == 0) {
                                                int recoveredValue368 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue278), (java.lang.Object)(recoveredValue318));
                                                int recoveredValue369 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue278), (java.lang.Object)(recoveredValue304));
                                                recoveredValue547 = (com.spire.presentation.packages.sprpdja)(recoveredValue288);
         recoveredValue548 = (int)(recoveredValue352);
         recoveredValue549 = (int)(recoveredValue353);
         recoveredValue550 = (int)(recoveredValue354);
         recoveredValue551 = (byte[])(recoveredValue355);
         recoveredValue552 = (com.spire.presentation.packages.sprsmy)(recoveredValue304);
         recoveredValue553 = (com.spire.presentation.packages.sprtoy)(recoveredValue318);
         recoveredValue554 = (com.spire.presentation.packages.spragp)(recoveredValue321);
         recoveredValue555 = (com.spire.presentation.packages.spragp)(recoveredValue323);
         recoveredValue556 = (com.spire.presentation.packages.spryra)(recoveredValue361);
         recoveredValue557 = (com.spire.presentation.packages.spralq)(recoveredValue340);
         recoveredValue558 = (com.spire.presentation.packages.sprsmy)(recoveredValue356);
         recoveredValue559 = (java.util.Iterator)(recoveredValue365);
                                                break tryExitrecoveredValue279;
                                             } else {
                                                java.lang.Object recoveredValue371 = ((java.util.Iterator)(recoveredValue365)).next();
                                                com.spire.presentation.packages.sprnyja recoveredValue372 = (com.spire.presentation.packages.sprnyja)((java.lang.Object)(recoveredValue371));
                                                com.spire.presentation.packages.sprnyja recoveredValue373 = recoveredValue372;
                                                java.lang.Object recoveredValue374 = ((com.spire.presentation.packages.sprnyja)(recoveredValue373)).getKey();
                                                boolean recoveredValue375 = ((com.spire.presentation.packages.spralq)(recoveredValue340)).containsKey((java.lang.Object)(recoveredValue374));
                                                if ((recoveredValue375 ? 1 : 0) == 0) {
                                                   continue looprecoveredValue366;
                                                } else {
                                                   java.lang.Object recoveredValue376 = ((com.spire.presentation.packages.sprnyja)(recoveredValue373)).getValue();
                                                   int recoveredValue377 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue278), (java.lang.Object)(recoveredValue376));
                                                   continue looprecoveredValue366;
                                                }
                                             }
                                          }
                                       } else {
                                          java.lang.Object recoveredValue378 = ((com.spire.presentation.packages.spryra)(recoveredValue361)).spr_u2540_();
                                          java.lang.Object recoveredValue379 = recoveredValue378;
                                          boolean recoveredValue380 = ((java.lang.Object)(recoveredValue378) instanceof com.spire.presentation.packages.spryaz);
                                          if ((recoveredValue380 ? 1 : 0) != 0) {
                                             continue looprecoveredValue362;
                                          } else {
                                             boolean recoveredValue381 = ((java.lang.Object)(recoveredValue379) instanceof com.spire.presentation.packages.sprgly);
                                             if ((recoveredValue381 ? 1 : 0) != 0) {
                                                continue looprecoveredValue362;
                                             } else {
                                                boolean recoveredValue382 = ((java.lang.Object)(recoveredValue379) instanceof com.spire.presentation.packages.sprljy);
                                                if ((recoveredValue382 ? 1 : 0) != 0) {
                                                   continue looprecoveredValue362;
                                                } else {
                                                   java.lang.Object recoveredValue383 = ((com.spire.presentation.packages.spryra)(recoveredValue361)).spr_u2447_();
                                                   java.lang.Object recoveredValue384 = ((com.spire.presentation.packages.spralq)(recoveredValue340)).put((java.lang.Object)(recoveredValue383), (java.lang.Object)(null));
                                                   continue looprecoveredValue362;
                                                }
                                             }
                                          }
                                       }
                                    }
                                 } else {
                                    int recoveredValue385 = ((com.spire.presentation.packages.sprsmy)(recoveredValue356)).spr_u2508__u2585_();
                                    long recoveredValue386 = (long)(recoveredValue385);
                                    ((com.spire.presentation.packages.spreen)(recoveredValue288)).spr_u25CF__u2501_((long)(recoveredValue386));
                                    short recoveredValue387 = com.spire.presentation.packages.sprtxaa.spr_u253B__u25A5_((com.spire.presentation.packages.spreen)(recoveredValue288));
                                    short recoveredValue388 = recoveredValue387;
                                    short recoveredValue389 = com.spire.presentation.packages.sprtxaa.spr_u253B__u25A5_((com.spire.presentation.packages.spreen)(recoveredValue288));
                                    short recoveredValue390 = recoveredValue389;
                                    int recoveredValue391 = com.spire.presentation.packages.sprtxaa.spr_u253E__u2504_((com.spire.presentation.packages.spreen)(recoveredValue288));
                                    int recoveredValue392 = recoveredValue391;
                                    byte[] recoveredValue393 = new byte[recoveredValue391];
                                    byte[] recoveredValue394 = recoveredValue393;
                                    int recoveredValue395 = ((com.spire.presentation.packages.spreen)(recoveredValue288)).spr_u2586__u00AC_((byte[])(recoveredValue393), (int)(0), (int)(recoveredValue392));
                                    com.spire.presentation.packages.sprtwr recoveredValue396 = com.spire.presentation.packages.sprupy.spr_u251D__u2590_((java.lang.Object)(this), (short)(recoveredValue388), (int)(recoveredValue390), (int)(0), (int)(recoveredValue392), (byte[])(recoveredValue394));
                                    com.spire.presentation.packages.sprsmy recoveredValue397 = (com.spire.presentation.packages.sprsmy)((java.lang.Object)(recoveredValue396));
                                    com.spire.presentation.packages.sprsmy recoveredValue398 = recoveredValue397;
                                    int recoveredValue399 = ((com.spire.presentation.packages.sprsmy)(recoveredValue398)).spr_u253C__u2585_();
                                    long recoveredValue400 = (long)(recoveredValue399);
                                    ((com.spire.presentation.packages.spreen)(recoveredValue288)).spr_u25CF__u2501_((long)(recoveredValue400));
                                    short recoveredValue401 = com.spire.presentation.packages.sprtxaa.spr_u253B__u25A5_((com.spire.presentation.packages.spreen)(recoveredValue288));
                                    short recoveredValue402 = recoveredValue401;
                                    short recoveredValue403 = com.spire.presentation.packages.sprtxaa.spr_u253B__u25A5_((com.spire.presentation.packages.spreen)(recoveredValue288));
                                    short recoveredValue404 = recoveredValue403;
                                    int recoveredValue405 = com.spire.presentation.packages.sprtxaa.spr_u253E__u2504_((com.spire.presentation.packages.spreen)(recoveredValue288));
                                    int recoveredValue406 = recoveredValue405;
                                    byte[] recoveredValue407 = new byte[recoveredValue405];
                                    byte[] recoveredValue408 = recoveredValue407;
                                    int recoveredValue409 = ((com.spire.presentation.packages.spreen)(recoveredValue288)).spr_u2586__u00AC_((byte[])(recoveredValue407), (int)(0), (int)(recoveredValue406));
                                    com.spire.presentation.packages.sprtwr recoveredValue410 = com.spire.presentation.packages.sprupy.spr_u251D__u2590_((java.lang.Object)(this), (short)(recoveredValue402), (int)(recoveredValue404), (int)(0), (int)(recoveredValue406), (byte[])(recoveredValue408));
                                    com.spire.presentation.packages.sprtoy recoveredValue411 = (com.spire.presentation.packages.sprtoy)((java.lang.Object)(recoveredValue410));
                                    com.spire.presentation.packages.sprtoy recoveredValue412 = recoveredValue411;
                                    com.spire.presentation.packages.spragp recoveredValue413 = ((com.spire.presentation.packages.sprtoy)(recoveredValue411)).spr_u2026_;
                                    com.spire.presentation.packages.spragp recoveredValue414 = recoveredValue413;
                                    com.spire.presentation.packages.spryra recoveredValue415 = ((com.spire.presentation.packages.spragp)(recoveredValue413)).spr_u222D__u00AC_();
                                    com.spire.presentation.packages.spryra recoveredValue416 = recoveredValue415;
                                    int recoveredValue417 = (int)(recoveredValue402);
                                    int recoveredValue418 = (int)(recoveredValue404);
                                    int recoveredValue419 = (int)(recoveredValue406);
                                    byte[] recoveredValue420 = (byte[])(recoveredValue408);
                                    looprecoveredValue421: while (true) {
                                       boolean recoveredValue422 = ((com.spire.presentation.packages.spryra)(recoveredValue416)).hasNext();
                                       if ((recoveredValue422 ? 1 : 0) == 0) {
                                          com.spire.presentation.packages.sprsmy recoveredValue423 = recoveredValue398;
                                          int recoveredValue424 = (int)(recoveredValue417);
                                          int recoveredValue425 = (int)(recoveredValue418);
                                          int recoveredValue426 = (int)(recoveredValue419);
                                          byte[] recoveredValue427 = (byte[])(recoveredValue420);
                                          com.spire.presentation.packages.sprsmy recoveredValue428 = (com.spire.presentation.packages.sprsmy)(recoveredValue423);
                                          com.spire.presentation.packages.sprsmy recoveredValue429 = (com.spire.presentation.packages.sprsmy)(recoveredValue398);
                                          recoveredValue352 = recoveredValue424;
                                          recoveredValue353 = recoveredValue425;
                                          recoveredValue354 = recoveredValue426;
                                          recoveredValue355 = recoveredValue427;
                                          recoveredValue356 = recoveredValue428;
                                          recoveredValue357 = recoveredValue429;
                                          continue looprecoveredValue358;
                                       } else {
                                          java.lang.Object recoveredValue430 = ((com.spire.presentation.packages.spryra)(recoveredValue416)).spr_u2447_();
                                          boolean recoveredValue431 = ((com.spire.presentation.packages.spragp)(recoveredValue323)).spr_u215F__u00AC_((java.lang.Object)(recoveredValue430));
                                          if ((recoveredValue431 ? 1 : 0) != 0) {
                                             int recoveredValue432 = (int)(recoveredValue417);
                                             int recoveredValue433 = (int)(recoveredValue418);
                                             int recoveredValue434 = (int)(recoveredValue419);
                                             byte[] recoveredValue435 = (byte[])(recoveredValue420);
                                             recoveredValue417 = recoveredValue432;
                                             recoveredValue418 = recoveredValue433;
                                             recoveredValue419 = recoveredValue434;
                                             recoveredValue420 = recoveredValue435;
                                             continue looprecoveredValue421;
                                          } else {
                                             java.lang.Object recoveredValue436 = ((com.spire.presentation.packages.spryra)(recoveredValue416)).spr_u2540_();
                                             java.lang.Integer recoveredValue437 = (java.lang.Integer)((java.lang.Object)(recoveredValue436));
                                             int recoveredValue438 = ((java.lang.Integer)(recoveredValue437)).intValue();
                                             long recoveredValue439 = (long)(recoveredValue438);
                                             ((com.spire.presentation.packages.spreen)(recoveredValue288)).spr_u25CF__u2501_((long)(recoveredValue439));
                                             short recoveredValue440 = com.spire.presentation.packages.sprtxaa.spr_u253B__u25A5_((com.spire.presentation.packages.spreen)(recoveredValue288));
                                             short recoveredValue441 = recoveredValue440;
                                             short recoveredValue442 = com.spire.presentation.packages.sprtxaa.spr_u253B__u25A5_((com.spire.presentation.packages.spreen)(recoveredValue288));
                                             short recoveredValue443 = recoveredValue442;
                                             int recoveredValue444 = com.spire.presentation.packages.sprtxaa.spr_u253E__u2504_((com.spire.presentation.packages.spreen)(recoveredValue288));
                                             int recoveredValue445 = recoveredValue444;
                                             int recoveredValue451;
                                             joinrecoveredValue446: {
                                       if (recoveredValue443 == 1000) {
                                                recoveredValue451 = (int)(1);
                                                break joinrecoveredValue446;
                                             } else {
                                                if (recoveredValue443 == 1006) {
                                                   recoveredValue451 = (int)(1);
                                                   break joinrecoveredValue446;
                                                } else {
                                                   if (recoveredValue443 != 1016) {
                                                      recoveredValue451 = (int)(0);
                                                      break joinrecoveredValue446;
                                                   } else {
                                                      recoveredValue451 = (int)(1);
                                                      break joinrecoveredValue446;
                                                   }
                                                }
                                             }
                                             }
                                             int recoveredValue452 = recoveredValue451;
                                             if (recoveredValue452 == 0) {
                                                java.lang.Object recoveredValue453 = ((com.spire.presentation.packages.spryra)(recoveredValue416)).spr_u2447_();
                                                java.lang.Object recoveredValue454 = ((com.spire.presentation.packages.spryra)(recoveredValue416)).spr_u2540_();
                                                ((com.spire.presentation.packages.spragp)(recoveredValue323)).spr_u2545__u00AC_((java.lang.Object)(recoveredValue453), (java.lang.Object)(recoveredValue454));
                                                byte[] recoveredValue455 = new byte[recoveredValue445];
                                                byte[] recoveredValue456 = recoveredValue455;
                                                int recoveredValue457 = ((com.spire.presentation.packages.spreen)(recoveredValue288)).spr_u2586__u00AC_((byte[])(recoveredValue456), (int)(0), (int)(recoveredValue445));
                                                com.spire.presentation.packages.sprtwr recoveredValue458 = com.spire.presentation.packages.sprupy.spr_u251D__u2590_((java.lang.Object)(this), (short)(recoveredValue441), (int)(recoveredValue443), (int)(0), (int)(recoveredValue445), (byte[])(recoveredValue456));
                                                com.spire.presentation.packages.sprtwr recoveredValue459 = recoveredValue458;
                                                java.lang.Object recoveredValue460 = ((com.spire.presentation.packages.spryra)(recoveredValue416)).spr_u2447_();
                                                java.lang.Integer recoveredValue461 = (java.lang.Integer)((java.lang.Object)(recoveredValue460));
                                                int recoveredValue462 = ((java.lang.Integer)(recoveredValue461)).intValue();
                                                ((com.spire.presentation.packages.sprtwr)(recoveredValue459)).spr_u251E__u2543_((int)(recoveredValue462));
                                                java.lang.Object recoveredValue463 = ((com.spire.presentation.packages.spryra)(recoveredValue416)).spr_u2447_();
                                                ((com.spire.presentation.packages.spragp)(recoveredValue321)).spr_u2545__u00AC_((java.lang.Object)(recoveredValue463), (java.lang.Object)(recoveredValue459));
                                                int recoveredValue464 = (int)(recoveredValue441);
                                                int recoveredValue465 = (int)(recoveredValue443);
                                                int recoveredValue466 = (int)(recoveredValue445);
                                                byte[] recoveredValue467 = (byte[])(recoveredValue456);
                                                recoveredValue417 = recoveredValue464;
                                                recoveredValue418 = recoveredValue465;
                                                recoveredValue419 = recoveredValue466;
                                                recoveredValue420 = recoveredValue467;
                                                continue looprecoveredValue421;
                                             } else {
                                                if (recoveredValue452 == 0) {
                                                   int recoveredValue468 = (int)(recoveredValue441);
                                                   int recoveredValue469 = (int)(recoveredValue443);
                                                   int recoveredValue470 = (int)(recoveredValue445);
                                                   byte[] recoveredValue471 = (byte[])(recoveredValue420);
                                                   recoveredValue417 = recoveredValue468;
                                                   recoveredValue418 = recoveredValue469;
                                                   recoveredValue419 = recoveredValue470;
                                                   recoveredValue420 = recoveredValue471;
                                                   continue looprecoveredValue421;
                                                } else {
                                                   java.lang.Object recoveredValue472 = ((com.spire.presentation.packages.spryra)(recoveredValue416)).spr_u2447_();
                                                   boolean recoveredValue473 = ((com.spire.presentation.packages.spralq)(recoveredValue340)).containsKey((java.lang.Object)(recoveredValue472));
                                                   if ((recoveredValue473 ? 1 : 0) == 0) {
                                                      int recoveredValue474 = (int)(recoveredValue441);
                                                      int recoveredValue475 = (int)(recoveredValue443);
                                                      int recoveredValue476 = (int)(recoveredValue445);
                                                      byte[] recoveredValue477 = (byte[])(recoveredValue420);
                                                      recoveredValue417 = recoveredValue474;
                                                      recoveredValue418 = recoveredValue475;
                                                      recoveredValue419 = recoveredValue476;
                                                      recoveredValue420 = recoveredValue477;
                                                      continue looprecoveredValue421;
                                                   } else {
                                                      java.lang.Object recoveredValue478 = ((com.spire.presentation.packages.spryra)(recoveredValue416)).spr_u2447_();
                                                      java.lang.Object recoveredValue479 = ((com.spire.presentation.packages.spryra)(recoveredValue416)).spr_u2540_();
                                                      ((com.spire.presentation.packages.spragp)(recoveredValue323)).spr_u2545__u00AC_((java.lang.Object)(recoveredValue478), (java.lang.Object)(recoveredValue479));
                                                      byte[] recoveredValue480 = new byte[recoveredValue445];
                                                      byte[] recoveredValue481 = recoveredValue480;
                                                      int recoveredValue482 = ((com.spire.presentation.packages.spreen)(recoveredValue288)).spr_u2586__u00AC_((byte[])(recoveredValue481), (int)(0), (int)(recoveredValue445));
                                                      com.spire.presentation.packages.sprtwr recoveredValue483 = com.spire.presentation.packages.sprupy.spr_u251D__u2590_((java.lang.Object)(this), (short)(recoveredValue441), (int)(recoveredValue443), (int)(0), (int)(recoveredValue445), (byte[])(recoveredValue481));
                                                      com.spire.presentation.packages.sprtwr recoveredValue484 = recoveredValue483;
                                                      java.lang.Object recoveredValue485 = ((com.spire.presentation.packages.spryra)(recoveredValue416)).spr_u2447_();
                                                      java.lang.Integer recoveredValue486 = (java.lang.Integer)((java.lang.Object)(recoveredValue485));
                                                      int recoveredValue487 = ((java.lang.Integer)(recoveredValue486)).intValue();
                                                      ((com.spire.presentation.packages.sprtwr)(recoveredValue484)).spr_u251E__u2543_((int)(recoveredValue487));
                                                      java.lang.Object recoveredValue488 = ((com.spire.presentation.packages.spryra)(recoveredValue416)).spr_u2447_();
                                                      ((com.spire.presentation.packages.spragp)(recoveredValue321)).spr_u2545__u00AC_((java.lang.Object)(recoveredValue488), (java.lang.Object)(recoveredValue484));
                                                      int recoveredValue489 = (int)(recoveredValue441);
                                                      int recoveredValue490 = (int)(recoveredValue443);
                                                      int recoveredValue491 = (int)(recoveredValue445);
                                                      byte[] recoveredValue492 = (byte[])(recoveredValue481);
                                                      recoveredValue417 = recoveredValue489;
                                                      recoveredValue418 = recoveredValue490;
                                                      recoveredValue419 = recoveredValue491;
                                                      recoveredValue420 = recoveredValue492;
                                                      continue looprecoveredValue421;
                                                   }
                                                }
                                             }
                                          }
                                       }
                                    }
                                 }
                              }
                           } else {
                              java.lang.Object recoveredValue493 = ((java.util.Iterator)(recoveredValue348)).next();
                              com.spire.presentation.packages.sprtwr recoveredValue494 = (com.spire.presentation.packages.sprtwr)((java.lang.Object)(recoveredValue493));
                              com.spire.presentation.packages.sprtwr recoveredValue495 = recoveredValue494;
                              java.lang.Class recoveredValue496 = com.spire.presentation.packages.sprnty.class;
                              java.lang.Object recoveredValue497 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue494), (java.lang.Class)(recoveredValue496));
                              com.spire.presentation.packages.sprnty recoveredValue498 = (com.spire.presentation.packages.sprnty)((java.lang.Object)(recoveredValue497));
                              com.spire.presentation.packages.sprnty recoveredValue499 = recoveredValue498;
                              if (recoveredValue498 == null) {
                                 continue looprecoveredValue349;
                              } else {
                                 com.spire.presentation.packages.sprwvn recoveredValue500 = ((com.spire.presentation.packages.sprnty)(recoveredValue499)).spr_u203C_;
                                 if (recoveredValue500 == null) {
                                    continue looprecoveredValue349;
                                 } else {
                                    com.spire.presentation.packages.sprwvn recoveredValue501 = ((com.spire.presentation.packages.sprnty)(recoveredValue499)).spr_u203C_;
                                    java.util.Iterator recoveredValue502 = ((java.lang.Iterable)(recoveredValue501)).iterator();
                                    java.util.Iterator recoveredValue503 = recoveredValue502;
                                    looprecoveredValue504: while (true) {
                                       boolean recoveredValue505 = ((java.util.Iterator)(recoveredValue503)).hasNext();
                                       if ((recoveredValue505 ? 1 : 0) == 0) {
                                          continue looprecoveredValue349;
                                       } else {
                                          java.lang.Object recoveredValue506 = ((java.util.Iterator)(recoveredValue503)).next();
                                          com.spire.presentation.packages.sprqjy recoveredValue507 = (com.spire.presentation.packages.sprqjy)((java.lang.Object)(recoveredValue506));
                                          com.spire.presentation.packages.sprqjy recoveredValue508 = recoveredValue507;
                                          java.lang.Class recoveredValue509 = com.spire.presentation.packages.spraky.class;
                                          com.spire.presentation.packages.sprtwr recoveredValue510 = ((com.spire.presentation.packages.sprqjy)(recoveredValue507)).spr_u2519__u2590_((java.lang.Class)(recoveredValue509));
                                          java.lang.Class recoveredValue511 = com.spire.presentation.packages.spraky.class;
                                          java.lang.Object recoveredValue512 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue510), (java.lang.Class)(recoveredValue511));
                                          com.spire.presentation.packages.spraky recoveredValue513 = (com.spire.presentation.packages.spraky)((java.lang.Object)(recoveredValue512));
                                          com.spire.presentation.packages.spraky recoveredValue514 = recoveredValue513;
                                          if (recoveredValue513 == null) {
                                             continue looprecoveredValue504;
                                          } else {
                                             int recoveredValue515 = ((com.spire.presentation.packages.spraky)(recoveredValue514)).spr_u2505__u2590_();
                                             java.lang.Integer recoveredValue516 = java.lang.Integer.valueOf((int)(recoveredValue515));
                                             java.lang.Object recoveredValue517 = ((com.spire.presentation.packages.spralq)(recoveredValue340)).put((java.lang.Object)(recoveredValue516), (java.lang.Object)(null));
                                             continue looprecoveredValue504;
                                          }
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     } else {
                        java.lang.Object recoveredValue518 = ((com.spire.presentation.packages.spryra)(recoveredValue325)).spr_u2540_();
                        java.lang.Integer recoveredValue519 = (java.lang.Integer)((java.lang.Object)(recoveredValue518));
                        int recoveredValue520 = ((java.lang.Integer)(recoveredValue519)).intValue();
                        long recoveredValue521 = (long)(recoveredValue520);
                        ((com.spire.presentation.packages.spreen)(recoveredValue288)).spr_u25CF__u2501_((long)(recoveredValue521));
                        short recoveredValue522 = com.spire.presentation.packages.sprtxaa.spr_u253B__u25A5_((com.spire.presentation.packages.spreen)(recoveredValue288));
                        short recoveredValue523 = recoveredValue522;
                        short recoveredValue524 = com.spire.presentation.packages.sprtxaa.spr_u253B__u25A5_((com.spire.presentation.packages.spreen)(recoveredValue288));
                        short recoveredValue525 = recoveredValue524;
                        int recoveredValue526 = com.spire.presentation.packages.sprtxaa.spr_u253E__u2504_((com.spire.presentation.packages.spreen)(recoveredValue288));
                        int recoveredValue527 = recoveredValue526;
                        byte[] recoveredValue528 = new byte[recoveredValue526];
                        byte[] recoveredValue529 = recoveredValue528;
                        int recoveredValue530 = ((com.spire.presentation.packages.spreen)(recoveredValue288)).spr_u2586__u00AC_((byte[])(recoveredValue528), (int)(0), (int)(recoveredValue527));
                        com.spire.presentation.packages.sprtwr recoveredValue531 = com.spire.presentation.packages.sprupy.spr_u251D__u2590_((java.lang.Object)(this), (short)(recoveredValue523), (int)(recoveredValue525), (int)(0), (int)(recoveredValue527), (byte[])(recoveredValue529));
                        com.spire.presentation.packages.sprtwr recoveredValue532 = recoveredValue531;
                        java.lang.Object recoveredValue533 = ((com.spire.presentation.packages.spryra)(recoveredValue325)).spr_u2447_();
                        java.lang.Integer recoveredValue534 = (java.lang.Integer)((java.lang.Object)(recoveredValue533));
                        int recoveredValue535 = ((java.lang.Integer)(recoveredValue534)).intValue();
                        ((com.spire.presentation.packages.sprtwr)(recoveredValue532)).spr_u251E__u2543_((int)(recoveredValue535));
                        java.lang.Object recoveredValue536 = ((com.spire.presentation.packages.spryra)(recoveredValue325)).spr_u2447_();
                        ((com.spire.presentation.packages.spragp)(recoveredValue321)).spr_u2545__u00AC_((java.lang.Object)(recoveredValue536), (java.lang.Object)(recoveredValue532));
                        int recoveredValue537 = (int)(recoveredValue523);
                        int recoveredValue538 = (int)(recoveredValue525);
                        int recoveredValue539 = (int)(recoveredValue527);
                        byte[] recoveredValue540 = (byte[])(recoveredValue529);
                        com.spire.presentation.packages.spryra recoveredValue541 = (com.spire.presentation.packages.spryra)(recoveredValue325);
                        recoveredValue326 = recoveredValue537;
                        recoveredValue327 = recoveredValue538;
                        recoveredValue328 = recoveredValue539;
                        recoveredValue329 = recoveredValue540;
                        recoveredValue330 = recoveredValue541;
                        continue looprecoveredValue331;
                     }
                  }
               } catch (com.spire.presentation.packages.sprcqq recoveredValue542) {
                  com.spire.presentation.packages.sprpvaa recoveredValue546 = new com.spire.presentation.packages.sprpvaa((java.lang.String)((com.spire.presentation.packages.sprfke.spr_u2156__u201C_((java.lang.String)(("\bU>V/TlNkH.[/\u001aij$M.H\u001bU\"T?\u001a\u000fU(O&_%Ni\u001a9_(U9^e"))))), (java.lang.Exception)(recoveredValue542));
                  throw recoveredValue546;
               }
               }
               com.spire.presentation.packages.sprtxba recoveredValue560 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
               com.spire.presentation.packages.sprvky recoveredValue561 = com.spire.presentation.packages.sprvky.spr_u224C__u2590_((java.lang.Object)(this), (com.spire.presentation.packages.sprwvn)(recoveredValue278));
               ((com.spire.presentation.packages.sprtxba)(recoveredValue560)).spr_u2019_ = recoveredValue561;
               com.spire.presentation.packages.sprtxba recoveredValue562 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
               com.spire.presentation.packages.sprvky recoveredValue563 = ((com.spire.presentation.packages.sprtxba)(recoveredValue562)).spr_u2019_;
               com.spire.presentation.packages.spryaz recoveredValue564 = ((com.spire.presentation.packages.sprvky)(recoveredValue563)).spr_u232B__u2122_();
               com.spire.presentation.packages.sprgfz recoveredValue565 = ((com.spire.presentation.packages.spryaz)(recoveredValue564)).spr_u253B__u2588_();
               short recoveredValue566 = ((com.spire.presentation.packages.sprgfz)(recoveredValue565)).spr_u2551__u258F_();
               ((com.spire.presentation.packages.sprrbca)(this)).spr_u2526_ = recoveredValue566;
               com.spire.presentation.packages.sprtxba recoveredValue567 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
               com.spire.presentation.packages.sprvky recoveredValue568 = ((com.spire.presentation.packages.sprtxba)(recoveredValue567)).spr_u2019_;
               com.spire.presentation.packages.spryaz recoveredValue569 = ((com.spire.presentation.packages.sprvky)(recoveredValue568)).spr_u232B__u2122_();
               com.spire.presentation.packages.sprgfz recoveredValue570 = ((com.spire.presentation.packages.spryaz)(recoveredValue569)).spr_u253B__u2588_();
               com.spire.presentation.packages.sprgfz recoveredValue571 = recoveredValue570;
               com.spire.presentation.SlideSize recoveredValue572 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u2505_;
               ((com.spire.presentation.SlideSize)(recoveredValue572)).spr_u258A__u2153_((com.spire.presentation.packages.sprgfz)(recoveredValue571));
               com.spire.presentation.packages.sprphja recoveredValue582 = new com.spire.presentation.packages.sprphja((float)(((((float)((((com.spire.presentation.packages.sprlfja)((((com.spire.presentation.packages.sprgfz)(recoveredValue571)).spr_u2517__u2588_()))).spr_u222B__u00AC_()))) / 8.0F))), (float)(((((float)((((com.spire.presentation.packages.sprlfja)((((com.spire.presentation.packages.sprgfz)(recoveredValue571)).spr_u2517__u2588_()))).spr_u2525__uFEFF__u2014_()))) / 8.0F))));
               ((com.spire.presentation.packages.sprrbca)(this)).spr_u222F__uFEFF__u2014_ = recoveredValue582;
               boolean recoveredValue583 = ((com.spire.presentation.packages.sprgfz)(recoveredValue571)).spr_u3028__u2544_();
               ((com.spire.presentation.packages.sprrbca)(this)).spr_u2545_ = recoveredValue583;
               java.lang.Object recoveredValue584 = null;
               java.lang.Object recoveredValue585 = (java.lang.Object)((java.lang.Object)(recoveredValue584));
               com.spire.presentation.packages.sprsaba recoveredValue597;
               com.spire.presentation.packages.sprsaba recoveredValue598;
               tryExitrecoveredValue586: {
         try {
                  com.spire.presentation.packages.sprvfba recoveredValue587 = ((com.spire.presentation.packages.sprcfba)(arg0)).spr_u2510__u322F__u20E0_();
                  java.lang.String recoveredValue588 = "e\u0003V\u001e@\u0018P\u0019";
                  java.lang.String recoveredValue589 = com.spire.presentation.packages.sprtkk.spr_u2156__u201C_((java.lang.String)(recoveredValue588));
                  com.spire.presentation.packages.sprrzaa recoveredValue590 = ((com.spire.presentation.packages.sprvfba)(recoveredValue587)).spr_u232E__u2504_((java.lang.String)(recoveredValue589));
                  com.spire.presentation.packages.sprsaba recoveredValue591 = (com.spire.presentation.packages.sprsaba)((java.lang.Object)(recoveredValue590));
                  com.spire.presentation.packages.sprsaba recoveredValue592 = recoveredValue591;
                  recoveredValue585 = (java.lang.Object)(recoveredValue592);
                  recoveredValue597 = (com.spire.presentation.packages.sprsaba)(recoveredValue592);
         recoveredValue598 = (com.spire.presentation.packages.sprsaba)(recoveredValue592);
                  break tryExitrecoveredValue586;
               } catch (com.spire.presentation.packages.sprcqq recoveredValue594) {
                  java.lang.Object recoveredValue595 = recoveredValue585;
                  com.spire.presentation.packages.spraqaa.spr_u232C__u25A4_((java.lang.Exception)(recoveredValue594));
                  recoveredValue597 = (com.spire.presentation.packages.sprsaba)((com.spire.presentation.packages.sprsaba)(recoveredValue595));
         recoveredValue598 = (com.spire.presentation.packages.sprsaba)((com.spire.presentation.packages.sprsaba)(recoveredValue595));
                  break tryExitrecoveredValue586;
               }
               }
               com.spire.presentation.packages.sprwvn recoveredValue819;
               com.spire.presentation.packages.spryaz recoveredValue820;
               com.spire.presentation.packages.spraoy recoveredValue821;
               java.util.ArrayList recoveredValue822;
               java.lang.Object recoveredValue823;
               java.lang.Object recoveredValue824;
               tryExitrecoveredValue599: {
         tryExitrecoveredValue600: {
         try {
                  if (recoveredValue598 == null) {
                     
                     break tryExitrecoveredValue600;
                  } else {
                     com.spire.presentation.packages.sprwvn recoveredValue603 = new com.spire.presentation.packages.sprwvn();
                     com.spire.presentation.packages.sprwvn recoveredValue604 = recoveredValue603;
                     com.spire.presentation.packages.sprtxba recoveredValue605 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
                     com.spire.presentation.packages.sprvky recoveredValue606 = ((com.spire.presentation.packages.sprtxba)(recoveredValue605)).spr_u2019_;
                     com.spire.presentation.packages.spryaz recoveredValue607 = ((com.spire.presentation.packages.sprvky)(recoveredValue606)).spr_u232B__u2122_();
                     com.spire.presentation.packages.spryaz recoveredValue608 = recoveredValue607;
                     com.spire.presentation.packages.sprtwr recoveredValue609 = ((com.spire.presentation.packages.spryaz)(recoveredValue607)).spr_u232D__u2556_((int)(1035));
                     java.lang.Class recoveredValue610 = com.spire.presentation.packages.spraoy.class;
                     java.lang.Object recoveredValue611 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue609), (java.lang.Class)(recoveredValue610));
                     com.spire.presentation.packages.spraoy recoveredValue612 = (com.spire.presentation.packages.spraoy)((java.lang.Object)(recoveredValue611));
                     com.spire.presentation.packages.spraoy recoveredValue613 = recoveredValue612;
                     if (recoveredValue612 == null) {
                        java.util.ArrayList recoveredValue615 = new java.util.ArrayList();
                        java.util.ArrayList recoveredValue616 = recoveredValue615;
                        boolean recoveredValue617 = ((java.util.ArrayList)(recoveredValue616)).addAll((java.util.Collection)(recoveredValue604));
                        com.spire.presentation.packages.sprtxba recoveredValue618 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
                        java.lang.Class recoveredValue619 = com.spire.presentation.packages.sprlzia.class;
                        java.lang.Object[] recoveredValue620 = com.spire.presentation.packages.sprovja.spr_u2509__u2444__uFEFF__u2014_((java.util.ArrayList)(recoveredValue616), (java.lang.Class)(recoveredValue619));
                        com.spire.presentation.packages.sprlzia[] recoveredValue621 = (com.spire.presentation.packages.sprlzia[])((java.lang.Object)(recoveredValue620));
                        com.spire.presentation.packages.sprlzia[] recoveredValue622 = (com.spire.presentation.packages.sprlzia[])((java.lang.Object)(recoveredValue621));
                        ((com.spire.presentation.packages.sprtxba)(recoveredValue618)).spr_u201D_ = recoveredValue622;
                        recoveredValue819 = (com.spire.presentation.packages.sprwvn)(recoveredValue604);
         recoveredValue820 = (com.spire.presentation.packages.spryaz)(recoveredValue608);
         recoveredValue821 = (com.spire.presentation.packages.spraoy)(recoveredValue613);
         recoveredValue822 = (java.util.ArrayList)(recoveredValue616);
         recoveredValue823 = (java.lang.Object)(recoveredValue556);
         recoveredValue824 = (java.lang.Object)(recoveredValue557);
                        break tryExitrecoveredValue599;
                     } else {
                        com.spire.presentation.packages.sprppaa recoveredValue624 = ((com.spire.presentation.packages.spraoy)(recoveredValue613)).spr_u2030__u2590_();
                        com.spire.presentation.packages.sprfqaa recoveredValue625 = ((com.spire.presentation.packages.sprppaa)(recoveredValue624)).spr_u2513__u25A2_();
                        if (recoveredValue625 == null) {
                           java.util.ArrayList recoveredValue627 = new java.util.ArrayList();
                           java.util.ArrayList recoveredValue628 = recoveredValue627;
                           boolean recoveredValue629 = ((java.util.ArrayList)(recoveredValue628)).addAll((java.util.Collection)(recoveredValue604));
                           com.spire.presentation.packages.sprtxba recoveredValue630 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
                           java.lang.Class recoveredValue631 = com.spire.presentation.packages.sprlzia.class;
                           java.lang.Object[] recoveredValue632 = com.spire.presentation.packages.sprovja.spr_u2509__u2444__uFEFF__u2014_((java.util.ArrayList)(recoveredValue628), (java.lang.Class)(recoveredValue631));
                           com.spire.presentation.packages.sprlzia[] recoveredValue633 = (com.spire.presentation.packages.sprlzia[])((java.lang.Object)(recoveredValue632));
                           com.spire.presentation.packages.sprlzia[] recoveredValue634 = (com.spire.presentation.packages.sprlzia[])((java.lang.Object)(recoveredValue633));
                           ((com.spire.presentation.packages.sprtxba)(recoveredValue630)).spr_u201D_ = recoveredValue634;
                           recoveredValue819 = (com.spire.presentation.packages.sprwvn)(recoveredValue604);
         recoveredValue820 = (com.spire.presentation.packages.spryaz)(recoveredValue608);
         recoveredValue821 = (com.spire.presentation.packages.spraoy)(recoveredValue613);
         recoveredValue822 = (java.util.ArrayList)(recoveredValue628);
         recoveredValue823 = (java.lang.Object)(recoveredValue556);
         recoveredValue824 = (java.lang.Object)(recoveredValue557);
                           break tryExitrecoveredValue599;
                        } else {
                           com.spire.presentation.packages.sprppaa recoveredValue636 = ((com.spire.presentation.packages.spraoy)(recoveredValue613)).spr_u2030__u2590_();
                           com.spire.presentation.packages.sprfqaa recoveredValue637 = ((com.spire.presentation.packages.sprppaa)(recoveredValue636)).spr_u2513__u25A2_();
                           com.spire.presentation.packages.sprfqaa recoveredValue638 = recoveredValue637;
                           int recoveredValue639 = 0;
                           int recoveredValue640 = 0;
                           int recoveredValue641 = (int)(recoveredValue639);
                           int recoveredValue642 = (int)(recoveredValue640);
                           java.lang.Object recoveredValue643 = (java.lang.Object)(recoveredValue556);
                           java.lang.Object recoveredValue644 = (java.lang.Object)(recoveredValue557);
                           int recoveredValue645 = (int)(0);
                           looprecoveredValue646: while (true) {
                              com.spire.presentation.packages.sprupaa recoveredValue647 = ((com.spire.presentation.packages.sprfqaa)(recoveredValue638)).spr_u21C7__u2018_();
                              int recoveredValue648 = ((com.spire.presentation.packages.sprupaa)(recoveredValue647)).size();
                              if (recoveredValue645 >= recoveredValue648) {
                                 java.util.ArrayList recoveredValue650 = new java.util.ArrayList();
                                 java.util.ArrayList recoveredValue651 = recoveredValue650;
                                 boolean recoveredValue652 = ((java.util.ArrayList)(recoveredValue651)).addAll((java.util.Collection)(recoveredValue604));
                                 com.spire.presentation.packages.sprtxba recoveredValue653 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
                                 java.lang.Class recoveredValue654 = com.spire.presentation.packages.sprlzia.class;
                                 java.lang.Object[] recoveredValue655 = com.spire.presentation.packages.sprovja.spr_u2509__u2444__uFEFF__u2014_((java.util.ArrayList)(recoveredValue651), (java.lang.Class)(recoveredValue654));
                                 com.spire.presentation.packages.sprlzia[] recoveredValue656 = (com.spire.presentation.packages.sprlzia[])((java.lang.Object)(recoveredValue655));
                                 com.spire.presentation.packages.sprlzia[] recoveredValue657 = (com.spire.presentation.packages.sprlzia[])((java.lang.Object)(recoveredValue656));
                                 ((com.spire.presentation.packages.sprtxba)(recoveredValue653)).spr_u201D_ = recoveredValue657;
                                 recoveredValue819 = (com.spire.presentation.packages.sprwvn)(recoveredValue604);
         recoveredValue820 = (com.spire.presentation.packages.spryaz)(recoveredValue608);
         recoveredValue821 = (com.spire.presentation.packages.spraoy)(recoveredValue613);
         recoveredValue822 = (java.util.ArrayList)(recoveredValue651);
         recoveredValue823 = (java.lang.Object)(recoveredValue643);
         recoveredValue824 = (java.lang.Object)(recoveredValue644);
                                 break tryExitrecoveredValue599;
                              } else {
                                 int recoveredValue659 = (int)(recoveredValue641);
                                 com.spire.presentation.packages.sprttaa recoveredValue798;
                                 com.spire.presentation.packages.sprttaa recoveredValue799;
                                 int recoveredValue800;
                                 int recoveredValue801;
                                 int recoveredValue802;
                                 java.lang.Object recoveredValue803;
                                 java.lang.Object recoveredValue804;
                                 tryExitrecoveredValue660: {
                           tryExitrecoveredValue661: {
                           try {
                                    com.spire.presentation.packages.sprupaa recoveredValue662 = ((com.spire.presentation.packages.sprfqaa)(recoveredValue638)).spr_u21C7__u2018_();
                                    java.lang.Object recoveredValue663 = ((com.spire.presentation.packages.sprupaa)(recoveredValue662)).get((int)(recoveredValue642));
                                    java.lang.Class recoveredValue664 = com.spire.presentation.packages.sprttaa.class;
                                    java.lang.Object recoveredValue665 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue663), (java.lang.Class)(recoveredValue664));
                                    com.spire.presentation.packages.sprttaa recoveredValue666 = (com.spire.presentation.packages.sprttaa)((java.lang.Object)(recoveredValue665));
                                    com.spire.presentation.packages.sprttaa recoveredValue667 = recoveredValue666;
                                    java.lang.Object recoveredValue668 = null;
                                    int recoveredValue669 = (recoveredValue642 + 1);
                                    com.spire.presentation.packages.sprupaa recoveredValue670 = ((com.spire.presentation.packages.sprfqaa)(recoveredValue638)).spr_u21C7__u2018_();
                                    int recoveredValue671 = ((com.spire.presentation.packages.sprupaa)(recoveredValue670)).size();
                                    com.spire.presentation.packages.sprttaa recoveredValue682;
                                    joinrecoveredValue672: {
                              if (recoveredValue669 >= recoveredValue671) {
                                       recoveredValue682 = (com.spire.presentation.packages.sprttaa)((com.spire.presentation.packages.sprttaa)(recoveredValue668));
                                       break joinrecoveredValue672;
                                    } else {
                                       com.spire.presentation.packages.sprupaa recoveredValue674 = ((com.spire.presentation.packages.sprfqaa)(recoveredValue638)).spr_u21C7__u2018_();
                                       int recoveredValue675 = (recoveredValue642 + 1);
                                       java.lang.Object recoveredValue676 = ((com.spire.presentation.packages.sprupaa)(recoveredValue674)).get((int)(recoveredValue675));
                                       java.lang.Class recoveredValue677 = com.spire.presentation.packages.sprttaa.class;
                                       java.lang.Object recoveredValue678 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue676), (java.lang.Class)(recoveredValue677));
                                       com.spire.presentation.packages.sprttaa recoveredValue679 = (com.spire.presentation.packages.sprttaa)((java.lang.Object)(recoveredValue678));
                                       com.spire.presentation.packages.sprttaa recoveredValue680 = recoveredValue679;
                                       recoveredValue682 = (com.spire.presentation.packages.sprttaa)(recoveredValue680);
                                       break joinrecoveredValue672;
                                    }
                                    }
                                    if (recoveredValue667 == null) {
                                       recoveredValue802 = (int)(recoveredValue641);
                           recoveredValue803 = (java.lang.Object)(recoveredValue667);
                           recoveredValue804 = (java.lang.Object)(recoveredValue682);
                                       break tryExitrecoveredValue661;
                                    } else {
                                       com.spire.presentation.packages.sprusaa recoveredValue684 = ((com.spire.presentation.packages.sprttaa)(recoveredValue667)).spr_u2507__u25A2_();
                                       int recoveredValue685 = ((com.spire.presentation.packages.sprusaa)(recoveredValue684)).spr_u2018_;
                                       int recoveredValue686 = recoveredValue685;
                                       com.spire.presentation.packages.sprusaa recoveredValue687 = ((com.spire.presentation.packages.sprttaa)(recoveredValue667)).spr_u2507__u25A2_();
                                       int recoveredValue688 = ((com.spire.presentation.packages.sprusaa)(recoveredValue687)).spr_u00A9_;
                                       int recoveredValue689 = recoveredValue688;
                                       int recoveredValue702;
                                       int recoveredValue703;
                                       joinrecoveredValue690: {
                                 if (recoveredValue688 != 0) {
                                          recoveredValue702 = (int)(recoveredValue689);
                                 recoveredValue703 = (int)(recoveredValue689);
                                          break joinrecoveredValue690;
                                       } else {
                                          if (recoveredValue682 == null) {
                                             byte[] recoveredValue692 = ((com.spire.presentation.packages.sprsaba)(recoveredValue597)).spr_u2534__u00AE_();
                                             int recoveredValue693 = recoveredValue692.length;
                                             int recoveredValue694 = (recoveredValue693 - recoveredValue686);
                                             int recoveredValue695 = recoveredValue694;
                                             recoveredValue702 = (int)(recoveredValue695);
                                 recoveredValue703 = (int)(recoveredValue695);
                                             break joinrecoveredValue690;
                                          } else {
                                             com.spire.presentation.packages.sprusaa recoveredValue697 = ((com.spire.presentation.packages.sprttaa)(recoveredValue682)).spr_u2507__u25A2_();
                                             int recoveredValue698 = ((com.spire.presentation.packages.sprusaa)(recoveredValue697)).spr_u2018_;
                                             int recoveredValue699 = (recoveredValue698 - recoveredValue686);
                                             int recoveredValue700 = recoveredValue699;
                                             recoveredValue702 = (int)(recoveredValue700);
                                 recoveredValue703 = (int)(recoveredValue699);
                                             break joinrecoveredValue690;
                                          }
                                       }
                                       }
                                       if (recoveredValue703 <= 0) {
                                          com.spire.presentation.packages.sprlzia recoveredValue704 = com.spire.presentation.packages.sprlzia.spr_u2026_;
                                          int recoveredValue705 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue604), (java.lang.Object)(recoveredValue704));
                                          recoveredValue798 = (com.spire.presentation.packages.sprttaa)(recoveredValue667);
                           recoveredValue799 = (com.spire.presentation.packages.sprttaa)(recoveredValue682);
                           recoveredValue800 = (int)(recoveredValue686);
                           recoveredValue801 = (int)(recoveredValue702);
                                          break tryExitrecoveredValue660;
                                       } else {
                                          com.spire.presentation.packages.sprusaa recoveredValue707 = ((com.spire.presentation.packages.sprttaa)(recoveredValue667)).spr_u2507__u25A2_();
                                          ((com.spire.presentation.packages.sprusaa)(recoveredValue707)).spr_u2018_ = recoveredValue641;
                                          byte[] recoveredValue708 = new byte[recoveredValue702];
                                          byte[] recoveredValue709 = recoveredValue708;
                                          byte[] recoveredValue710 = ((com.spire.presentation.packages.sprsaba)(recoveredValue597)).spr_u2534__u00AE_();
                                          int recoveredValue711 = recoveredValue709.length;
                                          java.lang.System.arraycopy((java.lang.Object)(recoveredValue710), (int)(recoveredValue686), (java.lang.Object)(recoveredValue709), (int)(0), (int)(recoveredValue711));
                                          com.spire.presentation.packages.sprpdja recoveredValue713 = new com.spire.presentation.packages.sprpdja((byte[])(recoveredValue709));
                                          com.spire.presentation.packages.sprpdja recoveredValue714 = recoveredValue713;
                                          int recoveredValue715 = (int)(recoveredValue641);
                                          com.spire.presentation.packages.sprujo recoveredValue785;
                                          com.spire.presentation.packages.spripaa recoveredValue786;
                                          int recoveredValue787;
                                          com.spire.presentation.packages.sprujo recoveredValue788;
                                          com.spire.presentation.packages.spripaa recoveredValue789;
                                          long recoveredValue790;
                                          tryExitrecoveredValue716: {
                                    tryExitrecoveredValue717: {
                                    try {
                                             com.spire.presentation.packages.sprujo recoveredValue719 = new com.spire.presentation.packages.sprujo((com.spire.presentation.packages.spreen)(recoveredValue714));
                                             com.spire.presentation.packages.sprujo recoveredValue720 = recoveredValue719;
                                             com.spire.presentation.packages.sprvyaa recoveredValue721 = com.spire.presentation.packages.sprlzaa.spr_u2554__u25A4_((java.lang.Object)(this), (com.spire.presentation.packages.sprujo)(recoveredValue720));
                                             java.lang.Class recoveredValue722 = com.spire.presentation.packages.spripaa.class;
                                             java.lang.Object recoveredValue723 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue721), (java.lang.Class)(recoveredValue722));
                                             com.spire.presentation.packages.spripaa recoveredValue724 = (com.spire.presentation.packages.spripaa)((java.lang.Object)(recoveredValue723));
                                             com.spire.presentation.packages.spripaa recoveredValue725 = recoveredValue724;
                                             if (recoveredValue724 != null) {
                                                ((com.spire.presentation.packages.spripaa)(recoveredValue725)).spr_u201D_ = recoveredValue641;
                                                long recoveredValue726 = java.lang.System.currentTimeMillis();
                                                long recoveredValue727 = recoveredValue726;
                                                if (recoveredValue642 == 176) {
                                                   com.spire.presentation.packages.sprtxba recoveredValue728 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
                                                   com.spire.presentation.packages.sprmy recoveredValue729 = ((com.spire.presentation.packages.sprtxba)(recoveredValue728)).spr_u2122_;
                                                   int recoveredValue730 = (recoveredValue642 + 1);
                                                   java.lang.Integer recoveredValue731 = java.lang.Integer.valueOf((int)(recoveredValue730));
                                                   com.spire.presentation.collections.ImageCollection recoveredValue732 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u258A__uFEFF__u2014_;
                                                   com.spire.presentation.drawing.IImageData recoveredValue733 = ((com.spire.presentation.collections.ImageCollection)(recoveredValue732)).spr_u2512__u3027_((com.spire.presentation.packages.spripaa)(recoveredValue725), (boolean)(((1 & 1) != 0)));
                                                   ((com.spire.presentation.packages.sprmy)(recoveredValue729)).spr_u2545__u00AC_((java.lang.Object)(recoveredValue731), (java.lang.Object)(recoveredValue733));
                                                   com.spire.presentation.packages.sprlzia recoveredValue737 = new com.spire.presentation.packages.sprlzia((byte[])((((com.spire.presentation.packages.sprusaa)((((com.spire.presentation.packages.sprttaa)(recoveredValue667)).spr_u2507__u25A2_()))).spr_u00B6_)));
                                                   int recoveredValue738 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue604), (java.lang.Object)(recoveredValue737));
                                                   com.spire.presentation.packages.sprusaa recoveredValue739 = ((com.spire.presentation.packages.sprttaa)(recoveredValue667)).spr_u2507__u25A2_();
                                                   int recoveredValue740 = ((com.spire.presentation.packages.spripaa)(recoveredValue725)).spr_u222B__u2518_();
                                                   ((com.spire.presentation.packages.sprusaa)(recoveredValue739)).spr_u00A9_ = recoveredValue740;
                                                   com.spire.presentation.packages.sprusaa recoveredValue741 = ((com.spire.presentation.packages.sprttaa)(recoveredValue667)).spr_u2507__u25A2_();
                                                   int recoveredValue742 = ((com.spire.presentation.packages.sprusaa)(recoveredValue741)).spr_u00A9_;
                                                   int recoveredValue743 = (recoveredValue641 + recoveredValue742);
                                                   int recoveredValue744 = recoveredValue743;
                                                   recoveredValue659 = (int)(recoveredValue744);
                                                   recoveredValue715 = (int)(recoveredValue744);
                                                   recoveredValue787 = (int)(recoveredValue744);
                                    recoveredValue788 = (com.spire.presentation.packages.sprujo)(recoveredValue720);
                                    recoveredValue789 = (com.spire.presentation.packages.spripaa)(recoveredValue725);
                                    recoveredValue790 = (long)(recoveredValue727);
                                                   break tryExitrecoveredValue717;
                                                } else {
                                                   if (recoveredValue642 != 181) {
                                                      com.spire.presentation.packages.sprtxba recoveredValue746 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
                                                      com.spire.presentation.packages.sprmy recoveredValue747 = ((com.spire.presentation.packages.sprtxba)(recoveredValue746)).spr_u2122_;
                                                      int recoveredValue748 = (recoveredValue642 + 1);
                                                      java.lang.Integer recoveredValue749 = java.lang.Integer.valueOf((int)(recoveredValue748));
                                                      com.spire.presentation.collections.ImageCollection recoveredValue750 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u258A__uFEFF__u2014_;
                                                      com.spire.presentation.drawing.IImageData recoveredValue751 = ((com.spire.presentation.collections.ImageCollection)(recoveredValue750)).spr_u2247__u3027_((com.spire.presentation.packages.spripaa)(recoveredValue725));
                                                      ((com.spire.presentation.packages.sprmy)(recoveredValue747)).spr_u2545__u00AC_((java.lang.Object)(recoveredValue749), (java.lang.Object)(recoveredValue751));
                                                      com.spire.presentation.packages.sprlzia recoveredValue755 = new com.spire.presentation.packages.sprlzia((byte[])((((com.spire.presentation.packages.sprusaa)((((com.spire.presentation.packages.sprttaa)(recoveredValue667)).spr_u2507__u25A2_()))).spr_u00B6_)));
                                                      int recoveredValue756 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue604), (java.lang.Object)(recoveredValue755));
                                                      com.spire.presentation.packages.sprusaa recoveredValue757 = ((com.spire.presentation.packages.sprttaa)(recoveredValue667)).spr_u2507__u25A2_();
                                                      int recoveredValue758 = ((com.spire.presentation.packages.spripaa)(recoveredValue725)).spr_u222B__u2518_();
                                                      ((com.spire.presentation.packages.sprusaa)(recoveredValue757)).spr_u00A9_ = recoveredValue758;
                                                      com.spire.presentation.packages.sprusaa recoveredValue759 = ((com.spire.presentation.packages.sprttaa)(recoveredValue667)).spr_u2507__u25A2_();
                                                      int recoveredValue760 = ((com.spire.presentation.packages.sprusaa)(recoveredValue759)).spr_u00A9_;
                                                      int recoveredValue761 = (recoveredValue641 + recoveredValue760);
                                                      int recoveredValue762 = recoveredValue761;
                                                      recoveredValue659 = (int)(recoveredValue762);
                                                      recoveredValue715 = (int)(recoveredValue762);
                                                      recoveredValue787 = (int)(recoveredValue762);
                                    recoveredValue788 = (com.spire.presentation.packages.sprujo)(recoveredValue720);
                                    recoveredValue789 = (com.spire.presentation.packages.spripaa)(recoveredValue725);
                                    recoveredValue790 = (long)(recoveredValue727);
                                                      break tryExitrecoveredValue717;
                                                   } else {
                                                      com.spire.presentation.packages.sprtxba recoveredValue764 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
                                                      com.spire.presentation.packages.sprmy recoveredValue765 = ((com.spire.presentation.packages.sprtxba)(recoveredValue764)).spr_u2122_;
                                                      int recoveredValue766 = (recoveredValue642 + 1);
                                                      java.lang.Integer recoveredValue767 = java.lang.Integer.valueOf((int)(recoveredValue766));
                                                      com.spire.presentation.collections.ImageCollection recoveredValue768 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u258A__uFEFF__u2014_;
                                                      com.spire.presentation.drawing.IImageData recoveredValue769 = ((com.spire.presentation.collections.ImageCollection)(recoveredValue768)).spr_u2512__u3027_((com.spire.presentation.packages.spripaa)(recoveredValue725), (boolean)(((1 & 1) != 0)));
                                                      ((com.spire.presentation.packages.sprmy)(recoveredValue765)).spr_u2545__u00AC_((java.lang.Object)(recoveredValue767), (java.lang.Object)(recoveredValue769));
                                                      com.spire.presentation.packages.sprlzia recoveredValue773 = new com.spire.presentation.packages.sprlzia((byte[])((((com.spire.presentation.packages.sprusaa)((((com.spire.presentation.packages.sprttaa)(recoveredValue667)).spr_u2507__u25A2_()))).spr_u00B6_)));
                                                      int recoveredValue774 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue604), (java.lang.Object)(recoveredValue773));
                                                      com.spire.presentation.packages.sprusaa recoveredValue775 = ((com.spire.presentation.packages.sprttaa)(recoveredValue667)).spr_u2507__u25A2_();
                                                      int recoveredValue776 = ((com.spire.presentation.packages.spripaa)(recoveredValue725)).spr_u222B__u2518_();
                                                      ((com.spire.presentation.packages.sprusaa)(recoveredValue775)).spr_u00A9_ = recoveredValue776;
                                                      com.spire.presentation.packages.sprusaa recoveredValue777 = ((com.spire.presentation.packages.sprttaa)(recoveredValue667)).spr_u2507__u25A2_();
                                                      int recoveredValue778 = ((com.spire.presentation.packages.sprusaa)(recoveredValue777)).spr_u00A9_;
                                                      int recoveredValue779 = (recoveredValue641 + recoveredValue778);
                                                      int recoveredValue780 = recoveredValue779;
                                                      recoveredValue659 = (int)(recoveredValue780);
                                                      recoveredValue715 = (int)(recoveredValue780);
                                                      recoveredValue787 = (int)(recoveredValue780);
                                    recoveredValue788 = (com.spire.presentation.packages.sprujo)(recoveredValue720);
                                    recoveredValue789 = (com.spire.presentation.packages.spripaa)(recoveredValue725);
                                    recoveredValue790 = (long)(recoveredValue727);
                                                      break tryExitrecoveredValue717;
                                                   }
                                                }
                                             } else {
                                                recoveredValue785 = (com.spire.presentation.packages.sprujo)(recoveredValue720);
                                    recoveredValue786 = (com.spire.presentation.packages.spripaa)(recoveredValue725);
                                                break tryExitrecoveredValue716;
                                             }
                                          } catch (java.lang.Throwable recoveredValue783) {
                                             int recoveredValue784 = recoveredValue715;
                                             if (recoveredValue714 == null) {
                                                throw recoveredValue783;
                                             } else {
                                                ((com.spire.presentation.packages.sprpdja)(recoveredValue714)).spr_u222C__uFEFF__u2014_();
                                                throw recoveredValue783;
                                             }
                                          }
                                          }
                                          if (recoveredValue714 == null) {
                                             recoveredValue802 = (int)(recoveredValue787);
                           recoveredValue803 = (java.lang.Object)(recoveredValue667);
                           recoveredValue804 = (java.lang.Object)(recoveredValue682);
                                             break tryExitrecoveredValue661;
                                          } else {
                                             ((com.spire.presentation.packages.sprpdja)(recoveredValue714)).spr_u222C__uFEFF__u2014_();
                                             recoveredValue802 = (int)(recoveredValue787);
                           recoveredValue803 = (java.lang.Object)(recoveredValue667);
                           recoveredValue804 = (java.lang.Object)(recoveredValue682);
                                             break tryExitrecoveredValue661;
                                          }
                                    
                                          }
                                          if (recoveredValue714 == null) {
                                             recoveredValue802 = (int)(recoveredValue641);
                           recoveredValue803 = (java.lang.Object)(recoveredValue667);
                           recoveredValue804 = (java.lang.Object)(recoveredValue682);
                                             break tryExitrecoveredValue661;
                                          } else {
                                             ((com.spire.presentation.packages.sprpdja)(recoveredValue714)).spr_u222C__uFEFF__u2014_();
                                             recoveredValue802 = (int)(recoveredValue641);
                           recoveredValue803 = (java.lang.Object)(recoveredValue667);
                           recoveredValue804 = (java.lang.Object)(recoveredValue682);
                                             break tryExitrecoveredValue661;
                                          }
                                       }
                                    }
                                 } catch (java.lang.Exception recoveredValue795) {
                                    int recoveredValue796 = recoveredValue659;
                                    recoveredValue802 = (int)(recoveredValue796);
                           recoveredValue803 = (java.lang.Object)(recoveredValue795);
                           recoveredValue804 = (java.lang.Object)(recoveredValue644);
                                    break tryExitrecoveredValue661;
                                 }
                                 }
                                 int recoveredValue805 = recoveredValue642 + (1);
                                 int recoveredValue806 = (int)(recoveredValue802);
                                 int recoveredValue807 = (int)(recoveredValue805);
                                 java.lang.Object recoveredValue808 = (java.lang.Object)(recoveredValue803);
                                 java.lang.Object recoveredValue809 = (java.lang.Object)(recoveredValue804);
                                 int recoveredValue810 = (int)(recoveredValue805);
                                 recoveredValue641 = recoveredValue806;
                                 recoveredValue642 = recoveredValue807;
                                 recoveredValue643 = recoveredValue808;
                                 recoveredValue644 = recoveredValue809;
                                 recoveredValue645 = recoveredValue810;
                                 continue looprecoveredValue646;
                           
                                 }
                                 int recoveredValue811 = recoveredValue642 + (1);
                                 int recoveredValue812 = (int)(recoveredValue641);
                                 int recoveredValue813 = (int)(recoveredValue811);
                                 java.lang.Object recoveredValue814 = (java.lang.Object)(recoveredValue798);
                                 java.lang.Object recoveredValue815 = (java.lang.Object)(recoveredValue799);
                                 int recoveredValue816 = (int)(recoveredValue811);
                                 recoveredValue641 = recoveredValue812;
                                 recoveredValue642 = recoveredValue813;
                                 recoveredValue643 = recoveredValue814;
                                 recoveredValue644 = recoveredValue815;
                                 recoveredValue645 = recoveredValue816;
                                 continue looprecoveredValue646;
                              }
                           }
                        }
                     }
                  }
               } catch (com.spire.presentation.packages.sprcqq recoveredValue817) {
                  com.spire.presentation.packages.spraqaa.spr_u232C__u25A4_((java.lang.Exception)(recoveredValue817));
                  
                  break tryExitrecoveredValue600;
               }
               }
               com.spire.presentation.packages.sprtxba recoveredValue825 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
               com.spire.presentation.packages.sprvky recoveredValue826 = ((com.spire.presentation.packages.sprtxba)(recoveredValue825)).spr_u2019_;
               com.spire.presentation.packages.spryaz recoveredValue827 = ((com.spire.presentation.packages.sprvky)(recoveredValue826)).spr_u232B__u2122_();
               com.spire.presentation.packages.sprjsy recoveredValue828 = ((com.spire.presentation.packages.spryaz)(recoveredValue827)).spr_u2532__u2590_();
               com.spire.presentation.packages.sprtwr recoveredValue829 = ((com.spire.presentation.packages.sprjsy)(recoveredValue828)).spr_u232D__u2556_((int)(5000));
               java.lang.Class recoveredValue830 = com.spire.presentation.packages.sprusy.class;
               java.lang.Object recoveredValue831 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue829), (java.lang.Class)(recoveredValue830));
               com.spire.presentation.packages.sprusy recoveredValue832 = (com.spire.presentation.packages.sprusy)((java.lang.Object)(recoveredValue831));
               com.spire.presentation.packages.sprusy recoveredValue833 = recoveredValue832;
               java.lang.Object recoveredValue874;
               com.spire.presentation.packages.sprtwr recoveredValue875;
               java.lang.Object recoveredValue876;
               java.lang.Object recoveredValue877;
               joinrecoveredValue834: {
         if (recoveredValue832 == null) {
                  recoveredValue874 = (java.lang.Object)(recoveredValue551);
         recoveredValue875 = (com.spire.presentation.packages.sprtwr)(recoveredValue552);
         recoveredValue876 = (java.lang.Object)(recoveredValue553);
         recoveredValue877 = (java.lang.Object)(recoveredValue556);
                  break joinrecoveredValue834;
               } else {
                  java.lang.String recoveredValue836 = "\u0014e\u0014j\u001bnr";
                  java.lang.String recoveredValue837 = com.spire.presentation.packages.sprfke.spr_u2156__u201C_((java.lang.String)(recoveredValue836));
                  com.spire.presentation.packages.sprqpy recoveredValue838 = ((com.spire.presentation.packages.sprusy)(recoveredValue833)).spr_u258D__u2587_((java.lang.String)(recoveredValue837));
                  com.spire.presentation.packages.sprqpy recoveredValue839 = recoveredValue838;
                  if (recoveredValue838 == null) {
                     recoveredValue874 = (java.lang.Object)(recoveredValue839);
         recoveredValue875 = (com.spire.presentation.packages.sprtwr)(recoveredValue552);
         recoveredValue876 = (java.lang.Object)(recoveredValue553);
         recoveredValue877 = (java.lang.Object)(recoveredValue556);
                     break joinrecoveredValue834;
                  } else {
                     com.spire.presentation.packages.sprets recoveredValue841 = ((com.spire.presentation.packages.sprqpy)(recoveredValue839)).spr_u2530__u258F_();
                     if (recoveredValue841 == null) {
                        recoveredValue874 = (java.lang.Object)(recoveredValue839);
         recoveredValue875 = (com.spire.presentation.packages.sprtwr)(recoveredValue552);
         recoveredValue876 = (java.lang.Object)(recoveredValue553);
         recoveredValue877 = (java.lang.Object)(recoveredValue556);
                        break joinrecoveredValue834;
                     } else {
                        com.spire.presentation.packages.sprets recoveredValue843 = ((com.spire.presentation.packages.sprqpy)(recoveredValue839)).spr_u2530__u258F_();
                        com.spire.presentation.packages.sprtwr recoveredValue844 = ((com.spire.presentation.packages.sprets)(recoveredValue843)).spr_u232D__u2556_((int)(2040));
                        java.lang.Class recoveredValue845 = com.spire.presentation.packages.sprgcz.class;
                        java.lang.Object recoveredValue846 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue844), (java.lang.Class)(recoveredValue845));
                        com.spire.presentation.packages.sprgcz recoveredValue847 = (com.spire.presentation.packages.sprgcz)((java.lang.Object)(recoveredValue846));
                        com.spire.presentation.packages.sprgcz recoveredValue848 = recoveredValue847;
                        if (recoveredValue847 == null) {
                           recoveredValue874 = (java.lang.Object)(recoveredValue839);
         recoveredValue875 = (com.spire.presentation.packages.sprtwr)(recoveredValue848);
         recoveredValue876 = (java.lang.Object)(recoveredValue553);
         recoveredValue877 = (java.lang.Object)(recoveredValue556);
                           break joinrecoveredValue834;
                        } else {
                           com.spire.presentation.packages.sprwvn recoveredValue850 = ((com.spire.presentation.packages.sprrys)(recoveredValue848)).spr_u2031_;
                           com.spire.presentation.packages.sprwvn recoveredValue851 = recoveredValue850;
                           int recoveredValue852 = 0;
                           java.util.Iterator recoveredValue853 = ((java.lang.Iterable)(recoveredValue851)).iterator();
                           java.util.Iterator recoveredValue854 = recoveredValue853;
                           int recoveredValue855 = (int)(recoveredValue852);
                           java.lang.Object recoveredValue856 = (java.lang.Object)(recoveredValue556);
                           java.util.Iterator recoveredValue857 = (java.util.Iterator)(recoveredValue853);
                           looprecoveredValue858: while (true) {
                              boolean recoveredValue859 = ((java.util.Iterator)(recoveredValue857)).hasNext();
                              if ((recoveredValue859 ? 1 : 0) == 0) {
                                 recoveredValue874 = (java.lang.Object)(recoveredValue839);
         recoveredValue875 = (com.spire.presentation.packages.sprtwr)(recoveredValue848);
         recoveredValue876 = (java.lang.Object)(recoveredValue851);
         recoveredValue877 = (java.lang.Object)(recoveredValue856);
                                 break joinrecoveredValue834;
                              } else {
                                 java.lang.Object recoveredValue861 = ((java.util.Iterator)(recoveredValue854)).next();
                                 com.spire.presentation.packages.sprouy recoveredValue862 = (com.spire.presentation.packages.sprouy)((java.lang.Object)(recoveredValue861));
                                 com.spire.presentation.packages.sprouy recoveredValue863 = recoveredValue862;
                                 com.spire.presentation.packages.sprtxba recoveredValue864 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
                                 com.spire.presentation.packages.sprmy recoveredValue865 = ((com.spire.presentation.packages.sprtxba)(recoveredValue864)).spr_u203C_;
                                 java.lang.Integer recoveredValue866 = java.lang.Integer.valueOf((int)(recoveredValue855));
                                 com.spire.presentation.collections.ImageCollection recoveredValue867 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u258A__uFEFF__u2014_;
                                 int recoveredValue868 = recoveredValue855 + (1);
                                 com.spire.presentation.packages.spripaa recoveredValue869 = ((com.spire.presentation.packages.sprouy)(recoveredValue863)).spr_u2529__u2545_();
                                 com.spire.presentation.drawing.IImageData recoveredValue870 = ((com.spire.presentation.collections.ImageCollection)(recoveredValue867)).spr_u2247__u3027_((com.spire.presentation.packages.spripaa)(recoveredValue869));
                                 ((com.spire.presentation.packages.sprmy)(recoveredValue865)).spr_u2545__u00AC_((java.lang.Object)(recoveredValue866), (java.lang.Object)(recoveredValue870));
                                 int recoveredValue871 = (int)(recoveredValue868);
                                 java.lang.Object recoveredValue872 = (java.lang.Object)(recoveredValue863);
                                 java.util.Iterator recoveredValue873 = (java.util.Iterator)(recoveredValue854);
                                 recoveredValue855 = recoveredValue871;
                                 recoveredValue856 = recoveredValue872;
                                 recoveredValue857 = recoveredValue873;
                                 continue looprecoveredValue858;
                              }
                           }
                        }
                     }
                  }
               }
               }
               com.spire.presentation.packages.sprtxba recoveredValue878 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
               com.spire.presentation.packages.sprvky recoveredValue879 = ((com.spire.presentation.packages.sprtxba)(recoveredValue878)).spr_u2019_;
               com.spire.presentation.packages.spryaz recoveredValue880 = ((com.spire.presentation.packages.sprvky)(recoveredValue879)).spr_u232B__u2122_();
               com.spire.presentation.packages.sprgxy recoveredValue881 = ((com.spire.presentation.packages.spryaz)(recoveredValue880)).spr_u2585__u258F_();
               com.spire.presentation.packages.sprgyy recoveredValue882 = ((com.spire.presentation.packages.sprgxy)(recoveredValue881)).spr_u2583__u251E_();
               com.spire.presentation.packages.sprgyy recoveredValue883 = recoveredValue882;
               com.spire.presentation.packages.sprwvn recoveredValue885 = new com.spire.presentation.packages.sprwvn();
               com.spire.presentation.packages.sprwvn recoveredValue886 = recoveredValue885;
               int recoveredValue887 = 0;
               int recoveredValue889 = (int)(recoveredValue887);
               int recoveredValue890 = (int)(0);
               int recoveredValue910;
               loopExitrecoveredValue888: {
         looprecoveredValue891: while (true) {
                  com.spire.presentation.packages.sprwvn recoveredValue892 = ((com.spire.presentation.packages.sprrys)(recoveredValue883)).spr_u2031_;
                  int recoveredValue893 = ((com.spire.presentation.packages.sprwvn)(recoveredValue892)).size();
                  if (recoveredValue890 >= recoveredValue893) {
                     recoveredValue910 = (int)(recoveredValue889);
                     break loopExitrecoveredValue888;
                  } else {
                     com.spire.presentation.packages.sprwvn recoveredValue895 = ((com.spire.presentation.packages.sprrys)(recoveredValue883)).spr_u2031_;
                     java.lang.Object recoveredValue896 = ((com.spire.presentation.packages.sprwvn)(recoveredValue895)).get((int)(recoveredValue889));
                     boolean recoveredValue897 = ((java.lang.Object)(recoveredValue896) instanceof com.spire.presentation.packages.sprqdz);
                     joinrecoveredValue898: {
               if ((recoveredValue897 ? 1 : 0) == 0) {
                        
                        break joinrecoveredValue898;
                     } else {
                        com.spire.presentation.TextFont recoveredValue904 = new com.spire.presentation.TextFont((com.spire.presentation.packages.sprqdz)(((com.spire.presentation.packages.sprqdz)((java.lang.Object)((((com.spire.presentation.packages.sprwvn)((((com.spire.presentation.packages.sprrys)(recoveredValue883)).spr_u2031_))).get((int)(recoveredValue889))))))));
                        int recoveredValue905 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue886), (java.lang.Object)(recoveredValue904));
                        
                        break joinrecoveredValue898;
                     }
                     }
                     int recoveredValue907 = recoveredValue889 + (1);
                     int recoveredValue908 = (int)(recoveredValue907);
                     int recoveredValue909 = (int)(recoveredValue907);
                     recoveredValue889 = recoveredValue908;
                     recoveredValue890 = recoveredValue909;
                     continue looprecoveredValue891;
                  }
               }
               }
               java.util.ArrayList recoveredValue912 = new java.util.ArrayList();
               java.util.ArrayList recoveredValue913 = recoveredValue912;
               boolean recoveredValue914 = ((java.util.ArrayList)(recoveredValue913)).addAll((java.util.Collection)(recoveredValue886));
               com.spire.presentation.packages.sprtxba recoveredValue915 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
               java.lang.Class recoveredValue916 = com.spire.presentation.TextFont.class;
               java.lang.Object[] recoveredValue917 = com.spire.presentation.packages.sprovja.spr_u2509__u2444__uFEFF__u2014_((java.util.ArrayList)(recoveredValue913), (java.lang.Class)(recoveredValue916));
               com.spire.presentation.TextFont[] recoveredValue918 = (com.spire.presentation.TextFont[])((java.lang.Object)(recoveredValue917));
               com.spire.presentation.TextFont[] recoveredValue919 = (com.spire.presentation.TextFont[])((java.lang.Object)(recoveredValue918));
               ((com.spire.presentation.packages.sprtxba)(recoveredValue915)).spr_u00A7_ = recoveredValue919;
               com.spire.presentation.TextStyle recoveredValue920 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u2509_;
               com.spire.presentation.packages.sprtxba recoveredValue921 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
               com.spire.presentation.packages.spryaz recoveredValue922 = ((com.spire.presentation.packages.sprtxba)(recoveredValue921)).spr_u2031_;
               com.spire.presentation.packages.sprgxy recoveredValue923 = ((com.spire.presentation.packages.spryaz)(recoveredValue922)).spr_u2585__u258F_();
               com.spire.presentation.packages.sprszaa recoveredValue924 = com.spire.presentation.packages.sprszaa.spr_u203C_;
               com.spire.presentation.packages.sprioy recoveredValue925 = ((com.spire.presentation.packages.sprgxy)(recoveredValue923)).spr_u2521__u258F_((com.spire.presentation.packages.sprszaa)(recoveredValue924));
               com.spire.presentation.packages.sprtxba recoveredValue926 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
               ((com.spire.presentation.TextStyle)(recoveredValue920)).spr_u257A__u3028_((com.spire.presentation.packages.sprioy)(recoveredValue925), (com.spire.presentation.packages.sprtxba)(recoveredValue926));
               com.spire.presentation.packages.sprtxba recoveredValue927 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
               com.spire.presentation.packages.sprvky recoveredValue928 = ((com.spire.presentation.packages.sprtxba)(recoveredValue927)).spr_u2019_;
               com.spire.presentation.packages.sprwvn recoveredValue929 = ((com.spire.presentation.packages.sprvky)(recoveredValue928)).spr_u251A__u2590_();
               com.spire.presentation.packages.sprwvn recoveredValue930 = recoveredValue929;
               int recoveredValue931 = 0;
               int recoveredValue933 = (int)(recoveredValue931);
               java.lang.Object recoveredValue934 = (java.lang.Object)(recoveredValue877);
               java.lang.Object recoveredValue935 = (java.lang.Object)(recoveredValue557);
               int recoveredValue936 = (int)(0);
               int recoveredValue992;
               java.lang.Object recoveredValue993;
               java.lang.Object recoveredValue994;
               loopExitrecoveredValue932: {
         looprecoveredValue937: while (true) {
                  int recoveredValue938 = ((com.spire.presentation.packages.sprwvn)(recoveredValue930)).size();
                  if (recoveredValue936 >= recoveredValue938) {
                     recoveredValue992 = (int)(recoveredValue933);
         recoveredValue993 = (java.lang.Object)(recoveredValue934);
         recoveredValue994 = (java.lang.Object)(recoveredValue935);
                     break loopExitrecoveredValue932;
                  } else {
                     java.lang.Object recoveredValue940 = null;
                     java.lang.Object recoveredValue941 = ((com.spire.presentation.packages.sprwvn)(recoveredValue930)).get((int)(recoveredValue933));
                     com.spire.presentation.packages.sprljy recoveredValue942 = (com.spire.presentation.packages.sprljy)((java.lang.Object)(recoveredValue941));
                     com.spire.presentation.packages.sprljy recoveredValue943 = recoveredValue942;
                     com.spire.presentation.packages.sprgoca[] recoveredValue944 = new com.spire.presentation.packages.sprgoca[1];
                     ((java.lang.Object[])(recoveredValue944))[0] = recoveredValue940;
                     com.spire.presentation.packages.sprgoca[] recoveredValue945 = recoveredValue944;
                     com.spire.presentation.packages.sprwmca recoveredValue948 = new com.spire.presentation.packages.sprwmca((com.spire.presentation.packages.sprrbca)(this), (com.spire.presentation.packages.sprljy)(recoveredValue943), (com.spire.presentation.packages.sprtxba)((((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_)), (com.spire.presentation.packages.sprgoca[])(recoveredValue945));
                     com.spire.presentation.packages.sprwmca recoveredValue949 = recoveredValue948;
                     com.spire.presentation.packages.sprgoca recoveredValue950 = recoveredValue945[0];
                     com.spire.presentation.packages.sprgoca recoveredValue951 = recoveredValue950;
                     com.spire.presentation.packages.sprtxba recoveredValue952 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
                     com.spire.presentation.packages.spryaz recoveredValue953 = ((com.spire.presentation.packages.sprtxba)(recoveredValue952)).spr_u2031_;
                     int recoveredValue954 = ((com.spire.presentation.packages.sprljy)(recoveredValue943)).spr_u2521__u2543_();
                     long recoveredValue955 = (long)(recoveredValue954);
                     com.spire.presentation.packages.sprwvn recoveredValue956 = ((com.spire.presentation.packages.spryaz)(recoveredValue953)).spr_u2594__u2588_((long)(recoveredValue955));
                     com.spire.presentation.packages.sprwvn recoveredValue957 = recoveredValue956;
                     java.lang.Object recoveredValue958 = ((com.spire.presentation.packages.sprwvn)(recoveredValue956)).get((int)(0));
                     com.spire.presentation.packages.sprqjy recoveredValue959 = (com.spire.presentation.packages.sprqjy)((java.lang.Object)(recoveredValue958));
                     com.spire.presentation.packages.sprqjy recoveredValue960 = recoveredValue959;
                     java.lang.Class recoveredValue961 = com.spire.presentation.packages.spraky.class;
                     com.spire.presentation.packages.sprtwr recoveredValue962 = ((com.spire.presentation.packages.sprqjy)(recoveredValue959)).spr_u2519__u2590_((java.lang.Class)(recoveredValue961));
                     com.spire.presentation.packages.spraky recoveredValue963 = (com.spire.presentation.packages.spraky)((java.lang.Object)(recoveredValue962));
                     com.spire.presentation.packages.spraky recoveredValue964 = recoveredValue963;
                     long recoveredValue965 = ((com.spire.presentation.packages.spraky)(recoveredValue964)).spr_u25A1__u2541_();
                     long recoveredValue966 = (recoveredValue965 & 4294967295L);
                     ((com.spire.presentation.packages.sprwmca)(recoveredValue949)).spr_uFE34__u2154_((long)(recoveredValue966));
                     com.spire.presentation.packages.sprtxba recoveredValue967 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
                     long recoveredValue968 = ((com.spire.presentation.packages.sprwmca)(recoveredValue949)).getSlideID();
                     long recoveredValue969 = (recoveredValue968 & 4294967295L);
                     ((com.spire.presentation.packages.sprtxba)(recoveredValue967)).spr_u215F__u2153_((long)(recoveredValue969), (com.spire.presentation.packages.sprgoca)(recoveredValue951));
                     long recoveredValue970 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u2519_;
                     long recoveredValue971 = (recoveredValue970 & 4294967295L);
                     long recoveredValue972 = ((com.spire.presentation.packages.spraky)(recoveredValue964)).spr_u25A1__u2541_();
                     long recoveredValue973 = (recoveredValue972 & 4294967295L);
                     int recoveredValue974 = (recoveredValue971 > recoveredValue973 ? 1 : recoveredValue971 == recoveredValue973 ? 0 : -1);
                     joinrecoveredValue975: {
               if (recoveredValue974 >= 0) {
                        
                        break joinrecoveredValue975;
                     } else {
                        long recoveredValue977 = ((com.spire.presentation.packages.spraky)(recoveredValue964)).spr_u25A1__u2541_();
                        long recoveredValue978 = (recoveredValue977 & 4294967295L);
                        ((com.spire.presentation.packages.sprrbca)(this)).spr_u2519_ = recoveredValue978;
                        
                        break joinrecoveredValue975;
                     }
                     }
                     com.spire.presentation.collections.MasterSlideCollection recoveredValue980 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u2243_;
                     int recoveredValue981 = ((com.spire.presentation.collections.MasterSlideCollection)(recoveredValue980)).spr_u25A2__u2109_((com.spire.presentation.packages.sprwmca)(recoveredValue949));
                     ((com.spire.presentation.packages.sprwmca)(recoveredValue949)).spr_u2157__u3028_((com.spire.presentation.packages.sprgoca)(recoveredValue951));
                     com.spire.presentation.packages.sprtxba recoveredValue982 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
                     com.spire.presentation.packages.sprvky recoveredValue983 = ((com.spire.presentation.packages.sprtxba)(recoveredValue982)).spr_u2019_;
                     int recoveredValue984 = recoveredValue933 + (1);
                     long recoveredValue985 = ((com.spire.presentation.packages.sprwmca)(recoveredValue949)).getSlideID();
                     com.spire.presentation.packages.sprijy recoveredValue986 = ((com.spire.presentation.packages.sprvky)(recoveredValue983)).spr_u2247__u2588_((long)(recoveredValue985));
                     com.spire.presentation.packages.sprijy recoveredValue987 = recoveredValue986;
                     int recoveredValue988 = (int)(recoveredValue984);
                     java.lang.Object recoveredValue989 = (java.lang.Object)(recoveredValue951);
                     java.lang.Object recoveredValue990 = (java.lang.Object)(recoveredValue943);
                     int recoveredValue991 = (int)(recoveredValue984);
                     recoveredValue933 = recoveredValue988;
                     recoveredValue934 = recoveredValue989;
                     recoveredValue935 = recoveredValue990;
                     recoveredValue936 = recoveredValue991;
                     continue looprecoveredValue937;
                  }
               }
               }
               com.spire.presentation.collections.MasterSlideCollection recoveredValue995 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u2243_;
               int recoveredValue996 = ((com.spire.presentation.collections.MasterSlideCollection)(recoveredValue995)).getCount();
               com.spire.presentation.MasterTheme recoveredValue1009;
               joinrecoveredValue997: {
         if (recoveredValue996 <= 0) {
                  com.spire.presentation.MasterTheme recoveredValue999 = new com.spire.presentation.MasterTheme((com.spire.presentation.packages.sprrbca)(this));
                  recoveredValue1009 = (com.spire.presentation.MasterTheme)(recoveredValue999);
                  break joinrecoveredValue997;
               } else {
                  com.spire.presentation.collections.MasterSlideCollection recoveredValue1001 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u2243_;
                  com.spire.presentation.IMasterSlide recoveredValue1002 = ((com.spire.presentation.collections.MasterSlideCollection)(recoveredValue1001)).get((int)(0));
                  java.lang.Class recoveredValue1003 = com.spire.presentation.packages.sprwmca.class;
                  java.lang.Object recoveredValue1004 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue1002), (java.lang.Class)(recoveredValue1003));
                  com.spire.presentation.packages.sprwmca recoveredValue1005 = (com.spire.presentation.packages.sprwmca)((java.lang.Object)(recoveredValue1004));
                  com.spire.presentation.Theme recoveredValue1006 = ((com.spire.presentation.packages.sprwmca)(recoveredValue1005)).getTheme();
                  com.spire.presentation.MasterTheme recoveredValue1007 = (com.spire.presentation.MasterTheme)((java.lang.Object)(recoveredValue1006));
                  recoveredValue1009 = (com.spire.presentation.MasterTheme)(recoveredValue1007);
                  break joinrecoveredValue997;
               }
               }
               ((com.spire.presentation.packages.sprrbca)(this)).spr_u251F_ = recoveredValue1009;
               com.spire.presentation.packages.sprtxba recoveredValue1010 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
               com.spire.presentation.packages.sprvky recoveredValue1011 = ((com.spire.presentation.packages.sprtxba)(recoveredValue1010)).spr_u2019_;
               com.spire.presentation.packages.sprwvn recoveredValue1012 = ((com.spire.presentation.packages.sprvky)(recoveredValue1011)).spr_u257D__u258F_();
               com.spire.presentation.packages.sprwvn recoveredValue1013 = recoveredValue1012;
               int recoveredValue1014 = ((com.spire.presentation.packages.sprwvn)(recoveredValue1012)).size();
               long[] recoveredValue1015 = new long[recoveredValue1014];
               long[] recoveredValue1016 = recoveredValue1015;
               int recoveredValue1017 = 0;
               int recoveredValue1019 = (int)(recoveredValue1017);
               int recoveredValue1020 = (int)(0);
               int recoveredValue1044;
               loopExitrecoveredValue1018: {
         looprecoveredValue1021: while (true) {
                  int recoveredValue1022 = ((com.spire.presentation.packages.sprwvn)(recoveredValue1013)).size();
                  if (recoveredValue1020 >= recoveredValue1022) {
                     recoveredValue1044 = (int)(recoveredValue1019);
                     break loopExitrecoveredValue1018;
                  } else {
                     java.lang.Object recoveredValue1024 = ((com.spire.presentation.packages.sprwvn)(recoveredValue1013)).get((int)(recoveredValue1019));
                     com.spire.presentation.packages.sprgly recoveredValue1025 = (com.spire.presentation.packages.sprgly)((java.lang.Object)(recoveredValue1024));
                     com.spire.presentation.packages.sprgly recoveredValue1026 = recoveredValue1025;
                     com.spire.presentation.packages.sprtxba recoveredValue1027 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
                     com.spire.presentation.packages.spryaz recoveredValue1028 = ((com.spire.presentation.packages.sprtxba)(recoveredValue1027)).spr_u2031_;
                     int recoveredValue1029 = ((com.spire.presentation.packages.sprgly)(recoveredValue1026)).spr_u2521__u2543_();
                     long recoveredValue1030 = (long)(recoveredValue1029);
                     com.spire.presentation.packages.sprwvn recoveredValue1031 = ((com.spire.presentation.packages.spryaz)(recoveredValue1028)).spr_u2594__u2588_((long)(recoveredValue1030));
                     com.spire.presentation.packages.sprwvn recoveredValue1032 = recoveredValue1031;
                     java.lang.Object recoveredValue1033 = ((com.spire.presentation.packages.sprwvn)(recoveredValue1031)).get((int)(0));
                     com.spire.presentation.packages.sprqjy recoveredValue1034 = (com.spire.presentation.packages.sprqjy)((java.lang.Object)(recoveredValue1033));
                     com.spire.presentation.packages.sprqjy recoveredValue1035 = recoveredValue1034;
                     java.lang.Class recoveredValue1036 = com.spire.presentation.packages.spraky.class;
                     com.spire.presentation.packages.sprtwr recoveredValue1037 = ((com.spire.presentation.packages.sprqjy)(recoveredValue1034)).spr_u2519__u2590_((java.lang.Class)(recoveredValue1036));
                     com.spire.presentation.packages.spraky recoveredValue1038 = (com.spire.presentation.packages.spraky)((java.lang.Object)(recoveredValue1037));
                     com.spire.presentation.packages.spraky recoveredValue1039 = recoveredValue1038;
                     long recoveredValue1040 = ((com.spire.presentation.packages.spraky)(recoveredValue1039)).spr_u25A1__u2541_();
                     int recoveredValue1041 = recoveredValue1019 + (1);
                     recoveredValue1016[recoveredValue1019] = recoveredValue1040;
                     int recoveredValue1042 = (int)(recoveredValue1041);
                     int recoveredValue1043 = (int)(recoveredValue1041);
                     recoveredValue1019 = recoveredValue1042;
                     recoveredValue1020 = recoveredValue1043;
                     continue looprecoveredValue1021;
                  }
               }
               }
               int recoveredValue1045 = 0;
               int recoveredValue1047 = (int)(recoveredValue1045);
               int recoveredValue1048 = (int)(0);
               int recoveredValue1088;
               loopExitrecoveredValue1046: {
         looprecoveredValue1049: while (true) {
                  int recoveredValue1050 = ((com.spire.presentation.packages.sprwvn)(recoveredValue1013)).size();
                  if (recoveredValue1048 >= recoveredValue1050) {
                     recoveredValue1088 = (int)(recoveredValue1047);
                     break loopExitrecoveredValue1046;
                  } else {
                     java.lang.Object recoveredValue1052 = ((com.spire.presentation.packages.sprwvn)(recoveredValue1013)).get((int)(recoveredValue1047));
                     com.spire.presentation.packages.sprgly recoveredValue1053 = (com.spire.presentation.packages.sprgly)((java.lang.Object)(recoveredValue1052));
                     com.spire.presentation.packages.sprgly recoveredValue1054 = recoveredValue1053;
                     long recoveredValue1055 = recoveredValue1016[recoveredValue1047];
                     long recoveredValue1056 = (recoveredValue1055 & 4294967295L);
                     long recoveredValue1057 = (recoveredValue1056 & 2147483648L);
                     int recoveredValue1058 = (recoveredValue1057 > 0L ? 1 : recoveredValue1057 == 0L ? 0 : -1);
                     joinrecoveredValue1059: {
               if (recoveredValue1058 == 0) {
                        
                        break joinrecoveredValue1059;
                     } else {
                        long recoveredValue1061 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u2519_;
                        long recoveredValue1062 = (recoveredValue1061 & 4294967295L);
                        long recoveredValue1063 = recoveredValue1016[recoveredValue1047];
                        long recoveredValue1064 = (recoveredValue1063 & 4294967295L);
                        int recoveredValue1065 = (recoveredValue1062 > recoveredValue1064 ? 1 : recoveredValue1062 == recoveredValue1064 ? 0 : -1);
                        joinrecoveredValue1066: {
                  if (recoveredValue1065 >= 0) {
                           
                           break joinrecoveredValue1066;
                        } else {
                           long recoveredValue1068 = recoveredValue1016[recoveredValue1047];
                           ((com.spire.presentation.packages.sprrbca)(this)).spr_u2519_ = recoveredValue1068;
                           
                           break joinrecoveredValue1066;
                        }
                        }
                        java.lang.Object recoveredValue1070 = null;
                        com.spire.presentation.packages.sprgoca[] recoveredValue1071 = new com.spire.presentation.packages.sprgoca[1];
                        ((java.lang.Object[])(recoveredValue1071))[0] = recoveredValue1070;
                        com.spire.presentation.packages.sprgoca[] recoveredValue1072 = recoveredValue1071;
                        com.spire.presentation.packages.sprzlca recoveredValue1075 = new com.spire.presentation.packages.sprzlca((com.spire.presentation.packages.sprrbca)(this), (com.spire.presentation.packages.sprgly)(recoveredValue1054), (com.spire.presentation.packages.sprtxba)((((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_)), (com.spire.presentation.packages.sprgoca[])(recoveredValue1072));
                        com.spire.presentation.packages.sprzlca recoveredValue1076 = recoveredValue1075;
                        ((com.spire.presentation.packages.sprzlca)(recoveredValue1076)).spr_u2019_ = ((1 & 1) != 0);
                        com.spire.presentation.packages.sprgoca recoveredValue1077 = recoveredValue1072[0];
                        com.spire.presentation.packages.sprgoca recoveredValue1078 = recoveredValue1077;
                        long recoveredValue1079 = recoveredValue1016[recoveredValue1047];
                        ((com.spire.presentation.packages.sprzlca)(recoveredValue1076)).spr_uFE34__u2154_((long)(recoveredValue1079));
                        com.spire.presentation.packages.sprtxba recoveredValue1080 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
                        long recoveredValue1081 = ((com.spire.presentation.packages.sprzlca)(recoveredValue1076)).getSlideID();
                        ((com.spire.presentation.packages.sprtxba)(recoveredValue1080)).spr_u215F__u2153_((long)(recoveredValue1081), (com.spire.presentation.packages.sprgoca)(recoveredValue1078));
                        com.spire.presentation.packages.sprmlba recoveredValue1082 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u2522_;
                        int recoveredValue1083 = ((com.spire.presentation.packages.sprmlba)(recoveredValue1082)).spr_u3020__u2109_((com.spire.presentation.packages.sprzlca)(recoveredValue1076));
                        ((com.spire.presentation.packages.sprzlca)(recoveredValue1076)).spr_u2157__u3028_((com.spire.presentation.packages.sprgoca)(recoveredValue1078));
                        
                        break joinrecoveredValue1059;
                     }
                     }
                     int recoveredValue1085 = recoveredValue1047 + (1);
                     int recoveredValue1086 = (int)(recoveredValue1085);
                     int recoveredValue1087 = (int)(recoveredValue1085);
                     recoveredValue1047 = recoveredValue1086;
                     recoveredValue1048 = recoveredValue1087;
                     continue looprecoveredValue1049;
                  }
               }
               }
               long recoveredValue1089 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u2519_;
               long recoveredValue1090 = (recoveredValue1089 + 1L);
               ((com.spire.presentation.packages.sprrbca)(this)).spr_u2519_ = recoveredValue1090;
               int recoveredValue1091 = 0;
               int recoveredValue1093 = (int)(recoveredValue1091);
               int recoveredValue1094 = (int)(0);
               int recoveredValue1144;
               loopExitrecoveredValue1092: {
         looprecoveredValue1095: while (true) {
                  int recoveredValue1096 = ((com.spire.presentation.packages.sprwvn)(recoveredValue1013)).size();
                  if (recoveredValue1094 >= recoveredValue1096) {
                     recoveredValue1144 = (int)(recoveredValue1093);
                     break loopExitrecoveredValue1092;
                  } else {
                     java.lang.Object recoveredValue1098 = ((com.spire.presentation.packages.sprwvn)(recoveredValue1013)).get((int)(recoveredValue1093));
                     com.spire.presentation.packages.sprgly recoveredValue1099 = (com.spire.presentation.packages.sprgly)((java.lang.Object)(recoveredValue1098));
                     com.spire.presentation.packages.sprgly recoveredValue1100 = recoveredValue1099;
                     long recoveredValue1101 = recoveredValue1016[recoveredValue1093];
                     long recoveredValue1102 = (recoveredValue1101 & 4294967295L);
                     long recoveredValue1103 = (recoveredValue1102 & 2147483648L);
                     int recoveredValue1104 = (recoveredValue1103 > 0L ? 1 : recoveredValue1103 == 0L ? 0 : -1);
                     joinrecoveredValue1105: {
               if (recoveredValue1104 != 0) {
                        
                        break joinrecoveredValue1105;
                     } else {
                        long recoveredValue1107 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u2515_;
                        long recoveredValue1108 = (recoveredValue1107 & 4294967295L);
                        long recoveredValue1109 = recoveredValue1016[recoveredValue1093];
                        long recoveredValue1110 = (recoveredValue1109 & 4294967295L);
                        int recoveredValue1111 = (recoveredValue1108 > recoveredValue1110 ? 1 : recoveredValue1108 == recoveredValue1110 ? 0 : -1);
                        joinrecoveredValue1112: {
                  if (recoveredValue1111 >= 0) {
                           
                           break joinrecoveredValue1112;
                        } else {
                           long recoveredValue1114 = recoveredValue1016[recoveredValue1093];
                           ((com.spire.presentation.packages.sprrbca)(this)).spr_u2515_ = recoveredValue1114;
                           
                           break joinrecoveredValue1112;
                        }
                        }
                        java.lang.Object recoveredValue1116 = null;
                        com.spire.presentation.packages.sprgoca[] recoveredValue1117 = new com.spire.presentation.packages.sprgoca[1];
                        ((java.lang.Object[])(recoveredValue1117))[0] = recoveredValue1116;
                        com.spire.presentation.packages.sprgoca[] recoveredValue1118 = recoveredValue1117;
                        com.spire.presentation.packages.sprnwba recoveredValue1121 = new com.spire.presentation.packages.sprnwba((com.spire.presentation.packages.sprrbca)(this), (com.spire.presentation.packages.sprgly)(recoveredValue1100), (com.spire.presentation.packages.sprtxba)((((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_)), (com.spire.presentation.packages.sprgoca[])(recoveredValue1118));
                        com.spire.presentation.packages.sprnwba recoveredValue1122 = recoveredValue1121;
                        com.spire.presentation.packages.sprgoca recoveredValue1123 = recoveredValue1118[0];
                        com.spire.presentation.packages.sprgoca recoveredValue1124 = recoveredValue1123;
                        long recoveredValue1125 = recoveredValue1016[recoveredValue1093];
                        ((com.spire.presentation.packages.sprnwba)(recoveredValue1122)).spr_uFE34__u2154_((long)(recoveredValue1125));
                        com.spire.presentation.packages.sprtxba recoveredValue1126 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
                        long recoveredValue1127 = ((com.spire.presentation.packages.sprnwba)(recoveredValue1122)).getSlideID();
                        ((com.spire.presentation.packages.sprtxba)(recoveredValue1126)).spr_u215F__u2153_((long)(recoveredValue1127), (com.spire.presentation.packages.sprgoca)(recoveredValue1124));
                        com.spire.presentation.collections.SlideCollection recoveredValue1128 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u00B6_;
                        int recoveredValue1129 = ((com.spire.presentation.collections.SlideCollection)(recoveredValue1128)).spr_u2505__u3004_((com.spire.presentation.packages.sprnwba)(recoveredValue1122));
                        com.spire.presentation.packages.sprtxba recoveredValue1130 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
                        com.spire.presentation.packages.sprvky recoveredValue1131 = ((com.spire.presentation.packages.sprtxba)(recoveredValue1130)).spr_u2019_;
                        long recoveredValue1132 = ((com.spire.presentation.packages.sprnwba)(recoveredValue1122)).getSlideID();
                        com.spire.presentation.packages.sprijy recoveredValue1133 = ((com.spire.presentation.packages.sprvky)(recoveredValue1131)).spr_u2247__u2588_((long)(recoveredValue1132));
                        com.spire.presentation.packages.sprijy recoveredValue1134 = recoveredValue1133;
                        joinrecoveredValue1135: {
                  if (recoveredValue1134 == null) {
                           
                           break joinrecoveredValue1135;
                        } else {
                           com.spire.presentation.NotesSlide recoveredValue1138 = new com.spire.presentation.NotesSlide((com.spire.presentation.packages.sprnwba)(recoveredValue1122), (com.spire.presentation.packages.sprijy)(recoveredValue1134), (com.spire.presentation.packages.sprgoca)(recoveredValue1124));
                           ((com.spire.presentation.packages.sprnwba)(recoveredValue1122)).spr_u21C7__u2153_((com.spire.presentation.NotesSlide)(recoveredValue1138));
                           
                           break joinrecoveredValue1135;
                        }
                        }
                        ((com.spire.presentation.packages.sprnwba)(recoveredValue1122)).spr_u2157__u3028_((com.spire.presentation.packages.sprgoca)(recoveredValue1124));
                        
                        break joinrecoveredValue1105;
                     }
                     }
                     int recoveredValue1141 = recoveredValue1093 + (1);
                     int recoveredValue1142 = (int)(recoveredValue1141);
                     int recoveredValue1143 = (int)(recoveredValue1141);
                     recoveredValue1093 = recoveredValue1142;
                     recoveredValue1094 = recoveredValue1143;
                     continue looprecoveredValue1095;
                  }
               }
               }
               long recoveredValue1145 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u2515_;
               long recoveredValue1146 = (recoveredValue1145 + 1L);
               ((com.spire.presentation.packages.sprrbca)(this)).spr_u2515_ = recoveredValue1146;
               com.spire.presentation.collections.SlideCollection recoveredValue1147 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u00B6_;
               int recoveredValue1148 = ((com.spire.presentation.collections.SlideCollection)(recoveredValue1147)).getCount();
               com.spire.presentation.packages.sprnwba[] recoveredValue1149 = new com.spire.presentation.packages.sprnwba[recoveredValue1148];
               com.spire.presentation.packages.sprnwba[] recoveredValue1150 = recoveredValue1149;
               int recoveredValue1151 = 0;
               com.spire.presentation.packages.sprtxba recoveredValue1152 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
               com.spire.presentation.packages.spryaz recoveredValue1153 = ((com.spire.presentation.packages.sprtxba)(recoveredValue1152)).spr_u2031_;
               com.spire.presentation.packages.sprnty recoveredValue1154 = ((com.spire.presentation.packages.spryaz)(recoveredValue1153)).spr_u2522__u258F_();
               int recoveredValue1187;
               joinrecoveredValue1155: {
         if (recoveredValue1154 == null) {
                  recoveredValue1187 = (int)(recoveredValue1151);
                  break joinrecoveredValue1155;
               } else {
                  com.spire.presentation.packages.sprtxba recoveredValue1157 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
                  com.spire.presentation.packages.spryaz recoveredValue1158 = ((com.spire.presentation.packages.sprtxba)(recoveredValue1157)).spr_u2031_;
                  com.spire.presentation.packages.sprnty recoveredValue1159 = ((com.spire.presentation.packages.spryaz)(recoveredValue1158)).spr_u2522__u258F_();
                  com.spire.presentation.packages.sprwvn recoveredValue1160 = ((com.spire.presentation.packages.sprnty)(recoveredValue1159)).spr_u203C_;
                  java.util.Iterator recoveredValue1161 = ((java.lang.Iterable)(recoveredValue1160)).iterator();
                  java.util.Iterator recoveredValue1162 = recoveredValue1161;
                  int recoveredValue1163 = (int)(recoveredValue1151);
                  looprecoveredValue1164: while (true) {
                     boolean recoveredValue1165 = ((java.util.Iterator)(recoveredValue1162)).hasNext();
                     if ((recoveredValue1165 ? 1 : 0) == 0) {
                        recoveredValue1187 = (int)(recoveredValue1163);
                        break joinrecoveredValue1155;
                     } else {
                        java.lang.Object recoveredValue1167 = ((java.util.Iterator)(recoveredValue1162)).next();
                        com.spire.presentation.packages.sprqjy recoveredValue1168 = (com.spire.presentation.packages.sprqjy)((java.lang.Object)(recoveredValue1167));
                        com.spire.presentation.packages.sprqjy recoveredValue1169 = recoveredValue1168;
                        java.lang.Class recoveredValue1170 = com.spire.presentation.packages.spraky.class;
                        com.spire.presentation.packages.sprtwr recoveredValue1171 = ((com.spire.presentation.packages.sprqjy)(recoveredValue1168)).spr_u2519__u2590_((java.lang.Class)(recoveredValue1170));
                        java.lang.Class recoveredValue1172 = com.spire.presentation.packages.spraky.class;
                        java.lang.Object recoveredValue1173 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue1171), (java.lang.Class)(recoveredValue1172));
                        com.spire.presentation.packages.spraky recoveredValue1174 = (com.spire.presentation.packages.spraky)((java.lang.Object)(recoveredValue1173));
                        com.spire.presentation.packages.spraky recoveredValue1175 = recoveredValue1174;
                        if (recoveredValue1174 == null) {
                           int recoveredValue1176 = (int)(recoveredValue1163);
                           recoveredValue1163 = recoveredValue1176;
                           continue looprecoveredValue1164;
                        } else {
                           long recoveredValue1177 = ((com.spire.presentation.packages.spraky)(recoveredValue1175)).spr_u25A1__u2541_();
                           long recoveredValue1178 = (recoveredValue1177 & 4294967295L);
                           int recoveredValue1179 = (recoveredValue1178 > 256L ? 1 : recoveredValue1178 == 256L ? 0 : -1);
                           if (recoveredValue1179 < 0) {
                              int recoveredValue1180 = (int)(recoveredValue1163);
                              recoveredValue1163 = recoveredValue1180;
                              continue looprecoveredValue1164;
                           } else {
                              com.spire.presentation.packages.sprtxba recoveredValue1181 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
                              int recoveredValue1182 = recoveredValue1163 + (1);
                              long recoveredValue1183 = ((com.spire.presentation.packages.spraky)(recoveredValue1175)).spr_u25A1__u2541_();
                              com.spire.presentation.ActiveSlide recoveredValue1184 = ((com.spire.presentation.packages.sprtxba)(recoveredValue1181)).spr_u2013__u2153_((long)(recoveredValue1183));
                              com.spire.presentation.packages.sprnwba recoveredValue1185 = (com.spire.presentation.packages.sprnwba)((java.lang.Object)(recoveredValue1184));
                              ((java.lang.Object[])(recoveredValue1150))[recoveredValue1163] = recoveredValue1185;
                              int recoveredValue1186 = (int)(recoveredValue1182);
                              recoveredValue1163 = recoveredValue1186;
                              continue looprecoveredValue1164;
                           }
                        }
                     }
                  }
               }
               }
               com.spire.presentation.collections.SlideCollection recoveredValue1188 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u00B6_;
               ((com.spire.presentation.collections.SlideCollection)(recoveredValue1188)).spr_u224C__u3004_((int)(0), (com.spire.presentation.packages.sprnwba[])(recoveredValue1150));
               com.spire.presentation.packages.sprtxba recoveredValue1189 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
               com.spire.presentation.packages.spryaz recoveredValue1190 = ((com.spire.presentation.packages.sprtxba)(recoveredValue1189)).spr_u2031_;
               com.spire.presentation.packages.sprydz recoveredValue1191 = ((com.spire.presentation.packages.spryaz)(recoveredValue1190)).spr_u25D1__u2588_();
               com.spire.presentation.packages.sprydz recoveredValue1192 = recoveredValue1191;
               java.lang.Object recoveredValue1193 = null;
               com.spire.presentation.packages.sprtxba recoveredValue1194 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
               com.spire.presentation.packages.sprtpaa recoveredValue1195 = ((com.spire.presentation.packages.sprtxba)(recoveredValue1194)).spr_u2018_;
               com.spire.presentation.packages.sprrsaa recoveredValue1196 = ((com.spire.presentation.packages.sprtpaa)(recoveredValue1195)).spr_u250E__u25A4_();
               java.lang.Object recoveredValue1609;
               joinrecoveredValue1197: {
         if (recoveredValue1196 == null) {
                  recoveredValue1609 = (java.lang.Object)((java.lang.Object)(recoveredValue1193));
                  break joinrecoveredValue1197;
               } else {
                  com.spire.presentation.packages.sprtxba recoveredValue1199 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
                  com.spire.presentation.packages.sprtpaa recoveredValue1200 = ((com.spire.presentation.packages.sprtxba)(recoveredValue1199)).spr_u2018_;
                  com.spire.presentation.packages.sprrsaa recoveredValue1201 = ((com.spire.presentation.packages.sprtpaa)(recoveredValue1200)).spr_u250E__u25A4_();
                  com.spire.presentation.packages.spragp recoveredValue1202 = ((com.spire.presentation.packages.sprrsaa)(recoveredValue1201)).spr_u25A5__u251F_();
                  java.util.Iterator recoveredValue1203 = ((java.lang.Iterable)(recoveredValue1202)).iterator();
                  java.util.Iterator recoveredValue1204 = recoveredValue1203;
                  java.lang.Object recoveredValue1205 = (java.lang.Object)((java.lang.Object)(recoveredValue1193));
                  looprecoveredValue1206: while (true) {
                     boolean recoveredValue1207 = ((java.util.Iterator)(recoveredValue1204)).hasNext();
                     if ((recoveredValue1207 ? 1 : 0) == 0) {
                        recoveredValue1609 = (java.lang.Object)((java.lang.Object)(recoveredValue1205));
                        break joinrecoveredValue1197;
                     } else {
                        java.lang.Object recoveredValue1209 = ((java.util.Iterator)(recoveredValue1204)).next();
                        com.spire.presentation.packages.sprnyja recoveredValue1210 = (com.spire.presentation.packages.sprnyja)((java.lang.Object)(recoveredValue1209));
                        com.spire.presentation.packages.sprnyja recoveredValue1211 = recoveredValue1210;
                        java.lang.Object recoveredValue1212 = ((com.spire.presentation.packages.sprnyja)(recoveredValue1210)).getValue();
                        boolean recoveredValue1213 = ((java.lang.Object)(recoveredValue1212) instanceof com.spire.presentation.packages.sprvsaa);
                        if ((recoveredValue1213 ? 1 : 0) == 0) {
                           java.lang.Object recoveredValue1214 = (java.lang.Object)((java.lang.Object)(recoveredValue1205));
                           recoveredValue1205 = recoveredValue1214;
                           continue looprecoveredValue1206;
                        } else {
                           java.lang.Object recoveredValue1215 = ((com.spire.presentation.packages.sprnyja)(recoveredValue1211)).getValue();
                           com.spire.presentation.packages.sprvsaa recoveredValue1216 = (com.spire.presentation.packages.sprvsaa)((java.lang.Object)(recoveredValue1215));
                           com.spire.presentation.packages.sprvsaa recoveredValue1217 = recoveredValue1216;
                           if (recoveredValue1192 == null) {
                              java.lang.Object recoveredValue1289;
                              tryExitrecoveredValue1218: {
                        try {
                                 com.spire.presentation.packages.spragp recoveredValue1220 = new com.spire.presentation.packages.spragp();
                                 com.spire.presentation.packages.spragp recoveredValue1221 = recoveredValue1220;
                                 com.spire.presentation.packages.sprtxba recoveredValue1222 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
                                 com.spire.presentation.packages.sprvky recoveredValue1223 = ((com.spire.presentation.packages.sprtxba)(recoveredValue1222)).spr_u2019_;
                                 com.spire.presentation.packages.sprvky recoveredValue1224 = recoveredValue1223;
                                 int recoveredValue1225 = 0;
                                 int recoveredValue1226 = (int)(recoveredValue1225);
                                 int recoveredValue1227 = (int)(0);
                                 looprecoveredValue1228: while (true) {
                                    com.spire.presentation.packages.sprwvn recoveredValue1229 = ((com.spire.presentation.packages.sprrys)(recoveredValue1224)).spr_u2031_;
                                    int recoveredValue1230 = ((com.spire.presentation.packages.sprwvn)(recoveredValue1229)).size();
                                    if (recoveredValue1227 >= recoveredValue1230) {
                                       com.spire.presentation.packages.sprtxba recoveredValue1231 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
                                       com.spire.presentation.packages.sprvky recoveredValue1232 = ((com.spire.presentation.packages.sprtxba)(recoveredValue1231)).spr_u2019_;
                                       com.spire.presentation.packages.spryaz recoveredValue1233 = ((com.spire.presentation.packages.sprvky)(recoveredValue1232)).spr_u232B__u2122_();
                                       com.spire.presentation.packages.spraoy recoveredValue1234 = ((com.spire.presentation.packages.spryaz)(recoveredValue1233)).spr_u252D__u258F_();
                                       com.spire.presentation.packages.sprppaa recoveredValue1235 = ((com.spire.presentation.packages.spraoy)(recoveredValue1234)).spr_u2030__u2590_();
                                       com.spire.presentation.packages.sprkpaa recoveredValue1236 = ((com.spire.presentation.packages.sprppaa)(recoveredValue1235)).spr_u257E__u25A2_();
                                       com.spire.presentation.packages.sprkpaa recoveredValue1237 = recoveredValue1236;
                                       int recoveredValue1238 = ((com.spire.presentation.packages.spragp)(recoveredValue1221)).size();
                                       ((com.spire.presentation.packages.sprkpaa)(recoveredValue1237)).spr_u2109__u25A4_((int)(recoveredValue1238));
                                       int recoveredValue1239 = 0;
                                       int recoveredValue1240 = (int)(recoveredValue1239);
                                       looprecoveredValue1241: while (true) {
                                          com.spire.presentation.packages.sprwvn recoveredValue1242 = ((com.spire.presentation.packages.sprkpaa)(recoveredValue1237)).spr_u2581__u25A4_();
                                          int recoveredValue1243 = ((com.spire.presentation.packages.sprwvn)(recoveredValue1242)).size();
                                          if (recoveredValue1240 >= recoveredValue1243) {
                                             recoveredValue1289 = (java.lang.Object)(recoveredValue1221);
                                             break tryExitrecoveredValue1218;
                                          } else {
                                             com.spire.presentation.packages.sprwvn recoveredValue1245 = ((com.spire.presentation.packages.sprkpaa)(recoveredValue1237)).spr_u2581__u25A4_();
                                             java.lang.Object recoveredValue1246 = ((com.spire.presentation.packages.sprwvn)(recoveredValue1245)).get((int)(recoveredValue1240));
                                             java.lang.Class recoveredValue1247 = com.spire.presentation.packages.sprjuaa.class;
                                             java.lang.Object recoveredValue1248 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue1246), (java.lang.Class)(recoveredValue1247));
                                             com.spire.presentation.packages.sprjuaa recoveredValue1249 = (com.spire.presentation.packages.sprjuaa)((java.lang.Object)(recoveredValue1248));
                                             com.spire.presentation.packages.sprjuaa recoveredValue1250 = recoveredValue1249;
                                             if (recoveredValue1249 == null) {
                                                int recoveredValue1251 = recoveredValue1240 + (1);
                                                int recoveredValue1252 = (int)(recoveredValue1251);
                                                recoveredValue1240 = recoveredValue1252;
                                                continue looprecoveredValue1241;
                                             } else {
                                                int recoveredValue1253 = ((com.spire.presentation.packages.sprjuaa)(recoveredValue1250)).spr_u2031_;
                                                if (recoveredValue1253 == 0) {
                                                   int recoveredValue1254 = recoveredValue1240 + (1);
                                                   int recoveredValue1255 = (int)(recoveredValue1254);
                                                   recoveredValue1240 = recoveredValue1255;
                                                   continue looprecoveredValue1241;
                                                } else {
                                                   int recoveredValue1256 = ((com.spire.presentation.packages.sprjuaa)(recoveredValue1250)).spr_u2031_;
                                                   java.lang.Integer recoveredValue1257 = java.lang.Integer.valueOf((int)(recoveredValue1256));
                                                   boolean recoveredValue1258 = ((com.spire.presentation.packages.spragp)(recoveredValue1221)).spr_u215F__u00AC_((java.lang.Object)(recoveredValue1257));
                                                   if ((recoveredValue1258 ? 1 : 0) != 0) {
                                                      int recoveredValue1259 = recoveredValue1240 + (1);
                                                      int recoveredValue1260 = (int)(recoveredValue1259);
                                                      recoveredValue1240 = recoveredValue1260;
                                                      continue looprecoveredValue1241;
                                                   } else {
                                                      ((com.spire.presentation.packages.sprjuaa)(recoveredValue1250)).spr_u2031_ = 0;
                                                      int recoveredValue1261 = recoveredValue1240 + (1);
                                                      int recoveredValue1262 = (int)(recoveredValue1261);
                                                      recoveredValue1240 = recoveredValue1262;
                                                      continue looprecoveredValue1241;
                                                   }
                                                }
                                             }
                                          }
                                       }
                                    } else {
                                       com.spire.presentation.packages.sprwvn recoveredValue1263 = ((com.spire.presentation.packages.sprrys)(recoveredValue1224)).spr_u2031_;
                                       java.lang.Object recoveredValue1264 = ((com.spire.presentation.packages.sprwvn)(recoveredValue1263)).get((int)(recoveredValue1226));
                                       java.lang.Class recoveredValue1265 = com.spire.presentation.packages.sprrys.class;
                                       java.lang.Object recoveredValue1266 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue1264), (java.lang.Class)(recoveredValue1265));
                                       com.spire.presentation.packages.sprrys recoveredValue1267 = (com.spire.presentation.packages.sprrys)((java.lang.Object)(recoveredValue1266));
                                       com.spire.presentation.packages.sprrys recoveredValue1268 = recoveredValue1267;
                                       if (recoveredValue1267 == null) {
                                          int recoveredValue1269 = recoveredValue1226 + (1);
                                          int recoveredValue1270 = (int)(recoveredValue1269);
                                          int recoveredValue1271 = (int)(recoveredValue1269);
                                          recoveredValue1226 = recoveredValue1270;
                                          recoveredValue1227 = recoveredValue1271;
                                          continue looprecoveredValue1228;
                                       } else {
                                          com.spire.presentation.packages.sprtwr recoveredValue1272 = ((com.spire.presentation.packages.sprrys)(recoveredValue1268)).spr_u232D__u2556_((int)(1036));
                                          java.lang.Class recoveredValue1273 = com.spire.presentation.packages.sprnjy.class;
                                          java.lang.Object recoveredValue1274 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue1272), (java.lang.Class)(recoveredValue1273));
                                          com.spire.presentation.packages.sprnjy recoveredValue1275 = (com.spire.presentation.packages.sprnjy)((java.lang.Object)(recoveredValue1274));
                                          com.spire.presentation.packages.sprnjy recoveredValue1276 = recoveredValue1275;
                                          if (recoveredValue1275 == null) {
                                             int recoveredValue1277 = recoveredValue1226 + (1);
                                             int recoveredValue1278 = (int)(recoveredValue1277);
                                             int recoveredValue1279 = (int)(recoveredValue1277);
                                             recoveredValue1226 = recoveredValue1278;
                                             recoveredValue1227 = recoveredValue1279;
                                             continue looprecoveredValue1228;
                                          } else {
                                             com.spire.presentation.packages.sprmzaa recoveredValue1280 = ((com.spire.presentation.packages.sprnjy)(recoveredValue1276)).spr_u2030__u2590_();
                                             int recoveredValue1281 = ((com.spire.presentation.packages.sprmzaa)(recoveredValue1280)).spr_u2122__u2589_();
                                             int recoveredValue1282 = recoveredValue1281;
                                             java.lang.Integer recoveredValue1283 = java.lang.Integer.valueOf((int)(recoveredValue1281));
                                             ((com.spire.presentation.packages.spragp)(recoveredValue1221)).spr_u257A__u00AC_((java.lang.Object)(recoveredValue1283), (java.lang.Object)(null));
                                             int recoveredValue1284 = recoveredValue1226 + (1);
                                             int recoveredValue1285 = (int)(recoveredValue1284);
                                             int recoveredValue1286 = (int)(recoveredValue1284);
                                             recoveredValue1226 = recoveredValue1285;
                                             recoveredValue1227 = recoveredValue1286;
                                             continue looprecoveredValue1228;
                                          }
                                       }
                                    }
                                 }
                              } catch (com.spire.presentation.packages.sprcqq recoveredValue1287) {
                                 com.spire.presentation.packages.spraqaa.spr_u232C__u25A4_((java.lang.Exception)(recoveredValue1287));
                                 recoveredValue1289 = (java.lang.Object)(recoveredValue1287);
                                 break tryExitrecoveredValue1218;
                              }
                              }
                              com.spire.presentation.packages.sprmzba recoveredValue1291 = new com.spire.presentation.packages.sprmzba((com.spire.presentation.packages.sprrbca)(this));
                              ((com.spire.presentation.packages.sprrbca)(this)).spr_u233B_ = recoveredValue1291;
                              int recoveredValue1292 = 0;
                              int recoveredValue1293 = (int)(recoveredValue1292);
                              int recoveredValue1294 = (int)(0);
                              looprecoveredValue1295: while (true) {
                                 com.spire.presentation.packages.sprtxba recoveredValue1296 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
                                 com.spire.presentation.packages.sprwvn recoveredValue1297 = ((com.spire.presentation.packages.sprtxba)(recoveredValue1296)).spr_u00AE_;
                                 int recoveredValue1298 = ((com.spire.presentation.packages.sprwvn)(recoveredValue1297)).size();
                                 if (recoveredValue1294 >= recoveredValue1298) {
                                    com.spire.presentation.packages.sprtxba recoveredValue1299 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
                                    ((com.spire.presentation.packages.sprtxba)(recoveredValue1299)).spr_u203C_ = null;
                                    return;
                                 } else {
                                    com.spire.presentation.packages.sprtxba recoveredValue1300 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
                                    com.spire.presentation.packages.sprwvn recoveredValue1301 = ((com.spire.presentation.packages.sprtxba)(recoveredValue1300)).spr_u00AE_;
                                    java.lang.Object recoveredValue1302 = ((com.spire.presentation.packages.sprwvn)(recoveredValue1301)).get((int)(recoveredValue1293));
                                    com.spire.presentation.ClickHyperlink recoveredValue1303 = (com.spire.presentation.ClickHyperlink)((java.lang.Object)(recoveredValue1302));
                                    com.spire.presentation.packages.sprtxba recoveredValue1304 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
                                    int recoveredValue1305 = recoveredValue1293 + (1);
                                    com.spire.presentation.collections.SlideCollection recoveredValue1306 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u250A__u3181_();
                                    ((com.spire.presentation.ClickHyperlink)(recoveredValue1303)).spr_u2513__u2157_((com.spire.presentation.packages.sprtxba)(recoveredValue1304), (com.spire.presentation.collections.SlideCollection)(recoveredValue1306));
                                    int recoveredValue1307 = (int)(recoveredValue1305);
                                    int recoveredValue1308 = (int)(recoveredValue1305);
                                    recoveredValue1293 = recoveredValue1307;
                                    recoveredValue1294 = recoveredValue1308;
                                    continue looprecoveredValue1295;
                                 }
                              }
                           } else {
                              if (recoveredValue1217 == null) {
                                 java.lang.Object recoveredValue1380;
                                 tryExitrecoveredValue1309: {
                           try {
                                    com.spire.presentation.packages.spragp recoveredValue1311 = new com.spire.presentation.packages.spragp();
                                    com.spire.presentation.packages.spragp recoveredValue1312 = recoveredValue1311;
                                    com.spire.presentation.packages.sprtxba recoveredValue1313 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
                                    com.spire.presentation.packages.sprvky recoveredValue1314 = ((com.spire.presentation.packages.sprtxba)(recoveredValue1313)).spr_u2019_;
                                    com.spire.presentation.packages.sprvky recoveredValue1315 = recoveredValue1314;
                                    int recoveredValue1316 = 0;
                                    int recoveredValue1317 = (int)(recoveredValue1316);
                                    int recoveredValue1318 = (int)(0);
                                    looprecoveredValue1319: while (true) {
                                       com.spire.presentation.packages.sprwvn recoveredValue1320 = ((com.spire.presentation.packages.sprrys)(recoveredValue1315)).spr_u2031_;
                                       int recoveredValue1321 = ((com.spire.presentation.packages.sprwvn)(recoveredValue1320)).size();
                                       if (recoveredValue1318 >= recoveredValue1321) {
                                          com.spire.presentation.packages.sprtxba recoveredValue1322 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
                                          com.spire.presentation.packages.sprvky recoveredValue1323 = ((com.spire.presentation.packages.sprtxba)(recoveredValue1322)).spr_u2019_;
                                          com.spire.presentation.packages.spryaz recoveredValue1324 = ((com.spire.presentation.packages.sprvky)(recoveredValue1323)).spr_u232B__u2122_();
                                          com.spire.presentation.packages.spraoy recoveredValue1325 = ((com.spire.presentation.packages.spryaz)(recoveredValue1324)).spr_u252D__u258F_();
                                          com.spire.presentation.packages.sprppaa recoveredValue1326 = ((com.spire.presentation.packages.spraoy)(recoveredValue1325)).spr_u2030__u2590_();
                                          com.spire.presentation.packages.sprkpaa recoveredValue1327 = ((com.spire.presentation.packages.sprppaa)(recoveredValue1326)).spr_u257E__u25A2_();
                                          com.spire.presentation.packages.sprkpaa recoveredValue1328 = recoveredValue1327;
                                          int recoveredValue1329 = ((com.spire.presentation.packages.spragp)(recoveredValue1312)).size();
                                          ((com.spire.presentation.packages.sprkpaa)(recoveredValue1328)).spr_u2109__u25A4_((int)(recoveredValue1329));
                                          int recoveredValue1330 = 0;
                                          int recoveredValue1331 = (int)(recoveredValue1330);
                                          looprecoveredValue1332: while (true) {
                                             com.spire.presentation.packages.sprwvn recoveredValue1333 = ((com.spire.presentation.packages.sprkpaa)(recoveredValue1328)).spr_u2581__u25A4_();
                                             int recoveredValue1334 = ((com.spire.presentation.packages.sprwvn)(recoveredValue1333)).size();
                                             if (recoveredValue1331 >= recoveredValue1334) {
                                                recoveredValue1380 = (java.lang.Object)(recoveredValue1312);
                                                break tryExitrecoveredValue1309;
                                             } else {
                                                com.spire.presentation.packages.sprwvn recoveredValue1336 = ((com.spire.presentation.packages.sprkpaa)(recoveredValue1328)).spr_u2581__u25A4_();
                                                java.lang.Object recoveredValue1337 = ((com.spire.presentation.packages.sprwvn)(recoveredValue1336)).get((int)(recoveredValue1331));
                                                java.lang.Class recoveredValue1338 = com.spire.presentation.packages.sprjuaa.class;
                                                java.lang.Object recoveredValue1339 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue1337), (java.lang.Class)(recoveredValue1338));
                                                com.spire.presentation.packages.sprjuaa recoveredValue1340 = (com.spire.presentation.packages.sprjuaa)((java.lang.Object)(recoveredValue1339));
                                                com.spire.presentation.packages.sprjuaa recoveredValue1341 = recoveredValue1340;
                                                if (recoveredValue1340 == null) {
                                                   int recoveredValue1342 = recoveredValue1331 + (1);
                                                   int recoveredValue1343 = (int)(recoveredValue1342);
                                                   recoveredValue1331 = recoveredValue1343;
                                                   continue looprecoveredValue1332;
                                                } else {
                                                   int recoveredValue1344 = ((com.spire.presentation.packages.sprjuaa)(recoveredValue1341)).spr_u2031_;
                                                   if (recoveredValue1344 == 0) {
                                                      int recoveredValue1345 = recoveredValue1331 + (1);
                                                      int recoveredValue1346 = (int)(recoveredValue1345);
                                                      recoveredValue1331 = recoveredValue1346;
                                                      continue looprecoveredValue1332;
                                                   } else {
                                                      int recoveredValue1347 = ((com.spire.presentation.packages.sprjuaa)(recoveredValue1341)).spr_u2031_;
                                                      java.lang.Integer recoveredValue1348 = java.lang.Integer.valueOf((int)(recoveredValue1347));
                                                      boolean recoveredValue1349 = ((com.spire.presentation.packages.spragp)(recoveredValue1312)).spr_u215F__u00AC_((java.lang.Object)(recoveredValue1348));
                                                      if ((recoveredValue1349 ? 1 : 0) != 0) {
                                                         int recoveredValue1350 = recoveredValue1331 + (1);
                                                         int recoveredValue1351 = (int)(recoveredValue1350);
                                                         recoveredValue1331 = recoveredValue1351;
                                                         continue looprecoveredValue1332;
                                                      } else {
                                                         ((com.spire.presentation.packages.sprjuaa)(recoveredValue1341)).spr_u2031_ = 0;
                                                         int recoveredValue1352 = recoveredValue1331 + (1);
                                                         int recoveredValue1353 = (int)(recoveredValue1352);
                                                         recoveredValue1331 = recoveredValue1353;
                                                         continue looprecoveredValue1332;
                                                      }
                                                   }
                                                }
                                             }
                                          }
                                       } else {
                                          com.spire.presentation.packages.sprwvn recoveredValue1354 = ((com.spire.presentation.packages.sprrys)(recoveredValue1315)).spr_u2031_;
                                          java.lang.Object recoveredValue1355 = ((com.spire.presentation.packages.sprwvn)(recoveredValue1354)).get((int)(recoveredValue1317));
                                          java.lang.Class recoveredValue1356 = com.spire.presentation.packages.sprrys.class;
                                          java.lang.Object recoveredValue1357 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue1355), (java.lang.Class)(recoveredValue1356));
                                          com.spire.presentation.packages.sprrys recoveredValue1358 = (com.spire.presentation.packages.sprrys)((java.lang.Object)(recoveredValue1357));
                                          com.spire.presentation.packages.sprrys recoveredValue1359 = recoveredValue1358;
                                          if (recoveredValue1358 == null) {
                                             int recoveredValue1360 = recoveredValue1317 + (1);
                                             int recoveredValue1361 = (int)(recoveredValue1360);
                                             int recoveredValue1362 = (int)(recoveredValue1360);
                                             recoveredValue1317 = recoveredValue1361;
                                             recoveredValue1318 = recoveredValue1362;
                                             continue looprecoveredValue1319;
                                          } else {
                                             com.spire.presentation.packages.sprtwr recoveredValue1363 = ((com.spire.presentation.packages.sprrys)(recoveredValue1359)).spr_u232D__u2556_((int)(1036));
                                             java.lang.Class recoveredValue1364 = com.spire.presentation.packages.sprnjy.class;
                                             java.lang.Object recoveredValue1365 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue1363), (java.lang.Class)(recoveredValue1364));
                                             com.spire.presentation.packages.sprnjy recoveredValue1366 = (com.spire.presentation.packages.sprnjy)((java.lang.Object)(recoveredValue1365));
                                             com.spire.presentation.packages.sprnjy recoveredValue1367 = recoveredValue1366;
                                             if (recoveredValue1366 == null) {
                                                int recoveredValue1368 = recoveredValue1317 + (1);
                                                int recoveredValue1369 = (int)(recoveredValue1368);
                                                int recoveredValue1370 = (int)(recoveredValue1368);
                                                recoveredValue1317 = recoveredValue1369;
                                                recoveredValue1318 = recoveredValue1370;
                                                continue looprecoveredValue1319;
                                             } else {
                                                com.spire.presentation.packages.sprmzaa recoveredValue1371 = ((com.spire.presentation.packages.sprnjy)(recoveredValue1367)).spr_u2030__u2590_();
                                                int recoveredValue1372 = ((com.spire.presentation.packages.sprmzaa)(recoveredValue1371)).spr_u2122__u2589_();
                                                int recoveredValue1373 = recoveredValue1372;
                                                java.lang.Integer recoveredValue1374 = java.lang.Integer.valueOf((int)(recoveredValue1372));
                                                ((com.spire.presentation.packages.spragp)(recoveredValue1312)).spr_u257A__u00AC_((java.lang.Object)(recoveredValue1374), (java.lang.Object)(null));
                                                int recoveredValue1375 = recoveredValue1317 + (1);
                                                int recoveredValue1376 = (int)(recoveredValue1375);
                                                int recoveredValue1377 = (int)(recoveredValue1375);
                                                recoveredValue1317 = recoveredValue1376;
                                                recoveredValue1318 = recoveredValue1377;
                                                continue looprecoveredValue1319;
                                             }
                                          }
                                       }
                                    }
                                 } catch (com.spire.presentation.packages.sprcqq recoveredValue1378) {
                                    com.spire.presentation.packages.spraqaa.spr_u232C__u25A4_((java.lang.Exception)(recoveredValue1378));
                                    recoveredValue1380 = (java.lang.Object)(recoveredValue1378);
                                    break tryExitrecoveredValue1309;
                                 }
                                 }
                                 com.spire.presentation.packages.sprmzba recoveredValue1382 = new com.spire.presentation.packages.sprmzba((com.spire.presentation.packages.sprrbca)(this));
                                 ((com.spire.presentation.packages.sprrbca)(this)).spr_u233B_ = recoveredValue1382;
                                 int recoveredValue1383 = 0;
                                 int recoveredValue1384 = (int)(recoveredValue1383);
                                 int recoveredValue1385 = (int)(0);
                                 looprecoveredValue1386: while (true) {
                                    com.spire.presentation.packages.sprtxba recoveredValue1387 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
                                    com.spire.presentation.packages.sprwvn recoveredValue1388 = ((com.spire.presentation.packages.sprtxba)(recoveredValue1387)).spr_u00AE_;
                                    int recoveredValue1389 = ((com.spire.presentation.packages.sprwvn)(recoveredValue1388)).size();
                                    if (recoveredValue1385 >= recoveredValue1389) {
                                       com.spire.presentation.packages.sprtxba recoveredValue1390 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
                                       ((com.spire.presentation.packages.sprtxba)(recoveredValue1390)).spr_u203C_ = null;
                                       return;
                                    } else {
                                       com.spire.presentation.packages.sprtxba recoveredValue1391 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
                                       com.spire.presentation.packages.sprwvn recoveredValue1392 = ((com.spire.presentation.packages.sprtxba)(recoveredValue1391)).spr_u00AE_;
                                       java.lang.Object recoveredValue1393 = ((com.spire.presentation.packages.sprwvn)(recoveredValue1392)).get((int)(recoveredValue1384));
                                       com.spire.presentation.ClickHyperlink recoveredValue1394 = (com.spire.presentation.ClickHyperlink)((java.lang.Object)(recoveredValue1393));
                                       com.spire.presentation.packages.sprtxba recoveredValue1395 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
                                       int recoveredValue1396 = recoveredValue1384 + (1);
                                       com.spire.presentation.collections.SlideCollection recoveredValue1397 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u250A__u3181_();
                                       ((com.spire.presentation.ClickHyperlink)(recoveredValue1394)).spr_u2513__u2157_((com.spire.presentation.packages.sprtxba)(recoveredValue1395), (com.spire.presentation.collections.SlideCollection)(recoveredValue1397));
                                       int recoveredValue1398 = (int)(recoveredValue1396);
                                       int recoveredValue1399 = (int)(recoveredValue1396);
                                       recoveredValue1384 = recoveredValue1398;
                                       recoveredValue1385 = recoveredValue1399;
                                       continue looprecoveredValue1386;
                                    }
                                 }
                              } else {
                                 int recoveredValue1400 = 0;
                                 int recoveredValue1401 = 0;
                                 int recoveredValue1402 = (int)(recoveredValue1400);
                                 int recoveredValue1403 = (int)(recoveredValue1401);
                                 int recoveredValue1404 = (int)(0);
                                 looprecoveredValue1405: while (true) {
                                    com.spire.presentation.packages.sprwvn recoveredValue1406 = ((com.spire.presentation.packages.sprrys)(recoveredValue1192)).spr_u2031_;
                                    int recoveredValue1407 = ((com.spire.presentation.packages.sprwvn)(recoveredValue1406)).size();
                                    if (recoveredValue1404 >= recoveredValue1407) {
                                       java.lang.Object recoveredValue1479;
                                       tryExitrecoveredValue1408: {
                                 try {
                                          com.spire.presentation.packages.spragp recoveredValue1410 = new com.spire.presentation.packages.spragp();
                                          com.spire.presentation.packages.spragp recoveredValue1411 = recoveredValue1410;
                                          com.spire.presentation.packages.sprtxba recoveredValue1412 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
                                          com.spire.presentation.packages.sprvky recoveredValue1413 = ((com.spire.presentation.packages.sprtxba)(recoveredValue1412)).spr_u2019_;
                                          com.spire.presentation.packages.sprvky recoveredValue1414 = recoveredValue1413;
                                          int recoveredValue1415 = 0;
                                          int recoveredValue1416 = (int)(recoveredValue1415);
                                          int recoveredValue1417 = (int)(0);
                                          looprecoveredValue1418: while (true) {
                                             com.spire.presentation.packages.sprwvn recoveredValue1419 = ((com.spire.presentation.packages.sprrys)(recoveredValue1414)).spr_u2031_;
                                             int recoveredValue1420 = ((com.spire.presentation.packages.sprwvn)(recoveredValue1419)).size();
                                             if (recoveredValue1417 >= recoveredValue1420) {
                                                com.spire.presentation.packages.sprtxba recoveredValue1421 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
                                                com.spire.presentation.packages.sprvky recoveredValue1422 = ((com.spire.presentation.packages.sprtxba)(recoveredValue1421)).spr_u2019_;
                                                com.spire.presentation.packages.spryaz recoveredValue1423 = ((com.spire.presentation.packages.sprvky)(recoveredValue1422)).spr_u232B__u2122_();
                                                com.spire.presentation.packages.spraoy recoveredValue1424 = ((com.spire.presentation.packages.spryaz)(recoveredValue1423)).spr_u252D__u258F_();
                                                com.spire.presentation.packages.sprppaa recoveredValue1425 = ((com.spire.presentation.packages.spraoy)(recoveredValue1424)).spr_u2030__u2590_();
                                                com.spire.presentation.packages.sprkpaa recoveredValue1426 = ((com.spire.presentation.packages.sprppaa)(recoveredValue1425)).spr_u257E__u25A2_();
                                                com.spire.presentation.packages.sprkpaa recoveredValue1427 = recoveredValue1426;
                                                int recoveredValue1428 = ((com.spire.presentation.packages.spragp)(recoveredValue1411)).size();
                                                ((com.spire.presentation.packages.sprkpaa)(recoveredValue1427)).spr_u2109__u25A4_((int)(recoveredValue1428));
                                                int recoveredValue1429 = 0;
                                                int recoveredValue1430 = (int)(recoveredValue1429);
                                                looprecoveredValue1431: while (true) {
                                                   com.spire.presentation.packages.sprwvn recoveredValue1432 = ((com.spire.presentation.packages.sprkpaa)(recoveredValue1427)).spr_u2581__u25A4_();
                                                   int recoveredValue1433 = ((com.spire.presentation.packages.sprwvn)(recoveredValue1432)).size();
                                                   if (recoveredValue1430 >= recoveredValue1433) {
                                                      recoveredValue1479 = (java.lang.Object)(recoveredValue1411);
                                                      break tryExitrecoveredValue1408;
                                                   } else {
                                                      com.spire.presentation.packages.sprwvn recoveredValue1435 = ((com.spire.presentation.packages.sprkpaa)(recoveredValue1427)).spr_u2581__u25A4_();
                                                      java.lang.Object recoveredValue1436 = ((com.spire.presentation.packages.sprwvn)(recoveredValue1435)).get((int)(recoveredValue1430));
                                                      java.lang.Class recoveredValue1437 = com.spire.presentation.packages.sprjuaa.class;
                                                      java.lang.Object recoveredValue1438 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue1436), (java.lang.Class)(recoveredValue1437));
                                                      com.spire.presentation.packages.sprjuaa recoveredValue1439 = (com.spire.presentation.packages.sprjuaa)((java.lang.Object)(recoveredValue1438));
                                                      com.spire.presentation.packages.sprjuaa recoveredValue1440 = recoveredValue1439;
                                                      if (recoveredValue1439 == null) {
                                                         int recoveredValue1441 = recoveredValue1430 + (1);
                                                         int recoveredValue1442 = (int)(recoveredValue1441);
                                                         recoveredValue1430 = recoveredValue1442;
                                                         continue looprecoveredValue1431;
                                                      } else {
                                                         int recoveredValue1443 = ((com.spire.presentation.packages.sprjuaa)(recoveredValue1440)).spr_u2031_;
                                                         if (recoveredValue1443 == 0) {
                                                            int recoveredValue1444 = recoveredValue1430 + (1);
                                                            int recoveredValue1445 = (int)(recoveredValue1444);
                                                            recoveredValue1430 = recoveredValue1445;
                                                            continue looprecoveredValue1431;
                                                         } else {
                                                            int recoveredValue1446 = ((com.spire.presentation.packages.sprjuaa)(recoveredValue1440)).spr_u2031_;
                                                            java.lang.Integer recoveredValue1447 = java.lang.Integer.valueOf((int)(recoveredValue1446));
                                                            boolean recoveredValue1448 = ((com.spire.presentation.packages.spragp)(recoveredValue1411)).spr_u215F__u00AC_((java.lang.Object)(recoveredValue1447));
                                                            if ((recoveredValue1448 ? 1 : 0) != 0) {
                                                               int recoveredValue1449 = recoveredValue1430 + (1);
                                                               int recoveredValue1450 = (int)(recoveredValue1449);
                                                               recoveredValue1430 = recoveredValue1450;
                                                               continue looprecoveredValue1431;
                                                            } else {
                                                               ((com.spire.presentation.packages.sprjuaa)(recoveredValue1440)).spr_u2031_ = 0;
                                                               int recoveredValue1451 = recoveredValue1430 + (1);
                                                               int recoveredValue1452 = (int)(recoveredValue1451);
                                                               recoveredValue1430 = recoveredValue1452;
                                                               continue looprecoveredValue1431;
                                                            }
                                                         }
                                                      }
                                                   }
                                                }
                                             } else {
                                                com.spire.presentation.packages.sprwvn recoveredValue1453 = ((com.spire.presentation.packages.sprrys)(recoveredValue1414)).spr_u2031_;
                                                java.lang.Object recoveredValue1454 = ((com.spire.presentation.packages.sprwvn)(recoveredValue1453)).get((int)(recoveredValue1416));
                                                java.lang.Class recoveredValue1455 = com.spire.presentation.packages.sprrys.class;
                                                java.lang.Object recoveredValue1456 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue1454), (java.lang.Class)(recoveredValue1455));
                                                com.spire.presentation.packages.sprrys recoveredValue1457 = (com.spire.presentation.packages.sprrys)((java.lang.Object)(recoveredValue1456));
                                                com.spire.presentation.packages.sprrys recoveredValue1458 = recoveredValue1457;
                                                if (recoveredValue1457 == null) {
                                                   int recoveredValue1459 = recoveredValue1416 + (1);
                                                   int recoveredValue1460 = (int)(recoveredValue1459);
                                                   int recoveredValue1461 = (int)(recoveredValue1459);
                                                   recoveredValue1416 = recoveredValue1460;
                                                   recoveredValue1417 = recoveredValue1461;
                                                   continue looprecoveredValue1418;
                                                } else {
                                                   com.spire.presentation.packages.sprtwr recoveredValue1462 = ((com.spire.presentation.packages.sprrys)(recoveredValue1458)).spr_u232D__u2556_((int)(1036));
                                                   java.lang.Class recoveredValue1463 = com.spire.presentation.packages.sprnjy.class;
                                                   java.lang.Object recoveredValue1464 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue1462), (java.lang.Class)(recoveredValue1463));
                                                   com.spire.presentation.packages.sprnjy recoveredValue1465 = (com.spire.presentation.packages.sprnjy)((java.lang.Object)(recoveredValue1464));
                                                   com.spire.presentation.packages.sprnjy recoveredValue1466 = recoveredValue1465;
                                                   if (recoveredValue1465 == null) {
                                                      int recoveredValue1467 = recoveredValue1416 + (1);
                                                      int recoveredValue1468 = (int)(recoveredValue1467);
                                                      int recoveredValue1469 = (int)(recoveredValue1467);
                                                      recoveredValue1416 = recoveredValue1468;
                                                      recoveredValue1417 = recoveredValue1469;
                                                      continue looprecoveredValue1418;
                                                   } else {
                                                      com.spire.presentation.packages.sprmzaa recoveredValue1470 = ((com.spire.presentation.packages.sprnjy)(recoveredValue1466)).spr_u2030__u2590_();
                                                      int recoveredValue1471 = ((com.spire.presentation.packages.sprmzaa)(recoveredValue1470)).spr_u2122__u2589_();
                                                      int recoveredValue1472 = recoveredValue1471;
                                                      java.lang.Integer recoveredValue1473 = java.lang.Integer.valueOf((int)(recoveredValue1471));
                                                      ((com.spire.presentation.packages.spragp)(recoveredValue1411)).spr_u257A__u00AC_((java.lang.Object)(recoveredValue1473), (java.lang.Object)(null));
                                                      int recoveredValue1474 = recoveredValue1416 + (1);
                                                      int recoveredValue1475 = (int)(recoveredValue1474);
                                                      int recoveredValue1476 = (int)(recoveredValue1474);
                                                      recoveredValue1416 = recoveredValue1475;
                                                      recoveredValue1417 = recoveredValue1476;
                                                      continue looprecoveredValue1418;
                                                   }
                                                }
                                             }
                                          }
                                       } catch (com.spire.presentation.packages.sprcqq recoveredValue1477) {
                                          com.spire.presentation.packages.spraqaa.spr_u232C__u25A4_((java.lang.Exception)(recoveredValue1477));
                                          recoveredValue1479 = (java.lang.Object)(recoveredValue1477);
                                          break tryExitrecoveredValue1408;
                                       }
                                       }
                                       com.spire.presentation.packages.sprmzba recoveredValue1481 = new com.spire.presentation.packages.sprmzba((com.spire.presentation.packages.sprrbca)(this));
                                       ((com.spire.presentation.packages.sprrbca)(this)).spr_u233B_ = recoveredValue1481;
                                       int recoveredValue1482 = 0;
                                       int recoveredValue1483 = (int)(recoveredValue1482);
                                       int recoveredValue1484 = (int)(0);
                                       looprecoveredValue1485: while (true) {
                                          com.spire.presentation.packages.sprtxba recoveredValue1486 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
                                          com.spire.presentation.packages.sprwvn recoveredValue1487 = ((com.spire.presentation.packages.sprtxba)(recoveredValue1486)).spr_u00AE_;
                                          int recoveredValue1488 = ((com.spire.presentation.packages.sprwvn)(recoveredValue1487)).size();
                                          if (recoveredValue1484 >= recoveredValue1488) {
                                             com.spire.presentation.packages.sprtxba recoveredValue1489 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
                                             ((com.spire.presentation.packages.sprtxba)(recoveredValue1489)).spr_u203C_ = null;
                                             return;
                                          } else {
                                             com.spire.presentation.packages.sprtxba recoveredValue1490 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
                                             com.spire.presentation.packages.sprwvn recoveredValue1491 = ((com.spire.presentation.packages.sprtxba)(recoveredValue1490)).spr_u00AE_;
                                             java.lang.Object recoveredValue1492 = ((com.spire.presentation.packages.sprwvn)(recoveredValue1491)).get((int)(recoveredValue1483));
                                             com.spire.presentation.ClickHyperlink recoveredValue1493 = (com.spire.presentation.ClickHyperlink)((java.lang.Object)(recoveredValue1492));
                                             com.spire.presentation.packages.sprtxba recoveredValue1494 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
                                             int recoveredValue1495 = recoveredValue1483 + (1);
                                             com.spire.presentation.collections.SlideCollection recoveredValue1496 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u250A__u3181_();
                                             ((com.spire.presentation.ClickHyperlink)(recoveredValue1493)).spr_u2513__u2157_((com.spire.presentation.packages.sprtxba)(recoveredValue1494), (com.spire.presentation.collections.SlideCollection)(recoveredValue1496));
                                             int recoveredValue1497 = (int)(recoveredValue1495);
                                             int recoveredValue1498 = (int)(recoveredValue1495);
                                             recoveredValue1483 = recoveredValue1497;
                                             recoveredValue1484 = recoveredValue1498;
                                             continue looprecoveredValue1485;
                                          }
                                       }
                                    } else {
                                       com.spire.presentation.packages.sprwvn recoveredValue1499 = ((com.spire.presentation.packages.sprrys)(recoveredValue1192)).spr_u2031_;
                                       java.lang.Object recoveredValue1500 = ((com.spire.presentation.packages.sprwvn)(recoveredValue1499)).get((int)(recoveredValue1403));
                                       java.lang.Class recoveredValue1501 = com.spire.presentation.packages.spreaz.class;
                                       java.lang.Object recoveredValue1502 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue1500), (java.lang.Class)(recoveredValue1501));
                                       com.spire.presentation.packages.spreaz recoveredValue1503 = (com.spire.presentation.packages.spreaz)((java.lang.Object)(recoveredValue1502));
                                       com.spire.presentation.packages.spreaz recoveredValue1504 = recoveredValue1503;
                                       if (recoveredValue1503 == null) {
                                          int recoveredValue1505 = recoveredValue1403 + (1);
                                          int recoveredValue1506 = (int)(recoveredValue1402);
                                          int recoveredValue1507 = (int)(recoveredValue1505);
                                          int recoveredValue1508 = (int)(recoveredValue1505);
                                          recoveredValue1402 = recoveredValue1506;
                                          recoveredValue1403 = recoveredValue1507;
                                          recoveredValue1404 = recoveredValue1508;
                                          continue looprecoveredValue1405;
                                       } else {
                                          com.spire.presentation.packages.sprwvn recoveredValue1509 = ((com.spire.presentation.packages.sprrys)(recoveredValue1504)).spr_u2031_;
                                          int recoveredValue1510 = ((com.spire.presentation.packages.sprwvn)(recoveredValue1509)).size();
                                          if (recoveredValue1510 != 3) {
                                             com.spire.presentation.packages.sprwvn recoveredValue1511 = ((com.spire.presentation.packages.sprrys)(recoveredValue1504)).spr_u2031_;
                                             int recoveredValue1512 = ((com.spire.presentation.packages.sprwvn)(recoveredValue1511)).size();
                                             if (recoveredValue1512 != 2) {
                                                int recoveredValue1513 = recoveredValue1402 + (1);
                                                int recoveredValue1514 = recoveredValue1403 + (1);
                                                int recoveredValue1515 = (int)(recoveredValue1513);
                                                int recoveredValue1516 = (int)(recoveredValue1514);
                                                int recoveredValue1517 = (int)(recoveredValue1514);
                                                recoveredValue1402 = recoveredValue1515;
                                                recoveredValue1403 = recoveredValue1516;
                                                recoveredValue1404 = recoveredValue1517;
                                                continue looprecoveredValue1405;
                                             } else {
                                                com.spire.presentation.packages.sprwvn recoveredValue1518 = ((com.spire.presentation.packages.sprvsaa)(recoveredValue1217)).spr_u244A__u25A4_();
                                                int recoveredValue1519 = ((com.spire.presentation.packages.sprwvn)(recoveredValue1518)).size();
                                                if (recoveredValue1519 <= recoveredValue1402) {
                                                   int recoveredValue1520 = recoveredValue1402 + (1);
                                                   int recoveredValue1521 = recoveredValue1403 + (1);
                                                   int recoveredValue1522 = (int)(recoveredValue1520);
                                                   int recoveredValue1523 = (int)(recoveredValue1521);
                                                   int recoveredValue1524 = (int)(recoveredValue1521);
                                                   recoveredValue1402 = recoveredValue1522;
                                                   recoveredValue1403 = recoveredValue1523;
                                                   recoveredValue1404 = recoveredValue1524;
                                                   continue looprecoveredValue1405;
                                                } else {
                                                   com.spire.presentation.packages.sprwvn recoveredValue1525 = ((com.spire.presentation.packages.sprrys)(recoveredValue1504)).spr_u2031_;
                                                   com.spire.presentation.packages.sprxez recoveredValue1531 = new com.spire.presentation.packages.sprxez((java.lang.String)((((com.spire.presentation.packages.sprawaa)(((com.spire.presentation.packages.sprawaa)((java.lang.Object)((((com.spire.presentation.packages.sprwvn)((((com.spire.presentation.packages.sprvsaa)(recoveredValue1217)).spr_u244A__u25A4_()))).get((int)(recoveredValue1402)))))))).spr_u2547__u232E_())), (short)((short)(3)));
                                                   int recoveredValue1532 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue1525), (java.lang.Object)(recoveredValue1531));
                                                   int recoveredValue1533 = recoveredValue1402 + (1);
                                                   int recoveredValue1534 = recoveredValue1403 + (1);
                                                   int recoveredValue1535 = (int)(recoveredValue1533);
                                                   int recoveredValue1536 = (int)(recoveredValue1534);
                                                   int recoveredValue1537 = (int)(recoveredValue1534);
                                                   recoveredValue1402 = recoveredValue1535;
                                                   recoveredValue1403 = recoveredValue1536;
                                                   recoveredValue1404 = recoveredValue1537;
                                                   continue looprecoveredValue1405;
                                                }
                                             }
                                          } else {
                                             com.spire.presentation.packages.sprwvn recoveredValue1538 = ((com.spire.presentation.packages.sprrys)(recoveredValue1504)).spr_u2031_;
                                             java.lang.Object recoveredValue1539 = ((com.spire.presentation.packages.sprwvn)(recoveredValue1538)).get((int)(2));
                                             boolean recoveredValue1540 = ((java.lang.Object)(recoveredValue1539) instanceof com.spire.presentation.packages.sprxez);
                                             if ((recoveredValue1540 ? 1 : 0) == 0) {
                                                com.spire.presentation.packages.sprwvn recoveredValue1541 = ((com.spire.presentation.packages.sprrys)(recoveredValue1504)).spr_u2031_;
                                                int recoveredValue1542 = ((com.spire.presentation.packages.sprwvn)(recoveredValue1541)).size();
                                                if (recoveredValue1542 != 2) {
                                                   int recoveredValue1543 = recoveredValue1402 + (1);
                                                   int recoveredValue1544 = recoveredValue1403 + (1);
                                                   int recoveredValue1545 = (int)(recoveredValue1543);
                                                   int recoveredValue1546 = (int)(recoveredValue1544);
                                                   int recoveredValue1547 = (int)(recoveredValue1544);
                                                   recoveredValue1402 = recoveredValue1545;
                                                   recoveredValue1403 = recoveredValue1546;
                                                   recoveredValue1404 = recoveredValue1547;
                                                   continue looprecoveredValue1405;
                                                } else {
                                                   com.spire.presentation.packages.sprwvn recoveredValue1548 = ((com.spire.presentation.packages.sprvsaa)(recoveredValue1217)).spr_u244A__u25A4_();
                                                   int recoveredValue1549 = ((com.spire.presentation.packages.sprwvn)(recoveredValue1548)).size();
                                                   if (recoveredValue1549 <= recoveredValue1402) {
                                                      int recoveredValue1550 = recoveredValue1402 + (1);
                                                      int recoveredValue1551 = recoveredValue1403 + (1);
                                                      int recoveredValue1552 = (int)(recoveredValue1550);
                                                      int recoveredValue1553 = (int)(recoveredValue1551);
                                                      int recoveredValue1554 = (int)(recoveredValue1551);
                                                      recoveredValue1402 = recoveredValue1552;
                                                      recoveredValue1403 = recoveredValue1553;
                                                      recoveredValue1404 = recoveredValue1554;
                                                      continue looprecoveredValue1405;
                                                   } else {
                                                      com.spire.presentation.packages.sprwvn recoveredValue1555 = ((com.spire.presentation.packages.sprrys)(recoveredValue1504)).spr_u2031_;
                                                      com.spire.presentation.packages.sprxez recoveredValue1561 = new com.spire.presentation.packages.sprxez((java.lang.String)((((com.spire.presentation.packages.sprawaa)(((com.spire.presentation.packages.sprawaa)((java.lang.Object)((((com.spire.presentation.packages.sprwvn)((((com.spire.presentation.packages.sprvsaa)(recoveredValue1217)).spr_u244A__u25A4_()))).get((int)(recoveredValue1402)))))))).spr_u2547__u232E_())), (short)((short)(3)));
                                                      int recoveredValue1562 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue1555), (java.lang.Object)(recoveredValue1561));
                                                      int recoveredValue1563 = recoveredValue1402 + (1);
                                                      int recoveredValue1564 = recoveredValue1403 + (1);
                                                      int recoveredValue1565 = (int)(recoveredValue1563);
                                                      int recoveredValue1566 = (int)(recoveredValue1564);
                                                      int recoveredValue1567 = (int)(recoveredValue1564);
                                                      recoveredValue1402 = recoveredValue1565;
                                                      recoveredValue1403 = recoveredValue1566;
                                                      recoveredValue1404 = recoveredValue1567;
                                                      continue looprecoveredValue1405;
                                                   }
                                                }
                                             } else {
                                                com.spire.presentation.packages.sprwvn recoveredValue1568 = ((com.spire.presentation.packages.sprvsaa)(recoveredValue1217)).spr_u244A__u25A4_();
                                                int recoveredValue1569 = ((com.spire.presentation.packages.sprwvn)(recoveredValue1568)).size();
                                                if (recoveredValue1569 <= recoveredValue1402) {
                                                   com.spire.presentation.packages.sprwvn recoveredValue1570 = ((com.spire.presentation.packages.sprrys)(recoveredValue1504)).spr_u2031_;
                                                   int recoveredValue1571 = ((com.spire.presentation.packages.sprwvn)(recoveredValue1570)).size();
                                                   if (recoveredValue1571 != 2) {
                                                      int recoveredValue1572 = recoveredValue1402 + (1);
                                                      int recoveredValue1573 = recoveredValue1403 + (1);
                                                      int recoveredValue1574 = (int)(recoveredValue1572);
                                                      int recoveredValue1575 = (int)(recoveredValue1573);
                                                      int recoveredValue1576 = (int)(recoveredValue1573);
                                                      recoveredValue1402 = recoveredValue1574;
                                                      recoveredValue1403 = recoveredValue1575;
                                                      recoveredValue1404 = recoveredValue1576;
                                                      continue looprecoveredValue1405;
                                                   } else {
                                                      com.spire.presentation.packages.sprwvn recoveredValue1577 = ((com.spire.presentation.packages.sprvsaa)(recoveredValue1217)).spr_u244A__u25A4_();
                                                      int recoveredValue1578 = ((com.spire.presentation.packages.sprwvn)(recoveredValue1577)).size();
                                                      if (recoveredValue1578 <= recoveredValue1402) {
                                                         int recoveredValue1579 = recoveredValue1402 + (1);
                                                         int recoveredValue1580 = recoveredValue1403 + (1);
                                                         int recoveredValue1581 = (int)(recoveredValue1579);
                                                         int recoveredValue1582 = (int)(recoveredValue1580);
                                                         int recoveredValue1583 = (int)(recoveredValue1580);
                                                         recoveredValue1402 = recoveredValue1581;
                                                         recoveredValue1403 = recoveredValue1582;
                                                         recoveredValue1404 = recoveredValue1583;
                                                         continue looprecoveredValue1405;
                                                      } else {
                                                         com.spire.presentation.packages.sprwvn recoveredValue1584 = ((com.spire.presentation.packages.sprrys)(recoveredValue1504)).spr_u2031_;
                                                         com.spire.presentation.packages.sprxez recoveredValue1590 = new com.spire.presentation.packages.sprxez((java.lang.String)((((com.spire.presentation.packages.sprawaa)(((com.spire.presentation.packages.sprawaa)((java.lang.Object)((((com.spire.presentation.packages.sprwvn)((((com.spire.presentation.packages.sprvsaa)(recoveredValue1217)).spr_u244A__u25A4_()))).get((int)(recoveredValue1402)))))))).spr_u2547__u232E_())), (short)((short)(3)));
                                                         int recoveredValue1591 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue1584), (java.lang.Object)(recoveredValue1590));
                                                         int recoveredValue1592 = recoveredValue1402 + (1);
                                                         int recoveredValue1593 = recoveredValue1403 + (1);
                                                         int recoveredValue1594 = (int)(recoveredValue1592);
                                                         int recoveredValue1595 = (int)(recoveredValue1593);
                                                         int recoveredValue1596 = (int)(recoveredValue1593);
                                                         recoveredValue1402 = recoveredValue1594;
                                                         recoveredValue1403 = recoveredValue1595;
                                                         recoveredValue1404 = recoveredValue1596;
                                                         continue looprecoveredValue1405;
                                                      }
                                                   }
                                                } else {
                                                   com.spire.presentation.packages.sprwvn recoveredValue1597 = ((com.spire.presentation.packages.sprrys)(recoveredValue1504)).spr_u2031_;
                                                   java.lang.Object recoveredValue1598 = ((com.spire.presentation.packages.sprwvn)(recoveredValue1597)).get((int)(2));
                                                   com.spire.presentation.packages.sprxez recoveredValue1599 = (com.spire.presentation.packages.sprxez)((java.lang.Object)(recoveredValue1598));
                                                   com.spire.presentation.packages.sprwvn recoveredValue1600 = ((com.spire.presentation.packages.sprvsaa)(recoveredValue1217)).spr_u244A__u25A4_();
                                                   java.lang.Object recoveredValue1601 = ((com.spire.presentation.packages.sprwvn)(recoveredValue1600)).get((int)(recoveredValue1402));
                                                   com.spire.presentation.packages.sprawaa recoveredValue1602 = (com.spire.presentation.packages.sprawaa)((java.lang.Object)(recoveredValue1601));
                                                   java.lang.String recoveredValue1603 = ((com.spire.presentation.packages.sprawaa)(recoveredValue1602)).spr_u2547__u232E_();
                                                   ((com.spire.presentation.packages.sprxez)(recoveredValue1599)).spr_u25A2__u2530_((java.lang.String)(recoveredValue1603));
                                                   int recoveredValue1604 = recoveredValue1402 + (1);
                                                   int recoveredValue1605 = recoveredValue1403 + (1);
                                                   int recoveredValue1606 = (int)(recoveredValue1604);
                                                   int recoveredValue1607 = (int)(recoveredValue1605);
                                                   int recoveredValue1608 = (int)(recoveredValue1605);
                                                   recoveredValue1402 = recoveredValue1606;
                                                   recoveredValue1403 = recoveredValue1607;
                                                   recoveredValue1404 = recoveredValue1608;
                                                   continue looprecoveredValue1405;
                                                }
                                             }
                                          }
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               }
               }
               java.lang.Object recoveredValue1920;
               joinrecoveredValue1610: {
         if (recoveredValue1192 == null) {
                  java.lang.Object recoveredValue1684;
                  tryExitrecoveredValue1611: {
            try {
                     com.spire.presentation.packages.spragp recoveredValue1613 = new com.spire.presentation.packages.spragp();
                     com.spire.presentation.packages.spragp recoveredValue1614 = recoveredValue1613;
                     com.spire.presentation.packages.sprtxba recoveredValue1615 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
                     com.spire.presentation.packages.sprvky recoveredValue1616 = ((com.spire.presentation.packages.sprtxba)(recoveredValue1615)).spr_u2019_;
                     com.spire.presentation.packages.sprvky recoveredValue1617 = recoveredValue1616;
                     int recoveredValue1618 = 0;
                     int recoveredValue1620 = (int)(recoveredValue1618);
                     int recoveredValue1621 = (int)(0);
                     int recoveredValue1648;
                     loopExitrecoveredValue1619: {
               looprecoveredValue1622: while (true) {
                        com.spire.presentation.packages.sprwvn recoveredValue1623 = ((com.spire.presentation.packages.sprrys)(recoveredValue1617)).spr_u2031_;
                        int recoveredValue1624 = ((com.spire.presentation.packages.sprwvn)(recoveredValue1623)).size();
                        if (recoveredValue1621 >= recoveredValue1624) {
                           recoveredValue1648 = (int)(recoveredValue1620);
                           break loopExitrecoveredValue1619;
                        } else {
                           com.spire.presentation.packages.sprwvn recoveredValue1626 = ((com.spire.presentation.packages.sprrys)(recoveredValue1617)).spr_u2031_;
                           java.lang.Object recoveredValue1627 = ((com.spire.presentation.packages.sprwvn)(recoveredValue1626)).get((int)(recoveredValue1620));
                           java.lang.Class recoveredValue1628 = com.spire.presentation.packages.sprrys.class;
                           java.lang.Object recoveredValue1629 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue1627), (java.lang.Class)(recoveredValue1628));
                           com.spire.presentation.packages.sprrys recoveredValue1630 = (com.spire.presentation.packages.sprrys)((java.lang.Object)(recoveredValue1629));
                           com.spire.presentation.packages.sprrys recoveredValue1631 = recoveredValue1630;
                           joinrecoveredValue1632: {
                     if (recoveredValue1630 == null) {
                              
                              break joinrecoveredValue1632;
                           } else {
                              com.spire.presentation.packages.sprtwr recoveredValue1634 = ((com.spire.presentation.packages.sprrys)(recoveredValue1631)).spr_u232D__u2556_((int)(1036));
                              java.lang.Class recoveredValue1635 = com.spire.presentation.packages.sprnjy.class;
                              java.lang.Object recoveredValue1636 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue1634), (java.lang.Class)(recoveredValue1635));
                              com.spire.presentation.packages.sprnjy recoveredValue1637 = (com.spire.presentation.packages.sprnjy)((java.lang.Object)(recoveredValue1636));
                              com.spire.presentation.packages.sprnjy recoveredValue1638 = recoveredValue1637;
                              if (recoveredValue1637 == null) {
                                 
                                 break joinrecoveredValue1632;
                              } else {
                                 com.spire.presentation.packages.sprmzaa recoveredValue1640 = ((com.spire.presentation.packages.sprnjy)(recoveredValue1638)).spr_u2030__u2590_();
                                 int recoveredValue1641 = ((com.spire.presentation.packages.sprmzaa)(recoveredValue1640)).spr_u2122__u2589_();
                                 int recoveredValue1642 = recoveredValue1641;
                                 java.lang.Integer recoveredValue1643 = java.lang.Integer.valueOf((int)(recoveredValue1641));
                                 ((com.spire.presentation.packages.spragp)(recoveredValue1614)).spr_u257A__u00AC_((java.lang.Object)(recoveredValue1643), (java.lang.Object)(null));
                                 
                                 break joinrecoveredValue1632;
                              }
                           }
                           }
                           int recoveredValue1645 = recoveredValue1620 + (1);
                           int recoveredValue1646 = (int)(recoveredValue1645);
                           int recoveredValue1647 = (int)(recoveredValue1645);
                           recoveredValue1620 = recoveredValue1646;
                           recoveredValue1621 = recoveredValue1647;
                           continue looprecoveredValue1622;
                        }
                     }
                     }
                     com.spire.presentation.packages.sprtxba recoveredValue1649 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
                     com.spire.presentation.packages.sprvky recoveredValue1650 = ((com.spire.presentation.packages.sprtxba)(recoveredValue1649)).spr_u2019_;
                     com.spire.presentation.packages.spryaz recoveredValue1651 = ((com.spire.presentation.packages.sprvky)(recoveredValue1650)).spr_u232B__u2122_();
                     com.spire.presentation.packages.spraoy recoveredValue1652 = ((com.spire.presentation.packages.spryaz)(recoveredValue1651)).spr_u252D__u258F_();
                     com.spire.presentation.packages.sprppaa recoveredValue1653 = ((com.spire.presentation.packages.spraoy)(recoveredValue1652)).spr_u2030__u2590_();
                     com.spire.presentation.packages.sprkpaa recoveredValue1654 = ((com.spire.presentation.packages.sprppaa)(recoveredValue1653)).spr_u257E__u25A2_();
                     com.spire.presentation.packages.sprkpaa recoveredValue1655 = recoveredValue1654;
                     int recoveredValue1656 = ((com.spire.presentation.packages.spragp)(recoveredValue1614)).size();
                     ((com.spire.presentation.packages.sprkpaa)(recoveredValue1655)).spr_u2109__u25A4_((int)(recoveredValue1656));
                     int recoveredValue1657 = 0;
                     int recoveredValue1659 = (int)(recoveredValue1657);
                     loopExitrecoveredValue1658: {
               looprecoveredValue1660: while (true) {
                        com.spire.presentation.packages.sprwvn recoveredValue1661 = ((com.spire.presentation.packages.sprkpaa)(recoveredValue1655)).spr_u2581__u25A4_();
                        int recoveredValue1662 = ((com.spire.presentation.packages.sprwvn)(recoveredValue1661)).size();
                        if (recoveredValue1659 >= recoveredValue1662) {
                           
                           break loopExitrecoveredValue1658;
                        } else {
                           com.spire.presentation.packages.sprwvn recoveredValue1664 = ((com.spire.presentation.packages.sprkpaa)(recoveredValue1655)).spr_u2581__u25A4_();
                           java.lang.Object recoveredValue1665 = ((com.spire.presentation.packages.sprwvn)(recoveredValue1664)).get((int)(recoveredValue1659));
                           java.lang.Class recoveredValue1666 = com.spire.presentation.packages.sprjuaa.class;
                           java.lang.Object recoveredValue1667 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue1665), (java.lang.Class)(recoveredValue1666));
                           com.spire.presentation.packages.sprjuaa recoveredValue1668 = (com.spire.presentation.packages.sprjuaa)((java.lang.Object)(recoveredValue1667));
                           com.spire.presentation.packages.sprjuaa recoveredValue1669 = recoveredValue1668;
                           joinrecoveredValue1670: {
                     if (recoveredValue1668 == null) {
                              
                              break joinrecoveredValue1670;
                           } else {
                              int recoveredValue1672 = ((com.spire.presentation.packages.sprjuaa)(recoveredValue1669)).spr_u2031_;
                              if (recoveredValue1672 == 0) {
                                 
                                 break joinrecoveredValue1670;
                              } else {
                                 int recoveredValue1674 = ((com.spire.presentation.packages.sprjuaa)(recoveredValue1669)).spr_u2031_;
                                 java.lang.Integer recoveredValue1675 = java.lang.Integer.valueOf((int)(recoveredValue1674));
                                 boolean recoveredValue1676 = ((com.spire.presentation.packages.spragp)(recoveredValue1614)).spr_u215F__u00AC_((java.lang.Object)(recoveredValue1675));
                                 if ((recoveredValue1676 ? 1 : 0) != 0) {
                                    
                                    break joinrecoveredValue1670;
                                 } else {
                                    ((com.spire.presentation.packages.sprjuaa)(recoveredValue1669)).spr_u2031_ = 0;
                                    
                                    break joinrecoveredValue1670;
                                 }
                              }
                           }
                           }
                           int recoveredValue1679 = recoveredValue1659 + (1);
                           int recoveredValue1680 = (int)(recoveredValue1679);
                           recoveredValue1659 = recoveredValue1680;
                           continue looprecoveredValue1660;
                        }
                     }
                     }
                     recoveredValue1684 = (java.lang.Object)(recoveredValue1614);
                     break tryExitrecoveredValue1611;
                  } catch (com.spire.presentation.packages.sprcqq recoveredValue1682) {
                     com.spire.presentation.packages.spraqaa.spr_u232C__u25A4_((java.lang.Exception)(recoveredValue1682));
                     recoveredValue1684 = (java.lang.Object)(recoveredValue1682);
                     break tryExitrecoveredValue1611;
                  }
                  }
                  recoveredValue1920 = (java.lang.Object)(recoveredValue1684);
                  break joinrecoveredValue1610;
               } else {
                  if (recoveredValue1609 == null) {
                     java.lang.Object recoveredValue1759;
                     tryExitrecoveredValue1686: {
               try {
                        com.spire.presentation.packages.spragp recoveredValue1688 = new com.spire.presentation.packages.spragp();
                        com.spire.presentation.packages.spragp recoveredValue1689 = recoveredValue1688;
                        com.spire.presentation.packages.sprtxba recoveredValue1690 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
                        com.spire.presentation.packages.sprvky recoveredValue1691 = ((com.spire.presentation.packages.sprtxba)(recoveredValue1690)).spr_u2019_;
                        com.spire.presentation.packages.sprvky recoveredValue1692 = recoveredValue1691;
                        int recoveredValue1693 = 0;
                        int recoveredValue1695 = (int)(recoveredValue1693);
                        int recoveredValue1696 = (int)(0);
                        int recoveredValue1723;
                        loopExitrecoveredValue1694: {
                  looprecoveredValue1697: while (true) {
                           com.spire.presentation.packages.sprwvn recoveredValue1698 = ((com.spire.presentation.packages.sprrys)(recoveredValue1692)).spr_u2031_;
                           int recoveredValue1699 = ((com.spire.presentation.packages.sprwvn)(recoveredValue1698)).size();
                           if (recoveredValue1696 >= recoveredValue1699) {
                              recoveredValue1723 = (int)(recoveredValue1695);
                              break loopExitrecoveredValue1694;
                           } else {
                              com.spire.presentation.packages.sprwvn recoveredValue1701 = ((com.spire.presentation.packages.sprrys)(recoveredValue1692)).spr_u2031_;
                              java.lang.Object recoveredValue1702 = ((com.spire.presentation.packages.sprwvn)(recoveredValue1701)).get((int)(recoveredValue1695));
                              java.lang.Class recoveredValue1703 = com.spire.presentation.packages.sprrys.class;
                              java.lang.Object recoveredValue1704 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue1702), (java.lang.Class)(recoveredValue1703));
                              com.spire.presentation.packages.sprrys recoveredValue1705 = (com.spire.presentation.packages.sprrys)((java.lang.Object)(recoveredValue1704));
                              com.spire.presentation.packages.sprrys recoveredValue1706 = recoveredValue1705;
                              joinrecoveredValue1707: {
                        if (recoveredValue1705 == null) {
                                 
                                 break joinrecoveredValue1707;
                              } else {
                                 com.spire.presentation.packages.sprtwr recoveredValue1709 = ((com.spire.presentation.packages.sprrys)(recoveredValue1706)).spr_u232D__u2556_((int)(1036));
                                 java.lang.Class recoveredValue1710 = com.spire.presentation.packages.sprnjy.class;
                                 java.lang.Object recoveredValue1711 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue1709), (java.lang.Class)(recoveredValue1710));
                                 com.spire.presentation.packages.sprnjy recoveredValue1712 = (com.spire.presentation.packages.sprnjy)((java.lang.Object)(recoveredValue1711));
                                 com.spire.presentation.packages.sprnjy recoveredValue1713 = recoveredValue1712;
                                 if (recoveredValue1712 == null) {
                                    
                                    break joinrecoveredValue1707;
                                 } else {
                                    com.spire.presentation.packages.sprmzaa recoveredValue1715 = ((com.spire.presentation.packages.sprnjy)(recoveredValue1713)).spr_u2030__u2590_();
                                    int recoveredValue1716 = ((com.spire.presentation.packages.sprmzaa)(recoveredValue1715)).spr_u2122__u2589_();
                                    int recoveredValue1717 = recoveredValue1716;
                                    java.lang.Integer recoveredValue1718 = java.lang.Integer.valueOf((int)(recoveredValue1716));
                                    ((com.spire.presentation.packages.spragp)(recoveredValue1689)).spr_u257A__u00AC_((java.lang.Object)(recoveredValue1718), (java.lang.Object)(null));
                                    
                                    break joinrecoveredValue1707;
                                 }
                              }
                              }
                              int recoveredValue1720 = recoveredValue1695 + (1);
                              int recoveredValue1721 = (int)(recoveredValue1720);
                              int recoveredValue1722 = (int)(recoveredValue1720);
                              recoveredValue1695 = recoveredValue1721;
                              recoveredValue1696 = recoveredValue1722;
                              continue looprecoveredValue1697;
                           }
                        }
                        }
                        com.spire.presentation.packages.sprtxba recoveredValue1724 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
                        com.spire.presentation.packages.sprvky recoveredValue1725 = ((com.spire.presentation.packages.sprtxba)(recoveredValue1724)).spr_u2019_;
                        com.spire.presentation.packages.spryaz recoveredValue1726 = ((com.spire.presentation.packages.sprvky)(recoveredValue1725)).spr_u232B__u2122_();
                        com.spire.presentation.packages.spraoy recoveredValue1727 = ((com.spire.presentation.packages.spryaz)(recoveredValue1726)).spr_u252D__u258F_();
                        com.spire.presentation.packages.sprppaa recoveredValue1728 = ((com.spire.presentation.packages.spraoy)(recoveredValue1727)).spr_u2030__u2590_();
                        com.spire.presentation.packages.sprkpaa recoveredValue1729 = ((com.spire.presentation.packages.sprppaa)(recoveredValue1728)).spr_u257E__u25A2_();
                        com.spire.presentation.packages.sprkpaa recoveredValue1730 = recoveredValue1729;
                        int recoveredValue1731 = ((com.spire.presentation.packages.spragp)(recoveredValue1689)).size();
                        ((com.spire.presentation.packages.sprkpaa)(recoveredValue1730)).spr_u2109__u25A4_((int)(recoveredValue1731));
                        int recoveredValue1732 = 0;
                        int recoveredValue1734 = (int)(recoveredValue1732);
                        loopExitrecoveredValue1733: {
                  looprecoveredValue1735: while (true) {
                           com.spire.presentation.packages.sprwvn recoveredValue1736 = ((com.spire.presentation.packages.sprkpaa)(recoveredValue1730)).spr_u2581__u25A4_();
                           int recoveredValue1737 = ((com.spire.presentation.packages.sprwvn)(recoveredValue1736)).size();
                           if (recoveredValue1734 >= recoveredValue1737) {
                              
                              break loopExitrecoveredValue1733;
                           } else {
                              com.spire.presentation.packages.sprwvn recoveredValue1739 = ((com.spire.presentation.packages.sprkpaa)(recoveredValue1730)).spr_u2581__u25A4_();
                              java.lang.Object recoveredValue1740 = ((com.spire.presentation.packages.sprwvn)(recoveredValue1739)).get((int)(recoveredValue1734));
                              java.lang.Class recoveredValue1741 = com.spire.presentation.packages.sprjuaa.class;
                              java.lang.Object recoveredValue1742 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue1740), (java.lang.Class)(recoveredValue1741));
                              com.spire.presentation.packages.sprjuaa recoveredValue1743 = (com.spire.presentation.packages.sprjuaa)((java.lang.Object)(recoveredValue1742));
                              com.spire.presentation.packages.sprjuaa recoveredValue1744 = recoveredValue1743;
                              joinrecoveredValue1745: {
                        if (recoveredValue1743 == null) {
                                 
                                 break joinrecoveredValue1745;
                              } else {
                                 int recoveredValue1747 = ((com.spire.presentation.packages.sprjuaa)(recoveredValue1744)).spr_u2031_;
                                 if (recoveredValue1747 == 0) {
                                    
                                    break joinrecoveredValue1745;
                                 } else {
                                    int recoveredValue1749 = ((com.spire.presentation.packages.sprjuaa)(recoveredValue1744)).spr_u2031_;
                                    java.lang.Integer recoveredValue1750 = java.lang.Integer.valueOf((int)(recoveredValue1749));
                                    boolean recoveredValue1751 = ((com.spire.presentation.packages.spragp)(recoveredValue1689)).spr_u215F__u00AC_((java.lang.Object)(recoveredValue1750));
                                    if ((recoveredValue1751 ? 1 : 0) != 0) {
                                       
                                       break joinrecoveredValue1745;
                                    } else {
                                       ((com.spire.presentation.packages.sprjuaa)(recoveredValue1744)).spr_u2031_ = 0;
                                       
                                       break joinrecoveredValue1745;
                                    }
                                 }
                              }
                              }
                              int recoveredValue1754 = recoveredValue1734 + (1);
                              int recoveredValue1755 = (int)(recoveredValue1754);
                              recoveredValue1734 = recoveredValue1755;
                              continue looprecoveredValue1735;
                           }
                        }
                        }
                        recoveredValue1759 = (java.lang.Object)(recoveredValue1689);
                        break tryExitrecoveredValue1686;
                     } catch (com.spire.presentation.packages.sprcqq recoveredValue1757) {
                        com.spire.presentation.packages.spraqaa.spr_u232C__u25A4_((java.lang.Exception)(recoveredValue1757));
                        recoveredValue1759 = (java.lang.Object)(recoveredValue1757);
                        break tryExitrecoveredValue1686;
                     }
                     }
                     recoveredValue1920 = (java.lang.Object)(recoveredValue1759);
                     break joinrecoveredValue1610;
                  } else {
                     int recoveredValue1761 = 0;
                     int recoveredValue1762 = 0;
                     int recoveredValue1763 = (int)(recoveredValue1761);
                     int recoveredValue1764 = (int)(recoveredValue1762);
                     int recoveredValue1765 = (int)(0);
                     looprecoveredValue1766: while (true) {
                        com.spire.presentation.packages.sprwvn recoveredValue1767 = ((com.spire.presentation.packages.sprrys)(recoveredValue1192)).spr_u2031_;
                        int recoveredValue1768 = ((com.spire.presentation.packages.sprwvn)(recoveredValue1767)).size();
                        if (recoveredValue1765 >= recoveredValue1768) {
                           java.lang.Object recoveredValue1842;
                           tryExitrecoveredValue1769: {
                     try {
                              com.spire.presentation.packages.spragp recoveredValue1771 = new com.spire.presentation.packages.spragp();
                              com.spire.presentation.packages.spragp recoveredValue1772 = recoveredValue1771;
                              com.spire.presentation.packages.sprtxba recoveredValue1773 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
                              com.spire.presentation.packages.sprvky recoveredValue1774 = ((com.spire.presentation.packages.sprtxba)(recoveredValue1773)).spr_u2019_;
                              com.spire.presentation.packages.sprvky recoveredValue1775 = recoveredValue1774;
                              int recoveredValue1776 = 0;
                              int recoveredValue1778 = (int)(recoveredValue1776);
                              int recoveredValue1779 = (int)(0);
                              int recoveredValue1806;
                              loopExitrecoveredValue1777: {
                        looprecoveredValue1780: while (true) {
                                 com.spire.presentation.packages.sprwvn recoveredValue1781 = ((com.spire.presentation.packages.sprrys)(recoveredValue1775)).spr_u2031_;
                                 int recoveredValue1782 = ((com.spire.presentation.packages.sprwvn)(recoveredValue1781)).size();
                                 if (recoveredValue1779 >= recoveredValue1782) {
                                    recoveredValue1806 = (int)(recoveredValue1778);
                                    break loopExitrecoveredValue1777;
                                 } else {
                                    com.spire.presentation.packages.sprwvn recoveredValue1784 = ((com.spire.presentation.packages.sprrys)(recoveredValue1775)).spr_u2031_;
                                    java.lang.Object recoveredValue1785 = ((com.spire.presentation.packages.sprwvn)(recoveredValue1784)).get((int)(recoveredValue1778));
                                    java.lang.Class recoveredValue1786 = com.spire.presentation.packages.sprrys.class;
                                    java.lang.Object recoveredValue1787 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue1785), (java.lang.Class)(recoveredValue1786));
                                    com.spire.presentation.packages.sprrys recoveredValue1788 = (com.spire.presentation.packages.sprrys)((java.lang.Object)(recoveredValue1787));
                                    com.spire.presentation.packages.sprrys recoveredValue1789 = recoveredValue1788;
                                    joinrecoveredValue1790: {
                              if (recoveredValue1788 == null) {
                                       
                                       break joinrecoveredValue1790;
                                    } else {
                                       com.spire.presentation.packages.sprtwr recoveredValue1792 = ((com.spire.presentation.packages.sprrys)(recoveredValue1789)).spr_u232D__u2556_((int)(1036));
                                       java.lang.Class recoveredValue1793 = com.spire.presentation.packages.sprnjy.class;
                                       java.lang.Object recoveredValue1794 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue1792), (java.lang.Class)(recoveredValue1793));
                                       com.spire.presentation.packages.sprnjy recoveredValue1795 = (com.spire.presentation.packages.sprnjy)((java.lang.Object)(recoveredValue1794));
                                       com.spire.presentation.packages.sprnjy recoveredValue1796 = recoveredValue1795;
                                       if (recoveredValue1795 == null) {
                                          
                                          break joinrecoveredValue1790;
                                       } else {
                                          com.spire.presentation.packages.sprmzaa recoveredValue1798 = ((com.spire.presentation.packages.sprnjy)(recoveredValue1796)).spr_u2030__u2590_();
                                          int recoveredValue1799 = ((com.spire.presentation.packages.sprmzaa)(recoveredValue1798)).spr_u2122__u2589_();
                                          int recoveredValue1800 = recoveredValue1799;
                                          java.lang.Integer recoveredValue1801 = java.lang.Integer.valueOf((int)(recoveredValue1799));
                                          ((com.spire.presentation.packages.spragp)(recoveredValue1772)).spr_u257A__u00AC_((java.lang.Object)(recoveredValue1801), (java.lang.Object)(null));
                                          
                                          break joinrecoveredValue1790;
                                       }
                                    }
                                    }
                                    int recoveredValue1803 = recoveredValue1778 + (1);
                                    int recoveredValue1804 = (int)(recoveredValue1803);
                                    int recoveredValue1805 = (int)(recoveredValue1803);
                                    recoveredValue1778 = recoveredValue1804;
                                    recoveredValue1779 = recoveredValue1805;
                                    continue looprecoveredValue1780;
                                 }
                              }
                              }
                              com.spire.presentation.packages.sprtxba recoveredValue1807 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
                              com.spire.presentation.packages.sprvky recoveredValue1808 = ((com.spire.presentation.packages.sprtxba)(recoveredValue1807)).spr_u2019_;
                              com.spire.presentation.packages.spryaz recoveredValue1809 = ((com.spire.presentation.packages.sprvky)(recoveredValue1808)).spr_u232B__u2122_();
                              com.spire.presentation.packages.spraoy recoveredValue1810 = ((com.spire.presentation.packages.spryaz)(recoveredValue1809)).spr_u252D__u258F_();
                              com.spire.presentation.packages.sprppaa recoveredValue1811 = ((com.spire.presentation.packages.spraoy)(recoveredValue1810)).spr_u2030__u2590_();
                              com.spire.presentation.packages.sprkpaa recoveredValue1812 = ((com.spire.presentation.packages.sprppaa)(recoveredValue1811)).spr_u257E__u25A2_();
                              com.spire.presentation.packages.sprkpaa recoveredValue1813 = recoveredValue1812;
                              int recoveredValue1814 = ((com.spire.presentation.packages.spragp)(recoveredValue1772)).size();
                              ((com.spire.presentation.packages.sprkpaa)(recoveredValue1813)).spr_u2109__u25A4_((int)(recoveredValue1814));
                              int recoveredValue1815 = 0;
                              int recoveredValue1817 = (int)(recoveredValue1815);
                              loopExitrecoveredValue1816: {
                        looprecoveredValue1818: while (true) {
                                 com.spire.presentation.packages.sprwvn recoveredValue1819 = ((com.spire.presentation.packages.sprkpaa)(recoveredValue1813)).spr_u2581__u25A4_();
                                 int recoveredValue1820 = ((com.spire.presentation.packages.sprwvn)(recoveredValue1819)).size();
                                 if (recoveredValue1817 >= recoveredValue1820) {
                                    
                                    break loopExitrecoveredValue1816;
                                 } else {
                                    com.spire.presentation.packages.sprwvn recoveredValue1822 = ((com.spire.presentation.packages.sprkpaa)(recoveredValue1813)).spr_u2581__u25A4_();
                                    java.lang.Object recoveredValue1823 = ((com.spire.presentation.packages.sprwvn)(recoveredValue1822)).get((int)(recoveredValue1817));
                                    java.lang.Class recoveredValue1824 = com.spire.presentation.packages.sprjuaa.class;
                                    java.lang.Object recoveredValue1825 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue1823), (java.lang.Class)(recoveredValue1824));
                                    com.spire.presentation.packages.sprjuaa recoveredValue1826 = (com.spire.presentation.packages.sprjuaa)((java.lang.Object)(recoveredValue1825));
                                    com.spire.presentation.packages.sprjuaa recoveredValue1827 = recoveredValue1826;
                                    joinrecoveredValue1828: {
                              if (recoveredValue1826 == null) {
                                       
                                       break joinrecoveredValue1828;
                                    } else {
                                       int recoveredValue1830 = ((com.spire.presentation.packages.sprjuaa)(recoveredValue1827)).spr_u2031_;
                                       if (recoveredValue1830 == 0) {
                                          
                                          break joinrecoveredValue1828;
                                       } else {
                                          int recoveredValue1832 = ((com.spire.presentation.packages.sprjuaa)(recoveredValue1827)).spr_u2031_;
                                          java.lang.Integer recoveredValue1833 = java.lang.Integer.valueOf((int)(recoveredValue1832));
                                          boolean recoveredValue1834 = ((com.spire.presentation.packages.spragp)(recoveredValue1772)).spr_u215F__u00AC_((java.lang.Object)(recoveredValue1833));
                                          if ((recoveredValue1834 ? 1 : 0) != 0) {
                                             
                                             break joinrecoveredValue1828;
                                          } else {
                                             ((com.spire.presentation.packages.sprjuaa)(recoveredValue1827)).spr_u2031_ = 0;
                                             
                                             break joinrecoveredValue1828;
                                          }
                                       }
                                    }
                                    }
                                    int recoveredValue1837 = recoveredValue1817 + (1);
                                    int recoveredValue1838 = (int)(recoveredValue1837);
                                    recoveredValue1817 = recoveredValue1838;
                                    continue looprecoveredValue1818;
                                 }
                              }
                              }
                              recoveredValue1842 = (java.lang.Object)(recoveredValue1772);
                              break tryExitrecoveredValue1769;
                           } catch (com.spire.presentation.packages.sprcqq recoveredValue1840) {
                              com.spire.presentation.packages.spraqaa.spr_u232C__u25A4_((java.lang.Exception)(recoveredValue1840));
                              recoveredValue1842 = (java.lang.Object)(recoveredValue1840);
                              break tryExitrecoveredValue1769;
                           }
                           }
                           recoveredValue1920 = (java.lang.Object)(recoveredValue1842);
                           break joinrecoveredValue1610;
                        } else {
                           com.spire.presentation.packages.sprwvn recoveredValue1844 = ((com.spire.presentation.packages.sprrys)(recoveredValue1192)).spr_u2031_;
                           java.lang.Object recoveredValue1845 = ((com.spire.presentation.packages.sprwvn)(recoveredValue1844)).get((int)(recoveredValue1764));
                           java.lang.Class recoveredValue1846 = com.spire.presentation.packages.spreaz.class;
                           java.lang.Object recoveredValue1847 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue1845), (java.lang.Class)(recoveredValue1846));
                           com.spire.presentation.packages.spreaz recoveredValue1848 = (com.spire.presentation.packages.spreaz)((java.lang.Object)(recoveredValue1847));
                           com.spire.presentation.packages.spreaz recoveredValue1849 = recoveredValue1848;
                           int recoveredValue1915;
                           joinrecoveredValue1850: {
                     if (recoveredValue1848 == null) {
                              recoveredValue1915 = (int)(recoveredValue1763);
                              break joinrecoveredValue1850;
                           } else {
                              com.spire.presentation.packages.sprwvn recoveredValue1852 = ((com.spire.presentation.packages.sprrys)(recoveredValue1849)).spr_u2031_;
                              int recoveredValue1853 = ((com.spire.presentation.packages.sprwvn)(recoveredValue1852)).size();
                              joinrecoveredValue1854: {
                        if (recoveredValue1853 != 3) {
                                 com.spire.presentation.packages.sprwvn recoveredValue1855 = ((com.spire.presentation.packages.sprrys)(recoveredValue1849)).spr_u2031_;
                                 int recoveredValue1856 = ((com.spire.presentation.packages.sprwvn)(recoveredValue1855)).size();
                                 if (recoveredValue1856 != 2) {
                                    
                                    break joinrecoveredValue1854;
                                 } else {
                                    com.spire.presentation.packages.sprwvn recoveredValue1858 = ((com.spire.presentation.packages.sprvsaa)(recoveredValue1609)).spr_u244A__u25A4_();
                                    int recoveredValue1859 = ((com.spire.presentation.packages.sprwvn)(recoveredValue1858)).size();
                                    if (recoveredValue1859 <= recoveredValue1763) {
                                       
                                       break joinrecoveredValue1854;
                                    } else {
                                       com.spire.presentation.packages.sprwvn recoveredValue1861 = ((com.spire.presentation.packages.sprrys)(recoveredValue1849)).spr_u2031_;
                                       com.spire.presentation.packages.sprxez recoveredValue1867 = new com.spire.presentation.packages.sprxez((java.lang.String)((((com.spire.presentation.packages.sprawaa)(((com.spire.presentation.packages.sprawaa)((java.lang.Object)((((com.spire.presentation.packages.sprwvn)((((com.spire.presentation.packages.sprvsaa)(recoveredValue1609)).spr_u244A__u25A4_()))).get((int)(recoveredValue1763)))))))).spr_u2547__u232E_())), (short)((short)(3)));
                                       int recoveredValue1868 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue1861), (java.lang.Object)(recoveredValue1867));
                                       
                                       break joinrecoveredValue1854;
                                    }
                                 }
                              } else {
                                 com.spire.presentation.packages.sprwvn recoveredValue1870 = ((com.spire.presentation.packages.sprrys)(recoveredValue1849)).spr_u2031_;
                                 java.lang.Object recoveredValue1871 = ((com.spire.presentation.packages.sprwvn)(recoveredValue1870)).get((int)(2));
                                 boolean recoveredValue1872 = ((java.lang.Object)(recoveredValue1871) instanceof com.spire.presentation.packages.sprxez);
                                 if ((recoveredValue1872 ? 1 : 0) == 0) {
                                    com.spire.presentation.packages.sprwvn recoveredValue1873 = ((com.spire.presentation.packages.sprrys)(recoveredValue1849)).spr_u2031_;
                                    int recoveredValue1874 = ((com.spire.presentation.packages.sprwvn)(recoveredValue1873)).size();
                                    if (recoveredValue1874 != 2) {
                                       
                                       break joinrecoveredValue1854;
                                    } else {
                                       com.spire.presentation.packages.sprwvn recoveredValue1876 = ((com.spire.presentation.packages.sprvsaa)(recoveredValue1609)).spr_u244A__u25A4_();
                                       int recoveredValue1877 = ((com.spire.presentation.packages.sprwvn)(recoveredValue1876)).size();
                                       if (recoveredValue1877 <= recoveredValue1763) {
                                          
                                          break joinrecoveredValue1854;
                                       } else {
                                          com.spire.presentation.packages.sprwvn recoveredValue1879 = ((com.spire.presentation.packages.sprrys)(recoveredValue1849)).spr_u2031_;
                                          com.spire.presentation.packages.sprxez recoveredValue1885 = new com.spire.presentation.packages.sprxez((java.lang.String)((((com.spire.presentation.packages.sprawaa)(((com.spire.presentation.packages.sprawaa)((java.lang.Object)((((com.spire.presentation.packages.sprwvn)((((com.spire.presentation.packages.sprvsaa)(recoveredValue1609)).spr_u244A__u25A4_()))).get((int)(recoveredValue1763)))))))).spr_u2547__u232E_())), (short)((short)(3)));
                                          int recoveredValue1886 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue1879), (java.lang.Object)(recoveredValue1885));
                                          
                                          break joinrecoveredValue1854;
                                       }
                                    }
                                 } else {
                                    com.spire.presentation.packages.sprwvn recoveredValue1888 = ((com.spire.presentation.packages.sprvsaa)(recoveredValue1609)).spr_u244A__u25A4_();
                                    int recoveredValue1889 = ((com.spire.presentation.packages.sprwvn)(recoveredValue1888)).size();
                                    if (recoveredValue1889 <= recoveredValue1763) {
                                       com.spire.presentation.packages.sprwvn recoveredValue1890 = ((com.spire.presentation.packages.sprrys)(recoveredValue1849)).spr_u2031_;
                                       int recoveredValue1891 = ((com.spire.presentation.packages.sprwvn)(recoveredValue1890)).size();
                                       if (recoveredValue1891 != 2) {
                                          
                                          break joinrecoveredValue1854;
                                       } else {
                                          com.spire.presentation.packages.sprwvn recoveredValue1893 = ((com.spire.presentation.packages.sprvsaa)(recoveredValue1609)).spr_u244A__u25A4_();
                                          int recoveredValue1894 = ((com.spire.presentation.packages.sprwvn)(recoveredValue1893)).size();
                                          if (recoveredValue1894 <= recoveredValue1763) {
                                             
                                             break joinrecoveredValue1854;
                                          } else {
                                             com.spire.presentation.packages.sprwvn recoveredValue1896 = ((com.spire.presentation.packages.sprrys)(recoveredValue1849)).spr_u2031_;
                                             com.spire.presentation.packages.sprxez recoveredValue1902 = new com.spire.presentation.packages.sprxez((java.lang.String)((((com.spire.presentation.packages.sprawaa)(((com.spire.presentation.packages.sprawaa)((java.lang.Object)((((com.spire.presentation.packages.sprwvn)((((com.spire.presentation.packages.sprvsaa)(recoveredValue1609)).spr_u244A__u25A4_()))).get((int)(recoveredValue1763)))))))).spr_u2547__u232E_())), (short)((short)(3)));
                                             int recoveredValue1903 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue1896), (java.lang.Object)(recoveredValue1902));
                                             
                                             break joinrecoveredValue1854;
                                          }
                                       }
                                    } else {
                                       com.spire.presentation.packages.sprwvn recoveredValue1905 = ((com.spire.presentation.packages.sprrys)(recoveredValue1849)).spr_u2031_;
                                       java.lang.Object recoveredValue1906 = ((com.spire.presentation.packages.sprwvn)(recoveredValue1905)).get((int)(2));
                                       com.spire.presentation.packages.sprxez recoveredValue1907 = (com.spire.presentation.packages.sprxez)((java.lang.Object)(recoveredValue1906));
                                       com.spire.presentation.packages.sprwvn recoveredValue1908 = ((com.spire.presentation.packages.sprvsaa)(recoveredValue1609)).spr_u244A__u25A4_();
                                       java.lang.Object recoveredValue1909 = ((com.spire.presentation.packages.sprwvn)(recoveredValue1908)).get((int)(recoveredValue1763));
                                       com.spire.presentation.packages.sprawaa recoveredValue1910 = (com.spire.presentation.packages.sprawaa)((java.lang.Object)(recoveredValue1909));
                                       java.lang.String recoveredValue1911 = ((com.spire.presentation.packages.sprawaa)(recoveredValue1910)).spr_u2547__u232E_();
                                       ((com.spire.presentation.packages.sprxez)(recoveredValue1907)).spr_u25A2__u2530_((java.lang.String)(recoveredValue1911));
                                       
                                       break joinrecoveredValue1854;
                                    }
                                 }
                              }
                              }
                              int recoveredValue1913 = recoveredValue1763 + (1);
                              recoveredValue1915 = (int)(recoveredValue1913);
                              break joinrecoveredValue1850;
                           }
                           }
                           int recoveredValue1916 = recoveredValue1764 + (1);
                           int recoveredValue1917 = (int)(recoveredValue1915);
                           int recoveredValue1918 = (int)(recoveredValue1916);
                           int recoveredValue1919 = (int)(recoveredValue1916);
                           recoveredValue1763 = recoveredValue1917;
                           recoveredValue1764 = recoveredValue1918;
                           recoveredValue1765 = recoveredValue1919;
                           continue looprecoveredValue1766;
                        }
                     }
                  }
               }
               }
               com.spire.presentation.packages.sprmzba recoveredValue1922 = new com.spire.presentation.packages.sprmzba((com.spire.presentation.packages.sprrbca)(this));
               ((com.spire.presentation.packages.sprrbca)(this)).spr_u233B_ = recoveredValue1922;
               int recoveredValue1923 = 0;
               int recoveredValue1924 = (int)(recoveredValue1923);
               int recoveredValue1925 = (int)(0);
               looprecoveredValue1926: while (true) {
                  com.spire.presentation.packages.sprtxba recoveredValue1927 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
                  com.spire.presentation.packages.sprwvn recoveredValue1928 = ((com.spire.presentation.packages.sprtxba)(recoveredValue1927)).spr_u00AE_;
                  int recoveredValue1929 = ((com.spire.presentation.packages.sprwvn)(recoveredValue1928)).size();
                  if (recoveredValue1925 >= recoveredValue1929) {
                     com.spire.presentation.packages.sprtxba recoveredValue1930 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
                     ((com.spire.presentation.packages.sprtxba)(recoveredValue1930)).spr_u203C_ = null;
                     return;
                  } else {
                     com.spire.presentation.packages.sprtxba recoveredValue1931 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
                     com.spire.presentation.packages.sprwvn recoveredValue1932 = ((com.spire.presentation.packages.sprtxba)(recoveredValue1931)).spr_u00AE_;
                     java.lang.Object recoveredValue1933 = ((com.spire.presentation.packages.sprwvn)(recoveredValue1932)).get((int)(recoveredValue1924));
                     com.spire.presentation.ClickHyperlink recoveredValue1934 = (com.spire.presentation.ClickHyperlink)((java.lang.Object)(recoveredValue1933));
                     com.spire.presentation.packages.sprtxba recoveredValue1935 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
                     int recoveredValue1936 = recoveredValue1924 + (1);
                     com.spire.presentation.collections.SlideCollection recoveredValue1937 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u250A__u3181_();
                     ((com.spire.presentation.ClickHyperlink)(recoveredValue1934)).spr_u2513__u2157_((com.spire.presentation.packages.sprtxba)(recoveredValue1935), (com.spire.presentation.collections.SlideCollection)(recoveredValue1937));
                     int recoveredValue1938 = (int)(recoveredValue1936);
                     int recoveredValue1939 = (int)(recoveredValue1936);
                     recoveredValue1924 = recoveredValue1938;
                     recoveredValue1925 = recoveredValue1939;
                     continue looprecoveredValue1926;
                  }
               }
         
               }
               com.spire.presentation.packages.sprtxba recoveredValue1940 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
               com.spire.presentation.packages.sprvky recoveredValue1941 = ((com.spire.presentation.packages.sprtxba)(recoveredValue1940)).spr_u2019_;
               com.spire.presentation.packages.spryaz recoveredValue1942 = ((com.spire.presentation.packages.sprvky)(recoveredValue1941)).spr_u232B__u2122_();
               com.spire.presentation.packages.sprjsy recoveredValue1943 = ((com.spire.presentation.packages.spryaz)(recoveredValue1942)).spr_u2532__u2590_();
               com.spire.presentation.packages.sprtwr recoveredValue1944 = ((com.spire.presentation.packages.sprjsy)(recoveredValue1943)).spr_u232D__u2556_((int)(5000));
               java.lang.Class recoveredValue1945 = com.spire.presentation.packages.sprusy.class;
               java.lang.Object recoveredValue1946 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue1944), (java.lang.Class)(recoveredValue1945));
               com.spire.presentation.packages.sprusy recoveredValue1947 = (com.spire.presentation.packages.sprusy)((java.lang.Object)(recoveredValue1946));
               com.spire.presentation.packages.sprusy recoveredValue1948 = recoveredValue1947;
               java.lang.Object recoveredValue1989;
               com.spire.presentation.packages.sprtwr recoveredValue1990;
               java.lang.Object recoveredValue1991;
               java.lang.Object recoveredValue1992;
               joinrecoveredValue1949: {
         if (recoveredValue1947 == null) {
                  recoveredValue1989 = (java.lang.Object)(recoveredValue820);
         recoveredValue1990 = (com.spire.presentation.packages.sprtwr)(recoveredValue821);
         recoveredValue1991 = (java.lang.Object)(recoveredValue822);
         recoveredValue1992 = (java.lang.Object)(recoveredValue823);
                  break joinrecoveredValue1949;
               } else {
                  java.lang.String recoveredValue1951 = "\u0014e\u0014j\u001bnr";
                  java.lang.String recoveredValue1952 = com.spire.presentation.packages.sprfke.spr_u2156__u201C_((java.lang.String)(recoveredValue1951));
                  com.spire.presentation.packages.sprqpy recoveredValue1953 = ((com.spire.presentation.packages.sprusy)(recoveredValue1948)).spr_u258D__u2587_((java.lang.String)(recoveredValue1952));
                  com.spire.presentation.packages.sprqpy recoveredValue1954 = recoveredValue1953;
                  if (recoveredValue1953 == null) {
                     recoveredValue1989 = (java.lang.Object)(recoveredValue1954);
         recoveredValue1990 = (com.spire.presentation.packages.sprtwr)(recoveredValue821);
         recoveredValue1991 = (java.lang.Object)(recoveredValue822);
         recoveredValue1992 = (java.lang.Object)(recoveredValue823);
                     break joinrecoveredValue1949;
                  } else {
                     com.spire.presentation.packages.sprets recoveredValue1956 = ((com.spire.presentation.packages.sprqpy)(recoveredValue1954)).spr_u2530__u258F_();
                     if (recoveredValue1956 == null) {
                        recoveredValue1989 = (java.lang.Object)(recoveredValue1954);
         recoveredValue1990 = (com.spire.presentation.packages.sprtwr)(recoveredValue821);
         recoveredValue1991 = (java.lang.Object)(recoveredValue822);
         recoveredValue1992 = (java.lang.Object)(recoveredValue823);
                        break joinrecoveredValue1949;
                     } else {
                        com.spire.presentation.packages.sprets recoveredValue1958 = ((com.spire.presentation.packages.sprqpy)(recoveredValue1954)).spr_u2530__u258F_();
                        com.spire.presentation.packages.sprtwr recoveredValue1959 = ((com.spire.presentation.packages.sprets)(recoveredValue1958)).spr_u232D__u2556_((int)(2040));
                        java.lang.Class recoveredValue1960 = com.spire.presentation.packages.sprgcz.class;
                        java.lang.Object recoveredValue1961 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue1959), (java.lang.Class)(recoveredValue1960));
                        com.spire.presentation.packages.sprgcz recoveredValue1962 = (com.spire.presentation.packages.sprgcz)((java.lang.Object)(recoveredValue1961));
                        com.spire.presentation.packages.sprgcz recoveredValue1963 = recoveredValue1962;
                        if (recoveredValue1962 == null) {
                           recoveredValue1989 = (java.lang.Object)(recoveredValue1954);
         recoveredValue1990 = (com.spire.presentation.packages.sprtwr)(recoveredValue1963);
         recoveredValue1991 = (java.lang.Object)(recoveredValue822);
         recoveredValue1992 = (java.lang.Object)(recoveredValue823);
                           break joinrecoveredValue1949;
                        } else {
                           com.spire.presentation.packages.sprwvn recoveredValue1965 = ((com.spire.presentation.packages.sprrys)(recoveredValue1963)).spr_u2031_;
                           com.spire.presentation.packages.sprwvn recoveredValue1966 = recoveredValue1965;
                           int recoveredValue1967 = 0;
                           java.util.Iterator recoveredValue1968 = ((java.lang.Iterable)(recoveredValue1966)).iterator();
                           java.util.Iterator recoveredValue1969 = recoveredValue1968;
                           int recoveredValue1970 = (int)(recoveredValue1967);
                           java.lang.Object recoveredValue1971 = (java.lang.Object)(recoveredValue823);
                           java.util.Iterator recoveredValue1972 = (java.util.Iterator)(recoveredValue1968);
                           looprecoveredValue1973: while (true) {
                              boolean recoveredValue1974 = ((java.util.Iterator)(recoveredValue1972)).hasNext();
                              if ((recoveredValue1974 ? 1 : 0) == 0) {
                                 recoveredValue1989 = (java.lang.Object)(recoveredValue1954);
         recoveredValue1990 = (com.spire.presentation.packages.sprtwr)(recoveredValue1963);
         recoveredValue1991 = (java.lang.Object)(recoveredValue1966);
         recoveredValue1992 = (java.lang.Object)(recoveredValue1971);
                                 break joinrecoveredValue1949;
                              } else {
                                 java.lang.Object recoveredValue1976 = ((java.util.Iterator)(recoveredValue1969)).next();
                                 com.spire.presentation.packages.sprouy recoveredValue1977 = (com.spire.presentation.packages.sprouy)((java.lang.Object)(recoveredValue1976));
                                 com.spire.presentation.packages.sprouy recoveredValue1978 = recoveredValue1977;
                                 com.spire.presentation.packages.sprtxba recoveredValue1979 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
                                 com.spire.presentation.packages.sprmy recoveredValue1980 = ((com.spire.presentation.packages.sprtxba)(recoveredValue1979)).spr_u203C_;
                                 java.lang.Integer recoveredValue1981 = java.lang.Integer.valueOf((int)(recoveredValue1970));
                                 com.spire.presentation.collections.ImageCollection recoveredValue1982 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u258A__uFEFF__u2014_;
                                 int recoveredValue1983 = recoveredValue1970 + (1);
                                 com.spire.presentation.packages.spripaa recoveredValue1984 = ((com.spire.presentation.packages.sprouy)(recoveredValue1978)).spr_u2529__u2545_();
                                 com.spire.presentation.drawing.IImageData recoveredValue1985 = ((com.spire.presentation.collections.ImageCollection)(recoveredValue1982)).spr_u2247__u3027_((com.spire.presentation.packages.spripaa)(recoveredValue1984));
                                 ((com.spire.presentation.packages.sprmy)(recoveredValue1980)).spr_u2545__u00AC_((java.lang.Object)(recoveredValue1981), (java.lang.Object)(recoveredValue1985));
                                 int recoveredValue1986 = (int)(recoveredValue1983);
                                 java.lang.Object recoveredValue1987 = (java.lang.Object)(recoveredValue1978);
                                 java.util.Iterator recoveredValue1988 = (java.util.Iterator)(recoveredValue1969);
                                 recoveredValue1970 = recoveredValue1986;
                                 recoveredValue1971 = recoveredValue1987;
                                 recoveredValue1972 = recoveredValue1988;
                                 continue looprecoveredValue1973;
                              }
                           }
                        }
                     }
                  }
               }
               }
               com.spire.presentation.packages.sprtxba recoveredValue1993 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
               com.spire.presentation.packages.sprvky recoveredValue1994 = ((com.spire.presentation.packages.sprtxba)(recoveredValue1993)).spr_u2019_;
               com.spire.presentation.packages.spryaz recoveredValue1995 = ((com.spire.presentation.packages.sprvky)(recoveredValue1994)).spr_u232B__u2122_();
               com.spire.presentation.packages.sprgxy recoveredValue1996 = ((com.spire.presentation.packages.spryaz)(recoveredValue1995)).spr_u2585__u258F_();
               com.spire.presentation.packages.sprgyy recoveredValue1997 = ((com.spire.presentation.packages.sprgxy)(recoveredValue1996)).spr_u2583__u251E_();
               com.spire.presentation.packages.sprgyy recoveredValue1998 = recoveredValue1997;
               com.spire.presentation.packages.sprwvn recoveredValue2000 = new com.spire.presentation.packages.sprwvn();
               com.spire.presentation.packages.sprwvn recoveredValue2001 = recoveredValue2000;
               int recoveredValue2002 = 0;
               int recoveredValue2004 = (int)(recoveredValue2002);
               int recoveredValue2005 = (int)(0);
               int recoveredValue2025;
               loopExitrecoveredValue2003: {
         looprecoveredValue2006: while (true) {
                  com.spire.presentation.packages.sprwvn recoveredValue2007 = ((com.spire.presentation.packages.sprrys)(recoveredValue1998)).spr_u2031_;
                  int recoveredValue2008 = ((com.spire.presentation.packages.sprwvn)(recoveredValue2007)).size();
                  if (recoveredValue2005 >= recoveredValue2008) {
                     recoveredValue2025 = (int)(recoveredValue2004);
                     break loopExitrecoveredValue2003;
                  } else {
                     com.spire.presentation.packages.sprwvn recoveredValue2010 = ((com.spire.presentation.packages.sprrys)(recoveredValue1998)).spr_u2031_;
                     java.lang.Object recoveredValue2011 = ((com.spire.presentation.packages.sprwvn)(recoveredValue2010)).get((int)(recoveredValue2004));
                     boolean recoveredValue2012 = ((java.lang.Object)(recoveredValue2011) instanceof com.spire.presentation.packages.sprqdz);
                     joinrecoveredValue2013: {
               if ((recoveredValue2012 ? 1 : 0) == 0) {
                        
                        break joinrecoveredValue2013;
                     } else {
                        com.spire.presentation.TextFont recoveredValue2019 = new com.spire.presentation.TextFont((com.spire.presentation.packages.sprqdz)(((com.spire.presentation.packages.sprqdz)((java.lang.Object)((((com.spire.presentation.packages.sprwvn)((((com.spire.presentation.packages.sprrys)(recoveredValue1998)).spr_u2031_))).get((int)(recoveredValue2004))))))));
                        int recoveredValue2020 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue2001), (java.lang.Object)(recoveredValue2019));
                        
                        break joinrecoveredValue2013;
                     }
                     }
                     int recoveredValue2022 = recoveredValue2004 + (1);
                     int recoveredValue2023 = (int)(recoveredValue2022);
                     int recoveredValue2024 = (int)(recoveredValue2022);
                     recoveredValue2004 = recoveredValue2023;
                     recoveredValue2005 = recoveredValue2024;
                     continue looprecoveredValue2006;
                  }
               }
               }
               java.util.ArrayList recoveredValue2027 = new java.util.ArrayList();
               java.util.ArrayList recoveredValue2028 = recoveredValue2027;
               boolean recoveredValue2029 = ((java.util.ArrayList)(recoveredValue2028)).addAll((java.util.Collection)(recoveredValue2001));
               com.spire.presentation.packages.sprtxba recoveredValue2030 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
               java.lang.Class recoveredValue2031 = com.spire.presentation.TextFont.class;
               java.lang.Object[] recoveredValue2032 = com.spire.presentation.packages.sprovja.spr_u2509__u2444__uFEFF__u2014_((java.util.ArrayList)(recoveredValue2028), (java.lang.Class)(recoveredValue2031));
               com.spire.presentation.TextFont[] recoveredValue2033 = (com.spire.presentation.TextFont[])((java.lang.Object)(recoveredValue2032));
               com.spire.presentation.TextFont[] recoveredValue2034 = (com.spire.presentation.TextFont[])((java.lang.Object)(recoveredValue2033));
               ((com.spire.presentation.packages.sprtxba)(recoveredValue2030)).spr_u00A7_ = recoveredValue2034;
               com.spire.presentation.TextStyle recoveredValue2035 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u2509_;
               com.spire.presentation.packages.sprtxba recoveredValue2036 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
               com.spire.presentation.packages.spryaz recoveredValue2037 = ((com.spire.presentation.packages.sprtxba)(recoveredValue2036)).spr_u2031_;
               com.spire.presentation.packages.sprgxy recoveredValue2038 = ((com.spire.presentation.packages.spryaz)(recoveredValue2037)).spr_u2585__u258F_();
               com.spire.presentation.packages.sprszaa recoveredValue2039 = com.spire.presentation.packages.sprszaa.spr_u203C_;
               com.spire.presentation.packages.sprioy recoveredValue2040 = ((com.spire.presentation.packages.sprgxy)(recoveredValue2038)).spr_u2521__u258F_((com.spire.presentation.packages.sprszaa)(recoveredValue2039));
               com.spire.presentation.packages.sprtxba recoveredValue2041 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
               ((com.spire.presentation.TextStyle)(recoveredValue2035)).spr_u257A__u3028_((com.spire.presentation.packages.sprioy)(recoveredValue2040), (com.spire.presentation.packages.sprtxba)(recoveredValue2041));
               com.spire.presentation.packages.sprtxba recoveredValue2042 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
               com.spire.presentation.packages.sprvky recoveredValue2043 = ((com.spire.presentation.packages.sprtxba)(recoveredValue2042)).spr_u2019_;
               com.spire.presentation.packages.sprwvn recoveredValue2044 = ((com.spire.presentation.packages.sprvky)(recoveredValue2043)).spr_u251A__u2590_();
               com.spire.presentation.packages.sprwvn recoveredValue2045 = recoveredValue2044;
               int recoveredValue2046 = 0;
               int recoveredValue2048 = (int)(recoveredValue2046);
               java.lang.Object recoveredValue2049 = (java.lang.Object)(recoveredValue1992);
               java.lang.Object recoveredValue2050 = (java.lang.Object)(recoveredValue824);
               int recoveredValue2051 = (int)(0);
               int recoveredValue2107;
               java.lang.Object recoveredValue2108;
               java.lang.Object recoveredValue2109;
               loopExitrecoveredValue2047: {
         looprecoveredValue2052: while (true) {
                  int recoveredValue2053 = ((com.spire.presentation.packages.sprwvn)(recoveredValue2045)).size();
                  if (recoveredValue2051 >= recoveredValue2053) {
                     recoveredValue2107 = (int)(recoveredValue2048);
         recoveredValue2108 = (java.lang.Object)(recoveredValue2049);
         recoveredValue2109 = (java.lang.Object)(recoveredValue2050);
                     break loopExitrecoveredValue2047;
                  } else {
                     java.lang.Object recoveredValue2055 = null;
                     java.lang.Object recoveredValue2056 = ((com.spire.presentation.packages.sprwvn)(recoveredValue2045)).get((int)(recoveredValue2048));
                     com.spire.presentation.packages.sprljy recoveredValue2057 = (com.spire.presentation.packages.sprljy)((java.lang.Object)(recoveredValue2056));
                     com.spire.presentation.packages.sprljy recoveredValue2058 = recoveredValue2057;
                     com.spire.presentation.packages.sprgoca[] recoveredValue2059 = new com.spire.presentation.packages.sprgoca[1];
                     ((java.lang.Object[])(recoveredValue2059))[0] = recoveredValue2055;
                     com.spire.presentation.packages.sprgoca[] recoveredValue2060 = recoveredValue2059;
                     com.spire.presentation.packages.sprwmca recoveredValue2063 = new com.spire.presentation.packages.sprwmca((com.spire.presentation.packages.sprrbca)(this), (com.spire.presentation.packages.sprljy)(recoveredValue2058), (com.spire.presentation.packages.sprtxba)((((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_)), (com.spire.presentation.packages.sprgoca[])(recoveredValue2060));
                     com.spire.presentation.packages.sprwmca recoveredValue2064 = recoveredValue2063;
                     com.spire.presentation.packages.sprgoca recoveredValue2065 = recoveredValue2060[0];
                     com.spire.presentation.packages.sprgoca recoveredValue2066 = recoveredValue2065;
                     com.spire.presentation.packages.sprtxba recoveredValue2067 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
                     com.spire.presentation.packages.spryaz recoveredValue2068 = ((com.spire.presentation.packages.sprtxba)(recoveredValue2067)).spr_u2031_;
                     int recoveredValue2069 = ((com.spire.presentation.packages.sprljy)(recoveredValue2058)).spr_u2521__u2543_();
                     long recoveredValue2070 = (long)(recoveredValue2069);
                     com.spire.presentation.packages.sprwvn recoveredValue2071 = ((com.spire.presentation.packages.spryaz)(recoveredValue2068)).spr_u2594__u2588_((long)(recoveredValue2070));
                     com.spire.presentation.packages.sprwvn recoveredValue2072 = recoveredValue2071;
                     java.lang.Object recoveredValue2073 = ((com.spire.presentation.packages.sprwvn)(recoveredValue2071)).get((int)(0));
                     com.spire.presentation.packages.sprqjy recoveredValue2074 = (com.spire.presentation.packages.sprqjy)((java.lang.Object)(recoveredValue2073));
                     com.spire.presentation.packages.sprqjy recoveredValue2075 = recoveredValue2074;
                     java.lang.Class recoveredValue2076 = com.spire.presentation.packages.spraky.class;
                     com.spire.presentation.packages.sprtwr recoveredValue2077 = ((com.spire.presentation.packages.sprqjy)(recoveredValue2074)).spr_u2519__u2590_((java.lang.Class)(recoveredValue2076));
                     com.spire.presentation.packages.spraky recoveredValue2078 = (com.spire.presentation.packages.spraky)((java.lang.Object)(recoveredValue2077));
                     com.spire.presentation.packages.spraky recoveredValue2079 = recoveredValue2078;
                     long recoveredValue2080 = ((com.spire.presentation.packages.spraky)(recoveredValue2079)).spr_u25A1__u2541_();
                     long recoveredValue2081 = (recoveredValue2080 & 4294967295L);
                     ((com.spire.presentation.packages.sprwmca)(recoveredValue2064)).spr_uFE34__u2154_((long)(recoveredValue2081));
                     com.spire.presentation.packages.sprtxba recoveredValue2082 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
                     long recoveredValue2083 = ((com.spire.presentation.packages.sprwmca)(recoveredValue2064)).getSlideID();
                     long recoveredValue2084 = (recoveredValue2083 & 4294967295L);
                     ((com.spire.presentation.packages.sprtxba)(recoveredValue2082)).spr_u215F__u2153_((long)(recoveredValue2084), (com.spire.presentation.packages.sprgoca)(recoveredValue2066));
                     long recoveredValue2085 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u2519_;
                     long recoveredValue2086 = (recoveredValue2085 & 4294967295L);
                     long recoveredValue2087 = ((com.spire.presentation.packages.spraky)(recoveredValue2079)).spr_u25A1__u2541_();
                     long recoveredValue2088 = (recoveredValue2087 & 4294967295L);
                     int recoveredValue2089 = (recoveredValue2086 > recoveredValue2088 ? 1 : recoveredValue2086 == recoveredValue2088 ? 0 : -1);
                     joinrecoveredValue2090: {
               if (recoveredValue2089 >= 0) {
                        
                        break joinrecoveredValue2090;
                     } else {
                        long recoveredValue2092 = ((com.spire.presentation.packages.spraky)(recoveredValue2079)).spr_u25A1__u2541_();
                        long recoveredValue2093 = (recoveredValue2092 & 4294967295L);
                        ((com.spire.presentation.packages.sprrbca)(this)).spr_u2519_ = recoveredValue2093;
                        
                        break joinrecoveredValue2090;
                     }
                     }
                     com.spire.presentation.collections.MasterSlideCollection recoveredValue2095 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u2243_;
                     int recoveredValue2096 = ((com.spire.presentation.collections.MasterSlideCollection)(recoveredValue2095)).spr_u25A2__u2109_((com.spire.presentation.packages.sprwmca)(recoveredValue2064));
                     ((com.spire.presentation.packages.sprwmca)(recoveredValue2064)).spr_u2157__u3028_((com.spire.presentation.packages.sprgoca)(recoveredValue2066));
                     com.spire.presentation.packages.sprtxba recoveredValue2097 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
                     com.spire.presentation.packages.sprvky recoveredValue2098 = ((com.spire.presentation.packages.sprtxba)(recoveredValue2097)).spr_u2019_;
                     int recoveredValue2099 = recoveredValue2048 + (1);
                     long recoveredValue2100 = ((com.spire.presentation.packages.sprwmca)(recoveredValue2064)).getSlideID();
                     com.spire.presentation.packages.sprijy recoveredValue2101 = ((com.spire.presentation.packages.sprvky)(recoveredValue2098)).spr_u2247__u2588_((long)(recoveredValue2100));
                     com.spire.presentation.packages.sprijy recoveredValue2102 = recoveredValue2101;
                     int recoveredValue2103 = (int)(recoveredValue2099);
                     java.lang.Object recoveredValue2104 = (java.lang.Object)(recoveredValue2066);
                     java.lang.Object recoveredValue2105 = (java.lang.Object)(recoveredValue2058);
                     int recoveredValue2106 = (int)(recoveredValue2099);
                     recoveredValue2048 = recoveredValue2103;
                     recoveredValue2049 = recoveredValue2104;
                     recoveredValue2050 = recoveredValue2105;
                     recoveredValue2051 = recoveredValue2106;
                     continue looprecoveredValue2052;
                  }
               }
               }
               com.spire.presentation.collections.MasterSlideCollection recoveredValue2110 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u2243_;
               int recoveredValue2111 = ((com.spire.presentation.collections.MasterSlideCollection)(recoveredValue2110)).getCount();
               com.spire.presentation.MasterTheme recoveredValue2124;
               joinrecoveredValue2112: {
         if (recoveredValue2111 <= 0) {
                  com.spire.presentation.MasterTheme recoveredValue2114 = new com.spire.presentation.MasterTheme((com.spire.presentation.packages.sprrbca)(this));
                  recoveredValue2124 = (com.spire.presentation.MasterTheme)(recoveredValue2114);
                  break joinrecoveredValue2112;
               } else {
                  com.spire.presentation.collections.MasterSlideCollection recoveredValue2116 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u2243_;
                  com.spire.presentation.IMasterSlide recoveredValue2117 = ((com.spire.presentation.collections.MasterSlideCollection)(recoveredValue2116)).get((int)(0));
                  java.lang.Class recoveredValue2118 = com.spire.presentation.packages.sprwmca.class;
                  java.lang.Object recoveredValue2119 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue2117), (java.lang.Class)(recoveredValue2118));
                  com.spire.presentation.packages.sprwmca recoveredValue2120 = (com.spire.presentation.packages.sprwmca)((java.lang.Object)(recoveredValue2119));
                  com.spire.presentation.Theme recoveredValue2121 = ((com.spire.presentation.packages.sprwmca)(recoveredValue2120)).getTheme();
                  com.spire.presentation.MasterTheme recoveredValue2122 = (com.spire.presentation.MasterTheme)((java.lang.Object)(recoveredValue2121));
                  recoveredValue2124 = (com.spire.presentation.MasterTheme)(recoveredValue2122);
                  break joinrecoveredValue2112;
               }
               }
               ((com.spire.presentation.packages.sprrbca)(this)).spr_u251F_ = recoveredValue2124;
               com.spire.presentation.packages.sprtxba recoveredValue2125 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
               com.spire.presentation.packages.sprvky recoveredValue2126 = ((com.spire.presentation.packages.sprtxba)(recoveredValue2125)).spr_u2019_;
               com.spire.presentation.packages.sprwvn recoveredValue2127 = ((com.spire.presentation.packages.sprvky)(recoveredValue2126)).spr_u257D__u258F_();
               com.spire.presentation.packages.sprwvn recoveredValue2128 = recoveredValue2127;
               int recoveredValue2129 = ((com.spire.presentation.packages.sprwvn)(recoveredValue2127)).size();
               long[] recoveredValue2130 = new long[recoveredValue2129];
               long[] recoveredValue2131 = recoveredValue2130;
               int recoveredValue2132 = 0;
               int recoveredValue2134 = (int)(recoveredValue2132);
               int recoveredValue2135 = (int)(0);
               int recoveredValue2159;
               loopExitrecoveredValue2133: {
         looprecoveredValue2136: while (true) {
                  int recoveredValue2137 = ((com.spire.presentation.packages.sprwvn)(recoveredValue2128)).size();
                  if (recoveredValue2135 >= recoveredValue2137) {
                     recoveredValue2159 = (int)(recoveredValue2134);
                     break loopExitrecoveredValue2133;
                  } else {
                     java.lang.Object recoveredValue2139 = ((com.spire.presentation.packages.sprwvn)(recoveredValue2128)).get((int)(recoveredValue2134));
                     com.spire.presentation.packages.sprgly recoveredValue2140 = (com.spire.presentation.packages.sprgly)((java.lang.Object)(recoveredValue2139));
                     com.spire.presentation.packages.sprgly recoveredValue2141 = recoveredValue2140;
                     com.spire.presentation.packages.sprtxba recoveredValue2142 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
                     com.spire.presentation.packages.spryaz recoveredValue2143 = ((com.spire.presentation.packages.sprtxba)(recoveredValue2142)).spr_u2031_;
                     int recoveredValue2144 = ((com.spire.presentation.packages.sprgly)(recoveredValue2141)).spr_u2521__u2543_();
                     long recoveredValue2145 = (long)(recoveredValue2144);
                     com.spire.presentation.packages.sprwvn recoveredValue2146 = ((com.spire.presentation.packages.spryaz)(recoveredValue2143)).spr_u2594__u2588_((long)(recoveredValue2145));
                     com.spire.presentation.packages.sprwvn recoveredValue2147 = recoveredValue2146;
                     java.lang.Object recoveredValue2148 = ((com.spire.presentation.packages.sprwvn)(recoveredValue2146)).get((int)(0));
                     com.spire.presentation.packages.sprqjy recoveredValue2149 = (com.spire.presentation.packages.sprqjy)((java.lang.Object)(recoveredValue2148));
                     com.spire.presentation.packages.sprqjy recoveredValue2150 = recoveredValue2149;
                     java.lang.Class recoveredValue2151 = com.spire.presentation.packages.spraky.class;
                     com.spire.presentation.packages.sprtwr recoveredValue2152 = ((com.spire.presentation.packages.sprqjy)(recoveredValue2149)).spr_u2519__u2590_((java.lang.Class)(recoveredValue2151));
                     com.spire.presentation.packages.spraky recoveredValue2153 = (com.spire.presentation.packages.spraky)((java.lang.Object)(recoveredValue2152));
                     com.spire.presentation.packages.spraky recoveredValue2154 = recoveredValue2153;
                     long recoveredValue2155 = ((com.spire.presentation.packages.spraky)(recoveredValue2154)).spr_u25A1__u2541_();
                     int recoveredValue2156 = recoveredValue2134 + (1);
                     recoveredValue2131[recoveredValue2134] = recoveredValue2155;
                     int recoveredValue2157 = (int)(recoveredValue2156);
                     int recoveredValue2158 = (int)(recoveredValue2156);
                     recoveredValue2134 = recoveredValue2157;
                     recoveredValue2135 = recoveredValue2158;
                     continue looprecoveredValue2136;
                  }
               }
               }
               int recoveredValue2160 = 0;
               int recoveredValue2162 = (int)(recoveredValue2160);
               int recoveredValue2163 = (int)(0);
               int recoveredValue2203;
               loopExitrecoveredValue2161: {
         looprecoveredValue2164: while (true) {
                  int recoveredValue2165 = ((com.spire.presentation.packages.sprwvn)(recoveredValue2128)).size();
                  if (recoveredValue2163 >= recoveredValue2165) {
                     recoveredValue2203 = (int)(recoveredValue2162);
                     break loopExitrecoveredValue2161;
                  } else {
                     java.lang.Object recoveredValue2167 = ((com.spire.presentation.packages.sprwvn)(recoveredValue2128)).get((int)(recoveredValue2162));
                     com.spire.presentation.packages.sprgly recoveredValue2168 = (com.spire.presentation.packages.sprgly)((java.lang.Object)(recoveredValue2167));
                     com.spire.presentation.packages.sprgly recoveredValue2169 = recoveredValue2168;
                     long recoveredValue2170 = recoveredValue2131[recoveredValue2162];
                     long recoveredValue2171 = (recoveredValue2170 & 4294967295L);
                     long recoveredValue2172 = (recoveredValue2171 & 2147483648L);
                     int recoveredValue2173 = (recoveredValue2172 > 0L ? 1 : recoveredValue2172 == 0L ? 0 : -1);
                     joinrecoveredValue2174: {
               if (recoveredValue2173 == 0) {
                        
                        break joinrecoveredValue2174;
                     } else {
                        long recoveredValue2176 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u2519_;
                        long recoveredValue2177 = (recoveredValue2176 & 4294967295L);
                        long recoveredValue2178 = recoveredValue2131[recoveredValue2162];
                        long recoveredValue2179 = (recoveredValue2178 & 4294967295L);
                        int recoveredValue2180 = (recoveredValue2177 > recoveredValue2179 ? 1 : recoveredValue2177 == recoveredValue2179 ? 0 : -1);
                        joinrecoveredValue2181: {
                  if (recoveredValue2180 >= 0) {
                           
                           break joinrecoveredValue2181;
                        } else {
                           long recoveredValue2183 = recoveredValue2131[recoveredValue2162];
                           ((com.spire.presentation.packages.sprrbca)(this)).spr_u2519_ = recoveredValue2183;
                           
                           break joinrecoveredValue2181;
                        }
                        }
                        java.lang.Object recoveredValue2185 = null;
                        com.spire.presentation.packages.sprgoca[] recoveredValue2186 = new com.spire.presentation.packages.sprgoca[1];
                        ((java.lang.Object[])(recoveredValue2186))[0] = recoveredValue2185;
                        com.spire.presentation.packages.sprgoca[] recoveredValue2187 = recoveredValue2186;
                        com.spire.presentation.packages.sprzlca recoveredValue2190 = new com.spire.presentation.packages.sprzlca((com.spire.presentation.packages.sprrbca)(this), (com.spire.presentation.packages.sprgly)(recoveredValue2169), (com.spire.presentation.packages.sprtxba)((((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_)), (com.spire.presentation.packages.sprgoca[])(recoveredValue2187));
                        com.spire.presentation.packages.sprzlca recoveredValue2191 = recoveredValue2190;
                        ((com.spire.presentation.packages.sprzlca)(recoveredValue2191)).spr_u2019_ = ((1 & 1) != 0);
                        com.spire.presentation.packages.sprgoca recoveredValue2192 = recoveredValue2187[0];
                        com.spire.presentation.packages.sprgoca recoveredValue2193 = recoveredValue2192;
                        long recoveredValue2194 = recoveredValue2131[recoveredValue2162];
                        ((com.spire.presentation.packages.sprzlca)(recoveredValue2191)).spr_uFE34__u2154_((long)(recoveredValue2194));
                        com.spire.presentation.packages.sprtxba recoveredValue2195 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
                        long recoveredValue2196 = ((com.spire.presentation.packages.sprzlca)(recoveredValue2191)).getSlideID();
                        ((com.spire.presentation.packages.sprtxba)(recoveredValue2195)).spr_u215F__u2153_((long)(recoveredValue2196), (com.spire.presentation.packages.sprgoca)(recoveredValue2193));
                        com.spire.presentation.packages.sprmlba recoveredValue2197 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u2522_;
                        int recoveredValue2198 = ((com.spire.presentation.packages.sprmlba)(recoveredValue2197)).spr_u3020__u2109_((com.spire.presentation.packages.sprzlca)(recoveredValue2191));
                        ((com.spire.presentation.packages.sprzlca)(recoveredValue2191)).spr_u2157__u3028_((com.spire.presentation.packages.sprgoca)(recoveredValue2193));
                        
                        break joinrecoveredValue2174;
                     }
                     }
                     int recoveredValue2200 = recoveredValue2162 + (1);
                     int recoveredValue2201 = (int)(recoveredValue2200);
                     int recoveredValue2202 = (int)(recoveredValue2200);
                     recoveredValue2162 = recoveredValue2201;
                     recoveredValue2163 = recoveredValue2202;
                     continue looprecoveredValue2164;
                  }
               }
               }
               long recoveredValue2204 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u2519_;
               long recoveredValue2205 = (recoveredValue2204 + 1L);
               ((com.spire.presentation.packages.sprrbca)(this)).spr_u2519_ = recoveredValue2205;
               int recoveredValue2206 = 0;
               int recoveredValue2208 = (int)(recoveredValue2206);
               int recoveredValue2209 = (int)(0);
               int recoveredValue2259;
               loopExitrecoveredValue2207: {
         looprecoveredValue2210: while (true) {
                  int recoveredValue2211 = ((com.spire.presentation.packages.sprwvn)(recoveredValue2128)).size();
                  if (recoveredValue2209 >= recoveredValue2211) {
                     recoveredValue2259 = (int)(recoveredValue2208);
                     break loopExitrecoveredValue2207;
                  } else {
                     java.lang.Object recoveredValue2213 = ((com.spire.presentation.packages.sprwvn)(recoveredValue2128)).get((int)(recoveredValue2208));
                     com.spire.presentation.packages.sprgly recoveredValue2214 = (com.spire.presentation.packages.sprgly)((java.lang.Object)(recoveredValue2213));
                     com.spire.presentation.packages.sprgly recoveredValue2215 = recoveredValue2214;
                     long recoveredValue2216 = recoveredValue2131[recoveredValue2208];
                     long recoveredValue2217 = (recoveredValue2216 & 4294967295L);
                     long recoveredValue2218 = (recoveredValue2217 & 2147483648L);
                     int recoveredValue2219 = (recoveredValue2218 > 0L ? 1 : recoveredValue2218 == 0L ? 0 : -1);
                     joinrecoveredValue2220: {
               if (recoveredValue2219 != 0) {
                        
                        break joinrecoveredValue2220;
                     } else {
                        long recoveredValue2222 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u2515_;
                        long recoveredValue2223 = (recoveredValue2222 & 4294967295L);
                        long recoveredValue2224 = recoveredValue2131[recoveredValue2208];
                        long recoveredValue2225 = (recoveredValue2224 & 4294967295L);
                        int recoveredValue2226 = (recoveredValue2223 > recoveredValue2225 ? 1 : recoveredValue2223 == recoveredValue2225 ? 0 : -1);
                        joinrecoveredValue2227: {
                  if (recoveredValue2226 >= 0) {
                           
                           break joinrecoveredValue2227;
                        } else {
                           long recoveredValue2229 = recoveredValue2131[recoveredValue2208];
                           ((com.spire.presentation.packages.sprrbca)(this)).spr_u2515_ = recoveredValue2229;
                           
                           break joinrecoveredValue2227;
                        }
                        }
                        java.lang.Object recoveredValue2231 = null;
                        com.spire.presentation.packages.sprgoca[] recoveredValue2232 = new com.spire.presentation.packages.sprgoca[1];
                        ((java.lang.Object[])(recoveredValue2232))[0] = recoveredValue2231;
                        com.spire.presentation.packages.sprgoca[] recoveredValue2233 = recoveredValue2232;
                        com.spire.presentation.packages.sprnwba recoveredValue2236 = new com.spire.presentation.packages.sprnwba((com.spire.presentation.packages.sprrbca)(this), (com.spire.presentation.packages.sprgly)(recoveredValue2215), (com.spire.presentation.packages.sprtxba)((((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_)), (com.spire.presentation.packages.sprgoca[])(recoveredValue2233));
                        com.spire.presentation.packages.sprnwba recoveredValue2237 = recoveredValue2236;
                        com.spire.presentation.packages.sprgoca recoveredValue2238 = recoveredValue2233[0];
                        com.spire.presentation.packages.sprgoca recoveredValue2239 = recoveredValue2238;
                        long recoveredValue2240 = recoveredValue2131[recoveredValue2208];
                        ((com.spire.presentation.packages.sprnwba)(recoveredValue2237)).spr_uFE34__u2154_((long)(recoveredValue2240));
                        com.spire.presentation.packages.sprtxba recoveredValue2241 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
                        long recoveredValue2242 = ((com.spire.presentation.packages.sprnwba)(recoveredValue2237)).getSlideID();
                        ((com.spire.presentation.packages.sprtxba)(recoveredValue2241)).spr_u215F__u2153_((long)(recoveredValue2242), (com.spire.presentation.packages.sprgoca)(recoveredValue2239));
                        com.spire.presentation.collections.SlideCollection recoveredValue2243 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u00B6_;
                        int recoveredValue2244 = ((com.spire.presentation.collections.SlideCollection)(recoveredValue2243)).spr_u2505__u3004_((com.spire.presentation.packages.sprnwba)(recoveredValue2237));
                        com.spire.presentation.packages.sprtxba recoveredValue2245 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
                        com.spire.presentation.packages.sprvky recoveredValue2246 = ((com.spire.presentation.packages.sprtxba)(recoveredValue2245)).spr_u2019_;
                        long recoveredValue2247 = ((com.spire.presentation.packages.sprnwba)(recoveredValue2237)).getSlideID();
                        com.spire.presentation.packages.sprijy recoveredValue2248 = ((com.spire.presentation.packages.sprvky)(recoveredValue2246)).spr_u2247__u2588_((long)(recoveredValue2247));
                        com.spire.presentation.packages.sprijy recoveredValue2249 = recoveredValue2248;
                        joinrecoveredValue2250: {
                  if (recoveredValue2249 == null) {
                           
                           break joinrecoveredValue2250;
                        } else {
                           com.spire.presentation.NotesSlide recoveredValue2253 = new com.spire.presentation.NotesSlide((com.spire.presentation.packages.sprnwba)(recoveredValue2237), (com.spire.presentation.packages.sprijy)(recoveredValue2249), (com.spire.presentation.packages.sprgoca)(recoveredValue2239));
                           ((com.spire.presentation.packages.sprnwba)(recoveredValue2237)).spr_u21C7__u2153_((com.spire.presentation.NotesSlide)(recoveredValue2253));
                           
                           break joinrecoveredValue2250;
                        }
                        }
                        ((com.spire.presentation.packages.sprnwba)(recoveredValue2237)).spr_u2157__u3028_((com.spire.presentation.packages.sprgoca)(recoveredValue2239));
                        
                        break joinrecoveredValue2220;
                     }
                     }
                     int recoveredValue2256 = recoveredValue2208 + (1);
                     int recoveredValue2257 = (int)(recoveredValue2256);
                     int recoveredValue2258 = (int)(recoveredValue2256);
                     recoveredValue2208 = recoveredValue2257;
                     recoveredValue2209 = recoveredValue2258;
                     continue looprecoveredValue2210;
                  }
               }
               }
               long recoveredValue2260 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u2515_;
               long recoveredValue2261 = (recoveredValue2260 + 1L);
               ((com.spire.presentation.packages.sprrbca)(this)).spr_u2515_ = recoveredValue2261;
               com.spire.presentation.collections.SlideCollection recoveredValue2262 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u00B6_;
               int recoveredValue2263 = ((com.spire.presentation.collections.SlideCollection)(recoveredValue2262)).getCount();
               com.spire.presentation.packages.sprnwba[] recoveredValue2264 = new com.spire.presentation.packages.sprnwba[recoveredValue2263];
               com.spire.presentation.packages.sprnwba[] recoveredValue2265 = recoveredValue2264;
               int recoveredValue2266 = 0;
               com.spire.presentation.packages.sprtxba recoveredValue2267 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
               com.spire.presentation.packages.spryaz recoveredValue2268 = ((com.spire.presentation.packages.sprtxba)(recoveredValue2267)).spr_u2031_;
               com.spire.presentation.packages.sprnty recoveredValue2269 = ((com.spire.presentation.packages.spryaz)(recoveredValue2268)).spr_u2522__u258F_();
               int recoveredValue2302;
               joinrecoveredValue2270: {
         if (recoveredValue2269 == null) {
                  recoveredValue2302 = (int)(recoveredValue2266);
                  break joinrecoveredValue2270;
               } else {
                  com.spire.presentation.packages.sprtxba recoveredValue2272 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
                  com.spire.presentation.packages.spryaz recoveredValue2273 = ((com.spire.presentation.packages.sprtxba)(recoveredValue2272)).spr_u2031_;
                  com.spire.presentation.packages.sprnty recoveredValue2274 = ((com.spire.presentation.packages.spryaz)(recoveredValue2273)).spr_u2522__u258F_();
                  com.spire.presentation.packages.sprwvn recoveredValue2275 = ((com.spire.presentation.packages.sprnty)(recoveredValue2274)).spr_u203C_;
                  java.util.Iterator recoveredValue2276 = ((java.lang.Iterable)(recoveredValue2275)).iterator();
                  java.util.Iterator recoveredValue2277 = recoveredValue2276;
                  int recoveredValue2278 = (int)(recoveredValue2266);
                  looprecoveredValue2279: while (true) {
                     boolean recoveredValue2280 = ((java.util.Iterator)(recoveredValue2277)).hasNext();
                     if ((recoveredValue2280 ? 1 : 0) == 0) {
                        recoveredValue2302 = (int)(recoveredValue2278);
                        break joinrecoveredValue2270;
                     } else {
                        java.lang.Object recoveredValue2282 = ((java.util.Iterator)(recoveredValue2277)).next();
                        com.spire.presentation.packages.sprqjy recoveredValue2283 = (com.spire.presentation.packages.sprqjy)((java.lang.Object)(recoveredValue2282));
                        com.spire.presentation.packages.sprqjy recoveredValue2284 = recoveredValue2283;
                        java.lang.Class recoveredValue2285 = com.spire.presentation.packages.spraky.class;
                        com.spire.presentation.packages.sprtwr recoveredValue2286 = ((com.spire.presentation.packages.sprqjy)(recoveredValue2283)).spr_u2519__u2590_((java.lang.Class)(recoveredValue2285));
                        java.lang.Class recoveredValue2287 = com.spire.presentation.packages.spraky.class;
                        java.lang.Object recoveredValue2288 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue2286), (java.lang.Class)(recoveredValue2287));
                        com.spire.presentation.packages.spraky recoveredValue2289 = (com.spire.presentation.packages.spraky)((java.lang.Object)(recoveredValue2288));
                        com.spire.presentation.packages.spraky recoveredValue2290 = recoveredValue2289;
                        if (recoveredValue2289 == null) {
                           int recoveredValue2291 = (int)(recoveredValue2278);
                           recoveredValue2278 = recoveredValue2291;
                           continue looprecoveredValue2279;
                        } else {
                           long recoveredValue2292 = ((com.spire.presentation.packages.spraky)(recoveredValue2290)).spr_u25A1__u2541_();
                           long recoveredValue2293 = (recoveredValue2292 & 4294967295L);
                           int recoveredValue2294 = (recoveredValue2293 > 256L ? 1 : recoveredValue2293 == 256L ? 0 : -1);
                           if (recoveredValue2294 < 0) {
                              int recoveredValue2295 = (int)(recoveredValue2278);
                              recoveredValue2278 = recoveredValue2295;
                              continue looprecoveredValue2279;
                           } else {
                              com.spire.presentation.packages.sprtxba recoveredValue2296 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
                              int recoveredValue2297 = recoveredValue2278 + (1);
                              long recoveredValue2298 = ((com.spire.presentation.packages.spraky)(recoveredValue2290)).spr_u25A1__u2541_();
                              com.spire.presentation.ActiveSlide recoveredValue2299 = ((com.spire.presentation.packages.sprtxba)(recoveredValue2296)).spr_u2013__u2153_((long)(recoveredValue2298));
                              com.spire.presentation.packages.sprnwba recoveredValue2300 = (com.spire.presentation.packages.sprnwba)((java.lang.Object)(recoveredValue2299));
                              ((java.lang.Object[])(recoveredValue2265))[recoveredValue2278] = recoveredValue2300;
                              int recoveredValue2301 = (int)(recoveredValue2297);
                              recoveredValue2278 = recoveredValue2301;
                              continue looprecoveredValue2279;
                           }
                        }
                     }
                  }
               }
               }
               com.spire.presentation.collections.SlideCollection recoveredValue2303 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u00B6_;
               ((com.spire.presentation.collections.SlideCollection)(recoveredValue2303)).spr_u224C__u3004_((int)(0), (com.spire.presentation.packages.sprnwba[])(recoveredValue2265));
               com.spire.presentation.packages.sprtxba recoveredValue2304 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
               com.spire.presentation.packages.spryaz recoveredValue2305 = ((com.spire.presentation.packages.sprtxba)(recoveredValue2304)).spr_u2031_;
               com.spire.presentation.packages.sprydz recoveredValue2306 = ((com.spire.presentation.packages.spryaz)(recoveredValue2305)).spr_u25D1__u2588_();
               com.spire.presentation.packages.sprydz recoveredValue2307 = recoveredValue2306;
               java.lang.Object recoveredValue2308 = null;
               com.spire.presentation.packages.sprtxba recoveredValue2309 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
               com.spire.presentation.packages.sprtpaa recoveredValue2310 = ((com.spire.presentation.packages.sprtxba)(recoveredValue2309)).spr_u2018_;
               com.spire.presentation.packages.sprrsaa recoveredValue2311 = ((com.spire.presentation.packages.sprtpaa)(recoveredValue2310)).spr_u250E__u25A4_();
               java.lang.Object recoveredValue2724;
               joinrecoveredValue2312: {
         if (recoveredValue2311 == null) {
                  recoveredValue2724 = (java.lang.Object)((java.lang.Object)(recoveredValue2308));
                  break joinrecoveredValue2312;
               } else {
                  com.spire.presentation.packages.sprtxba recoveredValue2314 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
                  com.spire.presentation.packages.sprtpaa recoveredValue2315 = ((com.spire.presentation.packages.sprtxba)(recoveredValue2314)).spr_u2018_;
                  com.spire.presentation.packages.sprrsaa recoveredValue2316 = ((com.spire.presentation.packages.sprtpaa)(recoveredValue2315)).spr_u250E__u25A4_();
                  com.spire.presentation.packages.spragp recoveredValue2317 = ((com.spire.presentation.packages.sprrsaa)(recoveredValue2316)).spr_u25A5__u251F_();
                  java.util.Iterator recoveredValue2318 = ((java.lang.Iterable)(recoveredValue2317)).iterator();
                  java.util.Iterator recoveredValue2319 = recoveredValue2318;
                  java.lang.Object recoveredValue2320 = (java.lang.Object)((java.lang.Object)(recoveredValue2308));
                  looprecoveredValue2321: while (true) {
                     boolean recoveredValue2322 = ((java.util.Iterator)(recoveredValue2319)).hasNext();
                     if ((recoveredValue2322 ? 1 : 0) == 0) {
                        recoveredValue2724 = (java.lang.Object)((java.lang.Object)(recoveredValue2320));
                        break joinrecoveredValue2312;
                     } else {
                        java.lang.Object recoveredValue2324 = ((java.util.Iterator)(recoveredValue2319)).next();
                        com.spire.presentation.packages.sprnyja recoveredValue2325 = (com.spire.presentation.packages.sprnyja)((java.lang.Object)(recoveredValue2324));
                        com.spire.presentation.packages.sprnyja recoveredValue2326 = recoveredValue2325;
                        java.lang.Object recoveredValue2327 = ((com.spire.presentation.packages.sprnyja)(recoveredValue2325)).getValue();
                        boolean recoveredValue2328 = ((java.lang.Object)(recoveredValue2327) instanceof com.spire.presentation.packages.sprvsaa);
                        if ((recoveredValue2328 ? 1 : 0) == 0) {
                           java.lang.Object recoveredValue2329 = (java.lang.Object)((java.lang.Object)(recoveredValue2320));
                           recoveredValue2320 = recoveredValue2329;
                           continue looprecoveredValue2321;
                        } else {
                           java.lang.Object recoveredValue2330 = ((com.spire.presentation.packages.sprnyja)(recoveredValue2326)).getValue();
                           com.spire.presentation.packages.sprvsaa recoveredValue2331 = (com.spire.presentation.packages.sprvsaa)((java.lang.Object)(recoveredValue2330));
                           com.spire.presentation.packages.sprvsaa recoveredValue2332 = recoveredValue2331;
                           if (recoveredValue2307 == null) {
                              java.lang.Object recoveredValue2404;
                              tryExitrecoveredValue2333: {
                        try {
                                 com.spire.presentation.packages.spragp recoveredValue2335 = new com.spire.presentation.packages.spragp();
                                 com.spire.presentation.packages.spragp recoveredValue2336 = recoveredValue2335;
                                 com.spire.presentation.packages.sprtxba recoveredValue2337 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
                                 com.spire.presentation.packages.sprvky recoveredValue2338 = ((com.spire.presentation.packages.sprtxba)(recoveredValue2337)).spr_u2019_;
                                 com.spire.presentation.packages.sprvky recoveredValue2339 = recoveredValue2338;
                                 int recoveredValue2340 = 0;
                                 int recoveredValue2341 = (int)(recoveredValue2340);
                                 int recoveredValue2342 = (int)(0);
                                 looprecoveredValue2343: while (true) {
                                    com.spire.presentation.packages.sprwvn recoveredValue2344 = ((com.spire.presentation.packages.sprrys)(recoveredValue2339)).spr_u2031_;
                                    int recoveredValue2345 = ((com.spire.presentation.packages.sprwvn)(recoveredValue2344)).size();
                                    if (recoveredValue2342 >= recoveredValue2345) {
                                       com.spire.presentation.packages.sprtxba recoveredValue2346 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
                                       com.spire.presentation.packages.sprvky recoveredValue2347 = ((com.spire.presentation.packages.sprtxba)(recoveredValue2346)).spr_u2019_;
                                       com.spire.presentation.packages.spryaz recoveredValue2348 = ((com.spire.presentation.packages.sprvky)(recoveredValue2347)).spr_u232B__u2122_();
                                       com.spire.presentation.packages.spraoy recoveredValue2349 = ((com.spire.presentation.packages.spryaz)(recoveredValue2348)).spr_u252D__u258F_();
                                       com.spire.presentation.packages.sprppaa recoveredValue2350 = ((com.spire.presentation.packages.spraoy)(recoveredValue2349)).spr_u2030__u2590_();
                                       com.spire.presentation.packages.sprkpaa recoveredValue2351 = ((com.spire.presentation.packages.sprppaa)(recoveredValue2350)).spr_u257E__u25A2_();
                                       com.spire.presentation.packages.sprkpaa recoveredValue2352 = recoveredValue2351;
                                       int recoveredValue2353 = ((com.spire.presentation.packages.spragp)(recoveredValue2336)).size();
                                       ((com.spire.presentation.packages.sprkpaa)(recoveredValue2352)).spr_u2109__u25A4_((int)(recoveredValue2353));
                                       int recoveredValue2354 = 0;
                                       int recoveredValue2355 = (int)(recoveredValue2354);
                                       looprecoveredValue2356: while (true) {
                                          com.spire.presentation.packages.sprwvn recoveredValue2357 = ((com.spire.presentation.packages.sprkpaa)(recoveredValue2352)).spr_u2581__u25A4_();
                                          int recoveredValue2358 = ((com.spire.presentation.packages.sprwvn)(recoveredValue2357)).size();
                                          if (recoveredValue2355 >= recoveredValue2358) {
                                             recoveredValue2404 = (java.lang.Object)(recoveredValue2336);
                                             break tryExitrecoveredValue2333;
                                          } else {
                                             com.spire.presentation.packages.sprwvn recoveredValue2360 = ((com.spire.presentation.packages.sprkpaa)(recoveredValue2352)).spr_u2581__u25A4_();
                                             java.lang.Object recoveredValue2361 = ((com.spire.presentation.packages.sprwvn)(recoveredValue2360)).get((int)(recoveredValue2355));
                                             java.lang.Class recoveredValue2362 = com.spire.presentation.packages.sprjuaa.class;
                                             java.lang.Object recoveredValue2363 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue2361), (java.lang.Class)(recoveredValue2362));
                                             com.spire.presentation.packages.sprjuaa recoveredValue2364 = (com.spire.presentation.packages.sprjuaa)((java.lang.Object)(recoveredValue2363));
                                             com.spire.presentation.packages.sprjuaa recoveredValue2365 = recoveredValue2364;
                                             if (recoveredValue2364 == null) {
                                                int recoveredValue2366 = recoveredValue2355 + (1);
                                                int recoveredValue2367 = (int)(recoveredValue2366);
                                                recoveredValue2355 = recoveredValue2367;
                                                continue looprecoveredValue2356;
                                             } else {
                                                int recoveredValue2368 = ((com.spire.presentation.packages.sprjuaa)(recoveredValue2365)).spr_u2031_;
                                                if (recoveredValue2368 == 0) {
                                                   int recoveredValue2369 = recoveredValue2355 + (1);
                                                   int recoveredValue2370 = (int)(recoveredValue2369);
                                                   recoveredValue2355 = recoveredValue2370;
                                                   continue looprecoveredValue2356;
                                                } else {
                                                   int recoveredValue2371 = ((com.spire.presentation.packages.sprjuaa)(recoveredValue2365)).spr_u2031_;
                                                   java.lang.Integer recoveredValue2372 = java.lang.Integer.valueOf((int)(recoveredValue2371));
                                                   boolean recoveredValue2373 = ((com.spire.presentation.packages.spragp)(recoveredValue2336)).spr_u215F__u00AC_((java.lang.Object)(recoveredValue2372));
                                                   if ((recoveredValue2373 ? 1 : 0) != 0) {
                                                      int recoveredValue2374 = recoveredValue2355 + (1);
                                                      int recoveredValue2375 = (int)(recoveredValue2374);
                                                      recoveredValue2355 = recoveredValue2375;
                                                      continue looprecoveredValue2356;
                                                   } else {
                                                      ((com.spire.presentation.packages.sprjuaa)(recoveredValue2365)).spr_u2031_ = 0;
                                                      int recoveredValue2376 = recoveredValue2355 + (1);
                                                      int recoveredValue2377 = (int)(recoveredValue2376);
                                                      recoveredValue2355 = recoveredValue2377;
                                                      continue looprecoveredValue2356;
                                                   }
                                                }
                                             }
                                          }
                                       }
                                    } else {
                                       com.spire.presentation.packages.sprwvn recoveredValue2378 = ((com.spire.presentation.packages.sprrys)(recoveredValue2339)).spr_u2031_;
                                       java.lang.Object recoveredValue2379 = ((com.spire.presentation.packages.sprwvn)(recoveredValue2378)).get((int)(recoveredValue2341));
                                       java.lang.Class recoveredValue2380 = com.spire.presentation.packages.sprrys.class;
                                       java.lang.Object recoveredValue2381 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue2379), (java.lang.Class)(recoveredValue2380));
                                       com.spire.presentation.packages.sprrys recoveredValue2382 = (com.spire.presentation.packages.sprrys)((java.lang.Object)(recoveredValue2381));
                                       com.spire.presentation.packages.sprrys recoveredValue2383 = recoveredValue2382;
                                       if (recoveredValue2382 == null) {
                                          int recoveredValue2384 = recoveredValue2341 + (1);
                                          int recoveredValue2385 = (int)(recoveredValue2384);
                                          int recoveredValue2386 = (int)(recoveredValue2384);
                                          recoveredValue2341 = recoveredValue2385;
                                          recoveredValue2342 = recoveredValue2386;
                                          continue looprecoveredValue2343;
                                       } else {
                                          com.spire.presentation.packages.sprtwr recoveredValue2387 = ((com.spire.presentation.packages.sprrys)(recoveredValue2383)).spr_u232D__u2556_((int)(1036));
                                          java.lang.Class recoveredValue2388 = com.spire.presentation.packages.sprnjy.class;
                                          java.lang.Object recoveredValue2389 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue2387), (java.lang.Class)(recoveredValue2388));
                                          com.spire.presentation.packages.sprnjy recoveredValue2390 = (com.spire.presentation.packages.sprnjy)((java.lang.Object)(recoveredValue2389));
                                          com.spire.presentation.packages.sprnjy recoveredValue2391 = recoveredValue2390;
                                          if (recoveredValue2390 == null) {
                                             int recoveredValue2392 = recoveredValue2341 + (1);
                                             int recoveredValue2393 = (int)(recoveredValue2392);
                                             int recoveredValue2394 = (int)(recoveredValue2392);
                                             recoveredValue2341 = recoveredValue2393;
                                             recoveredValue2342 = recoveredValue2394;
                                             continue looprecoveredValue2343;
                                          } else {
                                             com.spire.presentation.packages.sprmzaa recoveredValue2395 = ((com.spire.presentation.packages.sprnjy)(recoveredValue2391)).spr_u2030__u2590_();
                                             int recoveredValue2396 = ((com.spire.presentation.packages.sprmzaa)(recoveredValue2395)).spr_u2122__u2589_();
                                             int recoveredValue2397 = recoveredValue2396;
                                             java.lang.Integer recoveredValue2398 = java.lang.Integer.valueOf((int)(recoveredValue2396));
                                             ((com.spire.presentation.packages.spragp)(recoveredValue2336)).spr_u257A__u00AC_((java.lang.Object)(recoveredValue2398), (java.lang.Object)(null));
                                             int recoveredValue2399 = recoveredValue2341 + (1);
                                             int recoveredValue2400 = (int)(recoveredValue2399);
                                             int recoveredValue2401 = (int)(recoveredValue2399);
                                             recoveredValue2341 = recoveredValue2400;
                                             recoveredValue2342 = recoveredValue2401;
                                             continue looprecoveredValue2343;
                                          }
                                       }
                                    }
                                 }
                              } catch (com.spire.presentation.packages.sprcqq recoveredValue2402) {
                                 com.spire.presentation.packages.spraqaa.spr_u232C__u25A4_((java.lang.Exception)(recoveredValue2402));
                                 recoveredValue2404 = (java.lang.Object)(recoveredValue2402);
                                 break tryExitrecoveredValue2333;
                              }
                              }
                              com.spire.presentation.packages.sprmzba recoveredValue2406 = new com.spire.presentation.packages.sprmzba((com.spire.presentation.packages.sprrbca)(this));
                              ((com.spire.presentation.packages.sprrbca)(this)).spr_u233B_ = recoveredValue2406;
                              int recoveredValue2407 = 0;
                              int recoveredValue2408 = (int)(recoveredValue2407);
                              int recoveredValue2409 = (int)(0);
                              looprecoveredValue2410: while (true) {
                                 com.spire.presentation.packages.sprtxba recoveredValue2411 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
                                 com.spire.presentation.packages.sprwvn recoveredValue2412 = ((com.spire.presentation.packages.sprtxba)(recoveredValue2411)).spr_u00AE_;
                                 int recoveredValue2413 = ((com.spire.presentation.packages.sprwvn)(recoveredValue2412)).size();
                                 if (recoveredValue2409 >= recoveredValue2413) {
                                    com.spire.presentation.packages.sprtxba recoveredValue2414 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
                                    ((com.spire.presentation.packages.sprtxba)(recoveredValue2414)).spr_u203C_ = null;
                                    return;
                                 } else {
                                    com.spire.presentation.packages.sprtxba recoveredValue2415 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
                                    com.spire.presentation.packages.sprwvn recoveredValue2416 = ((com.spire.presentation.packages.sprtxba)(recoveredValue2415)).spr_u00AE_;
                                    java.lang.Object recoveredValue2417 = ((com.spire.presentation.packages.sprwvn)(recoveredValue2416)).get((int)(recoveredValue2408));
                                    com.spire.presentation.ClickHyperlink recoveredValue2418 = (com.spire.presentation.ClickHyperlink)((java.lang.Object)(recoveredValue2417));
                                    com.spire.presentation.packages.sprtxba recoveredValue2419 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
                                    int recoveredValue2420 = recoveredValue2408 + (1);
                                    com.spire.presentation.collections.SlideCollection recoveredValue2421 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u250A__u3181_();
                                    ((com.spire.presentation.ClickHyperlink)(recoveredValue2418)).spr_u2513__u2157_((com.spire.presentation.packages.sprtxba)(recoveredValue2419), (com.spire.presentation.collections.SlideCollection)(recoveredValue2421));
                                    int recoveredValue2422 = (int)(recoveredValue2420);
                                    int recoveredValue2423 = (int)(recoveredValue2420);
                                    recoveredValue2408 = recoveredValue2422;
                                    recoveredValue2409 = recoveredValue2423;
                                    continue looprecoveredValue2410;
                                 }
                              }
                           } else {
                              if (recoveredValue2332 == null) {
                                 java.lang.Object recoveredValue2495;
                                 tryExitrecoveredValue2424: {
                           try {
                                    com.spire.presentation.packages.spragp recoveredValue2426 = new com.spire.presentation.packages.spragp();
                                    com.spire.presentation.packages.spragp recoveredValue2427 = recoveredValue2426;
                                    com.spire.presentation.packages.sprtxba recoveredValue2428 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
                                    com.spire.presentation.packages.sprvky recoveredValue2429 = ((com.spire.presentation.packages.sprtxba)(recoveredValue2428)).spr_u2019_;
                                    com.spire.presentation.packages.sprvky recoveredValue2430 = recoveredValue2429;
                                    int recoveredValue2431 = 0;
                                    int recoveredValue2432 = (int)(recoveredValue2431);
                                    int recoveredValue2433 = (int)(0);
                                    looprecoveredValue2434: while (true) {
                                       com.spire.presentation.packages.sprwvn recoveredValue2435 = ((com.spire.presentation.packages.sprrys)(recoveredValue2430)).spr_u2031_;
                                       int recoveredValue2436 = ((com.spire.presentation.packages.sprwvn)(recoveredValue2435)).size();
                                       if (recoveredValue2433 >= recoveredValue2436) {
                                          com.spire.presentation.packages.sprtxba recoveredValue2437 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
                                          com.spire.presentation.packages.sprvky recoveredValue2438 = ((com.spire.presentation.packages.sprtxba)(recoveredValue2437)).spr_u2019_;
                                          com.spire.presentation.packages.spryaz recoveredValue2439 = ((com.spire.presentation.packages.sprvky)(recoveredValue2438)).spr_u232B__u2122_();
                                          com.spire.presentation.packages.spraoy recoveredValue2440 = ((com.spire.presentation.packages.spryaz)(recoveredValue2439)).spr_u252D__u258F_();
                                          com.spire.presentation.packages.sprppaa recoveredValue2441 = ((com.spire.presentation.packages.spraoy)(recoveredValue2440)).spr_u2030__u2590_();
                                          com.spire.presentation.packages.sprkpaa recoveredValue2442 = ((com.spire.presentation.packages.sprppaa)(recoveredValue2441)).spr_u257E__u25A2_();
                                          com.spire.presentation.packages.sprkpaa recoveredValue2443 = recoveredValue2442;
                                          int recoveredValue2444 = ((com.spire.presentation.packages.spragp)(recoveredValue2427)).size();
                                          ((com.spire.presentation.packages.sprkpaa)(recoveredValue2443)).spr_u2109__u25A4_((int)(recoveredValue2444));
                                          int recoveredValue2445 = 0;
                                          int recoveredValue2446 = (int)(recoveredValue2445);
                                          looprecoveredValue2447: while (true) {
                                             com.spire.presentation.packages.sprwvn recoveredValue2448 = ((com.spire.presentation.packages.sprkpaa)(recoveredValue2443)).spr_u2581__u25A4_();
                                             int recoveredValue2449 = ((com.spire.presentation.packages.sprwvn)(recoveredValue2448)).size();
                                             if (recoveredValue2446 >= recoveredValue2449) {
                                                recoveredValue2495 = (java.lang.Object)(recoveredValue2427);
                                                break tryExitrecoveredValue2424;
                                             } else {
                                                com.spire.presentation.packages.sprwvn recoveredValue2451 = ((com.spire.presentation.packages.sprkpaa)(recoveredValue2443)).spr_u2581__u25A4_();
                                                java.lang.Object recoveredValue2452 = ((com.spire.presentation.packages.sprwvn)(recoveredValue2451)).get((int)(recoveredValue2446));
                                                java.lang.Class recoveredValue2453 = com.spire.presentation.packages.sprjuaa.class;
                                                java.lang.Object recoveredValue2454 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue2452), (java.lang.Class)(recoveredValue2453));
                                                com.spire.presentation.packages.sprjuaa recoveredValue2455 = (com.spire.presentation.packages.sprjuaa)((java.lang.Object)(recoveredValue2454));
                                                com.spire.presentation.packages.sprjuaa recoveredValue2456 = recoveredValue2455;
                                                if (recoveredValue2455 == null) {
                                                   int recoveredValue2457 = recoveredValue2446 + (1);
                                                   int recoveredValue2458 = (int)(recoveredValue2457);
                                                   recoveredValue2446 = recoveredValue2458;
                                                   continue looprecoveredValue2447;
                                                } else {
                                                   int recoveredValue2459 = ((com.spire.presentation.packages.sprjuaa)(recoveredValue2456)).spr_u2031_;
                                                   if (recoveredValue2459 == 0) {
                                                      int recoveredValue2460 = recoveredValue2446 + (1);
                                                      int recoveredValue2461 = (int)(recoveredValue2460);
                                                      recoveredValue2446 = recoveredValue2461;
                                                      continue looprecoveredValue2447;
                                                   } else {
                                                      int recoveredValue2462 = ((com.spire.presentation.packages.sprjuaa)(recoveredValue2456)).spr_u2031_;
                                                      java.lang.Integer recoveredValue2463 = java.lang.Integer.valueOf((int)(recoveredValue2462));
                                                      boolean recoveredValue2464 = ((com.spire.presentation.packages.spragp)(recoveredValue2427)).spr_u215F__u00AC_((java.lang.Object)(recoveredValue2463));
                                                      if ((recoveredValue2464 ? 1 : 0) != 0) {
                                                         int recoveredValue2465 = recoveredValue2446 + (1);
                                                         int recoveredValue2466 = (int)(recoveredValue2465);
                                                         recoveredValue2446 = recoveredValue2466;
                                                         continue looprecoveredValue2447;
                                                      } else {
                                                         ((com.spire.presentation.packages.sprjuaa)(recoveredValue2456)).spr_u2031_ = 0;
                                                         int recoveredValue2467 = recoveredValue2446 + (1);
                                                         int recoveredValue2468 = (int)(recoveredValue2467);
                                                         recoveredValue2446 = recoveredValue2468;
                                                         continue looprecoveredValue2447;
                                                      }
                                                   }
                                                }
                                             }
                                          }
                                       } else {
                                          com.spire.presentation.packages.sprwvn recoveredValue2469 = ((com.spire.presentation.packages.sprrys)(recoveredValue2430)).spr_u2031_;
                                          java.lang.Object recoveredValue2470 = ((com.spire.presentation.packages.sprwvn)(recoveredValue2469)).get((int)(recoveredValue2432));
                                          java.lang.Class recoveredValue2471 = com.spire.presentation.packages.sprrys.class;
                                          java.lang.Object recoveredValue2472 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue2470), (java.lang.Class)(recoveredValue2471));
                                          com.spire.presentation.packages.sprrys recoveredValue2473 = (com.spire.presentation.packages.sprrys)((java.lang.Object)(recoveredValue2472));
                                          com.spire.presentation.packages.sprrys recoveredValue2474 = recoveredValue2473;
                                          if (recoveredValue2473 == null) {
                                             int recoveredValue2475 = recoveredValue2432 + (1);
                                             int recoveredValue2476 = (int)(recoveredValue2475);
                                             int recoveredValue2477 = (int)(recoveredValue2475);
                                             recoveredValue2432 = recoveredValue2476;
                                             recoveredValue2433 = recoveredValue2477;
                                             continue looprecoveredValue2434;
                                          } else {
                                             com.spire.presentation.packages.sprtwr recoveredValue2478 = ((com.spire.presentation.packages.sprrys)(recoveredValue2474)).spr_u232D__u2556_((int)(1036));
                                             java.lang.Class recoveredValue2479 = com.spire.presentation.packages.sprnjy.class;
                                             java.lang.Object recoveredValue2480 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue2478), (java.lang.Class)(recoveredValue2479));
                                             com.spire.presentation.packages.sprnjy recoveredValue2481 = (com.spire.presentation.packages.sprnjy)((java.lang.Object)(recoveredValue2480));
                                             com.spire.presentation.packages.sprnjy recoveredValue2482 = recoveredValue2481;
                                             if (recoveredValue2481 == null) {
                                                int recoveredValue2483 = recoveredValue2432 + (1);
                                                int recoveredValue2484 = (int)(recoveredValue2483);
                                                int recoveredValue2485 = (int)(recoveredValue2483);
                                                recoveredValue2432 = recoveredValue2484;
                                                recoveredValue2433 = recoveredValue2485;
                                                continue looprecoveredValue2434;
                                             } else {
                                                com.spire.presentation.packages.sprmzaa recoveredValue2486 = ((com.spire.presentation.packages.sprnjy)(recoveredValue2482)).spr_u2030__u2590_();
                                                int recoveredValue2487 = ((com.spire.presentation.packages.sprmzaa)(recoveredValue2486)).spr_u2122__u2589_();
                                                int recoveredValue2488 = recoveredValue2487;
                                                java.lang.Integer recoveredValue2489 = java.lang.Integer.valueOf((int)(recoveredValue2487));
                                                ((com.spire.presentation.packages.spragp)(recoveredValue2427)).spr_u257A__u00AC_((java.lang.Object)(recoveredValue2489), (java.lang.Object)(null));
                                                int recoveredValue2490 = recoveredValue2432 + (1);
                                                int recoveredValue2491 = (int)(recoveredValue2490);
                                                int recoveredValue2492 = (int)(recoveredValue2490);
                                                recoveredValue2432 = recoveredValue2491;
                                                recoveredValue2433 = recoveredValue2492;
                                                continue looprecoveredValue2434;
                                             }
                                          }
                                       }
                                    }
                                 } catch (com.spire.presentation.packages.sprcqq recoveredValue2493) {
                                    com.spire.presentation.packages.spraqaa.spr_u232C__u25A4_((java.lang.Exception)(recoveredValue2493));
                                    recoveredValue2495 = (java.lang.Object)(recoveredValue2493);
                                    break tryExitrecoveredValue2424;
                                 }
                                 }
                                 com.spire.presentation.packages.sprmzba recoveredValue2497 = new com.spire.presentation.packages.sprmzba((com.spire.presentation.packages.sprrbca)(this));
                                 ((com.spire.presentation.packages.sprrbca)(this)).spr_u233B_ = recoveredValue2497;
                                 int recoveredValue2498 = 0;
                                 int recoveredValue2499 = (int)(recoveredValue2498);
                                 int recoveredValue2500 = (int)(0);
                                 looprecoveredValue2501: while (true) {
                                    com.spire.presentation.packages.sprtxba recoveredValue2502 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
                                    com.spire.presentation.packages.sprwvn recoveredValue2503 = ((com.spire.presentation.packages.sprtxba)(recoveredValue2502)).spr_u00AE_;
                                    int recoveredValue2504 = ((com.spire.presentation.packages.sprwvn)(recoveredValue2503)).size();
                                    if (recoveredValue2500 >= recoveredValue2504) {
                                       com.spire.presentation.packages.sprtxba recoveredValue2505 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
                                       ((com.spire.presentation.packages.sprtxba)(recoveredValue2505)).spr_u203C_ = null;
                                       return;
                                    } else {
                                       com.spire.presentation.packages.sprtxba recoveredValue2506 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
                                       com.spire.presentation.packages.sprwvn recoveredValue2507 = ((com.spire.presentation.packages.sprtxba)(recoveredValue2506)).spr_u00AE_;
                                       java.lang.Object recoveredValue2508 = ((com.spire.presentation.packages.sprwvn)(recoveredValue2507)).get((int)(recoveredValue2499));
                                       com.spire.presentation.ClickHyperlink recoveredValue2509 = (com.spire.presentation.ClickHyperlink)((java.lang.Object)(recoveredValue2508));
                                       com.spire.presentation.packages.sprtxba recoveredValue2510 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
                                       int recoveredValue2511 = recoveredValue2499 + (1);
                                       com.spire.presentation.collections.SlideCollection recoveredValue2512 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u250A__u3181_();
                                       ((com.spire.presentation.ClickHyperlink)(recoveredValue2509)).spr_u2513__u2157_((com.spire.presentation.packages.sprtxba)(recoveredValue2510), (com.spire.presentation.collections.SlideCollection)(recoveredValue2512));
                                       int recoveredValue2513 = (int)(recoveredValue2511);
                                       int recoveredValue2514 = (int)(recoveredValue2511);
                                       recoveredValue2499 = recoveredValue2513;
                                       recoveredValue2500 = recoveredValue2514;
                                       continue looprecoveredValue2501;
                                    }
                                 }
                              } else {
                                 int recoveredValue2515 = 0;
                                 int recoveredValue2516 = 0;
                                 int recoveredValue2517 = (int)(recoveredValue2515);
                                 int recoveredValue2518 = (int)(recoveredValue2516);
                                 int recoveredValue2519 = (int)(0);
                                 looprecoveredValue2520: while (true) {
                                    com.spire.presentation.packages.sprwvn recoveredValue2521 = ((com.spire.presentation.packages.sprrys)(recoveredValue2307)).spr_u2031_;
                                    int recoveredValue2522 = ((com.spire.presentation.packages.sprwvn)(recoveredValue2521)).size();
                                    if (recoveredValue2519 >= recoveredValue2522) {
                                       java.lang.Object recoveredValue2594;
                                       tryExitrecoveredValue2523: {
                                 try {
                                          com.spire.presentation.packages.spragp recoveredValue2525 = new com.spire.presentation.packages.spragp();
                                          com.spire.presentation.packages.spragp recoveredValue2526 = recoveredValue2525;
                                          com.spire.presentation.packages.sprtxba recoveredValue2527 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
                                          com.spire.presentation.packages.sprvky recoveredValue2528 = ((com.spire.presentation.packages.sprtxba)(recoveredValue2527)).spr_u2019_;
                                          com.spire.presentation.packages.sprvky recoveredValue2529 = recoveredValue2528;
                                          int recoveredValue2530 = 0;
                                          int recoveredValue2531 = (int)(recoveredValue2530);
                                          int recoveredValue2532 = (int)(0);
                                          looprecoveredValue2533: while (true) {
                                             com.spire.presentation.packages.sprwvn recoveredValue2534 = ((com.spire.presentation.packages.sprrys)(recoveredValue2529)).spr_u2031_;
                                             int recoveredValue2535 = ((com.spire.presentation.packages.sprwvn)(recoveredValue2534)).size();
                                             if (recoveredValue2532 >= recoveredValue2535) {
                                                com.spire.presentation.packages.sprtxba recoveredValue2536 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
                                                com.spire.presentation.packages.sprvky recoveredValue2537 = ((com.spire.presentation.packages.sprtxba)(recoveredValue2536)).spr_u2019_;
                                                com.spire.presentation.packages.spryaz recoveredValue2538 = ((com.spire.presentation.packages.sprvky)(recoveredValue2537)).spr_u232B__u2122_();
                                                com.spire.presentation.packages.spraoy recoveredValue2539 = ((com.spire.presentation.packages.spryaz)(recoveredValue2538)).spr_u252D__u258F_();
                                                com.spire.presentation.packages.sprppaa recoveredValue2540 = ((com.spire.presentation.packages.spraoy)(recoveredValue2539)).spr_u2030__u2590_();
                                                com.spire.presentation.packages.sprkpaa recoveredValue2541 = ((com.spire.presentation.packages.sprppaa)(recoveredValue2540)).spr_u257E__u25A2_();
                                                com.spire.presentation.packages.sprkpaa recoveredValue2542 = recoveredValue2541;
                                                int recoveredValue2543 = ((com.spire.presentation.packages.spragp)(recoveredValue2526)).size();
                                                ((com.spire.presentation.packages.sprkpaa)(recoveredValue2542)).spr_u2109__u25A4_((int)(recoveredValue2543));
                                                int recoveredValue2544 = 0;
                                                int recoveredValue2545 = (int)(recoveredValue2544);
                                                looprecoveredValue2546: while (true) {
                                                   com.spire.presentation.packages.sprwvn recoveredValue2547 = ((com.spire.presentation.packages.sprkpaa)(recoveredValue2542)).spr_u2581__u25A4_();
                                                   int recoveredValue2548 = ((com.spire.presentation.packages.sprwvn)(recoveredValue2547)).size();
                                                   if (recoveredValue2545 >= recoveredValue2548) {
                                                      recoveredValue2594 = (java.lang.Object)(recoveredValue2526);
                                                      break tryExitrecoveredValue2523;
                                                   } else {
                                                      com.spire.presentation.packages.sprwvn recoveredValue2550 = ((com.spire.presentation.packages.sprkpaa)(recoveredValue2542)).spr_u2581__u25A4_();
                                                      java.lang.Object recoveredValue2551 = ((com.spire.presentation.packages.sprwvn)(recoveredValue2550)).get((int)(recoveredValue2545));
                                                      java.lang.Class recoveredValue2552 = com.spire.presentation.packages.sprjuaa.class;
                                                      java.lang.Object recoveredValue2553 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue2551), (java.lang.Class)(recoveredValue2552));
                                                      com.spire.presentation.packages.sprjuaa recoveredValue2554 = (com.spire.presentation.packages.sprjuaa)((java.lang.Object)(recoveredValue2553));
                                                      com.spire.presentation.packages.sprjuaa recoveredValue2555 = recoveredValue2554;
                                                      if (recoveredValue2554 == null) {
                                                         int recoveredValue2556 = recoveredValue2545 + (1);
                                                         int recoveredValue2557 = (int)(recoveredValue2556);
                                                         recoveredValue2545 = recoveredValue2557;
                                                         continue looprecoveredValue2546;
                                                      } else {
                                                         int recoveredValue2558 = ((com.spire.presentation.packages.sprjuaa)(recoveredValue2555)).spr_u2031_;
                                                         if (recoveredValue2558 == 0) {
                                                            int recoveredValue2559 = recoveredValue2545 + (1);
                                                            int recoveredValue2560 = (int)(recoveredValue2559);
                                                            recoveredValue2545 = recoveredValue2560;
                                                            continue looprecoveredValue2546;
                                                         } else {
                                                            int recoveredValue2561 = ((com.spire.presentation.packages.sprjuaa)(recoveredValue2555)).spr_u2031_;
                                                            java.lang.Integer recoveredValue2562 = java.lang.Integer.valueOf((int)(recoveredValue2561));
                                                            boolean recoveredValue2563 = ((com.spire.presentation.packages.spragp)(recoveredValue2526)).spr_u215F__u00AC_((java.lang.Object)(recoveredValue2562));
                                                            if ((recoveredValue2563 ? 1 : 0) != 0) {
                                                               int recoveredValue2564 = recoveredValue2545 + (1);
                                                               int recoveredValue2565 = (int)(recoveredValue2564);
                                                               recoveredValue2545 = recoveredValue2565;
                                                               continue looprecoveredValue2546;
                                                            } else {
                                                               ((com.spire.presentation.packages.sprjuaa)(recoveredValue2555)).spr_u2031_ = 0;
                                                               int recoveredValue2566 = recoveredValue2545 + (1);
                                                               int recoveredValue2567 = (int)(recoveredValue2566);
                                                               recoveredValue2545 = recoveredValue2567;
                                                               continue looprecoveredValue2546;
                                                            }
                                                         }
                                                      }
                                                   }
                                                }
                                             } else {
                                                com.spire.presentation.packages.sprwvn recoveredValue2568 = ((com.spire.presentation.packages.sprrys)(recoveredValue2529)).spr_u2031_;
                                                java.lang.Object recoveredValue2569 = ((com.spire.presentation.packages.sprwvn)(recoveredValue2568)).get((int)(recoveredValue2531));
                                                java.lang.Class recoveredValue2570 = com.spire.presentation.packages.sprrys.class;
                                                java.lang.Object recoveredValue2571 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue2569), (java.lang.Class)(recoveredValue2570));
                                                com.spire.presentation.packages.sprrys recoveredValue2572 = (com.spire.presentation.packages.sprrys)((java.lang.Object)(recoveredValue2571));
                                                com.spire.presentation.packages.sprrys recoveredValue2573 = recoveredValue2572;
                                                if (recoveredValue2572 == null) {
                                                   int recoveredValue2574 = recoveredValue2531 + (1);
                                                   int recoveredValue2575 = (int)(recoveredValue2574);
                                                   int recoveredValue2576 = (int)(recoveredValue2574);
                                                   recoveredValue2531 = recoveredValue2575;
                                                   recoveredValue2532 = recoveredValue2576;
                                                   continue looprecoveredValue2533;
                                                } else {
                                                   com.spire.presentation.packages.sprtwr recoveredValue2577 = ((com.spire.presentation.packages.sprrys)(recoveredValue2573)).spr_u232D__u2556_((int)(1036));
                                                   java.lang.Class recoveredValue2578 = com.spire.presentation.packages.sprnjy.class;
                                                   java.lang.Object recoveredValue2579 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue2577), (java.lang.Class)(recoveredValue2578));
                                                   com.spire.presentation.packages.sprnjy recoveredValue2580 = (com.spire.presentation.packages.sprnjy)((java.lang.Object)(recoveredValue2579));
                                                   com.spire.presentation.packages.sprnjy recoveredValue2581 = recoveredValue2580;
                                                   if (recoveredValue2580 == null) {
                                                      int recoveredValue2582 = recoveredValue2531 + (1);
                                                      int recoveredValue2583 = (int)(recoveredValue2582);
                                                      int recoveredValue2584 = (int)(recoveredValue2582);
                                                      recoveredValue2531 = recoveredValue2583;
                                                      recoveredValue2532 = recoveredValue2584;
                                                      continue looprecoveredValue2533;
                                                   } else {
                                                      com.spire.presentation.packages.sprmzaa recoveredValue2585 = ((com.spire.presentation.packages.sprnjy)(recoveredValue2581)).spr_u2030__u2590_();
                                                      int recoveredValue2586 = ((com.spire.presentation.packages.sprmzaa)(recoveredValue2585)).spr_u2122__u2589_();
                                                      int recoveredValue2587 = recoveredValue2586;
                                                      java.lang.Integer recoveredValue2588 = java.lang.Integer.valueOf((int)(recoveredValue2586));
                                                      ((com.spire.presentation.packages.spragp)(recoveredValue2526)).spr_u257A__u00AC_((java.lang.Object)(recoveredValue2588), (java.lang.Object)(null));
                                                      int recoveredValue2589 = recoveredValue2531 + (1);
                                                      int recoveredValue2590 = (int)(recoveredValue2589);
                                                      int recoveredValue2591 = (int)(recoveredValue2589);
                                                      recoveredValue2531 = recoveredValue2590;
                                                      recoveredValue2532 = recoveredValue2591;
                                                      continue looprecoveredValue2533;
                                                   }
                                                }
                                             }
                                          }
                                       } catch (com.spire.presentation.packages.sprcqq recoveredValue2592) {
                                          com.spire.presentation.packages.spraqaa.spr_u232C__u25A4_((java.lang.Exception)(recoveredValue2592));
                                          recoveredValue2594 = (java.lang.Object)(recoveredValue2592);
                                          break tryExitrecoveredValue2523;
                                       }
                                       }
                                       com.spire.presentation.packages.sprmzba recoveredValue2596 = new com.spire.presentation.packages.sprmzba((com.spire.presentation.packages.sprrbca)(this));
                                       ((com.spire.presentation.packages.sprrbca)(this)).spr_u233B_ = recoveredValue2596;
                                       int recoveredValue2597 = 0;
                                       int recoveredValue2598 = (int)(recoveredValue2597);
                                       int recoveredValue2599 = (int)(0);
                                       looprecoveredValue2600: while (true) {
                                          com.spire.presentation.packages.sprtxba recoveredValue2601 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
                                          com.spire.presentation.packages.sprwvn recoveredValue2602 = ((com.spire.presentation.packages.sprtxba)(recoveredValue2601)).spr_u00AE_;
                                          int recoveredValue2603 = ((com.spire.presentation.packages.sprwvn)(recoveredValue2602)).size();
                                          if (recoveredValue2599 >= recoveredValue2603) {
                                             com.spire.presentation.packages.sprtxba recoveredValue2604 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
                                             ((com.spire.presentation.packages.sprtxba)(recoveredValue2604)).spr_u203C_ = null;
                                             return;
                                          } else {
                                             com.spire.presentation.packages.sprtxba recoveredValue2605 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
                                             com.spire.presentation.packages.sprwvn recoveredValue2606 = ((com.spire.presentation.packages.sprtxba)(recoveredValue2605)).spr_u00AE_;
                                             java.lang.Object recoveredValue2607 = ((com.spire.presentation.packages.sprwvn)(recoveredValue2606)).get((int)(recoveredValue2598));
                                             com.spire.presentation.ClickHyperlink recoveredValue2608 = (com.spire.presentation.ClickHyperlink)((java.lang.Object)(recoveredValue2607));
                                             com.spire.presentation.packages.sprtxba recoveredValue2609 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
                                             int recoveredValue2610 = recoveredValue2598 + (1);
                                             com.spire.presentation.collections.SlideCollection recoveredValue2611 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u250A__u3181_();
                                             ((com.spire.presentation.ClickHyperlink)(recoveredValue2608)).spr_u2513__u2157_((com.spire.presentation.packages.sprtxba)(recoveredValue2609), (com.spire.presentation.collections.SlideCollection)(recoveredValue2611));
                                             int recoveredValue2612 = (int)(recoveredValue2610);
                                             int recoveredValue2613 = (int)(recoveredValue2610);
                                             recoveredValue2598 = recoveredValue2612;
                                             recoveredValue2599 = recoveredValue2613;
                                             continue looprecoveredValue2600;
                                          }
                                       }
                                    } else {
                                       com.spire.presentation.packages.sprwvn recoveredValue2614 = ((com.spire.presentation.packages.sprrys)(recoveredValue2307)).spr_u2031_;
                                       java.lang.Object recoveredValue2615 = ((com.spire.presentation.packages.sprwvn)(recoveredValue2614)).get((int)(recoveredValue2518));
                                       java.lang.Class recoveredValue2616 = com.spire.presentation.packages.spreaz.class;
                                       java.lang.Object recoveredValue2617 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue2615), (java.lang.Class)(recoveredValue2616));
                                       com.spire.presentation.packages.spreaz recoveredValue2618 = (com.spire.presentation.packages.spreaz)((java.lang.Object)(recoveredValue2617));
                                       com.spire.presentation.packages.spreaz recoveredValue2619 = recoveredValue2618;
                                       if (recoveredValue2618 == null) {
                                          int recoveredValue2620 = recoveredValue2518 + (1);
                                          int recoveredValue2621 = (int)(recoveredValue2517);
                                          int recoveredValue2622 = (int)(recoveredValue2620);
                                          int recoveredValue2623 = (int)(recoveredValue2620);
                                          recoveredValue2517 = recoveredValue2621;
                                          recoveredValue2518 = recoveredValue2622;
                                          recoveredValue2519 = recoveredValue2623;
                                          continue looprecoveredValue2520;
                                       } else {
                                          com.spire.presentation.packages.sprwvn recoveredValue2624 = ((com.spire.presentation.packages.sprrys)(recoveredValue2619)).spr_u2031_;
                                          int recoveredValue2625 = ((com.spire.presentation.packages.sprwvn)(recoveredValue2624)).size();
                                          if (recoveredValue2625 != 3) {
                                             com.spire.presentation.packages.sprwvn recoveredValue2626 = ((com.spire.presentation.packages.sprrys)(recoveredValue2619)).spr_u2031_;
                                             int recoveredValue2627 = ((com.spire.presentation.packages.sprwvn)(recoveredValue2626)).size();
                                             if (recoveredValue2627 != 2) {
                                                int recoveredValue2628 = recoveredValue2517 + (1);
                                                int recoveredValue2629 = recoveredValue2518 + (1);
                                                int recoveredValue2630 = (int)(recoveredValue2628);
                                                int recoveredValue2631 = (int)(recoveredValue2629);
                                                int recoveredValue2632 = (int)(recoveredValue2629);
                                                recoveredValue2517 = recoveredValue2630;
                                                recoveredValue2518 = recoveredValue2631;
                                                recoveredValue2519 = recoveredValue2632;
                                                continue looprecoveredValue2520;
                                             } else {
                                                com.spire.presentation.packages.sprwvn recoveredValue2633 = ((com.spire.presentation.packages.sprvsaa)(recoveredValue2332)).spr_u244A__u25A4_();
                                                int recoveredValue2634 = ((com.spire.presentation.packages.sprwvn)(recoveredValue2633)).size();
                                                if (recoveredValue2634 <= recoveredValue2517) {
                                                   int recoveredValue2635 = recoveredValue2517 + (1);
                                                   int recoveredValue2636 = recoveredValue2518 + (1);
                                                   int recoveredValue2637 = (int)(recoveredValue2635);
                                                   int recoveredValue2638 = (int)(recoveredValue2636);
                                                   int recoveredValue2639 = (int)(recoveredValue2636);
                                                   recoveredValue2517 = recoveredValue2637;
                                                   recoveredValue2518 = recoveredValue2638;
                                                   recoveredValue2519 = recoveredValue2639;
                                                   continue looprecoveredValue2520;
                                                } else {
                                                   com.spire.presentation.packages.sprwvn recoveredValue2640 = ((com.spire.presentation.packages.sprrys)(recoveredValue2619)).spr_u2031_;
                                                   com.spire.presentation.packages.sprxez recoveredValue2646 = new com.spire.presentation.packages.sprxez((java.lang.String)((((com.spire.presentation.packages.sprawaa)(((com.spire.presentation.packages.sprawaa)((java.lang.Object)((((com.spire.presentation.packages.sprwvn)((((com.spire.presentation.packages.sprvsaa)(recoveredValue2332)).spr_u244A__u25A4_()))).get((int)(recoveredValue2517)))))))).spr_u2547__u232E_())), (short)((short)(3)));
                                                   int recoveredValue2647 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue2640), (java.lang.Object)(recoveredValue2646));
                                                   int recoveredValue2648 = recoveredValue2517 + (1);
                                                   int recoveredValue2649 = recoveredValue2518 + (1);
                                                   int recoveredValue2650 = (int)(recoveredValue2648);
                                                   int recoveredValue2651 = (int)(recoveredValue2649);
                                                   int recoveredValue2652 = (int)(recoveredValue2649);
                                                   recoveredValue2517 = recoveredValue2650;
                                                   recoveredValue2518 = recoveredValue2651;
                                                   recoveredValue2519 = recoveredValue2652;
                                                   continue looprecoveredValue2520;
                                                }
                                             }
                                          } else {
                                             com.spire.presentation.packages.sprwvn recoveredValue2653 = ((com.spire.presentation.packages.sprrys)(recoveredValue2619)).spr_u2031_;
                                             java.lang.Object recoveredValue2654 = ((com.spire.presentation.packages.sprwvn)(recoveredValue2653)).get((int)(2));
                                             boolean recoveredValue2655 = ((java.lang.Object)(recoveredValue2654) instanceof com.spire.presentation.packages.sprxez);
                                             if ((recoveredValue2655 ? 1 : 0) == 0) {
                                                com.spire.presentation.packages.sprwvn recoveredValue2656 = ((com.spire.presentation.packages.sprrys)(recoveredValue2619)).spr_u2031_;
                                                int recoveredValue2657 = ((com.spire.presentation.packages.sprwvn)(recoveredValue2656)).size();
                                                if (recoveredValue2657 != 2) {
                                                   int recoveredValue2658 = recoveredValue2517 + (1);
                                                   int recoveredValue2659 = recoveredValue2518 + (1);
                                                   int recoveredValue2660 = (int)(recoveredValue2658);
                                                   int recoveredValue2661 = (int)(recoveredValue2659);
                                                   int recoveredValue2662 = (int)(recoveredValue2659);
                                                   recoveredValue2517 = recoveredValue2660;
                                                   recoveredValue2518 = recoveredValue2661;
                                                   recoveredValue2519 = recoveredValue2662;
                                                   continue looprecoveredValue2520;
                                                } else {
                                                   com.spire.presentation.packages.sprwvn recoveredValue2663 = ((com.spire.presentation.packages.sprvsaa)(recoveredValue2332)).spr_u244A__u25A4_();
                                                   int recoveredValue2664 = ((com.spire.presentation.packages.sprwvn)(recoveredValue2663)).size();
                                                   if (recoveredValue2664 <= recoveredValue2517) {
                                                      int recoveredValue2665 = recoveredValue2517 + (1);
                                                      int recoveredValue2666 = recoveredValue2518 + (1);
                                                      int recoveredValue2667 = (int)(recoveredValue2665);
                                                      int recoveredValue2668 = (int)(recoveredValue2666);
                                                      int recoveredValue2669 = (int)(recoveredValue2666);
                                                      recoveredValue2517 = recoveredValue2667;
                                                      recoveredValue2518 = recoveredValue2668;
                                                      recoveredValue2519 = recoveredValue2669;
                                                      continue looprecoveredValue2520;
                                                   } else {
                                                      com.spire.presentation.packages.sprwvn recoveredValue2670 = ((com.spire.presentation.packages.sprrys)(recoveredValue2619)).spr_u2031_;
                                                      com.spire.presentation.packages.sprxez recoveredValue2676 = new com.spire.presentation.packages.sprxez((java.lang.String)((((com.spire.presentation.packages.sprawaa)(((com.spire.presentation.packages.sprawaa)((java.lang.Object)((((com.spire.presentation.packages.sprwvn)((((com.spire.presentation.packages.sprvsaa)(recoveredValue2332)).spr_u244A__u25A4_()))).get((int)(recoveredValue2517)))))))).spr_u2547__u232E_())), (short)((short)(3)));
                                                      int recoveredValue2677 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue2670), (java.lang.Object)(recoveredValue2676));
                                                      int recoveredValue2678 = recoveredValue2517 + (1);
                                                      int recoveredValue2679 = recoveredValue2518 + (1);
                                                      int recoveredValue2680 = (int)(recoveredValue2678);
                                                      int recoveredValue2681 = (int)(recoveredValue2679);
                                                      int recoveredValue2682 = (int)(recoveredValue2679);
                                                      recoveredValue2517 = recoveredValue2680;
                                                      recoveredValue2518 = recoveredValue2681;
                                                      recoveredValue2519 = recoveredValue2682;
                                                      continue looprecoveredValue2520;
                                                   }
                                                }
                                             } else {
                                                com.spire.presentation.packages.sprwvn recoveredValue2683 = ((com.spire.presentation.packages.sprvsaa)(recoveredValue2332)).spr_u244A__u25A4_();
                                                int recoveredValue2684 = ((com.spire.presentation.packages.sprwvn)(recoveredValue2683)).size();
                                                if (recoveredValue2684 <= recoveredValue2517) {
                                                   com.spire.presentation.packages.sprwvn recoveredValue2685 = ((com.spire.presentation.packages.sprrys)(recoveredValue2619)).spr_u2031_;
                                                   int recoveredValue2686 = ((com.spire.presentation.packages.sprwvn)(recoveredValue2685)).size();
                                                   if (recoveredValue2686 != 2) {
                                                      int recoveredValue2687 = recoveredValue2517 + (1);
                                                      int recoveredValue2688 = recoveredValue2518 + (1);
                                                      int recoveredValue2689 = (int)(recoveredValue2687);
                                                      int recoveredValue2690 = (int)(recoveredValue2688);
                                                      int recoveredValue2691 = (int)(recoveredValue2688);
                                                      recoveredValue2517 = recoveredValue2689;
                                                      recoveredValue2518 = recoveredValue2690;
                                                      recoveredValue2519 = recoveredValue2691;
                                                      continue looprecoveredValue2520;
                                                   } else {
                                                      com.spire.presentation.packages.sprwvn recoveredValue2692 = ((com.spire.presentation.packages.sprvsaa)(recoveredValue2332)).spr_u244A__u25A4_();
                                                      int recoveredValue2693 = ((com.spire.presentation.packages.sprwvn)(recoveredValue2692)).size();
                                                      if (recoveredValue2693 <= recoveredValue2517) {
                                                         int recoveredValue2694 = recoveredValue2517 + (1);
                                                         int recoveredValue2695 = recoveredValue2518 + (1);
                                                         int recoveredValue2696 = (int)(recoveredValue2694);
                                                         int recoveredValue2697 = (int)(recoveredValue2695);
                                                         int recoveredValue2698 = (int)(recoveredValue2695);
                                                         recoveredValue2517 = recoveredValue2696;
                                                         recoveredValue2518 = recoveredValue2697;
                                                         recoveredValue2519 = recoveredValue2698;
                                                         continue looprecoveredValue2520;
                                                      } else {
                                                         com.spire.presentation.packages.sprwvn recoveredValue2699 = ((com.spire.presentation.packages.sprrys)(recoveredValue2619)).spr_u2031_;
                                                         com.spire.presentation.packages.sprxez recoveredValue2705 = new com.spire.presentation.packages.sprxez((java.lang.String)((((com.spire.presentation.packages.sprawaa)(((com.spire.presentation.packages.sprawaa)((java.lang.Object)((((com.spire.presentation.packages.sprwvn)((((com.spire.presentation.packages.sprvsaa)(recoveredValue2332)).spr_u244A__u25A4_()))).get((int)(recoveredValue2517)))))))).spr_u2547__u232E_())), (short)((short)(3)));
                                                         int recoveredValue2706 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue2699), (java.lang.Object)(recoveredValue2705));
                                                         int recoveredValue2707 = recoveredValue2517 + (1);
                                                         int recoveredValue2708 = recoveredValue2518 + (1);
                                                         int recoveredValue2709 = (int)(recoveredValue2707);
                                                         int recoveredValue2710 = (int)(recoveredValue2708);
                                                         int recoveredValue2711 = (int)(recoveredValue2708);
                                                         recoveredValue2517 = recoveredValue2709;
                                                         recoveredValue2518 = recoveredValue2710;
                                                         recoveredValue2519 = recoveredValue2711;
                                                         continue looprecoveredValue2520;
                                                      }
                                                   }
                                                } else {
                                                   com.spire.presentation.packages.sprwvn recoveredValue2712 = ((com.spire.presentation.packages.sprrys)(recoveredValue2619)).spr_u2031_;
                                                   java.lang.Object recoveredValue2713 = ((com.spire.presentation.packages.sprwvn)(recoveredValue2712)).get((int)(2));
                                                   com.spire.presentation.packages.sprxez recoveredValue2714 = (com.spire.presentation.packages.sprxez)((java.lang.Object)(recoveredValue2713));
                                                   com.spire.presentation.packages.sprwvn recoveredValue2715 = ((com.spire.presentation.packages.sprvsaa)(recoveredValue2332)).spr_u244A__u25A4_();
                                                   java.lang.Object recoveredValue2716 = ((com.spire.presentation.packages.sprwvn)(recoveredValue2715)).get((int)(recoveredValue2517));
                                                   com.spire.presentation.packages.sprawaa recoveredValue2717 = (com.spire.presentation.packages.sprawaa)((java.lang.Object)(recoveredValue2716));
                                                   java.lang.String recoveredValue2718 = ((com.spire.presentation.packages.sprawaa)(recoveredValue2717)).spr_u2547__u232E_();
                                                   ((com.spire.presentation.packages.sprxez)(recoveredValue2714)).spr_u25A2__u2530_((java.lang.String)(recoveredValue2718));
                                                   int recoveredValue2719 = recoveredValue2517 + (1);
                                                   int recoveredValue2720 = recoveredValue2518 + (1);
                                                   int recoveredValue2721 = (int)(recoveredValue2719);
                                                   int recoveredValue2722 = (int)(recoveredValue2720);
                                                   int recoveredValue2723 = (int)(recoveredValue2720);
                                                   recoveredValue2517 = recoveredValue2721;
                                                   recoveredValue2518 = recoveredValue2722;
                                                   recoveredValue2519 = recoveredValue2723;
                                                   continue looprecoveredValue2520;
                                                }
                                             }
                                          }
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               }
               }
               java.lang.Object recoveredValue3035;
               joinrecoveredValue2725: {
         if (recoveredValue2307 == null) {
                  java.lang.Object recoveredValue2799;
                  tryExitrecoveredValue2726: {
            try {
                     com.spire.presentation.packages.spragp recoveredValue2728 = new com.spire.presentation.packages.spragp();
                     com.spire.presentation.packages.spragp recoveredValue2729 = recoveredValue2728;
                     com.spire.presentation.packages.sprtxba recoveredValue2730 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
                     com.spire.presentation.packages.sprvky recoveredValue2731 = ((com.spire.presentation.packages.sprtxba)(recoveredValue2730)).spr_u2019_;
                     com.spire.presentation.packages.sprvky recoveredValue2732 = recoveredValue2731;
                     int recoveredValue2733 = 0;
                     int recoveredValue2735 = (int)(recoveredValue2733);
                     int recoveredValue2736 = (int)(0);
                     int recoveredValue2763;
                     loopExitrecoveredValue2734: {
               looprecoveredValue2737: while (true) {
                        com.spire.presentation.packages.sprwvn recoveredValue2738 = ((com.spire.presentation.packages.sprrys)(recoveredValue2732)).spr_u2031_;
                        int recoveredValue2739 = ((com.spire.presentation.packages.sprwvn)(recoveredValue2738)).size();
                        if (recoveredValue2736 >= recoveredValue2739) {
                           recoveredValue2763 = (int)(recoveredValue2735);
                           break loopExitrecoveredValue2734;
                        } else {
                           com.spire.presentation.packages.sprwvn recoveredValue2741 = ((com.spire.presentation.packages.sprrys)(recoveredValue2732)).spr_u2031_;
                           java.lang.Object recoveredValue2742 = ((com.spire.presentation.packages.sprwvn)(recoveredValue2741)).get((int)(recoveredValue2735));
                           java.lang.Class recoveredValue2743 = com.spire.presentation.packages.sprrys.class;
                           java.lang.Object recoveredValue2744 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue2742), (java.lang.Class)(recoveredValue2743));
                           com.spire.presentation.packages.sprrys recoveredValue2745 = (com.spire.presentation.packages.sprrys)((java.lang.Object)(recoveredValue2744));
                           com.spire.presentation.packages.sprrys recoveredValue2746 = recoveredValue2745;
                           joinrecoveredValue2747: {
                     if (recoveredValue2745 == null) {
                              
                              break joinrecoveredValue2747;
                           } else {
                              com.spire.presentation.packages.sprtwr recoveredValue2749 = ((com.spire.presentation.packages.sprrys)(recoveredValue2746)).spr_u232D__u2556_((int)(1036));
                              java.lang.Class recoveredValue2750 = com.spire.presentation.packages.sprnjy.class;
                              java.lang.Object recoveredValue2751 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue2749), (java.lang.Class)(recoveredValue2750));
                              com.spire.presentation.packages.sprnjy recoveredValue2752 = (com.spire.presentation.packages.sprnjy)((java.lang.Object)(recoveredValue2751));
                              com.spire.presentation.packages.sprnjy recoveredValue2753 = recoveredValue2752;
                              if (recoveredValue2752 == null) {
                                 
                                 break joinrecoveredValue2747;
                              } else {
                                 com.spire.presentation.packages.sprmzaa recoveredValue2755 = ((com.spire.presentation.packages.sprnjy)(recoveredValue2753)).spr_u2030__u2590_();
                                 int recoveredValue2756 = ((com.spire.presentation.packages.sprmzaa)(recoveredValue2755)).spr_u2122__u2589_();
                                 int recoveredValue2757 = recoveredValue2756;
                                 java.lang.Integer recoveredValue2758 = java.lang.Integer.valueOf((int)(recoveredValue2756));
                                 ((com.spire.presentation.packages.spragp)(recoveredValue2729)).spr_u257A__u00AC_((java.lang.Object)(recoveredValue2758), (java.lang.Object)(null));
                                 
                                 break joinrecoveredValue2747;
                              }
                           }
                           }
                           int recoveredValue2760 = recoveredValue2735 + (1);
                           int recoveredValue2761 = (int)(recoveredValue2760);
                           int recoveredValue2762 = (int)(recoveredValue2760);
                           recoveredValue2735 = recoveredValue2761;
                           recoveredValue2736 = recoveredValue2762;
                           continue looprecoveredValue2737;
                        }
                     }
                     }
                     com.spire.presentation.packages.sprtxba recoveredValue2764 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
                     com.spire.presentation.packages.sprvky recoveredValue2765 = ((com.spire.presentation.packages.sprtxba)(recoveredValue2764)).spr_u2019_;
                     com.spire.presentation.packages.spryaz recoveredValue2766 = ((com.spire.presentation.packages.sprvky)(recoveredValue2765)).spr_u232B__u2122_();
                     com.spire.presentation.packages.spraoy recoveredValue2767 = ((com.spire.presentation.packages.spryaz)(recoveredValue2766)).spr_u252D__u258F_();
                     com.spire.presentation.packages.sprppaa recoveredValue2768 = ((com.spire.presentation.packages.spraoy)(recoveredValue2767)).spr_u2030__u2590_();
                     com.spire.presentation.packages.sprkpaa recoveredValue2769 = ((com.spire.presentation.packages.sprppaa)(recoveredValue2768)).spr_u257E__u25A2_();
                     com.spire.presentation.packages.sprkpaa recoveredValue2770 = recoveredValue2769;
                     int recoveredValue2771 = ((com.spire.presentation.packages.spragp)(recoveredValue2729)).size();
                     ((com.spire.presentation.packages.sprkpaa)(recoveredValue2770)).spr_u2109__u25A4_((int)(recoveredValue2771));
                     int recoveredValue2772 = 0;
                     int recoveredValue2774 = (int)(recoveredValue2772);
                     loopExitrecoveredValue2773: {
               looprecoveredValue2775: while (true) {
                        com.spire.presentation.packages.sprwvn recoveredValue2776 = ((com.spire.presentation.packages.sprkpaa)(recoveredValue2770)).spr_u2581__u25A4_();
                        int recoveredValue2777 = ((com.spire.presentation.packages.sprwvn)(recoveredValue2776)).size();
                        if (recoveredValue2774 >= recoveredValue2777) {
                           
                           break loopExitrecoveredValue2773;
                        } else {
                           com.spire.presentation.packages.sprwvn recoveredValue2779 = ((com.spire.presentation.packages.sprkpaa)(recoveredValue2770)).spr_u2581__u25A4_();
                           java.lang.Object recoveredValue2780 = ((com.spire.presentation.packages.sprwvn)(recoveredValue2779)).get((int)(recoveredValue2774));
                           java.lang.Class recoveredValue2781 = com.spire.presentation.packages.sprjuaa.class;
                           java.lang.Object recoveredValue2782 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue2780), (java.lang.Class)(recoveredValue2781));
                           com.spire.presentation.packages.sprjuaa recoveredValue2783 = (com.spire.presentation.packages.sprjuaa)((java.lang.Object)(recoveredValue2782));
                           com.spire.presentation.packages.sprjuaa recoveredValue2784 = recoveredValue2783;
                           joinrecoveredValue2785: {
                     if (recoveredValue2783 == null) {
                              
                              break joinrecoveredValue2785;
                           } else {
                              int recoveredValue2787 = ((com.spire.presentation.packages.sprjuaa)(recoveredValue2784)).spr_u2031_;
                              if (recoveredValue2787 == 0) {
                                 
                                 break joinrecoveredValue2785;
                              } else {
                                 int recoveredValue2789 = ((com.spire.presentation.packages.sprjuaa)(recoveredValue2784)).spr_u2031_;
                                 java.lang.Integer recoveredValue2790 = java.lang.Integer.valueOf((int)(recoveredValue2789));
                                 boolean recoveredValue2791 = ((com.spire.presentation.packages.spragp)(recoveredValue2729)).spr_u215F__u00AC_((java.lang.Object)(recoveredValue2790));
                                 if ((recoveredValue2791 ? 1 : 0) != 0) {
                                    
                                    break joinrecoveredValue2785;
                                 } else {
                                    ((com.spire.presentation.packages.sprjuaa)(recoveredValue2784)).spr_u2031_ = 0;
                                    
                                    break joinrecoveredValue2785;
                                 }
                              }
                           }
                           }
                           int recoveredValue2794 = recoveredValue2774 + (1);
                           int recoveredValue2795 = (int)(recoveredValue2794);
                           recoveredValue2774 = recoveredValue2795;
                           continue looprecoveredValue2775;
                        }
                     }
                     }
                     recoveredValue2799 = (java.lang.Object)(recoveredValue2729);
                     break tryExitrecoveredValue2726;
                  } catch (com.spire.presentation.packages.sprcqq recoveredValue2797) {
                     com.spire.presentation.packages.spraqaa.spr_u232C__u25A4_((java.lang.Exception)(recoveredValue2797));
                     recoveredValue2799 = (java.lang.Object)(recoveredValue2797);
                     break tryExitrecoveredValue2726;
                  }
                  }
                  recoveredValue3035 = (java.lang.Object)(recoveredValue2799);
                  break joinrecoveredValue2725;
               } else {
                  if (recoveredValue2724 == null) {
                     java.lang.Object recoveredValue2874;
                     tryExitrecoveredValue2801: {
               try {
                        com.spire.presentation.packages.spragp recoveredValue2803 = new com.spire.presentation.packages.spragp();
                        com.spire.presentation.packages.spragp recoveredValue2804 = recoveredValue2803;
                        com.spire.presentation.packages.sprtxba recoveredValue2805 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
                        com.spire.presentation.packages.sprvky recoveredValue2806 = ((com.spire.presentation.packages.sprtxba)(recoveredValue2805)).spr_u2019_;
                        com.spire.presentation.packages.sprvky recoveredValue2807 = recoveredValue2806;
                        int recoveredValue2808 = 0;
                        int recoveredValue2810 = (int)(recoveredValue2808);
                        int recoveredValue2811 = (int)(0);
                        int recoveredValue2838;
                        loopExitrecoveredValue2809: {
                  looprecoveredValue2812: while (true) {
                           com.spire.presentation.packages.sprwvn recoveredValue2813 = ((com.spire.presentation.packages.sprrys)(recoveredValue2807)).spr_u2031_;
                           int recoveredValue2814 = ((com.spire.presentation.packages.sprwvn)(recoveredValue2813)).size();
                           if (recoveredValue2811 >= recoveredValue2814) {
                              recoveredValue2838 = (int)(recoveredValue2810);
                              break loopExitrecoveredValue2809;
                           } else {
                              com.spire.presentation.packages.sprwvn recoveredValue2816 = ((com.spire.presentation.packages.sprrys)(recoveredValue2807)).spr_u2031_;
                              java.lang.Object recoveredValue2817 = ((com.spire.presentation.packages.sprwvn)(recoveredValue2816)).get((int)(recoveredValue2810));
                              java.lang.Class recoveredValue2818 = com.spire.presentation.packages.sprrys.class;
                              java.lang.Object recoveredValue2819 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue2817), (java.lang.Class)(recoveredValue2818));
                              com.spire.presentation.packages.sprrys recoveredValue2820 = (com.spire.presentation.packages.sprrys)((java.lang.Object)(recoveredValue2819));
                              com.spire.presentation.packages.sprrys recoveredValue2821 = recoveredValue2820;
                              joinrecoveredValue2822: {
                        if (recoveredValue2820 == null) {
                                 
                                 break joinrecoveredValue2822;
                              } else {
                                 com.spire.presentation.packages.sprtwr recoveredValue2824 = ((com.spire.presentation.packages.sprrys)(recoveredValue2821)).spr_u232D__u2556_((int)(1036));
                                 java.lang.Class recoveredValue2825 = com.spire.presentation.packages.sprnjy.class;
                                 java.lang.Object recoveredValue2826 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue2824), (java.lang.Class)(recoveredValue2825));
                                 com.spire.presentation.packages.sprnjy recoveredValue2827 = (com.spire.presentation.packages.sprnjy)((java.lang.Object)(recoveredValue2826));
                                 com.spire.presentation.packages.sprnjy recoveredValue2828 = recoveredValue2827;
                                 if (recoveredValue2827 == null) {
                                    
                                    break joinrecoveredValue2822;
                                 } else {
                                    com.spire.presentation.packages.sprmzaa recoveredValue2830 = ((com.spire.presentation.packages.sprnjy)(recoveredValue2828)).spr_u2030__u2590_();
                                    int recoveredValue2831 = ((com.spire.presentation.packages.sprmzaa)(recoveredValue2830)).spr_u2122__u2589_();
                                    int recoveredValue2832 = recoveredValue2831;
                                    java.lang.Integer recoveredValue2833 = java.lang.Integer.valueOf((int)(recoveredValue2831));
                                    ((com.spire.presentation.packages.spragp)(recoveredValue2804)).spr_u257A__u00AC_((java.lang.Object)(recoveredValue2833), (java.lang.Object)(null));
                                    
                                    break joinrecoveredValue2822;
                                 }
                              }
                              }
                              int recoveredValue2835 = recoveredValue2810 + (1);
                              int recoveredValue2836 = (int)(recoveredValue2835);
                              int recoveredValue2837 = (int)(recoveredValue2835);
                              recoveredValue2810 = recoveredValue2836;
                              recoveredValue2811 = recoveredValue2837;
                              continue looprecoveredValue2812;
                           }
                        }
                        }
                        com.spire.presentation.packages.sprtxba recoveredValue2839 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
                        com.spire.presentation.packages.sprvky recoveredValue2840 = ((com.spire.presentation.packages.sprtxba)(recoveredValue2839)).spr_u2019_;
                        com.spire.presentation.packages.spryaz recoveredValue2841 = ((com.spire.presentation.packages.sprvky)(recoveredValue2840)).spr_u232B__u2122_();
                        com.spire.presentation.packages.spraoy recoveredValue2842 = ((com.spire.presentation.packages.spryaz)(recoveredValue2841)).spr_u252D__u258F_();
                        com.spire.presentation.packages.sprppaa recoveredValue2843 = ((com.spire.presentation.packages.spraoy)(recoveredValue2842)).spr_u2030__u2590_();
                        com.spire.presentation.packages.sprkpaa recoveredValue2844 = ((com.spire.presentation.packages.sprppaa)(recoveredValue2843)).spr_u257E__u25A2_();
                        com.spire.presentation.packages.sprkpaa recoveredValue2845 = recoveredValue2844;
                        int recoveredValue2846 = ((com.spire.presentation.packages.spragp)(recoveredValue2804)).size();
                        ((com.spire.presentation.packages.sprkpaa)(recoveredValue2845)).spr_u2109__u25A4_((int)(recoveredValue2846));
                        int recoveredValue2847 = 0;
                        int recoveredValue2849 = (int)(recoveredValue2847);
                        loopExitrecoveredValue2848: {
                  looprecoveredValue2850: while (true) {
                           com.spire.presentation.packages.sprwvn recoveredValue2851 = ((com.spire.presentation.packages.sprkpaa)(recoveredValue2845)).spr_u2581__u25A4_();
                           int recoveredValue2852 = ((com.spire.presentation.packages.sprwvn)(recoveredValue2851)).size();
                           if (recoveredValue2849 >= recoveredValue2852) {
                              
                              break loopExitrecoveredValue2848;
                           } else {
                              com.spire.presentation.packages.sprwvn recoveredValue2854 = ((com.spire.presentation.packages.sprkpaa)(recoveredValue2845)).spr_u2581__u25A4_();
                              java.lang.Object recoveredValue2855 = ((com.spire.presentation.packages.sprwvn)(recoveredValue2854)).get((int)(recoveredValue2849));
                              java.lang.Class recoveredValue2856 = com.spire.presentation.packages.sprjuaa.class;
                              java.lang.Object recoveredValue2857 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue2855), (java.lang.Class)(recoveredValue2856));
                              com.spire.presentation.packages.sprjuaa recoveredValue2858 = (com.spire.presentation.packages.sprjuaa)((java.lang.Object)(recoveredValue2857));
                              com.spire.presentation.packages.sprjuaa recoveredValue2859 = recoveredValue2858;
                              joinrecoveredValue2860: {
                        if (recoveredValue2858 == null) {
                                 
                                 break joinrecoveredValue2860;
                              } else {
                                 int recoveredValue2862 = ((com.spire.presentation.packages.sprjuaa)(recoveredValue2859)).spr_u2031_;
                                 if (recoveredValue2862 == 0) {
                                    
                                    break joinrecoveredValue2860;
                                 } else {
                                    int recoveredValue2864 = ((com.spire.presentation.packages.sprjuaa)(recoveredValue2859)).spr_u2031_;
                                    java.lang.Integer recoveredValue2865 = java.lang.Integer.valueOf((int)(recoveredValue2864));
                                    boolean recoveredValue2866 = ((com.spire.presentation.packages.spragp)(recoveredValue2804)).spr_u215F__u00AC_((java.lang.Object)(recoveredValue2865));
                                    if ((recoveredValue2866 ? 1 : 0) != 0) {
                                       
                                       break joinrecoveredValue2860;
                                    } else {
                                       ((com.spire.presentation.packages.sprjuaa)(recoveredValue2859)).spr_u2031_ = 0;
                                       
                                       break joinrecoveredValue2860;
                                    }
                                 }
                              }
                              }
                              int recoveredValue2869 = recoveredValue2849 + (1);
                              int recoveredValue2870 = (int)(recoveredValue2869);
                              recoveredValue2849 = recoveredValue2870;
                              continue looprecoveredValue2850;
                           }
                        }
                        }
                        recoveredValue2874 = (java.lang.Object)(recoveredValue2804);
                        break tryExitrecoveredValue2801;
                     } catch (com.spire.presentation.packages.sprcqq recoveredValue2872) {
                        com.spire.presentation.packages.spraqaa.spr_u232C__u25A4_((java.lang.Exception)(recoveredValue2872));
                        recoveredValue2874 = (java.lang.Object)(recoveredValue2872);
                        break tryExitrecoveredValue2801;
                     }
                     }
                     recoveredValue3035 = (java.lang.Object)(recoveredValue2874);
                     break joinrecoveredValue2725;
                  } else {
                     int recoveredValue2876 = 0;
                     int recoveredValue2877 = 0;
                     int recoveredValue2878 = (int)(recoveredValue2876);
                     int recoveredValue2879 = (int)(recoveredValue2877);
                     int recoveredValue2880 = (int)(0);
                     looprecoveredValue2881: while (true) {
                        com.spire.presentation.packages.sprwvn recoveredValue2882 = ((com.spire.presentation.packages.sprrys)(recoveredValue2307)).spr_u2031_;
                        int recoveredValue2883 = ((com.spire.presentation.packages.sprwvn)(recoveredValue2882)).size();
                        if (recoveredValue2880 >= recoveredValue2883) {
                           java.lang.Object recoveredValue2957;
                           tryExitrecoveredValue2884: {
                     try {
                              com.spire.presentation.packages.spragp recoveredValue2886 = new com.spire.presentation.packages.spragp();
                              com.spire.presentation.packages.spragp recoveredValue2887 = recoveredValue2886;
                              com.spire.presentation.packages.sprtxba recoveredValue2888 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
                              com.spire.presentation.packages.sprvky recoveredValue2889 = ((com.spire.presentation.packages.sprtxba)(recoveredValue2888)).spr_u2019_;
                              com.spire.presentation.packages.sprvky recoveredValue2890 = recoveredValue2889;
                              int recoveredValue2891 = 0;
                              int recoveredValue2893 = (int)(recoveredValue2891);
                              int recoveredValue2894 = (int)(0);
                              int recoveredValue2921;
                              loopExitrecoveredValue2892: {
                        looprecoveredValue2895: while (true) {
                                 com.spire.presentation.packages.sprwvn recoveredValue2896 = ((com.spire.presentation.packages.sprrys)(recoveredValue2890)).spr_u2031_;
                                 int recoveredValue2897 = ((com.spire.presentation.packages.sprwvn)(recoveredValue2896)).size();
                                 if (recoveredValue2894 >= recoveredValue2897) {
                                    recoveredValue2921 = (int)(recoveredValue2893);
                                    break loopExitrecoveredValue2892;
                                 } else {
                                    com.spire.presentation.packages.sprwvn recoveredValue2899 = ((com.spire.presentation.packages.sprrys)(recoveredValue2890)).spr_u2031_;
                                    java.lang.Object recoveredValue2900 = ((com.spire.presentation.packages.sprwvn)(recoveredValue2899)).get((int)(recoveredValue2893));
                                    java.lang.Class recoveredValue2901 = com.spire.presentation.packages.sprrys.class;
                                    java.lang.Object recoveredValue2902 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue2900), (java.lang.Class)(recoveredValue2901));
                                    com.spire.presentation.packages.sprrys recoveredValue2903 = (com.spire.presentation.packages.sprrys)((java.lang.Object)(recoveredValue2902));
                                    com.spire.presentation.packages.sprrys recoveredValue2904 = recoveredValue2903;
                                    joinrecoveredValue2905: {
                              if (recoveredValue2903 == null) {
                                       
                                       break joinrecoveredValue2905;
                                    } else {
                                       com.spire.presentation.packages.sprtwr recoveredValue2907 = ((com.spire.presentation.packages.sprrys)(recoveredValue2904)).spr_u232D__u2556_((int)(1036));
                                       java.lang.Class recoveredValue2908 = com.spire.presentation.packages.sprnjy.class;
                                       java.lang.Object recoveredValue2909 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue2907), (java.lang.Class)(recoveredValue2908));
                                       com.spire.presentation.packages.sprnjy recoveredValue2910 = (com.spire.presentation.packages.sprnjy)((java.lang.Object)(recoveredValue2909));
                                       com.spire.presentation.packages.sprnjy recoveredValue2911 = recoveredValue2910;
                                       if (recoveredValue2910 == null) {
                                          
                                          break joinrecoveredValue2905;
                                       } else {
                                          com.spire.presentation.packages.sprmzaa recoveredValue2913 = ((com.spire.presentation.packages.sprnjy)(recoveredValue2911)).spr_u2030__u2590_();
                                          int recoveredValue2914 = ((com.spire.presentation.packages.sprmzaa)(recoveredValue2913)).spr_u2122__u2589_();
                                          int recoveredValue2915 = recoveredValue2914;
                                          java.lang.Integer recoveredValue2916 = java.lang.Integer.valueOf((int)(recoveredValue2914));
                                          ((com.spire.presentation.packages.spragp)(recoveredValue2887)).spr_u257A__u00AC_((java.lang.Object)(recoveredValue2916), (java.lang.Object)(null));
                                          
                                          break joinrecoveredValue2905;
                                       }
                                    }
                                    }
                                    int recoveredValue2918 = recoveredValue2893 + (1);
                                    int recoveredValue2919 = (int)(recoveredValue2918);
                                    int recoveredValue2920 = (int)(recoveredValue2918);
                                    recoveredValue2893 = recoveredValue2919;
                                    recoveredValue2894 = recoveredValue2920;
                                    continue looprecoveredValue2895;
                                 }
                              }
                              }
                              com.spire.presentation.packages.sprtxba recoveredValue2922 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
                              com.spire.presentation.packages.sprvky recoveredValue2923 = ((com.spire.presentation.packages.sprtxba)(recoveredValue2922)).spr_u2019_;
                              com.spire.presentation.packages.spryaz recoveredValue2924 = ((com.spire.presentation.packages.sprvky)(recoveredValue2923)).spr_u232B__u2122_();
                              com.spire.presentation.packages.spraoy recoveredValue2925 = ((com.spire.presentation.packages.spryaz)(recoveredValue2924)).spr_u252D__u258F_();
                              com.spire.presentation.packages.sprppaa recoveredValue2926 = ((com.spire.presentation.packages.spraoy)(recoveredValue2925)).spr_u2030__u2590_();
                              com.spire.presentation.packages.sprkpaa recoveredValue2927 = ((com.spire.presentation.packages.sprppaa)(recoveredValue2926)).spr_u257E__u25A2_();
                              com.spire.presentation.packages.sprkpaa recoveredValue2928 = recoveredValue2927;
                              int recoveredValue2929 = ((com.spire.presentation.packages.spragp)(recoveredValue2887)).size();
                              ((com.spire.presentation.packages.sprkpaa)(recoveredValue2928)).spr_u2109__u25A4_((int)(recoveredValue2929));
                              int recoveredValue2930 = 0;
                              int recoveredValue2932 = (int)(recoveredValue2930);
                              loopExitrecoveredValue2931: {
                        looprecoveredValue2933: while (true) {
                                 com.spire.presentation.packages.sprwvn recoveredValue2934 = ((com.spire.presentation.packages.sprkpaa)(recoveredValue2928)).spr_u2581__u25A4_();
                                 int recoveredValue2935 = ((com.spire.presentation.packages.sprwvn)(recoveredValue2934)).size();
                                 if (recoveredValue2932 >= recoveredValue2935) {
                                    
                                    break loopExitrecoveredValue2931;
                                 } else {
                                    com.spire.presentation.packages.sprwvn recoveredValue2937 = ((com.spire.presentation.packages.sprkpaa)(recoveredValue2928)).spr_u2581__u25A4_();
                                    java.lang.Object recoveredValue2938 = ((com.spire.presentation.packages.sprwvn)(recoveredValue2937)).get((int)(recoveredValue2932));
                                    java.lang.Class recoveredValue2939 = com.spire.presentation.packages.sprjuaa.class;
                                    java.lang.Object recoveredValue2940 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue2938), (java.lang.Class)(recoveredValue2939));
                                    com.spire.presentation.packages.sprjuaa recoveredValue2941 = (com.spire.presentation.packages.sprjuaa)((java.lang.Object)(recoveredValue2940));
                                    com.spire.presentation.packages.sprjuaa recoveredValue2942 = recoveredValue2941;
                                    joinrecoveredValue2943: {
                              if (recoveredValue2941 == null) {
                                       
                                       break joinrecoveredValue2943;
                                    } else {
                                       int recoveredValue2945 = ((com.spire.presentation.packages.sprjuaa)(recoveredValue2942)).spr_u2031_;
                                       if (recoveredValue2945 == 0) {
                                          
                                          break joinrecoveredValue2943;
                                       } else {
                                          int recoveredValue2947 = ((com.spire.presentation.packages.sprjuaa)(recoveredValue2942)).spr_u2031_;
                                          java.lang.Integer recoveredValue2948 = java.lang.Integer.valueOf((int)(recoveredValue2947));
                                          boolean recoveredValue2949 = ((com.spire.presentation.packages.spragp)(recoveredValue2887)).spr_u215F__u00AC_((java.lang.Object)(recoveredValue2948));
                                          if ((recoveredValue2949 ? 1 : 0) != 0) {
                                             
                                             break joinrecoveredValue2943;
                                          } else {
                                             ((com.spire.presentation.packages.sprjuaa)(recoveredValue2942)).spr_u2031_ = 0;
                                             
                                             break joinrecoveredValue2943;
                                          }
                                       }
                                    }
                                    }
                                    int recoveredValue2952 = recoveredValue2932 + (1);
                                    int recoveredValue2953 = (int)(recoveredValue2952);
                                    recoveredValue2932 = recoveredValue2953;
                                    continue looprecoveredValue2933;
                                 }
                              }
                              }
                              recoveredValue2957 = (java.lang.Object)(recoveredValue2887);
                              break tryExitrecoveredValue2884;
                           } catch (com.spire.presentation.packages.sprcqq recoveredValue2955) {
                              com.spire.presentation.packages.spraqaa.spr_u232C__u25A4_((java.lang.Exception)(recoveredValue2955));
                              recoveredValue2957 = (java.lang.Object)(recoveredValue2955);
                              break tryExitrecoveredValue2884;
                           }
                           }
                           recoveredValue3035 = (java.lang.Object)(recoveredValue2957);
                           break joinrecoveredValue2725;
                        } else {
                           com.spire.presentation.packages.sprwvn recoveredValue2959 = ((com.spire.presentation.packages.sprrys)(recoveredValue2307)).spr_u2031_;
                           java.lang.Object recoveredValue2960 = ((com.spire.presentation.packages.sprwvn)(recoveredValue2959)).get((int)(recoveredValue2879));
                           java.lang.Class recoveredValue2961 = com.spire.presentation.packages.spreaz.class;
                           java.lang.Object recoveredValue2962 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue2960), (java.lang.Class)(recoveredValue2961));
                           com.spire.presentation.packages.spreaz recoveredValue2963 = (com.spire.presentation.packages.spreaz)((java.lang.Object)(recoveredValue2962));
                           com.spire.presentation.packages.spreaz recoveredValue2964 = recoveredValue2963;
                           int recoveredValue3030;
                           joinrecoveredValue2965: {
                     if (recoveredValue2963 == null) {
                              recoveredValue3030 = (int)(recoveredValue2878);
                              break joinrecoveredValue2965;
                           } else {
                              com.spire.presentation.packages.sprwvn recoveredValue2967 = ((com.spire.presentation.packages.sprrys)(recoveredValue2964)).spr_u2031_;
                              int recoveredValue2968 = ((com.spire.presentation.packages.sprwvn)(recoveredValue2967)).size();
                              joinrecoveredValue2969: {
                        if (recoveredValue2968 != 3) {
                                 com.spire.presentation.packages.sprwvn recoveredValue2970 = ((com.spire.presentation.packages.sprrys)(recoveredValue2964)).spr_u2031_;
                                 int recoveredValue2971 = ((com.spire.presentation.packages.sprwvn)(recoveredValue2970)).size();
                                 if (recoveredValue2971 != 2) {
                                    
                                    break joinrecoveredValue2969;
                                 } else {
                                    com.spire.presentation.packages.sprwvn recoveredValue2973 = ((com.spire.presentation.packages.sprvsaa)(recoveredValue2724)).spr_u244A__u25A4_();
                                    int recoveredValue2974 = ((com.spire.presentation.packages.sprwvn)(recoveredValue2973)).size();
                                    if (recoveredValue2974 <= recoveredValue2878) {
                                       
                                       break joinrecoveredValue2969;
                                    } else {
                                       com.spire.presentation.packages.sprwvn recoveredValue2976 = ((com.spire.presentation.packages.sprrys)(recoveredValue2964)).spr_u2031_;
                                       com.spire.presentation.packages.sprxez recoveredValue2982 = new com.spire.presentation.packages.sprxez((java.lang.String)((((com.spire.presentation.packages.sprawaa)(((com.spire.presentation.packages.sprawaa)((java.lang.Object)((((com.spire.presentation.packages.sprwvn)((((com.spire.presentation.packages.sprvsaa)(recoveredValue2724)).spr_u244A__u25A4_()))).get((int)(recoveredValue2878)))))))).spr_u2547__u232E_())), (short)((short)(3)));
                                       int recoveredValue2983 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue2976), (java.lang.Object)(recoveredValue2982));
                                       
                                       break joinrecoveredValue2969;
                                    }
                                 }
                              } else {
                                 com.spire.presentation.packages.sprwvn recoveredValue2985 = ((com.spire.presentation.packages.sprrys)(recoveredValue2964)).spr_u2031_;
                                 java.lang.Object recoveredValue2986 = ((com.spire.presentation.packages.sprwvn)(recoveredValue2985)).get((int)(2));
                                 boolean recoveredValue2987 = ((java.lang.Object)(recoveredValue2986) instanceof com.spire.presentation.packages.sprxez);
                                 if ((recoveredValue2987 ? 1 : 0) == 0) {
                                    com.spire.presentation.packages.sprwvn recoveredValue2988 = ((com.spire.presentation.packages.sprrys)(recoveredValue2964)).spr_u2031_;
                                    int recoveredValue2989 = ((com.spire.presentation.packages.sprwvn)(recoveredValue2988)).size();
                                    if (recoveredValue2989 != 2) {
                                       
                                       break joinrecoveredValue2969;
                                    } else {
                                       com.spire.presentation.packages.sprwvn recoveredValue2991 = ((com.spire.presentation.packages.sprvsaa)(recoveredValue2724)).spr_u244A__u25A4_();
                                       int recoveredValue2992 = ((com.spire.presentation.packages.sprwvn)(recoveredValue2991)).size();
                                       if (recoveredValue2992 <= recoveredValue2878) {
                                          
                                          break joinrecoveredValue2969;
                                       } else {
                                          com.spire.presentation.packages.sprwvn recoveredValue2994 = ((com.spire.presentation.packages.sprrys)(recoveredValue2964)).spr_u2031_;
                                          com.spire.presentation.packages.sprxez recoveredValue3000 = new com.spire.presentation.packages.sprxez((java.lang.String)((((com.spire.presentation.packages.sprawaa)(((com.spire.presentation.packages.sprawaa)((java.lang.Object)((((com.spire.presentation.packages.sprwvn)((((com.spire.presentation.packages.sprvsaa)(recoveredValue2724)).spr_u244A__u25A4_()))).get((int)(recoveredValue2878)))))))).spr_u2547__u232E_())), (short)((short)(3)));
                                          int recoveredValue3001 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue2994), (java.lang.Object)(recoveredValue3000));
                                          
                                          break joinrecoveredValue2969;
                                       }
                                    }
                                 } else {
                                    com.spire.presentation.packages.sprwvn recoveredValue3003 = ((com.spire.presentation.packages.sprvsaa)(recoveredValue2724)).spr_u244A__u25A4_();
                                    int recoveredValue3004 = ((com.spire.presentation.packages.sprwvn)(recoveredValue3003)).size();
                                    if (recoveredValue3004 <= recoveredValue2878) {
                                       com.spire.presentation.packages.sprwvn recoveredValue3005 = ((com.spire.presentation.packages.sprrys)(recoveredValue2964)).spr_u2031_;
                                       int recoveredValue3006 = ((com.spire.presentation.packages.sprwvn)(recoveredValue3005)).size();
                                       if (recoveredValue3006 != 2) {
                                          
                                          break joinrecoveredValue2969;
                                       } else {
                                          com.spire.presentation.packages.sprwvn recoveredValue3008 = ((com.spire.presentation.packages.sprvsaa)(recoveredValue2724)).spr_u244A__u25A4_();
                                          int recoveredValue3009 = ((com.spire.presentation.packages.sprwvn)(recoveredValue3008)).size();
                                          if (recoveredValue3009 <= recoveredValue2878) {
                                             
                                             break joinrecoveredValue2969;
                                          } else {
                                             com.spire.presentation.packages.sprwvn recoveredValue3011 = ((com.spire.presentation.packages.sprrys)(recoveredValue2964)).spr_u2031_;
                                             com.spire.presentation.packages.sprxez recoveredValue3017 = new com.spire.presentation.packages.sprxez((java.lang.String)((((com.spire.presentation.packages.sprawaa)(((com.spire.presentation.packages.sprawaa)((java.lang.Object)((((com.spire.presentation.packages.sprwvn)((((com.spire.presentation.packages.sprvsaa)(recoveredValue2724)).spr_u244A__u25A4_()))).get((int)(recoveredValue2878)))))))).spr_u2547__u232E_())), (short)((short)(3)));
                                             int recoveredValue3018 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue3011), (java.lang.Object)(recoveredValue3017));
                                             
                                             break joinrecoveredValue2969;
                                          }
                                       }
                                    } else {
                                       com.spire.presentation.packages.sprwvn recoveredValue3020 = ((com.spire.presentation.packages.sprrys)(recoveredValue2964)).spr_u2031_;
                                       java.lang.Object recoveredValue3021 = ((com.spire.presentation.packages.sprwvn)(recoveredValue3020)).get((int)(2));
                                       com.spire.presentation.packages.sprxez recoveredValue3022 = (com.spire.presentation.packages.sprxez)((java.lang.Object)(recoveredValue3021));
                                       com.spire.presentation.packages.sprwvn recoveredValue3023 = ((com.spire.presentation.packages.sprvsaa)(recoveredValue2724)).spr_u244A__u25A4_();
                                       java.lang.Object recoveredValue3024 = ((com.spire.presentation.packages.sprwvn)(recoveredValue3023)).get((int)(recoveredValue2878));
                                       com.spire.presentation.packages.sprawaa recoveredValue3025 = (com.spire.presentation.packages.sprawaa)((java.lang.Object)(recoveredValue3024));
                                       java.lang.String recoveredValue3026 = ((com.spire.presentation.packages.sprawaa)(recoveredValue3025)).spr_u2547__u232E_();
                                       ((com.spire.presentation.packages.sprxez)(recoveredValue3022)).spr_u25A2__u2530_((java.lang.String)(recoveredValue3026));
                                       
                                       break joinrecoveredValue2969;
                                    }
                                 }
                              }
                              }
                              int recoveredValue3028 = recoveredValue2878 + (1);
                              recoveredValue3030 = (int)(recoveredValue3028);
                              break joinrecoveredValue2965;
                           }
                           }
                           int recoveredValue3031 = recoveredValue2879 + (1);
                           int recoveredValue3032 = (int)(recoveredValue3030);
                           int recoveredValue3033 = (int)(recoveredValue3031);
                           int recoveredValue3034 = (int)(recoveredValue3031);
                           recoveredValue2878 = recoveredValue3032;
                           recoveredValue2879 = recoveredValue3033;
                           recoveredValue2880 = recoveredValue3034;
                           continue looprecoveredValue2881;
                        }
                     }
                  }
               }
               }
               com.spire.presentation.packages.sprmzba recoveredValue3037 = new com.spire.presentation.packages.sprmzba((com.spire.presentation.packages.sprrbca)(this));
               ((com.spire.presentation.packages.sprrbca)(this)).spr_u233B_ = recoveredValue3037;
               int recoveredValue3038 = 0;
               int recoveredValue3039 = (int)(recoveredValue3038);
               int recoveredValue3040 = (int)(0);
               looprecoveredValue3041: while (true) {
                  com.spire.presentation.packages.sprtxba recoveredValue3042 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
                  com.spire.presentation.packages.sprwvn recoveredValue3043 = ((com.spire.presentation.packages.sprtxba)(recoveredValue3042)).spr_u00AE_;
                  int recoveredValue3044 = ((com.spire.presentation.packages.sprwvn)(recoveredValue3043)).size();
                  if (recoveredValue3040 >= recoveredValue3044) {
                     com.spire.presentation.packages.sprtxba recoveredValue3045 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
                     ((com.spire.presentation.packages.sprtxba)(recoveredValue3045)).spr_u203C_ = null;
                     return;
                  } else {
                     com.spire.presentation.packages.sprtxba recoveredValue3046 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
                     com.spire.presentation.packages.sprwvn recoveredValue3047 = ((com.spire.presentation.packages.sprtxba)(recoveredValue3046)).spr_u00AE_;
                     java.lang.Object recoveredValue3048 = ((com.spire.presentation.packages.sprwvn)(recoveredValue3047)).get((int)(recoveredValue3039));
                     com.spire.presentation.ClickHyperlink recoveredValue3049 = (com.spire.presentation.ClickHyperlink)((java.lang.Object)(recoveredValue3048));
                     com.spire.presentation.packages.sprtxba recoveredValue3050 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u224B_;
                     int recoveredValue3051 = recoveredValue3039 + (1);
                     com.spire.presentation.collections.SlideCollection recoveredValue3052 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u250A__u3181_();
                     ((com.spire.presentation.ClickHyperlink)(recoveredValue3049)).spr_u2513__u2157_((com.spire.presentation.packages.sprtxba)(recoveredValue3050), (com.spire.presentation.collections.SlideCollection)(recoveredValue3052));
                     int recoveredValue3053 = (int)(recoveredValue3051);
                     int recoveredValue3054 = (int)(recoveredValue3051);
                     recoveredValue3039 = recoveredValue3053;
                     recoveredValue3040 = recoveredValue3054;
                     continue looprecoveredValue3041;
                  }
               }
            } else {
               java.lang.Object recoveredValue3055 = ((com.spire.presentation.packages.sprtca)(recoveredValue10)).next();
               java.lang.Class recoveredValue3056 = com.spire.presentation.packages.sprrzaa.class;
               java.lang.Object recoveredValue3057 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue3055), (java.lang.Class)(recoveredValue3056));
               com.spire.presentation.packages.sprrzaa recoveredValue3058 = (com.spire.presentation.packages.sprrzaa)((java.lang.Object)(recoveredValue3057));
               com.spire.presentation.packages.sprrzaa recoveredValue3059 = recoveredValue3058;
               int recoveredValue3078;
               int recoveredValue3079;
               joinrecoveredValue3060: {
         if (recoveredValue3058 == null) {
                  recoveredValue3078 = (int)(recoveredValue17);
         recoveredValue3079 = (int)(recoveredValue19);
                  break joinrecoveredValue3060;
               } else {
                  boolean recoveredValue3062 = ((java.lang.Object)(recoveredValue3059) instanceof com.spire.presentation.packages.sprsaba);
                  if ((recoveredValue3062 ? 1 : 0) == 0) {
                     recoveredValue3078 = (int)(recoveredValue17);
         recoveredValue3079 = (int)(recoveredValue19);
                     break joinrecoveredValue3060;
                  } else {
                     java.lang.String recoveredValue3064 = "PersistentStorage Directory";
                     java.lang.String recoveredValue3065 = ((com.spire.presentation.packages.sprrzaa)(recoveredValue3059)).spr_u2013__u322F__u20E0_();
                     boolean recoveredValue3066 = ((java.lang.String)(recoveredValue3064)).equals((java.lang.Object)(recoveredValue3065));
                     if ((recoveredValue3066 ? 1 : 0) == 0) {
                        java.lang.String recoveredValue3067 = "EncryptedSummary";
                        java.lang.String recoveredValue3068 = ((com.spire.presentation.packages.sprrzaa)(recoveredValue3059)).spr_u2013__u322F__u20E0_();
                        boolean recoveredValue3069 = ((java.lang.String)(recoveredValue3067)).equals((java.lang.Object)(recoveredValue3068));
                        int recoveredValue3074;
                        joinrecoveredValue3070: {
                  if ((recoveredValue3069 ? 1 : 0) == 0) {
                           recoveredValue3074 = (int)(recoveredValue19);
                           break joinrecoveredValue3070;
                        } else {
                           int recoveredValue3072 = 1;
                           recoveredValue3074 = (int)(recoveredValue3072);
                           break joinrecoveredValue3070;
                        }
                        }
                        recoveredValue3078 = (int)(recoveredValue17);
         recoveredValue3079 = (int)(recoveredValue3074);
                        break joinrecoveredValue3060;
                     } else {
                        int recoveredValue3076 = 1;
                        recoveredValue3078 = (int)(recoveredValue3076);
         recoveredValue3079 = (int)(recoveredValue19);
                        break joinrecoveredValue3060;
                     }
                  }
               }
               }
               if (recoveredValue3059 == null) {
                  int recoveredValue3080 = (int)(recoveredValue3078);
                  int recoveredValue3081 = (int)(recoveredValue3079);
                  recoveredValue14 = recoveredValue3080;
                  recoveredValue15 = recoveredValue3081;
                  continue looprecoveredValue16;
               } else {
                  boolean recoveredValue3082 = ((java.lang.Object)(recoveredValue3059) instanceof com.spire.presentation.packages.sprvfba);
                  if ((recoveredValue3082 ? 1 : 0) == 0) {
                     int recoveredValue3083 = (int)(recoveredValue3078);
                     int recoveredValue3084 = (int)(recoveredValue3079);
                     recoveredValue14 = recoveredValue3083;
                     recoveredValue15 = recoveredValue3084;
                     continue looprecoveredValue16;
                  } else {
                     java.lang.String recoveredValue3085 = "PP97_DUALSTORAGE";
                     java.lang.String recoveredValue3086 = ((com.spire.presentation.packages.sprrzaa)(recoveredValue3059)).spr_u2013__u322F__u20E0_();
                     boolean recoveredValue3087 = ((java.lang.String)(recoveredValue3085)).equals((java.lang.Object)(recoveredValue3086));
                     if ((recoveredValue3087 ? 1 : 0) == 0) {
                        int recoveredValue3088 = (int)(recoveredValue3078);
                        int recoveredValue3089 = (int)(recoveredValue3079);
                        recoveredValue14 = recoveredValue3088;
                        recoveredValue15 = recoveredValue3089;
                        continue looprecoveredValue16;
                     } else {
                        int recoveredValue3090 = 1;
                        int recoveredValue3091 = (int)(recoveredValue3078);
                        int recoveredValue3092 = (int)(recoveredValue3090);
                        int recoveredValue3093 = (int)(recoveredValue3079);
                        com.spire.presentation.packages.sprtca recoveredValue3094 = (com.spire.presentation.packages.sprtca)(recoveredValue10);
                        recoveredValue17 = recoveredValue3091;
                        recoveredValue18 = recoveredValue3092;
                        recoveredValue19 = recoveredValue3093;
                        recoveredValue20 = recoveredValue3094;
                        continue looprecoveredValue21;
                     }
                  }
               }
            }
         }
      }
   }


   public WavAudioCollection spr_u322B__u20E1__u2154_/* $VF was: spr㈫⃡⅔ */() {
      return this.spr_u232D_;
   }

   public SaveToHtmlOption spr_u250C__u2154_/* $VF was: spr┌⅔ */() {
      return this.spr_u201C_;
   }

   public ActiveSlide spr_u2551__u2154_/* $VF was: spr║⅔ */(ActiveSlide activeslide) throws Exception {
      sprdpz a = new sprdpz(null, null);
      a.spr_u2020_ = sproqz.spr_u2018_;
      activeslide.spr_u232C__u2153_/* $VF was: spr⌬⅓ */(a);
      activeslide.spr_u203B__u2591_/* $VF was: spr※░ */().spr_u254B__u253A_/* $VF was: spr╋┺ */();
      spryfz ax = new spryfz(
         new StringBuilder()
            .insert(0, sprtkk.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001f\u0004P\u001df\u0006\\\u000eP5"))
            .append(this.spr_u2544__u2591_/* $VF was: spr╄░ */())
            .append(sprfke.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00143W'"))
            .toString()
      );
      ax.spr_u00B6_ = new sprnxy(this.spr_u2595__uFEFF__u2014_);
      sprqkz.spr_u2153__u2591_/* $VF was: spr⅓░ */((ax.spr_u00B6_.spr_u00AE_ = ax).spr_u00B6_, activeslide.spr_u203B__u2591_/* $VF was: spr※░ */());
      activeslide.spr_u203B__u2591_/* $VF was: spr※░ */().spr_u322F__u20E0__u253B_/* $VF was: spr㈯⃠┻ */().spr_u222D__u2590_/* $VF was: spr∭▐ */();
      spr_u2155__u2154_/* $VF was: spr⅕⅔ */(activeslide.spr_u203B__u2591_/* $VF was: spr※░ */());
      spryfz spryfzx = this.spr_u2595__uFEFF__u2014_.spr_u257B__u2591_/* $VF was: spr╻░ */(sprqkz.spr_u2547__u2591_/* $VF was: spr╇░ */(activeslide.spr_u203B__u2591_/* $VF was: spr※░ */().spr_u00AE_.spr_u2018_));
      spralq spralq = new spralq();
      spralq spralqx = new spralq();
      spralq.put(spryfzx, spryfzx);
      String s = sprqkz.spr_u2547__u2591_/* $VF was: spr╇░ */(ax.spr_u2018_);
      spralqx.put(spryfzx.spr_u2018_, s);
      spr_u2020__u2155_/* $VF was: spr†⅕ */(this.spr_u2595__uFEFF__u2014_, activeslide.spr_u203B__u2591_/* $VF was: spr※░ */().spr_u2022_, spr_uFEFF__u2014_, spralq);
      spralq[] aspralq1 = new spralq[1];
      boolean flag = true;
      aspralq1[0] = spralq;
      spralq[] aspralq = aspralq1;
      sprwvn sprwvn = this.spr_u244A__u2155_/* $VF was: spr⑊⅕ */(aspralq);
      Iterator iterator;
      Iterator iterator2 = iterator = (spralq = aspralq[0]).keySet().iterator();

      while (iterator2.hasNext()) {
         spryfz axx;
         if ((axx = (spryfz)iterator.next()).spr_u2020_ != null) {
            iterator2 = iterator;
         } else {
            int axxx;
            if ((axxx = sprraia.spr_u3020__u21C6__uFEFF__u2014_/* $VF was: spr〠⇆﻿— */(axx.spr_u2018_, spr_u21AE_)) < 0 || axx.spr_u2018_.charAt(axxx) == '/') {
               axxx = axx.spr_u2018_.length();
            }

            String axxxx = axx.spr_u2018_.substring(axxx--);
            int l = axxx;

            while (l >= 0 && axx.spr_u2018_.charAt(axxx) >= '0' && axx.spr_u2018_.charAt(axxx) <= '9') {
               l = --axxx;
            }

            String s2 = axx.spr_u2018_.substring(0, 0 + axxx + 1);
            axxx = 1;

            String s3;
            do {
               StringBuilder stringbuilder = new StringBuilder().insert(0, s2).append(axxx).append(axxxx);
               axxx++;
               s3 = stringbuilder.toString();
            } while (this.spr_u2595__uFEFF__u2014_.spr_u2509_.containsKey(s3));

            if (axx.spr_u00B6_ != null) {
               axx.spr_u00B6_.spr_u254B__u253A_/* $VF was: spr╋┺ */();
               sprpdja sprpdja = new sprpdja();
               sprgmga axxxxx = new sprgmga(sprpdja, sprszca.spr_u2517__u2536_/* $VF was: spr┗┶ */());
               axx.spr_u00B6_.spr_u2589__u253A_/* $VF was: spr▉┺ */(axxxxx);
               axxxxx.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
               axx.spr_u2026_ = sprpdja.spr_u2584__u222B_/* $VF was: spr▄∫ */();
            }

            if (axx.spr_u2026_ == null) {
               axx.spr_u2592__u2590_/* $VF was: spr▒▐ */(this.spr_u2595__uFEFF__u2014_.spr_u246B_);
            }

            spryfz spryfzx2 = new spryfz(s3, axx.spr_u2026_);
            spryfz spryfzxxxx = spryfzx2;
            this.spr_u2595__uFEFF__u2014_.spr_u2586__u2591_/* $VF was: spr▆░ */(spryfzx2);
            spryfzxxxx.spr_u201C_ = axx.spr_u201C_;
            if (axx.spr_u00B6_ != null) {
               spreiia spreiia = sprriia.spr_u233E__u2022_/* $VF was: spr⌾• */(axx.spr_u00B6_).spr_u2520__u2242__uFEFF__u2014_/* $VF was: spr┠≂﻿— */(52, null, spr_u2122_, null);
               Object[] aobject = new Object[1];
               boolean flag1 = true;
               aobject[0] = this.spr_u2595__uFEFF__u2014_;
               spryfzx2.spr_u00B6_ = (sprkyq)spreiia.spr_u222F__u2242__uFEFF__u2014_/* $VF was: spr∯≂﻿— */(aobject);
               this.spr_u2595__uFEFF__u2014_.spr_u253D__u2591_/* $VF was: spr┽░ */(spryfzx2.spr_u00B6_, s3, axx.spr_u00B6_.spr_uFEFF__u2014_, axx.spr_u00B6_.spr_u224B_, axx.spr_u00B6_.spr_u201C_, false);
               spryfzx2.spr_u00B6_.spr_u2328__u253B_/* $VF was: spr⌨┻ */(axx.spr_u00B6_.spr_u322F__u20E0__u253B_/* $VF was: spr㈯⃠┻ */());
               spryfzx2.spr_u00B6_.spr_u201C_ = axx.spr_u00B6_.spr_u201C_;
               if (axx.spr_u201D_ instanceof TagCollection) {
                  new TagCollection(spryfzx2.spr_u00B6_);
               }
            }

            spralqx.put(axx.spr_u2018_, s3);
            spralqx.put(sprqkz.spr_u2547__u2591_/* $VF was: spr╇░ */(axx.spr_u2018_), sprqkz.spr_u2547__u2591_/* $VF was: spr╇░ */(s3));
            iterator2 = iterator;
         }
      }

      iterator = spralq.keySet().iterator();

      label82:
      while (true) {
         for (Iterator iterator3 = iterator; iterator3.hasNext(); iterator3 = iterator) {
            spryfz spryfzxx;
            if ((spryfzxx = (spryfz)iterator.next()).spr_u2020_ != null) {
               spryfz spryfzxxx;
               spryfz spryfzxxxx = spryfzxxx = new spryfz((String)spralqx.get(spryfzxx.spr_u2018_));
               spryfzxxx.spr_u2020_ = new sprpcz(spryfzxx.spr_u2020_);
               spryfzxxxx.spr_u201C_ = "application/vnd.openxmlformats-package.relationships+xml";
               spryfzxxx.spr_u2020_.spr_u253A__u2590_/* $VF was: spr┺▐ */(true);
               Iterator iterator1 = spryfzxxxx.spr_u2020_.iterator();

               label74:
               while (true) {
                  for (Iterator iterator4 = iterator1; iterator4.hasNext(); iterator4 = iterator1) {
                     spredz spredz;
                     if ((spredz = (spredz)((sprnyja)iterator1.next()).getValue()).spr_u2586__u258F_/* $VF was: spr▆▏ */() != TriState.TRUE) {
                        String s4;
                        if ((s4 = (String)spralqx.get(spredz.spr_u2504__u21C7_/* $VF was: spr┄⇇ */())) != null) {
                           spredz.spr_u2326__u2542_/* $VF was: spr⌦╂ */(s4);
                        }
                        continue label74;
                     }
                  }

                  this.spr_u2595__uFEFF__u2014_.spr_u2509_.put(spryfzxxx.spr_u2018_, spryfzxxx);
                  int j = sprwvn.size();
                  int k = 0;

                  for (int i1 = k; i1 < j; i1 = ++k) {
                     if (spryfzxx.spr_u2020_ == ((spryfz)sprwvn.get(k)).spr_u00B6_.spr_u322F__u20E0__u253B_/* $VF was: spr㈯⃠┻ */()) {
                        ((spryfz)sprwvn.get(k)).spr_u00B6_.spr_u2328__u253B_/* $VF was: spr⌨┻ */(spryfzxxx.spr_u2020_);
                     }
                  }
                  continue label82;
               }
            }
         }

         ax.spr_u00B6_.spr_u2022_ = this.spr_u2595__uFEFF__u2014_.spr_u257B__u2591_/* $VF was: spr╻░ */(s).spr_u2020_;
         ax.spr_u00B6_.spr_u2515__u253B_/* $VF was: spr┕┻ */();
         ax.spr_u00B6_.spr_u215B__u253A_/* $VF was: spr⅛┺ */();
         this.spr_u2595__uFEFF__u2014_.spr_u2509_.put(ax.spr_u2018_, ax);
         return this.spr_uFE34__u2155_/* $VF was: spr︴⅕ */(activeslide, ax);
      }
   }

   public String spr_u2514__u2155_/* $VF was: spr└⅕ */() {
      return this.spr_u3020_;
   }

   public void spr_u232C__u2155_/* $VF was: spr⌬⅕ */(PresentationPrintDocument presentationprintdocument) {
      if (presentationprintdocument == null) {
         throw new sprkyja(sprtkk.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001aG\u000fF\u000f[\u001eT\u001e\\\u0005[:G\u0003[\u001eq\u0005V\u001fX\u000f[\u001e"));
      }

      presentationprintdocument.print();
   }

   public void spr_u2525__u2154_/* $VF was: spr┥⅔ */(ITextFrameProperties itextframeproperties, float f) {
      int a;
      for (int k = a = 0; k < itextframeproperties.getParagraphs().size(); k = ++a) {
         ParagraphEx ax;
         PortionFormatEx axx = (ax = itextframeproperties.getParagraphs().get(a)).getParagraphProperties().getDefaultTextRangeProperties();
         k = 0;
         axx.setFontHeight(axx.getFontHeight() / f);

         for (int axxx = 0; k < ax.getTextRanges().size(); k = axxx) {
            PortionEx portionex = ax.getTextRanges().get(axxx);
            axxx++;
            portionex.setFontHeight(portionex.getFontHeight() / f);
         }
      }
   }

   public ActiveSlide spr_u2511__u2155_/* $VF was: spr┑⅕ */(ActiveSlide activeslide) throws Exception {
      return this.spr_u2512__u2153_/* $VF was: spr┒⅓ */(activeslide, null);
   }

   public void spr_u2476__u2154_/* $VF was: spr⑶⅔ */(SaveToPptxOption savetopptxoption) {
      this.spr_u2502_ = savetopptxoption;
   }

   public boolean spr_u2540__u2154_/* $VF was: spr╀⅔ */(spreen spreen) throws Exception {
      int i = 0;
      int a = (byte)spreen.spr_u2501__u00A9_/* $VF was: spr━© */();
      spreen.spr_u2509__u2502_/* $VF was: spr┉│ */(-1L, 1);
      if (a != 80) {
         sprcfba ax;
         sprvfba axx;
         if ((axx = (ax = new sprcfba(spreen)).spr_u2510__u322F__u20E0_/* $VF was: spr┐㈯⃠ */())
                  .spr_u21C7__u322F__u20E0_/* $VF was: spr⇇㈯⃠ */(sprfke.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007f%Y9C;N.^\u001b[(Q*]."))
               && axx.spr_u21C7__u322F__u20E0_/* $VF was: spr⇇㈯⃠ */(sprtkk.spr_u2156__u201C_/* $VF was: spr⅖“ */("p\u0004V\u0018L\u001aA\u0003Z\u0004|\u0004S\u0005"))
            || axx.spr_u21C7__u322F__u20E0_/* $VF was: spr⇇㈯⃠ */("EncryptedSummary")) {
            return true;
         }

         if (axx.spr_u21C7__u322F__u20E0_/* $VF was: spr⇇㈯⃠ */(sprfke.spr_u2156__u201C_/* $VF was: spr⅖“ */("y>H9_%Nko8_9"))) {
            sprtxba axxx;
            (axxx = new sprtxba()).spr_u2020_ = sprscz.spr_u3020__u258F_/* $VF was: spr〠▏ */(ax, this);
            sprpdja sprpdja = new sprpdja(
               ((sprsaba)axx.spr_u232E__u2504_/* $VF was: spr⌮┄ */(sprtkk.spr_u2156__u201C_/* $VF was: spr⅖“ */(":Z\u001dP\u0018e\u0005\\\u0004AJq\u0005V\u001fX\u000f[\u001e")))
                  .spr_u2534__u00AE_/* $VF was: spr┴® */()
            );
            sprpdja.spr_u25CF__u2501_/* $VF was: spr●━ */(axxx.spr_u2020_.spr_u2476__u2589_/* $VF was: spr⑶▉ */());
            int axxxx = sprtxaa.spr_u253B__u25A5_/* $VF was: spr┻▥ */(sprpdja);
            int axxxxx = sprtxaa.spr_u253B__u25A5_/* $VF was: spr┻▥ */(sprpdja);
            int axxxxxx;
            byte[] abyte1 = new byte[axxxxxx = sprtxaa.spr_u253E__u2504_/* $VF was: spr┾┄ */(sprpdja)];
            boolean flag1 = true;
            byte[] axxxxxxx = abyte1;
            sprpdja.spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte1, 0, axxxxxx);
            if (((sprsmy)sprupy.spr_u251D__u2590_/* $VF was: spr┝▐ */(this, (short)axxxx, axxxxx, 0, axxxxxx, axxxxxxx)).spr_u2532__u2585_/* $VF was: spr┲▅ */() != 0) {
               i = 1;
            }
         }
      }

      return i != 0;
   }

   public void spr_u2512__u2155_/* $VF was: spr┒⅕ */() {
      if (this.spr_u2109__u2154_/* $VF was: spr℉⅔ */()) {
         this.spr_u2449__uFEFF__u2014_.spr_u322F__u20E0__u253B_/* $VF was: spr㈯⃠┻ */().spr_u2444__u2590_/* $VF was: spr⑄▐ */(sprfke.spr_u2156__u201C_/* $VF was: spr⅖“ */("L)[\u001bH$P.Y?"));
      }
   }

   public void spr_u2532__u2154_/* $VF was: spr┲⅔ */(sprtica sprtica) {
      this.spr_u2512_ = sprtica;
   }

   public static void spr_u2155__u2154_/* $VF was: spr⅕⅔ */(sprkyq sprkyq) {
      switch (spr_uFE3B_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprkyq.spr_u00AE_.spr_u201C_)) {
         case 2:

            spr_u2508__u2155_/* $VF was: spr┈⅕ */(sprkyq.spr_u252F__u253B_/* $VF was: spr┯┻ */(), sprkyq.spr_u2022_, "urn:schemas-microsoft-com:office:office", "relid");
            return;
         default:
            spr_u224B__u2155_/* $VF was: spr≋⅕ */(sprkyq.spr_u252F__u253B_/* $VF was: spr┯┻ */(), sprkyq.spr_u2022_, "http://schemas.openxmlformats.org/officeDocument/2006/relationships");
      }
   }

   public static void spr_u2508__u2155_/* $VF was: spr┈⅕ */(sprqwq sprqwq, sprpcz sprpcz, String s, String s1) {
      Iterator iterator = sprqwq.iterator();

      while (iterator.hasNext()) {
         sprkgr a;
         if ((a = (sprkgr)iterator.next()) instanceof sprqwq) {
            spr_u2508__u2155_/* $VF was: spr┈⅕ */((sprqwq)a, sprpcz, s, s1);
         }
      }

      iterator = sprqwq.spr_u2042_/* $VF was: spr⁂ */().iterator();

      while (iterator.hasNext()) {
         spredz a;
         sprsuga sprsuga;
         if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */((sprsuga = (sprsuga)iterator.next()).spr_u25A0__u250E_/* $VF was: spr■┎ */(), s)
            && sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprsuga.spr_u25A7__u253B_/* $VF was: spr▧┻ */(), s1)
            && sprsuga.spr_u2540_/* $VF was: spr╀ */().length() > 0
            && (a = sprpcz.spr_u251A_/* $VF was: spr┚ */(sprsuga.spr_u2540_/* $VF was: spr╀ */())) != null) {
            a.spr_u2588__u2590_/* $VF was: spr█▐ */(true);
         }
      }
   }

   public void spr_u215C__u2154_/* $VF was: spr⅜⅔ */(String s) {
      spreen spreen = new sprgfja(s, 3, 1, 1);
      this.spr_u2555__u2155_/* $VF was: spr╕⅕ */(spreen, null);
   }

   public TagCollection spr_u2505__u2154_/* $VF was: spr┅⅔ */() {
      return this.spr_u00B6__uFEFF__u2014_.spr_u2026_;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void spr_u251F__u2592_/* $VF was: spr┟▒ */(spreen spreen, spryyz spryyz, sprkrz sprkrz) {
      switch (sprnzba.spr_u201D_[spryyz.ordinal()]) {
         case 1:
         case 2:
         case 3:
         case 4:

            this.spr_u2158__u3028_/* $VF was: spr⅘〨 */();
            sprumy sprumy = new sprumy(this);

            try {
               sprumy.spr_u2512__u250A_/* $VF was: spr┒┊ */(spreen);
               return;
            } catch (Exception exception8) {
               exception8.printStackTrace();
               return;
            }
         case 5:
            this.spr_u2446__u2155_/* $VF was: spr⑆⅕ */(spreen, sprfaca.spr_u201C_, spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprkrz, sprduz.class));
            return;
         case 6:
            this.spr_u2446__u2155_/* $VF was: spr⑆⅕ */(spreen, sprfaca.spr_u00A9_, spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprkrz, sprduz.class));
            return;
         case 7:
            this.spr_u2446__u2155_/* $VF was: spr⑆⅕ */(spreen, sprfaca.spr_u2031_, spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprkrz, sprduz.class));
            return;
         case 8:
            this.spr_u2446__u2155_/* $VF was: spr⑆⅕ */(spreen, sprfaca.spr_u2020_, spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprkrz, sprduz.class));
            return;
         case 9:
            this.spr_u2446__u2155_/* $VF was: spr⑆⅕ */(spreen, sprfaca.spr_u2026_, spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprkrz, sprduz.class));
            return;
         case 10:
            this.spr_u2446__u2155_/* $VF was: spr⑆⅕ */(spreen, sprfaca.spr_u201D_, spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprkrz, sprduz.class));
            return;
         case 11:
            this.spr_u2158__u3028_/* $VF was: spr⅘〨 */();
            sprurz a;
            if ((a = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprkrz, sprurz.class)) == null) {
               a = new sprurz();
            }

            try {
               spriyz.spr_u21C6__u25A1_/* $VF was: spr⇆□ */(this, spreen, a);
               return;
            } catch (Exception exception7) {
               exception7.printStackTrace();
               return;
            }
         case 12:
            this.spr_u2158__u3028_/* $VF was: spr⅘〨 */();
            spryaaa a12;
            if ((a12 = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprkrz, spryaaa.class)) == null) {
               a12 = new spryaaa();
            }

            try {
               spriyz.spr_u251B__u25A0_/* $VF was: spr┛■ */(this, spreen, a12);
               return;
            } catch (Exception exception6) {
               exception6.printStackTrace();
               return;
            }
         case 13:
            this.spr_u2158__u3028_/* $VF was: spr⅘〨 */();
            spryaaa a13;
            if ((a13 = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprkrz, spryaaa.class)) == null) {
               a13 = new spryaaa();
            }

            try {
               spriyz.spr_u25A4__u25A0_/* $VF was: spr▤■ */(this, spreen, a13);
               return;
            } catch (Exception exception5) {
               exception5.printStackTrace();
               return;
            }
         case 14:
            this.spr_u2158__u3028_/* $VF was: spr⅘〨 */();
            sprawz a14;
            if ((a14 = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprkrz, sprawz.class)) == null) {
               a14 = new sprawz();
               new SlideSize();
               a14.spr_u00A9__u25A1_/* $VF was: spr©□ */(
                  new sprlfja(
                     (int)(this.spr_u2539__u2589_/* $VF was: spr┹▉ */().getSize().getWidth() + 0.5), (int)(this.spr_u2539__u2589_/* $VF was: spr┹▉ */().getSize().getHeight() + 0.5)
                  )
               );
            }

            try {
               spriyz.spr_u2526__u25A1_/* $VF was: spr┦□ */(this, spreen, a14);
               return;
            } catch (Exception exception4) {
               exception4.printStackTrace();
               return;
            }
         case 15:
            this.spr_u2158__u3028_/* $VF was: spr⅘〨 */();
            sprawz a15;
            if ((a15 = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprkrz, sprawz.class)) == null) {
               (a15 = new sprawz())
                  .spr_u00A9__u25A1_/* $VF was: spr©□ */(
                     new sprlfja(
                        (int)(this.spr_u2517__u2588_/* $VF was: spr┗█ */().spr_u222B__u00AC_/* $VF was: spr∫¬ */() + 0.5),
                        (int)(this.spr_u2517__u2588_/* $VF was: spr┗█ */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() + 0.5)
                     )
                  );
            }

            try {
               spriyz.spr_u2589__u25A0_/* $VF was: spr▉■ */(this, spreen, a15, true);
               return;
            } catch (Exception exception3) {
               exception3.printStackTrace();
               return;
            }
         case 16:
            this.spr_u2158__u3028_/* $VF was: spr⅘〨 */();

            try {
               sprhdn sprhdn = new sprhdn();
               this.spr_u252B__u2154_/* $VF was: spr┫⅔ */(sprhdn);
               sprhdn.spr_uFE34__u00AC_/* $VF was: spr︴¬ */(spreen);
               return;
            } catch (Exception exception2) {
               exception2.printStackTrace();
               return;
            }
         case 17:
            this.spr_u21A1_ = true;
            this.spr_u2158__u3028_/* $VF was: spr⅘〨 */();

            try {
               if (this.spr_u250C__u2154_/* $VF was: spr┌⅔ */().isPureHtml()) {
                  spriyz.spr_u2555__u25A1_/* $VF was: spr╕□ */(this, spreen, spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprkrz, sprjwz.class));
               } else {
                  spriyz.spr_u244A__u25A1_/* $VF was: spr⑊□ */(this, spreen, spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprkrz, sprjwz.class));
               }
            } catch (Exception exception1) {
               exception1.printStackTrace();
            }

            this.spr_u21A1_ = false;
            return;
         case 18:
            if (this.spr_u250B__uFEFF__u2014_ == null) {
               throw new IllegalArgumentException(
                  sprfke.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "I*L.n$l\"^.U\u0004J?S$TkS8\u001a%O'Vg\u001a;V.[8_kI.NkI*L.n$l\"^.U\u0004J?S$TkX.\\$H.\u001a8[=_\u001fU\rS'_kW.N#U/"
                  )
               );
            } else {
               sprmrz a18;
               if ((a18 = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprkrz, sprmrz.class)) == null) {
                  a18 = new sprmrz();
               }

               a18.spr_u258A__u25A0_/* $VF was: spr▊■ */(this.spr_u250B__uFEFF__u2014_.spr_u250A__u2541_/* $VF was: spr┊╁ */());
               a18.spr_u2519__u25A0_/* $VF was: spr┙■ */(this.spr_u250B__uFEFF__u2014_.spr_u2543__u2541_/* $VF was: spr╃╁ */());

               try {
                  spriyz.spr_u252D__u25A0_/* $VF was: spr┭■ */(this, spreen, a18);
                  return;
               } catch (Exception exception) {
                  exception.printStackTrace();
                  return;
               }
            }
         default:
            try {
               throw new AppException(
                  sprtkk.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "9T\u001cPJA\u0005\u0015\u001e]\u0003FJS\u0005G\u0007T\u001e\u0015\tT\u0004\u0015\u0004Z\u001e\u0015\bPJF\u001fE\u001aZ\u0018A\u000fQD"
                  )
               );
            } catch (AppException appexception) {
               appexception.printStackTrace();
            }
      }
   }

   public void spr_u2581__u2154_/* $VF was: spr▁⅔ */() {
   }

   public PageSlideCount spr_u25A5__u2154_/* $VF was: spr▥⅔ */() {
      return this.spr_u2501_;
   }

   public void spr_u2543__u2154_/* $VF was: spr╃⅔ */(sprudka sprudka) {
      this.spr_u215F_ = sprudka;
   }

   public boolean spr_u2327__u2550_/* $VF was: spr⌧═ */() {
      return this.spr_u2545__u2154_/* $VF was: spr╅⅔ */().spr_u00AC__u2583_/* $VF was: spr¬▃ */().spr_u2327__u2550_/* $VF was: spr⌧═ */();
   }

   public SaveToPptxOption spr_u253E__u2155_/* $VF was: spr┾⅕ */() {
      return this.spr_u2502_;
   }

   public spryfz spr_u2013__u2592_/* $VF was: spr–▒ */(String s, String s1, String s2) {
      return this.spr_u2595__uFEFF__u2014_.spr_u2013__u2592_/* $VF was: spr–▒ */(s, s1, s2);
   }

   public void spr_u252C__u2154_/* $VF was: spr┬⅔ */(NotesSlide notesslide) {
      if (notesslide != null && notesslide.getPresentation().spr_u2547__u2154_/* $VF was: spr╇⅔ */() == this) {
         try {
            if (notesslide.spr_u203B__u2591_/* $VF was: spr※░ */() != null && notesslide.spr_u203B__u2591_/* $VF was: spr※░ */().spr_u00AE_ != null) {
               String s = notesslide.spr_u203B__u2591_/* $VF was: spr※░ */().spr_u00AE_.spr_u2018_;
               this.spr_u2595__uFEFF__u2014_.spr_u2447__u2591_/* $VF was: spr⑇░ */(s);
               this.spr_u2595__uFEFF__u2014_.spr_u2447__u2591_/* $VF was: spr⑇░ */(sprqkz.spr_u2547__u2591_/* $VF was: spr╇░ */(s));
               this.spr_u06E9_.remove(notesslide);
               return;
            }
         } catch (Exception exception) {
            exception.printStackTrace();
         }
      }
   }

   public int spr_u2544__u2591_/* $VF was: spr╄░ */() {
      return this.spr_u2595__uFEFF__u2014_.spr_u2544__u2591_/* $VF was: spr╄░ */();
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void spr_u2159__u2592_/* $VF was: spr⅙▒ */(String s, spryyz spryyz) {
      sprcxba.spr_u201D_ = this.spr_u2042_ = spryyz;
      String a;
      if ((a = sprazia.spr_u2026__u2326__uFEFF__u2014_/* $VF was: spr…⌦﻿— */(sprazia.spr_u233B__u232B__uFEFF__u2014_/* $VF was: spr⌻⌫﻿— */(s))).length() != 0
         && a != null
         && a.length() > 0
         && !sprsyia.spr_u2547__u2516_/* $VF was: spr╇┖ */(a)) {
         sprsyia.spr_u3181__u2326__uFEFF__u2014_/* $VF was: sprㆁ⌦﻿— */(a);
      }

      sprgfja sprgfja = new sprgfja(s, 2, 3);

      try {
         this.spr_u251F__u2592_/* $VF was: spr┟▒ */(sprgfja, spryyz, null);
      } catch (Throwable throwable) {
         sprgfja.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
         throw throwable;
      }

      sprgfja.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public void spr_u2541__u2155_/* $VF was: spr╁⅕ */(sprqkz sprqkz) throws Exception {
      sprtyba a = new sprtyba();
      this.spr_u2595__uFEFF__u2014_ = sprqkz;
      this.spr_u2449__uFEFF__u2014_ = sprqkz.spr_u2026_;
      this.spr_u2527_ = spr_u222C_.spr_u2440__u2516_/* $VF was: spr⑀┖ */(this.spr_u2449__uFEFF__u2014_.spr_u00AE_.spr_u201C_)
         ? sprfaca.spr_u201C__u2154_/* $VF was: spr“⅔ */(spr_u222C_.spr_u251A_/* $VF was: spr┚ */(this.spr_u2449__uFEFF__u2014_.spr_u00AE_.spr_u201C_))
         : sprfaca.spr_u201C_;
      this.spr_u2449__uFEFF__u2014_.spr_u322F__u20E0__u253B_/* $VF was: spr㈯⃠┻ */().spr_u258E__u258F_/* $VF was: spr▎▏ */(spr_u2031_);
      this.spr_u2529_ = this.spr_u2449__uFEFF__u2014_.spr_u2328__u2591_/* $VF was: spr⌨░ */();
      this.spr_u2509_ = new TextStyle(null);
      if (this.spr_u258D__uFEFF__u2014_) {
         this.spr_u2521_ = new sprvnca();
         if (sprqkz.spr_u2247_ == null) {
            spr_u2018__u2155_/* $VF was: spr‘⅕ */(sprqkz);
         }

         this.spr_u2327__u2155_/* $VF was: spr⌧⅕ */().spr_u233A__u2158_/* $VF was: spr⌺⅘ */(sprfke.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000b\u007f"));
         if (sprqkz.spr_u2247_.spr_u00A9_ != null) {
            this.spr_u2327__u2155_/* $VF was: spr⌧⅕ */().setApplication(sprqkz.spr_u2247_.spr_u00A9_.spr_u201D__u253B_/* $VF was: spr”┻ */());
         }

         if (sprqkz.spr_u2247_.spr_u2545__u253B_/* $VF was: spr╅┻ */("AppVersion").spr_u2593__u00AC_/* $VF was: spr▓¬ */() > 0) {
            this.spr_u2327__u2155_/* $VF was: spr⌧⅕ */()
               .spr_u233A__u2158_/* $VF was: spr⌺⅘ */(sprqkz.spr_u2247_.spr_u2545__u253B_/* $VF was: spr╅┻ */("AppVersion").spr_u25A6__uFE3B__uFEFF__u2014_/* $VF was: spr▦︻﻿— */(0).spr_u201D__u253B_/* $VF was: spr”┻ */());
         }

         if (sprqkz.spr_u2247_.spr_u2018_ != null) {
            this.spr_u2327__u2155_/* $VF was: spr⌧⅕ */().setCompany(sprqkz.spr_u2247_.spr_u2018_.spr_u201D__u253B_/* $VF was: spr”┻ */());
         }

         if (sprqkz.spr_u2247_.spr_u2031_ != null) {
            this.spr_u2327__u2155_/* $VF was: spr⌧⅕ */().setManager(sprqkz.spr_u2247_.spr_u2031_.spr_u201D__u253B_/* $VF was: spr”┻ */());
         }

         if (sprqkz.spr_u2247_.spr_u2026_ != null) {
            this.spr_u2327__u2155_/* $VF was: spr⌧⅕ */().setFormat(sprqkz.spr_u2247_.spr_u2026_.spr_u201D__u253B_/* $VF was: spr”┻ */());
         }

         if (sprqkz.spr_u2247_.spr_u00B6_ != null) {
            this.spr_u2327__u2155_/* $VF was: spr⌧⅕ */().setSharedDoc("true".equals(sprqkz.spr_u2247_.spr_u00B6_.spr_u201D__u253B_/* $VF was: spr”┻ */()));
         }

         if (sprqkz.spr_u2247_.spr_u2019_ != null) {
            this.spr_u2327__u2155_/* $VF was: spr⌧⅕ */().setTemplate(sprqkz.spr_u2247_.spr_u2019_.spr_u201D__u253B_/* $VF was: spr”┻ */());
         }

         if (sprqkz.spr_u2247_.spr_u203C_ != null) {
            String ax;
            if ((ax = sprqkz.spr_u2247_.spr_u203C_.spr_u201D__u253B_/* $VF was: spr”┻ */()).indexOf(46) > 0) {
               ax = ax.substring(0, ax.indexOf(46));
            }

            this.spr_u2327__u2155_/* $VF was: spr⌧⅕ */().spr_u2031__u2026_/* $VF was: spr‱… */(sprfoha.spr_u2503__u21C6__uFEFF__u2014_/* $VF was: spr┃⇆﻿— */(Integer.parseInt(ax)));
         }

         if (sprqkz.spr_u2247_.spr_u00AE_ != null) {
            this.spr_u2327__u2155_/* $VF was: spr⌧⅕ */().setHyperlinkBase(sprqkz.spr_u2247_.spr_u00AE_.spr_u201D__u253B_/* $VF was: spr”┻ */());
         }

         if (sprqkz.spr_u251D_ == null) {
            spr_u2529__u2154_/* $VF was: spr┩⅔ */(sprqkz);
         }

         if (sprqkz.spr_u251D_.spr_u2021_ != null) {
            this.spr_u2327__u2155_/* $VF was: spr⌧⅕ */().setTitle(sprqkz.spr_u251D_.spr_u2021_.spr_u201D__u253B_/* $VF was: spr”┻ */());
         }

         if (sprqkz.spr_u251D_.spr_u203C_ != null) {
            this.spr_u2327__u2155_/* $VF was: spr⌧⅕ */().setAuthor(sprqkz.spr_u251D_.spr_u203C_.spr_u201D__u253B_/* $VF was: spr”┻ */());
         }

         if (sprqkz.spr_u251D_.spr_u2122_ != null) {
            this.spr_u2327__u2155_/* $VF was: spr⌧⅕ */().setSubject(sprqkz.spr_u251D_.spr_u2122_.spr_u201D__u253B_/* $VF was: spr”┻ */());
         }

         if (sprqkz.spr_u251D_.spr_uFE3C_ != null) {
            this.spr_u2327__u2155_/* $VF was: spr⌧⅕ */().setKeywords(sprqkz.spr_u251D_.spr_uFE3C_.spr_u201D__u253B_/* $VF was: spr”┻ */());
         }

         if (sprqkz.spr_u251D_.spr_u2030_ != null) {
            this.spr_u2327__u2155_/* $VF was: spr⌧⅕ */().setComments(sprqkz.spr_u251D_.spr_u2030_.spr_u201D__u253B_/* $VF was: spr”┻ */());
         }

         if (sprqkz.spr_u251D_.spr_u2013_ != null) {
            this.spr_u2327__u2155_/* $VF was: spr⌧⅕ */().setCategory(sprqkz.spr_u251D_.spr_u2013_.spr_u201D__u253B_/* $VF was: spr”┻ */());
         }

         if (sprqkz.spr_u251D_.spr_u2020_ != null) {
            this.spr_u2327__u2155_/* $VF was: spr⌧⅕ */().setContentStatus(sprqkz.spr_u251D_.spr_u2020_.spr_u201D__u253B_/* $VF was: spr”┻ */());
         }

         if (sprqkz.spr_u251D_.spr_u2046_ != null) {
            this.spr_u2327__u2155_/* $VF was: spr⌧⅕ */().setContentType(sprqkz.spr_u251D_.spr_u2046_.spr_u201D__u253B_/* $VF was: spr”┻ */());
         }

         if (sprqkz.spr_u251D_.spr_u2023_ != null) {
            this.spr_u2327__u2155_/* $VF was: spr⌧⅕ */().spr_u2540__u2026_/* $VF was: spr╀… */(sprqkz.spr_u251D_.spr_u2544__u2590_/* $VF was: spr╄▐ */());
         }

         if (sprqkz.spr_u251D_.spr_u2026_ != null) {
            this.spr_u2327__u2155_/* $VF was: spr⌧⅕ */().spr_u3028__u2026_/* $VF was: spr〨… */(sprqkz.spr_u251D_.spr_u2546__u2586_/* $VF was: spr╆▆ */());
         }

         if (sprqkz.spr_u251D_.spr_u201C_ != null) {
            this.spr_u2327__u2155_/* $VF was: spr⌧⅕ */().spr_u258E__u2026_/* $VF was: spr▎… */(sprqkz.spr_u251D_.spr_u2594__u2591_/* $VF was: spr▔░ */());
         }

         if (sprqkz.spr_u251D_.spr_u2018_ != null) {
            this.spr_u2327__u2155_/* $VF was: spr⌧⅕ */().setLastSavedBy(sprqkz.spr_u251D_.spr_u2018_.spr_u201D__u253B_/* $VF was: spr”┻ */());
         }

         label400:
         if (sprqkz.spr_u251D_.spr_u00A7_ != null) {
            char[] achar = sprqkz.spr_u251D_.spr_u00A7_.spr_u201D__u253B_/* $VF was: spr”┻ */().toCharArray();
            int i = 1;
            int ax;
            int i5 = ax = 0;

            while (true) {
               if (i5 < achar.length) {
                  if (achar[ax] <= '9' && achar[ax] >= '0') {
                     i5 = ++ax;
                     continue;
                  }

                  byte b0;
                  i5 = b0 = 0;
                  break;
               }

               try {
                  i5 = i;
                  break;
               } catch (sprcqq sprcqq) {
                  break label400;
               }
            }

            try {
               if (i5 != 0) {
                  this.spr_u2327__u2155_/* $VF was: spr⌧⅕ */().setRevisionNumber(Integer.parseInt(sprqkz.spr_u251D_.spr_u00A7_.spr_u201D__u253B_/* $VF was: spr”┻ */()));
               }
            } catch (sprcqq sprcqqx) {
            }
         }
      }

      if (sprqkz.spr_u06E9_ != null) {
         int j1 = sprqkz.spr_u06E9_.spr_u25A5__u251F_/* $VF was: spr▥┟ */().length;

         int k1;
         for (int k3 = k1 = 0; k3 < j1; k3 = ++k1) {
            try {
               sprhfr sprhfr;
               if ((sprhfr = sprqkz.spr_u06E9_.spr_u25A5__u251F_/* $VF was: spr▥┟ */()[k1]).spr_u2042_/* $VF was: spr⁂ */().spr_u00B6__u06E9__uFEFF__u2014_/* $VF was: spr¶۩﻿— */("name") != null) {
                  Object object = sprqkz.spr_u06E9_.spr_u2536__u2591_/* $VF was: spr┶░ */(sprhfr);
                  this.spr_u2327__u2155_/* $VF was: spr⌧⅕ */().set(sprqkz.spr_u06E9_.spr_u251E__u2591_/* $VF was: spr┞░ */(sprhfr), object);
               }
            } catch (sprcqq sprcqq) {
               spraqaa.spr_u232C__u25A4_/* $VF was: spr⌬▤ */(sprcqq);
            } catch (DocumentEditException documenteditexception) {
               documenteditexception.printStackTrace();
            }
         }
      }

      spredz[] aspredz1;
      if ((
            aspredz1 = this.spr_u2449__uFEFF__u2014_
               .spr_u322F__u20E0__u253B_/* $VF was: spr㈯⃠┻ */()
               .spr_u253B__u2590_/* $VF was: spr┻▐ */("http://schemas.openxmlformats.org/officeDocument/2006/relationships/commentAuthors")
         ).length
         > 0) {
         spryfz spryfz = sprqkz.spr_u257B__u2591_/* $VF was: spr╻░ */(aspredz1[0].spr_u2504__u21C7_/* $VF was: spr┄⇇ */());
         this.spr_u244A__uFEFF__u2014_.spr_u2154__u2109_/* $VF was: spr⅔℉ */(spryfz.spr_u00B6_);
      }

      spredz[] aspredz2;
      spryfz spryfz;
      if ((aspredz2 = this.spr_u2449__uFEFF__u2014_.spr_u322F__u20E0__u253B_/* $VF was: spr㈯⃠┻ */().spr_u253B__u2590_/* $VF was: spr┻▐ */("http://schemas.microsoft.com/office/2018/10/relationships/authors")).length
            > 0
         && aspredz2[0] != null
         && (spryfz = sprqkz.spr_u257B__u2591_/* $VF was: spr╻░ */(aspredz2[0].spr_u2504__u21C7_/* $VF was: spr┄⇇ */())) != null) {
         this.spr_u251B_.spr_u2154__u2109_/* $VF was: spr⅔℉ */(spryfz.spr_u00B6_);
      }

      if ((aspredz1 = this.spr_u2595__uFEFF__u2014_.spr_u00AC_.spr_u253B__u2590_/* $VF was: spr┻▐ */("http://schemas.openxmlformats.org/package/2006/relationships/digital-signature/origin")).length
         > 0) {
         this.spr_u2514_ = true;
         spryfz spryfzx = sprqkz.spr_u257B__u2591_/* $VF was: spr╻░ */(aspredz1[0].spr_u2504__u21C7_/* $VF was: spr┄⇇ */());
         this.spr_u2512_ = new sprbrca(spryfzx.spr_u2031_.spr_u232E_);
      }

      sprqkz sprqkzx;
      if ((
            aspredz2 = this.spr_u2449__uFEFF__u2014_
               .spr_u322F__u20E0__u253B_/* $VF was: spr㈯⃠┻ */()
               .spr_u253B__u2590_/* $VF was: spr┻▐ */("http://schemas.openxmlformats.org/officeDocument/2006/relationships/presProps")
         ).length
         > 0) {
         sprqkzx = sprqkz;
         spryfz = sprqkz.spr_u257B__u2591_/* $VF was: spr╻░ */(aspredz2[0].spr_u2504__u21C7_/* $VF was: spr┄⇇ */());
         sprlnga sprlnga = com.spire.presentation.packages.sprlnga.spr_u2013__u2031__uFEFF__u2014_/* $VF was: spr–‱﻿— */(new sprihja(spryfz.spr_u00B6_.spr_u2449__u253B_/* $VF was: spr⑉┻ */()));
         sprlnga.spr_u250D__u2030__uFEFF__u2014_/* $VF was: spr┍‰﻿— */();
         this.spr_u2242_ = new sprwsx(sprlnga);
      } else {
         this.spr_u2242_ = new sprwsx();
         sprqkzx = sprqkz;
      }

      Iterator iterator = sprqkzx.spr_u2509_.values().iterator();

      label380:
      while (true) {
         for (Iterator iterator5 = iterator; iterator5.hasNext(); iterator5 = iterator) {
            if ((spryfz = (spryfz)iterator.next()).spr_u2020_ != null) {
               spredz[] aspredz = spryfz.spr_u2020_.spr_u253B__u2590_/* $VF was: spr┻▐ */("image");
               int k = aspredz.length;

               int ax;
               for (int l3 = ax = 0; l3 < k; l3 = ++ax) {
                  spredz spredz = aspredz[ax];
                  spryfz axx;
                  if (!this.spr_u258A__uFEFF__u2014_.spr_u2440__u2516_/* $VF was: spr⑀┖ */(spredz.spr_u2504__u21C7_/* $VF was: spr┄⇇ */())
                     && spredz.spr_u2586__u258F_/* $VF was: spr▆▏ */() != TriState.TRUE
                     && (axx = sprqkz.spr_u257B__u2591_/* $VF was: spr╻░ */(spredz.spr_u2504__u21C7_/* $VF was: spr┄⇇ */())) != null) {
                     this.spr_u258A__uFEFF__u2014_.spr_uFEFF__u2014__u3020_/* $VF was: spr﻿—〠 */(new sprrar(axx, sprqkz));
                  }
               }
               continue label380;
            }
         }

         Iterator iterator1 = sprqkz.spr_u2509_.values().iterator();

         while (iterator1.hasNext()) {
            if ((spryfz = (spryfz)iterator1.next()).spr_u201C_.startsWith(sprtkk.spr_u2156__u201C_/* $VF was: spr⅖“ */("T\u001fQ\u0003ZE"))) {
               this.spr_u232D_.spr_u2504__u2153_/* $VF was: spr┄⅓ */(spryfz.spr_u2018_);
            }
         }

         Iterator iterator2 = sprqkz.spr_u2509_.values().iterator();

         while (iterator2.hasNext()) {
            if ((spryfz = (spryfz)iterator2.next()).spr_u201C_.startsWith(sprfke.spr_u2156__u201C_/* $VF was: spr⅖“ */("L\"^.Ud"))) {
               this.spr_u251A_.spr_u25D1__u2109_/* $VF was: spr◑℉ */(spryfz.spr_u2018_);
            }
         }

         int j5 = (
            aspredz2 = this.spr_u2449__uFEFF__u2014_
               .spr_u322F__u20E0__u253B_/* $VF was: spr㈯⃠┻ */()
               .spr_u253B__u2590_/* $VF was: spr┻▐ */("http://schemas.openxmlformats.org/officeDocument/2006/relationships/tableStyles")
         ).length;
         sprmzba sprmzba = new sprmzba(this);
         if (j5 > 0) {
            sprmzba = new sprmzba(this, sprqkz.spr_u257B__u2591_/* $VF was: spr╻░ */(aspredz2[0].spr_u2504__u21C7_/* $VF was: spr┄⇇ */()).spr_u00B6_);
         } else {
            sprmzba = new sprmzba(this);
         }

         label352: {
            this.spr_u233B_ = sprmzba;
            spredz[] aspredz3;
            if ((
                  aspredz3 = this.spr_u2449__uFEFF__u2014_
                     .spr_u322F__u20E0__u253B_/* $VF was: spr㈯⃠┻ */()
                     .spr_u253B__u2590_/* $VF was: spr┻▐ */("http://schemas.openxmlformats.org/officeDocument/2006/relationships/theme")
               ).length
               > 0) {
               spryfz spryfzx;
               if ((spryfzx = sprqkz.spr_u257B__u2591_/* $VF was: spr╻░ */(aspredz3[0].spr_u2504__u21C7_/* $VF was: spr┄⇇ */())).spr_u201D_ == null) {
                  this.spr_u251F_ = new MasterTheme(this, spryfzx.spr_u00B6_);
                  sprqkzx = sprqkz;
                  spryfzx.spr_u201D_ = this.spr_u251F_;
                  break label352;
               }

               this.spr_u251F_ = (MasterTheme)spryfzx.spr_u201D_;
            }

            sprqkzx = sprqkz;
         }

         Iterator iterator3;
         for (Iterator iterator6 = iterator3 = sprqkzx.spr_u2522_.iterator(); iterator6.hasNext(); iterator6 = iterator3) {
            sprkyq sprkyq = (sprkyq)iterator3.next();
            new TagCollection(sprkyq);
         }

         for (Iterator iterator7 = iterator3 = sprqkz.spr_u2519_.iterator(); iterator7.hasNext(); iterator7 = iterator3) {
            sprnxy sprnxy = (sprnxy)iterator3.next();
            new sprwmca(this, sprnxy.spr_u2536__u258F_/* $VF was: spr┶▏ */(), a);
         }

         Iterator iterator8 = iterator3 = sprqkz.spr_u222F_.iterator();

         while (iterator8.hasNext()) {
            sprnxy sprnxyxx = (sprnxy)iterator3.next();
            iterator8 = iterator3;
            this.spr_u2522_.spr_u3020__u2109_/* $VF was: spr〠℉ */(new sprzlca(this, sprnxyxx.spr_u2578__u258F_/* $VF was: spr╸▏ */(), a));
         }

         for (Iterator iterator9 = iterator3 = sprqkz.spr_u224B_.iterator(); iterator9.hasNext(); iterator9 = iterator3) {
            sprnxy sprnxy = (sprnxy)iterator3.next();
            new sprmica(this, sprnxy.spr_u2536__u258F_/* $VF was: spr┶▏ */(), a);
         }

         for (Iterator iterator10 = iterator3 = sprqkz.spr_u203C_.iterator(); iterator10.hasNext(); iterator10 = iterator3) {
            sprnxy sprnxy = (sprnxy)iterator3.next();
            new sprfkca(this, sprnxy.spr_u2536__u258F_/* $VF was: spr┶▏ */(), a);
         }

         Iterator iterator11 = iterator3 = sprqkz.spr_u222E_.iterator();

         while (iterator11.hasNext()) {
            sprnxy sprnxyxxxxx = (sprnxy)iterator3.next();
            iterator11 = iterator3;
            sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u06E9_, new NotesSlide(this, sprnxyxxxxx.spr_u2155__u258F_/* $VF was: spr⅕▏ */(), a));
         }

         this.spr_u00A9_ = new TextStyle(null);
         this.spr_u00A9_.spr_u2587__u2539_/* $VF was: spr▇┹ */(this.spr_u2529_, "defaultTextStyle", this.spr_u2529_.spr_u25A0__u250E_/* $VF was: spr■┎ */());

         for (Iterator iterator12 = iterator3 = sprqkz.spr_u201C_.iterator(); iterator12.hasNext(); iterator12 = iterator3) {
            sprnxy sprnxy = (sprnxy)iterator3.next();
            new sprnwba(this, sprnxy.spr_u2019__u2590_/* $VF was: spr’▐ */(), a);
         }

         String s2 = this.spr_u2529_.spr_u25A0__u250E_/* $VF was: spr■┎ */();
         String s3 = "http://schemas.openxmlformats.org/officeDocument/2006/relationships";
         sprhfr sprhfrx;
         if ((sprhfrx = this.spr_u2529_.spr_u2120__u253A_/* $VF was: spr℠┺ */("sldMasterIdLst", s2)) != null) {
            sprhfr[] asprhfr = sprhfrx.spr_u2122__u253C_/* $VF was: spr™┼ */("sldMasterId", s2);
            int l1 = asprhfr.length;

            int ax;
            for (int i4 = ax = 0; i4 < l1; i4 = ax) {
               sprhfr axx;
               String s1 = (axx = asprhfr[ax]).spr_u258B__u253B_/* $VF was: spr▋┻ */("id", s3);
               sprwmca axxx = (sprwmca)this.spr_u2595__uFEFF__u2014_
                  .spr_u257B__u2591_/* $VF was: spr╻░ */(this.spr_u2449__uFEFF__u2014_.spr_u322F__u20E0__u253B_/* $VF was: spr㈯⃠┻ */().spr_u251A_/* $VF was: spr┚ */(s1).spr_u2504__u21C7_/* $VF was: spr┄⇇ */())
                  .spr_u201D_;
               axxx.spr_uFE34__u2154_/* $VF was: spr︴⅔ */(axx.spr_u252D__u253B_/* $VF was: spr┭┻ */("id", "", 0L));
               this.spr_u2243_.spr_u25A2__u2109_/* $VF was: spr▢℉ */(axxx);
               if ((this.spr_u2519_ & 4294967295L) < (axxx.getSlideID() & 4294967295L)) {
                  this.spr_u2519_ = axxx.getSlideID();
               }

               ax++;
               axxx.spr_u2159__u2153_/* $VF was: spr⅙⅓ */().spr_u2504__u2538_/* $VF was: spr┄┸ */(axx);
            }
         }

         if ((sprhfrx = this.spr_u2529_.spr_u2120__u253A_/* $VF was: spr℠┺ */("notesMasterIdLst", s2)) != null) {
            sprhfr[] asprhfr1 = sprhfrx.spr_u2122__u253C_/* $VF was: spr™┼ */("notesMasterId", s2);
            int i2 = asprhfr1.length;

            int l2;
            for (int j4 = l2 = 0; j4 < i2; j4 = l2) {
               sprhfr sprhfrx2;
               String s4 = (sprhfrx2 = asprhfr1[l2]).spr_u258B__u253B_/* $VF was: spr▋┻ */("id", s3);
               sprmica sprmica = (sprmica)this.spr_u2595__uFEFF__u2014_
                  .spr_u257B__u2591_/* $VF was: spr╻░ */(this.spr_u2449__uFEFF__u2014_.spr_u322F__u20E0__u253B_/* $VF was: spr㈯⃠┻ */().spr_u251A_/* $VF was: spr┚ */(s4).spr_u2504__u21C7_/* $VF was: spr┄⇇ */())
                  .spr_u201D_;
               sprmica sprmicax = this.spr_u2447_ = sprmica;
               l2++;
               sprmicax.spr_u2159__u2153_/* $VF was: spr⅙⅓ */().spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfrx2);
            }
         }

         if ((sprhfrx = this.spr_u2529_.spr_u2120__u253A_/* $VF was: spr℠┺ */("handoutMasterIdLst", s2)) != null) {
            sprhfr[] asprhfr2 = sprhfrx.spr_u2122__u253C_/* $VF was: spr™┼ */("handoutMasterId", s2);
            int j2 = asprhfr2.length;

            int i3;
            for (int k4 = i3 = 0; k4 < j2; k4 = i3) {
               sprhfr sprhfrx3;
               String s5 = (sprhfrx3 = asprhfr2[i3]).spr_u258B__u253B_/* $VF was: spr▋┻ */("id", s3);
               sprfkca sprfkca = (sprfkca)this.spr_u2595__uFEFF__u2014_
                  .spr_u257B__u2591_/* $VF was: spr╻░ */(this.spr_u2449__uFEFF__u2014_.spr_u322F__u20E0__u253B_/* $VF was: spr㈯⃠┻ */().spr_u251A_/* $VF was: spr┚ */(s5).spr_u2504__u21C7_/* $VF was: spr┄⇇ */())
                  .spr_u201D_;
               sprfkca.spr_uFE34__u2154_/* $VF was: spr︴⅔ */(sprhfrx3.spr_u252D__u253B_/* $VF was: spr┭┻ */("id", "", 0L));
               this.spr_u2021_ = sprfkca;
               if ((this.spr_u2519_ & 4294967295L) < (sprfkca.getSlideID() & 4294967295L)) {
                  this.spr_u2519_ = sprfkca.getSlideID();
               }

               i3++;
               sprfkca.spr_u2159__u2153_/* $VF was: spr⅙⅓ */().spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfrx3);
            }
         }

         if ((sprhfrx = this.spr_u2529_.spr_u2120__u253A_/* $VF was: spr℠┺ */("sldIdLst", s2)) != null) {
            sprhfr[] asprhfr3 = sprhfrx.spr_u2122__u253C_/* $VF was: spr™┼ */("sldId", s2);
            int k2 = asprhfr3.length;

            int j3;
            for (int l4 = j3 = 0; l4 < k2; l4 = ++j3) {
               sprhfr sprhfrx4;
               String s6 = (sprhfrx4 = asprhfr3[j3]).spr_u258B__u253B_/* $VF was: spr▋┻ */("id", s3);
               sprnwba sprnwba;
               if ((
                     sprnwba = (sprnwba)this.spr_u2595__uFEFF__u2014_
                        .spr_u257B__u2591_/* $VF was: spr╻░ */(this.spr_u2449__uFEFF__u2014_.spr_u322F__u20E0__u253B_/* $VF was: spr㈯⃠┻ */().spr_u251A_/* $VF was: spr┚ */(s6).spr_u2504__u21C7_/* $VF was: spr┄⇇ */())
                        .spr_u201D_
                  )
                  != null) {
                  sprnwba.spr_uFE34__u2154_/* $VF was: spr︴⅔ */(sprhfrx4.spr_u252D__u253B_/* $VF was: spr┭┻ */("id", "", 0L));
                  this.spr_u00B6_.spr_u2505__u3004_/* $VF was: spr┅〄 */(sprnwba);
                  if ((this.spr_u2515_ & 4294967295L) < (sprnwba.getSlideID() & 4294967295L)) {
                     this.spr_u2515_ = sprnwba.getSlideID();
                  }

                  sprnwba.spr_u2159__u2153_/* $VF was: spr⅙⅓ */().spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfrx);
               }
            }
         }

         this.spr_u2505_.spr_u2504__u2538_/* $VF was: spr┄┸ */(this.spr_u2529_);
         sprhfrx = this.spr_u2529_.spr_u2120__u253A_/* $VF was: spr℠┺ */("notesSz", s2);
         this.spr_u222F__uFEFF__u2014_ = new sprphja(
            (float)sprhfrx.spr_u2023__u253B_/* $VF was: spr‣┻ */("cx", "", Double.NaN), (float)sprhfrx.spr_u2023__u253B_/* $VF was: spr‣┻ */("cy", "", Double.NaN)
         );
         this.spr_u2504_.spr_u2587__u2539_/* $VF was: spr▇┹ */(this.spr_u2529_, "smartTags", s2);
         this.spr_u224C_.spr_u2587__u2539_/* $VF was: spr▇┹ */(this.spr_u2529_, "embeddedFontLst", s2);
         if ((sprhfrx = this.spr_u2529_.spr_u2120__u253A_/* $VF was: spr℠┺ */("embeddedFontLst", s2)) != null) {
            this.spr_u2507__u2154_/* $VF was: spr┇⅔ */(sprhfrx);
         }

         this.spr_u203C_.spr_u2587__u2539_/* $VF was: spr▇┹ */(this.spr_u2529_, "custShowLst", s2);
         this.spr_u2327_.spr_u2587__u2539_/* $VF was: spr▇┹ */(this.spr_u2529_, "photoAlbum", s2);
         this.spr_u00B6__uFEFF__u2014_.spr_u2504__u2538_/* $VF was: spr┄┸ */(this.spr_u2529_);
         this.spr_u2023_.spr_u2587__u2539_/* $VF was: spr▇┹ */(this.spr_u2529_, "kinsoku", s2);
         this.spr_u2509_.spr_u2587__u2539_/* $VF was: spr▇┹ */(this.spr_u2529_, "defaultTextStyle", s2);
         this.spr_u2506_.spr_u2587__u2539_/* $VF was: spr▇┹ */(this.spr_u2529_, "modifyVerifier", s2);
         this.spr_u2242__uFEFF__u2014_.spr_u2504__u2538_/* $VF was: spr┄┸ */(this.spr_u2529_);
         this.spr_u2507_.spr_u2153__u2153_/* $VF was: spr⅓⅓ */(this.spr_u2242__uFEFF__u2014_);
         this.spr_u2503_ = this.spr_u2529_.spr_u2511__u253B_/* $VF was: spr┑┻ */("serverZoom", "", 50.0F) / 100.0F;
         this.spr_u2526_ = this.spr_u2529_.spr_u251F__u253B_/* $VF was: spr┟┻ */("firstSlideNum", "", 1);
         this.spr_u00AE_ = this.spr_u2529_.spr_u00AE__u253C_/* $VF was: spr®┼ */("showSpecialPlsOnTitleSld", "", true);
         this.spr_u250D_ = this.spr_u2529_.spr_u00AE__u253C_/* $VF was: spr®┼ */("rtl", "", false);
         this.spr_u250C_ = this.spr_u2529_.spr_u00AE__u253C_/* $VF was: spr®┼ */("removePersonalInfoOnSave", "", false);
         this.spr_u2528_ = this.spr_u2529_.spr_u00AE__u253C_/* $VF was: spr®┼ */("compatMode", "", false);
         this.spr_u2508_ = this.spr_u2529_.spr_u00AE__u253C_/* $VF was: spr®┼ */("strictFirstAndLastChars", "", true);
         this.spr_u21C7_ = this.spr_u2529_.spr_u00AE__u253C_/* $VF was: spr®┼ */("embedTrueTypeFonts", "", false);
         this.spr_u233E_ = this.spr_u2529_.spr_u00AE__u253C_/* $VF was: spr®┼ */("saveSubsetFonts", "", false);
         this.spr_u233A_ = this.spr_u2529_.spr_u00AE__u253C_/* $VF was: spr®┼ */("autoCompressPictures", "", true);
         this.spr_u2476_ = this.spr_u2529_.spr_u251F__u253B_/* $VF was: spr┟┻ */("bookmarkIdSeed", "", 1);
         Iterator iterator4;
         Iterator iterator13 = iterator4 = this.spr_u2243_.iterator();

         while (iterator13.hasNext()) {
            ActiveSlide activeslide = (ActiveSlide)iterator4.next();
            iterator13 = iterator4;
            activeslide.spr_u2502__u2153_/* $VF was: spr│⅓ */(a);
         }

         Iterator iterator14 = iterator4 = this.spr_u2522_.iterator();

         while (iterator14.hasNext()) {
            ActiveSlide activeslide1 = (ActiveSlide)iterator4.next();
            iterator14 = iterator4;
            activeslide1.spr_u2502__u2153_/* $VF was: spr│⅓ */(a);
         }

         if (this.spr_u2447_ != null) {
            this.spr_u2447_.spr_u2502__u2153_/* $VF was: spr│⅓ */(a);
         }

         if (this.spr_u2021_ != null) {
            this.spr_u2021_.spr_u2502__u2153_/* $VF was: spr│⅓ */(a);
         }

         Iterator iterator15 = iterator4 = this.spr_u06E9_.iterator();

         while (iterator15.hasNext()) {
            ActiveSlide activeslide2 = (ActiveSlide)iterator4.next();
            iterator15 = iterator4;
            activeslide2.spr_u2502__u2153_/* $VF was: spr│⅓ */(a);
         }

         Iterator iterator16 = iterator4 = this.spr_u00B6_.iterator();

         while (iterator16.hasNext()) {
            ActiveSlide activeslide3 = (ActiveSlide)iterator4.next();
            iterator16 = iterator4;
            activeslide3.spr_u2502__u2153_/* $VF was: spr│⅓ */(a);
         }

         Iterator iterator17 = iterator4 = this.spr_u244A__uFEFF__u2014_.iterator();

         while (iterator17.hasNext()) {
            sprjkca sprjkca = (sprjkca)iterator4.next();
            iterator17 = iterator4;
            sprjkca.getCommentsList().spr_u2476__u3020_/* $VF was: spr⑶〠 */();
         }

         this.spr_u2519_++;
         this.spr_u2515_++;
         return;
      }
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void spr_u252B__u2154_/* $VF was: spr┫⅔ */(sprhdn sprhdn) throws Exception {
      spreen spreen = new sprpdja(sprcxba.spr_u2590__u3028_/* $VF was: spr▐〨 */(sprtkk.spr_u2156__u201C_/* $VF was: spr⅖“ */("A\u000fX\u001aY\u000bA\u000f\u001b\u0005Q\u001a")));
      sprcjz a;
      sprcjz sprcjzx = a = new sprcjz(spreen);
      sprcjzx.spr_u224B_.spr_u2545__u2593_/* $VF was: spr╅▓ */(sprxfz.spr_u203C_, sprfke.spr_u2156__u201C_/* $VF was: spr⅖“ */("i;S9_ej9_8_%N*N\"U%"));
      sprcjzx.spr_u224B_.spr_u2545__u2593_/* $VF was: spr╅▓ */(sprxfz.spr_u2026_, this.spr_u2327__u2155_/* $VF was: spr⌧⅕ */().spr_u322B__u20E1__u2026_/* $VF was: spr㈫⃡… */());
      sprcjzx.spr_u224B_.spr_u2545__u2593_/* $VF was: spr╅▓ */(sprxfz.spr_u201D_, this.spr_u2327__u2155_/* $VF was: spr⌧⅕ */().getAuthor());
      sprcjzx.spr_u224B_.spr_u2545__u2593_/* $VF was: spr╅▓ */(sprxfz.spr_u2046_, this.spr_u2327__u2155_/* $VF was: spr⌧⅕ */().getComments());
      sprcjzx.spr_u224B_.spr_u2545__u2593_/* $VF was: spr╅▓ */(sprxfz.spr_u00A9_, this.spr_u2327__u2155_/* $VF was: spr⌧⅕ */().getKeywords());
      sprcjzx.spr_u224B_.spr_u2545__u2593_/* $VF was: spr╅▓ */(sprxfz.spr_u203B_, this.spr_u2327__u2155_/* $VF was: spr⌧⅕ */().getLastSavedBy());
      sprcjzx.spr_u224B_.spr_u2545__u2593_/* $VF was: spr╅▓ */(sprxfz.spr_u2021_, this.spr_u2327__u2155_/* $VF was: spr⌧⅕ */().spr_u222C__u2026_/* $VF was: spr∬… */());
      sprcjzx.spr_u224B_.spr_u2545__u2593_/* $VF was: spr╅▓ */(sprxfz.spr_u2020_, this.spr_u2327__u2155_/* $VF was: spr⌧⅕ */().spr_u215D__u2026_/* $VF was: spr⅝… */());
      sprcjzx.spr_u224B_.spr_u2545__u2593_/* $VF was: spr╅▓ */(sprxfz.spr_u00B6_, this.spr_u2327__u2155_/* $VF was: spr⌧⅕ */().getRevisionNumber());
      sprcjzx.spr_u224B_.spr_u2545__u2593_/* $VF was: spr╅▓ */(sprxfz.spr_u2018_, this.spr_u2327__u2155_/* $VF was: spr⌧⅕ */().getSubject());
      sprcjzx.spr_u224B_.spr_u2545__u2593_/* $VF was: spr╅▓ */(sprxfz.spr_u2031_, this.spr_u2327__u2155_/* $VF was: spr⌧⅕ */().getTitle());
      sprcjzx.spr_u224B_.spr_u2545__u2593_/* $VF was: spr╅▓ */(sprxfz.spr_u201C_, this.spr_u2327__u2155_/* $VF was: spr⌧⅕ */().spr_u2155__u00B6_/* $VF was: spr⅕¶ */());
      sprcjzx.spr_u203C_
         .spr_u251C__u2593_/* $VF was: spr├▓ */(
            this.spr_u2539__u2589_/* $VF was: spr┹▉ */().spr_u2020__u2153_/* $VF was: spr†⅓ */().spr_u222B__u00AC_/* $VF was: spr∫¬ */(),
            this.spr_u2539__u2589_/* $VF was: spr┹▉ */().spr_u2020__u2153_/* $VF was: spr†⅓ */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(),
            this.spr_u2539__u2589_/* $VF was: spr┹▉ */().getOrientation() == SlideOrienation.LANDSCAPE ? 0 : 1
         );
      Iterator ax;
      Iterator iterator2 = ax = this.spr_u2511__u322E__u20DE_/* $VF was: spr┑㈮⃞ */().iterator();

      while (iterator2.hasNext()) {
         sprwmca axx = (sprwmca)ax.next();
         iterator2 = ax;
         axx.spr_u2550__u2153_/* $VF was: spr═⅓ */(a);
      }

      Iterator iterator3 = ax = this.spr_u250A__u3181_/* $VF was: spr┊ㆁ */().iterator();

      while (iterator3.hasNext()) {
         sprnwba sprnwba = (sprnwba)ax.next();
         iterator3 = ax;
         sprnwba.spr_u2550__u2153_/* $VF was: spr═⅓ */(a);
      }

      a.spr_u2554__u2594_/* $VF was: spr╔▔ */();
      sprwvn sprwvn = new sprwvn(a.spr_u2023_.size());
      byte[] abyte2 = new byte[65536];
      boolean flag3 = true;
      Iterator iterator1 = a.spr_u2023_.spr_u2551__u00AC_/* $VF was: spr║¬ */().iterator();

      while (iterator1.hasNext()) {
         sprvgz axx;
         String axxx;
         if ((axxx = (axx = (sprvgz)iterator1.next()).spr_u203C_) != null) {
            sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, new sprnyja(axxx, axx));
         }
      }

      iterator1 = sprwvn.iterator();

      while (iterator1.hasNext()) {
         sprnyja sprnyja;
         String s1 = (String)(sprnyja = (sprnyja)iterator1.next()).getKey();
         sprvgz axx;
         if ((axx = (sprvgz)sprnyja.getValue()).spr_u201C_ != null) {
            axx.spr_u201C_.spr_u254B__u253A_/* $VF was: spr╋┺ */();
            sprpdja sprpdja = new sprpdja();

            try {
               sprgmga sprgmgax = new sprgmga(sprpdja, sprszca.spr_u2517__u2536_/* $VF was: spr┗┶ */());
               sprgmgax.spr_u2242__u2022__uFEFF__u2014_/* $VF was: spr≂•﻿— */(0);
               axx.spr_u201C_.spr_u2589__u253A_/* $VF was: spr▉┺ */(sprgmgax);
               sprgmgax.spr_u222D__u00AE_/* $VF was: spr∭® */();
               sprhdn.spr_u253B__u2503_/* $VF was: spr┻┃ */(s1, null, sprpdja.spr_u2584__u222B_/* $VF was: spr▄∫ */());
            } finally {
               if (sprpdja != null) {
                  sprpdja.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
               }
            }
         } else if (axx.spr_u203C_.indexOf("manifest") > -1) {
            sprpdja sprpdja = new sprpdja();

            try {
               sprgmga sprgmga = new sprgmga(sprpdja, sprszca.spr_u2517__u2536_/* $VF was: spr┗┶ */());
               sprgmga.spr_u2242__u2022__uFEFF__u2014_/* $VF was: spr≂•﻿— */(1);
               a.spr_uFE3C_.spr_u2589__u253A_/* $VF was: spr▉┺ */(sprgmga);
               sprgmga.spr_u222D__u00AE_/* $VF was: spr∭® */();
               sprhdn.spr_u253B__u2503_/* $VF was: spr┻┃ */(s1, null, sprpdja.spr_u2584__u222B_/* $VF was: spr▄∫ */());
            } finally {
               if (sprpdja != null) {
                  sprpdja.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
               }
            }
         } else if (axx.spr_u2031_ != null) {
            sprhdn.spr_u253B__u2503_/* $VF was: spr┻┃ */(s1, null, axx.spr_u2031_);
         } else if (axx.spr_u2026_ != null) {
            spreen spreenx = axx.spr_u2026_.spr_u2527__u2505_/* $VF was: spr┧┅ */();
            boolean flag = false /* VF: Semaphore variable */;

            label458: {
               try {
                  flag = true;
                  sprpdja axxx = new sprpdja();
                  boolean flag1 = false /* VF: Semaphore variable */;

                  try {
                     flag1 = true;
                     byte[] abyte1 = new byte[4096];
                     boolean flag2 = true;
                     byte[] axxxx = abyte1;
                     spreen spreenxx = spreenx;

                     int i;
                     while ((i = spreenxx.spr_u2586__u00AC_/* $VF was: spr▆¬ */(axxxx, 0, axxxx.length)) > 0) {
                        spreenxx = spreenx;
                        axxx.spr_u215F__u00A9_/* $VF was: spr⅟© */(axxxx, 0, i);
                     }

                     sprhdn.spr_u253B__u2503_/* $VF was: spr┻┃ */(s1, null, axxx.spr_u2584__u222B_/* $VF was: spr▄∫ */());
                     flag1 = false;
                  } finally {
                     if (flag1) {
                        if (axxx != null) {
                           axxx.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
                        }
                     }
                  }

                  if (axxx != null) {
                     spreenx = spreenx;
                     axxx.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
                     flag = false;
                     break label458;
                  }

                  flag = false;
               } finally {
                  if (flag) {
                     if (spreenx != null) {
                        spreenx.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
                     }
                  }
               }

               spreenx = spreenx;
            }

            if (spreenx != null) {
               spreenx.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
            }
         }
      }
   }

   public void spr_u00AE__u2593_/* $VF was: spr®▓ */(String s) {
      String s1 = ".";
      sprrbca sprrbca;
      if (s.startsWith(s1)) {
         sprrbca = this;
         this.spr_u2446_ = s;
      } else {
         sprrbca = this;
         this.spr_u2446_ = new StringBuilder().insert(0, s1).append(s).toString();
      }

      String s2 = sprrbca.spr_u2446_.toLowerCase();
      this.spr_u2527_ = spr_u2019_.spr_u2440__u2516_/* $VF was: spr⑀┖ */(s2) ? sprfaca.spr_u201C__u2154_/* $VF was: spr“⅔ */(spr_u2019_.spr_u251A_/* $VF was: spr┚ */(s2)) : sprfaca.spr_u201C_;
   }

   public boolean spr_u2556__u2155_/* $VF was: spr╖⅕ */() {
      return this.spr_u2510_;
   }

   public void spr_u233A__u2155_/* $VF was: spr⌺⅕ */(PageSlideCount pageslidecount) {
      this.spr_u2501_ = pageslidecount;
   }

   @sprtea
   public void spr_u2519__u2154_/* $VF was: spr┙⅔ */(sprtnx sprtnx) {
      this.spr_u2523_ = sprtnx;
   }

   public void spr_u2516__u2555_/* $VF was: spr┖╕ */(boolean i) {
      if (i != this.spr_u2545__u2154_/* $VF was: spr╅⅔ */().spr_u00AC__u2583_/* $VF was: spr¬▃ */().spr_u252F__u2555_/* $VF was: spr┯╕ */()) {
         this.spr_u2545__u2154_/* $VF was: spr╅⅔ */().spr_u00AC__u2583_/* $VF was: spr¬▃ */().spr_u2516__u2555_/* $VF was: spr┖╕ */((boolean)i);
      }
   }

   public void spr_u251D__u250B_/* $VF was: spr┝┋ */(String s) throws sprcqq {
      this.spr_u2534__u2155_/* $VF was: spr┴⅕ */(s, null);
   }

   public sprnwba spr_u2449__u2155_/* $VF was: spr⑉⅕ */() throws sprcqq, sprpvaa {
      spryfz spryfz = new spryfz(
         new StringBuilder()
            .insert(0, sprtkk.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001f\u0004P\u001df\u0006\\\u000eP5"))
            .append(this.spr_u2544__u2591_/* $VF was: spr╄░ */())
            .append(sprfke.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00143W'"))
            .toString()
      );
      sprqkz a = this.spr_u2595__uFEFF__u2014_;
      spryfz.spr_u00B6_ = new sprnxy(a);
      (spryfz.spr_u00B6_.spr_u00AE_ = spryfz).spr_u00B6_.spr_u2022_ = new sprpcz();

      spryfz spryfzx;
      label31: {
         try {
            sprqkz.spr_u224C__u2591_/* $VF was: spr≌░ */(spryfz.spr_u00B6_);
         } catch (Exception exception2) {
            spryfzx = spryfz;
            exception2.printStackTrace();
            break label31;
         }

         spryfzx = spryfz;
      }

      spryfzx.spr_u00B6_.spr_u2515__u253B_/* $VF was: spr┕┻ */();
      spryfz.spr_u00B6_.spr_u215B__u253A_/* $VF was: spr⅛┺ */();
      this.spr_u2595__uFEFF__u2014_.spr_u2509_.put(spryfz.spr_u2018_, spryfz);
      spryfz.spr_u201C_ = "application/vnd.openxmlformats-officedocument.presentationml.slide+xml";
      spryfz ax = new spryfz(sprqkz.spr_u2547__u2591_/* $VF was: spr╇░ */(spryfz.spr_u2018_));
      ax.spr_u2020_ = spryfz.spr_u00B6_.spr_u322F__u20E0__u253B_/* $VF was: spr㈯⃠┻ */();
      ax.spr_u201C_ = "application/vnd.openxmlformats-package.relationships+xml";
      this.spr_u2595__uFEFF__u2014_.spr_u2509_.put(ax.spr_u2018_, ax);
      sprnwba axx = null;

      label26: {
         try {
            axx = new sprnwba(this, (sprzxy)spryfz.spr_u00B6_.spr_u252F__u253B_/* $VF was: spr┯┻ */(), null);
         } catch (Exception exception1) {
            exception1.printStackTrace();
            break label26;
         }

      }

      axx.spr_uFE34__u2154_/* $VF was: spr︴⅔ */(this.spr_u2515_++);

      try {
         axx.spr_u2502__u2153_/* $VF was: spr│⅓ */(null);
         return axx;
      } catch (Exception exception) {
         exception.printStackTrace();
         return axx;
      }
   }

   public void spr_u222D__u2155_/* $VF was: spr∭⅕ */(sprudka sprudka) {
      this.spr_u215F_ = sprudka;
   }

   public sprabka<byte[]> spr_u2019__u2155_/* $VF was: spr’⅕ */() {
      this.spr_u2158__u3028_/* $VF was: spr⅘〨 */();
      return spriyz.spr_u2022__u25A1_/* $VF was: spr•□ */(this, new spryaaa());
   }

   public void spr_u2243__u2155_/* $VF was: spr≃⅕ */(String[] astring) {
      this.spr_u2584_ = astring;
   }

   public sprudka spr_u222B__u2155_/* $VF was: spr∫⅕ */() {
      return this.spr_u215F_;
   }

   public Order spr_u253B__u2154_/* $VF was: spr┻⅔ */() {
      return this.spr_u203B_;
   }

   public boolean spr_u2109__u2154_/* $VF was: spr℉⅔ */() {
      if (this.spr_u2449__uFEFF__u2014_ != null) {
         spredz[] a;
         return (a = this.spr_u2449__uFEFF__u2014_.spr_u322F__u20E0__u253B_/* $VF was: spr㈯⃠┻ */().spr_u253B__u2590_/* $VF was: spr┻▐ */(sprtkk.spr_u2156__u201C_/* $VF was: spr⅖“ */("C\bT:G\u0005_\u000fV\u001e")))
               != null
            && a.length > 0;
      } else {
         return this.spr_u224B_ != null
               && this.spr_u224B_.spr_u2031_ != null
               && this.spr_u224B_.spr_u2031_.spr_u2532__u2590_/* $VF was: spr┲▐ */() != null
               && this.spr_u224B_.spr_u2031_.spr_u2532__u2590_/* $VF was: spr┲▐ */().spr_u00AE__u2589_/* $VF was: spr®▉ */() != null
            ? this.spr_u224B_.spr_u2031_.spr_u2532__u2590_/* $VF was: spr┲▐ */().spr_u00AE__u2589_/* $VF was: spr®▉ */().spr_u2102__u258E_/* $VF was: sprℂ▎ */().spr_u2532__u258E_/* $VF was: spr┲▎ */()
            : false;
      }
   }

   public byte[] spr_u2501__u2155_/* $VF was: spr━⅕ */(int i, int j) {
      this.spr_u2158__u3028_/* $VF was: spr⅘〨 */();
      spryaaa spryaaa = new spryaaa();
      if (i < 0 || i >= this.spr_u250A__u3181_/* $VF was: spr┊ㆁ */().getCount()) {
         i = 0;
      }

      if (j < i) {
         j = i;
      }

      if (j >= this.spr_u250A__u3181_/* $VF was: spr┊ㆁ */().getCount()) {
         j = this.spr_u250A__u3181_/* $VF was: spr┊ㆁ */().getCount() - 1;
      }

      spryaaa.spr_u203C_ = i;
      spryaaa.spr_u2031_ = j;
      return spriyz.spr_u2584__u25A1_/* $VF was: spr▄□ */(this, spryaaa);
   }

   public void spr_u2512__u2154_/* $VF was: spr┒⅔ */() {
      String s = sprfke.spr_u2156__u201C_/* $VF was: spr⅖“ */("e3W'I\"]%[?O9_8");
      Iterator iterator = this.spr_u2595__uFEFF__u2014_.spr_u2509_.keySet().iterator();

      while (iterator.hasNext()) {
         String a;
         if ((a = (String)iterator.next()) != null && a.contains(s)) {
            iterator.remove();
         }
      }

      spryfz spryfz;
      if ((spryfz = this.spr_u2595__uFEFF__u2014_.spr_u257B__u2591_/* $VF was: spr╻░ */(sprqkz.spr_u2547__u2591_/* $VF was: spr╇░ */("/"))) != null) {
         spryfz.spr_u2020_.spr_u2444__u2590_/* $VF was: spr⑄▐ */("http://schemas.openxmlformats.org/package/2006/relationships/digital-signature/origin");
      }

      this.spr_u2026_ = null;
      this.spr_u2512_ = null;
   }

   public void spr_u2515__u2154_/* $VF was: spr┕⅔ */(boolean i) {
      if (i != this.spr_u2545__u2154_/* $VF was: spr╅⅔ */().spr_u00AC__u2583_/* $VF was: spr¬▃ */().spr_u322B__u20E1__u2555_/* $VF was: spr㈫⃡╕ */()) {
         this.spr_u2545__u2154_/* $VF was: spr╅⅔ */().spr_u00AC__u2583_/* $VF was: spr¬▃ */().spr_u253A__u2555_/* $VF was: spr┺╕ */((boolean)i);
      }
   }

   public void spr_u201D__u2019_/* $VF was: spr”’ */(spreen spreen) throws sprcqq {
      this.spr_u222B__u2154_/* $VF was: spr∫⅔ */(spreen, null);
   }

   public sprtica spr_u254B__u2155_/* $VF was: spr╋⅕ */() {
      return this.spr_u2512_;
   }

   public sprphja spr_u2517__u2588_/* $VF was: spr┗█ */() {
      return this.spr_u222F__uFEFF__u2014_;
   }

   public void spr_u25A0__u2154_/* $VF was: spr■⅔ */(boolean i) {
      this.spr_u232B_ = (boolean)i;
   }

   public void spr_u2031__u2155_/* $VF was: spr‱⅕ */(SaveToVideoOption savetovideooption) {
      this.spr_u250B__uFEFF__u2014_ = savetovideooption;
   }

   public void spr_u2121__u2154_/* $VF was: spr℡⅔ */(sprwsx sprwsx) {
      this.spr_u2242_ = sprwsx;
   }

   public MasterSlideCollection spr_u2511__u322E__u20DE_/* $VF was: spr┑㈮⃞ */() {
      return this.spr_u2243_;
   }

   public ImageCollection spr_u251C__u2155_/* $VF was: spr├⅕ */() {
      return this.spr_u258A__uFEFF__u2014_;
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void spr_u2446__u2155_/* $VF was: spr⑆⅕ */(spreen spreen, sprfaca sprfaca, sprduz sprduz) throws sprcqq {
      this.spr_u2158__u3028_/* $VF was: spr⅘〨 */();
      if (this.spr_u2591__u3181_/* $VF was: spr░ㆁ */()) {
         throw new sprcqq(sprtkk.spr_u2156__u201C_/* $VF was: spr⅖“ */("/[\tG\u0013E\u001eP\u000e\u0015.Z\t@\u0007P\u0004AJE\u0018Z\u001aP\u0018A\u0003P\u0019\u0015D"));
      }

      if (!this.spr_u250A_) {
         sprhdn sprhdn = null;

         label143: {
            try {
               try {
                  sprhdn = new sprhdn();
                  sprdpz sprdpz = new sprdpz(sprhdn, sprduz);

                  sprhdn sprhdnx;
                  label136: {
                     try {
                        this.spr_u2122__u2154_/* $VF was: spr™⅔ */(sprdpz, this.spr_u2505__u2155_/* $VF was: spr┅⅕ */(spreen, sprfaca));
                     } catch (Exception exception) {
                        sprhdnx = sprhdn;
                        exception.printStackTrace();
                        break label136;
                     }

                     sprhdnx = sprhdn;
                  }

                  sprhdnx.spr_uFE34__u00AC_/* $VF was: spr︴¬ */(spreen);
                  this.spr_u2444__u2155_/* $VF was: spr⑄⅕ */(spreen);
                  break label143;
               } catch (Exception exception1) {
                  exception1.printStackTrace();
               }
            } catch (Throwable throwable) {
               sprhdn.spr_u215D__u2122_/* $VF was: spr⅝™ */();
               throw throwable;
            }

            sprhdn.spr_u215D__u2122_/* $VF was: spr⅝™ */();
            return;
         }

         sprhdn.spr_u215D__u2122_/* $VF was: spr⅝™ */();
      } else {
         sprpdja sprpdja = new sprpdja();
         boolean flag = false /* VF: Semaphore variable */;

         sprpdja sprpdjax;
         label156: {
            try {
               label165: {
                  flag = true;
                  sprhdn a = null;

                  try {
                     a = new sprhdn();
                     sprdpz sprdpz = new sprdpz(a, sprduz);
                     this.spr_u2122__u2154_/* $VF was: spr™⅔ */(sprdpz, this.spr_u2505__u2155_/* $VF was: spr┅⅕ */(sprpdja, sprfaca));
                     a.spr_uFE34__u00AC_/* $VF was: spr︴¬ */(sprpdja);
                     sprpdja.spr_u2509__u2502_/* $VF was: spr┉│ */(0L, 0);
                     a.spr_u215D__u2122_/* $VF was: spr⅝™ */();
                     sprajba ax = null;
                     if (!this.spr_u2556__u3181_/* $VF was: spr╖ㆁ */()) {
                        ax = this.spr_u322E__u20DE__u2154_/* $VF was: spr㈮⃞⅔ */();
                     }

                     sprrqaa.spr_u250B__u25A5_/* $VF was: spr┋▥ */(sprpdja, this.spr_u3020_, spreen, ax);
                  } catch (Exception exception2) {
                     exception2.printStackTrace();
                     flag = false;
                     break label165;
                  }

                  sprpdjax = sprpdja;
                  flag = false;
                  break label156;
               }
            } finally {
               if (flag) {
                  if (sprpdja != null) {
                     sprpdja.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
                  }
               }
            }

            sprpdjax = sprpdja;
         }

         if (sprpdjax != null) {
            sprpdja.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
         }
      }
   }

   public boolean spr_u222E__u322E__u20DE_/* $VF was: spr∮㈮⃞ */() {
      return this.spr_u2506_.spr_u222E__u322E__u20DE_/* $VF was: spr∮㈮⃞ */();
   }

   public SaveToVideoOption spr_u2023__u2155_/* $VF was: spr‣⅕ */() {
      return this.spr_u250B__uFEFF__u2014_;
   }

   public void spr_u253E__u322E__u20DE_/* $VF was: spr┾㈮⃞ */() {
      this.spr_u2506_.spr_u253E__u322E__u20DE_/* $VF was: spr┾㈮⃞ */();
   }

   public sprwoca spr_u253D__u2154_/* $VF was: spr┽⅔ */() {
      if (this.spr_u233C_ == null) {
         this.spr_u233C_ = new sprwoca(this);
         this.spr_u233C_.spr_u250A__u2018_/* $VF was: spr┊‘ */();
      }

      return this.spr_u233C_;
   }

   public sprabka<byte[]> spr_u2550__u2154_/* $VF was: spr═⅔ */() {
      this.spr_u2158__u3028_/* $VF was: spr⅘〨 */();
      return spriyz.spr_u2022__u25A1_/* $VF was: spr•□ */(this, new spryaaa());
   }

   public void spr_u2524__u2154_/* $VF was: spr┤⅔ */(sprjhq sprjhq, String s) {
      if (sprjhq == null) {
         throw new sprkyja(sprfke.spr_u2156__u201C_/* $VF was: spr⅖“ */(";H\"T?_9i.N?S%]8"));
      }

      PresentationPrintDocument presentationprintdocument = new PresentationPrintDocument(this);
      if (s != null) {
         presentationprintdocument.setDocumentName(s);
      }

      presentationprintdocument.spr_u2541__u252F_/* $VF was: spr╁┯ */(sprjhq);
      presentationprintdocument.spr_uFE3B__u2153_/* $VF was: spr︻⅓ */(new sprpdq());
      if (presentationprintdocument.getPrinterSettings().spr_u2021__u252F_/* $VF was: spr‡┯ */()) {
         presentationprintdocument.getDefaultPageSettings().spr_u25A4__u252F_/* $VF was: spr▤┯ */(false);
      }

      presentationprintdocument.spr_u2019_ = true;
      if (sprcxba.spr_u215E__u3027_/* $VF was: spr⅞〧 */() && this.spr_u250A__u3181_/* $VF was: spr┊ㆁ */().getCount() > 10 && sprjhq.getToPage() > 10) {
         presentationprintdocument.getPrinterSettings().setPrintRange(2);
         presentationprintdocument.getPrinterSettings().setToPage(10);
      }

      presentationprintdocument.print();
   }

   public void spr_u322F__u20E0__u2154_/* $VF was: spr㈯⃠⅔ */(boolean i) {
      this.spr_u251E_ = (boolean)i;
   }

   public void spr_u2520__u2155_/* $VF was: spr┠⅕ */() {
      this.spr_u250A_ = false;
      this.spr_u3020_ = null;
   }

   public byte[] spr_u2536__u2154_/* $VF was: spr┶⅔ */() {
      this.spr_u2158__u3028_/* $VF was: spr⅘〨 */();
      return spriyz.spr_u2584__u25A1_/* $VF was: spr▄□ */(this, new spryaaa());
   }

   @sprtea
   public sprtnx spr_u251A__u2155_/* $VF was: spr┚⅕ */() {
      return this.spr_u2523_;
   }

   public boolean getHighQualityImage() {
      return this.spr_u232C_;
   }

   public VideoCollection spr_u250D__u2155_/* $VF was: spr┍⅕ */() {
      return this.spr_u251A_;
   }

   public static void spr_u2030__u2155_/* $VF was: spr‰⅕ */(sprdpz sprdpz, spreen spreen, sprywq sprywq) throws Exception {
      int i = 0;
      if (sprywq instanceof sprkyq) {
         i = ((sprkyq)sprywq).spr_u2018_ ? 1 : 0;
      }

      sprkyq sprkyq = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprywq, sprkyq.class);
      spreen spreenx = spreen;
      if (sprkyq != null && sprkyq.spr_u201C_) {
         spreenx = new sprpdja();
      }

      sprgmga a;
      (a = new sprgmga(spreenx, sprszca.spr_u2517__u2536_/* $VF was: spr┗┶ */())).spr_u2242__u2022__uFEFF__u2014_/* $VF was: spr≂•﻿— */(sprdpz.spr_u203C_ && i == 0 ? 1 : 0);
      sprywq.spr_u2589__u253A_/* $VF was: spr▉┺ */(a);
      a.spr_u222D__u00AE_/* $VF was: spr∭® */();
      if (sprkyq != null && sprkyq.spr_u201C_) {
         spreenx.spr_u2509__u2502_/* $VF was: spr┉│ */(0L, 0);
         sprkyq.spr_u2593__u253B_/* $VF was: spr▓┻ */(spreenx, spreen);
         spreenx.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
      }
   }

      private sprrbca(com.spire.presentation.packages.sprafba arg0, int arg1) {
      java.lang.String recoveredValue0 = ".pptx";
      super();
      this.spr_u232C_ = ((0 & 1) != 0);
      this.spr_u251E_ = ((0 & 1) != 0);
      com.spire.presentation.packages.spralq recoveredValue2 = new com.spire.presentation.packages.spralq();
      this.spr_u2020_ = recoveredValue2;
      com.spire.presentation.packages.spralq recoveredValue4 = new com.spire.presentation.packages.spralq();
      this.spr_u252A_ = recoveredValue4;
      com.spire.presentation.SaveToHtmlOption recoveredValue6 = new com.spire.presentation.SaveToHtmlOption();
      this.spr_u201C_ = recoveredValue6;
      com.spire.presentation.SaveToPptxOption recoveredValue8 = new com.spire.presentation.SaveToPptxOption();
      this.spr_u2502_ = recoveredValue8;
      com.spire.presentation.ImportDataFormat recoveredValue9 = com.spire.presentation.ImportDataFormat.PPTX;
      this.spr_u2536_ = recoveredValue9;
      com.spire.presentation.packages.sprfaca recoveredValue10 = com.spire.presentation.packages.sprfaca.spr_u201C_;
      this.spr_u2527_ = recoveredValue10;
      this.spr_u250A_ = ((0 & 1) != 0);
      this.spr_u258D__uFEFF__u2014_ = ((1 & 1) != 0);
      com.spire.presentation.packages.sprwvn recoveredValue12 = new com.spire.presentation.packages.sprwvn();
      this.spr_u06E9_ = recoveredValue12;
      com.spire.presentation.SlideSize recoveredValue14 = new com.spire.presentation.SlideSize();
      this.spr_u2505_ = recoveredValue14;
      com.spire.presentation.SectionList recoveredValue16 = new com.spire.presentation.SectionList();
      this.spr_u2507_ = recoveredValue16;
      com.spire.presentation.packages.sprohca recoveredValue18 = new com.spire.presentation.packages.sprohca();
      this.spr_u2504_ = recoveredValue18;
      com.spire.presentation.packages.sprohca recoveredValue20 = new com.spire.presentation.packages.sprohca();
      this.spr_u224C_ = recoveredValue20;
      com.spire.presentation.packages.sprohca recoveredValue22 = new com.spire.presentation.packages.sprohca();
      this.spr_u203C_ = recoveredValue22;
      com.spire.presentation.packages.sprohca recoveredValue24 = new com.spire.presentation.packages.sprohca();
      this.spr_u2327_ = recoveredValue24;
      com.spire.presentation.packages.sprxmca recoveredValue26 = new com.spire.presentation.packages.sprxmca();
      this.spr_u00B6__uFEFF__u2014_ = recoveredValue26;
      com.spire.presentation.packages.sprohca recoveredValue28 = new com.spire.presentation.packages.sprohca();
      this.spr_u2023_ = recoveredValue28;
      com.spire.presentation.packages.sprvrca recoveredValue30 = new com.spire.presentation.packages.sprvrca();
      this.spr_u2506_ = recoveredValue30;
      com.spire.presentation.drawing.ExtensionList recoveredValue32 = new com.spire.presentation.drawing.ExtensionList();
      this.spr_u2242__uFEFF__u2014_ = recoveredValue32;
      this.spr_u233C_ = null;
      this.spr_u2446_ = recoveredValue0;
      com.spire.presentation.packages.sprwvn recoveredValue34 = new com.spire.presentation.packages.sprwvn();
      this.spr_u2578_ = recoveredValue34;
      this.spr_u2515_ = 255L;
      this.spr_u2519_ = 2147483647L;
      com.spire.presentation.packages.spralq recoveredValue36 = new com.spire.presentation.packages.spralq();
      this.spr_u222B__uFEFF__u2014_ = recoveredValue36;
      this.spr_u2503_ = 0.5F;
      this.spr_u2526_ = 1;
      this.spr_u00AE_ = ((1 & 1) != 0);
      this.spr_u250D_ = ((0 & 1) != 0);
      this.spr_u250C_ = ((0 & 1) != 0);
      this.spr_u2528_ = ((0 & 1) != 0);
      this.spr_u2508_ = ((1 & 1) != 0);
      this.spr_u21C7_ = ((0 & 1) != 0);
      java.util.ArrayList recoveredValue38 = new java.util.ArrayList();
      this.spr_u252E__uFEFF__u2014_ = (java.util.ArrayList<java.lang.String>)(recoveredValue38);
      this.spr_u233E_ = ((0 & 1) != 0);
      this.spr_u233A_ = ((1 & 1) != 0);
      this.spr_u2476_ = 1;
      this.spr_u21A1_ = ((0 & 1) != 0);
      this.spr_u251D_ = ((0 & 1) != 0);
      com.spire.presentation.packages.sprgtja recoveredValue39 = com.spire.presentation.packages.sprgtja.spr_u250E__u2523_();
      this.spr_u2022_ = recoveredValue39;
      this.spr_u2516_ = ((1 & 1) != 0);
      this.spr_u2517_ = ((0 & 1) != 0);
      this.spr_u2328_ = 0L;
      this.spr_u215F_ = null;
      com.spire.presentation.SaveToSvgOption recoveredValue41 = new com.spire.presentation.SaveToSvgOption();
      this.spr_u2525_ = recoveredValue41;
      com.spire.presentation.SaveToPdfOption recoveredValue43 = new com.spire.presentation.SaveToPdfOption();
      this.spr_u2046_ = recoveredValue43;
      com.spire.presentation.SaveToImageOption recoveredValue45 = new com.spire.presentation.SaveToImageOption();
      this.spr_u2018_ = recoveredValue45;
      this.spr_u2506__uFEFF__u2014_ = 0.0F;
      this.spr_u244A_ = ((0 & 1) != 0);
      com.spire.presentation.packages.sprafba recoveredValue52;
      joinrecoveredValue46: {
if (arg0 != null) {
         recoveredValue52 = (com.spire.presentation.packages.sprafba)(arg0);
         break joinrecoveredValue46;
      } else {
         com.spire.presentation.packages.sprafba recoveredValue49 = new com.spire.presentation.packages.sprafba();
         com.spire.presentation.packages.sprafba recoveredValue50 = recoveredValue49;
         recoveredValue52 = (com.spire.presentation.packages.sprafba)(recoveredValue50);
         break joinrecoveredValue46;
      }
      }
      this.spr_u2500_ = recoveredValue52;
      com.spire.presentation.collections.ImageCollection recoveredValue54 = new com.spire.presentation.collections.ImageCollection((com.spire.presentation.packages.sprrbca)(this));
      this.spr_u258A__uFEFF__u2014_ = recoveredValue54;
      com.spire.presentation.packages.sprudca recoveredValue56 = new com.spire.presentation.packages.sprudca((com.spire.presentation.packages.sprrbca)(this), (com.spire.presentation.packages.sprrbca)(this));
      this.spr_u232D_ = recoveredValue56;
      com.spire.presentation.collections.VideoCollection recoveredValue58 = new com.spire.presentation.collections.VideoCollection((com.spire.presentation.packages.sprrbca)(this));
      this.spr_u251A_ = recoveredValue58;
      com.spire.presentation.collections.SlideCollection recoveredValue60 = new com.spire.presentation.collections.SlideCollection((com.spire.presentation.packages.sprrbca)(this));
      this.spr_u00B6_ = recoveredValue60;
      com.spire.presentation.packages.sprmlba recoveredValue62 = new com.spire.presentation.packages.sprmlba((java.lang.Object)(this));
      this.spr_u2522_ = recoveredValue62;
      com.spire.presentation.collections.MasterSlideCollection recoveredValue64 = new com.spire.presentation.collections.MasterSlideCollection((com.spire.presentation.packages.sprrbca)(this));
      this.spr_u2243_ = recoveredValue64;
      com.spire.presentation.collections.CommentAuthorCollection recoveredValue66 = new com.spire.presentation.collections.CommentAuthorCollection((com.spire.presentation.packages.sprrbca)(this));
      this.spr_u244A__uFEFF__u2014_ = recoveredValue66;
      com.spire.presentation.collections.CommentAuthorCollection recoveredValue68 = new com.spire.presentation.collections.CommentAuthorCollection((com.spire.presentation.packages.sprrbca)(this));
      this.spr_u251B_ = recoveredValue68;
      com.spire.presentation.packages.sprtnx recoveredValue70 = new com.spire.presentation.packages.sprtnx();
      this.spr_u2523_ = recoveredValue70;
      com.spire.presentation.SlideSize recoveredValue71 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u2505_;
      ((com.spire.presentation.SlideSize)(recoveredValue71)).spr_u2018_ = this;
      long[] recoveredValue72 = com.spire.presentation.packages.sprrbca.spr_u222B_;
      long[] recoveredValue73 = recoveredValue72;
      monitorExitrecoveredValue74: {
synchronized ((java.lang.Object)(recoveredValue72)) {
      long[] recoveredValue75 = com.spire.presentation.packages.sprrbca.spr_u222B_;
      long recoveredValue76 = recoveredValue75[0];
      long recoveredValue77 = (recoveredValue76 + 1L);
      recoveredValue75[0] = recoveredValue77;
      this.spr_u00A7_ = recoveredValue76;
      long recoveredValue78 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u00A7_;
      long recoveredValue79 = (recoveredValue78 & 4294967295L);
      long recoveredValue80 = (recoveredValue79 << 32);
      this.spr_u2030_ = recoveredValue80;
      
      break monitorExitrecoveredValue74;

      }
      }
      return;
   }


      public sprrbca(com.spire.presentation.packages.sprafba arg0) {
      this((com.spire.presentation.packages.sprafba)(arg0), (int)(1));
      java.lang.Object recoveredValue0 = null;
      java.lang.Object recoveredValue1 = null;
      java.lang.Object recoveredValue2 = (java.lang.Object)((java.lang.Object)(recoveredValue0));
      com.spire.presentation.packages.sprpdja recoveredValue14;
      com.spire.presentation.packages.sprpdja recoveredValue15;
      tryExitrecoveredValue3: {
try {
         com.spire.presentation.packages.sprpdja recoveredValue8 = new com.spire.presentation.packages.sprpdja((byte[])((com.spire.presentation.packages.sprcxba.spr_u2590__u3028_((java.lang.String)((com.spire.presentation.packages.sprtkk.spr_u2156__u201C_((java.lang.String)(("\u001eP\u0007E\u0006T\u001ePDE\u001aA\u0012")))))))));
         com.spire.presentation.packages.sprpdja recoveredValue9 = recoveredValue8;
         recoveredValue2 = (java.lang.Object)(recoveredValue9);
         recoveredValue14 = (com.spire.presentation.packages.sprpdja)(recoveredValue9);
recoveredValue15 = (com.spire.presentation.packages.sprpdja)(recoveredValue9);
         break tryExitrecoveredValue3;
      } catch (java.lang.Exception recoveredValue11) {
         java.lang.Object recoveredValue12 = recoveredValue2;
         ((java.lang.Exception)(recoveredValue11)).printStackTrace();
         recoveredValue14 = (com.spire.presentation.packages.sprpdja)((com.spire.presentation.packages.sprpdja)(recoveredValue12));
recoveredValue15 = (com.spire.presentation.packages.sprpdja)((com.spire.presentation.packages.sprpdja)(recoveredValue12));
         break tryExitrecoveredValue3;
      }
      }
      if (!(recoveredValue15 != null)) {
         try {
            com.spire.presentation.AppException recoveredValue19 = new com.spire.presentation.AppException((java.lang.String)((com.spire.presentation.packages.sprfke.spr_u2156__u201C_((java.lang.String)(("\u000eB;_(N.^kH.I$O9Y.\u001a/U.IkT$Nk_3S8Ne"))))));
            throw recoveredValue19;
         } catch (com.spire.presentation.AppException recoveredValue20) {
            ((com.spire.presentation.AppException)(recoveredValue20)).printStackTrace();
            tryExitrecoveredValue21: {
      try {
               com.spire.presentation.packages.sprqkz recoveredValue23 = new com.spire.presentation.packages.sprqkz((com.spire.presentation.packages.spreen)(recoveredValue14), (boolean)(((0 & 1) != 0)));
               ((com.spire.presentation.packages.sprrbca)(this)).spr_u2541__u2155_((com.spire.presentation.packages.sprqkz)(recoveredValue23));
               
               break tryExitrecoveredValue21;
            } catch (java.lang.Exception recoveredValue25) {
               ((java.lang.Exception)(recoveredValue25)).printStackTrace();
               
               break tryExitrecoveredValue21;
            }
            }
            this.spr_u257F__u3181_();
            com.spire.presentation.packages.sprvnca recoveredValue27 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u2327__u2155_();
            java.lang.String recoveredValue28 = "";
            ((com.spire.presentation.packages.sprvnca)(recoveredValue27)).setTitle((java.lang.String)(recoveredValue28));
            com.spire.presentation.packages.sprvnca recoveredValue29 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u2327__u2155_();
            java.lang.String recoveredValue30 = "";
            ((com.spire.presentation.packages.sprvnca)(recoveredValue29)).setAuthor((java.lang.String)(recoveredValue30));
            com.spire.presentation.packages.sprvnca recoveredValue31 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u2327__u2155_();
            com.spire.presentation.packages.sprgtja recoveredValue32 = com.spire.presentation.packages.sprgtja.spr_u250E__u2523_();
            ((com.spire.presentation.packages.sprvnca)(recoveredValue31)).spr_u2540__u2026_((com.spire.presentation.packages.sprgtja)(recoveredValue32));
            com.spire.presentation.packages.sprvnca recoveredValue33 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u2327__u2155_();
            com.spire.presentation.packages.sprgtja recoveredValue34 = com.spire.presentation.packages.sprgtja.spr_u258A__u2440__uFEFF__u2014_();
            ((com.spire.presentation.packages.sprvnca)(recoveredValue33)).spr_u2328__u2157_((com.spire.presentation.packages.sprgtja)(recoveredValue34));
            com.spire.presentation.packages.sprvnca recoveredValue35 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u2327__u2155_();
            java.lang.String recoveredValue36 = "";
            ((com.spire.presentation.packages.sprvnca)(recoveredValue35)).setLastSavedBy((java.lang.String)(recoveredValue36));
            com.spire.presentation.packages.sprvnca recoveredValue37 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u2327__u2155_();
            com.spire.presentation.packages.sprgtja recoveredValue38 = com.spire.presentation.packages.sprgtja.spr_u250E__u2523_();
            ((com.spire.presentation.packages.sprvnca)(recoveredValue37)).spr_u3028__u2026_((com.spire.presentation.packages.sprgtja)(recoveredValue38));
            com.spire.presentation.packages.sprvnca recoveredValue39 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u2327__u2155_();
            com.spire.presentation.packages.sprgtja recoveredValue40 = com.spire.presentation.packages.sprgtja.spr_u258A__u2440__uFEFF__u2014_();
            ((com.spire.presentation.packages.sprvnca)(recoveredValue39)).spr_u2594__u2157_((com.spire.presentation.packages.sprgtja)(recoveredValue40));
            com.spire.presentation.packages.sprvnca recoveredValue41 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u2327__u2155_();
            java.lang.String recoveredValue42 = "f\u001a\\\u0018PDe\u0018P\u0019P\u0004A\u000bA\u0003Z\u0004\u0015\fZ\u0018\u001b$p>\u0015X\u001b[\u001bZ\u001bZ";
            java.lang.String recoveredValue43 = com.spire.presentation.packages.sprtkk.spr_u2156__u201C_((java.lang.String)(recoveredValue42));
            ((com.spire.presentation.packages.sprvnca)(recoveredValue41)).setApplication((java.lang.String)(recoveredValue43));
            com.spire.presentation.packages.sprvnca recoveredValue44 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u2327__u2155_();
            ((com.spire.presentation.packages.sprvnca)(recoveredValue44)).setRevisionNumber((int)(1));
            return;
         }
      }
      tryExitrecoveredValue45: {
try {
         com.spire.presentation.packages.sprqkz recoveredValue47 = new com.spire.presentation.packages.sprqkz((com.spire.presentation.packages.spreen)(recoveredValue14), (boolean)(((0 & 1) != 0)));
         ((com.spire.presentation.packages.sprrbca)(this)).spr_u2541__u2155_((com.spire.presentation.packages.sprqkz)(recoveredValue47));
         
         break tryExitrecoveredValue45;
      } catch (java.lang.Exception recoveredValue49) {
         ((java.lang.Exception)(recoveredValue49)).printStackTrace();
         
         break tryExitrecoveredValue45;
      }
      }
      this.spr_u257F__u3181_();
      com.spire.presentation.packages.sprvnca recoveredValue51 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u2327__u2155_();
      java.lang.String recoveredValue52 = "";
      ((com.spire.presentation.packages.sprvnca)(recoveredValue51)).setTitle((java.lang.String)(recoveredValue52));
      com.spire.presentation.packages.sprvnca recoveredValue53 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u2327__u2155_();
      java.lang.String recoveredValue54 = "";
      ((com.spire.presentation.packages.sprvnca)(recoveredValue53)).setAuthor((java.lang.String)(recoveredValue54));
      com.spire.presentation.packages.sprvnca recoveredValue55 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u2327__u2155_();
      com.spire.presentation.packages.sprgtja recoveredValue56 = com.spire.presentation.packages.sprgtja.spr_u250E__u2523_();
      ((com.spire.presentation.packages.sprvnca)(recoveredValue55)).spr_u2540__u2026_((com.spire.presentation.packages.sprgtja)(recoveredValue56));
      com.spire.presentation.packages.sprvnca recoveredValue57 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u2327__u2155_();
      com.spire.presentation.packages.sprgtja recoveredValue58 = com.spire.presentation.packages.sprgtja.spr_u258A__u2440__uFEFF__u2014_();
      ((com.spire.presentation.packages.sprvnca)(recoveredValue57)).spr_u2328__u2157_((com.spire.presentation.packages.sprgtja)(recoveredValue58));
      com.spire.presentation.packages.sprvnca recoveredValue59 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u2327__u2155_();
      java.lang.String recoveredValue60 = "";
      ((com.spire.presentation.packages.sprvnca)(recoveredValue59)).setLastSavedBy((java.lang.String)(recoveredValue60));
      com.spire.presentation.packages.sprvnca recoveredValue61 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u2327__u2155_();
      com.spire.presentation.packages.sprgtja recoveredValue62 = com.spire.presentation.packages.sprgtja.spr_u250E__u2523_();
      ((com.spire.presentation.packages.sprvnca)(recoveredValue61)).spr_u3028__u2026_((com.spire.presentation.packages.sprgtja)(recoveredValue62));
      com.spire.presentation.packages.sprvnca recoveredValue63 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u2327__u2155_();
      com.spire.presentation.packages.sprgtja recoveredValue64 = com.spire.presentation.packages.sprgtja.spr_u258A__u2440__uFEFF__u2014_();
      ((com.spire.presentation.packages.sprvnca)(recoveredValue63)).spr_u2594__u2157_((com.spire.presentation.packages.sprgtja)(recoveredValue64));
      com.spire.presentation.packages.sprvnca recoveredValue65 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u2327__u2155_();
      java.lang.String recoveredValue66 = "f\u001a\\\u0018PDe\u0018P\u0019P\u0004A\u000bA\u0003Z\u0004\u0015\fZ\u0018\u001b$p>\u0015X\u001b[\u001bZ\u001bZ";
      java.lang.String recoveredValue67 = com.spire.presentation.packages.sprtkk.spr_u2156__u201C_((java.lang.String)(recoveredValue66));
      ((com.spire.presentation.packages.sprvnca)(recoveredValue65)).setApplication((java.lang.String)(recoveredValue67));
      com.spire.presentation.packages.sprvnca recoveredValue68 = ((com.spire.presentation.packages.sprrbca)(this)).spr_u2327__u2155_();
      ((com.spire.presentation.packages.sprvnca)(recoveredValue68)).setRevisionNumber((int)(1));
      return;
   }


   public sprgtja spr_u257F__u2154_/* $VF was: spr╿⅔ */() {
      return this.spr_u2022_;
   }

   public boolean spr_u2521__u2155_/* $VF was: spr┡⅕ */() {
      return this.spr_u232B_;
   }

   public void spr_u2524__u322E__u20DE_/* $VF was: spr┤㈮⃞ */(boolean i) {
      if (this.spr_u2591__u3181_/* $VF was: spr░ㆁ */() && i) {
         throw new sprcqq(
            sprfke.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u000eT(H2J?~$Y>W.T?j9U;_9N\"_8\u001a&O8NkX.\u001a-['I.\u001a<R.TkJ9U;_9N2\u001a\u0002I\u0004T'C\u000fU(O&_%N\u001bH$J.H?S.I\u0007U*^.^kS8\u001a?H>_e"
            )
         );
      }

      this.spr_u258D__uFEFF__u2014_ = (boolean)i;
   }

   public static boolean spr_u2517__u2155_/* $VF was: spr┗⅕ */(long i, sprzlca sprzlca) {
      Iterator iterator = sprzlca.getShapes().iterator();

      while (iterator.hasNext()) {
         IShape a;
         if ((a = (IShape)iterator.next()).getPlaceholder() != null && i == a.getPlaceholder().getIndex()) {
            return true;
         }
      }

      return false;
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public sprzlca spr_u2580__u2154_/* $VF was: spr▀⅔ */(sprwmca sprwmca, SlideLayoutType slidelayouttype) throws Exception {
      spryfz spryfz = new spryfz(
         new StringBuilder()
            .insert(0, sprtkk.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001f\u0004P\u001df\u0006\\\u000eP5"))
            .append(this.spr_u2544__u2591_/* $VF was: spr╄░ */())
            .append(sprfke.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00143W'"))
            .toString()
      );
      sprqkz a = this.spr_u2595__uFEFF__u2014_;
      spryfz.spr_u00B6_ = new sprnxy(a);
      (spryfz.spr_u00B6_.spr_u00AE_ = spryfz).spr_u00B6_.spr_u2022_ = new sprpcz();
      byte[] abyte1 = new byte[0];
      boolean flag = true;
      byte[] abyte = abyte1;

      label50: {
         try {
            abyte = sprmlba.spr_u2121__u3004_/* $VF was: spr℡〄 */(slidelayouttype);
         } catch (Exception exception2) {
            abyte1 = abyte;
            exception2.printStackTrace();
            break label50;
         }

         abyte1 = abyte;
      }

      if (abyte1.length == 0) {
         return null;
      }

      label54: {
         label43: {
            try {
               sprqkz.spr_u201D__u2591_/* $VF was: spr”░ */(spryfz.spr_u00B6_, abyte);
            } catch (Exception exception1) {
               exception1.printStackTrace();

               break label43;
            }

         }

         spryfz.spr_u00B6_.spr_u2515__u253B_/* $VF was: spr┕┻ */();

      }

      spryfz.spr_u00B6_.spr_u215B__u253A_/* $VF was: spr⅛┺ */();
      this.spr_u2595__uFEFF__u2014_.spr_u2509_.put(spryfz.spr_u2018_, spryfz);
      spryfz.spr_u201C_ = "application/vnd.openxmlformats-officedocument.presentationml.slideLayout+xml";
      spryfz ax = new spryfz(sprqkz.spr_u2547__u2591_/* $VF was: spr╇░ */(spryfz.spr_u2018_));
      ax.spr_u2020_ = spryfz.spr_u00B6_.spr_u322F__u20E0__u253B_/* $VF was: spr㈯⃠┻ */();
      ax.spr_u201C_ = "application/vnd.openxmlformats-package.relationships+xml";
      this.spr_u2595__uFEFF__u2014_.spr_u2509_.put(ax.spr_u2018_, ax);
      sprzlca axx = null;

      label32: {
         try {
            axx = new sprzlca(this, (sprczy)spryfz.spr_u00B6_.spr_u252F__u253B_/* $VF was: spr┯┻ */(), null);
         } catch (Exception exception) {
            exception.printStackTrace();
            break label32;
         }

      }

      axx.spr_uFE34__u2154_/* $VF was: spr︴⅔ */(this.spr_u2519_++);
      axx.spr_u2502__u2153_/* $VF was: spr│⅓ */(null);
      axx.spr_u2521__u2156_/* $VF was: spr┡⅖ */(sprwmca);
      return axx;
   }

   public boolean spr_u2556__u3181_/* $VF was: spr╖ㆁ */() {
      return this.spr_u258D__uFEFF__u2014_;
   }

      public sprrbca(com.spire.presentation.packages.spreen arg0, com.spire.presentation.packages.sprafba arg1) throws java.lang.Exception {
      this((com.spire.presentation.packages.sprafba)(arg1), (int)(1));
      try {
         this.spr_u00A7__u2155_((com.spire.presentation.packages.spreen)(arg0));
         return;
      } catch (com.spire.presentation.packages.sprpjba recoveredValue0) {
         com.spire.presentation.DocumentReadException recoveredValue4 = new com.spire.presentation.DocumentReadException((java.lang.String)((com.spire.presentation.packages.sprtkk.spr_u2156__u201C_((java.lang.String)((":G\u000fF\u000f[\u001eT\u001e\\\u0005[JG\u000fT\u000e\\\u0004RJT\bZ\u0018A\u000fQD"))))), (java.lang.Exception)(recoveredValue0));
         throw recoveredValue4;
      } catch (java.lang.Exception recoveredValue5) {
         throw recoveredValue5;
      }
   }


   public SectionList spr_u2593__u2154_/* $VF was: spr▓⅔ */() {
      return this.spr_u2507_;
   }

   public TextStyle spr_u2159__u2583_/* $VF was: spr⅙▃ */() {
      return this.spr_u2509_;
   }

   public void spr_u21A0__u2155_/* $VF was: spr↠⅕ */(float f, boolean i) {
      this.spr_u2506__uFEFF__u2014_ = f;
      this.spr_u244A_ = (boolean)i;
   }

   public SaveToPdfOption spr_u2553__u2155_/* $VF was: spr╓⅕ */() {
      return this.spr_u2046_;
   }

   public void spr_u2531__u2154_/* $VF was: spr┱⅔ */(Order order) {
      this.spr_u203B_ = order;
   }

   public void spr_u250D__u2154_/* $VF was: spr┍⅔ */(sprgtja sprgtja) {
      if (!sprgtja.spr_u215E__u233E__uFEFF__u2014_/* $VF was: spr⅞⌾﻿— */(this.spr_u2022_, sprgtja)) {
         this.spr_u2546__u253F_/* $VF was: spr╆┿ */();
      }

      this.spr_u2022_ = sprgtja;
   }

   public SlideShowType spr_u233B__u2588_/* $VF was: spr⌻█ */() {
      SlideShowType slideshowtype = SlideShowType.Present;
      if (this.spr_u2545__u2154_/* $VF was: spr╅⅔ */().spr_u00AC__u2583_/* $VF was: spr¬▃ */().spr_u25CD__u2551_/* $VF was: spr◍║ */() != null) {
         switch (spr_uFE3B_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(
            this.spr_u2545__u2154_/* $VF was: spr╅⅔ */().spr_u00AC__u2583_/* $VF was: spr¬▃ */().spr_u25CD__u2551_/* $VF was: spr◍║ */().spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */()
         )) {
            case 3:

               slideshowtype = SlideShowType.Browse;
               return SlideShowType.Browse;
            case 4:
               slideshowtype = SlideShowType.Kiosk;
               return SlideShowType.Kiosk;
         }
      }

      return slideshowtype;
   }

   public void spr_u25A6__u2154_/* $VF was: spr▦⅔ */(sprgpx sprgpx) {
      this.spr_u2504__uFEFF__u2014_ = sprgpx;
   }

   public void spr_u2595__u2154_/* $VF was: spr▕⅔ */(sprkmca sprkmca) {
      this.spr_u2026_ = sprkmca;
   }

   public void spr_u253D__u2155_/* $VF was: spr┽⅕ */(SaveToHtmlOption savetohtmloption) {
      this.spr_u201C_ = savetohtmloption;
   }

   public void spr_u251D__u2155_/* $VF was: spr┝⅕ */() {
      if (this.spr_u2026_ != null && this.spr_u2026_.spr_u2031_ != null) {
         sprwvn sprwvn = new sprwvn();
         Iterator iterator = this.spr_u2026_.spr_u2031_.iterator();

         while (iterator.hasNext()) {
            sprppca a;
            if ((a = (sprppca)iterator.next()).spr_u2514__u2157_/* $VF was: spr└⅗ */() == null || a.spr_u25D1__u2042_/* $VF was: spr◑⁂ */() == null) {
               sprwvn.add(a);
            }
         }

         Iterator iterator1 = iterator = sprwvn.iterator();

         while (iterator1.hasNext()) {
            sprppca sprppca = (sprppca)iterator.next();
            iterator1 = iterator;
            this.spr_u2026_.spr_u2031_.remove(sprppca);
         }
      }

      if (this.spr_u2026_ == null || this.spr_u2026_.spr_u2031_.size() <= 0) {
         ;
      }
   }

   public boolean spr_u252F__u2555_/* $VF was: spr┯╕ */() {
      return this.spr_u2545__u2154_/* $VF was: spr╅⅔ */().spr_u00AC__u2583_/* $VF was: spr¬▃ */().spr_u252F__u2555_/* $VF was: spr┯╕ */();
   }

   public void spr_u2544__u2551_/* $VF was: spr╄║ */(boolean i) {
      if (i != this.spr_u2545__u2154_/* $VF was: spr╅⅔ */().spr_u00AC__u2583_/* $VF was: spr¬▃ */().spr_u232E__u2551_/* $VF was: spr⌮║ */()) {
         this.spr_u2545__u2154_/* $VF was: spr╅⅔ */().spr_u00AC__u2583_/* $VF was: spr¬▃ */().spr_u2544__u2551_/* $VF was: spr╄║ */((boolean)i);
      }
   }

   public static boolean spr_u252A__u2154_/* $VF was: spr┪⅔ */(long i, sprwmca sprwmca) {
      Iterator iterator = sprwmca.getShapes().iterator();

      while (iterator.hasNext()) {
         IShape a;
         if ((a = (IShape)iterator.next()).getPlaceholder() != null && i == a.getPlaceholder().getIndex()) {
            return true;
         }
      }

      return false;
   }

   public boolean spr_u25CF__u2154_/* $VF was: spr●⅔ */() {
      return this.spr_u2517_;
   }

   public void spr_u222F__u2155_/* $VF was: spr∯⅕ */(float f, float f1, boolean i) throws Exception {
      float f2;
      float f3;
      float f15;
      if (i) {
         f2 = 1.0F / f;
         f3 = 1.0F / f1;
         f15 = f2;
      } else {
         f2 = this.spr_u2539__u2589_/* $VF was: spr┹▉ */().spr_u2020__u2153_/* $VF was: spr†⅓ */().spr_u222B__u00AC_/* $VF was: spr∫¬ */() / f;
         f3 = this.spr_u2539__u2589_/* $VF was: spr┹▉ */().spr_u2020__u2153_/* $VF was: spr†⅓ */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() / f1;
         f15 = f2;
      }

      float f4 = f15 > f3 ? f2 : f3;
      List list = new ArrayList();
      List list1 = new ArrayList();
      TextParagraphProperties[] a;
      int j = (a = this.spr_u2159__u2583_/* $VF was: spr⅙▃ */().spr_u2031_).length;

      int k;
      for (int l6 = k = 0; l6 < j; l6 = k) {
         TextParagraphProperties ax;
         PortionFormatEx portionformatex = (ax = a[k]).getDefaultTextRangeProperties();
         float f16 = ax.getDefaultTextRangeProperties().getFontHeight();
         k++;
         portionformatex.setFontHeight(f16 / f4);
      }

      int j2 = 0;
      for (int i7 = 0; i7 < this.spr_u250A__u3181_/* $VF was: spr┊ㆁ */().getCount(); i7 = ++j2) {
         sprnwba sprnwba = (sprnwba)this.spr_u250A__u3181_/* $VF was: spr┊ㆁ */().get(j2);
         k = 0;
         int k2 = 0;
         sprwmca ax = sprnwba.spr_u2585__u2153_/* $VF was: spr▅⅓ */();
         sprzlca sprzlca = sprnwba.spr_u2031__u2154_/* $VF was: spr‱⅔ */();

         int axx;
         for (int j7 = axx = 0; j7 < list.size(); j7 = ++axx) {
            if (((sprwmca)list.get(axx)).equals(ax)) {
               k = 1;
               break;
            }
         }

         int k7 = axx = 0;
         int l7;

         while (true) {
            if (k7 >= list1.size()) {
               l7 = k;
               break;
            }

            if (((sprzlca)list1.get(axx)).equals(sprzlca)) {
               k2 = 1;
               l7 = k;
               break;
            }

            k7 = ++axx;
         }

         if (l7 == 0) {
            list.add(ax);
         }

         if (k2 == 0) {
            list1.add(sprzlca);
         }

         if (k == 0) {
            TextParagraphProperties[] atextparagraphproperties2 = ax.spr_u201C_.spr_u2031_;
            int i1 = ax.spr_u201C_.spr_u2031_.length;

            int axxx;
            for (int i8 = axxx = 0; i8 < i1; i8 = ++axxx) {
               TextParagraphProperties axxxx;
               if ((axxxx = atextparagraphproperties2[axxx]) != null
                  && axxxx.getDefaultTextRangeProperties().getFontHeight() > f4 * 2.0F
                  && !Float.isNaN(axxxx.getDefaultTextRangeProperties().getFontHeight())) {
                  axxxx.getDefaultTextRangeProperties().setFontHeight(axxxx.getDefaultTextRangeProperties().getFontHeight() / f4);
               }
            }

            TextParagraphProperties[] atextparagraphproperties3 = ax.spr_u201D_.spr_u2031_;
            i1 = ax.spr_u201D_.spr_u2031_.length;

            for (int j8 = axxx = 0; j8 < i1; j8 = ++axxx) {
               TextParagraphProperties textparagraphproperties3;
               if ((textparagraphproperties3 = atextparagraphproperties3[axxx]) != null
                  && textparagraphproperties3.getDefaultTextRangeProperties().getFontHeight() > f4 * 2.0F
                  && !Float.isNaN(textparagraphproperties3.getDefaultTextRangeProperties().getFontHeight())) {
                  textparagraphproperties3.getDefaultTextRangeProperties()
                     .setFontHeight(textparagraphproperties3.getDefaultTextRangeProperties().getFontHeight() / f4);
               }
            }

            TextParagraphProperties[] atextparagraphproperties4 = ax.spr_u00A9_.spr_u2031_;
            i1 = ax.spr_u00A9_.spr_u2031_.length;

            for (int k8 = axxx = 0; k8 < i1; k8 = ++axxx) {
               TextParagraphProperties textparagraphproperties4;
               if ((textparagraphproperties4 = atextparagraphproperties4[axxx]) != null
                  && textparagraphproperties4.getDefaultTextRangeProperties().getFontHeight() > f4 * 2.0F
                  && !Float.isNaN(textparagraphproperties4.getDefaultTextRangeProperties().getFontHeight())) {
                  textparagraphproperties4.getDefaultTextRangeProperties()
                     .setFontHeight(textparagraphproperties4.getDefaultTextRangeProperties().getFontHeight() / f4);
               }
            }
         }

         for (int l8 = axx = 0; l8 < sprnwba.getShapes().getCount(); l8 = ++axx) {
            IShape ishape;
            if ((ishape = sprnwba.getShapes().get(axx)) instanceof IAutoShape) {
               IAutoShape iautoshape;
               if ((iautoshape = (IAutoShape)ishape).getTextFrame() != null) {
                  this.spr_u2525__u2154_/* $VF was: spr┥⅔ */(iautoshape.getTextFrame(), f4);
                  if (Float.isNaN(iautoshape.getTextFrame().getTextRange().getFormat().getFontHeight())) {
                     TextParagraphProperties[] atextparagraphproperties5;
                     int k3 = (atextparagraphproperties5 = iautoshape.getTextFrame().getTextStyle().spr_u2031_).length;

                     int k4;
                     for (int i10 = k4 = 0; i10 < k3; i10 = ++k4) {
                        TextParagraphProperties textparagraphproperties5;
                        if ((textparagraphproperties5 = atextparagraphproperties5[k4]) != null
                           && textparagraphproperties5.getDefaultTextRangeProperties().getFontHeight() > f4 * 2.0F
                           && !Float.isNaN(textparagraphproperties5.getDefaultTextRangeProperties().getFontHeight())) {
                           textparagraphproperties5.getDefaultTextRangeProperties()
                              .setFontHeight(textparagraphproperties5.getDefaultTextRangeProperties().getFontHeight() / f4);
                        }
                     }
                  }
               }
            } else if (!(ishape instanceof ITable)) {
               if (ishape instanceof sprolr) {
                  sprolr sprolr;
                  if ((sprolr = (sprolr)ishape).spr_u2023_ && sprolr.spr_uFE3B_ != null) {
                     this.spr_u257B__u2154_/* $VF was: spr╻⅔ */(sprolr.spr_uFE3B_, f2, f3, true);
                  }
               } else if (ishape instanceof GroupShape) {
                  this.spr_u257B__u2154_/* $VF was: spr╻⅔ */((GroupShape)ishape, f2, f3, false);
               }
            } else {
               ITable itable = (ITable)ishape;

               int i3;
               for (int i9 = i3 = 0; i9 < itable.getColumnsList().getCount(); i9 = i3) {
                  TableColumn tablecolumn = itable.getColumnsList().get(i3);
                  double d0 = itable.getColumnsList().get(i3).getWidth();
                  i3++;
                  tablecolumn.setWidth(d0 / f2);
               }

               for (int j9 = i3 = 0; j9 < itable.getTableRows().getCount(); j9 = ++i3) {
                  int k9 = 0;
                  itable.getTableRows().get(i3).setHeight(itable.getTableRows().get(i3).spr_u2587__u3027_/* $VF was: spr▇〧 */() / f3);

               for (int axxx = 0; k9 < itable.getColumnsList().getCount(); k9 = ++axxx) {
                     Cell axxxx = itable.get(k9, i3);
                     axxxx.setMarginBottom(itable.get(k9, i3).getMarginBottom() / f3);
                     axxxx.setMarginTop(itable.get(k9, i3).getMarginTop() / f3);
                     if (axxxx.spr_u252C__u2157_/* $VF was: spr┬⅗ */() == null) {
                        this.spr_u2525__u2154_/* $VF was: spr┥⅔ */(itable.get(k9, i3).getTextFrame(), f4);
                        if (Float.isNaN(itable.get(k9, i3).getTextFrame().getTextRange().getFormat().getFontHeight())) {
                           TextParagraphProperties[] axxxxx;
                           int l1 = (axxxxx = itable.get(axxx, i3).getTextFrame().getTextStyle().spr_u2031_).length;

                           int axxxxxx;
                           for (int l9 = axxxxxx = 0; l9 < l1; l9 = ++axxxxxx) {
                              TextParagraphProperties axxxxxxx;
                              if ((axxxxxxx = axxxxx[axxxxxx]) != null
                                 && axxxxxxx.getDefaultTextRangeProperties().getFontHeight() > f4 * 2.0F
                                 && !Float.isNaN(axxxxxxx.getDefaultTextRangeProperties().getFontHeight())) {
                                 axxxxxxx.getDefaultTextRangeProperties().setFontHeight(axxxxxxx.getDefaultTextRangeProperties().getFontHeight() / f4);
                              }
                           }
                        }
                     }
                  }
               }
            }

            if ((k != 0 || k2 != 0) && ishape.getPlaceholder() != null && ishape instanceof IAutoShape) {
               if (k2 == 0 && spr_u2517__u2155_/* $VF was: spr┗⅕ */(ishape.getPlaceholder().getIndex(), sprzlca)
                  || k == 0 && !spr_u252A__u2154_/* $VF was: spr┪⅔ */(ishape.getPlaceholder().getIndex(), ax)) {
                  float f7 = ishape.getLeft() / f2;
                  float f9 = ishape.getTop() / f3;
                  ishape.setWidth(ishape.getWidth() / f2);
                  ishape.setHeight(ishape.getHeight() / f3);
                  ishape.setLeft(f7);
                  ishape.setTop(f9);
               }
            } else {
               Shape shape = (Shape)ishape;
               float f8 = 0.0F;
               Shape shape1;
               if (this.spr_u244A_) {
                  f8 = 540.0F;
                  shape1 = shape;
               } else {
                  f8 = (float)(this.spr_u2539__u2589_/* $VF was: spr┹▉ */().spr_u201C_ / 12700L);
                  shape1 = shape;
               }

               float f10 = shape1.spr_u222F__u2540_/* $VF was: spr∯╀ */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
               float f11 = shape.spr_u222F__u2540_/* $VF was: spr∯╀ */().spr_u3181_();
               float f12 = f8 / 2.0F;
               float f13 = f11 + f10 / 2.0F;
               boolean flag2 = Math.abs(f12 - f13) <= 1.0F;
               shape.spr_u222F__u2540_/* $VF was: spr∯╀ */().spr_u25A0__u253F_/* $VF was: spr■┿ */(shape.spr_u222F__u2540_/* $VF was: spr∯╀ */().spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() / f2);
               float f14 = f8;
               float f5 = f1;
               if (i) {
                  if (this.spr_u2506__uFEFF__u2014_ != 0.0F) {
                     f5 = this.spr_u2506__uFEFF__u2014_;
                  } else {
                     f5 = f14 * f1;
                  }
               }

               float f6 = 0.0F;
               Shape shape2;
               if (flag2) {
                  f6 = f5 / 2.0F - shape.spr_u222F__u2540_/* $VF was: spr∯╀ */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() / f3 / 2.0F;
                  shape2 = shape;
               } else {
                  shape2 = shape;
                  f6 = shape.spr_u222F__u2540_/* $VF was: spr∯╀ */().spr_u3181_() + shape.spr_u222F__u2540_/* $VF was: spr∯╀ */().spr_u3181_() * (1.0F / (f14 / (f5 - f14)));
               }

               shape2.spr_u222F__u2540_/* $VF was: spr∯╀ */().spr_u2514__u253F_/* $VF was: spr└┿ */(f6);
               shape.spr_u222F__u2540_/* $VF was: spr∯╀ */().spr_u2339__u00AC_/* $VF was: spr⌹¬ */(shape.spr_u222F__u2540_/* $VF was: spr∯╀ */().spr_u222B__u00AC_/* $VF was: spr∫¬ */() / f2);
               shape.spr_u222F__u2540_/* $VF was: spr∯╀ */().spr_u2581__u2539_/* $VF was: spr▁┹ */(shape.spr_u222F__u2540_/* $VF was: spr∯╀ */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() / f3);
            }
         }

         if (k2 != 0) {
            boolean flag1 = false;
         } else {
            sprzlca sprzlcax = sprzlca;

            int l2;
            for (int j10 = l2 = 0; j10 < sprzlcax.getShapes().getCount(); j10 = ++l2) {
               IShape ishape2;
               IShape ishape3 = ishape2 = sprzlcax.getShapes().get(l2);
               ishape3.setLeft(ishape3.getLeft() / f2);
               ishape3.setTop(ishape3.getTop() / f3);
               ishape3.setWidth(ishape3.getWidth() / f2);
               ishape3.setHeight(ishape3.getHeight() / f3);
               if (ishape3 instanceof IAutoShape) {
                  IAutoShape iautoshape2;
                  if ((iautoshape2 = (IAutoShape)ishape2).getTextFrame() != null) {
                     iautoshape2.getTextFrame()
                        .getTextRange()
                        .getFormat()
                        .setFontHeight(iautoshape2.getTextFrame().getTextRange().getFormat().getFontHeight() / f4);
                     if (Float.isNaN(iautoshape2.getTextFrame().getTextRange().getFormat().getFontHeight())) {
                        TextParagraphProperties[] atextparagraphproperties7;
                        int i5 = (atextparagraphproperties7 = iautoshape2.getTextFrame().getTextStyle().spr_u2031_).length;

                        int k5;
                        for (int k11 = k5 = 0; k11 < i5; k11 = ++k5) {
                           TextParagraphProperties textparagraphproperties7;
                           if ((textparagraphproperties7 = atextparagraphproperties7[k5]) != null
                              && textparagraphproperties7.getDefaultTextRangeProperties().getFontHeight() > f4 * 2.0F
                              && !Float.isNaN(textparagraphproperties7.getDefaultTextRangeProperties().getFontHeight())) {
                              textparagraphproperties7.getDefaultTextRangeProperties()
                                 .setFontHeight(textparagraphproperties7.getDefaultTextRangeProperties().getFontHeight() / f4);
                           }
                        }
                     }
                  }
               } else if (ishape2 instanceof ITable) {
                  ITable itable2 = (ITable)ishape2;

                  int l3;
                  for (int k10 = l3 = 0; k10 < itable2.getColumnsList().getCount(); k10 = l3) {
                     TableColumn tablecolumn1 = itable2.getColumnsList().get(l3);
                     double d1 = itable2.getColumnsList().get(l3).getWidth();
                     l3++;
                     tablecolumn1.setWidth(d1 / f2);
                  }

                  for (int l10 = l3 = 0; l10 < itable2.getTableRows().getCount(); l10 = ++l3) {
                     int i11 = 0;
                     itable2.getTableRows().get(l3).setHeight(itable2.getTableRows().get(l3).getHeight() / f3);

                     for (int l4 = 0; i11 < itable2.getColumnsList().getCount(); i11 = ++l4) {
                        itable2.get(l4, l3)
                           .getTextFrame()
                           .getTextRange()
                           .getFormat()
                           .setFontHeight(itable2.get(l4, l3).getTextFrame().getTextRange().getFormat().getFontHeight() / f4);
                        if (Float.isNaN(itable2.get(l4, l3).getTextFrame().getTextRange().getFormat().getFontHeight())) {
                           TextParagraphProperties[] atextparagraphproperties9;
                           int i6 = (atextparagraphproperties9 = itable2.get(l4, l3).getTextFrame().getTextStyle().spr_u2031_).length;

                           int k6;
                           for (int j11 = k6 = 0; j11 < i6; j11 = ++k6) {
                              TextParagraphProperties textparagraphproperties9;
                              if ((textparagraphproperties9 = atextparagraphproperties9[k6]) != null
                                 && textparagraphproperties9.getDefaultTextRangeProperties().getFontHeight() > f4 * 2.0F
                                 && !Float.isNaN(textparagraphproperties9.getDefaultTextRangeProperties().getFontHeight())) {
                                 textparagraphproperties9.getDefaultTextRangeProperties()
                                    .setFontHeight(textparagraphproperties9.getDefaultTextRangeProperties().getFontHeight() / f4);
                              }
                           }
                        }
                     }
                  }
               }
            }
         }

         if (k != 0) {
            boolean flag = false;
         } else {
            for (int l11 = axx = 0; l11 < sprnwba.spr_u2585__u2153_/* $VF was: spr▅⅓ */().getShapes().getCount(); l11 = ++axx) {
               IShape ishape1;
               if ((ishape1 = sprnwba.spr_u2585__u2153_/* $VF was: spr▅⅓ */().getShapes().get(axx)).getPlaceholder() == null) {
                  ishape1.setLeft(ishape1.getLeft() / f2);
                  ishape1.setTop(ishape1.getTop() / f3);
                  ishape1.setWidth(ishape1.getWidth() / f2);
                  ishape1.setHeight(ishape1.getHeight() / f3);
               }

               if (ishape1 instanceof IAutoShape) {
                  IAutoShape iautoshape1;
                  if ((iautoshape1 = (IAutoShape)ishape1).getTextFrame() != null) {
                     this.spr_u2525__u2154_/* $VF was: spr┥⅔ */(iautoshape1.getTextFrame(), f4);
                     if (Float.isNaN(iautoshape1.getTextFrame().getTextRange().getFormat().getFontHeight())) {
                        TextParagraphProperties[] atextparagraphproperties6;
                        int j4 = (atextparagraphproperties6 = iautoshape1.getTextFrame().getTextStyle().spr_u2031_).length;

                        int j5;
                        for (int i13 = j5 = 0; i13 < j4; i13 = ++j5) {
                           TextParagraphProperties textparagraphproperties6;
                           if ((textparagraphproperties6 = atextparagraphproperties6[j5]) != null
                              && textparagraphproperties6.getDefaultTextRangeProperties().getFontHeight() > f4 * 2.0F
                              && !Float.isNaN(textparagraphproperties6.getDefaultTextRangeProperties().getFontHeight())) {
                              textparagraphproperties6.getDefaultTextRangeProperties()
                                 .setFontHeight(textparagraphproperties6.getDefaultTextRangeProperties().getFontHeight() / f4);
                           }
                        }
                     }
                  }
               } else if (ishape1 instanceof ITable) {
                  ITable itable1 = (ITable)ishape1;

                  int j3;
                  for (int i12 = j3 = 0; i12 < itable1.getColumnsList().getCount(); i12 = j3) {
                     TableColumn tablecolumn2 = itable1.getColumnsList().get(j3);
                     double d2 = itable1.getColumnsList().get(j3).getWidth();
                     j3++;
                     tablecolumn2.setWidth(d2 / f2);
                  }

                  for (int j12 = j3 = 0; j12 < itable1.getTableRows().getCount(); j12 = ++j3) {
                     int k12 = 0;
                     itable1.getTableRows().get(j3).setHeight(itable1.getTableRows().get(j3).getHeight() / f3);

                     for (int i4 = 0; k12 < itable1.getColumnsList().getCount(); k12 = ++i4) {
                        itable1.get(i4, j3)
                           .getTextFrame()
                           .getTextRange()
                           .getFormat()
                           .setFontHeight(itable1.get(i4, j3).getTextFrame().getTextRange().getFormat().getFontHeight() / f4);
                        if (Float.isNaN(itable1.get(i4, j3).getTextFrame().getTextRange().getFormat().getFontHeight())) {
                           TextParagraphProperties[] atextparagraphproperties8;
                           int l5 = (atextparagraphproperties8 = itable1.get(i4, j3).getTextFrame().getTextStyle().spr_u2031_).length;

                           int j6;
                           for (int l12 = j6 = 0; l12 < l5; l12 = ++j6) {
                              TextParagraphProperties textparagraphproperties8;
                              if ((textparagraphproperties8 = atextparagraphproperties8[j6]) != null
                                 && textparagraphproperties8.getDefaultTextRangeProperties().getFontHeight() > f4 * 2.0F
                                 && !Float.isNaN(textparagraphproperties8.getDefaultTextRangeProperties().getFontHeight())) {
                                 textparagraphproperties8.getDefaultTextRangeProperties()
                                    .setFontHeight(textparagraphproperties8.getDefaultTextRangeProperties().getFontHeight() / f4);
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   public sprfkca spr_u257E__u2154_/* $VF was: spr╾⅔ */() {
      return this.spr_u2021_;
   }

   public void spr_u25D1__u2154_/* $VF was: spr◑⅔ */(boolean i) {
      this.spr_u2510_ = (boolean)i;
   }

   public void spr_u2518__u2154_/* $VF was: spr┘⅔ */(boolean i) {
      this.spr_u258F__uFEFF__u2014_ = (boolean)i;
   }

   public static void spr_u00B6__u251F_/* $VF was: spr¶┟ */(String s) {
      sprigp.spr_u232C__u2527_/* $VF was: spr⌬┧ */().spr_u00B6__u251F_/* $VF was: spr¶┟ */(s);
   }

   public void spr_u2534__u2155_/* $VF was: spr┴⅕ */(String s, sprduz sprduz) throws sprcqq {
      sprgfja sprgfja = new sprgfja(s, 2, 2);

      try {
         this.spr_u222B__u2154_/* $VF was: spr∫⅔ */(sprgfja, sprduz);
      } finally {
         if (sprgfja != null) {
            sprgfja.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
         }
      }
   }

   public sprmlba spr_u224C__u2155_/* $VF was: spr≌⅕ */() {
      return this.spr_u2522_;
   }

   public void spr_u2522__u2155_/* $VF was: spr┢⅕ */(float f, float f1) {
      float f2 = f / 12700.0F;
      float f3 = f1 / 12700.0F;

      try {
         this.spr_u21A0__u2155_/* $VF was: spr↠⅕ */(f3, true);
         this.spr_u222F__u2155_/* $VF was: spr∯⅕ */(f2 / f3, f2 / f3, true);
      } catch (Exception exception) {
         exception.printStackTrace();
      }
   }

   public SlideCollection spr_u250A__u3181_/* $VF was: spr┊ㆁ */() {
      return this.spr_u00B6_;
   }

   public long spr_u201D_/* $VF was: spr” */() {
      return this.spr_u2328_;
   }

   public String[] spr_u00A9__u2155_/* $VF was: spr©⅕ */() {
      return this.spr_u2584_;
   }

   public void spr_u2536__u2155_/* $VF was: spr┶⅕ */(SaveToPdfOption savetopdfoption) {
      this.spr_u2046_ = savetopdfoption;
   }

   public void spr_u2585__u2154_/* $VF was: spr▅⅔ */(String s, String s1, PortionFormatEx portionformatex) {
      int a;
      for (int j = a = 0; j < this.spr_u00B6_.getCount(); j = a) {
         ISlide islide = this.spr_u00B6_.get(a);
         a++;
         islide.getReplaceAndFormatText(s, s1, portionformatex);
      }
   }

   public long spr_u233C__u2154_/* $VF was: spr⌼⅔ */() {
      synchronized (this) {
         return this.spr_u2030_++;
      }
   }

   public boolean spr_u2519__u2153_/* $VF was: spr┙⅓ */() {
      return this.spr_u258F__uFEFF__u2014_;
   }

   public boolean spr_u2591__u3181_/* $VF was: spr░ㆁ */() {
      return this.spr_u21C6_ != null;
   }

   public ActiveSlide spr_u2512__u2153_/* $VF was: spr┒⅓ */(ActiveSlide activeslide, ActiveSlide activeslide1) throws Exception {
      sprdpz a = new sprdpz(null, null);
      a.spr_u2020_ = sproqz.spr_u203C_;
      activeslide.spr_u232C__u2153_/* $VF was: spr⌬⅓ */(a);
      activeslide.spr_u203B__u2591_/* $VF was: spr※░ */().spr_u254B__u253A_/* $VF was: spr╋┺ */();

      Iterator ax;
      for (Iterator iterator7 = ax = a.spr_u201D_.iterator(); iterator7.hasNext(); iterator7 = ax) {
         sprnyja sprnyja = (sprnyja)ax.next();
         this.spr_u233B_.spr_u2533__u3027_/* $VF was: spr┳〧 */((sprlzia)sprnyja.getKey(), activeslide.getPresentation().spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u233B_);
      }

      String s9 = sprfke.spr_u2156__u201C_/* $VF was: spr⅖“ */("aT.M\u0018V\"^.e0\n6\u00143W'");
      Object[] aobject1 = new Object[1];
      boolean flag1 = true;
      aobject1[0] = this.spr_u2544__u2591_/* $VF was: spr╄░ */();
      spryfz spryfzxxxxx = new spryfz(sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s9, aobject1));
      spryfzxxxxx.spr_u00B6_ = new sprnxy(this.spr_u2595__uFEFF__u2014_);
      sprqkz.spr_u2153__u2591_/* $VF was: spr⅓░ */((spryfzxxxxx.spr_u00B6_.spr_u00AE_ = spryfzxxxxx).spr_u00B6_, activeslide.spr_u203B__u2591_/* $VF was: spr※░ */());
      sprqkz sprqkz = activeslide.spr_u203B__u2591_/* $VF was: spr※░ */().spr_u2046_;
      activeslide.spr_u203B__u2591_/* $VF was: spr※░ */().spr_u322F__u20E0__u253B_/* $VF was: spr㈯⃠┻ */().spr_u222D__u2590_/* $VF was: spr∭▐ */();
      spr_u2155__u2154_/* $VF was: spr⅕⅔ */(activeslide.spr_u203B__u2591_/* $VF was: spr※░ */());
      sprpcz sprpcz = activeslide.spr_u203B__u2591_/* $VF was: spr※░ */().spr_u322F__u20E0__u253B_/* $VF was: spr㈯⃠┻ */();
      spralq spralq = new spralq();
      spralq spralqx = new spralq();
      sprwvn sprwvn = new sprwvn();
      spryfz axx = sprqkz.spr_u257B__u2591_/* $VF was: spr╻░ */(sprqkz.spr_u2547__u2591_/* $VF was: spr╇░ */(activeslide.spr_u203B__u2591_/* $VF was: spr※░ */().spr_u00AE_.spr_u2018_));
      if (activeslide instanceof sprzlca && activeslide1 != null && activeslide1 instanceof sprwmca) {
         sprzlca axxx;
         String s = (axxx = (sprzlca)activeslide).spr_u2585__u2153_/* $VF was: spr▅⅓ */().spr_u203B__u2591_/* $VF was: spr※░ */().spr_u00AE_.spr_u2018_;
         String s1 = ((sprwmca)activeslide1).spr_u203B__u2591_/* $VF was: spr※░ */().spr_u00AE_.spr_u2018_;
         spralqx.put(s, s1);
      }

      spralq.put(axx, axx);
      String s3 = sprqkz.spr_u2547__u2591_/* $VF was: spr╇░ */(spryfzxxxxx.spr_u2018_);
      spralqx.put(axx.spr_u2018_, s3);
      spr_u2514__u2154_/* $VF was: spr└⅔ */(sprqkz, activeslide.spr_u203B__u2591_/* $VF was: spr※░ */().spr_u322F__u20E0__u253B_/* $VF was: spr㈯⃠┻ */(), spr_u253B_, spralq);
      Iterator iterator1 = spralq.keySet().iterator();

      label299:
      while (true) {
         for (Iterator iterator5 = iterator1; iterator5.hasNext(); iterator5 = iterator1) {
            spryfz spryfzxx;
            if ((spryfzxx = (spryfz)iterator1.next()).spr_u2020_ == null) {
               long i = spryfzxx.spr_u25CD__u2501_/* $VF was: spr◍━ */();
               spryfz spryfzxxx = null;
               if (i >= 0L && spryfzxx.spr_u00B6_ == null && spryfzxx.spr_u2020_ == null && !spr_uFEFF__u2014_.spr_u2444__u00A9_/* $VF was: spr⑄© */(spryfzxx.spr_u201C_)) {
                  if (spryfzxx.spr_u2026_ == null) {
                     spryfzxx.spr_u2592__u2590_/* $VF was: spr▒▐ */(sprqkz.spr_u246B_);
                  }

                  Iterator iterator3 = this.spr_u2595__uFEFF__u2014_.spr_u2509_.values().iterator();

                  while (iterator3.hasNext()) {
                     spryfz spryfzxxxx;
                     if ((spryfzxxxx = (spryfz)iterator3.next()).spr_u00B6_ == null
                        && spryfzxxxx.spr_u25CD__u2501_/* $VF was: spr◍━ */() == i
                        && sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(spryfzxxxx.spr_u201C_, spryfzxx.spr_u201C_)
                        && spryfzxxxx.spr_u252F__u2013_/* $VF was: spr┯– */() == spryfzxx.spr_u252F__u2013_/* $VF was: spr┯– */()) {
                        if (spryfzxxxx.spr_u2026_ == null) {
                           spryfzxxxx.spr_u2592__u2590_/* $VF was: spr▒▐ */(this.spr_u2595__uFEFF__u2014_.spr_u246B_);
                        }

                        int axxx;
                        int l1;
                        int k1 = axxx = 0;

                        while (true) {
                           if (k1 >= spryfzxxxx.spr_u2026_.length) {
                              l1 = axxx;
                              break;
                           }

                           if (spryfzxxxx.spr_u2026_[axxx] != spryfzxx.spr_u2026_[axxx]) {
                              l1 = axxx;
                              break;
                           }

                           k1 = ++axxx;
                        }

                        if (l1 == spryfzxxxx.spr_u2026_.length) {
                           spryfzxxx = spryfzxxxx;
                           break;
                        }
                     }
                  }
               } else if (spryfzxx.spr_u00B6_ != null) {
                  spryfz spryfzxxxx;
                  if (spryfzxx.spr_u201D_ instanceof Theme) {
                     ((MasterTheme)spryfzxx.spr_u201D_).spr_u232C__u2156_/* $VF was: spr⌬⅖ */();
                     spryfzxxxx = spryfzxx;
                  } else if (spryfzxx.spr_u201D_ instanceof sprlnca) {
                     spryfzxxxx = spryfzxx;
                  } else if (spryfzxx.spr_u201D_ instanceof TagCollection) {
                     spryfzxxxx = spryfzxx;
                  } else if ("application/vnd.openxmlformats-officedocument.vmlDrawing".equals(spryfzxx.spr_u201C_)) {
                     spryfzxxxx = spryfzxx;
                  } else if ("application/vnd.openxmlformats-officedocument.drawingml.chart+xml".equals(spryfzxx.spr_u201C_)) {
                     spryfzxxxx = spryfzxx;
                  } else if (spryfzxx.spr_u201D_ instanceof OleObjectProperties) {
                     spryfzxxxx = spryfzxx;
                  } else if ("application/vnd.ms-office.drawingml.diagramDrawing+xml".equals(spryfzxx.spr_u201C_)) {
                     spryfzxxxx = spryfzxx;
                  } else if ("application/vnd.openxmlformats-officedocument.drawingml.diagramColors+xml".equals(spryfzxx.spr_u201C_)) {
                     spryfzxxxx = spryfzxx;
                  } else if ("application/vnd.openxmlformats-officedocument.drawingml.diagramStyle+xml".equals(spryfzxx.spr_u201C_)) {
                     spryfzxxxx = spryfzxx;
                  } else if ("application/vnd.openxmlformats-officedocument.drawingml.diagramLayout+xml".equals(spryfzxx.spr_u201C_)) {
                     spryfzxxxx = spryfzxx;
                  } else if ("application/vnd.openxmlformats-officedocument.drawingml.diagramData+xml".equals(spryfzxx.spr_u201C_)) {
                     spryfzxxxx = spryfzxx;
                  } else if ("application/vnd.openxmlformats-officedocument.themeOverride+xml".equals(spryfzxx.spr_u201C_)) {
                     spryfzxxxx = spryfzxx;
                  } else if ("application/vnd.openxmlformats-officedocument.drawingml.chartshapes+xml".equals(spryfzxx.spr_u201C_)) {
                     spryfzxxxx = spryfzxx;
                  } else if ("application/vnd.ms-office.activeX+xml".equals(spryfzxx.spr_u201C_)) {
                     spryfzxxxx = spryfzxx;
                  } else if (spryfzxx.spr_u201C_.equals("application/vnd.ms-office.chartcolorstyle+xml")) {
                     spryfzxxxx = spryfzxx;
                  } else if (spryfzxx.spr_u201C_.equals("application/vnd.ms-office.chartstyle+xml")) {
                     spryfzxxxx = spryfzxx;
                  } else {
                     if (spryfzxx.spr_u201C_.equals("application/vnd.ms-powerpoint.comments+xml")) {
                     }

                     spryfzxxxx = spryfzxx;
                  }

                  spryfzxxxx.spr_u00B6_.spr_u254B__u253A_/* $VF was: spr╋┺ */();
                  sprpdja sprpdja = new sprpdja();
                  sprgmga sprgmga = new sprgmga(sprpdja, sprszca.spr_u2517__u2536_/* $VF was: spr┗┶ */());
                  spryfzxx.spr_u00B6_.spr_u2589__u253A_/* $VF was: spr▉┺ */(sprgmga);
                  sprgmga.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
                  spryfzxx.spr_u2026_ = sprpdja.spr_u2584__u222B_/* $VF was: spr▄∫ */();
               }

               if (spryfzxxx != null) {
                  spralqx.put(spryfzxx.spr_u2018_, spryfzxxx.spr_u2018_);
               } else {
                  int k;
                  if ((k = sprraia.spr_u3020__u21C6__uFEFF__u2014_/* $VF was: spr〠⇆﻿— */(spryfzxx.spr_u2018_, spr_u21AE_)) < 0 || spryfzxx.spr_u2018_.charAt(k) == '/') {
                     k = spryfzxx.spr_u2018_.length();
                  }

                  String s5 = spryfzxx.spr_u2018_.substring(k--);
                  int i2 = k;

                  while (i2 >= 0 && spryfzxx.spr_u2018_.charAt(k) >= '0' && spryfzxx.spr_u2018_.charAt(k) <= '9') {
                     i2 = --k;
                  }

                  String s7 = spryfzxx.spr_u2018_.substring(0, 0 + k + 1);
                  k = 1;

                  String s2;
                  do {
                     StringBuilder stringbuilder = new StringBuilder().insert(0, s7).append(k).append(s5);
                     k++;
                     s2 = stringbuilder.toString();
                  } while (this.spr_u2595__uFEFF__u2014_.spr_u2509_.containsKey(s2));

                  if (spryfzxx.spr_u2026_ == null) {
                     spryfzxx.spr_u2592__u2590_/* $VF was: spr▒▐ */(sprqkz.spr_u246B_);
                  }

                  spryfzxxx = new spryfz(s2, spryfzxx.spr_u2026_);
                  spryfzxxx.spr_u203C_ = spryfzxx.spr_u203C_;
                  spryfzxxx.spr_u201C_ = spryfzxx.spr_u201C_;
                  this.spr_u2595__uFEFF__u2014_.spr_u2509_.put(s2, spryfzxxx);
                  spralqx.put(spryfzxx.spr_u2018_, s2);
                  spralqx.put(sprqkz.spr_u2547__u2591_/* $VF was: spr╇░ */(spryfzxx.spr_u2018_), sprqkz.spr_u2547__u2591_/* $VF was: spr╇░ */(s2));
                  if (spryfzxx.spr_u00B6_ != null) {
                     spreiia spreiia = sprriia.spr_u233E__u2022_/* $VF was: spr⌾• */(spryfzxx.spr_u00B6_).spr_u2520__u2242__uFEFF__u2014_/* $VF was: spr┠≂﻿— */(52, null, spr_u2122_, null);
                     Object[] aobject = new Object[1];
                     boolean flag = true;
                     aobject[0] = this.spr_u2595__uFEFF__u2014_;
                     spryfzxxx.spr_u00B6_ = (sprkyq)spreiia.spr_u222F__u2242__uFEFF__u2014_/* $VF was: spr∯≂﻿— */(aobject);
                     this.spr_u2595__uFEFF__u2014_.spr_u253D__u2591_/* $VF was: spr┽░ */(spryfzxxx.spr_u00B6_, s2, spryfzxx.spr_u00B6_.spr_uFEFF__u2014_, spryfzxx.spr_u00B6_.spr_u224B_, spryfzxx.spr_u00B6_.spr_u201C_, false);
                     spryfzxxx.spr_u00B6_.spr_u201C_ = spryfzxx.spr_u00B6_.spr_u201C_;
                     sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, spryfzxxx);
                  }
               }

               if (!(spryfzxx.spr_u201D_ instanceof sprrar)) {
                  if (spryfzxx.spr_u201D_ instanceof VideoData && !this.spr_u251A_.spr_u2440__u2516_/* $VF was: spr⑀┖ */(spryfzxxx.spr_u2018_)) {
                     this.spr_u251A_.spr_u2517__u3004_/* $VF was: spr┗〄 */(new VideoData(spryfzxxx, this.spr_u2595__uFEFF__u2014_));
                  }
               } else if (!this.spr_u258A__uFEFF__u2014_.spr_u2440__u2516_/* $VF was: spr⑀┖ */(spryfzxxx.spr_u2018_)) {
                  int l = 1;
                  int j2 = l;
                  Iterator iterator4 = this.spr_u258A__uFEFF__u2014_.iterator();

                  while (true) {
                     if (iterator4.hasNext()) {
                        sprrar sprrar;
                        if ((sprrar = (sprrar)iterator4.next()).spr_u2541__u2539_/* $VF was: spr╁┹ */() != spryfzxxx.spr_u2026_) {
                           continue;
                        }

                        j2 = 0;
                        spralqx.put(spryfzxx.spr_u2018_, sprrar.spr_u25D1__u2539_/* $VF was: spr◑┹ */());
                        spralqx.put(sprqkz.spr_u2547__u2591_/* $VF was: spr╇░ */(spryfzxx.spr_u2018_), sprqkz.spr_u2547__u2591_/* $VF was: spr╇░ */(sprrar.spr_u25D1__u2539_/* $VF was: spr◑┹ */()));
                        this.spr_u2595__uFEFF__u2014_.spr_u2509_.remove(spryfzxxx.spr_u2018_);
                        break;
                     }

                     j2 = l;
                     break;
                  }

                  if (j2 != 0) {
                     this.spr_u258A__uFEFF__u2014_.spr_uFEFF__u2014__u3020_/* $VF was: spr﻿—〠 */(new sprrar(spryfzxxx, this.spr_u2595__uFEFF__u2014_));
                  }
               }

               if (spryfzxx.spr_u201D_ instanceof sprfrca && !this.spr_u232D_.spr_u2440__u2516_/* $VF was: spr⑀┖ */(spryfzxxx.spr_u2018_)) {
                  this.spr_u232D_.spr_u257B__u2153_/* $VF was: spr╻⅓ */(new sprfrca(spryfzxxx, this.spr_u2595__uFEFF__u2014_));
               }
               continue label299;
            }
         }

         Iterator iterator6 = iterator1 = spralq.keySet().iterator();

         while (iterator6.hasNext()) {
            spryfz spryfzxx;
            if ((spryfzxx = (spryfz)iterator1.next()).spr_u2020_ == null) {
               iterator6 = iterator1;
            } else {
               String s4;
               if ((s4 = (String)spralqx.get(spryfzxx.spr_u2018_)) == null) {
                  iterator6 = iterator1;
               } else {
                  spryfz axxx = new spryfz(s4);
                  axxx.spr_u2020_ = new sprpcz(spryfzxx.spr_u2020_);
                  axxx.spr_u201C_ = "application/vnd.openxmlformats-package.relationships+xml";
                  Iterator iterator2 = axxx.spr_u2020_.spr_u2018_.spr_u2517__u251F_/* $VF was: spr┗┟ */().iterator();

                  label211:
                  while (true) {
                     iterator6 = iterator2;

                     while (iterator6.hasNext()) {
                        spredz spredz;
                        if ((spredz = (spredz)iterator2.next()).spr_u2586__u258F_/* $VF was: spr▆▏ */() == TriState.TRUE) {
                           iterator6 = iterator2;
                        } else if (spredz.spr_u2583_/* $VF was: spr▃ */().equals("http://schemas.openxmlformats.org/officeDocument/2006/relationships/slide")
                           && spredz.spr_u2504__u21C7_/* $VF was: spr┄⇇ */() != null
                           && spredz.spr_u2504__u21C7_/* $VF was: spr┄⇇ */().lastIndexOf(sprtkk.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0019Y\u0003Q\u000f")) >= 0) {
                           int i1 = spredz.spr_u2504__u21C7_/* $VF was: spr┄⇇ */().indexOf(".");
                           int j1 = spredz.spr_u2504__u21C7_/* $VF was: spr┄⇇ */().lastIndexOf(sprfke.spr_u2156__u201C_/* $VF was: spr⅖“ */("8V\"^."));
                           String s8 = spredz.spr_u2504__u21C7_/* $VF was: spr┄⇇ */().substring(j1 + 5, i1);

                           try {
                              if (Integer.parseInt(s8) >= this.spr_u250A__u3181_/* $VF was: spr┊ㆁ */().getCount()) {
                                 spredz.spr_u2326__u2542_/* $VF was: spr⌦╂ */(
                                    new StringBuilder()
                                       .insert(0, sprtkk.spr_u2156__u201C_/* $VF was: spr⅖“ */("EE\u001aAEF\u0006\\\u000eP\u0019\u001a\u0019Y\u0003Q\u000f"))
                                       .append(this.spr_u250A__u3181_/* $VF was: spr┊ㆁ */().getCount() - 1)
                                       .append(sprfke.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00143W'"))
                                       .toString()
                                 );
                              }
                              continue label211;
                           } catch (sprcqq sprcqq) {
                              iterator6 = iterator2;
                           }
                        } else {
                           String s6;
                           if ((s6 = (String)spralqx.get(spredz.spr_u2504__u21C7_/* $VF was: spr┄⇇ */())) == null) {
                              s6 = "*";
                           }

                           spredz.spr_u2326__u2542_/* $VF was: spr⌦╂ */(s6);
                           iterator6 = iterator2;
                        }
                     }

                     this.spr_u2595__uFEFF__u2014_.spr_u2509_.put(axxx.spr_u2018_, axxx);
                     iterator6 = iterator1;
                     break;
                  }
               }
            }
         }

         for (Object spryfzObject : sprwvn) {
            spryfz spryfzxx = (spryfz)spryfzObject;
            spryfz spryfzx;
            if ((spryfzx = this.spr_u2595__uFEFF__u2014_.spr_u257B__u2591_/* $VF was: spr╻░ */(sprqkz.spr_u2547__u2591_/* $VF was: spr╇░ */(spryfzxx.spr_u2018_))) != null) {
               spryfzxx.spr_u00B6_.spr_u2328__u253B_/* $VF was: spr⌨┻ */(spryfzx.spr_u2020_);
               spryfzxx.spr_u00B6_.spr_u2515__u253B_/* $VF was: spr┕┻ */();
               spryfzxx.spr_u00B6_.spr_u215B__u253A_/* $VF was: spr⅛┺ */();
            }

            switch (spr_uFE3B_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(spryfzxx.spr_u201C_)) {
               case 0:
                  new TagCollection(spryfzxx.spr_u00B6_);
            }
         }

         spryfzxxxxx.spr_u00B6_.spr_u2022_ = this.spr_u2595__uFEFF__u2014_.spr_u257B__u2591_/* $VF was: spr╻░ */(s3).spr_u2020_;
         spryfzxxxxx.spr_u00B6_.spr_u2515__u253B_/* $VF was: spr┕┻ */();
         spryfzxxxxx.spr_u00B6_.spr_u215B__u253A_/* $VF was: spr⅛┺ */();
         this.spr_u2595__uFEFF__u2014_.spr_u2509_.put(spryfzxxxxx.spr_u2018_, spryfzxxxxx);
         ActiveSlide activeslide2 = this.spr_uFE34__u2155_/* $VF was: spr︴⅕ */(activeslide, spryfzxxxxx);
         this.spr_u2578__u2154_/* $VF was: spr╸⅔ */(activeslide, activeslide2);
         return activeslide2;
      }
   }

   public static void spr_u2156__u2153_/* $VF was: spr⅖⅓ */(sprmia sprmia, sprypaa sprypaa) {
      int j;
      label33: {
         int i;
         i = 0;
         label32:
         if (sprmia != null) {
            try {
               i = sprmia.spr_u250A__u2122_/* $VF was: spr┊™ */(sprypaa) == sprwvaa.spr_u201D_ ? 1 : 0;
            } catch (sprcqq sprcqq) {
               spraqaa.spr_u232C__u25A4_/* $VF was: spr⌬▤ */(sprcqq);
               break label32;
            }

            j = i;
            break label33;
         }

         j = i;
      }

      if (j != 0) {
         try {
            throw new sprpjba(sprypaa);
         } catch (sprpjba sprpjba) {
            sprpjba.printStackTrace();
         }
      }
   }

   public void spr_u222B__u2154_/* $VF was: spr∫⅔ */(spreen spreen, sprduz sprduz) throws sprcqq {
      this.spr_u2446__u2155_/* $VF was: spr⑆⅕ */(spreen, sprfaca.spr_u00B6_, sprduz);
   }

   private /* synthetic */ void spr_u2502__u2154_(String familyName, String styleName, sprhfr elem) {
      sprfzo a;
      String a2 = this.spr_u2529_.spr_u25A0__u250E_();
      String a3 = "http://schemas.openxmlformats.org/officeDocument/2006/relationships";
      String a4 = "";
      spreen a5 = null;
      byte[] a6 = null;
      byte[] a7 = null;
      a4 = elem.spr_u258B__u253B_("id", a3);
      try {
         sprrbca sprrbca2 = this;
         a5 = sprrbca2.spr_u2595__uFEFF__u2014_.spr_u2504__u2591_(sprrbca2.spr_u2449__uFEFF__u2014_.spr_u322F__u20E0__u253B_().spr_u251A_(a4).spr_u2504__u21C7_());
         if (a5 == null) return;
         a6 = new byte[(int)a5.spr_u2031__u2013_()];
         spreen spreen2 = a5;
         spreen2.spr_u2586__u00AC_(a6, 0, (int)spreen2.spr_u2031__u2013_());
         a7 = sprrhp.spr_u00B6__u2526_(a6);
         if (a7 == null) return;
         sprjzo a8 = new sprjzo();
         a = a8.spr_u322E__u20DE__u251C_(a7, familyName);
         if (!(a.spr_u2534__u00AE_() instanceof sprxgp)) {
            sprzpr a9 = new sprzpr(false);
            spreen a10 = a.spr_u2534__u00AE_().spr_u21C7__u251F_();
            sprzpr sprzpr2 = a9;
            sprzpr sprzpr3 = a9;
            sprzpr2.spr_u00AE_ = new sprmzo(a10);
            sprzpr2.spr_u2539__u2540_();
            a10.spr_u222C__uFEFF__u2014_();
            if (!sprzpr2.spr_u2023_.spr_u215F__u00AC_("loca") || !a9.spr_u2023_.spr_u215F__u00AC_("glyf")) {
               return;
            }
         }
      }
      catch (Exception a11) {
         // empty catch block
         return;
      }
      {
         if (a.spr_u2543__u250E_() != familyName) {
            spralq spralq2 = sprgpaa.spr_u2020_;
            synchronized (spralq2) {
               sprgpaa.spr_u2020_.put(new StringBuilder().insert(0, familyName).append("_").append(styleName).toString(), a.spr_u2543__u250E_());
            }
         }
         sprigp.spr_u232C__u2527_().spr_u2543__u251F_(a7);
         return;
      }
   }

   private /* synthetic */ void spr_u2022__u2155_() throws sprcqq {
      spreen a = null;
      spredz a2;
      sprrbca sprrbca2;
      sprvkja a3;
      sprphja sprphja2;
      sprlfja a4;
      sprphja a5 = this.spr_u2539__u2589_().spr_u2020__u2153_();
      sprlfja sprlfja2 = a4 = a5.spr_u222B__u00AC_() > a5.spr_u2525__uFEFF__u2014_() ? new sprlfja(256, (int)Math.ceil(256.0f * a5.spr_u2525__uFEFF__u2014_() / a5.spr_u222B__u00AC_())) : new sprlfja((int)Math.ceil(256.0f * a5.spr_u222B__u00AC_() / a5.spr_u2525__uFEFF__u2014_()), 256);
      if (this.spr_u250A__u3181_().getCount() > 0) {
         ((sprnwba)this.spr_u00B6_.get((int)0)).spr_u2019_ = true;
         a3 = spresca.spr_u2527__u2158_(this.spr_u250A__u3181_().get(0), sprnwba.class).spr_u2153__u3028_(a4);
         ((sprnwba)this.spr_u00B6_.get((int)0)).spr_u2019_ = false;
         sprrbca2 = this;
      } else {
         a3 = new sprvkja(a4.spr_u222B__u00AC_(), a4.spr_u2525__uFEFF__u2014_());
         a3.spr_u215F__u2517_(96.0f, 96.0f);
         sprfrja sprfrja2 = sprfrja.spr_u222C__u2339__uFEFF__u2014_(a3);
         sprrbca2 = this;
         sprfrja2.spr_u2513__u2122_(sprimja.spr_u252C__u25A1_(), 0, 0, a4.spr_u222B__u00AC_(), a4.spr_u2525__uFEFF__u2014_());
      }
      sprrbca2.spr_u2595__uFEFF__u2014_.spr_u00AC_.spr_u2444__u2590_(sprtkk.spr_u2156__u201C_("\u001e]\u001fX\b[\u000b\\\u0006"));
      sprrbca sprrbca3 = this;
      a2 = sprrbca3.spr_u2595__uFEFF__u2014_.spr_u00AC_.spr_u2533__u2590_(spr_u201D_, spr_u2591_);
      spryfz a6 = sprrbca3.spr_u2595__uFEFF__u2014_.spr_u257B__u2591_(spr_u2591_);
      if (a6 == null) {
         a6 = new spryfz(spr_u2591_);
         a6.spr_u201C_ = "image/jpeg";
         this.spr_u2595__uFEFF__u2014_.spr_u2586__u2591_(a6);
      }
      sprpdja sprpdja2 = new sprpdja();
      sprpdja v4 = sprpdja2;
      a3.spr_u2154__u233A__uFEFF__u2014_(v4, sprclja.spr_u06E9__u233A__uFEFF__u2014_());
      a6.spr_u2026_ = v4.spr_u2584__u222B_();
   }

   private static /* synthetic */ void spr_u258B__u2154_(sprqkz _package, sprpcz rels, spralq found) throws Exception {
      Iterator a = rels.iterator();
      block0: while (true) {
         Iterator iterator = a;
         while (iterator.hasNext()) {
            spryfz spryfz2;
            spryfz a2 = null;
            block9: {
               block8: {
                  block7: {
                     spredz a3 = (spredz)((sprnyja)a.next()).getValue();
                     if (!a3.spr_u203B__u2590_() && rels.spr_u258A__u2590_().containsKey(a3.spr_u2583_())) {
                        iterator = a;
                        continue;
                     }
                     if (a3.spr_u2586__u258F_() == TriState.TRUE) {
                        iterator = a;
                        continue;
                     }
                     spryfz a4 = _package.spr_u257B__u2591_(a3.spr_u2504__u21C7_());
                     if (a4 == null) continue block0;
                     if (found.containsKey(a4)) {
                        iterator = a;
                        continue;
                     }
                     spryfz spryfz3 = a4;
                     found.put(spryfz3, spryfz3);
                     String a5 = sprqkz.spr_u2547__u2591_(a4.spr_u2018_);
                     spryfz spryfz4 = _package.spr_u257B__u2591_(a5);
                     if (a4.spr_u00B6_ == null) break block7;
                     spryfz spryfz5 = a4;
                     spryfz5.spr_u00B6_.spr_u254B__u253A_();
                     a2 = _package.spr_u257B__u2591_(a5);
                     if (spryfz5.spr_u00B6_.spr_u322F__u20E0__u253B_() != null) {
                        spryfz spryfz6 = a4;
                        spryfz6.spr_u00B6_.spr_u322F__u20E0__u253B_().spr_u222D__u2590_();
                        sprrbca.spr_u2155__u2154_(spryfz6.spr_u00B6_);
                     }
                     if (a2 != null || a4.spr_u00B6_.spr_u2022_ == null || !a4.spr_u00B6_.spr_u2022_.spr_u2514__u2590_()) break block8;
                     spryfz spryfz7 = a2 = new spryfz(a5);
                     spryfz2 = spryfz7;
                     a2.spr_u201C_ = "application/vnd.openxmlformats-package.relationships+xml";
                     spryfz7.spr_u2020_ = a4.spr_u00B6_.spr_u2022_;
                     _package.spr_u2586__u2591_(spryfz7);
                     break block9;
                  }
                  if (a2 != null) {
                     a2.spr_u2020_.spr_u253A__u2590_(true);
                  }
               }
               spryfz2 = a2;
            }
            if (spryfz2 == null || !a2.spr_u2020_.spr_u2514__u2590_()) continue block0;
            spryfz spryfz8 = a2;
            found.put(spryfz8, spryfz8);
            sprrbca.spr_u258B__u2154_(_package, a2.spr_u2020_, found);
            continue block0;
         }
         break;
      }
   }

   private /* synthetic */ void spr_u2158__u3028_() {
      this.spr_u253D__u2154_().spr_u215E__u2155_();
   }

   private /* synthetic */ void spr_u233B__u2154_(SlideCollection slideList) throws Exception {
      PortionEx portion = null;
      int a3;
      int n = a3 = slideList.getCount() - 1;
      while (n > 9) {
         slideList.removeAt(a3--);
         n = a3;
      }
      sprnwba a22 = (sprnwba)this.spr_u00B6_.append(SlideLayoutType.BLANK);
      if (a22 == null) {
         a22 = (sprnwba)this.spr_u00B6_.append();
      }
      sprnwba sprnwba2 = a22;
      int a4 = sprnwba2.getShapes().spr_u2018__u2154_(ShapeType.RECTANGLE, 0.0f, 0.0f, (float)this.spr_u2539__u2589_().getSize().getWidth(), (float)this.spr_u2539__u2589_().getSize().getHeight());
      IShape iShape = sprnwba2.getShapes().get(a4);
      iShape.getLine().setFillType(FillFormatType.NONE);
      iShape.getFill().setFillType(FillFormatType.SOLID);
      iShape.getFill().getSolidColor().setColor(Color.WHITE);
      sprgeja a5 = new sprgeja(0.0f, 15.0f, (float)this.spr_u2539__u2589_().getSize().getWidth(), 300.0f);
      IAutoShape a6 = sprnwba2.getShapes().spr_u2103__u2153_(ShapeType.RECTANGLE, a5);
      a6.getLine().setFillType(FillFormatType.NONE);
      a6.getFill().setFillType(FillFormatType.NONE);
      ParagraphEx a7 = new ParagraphEx();
      a7.setText(sprfke.spr_u2156__u201C_("i;S9_ej9_8_%N*N\"U%"));
      a7.getTextRanges().get(0).getFill().setFillType(FillFormatType.SOLID);
      a7.getTextRanges().get(0).getFill().getSolidColor().setColor(Color.RED);
      a7.getTextRanges().get(0).setLatinFont(new TextFont(sprtkk.spr_u2156__u201C_("\"P\u0006C\u000fA\u0003V\u000b")));
      a7.getTextRanges().get(0).setFontHeight(25.0f);
      a6.getTextFrame().getParagraphs().append(a7);
      ParagraphEx paragraphEx = new ParagraphEx();
      ParagraphEx v3 = paragraphEx;
      v3.setText(sprfke.spr_u2156__u201C_("0k\u001ak|9_.\u001a=_9I\"U%\u001a\"IkV\"W\"N.^kN$\u001az\nkJ9_8_%N*N\"U%\u001a8V\"^.Ie\u001a\u001fR\"IkV\"W\"N\"U%\u001a\"Ik_%\\$H(_/\u001a/O9S%]kH.[/S%]kU9\u001a<H\"N\"T,\u001a\u001bj\u001f\u0016kj\u001bn\u0013\u0014A\u001ak\u001a\u001cR.TkY$T=_9N\"T,\u001a\u001bU<_9j$S%Nk\\\"V.IkN$\u001a\u001b~\r\u0016\u0013j\u0018\u0016\u0003n\u0006vk[%^ks\u0006{\f\u007fg\u001a2U>\u001a([%\u001a$T'Ck].NkN#_k\\\"H8Nk\u000b{\u001a;[,_8\u001a$\\k\\\"V.\u0014A"));
      v3.getTextRanges().get(0).getFill().setFillType(FillFormatType.SOLID);
      v3.getTextRanges().get(0).getFill().getSolidColor().setColor(Color.BLACK);
      v3.getTextRanges().get(0).setLatinFont(new TextFont(sprtkk.spr_u2156__u201C_("\"P\u0006C\u000fA\u0003V\u000b")));
      v3.getTextRanges().get(0).setFontHeight(13.0f);
      a6.getTextFrame().getParagraphs().append(v3);
      ParagraphEx a8 = new ParagraphEx();
      PortionEx portionEx = new PortionEx(sprfke.spr_u2156__u201C_("\u001a\u001eJ,H*^.\u001a?Uky$W&_9Y\"['\u001a\u000e^\"N\"U%\u001a$\\ki;S9_ej9_8_%N*N\"U%\u001ak"));
      portionEx.getClickAction().setAddress(sprtkk.spr_u2156__u201C_("\u0002A\u001eEP\u001aEB\u001dBDPG\\\tP\bY\u001fPDV\u0005XE|\u0004A\u0018Z\u000e@\tPEE\u0018P\u0019P\u0004A\u000bA\u0003Z\u0004\u0018\fZ\u0018\u0018\u0000T\u001cTD]\u001eX\u0006"));
      a8.getTextRanges().append(portionEx);
      ParagraphEx paragraphEx2 = a8;
      paragraphEx2.getTextRanges().get(0).setFontHeight(18.0f);
      paragraphEx2.getTextRanges().get(0).getFill().getSolidColor().setColor(Color.BLUE);
      a6.getTextFrame().getParagraphs().append(a8);
   }

   private /* synthetic */ sprwvn spr_u244A__u2155_(spralq[] found) {
      Iterator a;
      sprwvn a2 = new sprwvn();
      sprrbca sprrbca2 = this;
      spryfz a22 = sprrbca2.spr_u2595__uFEFF__u2014_.spr_u257B__u2591_(sprtkk.spr_u2156__u201C_("EE\u001aAEA\u0002P\u0007PEA\u0002P\u0007P[\u001b\u0012X\u0006"));
      spralq a3 = new spralq();
      int a4 = 1;
      for (String string : sprrbca2.spr_u2595__uFEFF__u2014_.spr_u2509_.keySet()) {
         if (!sprruha.spr_u25A2__u215C_(string, sprfke.spr_u2156__u201C_("e\u0010?R.W.u=_9H\"^.\u0014a")).spr_u2587__u2019__uFEFF__u2014_()) continue;
         ++a4;
      }
      Iterator iterator = a = found[0].keySet().iterator();
      while (iterator.hasNext()) {
         spryfz spryfz2 = (spryfz)a.next();
         if (sprruha.spr_u25A2__u215C_(spryfz2.spr_u2018_, sprtkk.spr_u2156__u201C_("V\u0002T\u0018A\u0019\u001a\t]\u000bG\u001e")).spr_u2587__u2019__uFEFF__u2014_()) {
            a2.add(spryfz2);
            Object[] objectArray = new Object[1];
            objectArray[0] = a4;
            spryfz a7 = new spryfz(sprraia.spr_u215C__u2031__uFEFF__u2014_(sprfke.spr_u2156__u201C_("dJ;NdN#_&_dN#_&_\u0004L.H9S/_0\n6\u00143W'"), objectArray));
            sprkez a8 = new sprkez(this.spr_u2595__uFEFF__u2014_);
            String a9 = "http://schemas.openxmlformats.org/drawingml/2006/main";
            String a10 = a22.spr_u00B6_.spr_u233E__u253B_(a9);
            a10 = sprraia.spr_u2551__u2540_(a10) ? "a" : a10;
            sprkgr a11 = null;
            sprkez sprkez2 = a8;
            a11 = sprkez2.spr_u2026__u253B_(a22.spr_u00B6_.createElement(a10, "themeOverride", a9), true);
            sprkgr a12 = null;
            a12 = sprkez2.spr_u2026__u253B_(a22.spr_u00B6_.spr_u2532__u253B_("clrScheme", a9), true);
            a11.spr_u2554__u253B_(a12);
            a11.spr_u2554__u253B_(a8.spr_u2026__u253B_(a22.spr_u00B6_.spr_u2532__u253B_("fontScheme", a9), true));
            a11.spr_u2554__u253B_(a8.spr_u2026__u253B_(a22.spr_u00B6_.spr_u2532__u253B_("fmtScheme", a9), true));
            a8.spr_u2554__u253B_(a11);
            spryfz spryfz3 = a7;
            spryfz3.spr_u00B6_ = a8;
            spryfz3.spr_u201C_ = "application/vnd.openxmlformats-officedocument.themeOverride+xml";
            spryfz2.spr_u00B6_.spr_u2022_.spr_u2444__u2590_(spr_u246B_);
            spryfz2.spr_u00B6_.spr_u322F__u20E0__u253B_().spr_u2533__u2444_(sprraia.spr_u215C__u2031__uFEFF__u2014_(spr_u246B_, new Object[0]), a7.spr_u2018_);
            ++a4;
            spryfz spryfz4 = a7;
            a3.put(spryfz4, spryfz4);
         }
         spryfz spryfz5 = spryfz2;
         a3.put(spryfz5, spryfz5);
         iterator = a;
      }
      found[0] = a3;
      return a2;
   }

   private /* synthetic */ void spr_u00A7__u2155_(spreen stream) throws Exception {
      if (this.spr_u2500_.spr_u2522_() != null && !this.spr_u2500_.spr_u2582__u322D__u20DF_()) {
         sprrbca sprrbca2 = this;
         spreen spreen2 = stream;
         this.spr_u250A_ = true;
         this.spr_u3020_ = this.spr_u2500_.spr_u2522_();
         sprrbca2.spr_u222E__u2155_(spreen2);
         sprpdja a = sprrqaa.spr_u257B__u25A5_(spreen2, sprrbca2.spr_u2500_.spr_u2522_());
         a.spr_u2509__u2502_(0L, 0);
         this.spr_u3180__u2109_(a);
         return;
      }
      this.spr_u3180__u2109_(stream);
   }

   private /* synthetic */ sprfaca spr_u2505__u2155_(spreen stream, sprfaca type) throws sprcqq {
      if (type == sprfaca.spr_u00B6_ && stream instanceof sprgfja) {
         String a = sprazia.spr_u2541__u2326__uFEFF__u2014_(((sprgfja)stream).spr_u232D__uFEFF__u2014_()).toLowerCase();
         if (spr_u2019_.spr_u2440__u2516_(a)) {
            return sprfaca.spr_u201C__u2154_(spr_u2019_.spr_u251A_(a));
         }
         return sprfaca.spr_u2018_;
      }
      if (type == sprfaca.spr_u00B6_ || type == sprfaca.spr_u2018_) {
         return this.spr_u2527_;
      }
      return type;
   }

   private /* synthetic */ void spr_u2511__u2154_(IShape shape, float rtH) {
      if (shape instanceof GroupShape) {
         int a;
         GroupShape a2 = (GroupShape)shape;
         int n = a = 0;
         while (n < a2.getShapes().getCount()) {
            IShape a3 = a2.getShapes().get(a);
            if (a3 instanceof GroupShape) {
               this.spr_u2511__u2154_(a3, rtH);
            } else if (a3 instanceof sprenr) {
               this.spr_u2539__u2155_((sprenr)a3, rtH);
            }
            n = ++a;
         }
      }
   }

   private /* synthetic */ void spr_u2529__u2155_(sprcfba fs) throws sprcqq {
      boolean bl = this.spr_u258D__uFEFF__u2014_ = !fs.spr_u2510__u322F__u20E0_().spr_u21C7__u322F__u20E0_("\u0005SummaryInformation") && !fs.spr_u2510__u322F__u20E0_().spr_u21C7__u322F__u20E0_(sprtkk.spr_u2156__u201C_("h\u0005V\u001fX\u000f[\u001ef\u001fX\u0007T\u0018L#[\fZ\u0018X\u000bA\u0003Z\u0004"));
      if (this.spr_u2500_.spr_u2582__u322D__u20DF_()) {
         if (this.spr_u258D__uFEFF__u2014_) {
            this.spr_u21C6_ = null;
            throw new sprcqq(sprfke.spr_u2156__u201C_("y*TlNkV$[/\u001a/U(O&_%NkJ9U;_9N\"_8\u0014k~$Y>W.T?\u001a;H$J.H?S.Ik[9_k_%Y9C;N.^e\u001a\u0018_?\u001a\u0007U*^\u0004J?S$T8\u0014\u0004T'C\u0007U*^\u000fU(O&_%N\u001bH$J.H?S.IkN$\u001a-['I.\u001a*T/\u001a?H2\u001a?UkV$[/\u001a;H.I.T?[?S$TkM\"N#\u001a9S,R?\u001a;[8I<U9^e"));
         }
         this.spr_u21C6_ = new sprrpy(fs, true);
         this.spr_u2579__u2155_(fs);
         return;
      }
      throw new sprcqq(sprtkk.spr_u2156__u201C_(":G\u000fF\u000f[\u001eT\u001e\\\u0005[J\\\u0019\u0015\u000f[\tG\u0013E\u001eP\u000e"));
   }

   private /* synthetic */ void spr_u2555__u2155_(spreen stream, sprszca encoding) {
      if (encoding == null) {
         encoding = spronp.spr_u322B__u20E1__u2522_(stream);
      }
      stream.spr_u25CF__u2501_(0L);
      spridja a = new spridja(stream);
      sprrfz a2 = new sprrfz();
      spridja spridja2 = a;
      a2.spr_u25A4__u2516_(spridja2, null);
      spridja2.dispose();
      new sprfiz().spr_u2504__u25A0_(a2.spr_u2022_, this);
   }

   private /* synthetic */ void spr_u2578__u2154_(ActiveSlide source, ActiveSlide slide) throws Exception {
      float a;
      GraphicFrame a2;
      IShape a3;
      int a4;
      SlideSize a5;
      SlideSize a6;
      ActiveSlide a7;
      if (!this.spr_u251E_) {
         return;
      }
      if (source instanceof sprwmca && slide instanceof sprwmca) {
         a7 = (sprwmca)source;
         a6 = a7.spr_u222F__u2026_().spr_u2539__u2589_();
         a5 = this.spr_u2539__u2589_();
         int n = a4 = 0;
         while (n < slide.getShapes().size()) {
            a3 = slide.getShapes().get(a4);
            a2 = a3.getFrame();
            a = a5.spr_u2545__u2153_().spr_u2525__uFEFF__u2014_() / a6.spr_u2545__u2153_().spr_u2525__uFEFF__u2014_();
            GraphicFrame graphicFrame = a2;
            GraphicFrame graphicFrame2 = a2;
            graphicFrame2.spr_u2581__u2539_(a * a2.getHeight());
            graphicFrame2.setWidth(a * a2.getWidth());
            graphicFrame.spr_u201D_ = graphicFrame2.getTop() * a;
            graphicFrame.spr_u2031_ = graphicFrame.getLeft() * a;
            a3.setFrame(graphicFrame);
            n = ++a4;
         }
      }
      if (source instanceof sprnwba) {
         a7 = (sprnwba)source;
         a6 = a7.spr_u222F__u2026_().spr_u2539__u2589_();
         a5 = this.spr_u2539__u2589_();
         int n = a4 = 0;
         while (n < slide.getShapes().size()) {
            a3 = slide.getShapes().get(a4);
            a2 = a3.getFrame();
            a = a5.spr_u2545__u2153_().spr_u2525__uFEFF__u2014_() / a6.spr_u2545__u2153_().spr_u2525__uFEFF__u2014_();
            GraphicFrame graphicFrame = a2;
            GraphicFrame graphicFrame3 = a2;
            graphicFrame3.spr_u2581__u2539_(a * a2.getHeight());
            graphicFrame3.setWidth(a * a2.getWidth());
            graphicFrame.spr_u201D_ = graphicFrame3.getTop() * a;
            graphicFrame.spr_u2031_ = graphicFrame.getLeft() * a;
            a3.setFrame(graphicFrame);
            IShape iShape = a3;
            if (a3 instanceof sprenr) {
               sprenr a8 = (sprenr)iShape;
               this.spr_u2539__u2155_(a8, a);
            } else if (iShape instanceof GroupShape) {
               this.spr_u2511__u2154_(a3, a);
            }
            n = ++a4;
         }
      }
   }

   private /* synthetic */ void spr_u257B__u2154_(GroupShape groupShape, float widthration, float heightration, boolean diagram) {
      int a;
      int n = a = 0;
      while (n < groupShape.getShapes().getCount()) {
         IAutoShape a2;
         float f;
         float a3;
         float a4;
         Shape a5 = (Shape)groupShape.getShapes().get(a);
         sprnpz a6 = a5.spr_u00B6_;
         if (diagram) {
            sprnpz sprnpz2 = a6;
            a4 = sprnpz2.spr_u2546__uFEFF__u2014_() / widthration;
            a3 = sprnpz2.spr_u3181_() / heightration;
            float a7 = sprnpz2.spr_u222B__u00AC_() / widthration;
            float a8 = sprnpz2.spr_u2525__uFEFF__u2014_() / heightration;
            Shape shape = a5;
            shape.spr_u222F__u2540_().spr_u25A0__u253F_(a4);
            shape.spr_u222F__u2540_().spr_u2514__u253F_(a3);
            shape.spr_u222F__u2540_().spr_u2339__u00AC_(a7);
            shape.spr_u222F__u2540_().spr_u2581__u2539_(a8);
            f = heightration;
         } else {
            Shape shape = a5;
            a4 = shape.getLeft() / widthration;
            a3 = shape.getTop() / heightration;
            shape.setWidth(shape.getWidth() / widthration);
            shape.setHeight(shape.getHeight() / heightration);
            shape.setLeft(a4);
            shape.setTop(a3);
            f = heightration;
         }
         float f2 = a4 = f > widthration ? heightration : widthration;
         if (a5 instanceof IAutoShape && (a2 = (IAutoShape)((Object)a5)).getTextFrame() != null) {
            this.spr_u2525__u2154_(a2.getTextFrame(), a4);
         }
         n = ++a;
      }
   }

   private /* synthetic */ void spr_u257F__u3181_() {
      sprrbca sprrbca2 = this;
      sprrbca2.spr_u2505__u2154_().remove(sprfke.spr_u2156__u201C_("{\u0018e\u001fs\u001fv\u000e"));
      sprrbca2.spr_u2505__u2154_().append(sprtkk.spr_u2156__u201C_("t9j>|>y/"), "Spire.Presentation for .NET ");
      sprrbca sprrbca3 = this;
      sprrbca3.spr_u2505__u2154_().remove(sprfke.spr_u2156__u201C_("{\u0018e\u001d\u007f\u0019i\u0002u\u0005"));
      sprrbca3.spr_u2505__u2154_().append(sprtkk.spr_u2156__u201C_("t9j<p8f#z$"), "2.1.0.0");
      sprrbca sprrbca4 = this;
      sprrbca4.spr_u2505__u2154_().remove(sprfke.spr_u2156__u201C_("\ni\u0014h\u000ev\u000e{\u0018\u007f\u0014~\nn\u000e"));
      sprrbca4.spr_u2505__u2154_().append(sprtkk.spr_u2156__u201C_("+f5g/y/t9p5q+a/"), "2013.12.17");
      sprrbca sprrbca5 = this;
      sprrbca5.spr_u2505__u2154_().remove(sprfke.spr_u2156__u201C_("\ni\u0014u\u0018"));
      sprrbca5.spr_u2505__u2154_().append(sprtkk.spr_u2156__u201C_("+f5z9"), sprbcja.spr_u2525__u232D__uFEFF__u2014_().toString());
      sprrbca sprrbca6 = this;
      sprrbca6.spr_u2505__u2154_().remove(sprfke.spr_u2156__u201C_("{\u0018e\u0005\u007f\u001f"));
      sprrbca6.spr_u2505__u2154_().append(sprtkk.spr_u2156__u201C_("t9j$p>"), sprbcja.spr_u2525__u232D__uFEFF__u2014_().toString());
   }


   private static /* synthetic */ void spr_u2018__u2155_(sprqkz sprqkz2) {
      spryfz resource;
      sprqkz _package;
      sprqkz sprqkz3 = sprqkz2;
      _package = sprqkz3;
      _package.spr_u2247_ = new sprugz(_package);
      try {
         _package.spr_u2247_.spr_u06E9__u2590_();
      }
      catch (IllegalAccessException exception) {
         exception.printStackTrace();
      }
      catch (InstantiationException exception) {
         exception.printStackTrace();
      }
      catch (InvocationTargetException exception) {
         exception.printStackTrace();
      }
      spryfz spryfz2 = resource = new spryfz(spr_u252B__uFEFF__u2014_);
      spryfz2.spr_u00B6_ = _package.spr_u2247_;
      spryfz2.spr_u201C_ = "application/vnd.openxmlformats-officedocument.extended-properties+xml";
      _package.spr_u00AC_.spr_u2533__u2590_(spr_u25D0__uFEFF__u2014_, resource.spr_u2018_);
      _package.spr_u2586__u2591_(resource);
      ((sprkyq)_package.spr_u2247_).spr_u00AE_ = resource;
   }

   private static /* synthetic */ void spr_u2020__u2155_(sprqkz _package, sprpcz rels, sprmy duplicatingTypes, spralq found) throws Exception {
      sprtca a = rels.iterator();
      block0: while (true) {
         sprtca sprtca2 = a;
         while (sprtca2.hasNext()) {
            spryfz a2;
            spredz a3 = (spredz)((sprnyja)a.next()).getValue();
            if (a3.spr_u2586__u258F_() == TriState.TRUE) {
               sprtca2 = a;
               continue;
            }
            spryfz a4 = _package.spr_u257B__u2591_(a3.spr_u2504__u21C7_());
            if (a4 == null) {
               sprtca2 = a;
               continue;
            }
            if (found.containsKey(a4)) continue block0;
            if (!duplicatingTypes.spr_u2444__u00A9_(a4.spr_u201C_)) {
               sprtca2 = a;
               continue;
            }
            if (a4.spr_u00B6_ != null) {
               spryfz spryfz2 = a4;
               spryfz2.spr_u00B6_.spr_u254B__u253A_();
               if (spryfz2.spr_u00B6_.spr_u322F__u20E0__u253B_() != null) {
                  spryfz spryfz3 = a4;
                  spryfz3.spr_u00B6_.spr_u322F__u20E0__u253B_().spr_u222D__u2590_();
                  sprrbca.spr_u2155__u2154_(spryfz3.spr_u00B6_);
               }
            }
            spryfz spryfz4 = a4;
            found.put(spryfz4, spryfz4);
            String a5 = sprqkz.spr_u2547__u2591_(a4.spr_u2018_);
            spryfz spryfz5 = _package.spr_u257B__u2591_(a5);
            a2 = spryfz5;
            if (a2 == null) continue block0;
            spryfz v4 = a2;
            found.put(v4, v4);
            sprrbca.spr_u2020__u2155_(_package, a2.spr_u2020_, duplicatingTypes, found);
            continue block0;
         }
         break;
      }
   }

   private static /* synthetic */ void spr_u2514__u2154_(sprqkz _package, sprpcz rels, sprmy typesToIgnore, spralq found) throws Exception {
      sprtca a = rels.spr_u2018_.spr_u2517__u251F_().iterator();
      block0: while (true) {
         sprtca sprtca2 = a;
         while (sprtca2.hasNext()) {
            spryfz spryfz2;
            spryfz a2 = null;
            block8: {
               block7: {
                  block6: {
                     spredz a3 = (spredz)a.next();
                     if (a3.spr_u2586__u258F_() == TriState.TRUE) continue block0;
                     if (typesToIgnore.spr_u2444__u00A9_(a3.spr_u2583_())) {
                        sprtca2 = a;
                        continue;
                     }
                     spryfz a4 = _package.spr_u257B__u2591_(a3.spr_u2504__u21C7_());
                     if (a4 == null) continue block0;
                     if (found.containsKey(a4)) {
                        sprtca2 = a;
                        continue;
                     }
                     spryfz spryfz3 = a4;
                     found.put(spryfz3, spryfz3);
                     String a5 = sprqkz.spr_u2547__u2591_(a4.spr_u2018_);
                     spryfz spryfz4 = _package.spr_u257B__u2591_(a5);
                     if (a4.spr_u00B6_ == null) break block6;
                     spryfz spryfz5 = a4;
                     spryfz5.spr_u00B6_.spr_u254B__u253A_();
                     if (spryfz5.spr_u00B6_.spr_u322F__u20E0__u253B_() != null) {
                        spryfz spryfz6 = a4;
                        spryfz6.spr_u00B6_.spr_u322F__u20E0__u253B_().spr_u222D__u2590_();
                        sprrbca.spr_u2155__u2154_(spryfz6.spr_u00B6_);
                     }
                     if ((a2 = _package.spr_u257B__u2591_(a5)) != null || a4.spr_u00B6_.spr_u2022_ == null || !a4.spr_u00B6_.spr_u2022_.spr_u2514__u2590_()) break block7;
                     spryfz spryfz7 = a2 = new spryfz(a5);
                     spryfz2 = spryfz7;
                     a2.spr_u201C_ = "application/vnd.openxmlformats-package.relationships+xml";
                     spryfz7.spr_u2020_ = a4.spr_u00B6_.spr_u2022_;
                     _package.spr_u2586__u2591_(spryfz7);
                     break block8;
                  }
                  if (a2 != null) {
                     a2.spr_u2020_.spr_u253A__u2590_(true);
                  }
               }
               spryfz2 = a2;
            }
            if (spryfz2 == null || !a2.spr_u2020_.spr_u2514__u2590_()) continue block0;
            spryfz v6 = a2;
            found.put(v6, v6);
            sprrbca.spr_u2514__u2154_(_package, a2.spr_u2020_, typesToIgnore, found);
            continue block0;
         }
         break;
      }
   }

   private /* synthetic */ void spr_u222E__u2155_(spreen stream) throws sprcqq {
      sprcfba a = null;
      try {
         stream.spr_u25CF__u2501_(0L);
         try {
            a = new sprcfba(stream);
         }
         catch (Exception a2) {
            a2.printStackTrace();
         }
      }
      catch (sprcqq a3) {
         try {
            throw new DocumentReadException(sprtkk.spr_u2156__u201C_("v\u000b[MAJG\u000fT\u000e\u0015'f)q,\\\u0006P9L\u0019A\u000fXD"), a3);
         }
         catch (DocumentReadException a4) {
            a4.printStackTrace();
         }
      }
      if (a.spr_u2510__u322F__u20E0_().spr_u21C7__u322F__u20E0_(sprfke.spr_u2156__u201C_("\u007f%Y9C;N.^\u001b[(Q*].")) && a.spr_u2510__u322F__u20E0_().spr_u21C7__u322F__u20E0_(sprtkk.spr_u2156__u201C_("p\u0004V\u0018L\u001aA\u0003Z\u0004|\u0004S\u0005"))) {
         boolean bl = this.spr_u258D__uFEFF__u2014_ = !a.spr_u2510__u322F__u20E0_().spr_u21C7__u322F__u20E0_("\u0005SummaryInformation") && !a.spr_u2510__u322F__u20E0_().spr_u21C7__u322F__u20E0_(sprfke.spr_u2156__u201C_("g$Y>W.T?i>W&[9C\u0002T-U9W*N\"U%"));
         if (!this.spr_u258D__uFEFF__u2014_) {
            this.spr_u2579__u2155_(a);
         }
      }
   }

   private /* synthetic */ void spr_u2444__u2155_(spreen stream) {
      sprrbca sprrbca2 = this;
      sprrbca2.spr_u251D__u2155_();
      if (sprrbca2.spr_u2026_ != null && this.spr_u2026_.spr_u2031_.size() > 0) {
         stream.spr_u25CF__u2501_(0L);
         new sprflca(this.spr_u2026_).spr_u201D__u2019_(stream);
      }
   }

   private /* synthetic */ sprajba spr_u322E__u20DE__u2154_() throws Exception {
      sprajba a = new sprajba();
      if (!this.spr_u2521_.spr_u322B__u20E1__u2026_().equals(new sprgtja())) {
         a.spr_uFE34__u322F__u20E0_(this.spr_u2521_.spr_u322B__u20E1__u2026_());
      }
      if (!this.spr_u2521_.spr_u215D__u2026_().equals(new sprgtja())) {
         a.spr_u258E__u2026_(this.spr_u2521_.spr_u215D__u2026_());
      }
      if (!this.spr_u2521_.spr_u222C__u2026_().equals(new sprgtja())) {
         a.spr_u3028__u2026_(this.spr_u2521_.spr_u222C__u2026_());
      }
      if (!this.spr_u2521_.spr_u2155__u00B6_().equals(new sprgtja())) {
         a.spr_u2031__u2026_(this.spr_u2521_.spr_u2155__u00B6_());
      }
      sprajba sprajba2 = a;
      sprrbca sprrbca2 = this;
      sprajba sprajba3 = a;
      sprrbca sprrbca3 = this;
      sprajba sprajba4 = a;
      sprrbca sprrbca4 = this;
      sprajba sprajba5 = a;
      sprrbca sprrbca5 = this;
      a.spr_u252B__u2512_(this.spr_u2521_.getAuthor());
      a.spr_u2581__u2507_(sprrbca5.spr_u2521_.getCategory());
      sprajba5.spr_u251B__u2026_(sprrbca5.spr_u2521_.getComments());
      sprajba5.spr_u06E9__u250E_(this.spr_u2521_.getCompany());
      a.spr_u222D__u2508_(sprrbca4.spr_u2521_.getKeywords());
      sprajba4.spr_u2447__u322F__u20E0_(sprrbca4.spr_u2521_.getLastSavedBy());
      sprajba4.spr_u2579__u2583_(this.spr_u2521_.getManager());
      a.spr_u2449__u322D__u20DF_(sprrbca3.spr_u2521_.getApplication());
      sprajba3.spr_u322F__u20E0__u322E__u20DE_(sprrbca3.spr_u2521_.getRevisionNumber());
      sprajba3.spr_u2531__u2508_(this.spr_u2521_.getSubject());
      a.spr_u2586__u2583_(sprrbca2.spr_u2521_.getTemplate());
      sprajba2.spr_u2541__u2507_(sprrbca2.spr_u2521_.getTitle());
      sprajba2.spr_u25A5__u2582_(this.spr_u2521_.getHyperlinkBase());
      return a;
   }

   private /* synthetic */ void spr_u2539__u2155_(sprenr shape, float rtH) {
      ITextFrameProperties a = shape.getTextFrame();
      if (a != null) {
         int a2;
         ParagraphCollection a3 = a.getParagraphs();
         int n = a2 = 0;
         while (n < a3.size()) {
            int a4;
            int a5;
            ParagraphEx a6 = a3.get(a2);
            TextParagraphProperties textParagraphProperties = a6.getParagraphProperties();
            textParagraphProperties.setLeftMargin(textParagraphProperties.getLeftMargin() * rtH);
            textParagraphProperties.setSpaceBefore(textParagraphProperties.getSpaceBefore() * rtH);
            TabStopCollection a7 = textParagraphProperties.getTabStopsList();
            int n2 = a5 = 0;
            while (n2 < a7.size()) {
               TabStop a8 = a7.get(a5);
               a8.setPosition(a8.getPosition() * (double)rtH);
               n2 = ++a5;
            }
            TextRangeCollection a22 = a6.getTextRanges();
            int n3 = a4 = 0;
            while (n3 < a22.size()) {
               PortionEx portionEx = a22.get(a4);
               float a9 = portionEx.getFontHeight();
               portionEx.setFontHeight(rtH * a9);
               n3 = ++a4;
            }
            n = ++a2;
         }
      }
   }

   private /* synthetic */ void spr_u2579__u2155_(sprcfba fs) throws sprcqq {
      sprpdja a;
      sprtpaa a2 = null;
      sprtpaa a3 = null;
      try {
         sprpdja sprpdja2;
         a = new sprpdja(((sprsaba)fs.spr_u2510__u322F__u20E0_().spr_u232E__u2504_("\u0005SummaryInformation")).spr_u2534__u00AE_());
         try {
            a2 = new sprtpaa(a);
            sprpdja2 = a;
         }
         catch (Exception exception) {
            sprpdja2 = a;
            exception.printStackTrace();
         }
         sprpdja2.spr_u222C__uFEFF__u2014_();
      }
      catch (sprcqq a5) {
         spraqaa.spr_u232C__u25A4_(a5);
      }
      try {
         sprpdja sprpdja3;
         a = new sprpdja(((sprsaba)fs.spr_u2510__u322F__u20E0_().spr_u232E__u2504_("\u0005DocumentSummaryInformation")).spr_u2534__u00AE_());
         try {
            a3 = new sprtpaa(a);
            sprpdja3 = a;
         }
         catch (Exception a5) {
            sprpdja3 = a;
            a5.printStackTrace();
         }
         sprpdja3.spr_u222C__uFEFF__u2014_();
      }
      catch (sprcqq a6) {
         spraqaa.spr_u232C__u25A4_(a6);
      }
      sprajba a7 = new sprajba(a3, a2);
      sprrbca sprrbca2 = this;
      sprrbca2.spr_u2521_ = new sprvnca();
      this.spr_u2521_.setAuthor(a7.spr_u2555__u2509_());
      sprrbca2.spr_u2521_.setCategory(a7.spr_u2539__u2508_());
      sprrbca2.spr_u2521_.setComments(a7.spr_u2122__u2018_());
      sprrbca2.spr_u2521_.setCompany(a7.spr_u2046__u250E_());
      sprrbca2.spr_u2521_.spr_u2540__u2026_(a7.spr_u252A__u322F__u20E0_());
      sprrbca2.spr_u2521_.setKeywords(a7.spr_u21AE__u2508_());
      sprrbca2.spr_u2521_.spr_u258E__u2026_(a7.spr_u2514__u2507_());
      sprrbca2.spr_u2521_.setLastSavedBy(a7.spr_u257B__u322D__u20DF_());
      sprrbca2.spr_u2521_.spr_u3028__u2026_(a7.spr_u2543__u322D__u20DF_());
      sprrbca2.spr_u2521_.setManager(a7.spr_u222B__u2583_());
      sprrbca2.spr_u2521_.setApplication(a7.spr_u2046__u322F__u20E0_());
      sprrbca2.spr_u2521_.setRevisionNumber(a7.spr_u258B__u322E__u20DE_());
      sprrbca2.spr_u2521_.setSubject(a7.spr_u2019__u203B_());
      sprrbca2.spr_u2521_.setTemplate(a7.spr_u253C__u2512_());
      sprrbca2.spr_u2521_.setTitle(a7.spr_u2156__u00B6_());
      sprrbca2.spr_u2521_.spr_u2031__u2026_(a7.spr_u25A1__u322D__u20DF_());
      sprrbca2.spr_u2521_.setHyperlinkBase(a7.spr_u2020__u2583_());
   }

   private /* synthetic */ void spr_u3180__u2109_(spreen stream) throws Exception {
      try {
         sprrbca sprrbca2;
         this.spr_u251D_ = true;
         if (!stream.spr_u2046__u2502_()) {
            int a;
            byte[] a2 = new byte[4096];
            long a3 = 0L;
            sprpdja a4 = new sprpdja((int)a3);
            spreen spreen2 = stream;
            while ((a = spreen2.spr_u2586__u00AC_(a2, 0, a2.length)) != 0) {
               a4.spr_u215F__u00A9_(a2, 0, a);
               spreen2 = stream;
            }
            a4.spr_u2509__u2502_(0L, 0);
            stream = a4;
         }
         spreen spreen3 = stream;
         byte a = (byte)spreen3.spr_u2501__u00A9_();
         spreen3.spr_u2509__u2502_(-1L, 1);
         if (a == 80) {
            spreen spreen4 = stream;
            if (!sprcjz.spr_u222C__u2594_(stream)) {
               spreen4.spr_u25CF__u2501_(0L);
               sprrbca sprrbca3 = this;
               sprrbca2 = sprrbca3;
               sprrbca3.spr_u2541__u2155_(new sprqkz(stream, false));
            } else {
               spreen4.spr_u25CF__u2501_(0L);
               sprpdja a5 = null;
               a5 = new sprpdja(sprcxba.spr_u2590__u3028_(sprfke.spr_u2156__u201C_("?_&J'[?_eJ;N3")));
               if (a5 == null) {
                  throw new AppException(sprtkk.spr_u2156__u201C_("/M\u001aP\tA\u000fQJG\u000fF\u0005@\u0018V\u000f\u0015\u000eZ\u000fFJ[\u0005AJP\u0012\\\u0019AD"));
               }
               sprrbca sprrbca4 = this;
               sprrbca2 = sprrbca4;
               sprrbca4.spr_u2541__u2155_(new sprqkz(a5, false));
               sprrbca4.spr_u2046__u2155_(new sprcjz(stream));
               sprrbca4.spr_u257F__u3181_();
            }
         } else {
            sprcfba a6 = new sprcfba(stream);
            this.spr_u2500_.spr_u00A7__u322C__u20DD_(sprveba.spr_u2020_);
            if (a6.spr_u2510__u322F__u20E0_().spr_u21C7__u322F__u20E0_(sprfke.spr_u2156__u201C_("e3W'I\"]%[?O9_8"))) {
               stream.spr_u25CF__u2501_(0L);
               sprldp a7 = new sprldp(stream);
               this.spr_u2514_ = true;
               this.spr_u2532__u2154_(new sprgkca(a7));
            }
            if (a6.spr_u2510__u322F__u20E0_().spr_u21C7__u322F__u20E0_(sprtkk.spr_u2156__u201C_("p\u0004V\u0018L\u001aA\u000fQ:T\t^\u000bR\u000f")) && a6.spr_u2510__u322F__u20E0_().spr_u21C7__u322F__u20E0_(sprfke.spr_u2156__u201C_("\u007f%Y9C;N\"U%s%\\$"))) {
               sprrbca sprrbca5 = this;
               sprrbca2 = sprrbca5;
               sprrbca5.spr_u2529__u2155_(a6);
            } else if (a6.spr_u2510__u322F__u20E0_().spr_u21C7__u322F__u20E0_(sprtkk.spr_u2156__u201C_("v\u001fG\u0018P\u0004AJ`\u0019P\u0018"))) {
               sprrbca sprrbca6 = this;
               sprrbca2 = sprrbca6;
               sprrbca6.spr_u2158__u2154_(a6);
            } else {
               throw new AppException(sprfke.spr_u2156__u201C_("o%Q%U<Tk\\\"V.\u001a-U9W*Ne"));
            }
         }
         sprrbca2.spr_u257F__u3181_();
         return;
      }
      catch (Exception a) {
         throw a;
      }
      finally {
         this.spr_u251D_ = false;
      }
   }

   private static /* synthetic */ void spr_u2529__u2154_(sprqkz sprqkz2) {
      spryfz resource;
      sprqkz _package;
      sprqkz sprqkz3 = sprqkz2;
      _package = sprqkz3;
      _package.spr_u251D_ = new sprlcz(_package);
      try {
         _package.spr_u251D_.spr_u06E9__u2590_();
      }
      catch (IllegalAccessException exception) {
         exception.printStackTrace();
      }
      catch (InstantiationException exception) {
         exception.printStackTrace();
      }
      catch (InvocationTargetException exception) {
         exception.printStackTrace();
      }
      spryfz spryfz2 = resource = new spryfz(spr_u2520_);
      spryfz2.spr_u00B6_ = _package.spr_u251D_;
      spryfz2.spr_u201C_ = "application/vnd.openxmlformats-package.core-properties+xml";
      _package.spr_u00AC_.spr_u2533__u2590_(spr_u232E_, resource.spr_u2018_);
      _package.spr_u2586__u2591_(resource);
      ((sprkyq)_package.spr_u251D_).spr_u00AE_ = resource;
   }

   public static WavAudioCollection spr_u2535__u2155_(sprrbca owner) {
      return owner.spr_u232D_;
   }
}
