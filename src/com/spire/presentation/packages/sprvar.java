package com.spire.presentation.packages;

import com.spire.presentation.ShapeType;
import java.lang.reflect.InvocationTargetException;

public class sprvar extends sprbgr {
   public int spr_u00A9_;
   public static final String spr_u2019_ = "http://schemas.openxmlformats.org/officeDocument/2006/relationships";
   public boolean spr_u00B6_;
   public static sprvqz spr_u201C_;
   public boolean spr_u2018_;
   public String spr_u2020_ = "";
   public float spr_u2026_;
   public ShapeType spr_u203C_;
   public boolean spr_u201D_;
   public boolean spr_u2031_ = false;

   @Override
   public void spr_u25A9__u253B_/* $VF was: spr▩┻ */(sprhfr sprhfr) throws IllegalAccessException, InvocationTargetException, InstantiationException {
      sprhfr.spr_u252E__u253B_/* $VF was: spr┮┻ */("blip", "http://schemas.openxmlformats.org/officeDocument/2006/relationships", this.spr_u2020_);
      sprhfr.spr_u258B__u253A_/* $VF was: spr▋┺ */("blipPhldr", "", this.spr_u2031_, false);
      sprhfr.spr_u258B__u253A_/* $VF was: spr▋┺ */("hideGeom", "", this.spr_u2018_, false);
      sprhfr.spr_u258B__u253A_/* $VF was: spr▋┺ */("lkTxEntry", "", this.spr_u201D_, false);
      sprhfr.spr_u2156__u253A_/* $VF was: spr⅖┺ */("rot", "", this.spr_u2026_, 0.0F);
      sprhfr sprhfrx;
      if (this.spr_u00B6_) {
         sprhfrx = sprhfr;
         sprhfr.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("type", sprtpia.spr_u2156__u201C_/* $VF was: spr⅖“ */("ePhQ"));
      } else {
         sprhfrx = sprhfr;
         sprhfr.spr_u251E__u253B_/* $VF was: spr┞┻ */(spr_u201C_, "type", "", this.spr_u203C_.getValue(), ShapeType.NONE.getValue());
      }

      sprhfrx.spr_u2593__u253A_/* $VF was: spr▓┺ */("zOrderOff", "", this.spr_u00A9_, 0);
      super.spr_u25A9__u253B_/* $VF was: spr▩┻ */(sprhfr);
   }

   public sprvar() {
      this.spr_u2018_ = false;
      this.spr_u201D_ = false;
      this.spr_u00B6_ = false;
   }

   static {
      String[] astring = new String[187];
      boolean flag = true;
      astring[0] = "line";
      astring[1] = "lineInv";
      astring[2] = "triangle";
      astring[3] = "rtTriangle";
      astring[4] = "rect";
      astring[5] = "diamond";
      astring[6] = "parallelogram";
      astring[7] = "trapezoid";
      astring[8] = "nonIsoscelesTrapezoid";
      astring[9] = "pentagon";
      astring[10] = "hexagon";
      astring[11] = "heptagon";
      astring[12] = "octagon";
      astring[13] = "decagon";
      astring[14] = "dodecagon";
      astring[15] = "star4";
      astring[16] = "star5";
      astring[17] = "star6";
      astring[18] = "star7";
      astring[19] = "star8";
      astring[20] = "star10";
      astring[21] = "star12";
      astring[22] = "star16";
      astring[23] = "star24";
      astring[24] = "star32";
      astring[25] = "roundRect";
      astring[26] = "round1Rect";
      astring[27] = "round2SameRect";
      astring[28] = "round2DiagRect";
      astring[29] = "snipRoundRect";
      astring[30] = "snip1Rect";
      astring[31] = "snip2SameRect";
      astring[32] = "snip2DiagRect";
      astring[33] = "plaque";
      astring[34] = "ellipse";
      astring[35] = "teardrop";
      astring[36] = "homePlate";
      astring[37] = "chevron";
      astring[38] = "pieWedge";
      astring[39] = "pie";
      astring[40] = "blockArc";
      astring[41] = "donut";
      astring[42] = "noSmoking";
      astring[43] = "rightArrow";
      astring[44] = "leftArrow";
      astring[45] = "upArrow";
      astring[46] = "downArrow";
      astring[47] = "stripedRightArrow";
      astring[48] = "notchedRightArrow";
      astring[49] = "bentUpArrow";
      astring[50] = "leftRightArrow";
      astring[51] = "upDownArrow";
      astring[52] = "leftUpArrow";
      astring[53] = "leftRightUpArrow";
      astring[54] = "quadArrow";
      astring[55] = "leftArrowCallout";
      astring[56] = "rightArrowCallout";
      astring[57] = "upArrowCallout";
      astring[58] = "downArrowCallout";
      astring[59] = "leftRightArrowCallout";
      astring[60] = "upDownArrowCallout";
      astring[61] = "quadArrowCallout";
      astring[62] = "bentArrow";
      astring[63] = "uturnArrow";
      astring[64] = "circularArrow";
      astring[65] = "leftCircularArrow";
      astring[66] = "leftRightCircularArrow";
      astring[67] = "curvedRightArrow";
      astring[68] = "curvedLeftArrow";
      astring[69] = "curvedUpArrow";
      astring[70] = "curvedDownArrow";
      astring[71] = "swooshArrow";
      astring[72] = "cube";
      astring[73] = "can";
      astring[74] = "lightningBolt";
      astring[75] = "heart";
      astring[76] = "sun";
      astring[77] = "moon";
      astring[78] = "smileyFace";
      astring[79] = "irregularSeal1";
      astring[80] = "irregularSeal2";
      astring[81] = "foldedCorner";
      astring[82] = "bevel";
      astring[83] = "frame";
      astring[84] = "halfFrame";
      astring[85] = "corner";
      astring[86] = "diagStripe";
      astring[87] = "chord";
      astring[88] = "arc";
      astring[89] = "leftBracket";
      astring[90] = "rightBracket";
      astring[91] = "leftBrace";
      astring[92] = "rightBrace";
      astring[93] = "bracketPair";
      astring[94] = "bracePair";
      astring[95] = "straightConnector1";
      astring[96] = "bentConnector2";
      astring[97] = "bentConnector3";
      astring[98] = "bentConnector4";
      astring[99] = "bentConnector5";
      astring[100] = "curvedConnector2";
      astring[101] = "curvedConnector3";
      astring[102] = "curvedConnector4";
      astring[103] = "curvedConnector5";
      astring[104] = "callout1";
      astring[105] = "callout2";
      astring[106] = "callout3";
      astring[107] = "accentCallout1";
      astring[108] = "accentCallout2";
      astring[109] = "accentCallout3";
      astring[110] = "borderCallout1";
      astring[111] = "borderCallout2";
      astring[112] = "borderCallout3";
      astring[113] = "accentBorderCallout1";
      astring[114] = "accentBorderCallout2";
      astring[115] = "accentBorderCallout3";
      astring[116] = "wedgeRectCallout";
      astring[117] = "wedgeRoundRectCallout";
      astring[118] = "wedgeEllipseCallout";
      astring[119] = "cloudCallout";
      astring[120] = "cloud";
      astring[121] = "ribbon";
      astring[122] = "ribbon2";
      astring[123] = "ellipseRibbon";
      astring[124] = "ellipseRibbon2";
      astring[125] = "leftRightRibbon";
      astring[126] = "verticalScroll";
      astring[127] = "horizontalScroll";
      astring[128] = "wave";
      astring[129] = "doubleWave";
      astring[130] = "plus";
      astring[131] = "flowChartProcess";
      astring[132] = "flowChartDecision";
      astring[133] = "flowChartInputOutput";
      astring[134] = "flowChartPredefinedProcess";
      astring[135] = "flowChartInternalStorage";
      astring[136] = "flowChartDocument";
      astring[137] = "flowChartMultidocument";
      astring[138] = "flowChartTerminator";
      astring[139] = "flowChartPreparation";
      astring[140] = "flowChartManualInput";
      astring[141] = "flowChartManualOperation";
      astring[142] = "flowChartConnector";
      astring[143] = "flowChartPunchedCard";
      astring[144] = "flowChartPunchedTape";
      astring[145] = "flowChartSummingJunction";
      astring[146] = "flowChartOr";
      astring[147] = "flowChartCollate";
      astring[148] = "flowChartSort";
      astring[149] = "flowChartExtract";
      astring[150] = "flowChartMerge";
      astring[151] = "flowChartOfflineStorage";
      astring[152] = "flowChartOnlineStorage";
      astring[153] = "flowChartMagneticTape";
      astring[154] = "flowChartMagneticDisk";
      astring[155] = "flowChartMagneticDrum";
      astring[156] = "flowChartDisplay";
      astring[157] = "flowChartDelay";
      astring[158] = "flowChartAlternateProcess";
      astring[159] = "flowChartOffpageConnector";
      astring[160] = "actionButtonBlank";
      astring[161] = "actionButtonHome";
      astring[162] = "actionButtonHelp";
      astring[163] = "actionButtonInformation";
      astring[164] = "actionButtonForwardNext";
      astring[165] = "actionButtonBackPrevious";
      astring[166] = "actionButtonEnd";
      astring[167] = "actionButtonBeginning";
      astring[168] = "actionButtonReturn";
      astring[169] = "actionButtonDocument";
      astring[170] = "actionButtonSound";
      astring[171] = "actionButtonMovie";
      astring[172] = "gear6";
      astring[173] = "gear9";
      astring[174] = "funnel";
      astring[175] = "mathPlus";
      astring[176] = "mathMinus";
      astring[177] = "mathMultiply";
      astring[178] = "mathDivide";
      astring[179] = "mathEqual";
      astring[180] = "mathNotEqual";
      astring[181] = "cornerTabs";
      astring[182] = "squareTabs";
      astring[183] = "plaqueTabs";
      astring[184] = "chartX";
      astring[185] = "chartStar";
      astring[186] = "chartPlus";
      spr_u201C_ = new sprvqz(1, astring);
   }

   @Override
   public void spr_u250C__u253A_/* $VF was: spr┌┺ */(sprhfr sprhfr) throws sprpvaa {
      this.spr_u2020_ = sprhfr.spr_u258A__u253B_/* $VF was: spr▊┻ */("blip", "http://schemas.openxmlformats.org/officeDocument/2006/relationships", "");
      this.spr_u2031_ = sprhfr.spr_u00AE__u253C_/* $VF was: spr®┼ */("blipPhldr", "", false);
      this.spr_u2018_ = sprhfr.spr_u00AE__u253C_/* $VF was: spr®┼ */("hideGeom", "", false);
      this.spr_u201D_ = sprhfr.spr_u00AE__u253C_/* $VF was: spr®┼ */("lkTxEntry", "", false);
      this.spr_u2026_ = sprhfr.spr_u258E__u253A_/* $VF was: spr▎┺ */("rot", "", 0.0F);
      sprvar sprvar;
      if (sprqpaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("o1b0").equals(sprhfr.spr_u258B__u253B_/* $VF was: spr▋┻ */("type", ""))) {
         sprvar = this;
         this.spr_u00B6_ = true;
         this.spr_u203C_ = ShapeType.NONE;
      } else {
         sprvar = this;
         this.spr_u203C_ = ShapeType.getShapeTypeFromValue(sprhfr.spr_u2534__u253B_/* $VF was: spr┴┻ */(spr_u201C_, "type", "", ShapeType.NONE.getValue()));
      }

      sprvar.spr_u00A9_ = sprhfr.spr_u251F__u253B_/* $VF was: spr┟┻ */("zOrderOff", "", 0);
      super.spr_u250C__u253A_/* $VF was: spr┌┺ */(sprhfr);
   }
}
